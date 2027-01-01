package com.bewitchment.client;
import com.bewitchment.entity.CleaverEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
public final class CleaverRenderer extends MobRenderer<CleaverEntity,LegacyCleaverModel> {
    public CleaverRenderer(EntityRendererProvider.Context context){
        super(context,new LegacyCleaverModel(),.3F);
        addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        addLayer(new HumanoidArmorLayer<CleaverEntity,LegacyCleaverModel,HumanoidModel<CleaverEntity>>(
            this,new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
            new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)),
            context.getModelManager()){
            @Override protected void setPartVisibility(HumanoidModel<CleaverEntity> armor,EquipmentSlot slot){
                super.setPartVisibility(armor,slot);
                if(slot==EquipmentSlot.HEAD){armor.head.y-=6.4F;armor.hat.y-=6.4F;}
                if(slot==EquipmentSlot.CHEST){armor.body.y-=4.8F;armor.leftArm.y-=4.8F;armor.rightArm.y-=4.8F;}
                if(slot==EquipmentSlot.LEGS || slot==EquipmentSlot.FEET)armor.setAllVisible(false);
            }
        });
    }
    @Override public ResourceLocation getTextureLocation(CleaverEntity entity){
        return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/cleaver"+(entity.skin()==1?"_2":"")+".png");
    }
}