package com.bewitchment.block;

import com.bewitchment.machine.PlacedItemTile;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.*;
import net.minecraft.core.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
import net.minecraft.world.*;

public final class PlacedItemBlock extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public PlacedItemBlock() {
        super(Properties.copy(Blocks.STONE).strength(0).noCollission().noOcclusion().noLootTable());
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(FACING); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new PlacedItemTile(pos, state); }
    @Override public RenderShape getRenderShape(BlockState state) { return RenderShape.ENTITYBLOCK_ANIMATED; }
    @Override public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter world, BlockPos pos, CollisionContext context) { return Block.box(4, 0, 4, 12, 1, 12); }
    @Override public PushReaction getPistonPushReaction(BlockState state) { return PushReaction.DESTROY; }
    @Override public boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader world, BlockPos pos) { return world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP); }
    @Override public BlockState updateShape(BlockState state, Direction face, BlockState neighbor, net.minecraft.world.level.LevelAccessor world, BlockPos pos, BlockPos other) {
        return face == Direction.DOWN && !canSurvive(state, world, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, face, neighbor, world, pos, other);
    }
    @Override public InteractionResult use(BlockState state, net.minecraft.world.level.Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!player.getItemInHand(hand).isEmpty()) return InteractionResult.PASS;
        if (!world.isClientSide && world.getBlockEntity(pos) instanceof PlacedItemTile) {
            ItemStack stack = ((PlacedItemTile) world.getBlockEntity(pos)).takeItem();
            world.removeBlock(pos, false);
            if (!player.getInventory().add(stack)) player.drop(stack, false);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public void onRemove(BlockState state, net.minecraft.world.level.Level world, BlockPos pos, BlockState replacement, boolean moving) {
        if (!state.is(replacement.getBlock()) && !world.isClientSide && world.getBlockEntity(pos) instanceof PlacedItemTile)
            Block.popResource(world, pos, ((PlacedItemTile) world.getBlockEntity(pos)).takeItem());
        super.onRemove(state, world, pos, replacement, moving);
    }
    @Override public ItemStack getCloneItemStack(net.minecraft.world.level.BlockGetter world, BlockPos pos, BlockState state) {
        return world.getBlockEntity(pos) instanceof PlacedItemTile ? ((PlacedItemTile) world.getBlockEntity(pos)).getItem() : ItemStack.EMPTY;
    }
}
