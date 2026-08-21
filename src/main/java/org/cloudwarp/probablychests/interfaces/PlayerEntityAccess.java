package org.cloudwarp.probablychests.interfaces;

import java.util.UUID;
import net.minecraft.world.Container;
import org.cloudwarp.probablychests.entity.PCTameablePetWithInventory;

public interface PlayerEntityAccess {
   void openMimicInventory(PCTameablePetWithInventory var1, Container var2);

   void addPetMimicToOwnedList(UUID var1);

   void removePetMimicFromOwnedList(UUID var1);

   int abandonMimics();

   int getNumberOfPetMimics();

   boolean checkForMimicLimit();

   void addMimicToKeepList(UUID var1);

   void removeMimicFromKeepList(UUID var1);

   boolean isMimicInKeepList(UUID var1);
}
