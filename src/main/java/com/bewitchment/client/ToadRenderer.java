package com.bewitchment.client;
import com.bewitchment.entity.ToadEntity;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
public final class ToadRenderer extends MobRenderer<ToadEntity,LegacyToadModel>{
    public ToadRenderer(EntityRendererProvider.Context context){super(context,new LegacyToadModel(),.3F);}
    @Override public ResourceLocation getTextureLocation(ToadEntity entity){return ResourceLocation.fromNamespaceAndPath("bewitchment","textures/entity/toad_"+entity.skin()+".png");}
    @Override protected void scale(ToadEntity entity,com.mojang.blaze3d.vertex.PoseStack pose,float partial){float size=entity.isBaby()?.2F:.4F;pose.scale(size,size,size);}
}