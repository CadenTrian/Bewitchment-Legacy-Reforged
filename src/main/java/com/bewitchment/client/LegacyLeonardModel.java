package com.bewitchment.client;

import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.HumanoidArm;

/** Original Tabula geometry by cybercat5555. */
public final class LegacyLeonardModel extends HumanoidModel<LeonardEntity> {
    public LegacyLeonardModel() {
        super(humanoidRoot(layer().bakeRoot().getChild("body")));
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
                        torso.getChild("head"),
                        "left_arm",
                        torso.getChild("leftArm"),
                        "right_arm",
                        torso.getChild("rightArm"),
                        "left_leg",
                        torso.getChild("leftLeg"),
                        "right_leg",
                        torso.getChild("rightLeg")));
    }

    private static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body =
                root.addOrReplaceChild(
                        "body",
                        CubeListBuilder.create()
                                .texOffs(17, 16)
                                .addBox(-4.0F, 0.0F, -2.0F, 8, 13, 4),
                        PartPose.offset(0.0F, -5.8F, 0.0F));
        PartDefinition rightArm =
                body.addOrReplaceChild(
                        "rightArm",
                        CubeListBuilder.create()
                                .texOffs(44, 14)
                                .mirror()
                                .addBox(-2.0F, -2.0F, -2.0F, 3, 8, 4),
                        PartPose.offsetAndRotation(
                                -5.0F,
                                2.2F,
                                0.0F,
                                0.08726646259971647F,
                                0.0F,
                                0.10000736613927509F));
        PartDefinition rightLeg =
                body.addOrReplaceChild(
                        "rightLeg",
                        CubeListBuilder.create()
                                .texOffs(0, 14)
                                .mirror()
                                .addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4),
                        PartPose.offsetAndRotation(
                                -1.9F,
                                12.5F,
                                0.1F,
                                -0.06981317007977318F,
                                0.0F,
                                0.06981317007977318F));
        PartDefinition rLeg02 =
                rightLeg.addOrReplaceChild(
                        "rLeg02",
                        CubeListBuilder.create()
                                .texOffs(0, 29)
                                .mirror()
                                .addBox(-1.5F, -0.1F, -1.5F, 3, 7, 3),
                        PartPose.offsetAndRotation(
                                0.0F,
                                9.7F,
                                0.0F,
                                0.06981317007977318F,
                                0.0F,
                                -0.06981317007977318F));
        PartDefinition leftArm =
                body.addOrReplaceChild(
                        "leftArm",
                        CubeListBuilder.create()
                                .texOffs(44, 14)
                                .addBox(-1.0F, -2.0F, -2.0F, 3, 8, 4),
                        PartPose.offsetAndRotation(
                                5.0F,
                                2.2F,
                                -0.0F,
                                0.08726646259971647F,
                                0.0F,
                                -0.10000736613927509F));
        body.addOrReplaceChild(
                "beltBuckle02",
                CubeListBuilder.create().texOffs(51, 60).addBox(-1.0F, -0.5F, -1.0F, 2, 1, 1),
                PartPose.offset(0.0F, 12.5F, -1.3F));
        PartDefinition rFoot =
                rLeg02.addOrReplaceChild(
                        "rFoot",
                        CubeListBuilder.create()
                                .texOffs(0, 40)
                                .mirror()
                                .addBox(-1.5F, -0.5F, -2.4F, 3, 1, 3),
                        PartPose.offsetAndRotation(
                                0.0F, 7.1F, 0.8F, 0.0F, 0.05235987755982988F, 0.0F));
        PartDefinition leftLeg =
                body.addOrReplaceChild(
                        "leftLeg",
                        CubeListBuilder.create()
                                .texOffs(0, 14)
                                .addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4),
                        PartPose.offsetAndRotation(
                                1.9F,
                                12.5F,
                                0.1F,
                                -0.06981317007977318F,
                                0.0F,
                                -0.06981317007977318F));
        rFoot.addOrReplaceChild(
                "rClaw01",
                CubeListBuilder.create()
                        .texOffs(0, 46)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        -1.0F, 0.1F, -1.6F, 0.05235987755982988F, 0.3141592653589793F, 0.0F));
        body.addOrReplaceChild(
                "chestFur02",
                CubeListBuilder.create().texOffs(43, 47).addBox(-2.5F, 0.0F, -1.0F, 5, 5, 2),
                PartPose.offsetAndRotation(0.0F, 0.7F, -1.1F, -0.3490658503988659F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "beltBuckle03",
                CubeListBuilder.create().texOffs(58, 58).addBox(-0.5F, -0.5F, -1.0F, 1, 1, 1),
                PartPose.offset(0.5F, 11.5F, -1.3F));
        body.addOrReplaceChild(
                "beltBuckle01",
                CubeListBuilder.create().texOffs(51, 56).addBox(-1.0F, -0.5F, -1.0F, 2, 1, 1),
                PartPose.offset(0.0F, 10.5F, -1.3F));
        PartDefinition head =
                body.addOrReplaceChild(
                        "head",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.4F, 6, 6, 6),
                        PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition lLeg02 =
                leftLeg.addOrReplaceChild(
                        "lLeg02",
                        CubeListBuilder.create()
                                .texOffs(0, 29)
                                .addBox(-1.5F, -0.1F, -1.5F, 3, 7, 3),
                        PartPose.offsetAndRotation(
                                0.0F,
                                9.7F,
                                0.0F,
                                0.06981317007977318F,
                                0.0F,
                                0.06981317007977318F));
        PartDefinition lFoot =
                lLeg02.addOrReplaceChild(
                        "lFoot",
                        CubeListBuilder.create()
                                .texOffs(0, 40)
                                .addBox(-1.5F, -0.5F, -2.4F, 3, 1, 3),
                        PartPose.offsetAndRotation(
                                0.0F, 7.1F, 0.8F, 0.0F, -0.05235987755982988F, 0.0F));
        head.addOrReplaceChild(
                "muzzleUpper02",
                CubeListBuilder.create().texOffs(12, 45).addBox(-2.3F, -1.8F, -3.5F, 1, 2, 4),
                PartPose.offsetAndRotation(0.0F, -1.4F, -3.8F, 0.06981317007977318F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "chestFur01",
                CubeListBuilder.create().texOffs(43, 38).addBox(-3.0F, 0.0F, -1.0F, 6, 6, 2),
                PartPose.offsetAndRotation(0.0F, 1.4F, -1.1F, -0.19198621771937624F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild(
                "rClaw03",
                CubeListBuilder.create()
                        .texOffs(0, 46)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        1.0F, 0.1F, -1.6F, 0.05235987755982988F, -0.3141592653589793F, 0.0F));
        rightArm.addOrReplaceChild(
                "rightArm01",
                CubeListBuilder.create()
                        .texOffs(44, 26)
                        .mirror()
                        .addBox(-1.51F, -0.3F, -2.0F, 3, 8, 4),
                PartPose.offsetAndRotation(-0.5F, 5.7F, -0.0F, -0.17453292519943295F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild(
                "lWebbing01",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.0F, 0.0F, -2.4F, 2, 0, 2),
                PartPose.offsetAndRotation(
                        0.3F, 0.0F, -2.1F, 0.06981317007977318F, -0.3490658503988659F, 0.0F));
        PartDefinition lHorn01 =
                head.addOrReplaceChild(
                        "lHorn01",
                        CubeListBuilder.create()
                                .texOffs(25, 0)
                                .addBox(-1.0F, -3.0F, -1.0F, 2, 3, 2),
                        PartPose.offsetAndRotation(
                                1.8F,
                                -5.0F,
                                -1.5F,
                                -0.5235987755982988F,
                                0.0F,
                                0.5235987755982988F));
        rFoot.addOrReplaceChild(
                "rWebbing01",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .mirror()
                        .addBox(-1.0F, 0.0F, -2.4F, 2, 0, 2),
                PartPose.offsetAndRotation(
                        -0.3F, 0.0F, -2.1F, 0.06981317007977318F, 0.3490658503988659F, 0.0F));
        leftArm.addOrReplaceChild(
                "leftArm01",
                CubeListBuilder.create().texOffs(44, 26).addBox(-1.49F, -0.3F, -2.0F, 3, 8, 4),
                PartPose.offsetAndRotation(0.5F, 5.7F, -0.0F, -0.17453292519943295F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild(
                "rWebbing02",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.0F, 0.0F, -2.4F, 2, 0, 2),
                PartPose.offsetAndRotation(
                        0.3F, 0.0F, -2.1F, 0.06981317007977318F, -0.3490658503988659F, 0.0F));
        lFoot.addOrReplaceChild(
                "lClaw02",
                CubeListBuilder.create().texOffs(0, 46).addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(0.0F, 0.1F, -2.0F, 0.05235987755982988F, 0.0F, 0.0F));
        PartDefinition lHorn02 =
                lHorn01.addOrReplaceChild(
                        "lHorn02",
                        CubeListBuilder.create()
                                .texOffs(25, 0)
                                .addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -2.7F,
                                0.0F,
                                -0.13962634015954636F,
                                0.0F,
                                0.20943951023931953F));
        head.addOrReplaceChild(
                "rEar",
                CubeListBuilder.create()
                        .texOffs(40, 0)
                        .mirror()
                        .addBox(-4.0F, -0.5F, -1.0F, 4, 1, 2),
                PartPose.offsetAndRotation(
                        -2.6F, -4.3F, 0.0F, -0.5235987755982988F, 0.0F, -0.3141592653589793F));
        PartDefinition mHorn01 =
                head.addOrReplaceChild(
                        "mHorn01",
                        CubeListBuilder.create()
                                .texOffs(41, 5)
                                .addBox(-1.0F, -3.0F, -1.0F, 2, 3, 2),
                        PartPose.offsetAndRotation(
                                0.0F, -5.2F, -0.2F, -0.9599310885968813F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild(
                "lClaw01",
                CubeListBuilder.create().texOffs(0, 46).addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        1.0F, 0.1F, -1.6F, 0.05235987755982988F, -0.3141592653589793F, 0.0F));
        rFoot.addOrReplaceChild(
                "rClaw02",
                CubeListBuilder.create()
                        .texOffs(0, 46)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(0.0F, 0.1F, -2.0F, 0.05235987755982988F, 0.0F, 0.0F));
        PartDefinition mHorn02 =
                mHorn01.addOrReplaceChild(
                        "mHorn02",
                        CubeListBuilder.create()
                                .texOffs(40, 11)
                                .addBox(-1.0F, -3.0F, -1.0F, 2, 3, 2),
                        PartPose.offsetAndRotation(
                                0.0F, -2.7F, 0.0F, -0.13962634015954636F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "muzzleUpper",
                CubeListBuilder.create().texOffs(24, 45).addBox(-1.6F, -1.8F, -3.5F, 4, 2, 4),
                PartPose.offsetAndRotation(0.0F, -1.4F, -3.8F, 0.06981317007977318F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "lEar",
                CubeListBuilder.create().texOffs(40, 0).addBox(0.0F, -0.5F, -1.0F, 4, 1, 2),
                PartPose.offsetAndRotation(
                        2.6F, -4.3F, 0.0F, -0.5235987755982988F, 0.0F, 0.3141592653589793F));
        PartDefinition muzzleLower =
                head.addOrReplaceChild(
                        "muzzleLower",
                        CubeListBuilder.create()
                                .texOffs(23, 54)
                                .addBox(-2.0F, -0.5F, -3.5F, 4, 1, 4),
                        PartPose.offsetAndRotation(
                                0.0F, -0.8F, -3.6F, 0.06981317007977318F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create().texOffs(24, 36).addBox(-2.0F, -1.0F, -4.4F, 4, 2, 5),
                PartPose.offsetAndRotation(0.0F, -4.1F, -3.3F, 0.41887902047863906F, 0.0F, 0.0F));
        PartDefinition rHorn01 =
                head.addOrReplaceChild(
                        "rHorn01",
                        CubeListBuilder.create()
                                .texOffs(25, 0)
                                .mirror()
                                .addBox(-1.0F, -3.0F, -1.0F, 2, 3, 2),
                        PartPose.offsetAndRotation(
                                -1.8F,
                                -5.0F,
                                -1.5F,
                                -0.5235987755982988F,
                                0.0F,
                                -0.5235987755982988F));
        lFoot.addOrReplaceChild(
                "lWebbing02",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .mirror()
                        .addBox(-1.0F, 0.0F, -2.4F, 2, 0, 2),
                PartPose.offsetAndRotation(
                        -0.3F, 0.0F, -2.1F, 0.06981317007977318F, 0.3490658503988659F, 0.0F));
        lFoot.addOrReplaceChild(
                "lClaw03",
                CubeListBuilder.create().texOffs(0, 46).addBox(-0.5F, -0.5F, -3.3F, 1, 1, 3),
                PartPose.offsetAndRotation(
                        -1.0F, 0.1F, -1.6F, 0.05235987755982988F, 0.3141592653589793F, 0.0F));
        PartDefinition mHorn03a =
                mHorn02.addOrReplaceChild(
                        "mHorn03a",
                        CubeListBuilder.create()
                                .texOffs(25, 6)
                                .addBox(-0.8F, -2.8F, -0.8F, 1, 3, 1),
                        PartPose.offsetAndRotation(
                                0.0F, -2.8F, 0.0F, -0.3141592653589793F, 0.0F, 0.0F));
        PartDefinition rHorn02 =
                rHorn01.addOrReplaceChild(
                        "rHorn02",
                        CubeListBuilder.create()
                                .texOffs(25, 0)
                                .mirror()
                                .addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2),
                        PartPose.offsetAndRotation(
                                0.0F,
                                -2.7F,
                                0.0F,
                                -0.13962634015954636F,
                                0.0F,
                                -0.20943951023931953F));
        mHorn03a.addOrReplaceChild(
                "mHorn04",
                CubeListBuilder.create().texOffs(50, 7).addBox(-0.5F, -3.7F, -0.5F, 1, 4, 1),
                PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.2617993877991494F, 0.0F, 0.0F));
        PartDefinition rHorn03a =
                rHorn02.addOrReplaceChild(
                        "rHorn03a",
                        CubeListBuilder.create()
                                .texOffs(25, 6)
                                .mirror()
                                .addBox(-0.8F, -2.8F, -0.8F, 1, 3, 1),
                        PartPose.offsetAndRotation(
                                0.0F, -1.9F, 0.0F, -0.3141592653589793F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03b",
                CubeListBuilder.create()
                        .texOffs(25, 6)
                        .mirror()
                        .addBox(-0.2F, -2.8F, -0.8F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        mHorn03a.addOrReplaceChild(
                "mHorn03c",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.8F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03c",
                CubeListBuilder.create()
                        .texOffs(25, 6)
                        .mirror()
                        .addBox(-0.8F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        muzzleLower.addOrReplaceChild(
                "beard",
                CubeListBuilder.create().texOffs(53, 0).addBox(-1.5F, 0.0F, -1.0F, 3, 3, 2),
                PartPose.offsetAndRotation(0.0F, 0.3F, -2.0F, -0.10471975511965977F, 0.0F, 0.0F));
        PartDefinition lHorn03a =
                lHorn02.addOrReplaceChild(
                        "lHorn03a",
                        CubeListBuilder.create()
                                .texOffs(25, 6)
                                .addBox(-0.8F, -2.8F, -0.8F, 1, 3, 1),
                        PartPose.offsetAndRotation(
                                0.0F, -1.9F, 0.0F, -0.3141592653589793F, 0.0F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn03c",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.8F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn03d",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.2F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn04",
                CubeListBuilder.create().texOffs(31, 6).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),
                PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.2617993877991494F, 0.0F, 0.0F));
        mHorn03a.addOrReplaceChild(
                "mHorn03b",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.2F, -2.8F, -0.8F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        mHorn03a.addOrReplaceChild(
                "mHorn03d",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.2F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        lHorn03a.addOrReplaceChild(
                "lHorn03b",
                CubeListBuilder.create().texOffs(25, 6).addBox(-0.2F, -2.8F, -0.8F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn03d",
                CubeListBuilder.create()
                        .texOffs(25, 6)
                        .mirror()
                        .addBox(-0.2F, -2.8F, -0.2F, 1, 3, 1),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        rHorn03a.addOrReplaceChild(
                "rHorn04",
                CubeListBuilder.create()
                        .texOffs(31, 6)
                        .mirror()
                        .addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),
                PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.2617993877991494F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void renderToBuffer(
            PoseStack m,
            VertexConsumer v,
            int light,
            int overlay,
            float r,
            float g,
            float b,
            float a) {
        body.render(m, v, light, overlay, r, g, b, a);
    }

    @Override
    public void translateToHand(HumanoidArm side, PoseStack matrices) {
        matrices.translate(.025F, -.22F, 0);
        super.translateToHand(side, matrices);
    }
}
