package com.bewitchment.client;

import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

/** Original Tabula geometry by cybercat5555. */
public final class LegacyImpModel extends EntityModel<ImpEntity> {
    public final ModelPart bipedLeftLeg,
            bipedHead,
            tail00,
            bipedLeftArm,
            rightWing00,
            bipedRightArm,
            bipedRightLeg,
            tail01,
            bipedBody,
            leftWing00;

    public LegacyImpModel() {
        ModelPart root = layer().bakeRoot();
        bipedLeftLeg = root.getChild("bipedBody").getChild("bipedLeftLeg");
        bipedHead = root.getChild("bipedBody").getChild("bipedHead");
        tail00 = root.getChild("bipedBody").getChild("tail00");
        bipedLeftArm = root.getChild("bipedBody").getChild("bipedLeftArm");
        rightWing00 = root.getChild("bipedBody").getChild("rightWing00");
        bipedRightArm = root.getChild("bipedBody").getChild("bipedRightArm");
        bipedRightLeg = root.getChild("bipedBody").getChild("bipedRightLeg");
        tail01 = root.getChild("bipedBody").getChild("tail00").getChild("tail01");
        bipedBody = root.getChild("bipedBody");
        leftWing00 = root.getChild("bipedBody").getChild("leftWing00");
    }

    private static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bipedBody =
                root.addOrReplaceChild(
                        "bipedBody",
                        CubeListBuilder.create().texOffs(16, 16).addBox(-3, 0, -2, 6, 10, 4),
                        PartPose.offset(0, 1.5f, 0));
        PartDefinition leftWing00 =
                bipedBody.addOrReplaceChild(
                        "leftWing00",
                        CubeListBuilder.create().texOffs(25, 42).addBox(-0.5f, -1, 0, 1, 2, 3),
                        PartPose.offsetAndRotation(2.5f, 2.4f, 1.8f, 0.4f, 0.42f, 0));
        PartDefinition leftWing01 =
                leftWing00.addOrReplaceChild(
                        "leftWing01",
                        CubeListBuilder.create().texOffs(25, 48).addBox(-0.5f, -1, 0, 1, 2, 5),
                        PartPose.offsetAndRotation(0.1f, 0, 2.5f, 0.52f, 0, 0));
        PartDefinition bipedLeftLeg =
                bipedBody.addOrReplaceChild(
                        "bipedLeftLeg",
                        CubeListBuilder.create().texOffs(0, 16).addBox(-1.5f, 0, -2, 3, 6, 4),
                        PartPose.offsetAndRotation(1.5f, 9, 0.2f, -0.26f, 0, -0.1f));
        PartDefinition bipedHead =
                bipedBody.addOrReplaceChild(
                        "bipedHead",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-3, -6, -3.5f, 6, 6, 6),
                        PartPose.offset(0, 0, 0.4f));
        bipedHead.addOrReplaceChild(
                "upperJaw01",
                CubeListBuilder.create().texOffs(53, 6).addBox(-1.7f, -1, -1.7f, 1, 2, 2),
                PartPose.offset(0, -2, -3.3f));
        PartDefinition leftLeg01 =
                bipedLeftLeg.addOrReplaceChild(
                        "leftLeg01",
                        CubeListBuilder.create().texOffs(0, 27).addBox(-1.5f, 0, -1.4f, 3, 5, 3),
                        PartPose.offsetAndRotation(-0.1f, 5, -0.7f, 0.61f, 0, 0.1f));
        PartDefinition leftWing02 =
                leftWing01.addOrReplaceChild(
                        "leftWing02",
                        CubeListBuilder.create().texOffs(25, 56).addBox(-0.5f, 0, -0.5f, 1, 5, 1),
                        PartPose.offsetAndRotation(0.1f, -0.5f, 4.6f, 0.63f, 0, 0));
        PartDefinition tail00 =
                bipedBody.addOrReplaceChild(
                        "tail00",
                        CubeListBuilder.create().texOffs(13, 37).addBox(-1, -1, 0, 2, 2, 3),
                        PartPose.offsetAndRotation(0, 8.5f, 1.1f, -1.05f, 0, 0));
        bipedHead.addOrReplaceChild(
                "lowerJaw",
                CubeListBuilder.create().texOffs(41, 11).addBox(-1.5f, -0.5f, -1.6f, 3, 1, 2),
                PartPose.offset(0, -0.7f, -3.3f));
        bipedHead.addOrReplaceChild(
                "snout",
                CubeListBuilder.create().texOffs(22, 0).addBox(-1.5f, -1, -1.9f, 3, 2, 3),
                PartPose.offsetAndRotation(0, -3.1f, -3.5f, 0.42f, 0, 0));
        PartDefinition leftHorn00a =
                bipedHead.addOrReplaceChild(
                        "leftHorn00a",
                        CubeListBuilder.create()
                                .texOffs(35, 5)
                                .addBox(-0.8f, -2.5f, -0.8f, 1, 3, 1),
                        PartPose.offsetAndRotation(2.1f, -5.7f, -1.8f, 0, 0, 0.23f));
        bipedBody.addOrReplaceChild(
                "bipedLeftArm",
                CubeListBuilder.create().texOffs(40, 16).addBox(-1, -2, -1.5f, 3, 11, 3),
                PartPose.offsetAndRotation(4, 2, -0.1f, 0, 0, -0.1f));
        PartDefinition rightWing00 =
                bipedBody.addOrReplaceChild(
                        "rightWing00",
                        CubeListBuilder.create()
                                .texOffs(25, 42)
                                .mirror()
                                .addBox(-0.5f, -1, 0, 1, 2, 3),
                        PartPose.offsetAndRotation(-2.5f, 2.4f, 1.8f, 0.4f, -0.42f, 0));
        bipedBody.addOrReplaceChild(
                "bipedRightArm",
                CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-2, -2, -1.5f, 3, 11, 3),
                PartPose.offsetAndRotation(-4, 2, -0.1f, 0, 0, 0.1f));
        PartDefinition bipedRightLeg =
                bipedBody.addOrReplaceChild(
                        "bipedRightLeg",
                        CubeListBuilder.create()
                                .texOffs(0, 16)
                                .mirror()
                                .addBox(-1.5f, 0, -2, 3, 6, 4),
                        PartPose.offsetAndRotation(-1.5f, 9, 0.2f, -0.26f, 0, 0.1f));
        PartDefinition rightHorn00a =
                bipedHead.addOrReplaceChild(
                        "rightHorn00a",
                        CubeListBuilder.create()
                                .texOffs(35, 5)
                                .mirror()
                                .addBox(-0.8f, -2.5f, -0.8f, 1, 3, 1),
                        PartPose.offsetAndRotation(-2.1f, -5.7f, -1.8f, 0, 0, -0.23f));
        bipedHead.addOrReplaceChild(
                "upperJaw00",
                CubeListBuilder.create().texOffs(41, 6).addBox(-1.3f, -1, -1.7f, 3, 2, 2),
                PartPose.offset(0, -2, -3.3f));
        leftLeg01.addOrReplaceChild(
                "lLegfur",
                CubeListBuilder.create().texOffs(51, 53).addBox(0, -0.7f, 0, 0, 6, 3),
                PartPose.offsetAndRotation(0, 3.8f, 0, -0.1f, 0, 0));
        PartDefinition rightEar00 =
                bipedHead.addOrReplaceChild(
                        "rightEar00",
                        CubeListBuilder.create()
                                .texOffs(42, 0)
                                .mirror()
                                .addBox(-1, -3, -0.9f, 1, 3, 2),
                        PartPose.offsetAndRotation(-2.1f, -4, 0.2f, -0.44f, -0.4f, -0.44f));
        rightHorn00a.addOrReplaceChild(
                "rightHorn01",
                CubeListBuilder.create().texOffs(35, 10).mirror().addBox(-0.5f, -3, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0, -1.7f, 0, -0.14f, 0, 0.1f));
        leftHorn00a.addOrReplaceChild(
                "leftHorn00b",
                CubeListBuilder.create().texOffs(35, 5).addBox(-0.2f, -2.5f, -0.8f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        rightHorn00a.addOrReplaceChild(
                "rightHorn00c",
                CubeListBuilder.create()
                        .texOffs(35, 5)
                        .mirror()
                        .addBox(-0.8f, -2.5f, -0.2f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        PartDefinition leftEar00 =
                bipedHead.addOrReplaceChild(
                        "leftEar00",
                        CubeListBuilder.create().texOffs(42, 0).addBox(0, -3, -0.9f, 1, 3, 2),
                        PartPose.offsetAndRotation(2.1f, -4, 0.2f, -0.44f, 0.4f, 0.44f));
        leftWing01.addOrReplaceChild(
                "leftWingMemebrane",
                CubeListBuilder.create().texOffs(42, 33).addBox(0, 0, -7.1f, 0, 10, 10),
                PartPose.offsetAndRotation(0, -0.3f, 4.6f, -0.16f, 0, 0));
        PartDefinition tail01 =
                tail00.addOrReplaceChild(
                        "tail01",
                        CubeListBuilder.create().texOffs(13, 43).addBox(-0.5f, -0.5f, 0, 1, 1, 4),
                        PartPose.offset(0, 0, 1.9f));
        rightEar00.addOrReplaceChild(
                "rightEar01",
                CubeListBuilder.create()
                        .texOffs(49, 0)
                        .mirror()
                        .addBox(-0.5f, -1.9f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-0.4f, -2.6f, 0.1f, 0.14f, 0, 0));
        leftWing02.addOrReplaceChild(
                "leftWing03",
                CubeListBuilder.create().texOffs(30, 55).addBox(-0.5f, -0.5f, -7.1f, 1, 1, 7),
                PartPose.offsetAndRotation(0, 4.6f, 0.1f, 0.79f, 0, 0));
        PartDefinition leftLeg02 =
                leftLeg01.addOrReplaceChild(
                        "leftLeg02",
                        CubeListBuilder.create().texOffs(0, 36).addBox(-1, 0, -1, 2, 5, 2),
                        PartPose.offsetAndRotation(0, 3.5f, 0.4f, -0.35f, 0, 0));
        PartDefinition rightLeg01 =
                bipedRightLeg.addOrReplaceChild(
                        "rightLeg01",
                        CubeListBuilder.create()
                                .texOffs(0, 27)
                                .mirror()
                                .addBox(-1.5f, 0, -1.4f, 3, 5, 3),
                        PartPose.offsetAndRotation(0.1f, 5, -0.7f, 0.61f, 0, -0.1f));
        leftHorn00a.addOrReplaceChild(
                "leftHorn00c",
                CubeListBuilder.create().texOffs(35, 5).addBox(-0.8f, -2.5f, -0.2f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        rightLeg01.addOrReplaceChild(
                "rLegfur",
                CubeListBuilder.create().texOffs(51, 53).mirror().addBox(0, -0.7f, 0, 0, 6, 3),
                PartPose.offsetAndRotation(0, 3.8f, 0, -0.1f, 0, 0));
        rightHorn00a.addOrReplaceChild(
                "rightHorn00b",
                CubeListBuilder.create()
                        .texOffs(35, 5)
                        .mirror()
                        .addBox(-0.2f, -2.5f, -0.8f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        leftHorn00a.addOrReplaceChild(
                "leftHorn00d",
                CubeListBuilder.create().texOffs(35, 5).addBox(-0.2f, -2.5f, -0.2f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        rightHorn00a.addOrReplaceChild(
                "rightHorn00d",
                CubeListBuilder.create()
                        .texOffs(35, 5)
                        .mirror()
                        .addBox(-0.2f, -2.5f, -0.2f, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        leftHorn00a.addOrReplaceChild(
                "leftHorn01",
                CubeListBuilder.create().texOffs(35, 10).addBox(-0.5f, -3, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0, -1.7f, 0, -0.14f, 0, -0.1f));
        rightEar00.addOrReplaceChild(
                "rEar03",
                CubeListBuilder.create()
                        .texOffs(49, 0)
                        .mirror()
                        .addBox(-0.5f, -2.9f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.1f, -0.2f, 0.1f, 0, 0, -0.17f));
        PartDefinition rightWing01 =
                rightWing00.addOrReplaceChild(
                        "rightWing01",
                        CubeListBuilder.create()
                                .texOffs(25, 48)
                                .mirror()
                                .addBox(-0.5f, -1, 0, 1, 2, 5),
                        PartPose.offsetAndRotation(-0.1f, 0, 2.5f, 0.52f, 0, 0));
        PartDefinition tail02 =
                tail01.addOrReplaceChild(
                        "tail02",
                        CubeListBuilder.create().texOffs(13, 43).addBox(-0.5f, -0.5f, 0, 1, 1, 4),
                        PartPose.offsetAndRotation(0, 0, 3.9f, 0.23f, 0, 0));
        leftEar00.addOrReplaceChild(
                "lEar03",
                CubeListBuilder.create().texOffs(49, 0).addBox(-0.5f, -2.9f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.1f, -0.2f, 0.1f, 0, 0, 0.17f));
        leftLeg02.addOrReplaceChild(
                "leftHoof",
                CubeListBuilder.create().texOffs(0, 44).addBox(-1.5f, 0, -2, 3, 1, 3),
                PartPose.offset(0, 4.7f, 0));
        leftEar00.addOrReplaceChild(
                "leftEar01",
                CubeListBuilder.create().texOffs(49, 0).addBox(-0.5f, -1.9f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0.4f, -2.6f, 0.1f, 0.14f, 0, 0));
        PartDefinition rightWing02 =
                rightWing01.addOrReplaceChild(
                        "rightWing02",
                        CubeListBuilder.create()
                                .texOffs(25, 56)
                                .mirror()
                                .addBox(-0.5f, 0, -0.5f, 1, 5, 1),
                        PartPose.offsetAndRotation(-0.1f, -0.5f, 4.6f, 0.63f, 0, 0));
        PartDefinition rightLeg02 =
                rightLeg01.addOrReplaceChild(
                        "rightLeg02",
                        CubeListBuilder.create().texOffs(0, 36).mirror().addBox(-1, 0, -1, 2, 5, 2),
                        PartPose.offsetAndRotation(0, 3.5f, 0.4f, -0.35f, 0, 0));
        PartDefinition tail03 =
                tail02.addOrReplaceChild(
                        "tail03",
                        CubeListBuilder.create().texOffs(13, 43).addBox(-0.5f, -0.5f, 0, 1, 1, 4),
                        PartPose.offsetAndRotation(0, 0, 3.9f, 0.28f, 0, 0));
        PartDefinition tail04 =
                tail03.addOrReplaceChild(
                        "tail04",
                        CubeListBuilder.create().texOffs(13, 43).addBox(-0.5f, -0.5f, 0, 1, 1, 4),
                        PartPose.offsetAndRotation(0, 0, 3.9f, 0.28f, 0, 0));
        rightLeg02.addOrReplaceChild(
                "rightHoof",
                CubeListBuilder.create().texOffs(0, 44).mirror().addBox(-1.5f, 0, -2, 3, 1, 3),
                PartPose.offset(0, 4.7f, 0));
        rightWing01.addOrReplaceChild(
                "rightWingMembrane",
                CubeListBuilder.create().texOffs(42, 33).mirror().addBox(0, 0, -7.1f, 0, 10, 10),
                PartPose.offsetAndRotation(0, -0.3f, 4.6f, -0.16f, 0, 0));
        tail04.addOrReplaceChild(
                "rightTailfur",
                CubeListBuilder.create().texOffs(11, 51).addBox(-0.2f, -0.3f, 0, 0, 3, 5),
                PartPose.offsetAndRotation(0, 0, 0, 0, -0.12f, 0));
        tail03.addOrReplaceChild(
                "MiddleTailfur00",
                CubeListBuilder.create().texOffs(0, 48).addBox(0, -0.4f, 0, 0, 2, 4),
                PartPose.offsetAndRotation(0, 0.3f, 0.7f, -0.14f, 0, 0));
        rightWing02.addOrReplaceChild(
                "rightWing03",
                CubeListBuilder.create()
                        .texOffs(30, 55)
                        .mirror()
                        .addBox(-0.5f, -0.5f, -7.1f, 1, 1, 7),
                PartPose.offsetAndRotation(0, 4.6f, 0.1f, 0.79f, 0, 0));
        tail04.addOrReplaceChild(
                "MiddleTailfur01",
                CubeListBuilder.create().texOffs(0, 53).addBox(0, 0.1f, 0, 0, 3, 7),
                PartPose.offset(0, 0.3f, 0));
        tail04.addOrReplaceChild(
                "leftTailfur",
                CubeListBuilder.create().texOffs(0, 51).addBox(0.2f, -0.3f, 0, 0, 3, 5),
                PartPose.offsetAndRotation(0, 0, 0, 0, 0.12f, 0));
        return LayerDefinition.create(mesh, 64, 64);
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
        bipedBody.render(matrices, vertices, light, overlay, r, g, b, a);
    }

    @Override
    public void setupAnim(
            ImpEntity entity, float swing, float amount, float age, float yaw, float pitch) {
        pose(
                swing,
                amount,
                age,
                yaw,
                pitch,
                entity.attackTimer(),
                age - entity.tickCount,
                entity.getUUID().hashCode(),
                entity.getFallFlyingTicks() > 4);
    }

    public void pose(
            float swing,
            float amount,
            float age,
            float yaw,
            float pitch,
            int attackTicks,
            float partial,
            int identity,
            boolean gliding) {
        float bounded = Math.max(0, Math.min(1, amount));
        bipedHead.yRot = yaw * .017453292F;
        bipedHead.xRot = gliding ? -(float) Math.PI / 4 : pitch * .017453292F;
        bipedLeftLeg.xRot = Mth.sin(swing * .8665F + (float) Math.PI) * .3F * bounded - .26F;
        bipedRightLeg.xRot = Mth.cos(swing * .8665F) * .3F * bounded - .26F;
        bipedRightArm.xRot = Mth.sin(swing * .8665F + (float) Math.PI) * .3F * bounded;
        bipedLeftArm.xRot = Mth.cos(swing * .8665F) * .3F * bounded;
        tail00.yRot = Mth.sin(swing * .25F) * .65F * bounded;
        float idle = (float) Math.cos(age * .16F + identity * .003F) / 40;
        tail01.zRot = idle;
        leftWing00.zRot = idle;
        rightWing00.zRot = -idle;
        if (attackTicks > 0) {
            bipedRightArm.xRot = ImpRules.arm(attackTicks, partial);
            bipedLeftArm.xRot = bipedRightArm.xRot;
        }
    }
}
