package com.bewitchment.world;

import com.bewitchment.Bewitchment;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.*;

public final class ElderWorldGeneration {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, Bewitchment.MOD_ID);
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> WILD = FEATURES.register("elder_forest", WildElder::new);
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE = WorldgenFeatures.configured("elder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FOREST = WorldgenFeatures.configured("elder_forest");
    public static final ResourceKey<PlacedFeature> FOREST_PLACED = WorldgenFeatures.placed("elder_forest");

    public static void register(IEventBus bus) {
        FEATURES.register(bus);
        BewitchmentBiomeModifier.register(bus);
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
                    || !LoadedChunks.at(world, origin) || !LoadedChunks.at(world, soil)) return false;
            var ground = world.getBlockState(soil);
            if (!world.getFluidState(origin).isEmpty() || !ground.getFluidState().isEmpty()
                    || !ground.canSustainPlant(world, soil, net.minecraft.core.Direction.UP,
                    (net.minecraftforge.common.IPlantable) com.bewitchment.registry.ModElder.SAPLING.get())) return false;
            double chance = settings.elderChance();
            if (chance <= 0 || (chance < 1 && context.random().nextFloat() >= chance)) return false;
            return WorldgenFeatures.placeTree(context, ElderWorldGeneration.TREE);
        }
    }
    private ElderWorldGeneration() {}
}
