package com.bewitchment.client;

import com.bewitchment.block.DragonsBloodChestBlock;
import com.bewitchment.machine.DragonsBloodChestTile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.resources.ResourceLocation;

/** Preserves the original ModelChest geometry and 64x64 texture layout. */
public final class DragonsBloodChestRenderer implements BlockEntityRenderer<DragonsBloodChestTile> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/block/dragons_blood_chest.png");
    private final ModelPart lid, latch, base;
    public DragonsBloodChestRenderer(BlockEntityRendererProvider.Context context) {
        var mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 0).addBox(0, -5, -14, 14, 5, 14), PartPose.offset(1, 7, 15));
        mesh.getRoot().addOrReplaceChild("latch", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -2, -15, 2, 4, 1), PartPose.offset(8, 7, 15));
        mesh.getRoot().addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 19).addBox(0, 0, 0, 14, 10, 14), PartPose.offset(1, 6, 1));
        var root = LayerDefinition.create(mesh, 64, 64).bakeRoot();
        lid = root.getChild("lid"); latch = root.getChild("latch"); base = root.getChild("base");
    }
    @Override public void render(DragonsBloodChestTile tile, float partial, PoseStack matrix, MultiBufferSource buffer, int light, int overlay) {
        matrix.pushPose(); matrix.translate(0, 1, 1); matrix.scale(1, -1, -1);
        matrix.translate(.5, .5, .5); matrix.mulPose(Vector3f.YP.rotationDegrees(tile.getBlockState().getValue(DragonsBloodChestBlock.FACING).toYRot())); matrix.translate(-.5, -.5, -.5);
        float remaining = 1 - tile.getOpenNess(partial);
        lid.xRot = -(1 - remaining * remaining * remaining) * (float) Math.PI / 2; latch.xRot = lid.xRot;
        var vertices = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        lid.render(matrix, vertices, light, overlay); latch.render(matrix, vertices, light, overlay); base.render(matrix, vertices, light, overlay);
        matrix.popPose();
    }
}

