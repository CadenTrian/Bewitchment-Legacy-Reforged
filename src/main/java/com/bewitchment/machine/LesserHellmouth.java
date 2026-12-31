package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.util.RandomSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.phys.AABB;

import java.util.*;

/** The two vanilla creatures in the legacy Lesser Hellmouth pool. */
public final class LesserHellmouth {
    static String failure(boolean peaceful, boolean raining) {
        return peaceful ? "hellmouth_peaceful" : raining ? "no_rain" : null;
    }

    static String failure(ServerLevel world) {
        return failure(world.getDifficulty() == Difficulty.PEACEFUL, world.isRaining());
    }

    static int count(RandomSource random) {
        // Legacy rerolls its loop bound each iteration; it is not a uniform 2..5 roll.
        int count = 0;
        while (count < random.nextInt(4) + 2) count++;
        return count;
    }

    static EntityType<?> type(boolean pig) {
        return pig ? EntityType.ZOMBIFIED_PIGLIN : EntityType.MAGMA_CUBE;
    }

    static int offset(RandomSource random) {
        return random.nextInt(12) - 6;
    }

    static boolean overlaps(AABB box, List<Mob> planned) {
        for (Mob other : planned) if (box.intersects(other.getBoundingBox())) return true;
        return false;
    }

    static boolean fits(ServerLevel world, Mob entity, List<Mob> planned) {
        return !overlaps(entity.getBoundingBox(), planned)
                && RitualConjuration.clear(world, entity);
    }

    /**
     * Search only the existing column under the randomly chosen landing, including terrain below
     * sea level.
     */
    static BlockPos landing(ServerLevel world, BlockPos center) {
        BlockPos pos = center.offset(offset(world.random), 0, offset(world.random));
        if (world.isOutsideBuildHeight(pos)
                || !LoadedChunks.at(world, pos)
                || !world.getWorldBorder().isWithinBounds(pos)) return null;
        while (pos.getY() > world.getMinBuildHeight()) {
            if (world.getBlockState(pos.below()).getMaterial().blocksMotion()) return pos;
            pos = pos.below();
        }
        return null;
    }

    static boolean place(ServerLevel world, BlockPos center, Mob entity, List<Mob> planned) {
        BlockPos pos = landing(world, center);
        if (pos == null) return false;
        entity.moveTo(pos.getX() + .5, pos.getY(), pos.getZ() + .5, world.random.nextInt(360), 0);
        return fits(world, entity, planned);
    }

    static List<Mob> prepare(ServerLevel world, BlockPos center) {
        List<Mob> planned = new ArrayList<>();
        if (failure(world) != null) return planned;
        int count = count(world.random);
        for (int i = 0; i < count; i++) {
            Mob entity = (Mob) type(world.random.nextBoolean()).create(world);
            if (entity == null) continue;
            entity.moveTo(center.getX() + .5, center.getY(), center.getZ() + .5, 0, 0);
            // Initialize before testing the body: Magma Cube size is chosen here.
            SpawnGroupData group =
                    entity instanceof Zombie
                            ? new Zombie.ZombieGroupData(
                                    Zombie.getSpawnAsBabyOdds(world.random), false)
                            : null;
            entity.finalizeSpawn(
                    world,
                    world.getCurrentDifficultyAt(center),
                    MobSpawnType.MOB_SUMMONED,
                    group,
                    null);
            for (int attempt = 0; attempt < 16; attempt++) {
                if (place(world, center, entity, planned)) {
                    planned.add(entity);
                    break;
                }
            }
        }
        return planned;
    }

    static int spawn(ServerLevel world, List<Mob> planned) {
        return failure(world) == null ? CallOfTheWild.spawn(world, planned) : 0;
    }

    static void particles(ServerLevel world, BlockPos pos) {
        world.sendParticles(
                ParticleTypes.FLAME,
                pos.getX() + .5,
                pos.getY() + .5,
                pos.getZ() + .5,
                5,
                .5,
                .5,
                .5,
                .1);
    }

    private LesserHellmouth() {}
}
