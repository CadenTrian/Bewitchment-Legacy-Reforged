package com.bewitchment.client;
import com.bewitchment.entity.FeuerwurmEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class FeuerwurmRenderer extends MobRenderer<FeuerwurmEntity,LegacyFeuerwurmModel> {
    public FeuerwurmRenderer(EntityRendererProvider.Context context){super(context,new LegacyFeuerwurmModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(FeuerwurmEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/feuerwurm_"+entity.skin()+".png");}
    @Override protected net.minecraft.client.renderer.RenderType getRenderType(FeuerwurmEntity entity,boolean visible,boolean translucent,boolean outline){return entity.spectral()&&visible?net.minecraft.client.renderer.RenderType.entityTranslucent(getTextureLocation(entity)):super.getRenderType(entity,visible,translucent,outline);}
    @Override public void render(FeuerwurmEntity entity,float yaw,float partial,com.mojang.blaze3d.vertex.PoseStack pose,net.minecraft.client.renderer.MultiBufferSource buffers,int light){shadowRadius=entity.spectral()?0:.3F;super.render(entity,yaw,partial,pose,buffers,light);}
}
