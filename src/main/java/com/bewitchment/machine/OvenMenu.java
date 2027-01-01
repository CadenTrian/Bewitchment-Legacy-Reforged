package com.bewitchment.machine;

import com.bewitchment.registry.ModItems;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.ItemStackHandler;

public final class OvenMenu extends MachineMenu<OvenTile> {
    public final ContainerData data;

    public OvenMenu(int id, Inventory player) {
        this(id, player, null, new ItemStackHandler(5), new SimpleContainerData(3));
    }

    public OvenMenu(int id, Inventory player, OvenTile tile) {
        this(id, player, tile, tile.inventory, tile.data);
    }

    private OvenMenu(
            int id,
            Inventory player,
            OvenTile tile,
            ItemStackHandler inventory,
            ContainerData data) {
        super(ModMachines.OVEN_MENU.get(), id, tile);
        this.data = data;
        int[][] positions = {{44, 55}, {80, 55}, {44, 19}, {116, 19}, {116, 55}};
        for (int i = 0; i < 5; i++) {
            final int index = i;
            addSlot(
                    new MachineSlot(inventory, i, positions[i][0], positions[i][1]) {
                        @Override
                        public boolean mayPlace(ItemStack stack) {
                            return index < 3
                                    && (index == 0
                                            ? ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0
                                            : index == 1
                                                    ? stack.getItem() == ModItems.EMPTY_JAR.get()
                                                    : true);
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
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (index < 5) {
            if (!moveItemStackTo(stack, 5, 41, true)) return ItemStack.EMPTY;
        } else {
            int target =
                    stack.getItem() == ModItems.EMPTY_JAR.get()
                            ? 1
                            : stack.is(ItemTags.SAPLINGS)
                                            || player.level()
                                                    .getRecipeManager()
                                                    .getRecipeFor(
                                                            OvenRecipe.TYPE,
                                                            new SimpleContainer(stack),
                                                            player.level())
                                                    .isPresent()
                                            || player.level()
                                                    .getRecipeManager()
                                                    .getRecipeFor(
                                                            RecipeType.SMELTING,
                                                            new SimpleContainer(stack),
                                                            player.level())
                                                    .isPresent()
                                    ? 2
                                    : ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0
                                            ? 0
                                            : 2;
            if (!moveItemStackTo(stack, target, target + 1, false)) return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
