package org.cloudwarp.probablychests.client;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.cloudwarp.probablychests.block.PCChestTypes;
import org.cloudwarp.probablychests.client.entity.AzureChestRenderer;
import org.cloudwarp.probablychests.client.entity.CoralChestRenderer;
import org.cloudwarp.probablychests.client.entity.GoldChestRenderer;
import org.cloudwarp.probablychests.client.entity.IceChestRenderer;
import org.cloudwarp.probablychests.client.entity.LushChestRenderer;
import org.cloudwarp.probablychests.client.entity.NetherChestRenderer;
import org.cloudwarp.probablychests.client.entity.NormalChestRenderer;
import org.cloudwarp.probablychests.client.entity.ShadowChestRenderer;
import org.cloudwarp.probablychests.client.entity.StoneChestRenderer;
import org.cloudwarp.probablychests.registry.PCBlockEntities;
import org.cloudwarp.probablychests.registry.PCEntities;
import org.cloudwarp.probablychests.registry.PCScreenHandlerType;
import org.cloudwarp.probablychests.screen.PCChestScreen;
import org.cloudwarp.probablychests.screen.PCMimicScreen;

public class ProbablyChestsClient {

   public static void clientSetup(final FMLClientSetupEvent event) {
      event.enqueueWork(() -> {
         MenuScreens.register(PCScreenHandlerType.PC_CHEST.get(), PCChestScreen::new);
         MenuScreens.register(PCScreenHandlerType.PC_CHEST_MIMIC.get(), PCMimicScreen::new);
      });
   }

   public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
      event.registerBlockEntityRenderer(PCBlockEntities.LUSH_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new LushChestRenderer(PCChestTypes.LUSH.name));
      event.registerBlockEntityRenderer(PCBlockEntities.NORMAL_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new NormalChestRenderer(PCChestTypes.NORMAL.name));
      event.registerBlockEntityRenderer(PCBlockEntities.AZURE_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new AzureChestRenderer(PCChestTypes.AZURE.name));
      event.registerBlockEntityRenderer(PCBlockEntities.STONE_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new StoneChestRenderer(PCChestTypes.STONE.name));
      event.registerBlockEntityRenderer(PCBlockEntities.GOLD_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new GoldChestRenderer(PCChestTypes.GOLD.name));
      event.registerBlockEntityRenderer(PCBlockEntities.NETHER_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new NetherChestRenderer(PCChestTypes.NETHER.name));
      event.registerBlockEntityRenderer(PCBlockEntities.SHADOW_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new ShadowChestRenderer(PCChestTypes.SHADOW.name));
      event.registerBlockEntityRenderer(PCBlockEntities.ICE_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new IceChestRenderer(PCChestTypes.ICE.name));
      event.registerBlockEntityRenderer(PCBlockEntities.CORAL_CHEST_BLOCK_ENTITY.get(), rendererDispatcherIn -> new CoralChestRenderer(PCChestTypes.CORAL.name));

      event.registerEntityRenderer(PCEntities.NORMAL_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "normal_mimic"));
      event.registerEntityRenderer(PCEntities.LUSH_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "lush_mimic"));
      event.registerEntityRenderer(PCEntities.AZURE_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "azure_mimic"));
      event.registerEntityRenderer(PCEntities.STONE_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "stone_mimic"));
      event.registerEntityRenderer(PCEntities.GOLD_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "gold_mimic"));
      event.registerEntityRenderer(PCEntities.NETHER_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "nether_mimic"));
      event.registerEntityRenderer(PCEntities.SHADOW_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "shadow_mimic"));
      event.registerEntityRenderer(PCEntities.ICE_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "ice_mimic"));
      event.registerEntityRenderer(PCEntities.CORAL_CHEST_MIMIC.get(), rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "coral_mimic"));

      event.registerEntityRenderer(PCEntities.NORMAL_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "normal_mimic"));
      event.registerEntityRenderer(PCEntities.LUSH_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "lush_mimic"));
      event.registerEntityRenderer(PCEntities.AZURE_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "azure_mimic"));
      event.registerEntityRenderer(PCEntities.STONE_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "stone_mimic"));
      event.registerEntityRenderer(PCEntities.GOLD_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "gold_mimic"));
      event.registerEntityRenderer(PCEntities.NETHER_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "nether_mimic"));
      event.registerEntityRenderer(PCEntities.SHADOW_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "shadow_mimic"));
      event.registerEntityRenderer(PCEntities.ICE_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "ice_mimic"));
      event.registerEntityRenderer(PCEntities.CORAL_CHEST_MIMIC_PET.get(), rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "coral_mimic"));
   }
}
