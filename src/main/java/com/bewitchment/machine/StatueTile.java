package com.bewitchment.machine;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
public final class StatueTile extends net.minecraft.world.level.block.entity.BlockEntity{
    public StatueTile(BlockPos pos,BlockState state){super(ModMachines.STATUE.get(),pos,state);}
    @Override public net.minecraft.world.phys.AABB getRenderBoundingBox(){int height=((com.bewitchment.block.StatueBlock)getBlockState().getBlock()).height;return new net.minecraft.world.phys.AABB(worldPosition).expandTowards(0,height-1,0).inflate(1);}
}
