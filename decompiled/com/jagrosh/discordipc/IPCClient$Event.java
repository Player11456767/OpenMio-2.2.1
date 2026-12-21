package com.jagrosh.discordipc;

public enum IPCClient$Event {
   NULL(false),
   READY(false),
   ERROR(false),
   ACTIVITY_JOIN(true),
   ACTIVITY_SPECTATE(true),
   ACTIVITY_JOIN_REQUEST(true),
   UNKNOWN(false);

   public final boolean subscribable;

   public IPCClient$Event(boolean var3) {
      this.subscribable = var3;
   }

   public static IPCClient$Event of(String var0) {
      if (var0 == null) {
         return NULL;
      } else {
         for (IPCClient$Event var4 : values()) {
            if (var4 != UNKNOWN && var4.name().equalsIgnoreCase(var0)) {
               return var4;
            }
         }

         return UNKNOWN;
      }
   }

   public boolean isSubscribable() {
      return this.subscribable;
   }
}
