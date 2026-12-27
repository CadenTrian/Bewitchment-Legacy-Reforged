package com.bewitchment.loot;

import com.bewitchment.registry.ModItems;
import com.google.gson.JsonObject;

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

import java.util.*;

/**
 * Evaluates explicitly tagged block tables with a shears tool; leaves destruction and protection
 * checks to vanilla.
 */
public final class BolineHarvest extends LootModifier {
    private static final TagKey<net.minecraft.world.level.block.Block> BLOCKS =
            BlockTags.create(
                    ResourceLocation.fromNamespaceAndPath("bewitchment", "boline_shearable"));

    public BolineHarvest(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected List<ItemStack> doApply(List<ItemStack> generated, LootContext context) {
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
        List<ItemStack> drops = new ArrayList<>();
        // Raw evaluation avoids recursively running global modifiers. This modifier is ordered
        // before our plant modifiers.
        context.getLevel()
                .getServer()
                .getLootTables()
                .get(state.getBlock().getLootTable())
                .getRandomItemsRaw(replacement, drops::add);
        return drops;
    }

    public static final class Serializer extends GlobalLootModifierSerializer<BolineHarvest> {
        @Override
        public BolineHarvest read(
                ResourceLocation id, JsonObject json, LootItemCondition[] conditions) {
            return new BolineHarvest(conditions);
        }

        @Override
        public JsonObject write(BolineHarvest modifier) {
            return makeConditions(modifier.conditions);
        }
    }
}
