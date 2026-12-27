package com.bewitchment.block;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.shapes.*;

public final class DecorativeCarpet extends Block {
    public DecorativeCarpet() { super(Properties.copy(Blocks.WHITE_CARPET)); }
    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) { return Block.box(0,0,0,16,1,16); }
    @Override public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) { return !world.isEmptyBlock(pos.below()); }
    @Override public BlockState updateShape(BlockState state, Direction face, BlockState neighbor, LevelAccessor world, BlockPos pos, BlockPos other) { return !canSurvive(state,world,pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state,face,neighbor,world,pos,other); }
    @Override public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 60; }
    @Override public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 30; }
}
