package com.bewitchment.client;

import com.bewitchment.machine.SpinningWheelMenu;
import com.mojang.blaze3d.vertex.PoseStack;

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
    protected void renderHint(PoseStack pose, int x, int y) {
        if (isHovering(85, 33, 24, 17, x, y)) {
            renderComponentTooltip(pose, poweredProgress(
                    menu.data.get(0), "tooltip.bewitchment.spinning_wheel_power"), x, y);
        }
    }

    @Override
    protected void renderBg(PoseStack pose, float partialTick, int x, int y) {
        super.renderBg(pose, partialTick, x, y);
        blit(pose, leftPos + 85, topPos + 33, 176, 0, arrowWidth(menu.data.get(0)), 17);
    }
}
