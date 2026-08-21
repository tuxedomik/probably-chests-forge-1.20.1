package org.cloudwarp.probablychests.client.entity;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.StoneChestBlockEntity;
import org.cloudwarp.probablychests.client.entity.model.StoneChestBlockModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class StoneChestRenderer extends GeoBlockRenderer<StoneChestBlockEntity> {
   public StoneChestRenderer(String texture) {
      super(new StoneChestBlockModel(texture));
      this.withScale(1.0F);
   }

   public RenderType getRenderType(StoneChestBlockEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
      return RenderType.entityCutoutNoCull(this.getTextureLocation(animatable), false);
   }
}
