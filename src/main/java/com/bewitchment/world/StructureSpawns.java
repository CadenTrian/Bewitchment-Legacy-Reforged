package com.bewitchment.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Predicate;

@Mod.EventBusSubscriber(modid = "bewitchment")
public final class StructureSpawns {
    // NaturalSpawner asks Forge again before spawning and checks list.contains(theChosenEntry).
    // SpawnerData compares by identity. Resolve registered types lazily and reuse the same entries.
    private static final Map<StructureSpawnRules.Entry, MobSpawnSettings.SpawnerData> SPAWNERS =
            new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void potentialSpawns(LevelEvent.PotentialSpawns event) {
        if (event.getMobCategory() != MobCategory.MONSTER
                || !(event.getLevel() instanceof ServerLevel level)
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
                            event.getPos(), structure(level, site), level.getChunkSource()::getChunkNow))
                continue;
            addPool(event, site);
        }
    }

    static void addPool(LevelEvent.PotentialSpawns event, StructureSpawnRules.Site site) {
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

    static Predicate<Structure> structure(ServerLevel level, StructureSpawnRules.Site site) {
        return switch (site) {
            case FORTRESS -> structure -> structure.type() == StructureType.FORTRESS;
            case STRONGHOLD -> structure -> structure.type() == StructureType.STRONGHOLD;
            case MINESHAFT -> structure -> structure.type() == StructureType.MINESHAFT;
            case VILLAGE -> {
                // Several unrelated structures use JIGSAW in 1.19. Only villages qualify.
                var registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
                yield structure -> registry.getResourceKey(structure)
                        .flatMap(registry::getHolder)
                        .map(holder -> holder.is(StructureTags.VILLAGE))
                        .orElse(false);
            }
        };
    }

    // StructureManager can load referenced chunks. Natural spawns may only inspect loaded
    // starts.
    static boolean inside(
            BlockPos pos,
            Predicate<Structure> structure,
            BiFunction<Integer, Integer, ? extends ChunkAccess> loadedChunk) {
        var chunk = loadedChunk.apply(pos.getX() >> 4, pos.getZ() >> 4);
        if (chunk == null) return false;
        // Since 1.18.2 each village or mineshaft variant has a separate configured structure key.
        for (var entry : chunk.getAllReferences().entrySet()) {
            if (!structure.test(entry.getKey())) continue;
            for (long packed : entry.getValue()) {
                var startChunk = loadedChunk.apply(ChunkPos.getX(packed), ChunkPos.getZ(packed));
                if (startChunk == null) continue;
                var start = startChunk.getStartForStructure(entry.getKey());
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
