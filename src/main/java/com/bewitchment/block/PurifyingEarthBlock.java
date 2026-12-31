package com.bewitchment.block;

import com.bewitchment.combat.MaterialEffects;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.*;
import net.minecraft.world.entity.*;
import net.minecraft.tags.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public final class PurifyingEarthBlock extends Block {
    public static final TagKey<EntityType<?>> WEREWOLVES = TagKey.create(net.minecraft.core.Registry.ENTITY_TYPE_REGISTRY, ResourceLocation.fromNamespaceAndPath("bewitchment", "werewolves"));
    public PurifyingEarthBlock() { super(Properties.copy(Blocks.DIRT)); }
    public static boolean shouldIgnite(boolean silverWeak, boolean werewolf, boolean coldWeak, boolean burning) {
        return silverWeak && !werewolf || coldWeak && !burning;
    }
    @Override public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
        if (!world.isClientSide && entity instanceof LivingEntity && shouldIgnite(entity.getType().is(MaterialEffects.SILVER_WEAK),
                entity.getType().is(WEREWOLVES), entity.getType().is(MaterialEffects.COLD_IRON_WEAK), entity.isOnFire())) entity.setSecondsOnFire(25);
        super.stepOn(world, pos, state, entity);
    }
    @Override public void animateTick(BlockState state, Level world, BlockPos pos, net.minecraft.util.RandomSource random) {
        for (int i = 0; i < 16; i++) if (random.nextBoolean()) world.addParticle(
                new net.minecraft.core.particles.DustParticleOptions(new com.mojang.math.Vector3f(1, 1, 1), 1),
                pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0, 0, 0);
    }
}
