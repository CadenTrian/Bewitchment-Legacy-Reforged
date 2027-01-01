package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nullable;

/** Server menus belong to a specific machine. Client menus only have synchronized slots. */
abstract class MachineMenu<T extends BlockEntity> extends AbstractContainerMenu {
    @Nullable protected final T tile;

    protected MachineMenu(MenuType<?> type, int id, @Nullable T tile) {
        super(type, id);
        this.tile = tile;
    }

    protected void addPlayerSlots(Inventory player, int top) {
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(player, col + row * 9 + 9, 8 + col * 18, top + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(player, col, 8 + col * 18, top + 58));
    }

    @Override
    public final boolean stillValid(Player player) {
        if (tile == null) return player.level().isClientSide;
        var pos = tile.getBlockPos();
        return !tile.isRemoved()
                && tile.getLevel() == player.level()
                && player.distanceToSqr(Vec3.atCenterOf(pos)) <= 64
                && LoadedChunks.at(player.level(), pos)
                && player.level().getBlockEntity(pos) == tile;
    }

    @Override
    public final void clicked(int index, int button, ClickType type, Player player) {
        // The old screen can send a last click before the next player tick closes it.
        if (!player.isSpectator() && stillValid(player)) handleClick(index, button, type, player);
    }

    protected void handleClick(int index, int button, ClickType type, Player player) {
        super.clicked(index, button, type, player);
    }

    @Override
    public final ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size() || player.isSpectator() || !stillValid(player))
            return ItemStack.EMPTY;
        return transferStack(player, index);
    }

    protected abstract ItemStack transferStack(Player player, int index);

    protected class MachineSlot extends SlotItemHandler {
        MachineSlot(IItemHandler inventory, int index, int x, int y) {
            super(inventory, index, x, y);
        }

        @Override
        public void setChanged() {
            super.setChanged();
            // Shift-click can change counts in place, bypassing ItemStackHandler.onContentsChanged.
            if (tile != null) tile.setChanged();
        }
    }
}
