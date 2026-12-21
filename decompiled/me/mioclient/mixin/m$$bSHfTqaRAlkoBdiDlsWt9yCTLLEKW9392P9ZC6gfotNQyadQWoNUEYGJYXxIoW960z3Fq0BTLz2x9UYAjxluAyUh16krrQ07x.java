package me.mioclient.mixin;

import me.mioclient.m..pg4fXk6Wo87bKf67vbq6DEsAsVoqjbszFEda9t0w2aYTry4vLEgBFfhiDFWAU7miumZfGzaSlzNwYejv29xPTYzpvZPLcdHBr;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Particle.class)
public class m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x
   implements pg4fXk6Wo87bKf67vbq6DEsAsVoqjbszFEda9t0w2aYTry4vLEgBFfhiDFWAU7miumZfGzaSlzNwYejv29xPTYzpvZPLcdHBr {
   @Shadow
   protected float field_3841;
   @Unique
   private float m$$PEGBaEOAvl7reQhiGC2oQxd3vO4wuP9uqEfogjHIaRqVks1pR7N1EgbPI5yyNX8uMhdBy8pXRQLfkZSHEC5cahVen75riHykf;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "<init>(Lnet/minecraft/client/world/ClientWorld;DDD)V", at = @At("TAIL"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      ClientWorld var1, double var2, double var4, double var6, CallbackInfo var8
   ) {
      this.m$$PEGBaEOAvl7reQhiGC2oQxd3vO4wuP9uqEfogjHIaRqVks1pR7N1EgbPI5yyNX8uMhdBy8pXRQLfkZSHEC5cahVen75riHykf = this.field_3841;
   }

   @ModifyVariable(method = "setAlpha", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private float m$$h6YK9QjDoMTr6MXOhtlGTjBp7y0YtqKAgZLe07Ls67QzPUmzRr17jYrMRTv0uHNS5s8YWDE9aAK2nmZbLbd8ZKM3Ox497EJfz(float var1) {
      return var1 * this.m$$PEGBaEOAvl7reQhiGC2oQxd3vO4wuP9uqEfogjHIaRqVks1pR7N1EgbPI5yyNX8uMhdBy8pXRQLfkZSHEC5cahVen75riHykf;
   }

   public void mio$setInitialAlpha(float var1) {
      this.m$$PEGBaEOAvl7reQhiGC2oQxd3vO4wuP9uqEfogjHIaRqVks1pR7N1EgbPI5yyNX8uMhdBy8pXRQLfkZSHEC5cahVen75riHykf = var1;
      this.field_3841 = var1;
   }

   public float mio$getInitialAlpha() {
      return this.m$$PEGBaEOAvl7reQhiGC2oQxd3vO4wuP9uqEfogjHIaRqVks1pR7N1EgbPI5yyNX8uMhdBy8pXRQLfkZSHEC5cahVen75riHykf;
   }
}
