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
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..G96MWH4mQDnI5lpM3KHPhCkJexXbJjzZ284oaupNY3CbutkAIBNkXTzlSeJNsQcbJNnE2jra9kQjN8oHlpESO4y1n6il8WIt7;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.m..tadIc0miU0GKBGnr1k1V3uZPkzWZ8ycs8gFfAukzGwOYX6BbJEAEsPzp9YUiQwAcqONxpAF7Fhp9zmmuG9IqxQqwzC6RyjyE2;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.InvalidIdentifierException;

public class m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY
   extends G96MWH4mQDnI5lpM3KHPhCkJexXbJjzZ284oaupNY3CbutkAIBNkXTzlSeJNsQcbJNnE2jra9kQjN8oHlpESO4y1n6il8WIt7 {
   public static final nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$gARhONtNPVdtBmvTjm8Lu2ivPWE4Sh7Dro01jm4brtTuSfE4XtU0Dh5fuzOwDo272nWbOrcMy5d77e2ixbzskfzlpCziqLLmZ;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$God7dzOIwl8GCaWUdZqwwDYSZ4gJ6DVaa7LJSXHBzUARh8wCjjptxYjLY3qXo6XbhnHcP4zLzxum0fRwORbF7kB4ioguf1bgO = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$3tp0EONvOibqXh3TRUOAKQ7zc23TN2VHFcBp6RCrpauuuiIj2HFJX3AAeMjDqwB78q52noxQAwGjiXo2v0Rs7GPJUCqjhVhsY = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   public boolean m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA;
   public boolean m$$kLUqySTLSIYaqei5olOj0jc9Q82TwoYwiikfmm875Cr9N55z1jAYpe2oRsqt6ZXbl1VYNVG6xjYOuMNMb9cWrfiT9I2SDHQpm;
   public boolean m$$bh55UTNtodFuqP1Lms4bOuT2dlq2mBFrARB9OPiBni7VivuldHGsZL4SQAdMYrG6iQ18NFXxuYu6WXv6myXNDMajj3W4hPyk4;
   public float m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3;
   public float m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] i = new Object[123];
   public static final String[] j = new String[123];

   public m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY(
      0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh var1
   ) {
      super(var1);
   }

   static {
      c();
      long var8 = 5862870988551430660L;
      long[] var14 = new long[129];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"GgoPHColEYKdD48rJXJJ",1954610766>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"OXy8CctvWPvSsrX5LfEw",506668704>()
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
                     d = new Integer[129];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        24470, 1790113567790132652L
                     );
                     long var0 = 6883113340884594025L;
                     long[] var6 = new long[30];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"rMbJBMHqkXude4yw6Tup",490607657>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"vaBcjyuO0SwbF9jqiHRl",818473462>()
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
                                    f = new Long[30];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = c<"f">(
                                       b(10219, 3527129516174131125L), 7797643264035835L
                                    );
                                    m$$gARhONtNPVdtBmvTjm8Lu2ivPWE4Sh7Dro01jm4brtTuSfE4XtU0Dh5fuzOwDo272nWbOrcMy5d77e2ixbzskfzlpCziqLLmZ = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"b5RalzApTmDXm6MpDmRq",1161048895>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"9BzfeUqdc3gqYt8VwdmF",2072074471>()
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

                  var13 = (var12 = (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"FTVZwv6nbPloSRyHzUKv",199262628>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx<"Whn5ML4EqrigSfRyQXeF",1907746655>()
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
               case 0 -> 46;
               case 1 -> 31;
               case 2 -> 54;
               case 3 -> 20;
               case 4 -> 62;
               case 5 -> 8;
               case 6 -> 26;
               case 7 -> 15;
               case 8 -> 0;
               case 9 -> 43;
               case 10 -> 36;
               case 11 -> 42;
               case 12 -> 14;
               case 13 -> 49;
               case 14 -> 17;
               case 15 -> 60;
               case 16 -> 53;
               case 17 -> 33;
               case 18 -> 52;
               case 19 -> 28;
               case 20 -> 16;
               case 21 -> 41;
               case 22 -> 32;
               case 23 -> 23;
               case 24 -> 45;
               case 25 -> 22;
               case 26 -> 61;
               case 27 -> 7;
               case 28 -> 50;
               case 29 -> 12;
               case 30 -> 24;
               case 31 -> 1;
               case 32 -> 19;
               case 33 -> 58;
               case 34 -> 11;
               case 35 -> 4;
               case 36 -> 30;
               case 37 -> 5;
               case 38 -> 47;
               case 39 -> 51;
               case 40 -> 29;
               case 41 -> 34;
               case 42 -> 18;
               case 43 -> 37;
               case 44 -> 59;
               case 45 -> 56;
               case 46 -> 3;
               case 47 -> 9;
               case 48 -> 27;
               case 49 -> 40;
               case 50 -> 6;
               case 51 -> 48;
               case 52 -> 55;
               case 53 -> 2;
               case 54 -> 63;
               case 55 -> 21;
               case 56 -> 44;
               case 57 -> 57;
               case 58 -> 39;
               case 59 -> 13;
               case 60 -> 25;
               case 61 -> 10;
               case 62 -> 38;
               default -> 35;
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
      int var3 = (var0 ^ (int)var1 ^ 6234) & 32767;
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
      i[0] = ">o\u0013M\"\u0007>o\u0004\u0011.\b$$\u0004\u000f.\u001d#UUT{W";
      i[1] = float.class;
      j[1] = "java/lang/Float";
      i[2] = "[.q#)AU'6+.Z\u0018&{j$ml\u001f9\u0003\u0012xP.\u0006\u001e\u0018]g.\u0007\u001d'~\u000ey1($\u001a_ m+\u0019Fa\u00061:3a@\n\u000f\u0000:O}\u0012\b\t)\u007f\u000f\u0018.#&[\u0002\u0012g=ww}1\u001c69]p\u0012:\u001c\fmz\u0004o)\u0011\u0018n<+\u00047\u0018\u0004-\u000b\u001a\u0014CB\u007f0(\u0011";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "uh\u0012r#U{aUz$N6`\u0018; n~tl,\bwY]_s\u0018SZZFj\u001aP^[pN}\u000erwzq\u0004BvxZg\u001emr9[R\u0000KB5\bW\u0018lNCeI\u0002nqDFQ8\\)es~9O{dKh\u0007\r_[\u000bZ\u0006[s|\u000eu\u0005\u007fmi~y\u0013qtLsq\f";
      i[5] = ".@ZpXr.@M,T}4\u000bM2Th3z\u001ck\f-";
      i[6] = "\r\rg6 \u0014\u0003\u0004 >'\u000fN\u0005m\u007f\u000eBV%\u001e\u0013}\u00161,'\u0012|\u0017\u0010%z\u0010\u0001+\b+\"\u0011,\u00038\n\u000313!RP}4(\u000e\u0010&\u0010h\n\u0019\u0015\u001c\"\u001a\u00009.\u0003\u0011\u000f3\u00173\r\u0003\u0015:*\u0003\n\u0003\u0015'>R\u0002;:p\u00101\u0002\u0007c&3\f\u0018\f\b\u0006O\u0019Y'm \u0017X?\u0000/~";
      i[7] = void.class;
      j[7] = "java/lang/Void";
      i[8] = "\u0007E\u001b6[;\tL\\>\\ DM\u0011\u007f\u0007<ReY\r`\u001f8uO(\u000b0\u0005\u0016\u007f0Q\u00153zs>[8\b\u0010SnW9+Yq\u001dA6<h\u0001\u001eq`,tX\u000e|6\u001cNSo\u0004\u0019#mek\u000b\u0011>Ioc\u000682F]\bG\u000e/T\u0003\u0014c-,umkA`\u001agB=Ab&f{\u0017k";
      i[9] = "\bS\u000egC\u000f\u0006ZIoD\u0014K[\u0004.K10DNBM1Qf\u0015g\u007f\u000e\r^ym]\u0012 DePc\u0016-\u000fdFC7UdR_CS\u0013}\u0016pL6V|p8h\u0005Qe\u0010Pb&\na\u0013OA,0\u007fDmk!7CP<}\b\fxQyx/\u0004\u0004B~G4\u0000\u000eX{\u001e\u0011\r\u0002QBG";
      i[10] = long.class;
      j[10] = "java/lang/Long";
      i[11] = "OypjepDva%\u0002rQ}an9";
      i[12] = "wp\f3![yyK;&@4x\u0006z%Sp\"N\u0011\u000f^x{r5/qWt@\u001f-XRas\u0016 XTFi3|FX\"G.\u0018[}\u007fd8%\\yQq/}pu}\u0014\b\u001b\r\"QL\rp^mAWi.\u0005#$f1\u0001\u0000o#P: GimS&\u001cRoWl/\u0010MSvK\u0018}";
      i[13] = "n\u0000c%fee\u000frj\u0007kn\u0004v0";
      i[14] = "\u0003\u0003\u000b.H>\b\f\u001aa$=\u0006\u000e\u0018.\b";
      i[15] = boolean.class;
      j[15] = "java/lang/Boolean";
      i[16] = "};#\u0006`\u0005};4Zl\ngp4Dl\u001f`\u0001`\u001c;";
      i[17] = "!C\u001eV'K!C\t\n+D;\b\t\u0014+Q<y[Js\u0015";
      i[18] = "3h}\"\u0010X3hj~\u001cW)#j`\u001cB.R8:K\u0000";
      i[19] = "a#%./\u0012o*b&(\t\"+/g.7i,B\n?N<-2'04}$\u007f6\u0014E}>x\u0013\u001e0A~:9\u0014\u00149\u0016Ju\u0016?Bw]\nt\tTq2v~\u0012],o\u0014\r\u001bG\u001cy;.>@\u0002j\u0012~\u0017C\u007f[!\u0012\u000eH\u001eS\u0001s:\u007f\fl7\n\u0011>!@!\u0004>b |\u000f\u0000";
      i[20] = " \u0000/XK& \u00008\u0004G):K8\u001aG<=:jA\u001f}";
      i[21] = "\u001e&\u0016g\u0019F\u0015)\u0007(qF\u001b&\u0014";
      i[22] = double.class;
      j[22] = "java/lang/Double";
      i[23] = "\u001eq\u0014\tZ4\u0010xS\u0001]/]y\u001e@k!\u0001Lx\u0015x\n\u0002Z\b.]k4Z|\u0007]2;uU\\Ck\u0000vh\bP\f\u0000A\u000b\u0014\u0007\u001a%Dp&~\u0011\u0004E]\u0014T\u0012!]t\u000bX)\u0004FT!c\u0018\u0001W\b\u0010E7:CT7`\u0011DYs]cnFF\u0002\u0016d);^X\r\u00042\u0019zK7I";
      i[24] = "\u001c\u001a_8'\u001e\u001c\u001aHd+\u0011\u0006QHz+\u0004\u0001 \u0018#yE";
      i[25] = "~\u001cX\u007f\\=~\u001cO#P2dWO=P'c&\u001ee\u0002";
      i[26] = "C2Z_GBM;\u001dW@Y\u0000:P\u0016}D_/\u0010E\u0018\u001dJ9\fzVbjo\u0001GYtG\u000fLbxf\u0016n.J_\u001b\u001ea\r]A^\u001c\u0003FZC\u001fAo ZoNf#BaY|L4!\u0004\u001dDFe$F\u001d{in6eB\u0015h\u0016#y\u0017\u001bMd>\n^K@\u001a#cYz\u001f \u000esL";
      i[27] = "\n\u001f5j5\u0019\n\u001f\"69\u0016\u0010T\"(9\u0003\u0017%pvnH";
      i[28] = "[\nU$X{P\u0005Dk;vE\u0003";
      i[29] = "K^\u0010W\u0012FEWW_\u0015]\bV\u001a\u001e\u001cpkX\bq\u0013OG]\bI\u0003YCp\u000eo(\u0011hyf\r8jSXJnIsc\u000bg\u0003\u0014EDT\u0007r\u0012y\u0015\rt^\f~pVT\t!b|z}c7g|HKV\u0019\u001dPH\th?GM\u000f\u000b\\(SqrZl#\u001fkv\\iKJu\\mx\u0010";
      i[30] = ":%)np\u000f:%>2|\u0000 n>,|\u0015'\u001fjt)";
      i[31] = "J%";
      i[32] = "/^ '9q$Q1hSr0]:#";
      i[33] = "H\u0018\u0003W YH\u0018\u0014\u000b,VRS\u0014\u0015,CU\"FI|\b\u0013";
      i[34] = "\rg\u0006!\u000et\u0003nA)\toNo\fhWv#U~8\u0017r\bW\u001d\u000b4K\n7O5\u000bA93\u001c\u0016*aYtF%)|QG\u001f:0}&H\u001d\"\u000eO4r\u0010<_q\u0012p\\+SVSX\u0010\u000f\u0016K2Zk\u000e\r}\u0013j~\u001e\u0006w-rQ\u0002\u0001p\u0014Xd\u001e3P)i{>\tV3w`\n\u000f";
      i[35] = "\u0006~E\"\u0012\u0003\bw\u0002*\u0015\u0018EvOk-/#k>\u0001.;<_(&\u001f:#\"'\b>+,bX,L_\u001cP\u00028\u0014\u0006<O9>\u001cZ)q\u000e\u000e\u0018\u001b\u001bw\u00008JY\u0003]Z?\t^RsS*0\u001e C\u001c|*\r\u0000-\u001b=KT\n.\u0007\u0002N#-_\r\u001aO%=M&\b4\r\u001e);\u001b\b";
      i[36] = "_'";
      i[37] = "\u0005\r\u000eeE\t\u000b\u0004ImB\u0012F\u0005\u0004,~.\u0011\u001b\u0019\\c\t\u0007,\u0013rjW\u000b gQ\u001b\u0013\u000b8f|b #\rAkB5P?\u0010yfP'\u0018\u0015O^\u0002:\u001esB\u001a\u001e\u001e\u001b\u0017b{\u0016>+gMh\r:\u001a\u0014kK\u0014\u000b#GYH\u000f\u0002XGM\u001d^\u0011*M0c\u000f9\u001cubo0\\?l{x";
      i[38] = "i+~\u001fMqi+iCA~s`i]Akt\u0011;\u0002\u0010!";
      i[39] = "{Co>o,uJ(6h78Kewh\u0010S|\u001143,yw\u0016$25&\u0014\u000b\u001br;`S&\u001fc\u0004\\v#\u0019D/z\u0014\u00048rzYv\u000655\rSH&\nV\u0001lm/>n,[\u0016\u00170m\u0001_A\u0005\u0006i\u0000&Wr\u001a`\u0012AI\u0019`w,/O8d6{cq \u00070/Nw3+Q";
      i[40] = "{\u0017)u+|e\u001f3:ff\u007f\u0015*fwl\u007f\u0002q@ldt#1}q";
      i[41] = "F<XQ\f6F<O\r\u00009\\wO\u0013\u0000,[\u0006\u001fOU";
      i[42] = "!\ftk\u001cE/\u00053c\u001b^b\u0004~\"\u000fG8\\\u001e@,}>_nC\u0014]'>??\u001e\u001b-\u000b+q\u001f`$17I\u001cd\u001e/0|=yx\u0006#o\u0003k\u0007\u0018\tD'\u0012\u0015+\bPF\u001dt\u001c#`\u0016B\u0015]m\u007fFp?;cP0\u001f?>\u0016HAX\u0005\u0005\u001b_8\u001c\r.(i4\u001d\u00188kRE";
      i[43] = "\u0002K8\u000e9\u001b\fB\u007f\u0006>\u0000AC2G\n\u001b\u001aGC%;\f^Vn\u0005 6,XC4\u0018@ JN\u0001c\u0005\u0015\u001f \f7\u0010;cR\u0007=G[DD\u0007\u001c;\u0007\\t7\u0003\f5tb\u000610?['+(BYtC\u0016*\u0011+_]!\u0017\u000e\rzF\u001b\u0019F!ou\u0011=\u000eYg[%\u0001\u0003>Zw$\u001d";
      i[44] = "\u000bv@?\u0011Y\u0005\u007f\u00077\u0016BH~JvIB2y,5\u0012T/I$\n3\u0001\"t\u0007>\u0013F\u0017T\u001b\u001f@T2Z %/N^p\u0000\u00071|Py!\u000b\u001cY3*/\u001a6aU`(8?\u000f^]Z\u001c\u0013STy8eHF\u0002\u007f\u00056Mu$c^\u001d\u001eo1'>\n\u0001D\ne\r+4\u0003+t:8?";
      i[45] = "v]\bSWcxTO[Px5U\u0002\u001a\fYbBlxwJ,\u000fGQZ:OiHd|=i_RtWOy[\u0010\u0006u})Kmw_uBi\u0015\u000elF#vp\u0006KEUkmok8N\\nONiJl_\u0006\u000f[lk\\]rK\u007fSs}{vnodvwFmk@l|\\H\u000bl\fx";
      i[46] = "{Ir\u0000\u000eVu@5\b\tM8AxI\u000e\nw\u001d;&\u0015sG`\u0011#\r\fZa\u000e\u0001\b\\lo\u001b\u0018\u001d\u0001N\u0014\u0011\u0003-\u0001 g5\u0019\u0013\u000ffa2\u00055oF^\u0013\u0001\u001evge\u0019\n\u0006jD\u001b2?WCeyk51xNa> \u0002\u0001d\u001bh\u001f&UOn;\u001cTP.N\u0018\u0017,MP\u007f\u0019!\f";
      i[47] = "\u001f\u0016[\n_\u0018\u001f\u0016LVS\u0017\u0005]LHS\u0002\u0002,\u001e\u0012\u0007F";
      i[48] = "{N\u0012'&:n\u0019\u00012D4|_\u001c'(\u0006/\u001aE}D8w\u001fM1\"?-H\u0002@";
      i[49] = "hBqB{W?CrO\u0014R}\u0014Z\u0014J[>GF\u0014kg\u0012`&@rt\u0003\u0001^IFj\u000fJ,{kUj|qOJK2cqDnP\u0017s#\u001fDQm}C\u0015fy\f\\OK\u007fj1cCA^r!hE\u0015[Z.S ww\u0006\u001cs|Dur:g@XKW*\\G\u0014{G\u0017fE%\u007f[?\u0006~OhG+Y\u001dLr\u000b`I{K(\\/8";
      i[50] = "RHQ?'R\u0005IR2HWG\u001e``wh\u0011\bZ6*h\u0000W`\u0011vk\u000bjO\b3V;tz\u00165\\\u0014Nx9\u0007p$\u0002a\n#R*|o1\u0017B\u000f\t]\u001d(uQco\"3{\u0010tt\u0006\t[1yT>7c4O\\\u001e\u0019]4^\u0003%\u0005OT\f{45r\fpq'\u0003VQr^X1@\u0004\b\u0006!7QZN=b!\r\u000fT[`9M\u00172T>t\u0003\u001aTSd#Lk";
      i[51] = "7j\u0016ZqQ5)\\@\u0012WazA\tTQ#-w\u007fmK\u000b\u0007g\bP@\u000b\u001feuML|$lDU\u0003\u0002kaB`\u007f\n0]r]@4jyy,[\u001fma]x\f=6IW_Np\fCY^{\u0011;~a\\M#\u0016Mvu^\u0006,uVy\t\u000eg\\Zj\r+8NU[N\u0003o{8([r2A^*C2*'Qt\u000e|'AV.Y3V";
      i[52] = "X\u001c\u0001z\u001a.\u0001\u001fX|u1II(~\u00193\u000b.V'E\u0005!\\4y8\u0011!>#\u0018\u000fd4\t\u0019v:%='\"\u0017\u0013\n\t>\u000f?K\u0015.*\f\f\u001fl*_\r\b\u0013+\u000e\"R\u0019>d\u000e[2\u007f)j *#+*+^Z\u0014\u001dL=)\"\u0007\u001a4(\u0004_9\u00050\u0016\u001c \u0018\u0007D5*\u0017\u0019FO=Z\u0001\u000e M%\u001a\u0019h=\u00102\u001a\u001a\n \u0016ee";
      i[53] = "=G&\r];jF%\u00002>(\u0011\u0003\u0001XjHq\u0005\u0012\u00024Jm\u0010Swf5e &I+gB\r\u0003M\u0019fe2Qw<\\\u00041.\t\u0016yL'.`ga\u0005\u001a\u0001Lk>t7\u0004V\n<D\f\u000f\u000b\u001bFB-*M\u0019h_ 6S*;L)\u0006u5cYz8\f\u0012<y&%r0UBwj\b2;Y,\f\n*{AJ\u0011W={B(\fQj\u0004";
      i[54] = "qG%?:\"d\u00106*X,vV+?4\u001e%\u0013qhX }\u0016z)>''A5X";
      i[55] = "g\u0015t:%\rqQ9y\u001d\t-ABpp*:\u0002LaE\u0016f+~jL\"1\u0017~RT#^]Gul%F\fbs$\u0016q\"Hp\u007f\u0001k\u0000gj,.s\u0012lw\\Wz/bFT\u0000s\u001d\\1Q\u0017FWgmQ\u0017H\u001dHda)J\u0013tfy\u0010n][SS%d fgS\u0011F2l\u000b'\u0005>\t`m%\u001d~\u0011\u0006b{P0\u001c`e!\u0007\u007fm";
      i[56] = "$:a\u0006w`qb:X\u0011\u007f~\u0013f\u0012xr|2\u0007T+&`ncU{w`_";
      i[57] = "+g{Z $?9tIJ7*2fnqesk\u001eP,`|&xWv73W";
      i[58] = ",*`NV\u0017-(9Xn\u0010c:r\\\u001f\u001a\u0002F;{\u001f:3-^E\u0017*t&fA\u000b\n\u007fJK^\u0007\fv\\m@)\u0004\u000b_;CP%\u0006|~q/\u0012\"];gT%\u007fi]\u0011\n\u0019!G{\u0019\fK-io\u001b2\u00175\u007f;e>\u0018pi]s*8\u0002\u007frX\u0015K)]8q^*~X0!\u0015\u0010)i\u007fC\b\u0016~\u0016dKQ\u00113r9@\u0005\u0015Ox}M\u0011Du)<E\u0001u+fa^\u001eK&hj\u001en";
      i[59] = "QZWG\u000bF\u0004C\u0012Ey^\u0011\u00137\u0012FaG\u0005\rD\u001baVZ7cGb]g\u0018z\u0002_my-d\u0004UBC/K6yr\u000f6x\u0012[|q8C&KY\u0004\no\u0019|\u0007n8P\u0002rFy#t8Rgt\u0003L\u0006jbB\u000bl(TbSTW4F\u0002\u0001,F\u0004{Z}&U2_\u0007\u007f\t*\u0014[C\u0000\u0006O\u0010YXXj\u0010\u0010\u0004YY\f\u0012\bDA?PCF_[YR[\u0006G=";
      i[60] = "\u0005\u00178k\u0003[\u0014O05cO\f\u0016?s=H\f\f;\u000f\u0018D\u000e\u000e)m\u0005BYq";
      i[61] = "\tTJ\u0000J\u0017\u0011GVU5OX\t\n9[g\u000bFK\u0019uf\u000blW\u0006sT\u0011\u0018z\u0019xF\u0017Id\u0016~sJELTpu8uV\u0015\u0004Z\u001e\\L\u0012RW>jT\u0003V\u0012\u0006o\u000b\u0015OG?un1{c\u0011\u001eyU\t`9wX\u0003\n\u0010\u0004ZL\u001bws3oy&S\u00175{\t\rpg\u001f\u001eMi\u000fCKAR\u000f\r[\u000bY4\u0006XW\u000f[LRVMD%";
      i[62] = "8 \u0015L-\u0005.dX\u000f\u0015\u0001rt\u0017\u0004H)ge9:,9o\u0007\u001c\u0010q\u001c\u00174\u001c>.\u0000a`\u0002\u0005v\u0003#\u001c(\u0012K\u001b\u000ei\u000b:i\u001b5\u0013*0XT\u000f68\u0016[)81 \u000f,\\\f\u0007\u00068o]\u000e\u0018-![\u001b\u0015\u001e8\u001a|\u000e0\u001e??(4\u001dh-#ET\u0018&\u0005\u0011n\u000b\u0001\u0015\t}/\ra<\u0001\u001b-\u0015!$g\u0014sXo)\u0001\u0013)\u000f X";
      i[63] = "YD\u0012IY/L\u0013\u0001\\;!^U\u001cIW\u0013\t\u0015L\u0014\u000bDZO@\u001fJ\"]\u0015\u0017P;";
      i[64] = "Gr]\u0014J%\u001di\u0002\b3.Au\u0006\u0010_\u001c\u00126[L\tK\u0016`Y\u0013U-\u0014x\u0019\u000b3";
      i[65] = "\t~GR\u0015$\r9LJ$\"\u0004|\u001cHH\u0010P8F\u0016$)\u0014l\u0003\u001e\u001exUd\u0013/D9R}ML@~Ye|";
      i[66] = "m1)l\u000e1xf:yl?j 'l\u0000\r9d\u007f0l`nc#m\nbv#;\u000b";
      i[67] = "#A\u0001d[tuC\u0004n`o~\u0003Q%\u001bxY\f@2\u001b\u0015)\u0014\u0003;\u0006s+\fC#`/zBX9\u0006-b\u0002@_";
      i[68] = "NnN9u`\u0010<@'I|\u0005.];8vdR\u0014\u001c8VU9q\"0F\u00122I&,f\u0019^d9 `\u0010HB'\u000ehmK\u0014$wI`hQ\u0016\b~DI\u0014\u0000sI\u0019}rv-uGST~+'K}@|\u0015{Sk\u0014\u0002\u0019t\u0016}r\u0014\rTdk]?2'OI\u0017\u0016yF\u0018L\u001fF.hJrM76\"\u00169/| &MdI~8fU\u0002F u(XdAz\"g)?\u0015x1(M>E)1\u0019";
      i[69] = "}Y\u0018\u001bh\u007fh\u000e\u000b\u000e\nqzH\u0016\u001bfC*\u000bIE\n}q\bG\rlz+_\b|";
      i[70] = "\"\u0016r[ZbwSrE0w \u0010\u007fP\\EtQ$\t\n\u00126\tyHOp+\u000f.7Kw+\u0013`UVq|l";
      i[71] = "\u0015\t\u001e \u001f\f\r\u001dA$g\u0018\u000b\u0005@zg\u001f\n\u0000Yq]NK\bI@\t\f\u001b\u0013\u0017zXM\u0013\u0003&.\u001a\u001d\b]\u001c\u007f[\u0015\u0018l";
      i[72] = "!+\u0019.3(x(@(\\70~\u0011x\u0004\u0013N\u000b\u0011@\u001c\u0019wc2^\r.sk\u0015Q,,`=\u0014]\u00113Ri\u0016K\u0013me\u0018\u0000b\u00190}\u000b;x\u0002\u001bV\u0013\u000fV\u00139-o\u000f.\u0012h\"\u001c\u001aSe1Ab\"W\u001c4l\u0012\r\u007f1\u001f\u007f*-Of,}j*-\u0004=Cl-I\u00022&m\u000b\u0012f;#6\u0016td#c.pi94c-\u0012t?c\u001c";
      i[73] = "_@\"\u0000gF\u001fF!\u0016\u0015\u001b\fSZLK\u0012O\u0000FLj.c'&\u0018s=rF^\u0011G#~\r,#j\u001c\u001b;q\u0017K\u0002C$q\u001co\u0019f4#GE\u0018\u001c:CMg0}\u001bO\u0013~#@$C\u0019_;P/EMZ\u0013_\u0014 /vOm4|\u001ct;K @\u0000J\u001e[\u001bGLz\u000ef!E}j\u000f_\u0015,\u0005|NJ\u0002\u001d\u0014sB\u0011\u000e{\u0013)\u0015^\u007f";
      i[74] = "U71\r#GDo9SC\\^-\u0015\b?Fd6\u0011\r$TDQe\u0000|Y^7g\u0018<A8*:\u000f<BZ7<XC";
      i[75] = "s'~!\u0014\u0003q\">do\rq.i\u0011\u000e\u0015m\u0014a\u0017\b\u0014|,k[P\u000b{tw;\u0003\u0019{r\u00065\u0012\u0005iy<dS\ryH";
      i[76] = "U\u0004nSnB\u001cL$\r\u0005W\u0000\u0012'~9oL_E\to\u0002\u0015\u007fQYoKvTOnXcQ\u0005Q\bWOj_}\u000fu\rrYFVwqMD\"qG_j\u0000N\u007fJhbG#pno\u0017GaCwRCR}k^`\u0011`Asj]\\D'~h\n\u0015TrjJ\r\u0012gFyFr\u0014pP2eL\u0017C.Qa\u000b\u001c[\u001f";
      i[77] = "lX|\b\u001cz5[%\u000ese}\riO\u000f1=_nHBo?AJp\u0002i\u0015L|WBr._MK\u0013n\u0001FI}!X:\u0018q[BK)\u001bPx\u0018E\u0003yYs\u001f`\u001dLHO<e\u000bj[}6z\u001ePY\u0005NP6~EJ\u0019J\u0018\u001d_O*LiB[X\fa\u0017Bn^\u0003|jc)4IinEsRKq.]\u0015\tI>)\u0010q\b\u0019o)!";
      i[78] = "\u0010\u0017]|\u0005Q\u0011]T\u001a\\\f\nOQvnXO\u001f\r&9\u001a\u0013IIe[\u0007\u0015\u001e6";
      i[79] = "I\u001c>J\b&\\K-_j(N\r0J\u0006\u001a\u0018Ol\u0010VMX\u00146R\u0015/E\u0012a-";
      i[80] = "\u001aU.~$MLW+t\u001fML\u0015M,{QGi), HL\u000f+4`P*";
      i[81] = "\u001c\u0012eH\u0005\u001aH\u001c\u007f\u0003{\u0018\u001e\u0004uO{X\u001a@|U\u001dZ\u0002\u0000d3FXM\u0007)WG\b\u001c\u0007\u0018";
      i[82] = "{0w:\u0000#ngd/b-|!y:\u000e\u001f*d$aRHz&\">\u001b& =}\"b";
      i[83] = "}BW\u001cH\u0011)LMW6\f>\u0003X\u001aG\u0006_\u007f\u0011=G&n\u0014t\u0003O6)\u001fL\u0007S\u0016\"sa\u0018_\u0010+eG\u0006q\u0018Vf\u0011\u0005\b9[ET7w\u000e\u007fd\u0011!\f9\"PwWR\u0005|~Q_TWpPE]j\u000bhF\u0011#f\u0004-Pw5r$_FX\u001eMWtd\u00127\u00066#a\u001agX\u0014~P\u001b]\tUv@*\u001c\u000b\u001b\u007fD\u0013\n\u0006\u0010//C\u0001\nXcID[]\u0017\u0012";
      i[84] = "L\u0003\u000b{\u001d\u0011H\u0000\u00146\"\u0018Z\u0019\u0004mN*\u000eY_6\"\u0014QYU{D\u0013\u000b\u000e\u001a\n";
      i[85] = "RY\u0004\u0011J\u001cV\u001e\u000f\t{\u001a_[_\u000b\u0017(\u000b\u001f\u0005UE\u007f\\ZS\u0013JE\r\u001b[\u0003{";
      i[86] = "&P/%N\u001a A$?p\u0003v\u0011\u0015\u0001\u000b\u001c\u0005F3x\u0001/\u0019x\u001e\u0004\u000f\u001e\nl-%\n7\u0011sp\r,-`\u0002p\u0018\u001e%gV\u0000\u001aH\u001ekD\u00055;\u001efo\u0002x\u001d\u0014b\u0007\u0015y\u001a\u001fcY6?N\u0018\u0014~\u0001#\u0019\u000b9\rw\u0017;&\u000bQ\ry<,\u001dr\n\u0019\n\u0007=O5&O\u0018+d\u0000G\f\u0016f]q|\u0014\u0017e@OzJX\"\f+{\u001a\t\"=";
      i[87] = "\".Nxyy{-\u0017~\u0016f3{n'Y3Y8_\u001aZ\\&\rN6j=y9Z\u0016/Su&|\u0005{H@\b|zM8u*I\bgR\u007f\fB\u0015o=S\u0011~*vlb\u0018z}VdU\t_\u0005h3.\u0018M\tld`/^\u007f]Re\u001aF\bYJ]/G4\\LY\u0010h\u0005Pe&&\u001cD,j 3A\".r`+'-p?.&A**haW";
      i[88] = "I\u0004}\u007f\"8\\Snj@6N\u0015s\u007f,\u0004\u001eV-\"@=^\u0005l)zl\u001f\r|\u0018..O\u0016\"\"\u007foG\u0006\u0013v=?\\X)'|7Li.\"~+\u0012\r/r/+#";
      i[89] = "\u0015jV\u000eh+@/V\u0010\u0002>\u0017l[\u0005n\fC-\u0000\\9[\u0001u]\u001d}9\u001cs\nby>\u001coD\u0000d8K\u0010@\u0007d$\u0005r]\u00013[\u0001u]\u001d}9\u001cs\nb";
      i[90] = "\u000b=\u0005a$k\u001ej\u0016tFe\f,\u000ba*WX`T7v\u0000\u0001.P{wc\u0005i[cF";
      i[91] = ";B2*EV?\u000592tP6@i0\u0018bb\u00043nI55Ae(E\u000fd\u0000m8t";
      i[92] = "%\u0015q\u001e\u00188k\u0010}Xj&wBS@\u0017\"\u0006 bWS3+\u0000ym!=\u00061A\u001b-/\u000b\u0004:^\u0018ze\tnK6\u0006\u0017\u0002d\u001cV!\u0001\u0002E`\n912ZW8\u0011'\u0003hk2>b.q\u0019T\u0011\u0006\u0013sJ&:\u0018$NU\u0000\u001f\u0003\u001e@\u001d,\n0\u0014dUT\u0002\u001e XX3?2!D'\u0003%g_pA\u0004\u007f0\u0010\u0001\u001d\u0003|?\bg\u001f\u001b<'n<\u001dT;j\n=M\u0005;[";
      i[93] = ")O?vLGw\u001d1hp[b\u000fer:Uvj\u0011s\u000b\u0004#I#`Lz\f\u0018gT=xw\u0012&l\fp,dcr;Y\u0015\u0018\u001c1\u0015n0S,LIEqN%n\u0017\u0000\nR3k\u001dG If5\b\\-\u001b\u001bh\u0014z5e\u001eS\u0002e\u001c\u001b![4B\u0005`\u0017y\u0002}\u000e\u001a\u001fm*T\"d\u0003\tJWqG8oHO1_^4J\u00006\u0012:5\u001aQ6#";
      i[94] = "xOT&`\u0016|\b_>Q\u0010uM\u000f<=\"!\tUjQ\u0015f\n\u0012j2\u0011!\u0001\n[";
      i[95] = "lQq\u000e\u000ba6\u0000`J`h!\u0012|\f\u0011b@n5+\u0011Bq\u0005P\u0015\u0019R6\u000eh\u0011\u0005r=bE\u000e\tt4tc\u0010'|Iw5\u0013^]DTp!!j`u57Z]=ASA\u0004acouI\u00023oAaK<owW550`2AS#$@@W|\b\u001b3ku6!PR<p>q\u00026s\u0001s\b\u001ac`\u0007\u000eLZ3u\u000fjM\nbu>";
      i[96] = "@O\u0001)%WU\u0018\u0012<GYG^\u000f)+k\u0011\u001cSsx<QG\t18^LA^Nz\u0006\u0014Z^*{VEZo";
      i[97] = "~CWfxmj\u001dXu\u0012~\u007f\u0016JR),&H2lt))\u0002Tk.~fs";
      i[98] = "\u0000a'I)\nH}\"\u001dX\u000e\u001c*D8 \u000b\bm$8i:^c+\u0013%2m@\"\u0002hTUVK\u0014\u001dVnKc\r\u001f\t|{!\u001f>WV[G*iRNVA\u0002#\u0004th\"\n\u001a\ni7u*\u0003PngR;d @6I.hUSyR=\u001d\u0004ZaK\u000e\u0004\u0004Shy4b5SbPrb\u0002\u000fb}\u0014`\u001aOz\u001b\u001b>W\u0001w}\u001cd\u0000N\u0006";
      i[99] = "\u001a\u0018\u001dCub\u000fO\u000eV\u0017l\u001d\t\u0013C{^KKO\u0019*\t\u000b\u0010\u0015[hk\u0016\u0016B$";
      i[100] = "/;\t;Qr7/V?)s*\u0012\\4Sb %15Tc2o\u000bd\u0015k\"^_&Ep|d\u000egM`M";
      i[101] = "\u0004z\u0007UT.\u0000=\fMe(\tx\\O\t\u001a]<\u0006\u0011YM\nyPWTw[8XGe";
      i[102] = "PV\u001e =\u0000HBA$E\u0001UiO,$\u0014TH&.8\u0011M\u0002\u001c\u007fy\u0019]3H=)\u0002\u0003\t\u0019|!\u00122";
      i[103] = "Y>?U\u0002RXt63[\u000fCf3_i[\u00066o\b>\u0019Z`+L\\\u0004\\7T";
      i[104] = "eYn%^\u007f<Z7#1`t\fnb\r9\u001a{[A\u007f<\u0019\u001bm(t=>FAv`h\u0001m<IOe\u0002AW!A;!iLd\ft3k~r}W\n@Uio@\u001dAx|JNgn_B\bOfAx{po#I^wpzbc_hwI?ZE_\\h;D>U`b\u0019{K\u0019\u000blgDa\u007f\tt'\\\u0007$\u000b; \u0011c%[j  ";
      i[105] = "L}\u0004\f9;\u00198\u0004\u0012S.N{\t\u0007?\u001c\u001a:R_oKXb\u000f\u001f,)EdX`(.Ex\u0016\u00025(\u0012\u0007";
      i[106] = "9y{SAny39\t-l.e\t\u000fiJk-\u007fErk[\u0004%\btDb\u0018y\fF9C\u001b\u0018X\u001dCC\u00130{DKh\u0013?IQ{A\u000f\u0007E|0P%1EOse7q\\IO3\u0018\rg\u0017kN\u0011\u0010v_5B\"\u001clP0O ~eSN@&\u0004KLkh\u0007!v\u001dUa\u0007p7\u0016tc62\t\\3>.@";
      i[107] = "%c^v4\u00153'\u00135\f\u0011o7w6J\u000erP\u001c+S\r\u0001t\u0012\u0019`\u001e\u0003_\u0013$]\u001a\u001d~r8c\u0010\u0018R\\\u0005P\u001f8*H\fp3\u0006&\u0012%HNs#c\u0002P\u0005\u0002v\u0011\u0006mEzpt\u0006|,zGR\u001cW8\u0003tA-|9\bgO?u\u001d\f\"\u0016\u000365\u0011&H&O,\u0002IBG6\u001d|\u007fJ!4\u0005<g,.jHrjJ)0\u001f=\u001b";
      i[108] = "\u001dE\u0012\u0012#8DFK\u0014L%Fq\u001dG&&M<F\u0014r:\u0011XGD#: ";
      i[109] = "@YN\u0012|\u007f\u0016[K\u0018Gd\u001d\u001b\u001eS<sp_\u001a\u0016#x\u0016]\u0002V;\u001eJ\fLM!xH\u0014\fUG";
      i[110] = "t\u001c\u001e+oyu\u001bN+T\u0016{\u0010\u0013fl:\b\u0000b*\u001ey\r\u0006Qk2u)\niY\u0012!0/c-.\u000f3\u001dFS3\u0016\nYF.7w <\u0018-i\f1\u000e_W\u0010$u\nNu\r\u001a*\u0001|Ue/\u000b\nd+&1z\nhl\u0006\u000b\f\rit\u0005\u0003\u00163\u001ap0\u000f\u0018\u001coe.p(Zq\u0017k*']Rw88'[#-=w.\u0007E/%76a";
      i[111] = "Ey\u0003}\u001e\u0010\re\u0006)o\u001e\u0018ba/\u000b\f\u0018\u001e\u000ezU\u0011\u000be\u0004}\u0012\u0015u";
      i[112] = "\n!|\u0001GK\u001fvo\u0014%E\r0r\u0001IwZw)_\u0015 \u000e1~\u0019\u0014\u001a_pv\t%";
      i[113] = "X\u0018\u001dqO_\f\u0016\u0007:1B\u001bY>LlWy\u0019\u0005VRVl\u001a+7\f|j\u0010PCLj\u000bN/iVv[\t\u0007G]y|$2:Kuh(2OX\u001ar\u0014[oZ|p\t\u001f2Xy\u000b\u0005\u0000GA\\v\u0011\u0011X_JR$!mAI[\u001e\\v^Gu\n!M\\\u0018r8>4wIk:?\n\u000eEZI\u0011j]WZO`0X\u0018S\u0013\u00062@XKu\tl\r\u0016F\u0013\u000e6ZY7";
      i[114] = "AJd\"Y3\u001b\u001buf2:\f\tFe\r\u0005Z\u001f|3P\u0005K@F\u0014\f\u0006@}i\rI;pc\\\u0013O1_Y^<}\u001do\u0015G\u000fY?akI4m/D\u001e{\u0018R\u0018\u001atI'I\u0016[cR\u0003s6znr;M\u000e\u007fXz\u001bc0\u007fI% \u007f\"\u001f\u001b]1O\u001fGgW\"y;\u001aex]Pd^\u001af$H1M\u001c\u001bg[`DC}eC \\%&g\f'\u0011A'7]' ";
      i[115] = "m\u0002o?rqu\u00160;\nl~\u001f0#\nbr\u000b(n033\u00038_dqc\u0018fe50k\bW1w`pVm`6h`g";
      i[116] = "iE[fE\u001d<\\\u001ed7\u0005)\f^b\t\u001bl\\<`i\u0005kA4t^\u0006a\u0018<dE\u000b@k\f3Z\u001aer<Fg[yc\u001dl]^Um_G\u000b9Fe\r5\u0007$xx\u001f{o\feK\u0018RF\u0005C\u001c]:V\nen9v{\u0003NcZfE\u000e}b\u001cUv\u0003Jd\u000fDh\u001db|\u001f\u000b\r\t:D\u0000m\u000f\u0011z\\f1^_aF\u00003F\u001fy [1\t\u00184DZaX\u0018\u0005";
      i[117] = "O$\b<\u000e\u001c\u0006lBbe\t\u001a2'\u001b8\u001cxr\u001c\u0001\u0006\u001dmq2`X7k{I\u0014\u0018!\n%6>\u0002=Zb\u001e\u0010\t2}O+m\u001f>iC+\u0018\fQs\u007fB8\u000e7qb\u0006e\f2\nn\u0019\u0010\u0015\u0017wz\b\u000f\u000b\u0001SO8:\u0015\u0002ZuE!\n\fta8\u001a\bSsS'c#\u0002jQ&]\u000b\u0011ZaHgZPRqy3\u0018\u0000I/CbY\bY\u001eDg[\u0014\u0007zE7\n\u00146";
      i[118] = "\u0018RNmv6\r\u0005]x\u00148\u001fC@mx\nH\u0004\u001e4%]O\u0005\u001er%9NUOr\u0014";
      i[119] = "wND\\Ml>@\u0010\u00067t!W\u0010\n^x\u0018Y\u0010\u001aZ\u001e/VHVFx(\f\u001f\u00197";
      i[120] = "\u0001\u0006\u001d[sT\u0000\u0004DMKSN\u0016\u001dv&T#{\f\u000fsUSV\u0003u2\\\u001eG'\u00042F\u0019b-q\u000e\u0006[H'Uvn+\u0004%~\r\u000f<{GH\u001b\tS\u0007MS\u0012T\u000ee>Z\bd\u0018J\u001d\u007f\u000fz\u000bcMV\f\u0007:P!O\u0007f2p@{0t\rF9PqY!P7\u007f-X\u001d~34q_]^\u001bRsG\u001dF}]-\nSK\u001bZw]\u001c:";
      i[121] = "h\u0001k\u00016y2PzE]p%BU?\u000fyo6K8aRT/f>\u0000^RQO \u0019Nf\u0010l\u00017rB\u001ffGc,`TU5\u0007jC/, bIH p\u0003f_@*l\u0004\u000f%W\nf#\u001d,q\"r\u0000:Ru\u0007v\u001cbEF7{ \u001aNd/p#\u0006rU jN\u0018[P\u0017h~g|6\nr\u0018edv\u0012\u0014Cg+q_pB7zqn";
      i[122] = "#\u0010z)VPw\u001e`b(M`QZj\u0017r6G`<Jr'\u0018Z\u001b\u0016q,%u\u0002SL\u001c;@\u001cUF3\u0001B3gj\u0003M[\u0000CH\r3U;wX(Fg\u0017Hov,U(Sa7;N\fiA\u00166n4Wy\u0013\u0000f\u0014yG\u0013\u00119/eUsCA>Uh+?K-cLv=dR\u0017J!Av2DX!G\u0007hA\u0017(\u001bajYW0}n4\u0014\u0019=\u001binCVL";
   }

   public static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'p' && var6 != 246 && var6 != 208 && var6 != 204) {
            var9 = l(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 206) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'f') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = k(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'p') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 246) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 208) {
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
            "me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY"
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
               var21 = j(925519704899133L);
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
               var21 = j(925519704899133L);
            }
         }
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12877;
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
               var10 = j(925519704899133L);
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
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 004: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$o83UQtKLH0QaEYWspac6SXtyoxXTYZXsPNd8b0kahIYDbT8kbUFlFa4CpWtJ7DwNeQEZDSwwC6IEokrzKA0Q25dlV8aS3pquP Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 007: ldc2_w 7859662252079622
      // 00a: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: checkcast java/lang/Boolean
      // 012: ldc2_w 8391674445806413
      // 015: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: ifeq 091
      // 01d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 020: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 023: ldc2_w 3862250831276484
      // 026: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ifeq 091
      // 02e: goto 035
      // 031: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 034: athrow
      // 035: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$gS9PAlaXAxL5QeubWHIAXb2SMQHx4ZqJccJ6xSaLtSYmzF3BbRnZ7lTAqYuOwjpd1rr0iHdIrcGWYv7LPrkcBv6pS9NWy5sQB Lme/mioclient/m$$2UyzJFIF77aod6TQnZB1rgtJiCbc68Kq2sKIayYQ30RJ8NV8uINSKQU4UdHqpeQTy81WwSzcLGdkUCEzuWBHIJvSfRBPS3J2F;
      // 038: bipush 1
      // 039: sipush 25981
      // 03c: ldc2_w 7962277965897652089
      // 03f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 042: sipush 10080
      // 045: ldc2_w 8718671407980221726
      // 048: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 04b: sipush 4668
      // 04e: ldc2_w 3532732440078360695
      // 051: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 054: iand
      // 055: iushr
      // 056: sipush 7454
      // 059: ldc2_w 6467618387719827284
      // 05c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 05f: sipush 27606
      // 062: ldc2_w 8996922990094277099
      // 065: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 068: sipush 11755
      // 06b: ldc2_w 2719402406184198032
      // 06e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 071: sipush 4668
      // 074: ldc2_w 3532732440078360695
      // 077: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 07a: iand
      // 07b: isub
      // 07c: ishl
      // 07d: ior
      // 07e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 081: ixor
      // 082: ldc2_w 6483037444983809
      // 085: invokedynamic Î (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: goto 091
      // 08d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 090: athrow
      // 091: aload 0
      // 092: bipush 0
      // 093: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$kLUqySTLSIYaqei5olOj0jc9Q82TwoYwiikfmm875Cr9N55z1jAYpe2oRsqt6ZXbl1VYNVG6xjYOuMNMb9cWrfiT9I2SDHQpm Z
      // 096: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 099: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 09c: ldc2_w 5178634627373452
      // 09f: invokedynamic f (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifeq 0ac
      // 0a7: return
      // 0a8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ab: athrow
      // 0ac: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$gARhONtNPVdtBmvTjm8Lu2ivPWE4Sh7Dro01jm4brtTuSfE4XtU0Dh5fuzOwDo272nWbOrcMy5d77e2ixbzskfzlpCziqLLmZ Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 0af: sipush 18843
      // 0b2: ldc2_w 6473349840167391708
      // 0b5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 0b8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bb: sipush 7236
      // 0be: ldc2_w 182572506887204456
      // 0c1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0c4: iand
      // 0c5: i2l
      // 0c6: lsub
      // 0c7: l2i
      // 0c8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cb: sipush 8398
      // 0ce: ldc2_w 6009673360311063208
      // 0d1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0d4: iushr
      // 0d5: sipush 7236
      // 0d8: ldc2_w 182572506887204456
      // 0db: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0de: iand
      // 0df: sipush 7236
      // 0e2: ldc2_w 182572506887204456
      // 0e5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0e8: iand
      // 0e9: ixor
      // 0ea: sipush 8398
      // 0ed: ldc2_w 6009673360311063208
      // 0f0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0f3: ishl
      // 0f4: sipush 15305
      // 0f7: ldc2_w 8014750759982244751
      // 0fa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 0fd: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 100: sipush 8398
      // 103: ldc2_w 6009673360311063208
      // 106: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 109: iushr
      // 10a: sipush 7236
      // 10d: ldc2_w 182572506887204456
      // 110: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 113: iand
      // 114: i2l
      // 115: lsub
      // 116: l2i
      // 117: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: sipush 7236
      // 11d: ldc2_w 182572506887204456
      // 120: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 123: iand
      // 124: sipush 7236
      // 127: ldc2_w 182572506887204456
      // 12a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 12d: iand
      // 12e: ixor
      // 12f: ior
      // 130: ldc2_w 3592137125059285
      // 133: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ifeq 158
      // 13b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 13e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 141: ldc2_w 3413754873259609
      // 144: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ifeq 158
      // 14c: goto 153
      // 14f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 152: athrow
      // 153: return
      // 154: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 157: athrow
      // 158: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 15b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 15e: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 161: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 164: ldc2_w 6840480508304185
      // 167: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: istore 2
      // 16d: aload 0
      // 16e: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 171: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$EfyAp74Ba4DWltUqNnQ7iuPxJOtdhw7KHaQdqrDo49DTfKDtH6CHUqRZ216wFYUr2029NQO749pLKXHXpU3myZE5405NahFbo Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 174: ldc2_w 7859662252079622
      // 177: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: getstatic me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$P6EVxzCIuUYX9m1icLYaaWobZ9twfVG0HxdfhhRads6WbRGmqu5QL39FXZcdvRs87jnX2Qfng9fnru6EKyVpnV4E7A5i4ZWrc Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
      // 17f: if_acmpne 1d9
      // 182: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 185: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 188: ldc2_w 4457326703155918
      // 18b: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifne 1d4
      // 193: goto 19a
      // 196: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 199: athrow
      // 19a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 19d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1a0: ldc2_w 6338792507180098
      // 1a3: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w 7134055746242277
      // 1ab: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: sipush 23984
      // 1b3: ldc2_w 8399520643533260282
      // 1b6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 1b9: ldc2_w 5298200665820952
      // 1bc: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: dcmpg
      // 1c2: ifge 1d4
      // 1c5: goto 1cc
      // 1c8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1cb: athrow
      // 1cc: bipush 1
      // 1cd: goto 1d5
      // 1d0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d3: athrow
      // 1d4: bipush 0
      // 1d5: istore 2
      // 1d6: goto 1e8
      // 1d9: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul Lme/mioclient/m$$zmt5DFYWr64EawkWe9k1abqwjJhXmOiNRFjzHS4oyivAKqSBR8YBRV378uyfchY47y3ZsR9VE5sWLN4rIlAYM6AGroA7TQ1T0;
      // 1dc: aload 0
      // 1dd: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 1e0: ldc2_w 6090732525521547
      // 1e3: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1eb: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1ee: ldc2_w 3862250831276484
      // 1f1: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ifeq 249
      // 1f9: aload 0
      // 1fa: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$God7dzOIwl8GCaWUdZqwwDYSZ4gJ6DVaa7LJSXHBzUARh8wCjjptxYjLY3qXo6XbhnHcP4zLzxum0fRwORbF7kB4ioguf1bgO Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 1fd: sipush 17512
      // 200: ldc2_w 3323272462993061420
      // 203: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 206: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 209: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20c: bipush 1
      // 20d: ishl
      // 20e: ixor
      // 20f: ixor
      // 210: bipush 3
      // 211: iushr
      // 212: sipush 25514
      // 215: ldc2_w 2960360536009658829
      // 218: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 21b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 221: bipush 1
      // 222: ishl
      // 223: ixor
      // 224: ixor
      // 225: sipush 2071
      // 228: ldc2_w 5827579181784218177
      // 22b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 22e: ishl
      // 22f: ior
      // 230: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 233: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 236: bipush 1
      // 237: iushr
      // 238: ixor
      // 239: ixor
      // 23a: ldc2_w 5745787010947111
      // 23d: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: goto 249
      // 245: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 248: athrow
      // 249: iload 2
      // 24a: ifne 2a9
      // 24d: aload 0
      // 24e: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$God7dzOIwl8GCaWUdZqwwDYSZ4gJ6DVaa7LJSXHBzUARh8wCjjptxYjLY3qXo6XbhnHcP4zLzxum0fRwORbF7kB4ioguf1bgO Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 251: sipush 5838
      // 254: ldc2_w 6147384607860002458
      // 257: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 25a: sipush 12329
      // 25d: ldc2_w 7377844529835967052
      // 260: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 263: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 266: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 269: bipush 1
      // 26a: ishl
      // 26b: ixor
      // 26c: ixor
      // 26d: bipush 3
      // 26e: iushr
      // 26f: sipush 16108
      // 272: ldc2_w 2110441505282886911
      // 275: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 278: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27e: bipush 1
      // 27f: ishl
      // 280: ixor
      // 281: ixor
      // 282: sipush 17938
      // 285: ldc2_w 5503767622558577710
      // 288: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 28b: ishl
      // 28c: ior
      // 28d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 290: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 293: bipush 1
      // 294: iushr
      // 295: ixor
      // 296: ixor
      // 297: ldc2_w 8636980164289221
      // 29a: invokedynamic Î (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ifne 4c1
      // 2a2: goto 2a9
      // 2a5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a8: athrow
      // 2a9: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2ac: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2af: ldc2_w 3862250831276484
      // 2b2: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ifne 4c1
      // 2ba: goto 2c1
      // 2bd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c0: athrow
      // 2c1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2c4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2c7: sipush 27214
      // 2ca: ldc2_w 510152543266854999
      // 2cd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2d0: sipush 4668
      // 2d3: ldc2_w 3532732440078360695
      // 2d6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2d9: iushr
      // 2da: sipush 32530
      // 2dd: ldc2_w 1385722038757051759
      // 2e0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2e3: sipush 10223
      // 2e6: ldc2_w 6136677141280789930
      // 2e9: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2ec: ishl
      // 2ed: ior
      // 2ee: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f1: bipush 3
      // 2f2: ishl
      // 2f3: ixor
      // 2f4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f7: sipush 7236
      // 2fa: ldc2_w 182572506887204456
      // 2fd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 300: iand
      // 301: isub
      // 302: sipush 13409
      // 305: ldc2_w 5269497928187283025
      // 308: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 30b: iushr
      // 30c: sipush 32530
      // 30f: ldc2_w 1385722038757051759
      // 312: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 315: sipush 4668
      // 318: ldc2_w 3532732440078360695
      // 31b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 31e: iushr
      // 31f: sipush 32530
      // 322: ldc2_w 1385722038757051759
      // 325: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 328: sipush 1886
      // 32b: ldc2_w 7520956123675080057
      // 32e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 331: ishl
      // 332: ior
      // 333: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 336: bipush 3
      // 337: ishl
      // 338: ixor
      // 339: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 33c: sipush 7236
      // 33f: ldc2_w 182572506887204456
      // 342: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 345: iand
      // 346: isub
      // 347: sipush 23462
      // 34a: ldc2_w 853074995683879338
      // 34d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 350: ishl
      // 351: ior
      // 352: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 355: sipush 1535
      // 358: ldc2_w 6299181177807091633
      // 35b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 35e: iushr
      // 35f: ixor
      // 360: ldc2_w 3558216306569564
      // 363: invokedynamic f (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: ifne 4c1
      // 36b: goto 372
      // 36e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 371: athrow
      // 372: aload 0
      // 373: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 376: sipush 30167
      // 379: ldc2_w 7118744970900064136
      // 37c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 37f: bipush 5
      // 380: iushr
      // 381: sipush 867
      // 384: ldc2_w 2721739840867447040
      // 387: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 38a: sipush 21620
      // 38d: ldc2_w 2519095987421636109
      // 390: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 393: ishl
      // 394: ior
      // 395: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 398: sipush 4668
      // 39b: ldc2_w 3532732440078360695
      // 39e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3a1: ishl
      // 3a2: ixor
      // 3a3: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a6: sipush 7236
      // 3a9: ldc2_w 182572506887204456
      // 3ac: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3af: iand
      // 3b0: isub
      // 3b1: sipush 28073
      // 3b4: ldc2_w 7074132587960918004
      // 3b7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3ba: iushr
      // 3bb: sipush 867
      // 3be: ldc2_w 2721739840867447040
      // 3c1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3c4: bipush 5
      // 3c5: iushr
      // 3c6: sipush 867
      // 3c9: ldc2_w 2721739840867447040
      // 3cc: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3cf: sipush 21620
      // 3d2: ldc2_w 2519095987421636109
      // 3d5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3d8: ishl
      // 3d9: ior
      // 3da: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3dd: sipush 4668
      // 3e0: ldc2_w 3532732440078360695
      // 3e3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3e6: ishl
      // 3e7: ixor
      // 3e8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3eb: sipush 7236
      // 3ee: ldc2_w 182572506887204456
      // 3f1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3f4: iand
      // 3f5: isub
      // 3f6: sipush 22211
      // 3f9: ldc2_w 2693960764708381838
      // 3fc: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3ff: ishl
      // 400: ior
      // 401: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 404: sipush 8398
      // 407: ldc2_w 6009673360311063208
      // 40a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 40d: iushr
      // 40e: ixor
      // 40f: ldc2_w 3919446014169457
      // 412: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: ifeq 4c1
      // 41a: goto 421
      // 41d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 420: athrow
      // 421: sipush 24958
      // 424: ldc2_w 4001075647720290594
      // 427: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 42a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 42d: sipush 8398
      // 430: ldc2_w 6009673360311063208
      // 433: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 436: iushr
      // 437: sipush 7236
      // 43a: ldc2_w 182572506887204456
      // 43d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 440: iand
      // 441: i2l
      // 442: lsub
      // 443: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 446: sipush 7236
      // 449: ldc2_w 182572506887204456
      // 44c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 44f: iand
      // 450: i2l
      // 451: lsub
      // 452: l2i
      // 453: sipush 7236
      // 456: ldc2_w 182572506887204456
      // 459: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 45c: iand
      // 45d: sipush 8398
      // 460: ldc2_w 6009673360311063208
      // 463: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 466: ishl
      // 467: sipush 32535
      // 46a: ldc2_w 404637595297703775
      // 46d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 470: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 473: sipush 8398
      // 476: ldc2_w 6009673360311063208
      // 479: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 47c: iushr
      // 47d: sipush 7236
      // 480: ldc2_w 182572506887204456
      // 483: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 486: iand
      // 487: i2l
      // 488: lsub
      // 489: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 48c: sipush 7236
      // 48f: ldc2_w 182572506887204456
      // 492: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 495: iand
      // 496: i2l
      // 497: ladd
      // 498: l2i
      // 499: sipush 7236
      // 49c: ldc2_w 182572506887204456
      // 49f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4a2: iand
      // 4a3: ior
      // 4a4: ldc2_w 8542141932747453
      // 4a7: invokedynamic f (IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4af: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4b2: ldc2_w 8369602872660702
      // 4b5: invokedynamic Î (Ljava/lang/Object;J)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: goto 4c1
      // 4bd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c0: athrow
      // 4c1: aload 0
      // 4c2: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 4c5: sipush 24413
      // 4c8: ldc2_w 1011077712922537255
      // 4cb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4ce: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4d1: sipush 7236
      // 4d4: ldc2_w 182572506887204456
      // 4d7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4da: iand
      // 4db: isub
      // 4dc: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4df: sipush 8398
      // 4e2: ldc2_w 6009673360311063208
      // 4e5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4e8: iushr
      // 4e9: sipush 7236
      // 4ec: ldc2_w 182572506887204456
      // 4ef: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4f2: iand
      // 4f3: iadd
      // 4f4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4f7: ixor
      // 4f8: ldc2_w 7563551346068625
      // 4fb: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: ifne 508
      // 503: return
      // 504: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 507: athrow
      // 508: aload 0
      // 509: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 50c: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$80AFqxA7IADEOlDeWP2Ar0Lco6n6CJAnuumOl97F8ZDnn6bfuTFKtRLeGSyy0U5kMrX6H93no7IJtdZJoewAjCQm45xqseHJg Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 50f: ldc2_w 7859662252079622
      // 512: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: checkcast java/lang/Boolean
      // 51a: ldc2_w 8391674445806413
      // 51d: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: ifeq 5b6
      // 525: aload 0
      // 526: sipush 7635
      // 529: ldc2_w 7804014379798529411
      // 52c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 52f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 532: sipush 7236
      // 535: ldc2_w 182572506887204456
      // 538: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 53b: iand
      // 53c: i2l
      // 53d: lsub
      // 53e: l2i
      // 53f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 542: sipush 8398
      // 545: ldc2_w 6009673360311063208
      // 548: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 54b: iushr
      // 54c: sipush 7236
      // 54f: ldc2_w 182572506887204456
      // 552: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 555: iand
      // 556: sipush 7236
      // 559: ldc2_w 182572506887204456
      // 55c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 55f: iand
      // 560: ixor
      // 561: sipush 8398
      // 564: ldc2_w 6009673360311063208
      // 567: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 56a: ishl
      // 56b: sipush 27028
      // 56e: ldc2_w 5842404034831839694
      // 571: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 574: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 577: sipush 8398
      // 57a: ldc2_w 6009673360311063208
      // 57d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 580: iushr
      // 581: sipush 7236
      // 584: ldc2_w 182572506887204456
      // 587: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 58a: iand
      // 58b: i2l
      // 58c: lsub
      // 58d: l2i
      // 58e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 591: sipush 7236
      // 594: ldc2_w 182572506887204456
      // 597: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 59a: iand
      // 59b: sipush 7236
      // 59e: ldc2_w 182572506887204456
      // 5a1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5a4: iand
      // 5a5: ixor
      // 5a6: ior
      // 5a7: ldc2_w 5453045208238367
      // 5aa: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: goto 5b6
      // 5b2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5b5: athrow
      // 5b6: aload 0
      // 5b7: sipush 24722
      // 5ba: ldc2_w 3618058357325452004
      // 5bd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5c0: sipush 16904
      // 5c3: ldc2_w 5789867929560608822
      // 5c6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5c9: iushr
      // 5ca: sipush 16058
      // 5cd: ldc2_w 8027982319205780626
      // 5d0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5d3: iand
      // 5d4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5d7: sipush 23031
      // 5da: ldc2_w 106346470676523998
      // 5dd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5e0: iand
      // 5e1: ixor
      // 5e2: sipush 16904
      // 5e5: ldc2_w 5789867929560608822
      // 5e8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5eb: ishl
      // 5ec: sipush 12112
      // 5ef: ldc2_w 1045517377412996440
      // 5f2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5f5: sipush 8398
      // 5f8: ldc2_w 6009673360311063208
      // 5fb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 5fe: iushr
      // 5ff: sipush 23031
      // 602: ldc2_w 106346470676523998
      // 605: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 608: iand
      // 609: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 60c: sipush 1535
      // 60f: ldc2_w 6299181177807091633
      // 612: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 615: iushr
      // 616: sipush 23031
      // 619: ldc2_w 106346470676523998
      // 61c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 61f: iand
      // 620: ixor
      // 621: sipush 8398
      // 624: ldc2_w 6009673360311063208
      // 627: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 62a: ishl
      // 62b: ior
      // 62c: sipush 12112
      // 62f: ldc2_w 1045517377412996440
      // 632: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 635: sipush 1535
      // 638: ldc2_w 6299181177807091633
      // 63b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 63e: iushr
      // 63f: sipush 23031
      // 642: ldc2_w 106346470676523998
      // 645: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 648: iand
      // 649: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 64c: sipush 8398
      // 64f: ldc2_w 6009673360311063208
      // 652: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 655: iushr
      // 656: sipush 23031
      // 659: ldc2_w 106346470676523998
      // 65c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 65f: iand
      // 660: ixor
      // 661: sipush 1535
      // 664: ldc2_w 6299181177807091633
      // 667: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 66a: ishl
      // 66b: ior
      // 66c: sipush 12112
      // 66f: ldc2_w 1045517377412996440
      // 672: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 675: sipush 23031
      // 678: ldc2_w 106346470676523998
      // 67b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 67e: iand
      // 67f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 682: sipush 16904
      // 685: ldc2_w 5789867929560608822
      // 688: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 68b: iushr
      // 68c: sipush 23031
      // 68f: ldc2_w 106346470676523998
      // 692: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 695: iand
      // 696: ixor
      // 697: ior
      // 698: ldc2_w 3725110736832365
      // 69b: invokedynamic Î (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: f2d
      // 6a1: ldc2_w 7234440449279024
      // 6a4: invokedynamic f (DJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: d2f
      // 6aa: fstore 3
      // 6ab: aload 0
      // 6ac: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 6af: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$g65RJz5zXhPFQAi8smDRDFOpVLcijZfSyv75QSycXQunuKSzdtR03E9UeRwJXN3waiKbbnUuqkjXwkrNTmksDCiXckqw4oylQ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 6b2: ldc2_w 7859662252079622
      // 6b5: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: checkcast java/lang/Float
      // 6bd: ldc2_w 4252710170280643
      // 6c0: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c5: sipush 29378
      // 6c8: ldc2_w 8624321154182004881
      // 6cb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 6ce: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6d1: ixor
      // 6d2: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6d5: sipush 14191
      // 6d8: ldc2_w 8828589490882774372
      // 6db: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 6de: iand
      // 6df: iushr
      // 6e0: sipush 2056
      // 6e3: ldc2_w 7769405020594518590
      // 6e6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 6e9: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6ec: ixor
      // 6ed: sipush 28631
      // 6f0: ldc2_w 3527217489809333728
      // 6f3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 6f6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6f9: sipush 6916
      // 6fc: ldc2_w 6811675248435407194
      // 6ff: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 702: iand
      // 703: isub
      // 704: ishl
      // 705: ior
      // 706: ldc2_w 5263745526203248
      // 709: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70e: fmul
      // 70f: fstore 4
      // 711: aload 0
      // 712: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 715: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$g65RJz5zXhPFQAi8smDRDFOpVLcijZfSyv75QSycXQunuKSzdtR03E9UeRwJXN3waiKbbnUuqkjXwkrNTmksDCiXckqw4oylQ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 718: sipush 13825
      // 71b: ldc2_w 38052436632536117
      // 71e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 721: sipush 11755
      // 724: ldc2_w 2719402406184198032
      // 727: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 72a: sipush 4668
      // 72d: ldc2_w 3532732440078360695
      // 730: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 733: iand
      // 734: iushr
      // 735: sipush 26280
      // 738: ldc2_w 750082036057953448
      // 73b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 73e: sipush 28631
      // 741: ldc2_w 3527217489809333728
      // 744: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 747: sipush 11755
      // 74a: ldc2_w 2719402406184198032
      // 74d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 750: sipush 4668
      // 753: ldc2_w 3532732440078360695
      // 756: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 759: iand
      // 75a: isub
      // 75b: ishl
      // 75c: ior
      // 75d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 760: ixor
      // 761: ldc2_w 6957178773341211
      // 764: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 769: ifeq 9e9
      // 76c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$gARhONtNPVdtBmvTjm8Lu2ivPWE4Sh7Dro01jm4brtTuSfE4XtU0Dh5fuzOwDo272nWbOrcMy5d77e2ixbzskfzlpCziqLLmZ Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 76f: sipush 23680
      // 772: ldc2_w 2580490176459861717
      // 775: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 778: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77b: sipush 7236
      // 77e: ldc2_w 182572506887204456
      // 781: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 784: iand
      // 785: isub
      // 786: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 789: sipush 8398
      // 78c: ldc2_w 6009673360311063208
      // 78f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 792: iushr
      // 793: sipush 7236
      // 796: ldc2_w 182572506887204456
      // 799: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 79c: iand
      // 79d: iadd
      // 79e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7a1: ixor
      // 7a2: ldc2_w 3592137125059285
      // 7a5: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7aa: ifeq 9e9
      // 7ad: goto 7b4
      // 7b0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7b3: athrow
      // 7b4: aload 0
      // 7b5: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 7b8: fconst_0
      // 7b9: fcmpl
      // 7ba: ifle 83e
      // 7bd: goto 7c4
      // 7c0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7c3: athrow
      // 7c4: sipush 23551
      // 7c7: ldc2_w 2341136214915279328
      // 7ca: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 7cd: sipush 8398
      // 7d0: ldc2_w 6009673360311063208
      // 7d3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 7d6: iushr
      // 7d7: sipush 7236
      // 7da: ldc2_w 182572506887204456
      // 7dd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 7e0: iand
      // 7e1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7e4: sipush 8398
      // 7e7: ldc2_w 6009673360311063208
      // 7ea: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 7ed: iushr
      // 7ee: sipush 7236
      // 7f1: ldc2_w 182572506887204456
      // 7f4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 7f7: iand
      // 7f8: ixor
      // 7f9: sipush 8398
      // 7fc: ldc2_w 6009673360311063208
      // 7ff: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 802: ishl
      // 803: sipush 29003
      // 806: ldc2_w 6303290456003494669
      // 809: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 80c: sipush 7236
      // 80f: ldc2_w 182572506887204456
      // 812: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 815: iand
      // 816: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 819: sipush 7236
      // 81c: ldc2_w 182572506887204456
      // 81f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 822: iand
      // 823: isub
      // 824: sipush 7236
      // 827: ldc2_w 182572506887204456
      // 82a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 82d: iand
      // 82e: ior
      // 82f: ldc2_w 5263745526203248
      // 832: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 837: goto 959
      // 83a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 83d: athrow
      // 83e: sipush 9057
      // 841: ldc2_w 9190263613542109543
      // 844: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 847: sipush 8398
      // 84a: ldc2_w 6009673360311063208
      // 84d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 850: iushr
      // 851: sipush 7236
      // 854: ldc2_w 182572506887204456
      // 857: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 85a: iand
      // 85b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 85e: sipush 8398
      // 861: ldc2_w 6009673360311063208
      // 864: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 867: iushr
      // 868: sipush 7236
      // 86b: ldc2_w 182572506887204456
      // 86e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 871: iand
      // 872: ixor
      // 873: sipush 8398
      // 876: ldc2_w 6009673360311063208
      // 879: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 87c: ishl
      // 87d: sipush 27602
      // 880: ldc2_w 6716822090166000091
      // 883: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 886: sipush 7236
      // 889: ldc2_w 182572506887204456
      // 88c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 88f: iand
      // 890: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 893: sipush 7236
      // 896: ldc2_w 182572506887204456
      // 899: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 89c: iand
      // 89d: isub
      // 89e: sipush 7236
      // 8a1: ldc2_w 182572506887204456
      // 8a4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 8a7: iand
      // 8a8: ior
      // 8a9: ldc2_w 5263745526203248
      // 8ac: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b1: aload 0
      // 8b2: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 8b5: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$6eqefx2lBTlLt0WLPxn8GOmSXaGAuaTl7asIQj55Y71fg2Brkp3ss1tS7huSezCITn7V5f6HAe6ePi3BfqRNfKX1V5thh0781 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 8b8: ldc2_w 7859662252079622
      // 8bb: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c0: checkcast java/lang/Integer
      // 8c3: ldc2_w 5641325628155610
      // 8c6: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cb: i2f
      // 8cc: sipush 5903
      // 8cf: ldc2_w 3332972224372903747
      // 8d2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 8d5: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 8d8: sipush 8398
      // 8db: ldc2_w 6009673360311063208
      // 8de: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 8e1: iushr
      // 8e2: sipush 7236
      // 8e5: ldc2_w 182572506887204456
      // 8e8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 8eb: iand
      // 8ec: i2l
      // 8ed: lsub
      // 8ee: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 8f1: sipush 7236
      // 8f4: ldc2_w 182572506887204456
      // 8f7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 8fa: iand
      // 8fb: i2l
      // 8fc: lsub
      // 8fd: l2i
      // 8fe: sipush 7236
      // 901: ldc2_w 182572506887204456
      // 904: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 907: iand
      // 908: sipush 8398
      // 90b: ldc2_w 6009673360311063208
      // 90e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 911: ishl
      // 912: sipush 2914
      // 915: ldc2_w 8740509057737397039
      // 918: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 91b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 91e: sipush 8398
      // 921: ldc2_w 6009673360311063208
      // 924: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 927: iushr
      // 928: sipush 7236
      // 92b: ldc2_w 182572506887204456
      // 92e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 931: iand
      // 932: i2l
      // 933: lsub
      // 934: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 937: sipush 7236
      // 93a: ldc2_w 182572506887204456
      // 93d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 940: iand
      // 941: i2l
      // 942: ladd
      // 943: l2i
      // 944: sipush 7236
      // 947: ldc2_w 182572506887204456
      // 94a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 94d: iand
      // 94e: ior
      // 94f: ldc2_w 5263745526203248
      // 952: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 957: fmul
      // 958: fadd
      // 959: fstore 4
      // 95b: aload 0
      // 95c: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 95f: fconst_0
      // 960: fcmpg
      // 961: ifgt 9e9
      // 964: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8 Lme/mioclient/m$$1tTjBgjbIZJXK7DgilkpqGuM8bTINwWx8cnUIJ6jOYdoU9AHNW3sFjG98N4Nke2jV70pdlkd5CBp0OfYW4PXyrlvcyL5MgTjG;
      // 967: sipush 21638
      // 96a: ldc2_w 8981636255751169756
      // 96d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 970: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 973: bipush 2
      // 974: ishl
      // 975: ixor
      // 976: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 979: bipush 1
      // 97a: iushr
      // 97b: ixor
      // 97c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 97f: bipush 1
      // 980: ishl
      // 981: ixor
      // 982: ldc2_w 4297909006806851
      // 985: invokedynamic Î (Ljava/lang/Object;IJ)Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98a: sipush 14861
      // 98d: ldc2_w 294370204856328782
      // 990: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 993: ldc2_w 5298200665820952
      // 996: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99b: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 99e: ldc2_w 5870079647137440
      // 9a1: invokedynamic Î (Ljava/lang/Object;DLjava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a6: ifne 9e9
      // 9a9: goto 9b0
      // 9ac: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 9af: athrow
      // 9b0: sipush 2345
      // 9b3: ldc2_w 3948554951454505777
      // 9b6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 9b9: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9bc: sipush 7236
      // 9bf: ldc2_w 182572506887204456
      // 9c2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 9c5: iand
      // 9c6: ixor
      // 9c7: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9ca: sipush 8398
      // 9cd: ldc2_w 6009673360311063208
      // 9d0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 9d3: ishr
      // 9d4: sipush 7236
      // 9d7: ldc2_w 182572506887204456
      // 9da: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 9dd: iand
      // 9de: isub
      // 9df: ldc2_w 5263745526203248
      // 9e2: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e7: fstore 4
      // 9e9: aload 0
      // 9ea: sipush 26392
      // 9ed: ldc2_w 4535180928878083913
      // 9f0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 9f3: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9f6: sipush 8398
      // 9f9: ldc2_w 6009673360311063208
      // 9fc: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 9ff: iushr
      // a00: sipush 7236
      // a03: ldc2_w 182572506887204456
      // a06: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a09: iand
      // a0a: i2l
      // a0b: lsub
      // a0c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a0f: sipush 7236
      // a12: ldc2_w 182572506887204456
      // a15: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a18: iand
      // a19: i2l
      // a1a: lsub
      // a1b: l2i
      // a1c: sipush 7236
      // a1f: ldc2_w 182572506887204456
      // a22: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a25: iand
      // a26: sipush 8398
      // a29: ldc2_w 6009673360311063208
      // a2c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a2f: ishl
      // a30: sipush 6609
      // a33: ldc2_w 207364105468739984
      // a36: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // a39: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a3c: sipush 8398
      // a3f: ldc2_w 6009673360311063208
      // a42: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a45: iushr
      // a46: sipush 7236
      // a49: ldc2_w 182572506887204456
      // a4c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a4f: iand
      // a50: i2l
      // a51: lsub
      // a52: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a55: sipush 7236
      // a58: ldc2_w 182572506887204456
      // a5b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a5e: iand
      // a5f: i2l
      // a60: ladd
      // a61: l2i
      // a62: sipush 7236
      // a65: ldc2_w 182572506887204456
      // a68: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a6b: iand
      // a6c: ior
      // a6d: ldc2_w 6142359108643522
      // a70: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a75: ifeq aed
      // a78: sipush 21572
      // a7b: ldc2_w 2688439182530668169
      // a7e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a81: sipush 8398
      // a84: ldc2_w 6009673360311063208
      // a87: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a8a: iushr
      // a8b: sipush 7236
      // a8e: ldc2_w 182572506887204456
      // a91: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // a94: iand
      // a95: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a98: sipush 8398
      // a9b: ldc2_w 6009673360311063208
      // a9e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // aa1: iushr
      // aa2: sipush 7236
      // aa5: ldc2_w 182572506887204456
      // aa8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // aab: iand
      // aac: ixor
      // aad: sipush 8398
      // ab0: ldc2_w 6009673360311063208
      // ab3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ab6: ishl
      // ab7: sipush 10510
      // aba: ldc2_w 3911348629545196410
      // abd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ac0: sipush 7236
      // ac3: ldc2_w 182572506887204456
      // ac6: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ac9: iand
      // aca: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // acd: sipush 7236
      // ad0: ldc2_w 182572506887204456
      // ad3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ad6: iand
      // ad7: isub
      // ad8: sipush 7236
      // adb: ldc2_w 182572506887204456
      // ade: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ae1: iand
      // ae2: ior
      // ae3: ldc2_w 5263745526203248
      // ae6: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aeb: fstore 4
      // aed: aload 0
      // aee: sipush 31632
      // af1: ldc2_w 2415605698190952883
      // af4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // af7: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // afa: sipush 7236
      // afd: ldc2_w 182572506887204456
      // b00: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b03: iand
      // b04: isub
      // b05: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b08: sipush 8398
      // b0b: ldc2_w 6009673360311063208
      // b0e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b11: iushr
      // b12: sipush 7236
      // b15: ldc2_w 182572506887204456
      // b18: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b1b: iand
      // b1c: iadd
      // b1d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b20: ixor
      // b21: ldc2_w 7327377024743363
      // b24: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b29: aload 0
      // b2a: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$kLUqySTLSIYaqei5olOj0jc9Q82TwoYwiikfmm875Cr9N55z1jAYpe2oRsqt6ZXbl1VYNVG6xjYOuMNMb9cWrfiT9I2SDHQpm Z
      // b2d: ifeq b35
      // b30: return
      // b31: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b34: athrow
      // b35: aload 0
      // b36: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // b39: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$xurWo8SLuIrm0urUBVUuMBbcWMWNjNhQIx2JM2iDI3OgLPvIxwtgGlNxPTx2UFwetrIvGBmeGKlrsIryqn6ZwFbsYGbUZOune Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // b3c: ldc2_w 7859662252079622
      // b3f: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b44: checkcast java/lang/Boolean
      // b47: ldc2_w 8391674445806413
      // b4a: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4f: ifeq bea
      // b52: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // b55: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // b58: ldc2_w 4911032674392654
      // b5b: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b60: ifeq bea
      // b63: goto b6a
      // b66: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b69: athrow
      // b6a: sipush 13692
      // b6d: ldc2_w 7728832950861212974
      // b70: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // b73: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b76: sipush 7236
      // b79: ldc2_w 182572506887204456
      // b7c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b7f: iand
      // b80: i2l
      // b81: lsub
      // b82: l2i
      // b83: sipush 7236
      // b86: ldc2_w 182572506887204456
      // b89: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b8c: iand
      // b8d: sipush 8398
      // b90: ldc2_w 6009673360311063208
      // b93: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // b96: ishl
      // b97: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b9a: sipush 8398
      // b9d: ldc2_w 6009673360311063208
      // ba0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // ba3: iushr
      // ba4: sipush 7236
      // ba7: ldc2_w 182572506887204456
      // baa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // bad: iand
      // bae: i2l
      // baf: sipush 23680
      // bb2: ldc2_w 815505438881072347
      // bb5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // bb8: lsub
      // bb9: l2i
      // bba: sipush 7236
      // bbd: ldc2_w 182572506887204456
      // bc0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // bc3: iand
      // bc4: ior
      // bc5: ldc2_w 5263745526203248
      // bc8: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bcd: aload 0
      // bce: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // bd1: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$co6ZiAUD78qYHuLimqAl6EdLlTBFIeYhHLRre4jAwQBimhawdF9N2P1UhZyIt68iTw7vi7c7xIwP3xYoLvWLnAySgxu9o0wU7 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // bd4: ldc2_w 7859662252079622
      // bd7: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdc: checkcast java/lang/Float
      // bdf: ldc2_w 4252710170280643
      // be2: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be7: fmul
      // be8: fstore 4
      // bea: aload 0
      // beb: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // bee: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$yDUEacI5UDNMVahVcXd64Co15n9b73DTer813MCuQtNvoNwthk52z6cOaQpsZpEUiuE0OS8MNfiVnPGCkSuWx5LmItqeyhrbs Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // bf1: ldc2_w 7859662252079622
      // bf4: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf9: checkcast java/lang/Boolean
      // bfc: ldc2_w 8391674445806413
      // bff: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c04: ifeq c1e
      // c07: aload 0
      // c08: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // c0b: fconst_0
      // c0c: fcmpl
      // c0d: ifle c87
      // c10: goto c17
      // c13: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c16: athrow
      // c17: goto c56
      // c1a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c1d: athrow
      // c1e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // c21: getfield net/minecraft/client/MinecraftClient.field_1690 Lnet/minecraft/client/option/GameOptions;
      // c24: getfield net/minecraft/client/option/GameOptions.field_1894 Lnet/minecraft/client/option/KeyBinding;
      // c27: ldc2_w 5944474440326276
      // c2a: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2f: ifne c56
      // c32: aload 0
      // c33: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // c36: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$0s5Np6RTltdyPPMyQ2wMPbwqlSKvUbFsuoBNswhOZg9EoRcud2C33ucoolUDu3605iigyDmgr1qPOGy43YhgRJ3ygQxstf7YO Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // c39: ldc2_w 7859662252079622
      // c3c: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c41: checkcast java/lang/Boolean
      // c44: ldc2_w 8391674445806413
      // c47: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4c: ifeq c87
      // c4f: goto c56
      // c52: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c55: athrow
      // c56: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // c59: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // c5c: fload 3
      // c5d: ldc2_w 7400796436498423
      // c60: invokedynamic f (FJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c65: fload 4
      // c67: fneg
      // c68: fmul
      // c69: f2d
      // c6a: dconst_0
      // c6b: fload 3
      // c6c: ldc2_w 4989886349221277
      // c6f: invokedynamic f (FJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c74: fload 4
      // c76: fmul
      // c77: f2d
      // c78: ldc2_w 6207839796801135
      // c7b: invokedynamic Î (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c80: goto ccc
      // c83: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c86: athrow
      // c87: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // c8a: getfield net/minecraft/client/MinecraftClient.field_1690 Lnet/minecraft/client/option/GameOptions;
      // c8d: getfield net/minecraft/client/option/GameOptions.field_1881 Lnet/minecraft/client/option/KeyBinding;
      // c90: ldc2_w 5944474440326276
      // c93: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c98: ifeq ccc
      // c9b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // c9e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // ca1: fload 3
      // ca2: ldc2_w 7400796436498423
      // ca5: invokedynamic f (FJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // caa: fload 4
      // cac: fmul
      // cad: f2d
      // cae: dconst_0
      // caf: fload 3
      // cb0: ldc2_w 4989886349221277
      // cb3: invokedynamic f (FJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb8: fload 4
      // cba: fneg
      // cbb: fmul
      // cbc: f2d
      // cbd: ldc2_w 6207839796801135
      // cc0: invokedynamic Î (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc5: goto ccc
      // cc8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // ccb: athrow
      // ccc: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW var1
   ) {
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 var1
   ) {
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
      // 001: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 004: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$3yjdn2JsX7FFniY4U18RcqREU56bXmmwsc9gVA9wbTi6MICIsO7dhX6QTBstrRhe3Ch95EzL44EVWINai3FEGILkXdN6UKKgE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 007: ldc2_w 7859662252079622
      // 00a: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: checkcast java/lang/Float
      // 012: ldc2_w 4252710170280643
      // 015: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: fstore 2
      // 01b: fload 2
      // 01c: sipush 4221
      // 01f: ldc2_w 9035310792223531607
      // 022: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 025: sipush 16904
      // 028: ldc2_w 5789867929560608822
      // 02b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 02e: iushr
      // 02f: sipush 23031
      // 032: ldc2_w 106346470676523998
      // 035: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 038: iand
      // 039: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03c: sipush 23031
      // 03f: ldc2_w 106346470676523998
      // 042: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 045: iand
      // 046: ixor
      // 047: sipush 16904
      // 04a: ldc2_w 5789867929560608822
      // 04d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 050: ishl
      // 051: sipush 15047
      // 054: ldc2_w 5698200522858203347
      // 057: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 05a: sipush 8398
      // 05d: ldc2_w 6009673360311063208
      // 060: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 063: iushr
      // 064: sipush 23031
      // 067: ldc2_w 106346470676523998
      // 06a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 06d: iand
      // 06e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 071: sipush 1535
      // 074: ldc2_w 6299181177807091633
      // 077: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 07a: iushr
      // 07b: sipush 23031
      // 07e: ldc2_w 106346470676523998
      // 081: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 084: iand
      // 085: ixor
      // 086: sipush 8398
      // 089: ldc2_w 6009673360311063208
      // 08c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 08f: ishl
      // 090: ior
      // 091: sipush 15047
      // 094: ldc2_w 5698200522858203347
      // 097: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 09a: sipush 1535
      // 09d: ldc2_w 6299181177807091633
      // 0a0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0a3: iushr
      // 0a4: sipush 23031
      // 0a7: ldc2_w 106346470676523998
      // 0aa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0ad: iand
      // 0ae: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b1: sipush 8398
      // 0b4: ldc2_w 6009673360311063208
      // 0b7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0ba: iushr
      // 0bb: sipush 23031
      // 0be: ldc2_w 106346470676523998
      // 0c1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0c4: iand
      // 0c5: ixor
      // 0c6: sipush 1535
      // 0c9: ldc2_w 6299181177807091633
      // 0cc: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0cf: ishl
      // 0d0: ior
      // 0d1: sipush 15047
      // 0d4: ldc2_w 5698200522858203347
      // 0d7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0da: sipush 23031
      // 0dd: ldc2_w 106346470676523998
      // 0e0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0e3: iand
      // 0e4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e7: sipush 16904
      // 0ea: ldc2_w 5789867929560608822
      // 0ed: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0f0: iushr
      // 0f1: sipush 23031
      // 0f4: ldc2_w 106346470676523998
      // 0f7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0fa: iand
      // 0fb: ixor
      // 0fc: ior
      // 0fd: ldc2_w 5263745526203248
      // 100: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: fcmpl
      // 106: ifle 239
      // 109: aload 0
      // 10a: sipush 25594
      // 10d: ldc2_w 2437708418729398682
      // 110: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 113: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 116: sipush 7236
      // 119: ldc2_w 182572506887204456
      // 11c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 11f: iand
      // 120: isub
      // 121: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 124: sipush 8398
      // 127: ldc2_w 6009673360311063208
      // 12a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 12d: iushr
      // 12e: sipush 7236
      // 131: ldc2_w 182572506887204456
      // 134: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 137: iand
      // 138: iadd
      // 139: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13c: ixor
      // 13d: ldc2_w 6142359108643522
      // 140: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ifeq 239
      // 148: goto 14f
      // 14b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14e: athrow
      // 14f: sipush 15047
      // 152: ldc2_w 5698200522858203347
      // 155: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 158: sipush 16904
      // 15b: ldc2_w 5789867929560608822
      // 15e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 161: iushr
      // 162: sipush 23031
      // 165: ldc2_w 106346470676523998
      // 168: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 16b: iand
      // 16c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16f: sipush 23031
      // 172: ldc2_w 106346470676523998
      // 175: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 178: iand
      // 179: ixor
      // 17a: sipush 16904
      // 17d: ldc2_w 5789867929560608822
      // 180: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 183: ishl
      // 184: sipush 15047
      // 187: ldc2_w 5698200522858203347
      // 18a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 18d: sipush 8398
      // 190: ldc2_w 6009673360311063208
      // 193: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 196: iushr
      // 197: sipush 23031
      // 19a: ldc2_w 106346470676523998
      // 19d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1a0: iand
      // 1a1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a4: sipush 1535
      // 1a7: ldc2_w 6299181177807091633
      // 1aa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1ad: iushr
      // 1ae: sipush 23031
      // 1b1: ldc2_w 106346470676523998
      // 1b4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1b7: iand
      // 1b8: ixor
      // 1b9: sipush 8398
      // 1bc: ldc2_w 6009673360311063208
      // 1bf: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1c2: ishl
      // 1c3: ior
      // 1c4: sipush 15047
      // 1c7: ldc2_w 5698200522858203347
      // 1ca: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1cd: sipush 1535
      // 1d0: ldc2_w 6299181177807091633
      // 1d3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1d6: iushr
      // 1d7: sipush 23031
      // 1da: ldc2_w 106346470676523998
      // 1dd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1e0: iand
      // 1e1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e4: sipush 8398
      // 1e7: ldc2_w 6009673360311063208
      // 1ea: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1ed: iushr
      // 1ee: sipush 23031
      // 1f1: ldc2_w 106346470676523998
      // 1f4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1f7: iand
      // 1f8: ixor
      // 1f9: sipush 1535
      // 1fc: ldc2_w 6299181177807091633
      // 1ff: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 202: ishl
      // 203: ior
      // 204: sipush 15047
      // 207: ldc2_w 5698200522858203347
      // 20a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 20d: sipush 23031
      // 210: ldc2_w 106346470676523998
      // 213: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 216: iand
      // 217: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21a: sipush 16904
      // 21d: ldc2_w 5789867929560608822
      // 220: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 223: iushr
      // 224: sipush 23031
      // 227: ldc2_w 106346470676523998
      // 22a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 22d: iand
      // 22e: ixor
      // 22f: ior
      // 230: ldc2_w 5263745526203248
      // 233: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: fstore 2
      // 239: aload 0
      // 23a: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 23d: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$3yjdn2JsX7FFniY4U18RcqREU56bXmmwsc9gVA9wbTi6MICIsO7dhX6QTBstrRhe3Ch95EzL44EVWINai3FEGILkXdN6UKKgE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 240: sipush 14415
      // 243: ldc2_w 2014644250469927548
      // 246: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 249: sipush 7236
      // 24c: ldc2_w 182572506887204456
      // 24f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 252: iand
      // 253: sipush 8398
      // 256: ldc2_w 6009673360311063208
      // 259: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 25c: ishl
      // 25d: sipush 18961
      // 260: ldc2_w 5150125823296370760
      // 263: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 266: sipush 8398
      // 269: ldc2_w 6009673360311063208
      // 26c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 26f: iushr
      // 270: sipush 7236
      // 273: ldc2_w 182572506887204456
      // 276: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 279: iand
      // 27a: ior
      // 27b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27e: bipush -1
      // 27f: ixor
      // 280: sipush 7236
      // 283: ldc2_w 182572506887204456
      // 286: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 289: iand
      // 28a: isub
      // 28b: bipush -1
      // 28c: ixor
      // 28d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 290: sipush 8398
      // 293: ldc2_w 6009673360311063208
      // 296: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 299: iushr
      // 29a: sipush 7236
      // 29d: ldc2_w 182572506887204456
      // 2a0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2a3: iand
      // 2a4: ixor
      // 2a5: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2a8: sipush 7236
      // 2ab: ldc2_w 182572506887204456
      // 2ae: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2b1: iand
      // 2b2: isub
      // 2b3: ldc2_w 6957178773341211
      // 2b6: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: ifeq 331
      // 2be: aload 0
      // 2bf: sipush 30064
      // 2c2: ldc2_w 4873219507484421423
      // 2c5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 2c8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cb: sipush 7236
      // 2ce: ldc2_w 182572506887204456
      // 2d1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2d4: iand
      // 2d5: i2l
      // 2d6: lsub
      // 2d7: l2i
      // 2d8: sipush 7236
      // 2db: ldc2_w 182572506887204456
      // 2de: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2e1: iand
      // 2e2: sipush 8398
      // 2e5: ldc2_w 6009673360311063208
      // 2e8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2eb: ishl
      // 2ec: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ef: sipush 8398
      // 2f2: ldc2_w 6009673360311063208
      // 2f5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2f8: iushr
      // 2f9: sipush 7236
      // 2fc: ldc2_w 182572506887204456
      // 2ff: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 302: iand
      // 303: i2l
      // 304: sipush 28987
      // 307: ldc2_w 2176116992343566694
      // 30a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 30d: lsub
      // 30e: l2i
      // 30f: sipush 7236
      // 312: ldc2_w 182572506887204456
      // 315: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 318: iand
      // 319: ior
      // 31a: ldc2_w 6142359108643522
      // 31d: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ifne 331
      // 325: goto 32c
      // 328: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32b: athrow
      // 32c: return
      // 32d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 330: athrow
      // 331: aload 1
      // 332: ldc2_w 5350869046009320
      // 335: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: astore 3
      // 33b: aload 3
      // 33c: ldc2_w 5985184256513068
      // 33f: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: aload 3
      // 345: ldc2_w 6415425415496003
      // 348: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: ldc2_w 8134197810306493
      // 350: invokedynamic f (DDJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: dstore 4
      // 357: dload 4
      // 359: sipush 24194
      // 35c: ldc2_w 1775910410602694356
      // 35f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 362: ldc2_w 5298200665820952
      // 365: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: dmul
      // 36b: sipush 32212
      // 36e: ldc2_w 7024086728973903239
      // 371: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 374: ldc2_w 5298200665820952
      // 377: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: dmul
      // 37d: fload 2
      // 37e: f2d
      // 37f: dcmpg
      // 380: ifgt 388
      // 383: return
      // 384: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 387: athrow
      // 388: aload 1
      // 389: ldc2_w 5350869046009320
      // 38c: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: ldc2_w 6659831036999055
      // 394: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: astore 6
      // 39b: aload 6
      // 39d: fload 2
      // 39e: f2d
      // 39f: sipush 12194
      // 3a2: ldc2_w 6962826646875781115
      // 3a5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 3a8: ldc2_w 5298200665820952
      // 3ab: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ddiv
      // 3b1: sipush 8502
      // 3b4: ldc2_w 2444936856090917219
      // 3b7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 3ba: ldc2_w 5298200665820952
      // 3bd: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ddiv
      // 3c3: ldc2_w 4608886211322342
      // 3c6: invokedynamic Î (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: astore 6
      // 3cd: aload 1
      // 3ce: aload 6
      // 3d0: ldc2_w 5985184256513068
      // 3d3: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: aload 6
      // 3da: ldc2_w 6415425415496003
      // 3dd: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: ldc2_w 8240820094076677
      // 3e5: invokedynamic Î (Ljava/lang/Object;DDJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: return
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      if (c<"Î">(var1, 7518561712860857L) instanceof HealthUpdateS2CPacket var2) {
         try {
            if (c<"Î">(var2, 7303516703238019L) + c<"Î">(var2, 5533307735974395L)
               < c<"f">(
                  (
                           (int)(
                                 b(7074, 7752792633199723490L)
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> a(30944, 4346321563928513170L)
                                          & a(11240, 6235325503738386936L)
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & a(7236, 182572506887204456L)
                                    )
                              )
                              & a(7236, 182572506887204456L)
                        )
                        << a(8398, 6009673360311063208L)
                     | (int)(
                           b(10443, 1877516856850854035L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> a(8398, 6009673360311063208L)
                                    & a(7236, 182572506887204456L)
                              )
                              + (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & a(7236, 182572506887204456L)
                              )
                        )
                        & a(7236, 182572506887204456L),
                  3753380197626364L
               )) {
               c<"Î">(this, 3991021438558650L);
               c<"Î">(this, 7636397333258826L);
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC var1
   ) {
   }

   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      tadIc0miU0GKBGnr1k1V3uZPkzWZ8ycs8gFfAukzGwOYX6BbJEAEsPzp9YUiQwAcqONxpAF7Fhp9zmmuG9IqxQqwzC6RyjyE2 var1
   ) {
   }

   public float m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: sipush 25041
      // 003: ldc2_w 7850491032342352872
      // 006: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 009: ldc2_w 4760961776846788
      // 00c: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: iload 1
      // 012: sipush 19491
      // 015: ldc2_w 9069054907496005147
      // 018: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 01b: isub
      // 01c: ixor
      // 01d: sipush 23723
      // 020: ldc2_w 1438575677491048135
      // 023: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 026: iadd
      // 027: sipush 8398
      // 02a: ldc2_w 6009673360311063208
      // 02d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 030: ishl
      // 031: sipush 3181
      // 034: ldc2_w 4123242767786786349
      // 037: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 03a: ldc2_w 4760961776846788
      // 03d: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: iload 1
      // 043: sipush 20231
      // 046: ldc2_w 8347592789052980589
      // 049: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 04c: isub
      // 04d: ixor
      // 04e: sipush 29964
      // 051: ldc2_w 7325473364035880745
      // 054: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 057: iadd
      // 058: sipush 8398
      // 05b: ldc2_w 6009673360311063208
      // 05e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 061: iushr
      // 062: ior
      // 063: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 066: sipush 7918
      // 069: ldc2_w 1360841217135946985
      // 06c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 06f: iadd
      // 070: ixor
      // 071: ldc2_w 7693323201592383
      // 074: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: sipush 20231
      // 07c: ldc2_w 8347592789052980589
      // 07f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 082: isub
      // 083: ldc2_w 8463246050623740
      // 086: invokedynamic f (IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifeq 0b2
      // 08e: aload 0
      // 08f: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 092: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$n58DaUU3jeYb7BnOsuNDhh8Napxbbi7OHsoS1bq9q6dU5qAtv0ykXsNJgWLkPOLn2jJwoiZikxDZmP7wo00ZgAYXSbc2Ns3ky Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 095: ldc2_w 7859662252079622
      // 098: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: checkcast java/lang/Boolean
      // 0a0: ldc2_w 8391674445806413
      // 0a3: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifne 0c5
      // 0ab: goto 0b2
      // 0ae: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b1: athrow
      // 0b2: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0b5: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0b8: ldc2_w 5605937611212012
      // 0bb: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: freturn
      // 0c1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c4: athrow
      // 0c5: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c8: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0cb: ldc2_w 5605937611212012
      // 0ce: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0d6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d9: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 0dc: sipush 24339
      // 0df: ldc2_w 6838127937338328925
      // 0e2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 0e5: ldc2_w 5298200665820952
      // 0e8: invokedynamic f (JJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w 4120023424663962
      // 0f0: invokedynamic f (FLjava/lang/Object;DJ)[D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: astore 2
      // 0f6: aload 2
      // 0f7: bipush 1
      // 0f8: daload
      // 0f9: aload 2
      // 0fa: bipush 0
      // 0fb: daload
      // 0fc: ldc2_w 5053694325603459
      // 0ff: invokedynamic f (DDJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w 7101429812107544
      // 107: invokedynamic f (DJ)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: getstatic me/mioclient/m$$npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn I
      // 10f: i2d
      // 110: dsub
      // 111: d2f
      // 112: freturn
   }

   public float m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L(int var1) {
      return this.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3;
   }

   public void onEnable() {
      this.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA = true;
      this.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 = c<"Î">(
         (Float)c<"Î">(
            this.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI.m$$3z9UYBwhlVqEXbSTo0yQnq79qyz96I6GJTbziKLawIuFaURaznvYsiviYqHSm34sodpvwMZZSy4RKnmeBb3IWybJzvubDkm8t,
            7859662252079622L
         ),
         4252710170280643L
      );
   }

   public static String m$$fYcqicy6Hi09DOLgaSPc7iUAq0E9d8Aez1t5Pfg9tcnH90N4qcVUnVZbasIvdt4iSE5WLqMW5GbvzxjnrYSTrIKLdJMnnVsGx(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-123, -92, -22, 80, 46, 84, -26, -38, -26, -64, 61, 35};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void m$$as44JSTPF1I3b9M0nnNgYeQE3XvhRiX0x6qACu5ycCqcDZZhZxVMMiwmsC7FPS1B6iwjIbsaQfIw2KPyNDorJNeekl1DYoISD(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 5567
      // 004: ldc2_w 962853995533412302
      // 007: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 00a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: iload 1
      // 00e: iadd
      // 00f: ixor
      // 010: sipush 4668
      // 013: ldc2_w 3532732440078360695
      // 016: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 019: iushr
      // 01a: sipush 32555
      // 01d: ldc2_w 2705256103462194556
      // 020: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 023: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 026: iload 1
      // 027: iadd
      // 028: ixor
      // 029: sipush 1886
      // 02c: ldc2_w 7520956123675080057
      // 02f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 032: ishl
      // 033: ior
      // 034: iload 1
      // 035: ixor
      // 036: bipush 3
      // 037: iushr
      // 038: sipush 32555
      // 03b: ldc2_w 2705256103462194556
      // 03e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 041: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 044: iload 1
      // 045: iadd
      // 046: ixor
      // 047: sipush 4668
      // 04a: ldc2_w 3532732440078360695
      // 04d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 050: iushr
      // 051: sipush 32555
      // 054: ldc2_w 2705256103462194556
      // 057: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 05a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05d: iload 1
      // 05e: iadd
      // 05f: ixor
      // 060: sipush 1886
      // 063: ldc2_w 7520956123675080057
      // 066: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 069: ishl
      // 06a: ior
      // 06b: iload 1
      // 06c: ixor
      // 06d: sipush 17938
      // 070: ldc2_w 5503767622558577710
      // 073: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 076: ishl
      // 077: ior
      // 078: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07b: ixor
      // 07c: ldc2_w 3725110736832365
      // 07f: invokedynamic Î (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: fstore 2
      // 085: bipush 27
      // 087: ldc2_w 8258111265888933964
      // 08a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 08d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 090: sipush 1535
      // 093: ldc2_w 6299181177807091633
      // 096: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 099: ishl
      // 09a: i2l
      // 09b: lxor
      // 09c: iload 1
      // 09d: sipush 1535
      // 0a0: ldc2_w 6299181177807091633
      // 0a3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0a6: iushr
      // 0a7: i2l
      // 0a8: lxor
      // 0a9: l2i
      // 0aa: ldc2_w 8463246050623740
      // 0ad: invokedynamic f (IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ifeq 188
      // 0b5: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 0b8: sipush 30992
      // 0bb: ldc2_w 520400586035781979
      // 0be: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 0c1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c4: sipush 1535
      // 0c7: ldc2_w 6299181177807091633
      // 0ca: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0cd: ishl
      // 0ce: i2l
      // 0cf: lxor
      // 0d0: iload 1
      // 0d1: sipush 1535
      // 0d4: ldc2_w 6299181177807091633
      // 0d7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0da: iushr
      // 0db: i2l
      // 0dc: lxor
      // 0dd: l2i
      // 0de: newarray 6
      // 0e0: dup
      // 0e1: bipush 0
      // 0e2: fload 2
      // 0e3: fastore
      // 0e4: dup
      // 0e5: bipush 1
      // 0e6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0e9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ec: ldc2_w 7029118582694567
      // 0ef: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: fastore
      // 0f5: sipush 14731
      // 0f8: ldc2_w 1583562574840564612
      // 0fb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0fe: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 101: iload 1
      // 102: ixor
      // 103: iadd
      // 104: bipush 5
      // 105: sipush 25791
      // 108: ldc2_w 7259463334475224771
      // 10b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 10e: iadd
      // 10f: ixor
      // 110: sipush 9195
      // 113: ldc2_w 6039214633025671609
      // 116: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 119: iushr
      // 11a: sipush 29585
      // 11d: ldc2_w 3501895264751108531
      // 120: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 123: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 126: iload 1
      // 127: ixor
      // 128: iadd
      // 129: bipush 5
      // 12a: sipush 28981
      // 12d: ldc2_w 6914554040170890019
      // 130: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 133: iadd
      // 134: ixor
      // 135: sipush 18739
      // 138: ldc2_w 3422270058190895964
      // 13b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 13e: ishl
      // 13f: ior
      // 140: iload 1
      // 141: sipush 28981
      // 144: ldc2_w 6914554040170890019
      // 147: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 14a: ishl
      // 14b: isub
      // 14c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14f: bipush 5
      // 150: iushr
      // 151: ixor
      // 152: bipush 1
      // 153: ldc2_w 4805950504648655
      // 156: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;IZJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 15e: sipush 14021
      // 161: ldc2_w 7398630818180007108
      // 164: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 167: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16a: iload 1
      // 16b: bipush -1
      // 16c: ixor
      // 16d: iand
      // 16e: isub
      // 16f: iload 1
      // 170: bipush -1
      // 171: ixor
      // 172: ixor
      // 173: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 176: iload 1
      // 177: iand
      // 178: isub
      // 179: ldc2_w 6574206561569878
      // 17c: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: goto 188
      // 184: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 187: athrow
      // 188: aload 0
      // 189: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 18c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 18f: ldc2_w 7029118582694567
      // 192: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 19a: aload 0
      // 19b: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 19e: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$n58DaUU3jeYb7BnOsuNDhh8Napxbbi7OHsoS1bq9q6dU5qAtv0ykXsNJgWLkPOLn2jJwoiZikxDZmP7wo00ZgAYXSbc2Ns3ky Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1a1: ldc2_w 7859662252079622
      // 1a4: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: checkcast java/lang/Boolean
      // 1ac: ldc2_w 8391674445806413
      // 1af: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ifeq 39b
      // 1b7: aload 0
      // 1b8: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 1bb: fstore 3
      // 1bc: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1bf: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1c2: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 1c5: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 1c8: ldc2_w 6840480508304185
      // 1cb: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ifeq 25a
      // 1d3: sipush 15062
      // 1d6: ldc2_w 8399356931817048260
      // 1d9: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1dc: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1df: iload 1
      // 1e0: iadd
      // 1e1: ixor
      // 1e2: sipush 4668
      // 1e5: ldc2_w 3532732440078360695
      // 1e8: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1eb: iushr
      // 1ec: sipush 10362
      // 1ef: ldc2_w 2086135275958934108
      // 1f2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1f5: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f8: iload 1
      // 1f9: iadd
      // 1fa: ixor
      // 1fb: sipush 1886
      // 1fe: ldc2_w 7520956123675080057
      // 201: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 204: ishl
      // 205: ior
      // 206: iload 1
      // 207: ixor
      // 208: bipush 3
      // 209: iushr
      // 20a: sipush 10362
      // 20d: ldc2_w 2086135275958934108
      // 210: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 213: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 216: iload 1
      // 217: iadd
      // 218: ixor
      // 219: sipush 4668
      // 21c: ldc2_w 3532732440078360695
      // 21f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 222: iushr
      // 223: sipush 10362
      // 226: ldc2_w 2086135275958934108
      // 229: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 22c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22f: iload 1
      // 230: iadd
      // 231: ixor
      // 232: sipush 1886
      // 235: ldc2_w 7520956123675080057
      // 238: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 23b: ishl
      // 23c: ior
      // 23d: iload 1
      // 23e: ixor
      // 23f: sipush 17938
      // 242: ldc2_w 5503767622558577710
      // 245: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 248: ishl
      // 249: ior
      // 24a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24d: ixor
      // 24e: ldc2_w 5263745526203248
      // 251: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: fstore 3
      // 257: goto 2b9
      // 25a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 25d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 260: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 263: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 266: ldc2_w 4031561059035492
      // 269: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ifeq 2b9
      // 271: sipush 25472
      // 274: ldc2_w 8035758677780713927
      // 277: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 27a: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27d: bipush 1
      // 27e: ishl
      // 27f: ixor
      // 280: iload 1
      // 281: iadd
      // 282: sipush 3761
      // 285: ldc2_w 7080969895847345345
      // 288: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 28b: iushr
      // 28c: sipush 25843
      // 28f: ldc2_w 4698091032577365636
      // 292: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 295: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 298: bipush 1
      // 299: ishl
      // 29a: ixor
      // 29b: iload 1
      // 29c: iadd
      // 29d: sipush 32723
      // 2a0: ldc2_w 2374559501164793219
      // 2a3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2a6: ishl
      // 2a7: ior
      // 2a8: iload 1
      // 2a9: bipush 4
      // 2aa: iushr
      // 2ab: ixor
      // 2ac: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2af: isub
      // 2b0: ldc2_w 5263745526203248
      // 2b3: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: fstore 3
      // 2b9: aload 0
      // 2ba: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 2bd: fload 3
      // 2be: fcmpl
      // 2bf: ifeq 39b
      // 2c2: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 2c5: sipush 4044
      // 2c8: ldc2_w 5474695069445471713
      // 2cb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2ce: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2d1: bipush 4
      // 2d2: ishl
      // 2d3: ixor
      // 2d4: iload 1
      // 2d5: iadd
      // 2d6: bipush 5
      // 2d7: iushr
      // 2d8: sipush 12881
      // 2db: ldc2_w 3609058103363731513
      // 2de: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2e1: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e4: bipush 4
      // 2e5: ishl
      // 2e6: ixor
      // 2e7: iload 1
      // 2e8: iadd
      // 2e9: sipush 21620
      // 2ec: ldc2_w 2519095987421636109
      // 2ef: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2f2: ishl
      // 2f3: ior
      // 2f4: iload 1
      // 2f5: sipush 1535
      // 2f8: ldc2_w 6299181177807091633
      // 2fb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2fe: iushr
      // 2ff: ixor
      // 300: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 303: isub
      // 304: newarray 6
      // 306: dup
      // 307: bipush 0
      // 308: fload 2
      // 309: fastore
      // 30a: dup
      // 30b: bipush 1
      // 30c: fload 3
      // 30d: fastore
      // 30e: sipush 15482
      // 311: ldc2_w 7491556291419710517
      // 314: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 317: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 31a: sipush 1535
      // 31d: ldc2_w 6299181177807091633
      // 320: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 323: ishl
      // 324: i2l
      // 325: lxor
      // 326: iload 1
      // 327: sipush 1535
      // 32a: ldc2_w 6299181177807091633
      // 32d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 330: iushr
      // 331: i2l
      // 332: lxor
      // 333: l2i
      // 334: bipush 1
      // 335: ldc2_w 4805950504648655
      // 338: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;IZJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 340: sipush 29353
      // 343: ldc2_w 959325937123868836
      // 346: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 349: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34c: iload 1
      // 34d: isub
      // 34e: iadd
      // 34f: sipush 21497
      // 352: ldc2_w 4753538076285526401
      // 355: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 358: iushr
      // 359: sipush 12397
      // 35c: ldc2_w 564157791298126389
      // 35f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 362: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 365: iload 1
      // 366: isub
      // 367: iadd
      // 368: sipush 4950
      // 36b: ldc2_w 2551005302281216348
      // 36e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 371: ishl
      // 372: ior
      // 373: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 376: iload 1
      // 377: iadd
      // 378: ixor
      // 379: iload 1
      // 37a: isub
      // 37b: ldc2_w 4760961776846788
      // 37e: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 386: ixor
      // 387: ldc2_w 6574206561569878
      // 38a: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: aload 0
      // 390: fload 3
      // 391: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 394: goto 39b
      // 397: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 39a: athrow
      // 39b: aload 0
      // 39c: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$Ylgf8vAPkdG19pcaKYHrudkEBrMywLMH0bIHdkJ5IjvdRqXdlsJoX6Nib2HmhUDCu0WSd555C2SqqJDkwcGSLKBb2XtVII392 F
      // 39f: fconst_0
      // 3a0: fcmpg
      // 3a1: ifge 599
      // 3a4: aload 0
      // 3a5: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 3a8: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$R42WVOsklLaRiYw8pCDDsr7HpZdWuwrsPfkPsK1Hqug8Mi8u3tNaLGe2ZOiP8AV6LQKLkjMkoJl0AFPFmod2Q4oqLsg1dmicZ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 3ab: ldc2_w 7859662252079622
      // 3ae: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: checkcast java/lang/Boolean
      // 3b6: ldc2_w 8391674445806413
      // 3b9: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ifeq 599
      // 3c1: goto 3c8
      // 3c4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3c7: athrow
      // 3c8: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3cb: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3ce: ldc2_w 4645533201578981
      // 3d1: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: istore 3
      // 3d7: aload 0
      // 3d8: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 3db: sipush 2891
      // 3de: ldc2_w 8815641131504548192
      // 3e1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3e4: iload 1
      // 3e5: bipush -1
      // 3e6: ixor
      // 3e7: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3ea: iand
      // 3eb: iadd
      // 3ec: iload 1
      // 3ed: bipush 3
      // 3ee: iushr
      // 3ef: ixor
      // 3f0: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3f3: bipush 2
      // 3f4: ishl
      // 3f5: isub
      // 3f6: ldc2_w 4406598363897742
      // 3f9: invokedynamic Î (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: ifeq 40b
      // 401: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 404: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 407: getfield net/minecraft/client/network/ClientPlayerEntity.field_6012 I
      // 40a: istore 3
      // 40b: iload 3
      // 40c: sipush 28962
      // 40f: ldc2_w 2708409921609810797
      // 412: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 415: iload 1
      // 416: bipush -1
      // 417: ixor
      // 418: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 41b: iand
      // 41c: iadd
      // 41d: iload 1
      // 41e: bipush 3
      // 41f: iushr
      // 420: ixor
      // 421: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 424: bipush 2
      // 425: ishl
      // 426: isub
      // 427: irem
      // 428: sipush 13315
      // 42b: ldc2_w 9097238798909212235
      // 42e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 431: sipush 11943
      // 434: ldc2_w 2039779443494821070
      // 437: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 43a: ixor
      // 43b: bipush 5
      // 43c: iushr
      // 43d: sipush 13155
      // 440: ldc2_w 4209504100576854327
      // 443: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 446: sipush 11943
      // 449: ldc2_w 2039779443494821070
      // 44c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 44f: ixor
      // 450: sipush 21620
      // 453: ldc2_w 2519095987421636109
      // 456: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 459: ishl
      // 45a: ior
      // 45b: iload 1
      // 45c: bipush 3
      // 45d: iand
      // 45e: iadd
      // 45f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 462: bipush 2
      // 463: sipush 1535
      // 466: ldc2_w 6299181177807091633
      // 469: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 46c: ishl
      // 46d: iand
      // 46e: ixor
      // 46f: iload 1
      // 470: bipush 1
      // 471: sipush 8398
      // 474: ldc2_w 6009673360311063208
      // 477: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 47a: ishl
      // 47b: iand
      // 47c: isub
      // 47d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 480: bipush 1
      // 481: sipush 16904
      // 484: ldc2_w 5789867929560608822
      // 487: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 48a: ishl
      // 48b: iand
      // 48c: ixor
      // 48d: if_icmpgt 4ee
      // 490: iload 3
      // 491: bipush 1
      // 492: if_icmplt 4f8
      // 495: goto 49c
      // 498: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 49b: athrow
      // 49c: iload 3
      // 49d: sipush 7519
      // 4a0: ldc2_w 5423579769794146140
      // 4a3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4a6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a9: iload 1
      // 4aa: isub
      // 4ab: iadd
      // 4ac: sipush 21497
      // 4af: ldc2_w 4753538076285526401
      // 4b2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4b5: iushr
      // 4b6: sipush 29861
      // 4b9: ldc2_w 8884183090380687028
      // 4bc: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4bf: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4c2: iload 1
      // 4c3: isub
      // 4c4: iadd
      // 4c5: sipush 4950
      // 4c8: ldc2_w 2551005302281216348
      // 4cb: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4ce: ishl
      // 4cf: ior
      // 4d0: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4d3: iload 1
      // 4d4: iadd
      // 4d5: ixor
      // 4d6: iload 1
      // 4d7: isub
      // 4d8: ldc2_w 4760961776846788
      // 4db: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4e3: ixor
      // 4e4: if_icmpge 4f8
      // 4e7: goto 4ee
      // 4ea: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4ed: athrow
      // 4ee: aload 0
      // 4ef: bipush 1
      // 4f0: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$kLUqySTLSIYaqei5olOj0jc9Q82TwoYwiikfmm875Cr9N55z1jAYpe2oRsqt6ZXbl1VYNVG6xjYOuMNMb9cWrfiT9I2SDHQpm Z
      // 4f3: return
      // 4f4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4f7: athrow
      // 4f8: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 4fb: sipush 28176
      // 4fe: ldc2_w 3764790871132888078
      // 501: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 504: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 507: bipush 1
      // 508: ishl
      // 509: ixor
      // 50a: iload 1
      // 50b: iadd
      // 50c: sipush 3761
      // 50f: ldc2_w 7080969895847345345
      // 512: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 515: iushr
      // 516: sipush 6510
      // 519: ldc2_w 2835948572080941919
      // 51c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 51f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 522: bipush 1
      // 523: ishl
      // 524: ixor
      // 525: iload 1
      // 526: iadd
      // 527: sipush 32723
      // 52a: ldc2_w 2374559501164793219
      // 52d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 530: ishl
      // 531: ior
      // 532: iload 1
      // 533: bipush 4
      // 534: iushr
      // 535: ixor
      // 536: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 539: isub
      // 53a: newarray 6
      // 53c: dup
      // 53d: bipush 0
      // 53e: fload 2
      // 53f: fastore
      // 540: dup
      // 541: bipush 1
      // 542: fconst_0
      // 543: fastore
      // 544: sipush 30438
      // 547: ldc2_w 3771882670048997028
      // 54a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 54d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 550: sipush 1535
      // 553: ldc2_w 6299181177807091633
      // 556: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 559: ishl
      // 55a: i2l
      // 55b: lxor
      // 55c: iload 1
      // 55d: sipush 1535
      // 560: ldc2_w 6299181177807091633
      // 563: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 566: iushr
      // 567: i2l
      // 568: lxor
      // 569: l2i
      // 56a: bipush 1
      // 56b: ldc2_w 4805950504648655
      // 56e: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;IZJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 576: sipush 5407
      // 579: ldc2_w 2967942924430845804
      // 57c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 57f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 582: iload 1
      // 583: bipush -1
      // 584: ixor
      // 585: iand
      // 586: isub
      // 587: iload 1
      // 588: bipush -1
      // 589: ixor
      // 58a: ixor
      // 58b: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 58e: iload 1
      // 58f: iand
      // 590: isub
      // 591: ldc2_w 6574206561569878
      // 594: invokedynamic Î (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: return
   }

   public void m$$tst9dvst9gfhWLyaLeak9zwvPwhfXoTAZPc1lg9Cp2MDcMZPDOdhDeUsGmRCFAMrGyD95XoWXvbBA4BsQD0kFdwiNksbxt3J4(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 3501249437099889
      // 009: invokedynamic f (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 0c8
      // 011: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 014: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 017: sipush 29490
      // 01a: ldc2_w 9080973278743445799
      // 01d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 020: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 023: iload 1
      // 024: ixor
      // 025: iadd
      // 026: sipush 19485
      // 029: ldc2_w 6063399067130297926
      // 02c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 02f: sipush 17776
      // 032: ldc2_w 2711331537620432754
      // 035: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 038: iadd
      // 039: ixor
      // 03a: sipush 30298
      // 03d: ldc2_w 3805970053101995109
      // 040: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 043: iushr
      // 044: sipush 11834
      // 047: ldc2_w 5076057699330366548
      // 04a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 04d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 050: iload 1
      // 051: ixor
      // 052: iadd
      // 053: sipush 4668
      // 056: ldc2_w 3532732440078360695
      // 059: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 05c: sipush 31352
      // 05f: ldc2_w 3000804185280137237
      // 062: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 065: iadd
      // 066: ixor
      // 067: sipush 12727
      // 06a: ldc2_w 6477655155039536024
      // 06d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 070: ishl
      // 071: ior
      // 072: iload 1
      // 073: sipush 31352
      // 076: ldc2_w 3000804185280137237
      // 079: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 07c: ishl
      // 07d: isub
      // 07e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 081: sipush 4668
      // 084: ldc2_w 3532732440078360695
      // 087: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 08a: iushr
      // 08b: ixor
      // 08c: ldc2_w 5263745526203248
      // 08f: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w 6824627407980016
      // 097: invokedynamic Î (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 0
      // 09d: sipush 28578
      // 0a0: ldc2_w 883738133703876038
      // 0a3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 0a6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a9: iload 1
      // 0aa: iand
      // 0ab: ixor
      // 0ac: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0af: iload 1
      // 0b0: ixor
      // 0b1: isub
      // 0b2: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b5: iload 1
      // 0b6: ior
      // 0b7: ixor
      // 0b8: ldc2_w 5263745526203248
      // 0bb: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 0c3: return
      // 0c4: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA Z
      // 0cc: ifne 16c
      // 0cf: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0d2: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d5: ldc2_w 7920075442722472
      // 0d8: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 0
      // 0de: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 0e1: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$QcJLg5tB9MheK6uSsuPjXseygnVdrGe6C9rCmTDXWiRmjOmLsW83Lz7VCz8aHQPtmSVZEwolukVyfM8snwcJAuYklzqCsYP6t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0e4: ldc2_w 7859662252079622
      // 0e7: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: checkcast java/lang/Integer
      // 0ef: ldc2_w 5641325628155610
      // 0f2: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: sipush 12736
      // 0fa: ldc2_w 7521673504181355492
      // 0fd: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 100: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 103: iload 1
      // 104: bipush -1
      // 105: ixor
      // 106: iand
      // 107: isub
      // 108: iload 1
      // 109: bipush -1
      // 10a: ixor
      // 10b: ixor
      // 10c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10f: iload 1
      // 110: iand
      // 111: isub
      // 112: isub
      // 113: i2d
      // 114: dcmpg
      // 115: ifgt 16c
      // 118: goto 11f
      // 11b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 11e: athrow
      // 11f: aload 0
      // 120: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 123: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$zVwvZ7TFJAwa2nEkcn5VTKUlKxhI7MkWuxMv1mokirkNybJgQq5kS7nAE32zVUUhswuGeD5AaODDxUHAP8QdTcXi4lsKpdRnc Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 126: ldc2_w 7859662252079622
      // 129: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: checkcast java/lang/Boolean
      // 131: ldc2_w 8391674445806413
      // 134: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ifeq 16c
      // 13c: goto 143
      // 13f: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 142: athrow
      // 143: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 146: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 149: ldc2_w 6338792507180098
      // 14c: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 154: dconst_0
      // 155: dcmpg
      // 156: ifge 16c
      // 159: goto 160
      // 15c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15f: athrow
      // 160: aload 0
      // 161: bipush 1
      // 162: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$bh55UTNtodFuqP1Lms4bOuT2dlq2mBFrARB9OPiBni7VivuldHGsZL4SQAdMYrG6iQ18NFXxuYu6WXv6myXNDMajj3W4hPyk4 Z
      // 165: goto 16c
      // 168: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 16b: athrow
      // 16c: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 16f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 172: ldc2_w 7920075442722472
      // 175: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 0
      // 17b: sipush 11188
      // 17e: ldc2_w 6482820896611211654
      // 181: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 184: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 187: bipush 1
      // 188: ishl
      // 189: ixor
      // 18a: iload 1
      // 18b: iadd
      // 18c: sipush 23660
      // 18f: ldc2_w 7700013619569847921
      // 192: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 195: iushr
      // 196: sipush 27247
      // 199: ldc2_w 8523334712360065028
      // 19c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 19f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a2: bipush 1
      // 1a3: ishl
      // 1a4: ixor
      // 1a5: iload 1
      // 1a6: iadd
      // 1a7: sipush 21122
      // 1aa: ldc2_w 3657471003883299011
      // 1ad: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1b0: ishl
      // 1b1: ior
      // 1b2: iload 1
      // 1b3: bipush 4
      // 1b4: iushr
      // 1b5: ixor
      // 1b6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b9: isub
      // 1ba: ldc2_w 5129422284452587
      // 1bd: invokedynamic Î (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: f2d
      // 1c3: dcmpl
      // 1c4: iflt 1d3
      // 1c7: aload 0
      // 1c8: bipush 0
      // 1c9: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$bh55UTNtodFuqP1Lms4bOuT2dlq2mBFrARB9OPiBni7VivuldHGsZL4SQAdMYrG6iQ18NFXxuYu6WXv6myXNDMajj3W4hPyk4 Z
      // 1cc: goto 1d3
      // 1cf: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$bh55UTNtodFuqP1Lms4bOuT2dlq2mBFrARB9OPiBni7VivuldHGsZL4SQAdMYrG6iQ18NFXxuYu6WXv6myXNDMajj3W4hPyk4 Z
      // 1d7: ifeq 345
      // 1da: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1dd: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1e0: ldc2_w 5780295896283851
      // 1e3: invokedynamic Î (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: ldc2_w 4536142856955218
      // 1eb: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: istore 2
      // 1f1: getstatic net/minecraft/item/Items.field_8639 Lnet/minecraft/item/Item;
      // 1f4: sipush 26630
      // 1f7: ldc2_w 6240494021963569733
      // 1fa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 1fd: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 200: bipush 4
      // 201: ishl
      // 202: ixor
      // 203: iload 1
      // 204: iadd
      // 205: bipush 5
      // 206: iushr
      // 207: sipush 24799
      // 20a: ldc2_w 4824992404072944298
      // 20d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 210: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 213: bipush 4
      // 214: ishl
      // 215: ixor
      // 216: iload 1
      // 217: iadd
      // 218: sipush 5200
      // 21b: ldc2_w 4705227466069517836
      // 21e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 221: ishl
      // 222: ior
      // 223: iload 1
      // 224: sipush 25451
      // 227: ldc2_w 9069375199253516583
      // 22a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 22d: iushr
      // 22e: ixor
      // 22f: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 232: isub
      // 233: ldc2_w 4154526960404046
      // 236: invokedynamic f (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: istore 3
      // 23c: iload 3
      // 23d: bipush -1
      // 23e: if_icmpeq 345
      // 241: aload 0
      // 242: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$3tp0EONvOibqXh3TRUOAKQ7zc23TN2VHFcBp6RCrpauuuiIj2HFJX3AAeMjDqwB78q52noxQAwGjiXo2v0Rs7GPJUCqjhVhsY Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 245: sipush 3861
      // 248: ldc2_w 3335195459566016348
      // 24b: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.b (IJ)J
      // 24e: sipush 28037
      // 251: ldc2_w 7410875795263053799
      // 254: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 257: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 25a: bipush 2
      // 25b: ishl
      // 25c: ixor
      // 25d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 260: bipush -1
      // 261: ixor
      // 262: iload 1
      // 263: ior
      // 264: isub
      // 265: iload 1
      // 266: bipush 1
      // 267: iushr
      // 268: ixor
      // 269: ldc2_w 7971978439075007
      // 26c: invokedynamic Î (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ifeq 345
      // 274: goto 27b
      // 277: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 27a: athrow
      // 27b: iload 3
      // 27c: sipush 6977
      // 27f: ldc2_w 7845280061931104598
      // 282: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 285: iload 1
      // 286: bipush 4
      // 287: iushr
      // 288: ixor
      // 289: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 28c: bipush -1
      // 28d: ixor
      // 28e: bipush 2
      // 28f: ishl
      // 290: isub
      // 291: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 294: iload 1
      // 295: iand
      // 296: ixor
      // 297: ldc2_w 8182970964803238
      // 29a: invokedynamic f (IIJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 2a2: ldc2_w 6694220880410379
      // 2a5: invokedynamic f (Ljava/lang/Object;J)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 2ad: sipush 22060
      // 2b0: ldc2_w 5009573206246155318
      // 2b3: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2b6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b9: bipush 2
      // 2ba: ishl
      // 2bb: ixor
      // 2bc: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2bf: bipush -1
      // 2c0: ixor
      // 2c1: iload 1
      // 2c2: ior
      // 2c3: isub
      // 2c4: iload 1
      // 2c5: bipush 1
      // 2c6: iushr
      // 2c7: ixor
      // 2c8: ldc2_w 8036756007313243
      // 2cb: invokedynamic f (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: iload 2
      // 2d1: sipush 19566
      // 2d4: ldc2_w 2421163135255445071
      // 2d7: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2da: sipush 27722
      // 2dd: ldc2_w 6118679001491791473
      // 2e0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2e3: ixor
      // 2e4: bipush 5
      // 2e5: iushr
      // 2e6: sipush 29817
      // 2e9: ldc2_w 3240451485977429628
      // 2ec: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2ef: sipush 11943
      // 2f2: ldc2_w 2039779443494821070
      // 2f5: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 2f8: ixor
      // 2f9: sipush 21620
      // 2fc: ldc2_w 2519095987421636109
      // 2ff: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 302: ishl
      // 303: ior
      // 304: iload 1
      // 305: bipush 3
      // 306: iand
      // 307: iadd
      // 308: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30b: bipush 2
      // 30c: sipush 1535
      // 30f: ldc2_w 6299181177807091633
      // 312: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 315: ishl
      // 316: iand
      // 317: ixor
      // 318: iload 1
      // 319: bipush 1
      // 31a: sipush 8398
      // 31d: ldc2_w 6009673360311063208
      // 320: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 323: ishl
      // 324: iand
      // 325: isub
      // 326: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 329: bipush 1
      // 32a: sipush 19940
      // 32d: ldc2_w 2194808638077370308
      // 330: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 333: ishl
      // 334: iand
      // 335: ixor
      // 336: ldc2_w 8182970964803238
      // 339: invokedynamic f (IIJ)V bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: goto 345
      // 341: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 344: athrow
      // 345: aload 0
      // 346: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 349: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$3z9UYBwhlVqEXbSTo0yQnq79qyz96I6GJTbziKLawIuFaURaznvYsiviYqHSm34sodpvwMZZSy4RKnmeBb3IWybJzvubDkm8t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 34c: ldc2_w 7859662252079622
      // 34f: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: checkcast java/lang/Float
      // 357: ldc2_w 4252710170280643
      // 35a: invokedynamic Î (Ljava/lang/Object;J)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: fstore 2
      // 360: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 363: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 366: ldc2_w 7920075442722472
      // 369: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: aload 0
      // 36f: sipush 27887
      // 372: ldc2_w 6840500473291103917
      // 375: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 378: sipush 11943
      // 37b: ldc2_w 2039779443494821070
      // 37e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 381: ixor
      // 382: bipush 5
      // 383: iushr
      // 384: sipush 17263
      // 387: ldc2_w 4629834040159564046
      // 38a: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 38d: sipush 11943
      // 390: ldc2_w 2039779443494821070
      // 393: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 396: ixor
      // 397: sipush 21620
      // 39a: ldc2_w 2519095987421636109
      // 39d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3a0: ishl
      // 3a1: ior
      // 3a2: iload 1
      // 3a3: bipush 3
      // 3a4: iand
      // 3a5: iadd
      // 3a6: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a9: bipush 2
      // 3aa: sipush 1535
      // 3ad: ldc2_w 6299181177807091633
      // 3b0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3b3: ishl
      // 3b4: iand
      // 3b5: ixor
      // 3b6: iload 1
      // 3b7: bipush 1
      // 3b8: sipush 8398
      // 3bb: ldc2_w 6009673360311063208
      // 3be: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3c1: ishl
      // 3c2: iand
      // 3c3: isub
      // 3c4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3c7: bipush 1
      // 3c8: sipush 16904
      // 3cb: ldc2_w 5789867929560608822
      // 3ce: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 3d1: ishl
      // 3d2: iand
      // 3d3: ixor
      // 3d4: ldc2_w 5129422284452587
      // 3d7: invokedynamic Î (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: f2d
      // 3dd: dcmpl
      // 3de: iflt 3ed
      // 3e1: aload 0
      // 3e2: bipush 1
      // 3e3: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA Z
      // 3e6: goto 434
      // 3e9: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3ec: athrow
      // 3ed: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3f0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3f3: ldc2_w 7920075442722472
      // 3f6: invokedynamic Î (Ljava/lang/Object;J)D bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: aload 0
      // 3fc: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 3ff: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$QcJLg5tB9MheK6uSsuPjXseygnVdrGe6C9rCmTDXWiRmjOmLsW83Lz7VCz8aHQPtmSVZEwolukVyfM8snwcJAuYklzqCsYP6t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 402: ldc2_w 7859662252079622
      // 405: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: checkcast java/lang/Integer
      // 40d: ldc2_w 5641325628155610
      // 410: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: i2d
      // 416: dcmpg
      // 417: ifgt 434
      // 41a: aload 0
      // 41b: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA Z
      // 41e: ifeq 434
      // 421: goto 428
      // 424: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 427: athrow
      // 428: aload 0
      // 429: bipush 0
      // 42a: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA Z
      // 42d: goto 434
      // 430: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 433: athrow
      // 434: aload 0
      // 435: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$KJnW281BzMrNxrlcxCZcbh5tAlhQgPdeVgmg52oWfOTGDtU8sw8CyRBv8vZlHe8H1HqKHgjZnbhlww8nwkVIriBZtCnXbrQgA Z
      // 438: ifeq 4d6
      // 43b: aload 0
      // 43c: dup
      // 43d: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 440: sipush 17435
      // 443: ldc2_w 5674104168083224164
      // 446: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 449: ldc2_w 4760961776846788
      // 44c: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: iload 1
      // 452: sipush 20231
      // 455: ldc2_w 8347592789052980589
      // 458: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 45b: isub
      // 45c: ixor
      // 45d: sipush 29964
      // 460: ldc2_w 7325473364035880745
      // 463: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 466: iadd
      // 467: sipush 8398
      // 46a: ldc2_w 6009673360311063208
      // 46d: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 470: ishl
      // 471: sipush 32510
      // 474: ldc2_w 6161618086233820400
      // 477: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 47a: ldc2_w 4760961776846788
      // 47d: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: iload 1
      // 483: sipush 20231
      // 486: ldc2_w 8347592789052980589
      // 489: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 48c: isub
      // 48d: ixor
      // 48e: sipush 29964
      // 491: ldc2_w 7325473364035880745
      // 494: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 497: iadd
      // 498: sipush 8398
      // 49b: ldc2_w 6009673360311063208
      // 49e: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4a1: iushr
      // 4a2: ior
      // 4a3: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a6: sipush 4786
      // 4a9: ldc2_w 3031520073149227259
      // 4ac: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4af: iadd
      // 4b0: ixor
      // 4b1: ldc2_w 7693323201592383
      // 4b4: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: sipush 20231
      // 4bc: ldc2_w 8347592789052980589
      // 4bf: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4c2: isub
      // 4c3: ldc2_w 5263745526203248
      // 4c6: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: fadd
      // 4cc: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 4cf: goto 52e
      // 4d2: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4d5: athrow
      // 4d6: aload 0
      // 4d7: dup
      // 4d8: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 4db: sipush 7005
      // 4de: ldc2_w 1656259087408015720
      // 4e1: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4e4: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4e7: iload 1
      // 4e8: isub
      // 4e9: iadd
      // 4ea: sipush 19691
      // 4ed: ldc2_w 8425822893243498231
      // 4f0: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4f3: iushr
      // 4f4: sipush 11544
      // 4f7: ldc2_w 7288337557639732995
      // 4fa: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 4fd: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 500: iload 1
      // 501: isub
      // 502: iadd
      // 503: sipush 2706
      // 506: ldc2_w 6855764415406258364
      // 509: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 50c: ishl
      // 50d: ior
      // 50e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 511: iload 1
      // 512: iadd
      // 513: ixor
      // 514: iload 1
      // 515: isub
      // 516: ldc2_w 4760961776846788
      // 519: invokedynamic f (IJ)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 521: ixor
      // 522: ldc2_w 5263745526203248
      // 525: invokedynamic f (IJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: fsub
      // 52b: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 52e: aload 0
      // 52f: aload 0
      // 530: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 533: fload 2
      // 534: fneg
      // 535: fload 2
      // 536: ldc2_w 6276507532104559
      // 539: invokedynamic f (FFFJ)F bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: putfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 F
      // 541: return
   }

   public float m$$ibPIZQiZHCc9JDYtg1mKxvtglGEiF3nQG7qBxxMjiQCbVABIwLGc95w4F26FbI1kU8ZMHnxHueeEkpUU2vi0R7PgW6USVh27s(int var1) {
      return c<"Î">(
            (Integer)c<"Î">(
               this.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI.m$$QcJLg5tB9MheK6uSsuPjXseygnVdrGe6C9rCmTDXWiRmjOmLsW83Lz7VCz8aHQPtmSVZEwolukVyfM8snwcJAuYklzqCsYP6t,
               7859662252079622L
            ),
            5641325628155610L
         )
         + c<"Î">(
            (Integer)c<"Î">(
               this.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI.m$$5020rV27TgzkEI4Uyp4UUimICHGO1x0F2sHYOwA8L3je98AZgORsU9OPCSKtNBloGdegG85oZh7OOx0nTSdcdrvxXHURNrLqI,
               7859662252079622L
            ),
            5641325628155610L
         );
   }

   public boolean m$$AkG8NgpVDW1Razt6nfuZ1XbySIeCWWS6S3bufDyYhSmYq6DNQfhguGU1HoBVpIv89GbErowpq3CYrEiDGAJphxBGNOGINn1y3(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$nao70PlxiwNDA6l5UNsJgPz8kCui6s2Va7LQUbkyIln4xSxnGEfMAuKimvx9Ss3QemFcYmWalU2RWPi1zm241U7plrMZF62xI Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 04: getfield me/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m$$R42WVOsklLaRiYw8pCDDsr7HpZdWuwrsPfkPsK1Hqug8Mi8u3tNaLGe2ZOiP8AV6LQKLkjMkoJl0AFPFmod2Q4oqLsg1dmicZ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 07: ldc2_w 7859662252079622
      // 0a: invokedynamic Î (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: checkcast java/lang/Boolean
      // 12: ldc2_w 8391674445806413
      // 15: invokedynamic Î (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: ifeq 58
      // 1d: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 20: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 23: ldc2_w 4645533201578981
      // 26: invokedynamic Î (Ljava/lang/Object;J)I bsm=me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: sipush 24056
      // 2e: ldc2_w 4771920695050137513
      // 31: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (IJ)I
      // 34: iload 1
      // 35: bipush 4
      // 36: iushr
      // 37: ixor
      // 38: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3b: bipush -1
      // 3c: ixor
      // 3d: bipush 2
      // 3e: ishl
      // 3f: isub
      // 40: getstatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 43: iload 1
      // 44: iand
      // 45: ixor
      // 46: if_icmpgt 58
      // 49: goto 50
      // 4c: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4f: athrow
      // 50: bipush 1
      // 51: goto 59
      // 54: invokestatic me/mioclient/m$$5h8ElVRKRUzs9do6JkcAYZFeilb0f5emAyDFsbVH4EC4FTmUNbvnf46MIMP09ETiZ84lXfhSuZEt6OQyFUX0s4pGwfs6LFNLY.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 57: athrow
      // 58: bipush 0
      // 59: ireturn
   }
}
