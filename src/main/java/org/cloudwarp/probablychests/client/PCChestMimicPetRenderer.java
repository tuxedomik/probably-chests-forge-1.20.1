package org.cloudwarp.probablychests.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import org.cloudwarp.probablychests.client.entity.model.PCChestMimicPetModel;
import org.cloudwarp.probablychests.entity.PCChestMimicPet;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PCChestMimicPetRenderer extends GeoEntityRenderer<PCChestMimicPet> {
   public PCChestMimicPetRenderer(Context renderManager, String texture) {
      super(renderManager, new PCChestMimicPetModel(texture));
   }
}
