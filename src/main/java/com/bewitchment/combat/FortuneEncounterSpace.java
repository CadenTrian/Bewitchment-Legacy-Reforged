package com.bewitchment.combat;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.VillagerFortunePlacement;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;

/** Loaded, dry two-block landing shared by villager and small hostile encounters. */
final class FortuneEncounterSpace {
    static boolean fits(ServerLevel world, Mob entity, BlockPos pos) {
        if (!VillagerFortunePlacement.height(
                pos.getY(), world.getMinBuildHeight(), world.getMaxBuildHeight())) return false;
        entity.setPos(pos.getX() + .5, pos.getY(), pos.getZ() + .5);
        return clear(world, entity)
                && world.isEmptyBlock(pos)
                && world.isEmptyBlock(pos.above())
                && world.getBlockState(pos.below())
                        .isValidSpawn(world, pos.below(), entity.getType());
    }

    static boolean clear(ServerLevel world, Mob entity) {
        AABB box = entity.getBoundingBox();
        if (box.minY < world.getMinBuildHeight()
                || box.maxY > world.getMaxBuildHeight()
                || box.minX < world.getWorldBorder().getMinX()
                || box.maxX > world.getWorldBorder().getMaxX()
                || box.minZ < world.getWorldBorder().getMinZ()
                || box.maxZ > world.getWorldBorder().getMaxZ()) return false;
        // Guard every block touched by collision scans, including their neighboring cells.
        if (!LoadedChunks.cover(world,
                BlockPos.containing(box.minX - 1, box.minY - 1, box.minZ - 1),
                BlockPos.containing(box.maxX + 1, box.maxY + 1, box.maxZ + 1))) return false;
        // Vanilla noCollision omits pushable bodies, including the player receiving this fortune.
        return world.noCollision(entity)
                && !world.containsAnyLiquid(box)
                && world.getEntities(
                                entity,
                                box,
                                other ->
                                        other instanceof LivingEntity
                                                && other.isAlive()
                                                && !other.isSpectator())
                        .isEmpty();
    }

    private FortuneEncounterSpace() {}
}
