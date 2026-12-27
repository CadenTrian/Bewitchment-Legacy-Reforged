package com.bewitchment.client.model.block;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.*;
/** Legacy Tabula geometry by cybercat5555, converted to ModelPart. */
public final class ModelHerneIdol extends Model {
private final ModelPart lLeg02;
private final ModelPart lArm02;
private final ModelPart rAntler06;
private final ModelPart rLeg01;
private final ModelPart rAntler01;
private final ModelPart lAntler04;
private final ModelPart rAntler05;
private final ModelPart lAntler03;
private final ModelPart lAntler02;
private final ModelPart snoutb;
private final ModelPart rEar;
private final ModelPart lAntler05;
private final ModelPart rLeg02;
private final ModelPart rArm01;
private final ModelPart lLeg01;
private final ModelPart lAntler01;
private final ModelPart head;
private final ModelPart snoutSlope;
private final ModelPart lAntler06;
private final ModelPart snouta;
private final ModelPart rEarb;
private final ModelPart rAntler04;
private final ModelPart rAntler02;
private final ModelPart lArm01;
private final ModelPart chest;
private final ModelPart spearTip;
private final ModelPart plith;
private final ModelPart lEar;
private final ModelPart rArm02;
private final ModelPart body;
private final ModelPart neck;
private final ModelPart spear;
private final ModelPart rAntler03;
private final ModelPart lEarb;
public ModelHerneIdol(){super(RenderType::entityCutoutNoCull);var root=layer().bakeRoot();
this.plith=root.getChild("plith");
this.body=root.getChild("body");
this.neck=body.getChild("neck");
this.rLeg01=body.getChild("rLeg01");
this.rLeg02=rLeg01.getChild("rLeg02");
this.lLeg01=body.getChild("lLeg01");
this.head=neck.getChild("head");
this.snoutSlope=head.getChild("snoutSlope");
this.snouta=head.getChild("snouta");
this.chest=body.getChild("chest");
this.lEar=head.getChild("lEar");
this.lEarb=lEar.getChild("lEarb");
this.lLeg02=lLeg01.getChild("lLeg02");
this.rAntler01=head.getChild("rAntler01");
this.rAntler05=rAntler01.getChild("rAntler05");
this.snoutb=snouta.getChild("snoutb");
this.rEar=head.getChild("rEar");
this.rArm01=chest.getChild("rArm01");
this.lAntler01=head.getChild("lAntler01");
this.rEarb=rEar.getChild("rEarb");
this.rAntler02=rAntler01.getChild("rAntler02");
this.lArm01=chest.getChild("lArm01");
this.rArm02=rArm01.getChild("rArm02");
this.spear=rArm02.getChild("spear");
this.rAntler03=rAntler02.getChild("rAntler03");
this.lArm02=lArm01.getChild("lArm02");
this.rAntler06=rAntler03.getChild("rAntler06");
this.lAntler02=lAntler01.getChild("lAntler02");
this.lAntler05=lAntler02.getChild("lAntler05");
this.rAntler04=rAntler03.getChild("rAntler04");
this.spearTip=spear.getChild("spearTip");
this.lAntler03=lAntler02.getChild("lAntler03");
this.lAntler06=lAntler03.getChild("lAntler06");
this.lAntler04=lAntler03.getChild("lAntler04");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var plith=root.addOrReplaceChild("plith",CubeListBuilder.create().texOffs(0,0).addBox(-4.0F, -4.1F, -4.0F, 8, 4, 8),PartPose.offsetAndRotation(0.0F, 24.1F, 0.0F,0,0,0));
var body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(27,22).addBox(-2.5F, -2.7F, -0.9F, 5, 5, 3),PartPose.offsetAndRotation(0.0F, 9.2F, 0.4F,0,0,0));
var neck=body.addOrReplaceChild("neck",CubeListBuilder.create().texOffs(47,12).addBox(-2.0F, -2.6F, -1.5F, 4, 3, 3),PartPose.offsetAndRotation(0.0F, -6.1F, 0.6F, 0.0F, 0.5235987755982988F, 0.0F));
var rLeg01=body.addOrReplaceChild("rLeg01",CubeListBuilder.create().texOffs(0,12).mirror().addBox(-1.0F, -0.8F, -1.4F, 2, 6, 3),PartPose.offsetAndRotation(-1.4F, 2.1F, 0.5F, -0.2617993877991494F, 0.13962634015954636F, 0.13962634015954636F));
var rLeg02=rLeg01.addOrReplaceChild("rLeg02",CubeListBuilder.create().texOffs(0,21).mirror().addBox(-1.0F, -1.2F, -1.2F, 2, 8, 2),PartPose.offsetAndRotation(0.0F, 2.9F, 2.5F,0,0,0));
var lLeg01=body.addOrReplaceChild("lLeg01",CubeListBuilder.create().texOffs(0,12).addBox(-1.2F, -0.8F, -1.4F, 2, 6, 3),PartPose.offsetAndRotation(1.6F, 1.9F, 0.5F, -0.5410520681182421F, -0.2617993877991494F, 0.0F));
var head=neck.addOrReplaceChild("head",CubeListBuilder.create().texOffs(40,0).addBox(-2.0F, -4.0F, -2.0F, 4, 4, 4),PartPose.offsetAndRotation(0.01F, -2.0F, 0.0F,0,0,0));
var snoutSlope=head.addOrReplaceChild("snoutSlope",CubeListBuilder.create().texOffs(25,4).addBox(-1.0F, -0.5F, -2.3F, 2, 1, 3),PartPose.offsetAndRotation(0.0F, -2.7F, -1.9F, 0.2792526803190927F, 0.0F, 0.0F));
var snouta=head.addOrReplaceChild("snouta",CubeListBuilder.create().texOffs(25,0).addBox(-0.7F, -1.0F, -1.7F, 2, 2, 2),PartPose.offsetAndRotation(0.0F, -1.1F, -2.3F,0,0,0));
var chest=body.addOrReplaceChild("chest",CubeListBuilder.create().texOffs(19,14).addBox(-3.0F, -3.6F, -2.0F, 6, 4, 4),PartPose.offsetAndRotation(0.0F, -2.8F, 0.6F,0,0,0));
var lEar=head.addOrReplaceChild("lEar",CubeListBuilder.create().texOffs(20,28).addBox(0.0F, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(1.6F, -2.8F, 1.3F, 0.5235987755982988F, -0.08726646259971647F, -0.45378560551852565F));
var lEarb=lEar.addOrReplaceChild("lEarb",CubeListBuilder.create().texOffs(20,28).addBox(0.0F, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lLeg02=lLeg01.addOrReplaceChild("lLeg02",CubeListBuilder.create().texOffs(0,21).addBox(-1.0F, -1.2F, -1.2F, 2, 8, 2),PartPose.offsetAndRotation(-0.2F, 3.2F, 2.3F,0,0,0));
var rAntler01=head.addOrReplaceChild("rAntler01",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-1.3F, -4.0F, -0.4F, -0.6981317007977318F, 0.0F, -0.3665191429188092F));
var rAntler05=rAntler01.addOrReplaceChild("rAntler05",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 1.3962634015954636F, -0.3490658503988659F, 0.0F));
var snoutb=snouta.addOrReplaceChild("snoutb",CubeListBuilder.create().texOffs(34,0).addBox(-1.3F, -1.0F, -1.7F, 1, 2, 2),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rEar=head.addOrReplaceChild("rEar",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2.0F, -0.8F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(-1.6F, -2.8F, 0.0F, 0.5235987755982988F, 0.08726646259971647F, 0.45378560551852565F));
var rArm01=chest.addOrReplaceChild("rArm01",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(-2.9F, -3.0F, 0.3F, -0.20943951023931953F, 0.0F, 0.2617993877991494F));
var lAntler01=head.addOrReplaceChild("lAntler01",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(1.3F, -4.0F, -0.4F, -0.6981317007977318F, 0.0F, 0.3665191429188092F));
var rEarb=rEar.addOrReplaceChild("rEarb",CubeListBuilder.create().texOffs(20,28).mirror().addBox(-2.0F, -0.2F, -0.7F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rAntler02=rAntler01.addOrReplaceChild("rAntler02",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, -0.3141592653589793F, 0.0F, -0.22689280275926282F));
var lArm01=chest.addOrReplaceChild("lArm01",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(2.9F, -3.0F, 0.3F, -0.9948376736367678F, 0.0F, -0.5410520681182421F));
var rArm02=rArm01.addOrReplaceChild("rArm02",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0.0F, 3.9F, 0.0F, -0.7853981633974483F, -0.5410520681182421F, -0.08726646259971647F));
var spear=rArm02.addOrReplaceChild("spear",CubeListBuilder.create().texOffs(27,14).mirror().addBox(-0.5F, -0.5F, -8.6F, 1, 1, 17),PartPose.offsetAndRotation(-0.1F, 3.4F, 0.0F, 0.08726646259971647F, -0.12217304763960307F, -0.6981317007977318F));
var rAntler03=rAntler02.addOrReplaceChild("rAntler03",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.9F, 0.0F, 0.2617993877991494F, 0.0F, 0.3141592653589793F));
var lArm02=lArm01.addOrReplaceChild("lArm02",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0.1F, 4.0F, 0.0F, -1.2217304763960306F, 0.05235987755982988F, 0.08726646259971647F));
var rAntler06=rAntler03.addOrReplaceChild("rAntler06",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -0.3F, 0.0F, 0.9250245035569946F, -0.5235987755982988F, 0.0F));
var lAntler02=lAntler01.addOrReplaceChild("lAntler02",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, -0.3141592653589793F, 0.0F, 0.22689280275926282F));
var lAntler05=lAntler02.addOrReplaceChild("lAntler05",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 1.3962634015954636F, 0.3490658503988659F, 0.0F));
var rAntler04=rAntler03.addOrReplaceChild("rAntler04",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.8F, 0.0F, 0.2617993877991494F, 0.0F, 0.2792526803190927F));
var spearTip=spear.addOrReplaceChild("spearTip",CubeListBuilder.create().texOffs(43,30).mirror().addBox(-0.51F, -0.5F, -0.5F, 1, 1, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 8.2F, 0.7853981633974483F, 0.0F, 0.0F));
var lAntler03=lAntler02.addOrReplaceChild("lAntler03",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.9F, 0.0F, 0.2617993877991494F, 0.0F, -0.3141592653589793F));
var lAntler06=lAntler03.addOrReplaceChild("lAntler06",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -0.3F, 0.0F, 0.9250245035569946F, 0.5235987755982988F, 0.0F));
var lAntler04=lAntler03.addOrReplaceChild("lAntler04",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.8F, 0.0F, 0.2617993877991494F, 0.0F, -0.2792526803190927F));
return LayerDefinition.create(mesh,64,32);}
@Override
	public void renderToBuffer(PoseStack matrix, VertexConsumer buffer, int light, int overlay, float red, float green, float blue, float alpha) {
		this.plith.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.body.render(matrix, buffer, light, overlay, red, green, blue, alpha);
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
