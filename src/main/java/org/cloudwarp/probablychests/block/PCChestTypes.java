package org.cloudwarp.probablychests.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import org.cloudwarp.probablychests.block.entity.PCBaseChestBlockEntity;
import org.cloudwarp.probablychests.entity.PCChestMimic;
import org.cloudwarp.probablychests.entity.PCTameablePetWithInventory;
import org.cloudwarp.probablychests.registry.PCBlockEntities;
import org.cloudwarp.probablychests.registry.PCEntities;
import org.cloudwarp.probablychests.registry.PCLootTables;
import org.cloudwarp.probablychests.registry.PCScreenHandlerType;
import org.cloudwarp.probablychests.screenhandlers.PCChestScreenHandler;

public enum PCChestTypes {
   LUSH(54, 9, new ResourceLocation("probablychests", "lush_chest"), "lush_chest"),
   NORMAL(54, 9, new ResourceLocation("probablychests", "normal_chest"), "normal_chest"),
   AZURE(54, 9, new ResourceLocation("probablychests", "azure_chest"), "azure_chest"),
   STONE(54, 9, new ResourceLocation("probablychests", "stone_chest"), "stone_chest"),
   GOLD(54, 9, new ResourceLocation("probablychests", "gold_chest"), "gold_chest"),
   NETHER(54, 9, new ResourceLocation("probablychests", "nether_chest"), "nether_chest"),
   SHADOW(54, 9, new ResourceLocation("probablychests", "shadow_chest"), "shadow_chest"),
   ICE(54, 9, new ResourceLocation("probablychests", "ice_chest"), "ice_chest"),
   CORAL(54, 9, new ResourceLocation("probablychests", "coral_chest"), "coral_chest");

   public final int size;
   public final int rowLength;
   public final ResourceLocation texture;
   public final String name;

   PCChestTypes(int size, int rowLength, ResourceLocation texture, String name) {
      this.size = size;
      this.rowLength = rowLength;
      this.texture = texture;
      this.name = name;
   }

   public EntityType<PCChestMimic> getMimicType() {
      return switch (this) {
         case LUSH -> PCEntities.LUSH_CHEST_MIMIC;
         case NORMAL -> PCEntities.NORMAL_CHEST_MIMIC;
         case AZURE -> PCEntities.AZURE_CHEST_MIMIC;
         case STONE -> PCEntities.STONE_CHEST_MIMIC;
         case GOLD -> PCEntities.GOLD_CHEST_MIMIC;
         case NETHER -> PCEntities.NETHER_CHEST_MIMIC;
         case SHADOW -> PCEntities.SHADOW_CHEST_MIMIC;
         case ICE -> PCEntities.ICE_CHEST_MIMIC;
         case CORAL -> PCEntities.CORAL_CHEST_MIMIC;
      };
   }

   public ResourceLocation getLootTable() {
      return switch (this) {
         case LUSH -> PCLootTables.LUSH_CHEST;
         case NORMAL -> PCLootTables.NORMAL_CHEST;
         case AZURE -> PCLootTables.AZURE_CHEST;
         case STONE -> PCLootTables.STONE_CHEST;
         case GOLD -> PCLootTables.GOLD_CHEST;
         case NETHER -> PCLootTables.NETHER_CHEST;
         case SHADOW -> PCLootTables.SHADOW_CHEST;
         case ICE -> PCLootTables.ICE_CHEST;
         case CORAL -> PCLootTables.CORAL_CHEST;
      };
   }

   public int getRowCount() {
      return this.size / this.rowLength;
   }

   public BlockEntityType<? extends PCBaseChestBlockEntity> getBlockEntityType() {
      return switch (this) {
         case LUSH -> PCBlockEntities.LUSH_CHEST_BLOCK_ENTITY;
         case NORMAL -> PCBlockEntities.NORMAL_CHEST_BLOCK_ENTITY;
         case AZURE -> PCBlockEntities.AZURE_CHEST_BLOCK_ENTITY;
         case STONE -> PCBlockEntities.STONE_CHEST_BLOCK_ENTITY;
         case GOLD -> PCBlockEntities.GOLD_CHEST_BLOCK_ENTITY;
         case NETHER -> PCBlockEntities.NETHER_CHEST_BLOCK_ENTITY;
         case SHADOW -> PCBlockEntities.SHADOW_CHEST_BLOCK_ENTITY;
         case ICE -> PCBlockEntities.ICE_CHEST_BLOCK_ENTITY;
         case CORAL -> PCBlockEntities.CORAL_CHEST_BLOCK_ENTITY;
      };
   }

   public PCBaseChestBlockEntity makeEntity(BlockPos pos, BlockState state) {
      return (PCBaseChestBlockEntity)this.getBlockEntityType().create(pos, state);
   }

   public MenuType<PCChestScreenHandler> getScreenHandlerType() {
      return PCScreenHandlerType.PC_CHEST;
   }

   public Properties setting() {
      return switch (this) {
         case LUSH, NORMAL -> FabricBlockSettings.create().mapColor(MapColor.WOOD).strength(2.0F, 3600000.0F).sounds(SoundType.WOOD);
         case AZURE, STONE -> FabricBlockSettings.create().mapColor(MapColor.STONE).strength(2.0F, 3600000.0F).sounds(SoundType.STONE);
         case GOLD, SHADOW -> FabricBlockSettings.create().mapColor(MapColor.GOLD).strength(2.0F, 3600000.0F).sounds(SoundType.METAL);
         case NETHER -> FabricBlockSettings.create().mapColor(MapColor.NETHER).strength(2.0F, 3600000.0F).sounds(SoundType.STONE).luminance(state -> 9);
         case ICE -> FabricBlockSettings.create()
            .mapColor(MapColor.COLOR_LIGHT_BLUE)
            .strength(2.0F, 3600000.0F)
            .sounds(SoundType.GLASS)
            .luminance(state -> 7)
            .slipperiness(0.98F);
         case CORAL -> FabricBlockSettings.create()
            .mapColor(MapColor.WOOD)
            .strength(2.0F, 3600000.0F)
            .sounds(SoundType.CORAL_BLOCK)
            .luminance(state -> PCChestBlock.isDry(state) ? 0 : 12)
            .slipperiness(0.99F);
      };
   }

   public EntityType<? extends PCTameablePetWithInventory> getPetMimicType() {
      return switch (this) {
         case LUSH -> PCEntities.LUSH_CHEST_MIMIC_PET;
         case NORMAL -> PCEntities.NORMAL_CHEST_MIMIC_PET;
         case AZURE -> PCEntities.AZURE_CHEST_MIMIC_PET;
         case STONE -> PCEntities.STONE_CHEST_MIMIC_PET;
         case GOLD -> PCEntities.GOLD_CHEST_MIMIC_PET;
         case NETHER -> PCEntities.NETHER_CHEST_MIMIC_PET;
         case SHADOW -> PCEntities.SHADOW_CHEST_MIMIC_PET;
         case ICE -> PCEntities.ICE_CHEST_MIMIC_PET;
         case CORAL -> PCEntities.CORAL_CHEST_MIMIC_PET;
      };
   }
}
