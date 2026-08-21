package org.cloudwarp.probablychests.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements.Type;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.cloudwarp.probablychests.entity.PCChestMimic;
import org.cloudwarp.probablychests.entity.PCChestMimicPet;

public class PCEntities {
   public static final EntityType<PCChestMimic> NORMAL_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "normal_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> LUSH_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "lush_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> AZURE_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "azure_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> STONE_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "stone_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> GOLD_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "gold_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> NETHER_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "nether_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> SHADOW_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "shadow_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> ICE_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "ice_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimic> CORAL_CHEST_MIMIC = (EntityType<PCChestMimic>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "coral_chest_mimic"),
      FabricEntityTypeBuilder.createMob()
         .entityFactory(PCChestMimic::new)
         .spawnGroup(MobCategory.MONSTER)
         .spawnRestriction(Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, PCChestMimic::canSpawn)
         .dimensions(EntityDimensions.fixed(0.9F, 0.9F))
         .build()
   );
   public static final EntityType<PCChestMimicPet> NORMAL_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "normal_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> LUSH_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "lush_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> AZURE_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "azure_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> STONE_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "stone_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> GOLD_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "gold_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> NETHER_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "nether_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> SHADOW_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "shadow_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> ICE_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "ice_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );
   public static final EntityType<PCChestMimicPet> CORAL_CHEST_MIMIC_PET = (EntityType<PCChestMimicPet>)Registry.register(
      BuiltInRegistries.ENTITY_TYPE,
      new ResourceLocation("probablychests", "coral_chest_mimic_pet"),
      FabricEntityTypeBuilder.create(MobCategory.CREATURE, PCChestMimicPet::new).dimensions(EntityDimensions.fixed(0.9F, 0.9F)).build()
   );

   public static void init() {
      FabricDefaultAttributeRegistry.register(NORMAL_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(LUSH_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(AZURE_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(STONE_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(GOLD_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(NETHER_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(SHADOW_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(ICE_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(CORAL_CHEST_MIMIC, PCChestMimic.createMobAttributes());
      FabricDefaultAttributeRegistry.register(NORMAL_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(LUSH_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(AZURE_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(STONE_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(GOLD_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(NETHER_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(SHADOW_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(ICE_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
      FabricDefaultAttributeRegistry.register(CORAL_CHEST_MIMIC_PET, PCChestMimicPet.createMobAttributes());
   }
}
