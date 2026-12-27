package com.bewitchment.combat;

import com.bewitchment.machine.FortuneData;
import com.bewitchment.machine.FortuneExecution;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;

/** Server adapter for conditional fortunes; does not own or replace pending state. */
public final class FortuneEffects {
    public static void apply(Player player, FortuneData.Kind kind) {
        if (!(player.level instanceof ServerLevel) || !PlayerFortunes.eligible(player)) return;
        ServerLevel world = (ServerLevel) player.level;
        FortuneExecution.apply(
                kind,
                new FortuneExecution.Access() {
                    public boolean hasCreditedAttacker() {
                        return player.getKillCredit() != null;
                    }

                    public boolean rainingAtPlayer() {
                        return world.isRainingAt(player.blockPosition());
                    }

                    public int difficulty() {
                        return world.getDifficulty().getId();
                    }

                    public void effect(MobEffectInstance effect) {
                        player.addEffect(effect);
                    }

                    public void visualLightning() {
                        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(world);
                        if (bolt != null) {
                            bolt.moveTo(player.getX(), player.getY(), player.getZ());
                            bolt.setVisualOnly(true);
                            world.addFreshEntity(bolt);
                        }
                    }

                    // Legacy damage is independent of whether the visual entity is inserted.
                    public void lightningDamage(float amount) {
                        player.hurt(DamageSource.LIGHTNING_BOLT, amount);
                    }

                    public void villager(boolean child) {
                        VillagerFortunes.spawn(player, child);
                    }

                    public void hostile(FortuneData.Kind kind) {
                        HostileFortunes.spawn(player, kind);
                    }

                    public void special(FortuneData.Kind kind) {
                        if (kind == FortuneData.Kind.DROP_ITEM) {
                            if (player
                                    instanceof net.minecraft.server.level.ServerPlayer serverPlayer)
                                serverPlayer.drop(true);
                        } else if (kind == FortuneData.Kind.MEET_PET) PetFortunes.spawn(player);
                        else
                            AnimalShowerFortunes.spawn(
                                    player, kind == FortuneData.Kind.CATS_AND_DOGS);
                    }
                });
    }

    private FortuneEffects() {}
}
