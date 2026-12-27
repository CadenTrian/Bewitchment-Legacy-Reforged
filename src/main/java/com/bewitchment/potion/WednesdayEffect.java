package com.bewitchment.potion;

import com.bewitchment.machine.WednesdayRules;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/** Cosmetic explosion followed by legacy removal; no explosion or block damage. */
public final class WednesdayEffect extends MobEffect {
    public WednesdayEffect() {
        super(MobEffectCategory.HARMFUL, 0x00ff00);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return WednesdayRules.expires(duration);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level.isClientSide) return;
        ServerLevel world = (ServerLevel) entity.level;
        world.sendParticles(
                ParticleTypes.EXPLOSION_EMITTER,
                entity.getX(),
                entity.getY(),
                entity.getZ(),
                1,
                0,
                0,
                0,
                0);
        world.playSound(
                null,
                entity.blockPosition(),
                SoundEvents.GENERIC_EXPLODE,
                SoundSource.NEUTRAL,
                1,
                1);
        if (entity instanceof Player) entity.hurt(DamageSource.OUT_OF_WORLD, Integer.MAX_VALUE);
        else entity.discard();
    }
}
