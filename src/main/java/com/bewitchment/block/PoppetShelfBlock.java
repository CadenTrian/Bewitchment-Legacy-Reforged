package com.bewitchment.block;

import com.bewitchment.machine.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.Containers;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;


public final class PoppetShelfBlock extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public PoppetShelfBlock() {
        super(Properties.copy(Blocks.OAK_PLANKS).noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(FACING); }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) { return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()); }
    @Override public BlockState rotate(BlockState state, Rotation rotation) { return state.setValue(FACING, rotation.rotate(state.getValue(FACING))); }
    @Override public BlockState mirror(BlockState state, Mirror mirror) { return state.rotate(mirror.getRotation(state.getValue(FACING))); }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new PoppetShelfTile(pos, state); }
    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext selection) {
        switch (state.getValue(FACING)) {
            case SOUTH: return Block.box(0, 0, 0, 16, 16, 4);
            case WEST: return Block.box(12, 0, 0, 16, 16, 16);
            case EAST: return Block.box(0, 0, 0, 4, 16, 16);
            default: return Block.box(0, 0, 12, 16, 16, 16);
        }
    }
    @Override public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!world.isClientSide && world.getBlockEntity(pos) instanceof PoppetShelfTile) {
            int slot = ShelfLayout.slot(state.getValue(FACING), hit.getLocation().x - pos.getX(), hit.getLocation().y - pos.getY(), hit.getLocation().z - pos.getZ());
            ((PoppetShelfTile)world.getBlockEntity(pos)).interact(player, slot);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public void onRemove(BlockState state, Level world, BlockPos pos, BlockState replacement, boolean moving) {
        if (!state.is(replacement.getBlock())) {
            BlockEntity tile = world.getBlockEntity(pos);
            if (!world.isClientSide && tile instanceof PoppetShelfTile) {
                ShelfInventory inventory = ((PoppetShelfTile)tile).inventory;
                for (int slot = 0; slot < inventory.getSlots(); slot++)
                    Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(), inventory.extractItem(slot, 64, false));
            }

            super.onRemove(state, world, pos, replacement, moving);
        }
    }
    @Override public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 20; }
    @Override public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 5; }
}
