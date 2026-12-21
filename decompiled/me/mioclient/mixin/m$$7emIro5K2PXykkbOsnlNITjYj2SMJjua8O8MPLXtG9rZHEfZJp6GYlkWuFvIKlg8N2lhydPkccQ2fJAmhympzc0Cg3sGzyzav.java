package me.mioclient.mixin;

import com.mojang.authlib.GameProfile;
import me.mioclient.m..YKijqkQLQFlJwGQrCPIf2qAeeJp0LiZ6TFS5dSgZkU3mS0GioiPLQzm08gbfsDQvbcNEGYQ9eOQB0bGLbkkn73y1F2xsqvkEt;
import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerListEntry.class)
public class m$$7emIro5K2PXykkbOsnlNITjYj2SMJjua8O8MPLXtG9rZHEfZJp6GYlkWuFvIKlg8N2lhydPkccQ2fJAmhympzc0Cg3sGzyzav
   implements YKijqkQLQFlJwGQrCPIf2qAeeJp0LiZ6TFS5dSgZkU3mS0GioiPLQzm08gbfsDQvbcNEGYQ9eOQB0bGLbkkn73y1F2xsqvkEt {
   @Unique
   private long m$$7P45LDDzJIxz54EievD7Sm9rJ0iZLHcZUwdAX6KYBzZYNs6US9mg8Vnd1Om7m80nWt71eOaiCVWt6K0N8R1VIxdmuAq74WjFT;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "<init>(Lcom/mojang/authlib/GameProfile;Z)V", at = @At("TAIL"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      GameProfile var1, boolean var2, CallbackInfo var3
   ) {
      this.m$$7P45LDDzJIxz54EievD7Sm9rJ0iZLHcZUwdAX6KYBzZYNs6US9mg8Vnd1Om7m80nWt71eOaiCVWt6K0N8R1VIxdmuAq74WjFT = System.currentTimeMillis();
   }

   public long mio$getJoinTime() {
      return this.m$$7P45LDDzJIxz54EievD7Sm9rJ0iZLHcZUwdAX6KYBzZYNs6US9mg8Vnd1Om7m80nWt71eOaiCVWt6K0N8R1VIxdmuAq74WjFT;
   }
}
