package com.bewitchment.client;
import com.bewitchment.entity.HellhoundEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class HellhoundRenderer extends MobRenderer<HellhoundEntity,LegacyHellhoundModel>{
    public HellhoundRenderer(EntityRendererProvider.Context context){super(context,new LegacyHellhoundModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(HellhoundEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/hellhound_"+entity.skin()+".png");}
    @Override protected void scale(HellhoundEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){pose.scale(1.3F,1.3F,1.3F);}
}