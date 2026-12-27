package com.bewitchment.client;
import com.bewitchment.entity.CleaverEntity;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.util.Mth;
// Original Tabula geometry and animation by cybercat5555.
public final class LegacyCleaverModel extends HumanoidModel<CleaverEntity> {
private final ModelPart lHorn03;
private final ModelPart rHorn02d;
private final ModelPart leftHoof;
private final ModelPart rEar00;
private final ModelPart upperJaw;
private final ModelPart rightLeg03;
private final ModelPart lHorn02c;
private final ModelPart leftLeg03;
private final ModelPart rHorn01;
private final ModelPart snout;
private final ModelPart lowerTeethR;
private final ModelPart lowerTeethM;
private final ModelPart rHorn02b;
private final ModelPart rHorn02a;
private final ModelPart lEar01;
private final ModelPart lHorn02d;
private final ModelPart leftLeg02;
private final ModelPart rEar01;
private final ModelPart lHorn02b;
private final ModelPart rHorn04;
private final ModelPart loincloth02;
private final ModelPart upperTeethL;
private final ModelPart lHorn01;
private final ModelPart rightLeg02;
private final ModelPart lHorn04;
private final ModelPart rightHoof;
private final ModelPart lEar00;
private final ModelPart lowerTeethL;
private final ModelPart loincloth;
private final ModelPart loinclothBack;
private final ModelPart lHorn02a;
private final ModelPart lowerJaw;
private final ModelPart upperTeethR;
private final ModelPart rHorn02c;
private final ModelPart rHorn03;
public LegacyCleaverModel(){this(layer().bakeRoot());}
private LegacyCleaverModel(ModelPart root){super(humanoidRoot(root));
this.lHorn03 = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a").getChild("lHorn03");
this.rHorn02d = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a").getChild("rHorn02d");
this.leftHoof = root.getChild("body").getChild("leftLeg").getChild("leftLeg02").getChild("leftLeg03").getChild("leftHoof");
this.rEar00 = root.getChild("body").getChild("head").getChild("rEar00");
this.upperJaw = root.getChild("body").getChild("head").getChild("upperJaw");
this.rightLeg03 = root.getChild("body").getChild("rightLeg").getChild("rightLeg02").getChild("rightLeg03");
this.lHorn02c = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a").getChild("lHorn02c");
this.leftLeg03 = root.getChild("body").getChild("leftLeg").getChild("leftLeg02").getChild("leftLeg03");
this.rHorn01 = root.getChild("body").getChild("head").getChild("rHorn01");
this.snout = root.getChild("body").getChild("head").getChild("snout");
this.lowerTeethR = root.getChild("body").getChild("head").getChild("lowerJaw").getChild("lowerTeethR");
this.lowerTeethM = root.getChild("body").getChild("head").getChild("lowerJaw").getChild("lowerTeethM");
this.rHorn02b = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a").getChild("rHorn02b");
this.rHorn02a = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a");
this.lEar01 = root.getChild("body").getChild("head").getChild("lEar00").getChild("lEar01");
this.lHorn02d = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a").getChild("lHorn02d");
this.leftLeg02 = root.getChild("body").getChild("leftLeg").getChild("leftLeg02");
this.rEar01 = root.getChild("body").getChild("head").getChild("rEar00").getChild("rEar01");
this.lHorn02b = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a").getChild("lHorn02b");
this.rHorn04 = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a").getChild("rHorn03").getChild("rHorn04");
this.loincloth02 = root.getChild("body").getChild("loincloth").getChild("loincloth02");
this.upperTeethL = root.getChild("body").getChild("head").getChild("upperJaw").getChild("upperTeethL");
this.lHorn01 = root.getChild("body").getChild("head").getChild("lHorn01");
this.rightLeg02 = root.getChild("body").getChild("rightLeg").getChild("rightLeg02");
this.lHorn04 = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a").getChild("lHorn03").getChild("lHorn04");
this.rightHoof = root.getChild("body").getChild("rightLeg").getChild("rightLeg02").getChild("rightLeg03").getChild("rightHoof");
this.lEar00 = root.getChild("body").getChild("head").getChild("lEar00");
this.lowerTeethL = root.getChild("body").getChild("head").getChild("lowerJaw").getChild("lowerTeethL");
this.loincloth = root.getChild("body").getChild("loincloth");
this.loinclothBack = root.getChild("body").getChild("loinclothBack");
this.lHorn02a = root.getChild("body").getChild("head").getChild("lHorn01").getChild("lHorn02a");
this.lowerJaw = root.getChild("body").getChild("head").getChild("lowerJaw");
this.upperTeethR = root.getChild("body").getChild("head").getChild("upperJaw").getChild("upperTeethR");
this.rHorn02c = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a").getChild("rHorn02c");
this.rHorn03 = root.getChild("body").getChild("head").getChild("rHorn01").getChild("rHorn02a").getChild("rHorn03");
}
private static ModelPart humanoidRoot(ModelPart root){return new ModelPart(java.util.List.of(),java.util.Map.of(
"head", root.getChild("body").getChild("head"),"hat", new ModelPart(java.util.List.of(), java.util.Map.of()),"body", root.getChild("body"),"left_arm", root.getChild("body").getChild("leftArm"),"right_arm", root.getChild("body").getChild("rightArm"),"left_leg", root.getChild("body").getChild("leftLeg"),"right_leg", root.getChild("body").getChild("rightLeg")));}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition body = root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8, 13, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -5.7F, 0.0F,0, 0, 0));
PartDefinition loincloth = body.addOrReplaceChild("loincloth",CubeListBuilder.create().texOffs(48, 34).addBox(-3.0F, 0.0F, -0.5F, 6, 8, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 10.6F, -1.5F,-0.3490658503988659F, 0.0F, 0.0F));
PartDefinition loinclothBack = body.addOrReplaceChild("loinclothBack",CubeListBuilder.create().texOffs(48, 51).addBox(-3.5F, 0.05F, -0.25F, 7, 6, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 10.6F, 1.6F,0, 0, 0));
PartDefinition rightArm = body.addOrReplaceChild("rightArm",CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-3.0F, -2.0F, -2.0F, 4, 14, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F,0.0F, 0.0F, 0.10000736613927509F));
PartDefinition leftArm = body.addOrReplaceChild("leftArm",CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -2.0F, 4, 14, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F,-0.0F, 0.0F, -0.10000736613927509F));
PartDefinition rightLeg = body.addOrReplaceChild("rightLeg",CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.2F, -0.9F, -2.0F, 4, 9, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.0F, 12.4F, 0.1F,-0.3490658503988659F, 0.0F, 0.10471975511965977F));
PartDefinition head = body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftLeg = body.addOrReplaceChild("leftLeg",CubeListBuilder.create().texOffs(0, 16).addBox(-1.8F, -0.9F, -2.0F, 4, 9, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.1F, 12.4F, 0.1F,-0.3490658503988659F, 0.0F, -0.10471975511965977F));
PartDefinition loincloth02 = loincloth.addOrReplaceChild("loincloth02",CubeListBuilder.create().texOffs(48, 43).addBox(-3.0F, 0.05F, -0.55F, 6, 6, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 7.7F, 0.0F,0.3490658503988659F, 0.0F, 0.0F));
PartDefinition lHorn01 = head.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(37, 38).addBox(-1.0F, -2.5F, -1.0F, 2, 2, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.8F, -6.8F, 2.0F,0.08726646259971647F, 0.0F, 0.7853981633974483F));
PartDefinition rightLeg02 = rightLeg.addOrReplaceChild("rightLeg02",CubeListBuilder.create().texOffs(24, 33).mirror().addBox(-1.5F, 0.0F, -1.5F, 3, 6, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.3F, 6.7F, -0.7F,0.767944870877505F, 0.0F, -0.10471975511965977F));
PartDefinition lEar00 = head.addOrReplaceChild("lEar00",CubeListBuilder.create().texOffs(47, 0).addBox(0.0F, -0.5F, -1.5F, 5, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(3.4F, -5.5F, 0.0F,-0.6981317007977318F, 0.08726646259971647F, 0.3490658503988659F));
PartDefinition lHorn02a = lHorn01.addOrReplaceChild("lHorn02a",CubeListBuilder.create().texOffs(39, 38).addBox(-0.8F, -3.0F, -0.8F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.1F, -1.9F, 0.2F,0.2792526803190927F, 0.0F, -0.2617993877991494F));
PartDefinition lowerJaw = head.addOrReplaceChild("lowerJaw",CubeListBuilder.create().texOffs(0, 55).addBox(-2.5F, -0.5F, -5.0F, 5, 1, 6,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -0.9F, -3.5F,-0.03490658503988659F, 0.0F, 0.0F));
PartDefinition lHorn03 = lHorn02a.addOrReplaceChild("lHorn03",CubeListBuilder.create().texOffs(38, 43).addBox(-0.5F, -2.5F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F,0.13962634015954636F, 0.0F, -0.3490658503988659F));
PartDefinition rEar00 = head.addOrReplaceChild("rEar00",CubeListBuilder.create().texOffs(47, 0).mirror().addBox(-5.0F, -0.5F, -1.5F, 5, 1, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-3.4F, -5.5F, 0.0F,-0.6981317007977318F, 0.08726646259971647F, -0.3490658503988659F));
PartDefinition upperJaw = head.addOrReplaceChild("upperJaw",CubeListBuilder.create().texOffs(0, 46).mirror().addBox(-3.0F, -0.65F, -4.7F, 6, 3, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -3.8F, -4.1F,0, 0, 0));
PartDefinition rightLeg03 = rightLeg02.addOrReplaceChild("rightLeg03",CubeListBuilder.create().texOffs(24, 43).mirror().addBox(-1.51F, -0.4F, -1.5F, 3, 6, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F,-0.4363323129985824F, 0.0F, 0.0F));
PartDefinition lHorn02c = lHorn02a.addOrReplaceChild("lHorn02c",CubeListBuilder.create().texOffs(39, 38).addBox(-0.8F, -3.0F, -0.2F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rHorn01 = head.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(37, 38).mirror().addBox(-1.0F, -2.5F, -1.0F, 2, 2, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.8F, -6.8F, 2.0F,0.08726646259971647F, 0.0F, -0.7853981633974483F));
PartDefinition snout = head.addOrReplaceChild("snout",CubeListBuilder.create().texOffs(0, 35).addBox(-2.5F, -2.05F, -6.4F, 5, 3, 6,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -5.0F, -2.3F,0.3490658503988659F, 0.0F, 0.0F));
PartDefinition lowerTeethR = lowerJaw.addOrReplaceChild("lowerTeethR",CubeListBuilder.create().texOffs(24, 58).mirror().addBox(-0.2F, -2.0F, -1.4F, 1, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.2F, -0.4F, -3.5F,0, 0, 0));
PartDefinition lowerTeethM = lowerJaw.addOrReplaceChild("lowerTeethM",CubeListBuilder.create().texOffs(35, 61).addBox(-1.5F, -1.1F, -1.4F, 3, 1, 0,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -0.4F, -3.5F,0, 0, 0));
PartDefinition rHorn02a = rHorn01.addOrReplaceChild("rHorn02a",CubeListBuilder.create().texOffs(39, 38).mirror().addBox(-0.8F, -3.0F, -0.8F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-0.1F, -1.9F, 0.2F,0.2792526803190927F, 0.0F, 0.2617993877991494F));
PartDefinition lEar01 = lEar00.addOrReplaceChild("lEar01",CubeListBuilder.create().texOffs(48, 5).addBox(0.0F, -0.5F, -1.0F, 4, 1, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F,0.0F, 0.0F, 0.22759093446006054F));
PartDefinition lHorn02d = lHorn02a.addOrReplaceChild("lHorn02d",CubeListBuilder.create().texOffs(39, 38).addBox(-0.2F, -3.0F, -0.2F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftLeg02 = leftLeg.addOrReplaceChild("leftLeg02",CubeListBuilder.create().texOffs(24, 33).addBox(-1.5F, 0.0F, -1.5F, 3, 6, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.3F, 6.7F, -0.7F,0.767944870877505F, 0.0F, 0.10471975511965977F));
PartDefinition rEar01 = rEar00.addOrReplaceChild("rEar01",CubeListBuilder.create().texOffs(48, 5).mirror().addBox(-4.0F, -0.5F, -1.0F, 4, 1, 2,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F,0.0F, 0.0F, -0.22759093446006054F));
PartDefinition lHorn02b = lHorn02a.addOrReplaceChild("lHorn02b",CubeListBuilder.create().texOffs(39, 38).addBox(-0.2F, -3.0F, -0.8F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition upperTeethL = upperJaw.addOrReplaceChild("upperTeethL",CubeListBuilder.create().texOffs(52, 58).addBox(-1.2F, 0.0F, -1.7F, 2, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.0F, 2.2F, -2.8F,0, 0, 0));
PartDefinition lHorn04 = lHorn03.addOrReplaceChild("lHorn04",CubeListBuilder.create().texOffs(43, 43).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.3F, 0.0F,0.13962634015954636F, 0.0F, -0.3490658503988659F));
PartDefinition rightHoof = rightLeg03.addOrReplaceChild("rightHoof",CubeListBuilder.create().texOffs(25, 52).mirror().addBox(-1.5F, -0.7F, -1.9F, 3, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.2F, -0.7F,0, 0, 0));
PartDefinition lowerTeethL = lowerJaw.addOrReplaceChild("lowerTeethL",CubeListBuilder.create().texOffs(24, 58).addBox(-0.8F, -2.0F, -1.4F, 1, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(2.2F, -0.4F, -3.5F,0, 0, 0));
PartDefinition upperTeethR = upperJaw.addOrReplaceChild("upperTeethR",CubeListBuilder.create().texOffs(52, 58).mirror().addBox(-0.8F, 0.0F, -1.7F, 2, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-2.0F, 2.2F, -2.8F,0, 0, 0));
PartDefinition rHorn02c = rHorn02a.addOrReplaceChild("rHorn02c",CubeListBuilder.create().texOffs(39, 38).mirror().addBox(-0.8F, -3.0F, -0.2F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rHorn03 = rHorn02a.addOrReplaceChild("rHorn03",CubeListBuilder.create().texOffs(38, 43).mirror().addBox(-0.5F, -2.5F, -0.5F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F,0.13962634015954636F, 0.0F, 0.3490658503988659F));
PartDefinition rHorn02d = rHorn02a.addOrReplaceChild("rHorn02d",CubeListBuilder.create().texOffs(39, 38).mirror().addBox(-0.2F, -3.0F, -0.2F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition leftLeg03 = leftLeg02.addOrReplaceChild("leftLeg03",CubeListBuilder.create().texOffs(24, 43).addBox(-1.49F, -0.4F, -1.5F, 3, 6, 3,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F,-0.4363323129985824F, 0.0F, 0.0F));
PartDefinition rHorn02b = rHorn02a.addOrReplaceChild("rHorn02b",CubeListBuilder.create().texOffs(39, 38).mirror().addBox(-0.2F, -3.0F, -0.8F, 1, 3, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rHorn04 = rHorn03.addOrReplaceChild("rHorn04",CubeListBuilder.create().texOffs(43, 43).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -2.3F, 0.0F,0.13962634015954636F, 0.0F, 0.3490658503988659F));
PartDefinition leftHoof = leftLeg03.addOrReplaceChild("leftHoof",CubeListBuilder.create().texOffs(25, 52).addBox(-1.5F, -0.7F, -1.9F, 3, 2, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.2F, -0.7F,0, 0, 0));
return LayerDefinition.create(mesh,64,64);}
@Override
	public void renderToBuffer(PoseStack matrices,VertexConsumer vertices,int light,int overlay,float r,float g,float b,float a) { body.render(matrices,vertices,light,overlay,r,g,b,a); }

	@SuppressWarnings("incomplete-switch")
	public void setupAnim(CleaverEntity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		leftArmPose=entityIn.getOffhandItem().isEmpty()?ArmPose.EMPTY:ArmPose.ITEM;rightArmPose=entityIn.getMainHandItem().isEmpty()?ArmPose.EMPTY:ArmPose.ITEM;
        if(entityIn.getMainArm()==HumanoidArm.LEFT){ArmPose swap=leftArmPose;leftArmPose=rightArmPose;rightArmPose=swap;}
        pose(limbSwing,limbSwingAmount,ageInTicks,netHeadYaw,headPitch,entityIn.getFallFlyingTicks()>4,entityIn.getDeltaMovement().lengthSqr(),entityIn.swingingArm==InteractionHand.OFF_HAND?entityIn.getMainArm().getOpposite():entityIn.getMainArm(),entityIn.attackTimer()); }
    public void pose(float limbSwing,float limbSwingAmount,float ageInTicks,float netHeadYaw,float headPitch,boolean flag,double velocitySquared,HumanoidArm attackingArm,int timer) {
        leftLeg.yRot=0;rightLeg.yRot=0;leftLeg.zRot=-.104719755F;rightLeg.zRot=.104719755F;
		
		this.head.yRot = netHeadYaw * 0.017453292F;

		if (flag) {
			this.head.xRot = -((float) Math.PI / 4F);
		} else {
			this.head.xRot = headPitch * 0.017453292F;
		}

		this.body.yRot = 0.0F;
		this.rightArm.z = 0.0F;
		this.rightArm.x = -5.0F;
		this.leftArm.z = 0.0F;
		this.leftArm.x = 5.0F;
		float f = 1.0F;

		if (flag) {
			f = (float)velocitySquared;
			f = f / 0.2F;
			f = f * f * f;
		}

		if (f < 1.0F) {
			f = 1.0F;
		}

		float swingMod = 0.6F;
		this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 2.0F * limbSwingAmount * 0.5F / f;
		this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F / f;
		this.rightArm.zRot = 0.0F;
		this.leftArm.zRot = 0.0F;
		this.leftLeg.xRot = Mth.sin(limbSwing * 0.8665F + (float) Math.PI) * swingMod * limbSwingAmount - 0.26F;
		this.rightLeg.xRot = Mth.cos(limbSwing * 0.8665F) * swingMod * limbSwingAmount - 0.26F;

		if (this.riding) {
			this.rightArm.xRot += -((float) Math.PI / 5F);
			this.leftArm.xRot += -((float) Math.PI / 5F);
			this.rightLeg.xRot = -1.4137167F;
			this.rightLeg.yRot = ((float) Math.PI / 10F);
			this.rightLeg.zRot = 0.07853982F;
			this.leftLeg.xRot = -1.4137167F;
			this.leftLeg.yRot = -((float) Math.PI / 10F);
			this.leftLeg.zRot = -0.07853982F;
		}

		this.rightArm.yRot = 0.0F;
		this.rightArm.zRot = 0.0F;

		switch (this.leftArmPose) {
			case EMPTY:
				this.leftArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - 0.9424779F;
				this.leftArm.yRot = 0.5235988F;
				break;
			case ITEM:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.leftArm.yRot = 0.0F;
		}

		switch (this.rightArmPose) {
			case EMPTY:
				this.rightArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - 0.9424779F;
				this.rightArm.yRot = -0.5235988F;
				break;
			case ITEM:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.rightArm.yRot = 0.0F;
		}

		if (this.attackTime > 0.0F) {
			HumanoidArm enumhandside = attackingArm;
			ModelPart modelrenderer = this.getArm(enumhandside);
			float f1 = this.attackTime;
			this.body.yRot = Mth.sin(Mth.sqrt(f1) * ((float) Math.PI * 2F)) * 0.2F;

			if (enumhandside == HumanoidArm.LEFT) {
				this.body.yRot *= -1.0F;
			}

			this.rightArm.z = Mth.sin(this.body.yRot) * 5.0F;
			this.rightArm.x = -Mth.cos(this.body.yRot) * 5.0F;
			this.leftArm.z = -Mth.sin(this.body.yRot) * 5.0F;
			this.leftArm.x = Mth.cos(this.body.yRot) * 5.0F;
			this.rightArm.yRot += this.body.yRot;
			this.leftArm.yRot += this.body.yRot;
			this.leftArm.xRot += this.body.yRot;
			f1 = 1.0F - this.attackTime;
			f1 = f1 * f1;
			f1 = f1 * f1;
			f1 = 1.0F - f1;
			float f2 = Mth.sin(f1 * (float) Math.PI);
			float f3 = Mth.sin(this.attackTime * (float) Math.PI) * -(this.head.xRot - 0.7F) * 0.75F;
			modelrenderer.xRot = (float) ((double) modelrenderer.xRot - ((double) f2 * 1.2D + (double) f3));
			modelrenderer.yRot += this.body.yRot * 2.0F;
			modelrenderer.zRot += Mth.sin(this.attackTime * (float) Math.PI) * -0.4F;
		}

		this.rightArm.zRot += Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.leftArm.zRot -= Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.rightArm.xRot += Mth.sin(ageInTicks * 0.067F) * 0.05F;
		this.leftArm.xRot -= Mth.sin(ageInTicks * 0.067F) * 0.05F;

		if (this.rightArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.rightArm.yRot = -0.1F + this.head.yRot;
			this.leftArm.yRot = 0.1F + this.head.yRot + 0.4F;
			this.rightArm.xRot = -((float) Math.PI / 2F) + this.head.xRot;
			this.leftArm.xRot = -((float) Math.PI / 2F) + this.head.xRot;
		} else if (this.leftArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.rightArm.yRot = -0.1F + this.head.yRot - 0.4F;
			this.leftArm.yRot = 0.1F + this.head.yRot;
			this.rightArm.xRot = -((float) Math.PI / 2F) + this.head.xRot;
			this.leftArm.xRot = -((float) Math.PI / 2F) + this.head.xRot;
		}

		this.lowerJaw.xRot = 0.0F;
		int i = timer;
		if (i > 0) {
			this.lowerJaw.xRot = 0.75f;
		}

		hat.copyFrom(head);

		
	}

	@Override
	public void translateToHand(HumanoidArm side,PoseStack matrices) { body.translateAndRotate(matrices); matrices.translate(.025,-.3,0); super.translateToHand(side,matrices); }

	/**
	 * This is a helper function from Tabula to set the rotation of model parts
	 */
	public void setRotateAngle(ModelPart modelRenderer, float x, float y, float z) {
		modelRenderer.xRot = x;
		modelRenderer.yRot = y;
		modelRenderer.zRot = z;
	}
}

