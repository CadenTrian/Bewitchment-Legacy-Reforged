package com.bewitchment.combat;

import com.bewitchment.machine.FortuneData;
import com.bewitchment.machine.HostileFortuneEncounter;
import com.bewitchment.machine.VillagerFortunePlacement;
import com.bewitchment.registry.ModCreatures;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;

public final class HostileFortunes {
    public static EntityType<? extends Mob> type(FortuneData.Kind kind) {
        if (kind == FortuneData.Kind.MEET_ZOMBIE) return EntityType.ZOMBIE;
        if (kind == FortuneData.Kind.MEET_WITCH) return EntityType.WITCH;
        if (kind == FortuneData.Kind.MEET_SILVERFISH) return EntityType.SILVERFISH;
        if (kind == FortuneData.Kind.MEET_BLAZE) return EntityType.BLAZE;
        if (kind == FortuneData.Kind.MEET_CAMBION) return ModCreatures.CAMBION.get();
        if (kind == FortuneData.Kind.MEET_DRUDEN) return ModCreatures.DRUDEN.get();
        if (kind == FortuneData.Kind.MEET_SHADOW_PERSON) return ModCreatures.SHADOW_PERSON.get();
        if (kind == FortuneData.Kind.MEET_FEUERWURM) return ModCreatures.FEUERWURM.get();
        if (kind == FortuneData.Kind.MEET_BAFOMETYR) return ModCreatures.BAFOMETYR.get();
        if (kind == FortuneData.Kind.MEET_CLEAVER) return ModCreatures.CLEAVER.get();
        if (kind == FortuneData.Kind.MEET_DEMON) return ModCreatures.DEMON.get();
        if (kind == FortuneData.Kind.MEET_DIRE_WOLF) return EntityType.WOLF;
        return null;
    }

    public static Zombie.ZombieGroupData zombieData(boolean baby) {
        // Initialization must not spawn or take over a chicken before the encounter is accepted.
        return new Zombie.ZombieGroupData(baby, false);
    }

    public static boolean spawn(Player player, FortuneData.Kind kind) {
        if (!(player.level() instanceof ServerLevel) || !PlayerFortunes.eligible(player))
            return false;
        ServerLevel world = (ServerLevel) player.level();
        BlockPos origin = player.blockPosition();
        return HostileFortuneEncounter.execute(
                kind,
                world.getDifficulty().getId(),
                new HostileFortuneEncounter.Access() {
                    Mob entity;
                    BlockPos landing;

                    public boolean prepare() {
                        EntityType<? extends Mob> selected =
                                kind == FortuneData.Kind.MEET_DEMON && world.random.nextBoolean()
                                        ? ModCreatures.DEMONESS.get()
                                        : type(kind);
                        entity = selected.create(world);
                        if (entity == null) return false;
                        landing =
                                VillagerFortunePlacement.find(
                                        () ->
                                                VillagerFortunePlacement.candidate(
                                                        origin,
                                                        player.getRandom().nextGaussian(),
                                                        player.getRandom().nextGaussian()),
                                        pos -> FortuneEncounterSpace.fits(world, entity, pos));
                        if (landing == null) return false;
                        entity.moveTo(
                                landing.getX() + .5,
                                landing.getY(),
                                landing.getZ() + .5,
                                player.getRandom().nextInt(360),
                                0);
                        SpawnGroupData data =
                                entity instanceof Zombie
                                        ? zombieData(Zombie.getSpawnAsBabyOdds(world.random))
                                        : null;
                        entity.finalizeSpawn(
                                world,
                                world.getCurrentDifficultyAt(landing),
                                MobSpawnType.EVENT,
                                data,
                                null);
                        if (kind == FortuneData.Kind.MEET_DIRE_WOLF) entity.setTarget(player);
                        return FortuneEncounterSpace.fits(world, entity, landing);
                    }

                    public boolean insert() {
                        return world.addFreshEntity(entity);
                    }

                    public int roll() {
                        return player.getRandom().nextInt(10);
                    }

                    public void effect(MobEffectInstance effect) {
                        entity.addEffect(effect);
                    }
                });
    }

    private HostileFortunes() {}
}
