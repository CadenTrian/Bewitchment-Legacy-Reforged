package com.bewitchment.client;
import com.bewitchment.entity.ShadowPersonEntity;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.util.Mth;
// Original Tabula geometry and animation by cybercat5555.
public final class LegacyShadowPersonModel extends HumanoidModel<ShadowPersonEntity> {
public final ModelPart bipedBody;
public final ModelPart hatBrim;
public final ModelPart lArm2;
public final ModelPart bipedLeftLeg;
public final ModelPart bipedRightLeg;
public final ModelPart bipedLeftArm;
public final ModelPart bipedRightArm;
public final ModelPart rLeg02;
public final ModelPart bipedHead;
public final ModelPart rArm2;
public final ModelPart lLeg02;
public final ModelPart hatPipe;
public LegacyShadowPersonModel(){this(layer().bakeRoot());}
private LegacyShadowPersonModel(ModelPart root){super(humanoidRoot(root));
this.bipedBody = root.getChild("bipedBody");
this.hatBrim = root.getChild("bipedBody").getChild("bipedHead").getChild("hatBrim");
this.lArm2 = root.getChild("bipedBody").getChild("bipedLeftArm").getChild("lArm2");
this.bipedLeftLeg = root.getChild("bipedBody").getChild("bipedLeftLeg");
this.bipedRightLeg = root.getChild("bipedBody").getChild("bipedRightLeg");
this.bipedLeftArm = root.getChild("bipedBody").getChild("bipedLeftArm");
this.bipedRightArm = root.getChild("bipedBody").getChild("bipedRightArm");
this.rLeg02 = root.getChild("bipedBody").getChild("bipedRightLeg").getChild("rLeg02");
this.bipedHead = root.getChild("bipedBody").getChild("bipedHead");
this.rArm2 = root.getChild("bipedBody").getChild("bipedRightArm").getChild("rArm2");
this.lLeg02 = root.getChild("bipedBody").getChild("bipedLeftLeg").getChild("lLeg02");
this.hatPipe = root.getChild("bipedBody").getChild("bipedHead").getChild("hatBrim").getChild("hatPipe");
}
private static ModelPart humanoidRoot(ModelPart root){return new ModelPart(java.util.List.of(),java.util.Map.of(
"hat", new ModelPart(java.util.List.of(), java.util.Map.of()),"head", root.getChild("bipedBody").getChild("bipedHead"),"body", root.getChild("bipedBody"),"left_arm", root.getChild("bipedBody").getChild("bipedLeftArm"),"right_arm", root.getChild("bipedBody").getChild("bipedRightArm"),"left_leg", root.getChild("bipedBody").getChild("bipedLeftLeg"),"right_leg", root.getChild("bipedBody").getChild("bipedRightLeg")));}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition bipedBody = root.addOrReplaceChild("bipedBody",CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -1.8F, 0.0F,0, 0, 0));
PartDefinition bipedLeftLeg = bipedBody.addOrReplaceChild("bipedLeftLeg",CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(1.9F, 12.0F, 0.0F,0, 0, 0));
PartDefinition bipedRightLeg = bipedBody.addOrReplaceChild("bipedRightLeg",CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-1.9F, 12.0F, 0.0F,0, 0, 0));
PartDefinition bipedLeftArm = bipedBody.addOrReplaceChild("bipedLeftArm",CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -2.0F, 4, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(5.0F, 2.0F, -0.0F,0.0F, 0.0F, -0.10000736613927509F));
PartDefinition bipedRightArm = bipedBody.addOrReplaceChild("bipedRightArm",CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-3.0F, -2.0F, -2.0F, 4, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F,0.0F, 0.0F, 0.10000736613927509F));
PartDefinition rLeg02 = bipedRightLeg.addOrReplaceChild("rLeg02",CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 7.9F, 0.0F,0, 0, 0));
PartDefinition bipedHead = bipedBody.addOrReplaceChild("bipedHead",CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition rArm2 = bipedRightArm.addOrReplaceChild("rArm2",CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4, 7, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-1.0F, 6.0F, -0.0F,0, 0, 0));
PartDefinition lLeg02 = bipedLeftLeg.addOrReplaceChild("lLeg02",CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 7.9F, 0.0F,0, 0, 0));
PartDefinition hatBrim = bipedHead.addOrReplaceChild("hatBrim",CubeListBuilder.create().texOffs(0, 35).addBox(-6.0F, -0.5F, -6.0F, 12, 1, 12,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -5.8F, 0.0F,0, 0, 0));
PartDefinition lArm2 = bipedLeftArm.addOrReplaceChild("lArm2",CubeListBuilder.create().texOffs(40, 16).addBox(-2.0F, 0.0F, -2.0F, 4, 7, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(1.0F, 6.0F, -0.0F,0, 0, 0));
PartDefinition hatPipe = hatBrim.addOrReplaceChild("hatPipe",CubeListBuilder.create().texOffs(0, 49).addBox(-4.5F, -3.5F, -4.5F, 9, 4, 9,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -0.3F, 0.0F,0, 0, 0));
return LayerDefinition.create(mesh,64,64);}
@Override
	public void renderToBuffer(PoseStack matrices,VertexConsumer vertices,int light,int overlay,float r,float g,float b,float a) { bipedBody.render(matrices,vertices,light,overlay,r,g,b,a); }

	@SuppressWarnings("incomplete-switch")
	public void setupAnim(ShadowPersonEntity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		crouching=entityIn.isCrouching(); pose(limbSwing,limbSwingAmount,ageInTicks,netHeadYaw,headPitch,entityIn.getFallFlyingTicks()>4,entityIn.getDeltaMovement().lengthSqr(),entityIn.swingingArm == InteractionHand.OFF_HAND ? entityIn.getMainArm().getOpposite() : entityIn.getMainArm()); }
    public void pose(float limbSwing,float limbSwingAmount,float ageInTicks,float netHeadYaw,float headPitch,boolean flag,double velocitySquared,HumanoidArm attackingArm) {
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
			f = (float)velocitySquared;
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
		this.bipedRightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount / f;
		this.bipedLeftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount / f;
		this.bipedRightLeg.yRot = 0.0F;
		this.bipedLeftLeg.yRot = 0.0F;
		this.bipedRightLeg.zRot = 0.0F;
		this.bipedLeftLeg.zRot = 0.0F;

		if (this.riding) {
			this.bipedRightArm.xRot += -((float) Math.PI / 5F);
			this.bipedLeftArm.xRot += -((float) Math.PI / 5F);
			this.bipedRightLeg.xRot = -1.4137167F;
			this.bipedRightLeg.yRot = ((float) Math.PI / 10F);
			this.bipedRightLeg.zRot = 0.07853982F;
			this.bipedLeftLeg.xRot = -1.4137167F;
			this.bipedLeftLeg.yRot = -((float) Math.PI / 10F);
			this.bipedLeftLeg.zRot = -0.07853982F;
		}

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
			HumanoidArm enumhandside = attackingArm;
			ModelPart modelrenderer = this.getArm(enumhandside);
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

		if (this.crouching) {
			this.bipedBody.xRot = 0.5F;
			this.bipedRightArm.xRot += 0.4F;
			this.bipedLeftArm.xRot += 0.4F;
			this.bipedRightLeg.z = 4.0F;
			this.bipedLeftLeg.z = 4.0F;
			this.bipedRightLeg.y = 9.0F;
			this.bipedLeftLeg.y = 9.0F;
			this.bipedHead.y = 1.0F;
		} else {
			this.bipedBody.xRot = 0.0F;
			this.bipedRightLeg.z = 0.1F;
			this.bipedLeftLeg.z = 0.1F;
			this.bipedRightLeg.y = 12.0F;
			this.bipedLeftLeg.y = 12.0F;
			this.bipedHead.y = 0.0F;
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

		hat.copyFrom(head);
	}

	/**
	 * This is a helper function from Tabula to set the rotation of model parts
	 */
	public void setRotateAngle(ModelPart modelRenderer, float x, float y, float z) {
		modelRenderer.xRot = x;
		modelRenderer.yRot = y;
		modelRenderer.zRot = z;
	}
}

