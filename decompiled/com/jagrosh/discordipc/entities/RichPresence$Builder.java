package com.jagrosh.discordipc.entities;

import com.google.gson.JsonArray;

public class RichPresence$Builder {
   public String state;
   public String details;
   public long startTimestamp;
   public long endTimestamp;
   public String largeImageKey;
   public String largeImageText;
   public String smallImageKey;
   public String smallImageText;
   public String partyId;
   public int partySize;
   public int partyMax;
   public int partyPrivacy;
   public String matchSecret;
   public String joinSecret;
   public String spectateSecret;
   public JsonArray buttons;
   public boolean instance;

   public RichPresence build() {
      return new RichPresence(
         this.state,
         this.details,
         this.startTimestamp,
         this.endTimestamp,
         this.largeImageKey,
         this.largeImageText,
         this.smallImageKey,
         this.smallImageText,
         this.partyId,
         this.partySize,
         this.partyMax,
         this.partyPrivacy,
         this.matchSecret,
         this.joinSecret,
         this.spectateSecret,
         this.buttons,
         this.instance
      );
   }

   public RichPresence$Builder setState(String var1) {
      this.state = var1;
      return this;
   }

   public RichPresence$Builder setDetails(String var1) {
      this.details = var1;
      return this;
   }

   public RichPresence$Builder setStartTimestamp(long var1) {
      this.startTimestamp = var1;
      return this;
   }

   public RichPresence$Builder setEndTimestamp(long var1) {
      this.endTimestamp = var1;
      return this;
   }

   public RichPresence$Builder setLargeImage(String var1, String var2) {
      this.largeImageKey = var1;
      this.largeImageText = var2;
      return this;
   }

   public RichPresence$Builder setLargeImage(String var1) {
      return this.setLargeImage(var1, null);
   }

   public RichPresence$Builder setSmallImage(String var1, String var2) {
      this.smallImageKey = var1;
      this.smallImageText = var2;
      return this;
   }

   public RichPresence$Builder setSmallImage(String var1) {
      return this.setSmallImage(var1, null);
   }

   public RichPresence$Builder setParty(String var1, int var2, int var3, int var4) {
      this.partyId = var1;
      this.partySize = var2;
      this.partyMax = var3;
      this.partyPrivacy = var4;
      return this;
   }

   public RichPresence$Builder setMatchSecret(String var1) {
      this.matchSecret = var1;
      return this;
   }

   public RichPresence$Builder setJoinSecret(String var1) {
      this.joinSecret = var1;
      return this;
   }

   public RichPresence$Builder setSpectateSecret(String var1) {
      this.spectateSecret = var1;
      return this;
   }

   public RichPresence$Builder setButtons(JsonArray var1) {
      this.buttons = var1;
      return this;
   }

   public RichPresence$Builder setInstance(boolean var1) {
      this.instance = var1;
      return this;
   }
}
