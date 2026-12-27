package com.bewitchment.world;

import com.bewitchment.Bewitchment;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.*;
import java.util.List;

public final class ElderWorldGeneration {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, Bewitchment.MOD_ID);
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED = DeferredRegister.create(Registry.CONFIGURED_FEATURE_REGISTRY, Bewitchment.MOD_ID);
    public static final DeferredRegister<PlacedFeature> PLACED = DeferredRegister.create(Registry.PLACED_FEATURE_REGISTRY, Bewitchment.MOD_ID);
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> WILD = FEATURES.register("elder_forest", WildElder::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> TREE = CONFIGURED.register("elder", ElderTreeGrower::createFeature);
    public static final RegistryObject<ConfiguredFeature<?, ?>> FOREST = CONFIGURED.register("elder_forest", () -> new ConfiguredFeature<>(WILD.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> FOREST_PLACED = PLACED.register("elder_forest", () -> new PlacedFeature(Holder.direct(FOREST.get()),
            List.of(InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG), BiomeFilter.biome())));

    public static void register(IEventBus bus) {
        FEATURES.register(bus);
        CONFIGURED.register(bus);
        PLACED.register(bus);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(ElderWorldGeneration::onBiomeLoading);
    }
    public static void onBiomeLoading(BiomeLoadingEvent event) {
        if (event.getCategory() == Biome.BiomeCategory.FOREST && WorldGenerationConfig.get().allowsBiome(event.getName()))
            event.getGeneration().addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, Holder.direct(FOREST_PLACED.get()));
    }
    /** Check the actual world, not only biome membership: dimensions can share forest biomes. */
    private static final class WildElder extends Feature<NoneFeatureConfiguration> {
        private WildElder() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var settings = WorldGenerationConfig.get();
            if (!settings.allowsDimension(context.level().getLevel().dimension().location())) return false;
            // Vanilla trunk placement can turn even water into dirt. Validate natural ground first.
            var world = context.level();
            var origin = context.origin();
            var soil = origin.below();
            if (world.isOutsideBuildHeight(origin) || world.isOutsideBuildHeight(soil)
                    || !world.hasChunkAt(origin) || !world.hasChunkAt(soil)) return false;
            var ground = world.getBlockState(soil);
            if (!world.getFluidState(origin).isEmpty() || !ground.getFluidState().isEmpty()
                    || !ground.canSustainPlant(world, soil, net.minecraft.core.Direction.UP,
                    (net.minecraftforge.common.IPlantable) com.bewitchment.registry.ModElder.SAPLING.get())) return false;
            double chance = settings.elderChance();
            if (chance <= 0 || (chance < 1 && context.random().nextFloat() >= chance)) return false;
            return ElderWorldGeneration.TREE.get().place(context.level(), context.chunkGenerator(), context.random(), context.origin());
        }
    }
    private ElderWorldGeneration() {}
}
