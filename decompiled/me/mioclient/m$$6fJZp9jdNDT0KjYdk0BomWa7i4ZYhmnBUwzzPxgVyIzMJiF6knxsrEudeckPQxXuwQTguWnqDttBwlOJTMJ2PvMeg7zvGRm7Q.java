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
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..hn7VeD1Knn6e2RiKjgdLVBztu5wgfP99ezY6n4TYcWiKneUTVX6Rdp5axip4P1KaAQjlUUWQAcQ59bAHu0iUOEUPCG1kYWzl0;
import net.minecraft.util.InvalidIdentifierException;

public class m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q implements ArgumentType {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final long[] d;
   public static final Long[] e;
   public static final Object[] f = new Object[32];
   public static final String[] g = new String[32];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"DgzQA4WsxYdhIQOjMzDD",300985660>()
         .toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var53 = 55;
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
         var10007 = 55;
         var10006 = var10008;
         switch (var16 % 7) {
            case 0:
               var73 = 61;
               break;
            case 1:
               var73 = 106;
               break;
            case 2:
               var73 = 25;
               break;
            case 3:
               var73 = 127;
               break;
            case 4:
               var73 = 81;
               break;
            case 5:
               var73 = 79;
               break;
            default:
               var73 = 50;
         }
      } else {
         var53 = 55;
         var34 = var10004;
         if (var10004 <= var16) {
            String var59 = new String(var10003).intern();
            int var42 = -1;
            a = var59;
            long var24 = 6415414615863629034L;
            long[] var29 = new long[21];
            int var26 = 0;
            String var27;
            int var28 = (var27 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"G0I4DDsvhs1j9LTRWJH2",351084353>())
               .length();
            byte var25 = 0;

            label80:
            while (true) {
               var42 = var25;
               var25 += 8;
               byte[] var31 = var27.substring(var42, var25)
                  .getBytes(
                     (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"ArJdEoiWSxeASDeYVnRd",1912078583>()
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
                           c = new Integer[21];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              14270, 6563886678260668810L
                           );
                           long var17 = 4730771813237251249L;
                           long[] var22 = new long[3];
                           int var19 = 0;
                           String var20;
                           int var21 = (var20 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"aOXtbNvPdzSePisJWA8E",1075427340>())
                              .length();
                           byte var18 = 0;

                           do {
                              int var46 = var18;
                              var18 += 8;
                              byte[] var23 = var20.substring(var46, var18)
                                 .getBytes(
                                    (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"KQYg2CWsJwn0JvSkZK5Y",1333801004>()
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
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"À">(
                              b(7559, 917974354849098563L), 1846817921008443L
                           );
                           return;
                        }
                        break;
                     default:
                        var33[var42] = var70;
                        if (var25 < var28) {
                           continue label80;
                        }

                        var28 = (var27 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"ookQynn7ScYRgAGesIcB",2034511907>())
                           .length();
                        var25 = 0;
                  }

                  byte var45 = var25;
                  var25 += 8;
                  var31 = var27.substring(var45, var25)
                     .getBytes(
                        (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"pKQCC5I2wr7MSMByBcAz",2136200805>()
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
         var10007 = 55;
         var10006 = var74;
         switch (var16 % 7) {
            case 0:
               var73 = 61;
               break;
            case 1:
               var73 = 106;
               break;
            case 2:
               var73 = 25;
               break;
            case 3:
               var73 = 127;
               break;
            case 4:
               var73 = 81;
               break;
            case 5:
               var73 = 79;
               break;
            default:
               var73 = 50;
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
                  var73 = 61;
                  break;
               case 1:
                  var73 = 106;
                  break;
               case 2:
                  var73 = 25;
                  break;
               case 3:
                  var73 = 127;
                  break;
               case 4:
                  var73 = 81;
                  break;
               case 5:
                  var73 = 79;
                  break;
               default:
                  var73 = 50;
            }
         } else {
            if (var34 <= var16) {
               String var55 = new String(var10002).intern();
               int var36 = -1;
               a = var55;
               long var8 = 6415414615863629034L;
               long[] var14 = new long[21];
               int var11 = 0;
               String var12;
               int var13 = (var12 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"G0I4DDsvhs1j9LTRWJH2",351084353>())
                  .length();
               byte var10 = 0;

               label46:
               while (true) {
                  var36 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var36, var10)
                     .getBytes(
                        (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"ArJdEoiWSxeASDeYVnRd",1912078583>()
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
                              c = new Integer[21];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 14270, 6563886678260668810L
                              );
                              long var0 = 4730771813237251249L;
                              long[] var6 = new long[3];
                              int var3 = 0;
                              String var4;
                              int var5 = (var4 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"aOXtbNvPdzSePisJWA8E",1075427340>())
                                 .length();
                              byte var2 = 0;

                              do {
                                 int var40 = var2;
                                 var2 += 8;
                                 byte[] var7 = var4.substring(var40, var2)
                                    .getBytes(
                                       (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"KQYg2CWsJwn0JvSkZK5Y",1333801004>()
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
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"À">(
                                 b(7559, 917974354849098563L), 1846817921008443L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var36] = var67;
                           if (var10 < var13) {
                              continue label46;
                           }

                           var13 = (var12 = (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"ookQynn7ScYRgAGesIcB",2034511907>())
                              .length();
                           var10 = 0;
                     }

                     byte var39 = var10;
                     var10 += 8;
                     var15 = var12.substring(var39, var10)
                        .getBytes(
                           (String).m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn<"pKQCC5I2wr7MSMByBcAz",2136200805>()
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
                  var73 = 61;
                  break;
               case 1:
                  var73 = 106;
                  break;
               case 2:
                  var73 = 25;
                  break;
               case 3:
                  var73 = 127;
                  break;
               case 4:
                  var73 = 81;
                  break;
               case 5:
                  var73 = 79;
                  break;
               default:
                  var73 = 50;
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
      int var3 = (var0 ^ (int)var1 ^ 30405) & 32767;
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
               var10 = b(896161965402968L);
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
               var21 = b(896161965402968L);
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
               var21 = b(896161965402968L);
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
         if (var6 != 204 && var6 != 'r' && var6 != 'N' && var6 != 'P') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'c') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 192) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 204) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'r') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'N') {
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
            "me/mioclient/m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      f[0] = "HV-i\tiF_ja\u000er\u000b^' \u0010plEEI8TpgI<\u0004aNipj\u001a~d\u0003G^\u0015q\u0011Drp2uTul^YkKem0\nBdAYoRHRj5t\fwJvU5'r`\u0004RI9ACuKV2NC\u0007Vi'2PGBH\u0002oL\u0006Bl\u0010Qtkz4\u001a";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "h O\u001890v(UWd1p$X\u00149\u0016v3\\\u0018z";
      f[3] = "PB\u001f%$\u0000PB\by(\u000fJ\t\bg(\u001aMxY:~[";
      f[4] = "XP(y7\u001aQ^+0t\u0017IV\"6>\u001c^Mk$/\u0012\\Z6#3\u001aU\u0011\u0016\"=\u0012^L1>5\u001bH}0>6\u0011^M";
      f[5] = "HBq&v:VJki; L@r5**LW)\u00047\"ROb39-NFA2,:PF";
      f[6] = "\fgu\r|\u0000\u0002n2\u0005{\u001bOo\u007fDt>4p5(r>URn\r@\u0001\tj\u0002\u0007b\u001d$p\u001e:\\\u0019);\u001f,|8QP)5|\\\u0017Im\u001as9RH\u000bRW\nUQk:])\u000eUh%~#4K?\u0007T.3w+VB\u0007\bL*\u0013G \u000009\u0014x;\u0004:#\u0011!\u001e\t6*(x";
      f[7] = long.class;
      g[7] = "java/lang/Long";
      f[8] = "\u0015\\[\u001e8C\u001bU\u001c\u0016?XVTQWgJ2c\u0005J;H6}!C\u001aF!]\u001eC\u0013C\u0015n\u0014D8\u0018\"`\u001d\u001e?n-N\u000f\t\u0001T\u001fo\f:+a2P3E:B\u0000J\u00076$H\u001dZ\u001e#\u0000T L\u0002\"\u0005K\rn\u001b\u0002\u0015X\f{\u0002\u001f\u001ef,t?A\u0001Z5\\\u0012D+Z?k\u0018D\u0000";
      f[9] = "\"bw\u0004\u007ft+ltM<y3d}Kvr$\u007f4yfi(c}xwz%hh";
      f[10] = "uZq\n1 {S6\u00026;6R{C0!/i:#i\u0004vQi\u0002j\u001dqt5\u0000<\u0003N}%\u0013-zoX97av}E\u0006Q6{Lf<01\u0004vZ\n3\u000e\u0017.m;\u0017m.`V/S\b~S^\u001e62#Mj\b6\u0019,I\nf\u0005\u0019\u0007m\u000f62\u0017\nMo\u001c i$Ah%\u000bh";
      f[11] = "y%B\"L1r*Sm1)a-Z$";
      f[12] = "+^j.\u0018T Q{ayZ+Z\u007f;";
      f[13] = "$~'c9:$~0?55>50!5 9Daxbb";
      f[14] = ">T4pU\u0001 \\.?4\u0004 \\-\u007f\u001a\u0018";
      f[15] = "\u001e.\u0003e\u0005|\u0015!\u0012*b~\u0000*\u0012aY";
      f[16] = "}b\r\u001aa`tl\u000eS\"mld\u0007Uhf{\u007fNQtl{}\u0014]cam#$Mbnsd\u0003wcbsl\u000ePIw}h\u0010@e`pY\u0019Di";
      f[17] = "ac:\u0002\rGhm9KNJpe0M\u0004Ag~yI\u0018Kg|#E\u000fFq\"\u0014C\rEcb3\u007f\u0019Fvm/i\u0018Kg|#E\u000fF";
      f[18] = boolean.class;
      g[18] = "java/lang/Boolean";
      f[19] = "?v\u0014\u0010\u0015e?{L\u0016(gib\f\u001bow\u00006\r\u0010V%nt\u001eJ\u0018\u0019?v\u0014\u0010\u0015e?{L\u0016(";
      f[20] = "\u001e}\u0006\f\u0000rN\u007f\b_mq\u001a?mQ\u0011x\t\u007f\u0003\u0013\u0002\"GC";
      f[21] = "\u0018we\u001d\fdTvs\u0014cyDki\n\u000fK\u0012/0SX\u001c\u0016gl\u000b^`\u0016j4\rc-I{y\u0002\u001baHmpm";
      f[22] = "*u?0G#cx,\t\u001dd6c;E6rjFmX\u0019$p]\u001e9\n\u0002{mmn!6tw\u0016o\nt!Z={C$]xmkD\u0006 LaX'\u000fji\u001a4%\u0005'^?O\btHg<Y26[K\u0013BA\u0019'f%6\u00192wy\u0007h%\u001a%g\u0002q8/T66v31CC]6\b-|:!6\u0005uz\u0007d8A3gxbyI9\u001ancb\u0015%v>alFH";
      f[23] = "\u007f\u0003\b\fgM6\u000e\u001b5=\nc\r\u0001XiC5M8\u007f\n`2AVg\u0003x2# x=[w@\u0015u8y7\fPkizp2\u000bh\u0001t&\u000fPg$\u007f=/\u0011\t&A\u0002.6thO\r*Pg*\u001a\u0003\u0010\f\t5LwO\rn%C34&w\u001dh=5\u0013\u007f\"D17\u000bv\u0007d\r,j\fi\u001f4\f\u0015\n(\u0017>qSP`\u0017-\u001aU\u000e*\u001fO";
      f[24] = "Sg\u000e\u0001\\ERf\f\u00012Y\u0000u\u000f1NY\fz\fj\rS\bz^\u0016\r^P|c";
      f[25] = "~uQtV*jg]5(+zd\u00016S<\u0017#]uS,h%\u001c}YQ.+U7U.(j]=(";
      f[26] = "{y/\u0016Tfyt}FhCvos\tPo\u0005\u007f\u0002E\",\u0000y1\u0004\u000e $u\t6.t=P\u0003B\u0012Z>b&<\u000fC\u0007&&A\u000b\"-CxBUY<q?8,qxu.\u001a1O'~\u001c:Yz\u0006u\u0004D\u001adwu\b\u0003:^\u0001r\t\u001b9V\u001bLz\u001f\fZ\u0015c\u000f\n\u0012%%%\u0011xTc}\":\u0006\u000f$|!CAY$<c<G\u0018,6\u001e";
      f[27] = "\u000bFb\u0012l2\u0004E=O\u000f0\u001bJ:\tb[Q[5\u000b35\u0013HoE\u000f1\u001d^2\u0007>+\nW?u";
      f[28] = "v \u001f\u0000h8!.\u0019\u0015\u0002|\"%X\u001c\u0002:02H\u001fd;10Hq;5r$^\u000e=tz.#Nht\".]\ra5,_";
      f[29] = "A0\u001c\u001da\u0004U\"\u0010\\\u001f\u0005E!L_d\u0012b.]Hd\u007f\u0011n\u0018^b\u0000\u0017/\u0010T\u001fF\u0019fZX`@XnP%";
      f[30] = "vp\u000bXJ7&r\u0005\u000b':d\u0003\u0005M[*\u001f%\u001f\t\u001f6v/\u0000Z\u001b[";
      f[31] = "_?;\u000fX9\u0004$=F)-\b# \u0019E\u001fTe~B)q\u0000gq\u001cBw^-y~\u0012!\\0<\u0013H2\t?@EIt\u001b%?\u0003@&\u0007_";
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28209;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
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
      if (g[var2] != null) {
         return var2;
      } else {
         Object var3 = f[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 10;
               case 2 -> 44;
               case 3 -> 4;
               case 4 -> 39;
               case 5 -> 60;
               case 6 -> 19;
               case 7 -> 62;
               case 8 -> 17;
               case 9 -> 63;
               case 10 -> 58;
               case 11 -> 32;
               case 12 -> 23;
               case 13 -> 22;
               case 14 -> 29;
               case 15 -> 56;
               case 16 -> 0;
               case 17 -> 9;
               case 18 -> 48;
               case 19 -> 1;
               case 20 -> 25;
               case 21 -> 59;
               case 22 -> 50;
               case 23 -> 54;
               case 24 -> 36;
               case 25 -> 40;
               case 26 -> 51;
               case 27 -> 2;
               case 28 -> 33;
               case 29 -> 37;
               case 30 -> 57;
               case 31 -> 53;
               case 32 -> 7;
               case 33 -> 61;
               case 34 -> 35;
               case 35 -> 38;
               case 36 -> 11;
               case 37 -> 24;
               case 38 -> 52;
               case 39 -> 14;
               case 40 -> 45;
               case 41 -> 13;
               case 42 -> 42;
               case 43 -> 16;
               case 44 -> 31;
               case 45 -> 43;
               case 46 -> 5;
               case 47 -> 18;
               case 48 -> 27;
               case 49 -> 46;
               case 50 -> 21;
               case 51 -> 26;
               case 52 -> 20;
               case 53 -> 47;
               case 54 -> 55;
               case 55 -> 8;
               case 56 -> 12;
               case 57 -> 15;
               case 58 -> 34;
               case 59 -> 30;
               case 60 -> 49;
               case 61 -> 6;
               case 62 -> 41;
               default -> 28;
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

   public hn7VeD1Knn6e2RiKjgdLVBztu5wgfP99ezY6n4TYcWiKneUTVX6Rdp5axip4P1KaAQjlUUWQAcQ59bAHu0iUOEUPCG1kYWzl0 parse(StringReader var1, int var2) {
      String var3 = a<"c">(var1, 1706870238769362L);
      Optional var4 = a<"c">(
         92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$ANJNd4tqNUsLaeebaxAs9nKNVxO0rG555Xcg1XVFYiMsPLG6rt9Y8OuCCNV5RYtBVeSN0GQHe10DeupkyfZPo2aFBtQzQXtMW,
         var3,
         a<"À">(
               (
                     (a<"À">(a(7217, 4212584168627302928L), 2055045303209080L) ^ var2 - a(28735, 4129544627863494172L)) + a(25080, 8927094843816120262L)
                           << a(17030, 1579054096469077183L)
                        | (a<"À">(a(29082, 1660271501230940088L), 2055045303209080L) ^ var2 - a(28338, 2137492845464125571L)) + a(8019, 5505311446644650337L)
                           >>> a(17030, 1579054096469077183L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     + a(13583, 2633914745663937343L),
               1788408324008203L
            )
            - a(28338, 2137492845464125571L),
         1555245277615869L
      );

      try {
         if (a<"c">(var4, 2173617411496536L)) {
            throw a<"c">(
               new DynamicCommandExceptionType(
                  var0 -> a<"À">(
                     new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                        .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(a<"À">(var0, 1372884696208925L))
                        .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(a),
                     1492114594182677L
                  )
               ),
               var3,
               1944336520959221L
            );
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      return (hn7VeD1Knn6e2RiKjgdLVBztu5wgfP99ezY6n4TYcWiKneUTVX6Rdp5axip4P1KaAQjlUUWQAcQ59bAHu0iUOEUPCG1kYWzl0)a<"c">(var4, 1407464760882201L);
   }

   public static String m$$tKqeRZZsCaphCAhYEuVYQVKfa86GA9Ix20FpwEvEgEf9FkLEcMMmmx7WPzpJwn8GjPI3I7IjBRfppAUvxrpRJt5UirUywL9Wn(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-120, 31, 6, -125, 34, -61, -88, -98, 114, 79, -30, -104};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"À">(
         a<"c">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$ANJNd4tqNUsLaeebaxAs9nKNVxO0rG555Xcg1XVFYiMsPLG6rt9Y8OuCCNV5RYtBVeSN0GQHe10DeupkyfZPo2aFBtQzQXtMW,
            (
                  (
                              (
                                    a(10902, 4699875428321445027L) >>> a(26893, 1967045852922382142L)
                                       | a(15960, 5402553807966130274L) << a(23990, 6478046155282461578L)
                                 )
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 3
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(27089, 69412022842099697L)
                           )
                        >>> a(15047, 7984130601569506530L)
                     | (
                              (
                                    a(15960, 5402553807966130274L) >>> a(8368, 5680332233197899405L)
                                       | a(15960, 5402553807966130274L) << a(15108, 5851963232983340351L)
                                 )
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 3
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(27089, 69412022842099697L)
                           )
                        << a(1503, 7295073206263704553L)
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> a(679, 4578747175024225439L),
            1630442314052291L
         ),
         var2,
         2181736756960859L
      );
   }
}
