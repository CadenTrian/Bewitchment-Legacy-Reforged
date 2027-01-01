package com.bewitchment.loot;

import com.bewitchment.registry.ModItems;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Map;
import java.util.function.Consumer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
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
        LootContext replacement = new LootContext.Builder(new ShearsParams(context, shears))
                .withQueriedLootTableId(context.getQueriedLootTableId())
                .withOptionalRandomSeed(context.getRandom().nextLong())
                .create(null);
        ObjectArrayList<ItemStack> drops = new ObjectArrayList<>();
        // Raw evaluation avoids recursively running global modifiers. This modifier is ordered
        // before our plant modifiers.
        context.getResolver()
                .getLootTable(context.getQueriedLootTableId())
                .getRandomItemsRaw(replacement, drops::add);
        return drops;
    }

    // The 1.19.2 copy builder kept every Forge parameter and dynamic drop. In 1.20.1
    // the builder shares LootParams, so delegate all lookups except the substituted tool.
    private static final class ShearsParams extends LootParams {
        private final LootContext source;

        ShearsParams(LootContext source, ItemStack shears) {
            super(source.getLevel(), Map.of(LootContextParams.TOOL, shears), Map.of(), source.getLuck());
            this.source = source;
        }

        @Override public boolean hasParam(LootContextParam<?> key) {
            return key == LootContextParams.TOOL || source.hasParam(key);
        }

        @Override public <T> T getParameter(LootContextParam<T> key) {
            return key == LootContextParams.TOOL ? super.getParameter(key) : source.getParam(key);
        }

        @Override public <T> T getParamOrNull(LootContextParam<T> key) {
            return key == LootContextParams.TOOL ? super.getParamOrNull(key) : source.getParamOrNull(key);
        }

        @Override public <T> T getOptionalParameter(LootContextParam<T> key) {
            return getParamOrNull(key);
        }

        @Override public void addDynamicDrops(ResourceLocation id, Consumer<ItemStack> output) {
            source.addDynamicDrops(id, output);
        }
    }

    @Override
    public Codec<BolineHarvest> codec() {
        return CODEC;
    }
}
