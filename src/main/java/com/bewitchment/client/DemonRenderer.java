package com.bewitchment.client;
import com.bewitchment.entity.DemonEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class DemonRenderer extends MobRenderer<DemonEntity,LegacyDemonModel>{
    public DemonRenderer(EntityRendererProvider.Context context){super(context,new LegacyDemonModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(DemonEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/demon_"+entity.skin()+".png");}
    @Override protected void scale(DemonEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){pose.scale(1.4F,1.4F,1.4F);}
}
