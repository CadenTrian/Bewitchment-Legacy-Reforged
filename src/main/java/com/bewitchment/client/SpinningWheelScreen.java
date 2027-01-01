package com.bewitchment.client;

import com.bewitchment.machine.SpinningWheelMenu;
import net.minecraft.client.gui.GuiGraphics;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

public final class SpinningWheelScreen extends ProcessingScreen<SpinningWheelMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/spinning_wheel.png");

    public SpinningWheelScreen(SpinningWheelMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, TEXTURE);
    }

    @Override
    protected void renderHint(GuiGraphics graphics, int x, int y) {
        if (isHovering(85, 33, 24, 17, x, y)) {
            graphics.renderComponentTooltip(font, poweredProgress(
                    menu.data.get(0), "tooltip.bewitchment.spinning_wheel_power"), x, y);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int x, int y) {
        super.renderBg(graphics, partialTick, x, y);
        graphics.blit(TEXTURE, leftPos + 85, topPos + 33, 176, 0, arrowWidth(menu.data.get(0)), 17);
    }
}
