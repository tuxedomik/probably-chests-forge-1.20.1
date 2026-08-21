package org.cloudwarp.probablychests.registry;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;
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
   public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ProbablyChests.MOD_ID);

   public static final RegistryObject<BlockEntityType<LushChestBlockEntity>> LUSH_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "lush_chest_block_entity", () -> BlockEntityType.Builder.of(LushChestBlockEntity::new, PCBlocks.LUSH_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<NormalChestBlockEntity>> NORMAL_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "normal_chest_block_entity", () -> BlockEntityType.Builder.of(NormalChestBlockEntity::new, PCBlocks.NORMAL_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<AzureChestBlockEntity>> AZURE_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "azure_chest_block_entity", () -> BlockEntityType.Builder.of(AzureChestBlockEntity::new, PCBlocks.AZURE_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<StoneChestBlockEntity>> STONE_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "stone_chest_block_entity", () -> BlockEntityType.Builder.of(StoneChestBlockEntity::new, PCBlocks.STONE_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<GoldChestBlockEntity>> GOLD_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "gold_chest_block_entity", () -> BlockEntityType.Builder.of(GoldChestBlockEntity::new, PCBlocks.GOLD_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<NetherChestBlockEntity>> NETHER_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "nether_chest_block_entity", () -> BlockEntityType.Builder.of(NetherChestBlockEntity::new, PCBlocks.NETHER_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<ShadowChestBlockEntity>> SHADOW_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "shadow_chest_block_entity", () -> BlockEntityType.Builder.of(ShadowChestBlockEntity::new, PCBlocks.SHADOW_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<IceChestBlockEntity>> ICE_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "ice_chest_block_entity", () -> BlockEntityType.Builder.of(IceChestBlockEntity::new, PCBlocks.ICE_CHEST.get()).build(null)
   );
   public static final RegistryObject<BlockEntityType<CoralChestBlockEntity>> CORAL_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
      "coral_chest_block_entity", () -> BlockEntityType.Builder.of(CoralChestBlockEntity::new, PCBlocks.CORAL_CHEST.get()).build(null)
   );
}
