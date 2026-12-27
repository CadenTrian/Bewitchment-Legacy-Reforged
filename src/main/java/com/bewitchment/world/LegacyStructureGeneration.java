package com.bewitchment.world;

import com.bewitchment.config.StructureGenerationConfig;
import com.bewitchment.world.LegacyStructureRules.Kind;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Random;

public final class LegacyStructureGeneration {
    private static final String NAME = "legacy_surface_structures";
    private static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, "bewitchment");
    private static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED =
            DeferredRegister.create(Registry.CONFIGURED_FEATURE_REGISTRY, "bewitchment");
    private static final DeferredRegister<PlacedFeature> PLACEMENTS =
            DeferredRegister.create(Registry.PLACED_FEATURE_REGISTRY, "bewitchment");
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE =
            FEATURES.register(NAME, SurfaceStructures::new);
    private static final RegistryObject<ConfiguredFeature<?, ?>> SURFACE =
            CONFIGURED.register(
                    NAME,
                    () ->
                            new ConfiguredFeature<>(
                                    FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> PLACED =
            PLACEMENTS.register(
                    NAME, () -> new PlacedFeature(Holder.direct(SURFACE.get()), List.of()));
    static final RegistryObject<StructureSafeLakes> SAFE_LAKE =
            FEATURES.register("structure_safe_lake", StructureSafeLakes::new);

    public static void register(IEventBus bus) {
        FEATURES.register(bus);
        CONFIGURED.register(bus);
        PLACEMENTS.register(bus);
        ModLoadingContext.get()
                .registerConfig(
                        ModConfig.Type.COMMON,
                        StructureGenerationConfig.SPEC,
                        "bewitchment-structures.toml");
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOW, LegacyStructureGeneration::biomes);
    }

    private static void biomes(BiomeLoadingEvent event) {
        for (var stage : GenerationStep.Decoration.values())
            event.getGeneration().getFeatures(stage).replaceAll(SAFE_LAKE.get()::protect);
        // Share one placement across all biomes. Runtime checks use the two actual surface biomes
        // and keep this last, after trees, moss, and other vegetation.
        event.getGeneration()
                .addFeature(
                        GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
                        Holder.direct(PLACED.get()));
    }

    private static final class SurfaceStructures extends Feature<NoneFeatureConfiguration> {
        private SurfaceStructures() {
            super(NoneFeatureConfiguration.CODEC);
        }

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel world = context.level();
            if (world.getLevel().dimension() != Level.OVERWORLD
                    || !StructureGenerationConfig.ENABLED.get()) return false;
            return generate(
                    world,
                    context.origin(),
                    context.random(),
                    StructurePlacementData.get(world.getLevel()));
        }
    }

    static boolean generate(
            WorldGenLevel world, BlockPos origin, Random random, StructurePlacementData data) {
        int x = origin.getX() & ~15;
        int z = origin.getZ() & ~15;
        boolean placed = false;
        for (Kind kind : Kind.values()) {
            if (random.nextDouble() >= StructureGenerationConfig.CHANCES.get(kind).get()) continue;
            int y = ground(world, x, z);
            if (y == -1) continue;
            BlockPos pos = new BlockPos(x, y, z);
            ResourceKey<Biome> biome = biome(world, pos);
            if (!eligible(biome, kind) || !eligible(biome(world, pos.offset(7, 0, 7)), kind))
                continue;
            boolean burned = kind == Kind.WICKERMAN && random.nextBoolean();
            String name = LegacyStructureRules.template(kind, biome.location().toString(), burned);
            Rotation rotation = kind == Kind.WICKERMAN ? Rotation.getRandom(random) : Rotation.NONE;
            placed |= placeTemplate(world, random, pos, kind, name, burned, rotation, data);
        }
        return placed;
    }

    private static ResourceKey<Biome> biome(WorldGenLevel world, BlockPos pos) {
        if (!world.hasChunkAt(pos)) return null;
        Holder<Biome> biome = world.getBiome(pos);
        return biome.unwrapKey()
                .orElseGet(
                        () ->
                                world.registryAccess()
                                        .registryOrThrow(Registry.BIOME_REGISTRY)
                                        .getResourceKey(biome.value())
                                        .orElse(null));
    }

    private static boolean eligible(ResourceKey<Biome> key, Kind kind) {
        return key != null
                && LegacyStructureRules.eligible(
                        kind,
                        BiomeDictionary.hasType(key, BiomeDictionary.Type.PLAINS),
                        BiomeDictionary.hasType(key, BiomeDictionary.Type.FOREST),
                        BiomeDictionary.hasType(key, BiomeDictionary.Type.BEACH),
                        key.location().toString());
    }

    private static int ground(WorldGenLevel world, int x, int z) {
        if (!world.hasChunk(x >> 4, z >> 4)) return -1;
        int surface = world.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) - 1;
        return LegacyStructureRules.groundY(
                world, surface, y -> world.getBlockState(new BlockPos(x, y, z)));
    }

    private static boolean writable(WorldGenLevel world, BoundingBox bounds) {
        // Shape updates can touch the next chunk even when the template fits in the current chunk.
        BoundingBox halo =
                new BoundingBox(
                        bounds.minX() - 1,
                        bounds.minY(),
                        bounds.minZ() - 1,
                        bounds.maxX() + 1,
                        bounds.maxY(),
                        bounds.maxZ() + 1);
        return LegacyStructureRules.writable(world, halo)
                && world.getWorldBorder()
                        .isWithinBounds(new BlockPos(bounds.minX(), bounds.minY(), bounds.minZ()))
                && world.getWorldBorder()
                        .isWithinBounds(new BlockPos(bounds.maxX(), bounds.maxY(), bounds.maxZ()));
    }

    static boolean placeTemplate(
            WorldGenLevel world,
            Random random,
            BlockPos ground,
            Kind kind,
            String name,
            boolean burned,
            Rotation rotation,
            StructurePlacementData data) {
        var template =
                world.getLevel()
                        .getStructureManager()
                        .get(ResourceLocation.fromNamespaceAndPath("bewitchment", name))
                        .orElse(null);
        if (template == null
                || template.getSize().getX() <= 0
                || template.getSize().getY() <= 0
                || template.getSize().getZ() <= 0) return false;
        var settings =
                new StructurePlaceSettings()
                        .setRotation(rotation)
                        .setIgnoreEntities(false)
                        .setRandom(random);
        BlockPos base = ground.above(LegacyStructureRules.offset(kind, burned));
        BoundingBox bounds = template.getBoundingBox(settings, base);
        if (!writable(world, bounds)) return false;
        for (int x : new int[] {bounds.minX(), bounds.maxX()})
            for (int z : new int[] {bounds.minZ(), bounds.maxZ()})
                if (!LegacyStructureRules.levelCorner(ground.getY(), ground(world, x, z)))
                    return false;

        settings.setBoundingBox(bounds);
        if (!data.place(
                bounds, true, () -> template.placeInWorld(world, base, base, settings, random, 2)))
            return false;
        if (kind == Kind.WICKERMAN && !burned) {
            inhabitant(world, base, settings, EntityType.VILLAGER, new Vec3(6, 10, 3));
            int animals = random.nextInt(5);
            for (int i = 0; i < animals; i++)
                inhabitant(world, base, settings, animal(random.nextInt(8)), new Vec3(6, 6, 3));
        }
        return true;
    }

    public static EntityType<?> animal(int index) {
        return switch (index) {
            case 0 -> EntityType.COW;
            case 1 -> EntityType.PIG;
            case 2 -> EntityType.SHEEP;
            case 3 -> EntityType.CHICKEN;
            case 4 -> EntityType.HORSE;
            case 5 -> EntityType.MULE;
            case 6 -> EntityType.DONKEY;
            case 7 -> EntityType.RABBIT;
            default -> throw new IllegalArgumentException("Animal choice outside 0..7");
        };
    }

    private static void inhabitant(
            WorldGenLevel world,
            BlockPos base,
            StructurePlaceSettings settings,
            EntityType<?> type,
            Vec3 local) {
        Vec3 pos =
                StructureTemplate.transformedVec3d(settings, local)
                        .add(base.getX(), base.getY(), base.getZ());
        BlockPos block = new BlockPos(pos);
        if (world.isOutsideBuildHeight(block)
                || !world.hasChunkAt(block)
                || !settings.getBoundingBox().isInside(block)) return;
        Entity entity = type.create(world.getLevel());
        if (entity == null) return;
        entity.moveTo(pos.x, pos.y, pos.z, 0, 0);
        // Saved Cambions already carry equipment. Only new Wickerman occupants need initialization.
        if (entity instanceof Mob mob)
            mob.finalizeSpawn(
                    world, world.getCurrentDifficultyAt(block), MobSpawnType.STRUCTURE, null, null);
        world.addFreshEntity(entity);
    }

    private LegacyStructureGeneration() {}
}
