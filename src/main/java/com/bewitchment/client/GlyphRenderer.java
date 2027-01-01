package com.bewitchment.client;

import com.bewitchment.machine.GlyphTile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemStack;

public final class GlyphRenderer implements BlockEntityRenderer<GlyphTile> {
    public GlyphRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(
            GlyphTile tile,
            float partial,
            PoseStack matrix,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        for (int i = 0; i < tile.inventory.getSlots(); i++) {
            ItemStack stack = tile.inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            double angle = i * Math.PI * 2 / 10;
            matrix.pushPose();
            matrix.translate(.5 + .35 * Math.cos(angle), .2, .5 + .35 * Math.sin(angle));
            matrix.mulPose(Axis.YP.rotationDegrees((float) (angle * 180 / Math.PI)));
            matrix.scale(.2F, .2F, .2F);
            Minecraft.getInstance()
                    .getItemRenderer()
                    .renderStatic(
                            stack,
                            ItemDisplayContext.FIXED,
                            light,
                            overlay,
                            matrix,
                            buffer,
                            tile.getLevel(),
                            i);
            matrix.popPose();
        }
    }
}
