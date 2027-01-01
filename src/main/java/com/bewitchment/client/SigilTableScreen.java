package com.bewitchment.client;

import com.bewitchment.machine.SigilTableMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

public final class SigilTableScreen extends AbstractContainerScreen<SigilTableMenu> {
    private static final ResourceLocation TEXTURE=ResourceLocation.fromNamespaceAndPath("bewitchment","textures/gui/sigil_table.png");
    public SigilTableScreen(SigilTableMenu menu,Inventory inventory,Component title){super(menu,inventory,title);imageHeight=192;titleLabelY=-10;inventoryLabelY=100;}
    @Override public void render(GuiGraphics graphics,int x,int y,float partial){renderBackground(graphics);super.render(graphics,x,y,partial);renderTooltip(graphics,x,y);}
    @Override protected void renderBg(GuiGraphics graphics,float partial,int x,int y){graphics.blit(TEXTURE,leftPos,topPos,0,0,imageWidth,imageHeight);}
    @Override protected void renderLabels(GuiGraphics graphics,int x,int y){graphics.drawString(font,title,8,-10,0xffffff,false);graphics.drawString(font,playerInventoryTitle,8,100,0x404040,false);}
}
