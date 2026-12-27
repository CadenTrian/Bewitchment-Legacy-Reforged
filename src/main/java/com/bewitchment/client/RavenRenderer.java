package com.bewitchment.client;
import com.bewitchment.entity.RavenEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class RavenRenderer extends MobRenderer<RavenEntity,LegacyRavenModel>{
    public RavenRenderer(EntityRendererProvider.Context context){super(context,new LegacyRavenModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(RavenEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/raven.png");}
    @Override protected void scale(RavenEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){float size=entity.isBaby()?.4F:.6F;pose.scale(size,size,size);}
}