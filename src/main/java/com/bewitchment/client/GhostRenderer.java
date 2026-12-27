package com.bewitchment.client;
import com.bewitchment.entity.GhostEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
public final class GhostRenderer extends MobRenderer<GhostEntity,LegacyGhostModel>{
    public GhostRenderer(EntityRendererProvider.Context context){super(context,new LegacyGhostModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(GhostEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/ghost_"+(entity.skin()+1)+".png");}
    @Override protected RenderType getRenderType(GhostEntity entity,boolean visible,boolean translucent,boolean outline){
        return visible?RenderType.entityTranslucent(getTextureLocation(entity)):super.getRenderType(entity,visible,translucent,outline);
    }
}