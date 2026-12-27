package com.bewitchment.loot;

import com.bewitchment.registry.ModClothing;
import com.google.gson.JsonObject;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.loot.*;
import java.util.*;

public final class GreenWitchHarvest extends LootModifier {
    public GreenWitchHarvest(LootItemCondition[] conditions) { super(conditions); }
    @Override protected List<ItemStack> doApply(List<ItemStack> loot, LootContext context) {
        Entity harvester = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (!(harvester instanceof Player) || state == null || !(state.getBlock() instanceof CropBlock)
                || !((CropBlock)state.getBlock()).isMaxAge(state) || !ModClothing.hasSet((Player)harvester, "green_witch")
                || !context.getQueriedLootTableId().equals(state.getBlock().getLootTable())) return loot;
        return bonus(loot, context.getRandom());
    }
    static List<ItemStack> bonus(List<ItemStack> loot, Random random) {
        if (!random.nextBoolean()) return loot;
        List<ItemStack> result = new ArrayList<>();
        for (ItemStack stack : loot) {
            if (stack.isEmpty()) continue;
            int remaining = stack.getCount() + random.nextInt(3);
            while (remaining > 0) {
                ItemStack part = stack.copy(); int count = Math.min(remaining, part.getMaxStackSize());
                part.setCount(count); result.add(part); remaining -= count;
            }
        }
        return result;
    }
    public static final class Serializer extends GlobalLootModifierSerializer<GreenWitchHarvest> {
        @Override public GreenWitchHarvest read(ResourceLocation id, JsonObject json, LootItemCondition[] conditions) { return new GreenWitchHarvest(conditions); }
        @Override public JsonObject write(GreenWitchHarvest modifier) { return makeConditions(modifier.conditions); }
    }
}

