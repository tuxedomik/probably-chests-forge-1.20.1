package org.cloudwarp.probablychests.data;

import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider.Entries;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class PCWorldGenerator extends FabricDynamicRegistryProvider {
   public PCWorldGenerator(FabricDataOutput output, CompletableFuture<Provider> registriesFuture) {
      super(output, registriesFuture);
   }

   protected void configure(Provider registries, Entries entries) {
      RegistryLookup<ConfiguredFeature<?, ?>> configured = registries.lookupOrThrow(Registries.CONFIGURED_FEATURE);
      RegistryLookup<PlacedFeature> placed = registries.lookupOrThrow(Registries.PLACED_FEATURE);
      entries.addAll(configured);
      entries.addAll(placed);
   }

   public String method_10321() {
      return "probablychests Worldgen";
   }
}
