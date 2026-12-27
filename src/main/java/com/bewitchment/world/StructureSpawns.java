package com.bewitchment.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.feature.StructureFeature;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

@Mod.EventBusSubscriber(modid = "bewitchment")
public final class StructureSpawns {
    // NaturalSpawner asks Forge again before spawning and checks list.contains(theChosenEntry).
    // SpawnerData compares by identity. Resolve registered types lazily and reuse the same entries.
    private static final Map<StructureSpawnRules.Entry, MobSpawnSettings.SpawnerData> SPAWNERS =
            new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void potentialSpawns(WorldEvent.PotentialSpawns event) {
        if (event.getMobCategory() != MobCategory.MONSTER
                || !(event.getWorld() instanceof ServerLevel level)
                || !CreatureSpawning.STRUCTURE_SPAWNS.get()) return;
        for (var site : StructureSpawnRules.Site.values()) {
            if (!StructureSpawnRules.eligible(
                    site,
                    level.dimension() == Level.OVERWORLD,
                    level.dimension() == Level.NETHER,
                    level.isDay(),
                    level.isRaining(),
                    level.getMoonPhase())) continue;
            if (!StructureSpawnRules.passesRoll(level.random.nextInt(100))
                    || !inside(
                            event.getPos(), structure(site), level.getChunkSource()::getChunkNow))
                continue;
            addPool(event, site);
        }
    }

    static void addPool(WorldEvent.PotentialSpawns event, StructureSpawnRules.Site site) {
        for (var entry : StructureSpawnRules.pool(site)) {
            if (CreatureSpawning.structureCreatureEnabled(entry.creature)) {
                event.addSpawnerData(
                        SPAWNERS.computeIfAbsent(
                                entry,
                                rule ->
                                        new MobSpawnSettings.SpawnerData(
                                                CreatureSpawning.structureCreature(rule.creature),
                                                rule.weight,
                                                rule.minCount,
                                                rule.maxCount)));
            }
        }
    }

    private static StructureFeature<?> structure(StructureSpawnRules.Site site) {
        return switch (site) {
            case FORTRESS -> StructureFeature.FORTRESS;
            case STRONGHOLD -> StructureFeature.STRONGHOLD;
            case VILLAGE -> StructureFeature.VILLAGE;
            case MINESHAFT -> StructureFeature.MINESHAFT;
        };
    }

    // StructureFeatureManager can load referenced chunks. Natural spawns may only inspect loaded
    // starts.
    static boolean inside(
            BlockPos pos,
            StructureFeature<?> structure,
            BiFunction<Integer, Integer, ? extends ChunkAccess> loadedChunk) {
        var chunk = loadedChunk.apply(pos.getX() >> 4, pos.getZ() >> 4);
        if (chunk == null) return false;
        // Since 1.18.2 each village or mineshaft variant has a separate configured structure key.
        for (var entry : chunk.getAllReferences().entrySet()) {
            if (entry.getKey().feature != structure) continue;
            for (long packed : entry.getValue()) {
                var startChunk = loadedChunk.apply(ChunkPos.getX(packed), ChunkPos.getZ(packed));
                if (startChunk == null) continue;
                var start = startChunk.getStartForFeature(entry.getKey());
                if (start != null
                        && start.isValid()
                        && start.getBoundingBox().isInside(pos)
                        && start.getPieces().stream()
                                .anyMatch(piece -> piece.getBoundingBox().isInside(pos)))
                    return true;
            }
        }
        return false;
    }

    private StructureSpawns() {}
}
