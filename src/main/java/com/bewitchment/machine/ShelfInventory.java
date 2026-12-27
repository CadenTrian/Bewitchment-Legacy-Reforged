package com.bewitchment.machine;

import com.bewitchment.item.PoppetItem;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

import java.util.UUID;
import java.util.function.BooleanSupplier;

import javax.annotation.Nullable;

public final class ShelfInventory extends ItemStackHandler {
    private final Runnable changed;

    public ShelfInventory(Runnable changed) {
        super(9);
        this.changed = changed;
    }

    @Override
    protected void onContentsChanged(int slot) {
        changed.run();
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        // Forge's handler can retain the supplied object on a complete insertion.
        // Own a copy so later caller mutations cannot silently alter stored contents.
        return super.insertItem(slot, stack.copy(), simulate);
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        // Keep nine slots even if a saved/command-provided handler claims another size.
        CompoundTag fixed = tag.copy();
        fixed.putInt("Size", 9);
        super.deserializeNBT(fixed);
        for (int slot = 0; slot < getSlots(); slot++) {
            ItemStack stack = getStackInSlot(slot);
            if (!stack.isEmpty() && stack.getCount() > stack.getMaxStackSize())
                stack.setCount(stack.getMaxStackSize());
        }
    }

    public boolean spend(PoppetItem.Kind kind, UUID owner) {
        var payment = prepareCharge(kind, owner);
        return payment != null && payment.getAsBoolean();
    }

    @Nullable
    BooleanSupplier prepareCharge(PoppetItem.Kind kind, UUID owner) {
        for (int slot = 0; slot < getSlots(); ++slot) {
            ItemStack stack = getStackInSlot(slot);
            if (!PoppetItem.usable(stack, kind, owner)) continue;
            int selected = slot;
            ItemStack before = stack.copy();
            return () -> {
                if (getStackInSlot(selected) != stack || !ItemStack.matches(stack, before))
                    return false;
                ItemStack paid = stack.copy();
                if (!PoppetItem.spend(paid, kind, owner)) return false;
                setStackInSlot(selected, paid);
                return true;
            };
        }
        return null;
    }
}
