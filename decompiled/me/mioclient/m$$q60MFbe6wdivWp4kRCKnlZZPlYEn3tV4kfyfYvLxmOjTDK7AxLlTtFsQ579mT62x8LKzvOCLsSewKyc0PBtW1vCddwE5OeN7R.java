package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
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
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class m$$q60MFbe6wdivWp4kRCKnlZZPlYEn3tV4kfyfYvLxmOjTDK7AxLlTtFsQ579mT62x8LKzvOCLsSewKyc0PBtW1vCddwE5OeN7R
   implements ArgumentType,
   RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String c;
   public static final long[] d;
   public static final Integer[] e;
   public static final Object[] f = new Object[38];
   public static final String[] g = new String[38];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"NAiDrtcxd2ovYoUDcxno",2016760823>()
         .toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var44 = 83;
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
         var10007 = 83;
         var10006 = var10008;
         switch (var12 % 7) {
            case 0:
               var60 = 37;
               break;
            case 1:
               var60 = 104;
               break;
            case 2:
               var60 = 73;
               break;
            case 3:
               var60 = 98;
               break;
            case 4:
               var60 = 75;
               break;
            case 5:
               var60 = 114;
               break;
            default:
               var60 = 37;
         }
      } else {
         var44 = 83;
         var25 = var10004;
         if (var10004 <= var12) {
            String var49 = new String(var10003).intern();
            int var32 = -1;
            c = var49;
            long var15 = 2742514375585046432L;
            long[] var20 = new long[12];
            int var17 = 0;
            String var18;
            int var19 = (var18 = (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"SnClE4qFp16mTZaVrXev",856824599>())
               .length();
            byte var16 = 0;

            label71:
            while (true) {
               var32 = var16;
               var16 += 8;
               byte[] var22 = var18.substring(var32, var16)
                  .getBytes(
                     (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"trow1jbIxHSO8NUXRZYr",1892082007>()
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
                           d = var20;
                           e = new Integer[12];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              20192, 435084180984079748L
                           );
                           long var14 = 6501671602415770522L;
                           long var43 = 1362591585396132456L ^ var14;
                           byte var36 = -1;
                           long var13 = var43;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ë">(
                              var13, 2232329131919025L
                           );
                           return;
                        }
                        break;
                     default:
                        var24[var32] = var58;
                        if (var16 < var19) {
                           continue label71;
                        }

                        var19 = (var18 = (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"kf64gaG4btktRUe6nfFV",260153353>())
                           .length();
                        var16 = 0;
                  }

                  byte var35 = var16;
                  var16 += 8;
                  var22 = var18.substring(var35, var16)
                     .getBytes(
                        (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"qdzBg0g2k8yf4RPVZyy0",624268596>()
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
         var10007 = 83;
         var10006 = var61;
         switch (var12 % 7) {
            case 0:
               var60 = 37;
               break;
            case 1:
               var60 = 104;
               break;
            case 2:
               var60 = 73;
               break;
            case 3:
               var60 = 98;
               break;
            case 4:
               var60 = 75;
               break;
            case 5:
               var60 = 114;
               break;
            default:
               var60 = 37;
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
                  var60 = 37;
                  break;
               case 1:
                  var60 = 104;
                  break;
               case 2:
                  var60 = 73;
                  break;
               case 3:
                  var60 = 98;
                  break;
               case 4:
                  var60 = 75;
                  break;
               case 5:
                  var60 = 114;
                  break;
               default:
                  var60 = 37;
            }
         } else {
            if (var25 <= var12) {
               String var46 = new String(var10002).intern();
               int var27 = -1;
               c = var46;
               long var4 = 2742514375585046432L;
               long[] var10 = new long[12];
               int var7 = 0;
               String var8;
               int var9 = (var8 = (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"SnClE4qFp16mTZaVrXev",856824599>())
                  .length();
               byte var6 = 0;

               label37:
               while (true) {
                  var27 = var6;
                  var6 += 8;
                  byte[] var11 = var8.substring(var27, var6)
                     .getBytes(
                        (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"trow1jbIxHSO8NUXRZYr",1892082007>()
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
                              d = var10;
                              e = new Integer[12];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 20192, 435084180984079748L
                              );
                              long var2 = 6501671602415770522L;
                              long var40 = 1362591585396132456L ^ var2;
                              byte var31 = -1;
                              long var0 = var40;
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ë">(
                                 var0, 2232329131919025L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var27] = var56;
                           if (var6 < var9) {
                              continue label37;
                           }

                           var9 = (var8 = (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"kf64gaG4btktRUe6nfFV",260153353>())
                              .length();
                           var6 = 0;
                     }

                     byte var30 = var6;
                     var6 += 8;
                     var11 = var8.substring(var30, var6)
                        .getBytes(
                           (String).m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm<"qdzBg0g2k8yf4RPVZyy0",624268596>()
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
                  var60 = 37;
                  break;
               case 1:
                  var60 = 104;
                  break;
               case 2:
                  var60 = 73;
                  break;
               case 3:
                  var60 = 98;
                  break;
               case 4:
                  var60 = 75;
                  break;
               case 5:
                  var60 = 114;
                  break;
               default:
                  var60 = 37;
            }
         }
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

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = f[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(g[var2]);
            f[var2] = var3;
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

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               f[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     f[var2] = var11;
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
               var10 = b(595365997524042L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = g[var2];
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
               f[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(595365997524042L);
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
                     f[var2] = var17;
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
               var21 = b(595365997524042L);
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
         if (var6 != 253 && var6 != 230 && var6 != 'm' && var6 != 208) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'v') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 235) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 253) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 230) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'm') {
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
            "me/mioclient/m$$q60MFbe6wdivWp4kRCKnlZZPlYEn3tV4kfyfYvLxmOjTDK7AxLlTtFsQ579mT62x8LKzvOCLsSewKyc0PBtW1vCddwE5OeN7R"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27500;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (g[var2] != null) {
         return var2;
      } else {
         Object var3 = f[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 6;
               case 2 -> 52;
               case 3 -> 23;
               case 4 -> 0;
               case 5 -> 9;
               case 6 -> 39;
               case 7 -> 60;
               case 8 -> 34;
               case 9 -> 30;
               case 10 -> 25;
               case 11 -> 38;
               case 12 -> 45;
               case 13 -> 22;
               case 14 -> 36;
               case 15 -> 13;
               case 16 -> 1;
               case 17 -> 15;
               case 18 -> 7;
               case 19 -> 21;
               case 20 -> 54;
               case 21 -> 47;
               case 22 -> 40;
               case 23 -> 62;
               case 24 -> 56;
               case 25 -> 51;
               case 26 -> 4;
               case 27 -> 24;
               case 28 -> 3;
               case 29 -> 44;
               case 30 -> 28;
               case 31 -> 5;
               case 32 -> 50;
               case 33 -> 37;
               case 34 -> 42;
               case 35 -> 46;
               case 36 -> 48;
               case 37 -> 32;
               case 38 -> 55;
               case 39 -> 20;
               case 40 -> 18;
               case 41 -> 14;
               case 42 -> 16;
               case 43 -> 12;
               case 44 -> 57;
               case 45 -> 61;
               case 46 -> 41;
               case 47 -> 29;
               case 48 -> 58;
               case 49 -> 33;
               case 50 -> 2;
               case 51 -> 8;
               case 52 -> 31;
               case 53 -> 26;
               case 54 -> 49;
               case 55 -> 17;
               case 56 -> 59;
               case 57 -> 27;
               case 58 -> 43;
               case 59 -> 53;
               case 60 -> 35;
               case 61 -> 10;
               case 62 -> 19;
               default -> 63;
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

            g[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      f[0] = "?YG9-~1P\u00001*e|QMp5'bq/6!'%X\u0000\"\u0013afW;\u0017\u000f\u007f>f3\u0004(H\u0017RZ \u0012%9Z\u00102\u001dg\u001eD\u0004\u001b.E\u0016w^\u0015<]>h\u001d\u00127@g\u000bP9\u0010'`DQ\u0018\u000fk$s*\u00187B7K\"-'!\u0002~\u001d\u0003ug\u0011X\r#\u0001$\u001dY'c\u0016";
      f[1] = "\u000b%8\ffm\u0002+;E%`\u001a#2Cok\r8{q\u007fp\u0001$2pnc\f/'";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "<]S\u001evg7RBQ\u000b\u007f$UK\u0018";
      f[4] = "\u0017bY;1\"\u0017bNg=-\r)Ny=8\nX\u001b&d";
      f[5] = "\u0017\\,W\u007f#\u0017\\;\u000bs,\r\u0017;\u0015s9\nfmM'\u007f";
      f[6] = "-z3 k-3r)o\n(3r*/$4";
      f[7] = "^6Z@a\u0017@>@\u000f)\u0017Z4XH \f\u001a\u0004YQ?\u000e]2^";
      f[8] = "\u0019\u001a,\u0011\u0002b\u0012\u0015=^cl\u0019\u001e9\u0004";
      f[9] = "z\nQ0Gjz\nFlKe`AFrKpg0\u0017-\u001d;";
      f[10] = "\u0013;liF\u000f\u0013;{5J\u0000\tp{+J\u0015\u000e\u0001*~\u001dV";
      f[11] = "\u000bdqv\\j\u000bdf*Pe\u0011/f4Pp\u0016^0k\u00032";
      f[12] = "@rd]\nxI|g\u0014IuQtn\u0012\u0003~Fo'\u0016\u001ftFm}\u001a\byP3M\n\tvNtj0\bzN|g\u0017\"o@xy\u0007\u000exMIp\u0003\u0002";
      f[13] = "S\u0004 s\u001a\nZ\n#:Y\u0007B\u0002*<\u0013\fU\u0019c8\u000f\u0006U\u001b94\u0018\u000bCE\u000e2\u001a\bQ\u0005)\u000e\u000e\u000bD\n5\u0018\u000f\u0006U\u001b94\u0018\u000b";
      f[14] = "V_G0a-XV\u00008f6\u0015WMyi\u0013nH\u0007\u0015o\u0013\u000fj\\0],SR0:\u007f0~H,\u0007A4s\u0003-\u0011a\u0015\u000bh\u001b\baqMq_'n\u0014\bp9oJ'\u000fiY\u0007@\u0004TmZ\u0018c\u000ens\r:I\u0003iO\u0019k_*Rt\u0018.Z\rZ\b\u000b)e\u0016^\u0002\u0011,<3S\u000e\u0018\u0015e";
      f[15] = long.class;
      g[15] = "java/lang/Long";
      f[16] = "\\u1\u000b\u001e\u0010B}+Dc\u0000B";
      f[17] = "Qdu\"J4Olom\u00175I`b.J\u0012Owf\"\t";
      f[18] = "\f\u00007\u000bG/\u0012\b-D\u000f/\b\u00025\u0003\u00064H'4\u0004\n.\u000f\u000e/";
      f[19] = "\u0012\u001b\u0014\u0000R\u007f\u0012\u001b\u0003\\^p\bP\u0003B^e\u000f!R\u001f\b$";
      f[20] = "\u000b\u000f>\"L\u0016\u0002\u0001=k\u000f\u001b\u001a\t4mE\u0010\r\u0012}\u007fT\u001e\u000f\u0005 xH\u0016\u0006N\u0000yF\u001e\r\u0013'eN\u0017\u001b\"&eM\u001d\r\u0012";
      f[21] = "\u0000\u001b\u0001_\\(\u001e\u0013\u001b\u0010\u00112\u0004\u0019\u0002L\u00008\u0004\u000eY}\u001d0\u001a\u0016\u0012J\u0013?\u0006\u001f1K\u0006(\u0018\u001f";
      f[22] = ";B>fYn;B):Ua!\t)$Ut&xx}\u00026";
      f[23] = "\u001dxO(!F\u001c{\u001aFa\u0011\\<\u0013Fg\u001aCw\u0005+wI\u001aGD\u007fh\u0011D6\f$`C&}\u0010~&I[{\u0013$vx";
      f[24] = "rm@f\u007fStn\u001a6NP!g\u00054\t@H>\u0006` Bs:D;3.rm@f\u007fStn\u001a6N";
      f[25] = "5<_S\\i&c\u0005N6~#yS[S\u000549ZN\rw/nQ\u00036";
      f[26] = "-_;\u0011_\u007fq]z\u0006#y~Ze\u001bOK*\u001e?G\u001e\u001cy\u0019d\u001dIpjF>\u0000#";
      f[27] = "\"\u001e\u0016(\u001c\u0013p\t\u001bz\u007f\u0017t\fF!\u0013%\"H\u001dzNr%II~\u0000\u0003h\u001dK;\u007f";
      f[28] = ",\u0001}]+\u0012+\u0012xI\u001a\u000e/\u0007&Tv<yC\u007f\r!kx\u0015~\f+\u0016~\u0016$\\\u001a\u00058@(\u0002c\u0002+E<3";
      f[29] = "\"{-,}\t2(t\u001c|\t5u\u0013`|\u0005:vH&h\\c(5 k\u00063\u0019";
      f[30] = "Yn;\u001f\n,B90R1;[,_\bP9]on^NnLT4YU\"\t&/\u000e^o2";
      f[31] = "-\ffei\te\u001c*vP*-\fjzh\u0006^\u001c\u001b6\u001aE[\u001a(w6I\u007f\u0016\u0010E\u0016\u001df3\u001a1*3e\u0001?O7*\\E?23Kv a1m0g\u0012&K\u0014\u0018#\u00167i\t&|\u001d\u0005Ia\u0013]\u0016\u001d7\"\r,\u0016\u0011p\u00027Z\u0011\u0010h\u0001?@/cl43N\u0000\u0016y*L~F\b\u000b9\u0014~\u0006eg<\u0013{\u0001Z1i\u0005u\u001f+y2\r'}";
      f[32] = "\u0014*Y|e\u007fE5\u001b8^uR\nE{3NH=F\u007f^.V6\u001a>#-J%\u0019\u0000cl\u0011)M;g.J:!";
      f[33] = "\u0003\u0017\u001d%o\u0000_\u0015\\2\u0013\u0006P\u0012C/\u007f4\u0004V\u0019r(c\u0003\u001f\u001b$|\u0011\u0002\u000fS+\u0013_P\u0016_s~\u000eOT\u001bH";
      f[34] = "G\f6Y9V\u0012\u0004 YZ\u0002\r\u0005;\u001f7iJ\u0016k\r6RNT0\u001eZXH\u0011#Rk\u000f\u0014\u0017(c";
      f[35] = ":qh<n2w%jy\u0011&k4gc}\u0014=p:?)C6y`?!#{1ku\u0011}\u007fvjxr!}7}\u0004";
      f[36] = "w\u007f&\u001bs:von\u0014\u001c-$r~\u0010p\u001fw6 J Hs`&H-5uc|\u0018\u001cv86r\u0018nw(~}w";
      f[37] = "J\u001b^@\u000e\u0017I\u0000\u0016Eg\fK\u0004\u000e^\u000b>\u0017BP\u0005g\u0002\u001c\u001c\u0012\u0002\u0015\u0019K\u0017_9\n\u000bA\b\u001fRV\u0013K\u0005nT\u001b\u0004\u001b@QZ[\u0019Vx";
   }

   public String parse(StringReader var1, int var2) {
      String var3 = a<"v">(var1, 2080535013875871L);
      DynamicRegistryManager var4 = a<"v">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 1946007726084389L
      );
      Registry var5 = a<"v">(var4, RegistryKeys.field_41265, 2500631853132294L);
      a<"v">(
         a<"v">(var5, a<"ë">(var3, 2549500466271703L), 2361106404092323L),
         (Supplier<CommandSyntaxException>)() -> a<"v">(
            new DynamicCommandExceptionType(
               var0x -> a<"ë">(
                  new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                     .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(a<"ë">(var0x, 1735898026389439L))
                     .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(c),
                  1983460732035863L
               )
            ),
            var3,
            2459503876519934L
         ),
         2266911253984945L
      );
      return var3;
   }

   public static String m$$RQyszij8vos6SD3lQSzAcKx3iYtjsP9Ff272NO9uVYYeaXybAHsmhsyjQkQpc2kBxKIdhk0BGgiwnCoOnn0NlI0xN4BPQRJZm(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-47, 109, -17, -69, -49, -58, 35, 91, 125, 119};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      DynamicRegistryManager var3 = a<"v">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 1946007726084389L
      );
      Registry var4 = a<"v">(var3, RegistryKeys.field_41265, 2500631853132294L);
      return a<"ë">(a<"v">(a<"v">(a<"v">(var4, 1897502412661809L), 1828354817778066L), Identifier::method_43903, 2132299880002694L), var2, 2642343402034073L);
   }
}
