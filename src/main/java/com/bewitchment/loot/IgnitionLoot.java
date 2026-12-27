package com.bewitchment.loot;

import com.bewitchment.combat.PlayerCurses;
import com.bewitchment.machine.CurseData;
import com.google.gson.JsonObject;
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
    public IgnitionLoot(LootItemCondition[] conditions){super(conditions);}
    public static boolean blockTable(BlockState state,ResourceLocation queried){return state!=null && queried!=null && queried.equals(state.getBlock().getLootTable());}
    public static ItemStack result(BlockState state,List<SmeltingRecipe> recipes,Level world){
        if(state==null || state.getBlock().asItem()==Items.AIR)return ItemStack.EMPTY;
        SimpleContainer input=new SimpleContainer(new ItemStack(state.getBlock()));
        return recipes.stream().filter(recipe->recipe.matches(input,world)).sorted(Comparator.comparing(recipe->recipe.getId().toString())).findFirst().map(recipe->recipe.assemble(input)).orElse(ItemStack.EMPTY);
    }
    public static List<ItemStack> replace(List<ItemStack> loot,ItemStack output){if(output.isEmpty())return loot;List<ItemStack> result=new ArrayList<>();result.add(output.copy());return result;}
    @Override protected List<ItemStack> doApply(List<ItemStack> loot,LootContext context){
        Entity miner=context.getParamOrNull(LootContextParams.THIS_ENTITY);BlockState state=context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if(!(miner instanceof Player) || !miner.isAlive() || miner.isSpectator() || context.getParamOrNull(LootContextParams.TOOL)==null || !blockTable(state,context.getQueriedLootTableId()))return loot;
        if(PlayerCurses.read((Player)miner).remaining(CurseData.Kind.IGNITION)<=0)return loot;
        return replace(loot,result(state,context.getLevel().getRecipeManager().getAllRecipesFor(RecipeType.SMELTING),context.getLevel()));
    }
    public static final class Serializer extends GlobalLootModifierSerializer<IgnitionLoot> {
        @Override public IgnitionLoot read(ResourceLocation id,JsonObject json,LootItemCondition[] conditions){return new IgnitionLoot(conditions);}
        @Override public JsonObject write(IgnitionLoot modifier){return makeConditions(modifier.conditions);}
    }
}



