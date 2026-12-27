package com.bewitchment.client;
import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
// Original Tabula geometry and animation by cybercat5555.
public final class LegacySnakeModel extends EntityModel<SnakeEntity> {
public final ModelPart tail00b;
public final ModelPart neck00b;
public final ModelPart body;
public final ModelPart tail02;
public final ModelPart upperJaw;
public final ModelPart tail04;
public final ModelPart eyes;
public final ModelPart leftUpperJaw;
public final ModelPart rightUpperJaw;
public final ModelPart tail02b;
public final ModelPart tail00;
public final ModelPart neck01;
public final ModelPart tongue;
public final ModelPart neck00;
public final ModelPart tail01;
public final ModelPart rightfang;
public final ModelPart tail03;
public final ModelPart head;
public final ModelPart lowerJaw;
public final ModelPart leftfang;
public LegacySnakeModel(){ModelPart root=layer().bakeRoot();
this.tail00b = root.getChild("body").getChild("tail00").getChild("tail00b");
this.neck00b = root.getChild("body").getChild("neck00").getChild("neck00b");
this.body = root.getChild("body");
this.tail02 = root.getChild("body").getChild("tail00").getChild("tail01").getChild("tail02");
this.upperJaw = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("upperJaw");
this.tail04 = root.getChild("body").getChild("tail00").getChild("tail01").getChild("tail02").getChild("tail03").getChild("tail04");
this.eyes = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("eyes");
this.leftUpperJaw = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("leftUpperJaw");
this.rightUpperJaw = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("rightUpperJaw");
this.tail02b = root.getChild("body").getChild("tail00").getChild("tail01").getChild("tail02").getChild("tail02b");
this.tail00 = root.getChild("body").getChild("tail00");
this.neck01 = root.getChild("body").getChild("neck00").getChild("neck01");
this.tongue = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("tongue");
this.neck00 = root.getChild("body").getChild("neck00");
this.tail01 = root.getChild("body").getChild("tail00").getChild("tail01");
this.rightfang = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("upperJaw").getChild("rightfang");
this.tail03 = root.getChild("body").getChild("tail00").getChild("tail01").getChild("tail02").getChild("tail03");
this.head = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head");
this.lowerJaw = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("lowerJaw");
this.leftfang = root.getChild("body").getChild("neck00").getChild("neck01").getChild("head").getChild("upperJaw").getChild("leftfang");
}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition body = root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0, 31).addBox(-2.5f, -1.8f, -0.4f, 5, 4, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 22.5f, -3.4f,0, 0, 0));
PartDefinition tail00 = body.addOrReplaceChild("tail00",CubeListBuilder.create().texOffs(27, 22).addBox(-0.7f, -1.5f, 0.6f, 3, 3, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 6.7f,0, 0, 0));
PartDefinition neck00 = body.addOrReplaceChild("neck00",CubeListBuilder.create().texOffs(27, 33).addBox(-0.7f, -1.49f, -8, 3, 3, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, -0.2f,0, 0, 0));
PartDefinition tail01 = tail00.addOrReplaceChild("tail01",CubeListBuilder.create().texOffs(0, 45).addBox(-2, -1.49f, -0.5f, 4, 3, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 7.4f,0, 0, 0));
PartDefinition tail00b = tail00.addOrReplaceChild("tail00b",CubeListBuilder.create().texOffs(46, 18).addBox(-2.3f, -1.5f, 0.5f, 2, 3, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 0,0, 0, 0));
PartDefinition neck00b = neck00.addOrReplaceChild("neck00b",CubeListBuilder.create().texOffs(43, 28).addBox(-2.3f, -1.49f, -8, 2, 3, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 0,0, 0, 0));
PartDefinition tail02 = tail01.addOrReplaceChild("tail02",CubeListBuilder.create().texOffs(23, 45).addBox(-1.5f, -1.1f, -1, 3, 2, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 5.9f,0, 0, 0));
PartDefinition tail02b = tail02.addOrReplaceChild("tail02b",CubeListBuilder.create().texOffs(22, 55).addBox(-1.5f, 0, -1, 3, 1, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.5f, 0,0, 0, 0));
PartDefinition neck01 = neck00.addOrReplaceChild("neck01",CubeListBuilder.create().texOffs(0, 45).addBox(-2, -1.5f, -6, 4, 3, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, -8.6f,0, 0, 0));
PartDefinition tail03 = tail02.addOrReplaceChild("tail03",CubeListBuilder.create().texOffs(41, 40).addBox(-1, -1, -1, 2, 2, 9,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.5f, 5.8f,0, 0, 0));
PartDefinition head = neck01.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0, 22).addBox(-2.5f, -2.4f, -3, 5, 3, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.8f, -5.9f,0, 0, 0));
PartDefinition lowerJaw = head.addOrReplaceChild("lowerJaw",CubeListBuilder.create().texOffs(0, 8).addBox(-1.5f, -0.5f, -5, 3, 1, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.1f, -2,0, 0, 0));
PartDefinition upperJaw = head.addOrReplaceChild("upperJaw",CubeListBuilder.create().texOffs(0, 0).addBox(-1.5f, -1.1f, -4.4f, 3, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -1.3f, -2.8f,0.09f, 0, 0));
PartDefinition tail04 = tail03.addOrReplaceChild("tail04",CubeListBuilder.create().texOffs(43, 54).addBox(-0.5f, -0.5f, -0.6f, 1, 1, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.5f, 7.8f,0, 0, 0));
PartDefinition eyes = head.addOrReplaceChild("eyes",CubeListBuilder.create().texOffs(40, 0).addBox(-2, -0.5f, -0.5f, 4, 1, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -2, -3.9f,0, 0, 0));
PartDefinition leftUpperJaw = head.addOrReplaceChild("leftUpperJaw",CubeListBuilder.create().texOffs(17, 0).addBox(-0.5f, -1, -3.7f, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(0.9f, -0.9f, -3,0, 0.19f, 0));
PartDefinition rightUpperJaw = head.addOrReplaceChild("rightUpperJaw",CubeListBuilder.create().texOffs(17, 0).mirror().addBox(-0.5f, -1, -4.07f, 2, 2, 5,new CubeDeformation(0)),PartPose.offsetAndRotation(-1.9f, -0.9f, -3,0, -0.19f, 0));
PartDefinition tongue = head.addOrReplaceChild("tongue",CubeListBuilder.create().texOffs(25, 0).addBox(-1.5f, 0, -5, 3, 0, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0.4f, -2,0, 0, 0));
PartDefinition rightfang = upperJaw.addOrReplaceChild("rightfang",CubeListBuilder.create().texOffs(0, 0).addBox(0, 0, -0.5f, 0, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(-1.4f, -0.5f, -3.6f,0, 0, 0));
PartDefinition leftfang = upperJaw.addOrReplaceChild("leftfang",CubeListBuilder.create().texOffs(0, 0).addBox(0, 0, -0.5f, 0, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(1.4f, -0.5f, -3.6f,0, 0, 0));
return LayerDefinition.create(mesh,64,64);}
@Override public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float r, float g, float b, float a) { body.render(matrices, vertices, light, overlay, r, g, b, a); }
    @Override public void setupAnim(SnakeEntity entity,float swing,float amount,float age,float yaw,float pitch) {
        pose(age,yaw,pitch,SnakeRules.sway((float)(entity.getDeltaMovement().x+entity.getDeltaMovement().z)*20),entity.isInSittingPose(),entity.hissTime()<=60);
    }
    public void pose(float age,float yaw,float pitch,float motion,boolean sitting,boolean hissing) {
        float time=age*.4F,angle=SnakeRules.sway(motion);
        neck00.yRot=.2617994F+angle*Mth.sin(time-1);
        neck01.yRot=-.2617994F+angle*Mth.sin(time+1);
        neck00.xRot=pitch*((float)Math.PI/180);neck01.xRot=0;
        body.yRot=angle*Mth.sin(time+10)+yaw*((float)Math.PI/180);
        tail00.yRot=.2617994F+angle*Mth.sin(time);
        tail01.yRot=.2617994F+angle*Mth.sin(time+2);
        tail02.yRot=-.5235988F+angle*Mth.sin(time+3);
        tail03.yRot=-.2617994F+angle*Mth.sin(time+1);
        tail04.yRot=.6981317F+angle*Mth.sin(time);
        head.xRot=0;head.yRot=0;head.zRot=0;
        tongue.z=hissing?-6.48F:-2;body.z=hissing?1.08F:-3.4F;
        if(sitting){
            neck00.yRot=-.09110619F;neck01.yRot=-1.2747885F;neck01.xRot=-.27314404F;
            body.yRot=1.0939724F;tail00.yRot=.95609134F;tail01.yRot=1.2747885F;
            tail02.yRot=.8196066F;tail03.yRot=1.548107F;tail04.yRot=1.5934856F;
            head.xRot=.13665928F;head.yRot=-.7740535F;head.zRot=-.18203784F;
        }
    }
    private void setRotateAngle(ModelPart part,float x,float y,float z) {part.xRot=x;part.yRot=y;part.zRot=z;}
}
