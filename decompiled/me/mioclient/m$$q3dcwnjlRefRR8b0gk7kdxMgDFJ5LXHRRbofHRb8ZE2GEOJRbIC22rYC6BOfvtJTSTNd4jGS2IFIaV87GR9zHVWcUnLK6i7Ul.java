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
import me.mioclient.m..NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.m..pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.mixin.m..LqZXWVZeOMTF9ZjDE7T5J9mTn8CoKJ1zKenr576hKBMt1YRtqBFRB7mb7XWO1K4J52OhQy6IGjYxWlPczaFZhpwKRGIfvrehY;
import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
import net.minecraft.network.packet.s2c.play.SetTradeOffersS2CPacket;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Formatting;
import net.minecraft.util.InvalidIdentifierException;

public class m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$DC7vEQZ9eUwPKQyDDqlM7Hl6d2ZLwDEZimphE8tFfeeo7QwTwMczoRkcAXcAf7lJGvUuPqQLmVOTrXtBqpcY3hcrbjRX3FfxA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MVWxDNMPOj6b3J6RdI5lPZXTuginLwDWoFgmltxs8XjgD7ZfbfoMfQMjnkJimnOkPsSskJHIVpNfyiP0xhmWRrgvF27EVE30t;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$gy1TziCnvBdsoFV1rxhp7ArujTmUcvO4hrBfYESTHUdzbgg981Xtb4ckanEW4xkXGDV4dCkFK43O4cKw2DVC9scXx4eyHDwHi;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Z7nQTdxNNj3iXrgRaLlFM30TnqDH5vIuIr2FTIViDrVWlxXtsVFtGA7ndGD8OCUa9enGABcpVyDnTR2Z0rLF4oHOJPvxVWamZ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$nusFaMFfrBI2laQceSWNaZZ0DDOnPc0XUDa35yQPrQnMSvUVjfzPxVboDM91UHJ7zF36dR5WvtGLs8uIXDeGUIhkMOMnYhZMD;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$v42rGuzszD6VupjJyp2fDaC5pDPaen6vqubeRpb7bYpPlj1WABihhz3HkEPbvOTxBNGijTYw7LmKeVGE4uPBuCELarfIcpfNX;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$pP7db5LbOhm6D4Nl3ur5xWdux5fa8hh9vdxix3BLYVZoi7AoRxoHNusHpFzfsTVGnqLNoJSeg84KyWgRBZBIF6Uo3mvJa0n9y;
   public final NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi m$$U9F0LVhXwvB7kC67uXJx0uMJdGIKQ6XPO5f1xOBxEldYr72QpTg5gsvtooVLLxPhPzQF3oLCEWMwTeqvdDhH522GSjnS8bwbn;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$BE2nXEkDFVs7Isg8vjgO1Gyc2HWzuqAVJ8DCORDuU1HEXsAFh6pkc0cL1weqWSkCDu2SyyqlzTxA42IF6ItEx7yVpNeUFXZuH;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$wBYoLQal2OyoN7IGgKoxhrQwt1ajlLdTODmpPq9lEgkMbXNWIoOD3tD2BIIa98OV6csxXG4DoEbQSyFUHpdIA6fBchBlw9feW;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$83R3E6EodN5c6b4hCtNIGiNPRcYJ2tHTWmO06h5wZc1wbB6eWC8MD5QbIPLEVtGdikOg6NpYK1vlhSgA7CLcPnbGgVGfIVYpD;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$ATyaj8esiDoQOISBeI8xUODMBPPA9ixIAik5SdAL2lDxKT9XP7YpZRO1VpTf2Ty73Ro6Vn03nIseNPeh9tc5aqjqxi2GumFkD;
   public boolean m$$64LJGRF8UyGBcXXP1BDzLHmsISXHfbsPMW4GxwmCm6fVwr06yvWUhVbstUtyURBeu2y8eR5cLDlmGsn0zoELMuQn1sc54uMke;
   public int m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[134];
   public static final String[] n = new String[134];

   public m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul() {
      super(
         c(4677, 11968),
         new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
            .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               c(4678, -10222).formatted(Formatting.field_1054)
            )
            .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(c(4679, 16116)),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N,
         new String[0]
      );
      f<"k">(this, 4976040067313551L);
      this.m$$U9F0LVhXwvB7kC67uXJx0uMJdGIKQ6XPO5f1xOBxEldYr72QpTg5gsvtooVLLxPhPzQF3oLCEWMwTeqvdDhH522GSjnS8bwbn = new NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi();
      this.m$$BE2nXEkDFVs7Isg8vjgO1Gyc2HWzuqAVJ8DCORDuU1HEXsAFh6pkc0cL1weqWSkCDu2SyyqlzTxA42IF6ItEx7yVpNeUFXZuH = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$wBYoLQal2OyoN7IGgKoxhrQwt1ajlLdTODmpPq9lEgkMbXNWIoOD3tD2BIIa98OV6csxXG4DoEbQSyFUHpdIA6fBchBlw9feW = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$83R3E6EodN5c6b4hCtNIGiNPRcYJ2tHTWmO06h5wZc1wbB6eWC8MD5QbIPLEVtGdikOg6NpYK1vlhSgA7CLcPnbGgVGfIVYpD = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$ATyaj8esiDoQOISBeI8xUODMBPPA9ixIAik5SdAL2lDxKT9XP7YpZRO1VpTf2Ty73Ro6Vn03nIseNPeh9tc5aqjqxi2GumFkD = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR = -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"oK17KHzzvIKXLGwctOkO",1923691569>())
         .length();
      char var17 = ' ';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 38;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 38;
               var10006 = var22;
            } else {
               var42 = 38;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 38;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 32;
                  case 1 -> 24;
                  case 2 -> 43;
                  case 3 -> 99;
                  case 4 -> 53;
                  case 5 -> 60;
                  default -> 80;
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
            long var8 = 6913371257875103480L;
            long[] var14 = new long[90];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"6K1KEhPBhesfNGSdYnhm",1717513799>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"YbMxVxZEkFuVscaj0Z4O",302920568>()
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
                           h = new Integer[90];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              22356, 635482657637904399L
                           );
                           long var0 = 987813727440014816L;
                           long[] var6 = new long[12];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"7mDau0MILOm7xipfH83k",1880120543>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"uAfHRGqg5obIDa56QoD3",2062581409>()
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
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"k">(
                                             c(21011, 5111663518198268833L), 8973724430087969L
                                          );
                                          m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"FT0nRItU2cbKI8bBkxl5",1424151307>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"Ao4Sxg6yO4gmfPON36jW",1745759184>()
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

                        var13 = (var12 = (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"OPazzkbXIbpkGdkqU8TG",840702421>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s<"aL5EnJ4g5x2UqGHdeRyh",1214350850>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26452;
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
               var21 = v(959088326998253L);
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
               var21 = v(959088326998253L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 4679) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 252;
            case 1 -> 177;
            case 2 -> 174;
            case 3 -> 128;
            case 4 -> 109;
            case 5 -> 37;
            case 6 -> 236;
            case 7 -> 86;
            case 8 -> 157;
            case 9 -> 230;
            case 10 -> 88;
            case 11 -> 178;
            case 12 -> 246;
            case 13 -> 253;
            case 14 -> 171;
            case 15 -> 94;
            case 16 -> 166;
            case 17 -> 105;
            case 18 -> 136;
            case 19 -> 28;
            case 20 -> 122;
            case 21 -> 237;
            case 22 -> 21;
            case 23 -> 47;
            case 24 -> 39;
            case 25 -> 41;
            case 26 -> 232;
            case 27 -> 159;
            case 28 -> 42;
            case 29 -> 197;
            case 30 -> 13;
            case 31 -> 233;
            case 32 -> 203;
            case 33 -> 31;
            case 34 -> 160;
            case 35 -> 127;
            case 36 -> 242;
            case 37 -> 207;
            case 38 -> 173;
            case 39 -> 121;
            case 40 -> 145;
            case 41 -> 62;
            case 42 -> 129;
            case 43 -> 45;
            case 44 -> 125;
            case 45 -> 79;
            case 46 -> 220;
            case 47 -> 225;
            case 48 -> 181;
            case 49 -> 17;
            case 50 -> 161;
            case 51 -> 143;
            case 52 -> 170;
            case 53 -> 32;
            case 54 -> 3;
            case 55 -> 154;
            case 56 -> 77;
            case 57 -> 168;
            case 58 -> 36;
            case 59 -> 103;
            case 60 -> 118;
            case 61 -> 234;
            case 62 -> 30;
            case 63 -> 152;
            case 64 -> 52;
            case 65 -> 188;
            case 66 -> 33;
            case 67 -> 217;
            case 68 -> 22;
            case 69 -> 153;
            case 70 -> 50;
            case 71 -> 93;
            case 72 -> 84;
            case 73 -> 65;
            case 74 -> 85;
            case 75 -> 235;
            case 76 -> 20;
            case 77 -> 167;
            case 78 -> 229;
            case 79 -> 244;
            case 80 -> 204;
            case 81 -> 60;
            case 82 -> 69;
            case 83 -> 40;
            case 84 -> 89;
            case 85 -> 1;
            case 86 -> 83;
            case 87 -> 182;
            case 88 -> 216;
            case 89 -> 163;
            case 90 -> 16;
            case 91 -> 51;
            case 92 -> 75;
            case 93 -> 19;
            case 94 -> 206;
            case 95 -> 8;
            case 96 -> 5;
            case 97 -> 144;
            case 98 -> 78;
            case 99 -> 147;
            case 100 -> 186;
            case 101 -> 240;
            case 102 -> 61;
            case 103 -> 90;
            case 104 -> 113;
            case 105 -> 67;
            case 106 -> 87;
            case 107 -> 43;
            case 108 -> 210;
            case 109 -> 231;
            case 110 -> 131;
            case 111 -> 169;
            case 112 -> 180;
            case 113 -> 255;
            case 114 -> 55;
            case 115 -> 116;
            case 116 -> 71;
            case 117 -> 176;
            case 118 -> 96;
            case 119 -> 14;
            case 120 -> 115;
            case 121 -> 137;
            case 122 -> 66;
            case 123 -> 183;
            case 124 -> 58;
            case 125 -> 11;
            case 126 -> 193;
            case 127 -> 187;
            case 128 -> 226;
            case 129 -> 195;
            case 130 -> 148;
            case 131 -> 251;
            case 132 -> 57;
            case 133 -> 199;
            case 134 -> 54;
            case 135 -> 111;
            case 136 -> 29;
            case 137 -> 191;
            case 138 -> 64;
            case 139 -> 4;
            case 140 -> 190;
            case 141 -> 12;
            case 142 -> 250;
            case 143 -> 25;
            case 144 -> 34;
            case 145 -> 0;
            case 146 -> 46;
            case 147 -> 9;
            case 148 -> 155;
            case 149 -> 142;
            case 150 -> 18;
            case 151 -> 156;
            case 152 -> 179;
            case 153 -> 140;
            case 154 -> 209;
            case 155 -> 112;
            case 156 -> 124;
            case 157 -> 194;
            case 158 -> 130;
            case 159 -> 201;
            case 160 -> 24;
            case 161 -> 149;
            case 162 -> 82;
            case 163 -> 107;
            case 164 -> 239;
            case 165 -> 227;
            case 166 -> 2;
            case 167 -> 212;
            case 168 -> 108;
            case 169 -> 70;
            case 170 -> 208;
            case 171 -> 221;
            case 172 -> 76;
            case 173 -> 213;
            case 174 -> 38;
            case 175 -> 151;
            case 176 -> 44;
            case 177 -> 120;
            case 178 -> 114;
            case 179 -> 211;
            case 180 -> 198;
            case 181 -> 189;
            case 182 -> 138;
            case 183 -> 254;
            case 184 -> 248;
            case 185 -> 91;
            case 186 -> 247;
            case 187 -> 98;
            case 188 -> 106;
            case 189 -> 135;
            case 190 -> 205;
            case 191 -> 141;
            case 192 -> 119;
            case 193 -> 63;
            case 194 -> 196;
            case 195 -> 134;
            case 196 -> 104;
            case 197 -> 214;
            case 198 -> 110;
            case 199 -> 26;
            case 200 -> 80;
            case 201 -> 224;
            case 202 -> 192;
            case 203 -> 92;
            case 204 -> 139;
            case 205 -> 172;
            case 206 -> 126;
            case 207 -> 7;
            case 208 -> 102;
            case 209 -> 200;
            case 210 -> 81;
            case 211 -> 56;
            case 212 -> 222;
            case 213 -> 101;
            case 214 -> 215;
            case 215 -> 72;
            case 216 -> 117;
            case 217 -> 158;
            case 218 -> 59;
            case 219 -> 68;
            case 220 -> 219;
            case 221 -> 15;
            case 222 -> 23;
            case 223 -> 150;
            case 224 -> 184;
            case 225 -> 223;
            case 226 -> 241;
            case 227 -> 95;
            case 228 -> 97;
            case 229 -> 53;
            case 230 -> 245;
            case 231 -> 228;
            case 232 -> 238;
            case 233 -> 132;
            case 234 -> 99;
            case 235 -> 164;
            case 236 -> 146;
            case 237 -> 123;
            case 238 -> 49;
            case 239 -> 27;
            case 240 -> 218;
            case 241 -> 165;
            case 242 -> 185;
            case 243 -> 162;
            case 244 -> 6;
            case 245 -> 202;
            case 246 -> 35;
            case 247 -> 10;
            case 248 -> 133;
            case 249 -> 48;
            case 250 -> 100;
            case 251 -> 249;
            case 252 -> 175;
            case 253 -> 243;
            case 254 -> 74;
            default -> 73;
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
      int var3 = (var0 ^ (int)var1 ^ 20915) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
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
            "me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void f() {
      m[0] = "g\u0002Cq]6y\nY>:7h\u0011Td\u001c1";
      m[1] = boolean.class;
      n[1] = "java/lang/Boolean";
      m[2] = "KR\u007fO@dKRh\u0013LkQ\u0019h\rL~Vh?P\u00159";
      m[3] = float.class;
      n[3] = "java/lang/Float";
      m[4] = "d(\\As\rj!\u001bIt\u0016' V\bL!A='bO5^\t1E~4At>k_%N4AO-Q~\u0006\u001b[u\b^\u0019 ]}TK'\u0017my\u0015y!\u0019[+Wa\u000bC\\hP0%JIQ\u0010B\u0015\u0005\u001fK\u0003b{\u0002^*Zhx\u001ea/-O\t\u0014y.+_\u001b?kU\u0003|\u007f\"xi";
      m[5] = "L=[\u0000\u001bWL=L\\\u0017XVvLB\u0017MQ\u0007\u001e\u001cO\t";
      m[6] = int.class;
      n[6] = "java/lang/Integer";
      m[7] = "oH";
      m[8] = "b\u001c\u001cjaxl\u0015[bfc!\u0014\u0016#Pm}!pvCF~7\u0000Mf'H7tdf~G\u0018]?x'|\u001b`kk@|,\u0003w<VY)xEE]x(Uwo^]0|hcex+\\BXT}:\u0000s~{F.\\T[]84{>X\":+\nu_eG3Pn?~e\u0017CTr";
      m[9] = void.class;
      n[9] = "java/lang/Void";
      m[10] = "(j7T\u001ex&cp\\\u0019ckb=\u001d\u0019D\u0000UI^Bx*^NNCau=Sq\u0003o3z~u\u0012P\u000f_{s5{)=\\R\u0003.\n_^_DY\u0000a~`'U?DwT\u001fx\b?OZ\u001cU\fh]l\u0018Tu~*p\u0011F\u0012`A\n\u0006x|f`\u000eG/0XxmA{\u001d^kA ";
      m[11] = "\u000b)";
      m[12] = "\u0003C";
      m[13] = "\u0015iX|I\u000f\u001efI3(\u0001\u0015mMi";
      m[14] = ";xcY>y;xt\u00052v!3t\u001b2c&B Bd";
      m[15] = "q\u0001nG'\u0002q\u0001y\u001b+\rkJy\u0005+\u0018l;(]y";
      m[16] = "$]8a!^$]/=-Q>\u0016/#-D9g~|{\u0003";
      m[17] = double.class;
      n[17] = "java/lang/Double";
      m[18] = "]\u000b\u0005Ma\u0016]\u000b\u0012\u0011m\u0019G@\u0012\u000fm\f@1BV?M";
      m[19] = "|\rM\u001c(Nw\u0002\\S@Ny\rO";
      m[20] = "40\u0016Vb`:9Q^e{w8\u001c\u001ffh3bTtLe;;hPlJ\u00144Zznc\u0011!iscc\u0017\u0006sV?}\u001bb]K[`>?~]fg:\u0011kJ>K6=\u000emX6a\u0011Vh3e.\u0001M\fm>`d|TB;,cJ_c|*-IC_i,\u0017vJSv\u00106Q}>";
      m[21] = long.class;
      n[21] = "java/lang/Long";
      m[22] = "A1NYLmO8\tQKv\u00029D\u0010pIU2\u000fwucH%2ghMD\u001b\nD\u0010WU1$U\u007fi\u007f\u00047VF5o`\u0010LCWK:*fFsi>'\u0001ufc07WCJa!Qp@p_\u0017\u0012@\u007fI\u0015\u00033\u007fOu\\#8wLJ~\u0018\u0002\\qg\u001cb7FgGk`\u0003GA";
      m[23] = "\r\u0006ks\u00167\r\u0006|/\u001a8\u0017M|1\u001a-\u0010<.oMf";
      m[24] = "hnn)MghnyuAhr%ykA}uT-3\u0016";
      m[25] = "$\u000b?Z~;/\u0004.\u0015\u0019#+\u0018(Y<2";
      m[26] = "\\\u0007?C\tn\\\u0007(\u001f\u0005aFL(\u0001\u0005tA=}^\\";
      m[27] = "tqm,&9\u007f~|cJ:q|~,f";
      m[28] = "Bd";
      m[29] = ".tU4lp }\u0012<kkm|_}or\u0012~\u0015\u000bs(\u0000~I;Gfrz\u0014\u00012T\u0000Z\u0014\u000f6V+^\u001d:_P\u0017bO>j~3 \boCj\n&\u001dmf.\u0013t\u0001\u001bfr2RC-FH\u0013VB\u0017hs;[\u0001\u00127X9R+lF&6W\u0014)hn\u0006W\u0011mlQ\u0004c\u001f\u00124";
      m[30] = "@;\u00031\u001e\u001b@;\u0014m\u0012\u0014Zp\u0014s\u0012\u0001]\u0001E'AF";
      m[31] = "glnM\u001a'ie)E\u001d<$dd\u0004\u0019\u001clp\u0010\u00131\u0005KY#L!!H^:U#\"L_\fqD|`s\u0006N=0d|&X'\u001f`='m99P1th!\u001e\\G\u0019v;\u001cc@:n\u0001.;a\u000fA\u0000=i`7W>\u007fM_we?)axrJ<\r\u007fm\u0002F*\u0003fH\u000fN5";
      m[32] = "\u000e\u001aAO *\u000e\u001aV\u0013,%\u0014QV\r,0\u0013 \u0007Ttu";
      m[33] = "sm\u0004K9\u001c}dCC>\u00070e\u000e\u0002:\u001eOgDt&D]g\u0018D\u0012\n/cE~g8]CEpc:vGLE\n<J{\u001eA?\u0012n9Y\u0010\u0016\u0006W?L\u00123BNmPd3\u001eoK\u0012R\u0013$NO\u0013h=\u001ffBPmb4dKz\u0013\u0013JkNEV=\u0002[N@\u00129=YzNmaWs,\u000e\\%\nyMr\u0015\u0002\nY|\u0019p<\u0002I;\u0012H8\u001ei0~e'\u0012o9hC9<gDk\u0015:EFIHP\b:qmi\u0015\u001eAF0]sh\u001fznsU`\u0019(b]Ab'tzK\u0015\u001c+{?]s\n?[MK\\!\u0000(fi\u0016\bKI1l\u001e";
      m[34] = "qSfafM\u007fZ!iaV2[l(nsID&Dhs(f}aZLt^\u0011kxPYD\rVFTT\u000f\f@fu,d:Yf\u0011j}~vit/|\u0018>MG(exVGdsa{IdnI\u007f,kNcNC8:XJux9\u007f]m}\u0004*xbvy\u000e0};St\u00029Db";
      m[35] = "\u0014Uz~KH\u001a\\=vLSW]p7XA\u0015T\u001aIum*H\u001cj\u0012f\u0015GmPSFJI\u001aI\u001ap#\b-|h\u0011=B;iQ\u00114T%cOoI@\u0006+KUJj\u0003wljM^m+fH(^\u0017Ds\u0016\u0017y\u001dIx^@^6UV\u0015\n~\u001eAab\bte$oi\u001e\u0005;TG";
      m[36] = "}\u0014!FXbs\u001dfN_y>\u001c+\u000f@>t\u0012xE[aB\u0014iyc5rAh@\u0006ft\tBLuKZDCsy_B\u0013`My_rIUn\u0003JU>EySDSC=YhN&3@MGyZ%\\\u007f\u007fi$\u001bHx\u0003DV8n}\t:W#6Qy[G\u0012ZE}F&\u00188~]";
      m[37] = "kPB\u0003\u001d9kPU_\u00116q\u001bUA\u0011#vj\u0004\u001eH";
      m[38] = "hz%Cv|hz2\u001fzsr12\u0001zfu@`_\",";
      m[39] = "4.\u0006X?V?!\u0017\u0017XT**\u0017\\c";
      m[40] = "\u0018G\u0011;@$\u0018G\u0006gL+\u0002\f\u0006yL>\u0005}T,\u001c{";
      m[41] = "Is86zVGz\u007f>}M\n{2\u007f]n\u0011]w0EUBsl6rzGsQ\u0019&JcuG\u000fU_fD\\>}u\u0012Ct,[LVRo\u0016\\sT'Dnv\blCs#*qieg-P\\\u0016E{\u0001Y\u007f\u0013TS\u0019}iT x3c\rb`~\u001fc`U#G1xS\u0012N}\"z";
      m[42] = "_?\r\u0013[%A7\u0017\\99F*";
      m[43] = "`f!Kx7~n;\u0004\u001b#z";
      m[44] = "j28zT_d;\u007frSD):23MZw2Gb\\\u0004W\u0016T!gRw4`\"\u007f\u0001B\u001c G|sl\"C|NJW\r ~Zz3\u0012~rvDD'QXn\u0005u?eds\u0006K2Ag|zr.\\rgbs8zCd\u0001\u007f\u0002%}REE\"^ U\\ocCsxw7-U^l";
      m[45] = "B!A\\INB!V\u0000EAXjV\u001eET_\u001b\u0004E\u001d\u001e";
      m[46] = "\u001c;EJH`\u001c;R\u0016Do\u0006pR\bDz\u0001\u0001\u0000S\u0016<";
      m[47] = "%\u0002s\u0017y\r%\u0002dKu\u0002?IdUu\u0017884\u0000,\\";
      m[48] = "\u001c29\u0012RN\u001c2.N^A\u0006y.P^T\u0001\b|\u000b\r\u001f";
      m[49] = "0;\rgo#>2Joh8s3\u0007.N\r\u0012-oHj\"kiJ|g\u0003mkldh\u0002\u001a=hHn?\u000f\u0014vYa\u0006\u0019\u0015UAQ?9\rIN`\u00155\bo]q<oo\u0014gC/\u0019o{hK*\u0007({[6\u0003\u0015-Y|n\u001a$\u001bV[|\t1\u0017SkS\u0002\u0013\u000bj\u007fv{h9L]2";
      m[50] = "XRE\"i/XRR~e B\u0019R`e5Eh\u000055r";
      m[51] = "qq\u007f`K]\u007fx8hLF2yu)kQd\"?TC]If2@PHnm'}xb(^\u0003=q\u0001+,\u001dLwvRG\u0012XZ\u0003NE\u001a5P}t}94LBhA5`m@^u\u0002ev{E\"\u0003YkqlP!O{sj\"!yfH[,8Cjejp\u001fC`a)E\u0004G\u0016";
      m[52] = "g4\u000be\u001e5i=Lm\u0019.$<\u0001,$3{)A\u007fAjn?]@\u000f\u0015NiP}\u0000\u0003c\t\u001dX!\u00112h\u007fp\u0006l:g\\g\u0018)8\u0005\u0017`\u001aheiq`69B%\u0013[\u0000\u000bh2p>D3bcu|D\fMhg_\u001bbL\u0010rCNlibo0\u0007<d\u001crY\u0000\r;&_I\u0015";
      m[53] = "t}\"*\f}t}5v\u0000rn65h\u0000giG`7W";
      m[54] = "^t$)\n.^t3u\u0006!D?3k\u00064CNa0Vt";
      m[55] = "Y\u001b\t9I7Y\u001b\u001eeE8CP\u001e{E-D!L!\u0011i";
      m[56] = "BZs}@Q\\Ri2!T\\Rjr\u000fH";
      m[57] = "|)\f\u0006\u0019||)\u001bZ\u0015sfb\u001bD\u0015fa\u0013A\u001bD#";
      m[58] = "\u0007\u0003]E=6\u0007\u0003J\u001919\u001dHJ\u00071,\u001a9\u0018\\im";
      m[59] = "V4|=c\u0003V4kao\fL\u007fk\u007fo\u0019K\u000e: 9[";
      m[60] = "<\"\u0017;iT<\"\u0000ge[&i\u0000yeN!\u0018W&3";
      m[61] = "&\u0001N(\b3&\u0001Yt\u0004<<JYj\u0004);;\t?Qi";
      m[62] = "XWhz\u0002cQ\u0018myrg\fZo \u001eUX\u00174|J\u0002[Gr<\u001d2PAd-r";
      m[63] = "g/Pcoadn\\ooX1yB\u001dg6/j\u0005p'%?)>";
      m[64] = "/n-XE\u0011l?!\u0014\u001a+s;/\u0006CGAlb^\u001a+*04\u0001JY'-,\u001d$\u0017p14\bV\u001am)(f\u0018Mq1=\u0014\u0015Pi-S_\u001dRv/n\u0016TIzhS_\u001eG,,9Y^W--SXH[ffbWNW+V";
      m[65] = "IR\u0017M\u0005nIS\u001aWtfZD\nP\u0018T\b\tV\bt?Q_\rY\u00062LG\u00117";
      m[66] = "<\b\u001ai$\\\"\u000eJ XHhN\u0011_?j+R\u0018v\u0016k/=K,>j\u00188\u0018i \u007f;\"O(ca\u0016(\u000b^\u001da>+\u001d.?\u0017.\u001d\u001bi\u0014n\"\u00059v\u0000l9$9L8K\u001f\u000b\u0013s\u001fl-_2-\u0007H?(' 7_\u000e<Gk\u0000P;:\u0018P:`}#\u0012``q{-1\u0010dK#\u0005\u0019biV;\u0019w,>J#\f\u0005!#R?bI|(]tSFz$\u0010D";
      m[67] = "\u0007;\\B\u007f3Z'_\u0000D4\u0014t_7\u007f!j\u0002v:\u000b?Cgi8\u0016\u001c\u0006\u0002K \u001f>D\u0005^\u0018\u0000\u000ef\u0016b\u0018\u0019\u001e\u0003hl\u001b.<U\u001aO\f<4D&O;\u0005\u001dY5t\u00035`ihN!\u0014mu$W\u0003xjW\u001dn,~\u0013\\gN\u0001*\u0018\u0007(u\u001b\u0002\u0011S\u0013W@\"lT9V~x7_?]\fu*G#3D%,C7\u0003O#:RX";
      m[68] = "q u\u0012f\u0014n4=\u0007\u0004\u001f&sT2K\u0016E\u00180\u0015i\u001e1\u0012c\u000eh!k.U$U'v\u00186\u0004f9x\u001dI!X+Mg<!~\u0010`\u0018a\u001cT\u001aH1|\u0011U\u00010\u0014c\u000ee!odpNJ>adW#@\u0006k:u284A\u00107\u000eE@Z\u001eSC`\u0007v\u0014\\E4\u00012\u001bc~8\u001cm8b\f5\u0001u$\fBb\u001dm1~O\u007f\u0005q_p\u0015:\u001ar/k\u0011gJ\n";
      m[69] = "ai>taheoxsQ53}\u0018U\u0015\u0016u\u000fp> <N5xR!\u0019%8&h\u000e\u0011q\u0016po\r-s( Mjkz\t\u0004Ij\u0010f\u0016!2\u0012;N<\u000fs!?{=3q#\u001d|3?b*\u0001e1\u000bEm\u0012r\n\u0018C \u0019\"38m5\u000eU\n0l.2Q\u0014\fs7-n\u00131\u000fm6x6/}`+`*Aq;-e ,q: \u007fQ";
      m[70] = "iCP_@P`V\u0000T99\u007f\bTrC%uiT\u0001H\b~iO\u007fU\u0003C^f\r\u0005-fIL_w6axl^e-hiAH~YRUB\u0001GSr^PV]7sCFKw\u000f@u[P\u0006W4oeyA\u0003_KUa\b$KoaBxUrNDrF4rqc{\u0007\u001bS\nZ0\b\u0007~M\u0005]H\u0014n\u000e>\u000eU\u0019\u007f\u0003\u000f\u0001S\u001523";
      m[71] = "K#qAS\u0006F:zG4\u0011\u0000oftR&}\u0004DjUO^3aBJ\bo\u001b@Pm\u001aj3@Z~\u001e\u001c2X\u001ar=TrO\u0016K\u0019r1Pu_3@\u0011TwF9\u0011{EUs\u0015J\"|pp\u0006l1[isDp\u0013&J~(o\u0006XL]\u0018l\u001cE\u001a\u00059b3cGk,w\u000fu+\u000f\n\u0012& \u0016\fJ\u0016%\u001e";
      m[72] = "N\u0005A>\t\u0011HZ\u0002&w\tH\u001e\u001e(\u001b;\u001c_ErIl\u001f\u0003\u00034\u0018\\\u0014\u0005\u0015%wVD\u001f\u0005 G]B\t\u0014OM\rX\u0019\u0011\u007fF\u000bN\b~";
      m[73] = "nFsH\u0002AbFmTrEs\u0007nN\u001ew#E4\u0019r\u001cx\u001ciG\u0000\u0011e\u0004u)";
      m[74] = "\u001eo)R$\u0017\u001dmk\u0000Z\u0007\u0016e8\u001f\u0004\u0000\u0016\u007f<c`\b\u000fy>Sk\u000e\u0019hQ";
      m[75] = "zGKt\u0001ae\u0014Od;zv\u0007IsWH+G\u0017%;#}\u001cNzI.`\u0004R\u0014\u0000a%\u001e\u0017)\u0003!!\u001d)";
      m[76] = "U'ZLp\fBu\u001b\f\u000f\u0000\u0017eX\r~\nv\u0019\u0011*~*Grt\u0014v:\u0000yL\u0010j\u001a\u000b\u0015a\u000ff\u001c\u0002\u0003G\u0011H\u0014\u007f\u0000\u0011\u001215r#T N\u0002V\u0002\u0011655\u000b6w@k\tU\u0018QHm[Y6EJS\u0007A \u00114_\b\u00046w\"K(v X\tt[]\u0002\u0012 ?:\n\u0007\u001ap4\u001b\u0005,\u0014M7[\u0001/*\u001ff]X*\u0012\u00147\u000b[I\u0014\u001c\u007f\u0015\u000bx\u001b\u001asX;";
      m[77] = "$ee\u0012[D c#\u0015k\u0019vqk\u0012(.:\u0001Y\u0007\b\rb1_W6\u0003\u0018,^\u0016T\u001c\u001dg}7:A\"\u001bj\t3\u001e(\u000f\u007f\u0017QD\u0000\u0014J\u0003T%*\u0019h#->\u001c\u0005`\u0003V\u001b1\u0005$;4\u0016\u00056}&\u0019\u0000\u0016=^RR \u001b4d\u0000\u001a\u0010\u0001l )U=3\u0012dP\bD\u0002\"%iW\u001a=:t\u001bZ\u0007%&\u001a\u0017\u0001\u0001 ,w\u0017\u0000\f:]";
      m[78] = "/s\u0004\bF\bw4\u0019N@cs%\b\u0011\u001c\u000fAuKLFY\u00166\u001e\f\u0001\u0012{6\u001f\u0001\u001bc/yLA\u0010\u0012w&KI{";
      m[79] = "eUP/8%~Q\r\u007f@4eS\u0014&<2c>\u0002\".8hX\u001f*)U";
      m[80] = "R0\u001c`%\\[x\u001flGFF}\u00117+t\u00129InGJVyK9w]KpKP~\u0012\u00131\u001a!&M\u00149q";
      m[81] = "Ao&\u0012ivDm!\u001cc\t\u001d?=\u0002te/h|^*8xl-\u0012c9Ic+\u001e.\t";
      m[82] = ",\u000fFS/\\/OBP\u0011\u0004z\r\u0018Q}6*AB\u0007\u0011\u0018&\u001cHTn\u0011n\u001fD6";
      m[83] = "@|]\\SA@}PF\"ISj@AN{\u0001'\u0018\u0017\"\u0015\u0002pEZ@VNsPZ\"";
      m[84] = "A=LJuO\\5K'bD],\"\u0016jXSkOVyH\u0010P";
      m[85] = "6=\u00107\u0003/6<\u001d-r'%+\r*\u001e\u0015wf]qr<\"*\u0017<\u001f<#'\rM\f(5-\u001c \f)87mtCzx<\u001c,\u001c}pW";
      m[86] = "{\u0011T\u007f:2x\u0013\u0016-D-q\u0000f/87K\u001bb*#%k|\u0010(#+y\u000e\u001d5;7\u0017FM3?#'MK%.L";
      m[87] = "h}; -c;#oh*\u00054i'h5t>\b[!\u0012t\u001e90D,|\u000e~;|(`.uWQ7l(|Aw)B \u0001B!*;\u0001\fad\u0018D6(@!\u000e?\u0001utGxa=+Zapgo'turY3?b!\fU<ztG\u001aA\u001c\bbh1~o#@\"\u00185\u000etE*H`a|3ep|){k\u001avi!5;+yo-x\u000b";
      m[88] = "aQ\\)\u000e~b\u0011X*0&7S\u0002+\\\u0014c\u001e_w\u0000C3R\u001avYs$O\u0013v0";
      m[89] = "\tEY4kN\u0017C\t}\u0017Z]\u0003J\u0017Ve\u001bdZ-Ic7Qi\u000ew]2^F2WONOU\u0011VC<bo-wC\u0017Pt'or!w[}Z\u000e\n\u0011~3wo\nCl!V\u0006,\u0011L\u000es\u0005@p}\u0012mNKSj*(_!L\u000e#+\u0004\u001e\u0017t?Sg3ev\u0007w\u00005kTM+Y\u0016HZ?&D\u000eT4=*B\u0010_U1*\\\f/";
      m[90] = ";M\u0017\u0017\"\t`\u0010\u0013U$9c\f\u0014\u0016,Ee\ny\u0000(Wo\u0001\u001f\u001d P\u0002";
      m[91] = "UP\u001d\u0004WK]YD\\=EW]EXQw\u0001\u001a\u0018\u0000\u0004 S\\]\u0005T\u0010DAT\u0005=";
      m[92] = "\u001f\u0001B\u0015\u00163\u0001\u001d\u001eTi(\u0003\t\u0005\u0001\u0015.\u0005d\u0013\u0005\u0007$\u000e\u0002\u000e\r\u0000I";
      m[93] = "(/uR\u000b\\7|qB1G$owU]up#.\u000b\u000b\")v*ONX7jv\u000e1";
      m[94] = "L8=u~AJ42gO@[%qb>J:Y8E>j\u000b2]{6zL9e\u007f*ZGUH`&\\NCn~\bT3@8}qu>c}O\u000eB\u001aB8YuuGv^/+I\u0019Xx'-\u001b\u0015vl%\u0013G\r`8[\u001fHHv^M\u000bh:`qf4\u001b\u0011B;O\u007fzFG3\u001f-X\u0015f3o>[\u000bo\u0003#)B\u0010gq.4Z\f\t=s?UG82u3\u0018w";
      m[95] = "\u0019x^t\u00174\u001d?Bbv=\u0019?%#\u00184\u001axHc\u000b$YC\u0014|\u0007;_.To\u0017xdrKc\b~\t2XsKE";
      m[96] = "G#Q&\b\u000f\u0004j\r`8U\u0019w=e\u0007jOa\u00073Zj^>=\u0014\u0006iU\u0003\u0012\rCTe\u001d'\u0013E^J'%<wrzk<\u000fSPt\u001524g@Q`\u0000\u0018Xw\u000f\n2'CyN\u001d)\u0003yYo\u0010\t;Gaj&\u0001\u001bi_j7^ uM\ne&1EpR\u0019,\"sT\u000f\u001b\u0003]F\bJ PeB\u000e\f'`a^WR5\u0012lCON[Yl\u0000\u0000^*\u00013\u0007\b5";
      m[97] = "`/Y(]mz\u007fPx?6|n7*[*w\u0012U%X0t`X8@,\u001a";
      m[98] = "@!UU)z\u0016=\u001fCVb\u0010$\u0000GV$\u001b8\nU$)\u0006 \u0016;ht\r/]\ngr\u0001bm";
      m[99] = "\u001d\t]\u0010pZ\fDJ\u0002L\u0006\u001b\u0016K\u00060\u0000\u001d{]\u0002\"\n\u0016\u001d@\n%g";
      m[100] = "vKbfbd.\f\u007f d\u000f$\u0017wg\b5sJ/\u001fci(\u0017|mnt0\u000b\u0012";
      m[101] = "4\u001e2\f:$+\nz\u0019X/cM9\u001d)%\u00021p:)\u00053Z\u0015\u0004!\u0015tQ-\u0000=5\u007f=\u0000\u001f13v+&\u0001\u001f;\u000b(p\u0002f\u001a\u0006\u000b50\u0019-\"*p&b\u001a\u007f\u001e\u0016P<&!00X:t-\u001e$Z\u0004(5\bp$\b'p\u001e\u00162\u001c\u0007\u0002\b9\u0019#t)*s0h\u0015~/{`(w2\u0000;\u0001$w,\u001cK\u0000=w2\u001e1\u001e!+sau\f(:\u007fPz\n$wO";
      m[102] = "ED&]Uf_\u0014/\r7\"V\u001dk[p2?EpQP2MHmIL\\ED&]Uf_\u0014/\r7";
      m[103] = "\u001c1W\u0019P!\u0012q@\u0013\".S\"N\u0000S$2^\u0007'S\u0004\u00035b\u0019[\u0014D>Z\u001dG4ORw\u0002K2FDQ\u001ce:;G\u0007\u001f\u001c\u001b6dB-c,\u0012E\u0007;\u0018\u001bOqaMF'\u0011_GE@u\u001dqSG~)\u0005g\u00079r&@qa/f\u00062gN\u0004Yu\u0019E\u0004-\u0012\u0014N@\f}F'@`ZD\u001f5\u0019d<F\\u\u001a0\u0001E\u001cq\u0019\u000e";
      m[104] = ".!8N\u0007\u0003*f$Xf\u001d>fC\u0019\b\u0003-!.Y\u001b\u0013n\u001arF\u0017\fhw2U\u0007OS";
      m[105] = "\u001a^\u0005?Dk\u0012N\u0001\"%\u007fF^\u0000(IM\u0012\u0013\\v\u0015\u001a\u0012S\u0007rU{\u001b\u001c\u0002q%";
      m[106] = "4\u0012A\u001a\u001a\u000b0U]\f{\u0011-DS\u0006{D%YJLJK#U\u0007|";
      m[107] = "hk5\u001e}()7$\u0017\u001d+z.+@q\u0019(lt\u0018\u001d0}/1Vp0|\"+'";
      m[108] = "|I\u0014Y\u001eubOD\u0010ba(\u000f$e\u0010Yn_\u0002\u0011_Fge\"P\bd[x\u0005~RIh\u0019\u0018j\f:ts\u0015@\tAFR\u0015\\)9JQ\u0017q\u0010oYe\u0012a#DN`\u001ee\u001aUnL\u001bI\u0013F5XDD\u0000y[q4j EK\u00182l(hB\u0013\"KYF:l\u0013LX5cR\t Yz:FG\u001dZ:>Ey\u001c\u0004ccM\u000b\u0011\u0019{\u007f#@\u0011Z4oR\u0018N]<\u0004";
      m[109] = "}\u00182p\u001er}\u0019?jozn\u000e/m\u0003H8Kr5S\u001f:N)o\u0013}y\u0002*z\u0013\u001f:Cw:\u0004nb\u001cp2o";
      m[110] = "#=(i8<-}?cJ3l.\u001e5u\f:8$c(\f+g\u001eDt\u000f Z1]12\u0010D\u0004C78?~\u0006l\u0005\u0014\u000f2\u001f_!6\u0001L\u0011d\u0015&$9#H*\u0011zS\u0011w1\u001f;D\nS\u000b?\u001aI*k5\u0007\u001f\u007f\"K\u001b9\u001fn}p\u0007+\u007f<\u0005a7\u0016'@\u000fr\u00012zB \r.:\u007fl%4w(&hC1,1'l1<1);\u0002%gu(!o)b!:@";
      m[111] = "\tu\u001fF6,\rsYA\u0006q[a:z~rM7QQ`xN2\"\u0005BL\u0013\u000f.zcy\u0014?%|bE\u000f\u0011\rbJ/>7\npiX\u00077\u0011MH+M\";T9+4w\\EAU\u0005\u001cQb^M\u001a(0FW*1&\u0001[jlO\u001d,t\u007fFN\u000f=XKkI-+x}P.71=:r\u0010*\u000eO7o\b6`\u0004=z\ttY\u0007|v\u0005t`";
      m[112] = "s\u0000#d\u001efpA/h\u001e_+@\u0000\u007f_#;;t+\u001fo!J,t\u0018gJ";
      m[113] = "WR6(\u0014cITfahw\u0003\u0014;\u001d\u0014(TJ\u0006\u001f2-wX\u0005l\u0011{wea8\u001a_n\u0006\u0000:TyCq\u0017i\b-B\tjh\tlbZ\u001f`*L_\u0004\u001ao\u0012*JC\u000b\u0017\u0001Pmz\u0000`\u0014Nl\\`\u001f\u0013-Ug'\u001a\u0006s\u007f[fh\r}J\u0004?\u0001\u0016#h\u0003\u001d-\u0006|\u0014_\u0001QTtH_5#YiPC[m\u000euHV)`\u0013mT8e=\u0018b\u001f\tj;\u0014//";
      m[114] = "M,\u00183K-P$\u001f^Z\"Z\u0007\u001b.FK\u0018pNnQ:@/If:";
      m[115] = "rc[\u00014qofP\b_hoxK\u00173Z;;\u0017Ko\rxvG\u000fc0i;P\u001d_";
      m[116] = "@:\u0011/p\u001eF6\u001e=A\u001fW'L\u0014;G\u0018su\u0015|\u0000\u0007{\u00137\u0001A6v\u0017 >8\u0002`p\b\u0013\u001fCob\u001e\u00038\u00191k!|\u001a9htu\u0019\u0018\u0011hD7\u0004\u0017\nsS!39AWm,\u0005=\u001aV\u00134+\u0005@ap\u001f\n\u001d:if{=;CgN\u0006\u0001E\u00165a#\u001bG\u0004QfEz\u0004En\u0011xyDAm/y'\u001d\u001ce]t:\u0005\u0000\u000bM8#\u0015K{^;=\u001c{";
      m[117] = ".3\u0006\u0011\\n:h\u0006J\"zs%\u0016\u000bSp\u0012Y_,SP#2:\u0012[@d9\u0002\u0016G`oU/\tKffC\t\u0017en\u001b@_\u0014\u001cO\u0016c\u001a&cx2B_0\u0018Oov9FFs1X\u001fN@!=v\u000bL~}%`_2rr`v9$fR\u0012`\u0016\u000fY!9B\\&\u0012@nGTvSeoe\u0018O\u0018\">5d\u0007\u0018}8w\u0015\u0013C}c\t";
      m[118] = "\u0007JjM1'\u0019L:\u0004M3S\fYr\u0010&1Lbh.'$OL\tp\r\"E7}0\u001bC\u001bHW*\u0007\u0013\\`y!\b4qU\u00047\u0004 }Uq$k:A<Q&\r8\\x\f$\bCPgy=->Dvf#;\u001aqFS=8\u0013K;H\"6=_Fs i:mY\n\u000b8#oX43n\u0000[7\f7hF\\\u0007\b+1\u0018Nu\u00056)\u0004 >\u0005uf\u0014QfZrn\u007f";
      m[119] = ":@JS\u001fP<LEA.Q-]\u0006D_[L!Oc_{}J*]Wk:A\u0012YKK1-?FGM8;\u0019XiEE8O[\u0010dH\u001b\nioSl:O\u007f\u0014d1\u000e)\tJXo \u000f\u0001L\nc\u000e\u001b\u0003rV{\u0018O}~Y>\u000e)kjyL\u0018\u0006@U\ng:Li\u001ek0?D9LIc\u001eDI_J}\u0017t\u0003OIz\u001eD\bI_kq\u0016DL[1\u0001\u0005GRR\u0001";
      m[120] = "Sj.W\"C\u000b-3\u0011$(\u00016;VH\u0012Vka.aB\u0017+/CaC\u001a1^";
      m[121] = ";h\u0010_\u0002v-s\u0011\u001fczs<'\u001d'\\6tQW<}\u0006]\u000b\u001a:R?AW\u001e\b/\u001eB6JSU\u001eJ\u001ei\n]5J\u0011[\u001fm\u001cV)W2&\r|\u001fW\u0001e8n_N\u0007YnA#uY}\u0013H>d\u0011#\u001f{2~\u001e&\u0012yPw\u001dX\u001d\u007f*Y\u0002}5^\u000fdSC<^^%\u0006/f(\u0011\u001d\u001agapn";
      m[122] = "Xq\"\"EkEt)+.rEj24B@\u0017(kj.+Nq5=\\&Si)SQ.V/25\u0010rG&R";
      m[123] = "q\u0001\u000f1j\u000ef\u001c\u00061\u0003[u\u0000\u0017loi\"@G39>r\u0012\u001ebfF~CG6\u0003U'GK:<\\hL\u0018\u000b:\u000f L\u001czbP'Dw";
      m[124] = "E6\u0010b XFv\u0014a\u001e\u0000\u00134N`r2Cx\u0010;\u001e\u001c\u0007yEb.Y\u001csN\u0007";
      m[125] = "#a{'\"\u0018=g+n^\fw'd#/\u0006\u0016[-\u0004/&'0H:'6`;p>;\u0016kW]!7\u0010bA{?\u0019\u0018\u001fB-<`9\u0012ah\u000e\u001f\u000e6@-\u0018d9ktKn:\u00055Zmf<W9tyd\u0002\u000b!b-\u001a\u000e\u0004dtK\f\u001a$\u0016bd'%W=@.\u000en6jE&^.\u000e+z}\"3\u000b s\u0016`2\u0019+;'o4\u0015f\u000b";
      m[126] = "\u0000A:l!P\n\u001c7o\u001cG\u0000\u0004\r>xU\u0000xb9mVV\u0015\"*}\u0015m";
      m[127] = "x=J$\"7q(\u001a/[P/<\u0014:c|\\,ev\u0011?Y*V7=3}&n\u0005\u001dgd\u0003dq!Ig1A\u000f<P^uAr81t\u0010\u001fqfJe\"X\u000b\u001fb!&I)\u0002\\~-{\tji_&cw)w.&o0\tMX!n(\nEB\u001f\u001d,?IL0h9!6|vvK6ttsB)%r !$w=iy#Vz qeM";
      m[128] = "\u001eJI~O2HV\u0003h05\u000f\u0018/Vm mX\u0014LS!x[:-\r\u000b~QAYM\u001d\u001f\u000f>sW\u0001OH\u0016]\\\u000ehe# J\u0002|i#UYmfUJu[\u000bdH\u000e(Y\u000e\u001fD\u0011]@+bP\u0000B^=Fe0w@>O_Ml_0aK0W]ofy/.v>\u007f{.\u0010]*I\n\u0017rN,\u001dXq,V7DZ\u0003!K/X4H!\b`HE\u0010~\u000fh#";
      m[129] = "ES\u0011\u0005A2^WLU9#BuJ\u001dE39\u0001\u001e]\t)HYAZ\u0001B";
      m[130] = "\u0006\u0014W\b\f\u0004\u001bLV\u001c~\u0012\u0003KC\u001a\u0017\u001e:EC\n\u0013x]\u001d\u001fG\u0015\t\u0005B\u0018O~";
      m[131] = "O\u0013J?y'[HJd\u00073\u0012\u0005I\u0000N\u0007\u0004S\u00131D,|mE\u0014=ibh\u0018\u0004K\u0007Xfa9?\u0006\u000fx\u0019%u+LdDhYj~d\u00186M\u0006Whq!B7rP\u0013\u001194zca7x\u0015\u0001\u0017xb[6|hE`F\u0016~VKby\u001dakoij\u001b_OO\u0000?:q{nXynAR\u0018`}h\u0007U(da1YGZi|)E)Ybe1@XM9ej>";
      m[132] = "-aWQc\u0004*!U\f gq2R\f\u007f\u000bCf\u0011Q)_\u0014%\\\u0000g[)4\u0011\u0017ug";
      m[133] = ">\u001ceVW4h\u0000/@(3/N\u0000\u0000\u0017\fyX:VJ\fh\u0007\u0000q\u0016\u000fc:/hS2S$\u001avU8|\u001e\u0018Yg\u0014LR\u0001jC6B,\u000fQw&gY=}H\u001193\u000fBS\u001fx$\u0014fi?Y)4^W\u0007\\\u001f<~y9\\\u000ecEe+<\\\u001bTU\u0016d \u0011Gc29\">8E,i\\;ZV*=\u000e]\u0004N1d\f/\tS)xbd\t\u0010fh\u0013<V\u0017n\u0003";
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
         if (var6 != 'b' && var6 != 'r' && var6 != 'S' && var6 != 'L') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'H') {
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
            if (var6 == 'b') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'r') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'S') {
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
               var10 = v(959088326998253L);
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
               case 0 -> 17;
               case 1 -> 54;
               case 2 -> 16;
               case 3 -> 36;
               case 4 -> 53;
               case 5 -> 52;
               case 6 -> 33;
               case 7 -> 30;
               case 8 -> 63;
               case 9 -> 29;
               case 10 -> 18;
               case 11 -> 11;
               case 12 -> 49;
               case 13 -> 23;
               case 14 -> 57;
               case 15 -> 35;
               case 16 -> 56;
               case 17 -> 62;
               case 18 -> 4;
               case 19 -> 14;
               case 20 -> 45;
               case 21 -> 50;
               case 22 -> 21;
               case 23 -> 7;
               case 24 -> 20;
               case 25 -> 1;
               case 26 -> 10;
               case 27 -> 37;
               case 28 -> 59;
               case 29 -> 9;
               case 30 -> 48;
               case 31 -> 42;
               case 32 -> 61;
               case 33 -> 44;
               case 34 -> 22;
               case 35 -> 34;
               case 36 -> 31;
               case 37 -> 8;
               case 38 -> 32;
               case 39 -> 3;
               case 40 -> 43;
               case 41 -> 24;
               case 42 -> 2;
               case 43 -> 46;
               case 44 -> 0;
               case 45 -> 5;
               case 46 -> 28;
               case 47 -> 25;
               case 48 -> 38;
               case 49 -> 19;
               case 50 -> 13;
               case 51 -> 40;
               case 52 -> 6;
               case 53 -> 58;
               case 54 -> 55;
               case 55 -> 15;
               case 56 -> 27;
               case 57 -> 51;
               case 58 -> 47;
               case 59 -> 41;
               case 60 -> 60;
               case 61 -> 26;
               case 62 -> 12;
               default -> 39;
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
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 8575100277078560
      // 04: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: astore 3
      // 0a: aload 3
      // 0b: instanceof net/minecraft/network/packet/c2s/play/PlayerInteractEntityC2SPacket
      // 0e: ifeq e4
      // 11: aload 3
      // 12: checkcast net/minecraft/network/packet/c2s/play/PlayerInteractEntityC2SPacket
      // 15: astore 2
      // 16: aload 2
      // 17: ldc2_w 7289021695405814
      // 1a: invokedynamic k (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: instanceof net/minecraft/entity/passive/VillagerEntity
      // 22: ifeq e4
      // 25: aload 2
      // 26: sipush 21215
      // 29: ldc2_w 5737298730824709542
      // 2c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2f: sipush 14161
      // 32: ldc2_w 6623337881351737401
      // 35: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 38: iushr
      // 39: sipush 552
      // 3c: ldc2_w 4827860720812615021
      // 3f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 42: sipush 29516
      // 45: ldc2_w 7185302167219573798
      // 48: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4b: ishl
      // 4c: ior
      // 4d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 50: ixor
      // 51: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 54: sipush 2241
      // 57: ldc2_w 1742633481529585605
      // 5a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 5d: iand
      // 5e: isub
      // 5f: sipush 30488
      // 62: ldc2_w 6340687381433520193
      // 65: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 68: ishl
      // 69: sipush 552
      // 6c: ldc2_w 4827860720812615021
      // 6f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 72: sipush 14161
      // 75: ldc2_w 6623337881351737401
      // 78: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 7b: iushr
      // 7c: sipush 552
      // 7f: ldc2_w 4827860720812615021
      // 82: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 85: sipush 1566
      // 88: ldc2_w 5758690783789375841
      // 8b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 8e: ishl
      // 8f: ior
      // 90: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 93: ixor
      // 94: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 97: sipush 2241
      // 9a: ldc2_w 1742633481529585605
      // 9d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // a0: iand
      // a1: isub
      // a2: sipush 31791
      // a5: ldc2_w 1931185765596109646
      // a8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // ab: iushr
      // ac: ior
      // ad: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b0: sipush 20723
      // b3: ldc2_w 2853515853835286500
      // b6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // b9: ishl
      // ba: ixor
      // bb: ldc2_w 7757410171744768
      // be: invokedynamic k (Ljava/lang/Object;IJ)Lme/mioclient/m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: getstatic me/mioclient/m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$j91WW6Ae3426cxosDRtWTOUMUdf2CZGudb7WfBG7KYCBXIAxUBoWQngeDKQrZfVCmHHMZlabUCzZp8nQCdbzcmLDaOk6SyTaF Lme/mioclient/m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
      // c6: if_acmpne e4
      // c9: goto d0
      // cc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cf: athrow
      // d0: aload 0
      // d1: aload 2
      // d2: checkcast me/mioclient/mixin/m$$ib2tfkMQCI0JJ7WxMKaNF7vnVldsBXwdZmF6K0wQtu1cCqvH8DdqkDvF6Vj0Y6A4ewvEjeDEveQDYlElGuKRTiK87fDgppJp7
      // d5: invokeinterface me/mioclient/mixin/m$$ib2tfkMQCI0JJ7WxMKaNF7vnVldsBXwdZmF6K0wQtu1cCqvH8DdqkDvF6Vj0Y6A4ewvEjeDEveQDYlElGuKRTiK87fDgppJp7.getEntityId ()I 1
      // da: putfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR I
      // dd: goto e4
      // e0: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // e3: athrow
      // e4: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(MerchantScreenHandler param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 31327
      // 004: ldc2_w 7914368384288267591
      // 007: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 00a: bipush 5
      // 00b: iushr
      // 00c: sipush 21230
      // 00f: ldc2_w 2120322473493312940
      // 012: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 015: sipush 21549
      // 018: ldc2_w 6776863453763777347
      // 01b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 01e: ishl
      // 01f: ior
      // 020: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 023: sipush 30488
      // 026: ldc2_w 6340687381433520193
      // 029: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 02c: ishl
      // 02d: ixor
      // 02e: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 031: sipush 2241
      // 034: ldc2_w 1742633481529585605
      // 037: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 03a: iand
      // 03b: isub
      // 03c: sipush 10755
      // 03f: ldc2_w 5294466464192351493
      // 042: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 045: iushr
      // 046: sipush 21230
      // 049: ldc2_w 2120322473493312940
      // 04c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 04f: bipush 5
      // 050: iushr
      // 051: sipush 21230
      // 054: ldc2_w 2120322473493312940
      // 057: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 05a: sipush 17933
      // 05d: ldc2_w 2167135487797141827
      // 060: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 063: ishl
      // 064: ior
      // 065: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 068: sipush 30488
      // 06b: ldc2_w 6340687381433520193
      // 06e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 071: ishl
      // 072: ixor
      // 073: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 076: sipush 2241
      // 079: ldc2_w 1742633481529585605
      // 07c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 07f: iand
      // 080: isub
      // 081: sipush 26664
      // 084: ldc2_w 2690969334956265253
      // 087: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 08a: ishl
      // 08b: ior
      // 08c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08f: sipush 23802
      // 092: ldc2_w 6593329499990539242
      // 095: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 098: iushr
      // 099: ixor
      // 09a: ldc2_w 6289703824693836
      // 09d: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/entity/passive/MerchantEntity; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: astore 2
      // 0a3: aload 2
      // 0a4: ifnonnull 0ac
      // 0a7: return
      // 0a8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$U9F0LVhXwvB7kC67uXJx0uMJdGIKQ6XPO5f1xOBxEldYr72QpTg5gsvtooVLLxPhPzQF3oLCEWMwTeqvdDhH522GSjnS8bwbn Lme/mioclient/m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi;
      // 0b0: aload 2
      // 0b1: ldc2_w 5144215887010918
      // 0b4: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: sipush 14359
      // 0bc: ldc2_w 6741735840192618341
      // 0bf: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0c2: sipush 23802
      // 0c5: ldc2_w 6593329499990539242
      // 0c8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0cb: iushr
      // 0cc: sipush 2241
      // 0cf: ldc2_w 1742633481529585605
      // 0d2: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0d5: iand
      // 0d6: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d9: sipush 23802
      // 0dc: ldc2_w 6593329499990539242
      // 0df: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0e2: iushr
      // 0e3: sipush 2241
      // 0e6: ldc2_w 1742633481529585605
      // 0e9: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0ec: iand
      // 0ed: ixor
      // 0ee: sipush 23802
      // 0f1: ldc2_w 6593329499990539242
      // 0f4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0f7: ishl
      // 0f8: sipush 10684
      // 0fb: ldc2_w 2024679695438958313
      // 0fe: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 101: sipush 2241
      // 104: ldc2_w 1742633481529585605
      // 107: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 10a: iand
      // 10b: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10e: sipush 2241
      // 111: ldc2_w 1742633481529585605
      // 114: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 117: iand
      // 118: isub
      // 119: sipush 2241
      // 11c: ldc2_w 1742633481529585605
      // 11f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 122: iand
      // 123: ior
      // 124: ldc2_w 4839605768150691
      // 127: invokedynamic H (Ljava/lang/Object;IIJ)Ljava/util/List; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: astore 3
      // 12d: aload 3
      // 12e: ifnull 144
      // 131: aload 3
      // 132: ldc2_w 9118881643469131
      // 135: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ifeq 149
      // 13d: goto 144
      // 140: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 143: athrow
      // 144: return
      // 145: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 148: athrow
      // 149: new java/util/HashMap
      // 14c: dup
      // 14d: invokespecial java/util/HashMap.<init> ()V
      // 150: astore 4
      // 152: bipush 0
      // 153: istore 5
      // 155: aload 1
      // 156: ldc2_w 8128871862171936
      // 159: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/village/TradeOfferList; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w 6970974211582850
      // 161: invokedynamic H (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: astore 6
      // 168: aload 6
      // 16a: ldc2_w 8033023137883225
      // 16d: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ifeq 1a9
      // 175: aload 6
      // 177: ldc2_w 5931662763958486
      // 17a: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: checkcast net/minecraft/village/TradeOffer
      // 182: astore 7
      // 184: aload 4
      // 186: aload 7
      // 188: ldc2_w 8255456292908617
      // 18b: invokedynamic k (Ljava/lang/Object;J)Lme/mioclient/m$$HAOsLBln67ivaO05OnnNGcKBhsRJUSgJDKvKWsdSjDfYhVLWwp217mEcD1XbMfZvXQ0OHszvhVyEuQzElIpaUNNUIup75goW4; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: iload 5
      // 192: ldc2_w 7229469233985154
      // 195: invokedynamic k (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w 6729971818190588
      // 19d: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: pop
      // 1a3: iinc 5 1
      // 1a6: goto 168
      // 1a9: aload 3
      // 1aa: ldc2_w 5605337436371852
      // 1ad: invokedynamic H (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: astore 6
      // 1b4: aload 6
      // 1b6: ldc2_w 8033023137883225
      // 1b9: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ifeq 577
      // 1c1: aload 6
      // 1c3: ldc2_w 5931662763958486
      // 1c6: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: checkcast me/mioclient/m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ
      // 1ce: astore 7
      // 1d0: aload 7
      // 1d2: getstatic me/mioclient/m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ.m$$IwUgYvRrMhK0PcPec2hJUbwWdJ7WH9gkZ2ndrv6MocPUATHMEbg7115jV4SpSBSrA3B4sMx3KKGylyWbW3bTLJfUO2ewl4XRE Lme/mioclient/m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ;
      // 1d5: if_acmpne 1df
      // 1d8: goto 1b4
      // 1db: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1de: athrow
      // 1df: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml Lme/mioclient/m$$Icx6nYaoUrcMrzryvpZP4JR0S378LAUDNSCUx1RQK8rOhih9nptUdmOrBaShTIY6RTICpDpBYAv6ptDzG8iNHWvdNNBS5QUJ4;
      // 1e2: aload 7
      // 1e4: sipush 23376
      // 1e7: ldc2_w 3852964232309029891
      // 1ea: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1ed: bipush 5
      // 1ee: iushr
      // 1ef: sipush 19224
      // 1f2: ldc2_w 3072850351023107188
      // 1f5: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1f8: sipush 17933
      // 1fb: ldc2_w 2167135487797141827
      // 1fe: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 201: ishl
      // 202: ior
      // 203: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 206: sipush 30488
      // 209: ldc2_w 6340687381433520193
      // 20c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 20f: ishl
      // 210: ixor
      // 211: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 214: sipush 2241
      // 217: ldc2_w 1742633481529585605
      // 21a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 21d: iand
      // 21e: isub
      // 21f: sipush 10755
      // 222: ldc2_w 5294466464192351493
      // 225: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 228: iushr
      // 229: sipush 19224
      // 22c: ldc2_w 3072850351023107188
      // 22f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 232: bipush 5
      // 233: iushr
      // 234: sipush 19224
      // 237: ldc2_w 3072850351023107188
      // 23a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 23d: sipush 17933
      // 240: ldc2_w 2167135487797141827
      // 243: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 246: ishl
      // 247: ior
      // 248: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24b: sipush 30488
      // 24e: ldc2_w 6340687381433520193
      // 251: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 254: ishl
      // 255: ixor
      // 256: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 259: sipush 2241
      // 25c: ldc2_w 1742633481529585605
      // 25f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 262: iand
      // 263: isub
      // 264: sipush 26664
      // 267: ldc2_w 2690969334956265253
      // 26a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 26d: ishl
      // 26e: ior
      // 26f: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 272: sipush 23802
      // 275: ldc2_w 6593329499990539242
      // 278: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 27b: iushr
      // 27c: ixor
      // 27d: ldc2_w 6766868062363720
      // 280: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ifeq 1b4
      // 288: aload 0
      // 289: aload 7
      // 28b: sipush 27228
      // 28e: ldc2_w 5565713966334196710
      // 291: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 294: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 297: sipush 23802
      // 29a: ldc2_w 6593329499990539242
      // 29d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2a0: iushr
      // 2a1: sipush 2241
      // 2a4: ldc2_w 1742633481529585605
      // 2a7: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2aa: iand
      // 2ab: i2l
      // 2ac: lsub
      // 2ad: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b0: sipush 2241
      // 2b3: ldc2_w 1742633481529585605
      // 2b6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2b9: iand
      // 2ba: i2l
      // 2bb: lsub
      // 2bc: l2i
      // 2bd: sipush 2241
      // 2c0: ldc2_w 1742633481529585605
      // 2c3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2c6: iand
      // 2c7: sipush 23802
      // 2ca: ldc2_w 6593329499990539242
      // 2cd: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2d0: ishl
      // 2d1: sipush 130
      // 2d4: ldc2_w 6260518973952414007
      // 2d7: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 2da: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2dd: sipush 23802
      // 2e0: ldc2_w 6593329499990539242
      // 2e3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2e6: iushr
      // 2e7: sipush 2241
      // 2ea: ldc2_w 1742633481529585605
      // 2ed: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2f0: iand
      // 2f1: i2l
      // 2f2: lsub
      // 2f3: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f6: sipush 2241
      // 2f9: ldc2_w 1742633481529585605
      // 2fc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2ff: iand
      // 300: i2l
      // 301: ladd
      // 302: l2i
      // 303: sipush 2241
      // 306: ldc2_w 1742633481529585605
      // 309: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 30c: iand
      // 30d: ior
      // 30e: ldc2_w 8330709793452798
      // 311: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ifne 320
      // 319: goto 1b4
      // 31c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 31f: athrow
      // 320: aload 4
      // 322: aload 7
      // 324: sipush 13618
      // 327: ldc2_w 8248974001044181573
      // 32a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 32d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 330: sipush 2241
      // 333: ldc2_w 1742633481529585605
      // 336: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 339: iand
      // 33a: isub
      // 33b: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 33e: sipush 23802
      // 341: ldc2_w 6593329499990539242
      // 344: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 347: iushr
      // 348: sipush 2241
      // 34b: ldc2_w 1742633481529585605
      // 34e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 351: iand
      // 352: iadd
      // 353: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 356: ixor
      // 357: ldc2_w 9269968193346567
      // 35a: invokedynamic k (Ljava/lang/Object;IJ)Lme/mioclient/m$$HAOsLBln67ivaO05OnnNGcKBhsRJUSgJDKvKWsdSjDfYhVLWwp217mEcD1XbMfZvXQ0OHszvhVyEuQzElIpaUNNUIup75goW4; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: ldc2_w 7349012198868891
      // 362: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: checkcast java/lang/Integer
      // 36a: ldc2_w 6857422582095718
      // 36d: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: istore 8
      // 374: aload 0
      // 375: iload 8
      // 377: sipush 19145
      // 37a: ldc2_w 2033300924426366372
      // 37d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 380: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 383: bipush 2
      // 384: ishl
      // 385: ixor
      // 386: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 389: bipush 1
      // 38a: iushr
      // 38b: ixor
      // 38c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 38f: bipush 1
      // 390: ishl
      // 391: ixor
      // 392: ldc2_w 4691026633992487
      // 395: invokedynamic H (Ljava/lang/Object;IIJ)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: aload 1
      // 39b: sipush 28967
      // 39e: ldc2_w 4637589540193310268
      // 3a1: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3a4: sipush 30976
      // 3a7: ldc2_w 6674853207480442393
      // 3aa: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3ad: iushr
      // 3ae: sipush 10163
      // 3b1: ldc2_w 7639812834022047981
      // 3b4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3b7: iand
      // 3b8: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3bb: sipush 10163
      // 3be: ldc2_w 7639812834022047981
      // 3c1: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3c4: iand
      // 3c5: ixor
      // 3c6: sipush 30976
      // 3c9: ldc2_w 6674853207480442393
      // 3cc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3cf: ishl
      // 3d0: sipush 5432
      // 3d3: ldc2_w 8795101101074346623
      // 3d6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3d9: sipush 23802
      // 3dc: ldc2_w 6593329499990539242
      // 3df: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3e2: iushr
      // 3e3: sipush 10163
      // 3e6: ldc2_w 7639812834022047981
      // 3e9: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3ec: iand
      // 3ed: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3f0: sipush 20723
      // 3f3: ldc2_w 2853515853835286500
      // 3f6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3f9: iushr
      // 3fa: sipush 10163
      // 3fd: ldc2_w 7639812834022047981
      // 400: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 403: iand
      // 404: ixor
      // 405: sipush 23802
      // 408: ldc2_w 6593329499990539242
      // 40b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 40e: ishl
      // 40f: ior
      // 410: sipush 5432
      // 413: ldc2_w 8795101101074346623
      // 416: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 419: sipush 20723
      // 41c: ldc2_w 2853515853835286500
      // 41f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 422: iushr
      // 423: sipush 10163
      // 426: ldc2_w 7639812834022047981
      // 429: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 42c: iand
      // 42d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 430: sipush 23802
      // 433: ldc2_w 6593329499990539242
      // 436: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 439: iushr
      // 43a: sipush 10163
      // 43d: ldc2_w 7639812834022047981
      // 440: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 443: iand
      // 444: ixor
      // 445: sipush 20723
      // 448: ldc2_w 2853515853835286500
      // 44b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 44e: ishl
      // 44f: ior
      // 450: sipush 5432
      // 453: ldc2_w 8795101101074346623
      // 456: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 459: sipush 10163
      // 45c: ldc2_w 7639812834022047981
      // 45f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 462: iand
      // 463: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 466: sipush 30976
      // 469: ldc2_w 6674853207480442393
      // 46c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 46f: iushr
      // 470: sipush 10163
      // 473: ldc2_w 7639812834022047981
      // 476: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 479: iand
      // 47a: ixor
      // 47b: ior
      // 47c: ldc2_w 8608361819461415
      // 47f: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: ldc2_w 7545090070666990
      // 487: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: aload 7
      // 48e: sipush 5692
      // 491: ldc2_w 6876028254274733956
      // 494: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 497: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 49a: sipush 2241
      // 49d: ldc2_w 1742633481529585605
      // 4a0: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4a3: iand
      // 4a4: i2l
      // 4a5: lsub
      // 4a6: l2i
      // 4a7: sipush 2241
      // 4aa: ldc2_w 1742633481529585605
      // 4ad: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4b0: iand
      // 4b1: sipush 23802
      // 4b4: ldc2_w 6593329499990539242
      // 4b7: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4ba: ishl
      // 4bb: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4be: sipush 23802
      // 4c1: ldc2_w 6593329499990539242
      // 4c4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4c7: iushr
      // 4c8: sipush 2241
      // 4cb: ldc2_w 1742633481529585605
      // 4ce: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4d1: iand
      // 4d2: i2l
      // 4d3: sipush 8214
      // 4d6: ldc2_w 4803763089915900327
      // 4d9: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 4dc: lsub
      // 4dd: l2i
      // 4de: sipush 2241
      // 4e1: ldc2_w 1742633481529585605
      // 4e4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 4e7: iand
      // 4e8: ior
      // 4e9: ldc2_w 4892134644053740
      // 4ec: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: ldc2_w 5985472660592898
      // 4f4: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: ifeq 52b
      // 4fc: aload 0
      // 4fd: aload 1
      // 4fe: getfield net/minecraft/screen/MerchantScreenHandler.field_7763 I
      // 501: sipush 25115
      // 504: ldc2_w 2041646963692406118
      // 507: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 50a: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 50d: bipush 2
      // 50e: ishl
      // 50f: ixor
      // 510: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 513: bipush 1
      // 514: iushr
      // 515: ixor
      // 516: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 519: bipush 1
      // 51a: ishl
      // 51b: ixor
      // 51c: ldc2_w 7997347950294308
      // 51f: invokedynamic H (Ljava/lang/Object;IIJ)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 524: goto 52b
      // 527: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 52a: athrow
      // 52b: aload 0
      // 52c: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$BE2nXEkDFVs7Isg8vjgO1Gyc2HWzuqAVJ8DCORDuU1HEXsAFh6pkc0cL1weqWSkCDu2SyyqlzTxA42IF6ItEx7yVpNeUFXZuH Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 52f: sipush 10577
      // 532: ldc2_w 19048507223625225
      // 535: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 538: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 53b: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 53e: bipush 1
      // 53f: ishl
      // 540: ixor
      // 541: ixor
      // 542: bipush 3
      // 543: iushr
      // 544: sipush 29387
      // 547: ldc2_w 4526585391726269910
      // 54a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 54d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 550: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 553: bipush 1
      // 554: ishl
      // 555: ixor
      // 556: ixor
      // 557: sipush 26200
      // 55a: ldc2_w 4633136678133891343
      // 55d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 560: ishl
      // 561: ior
      // 562: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 565: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 568: bipush 1
      // 569: iushr
      // 56a: ixor
      // 56b: ixor
      // 56c: ldc2_w 6910153839689778
      // 56f: invokedynamic H (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 574: goto 577
      // 577: aload 4
      // 579: ldc2_w 7528165683709451
      // 57c: invokedynamic H (Ljava/lang/Object;J)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: return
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
      // 000: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 009: instanceof net/minecraft/screen/MerchantScreenHandler
      // 00c: ifne 014
      // 00f: return
      // 010: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 013: athrow
      // 014: aload 0
      // 015: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$ATyaj8esiDoQOISBeI8xUODMBPPA9ixIAik5SdAL2lDxKT9XP7YpZRO1VpTf2Ty73Ro6Vn03nIseNPeh9tc5aqjqxi2GumFkD Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 018: sipush 8970
      // 01b: ldc2_w 1040419210014159550
      // 01e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 021: sipush 24029
      // 024: ldc2_w 3476553478086212316
      // 027: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 02a: sipush 2677
      // 02d: ldc2_w 1037057129558338855
      // 030: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 033: iushr
      // 034: sipush 19622
      // 037: ldc2_w 6894543853741452239
      // 03a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 03d: iand
      // 03e: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 041: sipush 10163
      // 044: ldc2_w 7639812834022047981
      // 047: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 04a: iand
      // 04b: ixor
      // 04c: sipush 30976
      // 04f: ldc2_w 6674853207480442393
      // 052: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 055: ishl
      // 056: sipush 7418
      // 059: ldc2_w 4862719674402569209
      // 05c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 05f: sipush 8901
      // 062: ldc2_w 8827327198280861075
      // 065: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 068: iushr
      // 069: sipush 10163
      // 06c: ldc2_w 7639812834022047981
      // 06f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 072: iand
      // 073: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 076: sipush 19286
      // 079: ldc2_w 8758709912080329739
      // 07c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 07f: iushr
      // 080: sipush 10163
      // 083: ldc2_w 7639812834022047981
      // 086: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 089: iand
      // 08a: ixor
      // 08b: sipush 23802
      // 08e: ldc2_w 6593329499990539242
      // 091: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 094: ishl
      // 095: ior
      // 096: sipush 7418
      // 099: ldc2_w 4862719674402569209
      // 09c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 09f: sipush 20723
      // 0a2: ldc2_w 2853515853835286500
      // 0a5: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0a8: iushr
      // 0a9: sipush 10163
      // 0ac: ldc2_w 7639812834022047981
      // 0af: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0b2: iand
      // 0b3: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b6: sipush 23802
      // 0b9: ldc2_w 6593329499990539242
      // 0bc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0bf: iushr
      // 0c0: sipush 10163
      // 0c3: ldc2_w 7639812834022047981
      // 0c6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0c9: iand
      // 0ca: ixor
      // 0cb: sipush 20723
      // 0ce: ldc2_w 2853515853835286500
      // 0d1: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0d4: ishl
      // 0d5: ior
      // 0d6: sipush 7418
      // 0d9: ldc2_w 4862719674402569209
      // 0dc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0df: sipush 10163
      // 0e2: ldc2_w 7639812834022047981
      // 0e5: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0e8: iand
      // 0e9: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ec: sipush 30976
      // 0ef: ldc2_w 6674853207480442393
      // 0f2: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0f5: iushr
      // 0f6: sipush 10163
      // 0f9: ldc2_w 7639812834022047981
      // 0fc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0ff: iand
      // 100: ixor
      // 101: ior
      // 102: ldc2_w 9040518049540982
      // 105: invokedynamic H (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ifeq 162
      // 10d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 110: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 113: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 116: astore 3
      // 117: aload 3
      // 118: instanceof net/minecraft/screen/MerchantScreenHandler
      // 11b: ifeq 162
      // 11e: aload 3
      // 11f: checkcast net/minecraft/screen/MerchantScreenHandler
      // 122: astore 2
      // 123: aload 0
      // 124: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR I
      // 127: bipush -1
      // 128: if_icmpeq 162
      // 12b: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 12e: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 131: aload 0
      // 132: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR I
      // 135: ldc2_w 5314424618215218
      // 138: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: astore 3
      // 13e: aload 3
      // 13f: instanceof net/minecraft/entity/passive/MerchantEntity
      // 142: ifeq 162
      // 145: aload 3
      // 146: checkcast net/minecraft/entity/passive/MerchantEntity
      // 149: astore 4
      // 14b: aload 0
      // 14c: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$U9F0LVhXwvB7kC67uXJx0uMJdGIKQ6XPO5f1xOBxEldYr72QpTg5gsvtooVLLxPhPzQF3oLCEWMwTeqvdDhH522GSjnS8bwbn Lme/mioclient/m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi;
      // 14f: aload 4
      // 151: aload 2
      // 152: ldc2_w 8128871862171936
      // 155: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/village/TradeOfferList; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w 7145588009153110
      // 15d: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 0
      // 163: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$BE2nXEkDFVs7Isg8vjgO1Gyc2HWzuqAVJ8DCORDuU1HEXsAFh6pkc0cL1weqWSkCDu2SyyqlzTxA42IF6ItEx7yVpNeUFXZuH Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 166: aload 0
      // 167: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$DC7vEQZ9eUwPKQyDDqlM7Hl6d2ZLwDEZimphE8tFfeeo7QwTwMczoRkcAXcAf7lJGvUuPqQLmVOTrXtBqpcY3hcrbjRX3FfxA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 16a: ldc2_w 8879901518093122
      // 16d: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: checkcast java/lang/Integer
      // 175: ldc2_w 6857422582095718
      // 178: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: i2l
      // 17e: sipush 3959
      // 181: ldc2_w 5755094339865634851
      // 184: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 187: sipush 9177
      // 18a: ldc2_w 3405700566527919266
      // 18d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 190: sipush 27021
      // 193: ldc2_w 4130978582155923198
      // 196: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 199: iand
      // 19a: iushr
      // 19b: sipush 2982
      // 19e: ldc2_w 7919498136001408205
      // 1a1: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1a4: sipush 11658
      // 1a7: ldc2_w 6025957753218321098
      // 1aa: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1ad: sipush 4744
      // 1b0: ldc2_w 6528551994186233243
      // 1b3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1b6: sipush 30488
      // 1b9: ldc2_w 6340687381433520193
      // 1bc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1bf: iand
      // 1c0: isub
      // 1c1: ishl
      // 1c2: ior
      // 1c3: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c6: ixor
      // 1c7: ldc2_w 9416935843189991
      // 1ca: invokedynamic H (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ifne 1d7
      // 1d2: return
      // 1d3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d6: athrow
      // 1d7: aload 0
      // 1d8: bipush 1
      // 1d9: putfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$64LJGRF8UyGBcXXP1BDzLHmsISXHfbsPMW4GxwmCm6fVwr06yvWUhVbstUtyURBeu2y8eR5cLDlmGsn0zoELMuQn1sc54uMke Z
      // 1dc: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1df: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1e2: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 1e5: checkcast net/minecraft/screen/MerchantScreenHandler
      // 1e8: astore 2
      // 1e9: bipush 0
      // 1ea: istore 3
      // 1eb: iload 3
      // 1ec: aload 0
      // 1ed: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$MVWxDNMPOj6b3J6RdI5lPZXTuginLwDWoFgmltxs8XjgD7ZfbfoMfQMjnkJimnOkPsSskJHIVpNfyiP0xhmWRrgvF27EVE30t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1f0: ldc2_w 8879901518093122
      // 1f3: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: checkcast java/lang/Integer
      // 1fb: ldc2_w 6857422582095718
      // 1fe: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: if_icmpge 21a
      // 206: aload 0
      // 207: aload 2
      // 208: ldc2_w 8801092825844255
      // 20b: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: iinc 3 1
      // 213: goto 1eb
      // 216: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 219: athrow
      // 21a: aload 0
      // 21b: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$wBYoLQal2OyoN7IGgKoxhrQwt1ajlLdTODmpPq9lEgkMbXNWIoOD3tD2BIIa98OV6csxXG4DoEbQSyFUHpdIA6fBchBlw9feW Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 21e: aload 0
      // 21f: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$DC7vEQZ9eUwPKQyDDqlM7Hl6d2ZLwDEZimphE8tFfeeo7QwTwMczoRkcAXcAf7lJGvUuPqQLmVOTrXtBqpcY3hcrbjRX3FfxA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 222: ldc2_w 8879901518093122
      // 225: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: checkcast java/lang/Integer
      // 22d: ldc2_w 6857422582095718
      // 230: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: sipush 13645
      // 238: ldc2_w 818326201957765639
      // 23b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 23e: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 241: sipush 2212
      // 244: ldc2_w 6380907235006869492
      // 247: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 24a: iand
      // 24b: isub
      // 24c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24f: sipush 23802
      // 252: ldc2_w 6593329499990539242
      // 255: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 258: iushr
      // 259: sipush 2241
      // 25c: ldc2_w 1742633481529585605
      // 25f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 262: iand
      // 263: iadd
      // 264: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 267: ixor
      // 268: iadd
      // 269: i2l
      // 26a: sipush 2982
      // 26d: ldc2_w 7919498136001408205
      // 270: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 273: sipush 4744
      // 276: ldc2_w 6528551994186233243
      // 279: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 27c: sipush 30488
      // 27f: ldc2_w 6340687381433520193
      // 282: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 285: iand
      // 286: iushr
      // 287: sipush 2982
      // 28a: ldc2_w 7919498136001408205
      // 28d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 290: sipush 23072
      // 293: ldc2_w 268841792834092392
      // 296: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 299: sipush 4744
      // 29c: ldc2_w 6528551994186233243
      // 29f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2a2: sipush 30488
      // 2a5: ldc2_w 6340687381433520193
      // 2a8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2ab: iand
      // 2ac: isub
      // 2ad: ishl
      // 2ae: ior
      // 2af: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b2: ixor
      // 2b3: ldc2_w 9416935843189991
      // 2b6: invokedynamic H (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: ifeq 2f4
      // 2be: aload 0
      // 2bf: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$gy1TziCnvBdsoFV1rxhp7ArujTmUcvO4hrBfYESTHUdzbgg981Xtb4ckanEW4xkXGDV4dCkFK43O4cKw2DVC9scXx4eyHDwHi Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2c2: ldc2_w 8879901518093122
      // 2c5: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: checkcast java/lang/Boolean
      // 2cd: ldc2_w 9156817269900806
      // 2d0: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: ifeq 2f4
      // 2d8: goto 2df
      // 2db: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2de: athrow
      // 2df: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2e2: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 2e5: ldc2_w 5705853330664639
      // 2e8: invokedynamic H (Ljava/lang/Object;J)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: goto 2f4
      // 2f0: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2f3: athrow
      // 2f4: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe var1
   ) {
      try {
         if (f<"H">(
            this,
            f<"H">(var1, 4998753917497634L),
            b(15191, 1073341065917848602L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(2241, 1742633481529585605L)
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> b(23802, 6593329499990539242L)
                        & b(2241, 1742633481529585605L)
                  )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            7614689029850928L
         )) {
            f<"H">(
               this.m$$wBYoLQal2OyoN7IGgKoxhrQwt1ajlLdTODmpPq9lEgkMbXNWIoOD3tD2BIIa98OV6csxXG4DoEbQSyFUHpdIA6fBchBlw9feW,
               (
                        b(21909, 6876376480567374578L) >>> b(23802, 6593329499990539242L) & b(2241, 1742633481529585605L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> b(23802, 6593329499990539242L)
                              & b(2241, 1742633481529585605L)
                     )
                     << b(23802, 6593329499990539242L)
                  | (b(20355, 4348595163127883926L) & b(2241, 1742633481529585605L))
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(2241, 1742633481529585605L)
                        )
                     & b(2241, 1742633481529585605L),
               6910153839689778L
            );
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      m$$jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      if (f<"H">(var1, 8575100277078560L) instanceof SetTradeOffersS2CPacket var2) {
         f<"H">(
            this.m$$U9F0LVhXwvB7kC67uXJx0uMJdGIKQ6XPO5f1xOBxEldYr72QpTg5gsvtooVLLxPhPzQF3oLCEWMwTeqvdDhH522GSjnS8bwbn,
            f<"H">(
               this,
               (
                        ~(
                                 (
                                       b(1996, 2656298183884136581L) >>> b(23802, 6593329499990539242L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(2241, 1742633481529585605L)
                                    )
                                    & b(2241, 1742633481529585605L)
                              )
                              + 1
                           & b(2241, 1742633481529585605L)
                     )
                     << b(23802, 6593329499990539242L)
                  | (
                        b(11690, 3664462318206307062L) & b(2241, 1742633481529585605L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> b(23802, 6593329499990539242L)
                              & b(2241, 1742633481529585605L)
                     )
                     & b(2241, 1742633481529585605L),
               6289703824693836L
            ),
            f<"H">(var2, 9317190815799440L),
            7145588009153110L
         );
         f<"H">(
            this.m$$wBYoLQal2OyoN7IGgKoxhrQwt1ajlLdTODmpPq9lEgkMbXNWIoOD3tD2BIIa98OV6csxXG4DoEbQSyFUHpdIA6fBchBlw9feW,
            (
                     b(27624, 3145450444571610253L) >>> b(30976, 6674853207480442393L) & b(10163, 7639812834022047981L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & b(10163, 7639812834022047981L)
                  )
                  << b(30976, 6674853207480442393L)
               | (
                     b(512, 1721282716391073026L) >>> b(23802, 6593329499990539242L) & b(10163, 7639812834022047981L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(20723, 2853515853835286500L)
                           & b(10163, 7639812834022047981L)
                  )
                  << b(23802, 6593329499990539242L)
               | (
                     b(512, 1721282716391073026L) >>> b(20723, 2853515853835286500L) & b(10163, 7639812834022047981L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(23802, 6593329499990539242L)
                           & b(10163, 7639812834022047981L)
                  )
                  << b(20723, 2853515853835286500L)
               | b(512, 1721282716391073026L) & b(10163, 7639812834022047981L)
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(30976, 6674853207480442393L)
                     & b(10163, 7639812834022047981L),
            6910153839689778L
         );
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$nusFaMFfrBI2laQceSWNaZZ0DDOnPc0XUDa35yQPrQnMSvUVjfzPxVboDM91UHJ7zF36dR5WvtGLs8uIXDeGUIhkMOMnYhZMD Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 004: ldc2_w 8879901518093122
      // 007: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: checkcast java/lang/Boolean
      // 00f: ldc2_w 9156817269900806
      // 012: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: ifne 01f
      // 01a: return
      // 01b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01e: athrow
      // 01f: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 022: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 025: ifnull 02d
      // 028: return
      // 029: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02c: athrow
      // 02d: aload 0
      // 02e: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$64LJGRF8UyGBcXXP1BDzLHmsISXHfbsPMW4GxwmCm6fVwr06yvWUhVbstUtyURBeu2y8eR5cLDlmGsn0zoELMuQn1sc54uMke Z
      // 031: ifeq 0e3
      // 034: aload 0
      // 035: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$83R3E6EodN5c6b4hCtNIGiNPRcYJ2tHTWmO06h5wZc1wbB6eWC8MD5QbIPLEVtGdikOg6NpYK1vlhSgA7CLcPnbGgVGfIVYpD Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 038: sipush 5711
      // 03b: ldc2_w 3626236335379804467
      // 03e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 041: sipush 30488
      // 044: ldc2_w 6340687381433520193
      // 047: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 04a: iushr
      // 04b: sipush 10784
      // 04e: ldc2_w 7389645127536397656
      // 051: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 054: sipush 20465
      // 057: ldc2_w 4224951234995136693
      // 05a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 05d: ishl
      // 05e: ior
      // 05f: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 062: bipush 3
      // 063: ishl
      // 064: ixor
      // 065: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 068: sipush 2241
      // 06b: ldc2_w 1742633481529585605
      // 06e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 071: iand
      // 072: isub
      // 073: sipush 18633
      // 076: ldc2_w 1496788842914787215
      // 079: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 07c: iushr
      // 07d: sipush 10784
      // 080: ldc2_w 7389645127536397656
      // 083: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 086: sipush 30488
      // 089: ldc2_w 6340687381433520193
      // 08c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 08f: iushr
      // 090: sipush 10784
      // 093: ldc2_w 7389645127536397656
      // 096: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 099: sipush 20465
      // 09c: ldc2_w 4224951234995136693
      // 09f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0a2: ishl
      // 0a3: ior
      // 0a4: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a7: bipush 3
      // 0a8: ishl
      // 0a9: ixor
      // 0aa: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ad: sipush 2241
      // 0b0: ldc2_w 1742633481529585605
      // 0b3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0b6: iand
      // 0b7: isub
      // 0b8: sipush 7264
      // 0bb: ldc2_w 8451990685116758806
      // 0be: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0c1: ishl
      // 0c2: ior
      // 0c3: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c6: sipush 20723
      // 0c9: ldc2_w 2853515853835286500
      // 0cc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0cf: iushr
      // 0d0: ixor
      // 0d1: ldc2_w 6910153839689778
      // 0d4: invokedynamic H (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 0
      // 0da: bipush 0
      // 0db: putfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$64LJGRF8UyGBcXXP1BDzLHmsISXHfbsPMW4GxwmCm6fVwr06yvWUhVbstUtyURBeu2y8eR5cLDlmGsn0zoELMuQn1sc54uMke Z
      // 0de: return
      // 0df: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0e2: athrow
      // 0e3: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0e6: getfield net/minecraft/client/MinecraftClient.field_1773 Lnet/minecraft/client/render/GameRenderer;
      // 0e9: ldc2_w 7391871250723530
      // 0ec: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/client/render/Camera; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 4412055733883960
      // 0f4: invokedynamic H (Ljava/lang/Object;J)F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: fstore 2
      // 0fa: sipush 13499
      // 0fd: aconst_null
      // 0fe: astore 3
      // 0ff: ldc2_w 53802883268994306
      // 102: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 105: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 108: sipush 2241
      // 10b: ldc2_w 1742633481529585605
      // 10e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 111: iand
      // 112: i2l
      // 113: lsub
      // 114: l2i
      // 115: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 118: sipush 23802
      // 11b: ldc2_w 6593329499990539242
      // 11e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 121: iushr
      // 122: sipush 2241
      // 125: ldc2_w 1742633481529585605
      // 128: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 12b: iand
      // 12c: sipush 2241
      // 12f: ldc2_w 1742633481529585605
      // 132: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 135: iand
      // 136: ixor
      // 137: sipush 23802
      // 13a: ldc2_w 6593329499990539242
      // 13d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 140: ishl
      // 141: sipush 7761
      // 144: ldc2_w 8904891173251272679
      // 147: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 14a: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14d: sipush 23802
      // 150: ldc2_w 6593329499990539242
      // 153: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 156: iushr
      // 157: sipush 2241
      // 15a: ldc2_w 1742633481529585605
      // 15d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 160: iand
      // 161: i2l
      // 162: lsub
      // 163: l2i
      // 164: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 167: sipush 2241
      // 16a: ldc2_w 1742633481529585605
      // 16d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 170: iand
      // 171: sipush 2241
      // 174: ldc2_w 1742633481529585605
      // 177: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 17a: iand
      // 17b: ixor
      // 17c: ior
      // 17d: ldc2_w 6119610461450973
      // 180: invokedynamic k (IJ)F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: fstore 4
      // 187: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 18a: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 18d: ldc2_w 6570255652173276
      // 190: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w 6528083280808306
      // 198: invokedynamic H (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: astore 5
      // 19f: aload 5
      // 1a1: ldc2_w 8033023137883225
      // 1a4: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifeq 27b
      // 1ac: aload 5
      // 1ae: ldc2_w 5931662763958486
      // 1b1: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: checkcast net/minecraft/entity/Entity
      // 1b9: astore 6
      // 1bb: aload 6
      // 1bd: instanceof net/minecraft/entity/passive/VillagerEntity
      // 1c0: ifeq 278
      // 1c3: aload 6
      // 1c5: ldc2_w 6262460167876078
      // 1c8: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1d0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1d3: ldc2_w 6446633371481179
      // 1d6: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 0
      // 1dc: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$v42rGuzszD6VupjJyp2fDaC5pDPaen6vqubeRpb7bYpPlj1WABihhz3HkEPbvOTxBNGijTYw7LmKeVGE4uPBuCELarfIcpfNX Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1df: ldc2_w 8879901518093122
      // 1e2: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: checkcast java/lang/Float
      // 1ea: ldc2_w 5243756987399820
      // 1ed: invokedynamic H (Ljava/lang/Object;J)F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: f2d
      // 1f3: ldc2_w 8687207846284613
      // 1f6: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;DJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: ifeq 278
      // 1fe: goto 205
      // 201: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 204: athrow
      // 205: aload 6
      // 207: sipush 11103
      // 20a: ldc2_w 7098104851685854268
      // 20d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 210: sipush 4744
      // 213: ldc2_w 6528551994186233243
      // 216: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 219: sipush 30488
      // 21c: ldc2_w 6340687381433520193
      // 21f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 222: iand
      // 223: iushr
      // 224: sipush 22424
      // 227: ldc2_w 6281307542583980172
      // 22a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 22d: sipush 23072
      // 230: ldc2_w 268841792834092392
      // 233: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 236: sipush 4744
      // 239: ldc2_w 6528551994186233243
      // 23c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 23f: sipush 30488
      // 242: ldc2_w 6340687381433520193
      // 245: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 248: iand
      // 249: isub
      // 24a: ishl
      // 24b: ior
      // 24c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24f: ixor
      // 250: ldc2_w 8171678713998466
      // 253: invokedynamic k (Ljava/lang/Object;IJ)[F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: bipush 0
      // 259: faload
      // 25a: fstore 7
      // 25c: fload 7
      // 25e: fload 2
      // 25f: ldc2_w 5122563285850133
      // 262: invokedynamic k (FFJ)F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: fstore 8
      // 269: fload 8
      // 26b: fload 4
      // 26d: fcmpg
      // 26e: ifge 278
      // 271: fload 8
      // 273: fstore 4
      // 275: aload 6
      // 277: astore 3
      // 278: goto 19f
      // 27b: aload 3
      // 27c: ifnull 321
      // 27f: aload 0
      // 280: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$83R3E6EodN5c6b4hCtNIGiNPRcYJ2tHTWmO06h5wZc1wbB6eWC8MD5QbIPLEVtGdikOg6NpYK1vlhSgA7CLcPnbGgVGfIVYpD Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 283: sipush 11664
      // 286: ldc2_w 1503210509447363627
      // 289: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 28c: sipush 10686
      // 28f: ldc2_w 7800742179580082185
      // 292: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 295: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 298: sipush 23802
      // 29b: ldc2_w 6593329499990539242
      // 29e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2a1: iushr
      // 2a2: sipush 2241
      // 2a5: ldc2_w 1742633481529585605
      // 2a8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2ab: iand
      // 2ac: i2l
      // 2ad: lsub
      // 2ae: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b1: sipush 2241
      // 2b4: ldc2_w 1742633481529585605
      // 2b7: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2ba: iand
      // 2bb: i2l
      // 2bc: lsub
      // 2bd: l2i
      // 2be: sipush 2241
      // 2c1: ldc2_w 1742633481529585605
      // 2c4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2c7: iand
      // 2c8: sipush 23802
      // 2cb: ldc2_w 6593329499990539242
      // 2ce: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2d1: ishl
      // 2d2: sipush 18205
      // 2d5: ldc2_w 4701214109568931502
      // 2d8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 2db: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2de: sipush 23802
      // 2e1: ldc2_w 6593329499990539242
      // 2e4: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2e7: iushr
      // 2e8: sipush 2241
      // 2eb: ldc2_w 1742633481529585605
      // 2ee: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 2f1: iand
      // 2f2: i2l
      // 2f3: lsub
      // 2f4: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f7: sipush 2241
      // 2fa: ldc2_w 1742633481529585605
      // 2fd: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 300: iand
      // 301: i2l
      // 302: ladd
      // 303: l2i
      // 304: sipush 2241
      // 307: ldc2_w 1742633481529585605
      // 30a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 30d: iand
      // 30e: ior
      // 30f: ldc2_w 9040518049540982
      // 312: invokedynamic H (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ifne 326
      // 31a: goto 321
      // 31d: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 320: athrow
      // 321: return
      // 322: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 325: athrow
      // 326: aload 3
      // 327: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 32a: ldc2_w 5356062505672355
      // 32d: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: aload 0
      // 333: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$pP7db5LbOhm6D4Nl3ur5xWdux5fa8hh9vdxix3BLYVZoi7AoRxoHNusHpFzfsTVGnqLNoJSeg84KyWgRBZBIF6Uo3mvJa0n9y Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 336: ldc2_w 8879901518093122
      // 339: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: checkcast java/lang/Boolean
      // 341: ldc2_w 9156817269900806
      // 344: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: ifeq 430
      // 34c: aload 3
      // 34d: sipush 22487
      // 350: ldc2_w 639320634832859302
      // 353: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 356: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 359: bipush 2
      // 35a: ishl
      // 35b: ixor
      // 35c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 35f: bipush 1
      // 360: iushr
      // 361: ixor
      // 362: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 365: bipush 1
      // 366: ishl
      // 367: ixor
      // 368: ldc2_w 8171678713998466
      // 36b: invokedynamic k (Ljava/lang/Object;IJ)[F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 373: sipush 10289
      // 376: ldc2_w 1199135729847258912
      // 379: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 37c: sipush 23802
      // 37f: ldc2_w 6593329499990539242
      // 382: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 385: iushr
      // 386: sipush 2241
      // 389: ldc2_w 1742633481529585605
      // 38c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 38f: iand
      // 390: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 393: sipush 23802
      // 396: ldc2_w 6593329499990539242
      // 399: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 39c: iushr
      // 39d: sipush 2241
      // 3a0: ldc2_w 1742633481529585605
      // 3a3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3a6: iand
      // 3a7: ixor
      // 3a8: sipush 23802
      // 3ab: ldc2_w 6593329499990539242
      // 3ae: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3b1: ishl
      // 3b2: sipush 14386
      // 3b5: ldc2_w 2090553443358039840
      // 3b8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3bb: sipush 2241
      // 3be: ldc2_w 1742633481529585605
      // 3c1: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3c4: iand
      // 3c5: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3c8: sipush 2241
      // 3cb: ldc2_w 1742633481529585605
      // 3ce: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3d1: iand
      // 3d2: isub
      // 3d3: sipush 2241
      // 3d6: ldc2_w 1742633481529585605
      // 3d9: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3dc: iand
      // 3dd: ior
      // 3de: ldc2_w 4721432747732972
      // 3e1: invokedynamic H (Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: ldc2_w 8383434194917833
      // 3e9: invokedynamic k (Ljava/lang/Object;FJ)[F bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: astore 5
      // 3f0: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 3f3: aload 5
      // 3f5: sipush 11557
      // 3f8: ldc2_w 4557234988382800451
      // 3fb: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 3fe: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 401: sipush 2241
      // 404: ldc2_w 1742633481529585605
      // 407: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 40a: iand
      // 40b: isub
      // 40c: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 40f: sipush 23802
      // 412: ldc2_w 6593329499990539242
      // 415: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 418: iushr
      // 419: sipush 2241
      // 41c: ldc2_w 1742633481529585605
      // 41f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 422: iand
      // 423: iadd
      // 424: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 427: ixor
      // 428: ldc2_w 6658677610538159
      // 42b: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: return
   }

   public boolean m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ param1, int param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 3
      // 002: bipush 0
      // 003: istore 4
      // 005: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 008: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 00b: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 00e: getfield net/minecraft/screen/ScreenHandler.field_7761 Lnet/minecraft/util/collection/DefaultedList;
      // 011: ldc2_w 6347899963291603
      // 014: invokedynamic H (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: aload 5
      // 01d: ldc2_w 8033023137883225
      // 020: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ifeq 16b
      // 028: aload 5
      // 02a: ldc2_w 5931662763958486
      // 02d: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: checkcast net/minecraft/screen/slot/Slot
      // 035: astore 6
      // 037: aload 6
      // 039: ldc2_w 7545090070666990
      // 03c: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 7
      // 043: aload 1
      // 044: sipush 9653
      // 047: ldc2_w 6245393066712580826
      // 04a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 04d: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 050: bipush 2
      // 051: ishl
      // 052: ixor
      // 053: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 056: bipush -1
      // 057: ixor
      // 058: iload 2
      // 059: ior
      // 05a: isub
      // 05b: iload 2
      // 05c: bipush 1
      // 05d: iushr
      // 05e: ixor
      // 05f: ldc2_w 5465560424576766
      // 062: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 7
      // 069: ldc2_w 5909790609205451
      // 06c: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w 7697685125922348
      // 074: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifeq 089
      // 07c: iload 3
      // 07d: aload 7
      // 07f: ldc2_w 4595296407065784
      // 082: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: iadd
      // 088: istore 3
      // 089: aload 1
      // 08a: sipush 6399
      // 08d: ldc2_w 2659542486301802488
      // 090: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 093: iload 2
      // 094: bipush -1
      // 095: ixor
      // 096: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 099: iand
      // 09a: iadd
      // 09b: iload 2
      // 09c: bipush 3
      // 09d: iushr
      // 09e: ixor
      // 09f: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a2: bipush 2
      // 0a3: ishl
      // 0a4: isub
      // 0a5: ldc2_w 7868989708686390
      // 0a8: invokedynamic H (Ljava/lang/Object;IJ)Ljava/util/Optional; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w 7941552027100014
      // 0b0: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ifeq 0bf
      // 0b8: goto 01b
      // 0bb: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: sipush 18272
      // 0c3: ldc2_w 93751388551094288
      // 0c6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0c9: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cc: iload 2
      // 0cd: ixor
      // 0ce: iadd
      // 0cf: sipush 3027
      // 0d2: ldc2_w 6234536912110447813
      // 0d5: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0d8: sipush 30796
      // 0db: ldc2_w 5569704957003702031
      // 0de: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0e1: iadd
      // 0e2: ixor
      // 0e3: sipush 4744
      // 0e6: ldc2_w 6528551994186233243
      // 0e9: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0ec: iushr
      // 0ed: sipush 782
      // 0f0: ldc2_w 2116510579838018562
      // 0f3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 0f6: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f9: iload 2
      // 0fa: ixor
      // 0fb: iadd
      // 0fc: sipush 11060
      // 0ff: ldc2_w 2708448101527047291
      // 102: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 105: sipush 6393
      // 108: ldc2_w 3254471573850521479
      // 10b: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 10e: iadd
      // 10f: ixor
      // 110: sipush 29435
      // 113: ldc2_w 6345293609683719607
      // 116: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 119: ishl
      // 11a: ior
      // 11b: iload 2
      // 11c: sipush 6393
      // 11f: ldc2_w 3254471573850521479
      // 122: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 125: ishl
      // 126: isub
      // 127: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12a: sipush 11060
      // 12d: ldc2_w 2708448101527047291
      // 130: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 133: iushr
      // 134: ixor
      // 135: ldc2_w 7868989708686390
      // 138: invokedynamic H (Ljava/lang/Object;IJ)Ljava/util/Optional; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 4472312840338667
      // 140: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: checkcast net/minecraft/village/TradedItem
      // 148: astore 8
      // 14a: aload 8
      // 14c: aload 7
      // 14e: ldc2_w 5517306457639307
      // 151: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ifeq 168
      // 159: iload 4
      // 15b: aload 8
      // 15d: ldc2_w 7048662044242839
      // 160: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: iadd
      // 166: istore 4
      // 168: goto 01b
      // 16b: iload 3
      // 16c: aload 1
      // 16d: sipush 22419
      // 170: ldc2_w 87551851685938723
      // 173: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.c (IJ)J
      // 176: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 179: sipush 20723
      // 17c: ldc2_w 2853515853835286500
      // 17f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 182: ishl
      // 183: i2l
      // 184: lxor
      // 185: iload 2
      // 186: sipush 20723
      // 189: ldc2_w 2853515853835286500
      // 18c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 18f: iushr
      // 190: i2l
      // 191: lxor
      // 192: l2i
      // 193: ldc2_w 5465560424576766
      // 196: invokedynamic H (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w 4595296407065784
      // 19e: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: if_icmpge 1ac
      // 1a6: bipush 0
      // 1a7: ireturn
      // 1a8: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1ab: athrow
      // 1ac: aload 1
      // 1ad: sipush 29958
      // 1b0: ldc2_w 729940910698959475
      // 1b3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1b6: sipush 22644
      // 1b9: ldc2_w 8281563926444556145
      // 1bc: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1bf: iushr
      // 1c0: sipush 29313
      // 1c3: ldc2_w 3945768325433464256
      // 1c6: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1c9: sipush 24015
      // 1cc: ldc2_w 577475874094430928
      // 1cf: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1d2: ishl
      // 1d3: ior
      // 1d4: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d7: iload 2
      // 1d8: ixor
      // 1d9: sipush 10163
      // 1dc: ldc2_w 7639812834022047981
      // 1df: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1e2: iand
      // 1e3: bipush 2
      // 1e4: ishl
      // 1e5: isub
      // 1e6: iload 2
      // 1e7: ixor
      // 1e8: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1eb: iload 2
      // 1ec: ixor
      // 1ed: sipush 10163
      // 1f0: ldc2_w 7639812834022047981
      // 1f3: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 1f6: iand
      // 1f7: bipush 1
      // 1f8: ishl
      // 1f9: isub
      // 1fa: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fd: ixor
      // 1fe: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 201: iload 2
      // 202: ixor
      // 203: sipush 10163
      // 206: ldc2_w 7639812834022047981
      // 209: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 20c: iand
      // 20d: isub
      // 20e: ldc2_w 7868989708686390
      // 211: invokedynamic H (Ljava/lang/Object;IJ)Ljava/util/Optional; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: ldc2_w 7941552027100014
      // 219: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ifne 2be
      // 221: iload 4
      // 223: aload 1
      // 224: sipush 19465
      // 227: ldc2_w 3763469952234105619
      // 22a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 22d: sipush 11540
      // 230: ldc2_w 6520532081226599022
      // 233: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 236: ixor
      // 237: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23a: iload 2
      // 23b: ixor
      // 23c: isub
      // 23d: iload 2
      // 23e: sipush 4437
      // 241: ldc2_w 4354657620047623710
      // 244: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 247: iadd
      // 248: ixor
      // 249: sipush 14256
      // 24c: ldc2_w 909560435514757296
      // 24f: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 252: iushr
      // 253: sipush 10044
      // 256: ldc2_w 648361608944304230
      // 259: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 25c: sipush 21654
      // 25f: ldc2_w 3811466672067490802
      // 262: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 265: ixor
      // 266: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 269: iload 2
      // 26a: ixor
      // 26b: isub
      // 26c: iload 2
      // 26d: sipush 28924
      // 270: ldc2_w 8009497135390857116
      // 273: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 276: iadd
      // 277: ixor
      // 278: sipush 5105
      // 27b: ldc2_w 4168323096571376787
      // 27e: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 281: ishl
      // 282: ior
      // 283: getstatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 286: sipush 1864
      // 289: ldc2_w 8933640134311993404
      // 28c: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.b (IJ)I
      // 28f: iadd
      // 290: ixor
      // 291: ldc2_w 7868989708686390
      // 294: invokedynamic H (Ljava/lang/Object;IJ)Ljava/util/Optional; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ldc2_w 4472312840338667
      // 29c: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: checkcast net/minecraft/village/TradedItem
      // 2a4: ldc2_w 8510425338633539
      // 2a7: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w 4595296407065784
      // 2af: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: if_icmplt 2c6
      // 2b7: goto 2be
      // 2ba: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2bd: athrow
      // 2be: bipush 1
      // 2bf: goto 2c7
      // 2c2: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c5: athrow
      // 2c6: bipush 0
      // 2c7: ireturn
   }

   public boolean m$$UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx(Entity param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 8779871382676382
      // 04: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/entity/EntityType; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: getstatic net/minecraft/entity/EntityType.field_6044 Lnet/minecraft/entity/EntityType;
      // 0c: if_acmpne 1e
      // 0f: aload 0
      // 10: getfield me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR I
      // 13: bipush -1
      // 14: if_icmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d: athrow
      // 1e: bipush 0
      // 1f: ireturn
      // 20: invokestatic me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 23: athrow
      // 24: aload 1
      // 25: ldc2_w 5802225107488364
      // 28: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 1
      // 2e: ldc2_w 6262460167876078
      // 31: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc2_w 5658235606300748
      // 39: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ireturn
   }

   public static String m$$wuKjCnAD2L75GHeUYpJ28uR77cE9qrysK712yNljOMCjM53dnbjSZAu0UzWZ89T1Iy3RGJ6ojNm9gipJUtuSLFu9jz97xEy0s(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{80, -57, -21, 61, 117, 105, -44, -18, 108, -30, 56, 67};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void m$$hDt2szUFR7PhV5qaPU2azEI6Sc4cdAD0h7e991ivEjL9JVx4I6r0msXNaJJJS9tTKl3Fs7rWtCfiXk51mgm4lXv9O3Ntff3oR(int var1, int var2) {
      try {
         if (f<"H">(
            (Boolean)f<"H">(this.m$$Z7nQTdxNNj3iXrgRaLlFM30TnqDH5vIuIr2FTIViDrVWlxXtsVFtGA7ndGD8OCUa9enGABcpVyDnTR2Z0rLF4oHOJPvxVWamZ, 8879901518093122L),
            9156817269900806L
         )) {
            f<"H">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
               var1,
               (
                     (
                              (
                                    (
                                             b(5137, 5618655728486413120L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> b(30488, 6340687381433520193L)
                                       | (
                                             b(18314, 4002106319221694612L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << b(20465, 4224951234995136693L)
                                 )
                                 ^ var2
                           )
                           >>> 3
                        | (
                              (
                                    (
                                             b(18314, 4002106319221694612L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> b(30488, 6340687381433520193L)
                                       | (
                                             b(18314, 4002106319221694612L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << b(20465, 4224951234995136693L)
                                 )
                                 ^ var2
                           )
                           << b(31373, 6208561060663991697L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               0,
               SlotActionType.field_7795,
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
               4528412222337111L
            );
            return;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      f<"H">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
         var1,
         (
                  b(21223, 2262800551186347448L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << 2
               )
               - (
                  ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     | var2
               )
            ^ var2 >>> 1,
         0,
         SlotActionType.field_7794,
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         4528412222337111L
      );
   }

   public MerchantEntity m$$vRIRbCfhVTNvUKhjKyzwHx7hiTItEEShhtnwHbpEXPg8E9s6BvhXsdPdI1U6pKl29WAWry2tVo7hXk2f43g0HzLPJBJBh7LLh(int var1) {
      return f<"H">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687,
            this.m$$KzlrAHJ3bMOELYVyjWKiBnhalPNMxfS9huJqhAjUciQKofuxvnqnjvhBOxOvl1miSDv3HjeooQ2lX18gY8lwbHwvSunLliBQR,
            5314424618215218L
         ) instanceof MerchantEntity var3
         ? var3
         : null;
   }

   public void m$$nGoOg8gnFNcW44nOTRgqpZwH003DZBtFMDrAb6o2bwdqDKnoFnPIuNFThnSalkOIa5M5WmsBX8gzBV8sPuwPgHjE1Imx0T7GN(int var1, int var2) {
      if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1755 instanceof MerchantScreen var3) {
         ((LqZXWVZeOMTF9ZjDE7T5J9mTn8CoKJ1zKenr576hKBMt1YRtqBFRB7mb7XWO1K4J52OhQy6IGjYxWlPczaFZhpwKRGIfvrehY)var3).mio$setSelected(var1);
         ((LqZXWVZeOMTF9ZjDE7T5J9mTn8CoKJ1zKenr576hKBMt1YRtqBFRB7mb7XWO1K4J52OhQy6IGjYxWlPczaFZhpwKRGIfvrehY)var3).mio$syncRecipe();
      } else {
         f<"k">(new SelectMerchantTradeC2SPacket(var1), 6188082668663732L);
      }
   }
}
