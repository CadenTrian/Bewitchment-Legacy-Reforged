package com.bewitchment.client;

import com.bewitchment.machine.DistilleryMenu;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Items;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

public final class DistilleryScreen extends ProcessingScreen<DistilleryMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/distillery.png");

    public DistilleryScreen(DistilleryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, TEXTURE);
    }

    @Override
    protected void renderHint(PoseStack pose, int x, int y) {
        if (isHovering(76, 16, 25, 17, x, y)) {
            renderComponentTooltip(pose, poweredProgress(
                    menu.data.get(1), "tooltip.bewitchment.distillery_power"), x, y);
        } else if (isHovering(81, 36, 14, 14, x, y)) {
            renderTooltip(pose, fuel(menu.data.get(0)), x, y);
        } else if (hoveredSlot == menu.getSlot(0)) {
            renderTooltip(pose, Component.translatable(
                    "tooltip.bewitchment.distillery_fuel", Items.BLAZE_POWDER.getDescription()), x, y);
        }
    }

    @Override
    protected void renderBg(PoseStack pose, float partialTick, int x, int y) {
        super.renderBg(pose, partialTick, x, y);
        blit(pose, leftPos + 76, topPos + 16, 176, 0, arrowWidth(menu.data.get(1)) + 1, 17);
        int empty = 14 - (int) Math.ceil(14 * menu.data.get(0) / 1200.0);
        blit(pose, leftPos + 81, topPos + 36 + empty, 242, empty, 14, 14 - empty);
    }
}
