package com.bewitchment.client;

import com.bewitchment.machine.SpinningWheelMenu;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.*;

public final class SpinningWheelScreen extends AbstractContainerScreen<SpinningWheelMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/spinning_wheel.png");
    public SpinningWheelScreen(SpinningWheelMenu menu, Inventory inventory, Component title) { super(menu, inventory, title); }
    @Override public void render(PoseStack pose, int x, int y, float partialTick) {
        renderBackground(pose); super.render(pose, x, y, partialTick); renderTooltip(pose, x, y);
        if (x >= leftPos + 85 && x < leftPos + 109 && y >= topPos + 33 && y < topPos + 50)
            renderTooltip(pose, new TranslatableComponent("tooltip.bewitchment.spinning_wheel_power"), x, y);
    }
    @Override protected void renderBg(PoseStack pose, float partialTick, int x, int y) {
        RenderSystem.setShader(net.minecraft.client.renderer.GameRenderer::getPositionTexShader); RenderSystem.setShaderColor(1,1,1,1); RenderSystem.setShaderTexture(0,TEXTURE);
        blit(pose, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        blit(pose, leftPos + 85, topPos + 33, 176, 0, menu.data.get(0) * 24 / 200, 17);
    }
}
