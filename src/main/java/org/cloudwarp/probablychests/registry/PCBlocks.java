package org.cloudwarp.probablychests.registry;

import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.block.PCChestBlock;
import org.cloudwarp.probablychests.block.PCChestTypes;
import org.cloudwarp.probablychests.block.PCPot;
import org.cloudwarp.probablychests.block.PCPotTypes;

public class PCBlocks {
   public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ProbablyChests.MOD_ID);
   public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ProbablyChests.MOD_ID);

   public static final RegistryObject<Block> LUSH_CHEST = registerBlock("lush_chest", () -> new PCChestBlock(PCChestTypes.LUSH.setting(), PCChestTypes.LUSH));
   public static final RegistryObject<Block> NORMAL_CHEST = registerBlock("normal_chest", () -> new PCChestBlock(PCChestTypes.NORMAL.setting(), PCChestTypes.NORMAL));
   public static final RegistryObject<Block> AZURE_CHEST = registerBlock("azure_chest", () -> new PCChestBlock(PCChestTypes.AZURE.setting(), PCChestTypes.AZURE));
   public static final RegistryObject<Block> STONE_CHEST = registerBlock("stone_chest", () -> new PCChestBlock(PCChestTypes.STONE.setting(), PCChestTypes.STONE));
   public static final RegistryObject<Block> GOLD_CHEST = registerBlock("gold_chest", () -> new PCChestBlock(PCChestTypes.GOLD.setting(), PCChestTypes.GOLD));
   public static final RegistryObject<Block> NETHER_CHEST = registerBlock("nether_chest", () -> new PCChestBlock(PCChestTypes.NETHER.setting(), PCChestTypes.NETHER));
   public static final RegistryObject<Block> SHADOW_CHEST = registerBlock("shadow_chest", () -> new PCChestBlock(PCChestTypes.SHADOW.setting(), PCChestTypes.SHADOW));
   public static final RegistryObject<Block> ICE_CHEST = registerBlock("ice_chest", () -> new PCChestBlock(PCChestTypes.ICE.setting(), PCChestTypes.ICE));
   public static final RegistryObject<Block> CORAL_CHEST = registerBlock("coral_chest", () -> new PCChestBlock(PCChestTypes.CORAL.setting(), PCChestTypes.CORAL));
   public static final RegistryObject<Block> LUSH_POT = registerBlock("lush_pot", () -> new PCPot(PCPotTypes.LUSH.setting(), PCVoxelShapes.POT_VOXELSHAPE));
   public static final RegistryObject<Block> NORMAL_POT = registerBlock("normal_pot", () -> new PCPot(PCPotTypes.NORMAL.setting(), PCVoxelShapes.POT_VOXELSHAPE));
   public static final RegistryObject<Block> ROCKY_POT = registerBlock("rocky_pot", () -> new PCPot(PCPotTypes.ROCKY.setting(), PCVoxelShapes.POT_VOXELSHAPE));
   public static final RegistryObject<Block> NETHER_POT = registerBlock("nether_pot", () -> new PCPot(PCPotTypes.NETHER.setting(), PCVoxelShapes.POT_VOXELSHAPE));

   private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> blockSupplier) {
      RegistryObject<T> block = BLOCKS.register(name, blockSupplier);
      ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
      return block;
   }
}
