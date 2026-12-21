package me.mioclient.mixin;

import me.mioclient.m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim;
import me.mioclient.m..mX1FqMWwTWRwklTGgChscPRawoeRFgadk86TvHELxA58u2dGUj6boG8Ug1eafb82lU18gk3oR4aH8eKbDaTlVL2IGaWLPaonI;
import me.mioclient.m..v2Ntrz9DW2Zdx1fnXRhy9F5Z9SNTwMgtvXGpCystNafRKjXPdVFEkFdm8BoyX4aRZeQATYGKb88qACmyHoWbzzS1KRBokF3PY;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class m$$T7kqf5nxAXDABAbzvuHY1Ht2CtHnT5niDVYUVT4zyOyBn0cd08tErvgwd404GiBTv40eLmrcOq0VUP3SEYS0DCG3UaWw3gtHh extends Screen {
   private static v2Ntrz9DW2Zdx1fnXRhy9F5Z9SNTwMgtvXGpCystNafRKjXPdVFEkFdm8BoyX4aRZeQATYGKb88qACmyHoWbzzS1KRBokF3PY illegaldisconnect = (v2Ntrz9DW2Zdx1fnXRhy9F5Z9SNTwMgtvXGpCystNafRKjXPdVFEkFdm8BoyX4aRZeQATYGKb88qACmyHoWbzzS1KRBokF3PY)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         v2Ntrz9DW2Zdx1fnXRhy9F5Z9SNTwMgtvXGpCystNafRKjXPdVFEkFdm8BoyX4aRZeQATYGKb88qACmyHoWbzzS1KRBokF3PY.class
      );
   @Unique
   private boolean m$$1kRxp1daRLBEMNSJJORUbv8eub5FnNUnFzca1AJ16dQ64XHuQWdpLpJKoMtJp9QCoUV55XmTRz1Ry9O3lqn0iS3iurLJmPjHX;
   private static mX1FqMWwTWRwklTGgChscPRawoeRFgadk86TvHELxA58u2dGUj6boG8Ug1eafb82lU18gk3oR4aH8eKbDaTlVL2IGaWLPaonI m$$a5eODVMQD2muwvTO43lZ1ucjZl4FhxrEJeevDjQD6VL7UhHsF8VVTUEVZ3pLqZMzxmOFfv70rlTc8265XS3zJfP9VIKWCCSbZ = (mX1FqMWwTWRwklTGgChscPRawoeRFgadk86TvHELxA58u2dGUj6boG8Ug1eafb82lU18gk3oR4aH8eKbDaTlVL2IGaWLPaonI)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         mX1FqMWwTWRwklTGgChscPRawoeRFgadk86TvHELxA58u2dGUj6boG8Ug1eafb82lU18gk3oR4aH8eKbDaTlVL2IGaWLPaonI.class
      );
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Shadow
   protected abstract void method_47632();

   protected m$$T7kqf5nxAXDABAbzvuHY1Ht2CtHnT5niDVYUVT4zyOyBn0cd08tErvgwd404GiBTv40eLmrcOq0VUP3SEYS0DCG3UaWw3gtHh(Text var1) {
      super(var1);
   }

   @Inject(method = "disconnect", at = @At("HEAD"), cancellable = true)
   private void m$$fIHJjiNpd5FbKFtiMTTHoTvq5ynbCGuLvof5U0yGEfvBR3Ktg9NLo5x0TXsHGIMYCNnNvySKTnJ90rPAostsVBFMSioVkQMh3(CallbackInfo var1) {
      if (m$$a5eODVMQD2muwvTO43lZ1ucjZl4FhxrEJeevDjQD6VL7UhHsF8VVTUEVZ3pLqZMzxmOFfv70rlTc8265XS3zJfP9VIKWCCSbZ.isToggled()
         && (Boolean)m$$a5eODVMQD2muwvTO43lZ1ucjZl4FhxrEJeevDjQD6VL7UhHsF8VVTUEVZ3pLqZMzxmOFfv70rlTc8265XS3zJfP9VIKWCCSbZ.m$$DdSIHoNuWtnILCZZ8YwHjtruDaLOkPVBfbXsB7QAW8XABhLOUp1iVN7EMUI0ywj0KKwnMGPSbpTDWBHMdTUzjQ0XjoJMSKC5W
            .getValue()
         && !this.m$$1kRxp1daRLBEMNSJJORUbv8eub5FnNUnFzca1AJ16dQ64XHuQWdpLpJKoMtJp9QCoUV55XmTRz1Ry9O3lqn0iS3iurLJmPjHX) {
         this.field_22787.method_1507(new dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim(() -> {
            this.m$$1kRxp1daRLBEMNSJJORUbv8eub5FnNUnFzca1AJ16dQ64XHuQWdpLpJKoMtJp9QCoUV55XmTRz1Ry9O3lqn0iS3iurLJmPjHX = true;
            this.method_47632();
         }));
         var1.cancel();
      } else {
         if (illegaldisconnect.isToggled() && this.field_22787.field_1724 != null && !this.field_22787.method_1542()) {
            illegaldisconnect.m$$26GpwXuBQweslkdJSqOhIVNLEtPrpWEYoM9Hm54Smeqfdy61Dk0SwqwWnK4froWRM3mahiKqpBzRJXLSGGS5y16Vr6JGQRsd7(
               (
                     (
                                 (-1108312277 >>> 17 | -1108312277 << 15)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & 65535
                              )
                           << 7
                        | (
                                 (-1108312277 >>> 17 | -1108312277 << 15)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & 65535
                              )
                           >>> 25
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 8
            );
            var1.cancel();
         }
      }
   }
}
