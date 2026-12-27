package com.bewitchment.potion;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/** Original lethal magic hit on the final effect tick, through normal damage handling. */
public final class MortalCoilEffect extends MobEffect {
    public MortalCoilEffect() {
        super(MobEffectCategory.HARMFUL, 0x4B3621);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration == 1;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level.isClientSide) entity.hurt(DamageSource.MAGIC, Integer.MAX_VALUE);
    }
}
