package com.bewitchment.loot;

import com.bewitchment.combat.PlayerCurses;
import com.bewitchment.machine.CurseData;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.loot.*;
import java.util.*;

/** Legacy replaces the entire harvest with one furnace recipe result for the block itself. */
public final class IgnitionLoot extends LootModifier {
    static final Codec<IgnitionLoot> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance).apply(instance, IgnitionLoot::new));

    public IgnitionLoot(LootItemCondition[] conditions){super(conditions);}
    public static boolean blockTable(BlockState state,ResourceLocation queried){return state!=null && queried!=null && queried.equals(state.getBlock().getLootTable());}
    public static ItemStack result(BlockState state,List<SmeltingRecipe> recipes,Level world){
        if(state==null || state.getBlock().asItem()==Items.AIR)return ItemStack.EMPTY;
        SimpleContainer input=new SimpleContainer(new ItemStack(state.getBlock()));
        return recipes.stream().filter(recipe->recipe.matches(input,world)).sorted(Comparator.comparing(recipe->recipe.getId().toString())).findFirst().map(recipe->recipe.assemble(input, world.registryAccess())).orElse(ItemStack.EMPTY);
    }
    private static ObjectArrayList<ItemStack> replace(ObjectArrayList<ItemStack> loot, ItemStack output) {
        if (output.isEmpty()) return loot;
        return ObjectArrayList.of(output.copy());
    }
    @Override protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot,LootContext context){
        Entity miner=context.getParamOrNull(LootContextParams.THIS_ENTITY);BlockState state=context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if(!(miner instanceof Player) || !miner.isAlive() || miner.isSpectator() || context.getParamOrNull(LootContextParams.TOOL)==null || !blockTable(state,context.getQueriedLootTableId()))return loot;
        if(PlayerCurses.read((Player)miner).remaining(CurseData.Kind.IGNITION)<=0)return loot;
        return replace(loot,result(state,context.getLevel().getRecipeManager().getAllRecipesFor(RecipeType.SMELTING),context.getLevel()));
    }

    @Override
    public Codec<IgnitionLoot> codec() {
        return CODEC;
    }
}
