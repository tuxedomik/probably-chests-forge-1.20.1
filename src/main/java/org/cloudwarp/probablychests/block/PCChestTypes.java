package org.cloudwarp.probablychests.block;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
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
         case LUSH -> PCEntities.LUSH_CHEST_MIMIC.get();
         case NORMAL -> PCEntities.NORMAL_CHEST_MIMIC.get();
         case AZURE -> PCEntities.AZURE_CHEST_MIMIC.get();
         case STONE -> PCEntities.STONE_CHEST_MIMIC.get();
         case GOLD -> PCEntities.GOLD_CHEST_MIMIC.get();
         case NETHER -> PCEntities.NETHER_CHEST_MIMIC.get();
         case SHADOW -> PCEntities.SHADOW_CHEST_MIMIC.get();
         case ICE -> PCEntities.ICE_CHEST_MIMIC.get();
         case CORAL -> PCEntities.CORAL_CHEST_MIMIC.get();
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
         case LUSH -> PCBlockEntities.LUSH_CHEST_BLOCK_ENTITY.get();
         case NORMAL -> PCBlockEntities.NORMAL_CHEST_BLOCK_ENTITY.get();
         case AZURE -> PCBlockEntities.AZURE_CHEST_BLOCK_ENTITY.get();
         case STONE -> PCBlockEntities.STONE_CHEST_BLOCK_ENTITY.get();
         case GOLD -> PCBlockEntities.GOLD_CHEST_BLOCK_ENTITY.get();
         case NETHER -> PCBlockEntities.NETHER_CHEST_BLOCK_ENTITY.get();
         case SHADOW -> PCBlockEntities.SHADOW_CHEST_BLOCK_ENTITY.get();
         case ICE -> PCBlockEntities.ICE_CHEST_BLOCK_ENTITY.get();
         case CORAL -> PCBlockEntities.CORAL_CHEST_BLOCK_ENTITY.get();
      };
   }

   public PCBaseChestBlockEntity makeEntity(BlockPos pos, BlockState state) {
      return (PCBaseChestBlockEntity)this.getBlockEntityType().create(pos, state);
   }

   public MenuType<PCChestScreenHandler> getScreenHandlerType() {
      return PCScreenHandlerType.PC_CHEST.get();
   }

   public Properties setting() {
      return switch (this) {
         case LUSH, NORMAL -> BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F, 3600000.0F).sound(SoundType.WOOD);
         case AZURE, STONE -> BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0F, 3600000.0F).sound(SoundType.STONE);
         case GOLD, SHADOW -> BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(2.0F, 3600000.0F).sound(SoundType.METAL);
         case NETHER -> BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).strength(2.0F, 3600000.0F).sound(SoundType.STONE).lightLevel(state -> 9);
         case ICE -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_BLUE)
            .strength(2.0F, 3600000.0F)
            .sound(SoundType.GLASS)
            .lightLevel(state -> 7)
            .friction(0.98F);
         case CORAL -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.WOOD)
            .strength(2.0F, 3600000.0F)
            .sound(SoundType.CORAL_BLOCK)
            .lightLevel(state -> PCChestBlock.isDry(state) ? 0 : 12)
            .friction(0.99F);
      };
   }

   public EntityType<? extends PCTameablePetWithInventory> getPetMimicType() {
      return switch (this) {
         case LUSH -> PCEntities.LUSH_CHEST_MIMIC_PET.get();
         case NORMAL -> PCEntities.NORMAL_CHEST_MIMIC_PET.get();
         case AZURE -> PCEntities.AZURE_CHEST_MIMIC_PET.get();
         case STONE -> PCEntities.STONE_CHEST_MIMIC_PET.get();
         case GOLD -> PCEntities.GOLD_CHEST_MIMIC_PET.get();
         case NETHER -> PCEntities.NETHER_CHEST_MIMIC_PET.get();
         case SHADOW -> PCEntities.SHADOW_CHEST_MIMIC_PET.get();
         case ICE -> PCEntities.ICE_CHEST_MIMIC_PET.get();
         case CORAL -> PCEntities.CORAL_CHEST_MIMIC_PET.get();
      };
   }
}
