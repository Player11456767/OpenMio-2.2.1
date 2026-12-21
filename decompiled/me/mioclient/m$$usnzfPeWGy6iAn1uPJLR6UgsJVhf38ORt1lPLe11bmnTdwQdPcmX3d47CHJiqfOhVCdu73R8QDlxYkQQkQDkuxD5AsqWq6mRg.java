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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..fpGL7c3hh9Wq0GjZGbUWsMGOqxjqgcrE05H4OUl0FpiGYoHnjcDrxjKurfxMvIVKaJ4GAuaRgVOLd2AOlBDxzNHQjDNpEjvwE;
import net.minecraft.util.InvalidIdentifierException;

public class m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg implements ArgumentType {
   public final fpGL7c3hh9Wq0GjZGbUWsMGOqxjqgcrE05H4OUl0FpiGYoHnjcDrxjKurfxMvIVKaJ4GAuaRgVOLd2AOlBDxzNHQjDNpEjvwE m$$kTxNO7bxOV7y8wK9SPrd5LIxH5FNuf0Ft3pd0g4UJb31q1GzlkxuhREyKEVW4hQbIzBrXCkIpsREzH7FxtYlJ7vjanvefIL3i;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] d = new Object[38];
   public static final String[] e = new String[38];

   public m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg(
      fpGL7c3hh9Wq0GjZGbUWsMGOqxjqgcrE05H4OUl0FpiGYoHnjcDrxjKurfxMvIVKaJ4GAuaRgVOLd2AOlBDxzNHQjDNpEjvwE var1
   ) {
      this.m$$kTxNO7bxOV7y8wK9SPrd5LIxH5FNuf0Ft3pd0g4UJb31q1GzlkxuhREyKEVW4hQbIzBrXCkIpsREzH7FxtYlJ7vjanvefIL3i = var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"2pyyTay1NTK3Sp43E2h8",476668894>()
         .toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var44 = 78;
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
         var10007 = 78;
         var10006 = var10008;
         switch (var12 % 7) {
            case 0:
               var60 = 68;
               break;
            case 1:
               var60 = 75;
               break;
            case 2:
               var60 = 22;
               break;
            case 3:
               var60 = 127;
               break;
            case 4:
               var60 = 117;
               break;
            case 5:
               var60 = 37;
               break;
            default:
               var60 = 92;
         }
      } else {
         var44 = 78;
         var25 = var10004;
         if (var10004 <= var12) {
            String var49 = new String(var10003).intern();
            int var32 = -1;
            a = var49;
            long var15 = 5647225090878754710L;
            long[] var20 = new long[11];
            int var17 = 0;
            String var18;
            int var19 = (var18 = (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"FblY3eYI2azOHHflCpJB",743888865>())
               .length();
            byte var16 = 0;

            label71:
            while (true) {
               var32 = var16;
               var16 += 8;
               byte[] var22 = var18.substring(var32, var16)
                  .getBytes(
                     (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"TM4nnJrWxKqpM6gODfD3",807137768>()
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
                           c = new Integer[11];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              10115, 1448333091560286552L
                           );
                           long var14 = 3548530793931123841L;
                           long var43 = 4942946234956997786L ^ var14;
                           byte var36 = -1;
                           long var13 = var43;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ô">(
                              var13, 2261215693062152L
                           );
                           return;
                        }
                        break;
                     default:
                        var24[var32] = var58;
                        if (var16 < var19) {
                           continue label71;
                        }

                        var19 = (var18 = (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"oWwg5GC3f8VrHdv1dmlX",1051860051>())
                           .length();
                        var16 = 0;
                  }

                  byte var35 = var16;
                  var16 += 8;
                  var22 = var18.substring(var35, var16)
                     .getBytes(
                        (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"NDlRx5yNWQhiJ16sU9J9",85839801>()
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
         var10007 = 78;
         var10006 = var61;
         switch (var12 % 7) {
            case 0:
               var60 = 68;
               break;
            case 1:
               var60 = 75;
               break;
            case 2:
               var60 = 22;
               break;
            case 3:
               var60 = 127;
               break;
            case 4:
               var60 = 117;
               break;
            case 5:
               var60 = 37;
               break;
            default:
               var60 = 92;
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
                  var60 = 68;
                  break;
               case 1:
                  var60 = 75;
                  break;
               case 2:
                  var60 = 22;
                  break;
               case 3:
                  var60 = 127;
                  break;
               case 4:
                  var60 = 117;
                  break;
               case 5:
                  var60 = 37;
                  break;
               default:
                  var60 = 92;
            }
         } else {
            if (var25 <= var12) {
               String var46 = new String(var10002).intern();
               int var27 = -1;
               a = var46;
               long var4 = 5647225090878754710L;
               long[] var10 = new long[11];
               int var7 = 0;
               String var8;
               int var9 = (var8 = (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"FblY3eYI2azOHHflCpJB",743888865>())
                  .length();
               byte var6 = 0;

               label37:
               while (true) {
                  var27 = var6;
                  var6 += 8;
                  byte[] var11 = var8.substring(var27, var6)
                     .getBytes(
                        (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"TM4nnJrWxKqpM6gODfD3",807137768>()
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
                              c = new Integer[11];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 10115, 1448333091560286552L
                              );
                              long var2 = 3548530793931123841L;
                              long var40 = 4942946234956997786L ^ var2;
                              byte var31 = -1;
                              long var0 = var40;
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ô">(
                                 var0, 2261215693062152L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var27] = var56;
                           if (var6 < var9) {
                              continue label37;
                           }

                           var9 = (var8 = (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"oWwg5GC3f8VrHdv1dmlX",1051860051>())
                              .length();
                           var6 = 0;
                     }

                     byte var30 = var6;
                     var6 += 8;
                     var11 = var8.substring(var30, var6)
                        .getBytes(
                           (String).m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S<"NDlRx5yNWQhiJ16sU9J9",85839801>()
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
                  var60 = 68;
                  break;
               case 1:
                  var60 = 75;
                  break;
               case 2:
                  var60 = 22;
                  break;
               case 3:
                  var60 = 127;
                  break;
               case 4:
                  var60 = 117;
                  break;
               case 5:
                  var60 = 37;
                  break;
               default:
                  var60 = 92;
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
               var10 = b(1413390052603283L);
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
               var21 = b(1413390052603283L);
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
               var21 = b(1413390052603283L);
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
            "me/mioclient/m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg"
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 't' && var6 != 'J' && var6 != 'I' && var6 != 165) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'a') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 244) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 't') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'J') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'I') {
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               case 0 -> 63;
               case 1 -> 43;
               case 2 -> 33;
               case 3 -> 6;
               case 4 -> 35;
               case 5 -> 23;
               case 6 -> 31;
               case 7 -> 2;
               case 8 -> 48;
               case 9 -> 16;
               case 10 -> 29;
               case 11 -> 10;
               case 12 -> 52;
               case 13 -> 30;
               case 14 -> 25;
               case 15 -> 8;
               case 16 -> 58;
               case 17 -> 44;
               case 18 -> 51;
               case 19 -> 13;
               case 20 -> 39;
               case 21 -> 42;
               case 22 -> 54;
               case 23 -> 12;
               case 24 -> 47;
               case 25 -> 14;
               case 26 -> 37;
               case 27 -> 18;
               case 28 -> 20;
               case 29 -> 32;
               case 30 -> 38;
               case 31 -> 34;
               case 32 -> 26;
               case 33 -> 60;
               case 34 -> 21;
               case 35 -> 5;
               case 36 -> 55;
               case 37 -> 36;
               case 38 -> 57;
               case 39 -> 50;
               case 40 -> 4;
               case 41 -> 22;
               case 42 -> 0;
               case 43 -> 9;
               case 44 -> 45;
               case 45 -> 7;
               case 46 -> 27;
               case 47 -> 59;
               case 48 -> 28;
               case 49 -> 53;
               case 50 -> 40;
               case 51 -> 41;
               case 52 -> 56;
               case 53 -> 17;
               case 54 -> 49;
               case 55 -> 61;
               case 56 -> 46;
               case 57 -> 11;
               case 58 -> 15;
               case 59 -> 62;
               case 60 -> 3;
               case 61 -> 24;
               case 62 -> 19;
               default -> 1;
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
      d[0] = "4\"!\\\u0007f:+fT\u0000}w*+\u0015\u001bz7=ia\u000b^\u001e>9X/gh2_{\"[o\u0012hB$_1!<\t![-vca\"lhvm\\\u0000]=0^U>j4\u001f<UZ>\u001a\u000fEX\u001fo\u0016/Yr\n|nt]\t?M5?VZ?X2\u0016KZ\u001bq\u001drNB\u001f^(qbc\t";
      d[1] = "|c&\u0002\u0015Eum%KVHme,M\u001cCz~e\u007f\fXvb,~\u001dK{i9";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "k1aiM[e8&aJ@(9k E]4\u001b\u001figB7\u001d$0fR?\u0019\"Im\\Q0\u000eFKY~0\u001a=b\u0003>2*G@\u0004r\u000074K\u0006J7#vCrB`)TFgb\u0018\u0002h^`@ 5w~me9\u001cQww1\r)=c\u007f@!\rCsEg;\u0015=Ay2g(G\u0011";
      d[4] = "W\u0019\u000b\u0001xK\\\u0016\u001aN\u0005SO\u0011\u0013\u0007";
      d[5] = "#\u0004(wR=V$#xCr7*(sG(C";
      d[6] = "\u0015v9RV\u001f\u0015v.\u000eZ\u0010\u000f=.\u0010Z\u0005\bL\u007fI\rG";
      d[7] = ")\u001ab5iz)\u001auieu3Quwe`4 #)1#";
      d[8] = "uYee*\u0006{P\"m-\u001d6Qo,z PY#C$\u001bv{x[t%[k\u007f}0,YW>N\u0019_.Q}eqZ}\u000b/R \f\\u3A\u001aXq]\u000fY\u001a\u0010H\r>\\0\u0006N\u0004$0\"=![\u0005e\u0004[]~\u00138w\u001ah\f\u001cmu&Pt%^\u001aPox*:$\n\u007fK\u001dx\t";
      d[9] = "\u001a\u0018s\u0013\u0019x\u0004\u0010i\\tb\u001c\u0015`\u0011Cd\u001f\u0017";
      d[10] = "u@e[8\u0011kH\u007f\u0014Z\rlU";
      d[11] = "\tzK -\r\u0017rQop\f\u0011~\\,-+\u0017iX n";
      d[12] = "K)x_5kU!b\u0010}kO+zWtp\u000f\u000e{PxjH'`";
      d[13] = "&Y\u000b5.\u0005&Y\u001ci\"\n<\u0012\u001cw\"\u001f;cM*t^";
      d[14] = "ey8!\u001f\u000flw;h\\\u0002t\u007f2n\u0016\tcd{|\u0007\u0007as&{\u001b\u000fh8\u0006z\u0015\u0007ce!f\u001d\u000euT f\u001e\u0004cd";
      d[15] = "X\u0000/\u001f\u007fiF\b5P2s\\\u0002,\f#y\\\u0015w=>qB\r<\n0~^\u0004\u001f\u000b%i@\u0004";
      d[16] = "J5\u0018L\fDD<_D\u000b_\t=\u0012\u0005\u0004zr\"Xi\u0002z\u0013\u0000\u0003L0EO8oF\u0012Yb\"s{,]oirm\f|\u0017\u0002Dt\f\u0018Q\u001b\u0000[\u0003}\u0014\u001af\u0013'N\u0013\u0003\u0006{-mH\u0007\u0005d\u000egr\u0019RF$ju%F\u00172CN\u001eGR7dFbTU\b\u007fBhNPQZOdGi\b";
      d[17] = long.class;
      e[17] = "java/lang/Long";
      d[18] = "4\\\r\u0012\u000f&*T\u0017]h';O\u001a\u0007N!";
      d[19] = boolean.class;
      e[19] = "java/lang/Boolean";
      d[20] = "n<\u0003\u0002n\u0004e3\u0012M\u000f\nn8\u0016\u0017";
      d[21] = "`8}F\u0011\u0011i6~\u000fR\u001cq>w\t\u0018\u0017f%>\r\u0004\u001df'd\u0001\u0013\u0010pyT\u0011\u0012\u001fn>s+\u0013\u0013n6~\f9\u0006`2`\u001c\u0015\u0011m\u0003i\u0018\u0019";
      d[22] = "AN[x'jH@X1dgPHQ7.lGS\u001832fGQB?%kQ\u000fu9'hCOR\u00053kV@N\u00132fGQB?%k";
      d[23] = "1yY7uM!|\u0003\"\u0014O3y$#dSZnRphR5l\f\"d/";
      d[24] = "O:y\f\u0013T\u0014nw\u0011iF\u0013xx\t\u0015(O:y\f\u0013T\u0014nw\u0011i\u0013\u0012iw\u0005\n\u0011\u001bm&`R\u0010\u0010ng\u001c\tD\u001es\u001d";
      d[25] = "j|\bN&-(;\\\u0006H|9;lR'r/;LNH-3}\n\u000erh0!X?";
      d[26] = "0[\u000b\\cp,\u001d\u0000d\u007ff&\u000e;\u0018\u007fj)\r`_=o#\u0018\u001c\u0004ia>b";
      d[27] = "$\u00050f]\u00144\u0000js<\u0010\"\u000ew\u001fP\u0006w@et[J)\u0018\u000b";
      d[28] = "\u000b)C9t\u0001P)\u0004Y7T\u0010>\u0017Y0\u0004\u0001}\u001c\",B\nEC\"wYU \u00155=Oj\u007f\u0019%r\r\u0004;\u00027q=";
      d[29] = "R4>r;'\t,>:_`\u0011,!!:\u001bR((\"` T/|y_";
      d[30] = "\u0000V6\u0006YA\u0006Qb]f\u001fVPR\\\t\u001aR\u0010k\u0014\u001e\u000bT(m\u0012\u0002\u0010\u0000\u0013k\u0015VK?";
      d[31] = "&r\f:T\u0019bi\u001e9d\u0018qm6n\u0001\u001a\u001c*Hc\b\r`q\u001cm\u0015w";
      d[32] = "\u0013\u0011b\u00153R@R7\u000eW1H\u001ah\ro\u001d;\n\u0019A\u001d^>\f*\u00001R\u001a\u0000\u00122\u0011\u0006\u0003%\u0018F-(\u0000\u0017=8019S=E4P\u00136cFj+\u0002\u0004$<\u0013\u0003F\u00005\u001e\u000e=\u0019\u000b\u0007>f\b8\u0000\u001f@%\u0016I\u0000\u0013\u0007\u0005,?\u0007\u0012\u001f\u0006$%9a\u001b3(+\u0016\u0014\u000e-W\u001bP\n|<\u0004\u001cZh\u0017,W\u001a\u0017XE,W\u001dT=\u0013;\u001d\u000bk";
      d[33] = "\\|H\u000b`l\nnF\u0005\\eKc^\u00131\u000e]~\u000fQ2eV2Q\t\\`H`O\u00159h\rv^o";
      d[34] = "[\\k\u001b\u0002&\u0000DkSf{\u0018ScH\u001a}\u001e>rZ]c\u0005\\b_\u0007vd";
      d[35] = "\u0002|Zr\u0001EY(To{T@9Wz\u0000xV\"Yd\u0016rP?S\u001e@\u0001](Db\u001bUS5>rK\u0007E9Qp\u0015UID";
      d[36] = "~K9%{\u0005s\u0016%,G\u0019/U& ++~\u0012zx\u007f|y\u0011\"+=\u0000\"E,6GA(U$5?\u0003zT>G";
      d[37] = ":T\u000bm[e4U\u000f.:;fET7V\t:\u0003\nl:au]^o\u0001gr\t\u0005PS2f\u0006KnYa2\u000649[2bI\thF`p9";
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20177;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 parse(StringReader var1, int var2) {
      String var3 = a<"a">(var1, 1834098751055039L);
      Iterator var4 = a<"a">(
         (List)a<"a">(this.m$$kTxNO7bxOV7y8wK9SPrd5LIxH5FNuf0Ft3pd0g4UJb31q1GzlkxuhREyKEVW4hQbIzBrXCkIpsREzH7FxtYlJ7vjanvefIL3i, 1803264776942272L),
         2401387968168359L
      );

      while (a<"a">(var4, 1667428794838373L)) {
         m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 var5 = (m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5)a<"a">(
            var4, 1930893683144891L
         );

         try {
            if (a<"a">(a<"a">(var5, 2222088310406026L), var3, 2479224169418330L)) {
               return var5;
            }
         } catch (InvalidIdentifierException var6) {
            throw a(var6);
         }
      }

      throw a<"a">(
         new DynamicCommandExceptionType(var0 -> a<"ô">(a<"ô">(a, new Object[]{var0}, 1728851654621360L), 2590403496821160L)), var3, 2330050584428594L
      );
   }

   public static m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg simple(
      fpGL7c3hh9Wq0GjZGbUWsMGOqxjqgcrE05H4OUl0FpiGYoHnjcDrxjKurfxMvIVKaJ4GAuaRgVOLd2AOlBDxzNHQjDNpEjvwE var0, int var1
   ) {
      return new m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg(var0);
   }

   public static String m$$4NaA4s46sNqOlWm7xk5ZNpGvDB6jbNVOFnLYH9BpkZiWPwomzUtmqhZ2Pc150SzDiRqs0AMHTzst4UAmnweYddgF0Fy3IRM0S(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-90, -73, 91, 11, 55, -43, -79, -77, -92, 107, 25, -39, 47, 75, 70};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"ô">(
         a<"a">(
            a<"a">(
               (List)a<"a">(this.m$$kTxNO7bxOV7y8wK9SPrd5LIxH5FNuf0Ft3pd0g4UJb31q1GzlkxuhREyKEVW4hQbIzBrXCkIpsREzH7FxtYlJ7vjanvefIL3i, 1803264776942272L),
               2045678664221119L
            ),
            m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5::getName,
            2153305176179208L
         ),
         var2,
         2662042668247414L
      );
   }
}
