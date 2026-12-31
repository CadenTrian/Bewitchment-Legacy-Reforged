package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import com.bewitchment.block.DistilleryBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.*;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.*;
import net.minecraftforge.items.wrapper.RangedWrapper;
import javax.annotation.Nullable;
import java.util.*;

public final class DistilleryTile extends BlockEntity implements MenuProvider {
    private int burnTime, progress, poweredTicks;
    private BlockPos altarPos;
    private long nextAltarSearch;
    private DistilleryRecipe activeRecipe;
    private CompoundTag savedRecipe;
    public final ItemStackHandler inventory = new ItemStackHandler(13) {
        @Override public boolean isItemValid(int slot, ItemStack stack) { return slot == 0 ? stack.getItem() == Items.BLAZE_POWDER : slot < 7; }
        @Override public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) { return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack; }
        @Override protected void onContentsChanged(int slot) { setChanged(); }
    };
    private LazyOptional<IItemHandler> fuel = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 1));
    private LazyOptional<IItemHandler> inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 1, 7));
    private LazyOptional<IItemHandler> outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 7, 13));
    public final ContainerData data = new ContainerData() {
        public int get(int i) { return i == 0 ? burnTime : i == 1 ? progress : poweredTicks; }
        public void set(int i, int value) { if(i == 0) burnTime = value; else if(i == 1) progress = value; else poweredTicks = value; }
        public int getCount() { return 3; }
    };
    public DistilleryTile(BlockPos pos, BlockState state) { super(ModMachines.DISTILLERY.get(), pos, state); }
    public void linkAltar(BlockPos pos) { altarPos = pos.immutable(); poweredTicks = 0; setChanged(); }
    private boolean drawPower() {
        BlockEntity source = altarPos != null && AltarTile.inRange(altarPos, worldPosition) && LoadedChunks.at(level, altarPos) ? level.getBlockEntity(altarPos) : null;
        if (!(source instanceof AltarTile) || !((AltarTile) source).intact()) {
            altarPos = null;
            if (level.getGameTime() < nextAltarSearch) return false;
            nextAltarSearch = level.getGameTime() + 100;
            source = AltarTile.nearest((net.minecraft.server.level.ServerLevel) level, worldPosition);
            if (source != null) { altarPos = source.getBlockPos().immutable(); setChanged(); }
        }
        return source instanceof MagicPowerSource && ((MagicPowerSource) source).tryDrainMagic(20);
    }
    /** Plan all outputs together; a partially fitting batch never consumes ingredients. */
    private List<ItemStack> planOutputs(DistilleryRecipe recipe) {
        List<ItemStack> planned = new ArrayList<>();
        for (int i = 7; i < 13; i++) planned.add(inventory.getStackInSlot(i).copy());
        for (ItemStack result : recipe.getOutputs()) {
            for (ItemStack slot : planned) {
                if (ItemStack.isSame(slot, result) && ItemStack.tagMatches(slot, result)) {
                    int moved = Math.min(result.getCount(), slot.getMaxStackSize() - slot.getCount());
                    slot.grow(moved); result.shrink(moved);
                    if (result.isEmpty()) break;
                }
            }
            if (!result.isEmpty()) {
                for (int i = 0; i < planned.size(); i++) if (planned.get(i).isEmpty()) {
                    planned.set(i, result.copy()); result.setCount(0); break;
                }
            }
            if (!result.isEmpty()) return null;
        }
        return planned;
    }
    public void tick() {
        if (level == null || level.isClientSide) return;
        if (burnTime > 0) { burnTime--; setChanged(); }
        if (poweredTicks > 0) { poweredTicks--; setChanged(); }
        ItemStack[] stacks = new ItemStack[6]; for (int i = 0; i < 6; i++) stacks[i] = inventory.getStackInSlot(i + 1);
        DistilleryRecipe recipe = level.getRecipeManager().getRecipeFor(DistilleryRecipe.TYPE, new SimpleContainer(stacks), level).orElse(null);
        if (savedRecipe != null) {
            if (recipe == null || !savedRecipe.equals(recipeSnapshot(recipe))) progress = 0;
            activeRecipe = recipe; savedRecipe = null; setChanged();
        } else if (recipe != activeRecipe) { progress = 0; activeRecipe = recipe; setChanged(); }
        List<ItemStack> planned = recipe == null ? null : planOutputs(recipe);
        boolean working = false;
        if (planned != null && (burnTime > 0 || inventory.getStackInSlot(0).getItem() == Items.BLAZE_POWDER)) {
            if (poweredTicks == 0 && drawPower()) poweredTicks = 20;
            if (poweredTicks > 0) {
                if (burnTime == 0) { inventory.extractItem(0, 1, false); burnTime = 1200; }
                working = true;
                if (++progress >= 200) {
                    for (int i = 0; i < 6; i++) inventory.setStackInSlot(i + 7, planned.get(i));
                    for (int i = 1; i < 7; i++) if (!inventory.getStackInSlot(i).isEmpty()) inventory.extractItem(i, 1, false);
                    progress = 0;
                    level.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1, 1);
                }
                setChanged();
            }
        }
        if (!working && progress > 0) { progress = planned == null ? 0 : Math.max(0, progress - 2); setChanged(); }
        if (getBlockState().getValue(DistilleryBlock.IN_USE) != working)
            level.setBlock(worldPosition, getBlockState().setValue(DistilleryBlock.IN_USE, working), 3);
    }
    private static CompoundTag recipeSnapshot(DistilleryRecipe recipe) {
        CompoundTag snapshot = new CompoundTag();
        snapshot.putString("Id", recipe.getId().toString());
        net.minecraft.nbt.ListTag ingredients = new net.minecraft.nbt.ListTag();
        recipe.getIngredients().forEach(ingredient -> ingredients.add(net.minecraft.nbt.StringTag.valueOf(ingredient.toJson().toString())));
        snapshot.put("Ingredients", ingredients);
        net.minecraft.nbt.ListTag outputs = new net.minecraft.nbt.ListTag();
        recipe.getOutputs().forEach(output -> outputs.add(output.save(new CompoundTag())));
        snapshot.put("Outputs", outputs);
        return snapshot;
    }
    @Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag); tag.put("Inventory", inventory.serializeNBT()); tag.putInt("BurnTime", burnTime); tag.putInt("Progress", progress);
        tag.putInt("PoweredTicks", poweredTicks); if (altarPos != null) tag.putLong("AltarPos", altarPos.asLong());
        if (savedRecipe != null) tag.put("RecipeSnapshot", savedRecipe.copy());
        else if (activeRecipe != null) tag.put("RecipeSnapshot", recipeSnapshot(activeRecipe));
        else tag.remove("RecipeSnapshot");
        tag.remove("Recipe");
    }
    @Override public void load(CompoundTag tag) {
        super.load(tag); inventory.deserializeNBT(tag.getCompound("Inventory"));
        burnTime = Math.max(0, tag.getInt("BurnTime")); progress = Math.max(0, Math.min(199, tag.getInt("Progress")));
        poweredTicks = Math.max(0, Math.min(20, tag.getInt("PoweredTicks")));
        altarPos = tag.contains("AltarPos") ? BlockPos.of(tag.getLong("AltarPos")) : null;
        savedRecipe = tag.contains("RecipeSnapshot", 10) ? tag.getCompound("RecipeSnapshot").copy() : null;
        if (savedRecipe == null) progress = 0;
        activeRecipe = null;
    }
    @Override public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (!isRemoved() && cap == ForgeCapabilities.ITEM_HANDLER)
            return (side == Direction.DOWN ? outputs : side == Direction.UP ? inputs : fuel).cast();
        return super.getCapability(cap, side);
    }
    @Override public void invalidateCaps() { super.invalidateCaps(); fuel.invalidate(); inputs.invalidate(); outputs.invalidate(); }
    @Override public void reviveCaps() {
        super.reviveCaps();
        fuel = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 1));
        inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 1, 7));
        outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 7, 13));
    }
    @Override public Component getDisplayName() { return Component.translatable("block.bewitchment.distillery"); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) { return new DistilleryMenu(id, inv, this); }
}
