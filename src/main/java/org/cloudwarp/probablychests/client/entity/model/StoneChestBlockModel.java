package org.cloudwarp.probablychests.client.entity.model;

import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.StoneChestBlockEntity;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public class StoneChestBlockModel extends GeoModel<StoneChestBlockEntity> {
   private static final ResourceLocation MODEL_IDENTIFIER = new ResourceLocation("probablychests", "geo/stone_chest_block.json");
   private static final ResourceLocation ANIMATION_IDENTIFIER = new ResourceLocation("probablychests", "animations/stone_chest_block.animation.json");
   private ResourceLocation TEXTURE_IDENTIFIER = new ResourceLocation("probablychests", "textures/block/stone_chest.png");

   public StoneChestBlockModel(String texture) {
   }

   public ResourceLocation getTextureResource(StoneChestBlockEntity entity) {
      return this.TEXTURE_IDENTIFIER;
   }

   public ResourceLocation getModelResource(StoneChestBlockEntity entity) {
      return MODEL_IDENTIFIER;
   }

   public void setCustomAnimations(StoneChestBlockEntity entity, long instanceId, AnimationState<StoneChestBlockEntity> state) {
      super.setCustomAnimations(entity, instanceId, state);
      CoreGeoBone lid = this.getAnimationProcessor().getBone("Lid");
      if (lid != null) {
         float tickDelta = state.getPartialTick();
         float angle = entity.prevLidAngle + (entity.lidAngle - entity.prevLidAngle) * tickDelta;
         float f = 1.0F - angle;
         f = 1.0F - f * f * f;
         float rotation = (float)Math.toRadians(90.0F * f);
         lid.setRotX(rotation);
      }
   }

   public ResourceLocation getAnimationResource(StoneChestBlockEntity entity) {
      return ANIMATION_IDENTIFIER;
   }
}
