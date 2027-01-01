package com.bewitchment.loot;

import com.mojang.serialization.DataResult;
import com.bewitchment.registry.*;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.*;
import java.util.*;

/** Preserve vanilla seed-roll frequency and Fortune count, then apply legacy seed weights. */
public final class PlantDrops extends LootModifier {
    private static final Codec<Boolean> MODE = Codec.STRING.comapFlatMap(
            mode -> switch (mode) {
                case "grass_seeds" -> DataResult.success(true);
                case "oak_gall" -> DataResult.success(false);
                default -> DataResult.error(() -> "Unknown plant drop mode: " + mode);
            }, grass -> grass ? "grass_seeds" : "oak_gall");
    static final Codec<PlantDrops> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance)
                    .and(MODE.fieldOf("mode").forGetter(mod -> mod.grass))
                    .apply(instance, PlantDrops::new));

    private final boolean grass;
    public PlantDrops(LootItemCondition[] conditions, boolean grass) { super(conditions); this.grass = grass; }
    @Override protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        if (!grass) { loot.add(new ItemStack(ModItems.OAK_APPLE_GALL.get())); return loot; }

        List<Item> seeds = new ArrayList<>();
        ModHerbs.SEEDS.values().forEach(seed -> seeds.add(seed.get()));
        seeds.add(ModItems.GARLIC_SEEDS.get());
        for (int i = 0; i < loot.size(); i++) if (loot.get(i).getItem() == Items.WHEAT_SEEDS) {
            int roll = context.getRandom().nextInt(10 + 3 * seeds.size());
            if (roll >= 10) loot.set(i, new ItemStack(seeds.get((roll - 10) / 3), loot.get(i).getCount()));
        }
        return loot;
    }

    @Override
    public Codec<PlantDrops> codec() {
        return CODEC;
    }
}
