package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA;
import me.mioclient.m..RniRWXtiAdcmHO4jrec9gSarj6wyTj5Bwm29YZKcItrovIEz2vuqLuswtM62XBOfGpz7J9Je6C21IoEgaK2wxnq7BDMwVLmuo;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R;
import me.mioclient.m..bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5;
import me.mioclient.m..ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5;
import me.mioclient.m..y9DltqYTcck5lHmxoXbH6bZh1JIBsV9cGoeGckOFkblOtul0srYNJ2qGI2uQmAOcF6qXajZkPWaDPr2zjA26VdpC8BB5k3mju;
import me.mioclient.m..TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = HeldItemRenderer.class, priority = 9999)
public abstract class m$$efZx5bnEk1lm3D90ko0qwxulyPjxwjQH3CZAMM8r9KHjHBpvWl8T7WUfyLVY1V6KXBAGOtflpLChA5RVPHlk9L2KxY8uZ176v {
   private static final RniRWXtiAdcmHO4jrec9gSarj6wyTj5Bwm29YZKcItrovIEz2vuqLuswtM62XBOfGpz7J9Je6C21IoEgaK2wxnq7BDMwVLmuo m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR = (RniRWXtiAdcmHO4jrec9gSarj6wyTj5Bwm29YZKcItrovIEz2vuqLuswtM62XBOfGpz7J9Je6C21IoEgaK2wxnq7BDMwVLmuo)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         RniRWXtiAdcmHO4jrec9gSarj6wyTj5Bwm29YZKcItrovIEz2vuqLuswtM62XBOfGpz7J9Je6C21IoEgaK2wxnq7BDMwVLmuo.class
      );
   private static final TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x = (TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R.class
      );
   private static final y9DltqYTcck5lHmxoXbH6bZh1JIBsV9cGoeGckOFkblOtul0srYNJ2qGI2uQmAOcF6qXajZkPWaDPr2zjA26VdpC8BB5k3mju m$$zoIj6nB6rifoF4BDikqp3Sdg2DS01OuaeZOXtmEN3AAy4QpZI0fybejCe82bx1TKZBLdDp5DwtmDEYnkxtsLPBO8QJeOsHh5d = (y9DltqYTcck5lHmxoXbH6bZh1JIBsV9cGoeGckOFkblOtul0srYNJ2qGI2uQmAOcF6qXajZkPWaDPr2zjA26VdpC8BB5k3mju)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         y9DltqYTcck5lHmxoXbH6bZh1JIBsV9cGoeGckOFkblOtul0srYNJ2qGI2uQmAOcF6qXajZkPWaDPr2zjA26VdpC8BB5k3mju.class
      );
   @Unique
   private static final Vector3f m$$IdmPNGPYzocKrxl7NEZGAyTI52O49JPj6YU8mLBjmECVkiw8EP7PIFNrEDm8DArZyBQLZgQFtBqoJ4W25T2LTvQLb4y9a4WXX = new Vector3f(
      120.0F, 15.0F, 100.0F
   );
   @Unique
   private static final Vector3f m$$leYwXIljOaLYaNeEGyA54E2YEMbFTbYDpJLSNylC7dynMleyeFitraQh1ogQ5WIgT8UaHXyAkpoLwQqE94LFXVpPxr9Gz1aA7 = new Vector3f(
      0.15F, 0.05F, 0.0F
   );
   @Shadow
   private ItemStack field_4047;
   @Shadow
   private float field_4043;
   @Shadow
   @Final
   private MinecraftClient field_4050;
   @Shadow
   private ItemStack field_4048;
   @Shadow
   private float field_4052;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Shadow
   protected abstract void method_3228(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10
   );

   @Inject(
      method = "renderFirstPersonItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
      )
   )
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10,
      CallbackInfo var11
   ) {
      boolean var12 = false;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      Vector3f var16 = new Vector3f(0.0F, 0.0F, 0.0F);
      if (m$$zoIj6nB6rifoF4BDikqp3Sdg2DS01OuaeZOXtmEN3AAy4QpZI0fybejCe82bx1TKZBLdDp5DwtmDEYnkxtsLPBO8QJeOsHh5d.isToggled()
         && m$$zoIj6nB6rifoF4BDikqp3Sdg2DS01OuaeZOXtmEN3AAy4QpZI0fybejCe82bx1TKZBLdDp5DwtmDEYnkxtsLPBO8QJeOsHh5d.m$$YsXNhQ7xCZVKwqTEQDjU3IULYhwMUtShwWKmtnE03pp8J2HmsN6t6yvCXj8TY2M4sTpzceyZAZEmcxBpeGeZlPP5vz4VJnzfl(
            (
                  1085324698
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 65535
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >> 16
                     & 65535
               )
         )
         && (
            !RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                  .field_1724
                  .method_6115()
               || RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                  .field_1724
                  .method_6079()
                  .method_7909() instanceof ShieldItem
         )
         && MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA.m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(
            RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6047(),
            (
                  (
                              (-826984395 >>> 5 | -826984395 << 27)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 7
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        >>> 11
                     | (
                              (-826984395 >>> 5 | -826984395 << 27)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 7
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        << 21
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> 16
         )) {
         if (RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6068()
            == Arm.field_6182) {
            var16 = this.m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
               m$$IdmPNGPYzocKrxl7NEZGAyTI52O49JPj6YU8mLBjmECVkiw8EP7PIFNrEDm8DArZyBQLZgQFtBqoJ4W25T2LTvQLb4y9a4WXX
            );
            var13 += m$$leYwXIljOaLYaNeEGyA54E2YEMbFTbYDpJLSNylC7dynMleyeFitraQh1ogQ5WIgT8UaHXyAkpoLwQqE94LFXVpPxr9Gz1aA7.x;
         } else {
            var16 = m$$IdmPNGPYzocKrxl7NEZGAyTI52O49JPj6YU8mLBjmECVkiw8EP7PIFNrEDm8DArZyBQLZgQFtBqoJ4W25T2LTvQLb4y9a4WXX;
            var13 -= m$$leYwXIljOaLYaNeEGyA54E2YEMbFTbYDpJLSNylC7dynMleyeFitraQh1ogQ5WIgT8UaHXyAkpoLwQqE94LFXVpPxr9Gz1aA7.x;
         }

         var14 += m$$leYwXIljOaLYaNeEGyA54E2YEMbFTbYDpJLSNylC7dynMleyeFitraQh1ogQ5WIgT8UaHXyAkpoLwQqE94LFXVpPxr9Gz1aA7.y;
         var12 = true;
      }

      if (m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()) {
         boolean var17 = var6.method_57826(DataComponentTypes.field_50075) || var6.method_7909() instanceof PotionItem;
         boolean var18 = RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6030()
               .method_7909()
            == var6.method_7909();
         if (var17
            && var18
            && RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6115()
            && !(Boolean)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$NfV0gwXRHBy73NvYl3L9eWY4NynqD76rwEyUrHmLa19x5hAjmzuH0GP8gQ8UmlCcMptDVcLNNk7i9lVRYhufNnikHA5me9Em8
               .getValue()) {
            return;
         }

         if (var4 == Hand.field_5808) {
            var13 += var17 && var18
               ? 0.0F
               : -m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$mNHwjdLflNvFXAGoMl84LAt8orbBHj9u4rzx4HyuDVNTmrNELlBfcHeWZrdxGHpAmZ5GmTEXyFST9KgjgLa9VFPkL4NaYcOqd
                  .getValue();
            var14 += m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$5rYhEntpqLVkJuW52dFXGayWP8VzXUhXXsqvHCGzEHBT658wtN9xBB8ohLLCKzXRhgHxXeKTvFoGYWXrwoUvgem6zochhUZ47
               .getValue();
            var15 = var17 && var18
               ? 0.0F
               : (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$DTL5CubOrmiiU2ZDxXaecwRQfHHrYea0L7C5iJzte7E2Y8y20HDJH6S4OSlJCCJ67n7VJfLn2rQCmW94BbSInLIPDbhs7hX0X
                  .getValue();
            if (!var12) {
               var16 = new Vector3f(
                  (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$88Tz8ktBHHy9RFZdibdA5Bko2UenxKrrtq5ReeoM38TUktIcrGY2WrghzmJFS2gtPM9l4p3OsK9uFhdI00V3T9rUCkQatjNL9
                     .getValue(),
                  (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$ZkKhgZjbadeAp0DFZ7UINxxY718OFGkek9v4HJjgSh3ELMCfmdUqSR6cahqA7PDMFj4ZKey6m8kMJToiQdIj8AsENyLlt21oZ
                     .getValue(),
                  (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$CCWTIqGf8ERCP5Fqd3rfKV17yGIbErizuQOkgKSCupdkHwPgMSznNNQyprLTtAAV9iGlnSkCRnubpY36waouPOXsZ4SosjqTS
                     .getValue()
               );
            }

            var8.method_22905(
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$TfOIHD9gPv1zDdk4gCNj7N8JTGJNPd0f6jaAeqkRDWffgaiLN0vV47ZOEbTUKlDU8DINYOjnAVn3M9SrElqE8BL7H8r8DRuNs
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$Fg3OyIjILPDfYNaTXBTtTC6cOWXyMjZAtARjhFIJ24NpRdrSNTonBJ1a3qcNwB9FhA3Y06dpa0mm51g7k6UckyTLdbmzdXde4
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$a3nmk0vrertVRXxTetiYl5Ewb8xWbux0qXNzKGwbl4aSgmOwEUR85pE8apkZMfUx6zthu6Cpi0qvyoHu7WR3Bav3ZfeHHnTxc
                  .getValue()
            );
         } else {
            var13 += var17 && var18
               ? 0.0F
               : m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$2Lp5TBfgGPjJnnx8QZx05kplgIEvfLk6ZARHRQJ86RoRL7jkLA7CoLXi5QJuNmaBWZKgMVdOLktPzG5eum3uCo5mXED59pYob
                  .getValue();
            var14 = (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$PB7bmToWj9e1OPnR5lmRNa6OIg6ehPeJnRmIprSss1XM8EuGpdE028bAiDVzw2NLss9heUD2cuEWwC3HzZsdmIboaLXejBzJ9
               .getValue();
            var15 = var17 && var18
               ? 0.0F
               : (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$diJkxbxjt4xXnk9zMLZSrpJOX6DcE13MfXi9GoXMQ42piDDCT95cUyDnH49jegxqxMt2KXhd0l8jmXoSVe3DeGP8LE24EgfX6
                  .getValue();
            var16 = new Vector3f(
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$eL0DNsuy5eoykvLJClbaxz2iClAugFewxcX7OwvAp75ihK06IavtioJbxoY8ulzLIUt5tGSZKmMIRd1lqWSsJleeryDEQVrA4
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$vTxvvcPfxI7IMF0cA7aOxzfVJs18kARjpt2kARUjFZlhp3kKxg6L7bPowbIfoVtCm52xP3aOzBZXeyvj6jGsFi6yr0av7606H
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$JElFngglx3P3AI5RBPEoyD8YhGNHNCsbaQWU7GTHoirr2wtwHgeGf2O3MprajYtTUeWTImDMLY6e1xjf4RDUMmObQuRRKuLSs
                  .getValue()
            );
            var8.method_22905(
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$1BeNXj4lIbI4DlomDTS4hkOtJlJm5XejcwhdmSrO75uHhr5bySLNC1lL4hRC6v2IxjtA6ZcYcya0vLeIogYfU3XnBLFOZLlnA
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$dK6lvP6Ll2wMJaplYusogtQ8k2OPnRzkcL0pf5c4rxpJRADcs1rls7ziBgR571RMkLyz8pLHgXmjRQYt7DAXsudRi5sCv246a
                  .getValue(),
               (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$X1MOyWPGPvVdS971QTn6gTxEvAqTo5SXhXHLeT62uT5e0R3bPiydLXawm384WTgPM5MnvsC1xC4nNnvk31RYukQOTLHwtQh2z
                  .getValue()
            );
         }
      }

      if (RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
            .field_1724
            .method_6068()
         == Arm.field_6182) {
         var13 = -var13;
      }

      var8.method_46416(var13, var14, var15);
      var8.method_22907(RotationAxis.field_40713.rotationDegrees(var16.x));
      var8.method_22907(RotationAxis.field_40716.rotationDegrees(var16.y));
      var8.method_22907(RotationAxis.field_40718.rotationDegrees(var16.z));
   }

   @Inject(method = "renderArmHoldingItem", at = @At("HEAD"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, Arm var6, CallbackInfo var7
   ) {
      if (m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()
         && (Boolean)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$pDp8pYK1VeisQ3pcTsJLPWJLbkP6gVNZG7CBUKltGtZwNk7A6WclipbDD8AyHiKuEkSH5U7saA9DgZ85hhvedaeS5Zp5ihCuy
            .getValue()) {
         float var8 = -(Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$mNHwjdLflNvFXAGoMl84LAt8orbBHj9u4rzx4HyuDVNTmrNELlBfcHeWZrdxGHpAmZ5GmTEXyFST9KgjgLa9VFPkL4NaYcOqd
            .getValue();
         if (RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6068()
            == Arm.field_6182) {
            var8 = -var8;
         }

         var1.method_46416(
            var8,
            (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$5rYhEntpqLVkJuW52dFXGayWP8VzXUhXXsqvHCGzEHBT658wtN9xBB8ohLLCKzXRhgHxXeKTvFoGYWXrwoUvgem6zochhUZ47
               .getValue(),
            (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$DTL5CubOrmiiU2ZDxXaecwRQfHHrYea0L7C5iJzte7E2Y8y20HDJH6S4OSlJCCJ67n7VJfLn2rQCmW94BbSInLIPDbhs7hX0X
               .getValue()
         );
         var1.method_22905(
            (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$TfOIHD9gPv1zDdk4gCNj7N8JTGJNPd0f6jaAeqkRDWffgaiLN0vV47ZOEbTUKlDU8DINYOjnAVn3M9SrElqE8BL7H8r8DRuNs
               .getValue(),
            (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$Fg3OyIjILPDfYNaTXBTtTC6cOWXyMjZAtARjhFIJ24NpRdrSNTonBJ1a3qcNwB9FhA3Y06dpa0mm51g7k6UckyTLdbmzdXde4
               .getValue(),
            (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$a3nmk0vrertVRXxTetiYl5Ewb8xWbux0qXNzKGwbl4aSgmOwEUR85pE8apkZMfUx6zthu6Cpi0qvyoHu7WR3Bav3ZfeHHnTxc
               .getValue()
         );
      }
   }

   @ModifyArgs(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
      ),
      require = 0
   )
   private void m$$h6YK9QjDoMTr6MXOhtlGTjBp7y0YtqKAgZLe07Ls67QzPUmzRr17jYrMRTv0uHNS5s8YWDE9aAK2nmZbLbd8ZKM3Ox497EJfz(Args var1) {
      Hand var2 = (Hand)var1.get(
         (
                  -1052642248 >>> 24 & 0xFF
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 0xFF
               )
               << 24
            | (
                  -1052642248 >>> 16 & 0xFF
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 8
                        & 0xFF
               )
               << 16
            | (
                  -1052642248 >>> 8 & 0xFF
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 0xFF
               )
               << 8
            | -1052642248 & 0xFF
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 24
                  & 0xFF
      );
      float var3 = (Float)var1.get(
         (
                  1005863365 >>> 16 & 65535
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 65535
               )
               << 16
            | (1005863365 & 65535)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 65535
                  )
               & 65535
      );
      var1.set(
         (2122856615 >>> (5 & 7) | 2122856615 << 32 - (5 & 7))
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
            var2, var3
         )
      );
   }

   @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
   private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10,
      CallbackInfo var11
   ) {
      if (m$$zoIj6nB6rifoF4BDikqp3Sdg2DS01OuaeZOXtmEN3AAy4QpZI0fybejCe82bx1TKZBLdDp5DwtmDEYnkxtsLPBO8QJeOsHh5d.isToggled()
         && var4 == Hand.field_5810
         && var6.method_31574(Items.field_8255)) {
         var11.cancel();
      }
   }

   @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), argsOnly = true)
   private VertexConsumerProvider m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      VertexConsumerProvider var1
   ) {
      if (92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C
         .m$$a3qcWmacuu2a0vwsi4RmEzyQiHzp11joDO1Au10HYlzWmTi190jlMmGksXtwEoS0Xwa30eShEpoVX5zKeDnZ5HRhYLkYky0Pt) {
         ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5 var2 = bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5.m$$xQhInQr7unM5DvCMmuPmDYlV59KeN2i3zI6UTwEHrPvguP2HNlDUFl5Z0EHp9hYBinKhWhMcthEgNawUMhguoryJDSiEvZUWf(
            (
                     -154106872 >>> 16 & 65535
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 65535
                  )
                  << 16
               | (-154106872 & 65535)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 65535
                     )
                  & 65535
         );
         var2.method_23286(
            (
                     1005862975
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  >>> (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 31
                  )
               | (
                     1005862975
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  << 32
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 31
                     ),
            (
                  (
                              (151750713 >>> 17 | 151750713 << 15)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        << 7
                     | (
                              (151750713 >>> 17 | 151750713 << 15)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        >>> 25
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  << 8,
            (
                  (
                              (-1660428208 >>> 7 | -1660428208 << 25)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 3
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        >>> 13
                     | (
                              (-1660428208 >>> 7 | -1660428208 << 25)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 3
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        << 19
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> 8,
            1005864715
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
         return var2;
      } else {
         return var1;
      }
   }

   @WrapWithCondition(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V")
   )
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(MatrixStack var1, Quaternionfc var2) {
      return !m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()
         || !(Boolean)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$ZMtbbuutPn9wUA4wn2pMIrd81unmz2GbgbY3bWg1kDUewJT0ms0reg2RsWDns2g8mMiAKNBoXr84qGh4am8xbIsBFsJ3LgnnJ
            .getValue();
   }

   @ModifyExpressionValue(method = "updateHeldItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 2))
   private float m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(float var1) {
      if (m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x.isToggled()
         && m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x.m$$ICSUSNU7yfYAFc3rsIw1MfKwYPIPexA2rCKGrOSw6BOn9MgtsXaAENvnWB6PdxpeeT992VpSImOin8solyr34rha8z7MvbMCc
               .getValue()
            != U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$UqkaSNtCEOoy36V1AwGxoVUTRkK9UKMHeP5CMs3mfSCr9r5C3cTWKqdwe5NeHodr3cJgRUIrdrtH4FBgiKR6qyhfCGxKNys8y
         )
       {
         boolean var2 = m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x.m$$ICSUSNU7yfYAFc3rsIw1MfKwYPIPexA2rCKGrOSw6BOn9MgtsXaAENvnWB6PdxpeeT992VpSImOin8solyr34rha8z7MvbMCc
               .getValue()
            == U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$NAPnM2mi90GWWen2OZQmwPpjkdPJAYM5Ed6obgnxWSVCbUTiLEyd66UJkhVuGH97GnZ2VJ1ciSQDYfKrlfmljrxHWvKjvpqrG;
         float var3 = this.field_4050.field_1724.method_7261(1.0F);
         if (var2) {
            var3 = 1.0F;
         }

         boolean var4 = !ItemStack.method_31577(
            this.field_4047,
            RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6047()
         );
         float var5 = var2 ? -0.6F : -0.4F;
         return MathHelper.method_15363((var4 ? 0.0F : var3 * var3 * var3) - this.field_4043, var5, 0.4F);
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(method = "updateHeldItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 3))
   private float m$$a8nwcIEz33qkF56tQDYbl9rprqGd3Tsn4GoVo2pwzYrCRocxTQNsPP2ZDLImj5yUznS6ZqjdgoLbaTpHDaufClBvXzXoNsQlo(float var1) {
      if (m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x.isToggled()
         && m$$bSHfTqaRAlkoBdiDlsWt9yCTLLEKW9392P9ZC6gfotNQyadQWoNUEYGJYXxIoW960z3Fq0BTLz2x9UYAjxluAyUh16krrQ07x.m$$ICSUSNU7yfYAFc3rsIw1MfKwYPIPexA2rCKGrOSw6BOn9MgtsXaAENvnWB6PdxpeeT992VpSImOin8solyr34rha8z7MvbMCc
               .getValue()
            != U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$UqkaSNtCEOoy36V1AwGxoVUTRkK9UKMHeP5CMs3mfSCr9r5C3cTWKqdwe5NeHodr3cJgRUIrdrtH4FBgiKR6qyhfCGxKNys8y
         )
       {
         boolean var2 = !ItemStack.method_31577(
            this.field_4048,
            RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724
               .method_6079()
         );
         return MathHelper.method_15363((var2 ? 0 : 1) - this.field_4052, -0.4F, 0.4F);
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(
      method = "renderFirstPersonItem",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;isUsingRiptide()Z")
   )
   private boolean m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(boolean var1) {
      return m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()
            && m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$YzNijrvLyYXCaSCVYAndNJgklD6quuhzstymJfj55PVu5jf86hlXCtYxA94FzvxAgL6JL4VMNL4g3CvZ06ytJ1tKtrnGciyke
               .getValue()
         ? false
         : var1;
   }

   @ModifyArgs(method = "applyEquipOffset", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"))
   private void m$$fR6eEarIPxvybR1zV4KkcbhQRgMmTBM3M3Em5rMRZPJBe6vWUTmeR70l4mHSeN304bm1lz8s4uMydpwWnakD21Fe6wibSyEN1(Args var1) {
      if (m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()
         && (Boolean)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$JM7cMRwSCL8HlOZt9pBGfMjOhH5SkS52sHB3tlFEhUFe26mVtd2TXO14uXvkKCK6PtBHk3RJPxKoA412PxIKlluKsrerz3eAd
            .getValue()) {
         var1.set(1, -0.52F);
      }
   }

   @ModifyArgs(
      method = "applyEatOrDrinkTransformation",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", ordinal = 0)
   )
   private void m$$KgsA96MC4T4eH6W0XsD6gEUJxCz5GU4uazh6mqzZZEg5IcvKpdzsTNWdlxDRqzB2X3Og2j3TkDMOzEdzjRLwJz0tDZCIQJ5av(Args var1) {
      if (m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.isToggled()) {
         var1.set(
            1,
            (Float)var1.get(1)
               * (Float)m$$Q8TciJAqOtxGwL3cDs0NibvdTHPoJzdaUbQQy292sU10r0RpZgX3aCq06ow81DaijKvS2f2qpbjEuDLggQrsUAjqM4W7WbdnR.m$$wOQxdtmJ6qfFmx7uQK3y3DpRBFJS1d4On6U8fgWrykbcEv8VPfoPPm7e6nLdr7BNWqZ75kjbTlAHy1Bssi1eKEmykBu3zFFIz
                  .getValue()
         );
      }
   }

   @Unique
   private Vector3f m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(Vector3f var1) {
      return new Vector3f(var1.x, -var1.y, -var1.z);
   }
}
