package com.bewitchment.block;

import net.minecraft.world.level.material.MapColor;
import com.bewitchment.registry.*;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.BlockHitResult;

/** Legacy hellfire is persistent, but never spreads or burns surrounding blocks. */
public final class HellfireBlock extends Block {
    public HellfireBlock() {
        super(Properties.of().mapColor(MapColor.FIRE).forceSolidOff().pushReaction(PushReaction.DESTROY).replaceable().noCollission().noOcclusion().strength(0).sound(SoundType.WOOL).lightLevel(state -> 15).noLootTable());
    }
    @Override public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return world.getBlockState(pos.below()).isSolidRender(world, pos.below());
    }
    @Override public BlockState updateShape(BlockState state, Direction face, BlockState neighbor, LevelAccessor world, BlockPos pos, BlockPos other) {
        return canSurvive(state, world, pos) ? state : Blocks.AIR.defaultBlockState();
    }
    @Override public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (!world.isClientSide && entity instanceof LivingEntity) {
            entity.hurt(entity.damageSources().inFire(), 2);
            entity.setSecondsOnFire(5);
            ((LivingEntity)entity).addEffect(new MobEffectInstance(ModEffects.HELLFIRE.get(), 200));
        }
    }
    @Override public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return BottledFireCollection.collect(world, pos, player, hand, hit, ModItems.BOTTLED_HELLFIRE);
    }

    @Override public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (random.nextBoolean()) world.addParticle(ParticleTypes.FLAME, pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0, 0, 0);
    }
    @Override public PushReaction getPistonPushReaction(BlockState state) { return PushReaction.DESTROY; }
}


