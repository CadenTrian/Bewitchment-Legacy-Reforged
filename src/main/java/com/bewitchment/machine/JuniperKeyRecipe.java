package com.bewitchment.machine;

import com.bewitchment.item.JuniperKeyItem;
import com.bewitchment.registry.ModItems;
import com.bewitchment.registry.ModJuniper;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.Level;
import java.util.*;

public final class JuniperKeyRecipe extends CustomRecipe {
    private final boolean duplicate;
    public JuniperKeyRecipe(ResourceLocation id, CraftingBookCategory category, boolean duplicate){
        super(id, category);
        this.duplicate=duplicate;
    }
    public static boolean accepts(List<ItemStack> stacks,Item planks,boolean duplicate){
        int keys=0,wood=0;
        for(ItemStack stack:stacks){if(stack.isEmpty())continue;if(stack.getItem() instanceof JuniperKeyItem)keys++;else if(duplicate && stack.getItem()==planks)wood++;else return false;}
        return duplicate?keys==1 && wood==1:keys>1;
    }
    private List<ItemStack> inputs(CraftingContainer inv){List<ItemStack> result=new ArrayList<>();for(int i=0;i<inv.getContainerSize();i++)result.add(inv.getItem(i));return result;}
    @Override public boolean matches(CraftingContainer inv,Level world){return canCraftInDimensions(inv.getWidth(),inv.getHeight()) && accepts(inputs(inv),duplicate?ModJuniper.PLANKS.get().asItem():Items.AIR,duplicate);}
    @Override public ItemStack assemble(CraftingContainer inv, RegistryAccess registries){
        if(!matches(inv,null))return ItemStack.EMPTY;
        if(!duplicate)return JuniperKeyItem.combine(ModItems.JUNIPER_KEY_RING.get(),inputs(inv));
        for(ItemStack stack:inputs(inv))if(stack.getItem() instanceof JuniperKeyItem){ItemStack result=stack.copy();result.setCount(1);return result;}
        return ItemStack.EMPTY;
    }
    @Override public NonNullList<ItemStack> getRemainingItems(CraftingContainer inv){
        NonNullList<ItemStack> result=NonNullList.withSize(inv.getContainerSize(),ItemStack.EMPTY);
        if(duplicate)for(int i=0;i<inv.getContainerSize();i++)if(inv.getItem(i).getItem() instanceof JuniperKeyItem){result.set(i,inv.getItem(i).copy());result.get(i).setCount(1);}
        return result;
    }
    @Override public boolean canCraftInDimensions(int width,int height){return (long)width*height>=(duplicate?9:2);}
    @Override public RecipeSerializer<?> getSerializer(){return duplicate?ModMachines.DUPLICATE_KEY_RECIPE.get():ModMachines.KEY_RING_RECIPE.get();}
}
