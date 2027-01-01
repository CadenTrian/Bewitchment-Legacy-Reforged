package com.bewitchment.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.network.chat.Component;
import com.bewitchment.item.*;
import com.bewitchment.machine.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import net.minecraftforge.registries.ForgeRegistries;
public final class PlacedSigilBlock extends Block implements EntityBlock {
    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return !level.isClientSide && type == ModMachines.PLACED_SIGIL.get() ? (world, pos, current, tile) -> ((PlacedSigilTile)tile).tick() : null;
    }
    public static final DirectionProperty FACING=BlockStateProperties.FACING;
    public static final IntegerProperty VARIATION=IntegerProperty.create("variation",0,9);
    public PlacedSigilBlock(){super(Properties.of().mapColor(MapColor.NONE).forceSolidOff().pushReaction(PushReaction.DESTROY).strength(.8F).sound(SoundType.WOOL).noCollission().noOcclusion().noLootTable().lightLevel(state->4));registerDefaultState(stateDefinition.any().setValue(FACING,Direction.UP).setValue(VARIATION,0));}
    public static int variation(BlockPos pos){return (int)(Math.abs((long)pos.getX()+pos.getY()+2L*pos.getZ())%10);}
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder){builder.add(FACING,VARIATION);}
    @Override public BlockState getStateForPlacement(BlockPlaceContext context){return defaultBlockState().setValue(FACING,context.getClickedFace()).setValue(VARIATION,variation(context.getClickedPos()));}
    @Override public void onPlace(BlockState state,Level world,BlockPos pos,BlockState old,boolean moving){if(!world.isClientSide && state.getValue(VARIATION)!=variation(pos))world.setBlock(pos,state.setValue(VARIATION,variation(pos)),2);}

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state){return new PlacedSigilTile(pos, state);}
    @Override public boolean canSurvive(BlockState state,LevelReader world,BlockPos pos){Direction face=state.getValue(FACING);BlockPos support=pos.relative(face.getOpposite());return world.getBlockState(support).isFaceSturdy(world,support,face);}
    @Override public BlockState updateShape(BlockState state,Direction face,BlockState neighbor,LevelAccessor world,BlockPos pos,BlockPos from){return face==state.getValue(FACING).getOpposite() && !canSurvive(state,world,pos)?Blocks.AIR.defaultBlockState():state;}
    @Override public PushReaction getPistonPushReaction(BlockState state){return PushReaction.DESTROY;}
    @Override public net.minecraft.world.level.pathfinder.BlockPathTypes getBlockPathType(BlockState state,BlockGetter world,BlockPos pos,net.minecraft.world.entity.Mob entity){return net.minecraft.world.level.pathfinder.BlockPathTypes.OPEN;}
    @Override public BlockState rotate(BlockState state,Rotation rotation){return state.setValue(FACING,rotation.rotate(state.getValue(FACING)));}
    @Override public BlockState mirror(BlockState state,Mirror mirror){return state.rotate(mirror.getRotation(state.getValue(FACING)));}
    @Override public VoxelShape getShape(BlockState state,BlockGetter world,BlockPos pos,CollisionContext context){
        switch(state.getValue(FACING)){
            case DOWN:return box(0,15.84,0,16,16,16);
            case EAST:return box(0,0,0,.16,16,16);
            case WEST:return box(15.84,0,0,16,16,16);
            case NORTH:return box(0,0,15.84,16,16,16);
            case SOUTH:return box(0,0,0,16,16,.16);
            default:return box(0,0,0,16,.16,16);
        }
    }
    @Override public void setPlacedBy(Level world,BlockPos pos,BlockState state,LivingEntity placer,ItemStack stack){
        if(!world.isClientSide && placer!=null && stack.getItem() instanceof ChestSigilItem && world.getBlockEntity(pos) instanceof PlacedSigilTile)
            ((PlacedSigilTile)world.getBlockEntity(pos)).install(((ChestSigilItem)stack.getItem()).kind,placer.getUUID());
    }
    @Override public InteractionResult use(BlockState state,Level world,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
        if (player.isSpectator() || !player.isAlive() || !player.getAbilities().mayBuild || !world.mayInteract(player, pos) || !player.mayUseItemAt(pos, hit.getDirection(), player.getItemInHand(hand))) return InteractionResult.PASS;
        ItemStack held=player.getItemInHand(hand);
        if(!(held.getItem() instanceof TaglockItem) || !TaglockItem.bound(held))return InteractionResult.PASS;
        if(!world.isClientSide && world.getBlockEntity(pos) instanceof PlacedSigilTile){
            PlacedSigilTile tile=(PlacedSigilTile)world.getBlockEntity(pos);boolean changed=tile.data.targets.toggle(held.getTag().getString("boundId"));
            if(changed)tile.setChanged();player.displayClientMessage(Component.translatable(changed?"message.bewitchment.chest_sigil_toggled":"message.bewitchment.chest_sigil_invalid"),true);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public ItemStack getCloneItemStack(BlockState state,HitResult hit,BlockGetter world,BlockPos pos,Player player){
        BlockEntity tile=world.getBlockEntity(pos);if(!(tile instanceof PlacedSigilTile) || ((PlacedSigilTile)tile).kind()==null)return ItemStack.EMPTY;
        return new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(((PlacedSigilTile)tile).kind().id())));
    }
    @Override public void animateTick(BlockState state,Level world,BlockPos pos,net.minecraft.util.RandomSource random){
        Direction face=state.getValue(FACING);double x=pos.getX()+.5-face.getStepX()*.49,y=pos.getY()+.5-face.getStepY()*.49,z=pos.getZ()+.5-face.getStepZ()*.49;
        world.addParticle(DustParticleOptions.REDSTONE,x,y,z,0,0,0);
    }
}


