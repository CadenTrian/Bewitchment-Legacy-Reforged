package com.bewitchment.world;

import com.bewitchment.config.StructureGenerationConfig;
import com.bewitchment.world.LegacyStructureRules.Kind;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureEntityInfo;
import net.minecraft.world.phys.Vec3;

import net.minecraftforge.common.Tags;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class LegacyStructureGeneration {
    private static final String NAME = "legacy_surface_structures";
    private static final DeferredRegister<StructureProcessorType<?>> PROCESSORS =
            DeferredRegister.create(Registry.STRUCTURE_PROCESSOR_REGISTRY, "bewitchment");
    private static final RegistryObject<StructureProcessorType<FrameAnchor>> FRAME_ANCHOR =
            PROCESSORS.register("frame_anchor", () -> () -> FrameAnchor.CODEC);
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

    public static void register(FMLJavaModLoadingContext context) {
        var bus = context.getModEventBus();
        PROCESSORS.register(bus);
        FEATURES.register(bus);
        CONFIGURED.register(bus);
        PLACEMENTS.register(bus);
        context.registerConfig(
                ModConfig.Type.COMMON,
                StructureGenerationConfig.SPEC,
                "bewitchment-structures.toml");
    }

    // Forge transforms the entity position, but old structures also store a hanging entity's
    // absolute attachment coordinates. Minecraft 1.19 validates those while loading the entity.
    private static final class FrameAnchor extends StructureProcessor {
        static final FrameAnchor INSTANCE = new FrameAnchor();
        static final Codec<FrameAnchor> CODEC = Codec.unit(INSTANCE);

        @Override
        public StructureEntityInfo processEntity(
                LevelReader level, BlockPos origin, StructureEntityInfo raw, StructureEntityInfo placed,
                StructurePlaceSettings settings, StructureTemplate template) {
            if (!"minecraft:item_frame".equals(placed.nbt.getString("id"))) return placed;
            // Never mutate the cached template. Multiple chunks may place it concurrently.
            var tag = placed.nbt.copy();
            tag.putInt("TileX", placed.blockPos.getX());
            tag.putInt("TileY", placed.blockPos.getY());
            tag.putInt("TileZ", placed.blockPos.getZ());
            return new StructureEntityInfo(placed.pos, placed.blockPos, tag);
        }

        @Override
        protected StructureProcessorType<?> getType() {
            return FRAME_ANCHOR.get();
        }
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
            WorldGenLevel world, BlockPos origin, RandomSource random, StructurePlacementData data) {
        int x = origin.getX() & ~15;
        int z = origin.getZ() & ~15;
        boolean placed = false;
        for (Kind kind : Kind.values()) {
            if (random.nextDouble() >= StructureGenerationConfig.CHANCES.get(kind).get()) continue;
            int y = ground(world, x, z);
            if (y == -1) continue;
            BlockPos pos = new BlockPos(x, y, z);
            Holder<Biome> biome = biome(world, pos);
            if (!eligible(biome, kind) || !eligible(biome(world, pos.offset(7, 0, 7)), kind))
                continue;
            boolean burned = kind == Kind.WICKERMAN && random.nextBoolean();
            String name = LegacyStructureRules.template(kind, biome.unwrapKey().orElseThrow().location().toString(), burned);
            Rotation rotation = kind == Kind.WICKERMAN ? Rotation.getRandom(random) : Rotation.NONE;
            placed |= placeTemplate(world, random, pos, kind, name, burned, rotation, data);
        }
        return placed;
    }

    private static Holder<Biome> biome(WorldGenLevel world, BlockPos pos) {
        return LoadedChunks.at(world, pos) ? world.getBiome(pos) : null;
    }

    private static boolean eligible(Holder<Biome> biome, Kind kind) {
        return biome != null
                && biome.unwrapKey().isPresent()
                && LegacyStructureRules.eligible(
                        kind,
                        biome.is(Tags.Biomes.IS_PLAINS),
                        biome.is(BiomeTags.IS_FOREST),
                        biome.is(BiomeTags.IS_BEACH),
                        biome.unwrapKey().orElseThrow().location().toString());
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

    static StructurePlaceSettings placementSettings(Rotation rotation) {
        return new StructurePlaceSettings()
                .setRotation(rotation)
                .setIgnoreEntities(false)
                .addProcessor(FrameAnchor.INSTANCE);
    }

    static boolean placeTemplate(
            WorldGenLevel world,
            RandomSource random,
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
        var settings = placementSettings(rotation).setRandom(random);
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
                || !LoadedChunks.at(world, block)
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
