package com.bewitchment.world;

import com.bewitchment.entity.WerewolfRules;
import com.bewitchment.registry.ModCreatures;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.*;
import net.minecraftforge.event.world.BiomeLoadingEvent;

public final class CreatureSpawning {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue FEUERWURM_WEIGHT,
            BAFOMETYR_WEIGHT,
            CLEAVER_WEIGHT,
            HELLHOUND_WEIGHT,
            GHOST_WEIGHT,
            DRUDEN_WEIGHT,
            RAVEN_WEIGHT,
            OWL_WEIGHT,
            LIZARD_WEIGHT,
            TOAD_WEIGHT,
            SNAKE_WEIGHT,
            BLACK_DOG_WEIGHT,
            WEREWOLF_WEIGHT;
    public static final ForgeConfigSpec.BooleanValue STRUCTURE_SPAWNS,
            CAMBION_STRUCTURE_SPAWNS,
            SHADOW_STRUCTURE_SPAWNS;

    static {
        var builder = new ForgeConfigSpec.Builder();
        FEUERWURM_WEIGHT = builder.worldRestart().defineInRange("feuerwurmWeight", 3, 0, 1000);
        BAFOMETYR_WEIGHT = builder.worldRestart().defineInRange("bafometyrWeight", 1, 0, 1000);
        CLEAVER_WEIGHT = builder.worldRestart().defineInRange("cleaverWeight", 1, 0, 1000);
        HELLHOUND_WEIGHT = builder.worldRestart().defineInRange("hellhoundWeight", 6, 0, 1000);
        GHOST_WEIGHT = builder.worldRestart().defineInRange("ghostWeight", 3, 0, 1000);
        DRUDEN_WEIGHT = builder.worldRestart().defineInRange("drudenWeight", 1, 0, 1000);
        RAVEN_WEIGHT = builder.worldRestart().defineInRange("ravenWeight", 20, 0, 1000);
        OWL_WEIGHT = builder.worldRestart().defineInRange("owlWeight", 20, 0, 1000);
        LIZARD_WEIGHT = builder.worldRestart().defineInRange("lizardWeight", 6, 0, 1000);
        TOAD_WEIGHT = builder.worldRestart().defineInRange("toadWeight", 20, 0, 1000);
        SNAKE_WEIGHT = builder.worldRestart().defineInRange("snakeWeight", 20, 0, 1000);
        BLACK_DOG_WEIGHT = builder.worldRestart().defineInRange("blackDogWeight", 3, 0, 1000);
        WEREWOLF_WEIGHT = builder.worldRestart().defineInRange("werewolfWeight", 1, 0, 1000);
        STRUCTURE_SPAWNS =
                builder.comment(
                                "Enable legacy structure spawns. Zero creature weights also disable"
                                    + " the corresponding structure spawns.")
                        .worldRestart()
                        .define("structureSpawns", true);
        CAMBION_STRUCTURE_SPAWNS = builder.worldRestart().define("cambionStructureSpawns", true);
        SHADOW_STRUCTURE_SPAWNS =
                builder.worldRestart().define("shadowPersonStructureSpawns", true);
        SPEC = builder.build();
    }

    public static void register() {
        net.minecraftforge.fml.ModLoadingContext.get()
                .registerConfig(
                        net.minecraftforge.fml.config.ModConfig.Type.COMMON,
                        SPEC,
                        "bewitchment-creatures.toml");
        MinecraftForge.EVENT_BUS.addListener(CreatureSpawning::biome);
    }

    public static boolean eligible(net.minecraft.resources.ResourceLocation name) {
        return name != null
                && BiomeDictionary.hasType(
                        net.minecraft.resources.ResourceKey.create(
                                net.minecraft.core.Registry.BIOME_REGISTRY, name),
                        BiomeDictionary.Type.NETHER);
    }

    public static void biome(BiomeLoadingEvent event) {
        if (WEREWOLF_WEIGHT.get() > 0 && werewolfBiome(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.WEREWOLF.get(), WEREWOLF_WEIGHT.get(), 1, 4));
        if (BLACK_DOG_WEIGHT.get() > 0 && ghostBiome(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.BLACK_DOG.get(), BLACK_DOG_WEIGHT.get(), 1, 3));
        if (SNAKE_WEIGHT.get() > 0 && snakeBiome(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.CREATURE)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.SNAKE.get(), SNAKE_WEIGHT.get(), 1, 4));
        for (boolean toad : new boolean[] {false, true}) {
            int weight = toad ? TOAD_WEIGHT.get() : LIZARD_WEIGHT.get();
            if (weight > 0 && smallAnimalBiome(event.getName(), toad))
                event.getSpawns()
                        .getSpawner(MobCategory.CREATURE)
                        .add(
                                new MobSpawnSettings.SpawnerData(
                                        toad ? ModCreatures.TOAD.get() : ModCreatures.LIZARD.get(),
                                        weight,
                                        1,
                                        toad ? 4 : 2));
        }
        for (boolean owl : new boolean[] {false, true}) {
            int weight = owl ? OWL_WEIGHT.get() : RAVEN_WEIGHT.get();
            if (weight > 0 && birdBiome(event.getName(), owl))
                event.getSpawns()
                        .getSpawner(MobCategory.CREATURE)
                        .add(
                                new MobSpawnSettings.SpawnerData(
                                        owl ? ModCreatures.OWL.get() : ModCreatures.RAVEN.get(),
                                        weight,
                                        1,
                                        4));
        }
        if (DRUDEN_WEIGHT.get() > 0 && drudenBiome(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.DRUDEN.get(), DRUDEN_WEIGHT.get(), 1, 3));
        if (GHOST_WEIGHT.get() > 0 && ghostBiome(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.GHOST.get(), GHOST_WEIGHT.get(), 0, 2));
        if (HELLHOUND_WEIGHT.get() > 0 && eligible(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.HELLHOUND.get(), HELLHOUND_WEIGHT.get(), 1, 3));
        if (CLEAVER_WEIGHT.get() > 0 && eligible(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.CLEAVER.get(), CLEAVER_WEIGHT.get(), 0, 1));
        if (BAFOMETYR_WEIGHT.get() > 0 && eligible(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.BAFOMETYR.get(), BAFOMETYR_WEIGHT.get(), 0, 1));
        int weight = FEUERWURM_WEIGHT.get();
        if (weight > 0 && eligible(event.getName()))
            event.getSpawns()
                    .getSpawner(MobCategory.MONSTER)
                    .add(
                            new MobSpawnSettings.SpawnerData(
                                    ModCreatures.FEUERWURM.get(), weight, 1, 3));
    }

    public static void setup() {
        SpawnPlacements.register(
                ModCreatures.CAMBION.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != Difficulty.PEACEFUL
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.SHADOW_PERSON.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != Difficulty.PEACEFUL
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.WEREWOLF.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != Difficulty.PEACEFUL
                                && WerewolfRules.canSpawn(
                                        world.getLevel().isDay(), world.getLevel().getMoonPhase())
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.IMP.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != Difficulty.PEACEFUL
                                && world.getLevel().dimensionType().ultraWarm()
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.BLACK_DOG.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                                && !com.bewitchment.entity.BlackDogRules.vanishes(
                                        world.getLevel().isDay(),
                                        world.getLevel().isRaining(),
                                        false)
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.SNAKE.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(
                ModCreatures.LIZARD.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(
                ModCreatures.TOAD.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(
                ModCreatures.RAVEN.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(
                ModCreatures.OWL.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        !world.getLevel().isDay()
                                && net.minecraft.world.entity.animal.Animal.checkAnimalSpawnRules(
                                        type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.DRUDEN.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.GHOST.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.HELLHOUND.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                                && world.getLevel().dimensionType().ultraWarm()
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
        SpawnPlacements.register(
                ModCreatures.CLEAVER.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL);
        SpawnPlacements.register(
                ModCreatures.BAFOMETYR.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL);
        SpawnPlacements.register(
                ModCreatures.FEUERWURM.get(),
                SpawnPlacements.Type.ON_GROUND,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) ->
                        world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                                && world.getLevel().dimensionType().ultraWarm()
                                && Mob.checkMobSpawnRules(type, world, reason, pos, random));
    }

    public static boolean ghostBiome(net.minecraft.resources.ResourceLocation name) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return java.util.stream.Stream.of(
                        BiomeDictionary.Type.PLAINS,
                        BiomeDictionary.Type.WASTELAND,
                        BiomeDictionary.Type.FOREST,
                        BiomeDictionary.Type.SPOOKY,
                        BiomeDictionary.Type.MAGICAL)
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    public static boolean drudenBiome(net.minecraft.resources.ResourceLocation name) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return java.util.stream.Stream.of(
                        BiomeDictionary.Type.FOREST,
                        BiomeDictionary.Type.DENSE,
                        BiomeDictionary.Type.CONIFEROUS,
                        BiomeDictionary.Type.MAGICAL,
                        BiomeDictionary.Type.SPOOKY)
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    public static boolean birdBiome(net.minecraft.resources.ResourceLocation name, boolean owl) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return (owl
                        ? java.util.stream.Stream.of(
                                BiomeDictionary.Type.FOREST,
                                BiomeDictionary.Type.DENSE,
                                BiomeDictionary.Type.SPOOKY)
                        : java.util.stream.Stream.of(
                                BiomeDictionary.Type.PLAINS,
                                BiomeDictionary.Type.WASTELAND,
                                BiomeDictionary.Type.SPOOKY))
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    public static boolean smallAnimalBiome(
            net.minecraft.resources.ResourceLocation name, boolean toad) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return java.util.stream.Stream.of(
                        BiomeDictionary.Type.SWAMP,
                        BiomeDictionary.Type.JUNGLE,
                        toad ? BiomeDictionary.Type.WET : BiomeDictionary.Type.FOREST)
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    public static boolean snakeBiome(net.minecraft.resources.ResourceLocation name) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return java.util.stream.Stream.of(
                        BiomeDictionary.Type.PLAINS,
                        BiomeDictionary.Type.HILLS,
                        BiomeDictionary.Type.SANDY)
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    public static EntityType<?> structureCreature(StructureSpawnRules.Creature creature) {
        switch (creature) {
            case CLEAVER:
                return ModCreatures.CLEAVER.get();
            case BAFOMETYR:
                return ModCreatures.BAFOMETYR.get();
            case FEUERWURM:
                return ModCreatures.FEUERWURM.get();
            case HELLHOUND:
                return ModCreatures.HELLHOUND.get();
            case CAMBION:
                return ModCreatures.CAMBION.get();
            case SHADOW_PERSON:
                return ModCreatures.SHADOW_PERSON.get();
            case GHOST:
                return ModCreatures.GHOST.get();
            case BLACK_DOG:
                return ModCreatures.BLACK_DOG.get();
            default:
                throw new AssertionError(creature);
        }
    }

    public static boolean structureCreatureEnabled(StructureSpawnRules.Creature creature) {
        switch (creature) {
            case CLEAVER:
                return CLEAVER_WEIGHT.get() > 0;
            case BAFOMETYR:
                return BAFOMETYR_WEIGHT.get() > 0;
            case FEUERWURM:
                return FEUERWURM_WEIGHT.get() > 0;
            case HELLHOUND:
                return HELLHOUND_WEIGHT.get() > 0;
            case CAMBION:
                return CAMBION_STRUCTURE_SPAWNS.get();
            case SHADOW_PERSON:
                return SHADOW_STRUCTURE_SPAWNS.get();
            case GHOST:
                return GHOST_WEIGHT.get() > 0;
            case BLACK_DOG:
                return BLACK_DOG_WEIGHT.get() > 0;
            default:
                throw new AssertionError(creature);
        }
    }

    public static boolean werewolfBiome(net.minecraft.resources.ResourceLocation name) {
        if (name == null) return false;
        var key =
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.Registry.BIOME_REGISTRY, name);
        return java.util.stream.Stream.of(
                        BiomeDictionary.Type.FOREST,
                        BiomeDictionary.Type.CONIFEROUS,
                        BiomeDictionary.Type.SNOWY,
                        BiomeDictionary.Type.MAGICAL,
                        BiomeDictionary.Type.SPOOKY)
                .anyMatch(type -> BiomeDictionary.hasType(key, type));
    }

    private CreatureSpawning() {}
}
