package com.bewitchment.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.LevelAccessor;

/** Non-loading probes for both live levels and the bounded region available during generation. */
public final class LoadedChunks {
    private LoadedChunks() {}

    /** Only the horizontal column matters here. Callers enforce their own placement heights. */
    public static boolean at(LevelAccessor level, BlockPos pos) {
        return level.hasChunk(SectionPos.blockToSectionCoord(pos.getX()),
                SectionPos.blockToSectionCoord(pos.getZ()));
    }

    /** The inclusive box must intersect build height and every touched column must be available. */
    public static boolean cover(LevelAccessor level, BlockPos min, BlockPos max) {
        if (max.getY() < level.getMinBuildHeight() || min.getY() >= level.getMaxBuildHeight())
            return false;
        int minX = SectionPos.blockToSectionCoord(min.getX());
        int minZ = SectionPos.blockToSectionCoord(min.getZ());
        int maxX = SectionPos.blockToSectionCoord(max.getX());
        int maxZ = SectionPos.blockToSectionCoord(max.getZ());
        for (int x = minX; x <= maxX; x++)
            for (int z = minZ; z <= maxZ; z++)
                if (!level.hasChunk(x, z)) return false;
        return true;
    }

    public static boolean around(LevelAccessor level, BlockPos center, int radius) {
        return cover(level, center.offset(-radius, -radius, -radius),
                center.offset(radius, radius, radius));
    }
}
