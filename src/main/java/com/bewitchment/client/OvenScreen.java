package com.bewitchment.client;

import com.bewitchment.machine.OvenMenu;
import com.bewitchment.registry.ModItems;
import net.minecraft.client.gui.GuiGraphics;

import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class OvenScreen extends ProcessingScreen<OvenMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/gui/witches_oven.png");

    public OvenScreen(OvenMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, TEXTURE);
    }

    @Override
    protected void renderHint(GuiGraphics graphics, int x, int y) {
        if (isHovering(76, 19, 25, 16, x, y)) {
            graphics.renderTooltip(font, progress(menu.data.get(2)), x, y);
        } else if (isHovering(44, 37, 14, 14, x, y)) {
            graphics.renderTooltip(font, fuel(menu.data.get(0)), x, y);
        } else if (hoveredSlot == menu.getSlot(0)) {
            graphics.renderTooltip(font, Component.translatable("tooltip.bewitchment.oven_fuel"), x, y);
        } else if (hoveredSlot == menu.getSlot(1)) {
            graphics.renderComponentTooltip(font, List.of(
                    ModItems.EMPTY_JAR.get().getDescription(),
                    Component.translatable("tooltip.bewitchment.oven_jar").withStyle(ChatFormatting.GRAY)), x, y);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int x, int y) {
        super.renderBg(graphics, partialTick, x, y);
        if (menu.data.get(0) > 0) {
            int flame = Math.min(13, menu.data.get(0) * 13 / Math.max(1, menu.data.get(1)));
            graphics.blit(TEXTURE, leftPos + 44, topPos + 50 - flame, 176, 12 - flame, 14, flame + 1);
        }
        graphics.blit(TEXTURE, leftPos + 76, topPos + 19, 176, 14, arrowWidth(menu.data.get(2)) + 1, 16);
    }
}
