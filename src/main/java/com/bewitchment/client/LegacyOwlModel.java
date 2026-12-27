package com.bewitchment.client;
import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
// Original Tabula bird geometry and animation by cybercat5555.
public final class LegacyOwlModel extends EntityModel<OwlEntity> {
public final ModelPart rightWing02;
public final ModelPart leftWing02b;
public final ModelPart leftWing00b;
public final ModelPart leftWing01c;
public final ModelPart rightWing02b;
public final ModelPart rightWing01c;
public final ModelPart fluff;
public final ModelPart leftWing00;
public final ModelPart rightWing01b;
public final ModelPart leftEar;
public final ModelPart body;
public final ModelPart rightTail;
public final ModelPart leftWing02;
public final ModelPart leftTalon02;
public final ModelPart leftTalon03;
public final ModelPart rightWing00b;
public final ModelPart leftWing01;
public final ModelPart head;
public final ModelPart rightTalon03;
public final ModelPart leftWing00c;
public final ModelPart rightTalon02;
public final ModelPart leftWing02c;
public final ModelPart leftTalon01;
public final ModelPart leftfoot;
public final ModelPart beak;
public final ModelPart leftTail;
public final ModelPart rightEar;
public final ModelPart rightWing00;
public final ModelPart leftTalon00;
public final ModelPart rightWing02c;
public final ModelPart rightTalon00;
public final ModelPart leftWing01b;
public final ModelPart rightWing01;
public final ModelPart rightfoot;
public final ModelPart middleTail;
public final ModelPart rightTalon01;
public final ModelPart rightWing00c;
public LegacyOwlModel(){ModelPart root=layer().bakeRoot();
this.rightWing02 = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing02");
this.leftWing02b = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing02").getChild("leftWing02b");
this.leftWing00b = root.getChild("body").getChild("leftWing00").getChild("leftWing00b");
this.leftWing01c = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing01b").getChild("leftWing01c");
this.rightWing02b = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing02").getChild("rightWing02b");
this.rightWing01c = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing01b").getChild("rightWing01c");
this.fluff = root.getChild("body").getChild("fluff");
this.leftWing00 = root.getChild("body").getChild("leftWing00");
this.rightWing01b = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing01b");
this.leftEar = root.getChild("body").getChild("head").getChild("leftEar");
this.body = root.getChild("body");
this.rightTail = root.getChild("body").getChild("rightTail");
this.leftWing02 = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing02");
this.leftTalon02 = root.getChild("body").getChild("leftfoot").getChild("leftTalon02");
this.leftTalon03 = root.getChild("body").getChild("leftfoot").getChild("leftTalon03");
this.rightWing00b = root.getChild("body").getChild("rightWing00").getChild("rightWing00b");
this.leftWing01 = root.getChild("body").getChild("leftWing00").getChild("leftWing01");
this.head = root.getChild("body").getChild("head");
this.rightTalon03 = root.getChild("body").getChild("rightfoot").getChild("rightTalon03");
this.leftWing00c = root.getChild("body").getChild("leftWing00").getChild("leftWing00b").getChild("leftWing00c");
this.rightTalon02 = root.getChild("body").getChild("rightfoot").getChild("rightTalon02");
this.leftWing02c = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing02").getChild("leftWing02b").getChild("leftWing02c");
this.leftTalon01 = root.getChild("body").getChild("leftfoot").getChild("leftTalon01");
this.leftfoot = root.getChild("body").getChild("leftfoot");
this.beak = root.getChild("body").getChild("head").getChild("beak");
this.leftTail = root.getChild("body").getChild("leftTail");
this.rightEar = root.getChild("body").getChild("head").getChild("rightEar");
this.rightWing00 = root.getChild("body").getChild("rightWing00");
this.leftTalon00 = root.getChild("body").getChild("leftfoot").getChild("leftTalon00");
this.rightWing02c = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing02").getChild("rightWing02b").getChild("rightWing02c");
this.rightTalon00 = root.getChild("body").getChild("rightfoot").getChild("rightTalon00");
this.leftWing01b = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing01b");
this.rightWing01 = root.getChild("body").getChild("rightWing00").getChild("rightWing01");
this.rightfoot = root.getChild("body").getChild("rightfoot");
this.middleTail = root.getChild("body").getChild("middleTail");
this.rightTalon01 = root.getChild("body").getChild("rightfoot").getChild("rightTalon01");
this.rightWing00c = root.getChild("body").getChild("rightWing00").getChild("rightWing00b").getChild("rightWing00c");
}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition body = root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(24, 16).addBox(-6, -8, -4, 12, 14, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 16, 0,0.09f, 0, 0));
PartDefinition rightTail = body.addOrReplaceChild("rightTail",CubeListBuilder.create().texOffs(42, 40).mirror().addBox(-4, 0, 0, 4, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(-2, 2.5f, 4,-0.6f, -0.47f, -0.4f));
PartDefinition head = body.addOrReplaceChild("head",CubeListBuilder.create().texOffs(28, 0).addBox(-5, -4, -4, 10, 8, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -12, 0,-0.07f, 0, 0));
PartDefinition leftfoot = body.addOrReplaceChild("leftfoot",CubeListBuilder.create().texOffs(28, 56).addBox(-1.5f, 0, -5, 3, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(3, 6, -1.5f,0.09f, -0.09f, 0));
PartDefinition beak = head.addOrReplaceChild("beak",CubeListBuilder.create().texOffs(19, 1).addBox(0, 0, 0.4f, 2, 4, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(-1, 0, -5,-0.09f, 0, 0));
PartDefinition leftTail = body.addOrReplaceChild("leftTail",CubeListBuilder.create().texOffs(42, 40).addBox(0, 0, 0, 4, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(2, 2.5f, 4,-0.6f, 0.47f, 0.4f));
PartDefinition rightEar = head.addOrReplaceChild("rightEar",CubeListBuilder.create().texOffs(27, 1).mirror().addBox(-1, -4, -1, 2, 4, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-4, -3.4f, 0,-0.35f, 0, -0.26f));
PartDefinition rightWing00 = body.addOrReplaceChild("rightWing00",CubeListBuilder.create().texOffs(0, 41).mirror().addBox(-6, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-6, -7, 0,0.09f, 0.61f, -1.22f));
PartDefinition leftTalon00 = leftfoot.addOrReplaceChild("leftTalon00",CubeListBuilder.create().texOffs(19, 8).addBox(-0.5f, -1, -3, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0.7f, 1, -3.6f,-0.17f, -0.1f, 0));
PartDefinition rightWing01 = rightWing00.addOrReplaceChild("rightWing01",CubeListBuilder.create().texOffs(0, 45).mirror().addBox(-6, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-6, 0, 0,0, 0, -0.44f));
PartDefinition rightfoot = body.addOrReplaceChild("rightfoot",CubeListBuilder.create().texOffs(28, 56).addBox(-1.5f, 0, -5, 3, 2, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, 6, -1.5f,0.09f, 0.09f, 0));
PartDefinition middleTail = body.addOrReplaceChild("middleTail",CubeListBuilder.create().texOffs(25, 45).addBox(0, 0, 0, 4, 2, 8,new CubeDeformation(0)),PartPose.offsetAndRotation(-2, 2.5f, 4,-0.7f, 0, 0));
PartDefinition rightTalon01 = rightfoot.addOrReplaceChild("rightTalon01",CubeListBuilder.create().texOffs(19, 8).mirror().addBox(-0.5f, -1, -3, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0.7f, 1, -3.6f,-0.17f, -0.1f, 0));
PartDefinition rightWing02 = rightWing01.addOrReplaceChild("rightWing02",CubeListBuilder.create().texOffs(0, 49).mirror().addBox(-6, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-6, 0, 0,0, 0, -0.35f));
PartDefinition rightWing02b = rightWing02.addOrReplaceChild("rightWing02b",CubeListBuilder.create().texOffs(49, 60).mirror().addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, 1.8f, 0,0, 0, 0));
PartDefinition fluff = body.addOrReplaceChild("fluff",CubeListBuilder.create().texOffs(0, 0).addBox(-3.5f, 0, -1, 7, 5, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -6.4f, -3.1f,-0.37f, 0, 0));
PartDefinition leftWing00 = body.addOrReplaceChild("leftWing00",CubeListBuilder.create().texOffs(0, 41).addBox(0, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(6, -7, 0,0.09f, -0.61f, 1.22f));
PartDefinition rightWing01b = rightWing01.addOrReplaceChild("rightWing01b",CubeListBuilder.create().texOffs(49, 57).mirror().addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, 1.8f, 0,0, 0, 0));
PartDefinition leftEar = head.addOrReplaceChild("leftEar",CubeListBuilder.create().texOffs(27, 1).addBox(-1, -4, -1, 2, 4, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(4, -3.4f, 0,-0.35f, 0, 0.26f));
PartDefinition leftTalon02 = leftfoot.addOrReplaceChild("leftTalon02",CubeListBuilder.create().texOffs(56, 0).addBox(-0.5f, -1, 0, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0.6f, 1.2f, 0.5f,-0.17f, 0.07f, 0));
PartDefinition leftTalon03 = leftfoot.addOrReplaceChild("leftTalon03",CubeListBuilder.create().texOffs(56, 0).addBox(-0.5f, -1, 0, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.7f, 1.2f, 0.5f,-0.17f, -0.07f, 0));
PartDefinition rightWing00b = rightWing00.addOrReplaceChild("rightWing00b",CubeListBuilder.create().texOffs(49, 54).mirror().addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, 1.8f, 0,0, 0, 0));
PartDefinition leftWing01 = leftWing00.addOrReplaceChild("leftWing01",CubeListBuilder.create().texOffs(0, 45).addBox(0, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(6, 0, 0,0, 0, 0.44f));
PartDefinition rightTalon03 = rightfoot.addOrReplaceChild("rightTalon03",CubeListBuilder.create().texOffs(56, 0).mirror().addBox(-0.5f, -1, 0, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0.7f, 1.2f, 0.5f,-0.17f, 0.07f, 0));
PartDefinition rightTalon02 = rightfoot.addOrReplaceChild("rightTalon02",CubeListBuilder.create().texOffs(56, 0).mirror().addBox(-0.5f, -1, 0, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.7f, 1.2f, 0.5f,-0.17f, -0.07f, 0));
PartDefinition leftTalon01 = leftfoot.addOrReplaceChild("leftTalon01",CubeListBuilder.create().texOffs(19, 8).addBox(-0.5f, -1, -3, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.7f, 1, -3.6f,-0.17f, 0.1f, 0));
PartDefinition rightWing02c = rightWing02b.addOrReplaceChild("rightWing02c",CubeListBuilder.create().texOffs(0, 53).mirror().addBox(-8.4f, -2.9f, 0, 12, 11, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.6f, 0.3f, 0,0, 0, 0));
PartDefinition rightTalon00 = rightfoot.addOrReplaceChild("rightTalon00",CubeListBuilder.create().texOffs(19, 8).mirror().addBox(-0.5f, -1, -3, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-0.7f, 1, -3.6f,-0.17f, 0.1f, 0));
PartDefinition leftWing01b = leftWing01.addOrReplaceChild("leftWing01b",CubeListBuilder.create().texOffs(49, 57).addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(3, 1.8f, 0,0, 0, 0));
PartDefinition rightWing00c = rightWing00b.addOrReplaceChild("rightWing00c",CubeListBuilder.create().texOffs(16, 16).mirror().addBox(-3.6f, 0, 0, 6, 8, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(0.6f, 1.8f, 0,0, 0, 0));
PartDefinition leftWing00b = leftWing00.addOrReplaceChild("leftWing00b",CubeListBuilder.create().texOffs(49, 54).addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(3, 1.8f, 0,0, 0, 0));
PartDefinition leftWing01c = leftWing01b.addOrReplaceChild("leftWing01c",CubeListBuilder.create().texOffs(17, 42).addBox(-4.1f, 0, 0, 6, 8, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(1.1f, 1.3f, 0,0, 0, 0));
PartDefinition rightWing01c = rightWing01b.addOrReplaceChild("rightWing01c",CubeListBuilder.create().texOffs(17, 42).mirror().addBox(-4.1f, 0, 0, 6, 8, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(1.1f, 1.3f, 0,0, 0, 0));
PartDefinition leftWing02 = leftWing01.addOrReplaceChild("leftWing02",CubeListBuilder.create().texOffs(0, 49).addBox(0, 0, -1, 6, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(6, 0, 0,0, 0, 0.35f));
PartDefinition leftWing00c = leftWing00b.addOrReplaceChild("leftWing00c",CubeListBuilder.create().texOffs(16, 16).addBox(-3.6f, 0, 0, 6, 8, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(0.6f, 1.8f, 0,0, 0, 0));
PartDefinition leftWing02b = leftWing02.addOrReplaceChild("leftWing02b",CubeListBuilder.create().texOffs(49, 60).addBox(-3, 0, -0.5f, 6, 2, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(3, 1.8f, 0,0, 0, 0));
PartDefinition leftWing02c = leftWing02b.addOrReplaceChild("leftWing02c",CubeListBuilder.create().texOffs(0, 53).addBox(-3.6f, -2.9f, 0, 12, 11, 0,new CubeDeformation(0)),PartPose.offsetAndRotation(0.6f, 0.3f, 0,0, 0, 0));
return LayerDefinition.create(mesh,64,64);}
@Override public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float r, float g, float b, float a) { body.render(matrices, vertices, light, overlay, r, g, b, a); }
    @Override public void setupAnim(OwlEntity entity,float swing,float amount,float age,float yaw,float pitch) {
        pose(age,entity.isFlying(),entity.isInSittingPose(),BirdRules.flightPitch(entity.getDeltaMovement().x,entity.getDeltaMovement().y,entity.getDeltaMovement().z));
    }
    public void pose(float age,boolean flying,boolean sitting,float flightPitch) {
        setRotateAngle(head,-.07F,0,0);
        setRotateAngle(rightWing00,.09F,.61F,-1.22F);setRotateAngle(leftWing00,.09F,-.61F,1.22F);
        setRotateAngle(rightWing01,0,0,-.44F);setRotateAngle(leftWing01,0,0,.44F);
        body.xRot=0;
        if(flying && !sitting){
            float flap=Mth.cos(age/2)*(float)Math.PI/6;
            setRotateAngle(rightWing00,0,flap,0);setRotateAngle(leftWing00,0,-flap,0);
            setRotateAngle(rightWing01,0,flap*.5F,0);setRotateAngle(leftWing01,0,-flap*.5F,0);
            body.xRot=flightPitch+(float)Math.PI/2-.1F;head.xRot=-(float)Math.toRadians(55);
        }else if(sitting){head.xRot=(float)Math.toRadians(10);}
        leftfoot.visible=!flying || sitting;rightfoot.visible=leftfoot.visible;
    }

    private void setRotateAngle(ModelPart part,float x,float y,float z) {part.xRot=x;part.yRot=y;part.zRot=z;}
}
