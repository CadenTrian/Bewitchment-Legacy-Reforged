package com.bewitchment.client;

import com.bewitchment.entity.ImpEntity;

import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;

public final class ImpRenderer extends MobRenderer<ImpEntity, LegacyImpModel> {
    public ImpRenderer(EntityRendererProvider.Context context) {
        super(context, new LegacyImpModel(), .3F);
    }

    @Override
    public ResourceLocation getTextureLocation(ImpEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(
                "bewitchment", "textures/entity/imp_" + entity.skin() + ".png");
    }

    @Override
    protected void scale(
            ImpEntity entity, com.mojang.blaze3d.vertex.PoseStack pose, float partial) {
        pose.scale(.9F, .9F, .9F);
    }
}
