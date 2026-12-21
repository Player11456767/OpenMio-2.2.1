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
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.util.InvalidIdentifierException;

public class m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Imvx1pjZ9bPWBP2THdIiXjLjje2kDSmNNw2Zkgi8AVpX1cdedTOMpjLoS7sczjGdsLYgfqXEdzKjev37vWyS30dBZNFuuivYU;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$96c9TEm7yZGn4PO19y7whEUrW54IEkUql838YgRlm1PxzQ8yEPjCcrPxZyg9W4br3aNtP3G7aZMLggZi9of6S0ZkxSxczxMix;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$zfkhAwdTnfVrEEb9QO5xAfcjlgAzDT3fd7EK5BTLTEACMZJuAkZwbdeNxa53RzUG4K9KQ55GoWRmTAQu09zp3f1y4ryX9zI45;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$OO7Rz5B9gNGbnD8r0quHMb5hKCfS3MME6m5kNXM59A0xfeTRZDstxDDTVCSv73SoRzrrazZD9lwplGgnq9wy17xQsSwwSC3jH;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$OxLc6Jf45DhUrNSrtz94bbeBUmeN87GYrPGoQUTI3tJRRlqbtE7PhwuSxIFGZat5tKVEd6A6z4SmrZRhQd4EIsvvEjH0kM0gn;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Tev7LtPHdivYKLnbJPmVBJfOr9F8ZAphtnSWYJe9OwLtsWIM5cppuOlDizlcCnDjVR48J39HvDeUMmWnHQK2lztPFJrSYPPa8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$36JI2irQ0yMLEMBJPCnzYRs5GYnwruSOtr3eehsWhCrQoYbhNhXKfh6SslpU7oxnfHiR3NbxhZOojYmZcYc2uC1AaVoAlC34g;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$SANNPz4HgQVHkT3G56kmDXlvfCkrvqWKeeqLaGfWPKgcerL4lzXtAR8WAHpqNJnuslJsbxsOlfgNLgBR4nfcNIoZKA59ZP4Qs;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$0oqqxFuokM3kRRKUL4iqYdRZIX29kFvvhwKW6UZl2tUXLaH7uhmxU2h741mv4NZXKtkly1V8LmezI2k2fE0W5OhTK8v8abw9Q;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[63];
   public static final String[] n = new String[63];

   public m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe() {
      super(
         c(10076, -194),
         c(10077, 6159),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"k">(this, 2476224824679946L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"OmEvMyr5Dpywb2TcroUd",1250433945>())
         .length();
      char var17 = '6';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 85;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 85;
               var10006 = var22;
            } else {
               var42 = 85;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 85;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 104;
                  case 1 -> 109;
                  case 2 -> 96;
                  case 3 -> 37;
                  case 4 -> 56;
                  case 5 -> 113;
                  default -> 34;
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
            long var8 = 6252162767596747030L;
            long[] var14 = new long[11];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"z7G8guYKrHf0521gc0dG",1200227773>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"fwobm3L8xWVUewR8CEOj",679055584>()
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
                           h = new Integer[11];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              3121, 2491865914541411509L
                           );
                           long var0 = 6292919958549619699L;
                           long[] var6 = new long[9];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"MrR6Zk27xw0LN7an9YTm",330666359>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"gdD3EzWrWjKvOreTXMj2",2118442790>()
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
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"k">(
                                             c(21612, 709809838748483397L), 3980535700718729L
                                          );
                                          m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3 = (pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"uFVGoDuXEgy1po1RQxdE",163678263>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"2gCBjPCytToRdhtX1ycZ",1725216341>()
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

                        var13 = (var12 = (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"z9NLQePgbrflOcX1qZbC",1643589886>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2<"vhUZRvHMtUOzRua3T0JF",1555282298>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 142;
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
               var21 = v(571457791399707L);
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
               var21 = v(571457791399707L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 10077) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 184;
            case 1 -> 124;
            case 2 -> 180;
            case 3 -> 209;
            case 4 -> 74;
            case 5 -> 243;
            case 6 -> 175;
            case 7 -> 95;
            case 8 -> 78;
            case 9 -> 79;
            case 10 -> 40;
            case 11 -> 182;
            case 12 -> 16;
            case 13 -> 160;
            case 14 -> 208;
            case 15 -> 60;
            case 16 -> 216;
            case 17 -> 249;
            case 18 -> 52;
            case 19 -> 168;
            case 20 -> 7;
            case 21 -> 140;
            case 22 -> 20;
            case 23 -> 188;
            case 24 -> 181;
            case 25 -> 211;
            case 26 -> 105;
            case 27 -> 152;
            case 28 -> 205;
            case 29 -> 163;
            case 30 -> 236;
            case 31 -> 35;
            case 32 -> 151;
            case 33 -> 75;
            case 34 -> 29;
            case 35 -> 87;
            case 36 -> 36;
            case 37 -> 195;
            case 38 -> 62;
            case 39 -> 100;
            case 40 -> 176;
            case 41 -> 251;
            case 42 -> 94;
            case 43 -> 103;
            case 44 -> 143;
            case 45 -> 51;
            case 46 -> 200;
            case 47 -> 13;
            case 48 -> 4;
            case 49 -> 253;
            case 50 -> 37;
            case 51 -> 45;
            case 52 -> 111;
            case 53 -> 158;
            case 54 -> 238;
            case 55 -> 194;
            case 56 -> 50;
            case 57 -> 232;
            case 58 -> 156;
            case 59 -> 189;
            case 60 -> 117;
            case 61 -> 198;
            case 62 -> 108;
            case 63 -> 39;
            case 64 -> 217;
            case 65 -> 84;
            case 66 -> 157;
            case 67 -> 233;
            case 68 -> 162;
            case 69 -> 23;
            case 70 -> 77;
            case 71 -> 127;
            case 72 -> 179;
            case 73 -> 239;
            case 74 -> 199;
            case 75 -> 132;
            case 76 -> 49;
            case 77 -> 218;
            case 78 -> 203;
            case 79 -> 144;
            case 80 -> 252;
            case 81 -> 70;
            case 82 -> 170;
            case 83 -> 24;
            case 84 -> 31;
            case 85 -> 207;
            case 86 -> 171;
            case 87 -> 21;
            case 88 -> 250;
            case 89 -> 86;
            case 90 -> 125;
            case 91 -> 159;
            case 92 -> 25;
            case 93 -> 121;
            case 94 -> 174;
            case 95 -> 166;
            case 96 -> 214;
            case 97 -> 193;
            case 98 -> 89;
            case 99 -> 109;
            case 100 -> 223;
            case 101 -> 220;
            case 102 -> 2;
            case 103 -> 254;
            case 104 -> 43;
            case 105 -> 69;
            case 106 -> 255;
            case 107 -> 237;
            case 108 -> 133;
            case 109 -> 34;
            case 110 -> 55;
            case 111 -> 130;
            case 112 -> 5;
            case 113 -> 54;
            case 114 -> 46;
            case 115 -> 18;
            case 116 -> 245;
            case 117 -> 177;
            case 118 -> 222;
            case 119 -> 113;
            case 120 -> 167;
            case 121 -> 42;
            case 122 -> 154;
            case 123 -> 9;
            case 124 -> 139;
            case 125 -> 15;
            case 126 -> 212;
            case 127 -> 114;
            case 128 -> 134;
            case 129 -> 57;
            case 130 -> 225;
            case 131 -> 191;
            case 132 -> 230;
            case 133 -> 115;
            case 134 -> 137;
            case 135 -> 56;
            case 136 -> 173;
            case 137 -> 33;
            case 138 -> 10;
            case 139 -> 53;
            case 140 -> 11;
            case 141 -> 141;
            case 142 -> 150;
            case 143 -> 118;
            case 144 -> 27;
            case 145 -> 202;
            case 146 -> 128;
            case 147 -> 67;
            case 148 -> 169;
            case 149 -> 135;
            case 150 -> 71;
            case 151 -> 229;
            case 152 -> 83;
            case 153 -> 58;
            case 154 -> 119;
            case 155 -> 153;
            case 156 -> 142;
            case 157 -> 106;
            case 158 -> 107;
            case 159 -> 85;
            case 160 -> 99;
            case 161 -> 41;
            case 162 -> 183;
            case 163 -> 110;
            case 164 -> 64;
            case 165 -> 196;
            case 166 -> 136;
            case 167 -> 185;
            case 168 -> 213;
            case 169 -> 146;
            case 170 -> 68;
            case 171 -> 148;
            case 172 -> 88;
            case 173 -> 97;
            case 174 -> 242;
            case 175 -> 240;
            case 176 -> 224;
            case 177 -> 149;
            case 178 -> 92;
            case 179 -> 172;
            case 180 -> 48;
            case 181 -> 129;
            case 182 -> 219;
            case 183 -> 65;
            case 184 -> 190;
            case 185 -> 6;
            case 186 -> 59;
            case 187 -> 204;
            case 188 -> 228;
            case 189 -> 32;
            case 190 -> 80;
            case 191 -> 231;
            case 192 -> 28;
            case 193 -> 226;
            case 194 -> 244;
            case 195 -> 123;
            case 196 -> 0;
            case 197 -> 221;
            case 198 -> 93;
            case 199 -> 165;
            case 200 -> 1;
            case 201 -> 247;
            case 202 -> 210;
            case 203 -> 161;
            case 204 -> 186;
            case 205 -> 201;
            case 206 -> 14;
            case 207 -> 147;
            case 208 -> 44;
            case 209 -> 76;
            case 210 -> 102;
            case 211 -> 66;
            case 212 -> 63;
            case 213 -> 3;
            case 214 -> 12;
            case 215 -> 126;
            case 216 -> 81;
            case 217 -> 112;
            case 218 -> 17;
            case 219 -> 22;
            case 220 -> 26;
            case 221 -> 30;
            case 222 -> 155;
            case 223 -> 104;
            case 224 -> 61;
            case 225 -> 90;
            case 226 -> 197;
            case 227 -> 101;
            case 228 -> 234;
            case 229 -> 8;
            case 230 -> 116;
            case 231 -> 227;
            case 232 -> 215;
            case 233 -> 98;
            case 234 -> 178;
            case 235 -> 241;
            case 236 -> 235;
            case 237 -> 47;
            case 238 -> 72;
            case 239 -> 248;
            case 240 -> 192;
            case 241 -> 131;
            case 242 -> 82;
            case 243 -> 91;
            case 244 -> 246;
            case 245 -> 145;
            case 246 -> 120;
            case 247 -> 122;
            case 248 -> 164;
            case 249 -> 206;
            case 250 -> 96;
            case 251 -> 38;
            case 252 -> 73;
            case 253 -> 187;
            case 254 -> 138;
            default -> 19;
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
      int var3 = (var0 ^ (int)var1 ^ 27439) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static void f() {
      m[0] = "PYYm?7PYN138J\u0012N/3-Mc\u001fwa";
      m[1] = double.class;
      n[1] = "java/lang/Double";
      m[2] = "a\u00164{8\u0002o\u001fss?\u0019\"\u001e>2?\u0017^@mN\u0014\u001fC\u0004J#8%H8`F\u0005^f\u001evQ#\\U\u0012iz)\u000f;=Xec!|E#w\u001bZX\u001cQ|\u0005Tn\u001atc&!Y\u001a-q\u001f\u0002g*sZ\u001eZB\nWag\u0015m$wwh\u0018F\u001dsL\u00075^C\"'=)O\u0004M \u0002";
      m[3] = "-{s\u001c@i0n+>\u0001d(h";
      m[4] = "\u001e=?\u0019N\u0019\u001e=(EB\u0016\u0004v([B\u0003\u0003\u0007|\u0003\u0011";
      m[5] = "%7')g+%70uk$?|0kk18\rg7?r";
      m[6] = float.class;
      n[6] = "java/lang/Float";
      m[7] = "Dg\u0011B3\u001bJnVJ4\u0000\u0007o\u001b\u000b7\u0013C5S`\u001d\u001eKloD=1dc]n?\u0018avng2\u0018gQtBn\u0006k5Z_\n\u001bNhyI7\u001cJFl^o0Fj\ty\tM\u0011FQ|b\u001e^VJ\u0018<E\u00103{@\u0013@\\4MK2\u0007ZzNW\u000e\u0012\\@q^\u0002\r`aVio";
      m[8] = "Qs/\t\\3Z|>F==Qw:\u001c";
      m[9] = "IdVd,\u0001BkG+@\u0002LiEdl";
      m[10] = boolean.class;
      n[10] = "java/lang/Boolean";
      m[11] = "co%\"Y\rmfb*^\u0016 g/kQ3[xe\u0007W3:Z>\"e\ffbR(G\u0010KxN\u0015y\u0014F3O\u0003Y5>Xy\u001aYQxA=5V4=@[}r\u0007:Y;\u0015x$a]8\n[.[Co(q#\\\u007f{yg\ngDz<b-o8i;]6k2s>\u0004\u0013f>z\u0007]";
      m[12] = void.class;
      n[12] = "java/lang/Void";
      m[13] = ",^\u00128?\u0002)K\u00198<\u0005&B\u0012z}2\u000f\u001fGU";
      m[14] = "dr\u007f\u0001\u007fkdrh]sd~9hCsqyH<\u001a%";
      m[15] = "m\r\nD\u001b\u0006m\r\u001d\u0018\u0017\twF\u001d\u0006\u0017\u001cp7J[N[";
      m[16] = "\u0014s\u0013_\u000b;\u001f|\u0002\u0010w\"\u0010|\u0004\\I2";
      m[17] = ")?\fE\u0010V\"0\u001d\nxV,?\u000e";
      m[18] = "z^\u0011$\u0015\u000btWV,\u0012\u00109V\u001bm\u0016Vq\u0003I<M\u0005`Rk\u000e7\u0003A\u000b{\u0003=#'tF\u001d\u0006\u0016@cU\u0005\u0015\u0001&B[\f*<V~M#E&AS\u000f\u00000\"av\t\u00052\u001e.\fm\b\t\u0005`~m\u000fJ\u000e]To\u000e\u0015\u0012N^\\\"\u0018UV^N>%\u0010GA\\\u000fO- pQy7";
      m[19] = int.class;
      n[19] = "java/lang/Integer";
      m[20] = "O\u0002Qop\\O\u0002F3|SUIF-|FR8\u0014w(\u0002";
      m[21] = "d\u00019U*,z\t#\u001aH0}\u0014";
      m[22] = "1E9q\u0011a/M#>v`>V.dPf";
      m[23] = "\u001cG!\u0011\u0012{\u0012Nf\u0019\u0015`_O+X\u000b#\u001eP8\n\u001e\"Bku\u0015\u001c~\u0010kj\u00052v'\u0010x\u0018IR\u001cFF2*&\u001dSy:Ce\u0013rB\u000f\u0018N\b\u0017{\u0015\u000e[\u0014OLD/a)EX\u001eH,FDdL\u000e$@O[17M%Ka$?b4k=\u00119~HkW\b\"b3\u0013~\u001a\u001e0\u001c\u0006+\u0006\u000em\u0016gWO)m6V<*\u0017e&\u00117\u0012\u0013y\u0006\u001a[?\fu\u0000\u0013M\u0019\u0012[\bnNO\u0011\")cm\n#]\u001eGLO5&)\u001ax)Cx\u0015DV\u000fK~GHx\u001bI@\u001bPnO7L\u0014\u0015x)!X4gn\u0006\ngGLLL#,&\u001bID";
      m[24] = "\u001c\u0002m9\f$\u001c\u0002ze\u0000+\u0006Iz{\u0000>\u00018*\"R\u007f";
      m[25] = "E\u001d[;v)E\u001dLgz&_VLyz3X'\u0019&#";
      m[26] = "vw#\u001a\r2}x2Ug1it9\u001e";
      m[27] = long.class;
      n[27] = "java/lang/Long";
      m[28] = "p >F[\u0010~)yN\\\u000b3(4\u000f[L|tw`@5L\t]eXJQ\bBG]\u001ag\u0006W^HGE}]ExG+\u000ey_FIm\b~C`)M7_GK0l\fULS,Or~y\u0002\u0005n\u0010'sd>E\brfWGor$Ys\u0013D\u0007wZ\u0001\u0016%'TQy\u000b[\u0016UgY";
      m[29] = "z[\u0011b~!z[\u0006>r.`\u0010\u0006 r;gaT\u007f#q";
      m[30] = "vb\"\\C\u0015vb5\u0000O\u001al)5\u001eO\u000fkXaF\u0018";
      m[31] = "P\t\u0006l|u\u0001\u000bY:\u0004h\u0005,\u0004diX\u0000\u0004\u0019b\u0004;^U\u0017okdYU\u0006\u00024l\u0006\b\u001d}md\u0001\u0017e";
      m[32] = "\u0013w{Y\u0017\u0001\u001dowaI\u001c\u0002l}\r{HF6 aA\n\u001f4!\u0011O\u0012\u0013\fb\b\u0012K\u001cj\"X\u0011q";
      m[33] = "~eK\u000fI4meM\u001e6az#B\u0010ZS.n\u001eN\u0006\u0004~>R\u001bXxq9\u001b\t6";
      m[34] = "\u00176\u000f~\u007fiQ E'G6@1W\u007f+\u0004\u0014}\f(~S\u0016?\u000br{#Tv\u000e)Go\u0012pEu(0\u0015pT\u0018";
      m[35] = "H5\u0016L\u000f~\u00065KS0^\u0007\u007fFrJB\r\u001eF\u0001Ao\u0006\u001e]\u007f\\d;)t\r\fJ\u001e>^_~Q\u0019\u000f~^lJ\u0010\u001eSHw>*\"P\u0001N4\n)BVTP\u000b4TK~h8\u0002IP\u000f0L\u0018wyHd'<Ga\u0001C3\u0018sBq2\n9VrOS\n\u0006q{\u000e|+}H0\rk\u0014/\u0017\n]?\f>,\u0000[i\u0017<SYSn\bD";
      m[36] = "%\u0005Y,Vpc\u0013\u0013un/r\u0002\u0001-\u0002\u001d&A_zTJ#A\\8\u0003%|F\\)n";
      m[37] = "^\u001a/ C\u000b\u0002\u0018}=sQKF\u001d\u0003.D)\u0006&\u0019\u0010E<\u0005\bxNo:\u000fs\f\u000ey[Q\f&\u0014e\u000b\u0016$\b\u001fj,;\u0011u\tf87\u0011\u0000\u001a\t\"\u000bx \u0018o \u0016<}\u001aj[\u001a#\b\u0003O&\u000e2\u0017\u001dY\u0002;\u0002\"\u0003Z\u000b\u0001\u007f9\u001cT%\u0015\u0002\u0002\u001e\u000b\"'\u001d{5Z;%\u001cE\u0019R\u001e\u0005&7C[\u0015\u0000Cu\u0018S\u0007\u0012<,\u0010T\u0018j";
      m[38] = " D\u0003'9\u0013v\u001fB6\u0007\u0005/\u0013\u0011'Y\u0002/\t\u0015[;Tv\u0006\u00154dSv\u0017x";
      m[39] = "h0O(\u0001$e5G0z//gK\u0007\u001d\rF$v\u000b\u0005+Zwf($0L0]+\u0014\u0007L\u000f\u0010\u00048'{\u0014V\u0004@zd\"N\u001b%tF\f\u0014\r#;f\u0001F{G.fuv.\n.{pJ)$;lz\u0015\tC\u001a;pb|\u0006%{-S9\u0013:Q\u0006s3\u000b\u0016\\\u0006|(J:X/wB\u0016#?sB$\u0010'l{,x\u0013z3 \u0012&\u001a0?K";
      m[40] = "U\u007fT\u0002_QXz\\\u001a$Z\u0012(\u000f\u0003nrfGs1\u001aVT?ZS{Rcjn\u0012Yv[@n\u000e\u001fCxUT'_V[Eh3bX^O\u0007V[E}yg\u0002U[OjF8\u0018\u0005pgj6^GxJ\b7UEB9e\u0017fDw;\n\u0005\u001c\u0003ejZ\u0019Ae_9G\u0002Y\u000fQnvhHO]jH\u0016D]Yt7\u0004M\u0003\u0006jQ\u0002IP\u000e\u0004\bW@\u0002\u00045QP[A>";
      m[41] = "l]$\r\u0012S|Mm\u000f\"\u000b}An\u0014^\r{,z\u0005G\u0011sQv\u0001F\u0017\u0001";
      m[42] = "r[rm\u001c\r\u007f^zug\u00065\fM[.<gM+6(\b)FOb\u000eZuCO?,\\\\@*x\b\u001ccJwx:\u0007%\u001apn_\rhIZcV<\u007f\u0019-;\u001f2P~,g\u0001\u0005Bp,:\u001a\u0001Y\u0019Rw\u001c&zPHm91KGU;;,(l)M\u0015[ti.g?3^\u0011V\u0007\u000b\n%\u0018\u007fa\r\u000ev\u0010\u0011=\u000eS)K/c\u0007\u0019% ";
      m[43] = "{[#vUBw_\"p'_|X\u0000`WC\u0015\u001cyi\u001a\u0005$E~rY?";
      m[44] = "CO\u0016c8\u001cMW\u001a[f\u0001RT\u00107TU\u0016\u000fN[{\u0005\u0010\u000e\u0015=;U\u00134\u000f2=VLROb>lV]Iaa\n\u0016\rJ[n\u0017O\fL+`\u000fC4";
      m[45] = ";F{N)-6CsVR&|\u0011@J6\u001b1}!Z\u000f\u0013;DxAh\u001b\u0010g'\u001d#\u001dj}f\u007f\u001fz\u0011\u0001)Xm.\"Seo\t\u0003 P!I\b\u0005\u001dq^Z/?=\u0004$C\rxit(]\u00198\rF%x<;\u000eoIh\u000f\u0012:VeV<s`}wM0\u0019\u001dMax1z(vv$>33SgZ2!7M\u0018\u001bm'm\u0007)Bj<.=";
      m[46] = "W{9L&_X|p^HFSf)G$t\u0007+r\u001av#Sa(\u0018sS]y$ ";
      m[47] = "[f)\u001ep\u0011K?1\n\rE\u0018w\u001a\u0005G}\u0005\u00161,R@}*7\u0004wYx?\u0002*6PJ\t\u001a%bfx5)'Q\u001eKf%\u0010gFT\u0014;\u000f<\u0011Wa\u0014]\\_W\u0004\u0013\u0007w{Ta\u0014\\4Ct1$\u0003d|{\u0001\r\u0002IEYf\u0002Zbfv;\u001101qx67$fjH\u0000\u0015`1\u001f\t)&\u000fn\u0018\t8K";
      m[48] = "%\\M\r\u001f\u0017vD^\u000erI'[_\u0013\u001e{s\u001a\u0004IJ,2N\u0001N\u0010Jr\u001e\u0002t\nEt\u001d]\u0012J\u0015w'G\u001dL\u0016(A\u0007MO,2N\u0001N\u0010Jr\u001e\u0002t";
      m[49] = "Zf\u001c\u001fL?\u0006dN\u0002|eO:7K\"l\fi+K\u0003P NK\u001f\u001aC1/3\u0016.]=dA$\u0003bXR\u001c\u0010\"|\u0000M\u001c\u001b\u0006g%]N@,f_S.J\u000eN>r\"\u0014\u0017]\u0003M.\u001e6E\u0013F(J3m\u001c}M(\u001f1.]\u0011\u001b\u001dE\bI-\u0007#`\u0018r*K\u0013p%H(zFiS&\u001bD\u0018`\u0019*p@\u00150S}N\u001e\u001cz_\u0016";
      m[50] = "N\u0012\u000b\u0013Y\u0004B\u0016\n\u0015+\u001fM\u001a\u0012h\u0016\u001cC\u0001URFH[\u0010n";
      m[51] = "\u0011eWL`\"\u0001o\u0016\u0012\u000f)\u001ckI\u0014c\u001bH'\u0015N1L\u001cf\u0019\u0003?u\fvP\u0001\u000f";
      m[52] = "b\u0000UhF\u007f4[\u0014yxfoLdu\u0004|UW`p\u001fnu0B}D?gVDy\u00177\t\f\u0011)\njfS\u0016)\u001b\u0007";
      m[53] = "\u0013ou\tL5\u001fet\u0001t5\u0015`+s\u0015-\tZ#u\u0013,\u0018b)9\u0016`\t<}\u0002J?M9DA\u001doHd\"\u0001Mlr";
      m[54] = "H%|]\u0013\u0007@j\"P.\u0005\u0006v\u007fA\u0011\u001c\u0012e\u0004w@9J:\u001cTo\u0012Mg}gT\t@b\u0006vT\u001fFe\u007fb`\u001a\u0015\u0017#`Q\u0010Pc\u0001W_\r\u001a%9Zq\ni(\u0000\u0000q,o8-g^\u0000x\u0000\nTU_L<=cM=d%<DA;p!;CH\u0010\u00163{DS<{a\u00189MQ\u0012g|DN\u0001O3DUG\\\u00124\"SC\u000f\u001aZ{\u0006J]\u0010k\"\u0001Q\u001e*";
      m[55] = "\u001b(*<\"<F*%-Z*Km\u0011+>8K\u0011r'9.\u001d+\"s!?&";
      m[56] = "?\u00121 >qq\u0012l?\u0001_1\u0012;-9sB\u0002JaK0G\u0004y g<c\bA\u0012Ghz-Kf{Fy\u001fn\u0018f_@[neb>j>0f<E{\fw\u001cEm?\bf>XS`\u0003T\u001e0fA\bL`sx0\b@'SBF\u000fA?PJ\\12;eFR\u001eG.{9bXY\\c0{Y2g?o?\\\u000b0h=8\rm6ln0c";
      m[57] = "B>4\u0013\u0013\u0010\u0004(~J+O\u00159l\u0012G}At1N\u001b*\u0015>mM\u0010Z\u001b&au";
      m[58] = "\u0014+n\rnHJ\"$\u0001\u0005\u0019C>\u0017Y}\u0016GB2T9N@$4PjF.";
      m[59] = "O\u0004oM\ff\u0013\u00017\u00184lF\u00167OX^\u0010Qj\u0017\r\tF\u00116\u0010\u000fyH\t:(";
      m[60] = "XM\b\u001aAe\u001e[BCy:\u000fJP\u001b\u0015\bY\u000e\u0001AA_^\t\r\u000e\u00140\u0001\u000e\r\u001fy2\u0019W\bG\t<\u0001[0";
      m[61] = "G4P\u0015xg\u0001\"\u001aL@8\u00103\b\u0014,\nD\u007fSL~]F=T\u0019|-\u0004tQB@";
      m[62] = ".4)\u0011\u001b's62\u0002p'w=0\u0017\u0019+N30\u0007\u001dM/e0GJ|vb+\u0004p";
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 209 && var6 != 240 && var6 != 218 && var6 != 'j') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 245) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'k') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 209) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 240) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 218) {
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
            "me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
               var10 = v(571457791399707L);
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
               case 0 -> 35;
               case 1 -> 60;
               case 2 -> 39;
               case 3 -> 21;
               case 4 -> 22;
               case 5 -> 53;
               case 6 -> 63;
               case 7 -> 36;
               case 8 -> 10;
               case 9 -> 0;
               case 10 -> 62;
               case 11 -> 7;
               case 12 -> 46;
               case 13 -> 32;
               case 14 -> 41;
               case 15 -> 15;
               case 16 -> 16;
               case 17 -> 55;
               case 18 -> 37;
               case 19 -> 58;
               case 20 -> 56;
               case 21 -> 38;
               case 22 -> 6;
               case 23 -> 11;
               case 24 -> 1;
               case 25 -> 18;
               case 26 -> 28;
               case 27 -> 27;
               case 28 -> 17;
               case 29 -> 20;
               case 30 -> 43;
               case 31 -> 30;
               case 32 -> 13;
               case 33 -> 8;
               case 34 -> 9;
               case 35 -> 25;
               case 36 -> 54;
               case 37 -> 45;
               case 38 -> 2;
               case 39 -> 31;
               case 40 -> 40;
               case 41 -> 33;
               case 42 -> 14;
               case 43 -> 44;
               case 44 -> 52;
               case 45 -> 23;
               case 46 -> 48;
               case 47 -> 26;
               case 48 -> 47;
               case 49 -> 34;
               case 50 -> 51;
               case 51 -> 4;
               case 52 -> 24;
               case 53 -> 19;
               case 54 -> 57;
               case 55 -> 50;
               case 56 -> 59;
               case 57 -> 61;
               case 58 -> 29;
               case 59 -> 5;
               case 60 -> 12;
               case 61 -> 42;
               case 62 -> 49;
               default -> 3;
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

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -9999
   )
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
      // 000: aload 1
      // 001: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lme/mioclient/m$$1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo;)V
      // 004: aload 0
      // 005: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$zfkhAwdTnfVrEEb9QO5xAfcjlgAzDT3fd7EK5BTLTEACMZJuAkZwbdeNxa53RzUG4K9KQ55GoWRmTAQu09zp3f1y4ryX9zI45 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 008: ldc2_w 3882430576411264
      // 00b: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010: checkcast java/lang/Float
      // 013: ldc2_w 2695775494759065
      // 016: invokedynamic õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w 2243901701152448
      // 01e: invokedynamic k (FJ)V bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 026: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 029: ldc2_w 3647202902235374
      // 02c: invokedynamic õ (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w 2912033534040168
      // 034: invokedynamic õ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 2
      // 03a: aload 2
      // 03b: ldc2_w 3068558736143988
      // 03e: invokedynamic õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifeq 492
      // 046: aload 2
      // 047: ldc2_w 3524513209390585
      // 04a: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: checkcast net/minecraft/client/network/AbstractClientPlayerEntity
      // 052: astore 3
      // 053: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 056: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 059: aload 3
      // 05a: if_acmpeq 03a
      // 05d: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 060: getfield net/minecraft/client/MinecraftClient.field_1773 Lnet/minecraft/client/render/GameRenderer;
      // 063: ldc2_w 2333334565368241
      // 066: invokedynamic õ (Ljava/lang/Object;J)Lnet/minecraft/client/render/Camera; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w 3270682491350986
      // 06e: invokedynamic õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 3
      // 074: ldc2_w 4020566753846343
      // 077: invokedynamic õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w 2304476299662720
      // 07f: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;J)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 0
      // 085: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$96c9TEm7yZGn4PO19y7whEUrW54IEkUql838YgRlm1PxzQ8yEPjCcrPxZyg9W4br3aNtP3G7aZMLggZi9of6S0ZkxSxczxMix Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 088: ldc2_w 3882430576411264
      // 08b: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: checkcast java/lang/Float
      // 093: ldc2_w 2695775494759065
      // 096: invokedynamic õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: f2d
      // 09c: dcmpl
      // 09d: ifle 0a7
      // 0a0: goto 03a
      // 0a3: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$SANNPz4HgQVHkT3G56kmDXlvfCkrvqWKeeqLaGfWPKgcerL4lzXtAR8WAHpqNJnuslJsbxsOlfgNLgBR4nfcNIoZKA59ZP4Qs Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0ab: ldc2_w 3882430576411264
      // 0ae: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: checkcast java/lang/Boolean
      // 0b6: ldc2_w 4372816744857806
      // 0b9: invokedynamic õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 15f
      // 0c1: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 0c4: aload 3
      // 0c5: sipush 29816
      // 0c8: ldc2_w 7753289465816031071
      // 0cb: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 0ce: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d1: sipush 13623
      // 0d4: ldc2_w 355329624671729086
      // 0d7: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 0da: iand
      // 0db: i2l
      // 0dc: lsub
      // 0dd: l2i
      // 0de: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e1: sipush 14921
      // 0e4: ldc2_w 7893875880819505859
      // 0e7: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 0ea: iushr
      // 0eb: sipush 2131
      // 0ee: ldc2_w 8350528877611026648
      // 0f1: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 0f4: iand
      // 0f5: sipush 2131
      // 0f8: ldc2_w 8350528877611026648
      // 0fb: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 0fe: iand
      // 0ff: ixor
      // 100: sipush 14701
      // 103: ldc2_w 6749029910490692066
      // 106: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 109: ishl
      // 10a: sipush 22993
      // 10d: ldc2_w 6573435507341439738
      // 110: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 113: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 116: sipush 14701
      // 119: ldc2_w 6749029910490692066
      // 11c: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 11f: iushr
      // 120: sipush 2131
      // 123: ldc2_w 8350528877611026648
      // 126: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 129: iand
      // 12a: i2l
      // 12b: lsub
      // 12c: l2i
      // 12d: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 130: sipush 2131
      // 133: ldc2_w 8350528877611026648
      // 136: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 139: iand
      // 13a: sipush 2131
      // 13d: ldc2_w 8350528877611026648
      // 140: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 143: iand
      // 144: ixor
      // 145: ior
      // 146: ldc2_w 2840434183598316
      // 149: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ifeq 15f
      // 151: goto 158
      // 154: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 157: athrow
      // 158: goto 03a
      // 15b: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15e: athrow
      // 15f: aload 0
      // 160: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$0oqqxFuokM3kRRKUL4iqYdRZIX29kFvvhwKW6UZl2tUXLaH7uhmxU2h741mv4NZXKtkly1V8LmezI2k2fE0W5OhTK8v8abw9Q Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 163: ldc2_w 3882430576411264
      // 166: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: checkcast java/lang/Boolean
      // 16e: ldc2_w 4372816744857806
      // 171: invokedynamic õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ifeq 1d0
      // 179: aload 3
      // 17a: sipush 11774
      // 17d: ldc2_w 4466628437464362354
      // 180: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 183: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 186: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 189: bipush 1
      // 18a: ishl
      // 18b: ixor
      // 18c: ixor
      // 18d: bipush 3
      // 18e: iushr
      // 18f: sipush 32632
      // 192: ldc2_w 8207243335434207231
      // 195: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 198: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19b: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19e: bipush 1
      // 19f: ishl
      // 1a0: ixor
      // 1a1: ixor
      // 1a2: sipush 28576
      // 1a5: ldc2_w 2090512900800376622
      // 1a8: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 1ab: ishl
      // 1ac: ior
      // 1ad: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b0: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b3: bipush 1
      // 1b4: iushr
      // 1b5: ixor
      // 1b6: ixor
      // 1b7: ldc2_w 3867973673738242
      // 1ba: invokedynamic k (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ifne 1d0
      // 1c2: goto 1c9
      // 1c5: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c8: athrow
      // 1c9: goto 03a
      // 1cc: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1cf: athrow
      // 1d0: aload 3
      // 1d1: invokestatic me/mioclient/m$$3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge ()F
      // 1d4: ldc2_w 4239739549025261
      // 1d7: invokedynamic õ (Ljava/lang/Object;FJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: dconst_0
      // 1dd: aload 3
      // 1de: ldc2_w 2552416653688408
      // 1e1: invokedynamic õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: aload 0
      // 1e7: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$Imvx1pjZ9bPWBP2THdIiXjLjje2kDSmNNw2Zkgi8AVpX1cdedTOMpjLoS7sczjGdsLYgfqXEdzKjev37vWyS30dBZNFuuivYU Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1ea: ldc2_w 3882430576411264
      // 1ed: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: checkcast me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // 1f5: ldc2_w 3357966646068525
      // 1f8: invokedynamic õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: fmul
      // 1fe: f2d
      // 1ff: dconst_0
      // 200: ldc2_w 3129579535193992
      // 203: invokedynamic õ (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: astore 4
      // 20a: aload 0
      // 20b: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$OO7Rz5B9gNGbnD8r0quHMb5hKCfS3MME6m5kNXM59A0xfeTRZDstxDDTVCSv73SoRzrrazZD9lwplGgnq9wy17xQsSwwSC3jH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 20e: ldc2_w 3882430576411264
      // 211: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: checkcast java/awt/Color
      // 219: astore 5
      // 21b: aload 0
      // 21c: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$Tev7LtPHdivYKLnbJPmVBJfOr9F8ZAphtnSWYJe9OwLtsWIM5cppuOlDizlcCnDjVR48J39HvDeUMmWnHQK2lztPFJrSYPPa8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 21f: ldc2_w 3882430576411264
      // 222: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: checkcast java/lang/Boolean
      // 22a: ldc2_w 4372816744857806
      // 22d: invokedynamic õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: istore 6
      // 234: iload 6
      // 236: ifeq 2f1
      // 239: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 23c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 23f: ldc2_w 4185468215539507
      // 242: invokedynamic õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 4
      // 249: ldc2_w 2304476299662720
      // 24c: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;J)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: sipush 23925
      // 254: ldc2_w 3474978140976723546
      // 257: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 25a: ldc2_w 3778654730652660
      // 25d: invokedynamic k (JJ)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: sipush 30962
      // 265: ldc2_w 5131121691555501018
      // 268: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 26b: ldc2_w 3778654730652660
      // 26e: invokedynamic k (JJ)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w 3421709691427938
      // 276: invokedynamic k (DDDJ)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: dstore 7
      // 27d: sipush 2475
      // 280: ldc2_w 3405504934064458019
      // 283: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 286: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 289: bipush 2
      // 28a: ishl
      // 28b: ixor
      // 28c: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 28f: bipush 1
      // 290: iushr
      // 291: ixor
      // 292: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 295: bipush 1
      // 296: ishl
      // 297: ixor
      // 298: ldc2_w 3705351712446285
      // 29b: invokedynamic k (IJ)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: dload 7
      // 2a2: sipush 11857
      // 2a5: ldc2_w 2997188445711418748
      // 2a8: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 2ab: ldc2_w 3778654730652660
      // 2ae: invokedynamic k (JJ)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: dsub
      // 2b4: sipush 20715
      // 2b7: ldc2_w 2848597896281865159
      // 2ba: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 2bd: ldc2_w 3778654730652660
      // 2c0: invokedynamic k (JJ)D bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ddiv
      // 2c6: d2f
      // 2c7: fsub
      // 2c8: fstore 9
      // 2ca: getstatic java/awt/Color.red Ljava/awt/Color;
      // 2cd: getstatic java/awt/Color.green Ljava/awt/Color;
      // 2d0: fload 9
      // 2d2: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Ljava/awt/Color;Ljava/awt/Color;F)Ljava/awt/Color;
      // 2d5: aload 0
      // 2d6: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$OO7Rz5B9gNGbnD8r0quHMb5hKCfS3MME6m5kNXM59A0xfeTRZDstxDDTVCSv73SoRzrrazZD9lwplGgnq9wy17xQsSwwSC3jH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2d9: ldc2_w 3882430576411264
      // 2dc: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: checkcast java/awt/Color
      // 2e4: ldc2_w 4096772774531863
      // 2e7: invokedynamic õ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/awt/Color;I)Ljava/awt/Color;
      // 2ef: astore 5
      // 2f1: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 2f4: aload 3
      // 2f5: sipush 1215
      // 2f8: ldc2_w 7825400991241503801
      // 2fb: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 2fe: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 301: sipush 2131
      // 304: ldc2_w 8350528877611026648
      // 307: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 30a: iand
      // 30b: isub
      // 30c: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30f: sipush 14701
      // 312: ldc2_w 6749029910490692066
      // 315: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 318: iushr
      // 319: sipush 2131
      // 31c: ldc2_w 8350528877611026648
      // 31f: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 322: iand
      // 323: iadd
      // 324: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 327: ixor
      // 328: ldc2_w 2840434183598316
      // 32b: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ifeq 378
      // 333: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 336: sipush 21271
      // 339: ldc2_w 3054804774184539034
      // 33c: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 33f: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 342: bipush 2
      // 343: ishl
      // 344: ixor
      // 345: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 348: bipush 1
      // 349: iushr
      // 34a: ixor
      // 34b: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34e: bipush 1
      // 34f: ishl
      // 350: ixor
      // 351: ldc2_w 3014053262361346
      // 354: invokedynamic õ (Ljava/lang/Object;IJ)Ljava/awt/Color; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 0
      // 35a: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$OO7Rz5B9gNGbnD8r0quHMb5hKCfS3MME6m5kNXM59A0xfeTRZDstxDDTVCSv73SoRzrrazZD9lwplGgnq9wy17xQsSwwSC3jH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 35d: ldc2_w 3882430576411264
      // 360: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: checkcast java/awt/Color
      // 368: ldc2_w 4096772774531863
      // 36b: invokedynamic õ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/awt/Color;I)Ljava/awt/Color;
      // 373: astore 5
      // 375: goto 452
      // 378: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 37b: aload 3
      // 37c: ldc2_w 3204850408713676
      // 37f: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ifeq 452
      // 387: aload 0
      // 388: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$36JI2irQ0yMLEMBJPCnzYRs5GYnwruSOtr3eehsWhCrQoYbhNhXKfh6SslpU7oxnfHiR3NbxhZOojYmZcYc2uC1AaVoAlC34g Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 38b: ldc2_w 3882430576411264
      // 38e: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: checkcast java/lang/Boolean
      // 396: ldc2_w 4372816744857806
      // 399: invokedynamic õ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: ifeq 452
      // 3a1: goto 3a8
      // 3a4: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3a7: athrow
      // 3a8: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 3ab: sipush 27388
      // 3ae: ldc2_w 6676741062222610902
      // 3b1: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 3b4: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3b7: sipush 14701
      // 3ba: ldc2_w 6749029910490692066
      // 3bd: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 3c0: iushr
      // 3c1: sipush 2131
      // 3c4: ldc2_w 8350528877611026648
      // 3c7: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 3ca: iand
      // 3cb: i2l
      // 3cc: lsub
      // 3cd: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3d0: sipush 2131
      // 3d3: ldc2_w 8350528877611026648
      // 3d6: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 3d9: iand
      // 3da: i2l
      // 3db: lsub
      // 3dc: l2i
      // 3dd: sipush 2131
      // 3e0: ldc2_w 8350528877611026648
      // 3e3: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 3e6: iand
      // 3e7: sipush 14701
      // 3ea: ldc2_w 6749029910490692066
      // 3ed: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 3f0: ishl
      // 3f1: sipush 8029
      // 3f4: ldc2_w 4959494650617230451
      // 3f7: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.c (IJ)J
      // 3fa: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3fd: sipush 14701
      // 400: ldc2_w 6749029910490692066
      // 403: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 406: iushr
      // 407: sipush 2131
      // 40a: ldc2_w 8350528877611026648
      // 40d: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 410: iand
      // 411: i2l
      // 412: lsub
      // 413: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 416: sipush 2131
      // 419: ldc2_w 8350528877611026648
      // 41c: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 41f: iand
      // 420: i2l
      // 421: ladd
      // 422: l2i
      // 423: sipush 2131
      // 426: ldc2_w 8350528877611026648
      // 429: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.b (IJ)I
      // 42c: iand
      // 42d: ior
      // 42e: ldc2_w 2782004598888189
      // 431: invokedynamic õ (Ljava/lang/Object;IJ)Ljava/awt/Color; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: aload 0
      // 437: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$OO7Rz5B9gNGbnD8r0quHMb5hKCfS3MME6m5kNXM59A0xfeTRZDstxDDTVCSv73SoRzrrazZD9lwplGgnq9wy17xQsSwwSC3jH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 43a: ldc2_w 3882430576411264
      // 43d: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: checkcast java/awt/Color
      // 445: ldc2_w 4096772774531863
      // 448: invokedynamic õ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/awt/Color;I)Ljava/awt/Color;
      // 450: astore 5
      // 452: iload 6
      // 454: ifeq 46f
      // 457: getstatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3 Lme/mioclient/m$$pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO;
      // 45a: getfield me/mioclient/m$$pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO.m$$0A5OCvkwAc35jewO41Z09eCY5IcY0kd2ZiKMidAGWV5GVqpHo9x7Bw2ZMZlTDmukHqknAgNdvxl9OmcROnZWD4ROk5HQp9C81 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 45d: ldc2_w 3882430576411264
      // 460: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: checkcast me/mioclient/m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S
      // 468: goto 472
      // 46b: invokestatic me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 46e: athrow
      // 46f: getstatic me/mioclient/m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S.m$$Tgq0ztYyeblZflLJ3YaWeIMwrPk1UBnIby8sM7FmZY2AtMPwc74W8b6Ro3RM9cutkIX4QMvj2D1YGxAPmgZS3xx5olprJX105 Lme/mioclient/m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S;
      // 472: astore 7
      // 474: aload 5
      // 476: astore 8
      // 478: aload 7
      // 47a: aload 0
      // 47b: aload 4
      // 47d: aload 8
      // 47f: aload 3
      // 480: aload 7
      // 482: invokedynamic run (Lme/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe;Lnet/minecraft/util/math/Vec3d;Ljava/awt/Color;Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lme/mioclient/m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lnet/minecraft/util/math/Vec3d;Ljava/awt/Color;Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lme/mioclient/m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S;)V, ()V ]
      // 487: ldc2_w 2613128938164321
      // 48a: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: goto 03a
      // 492: aload 0
      // 493: getfield me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.m$$zfkhAwdTnfVrEEb9QO5xAfcjlgAzDT3fd7EK5BTLTEACMZJuAkZwbdeNxa53RzUG4K9KQ55GoWRmTAQu09zp3f1y4ryX9zI45 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 496: ldc2_w 3882430576411264
      // 499: invokedynamic õ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: checkcast java/lang/Float
      // 4a1: ldc2_w 2695775494759065
      // 4a4: invokedynamic õ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$p7or7ve63IzigjaIeyIbV2wd2FmdINQ2lqvF8qbPMscZy5tiuOemC8TuXgWb387fk0u01mTMLYTinXDvEI2mBj9IXtYvB1qfe.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI (F)V
      // 4ac: return
   }

   public static String m$$5y0T2cRkihnKnrbEnfJo53Tgt1j2LnaCk67ZhLtkLqICgzNfSaORPGwVlssSYUaqcNdYXKpNrIK7OdJdLTqiFzMYao6Fkr0q2(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])m$$c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-99, -30, 14, -59, 74, 51, 20, -58, 91, -104, -69, 9, 85, 36, -87, -106};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 16];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
