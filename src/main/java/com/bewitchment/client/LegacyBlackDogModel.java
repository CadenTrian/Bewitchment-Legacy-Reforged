package com.bewitchment.client; import com.bewitchment.entity.*; import net.minecraft.client.model.EntityModel; import net.minecraft.client.model.geom.*; import net.minecraft.client.model.geom.builders.*; import com.mojang.blaze3d.vertex.*; import net.minecraft.util.Mth;
/** Original Tabula model by cybercat5555. */ public final class LegacyBlackDogModel extends EntityModel<BlackDogEntity>{
public final ModelPart leftHindleg;
public final ModelPart tail;
public final ModelPart neck;
public final ModelPart muzzle;
public final ModelPart rightEar01;
public final ModelPart mane01;
public final ModelPart leftforeleg;
public final ModelPart mane00;
public final ModelPart body;
public final ModelPart leftEar00;
public final ModelPart rightforeleg;
public final ModelPart leftEar01;
public final ModelPart rightEar00;
public final ModelPart rightHindleg;
public final ModelPart mane02;
public final ModelPart head;
public final ModelPart lowerJaw;
public LegacyBlackDogModel(){ModelPart root=layer().bakeRoot();
leftHindleg=root.getChild("leftHindleg");
tail=root.getChild("body").getChild("tail");
neck=root.getChild("body").getChild("neck");
muzzle=root.getChild("body").getChild("neck").getChild("head").getChild("muzzle");
rightEar01=root.getChild("body").getChild("neck").getChild("head").getChild("rightEar00").getChild("rightEar01");
mane01=root.getChild("body").getChild("neck").getChild("mane01");
leftforeleg=root.getChild("leftforeleg");
mane00=root.getChild("body").getChild("mane00");
body=root.getChild("body");
leftEar00=root.getChild("body").getChild("neck").getChild("head").getChild("leftEar00");
rightforeleg=root.getChild("rightforeleg");
leftEar01=root.getChild("body").getChild("neck").getChild("head").getChild("leftEar00").getChild("leftEar01");
rightEar00=root.getChild("body").getChild("neck").getChild("head").getChild("rightEar00");
rightHindleg=root.getChild("rightHindleg");
mane02=root.getChild("body").getChild("mane00").getChild("mane02");
head=root.getChild("body").getChild("neck").getChild("head");
lowerJaw=root.getChild("body").getChild("neck").getChild("head").getChild("lowerJaw");
} private static LayerDefinition layer(){MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
PartDefinition leftHindleg=root.addOrReplaceChild("leftHindleg",CubeListBuilder.create().texOffs(0,18).addBox(-1, 0, -1, 2, 8, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(1.5f, 16, 6,0,0,0));
PartDefinition leftforeleg=root.addOrReplaceChild("leftforeleg",CubeListBuilder.create().texOffs(0,18).addBox(-1, 0, -1, 2, 8, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(1.5f, 16, -4,0,0,0));
PartDefinition body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(18,14).addBox(-3, -2, -3, 6, 9, 6,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, 14, 1,1.57f, 0, 0));
PartDefinition rightforeleg=root.addOrReplaceChild("rightforeleg",CubeListBuilder.create().texOffs(0,18).mirror().addBox(-1, 0, -1, 2, 8, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(-1.5f, 16, -4,0,0,0));
PartDefinition rightHindleg=root.addOrReplaceChild("rightHindleg",CubeListBuilder.create().texOffs(0,18).mirror().addBox(-1, 0, -1, 2, 8, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(-1.5f, 16, 6,0,0,0));
PartDefinition tail=body.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(9,18).addBox(-1, 0, -1, 2, 9, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, 5.7f, 2,-0.87f, 0, 0));
PartDefinition neck=body.addOrReplaceChild("neck",CubeListBuilder.create().texOffs(0,32).addBox(-2.5f, -2.5f, -4, 5, 5, 4,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, -5.4f, 0.5f,-1.57f, 0, 0));
PartDefinition mane01=neck.addOrReplaceChild("mane01",CubeListBuilder.create().texOffs(0,48).addBox(-3, -1, 0, 6, 2, 7,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, -1.8f, -3,0.44f, 0, 0));
PartDefinition mane00=body.addOrReplaceChild("mane00",CubeListBuilder.create().texOffs(21,0).addBox(-4, -3.5f, -3.01f, 8, 6, 7,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, -4, 0,0,0,0));
PartDefinition mane02=mane00.addOrReplaceChild("mane02",CubeListBuilder.create().texOffs(28,48).addBox(-3.5f, -1, 0, 7, 2, 7,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, -1, 2.7f,-1.29f, 0, 0));
PartDefinition head=neck.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-3, -3, -4, 6, 6, 4,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, 0, -2.9f,0,0,0));
PartDefinition lowerJaw=head.addOrReplaceChild("lowerJaw",CubeListBuilder.create().texOffs(0,43).addBox(-1.5f, -0.4f, -3, 3, 1, 3,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, 2, -3.8f,0,0,0));
PartDefinition muzzle=head.addOrReplaceChild("muzzle",CubeListBuilder.create().texOffs(0,10).addBox(-1.5f, -1, -3, 3, 2, 3,new CubeDeformation( 0)),PartPose.offsetAndRotation(0, 0.7f, -3.9f,0,0,0));
PartDefinition leftEar00=head.addOrReplaceChild("leftEar00",CubeListBuilder.create().texOffs(16,14).addBox(0, -1, -1, 2, 1, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(2, -2, -2,0, 0, -0.55f));
PartDefinition leftEar01=leftEar00.addOrReplaceChild("leftEar01",CubeListBuilder.create().texOffs(39,14).addBox(-0.5f, -0.1f, -1, 1, 3, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(1.9f, -0.9f, 0,0, 0, 0.23f));
PartDefinition rightEar00=head.addOrReplaceChild("rightEar00",CubeListBuilder.create().texOffs(16,14).mirror().addBox(-2, -1, -1, 2, 1, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(-2, -2, -2,0, 0, 0.55f));
PartDefinition rightEar01=rightEar00.addOrReplaceChild("rightEar01",CubeListBuilder.create().texOffs(39,14).mirror().addBox(-0.5f, -0.1f, -1, 1, 3, 2,new CubeDeformation( 0)),PartPose.offsetAndRotation(-1.9f, -0.9f, 0,0, 0, -0.23f));
return LayerDefinition.create(mesh,64,64);}
@Override public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float r,float g,float b,float a) { leftHindleg.render(matrices, vertices, light, overlay, r, g, b, a); leftforeleg.render(matrices, vertices, light, overlay, r, g, b, a); body.render(matrices, vertices, light, overlay, r, g, b, a); rightforeleg.render(matrices, vertices, light, overlay, r, g, b, a); rightHindleg.render(matrices, vertices, light, overlay, r, g, b, a); }
    @Override public void setupAnim(BlackDogEntity entity,float swing,float amount,float age,float yaw,float pitch) {
        pose(swing,amount,yaw,pitch,entity.attackTimer(),entity.getFallFlyingTicks()>4);
    }
    public void pose(float swing,float amount,float yaw,float pitch,int attackTicks,boolean gliding) {
        float bounded=Math.max(0,Math.min(1,amount));
        leftHindleg.xRot=Mth.sin(swing*.8665F+(float)Math.PI)*.9F*bounded;
        rightHindleg.xRot=Mth.cos(swing*.8665F)*.9F*bounded;
        leftforeleg.xRot=Mth.sin(swing*.8665F)*.9F*bounded;
        rightforeleg.xRot=Mth.cos(swing*.8665F+(float)Math.PI)*.9F*bounded;
        tail.yRot=Mth.sin(swing*.25F)*.65F*bounded;
        head.yRot=yaw*.017453292F;head.xRot=gliding?-(float)Math.PI/4:pitch*.017453292F;
        lowerJaw.xRot=BlackDogRules.jaw(attackTicks);
    }

    private void setRotateAngle(ModelPart part,float x,float y,float z) {part.xRot=x;part.yRot=y;part.zRot=z;}
}

