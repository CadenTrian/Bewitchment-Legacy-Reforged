package com.bewitchment.client;

import com.bewitchment.entity.BroomEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public final class BroomRenderer extends EntityRenderer<BroomEntity> {
    private final Model model = new Model();

    public BroomRenderer(EntityRendererProvider.Context manager) {
        super(manager);
        shadowRadius = .4F;
    }

    @Override
    public ResourceLocation getTextureLocation(BroomEntity broom) {
        return ResourceLocation.fromNamespaceAndPath(
                "bewitchment", "textures/entity/" + broom.kind.id() + ".png");
    }

    @Override
    public void render(
            BroomEntity broom,
            float yaw,
            float partial,
            PoseStack pose,
            MultiBufferSource buffers,
            int light) {
        pose.pushPose();
        pose.translate(0, -.5, 0);
        pose.mulPose(
                Vector3f.YP.rotationDegrees(
                        90
                                - com.bewitchment.entity.BroomRules.renderYaw(
                                        broom.yRotO, broom.getYRot(), partial)));
        model.setupAnim(broom, 0, 0, broom.tickCount + partial, 0, 0);
        pose.scale(1.2F, 1, 1);
        model.renderToBuffer(
                pose,
                buffers.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(broom))),
                light,
                net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY,
                1,
                1,
                1,
                1);
        pose.popPose();
        super.render(broom, yaw, partial, pose, buffers, light);
    }

    public static final class Model extends EntityModel<BroomEntity> {
        public final ModelPart handle, twigsBound, twigs;

        public Model() {
            MeshDefinition mesh = new MeshDefinition();
            PartDefinition root = mesh.getRoot();
            PartDefinition shaft =
                    root.addOrReplaceChild(
                            "handle",
                            CubeListBuilder.create()
                                    .texOffs(0, 0)
                                    .addBox(0, 0, 0, 16, 1, 1, new CubeDeformation(.4F)),
                            PartPose.offset(-13, 16, 0));
            shaft.addOrReplaceChild(
                    "twigsBound",
                    CubeListBuilder.create()
                            .texOffs(0, 2)
                            .addBox(0, 0, 0, 1, 3, 3, new CubeDeformation(.5F)),
                    PartPose.offset(17, -1, -1));
            shaft.addOrReplaceChild(
                    "twigs",
                    CubeListBuilder.create()
                            .texOffs(39, 0)
                            .addBox(0, 0, 0, 6, 5, 5, new CubeDeformation(.5F)),
                    PartPose.offset(18, -2, -2));
            handle = LayerDefinition.create(mesh, 64, 32).bakeRoot().getChild("handle");
            twigsBound = handle.getChild("twigsBound");
            twigs = handle.getChild("twigs");
        }

        @Override
        public void setupAnim(
                BroomEntity entity, float swing, float amount, float age, float yaw, float pitch) {
            pose(age, entity.isVehicle());
        }

        public void pose(float age, boolean mounted) {
            float sin = Mth.sin(age * .10471975512F),
                    cos = Mth.cos(age * .10471975512F),
                    scale = mounted ? .1F : 1;
            handle.setPos(-13 + .2F * sin * scale, 16 + .3F * sin * scale, .2F * cos * scale);
            handle.xRot = sin * (mounted ? .01745329251F : .05235987755F);
            handle.yRot = cos * (mounted ? .01745329251F : .05235987755F);
        }

        @Override
        public void renderToBuffer(
                PoseStack pose,
                VertexConsumer vertices,
                int light,
                int overlay,
                float r,
                float g,
                float b,
                float a) {
            handle.render(pose, vertices, light, overlay, r, g, b, a);
        }
    }
}
