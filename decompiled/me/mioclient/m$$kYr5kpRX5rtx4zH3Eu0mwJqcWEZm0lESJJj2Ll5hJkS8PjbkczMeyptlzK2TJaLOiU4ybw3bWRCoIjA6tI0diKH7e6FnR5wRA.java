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
import me.mioclient.m..D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G;
import me.mioclient.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public class m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA implements ArgumentType {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final long[] d;
   public static final Long[] e;
   public static final Object[] f = new Object[39];
   public static final String[] g = new String[39];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"9JyD3tqRknNqAaotcGlW",1362717315>()
         .toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var53 = 121;
      char[] var10002 = var10003;
      int var34 = var10004;
      char[] var63;
      byte var73;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var63 = var10003;
         var10005 = var16;
         char var10008 = var10003[var16];
         var10007 = 121;
         var10006 = var10008;
         switch (var16 % 7) {
            case 0:
               var73 = 54;
               break;
            case 1:
               var73 = 2;
               break;
            case 2:
               var73 = 2;
               break;
            case 3:
               var73 = 105;
               break;
            case 4:
               var73 = 53;
               break;
            case 5:
               var73 = 70;
               break;
            default:
               var73 = 2;
         }
      } else {
         var53 = 121;
         var34 = var10004;
         if (var10004 <= var16) {
            String var59 = new String(var10003).intern();
            int var42 = -1;
            a = var59;
            long var24 = 3952338071139292352L;
            long[] var29 = new long[5];
            int var26 = 0;
            String var27;
            int var28 = (var27 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"IEk75szpLjf0jXweuxdY",181801954>())
               .length();
            byte var25 = 0;

            label80:
            while (true) {
               var42 = var25;
               var25 += 8;
               byte[] var31 = var27.substring(var42, var25)
                  .getBytes(
                     (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"p1C55LdDrJuAxudJQOh8",2143776891>()
                  );
               long[] var33 = var29;
               var42 = var26++;
               long var51 = (var31[0] & 255L) << 56
                  | (var31[1] & 255L) << 48
                  | (var31[2] & 255L) << 40
                  | (var31[3] & 255L) << 32
                  | (var31[4] & 255L) << 24
                  | (var31[5] & 255L) << 16
                  | (var31[6] & 255L) << 8
                  | var31[7] & 255L;
               byte var60 = -1;

               while (true) {
                  long var70 = var51 ^ var24;
                  switch (var60) {
                     case 0:
                        var33[var42] = var70;
                        if (var25 >= var28) {
                           b = var29;
                           c = new Integer[5];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              20206, 7500154103220888809L
                           );
                           long var17 = 6195998716555284151L;
                           long[] var22 = new long[3];
                           int var19 = 0;
                           String var20;
                           int var21 = (var20 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"ZQ48hjwWjsIDVKHSs1vo",1255628463>())
                              .length();
                           byte var18 = 0;

                           do {
                              int var46 = var18;
                              var18 += 8;
                              byte[] var23 = var20.substring(var46, var18)
                                 .getBytes(
                                    (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"NcBTzAra01Gz1RL13oAy",1077786735>()
                                 );
                              var46 = var19++;
                              long var71 = (
                                    (var23[0] & 255L) << 56
                                       | (var23[1] & 255L) << 48
                                       | (var23[2] & 255L) << 40
                                       | (var23[3] & 255L) << 32
                                       | (var23[4] & 255L) << 24
                                       | (var23[5] & 255L) << 16
                                       | (var23[6] & 255L) << 8
                                       | var23[7] & 255L
                                 )
                                 ^ var17;
                              byte var62 = -1;
                              var22[var46] = var71;
                           } while (var18 < var21);

                           d = var22;
                           e = new Long[3];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"r">(
                              b(27328, 336677767462969731L), 2287681288551593L
                           );
                           return;
                        }
                        break;
                     default:
                        var33[var42] = var70;
                        if (var25 < var28) {
                           continue label80;
                        }

                        var28 = (var27 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"2b5EqDm23j7xiNeYrTmC",1818503241>())
                           .length();
                        var25 = 0;
                  }

                  byte var45 = var25;
                  var25 += 8;
                  var31 = var27.substring(var45, var25)
                     .getBytes(
                        (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"JrRAq5bBFe00Lprp2OGk",1812887624>()
                     );
                  var33 = var29;
                  var42 = var26++;
                  var51 = (var31[0] & 255L) << 56
                     | (var31[1] & 255L) << 48
                     | (var31[2] & 255L) << 40
                     | (var31[3] & 255L) << 32
                     | (var31[4] & 255L) << 24
                     | (var31[5] & 255L) << 16
                     | (var31[6] & 255L) << 8
                     | var31[7] & 255L;
                  var60 = 0;
               }
            }
         }

         var63 = var10003;
         var10005 = var16;
         char var74 = var10003[var16];
         var10007 = 121;
         var10006 = var74;
         switch (var16 % 7) {
            case 0:
               var73 = 54;
               break;
            case 1:
               var73 = 2;
               break;
            case 2:
               var73 = 2;
               break;
            case 3:
               var73 = 105;
               break;
            case 4:
               var73 = 53;
               break;
            case 5:
               var73 = 70;
               break;
            default:
               var73 = 2;
         }
      }

      while (true) {
         var63[var10005] = (char)(var10006 ^ var10007 ^ var73);
         var16++;
         if (var53 == 0) {
            var63 = var10002;
            var10005 = var53;
            char var76 = var10002[var53];
            var10007 = var53;
            var10006 = var76;
            switch (var16 % 7) {
               case 0:
                  var73 = 54;
                  break;
               case 1:
                  var73 = 2;
                  break;
               case 2:
                  var73 = 2;
                  break;
               case 3:
                  var73 = 105;
                  break;
               case 4:
                  var73 = 53;
                  break;
               case 5:
                  var73 = 70;
                  break;
               default:
                  var73 = 2;
            }
         } else {
            if (var34 <= var16) {
               String var55 = new String(var10002).intern();
               int var36 = -1;
               a = var55;
               long var8 = 3952338071139292352L;
               long[] var14 = new long[5];
               int var11 = 0;
               String var12;
               int var13 = (var12 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"IEk75szpLjf0jXweuxdY",181801954>())
                  .length();
               byte var10 = 0;

               label46:
               while (true) {
                  var36 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var36, var10)
                     .getBytes(
                        (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"p1C55LdDrJuAxudJQOh8",2143776891>()
                     );
                  long[] var10000 = var14;
                  var36 = var11++;
                  long var49 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  byte var56 = -1;

                  while (true) {
                     long var67 = var49 ^ var8;
                     switch (var56) {
                        case 0:
                           var10000[var36] = var67;
                           if (var10 >= var13) {
                              b = var14;
                              c = new Integer[5];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 20206, 7500154103220888809L
                              );
                              long var0 = 6195998716555284151L;
                              long[] var6 = new long[3];
                              int var3 = 0;
                              String var4;
                              int var5 = (var4 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"ZQ48hjwWjsIDVKHSs1vo",1255628463>())
                                 .length();
                              byte var2 = 0;

                              do {
                                 int var40 = var2;
                                 var2 += 8;
                                 byte[] var7 = var4.substring(var40, var2)
                                    .getBytes(
                                       (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"NcBTzAra01Gz1RL13oAy",1077786735>()
                                    );
                                 var40 = var3++;
                                 long var68 = (
                                       (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L
                                    )
                                    ^ var0;
                                 byte var58 = -1;
                                 var6[var40] = var68;
                              } while (var2 < var5);

                              d = var6;
                              e = new Long[3];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"r">(
                                 b(27328, 336677767462969731L), 2287681288551593L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var36] = var67;
                           if (var10 < var13) {
                              continue label46;
                           }

                           var13 = (var12 = (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"2b5EqDm23j7xiNeYrTmC",1818503241>())
                              .length();
                           var10 = 0;
                     }

                     byte var39 = var10;
                     var10 += 8;
                     var15 = var12.substring(var39, var10)
                        .getBytes(
                           (String).m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq<"JrRAq5bBFe00Lprp2OGk",1812887624>()
                        );
                     var10000 = var14;
                     var36 = var11++;
                     var49 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var56 = 0;
                  }
               }
            }

            var63 = var10002;
            var10005 = var16;
            char var75 = var10002[var16];
            var10007 = var53;
            var10006 = var75;
            switch (var16 % 7) {
               case 0:
                  var73 = 54;
                  break;
               case 1:
                  var73 = 2;
                  break;
               case 2:
                  var73 = 2;
                  break;
               case 3:
                  var73 = 105;
                  break;
               case 4:
                  var73 = 53;
                  break;
               case 5:
                  var73 = 70;
                  break;
               default:
                  var73 = 2;
            }
         }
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 2883) & 32767;
      if (e[var3] == null) {
         e[var3] = d[var3] ^ var1;
      }

      return e[var3];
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
               var10 = b(492748406720923L);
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
               var21 = b(492748406720923L);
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
               var21 = b(492748406720923L);
            }
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
         if (var6 != 'H' && var6 != 219 && var6 != 'Y' && var6 != 228) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'Q') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'r') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'H') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 219) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'Y') {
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10757;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static void a() {
      f[0] = "\u0006\u0016T3\u000eZ\u0018\u001eN|i[\t\u0005C&O]";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "x\tp'\u0002bv\u00007/\u0005y;\u0001znRD]\t6\u0001\f\u007f{+m\u0019\\AV;j?\u0018HT\u0007+\f1;#\u0001h'Y>p[:\u0010\bhQ%&\u00032<|\r\u001a\u001b2tE]+\u001e\u0018bCT1r\nY,\u000b\u0010',?P.\u0006z_~e\\\t/]B]$0\u001c24b(?x\fnr\u001b\b:!";
      f[3] = ")2V\u000bDj7:LD)p/?E\t\u001ev,=";
      f[4] = "9l\u001c~9W7e[v>Lzd\u00167\u0006v\u0001qtw=l?pat\u0013\raZg~hy!L\u0006 \u0017S;PVg?}0_qJ\n\u0000&SeF\nu5<\u007fzcU7Z}g'\b5_\u0006k8},z{\u007f)b2l_J\u0019W,oVpdL3axd\u0019w1>\u007fV\u0006\u000e\u001aofT\u0007";
      f[5] = "NzCH2\rEuR\u0007O\u0015Vr[N";
      f[6] = "\u007f5G\u0019f\u001av;DP%\u0017n3MVo\u001cy(\u0004d\u007f\u0007u4Men\u0014x?X";
      f[7] = "%XN&p\n.W_i\u0011\u0004%\\[3";
      f[8] = "Nv3i;qGx0 x|_p9&2wHkp\".}Hi*.9p^7\u001a>8\u007f@p=\u00049s@x0#\u0013fN|.3?qCM'73";
      f[9] = "I\\6\u0017-q@R5^n|XZ<X$wOAu\\8}OC/P/pY\u001d\u0018V-sK]?j9p^R#|8}OC/P/p";
      f[10] = "^\u001e\u00162PS@\u0016\f}2OG\u000b";
      f[11] = "\"A\u0012z\u0013D<I\b5NE:E\u0005v\u0013b<R\u0001zP";
      f[12] = "u6D$\u001f}k>^kW}q4F,^f1\u0011G+R|v8\\";
      f[13] = "~\u0012\u00192\u0000?~\u0012\u000en\f0dY\u000ep\f%c(_-Zd";
      f[14] = "nji\u0012\n\u001fgdj[I\u0012\u007flc]\u0003\u0019hw*O\u0012\u0017j`wH\u000e\u001fc+WI\u0000\u0017hvpU\b\u001e~GqU\u000b\u0014hw";
      f[15] = "=7M}\u0016t#?W2[n95NnJd9\"\u0015_Wl':^hYc;3}iLt%3";
      f[16] = "hN6<0(fGq473+F<u8\u0016PYv\u0019>\u00161{-<\f)mCA6.5@Y]\u000b\u00101M\u0012\\\u001d0\u00105yj\u00040ts`.+?\u00116aHc\u001b\"1x(\u000b\u0011\u0001j|+\u00142\u000bPb|6\u0018\u0006W^hg\u000e/lei\"\u000b\bd\u0019z%4\u0013`\u0013` m6m\u001fi\u00194";
      f[17] = long.class;
      g[17] = "java/lang/Long";
      f[18] = int.class;
      g[18] = "java/lang/Integer";
      f[19] = "\u0016\u000e\u0001Q>\u0011c.\n^/^\u0002 \u0001U+\u0004v";
      f[20] = "=+vVg*=+a\nk%'`a\u0014k0 \u00110M<r";
      f[21] = "\u0001F*R?\\\u0001F=\u000e3S\u001b\r=\u00103F\u001c|kNg\u0005";
      f[22] = "UG\u0000t\u0013\u0016[NG|\u0014\r\u0016O\n=\u0011 J\u0017Ei(!\rPZaN\u0003p\u0011klJ\u0014Oh_z-<bO\u001eu?*rhD+6\u0015\rJdr)AhHLr\u0019\u0003uGWi\u000e\u0015Bi\u001cM0\u0018tmGLN\u0000ZU\u001d{-+{Mgs;OLk\u001e}\u00132p\u0015K/<\u0017j\u0017YK;";
      f[23] = "Y\u0015{:f.W\u001c<2a5\u001a\u001dqsKrBGd:z&e\u0002\u001d2K\nx\u001d\u0018-g(\u0005\u0011\u0018\u0004u9\u00014\u001d>w\u0000E@!\u0006Mse\u001f?>I\bc\b>n|*g f\u0001~-[\u0014l\u001cz2`\u00007cN\tE\u001e\u0016\u001de/W\u0014?9D\u0019p5\u0013%=3|\t4&Y\u000e\u00055\u0017fH";
      f[24] = "<e%GB\u000ff{\"{C\u001dxQ1\u000b_t:*8\u0002\u0018\u001d?}a\u001a#";
      f[25] = "nT+\buygM+\u001c\u000fs:N\u0015\u000e`},N5\u0012\u000f&/T/\u0002o'l\u00023c";
      f[26] = "{\u0018mBAApPb_*A'\u0010wIV/{\u0018mBAApPb_*C/\u0006b\u0010\u0016\u0010'\u0001~ \u0011]?\byN\u001a\u00150\u0015\u0012";
      f[27] = ";\u0003\bd\u007f\u0016`\u0000\u001bq\u0015\bm\u0012<dp\n\u0000U\brw\fn^@}jg";
      f[28] = "\u001a\u001d.\u0012\u0015\u001cB\u0006(\ns\u0014K\u001f.#\u000f\u0014G\u0010-xH\u001cY\u0014)\u0016CTV\tB";
      f[29] = "\"\u001d\u0011;>\u001cx\u0003\u0016\u00079\nm\u0013h;\"\u0001m\u000f\u0011ud\rco";
      f[30] = "0\u0004\u0010O,Pe\u0013\u0010ET@s\u0017\u001a]1;0\u001d\u001cQn\u0005u\rOHT";
      f[31] = "1\u0006z|:<t\u0016)e\u0000gg\u000e\u0011)n=7\u000e+u{csv.ikg4Hky8~\u000e";
      f[32] = "\u0005N x8I\u0001F(`D*^\u000e\u007fj|\u0006-\u001e\u000e&\u000eE(\u0018=g\"I\f\u0014\u0005U\u0002\u001d\u00151\u000f!>3\u0016\u0003*_#*/G*\"'K\u0005\"t!y0\u0014\u00103[\u0000\u0018P\u0014\"y\u001d&\u000f\u001f\u0010Yu\u0013.\u0014\b'6\r_\u0014\u0004`\u00167)\u0013\u0005x\u0015?3-v| 3=\u0002\u0003i>L\rD\u001d\u001b/OT\u0002\u007f++\u0005\u0017OOp<\u0006T\u001b\u007fj.\u0018\u0002\u007f";
      f[33] = "F\u0016\u0011Tz8\u001c\u000bMS\u00170\u0001\u0002\u0015Az[G\u0012\u001aMw\"\tT\u0016C\u0017e\u001b_\u0011Bk9A\u0015\u0018=";
      f[34] = "tf\u001b'd>d\"\u0018f\u0019#sg\fr\u0019gqq\u001dyk?jw\u0005\u001fr#h&\u0013/h1vpwpub#d\u000f\"'&d\u001d";
      f[35] = "-GXL\u0015^xPXFmTnCE^\u0011Rh.\u0000E\u0014\tsUZ[\u00135";
      f[36] = "F)H{\u00155MaGf~6\u0004&^}\u0005\u001a\u0012=Pc\u0013\u0010\u0014 Z\u0019E)\u00029\\wNa\r$7 C?\u0004`^%\u0014f\u001c[";
      f[37] = "i;f\u0004,\u00187k7\u0011S\u00145.;\u001b?&ihe@SN(9>Fm\u000b8j'|:\u001b7(j\u00052O2+[\u0015=\u0001>ij\f:\u000b7R";
      f[38] = "\u0005wSd(\u001cU)\u00059\u0014\u0004\u0005j_dx6T-\u0003<,aSd@a\u007f\u000fX,O|\u0014\f\u0015f^>q]\u0001jN\u0003";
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
               case 0 -> 8;
               case 1 -> 47;
               case 2 -> 30;
               case 3 -> 51;
               case 4 -> 5;
               case 5 -> 36;
               case 6 -> 63;
               case 7 -> 21;
               case 8 -> 45;
               case 9 -> 41;
               case 10 -> 58;
               case 11 -> 18;
               case 12 -> 15;
               case 13 -> 34;
               case 14 -> 29;
               case 15 -> 55;
               case 16 -> 2;
               case 17 -> 46;
               case 18 -> 44;
               case 19 -> 4;
               case 20 -> 61;
               case 21 -> 35;
               case 22 -> 28;
               case 23 -> 33;
               case 24 -> 27;
               case 25 -> 40;
               case 26 -> 19;
               case 27 -> 52;
               case 28 -> 3;
               case 29 -> 31;
               case 30 -> 25;
               case 31 -> 56;
               case 32 -> 20;
               case 33 -> 24;
               case 34 -> 32;
               case 35 -> 49;
               case 36 -> 10;
               case 37 -> 11;
               case 38 -> 7;
               case 39 -> 0;
               case 40 -> 12;
               case 41 -> 48;
               case 42 -> 39;
               case 43 -> 50;
               case 44 -> 17;
               case 45 -> 26;
               case 46 -> 22;
               case 47 -> 62;
               case 48 -> 53;
               case 49 -> 59;
               case 50 -> 9;
               case 51 -> 38;
               case 52 -> 42;
               case 53 -> 16;
               case 54 -> 13;
               case 55 -> 60;
               case 56 -> 43;
               case 57 -> 54;
               case 58 -> 6;
               case 59 -> 57;
               case 60 -> 1;
               case 61 -> 23;
               case 62 -> 14;
               default -> 37;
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G parse(StringReader var1, int var2) {
      String var3 = a<"Q">(var1, 2039780098038045L);
      Iterator var4 = a<"Q">(
         (List)a<"Q">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
            1798617887248687L
         ),
         2531061734638946L
      );

      while (a<"Q">(var4, 1738238171635342L)) {
         D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G var5 = (D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G)a<"Q">(
            var4, 2051728183574939L
         );

         try {
            if (a<"Q">(a<"Q">(var5, 1967475980411156L), var3, 2578873907861517L)) {
               return var5;
            }
         } catch (InvalidIdentifierException var6) {
            throw a(var6);
         }
      }

      throw a<"Q">(
         new DynamicCommandExceptionType(var0 -> a<"r">(a<"r">(a, new Object[]{var0}, 1885452884662712L), 2695257471144819L)), var3, 2379963289640818L
      );
   }

   public static String m$$HXtHfj00zmnWg9S0m7DAyrX5UdkWZVY5tRemRibrqEBUwdbOj1wBdcKZJqGyXGUVhYqcEZxZj9NszkMfo04gOkOKZxL7WVITq(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{93, -94, -101, -42, 95, -114, 111, 74, -26, 6, 14, -89, -111};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"r">(
         a<"Q">(
            a<"Q">(
               (List)a<"Q">(
                  92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
                  1798617887248687L
               ),
               2152540267021923L
            ),
            VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW::getName,
            2239607845031841L
         ),
         var2,
         2633774573829013L
      );
   }
}
