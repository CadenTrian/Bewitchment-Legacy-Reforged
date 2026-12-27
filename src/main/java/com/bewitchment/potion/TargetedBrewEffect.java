package com.bewitchment.potion;

import com.bewitchment.entity.HellhoundEntity;
import com.bewitchment.entity.WerewolfEntity;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.advancements.Advancement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Witch;

import javax.annotation.Nullable;

/** Original targeted magic damage plus data-pack compatibility tags. */
public final class TargetedBrewEffect extends InstantenousMobEffect {
    public static final ResourceLocation ALTAR =
            ResourceLocation.parse("bewitchment:crafted_altar");
    private final boolean wolfsbane;

    public TargetedBrewEffect(boolean wolfsbane) {
        super(
                wolfsbane ? MobEffectCategory.BENEFICIAL : MobEffectCategory.HARMFUL,
                wolfsbane ? 0x3f00ff : 0xdc7f10);
        this.wolfsbane = wolfsbane;
    }

    public static void init() {}

    public static boolean legacyCanine(String name) {
        return name.contains("Werewolf")
                || name.endsWith("EntityCoyote")
                || name.endsWith("EntityFeralWolf")
                || name.endsWith("EntityFox");
    }

    public static boolean canine(
            boolean wolf,
            boolean fox,
            boolean werewolf,
            boolean hellhound,
            boolean tagged,
            String name) {
        return wolf || fox || werewolf || hellhound || tagged || legacyCanine(name);
    }

    public static boolean deviant(
            boolean illager, boolean witch, boolean advancedPlayer, boolean tagged) {
        return illager || witch || advancedPlayer || tagged;
    }

    public static float damage(int amplifier) {
        return 8F * UtilityBrewEffect.level(amplifier);
    }

    public static boolean witchPlayer(ServerPlayer player) {
        Advancement advancement = player.getServer().getAdvancements().getAdvancement(ALTAR);
        return advancement != null
                && player.getAdvancements().getOrStartProgress(advancement).isDone();
    }

    public boolean susceptible(LivingEntity target) {
        if (wolfsbane)
            return canine(
                    target instanceof Wolf,
                    target instanceof Fox,
                    target instanceof WerewolfEntity,
                    target instanceof HellhoundEntity,
                    target.getType().is(ModEntityTags.WOLFSBANE_WEAKNESS),
                    target.getClass().getName());
        return deviant(
                target instanceof AbstractIllager,
                target instanceof Witch,
                target instanceof ServerPlayer && witchPlayer((ServerPlayer) target),
                target.getType().is(ModEntityTags.DEVIANTS_DECOMPOSURE_WEAKNESS));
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
        if (target.level.isClientSide || !target.isAlive() || !susceptible(target)) return;
        // Legacy direct magic: no attacker attribution and no distance/intensity scaling.
        target.hurt(DamageSource.MAGIC, damage(amplifier));
    }
}
