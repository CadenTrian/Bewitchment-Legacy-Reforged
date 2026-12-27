package com.bewitchment.client.model.block;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.*;
/** Legacy Tabula geometry by cybercat5555, converted to ModelPart. */
public final class ModelBaphometIdol extends Model {
private final ModelPart snoutb;
private final ModelPart rWing01;
private final ModelPart torch01;
private final ModelPart lWing04;
private final ModelPart lWing02;
private final ModelPart rEarb;
private final ModelPart rLeg01;
private final ModelPart rArm02;
private final ModelPart boobs;
private final ModelPart lEarb;
private final ModelPart lLeg01;
private final ModelPart lWing01;
private final ModelPart bottom;
private final ModelPart rWing04;
private final ModelPart lArm02;
private final ModelPart lHorn02;
private final ModelPart rArm01;
private final ModelPart rHorn03;
private final ModelPart lHorn03;
private final ModelPart chest;
private final ModelPart lWing03;
private final ModelPart rWing02;
private final ModelPart lHorn01;
private final ModelPart plith;
private final ModelPart head;
private final ModelPart lArm01;
private final ModelPart rHorn01;
private final ModelPart rEar;
private final ModelPart rLeg02;
private final ModelPart lLeg02;
private final ModelPart lEar;
private final ModelPart snouta;
private final ModelPart body;
private final ModelPart rHorn02;
private final ModelPart rWing03;
private final ModelPart snoutSlope;
public ModelBaphometIdol(){super(RenderType::entityCutoutNoCull);var root=layer().bakeRoot();
this.bottom=root.getChild("bottom");
this.plith=root.getChild("plith");
this.body=bottom.getChild("body");
this.rWing01=body.getChild("rWing01");
this.rLeg01=bottom.getChild("rLeg01");
this.lLeg01=bottom.getChild("lLeg01");
this.lWing01=body.getChild("lWing01");
this.chest=body.getChild("chest");
this.rWing02=rWing01.getChild("rWing02");
this.head=body.getChild("head");
this.lArm01=chest.getChild("lArm01");
this.rHorn01=head.getChild("rHorn01");
this.rEar=head.getChild("rEar");
this.rLeg02=rLeg01.getChild("rLeg02");
this.lLeg02=lLeg01.getChild("lLeg02");
this.lEar=head.getChild("lEar");
this.snouta=head.getChild("snouta");
this.rHorn02=rHorn01.getChild("rHorn02");
this.rWing03=rWing02.getChild("rWing03");
this.snoutSlope=head.getChild("snoutSlope");
this.snoutb=snouta.getChild("snoutb");
this.torch01=head.getChild("torch01");
this.lWing02=lWing01.getChild("lWing02");
this.rEarb=rEar.getChild("rEarb");
this.boobs=chest.getChild("boobs");
this.lEarb=lEar.getChild("lEarb");
this.rWing04=rWing02.getChild("rWing04");
this.lArm02=lArm01.getChild("lArm02");
this.rArm01=chest.getChild("rArm01");
this.rHorn03=rHorn02.getChild("rHorn03");
this.lWing03=lWing02.getChild("lWing03");
this.lHorn01=head.getChild("lHorn01");
this.lWing04=lWing02.getChild("lWing04");
this.rArm02=rArm01.getChild("rArm02");
this.lHorn02=lHorn01.getChild("lHorn02");
this.lHorn03=lHorn02.getChild("lHorn03");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var bottom=root.addOrReplaceChild("bottom",CubeListBuilder.create().texOffs(0,13).addBox(-2.5F, 0.0F, -1.5F, 5, 3, 4),PartPose.offsetAndRotation(0.0F, 17.5F, 0.7F,0,0,0));
var plith=root.addOrReplaceChild("plith",CubeListBuilder.create().texOffs(0,0).addBox(-4.0F, -4.1F, -4.0F, 8, 4, 8),PartPose.offsetAndRotation(0.0F, 24.1F, 0.0F,0,0,0));
var body=bottom.addOrReplaceChild("body",CubeListBuilder.create().texOffs(20,20).addBox(-2.0F, -3.9F, -0.9F, 4, 4, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rWing01=body.addOrReplaceChild("rWing01",CubeListBuilder.create().texOffs(37,9).mirror().addBox(-0.5F, 0.0F, 0.0F, 1, 6, 8),PartPose.offsetAndRotation(-0.3F, -4.1F, 0.0F, 0.7853981633974483F, 0.6981317007977318F, 0.0F));
var rLeg01=bottom.addOrReplaceChild("rLeg01",CubeListBuilder.create().texOffs(0,20).mirror().addBox(-3.8F, -1.0F, -1.2F, 5, 2, 2),PartPose.offsetAndRotation(-2.3F, 1.8F, -0.2F, 0.0F, -1.0471975511965976F, 0.0F));
var lLeg01=bottom.addOrReplaceChild("lLeg01",CubeListBuilder.create().texOffs(0,20).addBox(-1.2F, -1.0F, -1.2F, 5, 2, 2),PartPose.offsetAndRotation(2.3F, 1.8F, -0.2F, 0.0F, 1.0471975511965976F, 0.0F));
var lWing01=body.addOrReplaceChild("lWing01",CubeListBuilder.create().texOffs(37,9).addBox(-0.5F, 0.0F, 0.0F, 1, 6, 8),PartPose.offsetAndRotation(0.3F, -4.1F, 0.0F, 0.7853981633974483F, -0.6981317007977318F, 0.0F));
var chest=body.addOrReplaceChild("chest",CubeListBuilder.create().texOffs(19,14).addBox(-2.5F, -2.8F, -1.5F, 5, 3, 3),PartPose.offsetAndRotation(0.0F, -3.5F, 0.5F,0,0,0));
var rWing02=rWing01.addOrReplaceChild("rWing02",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -1.0F, 1.9F, 1, 7, 1),PartPose.offsetAndRotation(-0.1F, 5.3F, 4.9F,0,0,0));
var head=body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(40,0).addBox(-2.0F, -4.0F, -2.0F, 4, 4, 4),PartPose.offsetAndRotation(0.0F, -6.3F, 0.5F,0,0,0));
var lArm01=chest.addOrReplaceChild("lArm01",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(2.5F, -2.1F, 0.0F, 0.0F, 0.0F, -0.3490658503988659F));
var rHorn01=head.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-1.6F, -4.0F, 0.0F, 0.0F, 0.0F, -0.5235987755982988F));
var rEar=head.addOrReplaceChild("rEar",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2.0F, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(-1.9F, -2.8F, 0.0F, 0.7853981633974483F, -0.13962634015954636F, -0.2617993877991494F));
var rLeg02=rLeg01.addOrReplaceChild("rLeg02",CubeListBuilder.create().texOffs(0,24).mirror().addBox(-0.7F, -0.7F, -4.9F, 1, 2, 5),PartPose.offsetAndRotation(-3.3F, 0.1F, -0.4F, 0.05235987755982988F, -0.3141592653589793F, 0.0F));
var lLeg02=lLeg01.addOrReplaceChild("lLeg02",CubeListBuilder.create().texOffs(0,24).addBox(-0.2F, -0.7F, -4.9F, 1, 2, 5),PartPose.offsetAndRotation(2.9F, 0.1F, -0.4F, -0.05235987755982988F, 0.13962634015954636F, 0.0F));
var lEar=head.addOrReplaceChild("lEar",CubeListBuilder.create().texOffs(20,28).addBox(0.0F, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(1.9F, -2.8F, 0.0F, 0.7853981633974483F, 0.13962634015954636F, 0.2617993877991494F));
var snouta=head.addOrReplaceChild("snouta",CubeListBuilder.create().texOffs(25,0).addBox(-0.7F, -1.0F, -1.7F, 2, 2, 2),PartPose.offsetAndRotation(0.0F, -1.1F, -1.8F,0,0,0));
var rHorn02=rHorn01.addOrReplaceChild("rHorn02",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -2.8F, -0.5F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, -0.5235987755982988F));
var rWing03=rWing02.addOrReplaceChild("rWing03",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -0.5F, 0.9F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var snoutSlope=head.addOrReplaceChild("snoutSlope",CubeListBuilder.create().texOffs(25,4).addBox(-1.0F, -0.5F, -2.0F, 2, 1, 2),PartPose.offsetAndRotation(0.0F, -2.7F, -1.8F, 0.5235987755982988F, 0.0F, 0.0F));
var snoutb=snouta.addOrReplaceChild("snoutb",CubeListBuilder.create().texOffs(34,0).addBox(-1.3F, -1.0F, -1.7F, 1, 2, 2),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var torch01=head.addOrReplaceChild("torch01",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -3.7F, -0.5F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F,0,0,0));
var lWing02=lWing01.addOrReplaceChild("lWing02",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -1.0F, 1.9F, 1, 7, 1),PartPose.offsetAndRotation(0.1F, 5.3F, 4.9F,0,0,0));
var rEarb=rEar.addOrReplaceChild("rEarb",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2.0F, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var boobs=chest.addOrReplaceChild("boobs",CubeListBuilder.create().texOffs(20,16).addBox(-2.0F, 0.0F, -0.7F, 4, 2, 2),PartPose.offsetAndRotation(0.0F, -2.3F, -0.9F, -0.6981317007977318F, 0.0F, 0.0F));
var lEarb=lEar.addOrReplaceChild("lEarb",CubeListBuilder.create().texOffs(20,28).addBox(0.0F, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rWing04=rWing02.addOrReplaceChild("rWing04",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -1.0F, -0.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lArm02=lArm01.addOrReplaceChild("lArm02",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0.1F, 4.4F, 0.0F, 0.0F, 0.0F, -0.17453292519943295F));
var rArm01=chest.addOrReplaceChild("rArm01",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(-2.5F, -2.1F, 0.0F, 0.0F, 0.0F, 0.6108652381980153F));
var rHorn03=rHorn02.addOrReplaceChild("rHorn03",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.0F, 0.0F, 0.17453292519943295F));
var lWing03=lWing02.addOrReplaceChild("lWing03",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -0.5F, 0.9F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn01=head.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(1.6F, -4.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F));
var lWing04=lWing02.addOrReplaceChild("lWing04",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -1.0F, -0.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rArm02=rArm01.addOrReplaceChild("rArm02",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(-0.3F, 3.3F, 0.0F, 0.0F, 0.0F, 1.7453292519943295F));
var lHorn02=lHorn01.addOrReplaceChild("lHorn02",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -2.8F, -0.5F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F));
var lHorn03=lHorn02.addOrReplaceChild("lHorn03",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.0F, 0.0F, -0.17453292519943295F));
return LayerDefinition.create(mesh,64,32);}
@Override
	public void renderToBuffer(PoseStack matrix, VertexConsumer buffer, int light, int overlay, float red, float green, float blue, float alpha) {
		this.bottom.render(matrix, buffer, light, overlay, red, green, blue, alpha);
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

