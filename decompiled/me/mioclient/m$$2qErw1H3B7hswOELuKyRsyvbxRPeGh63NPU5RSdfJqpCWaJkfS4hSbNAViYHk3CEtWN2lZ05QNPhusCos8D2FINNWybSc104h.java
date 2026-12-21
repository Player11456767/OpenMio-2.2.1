package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.mixin.m..hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$2qErw1H3B7hswOELuKyRsyvbxRPeGh63NPU5RSdfJqpCWaJkfS4hSbNAViYHk3CEtWN2lZ05QNPhusCos8D2FINNWybSc104h extends OtherClientPlayerEntity {
   public static final String m$$z6WNKiqxCmfvQlSBwQ94wRXnezeYhFiFz9wKlIkq3A7lGMOR1i9yYLbNLmzvnGmNAvRfsNxev6Ny34LEgLkCAdebh1MkTvHdX;
   public final Set m$$sHMiMTXxkatGLjJiJAKKF6GnEhX1J5guShPaCxxXOFTeFS32MDDccX9TEiJDMUaoJhXH5CSv07sj8eNcXiffjJAtiFQD5EVfZ = new HashSet();
   public SkinTextures m$$y89L3rvdo90m8UUMsS3eUm0tyT7I9p9btYYI8J4DPeTo70pkJvrG2jHzgLWuJjT1IIAZsBmrm19HkDuAOTjRFXLr27oymKRZH;
   public boolean m$$tagGTbwnVnJucjP1BAgDzU71QVWpez04ay3Hz9NKrklX9aIJmKBiX5j838zzQNtHXhHPJwdvwNOomsJANEp7U37jsQ2PV8NrV;
   public Vec3d m$$sXzAyHiuiBt9c04bpnJDNZM8LR6xQrH3QjC4OtacZEDFXmUA7PbsysKY0dZc81gBGJx5TJcYR52l8nOUyCsPmav0tRffXfmsE;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] e = new Object[68];
   public static final String[] f = new String[68];

   public m$$2qErw1H3B7hswOELuKyRsyvbxRPeGh63NPU5RSdfJqpCWaJkfS4hSbNAViYHk3CEtWN2lZ05QNPhusCos8D2FINNWybSc104h(ClientWorld var1) {
      super(var1, new GameProfile(UUID.randomUUID(), ""));
   }

   public m$$2qErw1H3B7hswOELuKyRsyvbxRPeGh63NPU5RSdfJqpCWaJkfS4hSbNAViYHk3CEtWN2lZ05QNPhusCos8D2FINNWybSc104h(PlayerEntity var1) {
      super(MinecraftClient.method_1551().field_1687, var1.method_7334());
      a<"ø">(
         this,
         var1,
         (
                  a(27883, 632948910946161590L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(16079, 90628287848268176L)
               )
            | (
                  a(22018, 4897356158048282974L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << a(709, 7456302397574413727L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(10263, 5117284456078071630L)
                  ),
         4115786433127271L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var17 = new String[3];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B<"wM6FsevW7wa2NDNaUTnc",1495143360>())
         .length();
      char var13 = 15;
      int var12 = -1;

      while (true) {
         char[] var10002;
         label56: {
            char[] var10003 = var14.substring(++var12, var12 + var13).toCharArray();
            int var10004 = var10003.length;
            int var18 = 0;
            byte var33 = 39;
            var10002 = var10003;
            int var21 = var10004;
            byte var38;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var38 = 39;
               var10006 = var18;
            } else {
               var33 = 39;
               var21 = var10004;
               if (var10004 <= var18) {
                  break label56;
               }

               var10005 = var10003;
               var38 = 39;
               var10006 = var18;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var38 ^ switch (var18 % 7) {
                  case 0 -> 42;
                  case 1 -> 27;
                  case 2 -> 25;
                  case 3 -> 63;
                  case 4 -> 24;
                  case 5 -> 99;
                  default -> 124;
               });
               var18++;
               if (var33 == 0) {
                  var10006 = var33;
                  var10005 = var10002;
                  var38 = var33;
               } else {
                  if (var21 <= var18) {
                     break;
                  }

                  var10005 = var10002;
                  var38 = var33;
                  var10006 = var18;
               }
            }
         }

         String var35 = new String(var10002).intern();
         int var23 = -1;
         var17[var15++] = var35;
         if ((var12 += var13) >= var16) {
            a = var17;
            b = new String[3];
            long var4 = 6528589183353027500L;
            long[] var10 = new long[7];
            int var7 = 0;
            String var8;
            int var9 = (var8 = (String).m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B<"F55TeRZp44glI3sKJ3TH",1063304174>())
               .length();
            byte var6 = 0;

            label40:
            while (true) {
               var23 = var6;
               var6 += 8;
               byte[] var11 = var8.substring(var23, var6)
                  .getBytes(
                     (String).m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B<"fZVri6ckeJX49KXEJqWL",42929239>()
                  );
               long[] var10000 = var10;
               var23 = var7++;
               long var30 = (var11[0] & 255L) << 56
                  | (var11[1] & 255L) << 48
                  | (var11[2] & 255L) << 40
                  | (var11[3] & 255L) << 32
                  | (var11[4] & 255L) << 24
                  | (var11[5] & 255L) << 16
                  | (var11[6] & 255L) << 8
                  | var11[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var43 = var30 ^ var4;
                  switch (var36) {
                     case 0:
                        var10000[var23] = var43;
                        if (var6 >= var9) {
                           c = var10;
                           d = new Integer[7];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              411, 6659047413186264773L
                           );
                           long var2 = 6418527045072541719L;
                           long var32 = 5661863489662880021L ^ var2;
                           byte var27 = -1;
                           long var0 = var32;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ã">(
                              var0, 4051149922727758L
                           );
                           m$$z6WNKiqxCmfvQlSBwQ94wRXnezeYhFiFz9wKlIkq3A7lGMOR1i9yYLbNLmzvnGmNAvRfsNxev6Ny34LEgLkCAdebh1MkTvHdX = a(-3701, 32618);
                           return;
                        }
                        break;
                     default:
                        var10000[var23] = var43;
                        if (var6 < var9) {
                           continue label40;
                        }

                        var9 = (var8 = (String).m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B<"vneb8IxNVV0yiAWYgAjx",1575592022>())
                           .length();
                        var6 = 0;
                  }

                  byte var26 = var6;
                  var6 += 8;
                  var11 = var8.substring(var26, var6)
                     .getBytes(
                        (String).m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B<"Gffxzb7Mtr4jbJLNYAqD",246432034>()
                     );
                  var10000 = var10;
                  var23 = var7++;
                  var30 = (var11[0] & 255L) << 56
                     | (var11[1] & 255L) << 48
                     | (var11[2] & 255L) << 40
                     | (var11[3] & 255L) << 32
                     | (var11[4] & 255L) << 24
                     | (var11[5] & 255L) << 16
                     | (var11[6] & 255L) << 8
                     | var11[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var13 = var14.charAt(var12);
      }
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
                     return var11;
                  }
               }
            }

            if (var10.getName().equals("java.lang.Object")) {
               StringBuffer var17 = new StringBuffer();
               var17.append("NoSuchFieldException in ").append(var6.getName()).append(' ').append(var9.getName()).append(' ').append(var8);
               throw new RuntimeException(var17.toString());
            }

            var10 = var10.getSuperclass();
            if (var10 == null) {
               var10 = b(74882449660739L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         int var9 = -1;
         int var10 = var7;

         do {
            var9++;
            var10++;
         } while ((var10 = var4.indexOf(8, var10)) > -1);

         int var11;
         Class[] var12 = new Class[var11 = var9 - 1];
         Class var13 = null;
         var10 = var7 + 1;

         for (int var14 = 0; var14 < var9; var14++) {
            int var15 = var4.indexOf(8, var10);
            var13 = b(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = a(var21, var8, var13, var11, var12);
            if (var24 != null) {
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(74882449660739L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = b(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     e[var2] = var17;
                     return var17;
                  }
               }
            }

            if (var21.getName().equals("java.lang.Object")) {
               StringBuffer var26 = new StringBuffer();
               var26.append("NoSuchMethodException in ").append(var6.getName()).append(' ').append(var13.getName()).append(' ').append(var8).append('(');
               int var27 = 0;

               while (var27 < var11) {
                  var26.append(var12[var27].getName());
                  if (++var27 < var11) {
                     var26.append(", ");
                  }
               }

               var26.append(')');
               throw new RuntimeException(var26.toString());
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(74882449660739L);
            }
         }
      }
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 18;
               case 2 -> 10;
               case 3 -> 6;
               case 4 -> 56;
               case 5 -> 60;
               case 6 -> 41;
               case 7 -> 1;
               case 8 -> 42;
               case 9 -> 32;
               case 10 -> 50;
               case 11 -> 12;
               case 12 -> 63;
               case 13 -> 53;
               case 14 -> 38;
               case 15 -> 31;
               case 16 -> 40;
               case 17 -> 62;
               case 18 -> 17;
               case 19 -> 2;
               case 20 -> 0;
               case 21 -> 54;
               case 22 -> 61;
               case 23 -> 25;
               case 24 -> 45;
               case 25 -> 59;
               case 26 -> 55;
               case 27 -> 22;
               case 28 -> 34;
               case 29 -> 7;
               case 30 -> 36;
               case 31 -> 23;
               case 32 -> 57;
               case 33 -> 51;
               case 34 -> 47;
               case 35 -> 30;
               case 36 -> 49;
               case 37 -> 33;
               case 38 -> 44;
               case 39 -> 13;
               case 40 -> 27;
               case 41 -> 9;
               case 42 -> 3;
               case 43 -> 5;
               case 44 -> 46;
               case 45 -> 58;
               case 46 -> 4;
               case 47 -> 35;
               case 48 -> 15;
               case 49 -> 29;
               case 50 -> 37;
               case 51 -> 19;
               case 52 -> 39;
               case 53 -> 20;
               case 54 -> 48;
               case 55 -> 24;
               case 56 -> 43;
               case 57 -> 28;
               case 58 -> 14;
               case 59 -> 11;
               case 60 -> 26;
               case 61 -> 16;
               case 62 -> 52;
               default -> 21;
            };
            int[] var5 = new int[6];

            for (int var6 = 0; var6 < 6; var6++) {
               int var7 = 7 * (5 - var6);
               int var8 = (int)(var0 >>> var7 & 127L);
               var8 -= var4;
               if (var8 < 0) {
                  var8 += 128;
               }

               var5[var6] = var8;
            }

            char[] var10 = ((String)var3).toCharArray();

            for (int var11 = 0; var11 < var10.length; var11++) {
               int var13 = var5[var11 % var5.length];
               if (var13 == 0) {
                  break;
               }

               var10[var11] = (char)(var10[var11] ^ var13);
            }

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      e[0] = "7y\u0007p=\u0016)q\u001d?@\u0006)";
      e[1] = "/\u0011F`Vi$\u001eW/7g/\u0015Su";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "x#sjPJv*4bWQ;+y#Xt@43O^t!\u0016hjlK}.\u0004`NWP4\u0018]pS]\u007f\u0019KPr%\u0014/RP\u0016c\rk}_s&\f\r5{@!\u0015m]qcz\u0011nBRi@\u000f9`xdG3-1nM|\b,tkjtt?sTqp~%v\rT}r,OT";
      e[4] = long.class;
      f[4] = "java/lang/Long";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "!|5 \u0001Y/ur(\u0006Bbt?iZG\tkl| \u0005\u000e.s>\u001fy\tUn\u0006\u0011d?`m/\u0010d\u001c|\\%^\u0005\u0002INx:e(\u007fQ<\u0018u\u001bxQ&\u000eexqH/&w\u001apB\u0005\u0003\u0005\u000f\\o\u001a&\u0004 C+x9x\u001cqn>+Y?!_\u007f.\u007f\u0002WL4\ne/(+y\u0000";
      e[7] = "-p%\u000e\u000fs-p2R\u0003|7;2L\u0003i0J`\u0016W-";
      e[8] = void.class;
      f[8] = "java/lang/Void";
      e[9] = "\u0003\u0018Iw9z\u0003\u0018^+5u\u0019S^55`\u001e\"\u000fml$";
      e[10] = "_,i]\t\nT#x\u0012t\u0012G$q[";
      e[11] = "Pql3\nxPq{o\u0006wJ:{q\u0006bMK)/^&";
      e[12] = "3::Ng>3:-\u0012k1)q-\fk$.\u0000\u007fV<f";
      e[13] = "\u0004a\u00042b:\u0004a\u0013nn5\u001e*\u0013pn \u0019[A+6j";
      e[14] = float.class;
      f[14] = "java/lang/Float";
      e[15] = "~\u001dMN]\u0001~\u001dZ\u0012Q\u000edVZ\fQ\u001bc'\bR\u0006P";
      e[16] = "\u000fnYR}o\u000fnN\u000eq`\u0015%N\u0010qu\u0012T\u001aH\"";
      e[17] = "v D}0Zv S!<UlkS?<@k\u001a\bee\u0006";
      e[18] = double.class;
      f[18] = "java/lang/Double";
      e[19] = "\u000eOX\u0001 \u0017\u000eOO],\u0018\u0014\u0004OC,\r\u0013u\u0018\u001fxN";
      e[20] = "cS^\u0005WrcSIY[}y\u0018IG[h~i\u0018\u001f\t";
      e[21] = "d^}\u001c^1d^j@R>~\u0015j^R+yd8\u0004\u0005l";
      e[22] = "I\u0000\u0016E8dI\u0000\u0001\u00194kSK\u0001\u00074~T:[Sc>";
      e[23] = "Q\u001d)=4EZ\u00128rWHO\u0014";
      e[24] = "*\u001a\"jBC\u001c?\"jU\u001f\u001008!U\u0001\u0010%?P\u0007[Gbw";
      e[25] = "{JA+\f\u0007$\u001eDt2\r&XY\"^?v\u0018\u0005z2TqCF;K\u00149\u0018\u0004E\u0003VzHS~[\ft\u00159{\u000f\fqGG$H\fs$";
      e[26] = " JSBKglGW\u0013-:q[HKA\b'\u0019\u0014\u0011\u0012_-U\u0019\u0012H0pCDI-a!C\u0012OS>fC\u0010,";
      e[27] = "\\^D-}*\u0003\nArC \u0001L\\$/\u0012Q\f\u0007sCyVWC=:9\u001e\f\u0001Cr{]\\Vx*!S\u0001<";
      e[28] = "\ta[\u0004n\u001b\u0004f\n\u0019_\u0001Y&T\u001b33\u000fc\t@od\u00044L\u0012a\u000b[`IM_";
      e[29] = "d%\r]\u00063((\t\f`n54\u0016T\f\\fqL\t`b#1OYZli6\u00113Q5i$\u001c\b\togyv\r]ob+\bR\u001ao`H";
      e[30] = "AILL*\u001cA_@N\u0013\u0002FLLI\u007f0\u0016\n\u001c\u0017/gAAOTx\u0019@I\u0013H\u0013";
      e[31] = "\t2c5\u000eDL1q%uZZ0s?\u0019h\u000et.eL?\b,\u007f`\u0012FYtpdu\u0001\n();\u000b^M(+X";
      e[32] = "w?b9QH;2fh7\u0015&.y0['vb&g7@snih\u0006\u000fq<!W\tM/hz)V\n/j\u0019";
      e[33] = "\u0012bkf\u000e\u0010\u001fe:{?\nB%dyS8\u0011`>.?U\u0017(?c\u000fQV;b\u001e";
      e[34] = "]\u000bqo'C\u0011\u0006u>A\u001e\f\u001ajf-,XV:9y{\r\\nn}\u0007\u0013X6\u007fA\u0017[\u0002e==\t_Zt\u0001-A\u0005\t6}3E]\u0018\n?|\u001f[\u0005t`;\u001fYf";
      e[35] = "e\\!>L63I>UX#82<7R.(\u000e.nWOn\n4nL\u007fjK'31";
      e[36] = "I~ynbC\u0005s}?\u0004\u001e\u0018obgh,H-?9\u0004E\u000bco{\u007f\u0000\bq\u007f\u0000:F\u0011)a~e\u0001\u0011+\u0002";
      e[37] = "3\b\"$.8>\u000fs9\u001f\"cO-;s\u00107\u0003vc!GbR/>c+vX#0\u001f";
      e[38] = "B{ sc\u001f\u001d/%,]\u0015\u001fi8z1'O)c,]LHr'c$\f\u0000)e\u001d";
      e[39] = "x^K)NkuY\u001a4\u007fq(\u0019D6\u0013C|U\u001b`O\u0014(\bE4\u001f/:\u000bH4\u007f";
      e[40] = "(\u007fWw\u0014ldrS&r1ynL~\u001e\u0003)-\u0015(rd,.\\&C+.|\u0014\u0019Lip(Og\u0013.p*,";
      e[41] = "=g*b4\bqj.3RUlv1k>g<4o4R\n9{jqb\u000exh7\fl\re02r3Je2Q";
      e[42] = "%\u0018[P2Zi\u0015_\u0001T\u0007t\t@Y85 E\u001b\u000elbu\u0014B\\(\u000ea\u001eNRT\\$\u0011\u001a]*\u0003c\u0011\u0018>";
      e[43] = "Y\u000eA7VdT\t\u0010*g~\tIN(\u000bLY\n\u0017rg!\\D\u00152W%\u001dWHO";
      e[44] = "+hh\u001f\u0018Rt<m@&Xvzp\u0016Jj%9-J\u001c='<w\u000eXDgt,L&";
      e[45] = "^Q75Dd^G;7}zYT70\u0011H\u000b\u0013kg}q\n\u00173%\u0019c[X0WG'E\u0013*gCfVNW";
      e[46] = "a=\u0002B\u0011Y-0\u0006\u0013w\u00040,\u0019K\u001b6gkG\u0012Facm\u001d\u0016\u0014\u001f<*\u001d\u0014w";
      e[47] = "3e9c\u0016H>bh~'Rc\"6|K`0fn '\u000b49)e^K|bk\u001b";
      e[48] = "n1Rz\u0001ien\u0002||om/\u000e\u007f\u0010]>jR G\n>n\n\"\u001fta)\n |";
      e[49] = "N7\u007f5d{\u0002:{d\u0002&\u001f&d<n\u0014Ic9g2CB4|5<,\u001d`yj\u0002";
      e[50] = "\u0007\\wCL\u0016B_eS7\bT^gI[:\u0000\u001a:\u0013\tm\u0006Bk\u0016P\u0014W\u001ad\u00127W\u0001S<S\u0007S@@a.\tP]\u0018dPV\u0017]\u001a\u0007";
      e[51] = "%\u0001\u0000HIyi\f\u0004\u0019/$t\u0010\u001bAC\u0016\"RG\u001b\u0011A(\u001eJ\u0018J.u\b\u0017C/\u007f$\bAEQ c\bC&";
      e[52] = "\u0013r\u0014f\u001c\u0016\u001euE{-\fC5\u001byA>\u0015wG#\u0010i\u001f;J H\u0006B-\u0017{-";
      e[53] = "\nqK<VH\u0007v\u001a!gRZ6D#\u000b`\tr\u0018{g\u0006\t{H.\\^Su\u0015D";
      e[54] = ">\u007fs>DThjlURJim~4_V\u000fhu6XQ3z,39\u00177`,(\t\u0013vsqU";
      e[55] = "E'7c!0H f~\u0010*\u0015`8||\u0018B'c\"/O\u0014&<t,3\n\"de\u0010";
      e[56] = "\r}\u0003:!4\u001aoU8H>\u0003qm8r<\u001di\u0014x:g_\u0017Q>/$\u001cn\u0011vtfb+Wc7%\u001bk\u001f8u[";
      e[57] = "f'dfK&8+<b;Em;=k\u0003i\u001e+L'q*\u001b-\u007ff]&?!GT}r&\u0004M A\\%6h^\\E\u001crh#X$6\u00176 \u0006_'%qZ\u007fwc!`xbI<*RX\n|\u001d!J&Ibl!FaiX\u001a&GyjP\u0000\u00184}_\\\u000e7AhA#>q_\u001a\u0000!\"0r*\\}>;\r&\u0001|#4tfI'aJ";
      e[58] = "hcf^Wj$nb\u000f17x\"%Y\u000f)=rG[o7:oOOX406G_C9\u0011Ew\b\\(4\\G}ai(MfW[l\u0004C$|\r\u000b\u0017Kv\u000e\u0001\u0016)Vd@i>4eci@7\u00122&\u0001P84@BM}1\u001fM!]C<,Lgnp1\u001bJt\u007fn/3Rd0\fi;v,O\u0001njk\u001d\f\u000b5+pdLCni\u000e#\rUh7p|JUjT";
      e[59] = "\u00118\u0007\u0003e\u001a\u001c?V\u001eT\u0000A\u007f\b\u001c82\u00168SBde@9\f\u0014h\u0019^=T\u0005T";
      e[60] = "\u0017\u000fU5\u000f{X\r\u0007}0/JK\t\"\\\u001d\u001a\tUz0tYG\u0004>K1ZU\u0014E\u000e4WZ\u0012>K7EJi";
      e[61] = "Xd\\%n&J5\u0013&\u001c<_>\u001e,gBVg\t:myJa\u000e!\u001c";
      e[62] = "\u007fuM0n\b !HoP\u0002\"gU9<0q\"\tongs!R!.\u001e3i\tcPYr\u007f\u000f=.\u00065\u007f\r^";
      e[63] = "\u001c \\PK\u0018\u0011'\rMz\u0002LgSO\u00160\u001f#\f\u0019zV\u001f*_BA\u000eE$\u0002(";
      e[64] = "p=8O#x<0<\u001eE%!,#F)\u0017u`|\u0010t@!=\"D%{3>/DE~q4yB;!64{!";
      e[65] = "Lw\u001a\u000e'&\u0014-\u0014SMx\u00105K\u0005!JBx\u0014XM,CxG\bvt\u0019v\u001ab";
      e[66] = "\u0019W\u0005\u0015\u0017G\u0014PT\b&]I\u0010\n\nJo\u001eWQW\u001f8HV\u000e\u0002\u001aDVRV\u0013&";
      e[67] = "cX{k`\u0002n_*vQ\u00183\u001ftt=*e](.m}o\u0011%-4\u00122\u0007xvQ";
   }

   public static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$2qErw1H3B7hswOELuKyRsyvbxRPeGh63NPU5RSdfJqpCWaJkfS4hSbNAViYHk3CEtWN2lZ05QNPhusCos8D2FINNWybSc104h"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 208 && var6 != 201 && var6 != 203 && var6 != 225) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 248) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 195) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 208) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 201) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 203) {
               var7 = var0.findStaticGetter(var10, var16, var12);
            } else {
               var7 = var0.findStaticSetter(var10, var16, var12);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var7, var3.parameterCount() - 1, long.class);
      } catch (Exception var13) {
         StringBuilder var11 = new StringBuilder();
         var11.append(var13.getClass().getName())
            .append(" : ")
            .append(var8 != null ? var8.toString() : (var9 != null ? var9.toString() : " null "))
            .append(" : ")
            .append(var13.toString());
         throw new RuntimeException(var11.toString());
      }
   }

   public static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -3701) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 107;
            case 1 -> 52;
            case 2 -> 114;
            case 3 -> 96;
            case 4 -> 226;
            case 5 -> 120;
            case 6 -> 166;
            case 7 -> 150;
            case 8 -> 170;
            case 9 -> 191;
            case 10 -> 95;
            case 11 -> 213;
            case 12 -> 125;
            case 13 -> 102;
            case 14 -> 194;
            case 15 -> 228;
            case 16 -> 85;
            case 17 -> 199;
            case 18 -> 136;
            case 19 -> 187;
            case 20 -> 44;
            case 21 -> 139;
            case 22 -> 184;
            case 23 -> 141;
            case 24 -> 93;
            case 25 -> 14;
            case 26 -> 200;
            case 27 -> 7;
            case 28 -> 58;
            case 29 -> 138;
            case 30 -> 243;
            case 31 -> 252;
            case 32 -> 134;
            case 33 -> 178;
            case 34 -> 4;
            case 35 -> 153;
            case 36 -> 81;
            case 37 -> 12;
            case 38 -> 6;
            case 39 -> 116;
            case 40 -> 97;
            case 41 -> 210;
            case 42 -> 234;
            case 43 -> 41;
            case 44 -> 121;
            case 45 -> 65;
            case 46 -> 151;
            case 47 -> 214;
            case 48 -> 76;
            case 49 -> 182;
            case 50 -> 163;
            case 51 -> 255;
            case 52 -> 174;
            case 53 -> 129;
            case 54 -> 84;
            case 55 -> 232;
            case 56 -> 82;
            case 57 -> 126;
            case 58 -> 236;
            case 59 -> 251;
            case 60 -> 91;
            case 61 -> 181;
            case 62 -> 68;
            case 63 -> 180;
            case 64 -> 196;
            case 65 -> 1;
            case 66 -> 230;
            case 67 -> 89;
            case 68 -> 26;
            case 69 -> 219;
            case 70 -> 239;
            case 71 -> 99;
            case 72 -> 5;
            case 73 -> 50;
            case 74 -> 241;
            case 75 -> 30;
            case 76 -> 231;
            case 77 -> 167;
            case 78 -> 172;
            case 79 -> 131;
            case 80 -> 137;
            case 81 -> 37;
            case 82 -> 2;
            case 83 -> 195;
            case 84 -> 59;
            case 85 -> 146;
            case 86 -> 86;
            case 87 -> 77;
            case 88 -> 124;
            case 89 -> 104;
            case 90 -> 51;
            case 91 -> 25;
            case 92 -> 203;
            case 93 -> 70;
            case 94 -> 209;
            case 95 -> 144;
            case 96 -> 18;
            case 97 -> 190;
            case 98 -> 237;
            case 99 -> 254;
            case 100 -> 133;
            case 101 -> 161;
            case 102 -> 61;
            case 103 -> 157;
            case 104 -> 57;
            case 105 -> 71;
            case 106 -> 40;
            case 107 -> 176;
            case 108 -> 73;
            case 109 -> 246;
            case 110 -> 74;
            case 111 -> 212;
            case 112 -> 67;
            case 113 -> 98;
            case 114 -> 193;
            case 115 -> 130;
            case 116 -> 198;
            case 117 -> 100;
            case 118 -> 224;
            case 119 -> 197;
            case 120 -> 175;
            case 121 -> 155;
            case 122 -> 242;
            case 123 -> 45;
            case 124 -> 206;
            case 125 -> 63;
            case 126 -> 29;
            case 127 -> 140;
            case 128 -> 115;
            case 129 -> 229;
            case 130 -> 27;
            case 131 -> 106;
            case 132 -> 39;
            case 133 -> 171;
            case 134 -> 225;
            case 135 -> 23;
            case 136 -> 122;
            case 137 -> 211;
            case 138 -> 66;
            case 139 -> 132;
            case 140 -> 250;
            case 141 -> 220;
            case 142 -> 22;
            case 143 -> 72;
            case 144 -> 105;
            case 145 -> 201;
            case 146 -> 88;
            case 147 -> 164;
            case 148 -> 34;
            case 149 -> 165;
            case 150 -> 227;
            case 151 -> 205;
            case 152 -> 111;
            case 153 -> 15;
            case 154 -> 245;
            case 155 -> 221;
            case 156 -> 3;
            case 157 -> 80;
            case 158 -> 235;
            case 159 -> 127;
            case 160 -> 19;
            case 161 -> 207;
            case 162 -> 38;
            case 163 -> 11;
            case 164 -> 109;
            case 165 -> 35;
            case 166 -> 215;
            case 167 -> 162;
            case 168 -> 135;
            case 169 -> 244;
            case 170 -> 253;
            case 171 -> 79;
            case 172 -> 10;
            case 173 -> 108;
            case 174 -> 188;
            case 175 -> 9;
            case 176 -> 17;
            case 177 -> 173;
            case 178 -> 222;
            case 179 -> 8;
            case 180 -> 113;
            case 181 -> 117;
            case 182 -> 28;
            case 183 -> 152;
            case 184 -> 156;
            case 185 -> 87;
            case 186 -> 46;
            case 187 -> 217;
            case 188 -> 128;
            case 189 -> 54;
            case 190 -> 204;
            case 191 -> 92;
            case 192 -> 42;
            case 193 -> 208;
            case 194 -> 183;
            case 195 -> 168;
            case 196 -> 119;
            case 197 -> 78;
            case 198 -> 43;
            case 199 -> 238;
            case 200 -> 48;
            case 201 -> 147;
            case 202 -> 69;
            case 203 -> 33;
            case 204 -> 47;
            case 205 -> 53;
            case 206 -> 103;
            case 207 -> 36;
            case 208 -> 223;
            case 209 -> 189;
            case 210 -> 13;
            case 211 -> 83;
            case 212 -> 0;
            case 213 -> 90;
            case 214 -> 160;
            case 215 -> 16;
            case 216 -> 143;
            case 217 -> 185;
            case 218 -> 20;
            case 219 -> 32;
            case 220 -> 55;
            case 221 -> 158;
            case 222 -> 149;
            case 223 -> 148;
            case 224 -> 94;
            case 225 -> 218;
            case 226 -> 202;
            case 227 -> 159;
            case 228 -> 101;
            case 229 -> 154;
            case 230 -> 64;
            case 231 -> 248;
            case 232 -> 62;
            case 233 -> 179;
            case 234 -> 192;
            case 235 -> 240;
            case 236 -> 110;
            case 237 -> 56;
            case 238 -> 186;
            case 239 -> 21;
            case 240 -> 247;
            case 241 -> 233;
            case 242 -> 49;
            case 243 -> 145;
            case 244 -> 118;
            case 245 -> 31;
            case 246 -> 216;
            case 247 -> 75;
            case 248 -> 24;
            case 249 -> 123;
            case 250 -> 169;
            case 251 -> 112;
            case 252 -> 142;
            case 253 -> 60;
            case 254 -> 177;
            default -> 249;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32607;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public void m$$ncfJzBb5FwKQXF9ruIpmi5YQdWEwYrGGIFs5b1Uk2rc87vy25xjmtf9Y1cJFeYtczDmHqcjgaDkarNUZF7hjoOx0K02EXh9Pn(boolean var1, int var2) {
      this.m$$tagGTbwnVnJucjP1BAgDzU71QVWpez04ay3Hz9NKrklX9aIJmKBiX5j838zzQNtHXhHPJwdvwNOomsJANEp7U37jsQ2PV8NrV = var1;
   }

   public void method_5814(double var1, double var3, double var5) {
      super.method_5814(var1, var3, var5);
      this.field_6038 = var1;
      this.field_5971 = var3;
      this.field_5989 = var5;
   }

   public void method_5878(Entity var1) {
      NbtCompound var2 = new NbtCompound();
      a<"ø">(var2, a(-3702, 1090), true, 3548044154156433L);
      NbtCompound var3 = a<"ø">(var1, var2, 4278714670201729L);
      a<"ø">(var3, a(-3703, -959), 2241342733813447L);
      a<"ø">(this, var3, 2538200371728133L);
      this.field_51994 = var1.field_51994;
   }

   public void method_6007() {
   }

   public boolean method_7348(PlayerModelPart var1) {
      return a<"ø">(this.m$$sHMiMTXxkatGLjJiJAKKF6GnEhX1J5guShPaCxxXOFTeFS32MDDccX9TEiJDMUaoJhXH5CSv07sj8eNcXiffjJAtiFQD5EVfZ, var1, 3806323670266456L);
   }

   public void m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(PlayerEntity var1, int var2) {
      this.m$$sXzAyHiuiBt9c04bpnJDNZM8LR6xQrH3QjC4OtacZEDFXmUA7PbsysKY0dZc81gBGJx5TJcYR52l8nOUyCsPmav0tRffXfmsE = new Vec3d(
         a<"ø">(var1, 3888679478009838L), a<"ø">(var1, 4171938509783444L), a<"ø">(var1, 4685770086128569L)
      );
      a<"ø">(this, var1, 2267528033821438L);
      a<"ø">(this, var1, 2856409482677628L);
      this.field_5982 = a<"ø">(var1, 4740372417476233L);
      a<"ø">(this, a<"ø">(var1, 4740372417476233L), 3621034338131937L);
      this.field_6004 = a<"ø">(var1, 3660775099438825L);
      a<"ø">(this, a<"ø">(var1, 3660775099438825L), 1858199239272579L);
      this.field_6283 = var1.field_6283;
      this.field_6220 = var1.field_6283;
      this.field_6241 = var1.field_6241;
      this.field_6259 = var1.field_6241;
      this.field_42108.field_42110 = var1.field_42108.field_42110;
      this.field_42108.field_42109 = var1.field_42108.field_42110;
      this.field_42108.field_42111 = var1.field_42108.field_42111;
      this.field_6213 = 0;
      this.field_42906 = new Vec3d(0.0, 0.0, 0.0);
      a<"ø">(this, a<"ø">(var1, 2649750805604102L), 3015253811792676L);
      a<"ø">(this, a<"ø">(var1, 3043435421794598L), 2913928930675701L);
      if (var1 instanceof AbstractClientPlayerEntity var3) {
         this.m$$y89L3rvdo90m8UUMsS3eUm0tyT7I9p9btYYI8J4DPeTo70pkJvrG2jHzgLWuJjT1IIAZsBmrm19HkDuAOTjRFXLr27oymKRZH = a<"ø">(var3, 2135413056724496L);

         for (PlayerModelPart var7 : a<"Ã">(4357465008987246L)) {
            try {
               if (var7 == PlayerModelPart.field_7559) {
                  continue;
               }
            } catch (InvalidIdentifierException var12) {
               throw a(var12);
            }

            try {
               if (a<"ø">(var3, var7, 3205406327509316L)) {
                  a<"ø">(this.m$$sHMiMTXxkatGLjJiJAKKF6GnEhX1J5guShPaCxxXOFTeFS32MDDccX9TEiJDMUaoJhXH5CSv07sj8eNcXiffjJAtiFQD5EVfZ, var7, 2514842319200850L);
               }
            } catch (InvalidIdentifierException var8) {
               throw a(var8);
            }
         }
      }

      int var13 = 0;

      try {
         while (var13 < a<"ø">(a<"ø">(this, 3510703686014831L), 2679977995797547L)) {
            a<"ø">(
               a<"ø">(this, 3510703686014831L),
               var13,
               a<"ø">(a<"ø">(a<"ø">(var1, 2027332465117995L), var13, 1935682637249400L), 4591269384496023L),
               1815486610009602L
            );
            var13++;
         }
      } catch (InvalidIdentifierException var11) {
         throw a(var11);
      }

      try {
         a<"ø">(this, Hand.field_5808, a<"ø">(a<"ø">(var1, 3773351518655866L), 4591269384496023L), 2061051991356419L);
         a<"ø">(this, Hand.field_5810, a<"ø">(a<"ø">(var1, 4479110146130045L), 4591269384496023L), 2061051991356419L);
         a<"ø">(a<"ø">(this, 3510703686014831L), a<"ø">(a<"ø">(var1, 2027332465117995L), 3133520231328863L), 4384595978077344L);
         ((hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J)this)
            .mio$setLeaningPitch(
               ((hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J)var1).mio$getLeaningPitch()
            );
         ((hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J)this)
            .mio$setLastLeaningPitch(
               ((hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J)var1).mio$getLastLeaningPitch()
            );
         ((hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J)this)
            .mio$setGlidingTicks(a<"ø">(var1, 3330243255984595L));
         a<"ø">(this, a<"ø">(var1, 2765964481400643L), 4568848471947758L);
         if (a<"ø">(var1, 2390297550743422L)) {
            a<"ø">(this, 3279800761009266L);
         }
      } catch (InvalidIdentifierException var10) {
         throw a(var10);
      }

      var13 = 0;

      try {
         while (
            var13
               < a<"Ã">(
                  var1.field_6012,
                  (
                           a(18064, 1642905164206062027L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 2
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              | var2
                        )
                     ^ var2 >>> 1,
                  4002790626866041L
               )
         ) {
            a<"ø">(this.field_52447, 3423676591543092L);
            var13++;
         }
      } catch (InvalidIdentifierException var9) {
         throw a(var9);
      }

      a<"ø">(this, 0.0, 0.0, 0.0, 2411031270702372L);
   }

   public Vec3d m$$Q6TpN116nTCFhGaTH9wPM9NDIXLuGgdVspG2ivMANWvUjF97rUasgpX42INY1PdPHl866Z3whT2vOoOwfTsfXcVctda76tYI7(int var1) {
      return this.m$$sXzAyHiuiBt9c04bpnJDNZM8LR6xQrH3QjC4OtacZEDFXmUA7PbsysKY0dZc81gBGJx5TJcYR52l8nOUyCsPmav0tRffXfmsE;
   }

   public boolean m$$psqVp1kvzPWHUzsrzT2DBcTtFhpHw03bbes5rvKxwHZFdqXyV8UIXRGXphgksyCL5lWOV0L362GByfJADlZGpPiIfW3CXUNEc(int var1) {
      return this.m$$tagGTbwnVnJucjP1BAgDzU71QVWpez04ay3Hz9NKrklX9aIJmKBiX5j838zzQNtHXhHPJwdvwNOomsJANEp7U37jsQ2PV8NrV;
   }

   public static String m$$sJOwwVFkxnZrMmM0HiXlHmcoFyKLb3cEdC97PfFdfUYxPUZWU0xbzEWfMtRHDoF7Yu9pDMWg7QuUOhivTEU6w1vyos6meux6B(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{74, -86, 89, -25, 109, -46, 38, 78, 33, 53, -60, -80, -67, 89, 39, 105, -72, -61, 114};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public SkinTextures method_52814() {
      try {
         if (this.m$$y89L3rvdo90m8UUMsS3eUm0tyT7I9p9btYYI8J4DPeTo70pkJvrG2jHzgLWuJjT1IIAZsBmrm19HkDuAOTjRFXLr27oymKRZH != null) {
            return this.m$$y89L3rvdo90m8UUMsS3eUm0tyT7I9p9btYYI8J4DPeTo70pkJvrG2jHzgLWuJjT1IIAZsBmrm19HkDuAOTjRFXLr27oymKRZH;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return super.method_52814();
   }
}
