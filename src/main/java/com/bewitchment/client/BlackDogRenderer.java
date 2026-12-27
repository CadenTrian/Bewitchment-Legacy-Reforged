package com.bewitchment.client;
import com.bewitchment.entity.BlackDogEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class BlackDogRenderer extends MobRenderer<BlackDogEntity,LegacyBlackDogModel>{
    public BlackDogRenderer(EntityRendererProvider.Context context){
        super(context,new LegacyBlackDogModel(),.3F);
        addLayer(new net.minecraft.client.renderer.entity.layers.RenderLayer<BlackDogEntity,LegacyBlackDogModel>(this){
            @Override public void render(com.mojang.blaze3d.vertex.PoseStack pose,net.minecraft.client.renderer.MultiBufferSource buffers,int light,BlackDogEntity entity,float swing,float amount,float partial,float age,float yaw,float pitch){
                var texture=ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/black_dog_eyes_"+entity.skin()+".png");
                // These legacy overlays require source alpha; additive eyes would illuminate transparent pixels.
                getParentModel().renderToBuffer(pose,buffers.getBuffer(net.minecraft.client.renderer.RenderType.entityTranslucent(texture)),15728640,net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY,1,1,1,1);
            }
        });
    }
    @Override public ResourceLocation getTextureLocation(BlackDogEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/black_dog_"+entity.skin()+".png");}
    @Override protected void scale(BlackDogEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){pose.scale(1.8F,1.8F,1.8F);}
}
