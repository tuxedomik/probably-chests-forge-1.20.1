package org.cloudwarp.probablychests;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cloudwarp.probablychests.client.ProbablyChestsClient;
import org.cloudwarp.probablychests.network.PCNetwork;
import org.cloudwarp.probablychests.registry.*;
import org.cloudwarp.probablychests.utils.MimicDifficulty;
import org.cloudwarp.probablychests.utils.PCConfig;
import org.cloudwarp.probablychests.world.feature.PCPlacementModifierType;
import software.bernie.geckolib.GeckoLib;

@Mod(ProbablyChests.MOD_ID)
public class ProbablyChests {
   public static final Logger LOGGER = LogManager.getLogger();
   public static final String MOD_ID = "probablychests";
   public static PCConfig loadedConfig = new PCConfig();

   public static ResourceLocation id(String path) {
      return new ResourceLocation(MOD_ID, path);
   }

   public ProbablyChests() {
      LOGGER.info("[Probably-Chests] is initializing.");
      IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

      ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, PCConfig.SPEC);
      modEventBus.addListener(PCConfig::onConfigLoad);

      PCBlocks.BLOCKS.register(modEventBus);
      PCBlocks.ITEMS.register(modEventBus);
      PCItems.ITEMS.register(modEventBus);
      PCEntities.ENTITY_TYPES.register(modEventBus);
      PCBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
      PCSounds.SOUND_EVENTS.register(modEventBus);
      PCScreenHandlerType.MENUS.register(modEventBus);
      PCPlacementModifierType.PLACEMENT_MODIFIERS.register(modEventBus);
      PCFeatureRegistry.FEATURES.register(modEventBus);
      PCCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

      modEventBus.addListener(this::commonSetup);
      modEventBus.addListener(PCEntities::registerAttributes);
      modEventBus.addListener(PCEntities::registerSpawnPlacements);
      modEventBus.addListener(ProbablyChestsClient::registerRenderers);
      modEventBus.addListener(ProbablyChestsClient::clientSetup);

      MinecraftForge.EVENT_BUS.register(this);

      PCLootTables.init();
      GeckoLib.initialize();

      LOGGER.info("[Probably-Chests] has successfully been initialized.");
      LOGGER.info("[Probably-Chests] if you have any issues or questions feel free to join my Discord: https://discord.gg/fvcFxTg6sB");
   }

   private void commonSetup(final FMLCommonSetupEvent event) {
      event.enqueueWork(() -> {
         PCNetwork.register();
         PCStatistics.register();
      });
   }

   public static PCConfig getConfig() {
      return loadedConfig;
   }

   public static CompoundTag configToNBT() {
      PCConfig config = getConfig();
      CompoundTag nbt = new CompoundTag();
      nbt.putFloat("pot_spawn_chance", config.worldGen.potSpawnChance);
      nbt.putFloat("chest_spawn_chance", config.worldGen.chestSpawnChance);
      nbt.putFloat("secret_mimic_chance", config.worldGen.secretMimicChance);
      nbt.putInt("mimic_difficulty", config.mimicSettings.mimicDifficulty.toInt());
      nbt.putBoolean("spawn_natural_mimics", config.mimicSettings.spawnNaturalMimics);
      nbt.putFloat("natural_mimic_spawn_rate", config.mimicSettings.naturalMimicSpawnRate);
      nbt.putBoolean("allow_pet_mimics", config.mimicSettings.allowPetMimics);
      nbt.putBoolean("do_pet_mimic_limit", config.mimicSettings.doPetMimicLimit);
      nbt.putInt("pet_mimic_limit", config.mimicSettings.petMimicLimit);
      nbt.putInt("abandoned_mimic_timer", config.mimicSettings.abandonedMimicTimer);
      nbt.putBoolean("allow_pet_mimic_locking", config.mimicSettings.allowPetMimicLocking);
      nbt.putBoolean("allow_chest_locking", config.chestSettings.allowChestLocking);
      nbt.putBoolean("enable_locked_chest_owners", config.chestSettings.enableLockedChestOwners);
      return nbt;
   }

   public static PCConfig nbtToConfig(CompoundTag nbt) {
      PCConfig config = new PCConfig();
      if (nbt == null) {
         return config;
      }

      config.worldGen.potSpawnChance = nbt.getFloat("pot_spawn_chance");
      config.worldGen.chestSpawnChance = nbt.getFloat("chest_spawn_chance");
      config.worldGen.secretMimicChance = nbt.getFloat("secret_mimic_chance");
      config.mimicSettings.mimicDifficulty = MimicDifficulty.fromInt(nbt.getInt("mimic_difficulty"));
      config.mimicSettings.spawnNaturalMimics = nbt.getBoolean("spawn_natural_mimics");
      config.mimicSettings.naturalMimicSpawnRate = nbt.getFloat("natural_mimic_spawn_rate");
      config.mimicSettings.allowPetMimics = nbt.getBoolean("allow_pet_mimics");
      config.mimicSettings.doPetMimicLimit = nbt.getBoolean("do_pet_mimic_limit");
      config.mimicSettings.petMimicLimit = nbt.getInt("pet_mimic_limit");
      config.mimicSettings.abandonedMimicTimer = nbt.getInt("abandoned_mimic_timer");
      config.mimicSettings.allowPetMimicLocking = nbt.getBoolean("allow_pet_mimic_locking");
      config.chestSettings.allowChestLocking = nbt.getBoolean("allow_chest_locking");
      config.chestSettings.enableLockedChestOwners = nbt.getBoolean("enable_locked_chest_owners");
      return config;
   }
}
