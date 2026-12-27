package com.bewitchment.machine;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.ClickType;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nullable;

/** Server menus belong to one tile. Client menus have synchronized slots only. */
abstract class MachineMenu<T extends TileEntity> extends Container {
    @Nullable protected final T tile;

    protected MachineMenu(ContainerType<?> type, int id, @Nullable T tile) {
        super(type, id);
        this.tile = tile;
    }

    protected void addPlayerSlots(PlayerInventory player, int top) {
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++)
            addSlot(new Slot(player, col + row * 9 + 9, 8 + col * 18, top + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(player, col, 8 + col * 18, top + 58));
    }

    @Override public final boolean stillValid(PlayerEntity player) {
        if (tile == null) return player.level.isClientSide;
        BlockPos pos = tile.getBlockPos();
        return !tile.isRemoved() && tile.getLevel() == player.level
                && player.distanceToSqr(pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5) <= 64
                && player.level.hasChunkAt(pos) && player.level.getBlockEntity(pos) == tile;
    }

    @Override public final ItemStack clicked(int index, int button, ClickType type, PlayerEntity player) {
        // A click can arrive after replacement but before the next validity tick.
        if (player.isSpectator() || !stillValid(player)) return ItemStack.EMPTY;
        return handleClick(index, button, type, player);
    }

    protected ItemStack handleClick(int index, int button, ClickType type, PlayerEntity player) {
        return super.clicked(index, button, type, player);
    }

    @Override public final ItemStack quickMoveStack(PlayerEntity player, int index) {
        if (index < 0 || index >= slots.size() || player.isSpectator() || !stillValid(player))
            return ItemStack.EMPTY;
        return transferStack(player, index);
    }

    protected abstract ItemStack transferStack(PlayerEntity player, int index);

    protected class MachineSlot extends SlotItemHandler {
        MachineSlot(IItemHandler inventory, int index, int x, int y) {
            super(inventory, index, x, y);
        }

        @Override public void setChanged() {
            super.setChanged();
            // In-place merges bypass ItemStackHandler.onContentsChanged.
            if (tile != null) tile.setChanged();
        }
    }
}
