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
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import net.minecraft.block.Blocks;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;

public class m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$hGgwHc26SspjvcDOjFOct0IfzR0723bRKErRSZ1Td1LPkAWrDuEgmuteSUWVDozQOZceaEIQcHn474S17CtrOZzSEjCE0HOQ4;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$nYnuuJsGyXWBV6V2XpxTMErLEB7YCdcyUw1GM7B0MYw9JUhInqpmKr2xp8D3iaMaPYPsfObhrbkOG7lv6Sg0YLFb8AGwZNBIq;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ItdIGoDJxAytuztOwJxBy4wbfGWhcZcmq04WGrlQeG9YyHftiOep5p6gDmSwGTYtek4GnfAWmxnjFdErAjXLudycd6kgvYzXn;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$8KoDytHV4fbCKkXlCvIpkTrpjcKaIxDIZPI8B1WiRdLYZVv09glUOXKbA8bv2PuKHKN4iFSPEvpyJ5wObEx03tpiBiQQJZ7cj;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$RCjQemj3x5I2NYFPdo1TIh0LEJ5pYCt7oIkKokAbmo5I2BvzeKtMJ0iJnnQDlE9Jp2syecGctIvsi9kZsuFj290TuAjUzknPT;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$84LYy1oWfhHgdN4OQacOrEIWYrNmXYvkHtPDreBgakrjPuaCXB1XldIPVjHvz4cvwDCa7CvnCjShkh2y06OEIpVG6gjSi1nLJ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$kvB9m0aGQeBPfMe7i2rz5p9PMhjmGAo3OmwFnvAT8b3jqCukmyEzFNsSdzIhvcflmPrfHXK4Iw1NsnQwsMryDfK5XxtsL4u3L;
   public final Map m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[94];
   public static final String[] n = new String[94];

   public m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V() {
      super(
         c(31989, -12903),
         c(31988, -4225),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"ø">(this, 3426615719088615L);
      this.m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l = new HashMap();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"pmdRVAZPEeuu1DPzWiah",542645458>())
         .length();
      char var17 = '%';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 14;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 14;
               var10006 = var22;
            } else {
               var42 = 14;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 14;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 117;
                  case 1 -> 30;
                  case 2 -> 92;
                  case 3 -> 34;
                  case 4 -> 59;
                  case 5 -> 111;
                  default -> 84;
               });
               var22++;
               if (var42 == 0) {
                  var10006 = var42;
                  var10005 = var10002;
                  var49 = var42;
               } else {
                  if (var27 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var49 = var42;
                  var10006 = var22;
               }
            }
         }

         String var44 = new String(var10002).intern();
         int var29 = -1;
         var21[var19++] = var44;
         if ((var16 += var17) >= var20) {
            e = var21;
            f = new String[2];
            long var8 = 4143194658474084887L;
            long[] var14 = new long[42];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"ksmCpdMiHZRKzbdv5oQo",680064032>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"Eiyp95g23J1Lc4VabLYC",1872470370>()
                  );
               long[] var10000 = var14;
               var29 = var11++;
               long var38 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var54 = var38 ^ var8;
                  switch (var45) {
                     case 0:
                        var10000[var29] = var54;
                        if (var10 >= var13) {
                           g = var14;
                           h = new Integer[42];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              19434, 3423903599229986716L
                           );
                           long var0 = 5980500804221950341L;
                           long[] var6 = new long[12];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"kHCqRyKCPsHt2YzztUfs",1537079863>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"MKFIDuUPsF0lX8nOk1qN",800843380>()
                                 );
                              var10000 = var6;
                              var33 = var3++;
                              long var40 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              byte var47 = -1;

                              while (true) {
                                 var54 = var40 ^ var0;
                                 switch (var47) {
                                    case 0:
                                       var10000[var33] = var54;
                                       if (var2 >= var5) {
                                          i = var6;
                                          j = new Long[12];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"ø">(
                                             c(10851, 2909201520194425486L), 6362739474171547L
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"MtAxxhX41eQblLUfEjUk",1002652863>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"05HK80BNCnnJ49CKN9UJ",742713784>()
                                    );
                                 var10000 = var6;
                                 var33 = var3++;
                                 var40 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 var47 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var10000[var29] = var54;
                        if (var10 < var13) {
                           continue label58;
                        }

                        var13 = (var12 = (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"pACR5U1KUBpSmlGMK1DC",557567187>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum<"sv8Z0M2n5gaapjdKx361",1624432584>()
                     );
                  var10000 = var14;
                  var29 = var11++;
                  var38 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11379;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   public static Method x(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = v(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = k(var21, var8, var13, var11, var12);
            if (var24 != null) {
               m[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(168511364716879L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = l(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     m[var2] = var17;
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
               var21 = v(168511364716879L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 14571) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 31988) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 115;
            case 1 -> 203;
            case 2 -> 151;
            case 3 -> 37;
            case 4 -> 22;
            case 5 -> 141;
            case 6 -> 33;
            case 7 -> 167;
            case 8 -> 137;
            case 9 -> 59;
            case 10 -> 153;
            case 11 -> 67;
            case 12 -> 208;
            case 13 -> 69;
            case 14 -> 57;
            case 15 -> 80;
            case 16 -> 222;
            case 17 -> 211;
            case 18 -> 254;
            case 19 -> 52;
            case 20 -> 39;
            case 21 -> 220;
            case 22 -> 70;
            case 23 -> 21;
            case 24 -> 140;
            case 25 -> 187;
            case 26 -> 156;
            case 27 -> 235;
            case 28 -> 27;
            case 29 -> 182;
            case 30 -> 155;
            case 31 -> 127;
            case 32 -> 90;
            case 33 -> 47;
            case 34 -> 74;
            case 35 -> 84;
            case 36 -> 239;
            case 37 -> 232;
            case 38 -> 118;
            case 39 -> 53;
            case 40 -> 159;
            case 41 -> 48;
            case 42 -> 162;
            case 43 -> 123;
            case 44 -> 34;
            case 45 -> 163;
            case 46 -> 40;
            case 47 -> 31;
            case 48 -> 138;
            case 49 -> 45;
            case 50 -> 218;
            case 51 -> 234;
            case 52 -> 142;
            case 53 -> 112;
            case 54 -> 252;
            case 55 -> 228;
            case 56 -> 66;
            case 57 -> 79;
            case 58 -> 246;
            case 59 -> 76;
            case 60 -> 11;
            case 61 -> 120;
            case 62 -> 29;
            case 63 -> 98;
            case 64 -> 14;
            case 65 -> 160;
            case 66 -> 43;
            case 67 -> 96;
            case 68 -> 132;
            case 69 -> 244;
            case 70 -> 89;
            case 71 -> 175;
            case 72 -> 147;
            case 73 -> 44;
            case 74 -> 105;
            case 75 -> 144;
            case 76 -> 229;
            case 77 -> 236;
            case 78 -> 134;
            case 79 -> 233;
            case 80 -> 13;
            case 81 -> 81;
            case 82 -> 125;
            case 83 -> 77;
            case 84 -> 181;
            case 85 -> 172;
            case 86 -> 17;
            case 87 -> 149;
            case 88 -> 205;
            case 89 -> 214;
            case 90 -> 166;
            case 91 -> 103;
            case 92 -> 188;
            case 93 -> 198;
            case 94 -> 20;
            case 95 -> 117;
            case 96 -> 100;
            case 97 -> 91;
            case 98 -> 5;
            case 99 -> 9;
            case 100 -> 106;
            case 101 -> 131;
            case 102 -> 240;
            case 103 -> 68;
            case 104 -> 36;
            case 105 -> 226;
            case 106 -> 193;
            case 107 -> 171;
            case 108 -> 61;
            case 109 -> 186;
            case 110 -> 18;
            case 111 -> 161;
            case 112 -> 108;
            case 113 -> 116;
            case 114 -> 101;
            case 115 -> 212;
            case 116 -> 62;
            case 117 -> 83;
            case 118 -> 133;
            case 119 -> 227;
            case 120 -> 87;
            case 121 -> 113;
            case 122 -> 247;
            case 123 -> 243;
            case 124 -> 46;
            case 125 -> 55;
            case 126 -> 204;
            case 127 -> 191;
            case 128 -> 195;
            case 129 -> 42;
            case 130 -> 65;
            case 131 -> 2;
            case 132 -> 180;
            case 133 -> 150;
            case 134 -> 200;
            case 135 -> 72;
            case 136 -> 176;
            case 137 -> 107;
            case 138 -> 154;
            case 139 -> 225;
            case 140 -> 202;
            case 141 -> 111;
            case 142 -> 136;
            case 143 -> 28;
            case 144 -> 245;
            case 145 -> 173;
            case 146 -> 114;
            case 147 -> 196;
            case 148 -> 75;
            case 149 -> 213;
            case 150 -> 174;
            case 151 -> 16;
            case 152 -> 78;
            case 153 -> 165;
            case 154 -> 238;
            case 155 -> 110;
            case 156 -> 210;
            case 157 -> 94;
            case 158 -> 152;
            case 159 -> 124;
            case 160 -> 54;
            case 161 -> 146;
            case 162 -> 185;
            case 163 -> 122;
            case 164 -> 249;
            case 165 -> 184;
            case 166 -> 60;
            case 167 -> 201;
            case 168 -> 19;
            case 169 -> 179;
            case 170 -> 129;
            case 171 -> 250;
            case 172 -> 56;
            case 173 -> 192;
            case 174 -> 189;
            case 175 -> 64;
            case 176 -> 88;
            case 177 -> 206;
            case 178 -> 255;
            case 179 -> 4;
            case 180 -> 209;
            case 181 -> 58;
            case 182 -> 126;
            case 183 -> 49;
            case 184 -> 224;
            case 185 -> 223;
            case 186 -> 168;
            case 187 -> 93;
            case 188 -> 119;
            case 189 -> 50;
            case 190 -> 41;
            case 191 -> 85;
            case 192 -> 177;
            case 193 -> 242;
            case 194 -> 12;
            case 195 -> 139;
            case 196 -> 251;
            case 197 -> 130;
            case 198 -> 170;
            case 199 -> 164;
            case 200 -> 26;
            case 201 -> 190;
            case 202 -> 6;
            case 203 -> 109;
            case 204 -> 158;
            case 205 -> 128;
            case 206 -> 178;
            case 207 -> 148;
            case 208 -> 169;
            case 209 -> 24;
            case 210 -> 23;
            case 211 -> 183;
            case 212 -> 10;
            case 213 -> 15;
            case 214 -> 221;
            case 215 -> 145;
            case 216 -> 82;
            case 217 -> 237;
            case 218 -> 143;
            case 219 -> 97;
            case 220 -> 3;
            case 221 -> 95;
            case 222 -> 86;
            case 223 -> 35;
            case 224 -> 231;
            case 225 -> 215;
            case 226 -> 248;
            case 227 -> 73;
            case 228 -> 7;
            case 229 -> 51;
            case 230 -> 241;
            case 231 -> 199;
            case 232 -> 38;
            case 233 -> 207;
            case 234 -> 1;
            case 235 -> 8;
            case 236 -> 197;
            case 237 -> 99;
            case 238 -> 121;
            case 239 -> 71;
            case 240 -> 194;
            case 241 -> 253;
            case 242 -> 63;
            case 243 -> 102;
            case 244 -> 104;
            case 245 -> 32;
            case 246 -> 92;
            case 247 -> 216;
            case 248 -> 157;
            case 249 -> 219;
            case 250 -> 217;
            case 251 -> 25;
            case 252 -> 230;
            case 253 -> 30;
            case 254 -> 0;
            default -> 135;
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

         f[var2] = new String(var3).intern();
      }

      return f[var2];
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'd' && var6 != 217 && var6 != 'x' && var6 != 200) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 254) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 248) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'd') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 217) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'x') {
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

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void f() {
      m[0] = "O\u0010*2A,A\u0019m:F7\f\u0018 {L\u0013\u0013\u0006h\u0011N6Q-L\u000bP\u0011T8E=G-f!F\u0006\u0011\u0004oBvkQ\u000f`\u000ft7\u007fwMM~\u000fN\u001asCroD:\u0015MJ\u0019I:D\u001fB\u0015F,D,6\u0007o'QBP=o;F$hl]*H3A\u000b\u001e*[\u0000l(L&AMPo~gOQ \n\u0018tp\u000760N)p\u0016i\nius\u001dT%p0N-J\u0010n6D\u0002p\u0012A\u0004h2<\u000br J<B\u0005I\u0014Z\u001977e+mG]\u0005Z0c\u0006J\u001e~\nC'G>F4{\"q6f\u001aE\"`i]\u0006WB2\u0011L6j\u001aN\u001b_\u0000NGL4";
      m[1] = "R\u0006CQ\u0007(L\u000eY\u001ed<H";
      m[2] = "ieM\u001f#Fbj\\PBHiaX\n";
      m[3] = "\t!roJh\u0017)h 7x\u0017";
      m[4] = "\tHs\u0010\u001bs\u0017@i_|r\u0006[d\u0005Zt";
      m[5] = "\u0019\f\u0017#uw\u0019\f\u0000\u007fyx\u0003G\u0000aym\u00046T9.";
      m[6] = "\u000eWA!\u0001k\u000eWV}\rd\u0014\u001cVc\rq\u0013m\u0007<T";
      m[7] = "Y\u0018`{ygW\u0011's~|\u001a\u0010j2ECM\u001b!U@iP\f\u001cE]G\\2$f%]M\u0018\nwJcg-\u0019ts?wI>nv]S\u0013\u0004Dsyq\u0017\t#@l{\u0019\u0019uv@y\b\u007fRuzG><bJC\r*\u001d]z\u007fD\n\u0016Uy@f1,~Dm\u0004K\u0019dRMsI-et";
      m[8] = "5\u001b\u001bv\u000fj5\u001b\f*\u0003e/P\f4\u0003p(!]kQ;";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = boolean.class;
      n[10] = "java/lang/Boolean";
      m[11] = "s,x7EUm$bx\u0018Tk(o;Esm?k7\u0006";
      m[12] = "\u001c+ 8v`\u0002#:w>`\u0018)\"07{X\u001a$<<|\u0015+\"<";
      m[13] = "?\u0005\u0007$Rm!\r\u001dk\u001am;\u0007\u0005,\u0013v{'\u001e+\u000fm8\u0001\u0003";
      m[14] = void.class;
      n[14] = "java/lang/Void";
      m[15] = "><z5\\y 4`z?m$yI:\u0006~-";
      m[16] = "jCa\u0018tcdJ&\u0010sx)KkQ,f1j)\u0001rd2p\b\u001dM^>A7MLyb~\u001f3+KD\u0011x>R4`\u001e\u001c\u0005S4Fw\u007f3MBN\u001f)\u0012*`_V\u001f\u0005\u007fJTt->)=^P8\u001aX[Tg\u007f hi`o>\u001a\u007f\\p\u0017\u0003>tKpa\u001c4SyTM\u001c2r";
      m[17] = "EK(4\u000f?EK?h\u00030_\u0000?v\u0003%Xqh/Za";
      m[18] = "xq{'\u0005Rs~jhf_fx";
      m[19] = double.class;
      n[19] = "java/lang/Double";
      m[20] = long.class;
      n[20] = "java/lang/Long";
      m[21] = "vGg-Q)}Hvb9)sGe";
      m[22] = float.class;
      n[22] = "java/lang/Float";
      m[23] = "\u001a\u0019yCYw\u0014\u0010>K^lY\u0011s\nTHF\u000f;`Vm\u0004$\u001fzHJ\u00011\u0016L_v3(\u0015w\t_:K%\u001aIT5\u0006'Fg,\u0018D-~VA&J!\u001e\\a@D\u0019hQa\u0011\u0016\u0011d^w\u0011%evw|\u0004K\u0003Lw`\u0013-;\u001dEq\u001d:\u0012z\u0006q\u000e\t?YT}\u0014D\u0003\u001ef";
      m[24] = "\f\u000f\"\u0011t;\u0002\u0006e\u0019s O\u0007(Xy\u0004P\u0019`2{!\u00122D(e\u0006\u0017'M\u001er:%>N%$\u0013,]~Hd\u0018#\u0010|\u0014J`\u000eRv,{\r0\\zLq-VRB:|-\u0007\u0000J6s;\u00073>$Z0\u0012]X\u001eZ,\u0005;`Oh=\u000b,I(+=\u0018\u001fd\u000by1\u0002RXLKp\fN(*S\u0001\u0019,h\u0011I?\u00189k?(a2?aD\\!$^?;v;8\u000ex\u0013X07)U&%&;=Y&P5T'eOp72%x\u000b-57^t\u0014X,\u0012#`\u0005G2\u0004\u0007U5r,\u0007\u000eoHi3\t {5R1V'I*+\u001a\u0007>K+";
      m[25] = "Dc\u001c%\u007f\u0002YvD\u0007>\u000fAp";
      m[26] = "J/Qc\u0010~T'K,X~N-SkQe\u000e\bRl]\u007fI!I";
      m[27] = "gr>4v-l}/{\u001c.xq$0";
      m[28] = "E\u0006\u00070j<K\u000f@8m'\u0006\u000e\ryn4BTE\u0012D9J\ry6d\u0016e\u0002K\u001cf?`\u0017x\u0015k?f0b07!jTL-S<O\to;n;K'z,6\u0017G\u000b\u001f\u000bPj\u0010'G\u000e;9_7\\jeb\u0011Rm2Jg]U[9k [\u001bX%W5]!g,[*a\u0000@\u001b6";
      m[29] = "-9\u0019 rI#0^(uRn1\u0013ir\u0015!mP\u0006il\u0011\u0010z\u0003q\u0013\f\u0011e!tC:\u001fp8a\u001e\u0018dz#Q\u001ev\u0017^9o\u00100\u0011Y%Ip\u0010.x!bi1\u0015r*zu\u0012kY\u001f+\\3\t\u0000\u0015Mg\u0018\u0011U\u0000~\u001e2k\u0003?ZJ\u0019\u001eP<(Ox>s7PR\u0006\u000fr\u0001p";
      m[30] = "wiTsur|fE<\u0019qrdGs5";
      m[31] = "Rp3\u0004\u0001\u0011\\yt\f\u0006\n\u0011x9M;\u0007qg$*P\u001ahdW\u000e^([wU%_\u0015fsK\u0004>\tXyN(\u00104kvnP\u0004=KZP\\^\u0014s'%Y/3klT\f]7V,,\n87GE,=\u001e-lQU\u000e\r\u001cGP^\u001d\u0003\u000eNtZXZ2\r\\G\\\u0004\u0017tET3\u000e";
      m[32] = "$\n\u001236.$\n\u0005o:!>A\u0005q:490T/o\u007f";
      m[33] = "\u0005SU!H:\u000bZ\u0012)O!F[_h@\u0004=D\u0015\u0004F\u0004\\fN!t;\u0000^\"+V'-D>\u0016h# \u000f?\u0000H\u0002Xd\t\u0019Hf\u001e}M6G\u0003[|+~c0\\eK\u0016i\u0013\u0007aH\tJ\u0019=\u007f\u001f+`\u0014:C\u000bzv=\u0001x\n?s\u001a\t\u0004\u00198L\u0001\r\u000e\u0003=\u0015$\u0000\u0002\n\u0004L";
      m[34] = "^.\u0007\u0015i\u001e^.\u0010Ie\u0011De\u0010We\u0004C\u0014A\r<G";
      m[35] = "s\u0015\u00137Gts\u0015\u0004kK{i^\u0004uKnn/Q*\u0012";
      m[36] = "+mw\u001d\u0016\u0007 bfRk\u00122xd\u0011";
      m[37] = ";{r\u0012\u0004O;{eN\b@!0eP\bU&A4\n\\";
      m[38] = "#(i)Q\u0003#(~u]\f9c~k]\u0019>\u0012,>\u000eX";
      m[39] = ",\u0006Kr0\u0015,\u0006\\.<\u001a6M\\0<\u000f1<\rid";
      m[40] = "/\"\u0016uQ!/\u007f\b 0+ir\u0017uL-o\u001fWnM5v.\u0010\"\\t\u0015";
      m[41] = "~>g-u\u0017#:1/\u0014\u0012(&k#x xj1u\u0014K/$s9x\u0010\"fdD";
      m[42] = "{\u001bL<kYx\u0004\tLgK>/Q<<Wy\u0005T\u0011L\u0006CNo,F\u0019m.Y#:\u001dU?U<\u007f\u0005\"1\u007f\u000e8++O\b\u00058^B\u000f\u007f\nR'Q\u0011u\u000eg\u001di4U d\u0005w\u0013k<z$+\u0017V\u0005G\"t\u0015Z\u0011m\u0015I?l\u0011Z\bW\f\u007f-^8#\u0015c l%`\u001e3%l\u0018b\u001c\r&s]\u0012";
      m[43] = "/\nC6:Xs\u0006\u0012|VD?T@&\u001clK;<\u0014hHyC\u0015v\tLN\u0016!7+hv<!+m]U)\u001b\u0002-Hv9'\u0016\u0010Fs3Hs)[P\u0005(''Eb\u0016\t\u001dj\u001b]\u001b%\u0013,YU6G\u0012'[oE*2\u0014ZZGE n\u001dH\u0016\u0015<3{rE\b'+\u0011|\u00129MkE\"\u0012\u0012!oE*@xs0\u0010m\u0012I,'\u0010)xGt0\u001f.\u0015D.+N\u0013";
      m[44] = "<\n4Y\fvy\u0002(N1~b\u0017*SK\u00103\u0017f\u0002P|xLl]1/z\u00111\u0003Wjr\r&>";
      m[45] = "\u007f\"\f\u0002<N-qUXPPxfrU!?,|HTiAmg_ZP";
      m[46] = "w##\u0004\u0002{s#+Vhr';r\t\u0004@s\u007f(PT\u0017t!#\u0010\u0002&+6#Th";
      m[47] = "s6O\u0016{\u001d(;\r\u0001\u0006\u0014\" Q\tj&vd\bR\u0006\u001d)c\n\u00168\u0016=?Un:\u001b1$L\u0002a\u0016s31";
      m[48] = "\u0000Xk\u000el>YZrM\n\u001e\u0016\u0002ftp\u0002\u001ccf\u0007{/\u0017c}yf$*TT\u000b6\n\u000fC~YD\u0011\br^XV\n\u0001csNM~;_p\u0007tt\u001bTbPn\u0010\u001aItMD()\u007fiV5p]eW\u007fr$6Agg;\u0003\"eSDKr\u001bDvtu\u0013\u001b{Q}4<:\u0000h63(\u001fU5Hr3\b[\f\u0007tv\u001bGpH{-\u001e9";
      m[49] = "\u0015QFUDD\u0019\u0010\u000eJ{S\u001eS_B\u0017aI\u0011\u0005\u001dG6\u0016JC\u001e\u000bW\u000f\u0010G^{";
      m[50] = "\u001cy\u0001\u0012*7\u0018(\u0013XWjZj-\u001a\u001bdN+/*8}1\u001e8_\u0016RH\u0019\f1,n\u000f\u000b\u001a[.lI\u001f5\u0006<k\u000e'M3\u000fJ\n47'\u001dH\u000f\u0002.>fn)\u00166\b-P($\f]5K\u001a\t\u0017\u001a-t(\f\f\u0013h_\u000b\u001e#'\u000bP\u0015x3,\u001bO\u000b%C\n\u0018T*\u001b\u0003c<2\u001c!O^)i\u001d*s";
      m[51] = "H%D>\u0010SI [bp\u0012D8Mcp\u0004Ez\u0010wN\u000fQ&O\u000f\u001c\u001a@.Qd\t\t_?+";
      m[52] = "/\u0016;0\u0002W#Ws/=@$\u0014\"'QruU~\u007f\u0001%vQ$~\u0000Hu\u000b?/=";
      m[53] = "\u000e\u0018%#+}YZ.yWu\u0007\u0006)o\tr\u0007\u001c-\u00139{Z\u0001;c: \u0003\n@";
      m[54] = "$\u0004X|\t/u\u001eVkl0gC}l\u0002\u001f$ Ya\u0014\u000f;-ez\u0011$\u0001\tkn)0\"6\u007fS]63\u001djE\r,!6\b:\u0005\f\u001bVzd\u0011\u0016\f1pH\f\t+\u0000JPS\u000b\u0006?xo2'1=\nA\n,,\u0014]2>\u000fr\u0017ln<?{\u001e{X<m:6s?S.$^\b\u0002R3z\u0011^3\r$zU43\u0012m6\u0011H|\u001d63o";
      m[55] = "\b\u001e\u0011B9=U\u001aG@X8^\u0006\u001dL4\n\tBG\u0010b]\fC\u001b\u0015e0\u000f\u0019\u0000DX";
      m[56] = "n;&E\u00171j;.\u0017}8>#wH\u0011\nin(\u0016@]o5iW\u0000148+@}b*=p\u0012\u001b'\"!g/";
      m[57] = "\"-V\u001dnS%m\u0010\u0016UD6iN\u00159vb,\u0016MU\u001d1kV\u000f9F<)Ar";
      m[58] = "wi-\u0017\u001d%tvhg\u001172v\"\u0000\u0005FSY\b,HV^Fk\u0001>pU;l\u000b\u0012'nC \u001a9CE|\u0002?)T~8??.IA?\u0016&\u0012K W\u001e\u0015\n\u007fAE\"'O~.F\u0010\u0017MuB>?\u00044w]Ei\u0016NKB_\u0012X\r&xv\u0003\u001f\u001bv%=\u0018>0WyGR\u000b\u0006xu}9\u001e\u0015gd\u0007";
      m[59] = "\u0015g=\u0000YcD}3\u0017<|V \u0010?nu\u001cT\u000e8\u0000^'M#>aR!3\n xB\u0015r)\u0001V~1}#G\u0002 \u00136\u00105ff0Mi \u0003E;B5\u0003\u0007S3H)\u0004n)$h##| \u0002@7\u0000[^\u0006e3\u001c\u0003I5U> {B\u0017M5#g~&B/NyW#u-~\u0001}Kf;\u0012\u0005}C4Q@Z(\u0004f`\u001fM(@\fnGZ'Gam\u001dAvz";
      m[60] = "XmTa~4\u001f!E \u001dc\u000foU\u001e$c\u001bs\u0010`ex\f})";
      m[61] = "<LD`X/gA\u0006w%&mZZ\u007fI\u0014;\u001b\u0007'\u0018Cl@\u0005#]}gTY|%\u007fjXBeI$g\u001aU\u0018";
      m[62] = "KH\u0018V\u001fE\u0017DI\u001csY[\u0016}g\f_\u0018QG\u0015\ts\u0017]\u001f`(\u0003\u0012e[W\bbM}Qi\u000b\\\u0018\u000bRi*z-kFu\u0001W,ZaP\u0019Y\rQE]8\u00029^iaH{7jzv\u0011\u0000IbqV\tu\u0013K\u001dk.F3v\u001eh(y.SYA0y-v\u001f\\1p1vQ-NXFPIAJXN\u0002#\u0013\u0015\r\tP\u0012L\u0002\rM:FH\u000f\u0007\u0007[_\u0012\u000bGw";
      m[63] = "u@}. yv_8^,k0kM.'zNM~\u000et.{cD!\u0012*]\u0016B\u0004\u000e$C\u007fr\u0006\u000f}!aS\u0019\u000f\u000bDA^3\u0010\n^Lo\u0002p9gIK\u0002\u0015=Eqx\u0004.\u001aQT\\?),PB\u007fc\u0002<]LGb\u0011\u000e,|x\u000fs%@|X\u00189:Be[\u001c3\u0006cL\u00020)~|Ur3r'w.";
      m[64] = "iLh$\u0003Y4\u0019y*cM!\u0005o\u0014\b\u0016dJW%\nU5jT\u0007Zt3m\\:*y}G/\u00079lMgh\n=CFbkuYtf\u0018jv,\u0015qCm\u0003>zMy@*9WVqV\f>\u0011Od+9ZXG\u0019\"-:E=Y^0\u0007ba\u0017i),kPlL\t\u001fAGFWH^L<Cx$ZL4\u0011\u0012v\u0005\u0019sC#)\u0012\u00197)w-\u001f\u0013}Hnw\u001bS\r";
      m[65] = "X\u001e:UnJ\u001d\u0016&BSI\u000e\u001fXSn^YZ$U*TZggK1KZ\u0001\"C-\\g";
      m[66] = "S6dD]\u001b\u0004to\u001e!\u001cX3K\u0015]\u0006b(O\u0010F\u0014BO?\u0012\u0010\u0003T~`\u0005\u0010G>!aMA\u0006N\":\u0014J}";
      m[67] = "v\b1].d\u007fM/C\u001e1sT1l\u007f)on9jy(~V3&r'wY$Mg4hH^Jxj/J`Al6p2";
      m[68] = ",\buI(r(\b}\u001bB{|\u0010$D.I(T|\u001c~\u001e,\buI(r(\b}\u001bB";
      m[69] = "D,vK\bv\u0016h!Tcc\u001bi1W8c\u0001\u0015q\u001b\u0018g\u001c~qF\u00062}";
      m[70] = "'N\rW\u0000S|CO@}ZvX\u0013H\u0011h*\u0015M/@[*N\u0019CD[\"\u001cs\u0013\u0017AcY\u001fH\u001a\u0003t$";
      m[71] = "|d3\u0002$>-~=\u0015A!?#?>,&RN.Gy'\"c!=8.or\u0005L84hW\u000f9\u0004t*}\u0005\u001d|\u001cZ1\u00076\u0007}MNe\u0000\u0011{\"2o\u001b\u0018&\u007fP\u001c\u0012\u0002\u0016i\u007f?7\u0005\bzVo\u001e\u0006uKe\u0003\u0007\r\u0014CEb3:\u0006|s\u001b\u0018{+Pe\u00157'*lK\u0011|| \"e5\u0010x *7_B'umen\u001d0u)\u000fc\u0016?<nc8\u001b}+\u0013";
      m[72] = "=\u0001Jro?oE\u001dm\u0004?yDw&b>h\u0001\tgy)f8Ny}+=F\u000fbj%\u0004\u0001\u0011fh~z@\nqfG";
      m[73] = "xG)\u007f\u0005\rx\u001a7*d\u001c/\u001f5h\t',zbrTZ#\u0016))^\u0005BEkpZ[/F1k\u000bf";
      m[74] = "f3P>M\u0014e,\u0015NA\u0006#\fO3J\u0013R%H\u0000cq_;R!\u0019\u0012u<C\u0011\u0014XF8_\u0005ImEfj\fbma,L$\u001eL60S/J\u0013d\u0003H\u0002`Sj>d\u0016zaN3}'NcA%^\rvV6\u0001K\u007f^Wa\u001fU5\u001a\u0017^fC3fLe\u001do\u0014\u0019m?\u001e/'JU\u007f4\u0011$U\u0010\u000f";
      m[75] = "t\u001fS\u0005Z\u0001x^\u001b\u001ae\u0016\u007f\u001dJ\u0012\t$(_\u0010LUsk\u0011R\u0004[Mc\r[EeNvP@\u001f\tJvX\u0012u\u001cKj\u000e\u0011\u0007\u001b\u000b,\u0005*";
      m[76] = "E0\u0019u)\u0010\u001e=[bT\u0019\u0014&\u0007j8+Hk[\rh\u0016\u0007\"\u001aa3\u001bE5g2m\u001aGg\n17\u0001\u0016Z";
      m[77] = "ZuZ\u0002\bP\u001f}F\u00155X\u0002vu\f^Ve=X]KD\u000bs\t\u0004\\6Tr\u0000\u0018KJ\u001b}[\u001d5";
      m[78] = "`k\u000fNL\u000228V\u0014 \u001cg/l\u001dD\u000egS\u000b\u0012Y\u001f3-J\tN\u0011\n";
      m[79] = "\u0016Or\u0005\u00122MB0\u0012o;GYl\u001a\u0003\t\u0013\u001d4Lo2L\u001a7\u0005Q9XFh}\u00038\u0015\u001etC\b,IA\f\u0011\ta\u0011]2\u001a\u001d=N%0\u0017\u0011&WIk\u001aS1*";
      m[80] = "'}K\u000b\n\n;zM\u00102\r-aG\u0007^?p&\u001dX2U$,M\n^Q$$\u001f`T\u00169m\u0018\u0012XWqr'";
      m[81] = "zO\u007f\u0003\u0011EnS;\u000e`P9\u0012w\u000e\u0011ZXn>)\u0011zi\u0005[\u0017\u0019j.\u000ec\u0013\u0005J%bN\f\tL,th\u0012'DQw>\u0011^e\\T{#!Rxu>5Ze%AXC\u0004Y{o~K\u0002\u000bwAjI<WoW>70X*AX!$xXWw\n\u001b\u000bsu=#Pj$p5s\u000f^y@`\t^DwW\u0005\u001a\u000eJeW;\u0019\u0011\u000f\u0015^t\u000b\u0007I(N>J\n5";
      m[82] = "8V\u0002S\u001f@?\u0016DX$W,\u0012\u001a[HexWC\u0004$\rx\bD\u0001I\u000e\"\u0013\u0015<";
      m[83] = "da\u001f\u0001qq#-\u000e@\u0012 7h$\u0013b<^,[\u0018,}3/\u0001\u0003}@";
      m[84] = "\fYk+P_]Ce<5@O\u001em>\nU\u001e\\?(\bZ-Uk\u0015H\\/WC'ib,L;\u0018n\u0014:|^\u0011\u0005J?k@\u0015yW\u001dNg(j\u001b%\u000ed'rD(\u000b^<o_3nY>\u0004HXuL5[|\u0006^E/LxY\re'U\u007f-y~<N\u001d#}{\u0018G]Zb<U\bARXm9\fAZ\n\u0007kS\u0014\u001dX64D\u0014Y2h$OU\u0012B|8\u000bXc";
      m[85] = "VI.*R\u0018V\u0017w0j\u0016A\u0004*0\u0006$\u0015@znj\u001fJGq/T\u0014^\u001b.W\u0006\u0015\u0013C2i\r\u0001O\u001cJ;\fL\u0017\u0000t0\u0018\u0010Hx&1UHTF-%\t\u0017,\u0014,hQ\u000b\u0012\u001f84\u000es@\u001eul\u0012MK\n)3j\n\u0014\u0000%l\u0018\rTF.W";
      m[86] = " 5==6;'|vcJ+%w7a,<\u0004l(a\u000f!<i,wJ,*n&v!99q7\f";
      m[87] = "L\u001b]@kA\u001e_\n_\u0000V\u0018^'WLT\u001bK\u001dI|9LD\u0019A9G\r_\u000eO\u0000\u0000\u0013[\f\u0014~A\bL\u0002-9_\fNYSxD\u001b@`";
      m[88] = "\u0014\u0006\f[T`O\u000bNL)iE\u0010\u0012DE[\u0013QO\u001c\u0019\fD\nM\u0018Q2O\u001e\u0011G)0B\u0012\n^EkOP\u001d#";
      m[89] = "*}#Vm+-p(J\u0011y%`\u001c]uk%\u001c{Rhzqb:I\u007ftH";
      m[90] = "Y\u000fCK\u0006\u000e\u0000\rZ\b` \u000e\u001f\u0014\u0002X\f}\u000feN*Ox\tV\u000f\u0006C\\\u0005n=&\u0017E dI\u001a9F\u0012A7\u0007 \u007fVAJ\u0003AU3\u001fI]:D\u0001X3$\u0012\u0000\u0005I\u00119,_\u000e{1Q\u0019~\u0005cO\u0012\u0007\u000f\u0005o\b2=y\u0002n\u001015c<\u001d\u0014\u00049m\u0013h\u0001\u001aF]Uvs\f\f\\\u0005^\u0018\u0019\u001fC\u0014$M\u0006OA\u0004\u0015\u0012\u0011O\u0005n";
      m[91] = "m}*Ms*m0/O\u0017?\"aiNu\u0013j +v+*g'hP}&w\u0017kNs+I\u001dg{e$k$\u0007h+\u0017as0in\u0013a|<I} |\u0007\n\u0003Fj?.\u0010NY``\u0007;y~cC\n0\bt$5\"nO'4T.g\u000e&0d(\br/ak\u0015\u0019vJ\"0\u0004-2)<?3<\u0003v+?wV\u000fskd':\u000bsc6M";
      m[92] = "(\u0000:G\u0011A1Z>\u0007aE \u0019&\u001b\rw|X|DaN-\\&\u0007\u0011Mv\u0005-|";
      m[93] = "E1h\u000f$\n\u0018c<L\u001c\u0001F?7\u001fu\r\u007f17\u000fqk\u001ea5L!\u0006\u001d;.\u001d\u001c";
   }

   public static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Class v(long var0) {
      Class var3 = null;
      int var2 = u(var0);
      Object var4 = m[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(n[var2]);
            m[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field w(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = v(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = k(var10, var8, var9);
            if (var11 != null) {
               m[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = l(var12[var13], var8, var9);
                  if (var11 != null) {
                     m[var2] = var11;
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
               var10 = v(168511364716879L);
            }
         }
      }
   }

   public static int u(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (n[var2] != null) {
         return var2;
      } else {
         Object var3 = m[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 49;
               case 2 -> 40;
               case 3 -> 11;
               case 4 -> 41;
               case 5 -> 52;
               case 6 -> 55;
               case 7 -> 2;
               case 8 -> 21;
               case 9 -> 46;
               case 10 -> 9;
               case 11 -> 33;
               case 12 -> 28;
               case 13 -> 63;
               case 14 -> 17;
               case 15 -> 56;
               case 16 -> 45;
               case 17 -> 1;
               case 18 -> 6;
               case 19 -> 0;
               case 20 -> 18;
               case 21 -> 53;
               case 22 -> 4;
               case 23 -> 50;
               case 24 -> 23;
               case 25 -> 8;
               case 26 -> 10;
               case 27 -> 38;
               case 28 -> 43;
               case 29 -> 31;
               case 30 -> 60;
               case 31 -> 35;
               case 32 -> 20;
               case 33 -> 36;
               case 34 -> 27;
               case 35 -> 30;
               case 36 -> 59;
               case 37 -> 39;
               case 38 -> 37;
               case 39 -> 13;
               case 40 -> 7;
               case 41 -> 22;
               case 42 -> 12;
               case 43 -> 24;
               case 44 -> 3;
               case 45 -> 19;
               case 46 -> 54;
               case 47 -> 14;
               case 48 -> 34;
               case 49 -> 15;
               case 50 -> 61;
               case 51 -> 5;
               case 52 -> 25;
               case 53 -> 16;
               case 54 -> 42;
               case 55 -> 32;
               case 56 -> 29;
               case 57 -> 62;
               case 58 -> 48;
               case 59 -> 44;
               case 60 -> 26;
               case 61 -> 51;
               case 62 -> 57;
               default -> 58;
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

            n[var2] = new String(var10);
            return var2;
         }
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 28687
      // 004: ldc2_w 3484060518298967143
      // 007: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 00a: sipush 14858
      // 00d: ldc2_w 1293472388353136250
      // 010: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 013: iushr
      // 014: sipush 24153
      // 017: ldc2_w 2975670044892000819
      // 01a: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 01d: sipush 3452
      // 020: ldc2_w 5199293703874814222
      // 023: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 026: ishl
      // 027: ior
      // 028: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02b: bipush 3
      // 02c: ishl
      // 02d: ixor
      // 02e: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 031: sipush 11778
      // 034: ldc2_w 2759016127932334715
      // 037: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 03a: iand
      // 03b: isub
      // 03c: sipush 18937
      // 03f: ldc2_w 183308703498069411
      // 042: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 045: iushr
      // 046: sipush 24153
      // 049: ldc2_w 2975670044892000819
      // 04c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 04f: sipush 16138
      // 052: ldc2_w 8398254871855960957
      // 055: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 058: iushr
      // 059: sipush 24153
      // 05c: ldc2_w 2975670044892000819
      // 05f: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 062: sipush 3343
      // 065: ldc2_w 6148643994497556851
      // 068: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 06b: ishl
      // 06c: ior
      // 06d: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 070: bipush 3
      // 071: ishl
      // 072: ixor
      // 073: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 076: sipush 11778
      // 079: ldc2_w 2759016127932334715
      // 07c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 07f: iand
      // 080: isub
      // 081: sipush 3077
      // 084: ldc2_w 4610721823912042604
      // 087: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 08a: ishl
      // 08b: ior
      // 08c: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08f: sipush 21406
      // 092: ldc2_w 2847483799243358207
      // 095: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 098: iushr
      // 099: ixor
      // 09a: ldc2_w 3842586347847027
      // 09d: invokedynamic þ (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a5: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0a8: ldc2_w 2900980369919615
      // 0ab: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: getfield net/minecraft/util/math/Box.field_1322 D
      // 0b3: ldc2_w 3635946883765264
      // 0b6: invokedynamic ø (DJ)J bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: l2f
      // 0bc: fstore 2
      // 0bd: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0c3: ldc2_w 2900980369919615
      // 0c6: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: fload 2
      // 0cc: f2d
      // 0cd: ldc2_w 4316606363693312
      // 0d0: invokedynamic þ (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: fload 2
      // 0d6: f2d
      // 0d7: ldc2_w 6224431685521798
      // 0da: invokedynamic þ (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: sipush 28062
      // 0e2: ldc2_w 5167475852862575996
      // 0e5: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 0e8: ldc2_w 4729050973916642
      // 0eb: invokedynamic ø (JJ)D bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: dconst_0
      // 0f1: sipush 532
      // 0f4: ldc2_w 5328058579615562485
      // 0f7: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 0fa: ldc2_w 4729050973916642
      // 0fd: invokedynamic ø (JJ)D bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w 5613988054548720
      // 105: invokedynamic þ (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: astore 3
      // 10b: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 10e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 111: ldc2_w 3908493024179954
      // 114: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ifeq 145
      // 11c: aload 0
      // 11d: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$hGgwHc26SspjvcDOjFOct0IfzR0723bRKErRSZ1Td1LPkAWrDuEgmuteSUWVDozQOZceaEIQcHn474S17CtrOZzSEjCE0HOQ4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 120: ldc2_w 6266581142889291
      // 123: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast java/lang/Boolean
      // 12b: ldc2_w 6612906381106054
      // 12e: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ifne 145
      // 136: goto 13d
      // 139: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13c: athrow
      // 13d: bipush 1
      // 13e: goto 146
      // 141: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 144: athrow
      // 145: bipush 0
      // 146: istore 4
      // 148: sipush 4506
      // 14b: ldc2_w 3586166061811744247
      // 14e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 151: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 154: sipush 11778
      // 157: ldc2_w 2759016127932334715
      // 15a: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 15d: iand
      // 15e: ixor
      // 15f: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 162: sipush 10753
      // 165: ldc2_w 935566608981952110
      // 168: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 16b: ishr
      // 16c: sipush 11778
      // 16f: ldc2_w 2759016127932334715
      // 172: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 175: iand
      // 176: isub
      // 177: ldc2_w 6462721079601413
      // 17a: invokedynamic ø (IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: sipush 23292
      // 182: ldc2_w 5138695389303961244
      // 185: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 188: sipush 10753
      // 18b: ldc2_w 935566608981952110
      // 18e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 191: iushr
      // 192: sipush 11778
      // 195: ldc2_w 2759016127932334715
      // 198: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 19b: iand
      // 19c: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19f: sipush 10753
      // 1a2: ldc2_w 935566608981952110
      // 1a5: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1a8: iushr
      // 1a9: sipush 11778
      // 1ac: ldc2_w 2759016127932334715
      // 1af: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1b2: iand
      // 1b3: ixor
      // 1b4: sipush 10753
      // 1b7: ldc2_w 935566608981952110
      // 1ba: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1bd: ishl
      // 1be: sipush 24359
      // 1c1: ldc2_w 2800861056977105729
      // 1c4: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1c7: sipush 11778
      // 1ca: ldc2_w 2759016127932334715
      // 1cd: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1d0: iand
      // 1d1: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d4: sipush 11778
      // 1d7: ldc2_w 2759016127932334715
      // 1da: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1dd: iand
      // 1de: isub
      // 1df: sipush 11778
      // 1e2: ldc2_w 2759016127932334715
      // 1e5: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1e8: iand
      // 1e9: ior
      // 1ea: ldc2_w 3072422104090457
      // 1ed: invokedynamic ø (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: ifeq 21e
      // 1f5: aload 0
      // 1f6: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$nYnuuJsGyXWBV6V2XpxTMErLEB7YCdcyUw1GM7B0MYw9JUhInqpmKr2xp8D3iaMaPYPsfObhrbkOG7lv6Sg0YLFb8AGwZNBIq Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1f9: ldc2_w 6266581142889291
      // 1fc: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: checkcast java/lang/Boolean
      // 204: ldc2_w 6612906381106054
      // 207: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ifne 21e
      // 20f: goto 216
      // 212: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 215: athrow
      // 216: bipush 1
      // 217: goto 21f
      // 21a: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 21d: athrow
      // 21e: bipush 0
      // 21f: istore 5
      // 221: iload 5
      // 223: ifne 232
      // 226: iload 4
      // 228: ifeq 237
      // 22b: goto 232
      // 22e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 231: athrow
      // 232: return
      // 233: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 236: athrow
      // 237: aload 3
      // 238: ldc2_w 3957374902370400
      // 23b: invokedynamic ø (Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, net/minecraft/util/math/BlockPos.method_10062 ()Lnet/minecraft/util/math/BlockPos;, (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos; ]
      // 245: ldc2_w 4597205230667865
      // 248: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 0
      // 24e: invokedynamic test (Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$FKzYq6WxUBITt44akNhEeqO8GUim57EVieKu1jHTcEm2TdtebYtfT8NxbtyKgt73I2tx9EixPiHwOs6dPaEbjXymaYxum6S86 (Lnet/minecraft/util/math/BlockPos;)Z, (Lnet/minecraft/util/math/BlockPos;)Z ]
      // 253: ldc2_w 3164511282116816
      // 256: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: aload 0
      // 25c: invokedynamic test (Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk (Lnet/minecraft/util/math/BlockPos;)Z, (Lnet/minecraft/util/math/BlockPos;)Z ]
      // 261: ldc2_w 3164511282116816
      // 264: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: aload 0
      // 26a: invokedynamic accept (Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA (Lnet/minecraft/util/math/BlockPos;)V, (Lnet/minecraft/util/math/BlockPos;)V ]
      // 26f: ldc2_w 5461999150260934
      // 272: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: aload 0
      // 278: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l Ljava/util/Map;
      // 27b: ldc2_w 4887591156977336
      // 27e: invokedynamic þ (Ljava/lang/Object;J)Ljava/util/Set; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: ldc2_w 2877913951724755
      // 286: invokedynamic þ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: astore 6
      // 28d: aload 6
      // 28f: ldc2_w 5848485674964183
      // 292: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: ifeq 4e3
      // 29a: aload 6
      // 29c: ldc2_w 4240387007831862
      // 29f: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: checkcast java/util/Map$Entry
      // 2a7: astore 7
      // 2a9: aload 7
      // 2ab: ldc2_w 3234777630309850
      // 2ae: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: checkcast net/minecraft/util/math/BlockPos
      // 2b6: astore 8
      // 2b8: aload 7
      // 2ba: ldc2_w 5555310836226825
      // 2bd: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: checkcast me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk
      // 2c5: astore 9
      // 2c7: new me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // 2ca: dup
      // 2cb: aload 8
      // 2cd: aload 0
      // 2ce: aload 8
      // 2d0: sipush 5716
      // 2d3: ldc2_w 2647767579878996524
      // 2d6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 2d9: sipush 20005
      // 2dc: ldc2_w 5509493953434509908
      // 2df: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 2e2: iushr
      // 2e3: sipush 3981
      // 2e6: ldc2_w 5972805543398810606
      // 2e9: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 2ec: iand
      // 2ed: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f0: sipush 26905
      // 2f3: ldc2_w 3549263838762747209
      // 2f6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 2f9: iand
      // 2fa: ixor
      // 2fb: sipush 20005
      // 2fe: ldc2_w 5509493953434509908
      // 301: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 304: ishl
      // 305: sipush 24568
      // 308: ldc2_w 1585285311788839814
      // 30b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 30e: sipush 10753
      // 311: ldc2_w 935566608981952110
      // 314: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 317: iushr
      // 318: sipush 26905
      // 31b: ldc2_w 3549263838762747209
      // 31e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 321: iand
      // 322: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 325: sipush 21406
      // 328: ldc2_w 2847483799243358207
      // 32b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 32e: iushr
      // 32f: sipush 26905
      // 332: ldc2_w 3549263838762747209
      // 335: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 338: iand
      // 339: ixor
      // 33a: sipush 10753
      // 33d: ldc2_w 935566608981952110
      // 340: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 343: ishl
      // 344: ior
      // 345: sipush 24568
      // 348: ldc2_w 1585285311788839814
      // 34b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 34e: sipush 21406
      // 351: ldc2_w 2847483799243358207
      // 354: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 357: iushr
      // 358: sipush 26905
      // 35b: ldc2_w 3549263838762747209
      // 35e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 361: iand
      // 362: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 365: sipush 10753
      // 368: ldc2_w 935566608981952110
      // 36b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 36e: iushr
      // 36f: sipush 26905
      // 372: ldc2_w 3549263838762747209
      // 375: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 378: iand
      // 379: ixor
      // 37a: sipush 21406
      // 37d: ldc2_w 2847483799243358207
      // 380: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 383: ishl
      // 384: ior
      // 385: sipush 24568
      // 388: ldc2_w 1585285311788839814
      // 38b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 38e: sipush 26905
      // 391: ldc2_w 3549263838762747209
      // 394: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 397: iand
      // 398: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39b: sipush 20005
      // 39e: ldc2_w 5509493953434509908
      // 3a1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3a4: iushr
      // 3a5: sipush 26905
      // 3a8: ldc2_w 3549263838762747209
      // 3ab: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3ae: iand
      // 3af: ixor
      // 3b0: ior
      // 3b1: ldc2_w 5951443968390619
      // 3b4: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;IJ)Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: invokespecial me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.<init> (Lnet/minecraft/util/math/BlockPos;Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;)V
      // 3bc: astore 10
      // 3be: aload 10
      // 3c0: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$NVqEUAFS3WBG1Txw9t4vLg4ZNSvDPCXjjPcLAM7DvMklVPvdMBPYUUrl08nYseOafjWHMBKONJjRSo7TZE1N44yQUa5QTFP1Q Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 3c3: aload 0
      // 3c4: aload 9
      // 3c6: ldc2_w 5768061991224800
      // 3c9: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/awt/Color; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: astore 11
      // 3d0: aload 0
      // 3d1: aload 8
      // 3d3: sipush 2057
      // 3d6: ldc2_w 138423551853929581
      // 3d9: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3dc: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3df: sipush 11778
      // 3e2: ldc2_w 2759016127932334715
      // 3e5: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3e8: iand
      // 3e9: ixor
      // 3ea: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3ed: sipush 10753
      // 3f0: ldc2_w 935566608981952110
      // 3f3: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3f6: ishr
      // 3f7: sipush 11778
      // 3fa: ldc2_w 2759016127932334715
      // 3fd: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 400: iand
      // 401: isub
      // 402: ldc2_w 5060656919953669
      // 405: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: astore 12
      // 40c: aload 1
      // 40d: ldc2_w 3581797743479485
      // 410: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/client/util/math/MatrixStack; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: aload 12
      // 417: aload 10
      // 419: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$YTNas7XfqAh6406YspMSUUgh3FdhfDymsoz88QvmAW3BASkmL4WR6SuL9qVInrD8o7hEr2nrpR7MIqQYEyIeSj84acL2HWjQb Lnet/minecraft/util/math/BlockPos;
      // 41c: ldc2_w 3258852248669658
      // 41f: invokedynamic þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: i2d
      // 425: ldc2_w 6224431685521798
      // 428: invokedynamic þ (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: aload 11
      // 42f: invokestatic me/mioclient/m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/math/Box;Ljava/awt/Color;)V
      // 432: aload 0
      // 433: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$84LYy1oWfhHgdN4OQacOrEIWYrNmXYvkHtPDreBgakrjPuaCXB1XldIPVjHvz4cvwDCa7CvnCjShkh2y06OEIpVG6gjSi1nLJ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 436: ldc2_w 6266581142889291
      // 439: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: checkcast java/lang/Boolean
      // 441: ldc2_w 6612906381106054
      // 444: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: ifeq 4e0
      // 44c: aload 9
      // 44e: ldc2_w 4465822795673839
      // 451: invokedynamic þ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: aload 0
      // 457: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$kvB9m0aGQeBPfMe7i2rz5p9PMhjmGAo3OmwFnvAT8b3jqCukmyEzFNsSdzIhvcflmPrfHXK4Iw1NsnQwsMryDfK5XxtsL4u3L Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 45a: ldc2_w 6266581142889291
      // 45d: invokedynamic þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: checkcast java/lang/Float
      // 465: ldc2_w 3787064007900978
      // 468: invokedynamic þ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: fmul
      // 46e: fstore 13
      // 470: aload 1
      // 471: ldc2_w 3581797743479485
      // 474: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/client/util/math/MatrixStack; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: aload 12
      // 47b: aload 10
      // 47d: getfield me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$YTNas7XfqAh6406YspMSUUgh3FdhfDymsoz88QvmAW3BASkmL4WR6SuL9qVInrD8o7hEr2nrpR7MIqQYEyIeSj84acL2HWjQb Lnet/minecraft/util/math/BlockPos;
      // 480: ldc2_w 3258852248669658
      // 483: invokedynamic þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: i2d
      // 489: ldc2_w 6224431685521798
      // 48c: invokedynamic þ (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: aload 11
      // 493: fload 13
      // 495: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Ljava/awt/Color;F)Ljava/awt/Color;
      // 498: sipush 22770
      // 49b: ldc2_w 465318749413373057
      // 49e: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 4a1: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a4: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a7: bipush 1
      // 4a8: ishl
      // 4a9: ixor
      // 4aa: ixor
      // 4ab: bipush 3
      // 4ac: iushr
      // 4ad: sipush 28146
      // 4b0: ldc2_w 2327799751086129542
      // 4b3: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 4b6: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4b9: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4bc: bipush 1
      // 4bd: ishl
      // 4be: ixor
      // 4bf: ixor
      // 4c0: sipush 25855
      // 4c3: ldc2_w 8007211473251485826
      // 4c6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 4c9: ishl
      // 4ca: ior
      // 4cb: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4ce: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4d1: bipush 1
      // 4d2: iushr
      // 4d3: ixor
      // 4d4: ixor
      // 4d5: ldc2_w 4673881219032858
      // 4d8: invokedynamic ø (IJ)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dd: invokestatic me/mioclient/m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/math/Box;Ljava/awt/Color;F)V
      // 4e0: goto 28d
      // 4e3: return
   }

   public Box m$$hJejIIy30k9dvIqbtuR8qxsPXMM81zRi5PA6PBN1VI2tX7958oQjdWKfKZrxhCLDaQ8jO9PbTsDXXB5GsJgtLl2gKbBCnfwLF(BlockPos var1, int var2) {
      VoxelShape var3 = f<"þ">(
         f<"þ">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, var1, 5638074101298577L),
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687,
         var1,
         5283494924336650L
      );
      if (f<"þ">(var3, 5782469386429397L)) {
         var3 = f<"ø">(
            0.0,
            0.0,
            0.0,
            f<"ø">(c(31647, 3245697539027420021L), 4729050973916642L),
            f<"ø">(c(1417, 1114671701773827426L), 4729050973916642L),
            f<"ø">(c(1417, 1114671701773827426L), 4729050973916642L),
            6018556919397522L
         );
      }

      return f<"þ">(f<"þ">(var3, 4041997934069723L), var1, 4979357446224954L);
   }

   public boolean m$$IIZdnPWN4OUIzHUCS7SVLSgvpwboCyz161a2ICRwBI0V7TIFlu3BALprZ8VlzUH1pDnvoOtajj7XGQgVOSeIlUSoTFv8MFQqt(BlockPos var1, int var2) {
      try {
         if (f<"ø">(
               var1,
               (
                        (
                                 (b(7110, 8258058055400077226L) ^ b(22449, 3887870677634677734L)) >>> 5
                                    | (b(11860, 6853623879067042362L) ^ b(3326, 4013402431545942149L)) << b(4652, 7292932743620804182L)
                              )
                              + (var2 & 3)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 2 << b(18513, 8367662784593945658L)
                     )
                     - (var2 & 1 << b(10109, 7774290338205666094L))
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 1 << b(1283, 7000712565746706790L),
               4390510891536473L
            )
            != Blocks.field_9987) {
            return true;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return false;
   }

   public static String m$$KD5m6UbaCNlXWQP5ya1MqsTM6kKbYovccbaNs60ksA6RRj8wPyRXkhEhWN6RtizX46jOL5OpeCpll3kokN5Y29hAyoUi7Wgum(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-110, -100, -85, 92, -38, 122, 85, -27, -40, 39, -82, 70, 92, 52};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3(
      BlockPos param1, int param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: sipush 24355
      // 004: ldc2_w 65396255738229621
      // 007: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 00a: sipush 3326
      // 00d: ldc2_w 4013402431545942149
      // 010: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 013: ixor
      // 014: bipush 5
      // 015: iushr
      // 016: sipush 8758
      // 019: ldc2_w 6320462074110447171
      // 01c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 01f: sipush 3326
      // 022: ldc2_w 4013402431545942149
      // 025: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 028: ixor
      // 029: sipush 30978
      // 02c: ldc2_w 3760246137548756313
      // 02f: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 032: ishl
      // 033: ior
      // 034: iload 2
      // 035: bipush 3
      // 036: iand
      // 037: iadd
      // 038: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03b: bipush 2
      // 03c: sipush 21406
      // 03f: ldc2_w 2847483799243358207
      // 042: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 045: ishl
      // 046: iand
      // 047: ixor
      // 048: iload 2
      // 049: bipush 1
      // 04a: sipush 10753
      // 04d: ldc2_w 935566608981952110
      // 050: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 053: ishl
      // 054: iand
      // 055: isub
      // 056: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 059: bipush 1
      // 05a: sipush 20005
      // 05d: ldc2_w 5509493953434509908
      // 060: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 063: ishl
      // 064: iand
      // 065: ixor
      // 066: ldc2_w 4517355412716331
      // 069: invokedynamic ø (Ljava/lang/Object;IJ)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 6489899783944755
      // 071: invokedynamic þ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: sipush 6148
      // 079: ldc2_w 4496549568034840808
      // 07c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 07f: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 082: sipush 21406
      // 085: ldc2_w 2847483799243358207
      // 088: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 08b: ishl
      // 08c: i2l
      // 08d: lxor
      // 08e: iload 2
      // 08f: sipush 21406
      // 092: ldc2_w 2847483799243358207
      // 095: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 098: iushr
      // 099: i2l
      // 09a: lxor
      // 09b: l2i
      // 09c: ldc2_w 4673881219032858
      // 09f: invokedynamic ø (IJ)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: fcmpl
      // 0a5: iflt 0b0
      // 0a8: bipush 1
      // 0a9: goto 0b1
      // 0ac: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0af: athrow
      // 0b0: bipush 0
      // 0b1: istore 3
      // 0b2: aload 1
      // 0b3: ldc2_w 4835447552554423
      // 0b6: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: sipush 6764
      // 0be: ldc2_w 8019492302451881491
      // 0c1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 0c4: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c7: bipush 4
      // 0c8: ishl
      // 0c9: ixor
      // 0ca: iload 2
      // 0cb: iadd
      // 0cc: bipush 5
      // 0cd: iushr
      // 0ce: sipush 7065
      // 0d1: ldc2_w 6705328653438236670
      // 0d4: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 0d7: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0da: bipush 4
      // 0db: ishl
      // 0dc: ixor
      // 0dd: iload 2
      // 0de: iadd
      // 0df: sipush 30978
      // 0e2: ldc2_w 3760246137548756313
      // 0e5: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 0e8: ishl
      // 0e9: ior
      // 0ea: iload 2
      // 0eb: sipush 21406
      // 0ee: ldc2_w 2847483799243358207
      // 0f1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 0f4: iushr
      // 0f5: ixor
      // 0f6: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f9: isub
      // 0fa: ldc2_w 3072422104090457
      // 0fd: invokedynamic ø (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ifeq 17d
      // 105: iload 3
      // 106: ifeq 17d
      // 109: goto 110
      // 10c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10f: athrow
      // 110: aload 1
      // 111: ldc2_w 4835447552554423
      // 114: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: sipush 18316
      // 11c: ldc2_w 7806707683055009635
      // 11f: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 122: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 125: sipush 21406
      // 128: ldc2_w 2847483799243358207
      // 12b: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 12e: ishl
      // 12f: i2l
      // 130: lxor
      // 131: iload 2
      // 132: sipush 21406
      // 135: ldc2_w 2847483799243358207
      // 138: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 13b: iushr
      // 13c: i2l
      // 13d: lxor
      // 13e: l2i
      // 13f: ldc2_w 4517355412716331
      // 142: invokedynamic ø (Ljava/lang/Object;IJ)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w 6489899783944755
      // 14a: invokedynamic þ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: sipush 27825
      // 152: ldc2_w 7112831477594079460
      // 155: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 158: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15b: iload 2
      // 15c: iand
      // 15d: ixor
      // 15e: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 161: iload 2
      // 162: ixor
      // 163: isub
      // 164: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 167: iload 2
      // 168: ior
      // 169: ixor
      // 16a: ldc2_w 4673881219032858
      // 16d: invokedynamic ø (IJ)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: fcmpg
      // 173: ifge 185
      // 176: goto 17d
      // 179: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 17c: athrow
      // 17d: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$cIDCBFgtqAoSVBrMfdpjhnewg8mNNImdQJHrEFlSRepL9v3BVD3JWRTutkkIhHvtYG6JjuPIdWv9XpteehYDJzyv5jeMkUVdG Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 180: areturn
      // 181: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 184: athrow
      // 185: aload 0
      // 186: aload 1
      // 187: sipush 23509
      // 18a: ldc2_w 1019742128117867317
      // 18d: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 190: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 193: sipush 21406
      // 196: ldc2_w 2847483799243358207
      // 199: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 19c: ishl
      // 19d: i2l
      // 19e: lxor
      // 19f: iload 2
      // 1a0: sipush 21406
      // 1a3: ldc2_w 2847483799243358207
      // 1a6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1a9: iushr
      // 1aa: i2l
      // 1ab: lxor
      // 1ac: l2i
      // 1ad: ldc2_w 4204953075984171
      // 1b0: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ifne 1fa
      // 1b8: aload 0
      // 1b9: aload 1
      // 1ba: ldc2_w 4835447552554423
      // 1bd: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: sipush 25264
      // 1c5: ldc2_w 5750990396272826969
      // 1c8: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 1cb: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ce: sipush 21406
      // 1d1: ldc2_w 2847483799243358207
      // 1d4: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1d7: ishl
      // 1d8: i2l
      // 1d9: lxor
      // 1da: iload 2
      // 1db: sipush 21406
      // 1de: ldc2_w 2847483799243358207
      // 1e1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 1e4: iushr
      // 1e5: i2l
      // 1e6: lxor
      // 1e7: l2i
      // 1e8: ldc2_w 4204953075984171
      // 1eb: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ifeq 202
      // 1f3: goto 1fa
      // 1f6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1f9: athrow
      // 1fa: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$BAHufxVgmqItPBX38qOUtLapZuEpC9tWXdrEjuVmQcLRML4baMYZ2dgMAqW9vIiwjtjvUA4oMKvymrdbnE3cZjHmGvFF5VQzQ Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 1fd: areturn
      // 1fe: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 201: athrow
      // 202: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$4wjvRfM2Lpg6WK55PvmSyD9J0I6z5mTI0Txfaz189tJCX0XdQ5AE12SBACbo4iXGcu73bgAEgg7KCNPjFAN6xfuYhe5oRo0mO Lme/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 205: areturn
   }

   public boolean m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk(BlockPos var1) {
      try {
         if (!f<"þ">(
            f<"þ">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2900980369919615L),
            f<"þ">(new Box(var1), f<"ø">(c(28700, 8318672868942137586L), 4729050973916642L), 3310970615240731L),
            5383442745702537L
         )) {
            return true;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return false;
   }

   public boolean m$$FKzYq6WxUBITt44akNhEeqO8GUim57EVieKu1jHTcEm2TdtebYtfT8NxbtyKgt73I2tx9EixPiHwOs6dPaEbjXymaYxum6S86(BlockPos param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 06: aload 1
      // 07: ldc2_w 5638074101298577
      // 0a: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 2
      // 10: aload 2
      // 11: ldc2_w 3483888119776597
      // 14: invokedynamic þ (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ldc2_w 6489899783944755
      // 1c: invokedynamic þ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: sipush 21237
      // 24: ldc2_w 649189800419917463
      // 27: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 2a: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2d: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30: bipush 1
      // 31: ishl
      // 32: ixor
      // 33: ixor
      // 34: bipush 3
      // 35: iushr
      // 36: sipush 26709
      // 39: ldc2_w 5377433685550810119
      // 3c: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 3f: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 42: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 45: bipush 1
      // 46: ishl
      // 47: ixor
      // 48: ixor
      // 49: sipush 25626
      // 4c: ldc2_w 1418748520381171787
      // 4f: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 52: ishl
      // 53: ior
      // 54: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 57: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5a: bipush 1
      // 5b: iushr
      // 5c: ixor
      // 5d: ixor
      // 5e: ldc2_w 4673881219032858
      // 61: invokedynamic ø (IJ)F bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: fcmpl
      // 67: iflt f3
      // 6a: aload 1
      // 6b: sipush 19645
      // 6e: ldc2_w 5765534411088163925
      // 71: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // 74: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77: sipush 16579
      // 7a: ldc2_w 4171011690776718487
      // 7d: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 80: iand
      // 81: i2l
      // 82: lsub
      // 83: l2i
      // 84: sipush 11778
      // 87: ldc2_w 2759016127932334715
      // 8a: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 8d: iand
      // 8e: sipush 10753
      // 91: ldc2_w 935566608981952110
      // 94: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // 97: ishl
      // 98: getstatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9b: sipush 10753
      // 9e: ldc2_w 935566608981952110
      // a1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // a4: iushr
      // a5: sipush 11778
      // a8: ldc2_w 2759016127932334715
      // ab: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // ae: iand
      // af: i2l
      // b0: sipush 5921
      // b3: ldc2_w 7472213533569888194
      // b6: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.c (IJ)J
      // b9: lsub
      // ba: l2i
      // bb: sipush 11778
      // be: ldc2_w 2759016127932334715
      // c1: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.b (IJ)I
      // c4: iand
      // c5: ior
      // c6: ldc2_w 3072422104090457
      // c9: invokedynamic ø (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: ifeq f3
      // d1: goto d8
      // d4: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d7: athrow
      // d8: aload 2
      // d9: ldc2_w 3705726144110390
      // dc: invokedynamic þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: ifne f3
      // e4: goto eb
      // e7: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // ea: athrow
      // eb: bipush 1
      // ec: goto f4
      // ef: invokestatic me/mioclient/m$$dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // f2: athrow
      // f3: bipush 0
      // f4: ireturn
   }

   public void m$$AffBgGekpRxJYpuyBnWdMmaQCY9kpzVOiqbQ40aQX1FnuKOVLBhThgvZ7VEXDeVzrZ6Knqosa8ZR1pPdXb8yGRX0yQO57sg94(int var1) {
      f<"þ">(
         f<"þ">(this.m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l, 4887591156977336L),
         (Predicate<Entry>)var0 -> {
            try {
               if (f<"ø">(6094806550228062L)
                  > f<"þ">(
                     (me.mioclient.m..dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk)f<"þ">(
                        var0, 5555310836226825L
                     ),
                     4145589709789513L
                  )) {
                  return true;
               }
            } catch (InvalidIdentifierException var1x) {
               throw a(var1x);
            }

            return false;
         },
         5157672907980544L
      );
   }

   public void m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA(BlockPos var1) {
      me.mioclient.m..dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var2 = (me.mioclient.m..dP1slNfusXHTxRvMAbonDTBY9GM7r4yLBzphW4o8zPfYQ6v0ly78NFayfjFJnofY2XGds7TbGxdQl3uijFET6iyuhwdec8T0V.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk)f<"þ">(
         this.m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l,
         var1,
         f<"ø">(5227151498441693L),
         6135356448212662L
      );
      f<"þ">(
         this.m$$aw9h052gJzbwbMoB3SCQGty1dzqpxEPGVBDjXw27YgBGkknHRw4hxIOxV8kC00AcYEvbejF4mTJYKiaqk4ZZCDJNo0csXNg9l,
         var1,
         f<"þ">(var2, 2984049527904148L),
         5085986808666872L
      );
   }
}
