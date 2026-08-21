package org.cloudwarp.probablychests.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.nbt.CompoundTag;
import org.cloudwarp.probablychests.ProbablyChests;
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
import org.cloudwarp.probablychests.entity.PCTameablePetWithInventory;
import org.cloudwarp.probablychests.registry.PCBlockEntities;
import org.cloudwarp.probablychests.registry.PCEntities;
import org.cloudwarp.probablychests.registry.PCScreenHandlerType;
import org.cloudwarp.probablychests.screen.PCChestScreen;
import org.cloudwarp.probablychests.screen.PCMimicScreen;
import org.cloudwarp.probablychests.screenhandlers.PCMimicScreenHandler;
import org.cloudwarp.probablychests.utils.PCEventHandler;

@Environment(EnvType.CLIENT)
public class ProbablyChestsClient implements ClientModInitializer {
   public void onInitializeClient() {
      ClientPlayNetworking.registerGlobalReceiver(ProbablyChests.id("probably_chests_config_update"), (client, networkHandler, data, sender) -> {
         CompoundTag tag = data.readNbt();
         client.execute(() -> ProbablyChests.loadedConfig = ProbablyChests.nbtToConfig(tag));
      });
      ClientPlayNetworking.registerGlobalReceiver(
         PCEventHandler.MIMIC_INVENTORY_PACKET_ID,
         (client, handler, buf, responseSender) -> {
            int size = buf.readInt();
            int id = buf.readVarInt();
            int syncId = buf.readUnsignedByte();
            client.execute(
               () -> {
                  LocalPlayer player = client.player;
                  if (player.level().getEntity(id) instanceof PCTameablePetWithInventory mimicEntity
                     && player.containerMenu instanceof PCMimicScreenHandler mimicScreenHandler) {
                     mimicScreenHandler.setMimicEntity(mimicEntity);
                  }
               }
            );
         }
      );
      MenuScreens.register(PCScreenHandlerType.PC_CHEST, PCChestScreen::new);
      MenuScreens.register(PCScreenHandlerType.PC_CHEST_MIMIC, PCMimicScreen::new);
      BlockEntityRenderers.register(PCBlockEntities.LUSH_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new LushChestRenderer(PCChestTypes.LUSH.name));
      BlockEntityRenderers.register(PCBlockEntities.NORMAL_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new NormalChestRenderer(PCChestTypes.NORMAL.name));
      BlockEntityRenderers.register(PCBlockEntities.AZURE_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new AzureChestRenderer(PCChestTypes.AZURE.name));
      BlockEntityRenderers.register(PCBlockEntities.STONE_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new StoneChestRenderer(PCChestTypes.STONE.name));
      BlockEntityRenderers.register(PCBlockEntities.GOLD_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new GoldChestRenderer(PCChestTypes.GOLD.name));
      BlockEntityRenderers.register(PCBlockEntities.NETHER_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new NetherChestRenderer(PCChestTypes.NETHER.name));
      BlockEntityRenderers.register(PCBlockEntities.SHADOW_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new ShadowChestRenderer(PCChestTypes.SHADOW.name));
      BlockEntityRenderers.register(PCBlockEntities.ICE_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new IceChestRenderer(PCChestTypes.ICE.name));
      BlockEntityRenderers.register(PCBlockEntities.CORAL_CHEST_BLOCK_ENTITY, rendererDispatcherIn -> new CoralChestRenderer(PCChestTypes.CORAL.name));
      EntityRendererRegistry.register(PCEntities.NORMAL_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "normal_mimic"));
      EntityRendererRegistry.register(PCEntities.LUSH_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "lush_mimic"));
      EntityRendererRegistry.register(PCEntities.AZURE_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "azure_mimic"));
      EntityRendererRegistry.register(PCEntities.STONE_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "stone_mimic"));
      EntityRendererRegistry.register(PCEntities.GOLD_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "gold_mimic"));
      EntityRendererRegistry.register(PCEntities.NETHER_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "nether_mimic"));
      EntityRendererRegistry.register(PCEntities.SHADOW_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "shadow_mimic"));
      EntityRendererRegistry.register(PCEntities.ICE_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "ice_mimic"));
      EntityRendererRegistry.register(PCEntities.CORAL_CHEST_MIMIC, rendererDispatcherIn -> new PCChestMimicRenderer(rendererDispatcherIn, "coral_mimic"));
      EntityRendererRegistry.register(
         PCEntities.NORMAL_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "normal_mimic")
      );
      EntityRendererRegistry.register(PCEntities.LUSH_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "lush_mimic"));
      EntityRendererRegistry.register(
         PCEntities.AZURE_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "azure_mimic")
      );
      EntityRendererRegistry.register(
         PCEntities.STONE_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "stone_mimic")
      );
      EntityRendererRegistry.register(PCEntities.GOLD_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "gold_mimic"));
      EntityRendererRegistry.register(
         PCEntities.NETHER_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "nether_mimic")
      );
      EntityRendererRegistry.register(
         PCEntities.SHADOW_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "shadow_mimic")
      );
      EntityRendererRegistry.register(PCEntities.ICE_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "ice_mimic"));
      EntityRendererRegistry.register(
         PCEntities.CORAL_CHEST_MIMIC_PET, rendererDispatcherIn -> new PCChestMimicPetRenderer(rendererDispatcherIn, "coral_mimic")
      );
   }
}
