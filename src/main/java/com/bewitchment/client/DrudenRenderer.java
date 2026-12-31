package com.bewitchment.client;
import com.bewitchment.entity.DrudenEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.*;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
public final class DrudenRenderer extends MobRenderer<DrudenEntity,LegacyDrudenModel>{
    private static final ResourceLocation EYES=ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/drude_eyes.png");
    public DrudenRenderer(EntityRendererProvider.Context context){
        super(context,new LegacyDrudenModel(),.3F);
        addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        addLayer(new RenderLayer<DrudenEntity,LegacyDrudenModel>(this){
            @Override public void render(PoseStack pose,MultiBufferSource buffer,int light,DrudenEntity entity,float swing,float amount,float partial,float age,float yaw,float pitch){
                if(!entity.isInvisible()&&!entity.isBaby())
                    getParentModel().renderToBuffer(pose,buffer.getBuffer(RenderType.eyes(EYES)),15728640,OverlayTexture.NO_OVERLAY,1,1,1,1);
            }
        });
    }
    @Override public ResourceLocation getTextureLocation(DrudenEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/drude_"+entity.skin()+".png");}
}