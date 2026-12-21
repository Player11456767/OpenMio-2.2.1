package me.mioclient.mixin;

import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..ZvbGDU4FN1YoSkxBe0OdwnjmnR9qyYvRdtMLelcnSCZB3VLlrO8ECzTvegv29XaCBhfmoT9Q55ldP8akM3c21IQJaWxlmjLao;
import net.minecraft.client.option.NarratorMode;
import net.minecraft.client.util.NarratorManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NarratorManager.class)
public class m$$BZ65RmIfNTHlZVLTqiF3x3BrBHVqWNjci96p9rTkcqp5g8Ns6PKdf6DlvGRy6FZeXBK6HKN9N1nkVusc6Mo8oQYYxaFGA8Vlc {
   private static ZvbGDU4FN1YoSkxBe0OdwnjmnR9qyYvRdtMLelcnSCZB3VLlrO8ECzTvegv29XaCBhfmoT9Q55ldP8akM3c21IQJaWxlmjLao m$$nPOv40VwqbKwal7iXnfBZnLO7uxT1UUy4s8On2O1x1lDN1E2KgSimXS0RjZ94eRWtg4XuRmJOPvSzq2d5d35yKY3QBAUlMQOM = (ZvbGDU4FN1YoSkxBe0OdwnjmnR9qyYvRdtMLelcnSCZB3VLlrO8ECzTvegv29XaCBhfmoT9Q55ldP8akM3c21IQJaWxlmjLao)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         ZvbGDU4FN1YoSkxBe0OdwnjmnR9qyYvRdtMLelcnSCZB3VLlrO8ECzTvegv29XaCBhfmoT9Q55ldP8akM3c21IQJaWxlmjLao.class
      );
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "getNarratorMode", at = @At("HEAD"), cancellable = true)
   private void m$$yDK4FTzT0i2VDZNDh5GziSLpLFnovzLlp04OMlyk2IbrNPsl5ZAX8OxCoTUJrTJ1PmqFEP1mlK8KKb9bceSGkNjoKEghmz29t(CallbackInfoReturnable var1) {
      if (m$$nPOv40VwqbKwal7iXnfBZnLO7uxT1UUy4s8On2O1x1lDN1E2KgSimXS0RjZ94eRWtg4XuRmJOPvSzq2d5d35yKY3QBAUlMQOM.isToggled()) {
         var1.setReturnValue(NarratorMode.field_18176);
      }
   }

   @Inject(method = "onModeChange", at = @At("HEAD"), cancellable = true)
   private void m$$qtpdMhw2QlSmCHxorxwgF6r42fzxc39tGpqEUu6AYtSnEhUSsUW8rmA5qHGTxhzR0G72uLnBdFuHnO6kryAFghi7OxJn6VmFo(CallbackInfo var1) {
      if (m$$nPOv40VwqbKwal7iXnfBZnLO7uxT1UUy4s8On2O1x1lDN1E2KgSimXS0RjZ94eRWtg4XuRmJOPvSzq2d5d35yKY3QBAUlMQOM.isToggled()) {
         var1.cancel();
      }
   }
}
