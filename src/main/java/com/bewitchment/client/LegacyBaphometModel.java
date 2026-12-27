package com.bewitchment.client;
import com.bewitchment.entity.BaphometEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.InteractionHand;
/** Legacy Baphomet model by cybercat5555, created using Tabula 7.0.1. */
public final class LegacyBaphometModel extends EntityModel<BaphometEntity> implements ArmedModel {
private final ModelPart lHorn03d_1;
private final ModelPart leftLeg01;
private final ModelPart lCheekFur;
private final ModelPart rHorn02c;
private final ModelPart torch03d;
private final ModelPart leftHoof;
private final ModelPart boobRight;
private final ModelPart goatHead;
private final ModelPart rightFeathers00;
private final ModelPart rightEar;
private final ModelPart torch03b;
private final ModelPart rightArm01;
private final ModelPart torch03c;
private final ModelPart torch00;
private final ModelPart rHorn03a;
private final ModelPart rHorn04;
private final ModelPart rightLeg01;
private final ModelPart rHorn02b;
private final ModelPart rightLeg;
private final ModelPart lHorn03a;
private final ModelPart leftFeathers01;
private final ModelPart snout;
private final ModelPart jawUpper00;
private final ModelPart rHorn03d;
private final ModelPart rightWing00;
private final ModelPart leftWing01;
private final ModelPart frontLoincloth00;
private final ModelPart leftWing03;
private final ModelPart body;
private final ModelPart rHorn03b;
private final ModelPart frontLoincloth01;
private final ModelPart torch01a;
private final ModelPart torch03a;
private final ModelPart lHorn05;
private final ModelPart lHorn03d;
private final ModelPart torch01c;
private final ModelPart rightLeg02;
private final ModelPart leftWing00;
private final ModelPart rHoof;
private final ModelPart rightArm;
private final ModelPart boobLeft;
private final ModelPart beard;
private final ModelPart rHorn01;
private final ModelPart jawUpper01;
private final ModelPart rightFeathers01;
private final ModelPart lHorn03c;
private final ModelPart rightWing01;
private final ModelPart backLoincloth01;
private final ModelPart stomach;
private final ModelPart leftEar;
private final ModelPart rHorn02a;
private final ModelPart lHorn01;
private final ModelPart rHorn03c;
private final ModelPart lHorn03b;
private final ModelPart lHorn02b;
private final ModelPart rCheekFur;
private final ModelPart rHorn05;
private final ModelPart torch01d;
private final ModelPart torch01b;
private final ModelPart jawLower;
private final ModelPart lHorn04;
private final ModelPart rightWing03;
private final ModelPart leftLeg;
private final ModelPart lHorn02a;
private final ModelPart rightWing02;
private final ModelPart leftArm01;
private final ModelPart backLoincloth00;
private final ModelPart torch02a;
private final ModelPart hips;
private final ModelPart lHorn02c;
private final ModelPart rHorn03d_1;
private final ModelPart leftFeathers00;
private final ModelPart boobs;
private final ModelPart leftArm;
private final ModelPart leftLeg02;
private final ModelPart leftWing02;
private HumanoidModel.ArmPose leftArmPose=HumanoidModel.ArmPose.EMPTY,rightArmPose=HumanoidModel.ArmPose.EMPTY;
private ModelPart getArm(HumanoidArm arm){return arm==HumanoidArm.LEFT?leftArm:rightArm;}
private HumanoidArm getAttackArm(BaphometEntity entity){return entity.swingingArm==InteractionHand.OFF_HAND?entity.getMainArm().getOpposite():entity.getMainArm();}
public LegacyBaphometModel(){var root=layer().bakeRoot();
this.body=root.getChild("body");
this.leftWing00=body.getChild("leftWing00");
this.rightArm=body.getChild("rightArm");
this.boobLeft=body.getChild("boobLeft");
this.stomach=body.getChild("stomach");
this.leftLeg=body.getChild("leftLeg");
this.hips=stomach.getChild("hips");
this.boobs=body.getChild("boobs");
this.leftArm=body.getChild("leftArm");
this.leftLeg01=leftLeg.getChild("leftLeg01");
this.boobRight=body.getChild("boobRight");
this.goatHead=body.getChild("goatHead");
this.rightEar=goatHead.getChild("rightEar");
this.rightArm01=rightArm.getChild("rightArm01");
this.torch00=goatHead.getChild("torch00");
this.rightLeg=body.getChild("rightLeg");
this.snout=goatHead.getChild("snout");
this.jawUpper00=goatHead.getChild("jawUpper00");
this.rightWing00=body.getChild("rightWing00");
this.leftWing01=leftWing00.getChild("leftWing01");
this.frontLoincloth00=hips.getChild("frontLoincloth00");
this.frontLoincloth01=frontLoincloth00.getChild("frontLoincloth01");
this.torch01a=torch00.getChild("torch01a");
this.torch01c=torch01a.getChild("torch01c");
this.rHorn01=goatHead.getChild("rHorn01");
this.jawUpper01=jawUpper00.getChild("jawUpper01");
this.rightWing01=rightWing00.getChild("rightWing01");
this.leftEar=goatHead.getChild("leftEar");
this.rHorn02a=rHorn01.getChild("rHorn02a");
this.lHorn01=goatHead.getChild("lHorn01");
this.rCheekFur=goatHead.getChild("rCheekFur");
this.torch01d=torch01a.getChild("torch01d");
this.torch01b=torch01a.getChild("torch01b");
this.jawLower=goatHead.getChild("jawLower");
this.lHorn02a=lHorn01.getChild("lHorn02a");
this.rightWing02=rightWing01.getChild("rightWing02");
this.leftArm01=leftArm.getChild("leftArm01");
this.backLoincloth00=hips.getChild("backLoincloth00");
this.torch02a=torch01a.getChild("torch02a");
this.lHorn02c=lHorn02a.getChild("lHorn02c");
this.leftFeathers00=leftWing01.getChild("leftFeathers00");
this.leftLeg02=leftLeg01.getChild("leftLeg02");
this.leftWing02=leftWing01.getChild("leftWing02");
this.lCheekFur=goatHead.getChild("lCheekFur");
this.rHorn02c=rHorn02a.getChild("rHorn02c");
this.torch03d=torch02a.getChild("torch03d");
this.leftHoof=leftLeg02.getChild("leftHoof");
this.rightFeathers00=rightWing01.getChild("rightFeathers00");
this.torch03b=torch02a.getChild("torch03b");
this.torch03c=torch02a.getChild("torch03c");
this.rHorn03a=rHorn02a.getChild("rHorn03a");
this.rHorn04=rHorn03a.getChild("rHorn04");
this.rightLeg01=rightLeg.getChild("rightLeg01");
this.rHorn02b=rHorn02a.getChild("rHorn02b");
this.lHorn03a=lHorn02a.getChild("lHorn03a");
this.leftFeathers01=leftWing02.getChild("leftFeathers01");
this.rHorn03d=rHorn02a.getChild("rHorn03d");
this.leftWing03=leftWing02.getChild("leftWing03");
this.rHorn03b=rHorn03a.getChild("rHorn03b");
this.torch03a=torch02a.getChild("torch03a");
this.lHorn03d=lHorn02a.getChild("lHorn03d");
this.rightLeg02=rightLeg01.getChild("rightLeg02");
this.rHoof=rightLeg02.getChild("rHoof");
this.beard=jawLower.getChild("beard");
this.rightFeathers01=rightWing02.getChild("rightFeathers01");
this.lHorn03c=lHorn03a.getChild("lHorn03c");
this.backLoincloth01=backLoincloth00.getChild("backLoincloth01");
this.rHorn03c=rHorn03a.getChild("rHorn03c");
this.lHorn03b=lHorn03a.getChild("lHorn03b");
this.lHorn02b=lHorn02a.getChild("lHorn02b");
this.rHorn05=rHorn04.getChild("rHorn05");
this.lHorn04=lHorn03a.getChild("lHorn04");
this.rightWing03=rightWing02.getChild("rightWing03");
this.rHorn03d_1=rHorn03a.getChild("rHorn03d_1");
this.lHorn03d_1=lHorn03a.getChild("lHorn03d_1");
this.lHorn05=lHorn04.getChild("lHorn05");
}
public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
var body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(19,19).addBox(-4.0F, 0.0F, -2.5F, 8, 6, 5),PartPose.offsetAndRotation(0.0F, -10.9F, 0.0F,0,0,0));
var leftWing00=body.addOrReplaceChild("leftWing00",CubeListBuilder.create().texOffs(43,32).addBox(-1.0F, -1.5F, 0.0F, 2, 3, 6),PartPose.offsetAndRotation(1.8F, 2.8F, 1.4F, 0.3490658503988659F, 0.6457718232379019F, 0.0F));
var rightArm=body.addOrReplaceChild("rightArm",CubeListBuilder.create().texOffs(46,19).mirror().addBox(-2.0F, -2.0F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(-5.0F, 1.9F, 0.0F, 0.08726646259971647F, 0.0F, 0.10000736613927509F));
var boobLeft=body.addOrReplaceChild("boobLeft",CubeListBuilder.create().texOffs(18,52).addBox(-1.5F, 0.0F, -2.0F, 3, 3, 3),PartPose.offsetAndRotation(1.6F, 1.9F, -0.8F, -0.6981317007977318F, -0.17453292519943295F, 0.0F));
var stomach=body.addOrReplaceChild("stomach",CubeListBuilder.create().texOffs(19,31).addBox(-3.5F, 0.0F, -2.0F, 7, 7, 4),PartPose.offsetAndRotation(0.0F, 5.6F, 0.0F,0,0,0));
var leftLeg=body.addOrReplaceChild("leftLeg",CubeListBuilder.create().texOffs(0,16).addBox(-2.0F, -1.6F, -2.9F, 4, 11, 5),PartPose.offsetAndRotation(2.4F, 13.7F, 0.3F, -0.2792526803190927F, 0.0F, -0.13962634015954636F));
var hips=stomach.addOrReplaceChild("hips",CubeListBuilder.create().texOffs(16,43).addBox(-4.0F, 0.0F, -2.3F, 8, 3, 5),PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F,0,0,0));
var boobs=body.addOrReplaceChild("boobs",CubeListBuilder.create().texOffs(57,42).addBox(-3.5F, 0.0F, -2.0F, 7, 3, 3),PartPose.offsetAndRotation(0.0F, 1.9F, -0.9F, -0.6108652381980153F, 0.0F, 0.0F));
var leftArm=body.addOrReplaceChild("leftArm",CubeListBuilder.create().texOffs(46,19).addBox(-1.0F, -2.0F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(5.0F, 1.9F, 0.0F, 0.08726646259971647F, 0.0F, -0.10000736613927509F));
var leftLeg01=leftLeg.addOrReplaceChild("leftLeg01",CubeListBuilder.create().texOffs(0,32).addBox(-1.5F, 0.0F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(0.5F, 7.4F, -1.7F, 0.9075712110370513F, -0.13962634015954636F, 0.0F));
var boobRight=body.addOrReplaceChild("boobRight",CubeListBuilder.create().texOffs(18,52).mirror().addBox(-1.5F, 0.0F, -2.0F, 3, 3, 3),PartPose.offsetAndRotation(-1.6F, 1.9F, -0.8F, -0.6981317007977318F, 0.17453292519943295F, 0.0F));
var goatHead=body.addOrReplaceChild("goatHead",CubeListBuilder.create().texOffs(1,2).addBox(-3.5F, -7.0F, -3.5F, 7, 7, 7),PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F,0,0,0));
var rightEar=goatHead.addOrReplaceChild("rightEar",CubeListBuilder.create().texOffs(48,0).mirror().addBox(-4.0F, -0.5F, -1.0F, 4, 1, 2),PartPose.offsetAndRotation(-2.6F, -5.4F, 0.1F, -0.3490658503988659F, 0.0F, -0.3141592653589793F));
var rightArm01=rightArm.addOrReplaceChild("rightArm01",CubeListBuilder.create().texOffs(61,19).mirror().addBox(-1.5F, -0.3F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(-0.5F, 6.0F, -0.0F, -0.17453292519943295F, 0.0F, 0.0F));
var torch00=goatHead.addOrReplaceChild("torch00",CubeListBuilder.create().texOffs(117,0).addBox(-1.0F, -2.5F, -1.0F, 2, 3, 2),PartPose.offsetAndRotation(0.0F, -6.6F, -1.2F, 0.0F, 0.7853981633974483F, 0.0F));
var rightLeg=body.addOrReplaceChild("rightLeg",CubeListBuilder.create().texOffs(0,16).mirror().addBox(-2.0F, -1.6F, -2.9F, 4, 11, 5),PartPose.offsetAndRotation(-2.4F, 13.7F, 0.3F, -0.2792526803190927F, 0.0F, 0.13962634015954636F));
var snout=goatHead.addOrReplaceChild("snout",CubeListBuilder.create().texOffs(29,2).addBox(-2.0F, -1.9F, -5.1F, 4, 3, 5),PartPose.offsetAndRotation(0.0F, -4.6F, -2.5F, 0.5235987755982988F, 0.0F, 0.0F));
var jawUpper00=goatHead.addOrReplaceChild("jawUpper00",CubeListBuilder.create().texOffs(43,11).addBox(-1.6F, -1.0F, -5.0F, 4, 2, 5),PartPose.offsetAndRotation(0.0F, -2.5F, -2.2F, 0.06981317007977318F, 0.0F, 0.0F));
var rightWing00=body.addOrReplaceChild("rightWing00",CubeListBuilder.create().texOffs(43,32).mirror().addBox(-1.0F, -1.5F, 0.0F, 2, 3, 6),PartPose.offsetAndRotation(-1.8F, 2.8F, 1.4F, 0.3490658503988659F, -0.6457718232379019F, 0.0F));
var leftWing01=leftWing00.addOrReplaceChild("leftWing01",CubeListBuilder.create().texOffs(43,41).addBox(-1.0F, -1.0F, 0.0F, 2, 2, 9),PartPose.offsetAndRotation(0.1F, 0.2F, 5.6F, 0.5235987755982988F, 0.13962634015954636F, 0.0F));
var frontLoincloth00=hips.addOrReplaceChild("frontLoincloth00",CubeListBuilder.create().texOffs(65,0).addBox(-5.0F, 0.0F, -0.5F, 10, 9, 3),PartPose.offsetAndRotation(0.0F, 0.5F, -1.7F, -0.3490658503988659F, 0.0F, 0.0F));
var frontLoincloth01=frontLoincloth00.addOrReplaceChild("frontLoincloth01",CubeListBuilder.create().texOffs(65,13).addBox(-4.5F, -0.05F, -0.53F, 9, 4, 1),PartPose.offsetAndRotation(0.0F, 8.8F, 0.0F, 0.40142572795869574F, 0.0F, 0.0F));
var torch01a=torch00.addOrReplaceChild("torch01a",CubeListBuilder.create().texOffs(117,6).addBox(-0.2F, -3.8F, -0.8F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F,0,0,0));
var torch01c=torch01a.addOrReplaceChild("torch01c",CubeListBuilder.create().texOffs(117,6).addBox(-0.2F, -3.8F, -0.2F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rHorn01=goatHead.addOrReplaceChild("rHorn01",CubeListBuilder.create().texOffs(23,0).mirror().addBox(-1.0F, -2.7F, -1.0F, 2, 4, 2),PartPose.offsetAndRotation(-2.9F, -7.2F, -0.2F, -0.17453292519943295F, -0.13962634015954636F, -0.40142572795869574F));
var jawUpper01=jawUpper00.addOrReplaceChild("jawUpper01",CubeListBuilder.create().texOffs(30,11).addBox(-2.3F, -1.0F, -5.0F, 1, 2, 5),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rightWing01=rightWing00.addOrReplaceChild("rightWing01",CubeListBuilder.create().texOffs(43,41).mirror().addBox(-1.0F, -1.0F, 0.0F, 2, 2, 9),PartPose.offsetAndRotation(-0.1F, 0.2F, 5.6F, 0.5235987755982988F, -0.13962634015954636F, 0.0F));
var leftEar=goatHead.addOrReplaceChild("leftEar",CubeListBuilder.create().texOffs(48,0).addBox(0.0F, -0.5F, -1.0F, 4, 1, 2),PartPose.offsetAndRotation(2.6F, -5.4F, 0.1F, -0.3490658503988659F, 0.0F, 0.3141592653589793F));
var rHorn02a=rHorn01.addOrReplaceChild("rHorn02a",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-0.8F, -3.0F, -0.8F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.2F, 0.0F, -0.17453292519943295F, 0.0F, -0.2617993877991494F));
var lHorn01=goatHead.addOrReplaceChild("lHorn01",CubeListBuilder.create().texOffs(23,0).addBox(-1.0F, -2.7F, -1.0F, 2, 4, 2),PartPose.offsetAndRotation(2.9F, -7.2F, -0.2F, -0.17453292519943295F, 0.13962634015954636F, 0.40142572795869574F));
var rCheekFur=goatHead.addOrReplaceChild("rCheekFur",CubeListBuilder.create().texOffs(61,54).mirror().addBox(-5.0F, -2.5F, 0.0F, 5, 5, 0),PartPose.offsetAndRotation(-2.4F, -3.0F, -0.3F, -0.6981317007977318F, 0.3490658503988659F, -0.4363323129985824F));
var torch01d=torch01a.addOrReplaceChild("torch01d",CubeListBuilder.create().texOffs(117,6).addBox(-0.8F, -3.8F, -0.2F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var torch01b=torch01a.addOrReplaceChild("torch01b",CubeListBuilder.create().texOffs(117,6).addBox(-0.8F, -3.8F, -0.8F, 1, 4, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var jawLower=goatHead.addOrReplaceChild("jawLower",CubeListBuilder.create().texOffs(48,5).addBox(-2.0F, -0.5F, -4.0F, 4, 1, 4),PartPose.offsetAndRotation(0.0F, -1.0F, -3.0F, -0.03490658503988659F, 0.0F, 0.0F));
var lHorn02a=lHorn01.addOrReplaceChild("lHorn02a",CubeListBuilder.create().texOffs(0,0).addBox(-0.8F, -3.0F, -0.8F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.2F, 0.0F, -0.17453292519943295F, 0.0F, 0.2617993877991494F));
var rightWing02=rightWing01.addOrReplaceChild("rightWing02",CubeListBuilder.create().texOffs(42,53).mirror().addBox(-1.0F, 0.0F, -1.0F, 2, 9, 2),PartPose.offsetAndRotation(-0.1F, 0.4F, 8.0F, 0.13962634015954636F, 0.0F, 0.0F));
var leftArm01=leftArm.addOrReplaceChild("leftArm01",CubeListBuilder.create().texOffs(61,19).addBox(-1.5F, -0.3F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(0.5F, 6.0F, -0.0F, -0.17453292519943295F, 0.0F, 0.0F));
var backLoincloth00=hips.addOrReplaceChild("backLoincloth00",CubeListBuilder.create().texOffs(92,0).addBox(-4.5F, 0.0F, -1.2F, 9, 8, 3),PartPose.offsetAndRotation(0.0F, 0.1F, 0.9F, 0.08726646259971647F, 0.0F, 0.0F));
var torch02a=torch01a.addOrReplaceChild("torch02a",CubeListBuilder.create().texOffs(115,12).addBox(-1.0F, -2.0F, -1.0F, 2, 2, 2),PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F,0,0,0));
var lHorn02c=lHorn02a.addOrReplaceChild("lHorn02c",CubeListBuilder.create().texOffs(0,0).addBox(-0.8F, -3.0F, -0.2F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var leftFeathers00=leftWing01.addOrReplaceChild("leftFeathers00",CubeListBuilder.create().texOffs(78,29).mirror().addBox(0.0F, -0.6F, -11.1F, 0, 10, 22),PartPose.offsetAndRotation(0.2F, 0.0F, 0.0F, -0.17453292519943295F, 0.0F, 0.0F));
var leftLeg02=leftLeg01.addOrReplaceChild("leftLeg02",CubeListBuilder.create().texOffs(0,44).addBox(-1.0F, 0.0F, -1.5F, 2, 8, 3),PartPose.offsetAndRotation(0.0F, 6.0F, 0.2F, -0.6108652381980153F, 0.0F, 0.10471975511965977F));
var leftWing02=leftWing01.addOrReplaceChild("leftWing02",CubeListBuilder.create().texOffs(42,53).addBox(-1.0F, 0.0F, -1.0F, 2, 9, 2),PartPose.offsetAndRotation(0.1F, 0.4F, 8.0F, 0.13962634015954636F, 0.0F, 0.0F));
var lCheekFur=goatHead.addOrReplaceChild("lCheekFur",CubeListBuilder.create().texOffs(61,54).addBox(0.0F, -2.5F, 0.0F, 5, 5, 0),PartPose.offsetAndRotation(2.4F, -3.0F, -0.3F, -0.6981317007977318F, -0.3490658503988659F, 0.4363323129985824F));
var rHorn02c=rHorn02a.addOrReplaceChild("rHorn02c",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-0.8F, -3.0F, -0.2F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var torch03d=torch02a.addOrReplaceChild("torch03d",CubeListBuilder.create().texOffs(122,10).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.6F, -1.5F, 0.6F, -0.24434609527920614F, -0.20943951023931953F, 0.2792526803190927F));
var leftHoof=leftLeg02.addOrReplaceChild("leftHoof",CubeListBuilder.create().texOffs(0,55).addBox(-1.5F, 0.0F, -2.8F, 3, 2, 4),PartPose.offsetAndRotation(0.0F, 7.9F, 0.0F,0,0,0));
var rightFeathers00=rightWing01.addOrReplaceChild("rightFeathers00",CubeListBuilder.create().texOffs(78,29).addBox(0.0F, -0.6F, -11.1F, 0, 10, 22),PartPose.offsetAndRotation(-0.2F, 0.0F, 0.0F, -0.17453292519943295F, 0.0F, 0.0F));
var torch03b=torch02a.addOrReplaceChild("torch03b",CubeListBuilder.create().texOffs(122,6).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-0.6F, -1.5F, -0.6F, 0.24434609527920614F, -0.20943951023931953F, -0.2792526803190927F));
var torch03c=torch02a.addOrReplaceChild("torch03c",CubeListBuilder.create().texOffs(122,10).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(-0.6F, -1.5F, 0.6F, -0.24434609527920614F, 0.13962634015954636F, -0.2792526803190927F));
var rHorn03a=rHorn02a.addOrReplaceChild("rHorn03a",CubeListBuilder.create().texOffs(0,4).mirror().addBox(-0.7F, -3.0F, -0.7F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, -0.10471975511965977F, 0.0F, -0.17453292519943295F));
var rHorn04=rHorn03a.addOrReplaceChild("rHorn04",CubeListBuilder.create().texOffs(4,0).mirror().addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.8F, 0.0F, 0.05235987755982988F, 0.0F, -0.13962634015954636F));
var rightLeg01=rightLeg.addOrReplaceChild("rightLeg01",CubeListBuilder.create().texOffs(0,32).mirror().addBox(-1.5F, 0.0F, -2.0F, 3, 8, 4),PartPose.offsetAndRotation(-0.5F, 7.4F, -1.7F, 0.9075712110370513F, 0.13962634015954636F, 0.0F));
var rHorn02b=rHorn02a.addOrReplaceChild("rHorn02b",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-0.2F, -3.0F, -0.8F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn03a=lHorn02a.addOrReplaceChild("lHorn03a",CubeListBuilder.create().texOffs(0,4).addBox(-0.7F, -3.0F, -0.7F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, -0.10471975511965977F, 0.0F, 0.17453292519943295F));
var leftFeathers01=leftWing02.addOrReplaceChild("leftFeathers01",CubeListBuilder.create().texOffs(78,2).mirror().addBox(0.0F, -0.6F, -14.9F, 0, 30, 18),PartPose.offsetAndRotation(-0.1F, 2.3F, 0.0F, -0.4363323129985824F, 0.0F, 0.0F));
var rHorn03d=rHorn02a.addOrReplaceChild("rHorn03d",CubeListBuilder.create().texOffs(0,0).mirror().addBox(-0.2F, -3.0F, -0.2F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var leftWing03=leftWing02.addOrReplaceChild("leftWing03",CubeListBuilder.create().texOffs(51,52).addBox(-0.5F, 0.0F, -0.5F, 1, 11, 1),PartPose.offsetAndRotation(0.0F, 8.6F, 0.2F, -0.47123889803846897F, 0.0F, 0.0F));
var rHorn03b=rHorn03a.addOrReplaceChild("rHorn03b",CubeListBuilder.create().texOffs(0,4).mirror().addBox(-0.3F, -3.0F, -0.7F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var torch03a=torch02a.addOrReplaceChild("torch03a",CubeListBuilder.create().texOffs(122,6).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.6F, -1.5F, -0.6F, 0.24434609527920614F, 0.13962634015954636F, 0.2792526803190927F));
var lHorn03d=lHorn02a.addOrReplaceChild("lHorn03d",CubeListBuilder.create().texOffs(0,0).addBox(-0.2F, -3.0F, -0.2F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rightLeg02=rightLeg01.addOrReplaceChild("rightLeg02",CubeListBuilder.create().texOffs(0,44).mirror().addBox(-1.0F, 0.0F, -1.5F, 2, 8, 3),PartPose.offsetAndRotation(0.0F, 6.0F, 0.2F, -0.6108652381980153F, 0.0F, -0.10471975511965977F));
var rHoof=rightLeg02.addOrReplaceChild("rHoof",CubeListBuilder.create().texOffs(0,55).mirror().addBox(-1.5F, 0.0F, -2.8F, 3, 2, 4),PartPose.offsetAndRotation(0.0F, 7.9F, 0.0F,0,0,0));
var beard=jawLower.addOrReplaceChild("beard",CubeListBuilder.create().texOffs(18,59).addBox(-1.5F, 0.0F, -1.0F, 3, 3, 2),PartPose.offsetAndRotation(0.0F, 0.3F, -2.4F, -0.03490658503988659F, 0.0F, 0.0F));
var rightFeathers01=rightWing02.addOrReplaceChild("rightFeathers01",CubeListBuilder.create().texOffs(78,2).addBox(0.0F, -0.6F, -14.9F, 0, 30, 18),PartPose.offsetAndRotation(0.1F, 2.3F, 0.0F, -0.4363323129985824F, 0.0F, 0.0F));
var lHorn03c=lHorn03a.addOrReplaceChild("lHorn03c",CubeListBuilder.create().texOffs(0,4).addBox(-0.7F, -3.0F, -0.3F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var backLoincloth01=backLoincloth00.addOrReplaceChild("backLoincloth01",CubeListBuilder.create().texOffs(89,12).addBox(-4.0F, 0.05F, -1.0F, 8, 4, 2),PartPose.offsetAndRotation(0.0F, 7.8F, 0.7F, -0.08726646259971647F, 0.0F, 0.0F));
var rHorn03c=rHorn03a.addOrReplaceChild("rHorn03c",CubeListBuilder.create().texOffs(0,4).mirror().addBox(-0.7F, -3.0F, -0.3F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn03b=lHorn03a.addOrReplaceChild("lHorn03b",CubeListBuilder.create().texOffs(0,4).addBox(-0.3F, -3.0F, -0.7F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn02b=lHorn02a.addOrReplaceChild("lHorn02b",CubeListBuilder.create().texOffs(0,0).addBox(-0.2F, -3.0F, -0.8F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var rHorn05=rHorn04.addOrReplaceChild("rHorn05",CubeListBuilder.create().texOffs(4,4).mirror().addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.05235987755982988F, 0.0F, 0.13962634015954636F));
var lHorn04=lHorn03a.addOrReplaceChild("lHorn04",CubeListBuilder.create().texOffs(4,0).addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, -2.8F, 0.0F, 0.05235987755982988F, 0.0F, 0.13962634015954636F));
var rightWing03=rightWing02.addOrReplaceChild("rightWing03",CubeListBuilder.create().texOffs(51,52).mirror().addBox(-0.5F, 0.0F, -0.5F, 1, 11, 1),PartPose.offsetAndRotation(0.0F, 8.6F, 0.2F, -0.47123889803846897F, 0.0F, 0.0F));
var rHorn03d_1=rHorn03a.addOrReplaceChild("rHorn03d_1",CubeListBuilder.create().texOffs(0,4).mirror().addBox(-0.3F, -3.0F, -0.3F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn03d_1=lHorn03a.addOrReplaceChild("lHorn03d_1",CubeListBuilder.create().texOffs(0,4).addBox(-0.3F, -3.0F, -0.3F, 1, 3, 1),PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F,0,0,0));
var lHorn05=lHorn04.addOrReplaceChild("lHorn05",CubeListBuilder.create().texOffs(4,4).addBox(-0.5F, -2.0F, -0.5F, 1, 2, 1),PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, 0.05235987755982988F, 0.0F, -0.13962634015954636F));
return LayerDefinition.create(mesh,128,64);}
@Override
	public void renderToBuffer(PoseStack m, VertexConsumer v, int light, int overlay, float r, float g, float b, float a) { body.render(m,v,light,overlay,r,g,b,a); }

	@Override
	public void setupAnim(BaphometEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		this.goatHead.yRot = netHeadYaw * 0.017453292F;

		if (flag) {
			this.goatHead.xRot = -((float) Math.PI / 4F);
		} else {
			this.goatHead.xRot = headPitch * 0.017453292F;
		}

		this.body.yRot = 0.0F;
		float f = 1.0F;

		if (flag) {
			f = (float) (entity.getDeltaMovement().x * entity.getDeltaMovement().x + entity.getDeltaMovement().y * entity.getDeltaMovement().y + entity.getDeltaMovement().z * entity.getDeltaMovement().z);
			f = f / 0.2F;
			f = f * f * f;
		}

		if (f < 1.0F) {
			f = 1.0F;
		}

		float swingMod = 0.3F;
		this.leftLeg.xRot = Mth.sin(limbSwing * 0.8665F + (float) Math.PI) * swingMod * limbSwingAmount - 0.26F;
		this.rightLeg.xRot = Mth.cos(limbSwing * 0.8665F) * swingMod * limbSwingAmount - 0.26F;


		this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 2.0F * limbSwingAmount * 0.5F / f;
		this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F / f;
		this.rightArm.zRot = 0.10000736613927509F;
		this.leftArm.zRot = -0.10000736613927509F;

		if (this.riding) {
			this.rightArm.xRot += -((float) Math.PI / 5F);
			this.leftArm.xRot += -((float) Math.PI / 5F);
			this.rightLeg.xRot = -1.4137167F;
			this.rightLeg.yRot = ((float) Math.PI / 10F);
			this.rightLeg.zRot = 0.07853982F;
			this.leftLeg.xRot = -1.4137167F;
			this.leftLeg.yRot = -((float) Math.PI / 10F);
			this.leftLeg.zRot = -0.07853982F;
		}

		this.rightArm.yRot = 0.0F;
		this.rightArm.zRot = 0.0F;

		switch (this.leftArmPose) {
			case EMPTY:
				this.leftArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - 0.9424779F;
				this.leftArm.yRot = 0.5235988F;
				break;
			case ITEM:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.leftArm.yRot = 0.0F;
		}

		switch (this.rightArmPose) {
			case EMPTY:
				this.rightArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - 0.9424779F;
				this.rightArm.yRot = -0.5235988F;
				break;
			case ITEM:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - ((float) Math.PI / 10F);
				this.rightArm.yRot = 0.0F;
		}

		if (this.attackTime > 0.0F) {
			HumanoidArm enumhandside = this.getAttackArm(entity);
			ModelPart modelrenderer = this.getArm(enumhandside);
			float f1 = this.attackTime;
			this.body.yRot = Mth.sin(Mth.sqrt(f1) * ((float) Math.PI * 2F)) * 0.2F;

			if (enumhandside == HumanoidArm.LEFT) {
				this.body.yRot *= -1.0F;
			}

			this.rightArm.z = Mth.sin(this.body.yRot) * 5.0F;
			this.rightArm.x = -Mth.cos(this.body.yRot) * 5.0F;
			this.leftArm.z = -Mth.sin(this.body.yRot) * 5.0F;
			this.leftArm.x = Mth.cos(this.body.yRot) * 5.0F;
			this.rightArm.yRot += this.body.yRot;
			this.leftArm.yRot += this.body.yRot;
			this.leftArm.xRot += this.body.yRot;
			f1 = 1.0F - this.attackTime;
			f1 = f1 * f1;
			f1 = f1 * f1;
			f1 = 1.0F - f1;
			float f2 = Mth.sin(f1 * (float) Math.PI);
			float f3 = Mth.sin(this.attackTime * (float) Math.PI) * -(this.goatHead.xRot - 0.7F) * 0.75F;
			modelrenderer.xRot = (float) ((double) modelrenderer.xRot - ((double) f2 * 1.2D + (double) f3));
			modelrenderer.yRot += this.body.yRot * 2.0F;
			modelrenderer.zRot += Mth.sin(this.attackTime * (float) Math.PI) * -0.4F;
		}


		this.body.xRot = 0.0F;
		this.goatHead.y = 0.0F;

		this.rightArm.zRot += Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.leftArm.zRot -= Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F;
		this.rightArm.xRot += Mth.sin(ageInTicks * 0.067F) * 0.05F;
		this.leftArm.xRot -= Mth.sin(ageInTicks * 0.067F) * 0.05F;

		if (this.rightArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.rightArm.yRot = -0.1F + this.goatHead.yRot;
			this.leftArm.yRot = 0.1F + this.goatHead.yRot + 0.4F;
			this.rightArm.xRot = -((float) Math.PI / 2F) + this.goatHead.xRot;
			this.leftArm.xRot = -((float) Math.PI / 2F) + this.goatHead.xRot;
		} else if (this.leftArmPose == HumanoidModel.ArmPose.BOW_AND_ARROW) {
			this.rightArm.yRot = -0.1F + this.goatHead.yRot - 0.4F;
			this.leftArm.yRot = 0.1F + this.goatHead.yRot;
			this.rightArm.xRot = -((float) Math.PI / 2F) + this.goatHead.xRot;
			this.leftArm.xRot = -((float) Math.PI / 2F) + this.goatHead.xRot;
		}

		
	}

	@Override
	public void translateToHand(HumanoidArm side, PoseStack matrices) { matrices.translate(0,-.38,0); getArm(side).translateAndRotate(matrices); }

	
}

