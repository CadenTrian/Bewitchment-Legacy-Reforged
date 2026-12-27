package com.bewitchment.client.model.armor;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.*;
/** Legacy Tabula geometry converted to 1.18 mesh parts. */
public final class ModelWitchesArmor extends HumanoidModel<LivingEntity> {
    private static final java.util.Map<String,ModelWitchesArmor> CACHE=new java.util.HashMap<>();
    private ModelWitchesArmor(ModelPart root, EquipmentSlot slot, boolean pointed) {
        super(root);
        setAllVisible(false);
        head.visible = slot == EquipmentSlot.HEAD;
        head.getChild("hat1").visible = pointed;
        head.getChild("hood01").visible = !pointed;
        body.visible = leftArm.visible = rightArm.visible = slot == EquipmentSlot.CHEST;
        // Forge copies vanilla leggings visibility onto the torso after this model is selected.
        // The robe belongs to the chest piece, even when the wearer mixes clothing sets.
        body.getChild("robeBody").visible = slot == EquipmentSlot.CHEST;
        leftLeg.visible = rightLeg.visible = slot == EquipmentSlot.LEGS;
    }
    public static ModelWitchesArmor create(EquipmentSlot slot,boolean pointed){return CACHE.computeIfAbsent(slot.name()+pointed,key->new ModelWitchesArmor(layer().bakeRoot(),slot,pointed));}
    public static LayerDefinition layer(){var mesh=new MeshDefinition();var root=mesh.getRoot();
        var rightArm=root.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(40, 16).addBox(-3, -2, -2, 4, 12, 4),PartPose.offsetAndRotation(-5, 2, 0, 0, 0, 0.10000736613927509F));
        var rightLeg=root.addOrReplaceChild("right_leg",CubeListBuilder.create().texOffs(0, 16).addBox(-2, 0, -2, 4, 12, 4),PartPose.offsetAndRotation(-1.9F, 12, 0.1F, 0, 0, 0));
        var sleeveRight=rightArm.addOrReplaceChild("sleeveRight",CubeListBuilder.create().texOffs(47, 81).addBox(-3.5F, -2.4F, -2.5F, 5, 13, 5),PartPose.offsetAndRotation(0, -0.1F, 0, 0, 0, 0));
        var leftLeg=root.addOrReplaceChild("left_leg",CubeListBuilder.create().texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4),PartPose.offsetAndRotation(1.9F, 12, 0.1F, 0, 0, 0));
        var head=root.addOrReplaceChild("head",CubeListBuilder.create(),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0));
        var tunicLeftFront=leftLeg.addOrReplaceChild("tunicLeftFront",CubeListBuilder.create().texOffs(53, 65).addBox(0, 0, 0, 4, 10, 1),PartPose.offsetAndRotation(-1.99F, 0, -2.5F, -0.06981317007977318F, 0, 0));
        var tunicRightBack=rightLeg.addOrReplaceChild("tunicRightBack",CubeListBuilder.create().texOffs(53, 65).addBox(0, 0, 0, 4, 10, 1),PartPose.offsetAndRotation(2.01F, 0, 2.4F, 3.07177948351002F, 0, 3.141592653589793F));
        var tunicLeftMiddle=leftLeg.addOrReplaceChild("tunicLeftMiddle",CubeListBuilder.create().texOffs(23, 65).addBox(-0.5F, 0, 0, 5, 10, 2),PartPose.offsetAndRotation(2.51F, 0.1F, -2.1F, -0.10471975511965977F, -1.5707963267948966F, 0));
        var leftArm=root.addOrReplaceChild("left_arm",CubeListBuilder.create().texOffs(32, 48).addBox(-1, -2, -2, 4, 12, 4),PartPose.offsetAndRotation(5, 2, -0, 0, 0, -0.10000736613927509F));
        var tunicRightFront=rightLeg.addOrReplaceChild("tunicRightFront",CubeListBuilder.create().texOffs(53, 65).addBox(0, 0, -1, 4, 10, 1),PartPose.offsetAndRotation(2.01F, 0, -2.6F, -3.07177948351002F, 0, 3.141592653589793F));
        var shoulderRight=sleeveRight.addOrReplaceChild("shoulderRight",CubeListBuilder.create().texOffs(0, 68).addBox(-1.2F, -2.9F, -3, 5, 5, 6),PartPose.offsetAndRotation(0, 0, 0, 0, 3.141592653589793F, -0.08726646259971647F));
        var hood01=head.addOrReplaceChild("hood01",CubeListBuilder.create().texOffs(70, 0).addBox(-4.5F, -9, -4.7F, 9, 9, 10),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0));
        var body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16, 16).addBox(-4, 0, -2, 8, 12, 4),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0));
        var hoodFringeR03=hood01.addOrReplaceChild("hoodFringeR03",CubeListBuilder.create().texOffs(97, 33).mirror().addBox(0, -0.9F, -5.37F, 5, 2, 10),PartPose.offsetAndRotation(-5.15F, -0.7F, 0.1F, 0, 0, 0.3141592653589793F));
        var hat1=head.addOrReplaceChild("hat1",CubeListBuilder.create().texOffs(49, 111).addBox(-4.5F, -10.5F, -4.5F, 9, 5, 9),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0));
        var hoodFringe01=hood01.addOrReplaceChild("hoodFringe01",CubeListBuilder.create().texOffs(66, 0).addBox(-3, -8.9F, -5.4F, 6, 2, 1),PartPose.offsetAndRotation(0, 0, 0.1F, 0, 0, 0));
        var tunicDroopLeftMiddle=tunicLeftMiddle.addOrReplaceChild("tunicDroopLeftMiddle",CubeListBuilder.create().texOffs(23, 77).addBox(-0.5F, 0, -1, 5, 2, 2),PartPose.offsetAndRotation(-0.01F, 9.9F, 1, -0.2617993877991494F, 0, 0));
        var tunicRightMiddle=rightLeg.addOrReplaceChild("tunicRightMiddle",CubeListBuilder.create().texOffs(23, 65).addBox(-0.5F, 0, -2, 5, 10, 2),PartPose.offsetAndRotation(-2.51F, -0.1F, -2.1F, 0.10471975511965977F, -1.5707963267948966F, 0));
        var hoodFringeR04=hood01.addOrReplaceChild("hoodFringeR04",CubeListBuilder.create().texOffs(57, 20).mirror().addBox(-0.9F, -1, -5.38F, 4, 2, 11),PartPose.offsetAndRotation(-2.7F, -8.4F, 0.1F, 0, 0, -0.3141592653589793F));
        var hoodShade=hood01.addOrReplaceChild("hoodShade",CubeListBuilder.create().texOffs(105, 0).addBox(-4, 0, 0, 8, 8, 0),PartPose.offsetAndRotation(0, -7.3F, -5.2F, 0.05235987755982988F, 0, 0));
        var tunicDroopLeftFront=tunicLeftFront.addOrReplaceChild("tunicDroopLeftFront",CubeListBuilder.create().texOffs(53, 77).addBox(0, 0, -1, 4, 2, 1),PartPose.offsetAndRotation(-0.01F, 10, 1, -0.2617993877991494F, 0, 0));
        var tunicDroopRightBack=tunicRightBack.addOrReplaceChild("tunicDroopRightBack",CubeListBuilder.create().texOffs(53, 77).addBox(0, 0, -1, 4, 2, 1),PartPose.offsetAndRotation(-0.01F, 10, 1, -0.2617993877991494F, 0, 0));
        var hoodFringeR02=hood01.addOrReplaceChild("hoodFringeR02",CubeListBuilder.create().texOffs(97, 19).mirror().addBox(-1, -0.5F, -5.38F, 1, 2, 10),PartPose.offsetAndRotation(-4.85F, -1.2F, 0.1F, 0, 0, -0.20943951023931953F));
        var tunicDroopRightFront=tunicRightFront.addOrReplaceChild("tunicDroopRightFront",CubeListBuilder.create().texOffs(53, 77).addBox(0, 0, 0, 4, 2, 1),PartPose.offsetAndRotation(-0.01F, 10, -1, 0.2617993877991494F, 0, 0));
        var sleeveDroopRight=sleeveRight.addOrReplaceChild("sleeveDroopRight",CubeListBuilder.create().texOffs(49, 100).addBox(-4.5F, -4, 0, 5, 4, 2),PartPose.offsetAndRotation(1.01F, 10.65F, 2.2F, 0.5235987755982988F, 0, 0));
        var hoodFringeL01=hood01.addOrReplaceChild("hoodFringeL01",CubeListBuilder.create().texOffs(77, 24).addBox(0, -0.3F, -5.39F, 2, 8, 10),PartPose.offsetAndRotation(1.9F, -8.2F, 0.1F, 0, 0, -0.2792526803190927F));
        var tunicLeftBack=leftLeg.addOrReplaceChild("tunicLeftBack",CubeListBuilder.create().texOffs(53, 65).addBox(0, 0, -1, 4, 10, 1),PartPose.offsetAndRotation(-1.99F, 0, 2.4F, 0.06981317007977318F, 0, 0));
        var hoodFringeL04=hood01.addOrReplaceChild("hoodFringeL04",CubeListBuilder.create().texOffs(57, 20).addBox(-3.2F, -1, -5.38F, 4, 2, 11),PartPose.offsetAndRotation(2.7F, -8.4F, 0.1F, 0, 0, 0.3141592653589793F));
        var hat2=hat1.addOrReplaceChild("hat2",CubeListBuilder.create().texOffs(87, 114).addBox(-3, -4, 0, 6, 4, 6),PartPose.offsetAndRotation(0, -10.5F, -3, -0.2617993877991494F, 0, 0));
        var tunicDroopLeftBack=tunicLeftBack.addOrReplaceChild("tunicDroopLeftBack",CubeListBuilder.create().texOffs(53, 77).addBox(0, 0, 0, 4, 2, 1),PartPose.offsetAndRotation(-0.01F, 10, -1, 0.2617993877991494F, 0, 0));
        var hoodFringeR01=hood01.addOrReplaceChild("hoodFringeR01",CubeListBuilder.create().texOffs(77, 24).mirror().addBox(-2, -0.3F, -5.39F, 2, 8, 10),PartPose.offsetAndRotation(-1.9F, -8.2F, 0.1F, 0, 0, 0.2792526803190927F));
        var hoodPipe01=hood01.addOrReplaceChild("hoodPipe01",CubeListBuilder.create().texOffs(65, 43).addBox(-3, -2.5F, 0, 6, 6, 4),PartPose.offsetAndRotation(0, -7, 4.2F, -0.40142572795869574F, 0, 0));
        var sleeveLeft=leftArm.addOrReplaceChild("sleeveLeft",CubeListBuilder.create().texOffs(47, 81).mirror().addBox(-1.5F, -2.1F, -2.5F, 5, 13, 5),PartPose.offsetAndRotation(0, -0.1F, 0, 0, 0, 0));
        var hoodFringeL02=hood01.addOrReplaceChild("hoodFringeL02",CubeListBuilder.create().texOffs(97, 19).addBox(0, -0.5F, -5.38F, 1, 2, 10),PartPose.offsetAndRotation(4.85F, -1.2F, 0.1F, 0, 0, 0.20943951023931953F));
        var sleeveLeft_1=sleeveLeft.addOrReplaceChild("sleeveLeft_1",CubeListBuilder.create().texOffs(49, 100).addBox(-2.5F, -4, 0, 5, 4, 2),PartPose.offsetAndRotation(0.99F, 10.95F, 2.2F, 0.5235987755982988F, 0, 0));
        var hoodFringeL03=hood01.addOrReplaceChild("hoodFringeL03",CubeListBuilder.create().texOffs(97, 33).addBox(-5, -0.9F, -5.37F, 5, 2, 10),PartPose.offsetAndRotation(5.15F, -0.7F, 0.1F, 0, 0, -0.3141592653589793F));
        var hat3=hat2.addOrReplaceChild("hat3",CubeListBuilder.create().texOffs(110, 112).addBox(-3, -4, 0, 3, 4, 3),PartPose.offsetAndRotation(1.4F, -4, 1.5F, -0.3490658503988659F, 0, 0));
        var robeBody=body.addOrReplaceChild("robeBody",CubeListBuilder.create().texOffs(3, 81).addBox(-4.5F, -0.01F, -2.5F, 9, 12, 5),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0));
        var tunicDroopRightMiddle=tunicRightMiddle.addOrReplaceChild("tunicDroopRightMiddle",CubeListBuilder.create().texOffs(23, 77).addBox(-0.5F, 0, -1, 5, 2, 2),PartPose.offsetAndRotation(-0.01F, 9.9F, -1, 0.2617993877991494F, 0, 0));
        var hatWing=hat1.addOrReplaceChild("hatWing",CubeListBuilder.create().texOffs(0, 112).addBox(-6, 0, -6, 12, 1, 12),PartPose.offsetAndRotation(0, -6, 0, 0.03490658503988659F, 0, 0.06981317007977318F));
        var hoodPipe02=hoodPipe01.addOrReplaceChild("hoodPipe02",CubeListBuilder.create().texOffs(65, 54).addBox(-2, -2, 0, 4, 4, 4),PartPose.offsetAndRotation(0, -0.3F, 3.1F, -0.45378560551852565F, 0, 0));
        var shoulderLeft=sleeveLeft.addOrReplaceChild("shoulderLeft",CubeListBuilder.create().texOffs(0, 68).addBox(-1.2F, -2.5F, -3, 5, 5, 6),PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.08726646259971647F));
        root.addOrReplaceChild("hat",CubeListBuilder.create(),PartPose.ZERO);return LayerDefinition.create(mesh,128,128); } }
