package com.bewitchment.client;
import com.bewitchment.entity.BaphometEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class BaphometRenderer extends MobRenderer<BaphometEntity,LegacyBaphometModel> {
    public BaphometRenderer(EntityRendererProvider.Context context){super(context,new LegacyBaphometModel(),.3F);addLayer(new net.minecraft.client.renderer.entity.layers.ItemInHandLayer<>(this, context.getItemInHandRenderer()));}
    @Override public ResourceLocation getTextureLocation(BaphometEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/baphomet.png");}
    @Override protected void scale(BaphometEntity entity,com.mojang.blaze3d.vertex.PoseStack matrices,float partial){matrices.scale(1.25F,1.25F,1.25F);}
}
