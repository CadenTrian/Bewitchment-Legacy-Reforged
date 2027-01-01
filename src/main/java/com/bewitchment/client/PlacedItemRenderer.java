package com.bewitchment.client;

import com.bewitchment.block.PlacedItemBlock;
import com.bewitchment.machine.PlacedItemTile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.world.item.ItemDisplayContext;

public final class PlacedItemRenderer implements BlockEntityRenderer<PlacedItemTile> {
    public PlacedItemRenderer(BlockEntityRendererProvider.Context context) {}
    @Override public void render(PlacedItemTile tile, float partial, PoseStack matrix, MultiBufferSource buffer, int light, int overlay) {
        var item = tile.getItem(); if (item.isEmpty()) return;
        matrix.pushPose(); matrix.translate(.5, .0375, .5);
        matrix.mulPose(Axis.YP.rotationDegrees(-tile.getBlockState().getValue(PlacedItemBlock.FACING).toYRot()));
        matrix.mulPose(Axis.XP.rotationDegrees(90)); matrix.scale(.5F, .5F, .5F);
        Minecraft.getInstance().getItemRenderer().renderStatic(item, ItemDisplayContext.FIXED, light, overlay, matrix, buffer, tile.getLevel(), 0);
        matrix.popPose();
    }
}
