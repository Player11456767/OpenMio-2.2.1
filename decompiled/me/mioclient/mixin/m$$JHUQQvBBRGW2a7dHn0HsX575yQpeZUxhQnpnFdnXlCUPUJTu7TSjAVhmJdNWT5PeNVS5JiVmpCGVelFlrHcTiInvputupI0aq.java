package me.mioclient.mixin;

import me.mioclient.m..lnDF2xI8YidbRK8zBib8oQvfxCnz43Uhz3dOw8j4F2C4YWOxfO5UE5QjNx4ZhiXBvIDFC1Y5ip7irevRiUZ7hWpHoF9cwCqQL;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystalEntity.class)
public class m$$JHUQQvBBRGW2a7dHn0HsX575yQpeZUxhQnpnFdnXlCUPUJTu7TSjAVhmJdNWT5PeNVS5JiVmpCGVelFlrHcTiInvputupI0aq
   implements lnDF2xI8YidbRK8zBib8oQvfxCnz43Uhz3dOw8j4F2C4YWOxfO5UE5QjNx4ZhiXBvIDFC1Y5ip7irevRiUZ7hWpHoF9cwCqQL {
   @Unique
   private long spawnTime;
   @Unique
   private boolean m$$SsLc7eBJHlInEW7iSH9SomqLE7mDf2odLbJBT50cQYSME3FtGAa7VkAc20R0Lq2nwraykxhYiCfIkuwl8F1XVWPsGvwUpiMKz;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "<init>(Lnet/minecraft/entity/EntityType;Lnet/minecraft/world/World;)V", at = @At("RETURN"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.spawnTime = System.currentTimeMillis();
      this.m$$SsLc7eBJHlInEW7iSH9SomqLE7mDf2odLbJBT50cQYSME3FtGAa7VkAc20R0Lq2nwraykxhYiCfIkuwl8F1XVWPsGvwUpiMKz = false;
   }

   public long getSpawnTime() {
      return this.spawnTime;
   }

   public boolean isMioAttacked() {
      return this.m$$SsLc7eBJHlInEW7iSH9SomqLE7mDf2odLbJBT50cQYSME3FtGAa7VkAc20R0Lq2nwraykxhYiCfIkuwl8F1XVWPsGvwUpiMKz;
   }

   public void setMioAttacked(boolean var1) {
      this.m$$SsLc7eBJHlInEW7iSH9SomqLE7mDf2odLbJBT50cQYSME3FtGAa7VkAc20R0Lq2nwraykxhYiCfIkuwl8F1XVWPsGvwUpiMKz = var1;
   }
}
