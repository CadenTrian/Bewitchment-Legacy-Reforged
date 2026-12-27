package com.bewitchment.client;
import com.bewitchment.entity.DrudenEntity;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.util.Mth;
// Original Tabula geometry and animation by cybercat5555.
public final class LegacyDrudenModel extends HumanoidModel<DrudenEntity> {
public final ModelPart bipedBody;
public final ModelPart leftAntler02;
public final ModelPart rightAntler01b;
public final ModelPart rightAntler05b;
public final ModelPart leftAntler00;
public final ModelPart rightClaw00;
public final ModelPart boobs;
public final ModelPart leftAntler04a;
public final ModelPart rightAntler01a;
public final ModelPart leftAntler06a;
public final ModelPart bipedHead;
public final ModelPart rightAntler02;
public final ModelPart leftAntler01b;
public final ModelPart rightClaw01;
public final ModelPart rightSkirt;
public final ModelPart rightArmLeaves00;
public final ModelPart leftLeg02;
public final ModelPart leftAntler01d;
public final ModelPart leftAntler05b;
public final ModelPart rightAntler01c;
public final ModelPart rightAntler03a;
public final ModelPart hood;
public final ModelPart rightAntler06a;
public final ModelPart leftAntler03c;
public final ModelPart leftAntler04b;
public final ModelPart leftSkirt;
public final ModelPart leftAntler07b;
public final ModelPart bipedRightLeg;
public final ModelPart rightAntler04b;
public final ModelPart leftLeg01;
public final ModelPart rightLeg01;
public final ModelPart lowerBody;
public final ModelPart leftAntler07a;
public final ModelPart rightAntler05a;
public final ModelPart leftAntler01c;
public final ModelPart bipedLeftArm;
public final ModelPart rightAntler00;
public final ModelPart rightHoof;
public final ModelPart leftHoof;
public final ModelPart rightClaw02;
public final ModelPart rightAntler03c;
public final ModelPart leftClaw01;
public final ModelPart leftAntler03b;
public final ModelPart rightAntler06b;
public final ModelPart rightAntler07a;
public final ModelPart leftClaw00;
public final ModelPart bipedLeftLeg;
public final ModelPart rightAntler03b;
public final ModelPart rightLeg02;
public final ModelPart rightAntler01d;
public final ModelPart hair01;
public final ModelPart hair00;
public final ModelPart leftArmLeaves00;
public final ModelPart leftClaw02;
public final ModelPart backSkirt01;
public final ModelPart bipedRightArm;
public final ModelPart rightArmLeaves01;
public final ModelPart rightAntler07b;
public final ModelPart leftArmLeaves01;
public final ModelPart leftAntler03a;
public final ModelPart leftAntler05a;
public final ModelPart leftAntler01a;
public final ModelPart rightAntler04a;
public final ModelPart backSkirt00;
public final ModelPart leftAntler06b;
public LegacyDrudenModel(){this(layer().bakeRoot());}
private LegacyDrudenModel(ModelPart root){super(humanoidRoot(root));
this.bipedBody = root.getChild("bipedBody");
this.leftAntler02 = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02");
this.rightAntler01b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler01b");
this.rightAntler05b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler05a").getChild("rightAntler05b");
this.leftAntler00 = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00");
this.rightClaw00 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rightClaw00");
this.boobs = root.getChild("bipedBody").getChild("boobs");
this.leftAntler04a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler04a");
this.rightAntler01a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a");
this.leftAntler06a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler06a");
this.bipedHead = root.getChild("bipedBody").getChild("bipedHead");
this.rightAntler02 = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02");
this.leftAntler01b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler01b");
this.rightClaw01 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rightClaw01");
this.rightSkirt = root.getChild("bipedBody").getChild("lowerBody").getChild("rightSkirt");
this.rightArmLeaves00 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rightArmLeaves00");
this.leftLeg02 = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedLeftLeg").getChild("leftLeg01").getChild("leftLeg02");
this.leftAntler01d = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler01d");
this.leftAntler05b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler05a").getChild("leftAntler05b");
this.rightAntler01c = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler01c");
this.rightAntler03a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler03a");
this.hood = root.getChild("bipedBody").getChild("bipedHead").getChild("hood");
this.rightAntler06a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler06a");
this.leftAntler03c = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler03a").getChild("leftAntler03b").getChild("leftAntler03c");
this.leftAntler04b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler04a").getChild("leftAntler04b");
this.leftSkirt = root.getChild("bipedBody").getChild("lowerBody").getChild("leftSkirt");
this.leftAntler07b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler07a").getChild("leftAntler07b");
this.bipedRightLeg = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedRightLeg");
this.rightAntler04b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler04a").getChild("rightAntler04b");
this.leftLeg01 = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedLeftLeg").getChild("leftLeg01");
this.rightLeg01 = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedRightLeg").getChild("rightLeg01");
this.lowerBody = root.getChild("bipedBody").getChild("lowerBody");
this.leftAntler07a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler07a");
this.rightAntler05a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler05a");
this.leftAntler01c = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler01c");
this.bipedLeftArm = root.getChild("bipedBody").getChild("bipedLeftArm");
this.rightAntler00 = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00");
this.rightHoof = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedRightLeg").getChild("rightLeg01").getChild("rightLeg02").getChild("rightHoof");
this.leftHoof = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedLeftLeg").getChild("leftLeg01").getChild("leftLeg02").getChild("leftHoof");
this.rightClaw02 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rightClaw02");
this.rightAntler03c = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler03a").getChild("rightAntler03b").getChild("rightAntler03c");
this.leftClaw01 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("leftClaw01");
this.leftAntler03b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler03a").getChild("leftAntler03b");
this.rightAntler06b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler06a").getChild("rightAntler06b");
this.rightAntler07a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler07a");
this.leftClaw00 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("leftClaw00");
this.bipedLeftLeg = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedLeftLeg");
this.rightAntler03b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler03a").getChild("rightAntler03b");
this.rightLeg02 = root.getChild("bipedBody").getChild("lowerBody").getChild("bipedRightLeg").getChild("rightLeg01").getChild("rightLeg02");
this.rightAntler01d = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler01d");
this.hair01 = root.getChild("bipedBody").getChild("bipedHead").getChild("hair01");
this.hair00 = root.getChild("bipedBody").getChild("bipedHead").getChild("hair00");
this.leftArmLeaves00 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("leftArmLeaves00");
this.leftClaw02 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("leftClaw02");
this.backSkirt01 = root.getChild("bipedBody").getChild("lowerBody").getChild("backSkirt00").getChild("backSkirt01");
this.bipedRightArm = root.getChild("bipedBody").getChild("bipedRightArm");
this.rightArmLeaves01 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rightArmLeaves00").getChild("rightArmLeaves01");
this.rightAntler07b = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler07a").getChild("rightAntler07b");
this.leftArmLeaves01 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("leftArmLeaves00").getChild("leftArmLeaves01");
this.leftAntler03a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler03a");
this.leftAntler05a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler02").getChild("leftAntler05a");
this.leftAntler01a = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a");
this.rightAntler04a = root.getChild("bipedBody").getChild("bipedHead").getChild("rightAntler00").getChild("rightAntler01a").getChild("rightAntler02").getChild("rightAntler04a");
this.backSkirt00 = root.getChild("bipedBody").getChild("lowerBody").getChild("backSkirt00");
this.leftAntler06b = root.getChild("bipedBody").getChild("bipedHead").getChild("leftAntler00").getChild("leftAntler01a").getChild("leftAntler06a").getChild("leftAntler06b");
}
private static ModelPart humanoidRoot(ModelPart root){return new ModelPart(java.util.List.of(),java.util.Map.of(
"hat", new ModelPart(java.util.List.of(), java.util.Map.of()),"head", root.getChild("bipedBody").getChild("bipedHead"),"body", root.getChild("bipedBody"),"left_arm", root.getChild("bipedBody").getChild("bipedLeftArm"),"right_arm", root.getChild("bipedBody").getChild("bipedRightArm"),"left_leg", root.getChild("bipedBody").getChild("lowerBody").getChild("bipedLeftLeg"),"right_leg", root.getChild("bipedBody").getChild("lowerBody").getChild("bipedRightLeg")));}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition bipedBody = root.addOrReplaceChild("bipedBody",CubeListBuilder.create().texOffs(19, 17).addBox(-4.0F, 0.0F, -2.0F, 8, 6, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -8.8F, 0.0F,0, 0, 0));
PartDefinition boobs = bipedBody.addOrReplaceChild("boobs",CubeListBuilder.create().texOffs(0, 57).addBox(-3.5F, 0.0F, -2.0F, 7, 4, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 1.3F, -0.3F,-0.4886921905584123F, 0.0F, 0.0F));
PartDefinition bipedHead = bipedBody.addOrReplaceChild("bipedHead",CubeListBuilder.create().texOffs(0, 1).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition hood = bipedHead.addOrReplaceChild("hood",CubeListBuilder.create().texOffs(69, 0).addBox(-4.5F, -8.5F, -4.5F, 9, 11, 9,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition lowerBody = bipedBody.addOrReplaceChild("lowerBody",CubeListBuilder.create().texOffs(19, 27).addBox(-3.5F, 0.0F, -2.0F, 7, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F,0, 0, 0));
PartDefinition bipedLeftArm = bipedBody.addOrReplaceChild("bipedLeftArm",CubeListBuilder.create().texOffs(44, 14).addBox(-1.0F, -2.0F, -2.0F, 3, 14, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(5.0F, 2.0F, -0.0F,0.0F, 0.0F, -0.10000736613927509F));
PartDefinition rightAntler00 = bipedHead.addOrReplaceChild("rightAntler00",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-1.9F, -7.1F, 0.0F,-0.20943951023931953F, 0.0F, -0.3490658503988659F));
PartDefinition leftClaw01 = bipedLeftArm.addOrReplaceChild("leftClaw01",CubeListBuilder.create().texOffs(0, 0).addBox(-0.2F, -1.2F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.6F, 11.2F, 0.0F,0.0F, 0.0F, 0.22689280275926282F));
PartDefinition rightAntler07a = rightAntler00.addOrReplaceChild("rightAntler07a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -0.5F, -3.8F, 1, 1, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.0F, -0.4F,-0.9075712110370513F, -0.5235987755982988F, 0.0F));
PartDefinition leftClaw00 = bipedLeftArm.addOrReplaceChild("leftClaw00",CubeListBuilder.create().texOffs(0, 0).addBox(-0.2F, -1.5F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.6F, 11.2F, -1.5F,-0.10471975511965977F, 0.0F, 0.22689280275926282F));
PartDefinition bipedLeftLeg = lowerBody.addOrReplaceChild("bipedLeftLeg",CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -1.0F, -2.5F, 4, 8, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.1F, 8.0F, 0.1F,-0.2617993877991494F, 0.0F, -0.10471975511965977F));
PartDefinition hair01 = bipedHead.addOrReplaceChild("hair01",CubeListBuilder.create().texOffs(25, 0).mirror().addBox(-4.0F, 0.0F, -0.1F, 8, 8, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -6.9F, 3.2F,0.8726646259971648F, 0.0F, 0.0F));
PartDefinition hair00 = bipedHead.addOrReplaceChild("hair00",CubeListBuilder.create().texOffs(44, 0).addBox(-4.0F, 0.0F, -1.0F, 8, 11, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -5.1F, 3.2F,0.6981317007977318F, 0.0F, 0.0F));
PartDefinition leftArmLeaves00 = bipedLeftArm.addOrReplaceChild("leftArmLeaves00",CubeListBuilder.create().texOffs(33, 39).addBox(-2.0F, 0.0F, -2.5F, 4, 6, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.5F, 5.3F, 0.0F,0, 0, 0));
PartDefinition leftClaw02 = bipedLeftArm.addOrReplaceChild("leftClaw02",CubeListBuilder.create().texOffs(0, 0).addBox(-0.2F, -1.5F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.6F, 11.2F, 1.5F,0.10471975511965977F, 0.0F, 0.22689280275926282F));
PartDefinition bipedRightArm = bipedBody.addOrReplaceChild("bipedRightArm",CubeListBuilder.create().texOffs(44, 14).mirror().addBox(-2.0F, -2.0F, -2.0F, 3, 14, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F,0.0F, 0.0F, 0.10000736613927509F));
PartDefinition rightAntler07b = rightAntler07a.addOrReplaceChild("rightAntler07b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -0.5F, -3.0F, 1, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.1F, 0.0F, -3.4F,0.0F, -0.5759586531581287F, 0.0F));
PartDefinition leftArmLeaves01 = leftArmLeaves00.addOrReplaceChild("leftArmLeaves01",CubeListBuilder.create().texOffs(13, 39).addBox(-2.0F, -6.0F, -2.5F, 4, 6, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition backSkirt00 = lowerBody.addOrReplaceChild("backSkirt00",CubeListBuilder.create().texOffs(62, 22).addBox(-4.5F, 0.0F, 0.0F, 9, 4, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 6.1F, 0.0F,0.41887902047863906F, 0.0F, 0.0F));
PartDefinition leftAntler00 = bipedHead.addOrReplaceChild("leftAntler00",CubeListBuilder.create().texOffs(49, 34).addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(1.9F, -7.1F, 0.0F,-0.20943951023931953F, 0.0F, 0.3490658503988659F));
PartDefinition rightClaw00 = bipedRightArm.addOrReplaceChild("rightClaw00",CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.8F, -1.5F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.6F, 11.2F, -1.5F,-0.10471975511965977F, 0.0F, -0.22689280275926282F));
PartDefinition rightAntler01a = rightAntler00.addOrReplaceChild("rightAntler01a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.2F, -3.5F, -0.8F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F,-0.20943951023931953F, 0.0F, -0.6108652381980153F));
PartDefinition rightAntler02 = rightAntler01a.addOrReplaceChild("rightAntler02",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -4.0F, -0.5F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -3.1F, 0.0F,0.0F, 0.0F, 0.3141592653589793F));
PartDefinition rightClaw01 = bipedRightArm.addOrReplaceChild("rightClaw01",CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.8F, -1.2F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.6F, 11.2F, 0.0F,0.0F, 0.0F, -0.22689280275926282F));
PartDefinition rightSkirt = lowerBody.addOrReplaceChild("rightSkirt",CubeListBuilder.create().texOffs(88, 22).mirror().addBox(-1.9F, 0.0F, -2.5F, 2, 14, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.2F, 5.8F, 0.0F,-0.06981317007977318F, 0.0F, 0.08726646259971647F));
PartDefinition rightArmLeaves00 = bipedRightArm.addOrReplaceChild("rightArmLeaves00",CubeListBuilder.create().texOffs(33, 39).mirror().addBox(-2.0F, 0.0F, -2.5F, 4, 6, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.5F, 5.3F, 0.0F,0, 0, 0));
PartDefinition rightAntler01c = rightAntler01a.addOrReplaceChild("rightAntler01c",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.2F, -3.5F, -0.2F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rightAntler03a = rightAntler02.addOrReplaceChild("rightAntler03a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -3.7F, 0.0F,0.0F, 0.0F, 0.3490658503988659F));
PartDefinition rightAntler06a = rightAntler01a.addOrReplaceChild("rightAntler06a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -0.5F, -3.8F, 1, 1, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.5F, -0.4F,-0.6283185307179586F, -0.6981317007977318F, 0.0F));
PartDefinition leftSkirt = lowerBody.addOrReplaceChild("leftSkirt",CubeListBuilder.create().texOffs(88, 22).addBox(0.0F, 0.0F, -2.5F, 2, 14, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.2F, 5.8F, 0.0F,-0.06981317007977318F, 0.0F, -0.08726646259971647F));
PartDefinition bipedRightLeg = lowerBody.addOrReplaceChild("bipedRightLeg",CubeListBuilder.create().texOffs(0, 17).mirror().addBox(-2.0F, -1.0F, -2.5F, 4, 8, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.1F, 8.0F, 0.1F,-0.2617993877991494F, 0.0F, 0.10471975511965977F));
PartDefinition leftLeg01 = bipedLeftLeg.addOrReplaceChild("leftLeg01",CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, 0.0F, -2.0F, 3, 6, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.7F, -0.4F,0.6981317007977318F, 0.0F, 0.10471975511965977F));
PartDefinition rightLeg01 = bipedRightLeg.addOrReplaceChild("rightLeg01",CubeListBuilder.create().texOffs(0, 30).mirror().addBox(-1.5F, 0.0F, -2.0F, 3, 6, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.7F, -0.4F,0.6981317007977318F, 0.0F, -0.10471975511965977F));
PartDefinition leftAntler07a = leftAntler00.addOrReplaceChild("leftAntler07a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -0.5F, -3.8F, 1, 1, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.0F, -0.4F,-0.9075712110370513F, 0.5235987755982988F, 0.0F));
PartDefinition rightAntler05a = rightAntler02.addOrReplaceChild("rightAntler05a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(1.2F, -6.7F, 0.0F,-0.5235987755982988F, 0.0F, 1.3089969389957472F));
PartDefinition rightClaw02 = bipedRightArm.addOrReplaceChild("rightClaw02",CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.8F, -1.5F, -0.5F, 2, 5, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.6F, 11.2F, 1.5F,0.10471975511965977F, 0.0F, -0.22689280275926282F));
PartDefinition rightAntler06b = rightAntler06a.addOrReplaceChild("rightAntler06b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -0.5F, -3.0F, 1, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.1F, 0.0F, -3.4F,0.0F, -0.5759586531581287F, 0.0F));
PartDefinition rightAntler03b = rightAntler03a.addOrReplaceChild("rightAntler03b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -3.9F, -0.5F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.8F, 0.0F,-0.10471975511965977F, 0.0F, 0.2792526803190927F));
PartDefinition rightLeg02 = rightLeg01.addOrReplaceChild("rightLeg02",CubeListBuilder.create().texOffs(0, 41).mirror().addBox(-1.0F, 0.0F, -1.5F, 2, 7, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.2F, 0.2F,-0.41887902047863906F, 0.0F, 0.0F));
PartDefinition rightAntler01d = rightAntler01a.addOrReplaceChild("rightAntler01d",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.8F, -3.5F, -0.2F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition backSkirt01 = backSkirt00.addOrReplaceChild("backSkirt01",CubeListBuilder.create().texOffs(62, 22).addBox(-4.5F, 0.0F, 0.0F, 9, 11, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 3.1F, 0.2F,-0.41887902047863906F, 0.0F, 0.0F));
PartDefinition rightArmLeaves01 = rightArmLeaves00.addOrReplaceChild("rightArmLeaves01",CubeListBuilder.create().texOffs(13, 39).mirror().addBox(-2.0F, -6.0F, -2.5F, 4, 6, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftAntler01a = leftAntler00.addOrReplaceChild("leftAntler01a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.2F, -3.5F, -0.8F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -1.6F, 0.0F,-0.20943951023931953F, 0.0F, 0.6108652381980153F));
PartDefinition rightAntler04a = rightAntler02.addOrReplaceChild("rightAntler04a",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.9F, -5.9F, 0.0F,0.45378560551852565F, 0.0F, 0.8028514559173915F));
PartDefinition leftAntler02 = leftAntler01a.addOrReplaceChild("leftAntler02",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -4.0F, -0.5F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -3.1F, 0.0F,0.0F, 0.0F, -0.3141592653589793F));
PartDefinition rightAntler01b = rightAntler01a.addOrReplaceChild("rightAntler01b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.8F, -3.5F, -0.8F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rightAntler05b = rightAntler05a.addOrReplaceChild("rightAntler05b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.7F, 0.0F,0.3141592653589793F, 0.0F, -0.3141592653589793F));
PartDefinition leftAntler04a = leftAntler02.addOrReplaceChild("leftAntler04a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.9F, -5.9F, 0.0F,0.45378560551852565F, 0.0F, -0.8028514559173915F));
PartDefinition leftAntler06a = leftAntler01a.addOrReplaceChild("leftAntler06a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -0.5F, -3.8F, 1, 1, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.5F, -0.4F,-0.6283185307179586F, 0.6981317007977318F, 0.0F));
PartDefinition leftAntler01b = leftAntler01a.addOrReplaceChild("leftAntler01b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.8F, -3.5F, -0.8F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftLeg02 = leftLeg01.addOrReplaceChild("leftLeg02",CubeListBuilder.create().texOffs(0, 41).addBox(-1.0F, 0.0F, -1.5F, 2, 7, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.2F, 0.2F,-0.41887902047863906F, 0.0F, 0.0F));
PartDefinition leftAntler01d = leftAntler01a.addOrReplaceChild("leftAntler01d",CubeListBuilder.create().texOffs(49, 34).addBox(-0.8F, -3.5F, -0.2F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftAntler04b = leftAntler04a.addOrReplaceChild("leftAntler04b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.7F, 0.0F,-0.3141592653589793F, 0.0F, 0.0F));
PartDefinition leftAntler07b = leftAntler07a.addOrReplaceChild("leftAntler07b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -0.5F, -3.0F, 1, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.1F, 0.0F, -3.4F,0.0F, 0.5759586531581287F, 0.0F));
PartDefinition rightAntler04b = rightAntler04a.addOrReplaceChild("rightAntler04b",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.7F, 0.0F,-0.3141592653589793F, 0.0F, 0.0F));
PartDefinition leftAntler01c = leftAntler01a.addOrReplaceChild("leftAntler01c",CubeListBuilder.create().texOffs(49, 34).addBox(-0.2F, -3.5F, -0.2F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rightHoof = rightLeg02.addOrReplaceChild("rightHoof",CubeListBuilder.create().texOffs(0, 51).mirror().addBox(-1.5F, 0.0F, -2.9F, 3, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 6.8F, 0.0F,0, 0, 0));
PartDefinition leftHoof = leftLeg02.addOrReplaceChild("leftHoof",CubeListBuilder.create().texOffs(0, 51).addBox(-1.5F, 0.0F, -2.9F, 3, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 6.8F, 0.0F,0, 0, 0));
PartDefinition rightAntler03c = rightAntler03b.addOrReplaceChild("rightAntler03c",CubeListBuilder.create().texOffs(49, 34).mirror().addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -3.7F, 0.0F,0.0F, 0.0F, 0.4363323129985824F));
PartDefinition leftAntler03a = leftAntler02.addOrReplaceChild("leftAntler03a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -3.7F, 0.0F,0.0F, 0.0F, -0.3490658503988659F));
PartDefinition leftAntler05a = leftAntler02.addOrReplaceChild("leftAntler05a",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-1.2F, -6.7F, 0.0F,-0.5235987755982988F, 0.0F, -1.3089969389957472F));
PartDefinition leftAntler06b = leftAntler06a.addOrReplaceChild("leftAntler06b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -0.5F, -3.0F, 1, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.1F, 0.0F, -3.4F,0.0F, 0.5759586531581287F, 0.0F));
PartDefinition leftAntler05b = leftAntler05a.addOrReplaceChild("leftAntler05b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.7F, 0.0F,0.3141592653589793F, 0.0F, 0.3141592653589793F));
PartDefinition leftAntler03b = leftAntler03a.addOrReplaceChild("leftAntler03b",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -3.9F, -0.5F, 1, 4, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -2.8F, 0.0F,-0.10471975511965977F, 0.0F, -0.2792526803190927F));
PartDefinition leftAntler03c = leftAntler03b.addOrReplaceChild("leftAntler03c",CubeListBuilder.create().texOffs(49, 34).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.0F, -3.7F, 0.0F,0.0F, 0.0F, -0.4363323129985824F));
return LayerDefinition.create(mesh,128,64);}
public void setupAnim(DrudenEntity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		leftArmPose=entityIn.getOffhandItem().isEmpty()?ArmPose.EMPTY:ArmPose.ITEM; rightArmPose=entityIn.getMainHandItem().isEmpty()?ArmPose.EMPTY:ArmPose.ITEM; if(entityIn.getMainArm()==HumanoidArm.LEFT){ArmPose p=leftArmPose;leftArmPose=rightArmPose;rightArmPose=p;} boolean flag = entityIn.getFallFlyingTicks() > 4;
		this.bipedHead.yRot = netHeadYaw * 0.017453292F;

		if (flag) {
			this.bipedHead.xRot = -((float) Math.PI / 4F);
		} else {
			this.bipedHead.xRot = headPitch * 0.017453292F;
		}

		this.bipedBody.yRot = 0.0F;
		this.bipedRightArm.z = 0.0F;
		this.bipedRightArm.x = -5.0F;
		this.bipedLeftArm.z = 0.0F;
		this.bipedLeftArm.x = 5.0F;
		float f = 1.0F;

		if (flag) {
			f = (float) (entityIn.getDeltaMovement().x * entityIn.getDeltaMovement().x + entityIn.getDeltaMovement().y * entityIn.getDeltaMovement().y + entityIn.getDeltaMovement().z * entityIn.getDeltaMovement().z);
			f = f / 0.2F;
			f = f * f * f;
		}

		if (f < 1.0F) {
			f = 1.0F;
		}

		this.bipedRightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 2.0F * limbSwingAmount * 0.5F / f;
		this.bipedLeftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F / f;
		this.bipedRightArm.zRot = 0.0F;
		this.bipedLeftArm.zRot = 0.0F;
		float swingMod = 0.3F;
		this.bipedRightLeg.xRot = Mth.sin(limbSwing * 0.8665F + (float) Math.PI) * swingMod * limbSwingAmount - 0.26F;
		this.bipedLeftLeg.xRot = Mth.cos(limbSwing * 0.8665F) * swingMod * limbSwingAmount - 0.26F;

		this.bipedRightArm.yRot = 0.0F;
		this.bipedRightArm.zRot = 0.0F;

		switch (this.leftArmPose) {
			case EMPTY:
				this.bipedLeftArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.bipedLeftArm.xRot = this.bipedLeftArm.xRot * 0.5F - 0.9424779F;
				this.bipedLeftArm.yRot = 0.5235988F;
				break;
			case ITEM:
				this.bipedLeftArm.xRot = this.bipedLeftArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.bipedLeftArm.yRot = 0.0F;
		}

		switch (this.rightArmPose) {
			case EMPTY:
				this.bipedRightArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.bipedRightArm.xRot = this.bipedRightArm.xRot * 0.5F - 0.9424779F;
				this.bipedRightArm.yRot = -0.5235988F;
				break;
			case ITEM:
				this.bipedRightArm.xRot = this.bipedRightArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.bipedRightArm.yRot = 0.0F;
		}

		if (this.attackTime > 0.0F) {
			HumanoidArm enumhandside = (entityIn.swingingArm == net.minecraft.world.InteractionHand.OFF_HAND ? entityIn.getMainArm().getOpposite() : entityIn.getMainArm());
			ModelPart modelrenderer = this.getArmForSide(enumhandside);
			float f1 = this.attackTime;
			this.bipedBody.yRot = Mth.sin(Mth.sqrt(f1) * ((float) Math.PI * 2F)) * 0.2F;

			if (enumhandside == HumanoidArm.LEFT) {
				this.bipedBody.yRot *= -1.0F;
			}

			this.bipedRightArm.z = Mth.sin(this.bipedBody.yRot) * 5.0F;
			this.bipedRightArm.x = -Mth.cos(this.bipedBody.yRot) * 5.0F;
			this.bipedLeftArm.z = -Mth.sin(this.bipedBody.yRot) * 5.0F;
			this.bipedLeftArm.x = Mth.cos(this.bipedBody.yRot) * 5.0F;
			this.bipedRightArm.yRot += this.bipedBody.yRot;
			this.bipedLeftArm.yRot += this.bipedBody.yRot;
			this.bipedLeftArm.xRot += this.bipedBody.yRot;
			f1 = 1.0F - this.attackTime;
			f1 = f1 * f1;
			f1 = f1 * f1;
			f1 = 1.0F - f1;
			float f2 = Mth.sin(f1 * (float) Math.PI);
			float f3 = Mth.sin(this.attackTime * (float) Math.PI) * -(this.bipedHead.xRot - 0.7F) * 0.75F;
			modelrenderer.xRot = (float) ((double) modelrenderer.xRot - ((double) f2 * 1.2D + (double) f3));
			modelrenderer.yRot += this.bipedBody.yRot * 2.0F;
			modelrenderer.zRot += Mth.sin(this.attackTime * (float) Math.PI) * -0.4F;
		}

		this.bipedRightArm.zRot += Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.bipedLeftArm.zRot -= Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.bipedRightArm.xRot += Mth.sin(ageInTicks * 0.067F) * 0.05F;
		this.bipedLeftArm.xRot -= Mth.sin(ageInTicks * 0.067F) * 0.05F;

		if (this.rightArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.bipedRightArm.yRot = -0.1F + this.bipedHead.yRot;
			this.bipedLeftArm.yRot = 0.1F + this.bipedHead.yRot + 0.4F;
			this.bipedRightArm.xRot = -((float) Math.PI / 2F) + this.bipedHead.xRot;
			this.bipedLeftArm.xRot = -((float) Math.PI / 2F) + this.bipedHead.xRot;
		} else if (this.leftArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.bipedRightArm.yRot = -0.1F + this.bipedHead.yRot - 0.4F;
			this.bipedLeftArm.yRot = 0.1F + this.bipedHead.yRot;
			this.bipedRightArm.xRot = -((float) Math.PI / 2F) + this.bipedHead.xRot;
			this.bipedLeftArm.xRot = -((float) Math.PI / 2F) + this.bipedHead.xRot;
		}

		this.hat.copyFrom(this.bipedHead);
	}

	    @Override public void renderToBuffer(PoseStack m,VertexConsumer v,int light,int overlay,float r,float g,float b,float a){bipedBody.render(m,v,light,overlay,r,g,b,a);}
    @Override public void translateToHand(HumanoidArm side,PoseStack matrices){bipedBody.translateAndRotate(matrices);matrices.translate(-.025,-.35,0);getArmForSide(side).translateAndRotate(matrices);}
    protected ModelPart getArmForSide(HumanoidArm side){return side==HumanoidArm.LEFT?bipedLeftArm:bipedRightArm;}
    private void setRotateAngle(ModelPart part,float x,float y,float z){part.xRot=x;part.yRot=y;part.zRot=z;}
}
