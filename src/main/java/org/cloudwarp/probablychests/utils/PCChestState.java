package org.cloudwarp.probablychests.utils;

import net.minecraft.util.StringRepresentable;

public enum PCChestState implements StringRepresentable {
   OPEN("open"),
   OPENED("opened"),
   CLOSE("close"),
   CLOSED("closed");

   private final String name;

   PCChestState(String name) {
      this.name = name;
   }

   public String getSerializedName() {
      return this.name;
   }
}
