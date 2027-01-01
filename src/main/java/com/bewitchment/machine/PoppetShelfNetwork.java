package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.Bewitchment;
import com.bewitchment.item.PoppetItem;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;
import java.util.function.BooleanSupplier;

import javax.annotation.Nullable;

/** Rebuilt by tile onLoad; never loads chunks merely to look for protection. */
@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class PoppetShelfNetwork {
    private static final Map<Level, Set<BlockPos>> LOADED = new WeakHashMap<>();

    public static void add(Level world, BlockPos pos) {
        if (world != null && !world.isClientSide)
            LOADED.computeIfAbsent(world, key -> new LinkedHashSet<>()).add(pos.immutable());
    }

    public static void remove(Level world, BlockPos pos) {
        if (world == null || world.isClientSide) return;
        Set<BlockPos> shelves = LOADED.get(world);
        if (shelves != null) {
            shelves.remove(pos);
            if (shelves.isEmpty()) LOADED.remove(world);
        }
    }

    public static boolean spend(LivingEntity target, PoppetItem.Kind kind) {
        var payment = prepareCharge(target, kind);
        return payment != null && payment.getAsBoolean();
    }

    /**
     * Select one loaded shelf without consuming a charge. Revalidate it after external callbacks.
     */
    @Nullable
    public static BooleanSupplier prepareCharge(LivingEntity target, PoppetItem.Kind kind) {
        Level world = target.level();
        if (world.isClientSide) return null;
        Set<BlockPos> shelves = LOADED.get(world);
        if (shelves == null) return null;
        for (BlockPos pos : new ArrayList<>(shelves)) {
            if (!LoadedChunks.at(world, pos)) {
                remove(world, pos);
                continue;
            }
            BlockEntity tile = world.getBlockEntity(pos);
            if (!(tile instanceof PoppetShelfTile shelf) || tile.isRemoved()) {
                remove(world, pos);
                continue;
            }
            var payment = shelf.inventory.prepareCharge(kind, target.getUUID());
            if (payment != null) {
                return () ->
                        target.level() == world
                                && LOADED.get(world) == shelves
                                && shelves.contains(pos)
                                && !shelf.isRemoved()
                                && LoadedChunks.at(world, pos)
                                && world.getBlockEntity(pos) == shelf
                                && payment.getAsBoolean();
            }
        }
        return null;
    }

    @SubscribeEvent
    public static void unload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof Level && !((Level) event.getLevel()).isClientSide)
            LOADED.remove(event.getLevel());
    }

    private PoppetShelfNetwork() {}
}
