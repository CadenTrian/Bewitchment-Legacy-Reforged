package com.bewitchment.world;

import com.bewitchment.Bewitchment;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo.BiomeInfo;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/** Biome tags are bound when Forge applies modifiers to the server's biome registry. */
public record BewitchmentBiomeModifier(HolderGetter<PlacedFeature> placements) implements BiomeModifier {
    // The existing modifier JSON needs only its type. RegistryOps supplies this world's lookup.
    private static final Codec<BewitchmentBiomeModifier> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(RegistryOps.retrieveGetter(Registries.PLACED_FEATURE))
                    .apply(instance, BewitchmentBiomeModifier::new));

    static void register(IEventBus bus) {
        DeferredRegister<Codec<? extends BiomeModifier>> serializers =
                DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Bewitchment.MOD_ID);
        serializers.register("worldgen", () -> CODEC);
        serializers.register(bus);
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return CODEC;
    }

    @Override
    public void modify(Holder<Biome> biome, Phase phase, BiomeInfo.Builder builder) {
        if (phase == Phase.MODIFY) {
            // Wait until all modifiers have added lakes before wrapping their placement.
            for (var step : Decoration.values())
                builder.getGenerationSettings().getFeatures(step)
                        .replaceAll(LegacyStructureGeneration.SAFE_LAKE.get()::protect);
            return;
        }
        if (phase != Phase.ADD) return;

        // Spawn and structure toggles live in separate configs from natural resources.
        CreatureSpawning.addSpawns(biome, builder.getMobSpawnSettings());
        var generation = builder.getGenerationSettings();
        generation.addFeature(Decoration.TOP_LAYER_MODIFICATION,
                placements.getOrThrow(LegacyStructureGeneration.PLACED));

        var name = biome.unwrapKey().orElseThrow().location();
        if (!WorldGenerationConfig.get().allowsBiome(name)) return;
        if (!biome.is(BiomeTags.IS_NETHER) && !biome.is(BiomeTags.IS_END) && !biome.is(Tags.Biomes.IS_VOID))
            ModOreGeneration.ORES.values().forEach(ore ->
                    generation.addFeature(Decoration.UNDERGROUND_ORES, placements.getOrThrow(ore)));
        if (biome.is(BiomeTags.IS_BEACH) || biome.is(BiomeTags.IS_OCEAN))
            generation.addFeature(Decoration.LOCAL_MODIFICATIONS, placements.getOrThrow(CoquinaGeneration.PLACED));
        if (biome.is(BiomeTags.IS_FOREST))
            generation.addFeature(Decoration.VEGETAL_DECORATION, placements.getOrThrow(ElderWorldGeneration.FOREST_PLACED));
        if (biome.is(Tags.Biomes.IS_SWAMP))
            generation.addFeature(Decoration.VEGETAL_DECORATION, placements.getOrThrow(MossGeneration.PLACED));
        if (biome.is(BiomeTags.IS_TAIGA))
            generation.addFeature(Decoration.VEGETAL_DECORATION, placements.getOrThrow(CypressGeneration.PLACED));
        if (biome.is(BiomeTags.IS_SAVANNA))
            generation.addFeature(Decoration.VEGETAL_DECORATION, placements.getOrThrow(JuniperGeneration.PLACED));
    }
}
