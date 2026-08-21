package org.cloudwarp.probablychests.client.entity;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.cloudwarp.probablychests.block.entity.NormalChestBlockEntity;
import org.cloudwarp.probablychests.client.entity.model.NormalChestBlockModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class NormalChestRenderer extends GeoBlockRenderer<NormalChestBlockEntity> {
   public NormalChestRenderer(String texture) {
      super(new NormalChestBlockModel(texture));
      this.withScale(1.0F);
   }

   public RenderType getRenderType(NormalChestBlockEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
      return RenderType.entityCutoutNoCull(this.getTextureLocation(animatable), false);
   }
}
