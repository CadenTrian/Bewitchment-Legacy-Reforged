package com.bewitchment.client.model.block;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.*;
/** Legacy Tabula geometry by cybercat5555, converted to ModelPart. */
public final class ModelLilithIdol extends Model {
private final ModelPart rArm02;
private final ModelPart lWing01;
private final ModelPart rLeg01;
private final ModelPart head;
private final ModelPart lHorn02;
private final ModelPart lWing05;
private final ModelPart lHorn01;
private final ModelPart lWing02;
private final ModelPart hair;
private final ModelPart lArm02;
private final ModelPart rHorn03;
private final ModelPart chest;
private final ModelPart bottom;
private final ModelPart lLeg01;
private final ModelPart lArm01;
private final ModelPart body;
private final ModelPart loincloth;
private final ModelPart lHorn03;
private final ModelPart rWing01;
private final ModelPart rWing03;
private final ModelPart plith;
private final ModelPart rHorn02;
private final ModelPart rHorn01;
private final ModelPart rWing04;
private final ModelPart rWing05;
private final ModelPart lWing03;
private final ModelPart bottom2;
private final ModelPart rArm01;
private final ModelPart lWing04;
private final ModelPart rWing02;
private final ModelPart boobs;
public ModelLilithIdol(){super(RenderType::entityCutoutNoCull);var root=layer().bakeRoot();
this.bottom=root.getChild("bottom");
this.lLeg01=bottom.getChild("lLeg01");
this.body=bottom.getChild("body");
this.loincloth=bottom.getChild("loincloth");
this.rWing01=body.getChild("rWing01");
this.plith=root.getChild("plith");
this.bottom2=bottom.getChild("bottom2");
this.rWing02=rWing01.getChild("rWing02");
this.lWing01=body.getChild("lWing01");
this.rLeg01=bottom.getChild("rLeg01");
this.head=body.getChild("head");
this.lHorn01=head.getChild("lHorn01");
this.lWing02=lWing01.getChild("lWing02");
this.hair=head.getChild("hair");
this.chest=body.getChild("chest");
this.lArm01=chest.getChild("lArm01");
this.rWing03=rWing02.getChild("rWing03");
this.rHorn01=head.getChild("rHorn01");
this.rWing04=rWing02.getChild("rWing04");
this.rWing05=rWing02.getChild("rWing05");
this.lWing03=lWing02.getChild("lWing03");
this.rArm01=chest.getChild("rArm01");
this.lWing04=lWing02.getChild("lWing04");
this.boobs=chest.getChild("boobs");
this.rArm02=rArm01.getChild("rArm02");
this.lHorn02=lHorn01.getChild("lHorn02");
this.lWing05=lWing02.getChild("lWing05");
this.lArm02=lArm01.getChild("lArm02");
this.lHorn03=lHorn02.getChild("lHorn03");
this.rHorn02=rHorn01.getChild("rHorn02");
this.rHorn03=rHorn02.getChild("rHorn03");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var bottom=root.addOrReplaceChild("bottom",CubeListBuilder.create().texOffs(0,13).addBox(-2.3F, 0.0F, -1.0F, 4, 3, 3),PartPose.offsetAndRotation(0.0F, 9.8F, -0.7F,0,0,0));
var lLeg01=bottom.addOrReplaceChild("lLeg01",CubeListBuilder.create().texOffs(0,20).addBox(-1.0F, 0.2F, -1.5F, 2, 8, 3),PartPose.offsetAndRotation(1.3F, 2.7F, 0.5F,0,0,0));
var body=bottom.addOrReplaceChild("body",CubeListBuilder.create().texOffs(20,20).addBox(-2.0F, -3.9F, -0.9F, 4, 4, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var loincloth=bottom.addOrReplaceChild("loincloth",CubeListBuilder.create().texOffs(34,8).addBox(-2.0F, 0.0F, -0.5F, 4, 8, 1),PartPose.offsetAndRotation(0.1F, 1.0F, -0.6F, -0.03490658503988659F, 0.0F, 0.0F));
var rWing01=body.addOrReplaceChild("rWing01",CubeListBuilder.create().texOffs(37,9).mirror().addBox(-0.5F, 0.0F, 0.0F, 1, 6, 8),PartPose.offsetAndRotation(-0.3F, -4.1F, 0.0F, 0.7853981633974483F, 0.7853981633974483F, 0.0F));
var plith=root.addOrReplaceChild("plith",CubeListBuilder.create().texOffs(0,0).addBox(-4.0F, -4.1F, -4.0F, 8, 4, 8),PartPose.offsetAndRotation(0.0F, 24.1F, 0.0F,0,0,0));
var bottom2=bottom.addOrReplaceChild("bottom2",CubeListBuilder.create().texOffs(11,20).addBox(1.3F, 0.0F, -1.0F, 1, 3, 3),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rWing02=rWing01.addOrReplaceChild("rWing02",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -1.0F, 1.9F, 1, 7, 1),PartPose.offsetAndRotation(-0.1F, 3.0F, 7.7F, 1.2217304763960306F, 0.0F, 0.0F));
var lWing01=body.addOrReplaceChild("lWing01",CubeListBuilder.create().texOffs(37,9).addBox(-0.5F, 0.0F, 0.0F, 1, 6, 8),PartPose.offsetAndRotation(0.3F, -4.1F, 0.0F, 0.7853981633974483F, -0.7853981633974483F, 0.0F));
var rLeg01=bottom.addOrReplaceChild("rLeg01",CubeListBuilder.create().texOffs(0,20).mirror().addBox(-1.0F, 0.2F, -1.5F, 2, 8, 3),PartPose.offsetAndRotation(-1.3F, 2.7F, 0.5F,0,0,0));
var head=body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(40,0).addBox(-2.0F, -4.0F, -2.0F, 4, 4, 4),PartPose.offsetAndRotation(0.0F, -6.3F, 0.5F,0,0,0));
var lHorn01=head.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(1.6F, -4.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F));
var lWing02=lWing01.addOrReplaceChild("lWing02",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -1.0F, 1.9F, 1, 7, 1),PartPose.offsetAndRotation(0.1F, 3.0F, 7.7F, 1.2217304763960306F, 0.0F, 0.0F));
var hair=head.addOrReplaceChild("hair",CubeListBuilder.create().texOffs(45,24).addBox(-2.0F, -0.5F, -0.2F, 4, 1, 5),PartPose.offsetAndRotation(0.0F, -3.3F, 1.6F, -1.2217304763960306F, 0.0F, 0.0F));
var chest=body.addOrReplaceChild("chest",CubeListBuilder.create().texOffs(19,14).addBox(-2.5F, -2.8F, -1.5F, 5, 3, 3),PartPose.offsetAndRotation(0.0F, -3.5F, 0.5F,0,0,0));
var lArm01=chest.addOrReplaceChild("lArm01",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(2.5F, -2.1F, 0.0F, 0.0F, 0.0F, -0.3490658503988659F));
var rWing03=rWing02.addOrReplaceChild("rWing03",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -0.5F, 0.9F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rHorn01=head.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.6F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-1.6F, -4.0F, 0.0F, 0.0F, 0.0F, -0.5235987755982988F));
var rWing04=rWing02.addOrReplaceChild("rWing04",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -1.0F, -0.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rWing05=rWing02.addOrReplaceChild("rWing05",CubeListBuilder.create().texOffs(37,23).mirror().addBox(-0.5F, -1.5F, -1.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lWing03=lWing02.addOrReplaceChild("lWing03",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -0.5F, 0.9F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rArm01=chest.addOrReplaceChild("rArm01",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -1.0F, 2, 5, 2),PartPose.offsetAndRotation(-2.5F, -2.1F, 0.0F, 0.0F, 0.0F, 0.3490658503988659F));
var lWing04=lWing02.addOrReplaceChild("lWing04",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -1.0F, -0.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var boobs=chest.addOrReplaceChild("boobs",CubeListBuilder.create().texOffs(20,16).addBox(-2.0F, 0.0F, -0.7F, 4, 2, 2),PartPose.offsetAndRotation(0.0F, -2.3F, -0.9F, -0.6981317007977318F, 0.0F, 0.0F));
var rArm02=rArm01.addOrReplaceChild("rArm02",CubeListBuilder.create().texOffs(0,0).addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(-0.1F, 4.4F, 0.0F, 0.0F, 0.0F, 0.2792526803190927F));
var lHorn02=lHorn01.addOrReplaceChild("lHorn02",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.9F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, -0.3490658503988659F));
var lWing05=lWing02.addOrReplaceChild("lWing05",CubeListBuilder.create().texOffs(37,23).addBox(-0.5F, -1.5F, -1.1F, 1, 6, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lArm02=lArm01.addOrReplaceChild("lArm02",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-1.0F, -0.7F, -0.9F, 2, 5, 2),PartPose.offsetAndRotation(0.1F, 4.4F, 0.0F, 0.0F, 0.0F, -0.2792526803190927F));
var lHorn03=lHorn02.addOrReplaceChild("lHorn03",CubeListBuilder.create().texOffs(57,0).addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.2617993877991494F));
var rHorn02=rHorn01.addOrReplaceChild("rHorn02",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.9F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3490658503988659F));
var rHorn03=rHorn02.addOrReplaceChild("rHorn03",CubeListBuilder.create().texOffs(57,0).mirror().addBox(-0.5F, -1.8F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.2617993877991494F));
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
