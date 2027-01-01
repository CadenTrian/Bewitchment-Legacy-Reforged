package com.bewitchment.machine;

import net.minecraftforge.common.capabilities.ForgeCapabilities;
import com.bewitchment.block.WitchesOvenBlock;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.nbt.CompoundTag;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.network.chat.Component;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.*;
import net.minecraftforge.items.wrapper.RangedWrapper;
import javax.annotation.Nullable;

public final class OvenTile extends BlockEntity implements MenuProvider {
    private int burnTime, fuelTime, progress;
    private ItemStack processingInput = ItemStack.EMPTY;
    private net.minecraft.world.item.crafting.Recipe<? super SimpleContainer> activeRecipe;
    private CompoundTag savedRecipe;
    public final ItemStackHandler inventory = new ItemStackHandler(5) {
        @Override public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0 ? ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0
                    : slot == 1 ? stack.getItem() == ModItems.EMPTY_JAR.get() : slot == 2;
        }
        @Override public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
        }
        @Override protected void onContentsChanged(int slot) {
            setChanged();
        }
    };
    private LazyOptional<IItemHandler> inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 3));
    private LazyOptional<IItemHandler> outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 3, 5));
    public final ContainerData data = new ContainerData() {
        public int get(int index) { return index == 0 ? burnTime : index == 1 ? fuelTime : progress; }
        public void set(int index, int value) { if (index == 0) burnTime = value; else if (index == 1) fuelTime = value; else progress = value; }
        public int getCount() { return 3; }
    };

    public OvenTile(net.minecraft.core.BlockPos pos, BlockState state) { super(ModMachines.OVEN.get(), pos, state); }

    private boolean fits(int slot, ItemStack stack) {
        ItemStack existing = inventory.getStackInSlot(slot);
        return existing.isEmpty() || (ItemStack.isSameItemSameTags(existing, stack)
                && existing.getCount() + stack.getCount() <= Math.min(existing.getMaxStackSize(), inventory.getSlotLimit(slot)));
    }

    private void addOutput(int slot, ItemStack output) {
        ItemStack result = inventory.getStackInSlot(slot).copy();
        if (result.isEmpty()) result = output.copy(); else result.grow(output.getCount());
        inventory.setStackInSlot(slot, result);
    }

    public void tick() {
        if (level == null || level.isClientSide) return;
        boolean wasLit = burnTime > 0;
        if (burnTime > 0) burnTime--;
        ItemStack input = inventory.getStackInSlot(2);
        if (!ItemStack.isSameItemSameTags(input, processingInput)) progress = 0;
        processingInput = input.copy();
        SimpleContainer recipeInput = new SimpleContainer(input);
        OvenRecipe recipe = level.getRecipeManager().getRecipeFor(OvenRecipe.TYPE, recipeInput, level).orElse(null);
        ItemStack byproduct = recipe == null ? ItemStack.EMPTY : recipe.getByproduct();
        net.minecraft.world.item.crafting.Recipe<? super SimpleContainer> selected = recipe;
        if (selected == null && !input.isEmpty()) selected = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, recipeInput, level).orElse(null);
        ItemStack output = selected == null ? ItemStack.EMPTY : selected.assemble(recipeInput, level.registryAccess());
        if (savedRecipe != null) {
            if (selected == null || !savedRecipe.equals(recipeSnapshot(selected, output))) progress = 0;
            activeRecipe = selected; savedRecipe = null;
        } else if (selected != activeRecipe) { progress = 0; activeRecipe = selected; }
        boolean canProcess = !output.isEmpty() && fits(3, output)
                && (byproduct.isEmpty() || fits(4, byproduct));
        if (canProcess && burnTime == 0) {
            ItemStack fuel = inventory.getStackInSlot(0);
            int time = ForgeHooks.getBurnTime(fuel, RecipeType.SMELTING);
            if (time > 0) {
                ItemStack remainder = fuel.getCraftingRemainingItem();
                ItemStack rest = fuel.copy(); rest.shrink(1);
                inventory.setStackInSlot(0, rest.isEmpty() ? remainder : rest);
                burnTime = fuelTime = time;
            }
        }
        if (canProcess && burnTime > 0) {
            if (++progress >= 200) {
                addOutput(3, output);
                if (recipe != null && !byproduct.isEmpty() && (!recipe.requiresJar || !inventory.getStackInSlot(1).isEmpty())
                        && level.random.nextFloat() < recipe.chance) {
                    if (recipe.requiresJar) inventory.extractItem(1, 1, false);
                    addOutput(4, byproduct);
                }
                inventory.extractItem(2, 1, false);
                progress = 0;
            }
        } else if (!canProcess) progress = 0;
        else progress = Math.max(0, progress - 2);
        if (wasLit != (burnTime > 0)) level.setBlock(worldPosition, getBlockState().setValue(WitchesOvenBlock.LIT, burnTime > 0), 3);
        if (wasLit || burnTime > 0 || progress > 0) setChanged();
    }

    private static CompoundTag recipeSnapshot(net.minecraft.world.item.crafting.Recipe<? super SimpleContainer> recipe, ItemStack output) {
        CompoundTag tag = new CompoundTag();
        tag.putString("Id", recipe.getId().toString());
        tag.putString("Type", recipe.getType().toString());
        tag.put("Output", output.save(new CompoundTag()));
        if (recipe instanceof OvenRecipe) {
            OvenRecipe oven = (OvenRecipe) recipe;
            tag.put("Byproduct", oven.getByproduct().save(new CompoundTag()));
            tag.putFloat("Chance", oven.chance); tag.putBoolean("RequiresJar", oven.requiresJar);
        }
        return tag;
    }
    @Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag); tag.put("Inventory", inventory.serializeNBT());
        tag.putInt("BurnTime", burnTime); tag.putInt("FuelTime", fuelTime); tag.putInt("Progress", progress);
        if (savedRecipe != null) tag.put("RecipeSnapshot", savedRecipe.copy());
        else if (activeRecipe != null && level != null) {
            SimpleContainer recipeInput = new SimpleContainer(inventory.getStackInSlot(2));
            ItemStack output = activeRecipe.assemble(recipeInput, level.registryAccess());
            tag.put("RecipeSnapshot", recipeSnapshot(activeRecipe, output));
        } else tag.remove("RecipeSnapshot");
        
    }
    @Override public void load(CompoundTag tag) {
        super.load(tag); inventory.deserializeNBT(tag.getCompound("Inventory"));
        burnTime = Math.max(0, tag.getInt("BurnTime")); fuelTime = Math.max(0, tag.getInt("FuelTime"));
        savedRecipe = tag.contains("RecipeSnapshot", 10) ? tag.getCompound("RecipeSnapshot").copy() : null;
        progress = savedRecipe == null ? 0 : Math.max(0, Math.min(199, tag.getInt("Progress")));
        activeRecipe = null;
        processingInput = inventory.getStackInSlot(2).copy();
    }
    @Override public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction side) {
        if (!isRemoved() && capability == ForgeCapabilities.ITEM_HANDLER)
            return (side == Direction.DOWN ? outputs : inputs).cast();
        return super.getCapability(capability, side);
    }
    @Override public void invalidateCaps() { super.invalidateCaps(); inputs.invalidate(); outputs.invalidate(); }
    @Override public void reviveCaps() {
        super.reviveCaps();
        inputs = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 3));
        outputs = LazyOptional.of(() -> new RangedWrapper(inventory, 3, 5));
    }
    @Override public Component getDisplayName() { return Component.translatable("block.bewitchment.witches_oven"); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory playerInventory, Player player) { return new OvenMenu(id, playerInventory, this); }
}
