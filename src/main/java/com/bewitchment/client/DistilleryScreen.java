package com.bewitchment.client;

import com.bewitchment.machine.DistilleryMenu;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;

public final class DistilleryScreen extends AbstractContainerScreen<DistilleryMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/distillery.png");
    public DistilleryScreen(DistilleryMenu menu, Inventory inventory, Component title) { super(menu, inventory, title); }
    @Override public void render(PoseStack pose, int x, int y, float partialTick) {
        renderBackground(pose); super.render(pose, x, y, partialTick); renderTooltip(pose, x, y);
        if (x >= leftPos + 76 && x < leftPos + 101 && y >= topPos + 16 && y < topPos + 33 && menu.data.get(2) == 0)
            renderTooltip(pose, new TranslatableComponent("tooltip.bewitchment.distillery_power"), x, y);
    }
    @Override protected void renderBg(PoseStack pose, float partialTick, int x, int y) {
        RenderSystem.setShader(net.minecraft.client.renderer.GameRenderer::getPositionTexShader); RenderSystem.setShaderColor(1,1,1,1); RenderSystem.setShaderTexture(0, TEXTURE);
        blit(pose, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        blit(pose, leftPos + 76, topPos + 16, 176, 0, menu.data.get(1) * 24 / 200 + 1, 17);
        int empty = 14 - (int) Math.ceil(14 * menu.data.get(0) / 1200.0);
        blit(pose, leftPos + 81, topPos + 36 + empty, 242, empty, 14, 14 - empty);
    }
}
