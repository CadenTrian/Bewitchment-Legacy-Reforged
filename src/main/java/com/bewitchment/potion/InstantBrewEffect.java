package com.bewitchment.potion;

import com.bewitchment.combat.MaterialEffects;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;

import javax.annotation.Nullable;

/** Both drinking and splash/cloud dispatch reach the same server-only action. */
public final class InstantBrewEffect extends InstantenousMobEffect {
    private final boolean holy;

    public InstantBrewEffect(boolean holy) {
        super(
                holy ? MobEffectCategory.BENEFICIAL : MobEffectCategory.HARMFUL,
                holy ? 0x7f7fff : 0x00c4ff);
        this.holy = holy;
    }

    @Override
    public void applyEffectTick(LivingEntity target, int amplifier) {
        applyInstantenousEffect(null, null, target, amplifier, 1);
    }

    @Override
    public void applyInstantenousEffect(
            @Nullable Entity source,
            @Nullable Entity owner,
            LivingEntity target,
            int amplifier,
            double intensity) {
        if (target.level.isClientSide) return;
        if (!holy) {
            target.removeEffect(MobEffects.INVISIBILITY);
            return;
        }
        boolean weak = target.getType().is(MaterialEffects.COLD_IRON_WEAK);
        if (DefensiveBrewEffects.holyTarget(
                target.getMobType() == MobType.UNDEAD, target.fireImmune(), weak))
            target.hurt(
                    source == null ? DamageSource.MAGIC : DamageSource.indirectMagic(source, owner),
                    DefensiveBrewEffects.holyDamage(amplifier));
        // The original Holy Water ignores splash-distance intensity.
    }
}
