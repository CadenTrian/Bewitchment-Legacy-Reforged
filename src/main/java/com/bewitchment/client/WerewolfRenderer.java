package com.bewitchment.client;

import com.bewitchment.entity.WerewolfEntity;

import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;

public final class WerewolfRenderer extends MobRenderer<WerewolfEntity, LegacyWerewolfModel> {
    public WerewolfRenderer(EntityRendererProvider.Context context) {
        super(context, new LegacyWerewolfModel(), .3F);
        addLayer(
                new net.minecraft.client.renderer.entity.layers.RenderLayer<
                        WerewolfEntity, LegacyWerewolfModel>(this) {
                    @Override
                    public void render(
                            com.mojang.blaze3d.vertex.PoseStack pose,
                            net.minecraft.client.renderer.MultiBufferSource buffers,
                            int light,
                            WerewolfEntity entity,
                            float swing,
                            float amount,
                            float partial,
                            float age,
                            float yaw,
                            float pitch) {
                        var texture =
                                ResourceLocation.fromNamespaceAndPath(
                                        "bewitchment",
                                        "textures/entity/werewolf/werewolf_eyes.png");
                        // These legacy overlays require source alpha; additive eyes would
                        // illuminate transparent pixels.
                        getParentModel()
                                .renderToBuffer(
                                        pose,
                                        buffers.getBuffer(
                                                net.minecraft.client.renderer.RenderType
                                                        .entityTranslucent(texture)),
                                        15728640,
                                        net.minecraft.client.renderer.texture.OverlayTexture
                                                .NO_OVERLAY,
                                        1,
                                        1,
                                        1,
                                        1);
                    }
                });
    }

    @Override
    public ResourceLocation getTextureLocation(WerewolfEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(
                "bewitchment",
                "textures/entity/werewolf/werewolf_"
                        + com.bewitchment.entity.WerewolfRules.texture(entity.skin())
                        + ".png");
    }
}
