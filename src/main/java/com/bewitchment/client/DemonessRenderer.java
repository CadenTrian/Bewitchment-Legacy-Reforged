package com.bewitchment.client;
import com.bewitchment.entity.DemonEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class DemonessRenderer extends MobRenderer<DemonEntity,LegacyDemonessModel>{
    public DemonessRenderer(EntityRendererProvider.Context context){super(context,new LegacyDemonessModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(DemonEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/demoness_"+entity.skin()+".png");}
    @Override protected void scale(DemonEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){pose.scale(1.4F,1.4F,1.4F);}
}

