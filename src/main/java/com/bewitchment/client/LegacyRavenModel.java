package com.bewitchment.client;
import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
// Original Tabula bird geometry and animation by cybercat5555.
public final class LegacyRavenModel extends EntityModel<RavenEntity> {
public final ModelPart leftWing01b;
public final ModelPart rightWing00b;
public final ModelPart rightfoot;
public final ModelPart neck;
public final ModelPart neckfeathers00;
public final ModelPart beak01b;
public final ModelPart beak01a;
public final ModelPart beak00;
public final ModelPart head;
public final ModelPart tail00;
public final ModelPart leftWing02;
public final ModelPart leftLeg00;
public final ModelPart rightWing01;
public final ModelPart rightLeg01;
public final ModelPart tailPlume;
public final ModelPart middleTailfeather;
public final ModelPart rightTailfeather;
public final ModelPart leftWing00;
public final ModelPart rightWing00;
public final ModelPart leftTailfeather;
public final ModelPart body;
public final ModelPart rightLeg00;
public final ModelPart leftWing02b;
public final ModelPart leftWing01;
public final ModelPart rightWing02b;
public final ModelPart leftLeg01;
public final ModelPart neckfeathers01;
public final ModelPart rightWing01b;
public final ModelPart leftfoot;
public final ModelPart leftWing00b;
public final ModelPart rightWing02;
public LegacyRavenModel(){ModelPart root=layer().bakeRoot();
this.leftWing01b = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing01b");
this.rightWing00b = root.getChild("body").getChild("rightWing00").getChild("rightWing00b");
this.rightfoot = root.getChild("body").getChild("rightLeg00").getChild("rightLeg01").getChild("rightfoot");
this.neck = root.getChild("body").getChild("neck");
this.neckfeathers00 = root.getChild("body").getChild("neck").getChild("neckfeathers00");
this.beak01b = root.getChild("body").getChild("neck").getChild("head").getChild("beak00").getChild("beak01b");
this.beak01a = root.getChild("body").getChild("neck").getChild("head").getChild("beak00").getChild("beak01a");
this.beak00 = root.getChild("body").getChild("neck").getChild("head").getChild("beak00");
this.head = root.getChild("body").getChild("neck").getChild("head");
this.tail00 = root.getChild("body").getChild("tail00");
this.leftWing02 = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing02");
this.leftLeg00 = root.getChild("body").getChild("leftLeg00");
this.rightWing01 = root.getChild("body").getChild("rightWing00").getChild("rightWing01");
this.rightLeg01 = root.getChild("body").getChild("rightLeg00").getChild("rightLeg01");
this.tailPlume = root.getChild("body").getChild("tail00").getChild("tailPlume");
this.middleTailfeather = root.getChild("body").getChild("tail00").getChild("middleTailfeather");
this.rightTailfeather = root.getChild("body").getChild("tail00").getChild("rightTailfeather");
this.leftWing00 = root.getChild("body").getChild("leftWing00");
this.rightWing00 = root.getChild("body").getChild("rightWing00");
this.leftTailfeather = root.getChild("body").getChild("tail00").getChild("leftTailfeather");
this.body = root.getChild("body");
this.rightLeg00 = root.getChild("body").getChild("rightLeg00");
this.leftWing02b = root.getChild("body").getChild("leftWing00").getChild("leftWing01").getChild("leftWing02").getChild("leftWing02b");
this.leftWing01 = root.getChild("body").getChild("leftWing00").getChild("leftWing01");
this.rightWing02b = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing02").getChild("rightWing02b");
this.leftLeg01 = root.getChild("body").getChild("leftLeg00").getChild("leftLeg01");
this.neckfeathers01 = root.getChild("body").getChild("neck").getChild("neckfeathers01");
this.rightWing01b = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing01b");
this.leftfoot = root.getChild("body").getChild("leftLeg00").getChild("leftLeg01").getChild("leftfoot");
this.leftWing00b = root.getChild("body").getChild("leftWing00").getChild("leftWing00b");
this.rightWing02 = root.getChild("body").getChild("rightWing00").getChild("rightWing01").getChild("rightWing02");
}
private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition body = root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(1, 30).addBox(-3, -6, -5, 6, 6, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 18.6f, 0,-0.16f, 0, 0));
PartDefinition rightLeg00 = body.addOrReplaceChild("rightLeg00",CubeListBuilder.create().texOffs(39, 1).mirror().addBox(-1, 0, -1, 2, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-1.5f, -0.5f, 2,0.31f, 0, 0));
PartDefinition neck = body.addOrReplaceChild("neck",CubeListBuilder.create().texOffs(48, 18).addBox(-2, -2.5f, -3, 4, 5, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -3.1f, -3.8f,-0.38f, 0, 0));
PartDefinition neckfeathers00 = neck.addOrReplaceChild("neckfeathers00",CubeListBuilder.create().texOffs(36, 23).addBox(-2, -1, -1, 4, 2, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 2.3f, -1.8f,-0.7f, 0, 0));
PartDefinition head = neck.addOrReplaceChild("head",CubeListBuilder.create().texOffs(42, 0).addBox(-2.5f, -2.5f, -5.6f, 5, 5, 6,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -1, -2,0.54f, 0, 0));
PartDefinition tail00 = body.addOrReplaceChild("tail00",CubeListBuilder.create().texOffs(34, 39).addBox(-2.5f, -4, 0, 5, 3, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -1, 5.1f,0.05f, 0, 0));
PartDefinition leftLeg00 = body.addOrReplaceChild("leftLeg00",CubeListBuilder.create().texOffs(39, 1).addBox(-1, 0, -1, 2, 2, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(1.5f, -0.5f, 2,0.31f, 0, 0));
PartDefinition rightLeg01 = rightLeg00.addOrReplaceChild("rightLeg01",CubeListBuilder.create().texOffs(33, 8).mirror().addBox(-0.5f, 0, -0.5f, 1, 3, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 1.8f, 0,-0.31f, 0, 0));
PartDefinition tailPlume = tail00.addOrReplaceChild("tailPlume",CubeListBuilder.create().texOffs(19, 12).addBox(-2, -1.5f, 0, 4, 3, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0.4f, -0.2f,-0.19f, 0, 0));
PartDefinition middleTailfeather = tail00.addOrReplaceChild("middleTailfeather",CubeListBuilder.create().texOffs(2, 21).addBox(-1, -0.5f, 0, 2, 1, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -2.7f, 3,-0.09f, 0, 0));
PartDefinition rightTailfeather = tail00.addOrReplaceChild("rightTailfeather",CubeListBuilder.create().texOffs(2, 21).addBox(-1, -0.5f, 0, 2, 1, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(-1.5f, -2.1f, 3,-0.09f, -0.21f, -0.79f));
PartDefinition leftWing00 = body.addOrReplaceChild("leftWing00",CubeListBuilder.create().texOffs(0, 0).addBox(0, -0.5f, 0, 5, 1, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(3, -3, -4.7f,-0.035f, -1.05f, 0));
PartDefinition rightWing00 = body.addOrReplaceChild("rightWing00",CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-5, -0.5f, 0, 5, 1, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(-3, -3, -4.7f,-0.035f, 1.05f, 0));
PartDefinition leftTailfeather = tail00.addOrReplaceChild("leftTailfeather",CubeListBuilder.create().texOffs(2, 21).addBox(-1, -0.5f, 0, 2, 1, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(1.5f, -2, 3,-0.09f, 0.21f, 0.79f));
PartDefinition leftWing01 = leftWing00.addOrReplaceChild("leftWing01",CubeListBuilder.create().texOffs(1, 11).addBox(0, -0.59f, 0, 6, 1, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(5, 0, 0,0, -0.49f, 0));
PartDefinition leftLeg01 = leftLeg00.addOrReplaceChild("leftLeg01",CubeListBuilder.create().texOffs(33, 8).addBox(-0.5f, 0, -0.5f, 1, 3, 1,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 1.8f, 0,-0.31f, 0, 0));
PartDefinition neckfeathers01 = neck.addOrReplaceChild("neckfeathers01",CubeListBuilder.create().texOffs(36, 30).addBox(-2.5f, -1, -1, 5, 2, 4,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 2.1f, 0.2f,-0.61f, 0, 0));
PartDefinition leftfoot = leftLeg01.addOrReplaceChild("leftfoot",CubeListBuilder.create().texOffs(33, 3).addBox(-0.5f, 0, -2.3f, 1, 1, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 2.9f, -0.2f,0.17f, 0, 0));
PartDefinition leftWing00b = leftWing00.addOrReplaceChild("leftWing00b",CubeListBuilder.create().texOffs(0, 49).addBox(0, 0.01f, -1.1f, 5, 0, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 4.1f,0, 0, 0));
PartDefinition leftWing01b = leftWing01.addOrReplaceChild("leftWing01b",CubeListBuilder.create().texOffs(9, 49).addBox(0, 0, -1.5f, 6, 0, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0, 1.5f,0, 0, 0));
PartDefinition rightWing00b = rightWing00.addOrReplaceChild("rightWing00b",CubeListBuilder.create().texOffs(0, 49).mirror().addBox(-5, 0.01f, -1.1f, 5, 0, 7,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 4.1f,0, 0, 0));
PartDefinition rightfoot = rightLeg01.addOrReplaceChild("rightfoot",CubeListBuilder.create().texOffs(33, 3).mirror().addBox(-0.5f, 0, -2.3f, 1, 1, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 2.9f, -0.2f,0.17f, 0, 0));
PartDefinition beak00 = head.addOrReplaceChild("beak00",CubeListBuilder.create().texOffs(42, 12).addBox(-0.9f, 0, -3, 2, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -1, -5.2f,0.35f, 0, 0));
PartDefinition leftWing02 = leftWing01.addOrReplaceChild("leftWing02",CubeListBuilder.create().texOffs(23, 24).addBox(0, -0.59f, -1, 5, 1, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(5.9f, 0, 1.1f,0, -0.35f, 0));
PartDefinition rightWing01 = rightWing00.addOrReplaceChild("rightWing01",CubeListBuilder.create().texOffs(1, 11).mirror().addBox(-6, -0.59f, 0, 6, 1, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(-5, 0, 0,0, 0.49f, 0));
PartDefinition leftWing02b = leftWing02.addOrReplaceChild("leftWing02b",CubeListBuilder.create().texOffs(23, 49).addBox(0, 0.01f, -2.5f, 12, 0, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0, 1.5f,0, 0, 0));
PartDefinition rightWing01b = rightWing01.addOrReplaceChild("rightWing01b",CubeListBuilder.create().texOffs(9, 49).mirror().addBox(-6, 0.01f, -1.5f, 6, 0, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0, 1.5f,0, 0, 0));
PartDefinition rightWing02 = rightWing01.addOrReplaceChild("rightWing02",CubeListBuilder.create().texOffs(23, 24).mirror().addBox(-5, -0.59f, -1, 5, 1, 2,new CubeDeformation(0)),PartPose.offsetAndRotation(-5.9f, 0, 1.1f,0, 0.35f, 0));
PartDefinition beak01b = beak00.addOrReplaceChild("beak01b",CubeListBuilder.create().texOffs(42, 12).addBox(-1.1f, 0, -3, 1, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, 0,0, 0, 0));
PartDefinition beak01a = beak00.addOrReplaceChild("beak01a",CubeListBuilder.create().texOffs(42, 12).addBox(-1, 0, 0, 2, 2, 3,new CubeDeformation(0)),PartPose.offsetAndRotation(0, 0, -3,-0.26f, 0, 0));
PartDefinition rightWing02b = rightWing02.addOrReplaceChild("rightWing02b",CubeListBuilder.create().texOffs(23, 49).mirror().addBox(-12, 0.01f, -2.5f, 12, 0, 10,new CubeDeformation(0)),PartPose.offsetAndRotation(0, -0, 1.5f,0, 0, 0));
return LayerDefinition.create(mesh,64,64);}
@Override public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float r, float g, float b, float a) { body.render(matrices, vertices, light, overlay, r, g, b, a); }
    @Override public void setupAnim(RavenEntity entity,float swing,float amount,float age,float yaw,float pitch) {
        pose(swing,amount,age,entity.isFlying(),entity.isInSittingPose(),entity.peckTime(),BirdRules.flightPitch(entity.getDeltaMovement().x,entity.getDeltaMovement().y,entity.getDeltaMovement().z));
    }
    public void pose(float swing,float amount,float age,boolean flying,boolean sitting,int peck,float flightPitch) {
        neck.xRot=BirdRules.peck(peck,sitting);
        setRotateAngle(head,.54F,0,0);
        setRotateAngle(rightWing00,-.035F,1.05F,0);setRotateAngle(leftWing00,-.035F,-1.05F,0);
        setRotateAngle(rightWing01,0,.49F,0);setRotateAngle(leftWing01,0,-.49F,0);
        body.xRot=-.16F;
        rightLeg00.xRot=Mth.cos(swing*.6662F)*1.4F*amount+.31F;
        leftLeg00.xRot=Mth.cos(swing*.6662F+(float)Math.PI)*1.4F*amount+.31F;
        if(flying && !sitting){
            float flap=Mth.cos(age/1.5F)*(float)Math.PI/6;
            setRotateAngle(rightWing00,0,0,flap);setRotateAngle(leftWing00,0,0,-flap);
            setRotateAngle(rightWing01,0,0,flap*.5F);setRotateAngle(leftWing01,0,0,-flap*.5F);
            rightLeg00.xRot=.31F;leftLeg00.xRot=.31F;body.xRot=flightPitch-.16F;
        }
        boolean feet=!flying || sitting;
        leftLeg00.visible=feet;leftLeg01.visible=feet;rightLeg00.visible=feet;rightLeg01.visible=feet;
        leftfoot.visible=feet;rightfoot.visible=feet;
        body.y=18.6f; // Replaced by the importer with the original body pivot.
        if(sitting){body.xRot=-.35F;body.y+=2.4F;rightLeg00.xRot=-.5F;leftLeg00.xRot=-.5F;}
    }

    private void setRotateAngle(ModelPart part,float x,float y,float z) {part.xRot=x;part.yRot=y;part.zRot=z;}
}
