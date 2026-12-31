package com.bewitchment.loot;

import com.bewitchment.registry.ModItems;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.*;

/**
 * Evaluates explicitly tagged block tables with a shears tool; leaves destruction and protection
 * checks to vanilla.
 */
public final class BolineHarvest extends LootModifier {
    static final Codec<BolineHarvest> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance).apply(instance, BolineHarvest::new));

    private static final TagKey<net.minecraft.world.level.block.Block> BLOCKS =
            BlockTags.create(
                    ResourceLocation.fromNamespaceAndPath("bewitchment", "boline_shearable"));

    public BolineHarvest(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generated, LootContext context) {
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (tool == null
                || tool.getItem() != ModItems.BOLINE.get()
                || state == null
                || !state.is(BLOCKS)
                || !state.getBlock().getLootTable().equals(context.getQueriedLootTableId()))
            return generated;
        ItemStack shears = new ItemStack(Items.SHEARS);
        if (tool.hasTag()) shears.setTag(tool.getTag().copy());
        LootContext replacement =
                new LootContext.Builder(context)
                        .withParameter(LootContextParams.TOOL, shears)
                        .create(LootContextParamSets.BLOCK);
        ObjectArrayList<ItemStack> drops = new ObjectArrayList<>();
        // Raw evaluation avoids recursively running global modifiers. This modifier is ordered
        // before our plant modifiers.
        context.getLevel()
                .getServer()
                .getLootTables()
                .get(state.getBlock().getLootTable())
                .getRandomItemsRaw(replacement, drops::add);
        return drops;
    }

    @Override
    public Codec<BolineHarvest> codec() {
        return CODEC;
    }
}
