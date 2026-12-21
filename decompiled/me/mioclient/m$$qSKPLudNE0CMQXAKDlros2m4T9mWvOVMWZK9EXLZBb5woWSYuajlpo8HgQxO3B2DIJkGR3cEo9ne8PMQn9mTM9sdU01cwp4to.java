package me.mioclient;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.mioclient.m..JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..OlOETRt7oZvmainNofqaNttZ2YNIewbgIN9aQ0T6pK8aK5BidlUzKXyMxJ4LN39tnZL4SVJJhQ8Wu7AdAxfSR46YYRsGHkekr;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Formatting;
import net.minecraft.util.InvalidIdentifierException;

public class m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$10yB3S2lfALQSwCji9tpVBxhTXS9BnKJWpmGapftVpr01K1DP5TcRt1PmV3X1SkBiFcRiZRIljoMmRLxTL1IHznUtmV0j03Hf;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$QlwDWVKVtNK9ftCR9L9rFeSoNvMwids9n7NxH3O48SAonwGkt7DO2vuLg5OVA2QqlGGR41t5VEyvsGj4e6fOxrP3kVuJNKrav;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2CwmTAv3BgArMMopjwJQ2QXiKVYrUeBe0MYt2ikXGm2WFSTwv92OmeVMQt07JNPPEqP39jcGI7v7iJ1s3N8bommVPepF3isCA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ntytm85jmwSGUVs1naPIS2wR2QMNV8OYr9RW4vOW0LtRbIYH5V23kgnAszwCKqa2LkT6pFTAsbSV7cpKdzB6Pklp61pMrOjsY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$7kWrrTeKZWnIMbm8lBvJzNTlAPj8EJLxeAUGzNhNo2zSu3FeObADSZQAN1oDVhbh8Z6TWdoeOnJ0n9O2o0Wie6zvdZjoO7RmH;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2je3YR3eIgrcrFZrp5XfG4e98x6iIsZHHvlc43HDaTqB1fXRRzveQ08shYtjrAUIjiK39ToWAJePy2VHkZImzro2De55ZtU7t;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$RqxzLDl4eD0qPM6VMztsPfP4MkCZ2QuBLAqPP38OCf4sqBT10USeIjI66HDUB1QmXJ53jpby6jJo9zYt6si0ZU1uBx5agmccV;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Y9fLeauzWGYgDcRd8jLO8EWA6PCIEv8F79h1IxlhLSejCMy6ywPuZAIojIFNb8kWMqxMJPXHvpSGqsl8kk3HC9mBe7t7Cv0th;
   public Color m$$eysetzyJppVUHEwFIR5tAvAutOig8sqYcdI6dfUKe0XwYkYWG637CkD5VXu2Z05UeVSC31BBcDxVeGL6qAaJUHKj4inZU7XrL;
   public final List m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[165];
   public static final String[] n = new String[165];

   public m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to() {
      super(
         c(-23196, -24903),
         new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
            .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(String.valueOf(Formatting.field_1054))
            .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(String.valueOf(Formatting.field_1054))
            .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(c(-23197, -7373)),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"Ý">(this, 6129540244673304L);
      this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ = f<"Ý">(new ArrayList(), 7160194852535220L);
      f<"K">(
         this,
         false,
         b(30024, 9070627051149237945L)
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(20098, 8818721169130136905L)
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(5581, 4052436246153887285L)
                     & b(20098, 8818721169130136905L)
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         5778880135859916L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[18];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"gE7e1nSAcyMy2vTL19iv",1597771755>())
         .length();
      char var17 = '\n';
      int var26 = -1;

      label88:
      while (true) {
         byte var10000 = 64;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label83: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               byte var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               byte var66;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 119;
                     case 1 -> 69;
                     case 2 -> 49;
                     case 3 -> 45;
                     case 4 -> 20;
                     case 5 -> 81;
                     default -> 65;
                  });
                  var22++;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var66 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var66 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var59 = new String(var46).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var59;
                  if ((var26 += var17) >= var20) {
                     e = var21;
                     f = new String[18];
                     long var8 = 6093667385465130436L;
                     long[] var14 = new long[69];
                     int var11 = 0;
                     String var12;
                     int var13 = (var12 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"BcUdGcZxmhrriwkDSmQg",315843735>())
                        .length();
                     byte var10 = 0;

                     label62:
                     while (true) {
                        byte var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10)
                           .getBytes(
                              (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"Z4adBu8B1kPEXGWGxZum",646319256>()
                           );
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    g = var14;
                                    h = new Integer[69];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                                       5974, 978572773611404430L
                                    );
                                    long var0 = 8231291565120842990L;
                                    long[] var6 = new long[7];
                                    int var3 = 0;
                                    String var4;
                                    int var5 = (var4 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"Gm5oiwu5fMYPVYqWNfGE",1713887630>())
                                       .length();
                                    byte var2 = 0;

                                    label52:
                                    while (true) {
                                       byte var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2)
                                          .getBytes(
                                             (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"fUXRyTVTyIJjX3aCpJqs",1743140903>()
                                          );
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   i = var6;
                                                   j = new Long[7];
                                                   āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"Ý">(
                                                      c(30998, 5742240007085256718L), 10921295455296249L
                                                   );
                                                   return;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var5 = (var4 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"DFAZay2RpbblTEUYv36g",1897662139>())
                                                   .length();
                                                var2 = 0;
                                          }

                                          byte var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2)
                                             .getBytes(
                                                (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"Vi6woagW2BIhvGY20xtw",1158703580>()
                                             );
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var62 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var37] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var13 = (var12 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"9j9yR6gLwZ3j5uXdhQNy",97741640>())
                                    .length();
                                 var10 = 0;
                           }

                           byte var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10)
                              .getBytes(
                                 (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"gSJu1o8oWL4yVE6dDDtZ",1322830979>()
                              );
                           var28 = var14;
                           var37 = var11++;
                           var50 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var59;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label88;
                  }

                  var20 = (var18 = (String).m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL<"P0VFf4rpfCq0jF9gEOBY",1562248126>())
                     .length();
                  var17 = 14;
                  var26 = -1;
            }

            var10000 = 72;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27626;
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
               var21 = v(224733887269728L);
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
               var21 = v(224733887269728L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 2333) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -23192) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 163;
            case 1 -> 76;
            case 2 -> 222;
            case 3 -> 189;
            case 4 -> 109;
            case 5 -> 254;
            case 6 -> 154;
            case 7 -> 150;
            case 8 -> 42;
            case 9 -> 26;
            case 10 -> 71;
            case 11 -> 81;
            case 12 -> 191;
            case 13 -> 200;
            case 14 -> 233;
            case 15 -> 78;
            case 16 -> 221;
            case 17 -> 215;
            case 18 -> 247;
            case 19 -> 231;
            case 20 -> 31;
            case 21 -> 174;
            case 22 -> 190;
            case 23 -> 51;
            case 24 -> 162;
            case 25 -> 220;
            case 26 -> 230;
            case 27 -> 11;
            case 28 -> 149;
            case 29 -> 14;
            case 30 -> 10;
            case 31 -> 64;
            case 32 -> 141;
            case 33 -> 178;
            case 34 -> 16;
            case 35 -> 127;
            case 36 -> 131;
            case 37 -> 29;
            case 38 -> 77;
            case 39 -> 241;
            case 40 -> 135;
            case 41 -> 84;
            case 42 -> 98;
            case 43 -> 1;
            case 44 -> 139;
            case 45 -> 166;
            case 46 -> 36;
            case 47 -> 228;
            case 48 -> 8;
            case 49 -> 204;
            case 50 -> 39;
            case 51 -> 251;
            case 52 -> 90;
            case 53 -> 106;
            case 54 -> 107;
            case 55 -> 20;
            case 56 -> 18;
            case 57 -> 9;
            case 58 -> 203;
            case 59 -> 125;
            case 60 -> 177;
            case 61 -> 244;
            case 62 -> 201;
            case 63 -> 152;
            case 64 -> 207;
            case 65 -> 160;
            case 66 -> 153;
            case 67 -> 250;
            case 68 -> 59;
            case 69 -> 170;
            case 70 -> 206;
            case 71 -> 66;
            case 72 -> 23;
            case 73 -> 62;
            case 74 -> 187;
            case 75 -> 89;
            case 76 -> 47;
            case 77 -> 75;
            case 78 -> 15;
            case 79 -> 88;
            case 80 -> 137;
            case 81 -> 85;
            case 82 -> 61;
            case 83 -> 65;
            case 84 -> 35;
            case 85 -> 209;
            case 86 -> 45;
            case 87 -> 213;
            case 88 -> 199;
            case 89 -> 6;
            case 90 -> 205;
            case 91 -> 147;
            case 92 -> 50;
            case 93 -> 55;
            case 94 -> 216;
            case 95 -> 240;
            case 96 -> 193;
            case 97 -> 58;
            case 98 -> 188;
            case 99 -> 79;
            case 100 -> 138;
            case 101 -> 236;
            case 102 -> 223;
            case 103 -> 28;
            case 104 -> 165;
            case 105 -> 54;
            case 106 -> 219;
            case 107 -> 114;
            case 108 -> 80;
            case 109 -> 155;
            case 110 -> 21;
            case 111 -> 100;
            case 112 -> 164;
            case 113 -> 156;
            case 114 -> 172;
            case 115 -> 157;
            case 116 -> 148;
            case 117 -> 167;
            case 118 -> 94;
            case 119 -> 113;
            case 120 -> 40;
            case 121 -> 225;
            case 122 -> 30;
            case 123 -> 19;
            case 124 -> 32;
            case 125 -> 212;
            case 126 -> 110;
            case 127 -> 239;
            case 128 -> 245;
            case 129 -> 69;
            case 130 -> 46;
            case 131 -> 2;
            case 132 -> 37;
            case 133 -> 123;
            case 134 -> 130;
            case 135 -> 229;
            case 136 -> 140;
            case 137 -> 248;
            case 138 -> 5;
            case 139 -> 115;
            case 140 -> 237;
            case 141 -> 171;
            case 142 -> 41;
            case 143 -> 151;
            case 144 -> 136;
            case 145 -> 27;
            case 146 -> 111;
            case 147 -> 161;
            case 148 -> 234;
            case 149 -> 169;
            case 150 -> 128;
            case 151 -> 87;
            case 152 -> 34;
            case 153 -> 70;
            case 154 -> 68;
            case 155 -> 129;
            case 156 -> 22;
            case 157 -> 118;
            case 158 -> 143;
            case 159 -> 12;
            case 160 -> 184;
            case 161 -> 196;
            case 162 -> 195;
            case 163 -> 168;
            case 164 -> 175;
            case 165 -> 182;
            case 166 -> 134;
            case 167 -> 104;
            case 168 -> 83;
            case 169 -> 242;
            case 170 -> 96;
            case 171 -> 97;
            case 172 -> 4;
            case 173 -> 198;
            case 174 -> 60;
            case 175 -> 124;
            case 176 -> 116;
            case 177 -> 95;
            case 178 -> 13;
            case 179 -> 56;
            case 180 -> 173;
            case 181 -> 180;
            case 182 -> 67;
            case 183 -> 235;
            case 184 -> 38;
            case 185 -> 186;
            case 186 -> 99;
            case 187 -> 74;
            case 188 -> 142;
            case 189 -> 43;
            case 190 -> 25;
            case 191 -> 132;
            case 192 -> 208;
            case 193 -> 252;
            case 194 -> 227;
            case 195 -> 197;
            case 196 -> 122;
            case 197 -> 0;
            case 198 -> 144;
            case 199 -> 91;
            case 200 -> 224;
            case 201 -> 63;
            case 202 -> 86;
            case 203 -> 179;
            case 204 -> 176;
            case 205 -> 48;
            case 206 -> 117;
            case 207 -> 181;
            case 208 -> 53;
            case 209 -> 17;
            case 210 -> 145;
            case 211 -> 226;
            case 212 -> 211;
            case 213 -> 102;
            case 214 -> 146;
            case 215 -> 192;
            case 216 -> 3;
            case 217 -> 232;
            case 218 -> 103;
            case 219 -> 126;
            case 220 -> 214;
            case 221 -> 44;
            case 222 -> 49;
            case 223 -> 57;
            case 224 -> 52;
            case 225 -> 194;
            case 226 -> 210;
            case 227 -> 119;
            case 228 -> 249;
            case 229 -> 105;
            case 230 -> 72;
            case 231 -> 92;
            case 232 -> 112;
            case 233 -> 253;
            case 234 -> 7;
            case 235 -> 185;
            case 236 -> 243;
            case 237 -> 108;
            case 238 -> 202;
            case 239 -> 218;
            case 240 -> 24;
            case 241 -> 73;
            case 242 -> 133;
            case 243 -> 183;
            case 244 -> 217;
            case 245 -> 255;
            case 246 -> 33;
            case 247 -> 120;
            case 248 -> 238;
            case 249 -> 158;
            case 250 -> 93;
            case 251 -> 82;
            case 252 -> 159;
            case 253 -> 121;
            case 254 -> 246;
            default -> 101;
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
      m[0] = "yp>kf<wyyca':x4\"e\u0007rl@5M\u001eUEsj]:VBjs_9RC\\W8g~oVhA+z`v~[\u0004~!wKE\"N-$N]\u0005B[IPG\u0007}\\jH}5%}_g|&w|gqBdSC'CC2\u007fd\"l@\u0016aqR`V\u0018xT_hI";
      m[1] = "^8*WA>^8=\u000bM1Ds=\u0015M$C\u0002lL\u0015a";
      m[2] = "|2\u001eP$Pr;YX#K?:\u0014\u0019 X{`\\r\nUs9`V*z\\6R|(SY#au%S_\u0004{PyMS`UM\u001dPv=v[ Wr\u0013cLx{~?\u0006k\u001e\u0006)\u0013^nuUf\u0003E\n+\u000e(ftR\u0004\u000bdaBY%Lb/AE\u0019Yd\u0015~L\u0015FX4Y{x";
      m[3] = "\u001dX\u0011\u001e/'\u0016W\u0000QN)\u001d\\\u0004\u000b";
      m[4] = "]C%#X6]C2\u007fT9G\b2aT,@yb<\u0005";
      m[5] = ")3NxnY\"<_7\u0012@-<Y{,P";
      m[6] = void.class;
      n[6] = "java/lang/Void";
      m[7] = "\"U[<P?)ZJs<<'XH<\u0010";
      m[8] = boolean.class;
      n[8] = "java/lang/Boolean";
      m[9] = ";T#@E\u00075]dHB\u001cx\\)\t];\u001daAXH&\u0013\u0001N`}0\u0017zIA^\u0007%\u0003`\u0019xQ;f{bz%\u0001kF\u0014i0\u001akOO\u0019\u001f9f^tY\t<]}B\u0014 1`ub\u001f*duDgG/\u0004\u0002nhCQ8T5}a98\b`yaQ%UX\u001d\u001d\u000b!A9YC";
      m[10] = "(3InBW5&\u0011L\u0003Z- ";
      m[11] = int.class;
      n[11] = "java/lang/Integer";
      m[12] = "\u0010p\u00076of\u001ey@>h}Sx\r\u007fgX(gG\u0013aXIE\u001c6Sg\u0015}p<q{8gl\u0001O\u007f5,m\u0017o^MG[\u000eo:\u000b^\u001f!`_N_yiDlIF\u0019\u0001NO\u0012B\u001a\u001emE(\\M<GH/`YmQa\u0014[X(TF\u001c'K/k]\u0018-Q*2x\u0015!X\u0013k";
      m[13] = long.class;
      n[13] = "java/lang/Long";
      m[14] = "00\u0015$)600\u0002x%9*{\u0002f%,-\nU>|mz6\rk7,\u0001lR:}";
      m[15] = "\u000eUb\u0004l\u0005\u000eUuX`\n\u0014\u001euF`\u001f\u0013o/\u00186U";
      m[16] = "#\u000ec9|t#\u000etep{9Et{pn>4&'&-{";
      m[17] = "\u001dzG]9\t\u0003r]\u0012[\u0015\u0004o";
      m[18] = "\u001fa~C|{\u001fai\u001fpt\u0005*i\u0001pa\u0002[;Z(+";
      m[19] = "L)Vv=gB \u0011~:|\u000f!\\?\u0010Js\u0018\u0002u=cL4\u000bQ\u0012DR4\u001ba\u0011]N(\u0016}6q[\t\u0012N#Fpu+W6\\f\".N\u0016ov-\u001am\u0005ox\u0000,z\u0019d\u0017/\u0012teiD\u0019A#aoX\u001b@I\u0010qp+!rdjUt\u0014^d|L\u00041^;jm\u0002\u0014ad";
      m[20] = "pP:9uopP-ey`j\u001b-{yumj\u007f +3";
      m[21] = "P68\u001d>#P6/A2,J}/_29M\f~\u0007k}";
      m[22] = "\bmg[\u001a>\u0003bv\u0014g&\u0010e\u007f]";
      m[23] = "o+X\bE\u0000a\"\u001f\u0000B\u001b,#RAb\u000eo'\u0002SM\u001d@\u000bO\u000fv?Z\b\u001eT\\\u001dd\u001c\u0014W\\^z8\u0017'b#r\u001e\u0007\u000fM\n2\u00041\r\u0019>hz#<_\u0002j*<S`\u001aH\u000b\u0014Rn5a\u0017\u0014.\u001b?4'!\u0010N\u0017Cz5\u000bA[F{D7I\rT\f\u001c(J\u0016G \u0006=i";
      m[24] = "Sc\u001e\u0005L\u0018Sc\tY@\u0017I(\tG@\u0002NYX\u0019";
      m[25] = "x\u001e{\u0007\bFf\u0016aHoGw\rl\u0012IA";
      m[26] = "(vw\n`\u0000(v`Vl\u000f2=`Hl\u001a5L6\u00168Y";
      m[27] = "\u00026;zs2\u001c>!5;2\u000649r2)F\u0002#z/>''(i<3\u0007%";
      m[28] = "9Ku`AD9Kb<MK#\u0000b\"M^$q3{\u001a\u001c";
      m[29] = "x_s\u001bQJx_dG]Eb\u0014dY]Pee0\u0007\u000e\u00162YkTOPI\r?\u0002\b";
      m[30] = "$\u0003\u0007\u001e.\u0004$\u0003\u0010B\"\u000b>H\u0010\\\"\u001e99A\u0005q]";
      m[31] = "jM%e;?jM2970p\u00062'7%wwf\u007f`";
      m[32] = "ryS\u000e\u0011.ryDR\u001d!h2DL\u001d4oC\u0012\u0014Ir";
      m[33] = "\u0015Y+D\\5\u0015Y<\u0018P:\u000f\u0012<\u0006P/\bcn]\bn";
      m[34] = "O\u000f5pM\u0000O\u000f\",A\u000fUD\"2A\u001aR5xm\u0013X";
      m[35] = "\u000fS'\u0013~/\nF,\u0013u4\u0006Vnz^\u001e7";
      m[36] = "'R. +]'R9|'R=\u00199b'G:hk>r\u0005";
      m[37] = "\u0010]il|\u0016\u0019Sj%?\n\u0016@m#}\u0010\tSp+~\u0017]qk&t\u001a";
      m[38] = "vM}U_RhEg\u001a>WhEdZ\u0010K";
      m[39] = "8IDU\t_8IS\t\u0005P\"\u0002S\u0017\u0005E%s\tI\\\u000e";
      m[40] = "G^2\u0018'\\YV(Wz]_Z%\u0014'zYM!\u0018d";
      m[41] = "\u0002Qjp\u0011V\fX-x\u0016MAY`97U q\u0010O\f\u000e\u0000n2p\u0019P\u0001z+{\tX!@0GJ`!}!j\u001a^&z}|)\t;\u00024V@X$\u0001\u0006t\u001cU:N\u000fE\u0001t\u0017~pQ6\nV@*G4\r<b\u000eW\u0010hWc1*9].L\"N*\rYm\u001dO\u000b~'_!v\n";
      m[42] = "vX\u0013&\u0006>xQT.\u0001%5P\u0019o\\\u0012y^W\u0006^7.\nr\u001f\u0001&SN\u0004:W\u0019qey<\u0006 .\u000f\u007f|#\u001fyzX\f\u0005`qJx\u000f\u001fhtNN-;\u0002/UJ(\u001c\u000bJUJ\u0003<\u001emT\r}+\u001d_Ro\u001a5=(Wn\u007f]3]k\f\u0000, _nkz-'j~g$ ";
      m[43] = "u/mX\u0012P~ |\u0017zPp/o";
      m[44] = float.class;
      n[44] = "java/lang/Float";
      m[45] = "U*\u0006`=\u0016K\"\u001c/P\fS'\u0015bg\nP%";
      m[46] = "8J\u0019fpZ8J\u000e:|U\"\u0001\u000e$|@%pX~%\u0007";
      m[47] = "bj\rc\u001e\u000fbj\u001a?\u0012\u0000x!\u001a!\u0012\u0015\u007fPLyKW";
      m[48] = "|1\u001fg[S|1\b;W\\fz\b%WIa\u000bY}\u000e\n";
      m[49] = "bP\t23xbP\u001en?wx\u001b\u001ep?b\u007fjL+h&";
      m[50] = "N.=:\u0017|N.*f\u001bsTe*x\u001bfS\u0014p&J,";
      m[51] = "\u001c=\u001dU.2\u001c=\n\t\"=\u0006v\n\u0017\"(\u0001\u0007XMuj";
      m[52] = "m\u001d.\u001b\u0011Ws\u00154TYWi\u001f,\u0013PL),*\u001f[Kd\u001d,\u001f";
      m[53] = "1\u0003;cK\u00191\u0003,?G\u0016+H,!G\u0003,9}~\u0011A";
      m[54] = "}[#\u000f@\r}[4SL\u0002g\u00104ML\u0017`ae\u0012\u001e\\";
      m[55] = "I4N'K;I4Y{G4S\u007fYeG!T\u000e\u000b>\u0012e";
      m[56] = "\u000eQ@\u0007T4\u000eQW[X;\u0014\u001aWEX.\u0013k\u0006\u001b\re";
      m[57] = "(\n \tYu(\n7UUz2A7KUo50`\u0014\u0003";
      m[58] = "UR/\u0012.-UR8N\"\"O\u00198P\"7Hhh\nqt";
      m[59] = "s4@\u0014\u0007\u000ev{r\u0014]\u0006V B\u0005\\\u0013";
      m[60] = "\u0017\u001eB\u0015?Ib>I\u001a.\u0006\u00030B\u0011*\\w";
      m[61] = "u\u00003e\"\u0016\u0000 8j3Ya.3a7\u0003\u0015";
      m[62] = "l'";
      m[63] = "V\u0012";
      m[64] = "m\u0005Ht\u0015\u0019f\nY;w\u001ai\u0003";
      m[65] = "ZJc6Dq/jh9U>Ndc2Qd:";
      m[66] = "<lz\u0001\u000f@2e=\t\b[\u007fdpH<@$`\u0001*\rW`q,\n\u0016m\u0012\u007f\u0001;.\u001b\u001em\f\u000eU^+8b\u0003\u0001K\u0005D\u0010\b\u000b\u001cec\u0006\b*`9{685W\u000bS \t\u0007k\u0001|e$\u001e\u0019gS\u0001\u0019\u001cJ\u0015x\u001f.!U3]\u0004\u0014/\u001d\u001fH7\u001e\u000bUg@\u0019*7X\u0000}5++";
      m[67] = "@J75\u0002?@J i\u000e0Z\u0001 w\u000e%]pu#Yd";
      m[68] = "Ns\u0013S\u001ew@zT[\u0019l\r{\u0019\u001a>QyrSn V\u0017Yhw\rPvUn\t$NoEZH\u0007oAy~G\r)\u0015'\\\f>[qa\u007fwGN\u0014Btx\u001bm\u0010T|r\u0007jy.kR\rMk'Mz\u0019nLYI_\u001dr\u0014Nzo\u0010NlEXw\u001bMpyix\u0001 nPlO\u0003";
      m[69] = "f?\u001cbW\u0002m0\r-0\u0000x;\rf\u000b";
      m[70] = "Tx\u0013[\u0003hZqTS\u0004s\u0017p\u0019\u0012'akIr^(\u007fC\u007fT\u0007)@pxWA!t\t\u007fMR,wS$yt$hVgDY\u00054p-\u000ew\u001cb~LW\u0003\"3AHes?>XYX\u0003#HC.Uu(O\tgR~\u00066~Yyo(N\u007fR\u000fg\u001dttuLe(@\u000fm\u000bw+";
      m[71] = "<\u001f\u001b\u0017<\u0013<\u001f\fK0\u001c&T\fU0\t!%]\rhC";
      m[72] = byte.class;
      n[72] = "java/lang/Byte";
      m[73] = " \u007f\u0015C\r( \u007f\u0002\u001f\u0001':4\u0002\u0001\u00012=ESXXr";
      m[74] = "?$U$~q?$Bxr~%oBfrk\"\u001e\u00108'";
      m[75] = "zzTa/\u0002ts\u0013i(\u00199r^(+T#e\fI75mW)U4\bpN\fm!\u001dej\u0002e\u0017TOx\u0014H>\u001asT)^u\u0017T^\rT\u0000.R/BX\t\u0001oP\n9qTegMF\u0015\u001eg*0M\u0001\u001bGl\u000fzrXpk8f\t%~wMx/\u000b]J15#\u0005M,4^<";
      m[76] = "1\u0013\nl'.1\u0013\u001d0+!+X\u001d.+4,)Lt~~";
      m[77] = "sYF\u001a \u0006mQ\\UM\u001cuTU\u0018z\u001avVC";
      m[78] = "8&%,Z!8&2pV.\"m2nV;%\u001cc4\u0002{";
      m[79] = "\u0004jV<sg\b6A9\u001ai\n0RQ >Vl*odl\bnXie>SU";
      m[80] = "\u0011dO\u001eAsDg\u0006\u0012*e\u001ckG5\u00113K3?\bUr\u0019g@\u0003Pm\u0017\u000e";
      m[81] = "\u001eIfQs#\n^7\u0000\u00134\u0018NlX\u007f\u0006J\u00030\u0000\u0013n\n\u000f`Vn6IHk?";
      m[82] = "\u000e3&g\u0013~H{3v\u0000\u0018Lo%J\u0013qHdY;\nt]y2g\u000b [\u0002fyTt^\u007f>:\u0013\u007f7>76\u000etP=fkU\u0018";
      m[83] = "o\u001e#o-^iD87@D/V\f2\u007f{y@6d\"{h\u001f\fC~xc\"#Z;ES<\u0016D=O|\u0006\u0014k\u000fcLJ\rX+AB4\u0003c\u001fQgA1O f9+\u0003p;hx<\u0018T\u0001HY18l?p\\\u00070L\u0011N\\\u0016ow\r\\<D\u0017f=ad8\u001du\u000bE9:2\n-Lf\bao \u001e|\u0017Q5?\u001co\u0013,m|[dz=n2Dn\u0005;4)\u001c\u0003";
      m[84] = "\b\u0001o\u0018dj\u001c\u0016>I\u0004}\u000e\u0006e\u0011hO\\K>G\u0004'\u001cGi\u001fy\u007f_\u0000bv8vS\u001di\u0011;'\u000eF\u0005";
      m[85] = "tX\u0015m\u0017CfHC4uMtXM2\u0019\u007f \u001c\u0010iH(wFR/\u0017K\"ER'u\u0015zHG.\u001eI{\u001cAU";
      m[86] = "J%W]\u0005gL$\u0005\u0006>pN'Y_RB\u001ed\u0005\u0005\u0006\u0015M9FB\\v\u0018:FJ>(@7SCUtAcU8";
      m[87] = "\u001f?[\u0014\u0007RRc\u0005\u0018|>_iW6\u0006\"U\bWE\r\u000f^\bL;\u0010\u0004c?eI@*F(O\u001b21A\u0019o\u001a *H\bB\f;^r4AE\u0002TR?S\u0012\u00180S\"E\u000f2\b`\u0014X\u0014CP\u0014\u000ef=\u0004\u0004\u007f*V%M#k\u000eb\u0006=RR/G6\u00033R\u0010`?B\u001cskYtFQI.W\u0011D\u0013F5=H\u0012^H>ZKC\u0003\u0013R";
      m[88] = "\u0002Xre\u000b(\u0003Kihg7\u0010\fx\u0004\u0017\u0014{\u001fq( \f\u0003Q+'$cgxa4Z\u0016}P[e)\u0014AN#\u0016\u001biDL#7[\u000f~J a\u001eksR\u007f;\u0017/\\zV)$\u001fb\u007f'8>8}RQ\"7\u0019_ac#=\u001fN`$\u0016\u0017.mDYg\u00190UFe5\t\u0013x\u001bzXX2\u0000\u001dy6\t-QJ\u001bg\u0018oPIf?[([ '6W5PG$g\nn<";
      m[89] = "p\\5\u00125\u0006dKdCU\u0011v[?\u001b9#&\u0018dBmtx_=\u00103\u0019rW5\u0010U\u0010#\u001f&\ri\u001bkJ<|,\f&U>\u0002j\tuE_";
      m[90] = "GCh\u0010\u001d(\u0002\u0017sGG\u0012\u001b\u0005<\u001f\u007fb8n/\u0016SU \u0016aL\\QOrH\u0006O/:h`<\u001e\\8T~DmnEQ|DL.#kzG\u001akGfb\u0018@b\u0003IJ1RQ3wO@CK\u0014hb6YB5JQ\u0004XH3[PCmb\u0002xt>\u001cl\u001c@v\u0002N|?m+\u001d#-\u0001\u0014|\u0015^uBSw|\u001cmCEy\u0001D.\u0004N\u0010A@~\u0014R{\u001dA*\u0012)";
      m[91] = "e(S\u000ef\u0019aqR\u0017\u0002\f&mwI=3p{M\u001f`3a$w8<0j\u0019X!y\rZ\u0007m?\u007f\u0007u=o\u0010M+Eqv#i\tK\u000fx\u0018]\u0019nzJ4b.0\u0010x\u000by q\u0007c/C\u0000P\nC\u0017}8U<K7S\u0006U-\u0014\fO\u00145\u007fl\u001d\u007f)m\u0003f\u000eI\r0\u0001Iqi\u0012`/J\u0003}\u00051~*N}Tf(W\u0016>\u0013mA\u0015\u000e?\u0005c<MMx\u000e\n!\u001b\r:Vo\"\u0017K3i";
      m[92] = "Z3d-O'Q6{#&9L!b&Z?JLx0H;Op{1\\;0";
      m[93] = "K)s\u001d*A\u0017<s\\)1\u0017)\u007fC-]%~<\u001cr\u000fr}m@0C\u001f'o\u001c ]r}nStQ\u0002!{S5Rr";
      m[94] = "e\u0016Ya\u0019V{\u0007F>~Xi\u0001Fg\u0012j>B\u00181B=fC[o\u000e\r5LH=~\\o\u0002Gg\u0015B~\u001d\u0018\u0000";
      m[95] = "U\u001c\u0018#2\r^\u0019\u0007-[\t^\u0011\tAd\r\u0002\u000f\r<<NE\u0004d";
      m[96] = "eSu\u0011\u0001?f[}\u0017\u0017]&UeA\n&1rjP\u001d&\\\u0007d\u0011\u001c4!_'V\u0017]cG&@\u0019 ;\u0004aKp";
      m[97] = "\u0018\u0017\u0003J\u0003\u001f\u0013\u0018PT?J\u0017\r\u000fKSxFJS\u0013\u0007/\u0014\u0013\u0010V]LA\u0010\u0010^?N\u0011\u000e\u000eKTP\u0000\u0011Q,";
      m[98] = "\u001dbx\u000bo*\u001a=%\u001cd\u0016A!6!SYHB]Et{@6W\u0016oz\u007flk EGyq]Cetg\u007fX<@JuJ\"I@lNg]\u0014}FDOt\tpG_7Q\u0016ow\u007fh!\u0005/X`f!\"BRXl\u007f\u0000S*jFUBoW\u001e][&\"rYqQ)$&_5^\u0016\u001f}_gt\u0019miH6%y i\u0019as\u0004x*^j\u001a@ptV}&G/)Av\u001a";
      m[99] = "\u0016oa*t\u007f\u0002x0{\u0014h\u0010hk#xZ@+0y$\r\u001eli(r`\u0014da(\u0014iE,r5(b\ryhD";
      m[100] = ")\u000f\u0015FE`oG\u0000WV\u0006qE6@PitS\u0006'\u0002e|T\u0011L^d(Rj";
      m[101] = "2bJ$\u0014_isK \u0001:ps]1\u001d@ldZ(\u0010VOc@&}Pt~Y3\u0002[qaWZ\u0017Ew`R%\u001c@hn;";
      m[102] = "j\"d9\u00142x22`v<j\"<f\u001a\u000e9na?LYi<#{\u0014:<?#sv`jn,0\u0019;82$`v`jn,0\u0019;82$`v";
      m[103] = "pk}_\u001b`(-x\\|zx/$C\u0010H(mz\u001bG\u001fpb;FF/o==\u001f|";
      m[104] = "axQ$8\u0007uo\u0000uX\u0010g\u007f[-4\"52\u0003{X\u0013afI3hMp>CJ";
      m[105] = "<M\rW}T(Z\\\u0006\u001dC:J\u0007^qqj\u0006Y\b!&0\u000eX\u0003%An\t\u0001\u0007\u001d\u001chP\u001bSx\u001e*_\u00009";
      m[106] = ",XIr)\u0001q_\u0016mV\u0012/RP];\u0001\u000e[Ri;76@Su0}z[Bl5\u00020U\u0017yVB4\u0001C{+\u001awFH\u0012i\u0002vPFo1A1[/";
      m[107] = "nZ\u0000&3'kYS/\r\u007f8I\u000e'aMo\u000fPp6\u001a-^\u001c+v|d\t\u000b2\r";
      m[108] = "uK;*.kg[msLeuKcu W&\b?#u\u0000vU|h.c#V|`Lyq\b|#61'\u0006i\u00125x%Ebls}vU\u0003";
      m[109] = "V;';3lU:3;L6[45XvoP8#=t-_#I";
      m[110] = "_AVm;J\u0019\u0010X)\u000b\u0014HQ\\3g&\u0018\u0012\u0000d:q^\u0016\u0001;y\u0014\\\u0016\u0000d\u000b";
      m[111] = "=\u0007o;#5{\u0003rcZjjNQ<*0=2vk\u0000e;#Ax8f>\u0007|y\u0016I\u0007\rzZ<0z8VZ3~\u001d$\u007fJ4>\u001e\\u<\u0000i%;`M\u001aA\u0019\u0007Ue=6%9{z\u0014b\u0001;/b\u0016u4\u0019zE\u001co 3$|\u000bS|\u001c\u007fX<S7$dW6Q4\u0006r\u00070p:\u0000vx;u%\u000e\u001f";
      m[112] = "6F8T\u001ct&\u0007\"\u0015dkfZ\u001f'\u00013\u00055\f4?u\u0017\u000b\u0019% 6\u001aO5!\u0019S\u000f\u000e\u0003?9o{\r,%^G23\u0002)\u000f7\u0013\u001du96A;3\u0003\u0017TN3N&[\u0007~\u0004,=?\r4\u00129\b!^OvI4]!6\u0018=\u0006\u000f\u001fMt&x7?3!\u0018\u001c:\u0019s\u0018\u0016\te[qw\u001a,\u0018\u000320\u0011EZ\u001b3&\u001f8\u0002Xt-v";
      m[113] = "4\u0013*\u000fdW P)__]/S\u0003^#G\u0015H\u0007[8U5/v@bP R.\u0003%[IR;[?_0L(V#<";
      m[114] = "iy&:\u0010<b|94y*oj\u0013<\u001dC}6! G>>`c6y~`j0#\u0012\"a>6X";
      m[115] = "W*\u007fS.\b\u0017*!Xxf\u000fo*Xw\u001a\tiGBa\b\rl{A`\u001c\r\u0013";
      m[116] = "@o\u0015j\u00035\u0006f\u0012}glR|\nw\u000b^\u0004:T.]\tO=\u0004m\u001dyXoU`gvP\u007f\u0010t[0Yx\u0007\u0010";
      m[117] = "I\foL\t@H\u001ftAe_[Xt\f\u0014U:$=+\u0014u\u000bOX\u0015\u001ceLD`\u0011\u0000EG(M\u000e\fCN>k\u0010\"K3==\u0013[j>\u001ex!$]\u001a?=7_jG\u000b[A\u0001V\u0019%}I\u0007\u0004\u0015\u000biK9X\r\u001d=55WH\u000b[#!w:\u001dt\b\u001e\u0004\u0011?>!UeF:6q\u000eA\u001d\u001af\u0003\u001aVLK\u0006\u001b\u001aF\u0015\u001dy\u0010\u001fY\u001bt:\u001fU]\u001b\u00139N\b\u0006w";
      m[118] = "=3g?l\u001f8046RGk i>>u:d1aj\"=<{'o\u001e? b R\u001ehln55\u001d915Y";
      m[119] = "BL\u0003]]SVGSJ,\r_U\u000fU@?\u000b\u0011R\b\u001chCIS^SS\nN\u0017\\,";
      m[120] = "B/\u000f\u001a&;V8^KF,D(\u0005\u0013*\u001e\u0016e[HF+O8\u0003Hv @k\u001dt";
      m[121] = "\u0012\u0003VxMb\u0019\u0006Iv$t\u0014\u0010* \u001b{\u0004\u0016O\"Yt\u001f|\u0017yHw\u0003\u0017Kx\u001cqx";
      m[122] = "m^\u0018\u000bM6\u007f\u0005UTp;x\n\u001c8Jk&RdP\u000fms\u0006\u0019\bL*xo";
      m[123] = "Z\u0014\u001f/,\u0002\u0002R\u001a,K\u0018RPF3'*\u0004\u0015\u001bh{}MP\u0018d9\u0019RVC3K";
      m[124] = "%mMNY~pnMF;s,uW]G\u001d%mMNY~pnMF;$zi\u0002E\u0007`(tTM;s)pHVX&*p@4";
      m[125] = "\u0006A}w\u0019-\rDbyp(\u0001[fk\u001d\u0013\u0002>8-O*W\u00018\u007f\n9\u0016><v\u001c8\u0017U`wH>l";
      m[126] = "\u001c\ffAGk\\\f8J\u0011\u0005@X\"P\u0010ir\ff\nN>%\n!\r\u001blXRbJ\u0010\u0005\u001f\n8L\u001d`\u001dH7Ww<\u001c\r/\u0000\u0019|\u001cS$Vw";
      m[127] = "\u0019_5_\"\u0007\u0014\r/@\u0012\u0007\u0019N0J~5K\fo\u0012\u0012\t\u000fX>M`\u001d\u0018\to-";
      m[128] = "1\u001e]927#\u000e\u000b`P91\u001e\u0005f<\u000bbRX?l\\2\u0000\u001a{2?g\u0003\u001asP2>\u001d\u001fc3g=\u001d\u0017\u0001>>#\u0018\u0007bk=#\u0010e";
      m[129] = "\u0018\u000fka m\u0013\u00008\u007f\u001c8\u0017\u0015g`p\nAQ6<#]\nTizf-\u001d\u00068w\u001c";
      m[130] = "\u007f\u001c>W\u0011%m\fh\u000es+\u007f\u001cf\b\u001f\u0019,P;QCN|\u0002y\u0015\u0011-)\u0001y\u001ds#nX>\r\u00181~\u000ego";
      m[131] = "|'M\"(\u0017w\"R,A\u0003r5X:ATxhV,&W)5\r@";
      m[132] = "K]y\nA'\u0013\u0016v\bJD\u0017\tgSO(%^ \u0003\u0015xr\nyLR&\u0011_zLZD";
      m[133] = "o\u0017`CNah\u0012?\bEQ3@rQD=\u0001\u00121\b\u001aQo\u00165W\u0018/oGqM]Q";
      m[134] = "(\b\f]t\u001dn\f\u0011\u0005\rB\u007fA\u0016\"sv\b&9+7W\u0017\bA\b6|\"$!8GK9V\u0011\u001aS\u001d<0\u00063]Z3R\u0000#\\B\"46 l\u001f\u000b#90|zi-\u0013\u000fI~\u0016Q\f<bV\u001d4\u0000>JK\b+-Q1N1T,-3\u0019k?.?6a\u0010P=\u0004sa\t&Aa4\u001c1V\u0016\u0010uL\"\u0012\fa";
      m[135] = "Of8\u0018qF\u0006a|\u001a\u000e\u0018Szd\u0013b*\u000195H\u000eD\u0002hd\u0018|\u001d@w?\u001e\u000e";
      m[136] = "\\\u0018\u0013\u000f\u001fNW\u001d\f\u0001vJ[\u001boR\t\fZ\u000e\u0012\nJKQgUR\u0010M\\\u0002W\u0010\u001fV6]P\u000b\n[S_\u0012\u0004\u00111";
      m[137] = "fR^uFqdR_*4}y\r&sH\u007f}iZ\"\u000bl&VZpN\u007fgi^yX~f\u0002\u0002x\fx\u001d";
      m[138] = "vxv\u0019\u001akwkm\u0014vtd,'MHj!|EO(t&aM[\u001fw,8EK\u0004z\rKu\u001c\u001bk(REi&*4CdC\u001c/\u0018M&hJH\u000bEt\u001aFU5XfT.}(ka}\u0007t\u000e<$\u0015\u0017{(N@Y:r\u0003C#I\u0004\u007f0Bez7r\u0007Dvk)l/\\f$Gv%~|[\rxpk\u001f\u001b\t,$ibCJk/\u0000qF\tk*c$E\tcH";
      m[139] = "\u0011og9\u001e\u0010M>t}HzV6}:\u0018=F_( \u0018\u0004K b.M\u0011(f)9\u000b\u0011B:x*OG(";
      m[140] = "2e,?XM1d8?'\u0011;a\u00041W\rR'!0M\n9{ dKq";
      m[141] = "+p>\\U>cd*P\u001eTwq:ZI8E\"v\u0007\u001en\u0012#9\u0007B=o{z@IT\u007f`~\u0002L?mp([.";
      m[142] = "v?`\u0007#@}:\u007f\tJPq<\u001cZ5\u0002p)a\u0002vE{@&Z,Cv%$\u0018#X\u001c";
      m[143] = "\u0015\u001ff\u0012ek\u0014Am\u001dr\rG\u0017q\u001b]6\u001cK%c`rP\u0012}\u001ckwO\u001c\u0014";
      m[144] = "S`-bo\u0005X(xx\u001e\\Z$u|rn\u000e`*\"%9\u000ee\u007f~lUV<{ua9\u000b6%|r^\bgx'\u001e";
      m[145] = "\u0018\u001d\"\u0002YIP\t6\u000e\u0012#Z\u0010(\t\"\u001c^L6\r_D\u001d\u000b=d";
      m[146] = "b\u0012\u0012R\u0013kv\u0005C\u0003s|d\u0015\u0018[\u001fN2PE\u0003H\u00190\u0000\u001f\f\r'k\u0002B\\C\u00194\n\u0014V\brh\u000b@Ps";
      m[147] = ":*r`2?$;m?U16=mf9\u0003`y<:jT+|c|/$<.2qU";
      m[148] = "( \b+\u000fP--HF\u001aAf\u000f\n\u0002<\u0004.y@\u0019\u001d4\u0007#\r\u001f2\r\u001b\u007f\t-O,\u0018\u001e]v5,\u00106~/=\u0007\u00109L:\r.\f\u0001@\u0017F?&7@$\u0005\n4wY\"9\\\u001b\u000bb|\u001d!\u0012\u0016s4C-!\u001ai;F #x`88/%\u0002N'\u001d\u0007\u0004'sv#\u000e\u0004v26\u000e\r2)\b'\u0001\u0003J";
      m[149] = "E<G.2[@?\u0014'\f\u0003\u0013/I/`1Gn\u0011w\f_E1\u0012\"}\u001e\u0015\"V8\fZ\u0010cN$kYA>\u0015H";
      m[150] = "Aail^nJdvb7vE\u001e/1QmA{-s^v+$*hK{N&hgP\u0011Aail^nJdvb7";
      m[151] = "\r\f_S^+\u0006\t@]7/\u001b\tNXRT\u001cH\u001e^E1\u001eH\u001f\u00017";
      m[152] = "\f@-A].JE~Q<7\u000futHQPO\u0007vOV5MEyT<jJ^lYYh\bQw3";
      m[153] = "7?;0,!1>ik\u001763=52{\u0004c~ik,S3=mmu8!-;4\u0017";
      m[154] = "v\u0012%\u0002~}5\u0010$BD*\"\u0011\n\u001b 8\"mnM\"9%\bl\u000f-\"O";
      m[155] = ">J\u00059SPs\u0016[5(2?VS(\u0010\u001eLF\"db]I@\u0011%NQmL)\u0017n\u0005ti#cR+w[\u0006\u001dO2N\u001f\u0006`KSdzXc\u0015(uH\u001f\u0019l\u00001L\u000e;q>nG<\u001b\u0019\u000bOL$eZ\u0015>L(\"z/HK):y'RuZ>L+\\Z/+RTl\u001c1Y\u0019\u000bcY\u0000&S\u00056LcfWQbN\u001e>\u0014\u0016i'";
      m[156] = "-\u0016X{lM+\u0017\n WZ)\u0014Vy;hyW\n n?)\u0014\u000e&5T;\u0004X\u007fW";
      m[157] = "Ab8`\u001f\\\u0015<+<\u00186\u001dn/eBZ/:j9\u0019\u0007xh(oKV\n|?>\u001a6";
      m[158] = "(X^dg9a\u000fI}\u001c:=OLhp\bl\u000f\u001d7\u001cn7^Rlc$9\u000bG\u000f";
      m[159] = "?8<\u0001\u000f\u001e4=#\u000ff\u001d2\u000e:\u0019\u000f\u0010U~q\u0005V\u0010i:#\u0018\u0000\u0018U~q\u0005V\u0010i:#\u0018\u0000\u0018U";
      m[160] = "G9\n\nQ\u0003\u0016&[]3\u0002\u0015%}PW\n\u0002\u0012QRK\n\u001e4PKHmAfNMC\u0010\u0012$U^HmAfNMC\u0010\u0012$U^Hm";
      m[161] = ">\\=Hg#,Lk\u0011\u0005->\\e\u0017i\u001fm\u00108N4H=Bz\ng+hAz\u0002\u0005q?Xc\u000bo9+Lo@\u0005";
      m[162] = "\tDU#\u0001ZU\u0011\u00185bKSN\u0001%\u000bGj@\u00015\u000f!\tJ\t\"\u0019JUK]$b";
      m[163] = "a\rY1-<c\rXn_%}r\u0005%#YpI\u0018<6&{L\u00072_";
      m[164] = "=0_\u00187O=fU\u000fm6aw\u000207hh4Q,7IT\u0018vLcPG\t\u00174jdY\u0005\\FXIf`j\u001blhx8u\u001bgLc\u001deI<fbgk)6DJ\u0006J%h]Y;u)b|A+~/6yi$EJTU5\u0016e\u0016gWA0q*{id J-7Yt\u001dp/\u0006Po>\\\u000e6\u000e~fVw;Uh1U\u001cgT<7.";
   }

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'P' && var6 != 'o' && var6 != 'v' && var6 != 'd') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'K') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 221) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'P') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'o') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'v') {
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
            "me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to"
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

   public static Throwable a(Throwable var0) {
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
               var10 = v(224733887269728L);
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
               case 0 -> 18;
               case 1 -> 63;
               case 2 -> 20;
               case 3 -> 45;
               case 4 -> 25;
               case 5 -> 8;
               case 6 -> 22;
               case 7 -> 14;
               case 8 -> 31;
               case 9 -> 7;
               case 10 -> 32;
               case 11 -> 51;
               case 12 -> 56;
               case 13 -> 41;
               case 14 -> 48;
               case 15 -> 53;
               case 16 -> 37;
               case 17 -> 0;
               case 18 -> 30;
               case 19 -> 17;
               case 20 -> 58;
               case 21 -> 52;
               case 22 -> 43;
               case 23 -> 35;
               case 24 -> 28;
               case 25 -> 11;
               case 26 -> 12;
               case 27 -> 33;
               case 28 -> 2;
               case 29 -> 29;
               case 30 -> 6;
               case 31 -> 4;
               case 32 -> 46;
               case 33 -> 60;
               case 34 -> 59;
               case 35 -> 16;
               case 36 -> 47;
               case 37 -> 19;
               case 38 -> 23;
               case 39 -> 49;
               case 40 -> 40;
               case 41 -> 36;
               case 42 -> 9;
               case 43 -> 24;
               case 44 -> 13;
               case 45 -> 15;
               case 46 -> 34;
               case 47 -> 26;
               case 48 -> 10;
               case 49 -> 50;
               case 50 -> 62;
               case 51 -> 21;
               case 52 -> 1;
               case 53 -> 54;
               case 54 -> 39;
               case 55 -> 57;
               case 56 -> 44;
               case 57 -> 38;
               case 58 -> 5;
               case 59 -> 42;
               case 60 -> 3;
               case 61 -> 55;
               case 62 -> 61;
               default -> 27;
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
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q var1
   ) {
      f<"K">(
         this,
         null,
         (
               b(8505, 4995101820306934512L) >>> (b(16067, 46132414409528631L) & b(8946, 3102552750181796139L))
                  | b(25492, 7230570061348046971L) << b(7583, 7051372675537335873L) - (b(15432, 6306589200588330924L) & b(26782, 7506780323428074308L))
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         6221397117993712L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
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
      // 000: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 006: astore 2
      // 007: aload 2
      // 008: instanceof net/minecraft/client/gui/screen/ingame/HandledScreen
      // 00b: ifeq 021
      // 00e: aload 2
      // 00f: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 012: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.mio$getFocusedSlot ()Lnet/minecraft/screen/slot/Slot; 1
      // 017: ifnonnull 113
      // 01a: goto 021
      // 01d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 020: athrow
      // 021: aload 0
      // 022: aconst_null
      // 023: sipush 26461
      // 026: ldc2_w 7928603539658280087
      // 029: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 02c: sipush 13621
      // 02f: ldc2_w 1195978159023152891
      // 032: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 035: iushr
      // 036: sipush 26656
      // 039: ldc2_w 2926855375702066118
      // 03c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 03f: iand
      // 040: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 043: sipush 26656
      // 046: ldc2_w 2926855375702066118
      // 049: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 04c: iand
      // 04d: ixor
      // 04e: sipush 13621
      // 051: ldc2_w 1195978159023152891
      // 054: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 057: ishl
      // 058: sipush 19605
      // 05b: ldc2_w 4140321122402576215
      // 05e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 061: sipush 5581
      // 064: ldc2_w 4052436246153887285
      // 067: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 06a: iushr
      // 06b: sipush 26656
      // 06e: ldc2_w 2926855375702066118
      // 071: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 074: iand
      // 075: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 078: sipush 19765
      // 07b: ldc2_w 2023592774778791656
      // 07e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 081: iushr
      // 082: sipush 26656
      // 085: ldc2_w 2926855375702066118
      // 088: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 08b: iand
      // 08c: ixor
      // 08d: sipush 5581
      // 090: ldc2_w 4052436246153887285
      // 093: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 096: ishl
      // 097: ior
      // 098: sipush 19605
      // 09b: ldc2_w 4140321122402576215
      // 09e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0a1: sipush 19765
      // 0a4: ldc2_w 2023592774778791656
      // 0a7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0aa: iushr
      // 0ab: sipush 26656
      // 0ae: ldc2_w 2926855375702066118
      // 0b1: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0b4: iand
      // 0b5: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b8: sipush 5581
      // 0bb: ldc2_w 4052436246153887285
      // 0be: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0c1: iushr
      // 0c2: sipush 26656
      // 0c5: ldc2_w 2926855375702066118
      // 0c8: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0cb: iand
      // 0cc: ixor
      // 0cd: sipush 19765
      // 0d0: ldc2_w 2023592774778791656
      // 0d3: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0d6: ishl
      // 0d7: ior
      // 0d8: sipush 19605
      // 0db: ldc2_w 4140321122402576215
      // 0de: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0e1: sipush 26656
      // 0e4: ldc2_w 2926855375702066118
      // 0e7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0ea: iand
      // 0eb: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ee: sipush 13621
      // 0f1: ldc2_w 1195978159023152891
      // 0f4: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 0f7: iushr
      // 0f8: sipush 26656
      // 0fb: ldc2_w 2926855375702066118
      // 0fe: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 101: iand
      // 102: ixor
      // 103: ior
      // 104: ldc2_w 6221397117993712
      // 107: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: goto 113
      // 10f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 112: athrow
      // 113: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      OlOETRt7oZvmainNofqaNttZ2YNIewbgIN9aQ0T6pK8aK5BidlUzKXyMxJ4LN39tnZL4SVJJhQ8Wu7AdAxfSR46YYRsGHkekr param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 9499436627578825
      // 004: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/client/gui/screen/Screen; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: instanceof net/minecraft/client/gui/screen/ingame/HandledScreen
      // 00c: ifne 014
      // 00f: return
      // 010: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 013: athrow
      // 014: aload 1
      // 015: ldc2_w 9499436627578825
      // 018: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/client/gui/screen/Screen; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 020: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.mio$getFocusedSlot ()Lnet/minecraft/screen/slot/Slot; 1
      // 025: astore 2
      // 026: aload 2
      // 027: ifnonnull 02f
      // 02a: return
      // 02b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02e: athrow
      // 02f: aload 2
      // 030: ldc2_w 8960568825669664
      // 033: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 3
      // 039: sipush 2308
      // 03c: ldc2_w 8469115147098947611
      // 03f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (IJ)J
      // 042: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 045: sipush 20098
      // 048: ldc2_w 8818721169130136905
      // 04b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 04e: iand
      // 04f: i2l
      // 050: lsub
      // 051: l2i
      // 052: sipush 20098
      // 055: ldc2_w 8818721169130136905
      // 058: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 05b: iand
      // 05c: sipush 5581
      // 05f: ldc2_w 4052436246153887285
      // 062: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 065: ishl
      // 066: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 069: sipush 5581
      // 06c: ldc2_w 4052436246153887285
      // 06f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 072: iushr
      // 073: sipush 20098
      // 076: ldc2_w 8818721169130136905
      // 079: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 07c: iand
      // 07d: i2l
      // 07e: sipush 18811
      // 081: ldc2_w 4300391084381519973
      // 084: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (IJ)J
      // 087: lsub
      // 088: l2i
      // 089: sipush 20098
      // 08c: ldc2_w 8818721169130136905
      // 08f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 092: iand
      // 093: ior
      // 094: getstatic net/minecraft/item/ItemStack.field_8037 Lnet/minecraft/item/ItemStack;
      // 097: ldc2_w 8912316648145942
      // 09a: invokedynamic Ý (ILjava/lang/Object;J)Lnet/minecraft/util/collection/DefaultedList; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: astore 4
      // 0a1: aload 3
      // 0a2: ldc2_w 7363509809100829
      // 0a5: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 7
      // 0ac: aload 7
      // 0ae: instanceof net/minecraft/item/BlockItem
      // 0b1: ifeq 395
      // 0b4: aload 7
      // 0b6: checkcast net/minecraft/item/BlockItem
      // 0b9: astore 5
      // 0bb: aload 5
      // 0bd: ldc2_w 9359166010796158
      // 0c0: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: astore 7
      // 0c7: aload 7
      // 0c9: instanceof net/minecraft/block/ShulkerBoxBlock
      // 0cc: ifeq 395
      // 0cf: aload 7
      // 0d1: checkcast net/minecraft/block/ShulkerBoxBlock
      // 0d4: astore 6
      // 0d6: aload 6
      // 0d8: ldc2_w 8442787944292347
      // 0db: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/util/DyeColor; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifnull 395
      // 0e3: new java/awt/Color
      // 0e6: dup
      // 0e7: aload 6
      // 0e9: ldc2_w 8442787944292347
      // 0ec: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/util/DyeColor; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 9551472656750623
      // 0f4: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/block/MapColor; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: getfield net/minecraft/block/MapColor.field_16011 I
      // 0fc: bipush 0
      // 0fd: invokespecial java/awt/Color.<init> (IZ)V
      // 100: astore 7
      // 102: sipush 32167
      // 105: ldc2_w 5083380573000570453
      // 108: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 10b: sipush 12902
      // 10e: ldc2_w 2027545065649658254
      // 111: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 114: iushr
      // 115: sipush 18057
      // 118: ldc2_w 5532920141347564878
      // 11b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 11e: sipush 2848
      // 121: ldc2_w 9082393832653840523
      // 124: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 127: ishl
      // 128: ior
      // 129: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12c: ixor
      // 12d: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 130: sipush 20098
      // 133: ldc2_w 8818721169130136905
      // 136: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 139: iand
      // 13a: isub
      // 13b: sipush 26782
      // 13e: ldc2_w 7506780323428074308
      // 141: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 144: ishl
      // 145: sipush 18057
      // 148: ldc2_w 5532920141347564878
      // 14b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 14e: sipush 1248
      // 151: ldc2_w 2759612441336508169
      // 154: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 157: iushr
      // 158: sipush 18057
      // 15b: ldc2_w 5532920141347564878
      // 15e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 161: sipush 14270
      // 164: ldc2_w 255627005421837389
      // 167: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 16a: ishl
      // 16b: ior
      // 16c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16f: ixor
      // 170: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 173: sipush 20098
      // 176: ldc2_w 8818721169130136905
      // 179: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 17c: iand
      // 17d: isub
      // 17e: sipush 26646
      // 181: ldc2_w 5886258058474619873
      // 184: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 187: iushr
      // 188: ior
      // 189: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 18c: sipush 19765
      // 18f: ldc2_w 2023592774778791656
      // 192: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 195: ishl
      // 196: ixor
      // 197: newarray 6
      // 199: astore 8
      // 19b: aload 7
      // 19d: aload 8
      // 19f: ldc2_w 11273223689417746
      // 1a2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)[F bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: pop
      // 1a8: aload 0
      // 1a9: new java/awt/Color
      // 1ac: dup
      // 1ad: aload 8
      // 1af: bipush 0
      // 1b0: faload
      // 1b1: aload 8
      // 1b3: bipush 1
      // 1b4: faload
      // 1b5: aload 8
      // 1b7: sipush 13705
      // 1ba: ldc2_w 676521059612909126
      // 1bd: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1c0: sipush 26782
      // 1c3: ldc2_w 7506780323428074308
      // 1c6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1c9: iushr
      // 1ca: sipush 20231
      // 1cd: ldc2_w 6759299742863926446
      // 1d0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1d3: sipush 13004
      // 1d6: ldc2_w 7156562271321020680
      // 1d9: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1dc: ishl
      // 1dd: ior
      // 1de: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e1: bipush 3
      // 1e2: ishl
      // 1e3: ixor
      // 1e4: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e7: sipush 20098
      // 1ea: ldc2_w 8818721169130136905
      // 1ed: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1f0: iand
      // 1f1: isub
      // 1f2: sipush 22012
      // 1f5: ldc2_w 1236335422444912212
      // 1f8: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1fb: iushr
      // 1fc: sipush 20231
      // 1ff: ldc2_w 6759299742863926446
      // 202: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 205: sipush 26782
      // 208: ldc2_w 7506780323428074308
      // 20b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 20e: iushr
      // 20f: sipush 20231
      // 212: ldc2_w 6759299742863926446
      // 215: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 218: sipush 13004
      // 21b: ldc2_w 7156562271321020680
      // 21e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 221: ishl
      // 222: ior
      // 223: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 226: bipush 3
      // 227: ishl
      // 228: ixor
      // 229: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22c: sipush 20098
      // 22f: ldc2_w 8818721169130136905
      // 232: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 235: iand
      // 236: isub
      // 237: sipush 16837
      // 23a: ldc2_w 438509711646501385
      // 23d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 240: ishl
      // 241: ior
      // 242: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 245: sipush 19765
      // 248: ldc2_w 2023592774778791656
      // 24b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 24e: iushr
      // 24f: ixor
      // 250: faload
      // 251: sipush 19469
      // 254: ldc2_w 97989377417815971
      // 257: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 25a: sipush 26782
      // 25d: ldc2_w 7506780323428074308
      // 260: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 263: iushr
      // 264: sipush 14563
      // 267: ldc2_w 8139983227493110554
      // 26a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 26d: sipush 13004
      // 270: ldc2_w 7156562271321020680
      // 273: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 276: ishl
      // 277: ior
      // 278: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27b: bipush 3
      // 27c: ishl
      // 27d: ixor
      // 27e: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 281: sipush 20098
      // 284: ldc2_w 8818721169130136905
      // 287: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 28a: iand
      // 28b: isub
      // 28c: sipush 27261
      // 28f: ldc2_w 6872457481827549613
      // 292: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 295: iushr
      // 296: sipush 14563
      // 299: ldc2_w 8139983227493110554
      // 29c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 29f: sipush 26782
      // 2a2: ldc2_w 7506780323428074308
      // 2a5: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2a8: iushr
      // 2a9: sipush 14563
      // 2ac: ldc2_w 8139983227493110554
      // 2af: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2b2: sipush 13004
      // 2b5: ldc2_w 7156562271321020680
      // 2b8: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2bb: ishl
      // 2bc: ior
      // 2bd: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c0: bipush 3
      // 2c1: ishl
      // 2c2: ixor
      // 2c3: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c6: sipush 20098
      // 2c9: ldc2_w 8818721169130136905
      // 2cc: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2cf: iand
      // 2d0: isub
      // 2d1: sipush 31031
      // 2d4: ldc2_w 5566510465315246816
      // 2d7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2da: ishl
      // 2db: ior
      // 2dc: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2df: sipush 19765
      // 2e2: ldc2_w 2023592774778791656
      // 2e5: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2e8: iushr
      // 2e9: ixor
      // 2ea: ldc2_w 7998308109840832
      // 2ed: invokedynamic Ý (IJ)F bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: invokespecial java/awt/Color.<init> (FFFF)V
      // 2f5: sipush 2580
      // 2f8: ldc2_w 8344736063359279580
      // 2fb: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2fe: sipush 1248
      // 301: ldc2_w 2759612441336508169
      // 304: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 307: iushr
      // 308: sipush 32377
      // 30b: ldc2_w 8227849965274928536
      // 30e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 311: sipush 14270
      // 314: ldc2_w 255627005421837389
      // 317: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 31a: ishl
      // 31b: ior
      // 31c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 31f: ixor
      // 320: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 323: sipush 20098
      // 326: ldc2_w 8818721169130136905
      // 329: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 32c: iand
      // 32d: isub
      // 32e: sipush 26782
      // 331: ldc2_w 7506780323428074308
      // 334: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 337: ishl
      // 338: sipush 32377
      // 33b: ldc2_w 8227849965274928536
      // 33e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 341: sipush 1248
      // 344: ldc2_w 2759612441336508169
      // 347: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 34a: iushr
      // 34b: sipush 32377
      // 34e: ldc2_w 8227849965274928536
      // 351: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 354: sipush 14270
      // 357: ldc2_w 255627005421837389
      // 35a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 35d: ishl
      // 35e: ior
      // 35f: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 362: ixor
      // 363: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 366: sipush 20098
      // 369: ldc2_w 8818721169130136905
      // 36c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 36f: iand
      // 370: isub
      // 371: sipush 13004
      // 374: ldc2_w 7156562271321020680
      // 377: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 37a: iushr
      // 37b: ior
      // 37c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 37f: sipush 19765
      // 382: ldc2_w 2023592774778791656
      // 385: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 388: ishl
      // 389: ixor
      // 38a: ldc2_w 6221397117993712
      // 38d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: goto 3ba
      // 395: aload 0
      // 396: aconst_null
      // 397: sipush 438
      // 39a: ldc2_w 1762187370730089069
      // 39d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3a0: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a3: bipush 2
      // 3a4: ishl
      // 3a5: ixor
      // 3a6: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a9: bipush 1
      // 3aa: iushr
      // 3ab: ixor
      // 3ac: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3af: bipush 1
      // 3b0: ishl
      // 3b1: ixor
      // 3b2: ldc2_w 6221397117993712
      // 3b5: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: aload 2
      // 3bb: sipush 15681
      // 3be: ldc2_w 6272270517734495921
      // 3c1: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3c4: sipush 5581
      // 3c7: ldc2_w 4052436246153887285
      // 3ca: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3cd: iushr
      // 3ce: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3d1: sipush 20098
      // 3d4: ldc2_w 8818721169130136905
      // 3d7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3da: iand
      // 3db: ixor
      // 3dc: sipush 20098
      // 3df: ldc2_w 8818721169130136905
      // 3e2: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3e5: iand
      // 3e6: bipush -1
      // 3e7: ixor
      // 3e8: bipush 1
      // 3e9: iadd
      // 3ea: sipush 20098
      // 3ed: ldc2_w 8818721169130136905
      // 3f0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3f3: iand
      // 3f4: sipush 5581
      // 3f7: ldc2_w 4052436246153887285
      // 3fa: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 3fd: ishl
      // 3fe: sipush 11464
      // 401: ldc2_w 5277047296048187150
      // 404: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 407: sipush 20098
      // 40a: ldc2_w 8818721169130136905
      // 40d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 410: iand
      // 411: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 414: sipush 5581
      // 417: ldc2_w 4052436246153887285
      // 41a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 41d: iushr
      // 41e: sipush 20098
      // 421: ldc2_w 8818721169130136905
      // 424: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 427: iand
      // 428: ixor
      // 429: sipush 20098
      // 42c: ldc2_w 8818721169130136905
      // 42f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 432: iand
      // 433: ior
      // 434: ldc2_w 5868718744303568
      // 437: invokedynamic Ý (Ljava/lang/Object;IJ)Lme/mioclient/m$$DBRTznikmxsJFLsxczEUodnfbyzEjUwNQ9SLbTGnVUBgWabvQgYLTaMl6cjo1aeU985gyW8RDyQgYi0bt8lE0tmHIEobLNlz0; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: astore 5
      // 43e: aload 5
      // 440: ifnull 496
      // 443: aload 0
      // 444: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$7kWrrTeKZWnIMbm8lBvJzNTlAPj8EJLxeAUGzNhNo2zSu3FeObADSZQAN1oDVhbh8Z6TWdoeOnJ0n9O2o0Wie6zvdZjoO7RmH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 447: ldc2_w 10892480201485530
      // 44a: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: checkcast java/lang/Boolean
      // 452: ldc2_w 11446099366803890
      // 455: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: ifeq 496
      // 45d: goto 464
      // 460: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 463: athrow
      // 464: aload 1
      // 465: ldc2_w 7857792782510988
      // 468: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lnet/minecraft/client/gui/tooltip/TooltipComponent;)Z, (Lnet/minecraft/client/gui/tooltip/TooltipComponent;)Z ]
      // 472: ldc2_w 8844666775506171
      // 475: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: pop
      // 47b: aload 1
      // 47c: ldc2_w 7857792782510988
      // 47f: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: aload 5
      // 486: ldc2_w 8527847994482342
      // 489: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: pop
      // 48f: goto 496
      // 492: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 495: athrow
      // 496: aload 3
      // 497: getstatic net/minecraft/component/DataComponentTypes.field_49622 Lnet/minecraft/component/ComponentType;
      // 49a: ldc2_w 7405781776372543
      // 49d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: checkcast net/minecraft/component/type/ContainerComponent
      // 4a5: astore 6
      // 4a7: aload 6
      // 4a9: ifnull 657
      // 4ac: aload 6
      // 4ae: ldc2_w 7799812149397768
      // 4b1: invokedynamic K (Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: ldc2_w 11488367463492690
      // 4b9: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: astore 7
      // 4c0: bipush 0
      // 4c1: istore 8
      // 4c3: iload 8
      // 4c5: aload 7
      // 4c7: ldc2_w 6727813174131872
      // 4ca: invokedynamic K (Ljava/lang/Object;J)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: if_icmpge 657
      // 4d2: iload 8
      // 4d4: sipush 20234
      // 4d7: ldc2_w 1891676480692888823
      // 4da: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 4dd: sipush 1248
      // 4e0: ldc2_w 2759612441336508169
      // 4e3: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 4e6: iushr
      // 4e7: sipush 26886
      // 4ea: ldc2_w 1537854838625305323
      // 4ed: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 4f0: sipush 14270
      // 4f3: ldc2_w 255627005421837389
      // 4f6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 4f9: ishl
      // 4fa: ior
      // 4fb: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4fe: ixor
      // 4ff: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 502: sipush 20098
      // 505: ldc2_w 8818721169130136905
      // 508: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 50b: iand
      // 50c: isub
      // 50d: sipush 26782
      // 510: ldc2_w 7506780323428074308
      // 513: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 516: ishl
      // 517: sipush 26886
      // 51a: ldc2_w 1537854838625305323
      // 51d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 520: sipush 1248
      // 523: ldc2_w 2759612441336508169
      // 526: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 529: iushr
      // 52a: sipush 26886
      // 52d: ldc2_w 1537854838625305323
      // 530: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 533: sipush 14270
      // 536: ldc2_w 255627005421837389
      // 539: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 53c: ishl
      // 53d: ior
      // 53e: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 541: ixor
      // 542: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 545: sipush 20098
      // 548: ldc2_w 8818721169130136905
      // 54b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 54e: iand
      // 54f: isub
      // 550: sipush 13004
      // 553: ldc2_w 7156562271321020680
      // 556: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 559: iushr
      // 55a: ior
      // 55b: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 55e: sipush 19765
      // 561: ldc2_w 2023592774778791656
      // 564: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 567: ishl
      // 568: ixor
      // 569: if_icmplt 57a
      // 56c: goto 573
      // 56f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 572: athrow
      // 573: goto 657
      // 576: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 579: athrow
      // 57a: aload 7
      // 57c: iload 8
      // 57e: ldc2_w 10033897345938267
      // 581: invokedynamic K (Ljava/lang/Object;IJ)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 586: checkcast net/minecraft/item/ItemStack
      // 589: astore 9
      // 58b: aload 9
      // 58d: ldc2_w 5727658159153924
      // 590: invokedynamic K (Ljava/lang/Object;J)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 595: ifne 642
      // 598: aload 9
      // 59a: sipush 30339
      // 59d: ldc2_w 8526924961043160425
      // 5a0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5a3: sipush 26782
      // 5a6: ldc2_w 7506780323428074308
      // 5a9: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5ac: iushr
      // 5ad: sipush 20069
      // 5b0: ldc2_w 831350828701132165
      // 5b3: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5b6: sipush 13004
      // 5b9: ldc2_w 7156562271321020680
      // 5bc: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5bf: ishl
      // 5c0: ior
      // 5c1: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5c4: bipush 3
      // 5c5: ishl
      // 5c6: ixor
      // 5c7: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5ca: sipush 20098
      // 5cd: ldc2_w 8818721169130136905
      // 5d0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5d3: iand
      // 5d4: isub
      // 5d5: sipush 27261
      // 5d8: ldc2_w 6872457481827549613
      // 5db: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5de: iushr
      // 5df: sipush 20069
      // 5e2: ldc2_w 831350828701132165
      // 5e5: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5e8: sipush 26782
      // 5eb: ldc2_w 7506780323428074308
      // 5ee: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5f1: iushr
      // 5f2: sipush 20069
      // 5f5: ldc2_w 831350828701132165
      // 5f8: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 5fb: sipush 13004
      // 5fe: ldc2_w 7156562271321020680
      // 601: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 604: ishl
      // 605: ior
      // 606: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 609: bipush 3
      // 60a: ishl
      // 60b: ixor
      // 60c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 60f: sipush 20098
      // 612: ldc2_w 8818721169130136905
      // 615: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 618: iand
      // 619: isub
      // 61a: sipush 31031
      // 61d: ldc2_w 5566510465315246816
      // 620: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 623: ishl
      // 624: ior
      // 625: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 628: sipush 19765
      // 62b: ldc2_w 2023592774778791656
      // 62e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 631: iushr
      // 632: ixor
      // 633: ldc2_w 5973484130508352
      // 636: invokedynamic K (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: goto 642
      // 63e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 641: athrow
      // 642: aload 4
      // 644: iload 8
      // 646: aload 9
      // 648: ldc2_w 9626990749899633
      // 64b: invokedynamic K (Ljava/lang/Object;ILjava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 650: pop
      // 651: iinc 8 1
      // 654: goto 4c3
      // 657: aload 0
      // 658: aload 3
      // 659: aload 4
      // 65b: ldc2_w 8285987845109684
      // 65e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: aload 4
      // 665: ldc2_w 10674927987913862
      // 668: invokedynamic K (Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/item/ItemStack.method_7960 ()Z, (Lnet/minecraft/item/ItemStack;)Z ]
      // 672: ldc2_w 9642512462246081
      // 675: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: ifne 917
      // 67d: aload 0
      // 67e: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$ntytm85jmwSGUVs1naPIS2wR2QMNV8OYr9RW4vOW0LtRbIYH5V23kgnAszwCKqa2LkT6pFTAsbSV7cpKdzB6Pklp61pMrOjsY Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 681: ldc2_w 10892480201485530
      // 684: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: checkcast java/lang/Boolean
      // 68c: ldc2_w 11446099366803890
      // 68f: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: ifeq 917
      // 697: goto 69e
      // 69a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 69d: athrow
      // 69e: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 6a1: ldc2_w 7587348627840585
      // 6a4: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/client/util/Window; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: ldc2_w 11165593288052448
      // 6ac: invokedynamic K (Ljava/lang/Object;J)J bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b1: sipush 13946
      // 6b4: ldc2_w 6290291028026121617
      // 6b7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6ba: sipush 5581
      // 6bd: ldc2_w 4052436246153887285
      // 6c0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6c3: iushr
      // 6c4: sipush 20098
      // 6c7: ldc2_w 8818721169130136905
      // 6ca: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6cd: iand
      // 6ce: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6d1: sipush 5581
      // 6d4: ldc2_w 4052436246153887285
      // 6d7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6da: iushr
      // 6db: sipush 20098
      // 6de: ldc2_w 8818721169130136905
      // 6e1: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6e4: iand
      // 6e5: ixor
      // 6e6: sipush 5581
      // 6e9: ldc2_w 4052436246153887285
      // 6ec: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6ef: ishl
      // 6f0: sipush 26183
      // 6f3: ldc2_w 7380853769561247108
      // 6f6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 6f9: sipush 20098
      // 6fc: ldc2_w 8818721169130136905
      // 6ff: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 702: iand
      // 703: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 706: sipush 20098
      // 709: ldc2_w 8818721169130136905
      // 70c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 70f: iand
      // 710: isub
      // 711: sipush 20098
      // 714: ldc2_w 8818721169130136905
      // 717: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 71a: iand
      // 71b: ior
      // 71c: ldc2_w 7480622835713700
      // 71f: invokedynamic Ý (JIJ)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 724: bipush 1
      // 725: if_icmpne 88e
      // 728: goto 72f
      // 72b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 72e: athrow
      // 72f: aload 1
      // 730: ldc2_w 9499436627578825
      // 733: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/client/gui/screen/Screen; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 738: instanceof me/mioclient/m$$HgFhYlKYaxnoP3v73OntpAR1HvwD4lwAKUAjM8ZHihvMghUgWS07nOLt03pDzWfn2rhfw5es3HOk9AspU4NLBptn4kYoaxf1J
      // 73b: ifne 88e
      // 73e: goto 745
      // 741: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 744: athrow
      // 745: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 748: new me/mioclient/m$$HgFhYlKYaxnoP3v73OntpAR1HvwD4lwAKUAjM8ZHihvMghUgWS07nOLt03pDzWfn2rhfw5es3HOk9AspU4NLBptn4kYoaxf1J
      // 74b: dup
      // 74c: new net/minecraft/screen/ShulkerBoxScreenHandler
      // 74f: dup
      // 750: sipush 1009
      // 753: ldc2_w 3197296603418290236
      // 756: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 759: sipush 5581
      // 75c: ldc2_w 4052436246153887285
      // 75f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 762: iushr
      // 763: sipush 20098
      // 766: ldc2_w 8818721169130136905
      // 769: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 76c: iand
      // 76d: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 770: sipush 5581
      // 773: ldc2_w 4052436246153887285
      // 776: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 779: iushr
      // 77a: sipush 20098
      // 77d: ldc2_w 8818721169130136905
      // 780: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 783: iand
      // 784: ixor
      // 785: sipush 5581
      // 788: ldc2_w 4052436246153887285
      // 78b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 78e: ishl
      // 78f: sipush 32636
      // 792: ldc2_w 1320707100331775161
      // 795: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 798: sipush 20098
      // 79b: ldc2_w 8818721169130136905
      // 79e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7a1: iand
      // 7a2: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7a5: sipush 20098
      // 7a8: ldc2_w 8818721169130136905
      // 7ab: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7ae: iand
      // 7af: isub
      // 7b0: sipush 20098
      // 7b3: ldc2_w 8818721169130136905
      // 7b6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7b9: iand
      // 7ba: ior
      // 7bb: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 7be: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 7c1: ldc2_w 8674881897456246
      // 7c4: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c9: new net/minecraft/inventory/SimpleInventory
      // 7cc: dup
      // 7cd: aload 4
      // 7cf: sipush 23105
      // 7d2: ldc2_w 5528989408396685803
      // 7d5: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7d8: sipush 5581
      // 7db: ldc2_w 4052436246153887285
      // 7de: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7e1: iushr
      // 7e2: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7e5: sipush 20098
      // 7e8: ldc2_w 8818721169130136905
      // 7eb: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7ee: iand
      // 7ef: ixor
      // 7f0: sipush 20098
      // 7f3: ldc2_w 8818721169130136905
      // 7f6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 7f9: iand
      // 7fa: bipush -1
      // 7fb: ixor
      // 7fc: bipush 1
      // 7fd: iadd
      // 7fe: sipush 20098
      // 801: ldc2_w 8818721169130136905
      // 804: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 807: iand
      // 808: sipush 5581
      // 80b: ldc2_w 4052436246153887285
      // 80e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 811: ishl
      // 812: sipush 24482
      // 815: ldc2_w 3418725586493125701
      // 818: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 81b: sipush 20098
      // 81e: ldc2_w 8818721169130136905
      // 821: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 824: iand
      // 825: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 828: sipush 5581
      // 82b: ldc2_w 4052436246153887285
      // 82e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 831: iushr
      // 832: sipush 20098
      // 835: ldc2_w 8818721169130136905
      // 838: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 83b: iand
      // 83c: ixor
      // 83d: sipush 20098
      // 840: ldc2_w 8818721169130136905
      // 843: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 846: iand
      // 847: ior
      // 848: anewarray 854
      // 84b: ldc2_w 11244727588075756
      // 84e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)[Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 853: checkcast [Lnet/minecraft/item/ItemStack;
      // 856: invokespecial net/minecraft/inventory/SimpleInventory.<init> ([Lnet/minecraft/item/ItemStack;)V
      // 859: invokespecial net/minecraft/screen/ShulkerBoxScreenHandler.<init> (ILnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/inventory/Inventory;)V
      // 85c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 85f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 862: ldc2_w 8674881897456246
      // 865: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86a: aload 3
      // 86b: ldc2_w 8446031442456659
      // 86e: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 873: aload 1
      // 874: ldc2_w 9499436627578825
      // 877: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/client/gui/screen/Screen; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87c: invokespecial me/mioclient/m$$HgFhYlKYaxnoP3v73OntpAR1HvwD4lwAKUAjM8ZHihvMghUgWS07nOLt03pDzWfn2rhfw5es3HOk9AspU4NLBptn4kYoaxf1J.<init> (Lnet/minecraft/screen/ShulkerBoxScreenHandler;Lnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/text/Text;Lnet/minecraft/client/gui/screen/Screen;)V
      // 87f: ldc2_w 10494458784616716
      // 882: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 887: goto 88e
      // 88a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 88d: athrow
      // 88e: aload 0
      // 88f: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$2CwmTAv3BgArMMopjwJQ2QXiKVYrUeBe0MYt2ikXGm2WFSTwv92OmeVMQt07JNPPEqP39jcGI7v7iJ1s3N8bommVPepF3isCA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 892: ldc2_w 10892480201485530
      // 895: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89a: checkcast java/lang/Boolean
      // 89d: ldc2_w 11446099366803890
      // 8a0: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a5: ifeq 8ca
      // 8a8: aload 1
      // 8a9: ldc2_w 7857792782510988
      // 8ac: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b1: new me/mioclient/m$$hy3taIrLPeRtpnRendCw0MfrPdR5S41pDsu0bJ4JbmEN00WHr9W5vdszXl83mF3MIlbecsfjPvOkgaw7z061C1tnlCnylNMc2
      // 8b4: dup
      // 8b5: aload 4
      // 8b7: invokespecial me/mioclient/m$$hy3taIrLPeRtpnRendCw0MfrPdR5S41pDsu0bJ4JbmEN00WHr9W5vdszXl83mF3MIlbecsfjPvOkgaw7z061C1tnlCnylNMc2.<init> (Ljava/util/List;)V
      // 8ba: ldc2_w 8527847994482342
      // 8bd: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c2: pop
      // 8c3: goto 917
      // 8c6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8c9: athrow
      // 8ca: aload 1
      // 8cb: ldc2_w 7857792782510988
      // 8ce: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d3: ldc2_w 9269190858684810
      // 8d6: invokedynamic K (Ljava/lang/Object;J)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8db: aload 1
      // 8dc: ldc2_w 7857792782510988
      // 8df: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e4: aload 3
      // 8e5: ldc2_w 8446031442456659
      // 8e8: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ed: ldc2_w 9090895886947046
      // 8f0: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/OrderedText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f5: ldc2_w 8227901100134321
      // 8f8: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/client/gui/tooltip/TooltipComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fd: new me/mioclient/m$$hy3taIrLPeRtpnRendCw0MfrPdR5S41pDsu0bJ4JbmEN00WHr9W5vdszXl83mF3MIlbecsfjPvOkgaw7z061C1tnlCnylNMc2
      // 900: dup
      // 901: aload 4
      // 903: invokespecial me/mioclient/m$$hy3taIrLPeRtpnRendCw0MfrPdR5S41pDsu0bJ4JbmEN00WHr9W5vdszXl83mF3MIlbecsfjPvOkgaw7z061C1tnlCnylNMc2.<init> (Ljava/util/List;)V
      // 906: ldc2_w 10593089767584705
      // 909: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90e: ldc2_w 8089289809888741
      // 911: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 916: pop
      // 917: aload 3
      // 918: ldc2_w 7363509809100829
      // 91b: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 920: getstatic net/minecraft/item/Items.field_8204 Lnet/minecraft/item/Item;
      // 923: if_acmpne a98
      // 926: aload 3
      // 927: getstatic net/minecraft/component/DataComponentTypes.field_49646 Lnet/minecraft/component/ComponentType;
      // 92a: ldc2_w 7405781776372543
      // 92d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 932: checkcast net/minecraft/component/type/MapIdComponent
      // 935: astore 7
      // 937: aload 7
      // 939: ifnonnull 944
      // 93c: bipush -1
      // 93d: goto 94e
      // 940: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 943: athrow
      // 944: aload 7
      // 946: ldc2_w 8630097078386913
      // 949: invokedynamic K (Ljava/lang/Object;J)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94e: istore 8
      // 950: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pGSSn3gomzKHvb0elP8bVeJQy6cj8Jjxc9lr4B8A4o4xCkOXmZE41YCNx18bqlz8yrrnh7mrlJ5MgM6FeLIUejNrBL04UA22Z Lme/mioclient/m$$Namit6arBE9jZPXFh1prfRb2p1xvaBNLpPqjae0JGh5Qj4UYsmhdJ6LuJEb7BZcYbK7P6iWubxA4Cnm4D52RebVBjMfyEnpXE;
      // 953: aload 3
      // 954: iload 8
      // 956: sipush 20590
      // 959: ldc2_w 8031892709938674616
      // 95c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 95f: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 962: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 965: bipush 1
      // 966: ishl
      // 967: ixor
      // 968: ixor
      // 969: bipush 3
      // 96a: iushr
      // 96b: sipush 21970
      // 96e: ldc2_w 3348964135137426951
      // 971: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 974: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 977: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 97a: bipush 1
      // 97b: ishl
      // 97c: ixor
      // 97d: ixor
      // 97e: sipush 11885
      // 981: ldc2_w 1457238240244876680
      // 984: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 987: ishl
      // 988: ior
      // 989: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 98c: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 98f: bipush 1
      // 990: iushr
      // 991: ixor
      // 992: ixor
      // 993: ldc2_w 6470549822051068
      // 996: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;IIJ)Lnet/minecraft/item/map/MapState; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99b: astore 9
      // 99d: aload 9
      // 99f: ifnull a98
      // 9a2: aload 0
      // 9a3: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$2CwmTAv3BgArMMopjwJQ2QXiKVYrUeBe0MYt2ikXGm2WFSTwv92OmeVMQt07JNPPEqP39jcGI7v7iJ1s3N8bommVPepF3isCA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 9a6: ldc2_w 10892480201485530
      // 9a9: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ae: checkcast java/lang/Boolean
      // 9b1: ldc2_w 11446099366803890
      // 9b4: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b9: ifne a19
      // 9bc: goto 9c3
      // 9bf: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9c2: athrow
      // 9c3: aload 1
      // 9c4: ldc2_w 7857792782510988
      // 9c7: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cc: ldc2_w 9269190858684810
      // 9cf: invokedynamic K (Ljava/lang/Object;J)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d4: aload 1
      // 9d5: ldc2_w 7857792782510988
      // 9d8: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9dd: aload 3
      // 9de: ldc2_w 8446031442456659
      // 9e1: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e6: ldc2_w 9090895886947046
      // 9e9: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/OrderedText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ee: ldc2_w 8227901100134321
      // 9f1: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/client/gui/tooltip/TooltipComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f6: new me/mioclient/m$$ouc1uWUBoj6hi1q0uvMEZki27ZpP470KldeqF2uczpyaaa2WYricEWeHBU7td6VLaKGBK94kJsQq9TkOGB3QssKDLhCoaMm6m
      // 9f9: dup
      // 9fa: iload 8
      // 9fc: aload 9
      // 9fe: invokespecial me/mioclient/m$$ouc1uWUBoj6hi1q0uvMEZki27ZpP470KldeqF2uczpyaaa2WYricEWeHBU7td6VLaKGBK94kJsQq9TkOGB3QssKDLhCoaMm6m.<init> (ILnet/minecraft/item/map/MapState;)V
      // a01: ldc2_w 10593089767584705
      // a04: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a09: ldc2_w 8089289809888741
      // a0c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a11: pop
      // a12: goto a36
      // a15: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a18: athrow
      // a19: aload 1
      // a1a: ldc2_w 7857792782510988
      // a1d: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a22: new me/mioclient/m$$ouc1uWUBoj6hi1q0uvMEZki27ZpP470KldeqF2uczpyaaa2WYricEWeHBU7td6VLaKGBK94kJsQq9TkOGB3QssKDLhCoaMm6m
      // a25: dup
      // a26: iload 8
      // a28: aload 9
      // a2a: invokespecial me/mioclient/m$$ouc1uWUBoj6hi1q0uvMEZki27ZpP470KldeqF2uczpyaaa2WYricEWeHBU7td6VLaKGBK94kJsQq9TkOGB3QssKDLhCoaMm6m.<init> (ILnet/minecraft/item/map/MapState;)V
      // a2d: ldc2_w 8527847994482342
      // a30: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a35: pop
      // a36: aload 0
      // a37: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$RqxzLDl4eD0qPM6VMztsPfP4MkCZ2QuBLAqPP38OCf4sqBT10USeIjI66HDUB1QmXJ53jpby6jJo9zYt6si0ZU1uBx5agmccV Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // a3a: ldc2_w 10892480201485530
      // a3d: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a42: checkcast java/lang/Boolean
      // a45: ldc2_w 11446099366803890
      // a48: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4d: ifeq a98
      // a50: sipush -23199
      // a53: sipush -7531
      // a56: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // a59: ldc2_w 6895827111517611
      // a5c: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a61: astore 10
      // a63: aload 10
      // a65: invokedynamic apply ()Ljava/util/function/UnaryOperator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm (Lnet/minecraft/text/Style;)Lnet/minecraft/text/Style;, (Lnet/minecraft/text/Style;)Lnet/minecraft/text/Style; ]
      // a6a: ldc2_w 6664281051891533
      // a6d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a72: astore 10
      // a74: aload 1
      // a75: ldc2_w 7857792782510988
      // a78: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7d: aload 10
      // a7f: ldc2_w 10406329551260953
      // a82: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/OrderedText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a87: ldc2_w 8227901100134321
      // a8a: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/client/gui/tooltip/TooltipComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8f: ldc2_w 8527847994482342
      // a92: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a97: pop
      // a98: aload 3
      // a99: getstatic net/minecraft/component/DataComponentTypes.field_49624 Lnet/minecraft/component/ComponentType;
      // a9c: ldc2_w 7405781776372543
      // a9f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa4: checkcast net/minecraft/component/type/BeesComponent
      // aa7: astore 7
      // aa9: aload 7
      // aab: ifnull bb2
      // aae: aload 0
      // aaf: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$2je3YR3eIgrcrFZrp5XfG4e98x6iIsZHHvlc43HDaTqB1fXRRzveQ08shYtjrAUIjiK39ToWAJePy2VHkZImzro2De55ZtU7t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // ab2: ldc2_w 10892480201485530
      // ab5: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aba: checkcast java/lang/Boolean
      // abd: ldc2_w 11446099366803890
      // ac0: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac5: ifeq bb2
      // ac8: goto acf
      // acb: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // ace: athrow
      // acf: aload 7
      // ad1: ldc2_w 5683770437446974
      // ad4: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad9: astore 8
      // adb: aload 8
      // add: ldc2_w 6482412290815631
      // ae0: invokedynamic K (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae5: astore 9
      // ae7: aload 9
      // ae9: ldc2_w 9885992699338375
      // aec: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af1: ifeq bb2
      // af4: aload 9
      // af6: ldc2_w 7700221339301763
      // af9: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // afe: checkcast net/minecraft/block/entity/BeehiveBlockEntity$BeeData
      // b01: astore 10
      // b03: aload 10
      // b05: ldc2_w 5625133828560549
      // b08: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/component/type/NbtComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0d: ldc2_w 11002428606886847
      // b10: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/nbt/NbtCompound; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b15: astore 11
      // b17: aload 11
      // b19: sipush -23193
      // b1c: sipush -12174
      // b1f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // b22: ldc2_w 6026335289492652
      // b25: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2a: ifne b34
      // b2d: goto ae7
      // b30: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b33: athrow
      // b34: aload 11
      // b36: sipush -23200
      // b39: sipush 19438
      // b3c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // b3f: getstatic net/minecraft/util/math/BlockPos.field_25064 Lcom/mojang/serialization/Codec;
      // b42: ldc2_w 7663625966893624
      // b45: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/Optional; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4a: aconst_null
      // b4b: ldc2_w 10723109117388142
      // b4e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b53: checkcast net/minecraft/util/math/BlockPos
      // b56: astore 12
      // b58: aload 12
      // b5a: ifnonnull b64
      // b5d: goto ae7
      // b60: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b63: athrow
      // b64: aload 1
      // b65: ldc2_w 7857792782510988
      // b68: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6d: aload 12
      // b6f: ldc2_w 9295042499751819
      // b72: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b77: new me/mioclient/m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk
      // b7a: dup
      // b7b: invokespecial me/mioclient/m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.<init> ()V
      // b7e: swap
      // b7f: invokevirtual me/mioclient/m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Ljava/lang/Object;)Lme/mioclient/m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
      // b82: sipush -23192
      // b85: sipush -19100
      // b88: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // b8b: invokevirtual me/mioclient/m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/lang/String;)Ljava/lang/String;
      // b8e: ldc2_w 6895827111517611
      // b91: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b96: ldc2_w 10406329551260953
      // b99: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/OrderedText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9e: ldc2_w 8227901100134321
      // ba1: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/client/gui/tooltip/TooltipComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba6: ldc2_w 8527847994482342
      // ba9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bae: pop
      // baf: goto ae7
      // bb2: aload 0
      // bb3: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$Y9fLeauzWGYgDcRd8jLO8EWA6PCIEv8F79h1IxlhLSejCMy6ywPuZAIojIFNb8kWMqxMJPXHvpSGqsl8kk3HC9mBe7t7Cv0th Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // bb6: ldc2_w 10892480201485530
      // bb9: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbe: checkcast java/lang/Boolean
      // bc1: ldc2_w 11446099366803890
      // bc4: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc9: ifeq d3d
      // bcc: new me/mioclient/m$$3CbcjM1f57OTnwHs9q8HjXDwiq52B7LNbGeGj1jwEDp9ossfTS4hwcsZQhwHSOvi06DLDoRQZl3jS42bFV1KCqDSV1BvqCZoO
      // bcf: dup
      // bd0: invokespecial me/mioclient/m$$3CbcjM1f57OTnwHs9q8HjXDwiq52B7LNbGeGj1jwEDp9ossfTS4hwcsZQhwHSOvi06DLDoRQZl3jS42bFV1KCqDSV1BvqCZoO.<init> ()V
      // bd3: astore 8
      // bd5: aload 3
      // bd6: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // bd9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // bdc: ldc2_w 7262923046012076
      // bdf: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/registry/DynamicRegistryManager; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be4: ldc2_w 6970879589585679
      // be7: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/nbt/NbtElement; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bec: aload 8
      // bee: ldc2_w 10144774059840837
      // bf1: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf6: aload 8
      // bf8: sipush 27887
      // bfb: ldc2_w 3098066323727648559
      // bfe: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c01: sipush 5581
      // c04: ldc2_w 4052436246153887285
      // c07: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c0a: iushr
      // c0b: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c0e: sipush 20098
      // c11: ldc2_w 8818721169130136905
      // c14: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c17: iand
      // c18: ixor
      // c19: sipush 20098
      // c1c: ldc2_w 8818721169130136905
      // c1f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c22: iand
      // c23: bipush -1
      // c24: ixor
      // c25: bipush 1
      // c26: iadd
      // c27: sipush 20098
      // c2a: ldc2_w 8818721169130136905
      // c2d: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c30: iand
      // c31: sipush 5581
      // c34: ldc2_w 4052436246153887285
      // c37: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c3a: ishl
      // c3b: sipush 32590
      // c3e: ldc2_w 2769592234058159280
      // c41: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c44: sipush 20098
      // c47: ldc2_w 8818721169130136905
      // c4a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c4d: iand
      // c4e: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c51: sipush 5581
      // c54: ldc2_w 4052436246153887285
      // c57: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c5a: iushr
      // c5b: sipush 20098
      // c5e: ldc2_w 8818721169130136905
      // c61: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c64: iand
      // c65: ixor
      // c66: sipush 20098
      // c69: ldc2_w 8818721169130136905
      // c6c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c6f: iand
      // c70: ior
      // c71: ldc2_w 7951372549394619
      // c74: invokedynamic K (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c79: istore 9
      // c7b: aload 0
      // c7c: iload 9
      // c7e: i2l
      // c7f: sipush 12363
      // c82: ldc2_w 4449664497573640530
      // c85: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (IJ)J
      // c88: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c8b: sipush 5581
      // c8e: ldc2_w 4052436246153887285
      // c91: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c94: iushr
      // c95: sipush 20098
      // c98: ldc2_w 8818721169130136905
      // c9b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // c9e: iand
      // c9f: i2l
      // ca0: lsub
      // ca1: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // ca4: sipush 20098
      // ca7: ldc2_w 8818721169130136905
      // caa: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // cad: iand
      // cae: i2l
      // caf: lsub
      // cb0: l2i
      // cb1: sipush 20098
      // cb4: ldc2_w 8818721169130136905
      // cb7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // cba: iand
      // cbb: sipush 5581
      // cbe: ldc2_w 4052436246153887285
      // cc1: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // cc4: ishl
      // cc5: sipush 4887
      // cc8: ldc2_w 2002063822987958795
      // ccb: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (IJ)J
      // cce: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // cd1: sipush 5581
      // cd4: ldc2_w 4052436246153887285
      // cd7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // cda: iushr
      // cdb: sipush 20098
      // cde: ldc2_w 8818721169130136905
      // ce1: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // ce4: iand
      // ce5: i2l
      // ce6: lsub
      // ce7: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // cea: sipush 20098
      // ced: ldc2_w 8818721169130136905
      // cf0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // cf3: iand
      // cf4: i2l
      // cf5: ladd
      // cf6: l2i
      // cf7: sipush 20098
      // cfa: ldc2_w 8818721169130136905
      // cfd: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // d00: iand
      // d01: ior
      // d02: ldc2_w 9770781975168680
      // d05: invokedynamic K (Ljava/lang/Object;JIJ)Ljava/lang/String; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0a: ldc2_w 6895827111517611
      // d0d: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d12: ldc2_w 10406329551260953
      // d15: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/text/OrderedText; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1a: astore 10
      // d1c: aload 1
      // d1d: ldc2_w 7857792782510988
      // d20: invokedynamic K (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d25: aload 10
      // d27: ldc2_w 8227901100134321
      // d2a: invokedynamic Ý (Ljava/lang/Object;J)Lnet/minecraft/client/gui/tooltip/TooltipComponent; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2f: ldc2_w 8527847994482342
      // d32: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d37: pop
      // d38: goto d3d
      // d3b: astore 8
      // d3d: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ItemStack param1, List param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: getstatic net/minecraft/component/DataComponentTypes.field_49628 Lnet/minecraft/component/ComponentType;
      // 004: ldc2_w 7405781776372543
      // 007: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: checkcast net/minecraft/component/type/NbtComponent
      // 00f: astore 3
      // 010: aload 3
      // 011: ifnull 030
      // 014: aload 3
      // 015: sipush -23187
      // 018: sipush 10397
      // 01b: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 01e: ldc2_w 6066960075858733
      // 021: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifne 035
      // 029: goto 030
      // 02c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02f: athrow
      // 030: return
      // 031: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 034: athrow
      // 035: aload 3
      // 036: ldc2_w 10788785279494543
      // 039: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/nbt/NbtCompound; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: sipush -23176
      // 041: sipush 29013
      // 044: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 047: ldc2_w 9159662962776833
      // 04a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/nbt/NbtCompound; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 4
      // 051: aload 4
      // 053: sipush -23175
      // 056: sipush 3914
      // 059: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 05c: ldc2_w 6026335289492652
      // 05f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ifne 06c
      // 067: return
      // 068: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b: athrow
      // 06c: aload 4
      // 06e: sipush -23194
      // 071: sipush 23910
      // 074: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 077: ldc2_w 11390684196328797
      // 07a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/nbt/NbtList; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 5
      // 081: bipush 0
      // 082: istore 6
      // 084: iload 6
      // 086: aload 5
      // 088: ldc2_w 10249270978288439
      // 08b: invokedynamic K (Ljava/lang/Object;J)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: if_icmpge 23f
      // 093: aload 5
      // 095: iload 6
      // 097: ldc2_w 9942492289642518
      // 09a: invokedynamic K (Ljava/lang/Object;IJ)Lnet/minecraft/nbt/NbtCompound; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: astore 7
      // 0a1: aload 7
      // 0a3: sipush -23189
      // 0a6: sipush -19220
      // 0a9: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 0ac: sipush -23190
      // 0af: sipush -23212
      // 0b2: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 0b5: ldc2_w 9073487583872649
      // 0b8: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: sipush -23186
      // 0c0: sipush 6476
      // 0c3: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 0c6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c9: ifeq 0d3
      // 0cc: goto 239
      // 0cf: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d2: athrow
      // 0d3: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0d6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d9: ldc2_w 7262923046012076
      // 0dc: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/registry/DynamicRegistryManager; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 7
      // 0e3: ldc2_w 6287274604628144
      // 0e6: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/Optional; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aconst_null
      // 0ec: ldc2_w 10723109117388142
      // 0ef: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: checkcast net/minecraft/item/ItemStack
      // 0f7: astore 8
      // 0f9: bipush -1
      // 0fa: istore 9
      // 0fc: aload 7
      // 0fe: sipush -23191
      // 101: sipush -21862
      // 104: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 107: ldc2_w 6026335289492652
      // 10a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifeq 128
      // 112: aload 7
      // 114: sipush -23185
      // 117: sipush 1266
      // 11a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.c (II)Ljava/lang/String;
      // 11d: bipush 0
      // 11e: ldc2_w 7245021649095787
      // 121: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;BJ)B bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: istore 9
      // 128: aload 8
      // 12a: ifnull 239
      // 12d: iload 9
      // 12f: ifne 239
      // 132: goto 139
      // 135: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 138: athrow
      // 139: aload 8
      // 13b: sipush 27175
      // 13e: ldc2_w 8173128474680263115
      // 141: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 144: sipush 3516
      // 147: ldc2_w 2600879900346017354
      // 14a: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 14d: iushr
      // 14e: sipush 31955
      // 151: ldc2_w 5153740130670188332
      // 154: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 157: iand
      // 158: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15b: sipush 26656
      // 15e: ldc2_w 2926855375702066118
      // 161: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 164: iand
      // 165: ixor
      // 166: sipush 13621
      // 169: ldc2_w 1195978159023152891
      // 16c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 16f: ishl
      // 170: sipush 25631
      // 173: ldc2_w 601628167024545788
      // 176: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 179: sipush 471
      // 17c: ldc2_w 7709519726004070946
      // 17f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 182: iushr
      // 183: sipush 26656
      // 186: ldc2_w 2926855375702066118
      // 189: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 18c: iand
      // 18d: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 190: sipush 136
      // 193: ldc2_w 1381300044019362675
      // 196: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 199: iushr
      // 19a: sipush 26656
      // 19d: ldc2_w 2926855375702066118
      // 1a0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1a3: iand
      // 1a4: ixor
      // 1a5: sipush 5581
      // 1a8: ldc2_w 4052436246153887285
      // 1ab: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1ae: ishl
      // 1af: ior
      // 1b0: sipush 25631
      // 1b3: ldc2_w 601628167024545788
      // 1b6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1b9: sipush 19765
      // 1bc: ldc2_w 2023592774778791656
      // 1bf: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1c2: iushr
      // 1c3: sipush 26656
      // 1c6: ldc2_w 2926855375702066118
      // 1c9: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1cc: iand
      // 1cd: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d0: sipush 5581
      // 1d3: ldc2_w 4052436246153887285
      // 1d6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1d9: iushr
      // 1da: sipush 26656
      // 1dd: ldc2_w 2926855375702066118
      // 1e0: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1e3: iand
      // 1e4: ixor
      // 1e5: sipush 19765
      // 1e8: ldc2_w 2023592774778791656
      // 1eb: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1ee: ishl
      // 1ef: ior
      // 1f0: sipush 25631
      // 1f3: ldc2_w 601628167024545788
      // 1f6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1f9: sipush 26656
      // 1fc: ldc2_w 2926855375702066118
      // 1ff: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 202: iand
      // 203: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 206: sipush 13621
      // 209: ldc2_w 1195978159023152891
      // 20c: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 20f: iushr
      // 210: sipush 26656
      // 213: ldc2_w 2926855375702066118
      // 216: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 219: iand
      // 21a: ixor
      // 21b: ior
      // 21c: ldc2_w 5973484130508352
      // 21f: invokedynamic K (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: aload 2
      // 225: iload 6
      // 227: aload 8
      // 229: ldc2_w 9626990749899633
      // 22c: invokedynamic K (Ljava/lang/Object;ILjava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: pop
      // 232: goto 239
      // 235: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 238: athrow
      // 239: iinc 6 1
      // 23c: goto 084
      // 23f: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      if (f<"K">(var1, 10456687772532588L) instanceof InventoryS2CPacket var2) {
         try {
            if (f<"K">(
               (Boolean)f<"K">(this.m$$QlwDWVKVtNK9ftCR9L9rFeSoNvMwids9n7NxH3O48SAonwGkt7DO2vuLg5OVA2QqlGGR41t5VEyvsGj4e6fOxrP3kVuJNKrav, 10892480201485530L),
               11446099366803890L
            )) {
               f<"K">(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge,
                  (Runnable)() -> {
                     f<"K">(this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ, 9269190858684810L);
                     Iterator var2x = f<"K">(f<"K">(var2, 10104863648404523L), 6482412290815631L);

                     while (f<"K">(var2x, 9885992699338375L)) {
                        ItemStack var3 = (ItemStack)f<"K">(var2x, 7700221339301763L);
                        m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz var4x = f<"Ý">(
                           var3,
                           (
                                    b(27940, 4544463971733309175L) >>> b(5581, 4052436246153887285L) & b(22276, 5007029118279171280L)
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> b(5581, 4052436246153887285L)
                                          & b(20098, 8818721169130136905L)
                                 )
                                 << b(5581, 4052436246153887285L)
                              | (b(1314, 1280654489983807216L) & b(20098, 8818721169130136905L))
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(20098, 8818721169130136905L)
                                    )
                                 & b(20098, 8818721169130136905L),
                           6960400218512576L
                        );

                        try {
                           if (var4x == null) {
                              continue;
                           }
                        } catch (InvalidIdentifierException var5x) {
                           throw a(var5x);
                        }

                        f<"K">(
                           this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ, var4x, 8527847994482342L
                        );
                     }
                  },
                  8370886486456900L
               );
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }
      }

      if (f<"K">(var1, 10456687772532588L) instanceof ScreenHandlerSlotUpdateS2CPacket var6) {
         try {
            if (f<"K">(
               (Boolean)f<"K">(this.m$$QlwDWVKVtNK9ftCR9L9rFeSoNvMwids9n7NxH3O48SAonwGkt7DO2vuLg5OVA2QqlGGR41t5VEyvsGj4e6fOxrP3kVuJNKrav, 10892480201485530L),
               11446099366803890L
            )) {
               f<"K">(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge,
                  (Runnable)() -> {
                     try {
                        if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_7512 == null) {
                           return;
                        }
                     } catch (InvalidIdentifierException var7) {
                        throw a(var7);
                     }

                     f<"K">(this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ, 9269190858684810L);
                     Iterator var2x = f<"K">(
                        m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_7512.field_7761,
                        8124279624886183L
                     );

                     while (f<"K">(var2x, 9885992699338375L)) {
                        Slot var3 = (Slot)f<"K">(var2x, 7700221339301763L);
                        m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz var4x = f<"Ý">(
                           f<"K">(var3, 8960568825669664L),
                           (
                                 (
                                          b(29137, 1263661903733529101L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 1
                                       )
                                       >>> 3
                                    | (
                                          b(21869, 2507999509315239555L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 1
                                       )
                                       << b(19931, 7254333370345858586L)
                              )
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 1,
                           6960400218512576L
                        );

                        try {
                           if (var4x == null) {
                              continue;
                           }
                        } catch (InvalidIdentifierException var6x) {
                           throw a(var6x);
                        }

                        f<"K">(
                           this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ, var4x, 8527847994482342L
                        );
                     }

                     m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz var8 = f<"Ý">(
                        f<"K">(var6, 11057181225575900L),
                        (
                                 b(1314, 1280654489983807216L) >>> b(5581, 4052436246153887285L) & b(20098, 8818721169130136905L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> b(5581, 4052436246153887285L)
                                       & b(20098, 8818721169130136905L)
                              )
                              << b(5581, 4052436246153887285L)
                           | (b(1314, 1280654489983807216L) & b(20098, 8818721169130136905L))
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(20098, 8818721169130136905L)
                                 )
                              & b(20098, 8818721169130136905L),
                        6960400218512576L
                     );

                     try {
                        if (var8 == null) {
                           return;
                        }
                     } catch (InvalidIdentifierException var5x) {
                        throw a(var5x);
                     }

                     f<"K">(this.m$$6whdJEbqMx7h8KAh1pulvhOIkUebPIvdEOCPwsTJ8RpA7xRwK57ZnvQaafXNxvLfQxSFr6HBdmUNZE8pTMhIIgxHZXT93nXZJ, var8, 8527847994482342L);
                  },
                  8370886486456900L
               );
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }
   }

   public boolean m$$6VJBCIUJtCK1UmG823rlqYMnQEqnrOPUlVjIW4FvRdO8LuH0sJcFiCLC5YPw5KszjLTbzIbdFP1bKolNfoazSmzk77YmcOGW1(ItemStack param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 7100948389819326
      // 04: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifne 12
      // 0c: bipush 0
      // 0d: ireturn
      // 0e: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11: athrow
      // 12: sipush 6605
      // 15: ldc2_w 7214481840661819922
      // 18: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 1b: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e: iload 2
      // 1f: isub
      // 20: iadd
      // 21: sipush 5253
      // 24: ldc2_w 3612175716942577511
      // 27: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 2a: iushr
      // 2b: sipush 32398
      // 2e: ldc2_w 7789802042878956916
      // 31: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 34: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 37: iload 2
      // 38: isub
      // 39: iadd
      // 3a: sipush 7114
      // 3d: ldc2_w 7380858837289988150
      // 40: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 43: ishl
      // 44: ior
      // 45: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 48: iload 2
      // 49: iadd
      // 4a: ixor
      // 4b: iload 2
      // 4c: isub
      // 4d: ldc2_w 6767787283187305
      // 50: invokedynamic Ý (IJ)I bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 58: ixor
      // 59: sipush 20785
      // 5c: ldc2_w 3314474484862860000
      // 5f: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.b (IJ)I
      // 62: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 65: iload 2
      // 66: iand
      // 67: ixor
      // 68: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6b: iload 2
      // 6c: ixor
      // 6d: isub
      // 6e: getstatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 71: iload 2
      // 72: ior
      // 73: ixor
      // 74: ldc2_w 6399723372257972
      // 77: invokedynamic Ý (IIJ)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifne 85
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 84: athrow
      // 85: aload 0
      // 86: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$ntytm85jmwSGUVs1naPIS2wR2QMNV8OYr9RW4vOW0LtRbIYH5V23kgnAszwCKqa2LkT6pFTAsbSV7cpKdzB6Pklp61pMrOjsY Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 89: ldc2_w 10892480201485530
      // 8c: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: checkcast java/lang/Boolean
      // 94: ldc2_w 11446099366803890
      // 97: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ifeq ba
      // 9f: aload 1
      // a0: ldc2_w 7363509809100829
      // a3: invokedynamic K (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ldc2_w 11555626864549355
      // ab: invokedynamic Ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ifne f1
      // b3: goto ba
      // b6: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b9: athrow
      // ba: aload 0
      // bb: getfield me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.m$$7kWrrTeKZWnIMbm8lBvJzNTlAPj8EJLxeAUGzNhNo2zSu3FeObADSZQAN1oDVhbh8Z6TWdoeOnJ0n9O2o0Wie6zvdZjoO7RmH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // be: ldc2_w 10892480201485530
      // c1: invokedynamic K (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: checkcast java/lang/Boolean
      // c9: ldc2_w 11446099366803890
      // cc: invokedynamic K (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: ifeq f9
      // d4: goto db
      // d7: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // da: athrow
      // db: aload 1
      // dc: getstatic net/minecraft/registry/tag/ItemTags.field_54294 Lnet/minecraft/registry/tag/TagKey;
      // df: ldc2_w 10296545223231268
      // e2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: ifeq f9
      // ea: goto f1
      // ed: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // f0: athrow
      // f1: bipush 1
      // f2: goto fa
      // f5: invokestatic me/mioclient/m$$qSKPLudNE0CMQXAKDlros2m4T9mWvOVMWZK9EXLZBb5woWSYuajlpo8HgQxO3B2DIJkGR3cEo9ne8PMQn9mTM9sdU01cwp4to.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // f8: athrow
      // f9: bipush 0
      // fa: ireturn
   }

   public void m$$kTxNO7bxOV7y8wK9SPrd5LIxH5FNuf0Ft3pd0g4UJb31q1GzlkxuhREyKEVW4hQbIzBrXCkIpsREzH7FxtYlJ7vjanvefIL3i(Color var1, int var2) {
      this.m$$eysetzyJppVUHEwFIR5tAvAutOig8sqYcdI6dfUKe0XwYkYWG637CkD5VXu2Z05UeVSC31BBcDxVeGL6qAaJUHKj4inZU7XrL = var1;
   }

   public static String m$$VHmkUwXpgOrnr4Uxyvk4U2onXYKAPUvyTdtGbsMLPHnaFBwd1uDgSuTGui8T86OoqMWqmsei0iooCzJWCgjU3400ozis532jL(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{36, -118, 108, 104, 98, 79, -35, -72, 27, 81, -47, 105, 50, 124};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public String m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(long var1, int var3) {
      long var4 = var1 / c(31462, 8538121931125650429L);
      long var6 = var4 / c(18589, 1649423010201616768L);

      try {
         if (var6 > 0L) {
            return f<"Ý">(c(-23188, 1942), new Object[]{f<"Ý">(var6, 9819052088153246L)}, 8786622828604990L);
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }

      try {
         if (var4 > 0L) {
            return f<"Ý">(c(-23198, -8135), new Object[]{f<"Ý">(var4, 9819052088153246L)}, 8786622828604990L);
         }
      } catch (InvalidIdentifierException var9) {
         throw a(var9);
      }

      return f<"Ý">(c(-23195, -19530), new Object[]{f<"Ý">(var1, 9819052088153246L)}, 8786622828604990L);
   }

   public Color m$$lbZeIWI9Nq5EhvMiScMED8aYnzep3s6QGg1n2mOvLOA5renWIbFbo66awxZggaloOvKQfUOQZTWUiHefpRLIkkOXPxA4Lidzy(int var1) {
      try {
         if (!f<"K">(
            (Boolean)f<"K">(this.m$$10yB3S2lfALQSwCji9tpVBxhTXS9BnKJWpmGapftVpr01K1DP5TcRt1PmV3X1SkBiFcRiZRIljoMmRLxTL1IHznUtmV0j03Hf, 10892480201485530L),
            11446099366803890L
         )) {
            return null;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return this.m$$eysetzyJppVUHEwFIR5tAvAutOig8sqYcdI6dfUKe0XwYkYWG637CkD5VXu2Z05UeVSC31BBcDxVeGL6qAaJUHKj4inZU7XrL;
   }
}
