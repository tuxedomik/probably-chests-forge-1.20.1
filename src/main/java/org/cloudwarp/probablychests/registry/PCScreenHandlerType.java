package org.cloudwarp.probablychests.registry;

import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.screenhandlers.PCChestScreenHandler;
import org.cloudwarp.probablychests.screenhandlers.PCMimicScreenHandler;

public class PCScreenHandlerType {
   public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ProbablyChests.MOD_ID);

   public static final RegistryObject<MenuType<PCChestScreenHandler>> PC_CHEST = MENUS.register(
      "pc_chest_screen_handler", () -> new MenuType<>(PCChestScreenHandler::new, FeatureFlagSet.of())
   );

   public static final RegistryObject<MenuType<PCMimicScreenHandler>> PC_CHEST_MIMIC = MENUS.register(
      "pc_chest_mimic_screen_handler", () -> IForgeMenuType.create(PCMimicScreenHandler::createScreenHandler)
   );
}
