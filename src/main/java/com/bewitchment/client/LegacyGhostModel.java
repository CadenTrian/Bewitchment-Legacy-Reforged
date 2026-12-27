package com.bewitchment.client;
import com.bewitchment.entity.GhostEntity;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
// Original Tabula ghost geometry by cybercat5555.
public final class LegacyGhostModel extends EntityModel<GhostEntity> {
public final ModelPart skullJaw;
public final ModelPart bodyWisp01;
public final ModelPart bodyWisp02;
public final ModelPart bipedLeftArm;
public final ModelPart bipedHead;
public final ModelPart bipedRightArm;
public final ModelPart bipedBody;
public final ModelPart skull01;
public final ModelPart lArmWisp;
public final ModelPart RArmWisp;
public LegacyGhostModel(){ModelPart root=layer().bakeRoot();
this.skullJaw = root.getChild("skull01").getChild("skullJaw");
this.bodyWisp01 = root.getChild("bipedBody").getChild("bodyWisp01");
this.bodyWisp02 = root.getChild("bipedBody").getChild("bodyWisp01").getChild("bodyWisp02");
this.bipedLeftArm = root.getChild("bipedLeftArm");
this.bipedHead = root.getChild("bipedHead");
this.bipedRightArm = root.getChild("bipedRightArm");
this.bipedBody = root.getChild("bipedBody");
this.skull01 = root.getChild("skull01");
this.lArmWisp = root.getChild("bipedLeftArm").getChild("lArmWisp");
this.RArmWisp = root.getChild("bipedRightArm").getChild("RArmWisp");
}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition bipedLeftArm = root.addOrReplaceChild("bipedLeftArm",CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -2.0F, 4, 13, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(5.0F, 2.0F, -0.0F,-1.3962634015954636F, 0.0F, -0.10000736613927509F));
PartDefinition bipedHead = root.addOrReplaceChild("bipedHead",CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition bipedRightArm = root.addOrReplaceChild("bipedRightArm",CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-3.0F, -2.0F, -2.0F, 4, 13, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F,-1.3962634015954636F, 0.0F, 0.10000736613927509F));
PartDefinition bipedBody = root.addOrReplaceChild("bipedBody",CubeListBuilder.create().texOffs(14, 16).addBox(-4.0F, 0.0F, -2.0F, 8, 8, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0.20943951023931953F, 0.0F, 0.0F));
PartDefinition skull01 = root.addOrReplaceChild("skull01",CubeListBuilder.create().texOffs(34, 0).addBox(-3.5F, -7.5F, -3.0F, 7, 5, 6,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0, 0, 0));
PartDefinition lArmWisp = bipedLeftArm.addOrReplaceChild("lArmWisp",CubeListBuilder.create().texOffs(40, 34).addBox(-1.5F, -4.5F, 0.1F, 3, 11, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(1.0F, 2.7F, 1.7F,0, 0, 0));
PartDefinition RArmWisp = bipedRightArm.addOrReplaceChild("RArmWisp",CubeListBuilder.create().texOffs(40, 34).mirror().addBox(-1.5F, -4.5F, 0.1F, 3, 11, 4,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(-1.0F, 2.7F, 1.7F,0, 0, 0));
PartDefinition skullJaw = skull01.addOrReplaceChild("skullJaw",CubeListBuilder.create().texOffs(19, 30).addBox(-2.5F, -1.0F, -3.5F, 5, 2, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, -1.9F, 0.9F,0.17453292519943295F, 0.0F, 0.0F));
PartDefinition bodyWisp01 = bipedBody.addOrReplaceChild("bodyWisp01",CubeListBuilder.create().texOffs(33, 51).addBox(-4.5F, 0.0F, -2.5F, 9, 6, 5,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 7.7F, 0.0F,0.10471975511965977F, 0.0F, 0.0F));
PartDefinition bodyWisp02 = bodyWisp01.addOrReplaceChild("bodyWisp02",CubeListBuilder.create().texOffs(0, 39).addBox(-5.0F, 0.0F, -3.0F, 10, 9, 6,new CubeDeformation(0.0F)),PartPose.offsetAndRotation(0.0F, 5.8F, 0.1F,0.10471975511965977F, 0.0F, 0.0F));
return LayerDefinition.create(mesh,64,64);}
@Override
	public void renderToBuffer(PoseStack matrices,VertexConsumer vertices,int light,int overlay,float r,float g,float b,float a) {
		this.bipedLeftArm.render(matrices,vertices,light,overlay,r,g,b,a*.25F);
		this.bipedHead.render(matrices,vertices,light,overlay,r,g,b,a*.25F);
		this.bipedRightArm.render(matrices,vertices,light,overlay,r,g,b,a*.25F);
		this.bipedBody.render(matrices,vertices,light,overlay,r,g,b,a*.25F);
		this.skull01.render(matrices,vertices,light,overlay,r,g,b,a*.25F);
	}

	/**
	 * This is a helper function from Tabula to set the rotation of model parts
	 */
	public void setRotateAngle(ModelPart modelRenderer, float x, float y, float z) {
		modelRenderer.xRot = x;
		modelRenderer.yRot = y;
		modelRenderer.zRot = z;
	}
@Override public void setupAnim(GhostEntity entity,float swing,float amount,float age,float yaw,float pitch) {}}

