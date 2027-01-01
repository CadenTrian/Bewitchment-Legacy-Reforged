package com.bewitchment.block;
import net.minecraft.world.level.block.state.properties.BlockSetType;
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
public final class JuniperDoor extends DoorBlock {
    public JuniperDoor(){super(Properties.copy(Blocks.OAK_DOOR).strength(3,Integer.MAX_VALUE), BlockSetType.OAK);}
    @Override public BlockState getStateForPlacement(BlockPlaceContext context){BlockState state=super.getStateForPlacement(context);return state==null?null:state.setValue(OPEN,false).setValue(POWERED,false);}
    @Override public void setPlacedBy(Level world,BlockPos pos,BlockState state,LivingEntity placer,ItemStack stack){super.setPlacedBy(world,pos,state,placer,stack);JuniperLocks.placed(world,pos,placer);}
    @Override public InteractionResult use(BlockState state,Level world,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){if(world.isClientSide)return InteractionResult.SUCCESS;return JuniperLocks.access(player,world,pos,true)?super.use(state,world,pos,player,hand,hit):InteractionResult.CONSUME;}
    @Override public float getDestroyProgress(BlockState state,Player player,BlockGetter world,BlockPos pos){return JuniperLocks.access(player,world,pos,false)?super.getDestroyProgress(state,player,world,pos):0;}
    @Override public void neighborChanged(BlockState state,Level world,BlockPos pos,Block block,BlockPos from,boolean moving){} // Vanilla updateShape still enforces halves and support.
    @Override public void setOpen(net.minecraft.world.entity.Entity entity,Level world,BlockState state,BlockPos pos,boolean open){} // No AI bypass.
    @Override public PushReaction getPistonPushReaction(BlockState state){return PushReaction.BLOCK;}
}
