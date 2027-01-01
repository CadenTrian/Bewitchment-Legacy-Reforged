package com.bewitchment.potion;

import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.ForgeEventFactory;

import javax.annotation.Nullable;

/** Instant influence requires a real player owner; command/dispenser effects do not invent one. */
public final class InfluenceBrewEffect extends InstantenousMobEffect {
    private final boolean friendship;

    public InfluenceBrewEffect(boolean friendship) {
        super(
                friendship ? MobEffectCategory.BENEFICIAL : MobEffectCategory.HARMFUL,
                friendship ? 0xF4C2C2 : 0x660000);
        this.friendship = friendship;
    }

    @Override
    public void applyInstantenousEffect(
            @Nullable Entity source,
            @Nullable Entity owner,
            LivingEntity target,
            int amplifier,
            double intensity) {
        if (target.level().isClientSide || !(owner instanceof Player) || !target.isAlive()) return;
        Player player = (Player) owner;
        if (!CombatBrewRules.owner(
                true, player.isAlive(), player.isSpectator(), player.level() == target.level())) return;
        if (friendship) {
            if (CombatBrewRules.friendship(
                    target instanceof TamableAnimal, target.getClass().getName())) {
                TamableAnimal animal = (TamableAnimal) target;
                if (!ForgeEventFactory.onAnimalTame(animal, player)) animal.tame(player);
            }
        } else if (target != player) target.setLastHurtByMob(player);
    }
}
