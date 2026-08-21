package org.cloudwarp.probablychests.registry;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;

public class PCLootTables {
   private static final Set<ResourceLocation> PC_LOOT_TABLES = Sets.newHashSet();
   public static final ResourceLocation LUSH_CHEST = register("probablychests:chests/lush_pc_chests");
   public static final ResourceLocation NORMAL_CHEST = register("probablychests:chests/normal_pc_chests");
   public static final ResourceLocation AZURE_CHEST = register("probablychests:chests/azure_pc_chests");
   public static final ResourceLocation STONE_CHEST = register("probablychests:chests/stone_pc_chests");
   public static final ResourceLocation GOLD_CHEST = register("probablychests:chests/gold_pc_chests");
   public static final ResourceLocation NETHER_CHEST = register("probablychests:chests/nether_pc_chests");
   public static final ResourceLocation SHADOW_CHEST = register("probablychests:chests/shadow_pc_chests");
   public static final ResourceLocation ICE_CHEST = register("probablychests:chests/ice_pc_chests");
   public static final ResourceLocation CORAL_CHEST = register("probablychests:chests/coral_pc_chests");

   private static ResourceLocation register(String id) {
      return registerLootTable(new ResourceLocation(id));
   }

   private static ResourceLocation registerLootTable(ResourceLocation id) {
      if (PC_LOOT_TABLES.add(id)) {
         return id;
      } else {
         throw new IllegalArgumentException(id + " is already a registered built-in loot table");
      }
   }

   public static void init() {
   }
}
