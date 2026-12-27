package com.bewitchment.client;
import com.bewitchment.entity.OwlEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class OwlRenderer extends MobRenderer<OwlEntity,LegacyOwlModel>{
    public OwlRenderer(EntityRendererProvider.Context context){super(context,new LegacyOwlModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(OwlEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/owl_"+entity.skin()+".png");}
    @Override protected void scale(OwlEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){float size=entity.isBaby()?.4F:.6F;pose.scale(size,size,size);}
}