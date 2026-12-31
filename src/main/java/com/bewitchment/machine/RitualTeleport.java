package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.item.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

import java.util.*;

/** Local teleportation to loaded destinations; the entire group is checked before movement. */
public final class RitualTeleport {
    public static AABB bounds(BlockPos center) {
        return new AABB(center).inflate(3);
    }

    public static BlockPos destination(ServerLevel world, ItemStack offering) {
        if (offering.getItem() instanceof WaystoneItem) {
            BlockPos pos = WaystoneItem.location(offering);
            return pos != null
                            && offering.getDamageValue() < 3
                            && world.dimension().location().equals(WaystoneItem.dimension(offering))
                    ? pos
                    : null;
        }
        if (offering.getItem() instanceof TaglockItem) {
            UUID id = PoppetItem.binding(offering);
            Entity target = id == null ? null : world.getEntity(id);
            return target != null && target.isAlive() ? target.blockPosition() : null;
        }
        return null;
    }

    public static final class Plan {
        private final ServerLevel world;
        private final BlockPos destination;
        private final List<Entity> travelers;

        Plan(ServerLevel world, BlockPos destination, List<Entity> travelers) {
            this.world = world;
            this.destination = destination;
            this.travelers = travelers;
        }

        public void move() {
            for (Entity entity : travelers) {
                world.playSound(
                        null,
                        entity.blockPosition(),
                        SoundEvents.ENDERMAN_TELEPORT,
                        SoundSource.PLAYERS,
                        1,
                        1);
                double x = destination.getX() + .5,
                        y = destination.getY(),
                        z = destination.getZ() + .5;
                if (entity instanceof ServerPlayer) {
                    ServerPlayer player = (ServerPlayer) entity;
                    player.connection.teleport(x, y, z, player.getYRot(), player.getXRot());
                } else entity.teleportTo(x, y, z);
                entity.fallDistance = 0;
                world.playSound(
                        null,
                        destination,
                        SoundEvents.ENDERMAN_TELEPORT,
                        SoundSource.PLAYERS,
                        1,
                        1);
            }
        }
    }

    static ItemStack soleOffering(SimpleContainer inputs) {
        ItemStack found = ItemStack.EMPTY;
        for (int i = 0; i < inputs.getContainerSize(); i++)
            if (!inputs.getItem(i).isEmpty()) {
                if (!found.isEmpty() || inputs.getItem(i).getCount() != 1) return ItemStack.EMPTY;
                found = inputs.getItem(i);
            }
        return found;
    }

    public static Plan prepare(ServerLevel world, BlockPos center, SimpleContainer inputs) {
        BlockPos destination = destination(world, soleOffering(inputs));
        if (destination == null
                || !WaystoneItem.validPosition(destination)
                || world.isOutsideBuildHeight(destination)
                || world.isOutsideBuildHeight(destination.below())
                || !LoadedChunks.at(world, destination)
                || !world.getBlockState(destination.below())
                        .isFaceSturdy(world, destination.below(), Direction.UP)) return null;
        List<Entity> travelers =
                world.getEntitiesOfClass(Entity.class, bounds(center), Entity::isAlive);
        if (travelers.isEmpty()) return null;
        for (Entity entity : travelers) {
            if (entity.isPassenger() || entity.isVehicle()) return null;
            AABB box =
                    entity.getBoundingBox()
                            .move(
                                    destination.getX() + .5 - entity.getX(),
                                    destination.getY() - entity.getY(),
                                    destination.getZ() + .5 - entity.getZ());
            if (!RitualConjuration.loadedSpace(world, box)
                    || world.getBlockCollisions(entity, box).iterator().hasNext()
                    || world.containsAnyLiquid(box)) return null;
        }
        return new Plan(world, destination, travelers);
    }

    public static ItemStack returnedOffering(SimpleContainer inputs, boolean creative) {
        ItemStack offering = soleOffering(inputs);
        return offering.getItem() instanceof WaystoneItem
                ? WaystoneItem.afterUse(offering, creative)
                : ItemStack.EMPTY;
    }

    private RitualTeleport() {}
}
