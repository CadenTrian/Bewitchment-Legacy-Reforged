package com.bewitchment.client.model.bauble;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
// Geometry preserved from the MIT-licensed legacy Dryad Girdle model.
public class ModelGirdleOfTheDryadArmor extends Model {
    private final ModelPart barkBack3c;
    private final ModelPart rootLeft1;
    private final ModelPart barkfront3a;
    private final ModelPart barkfront2a;
    private final ModelPart barkBack3a;
    private final ModelPart barkfront1c;
    private final ModelPart rootLeft3;
    private final ModelPart barkfront2c;
    private final ModelPart belt4;
    private final ModelPart barkBack1a;
    private final ModelPart barkBack1b;
    private final ModelPart barkfront3d;
    private final ModelPart barkfront2b;
    private final ModelPart barkBack1c;
    private final ModelPart barkfront1a;
    private final ModelPart rootRight1;
    private final ModelPart belt1;
    private final ModelPart barkfront3c;
    private final ModelPart rootLeft2;
    private final ModelPart barkBack2c;
    private final ModelPart barkfront1b;
    private final ModelPart barkfront3b;
    private final ModelPart rootRight2;
    private final ModelPart barkBack2a;
    private final ModelPart belt3;
    private final ModelPart barkBack3b;
    private final ModelPart barkBack3d;
    private final ModelPart rootRight3;
    private final ModelPart barkBack2b;
    private final ModelPart belt2;
    public ModelGirdleOfTheDryadArmor() {
        super(RenderType::entityCutoutNoCull);
        ModelPart root = layer().bakeRoot();
        this.barkBack3c = root.getChild("barkBack3a").getChild("barkBack3c");
        this.rootLeft1 = root.getChild("rootLeft1");
        this.barkfront3a = root.getChild("barkfront3a");
        this.barkfront2a = root.getChild("barkfront2a");
        this.barkBack3a = root.getChild("barkBack3a");
        this.barkfront1c = root.getChild("barkfront1a").getChild("barkfront1c");
        this.rootLeft3 = root.getChild("rootLeft3");
        this.barkfront2c = root.getChild("barkfront2a").getChild("barkfront2c");
        this.belt4 = root.getChild("belt4");
        this.barkBack1a = root.getChild("barkBack1a");
        this.barkBack1b = root.getChild("barkBack1a").getChild("barkBack1b");
        this.barkfront3d = root.getChild("barkfront3a").getChild("barkfront3d");
        this.barkfront2b = root.getChild("barkfront2a").getChild("barkfront2b");
        this.barkBack1c = root.getChild("barkBack1a").getChild("barkBack1c");
        this.barkfront1a = root.getChild("barkfront1a");
        this.rootRight1 = root.getChild("rootRight1");
        this.belt1 = root.getChild("belt1");
        this.barkfront3c = root.getChild("barkfront3a").getChild("barkfront3c");
        this.rootLeft2 = root.getChild("rootLeft1").getChild("rootLeft2");
        this.barkBack2c = root.getChild("barkBack2a").getChild("barkBack2c");
        this.barkfront1b = root.getChild("barkfront1a").getChild("barkfront1b");
        this.barkfront3b = root.getChild("barkfront3a").getChild("barkfront3b");
        this.rootRight2 = root.getChild("rootRight1").getChild("rootRight2");
        this.barkBack2a = root.getChild("barkBack2a");
        this.belt3 = root.getChild("belt3");
        this.barkBack3b = root.getChild("barkBack3a").getChild("barkBack3b");
        this.barkBack3d = root.getChild("barkBack3a").getChild("barkBack3d");
        this.rootRight3 = root.getChild("rootRight3");
        this.barkBack2b = root.getChild("barkBack2a").getChild("barkBack2b");
        this.belt2 = root.getChild("belt2");
    }
    private static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rootLeft1 = root.addOrReplaceChild("rootLeft1", CubeListBuilder.create().texOffs(21, 26).addBox(-2, -2, 0, 2, 2, 3), PartPose.offsetAndRotation(-0.5f, 5, 3.5f, 0.6108652381980153f, -0.2617993877991494f, 0));
        PartDefinition barkfront3a = root.addOrReplaceChild("barkfront3a", CubeListBuilder.create().texOffs(1, 18).addBox(-0.20000000298023224f, -3, -1, 2, 3, 1), PartPose.offsetAndRotation(1.190000057220459f, 5.050000190734863f, -3.190000057220459f, 0.26424285474405396f, -0.2609267198442009f, -0.020245818740567734f));
        PartDefinition barkfront2a = root.addOrReplaceChild("barkfront2a", CubeListBuilder.create().texOffs(1, 23).addBox(-0.20000000298023224f, -2, 0, 2, 2, 1), PartPose.offsetAndRotation(1.4800000190734863f, 7.050000190734863f, -4.159999847412109f, 0.0024434609631950343f, -0.2609267198442009f, -0.020245818740567734f));
        PartDefinition barkBack3a = root.addOrReplaceChild("barkBack3a", CubeListBuilder.create().texOffs(1, 18).addBox(-0.20000000298023224f, -3, -1, 2, 3, 1), PartPose.offsetAndRotation(-1.190000057220459f, 5.050000190734863f, 3.190000057220459f, -2.877349815490496f, 0.2609267198442009f, -3.1213467703507924f));
        PartDefinition rootLeft3 = root.addOrReplaceChild("rootLeft3", CubeListBuilder.create().texOffs(24, 1).addBox(-1, -1, 0, 1, 1, 2), PartPose.offsetAndRotation(-0.5f, 8, 4.5f, 0.5235987755982988f, -0.3490658503988659f, 0));
        PartDefinition barkfront2c = barkfront2a.addOrReplaceChild("barkfront2c", CubeListBuilder.create().texOffs(25, 14).addBox(-2, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-2.850585699081421f, 0.9393904209136963f, 0.8476096391677856f, -0.026075345208696685f, 0.43477582849948554f, 0.037526528018900884f));
        PartDefinition belt4 = root.addOrReplaceChild("belt4", CubeListBuilder.create().texOffs(1, 1).addBox(0, 0, 0, 8, 2, 0), PartPose.offsetAndRotation(-4.199999809265137f, 10, 2.200000047683716f, 0, 0, 0));
        PartDefinition barkBack1a = root.addOrReplaceChild("barkBack1a", CubeListBuilder.create().texOffs(1, 27).addBox(0, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-1.5f, 10.039999961853027f, 4, -3.087836480670435f, 0.1738347941644255f, -3.126233670951088f));
        PartDefinition barkBack1b = barkBack1a.addOrReplaceChild("barkBack1b", CubeListBuilder.create().texOffs(8, 26).addBox(-2.5f, -4, -0.5f, 3, 4, 1), PartPose.offsetAndRotation(-0.4055797755718231f, -0.020214997231960297f, 0.5788751840591431f, 0.035444551902461f, 0.1744255332284755f, 0.0061536955906296405f));
        PartDefinition barkfront3d = barkfront3a.addOrReplaceChild("barkfront3d", CubeListBuilder.create().texOffs(25, 21).addBox(-2, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-2.2878177165985107f, -2.080759048461914f, 0.3301289975643158f, -0.42063677337711863f, 0.2867452177299217f, -0.334097154017912f));
        PartDefinition barkfront2b = barkfront2a.addOrReplaceChild("barkfront2b", CubeListBuilder.create().texOffs(8, 20).addBox(-2.5f, -4, -1, 3, 4, 1), PartPose.offsetAndRotation(-0.23636749386787415f, -1.0835572481155396f, 0.9001429677009583f, 0.17746230252997924f, 0.26099494670237733f, 0.020280113181386308f));
        PartDefinition barkBack1c = barkBack1a.addOrReplaceChild("barkBack1c", CubeListBuilder.create().texOffs(17, 25).addBox(-2, -2, 0, 2, 2, 1), PartPose.offsetAndRotation(-2.954423189163208f, -0.01818085089325905f, 0.5206272006034851f, -0.01521546530367953f, 0.3488441755276304f, 0.012701799096916213f));
        PartDefinition barkfront1a = root.addOrReplaceChild("barkfront1a", CubeListBuilder.create().texOffs(1, 27).addBox(0, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(1.5f, 10.039999961853027f, -4, 0.0537561396298448f, -0.1738347941644255f, -0.015358897334326315f));
        PartDefinition rootRight1 = root.addOrReplaceChild("rootRight1", CubeListBuilder.create().texOffs(21, 26).addBox(0, -2, 0, 2, 2, 3), PartPose.offsetAndRotation(0.5f, 5, 3.5f, 0.6108652381980153f, 0.2617993877991494f, 0));
        PartDefinition belt1 = root.addOrReplaceChild("belt1", CubeListBuilder.create().texOffs(10, 2).addBox(0, 0, 0, 0, 2, 4), PartPose.offsetAndRotation(-4.199999809265137f, 10, -2.200000047683716f, 0, 0, 0));
        PartDefinition barkfront3c = barkfront3a.addOrReplaceChild("barkfront3c", CubeListBuilder.create().texOffs(1, 18).addBox(0, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-0.33642464876174927f, -3.142953634262085f, 0.07752383500337601f, 0.0035554643965062705f, 0.13856031006470126f, 0.5847116647128922f));
        PartDefinition rootLeft2 = rootLeft1.addOrReplaceChild("rootLeft2", CubeListBuilder.create().texOffs(24, 1).addBox(-1, -1, 0, 1, 1, 2), PartPose.offsetAndRotation(-0.5f, -0.5f, 3, 0.2617993877991494f, -0.3490658503988659f, 0));
        PartDefinition barkfront1b = barkfront1a.addOrReplaceChild("barkfront1b", CubeListBuilder.create().texOffs(8, 26).addBox(-2.5f, -4, -0.5f, 3, 4, 1), PartPose.offsetAndRotation(-0.4055797755718231f, -0.02021503821015358f, 0.5788751840591431f, 0.035444630965055866f, 0.1744255332284755f, 0.006153645656359201f));
        PartDefinition barkfront3b = barkfront3a.addOrReplaceChild("barkfront3b", CubeListBuilder.create().texOffs(16, 21).addBox(-2, -2, -1, 3, 2, 1), PartPose.offsetAndRotation(-2.2953593730926514f, 0.1996787041425705f, 0.800812304019928f, -0.15734130490134676f, 0.4286702320948563f, -0.08382216307240337f));
        PartDefinition rootRight2 = rootRight1.addOrReplaceChild("rootRight2", CubeListBuilder.create().texOffs(25, 1).addBox(0, -1, 0, 1, 1, 2), PartPose.offsetAndRotation(0.5f, -0.5f, 3, 0.2617993877991494f, 0.3490658503988659f, 0));
        PartDefinition barkBack2a = root.addOrReplaceChild("barkBack2a", CubeListBuilder.create().texOffs(1, 23).addBox(-0.20000000298023224f, -2, 0, 2, 2, 1), PartPose.offsetAndRotation(-1.4800000190734863f, 7.050000190734863f, 4.159999847412109f, -3.1391492032896458f, 0.2609267198442009f, -3.1213467703507924f));
        PartDefinition belt3 = root.addOrReplaceChild("belt3", CubeListBuilder.create().texOffs(1, 1).addBox(0, 0, 0, 8, 2, 0), PartPose.offsetAndRotation(-4.199999809265137f, 10, -2.200000047683716f, 0, 0, 0));
        PartDefinition barkBack3b = barkBack3a.addOrReplaceChild("barkBack3b", CubeListBuilder.create().texOffs(16, 21).addBox(-2, -2, -1, 3, 2, 1), PartPose.offsetAndRotation(-2.2953593730926514f, 0.199678435921669f, 0.8008123636245728f, -0.15734173766502388f, 0.42867029867388357f, -0.08382197165770001f));
        PartDefinition barkBack3d = barkBack3a.addOrReplaceChild("barkBack3d", CubeListBuilder.create().texOffs(25, 21).addBox(-2, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-2.2878174781799316f, -2.080759286880493f, 0.33012905716896057f, -0.1668814470057967f, 0.3618904690757106f, -0.3709979806610772f));
        PartDefinition rootRight3 = root.addOrReplaceChild("rootRight3", CubeListBuilder.create().texOffs(24, 1).addBox(0, -1, 0, 1, 1, 2), PartPose.offsetAndRotation(0.5f, 8, 4.5f, 0.5235987755982988f, 0.3490658503988659f, 0));
        PartDefinition barkBack2b = barkBack2a.addOrReplaceChild("barkBack2b", CubeListBuilder.create().texOffs(8, 20).addBox(-2.5f, -4, -1, 3, 4, 1), PartPose.offsetAndRotation(-0.2363673448562622f, -1.0835572481155396f, 0.900143027305603f, 0.17746230252997924f, 0.26099494670237733f, 0.02028021929171099f));
        PartDefinition belt2 = root.addOrReplaceChild("belt2", CubeListBuilder.create().texOffs(10, 2).addBox(0, 0, 0, 0, 2, 4), PartPose.offsetAndRotation(4.199999809265137f, 10, -2.200000047683716f, 0, 0, 0));
        PartDefinition barkBack3c = barkBack3a.addOrReplaceChild("barkBack3c", CubeListBuilder.create().texOffs(1, 13).addBox(-3, -2, 0, 5, 3, 1), PartPose.offsetAndRotation(-0.3364242613315582f, -3.142953634262085f, 0.07752387970685959f, -0.15854242384248612f, 0.33488954431075146f, 0.32152516945997495f));
        PartDefinition barkfront1c = barkfront1a.addOrReplaceChild("barkfront1c", CubeListBuilder.create().texOffs(17, 25).addBox(-2, -2, 0, 2, 2, 1), PartPose.offsetAndRotation(-2.954423189163208f, -0.01818070188164711f, 0.5199999809265137f, -0.015215062708624117f, 0.3488441755276304f, 0.012701695067186129f));
        PartDefinition barkBack2c = barkBack2a.addOrReplaceChild("barkBack2c", CubeListBuilder.create().texOffs(25, 14).addBox(-2, -3, 0, 2, 3, 1), PartPose.offsetAndRotation(-2.859649181365967f, 0.939050555229187f, 0.8518217206001282f, -0.026075313999777656f, 0.43477582849948554f, 0.037526698627658214f));
        return LayerDefinition.create(mesh, 32, 32);
    }
    public int bark;
    @Override public void renderToBuffer(PoseStack matrix, VertexConsumer vertices, int light, int overlay,
            float red, float green, float blue, float alpha) {
        render(matrix, vertices, light, overlay, red, green, blue, alpha, belt1, belt2, belt3, belt4);
        if (bark > 0) render(matrix, vertices, light, overlay, red, green, blue, alpha, barkBack1a, barkfront1a);
        if (bark > 1) render(matrix, vertices, light, overlay, red, green, blue, alpha, barkBack2a, barkfront2a);
        if (bark > 2) render(matrix, vertices, light, overlay, red, green, blue, alpha, barkBack3a, barkfront3a);
        if (bark > 3) render(matrix, vertices, light, overlay, red, green, blue, alpha, rootRight1, rootLeft1, rootRight3, rootLeft3);
    }
    private void render(PoseStack matrix, VertexConsumer vertices, int light, int overlay,
            float red, float green, float blue, float alpha, ModelPart... parts) {
        for (ModelPart part : parts) part.render(matrix, vertices, light, overlay, red, green, blue, alpha);
    }

}
