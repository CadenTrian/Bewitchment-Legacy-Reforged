package com.bewitchment.block;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.minecraft.world.entity.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.*;
import net.minecraft.world.level.*;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public final class MagicalPlantBlock extends BlueInkCapBlock {
    // Derived from 1.19.2 Material.STONE and Material.SAND, including Properties.copy chains.
    // The broad forge:stone and forge:ores tags also include infested stone and ancient debris.
    private static final TagKey<Block> TORCHWOOD_SOIL =
            BlockTags.create(ResourceLocation.parse("bewitchment:torchwood_soil"));

    private final boolean torchwood;
    public MagicalPlantBlock(boolean torchwood) {
        super(Properties.copy(Blocks.GRASS).sound(torchwood ? SoundType.WOOD : SoundType.GRASS).lightLevel(state -> torchwood ? 10 : 0));
        this.torchwood = torchwood;
    }
    @Override protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return super.mayPlaceOn(state, world, pos) || (torchwood && state.is(TORCHWOOD_SOIL));
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) { return torchwood ? super.getShape(state, world, pos, context) : Block.box(1.6, 0, 1.6, 14.4, 14.4, 14.4); }
    @Override public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (!torchwood && !world.isClientSide && entity instanceof LivingEntity) entity.setSecondsOnFire(10);
    }
    @Override public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (!torchwood && random.nextBoolean()) world.addParticle(ParticleTypes.FLAME, pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0, 0, 0);
    }
}
