package com.bewitchment.block;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.*;
public final class JuniperGate extends FenceGateBlock {
    public JuniperGate(){super(Properties.copy(Blocks.OAK_FENCE_GATE).strength(2,Integer.MAX_VALUE), WoodType.OAK);}
    @Override public BlockState getStateForPlacement(BlockPlaceContext context){return super.getStateForPlacement(context).setValue(OPEN,false).setValue(POWERED,false);}
    @Override public void setPlacedBy(Level world,BlockPos pos,BlockState state,LivingEntity placer,ItemStack stack){super.setPlacedBy(world,pos,state,placer,stack);JuniperLocks.placed(world,pos,placer);}
    @Override public InteractionResult use(BlockState state,Level world,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){if(world.isClientSide)return InteractionResult.SUCCESS;return JuniperLocks.access(player,world,pos,true)?super.use(state,world,pos,player,hand,hit):InteractionResult.CONSUME;}
    @Override public float getDestroyProgress(BlockState state,Player player,BlockGetter world,BlockPos pos){return JuniperLocks.access(player,world,pos,false)?super.getDestroyProgress(state,player,world,pos):0;}
    @Override public void neighborChanged(BlockState state,Level world,BlockPos pos,Block block,BlockPos from,boolean moving){}
    @Override public PushReaction getPistonPushReaction(BlockState state){return PushReaction.BLOCK;}
    @Override public int getFlammability(BlockState state,BlockGetter world,BlockPos pos,Direction face){return 20;}
    @Override public int getFireSpreadSpeed(BlockState state,BlockGetter world,BlockPos pos,Direction face){return 5;}
}
