package org.cloudwarp.probablychests.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class PetMimicKeyItem extends Item {
   public PetMimicKeyItem(Properties settings) {
      super(settings);
   }

   public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
      tooltipComponents.add(Component.translatable("item.probablychests.pet_mimic_key.tooltip"));
   }
}
