package com.bewitchment.world;

import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Keep vanilla placement modifiers, fluids and barriers, but protect previously generated
 * templates.
 */
@SuppressWarnings("deprecation")
public final class StructureSafeLakes extends LakeFeature {
    // BiomeSource indexes shared placed features by identity. A new wrapper per biome would
    // make the second biome refer to the wrong entry in its decoration step.
    private final Map<PlacedFeature, Holder<PlacedFeature>> replacements = new WeakHashMap<>();

    public StructureSafeLakes() {
        super(Configuration.CODEC);
    }

    public synchronized Holder<PlacedFeature> protect(Holder<PlacedFeature> holder) {
        if (!holder.isBound() || !holder.value().feature().isBound()) return holder;
        PlacedFeature placed = holder.value();
        ConfiguredFeature<?, ?> configured = placed.feature().value();
        if (configured.feature() != Feature.LAKE
                || !(configured.config() instanceof Configuration lake)) return holder;
        return replacements.computeIfAbsent(
                placed,
                original ->
                        Holder.direct(
                                new PlacedFeature(
                                        Holder.direct(new ConfiguredFeature<>(this, lake)),
                                        original.placement())));
    }

    @Override
    public boolean place(FeaturePlaceContext<Configuration> context) {
        var level = context.level().getLevel();
        if (level.dimension() != Level.OVERWORLD) return super.place(context);
        return place(context, StructurePlacementData.get(level));
    }

    boolean place(FeaturePlaceContext<Configuration> context, StructurePlacementData data) {
        // 1.18.2 starts exactly four blocks below the supplied origin. It writes a 16 x 8 x 16
        // volume.
        var origin = context.origin();
        if (origin.getY() <= context.level().getMinBuildHeight() + 4) return false;
        BoundingBox affected = BoundingBox.fromCorners(origin.below(4), origin.offset(15, 3, 15));
        if (!LegacyStructureRules.writable(context.level(), affected)) return false;
        return data.place(affected, false, () -> super.place(context));
    }
}
