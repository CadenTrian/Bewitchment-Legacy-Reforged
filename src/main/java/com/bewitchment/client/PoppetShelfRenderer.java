package com.bewitchment.client;

import com.bewitchment.block.PoppetShelfBlock;
import com.bewitchment.machine.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import com.mojang.math.Vector3f;
import net.minecraft.world.phys.Vec3;

public final class PoppetShelfRenderer implements BlockEntityRenderer<PoppetShelfTile> {
    public PoppetShelfRenderer(BlockEntityRendererProvider.Context context) {}
    @Override public void render(PoppetShelfTile tile, float partialTicks, PoseStack matrix, MultiBufferSource buffer, int light, int overlay) {
        Direction facing = tile.getBlockState().getValue(PoppetShelfBlock.FACING);
        for (int slot = 0; slot < tile.inventory.getSlots(); slot++) {
            ItemStack stack = tile.inventory.getStackInSlot(slot);
            if (stack.isEmpty()) continue;
            Vec3 center = ShelfLayout.center(facing, slot);
            matrix.pushPose(); matrix.translate(center.x, center.y, center.z);
            matrix.mulPose(Vector3f.YP.rotationDegrees(-facing.toYRot())); matrix.scale(.25F, .25F, .25F);
            Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemTransforms.TransformType.FIXED, light, overlay, matrix, buffer, 0);
            matrix.popPose();
        }
    }
}
