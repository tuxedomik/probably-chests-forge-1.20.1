package org.cloudwarp.probablychests.data;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.world.feature.PCFeatures;

@Mod.EventBusSubscriber(modid = ProbablyChests.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class PCDataGenerator {
   private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
      .add(Registries.CONFIGURED_FEATURE, PCFeatures::bootstrapConfigured)
      .add(Registries.PLACED_FEATURE, PCFeatures::bootstrapPlaced);

   @SubscribeEvent
   public static void gatherData(GatherDataEvent event) {
      DataGenerator generator = event.getGenerator();
      PackOutput packOutput = generator.getPackOutput();
      CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
      ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

      generator.addProvider(
         event.includeServer(),
         new DatapackBuiltinEntriesProvider(packOutput, lookupProvider, BUILDER, Set.of(ProbablyChests.MOD_ID))
      );
   }
}
