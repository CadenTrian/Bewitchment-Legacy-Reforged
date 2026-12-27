package com.bewitchment.machine;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.*;
import net.minecraftforge.items.*;

public final class DistilleryMenu extends MachineMenu<DistilleryTile> {
    public final ContainerData data;

    public DistilleryMenu(int id, Inventory player) {
        this(id, player, null, new ItemStackHandler(13), new SimpleContainerData(3));
    }

    public DistilleryMenu(int id, Inventory player, DistilleryTile tile) {
        this(id, player, tile, tile.inventory, tile.data);
    }

    private DistilleryMenu(
            int id,
            Inventory player,
            DistilleryTile tile,
            ItemStackHandler inventory,
            ContainerData data) {
        super(ModMachines.DISTILLERY_MENU.get(), id, tile);
        this.data = data;
        for (int i = 0; i < 13; i++) {
            final int index = i;
            int n = i == 0 ? 0 : (i - 1) % 6;
            int x = i == 0 ? 80 : (i < 7 ? 18 : 124) + (n % 2) * 18;
            int y = i == 0 ? 58 : 17 + (n / 2) * 18;
            addSlot(
                    new MachineSlot(inventory, i, x, y) {
                        @Override
                        public boolean mayPlace(ItemStack stack) {
                            return index == 0 ? stack.getItem() == Items.BLAZE_POWDER : index < 7;
                        }
                    });
        }
        addPlayerSlots(player, 84);
        addDataSlots(data);
    }

    @Override
    protected ItemStack transferStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), original = stack.copy();
        if (index < 13) {
            if (!moveItemStackTo(stack, 13, 49, true)) return ItemStack.EMPTY;
        } else if (stack.getItem() == Items.BLAZE_POWDER) {
            if (!moveItemStackTo(stack, 0, 1, false) && !moveItemStackTo(stack, 1, 7, false))
                return ItemStack.EMPTY;
        } else if (!moveItemStackTo(stack, 1, 7, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
