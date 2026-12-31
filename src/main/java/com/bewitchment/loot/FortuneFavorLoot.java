package com.bewitchment.loot;

import net.minecraft.util.RandomSource;
import com.bewitchment.combat.AccessoryEffects;
import com.bewitchment.item.LegacyAccessoryItem.Kind;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.*;

import java.util.*;

public final class FortuneFavorLoot extends LootModifier {
    static final Codec<FortuneFavorLoot> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance).apply(instance, FortuneFavorLoot::new));

    public static final TagKey<Block> ORES =
            BlockTags.create(
                    ResourceLocation.fromNamespaceAndPath("bewitchment", "fortunes_favor_ores"));

    public FortuneFavorLoot(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        Entity miner = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (!(miner instanceof Player)
                || state == null
                || !state.is(ORES)
                || tool == null
                || tool.getEnchantmentLevel(Enchantments.SILK_TOUCH) > 0
                || !context.getQueriedLootTableId().equals(state.getBlock().getLootTable())
                || !AccessoryEffects.wearing((Player) miner, Kind.FORTUNE)) return loot;
        return bonus(loot, context.getRandom());
    }

    static ObjectArrayList<ItemStack> bonus(List<ItemStack> loot, RandomSource random) {
        ObjectArrayList<ItemStack> result = new ObjectArrayList<>();
        for (ItemStack stack : loot) {
            if (stack.isEmpty()) continue;
            int remaining = stack.getCount() + random.nextInt(2);
            while (remaining > 0) {
                ItemStack part = stack.copy();
                int count = Math.min(remaining, part.getMaxStackSize());
                part.setCount(count);
                result.add(part);
                remaining -= count;
            }
        }
        return result;
    }

    @Override
    public Codec<FortuneFavorLoot> codec() {
        return CODEC;
    }
}
