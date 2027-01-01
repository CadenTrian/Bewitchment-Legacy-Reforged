package com.bewitchment.block;
import net.minecraft.world.level.material.MapColor;
import com.bewitchment.registry.ModRituals;
import net.minecraft.core.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
public final class GlyphBlock extends Block implements EntityBlock {
    @Override public net.minecraft.world.level.block.entity.BlockEntity newBlockEntity(BlockPos pos,BlockState state){return state.getValue(TYPE)==0?new com.bewitchment.machine.GlyphTile(pos,state):null;}
    @Override public net.minecraft.world.InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,net.minecraft.world.InteractionHand hand,BlockHitResult hit){
        if(state.getValue(TYPE)!=0||hand!=net.minecraft.world.InteractionHand.MAIN_HAND||player.isSpectator()||!player.getAbilities().mayBuild||!level.mayInteract(player,pos))return net.minecraft.world.InteractionResult.PASS;
        if(!level.isClientSide&&level.getBlockEntity(pos) instanceof com.bewitchment.machine.GlyphTile tile)tile.interact(player);
        return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
    }
    @Override public void onRemove(BlockState state,Level level,BlockPos pos,BlockState next,boolean moving){
        if(!state.is(next.getBlock())||state.getValue(TYPE)!=next.getValue(TYPE)){
            if(level.getBlockEntity(pos) instanceof com.bewitchment.machine.GlyphTile tile)tile.dropOfferings();
            level.removeBlockEntity(pos);
        }
        super.onRemove(state,level,pos,next,moving);
    }
     @Override public <T extends net.minecraft.world.level.block.entity.BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level,BlockState state,net.minecraft.world.level.block.entity.BlockEntityType<T> type){return !level.isClientSide&&type==com.bewitchment.machine.ModMachines.GLYPH.get()?(world,pos,block,tile)->((com.bewitchment.machine.GlyphTile)tile).tick():null;}
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 0, 3);
    public static final IntegerProperty LETTER = IntegerProperty.create("letter", 0, 5);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public GlyphBlock() {
        super(Properties.of().mapColor(MapColor.NONE).forceSolidOff().pushReaction(PushReaction.DESTROY).strength(5, 100).noCollission().noOcclusion().noLootTable());
        registerDefaultState(stateDefinition.any().setValue(TYPE, 1).setValue(LETTER, 0).setValue(FACING, Direction.NORTH));
    }
    public static int letter(BlockPos pos) { return (int)(Math.abs((long)pos.getX() + (long)pos.getZ() * 2) % 6); }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(TYPE, LETTER, FACING); }
    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) { return Block.box(0, 0, 0, 16, .04, 16); }
    @Override public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) { return world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP); }
    @Override public BlockState updateShape(BlockState state, Direction face, BlockState neighbor, LevelAccessor world, BlockPos pos, BlockPos from) {
        return face == Direction.DOWN && !canSurvive(state, world, pos) ? Blocks.AIR.defaultBlockState() : state;
    }
    @Override public boolean canBeReplaced(BlockState state, BlockPlaceContext context) { return state.getValue(TYPE) != 0; }
    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }
    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
    }
    @Override public PushReaction getPistonPushReaction(BlockState state) { return PushReaction.DESTROY; }
    @Override public ItemStack getCloneItemStack(BlockState state, HitResult hit, BlockGetter world, BlockPos pos, Player player) {
        int type = state.getValue(TYPE);
        return new ItemStack(type == 0 ? ModRituals.FOCAL_CHALK.get() : type == 2 ? ModRituals.FIERY_CHALK.get() : type == 3 ? ModRituals.PHASING_CHALK.get() : ModRituals.RITUAL_CHALK.get());
    }
    @Override public void animateTick(BlockState state, Level world, BlockPos pos, net.minecraft.util.RandomSource random) {
        int type = state.getValue(TYPE);
        if (type >= 2) world.addParticle(type == 2 ? net.minecraft.core.particles.ParticleTypes.FLAME : net.minecraft.core.particles.ParticleTypes.PORTAL,
                pos.getX() + .5 + random.nextGaussian() / 3, pos.getY() + .05, pos.getZ() + .5 + random.nextGaussian() / 3, 0, 0, 0);
    }

}


