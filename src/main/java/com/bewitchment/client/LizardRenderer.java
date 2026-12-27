package com.bewitchment.client;
import com.bewitchment.entity.LizardEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class LizardRenderer extends MobRenderer<LizardEntity,LegacyLizardModel>{
    public LizardRenderer(EntityRendererProvider.Context context){super(context,new LegacyLizardModel(),.1F);}
    @Override public ResourceLocation getTextureLocation(LizardEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/lizard_"+entity.skin()+".png");}
    @Override protected void scale(LizardEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){float size=entity.isBaby()?.1F:.2F;pose.scale(size,size,size);}
}