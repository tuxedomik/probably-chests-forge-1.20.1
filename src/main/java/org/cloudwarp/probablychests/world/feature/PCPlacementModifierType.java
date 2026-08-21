package org.cloudwarp.probablychests.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;

public class PCPlacementModifierType {
   public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIERS = DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, ProbablyChests.MOD_ID);

   public static final RegistryObject<PlacementModifierType<PCGroundPlacementModifier>> CHEST_SCAN = register("chest_scan", PCGroundPlacementModifier.MODIFIER_CODEC);
   public static final RegistryObject<PlacementModifierType<PCRarityFilterPlacementModifier>> PC_RARITY = register("pc_rarity", PCRarityFilterPlacementModifier.MODIFIER_CODEC);
   public static final RegistryObject<PlacementModifierType<PCSolidGroundPlacementModifier>> SOLID_CHECK = register("sold_check", PCSolidGroundPlacementModifier.MODIFIER_CODEC);

   private static <P extends PlacementModifier> RegistryObject<PlacementModifierType<P>> register(String name, Codec<P> codec) {
      return PLACEMENT_MODIFIERS.register(name, () -> () -> codec);
   }
}
