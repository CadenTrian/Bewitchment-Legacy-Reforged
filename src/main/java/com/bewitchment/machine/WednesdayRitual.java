package com.bewitchment.machine;

import net.minecraft.util.RandomSource;
import com.bewitchment.registry.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.phys.Vec3;

import java.util.*;
import java.util.function.*;

/** Optional legacy toad shower. Final elevated bodies are checked before insertion. */
public final class WednesdayRitual {
    static <T> List<T> plan(RandomSource random, Supplier<T> create, BiPredicate<T, List<T>> place) {
        List<T> planned = new ArrayList<>();
        for (int i = 0; i < random.nextInt(128) + 64; i++) {
            T candidate = create.get();
            if (candidate == null) continue;
            for (int attempt = 0; attempt < 16; attempt++)
                if (place.test(candidate, Collections.unmodifiableList(planned))) {
                    planned.add(candidate);
                    break;
                }
        }
        return planned;
    }

    private static Mob create(ServerLevel world, BlockPos center) {
        Mob entity = ModCreatures.TOAD.get().create(world);
        if (entity == null) return null;
        entity.moveTo(center.getX() + .5, center.getY(), center.getZ() + .5, 0, 0);
        entity.finalizeSpawn(
                world, world.getCurrentDifficultyAt(center), MobSpawnType.MOB_SUMMONED, null, null);
        return entity;
    }

    private static boolean place(
            ServerLevel world, BlockPos center, Mob entity, List<Mob> planned) {
        BlockPos landing = LesserHellmouth.landing(world, center);
        if (landing == null) return false;
        entity.moveTo(landing.getX() + .5, landing.getY(), landing.getZ() + .5, 0, 0);
        if (!LesserHellmouth.fits(world, entity, Collections.emptyList())) return false;
        entity.moveTo(
                entity.getX(),
                entity.getY() + WednesdayRules.height(world.random),
                entity.getZ(),
                world.random.nextInt(360),
                0);
        return LesserHellmouth.fits(world, entity, planned);
    }

    static List<Mob> prepare(ServerLevel world, BlockPos center) {
        return plan(
                world.random,
                () -> create(world, center),
                (entity, planned) -> place(world, center, entity, planned));
    }

    private static void decorate(ServerLevel world, Mob entity) {
        entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, Integer.MAX_VALUE, 9));
        entity.addEffect(
                new MobEffectInstance(
                        ModEffects.WEDNESDAY.get(), WednesdayRules.lifetime(world.random)));
        entity.setDeltaMovement(
                entity.getDeltaMovement()
                        .add(
                                new Vec3(
                                        WednesdayRules.velocity(world.random),
                                        WednesdayRules.velocity(world.random),
                                        WednesdayRules.velocity(world.random))));
    }

    static int spawn(ServerLevel world, List<Mob> planned) {
        // Install expiry before insertion, so even an insertion hook sees a temporary toad.
        for (Mob entity : planned) decorate(world, entity);
        return CallOfTheWild.spawn(world, planned);
    }

    static void tick(ServerLevel world, BlockPos center) {
        for (int i = 0; i < 10; i++) {
            double x = world.random.nextGaussian() * .5,
                    y = world.random.nextGaussian() * .5,
                    z = world.random.nextGaussian() * .5;
            world.sendParticles(
                    ParticleTypes.ITEM_SLIME,
                    center.getX() + .5 + x,
                    center.getY() + .5 + y,
                    center.getZ() + .5 + z,
                    0,
                    .6 * x,
                    .6 * y,
                    .6 * z,
                    1);
        }
        if (!WednesdayRules.extra(world.getGameTime(), world.random)) return;
        Mob entity = create(world, center);
        if (entity == null) return;
        for (int attempt = 0; attempt < 16; attempt++)
            if (place(world, center, entity, Collections.emptyList())) {
                spawn(world, Collections.singletonList(entity));
                break;
            }
    }

    private WednesdayRitual() {}
}
