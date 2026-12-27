package com.bewitchment.client.model.block;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.*;
/** Legacy Tabula geometry by cybercat5555, converted to ModelPart. */
public final class ModelLeonardIdol extends Model {
private final ModelPart rArm01;
private final ModelPart head;
private final ModelPart body;
private final ModelPart mHorn02;
private final ModelPart mHorn03;
private final ModelPart rHorn03;
private final ModelPart snoutb;
private final ModelPart rLeg01;
private final ModelPart mHorn01;
private final ModelPart rHorn01;
private final ModelPart lEar;
private final ModelPart lArm02;
private final ModelPart rEar;
private final ModelPart lHorn02;
private final ModelPart rEarb;
private final ModelPart lLeg01;
private final ModelPart lHorn03;
private final ModelPart lEarb;
private final ModelPart snoutSlope;
private final ModelPart rHorn02;
private final ModelPart snouta;
private final ModelPart wand;
private final ModelPart rArm02;
private final ModelPart lArm01;
private final ModelPart lHorn01;
private final ModelPart plith;
public ModelLeonardIdol(){super(RenderType::entityCutoutNoCull);var root=layer().bakeRoot();
this.body=root.getChild("body");
this.rLeg01=body.getChild("rLeg01");
this.lLeg01=body.getChild("lLeg01");
this.lArm01=body.getChild("lArm01");
this.plith=root.getChild("plith");
this.rArm01=body.getChild("rArm01");
this.head=body.getChild("head");
this.mHorn01=head.getChild("mHorn01");
this.rHorn01=head.getChild("rHorn01");
this.lEar=head.getChild("lEar");
this.lArm02=lArm01.getChild("lArm02");
this.rEar=head.getChild("rEar");
this.rEarb=rEar.getChild("rEarb");
this.lEarb=lEar.getChild("lEarb");
this.snoutSlope=head.getChild("snoutSlope");
this.rHorn02=rHorn01.getChild("rHorn02");
this.snouta=head.getChild("snouta");
this.rArm02=rArm01.getChild("rArm02");
this.lHorn01=head.getChild("lHorn01");
this.mHorn02=mHorn01.getChild("mHorn02");
this.mHorn03=mHorn02.getChild("mHorn03");
this.rHorn03=rHorn02.getChild("rHorn03");
this.snoutb=snouta.getChild("snoutb");
this.lHorn02=lHorn01.getChild("lHorn02");
this.lHorn03=lHorn02.getChild("lHorn03");
this.wand=rArm02.getChild("wand");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(11,12).addBox(-2.5F, -6, -0.9F, 5, 8, 3),PartPose.offsetAndRotation(0, 11.1F, -0.6F,0,0,0));
var rLeg01=body.addOrReplaceChild("rLeg01",CubeListBuilder.create().texOffs(0,12).mirror().addBox(-1, -0.8F, -1.4F, 2, 8, 3),PartPose.offsetAndRotation(-1.4F, 2.7F, 0.5F,0,0,0));
var lLeg01=body.addOrReplaceChild("lLeg01",CubeListBuilder.create().texOffs(0,12).addBox(-1.2F, -0.8F, -1.4F, 2, 8, 3),PartPose.offsetAndRotation(1.6F, 2.7F, 0.5F,0,0,0));
var lArm01=body.addOrReplaceChild("lArm01",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1, -0.7F, -1, 2, 5, 2),PartPose.offsetAndRotation(2.9F, -5.6F, 0.6F, 0, 0, -0.5235987755982988F));
var plith=root.addOrReplaceChild("plith",CubeListBuilder.create().texOffs(0,0).addBox(-4, -4.1F, -4, 8, 4, 8),PartPose.offsetAndRotation(0, 24.1F, 0,0,0,0));
var rArm01=body.addOrReplaceChild("rArm01",CubeListBuilder.create().texOffs(0,0).addBox(-1, -0.7F, -1, 2, 5, 2),PartPose.offsetAndRotation(-2.9F, -5.6F, 0.6F, 0, 0, 0.6108652381980153F));
var head=body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,23).addBox(-2, -4, -2, 4, 4, 4),PartPose.offsetAndRotation(0, -5.8F, 0.5F, 0, 0.5235987755982988F, 0));
var mHorn01=head.addOrReplaceChild("mHorn01",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -3.9F, 0, -0.9599310885968813F, 0, 0));
var rHorn01=head.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(27,15).mirror().addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-1.6F, -4, -0.4F, -0.6981317007977318F, 0, -0.5235987755982988F));
var lEar=head.addOrReplaceChild("lEar",CubeListBuilder.create().texOffs(20,28).addBox(0, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(1.9F, -2.8F, 0, 0.7853981633974483F, 0.13962634015954636F, 0.2617993877991494F));
var lArm02=lArm01.addOrReplaceChild("lArm02",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0.1F, 4, 0, 0, 0, 1.3962634015954636F));
var rEar=head.addOrReplaceChild("rEar",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(-1.9F, -2.8F, 0, 0.7853981633974483F, -0.13962634015954636F, -0.2617993877991494F));
var rEarb=rEar.addOrReplaceChild("rEarb",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0, 0, 0,0,0,0));
var lEarb=lEar.addOrReplaceChild("lEarb",CubeListBuilder.create().texOffs(20,28).addBox(0, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0, 0, 0,0,0,0));
var snoutSlope=head.addOrReplaceChild("snoutSlope",CubeListBuilder.create().texOffs(24,12).addBox(-1, -0.5F, -2, 2, 1, 2),PartPose.offsetAndRotation(0, -2.7F, -1.8F, 0.5235987755982988F, 0, 0));
var rHorn02=rHorn01.addOrReplaceChild("rHorn02",CubeListBuilder.create().texOffs(27,15).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.5F, 0, -0.3141592653589793F, 0, 0));
var snouta=head.addOrReplaceChild("snouta",CubeListBuilder.create().texOffs(24,0).addBox(-0.7F, -1, -1.7F, 2, 2, 2),PartPose.offsetAndRotation(0, -1.1F, -1.8F,0,0,0));
var rArm02=rArm01.addOrReplaceChild("rArm02",CubeListBuilder.create().texOffs(0,0).addBox(-1, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0, 3.6F, 0, 0, 0, 1.3962634015954636F));
var lHorn01=head.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(1.6F, -4, -0.4F, -0.6981317007977318F, 0, 0.5235987755982988F));
var mHorn02=mHorn01.addOrReplaceChild("mHorn02",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.5F, 0, -0.3141592653589793F, 0, 0));
var mHorn03=mHorn02.addOrReplaceChild("mHorn03",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.9F, 0, 0.2617993877991494F, 0, 0));
var rHorn03=rHorn02.addOrReplaceChild("rHorn03",CubeListBuilder.create().texOffs(27,15).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.9F, 0, 0.2617993877991494F, 0, 0));
var snoutb=snouta.addOrReplaceChild("snoutb",CubeListBuilder.create().texOffs(25,4).addBox(-1.3F, -1, -1.7F, 1, 2, 2),PartPose.offsetAndRotation(0, 0, 0,0,0,0));
var lHorn02=lHorn01.addOrReplaceChild("lHorn02",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.5F, 0, -0.3141592653589793F, 0, 0));
var lHorn03=lHorn02.addOrReplaceChild("lHorn03",CubeListBuilder.create().texOffs(27,15).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0, -1.9F, 0, 0.2617993877991494F, 0, 0));
var wand=rArm02.addOrReplaceChild("wand",CubeListBuilder.create().texOffs(12,24).mirror().addBox(-4.2F, -0.5F, -0.5F, 9, 1, 1),PartPose.offsetAndRotation(-0.1F, 3.7F, 0, 0, 0, -0.7853981633974483F));
return LayerDefinition.create(mesh,32,32);}
@Override
	public void renderToBuffer(PoseStack matrix, VertexConsumer buffer, int light, int overlay, float red, float green, float blue, float alpha) {
		this.body.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.plith.render(matrix, buffer, light, overlay, red, green, blue, alpha);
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
