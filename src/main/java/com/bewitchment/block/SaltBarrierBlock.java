package com.bewitchment.block;

import net.minecraft.world.level.material.MapColor;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Slime;
import com.bewitchment.registry.ModEntityTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.tags.TagKey;

import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;

import javax.annotation.Nullable;

/** A non-conductive salt line; legacy weakness targets are supplied by an entity tag. */
public final class SaltBarrierBlock extends Block {
    public static final BooleanProperty NORTH = BooleanProperty.create("north");
    public static final BooleanProperty EAST = BooleanProperty.create("east");
    public static final BooleanProperty SOUTH = BooleanProperty.create("south");
    public static final BooleanProperty WEST = BooleanProperty.create("west");
    public static final TagKey<EntityType<?>> BLOCKED = ModEntityTags.SALT_BARRIER_BLOCKED;
    public static final BooleanProperty NORTH_UP = BooleanProperty.create("north_up");
    public static final BooleanProperty EAST_UP = BooleanProperty.create("east_up");
    public static final BooleanProperty SOUTH_UP = BooleanProperty.create("south_up");
    public static final BooleanProperty WEST_UP = BooleanProperty.create("west_up");
    public static BooleanProperty connection(Direction direction, boolean up) {
        switch (direction) {
            case NORTH: return up ? NORTH_UP : NORTH;
            case EAST: return up ? EAST_UP : EAST;
            case SOUTH: return up ? SOUTH_UP : SOUTH;
            case WEST: return up ? WEST_UP : WEST;
            default: throw new IllegalArgumentException("Horizontal direction required");
        }
    }
    public static boolean blocks(boolean explicit, boolean living, boolean silver, boolean werewolf, boolean cold, boolean slime) {
        return explicit || slime || living && (silver && !werewolf || cold);
    }
    public static boolean blocks(Entity entity) {
        return entity != null && blocks(entity.getType().is(BLOCKED), entity instanceof LivingEntity,
                entity.getType().is(ModEntityTags.SILVER_WEAK), entity.getType().is(ModEntityTags.WEREWOLVES),
                entity.getType().is(ModEntityTags.COLD_IRON_WEAK), entity instanceof Slime);
    }
    private static final VoxelShape OUTLINE = Block.box(0, 0, 0, 16, 1, 16);

    public SaltBarrierBlock() {
        super(Properties.of().mapColor(MapColor.NONE).forceSolidOff().pushReaction(PushReaction.DESTROY).strength(0).sound(SoundType.SAND).noOcclusion().dynamicShape());
        registerDefaultState(stateDefinition.any().setValue(NORTH, false).setValue(EAST, false)
                .setValue(SOUTH, false).setValue(WEST, false).setValue(NORTH_UP, false).setValue(EAST_UP, false).setValue(SOUTH_UP, false).setValue(WEST_UP, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NORTH, EAST, SOUTH, WEST, NORTH_UP, EAST_UP, SOUTH_UP, WEST_UP);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        LevelReader world = context.getLevel();
        return connections(defaultBlockState(), world, pos);
    }

    /** Retain the original boolean connections in saved states; added UP flags default false. */
    public BlockState connections(BlockState state, BlockGetter world, BlockPos pos) {
        boolean headroom = !world.getBlockState(pos.above()).isRedstoneConductor(world, pos.above());
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos side = pos.relative(direction);
            BlockState neighbor = world.getBlockState(side);
            boolean rise = headroom && supports(world, side) && world.getBlockState(side.above()).is(this);
            boolean up = rise && neighbor.isFaceSturdy(world, side, direction.getOpposite());
            boolean connected = rise || neighbor.is(this) || !neighbor.isRedstoneConductor(world, side) && world.getBlockState(side.below()).is(this);
            state = state.setValue(connection(direction, false), connected).setValue(connection(direction, true), up);
        }
        return state;
    }

    private boolean supports(BlockGetter world, BlockPos pos) {
        return world.getBlockState(pos).isFaceSturdy(world, pos, Direction.UP) || world.getBlockState(pos).is(Blocks.HOPPER);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BlockPos below = pos.below();
        return supports(world, below);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                  LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (!canSurvive(state, world, pos)) return Blocks.AIR.defaultBlockState();
        return connections(state, world, pos);
    }

    @Override public void updateIndirectNeighbourShapes(BlockState state, LevelAccessor world, BlockPos pos, int flags, int depth) {
        if (depth <= 0) return;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            for (int dy : new int[]{-1, 1}) {
                BlockPos target = pos.relative(direction).offset(0, dy, 0);
                BlockState old = world.getBlockState(target);
                if (old.is(this)) {
                    BlockState next = old.canSurvive(world, target) ? connections(old, world, target) : Blocks.AIR.defaultBlockState();
                    if (next != old) Block.updateOrDestroy(old, next, world, target, flags, depth - 1);
                }
            }
        }
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        BlockState result = state;
        for (Direction direction : Direction.Plane.HORIZONTAL) for (boolean up : new boolean[]{false, true})
            result = result.setValue(connection(rotation.rotate(direction), up), state.getValue(connection(direction, up)));
        return result;
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState result = state;
        for (Direction direction : Direction.Plane.HORIZONTAL) for (boolean up : new boolean[]{false, true})
            result = result.setValue(connection(mirror.mirror(direction), up), state.getValue(connection(direction, up)));
        return result;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return OUTLINE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Entity entity = context instanceof EntityCollisionContext ? ((EntityCollisionContext) context).getEntity() : null;
        return blocks(entity) ? Shapes.box(0, world.getMinBuildHeight() - pos.getY(), 0,
                1, world.getMaxBuildHeight() - pos.getY(), 1) : Shapes.empty();
    }

    @Override
    public VoxelShape getOcclusionShape(BlockState state, BlockGetter world, BlockPos pos) {
        return Shapes.empty();
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.DESTROY;
    }

    @Override
    public BlockPathTypes getBlockPathType(BlockState state, BlockGetter world, BlockPos pos, @Nullable Mob entity) {
        return BlockPathTypes.BLOCKED;
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter world, BlockPos pos, BlockState state) {
        return new ItemStack(ModItems.SALT.get());
    }
}
