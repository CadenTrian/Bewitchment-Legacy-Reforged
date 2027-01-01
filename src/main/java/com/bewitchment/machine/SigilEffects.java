package com.bewitchment.machine;

import com.bewitchment.registry.ModEffects;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

/** Shared effect dispatch for chest, door, broom and placed sigils. */
public final class SigilEffects {
    public static boolean supported(SigilKind kind) {
        return kind != null;
    }

    /** Each activation owns fresh mutable effect instances. */
    public static List<MobEffectInstance> effects(SigilKind kind) {
        return switch (kind) {
            case MENDING -> List.of(new MobEffectInstance(MobEffects.REGENERATION, 100));
            case BINDING -> List.of(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 300, 5));
            case LUCK -> List.of(new MobEffectInstance(MobEffects.LUCK, 6000));
            case DISORIENTATION -> List.of(new MobEffectInstance(ModEffects.FEAR.get(), 300));
            case SHRIEKING -> List.of(new MobEffectInstance(MobEffects.CONFUSION, 100));
            case RUIN ->
                    List.of(
                            new MobEffectInstance(MobEffects.HUNGER, 200),
                            new MobEffectInstance(MobEffects.BLINDNESS, 200),
                            new MobEffectInstance(MobEffects.CONFUSION, 200),
                            new MobEffectInstance(MobEffects.WITHER, 200),
                            new MobEffectInstance(ModEffects.MAGIC_WEAKNESS.get(), 200));
            case BATTLE ->
                    List.of(
                            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200),
                            new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200),
                            new MobEffectInstance(ModEffects.RHINO_HIDE.get(), 1200));
            default -> List.of();
        };
    }

    public static boolean trigger(ChestSigilData data, LivingEntity target) {
        if (target == null
                || target.level().isClientSide
                || !target.isAlive()
                || target.isSpectator()
                || !supported(data.kind())
                || !data.trigger(target.getUUID())) return false;
        // The shared cooldown is already committed before effects invoke Forge callbacks.
        return apply(data.kind(), target);
    }

    /** Apply one eligible effect without a per-target cooldown; area pulses schedule themselves. */
    public static boolean apply(SigilKind kind, LivingEntity target) {
        if (!supported(kind)
                || target == null
                || target.level().isClientSide
                || !target.isAlive()
                || target.isSpectator()) return false;
        if (kind == SigilKind.PURITY) com.bewitchment.combat.PlayerCurses.purify(target);
        if (kind == SigilKind.SENTINEL) SentinelSigil.apply(target);
        if (kind == SigilKind.FAILURE) RitualInhibition.apply(target);
        if (kind == SigilKind.CLEANSING) {
            for (MobEffectInstance effect : new ArrayList<>(target.getActiveEffects()))
                if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL)
                    target.removeEffect(effect.getEffect());
        }
        for (MobEffectInstance effect : effects(kind)) target.addEffect(effect);
        if (kind == SigilKind.SHRIEKING && target instanceof Player player)
            player.playNotifySound(SoundEvents.GHAST_HURT, SoundSource.BLOCKS, 1, 1);
        return true;
    }

    private SigilEffects() {}
}
