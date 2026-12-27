package com.bewitchment.client;

import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;

/** Original Tabula geometry by cybercat5555. */
public final class LegacyWerewolfModel extends EntityModel<WerewolfEntity> {
    public final ModelPart tail01, head, bipedRightLeg, chest, rArm01, lArm01, bipedLeftLeg;

    public LegacyWerewolfModel() {
        ModelPart root = layer().bakeRoot();
        tail01 = root.getChild("chest").getChild("stomach").getChild("tail01");
        head = root.getChild("chest").getChild("neck").getChild("head");
        bipedRightLeg = root.getChild("chest").getChild("stomach").getChild("bipedRightLeg");
        chest = root.getChild("chest");
        rArm01 = root.getChild("chest").getChild("rArm01");
        lArm01 = root.getChild("chest").getChild("lArm01");
        bipedLeftLeg = root.getChild("chest").getChild("stomach").getChild("bipedLeftLeg");
    }

    private static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest =
                root.addOrReplaceChild(
                        "chest",
                        CubeListBuilder.create().texOffs(49, 15).addBox(-5.5F, -9, -4, 11, 11, 8),
                        PartPose.offsetAndRotation(0, -10, 2, 0.2792526803190927F, 0, 0));
        PartDefinition rArm01 =
                chest.addOrReplaceChild(
                        "rArm01",
                        CubeListBuilder.create()
                                .texOffs(32, 47)
                                .mirror()
                                .addBox(-2, -2, -2, 4, 12, 4),
                        PartPose.offsetAndRotation(
                                -5.6F, -6, 0, 0, 0.17453292519943295F, 0.2792526803190927F));
        PartDefinition stomach =
                chest.addOrReplaceChild(
                        "stomach",
                        CubeListBuilder.create().texOffs(16, 16).addBox(-5, 0, -3, 10, 12, 6),
                        PartPose.offsetAndRotation(0, 1.2F, 0.6F, -0.2617993877991494F, 0, 0));
        PartDefinition lArm01 =
                chest.addOrReplaceChild(
                        "lArm01",
                        CubeListBuilder.create().texOffs(32, 47).addBox(-2, -2, -2, 4, 12, 4),
                        PartPose.offsetAndRotation(
                                5.5F, -6, 0, 0, -0.17453292519943295F, -0.2792526803190927F));
        PartDefinition neck =
                chest.addOrReplaceChild(
                        "neck",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -2.5F, -5, 7, 5, 5),
                        PartPose.offsetAndRotation(0, -8.2F, 0, -0.8203047484373349F, 0, 0));
        chest.addOrReplaceChild(
                "fur03",
                CubeListBuilder.create().texOffs(90, 24).addBox(-4, -1, 0, 8, 7, 2),
                PartPose.offsetAndRotation(0, -7.3F, 2.5F, 0.767944870877505F, 0, 0));
        PartDefinition rArm02 =
                rArm01.addOrReplaceChild(
                        "rArm02",
                        CubeListBuilder.create()
                                .texOffs(49, 46)
                                .mirror()
                                .addBox(-1.5F, -1, -1.5F, 3, 13, 3),
                        PartPose.offsetAndRotation(
                                0, 9.5F, 0, -0.6108652381980153F, 0, -0.2792526803190927F));
        PartDefinition bipedLeftLeg =
                stomach.addOrReplaceChild(
                        "bipedLeftLeg",
                        CubeListBuilder.create()
                                .texOffs(11, 46)
                                .addBox(-2.3F, -1.1F, -1.9F, 5, 13, 5),
                        PartPose.offsetAndRotation(
                                2.7F,
                                10.2F,
                                -0.4F,
                                -0.6108652381980153F,
                                -0.22689280275926282F,
                                -0.08726646259971647F));
        rArm02.addOrReplaceChild(
                "rArmFur",
                CubeListBuilder.create()
                        .texOffs(62, 50)
                        .mirror()
                        .addBox(-0.5F, -2.5F, 0.5F, 1, 8, 4),
                PartPose.offsetAndRotation(
                        -0.4F,
                        -2,
                        0,
                        -0.4363323129985824F,
                        -0.08726646259971647F,
                        -0.08726646259971647F));
        PartDefinition lLeg02 =
                bipedLeftLeg.addOrReplaceChild(
                        "lLeg02",
                        CubeListBuilder.create().texOffs(0, 35).addBox(-2.01F, 0.4F, -2, 4, 7, 4),
                        PartPose.offsetAndRotation(0, 9.8F, 0.5F, 1.3089969389957472F, 0, 0));
        chest.addOrReplaceChild(
                "fur02",
                CubeListBuilder.create().texOffs(90, 11).addBox(-5, -1, 0, 10, 8, 2),
                PartPose.offsetAndRotation(0, -8.4F, 1.4F, 1.2217304763960306F, 0, 0));
        chest.addOrReplaceChild(
                "fur04",
                CubeListBuilder.create().texOffs(90, 35).addBox(-2.5F, -1, 0, 5, 4, 2),
                PartPose.offsetAndRotation(0, -4, 2.9F, 0.5235987755982988F, 0, 0));
        PartDefinition tail01 =
                stomach.addOrReplaceChild(
                        "tail01",
                        CubeListBuilder.create().texOffs(112, 18).addBox(-1.5F, 0, -1.5F, 3, 4, 3),
                        PartPose.offsetAndRotation(0, 10.1F, 1.8F, 0.2792526803190927F, 0, 0));
        PartDefinition rClawJoint =
                rArm02.addOrReplaceChild(
                        "rClawJoint",
                        CubeListBuilder.create().texOffs(0, 0).addBox(0, 0, 0, 1, 1, 1),
                        PartPose.offset(0, 10.6F, 0));
        PartDefinition head =
                neck.addOrReplaceChild(
                        "head",
                        CubeListBuilder.create().texOffs(44, 0).addBox(-4, -5, -3.4F, 8, 6, 7),
                        PartPose.offsetAndRotation(0, -0.5F, -3.6F, 2.1816615649929116F, 0, 0));
        PartDefinition bipedRightLeg =
                stomach.addOrReplaceChild(
                        "bipedRightLeg",
                        CubeListBuilder.create()
                                .texOffs(11, 46)
                                .mirror()
                                .addBox(-2.3F, -1.1F, -1.9F, 5, 13, 5),
                        PartPose.offsetAndRotation(
                                -2.7F,
                                10.2F,
                                -0.4F,
                                -0.6108652381980153F,
                                0.22689280275926282F,
                                0.08726646259971647F));
        stomach.addOrReplaceChild(
                "fur05",
                CubeListBuilder.create().texOffs(90, 43).addBox(-2, -1, 0, 4, 5, 2),
                PartPose.offsetAndRotation(0, 6.7F, 1.6F, 0.6981317007977318F, 0, 0));
        head.addOrReplaceChild(
                "rCheekFur",
                CubeListBuilder.create().texOffs(26, 4).mirror().addBox(0, -0.8F, -2.3F, 0, 6, 5),
                PartPose.offsetAndRotation(
                        -3.5F,
                        -2.5F,
                        -0.6F,
                        0.12217304763960307F,
                        0.08726646259971647F,
                        0.6981317007977318F));
        PartDefinition tail02 =
                tail01.addOrReplaceChild(
                        "tail02",
                        CubeListBuilder.create().texOffs(111, 26).addBox(-2, 0, -2, 4, 7, 4),
                        PartPose.offsetAndRotation(0, 3.7F, 0, -0.20943951023931953F, 0, 0));
        rClawJoint.addOrReplaceChild(
                "rClaw02",
                CubeListBuilder.create()
                        .texOffs(27, 0)
                        .mirror()
                        .addBox(-0.6F, -0.8F, -0.5F, 2, 5, 1),
                PartPose.offsetAndRotation(-1, 0.2F, -0.1F, 0, 0, -0.22689280275926282F));
        neck.addOrReplaceChild(
                "fur01",
                CubeListBuilder.create().texOffs(90, 0).addBox(-3.5F, -1, 0, 7, 7, 2),
                PartPose.offsetAndRotation(0, -1, -2.9F, 2.1816615649929116F, 0, 0));
        PartDefinition lLeg03 =
                lLeg02.addOrReplaceChild(
                        "lLeg03",
                        CubeListBuilder.create().texOffs(0, 22).addBox(-1.5F, 0, -1.5F, 3, 10, 3),
                        PartPose.offsetAndRotation(
                                0, 5.9F, 0.8F, -0.7853981633974483F, 0, 0.08726646259971647F));
        stomach.addOrReplaceChild(
                "fur06",
                CubeListBuilder.create().texOffs(90, 52).addBox(-2, -1, 0, 4, 5, 2),
                PartPose.offsetAndRotation(0, 8.6F, 1.5F, 0.6981317007977318F, 0, 0));
        PartDefinition lArm02 =
                lArm01.addOrReplaceChild(
                        "lArm02",
                        CubeListBuilder.create().texOffs(49, 46).addBox(-1.5F, -1, -1.5F, 3, 13, 3),
                        PartPose.offsetAndRotation(
                                0, 9.5F, 0, -0.6108652381980153F, 0, 0.2792526803190927F));
        PartDefinition jawUpper01 =
                head.addOrReplaceChild(
                        "jawUpper01",
                        CubeListBuilder.create().texOffs(20, 36).addBox(-0.8F, -4, -1, 2, 5, 2),
                        PartPose.offsetAndRotation(
                                1.2F, -5.1F, -1.5F, 0, 0, -0.13962634015954636F));
        PartDefinition rLeg02 =
                bipedRightLeg.addOrReplaceChild(
                        "rLeg02",
                        CubeListBuilder.create()
                                .texOffs(0, 35)
                                .mirror()
                                .addBox(-1.99F, 0, -2, 4, 7, 4),
                        PartPose.offsetAndRotation(0, 9.8F, 0.5F, 1.3089969389957472F, 0, 0));
        PartDefinition lEar01 =
                head.addOrReplaceChild(
                        "lEar01",
                        CubeListBuilder.create().texOffs(70, 0).addBox(0, 0, -1, 1, 3, 2),
                        PartPose.offsetAndRotation(
                                2.8F,
                                -2.1F,
                                2.8F,
                                0.6981317007977318F,
                                0.12217304763960307F,
                                -0.6981317007977318F));
        rClawJoint.addOrReplaceChild(
                "rClaw01",
                CubeListBuilder.create()
                        .texOffs(27, 0)
                        .mirror()
                        .addBox(-0.6F, -0.8F, -1.6F, 2, 5, 1),
                PartPose.offsetAndRotation(
                        -1, 0.2F, 0, -0.10471975511965977F, 0, -0.22689280275926282F));
        PartDefinition rEar01 =
                head.addOrReplaceChild(
                        "rEar01",
                        CubeListBuilder.create().texOffs(70, 0).mirror().addBox(-1, 0, -1, 1, 3, 2),
                        PartPose.offsetAndRotation(
                                -2.8F,
                                -2.1F,
                                2.8F,
                                0.6981317007977318F,
                                -0.12217304763960307F,
                                0.6981317007977318F));
        PartDefinition jawLower =
                head.addOrReplaceChild(
                        "jawLower",
                        CubeListBuilder.create().texOffs(39, 37).addBox(-2, -4.9F, -0.5F, 4, 5, 1),
                        PartPose.offset(0, -4.1F, -3));
        PartDefinition lClawJoint =
                lArm02.addOrReplaceChild(
                        "lClawJoint",
                        CubeListBuilder.create().texOffs(0, 0).addBox(-0.4F, -0.5F, -0.5F, 1, 1, 1),
                        PartPose.offset(0, 10.6F, 0));
        lClawJoint.addOrReplaceChild(
                "lClaw01",
                CubeListBuilder.create().texOffs(27, 0).addBox(-1.4F, -0.8F, -1.6F, 2, 5, 1),
                PartPose.offsetAndRotation(
                        1, 0.2F, 0, -0.10471975511965977F, 0, 0.22689280275926282F));
        lEar01.addOrReplaceChild(
                "lEar02",
                CubeListBuilder.create().texOffs(78, 0).addBox(-0.8F, 0, -0.5F, 1, 5, 1),
                PartPose.offsetAndRotation(
                        -0.3F, 0, -0.5F, 0.22689280275926282F, 0, -0.2617993877991494F));
        PartDefinition rLeg03 =
                rLeg02.addOrReplaceChild(
                        "rLeg03",
                        CubeListBuilder.create()
                                .texOffs(0, 22)
                                .mirror()
                                .addBox(-1.5F, 0, -1.5F, 3, 10, 3),
                        PartPose.offsetAndRotation(
                                0, 5.9F, 0.8F, -0.7853981633974483F, 0, -0.08726646259971647F));
        jawUpper01.addOrReplaceChild(
                "upperTeeth01",
                CubeListBuilder.create().texOffs(56, 37).addBox(-0.5F, -1, -0.8F, 1, 4, 2),
                PartPose.offset(0.4F, -2.8F, -1));
        PartDefinition rFoot =
                rLeg03.addOrReplaceChild(
                        "rFoot",
                        CubeListBuilder.create()
                                .texOffs(0, 14)
                                .mirror()
                                .addBox(-2, 0, -2.8F, 4, 2, 5),
                        PartPose.offsetAndRotation(
                                0, 8.7F, -1.2F, 0.08726646259971647F, 0, -0.03490658503988659F));
        head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create().texOffs(29, 35).addBox(-1.5F, -5.05F, -1, 3, 5, 2),
                PartPose.offsetAndRotation(0, -4.2F, -0.1F, 0.18203784098300857F, 0, 0));
        rClawJoint.addOrReplaceChild(
                "rClaw03",
                CubeListBuilder.create()
                        .texOffs(27, 0)
                        .mirror()
                        .addBox(-0.6F, -0.8F, -0.5F, 2, 5, 1),
                PartPose.offsetAndRotation(
                        -1, 0.2F, 0.8F, 0.10471975511965977F, 0, -0.22689280275926282F));
        lClawJoint.addOrReplaceChild(
                "lClaw03",
                CubeListBuilder.create().texOffs(27, 0).addBox(-1.4F, -0.8F, -0.5F, 2, 5, 1),
                PartPose.offsetAndRotation(
                        1, 0.2F, 0.8F, 0.10471975511965977F, 0, 0.22689280275926282F));
        PartDefinition tail03 =
                tail02.addOrReplaceChild(
                        "tail03",
                        CubeListBuilder.create()
                                .texOffs(112, 40)
                                .addBox(-1.5F, 0.2F, -1.5F, 3, 4, 3),
                        PartPose.offsetAndRotation(0, 6.5F, 0.1F, 0.13962634015954636F, 0, 0));
        PartDefinition lFoot =
                lLeg03.addOrReplaceChild(
                        "lFoot",
                        CubeListBuilder.create().texOffs(0, 15).addBox(-2, 0, -2.8F, 4, 2, 5),
                        PartPose.offsetAndRotation(
                                0, 8.7F, -1.2F, 0.08726646259971647F, 0, 0.03490658503988659F));
        head.addOrReplaceChild(
                "lCheekFur",
                CubeListBuilder.create().texOffs(26, 4).mirror().addBox(0, -0.8F, -2.3F, 0, 6, 5),
                PartPose.offsetAndRotation(
                        3.5F,
                        -2.5F,
                        -0.6F,
                        0.12217304763960307F,
                        -0.08726646259971647F,
                        -0.5235987755982988F));
        PartDefinition lowerTeeth01 =
                jawLower.addOrReplaceChild(
                        "lowerTeeth01",
                        CubeListBuilder.create().texOffs(63, 41).addBox(0.6F, -0.7F, 0.4F, 1, 3, 1),
                        PartPose.offset(0, -3.7F, 0.1F));
        rEar01.addOrReplaceChild(
                "rEar02",
                CubeListBuilder.create().texOffs(78, 0).mirror().addBox(-0.2F, 0, -0.5F, 1, 5, 1),
                PartPose.offsetAndRotation(
                        0.3F, 0, -0.5F, 0.22689280275926282F, 0, 0.2617993877991494F));
        lClawJoint.addOrReplaceChild(
                "lClaw02",
                CubeListBuilder.create().texOffs(27, 0).addBox(-1.4F, -0.8F, -0.5F, 2, 5, 1),
                PartPose.offsetAndRotation(1, 0.2F, -0.1F, 0, 0, 0.22689280275926282F));
        jawUpper01.addOrReplaceChild(
                "upperTeeth03",
                CubeListBuilder.create().texOffs(63, 38).addBox(-2.27F, -0.7F, -0.4F, 3, 0, 1),
                PartPose.offsetAndRotation(0, -3.2F, -1, 0, 0, 0.136659280431156F));
        lArm02.addOrReplaceChild(
                "lArmFur",
                CubeListBuilder.create().texOffs(62, 50).addBox(-0.5F, -2.5F, 0.5F, 1, 8, 4),
                PartPose.offsetAndRotation(
                        0.4F,
                        -2,
                        0,
                        -0.4363323129985824F,
                        0.08726646259971647F,
                        0.08726646259971647F));
        rFoot.addOrReplaceChild(
                "rFootClaw02",
                CubeListBuilder.create()
                        .texOffs(1, 48)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(0, 0.5F, -2.6F, 0.22689280275926282F, 0, 0));
        PartDefinition jawUpper02 =
                jawUpper01.addOrReplaceChild(
                        "jawUpper02",
                        CubeListBuilder.create()
                                .texOffs(20, 36)
                                .mirror()
                                .addBox(-3.6F, -4, -1, 2, 5, 2),
                        PartPose.offsetAndRotation(0, 0.35F, 0, 0, 0, 0.2792526803190927F));
        tail03.addOrReplaceChild(
                "tail04",
                CubeListBuilder.create().texOffs(116, 7).addBox(-1, 0, -1, 2, 7, 2),
                PartPose.offsetAndRotation(0, 0, 0.4F, 0.06981317007977318F, 0, 0));
        lFoot.addOrReplaceChild(
                "lFootClaw02",
                CubeListBuilder.create().texOffs(1, 48).addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(0, 0.5F, -2.6F, 0.22689280275926282F, 0, 0));
        rFoot.addOrReplaceChild(
                "rFootClaw03",
                CubeListBuilder.create()
                        .texOffs(1, 48)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(
                        -1.3F, 0.5F, -2.6F, 0.22689280275926282F, 0.10471975511965977F, 0));
        rFoot.addOrReplaceChild(
                "rFootClaw01",
                CubeListBuilder.create()
                        .texOffs(1, 48)
                        .mirror()
                        .addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(
                        1.3F, 0.5F, -2.6F, 0.22689280275926282F, -0.10471975511965977F, 0));
        lFoot.addOrReplaceChild(
                "lFootClaw03",
                CubeListBuilder.create().texOffs(1, 48).addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(
                        1.3F, 0.5F, -2.6F, 0.22689280275926282F, -0.10471975511965977F, 0));
        lFoot.addOrReplaceChild(
                "lFootClaw01",
                CubeListBuilder.create().texOffs(1, 48).addBox(-0.5F, -0.5F, -1.7F, 1, 2, 3),
                PartPose.offsetAndRotation(
                        -1.3F, 0.5F, -2.6F, 0.22689280275926282F, 0.10471975511965977F, 0));
        lowerTeeth01.addOrReplaceChild(
                "lowerTeeth02",
                CubeListBuilder.create()
                        .texOffs(63, 41)
                        .mirror()
                        .addBox(-1.6F, -0.7F, 0.3F, 1, 3, 1),
                PartPose.offset(0, 0, 0));
        jawUpper02.addOrReplaceChild(
                "upperTeeth02",
                CubeListBuilder.create().texOffs(50, 37).addBox(-0.5F, -1, -0.8F, 1, 4, 2),
                PartPose.offset(-2.8F, -2.8F, -1));
        return LayerDefinition.create(mesh, 128, 64);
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
        chest.render(m, v, light, overlay, r, g, b, a);
    }

    @Override
    public void setupAnim(
            WerewolfEntity entity, float swing, float amount, float age, float yaw, float pitch) {
        pose(
                swing,
                amount,
                age,
                yaw,
                pitch,
                attackTime,
                entity.swingingArm == InteractionHand.MAIN_HAND);
    }

    public void pose(
            float swing,
            float amount,
            float age,
            float yaw,
            float pitch,
            float attack,
            boolean mainHand) {
        amount = Mth.clamp(amount, 0, 1);
        attack = Mth.clamp(attack, 0, 1);
        tail01.yRot = Mth.cos(swing / 3) * 1.4F * amount / 4 + Mth.sin(age / 4) / 6;
        tail01.xRot = 1;
        head.yRot = yaw * ((float) Math.PI / 180);
        head.xRot = pitch * ((float) Math.PI / 180) + 2;
        lArm01.xRot = Mth.cos(swing * 2 / 3) * amount * .5F + Mth.sin(age / 12) / 8;
        rArm01.xRot =
                Mth.cos(swing * 2 / 3 + (float) Math.PI) * amount * .5F - Mth.sin(age / 12) / 8;
        bipedLeftLeg.xRot = Mth.cos(swing * 2 / 3 + (float) Math.PI) * 2 / 3 * amount - .5F;
        bipedLeftLeg.yRot = -.1F;
        bipedRightLeg.xRot = Mth.cos(swing * 2 / 3) * 2 / 3 * amount - .5F;
        bipedRightLeg.yRot = .1F;
        chest.yRot = Mth.sin(Mth.sqrt(attack) * (float) Math.PI * 2) * .2F;
        lArm01.yRot = 0;
        lArm01.zRot = -.25F;
        rArm01.yRot = 0;
        rArm01.zRot = .25F;
        ModelPart arm = mainHand ? rArm01 : lArm01;
        int sign = mainHand ? 1 : -1;
        if (sign < 0) chest.yRot *= -1;
        arm.xRot -= (float) Math.sin(attack * Math.PI) * (sign < 0 ? 1.5F : 1.75F);
        arm.yRot = (float) Math.sin(attack * Math.PI) / 3 * -sign;
        arm.zRot = (float) Math.sin(attack * Math.PI * sign) + 2F / 7 * sign;
    }
}
