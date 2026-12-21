package me.mioclient.mixin;

import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..U06wAdbal9c2tydaZHi7748TVcVwW2bZgovjk7GFooaETKTiOhGg9yB0lZ1Y8aexU4VR3M8NH2waRfLg74cum1hWwGVHrgrQm;
import me.mioclient.m..YZAjSEUS388YlLEL4zXt5nPTobxPVIIL5hjsi0sCAOxzhpCP8kX10wPJML4c8Hc8xhMA8ZQx6EbeSYTCVELEUt4jFGFpVmJk7;
import me.mioclient.m..gb6bwZF4wCl9x3wMViBdlDB0CjnOJJwfyX0rJblHgyBEWcltK4VkEHyvBz7fOAloUcBf2p8hoHRfRhqeX418hpsHCHfIA5qdU;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Keyboard.class)
public class m$$wUJMfrboBIslJVBPiPtTM3gGDZsGC4df6Z5DNd3DCjsRAbjuud4KCzHG2dDB4GMAuSpH5Suqb9Kn1SdxTXVkSOXoDigh13tr1 {
   @Shadow
   @Final
   private MinecraftClient field_1678;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "onKey", at = @At("TAIL"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      long var1, int var3, int var4, int var5, int var6, CallbackInfo var7
   ) {
      if (var3 >= 0 && this.field_1678.field_1755 == null && var5 == 1) {
         gb6bwZF4wCl9x3wMViBdlDB0CjnOJJwfyX0rJblHgyBEWcltK4VkEHyvBz7fOAloUcBf2p8hoHRfRhqeX418hpsHCHfIA5qdU var8 = new gb6bwZF4wCl9x3wMViBdlDB0CjnOJJwfyX0rJblHgyBEWcltK4VkEHyvBz7fOAloUcBf2p8hoHRfRhqeX418hpsHCHfIA5qdU(
            var3, false
         );
         RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg
            .m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(var8);
         if (var8.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
            var7.cancel();
         }
      }
   }

   @Inject(method = "onChar", at = @At("HEAD"))
   public void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      long var1, int var3, int var4, CallbackInfo var5
   ) {
      if (this.field_1678.field_1755 == null && var1 == this.field_1678.method_22683().method_4490()) {
         YZAjSEUS388YlLEL4zXt5nPTobxPVIIL5hjsi0sCAOxzhpCP8kX10wPJML4c8Hc8xhMA8ZQx6EbeSYTCVELEUt4jFGFpVmJk7 var6 = new YZAjSEUS388YlLEL4zXt5nPTobxPVIIL5hjsi0sCAOxzhpCP8kX10wPJML4c8Hc8xhMA8ZQx6EbeSYTCVELEUt4jFGFpVmJk7(
            var3
         );
         RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg
            .m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(var6);
      }
   }

   @Inject(method = "processF3", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V", shift = Shift.BEFORE))
   private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(int var1, CallbackInfoReturnable var2) {
      U06wAdbal9c2tydaZHi7748TVcVwW2bZgovjk7GFooaETKTiOhGg9yB0lZ1Y8aexU4VR3M8NH2waRfLg74cum1hWwGVHrgrQm.m$$CL6NYLIBLHbr0K8gAcfR5vcRPCgK4WY3gxvoax8WaZR2pMnNUADyWNtdI0csY7EYyxIC3tCmJtZb39OMmbKvhPvXI5lQbqjVR = true;
   }

   @Inject(method = "processF3", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V", shift = Shift.AFTER))
   private void m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(int var1, CallbackInfoReturnable var2) {
      U06wAdbal9c2tydaZHi7748TVcVwW2bZgovjk7GFooaETKTiOhGg9yB0lZ1Y8aexU4VR3M8NH2waRfLg74cum1hWwGVHrgrQm.m$$CL6NYLIBLHbr0K8gAcfR5vcRPCgK4WY3gxvoax8WaZR2pMnNUADyWNtdI0csY7EYyxIC3tCmJtZb39OMmbKvhPvXI5lQbqjVR = false;
   }
}
