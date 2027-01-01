package com.bewitchment.machine;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;

public final class SigilTableMenu extends MachineMenu<SigilTableTile> {
    private final SimpleContainer preview = new SimpleContainer(1);

    public SigilTableMenu(int id, Inventory player) {
        this(id, player, null);
    }

    public SigilTableMenu(int id, Inventory player, SigilTableTile tile) {
        super(ModMachines.SIGIL_TABLE_MENU.get(), id, tile);
        SimpleContainer matrix = tile == null ? new SimpleContainer(25) : tile.matrix;
        for (int y = 0; y < 5; y++)
            for (int x = 0; x < 5; x++)
                addSlot(new Slot(matrix, x + y * 5, 25 + x * 18, 9 + y * 18));
        addSlot(
                new Slot(preview, 0, 134, 45) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return false;
                    }

                    @Override
                    public boolean mayPickup(Player player) {
                        return false;
                    }
                });
        addPlayerSlots(player, 110);
    }

    @Override
    public void broadcastChanges() {
        if (tile != null) {
            var level = tile.getLevel();
            SigilRecipe recipe = tile.recipe();
            preview.setItem(0, level == null || recipe == null
                    ? ItemStack.EMPTY : recipe.assemble(tile.matrix, level.registryAccess()));
        }
        super.broadcastChanges();
    }

    @Override
    protected void handleClick(int index, int button, ClickType type, Player player) {
        if (index != 25) {
            super.handleClick(index, button, type, player);
            return;
        }
        if (tile == null) return;
        if (type == ClickType.PICKUP && (button == 0 || button == 1)) {
            SimpleContainer cursor = new SimpleContainer(getCarried().copy());
            if (SigilCrafting.craft(tile.recipe(), tile.matrix, cursor, 1, player.level()))
                setCarried(cursor.getItem(0));
        } else if (type == ClickType.QUICK_MOVE) {
            // Bound a packet to one stack of crafts; stop before consuming if inventory fills.
            for (int i = 0; i < 64; i++)
                if (!SigilCrafting.craft(tile.recipe(), tile.matrix, player.getInventory(), 36, player.level()))
                    break;
        }
        // Output clicks are server-authoritative, so vanilla's prediction-suppressed
        // acknowledgement path would otherwise leave the client's cursor stale.
        broadcastChanges();
        broadcastFullState();
        return;
    }

    @Override
    protected ItemStack transferStack(Player player, int index) {
        if (index == 25) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), original = stack.copy();
        if (index < 25) {
            if (!moveItemStackTo(stack, 26, 62, true)) return ItemStack.EMPTY;
        } else if (!moveItemStackTo(stack, 0, 25, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
