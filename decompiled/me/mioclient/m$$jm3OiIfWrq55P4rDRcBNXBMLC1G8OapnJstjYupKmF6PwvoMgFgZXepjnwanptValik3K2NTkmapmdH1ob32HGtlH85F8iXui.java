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
import me.mioclient.m..0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
import me.mioclient.m..73L8Db0hHWffjiy9N1wTSqCFRBBRp0iTvyWbwgOP2fQ7urVuGlfZ2E04MRQnWGyNOT11H3pr6yQJt09lyqfCZfC7mOI5j31YV;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..G96MWH4mQDnI5lpM3KHPhCkJexXbJjzZ284oaupNY3CbutkAIBNkXTzlSeJNsQcbJNnE2jra9kQjN8oHlpESO4y1n6il8WIt7;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd;
import me.mioclient.m..npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO;
import me.mioclient.m..tadIc0miU0GKBGnr1k1V3uZPkzWZ8ycs8gFfAukzGwOYX6BbJEAEsPzp9YUiQwAcqONxpAF7Fhp9zmmuG9IqxQqwzC6RyjyE2;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui
   extends G96MWH4mQDnI5lpM3KHPhCkJexXbJjzZ284oaupNY3CbutkAIBNkXTzlSeJNsQcbJNnE2jra9kQjN8oHlpESO4y1n6il8WIt7 {
   public static final 73L8Db0hHWffjiy9N1wTSqCFRBBRp0iTvyWbwgOP2fQ7urVuGlfZ2E04MRQnWGyNOT11H3pr6yQJt09lyqfCZfC7mOI5j31YV m$$u9mLO7827bwBYrXPP4Y3ATD58kwpy2SkZs6Bx3XlRGj76xZfutuSzN7Nb4u5NuZOWIPPNhsxMZK3kovfHVCSOTqRFU51R2por;
   public static bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8;
   public Vec3d m$$3CNKTZNCCgK1qu3EPSr6JGYfQZMGGECM1Jk5OldBaCWAEWjypdEJ8816QnMe8t5uqaWvVFoSFQAsV8H56jNZ48zOLyQ0lvXbf = Vec3d.field_1353;
   public int m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN;
   public double m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8;
   public long m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6;
   public long m$$TVqVEry1nha8HIP2TkCnywuanZZP0lA5FA1snJBbZtABptiDoFCRkBQwSwnhJwGAH7ZIH7J72T0z9MBDeP75kFKxjamBLeJ6b;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] i = new Object[96];
   public static final String[] j = new String[96];

   public m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui(
      0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh var1
   ) {
      super(var1);
   }

   static {
      c();
      long var8 = 762755372811900748L;
      long[] var14 = new long[108];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"H1QRA97CPaEiDth95aUx",966043969>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"RI0TNIRxmxURYSSJT0sg",1117908854>()
            );
         long[] var10000 = var14;
         var10001 = var11++;
         long var10002 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var30 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var30;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[108];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        24211, 2015330059501327394L
                     );
                     long var0 = 202490929323587562L;
                     long[] var6 = new long[29];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"F9beMF04IdnxuzNDeTeh",1843228934>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"Xmdp5EuT5FkHevJYSzRH",1646108137>()
                           );
                        var10000 = var6;
                        var21 = var3++;
                        var10002 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var30 = var10002 ^ var0;
                           switch (var10003) {
                              case 0:
                                 var10000[var21] = var30;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Long[29];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = c<"P">(
                                       b(19051, 2682671171351203823L), 6531660836827674L
                                    );
                                    m$$u9mLO7827bwBYrXPP4Y3ATD58kwpy2SkZs6Bx3XlRGj76xZfutuSzN7Nb4u5NuZOWIPPNhsxMZK3kovfHVCSOTqRFU51R2por = (73L8Db0hHWffjiy9N1wTSqCFRBBRp0iTvyWbwgOP2fQ7urVuGlfZ2E04MRQnWGyNOT11H3pr6yQJt09lyqfCZfC7mOI5j31YV)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          73L8Db0hHWffjiy9N1wTSqCFRBBRp0iTvyWbwgOP2fQ7urVuGlfZ2E04MRQnWGyNOT11H3pr6yQJt09lyqfCZfC7mOI5j31YV.class
                                       );
                                    m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 = (bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"WROiIKTv3ajVVGCyilOn",1933967833>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"kOPwWulOpWPPLezdBFVV",1030232794>()
                              );
                           var10000 = var6;
                           var21 = var3++;
                           var10002 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var30;
                  if (var10 < var13) {
                     continue label38;
                  }

                  var13 = (var12 = (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"zRIWBTNpzaCbLo9W5S54",921240309>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT<"IlEtjDXueiBaPIrRIfsp",281058052>()
               );
            var10000 = var14;
            var10001 = var11++;
            var10002 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10003 = 0;
         }
      }
   }

   public static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static int i(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (j[var2] != null) {
         return var2;
      } else {
         Object var3 = i[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 20;
               case 2 -> 31;
               case 3 -> 58;
               case 4 -> 9;
               case 5 -> 28;
               case 6 -> 17;
               case 7 -> 11;
               case 8 -> 52;
               case 9 -> 49;
               case 10 -> 55;
               case 11 -> 44;
               case 12 -> 45;
               case 13 -> 5;
               case 14 -> 60;
               case 15 -> 50;
               case 16 -> 12;
               case 17 -> 2;
               case 18 -> 1;
               case 19 -> 43;
               case 20 -> 23;
               case 21 -> 26;
               case 22 -> 41;
               case 23 -> 59;
               case 24 -> 29;
               case 25 -> 46;
               case 26 -> 36;
               case 27 -> 21;
               case 28 -> 40;
               case 29 -> 18;
               case 30 -> 51;
               case 31 -> 61;
               case 32 -> 22;
               case 33 -> 37;
               case 34 -> 7;
               case 35 -> 24;
               case 36 -> 0;
               case 37 -> 13;
               case 38 -> 34;
               case 39 -> 33;
               case 40 -> 15;
               case 41 -> 39;
               case 42 -> 62;
               case 43 -> 16;
               case 44 -> 32;
               case 45 -> 19;
               case 46 -> 30;
               case 47 -> 4;
               case 48 -> 42;
               case 49 -> 53;
               case 50 -> 38;
               case 51 -> 6;
               case 52 -> 8;
               case 53 -> 3;
               case 54 -> 14;
               case 55 -> 47;
               case 56 -> 35;
               case 57 -> 10;
               case 58 -> 25;
               case 59 -> 27;
               case 60 -> 48;
               case 61 -> 57;
               case 62 -> 54;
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

            j[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1432) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   public static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static void c() {
      i[0] = "IMXW&QBBI\u0018E\\WD";
      i[1] = double.class;
      j[1] = "java/lang/Double";
      i[2] = "S\u001f0[$sS\u001f'\u0007(|IT'\u0019(iN%vAz";
      i[3] = "Ix[p/\bGq\u001cx(\u0013\npQ967Ap\u0016N\u00043\u0012q\u0014|-\u0012Ht6k#\u0001tXAzv>N%#o\u0017\u0002c$1^\u001e?pJ,t\u00002l/\fn\u00126ED=J\u001e.\u0014I m,\u0005\u0014{\u001bd\f%LT3)0\u001e\u0012.<)\u0017\u001f\u0011Z\u0012o\u001f\u0017u*\u0019Ht\u0017\u0017H:Z3";
      i[4] = float.class;
      j[4] = "java/lang/Float";
      i[5] = int.class;
      j[5] = "java/lang/Integer";
      i[6] = "7wVt\u0007_<xG;`])sGp[";
      i[7] = "@s\u0001/C5K|\u0010`)6_p\u001b+";
      i[8] = long.class;
      j[8] = "java/lang/Long";
      i[9] = "ey/V\u007finv>\u0019\u0017i`y-";
      i[10] = "qH{N\b\\\u007fA<F\u000fG2@q\u0007\fTv\u001a9l&Y~C\u0005H\u0006vQL7b\u0004_TY\u0004k\t_R~\u001eNUA^\u001a0S1\\{G\u0013E\f[\u007fi\u0006RTwsEcu2\n$i;pYYky \u0014\u0007\u0002%\u001c\u0011L(\u0007i\u001b'G\t@oU$[5Uio\u001bR9JUN<eT";
      i[11] = "r\u000fQmnvy\u0000@\"\u000fxr\u000bDx";
      i[12] = "r;V\f\t:r;AP\u00055hpAN\u0005 o\u0001\u0015\u0016R";
      i[13] = void.class;
      j[13] = "java/lang/Void";
      i[14] = "\u0013\\hTuq\u001dU/\\rjPTb\u001dDf\n\t0c]K\u0012z\u000f~/}\u0010n(_*x'\t*Im}\b\b\u0007c%F9\u007f\u0005\u007fN+M\u0001\u0002RWz$q/\u0000%\\+\u000f\u001c\u000blU.L!\u000enU\u0010~\u0013X,k\u0019k/\\{,\u001c\f\u0004`Or\u0017@\u0001\u000buf-}\u0002czr\u001brtZ_";
      i[15] = "\r,M|<\u007f\u0003%\nt;dN$G5e}#\u001e5e%y\b\u001cVV\u0006@\n|\u0004h9J9xWK\u0018jY?\rx\u001bwQ\fTg\u0002v&\u0003V\u007f<D49[amz\u0012;\u0017va]S\u0013[R$@2\u0011 S?v\u0013!5C4|-9\u001a_3{\u0014\u0013/C\u0001[)\"0c;]3<+W=";
      i[16] = boolean.class;
      j[16] = "java/lang/Boolean";
      i[17] = "\u0013MJ\u0004\"W\u001dD\r\f%LPE@M!UMg\r -o\fYQ\\\u001b\f\fl6\n\tv&j)%\b\t9\u0010+\b;V4[\u0010\u0003\u0012M\u000ec\t/}h\t^\u000b$,~\u0019r<\f;R\u0010_\u0005\u0007;L(I\b\u0000 \u000b5\u001a*= U\u001fX\t\r\u0003\t\u0011JW[\u0003\u007f\nD,Q~~FA<\u001c\"";
      i[18] = "A%{fZ#O,<n]8\u0002-q/\u00054o\u000eemI\u0005\u001e\u0006`~]/v8\u0007CK\u007fm+\u001fbP6|\u0001c:P{\u0015\u0005mH}\u007fowm`Q\u0002\\,?n|\u0007`y#yAy\u007f\u0014!d\u007f>O(foY'j\u0004<H\u0000)d2\u0010^w'ax;sg\"\u001f\u0013\u001fM\u0000\u001ct-7QF";
      i[19] = "\u0013\u0005Wc5D\u0018\nF,YG\u0016\bDcu";
      i[20] = "I\u001a@\t=BG\u0013\u0007\u0001:Y\n\u0012J@3ti\u001cX/<KE\u0019X\u0017,]A4^1\u0007\u0015j=6S\u0017nQ\u001c\u001a0fwaO7];AF\u0010W,=}\u0017I$\u0000#zr\u0012\u0004W\u000ef~>-=\u0018c~\f\u001b\b6\u0019R\fY6\u0010COK[\u0002\u0007Ws6\n2\f\u001bi2\f7dNw\u0018=&?";
      i[21] = "l\u001dRnBAb\u0014\u0015fEZ/\u0015X'\u0019{x\u00026Ebh6O\u001dlO\u0018U)\u0012Yi\u001fs\u001f\bIBmc\u001bJ;`_3\u000b7JJWX)O3yd96*;^gO+7R~\u001aT\u001c4r[KP,\u0005;\u001ayv+\u0006`gie\u0013)@nTt/>Kbdw+\u001aQi~RK61m";
      i[22] = "\f[H\u001e\u0011\t\f[_B\u001d\u0006\u0016\u0010_\\\u001d\u0013\u0011a\r\u0000MXW";
      i[23] = "\u0003\u0017\u0007]C@\b\u0018\u0016\u0012>U\u001a\u0002\u0014Q";
      i[24] = "e\\\u0019\u0011b$kU^\u0019e?&T\u0013Xa\u001fn@gOI\u0006IiT\u0010Y\"JnM\t[!No{-<\u007fbCq\u0012E3fLQ\u0004_\u001cb\rP1A:R\u0001\u00034Y\u001d^wn*C\u001fapM2y-9Qx\u001dx>kP@\u000bF|Oo\u00009G*cH\u0005\u0016D\u000e}]u\u001aR\u0000dxx\u0012M";
      i[25] = "Y;S:!uY;Df-zCpDx-oD\u0001\u0015!u*";
      i[26] = "\u001a3AP\u0013m\u001a3V\f\u001fb\u0000xV\u0012\u001fw\u0007\t\u0002JJ";
      i[27] = "%\u0005";
      i[28] = "\u0011n2\u0010\u0003\u0012\u001fgu\u0018\u0004\tRf8Y\u000b,)yr5\r,H[)\u0010?\u0013\u0014cE\u001a\u001d\u000f9yY'#\u000b42X1\u0003*LYn(\u0003N\n@*\u0007\f+OALO(\u0018HX,'\";\u0013\\/8\u00011)Bx\u001a+<.~lK=\u0015\u0015Em\u000e82\u001d9~\t\u0007)\u00193d\f^\f\u0014?m5\u0007";
      i[29] = "4uMcm_:|\nkjDw}G*3\u0003\u0015('l4X\u0011G\u0005hnY )-?sd\na HVr\u001bB\u0013>md/i4lsW\u0016@QhU\u0007,b5{C\\?JQK4\u0004\u0014B2`Sw ^,Z5\u0001\u0011#\u0013|2I\bZ\u0017>=\\ a\u0005M^V\u001a'\u000eAM\u00053#RWR";
      i[30] = "YR*U.UW[m])N\u001aZ \u001c\u0011y|GQv\u0012mcsGQ#l|\u000eH\u007f\u0002}sN7[p\tC|mO(PccVI \fv]ay$MD[oOv\u000f\\q5H5\b\r_<]\fH\u007fos\u000b\u0016[_\u0001tJw\u0002U\u0002hurursbmssbaI\u007f\b[A\u0005Tl4";
      i[31] = "O3%O;fA:bG<}\f;/\u0006\bfW?^d9q\u0013.sD\"Ka ^u\u001a=m2S@axXg=M5mv\u001bOF?:\u0016<YF\u001eFJ$iv\u0001qx\f\u007fG3Mr#:j*?\u0014\f^W(lf'@`\u0015s@\u0002[Z\u001b;l\u0017hP?s\u0014\u001fFd\u0003~s\"je\u001f";
      i[32] = "\u000erx?1\u0006\u0000{?76\u001dMzrv:\u0019[y\u0000>\u0017Q\u0011y\u001a\u0010a:Uy.\u0018h;\u0006na6\b9\tp\u0005b\u0013+,b\u0010\u001dh3\u0014Z#\u001d\r\u00110fc\u000b)>4uc\u00176\u000b\u0017F\u0010\u0013?\"Tx?e7!\u0010v?k(>\t/<e7(+s $ Y6@<\u00034+\u0017r:4\u0012";
      i[33] = "GD}ZPtIM:RWo\u0004Lw\u0013aaXy\u0011FrJ[oa}W+mo\u0015TWrb@<\u000fI+YC\u0001[ZLYtbG\rZ|q\u0019utQ]p4G^Rxh\u001dXRi]s=riXXbaCOwcv=djQ\u001dl\u001a\u000ei.\u001fskEnibk1^\u000er@O\"dC";
      i[34] = "\\TlY\u0013@\\T{\u0005\u001fOF\u001f{\u001b\u001fZAn*DK\u0019\u0016Rt\u0016\rZm\u0003+BO";
      i[35] = ")aB\u0005o<'h\u0005\rh'jiHLT\u001b=wU<I<+@_\u0012@b'L+11&'T*\u001cH\u0015\u000fa\r\u000bh\u0000|S\\\u0019Le\u000btY/t7\u0016r?\"0+2w[\u0002Q#\u0012G+-B8\u0016vX\u000ba!'O\u000b9b:.4\u000b-7k=F\u0001PI:\u0015p9\u0002E\u0005pS \u001bR";
      i[36] = "ub";
      i[37] = "\u0016:K\u0001<\u0007\u00183\f\t;\u001cU2AH!\t\u001f\u0016\u0006\\8\u0001.o\"'\u0017/\u0015-T\u0007d>H*?<>\u0012,\u0005]\u00156\u001bC8#\n\u0014\u001d\u0010%\"\u001b\u001a1#i'\u000e\u001f-:\u001a\u0016</\u0018B\u00060\u0005\u0004\u001f:<\u0014#\u001b\u0010\u000b\u001e#[\u0013\u0000\u000bf\u001f\u00018\u001d<f,\u001d-9\n(\u001f/c:\u00025\u001c)g";
      i[38] = "`R&U\u0011Ik\u000257\rH<b7I\tY;[9\u000bH)$\u001c6G\u0017\u0010*^w7";
      i[39] = "uo4~f  juz\u001euc)R?!J5?hi|J$`RN I/]}Wet\u001fCHIc~0yJfQR\u00005SUup\u000eK]nA`+>oB~WuT]}eY4CFY_y\u0015NfaaA\u0010xnAO\u007f\u0010i1zSmp;IkcP(GCxUtuEl\u0007$`1:j~q./8\u000f=nnp`vh pr\u00054{~b?g`9%(O<wv\",0i7|t\u0010";
      i[40] = "xKii_L*\u000bp|1Y?^y4trj\u0016-5`\u007fC t6\tNH\u0012]}uBp\u001fxbjXA;XpWR|\u0011unxdA8vt\fD^CTnWgY\fGbcUb\u000eRC\n`S\u0018&J`Za4xE~\u0006~JtAn\u0001yO~~P\fI*e0IcW,+\f\n@s\u0000gn^\u0002(J\u0017f_[t\u0002ebAF\u007fr";
      i[41] = "SidT1fWqg\u0011Id\u001a=\u001fJ-zKA\u0002WtSIL\u001fc#NpL\"V6sz/3M\fPh\u007f\u000eM)B|*8luOXp'w\u0007xm/\u0002t\"x\u007fT\u0015O)?\r@$R\u0011[yI!t.aFMbS*?Y,\u0012et0U}c~)XuMf\u007f\u0002NM}!/r}Vc/M&?\r)_E'fQa-A9{Z\u0011";
      i[42] = "\u001e|\u001cB\u00169\u0015,\u000f \u001a>_L\r^\u000e)Eu\u0003\u001cOYZ2\fP\u0010`TpM ";
      i[43] = "sMfv\u0007\u00142Xus9H.ZmrUz}\u001f7%9G-AjeKC3\\a\u0015";
      i[44] = "D\rZl1\b\u0016\u0007J/\u000b\u0010\u0001Fcjf3\u0016\u0005m{S\u000fJ,_pZ;\u001d\u0010_HB:rZfoz<j\u000bCi2\u000f]%iji\u0018G\u0007Fp:7_\u0015MmJNV(C\\B\u0019_\u001a}+G\u000ejPFwG\u000ed\u001ai~w0f\u0014U|o\tBZzIE<H'G}E\bj5M\u00110\tM\u0018WsdK\u0016R'{e\u0012J\u001aU\u007f{\u000fAj";
      i[45] = "\u0014\u00059pusFE e\u001bfS\u0010\u001dG~]0\u0006--JaBp#su^6f;K*r\u0016q.~jM\u0015uw[{JAC8*KQ/\u0001>Vz:\u0004V\u0001KyeC\u0004#E_|\u0019x\u0005KXj \f\bPxOB^\thJ>5e\u001e) B@L*YxE/d\u001c_xS\u0005x8\u0015 \u007f\u001fN7wt=D\u0004G\u007fud\u0018L5{ky\u0013<";
      i[46] = "D\u0000\"&%AL\u0010%+_FM\u00157Ld\u0014\u0014LOq1JM\u0000=u/WFp";
      i[47] = "2~\u0006C/\\1?\u001eM\u001fDsk\u0012YnN\u0012\u0017[~nn#|>@f~dw\u0006Dz^o\u001b+[vXf\r\rEXP\u001b\u000e[F!q\u0016-\u001et^F2\f[b%qo8=\u0014{M1\u0016\u001b\u001c}\u001f=8\u000f\u001eCC%.[`OL`8=v[l\u0012.\u0012]d\u001f9\fXt/~n\tP$%Q!x\u0005]p\u001f?z`E'Fg}P\u001ay\u0018aG\u001eZ`Q>~\u0010\u0018!!''\u001bAt\u001e5y\u001bD\u001f";
      i[48] = "nN$Gv{5_)P\u0018)4UpJF.4Ot6\"7.\r|Owy0\u000f\u0019";
      i[49] = "@-E#o\u001b\u00018V&QG\u001d:N'=uIv\u0011q`\"I>_|m]\u001c~U*Q\u0013N<A{`DA-P@";
      i[50] = "d\u007f\tt\u001bDf%^k*Z/3\u001c`NSEM1LqOCnVGN@2T\u0017g\u0011NEM^Qx\u000frx,0fEdm\u00150oSzg\u000bN\u0012GY/\u000ft\u0011m\\s(K\u0016Y2/\"isYH@77L~BM<\u007f\u001bYiQ\u00124QyAE%CSs: +HE\u0002dP\u0003\u000eTA|o\u000f7Z\u0003=\u001f";
      i[51] = "w@/Sxbu\u001axLIb}\\\u0019)7goP)\u00109%. y\u00173v+\u0011.\u0018\"g\u0010";
      i[52] = "\b\u0003*\u0003FY\r\u0006w_(\\YB}\u0014SK~Ml\u0003S&\u000f@p\u001cXD[\u0002+V(\u001dH\\b\u001eJI\n\u0007(n";
      i[53] = "F#B=`q\u0014)R~Zi\u0003hM\u0005>kv\u0006\u0007\u000e3Kn\bA\u0002\u0007u\u0013\u0019c#\u0018ta\u001f\u0007y>4J\u000fO \u0005M_+d\u0010\u001bGb6Y*9}V!S.aAO\u001e\u007f%\u0015jr\u000eN0+rf\u000e^\ngtCy\u0004;+]\u0014{[\u0007\u000bLJ-_\u0019:l~\u0004\u0007,\u0016}w?t@apO6O\"52\u0014|?*4kH4M.*vCD";
      i[54] = "J\f0\u0019\u0002\f\u0017R;\u000br\r\u0002\u0011b$3St\u0003\u0004\u000b\u001eQ\u0014\u0005\u001c#/$m^\u001e-OROp\u001d\u0010,5k^(,.\u0001i`=\u001b\u0019\u0007^Q>=/W\u0016c3:\u001d\t\\\u0002\u0003$\u0017Pl`6\u000b59\u0012O\u0010\u001c\u000e\u000bP\f\u0010\u0003KST\u0007a\fI\u0014\u001e\f\u0010$0\ntw4=M7wb\u0012`I\u0014NO)\u0002\u001dV\u0015\u0005Y\n\u001c\u000fIM+\u000e\u0002\u0012B=";
      i[55] = ",=|Ql\u001f2o<X]\u000e2]&Q2\u000b$mAT3\b.q3P-\u0015%\u0001";
      i[56] = "7u\u001b\u0012|2b5\u0011D@(cq\nI,\u001a7=Z\u0016}Mps\u0015^!t~1T.>3q}\u000b\u00170q0\r\u0014P?=o4\u001a\u0012~M7u\u001b\u0012|2b5\u0011D@";
      i[57] = "knu%#q*{f \u001d-6y~!q\u001fb5.~%H%{a6|q+9 Fc6$u\u007f\u007fmte\u0005`8b8:<nz#Hj;d)&y=4u8\u001d";
      i[58] = "\u001bq\u0010p \u0006\u0010!\u0003\u0012.\u001aH'E\u00129\u0018^1\u001e+7Z\u001fA\u0001l8\u0016@x\u000f.yf_?\u0000b&_Q}A\u0012";
      i[59] = "qI\u001f8lU$\t\u0015nPO%M\u000ec<}s\u000eT:o*6O\u0011t1\u00138\rP\u0004";
      i[60] = "\u0015YAGyEJZ@Q\u001c[O]\u001f|}CSg\u0017z{BB_\u001d6\"\u0004CC\u0014JeGSQpHb@XZIF \u0001(";
      i[61] = "JD0=\u000e?\u0011U=*`b\u0012DG-\u001cx(_C(\u0007j\b860\u0000q\u0004Zbr[;t\u0002}2_f\rW3,]\u0003";
      i[62] = "V\u0010iB]W\u0003Pc\u0014aM\u0002\u0014x\u0019\r\u007fVP#EaV\u0011\u0017h\u001fXXSV\u0018";
      i[63] = "R\u007fVM@\t\u0013jEH~U\u000fh]I\u0012gY*\u0001\u0013B0XdC\u0011\u001bI\r*]\u0013~";
      i[64] = "|\u001d\u000fnL;b\u0012\u000e50c>\u000e#OB[x^\u0005;\rDqd%zZfMy\u0002T\u0000K~\u0018\u001f@^8br\u0012j[CPS\u0012v{;\\P\u0010[BmOd\u0015KqFXa\u0019OHWxM\u001ccAD#YCnR{Mp3@rG]\u00195FzjT\u0012%a\u000bD,m\u0014f\n7uS\u000e\n\nvl\u001d\u001bs_8r\u001f~1Lf`R\u001ce\u000e=*\"O4Ji)\u0013\u0018;[x\u0012";
      i[65] = "\u0015\u001d\u0012\u0018\u0005a@\u0018S\u001c}4\u0003[H94\u0000\u0015\r\u0012\b>+m3D-Gns6\u0019=1\u0000I8`\u0000E\u0001\u001e&\u0018\u001c\u000f,]:EQ#mo:\u0019\u000f7\u0001F6p\u001880c\u000e\u0012(C3k=`\u000e\u0002\u0012\u0010Iy[!1m6DY<\u0011o\bJ[\u0003\u001ap5nP\u0010\u001cN\u0011N9E=`%oaG!QHL\u0018\u0012oOJ)Z\u00011]\u0007K\u000eCj\u0017w\u0013\u0011\u0003nJ\u000eF_\u001dl/";
      i[66] = "\u0010O\u001e\rfZ\u0001N\u001a\u0002\u001aJ\u0014\u0002!\u0013fZ\u0019~C\u0002d\u000e\u001c\u0007\u0016Lz\fyOG\bu\nH\u0018H\u0019d1";
      i[67] = "%k5\rpbw+,\u0018\u001ewb~;\u0001PN\u0003\u0011\u001b\u0007l]/1q\u0019P^7h6\u0002s{0,zR'@-<\u0017'bm) \u0010.{q\u001f#\u00172 h\u00003w\u0014DX\"c\u0014*ax\t\t\u0004%}O6\u0003(-f|t\u0003\u0007,Q,1\u001cqWQ)5*\u001a\n]nt)s:uT0\u00131h%n. ;\nq,ujKY h!iz\u000e/y0R";
      i[68] = "U \fNSdQ8\u000f\u000b+f\u001ctQzLD_hXSeE[\u0007\u000b\tMDl\u0002XLSQO\u0018\u000f\r\u0010Ob\u0012K{nOJ\u0011]\u000bL9Z'[Lg@V?ySsBM\u001eyiKek1SVlBYer\btfK\u0012g\u0005Dqz\u0006\u0007Ns~O\u0000XuIN\t\u0019RE\u0013_\u000f\u0017q5AmW?GGEsJ47\u000eWcB(UZ\u00158\bX\rEU<U!X\u000bK>0";
      i[69] = "o6[c\u0017l=vBvyy(#t^\u0014Z{5Ja9 F7Dd7Y`N\\Y\u001ee:`gC\u001c zK\u0019T\u001enxKeG\u0018b\\~K@\u0000E]MyM&L@w|C\u0003bJjE|FRDrY:AM[_h9+a_B\u0015TG|GtT:\u0016^jtBG\t^:Vj\u0006B`d}Ud\u0016\"?7%l\u0017{c\u007fWh\tfh\u000f";
      i[70] = "\u0012\u0006\u000e7Ia\f\t\u000fl59P\u0015!(z:$]:2\\\u0006\u0003dA>Z2\u0012V;\u000bR.\u0000^1(\u00048\u0000R\u000f9L$\u0019z:bI\u0002#g65r\u0018\u0017\b%\u001f\\,.y9-W:Ar2\u000e\t\u0012MD.=G\u0013Ge\u0000\u0002\u000b0ES\u0001\u0018\rb5S\u0002\u000bQ>\u0018D\r,yf _%S_2\u001b^\u000f![,\u0006U\u007fhI<\u000eI\u001d<\u000bgD9NmO3G\b\u0019b^\"|";
      i[71] = "j=K\u0002r){<O\r\u000e'/ r$W\u0019\\=c\u0017^&gnu\"D\u0005C|`0M\u001bgv\u0011GO(cpR\u0003L}i}\u0010Ar:cs\u0014-w/hH`3WzDMl?s:~qF\u0002R\u007f9RR@@\u0004son\u0005b,86\u0016\u0000bz:mQ?J/S<\u001c\f^yMK\\}e!zf\\Eb{gb,";
      i[72] = "l~\u0014tI]9>\u001e\"uG8z\u0005/\u0019un6YyD\"2;Zs\u0012@ez[+u\\+y\u0015)LRi8eq\rSi:\u001a$MY?\u0006";
      i[73] = "k\u0003B?LBbMC7|\t\u007f@x3\u0003r(LWe\u0019\u000b}\u0002Ig|C,FFaM\u0014#WWZ";
      i[74] = "?Tg\u0003\b\bm\u0014~\u0016f\u001dxAGWY\te7w[=C\u000b\u000bR\b!&:\u0016b\u0017\u001cD\u001e(u\u0002X\u001d\u000eVy\u0000\u0000\u001e=Tz-^3m<aV=%6/P\u0016\u0003\u0017&#y\u00144\u001cm\nY4<\u0016\u0011\u0016P!\u0003\u001f\u001b\u0010w\n\u0014(\u001e6|^\u001d\u0002\u0010PY\u000f\r8$7p\u001c\n@,]]f]\u00044\u001fi\u0004\tFoU\u0019\\\u0016\u0006k\b`\tX\u0018im";
      i[75] = "Uu~\\lM[m*T\u0005Y\u001a9S\u001e?pj\u007fP8orL-V.@^\u000eYR\u0015?\\Vwm\"upRpU_ogm_Q\u001bY\u0001\rln.F\r\u000f[f\u0003}Cu-y[uBI$P[\\\u0006p)q\u0018@fK,w\u001biM\tZIY:@VZh$>fK+v_TWME'e>@Vgg\u0007j\u0002\r-\u0017\u000fk[Qee\u000buFZ\u0015";
      i[76] = "U]>\u001c=\u0001\u0014H-\u0019\u0003]\bJ5\u0018oo\\\u0006jN38\\N$C?G\t\u000e.\u0015\u0003";
      i[77] = "Mi]\u0014\u0010/Sf\\Olw\u000fz~\u0017\u0011s~\u0018O\u0000UbS8T:'l~\tlL+~s<\u0017\t\u001e+\u001d1C\u001c0Wo:IKPpy:h7\fhI\nw\u0000>@_;E<4o\u001a\u0016\\NR@~+^\u001d k`\u001cc\u0002\u0006N{&mJ*[H,I\u0002RSf\u0018u\u000f5nJ\u0019ip\u0006|D1\\\u0002\u0002bY:,K\u0010rQ&N\u001fR)\u001bV\u001dN\u0016}\u0018gJA\u0007l#";
      i[78] = "St[)y\u001b\u00014B<\u0017\u000e\u0014aet{\fV\u0006\u001b-':|tysZ.|\u0016n\u0012m[i!T|X\u001a`\u000fo\u001dq5T\u0016B5)*s\u0002A\u0006}Sww@\u0002q\u0014S\n\u001f\u0013\\[Ss\u007fuKU}\u0002n!H\u0014\u0003rY\u0017.\u0002t\nJ\u0010V\u0017Ywt\u000fR)A\bU\r&\nw?TL,\u0017X?U.xU\u0003u%vg\u0015\u0007(\\#)\u000b\u0005M";
      i[79] = "\u0014`\u0016\u000fT\u0006\u0005a\u0012\u0000(\u0016\u0010- \u0019WmG!\u000fOM\u0014\u0012o\u0011M(\\C+\u001eK\u0019\u000bL:\u000fp";
      i[80] = "SKt%+\u000e\u0006\u000b~s\u0017\u0014\u0007Oe~{&S\u000b> \u0017\u000f\u0014Lux.\u0001V\r\u0005gi\u000e\u001aR<i+OjM{fg\u0010SC9'\u0017H\u0012B9%h\u001dRHo\u0019";
      i[81] = "#m(\u001a\\|+}/\u0017&{*x=p\u001d)s&EMHw*m7IVj!\u001d";
      i[82] = "7K8\u001au\u00044\n \u0014E\u001cv^,\u00004\u0016\u0017\"e'46&I\u0000\u0019<&aB8\u001d \u0006j.\u0015\u0002,\u0000c83\u001c\u0002\b\u001e;e\u001f{)\u0013\u0018 -\u0004\u001e79e;\u007f)j\r\u0003M!\u00154#%E'G8\r1G\u0019\u001b \u001be9\u0015\u0014e\r\u0003/\u00014\u0017\u001b,\u0004>G<9f-u&k<n};\u0007%\u0002?D5Edr \u0003:\t;K.A{y$\f!\r$@*N`}{B1\n:\u0001<\u0001!\u0018^\u0003;\u0006*\u0013g\ryGZ";
      i[83] = "Hx6\rVn\tm%\bh2\u0015o=\t\u0004\u0000C-aSUWBc#Q\r.\u0017-=Sh";
      i[84] = "+:_uw\u000e\"t^}GE?ylq;U2\u0005\u000e`9\u00017|[.'\u0003R4\nj(\u0005cc\u0005{9>";
      i[85] = "\tH\u0000Ja^\u0002\u0018\u0013(zY\u007f\u0015\u0000RkSHx\u0011VyNRA\u001f\u00148>M\u0006\u0010Xg\u0007CDQ(";
      i[86] = "\u0000W\u00005B\u0004\u0010Z\u0012*,\u0001\u0012\u001d\u0005%J\u00163\u0006\u001a%i\u000b\u000b\u0003\u001e3,TT\f\u0007,P\u0013\u0017\u001c\u0015H";
      i[87] = "M\u000bc\u000bZ!V\t S?}\u0001\u001c\u0012Q{[DTd\u001b`zt}>VfUMabRT(lb\u0003\u0006\u000fRlj+%VZGj$\u0017Cjnv\u001c\u001bn!\u007f\\*\u001b]bJNj\u0002[^\u001ca\u00169\u0005zah\u000b(M$m[\u00072B!`Ye;A_o_\u001f\u0015^zG~:(\u000fDN~ki_dJ[:\u0017\u0001zVP[";
      i[88] = ".VBUJ\n-\u0017Z[z\u0012oCVO\u000b\u0018\u000e?\u001fh\u000b8?TzV\u0003(x_BR\u001f\bs3oM\u0013\u000ez%IS=\u0006\u0007&\u001fPD'\n\u0005Zb;\u0010.$\u001ft@'s\u0010y\u0002\u001e\u001b->_\n\u0018I!\u0010K\b&\u00159\u0006\u001fv*\u001a|\u0010y`>:\u000e\u0006VK\u0001I%$\u001cbJ(r!\u00142\u001d\u0017$\u0015\u0015I\u001fMs\n$L\u0004\b3\u000e\u001dBFIC\u0017DI\u001f\u001c|\u0005\u001aI\u001aw";
      i[89] = " T9\fWL%QdP9Iq\u0015n\u001bB^\u001cP\u007f\u0001KC~\u0004=Z\u00013'\u0017c\u0013IQsU8Y9";
      i[90] = "}m$s\u0019>v=7\u0011\u001b?!]5o\u0001.&d;-@^9#4a\u001fg7au\u0011\u0000 8-*(\u000eby]";
      i[91] = "\u000f8\u0006tcwY<\u0013m\u000fa]|*}ks]\u0000Kflj^pDo}n0";
      i[92] = "a_7+l|?\u0013h'WC2^b'ooAN\u0013k\u001d,DH *1 `D\u0018\u0018\u0011tya\u0012l-ZzS7\u00120CC\u00177o4\"iriljYx@.\u0016\u0013q<D?4\u000eOcO\r\u0014fzBD\u0015j%d3D\u0019-\u0005^EC\u00185\u0006V_}k13ZQR\u001e$-%a\u0014\u0000Vi&hW6*.exERm+}q_09i&;/";
      i[93] = "\u0014#3fY6\u0005;$q89\u001f%.rQ5&+.bUS\u0012,-xH!\u001620s8";
      i[94] = "O8~u\u001d\u001dLyf{-\u0005\u000e-xP@\u0002c@i)\u0015\u0003\u0013mfST\n^|B\"T\u0010YYHWhP\u001bsBs\u00108k?@XkY|@\"n}_\u0013<(ut\u0002N^[|n2XqxYi,KX(pjQzkDia0rK%]V\"M}\\v\u0017\u000fakRYK\u000e]EV\u0012\u0016\u001cBshpB^\u00199\u0018xC\u0007Eqj|]\u001aN\u0001";
      i[95] = "\u001aGZ\u0006\u001dW\u0000N\u0003\u000bxRP\u0004:\u0002Gm\u0006\u0012\u0000T\u001am\u0017M:sFn\u001cp\u0015j\u0003S,n t\u0005Y\u0003T\"[7u3\u0018;h\u0013W=f5S'G\u0018\u0013\u0007\u007f\u0018pFy5@\u0003~\u0007n.d9^&c\u000e\\\u0007f#U\u0006|)X#DYG5JC\u0016!V\u0005w\u001bj+E3SFh\u0004:F\f\u0017P\u0003F\u0001O\u0007Bg\u0001\u0004W\u000eX\u0005UF\fD(\rT\u001fP\fZ\tJ\u0002[|";
   }

   public static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'J' && var6 != 228 && var6 != 'c' && var6 != 197) {
            var9 = l(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 213) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'P') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = k(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'J') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 228) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'c') {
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

   public static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Method l(long var0) {
      int var2 = i(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = j(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = j(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = e(var21, var8, var13, var11, var12);
            if (var24 != null) {
               i[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = j(811272501981629L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = f(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     i[var2] = var17;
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
               var21 = j(811272501981629L);
            }
         }
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2745;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field k(long var0) {
      int var2 = i(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = j(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = j(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = e(var10, var8, var9);
            if (var11 != null) {
               i[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = f(var12[var13], var8, var9);
                  if (var11 != null) {
                     i[var2] = var11;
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
               var10 = j(811272501981629L);
            }
         }
      }
   }

   public static Class j(long var0) {
      Class var3 = null;
      int var2 = i(var0);
      Object var4 = i[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(j[var2]);
            i[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 23553
      // 004: ldc2_w 142898852298217868
      // 007: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 00a: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: sipush 8684
      // 010: ldc2_w 435416924458494831
      // 013: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 016: iushr
      // 017: sipush 21494
      // 01a: ldc2_w 3357437480627951958
      // 01d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 020: iand
      // 021: i2l
      // 022: lsub
      // 023: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 026: sipush 21494
      // 029: ldc2_w 3357437480627951958
      // 02c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 02f: iand
      // 030: i2l
      // 031: lsub
      // 032: l2i
      // 033: sipush 21494
      // 036: ldc2_w 3357437480627951958
      // 039: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 03c: iand
      // 03d: sipush 8684
      // 040: ldc2_w 435416924458494831
      // 043: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 046: ishl
      // 047: sipush 13954
      // 04a: ldc2_w 2297408762938176270
      // 04d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 050: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 053: sipush 8684
      // 056: ldc2_w 435416924458494831
      // 059: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 05c: iushr
      // 05d: sipush 21494
      // 060: ldc2_w 3357437480627951958
      // 063: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 066: iand
      // 067: i2l
      // 068: lsub
      // 069: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06c: sipush 21494
      // 06f: ldc2_w 3357437480627951958
      // 072: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 075: iand
      // 076: i2l
      // 077: ladd
      // 078: l2i
      // 079: sipush 21494
      // 07c: ldc2_w 3357437480627951958
      // 07f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 082: iand
      // 083: ior
      // 084: ldc2_w 4864688362092821
      // 087: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifne 13a
      // 08f: aload 0
      // 090: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 093: sipush 11631
      // 096: ldc2_w 1769360440163706845
      // 099: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 09c: sipush 11618
      // 09f: ldc2_w 998019537847592897
      // 0a2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0a5: iushr
      // 0a6: sipush 19533
      // 0a9: ldc2_w 4357694682357155515
      // 0ac: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0af: sipush 10964
      // 0b2: ldc2_w 6933138680259321894
      // 0b5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0b8: ishl
      // 0b9: ior
      // 0ba: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bd: ixor
      // 0be: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c1: sipush 21494
      // 0c4: ldc2_w 3357437480627951958
      // 0c7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0ca: iand
      // 0cb: isub
      // 0cc: sipush 24299
      // 0cf: ldc2_w 143506439101502544
      // 0d2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0d5: ishl
      // 0d6: sipush 19533
      // 0d9: ldc2_w 4357694682357155515
      // 0dc: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0df: sipush 11618
      // 0e2: ldc2_w 998019537847592897
      // 0e5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0e8: iushr
      // 0e9: sipush 19533
      // 0ec: ldc2_w 4357694682357155515
      // 0ef: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0f2: sipush 10964
      // 0f5: ldc2_w 6933138680259321894
      // 0f8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0fb: ishl
      // 0fc: ior
      // 0fd: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 100: ixor
      // 101: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 104: sipush 21494
      // 107: ldc2_w 3357437480627951958
      // 10a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 10d: iand
      // 10e: isub
      // 10f: sipush 8631
      // 112: ldc2_w 4113704287239449446
      // 115: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 118: iushr
      // 119: ior
      // 11a: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11d: sipush 15063
      // 120: ldc2_w 7500243014725414946
      // 123: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 126: ishl
      // 127: ixor
      // 128: ldc2_w 3780009736500121
      // 12b: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ifne 13f
      // 133: goto 13a
      // 136: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 139: athrow
      // 13a: return
      // 13b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13e: athrow
      // 13f: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$gS9PAlaXAxL5QeubWHIAXb2SMQHx4ZqJccJ6xSaLtSYmzF3BbRnZ7lTAqYuOwjpd1rr0iHdIrcGWYv7LPrkcBv6pS9NWy5sQB Lme/mioclient/m$$2UyzJFIF77aod6TQnZB1rgtJiCbc68Kq2sKIayYQ30RJ8NV8uINSKQU4UdHqpeQTy81WwSzcLGdkUCEzuWBHIJvSfRBPS3J2F;
      // 142: bipush 1
      // 143: sipush 11435
      // 146: ldc2_w 6908898039660947772
      // 149: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 14c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14f: sipush 21494
      // 152: ldc2_w 3357437480627951958
      // 155: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 158: iand
      // 159: i2l
      // 15a: lsub
      // 15b: l2i
      // 15c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15f: sipush 8684
      // 162: ldc2_w 435416924458494831
      // 165: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 168: iushr
      // 169: sipush 21494
      // 16c: ldc2_w 3357437480627951958
      // 16f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 172: iand
      // 173: sipush 21494
      // 176: ldc2_w 3357437480627951958
      // 179: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 17c: iand
      // 17d: ixor
      // 17e: sipush 8684
      // 181: ldc2_w 435416924458494831
      // 184: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 187: ishl
      // 188: sipush 24023
      // 18b: ldc2_w 8476495034419664965
      // 18e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 191: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 194: sipush 8684
      // 197: ldc2_w 435416924458494831
      // 19a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 19d: iushr
      // 19e: sipush 21494
      // 1a1: ldc2_w 3357437480627951958
      // 1a4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1a7: iand
      // 1a8: i2l
      // 1a9: lsub
      // 1aa: l2i
      // 1ab: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ae: sipush 21494
      // 1b1: ldc2_w 3357437480627951958
      // 1b4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1b7: iand
      // 1b8: sipush 21494
      // 1bb: ldc2_w 3357437480627951958
      // 1be: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1c1: iand
      // 1c2: ixor
      // 1c3: ior
      // 1c4: ldc2_w 5442786698772276
      // 1c7: invokedynamic Õ (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$gS9PAlaXAxL5QeubWHIAXb2SMQHx4ZqJccJ6xSaLtSYmzF3BbRnZ7lTAqYuOwjpd1rr0iHdIrcGWYv7LPrkcBv6pS9NWy5sQB Lme/mioclient/m$$2UyzJFIF77aod6TQnZB1rgtJiCbc68Kq2sKIayYQ30RJ8NV8uINSKQU4UdHqpeQTy81WwSzcLGdkUCEzuWBHIJvSfRBPS3J2F;
      // 1cf: bipush 1
      // 1d0: sipush 4135
      // 1d3: ldc2_w 4324614903979317948
      // 1d6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1d9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1dc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1df: bipush 1
      // 1e0: ishl
      // 1e1: ixor
      // 1e2: ixor
      // 1e3: bipush 3
      // 1e4: iushr
      // 1e5: sipush 15175
      // 1e8: ldc2_w 7043656179442987512
      // 1eb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ee: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f4: bipush 1
      // 1f5: ishl
      // 1f6: ixor
      // 1f7: ixor
      // 1f8: sipush 13819
      // 1fb: ldc2_w 8398369043479084890
      // 1fe: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 201: ishl
      // 202: ior
      // 203: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 206: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 209: bipush 1
      // 20a: iushr
      // 20b: ixor
      // 20c: ixor
      // 20d: ldc2_w 4995920445300952
      // 210: invokedynamic Õ (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$gS9PAlaXAxL5QeubWHIAXb2SMQHx4ZqJccJ6xSaLtSYmzF3BbRnZ7lTAqYuOwjpd1rr0iHdIrcGWYv7LPrkcBv6pS9NWy5sQB Lme/mioclient/m$$2UyzJFIF77aod6TQnZB1rgtJiCbc68Kq2sKIayYQ30RJ8NV8uINSKQU4UdHqpeQTy81WwSzcLGdkUCEzuWBHIJvSfRBPS3J2F;
      // 218: sipush 11235
      // 21b: ldc2_w 1700539839594307866
      // 21e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 221: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 224: ixor
      // 225: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 228: sipush 15806
      // 22b: ldc2_w 6174657566775162663
      // 22e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 231: iand
      // 232: iushr
      // 233: sipush 23824
      // 236: ldc2_w 5969415692687071217
      // 239: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 23c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23f: ixor
      // 240: sipush 24545
      // 243: ldc2_w 7199340633959879943
      // 246: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 249: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24c: sipush 15806
      // 24f: ldc2_w 6174657566775162663
      // 252: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 255: iand
      // 256: isub
      // 257: ishl
      // 258: ior
      // 259: ldc2_w 4328557502808744
      // 25c: invokedynamic P (IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: sipush 21456
      // 264: ldc2_w 3643180309726976308
      // 267: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 26a: sipush 21494
      // 26d: ldc2_w 3357437480627951958
      // 270: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 273: iand
      // 274: sipush 8684
      // 277: ldc2_w 435416924458494831
      // 27a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 27d: ishl
      // 27e: sipush 1689
      // 281: ldc2_w 3217543861171325996
      // 284: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 287: sipush 8684
      // 28a: ldc2_w 435416924458494831
      // 28d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 290: iushr
      // 291: sipush 21494
      // 294: ldc2_w 3357437480627951958
      // 297: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 29a: iand
      // 29b: ior
      // 29c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 29f: bipush -1
      // 2a0: ixor
      // 2a1: sipush 21494
      // 2a4: ldc2_w 3357437480627951958
      // 2a7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2aa: iand
      // 2ab: isub
      // 2ac: bipush -1
      // 2ad: ixor
      // 2ae: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b1: sipush 8684
      // 2b4: ldc2_w 435416924458494831
      // 2b7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2ba: iushr
      // 2bb: sipush 21494
      // 2be: ldc2_w 3357437480627951958
      // 2c1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2c4: iand
      // 2c5: ixor
      // 2c6: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c9: sipush 21494
      // 2cc: ldc2_w 3357437480627951958
      // 2cf: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2d2: iand
      // 2d3: isub
      // 2d4: ldc2_w 4550389364848581
      // 2d7: invokedynamic Õ (Ljava/lang/Object;FIJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 10500
      // 004: ldc2_w 6434910776908817374
      // 007: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 00a: bipush 5
      // 00b: iushr
      // 00c: sipush 10084
      // 00f: ldc2_w 3329273125360741766
      // 012: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 015: sipush 29482
      // 018: ldc2_w 9104777280064420343
      // 01b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 01e: ishl
      // 01f: ior
      // 020: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 023: sipush 24299
      // 026: ldc2_w 143506439101502544
      // 029: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 02c: ishl
      // 02d: ixor
      // 02e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 031: sipush 21494
      // 034: ldc2_w 3357437480627951958
      // 037: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 03a: iand
      // 03b: isub
      // 03c: sipush 5818
      // 03f: ldc2_w 3653380555011824681
      // 042: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 045: iushr
      // 046: sipush 10084
      // 049: ldc2_w 3329273125360741766
      // 04c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 04f: bipush 5
      // 050: iushr
      // 051: sipush 10084
      // 054: ldc2_w 3329273125360741766
      // 057: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 05a: sipush 14536
      // 05d: ldc2_w 4869206620306977313
      // 060: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 063: ishl
      // 064: ior
      // 065: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 068: sipush 24299
      // 06b: ldc2_w 143506439101502544
      // 06e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 071: ishl
      // 072: ixor
      // 073: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 076: sipush 21494
      // 079: ldc2_w 3357437480627951958
      // 07c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 07f: iand
      // 080: isub
      // 081: sipush 4697
      // 084: ldc2_w 2347768369460779220
      // 087: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 08a: ishl
      // 08b: ior
      // 08c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08f: sipush 8684
      // 092: ldc2_w 435416924458494831
      // 095: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 098: iushr
      // 099: ixor
      // 09a: ldc2_w 4864688362092821
      // 09d: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifeq 0aa
      // 0a5: return
      // 0a6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a9: athrow
      // 0aa: aload 1
      // 0ab: ldc2_w 6141236490166168
      // 0ae: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 3
      // 0b4: aload 3
      // 0b5: instanceof net/minecraft/network/packet/c2s/play/PlayerMoveC2SPacket
      // 0b8: ifeq 3ff
      // 0bb: aload 3
      // 0bc: checkcast net/minecraft/network/packet/c2s/play/PlayerMoveC2SPacket
      // 0bf: astore 2
      // 0c0: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c3: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0c6: ldc2_w 3073291561313598
      // 0c9: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 3ff
      // 0d1: aload 0
      // 0d2: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 0d5: sipush 23158
      // 0d8: ldc2_w 5440549331668750472
      // 0db: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0de: sipush 8684
      // 0e1: ldc2_w 435416924458494831
      // 0e4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0e7: iushr
      // 0e8: sipush 21494
      // 0eb: ldc2_w 3357437480627951958
      // 0ee: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0f1: iand
      // 0f2: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f5: sipush 8684
      // 0f8: ldc2_w 435416924458494831
      // 0fb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0fe: iushr
      // 0ff: sipush 21494
      // 102: ldc2_w 3357437480627951958
      // 105: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 108: iand
      // 109: ixor
      // 10a: sipush 8684
      // 10d: ldc2_w 435416924458494831
      // 110: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 113: ishl
      // 114: sipush 17324
      // 117: ldc2_w 8087461283119974717
      // 11a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 11d: sipush 21494
      // 120: ldc2_w 3357437480627951958
      // 123: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 126: iand
      // 127: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12a: sipush 21494
      // 12d: ldc2_w 3357437480627951958
      // 130: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 133: iand
      // 134: isub
      // 135: sipush 21494
      // 138: ldc2_w 3357437480627951958
      // 13b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 13e: iand
      // 13f: ior
      // 140: ldc2_w 3780009736500121
      // 143: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ifne 251
      // 14b: goto 152
      // 14e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 151: athrow
      // 152: aload 0
      // 153: sipush 13885
      // 156: ldc2_w 7091702729645243621
      // 159: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 15c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15f: ixor
      // 160: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 163: sipush 15806
      // 166: ldc2_w 6174657566775162663
      // 169: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 16c: iand
      // 16d: iushr
      // 16e: sipush 13885
      // 171: ldc2_w 7091702729645243621
      // 174: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 177: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17a: ixor
      // 17b: sipush 24545
      // 17e: ldc2_w 7199340633959879943
      // 181: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 184: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 187: sipush 15806
      // 18a: ldc2_w 6174657566775162663
      // 18d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 190: iand
      // 191: isub
      // 192: ishl
      // 193: ior
      // 194: ldc2_w 2873058050334521
      // 197: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ifeq 251
      // 19f: goto 1a6
      // 1a2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a5: athrow
      // 1a6: aload 0
      // 1a7: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 1aa: sipush 12259
      // 1ad: ldc2_w 6632947973071512953
      // 1b0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1b3: sipush 11618
      // 1b6: ldc2_w 998019537847592897
      // 1b9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1bc: iushr
      // 1bd: sipush 12259
      // 1c0: ldc2_w 6632947973071512953
      // 1c3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1c6: sipush 10964
      // 1c9: ldc2_w 6933138680259321894
      // 1cc: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1cf: ishl
      // 1d0: ior
      // 1d1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d4: ixor
      // 1d5: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d8: sipush 21494
      // 1db: ldc2_w 3357437480627951958
      // 1de: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1e1: iand
      // 1e2: isub
      // 1e3: sipush 24299
      // 1e6: ldc2_w 143506439101502544
      // 1e9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ec: ishl
      // 1ed: sipush 12259
      // 1f0: ldc2_w 6632947973071512953
      // 1f3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1f6: sipush 11618
      // 1f9: ldc2_w 998019537847592897
      // 1fc: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ff: iushr
      // 200: sipush 12259
      // 203: ldc2_w 6632947973071512953
      // 206: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 209: sipush 10964
      // 20c: ldc2_w 6933138680259321894
      // 20f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 212: ishl
      // 213: ior
      // 214: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 217: ixor
      // 218: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21b: sipush 21494
      // 21e: ldc2_w 3357437480627951958
      // 221: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 224: iand
      // 225: isub
      // 226: sipush 8631
      // 229: ldc2_w 4113704287239449446
      // 22c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 22f: iushr
      // 230: ior
      // 231: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 234: sipush 15063
      // 237: ldc2_w 7500243014725414946
      // 23a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 23d: ishl
      // 23e: ixor
      // 23f: ldc2_w 3147390344320937
      // 242: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: ifne 256
      // 24a: goto 251
      // 24d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 250: athrow
      // 251: return
      // 252: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 255: athrow
      // 256: aload 0
      // 257: sipush 16147
      // 25a: ldc2_w 6144483564566328819
      // 25d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 260: bipush 5
      // 261: iushr
      // 262: sipush 20845
      // 265: ldc2_w 4625221336580381651
      // 268: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 26b: sipush 14536
      // 26e: ldc2_w 4869206620306977313
      // 271: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 274: ishl
      // 275: ior
      // 276: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 279: sipush 24299
      // 27c: ldc2_w 143506439101502544
      // 27f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 282: ishl
      // 283: ixor
      // 284: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 287: sipush 21494
      // 28a: ldc2_w 3357437480627951958
      // 28d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 290: iand
      // 291: isub
      // 292: sipush 5818
      // 295: ldc2_w 3653380555011824681
      // 298: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 29b: iushr
      // 29c: sipush 20845
      // 29f: ldc2_w 4625221336580381651
      // 2a2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2a5: bipush 5
      // 2a6: iushr
      // 2a7: sipush 20845
      // 2aa: ldc2_w 4625221336580381651
      // 2ad: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2b0: sipush 14536
      // 2b3: ldc2_w 4869206620306977313
      // 2b6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2b9: ishl
      // 2ba: ior
      // 2bb: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2be: sipush 24299
      // 2c1: ldc2_w 143506439101502544
      // 2c4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2c7: ishl
      // 2c8: ixor
      // 2c9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cc: sipush 21494
      // 2cf: ldc2_w 3357437480627951958
      // 2d2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2d5: iand
      // 2d6: isub
      // 2d7: sipush 4697
      // 2da: ldc2_w 2347768369460779220
      // 2dd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2e0: ishl
      // 2e1: ior
      // 2e2: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e5: sipush 8684
      // 2e8: ldc2_w 435416924458494831
      // 2eb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2ee: iushr
      // 2ef: ixor
      // 2f0: ldc2_w 3224096324965021
      // 2f3: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: ifeq 32d
      // 2fb: aload 2
      // 2fc: checkcast me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A
      // 2ff: aload 0
      // 300: sipush 231
      // 303: ldc2_w 1198066178460158558
      // 306: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 309: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30c: bipush 2
      // 30d: ishl
      // 30e: ixor
      // 30f: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 312: bipush 1
      // 313: iushr
      // 314: ixor
      // 315: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 318: bipush 1
      // 319: ishl
      // 31a: ixor
      // 31b: ldc2_w 5238006661515282
      // 31e: invokedynamic Õ (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: invokeinterface me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A.setPitch (F)V 2
      // 328: return
      // 329: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32c: athrow
      // 32d: sipush 21194
      // 330: ldc2_w 3029388357167568932
      // 333: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 336: sipush 15063
      // 339: ldc2_w 7500243014725414946
      // 33c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 33f: sipush 24299
      // 342: ldc2_w 143506439101502544
      // 345: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 348: iand
      // 349: iushr
      // 34a: sipush 22064
      // 34d: ldc2_w 5952230579853843604
      // 350: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 353: sipush 24545
      // 356: ldc2_w 7199340633959879943
      // 359: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 35c: sipush 15063
      // 35f: ldc2_w 7500243014725414946
      // 362: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 365: sipush 24299
      // 368: ldc2_w 143506439101502544
      // 36b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 36e: iand
      // 36f: isub
      // 370: ishl
      // 371: ior
      // 372: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 375: ixor
      // 376: ldc2_w 6630132778049152
      // 379: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ifne 386
      // 381: return
      // 382: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 385: athrow
      // 386: aload 0
      // 387: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 38a: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$nC6rl6cGOJPNsbJi830DSK5mowvTRq9daeyTvnsUh10q2bScpll2rOiYIkHnG0mLsZ45YoWRfbDSoonMC7USA4YWFQrG0HMRz Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 38d: ldc2_w 6441878437221673
      // 390: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: checkcast java/lang/Boolean
      // 398: ldc2_w 6566654075757941
      // 39b: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: ifeq 3cd
      // 3a3: aload 2
      // 3a4: checkcast me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A
      // 3a7: aload 0
      // 3a8: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 3ab: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$pknav5ztuFlOX498wZgiq1lmlcBCeLeq6HBJ02JRZ06dNaBr4NzsaZkH7WCGHRwcFIoJZQpVtnlwQCAJHIjZEFNyRUoPylGxn Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 3ae: ldc2_w 6441878437221673
      // 3b1: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: checkcast java/lang/Float
      // 3b9: ldc2_w 3403698864035435
      // 3bc: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: invokeinterface me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A.setPitch (F)V 2
      // 3c6: goto 3cd
      // 3c9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3cc: athrow
      // 3cd: aload 0
      // 3ce: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 3d1: ifle 3ff
      // 3d4: aload 2
      // 3d5: checkcast me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A
      // 3d8: aload 0
      // 3d9: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 3dc: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$bHpZfDqpJC3S7dqqAYUHSuEpbOrdYO3isfOMge89p3AhbA3NmHWnMmYf5uVZdfzF7mU2V6TZr5EB9lPxPhUgXUY6UXH84SCHv Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 3df: ldc2_w 6441878437221673
      // 3e2: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: checkcast java/lang/Float
      // 3ea: ldc2_w 3403698864035435
      // 3ed: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: fneg
      // 3f3: invokeinterface me/mioclient/mixin/m$$2cYMky39mwndptegkjLw70A3j9PH3hRKx5DC9AeB5wbxGpRRMnubaRojwfJK4VmCwQgW5MVKmZwQItLeUL8WA4rUxGj5bRf9A.setPitch (F)V 2
      // 3f8: goto 3ff
      // 3fb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3fe: athrow
      // 3ff: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 30458
      // 004: ldc2_w 6408175067354168428
      // 007: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 00a: sipush 9614
      // 00d: ldc2_w 4045134121941905169
      // 010: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 013: iand
      // 014: sipush 11812
      // 017: ldc2_w 4877951912123770030
      // 01a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 01d: ishl
      // 01e: sipush 28753
      // 021: ldc2_w 8451402846517361365
      // 024: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 027: sipush 8684
      // 02a: ldc2_w 435416924458494831
      // 02d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 030: iushr
      // 031: sipush 21494
      // 034: ldc2_w 3357437480627951958
      // 037: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 03a: iand
      // 03b: ior
      // 03c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03f: bipush -1
      // 040: ixor
      // 041: sipush 21494
      // 044: ldc2_w 3357437480627951958
      // 047: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 04a: iand
      // 04b: isub
      // 04c: bipush -1
      // 04d: ixor
      // 04e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 051: sipush 8684
      // 054: ldc2_w 435416924458494831
      // 057: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 05a: iushr
      // 05b: sipush 21494
      // 05e: ldc2_w 3357437480627951958
      // 061: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 064: iand
      // 065: ixor
      // 066: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 069: sipush 21494
      // 06c: ldc2_w 3357437480627951958
      // 06f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 072: iand
      // 073: isub
      // 074: ldc2_w 4864688362092821
      // 077: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifeq 084
      // 07f: return
      // 080: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 083: athrow
      // 084: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 087: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 08a: ldc2_w 3073291561313598
      // 08d: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifeq 124
      // 095: aload 0
      // 096: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 099: sipush 15501
      // 09c: ldc2_w 4420246088547415607
      // 09f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0a2: sipush 8684
      // 0a5: ldc2_w 435416924458494831
      // 0a8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0ab: iushr
      // 0ac: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0af: sipush 21494
      // 0b2: ldc2_w 3357437480627951958
      // 0b5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0b8: iand
      // 0b9: ixor
      // 0ba: sipush 21494
      // 0bd: ldc2_w 3357437480627951958
      // 0c0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0c3: iand
      // 0c4: bipush -1
      // 0c5: ixor
      // 0c6: bipush 1
      // 0c7: iadd
      // 0c8: sipush 21494
      // 0cb: ldc2_w 3357437480627951958
      // 0ce: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0d1: iand
      // 0d2: sipush 8684
      // 0d5: ldc2_w 435416924458494831
      // 0d8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0db: ishl
      // 0dc: sipush 28380
      // 0df: ldc2_w 1116275236623508603
      // 0e2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0e5: sipush 21494
      // 0e8: ldc2_w 3357437480627951958
      // 0eb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0ee: iand
      // 0ef: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f2: sipush 8684
      // 0f5: ldc2_w 435416924458494831
      // 0f8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0fb: iushr
      // 0fc: sipush 21494
      // 0ff: ldc2_w 3357437480627951958
      // 102: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 105: iand
      // 106: ixor
      // 107: sipush 21494
      // 10a: ldc2_w 3357437480627951958
      // 10d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 110: iand
      // 111: ior
      // 112: ldc2_w 3780009736500121
      // 115: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifeq 135
      // 11d: goto 124
      // 120: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 123: athrow
      // 124: aload 0
      // 125: ldc2_w 6104213427067506
      // 128: invokedynamic P (J)J bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 J
      // 130: return
      // 131: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 134: athrow
      // 135: aload 0
      // 136: sipush 4243
      // 139: ldc2_w 4529165696256154113
      // 13c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 13f: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 142: ixor
      // 143: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 146: sipush 9895
      // 149: ldc2_w 8217727445737450506
      // 14c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 14f: iand
      // 150: iushr
      // 151: sipush 13885
      // 154: ldc2_w 7091702729645243621
      // 157: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 15a: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15d: ixor
      // 15e: sipush 28153
      // 161: ldc2_w 1070601701506869106
      // 164: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 167: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16a: sipush 15806
      // 16d: ldc2_w 6174657566775162663
      // 170: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 173: iand
      // 174: isub
      // 175: ishl
      // 176: ior
      // 177: ldc2_w 2873058050334521
      // 17a: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ifeq 22d
      // 182: aload 0
      // 183: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 186: sipush 11963
      // 189: ldc2_w 2757789827852346460
      // 18c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 18f: sipush 26152
      // 192: ldc2_w 6358047716427427008
      // 195: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 198: iushr
      // 199: sipush 12259
      // 19c: ldc2_w 6632947973071512953
      // 19f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1a2: sipush 14540
      // 1a5: ldc2_w 761614349949907540
      // 1a8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ab: ishl
      // 1ac: ior
      // 1ad: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b0: ixor
      // 1b1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b4: sipush 21494
      // 1b7: ldc2_w 3357437480627951958
      // 1ba: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1bd: iand
      // 1be: isub
      // 1bf: sipush 29080
      // 1c2: ldc2_w 3420369132512148228
      // 1c5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1c8: ishl
      // 1c9: sipush 12259
      // 1cc: ldc2_w 6632947973071512953
      // 1cf: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1d2: sipush 11618
      // 1d5: ldc2_w 998019537847592897
      // 1d8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1db: iushr
      // 1dc: sipush 12259
      // 1df: ldc2_w 6632947973071512953
      // 1e2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1e5: sipush 10964
      // 1e8: ldc2_w 6933138680259321894
      // 1eb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ee: ishl
      // 1ef: ior
      // 1f0: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f3: ixor
      // 1f4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f7: sipush 21494
      // 1fa: ldc2_w 3357437480627951958
      // 1fd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 200: iand
      // 201: isub
      // 202: sipush 14486
      // 205: ldc2_w 3070461357944877571
      // 208: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 20b: iushr
      // 20c: ior
      // 20d: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 210: sipush 11592
      // 213: ldc2_w 2689739074322442131
      // 216: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 219: ishl
      // 21a: ixor
      // 21b: ldc2_w 3147390344320937
      // 21e: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ifne 232
      // 226: goto 22d
      // 229: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 22c: athrow
      // 22d: return
      // 22e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 231: athrow
      // 232: sipush 10730
      // 235: ldc2_w 2992134058672530243
      // 238: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 23b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23e: bipush 2
      // 23f: ishl
      // 240: ixor
      // 241: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 244: bipush 1
      // 245: iushr
      // 246: ixor
      // 247: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24a: bipush 1
      // 24b: ishl
      // 24c: ixor
      // 24d: ldc2_w 6630132778049152
      // 250: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ifne 26b
      // 258: aload 0
      // 259: ldc2_w 6104213427067506
      // 25c: invokedynamic P (J)J bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 J
      // 264: goto 26b
      // 267: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 26a: athrow
      // 26b: aload 0
      // 26c: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 26f: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$TMRUz7U4Iv0YfvPBa0Wrh9eIOPy0k2An9hJX3AdJWY0RDTv4L7lRDhRARefJ0ut1ShklIUJnRpAWVT7UK5QDRYkFOhUzCGjP5 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 272: ldc2_w 6441878437221673
      // 275: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: checkcast java/lang/Float
      // 27d: ldc2_w 3403698864035435
      // 280: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: fstore 2
      // 286: aload 0
      // 287: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 28a: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$GadaOke4SWULA07rNMDlc70k3RUQXqpVylkkBAuiTHr5GyaMURs8C8kyk0GmDz3QfLbZT3SOJpsToFoXkCP3KjHHGnZNdGquv Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 28d: ldc2_w 6441878437221673
      // 290: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: checkcast java/lang/Boolean
      // 298: ldc2_w 6566654075757941
      // 29b: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: ifeq 34f
      // 2a3: aload 0
      // 2a4: aload 0
      // 2a5: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 2a8: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$QgrIAf0VELjS07xjyoLIo8GSNLksFEm8dMWSc7LaBcWAMRdLnBXvW9w3YYl6CaEruN6xTrTIaJmKN1xIYAmtlmKwl5nMgcxFD Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2ab: ldc2_w 6441878437221673
      // 2ae: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: checkcast java/lang/Float
      // 2b6: ldc2_w 3403698864035435
      // 2b9: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: f2d
      // 2bf: aload 0
      // 2c0: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 2c3: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$rA569ztHUo4PYPx3o8h3OwRAJaPK221gV8l4LM9dPmlR2xZ8Hj73HdfvoXj991gYkeRvckMohq4Bl7T661WkpgPFIeJBKfbh1 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2c6: ldc2_w 6441878437221673
      // 2c9: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: checkcast java/lang/Float
      // 2d1: ldc2_w 3403698864035435
      // 2d4: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: f2d
      // 2da: aload 0
      // 2db: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 2de: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$CQySjtTToyyhKVP27O56kTvB6WI064QV52HU09LhDsZ0zvlM88N9R1RtFyhJVnDDOI7dBlAAtK8SN0Bl242nF1uaLko5dU3E4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2e1: ldc2_w 6441878437221673
      // 2e4: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: checkcast java/lang/Float
      // 2ec: ldc2_w 3403698864035435
      // 2ef: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: f2d
      // 2f5: aload 0
      // 2f6: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 J
      // 2f9: ldc2_w 5787078357119625
      // 2fc: invokedynamic P (DDDJJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: d2f
      // 302: f2d
      // 303: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 306: fload 2
      // 307: f2d
      // 308: aload 0
      // 309: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 30c: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$1xxcY86HeCqjb1LVN7L3V1iXmXxfSF2fXDS63lzCCxZqbZ8u46Nk20kX6k53UHQNQLPypXKrVTsnwVEjGBM06UpPoV8DHLhwx Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 30f: ldc2_w 6441878437221673
      // 312: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: checkcast java/lang/Float
      // 31a: ldc2_w 3403698864035435
      // 31d: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: f2d
      // 323: aload 0
      // 324: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 327: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$CQySjtTToyyhKVP27O56kTvB6WI064QV52HU09LhDsZ0zvlM88N9R1RtFyhJVnDDOI7dBlAAtK8SN0Bl242nF1uaLko5dU3E4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 32a: ldc2_w 6441878437221673
      // 32d: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: checkcast java/lang/Float
      // 335: ldc2_w 3403698864035435
      // 338: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: f2d
      // 33e: aload 0
      // 33f: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$TVqVEry1nha8HIP2TkCnywuanZZP0lA5FA1snJBbZtABptiDoFCRkBQwSwnhJwGAH7ZIH7J72T0z9MBDeP75kFKxjamBLeJ6b J
      // 342: ldc2_w 5787078357119625
      // 345: invokedynamic P (DDDJJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: d2f
      // 34b: fstore 2
      // 34c: goto 36e
      // 34f: aload 0
      // 350: aload 0
      // 351: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 354: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$QgrIAf0VELjS07xjyoLIo8GSNLksFEm8dMWSc7LaBcWAMRdLnBXvW9w3YYl6CaEruN6xTrTIaJmKN1xIYAmtlmKwl5nMgcxFD Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 357: ldc2_w 6441878437221673
      // 35a: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: checkcast java/lang/Float
      // 362: ldc2_w 3403698864035435
      // 365: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: f2d
      // 36b: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 36e: aload 0
      // 36f: dup
      // 370: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 373: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 376: bipush 0
      // 377: sipush 25112
      // 37a: ldc2_w 8043418924968962248
      // 37d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 380: sipush 21494
      // 383: ldc2_w 3357437480627951958
      // 386: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 389: iand
      // 38a: sipush 8684
      // 38d: ldc2_w 435416924458494831
      // 390: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 393: ishl
      // 394: sipush 6755
      // 397: ldc2_w 5444047476744753405
      // 39a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 39d: sipush 8684
      // 3a0: ldc2_w 435416924458494831
      // 3a3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3a6: iushr
      // 3a7: sipush 21494
      // 3aa: ldc2_w 3357437480627951958
      // 3ad: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3b0: iand
      // 3b1: ior
      // 3b2: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3b5: bipush -1
      // 3b6: ixor
      // 3b7: sipush 21494
      // 3ba: ldc2_w 3357437480627951958
      // 3bd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3c0: iand
      // 3c1: isub
      // 3c2: bipush -1
      // 3c3: ixor
      // 3c4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3c7: sipush 8684
      // 3ca: ldc2_w 435416924458494831
      // 3cd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3d0: iushr
      // 3d1: sipush 21494
      // 3d4: ldc2_w 3357437480627951958
      // 3d7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3da: iand
      // 3db: ixor
      // 3dc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3df: sipush 21494
      // 3e2: ldc2_w 3357437480627951958
      // 3e5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3e8: iand
      // 3e9: isub
      // 3ea: ldc2_w 4804924216022548
      // 3ed: invokedynamic Õ (Ljava/lang/Object;ZIJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: f2d
      // 3f3: dadd
      // 3f4: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 3f7: aload 0
      // 3f8: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 3fb: ifne 5e1
      // 3fe: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 401: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 404: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 407: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 40a: ldc2_w 5760042849558570
      // 40d: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: ifeq 474
      // 415: goto 41c
      // 418: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 41b: athrow
      // 41c: aload 0
      // 41d: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 420: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$ucWpBR6duUIG3ELgvokYmL0ELzAF8DtMCxqHiJ4Z4ZwB4IQO1Rv2txA7070NrlVq8UwNhG33eGAyochLVVQqqlmt4YqOtAFAU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 423: ldc2_w 6441878437221673
      // 426: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$rDCyxJG1kzXZweN6KDRdZEW3wb92zQPw63aRk6hzTHnAwGVH7ohGS6pfsTeeZvcsnKJJDezRTiICzo7YCgDE9lvlhmNk9E0Yk Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 42e: if_acmpne 474
      // 431: goto 438
      // 434: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 437: athrow
      // 438: aload 0
      // 439: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 43c: sipush 20123
      // 43f: ldc2_w 7936865942955150091
      // 442: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 445: ldc2_w 4277572757807332
      // 448: invokedynamic P (JJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: dcmpl
      // 44e: iflt 474
      // 451: goto 458
      // 454: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 457: athrow
      // 458: aload 0
      // 459: sipush 1197
      // 45c: ldc2_w 2668182488747934005
      // 45f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 462: ldc2_w 4277572757807332
      // 465: invokedynamic P (JJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 46d: goto 474
      // 470: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 473: athrow
      // 474: aload 1
      // 475: aload 0
      // 476: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 D
      // 479: ldc2_w 6252401966185348
      // 47c: invokedynamic P (Ljava/lang/Object;DJ)[D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: astore 3
      // 482: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 485: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 488: aload 3
      // 489: bipush 0
      // 48a: daload
      // 48b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 48e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 491: ldc2_w 5362590988133098
      // 494: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 49c: aload 3
      // 49d: bipush 1
      // 49e: daload
      // 49f: ldc2_w 4022704536800065
      // 4a2: invokedynamic Õ (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: aload 0
      // 4a8: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4ab: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4ae: ldc2_w 5362590988133098
      // 4b1: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$3CNKTZNCCgK1qu3EPSr6JGYfQZMGGECM1Jk5OldBaCWAEWjypdEJ8816QnMe8t5uqaWvVFoSFQAsV8H56jNZ48zOLyQ0lvXbf Lnet/minecraft/util/math/Vec3d;
      // 4b9: aload 0
      // 4ba: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 4bd: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$PT0XFlTbqYJIVYWMQRs2bDtft2EBcXmKRUg9y1Wken6Zn1roTek0CLpIZfWdDScASlbdaTte1afANhBZG0LovYx15vOXOft9D Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4c0: ldc2_w 6441878437221673
      // 4c3: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: checkcast java/lang/Boolean
      // 4cb: ldc2_w 6566654075757941
      // 4ce: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d3: ifeq 5e1
      // 4d6: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4d9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4dc: getfield net/minecraft/client/network/ClientPlayerEntity.field_6012 I
      // 4df: sipush 13922
      // 4e2: ldc2_w 5034417739418025089
      // 4e5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 4e8: sipush 11618
      // 4eb: ldc2_w 998019537847592897
      // 4ee: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 4f1: iushr
      // 4f2: sipush 20998
      // 4f5: ldc2_w 22130133254789263
      // 4f8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 4fb: sipush 10964
      // 4fe: ldc2_w 6933138680259321894
      // 501: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 504: ishl
      // 505: ior
      // 506: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 509: ixor
      // 50a: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 50d: sipush 21494
      // 510: ldc2_w 3357437480627951958
      // 513: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 516: iand
      // 517: isub
      // 518: sipush 24299
      // 51b: ldc2_w 143506439101502544
      // 51e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 521: ishl
      // 522: sipush 20998
      // 525: ldc2_w 22130133254789263
      // 528: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 52b: sipush 11618
      // 52e: ldc2_w 998019537847592897
      // 531: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 534: iushr
      // 535: sipush 20998
      // 538: ldc2_w 22130133254789263
      // 53b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 53e: sipush 10964
      // 541: ldc2_w 6933138680259321894
      // 544: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 547: ishl
      // 548: ior
      // 549: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 54c: ixor
      // 54d: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 550: sipush 21494
      // 553: ldc2_w 3357437480627951958
      // 556: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 559: iand
      // 55a: isub
      // 55b: sipush 8631
      // 55e: ldc2_w 4113704287239449446
      // 561: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 564: iushr
      // 565: ior
      // 566: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 569: sipush 15063
      // 56c: ldc2_w 7500243014725414946
      // 56f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 572: ishl
      // 573: ixor
      // 574: irem
      // 575: ifne 5e1
      // 578: goto 57f
      // 57b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 57e: athrow
      // 57f: aload 1
      // 580: aload 1
      // 581: ldc2_w 3584930772849467
      // 584: invokedynamic Õ (Ljava/lang/Object;J)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: sipush 16713
      // 58c: ldc2_w 2788763288657806546
      // 58f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 592: ldc2_w 4277572757807332
      // 595: invokedynamic P (JJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: dsub
      // 59b: ldc2_w 3648789989997898
      // 59e: invokedynamic Õ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a3: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5a6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5a9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5ac: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5af: ldc2_w 5362590988133098
      // 5b2: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: dconst_0
      // 5b8: sipush 9476
      // 5bb: ldc2_w 6287821363805921432
      // 5be: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 5c1: ldc2_w 4277572757807332
      // 5c4: invokedynamic P (JJ)D bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: dconst_0
      // 5ca: ldc2_w 5659859647764490
      // 5cd: invokedynamic Õ (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: ldc2_w 3505612555466172
      // 5d5: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5da: goto 5e1
      // 5dd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5e0: athrow
      // 5e1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5e4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5e7: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 5ea: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 5ed: ldc2_w 5760042849558570
      // 5f0: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: ifeq 78c
      // 5f8: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5fb: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5fe: ldc2_w 3073291561313598
      // 601: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: ifeq 78c
      // 609: goto 610
      // 60c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 60f: athrow
      // 610: aload 0
      // 611: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 614: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$ucWpBR6duUIG3ELgvokYmL0ELzAF8DtMCxqHiJ4Z4ZwB4IQO1Rv2txA7070NrlVq8UwNhG33eGAyochLVVQqqlmt4YqOtAFAU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 617: ldc2_w 6441878437221673
      // 61a: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61f: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$rDCyxJG1kzXZweN6KDRdZEW3wb92zQPw63aRk6hzTHnAwGVH7ohGS6pfsTeeZvcsnKJJDezRTiICzo7YCgDE9lvlhmNk9E0Yk Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 622: if_acmpne 63d
      // 625: goto 62c
      // 628: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 62b: athrow
      // 62c: aload 0
      // 62d: dup
      // 62e: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 631: bipush 1
      // 632: iadd
      // 633: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 636: goto 63d
      // 639: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 63c: athrow
      // 63d: aload 0
      // 63e: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 641: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$ucWpBR6duUIG3ELgvokYmL0ELzAF8DtMCxqHiJ4Z4ZwB4IQO1Rv2txA7070NrlVq8UwNhG33eGAyochLVVQqqlmt4YqOtAFAU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 644: ldc2_w 6441878437221673
      // 647: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64c: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$N26uHosAYG5pUVlahZP5jTSDPZCFew1xFWwPjmIEJZ6RQbGCjuZI4uZQGM22L2gpxeJbtOSdvdyStrZS8MXMC11iNcGUbf5H0 Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 64f: if_acmpne 68d
      // 652: aload 1
      // 653: fload 2
      // 654: f2d
      // 655: ldc2_w 3648789989997898
      // 658: invokedynamic Õ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65d: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 660: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 663: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 666: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 669: ldc2_w 5362590988133098
      // 66c: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 674: fload 2
      // 675: f2d
      // 676: ldc2_w 5096726018148155
      // 679: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: ldc2_w 3505612555466172
      // 681: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: goto 8b1
      // 689: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 68c: athrow
      // 68d: aload 0
      // 68e: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 691: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$ucWpBR6duUIG3ELgvokYmL0ELzAF8DtMCxqHiJ4Z4ZwB4IQO1Rv2txA7070NrlVq8UwNhG33eGAyochLVVQqqlmt4YqOtAFAU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 694: ldc2_w 6441878437221673
      // 697: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$rDCyxJG1kzXZweN6KDRdZEW3wb92zQPw63aRk6hzTHnAwGVH7ohGS6pfsTeeZvcsnKJJDezRTiICzo7YCgDE9lvlhmNk9E0Yk Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 69f: if_acmpne 8b1
      // 6a2: sipush 22599
      // 6a5: ldc2_w 8805817428710249167
      // 6a8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6ab: sipush 11618
      // 6ae: ldc2_w 998019537847592897
      // 6b1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6b4: iushr
      // 6b5: sipush 24660
      // 6b8: ldc2_w 8730227141610269319
      // 6bb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6be: sipush 10964
      // 6c1: ldc2_w 6933138680259321894
      // 6c4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6c7: ishl
      // 6c8: ior
      // 6c9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6cc: ixor
      // 6cd: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6d0: sipush 21494
      // 6d3: ldc2_w 3357437480627951958
      // 6d6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6d9: iand
      // 6da: isub
      // 6db: sipush 24299
      // 6de: ldc2_w 143506439101502544
      // 6e1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6e4: ishl
      // 6e5: sipush 24660
      // 6e8: ldc2_w 8730227141610269319
      // 6eb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6ee: sipush 11618
      // 6f1: ldc2_w 998019537847592897
      // 6f4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6f7: iushr
      // 6f8: sipush 24660
      // 6fb: ldc2_w 8730227141610269319
      // 6fe: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 701: sipush 10964
      // 704: ldc2_w 6933138680259321894
      // 707: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 70a: ishl
      // 70b: ior
      // 70c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 70f: ixor
      // 710: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 713: sipush 21494
      // 716: ldc2_w 3357437480627951958
      // 719: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 71c: iand
      // 71d: isub
      // 71e: sipush 8631
      // 721: ldc2_w 4113704287239449446
      // 724: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 727: iushr
      // 728: ior
      // 729: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 72c: sipush 15063
      // 72f: ldc2_w 7500243014725414946
      // 732: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 735: ishl
      // 736: ixor
      // 737: ldc2_w 6630132778049152
      // 73a: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73f: ifeq 8b1
      // 742: goto 749
      // 745: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 748: athrow
      // 749: aload 0
      // 74a: sipush 14984
      // 74d: ldc2_w 5789749101803810875
      // 750: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 753: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 756: sipush 21494
      // 759: ldc2_w 3357437480627951958
      // 75c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 75f: iand
      // 760: isub
      // 761: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 764: sipush 8684
      // 767: ldc2_w 435416924458494831
      // 76a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 76d: iushr
      // 76e: sipush 21494
      // 771: ldc2_w 3357437480627951958
      // 774: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 777: iand
      // 778: iadd
      // 779: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77c: ixor
      // 77d: ldc2_w 4757064064340004
      // 780: invokedynamic Õ (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 785: goto 8b1
      // 788: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 78b: athrow
      // 78c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 78f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 792: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 795: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 798: ldc2_w 3238890331338427
      // 79b: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a0: ifeq 7e5
      // 7a3: aload 0
      // 7a4: bipush 0
      // 7a5: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 7a8: aload 1
      // 7a9: fload 2
      // 7aa: fneg
      // 7ab: f2d
      // 7ac: ldc2_w 3648789989997898
      // 7af: invokedynamic Õ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 7b7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 7ba: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 7bd: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 7c0: ldc2_w 5362590988133098
      // 7c3: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c8: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 7cb: fload 2
      // 7cc: fneg
      // 7cd: f2d
      // 7ce: ldc2_w 5096726018148155
      // 7d1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: ldc2_w 3505612555466172
      // 7d9: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7de: goto 8b1
      // 7e1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7e4: athrow
      // 7e5: aload 0
      // 7e6: bipush 0
      // 7e7: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 7ea: aload 1
      // 7eb: dconst_0
      // 7ec: ldc2_w 3648789989997898
      // 7ef: invokedynamic Õ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 7f7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 7fa: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 7fd: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 800: ldc2_w 5362590988133098
      // 803: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 808: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 80b: dconst_0
      // 80c: ldc2_w 5096726018148155
      // 80f: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 814: ldc2_w 3505612555466172
      // 817: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 81f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 822: getfield net/minecraft/client/network/ClientPlayerEntity.field_5992 Z
      // 825: ifne 8b1
      // 828: aload 0
      // 829: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 82c: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$BrtPkDRn9FmkgyEmJTUUxT2cjDsdEIdBCZMEsMw3w0ymNYiQzEN10qS3k7wcIZrK74yrM1BQsgqmjsVTfdGhdK3JlvMD02c8N Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 82f: ldc2_w 6441878437221673
      // 832: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 837: checkcast java/lang/Float
      // 83a: ldc2_w 3403698864035435
      // 83d: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 842: fconst_0
      // 843: fcmpl
      // 844: ifeq 8b1
      // 847: goto 84e
      // 84a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 84d: athrow
      // 84e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 851: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 854: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 857: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 85a: ldc2_w 5362590988133098
      // 85d: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 862: dconst_0
      // 863: aload 0
      // 864: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 867: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$BrtPkDRn9FmkgyEmJTUUxT2cjDsdEIdBCZMEsMw3w0ymNYiQzEN10qS3k7wcIZrK74yrM1BQsgqmjsVTfdGhdK3JlvMD02c8N Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 86a: ldc2_w 6441878437221673
      // 86d: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 872: checkcast java/lang/Float
      // 875: ldc2_w 3403698864035435
      // 878: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87d: fneg
      // 87e: f2d
      // 87f: dconst_0
      // 880: ldc2_w 5659859647764490
      // 883: invokedynamic Õ (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 888: ldc2_w 3505612555466172
      // 88b: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 890: aload 1
      // 891: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 894: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 897: ldc2_w 5362590988133098
      // 89a: invokedynamic Õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89f: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 8a2: ldc2_w 3648789989997898
      // 8a5: invokedynamic Õ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8aa: goto 8b1
      // 8ad: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 8b0: athrow
      // 8b1: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06: ldc2_w 3073291561313598
      // 09: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e: ifne 24
      // 11: aload 0
      // 12: ldc2_w 6104213427067506
      // 15: invokedynamic P (J)J bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$TVqVEry1nha8HIP2TkCnywuanZZP0lA5FA1snJBbZtABptiDoFCRkBQwSwnhJwGAH7ZIH7J72T0z9MBDeP75kFKxjamBLeJ6b J
      // 1d: goto 24
      // 20: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 23: athrow
      // 24: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 27: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2a: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 2d: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 30: ldc2_w 5760042849558570
      // 33: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ifne 6c
      // 3b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 41: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 44: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 47: ldc2_w 3238890331338427
      // 4a: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ifne 6c
      // 52: goto 59
      // 55: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 58: athrow
      // 59: aload 0
      // 5a: ldc2_w 6104213427067506
      // 5d: invokedynamic P (J)J bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: putfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$TVqVEry1nha8HIP2TkCnywuanZZP0lA5FA1snJBbZtABptiDoFCRkBQwSwnhJwGAH7ZIH7J72T0z9MBDeP75kFKxjamBLeJ6b J
      // 65: goto 6c
      // 68: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6b: athrow
      // 6c: return
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      try {
         if (c<"Õ">(var1, 6141236490166168L) instanceof PlayerPositionLookS2CPacket) {
            this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 = c<"P">(6104213427067506L);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 3073291561313598
      // 009: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 1db
      // 011: aload 0
      // 012: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 015: sipush 14150
      // 018: ldc2_w 6673323700736439004
      // 01b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 01e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 021: sipush 21494
      // 024: ldc2_w 3357437480627951958
      // 027: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 02a: iand
      // 02b: i2l
      // 02c: lsub
      // 02d: l2i
      // 02e: sipush 21494
      // 031: ldc2_w 3357437480627951958
      // 034: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 037: iand
      // 038: sipush 8684
      // 03b: ldc2_w 435416924458494831
      // 03e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 041: ishl
      // 042: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 045: sipush 8684
      // 048: ldc2_w 435416924458494831
      // 04b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 04e: iushr
      // 04f: sipush 21494
      // 052: ldc2_w 3357437480627951958
      // 055: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 058: iand
      // 059: i2l
      // 05a: sipush 29514
      // 05d: ldc2_w 8870897269219653316
      // 060: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 063: lsub
      // 064: l2i
      // 065: sipush 21494
      // 068: ldc2_w 3357437480627951958
      // 06b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 06e: iand
      // 06f: ior
      // 070: ldc2_w 3780009736500121
      // 073: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ifne 1db
      // 07b: goto 082
      // 07e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 081: athrow
      // 082: aload 0
      // 083: sipush 5113
      // 086: ldc2_w 5499808301011801715
      // 089: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 08c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08f: sipush 21494
      // 092: ldc2_w 3357437480627951958
      // 095: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 098: iand
      // 099: i2l
      // 09a: lsub
      // 09b: l2i
      // 09c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09f: sipush 8684
      // 0a2: ldc2_w 435416924458494831
      // 0a5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0a8: iushr
      // 0a9: sipush 21494
      // 0ac: ldc2_w 3357437480627951958
      // 0af: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0b2: iand
      // 0b3: sipush 21494
      // 0b6: ldc2_w 3357437480627951958
      // 0b9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0bc: iand
      // 0bd: ixor
      // 0be: sipush 8684
      // 0c1: ldc2_w 435416924458494831
      // 0c4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0c7: ishl
      // 0c8: sipush 9531
      // 0cb: ldc2_w 3032953407659221177
      // 0ce: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 0d1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d4: sipush 8684
      // 0d7: ldc2_w 435416924458494831
      // 0da: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0dd: iushr
      // 0de: sipush 21494
      // 0e1: ldc2_w 3357437480627951958
      // 0e4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0e7: iand
      // 0e8: i2l
      // 0e9: lsub
      // 0ea: l2i
      // 0eb: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ee: sipush 21494
      // 0f1: ldc2_w 3357437480627951958
      // 0f4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0f7: iand
      // 0f8: sipush 21494
      // 0fb: ldc2_w 3357437480627951958
      // 0fe: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 101: iand
      // 102: ixor
      // 103: ior
      // 104: ldc2_w 2873058050334521
      // 107: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ifeq 1db
      // 10f: goto 116
      // 112: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 115: athrow
      // 116: aload 0
      // 117: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 11a: sipush 25013
      // 11d: ldc2_w 5109912523929742107
      // 120: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 123: sipush 24299
      // 126: ldc2_w 143506439101502544
      // 129: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 12c: iushr
      // 12d: sipush 18858
      // 130: ldc2_w 1635896768916800299
      // 133: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 136: sipush 8631
      // 139: ldc2_w 4113704287239449446
      // 13c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 13f: ishl
      // 140: ior
      // 141: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 144: bipush 3
      // 145: ishl
      // 146: ixor
      // 147: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14a: sipush 21494
      // 14d: ldc2_w 3357437480627951958
      // 150: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 153: iand
      // 154: isub
      // 155: sipush 4452
      // 158: ldc2_w 1717694709006343110
      // 15b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 15e: iushr
      // 15f: sipush 18858
      // 162: ldc2_w 1635896768916800299
      // 165: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 168: sipush 24299
      // 16b: ldc2_w 143506439101502544
      // 16e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 171: iushr
      // 172: sipush 18858
      // 175: ldc2_w 1635896768916800299
      // 178: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 17b: sipush 8631
      // 17e: ldc2_w 4113704287239449446
      // 181: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 184: ishl
      // 185: ior
      // 186: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 189: bipush 3
      // 18a: ishl
      // 18b: ixor
      // 18c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 18f: sipush 21494
      // 192: ldc2_w 3357437480627951958
      // 195: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 198: iand
      // 199: isub
      // 19a: sipush 25684
      // 19d: ldc2_w 8688769832322985682
      // 1a0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1a3: ishl
      // 1a4: ior
      // 1a5: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a8: sipush 15063
      // 1ab: ldc2_w 7500243014725414946
      // 1ae: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1b1: iushr
      // 1b2: ixor
      // 1b3: ldc2_w 3147390344320937
      // 1b6: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ifeq 1db
      // 1be: goto 1c5
      // 1c1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c4: athrow
      // 1c5: aload 1
      // 1c6: ldc2_w 4998014414870644
      // 1c9: invokedynamic Õ (Ljava/lang/Object;J)Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69 Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 1d1: if_acmpeq 1e0
      // 1d4: goto 1db
      // 1d7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1da: athrow
      // 1db: return
      // 1dc: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: sipush 28753
      // 1e4: ldc2_w 8451402846517361365
      // 1e7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1ea: sipush 21494
      // 1ed: ldc2_w 3357437480627951958
      // 1f0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1f3: iand
      // 1f4: sipush 8684
      // 1f7: ldc2_w 435416924458494831
      // 1fa: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1fd: ishl
      // 1fe: sipush 28753
      // 201: ldc2_w 8451402846517361365
      // 204: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 207: sipush 8684
      // 20a: ldc2_w 435416924458494831
      // 20d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 210: iushr
      // 211: sipush 21494
      // 214: ldc2_w 3357437480627951958
      // 217: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 21a: iand
      // 21b: ior
      // 21c: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21f: bipush -1
      // 220: ixor
      // 221: sipush 21494
      // 224: ldc2_w 3357437480627951958
      // 227: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 22a: iand
      // 22b: isub
      // 22c: bipush -1
      // 22d: ixor
      // 22e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 231: sipush 8684
      // 234: ldc2_w 435416924458494831
      // 237: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 23a: iushr
      // 23b: sipush 21494
      // 23e: ldc2_w 3357437480627951958
      // 241: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 244: iand
      // 245: ixor
      // 246: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 249: sipush 21494
      // 24c: ldc2_w 3357437480627951958
      // 24f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 252: iand
      // 253: isub
      // 254: ldc2_w 4864688362092821
      // 257: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ifeq 264
      // 25f: return
      // 260: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 263: athrow
      // 264: aload 0
      // 265: sipush 21602
      // 268: ldc2_w 7123103831933542111
      // 26b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 26e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 271: ixor
      // 272: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 275: sipush 15806
      // 278: ldc2_w 6174657566775162663
      // 27b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 27e: iand
      // 27f: iushr
      // 280: sipush 5107
      // 283: ldc2_w 8225845836619946358
      // 286: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 289: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 28c: ixor
      // 28d: sipush 24545
      // 290: ldc2_w 7199340633959879943
      // 293: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 296: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 299: sipush 15806
      // 29c: ldc2_w 6174657566775162663
      // 29f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2a2: iand
      // 2a3: isub
      // 2a4: ishl
      // 2a5: ior
      // 2a6: ldc2_w 3224096324965021
      // 2a9: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: ifeq 349
      // 2b1: aload 1
      // 2b2: aload 0
      // 2b3: sipush 11476
      // 2b6: ldc2_w 1234983468873984327
      // 2b9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 2bc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2bf: sipush 21494
      // 2c2: ldc2_w 3357437480627951958
      // 2c5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2c8: iand
      // 2c9: i2l
      // 2ca: lsub
      // 2cb: l2i
      // 2cc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cf: sipush 8684
      // 2d2: ldc2_w 435416924458494831
      // 2d5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2d8: iushr
      // 2d9: sipush 21494
      // 2dc: ldc2_w 3357437480627951958
      // 2df: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2e2: iand
      // 2e3: sipush 21494
      // 2e6: ldc2_w 3357437480627951958
      // 2e9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2ec: iand
      // 2ed: ixor
      // 2ee: sipush 8684
      // 2f1: ldc2_w 435416924458494831
      // 2f4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2f7: ishl
      // 2f8: sipush 4045
      // 2fb: ldc2_w 2204087652716317276
      // 2fe: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 301: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 304: sipush 8684
      // 307: ldc2_w 435416924458494831
      // 30a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 30d: iushr
      // 30e: sipush 21494
      // 311: ldc2_w 3357437480627951958
      // 314: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 317: iand
      // 318: i2l
      // 319: lsub
      // 31a: l2i
      // 31b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 31e: sipush 21494
      // 321: ldc2_w 3357437480627951958
      // 324: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 327: iand
      // 328: sipush 21494
      // 32b: ldc2_w 3357437480627951958
      // 32e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 331: iand
      // 332: ixor
      // 333: ior
      // 334: ldc2_w 5238006661515282
      // 337: invokedynamic Õ (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w 4684752003554528
      // 33f: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: return
      // 345: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 348: athrow
      // 349: sipush 20307
      // 34c: ldc2_w 2239931221531739583
      // 34f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 352: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 355: sipush 21494
      // 358: ldc2_w 3357437480627951958
      // 35b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 35e: iand
      // 35f: isub
      // 360: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 363: sipush 8684
      // 366: ldc2_w 435416924458494831
      // 369: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 36c: iushr
      // 36d: sipush 21494
      // 370: ldc2_w 3357437480627951958
      // 373: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 376: iand
      // 377: iadd
      // 378: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 37b: ixor
      // 37c: ldc2_w 6630132778049152
      // 37f: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ifne 38c
      // 387: return
      // 388: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 38b: athrow
      // 38c: aload 1
      // 38d: aload 0
      // 38e: sipush 28410
      // 391: ldc2_w 1780673442437588086
      // 394: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 397: sipush 11618
      // 39a: ldc2_w 998019537847592897
      // 39d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3a0: iushr
      // 3a1: sipush 32360
      // 3a4: ldc2_w 5470169743245374669
      // 3a7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3aa: sipush 10964
      // 3ad: ldc2_w 6933138680259321894
      // 3b0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3b3: ishl
      // 3b4: ior
      // 3b5: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3b8: ixor
      // 3b9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3bc: sipush 21494
      // 3bf: ldc2_w 3357437480627951958
      // 3c2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3c5: iand
      // 3c6: isub
      // 3c7: sipush 24299
      // 3ca: ldc2_w 143506439101502544
      // 3cd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3d0: ishl
      // 3d1: sipush 32360
      // 3d4: ldc2_w 5470169743245374669
      // 3d7: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3da: sipush 11618
      // 3dd: ldc2_w 998019537847592897
      // 3e0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3e3: iushr
      // 3e4: sipush 32360
      // 3e7: ldc2_w 5470169743245374669
      // 3ea: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3ed: sipush 10964
      // 3f0: ldc2_w 6933138680259321894
      // 3f3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 3f6: ishl
      // 3f7: ior
      // 3f8: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3fb: ixor
      // 3fc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3ff: sipush 21494
      // 402: ldc2_w 3357437480627951958
      // 405: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 408: iand
      // 409: isub
      // 40a: sipush 8631
      // 40d: ldc2_w 4113704287239449446
      // 410: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 413: iushr
      // 414: ior
      // 415: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 418: sipush 15063
      // 41b: ldc2_w 7500243014725414946
      // 41e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 421: ishl
      // 422: ixor
      // 423: ldc2_w 5548262510942582
      // 426: invokedynamic Õ (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: ldc2_w 5585269149323752
      // 42e: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: aload 0
      // 434: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 437: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$nC6rl6cGOJPNsbJi830DSK5mowvTRq9daeyTvnsUh10q2bScpll2rOiYIkHnG0mLsZ45YoWRfbDSoonMC7USA4YWFQrG0HMRz Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 43a: ldc2_w 6441878437221673
      // 43d: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: checkcast java/lang/Boolean
      // 445: ldc2_w 6566654075757941
      // 448: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: ifeq 47a
      // 450: aload 1
      // 451: aload 0
      // 452: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 455: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$pknav5ztuFlOX498wZgiq1lmlcBCeLeq6HBJ02JRZ06dNaBr4NzsaZkH7WCGHRwcFIoJZQpVtnlwQCAJHIjZEFNyRUoPylGxn Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 458: ldc2_w 6441878437221673
      // 45b: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: checkcast java/lang/Float
      // 463: ldc2_w 3403698864035435
      // 466: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: ldc2_w 4684752003554528
      // 46e: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: goto 47a
      // 476: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 479: athrow
      // 47a: aload 0
      // 47b: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 47e: ifle 4ac
      // 481: aload 1
      // 482: aload 0
      // 483: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 486: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$bHpZfDqpJC3S7dqqAYUHSuEpbOrdYO3isfOMge89p3AhbA3NmHWnMmYf5uVZdfzF7mU2V6TZr5EB9lPxPhUgXUY6UXH84SCHv Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 489: ldc2_w 6441878437221673
      // 48c: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: checkcast java/lang/Float
      // 494: ldc2_w 3403698864035435
      // 497: invokedynamic Õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: fneg
      // 49d: ldc2_w 4684752003554528
      // 4a0: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: goto 4ac
      // 4a8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4ab: athrow
      // 4ac: return
   }

   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      tadIc0miU0GKBGnr1k1V3uZPkzWZ8ycs8gFfAukzGwOYX6BbJEAEsPzp9YUiQwAcqONxpAF7Fhp9zmmuG9IqxQqwzC6RyjyE2 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 004: sipush 12259
      // 007: ldc2_w 6632947973071512953
      // 00a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 00d: sipush 11618
      // 010: ldc2_w 998019537847592897
      // 013: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 016: iushr
      // 017: sipush 12259
      // 01a: ldc2_w 6632947973071512953
      // 01d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 020: sipush 10964
      // 023: ldc2_w 6933138680259321894
      // 026: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 029: ishl
      // 02a: ior
      // 02b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02e: ixor
      // 02f: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 032: sipush 21494
      // 035: ldc2_w 3357437480627951958
      // 038: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 03b: iand
      // 03c: isub
      // 03d: sipush 24299
      // 040: ldc2_w 143506439101502544
      // 043: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 046: ishl
      // 047: sipush 12259
      // 04a: ldc2_w 6632947973071512953
      // 04d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 050: sipush 11618
      // 053: ldc2_w 998019537847592897
      // 056: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 059: iushr
      // 05a: sipush 12259
      // 05d: ldc2_w 6632947973071512953
      // 060: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 063: sipush 10964
      // 066: ldc2_w 6933138680259321894
      // 069: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 06c: ishl
      // 06d: ior
      // 06e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 071: ixor
      // 072: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 075: sipush 21494
      // 078: ldc2_w 3357437480627951958
      // 07b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 07e: iand
      // 07f: isub
      // 080: sipush 8631
      // 083: ldc2_w 4113704287239449446
      // 086: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 089: iushr
      // 08a: ior
      // 08b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08e: sipush 15063
      // 091: ldc2_w 7500243014725414946
      // 094: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 097: ishl
      // 098: ixor
      // 099: ldc2_w 3147390344320937
      // 09c: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ifeq 1a3
      // 0a4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0aa: ldc2_w 3073291561313598
      // 0ad: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ifeq 1a3
      // 0b5: goto 0bc
      // 0b8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 0c0: sipush 12809
      // 0c3: ldc2_w 64028069961480354
      // 0c6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0c9: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cc: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cf: bipush 1
      // 0d0: ishl
      // 0d1: ixor
      // 0d2: ixor
      // 0d3: bipush 3
      // 0d4: iushr
      // 0d5: sipush 18594
      // 0d8: ldc2_w 8295224627144180310
      // 0db: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0de: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e1: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e4: bipush 1
      // 0e5: ishl
      // 0e6: ixor
      // 0e7: ixor
      // 0e8: sipush 7890
      // 0eb: ldc2_w 6155461271715615836
      // 0ee: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0f1: ishl
      // 0f2: ior
      // 0f3: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f6: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f9: bipush 1
      // 0fa: iushr
      // 0fb: ixor
      // 0fc: ixor
      // 0fd: ldc2_w 3780009736500121
      // 100: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ifne 1a3
      // 108: goto 10f
      // 10b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10e: athrow
      // 10f: aload 0
      // 110: sipush 32702
      // 113: ldc2_w 954057374392777277
      // 116: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 119: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11c: sipush 21494
      // 11f: ldc2_w 3357437480627951958
      // 122: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 125: iand
      // 126: i2l
      // 127: lsub
      // 128: l2i
      // 129: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12c: sipush 8684
      // 12f: ldc2_w 435416924458494831
      // 132: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 135: iushr
      // 136: sipush 21494
      // 139: ldc2_w 3357437480627951958
      // 13c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 13f: iand
      // 140: sipush 21494
      // 143: ldc2_w 3357437480627951958
      // 146: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 149: iand
      // 14a: ixor
      // 14b: sipush 8684
      // 14e: ldc2_w 435416924458494831
      // 151: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 154: ishl
      // 155: sipush 2967
      // 158: ldc2_w 7700618230366375452
      // 15b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 15e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 161: sipush 8684
      // 164: ldc2_w 435416924458494831
      // 167: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 16a: iushr
      // 16b: sipush 21494
      // 16e: ldc2_w 3357437480627951958
      // 171: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 174: iand
      // 175: i2l
      // 176: lsub
      // 177: l2i
      // 178: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17b: sipush 21494
      // 17e: ldc2_w 3357437480627951958
      // 181: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 184: iand
      // 185: sipush 21494
      // 188: ldc2_w 3357437480627951958
      // 18b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 18e: iand
      // 18f: ixor
      // 190: ior
      // 191: ldc2_w 2873058050334521
      // 194: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ifne 1a8
      // 19c: goto 1a3
      // 19f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a2: athrow
      // 1a3: return
      // 1a4: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a7: athrow
      // 1a8: aload 0
      // 1a9: sipush 15320
      // 1ac: ldc2_w 918969218674864456
      // 1af: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1b2: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b5: sipush 21494
      // 1b8: ldc2_w 3357437480627951958
      // 1bb: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1be: iand
      // 1bf: isub
      // 1c0: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c3: sipush 8684
      // 1c6: ldc2_w 435416924458494831
      // 1c9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1cc: iushr
      // 1cd: sipush 21494
      // 1d0: ldc2_w 3357437480627951958
      // 1d3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1d6: iand
      // 1d7: iadd
      // 1d8: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1db: ixor
      // 1dc: ldc2_w 4864688362092821
      // 1df: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ifeq 1ec
      // 1e7: return
      // 1e8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1eb: athrow
      // 1ec: aload 0
      // 1ed: sipush 28951
      // 1f0: ldc2_w 7121664025069943804
      // 1f3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 1f6: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f9: sipush 21494
      // 1fc: ldc2_w 3357437480627951958
      // 1ff: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 202: iand
      // 203: ixor
      // 204: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 207: sipush 8684
      // 20a: ldc2_w 435416924458494831
      // 20d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 210: ishr
      // 211: sipush 21494
      // 214: ldc2_w 3357437480627951958
      // 217: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 21a: iand
      // 21b: isub
      // 21c: ldc2_w 3224096324965021
      // 21f: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ifeq 26f
      // 227: aload 1
      // 228: aload 0
      // 229: sipush 10878
      // 22c: ldc2_w 6731014653348454610
      // 22f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 232: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 235: sipush 21494
      // 238: ldc2_w 3357437480627951958
      // 23b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 23e: iand
      // 23f: ixor
      // 240: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 243: sipush 8684
      // 246: ldc2_w 435416924458494831
      // 249: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 24c: ishr
      // 24d: sipush 21494
      // 250: ldc2_w 3357437480627951958
      // 253: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 256: iand
      // 257: isub
      // 258: ldc2_w 5238006661515282
      // 25b: invokedynamic Õ (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: ldc2_w 5959574701030882
      // 263: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: goto 26f
      // 26b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 26e: athrow
      // 26f: sipush 29712
      // 272: ldc2_w 2097603526207405807
      // 275: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 278: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27b: bipush 2
      // 27c: ishl
      // 27d: ixor
      // 27e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 281: bipush 1
      // 282: iushr
      // 283: ixor
      // 284: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 287: bipush 1
      // 288: ishl
      // 289: ixor
      // 28a: ldc2_w 6630132778049152
      // 28d: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: ifne 29a
      // 295: return
      // 296: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 299: athrow
      // 29a: aload 1
      // 29b: aload 0
      // 29c: sipush 13941
      // 29f: ldc2_w 4104826283942526121
      // 2a2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2a5: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2a8: sipush 21494
      // 2ab: ldc2_w 3357437480627951958
      // 2ae: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2b1: iand
      // 2b2: isub
      // 2b3: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b6: sipush 8684
      // 2b9: ldc2_w 435416924458494831
      // 2bc: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2bf: iushr
      // 2c0: sipush 21494
      // 2c3: ldc2_w 3357437480627951958
      // 2c6: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 2c9: iand
      // 2ca: iadd
      // 2cb: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ce: ixor
      // 2cf: ldc2_w 5548262510942582
      // 2d2: invokedynamic Õ (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: ldc2_w 5205908850464951
      // 2da: invokedynamic Õ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: return
   }

   public float m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy(int var1) {
      double[] var2 = c<"P">(
         c<"Õ">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 4463753746514502L),
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3913,
         c<"P">(b(24547, 8407876575560587875L), 4277572757807332L),
         3323743620075183L
      );
      return (float)(
         c<"P">(c<"P">(var2[1], var2[0], 4118519315328893L), 6011174253648863L)
            - npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn
      );
   }

   public float m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L(int var1) {
      float var2 = c<"Õ">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5866555608560098L);
      if (c<"Õ">(
         this,
         (
               (
                        (a(15874, 2328622227705214080L) >>> a(7143, 5638286884398043418L) | a(14247, 8930379928951143760L) << a(29085, 7792568032493173607L))
                              - (
                                 (
                                       (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                ^ var1
                                          )
                                          & a(31234, 6260932865466724560L)
                                    )
                                    << 2
                              )
                           ^ var1
                     )
                     - (
                        (
                              (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       ^ var1
                                 )
                                 & a(5681, 8169024051385998502L)
                           )
                           << 1
                     )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            )
            - (
               (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        ^ var1
                  )
                  & a(5681, 8169024051385998502L)
            ),
         3224096324965021L
      )) {
         var2 = npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn;
         if (c<"P">(
            c<"P">(
                  (
                        (
                              a(8690, 7826577118625442628L)
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             - var1
                                       )
                                    >>> a(24478, 1958249360322188586L)
                                 | a(22327, 4465034537907019136L)
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             - var1
                                       )
                                    << a(31652, 58180489550426403L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              + var1
                     )
                     - var1,
                  3718598048273075L
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            6630132778049152L
         )) {
            var2 = gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd.m$$6W17VFzuds5T6cOVlT6zM6SJ20NYsxBnu0W5C71qEWI2FZFLkPhmeFTdwgqshSYKE7KOMYsV3zArc6IWsLcjb7k7DuYfgI08d;
         }

         if (c<"Õ">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3913.field_54155,
            5760042849558570L
         )) {
            var2 = -var2;
         }
      }

      return var2;
   }

   public void onEnable() {
      this.m$$emWGWtBX2ma5j6wBKUPNAwLjpb8yRNSYLrc0CtNRHWbQb70g0FtExD228Jz5RbkHFEJipZRL3EI4B3tMQHHlkRQq3JhvrXtN8 = 0.0;
      this.m$$TVqVEry1nha8HIP2TkCnywuanZZP0lA5FA1snJBbZtABptiDoFCRkBQwSwnhJwGAH7ZIH7J72T0z9MBDeP75kFKxjamBLeJ6b = this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 = c<"P">(
         6104213427067506L
      );
   }

   public boolean m$$RZmVG2b0Yj5DlnfUARtV9yaEacyFbA8FhA6ww7XZX5qKi1sbNVjn40lXLwnLJVKaW8GMkD5jFuY5BQQ43I7xeDkNXPSBkXrLw(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 09: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 0c: ldc2_w 5760042849558570
      // 0f: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: ifne e6
      // 17: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1d: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 20: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 23: ldc2_w 3238890331338427
      // 26: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq ee
      // 2e: goto 35
      // 31: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: aload 0
      // 36: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 39: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$ucWpBR6duUIG3ELgvokYmL0ELzAF8DtMCxqHiJ4Z4ZwB4IQO1Rv2txA7070NrlVq8UwNhG33eGAyochLVVQqqlmt4YqOtAFAU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 3c: ldc2_w 6441878437221673
      // 3f: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$N26uHosAYG5pUVlahZP5jTSDPZCFew1xFWwPjmIEJZ6RQbGCjuZI4uZQGM22L2gpxeJbtOSdvdyStrZS8MXMC11iNcGUbf5H0 Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
      // 47: if_acmpne ee
      // 4a: goto 51
      // 4d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 50: athrow
      // 51: sipush 9865
      // 54: ldc2_w 1375153898679381045
      // 57: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 5a: ldc2_w 3718598048273075
      // 5d: invokedynamic P (IJ)I bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: iload 1
      // 63: sipush 30619
      // 66: ldc2_w 8885938127907716358
      // 69: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 6c: isub
      // 6d: ixor
      // 6e: sipush 4825
      // 71: ldc2_w 5444611162047387737
      // 74: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 77: iadd
      // 78: sipush 8684
      // 7b: ldc2_w 435416924458494831
      // 7e: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 81: ishl
      // 82: sipush 8463
      // 85: ldc2_w 9013512895692811191
      // 88: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 8b: ldc2_w 3718598048273075
      // 8e: invokedynamic P (IJ)I bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: iload 1
      // 94: sipush 27043
      // 97: ldc2_w 3877913194804437838
      // 9a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 9d: isub
      // 9e: ixor
      // 9f: sipush 11438
      // a2: ldc2_w 2226064382663960177
      // a5: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // a8: iadd
      // a9: sipush 8684
      // ac: ldc2_w 435416924458494831
      // af: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // b2: iushr
      // b3: ior
      // b4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b7: sipush 25489
      // ba: ldc2_w 6444279754273515882
      // bd: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // c0: iadd
      // c1: ixor
      // c2: ldc2_w 6272362749794620
      // c5: invokedynamic P (IJ)I bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: sipush 27043
      // cd: ldc2_w 3877913194804437838
      // d0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // d3: isub
      // d4: ldc2_w 3818824440364384
      // d7: invokedynamic P (IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: ifeq ee
      // df: goto e6
      // e2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // e5: athrow
      // e6: bipush 1
      // e7: goto ef
      // ea: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // ed: athrow
      // ee: bipush 0
      // ef: ireturn
   }

   public void m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr(int var1) {
      double var2 = c<"P">(
         -c<"Õ">(
            (Float)c<"Õ">(
               this.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI.m$$bHpZfDqpJC3S7dqqAYUHSuEpbOrdYO3isfOMge89p3AhbA3NmHWnMmYf5uVZdfzF7mU2V6TZr5EB9lPxPhUgXUY6UXH84SCHv,
               6441878437221673L
            ),
            3403698864035435L
         ),
         (a(26997, 5549918191468929924L) ^ var1 >>> 4)
               - (
                  ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 2
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               & var1,
         4593696884393584L
      );
      Vec3d var4 = this.m$$3CNKTZNCCgK1qu3EPSr6JGYfQZMGGECM1Jk5OldBaCWAEWjypdEJ8816QnMe8t5uqaWvVFoSFQAsV8H56jNZ48zOLyQ0lvXbf;
      Vec3d var5 = c<"P">(
         -c<"Õ">(
            (Float)c<"Õ">(
               this.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI.m$$bHpZfDqpJC3S7dqqAYUHSuEpbOrdYO3isfOMge89p3AhbA3NmHWnMmYf5uVZdfzF7mU2V6TZr5EB9lPxPhUgXUY6UXH84SCHv,
               6441878437221673L
            ),
            3403698864035435L
         ),
         c<"Õ">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 4463753746514502L),
         c<"P">(
               (a(18712, 8130752370860114935L) ^ var1 << 3)
                     + (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(15063, 7500243014725414946L)
                     )
                  ^ var1,
               6272362749794620L
            )
            - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         2760225990200862L
      );
      double var6 = c<"Õ">(var4, 4180843547767600L);
      double var8 = c<"Õ">(var5, 4180843547767600L);
      double var10 = c<"Õ">(var5, 4384019183416480L);
      double var12 = c<"P">(var2, 2992721154131040L);
      var12 = var12
         * var12
         * c<"P">(c<"P">(b(6672, 5201732507159076753L), 4277572757807332L), var10 / c<"P">(b(28657, 308237150725991013L), 4277572757807332L), 6341603720400379L);
      var4 = c<"Õ">(
         var4,
         0.0,
         c<"P">(b(10560, 6743464698445081801L), 4277572757807332L)
            * (c<"P">(b(2480, 2536879213930843177L), 4277572757807332L) + var12 * c<"P">(b(29580, 1349847721061643780L), 4277572757807332L)),
         0.0,
         5659859647764490L
      );

      label18: {
         try {
            if (!(var2 < 0.0) || !(var8 > 0.0)) {
               break label18;
            }
         } catch (InvalidIdentifierException var16) {
            throw a(var16);
         }

         double var14 = var6 * -c<"P">(var2, 2742967587619109L) * c<"P">(b(5685, 3612090254682002339L), 4277572757807332L);
         var4 = c<"Õ">(
            var4,
            -var5.field_1352 * var14 / var8,
            var14 * c<"P">(b(12656, 1738528741563872485L), 4277572757807332L),
            -var5.field_1350 * var14 / var8,
            5659859647764490L
         );
      }

      c<"Õ">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         c<"Õ">(
            var4,
            c<"P">(b(32046, 4388472754727221424L), 4277572757807332L),
            c<"P">(b(29953, 6231668135153856668L), 4277572757807332L),
            c<"P">(b(10524, 3626248492323646595L), 4277572757807332L),
            3963817261314657L
         ),
         3505612555466172L
      );
      this.m$$3CNKTZNCCgK1qu3EPSr6JGYfQZMGGECM1Jk5OldBaCWAEWjypdEJ8816QnMe8t5uqaWvVFoSFQAsV8H56jNZ48zOLyQ0lvXbf = c<"Õ">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5362590988133098L
      );
   }

   public static String m$$qwMctpe4UEedZ0DznuMsgRFIEni4O8A3tLapvSwuJpox6yuBqXW566gOQIfndvXo5q3tEIZaoxERB6WR4rmsNnyA47zr5GnAT(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{85, 54, -27, -79, -105, 115, -31, 79, 86, 6};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG(int var1) {
      try {
         if (m$$u9mLO7827bwBYrXPP4Y3ATD58kwpy2SkZs6Bx3XlRGj76xZfutuSzN7Nb4u5NuZOWIPPNhsxMZK3kovfHVCSOTqRFU51R2por == null) {
            return false;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return c<"Õ">(
         m$$u9mLO7827bwBYrXPP4Y3ATD58kwpy2SkZs6Bx3XlRGj76xZfutuSzN7Nb4u5NuZOWIPPNhsxMZK3kovfHVCSOTqRFU51R2por,
         (
               (
                     (a(30798, 1457905807107584701L) ^ var1 + a(4697, 2347768369460779220L)) + a(16052, 4830216335883809864L) >>> a(4452, 1717694709006343110L)
                        | (a(31681, 7305460384921678187L) ^ var1 + a(4697, 2347768369460779220L)) + a(4452, 1717694709006343110L)
                           << a(24545, 7199340633959879943L) - a(4452, 1717694709006343110L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            )
            - a(4697, 2347768369460779220L),
         5297663196875452L
      );
   }

   public boolean m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 3073291561313598
      // 009: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 09e
      // 011: aload 0
      // 012: getfield me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 015: sipush 9009
      // 018: ldc2_w 4110385932023277982
      // 01b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 01e: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 021: bipush 1
      // 022: ishl
      // 023: ixor
      // 024: iload 1
      // 025: iadd
      // 026: sipush 10964
      // 029: ldc2_w 6933138680259321894
      // 02c: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 02f: iushr
      // 030: sipush 1502
      // 033: ldc2_w 2895315385203560244
      // 036: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 039: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03c: bipush 1
      // 03d: ishl
      // 03e: ixor
      // 03f: iload 1
      // 040: iadd
      // 041: sipush 11618
      // 044: ldc2_w 998019537847592897
      // 047: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 04a: ishl
      // 04b: ior
      // 04c: iload 1
      // 04d: bipush 4
      // 04e: iushr
      // 04f: ixor
      // 050: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 053: isub
      // 054: ldc2_w 3147390344320937
      // 057: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ifeq 09e
      // 05f: goto 066
      // 062: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 065: athrow
      // 066: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 069: getfield me/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ.m$$iODZQMriQVEwwX51dQQRvG8u60pmy3mnmQJvQOjX4CuExQqweeYSEFmRSVPJhnslGlKsCw7qQxDBS2AfuAd7n9vfGkwrvuqtb Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 06c: ldc2_w 6441878437221673
      // 06f: invokedynamic Õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: checkcast java/lang/Boolean
      // 077: ldc2_w 6566654075757941
      // 07a: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ifeq 09e
      // 082: goto 089
      // 085: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 088: athrow
      // 089: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 08c: ldc2_w 3936270973487654
      // 08f: invokedynamic Õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ifne 0a4
      // 097: goto 09e
      // 09a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09d: athrow
      // 09e: bipush 1
      // 09f: ireturn
      // 0a0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a3: athrow
      // 0a4: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 0a7: getfield me/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ.m$$L8JIq2I7cPxegJQqopvjlpOfAWbrkUnDMI5bkcpiW3ZwMW89aDBc4WvIdeytcfY05SaEsfvwXmkaGcoozZLfgbA1uEPBhV1WC Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 0aa: sipush 13419
      // 0ad: ldc2_w 1244794267080634852
      // 0b0: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.b (IJ)J
      // 0b3: sipush 10817
      // 0b6: ldc2_w 7346606395144085689
      // 0b9: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0bc: sipush 28022
      // 0bf: ldc2_w 5807330992437749726
      // 0c2: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0c5: ixor
      // 0c6: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c9: iload 1
      // 0ca: ixor
      // 0cb: isub
      // 0cc: iload 1
      // 0cd: sipush 15806
      // 0d0: ldc2_w 6174657566775162663
      // 0d3: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0d6: iadd
      // 0d7: ixor
      // 0d8: sipush 4452
      // 0db: ldc2_w 1717694709006343110
      // 0de: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0e1: iushr
      // 0e2: sipush 29950
      // 0e5: ldc2_w 2038818616291065371
      // 0e8: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0eb: sipush 30309
      // 0ee: ldc2_w 7924337621264628931
      // 0f1: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 0f4: ixor
      // 0f5: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f8: iload 1
      // 0f9: ixor
      // 0fa: isub
      // 0fb: iload 1
      // 0fc: sipush 15806
      // 0ff: ldc2_w 6174657566775162663
      // 102: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 105: iadd
      // 106: ixor
      // 107: sipush 1401
      // 10a: ldc2_w 4706220074137817078
      // 10d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 110: ishl
      // 111: ior
      // 112: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 115: sipush 11618
      // 118: ldc2_w 998019537847592897
      // 11b: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 11e: iadd
      // 11f: ixor
      // 120: ldc2_w 6694738979064677
      // 123: invokedynamic Õ (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ifne 131
      // 12b: bipush 1
      // 12c: ireturn
      // 12d: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 130: athrow
      // 131: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.m$$dbYiSRPEkmiAtOCH3QrnqQ0VWEWB2sieqdipozsAEqJA1ZBB6C4JPqLqlCPotUFlGhEUSTkVIIA8IpQVP0UzQQmPkHWy9h0G8 Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 134: sipush 2354
      // 137: ldc2_w 7828855572952712171
      // 13a: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 13d: sipush 2105
      // 140: ldc2_w 7094853166779040457
      // 143: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 146: ixor
      // 147: bipush 5
      // 148: iushr
      // 149: sipush 30853
      // 14c: ldc2_w 7832112910203482715
      // 14f: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 152: sipush 21399
      // 155: ldc2_w 507663416597174531
      // 158: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 15b: ixor
      // 15c: sipush 14536
      // 15f: ldc2_w 4869206620306977313
      // 162: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 165: ishl
      // 166: ior
      // 167: iload 1
      // 168: bipush 3
      // 169: iand
      // 16a: iadd
      // 16b: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16e: bipush 2
      // 16f: sipush 15063
      // 172: ldc2_w 7500243014725414946
      // 175: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 178: ishl
      // 179: iand
      // 17a: ixor
      // 17b: iload 1
      // 17c: bipush 1
      // 17d: sipush 8684
      // 180: ldc2_w 435416924458494831
      // 183: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 186: ishl
      // 187: iand
      // 188: isub
      // 189: getstatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 18c: bipush 1
      // 18d: sipush 20801
      // 190: ldc2_w 2743920942707792881
      // 193: invokestatic me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.a (IJ)I
      // 196: ishl
      // 197: iand
      // 198: ixor
      // 199: ldc2_w 2905644391705632
      // 19c: invokedynamic Õ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$jm3OiIfWrq55P4rDRcBNXBMLC1G8OapnJstjYupKmF6PwvoMgFgZXepjnwanptValik3K2NTkmapmdH1ob32HGtlH85F8iXui.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ireturn
   }
}
