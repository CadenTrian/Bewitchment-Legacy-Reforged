package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.potion.CombatBrewRules;
import com.bewitchment.registry.ModEffects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class CombatBrewEvents {
    @SubscribeEvent
    public static void attack(LivingAttackEvent event) {
        LivingEntity target = event.getEntity();
        if (event.isCanceled()
                || target.level().isClientSide
                || !(event.getSource().getDirectEntity() instanceof Projectile)) return;
        MobEffectInstance effect = target.getEffect(ModEffects.DEFLECTION.get());
        if (effect == null) return;
        Entity projectile = event.getSource().getDirectEntity();
        projectile.setDeltaMovement(
                CombatBrewRules.deflect(projectile.getDeltaMovement(), effect.getAmplifier()));
        projectile.hasImpulse = true;
        projectile.hurtMarked = true;
        event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void damage(LivingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (event.isCanceled()
                || !(target.level() instanceof ServerLevel)
                || !CombatBrewRules.trigger(
                        event.getAmount(),
                        LegacyDamage.isMagic(event.getSource()),
                        event.getSource().is(DamageTypeTags.IS_PROJECTILE))) return;
        MobEffectInstance effect = target.getEffect(ModEffects.VOLATILITY.get());
        if (effect == null) return;
        ServerLevel world = (ServerLevel) target.level();
        float amount = CombatBrewRules.blast(effect.getAmplifier());
        CombatBrewRules.detonate(
                () -> {
                    List<LivingEntity> victims =
                            world.getEntitiesOfClass(
                                    LivingEntity.class,
                                    target.getBoundingBox().inflate(3),
                                    LivingEntity::isAlive);
                    // Clear the whole snapshot before publishing damage, preventing order-dependent
                    // chains.
                    target.removeEffect(ModEffects.VOLATILITY.get());
                    for (LivingEntity victim : victims)
                        if (victim != target) victim.removeEffect(ModEffects.VOLATILITY.get());
                    world.playSound(
                            null,
                            target.blockPosition(),
                            SoundEvents.GENERIC_EXPLODE,
                            SoundSource.NEUTRAL,
                            1,
                            1);
                    world.sendParticles(
                            ParticleTypes.EXPLOSION_EMITTER,
                            target.getX(),
                            target.getY(),
                            target.getZ(),
                            1,
                            0,
                            0,
                            0,
                            0);
                    for (LivingEntity victim : victims)
                        victim.hurt(target.damageSources().explosion(target, target), amount);
                });
    }

    private CombatBrewEvents() {}
}
