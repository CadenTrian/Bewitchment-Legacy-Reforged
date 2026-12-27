package com.bewitchment.client;

import com.bewitchment.machine.SigilTableMenu;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

public final class SigilTableScreen extends AbstractContainerScreen<SigilTableMenu> {
    private static final ResourceLocation TEXTURE=ResourceLocation.fromNamespaceAndPath("bewitchment","textures/gui/sigil_table.png");
    public SigilTableScreen(SigilTableMenu menu,Inventory inventory,Component title){super(menu,inventory,title);imageHeight=192;titleLabelY=-10;inventoryLabelY=100;}
    @Override public void render(PoseStack pose,int x,int y,float partial){renderBackground(pose);super.render(pose,x,y,partial);renderTooltip(pose,x,y);}
    @Override protected void renderBg(PoseStack pose,float partial,int x,int y){RenderSystem.setShaderColor(1,1,1,1);RenderSystem.setShader(net.minecraft.client.renderer.GameRenderer::getPositionTexShader);RenderSystem.setShaderTexture(0,TEXTURE);blit(pose,leftPos,topPos,0,0,imageWidth,imageHeight);}
    @Override protected void renderLabels(PoseStack pose,int x,int y){font.draw(pose,title,8,-10,0xffffff);font.draw(pose,playerInventoryTitle,8,100,0x404040);}
}



