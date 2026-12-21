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
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.util.InvalidIdentifierException;

public class m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static final bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ m$$XVqgonUUSZUaVPdHHozZUwy01FMNcxScXReggoxj96oiwvePBQ5hFYdYiPVcVOEXDtWkk31IfzpSlifubOFadLNidPiVqYINO;
   public static final sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69 m$$yRMPtzjya1iL2ozmlOtES0V5ZElxg0Rr4TB2TD7zWMc6prPfUUn3kTp1dVNKNbW99uB9tfu6La7yZOX4PvUNuy2EW4jK6zCo6;
   public static 0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh elytrafly;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$AWRF3EwMS6XK4TIUlZ8Cbmxk89f5rsFAetTHKSqRVZJyHFPF7MvdOB7Sd0a7Dv6YmWbkQM2fmw3Ta8eUDwvBJpxGd0QegstnK;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$zRYrE2qwqnxbULgRc9iPNnHY1kHnRhB4zrbv9JXfdjMDVHLMBTbUsUj51yvUTZ4HPmgOLFskHRYMk1QPwkKLAHKxj3esV91Cr;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MfF9gbDDvb5MoLNBgd89gyCojGplLGzAEnSXblujzwlQ3FnAPYWGOLKisPGyR9GOhYkvuERPydGF9LLCW0tGMIA58vgxvRLRU;
   public boolean m$$h4FtN9hA7osOoqlofpE6rtrls7fleArpsKuEW6WSU2HCBfShJ5jJS604ld4QAJpumuXMFRFqoFTRzBVivfsnWviO7DrJfZqfJ;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[57];
   public static final String[] n = new String[57];

   public m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox() {
      super(
         c(18474, -9277),
         c(18475, 1347),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N,
         new String[0]
      );
      f<"x">(this, 2612177744918973L);
      f<"ï">(
         this,
         false,
         (
               b(1882, 4084177667630367600L) >>> (b(17548, 899349639553859733L) & b(2616, 6014321380847128112L))
                  | b(8464, 500192089610659082L) << b(27163, 4290142645749116445L) - (b(20878, 1176040692458673563L) & b(19308, 70921639846760315L))
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         2068170920463352L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"1MU3PPNTygqFuaRxXMVo",156426599>())
         .length();
      char var17 = 11;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 86;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 86;
               var10006 = var22;
            } else {
               var42 = 86;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 86;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 112;
                  case 1 -> 119;
                  case 2 -> 13;
                  case 3 -> 107;
                  case 4 -> 51;
                  case 5 -> 124;
                  default -> 11;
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
            long var8 = 3304977595774879750L;
            long[] var14 = new long[37];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"5ISmqNvRM7Ak2hJhL0ha",2005279261>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"BHTyImqgv71RYRDcuOMD",1439016272>()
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
                           h = new Integer[37];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              3908, 1265064518683396937L
                           );
                           long var0 = 5026353779957258132L;
                           long[] var6 = new long[9];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"7XipXJovcCadzFiPPwnP",1441435705>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"VstwPXo3T9HXyjVl13ot",1785053497>()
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
                                          j = new Long[9];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"x">(
                                             c(2226, 1486679636477469347L), 3754774361704468L
                                          );
                                          m$$XVqgonUUSZUaVPdHHozZUwy01FMNcxScXReggoxj96oiwvePBQ5hFYdYiPVcVOEXDtWkk31IfzpSlifubOFadLNidPiVqYINO = (bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ.class
                                             );
                                          m$$yRMPtzjya1iL2ozmlOtES0V5ZElxg0Rr4TB2TD7zWMc6prPfUUn3kTp1dVNKNbW99uB9tfu6La7yZOX4PvUNuy2EW4jK6zCo6 = (sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69.class
                                             );
                                          elytrafly = (0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"eu6ReZV3CF6w58L2ZGEN",1336618168>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"4PtoQ08rkrrcbBe1EKEf",823678473>()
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

                        var13 = (var12 = (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"9RrEVw6Q2qcM9ON8IPHc",1201391210>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e<"L9rYzKo1SzeEUhCcovu3",36606506>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1032;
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
               var21 = v(1200019232295828L);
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
               var21 = v(1200019232295828L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 18474) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 208;
            case 1 -> 199;
            case 2 -> 109;
            case 3 -> 204;
            case 4 -> 212;
            case 5 -> 54;
            case 6 -> 27;
            case 7 -> 127;
            case 8 -> 189;
            case 9 -> 103;
            case 10 -> 106;
            case 11 -> 232;
            case 12 -> 13;
            case 13 -> 143;
            case 14 -> 10;
            case 15 -> 214;
            case 16 -> 7;
            case 17 -> 9;
            case 18 -> 227;
            case 19 -> 11;
            case 20 -> 76;
            case 21 -> 239;
            case 22 -> 187;
            case 23 -> 180;
            case 24 -> 175;
            case 25 -> 249;
            case 26 -> 186;
            case 27 -> 125;
            case 28 -> 2;
            case 29 -> 80;
            case 30 -> 229;
            case 31 -> 24;
            case 32 -> 85;
            case 33 -> 218;
            case 34 -> 165;
            case 35 -> 4;
            case 36 -> 79;
            case 37 -> 62;
            case 38 -> 19;
            case 39 -> 251;
            case 40 -> 16;
            case 41 -> 26;
            case 42 -> 68;
            case 43 -> 58;
            case 44 -> 145;
            case 45 -> 213;
            case 46 -> 183;
            case 47 -> 215;
            case 48 -> 201;
            case 49 -> 97;
            case 50 -> 47;
            case 51 -> 211;
            case 52 -> 172;
            case 53 -> 123;
            case 54 -> 254;
            case 55 -> 42;
            case 56 -> 3;
            case 57 -> 178;
            case 58 -> 17;
            case 59 -> 250;
            case 60 -> 224;
            case 61 -> 22;
            case 62 -> 167;
            case 63 -> 101;
            case 64 -> 231;
            case 65 -> 164;
            case 66 -> 161;
            case 67 -> 84;
            case 68 -> 174;
            case 69 -> 209;
            case 70 -> 86;
            case 71 -> 98;
            case 72 -> 198;
            case 73 -> 225;
            case 74 -> 206;
            case 75 -> 166;
            case 76 -> 200;
            case 77 -> 104;
            case 78 -> 203;
            case 79 -> 202;
            case 80 -> 107;
            case 81 -> 46;
            case 82 -> 92;
            case 83 -> 173;
            case 84 -> 35;
            case 85 -> 171;
            case 86 -> 153;
            case 87 -> 226;
            case 88 -> 230;
            case 89 -> 233;
            case 90 -> 188;
            case 91 -> 179;
            case 92 -> 105;
            case 93 -> 44;
            case 94 -> 70;
            case 95 -> 162;
            case 96 -> 168;
            case 97 -> 182;
            case 98 -> 144;
            case 99 -> 132;
            case 100 -> 242;
            case 101 -> 115;
            case 102 -> 247;
            case 103 -> 118;
            case 104 -> 34;
            case 105 -> 220;
            case 106 -> 75;
            case 107 -> 31;
            case 108 -> 64;
            case 109 -> 29;
            case 110 -> 6;
            case 111 -> 217;
            case 112 -> 63;
            case 113 -> 121;
            case 114 -> 71;
            case 115 -> 222;
            case 116 -> 134;
            case 117 -> 122;
            case 118 -> 252;
            case 119 -> 194;
            case 120 -> 32;
            case 121 -> 237;
            case 122 -> 51;
            case 123 -> 253;
            case 124 -> 81;
            case 125 -> 15;
            case 126 -> 216;
            case 127 -> 43;
            case 128 -> 49;
            case 129 -> 60;
            case 130 -> 25;
            case 131 -> 48;
            case 132 -> 241;
            case 133 -> 78;
            case 134 -> 99;
            case 135 -> 221;
            case 136 -> 117;
            case 137 -> 141;
            case 138 -> 50;
            case 139 -> 136;
            case 140 -> 89;
            case 141 -> 111;
            case 142 -> 0;
            case 143 -> 243;
            case 144 -> 184;
            case 145 -> 245;
            case 146 -> 142;
            case 147 -> 61;
            case 148 -> 207;
            case 149 -> 82;
            case 150 -> 130;
            case 151 -> 156;
            case 152 -> 112;
            case 153 -> 157;
            case 154 -> 93;
            case 155 -> 66;
            case 156 -> 83;
            case 157 -> 137;
            case 158 -> 65;
            case 159 -> 38;
            case 160 -> 94;
            case 161 -> 91;
            case 162 -> 113;
            case 163 -> 129;
            case 164 -> 72;
            case 165 -> 59;
            case 166 -> 148;
            case 167 -> 219;
            case 168 -> 228;
            case 169 -> 116;
            case 170 -> 140;
            case 171 -> 41;
            case 172 -> 102;
            case 173 -> 159;
            case 174 -> 96;
            case 175 -> 244;
            case 176 -> 114;
            case 177 -> 23;
            case 178 -> 39;
            case 179 -> 169;
            case 180 -> 55;
            case 181 -> 195;
            case 182 -> 119;
            case 183 -> 37;
            case 184 -> 128;
            case 185 -> 53;
            case 186 -> 18;
            case 187 -> 190;
            case 188 -> 124;
            case 189 -> 1;
            case 190 -> 52;
            case 191 -> 133;
            case 192 -> 120;
            case 193 -> 36;
            case 194 -> 40;
            case 195 -> 88;
            case 196 -> 147;
            case 197 -> 197;
            case 198 -> 181;
            case 199 -> 73;
            case 200 -> 205;
            case 201 -> 138;
            case 202 -> 28;
            case 203 -> 74;
            case 204 -> 234;
            case 205 -> 236;
            case 206 -> 33;
            case 207 -> 160;
            case 208 -> 255;
            case 209 -> 238;
            case 210 -> 151;
            case 211 -> 152;
            case 212 -> 170;
            case 213 -> 90;
            case 214 -> 177;
            case 215 -> 135;
            case 216 -> 100;
            case 217 -> 150;
            case 218 -> 56;
            case 219 -> 131;
            case 220 -> 185;
            case 221 -> 158;
            case 222 -> 5;
            case 223 -> 176;
            case 224 -> 95;
            case 225 -> 57;
            case 226 -> 12;
            case 227 -> 146;
            case 228 -> 193;
            case 229 -> 240;
            case 230 -> 21;
            case 231 -> 67;
            case 232 -> 191;
            case 233 -> 108;
            case 234 -> 87;
            case 235 -> 235;
            case 236 -> 20;
            case 237 -> 149;
            case 238 -> 246;
            case 239 -> 210;
            case 240 -> 8;
            case 241 -> 196;
            case 242 -> 14;
            case 243 -> 126;
            case 244 -> 154;
            case 245 -> 248;
            case 246 -> 155;
            case 247 -> 223;
            case 248 -> 192;
            case 249 -> 77;
            case 250 -> 139;
            case 251 -> 110;
            case 252 -> 45;
            case 253 -> 30;
            case 254 -> 69;
            default -> 163;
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

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 27154) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static void f() {
      m[0] = "\u001cW\u000fi#6\u0012^Ha$-__\u0005 \"\u0013\u0014XhM3jAY\u0018`<\u0010\u0000PUq\u0018a\u0000JRT\u0012\u0014<\n\u0010~\u00180Db`2\u001a\u001b?\u0003wMx-)\u0005\u00181r6 XES\u0001?:hS|\"\u001a=v@Ur3>\u000bqf\u001e*5jyF\u007f\u001e\u0002xFp\u00065CUjf\b\u001a\u001fTVH\f";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "`VF9x n_\u00011\u007f;#^Lps?5]>8^w\u007f]$\u0016(\u001c;]\u0010\u001e!\u001dhJ_0A\u001fgT;dZ\rBF.\u001b!\u0015z~\u001d\u001bD7^B]\r`\u0018ZQ]\u0011\u007f-yb.\u0015v\u0004:\\\u0001c~\u0007~R\u0001ma\u0018g\u000b\u0002c~\u000eEW\u001e\"i\u007fXd\u0002\u0005}\ryV\u00042[";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "X\u0000+\u001cC\u0007V\tl\u0014D\u001c\u001b\b!U@ZS]s\u0004\u001b\tB\fQ6a\u000fcUA;k/\u0005*|%P\u001ab=o=C\r\u0004\u001ca4|0t w\u001b\u0013*c\r58f.C(3=d\u0012\fRW0_\tB W7\u001c\u0002\u007f\nU6C\u001el\u0000f\u001aNYt\u0000t\u0006s\u001ce\u001ff7\u0019!\u0002.kAa";
      m[6] = "\u0001v;<WY\ny*s*A\u0019~#:";
      m[7] = "s8fm\rNs8q1\u0001Aisq/\u0001Tn\u0002%wV";
      m[8] = "u\u00186$\u0007[p\r=$\f@|\u001d\u007fM'jM";
      m[9] = long.class;
      n[9] = "java/lang/Long";
      m[10] = "Zy/LGYZy8\u0010KV@28\u000eKCGChS\u001a";
      m[11] = "P;\u0012x/\u0015P;\u0005$#\u001aJp\u0005:#\u000fM\u0001WfvM";
      m[12] = "jpE9\u0007sc~FpD}|k@{\u0003~'XIz\u000fL{pN~\u0006y";
      m[13] = "QIo3\u000f(QIxo\u0003'K\u0002xq\u00032Ls($Tw";
      m[14] = "*KTQcQ*KC\ro^0\u0000C\u0013oK7q\u0011M7\u000f";
      m[15] = "am\u0016Hp%am\u0001\u0014|*{&\u0001\n|?|WSP({";
      m[16] = "\u00026;)d\u0002\f?|!c\u0019A>1``\n\u0005dy\u000bJ\u0007\r=E/j(\"2w\u0005h\u0001''D\fe\u0001!\u0000^)9\u001f-dp4]\u0002\b9S\"`\u0005\f\u0017F58)\u0000;#\u0012^TW\u0017{\u00175\u0007\u0018\u0007`sk\\VbQ+DY\u001aeg e\u001e\u001c+d<Y\u000b\u001a\u0011[5U\u0014&0|\u00028";
      m[17] = ";\u0019\u0012GU\u00140\u0016\u0003\b4\u001a;\u001d\u0007R";
      m[18] = ")bWD<t'k\u0010L;ojj]\rev\u0007P/]%r,RLn\u0006K.2\u001eP9A\u001d6Ms\u0018a}q\u0017@\u001b|uBN_\u0002}\u0002MLG<O\u0010wAYmq6u\rNaVw]Aj$K\u0016_:k?}7o/{4w\tw\u0000g3p0]5{\u0001P\rl*[;V\u0017r1o=";
      m[19] = ";#bD\u0015x5*%L\u0012cx+h\r4un\u0011|x?'<,\u007f\u001eHd:\r\u0005F\u0018B\u001c\u0017zP9y\u00172uc+Co\u0001\u0003\u0019DT\u001d\u0001-|/z\u001e\u0011\u000f[>.\u001d+6^H|=)\n|+o./\u001eX\u000eD\u001c'\u000fD(Y\u000e\u007f\u0006eK@\u001e\u0007\u001f@/%%qy\u001d+N\u0007#.F\u0004";
      m[20] = ">\u000fq^g\u00105\u0000`\u0011\u000b\u0013;\u0002b^'";
      m[21] = "G\u007f6lA5IvqdF.\u0004w<%r5_sMGC\"\u001bb`gX\u0018ilMV`ne~@c\u001b+P+.nO>~W\\eEi\u001epJed\u0015BhzU{\"p@ldI\u001ezo)IPl\u001c@MtR?nkSCo HNHyahd[{sE \u001cSUGy-{nyFe";
      m[22] = "@np@\u0004\rNg7H\u0003\u0016\u0003fz\t\f3xy0e\n3\u0019[k@8\fEc\u0007J\u001a\u0010hy\u001bw$\u0014e2\u001aa\u00045\u001dY,x\u0004Q[@hW\u000b4\u001eA\u000e\u001f/\u0007\u0019Xnw%$B\\mh\u0006.xB:J,#\u007f~.\u001b:\nDE/^?-L9<Y\u00006H3&\\Y\u0013E?/e\u0000";
      m[23] = "q\u0016\u0001\u0001upq\u0016\u0016]y\u007fk]\u0016Cyjl,D\u0019.(";
      m[24] = "a~2`}Da~%<qK{5%\"q^|Dwy)\u001f";
      m[25] = "\u007fwM1*E\u007fwZm&Je<Zs&_bM\b-q\u0014";
      m[26] = "52\u0018Q,#52\u000f\r ,/y\u000f\u0013 9(\b^Kr";
      m[27] = "z=VA/oz=A\u001d#``vA\u0003#ug\u0007\u0014\\t";
      m[28] = "W\u0018a$#zW\u0018vx/uMSvf/`J\"$8x*";
      m[29] = "\u0016[e1]=K\u001dj5c?\u0016Y\u0018t\n;\u001d%np]}\u0000[7e\b?{[,s\u0011(F\u001b?nc}\u001b[1k^x\u000b[,\u000e";
      m[30] = "n\f>SV*>\u001cc\\)0>\u0010aWE\u0002hU<\f\u0019U<R0UY57\t~H)";
      m[31] = "\u007fw!&14s3r\u00183'2p' \u0013Etd'g:j`Va$5QUJ\u007f|\u0004YFmHU00bW%{8zpXg\\&nYkET\u00154Wy]|\nwPr@%i:{U'\"&;ZJkf\u0011@ZrBu)Hob!@\u001cwA0gS:gaD$_;M!S\u0019f.vle$&=k\u001ewae$g#7rxV2~w|}k7nwa\u0018";
      m[32] = "O\nI+O\r\u001f\u001a\u0014$0\u0017\u001f\u0016\u0016/\\%LSLx0H\fTO3N\u0011\u0019\u0001\rH";
      m[33] = "x'/\u0015Kd/qoR/:8ecU^0Y\u0019*r^\u0010hrOLV\u0000/ywHJ $\u0015ZWF&-\u0003|Ih.P\u0000*J\u0011\u000f]#oxn8y\u0002*n\u0015\u000f$6L\u0018K3z\u0018j\u0010Mav6~\u0012s=n *l\u007f2+6Lzk\u0012Y cQTar\u0002)x\u001f\u0000%\u0007!(Q'i;}\u0015\u00114tIoPR-xt/CO_.7/\u0011T!w\"zS/ft7tM\u0012cd7i(";
      m[34] = "6\u001dw\u0019lq;CaT\nxj\u0007{NfJ>D$\u00190\u001dn\u0012k\u0018kc<\u0018r\u0013\n";
      m[35] = "K{[&I/\u001bk\u0006)65\u001bg\u0004\"Z\u0007O*Y~\u0006P\u0017u\u001b\u007fXa\u0010y\u001a+6";
      m[36] = "(\u007f=u@\r$;nKB\u001ee_C\u0016W|%dY(Vi&J8v|o,1L6j\u000erNf,v^5fH'yy\u0018S51um\u0014S@\"\u001aw(:` |u5~=\"y\u000e9aH;\\s-pW%JW\u0018@b;I^\"=y$Gp6@B&\u0018w\u0004_;\rIn\u0006^\u0005+\u001c\n4pyvC]$\u0001{3Z@%<; G27yx9K\u000fwjeK";
      m[37] = "Y\u0013H,V=\u0006E\u001dg2\\GD\u0019^H@M%\u0019-CmF%\u0002S^f{\u0012+!\u000eH^\u0005\u0001s|SY4!rnHP%\fdu<j\u0019\u000f-L6J\u0012\u001dzVRK\u000f\u000bg|jx9\u0016|\r2\f#(UJfg\u0007\u0018M\u0003As#,ns0J\u0002\t^MQJ=.W\f~kF\u0017\u001cXp[\u0013C'Xs[Gs%RrR\u001aN BrO\u007f";
      m[38] = "Y\u0003~=\u001dtUG-\u0003\u001fg\u0014 ~< 1\u0002\u001a(a  ] \u000f=#+`\u000f\u0016x\u001e\u001b~:\b~\u00144D8'L8\u0004\b!\u0014h\u001a\nv//\\\n/\u0003\u001d\u0003c=qi/<x30~4\u0018B\u0013\u0011s\u0014 |+\u0014E\u001c\u0000R\u0015\u0014TC;N\u0007t\u0006;*~:,z19H\u001eqx\u001eFcAsE\f:>\u001e$U}8{\u00079T@xh\u001aKF\u0005;q\u0016v\u0006\u0016&\u0003";
      m[39] = "\u0012G,\u00048\u0001\nN-\u0011U\u0016\u0016_q\u001d9$D\u0018*FUC\u0000Z}@4N\u0003Ejz";
      m[40] = "\u0000\u001b:n5\u0006\u000bA.mU\u0003\u0017W(e\u000e*w\u0000$f9WU\u0003,Co-a\u0014\u0001B:\fw\u0000rC\u0019;p\u001b\f[%ZFG{n\u0014\u0016f\";h\u0015(qD;=\bZ\n)\u001b{\u0015\tG\u00153Xd\\B\u001a2P\u00149i\u00070g'Zb8\u001eE:Yc\u000b}D\u001e*`\u001e9i46e\u0005\u0004\u0002i\u001fR\u0016sh6\u001c\u000b\u001dB|-\u001bI\u0017\u007f<>\u0006;B\"|0\u0003\u0006G2|-f";
      m[41] = "M\u0010C>\t<N\u0012X7f8\r\u0001U6;\u0010\u0018\u0010{\b_\u0000\u0010r^\"\u0002%hA^\f]9\u001e\u0015@7\u0005:\\ij 8\"q\u001cI\b\u001a\"Jfh\u0002+mpCz$(\u0010GDb=_esrD\n\u001cdqmo\u0013(\"jkz(\u000f7Ok}\r[\rb\u001do\u00116mgSG#\u001d2~`KO\u0018%\\_IrX6A-\u001f1XdZSF$\r&!";
      m[42] = "a~\u0013Lq\u00106(S\u000b\u0015N!<A3OkiO\u00171Vpkoq\u0013.wHmP0{VM]\u0014?wH1-Q*[\u0011UBC:HJ0SM\rEA@]|1kic+o\n^\u00163vw?(ri\u007fN<|H6_WKQO6O_\u0018X[PJP:)p6[r\u0015^\u0016V[vqkSpbAL+@m\u0010\u0014\u0011kNh-\u0011\u0001kS\r";
      m[43] = "\u001d5\u0018\u0005c\f\u0011qK;a\u001fPsKqIk?\u000fy\u0005mYG&\u001bdin\u0012\u0012ZFMV8\u0012F\u0000xu-(o@mV=\u0014{}cS7{\u001eD~p\u0001\u001bJJ`B\u0012:p\u0007>}\u001f\u0016~A|u2t\u007fJ~OA\u0019_y\u007fzCvM\u00038h\u0012&Q^^RA;JF4\\\u0016\n E|N\u000e'\u001d\u0005oS|5XFv_AuK[\u0004\n\u001c5E^9\u000f\f5X;";
      m[44] = "(l 3p\u001f#7n.\u0000\u001a*.q1l(ym,m:\u007f9*l$lBy9qV";
      m[45] = "dO\"Dp9`\u000f)\u001f\u0013$r\u001a\u0000d\"\u0000:J\u0018N-#7h\u0017xo~4\u000f\u000bqY\"=szAt\u001d2T\u001bju\u001c,H'd//3\u000f\u0005A~:\u0012\u00079}+8\u000en{^w0\u0006\u000b%r}>1p\u0000CU;\u0015f\u0004ER cQ\u001aLK\u0004%P\u001dDy\u007f\u001eD\u000fYm\u0007\u001bD\u001e#m9#D)\u001e-*>6\u007f]-x%H&Hx:^";
      m[46] = ">&%CW\u00015|1@7\u0004)j\flV\u0003|%\u0004kn/a\u0004\"`n\u001bN\u001e\u001cA\r\u0018L+0mOYA'\u000f\u0011k/^{1tX3f\u001bfJlYJ':No%\\48\u0017\u0007\u000eo(&cn\u001fo-\u001bbx0\\w0hn+=,\u0012k]\u0002f b\u0014FXK|-TN\u001ff\u000b!/\u000b\u0018l+lET\u001b5 ]QO\u001cw*`\u0011\\\u0001\u0005|#\u0011\u000e\u001a{%6DLa";
      m[47] = "\u0017\u0015\u001a+ \u0014\u0013[Kg\u0018\u0002MGTXu\u0011lNVlu'TUWp~m\u0017TJ{#\u000e\u0014HD~\u0018\u0013QTY{%SBI+i`\u0010[E\u0016)s\r)";
      m[48] = "b\u0015\u0014\u0002&ze\u0002\u0011\u0013J 0\u0000\u0013\n&\u0012gFM]qEb\u0005\b\u00132.2G\r\u0011J";
      m[49] = "\u0003>T?e~\u000fz\u0007\u0001gmN!4HS{\u0018{\u0005Bx\u0003&- ;=\u001d#p0MS'-\t\r9Rp3q\u0011s\u007f3/,\\_>\u0001/p\u0002KR(#\u0019\u0015Dc\r\u001b{%?`\u0005(\t\u0003~A~\\\u0010V]b\u0003#-T@B\u0001\u001d#V\u007fI\u001e \u0007]lO \u0004'49n\u000e0\u0006la9y\u001f1\u0010<f.\u000f@\u0012y\u007f3\u000e}RjbA\u0002!\u0001:a1\u001a\u007f\u0006m\u0002";
      m[50] = "wt\u001e]nTzw\u0001JTZ*s!X1XG3\u001eX9\u0004-l\u001d\u000125";
      m[51] = "\u0019=1\u001d \u0002\u0012g%\u001e@\u0007\u000eq\fNqR\u0013\u001c\u0010\u001a1Sc7,!|\"x\u0005\";}=\u007f:2\u0017\u001b\u001ff\u0003\u000e \u00128x7\u000b6,\u0002Em\u00104y\u001a\u007f\u001914:\u0000\u001a\u00030\u001e (K\u0005(J\u0011\u000b\u0013;.M:&lm0A>_@,.+:]\u001f6,\u0000:,I3\u000e\u001e$\u0012n?\u0006q|\u001bK0x\u001b#\u0018\u0012;I\u000f8\u001fP1tO+\u0002\"g7Oy\u0019\\>\"\u001a;b";
      m[52] = "'X:5\u0002Ds\u001c40{\u0014 \\[6\u001f\u0006  o#\u0017\u0017}\u001bo \u0017CM";
      m[53] = "!u\u001a+\u0015D~#O`q+~h\u0011jI\u0007\rx`&;D\b~Sg\u0017H,rkU7\u001c5Wa!\u000b26eD_\u0016+\u000f!D\"\u0012J%D\u001a!L14v][5\u0019prLy('/y~Y@\u0012\u000erf'\u0003\f\u007frj`#6\tukx >\u0013K\u0018|\u00152\u001ddmi\u000bM-\"s\u001bO\b.u\u001axL\u0014 p!e\t\b=u\u001c%\u001a\u0015O";
      m[54] = "#2IbWMspL`/Cq7R{Cq w\u0003$/\u0018a*^'L\u001b}$[\u001c";
      m[55] = "\u001b\u0016s\u001eFE\u0007\u0013g\u0017}\u0019\u0017\u0012i\u001c\u0011+@_0J}\u0015\u001eSw\u0016\u000f\r\u0017Rb{\u001d\u001d\u0017Uj\u000b\u0005C\u0010\u0002\t\u0019\u001b@\u0003\b7DF\u0019\u0006n";
      m[56] = "]hL%l}Ro\u0001'\u0006lWn\u0017uo`n`\u0017ek\u0006\nwM!}xSb\u0018c\u0006";
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'X' && var6 != 242 && var6 != 'A' && var6 != 240) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 239) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'x') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'X') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 242) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'A') {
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
            "me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
               var10 = v(1200019232295828L);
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
               case 0 -> 5;
               case 1 -> 16;
               case 2 -> 24;
               case 3 -> 55;
               case 4 -> 46;
               case 5 -> 18;
               case 6 -> 59;
               case 7 -> 7;
               case 8 -> 14;
               case 9 -> 21;
               case 10 -> 49;
               case 11 -> 12;
               case 12 -> 27;
               case 13 -> 9;
               case 14 -> 39;
               case 15 -> 52;
               case 16 -> 28;
               case 17 -> 57;
               case 18 -> 42;
               case 19 -> 47;
               case 20 -> 29;
               case 21 -> 23;
               case 22 -> 44;
               case 23 -> 1;
               case 24 -> 53;
               case 25 -> 31;
               case 26 -> 36;
               case 27 -> 0;
               case 28 -> 13;
               case 29 -> 8;
               case 30 -> 41;
               case 31 -> 30;
               case 32 -> 35;
               case 33 -> 22;
               case 34 -> 54;
               case 35 -> 62;
               case 36 -> 37;
               case 37 -> 60;
               case 38 -> 26;
               case 39 -> 56;
               case 40 -> 11;
               case 41 -> 17;
               case 42 -> 15;
               case 43 -> 51;
               case 44 -> 4;
               case 45 -> 50;
               case 46 -> 2;
               case 47 -> 38;
               case 48 -> 3;
               case 49 -> 33;
               case 50 -> 45;
               case 51 -> 19;
               case 52 -> 48;
               case 53 -> 32;
               case 54 -> 61;
               case 55 -> 58;
               case 56 -> 6;
               case 57 -> 10;
               case 58 -> 20;
               case 59 -> 43;
               case 60 -> 63;
               case 61 -> 40;
               case 62 -> 34;
               default -> 25;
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

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(int var1, int var2, boolean var3) {
      try {
         if (var3) {
            f<"x">(
               var2,
               (
                        (int)(
                              c(15178, 8365898516297830751L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(29002, 6870068446202754394L)
                                 )
                           )
                           & b(29002, 6870068446202754394L)
                     )
                     << b(5032, 7629817220048263082L)
                  | (int)(
                        (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(5032, 7629817220048263082L)
                                 & b(29002, 6870068446202754394L)
                           )
                           - c(15393, 1651061792317822519L)
                     )
                     & b(29002, 6870068446202754394L),
               2214982170348605L
            );
            return;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      f<"x">(
         var1,
         (
               ~(
                     (
                           (b(13845, 8724207755309330945L) & b(29002, 6870068446202754394L)) << b(5032, 7629817220048263082L)
                              | b(22695, 2912434756529478799L) >>> b(5032, 7629817220048263082L) & b(29002, 6870068446202754394L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(29002, 6870068446202754394L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(5032, 7629817220048263082L)
                     & b(29002, 6870068446202754394L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & b(29002, 6870068446202754394L)
            ),
         3070134823538767L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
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
      // 000: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 006: ifnull 00e
      // 009: return
      // 00a: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 00d: athrow
      // 00e: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 011: ldc2_w 3404650485661320
      // 014: invokedynamic ï (Ljava/lang/Object;J)Lnet/minecraft/client/util/Window; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: ldc2_w 3853532566787506
      // 01c: invokedynamic ï (Ljava/lang/Object;J)J bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: sipush 11248
      // 024: ldc2_w 5610623065912455129
      // 027: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 02a: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02d: sipush 2434
      // 030: ldc2_w 7001250363756776861
      // 033: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 036: iand
      // 037: ixor
      // 038: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03b: sipush 7557
      // 03e: ldc2_w 6926260269356063127
      // 041: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 044: ishr
      // 045: sipush 29002
      // 048: ldc2_w 6870068446202754394
      // 04b: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 04e: iand
      // 04f: isub
      // 050: ldc2_w 3343865933810539
      // 053: invokedynamic x (JIJ)I bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 1
      // 059: if_icmpne 3ae
      // 05c: aload 0
      // 05d: getfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$h4FtN9hA7osOoqlofpE6rtrls7fleArpsKuEW6WSU2HCBfShJ5jJS604ld4QAJpumuXMFRFqoFTRzBVivfsnWviO7DrJfZqfJ Z
      // 060: ifne 3ae
      // 063: goto 06a
      // 066: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 069: athrow
      // 06a: aload 0
      // 06b: bipush 1
      // 06c: putfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$h4FtN9hA7osOoqlofpE6rtrls7fleArpsKuEW6WSU2HCBfShJ5jJS604ld4QAJpumuXMFRFqoFTRzBVivfsnWviO7DrJfZqfJ Z
      // 06f: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 072: getfield net/minecraft/client/MinecraftClient.field_1765 Lnet/minecraft/util/hit/HitResult;
      // 075: astore 2
      // 076: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 079: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 07c: ldc2_w 2261247178713106
      // 07f: invokedynamic ï (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifne 13f
      // 087: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$XVqgonUUSZUaVPdHHozZUwy01FMNcxScXReggoxj96oiwvePBQ5hFYdYiPVcVOEXDtWkk31IfzpSlifubOFadLNidPiVqYINO Lme/mioclient/m$$bp8nVlO8rnLB9S6nxJ0Rey7dPPjgS0KBOuFO0ZwMuOUxSq5YqWWb5EnbtQFAgK7oi7oHsai9pWj8j7oAHdvvx0UWjQlBtelfJ;
      // 08a: sipush 16102
      // 08d: ldc2_w 883546583195499233
      // 090: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 093: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 096: sipush 29002
      // 099: ldc2_w 6870068446202754394
      // 09c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 09f: iand
      // 0a0: isub
      // 0a1: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a4: sipush 5032
      // 0a7: ldc2_w 7629817220048263082
      // 0aa: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 0ad: iushr
      // 0ae: sipush 29002
      // 0b1: ldc2_w 6870068446202754394
      // 0b4: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 0b7: iand
      // 0b8: iadd
      // 0b9: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bc: ixor
      // 0bd: ldc2_w 3210221188193640
      // 0c0: invokedynamic ï (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifne 13f
      // 0c8: goto 0cf
      // 0cb: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ce: athrow
      // 0cf: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.elytrafly Lme/mioclient/m$$0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
      // 0d2: sipush 19997
      // 0d5: ldc2_w 6755554432061318153
      // 0d8: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 0db: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0de: sipush 29002
      // 0e1: ldc2_w 6870068446202754394
      // 0e4: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 0e7: iand
      // 0e8: i2l
      // 0e9: lsub
      // 0ea: l2i
      // 0eb: sipush 29002
      // 0ee: ldc2_w 6870068446202754394
      // 0f1: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 0f4: iand
      // 0f5: sipush 5032
      // 0f8: ldc2_w 7629817220048263082
      // 0fb: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 0fe: ishl
      // 0ff: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 102: sipush 5032
      // 105: ldc2_w 7629817220048263082
      // 108: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 10b: iushr
      // 10c: sipush 29002
      // 10f: ldc2_w 6870068446202754394
      // 112: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 115: iand
      // 116: i2l
      // 117: sipush 23054
      // 11a: ldc2_w 2750627721210245150
      // 11d: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 120: lsub
      // 121: l2i
      // 122: sipush 29002
      // 125: ldc2_w 6870068446202754394
      // 128: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 12b: iand
      // 12c: ior
      // 12d: ldc2_w 2931764443662713
      // 130: invokedynamic ï (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ifeq 147
      // 138: goto 13f
      // 13b: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13e: athrow
      // 13f: bipush 1
      // 140: goto 148
      // 143: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 146: athrow
      // 147: bipush 0
      // 148: istore 3
      // 149: iload 3
      // 14a: ifeq 1bf
      // 14d: aload 0
      // 14e: getfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$zRYrE2qwqnxbULgRc9iPNnHY1kHnRhB4zrbv9JXfdjMDVHLMBTbUsUj51yvUTZ4HPmgOLFskHRYMk1QPwkKLAHKxj3esV91Cr Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 151: ldc2_w 3697225481404545
      // 154: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: checkcast java/lang/Boolean
      // 15c: ldc2_w 3991368152583450
      // 15f: invokedynamic ï (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ifeq 1bf
      // 167: goto 16e
      // 16a: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 16d: athrow
      // 16e: aload 0
      // 16f: sipush 27576
      // 172: ldc2_w 8570987105247752105
      // 175: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 178: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17b: ixor
      // 17c: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17f: sipush 8414
      // 182: ldc2_w 62717727552709842
      // 185: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 188: iand
      // 189: iushr
      // 18a: sipush 32680
      // 18d: ldc2_w 1912361068379831222
      // 190: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 193: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 196: ixor
      // 197: sipush 27236
      // 19a: ldc2_w 3311381257233526373
      // 19d: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 1a0: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a3: sipush 22437
      // 1a6: ldc2_w 989713356429972390
      // 1a9: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 1ac: iand
      // 1ad: isub
      // 1ae: ishl
      // 1af: ior
      // 1b0: ldc2_w 3005810230372438
      // 1b3: invokedynamic ï (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: goto 3ab
      // 1bb: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1be: athrow
      // 1bf: aload 2
      // 1c0: instanceof net/minecraft/util/hit/EntityHitResult
      // 1c3: ifeq 3ab
      // 1c6: aload 2
      // 1c7: checkcast net/minecraft/util/hit/EntityHitResult
      // 1ca: astore 4
      // 1cc: aload 4
      // 1ce: ldc2_w 2437549168265380
      // 1d1: invokedynamic ï (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: astore 6
      // 1d8: aload 6
      // 1da: instanceof net/minecraft/entity/player/PlayerEntity
      // 1dd: ifeq 3ab
      // 1e0: aload 6
      // 1e2: checkcast net/minecraft/entity/player/PlayerEntity
      // 1e5: astore 5
      // 1e7: aload 0
      // 1e8: getfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$AWRF3EwMS6XK4TIUlZ8Cbmxk89f5rsFAetTHKSqRVZJyHFPF7MvdOB7Sd0a7Dv6YmWbkQM2fmw3Ta8eUDwvBJpxGd0QegstnK Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1eb: ldc2_w 3697225481404545
      // 1ee: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: checkcast java/lang/Boolean
      // 1f6: ldc2_w 3991368152583450
      // 1f9: invokedynamic ï (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ifeq 3ab
      // 201: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 204: aload 5
      // 206: ldc2_w 2748447880736894
      // 209: invokedynamic ï (Ljava/lang/Object;J)Lcom/mojang/authlib/GameProfile; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ldc2_w 3549481047706229
      // 211: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: sipush 9365
      // 219: ldc2_w 188807587760590470
      // 21c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 21f: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 222: sipush 29002
      // 225: ldc2_w 6870068446202754394
      // 228: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 22b: iand
      // 22c: i2l
      // 22d: lsub
      // 22e: l2i
      // 22f: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 232: sipush 5032
      // 235: ldc2_w 7629817220048263082
      // 238: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 23b: iushr
      // 23c: sipush 29002
      // 23f: ldc2_w 6870068446202754394
      // 242: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 245: iand
      // 246: sipush 29002
      // 249: ldc2_w 6870068446202754394
      // 24c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 24f: iand
      // 250: ixor
      // 251: sipush 5032
      // 254: ldc2_w 7629817220048263082
      // 257: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 25a: ishl
      // 25b: sipush 15744
      // 25e: ldc2_w 3822806817988007834
      // 261: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 264: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 267: sipush 5032
      // 26a: ldc2_w 7629817220048263082
      // 26d: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 270: iushr
      // 271: sipush 29002
      // 274: ldc2_w 6870068446202754394
      // 277: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 27a: iand
      // 27b: i2l
      // 27c: lsub
      // 27d: l2i
      // 27e: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 281: sipush 29002
      // 284: ldc2_w 6870068446202754394
      // 287: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 28a: iand
      // 28b: sipush 29002
      // 28e: ldc2_w 6870068446202754394
      // 291: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 294: iand
      // 295: ixor
      // 296: ior
      // 297: ldc2_w 3609492095400986
      // 29a: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ifeq 351
      // 2a2: goto 2a9
      // 2a5: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a8: athrow
      // 2a9: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 2ac: aload 5
      // 2ae: ldc2_w 2748447880736894
      // 2b1: invokedynamic ï (Ljava/lang/Object;J)Lcom/mojang/authlib/GameProfile; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: ldc2_w 3549481047706229
      // 2b9: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: sipush 27441
      // 2c1: ldc2_w 8975506649348243750
      // 2c4: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 2c7: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ca: sipush 5032
      // 2cd: ldc2_w 7629817220048263082
      // 2d0: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 2d3: iushr
      // 2d4: sipush 29002
      // 2d7: ldc2_w 6870068446202754394
      // 2da: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 2dd: iand
      // 2de: i2l
      // 2df: lsub
      // 2e0: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e3: sipush 29002
      // 2e6: ldc2_w 6870068446202754394
      // 2e9: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 2ec: iand
      // 2ed: i2l
      // 2ee: lsub
      // 2ef: l2i
      // 2f0: sipush 29002
      // 2f3: ldc2_w 6870068446202754394
      // 2f6: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 2f9: iand
      // 2fa: sipush 5032
      // 2fd: ldc2_w 7629817220048263082
      // 300: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 303: ishl
      // 304: sipush 13752
      // 307: ldc2_w 4278259789756129194
      // 30a: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.c (IJ)J
      // 30d: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 310: sipush 5032
      // 313: ldc2_w 7629817220048263082
      // 316: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 319: iushr
      // 31a: sipush 29002
      // 31d: ldc2_w 6870068446202754394
      // 320: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 323: iand
      // 324: i2l
      // 325: lsub
      // 326: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 329: sipush 29002
      // 32c: ldc2_w 6870068446202754394
      // 32f: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 332: iand
      // 333: i2l
      // 334: ladd
      // 335: l2i
      // 336: sipush 29002
      // 339: ldc2_w 6870068446202754394
      // 33c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 33f: iand
      // 340: ior
      // 341: ldc2_w 3281929945065336
      // 344: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: pop
      // 34a: goto 3ab
      // 34d: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 350: athrow
      // 351: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 354: aload 5
      // 356: ldc2_w 2748447880736894
      // 359: invokedynamic ï (Ljava/lang/Object;J)Lcom/mojang/authlib/GameProfile; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: ldc2_w 3549481047706229
      // 361: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: sipush 17329
      // 369: ldc2_w 7872997888996919221
      // 36c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 36f: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 372: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 375: bipush 1
      // 376: ishl
      // 377: ixor
      // 378: ixor
      // 379: bipush 3
      // 37a: iushr
      // 37b: sipush 11189
      // 37e: ldc2_w 1327414601920884649
      // 381: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 384: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 387: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 38a: bipush 1
      // 38b: ishl
      // 38c: ixor
      // 38d: ixor
      // 38e: sipush 18880
      // 391: ldc2_w 8435455012665806294
      // 394: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 397: ishl
      // 398: ior
      // 399: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39c: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39f: bipush 1
      // 3a0: iushr
      // 3a1: ixor
      // 3a2: ixor
      // 3a3: ldc2_w 2862176128648991
      // 3a6: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: goto 471
      // 3ae: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3b1: ldc2_w 3404650485661320
      // 3b4: invokedynamic ï (Ljava/lang/Object;J)Lnet/minecraft/client/util/Window; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: ldc2_w 3853532566787506
      // 3bc: invokedynamic ï (Ljava/lang/Object;J)J bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: sipush 5301
      // 3c4: ldc2_w 4514540192390811839
      // 3c7: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 3ca: sipush 19308
      // 3cd: ldc2_w 70921639846760315
      // 3d0: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 3d3: iushr
      // 3d4: sipush 26837
      // 3d7: ldc2_w 7066320352574631161
      // 3da: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 3dd: sipush 13426
      // 3e0: ldc2_w 7688117445545111666
      // 3e3: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 3e6: ishl
      // 3e7: ior
      // 3e8: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3eb: bipush 3
      // 3ec: ishl
      // 3ed: ixor
      // 3ee: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3f1: sipush 29002
      // 3f4: ldc2_w 6870068446202754394
      // 3f7: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 3fa: iand
      // 3fb: isub
      // 3fc: sipush 17135
      // 3ff: ldc2_w 8459103428292789956
      // 402: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 405: iushr
      // 406: sipush 26837
      // 409: ldc2_w 7066320352574631161
      // 40c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 40f: sipush 19308
      // 412: ldc2_w 70921639846760315
      // 415: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 418: iushr
      // 419: sipush 26837
      // 41c: ldc2_w 7066320352574631161
      // 41f: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 422: sipush 7131
      // 425: ldc2_w 526911216342343624
      // 428: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 42b: ishl
      // 42c: ior
      // 42d: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 430: bipush 3
      // 431: ishl
      // 432: ixor
      // 433: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 436: sipush 29002
      // 439: ldc2_w 6870068446202754394
      // 43c: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 43f: iand
      // 440: isub
      // 441: sipush 2830
      // 444: ldc2_w 5945642638473924359
      // 447: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 44a: ishl
      // 44b: ior
      // 44c: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 44f: sipush 8132
      // 452: ldc2_w 1063248039004249025
      // 455: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 458: iushr
      // 459: ixor
      // 45a: ldc2_w 3343865933810539
      // 45d: invokedynamic x (JIJ)I bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: ifne 471
      // 465: aload 0
      // 466: bipush 0
      // 467: putfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$h4FtN9hA7osOoqlofpE6rtrls7fleArpsKuEW6WSU2HCBfShJ5jJS604ld4QAJpumuXMFRFqoFTRzBVivfsnWviO7DrJfZqfJ Z
      // 46a: goto 471
      // 46d: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 470: athrow
      // 471: return
   }

   public void m$$dJRHlW2HKSnwTj3TMuuIfuHE1Fjk45tSF2PZfCUi5KhtXbEEYHvJf3JsC56nRF5QlgkEak3Gr2Ll3WzaExURuC4S3CWlC5SCS(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic net/minecraft/item/Items.field_8639 Lnet/minecraft/item/Item;
      // 003: sipush 31437
      // 006: ldc2_w 9102179631172878022
      // 009: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 00c: iload 1
      // 00d: bipush 4
      // 00e: iushr
      // 00f: ixor
      // 010: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 013: bipush -1
      // 014: ixor
      // 015: bipush 2
      // 016: ishl
      // 017: isub
      // 018: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01b: iload 1
      // 01c: iand
      // 01d: ixor
      // 01e: ldc2_w 3514341425534055
      // 021: invokedynamic x (Ljava/lang/Object;IJ)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 2
      // 027: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 02a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 02d: ldc2_w 2158715844286572
      // 030: invokedynamic ï (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w 3156449653540992
      // 038: invokedynamic ï (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: istore 3
      // 03e: getstatic net/minecraft/item/Items.field_8639 Lnet/minecraft/item/Item;
      // 041: sipush 28435
      // 044: ldc2_w 3471178480379259656
      // 047: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 04a: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 04d: bipush 1
      // 04e: ishl
      // 04f: ixor
      // 050: iload 1
      // 051: iadd
      // 052: sipush 25261
      // 055: ldc2_w 2233590103499138723
      // 058: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 05b: iushr
      // 05c: sipush 2124
      // 05f: ldc2_w 4944268019279760451
      // 062: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 065: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 068: bipush 1
      // 069: ishl
      // 06a: ixor
      // 06b: iload 1
      // 06c: iadd
      // 06d: sipush 23093
      // 070: ldc2_w 8326156513619336744
      // 073: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 076: ishl
      // 077: ior
      // 078: iload 1
      // 079: bipush 4
      // 07a: iushr
      // 07b: ixor
      // 07c: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07f: isub
      // 080: ldc2_w 2715829890646484
      // 083: invokedynamic x (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: istore 4
      // 08a: getstatic net/minecraft/item/Items.field_8639 Lnet/minecraft/item/Item;
      // 08d: sipush 25615
      // 090: ldc2_w 3906551948452192279
      // 093: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.b (IJ)I
      // 096: iload 1
      // 097: bipush 4
      // 098: iushr
      // 099: ixor
      // 09a: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09d: bipush -1
      // 09e: ixor
      // 09f: bipush 2
      // 0a0: ishl
      // 0a1: isub
      // 0a2: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a5: iload 1
      // 0a6: iand
      // 0a7: ixor
      // 0a8: ldc2_w 2571179813789384
      // 0ab: invokedynamic x (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: istore 5
      // 0b2: aload 2
      // 0b3: ifnull 0d3
      // 0b6: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0b9: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 0bc: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0bf: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0c2: aload 2
      // 0c3: ldc2_w 3928352732139164
      // 0c6: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: pop
      // 0cc: goto 15b
      // 0cf: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d2: athrow
      // 0d3: iload 4
      // 0d5: bipush -1
      // 0d6: if_icmpeq 15b
      // 0d9: iload 5
      // 0db: bipush -1
      // 0dc: if_icmpeq 107
      // 0df: goto 0e6
      // 0e2: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: getfield me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$MfF9gbDDvb5MoLNBgd89gyCojGplLGzAEnSXblujzwlQ3FnAPYWGOLKisPGyR9GOhYkvuERPydGF9LLCW0tGMIA58vgxvRLRU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0ea: ldc2_w 3697225481404545
      // 0ed: invokedynamic ï (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: checkcast java/lang/Boolean
      // 0f5: ldc2_w 3991368152583450
      // 0f8: invokedynamic ï (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ifeq 10f
      // 100: goto 107
      // 103: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 106: athrow
      // 107: bipush 1
      // 108: goto 110
      // 10b: invokestatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10e: athrow
      // 10f: bipush 0
      // 110: istore 6
      // 112: aload 0
      // 113: iload 5
      // 115: iload 4
      // 117: iload 6
      // 119: ldc2_w 2329520104697872
      // 11c: invokedynamic ï (Ljava/lang/Object;IIZJ)V bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 124: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 127: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 12a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 12d: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 130: ldc2_w 3928352732139164
      // 133: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: pop
      // 139: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$yRMPtzjya1iL2ozmlOtES0V5ZElxg0Rr4TB2TD7zWMc6prPfUUn3kTp1dVNKNbW99uB9tfu6La7yZOX4PvUNuy2EW4jK6zCo6 Lme/mioclient/m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69;
      // 13c: getstatic me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 13f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 142: ldc2_w 2512710000325763
      // 145: invokedynamic ï (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: putfield me/mioclient/m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69.m$$UJzsdLflox129pfzN0u7otLFL2fal4YCLnmAQu9TyyOGSycidhDC4WJT8dIYAph7EEZE9bgrj11WLL5Nio4Oz8Fy3tX8vtJLk Lnet/minecraft/util/math/Vec3d;
      // 14d: aload 0
      // 14e: iload 3
      // 14f: iload 4
      // 151: iload 6
      // 153: ldc2_w 2329520104697872
      // 156: invokedynamic ï (Ljava/lang/Object;IIZJ)V bsm=me/mioclient/m$$Hb8W0QC0jj374slKIodUJQ6yEnAt9JWT9GO08CKGaUSmHWCrB9Kmzw4kkoFUWxxiRqrSJaCmTNX9JL7WHASiS2s754WYQebox.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: return
   }

   public static String m$$YT8ueeGoYPYMdiWpNpK2nQVlaYvGcwY8f6FqIAj1hEwLFNHtu7hvI0YShUZ7ZgGeJwMiKQLh3pOAInNzvC1RmEDYWfnyv8G5e(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{67, -49, 43, -111, -104, 15, 27, 44, 125, -83, 24, -79, -126, -93, 10};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
