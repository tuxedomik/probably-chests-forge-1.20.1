package org.cloudwarp.probablychests.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;

public class PCCreativeTabs {
   public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ProbablyChests.MOD_ID);

   public static final RegistryObject<CreativeModeTab> PROBABLY_CHESTS_TAB = CREATIVE_MODE_TABS.register(
      "probablychests",
      () -> CreativeModeTab.builder()
         .icon(() -> new ItemStack(PCBlocks.NORMAL_CHEST.get()))
         .title(Component.literal("Probably Chests"))
         .displayItems((parameters, output) -> {
            PCBlocks.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
            PCItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
         })
         .build()
   );
}
