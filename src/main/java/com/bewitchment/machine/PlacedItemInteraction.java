package com.bewitchment.machine;

import com.bewitchment.block.*;
import com.bewitchment.registry.ModBlocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public final class PlacedItemInteraction {
    public static void register() {
        AltarItemUpgrades.init();
        MinecraftForge.EVENT_BUS.addListener(net.minecraftforge.eventbus.api.EventPriority.LOWEST, PlacedItemInteraction::place);
    }
    private static void place(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getPlayer(); Level world = event.getWorld(); ItemStack stack = event.getItemStack();
        if (!player.isShiftKeyDown() || !player.getAbilities().mayBuild || event.getFace() != Direction.UP || AltarItemUpgrades.get(stack) == null) return;
        BlockState below = world.getBlockState(event.getPos());
        if (!(below.getBlock() instanceof WitchesAltarBlock) || below.getValue(WitchesAltarBlock.TYPE) == 0) return;
        BlockPos pos = event.getPos().above();
        BlockState placed = ModBlocks.PLACED_ITEM.get().defaultBlockState().setValue(PlacedItemBlock.FACING, player.getDirection().getOpposite());
        if (!world.isEmptyBlock(pos) || !placed.canSurvive(world, pos) || !world.mayInteract(player, pos) || !player.mayUseItemAt(pos, Direction.UP, stack)) return;
        event.setCanceled(true); event.setCancellationResult(InteractionResult.sidedSuccess(world.isClientSide));
        if (!world.isClientSide && world.setBlock(pos, placed, 3)) {
            ((PlacedItemTile) world.getBlockEntity(pos)).setItem(stack);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
    }
    private PlacedItemInteraction() {}
}
