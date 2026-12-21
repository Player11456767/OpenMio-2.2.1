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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ;
import net.minecraft.util.InvalidIdentifierException;

public class m$$PflPiH1vUXcqhm2PHR71yV2HvSE1I49t7ezfuCSHxe1eRNEDNvute14oW31A8qCsUs5TfpVZYDUYbcuzf88HgajRExqTk1pCf implements ArgumentType {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] d = new Object[38];
   public static final String[] e = new String[38];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"W3LqcTGkRGjT8kPX6sA5",836829102>()
         .toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var44 = 52;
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
         var10007 = 52;
         var10006 = var10008;
         switch (var12 % 7) {
            case 0:
               var60 = 82;
               break;
            case 1:
               var60 = 35;
               break;
            case 2:
               var60 = 20;
               break;
            case 3:
               var60 = 94;
               break;
            case 4:
               var60 = 41;
               break;
            case 5:
               var60 = 92;
               break;
            default:
               var60 = 20;
         }
      } else {
         var44 = 52;
         var25 = var10004;
         if (var10004 <= var12) {
            String var49 = new String(var10003).intern();
            int var32 = -1;
            a = var49;
            long var15 = 1774696664525342434L;
            long[] var20 = new long[12];
            int var17 = 0;
            String var18;
            int var19 = (var18 = (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"ztfBX0hsljQbMNisTlz9",1607435093>())
               .length();
            byte var16 = 0;

            label71:
            while (true) {
               var32 = var16;
               var16 += 8;
               byte[] var22 = var18.substring(var32, var16)
                  .getBytes(
                     (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"4cIXqxzs3oJ5PhyrKHDG",1224969213>()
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
                           c = new Integer[12];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              6634, 6551238563955551004L
                           );
                           long var14 = 2641649628467921603L;
                           long var43 = 3621014009786967196L ^ var14;
                           byte var36 = -1;
                           long var13 = var43;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"û">(
                              var13, 2237934524869629L
                           );
                           return;
                        }
                        break;
                     default:
                        var24[var32] = var58;
                        if (var16 < var19) {
                           continue label71;
                        }

                        var19 = (var18 = (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"aJpWlXgMJ1rP3IsowmKM",2125794115>())
                           .length();
                        var16 = 0;
                  }

                  byte var35 = var16;
                  var16 += 8;
                  var22 = var18.substring(var35, var16)
                     .getBytes(
                        (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"VoIuSJJu1vVj1ImhiJjB",800465119>()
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
         var10007 = 52;
         var10006 = var61;
         switch (var12 % 7) {
            case 0:
               var60 = 82;
               break;
            case 1:
               var60 = 35;
               break;
            case 2:
               var60 = 20;
               break;
            case 3:
               var60 = 94;
               break;
            case 4:
               var60 = 41;
               break;
            case 5:
               var60 = 92;
               break;
            default:
               var60 = 20;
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
                  var60 = 82;
                  break;
               case 1:
                  var60 = 35;
                  break;
               case 2:
                  var60 = 20;
                  break;
               case 3:
                  var60 = 94;
                  break;
               case 4:
                  var60 = 41;
                  break;
               case 5:
                  var60 = 92;
                  break;
               default:
                  var60 = 20;
            }
         } else {
            if (var25 <= var12) {
               String var46 = new String(var10002).intern();
               int var27 = -1;
               a = var46;
               long var4 = 1774696664525342434L;
               long[] var10 = new long[12];
               int var7 = 0;
               String var8;
               int var9 = (var8 = (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"ztfBX0hsljQbMNisTlz9",1607435093>())
                  .length();
               byte var6 = 0;

               label37:
               while (true) {
                  var27 = var6;
                  var6 += 8;
                  byte[] var11 = var8.substring(var27, var6)
                     .getBytes(
                        (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"4cIXqxzs3oJ5PhyrKHDG",1224969213>()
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
                              c = new Integer[12];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 6634, 6551238563955551004L
                              );
                              long var2 = 2641649628467921603L;
                              long var40 = 3621014009786967196L ^ var2;
                              byte var31 = -1;
                              long var0 = var40;
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"û">(
                                 var0, 2237934524869629L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var27] = var56;
                           if (var6 < var9) {
                              continue label37;
                           }

                           var9 = (var8 = (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"aJpWlXgMJ1rP3IsowmKM",2125794115>())
                              .length();
                           var6 = 0;
                     }

                     byte var30 = var6;
                     var6 += 8;
                     var11 = var8.substring(var30, var6)
                        .getBytes(
                           (String).m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2<"VoIuSJJu1vVj1ImhiJjB",800465119>()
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
                  var60 = 82;
                  break;
               case 1:
                  var60 = 35;
                  break;
               case 2:
                  var60 = 20;
                  break;
               case 3:
                  var60 = 94;
                  break;
               case 4:
                  var60 = 41;
                  break;
               case 5:
                  var60 = 92;
                  break;
               default:
                  var60 = 20;
            }
         }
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
               var10 = b(657445640920583L);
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
               var21 = b(657445640920583L);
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
               var21 = b(657445640920583L);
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
            "me/mioclient/m$$PflPiH1vUXcqhm2PHR71yV2HvSE1I49t7ezfuCSHxe1eRNEDNvute14oW31A8qCsUs5TfpVZYDUYbcuzf88HgajRExqTk1pCf"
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
         if (var6 != 225 && var6 != 197 && var6 != 249 && var6 != 'X') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 236) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 251) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 225) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 197) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 249) {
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13043;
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
               case 0 -> 46;
               case 1 -> 27;
               case 2 -> 29;
               case 3 -> 12;
               case 4 -> 50;
               case 5 -> 62;
               case 6 -> 37;
               case 7 -> 13;
               case 8 -> 4;
               case 9 -> 55;
               case 10 -> 60;
               case 11 -> 43;
               case 12 -> 56;
               case 13 -> 11;
               case 14 -> 19;
               case 15 -> 36;
               case 16 -> 8;
               case 17 -> 15;
               case 18 -> 32;
               case 19 -> 26;
               case 20 -> 35;
               case 21 -> 28;
               case 22 -> 30;
               case 23 -> 44;
               case 24 -> 17;
               case 25 -> 52;
               case 26 -> 49;
               case 27 -> 23;
               case 28 -> 10;
               case 29 -> 5;
               case 30 -> 2;
               case 31 -> 20;
               case 32 -> 41;
               case 33 -> 16;
               case 34 -> 34;
               case 35 -> 39;
               case 36 -> 40;
               case 37 -> 0;
               case 38 -> 58;
               case 39 -> 47;
               case 40 -> 38;
               case 41 -> 53;
               case 42 -> 24;
               case 43 -> 3;
               case 44 -> 57;
               case 45 -> 14;
               case 46 -> 33;
               case 47 -> 59;
               case 48 -> 22;
               case 49 -> 63;
               case 50 -> 21;
               case 51 -> 61;
               case 52 -> 31;
               case 53 -> 48;
               case 54 -> 18;
               case 55 -> 54;
               case 56 -> 6;
               case 57 -> 1;
               case 58 -> 7;
               case 59 -> 45;
               case 60 -> 9;
               case 61 -> 25;
               case 62 -> 51;
               default -> 42;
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
      d[0] = "h\u0003Zrzjf\n\u001dz}q+\u000bP;Cci6\u001dW\"sP>\u0017n{h76<M$4|0FWeV@W=+*q2\u0003\u000eyfFV.\fz\"`W(1[]sp\u0012\u0011.'jRUE^+tF\u0015!l&Qc\u0016\"EJAP?\u0016|f\u007fc^LWtdo41gbQnW\u0004\\u";
      d[1] = "/@b4\u0000\u0012&Na}C\u001f>Fh{\t\u0014)]!I\u0019\u000f%AhH\b\u001c(J}";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "Bb!5r\u0004Lkf=u\u001f\u0001j+|~]uR`i|$yu~9J\u001ce4b\f~SFs86L\u001eV@M!)\u001cyde4v\b[smny\u001fDC<\rl\u001b\u001d4D<U)vF[>|\u0004e5D\u001c-?}Vl\tK3IE7\u001eo\u0019bv]\u0017M\u001eZkf4q/DaJ4Q";
      d[4] = "$,\u00134o\u0011:$\t{\b\u0010+?\u0004!.\u0016";
      d[5] = boolean.class;
      e[5] = "java/lang/Boolean";
      d[6] = "\f.\u0006/\u001eV\u0002'A'\u0019MO&\ffNp).@\t\u0010K\u000f\f\u001b\u0011@u\"\u001c\u001c7\u0004|  ]\u0004-\u000fW&\u001e/E\n\u0004|L\u0018\u0014\\%\u0002P\u000b.\b\b*l\u0013.@1z]\u0016\u0004V7sGz\u0016mX,f/0\u000b$\tprCJ\u0011{\u007f'Av)\u0003F\u0014.\u0000\u0016\u000fIp\u0010Z\u0006<~2=";
      d[7] = "\u000b/rf\u001f\u0007\u0015'h)r\u001d\r\"adE\u001b\u000e ";
      d[8] = "\u0002Fld6G\tI}+K_\u001aNtb";
      d[9] = "H\u001a%\u000e\u000e\u0007C\u00154Ao\tH\u001e0\u001b";
      d[10] = "w\u0012\u0012\u0017\u0019!~\u001c\u0011^Z,f\u0014\u0018X\u0010'q\u000fQ\\\f-q\r\u000bP\u001b gS;@\u001a/y\u0014\u001cz\u001b#y\u001c\u0011]16w\u0018\u000fM\u001d!z)\u0006I\u0011";
      d[11] = ".JPg8}'DS.{p?LZ(1{(W\u0013,-q(UI :|>\u000b~&8\u007f,KY\u001a,|9DE\f-q(UI :|";
      d[12] = "/\u0013XA(\b1\u001bB\u000eJ\u00146\u0006";
      d[13] = "`Ed\u0019\u001d<~M~V@=xAs\u0015\u001d\u001a~Vw\u0019^";
      d[14] = "cb[2;o}jA}sog`Y:zt'EX=vn`lC";
      d[15] = "\fnK0%A\fn\\l)N\u0016%\\r)[\u0011T\r/\u007f\u001a";
      d[16] = "]bC67\u0016Tl@\u007ft\u001bLdIy>\u0010[\u007f\u0000k/\u001eYh]l3\u0016P#}m=\u001e[~Zq5\u0017MO[q6\u001d[\u007f";
      d[17] = "S\u0010\u00141U M\u0018\u000e~\u0018:W\u0012\u0017\"\t0W\u0005L\u0013\u00148I\u001d\u0007$\u001a7U\u0014$%\u000f K\u0014";
      d[18] = "%!#9!\u0004P\u0001(60K1\u000f#=4\u0011E";
      d[19] = "\u0016ui\"b%\u0016u~~n*\f>~`n?\u000bO/99}";
      d[20] = "\u0011M\u001d8p1\u0011M\nd|>\u000b\u0006\nz|+\fw\\$(h";
      d[21] = "\u0013[\u001aQf|\u001dR]YagPS\u0010\u0018nB+LZthBJn\u0001QZ}\u0016Vm[xa;LqfFe6\u0007ppfDNlFif \bu\u0002FiEMtd\u000eMvJm\u0004fGU\u0011i\u0007yd_+wP[NR,KD\nX{\u0017pEO]\\\u001f\fVHbG\u001b\u0006LM;b\u0016\nEtb";
      d[22] = long.class;
      e[22] = "java/lang/Long";
      d[23] = "\u0003k%,*XH+9~EDPm\u0006,5X9*}y:\u0014Sk <$$";
      d[24] = "L#hfHR\u0012t(\u0002\u000e]Y4x\u0002O\u0004[$miGXJ!\u0015;\u000b\fB+t;\rNCO/i\u0004\u0004G\u007fv|IT#";
      d[25] = "<bf_.\"84'\fA mqG\u000e..{qg\u0012Arj}e\u0005059k\u007fc";
      d[26] = "[\u000byK\u001c`\u0002M\"\u0000e5\u0002L#S\u0019[[\u000byK\u001c`\u0002M\"\u0000e0\u001f\u000e9X\u0002%\f\u000f<:[fZG?\u0001\u0002 \u0001\fF";
      d[27] = "\u0017S\u000e\r(\u0018\u001f\u000f\u001f\bP\tC\n\u001a=,\tO\u0005\u0019fnN\u0011\u0012\u000f]7\bJYv";
      d[28] = "\"\u0001 \u0003/fiA<Q@|u\f9n~z!\u0019.\u0010=hw\u001aE";
      d[29] = "bJ>GytcR|\u0003\u00022.L.\u0011gIc\u0006!Div<T'A\u0002";
      d[30] = " F&$3|\u007f\u0014 !X&x\u000eDqd{+\u0006)\"'2.vu(:\u007fzI*z<z\u0011";
      d[31] = "\u0005\u00074b|\u0003\u001a^9mF\"ZKbx~\u000e)[\u00134\fM,] u A\bQ\u0018G\u0000\u0015\u0011t\u00123<;\u0012F7M!\"+\u000270%C\u0001gi3{8\u0010U.I\u0002\u0010TQ?k\u001f.\u000bZ\rKw\u001b*Q\u001554\u0005[Q\u0019r\u0014?-V\u0018j\u001777hkn\";9G\u001e{<D\t\u0001\u0000\t(\u0018UQ<v8A\b\u0005R0;D\n^30=\u0006\u000b:";
      d[32] = "Cul\u0017n~L&~I\u000b{\u0006\"xQf\u0010B/(H`n\u0001=~K\u000b F=n\u001c1}\u0019\u007fi-";
      d[33] = "\u0017M=Hz!NXp\u0018\u001e~@Z\t\u0011{|-\u0018rGoh\u0016A4\u001c$\u0011";
      d[34] = "@|BBT\u0002Ad\u0000\u0006/^\fmE\u0014SX\n\u0000\u0005\u0000JR\u001f|N@V\u0000p";
      d[35] = "y2arwT t:9\u000e\u0002>r7gu.(i9yc$.t3\u00030Rx~'8i\u0014#5^?3W8?4~n\u0012&\u000f";
      d[36] = "\u0001@\bR2-\u0017\\\tTCu\u0005^WO/GY\u0018\t\u0014C!X@\u000bC|~\nF\u000e(){\u0005Y\fLsv\u0018P7C.t\b]\u000fW|wW\"";
      d[37] = "\u0019Zs\u0019`d\b\\qE\u001b:\u0018M|@w\bI\n \u0018#_K\f#Vbd\u0012Jx\u001d\u001b3\u0004Z\"H$%\u000b\f|'";
   }

   public e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ parse(StringReader var1, int var2) {
      String var3 = a<"ì">(var1, 1919921846188954L);
      Iterator var4 = a<"ì">(
         (List)a<"ì">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$mpZcUBXY0sWOVoOaq1ub89VTi1Ex2ZLyoc549QOk77mcn92cFd42wwEFkDIwZfEdQEMTYT3ULVJENvPtVIrvQQjOuds5z0DXa,
            1786922055922661L
         ),
         2411242084329439L
      );

      while (a<"ì">(var4, 1683511744331871L)) {
         e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ var5 = (e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ)a<"ì">(
            var4, 1972464525851456L
         );

         try {
            if (a<"ì">(a<"ì">(var5, 2385094278679579L), var3, 2524563006004378L)) {
               return var5;
            }
         } catch (InvalidIdentifierException var6) {
            throw a(var6);
         }
      }

      throw a<"ì">(
         new DynamicCommandExceptionType(var0 -> a<"û">(a<"û">(a, new Object[]{var0}, 1883701537067788L), 2669595757136601L)), var3, 2313637235395371L
      );
   }

   public static String m$$jUAHskACb8w12yxUozLgagz1VOTmouSuqff6NZf2oduQgG1veapK74kX2NjfqYtS5fM0v3ECphjMo5XyGxTMOO7qzCqsC1nN2(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{32, -50, 114, 120, 66, 17, 125, -87, 62, -114, 87, 125, 34, 65, 53, -40, -76, 48};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 18];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"û">(
         a<"ì">(
            a<"ì">(
               (List)a<"ì">(
                  92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$mpZcUBXY0sWOVoOaq1ub89VTi1Ex2ZLyoc549QOk77mcn92cFd42wwEFkDIwZfEdQEMTYT3ULVJENvPtVIrvQQjOuds5z0DXa,
                  1786922055922661L
               ),
               2085082060316146L
            ),
            e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ::getName,
            2144334890663930L
         ),
         var2,
         2567821251537957L
      );
   }
}
