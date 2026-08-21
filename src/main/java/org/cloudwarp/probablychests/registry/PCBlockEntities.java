package org.cloudwarp.probablychests.registry;

import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.cloudwarp.probablychests.block.entity.AzureChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.CoralChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.GoldChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.IceChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.LushChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.NetherChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.NormalChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.ShadowChestBlockEntity;
import org.cloudwarp.probablychests.block.entity.StoneChestBlockEntity;

public class PCBlockEntities {
   private static final Map<BlockEntityType<?>, ResourceLocation> BLOCK_ENTITY_TYPES = new LinkedHashMap<>();
   public static final BlockEntityType<LushChestBlockEntity> LUSH_CHEST_BLOCK_ENTITY = register(
      "lush_chest_block_entity", FabricBlockEntityTypeBuilder.create(LushChestBlockEntity::new, new Block[]{PCBlocks.LUSH_CHEST}).build(null)
   );
   public static final BlockEntityType<NormalChestBlockEntity> NORMAL_CHEST_BLOCK_ENTITY = register(
      "normal_chest_block_entity", FabricBlockEntityTypeBuilder.create(NormalChestBlockEntity::new, new Block[]{PCBlocks.NORMAL_CHEST}).build(null)
   );
   public static final BlockEntityType<AzureChestBlockEntity> AZURE_CHEST_BLOCK_ENTITY = register(
      "azure_chest_block_entity", FabricBlockEntityTypeBuilder.create(AzureChestBlockEntity::new, new Block[]{PCBlocks.AZURE_CHEST}).build(null)
   );
   public static final BlockEntityType<StoneChestBlockEntity> STONE_CHEST_BLOCK_ENTITY = register(
      "stone_chest_block_entity", FabricBlockEntityTypeBuilder.create(StoneChestBlockEntity::new, new Block[]{PCBlocks.STONE_CHEST}).build(null)
   );
   public static final BlockEntityType<GoldChestBlockEntity> GOLD_CHEST_BLOCK_ENTITY = register(
      "gold_chest_block_entity", FabricBlockEntityTypeBuilder.create(GoldChestBlockEntity::new, new Block[]{PCBlocks.GOLD_CHEST}).build(null)
   );
   public static final BlockEntityType<NetherChestBlockEntity> NETHER_CHEST_BLOCK_ENTITY = register(
      "nether_chest_block_entity", FabricBlockEntityTypeBuilder.create(NetherChestBlockEntity::new, new Block[]{PCBlocks.NETHER_CHEST}).build(null)
   );
   public static final BlockEntityType<ShadowChestBlockEntity> SHADOW_CHEST_BLOCK_ENTITY = register(
      "shadow_chest_block_entity", FabricBlockEntityTypeBuilder.create(ShadowChestBlockEntity::new, new Block[]{PCBlocks.SHADOW_CHEST}).build(null)
   );
   public static final BlockEntityType<IceChestBlockEntity> ICE_CHEST_BLOCK_ENTITY = register(
      "ice_chest_block_entity", FabricBlockEntityTypeBuilder.create(IceChestBlockEntity::new, new Block[]{PCBlocks.ICE_CHEST}).build(null)
   );
   public static final BlockEntityType<CoralChestBlockEntity> CORAL_CHEST_BLOCK_ENTITY = register(
      "coral_chest_block_entity", FabricBlockEntityTypeBuilder.create(CoralChestBlockEntity::new, new Block[]{PCBlocks.CORAL_CHEST}).build(null)
   );

   public static void init() {
      BLOCK_ENTITY_TYPES.keySet()
         .forEach(blockEntityType -> Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, BLOCK_ENTITY_TYPES.get(blockEntityType), blockEntityType));
   }

   private static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType<T> type) {
      BLOCK_ENTITY_TYPES.put(type, new ResourceLocation("probablychests", name));
      return type;
   }
}
