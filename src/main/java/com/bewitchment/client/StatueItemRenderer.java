package com.bewitchment.client;

import com.bewitchment.block.StatueBlock;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.world.item.*;

public final class StatueItemRenderer extends BlockEntityWithoutLevelRenderer {
    public static final StatueItemRenderer INSTANCE = new StatueItemRenderer();

    public StatueItemRenderer() {
        super(
                net.minecraft.client.Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                net.minecraft.client.Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(
            ItemStack stack,
            ItemTransforms.TransformType transform,
            PoseStack matrix,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        if (!(stack.getItem() instanceof BlockItem)
                || !(((BlockItem) stack.getItem()).getBlock() instanceof StatueBlock)) return;
        StatueBlock block = (StatueBlock) ((BlockItem) stack.getItem()).getBlock();
        // The item JSON frames a two-block model. Keep the tall models' horns and
        // wings inside their inventory slots while retaining the full-size world mesh.
        boolean gui = transform == ItemTransforms.TransformType.GUI;
        float scale =
                gui ? (block.idol ? 1F : Math.min(.84F, 2F / block.height)) : 1F / block.height;
        matrix.pushPose();
        matrix.translate(0.5, gui && block.idol && block.height == 1 ? .35 : 0, 0.5);
        matrix.scale(scale, scale, scale);
        matrix.translate(-0.5, 0, -0.5);
        StatueRenderer.renderStatue(block, 0, matrix, buffer, light, overlay);
        matrix.popPose();
    }
}
