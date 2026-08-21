package org.cloudwarp.probablychests.client.entity;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.CoralChestBlockEntity;
import org.cloudwarp.probablychests.client.entity.model.CoralChestBlockModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CoralChestRenderer extends GeoBlockRenderer<CoralChestBlockEntity> {
   public CoralChestRenderer(String texture) {
      super(new CoralChestBlockModel(texture));
      this.withScale(1.0F);
   }

   public RenderType getRenderType(CoralChestBlockEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
      return RenderType.entityCutoutNoCull(this.getTextureLocation(animatable), false);
   }
}
