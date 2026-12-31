package com.bewitchment.block;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.network.chat.Component;

import com.bewitchment.machine.AltarTile;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.*;

public final class WitchesAltarBlock extends Block implements EntityBlock {
    @Override public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> type) {
        return !level.isClientSide && state.getValue(TYPE) == 2 && type == com.bewitchment.machine.ModMachines.ALTAR.get()
                ? (world, pos, s, tile) -> ((AltarTile)tile).tick() : null;
    }
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 0, 2);
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 16);
    public WitchesAltarBlock() {
        this(Properties.copy(Blocks.STONE).strength(2, 6));
    }
    public WitchesAltarBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, 0).setValue(COLOR, 0));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(TYPE, COLOR); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return state.getValue(TYPE) == 2 ? new AltarTile(pos, state) : null; }
    @Override public net.minecraft.world.level.material.PushReaction getPistonPushReaction(BlockState state) { return net.minecraft.world.level.material.PushReaction.BLOCK; }

    public static AltarTile core(Level world, BlockPos pos) {
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-2, 0, -2), pos.offset(2, 0, 2))) {
            if (!LoadedChunks.at(world, p)) continue;
            BlockEntity tile = world.getBlockEntity(p);
            if (tile instanceof AltarTile && ((AltarTile) tile).contains(pos)) return (AltarTile) tile;
        }
        return null;
    }
    private boolean rectangle(Level world, BlockPos origin, int width, int depth) {
        for (int x = -1; x <= width; x++) for (int z = -1; z <= depth; z++) {
            BlockPos p = origin.offset(x, 0, z);
            if (!LoadedChunks.at(world, p)) return false;
            BlockState s = world.getBlockState(p);
            boolean inside = x >= 0 && x < width && z >= 0 && z < depth;
            if (inside ? !s.is(this) || s.getValue(TYPE) != 0 : s.getBlock() instanceof WitchesAltarBlock) return false;
        }
        return true;
    }
    @Override public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        Block carpet = stack.getItem() instanceof BlockItem ? ((BlockItem) stack.getItem()).getBlock() : Blocks.AIR;
        if (!stack.isEmpty() && !(carpet instanceof WoolCarpetBlock)) return InteractionResult.PASS;
        if (world.isClientSide) return InteractionResult.SUCCESS;
        AltarTile tile = core(world, pos);
        if (tile != null) {
            if (carpet instanceof WoolCarpetBlock && hit.getDirection() == Direction.UP && tile.recolor(stack)
                    && !player.getAbilities().instabuild) stack.shrink(1);
            if (stack.isEmpty()) player.displayClientMessage(Component.translatable("altar.bewitchment.power", tile.getPower(), tile.getCapacity(), tile.getRegeneration()), true);
            return InteractionResult.CONSUME;
        }
        if (carpet instanceof WoolCarpetBlock && hit.getDirection() == Direction.UP) {
            for (int width : new int[]{3, 2}) {
                int depth = 5 - width;
                for (int x = 0; x < width; x++) for (int z = 0; z < depth; z++) {
                    BlockPos origin = pos.offset(-x, 0, -z);
                    if (!rectangle(world, origin, width, depth)) continue;
                    int color = ((WoolCarpetBlock) carpet).getColor().getId() + 1;
                    BlockPos center = origin.offset(width / 2, 0, depth / 2);
                    for (BlockPos p : BlockPos.betweenClosed(origin, origin.offset(width - 1, 0, depth - 1)))
                        world.setBlock(p, defaultBlockState().setValue(TYPE, p.equals(center) ? 2 : 1).setValue(COLOR, color), 3);
                    ((AltarTile) world.getBlockEntity(center)).initialize(origin, width, depth, stack);
                    if (!player.getAbilities().instabuild) stack.shrink(1);
                    return InteractionResult.CONSUME;
                }
            }
        }
        player.displayClientMessage(Component.translatable("altar.bewitchment.form"), true);
        return InteractionResult.CONSUME;
    }
    @Override public void onRemove(BlockState state, Level world, BlockPos pos, BlockState replacement, boolean moving) {
        if (state.is(replacement.getBlock()) && state.getValue(TYPE) == 2 && replacement.getValue(TYPE) != 2) world.removeBlockEntity(pos);
        if (!state.is(replacement.getBlock()) && !world.isClientSide) {
            AltarTile tile = core(world, pos);
            if (tile != null) tile.dismantle(pos);
        }
        super.onRemove(state, world, pos, replacement, moving);
    }
}
