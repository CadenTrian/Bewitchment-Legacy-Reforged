package com.bewitchment.machine;

import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraft.network.chat.Component;
import com.bewitchment.block.BrazierBlock;
import com.bewitchment.combat.CurseCasting;
import com.bewitchment.item.TaglockItem;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.*;

import java.util.*;

import javax.annotation.Nullable;

/** Manual single-item slots. Inputs are reserved across external casting callbacks. */
public final class BrazierTile extends BlockEntity {
    final SimpleContainer contents = new SimpleContainer(9);
    final IncenseData incense = new IncenseData();
    private boolean invalidIncense;
    private boolean busy;
    private int capabilityGeneration;
    private LazyOptional<IItemHandler> automation = createAutomation();

    private LazyOptional<IItemHandler> createAutomation() {
        final int generation = capabilityGeneration;
        return LazyOptional.of(
                () ->
                        new BrazierItemHandler(
                                contents,
                                () ->
                                        generation == capabilityGeneration
                                                && active()
                                                && !busy
                                                && !invalidIncense
                                                && !getBlockState().getValue(BrazierBlock.LIT)));
    }

    public BrazierTile(BlockPos pos, BlockState state) {
        super(ModMachines.BRAZIER.get(), pos, state);
        contents.addListener(inv -> setChanged());
    }

    public static UUID target(SimpleContainer inventory) {
        UUID target = null;
        int locks = 0;
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.getItem() instanceof TaglockItem) {
                locks++;
                target =
                        stack.hasTag()
                                ? ChestSigilData.parse(stack.getTag().getString("boundId"))
                                : null;
            }
        }
        return locks == 1 ? target : null;
    }

    private void message(Player player, String key) {
        player.displayClientMessage(Component.translatable("brazier.bewitchment." + key), true);
    }

    private static void give(Player player, ItemStack stack) {
        if (!stack.isEmpty() && !player.getInventory().add(stack)) player.drop(stack, false);
    }

    private boolean active() {
        return level != null && !level.isClientSide && !isRemoved();
    }

    private NonNullList<ItemStack> reserve() {
        var stacks = NonNullList.withSize(contents.getContainerSize(), ItemStack.EMPTY);
        for (int slot = 0; slot < stacks.size(); slot++)
            stacks.set(slot, contents.removeItemNoUpdate(slot));
        setChanged();
        return stacks;
    }

    private void restore(NonNullList<ItemStack> stacks) {
        for (int slot = 0; slot < stacks.size(); slot++) {
            var stack = stacks.get(slot);
            if (stack.isEmpty()) continue;
            if (active() && level.getBlockEntity(worldPosition) == this)
                contents.setItem(slot, stack);
            else Block.popResource(level, worldPosition, stack);
        }
    }

    public void dropContents() {
        if (level == null || level.isClientSide) return;
        // Block.onRemove runs before the old capability is invalidated. A spawn callback must not
        // extract a later slot or push new items into the disappearing inventory.
        boolean wasBusy = busy;
        busy = true;
        try {
            Containers.dropContents(level, worldPosition, reserve());
        } finally {
            busy = wasBusy;
        }
    }

    public void use(ServerPlayer player, InteractionHand hand) {
        if (!active()
                || busy
                || invalidIncense
                || player.level() != level
                || !player.isAlive()
                || player.isSpectator()
                || !player.getAbilities().mayBuild
                || !level.mayInteract(player, worldPosition)) return;
        busy = true;
        try {
            interact(player, hand);
        } finally {
            busy = false;
        }
    }

    private void interact(ServerPlayer player, InteractionHand hand) {
        BlockState state = getBlockState();
        ItemStack held = player.getItemInHand(hand);
        if (state.getValue(BrazierBlock.LIT)) {
            if (held.getItem() instanceof ShovelItem) {
                stopBurning();
            } else message(player, "extinguish");
            return;
        }
        if (player.isShiftKeyDown() && held.isEmpty()) {
            for (int i = 8; i >= 0; i--)
                if (!contents.getItem(i).isEmpty()) {
                    give(player, contents.removeItemNoUpdate(i));
                    setChanged();
                    return;
                }
            return;
        }
        if (held.getItem() instanceof FlintAndSteelItem) {
            ignite(player);
            return;
        }
        if (held.isEmpty()) {
            int count = 0;
            for (int i = 0; i < 9; i++) if (!contents.getItem(i).isEmpty()) count++;
            player.displayClientMessage(
                    Component.translatable("brazier.bewitchment.contents", count), true);
            return;
        }
        for (int i = 0; i < 9; i++)
            if (contents.getItem(i).isEmpty()) {
                contents.setItem(i, held.split(1));
                message(player, "inserted");
                return;
            }
        message(player, "full");
    }

    private void ignite(ServerPlayer player) {
        IncenseRecipe aroma =
                level.getRecipeManager().getAllRecipesFor(IncenseRecipe.TYPE).stream()
                        .filter(r -> r.matches(contents, level))
                        .sorted(Comparator.comparing(r -> r.getId().toString()))
                        .findFirst()
                        .orElse(null);
        if (aroma != null) {
            var offerings = reserve();
            incense.start(aroma.incense);
            if (!level.setBlock(
                    worldPosition, getBlockState().setValue(BrazierBlock.LIT, true), 3)) {
                incense.clear();
                restore(offerings);
                return;
            }
            setChanged();
            for (ItemStack stack : offerings)
                if (stack.hasCraftingRemainingItem()) give(player, stack.getCraftingRemainingItem());
            level.playSound(null, worldPosition, SoundEvents.BLAZE_SHOOT, SoundSource.BLOCKS, 1, 1);
            message(player, "incense");
            return;
        }
        BrazierRecipe recipe =
                level.getRecipeManager().getAllRecipesFor(BrazierRecipe.TYPE).stream()
                        .filter(r -> r.matches(contents, level))
                        .sorted(Comparator.comparing(r -> r.getId().toString()))
                        .findFirst()
                        .orElse(null);
        if (recipe == null) {
            message(player, "recipe");
            return;
        }
        UUID id = target(contents);
        ServerPlayer victim = id == null ? null : player.getServer().getPlayerList().getPlayer(id);
        if (victim == null) {
            message(player, "target");
            return;
        }
        var reserved = reserve();
        boolean committed = false;
        try {
            CurseCasting.Outcome outcome = CurseCasting.cast(player, victim, recipe.curse, 7);
            if (outcome == null) {
                message(player, "canceled");
                return;
            }
            committed = true;
            for (ItemStack stack : reserved) {
                if (stack.getItem() instanceof TaglockItem)
                    give(player, new ItemStack(ModItems.TAGLOCK.get()));
                else if (stack.hasCraftingRemainingItem()) give(player, stack.getCraftingRemainingItem());
            }
            if (level.getBlockEntity(worldPosition) == this)
                level.setBlock(worldPosition, getBlockState().setValue(BrazierBlock.LIT, true), 3);
            level.playSound(null, worldPosition, SoundEvents.BLAZE_SHOOT, SoundSource.BLOCKS, 1, 1);
            message(player, outcome.reflected ? "reflected" : outcome.added ? "cast" : "duplicate");
        } finally {
            if (!committed) restore(reserved);
            setChanged();
        }
    }

    public IncenseData.Kind incenseKind() {
        return incense.kind();
    }

    private void stopBurning() {
        incense.clear();
        invalidIncense = false;
        level.setBlock(worldPosition, getBlockState().setValue(BrazierBlock.LIT, false), 3);
        setChanged();
    }

    public void tick() {
        if (!active() || busy) return;
        if (invalidIncense) {
            stopBurning();
            return;
        }
        if (incense.kind() == null) return;
        if (!getBlockState().getValue(BrazierBlock.LIT)) {
            incense.clear();
            setChanged();
            return;
        }
        if (level.getGameTime() % 20 == 0) {
            if (!incense.second()) stopBurning();
            else setChanged();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);
        for (int i = 0; i < 9; i++) stacks.set(i, contents.getItem(i));
        ContainerHelper.saveAllItems(tag, stacks);
        if (incense.kind() != null) tag.put("Incense", incense.save());
        else tag.remove("Incense");
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, stacks);
        for (int i = 0; i < 9; i++) contents.setItem(i, stacks.get(i));
        incense.load(tag.getCompound("Incense"));
        invalidIncense = tag.contains("Incense") && incense.kind() == null;
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction side) {
        if (!isRemoved() && capability == ForgeCapabilities.ITEM_HANDLER)
            return automation.cast();
        return super.getCapability(capability, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        capabilityGeneration++;
        automation.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        capabilityGeneration++;
        automation.invalidate();
        automation = createAutomation();
    }

    // Inventory and burn state remain server-owned.
    @Override
    public CompoundTag getUpdateTag() {
        return new CompoundTag();
    }
}
