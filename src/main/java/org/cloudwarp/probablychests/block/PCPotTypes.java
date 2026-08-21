package org.cloudwarp.probablychests.block;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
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
         case LUSH, NORMAL -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.NONE)
            .strength(1.0F, 1.0F)
            .sound(SoundType.BONE_BLOCK)
            .instabreak()
            .noOcclusion();
         case ROCKY, NETHER -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.NONE)
            .strength(1.0F, 1.0F)
            .sound(SoundType.BASALT)
            .instabreak()
            .noOcclusion();
         default -> BlockBehaviour.Properties.of().mapColor(MapColor.WOOD);
      };
   }
}
