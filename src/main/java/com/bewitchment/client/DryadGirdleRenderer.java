package com.bewitchment.client;

import com.bewitchment.client.model.bauble.ModelGirdleOfTheDryad;
import com.bewitchment.client.model.bauble.ModelGirdleOfTheDryadArmor;
import com.bewitchment.item.BarkArmor;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public final class DryadGirdleRenderer implements ICurioRenderer {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "bewitchment", "textures/models/bauble/girdle_of_the_dryad.png");
    private final ModelGirdleOfTheDryad bare = new ModelGirdleOfTheDryad();
    private final ModelGirdleOfTheDryadArmor armored = new ModelGirdleOfTheDryadArmor();

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack stack, SlotContext context, PoseStack pose, RenderLayerParent<T, M> parent,
            MultiBufferSource buffer, int light, float limbSwing, float limbSwingAmount,
            float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (context.entity().isInvisible() || !(parent.getModel() instanceof HumanoidModel<?> body)) return;
        int bark = BarkArmor.get(stack);
        bare.bark = bark;
        armored.bark = bark;
        var model = context.entity().getItemBySlot(EquipmentSlot.CHEST).isEmpty() ? bare : armored;
        pose.pushPose();
        try {
            body.body.translateAndRotate(pose);
            model.renderToBuffer(pose, buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),
                    light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        } finally {
            pose.popPose();
        }
    }
}