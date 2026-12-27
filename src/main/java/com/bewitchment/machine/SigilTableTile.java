package com.bewitchment.machine;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.*;

public final class SigilTableTile extends BlockEntity implements MenuProvider {
    public final SimpleContainer matrix=new SimpleContainer(25);
    public SigilTableTile(net.minecraft.core.BlockPos pos, BlockState state) { super(ModMachines.SIGIL_TABLE.get(), pos, state); matrix.addListener(inventory -> setChanged()); }
    public SigilRecipe recipe(){return level==null?null:level.getRecipeManager().getAllRecipesFor(SigilRecipe.TYPE).stream()
        .filter(recipe->recipe.matches(matrix,level)).sorted(java.util.Comparator.comparing(recipe->recipe.getId().toString())).findFirst().orElse(null);}
    @Override public Component getDisplayName(){return new TranslatableComponent("block.bewitchment.sigil_table");}
    @Override public AbstractContainerMenu createMenu(int id,Inventory inventory,Player player){return new SigilTableMenu(id,inventory,this);}
    @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);NonNullList<ItemStack> items=NonNullList.withSize(25,ItemStack.EMPTY);for(int i=0;i<25;i++)items.set(i,matrix.getItem(i));ContainerHelper.saveAllItems(tag,items);}
    @Override public void load(CompoundTag tag){super.load(tag);NonNullList<ItemStack> items=NonNullList.withSize(25,ItemStack.EMPTY);ContainerHelper.loadAllItems(tag,items);for(int i=0;i<25;i++)matrix.setItem(i,items.get(i));}
}


