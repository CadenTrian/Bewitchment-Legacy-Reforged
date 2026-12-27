package com.bewitchment.client;
import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
// Original Tabula geometry and animation by cybercat5555.
public final class LegacyToadModel extends EntityModel<ToadEntity> {
public final ModelPart body;
public final ModelPart leftArm00;
public final ModelPart leftLeg01;
public final ModelPart rightArm00;
public final ModelPart rightHand;
public final ModelPart jaw;
public final ModelPart neck;
public final ModelPart leftLeg00;
public final ModelPart leftHand;
public final ModelPart rightfoot;
public final ModelPart head;
public final ModelPart rightArm01;
public final ModelPart leftArm01;
public final ModelPart leftfoot;
public final ModelPart rightLeg01;
public final ModelPart rightLeg00;
public final ModelPart leftEye;
public final ModelPart rightEye;
public LegacyToadModel(){ModelPart root=layer().bakeRoot();
this.body = root.getChild("body");
this.leftArm00 = root.getChild("body").getChild("leftArm00");
this.leftLeg01 = root.getChild("body").getChild("leftLeg00").getChild("leftLeg01");
this.rightArm00 = root.getChild("body").getChild("rightArm00");
this.rightHand = root.getChild("body").getChild("rightArm00").getChild("rightArm01").getChild("rightHand");
this.jaw = root.getChild("body").getChild("neck").getChild("head").getChild("jaw");
this.neck = root.getChild("body").getChild("neck");
this.leftLeg00 = root.getChild("body").getChild("leftLeg00");
this.leftHand = root.getChild("body").getChild("leftArm00").getChild("leftArm01").getChild("leftHand");
this.rightfoot = root.getChild("body").getChild("rightLeg00").getChild("rightLeg01").getChild("rightfoot");
this.head = root.getChild("body").getChild("neck").getChild("head");
this.rightArm01 = root.getChild("body").getChild("rightArm00").getChild("rightArm01");
this.leftArm01 = root.getChild("body").getChild("leftArm00").getChild("leftArm01");
this.leftfoot = root.getChild("body").getChild("leftLeg00").getChild("leftLeg01").getChild("leftfoot");
this.rightLeg01 = root.getChild("body").getChild("rightLeg00").getChild("rightLeg01");
this.rightLeg00 = root.getChild("body").getChild("rightLeg00");
this.leftEye = root.getChild("body").getChild("neck").getChild("head").getChild("leftEye");
this.rightEye = root.getChild("body").getChild("neck").getChild("head").getChild("rightEye");
}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition body = root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0, 0).addBox(-4, -2.5f, 0, 8, 6, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 17.7f, -1.9f,-0.36f, 0, 0));
PartDefinition leftArm00 = body.addOrReplaceChild("leftArm00",CubeListBuilder.create().texOffs(16, 25).addBox(0, -1, -1, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(3, 0.6f, 1.1f,-0.82f, 0, -0.28f));
PartDefinition rightArm00 = body.addOrReplaceChild("rightArm00",CubeListBuilder.create().texOffs(16, 25).mirror().addBox(-2, -1, -1, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, 0.6f, 1.1f,-0.82f, 0, 0.28f));
PartDefinition neck = body.addOrReplaceChild("neck",CubeListBuilder.create().texOffs(0, 17).addBox(-2.5f, -1.5f, -3, 5, 5, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0.9f, 1.3f,-0.46f, 0, 0));
PartDefinition leftLeg00 = body.addOrReplaceChild("leftLeg00",CubeListBuilder.create().texOffs(22, 16).addBox(0, -1, -1.5f, 2, 5, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(3.3f, -0.8f, 7.5f,-0.49f, 0, -0.17f));
PartDefinition head = neck.addOrReplaceChild("head",CubeListBuilder.create().texOffs(37, 0).addBox(-3, -1.5f, -5.7f, 6, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0.2f, -2.2f,0.87f, 0, 0));
PartDefinition rightArm01 = rightArm00.addOrReplaceChild("rightArm01",CubeListBuilder.create().texOffs(32, 25).mirror().addBox(-1.01f, 0, -1, 2, 5, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-1, -0.1f, 2.8f,0.45f, 0, 0));
PartDefinition leftArm01 = leftArm00.addOrReplaceChild("leftArm01",CubeListBuilder.create().texOffs(32, 25).addBox(-0.99f, 0, -1, 2, 5, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(1, -0.1f, 2.8f,0.45f, 0, 0));
PartDefinition rightLeg00 = body.addOrReplaceChild("rightLeg00",CubeListBuilder.create().texOffs(22, 16).mirror().addBox(-2, -1, -1.5f, 2, 5, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-3.3f, -0.8f, 7.5f,-0.49f, 0, 0.17f));
PartDefinition leftEye = head.addOrReplaceChild("leftEye",CubeListBuilder.create().texOffs(27, 0).addBox(0, -2.1f, -1.5f, 2, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(1.3f, -0.5f, -2.3f,0, 0.18f, 0.14f));
PartDefinition rightEye = head.addOrReplaceChild("rightEye",CubeListBuilder.create().texOffs(27, 0).mirror().addBox(-2, -2.1f, -1.5f, 2, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-1.3f, -0.5f, -2.3f,0, -0.18f, -0.14f));
PartDefinition leftLeg01 = leftLeg00.addOrReplaceChild("leftLeg01",CubeListBuilder.create().texOffs(39, 19).addBox(-1.2f, -1, 0, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(0.9f, 3.6f, -0.2f,0.45f, 0.14f, 0.17f));
PartDefinition rightHand = rightArm01.addOrReplaceChild("rightHand",CubeListBuilder.create().texOffs(3, 27).mirror().addBox(-1.5f, 0, -2.7f, 3, 0, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.1f, 4.5f, -0.3f,0.72f, -0.09f, -0.45f));
PartDefinition jaw = head.addOrReplaceChild("jaw",CubeListBuilder.create().texOffs(37, 10).addBox(-3, 0, -5, 6, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.4f, -0.6f,0, 0, 0));
PartDefinition leftHand = leftArm01.addOrReplaceChild("leftHand",CubeListBuilder.create().texOffs(3, 27).addBox(-1.5f, 0, -2.7f, 3, 0, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(0.1f, 4.5f, -0.3f,0.72f, 0.09f, 0.45f));
PartDefinition leftfoot = leftLeg01.addOrReplaceChild("leftfoot",CubeListBuilder.create().texOffs(49, 25).addBox(-1.2f, -0.5f, -5, 2, 1, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.1f, 0.6f, 4.3f,0.4f, -0.31f, 0));
PartDefinition rightLeg01 = rightLeg00.addOrReplaceChild("rightLeg01",CubeListBuilder.create().texOffs(39, 19).mirror().addBox(-1.2f, -1, 0, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.9f, 3.6f, -0.2f,0.45f, -0.14f, -0.17f));
PartDefinition rightfoot = rightLeg01.addOrReplaceChild("rightfoot",CubeListBuilder.create().texOffs(49, 25).mirror().addBox(-1.2f, -0.5f, -5, 2, 1, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(0.1f, 0.6f, 4.3f,0.4f, 0.31f, 0));
return LayerDefinition.create(mesh,64,32);}
@Override public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float r, float g, float b, float a) { body.render(matrices, vertices, light, overlay, r, g, b, a); }
    @Override public void setupAnim(ToadEntity entity,float swing,float amount,float age,float yaw,float pitch) {
        // Render-only motion, reset per animal without mutating synchronized data.
        float hop=CreatureRules.hop(swing,amount,entity.isInSittingPose());
        body.y=17.7F-hop*3; body.xRot=-.36651914F+hop*.35F;
        leftLeg00.xRot=-.5122541F+hop*1.4F; rightLeg00.xRot=leftLeg00.xRot;
        leftLeg01.xRot=.4537856F-hop; rightLeg01.xRot=leftLeg01.xRot;
        leftfoot.xRot=.418879F+hop; rightfoot.xRot=leftfoot.xRot;
        leftArm00.xRot=-.8159414F-hop*.7F; rightArm00.xRot=leftArm00.xRot;
        leftArm01.xRot=.4537856F+hop*.4F; rightArm01.xRot=leftArm01.xRot;
        leftfoot.yRot=entity.isInSittingPose()?1.0471976F:-.6F; rightfoot.yRot=-leftfoot.yRot;
        jaw.y=.5F+.02F*Mth.sin(age*.1F);
    }
    private void setRotateAngle(ModelPart part,float x,float y,float z) {part.xRot=x;part.yRot=y;part.zRot=z;}
}
