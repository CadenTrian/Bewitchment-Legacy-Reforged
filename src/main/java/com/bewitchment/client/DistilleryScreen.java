package com.bewitchment.client;

import com.bewitchment.machine.DistilleryMenu;
import net.minecraft.client.gui.GuiGraphics;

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
    protected void renderHint(GuiGraphics graphics, int x, int y) {
        if (isHovering(76, 16, 25, 17, x, y)) {
            graphics.renderComponentTooltip(font, poweredProgress(
                    menu.data.get(1), "tooltip.bewitchment.distillery_power"), x, y);
        } else if (isHovering(81, 36, 14, 14, x, y)) {
            graphics.renderTooltip(font, fuel(menu.data.get(0)), x, y);
        } else if (hoveredSlot == menu.getSlot(0)) {
            graphics.renderTooltip(font, Component.translatable(
                    "tooltip.bewitchment.distillery_fuel", Items.BLAZE_POWDER.getDescription()), x, y);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int x, int y) {
        super.renderBg(graphics, partialTick, x, y);
        graphics.blit(TEXTURE, leftPos + 76, topPos + 16, 176, 0, arrowWidth(menu.data.get(1)) + 1, 17);
        int empty = 14 - (int) Math.ceil(14 * menu.data.get(0) / 1200.0);
        graphics.blit(TEXTURE, leftPos + 81, topPos + 36 + empty, 242, empty, 14, 14 - empty);
    }
}
