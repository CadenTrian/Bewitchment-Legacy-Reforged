package com.bewitchment.client;

import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.HumanoidArm;

/** Original Tabula geometry by cybercat5555. */
public final class LegacyCambionModel extends HumanoidModel<CambionEntity> {
    public LegacyCambionModel(boolean slim) {
        super(humanoidRoot(layer(slim).bakeRoot().getChild("bipedBody")));
    }

    // Vanilla animates each named limb. Keep the original body as their sole render root.
    private static ModelPart humanoidRoot(ModelPart torso) {
        return new ModelPart(
                java.util.List.of(),
                java.util.Map.of(
                        "body",
                        torso,
                        "hat",
                        new ModelPart(java.util.List.of(), java.util.Map.of()),
                        "head",
                        torso.getChild("bipedHead"),
                        "left_arm",
                        torso.getChild("bipedLeftArm"),
                        "right_arm",
                        torso.getChild("bipedRightArm"),
                        "left_leg",
                        torso.getChild("bipedLeftLeg"),
                        "right_leg",
                        torso.getChild("bipedRightLeg")));
    }

    private static LayerDefinition layer(boolean slim) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bipedBody =
                root.addOrReplaceChild(
                        "bipedBody",
                        CubeListBuilder.create()
                                .texOffs(16, 16)
                                .addBox(-4.0F, 0.0F, -2.0F, 8, 13, 4),
                        PartPose.offset(0.0F, -2.0F, 0.0F));
        bipedBody.addOrReplaceChild(
                "bipedRightLeg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .mirror()
                        .addBox(-2.0F, 0.0F, -2.0F, 4, 13, 4),
                PartPose.offset(-1.9F, 13.0F, 0.0F));
        PartDefinition bipedHead =
                bipedBody.addOrReplaceChild(
                        "bipedHead",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8),
                        PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition bipedLeftArm =
                bipedBody.addOrReplaceChild(
                        "bipedLeftArm",
                        CubeListBuilder.create()
                                .texOffs(40, 16)
                                .addBox(-1.0F, -2.0F, -2.0F, slim ? 3 : 4, 14, 4),
                        PartPose.offset(5.0F, 2.0F, 0.0F));
        bipedLeftArm.addOrReplaceChild(
                "lClaws",
                CubeListBuilder.create().texOffs(0, 34).addBox(-1.1F, 0.0F, -2.1F, 2, 3, 4),
                PartPose.offsetAndRotation(
                        slim ? 1.4F : 2.4F, 11.5F, 0.0F, 0.0F, 0.0F, 0.2792526803190927F));
        PartDefinition rUpperHorn01 =
                bipedHead.addOrReplaceChild(
                        "rUpperHorn01",
                        CubeListBuilder.create()
                                .texOffs(24, 0)
                                .mirror()
                                .addBox(-1.0F, -1.0F, -1.8F, 2, 2, 3),
                        PartPose.offsetAndRotation(
                                -2.0F,
                                -8.7F,
                                -0.5F,
                                0.8726646259971648F,
                                -0.17453292519943295F,
                                0.0F));
        bipedHead.addOrReplaceChild(
                "snout",
                CubeListBuilder.create().texOffs(21, 35).addBox(-1.5F, -1.0F, -2.0F, 3, 2, 3),
                PartPose.offsetAndRotation(
                        0.0F, -2.5F, slim ? -3.7F : -3.9F, 0.41887902047863906F, 0.0F, 0.0F));
        PartDefinition lHorn01 =
                bipedHead.addOrReplaceChild(
                        "lHorn01",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2),
                        PartPose.offsetAndRotation(
                                2.9F,
                                -7.3F,
                                0.6F,
                                -0.6108652381980153F,
                                0.0F,
                                1.3089969389957472F));
        PartDefinition rUpperHorn02a =
                rUpperHorn01.addOrReplaceChild(
                        "rUpperHorn02a",
                        CubeListBuilder.create()
                                .texOffs(33, 7)
                                .mirror()
                                .addBox(-0.2F, -0.8F, -0.5F, 1, 1, 3),
                        PartPose.offsetAndRotation(
                                0.0F,
                                0.0F,
                                0.9F,
                                -0.3141592653589793F,
                                -0.2617993877991494F,
                                0.0F));
        rUpperHorn02a.addOrReplaceChild(
                "rUpperHorn02c",
                CubeListBuilder.create()
                        .texOffs(33, 7)
                        .mirror()
                        .addBox(-0.2F, -0.2F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition lUpperHorn01 =
                bipedHead.addOrReplaceChild(
                        "lUpperHorn01",
                        CubeListBuilder.create()
                                .texOffs(24, 0)
                                .addBox(-1.0F, -1.0F, -1.8F, 2, 2, 3),
                        PartPose.offsetAndRotation(
                                2.0F,
                                -8.7F,
                                -0.5F,
                                0.8726646259971648F,
                                0.17453292519943295F,
                                0.0F));
        rUpperHorn02a.addOrReplaceChild(
                "rUpperHorn02d",
                CubeListBuilder.create()
                        .texOffs(33, 7)
                        .mirror()
                        .addBox(-0.8F, -0.2F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        if (slim)
            bipedBody.addOrReplaceChild(
                    "skirtFront",
                    CubeListBuilder.create().texOffs(0, 42).addBox(-4.5F, -0.1F, -0.5F, 9, 9, 2),
                    PartPose.offset(0.0F, 12.9F, -1.7F));
        if (slim)
            bipedBody.addOrReplaceChild(
                    "skirtBack",
                    CubeListBuilder.create().texOffs(0, 53).addBox(-4.5F, -0.1F, -0.5F, 9, 9, 2),
                    PartPose.offset(0.0F, 12.9F, 0.6F));
        rUpperHorn02a.addOrReplaceChild(
                "rUpperHorn02b",
                CubeListBuilder.create()
                        .texOffs(33, 7)
                        .mirror()
                        .addBox(-0.8F, -0.8F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        bipedHead.addOrReplaceChild(
                "hair01",
                CubeListBuilder.create()
                        .texOffs(40, 36)
                        .mirror()
                        .addBox(-4.01F, 0.0F, -0.1F, 8, 8, 1),
                PartPose.offsetAndRotation(0.0F, -7.2F, 3.2F, 0.3490658503988659F, 0.0F, 0.0F));
        PartDefinition bipedRightArm =
                bipedBody.addOrReplaceChild(
                        "bipedRightArm",
                        CubeListBuilder.create()
                                .texOffs(40, 16)
                                .mirror()
                                .addBox(slim ? -2.0F : -3.0F, -2.0F, -2.0F, slim ? 3 : 4, 14, 4),
                        PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition upperJaw =
                bipedHead.addOrReplaceChild(
                        "upperJaw",
                        CubeListBuilder.create()
                                .texOffs(slim ? 23 : 21, 41)
                                .addBox(-2.0F, -1.0F, -1.7F, 4, 2, 2),
                        PartPose.offset(0.0F, -1.4F, slim ? -3.8F : -4.0F));
        rUpperHorn02a.addOrReplaceChild(
                "rUpperHorn03",
                CubeListBuilder.create()
                        .texOffs(42, 7)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -0.4F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        0.0F, 0.0F, 2.4F, -0.17453292519943295F, -0.17453292519943295F, 0.0F));
        bipedBody.addOrReplaceChild(
                "bipedLeftLeg",
                CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4, 13, 4),
                PartPose.offset(1.9F, 13.0F, 0.0F));
        upperJaw.addOrReplaceChild(
                "cleft",
                CubeListBuilder.create()
                        .texOffs(slim ? 32 : 31, 43)
                        .addBox(-0.5F, -1.0F, -1.7F, 1, 2, 0),
                PartPose.offset(0.0F, 0.0F, -0.02F));
        PartDefinition lUpperHorn02a =
                lUpperHorn01.addOrReplaceChild(
                        "lUpperHorn02a",
                        CubeListBuilder.create()
                                .texOffs(33, 7)
                                .addBox(-0.2F, -0.8F, -0.5F, 1, 1, 3),
                        PartPose.offsetAndRotation(
                                0.0F, 0.0F, 0.9F, -0.3141592653589793F, 0.2617993877991494F, 0.0F));
        PartDefinition rHorn01 =
                bipedHead.addOrReplaceChild(
                        "rHorn01",
                        CubeListBuilder.create()
                                .texOffs(0, 0)
                                .mirror()
                                .addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2),
                        PartPose.offsetAndRotation(
                                -2.9F,
                                -7.3F,
                                0.6F,
                                -0.6108652381980153F,
                                0.0F,
                                -1.3089969389957472F));
        bipedHead.addOrReplaceChild(
                "lowerJaw",
                CubeListBuilder.create()
                        .texOffs(slim ? 23 : 21, 46)
                        .addBox(-1.5F, -0.5F, -1.6F, 3, 1, 2),
                PartPose.offset(0.0F, -0.4F, slim ? -3.8F : -4.0F));
        bipedHead.addOrReplaceChild(
                "hair00",
                CubeListBuilder.create().texOffs(38, 46).addBox(-3.99F, 0.0F, -1.0F, 8, 11, 2),
                PartPose.offsetAndRotation(0.0F, -5.5F, 3.2F, 0.13962634015954636F, 0.0F, 0.0F));
        PartDefinition lHorn02a =
                lHorn01.addOrReplaceChild(
                        "lHorn02a",
                        CubeListBuilder.create().texOffs(0, 4).addBox(-0.8F, -2.0F, -0.8F, 1, 2, 1),
                        PartPose.offsetAndRotation(
                                -0.1F,
                                -1.5F,
                                -0.1F,
                                -0.2617993877991494F,
                                0.0F,
                                0.40142572795869574F));
        lUpperHorn02a.addOrReplaceChild(
                "lUpperHorn02b",
                CubeListBuilder.create().texOffs(33, 7).addBox(-0.8F, -0.8F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn02a.addOrReplaceChild(
                "lHorn02b",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.2F, -2.0F, -0.8F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        bipedRightArm.addOrReplaceChild(
                "rClaws",
                CubeListBuilder.create()
                        .texOffs(0, 34)
                        .mirror()
                        .addBox(-1.1F, 0.0F, -2.1F, 2, 3, 4),
                PartPose.offsetAndRotation(
                        slim ? -1.2F : -2.4F, 11.5F, 0.0F, 0.0F, 0.0F, -0.2792526803190927F));
        lUpperHorn02a.addOrReplaceChild(
                "lUpperHorn02c",
                CubeListBuilder.create().texOffs(33, 7).addBox(-0.2F, -0.2F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition rHorn02a =
                rHorn01.addOrReplaceChild(
                        "rHorn02a",
                        CubeListBuilder.create()
                                .texOffs(0, 4)
                                .mirror()
                                .addBox(-0.8F, -2.0F, -0.8F, 1, 2, 1),
                        PartPose.offsetAndRotation(
                                0.1F,
                                -1.5F,
                                -0.1F,
                                -0.2617993877991494F,
                                0.0F,
                                -0.40142572795869574F));
        PartDefinition lHorn03a =
                lHorn02a.addOrReplaceChild(
                        "lHorn03a",
                        CubeListBuilder.create().texOffs(0, 4).addBox(-0.7F, -2.0F, -0.7F, 1, 2, 1),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -1.6F,
                                0.0F,
                                -0.17453292519943295F,
                                0.0F,
                                0.4363323129985824F));
        rHorn02a.addOrReplaceChild(
                "rHorn02c",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.8F, -2.0F, -0.2F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lUpperHorn02a.addOrReplaceChild(
                "lUpperHorn03",
                CubeListBuilder.create().texOffs(42, 7).addBox(-0.5F, -0.5F, -0.4F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        0.0F, 0.0F, 2.4F, -0.17453292519943295F, 0.17453292519943295F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn03d_1",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.3F, -2.0F, -0.3F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lUpperHorn02a.addOrReplaceChild(
                "lUpperHorn02d",
                CubeListBuilder.create().texOffs(33, 7).addBox(-0.8F, -0.2F, -0.5F, 1, 1, 3),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn02a.addOrReplaceChild(
                "lHorn03d",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.2F, -2.0F, -0.2F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn02a.addOrReplaceChild(
                "lHorn02c",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.8F, -2.0F, -0.2F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition rHorn03a =
                rHorn02a.addOrReplaceChild(
                        "rHorn03a",
                        CubeListBuilder.create()
                                .texOffs(0, 4)
                                .mirror()
                                .addBox(-0.7F, -2.0F, -0.7F, 1, 2, 1),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -1.6F,
                                0.0F,
                                -0.17453292519943295F,
                                0.0F,
                                -0.4363323129985824F));
        lHorn03a.addOrReplaceChild(
                "lHorn03c",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.7F, -2.0F, -0.3F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn02a.addOrReplaceChild(
                "rHorn02b",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.2F, -2.0F, -0.8F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition lHorn04 =
                lHorn03a.addOrReplaceChild(
                        "lHorn04",
                        CubeListBuilder.create()
                                .texOffs(49, 0)
                                .addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -1.7F,
                                0.0F,
                                0.05235987755982988F,
                                0.0F,
                                0.13962634015954636F));
        rHorn02a.addOrReplaceChild(
                "rHorn03d",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.2F, -2.0F, -0.2F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03b",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.3F, -2.0F, -0.7F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03d_1",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.3F, -2.0F, -0.3F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn03b",
                CubeListBuilder.create().texOffs(0, 4).addBox(-0.3F, -2.0F, -0.7F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03c",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .mirror()
                        .addBox(-0.7F, -2.0F, -0.3F, 1, 2, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn04.addOrReplaceChild(
                "lHorn05",
                CubeListBuilder.create().texOffs(43, 0).addBox(-0.5F, -2.1F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(
                        0.0F, -2.7F, 0.0F, 0.05235987755982988F, 0.0F, -0.3141592653589793F));
        PartDefinition rHorn04 =
                rHorn03a.addOrReplaceChild(
                        "rHorn04",
                        CubeListBuilder.create()
                                .texOffs(49, 0)
                                .mirror()
                                .addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -1.7F,
                                0.0F,
                                0.05235987755982988F,
                                0.0F,
                                -0.13962634015954636F));
        rHorn04.addOrReplaceChild(
                "rHorn05",
                CubeListBuilder.create()
                        .texOffs(43, 0)
                        .mirror()
                        .addBox(-0.5F, -2.1F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(
                        0.0F, -2.7F, 0.0F, 0.05235987755982988F, 0.0F, 0.3141592653589793F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            CambionEntity entity, float swing, float amount, float age, float yaw, float pitch) {
        leftArmPose = entity.getOffhandItem().isEmpty() ? ArmPose.EMPTY : ArmPose.ITEM;
        rightArmPose = entity.getMainHandItem().isEmpty() ? ArmPose.EMPTY : ArmPose.ITEM;
        if (entity.getMainArm() == HumanoidArm.LEFT) {
            ArmPose pose = leftArmPose;
            leftArmPose = rightArmPose;
            rightArmPose = pose;
        }
        crouching = entity.isCrouching();
        super.setupAnim(entity, swing, amount, age, yaw, pitch);
        body.y = -2; // Original torso origin, retained after vanilla pose setup.
    }

    @Override
    public void renderToBuffer(
            PoseStack matrices,
            VertexConsumer vertices,
            int light,
            int overlay,
            float r,
            float g,
            float b,
            float a) {
        body.render(matrices, vertices, light, overlay, r, g, b, a);
    }

    @Override
    public void translateToHand(HumanoidArm side, PoseStack matrices) {
        body.translateAndRotate(matrices);
        matrices.translate(.020, .1, 0);
        super.translateToHand(side, matrices);
    }
}
