package com.bewitchment.combat;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.AnimalShowerRules;
import com.bewitchment.registry.ModEffects;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ServerLevelData;

/** Bounded loaded-column search and final elevated collision check. */
public final class AnimalShowerFortunes {
    public static void spawn(Player player, boolean catsAndDogs) {
        if (!(player.level instanceof ServerLevel) || !PlayerFortunes.eligible(player)) return;
        ServerLevel world = (ServerLevel) player.level;
        if (catsAndDogs
                && world.dimensionType().hasSkyLight()
                && !world.dimensionType().hasCeiling()) {
            world.setWeatherParameters(0, 2000, true, true);
            ((ServerLevelData) world.getLevelData()).setThunderTime(3000);
        }
        int count = AnimalShowerRules.count(world.random);
        for (int i = 0; i < count; i++) {
            EntityType<? extends Mob> type =
                    catsAndDogs
                            ? (world.random.nextBoolean() ? EntityType.WOLF : EntityType.OCELOT)
                            : (world.random.nextBoolean() ? EntityType.PIG : EntityType.COW);
            Mob entity = type.create(world);
            if (entity == null) continue;
            boolean placed = false;
            for (int attempt = 0; attempt < 16; attempt++) {
                BlockPos pos =
                        new BlockPos(
                                        player.getX(),
                                        Mth.clamp(
                                                player.getY(),
                                                world.getMinBuildHeight() + 1,
                                                world.getMaxBuildHeight() - 2),
                                        player.getZ())
                                .offset(
                                        AnimalShowerRules.offset(world.random),
                                        0,
                                        AnimalShowerRules.offset(world.random));
                if (!LoadedChunks.at(world, pos)) continue;
                while (pos.getY() > world.getMinBuildHeight()
                        && !world.getBlockState(pos.below()).getMaterial().blocksMotion())
                    pos = pos.below();
                if (!FortuneEncounterSpace.fits(world, entity, pos)) continue;
                entity.moveTo(
                        entity.getX(),
                        entity.getY() + AnimalShowerRules.height(world.random),
                        entity.getZ(),
                        world.random.nextInt(360),
                        0);
                if (FortuneEncounterSpace.clear(world, entity)) {
                    placed = true;
                    break;
                }
            }
            if (!placed) continue;
            entity.finalizeSpawn(
                    world,
                    world.getCurrentDifficultyAt(entity.blockPosition()),
                    MobSpawnType.EVENT,
                    null,
                    null);
            if (!FortuneEncounterSpace.clear(world, entity)) continue;
            if (catsAndDogs) {
                entity.addEffect(
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, Integer.MAX_VALUE, 9));
                entity.addEffect(new MobEffectInstance(ModEffects.WEDNESDAY.get(), 60));
            } else entity.addEffect(new MobEffectInstance(MobEffects.HARM, Integer.MAX_VALUE, 9));
            world.addFreshEntity(entity);
        }
    }

    private AnimalShowerFortunes() {}
}
