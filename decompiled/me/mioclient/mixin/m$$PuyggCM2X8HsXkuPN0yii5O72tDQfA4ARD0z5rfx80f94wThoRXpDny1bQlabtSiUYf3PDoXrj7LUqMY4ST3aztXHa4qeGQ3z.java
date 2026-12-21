package me.mioclient.mixin;

import me.mioclient.m..oVmiiCFr6u7QXJ0RuVoXFbTs2ijeW5BdxFF0rPLBgoZ6eAvbjBRKJP47q08yik5JvhMqsETskETWWaRgfy7quFHhECiTyu4FG;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StatusEffectInstance.class)
public class m$$PuyggCM2X8HsXkuPN0yii5O72tDQfA4ARD0z5rfx80f94wThoRXpDny1bQlabtSiUYf3PDoXrj7LUqMY4ST3aztXHa4qeGQ3z
   implements oVmiiCFr6u7QXJ0RuVoXFbTs2ijeW5BdxFF0rPLBgoZ6eAvbjBRKJP47q08yik5JvhMqsETskETWWaRgfy7quFHhECiTyu4FG {
   @Shadow
   private int field_5895;
   @Unique
   private int m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "<init>(Lnet/minecraft/registry/entry/RegistryEntry;IIZZZLnet/minecraft/entity/effect/StatusEffectInstance;)V", at = @At("TAIL"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      RegistryEntry var1, int var2, int var3, boolean var4, boolean var5, boolean var6, StatusEffectInstance var7, CallbackInfo var8
   ) {
      this.m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD = var2;
   }

   @Inject(method = "copyFrom", at = @At("TAIL"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      StatusEffectInstance var1, CallbackInfo var2
   ) {
      this.m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD = var1.method_5584();
   }

   @Inject(
      method = "upgrade",
      at = @At(value = "FIELD", target = "Lnet/minecraft/entity/effect/StatusEffectInstance;duration:I", opcode = 181, shift = Shift.AFTER)
   )
   private void m$$FRUoLijfpaF0AscB8mUhrhNdNEblEiPOZuoJxqug1epMQkvhce1Jg2Cq3ct30g7xTvsaqo4EG8Syw6bOlNV2NSj6wmJMo13uj(CallbackInfoReturnable var1) {
      this.m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD = this.field_5895;
   }

   public float mio$getDurationRation() {
      return (float)this.field_5895 / this.m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD;
   }
}
