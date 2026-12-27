package com.bewitchment.client; import com.bewitchment.entity.BafometyrEntity; import net.minecraft.client.model.*; import net.minecraft.client.model.geom.*; import net.minecraft.client.model.geom.builders.*; import com.mojang.blaze3d.vertex.*; import net.minecraft.util.Mth; import net.minecraft.world.InteractionHand; import net.minecraft.world.entity.HumanoidArm; public final class LegacyBafometyrModel extends EntityModel<BafometyrEntity> {
private ModelPart flame03;
private ModelPart rHorn01;
private ModelPart rHorn04;
private ModelPart lowerBody;
private ModelPart rightArm;
private ModelPart flame04;
private ModelPart leftHoof;
private ModelPart leftLeg01;
private ModelPart head;
private ModelPart lHorn01;
private ModelPart rightLeg;
private ModelPart rEar;
private ModelPart rHorn02c;
private ModelPart rightLeg02;
private ModelPart rHorn03;
private ModelPart lHorn02a;
private ModelPart rHorn02b;
private ModelPart beard;
private ModelPart lHorn03;
private ModelPart leftArm;
private ModelPart snout_1;
private ModelPart lHorn02d;
private ModelPart lHorn04;
private ModelPart flame05;
private ModelPart rHorn02a;
private ModelPart leftLeg;
private ModelPart body;
private ModelPart leftLeg02;
private ModelPart lEar;
private ModelPart rHorn02d;
private ModelPart rightLeg01;
private ModelPart lHorn02c;
private ModelPart flame02;
private ModelPart jawLower;
private ModelPart rightHoof;
private ModelPart lHorn02b;
private ModelPart snout;
private HumanoidModel.ArmPose leftArmPose=HumanoidModel.ArmPose.EMPTY,rightArmPose=HumanoidModel.ArmPose.EMPTY; private ModelPart getArm(HumanoidArm arm){return arm==HumanoidArm.LEFT?leftArm:rightArm;} public LegacyBafometyrModel(){var root=layer().bakeRoot();
this.body=root.getChild("body");
this.flame02=body.getChild("flame02");
this.flame03=body.getChild("flame03");
this.lowerBody=body.getChild("lowerBody");
this.rightArm=body.getChild("rightArm");
this.flame04=body.getChild("flame04");
this.head=body.getChild("head");
this.lHorn01=head.getChild("lHorn01");
this.rightLeg=lowerBody.getChild("rightLeg");
this.rEar=head.getChild("rEar");
this.lHorn02a=lHorn01.getChild("lHorn02a");
this.lHorn03=lHorn02a.getChild("lHorn03");
this.leftArm=body.getChild("leftArm");
this.snout_1=head.getChild("snout_1");
this.lHorn02d=lHorn02a.getChild("lHorn02d");
this.lHorn04=lHorn03.getChild("lHorn04");
this.flame05=body.getChild("flame05");
this.leftLeg=lowerBody.getChild("leftLeg");
this.lEar=head.getChild("lEar");
this.rightLeg01=rightLeg.getChild("rightLeg01");
this.lHorn02c=lHorn02a.getChild("lHorn02c");
this.jawLower=head.getChild("jawLower");
this.lHorn02b=lHorn02a.getChild("lHorn02b");
this.snout=head.getChild("snout");
this.rHorn01=head.getChild("rHorn01");
this.leftLeg01=leftLeg.getChild("leftLeg01");
this.rightLeg02=rightLeg01.getChild("rightLeg02");
this.beard=jawLower.getChild("beard");
this.rHorn02a=rHorn01.getChild("rHorn02a");
this.leftLeg02=leftLeg01.getChild("leftLeg02");
this.rHorn02d=rHorn02a.getChild("rHorn02d");
this.rightHoof=rightLeg02.getChild("rightHoof");
this.leftHoof=leftLeg02.getChild("leftHoof");
this.rHorn02c=rHorn02a.getChild("rHorn02c");
this.rHorn03=rHorn02a.getChild("rHorn03");
this.rHorn02b=rHorn02a.getChild("rHorn02b");
this.rHorn04=rHorn03.getChild("rHorn04");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(19, 17).addBox(-4.0F, 0.0F, -2.0F, 8, 6, 4),PartPose.offsetAndRotation(0.0F, -7.1F, 0.0F,0,0,0));
// The central flame is a flat plane. Its UV starts at -16 to offset the unfolded cube depth.
body.addOrReplaceChild("flame01",CubeListBuilder.create().texOffs(-16, 40).addBox(-5.0F, 0.0F, 0.0F, 10, 0, 16),PartPose.offsetAndRotation(0.0F, 1.1F, 0.9F, 0.6981317007977318F, 0.0F, 0.0F));
var flame02=body.addOrReplaceChild("flame02",CubeListBuilder.create().texOffs(5, 40).addBox(-5.0F, 0.0F, 0.0F, 10, 0, 16),PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F,0.5235987755982988F, 0.6981317007977318F, 0.0F));
var flame03=body.addOrReplaceChild("flame03",CubeListBuilder.create().texOffs(27, 38).addBox(-5.0F, 0.0F, 0.0F, 10, 0, 16),PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F,0.5235987755982988F, -0.6981317007977318F, 0.0F));
var lowerBody=body.addOrReplaceChild("lowerBody",CubeListBuilder.create().texOffs(19, 27).addBox(-3.5F, 0.0F, -2.0F, 7, 7, 4),PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F,0,0,0));
var rightArm=body.addOrReplaceChild("rightArm",CubeListBuilder.create().texOffs(44, 14).mirror().addBox(-2.0F, -2.0F, -2.0F, 3, 14, 4),PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F,0.0F, 0.0F, 0.10000736613927509F));
var flame04=body.addOrReplaceChild("flame04",CubeListBuilder.create().texOffs(27, 38).mirror().addBox(-5.0F, 0.0F, 0.0F, 10, 0, 16),PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F,0.4363323129985824F, 1.3962634015954636F, 0.0F));
var head=body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0, 1).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn01=head.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -1.0F, -1.8F, 2, 2, 4),PartPose.offsetAndRotation(2.4F, -8.0F, 1.5F,0.593411945678072F, 0.13962634015954636F, 0.0F));
var rightLeg=lowerBody.addOrReplaceChild("rightLeg",CubeListBuilder.create().texOffs(0, 17).mirror().addBox(-2.0F, -1.0F, -2.5F, 4, 9, 5),PartPose.offsetAndRotation(-2.1F, 6.5F, -0.1F,-0.2617993877991494F, 0.0F, 0.10471975511965977F));
var rEar=head.addOrReplaceChild("rEar",CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-3.7F, -0.5F, -1.0F, 4, 1, 2),PartPose.offsetAndRotation(-3.4F, -6.2F, 0.8F,-0.5235987755982988F, 0.0F, 0.5235987755982988F));
var lHorn02a=lHorn01.addOrReplaceChild("lHorn02a",CubeListBuilder.create().texOffs(33, 7).addBox(-0.2F, -0.8F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 2.1F,-0.3141592653589793F, 0.12217304763960307F, 0.0F));
var lHorn03=lHorn02a.addOrReplaceChild("lHorn03",CubeListBuilder.create().texOffs(42, 7).addBox(-0.5F, -0.5F, -0.4F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 2.4F,-0.17453292519943295F, 0.13962634015954636F, 0.0F));
var leftArm=body.addOrReplaceChild("leftArm",CubeListBuilder.create().texOffs(44, 14).addBox(-1.0F, -2.0F, -2.0F, 3, 14, 4),PartPose.offsetAndRotation(5.0F, 2.0F, -0.0F,0.0F, 0.0F, -0.10000736613927509F));
var snout_1=head.addOrReplaceChild("snout_1",CubeListBuilder.create().texOffs(29, 56).addBox(-2.0F, -1.9F, -5.1F, 4, 3, 5),PartPose.offsetAndRotation(0.0F, -4.9F, -2.9F,0.5235987755982988F, 0.0F, 0.0F));
var lHorn02d=lHorn02a.addOrReplaceChild("lHorn02d",CubeListBuilder.create().texOffs(33, 7).addBox(-0.8F, -0.2F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn04=lHorn03.addOrReplaceChild("lHorn04",CubeListBuilder.create().texOffs(39, 12).addBox(-0.5F, -0.5F, 0.0F, 1, 1, 2),PartPose.offsetAndRotation(0.0F, 0.0F, 2.4F,0.06981317007977318F, -0.22689280275926282F, 0.0F));
var flame05=body.addOrReplaceChild("flame05",CubeListBuilder.create().texOffs(5, 40).mirror().addBox(-5.0F, 0.0F, 0.0F, 10, 0, 16),PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F,0.4363323129985824F, -1.3962634015954636F, 0.0F));
var leftLeg=lowerBody.addOrReplaceChild("leftLeg",CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -1.0F, -2.5F, 4, 9, 5),PartPose.offsetAndRotation(2.1F, 6.5F, -0.1F,-0.2617993877991494F, 0.0F, -0.10471975511965977F));
var lEar=head.addOrReplaceChild("lEar",CubeListBuilder.create().texOffs(50, 0).addBox(-0.3F, -0.5F, -1.0F, 4, 1, 2),PartPose.offsetAndRotation(3.4F, -6.0F, 0.8F,-0.5235987755982988F, 0.0F, -0.5235987755982988F));
var rightLeg01=rightLeg.addOrReplaceChild("rightLeg01",CubeListBuilder.create().texOffs(0, 31).mirror().addBox(-1.5F, 0.0F, -2.0F, 3, 5, 4),PartPose.offsetAndRotation(0.0F, 6.6F, -0.4F,0.6981317007977318F, 0.0F, -0.10471975511965977F));
var lHorn02c=lHorn02a.addOrReplaceChild("lHorn02c",CubeListBuilder.create().texOffs(33, 7).addBox(-0.2F, -0.2F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var jawLower=head.addOrReplaceChild("jawLower",CubeListBuilder.create().texOffs(37, 0).addBox(-2.0F, -0.5F, -4.0F, 4, 1, 4),PartPose.offsetAndRotation(0.0F, -0.8F, -3.5F,-0.03490658503988659F, 0.0F, 0.0F));
var lHorn02b=lHorn02a.addOrReplaceChild("lHorn02b",CubeListBuilder.create().texOffs(33, 7).addBox(-0.8F, -0.8F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var snout=head.addOrReplaceChild("snout",CubeListBuilder.create().texOffs(44, 55).addBox(-2.5F, -1.5F, -7.1F, 5, 2, 4),PartPose.offsetAndRotation(0.0F, -1.8F, -0.6F,0,0,0));
var rHorn01=head.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(24, 0).mirror().addBox(-1.0F, -1.0F, -1.8F, 2, 2, 4),PartPose.offsetAndRotation(-2.4F, -8.0F, 1.5F,0.593411945678072F, -0.13962634015954636F, 0.0F));
var leftLeg01=leftLeg.addOrReplaceChild("leftLeg01",CubeListBuilder.create().texOffs(0, 31).addBox(-1.5F, 0.0F, -2.0F, 3, 5, 4),PartPose.offsetAndRotation(0.0F, 6.6F, -0.4F,0.6981317007977318F, 0.0F, 0.10471975511965977F));
var rightLeg02=rightLeg01.addOrReplaceChild("rightLeg02",CubeListBuilder.create().texOffs(54, 8).mirror().addBox(-1.0F, 0.0F, -1.5F, 2, 7, 3),PartPose.offsetAndRotation(0.0F, 4.2F, 0.2F,-0.41887902047863906F, 0.0F, 0.0F));
var beard=jawLower.addOrReplaceChild("beard",CubeListBuilder.create().texOffs(0, 56).addBox(-1.5F, 0.0F, -1.0F, 3, 4, 4),PartPose.offsetAndRotation(0.0F, 0.3F, -2.2F,0.03490658503988659F, 0.0F, 0.0F));
var rHorn02a=rHorn01.addOrReplaceChild("rHorn02a",CubeListBuilder.create().texOffs(33, 7).mirror().addBox(-0.2F, -0.8F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 2.1F,-0.3141592653589793F, -0.12217304763960307F, 0.0F));
var leftLeg02=leftLeg01.addOrReplaceChild("leftLeg02",CubeListBuilder.create().texOffs(54, 8).addBox(-1.0F, 0.0F, -1.5F, 2, 7, 3),PartPose.offsetAndRotation(0.0F, 4.2F, 0.2F,-0.41887902047863906F, 0.0F, 0.0F));
var rHorn02d=rHorn02a.addOrReplaceChild("rHorn02d",CubeListBuilder.create().texOffs(33, 7).mirror().addBox(-0.8F, -0.2F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rightHoof=rightLeg02.addOrReplaceChild("rightHoof",CubeListBuilder.create().texOffs(14, 56).mirror().addBox(-1.5F, 0.0F, -2.6F, 3, 2, 4),PartPose.offsetAndRotation(0.0F, 6.8F, 0.0F,0,0,0));
var leftHoof=leftLeg02.addOrReplaceChild("leftHoof",CubeListBuilder.create().texOffs(14, 56).addBox(-1.5F, 0.0F, -2.6F, 3, 2, 4),PartPose.offsetAndRotation(0.0F, 6.8F, 0.0F,0,0,0));
var rHorn02c=rHorn02a.addOrReplaceChild("rHorn02c",CubeListBuilder.create().texOffs(33, 7).mirror().addBox(-0.2F, -0.2F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rHorn03=rHorn02a.addOrReplaceChild("rHorn03",CubeListBuilder.create().texOffs(42, 7).mirror().addBox(-0.5F, -0.5F, -0.4F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 2.4F,-0.17453292519943295F, -0.13962634015954636F, 0.0F));
var rHorn02b=rHorn02a.addOrReplaceChild("rHorn02b",CubeListBuilder.create().texOffs(33, 7).mirror().addBox(-0.8F, -0.8F, -0.5F, 1, 1, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rHorn04=rHorn03.addOrReplaceChild("rHorn04",CubeListBuilder.create().texOffs(39, 12).mirror().addBox(-0.5F, -0.5F, 0.0F, 1, 1, 2),PartPose.offsetAndRotation(0.0F, 0.0F, 2.4F,0.06981317007977318F, 0.22689280275926282F, 0.0F));
return LayerDefinition.create(mesh,64,64); }
	@Override
	public void renderToBuffer(PoseStack matrices,VertexConsumer vertices,int light,int overlay,float r,float g,float b,float a) { body.render(matrices,vertices,light,overlay,r,g,b,a); }

	@Override
	public void setupAnim(BafometyrEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netheadYaw, float headPitch) {
		pose(limbSwing,limbSwingAmount,ageInTicks,netheadYaw,headPitch,entity.getFallFlyingTicks()>4,entity.getDeltaMovement().lengthSqr(),entity.swingingArm==InteractionHand.OFF_HAND?entity.getMainArm().getOpposite():entity.getMainArm(),entity.attackTimer()); }
    public void pose(float limbSwing,float limbSwingAmount,float ageInTicks,float netheadYaw,float headPitch,boolean flag,double velocitySquared,HumanoidArm attackingArm,int timer) {
        rightArm.setPos(-5,2,0);leftArm.setPos(5,2,0);
        leftLeg01.yRot=0;rightLeg01.yRot=0;leftLeg01.zRot=.104719755F;rightLeg01.zRot=-.104719755F;
		
		this.head.yRot = netheadYaw * 0.017453292F;

		if (flag) {
			this.head.xRot = -((float) Math.PI / 4F);
		} else {
			this.head.xRot = headPitch * 0.017453292F;
		}

		this.body.yRot = 0.0F;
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
		this.leftLeg01.xRot = Mth.sin(limbSwing * 0.8665F + (float) Math.PI) * swingMod * limbSwingAmount - -0.69F;
		this.rightLeg01.xRot = Mth.cos(limbSwing * 0.8665F) * swingMod * limbSwingAmount - -0.69F;


		this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 2.0F * limbSwingAmount * 0.5F / f;
		this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F / f;
		this.rightArm.zRot = 0.10000736613927509F;
		this.leftArm.zRot = -0.10000736613927509F;

		if (this.riding) {
			this.rightArm.xRot += -((float) Math.PI / 5F);
			this.leftArm.xRot += -((float) Math.PI / 5F);
			this.rightLeg01.xRot = -1.4137167F;
			this.rightLeg01.yRot = ((float) Math.PI / 10F);
			this.rightLeg01.zRot = 0.07853982F;
			this.leftLeg01.xRot = -1.4137167F;
			this.leftLeg01.yRot = -((float) Math.PI / 10F);
			this.leftLeg01.zRot = -0.07853982F;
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
			this.leftArm.yRot += this.body.yRot;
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

		int i = timer;
		if (i > 0) {
			this.rightArm.zRot = 2.15F;
			this.rightArm.yRot = 0.75F;
		}


		this.body.xRot = 0.0F;
		this.head.y = 0.0F;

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

		

		
	}

	}
