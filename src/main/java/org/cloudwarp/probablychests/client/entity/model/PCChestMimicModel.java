package org.cloudwarp.probablychests.client.entity.model;

import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.entity.PCChestMimic;
import software.bernie.geckolib.model.GeoModel;

public class PCChestMimicModel extends GeoModel<PCChestMimic> {
   private static final ResourceLocation MODEL_IDENTIFIER = new ResourceLocation("probablychests", "geo/pc_chest_mimic.json");
   private static final ResourceLocation ANIMATION_IDENTIFIER = new ResourceLocation("probablychests", "animations/pc_chest_mimic.animation.json");
   private final ResourceLocation TEXTURE_IDENTIFIER;

   public PCChestMimicModel(String texture) {
      this.TEXTURE_IDENTIFIER = new ResourceLocation("probablychests", "textures/entity/" + texture + ".png");
   }

   public ResourceLocation getTextureResource(PCChestMimic entity) {
      return this.TEXTURE_IDENTIFIER;
   }

   public ResourceLocation getModelResource(PCChestMimic entity) {
      return MODEL_IDENTIFIER;
   }

   public ResourceLocation getAnimationResource(PCChestMimic entity) {
      return ANIMATION_IDENTIFIER;
   }
}
