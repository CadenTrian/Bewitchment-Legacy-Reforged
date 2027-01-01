package com.bewitchment.client;

import com.bewitchment.entity.CambionEntity;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

public final class CambionRenderer extends MobRenderer<CambionEntity, LegacyCambionModel> {
    private final LegacyCambionModel regular;
    private final LegacyCambionModel slim = new LegacyCambionModel(true);

    public CambionRenderer(EntityRendererProvider.Context context) {
        super(context, new LegacyCambionModel(false), .3F);
        regular = model;
        addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        addLayer(
                new HumanoidArmorLayer<
                        CambionEntity, LegacyCambionModel, HumanoidModel<CambionEntity>>(
                        this,
                        new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
                        new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)),
                        context.getModelManager()) {
                    @Override
                    protected void setPartVisibility(
                            HumanoidModel<CambionEntity> armor, EquipmentSlot slot) {
                        super.setPartVisibility(armor, slot);
                        if (slot == EquipmentSlot.HEAD) {
                            armor.head.y -= 1.6F;
                            armor.hat.y -= 1.6F;
                        }
                        if (slot == EquipmentSlot.CHEST) {
                            armor.body.y -= 1.6F;
                            armor.leftArm.y -= 1.6F;
                            armor.rightArm.y -= 1.6F;
                        }
                    }
                });
    }

    @Override
    public void render(
            CambionEntity entity,
            float yaw,
            float partial,
            com.mojang.blaze3d.vertex.PoseStack pose,
            net.minecraft.client.renderer.MultiBufferSource buffers,
            int light) {
        model = entity.skin() > 1 ? slim : regular;
        super.render(entity, yaw, partial, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(CambionEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(
                "bewitchment", "textures/entity/cambion_" + entity.skin() + ".png");
    }
}
