package com.bewitchment.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.function.BiPredicate;
import java.util.function.IntFunction;

public final class LegacyStructureRules {
    public enum Kind {
        WICKERMAN,
        STONE_CIRCLE,
        MENHIR,
        CAMBION_HOME,
        CAMBION_HOME_MEDIUM
    }

    // An intentional legacy surface restriction, separate from the dimension build limits.
    private static final int MIN_SURFACE_Y = 32;

    public static boolean eligible(
            Kind kind, boolean plains, boolean forest, boolean beach, String biome) {
        return switch (kind) {
            case WICKERMAN -> plains || forest || beach;
            case STONE_CIRCLE -> plains || forest;
            case MENHIR -> plains || forest || !menhir(biome).equals("menhir1");
            case CAMBION_HOME, CAMBION_HOME_MEDIUM -> plains;
        };
    }

    private static String menhir(String biome) {
        return switch (biome) {
            case "minecraft:taiga" -> "menhir3";
                // The old giant tree taiga became old growth pine taiga in 1.18.
            case "minecraft:old_growth_pine_taiga", "minecraft:giant_tree_taiga" -> "menhir4";
            case "minecraft:snowy_taiga" -> "menhir5";
            default -> "menhir1";
        };
    }

    public static String template(Kind kind, String biome, boolean burned) {
        return switch (kind) {
            case WICKERMAN -> burned ? "burnedwickerman" : "wickerman";
            case STONE_CIRCLE -> "stonecircle1"; // Legacy nextInt(1) always chose the first circle.
            case MENHIR -> menhir(biome);
            case CAMBION_HOME -> "cambion1";
            case CAMBION_HOME_MEDIUM -> "cambionmedium1";
        };
    }

    public static int offset(Kind kind, boolean burned) {
        return switch (kind) {
            case WICKERMAN -> burned ? 0 : 1;
            case MENHIR, STONE_CIRCLE -> -1;
            default -> 0;
        };
    }

    public static boolean ground(Block block) {
        return block == Blocks.GRASS_BLOCK
                || block == Blocks.SAND
                || block == Blocks.SNOW_BLOCK
                || block == Blocks.SNOW
                || block == Blocks.GLASS
                || block == Blocks.MYCELIUM;
    }

    public static boolean levelCorner(int originY, int cornerY) {
        return originY >= MIN_SURFACE_Y && cornerY >= originY && cornerY <= originY + 2;
    }

    public static int groundY(
            LevelHeightAccessor world, int height, IntFunction<BlockState> stateAt) {
        int floor = Math.max(MIN_SURFACE_Y, world.getMinBuildHeight());
        for (int y = Math.min(world.getMaxBuildHeight() - 1, height); y >= floor; --y) {
            BlockState state = stateAt.apply(y);
            if (!state.getFluidState().isEmpty()) return -1;
            if (ground(state.getBlock())) return y;
        }
        return -1;
    }

    /** Check the entire footprint before reading its corners or placing any blocks or entities. */
    public static boolean available(
            LevelHeightAccessor world, BoundingBox box, BiPredicate<Integer, Integer> hasChunk) {
        if (world.isOutsideBuildHeight(box.minY()) || world.isOutsideBuildHeight(box.maxY()))
            return false;
        for (int x = box.minX() >> 4; x <= box.maxX() >> 4; ++x)
            for (int z = box.minZ() >> 4; z <= box.maxZ() >> 4; ++z)
                if (!hasChunk.test(x, z)) return false;
        return true;
    }

    static boolean writable(WorldGenLevel world, BoundingBox box) {
        if (!available(world, box, world::hasChunk)) return false;
        // FEATURES can read eight chunks out, but can only write one chunk out.
        if (world instanceof WorldGenRegion region) {
            var center = region.getCenter();
            if ((box.minX() >> 4) < center.x - 1
                    || (box.maxX() >> 4) > center.x + 1
                    || (box.minZ() >> 4) < center.z - 1
                    || (box.maxZ() >> 4) > center.z + 1) return false;
        }
        return world.ensureCanWrite(new BlockPos(box.minX(), box.minY(), box.minZ()))
                && world.ensureCanWrite(new BlockPos(box.maxX(), box.maxY(), box.maxZ()));
    }

    private LegacyStructureRules() {}
}
