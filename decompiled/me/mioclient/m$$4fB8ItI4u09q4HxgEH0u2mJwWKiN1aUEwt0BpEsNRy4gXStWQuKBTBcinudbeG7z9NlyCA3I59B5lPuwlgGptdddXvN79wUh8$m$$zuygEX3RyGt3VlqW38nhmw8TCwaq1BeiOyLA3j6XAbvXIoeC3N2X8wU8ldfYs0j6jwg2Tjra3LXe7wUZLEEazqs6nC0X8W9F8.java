package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.InvalidIdentifierException;

public class m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
   implements AfterInit {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final long[] d;
   public static final Long[] e;
   public static final Object[] f = new Object[30];
   public static final String[] g = new String[30];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"qKqDQ1h8oSLPqB1JNIzB",888208728>()
         .toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var63 = 123;
      char[] var10002 = var10003;
      int var38 = var10004;
      char[] var75;
      byte var87;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var75 = var10003;
         var10005 = var16;
         char var10008 = var10003[var16];
         var10007 = 123;
         var10006 = var10008;
         switch (var16 % 7) {
            case 0:
               var87 = 93;
               break;
            case 1:
               var87 = 18;
               break;
            case 2:
               var87 = 47;
               break;
            case 3:
               var87 = 21;
               break;
            case 4:
               var87 = 103;
               break;
            case 5:
               var87 = 92;
               break;
            default:
               var87 = 38;
         }
      } else {
         var63 = 123;
         var38 = var10004;
         if (var10004 <= var16) {
            String var70 = new String(var10003).intern();
            int var47 = -1;
            a = var70;
            long var26 = 6890785418310216780L;
            long[] var31 = new long[9];
            int var28 = 0;
            String var29;
            int var30 = (var29 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"1izNtn0t1QtutypYUJlD",724542569>())
               .length();
            byte var27 = 0;

            label89:
            while (true) {
               var47 = var27;
               var27 += 8;
               byte[] var33 = var29.substring(var47, var27)
                  .getBytes(
                     (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"5lRh3w2OmgksR06HkkKz",1499715430>()
                  );
               long[] var36 = var31;
               var47 = var28++;
               long var59 = (var33[0] & 255L) << 56
                  | (var33[1] & 255L) << 48
                  | (var33[2] & 255L) << 40
                  | (var33[3] & 255L) << 32
                  | (var33[4] & 255L) << 24
                  | (var33[5] & 255L) << 16
                  | (var33[6] & 255L) << 8
                  | var33[7] & 255L;
               byte var71 = -1;

               while (true) {
                  long var83 = var59 ^ var26;
                  switch (var71) {
                     case 0:
                        var36[var47] = var83;
                        if (var27 >= var30) {
                           b = var31;
                           c = new Integer[9];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              9197, 6379775003226814171L
                           );
                           long var17 = 8112242038149909131L;
                           long[] var22 = new long[7];
                           int var19 = 0;
                           String var20;
                           int var21 = (var20 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"o8FOjTrupeqbt7wAyJ4R",1826724614>())
                              .length();
                           byte var18 = 0;

                           label102:
                           while (true) {
                              int var51 = var18;
                              var18 += 8;
                              byte[] var24 = var20.substring(var51, var18)
                                 .getBytes(
                                    (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"beWjOE568My4tlILpWLq",174663102>()
                                 );
                              var36 = var22;
                              var51 = var19++;
                              long var61 = (var24[0] & 255L) << 56
                                 | (var24[1] & 255L) << 48
                                 | (var24[2] & 255L) << 40
                                 | (var24[3] & 255L) << 32
                                 | (var24[4] & 255L) << 24
                                 | (var24[5] & 255L) << 16
                                 | (var24[6] & 255L) << 8
                                 | var24[7] & 255L;
                              byte var73 = -1;

                              while (true) {
                                 long var85 = var61 ^ var17;
                                 switch (var73) {
                                    case 0:
                                       var36[var51] = var85;
                                       if (var18 >= var21) {
                                          d = var22;
                                          e = new Long[7];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ô">(
                                             b(21179, 445778977686637798L), 1562704899061507L
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var36[var51] = var85;
                                       if (var18 < var21) {
                                          continue label102;
                                       }

                                       var21 = (var20 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"NerkJx1ICti89UJcuhlM",540676577>())
                                          .length();
                                       var18 = 0;
                                 }

                                 byte var53 = var18;
                                 var18 += 8;
                                 var24 = var20.substring(var53, var18)
                                    .getBytes(
                                       (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"GvFf2hIGWZHziGGzZ7TN",490459539>()
                                    );
                                 var36 = var22;
                                 var51 = var19++;
                                 var61 = (var24[0] & 255L) << 56
                                    | (var24[1] & 255L) << 48
                                    | (var24[2] & 255L) << 40
                                    | (var24[3] & 255L) << 32
                                    | (var24[4] & 255L) << 24
                                    | (var24[5] & 255L) << 16
                                    | (var24[6] & 255L) << 8
                                    | var24[7] & 255L;
                                 var73 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var36[var47] = var83;
                        if (var27 < var30) {
                           continue label89;
                        }

                        var30 = (var29 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"YBKDKvbp2NZquCaB25tJ",776892640>())
                           .length();
                        var27 = 0;
                  }

                  byte var50 = var27;
                  var27 += 8;
                  var33 = var29.substring(var50, var27)
                     .getBytes(
                        (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"dI6YC7riUy8WA0K9mhfJ",447424251>()
                     );
                  var36 = var31;
                  var47 = var28++;
                  var59 = (var33[0] & 255L) << 56
                     | (var33[1] & 255L) << 48
                     | (var33[2] & 255L) << 40
                     | (var33[3] & 255L) << 32
                     | (var33[4] & 255L) << 24
                     | (var33[5] & 255L) << 16
                     | (var33[6] & 255L) << 8
                     | var33[7] & 255L;
                  var71 = 0;
               }
            }
         }

         var75 = var10003;
         var10005 = var16;
         char var88 = var10003[var16];
         var10007 = 123;
         var10006 = var88;
         switch (var16 % 7) {
            case 0:
               var87 = 93;
               break;
            case 1:
               var87 = 18;
               break;
            case 2:
               var87 = 47;
               break;
            case 3:
               var87 = 21;
               break;
            case 4:
               var87 = 103;
               break;
            case 5:
               var87 = 92;
               break;
            default:
               var87 = 38;
         }
      }

      while (true) {
         var75[var10005] = (char)(var10006 ^ var10007 ^ var87);
         var16++;
         if (var63 == 0) {
            var75 = var10002;
            var10005 = var63;
            char var90 = var10002[var63];
            var10007 = var63;
            var10006 = var90;
            switch (var16 % 7) {
               case 0:
                  var87 = 93;
                  break;
               case 1:
                  var87 = 18;
                  break;
               case 2:
                  var87 = 47;
                  break;
               case 3:
                  var87 = 21;
                  break;
               case 4:
                  var87 = 103;
                  break;
               case 5:
                  var87 = 92;
                  break;
               default:
                  var87 = 38;
            }
         } else {
            if (var38 <= var16) {
               String var65 = new String(var10002).intern();
               int var40 = -1;
               a = var65;
               long var8 = 6890785418310216780L;
               long[] var14 = new long[9];
               int var11 = 0;
               String var12;
               int var13 = (var12 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"1izNtn0t1QtutypYUJlD",724542569>())
                  .length();
               byte var10 = 0;

               label55:
               while (true) {
                  var40 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var40, var10)
                     .getBytes(
                        (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"5lRh3w2OmgksR06HkkKz",1499715430>()
                     );
                  long[] var10000 = var14;
                  var40 = var11++;
                  long var55 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  byte var66 = -1;

                  while (true) {
                     long var79 = var55 ^ var8;
                     switch (var66) {
                        case 0:
                           var10000[var40] = var79;
                           if (var10 >= var13) {
                              b = var14;
                              c = new Integer[9];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 9197, 6379775003226814171L
                              );
                              long var0 = 8112242038149909131L;
                              long[] var6 = new long[7];
                              int var3 = 0;
                              String var4;
                              int var5 = (var4 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"o8FOjTrupeqbt7wAyJ4R",1826724614>())
                                 .length();
                              byte var2 = 0;

                              label45:
                              while (true) {
                                 int var44 = var2;
                                 var2 += 8;
                                 byte[] var7 = var4.substring(var44, var2)
                                    .getBytes(
                                       (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"beWjOE568My4tlILpWLq",174663102>()
                                    );
                                 var10000 = var6;
                                 var44 = var3++;
                                 long var57 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 byte var68 = -1;

                                 while (true) {
                                    long var81 = var57 ^ var0;
                                    switch (var68) {
                                       case 0:
                                          var10000[var44] = var81;
                                          if (var2 >= var5) {
                                             d = var6;
                                             e = new Long[7];
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ô">(
                                                b(21179, 445778977686637798L), 1562704899061507L
                                             );
                                             return;
                                          }
                                          break;
                                       default:
                                          var10000[var44] = var81;
                                          if (var2 < var5) {
                                             continue label45;
                                          }

                                          var5 = (var4 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"NerkJx1ICti89UJcuhlM",540676577>())
                                             .length();
                                          var2 = 0;
                                    }

                                    byte var46 = var2;
                                    var2 += 8;
                                    var7 = var4.substring(var46, var2)
                                       .getBytes(
                                          (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"GvFf2hIGWZHziGGzZ7TN",490459539>()
                                       );
                                    var10000 = var6;
                                    var44 = var3++;
                                    var57 = (var7[0] & 255L) << 56
                                       | (var7[1] & 255L) << 48
                                       | (var7[2] & 255L) << 40
                                       | (var7[3] & 255L) << 32
                                       | (var7[4] & 255L) << 24
                                       | (var7[5] & 255L) << 16
                                       | (var7[6] & 255L) << 8
                                       | var7[7] & 255L;
                                    var68 = 0;
                                 }
                              }
                           }
                           break;
                        default:
                           var10000[var40] = var79;
                           if (var10 < var13) {
                              continue label55;
                           }

                           var13 = (var12 = (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"YBKDKvbp2NZquCaB25tJ",776892640>())
                              .length();
                           var10 = 0;
                     }

                     byte var43 = var10;
                     var10 += 8;
                     var15 = var12.substring(var43, var10)
                        .getBytes(
                           (String).m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP<"dI6YC7riUy8WA0K9mhfJ",447424251>()
                        );
                     var10000 = var14;
                     var40 = var11++;
                     var55 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var66 = 0;
                  }
               }
            }

            var75 = var10002;
            var10005 = var16;
            char var89 = var10002[var16];
            var10007 = var63;
            var10006 = var89;
            switch (var16 % 7) {
               case 0:
                  var87 = 93;
                  break;
               case 1:
                  var87 = 18;
                  break;
               case 2:
                  var87 = 47;
                  break;
               case 3:
                  var87 = 21;
                  break;
               case 4:
                  var87 = 103;
                  break;
               case 5:
                  var87 = 92;
                  break;
               default:
                  var87 = 38;
            }
         }
      }
   }

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7768) & 32767;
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
               var10 = b(885092764434709L);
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
               var21 = b(885092764434709L);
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
               var21 = b(885092764434709L);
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
            "me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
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
         if (var6 != 'D' && var6 != 'O' && var6 != 220 && var6 != 192) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 205) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 212) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'D') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'O') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 220) {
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5427;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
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
               case 0 -> 50;
               case 1 -> 28;
               case 2 -> 7;
               case 3 -> 16;
               case 4 -> 57;
               case 5 -> 19;
               case 6 -> 8;
               case 7 -> 4;
               case 8 -> 20;
               case 9 -> 56;
               case 10 -> 33;
               case 11 -> 27;
               case 12 -> 62;
               case 13 -> 42;
               case 14 -> 61;
               case 15 -> 26;
               case 16 -> 38;
               case 17 -> 5;
               case 18 -> 48;
               case 19 -> 39;
               case 20 -> 11;
               case 21 -> 32;
               case 22 -> 47;
               case 23 -> 55;
               case 24 -> 53;
               case 25 -> 46;
               case 26 -> 35;
               case 27 -> 45;
               case 28 -> 41;
               case 29 -> 2;
               case 30 -> 15;
               case 31 -> 37;
               case 32 -> 25;
               case 33 -> 24;
               case 34 -> 1;
               case 35 -> 63;
               case 36 -> 13;
               case 37 -> 14;
               case 38 -> 30;
               case 39 -> 31;
               case 40 -> 12;
               case 41 -> 10;
               case 42 -> 17;
               case 43 -> 40;
               case 44 -> 60;
               case 45 -> 21;
               case 46 -> 58;
               case 47 -> 43;
               case 48 -> 29;
               case 49 -> 54;
               case 50 -> 18;
               case 51 -> 22;
               case 52 -> 0;
               case 53 -> 51;
               case 54 -> 44;
               case 55 -> 9;
               case 56 -> 49;
               case 57 -> 52;
               case 58 -> 3;
               case 59 -> 59;
               case 60 -> 34;
               case 61 -> 6;
               case 62 -> 36;
               default -> 23;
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
      f[0] = "R}0\u001foe\\tw\u0017h~\u0011u:V\\eJqK4mr\u000e`f\u0014vH|nK%N>p|F\u00105{E)(\u001dankUZ\u0016k9\u000brL\u0016JEWj|&UreBj\u0017gNom/:~<\tBK\u0007|o{iU0Ap]LN\nO8qY}\u0000kp\tQS4W}nl\u007f5K";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "[)\u0006wi\"[)\u0011+e-Ab\u00115e8F\u0013Am6";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = ",*Df\u0017^'%U)z^'8A";
      f[5] = "&\u0019\u001a\u000f=:-\u0016\u000b@@\">\u0011\u0002\t";
      f[6] = "\u000b$`0oH\u000b$wlcG\u0011owrcR\u0016\u001e'/2";
      f[7] = "=~\u001b\u000f!C1i\u0006B*A}}\u000eC5K05\u000eQ.\f0w\u0006D)V}h\fS\"G=5\u0019\u0010iq0i\nD)Q";
      f[8] = "7_\u0012\u0005\u0010`7_\u0005Y\u001co-\u0014\u0005G\u001cz*eR\u0018J";
      f[9] = "KH\u0015\u00027fU@\u000fMUzR]";
      f[10] = "&#`DV/8+z\u000b\u001e/\"!bL\u00174b\u0001yK\u000b/!'d";
      f[11] = int.class;
      g[11] = "java/lang/Integer";
      f[12] = "\rrpld1\u0006}a#\u0005?\rvey";
      f[13] = "V?\r[\u007fHV?\u001a\u0007sGLt\u001a\u0019sRK\u0005K@$\u0010";
      f[14] = "\u0011W{X>\u0012\u0011Wl\u00042\u001d\u000b\u001cl\u001a2\b\fm:DfK";
      f[15] = "x\u000eB4aQv\u0007\u0005<fJ;\u0006H}io@\u0019\u0002\u0011oo!;Y4]P}\u00035>\u007fLP\u0019)\u0003AH]R(\u0015ai%9\u001e\fa\rc Z#nh&!<kJ[!8\\\u0003@xz<_\u001ccr@\"\b>I\u007fG\u001e\u001co_V|%\u001d*ZqtY\u000e-ejpS\u0014(<O}_\u001d\u0011e";
      f[16] = long.class;
      g[16] = "java/lang/Long";
      f[17] = "\f\u0014\u0010.%n\u001fZ\u001aW>j1C\r8;|\u0001$[o8vSZ]la!m";
      f[18] = "PB\u0012\raDT\u0006\u0005^\u000e@\u0007\u0004\u001d\u0003brSH@T\u000e\u001cR\u001f\u001aZp\u001aQFMd4E\u000eI\u0016\u000bm\u0018\u0013\u001c}";
      f[19] = "55m9 \u007fi2g2@sb5\u0005 +\u007ff&0\u000f)ybIf9&alw<&;-\u000f";
      f[20] = "f\u0002'\u0010\u0015(bF0Cz,1D(\u001e\u0016\u001ee\buCzr,^5\u001aD(3Cyy@)8\t#\u0016\u0019t%\\H";
      f[21] = "ED\u001f\\\u001c\u000bBQG\u0001s\u0002\u0014VE\u0004\u001f0@\u0017\u0018Zs[\u0017\u0010\u001a\f\u001f\\\u0002HGc";
      f[22] = "\boE'\u0019s\u001e#L?'\u0012PcL.\u001f>#s=bm}&u\u000e#Aq\u0002y6\u0011a%\u001b\\<e]\u000b\u0018n\u0019\u001b@\u0012!*\u0019fDs\u000bOGe\u001a\b\u001a}\u0000\u001fc ^y\u0011=~\u001e\u0001r#\u001d\u0016+ y;cU5Qy7$u\u000f'~6<v\u0007=@E8C\u000b3o0-]t\u0003)._M6\u001d-A/C0\u0000o|`\\uPv\u00100M-\u001f\u0012";
      f[23] = "g\rc2Mr=\u0012~~.7 \u0014\u007f3U\u0013=\u0001eO\u0015<:\u0000fqO#'L\u0005v\u0016+;C{p\u0015rl}";
      f[24] = "_ B*oz[dUy\u0000~\bfM$lL_'\u0016}=\u001b\\\"J$>eZ!\u0013s\u0000!\u0005~\u001c(oxXcIC";
      f[25] = "[\u0004k2\u001ew^\u001be`u}\u000b\u0016P-\tn\u0001\faPHb\r\u0016v6I}\u001e\u0012\u001an\u0016r\u0007\bc,Hk\u0007j";
      f[26] = "0~#L\u0011\u00124:4\u001f~\u0016g8,B\u0012$3tr\u001e~L6>,ZO\u0015:.6%D\u0013nu'J\u001dNs L";
      f[27] = "ZP^Y)3^\u0014I\nF7\r\u0016QW*\u0005YZ\u0001\bFm\u001bS\u0000T*=\n\u000bO0|2\u0004[Z_%o\u0019\u000e1";
      f[28] = "G \u0003qiZ\u0005~\u001aq\u000bJ\u0015/c sZ\u001c{XqzJ\u0015CZ(lDG=\\+5\u0013y";
      f[29] = "f)\b:ekl(\u0012+\u0007w:o\u000b!kEk(Wy?\u0012lc\r;d,6|\u0010w\u0007{;/U*8j*+UF";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static String m$$XL25pvG2ZfcIstlAoE0VCQDpgHltu7D2wJkFuSbSaqp7CjQgLEtkzXZI2Cyo6BP4UW0FpZrV6PT3GRO8HLhwuex2i61we6fZP(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])m$$c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-44, 56, 79, 90, 76, 82, -79, 11, -43, -78, 77, -57, 12};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void afterInit(MinecraftClient param1, Screen param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO Lme/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
      // 003: ldc2_w 1261843125089064
      // 006: invokedynamic Í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b: ifne 017
      // 00e: aconst_null
      // 00f: putstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 012: return
      // 013: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 016: athrow
      // 017: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$JJ9h98FlsJMrwRJSZJmQNNUQnNGG7LkLK4a4VIIco5oh0WPqa7hnsENYfLCTkMeH1CKuQltRajqUVYEwRjcam3XLwuKLuheYW Z
      // 01a: ifeq 043
      // 01d: aload 2
      // 01e: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 021: ldc2_w 1387685715313103
      // 024: invokedynamic Í (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a Ljava/lang/String;
      // 02c: ldc2_w 1644878374955376
      // 02f: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ifeq 043
      // 037: goto 03e
      // 03a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 03d: athrow
      // 03e: return
      // 03f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 042: athrow
      // 043: aload 2
      // 044: instanceof net/minecraft/client/gui/screen/ingame/GenericContainerScreen
      // 047: ifne 066
      // 04a: aload 2
      // 04b: instanceof net/minecraft/client/gui/screen/ingame/ShulkerBoxScreen
      // 04e: ifne 066
      // 051: goto 058
      // 054: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 057: athrow
      // 058: aload 2
      // 059: instanceof net/minecraft/client/gui/screen/ingame/HopperScreen
      // 05c: ifeq 31d
      // 05f: goto 066
      // 062: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 065: athrow
      // 066: ldc2_w 1538879366332145
      // 069: invokedynamic Ô (J)Lnet/minecraft/client/MinecraftClient; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 5
      // 070: aload 2
      // 071: checkcast net/minecraft/client/gui/screen/ingame/HandledScreen
      // 074: astore 6
      // 076: aload 6
      // 078: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 07b: astore 7
      // 07d: new net/minecraft/client/gui/widget/TextFieldWidget
      // 080: dup
      // 081: aload 5
      // 083: getfield net/minecraft/client/MinecraftClient.field_1772 Lnet/minecraft/client/font/TextRenderer;
      // 086: aload 7
      // 088: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getX ()I 1
      // 08d: sipush 19825
      // 090: ldc2_w 8081014482744137795
      // 093: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 096: sipush 28716
      // 099: ldc2_w 5142640367318492440
      // 09c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 09f: iushr
      // 0a0: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a3: sipush 26133
      // 0a6: ldc2_w 6082721465174913829
      // 0a9: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0ac: iand
      // 0ad: ixor
      // 0ae: sipush 15718
      // 0b1: ldc2_w 5228281446107392083
      // 0b4: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0b7: iand
      // 0b8: bipush -1
      // 0b9: ixor
      // 0ba: bipush 1
      // 0bb: iadd
      // 0bc: sipush 15718
      // 0bf: ldc2_w 5228281446107392083
      // 0c2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0c5: iand
      // 0c6: sipush 7447
      // 0c9: ldc2_w 9130878833924212774
      // 0cc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0cf: ishl
      // 0d0: sipush 6825
      // 0d3: ldc2_w 8333768679901269918
      // 0d6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0d9: sipush 15718
      // 0dc: ldc2_w 5228281446107392083
      // 0df: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0e2: iand
      // 0e3: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e6: sipush 7447
      // 0e9: ldc2_w 9130878833924212774
      // 0ec: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0ef: iushr
      // 0f0: sipush 15718
      // 0f3: ldc2_w 5228281446107392083
      // 0f6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 0f9: iand
      // 0fa: ixor
      // 0fb: sipush 15718
      // 0fe: ldc2_w 5228281446107392083
      // 101: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 104: iand
      // 105: ior
      // 106: iadd
      // 107: aload 7
      // 109: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getY ()I 1
      // 10e: sipush 21015
      // 111: ldc2_w 5654303617907706955
      // 114: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 117: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: sipush 7447
      // 11d: ldc2_w 9130878833924212774
      // 120: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 123: iushr
      // 124: sipush 15718
      // 127: ldc2_w 5228281446107392083
      // 12a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 12d: iand
      // 12e: i2l
      // 12f: lsub
      // 130: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 133: sipush 15718
      // 136: ldc2_w 5228281446107392083
      // 139: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 13c: iand
      // 13d: i2l
      // 13e: lsub
      // 13f: l2i
      // 140: sipush 15718
      // 143: ldc2_w 5228281446107392083
      // 146: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 149: iand
      // 14a: sipush 7447
      // 14d: ldc2_w 9130878833924212774
      // 150: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 153: ishl
      // 154: sipush 4919
      // 157: ldc2_w 2183312434402266478
      // 15a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 15d: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 160: sipush 7447
      // 163: ldc2_w 9130878833924212774
      // 166: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 169: iushr
      // 16a: sipush 15718
      // 16d: ldc2_w 5228281446107392083
      // 170: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 173: iand
      // 174: i2l
      // 175: lsub
      // 176: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 179: sipush 15718
      // 17c: ldc2_w 5228281446107392083
      // 17f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 182: iand
      // 183: i2l
      // 184: ladd
      // 185: l2i
      // 186: sipush 15718
      // 189: ldc2_w 5228281446107392083
      // 18c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 18f: iand
      // 190: ior
      // 191: iadd
      // 192: sipush 32354
      // 195: ldc2_w 1816066710211518522
      // 198: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 19b: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19e: sipush 15718
      // 1a1: ldc2_w 5228281446107392083
      // 1a4: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1a7: iand
      // 1a8: i2l
      // 1a9: lsub
      // 1aa: l2i
      // 1ab: sipush 15718
      // 1ae: ldc2_w 5228281446107392083
      // 1b1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1b4: iand
      // 1b5: sipush 7447
      // 1b8: ldc2_w 9130878833924212774
      // 1bb: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1be: ishl
      // 1bf: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c2: sipush 7447
      // 1c5: ldc2_w 9130878833924212774
      // 1c8: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1cb: iushr
      // 1cc: sipush 15718
      // 1cf: ldc2_w 5228281446107392083
      // 1d2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1d5: iand
      // 1d6: i2l
      // 1d7: sipush 22991
      // 1da: ldc2_w 7653774443716102033
      // 1dd: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 1e0: lsub
      // 1e1: l2i
      // 1e2: sipush 15718
      // 1e5: ldc2_w 5228281446107392083
      // 1e8: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1eb: iand
      // 1ec: ior
      // 1ed: sipush 19152
      // 1f0: ldc2_w 6961812839849058283
      // 1f3: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1f6: sipush 7447
      // 1f9: ldc2_w 9130878833924212774
      // 1fc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 1ff: iushr
      // 200: sipush 15718
      // 203: ldc2_w 5228281446107392083
      // 206: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 209: iand
      // 20a: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20d: sipush 7447
      // 210: ldc2_w 9130878833924212774
      // 213: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 216: iushr
      // 217: sipush 15718
      // 21a: ldc2_w 5228281446107392083
      // 21d: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 220: iand
      // 221: ixor
      // 222: sipush 7447
      // 225: ldc2_w 9130878833924212774
      // 228: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 22b: ishl
      // 22c: sipush 32335
      // 22f: ldc2_w 1616113067067140988
      // 232: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 235: sipush 15718
      // 238: ldc2_w 5228281446107392083
      // 23b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 23e: iand
      // 23f: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 242: sipush 15718
      // 245: ldc2_w 5228281446107392083
      // 248: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 24b: iand
      // 24c: isub
      // 24d: sipush 15718
      // 250: ldc2_w 5228281446107392083
      // 253: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 256: iand
      // 257: ior
      // 258: ldc_w ""
      // 25b: ldc2_w 2040882848930496
      // 25e: invokedynamic Ô (Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: invokespecial net/minecraft/client/gui/widget/TextFieldWidget.<init> (Lnet/minecraft/client/font/TextRenderer;IIIILnet/minecraft/text/Text;)V
      // 266: putstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 269: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 26c: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.text Ljava/lang/String;
      // 26f: ldc2_w 1407607588311667
      // 272: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 27a: bipush 0
      // 27b: ldc2_w 1755073021038893
      // 27e: invokedynamic Í (Ljava/lang/Object;ZJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 286: sipush 28186
      // 289: ldc2_w 5227174647020744768
      // 28c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 28f: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 292: sipush 15718
      // 295: ldc2_w 5228281446107392083
      // 298: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 29b: iand
      // 29c: i2l
      // 29d: lsub
      // 29e: l2i
      // 29f: sipush 15718
      // 2a2: ldc2_w 5228281446107392083
      // 2a5: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 2a8: iand
      // 2a9: sipush 7447
      // 2ac: ldc2_w 9130878833924212774
      // 2af: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 2b2: ishl
      // 2b3: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b6: sipush 7447
      // 2b9: ldc2_w 9130878833924212774
      // 2bc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 2bf: iushr
      // 2c0: sipush 15718
      // 2c3: ldc2_w 5228281446107392083
      // 2c6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 2c9: iand
      // 2ca: i2l
      // 2cb: sipush 21764
      // 2ce: ldc2_w 3881705162756148063
      // 2d1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.b (IJ)J
      // 2d4: lsub
      // 2d5: l2i
      // 2d6: sipush 15718
      // 2d9: ldc2_w 5228281446107392083
      // 2dc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (IJ)I
      // 2df: iand
      // 2e0: ior
      // 2e1: ldc2_w 1940506720010510
      // 2e4: invokedynamic Í (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 2ec: bipush 0
      // 2ed: ldc2_w 1314569513290686
      // 2f0: invokedynamic Í (Ljava/lang/Object;ZJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 2f8: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.lambda$afterInit$0 (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 2fd: ldc2_w 1845017832004282
      // 300: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: aload 2
      // 306: ldc2_w 1795611890506063
      // 309: invokedynamic Ô (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 311: ldc2_w 2014952794509900
      // 314: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: pop
      // 31a: goto 321
      // 31d: aconst_null
      // 31e: putstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 321: return
   }
}
