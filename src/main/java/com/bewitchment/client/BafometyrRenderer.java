package com.bewitchment.client;
import com.bewitchment.entity.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class BafometyrRenderer extends MobRenderer<BafometyrEntity,LegacyBafometyrModel> {
    public BafometyrRenderer(EntityRendererProvider.Context context){super(context,new LegacyBafometyrModel(),.3F);addLayer(new Flames(this));}
    @Override public ResourceLocation getTextureLocation(BafometyrEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/bafometyr.png");}
    @Override public void render(BafometyrEntity entity,float yaw,float partial,com.mojang.blaze3d.vertex.PoseStack pose,net.minecraft.client.renderer.MultiBufferSource buffers,int light){super.render(entity,yaw,partial,pose,buffers,15728880);}
    private static final class Flames extends net.minecraft.client.renderer.entity.layers.RenderLayer<BafometyrEntity,LegacyBafometyrModel> {
        private static final ResourceLocation[] FRAMES=new ResourceLocation[8];
        static{for(int i=0;i<8;i++)FRAMES[i]=ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/layer/bafometyr_fire_"+i+".png");}
        Flames(BafometyrRenderer renderer){super(renderer);}
        @Override public void render(com.mojang.blaze3d.vertex.PoseStack pose,net.minecraft.client.renderer.MultiBufferSource buffers,int light,BafometyrEntity entity,float swing,float amount,float partial,float age,float yaw,float pitch){getParentModel().renderToBuffer(pose,buffers.getBuffer(net.minecraft.client.renderer.RenderType.eyes(FRAMES[BafometyrRules.flame(entity.flameTimer())])),15728880,net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY,1,1,1,1);}
    }
}
