package org.cloudwarp.probablychests.client.entity;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.GoldChestBlockEntity;
import org.cloudwarp.probablychests.client.entity.model.GoldChestBlockModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class GoldChestRenderer extends GeoBlockRenderer<GoldChestBlockEntity> {
   public GoldChestRenderer(String texture) {
      super(new GoldChestBlockModel(texture));
      this.withScale(1.0F);
   }

   public RenderType getRenderType(GoldChestBlockEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
      return RenderType.entityCutoutNoCull(this.getTextureLocation(animatable), false);
   }
}
