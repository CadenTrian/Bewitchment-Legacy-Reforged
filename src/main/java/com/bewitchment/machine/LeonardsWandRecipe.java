package com.bewitchment.machine;

import com.bewitchment.item.LeonardsWandItem;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public final class LeonardsWandRecipe extends CustomRecipe {
    public LeonardsWandRecipe(ResourceLocation id, CraftingBookCategory category){super(id, category);}
    @Override public boolean matches(CraftingContainer inventory,Level world){
        if(!canCraftInDimensions(inventory.getWidth(),inventory.getHeight()))return false;
        int wands=0,potions=0;
        for(int i=0;i<inventory.getContainerSize();i++){
            ItemStack stack=inventory.getItem(i);if(stack.isEmpty())continue;
            if(stack.getItem() instanceof LeonardsWandItem)wands++;
            else if(stack.getItem()==Items.SPLASH_POTION)potions++;
            else return false;
        }
        return wands==1 && potions==1;
    }
    @Override public ItemStack assemble(CraftingContainer inventory, RegistryAccess registries){
        if(!matches(inventory,null))return ItemStack.EMPTY;
        ItemStack wand=ItemStack.EMPTY,potion=ItemStack.EMPTY;
        for(int i=0;i<inventory.getContainerSize();i++){ItemStack stack=inventory.getItem(i);if(stack.getItem() instanceof LeonardsWandItem)wand=stack;else if(stack.getItem()==Items.SPLASH_POTION)potion=stack;}
        return LeonardsWandItem.charge(wand,potion);
    }
    @Override public boolean canCraftInDimensions(int width,int height){return width>=2 && height>=2;}
    @Override public RecipeSerializer<?> getSerializer(){return ModMachines.WAND_RECIPE.get();}
}
