package org.cloudwarp.probablychests.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;

public enum PCPotTypes {
   LUSH(new ResourceLocation("probablychests", "lush_pot")),
   NORMAL(new ResourceLocation("probablychests", "normal_pot")),
   ROCKY(new ResourceLocation("probablychests", "rocky_pot")),
   NETHER(new ResourceLocation("probablychests", "nether_pot"));

   public final ResourceLocation texture;

   PCPotTypes(ResourceLocation texture) {
      this.texture = texture;
   }

   public Properties setting() {
      return switch (this) {
         case LUSH, NORMAL -> FabricBlockSettings.create()
            .mapColor(MapColor.NONE)
            .strength(1.0F, 1.0F)
            .sounds(SoundType.BONE_BLOCK)
            .breakInstantly()
            .nonOpaque();
         case ROCKY, NETHER -> FabricBlockSettings.create().mapColor(MapColor.NONE).strength(1.0F, 1.0F).sounds(SoundType.BASALT).breakInstantly().nonOpaque();
         default -> FabricBlockSettings.create().mapColor(MapColor.WOOD);
      };
   }
}
