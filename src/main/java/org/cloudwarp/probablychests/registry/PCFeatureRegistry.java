package org.cloudwarp.probablychests.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.world.feature.LushPotFeature;
import org.cloudwarp.probablychests.world.feature.NetherPotFeature;
import org.cloudwarp.probablychests.world.feature.NormalPotFeature;
import org.cloudwarp.probablychests.world.feature.PCPotFeatureConfig;
import org.cloudwarp.probablychests.world.feature.RockyPotFeature;
import org.cloudwarp.probablychests.world.feature.UndergroundChestFeature;

public class PCFeatureRegistry {
   public static final Feature<NoneFeatureConfiguration> UNDERGROUND_CHEST = (Feature<NoneFeatureConfiguration>)Registry.register(
      BuiltInRegistries.FEATURE, ProbablyChests.id("underground_chest"), new UndergroundChestFeature(NoneFeatureConfiguration.CODEC)
   );
   public static final Feature<PCPotFeatureConfig> NORMAL_POT = (Feature<PCPotFeatureConfig>)Registry.register(
      BuiltInRegistries.FEATURE, ProbablyChests.id("normal_pot"), new NormalPotFeature(PCPotFeatureConfig.CODEC)
   );
   public static final Feature<PCPotFeatureConfig> LUSH_POT = (Feature<PCPotFeatureConfig>)Registry.register(
      BuiltInRegistries.FEATURE, ProbablyChests.id("lush_pot"), new LushPotFeature(PCPotFeatureConfig.CODEC)
   );
   public static final Feature<PCPotFeatureConfig> ROCKY_POT = (Feature<PCPotFeatureConfig>)Registry.register(
      BuiltInRegistries.FEATURE, ProbablyChests.id("rocky_pot"), new RockyPotFeature(PCPotFeatureConfig.CODEC)
   );
   public static final Feature<PCPotFeatureConfig> NETHER_POT = (Feature<PCPotFeatureConfig>)Registry.register(
      BuiltInRegistries.FEATURE, ProbablyChests.id("nether_pot"), new NetherPotFeature(PCPotFeatureConfig.CODEC)
   );

   public static void init() {
   }
}
