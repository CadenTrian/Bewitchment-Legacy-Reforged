package com.bewitchment.client;

import net.minecraft.client.gui.GuiGraphics;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.List;

/** The three ten-second workstations display the same synchronized progress and fuel units. */
abstract class ProcessingScreen<M extends AbstractContainerMenu> extends AbstractContainerScreen<M> {
    private static final int CYCLE_TICKS = 200;
    private final ResourceLocation texture;

    ProcessingScreen(M menu, Inventory inventory, Component title, ResourceLocation texture) {
        super(menu, inventory, title);
        this.texture = texture;
    }

    @Override
    public void render(GuiGraphics graphics, int x, int y, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, x, y, partialTick);
        renderTooltip(graphics, x, y);
        if (menu.getCarried().isEmpty() && (hoveredSlot == null || !hoveredSlot.hasItem())) {
            renderHint(graphics, x, y);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int x, int y) {
        graphics.blit(texture, leftPos, topPos, 0, 0, imageWidth, imageHeight);
    }

    protected abstract void renderHint(GuiGraphics graphics, int x, int y);

    protected static int arrowWidth(int ticks) {
        return ticks * 24 / CYCLE_TICKS;
    }

    protected static Component progress(int ticks) {
        return Component.translatable("tooltip.bewitchment.machine_progress", ticks * 100 / CYCLE_TICKS);
    }

    protected static Component fuel(int ticks) {
        return Component.translatable("tooltip.bewitchment.fuel_remaining", (ticks + 19) / 20);
    }

    protected static List<Component> poweredProgress(int ticks, String powerKey) {
        return List.of(progress(ticks),
                Component.translatable(powerKey).withStyle(ChatFormatting.GRAY),
                Component.translatable("tooltip.bewitchment.altar_range").withStyle(ChatFormatting.GRAY));
    }
}
