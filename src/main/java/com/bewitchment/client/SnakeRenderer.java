package com.bewitchment.client;
import com.bewitchment.entity.SnakeEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class SnakeRenderer extends MobRenderer<SnakeEntity,LegacySnakeModel>{
    public SnakeRenderer(EntityRendererProvider.Context context){super(context,new LegacySnakeModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(SnakeEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/snake_"+entity.skin()+".png");}
    @Override protected void scale(SnakeEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){float size=entity.isBaby()?.3F:.5F;pose.scale(size,size,size);}
}