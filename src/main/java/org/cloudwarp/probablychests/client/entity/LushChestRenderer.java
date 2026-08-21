package org.cloudwarp.probablychests.client.entity;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.LushChestBlockEntity;
import org.cloudwarp.probablychests.client.entity.model.LushChestBlockModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class LushChestRenderer extends GeoBlockRenderer<LushChestBlockEntity> {
   public LushChestRenderer(String texture) {
      super(new LushChestBlockModel(texture));
      this.withScale(1.0F);
   }

   public RenderType getRenderType(LushChestBlockEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
      return RenderType.entityCutoutNoCull(this.getTextureLocation(animatable), false);
   }
}
