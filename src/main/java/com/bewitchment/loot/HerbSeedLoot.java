package com.bewitchment.loot;

import com.bewitchment.Bewitchment;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/** Legacy allium/dead-bush seed replacement, selected by data-pack conditions. */
public final class HerbSeedLoot extends LootModifier {
    static final Codec<HerbSeedLoot> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance)
                    .and(ForgeRegistries.ITEMS.getCodec().fieldOf("seed").forGetter(mod -> mod.seed))
                    .apply(instance, HerbSeedLoot::new));

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(
                    ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Bewitchment.MOD_ID);

    static {
        SERIALIZERS.register("boline_harvest", () -> BolineHarvest.CODEC);
        SERIALIZERS.register("fortunes_favor", () -> FortuneFavorLoot.CODEC);
        SERIALIZERS.register("herb_seeds", () -> CODEC);
        SERIALIZERS.register("plant_drops", () -> PlantDrops.CODEC);
        SERIALIZERS.register("ignition", () -> IgnitionLoot.CODEC);
        SERIALIZERS.register("green_witch_harvest", () -> GreenWitchHarvest.CODEC);
    }

    private final Item seed;

    public HerbSeedLoot(LootItemCondition[] conditions, Item seed) {
        super(conditions);
        this.seed = seed;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        ItemStack tool =
                context.getParamOrNull(
                        net.minecraft.world.level.storage.loot.parameters.LootContextParams.TOOL);
        if (tool != null && tool.getItem() instanceof net.minecraft.world.item.ShearsItem)
            return loot;
        loot.clear();
        loot.add(new ItemStack(seed));
        return loot;
    }

    @Override
    public Codec<HerbSeedLoot> codec() {
        return CODEC;
    }
}
