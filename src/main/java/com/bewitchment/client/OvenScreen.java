package com.bewitchment.client;

import com.bewitchment.machine.OvenMenu;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

public final class OvenScreen extends AbstractContainerScreen<OvenMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/witches_oven.png");
    public OvenScreen(OvenMenu menu, Inventory inventory, Component title) { super(menu, inventory, title); }
    @Override public void render(PoseStack pose, int x, int y, float partialTick) {
        renderBackground(pose); super.render(pose, x, y, partialTick); renderTooltip(pose, x, y);
    }
    @Override protected void renderBg(PoseStack pose, float partialTick, int x, int y) {
        RenderSystem.setShader(net.minecraft.client.renderer.GameRenderer::getPositionTexShader); RenderSystem.setShaderColor(1,1,1,1); RenderSystem.setShaderTexture(0, TEXTURE);
        blit(pose, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        if (menu.data.get(0) > 0) {
            int flame = Math.min(13, menu.data.get(0) * 13 / Math.max(1, menu.data.get(1)));
            blit(pose, leftPos + 44, topPos + 50 - flame, 176, 12 - flame, 14, flame + 1);
        }
        blit(pose, leftPos + 76, topPos + 19, 176, 14, menu.data.get(2) * 24 / 200 + 1, 16);
    }
}
