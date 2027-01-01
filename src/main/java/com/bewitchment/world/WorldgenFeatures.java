package com.bewitchment.world;

import com.bewitchment.Bewitchment;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Keep only keys globally. The features themselves belong to each world's datapack registries. */
final class WorldgenFeatures {
    private WorldgenFeatures() {}

    static ResourceKey<ConfiguredFeature<?, ?>> configured(String path) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Bewitchment.MOD_ID, path));
    }

    static ResourceKey<PlacedFeature> placed(String path) {
        return ResourceKey.create(Registries.PLACED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Bewitchment.MOD_ID, path));
    }

    static PlacedFeature placement(WorldGenLevel world, ResourceKey<PlacedFeature> key) {
        return world.registryAccess().registryOrThrow(Registries.PLACED_FEATURE).getOrThrow(key);
    }

    static boolean placeTree(FeaturePlaceContext<?> context, ResourceKey<ConfiguredFeature<?, ?>> key) {
        var trees = context.level().registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE);
        return trees.getOrThrow(key).place(
                context.level(), context.chunkGenerator(), context.random(), context.origin());
    }
}
