package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public class m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM implements ArgumentType {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] d = new Object[38];
   public static final String[] e = new String[38];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"ypJwO1KKoU3sIR4B4kcH",245901481>()
         .toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var44 = 90;
      char[] var10002 = var10003;
      int var25 = var10004;
      char[] var52;
      byte var60;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var52 = var10003;
         var10005 = var12;
         char var10008 = var10003[var12];
         var10007 = 90;
         var10006 = var10008;
         switch (var12 % 7) {
            case 0:
               var60 = 92;
               break;
            case 1:
               var60 = 14;
               break;
            case 2:
               var60 = 119;
               break;
            case 3:
               var60 = 103;
               break;
            case 4:
               var60 = 61;
               break;
            case 5:
               var60 = 110;
               break;
            default:
               var60 = 14;
         }
      } else {
         var44 = 90;
         var25 = var10004;
         if (var10004 <= var12) {
            String var49 = new String(var10003).intern();
            int var32 = -1;
            a = var49;
            long var15 = 256410303182396596L;
            long[] var20 = new long[8];
            int var17 = 0;
            String var18;
            int var19 = (var18 = (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"xBDvHpjQYfYkLjmNlwOM",783057687>())
               .length();
            byte var16 = 0;

            label71:
            while (true) {
               var32 = var16;
               var16 += 8;
               byte[] var22 = var18.substring(var32, var16)
                  .getBytes(
                     (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"v4fsmTQis4ASvvpd9lif",1506858856>()
                  );
               long[] var24 = var20;
               var32 = var17++;
               long var41 = (var22[0] & 255L) << 56
                  | (var22[1] & 255L) << 48
                  | (var22[2] & 255L) << 40
                  | (var22[3] & 255L) << 32
                  | (var22[4] & 255L) << 24
                  | (var22[5] & 255L) << 16
                  | (var22[6] & 255L) << 8
                  | var22[7] & 255L;
               byte var50 = -1;

               while (true) {
                  long var58 = var41 ^ var15;
                  switch (var50) {
                     case 0:
                        var24[var32] = var58;
                        if (var16 >= var19) {
                           b = var20;
                           c = new Integer[8];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              8655, 8632749907572543453L
                           );
                           long var14 = 1537864168701214327L;
                           long var43 = 3349842576225003832L ^ var14;
                           byte var36 = -1;
                           long var13 = var43;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"d">(
                              var13, 2245862685843610L
                           );
                           return;
                        }
                        break;
                     default:
                        var24[var32] = var58;
                        if (var16 < var19) {
                           continue label71;
                        }

                        var19 = (var18 = (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"eDO5CKmwsquORPgmxDCs",926616141>())
                           .length();
                        var16 = 0;
                  }

                  byte var35 = var16;
                  var16 += 8;
                  var22 = var18.substring(var35, var16)
                     .getBytes(
                        (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"PfA9hRZYymlgLhExc6c7",939365>()
                     );
                  var24 = var20;
                  var32 = var17++;
                  var41 = (var22[0] & 255L) << 56
                     | (var22[1] & 255L) << 48
                     | (var22[2] & 255L) << 40
                     | (var22[3] & 255L) << 32
                     | (var22[4] & 255L) << 24
                     | (var22[5] & 255L) << 16
                     | (var22[6] & 255L) << 8
                     | var22[7] & 255L;
                  var50 = 0;
               }
            }
         }

         var52 = var10003;
         var10005 = var12;
         char var61 = var10003[var12];
         var10007 = 90;
         var10006 = var61;
         switch (var12 % 7) {
            case 0:
               var60 = 92;
               break;
            case 1:
               var60 = 14;
               break;
            case 2:
               var60 = 119;
               break;
            case 3:
               var60 = 103;
               break;
            case 4:
               var60 = 61;
               break;
            case 5:
               var60 = 110;
               break;
            default:
               var60 = 14;
         }
      }

      while (true) {
         var52[var10005] = (char)(var10006 ^ var10007 ^ var60);
         var12++;
         if (var44 == 0) {
            var52 = var10002;
            var10005 = var44;
            char var63 = var10002[var44];
            var10007 = var44;
            var10006 = var63;
            switch (var12 % 7) {
               case 0:
                  var60 = 92;
                  break;
               case 1:
                  var60 = 14;
                  break;
               case 2:
                  var60 = 119;
                  break;
               case 3:
                  var60 = 103;
                  break;
               case 4:
                  var60 = 61;
                  break;
               case 5:
                  var60 = 110;
                  break;
               default:
                  var60 = 14;
            }
         } else {
            if (var25 <= var12) {
               String var46 = new String(var10002).intern();
               int var27 = -1;
               a = var46;
               long var4 = 256410303182396596L;
               long[] var10 = new long[8];
               int var7 = 0;
               String var8;
               int var9 = (var8 = (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"xBDvHpjQYfYkLjmNlwOM",783057687>())
                  .length();
               byte var6 = 0;

               label37:
               while (true) {
                  var27 = var6;
                  var6 += 8;
                  byte[] var11 = var8.substring(var27, var6)
                     .getBytes(
                        (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"v4fsmTQis4ASvvpd9lif",1506858856>()
                     );
                  long[] var10000 = var10;
                  var27 = var7++;
                  long var38 = (var11[0] & 255L) << 56
                     | (var11[1] & 255L) << 48
                     | (var11[2] & 255L) << 40
                     | (var11[3] & 255L) << 32
                     | (var11[4] & 255L) << 24
                     | (var11[5] & 255L) << 16
                     | (var11[6] & 255L) << 8
                     | var11[7] & 255L;
                  byte var47 = -1;

                  while (true) {
                     long var56 = var38 ^ var4;
                     switch (var47) {
                        case 0:
                           var10000[var27] = var56;
                           if (var6 >= var9) {
                              b = var10;
                              c = new Integer[8];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 8655, 8632749907572543453L
                              );
                              long var2 = 1537864168701214327L;
                              long var40 = 3349842576225003832L ^ var2;
                              byte var31 = -1;
                              long var0 = var40;
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"d">(
                                 var0, 2245862685843610L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var27] = var56;
                           if (var6 < var9) {
                              continue label37;
                           }

                           var9 = (var8 = (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"eDO5CKmwsquORPgmxDCs",926616141>())
                              .length();
                           var6 = 0;
                     }

                     byte var30 = var6;
                     var6 += 8;
                     var11 = var8.substring(var30, var6)
                        .getBytes(
                           (String).m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2<"PfA9hRZYymlgLhExc6c7",939365>()
                        );
                     var10000 = var10;
                     var27 = var7++;
                     var38 = (var11[0] & 255L) << 56
                        | (var11[1] & 255L) << 48
                        | (var11[2] & 255L) << 40
                        | (var11[3] & 255L) << 32
                        | (var11[4] & 255L) << 24
                        | (var11[5] & 255L) << 16
                        | (var11[6] & 255L) << 8
                        | var11[7] & 255L;
                     var47 = 0;
                  }
               }
            }

            var52 = var10002;
            var10005 = var12;
            char var62 = var10002[var12];
            var10007 = var44;
            var10006 = var62;
            switch (var12 % 7) {
               case 0:
                  var60 = 92;
                  break;
               case 1:
                  var60 = 14;
                  break;
               case 2:
                  var60 = 119;
                  break;
               case 3:
                  var60 = 103;
                  break;
               case 4:
                  var60 = 61;
                  break;
               case 5:
                  var60 = 110;
                  break;
               default:
                  var60 = 14;
            }
         }
      }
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

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(e[var2]);
            d[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     d[var2] = var11;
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
               var10 = b(297346813580529L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = e[var2];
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
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(297346813580529L);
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
                     d[var2] = var17;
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
               var21 = b(297346813580529L);
            }
         }
      }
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
            "me/mioclient/m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
         if (var6 != 217 && var6 != 'i' && var6 != 'B' && var6 != 'q') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'H') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'd') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 217) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'i') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'B') {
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28178;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (e[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 10;
               case 2 -> 26;
               case 3 -> 47;
               case 4 -> 20;
               case 5 -> 51;
               case 6 -> 14;
               case 7 -> 39;
               case 8 -> 52;
               case 9 -> 31;
               case 10 -> 12;
               case 11 -> 32;
               case 12 -> 33;
               case 13 -> 25;
               case 14 -> 9;
               case 15 -> 49;
               case 16 -> 22;
               case 17 -> 62;
               case 18 -> 41;
               case 19 -> 57;
               case 20 -> 44;
               case 21 -> 42;
               case 22 -> 58;
               case 23 -> 61;
               case 24 -> 28;
               case 25 -> 23;
               case 26 -> 13;
               case 27 -> 35;
               case 28 -> 45;
               case 29 -> 21;
               case 30 -> 27;
               case 31 -> 16;
               case 32 -> 7;
               case 33 -> 30;
               case 34 -> 54;
               case 35 -> 36;
               case 36 -> 34;
               case 37 -> 37;
               case 38 -> 24;
               case 39 -> 56;
               case 40 -> 11;
               case 41 -> 15;
               case 42 -> 6;
               case 43 -> 29;
               case 44 -> 48;
               case 45 -> 4;
               case 46 -> 63;
               case 47 -> 1;
               case 48 -> 8;
               case 49 -> 43;
               case 50 -> 5;
               case 51 -> 53;
               case 52 -> 46;
               case 53 -> 3;
               case 54 -> 60;
               case 55 -> 59;
               case 56 -> 0;
               case 57 -> 19;
               case 58 -> 40;
               case 59 -> 17;
               case 60 -> 50;
               case 61 -> 55;
               case 62 -> 38;
               default -> 18;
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

            e[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      d[0] = "\u0001T>h\b\u0014\u000f]y`\u000f\u000fB\\4!\u0000*9C~M\u0006*Xa%h4\u0015\u0004YIb\u0016\t)CU_(\r$\bTI\b,\\cbP\bH\u001az&\u007f\u0007-_{@7#\u001eXb _)=\u0003f#@\n79xtb :>D`36\u0013\u0005\u007fav34\r\u0003rq\f/\t\thtU\n\u0004\u0005aM\f";
      d[1] = long.class;
      e[1] = "java/lang/Long";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "{6h\u001fExe>rP$}e>q\u0010\na";
      d[4] = "t)\u001c}T.\u007f&\r25 t-\th";
      d[5] = "\u0005ID0oY\u000b@\u00038hBFANy?\u007f I\u0002\u0016aD\u0006kY\u000e1z+{^(us)G\u001f\u001b\\\u0000^A\\04\u0005\r\u001b\u000e\u0007eS,e\u0012\u0014_\u0007\u0001M.\f_O8\u001d\u001f\tuY>\u0014\u0005egbQK$0A\u0004-n2m2E\u0018\u001c=80y d\u0004\u000b_\u000f\u001fh\u000boaU\u000f[<-L";
      d[6] = "%8f\\V~;0|\u0013\u001e~!:dT\u0017ea\tbX\u001cb,8dX";
      d[7] = "\u0010]l\u001fJN\u0019SoV\tC\u0001[fPCH\u0016@/bSS\u001a\\fcB@\u0017Ws";
      d[8] = "\u0006L+G7\t\rC:\bJ\u0011\u001eD3A";
      d[9] = "\u00015J#Z\u0000\b;Ij\u0019\r\u00103@lS\u0006\u0007(\thO\f\u0007*SdX\u0001\u0011tctY\u000e\u000f3DNX\u0002\u000f;Iir\u0017\u0001?Wy^\u0000\f\u000e^}R";
      d[10] = "\\T\t\u0006'SUZ\nOd^MR\u0003I.UZIJM2_ZK\u0010A%RL\u0015'G'Q^U\u0000{3RKZ\u001cm2_ZK\u0010A%R";
      d[11] = boolean.class;
      e[11] = "java/lang/Boolean";
      d[12] = "s\u0017\u000e-\u001f&s\u0017\u0019q\u0013)i\\\u0019o\u0013<n-H6D~";
      d[13] = "uC\u001e8\u001dt{JY0\u001ao6K\u0014q.tmOe\u0013\u001fc)^H3\u0004Y[Pe\u0002</WBh7Gjb\u0017\u0006:\u0013\u007fLkt1\u0019(,Lb18TpTR\u0001'cB|D0\u0015_HS\u0001\u001d\f-.|e \u000e~\\W{\u00173azr`-=)VgS'\u0019a.o}\u0013%lIRQ\u00129";
      d[14] = "\u0005;Mb\u001ecp\u001bFm\u000f,\r\u0003Uj\u0006ee";
      d[15] = "r\u00031\u0016p\u0014|\nv\u001ew\u000f1\u000b;_C\u000e]4z\u001fJ\rxTi!W\u0019u\u0011/\u0014N.F\u0012R\u0002m!J\"P#xO(\rj9z\tk\u000fqCj\u000e&6V!/Og\u0012u-K-q,M.[Mo\f&+`*u\u0005P\u000fT\u0014,UT)N8x\u001e(ONB)'.3w?Q,-\u001cT";
      d[16] = "7,_\u0002\u0003\u0002)$EMn\u00181!L\u0000Y\u001e2#";
      d[17] = "@Cj\u0007+M^KpHIQYV";
      d[18] = "\u0018\u0013dI\u0004I\u0006\u001b~\u0006YH\u0000\u0017sE\u0004o\u0006\u0000wIG";
      d[19] = "^|qrWp@tk=\u001fpZ~sz\u0016k\u001a[r}\u001aq]ri";
      d[20] = "\u0001|/lE=\u0001|80I2\u001b78.I'\u001cFis\u001ff";
      d[21] = "D@\u0001\u0016WhMN\u0002_\u0014eUF\u000bY^nB]BKO`@J\u001fLShI\u0001?M]`B\\\u0018QUiTm\u0019QVcB]";
      d[22] = "C\u0016\u0016\u001c\u00192]\u001e\fST(G\u0014\u0015\u000fE\"G\u0003N>X*Y\u001b\u0005\tV%E\u0012&\bC2[\u0012";
      d[23] = "PN$Nn_\u001aV1\u0012\u0013B\u0007[Z\u0010c@\u0004\u0017<H~\u0017['";
      d[24] = "\f\u0015~wh\r\\\u0014\u007f$\u0019\u001aX\f{*^\n1Rv*wTW\nk}(d\f\u0015~wh\r\\\u0014\u007f$\u0019";
      d[25] = "\u00017#WBQF&-\u00059\r\u0016z`@H\u0007w\u0006)gH'FmLY@7\u0001ft]\\\u0017\n\nYBP\u0011\u0003\u001c\u007f\\~\u0019~\u001f)_\u00078s<lmx\u000fW\u001d){\u00038\n)O\r]\u0004T\u0007i\u0005[VX)}\u0007e\n@?)yi\u0005\u0005)Oo}%w?`DBV\\\u001d*m\t7\u000b\u0018\"=\u0005XYk\u007fDF\n\u0004&\u0012\u0007P\u0016^+`MH\u0003\u0002V";
      d[26] = "G\nU*\u001cV\u0000\u001b[xg\u0000\u0011\u0017>-\b\u000e\u0007\u0017\u001e1g\u0005@Z\u000b$\u0000\b\u001a\u0002\u0014@";
      d[27] = "\u001a\u0018|&\u0010_Z\u0010%vl\u000bG\u0000#q\u00009\u0011Dz(Wn\u0017\u0001;&\u001d\u0007G\u0000:ul^NCsj]\u001eF\u001a#\u0016";
      d[28] = "frz5\u0003\u0001f~ftj\u00196u{P\u0016\u0019:zx\u000bW\u001e#,fb\u0007\u001f\"\u007f\u0017";
      d[29] = "[\u0004D<&%Z\u0003S0\u0016eL@W?s\u001e[\\U**cOD];\u0016";
      d[30] = "|x7Vzoh`?GFw~fXF>lg #E7x}\u001e3L)n+c'T!\u007f\u0017";
      d[31] = "CM.v\u007fF\u001e\u0001eLMMTLota>D=#\u0006\";B\u000eb*.\u001fN6P\nz\u0006k<$6T\u0005Y\u0019Z+M<\u001d\u0019'/,\u0016xG$qW\u0007J\u0000^\b\u007fCN\u0011|\u0015A\u001cE#\\}t=N;\">jLN7e\u001eP:I6}\u001dX wEy(T.X0l6+\u001e\u001e.\u001e6i\u000eLGl7s@%F&\"h\u0017O\u0004r#}|";
      d[32] = "VavB}\u000e\u0014qnUA\u0015\u0012a`S,~R|dAq\u0018\na3\u001eAAWqwU1D\u00052r/";
      d[33] = "SuUN*qJ+Y]\u0012nSkD\\\u0012+T|\u0001Xp+X`@1(.TjT[jzU\u007f?\u0000{s\\xAP#y\u0007\u0011";
      d[34] = "5s0rPre+:)9cif\u001cpXe\u007fw.\u0014\u00034ja>~A`ktU%Be9`hp\u0003|\u007f\u001a";
      d[35] = "eWiMR\u000e5Vh\u001e#\n!Wx\u0019X&7Lv\u0007N,1Q|}\u001e\u001a \u001a`\u0014N\u001b!I\u0011M\u001a\u0000&Aa\rX\u000bh*";
      d[36] = "\u0011\u007f\u001ePc$[g\u000b\f\u001e7P[\u0005Lb'+&YS`=[f\u001bX.V";
      d[37] = "?E\u0004oSd!\fHj/}>K\u00146COb\rJm/s5X\bmRg-P\u0019QA$/UJi_f-Xt?Hh6N\u000e(\u0013j#7";
   }

   public ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM parse(StringReader var1, int var2) {
      String var3 = a<"H">(var1, 2031222490873220L);
      Optional var4 = a<"H">(
         92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ,
         (Predicate<ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM>)var1x -> {
            for (String var5x : a<"H">(
               var1x,
               (
                     (
                              a(15221, 5356633702838490470L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           >>> 3
                        | (
                              a(31171, 4828059666612426709L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           << a(12795, 6189385968838107114L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 1,
               2420174052205724L
            )) {
               try {
                  if (a<"H">(var5x, var3, 2487758129862514L)) {
                     return true;
                  }
               } catch (InvalidIdentifierException var6) {
                  throw a(var6);
               }
            }

            return false;
         },
         1823469548611195L
      );

      try {
         if (a<"H">(var4, 2566622291746437L)) {
            throw a<"H">(
               new DynamicCommandExceptionType(
                  var0 -> a<"d">(
                     new m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                        .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(a<"d">(var0, 1690903426386414L))
                        .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(a),
                     1964009862530316L
                  )
               ),
               var3,
               2318368960298279L
            );
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      return (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)a<"H">(var4, 1636648023762131L);
   }

   public static String m$$9ZDDuhKOP0P1LKASANr71bBcTYqXHDs34rAc3Po3wHRcNTuWA2tjd16eTDmRnHzuooc74Qsn0AwZ0dKJLUvPKyoNVKLXmcAD2(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-30, 110, -75, -72, -86, 9, -82, 88, 115, 87, -52, 52, 76, 68, 72, -56, -117, 107, -101, 31, -95};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 21];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"d">(
         a<"H">(
            a<"H">(
               (List)a<"H">(
                  92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ,
                  1890913006860779L
               ),
               2052847187387327L
            ),
            VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW::getName,
            2112375963151009L
         ),
         var2,
         2630785962406090L
      );
   }
}
