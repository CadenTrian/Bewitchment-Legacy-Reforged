package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.registry.ModCreatures;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.Comparator;

/** The same loaded-space checks apply before taking payment and immediately before insertion. */
public final class RitualConjuration {
    static boolean loadedSpace(ServerLevel world, AABB box) {
        var border = world.getWorldBorder();
        return box.minY >= world.getMinBuildHeight()
                && box.maxY <= world.getMaxBuildHeight()
                && box.minX >= border.getMinX()
                && box.maxX <= border.getMaxX()
                && box.minZ >= border.getMinZ()
                && box.maxZ <= border.getMaxZ()
                && LoadedChunks.cover(world,
                        BlockPos.containing(box.minX, box.minY, box.minZ),
                        BlockPos.containing(
                                Math.nextDown(box.maxX),
                                Math.nextDown(box.maxY),
                                Math.nextDown(box.maxZ)));
    }

    static boolean clear(ServerLevel world, Mob entity) {
        AABB box = entity.getBoundingBox();
        return loadedSpace(world, box)
                && world.noCollision(entity)
                && !world.containsAnyLiquid(box)
                && world.getEntities(
                                entity,
                                box,
                                e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator())
                        .isEmpty();
    }

    public static Mob prepare(RitualEffect effect, ServerLevel world, BlockPos pos) {
        if (!effect.conjuration()
                || world.getDifficulty() == Difficulty.PEACEFUL
                || world.isOutsideBuildHeight(pos)
                || !LoadedChunks.at(world, pos)) return null;
        EntityType<? extends Mob> type =
                switch (effect) {
                    case CONJURE_WITCH -> EntityType.WITCH;
                    case CONJURE_WITHER -> EntityType.WITHER;
                    case CONJURE_IMP -> ModCreatures.IMP.get();
                    case CONJURE_BAPHOMET -> ModCreatures.BAPHOMET.get();
                    case CONJURE_LEONARD -> ModCreatures.LEONARD.get();
                    case CONJURE_DEMON ->
                            world.random.nextBoolean()
                                    ? ModCreatures.DEMON.get()
                                    : ModCreatures.DEMONESS.get();
                    default ->
                            throw new IllegalArgumentException("Unexpected conjuration " + effect);
                };
        Mob entity = type.create(world);
        if (entity == null) return null;
        entity.moveTo(pos.getX() + .5, pos.getY(), pos.getZ() + .5, 0, 0);
        if (clear(world, entity)) return entity;
        entity.discard();
        return null;
    }

    public static boolean spawn(RitualEffect effect, ServerLevel world, BlockPos pos, Mob entity) {
        if (entity == null
                || entity.isRemoved()
                || entity.level() != world
                || world.getDifficulty() == Difficulty.PEACEFUL) return false;
        entity.moveTo(pos.getX() + .5, pos.getY(), pos.getZ() + .5, world.random.nextInt(360), 0);
        entity.finalizeSpawn(
                world, world.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null, null);
        if (entity instanceof WitherBoss wither) wither.makeInvulnerable();
        else if (effect == RitualEffect.CONJURE_WITCH && world.random.nextFloat() < .1F)
            entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 2, false, false));
        if (!clear(world, entity) || !world.addFreshEntity(entity)) {
            entity.discard();
            return false;
        }
        notifySummon(world, entity);
        return true;
    }

    static void notifySummon(ServerLevel world, Mob entity) {
        for (ServerPlayer player :
                world.getEntitiesOfClass(ServerPlayer.class, entity.getBoundingBox().inflate(50)))
            CriteriaTriggers.SUMMONED_ENTITY.trigger(player, entity);
    }

    static void sacrifice(LivingEntity victim, RitualEffect... effects) {
        if (!(victim.level() instanceof ServerLevel world)) return;
        Player player =
                world.players().stream()
                        .filter(
                                p ->
                                        p != victim
                                                && p.isAlive()
                                                && !p.isSpectator()
                                                && p.distanceToSqr(victim) < 100)
                        .min(Comparator.comparingDouble(p -> p.distanceToSqr(victim)))
                        .orElse(null);
        if (player == null) return;
        BlockPos center = victim.blockPosition();
        for (BlockPos pos :
                BlockPos.betweenClosed(center.offset(-2, -2, -2), center.offset(2, 2, 2))) {
            if (!LoadedChunks.at(world, pos) || !(world.getBlockEntity(pos) instanceof GlyphTile tile))
                continue;
            for (RitualEffect effect : effects) {
                if (tile.running()) break;
                tile.onSacrifice(player, effect);
            }
        }
    }

    static void particles(RitualEffect effect, ServerLevel world, BlockPos pos) {
        world.sendParticles(
                effect == RitualEffect.CONJURE_WITCH ? ParticleTypes.ENCHANT : ParticleTypes.FLAME,
                pos.getX() + .5,
                pos.getY() + .5,
                pos.getZ() + .5,
                effect == RitualEffect.CONJURE_WITCH ? 15 : 25,
                .5,
                .5,
                .5,
                .1);
    }

    private RitualConjuration() {}
}
