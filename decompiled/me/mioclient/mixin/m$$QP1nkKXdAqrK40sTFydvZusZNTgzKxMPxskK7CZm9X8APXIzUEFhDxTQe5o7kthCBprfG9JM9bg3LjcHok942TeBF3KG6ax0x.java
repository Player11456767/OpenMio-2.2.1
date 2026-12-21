package me.mioclient.mixin;

import me.mioclient.m..T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.MooshroomMushroomFeatureRenderer;
import net.minecraft.client.render.entity.state.MooshroomEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MooshroomMushroomFeatureRenderer.class)
public class m$$QP1nkKXdAqrK40sTFydvZusZNTgzKxMPxskK7CZm9X8APXIzUEFhDxTQe5o7kthCBprfG9JM9bg3LjcHok942TeBF3KG6ax0x {
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(
      method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/MooshroomEntityRenderState;FF)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      MatrixStack var1, VertexConsumerProvider var2, int var3, MooshroomEntityRenderState var4, float var5, float var6, CallbackInfo var7
   ) {
      if (T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n.m$$gBZrJHVB95uSF86fYGkSXayDfoy6524TpXYJtg8PqOd8PtNe1p2LOC9DGsUio8RzZC0QLPbvE9jb0ZloygzRVH4QKihpogQHC()
         )
       {
         var7.cancel();
      }
   }
}
