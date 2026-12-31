package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;

/** Immediate boss summoning uses the same validation and equipment setup as a completed ritual. */
public final class BaphometConjuration {
    public enum Result {
        DAYTIME,
        PEACEFUL,
        UNLOADED,
        BLOCKED,
        REJECTED,
        SUMMONED
    }

    public static Result summon(ServerLevel level, BlockPos center) {
        return execute(level, center, true, RitualEffect.CONJURE_BAPHOMET);
    }

    public static Result check(ServerLevel level, BlockPos center) {
        return execute(level, center, false, RitualEffect.CONJURE_BAPHOMET);
    }

    public static Result execute(
            ServerLevel level, BlockPos center, boolean insert, RitualEffect effect) {
        if (effect != RitualEffect.CONJURE_BAPHOMET && effect != RitualEffect.CONJURE_DEMON)
            return Result.REJECTED;
        if (level.isDay()) return Result.DAYTIME;
        if (level.getDifficulty() == Difficulty.PEACEFUL) return Result.PEACEFUL;
        if (level.isOutsideBuildHeight(center)) return Result.BLOCKED;
        if (!LoadedChunks.at(level, center)) return Result.UNLOADED;
        var boss = RitualConjuration.prepare(effect, level, center);
        if (boss == null) return Result.BLOCKED;
        if (!insert) {
            boss.discard();
            return Result.SUMMONED;
        }
        return RitualConjuration.spawn(effect, level, center, boss)
                ? Result.SUMMONED
                : Result.REJECTED;
    }

    private BaphometConjuration() {}
}
