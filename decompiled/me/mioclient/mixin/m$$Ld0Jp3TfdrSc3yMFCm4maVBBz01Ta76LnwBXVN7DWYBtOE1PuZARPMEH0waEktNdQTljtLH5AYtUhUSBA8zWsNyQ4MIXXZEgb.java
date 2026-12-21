package me.mioclient.mixin;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoolArgumentType.class)
public class m$$Ld0Jp3TfdrSc3yMFCm4maVBBz01Ta76LnwBXVN7DWYBtOE1PuZARPMEH0waEktNdQTljtLH5AYtUhUSBA8zWsNyQ4MIXXZEgb {
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "parse(Lcom/mojang/brigadier/StringReader;)Ljava/lang/Boolean;", at = @At("HEAD"), remap = false, cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      StringReader var1, CallbackInfoReturnable var2
   ) {
      String var3 = var1.readString();
      if (!var3.equals("0") && !var3.equalsIgnoreCase("false")) {
         if (!var3.equals("1") && !var3.equalsIgnoreCase("true")) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidBool().createWithContext(var1, var3);
         }

         var2.setReturnValue(true);
      } else {
         var2.setReturnValue(false);
      }
   }
}
