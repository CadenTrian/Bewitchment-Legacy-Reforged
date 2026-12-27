package com.bewitchment.client;
import com.bewitchment.entity.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
public final class ShadowPersonRenderer extends MobRenderer<ShadowPersonEntity,LegacyShadowPersonModel>{
    public ShadowPersonRenderer(EntityRendererProvider.Context context){
        super(context,new LegacyShadowPersonModel(),.3F);
        addLayer(new RenderLayer<ShadowPersonEntity,LegacyShadowPersonModel>(this){
            @Override public void render(PoseStack pose,MultiBufferSource buffer,int light,ShadowPersonEntity entity,float swing,float amount,float partial,float age,float yaw,float pitch){
                if(ShadowPersonRules.eyes(entity.isInvisible(),entity.isBaby()))
                    getParentModel().renderToBuffer(pose,buffer.getBuffer(RenderType.eyes(texture(entity,true))),15728640,OverlayTexture.NO_OVERLAY,1,1,1,1);
            }
        });
    }
    private static ResourceLocation texture(ShadowPersonEntity entity,boolean eyes){
        return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/shadowperson"+(ShadowPersonRules.texture(entity.skin())==1?"_hatdemon":"")+(eyes?"_eyes":"")+".png");
    }
    @Override public ResourceLocation getTextureLocation(ShadowPersonEntity entity){return texture(entity,false);}
    @Override protected void scale(ShadowPersonEntity entity,PoseStack pose,float partial){pose.scale(1.05F,1.05F,1.05F);}
}