package me.mioclient.mixin;

import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..J9D4TqnFiml8HyBRc6s3OsS2VRbx3r9TVIkHLvy6c7cXdv1Qhdcpl43sfEvKwYdXD0JV6ekWAF0Tl50fpknbiOqPNP9Ddp9gj;
import me.mioclient.m..Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidBlock.class)
public class m$$0FAdap2jg7q2ZeRaQ2iT9bKmaD3ATKYQGn7Kflp7sD2N9h97eQkLTPlRoCFVfOeBYuL1ry6YOr7ZJfyCN1e2WnSeStGHoIFYy {
   private static Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg reach = (Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg.class
      );
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "getOutlineShape", at = @At("HEAD"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      BlockState var1, BlockView var2, BlockPos var3, ShapeContext var4, CallbackInfoReturnable var5
   ) {
      MinecraftClient var6 = MinecraftClient.method_1551();
      if (reach.isToggled()
         && (Boolean)reach.m$$7nd7AUkh0bCo79PfWSs68OOMNSsMIBvWML7ZrCZqXOPEgFi6GpshFZQtspcZZEF3gG1JOIJlweQP3nYpip3BdtLC1HHZ2aqqk.getValue()
         && (var6.field_1724.method_6047().method_7909() instanceof BlockItem || var6.field_1724.method_6079().method_7909() instanceof BlockItem)) {
         boolean var7 = false;

         for (Direction var11 : Direction.values()) {
            if (var2.method_8320(var3.method_10093(var11)).method_26215()) {
               var7 = true;
               break;
            }
         }

         Box var13 = new Box(var3);
         Vec3d var14 = MinecraftClient.method_1551().field_1773.method_19418().method_19326();
         Vec3d var15 = J9D4TqnFiml8HyBRc6s3OsS2VRbx3r9TVIkHLvy6c7cXdv1Qhdcpl43sfEvKwYdXD0JV6ekWAF0Tl50fpknbiOqPNP9Ddp9gj.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
            var14.method_1021(-1.0),
            var13,
            -245918961
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 65535
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 65535
                  )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
         );
         double var16 = var15.method_1025(var14);
         if (var13.method_1006(var14)) {
            return;
         }

         if (var16
               < (Float)reach.m$$AWSXdzEcwmycYJOgN1dcDFhFCu9RVljNZAdPI8FFn2m4VSZedtxzuxtRHeeLV8NgQ2LBNdJg9GXa9N2Ucixg2ZFeeGqd1sF5m.getValue()
                  * (Float)reach.m$$AWSXdzEcwmycYJOgN1dcDFhFCu9RVljNZAdPI8FFn2m4VSZedtxzuxtRHeeLV8NgQ2LBNdJg9GXa9N2Ucixg2ZFeeGqd1sF5m.getValue()
            && !var7) {
            return;
         }

         var5.setReturnValue(VoxelShapes.method_1077());
         var5.cancel();
      }
   }
}
