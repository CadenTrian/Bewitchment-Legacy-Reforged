package com.bewitchment.item;
public final class StatueItem extends net.minecraft.world.item.BlockItem{
    public StatueItem(net.minecraft.world.level.block.Block block){super(block,new Properties().tab(com.bewitchment.registry.ModItems.TAB));}
    @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer){
        consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions(){
            @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer(){return com.bewitchment.client.StatueItemRenderer.INSTANCE;}
        });
    }
}
