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
import java.util.List;
import me.mioclient.m..0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.InvalidIdentifierException;

public class m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw;
   public static m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT;
   public static 0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb noslow;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$GAQCjLYDPpVewuzWnW4z1R84I9jUG4PEbUKW2rTAgIKgEbebCNi81Npi9NFOI2sf5oAGLG47TuBOd75rustmOKF3Fgac8uH5E;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Zyip9YPqqJUctbBoKM18vt1sA1kD2cBwmFVjA620JpZpnlQvZh6zVDnPk84Y0sOo7xbifucFmyRxObIfZChMXJsfLbQD8cV5l;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$kfEJ9Jj7j2GA02n4CAlcy6Pcgn56xBxrhsUlkfMlyyb3KuA7OH0TEAUQpw0oSqHsKnaVzMpjincburcIPDaW2M1r3oJRiskd6;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Nbd2w4TiXDQHygkn020CPVHj0ZognB4xHnUFLIsxHIHkNyEtJv8uYxQURiXKIQLl68dkyfEiGMOO1NPDeiDXsLCBu07dzzAsA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fYFxf81lnC8iO4aStEYrR7PZY7uxax2sKz5NdriOUWZnqYpH2TjHMFq7YyKWPs4F7q879iNByXy1NkLApCuHzjnlpNCmKB6H2;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$GyKYxAqX0ovZi15xKSaDUG6YBd8A4M10v2LRgKFLnTzM2CQBCxMQFCsdw5n0QWksUHMLCKq8sUzGHHqfgL9S2ATgqtCxro2Xi;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$sphTEYn5PVhCZKy56L7rZLEzq3tPvFF7DGiNwScbdXO8P5LMOnCFWYSO01UDTeb3nQvj9DgtWvchkBHNxEMW8dS13qCprKp6T;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$vguOdKqnDh1Q0hEnXUYvOV7Bb00DBSZpgSWGv7CNxMFceZfLQynBrQAq81MPBKllvWX5VXiwZt1CrLdpNO87CoAmewroAVQ52;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$uqs0JWuJGQ9QjAchTQzyHPOJvu96g7snsdDwA9YeJjoyEfjiZivGxvHguJbyUufPyVzor6dwR7uPUd3oKPjeDR3piwELIznDV;
   public final List m$$tqyoXSxGSP1h5wZxw6yeUvXVgzzTUe6xah2aVqAHSz94bfNFn3iSUj3MCczUoscJ8L1Tp9UFOCAZ90YGE8sy8st0hVRS0tJoc;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$9YjtKMmeUSGJqQFvTGiir2Va48nfZxcvpIM6YGsb8Os4RHA6w2d9TjaOahjlCH1op71pqQZyt3Of1Low2DoZu0nAYGKhx9WiF;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[81];
   public static final String[] n = new String[81];

   public m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo() {
      super(
         c(2232, -26327),
         c(2233, -11164),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mC9dizgP2qnRzt8OpjfIEHi7UR3wfB0aIyaDlWvhi8fpy1j3kA5HSRQIBEOBebgPNgLRvwv6fVWHqImOrWGbM1qAZGqoeObmJ,
         new String[0]
      );
      f<"H">(this, 3532307255313257L);
      this.m$$tqyoXSxGSP1h5wZxw6yeUvXVgzzTUe6xah2aVqAHSz94bfNFn3iSUj3MCczUoscJ8L1Tp9UFOCAZ90YGE8sy8st0hVRS0tJoc = f<"H">(
         (
               b(12101, 3991959825880423061L) >>> (b(26884, 1859669140438932650L) & b(21563, 4802541310438400465L))
                  | b(12101, 3991959825880423061L) << b(31328, 2364498710320336830L) - (b(26884, 1859669140438932650L) & b(21563, 4802541310438400465L))
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         Items.field_8162,
         3407514504420223L
      );
      this.m$$9YjtKMmeUSGJqQFvTGiir2Va48nfZxcvpIM6YGsb8Os4RHA6w2d9TjaOahjlCH1op71pqQZyt3Of1Low2DoZu0nAYGKhx9WiF = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      f<"ð">(
         this,
         false,
         b(22061, 8066464253796967363L)
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(28025, 5078252963740506246L)
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(13233, 5713781309154887286L)
                     & b(28025, 5078252963740506246L)
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         2926082658405293L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"Rtx5jTrNKaHjL3jBSoHR",343172508>())
         .length();
      char var17 = '\t';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 8;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 8;
               var10006 = var22;
            } else {
               var42 = 8;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 8;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 107;
                  case 1 -> 30;
                  case 2 -> 100;
                  case 3 -> 57;
                  case 4 -> 15;
                  case 5 -> 111;
                  default -> 14;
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
            long var8 = 8964327298299185891L;
            long[] var14 = new long[70];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"p36EeuKEgS2CJW0s6LEp",463862112>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"f9LqRqkVSqmqOJGztL3D",1217654850>()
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
                           h = new Integer[70];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              16149, 1597527365601364688L
                           );
                           long var0 = 3383667611106023892L;
                           long[] var6 = new long[5];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"5ARbi1OgtQc88tXI3bcv",216293380>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"s7EuNmrC0dtFyHdgASvS",988686854>()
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
                                          j = new Long[5];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"H">(
                                             c(32107, 3260232163427692374L), 5183168324954847L
                                          );
                                          m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw = (rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV.class
                                             );
                                          m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT = (m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX.class
                                             );
                                          noslow = (0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"08dl4aZYK3F0fuu2pT6v",1879004489>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"RuUWtbmzeIRw3ag9P8LH",253379384>()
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

                        var13 = (var12 = (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"hG1GVbtkYuRRxJnfZ7sL",1967647136>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO<"aYEN74Yyl2h54e7bYhdf",2024719976>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13802;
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
               var21 = v(259408714594906L);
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
               var21 = v(259408714594906L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21055) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 2232) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 255;
            case 1 -> 217;
            case 2 -> 146;
            case 3 -> 109;
            case 4 -> 251;
            case 5 -> 77;
            case 6 -> 213;
            case 7 -> 136;
            case 8 -> 114;
            case 9 -> 220;
            case 10 -> 68;
            case 11 -> 29;
            case 12 -> 0;
            case 13 -> 244;
            case 14 -> 188;
            case 15 -> 16;
            case 16 -> 51;
            case 17 -> 5;
            case 18 -> 60;
            case 19 -> 232;
            case 20 -> 240;
            case 21 -> 205;
            case 22 -> 96;
            case 23 -> 17;
            case 24 -> 129;
            case 25 -> 152;
            case 26 -> 61;
            case 27 -> 161;
            case 28 -> 214;
            case 29 -> 157;
            case 30 -> 151;
            case 31 -> 73;
            case 32 -> 247;
            case 33 -> 172;
            case 34 -> 243;
            case 35 -> 101;
            case 36 -> 33;
            case 37 -> 116;
            case 38 -> 154;
            case 39 -> 8;
            case 40 -> 162;
            case 41 -> 57;
            case 42 -> 23;
            case 43 -> 249;
            case 44 -> 130;
            case 45 -> 42;
            case 46 -> 225;
            case 47 -> 253;
            case 48 -> 133;
            case 49 -> 137;
            case 50 -> 126;
            case 51 -> 182;
            case 52 -> 62;
            case 53 -> 219;
            case 54 -> 227;
            case 55 -> 41;
            case 56 -> 139;
            case 57 -> 58;
            case 58 -> 25;
            case 59 -> 149;
            case 60 -> 6;
            case 61 -> 242;
            case 62 -> 190;
            case 63 -> 32;
            case 64 -> 64;
            case 65 -> 226;
            case 66 -> 117;
            case 67 -> 66;
            case 68 -> 127;
            case 69 -> 184;
            case 70 -> 93;
            case 71 -> 112;
            case 72 -> 80;
            case 73 -> 200;
            case 74 -> 95;
            case 75 -> 191;
            case 76 -> 111;
            case 77 -> 252;
            case 78 -> 177;
            case 79 -> 82;
            case 80 -> 36;
            case 81 -> 237;
            case 82 -> 155;
            case 83 -> 11;
            case 84 -> 202;
            case 85 -> 26;
            case 86 -> 175;
            case 87 -> 48;
            case 88 -> 150;
            case 89 -> 215;
            case 90 -> 81;
            case 91 -> 185;
            case 92 -> 39;
            case 93 -> 143;
            case 94 -> 194;
            case 95 -> 170;
            case 96 -> 128;
            case 97 -> 31;
            case 98 -> 141;
            case 99 -> 234;
            case 100 -> 65;
            case 101 -> 120;
            case 102 -> 167;
            case 103 -> 248;
            case 104 -> 212;
            case 105 -> 195;
            case 106 -> 165;
            case 107 -> 241;
            case 108 -> 21;
            case 109 -> 19;
            case 110 -> 206;
            case 111 -> 121;
            case 112 -> 235;
            case 113 -> 178;
            case 114 -> 72;
            case 115 -> 181;
            case 116 -> 106;
            case 117 -> 207;
            case 118 -> 171;
            case 119 -> 89;
            case 120 -> 250;
            case 121 -> 88;
            case 122 -> 159;
            case 123 -> 76;
            case 124 -> 28;
            case 125 -> 103;
            case 126 -> 231;
            case 127 -> 78;
            case 128 -> 166;
            case 129 -> 216;
            case 130 -> 13;
            case 131 -> 3;
            case 132 -> 199;
            case 133 -> 99;
            case 134 -> 192;
            case 135 -> 45;
            case 136 -> 55;
            case 137 -> 71;
            case 138 -> 34;
            case 139 -> 221;
            case 140 -> 222;
            case 141 -> 140;
            case 142 -> 43;
            case 143 -> 124;
            case 144 -> 10;
            case 145 -> 186;
            case 146 -> 174;
            case 147 -> 125;
            case 148 -> 4;
            case 149 -> 223;
            case 150 -> 198;
            case 151 -> 54;
            case 152 -> 230;
            case 153 -> 131;
            case 154 -> 156;
            case 155 -> 169;
            case 156 -> 86;
            case 157 -> 90;
            case 158 -> 246;
            case 159 -> 118;
            case 160 -> 91;
            case 161 -> 148;
            case 162 -> 183;
            case 163 -> 135;
            case 164 -> 179;
            case 165 -> 69;
            case 166 -> 142;
            case 167 -> 27;
            case 168 -> 53;
            case 169 -> 197;
            case 170 -> 85;
            case 171 -> 209;
            case 172 -> 144;
            case 173 -> 196;
            case 174 -> 87;
            case 175 -> 14;
            case 176 -> 193;
            case 177 -> 236;
            case 178 -> 132;
            case 179 -> 9;
            case 180 -> 83;
            case 181 -> 145;
            case 182 -> 30;
            case 183 -> 7;
            case 184 -> 210;
            case 185 -> 168;
            case 186 -> 239;
            case 187 -> 119;
            case 188 -> 100;
            case 189 -> 229;
            case 190 -> 63;
            case 191 -> 1;
            case 192 -> 113;
            case 193 -> 108;
            case 194 -> 38;
            case 195 -> 164;
            case 196 -> 70;
            case 197 -> 107;
            case 198 -> 187;
            case 199 -> 20;
            case 200 -> 115;
            case 201 -> 46;
            case 202 -> 37;
            case 203 -> 44;
            case 204 -> 160;
            case 205 -> 180;
            case 206 -> 238;
            case 207 -> 204;
            case 208 -> 102;
            case 209 -> 104;
            case 210 -> 201;
            case 211 -> 254;
            case 212 -> 173;
            case 213 -> 56;
            case 214 -> 147;
            case 215 -> 2;
            case 216 -> 189;
            case 217 -> 233;
            case 218 -> 218;
            case 219 -> 176;
            case 220 -> 245;
            case 221 -> 15;
            case 222 -> 98;
            case 223 -> 105;
            case 224 -> 79;
            case 225 -> 59;
            case 226 -> 211;
            case 227 -> 153;
            case 228 -> 94;
            case 229 -> 163;
            case 230 -> 97;
            case 231 -> 75;
            case 232 -> 74;
            case 233 -> 35;
            case 234 -> 123;
            case 235 -> 84;
            case 236 -> 49;
            case 237 -> 138;
            case 238 -> 24;
            case 239 -> 110;
            case 240 -> 52;
            case 241 -> 67;
            case 242 -> 12;
            case 243 -> 40;
            case 244 -> 122;
            case 245 -> 92;
            case 246 -> 50;
            case 247 -> 224;
            case 248 -> 47;
            case 249 -> 203;
            case 250 -> 158;
            case 251 -> 18;
            case 252 -> 134;
            case 253 -> 228;
            case 254 -> 22;
            default -> 208;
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
            "me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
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
         if (var6 != 205 && var6 != 'W' && var6 != 'g' && var6 != 'f') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 240) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'H') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 205) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'W') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'g') {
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

   public static void f() {
      m[0] = "IMjjB!BB{%%#WI{n\u001e";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "X\\Hz\u007ffFTR5\u001dzAI";
      m[3] = "\u000f-<jr.\u0004\"-%\u0013 \u000f))\u007f";
      m[4] = "5\b\u0010}Xg;\u0001Wu_|v\u0000\u001a4kg-\u0004kVZpi\u0015FvAJ\u001b\u001bkGy<\u0017\tfr\u0002y\"\\\b\u007fVl\f zt\\;l\u0007lt}G0\u001f\\Dbp\u00027JuPL\b\u0018\u000fXI>n7keKm\u001c\u001cuRvr:9nhx:\u0016,]b\\rn$sV`\u007f\t\u0019_W|";
      m[5] = boolean.class;
      n[5] = "java/lang/Boolean";
      m[6] = "fy&%u\u0000hpa-r\u001b%q,lt%nvA\u0001e\\;w1,j&z~|=NWzd{\u0018D\"F$92N\u0006>LI~L-E-^\u0001.\u001bS+1}$\u0000Zvl\u001fW\t@Fz0t,GXi\u0019$\u0005D%X*H\u001cODP\n)(xVo<P\u00039{C*^,ez\u007f\u0004Z";
      m[7] = void.class;
      n[7] = "java/lang/Void";
      m[8] = "O6\t]\u000b\u0012O6\u001e\u0001\u0007\u001dU}\u001e\u001f\u0007\bR\fLD_B";
      m[9] = "8'o3,38'xo <\"lxq )%\u001d*+wk";
      m[10] = "p_)z\u007fW~VnrxL3W#3$tlYD.n\\psDy/aqvRUuo,\n][~SP]hrs^nPP|XsH\u000es_`HqYc\\'mK[?eN\u000bUU~GxrHpRE|k%bm{t\u007fTPrF@~\\XrCLPpbEDz\u000fG\u000ec\"y";
      m[11] = "\u0000z\u0002\u00170I\u0000z\u0015K<F\u001a1\u0015U<S\u001d@A\rk";
      m[12] = ")Q\u0011}[\u0010)Q\u0006!W\u001f3\u001a\u0006?W\n4kTd\u000fK";
      m[13] = "YBU\u001ci\u001aYBB@e\u0015C\tB^e\u0000Dx\u0019\u00072E";
      m[14] = "\u001c<.\u0014\u0000.\u00173?[h.\u0019<,";
      m[15] = float.class;
      n[15] = "java/lang/Float";
      m[16] = "\t\u0016L\u00064{\u0002\u0019]I^x\u0016\u0015V\u0002";
      m[17] = long.class;
      n[17] = "java/lang/Long";
      m[18] = double.class;
      n[18] = "java/lang/Double";
      m[19] = "\r!sAW\u0016\u0003(4IP\rN)y\bS\u001e\ns1cy\u0013\u0002*\rGY<-%?m[\u0015(0\fdV\u0015.\u0017\u0016A\n\u000b\"s8\\n\u0016\u0007.\u001bJS\u0011\u0003\u0000\u000e]\u000b=\u000f,kzm@X\u00003\u007f\u0006\u0013\u0017\u0010(\u001bXHYu\u0019CwM\u0015r/HV\n\u0013<,Tj\u001f\u0015\u0006\u0013]f\u0000)'4j\u000b";
      m[20] = "\u000b[WSB\u001c\u0005R\u0010[E\u0007HS]\u001aB\u0006\bZ<\u0007q6)\u0006\u0000T^<?\u000f#W];\rO\u001a\u007fXF4\u007f\u001e\u000e\\%\nR\u0012hJG'q=PR5\u0017X=uFG\u000f\n\u0018\f\\<\rx-SM0\u0010\u000f1Hc:Vw(yI\u0002-v-\u0006O'WH wS\u00101X>]\u0019>3\u0006\u0013U\u001a";
      m[21] = "\u000fh\ft\f^\u0011`\u0016;aD\te\u001fvVB\ng";
      m[22] = "\u001a<zrc\u0007\u001a<m.o\b\u0000wm0o\u001d\u0007\u0006?k<]";
      m[23] = "uS \u0010Z\u001a~\\1_6\u0019p^3\u0010\u001a";
      m[24] = "lu\u000fYp\"lu\u0018\u0005|-v>\u0018\u001b|8qOJ@,x";
      m[25] = "\u0003\u000b,\"_(\u0003\u000b;~S'\u0019@;`S2\u001e1n?\u0004";
      m[26] = "\u0003F\\iG#\u0003FK5K,\u0019\rK+K9\u001e|\u0019q\u001f}";
      m[27] = "\u0016;b\u0006E\u000e\u00182%\u000eB\u0015U3hOe+\u001d-:\u0013J J/:=A/\u0011=\"1J\u0019H\b\tZu\u000e\u0018\f\u001b\u001cO(6)\u0015\u0019n\t\u001e\u0012\u001b\u001fh\fC-{^\u007f \t\u0018=<\u001a\rNf\u00028u\b\u00168\u0005_}4\u0011\u0010.\u0005{65)\r%tY*9\u00061\u001d\"Oj8,\u0018%#\u0006t<C";
      m[28] = "\u000fq1L>!\u0011y+\u0003v!\u000bs3D\u007f:K@5Ht=\u0006q3H";
      m[29] = "\u0004\u0017Fj(7\u0004\u0017Q6$8\u001e\\Q($-\u0019-\u0000wro";
      m[30] = "3T 1\u0012I=]g9\u0015Rp\\*x\u001aw\u000bC`\u0014\u001cwja;1.H6YW;\fT\u001bCK\u00062P\u0016\bJ\u0010\u0012qnc|\t\u0012\u0015(z8&\u001dpm{^n9Cjb>\u00063`1f=\u0019\u0010j\u000bxj;:g\fD~j,N7\u007f\u007f/)i?\u0003l(\u0016r;\tv-OW6\u0005\u007f\u0014\u0016";
      m[31] = "\u0018MC,$d\u0016D\u0004$#\u007f[EIe\u0015q\u0007p/0\u0006Z\u0004f_\u000b#;2f+\"#b=I\u0002y=;\u0006J?-.\\\u0006}\\1yJ#x'\u0003\u0000A\u0002y\n1*B'a#.&y\u0002z\u0003\u0004\u001dH\u0007k_5;g<\u007f\u0003\u0012\u001eABe$x\u001d>@zU3\u001ay=b\u000f(zb\u001fF\u001c\u00127";
      m[32] = "\u0018NOD\u0018\u0000\u0018NX\u0018\u0014\u000f\u0002\u0005X\u0006\u0014\u001a\u0005t\t^F";
      m[33] = "@}\bTM1NtO\\J*\u0003u\u0002\u001d\u0014\u001banDvc\u000eoHQX|?fL\u0011\u000eI\u000fA~`HC\rLlD^\u00138`(\\Is\u0016Ti\u0013Z\u0017(\u001a^USF\u0011W,`orgFlq|H-hKat\u0013,\u001ckRXS\u0016uO\u0016s\u0015\u0016^`a\begg*B|gg\u007fsotF";
      m[34] = "zS&t\u0003VtZa|\u0004M9[,=\r`ZU>R\u0002_vP>j\u0012Ir}8L9\u0001YtP.)zbU|MXcR\u0006Q \u0005UuY1Q\u0003i$\u0000B}\u001dnA[b*0rMwK@&wME}u\b\raE?K.W|\u0002=\u007f9C@\u007flO2\u000fZ{jJZZDQ[[\u0001";
      m[35] = "\u0007wc'a\u000e\u0007wt{m\u0001\u001d<tem\u0014\u001aM&><T";
      m[36] = "'G>\n\u00021}Q\u0006WTw\u001eUbK_\u000by\u0007f\nM; \u0002;\f2";
      m[37] = "2*Lkc\u0017d|\nk\u0007\u0011\"`-QZ\u0004@ \u0016Kd\u0005U#8*:/S)C^z92w<t`%b0\u0014Zk*E\u001d!'}&Q\u0011!RnIK-Hrl/I0\f/n*2<\u0013Zw\u000fO(\u0002Ei\u0019k\u001d2pw\u001ab'Okh\u0014L32PjKK\u0001-)A\u001aR\u0003,\u0017>Onp\f'gJ3vs.<\u001423Cw9I4LJ,gHq|\u0013):N\u000eqI+=\u0004a1Ikyt";
      m[38] = "\u001e^\u000b\u007fj\tI\u001b\u0014c\u0018]M\u0018\u0010eto\u001fUL=\u0018\u0001\u001b\u0004L}(X\u001eYJ\u0002";
      m[39] = "\u001d\u0014\u0010C`N\u000f\bQM\u000f\u001b\u0010\u000e\u0000Ic)GCX\u0010\u000fGF\u0012\\Q?\u001eCOZ.6E\u001dN\u001f\u001eo@@H`\u00174\u001eA\rPN1CGr\u000fQ0\u001a\u0005J\tLvD}\u0013\nJ2\u001d\f\b\u0003Pd~@H\\\u0014\u007f\u0011\u0000H\u001cP\u000f";
      m[40] = "}\u0015:sH\fv\u0011{q5\tt\fo`5J\"\u0017>c\u0005\u0013'J8\u001c\bI%MrsHIe\t\u0002";
      m[41] = "E\u001f\u0002uV\u001b\u0013\u0006\u0017ln\u000f\u0012\u001e>}\u0007\u000b\u0019bN=\u000b\fC\u001a\u0019y\t\u0014\u007f[IgR\u000bO\u0002L:TtBXN=\u001e\u001b\u0002X\u000eyn";
      m[42] = "\u0001#\u0018\f7^Yx@ZTKR5D[8y\u0002u\u001f\fT\u0017\u0004)\u0018CdN\u0001t\u001e<j\u0014D4V\r=Q[($";
      m[43] = "'\u000f@L>8eEKG\u0000?5RINbe}9cCj<A\u001dClE3s7AE@&@>LEF\u0001Z\u001b\u0010[Jet\u0006tFo8W\u0010IAk\u0016B\u0007\u0011mg:' w\u00100\u0016\u007f%\u001cC\u007f\u0006dAB\u00181cU\u0019m\u001d}dc\u0012LZ{*`\u000epO}\u0010_\u0007|PA1x0\u0011!<`|\u0006\u0010Yk$~\u001e,\u0018;:%\u0001\u001cA>g#~\u0011\u001b<`i\u0011Q\u001b|$\u0019";
      m[44] = "'\u000fC\u0002no!\u0003\\\u001c\u0017fu\u0016F\u0002{T#S\u001bY'\u0003&\u0000\u001aUts~[B\u0003\u0017";
      m[45] = "\u00116VwafFsIk\u00132BpMm\u007f\u0000\u00145\u00105,W\u00116VwafFsIk\u0013i\u0015wPx\">PhL\n/mJt\u0011rx)Hl-";
      m[46] = "\u0007do\u001f5'\n?>\u0002^+Mt\u0011]''\"=\u0019\u0002\u0015\n\"\u0016/&5\u0017\u0005?6*\u0000\u0012\u0018`\u001c\u0000gu-\t6\r\u0014\b\u001b85/\u0015\u001c'\u001ce\u001b\u0015\u0003\u001f\u0006\u0018\n!1\u0002>\u001c[3u+\u00123\u0018cw\f:=#\u0013\u0012+:\u0014\u0003\u000e2\b\te\u0000\u0006<*!\r<f-\u000fid_\u0018/\u000ei\u0003agu\u0001d Q>p\\b_]d+\u0019d'\n )\u0001X";
      m[47] = ")[\u0016pG2{\u0006\u001cv}7u\u0019Fl\u0011\u0005%\\\u001d3@R!\u0004O5\u001a9#\n]s}";
      m[48] = "?%<b\u0010E#~&</\u001d19%5C/e}\u007fk\u0014xe~%nPH<{xh/B>4,*R\b;y,RL\u0018%uzoPC?+E";
      m[49] = "}s\u007f4//m1u/@)3ox+z\u000bG&Z4y\r|\u007f[$q\tz\u0006P*\u001f V\tv/0 Br_up\"r\b}r<\u0010o{vp\u0004'{9~\u0004\fpq\u001b{\u0011,\bZ'c\u0016\u000e0m8C\u001b+)D\u001eJ\u0001\u007f\u001dqr^\t\u000e1U\fN3)+Mr|\u000f|wp\b,Jyw\u007f\u007fnz r\"y\u0011vz)g\u007fi!>+\u007fC";
      m[50] = "\u0004\u001cvb0[\u001eR=(Sf\u0010\u0019,R)z\u001ax,!\"W\u0011x7_?\\,O\u001e-or\tX4\u007f\u001di\u000ei\u0014~\u000fr\u0007x9h\u0014\u0006=D:!-\f\u001dO(v7h\u001cR>k\u001dP/d#pl\b[~\u001dY+\\0Z-Ab{$~\u0019b\u0012\n\u001d_<R,k\u001d`\u001b[mD<\u001b\"\u0010iT\u0011K>m#Q\\KF-i\nZR)miJ\u001e\"";
      m[51] = "~g(\"8\u0004(1n\"\\\u0002n-{\u0015\u000e;,DM\u00002\n\u0013YG%\u0005\n\u0012Zx\u0006l]$o{b=\u0004xlF>\u0003\"$}l\u0019\".\u001aGe7\u001f6\u001dNv\u0007m<;dy#`6rz(\u000f\u001f\u0015\tqf%\u00126/[S\u0015\u0018 znN`\f\u0018>Ch`f\t\u001e]K; [%oN^e\\\"=hn<Y\u007f;\u0017bf\u0002:=o5\"\u0000\"\u0001";
      m[52] = "\t\fR\u0011\n/_Z\u0014\u0011n)\u0019F\u001f\u0010\u001f#x:V7\u001f\u0003IQ3\t\u0017\u0013\u000eZ\u000b\r\u000b3\u00056&\u0012\u00075\f \u0000\f)=q#V\u000fP\u001c|\u0000\u0013=/+X!V+T\u001c\u0005\u00150]\n [;\u0016U\frW\u0015\u0002W2.O\u0003V)>!\n\u00150?*\u0001x\u0003\u001f\u0014\u0015rS!U=^\u0013\u0004$]m\ruQ\rRR\u0003%\f\u0013mQT)MV\u0015\u0006\u0010+UjTV\u000epJZ\rSSv5";
      m[53] = "4w2\t\u0000\f<38\u001d8\u0004uf&\rI\u000e\u0014\u001ao*I.%q\n\u0014A>bz2\u0010]\u001ei\u0016\u001f\u000fQ\u0018`\u00009\u0011\u007f\u0010\u001d\u0003o\u0012\u00061\u0010 * y\u00064\u0001o6\u00021i5\t@\\\r7\u001b/HZ_;5;Jd\u0003##o4h\ff5\t\"|,\u0014#&\tC_?\u0001l \b>h\u0004dp\u0002\u0003(#,\rH\u0006e#T\u001dCX=**\u000fQ\u0003%JhJ]\u0019e2?\u000e_\u0001Y";
      m[54] = "T_X\u0011:%RSG\u000fC,\u0006F]\u0011/\u001eR\n\u0002GsI\u000eY\u0000G;'[CGNC";
      m[55] = "\tz]\u0012\"Q_,\u001b\u0012FW\u00190\u0010\u00137]xLY47}I'<\n?m\u000e,\u0004\u000e#M\u0005@)\u0011/K\fV\u000f\u000f\u0001CqUY\fxb|v\u001c>\u0007UXWY(|b\u0005c?^\"^[M\u0019V$\fWc\rT\u001aPOuY*\u0016_\nc?<\u0002\u007fxu\u0010\u0017=\fSWZ>vm\u0004RRnvNL$\u0003\u0001<RLcb\r\u007fVR#]\u0003/\u000bL\u001c^T#J\td\t\u0010!R5%Y\u000ezM\u0005|\\S|2";
      m[56] = "[\u0004\u001bj\u0006b\fA\u0004vt6\bB\u0000p\u0018\u0004Z\u000fY+tj^^\\hD3[\u0003Z\u0017";
      m[57] = "(,\u0001\u0002s4##\u001eXM3+<\u001d\u000e!\u0001|qGYtVw~M\u0012w6%#G\u0014M";
      m[58] = "MJo\u0000VWOD}F1G\u0019W\u0006\u0007\n\\HT6^\u000f\u0001N+<\\@U\fVvY\rUt\u0011dOXD\t[a\u0002X<";
      m[59] = "D\u001f\"B48\u0012IdBP>TUoC!45)&d!\u0014\u0004BCZ)\u0004CI{^5$H%VA9\"A3p_\u0017*<0&\\n\u000b1\u0013cn\u0011<\u00152&xj\u000bH\u0006@\u000e47\u0016(f\u00062e\u001a\u0006r\u0004\f9\u0002\u0010&z\u00006G\u0006@l\u0014\u00165\u0010oG+e\u001e2%n`\u0004I7->i`\u0018Eb\u000e0eEC\u001d\u0007k;D\u0006-^nfByrAo?\u0000At\\)axD'\u0002j+\u0017\u0004'B.[";
      m[60] = "\u0017\u0014 a46\u0007V*z[0Y\b\u0017a\u0001<1\u001f\u000bR0\u0015?\u001b\u001c`e\u0011:x\u000f_\u001a:\u000bU\u001e_0'EH\t.+6M_\u0011}!9\u0018\u001e4`\u0015\u000fK\u001c+@\u001c\u0011,a4C\u0003-\nNrX\u00190,O\"U\u001d,9F\ny\u0014,\u0017\u001c-Uk\u000b-f\u0010}\u0012\u0016Mo\u000b[`\u0017\u0019\u007ft\u001fk)\f\u001c/p!5\f[N&`5I[~\u007fehO$r%>-I\\%a<5u";
      m[61] = "\u001c\u000e\u0012\u0004\u0010\u0019\u001e\u0000\u0000Bw\u001dH\u0013{\u0003L\u0012\u0019\u0010KZIO\u001foAX\u0006\u001b]\u0012\u000b]K\u001b%";
      m[62] = "`=4Tf!6$!M^/!\u001c#I1*7,D\u001ad+\"|<M ):@";
      m[63] = "$~\u001a<sQs;\u0005 \u0001\u0005w8\u0001&m7%u]\u007f\u0001\\ !\u0019}y\u000bd#\u0001A";
      m[64] = "#\u001c\u000eF.hv\u0006IOVc+\u0003S\u0010:Q\u007fG\tNj\u0006*BL\u001af|*\u0005\r\nV";
      m[65] = "(\u000b\\\tC_~]\u001a\t'Y8A=?X_{\u0006\u0007M]st\n_8|\u0003q2\u001b\u000f\\b.*\u00111_\\{\\\u00121~zN<\u0006-UWO\r!\bMYn\u0006\u0005\u0005l\u0002Z\t)9\u001c{T=:.E\u0000*51\u000e]up\u001c]3zFP!^0|yM\u0004\u0019\u0019dyN!_\u0004epR!\u0011u\u001e\u0007tQ\u001cEG\u0002)WcL\u001c\\(\u0012S\u0015\u0019\u0001.mZNG\u0000k]\u0003K\u001a\u0006\u0014";
      m[66] = "YVV~rb\u000e\u0013Ib\u00006\n\u0010Mdl\u0004X]\u00152\u0000c\u001b\u0015\u0015bo)\u0007\u0015R\u0003";
      m[67] = "!Zt#B\u00131\u0018~8-\u0015oF+\u0016C0!\u0000`9BK'\rx#_5\b\u0017`fU,rUe'VM\u000f\u001bq\u001d]\f2%V>r1\u0012\u001bv&A)\u00030#gA\u0019z\b^\u001e@*|,z$u\u0000\u0005$x\u0010q\u000b\u000e&}\u0011u\u001f\u00013s\u0014\u001d\u000b\u007fRX\u000fP\u001b\u00187z!N.}\u0017#]\u0014K#VemMN~P\u001ad\u0016\u0010\u007f\u0015*=\u0013Myj&gH\b\u007f\u0012q#J\u0010C";
      m[68] = "4,QVaVn:i\u0010<\u0012>-\u0012\u0007QUh7U\u0015a\fmjSjhW3k\u0016Z1Rnmi";
      m[69] = "\u0011EC\fl\r\t\u0003\u0002\bR\b\u001e\u0000vU.\u0012$\u001brP5\u0000\u0004|\u0005\u000f2U\u0007L\\\noSx\u0015A]7\n\u0017F]\nii";
      m[70] = "u\f{EBx\u007f\r \u00000{xVw1Qcdl\u007f7WbuTu{[\"`B~\u000bP{~\n\u0018\u0017\r`r\u0000b\u0017J!b0";
      m[71] = "\u0015C##@\u001c\t\u0010,!|\u000e\u0014S\u0010:\u0018\u001c\u0014/t1\r\b\u0001R>4@\by";
      m[72] = "xaZUq^h#PN\u001eX6}FVoRW\u0001\u000fqorfjjOgb!aRK{B*\r\u007fTwD#\u001bYJYL^\u0018\u000fI mS;J{_Zw\u001a\u000fm$m*.i\u001bzQt\u0000O\u0013|\u0003x.[\u0011B_`8\u000foNP%.iyZpW8FRe\u0003|\u001a\f{.b+\u001f\u0004+.AciUDd]c.4\u0012%]&.\u0004K \u0000 Q\b\u0011{E&)_Uy]\u001a";
      m[73] = "xn\u0010cLTb [)/g-!\u0010`\u0017K^1a,e\b[7RmI\u0004\u007f;j_iPf\u001e`+U~e,EUHg\\hE(L\u0006v\r\u001b+\u0012}g?\\QkU#;Msvk|0\u007fS\u001e^];g-]@,;kj}zZ<jr~r@\u0002\u0019vK~N-lcU\u0001~kr\u0011D\u0004c\"FaO]}j (\u0014Y /\u0010q\u0011\u0004&P";
      m[74] = ".Rq\u000bM3(^n\u00154:|Kt\u000bX\b/\u000f+]4a+Li\u001e\u00056nSul";
      m[75] = "%v)Sc1r36O\u0011ev02I}W$}l\u0016\u0011<!)*\u0012ike+2.";
      m[76] = "0x]\u0016jfzd]Q\u000blmxDIg^?4\u0014\u0014\u000b0;d\u0018Q;i>9\u001e.";
      m[77] = "_Jk1{G\u0001\u0017oo\u001b\u0015WM49r\u0019nC4)v\u007f\f\u00105,'\u0007[T74\u001b";
      m[78] = "\u00195k6Q\u0017\u001d;(7/\u001fR):\u0013B\u0018?D+j\u0017\u0019Oi$\u0010V\u0010\u0002x\u0000aV\n\u0005]\n\u0014jJGw\u00000\u0012\"7;\u0002\u001biC D`-\u007fEO8j6v\u0018\u0012Z\u0019?l(\u0004u:\u001ak6\u0017\\j3hK&o\u0006*c*.Og\u001eT8\u0011y\u001e5\u0015\u0015=o\u0010\u001aI\u0014\u0001A\u0014Q\u0016A\u001e9%aODC?Zm\u0015\u001f\u00069\":Q\u001d\u001e\u0005";
      m[79] = "(tY\u0010$\rqt\u0005Q@W\"a_O,et!\u0005\u0015}2q'DU2\u0003&b[I@";
      m[80] = "aU*\u00055\u0011jQk\u0007H\u000b)\u001bORw4\u007f\ru\u0004*4nRO#v7eo`:3\nUqU$5\u0000zKW\u000b\u0007,J\u0007N8#\u000eDy@\u0003\u0017\u001ea\fr/()?f@\u00103'~q[4\t\u0007_|{\f7?ZJs,\u0019\u0001Z[,\u0017\u0005\u0013:\tT\u00065.bu^\u0015\u0003\n?wqj#SzEt\u001a(\nd\r\u0012Ss\u000e9H\"\nvS?7.P-\u00169Oy\u0014/\u000e\u0005";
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
               var10 = v(259408714594906L);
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
               case 0 -> 21;
               case 1 -> 48;
               case 2 -> 44;
               case 3 -> 20;
               case 4 -> 16;
               case 5 -> 50;
               case 6 -> 15;
               case 7 -> 14;
               case 8 -> 3;
               case 9 -> 39;
               case 10 -> 61;
               case 11 -> 31;
               case 12 -> 11;
               case 13 -> 2;
               case 14 -> 10;
               case 15 -> 52;
               case 16 -> 5;
               case 17 -> 1;
               case 18 -> 4;
               case 19 -> 51;
               case 20 -> 0;
               case 21 -> 62;
               case 22 -> 32;
               case 23 -> 7;
               case 24 -> 58;
               case 25 -> 49;
               case 26 -> 46;
               case 27 -> 56;
               case 28 -> 19;
               case 29 -> 13;
               case 30 -> 59;
               case 31 -> 37;
               case 32 -> 47;
               case 33 -> 8;
               case 34 -> 54;
               case 35 -> 43;
               case 36 -> 33;
               case 37 -> 41;
               case 38 -> 45;
               case 39 -> 30;
               case 40 -> 26;
               case 41 -> 55;
               case 42 -> 18;
               case 43 -> 22;
               case 44 -> 35;
               case 45 -> 23;
               case 46 -> 40;
               case 47 -> 42;
               case 48 -> 38;
               case 49 -> 27;
               case 50 -> 53;
               case 51 -> 9;
               case 52 -> 6;
               case 53 -> 60;
               case 54 -> 29;
               case 55 -> 12;
               case 56 -> 36;
               case 57 -> 17;
               case 58 -> 24;
               case 59 -> 63;
               case 60 -> 25;
               case 61 -> 57;
               case 62 -> 28;
               default -> 34;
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

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Item param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$Zyip9YPqqJUctbBoKM18vt1sA1kD2cBwmFVjA620JpZpnlQvZh6zVDnPk84Y0sOo7xbifucFmyRxObIfZChMXJsfLbQD8cV5l Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 004: ldc2_w 5049318373131906
      // 007: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 00f: aload 1
      // 010: aload 0
      // 011: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$GAQCjLYDPpVewuzWnW4z1R84I9jUG4PEbUKW2rTAgIKgEbebCNi81Npi9NFOI2sf5oAGLG47TuBOd75rustmOKF3Fgac8uH5E Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 014: ldc2_w 5049318373131906
      // 017: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: checkcast java/util/Collection
      // 01f: ldc2_w 3742906459025820
      // 022: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ifne 030
      // 02a: bipush 0
      // 02b: ireturn
      // 02c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02f: athrow
      // 030: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT Lme/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX;
      // 033: ldc2_w 4402787894511357
      // 036: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 069
      // 03e: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT Lme/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX;
      // 041: getfield me/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX.m$$O7pydT2T9oXyf1kcdaKQ7q6ZgrDt3AsL9r5EjEL1sLInwKOMUtvPYxIQgUxZZjuMcHPrq2IXPXKTCYCeSuNMzkjsAdmPaYy35 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 044: ldc2_w 5049318373131906
      // 047: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: checkcast java/lang/Boolean
      // 04f: ldc2_w 5457519418123953
      // 052: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ifeq 069
      // 05a: goto 061
      // 05d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 060: athrow
      // 061: bipush 1
      // 062: goto 06a
      // 065: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 068: athrow
      // 069: bipush 0
      // 06a: istore 3
      // 06b: aload 1
      // 06c: iload 3
      // 06d: invokedynamic test (Z)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (ZLnet/minecraft/item/ItemStack;)Z, (Lnet/minecraft/item/ItemStack;)Z ]
      // 072: bipush 1
      // 073: ldc2_w 3917193790075730
      // 076: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;ZJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: istore 4
      // 07d: iload 4
      // 07f: bipush -1
      // 080: if_icmpne 0ad
      // 083: aload 1
      // 084: getstatic net/minecraft/item/Items.field_8288 Lnet/minecraft/item/Item;
      // 087: if_acmpne 0ad
      // 08a: goto 091
      // 08d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 090: athrow
      // 091: iload 3
      // 092: ifne 0ad
      // 095: goto 09c
      // 098: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09b: athrow
      // 09c: aload 0
      // 09d: invokedynamic test (Lme/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$9CfHjbrlg3lojvzMCur3pT97wrs5DycHxtyGDkWIYydsdQHR12da1jLKeR7NhqPxNFjETsEDoDPgJQaA8s40JZucSUhtkV6u1 (Lnet/minecraft/item/ItemStack;)Z, (Lnet/minecraft/item/ItemStack;)Z ]
      // 0a2: bipush 1
      // 0a3: ldc2_w 3729034003762552
      // 0a6: invokedynamic H (Ljava/lang/Object;ZJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: istore 4
      // 0ad: iload 4
      // 0af: sipush 816
      // 0b2: ldc2_w 5346564941343372999
      // 0b5: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0b8: sipush 12500
      // 0bb: ldc2_w 1286122262577448213
      // 0be: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0c1: iushr
      // 0c2: sipush 31678
      // 0c5: ldc2_w 8613014825516519021
      // 0c8: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0cb: sipush 6187
      // 0ce: ldc2_w 463519446468079048
      // 0d1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0d4: ishl
      // 0d5: ior
      // 0d6: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d9: bipush 3
      // 0da: ishl
      // 0db: ixor
      // 0dc: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0df: sipush 29714
      // 0e2: ldc2_w 4517578973930176987
      // 0e5: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0e8: iand
      // 0e9: isub
      // 0ea: sipush 29652
      // 0ed: ldc2_w 3094816933561845308
      // 0f0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0f3: iushr
      // 0f4: sipush 31678
      // 0f7: ldc2_w 8613014825516519021
      // 0fa: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0fd: sipush 21563
      // 100: ldc2_w 4802541310438400465
      // 103: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 106: iushr
      // 107: sipush 31678
      // 10a: ldc2_w 8613014825516519021
      // 10d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 110: sipush 27805
      // 113: ldc2_w 1300317182108817746
      // 116: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 119: ishl
      // 11a: ior
      // 11b: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11e: bipush 3
      // 11f: ishl
      // 120: ixor
      // 121: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 124: sipush 28025
      // 127: ldc2_w 5078252963740506246
      // 12a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 12d: iand
      // 12e: isub
      // 12f: sipush 31981
      // 132: ldc2_w 6862440229181606146
      // 135: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 138: ishl
      // 139: ior
      // 13a: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13d: sipush 10936
      // 140: ldc2_w 892546820594540305
      // 143: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 146: iushr
      // 147: ixor
      // 148: if_icmpge 158
      // 14b: iload 4
      // 14d: bipush -1
      // 14e: if_icmpne 15e
      // 151: goto 158
      // 154: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 157: athrow
      // 158: bipush 0
      // 159: ireturn
      // 15a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15d: athrow
      // 15e: aload 0
      // 15f: iload 2
      // 160: ldc2_w 3463839209061879
      // 163: invokedynamic ð (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ifeq 198
      // 16b: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 16e: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 171: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 174: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 177: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 17a: getfield net/minecraft/screen/ScreenHandler.field_7763 I
      // 17d: iload 4
      // 17f: bipush 0
      // 180: getstatic net/minecraft/screen/slot/SlotActionType.field_7794 Lnet/minecraft/screen/slot/SlotActionType;
      // 183: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 186: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 189: ldc2_w 2788812997496718
      // 18c: invokedynamic ð (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: goto 26f
      // 194: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 197: athrow
      // 198: iload 4
      // 19a: iload 2
      // 19b: sipush 17863
      // 19e: ldc2_w 844074438174208034
      // 1a1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1a4: sipush 29503
      // 1a7: ldc2_w 3038344480625772227
      // 1aa: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1ad: iushr
      // 1ae: sipush 27305
      // 1b1: ldc2_w 7514920346641850203
      // 1b4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1b7: sipush 31540
      // 1ba: ldc2_w 4721292556421877445
      // 1bd: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1c0: ishl
      // 1c1: ior
      // 1c2: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c5: ixor
      // 1c6: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c9: sipush 28025
      // 1cc: ldc2_w 5078252963740506246
      // 1cf: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1d2: iand
      // 1d3: isub
      // 1d4: sipush 21563
      // 1d7: ldc2_w 4802541310438400465
      // 1da: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1dd: ishl
      // 1de: sipush 27305
      // 1e1: ldc2_w 7514920346641850203
      // 1e4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1e7: sipush 3105
      // 1ea: ldc2_w 6336167814314965447
      // 1ed: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1f0: iushr
      // 1f1: sipush 27305
      // 1f4: ldc2_w 7514920346641850203
      // 1f7: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1fa: sipush 28957
      // 1fd: ldc2_w 8057330648549967083
      // 200: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 203: ishl
      // 204: ior
      // 205: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 208: ixor
      // 209: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20c: sipush 28025
      // 20f: ldc2_w 5078252963740506246
      // 212: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 215: iand
      // 216: isub
      // 217: sipush 27805
      // 21a: ldc2_w 1300317182108817746
      // 21d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 220: iushr
      // 221: ior
      // 222: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 225: sipush 26884
      // 228: ldc2_w 1859669140438932650
      // 22b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 22e: ishl
      // 22f: ixor
      // 230: ldc2_w 4599060462761714
      // 233: invokedynamic H (IIJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: sipush 7117
      // 23b: ldc2_w 4159655519413251584
      // 23e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 241: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 244: sipush 28025
      // 247: ldc2_w 5078252963740506246
      // 24a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 24d: iand
      // 24e: ixor
      // 24f: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 252: sipush 25256
      // 255: ldc2_w 5543535127776221010
      // 258: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 25b: ishr
      // 25c: sipush 28025
      // 25f: ldc2_w 5078252963740506246
      // 262: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 265: iand
      // 266: isub
      // 267: ldc2_w 2667483774756151
      // 26a: invokedynamic H (IIIJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: bipush 1
      // 270: ireturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 param1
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
      // 001: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$9YjtKMmeUSGJqQFvTGiir2Va48nfZxcvpIM6YGsb8Os4RHA6w2d9TjaOahjlCH1op71pqQZyt3Of1Low2DoZu0nAYGKhx9WiF Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 004: aload 0
      // 005: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$kfEJ9Jj7j2GA02n4CAlcy6Pcgn56xBxrhsUlkfMlyyb3KuA7OH0TEAUQpw0oSqHsKnaVzMpjincburcIPDaW2M1r3oJRiskd6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 008: ldc2_w 5049318373131906
      // 00b: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010: checkcast java/lang/Integer
      // 013: ldc2_w 2588920171881102
      // 016: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: i2l
      // 01c: sipush 28672
      // 01f: ldc2_w 6740494713413551603
      // 022: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 025: sipush 26884
      // 028: ldc2_w 1859669140438932650
      // 02b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 02e: sipush 21563
      // 031: ldc2_w 4802541310438400465
      // 034: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 037: iand
      // 038: iushr
      // 039: sipush 24545
      // 03c: ldc2_w 5606542754838931989
      // 03f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 042: sipush 17967
      // 045: ldc2_w 3312144102105314263
      // 048: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 04b: sipush 26884
      // 04e: ldc2_w 1859669140438932650
      // 051: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 054: sipush 21563
      // 057: ldc2_w 4802541310438400465
      // 05a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 05d: iand
      // 05e: isub
      // 05f: ishl
      // 060: ior
      // 061: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 064: ixor
      // 065: ldc2_w 5640283001959954
      // 068: invokedynamic ð (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ifeq 093
      // 070: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 073: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 076: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 079: ldc2_w 5588968641884887
      // 07c: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w 5309528980361876
      // 084: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifne 098
      // 08c: goto 093
      // 08f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 092: athrow
      // 093: return
      // 094: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 097: athrow
      // 098: sipush 25890
      // 09b: ldc2_w 633993417185513716
      // 09e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0a1: bipush 5
      // 0a2: iushr
      // 0a3: sipush 28950
      // 0a6: ldc2_w 4194035520157959369
      // 0a9: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0ac: sipush 9995
      // 0af: ldc2_w 3935497613112546028
      // 0b2: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0b5: ishl
      // 0b6: ior
      // 0b7: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ba: sipush 21563
      // 0bd: ldc2_w 4802541310438400465
      // 0c0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0c3: ishl
      // 0c4: ixor
      // 0c5: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c8: sipush 28025
      // 0cb: ldc2_w 5078252963740506246
      // 0ce: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0d1: iand
      // 0d2: isub
      // 0d3: sipush 27475
      // 0d6: ldc2_w 3364708258594643605
      // 0d9: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0dc: iushr
      // 0dd: sipush 28950
      // 0e0: ldc2_w 4194035520157959369
      // 0e3: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0e6: bipush 5
      // 0e7: iushr
      // 0e8: sipush 28950
      // 0eb: ldc2_w 4194035520157959369
      // 0ee: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0f1: sipush 20201
      // 0f4: ldc2_w 4680410958344846147
      // 0f7: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0fa: ishl
      // 0fb: ior
      // 0fc: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ff: sipush 21563
      // 102: ldc2_w 4802541310438400465
      // 105: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 108: ishl
      // 109: ixor
      // 10a: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10d: sipush 28025
      // 110: ldc2_w 5078252963740506246
      // 113: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 116: iand
      // 117: isub
      // 118: sipush 9941
      // 11b: ldc2_w 5013567856268317467
      // 11e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 121: ishl
      // 122: ior
      // 123: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 126: sipush 13233
      // 129: ldc2_w 5713781309154887286
      // 12c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 12f: iushr
      // 130: ixor
      // 131: ldc2_w 5542410729760021
      // 134: invokedynamic H (IJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ifeq 15d
      // 13c: aload 0
      // 13d: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$vguOdKqnDh1Q0hEnXUYvOV7Bb00DBSZpgSWGv7CNxMFceZfLQynBrQAq81MPBKllvWX5VXiwZt1CrLdpNO87CoAmewroAVQ52 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 140: ldc2_w 5049318373131906
      // 143: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: checkcast java/lang/Boolean
      // 14b: ldc2_w 5457519418123953
      // 14e: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ifne 1a0
      // 156: goto 15d
      // 159: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15c: athrow
      // 15d: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 160: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 163: ldc2_w 3840416370475384
      // 166: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w 4520164140054818
      // 16e: invokedynamic ð (Ljava/lang/Object;J)D bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: dconst_0
      // 174: dcmpl
      // 175: ifle 1a5
      // 178: goto 17f
      // 17b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 17e: athrow
      // 17f: aload 0
      // 180: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$uqs0JWuJGQ9QjAchTQzyHPOJvu96g7snsdDwA9YeJjoyEfjiZivGxvHguJbyUufPyVzor6dwR7uPUd3oKPjeDR3piwELIznDV Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 183: ldc2_w 5049318373131906
      // 186: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: checkcast java/lang/Boolean
      // 18e: ldc2_w 5457519418123953
      // 191: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ifeq 1a5
      // 199: goto 1a0
      // 19c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19f: athrow
      // 1a0: return
      // 1a1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a4: athrow
      // 1a5: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.noslow Lme/mioclient/m$$0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb;
      // 1a8: sipush 4091
      // 1ab: ldc2_w 4115506812609813956
      // 1ae: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.c (IJ)J
      // 1b1: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b4: sipush 28025
      // 1b7: ldc2_w 5078252963740506246
      // 1ba: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1bd: iand
      // 1be: i2l
      // 1bf: lsub
      // 1c0: l2i
      // 1c1: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c4: sipush 13233
      // 1c7: ldc2_w 5713781309154887286
      // 1ca: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1cd: iushr
      // 1ce: sipush 28025
      // 1d1: ldc2_w 5078252963740506246
      // 1d4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1d7: iand
      // 1d8: sipush 28025
      // 1db: ldc2_w 5078252963740506246
      // 1de: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1e1: iand
      // 1e2: ixor
      // 1e3: sipush 13233
      // 1e6: ldc2_w 5713781309154887286
      // 1e9: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 1ec: ishl
      // 1ed: sipush 31275
      // 1f0: ldc2_w 428827103397193751
      // 1f3: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.c (IJ)J
      // 1f6: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f9: sipush 13233
      // 1fc: ldc2_w 5713781309154887286
      // 1ff: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 202: iushr
      // 203: sipush 28025
      // 206: ldc2_w 5078252963740506246
      // 209: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 20c: iand
      // 20d: i2l
      // 20e: lsub
      // 20f: l2i
      // 210: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 213: sipush 28025
      // 216: ldc2_w 5078252963740506246
      // 219: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 21c: iand
      // 21d: sipush 28025
      // 220: ldc2_w 5078252963740506246
      // 223: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 226: iand
      // 227: ixor
      // 228: ior
      // 229: ldc2_w 3285195474007128
      // 22c: invokedynamic ð (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ifne 239
      // 234: return
      // 235: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 238: athrow
      // 239: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 23c: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 23f: instanceof net/minecraft/client/gui/screen/ingame/HandledScreen
      // 242: istore 2
      // 243: bipush 0
      // 244: istore 3
      // 245: iload 3
      // 246: sipush 19582
      // 249: ldc2_w 6079525400188221824
      // 24c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 24f: sipush 28115
      // 252: ldc2_w 1993094009137682449
      // 255: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 258: iushr
      // 259: sipush 12555
      // 25c: ldc2_w 410164004761765086
      // 25f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 262: iand
      // 263: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 266: sipush 28912
      // 269: ldc2_w 9061587699048039685
      // 26c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 26f: iand
      // 270: ixor
      // 271: sipush 23022
      // 274: ldc2_w 1375621924075465735
      // 277: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 27a: ishl
      // 27b: sipush 17615
      // 27e: ldc2_w 6011211706918400261
      // 281: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 284: sipush 13233
      // 287: ldc2_w 5713781309154887286
      // 28a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 28d: iushr
      // 28e: sipush 28912
      // 291: ldc2_w 9061587699048039685
      // 294: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 297: iand
      // 298: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 29b: sipush 26884
      // 29e: ldc2_w 1859669140438932650
      // 2a1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2a4: iushr
      // 2a5: sipush 28912
      // 2a8: ldc2_w 9061587699048039685
      // 2ab: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2ae: iand
      // 2af: ixor
      // 2b0: sipush 13233
      // 2b3: ldc2_w 5713781309154887286
      // 2b6: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2b9: ishl
      // 2ba: ior
      // 2bb: sipush 17615
      // 2be: ldc2_w 6011211706918400261
      // 2c1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2c4: sipush 26884
      // 2c7: ldc2_w 1859669140438932650
      // 2ca: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2cd: iushr
      // 2ce: sipush 28912
      // 2d1: ldc2_w 9061587699048039685
      // 2d4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2d7: iand
      // 2d8: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2db: sipush 13233
      // 2de: ldc2_w 5713781309154887286
      // 2e1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2e4: iushr
      // 2e5: sipush 28912
      // 2e8: ldc2_w 9061587699048039685
      // 2eb: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2ee: iand
      // 2ef: ixor
      // 2f0: sipush 26884
      // 2f3: ldc2_w 1859669140438932650
      // 2f6: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 2f9: ishl
      // 2fa: ior
      // 2fb: sipush 17615
      // 2fe: ldc2_w 6011211706918400261
      // 301: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 304: sipush 28912
      // 307: ldc2_w 9061587699048039685
      // 30a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 30d: iand
      // 30e: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 311: sipush 23022
      // 314: ldc2_w 1375621924075465735
      // 317: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 31a: iushr
      // 31b: sipush 28912
      // 31e: ldc2_w 9061587699048039685
      // 321: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 324: iand
      // 325: ixor
      // 326: ior
      // 327: if_icmpge 412
      // 32a: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 32d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 330: ldc2_w 3132089167515918
      // 333: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: iload 3
      // 339: ldc2_w 3011383200710601
      // 33c: invokedynamic ð (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: astore 4
      // 343: aload 0
      // 344: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$tqyoXSxGSP1h5wZxw6yeUvXVgzzTUe6xah2aVqAHSz94bfNFn3iSUj3MCczUoscJ8L1Tp9UFOCAZ90YGE8sy8st0hVRS0tJoc Ljava/util/List;
      // 347: iload 3
      // 348: ldc2_w 4335312148420651
      // 34b: invokedynamic ð (Ljava/lang/Object;IJ)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: checkcast net/minecraft/item/Item
      // 353: astore 5
      // 355: aload 0
      // 356: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$GyKYxAqX0ovZi15xKSaDUG6YBd8A4M10v2LRgKFLnTzM2CQBCxMQFCsdw5n0QWksUHMLCKq8sUzGHHqfgL9S2ATgqtCxro2Xi Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 359: ldc2_w 5049318373131906
      // 35c: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: checkcast java/lang/Boolean
      // 364: ldc2_w 5457519418123953
      // 367: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: ifeq 3f4
      // 36f: aload 4
      // 371: ldc2_w 5309528980361876
      // 374: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: ifeq 3f4
      // 37c: goto 383
      // 37f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 382: athrow
      // 383: aload 5
      // 385: getstatic net/minecraft/item/Items.field_8162 Lnet/minecraft/item/Item;
      // 388: if_acmpeq 3f4
      // 38b: goto 392
      // 38e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 391: athrow
      // 392: iload 2
      // 393: ifne 3f4
      // 396: goto 39d
      // 399: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 39c: athrow
      // 39d: aload 5
      // 39f: ldc2_w 5372024496462515
      // 3a2: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: bipush 1
      // 3a8: if_icmpne 3f4
      // 3ab: goto 3b2
      // 3ae: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3b1: athrow
      // 3b2: aload 0
      // 3b3: aload 5
      // 3b5: iload 3
      // 3b6: ldc2_w 5113250626152946
      // 3b9: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ifeq 3f4
      // 3c1: goto 3c8
      // 3c4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3c7: athrow
      // 3c8: aload 0
      // 3c9: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$9YjtKMmeUSGJqQFvTGiir2Va48nfZxcvpIM6YGsb8Os4RHA6w2d9TjaOahjlCH1op71pqQZyt3Of1Low2DoZu0nAYGKhx9WiF Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 3cc: sipush 8402
      // 3cf: ldc2_w 5825061813075154176
      // 3d2: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 3d5: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3d8: bipush 2
      // 3d9: ishl
      // 3da: ixor
      // 3db: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3de: bipush 1
      // 3df: iushr
      // 3e0: ixor
      // 3e1: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3e4: bipush 1
      // 3e5: ishl
      // 3e6: ixor
      // 3e7: ldc2_w 2821393935840939
      // 3ea: invokedynamic ð (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: return
      // 3f0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3f3: athrow
      // 3f4: aload 0
      // 3f5: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$tqyoXSxGSP1h5wZxw6yeUvXVgzzTUe6xah2aVqAHSz94bfNFn3iSUj3MCczUoscJ8L1Tp9UFOCAZ90YGE8sy8st0hVRS0tJoc Ljava/util/List;
      // 3f8: iload 3
      // 3f9: aload 4
      // 3fb: ldc2_w 4697734179952126
      // 3fe: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ldc2_w 4099994134375765
      // 406: invokedynamic ð (Ljava/lang/Object;ILjava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: pop
      // 40c: iinc 3 1
      // 40f: goto 245
      // 412: iload 2
      // 413: ifeq 42e
      // 416: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 419: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 41c: instanceof net/minecraft/client/gui/screen/ingame/InventoryScreen
      // 41f: ifne 42e
      // 422: goto 429
      // 425: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 428: athrow
      // 429: return
      // 42a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 42d: athrow
      // 42e: bipush 0
      // 42f: istore 3
      // 430: iload 3
      // 431: sipush 13716
      // 434: ldc2_w 4884797434056245365
      // 437: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 43a: sipush 13233
      // 43d: ldc2_w 5713781309154887286
      // 440: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 443: iushr
      // 444: sipush 28025
      // 447: ldc2_w 5078252963740506246
      // 44a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 44d: iand
      // 44e: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 451: sipush 13233
      // 454: ldc2_w 5713781309154887286
      // 457: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 45a: iushr
      // 45b: sipush 28025
      // 45e: ldc2_w 5078252963740506246
      // 461: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 464: iand
      // 465: ixor
      // 466: sipush 13233
      // 469: ldc2_w 5713781309154887286
      // 46c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 46f: ishl
      // 470: sipush 12101
      // 473: ldc2_w 3991959825880423061
      // 476: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 479: sipush 28025
      // 47c: ldc2_w 5078252963740506246
      // 47f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 482: iand
      // 483: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 486: sipush 28025
      // 489: ldc2_w 5078252963740506246
      // 48c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 48f: iand
      // 490: isub
      // 491: sipush 28025
      // 494: ldc2_w 5078252963740506246
      // 497: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 49a: iand
      // 49b: ior
      // 49c: if_icmpge 553
      // 49f: aload 0
      // 4a0: iload 3
      // 4a1: sipush 18306
      // 4a4: ldc2_w 6676590441202348654
      // 4a7: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4aa: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4ad: bipush 2
      // 4ae: ishl
      // 4af: ixor
      // 4b0: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4b3: bipush 1
      // 4b4: iushr
      // 4b5: ixor
      // 4b6: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4b9: bipush 1
      // 4ba: ishl
      // 4bb: ixor
      // 4bc: ldc2_w 4772025308786481
      // 4bf: invokedynamic ð (Ljava/lang/Object;IIJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: ifne 4d5
      // 4c7: goto 4ce
      // 4ca: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4cd: athrow
      // 4ce: goto 54d
      // 4d1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4d4: athrow
      // 4d5: aload 0
      // 4d6: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$9YjtKMmeUSGJqQFvTGiir2Va48nfZxcvpIM6YGsb8Os4RHA6w2d9TjaOahjlCH1op71pqQZyt3Of1Low2DoZu0nAYGKhx9WiF Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 4d9: sipush 11639
      // 4dc: ldc2_w 6257308787142727818
      // 4df: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4e2: sipush 13233
      // 4e5: ldc2_w 5713781309154887286
      // 4e8: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4eb: iushr
      // 4ec: sipush 28025
      // 4ef: ldc2_w 5078252963740506246
      // 4f2: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4f5: iand
      // 4f6: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4f9: sipush 13233
      // 4fc: ldc2_w 5713781309154887286
      // 4ff: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 502: iushr
      // 503: sipush 28025
      // 506: ldc2_w 5078252963740506246
      // 509: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 50c: iand
      // 50d: ixor
      // 50e: sipush 13233
      // 511: ldc2_w 5713781309154887286
      // 514: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 517: ishl
      // 518: sipush 16431
      // 51b: ldc2_w 8879724302155707893
      // 51e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 521: sipush 28025
      // 524: ldc2_w 5078252963740506246
      // 527: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 52a: iand
      // 52b: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 52e: sipush 28025
      // 531: ldc2_w 5078252963740506246
      // 534: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 537: iand
      // 538: isub
      // 539: sipush 28025
      // 53c: ldc2_w 5078252963740506246
      // 53f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 542: iand
      // 543: ior
      // 544: ldc2_w 2821393935840939
      // 547: invokedynamic ð (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: return
      // 54d: iinc 3 1
      // 550: goto 430
      // 553: return
   }

   public boolean m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 2
      // 02: iload 2
      // 03: sipush 23930
      // 06: ldc2_w 2148478621813041342
      // 09: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 0c: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12: bipush 1
      // 13: ishl
      // 14: ixor
      // 15: ixor
      // 16: bipush 3
      // 17: iushr
      // 18: sipush 7687
      // 1b: ldc2_w 5535267638691507178
      // 1e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 21: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27: bipush 1
      // 28: ishl
      // 29: ixor
      // 2a: ixor
      // 2b: sipush 19463
      // 2e: ldc2_w 7850358709241444862
      // 31: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 34: ishl
      // 35: ior
      // 36: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3c: bipush 1
      // 3d: iushr
      // 3e: ixor
      // 3f: ixor
      // 40: if_icmpge 86
      // 43: iload 2
      // 44: iload 1
      // 45: if_icmpne 56
      // 48: goto 4f
      // 4b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4e: athrow
      // 4f: goto 80
      // 52: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 55: athrow
      // 56: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 59: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5c: ldc2_w 3132089167515918
      // 5f: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 2
      // 65: ldc2_w 3011383200710601
      // 68: invokedynamic ð (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: astore 3
      // 6e: aload 3
      // 6f: ldc2_w 5309528980361876
      // 72: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ifeq 80
      // 7a: bipush 0
      // 7b: ireturn
      // 7c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7f: athrow
      // 80: iinc 2 1
      // 83: goto 02
      // 86: bipush 1
      // 87: ireturn
   }

   public static String m$$X4OOFcn1RUV87P4Ts0jMoYeqKySvsyyrqR62CoHMLWWINNsBmLX2OMakZeeXUY0o0W2H1jjthAcDSHPDx6z0mwn49pZ1CcCvO(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-30, -123, 60, -108, 90, -47, 84, -88, 126, -24, 68, 27, -59, 27, 36, 12, -88, 78, -59};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$QvRaL3MEcHB7Zw6LGTIHIgvyXHcz8dO9xk0sWjrde2rwFR60mWOLQMrTPpwb4OJmQcdBNqDjLnGqj0kB8VPJVjAK0CML3JdS2(Item param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: getstatic net/minecraft/item/Items.field_8367 Lnet/minecraft/item/Item;
      // 04: if_acmpeq 15
      // 07: aload 1
      // 08: getstatic net/minecraft/item/Items.field_8463 Lnet/minecraft/item/Item;
      // 0b: if_acmpne 1d
      // 0e: goto 15
      // 11: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14: athrow
      // 15: bipush 1
      // 16: goto 1e
      // 19: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c: athrow
      // 1d: bipush 0
      // 1e: ireturn
   }

   public boolean m$$9CfHjbrlg3lojvzMCur3pT97wrs5DycHxtyGDkWIYydsdQHR12da1jLKeR7NhqPxNFjETsEDoDPgJQaA8s40JZucSUhtkV6u1(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 3132089167515918
      // 009: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: iload 1
      // 00f: ldc2_w 3011383200710601
      // 012: invokedynamic ð (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: astore 3
      // 018: aload 0
      // 019: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$Zyip9YPqqJUctbBoKM18vt1sA1kD2cBwmFVjA620JpZpnlQvZh6zVDnPk84Y0sOo7xbifucFmyRxObIfZChMXJsfLbQD8cV5l Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 01c: ldc2_w 5049318373131906
      // 01f: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 027: aload 3
      // 028: ldc2_w 4697734179952126
      // 02b: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 0
      // 031: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$GAQCjLYDPpVewuzWnW4z1R84I9jUG4PEbUKW2rTAgIKgEbebCNi81Npi9NFOI2sf5oAGLG47TuBOd75rustmOKF3Fgac8uH5E Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 034: ldc2_w 5049318373131906
      // 037: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: checkcast java/util/Collection
      // 03f: ldc2_w 3742906459025820
      // 042: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifne 050
      // 04a: bipush 0
      // 04b: ireturn
      // 04c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 04f: athrow
      // 050: aload 0
      // 051: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$Nbd2w4TiXDQHygkn020CPVHj0ZognB4xHnUFLIsxHIHkNyEtJv8uYxQURiXKIQLl68dkyfEiGMOO1NPDeiDXsLCBu07dzzAsA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 054: ldc2_w 5049318373131906
      // 057: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: checkcast java/lang/Integer
      // 05f: ldc2_w 2588920171881102
      // 062: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: i2f
      // 068: sipush 24299
      // 06b: ldc2_w 1934863203178507072
      // 06e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 071: iload 2
      // 072: bipush 3
      // 073: ishl
      // 074: ixor
      // 075: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 078: sipush 26884
      // 07b: ldc2_w 1859669140438932650
      // 07e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 081: iushr
      // 082: iadd
      // 083: iload 2
      // 084: ixor
      // 085: ldc2_w 4851565842499224
      // 088: invokedynamic H (IJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 090: isub
      // 091: ldc2_w 4863755564314082
      // 094: invokedynamic H (IJ)F bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: fdiv
      // 09a: fstore 4
      // 09c: aload 3
      // 09d: ldc2_w 5309528980361876
      // 0a0: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifne 0f3
      // 0a8: aload 3
      // 0a9: ldc2_w 4697734179952126
      // 0ac: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: getstatic net/minecraft/item/Items.field_8162 Lnet/minecraft/item/Item;
      // 0b4: if_acmpeq 0f3
      // 0b7: goto 0be
      // 0ba: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0bd: athrow
      // 0be: aload 3
      // 0bf: ldc2_w 4457903400510116
      // 0c2: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ifeq 0f3
      // 0ca: goto 0d1
      // 0cd: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d0: athrow
      // 0d1: aload 3
      // 0d2: ldc2_w 2729369901160915
      // 0d5: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: i2f
      // 0db: aload 3
      // 0dc: ldc2_w 3980944284422530
      // 0df: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: i2f
      // 0e5: fdiv
      // 0e6: fload 4
      // 0e8: fcmpl
      // 0e9: iflt 0f9
      // 0ec: goto 0f3
      // 0ef: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f2: athrow
      // 0f3: bipush 0
      // 0f4: ireturn
      // 0f5: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f8: athrow
      // 0f9: aconst_null
      // 0fa: astore 5
      // 0fc: sipush 22772
      // 0ff: bipush -1
      // 100: istore 6
      // 102: ldc2_w 2723585379766856995
      // 105: bipush 0
      // 106: istore 7
      // 108: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 10b: iload 2
      // 10c: bipush 4
      // 10d: iushr
      // 10e: ixor
      // 10f: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 112: bipush -1
      // 113: ixor
      // 114: bipush 2
      // 115: ishl
      // 116: isub
      // 117: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: iload 2
      // 11b: iand
      // 11c: ixor
      // 11d: istore 8
      // 11f: iload 8
      // 121: sipush 28914
      // 124: ldc2_w 8170767613279782194
      // 127: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 12a: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12d: bipush 4
      // 12e: ishl
      // 12f: ixor
      // 130: iload 2
      // 131: iadd
      // 132: bipush 5
      // 133: iushr
      // 134: sipush 24661
      // 137: ldc2_w 3004794720167876090
      // 13a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 13d: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 140: bipush 4
      // 141: ishl
      // 142: ixor
      // 143: iload 2
      // 144: iadd
      // 145: sipush 20201
      // 148: ldc2_w 4680410958344846147
      // 14b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 14e: ishl
      // 14f: ior
      // 150: iload 2
      // 151: sipush 26884
      // 154: ldc2_w 1859669140438932650
      // 157: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 15a: iushr
      // 15b: ixor
      // 15c: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 15f: isub
      // 160: if_icmpge 1d3
      // 163: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 166: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 169: ldc2_w 3132089167515918
      // 16c: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: iload 8
      // 173: ldc2_w 3011383200710601
      // 176: invokedynamic ð (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: astore 9
      // 17d: aload 9
      // 17f: aload 3
      // 180: ldc2_w 3198963406754150
      // 183: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: istore 10
      // 18a: aload 9
      // 18c: ldc2_w 5309528980361876
      // 18f: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ifne 1cd
      // 197: iload 10
      // 199: ifne 1aa
      // 19c: goto 1a3
      // 19f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a2: athrow
      // 1a3: goto 1cd
      // 1a6: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a9: athrow
      // 1aa: aload 9
      // 1ac: ldc2_w 2729369901160915
      // 1af: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: iload 7
      // 1b6: if_icmple 1cd
      // 1b9: iload 8
      // 1bb: istore 6
      // 1bd: aload 9
      // 1bf: astore 5
      // 1c1: aload 9
      // 1c3: ldc2_w 2729369901160915
      // 1c6: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: istore 7
      // 1cd: iinc 8 1
      // 1d0: goto 11f
      // 1d3: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw Lme/mioclient/m$$rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV;
      // 1d6: ldc2_w 4402787894511357
      // 1d9: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ifeq 2d9
      // 1e1: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1e4: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 1e7: instanceof net/minecraft/client/gui/screen/ingame/InventoryScreen
      // 1ea: ifne 2d9
      // 1ed: goto 1f4
      // 1f0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1f3: athrow
      // 1f4: bipush 0
      // 1f5: istore 8
      // 1f7: iload 8
      // 1f9: sipush 8725
      // 1fc: ldc2_w 8990507858851764173
      // 1ff: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 202: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 205: iload 2
      // 206: ixor
      // 207: iadd
      // 208: bipush 2
      // 209: sipush 29855
      // 20c: ldc2_w 1656594806880059771
      // 20f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 212: iadd
      // 213: ixor
      // 214: sipush 22498
      // 217: ldc2_w 3296402839130399234
      // 21a: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 21d: iushr
      // 21e: sipush 3508
      // 221: ldc2_w 3712966539866847327
      // 224: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 227: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22a: iload 2
      // 22b: ixor
      // 22c: iadd
      // 22d: bipush 2
      // 22e: sipush 29855
      // 231: ldc2_w 1656594806880059771
      // 234: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 237: iadd
      // 238: ixor
      // 239: sipush 17827
      // 23c: ldc2_w 5941044028072980594
      // 23f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 242: ishl
      // 243: ior
      // 244: iload 2
      // 245: sipush 29855
      // 248: ldc2_w 1656594806880059771
      // 24b: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 24e: ishl
      // 24f: isub
      // 250: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 253: bipush 2
      // 254: iushr
      // 255: ixor
      // 256: if_icmpgt 2d9
      // 259: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 25c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 25f: getfield net/minecraft/client/network/ClientPlayerEntity.field_7498 Lnet/minecraft/screen/PlayerScreenHandler;
      // 262: ldc2_w 4054997084191503
      // 265: invokedynamic ð (Ljava/lang/Object;J)Lnet/minecraft/inventory/RecipeInputInventory; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc2_w 3361518043727731
      // 26d: invokedynamic ð (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: iload 8
      // 274: ldc2_w 4335312148420651
      // 277: invokedynamic ð (Ljava/lang/Object;IJ)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: checkcast net/minecraft/item/ItemStack
      // 27f: astore 9
      // 281: aload 9
      // 283: aload 3
      // 284: ldc2_w 3198963406754150
      // 287: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: istore 10
      // 28e: aload 9
      // 290: ldc2_w 5309528980361876
      // 293: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: ifne 2d3
      // 29b: iload 10
      // 29d: ifne 2ae
      // 2a0: goto 2a7
      // 2a3: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a6: athrow
      // 2a7: goto 2d3
      // 2aa: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2ad: athrow
      // 2ae: aload 9
      // 2b0: ldc2_w 2729369901160915
      // 2b3: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: iload 7
      // 2ba: if_icmple 2d3
      // 2bd: iload 8
      // 2bf: bipush 1
      // 2c0: iadd
      // 2c1: istore 6
      // 2c3: aload 9
      // 2c5: astore 5
      // 2c7: aload 9
      // 2c9: ldc2_w 2729369901160915
      // 2cc: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: istore 7
      // 2d3: iinc 8 1
      // 2d6: goto 1f7
      // 2d9: iload 6
      // 2db: bipush -1
      // 2dc: if_icmpeq 5c3
      // 2df: aload 5
      // 2e1: ldc2_w 3980944284422530
      // 2e4: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: istore 8
      // 2eb: iload 7
      // 2ed: i2d
      // 2ee: iload 8
      // 2f0: i2f
      // 2f1: fload 4
      // 2f3: fmul
      // 2f4: f2d
      // 2f5: sipush 4149
      // 2f8: ldc2_w 2335030823718535694
      // 2fb: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.c (IJ)J
      // 2fe: ldc2_w 4980606050348474
      // 301: invokedynamic H (JJ)D bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: dmul
      // 307: dcmpl
      // 308: ifgt 319
      // 30b: iload 7
      // 30d: iload 8
      // 30f: if_icmpne 321
      // 312: goto 319
      // 315: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 318: athrow
      // 319: bipush 1
      // 31a: goto 322
      // 31d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 320: athrow
      // 321: bipush 0
      // 322: istore 9
      // 324: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 327: bipush 1
      // 328: sipush 21416
      // 32b: ldc2_w 5761070232905672280
      // 32e: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 331: sipush 23893
      // 334: ldc2_w 397330602772752637
      // 337: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 33a: ixor
      // 33b: bipush 5
      // 33c: iushr
      // 33d: sipush 30941
      // 340: ldc2_w 7961640588877188369
      // 343: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 346: sipush 9654
      // 349: ldc2_w 2716341478495621237
      // 34c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 34f: ixor
      // 350: sipush 20201
      // 353: ldc2_w 4680410958344846147
      // 356: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 359: ishl
      // 35a: ior
      // 35b: iload 2
      // 35c: bipush 3
      // 35d: iand
      // 35e: iadd
      // 35f: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 362: bipush 2
      // 363: sipush 26884
      // 366: ldc2_w 1859669140438932650
      // 369: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 36c: ishl
      // 36d: iand
      // 36e: ixor
      // 36f: iload 2
      // 370: bipush 1
      // 371: sipush 13233
      // 374: ldc2_w 5713781309154887286
      // 377: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 37a: ishl
      // 37b: iand
      // 37c: isub
      // 37d: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 380: bipush 1
      // 381: sipush 23022
      // 384: ldc2_w 1375621924075465735
      // 387: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 38a: ishl
      // 38b: iand
      // 38c: ixor
      // 38d: ldc2_w 3027753457932152
      // 390: invokedynamic ð (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: aload 0
      // 396: getfield me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.m$$fYFxf81lnC8iO4aStEYrR7PZY7uxax2sKz5NdriOUWZnqYpH2TjHMFq7YyKWPs4F7q879iNByXy1NkLApCuHzjnlpNCmKB6H2 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 399: ldc2_w 5049318373131906
      // 39c: invokedynamic ð (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: checkcast java/lang/Boolean
      // 3a4: ldc2_w 5457519418123953
      // 3a7: invokedynamic ð (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ifeq 3db
      // 3af: iload 7
      // 3b1: bipush 1
      // 3b2: if_icmpeq 3db
      // 3b5: goto 3bc
      // 3b8: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3bb: athrow
      // 3bc: aload 3
      // 3bd: ldc2_w 3980944284422530
      // 3c0: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: aload 3
      // 3c6: ldc2_w 2729369901160915
      // 3c9: invokedynamic ð (Ljava/lang/Object;J)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: isub
      // 3cf: iload 7
      // 3d1: if_icmpgt 543
      // 3d4: goto 3db
      // 3d7: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3da: athrow
      // 3db: sipush 17011
      // 3de: ldc2_w 3289808625501763496
      // 3e1: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 3e4: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3e7: iload 2
      // 3e8: iadd
      // 3e9: ixor
      // 3ea: sipush 21563
      // 3ed: ldc2_w 4802541310438400465
      // 3f0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 3f3: iushr
      // 3f4: sipush 2571
      // 3f7: ldc2_w 3761581338418757599
      // 3fa: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 3fd: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 400: iload 2
      // 401: iadd
      // 402: ixor
      // 403: sipush 27805
      // 406: ldc2_w 1300317182108817746
      // 409: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 40c: ishl
      // 40d: ior
      // 40e: iload 2
      // 40f: ixor
      // 410: bipush 3
      // 411: iushr
      // 412: sipush 2571
      // 415: ldc2_w 3761581338418757599
      // 418: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 41b: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 41e: iload 2
      // 41f: iadd
      // 420: ixor
      // 421: sipush 21563
      // 424: ldc2_w 4802541310438400465
      // 427: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 42a: iushr
      // 42b: sipush 2571
      // 42e: ldc2_w 3761581338418757599
      // 431: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 434: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 437: iload 2
      // 438: iadd
      // 439: ixor
      // 43a: sipush 27805
      // 43d: ldc2_w 1300317182108817746
      // 440: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 443: ishl
      // 444: ior
      // 445: iload 2
      // 446: ixor
      // 447: sipush 5754
      // 44a: ldc2_w 5463012932973798273
      // 44d: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 450: ishl
      // 451: ior
      // 452: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 455: ixor
      // 456: ldc2_w 3636162648061447
      // 459: invokedynamic H (IJ)Z bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: ifeq 47d
      // 461: goto 468
      // 464: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 467: athrow
      // 468: iload 6
      // 46a: bipush 0
      // 46b: getstatic net/minecraft/screen/slot/SlotActionType.field_7794 Lnet/minecraft/screen/slot/SlotActionType;
      // 46e: ldc2_w 4196013761083499
      // 471: invokedynamic H (IILjava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: goto 59a
      // 479: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 47c: athrow
      // 47d: iload 9
      // 47f: ifeq 497
      // 482: iload 6
      // 484: iload 1
      // 485: getstatic net/minecraft/screen/slot/SlotActionType.field_7791 Lnet/minecraft/screen/slot/SlotActionType;
      // 488: ldc2_w 4196013761083499
      // 48b: invokedynamic H (IILjava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: goto 59a
      // 493: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 496: athrow
      // 497: iload 6
      // 499: iload 1
      // 49a: sipush 15561
      // 49d: ldc2_w 1360257849268177154
      // 4a0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4a3: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a6: iload 2
      // 4a7: iadd
      // 4a8: ixor
      // 4a9: sipush 21563
      // 4ac: ldc2_w 4802541310438400465
      // 4af: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4b2: iushr
      // 4b3: sipush 22589
      // 4b6: ldc2_w 7001998543745019381
      // 4b9: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4bc: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4bf: iload 2
      // 4c0: iadd
      // 4c1: ixor
      // 4c2: sipush 27805
      // 4c5: ldc2_w 1300317182108817746
      // 4c8: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4cb: ishl
      // 4cc: ior
      // 4cd: iload 2
      // 4ce: ixor
      // 4cf: bipush 3
      // 4d0: iushr
      // 4d1: sipush 22589
      // 4d4: ldc2_w 7001998543745019381
      // 4d7: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4da: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4dd: iload 2
      // 4de: iadd
      // 4df: ixor
      // 4e0: sipush 21563
      // 4e3: ldc2_w 4802541310438400465
      // 4e6: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4e9: iushr
      // 4ea: sipush 22589
      // 4ed: ldc2_w 7001998543745019381
      // 4f0: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 4f3: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4f6: iload 2
      // 4f7: iadd
      // 4f8: ixor
      // 4f9: sipush 27805
      // 4fc: ldc2_w 1300317182108817746
      // 4ff: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 502: ishl
      // 503: ior
      // 504: iload 2
      // 505: ixor
      // 506: sipush 5754
      // 509: ldc2_w 5463012932973798273
      // 50c: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 50f: ishl
      // 510: ior
      // 511: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 514: ixor
      // 515: ldc2_w 4599060462761714
      // 518: invokedynamic H (IIJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: sipush 30698
      // 520: ldc2_w 925414330964329011
      // 523: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 526: iload 2
      // 527: bipush 4
      // 528: iushr
      // 529: ixor
      // 52a: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 52d: bipush -1
      // 52e: ixor
      // 52f: bipush 2
      // 530: ishl
      // 531: isub
      // 532: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 535: iload 2
      // 536: iand
      // 537: ixor
      // 538: ldc2_w 2667483774756151
      // 53b: invokedynamic H (IIIJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: goto 59a
      // 543: iload 6
      // 545: bipush 0
      // 546: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 549: ldc2_w 4196013761083499
      // 54c: invokedynamic H (IILjava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: iload 6
      // 553: bipush 1
      // 554: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 557: ldc2_w 4196013761083499
      // 55a: invokedynamic H (IILjava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: iload 1
      // 560: sipush 5272
      // 563: ldc2_w 7799600342285567654
      // 566: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.c (IJ)J
      // 569: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 56c: sipush 26884
      // 56f: ldc2_w 1859669140438932650
      // 572: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 575: ishl
      // 576: i2l
      // 577: lxor
      // 578: iload 2
      // 579: sipush 26884
      // 57c: ldc2_w 1859669140438932650
      // 57f: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 582: iushr
      // 583: i2l
      // 584: lxor
      // 585: l2i
      // 586: ldc2_w 4599060462761714
      // 589: invokedynamic H (IIJ)I bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58e: bipush 0
      // 58f: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 592: ldc2_w 4196013761083499
      // 595: invokedynamic H (IILjava/lang/Object;J)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 59d: bipush 0
      // 59e: sipush 16107
      // 5a1: ldc2_w 2820668889278417718
      // 5a4: invokestatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.b (IJ)I
      // 5a7: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5aa: iload 2
      // 5ab: bipush -1
      // 5ac: ixor
      // 5ad: iand
      // 5ae: isub
      // 5af: iload 2
      // 5b0: bipush -1
      // 5b1: ixor
      // 5b2: ixor
      // 5b3: getstatic me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5b6: iload 2
      // 5b7: iand
      // 5b8: isub
      // 5b9: ldc2_w 3027753457932152
      // 5bc: invokedynamic ð (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$IJfsvxfA1qvVmNjcnZfx3VE1YocRWwcIMwYrBheLWtDm8s75SArFqW6l58NSYimfI4QUjNbnWWNwANX8QgJZ1C44tG4DXX8Wo.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c1: bipush 1
      // 5c2: ireturn
      // 5c3: bipush 0
      // 5c4: ireturn
   }
}
