package org.cloudwarp.probablychests.registry;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.item.GoldKeyItem;
import org.cloudwarp.probablychests.item.GoldLockItem;
import org.cloudwarp.probablychests.item.IronKeyItem;
import org.cloudwarp.probablychests.item.IronLockItem;
import org.cloudwarp.probablychests.item.MimicCoreItem;
import org.cloudwarp.probablychests.item.MimicHandBellItem;
import org.cloudwarp.probablychests.item.MimicKeyItem;
import org.cloudwarp.probablychests.item.PetMimicKeyItem;
import org.cloudwarp.probablychests.item.VoidKeyItem;
import org.cloudwarp.probablychests.item.VoidLockItem;

public class PCItems {
   public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ProbablyChests.MOD_ID);

   public static final RegistryObject<Item> MIMIC_KEY = ITEMS.register("mimic_key", () -> new MimicKeyItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> MIMIC_KEY_FRAGMENT = ITEMS.register("mimic_key_fragment", () -> new Item(new Item.Properties()));
   public static final RegistryObject<Item> MIMIC_CORE = ITEMS.register("mimic_core", () -> new MimicCoreItem(new Item.Properties().stacksTo(1)));
   public static final RegistryObject<Item> PET_MIMIC_KEY = ITEMS.register("pet_mimic_key", () -> new PetMimicKeyItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> MIMIC_HAND_BELL = ITEMS.register("mimic_hand_bell", () -> new MimicHandBellItem(new Item.Properties().stacksTo(1)));
   public static final RegistryObject<Item> IRON_KEY = ITEMS.register("iron_key", () -> new IronKeyItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> IRON_LOCK = ITEMS.register("iron_lock", () -> new IronLockItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> GOLD_KEY = ITEMS.register("gold_key", () -> new GoldKeyItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> GOLD_LOCK = ITEMS.register("gold_lock", () -> new GoldLockItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> VOID_KEY = ITEMS.register("void_key", () -> new VoidKeyItem(new Item.Properties().stacksTo(16)));
   public static final RegistryObject<Item> VOID_LOCK = ITEMS.register("void_lock", () -> new VoidLockItem(new Item.Properties().stacksTo(16)));
}
