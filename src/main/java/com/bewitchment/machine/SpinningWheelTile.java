package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import com.bewitchment.block.SpinningWheelBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.core.*;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.*;
import net.minecraftforge.items.wrapper.RangedWrapper;
import javax.annotation.Nullable;
import java.util.*;
import net.minecraft.world.MenuProvider;
import net.minecraft.sounds.*;

public final class SpinningWheelTile extends BlockEntity implements MenuProvider {
    private int progress, poweredTicks;
    private BlockPos altarPos;
    private long nextSearch;
    private SpinningWheelRecipe activeRecipe;
    private CompoundTag savedRecipe;
    public final ItemStackHandler inventory = new ItemStackHandler(6) {
        @Override public boolean isItemValid(int slot, ItemStack stack) { return slot < 4; }
        @Override public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) { return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack; }
        @Override protected void onContentsChanged(int slot) { setChanged(); }
    };
    private LazyOptional<IItemHandler> inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 4));
    private LazyOptional<IItemHandler> outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 4, 6));
    public final ContainerData data = new ContainerData() {
        public int get(int i) { return i == 0 ? progress : poweredTicks; }
        public void set(int i, int value) { if (i == 0) progress = value; else poweredTicks = value; }
        public int getCount() { return 2; }
    };
    public SpinningWheelTile(BlockPos pos, BlockState state) { super(ModMachines.SPINNING_WHEEL.get(), pos, state); }
    private boolean drawPower() {
        BlockEntity source = altarPos != null && AltarTile.inRange(altarPos, worldPosition) && LoadedChunks.at(level, altarPos) ? level.getBlockEntity(altarPos) : null;
        if (!(source instanceof AltarTile) || !((AltarTile)source).intact()) {
            altarPos = null;
            if (level.getGameTime() < nextSearch) return false;
            nextSearch = level.getGameTime() + 100;
            source = AltarTile.nearest((net.minecraft.server.level.ServerLevel)level, worldPosition);
            if (source != null) altarPos = source.getBlockPos().immutable();
        }
        return source instanceof MagicPowerSource && ((MagicPowerSource)source).tryDrainMagic(20);
    }
    /** Simulate the whole batch before touching either real output slot. */
    private List<ItemStack> planOutputs(SpinningWheelRecipe recipe) {
        return planOutputs(Arrays.asList(inventory.getStackInSlot(4), inventory.getStackInSlot(5)), recipe.getOutputs());
    }
    static List<ItemStack> planOutputs(List<ItemStack> existing, List<ItemStack> results) {
        List<ItemStack> planned = new ArrayList<>();
        for (ItemStack stack : existing) planned.add(stack.copy());
        for (ItemStack output : results) {
            ItemStack result = output.copy();
            for (ItemStack slot : planned) {
                if (!slot.isEmpty() && ItemStack.isSame(slot, result) && ItemStack.tagMatches(slot, result)) {
                    int moved = Math.min(result.getCount(), slot.getMaxStackSize() - slot.getCount());
                    slot.grow(moved); result.shrink(moved);
                    if (result.isEmpty()) break;
                }
            }
            for (int i = 0; !result.isEmpty() && i < planned.size(); i++) if (planned.get(i).isEmpty()) {
                planned.set(i, result.copy()); result.setCount(0);
            }
            if (!result.isEmpty()) return null;
        }
        return planned;
    }
    public void tick() {
        if (level == null || level.isClientSide) return;
        ItemStack[] stacks = new ItemStack[4]; for (int i = 0; i < 4; i++) stacks[i] = inventory.getStackInSlot(i);
        SpinningWheelRecipe recipe = level.getRecipeManager().getRecipeFor(SpinningWheelRecipe.TYPE, new SimpleContainer(stacks), level).orElse(null);
        // Object identity also detects /reload replacing a recipe with the same ID.
        if (savedRecipe != null) {
            if (recipe == null || !savedRecipe.equals(recipeSnapshot(recipe))) progress = 0;
            activeRecipe = recipe; savedRecipe = null; setChanged();
        } else if (recipe != activeRecipe) { activeRecipe = recipe; progress = 0; setChanged(); }
        List<ItemStack> planned = recipe == null ? null : planOutputs(recipe);
        boolean working = false;
        if (planned != null) {
            if (poweredTicks == 0 && drawPower()) poweredTicks = 20;
            if (poweredTicks > 0) {
                poweredTicks--; working = true;
                if (++progress >= 200) {
                    for (int i = 0; i < 2; i++) inventory.setStackInSlot(i + 4, planned.get(i));
                    for (int i = 0; i < 4; i++) if (!inventory.getStackInSlot(i).isEmpty()) inventory.extractItem(i, 1, false);
                    progress = 0;
                    level.playSound(null, worldPosition, SoundEvents.WOOL_PLACE, SoundSource.BLOCKS, 0.6F, 1);
                }
                setChanged();
            }
        } else if (progress != 0) { progress = 0; setChanged(); }
        if (getBlockState().getValue(SpinningWheelBlock.IN_USE) != working)
            level.setBlock(worldPosition, getBlockState().setValue(SpinningWheelBlock.IN_USE, working), 3);
    }
    private static CompoundTag recipeSnapshot(SpinningWheelRecipe recipe) {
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
    @Override public void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag); tag.put("Inventory", inventory.serializeNBT());
        tag.putInt("Progress", progress);
        if (savedRecipe != null) tag.put("RecipeSnapshot", savedRecipe.copy());
        else if (activeRecipe != null) tag.put("RecipeSnapshot", recipeSnapshot(activeRecipe));
        else tag.remove("RecipeSnapshot");
        tag.putInt("PoweredTicks", poweredTicks);
        if (altarPos != null) tag.putLong("AltarPos", altarPos.asLong()); 
    }
    @Override public void load(CompoundTag tag) {
        super.load(tag); inventory.deserializeNBT(tag.getCompound("Inventory"));
        savedRecipe = tag.contains("RecipeSnapshot", 10) ? tag.getCompound("RecipeSnapshot").copy() : null;
        progress = savedRecipe == null ? 0 : Math.max(0, Math.min(199, tag.getInt("Progress")));
        activeRecipe = null; poweredTicks = Math.max(0, Math.min(20, tag.getInt("PoweredTicks")));
        altarPos = tag.contains("AltarPos") ? BlockPos.of(tag.getLong("AltarPos")) : null;
    }
    @Override public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (!isRemoved() && cap == ForgeCapabilities.ITEM_HANDLER) return (side == Direction.DOWN ? outputs : inputs).cast();
        return super.getCapability(cap, side);
    }
    @Override public void invalidateCaps() { super.invalidateCaps(); inputs.invalidate(); outputs.invalidate(); }
    @Override public void reviveCaps() {
        super.reviveCaps(); inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 4)); outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 4, 6));
    }
    @Override public Component getDisplayName() { return Component.translatable("block.bewitchment.spinning_wheel"); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) { return new SpinningWheelMenu(id, inv, this); }
}
