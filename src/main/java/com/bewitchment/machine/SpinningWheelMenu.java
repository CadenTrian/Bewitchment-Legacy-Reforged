package com.bewitchment.machine;

import net.minecraft.entity.player.*;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.*;
import net.minecraft.util.*;
import net.minecraftforge.items.ItemStackHandler;

public final class SpinningWheelMenu extends MachineMenu<SpinningWheelTile> {
    public final IIntArray data;
    public SpinningWheelMenu(int id, PlayerInventory player) { this(id, player, null, new ItemStackHandler(6), new IntArray(2)); }
    public SpinningWheelMenu(int id, PlayerInventory player, SpinningWheelTile tile) { this(id, player, tile, tile.inventory, tile.data); }
    private SpinningWheelMenu(int id, PlayerInventory player, SpinningWheelTile tile, ItemStackHandler inventory, IIntArray data) {
        super(ModMachines.SPINNING_WHEEL_MENU.get(), id, tile);
        this.data = data;
        for (int i = 0; i < 6; i++) {
            final int index = i;
            int x = i < 4 ? 44 + (i / 2) * 18 : 116;
            int y = 25 + (i % 2) * 18;
            addSlot(new MachineSlot(inventory, i, x, y) {
                @Override public boolean mayPlace(ItemStack stack) { return index < 4; }
            });
        }
        addPlayerSlots(player, 84);
        addDataSlots(data);
    }
    @Override protected ItemStack transferStack(PlayerEntity player, int index) {
        Slot slot = slots.get(index); if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), original = stack.copy();
        if (index < 6) { if (!moveItemStackTo(stack, 6, 42, true)) return ItemStack.EMPTY; }
        else if (!moveItemStackTo(stack, 0, 4, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY); else slot.setChanged();
        slot.onTake(player, stack); return original;
    }
}
