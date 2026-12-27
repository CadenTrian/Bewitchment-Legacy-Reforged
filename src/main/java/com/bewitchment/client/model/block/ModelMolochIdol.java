package com.bewitchment.client.model.block;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.*;
/** Legacy Tabula geometry by cybercat5555, converted to ModelPart. */
public final class ModelMolochIdol extends Model {
private final ModelPart rHorn0;
private final ModelPart plinth;
private final ModelPart rArm1;
private final ModelPart lArm0;
private final ModelPart lHorn1;
private final ModelPart snout1;
private final ModelPart lHorn0;
private final ModelPart rArm0;
private final ModelPart ear1;
private final ModelPart pedestal;
private final ModelPart snout2;
private final ModelPart belly;
private final ModelPart lArm1;
private final ModelPart torso;
private final ModelPart rHorn1;
private final ModelPart rLeg0;
private final ModelPart ear2;
private final ModelPart lLeg0;
private final ModelPart ass;
private final ModelPart head;
public ModelMolochIdol(){super(RenderType::entityCutoutNoCull);var root=layer().bakeRoot();
this.rHorn0=root.getChild("rHorn0");
this.plinth=root.getChild("plinth");
this.rArm1=root.getChild("rArm1");
this.lArm0=root.getChild("lArm0");
this.lHorn1=root.getChild("lHorn1");
this.snout1=root.getChild("snout1");
this.lHorn0=root.getChild("lHorn0");
this.rArm0=root.getChild("rArm0");
this.ear1=root.getChild("ear1");
this.pedestal=root.getChild("pedestal");
this.snout2=root.getChild("snout2");
this.belly=root.getChild("belly");
this.lArm1=root.getChild("lArm1");
this.torso=root.getChild("torso");
this.rHorn1=root.getChild("rHorn1");
this.rLeg0=root.getChild("rLeg0");
this.ear2=root.getChild("ear2");
this.lLeg0=root.getChild("lLeg0");
this.ass=root.getChild("ass");
this.head=root.getChild("head");
} public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var rHorn0=root.addOrReplaceChild("rHorn0",CubeListBuilder.create().texOffs(13,22).addBox(6.6F, -10.5F, 2.5F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.2617993877991494F, -0.5235987755982988F));
var plinth=root.addOrReplaceChild("plinth",CubeListBuilder.create().texOffs(0,43).addBox(-3.8F, -4.0F, -4.1F, 8, 4, 8),PartPose.offsetAndRotation(0.0F, 24.1F, 0.0F,0,0,0));
var rArm1=root.addOrReplaceChild("rArm1",CubeListBuilder.create().texOffs(40,20).addBox(2.31F, -5.1F, -5.3F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.7438593271999832F, 0.0F, 0.0F));
var lArm0=root.addOrReplaceChild("lArm0",CubeListBuilder.create().texOffs(40,11).mirror().addBox(-2.71F, -9.6F, -2.0F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.20245819323134223F, 0.0F, 0.0F));
var lHorn1=root.addOrReplaceChild("lHorn1",CubeListBuilder.create().texOffs(13,22).addBox(-5.3F, -10.7F, 7.1F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, -1.0471975511965976F, 0.5235987755982988F));
var snout1=root.addOrReplaceChild("snout1",CubeListBuilder.create().texOffs(34,43).addBox(-0.6F, -12.65F, 0.3F, 2, 1, 3),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.3490658503988659F, 0.0F, 0.0F));
var lHorn0=root.addOrReplaceChild("lHorn0",CubeListBuilder.create().texOffs(13,22).mirror().addBox(-8.1F, -10.7F, 2.35F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, -0.2617993877991494F, 0.5235987755982988F));
var rArm0=root.addOrReplaceChild("rArm0",CubeListBuilder.create().texOffs(40,11).addBox(2.31F, -9.6F, -2.0F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.20245819323134223F, 0.0F, 0.0F));
var ear1=root.addOrReplaceChild("ear1",CubeListBuilder.create().texOffs(28,26).addBox(1.9F, -12.0F, -0.1F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.10995574287564275F, -0.02617993877991494F));
var pedestal=root.addOrReplaceChild("pedestal",CubeListBuilder.create().texOffs(4,31).addBox(-2.7F, -6.0F, -3.2F, 6, 5, 6),PartPose.offsetAndRotation(0.0F, 21.1F, 0.0F,0,0,0));
var snout2=root.addOrReplaceChild("snout2",CubeListBuilder.create().texOffs(34,50).addBox(-0.61F, -11.95F, -3.55F, 2, 2, 3),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var belly=root.addOrReplaceChild("belly",CubeListBuilder.create().texOffs(27,9).addBox(-1.6F, -7.5F, -2.3F, 4, 2, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var lArm1=root.addOrReplaceChild("lArm1",CubeListBuilder.create().texOffs(40,20).mirror().addBox(-2.71F, -5.1F, -5.3F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.7438593271999832F, 0.0F, 0.0F));
var torso=root.addOrReplaceChild("torso",CubeListBuilder.create().texOffs(0,0).addBox(-2.2F, -9.9F, -1.3F, 5, 5, 3),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var rHorn1=root.addOrReplaceChild("rHorn1",CubeListBuilder.create().texOffs(13,22).addBox(3.6F, -10.5F, 7.6F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 1.0471975511965976F, -0.5235987755982988F));
var rLeg0=root.addOrReplaceChild("rLeg0",CubeListBuilder.create().texOffs(0,20).addBox(1.4F, -4.8F, -4.3F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var ear2=root.addOrReplaceChild("ear2",CubeListBuilder.create().texOffs(28,26).mirror().addBox(-3.1F, -12.0F, -0.3F, 2, 1, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, -0.10995574287564275F, 0.02617993877991494F));
var lLeg0=root.addOrReplaceChild("lLeg0",CubeListBuilder.create().texOffs(0,20).mirror().addBox(-1.6F, -4.7F, -4.3F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var ass=root.addOrReplaceChild("ass",CubeListBuilder.create().texOffs(0,11).addBox(-1.6F, -5.7F, -4.31F, 4, 1, 6),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
var head=root.addOrReplaceChild("head",CubeListBuilder.create().texOffs(34,34).addBox(-1.1F, -12.9F, -1.3F, 3, 3, 3),PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F,0,0,0));
return LayerDefinition.create(mesh,64,64);}
@Override
	public void renderToBuffer(PoseStack matrix, VertexConsumer buffer, int light, int overlay, float red, float green, float blue, float alpha) {
		this.rHorn0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.plinth.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.rArm1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.lArm0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.lHorn1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.snout1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.lHorn0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.rArm0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.ear1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.pedestal.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.snout2.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.belly.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.lArm1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.torso.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.rHorn1.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.rLeg0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.ear2.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.lLeg0.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.ass.render(matrix, buffer, light, overlay, red, green, blue, alpha);
		this.head.render(matrix, buffer, light, overlay, red, green, blue, alpha);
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

