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
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.InvalidIdentifierException;

public class m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$4vFFU9whG1nij1x90yfJRGNj1za4rbzj12Xop4Bgi4izrJoOOvIFhJw9U5ah0gVB3CIZbu7PoVn5wq4houx1GZ6Zu6QvH3cTr;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ecLbGy3Hxux2VYN6mFuY2fQRt7g6YsuIgS2XK5Rosk9Y0WjmBhuoMikkpsbviveAieP8KC4eKct4VBrZBDi9EucbYSJ25oTV1;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$0oMkrQo9I67R3YytvKlo2aMo9SmzKvt4JpiZISrCwrx3bUUbSuSAcmisfbpO7hvDQ6JcGzmvY10CCiL8RnLOzmi1Ua6LsBXiR;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6nXV8AfvLQZa9hu7om4QaBjp6X2R6oRIj0aS4nd03QgQ9ta38go773jGt6mIEq1cs3WEAI09ukjk9m6OB02Lf0XuJXRiTu4Md;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$I5FE1AQlOJBkdlvWtBcOPjja7yeOSBFs9CBrXE5JqJrISg3vJTQKGRodnBOfcw2LBoaj8ONlOL5K2x3DUMR5llnDqNMFsB3e4;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$WHhjAwLg3VKlV3xxcYagSaHiQBR9JEYGKSszK72KxfEuRb6kIzzDGgBg8ec9An2xE7zzg6qoAMPpydzano9WA1AE493BAaCu9;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$cmTDdGMeDHn9TiMa0XEWfjR6CdJV8Xc4usyyq9QtybNCp96VB6sbZDRb1Bd9fB6vrbBXe7zEyBQr0q01TQO6p8DxUrXXoBDFE;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$o7n6oRGwNOU1JA7IenfPZUGlZcZNrkjNuWgGjkVk1fBoVLG7poQhCS7HvCjpyIsnE3vA2UC2Fvn5GPtBxvgRTlEAopoVh1Kok;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$p6lZ6RoKk3tYmfPDCqzl0EKYkt51RFiunS5A3Ka0iRGFZQTJ4MWpCmCGhTcI71ZxSZRt4WakAfEE7KuVmVUwnHkC01DCkjCjf;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$TPIxlJXLaNKtJ6gb5vMb7IwSK8j0UyOSpLcs8eM992n7NRerUfp83E012xBmZ9zxPxaYHlsDLpRiw3Qvsd5DpQiiZEBLHzKLd;
   public static q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM m$$vvmMQlta1xyDjh15X5Q2jMIBky6jk1rBC9k5W7iXCiMupqkSsEuFKCbIEE2KC1qc2ljm4OctlbvedSFgwJh4MYvCXnff7w6Ah;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$GQicx9zDqSwwUXwA0EjPZ9t9RLqsP9shvD8vdlfdT2vRwwJEbbVEaPMnmdMo7Zjq8Zh4P6PEWZ7M6wOh1T66g1nXTlsLayUnG;
   public int m$$CzDqU3G899XO27c2MVHNkftDfk6boSeBSUbLpImWORw6aepC1kStHEjmbqTmxHOYkmkSzWfAuNRmLzuJ7ZyWUed70LH0KJSZr;
   public int m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup;
   public int m$$2CQOewUgD0O0oRn7MXUlyglvFo7DIXKBZYdA0KmlinDnRW0h1mcbuaTr0dqUnPOjugirZQcirfrfF9xd0cTj20umYDLvp3VwY;
   public boolean m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[103];
   public static final String[] n = new String[103];

   public m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd() {
      super(
         c(27609, -5118),
         c(27608, -2649),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI,
         new String[0]
      );
      f<"õ">(this, 3993547425330019L);
      this.m$$GQicx9zDqSwwUXwA0EjPZ9t9RLqsP9shvD8vdlfdT2vRwwJEbbVEaPMnmdMo7Zjq8Zh4P6PEWZ7M6wOh1T66g1nXTlsLayUnG = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"PZsExbVTKlrCq9uk6ur9",1808529455>())
         .length();
      char var17 = 7;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 36;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 36;
               var10006 = var22;
            } else {
               var42 = 36;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 36;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 12;
                  case 1 -> 98;
                  case 2 -> 87;
                  case 3 -> 115;
                  case 4 -> 18;
                  case 5 -> 17;
                  default -> 121;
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
            f = new String[3];
            long var8 = 8352855907300052675L;
            long[] var14 = new long[50];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"NLY7econ5zgwaiEEhYTF",531991544>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"sC04z0SCc830GAa4MI2m",1122826331>()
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
                           h = new Integer[50];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              29738, 1480461618767708709L
                           );
                           long var0 = 4344839439371311766L;
                           long[] var6 = new long[10];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"WaqOlOnTQ79vjamWXM1O",1737740748>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"tjEz6cM0Jb5EYqX6MIJF",1671189159>()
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
                                          j = new Long[10];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"õ">(
                                             c(2957, 791304598909690828L), 6983337676820798L
                                          );
                                          m$$vvmMQlta1xyDjh15X5Q2jMIBky6jk1rBC9k5W7iXCiMupqkSsEuFKCbIEE2KC1qc2ljm4OctlbvedSFgwJh4MYvCXnff7w6Ah = (q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"EZeAxDM0thiownQBpQBr",1768609679>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"cNJ43zfRWBroabJFzSqF",662549457>()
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

                        var13 = (var12 = (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"DHUdmi6ovBfRemxcGN3z",1267542709>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw<"p4LSjSU6NZeuPyfWDj2F",702710020>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13835;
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
               var21 = v(623676397361354L);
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
               var21 = v(623676397361354L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 10313) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 27609) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 19;
            case 1 -> 237;
            case 2 -> 73;
            case 3 -> 114;
            case 4 -> 146;
            case 5 -> 171;
            case 6 -> 111;
            case 7 -> 14;
            case 8 -> 89;
            case 9 -> 210;
            case 10 -> 241;
            case 11 -> 67;
            case 12 -> 132;
            case 13 -> 20;
            case 14 -> 230;
            case 15 -> 64;
            case 16 -> 175;
            case 17 -> 137;
            case 18 -> 68;
            case 19 -> 29;
            case 20 -> 112;
            case 21 -> 145;
            case 22 -> 196;
            case 23 -> 169;
            case 24 -> 65;
            case 25 -> 76;
            case 26 -> 116;
            case 27 -> 242;
            case 28 -> 127;
            case 29 -> 239;
            case 30 -> 98;
            case 31 -> 178;
            case 32 -> 215;
            case 33 -> 130;
            case 34 -> 183;
            case 35 -> 99;
            case 36 -> 36;
            case 37 -> 151;
            case 38 -> 253;
            case 39 -> 120;
            case 40 -> 30;
            case 41 -> 122;
            case 42 -> 104;
            case 43 -> 110;
            case 44 -> 28;
            case 45 -> 184;
            case 46 -> 129;
            case 47 -> 205;
            case 48 -> 56;
            case 49 -> 105;
            case 50 -> 227;
            case 51 -> 101;
            case 52 -> 42;
            case 53 -> 37;
            case 54 -> 84;
            case 55 -> 5;
            case 56 -> 168;
            case 57 -> 32;
            case 58 -> 123;
            case 59 -> 128;
            case 60 -> 165;
            case 61 -> 225;
            case 62 -> 18;
            case 63 -> 41;
            case 64 -> 13;
            case 65 -> 44;
            case 66 -> 35;
            case 67 -> 17;
            case 68 -> 170;
            case 69 -> 90;
            case 70 -> 147;
            case 71 -> 74;
            case 72 -> 195;
            case 73 -> 9;
            case 74 -> 206;
            case 75 -> 78;
            case 76 -> 140;
            case 77 -> 108;
            case 78 -> 53;
            case 79 -> 244;
            case 80 -> 228;
            case 81 -> 7;
            case 82 -> 79;
            case 83 -> 154;
            case 84 -> 209;
            case 85 -> 61;
            case 86 -> 233;
            case 87 -> 212;
            case 88 -> 49;
            case 89 -> 189;
            case 90 -> 47;
            case 91 -> 194;
            case 92 -> 208;
            case 93 -> 218;
            case 94 -> 8;
            case 95 -> 172;
            case 96 -> 4;
            case 97 -> 126;
            case 98 -> 144;
            case 99 -> 197;
            case 100 -> 136;
            case 101 -> 177;
            case 102 -> 33;
            case 103 -> 234;
            case 104 -> 97;
            case 105 -> 70;
            case 106 -> 82;
            case 107 -> 247;
            case 108 -> 103;
            case 109 -> 202;
            case 110 -> 10;
            case 111 -> 23;
            case 112 -> 55;
            case 113 -> 40;
            case 114 -> 157;
            case 115 -> 12;
            case 116 -> 109;
            case 117 -> 167;
            case 118 -> 57;
            case 119 -> 83;
            case 120 -> 135;
            case 121 -> 162;
            case 122 -> 3;
            case 123 -> 118;
            case 124 -> 223;
            case 125 -> 115;
            case 126 -> 139;
            case 127 -> 113;
            case 128 -> 229;
            case 129 -> 88;
            case 130 -> 246;
            case 131 -> 150;
            case 132 -> 179;
            case 133 -> 131;
            case 134 -> 43;
            case 135 -> 174;
            case 136 -> 26;
            case 137 -> 71;
            case 138 -> 243;
            case 139 -> 11;
            case 140 -> 133;
            case 141 -> 119;
            case 142 -> 86;
            case 143 -> 254;
            case 144 -> 22;
            case 145 -> 164;
            case 146 -> 191;
            case 147 -> 63;
            case 148 -> 156;
            case 149 -> 181;
            case 150 -> 148;
            case 151 -> 217;
            case 152 -> 95;
            case 153 -> 125;
            case 154 -> 213;
            case 155 -> 45;
            case 156 -> 220;
            case 157 -> 158;
            case 158 -> 85;
            case 159 -> 159;
            case 160 -> 235;
            case 161 -> 173;
            case 162 -> 250;
            case 163 -> 54;
            case 164 -> 251;
            case 165 -> 176;
            case 166 -> 80;
            case 167 -> 134;
            case 168 -> 232;
            case 169 -> 15;
            case 170 -> 1;
            case 171 -> 21;
            case 172 -> 200;
            case 173 -> 199;
            case 174 -> 207;
            case 175 -> 166;
            case 176 -> 117;
            case 177 -> 24;
            case 178 -> 25;
            case 179 -> 50;
            case 180 -> 121;
            case 181 -> 16;
            case 182 -> 66;
            case 183 -> 58;
            case 184 -> 94;
            case 185 -> 182;
            case 186 -> 204;
            case 187 -> 248;
            case 188 -> 48;
            case 189 -> 6;
            case 190 -> 62;
            case 191 -> 59;
            case 192 -> 240;
            case 193 -> 142;
            case 194 -> 27;
            case 195 -> 91;
            case 196 -> 38;
            case 197 -> 152;
            case 198 -> 231;
            case 199 -> 96;
            case 200 -> 93;
            case 201 -> 190;
            case 202 -> 69;
            case 203 -> 155;
            case 204 -> 34;
            case 205 -> 219;
            case 206 -> 160;
            case 207 -> 163;
            case 208 -> 245;
            case 209 -> 77;
            case 210 -> 102;
            case 211 -> 46;
            case 212 -> 201;
            case 213 -> 161;
            case 214 -> 92;
            case 215 -> 141;
            case 216 -> 149;
            case 217 -> 236;
            case 218 -> 39;
            case 219 -> 203;
            case 220 -> 100;
            case 221 -> 81;
            case 222 -> 138;
            case 223 -> 31;
            case 224 -> 60;
            case 225 -> 2;
            case 226 -> 186;
            case 227 -> 226;
            case 228 -> 51;
            case 229 -> 124;
            case 230 -> 224;
            case 231 -> 221;
            case 232 -> 87;
            case 233 -> 185;
            case 234 -> 75;
            case 235 -> 193;
            case 236 -> 153;
            case 237 -> 222;
            case 238 -> 216;
            case 239 -> 107;
            case 240 -> 211;
            case 241 -> 198;
            case 242 -> 214;
            case 243 -> 72;
            case 244 -> 252;
            case 245 -> 52;
            case 246 -> 249;
            case 247 -> 188;
            case 248 -> 180;
            case 249 -> 0;
            case 250 -> 187;
            case 251 -> 255;
            case 252 -> 238;
            case 253 -> 143;
            case 254 -> 192;
            default -> 106;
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

   public static void f() {
      m[0] = "PR\u0007~\u0011>[]\u00161v<NV\u0016zM";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "sF2\u0000\u001ec}Ou\b\u0019x0N8IEEURv\u0015:9]`u\bFj{wS\u00149v{g)\u001b kXez\u001b=])w(>:Fgjq\u0018\u001feQZT\u00142u{g/[;zx\u001az,\r:Rvm\f>V]jv\u0000&}ZVh*%K&rvT-~fmi.ON+oM+\u001b";
      m[3] = "f\u0015\u0011\f\u0003Xf\u0015\u0006P\u000fW|^\u0006N\u000fB{/P\u0011\\\u0000";
      m[4] = "rQc\u0004_\u0010rQtXS\u001fh\u001atFS\nok&\u001d\u000b@";
      m[5] = boolean.class;
      n[5] = "java/lang/Boolean";
      m[6] = "$I\u00015\b?*@F=\u000f$gA\u000b|\u0017!\u000f\u001f\u001d\u0001/9ph}\u0001\u0014\u0006\nFI4P\u001e\u0000XC\u001d\t*:k\u001f2\u000f;z\u001b\u001b)U<;zB5\u0006\"\u007f\u001ab5\u001b\u0012|vlo\u0003\t\u0006d\u0019\f\u0016\u0012\u0002~J\u00014\u001a1[k\u0013\u0019(=j\u001d/;\u0015\u000eM`0(\t=D^aY\u0003\u0004id9\u000b";
      m[7] = "Fur\u0012S#H|5\u001aT8\u0005}x[W+A'00}&I~\f\u0014]\tfq>>_ cd\r7R eC\u0017\u0012\u000e>i'9\u000fj#Lz\u001a\u0019W$HT\u000f\u000e\u000f\bDxj)iu\u0013T2,\u0002&\\D)H\\}\u0012!\u0018\u0010sx^&.\u001bR?Xh-\u0007n*^R\u0012\u000eb5bs59\u000f";
      m[8] = "&uC>8C-zRqYM&qV+";
      m[9] = "+wem\u0011^+wr1\u001dQ1<r/\u001dD6M&wJ";
      m[10] = "# /$+k# 8x'd9k8f'q>\u001aj<p3";
      m[11] = "u\u001dJ\u0007\u0010V{\u0014\r\u000f\u0017M6\u0015@N\u0011s}\u0012-#\u0000\n(\u0013]\u000e\u000fpi\u001a\u0010\u001f+\u0001i\u0000\u0017:!tU@U\u0010+P-(%\\){VI2#KM@O]_AVI\u0012\u0000=2_S\"\u0016\u0012\u0011zT<\u0005;ASWA4\b-J\\ <(L~k2\u0003\u001e5U*\u001f/\b;zv\u001e\u0013&?";
      m[12] = "\u000b;\u0018G}:\u000b;\u000f\u001bq5\u0011p\u000f\u0005q \u0016\u0001]^)a";
      m[13] = "x^0!\u0002]sQ!nn^}S#!B";
      m[14] = ";ghD\u001eF;g\u007f\u0018\u0012I!,\u007f\u0006\u0012\\&]-]B\u001c";
      m[15] = void.class;
      n[15] = "java/lang/Void";
      m[16] = "Ku?\u001c\t\fE|x\u0014\u000e\u0017\b}5U\u000f.I_\\\u00162\"Qy@E\"\u0001pbV\u0002\u0019\u0002@UV=T-lua&\u0012-\u0014(~\u0010\n2q&\\>P$wi|3\u0002R\u0013||G2\u0007^|aB\u000e\u0000pivHQ \u0017H!B&URwa\u001f\u0017\u0010GhK47\u001a_DF48\u0001\u001ehB\u001d3";
      m[17] = "\f\u0015Jp:0\f\u0015],6?\u0016^]26*\u0011/\fhoi";
      m[18] = "=\u0012yL\\D=\u0012n\u0010PK'Yn\u000eP^ (;Q\t";
      m[19] = "\u0014\u0014jr\u0013p\u0014\u0014}.\u001f\u007f\u000e_}0\u001fj\t.,oM!";
      m[20] = "?}\u0012fRH?}\u0005:^G%6\u0005$^R\"GT{\u0006";
      m[21] = "1\r=\u0002:51\r*^6:+F*@6/,7{\u001fnx<\u0004(_$\u0003m\\y";
      m[22] = "\u0004d\u0000|\u0001T\u0004d\u0017 \r[\u001e/\u0017>\rN\u0019^GkZ\b";
      m[23] = "$n-\u0010 \u001a$n:L,\u0015>%:R,\u00009Tk\rzB";
      m[24] = "uX\u001aN\u0015qkP\u0000\u0001Hpm\\\rB\u0015WkK\tNV";
      m[25] = "fRZ)5\u0001xZ@f}\u0001bPX!t\u001a\"c^-\u007f\u001doRX-";
      m[26] = "hx>zSRvp$5\u000eSp|)vSnlm\u001bo\u000fBct";
      m[27] = "O{\u0018@14Dt\t\u000fL,Ws\u0000F";
      m[28] = "l\u001eJUe?r\u0016P\u001a-?h\u001cH]$$(+S}%>@\nRW?#i\u0011";
      m[29] = "A}g\u0010^\\Ot \u0018YG\u0002umYVbyj'5Pb\u0018H|\u0010b]Dp\u0010\u001a@Aij\f'~Ed!\r1^d\u001cJ;(^\u0000ZS\u007f\u0007Qe\u001fR\u0019OuV\u0018Ky'\u007fuCOz8\\\u007fyQ-\u001avr~m9K`[EV8\u000ee|M*+\tZgI 1\f\u0003BD,85Z";
      m[30] = long.class;
      n[30] = "java/lang/Long";
      m[31] = "n4\u0001s83`=F{?(-<\u000b:\t&q\tmo\u001a\rr\u001f\u001dT?lD\u001fi}?5K0@&!lp3}r2\u000bp\u0004\u001ene\u001dU\u0001e\\\u001c\u0016t\u0000Hn6\u0015Q\u0018aq:.t\u0003A[\u0001\u001fq\u0012\u001dj'0J\u0006AM\u0002\u00164\u001cf'\u0001i6\u0003\u0017l\u0006.K\u001bMwf5i?^M+";
      m[32] = "\u0006/j\u001eNQ\b&-\u0016IJE'`W}Q\u001e#\u00115LFZ2<\u0015W|(<\u0011$o\n$.\u001c\u0011\u0014O\u0011{r\u001c@Z?\u0007\u0000\u0017J\r_ \u0016\u0017kq\u00038&'tF1\u00100\u0016Fz;?u;_\b]\u0010\u0011\u0006][/;\u000f1`D\t\u001e\u0014\u000bn\f%\u000b'\u0001JD]\u0003\t5vI:>%4j";
      m[33] = "\rwj(;r\u0003~- <iN\u007f`a\u0004^(b\u0011\u000b\u0007J7V\u0007,6K(+\b\u0002\u0017Z'kw&e.\u0017Y-2=w7F\u001645+\"x!\u00041j\u0010~/2c(\bTu5 /Yz| \u0019o+J3v\u0003|\u000b$47b%\u0001'(\bgR&V\"\u0010fT6D\t\u0002\u001d|\u0015 \u0014\u0011!";
      m[34] = "&5\u0014#0\u001c&5\u0003\u007f<\u0013<~\u0003a<\u0006;\u000fR9n";
      m[35] = "4~";
      m[36] = "\u0010}3\u0017\u0000\u0015\u001ett\u001f\u0007\u000eSu9^\u0004\n3_|\u0014>0Dq.\u0016\u0001\u0011KJz3\u0001\u001e\u000fLt\u0017:+.aM5+\u0019\u0018w{\u0010\u0019\u000f9PX/\u000b\b\u001epE0<\u000e. uC*1.Hm\"\u001fH3jW/[('qK\t=\u0019\u0019||/Z \fa%1(\u0011Et)\u0010\u0001C)/M1\r";
      m[37] = "\u0000ys!d\u000e\u000ep4)c\u0015CqyhEQ\ts;\u000f;\bUE\u0011}YV(Q\u0011\u001fN7\u001f$\u0004(tY*e\r\u0006O8\u0003J9\u001fb\u0010[U\u001e\u000ba#\u000f,\u001a~`'\u0003k>\u0003?6.$>z_P9*\u0010\u000bN\u0004:kn{y2\\}\u0019\u0003j5$h4~T* V,\u0001u(Tu\u001a6t";
      m[38] = "[\u0003F\u001ah,[\u0003QFd#AHQXd6F9\u0003\u00020r";
      m[39] = "Wc\n\n$SWc\u001dV(\\M(\u001dH(IJYL\u0017q";
      m[40] = "8L\u0005k\r%&D\u001f$o9!Y";
      m[41] = "g~U%\u00160yvOjq1hmB0W7";
      m[42] = "\u0015&\u0016S=\u001e\u001b/Q[:\u0005V.\u001c\u001a\u0007\u0018\t;\\IbA\u001c-@v,><{MK#(\u0011\u001b\u0000n\u0002:@zbF%GHuAQ;\u0002J\u0017\nV9C\u0017{lV\u0015\u001207\u000em# \u001a m\bg\u0018\u0010qhJg'?zzi8I>\u0002oumG\u001bpr\u0006$\u0017\u0016\u000eoo#&I4B\u007f6";
      m[43] = "i+pBWYi+g\u001e[Vs`g\u0000[Ct\u00115^\f\b";
      m[44] = float.class;
      n[44] = "java/lang/Float";
      m[45] = "En";
      m[46] = "p\u0004DtQ_~\r\u0003|VD3\fN=r\tYU>hVvt\f\u0006!pI_3\t/K\u0003R\u00129+nb\u007f\u0019Yk\u0001dK(\u0001QtFdW\t.[hy\u0017[HPT~\u0011\u0006-\u000bC{$\u001cROiy9.)rf+\u0004\u0001Nyv-5\u0006,\bVm\n\u0004{Q\u007fl1$I\u0001ty\u0011S~R";
      m[47] = "_BXDs\u0010QK\u001fLt\u000b\u001cJR\ruLuq\u0011Ay*\u0004aExw&}e2|\\,vL\u001blR=k}1kW:Yf?G\"=bwGdC9HJ?\u001fx9W\u0010<av\u0016tp&hK9XC?Kr\u000es\u0017\u0001Ex\rZw>nk6fvBLVKtN7KT*~p!ov";
      m[48] = "\u0015Lax'q\u001bE&p jVDk1\u001ck\u000fD\u0018]\u0018L1]9m#S\u0019m\u0002-'y*\u001f<Q\f,2o>]\u0000]\u0017pzl\u007fP\nz&E\u001dM j\u0001S?/\u0002f=,xF4[5b}{5f\"Q~-\tA\u0007|w.\u0002s&~\u001er\f\u007f\u000es/\\=S\u001fg$m6G\u0004-|";
      m[49] = "D\u0015eTpLJ\u001c\"\\wW\u0007\u001do\u001dh\u0016M\u0013;|[`Q5?Isb\\\u0015\u001dxaJm;{\u000bwJaB&_(Nz?1\u0001[wp@'lRPjDy\r|t~\u001eyixGHG\twTih\u0017y}N\u0013k\u0014&\bxvH\u0005\u0018tmyEF&T+\u001aQA\u001b@/QH\u0013%lT";
      m[50] = "}$A^oU4rY\f\rA)4\u0002LL[Keq\u000bqA@YxN1\u007fiRTzhDC drg\u001cc`_Ao\u00195ETqVaXI\u007fA_OUc\\Y|bNWY\nqTe[avqzOU[a@H>~GwG]Df\u0006nVtH[ft7HYaAo0|Jh\u00053tJ=\"A]s^h\u0018VOa\\5a\u0000\b0\u001b\u0005";
      m[51] = ".,\u0003oxS(<Lq\u0003E 4\u000exy+!-\u001d+~\u00139 \u0013n\u0003D=!\bn{B-n\u0016\u0015";
      m[52] = "\u001e.\u000e)si\u0018.\u001cqIa\u001a.\f&-`{<\u0019 1=\u0002j^qv\r";
      m[53] = "\u001d\u0017R\u001aH=\u000bZ\u001c\u001a24\u000e\\A\u0003WO\u001dZ]\u0010I7\u001bJ\u0012\u000e2";
      m[54] = "11Y\u0006S714MPk)xb\u001fTU7=2}V5):/uB\u0002*0v}R\u0019'\u0011\u0005M\u0005\u000664\u001c}p;w(\r\\Z\u0001r\u0004\u0003\u001eqW\u0015\u0017\u000bL\u0003[\b)\u0016^M3 4%Yd\u001a)\u0012r\u001c\f\n&4\u0000x@'/\u001f\r\u001bP\u0019\",\f]c*/\u001b\nNr413\u0012^=\r>6#_\u0006\u0015<%\u007f'D\u0005tn0IC\u0011!T0KFP<k*\u001c@\u0007L";
      m[55] = "H%j8\u0016\u0017M8dkp\u0012\u001b#4b\u001c Hfn5pL\u000f3>g\bNH!j\u0005";
      m[56] = "5&n!&\\ou-~If&-zY3z,Lz*8W'LaT%\\\u001a{H&ur?lbt\u0007i8]Bu\u0015r1Loc\u000e\u0006\u000bpl*7\f+{~}-h*fh`\u0007P\u0019Pu{v\bmJKR1\\\u0006n{Jx{\u0012JOi\b\n+kjY6k+TMPwD\n/t\u001bw\u000blqbpt\r9o\u0010r5Z.&i$r\u000bi\u0016";
      m[57] = "T6\fzi/\u0001p\u001cp\u000b2Gc8y4\r\u0011u\u0002/i\r\u0000*8\b5\u000e\u000b\u0017\u0017\u0011p3;\t\"\u000fv9\u00143  D\u0015$\u007f9\u0013`7*\u00017(T'\u000ft\u0005\u0004k\u0010Q\u001e7;p\u001e\u0010\t,\u001fJ>1\u0004\f't\u000642\u0004\u0007Z84#[<F*Tq#-v\u0017\f\r)>@3Q\u000f\u0006A;=\u0004?\u0004(p:\u0017qe8eoQ1\u000b?q:k6\u000by1)\u00051\u001f,\u000b";
      m[58] = ")E!#5O!H/.ZI/\b )6{~I|qf,y\r,$8T{J>pZ";
      m[59] = "\u0001s\n\u0001T\u0007\u00031\u001fE4\u0004]!\u0004\u001fo-=v\b\u001cXP\u001fu\u00009\u000e*+b-8[\u000b=v^9x<:m !D]\f1W\u0014u\u0011,T\u0017\u0012t/;2\u0017Gi]@_7\u0001t\u000e\rc\u001f\"\u0005[\bl\u001e*u>#q\u001c\u001dF](N2?[^)}Q>\u007f-*h\u0015\u0013U1/s(x\u000f\u0018\u001dg\f\u0000\r_\u000f3n";
      m[60] = "6l]>\u007fW\u007f:El\u001dCb|ZhqM16A7GK \nycw\u001e!3\u001c0qV\u000b?o\u001d_\u001b\n\u0000c\tGL)>c\tw\u0016\u001c\u001d\u0019\u001cPa\f\nI\u0012V\u001ct*r\u0018#l\t>]/_z\u0015\fe?!D\u0001\u000b\u0019\u0012Sg'\u000e\u0013lR|\u007f\"c\rBM\u00136g\u0010#Gq\rGSdHvj]=c\\#P\u0018*qL,(\u001amc\u0018N";
      m[61] = "VS\u0002-E\u0019\u0003\u0015\u0012''\u0004E\u0006S}m,1i/O\u0019\b\u0003\u0011\u0006-x\f4D2lZ(\fn2p\u001c\u001d/{\bY\\\b\fk4Ma\u0006\ta[(X\u001b*W;|V\u0005\u0018D\u001aF\u001b['I6H]\u0019/dTIV\u001b\u0015\u00179ie\u001a \u0015V{\u001f]2D\u0006gB;\b\u0017\u001b|ZQ\u0006@*\u0016^\u000fQ\u0010\u0015xY\u001b\u0004*\u0012x\u001f[\u0017D\u0015lJa\u0000V\u0007n\u0017\u0018V\u0011V)'";
      m[62] = "\u001f`cu4\u0019\u001a}m&R\u001cLf=/>.\u001b&`qby\u0011p283\u0010Zw!vRBXv7**@\u001fdcH";
      m[63] = ")u*N'hb0)\u0016\u0017g.!+@ka(L*G}k+6+@(hR";
      m[64] = "s[?I\u0019L7OhOi\u0011 Ub\u0015\u0005#s\u0016?ISt4G:H\u0017\u001a3Sor";
      m[65] = "\u0004l\u001cx\u0016{EyIy) T,^`X*5P\u0017GX\n\u0004;ryP\u001aC0J}L:H\\gb@<AJA|n4<I\u0017\u007f\u0017\u00151jRMh\"\u0015K\u0017[\u0013\u0015H\u007fq-M)\u0016QW%K{\u001a\u007fC'u'\u0002i\u0017Yy(G\u007fqOm\b5i^dR{\u001eK\u0014M\u0019\u001aIN\u001c\u001dU5\u0019f\u0013-V&\u001ci,`N{\u0015c\u0013`\u0016>\u0011\u0000Qz\u0017(\u001b?Q\"R,xiPqQu\u0001?\u0017 \u0016E";
      m[66] = "\r$gV+r\u000e8+FTh\u000e99M8ZZzf\u0015k\r\u000f>cO/=\u0006?+VT";
      m[67] = "%K$.gCp\r4$\u0005^6\u001e?htTWbvOttf\t\u0013q|d!\u0002+u`D*n\u0006jlB#x tBJ^{vw;kSX3ED\\wyvS?k*M\u0010%aWtc6-g\u0005xM\"/YY`[vQUV%M\u0010GAvW[?l~\u0005|yuE5d+|}\u0015|U\"\b3{{Aw24{=\u0001d\\3oh;+K'/{Ck]&)\u0005Rf^5%|\u0004!\u000fr\u0015";
      m[68] = "\u0013\u0006^\u001b\u0018\u001f\u0013\u0003JM \u0001ZUR]Q\u000b;)\u001bzQ+\nB~DY;MIF@E\u001bF%k_I\u001dO3MAg\u001520\u001bB\u001e4?\u0013^pa\u0003\u001b2\u001bf\u001a4F\u0006}\u0010D\b\u0018([\u0018BZ\u0014\u0006O\u001a|\u0006\f\u0010\u001bdp\tI\u0006}rd);\u0010RY[Z\u00102\u0018p\u0010;G7\u0010 ^\b\rBP\u001fD_\u000b\u0015 YN\\L\u0007N^Z\tvBYLJ\u0006\u000e@\u001e^\u001ed\u001f\u0005LX\u0010\u001dIB\u001d\u001f ";
      m[69] = "gW\u0015\u000b)<&O\u0011ZL2r\u0018-\u000fs\r$\u000e\u0017Y.\r5Q-~r\u000e>l\u0002g73\u000er7y19!H5V\u0003\u0015\u0011\u0004,e'7\u001fz\"^\u0013':\u000f\u0010r,\u0010de\"M7\u001e%r9i\r>\u0004\u007f\u0019Q3\u0006\u0001I\u0011q\u001d8\u0001XNJ\u0001*a\n6[1\u00179v<H\u00073dt\u00137v=7^LT+(1Jp\fr+4\u000b\u000eTv:84\tYtm Z\u000eM!WeM\u001c]./g\n\u000e\tL";
      m[70] = "qUw\u0013f\u00060Y&\u0007\u0018\u0003#\u000bd\u001ei\tBw-9i)s\u001cH\u0007a94\u0017p\u0003}\u0019?{]\u001cq\u001f6m{\u0002_\u0017Kn-\u0001&6FMh3Y\u0001bl-%\"6?XKS|\navm[zXmXyYD\u0004uN-'H\u000b0XK1\\+BNd\u001acXil.3(9>i&cbWr[q\u0005#\u0003m\\\u0016\u0005j\u0004b_-\u001dh\u0017>'";
      m[71] = "1AD;qi7AVcKl/fH1$i9V/e2a>XWgusj:";
      m[72] = "'5Em\u0005c\u007f1Ta:xqwY`VJ#:\u00016:-vdIfSfqw\u0007\u0007";
      m[73] = "@Sf\r\u0013\u001aAT3\u000ej\u0006VMp`T]\u0001Z~\u000bW[TD\f";
      m[74] = "_@@{\u0018\u000eL\u0015\u001er\"\u0016\u0003S\feS\u001cb/EBS<SD |[,\u0014O\u0018xG\f\u001f#5gK\n\u00165\u0013ye\u0002k6Ez\u001c#f\u0015\u0000Hc\u0014B4E^\u0018#\u001f\u0000#(F\u001fA.\u0005 @MM\u0000\u0011\"~\u0011U\u0016E\\r\u001e\u0010\u0000#Jf>b\u0016\faYMI4FH\u0012,\u001e1N\u0018[\bO\u0001Gf]\u0019\u0012E~c\u001b\bHO\u0010(^\u000b\u0010\u007f";
      m[75] = "`K1$\u001f5eV?wy03Mo~\u0015\u0002`\t0(yn`Me&\u00076d\\i\u0019";
      m[76] = "\u0017g\tV\u00131Oc\u0018Z,*A%\u0015[@\u0018\u0013hK\u0004,tU5\u001f^Tv\u0012'K<";
      m[77] = "\u0010\u0017\u0016y>=\u0016\u0007YgE \u0016\u0013;d\u0004#\u0003k\u0005lt*N\u000b\u0001c=z\u007f\nZr#.\u0005[\td$E";
      m[78] = "\u000eUAVk2UTPff(K5U\u0002z#7\u0012R^=0Y\u0015F\u000b\u0007";
      m[79] = "\f#\t\u0007\"u\n<\u0017\u001e\u001f~\u00058\u0006\u0019\u001f}\u0006{Q\u001bqz\u0012.k\fch\u0010s\u0012Z$9WC";
      m[80] = "\u00060u\f0-\u0003`cIZs\u0016wT5\u0007ft7o/9ga4ANgMg>::'[\u0006`E\u0010=GV'm>6Hq\nXC De\u0006X63+\u007f:1\u00161M}'uK3H\u0006+j>*m{?{!4{_\nK\u0014*xV06\u000f5vx$K47)\u007f\u0016TM\u001cxf\u0014Usa(F15\r9,W=\n\n4.\u0000%d\r {:\"dK`hT%p\u001eZ";
      m[81] = "\u0005C\u0004\u0001S6\u0000^\nR53VEZ[Y\u0001\u0000\u0000\u0007\u0000\u0005V\u0005K\u0007\u0007EnA_P\u00015";
      m[82] = "??2vEDg;#zz_i}.{\u0016m;0p'z\u0001}m$~\u0002\u0003:\u007fp\u001c";
      m[83] = "Gr KeK\u000e$8\u0019\u0007_\u0013b2\u001fUQz$\u0019Cv}g)\u0002i>v|\u001e/DHj\u0004(7DeDm\u0013ok:h]\u0016oCj\\m\u0010`\u001dYX|\u000b\"MN\u0004S<!e}\u0002\u007f\u00000WB\\S\u00025oCbr5\u0004a:@v\u0005g]7do\t,XZ\u0000zr$d{Bm?:&~T\u0007t Hy@RNe_kP]6g\u0018y\u0004?";
      m[84] = "cm\u001dI]f6+\rC?{p8*4bn\u0012x\u0011.\\o\u0007{?O\u0002E\u0001qD;BS`/;\u0011XO0h\u0013?S@\u0017E&BEL\u0003I&7V#\u0019uO\u0017TE\u001bh\u000bJV@`d\u0014?Oe\u001dp\u0005 Qs9E5\u0015Op0\u007fH\u000eP~\u001ek55R!\u0019Y*Lyp\u0000[+r\u000ft3d\u0015\u001bDs *t\u000bQ&fj\u001a\fEs\\m\u001aJ\u0005`2j\u000e\u001f?";
      m[85] = "sP\u0004Di\u001an\u0017\u0012\u0016\f\u0005&F\t\u0001}\u000fG:@&}/vQ%\u0018u?1Z\u001d\u001ci\u001f:60\u0003e\u00193 \u0016\u001dK\u0011N#@\u001e20C\u0000\u0005,M\u0007g!@:60:\u0015&Lh\fd;\u0000Dn^h\u0015\u0014FP\u0002p\u0003@8\\\r5\u0015&.H-G\u0003\t\u0005w^l!C,<?;$K|u\u001bj\u0014B\u0002s\n7P{\u0005bX0\u0014\u0015\u0002v\r\n\u0010J\u0001p\u0007lQ\u001e\u001ew`";
      m[86] = "\\L:Dv\u0005\u0015\u001a\"\u0016\u0014\u0011\b\\\b\u0012jK\u001d\u00159FM\u000ed\u001d\bjP\u0011a\u0002$H-\u001da+6Y)8d\u00114`mLX)\u000e\u0013M\u0013F\u0011\nhK\u0004GA?JO,\u001f.=Ms\u0018\u001539RH\fNL\rim\u0012o2&O\u007f\u0018F\u0016\u0007yX9j\n~ST\u0005M\t\u001an-9nI\u000b)/JX\u001a{WwNI\u0016DPzL\u001e\u000e*Wn\u0019$K=E~\u0016\\IzW*t";
      m[87] = "l\u0001P\u0006\u0006C4\u0005A\n9X:CL\u000bUjl\u0006\u0011S\u0005=gUC\u001cXT,RPR9\u0006.SF\u000eA\u0004iA\u0012l";
      m[88] = "b\u0003M<?9e@\bfDgd\u0002T`(U9E\u000e?DnrDQ|tgs\fH\u0007/3h\u0013[d'>f\u001e4";
      m[89] = "\u001b\u001dRP[\u0001JNDW0\u0000\u0007E#O^C@^MHJ\u0016z";
      m[90] = "X\b\u0006\u007f4#S]\u0000pE&X\u001b\u001et)\u0014\fXA#~CX\u001b\u0010m<8D\u0019\u0014uE";
      m[91] = "3\u0007\u0002+5}r\u0012W*\n&cG@3{,\u0002;\t\u0014{\f3Pl*s\u001ct[T.o<\u007f7y1c:v!_/M2\u000b\"\t,4\u0013\u0006\u0001L\u001eK$\" \t\b0\u0013\u007f\u0014o~n/!:Ivh}-\u0014]tV!5\u0002\t\nZ.p\u0014o\u001cN\u000e\u0002\u0002@7q}) \n\u001e:\u001c~%\u0002Nv3.\r\r~u +\u00022'v/7[Kq1~pk";
      m[92] = "\\#\r\u0006p\u001e\u00187Z\u0000\u0000C\u000f-PZlq\\n\r\u0006;&\r`NMzT\u001b-\u0000M\u0000";
      m[93] = "_n\u00104*Z^iE7S@M{<4#\\$;\u000359B\\9D'm ";
      m[94] = "k?wzS\u0004ba'}>\f-w$\bw\u000eb\u0007H\u0016dYg\u0004ew\u0004\u0015f\u0012j6\u0006\u00068a\u007fxyTG\u001c&\u000fO6x\u001d (w\u000f<8w\u0004\u007f\fFac)t\fk7!\u0005w z8ex\u0003S_\u0015v\u0002x\fA;\u007f!x\rj1|\u0018s.l\u0017T4oV;\u0001u:o$H\u0001dFG\u00079af(@\u0013l[#?R\u0003c#!x@W\u0001";
      m[95] = "\u0000?Yu1\u0013\u001b\"VuC\u000b]v\u0018*,\u0015\u0012\u00039Y|\n\u0012!8G;/\u00006\u0004.| +\u0016(]#/616K\u0013\u00156\"\"M,-\f6\bs&T\r8\u0018n>+-%*P\u0011,@\u001e\bT|\b\u00168>x\u001fU\u0016:(^ \u0013\u001c>\u0001V|%O\u0017Wu\u0000_\u001b9,o\n+J!<\u0017:\u0000I`\u0019y=\u0014\u001cZ\u000ek/\u0016A#X,~Qq";
      m[96] = "GB<_\r\\B_2\fkY\u0014Db\u0005\u0007kG\u0000>]k\u0007GDh]\u0015_CUdb";
      m[97] = "\u0010*nEM\u0010K+\u007fu[\u0001Wyi\u000eLlPz+O_\u0002Wn~uX\u0002\u0011.m\u001b_\u0016D\u0014";
      m[98] = "\u0006\"sI}\u001b\u000b7*\u0018\u001d\u000bV2\u0014Oy\u0019VNt\u001b'\u0003I%w\u001dr\u001d;";
      m[99] = "0Z\b\u000fsRj\tKP\u001cfb\u001bFD$J\u0011\u000b7\bV\t\u0014\r\u0004Iz\u00050\u0001<{ZQ)$6\u000ff\u007f*\u0016\u0013q{f\u0013R\u0013\f\u007f\u000797M\u000f!|(\u0005\nuXTl\u0001\u001bWEj3\n)w-_\u0012\u00011\tnAc\u0001=NN{\u0015\u0006<VMs\u000f8ORx\u007f\u0001\u0017:Gf\u00001Q$5\u007fH!\u0003J\u000b'C.\u0015vLr\u0000i\u0014\u0018KfUS";
      m[100] = "\u001cJL\u0019i&\u0006\u0014S\u0011\u00007\u0017\u0014M\u0006G'~\t^S:7\u0010\u000eJ\u0006\u0000+D\fB\u0002o1\u001a\u0013Jk";
      m[101] = "*~!j*Sdy77UE||(<<IEr(,8/ b ;7W\"%2oU";
      m[102] = "7\b\u0017o\u001d\u000b1\u0017\tv \u001f\u007fD(5\u001f )R\u0012cB 8\r(D\u001e#30\u0007][\u001e\u0003.2C]\u0014,\u00140lo8\u001cX)_K\u001a\u0012&'d\u007f\n7S\u0015H@=i9'w[3(.<Sa\u0013\t#\u001ck_+\f\u0015\u0014Kq\u0015\f\u0004Kpm\u0007lV3a]:4*9rk\u001ei(\u0016\rC\n!\u0001I3\u001b\u0001.\u0017utNBi\u0016\u001bsZ\u0017SS\faJ\u0018+QKs\u001ez";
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
            "me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 't' && var6 != 'm' && var6 != 'G' && var6 != 216) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'd') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 245) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 't') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'm') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'G') {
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
               var10 = v(623676397361354L);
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
               case 0 -> 39;
               case 1 -> 17;
               case 2 -> 26;
               case 3 -> 52;
               case 4 -> 57;
               case 5 -> 7;
               case 6 -> 24;
               case 7 -> 11;
               case 8 -> 19;
               case 9 -> 54;
               case 10 -> 34;
               case 11 -> 60;
               case 12 -> 37;
               case 13 -> 27;
               case 14 -> 47;
               case 15 -> 61;
               case 16 -> 38;
               case 17 -> 45;
               case 18 -> 48;
               case 19 -> 23;
               case 20 -> 58;
               case 21 -> 41;
               case 22 -> 55;
               case 23 -> 3;
               case 24 -> 13;
               case 25 -> 43;
               case 26 -> 50;
               case 27 -> 56;
               case 28 -> 0;
               case 29 -> 8;
               case 30 -> 6;
               case 31 -> 4;
               case 32 -> 5;
               case 33 -> 63;
               case 34 -> 53;
               case 35 -> 59;
               case 36 -> 10;
               case 37 -> 22;
               case 38 -> 28;
               case 39 -> 2;
               case 40 -> 21;
               case 41 -> 44;
               case 42 -> 33;
               case 43 -> 1;
               case 44 -> 25;
               case 45 -> 18;
               case 46 -> 42;
               case 47 -> 12;
               case 48 -> 20;
               case 49 -> 9;
               case 50 -> 40;
               case 51 -> 14;
               case 52 -> 15;
               case 53 -> 46;
               case 54 -> 31;
               case 55 -> 30;
               case 56 -> 35;
               case 57 -> 16;
               case 58 -> 49;
               case 59 -> 62;
               case 60 -> 51;
               case 61 -> 36;
               case 62 -> 32;
               default -> 29;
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

   public String getInfo() {
      try {
         if (this.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC) {
            return c(27611, 10142);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      int var1 = f<"d">(
         f<"d">(
            f<"d">(
               f<"d">(
                  f<"d">(
                     f<"d">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5732524100542561L),
                     6492724311859431L
                  ),
                  3770421226992370L
               ),
               (Predicate<ItemStack>)var0 -> {
                  try {
                     if (f<"d">(var0, 5089470328446108L) == Items.field_8287) {
                        return true;
                     }
                  } catch (InvalidIdentifierException var1x) {
                     throw a(var1x);
                  }

                  return false;
               },
               3654018644530627L
            ),
            ItemStack::method_7947,
            5453399135070288L
         ),
         6297636287045110L
      );
      return f<"õ">(var1, 7077981243989879L);
   }

   public void m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2(int var1) {
      try {
         if (this.m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup == -1) {
            return;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      f<"õ">(
         this.m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup,
         this.m$$CzDqU3G899XO27c2MVHNkftDfk6boSeBSUbLpImWORw6aepC1kStHEjmbqTmxHOYkmkSzWfAuNRmLzuJ7ZyWUed70LH0KJSZr,
         SlotActionType.field_7791,
         4778020869986003L
      );
      this.m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup = -1;
      this.m$$CzDqU3G899XO27c2MVHNkftDfk6boSeBSUbLpImWORw6aepC1kStHEjmbqTmxHOYkmkSzWfAuNRmLzuJ7ZyWUed70LH0KJSZr = -1;
   }

   public boolean m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$I5FE1AQlOJBkdlvWtBcOPjja7yeOSBFs9CBrXE5JqJrISg3vJTQKGRodnBOfcw2LBoaj8ONlOL5K2x3DUMR5llnDqNMFsB3e4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 04: ldc2_w 6925266132834440
      // 07: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c: checkcast java/lang/Boolean
      // 0f: ldc2_w 7143535807149364
      // 12: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ifne 6a
      // 1a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1d: getfield net/minecraft/client/MinecraftClient.field_1765 Lnet/minecraft/util/hit/HitResult;
      // 20: ldc2_w 6371189944234336
      // 23: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/util/hit/HitResult$Type; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: getstatic net/minecraft/util/hit/HitResult$Type.field_1333 Lnet/minecraft/util/hit/HitResult$Type;
      // 2b: if_acmpeq 97
      // 2e: goto 35
      // 31: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 38: getfield net/minecraft/client/MinecraftClient.field_1765 Lnet/minecraft/util/hit/HitResult;
      // 3b: astore 3
      // 3c: aload 3
      // 3d: instanceof net/minecraft/util/hit/BlockHitResult
      // 40: ifeq 6a
      // 43: aload 3
      // 44: checkcast net/minecraft/util/hit/BlockHitResult
      // 47: astore 2
      // 48: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4b: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 4e: aload 2
      // 4f: ldc2_w 4679548009314458
      // 52: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 6219700695069218
      // 5a: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 4137571176674749
      // 62: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifne 97
      // 6a: sipush 30779
      // 6d: ldc2_w 149569153107217976
      // 70: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 73: iload 1
      // 74: bipush 4
      // 75: iushr
      // 76: ixor
      // 77: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7a: bipush -1
      // 7b: ixor
      // 7c: bipush 2
      // 7d: ishl
      // 7e: isub
      // 7f: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 82: iload 1
      // 83: iand
      // 84: ixor
      // 85: ldc2_w 6650905113454070
      // 88: invokedynamic õ (IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ifeq 9d
      // 90: goto 97
      // 93: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 96: athrow
      // 97: bipush 1
      // 98: ireturn
      // 99: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 9c: athrow
      // 9d: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // a0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // a3: ldc2_w 3937210733333148
      // a6: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: ireturn
   }

   public boolean m$$D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G(ItemStack param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic net/minecraft/enchantment/Enchantments.field_9101 Lnet/minecraft/registry/RegistryKey;
      // 03: aload 1
      // 04: sipush 3287
      // 07: ldc2_w 4056184596610983069
      // 0a: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 0d: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10: sipush 14007
      // 13: ldc2_w 236571930592215229
      // 16: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 19: ishl
      // 1a: i2l
      // 1b: lxor
      // 1c: iload 2
      // 1d: sipush 14007
      // 20: ldc2_w 236571930592215229
      // 23: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 26: iushr
      // 27: i2l
      // 28: lxor
      // 29: l2i
      // 2a: ldc2_w 4872405012295158
      // 2d: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifne 3b
      // 35: bipush 0
      // 36: ireturn
      // 37: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3a: athrow
      // 3b: aload 1
      // 3c: ldc2_w 5788590391410236
      // 3f: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ifeq b5
      // 47: aload 1
      // 48: ldc2_w 5350633827132910
      // 4b: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifne b5
      // 53: goto 5a
      // 56: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 59: athrow
      // 5a: aload 1
      // 5b: sipush 2031
      // 5e: ldc2_w 5438812848656364014
      // 61: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 64: iload 2
      // 65: bipush 3
      // 66: ishl
      // 67: ixor
      // 68: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6b: sipush 14007
      // 6e: ldc2_w 236571930592215229
      // 71: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 74: iushr
      // 75: iadd
      // 76: iload 2
      // 77: ixor
      // 78: ldc2_w 6872621608856982
      // 7b: invokedynamic õ (IJ)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 83: isub
      // 84: ldc2_w 5658459211363638
      // 87: invokedynamic õ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: aload 0
      // 8d: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$o7n6oRGwNOU1JA7IenfPZUGlZcZNrkjNuWgGjkVk1fBoVLG7poQhCS7HvCjpyIsnE3vA2UC2Fvn5GPtBxvgRTlEAopoVh1Kok Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 90: ldc2_w 6925266132834440
      // 93: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: checkcast java/lang/Integer
      // 9b: ldc2_w 5532025184755186
      // 9e: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: if_icmpge b5
      // a6: goto ad
      // a9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // ac: athrow
      // ad: bipush 1
      // ae: goto b6
      // b1: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b4: athrow
      // b5: bipush 0
      // b6: ireturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = 250
   )
   public void m$$O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP(
      VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx param1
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
      // 001: sipush 11314
      // 004: ldc2_w 4455997484249449598
      // 007: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 00a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: sipush 2966
      // 010: ldc2_w 205061342523964826
      // 013: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 016: iushr
      // 017: sipush 11224
      // 01a: ldc2_w 4227341768371150285
      // 01d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 020: iand
      // 021: i2l
      // 022: lsub
      // 023: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 026: sipush 13961
      // 029: ldc2_w 3578255367735640237
      // 02c: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 02f: iand
      // 030: i2l
      // 031: lsub
      // 032: l2i
      // 033: sipush 13961
      // 036: ldc2_w 3578255367735640237
      // 039: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 03c: iand
      // 03d: sipush 19575
      // 040: ldc2_w 6128214970829961831
      // 043: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 046: ishl
      // 047: sipush 3634
      // 04a: ldc2_w 292353440693036667
      // 04d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 050: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 053: sipush 19575
      // 056: ldc2_w 6128214970829961831
      // 059: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 05c: iushr
      // 05d: sipush 13961
      // 060: ldc2_w 3578255367735640237
      // 063: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 066: iand
      // 067: i2l
      // 068: lsub
      // 069: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06c: sipush 13961
      // 06f: ldc2_w 3578255367735640237
      // 072: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 075: iand
      // 076: i2l
      // 077: ladd
      // 078: l2i
      // 079: sipush 13961
      // 07c: ldc2_w 3578255367735640237
      // 07f: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 082: iand
      // 083: ior
      // 084: ldc2_w 4269711441222608
      // 087: invokedynamic d (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifeq 094
      // 08f: return
      // 090: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 093: athrow
      // 094: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$ahwKv6Q98EHXax9QNwHMAeqslFJFMllVrKMhrdGo3PJDzNtq8n0UQFHe7jhvR9FDr9U6BDZ6I1JZnocqr9vU1UOAvvOk4G496 Lme/mioclient/m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy;
      // 097: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 09a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 09d: bipush 1
      // 09e: ldc2_w 6034215082459752
      // 0a1: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 2
      // 0a7: aload 2
      // 0a8: ldc2_w 4961976897770115
      // 0ab: invokedynamic õ (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: sipush 25522
      // 0b3: ldc2_w 1015188378028397972
      // 0b6: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0b9: bipush 5
      // 0ba: iushr
      // 0bb: sipush 2354
      // 0be: ldc2_w 6163963833256820489
      // 0c1: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0c4: sipush 24950
      // 0c7: ldc2_w 1398131599951845212
      // 0ca: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0cd: ishl
      // 0ce: ior
      // 0cf: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d2: sipush 12373
      // 0d5: ldc2_w 1340468405628110402
      // 0d8: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0db: ishl
      // 0dc: ixor
      // 0dd: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e0: sipush 13961
      // 0e3: ldc2_w 3578255367735640237
      // 0e6: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0e9: iand
      // 0ea: isub
      // 0eb: sipush 17475
      // 0ee: ldc2_w 1815862101454811759
      // 0f1: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0f4: iushr
      // 0f5: sipush 2354
      // 0f8: ldc2_w 6163963833256820489
      // 0fb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0fe: bipush 5
      // 0ff: iushr
      // 100: sipush 2354
      // 103: ldc2_w 6163963833256820489
      // 106: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 109: sipush 837
      // 10c: ldc2_w 9187802555865019748
      // 10f: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 112: ishl
      // 113: ior
      // 114: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 117: sipush 15648
      // 11a: ldc2_w 8733098140983397125
      // 11d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 120: ishl
      // 121: ixor
      // 122: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 125: sipush 13961
      // 128: ldc2_w 3578255367735640237
      // 12b: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 12e: iand
      // 12f: isub
      // 130: sipush 2776
      // 133: ldc2_w 8859765533136174327
      // 136: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 139: ishl
      // 13a: ior
      // 13b: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13e: sipush 19575
      // 141: ldc2_w 6128214970829961831
      // 144: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 147: iushr
      // 148: ixor
      // 149: ldc2_w 3856734486773341
      // 14c: invokedynamic õ (Ljava/lang/Object;IJ)[F bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: astore 3
      // 152: aload 0
      // 153: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC Z
      // 156: ifne 227
      // 159: aload 0
      // 15a: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$6nXV8AfvLQZa9hu7om4QaBjp6X2R6oRIj0aS4nd03QgQ9ta38go773jGt6mIEq1cs3WEAI09ukjk9m6OB02Lf0XuJXRiTu4Md Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 15d: ldc2_w 6925266132834440
      // 160: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: checkcast java/lang/Boolean
      // 168: ldc2_w 7143535807149364
      // 16b: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ifeq 227
      // 173: goto 17a
      // 176: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 179: athrow
      // 17a: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 17d: aload 3
      // 17e: sipush 1036
      // 181: ldc2_w 1546651550609224196
      // 184: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 187: bipush 5
      // 188: iushr
      // 189: sipush 23004
      // 18c: ldc2_w 398822944796798926
      // 18f: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 192: sipush 837
      // 195: ldc2_w 9187802555865019748
      // 198: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 19b: ishl
      // 19c: ior
      // 19d: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a0: sipush 15648
      // 1a3: ldc2_w 8733098140983397125
      // 1a6: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1a9: ishl
      // 1aa: ixor
      // 1ab: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ae: sipush 13961
      // 1b1: ldc2_w 3578255367735640237
      // 1b4: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1b7: iand
      // 1b8: isub
      // 1b9: sipush 23603
      // 1bc: ldc2_w 6663107169554393644
      // 1bf: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1c2: iushr
      // 1c3: sipush 23004
      // 1c6: ldc2_w 398822944796798926
      // 1c9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1cc: bipush 5
      // 1cd: iushr
      // 1ce: sipush 23004
      // 1d1: ldc2_w 398822944796798926
      // 1d4: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1d7: sipush 837
      // 1da: ldc2_w 9187802555865019748
      // 1dd: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1e0: ishl
      // 1e1: ior
      // 1e2: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e5: sipush 15648
      // 1e8: ldc2_w 8733098140983397125
      // 1eb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1ee: ishl
      // 1ef: ixor
      // 1f0: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f3: sipush 13961
      // 1f6: ldc2_w 3578255367735640237
      // 1f9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 1fc: iand
      // 1fd: isub
      // 1fe: sipush 19265
      // 201: ldc2_w 7328079391366118727
      // 204: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 207: ishl
      // 208: ior
      // 209: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20c: sipush 19575
      // 20f: ldc2_w 6128214970829961831
      // 212: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 215: iushr
      // 216: ixor
      // 217: bipush 1
      // 218: ldc2_w 4830159837504782
      // 21b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IZJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: goto 227
      // 223: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 226: athrow
      // 227: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 22a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 22d: getstatic net/minecraft/item/Items.field_8287 Lnet/minecraft/item/Item;
      // 230: ldc2_w 4374907129251750
      // 233: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: istore 4
      // 23a: getstatic net/minecraft/item/Items.field_8287 Lnet/minecraft/item/Item;
      // 23d: sipush 30238
      // 240: ldc2_w 5726707046423838739
      // 243: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 246: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 249: sipush 13961
      // 24c: ldc2_w 3578255367735640237
      // 24f: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 252: iand
      // 253: isub
      // 254: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 257: sipush 19575
      // 25a: ldc2_w 6128214970829961831
      // 25d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 260: iushr
      // 261: sipush 13961
      // 264: ldc2_w 3578255367735640237
      // 267: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 26a: iand
      // 26b: iadd
      // 26c: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 26f: ixor
      // 270: ldc2_w 5950922644272844
      // 273: invokedynamic õ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: istore 5
      // 27a: iload 4
      // 27c: ifne 2df
      // 27f: iload 5
      // 281: bipush -1
      // 282: if_icmpne 2df
      // 285: goto 28c
      // 288: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 28b: athrow
      // 28c: aload 0
      // 28d: sipush 21539
      // 290: ldc2_w 4200064139370291775
      // 293: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 296: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 299: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 29c: bipush 1
      // 29d: ishl
      // 29e: ixor
      // 29f: ixor
      // 2a0: bipush 3
      // 2a1: iushr
      // 2a2: sipush 23126
      // 2a5: ldc2_w 6294119045505739869
      // 2a8: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 2ab: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ae: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b1: bipush 1
      // 2b2: ishl
      // 2b3: ixor
      // 2b4: ixor
      // 2b5: sipush 26631
      // 2b8: ldc2_w 5195303917340843567
      // 2bb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 2be: ishl
      // 2bf: ior
      // 2c0: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c3: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c6: bipush 1
      // 2c7: iushr
      // 2c8: ixor
      // 2c9: ixor
      // 2ca: ldc2_w 5878910956099925
      // 2cd: invokedynamic d (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ifeq 2df
      // 2d5: goto 2dc
      // 2d8: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2db: athrow
      // 2dc: bipush 1
      // 2dd: istore 4
      // 2df: aload 0
      // 2e0: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$cmTDdGMeDHn9TiMa0XEWfjR6CdJV8Xc4usyyq9QtybNCp96VB6sbZDRb1Bd9fB6vrbBXe7zEyBQr0q01TQO6p8DxUrXXoBDFE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2e3: ldc2_w 6925266132834440
      // 2e6: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: checkcast java/lang/Boolean
      // 2ee: ldc2_w 7143535807149364
      // 2f1: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ifeq 528
      // 2f9: bipush 1
      // 2fa: istore 6
      // 2fc: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2ff: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 302: ldc2_w 5244536270446480
      // 305: invokedynamic õ (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: ldc2_w 4486486088296769
      // 30d: invokedynamic d (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: astore 7
      // 314: aload 7
      // 316: ldc2_w 6565407897078498
      // 319: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ifeq 3a2
      // 321: aload 7
      // 323: ldc2_w 5204794127627116
      // 326: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: checkcast net/minecraft/item/ItemStack
      // 32e: astore 8
      // 330: aload 0
      // 331: aload 8
      // 333: sipush 7855
      // 336: ldc2_w 2973365540613961447
      // 339: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 33c: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 33f: sipush 13961
      // 342: ldc2_w 3578255367735640237
      // 345: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 348: iand
      // 349: i2l
      // 34a: lsub
      // 34b: l2i
      // 34c: sipush 13961
      // 34f: ldc2_w 3578255367735640237
      // 352: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 355: iand
      // 356: sipush 19575
      // 359: ldc2_w 6128214970829961831
      // 35c: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 35f: ishl
      // 360: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 363: sipush 19575
      // 366: ldc2_w 6128214970829961831
      // 369: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 36c: iushr
      // 36d: sipush 13961
      // 370: ldc2_w 3578255367735640237
      // 373: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 376: iand
      // 377: i2l
      // 378: sipush 15763
      // 37b: ldc2_w 979039175271093720
      // 37e: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 381: lsub
      // 382: l2i
      // 383: sipush 13961
      // 386: ldc2_w 3578255367735640237
      // 389: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 38c: iand
      // 38d: ior
      // 38e: ldc2_w 6080579767327768
      // 391: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ifeq 39f
      // 399: bipush 0
      // 39a: istore 6
      // 39c: goto 3a2
      // 39f: goto 314
      // 3a2: aload 0
      // 3a3: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3a6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3a9: ldc2_w 6790739300154183
      // 3ac: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: sipush 28284
      // 3b4: ldc2_w 6027982594439993414
      // 3b7: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3ba: sipush 21480
      // 3bd: ldc2_w 1112427639212598764
      // 3c0: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3c3: iushr
      // 3c4: sipush 13239
      // 3c7: ldc2_w 1405275539126224311
      // 3ca: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3cd: sipush 25012
      // 3d0: ldc2_w 7426276269808113578
      // 3d3: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3d6: ishl
      // 3d7: ior
      // 3d8: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3db: ixor
      // 3dc: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3df: sipush 13961
      // 3e2: ldc2_w 3578255367735640237
      // 3e5: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3e8: iand
      // 3e9: isub
      // 3ea: sipush 15648
      // 3ed: ldc2_w 8733098140983397125
      // 3f0: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3f3: ishl
      // 3f4: sipush 13239
      // 3f7: ldc2_w 1405275539126224311
      // 3fa: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 3fd: sipush 18047
      // 400: ldc2_w 3197071078819754072
      // 403: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 406: iushr
      // 407: sipush 13239
      // 40a: ldc2_w 1405275539126224311
      // 40d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 410: sipush 25385
      // 413: ldc2_w 3842486913663030539
      // 416: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 419: ishl
      // 41a: ior
      // 41b: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 41e: ixor
      // 41f: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 422: sipush 13961
      // 425: ldc2_w 3578255367735640237
      // 428: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 42b: iand
      // 42c: isub
      // 42d: sipush 30887
      // 430: ldc2_w 2345713435004260000
      // 433: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 436: iushr
      // 437: ior
      // 438: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 43b: sipush 12471
      // 43e: ldc2_w 4696604329259861655
      // 441: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 444: ishl
      // 445: ixor
      // 446: ldc2_w 6080579767327768
      // 449: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: ifne 4af
      // 451: aload 0
      // 452: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 455: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 458: ldc2_w 5290807371123845
      // 45b: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: sipush 17359
      // 463: ldc2_w 9078628423502919129
      // 466: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 469: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 46c: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 46f: bipush 1
      // 470: ishl
      // 471: ixor
      // 472: ixor
      // 473: bipush 3
      // 474: iushr
      // 475: sipush 13210
      // 478: ldc2_w 2733194254743864705
      // 47b: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 47e: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 481: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 484: bipush 1
      // 485: ishl
      // 486: ixor
      // 487: ixor
      // 488: sipush 29205
      // 48b: ldc2_w 5679279401782232076
      // 48e: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 491: ishl
      // 492: ior
      // 493: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 496: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 499: bipush 1
      // 49a: iushr
      // 49b: ixor
      // 49c: ixor
      // 49d: ldc2_w 6080579767327768
      // 4a0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: ifeq 4d3
      // 4a8: goto 4af
      // 4ab: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4ae: athrow
      // 4af: aload 0
      // 4b0: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$TPIxlJXLaNKtJ6gb5vMb7IwSK8j0UyOSpLcs8eM992n7NRerUfp83E012xBmZ9zxPxaYHlsDLpRiw3Qvsd5DpQiiZEBLHzKLd Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4b3: ldc2_w 6925266132834440
      // 4b6: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: checkcast java/lang/Boolean
      // 4be: ldc2_w 7143535807149364
      // 4c1: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: ifeq 4d3
      // 4c9: goto 4d0
      // 4cc: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4cf: athrow
      // 4d0: bipush 0
      // 4d1: istore 6
      // 4d3: iload 6
      // 4d5: ifne 4f1
      // 4d8: iload 5
      // 4da: bipush -1
      // 4db: if_icmpne 528
      // 4de: goto 4e5
      // 4e1: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4e4: athrow
      // 4e5: iload 4
      // 4e7: ifne 528
      // 4ea: goto 4f1
      // 4ed: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4f0: athrow
      // 4f1: aload 0
      // 4f2: bipush 1
      // 4f3: putfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC Z
      // 4f6: aload 0
      // 4f7: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$p6lZ6RoKk3tYmfPDCqzl0EKYkt51RFiunS5A3Ka0iRGFZQTJ4MWpCmCGhTcI71ZxSZRt4WakAfEE7KuVmVUwnHkC01DCkjCjf Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4fa: ldc2_w 6925266132834440
      // 4fd: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: checkcast java/lang/Boolean
      // 505: ldc2_w 7143535807149364
      // 508: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: ifeq 527
      // 510: goto 517
      // 513: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 516: athrow
      // 517: aload 0
      // 518: ldc2_w 3673713501158073
      // 51b: invokedynamic d (Ljava/lang/Object;J)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: goto 527
      // 523: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 526: athrow
      // 527: return
      // 528: iload 5
      // 52a: bipush -1
      // 52b: if_icmpne 53a
      // 52e: iload 4
      // 530: ifeq 81b
      // 533: goto 53a
      // 536: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 539: athrow
      // 53a: aload 0
      // 53b: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$GQicx9zDqSwwUXwA0EjPZ9t9RLqsP9shvD8vdlfdT2vRwwJEbbVEaPMnmdMo7Zjq8Zh4P6PEWZ7M6wOh1T66g1nXTlsLayUnG Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 53e: aload 0
      // 53f: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$ecLbGy3Hxux2VYN6mFuY2fQRt7g6YsuIgS2XK5Rosk9Y0WjmBhuoMikkpsbviveAieP8KC4eKct4VBrZBDi9EucbYSJ25oTV1 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 542: ldc2_w 6925266132834440
      // 545: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: checkcast java/lang/Integer
      // 54d: ldc2_w 5532025184755186
      // 550: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: sipush 25859
      // 558: ldc2_w 8039133953063572230
      // 55b: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 55e: sipush 15648
      // 561: ldc2_w 8733098140983397125
      // 564: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 567: sipush 15648
      // 56a: ldc2_w 8733098140983397125
      // 56d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 570: iand
      // 571: iushr
      // 572: sipush 18400
      // 575: ldc2_w 4803218212492276212
      // 578: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 57b: sipush 9443
      // 57e: ldc2_w 7202282845592490750
      // 581: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 584: sipush 15648
      // 587: ldc2_w 8733098140983397125
      // 58a: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 58d: sipush 15648
      // 590: ldc2_w 8733098140983397125
      // 593: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 596: iand
      // 597: isub
      // 598: ishl
      // 599: ior
      // 59a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 59d: ixor
      // 59e: imul
      // 59f: i2l
      // 5a0: sipush 5264
      // 5a3: ldc2_w 3951093415010411197
      // 5a6: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 5a9: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5ac: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5af: bipush 1
      // 5b0: ishl
      // 5b1: ixor
      // 5b2: ixor
      // 5b3: bipush 3
      // 5b4: iushr
      // 5b5: sipush 11488
      // 5b8: ldc2_w 6986740474805263043
      // 5bb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 5be: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5c1: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5c4: bipush 1
      // 5c5: ishl
      // 5c6: ixor
      // 5c7: ixor
      // 5c8: sipush 29205
      // 5cb: ldc2_w 5679279401782232076
      // 5ce: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 5d1: ishl
      // 5d2: ior
      // 5d3: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5d6: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5d9: bipush 1
      // 5da: iushr
      // 5db: ixor
      // 5dc: ixor
      // 5dd: ldc2_w 7239359122893084
      // 5e0: invokedynamic d (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e5: ifeq 81b
      // 5e8: goto 5ef
      // 5eb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5ee: athrow
      // 5ef: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5f2: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5f5: ldc2_w 5290807371123845
      // 5f8: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fd: getstatic net/minecraft/item/Items.field_8287 Lnet/minecraft/item/Item;
      // 600: ldc2_w 6188040577951957
      // 603: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: ifeq 61c
      // 60b: goto 612
      // 60e: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 611: athrow
      // 612: getstatic net/minecraft/util/Hand.field_5810 Lnet/minecraft/util/Hand;
      // 615: goto 61f
      // 618: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 61b: athrow
      // 61c: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 61f: astore 6
      // 621: aload 0
      // 622: bipush 0
      // 623: putfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC Z
      // 626: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 629: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 62c: ldc2_w 5732524100542561
      // 62f: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: ldc2_w 4537146587313671
      // 637: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: istore 7
      // 63e: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 641: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 644: ldc2_w 6790739300154183
      // 647: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64c: ldc2_w 5089470328446108
      // 64f: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: getstatic net/minecraft/item/Items.field_8287 Lnet/minecraft/item/Item;
      // 657: if_acmpeq 6ad
      // 65a: aload 6
      // 65c: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 65f: if_acmpne 6ad
      // 662: goto 669
      // 665: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 668: athrow
      // 669: iload 5
      // 66b: sipush 21421
      // 66e: ldc2_w 3231834191452497316
      // 671: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 674: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 677: sipush 13961
      // 67a: ldc2_w 3578255367735640237
      // 67d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 680: iand
      // 681: isub
      // 682: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 685: sipush 19575
      // 688: ldc2_w 6128214970829961831
      // 68b: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 68e: iushr
      // 68f: sipush 13961
      // 692: ldc2_w 3578255367735640237
      // 695: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 698: iand
      // 699: iadd
      // 69a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 69d: ixor
      // 69e: ldc2_w 4319730254312224
      // 6a1: invokedynamic õ (IIJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a6: goto 6ad
      // 6a9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6ac: athrow
      // 6ad: bipush 0
      // 6ae: istore 8
      // 6b0: iload 8
      // 6b2: aload 0
      // 6b3: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$0oMkrQo9I67R3YytvKlo2aMo9SmzKvt4JpiZISrCwrx3bUUbSuSAcmisfbpO7hvDQ6JcGzmvY10CCiL8RnLOzmi1Ua6LsBXiR Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 6b6: ldc2_w 6925266132834440
      // 6b9: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6be: checkcast java/lang/Integer
      // 6c1: ldc2_w 5532025184755186
      // 6c4: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c9: if_icmpge 714
      // 6cc: aload 0
      // 6cd: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$6nXV8AfvLQZa9hu7om4QaBjp6X2R6oRIj0aS4nd03QgQ9ta38go773jGt6mIEq1cs3WEAI09ukjk9m6OB02Lf0XuJXRiTu4Md Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 6d0: ldc2_w 6925266132834440
      // 6d3: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: checkcast java/lang/Boolean
      // 6db: ldc2_w 7143535807149364
      // 6de: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: ifeq 704
      // 6e6: goto 6ed
      // 6e9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6ec: athrow
      // 6ed: aload 6
      // 6ef: aload 3
      // 6f0: bipush 0
      // 6f1: faload
      // 6f2: aload 3
      // 6f3: bipush 1
      // 6f4: faload
      // 6f5: ldc2_w 4574736789988339
      // 6f8: invokedynamic õ (Ljava/lang/Object;FFJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fd: goto 70e
      // 700: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 703: athrow
      // 704: aload 6
      // 706: ldc2_w 6442384031896302
      // 709: invokedynamic õ (Ljava/lang/Object;J)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70e: iinc 8 1
      // 711: goto 6b0
      // 714: aload 0
      // 715: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$4vFFU9whG1nij1x90yfJRGNj1za4rbzj12Xop4Bgi4izrJoOOvIFhJw9U5ah0gVB3CIZbu7PoVn5wq4houx1GZ6Zu6QvH3cTr Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 718: ldc2_w 6925266132834440
      // 71b: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 720: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$N9xtmYU7AruOLpQtYjn7C3bydKWpBft4xsofqhRnM577rTYzdeJAMhaz8BgE4DDncfIjhXXkTLenVA3vaP8e8zeJGejO2U04A Lme/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
      // 723: if_acmpne 78c
      // 726: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 729: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 72c: ldc2_w 5732524100542561
      // 72f: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: ldc2_w 4537146587313671
      // 737: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73c: iload 7
      // 73e: if_icmpeq 78c
      // 741: goto 748
      // 744: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 747: athrow
      // 748: iload 7
      // 74a: sipush 20113
      // 74d: ldc2_w 7113338127304652939
      // 750: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 753: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 756: sipush 13961
      // 759: ldc2_w 3578255367735640237
      // 75c: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 75f: iand
      // 760: isub
      // 761: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 764: sipush 19575
      // 767: ldc2_w 6128214970829961831
      // 76a: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 76d: iushr
      // 76e: sipush 13961
      // 771: ldc2_w 3578255367735640237
      // 774: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 777: iand
      // 778: iadd
      // 779: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77c: ixor
      // 77d: ldc2_w 4319730254312224
      // 780: invokedynamic õ (IIJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 785: goto 78c
      // 788: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 78b: athrow
      // 78c: aload 0
      // 78d: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$GQicx9zDqSwwUXwA0EjPZ9t9RLqsP9shvD8vdlfdT2vRwwJEbbVEaPMnmdMo7Zjq8Zh4P6PEWZ7M6wOh1T66g1nXTlsLayUnG Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 790: sipush 9308
      // 793: ldc2_w 6954522081044859923
      // 796: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 799: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 79c: sipush 19575
      // 79f: ldc2_w 6128214970829961831
      // 7a2: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7a5: iushr
      // 7a6: sipush 13961
      // 7a9: ldc2_w 3578255367735640237
      // 7ac: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7af: iand
      // 7b0: i2l
      // 7b1: lsub
      // 7b2: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7b5: sipush 13961
      // 7b8: ldc2_w 3578255367735640237
      // 7bb: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7be: iand
      // 7bf: i2l
      // 7c0: lsub
      // 7c1: l2i
      // 7c2: sipush 13961
      // 7c5: ldc2_w 3578255367735640237
      // 7c8: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7cb: iand
      // 7cc: sipush 19575
      // 7cf: ldc2_w 6128214970829961831
      // 7d2: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7d5: ishl
      // 7d6: sipush 8360
      // 7d9: ldc2_w 4621774811855784165
      // 7dc: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 7df: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7e2: sipush 19575
      // 7e5: ldc2_w 6128214970829961831
      // 7e8: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7eb: iushr
      // 7ec: sipush 13961
      // 7ef: ldc2_w 3578255367735640237
      // 7f2: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 7f5: iand
      // 7f6: i2l
      // 7f7: lsub
      // 7f8: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7fb: sipush 13961
      // 7fe: ldc2_w 3578255367735640237
      // 801: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 804: iand
      // 805: i2l
      // 806: ladd
      // 807: l2i
      // 808: sipush 13961
      // 80b: ldc2_w 3578255367735640237
      // 80e: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 811: iand
      // 812: ior
      // 813: ldc2_w 5612594052736319
      // 816: invokedynamic d (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81b: return
   }

   public boolean m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl(int var1) {
      try {
         if (!f<"d">(
            (Boolean)f<"d">(this.m$$WHhjAwLg3VKlV3xxcYagSaHiQBR9JEYGKSszK72KxfEuRb6kIzzDGgBg8ec9An2xE7zzg6qoAMPpydzano9WA1AE493BAaCu9, 6925266132834440L),
            7143535807149364L
         )) {
            return false;
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      int var2 = f<"õ">(
         Items.field_8287,
         (
               (
                     (
                                 b(13770, 6596714567291274184L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 4
                              )
                              + var1
                           >>> 5
                        | (
                                 b(7129, 1671131868333813192L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 4
                              )
                              + var1
                           << b(837, 9187802555865019748L)
                  )
                  ^ var1 >>> b(14007, 236571930592215229L)
            )
            - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         4071890967872999L
      );
      int var3 = f<"d">(
         f<"d">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5732524100542561L),
         4537146587313671L
      );

      try {
         if (var2 == -1) {
            return false;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      f<"õ">(var2, var3, SlotActionType.field_7791, 4778020869986003L);
      this.m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup = var2;
      this.m$$CzDqU3G899XO27c2MVHNkftDfk6boSeBSUbLpImWORw6aepC1kStHEjmbqTmxHOYkmkSzWfAuNRmLzuJ7ZyWUed70LH0KJSZr = var3;
      return true;
   }

   public static String m$$zmeSdbWqiiaux1vqsO8q7YvsbhSl9fnWZyKaQoWUdzF418CfXDLaaCrq55uxmDjAaGyQCwqJUczUD4DH1MUHq5VL6KDSWXGaw(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-81, 126, -19, 69, 108, -66, -82, 117, 25, 84, -21, -27, 100, 44, -108, -67, 94, -96, -112, 45};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc2_w 4202042265156903
      // 004: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifeq 016
      // 00c: aload 0
      // 00d: bipush -1
      // 00e: putfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$0TKFyE8hQAmyiXy4s4L2Ctc9rFjopvU7MKTGur72DTnaxEBlGlxzq0qbpoWZgQFc5XcQhcHk8I29nh4burqk1hlbXYVQwjXup I
      // 011: return
      // 012: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 015: athrow
      // 016: aload 0
      // 017: sipush 31799
      // 01a: ldc2_w 2461644242531406967
      // 01d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 020: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 023: sipush 13961
      // 026: ldc2_w 3578255367735640237
      // 029: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 02c: iand
      // 02d: i2l
      // 02e: lsub
      // 02f: l2i
      // 030: sipush 13961
      // 033: ldc2_w 3578255367735640237
      // 036: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 039: iand
      // 03a: sipush 19575
      // 03d: ldc2_w 6128214970829961831
      // 040: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 043: ishl
      // 044: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 047: sipush 19575
      // 04a: ldc2_w 6128214970829961831
      // 04d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 050: iushr
      // 051: sipush 13961
      // 054: ldc2_w 3578255367735640237
      // 057: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 05a: iand
      // 05b: i2l
      // 05c: sipush 10516
      // 05f: ldc2_w 4327923861372076378
      // 062: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.c (IJ)J
      // 065: lsub
      // 066: l2i
      // 067: sipush 13961
      // 06a: ldc2_w 3578255367735640237
      // 06d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 070: iand
      // 071: ior
      // 072: ldc2_w 3541640395640258
      // 075: invokedynamic d (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 07d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 080: ldc2_w 5732524100542561
      // 083: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w 4537146587313671
      // 08b: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 0
      // 091: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$2CQOewUgD0O0oRn7MXUlyglvFo7DIXKBZYdA0KmlinDnRW0h1mcbuaTr0dqUnPOjugirZQcirfrfF9xd0cTj20umYDLvp3VwY I
      // 094: if_icmpeq 13c
      // 097: aload 0
      // 098: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$4vFFU9whG1nij1x90yfJRGNj1za4rbzj12Xop4Bgi4izrJoOOvIFhJw9U5ah0gVB3CIZbu7PoVn5wq4houx1GZ6Zu6QvH3cTr Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 09b: ldc2_w 6925266132834440
      // 09e: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$mI7M2UOcQrRRvLuknW1zJVE1scMDRgCzGR7hrXtPB1A7EN6rOGv22LXGVHJ51HQNdbqLRcyvP4tWg3MwpfXogUg1Z8VFCs0uw Lme/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
      // 0a6: if_acmpne 13c
      // 0a9: goto 0b0
      // 0ac: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$2CQOewUgD0O0oRn7MXUlyglvFo7DIXKBZYdA0KmlinDnRW0h1mcbuaTr0dqUnPOjugirZQcirfrfF9xd0cTj20umYDLvp3VwY I
      // 0b4: sipush 27202
      // 0b7: ldc2_w 1680668407483227226
      // 0ba: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0bd: sipush 19575
      // 0c0: ldc2_w 6128214970829961831
      // 0c3: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0c6: iushr
      // 0c7: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ca: sipush 13961
      // 0cd: ldc2_w 3578255367735640237
      // 0d0: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0d3: iand
      // 0d4: ixor
      // 0d5: sipush 13961
      // 0d8: ldc2_w 3578255367735640237
      // 0db: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0de: iand
      // 0df: bipush -1
      // 0e0: ixor
      // 0e1: bipush 1
      // 0e2: iadd
      // 0e3: sipush 13961
      // 0e6: ldc2_w 3578255367735640237
      // 0e9: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0ec: iand
      // 0ed: sipush 19575
      // 0f0: ldc2_w 6128214970829961831
      // 0f3: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 0f6: ishl
      // 0f7: sipush 11712
      // 0fa: ldc2_w 5388326163995171817
      // 0fd: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 100: sipush 13961
      // 103: ldc2_w 3578255367735640237
      // 106: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 109: iand
      // 10a: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10d: sipush 19575
      // 110: ldc2_w 6128214970829961831
      // 113: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 116: iushr
      // 117: sipush 13961
      // 11a: ldc2_w 3578255367735640237
      // 11d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 120: iand
      // 121: ixor
      // 122: sipush 13961
      // 125: ldc2_w 3578255367735640237
      // 128: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 12b: iand
      // 12c: ior
      // 12d: ldc2_w 4319730254312224
      // 130: invokedynamic õ (IIJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: goto 13c
      // 138: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13b: athrow
      // 13c: return
   }

   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4202042265156903
      // 04: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 11
      // 0c: return
      // 0d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10: athrow
      // 11: aload 0
      // 12: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$6nXV8AfvLQZa9hu7om4QaBjp6X2R6oRIj0aS4nd03QgQ9ta38go773jGt6mIEq1cs3WEAI09ukjk9m6OB02Lf0XuJXRiTu4Md Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 15: ldc2_w 6925266132834440
      // 18: invokedynamic d (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: checkcast java/lang/Boolean
      // 20: ldc2_w 7143535807149364
      // 23: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 87
      // 2b: aload 0
      // 2c: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$GQicx9zDqSwwUXwA0EjPZ9t9RLqsP9shvD8vdlfdT2vRwwJEbbVEaPMnmdMo7Zjq8Zh4P6PEWZ7M6wOh1T66g1nXTlsLayUnG Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 2f: sipush 24323
      // 32: ldc2_w 8674313709098461480
      // 35: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 38: sipush 15648
      // 3b: ldc2_w 8733098140983397125
      // 3e: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 41: sipush 15648
      // 44: ldc2_w 8733098140983397125
      // 47: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 4a: iand
      // 4b: iushr
      // 4c: sipush 6224
      // 4f: ldc2_w 7976870192777735747
      // 52: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 55: sipush 24247
      // 58: ldc2_w 4875660651210533049
      // 5b: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 5e: sipush 15648
      // 61: ldc2_w 8733098140983397125
      // 64: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 67: sipush 15648
      // 6a: ldc2_w 8733098140983397125
      // 6d: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // 70: iand
      // 71: isub
      // 72: ishl
      // 73: ior
      // 74: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77: ixor
      // 78: ldc2_w 5612594052736319
      // 7b: invokedynamic d (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: goto 87
      // 83: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 86: athrow
      // 87: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$vvmMQlta1xyDjh15X5Q2jMIBky6jk1rBC9k5W7iXCiMupqkSsEuFKCbIEE2KC1qc2ljm4OctlbvedSFgwJh4MYvCXnff7w6Ah Lme/mioclient/m$$q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM;
      // 8a: ldc2_w 5018540614695091
      // 8d: invokedynamic d (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifeq d0
      // 95: aload 0
      // 96: getfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$WlYmuMWyN11bQp4w6g2dUYa9iX7H3egEgKYZ6LZ5G5eNqTfSbgVZnxZ9QayKFudKeAjPaXg1jwinHUheU55u7EXZe6SzzO3lC Z
      // 99: ifne d0
      // 9c: goto a3
      // 9f: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a2: athrow
      // a3: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$vvmMQlta1xyDjh15X5Q2jMIBky6jk1rBC9k5W7iXCiMupqkSsEuFKCbIEE2KC1qc2ljm4OctlbvedSFgwJh4MYvCXnff7w6Ah Lme/mioclient/m$$q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM;
      // a6: sipush 28670
      // a9: ldc2_w 9169048037353249232
      // ac: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.b (IJ)I
      // af: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b2: bipush 2
      // b3: ishl
      // b4: ixor
      // b5: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b8: bipush 1
      // b9: iushr
      // ba: ixor
      // bb: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // be: bipush 1
      // bf: ishl
      // c0: ixor
      // c1: ldc2_w 6747492975637894
      // c4: invokedynamic d (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: goto d0
      // cc: invokestatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cf: athrow
      // d0: aload 0
      // d1: getstatic me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // d7: ldc2_w 5732524100542561
      // da: invokedynamic d (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: ldc2_w 4537146587313671
      // e2: invokedynamic d (Ljava/lang/Object;J)I bsm=me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: putfield me/mioclient/m$$mpNGanWJ9i3lhk6RgIhdrTimSQSyPOBceofjpuDHEUbrchXJUtS8h9CKSPpXv2NrJU2RZiVsTcddaU3Zqy8KAk8l4jh9T7PKd.m$$2CQOewUgD0O0oRn7MXUlyglvFo7DIXKBZYdA0KmlinDnRW0h1mcbuaTr0dqUnPOjugirZQcirfrfF9xd0cTj20umYDLvp3VwY I
      // ea: return
   }
}
