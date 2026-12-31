package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.UUID;

/**
 * Restore (or salt) at most one 64 by 64 layer per tick. Positions are relative to the focal glyph.
 */
public final class NatureBlessing {
    private static final int LAYER_SIZE = 64 * 64;
    private static final int UPWARD_RANGE = 256;
    private final BlockPos center;
    private final UUID owner;
    private final boolean salt;
    private final int firstY;
    private final int endY;
    private int cursor;

    NatureBlessing(BlockPos center, UUID owner, LevelHeightAccessor height, boolean salt) {
        this(
                center,
                owner,
                salt,
                Math.max(height.getMinBuildHeight(), center.getY() - (salt ? 60 : 64)),
                Math.min(height.getMaxBuildHeight(), center.getY() + UPWARD_RANGE));
    }

    private NatureBlessing(BlockPos center, UUID owner, boolean salt, int firstY, int endY) {
        this.center = center.immutable();
        this.owner = owner;
        this.salt = salt;
        this.firstY = firstY;
        this.endY = endY;
    }

    static boolean inCircle(int x, int z) {
        return x > -32 && x < 32 && z > -32 && z < 32 && x * x + z * z < 32 * 32;
    }

    private boolean converts(Block block) {
        if (!salt) return block == Blocks.COARSE_DIRT || block == Blocks.PODZOL;
        return block == Blocks.DIRT
                || block == Blocks.PODZOL
                || block == Blocks.GRASS_BLOCK
                || block == Blocks.DIRT_PATH
                || block == Blocks.MYCELIUM
                || block == Blocks.FARMLAND;
    }

    boolean salted() {
        return salt;
    }

    UUID owner() {
        return owner;
    }

    private int total() {
        return LAYER_SIZE * (endY - firstY);
    }

    boolean finished() {
        return cursor >= total();
    }

    void stop() {
        cursor = total();
    }

    void tick(ServerLevel world, Player caster) {
        if (!caster.isAlive()
                || caster.isSpectator()
                || !caster.getAbilities().mayBuild
                || !owner.equals(caster.getUUID())) return;
        var replacement = (salt ? Blocks.COARSE_DIRT : Blocks.DIRT).defaultBlockState();
        int limit = Math.min(total(), cursor + LAYER_SIZE);
        while (cursor < limit) {
            // Commit the cursor before placement callbacks, including ones that stop this job.
            int index = cursor++;
            int x = index % 64 - 32;
            int z = index / 64 % 64 - 32;
            if (!inCircle(x, z)) continue;
            BlockPos pos =
                    new BlockPos(center.getX() + x, firstY + index / LAYER_SIZE, center.getZ() + z);
            if (!world.isOutsideBuildHeight(pos)
                    && LoadedChunks.at(world, pos)
                    && world.getWorldBorder().isWithinBounds(pos)
                    && converts(world.getBlockState(pos).getBlock())
                    && world.mayInteract(caster, pos)
                    && caster.mayUseItemAt(pos, Direction.UP, ItemStack.EMPTY)) {
                world.setBlock(pos, replacement, 3);
            }
        }
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Version", 2);
        tag.putBoolean("Salt", salt);
        tag.putUUID("Owner", owner);
        tag.putInt("Cursor", cursor);
        tag.putInt("FirstY", firstY);
        tag.putInt("EndY", endY);
        return tag;
    }

    static NatureBlessing read(BlockPos center, CompoundTag tag) {
        if (!tag.hasUUID("Owner")
                || !tag.contains("Cursor", Tag.TAG_INT)
                || !tag.contains("Salt", Tag.TAG_BYTE)) return null;
        boolean salt = tag.getBoolean("Salt");
        int firstY, endY;
        int lowerLimit = center.getY() - (salt ? 60 : 64);
        if (tag.getInt("Version") == 1) {
            // A legacy cursor counts from the old world floor, even in a taller upgraded dimension.
            firstY = Math.max(0, lowerLimit);
            endY = 256;
        } else if (tag.getInt("Version") == 2
                && tag.contains("FirstY", Tag.TAG_INT)
                && tag.contains("EndY", Tag.TAG_INT)) {
            firstY = tag.getInt("FirstY");
            endY = tag.getInt("EndY");
        } else return null;
        if (firstY < lowerLimit
                || firstY > center.getY()
                || endY <= center.getY()
                || endY > center.getY() + UPWARD_RANGE) return null;
        var job = new NatureBlessing(center, tag.getUUID("Owner"), salt, firstY, endY);
        job.cursor = tag.getInt("Cursor");
        return job.cursor < 0 || job.finished() ? null : job;
    }
}
