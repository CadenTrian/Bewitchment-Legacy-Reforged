package com.bewitchment.loot;

import net.minecraft.util.RandomSource;
import com.bewitchment.registry.ModClothing;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.*;
import java.util.*;

public final class GreenWitchHarvest extends LootModifier {
    static final Codec<GreenWitchHarvest> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance).apply(instance, GreenWitchHarvest::new));

    public GreenWitchHarvest(LootItemCondition[] conditions) { super(conditions); }
    @Override protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        Entity harvester = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (!(harvester instanceof Player) || state == null || !(state.getBlock() instanceof CropBlock)
                || !((CropBlock)state.getBlock()).isMaxAge(state) || !ModClothing.hasSet((Player)harvester, "green_witch")
                || !context.getQueriedLootTableId().equals(state.getBlock().getLootTable())) return loot;
        return bonus(loot, context.getRandom());
    }
    static ObjectArrayList<ItemStack> bonus(ObjectArrayList<ItemStack> loot, RandomSource random) {
        if (!random.nextBoolean()) return loot;
        ObjectArrayList<ItemStack> result = new ObjectArrayList<>();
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

    @Override
    public Codec<GreenWitchHarvest> codec() {
        return CODEC;
    }
}
