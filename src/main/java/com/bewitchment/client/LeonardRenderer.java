package com.bewitchment.client;

import com.bewitchment.entity.LeonardEntity;

import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;

public final class LeonardRenderer extends MobRenderer<LeonardEntity, LegacyLeonardModel> {
    public LeonardRenderer(EntityRendererProvider.Context context) {
        super(context, new LegacyLeonardModel(), .3F);
        addLayer(new net.minecraft.client.renderer.entity.layers.ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(LeonardEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("bewitchment", "textures/entity/leonard.png");
    }

    @Override
    protected void scale(
            LeonardEntity entity, com.mojang.blaze3d.vertex.PoseStack pose, float partial) {
        pose.scale(1.5F, 1.5F, 1.5F);
    }
}
