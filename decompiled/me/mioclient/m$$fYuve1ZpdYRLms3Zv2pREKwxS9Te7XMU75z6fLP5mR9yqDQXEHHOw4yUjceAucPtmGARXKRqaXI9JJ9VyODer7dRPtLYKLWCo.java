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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZE9Ndgp6bmoaClc0bwEjfETLbLbvC54HRhT42bvwOY0rrhLDXpepLVAaXkivlO1Atz8Saii0Tv024r8rJCGhnEzi0S7HJksnV;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo
   extends I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$La3Pca8JYovHraWREHDshXXTLsjKvy6OmGrj1nEzCpYb9XvAE7KpEdDp25ow6bS9vynpsyAgg9kfhm6RzklkLEfMCePpwnI1I;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$nLIgvzqxda5Go5skbMp27V4ZVggCqOK85MKOmmec8ZgpwFRV7xWp1vZwjpSlTuECeYbOT6bmqhYsFHeOsGnJ82kaNEVVHaxvF;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$sWg65r7ZA7rPdHfYvc2sKgkfEir8ZVqESqne8suyzRUL9k1C5ghnZsdvzP9sIGJGJTfVSHBntyQSlBcmeSUaCcpUf7U5kiPHa;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Ew18fEBziMib0iLEZwWu4clYmUIwVJViAEEPDaQFpgdt7GJvEwbtJfVFI5wuDFPVLuUii3naxsbcbNSKw1CGimVapuDRzrXae;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$HMNR2zT00x9LobjFsidGach9ADK0ZLOShBYvx1FQVxVMdIiSnkSi7idBMvuCFtDvrcir07VVJkAGuTFb9Y9SrYJZnyXPErCu2;
   public boolean m$$0x9ioYysqCEEdapSyLAMQqLgGkro8dtsZGWPkLUcSPyw0AGAULTTYUEJf097C1QkI3L5TanUu2mttH4ON2yTanAkx6HDz8pa0;
   public boolean m$$foTfW3hCxKHwybntXVLXpIXYAGATICRrRacQa0FUl2WjhFPkHHspnKpVqshUFrTapdtRrtFhaG3mXrG7Bxk40MV41LfU2B9Xg;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] g;
   public static final String[] h;
   public static final long[] i;
   public static final Integer[] j;
   public static final long[] o;
   public static final Long[] p;
   public static final Object[] q = new Object[159];
   public static final String[] r = new String[159];

   public m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo() {
      super(
         d(28033, -13621),
         d(28034, -16681),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI,
         new String[]{d(28032, -15753)}
      );
      g<"µ">(this, 5457981301381574L);
      this.m$$HMNR2zT00x9LobjFsidGach9ADK0ZLOShBYvx1FQVxVMdIiSnkSi7idBMvuCFtDvrcir07VVJkAGuTFb9Y9SrYJZnyXPErCu2 = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      g<"ã">(
         this,
         true,
         (
                  ~(
                           (
                                 c(9377, 7062484489798961501L) >>> c(26086, 6507361727493244993L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                              )
                              & c(24023, 7642057230352625667L)
                        )
                        + 1
                     & c(24023, 7642057230352625667L)
               )
               << c(26086, 6507361727493244993L)
            | (
                  c(30808, 7977075943931057645L) & c(24023, 7642057230352625667L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> c(26086, 6507361727493244993L)
                        & c(24023, 7642057230352625667L)
               )
               & c(24023, 7642057230352625667L),
         8155790738366330L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      g();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"ca8T3fo275xM0yyxLX8t",1984057001>())
         .length();
      char var17 = '\b';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 40;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 40;
               var10006 = var22;
            } else {
               var42 = 40;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 40;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 116;
                  case 1 -> 44;
                  case 2 -> 15;
                  case 3 -> 21;
                  case 4 -> 79;
                  case 5 -> 105;
                  default -> 22;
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
            g = var21;
            h = new String[3];
            long var8 = 60119260389871096L;
            long[] var14 = new long[105];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"WPiMQpS3iHWBL2Pts9GF",1781347591>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"WgIvZeSsELgkJw1CWayU",73519780>()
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
                           i = var14;
                           j = new Integer[105];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = c(
                              28712, 4457980216789671417L
                           );
                           long var0 = 409076981647570652L;
                           long[] var6 = new long[21];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"vy0N70qUOARLN2SOSZie",1482720>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"dtTpvDzdoIezMfbjd6Hu",599047443>()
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
                                          o = var6;
                                          p = new Long[21];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = g<"µ">(
                                             d(19804, 8908851750099747323L), 10109558637742089L
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"r4ONLV6EiuSmJO1koEed",526268658>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"WeMSeTa8EDIkEP81MB5S",972423031>()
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

                        var13 = (var12 = (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"17NR4tp9TUiGfVtR49St",1788724683>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4<"aLx84hN9emNcIrKoTukY",2136497552>()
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

   public static Method B(long var0) {
      int var2 = y(var0);
      Object var3 = q[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = r[var2];
         int var5 = var4.indexOf(8);
         Class var6 = z(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = z(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = m(var21, var8, var13, var11, var12);
            if (var24 != null) {
               q[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = z(373274940869954L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = n(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     q[var2] = var17;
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
               var21 = z(373274940869954L);
            }
         }
      }
   }

   public static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28138;
      if (j[var3] == null) {
         j[var3] = (int)(i[var3] ^ var1);
      }

      return j[var3];
   }

   public static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static String d(int var0, int var1) {
      int var2 = (var0 ^ 28032) & 65535;
      if (h[var2] == null) {
         char[] var3 = g[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 248;
            case 1 -> 199;
            case 2 -> 190;
            case 3 -> 68;
            case 4 -> 27;
            case 5 -> 56;
            case 6 -> 240;
            case 7 -> 244;
            case 8 -> 69;
            case 9 -> 75;
            case 10 -> 110;
            case 11 -> 59;
            case 12 -> 143;
            case 13 -> 39;
            case 14 -> 235;
            case 15 -> 89;
            case 16 -> 51;
            case 17 -> 192;
            case 18 -> 140;
            case 19 -> 177;
            case 20 -> 216;
            case 21 -> 233;
            case 22 -> 215;
            case 23 -> 67;
            case 24 -> 50;
            case 25 -> 7;
            case 26 -> 224;
            case 27 -> 223;
            case 28 -> 72;
            case 29 -> 217;
            case 30 -> 154;
            case 31 -> 16;
            case 32 -> 90;
            case 33 -> 37;
            case 34 -> 163;
            case 35 -> 129;
            case 36 -> 254;
            case 37 -> 23;
            case 38 -> 116;
            case 39 -> 178;
            case 40 -> 61;
            case 41 -> 84;
            case 42 -> 155;
            case 43 -> 48;
            case 44 -> 119;
            case 45 -> 106;
            case 46 -> 80;
            case 47 -> 220;
            case 48 -> 125;
            case 49 -> 245;
            case 50 -> 60;
            case 51 -> 139;
            case 52 -> 103;
            case 53 -> 40;
            case 54 -> 38;
            case 55 -> 171;
            case 56 -> 122;
            case 57 -> 115;
            case 58 -> 201;
            case 59 -> 26;
            case 60 -> 136;
            case 61 -> 173;
            case 62 -> 204;
            case 63 -> 183;
            case 64 -> 28;
            case 65 -> 6;
            case 66 -> 64;
            case 67 -> 133;
            case 68 -> 149;
            case 69 -> 181;
            case 70 -> 54;
            case 71 -> 182;
            case 72 -> 161;
            case 73 -> 18;
            case 74 -> 46;
            case 75 -> 252;
            case 76 -> 19;
            case 77 -> 74;
            case 78 -> 237;
            case 79 -> 195;
            case 80 -> 172;
            case 81 -> 76;
            case 82 -> 101;
            case 83 -> 83;
            case 84 -> 47;
            case 85 -> 66;
            case 86 -> 150;
            case 87 -> 222;
            case 88 -> 120;
            case 89 -> 249;
            case 90 -> 99;
            case 91 -> 123;
            case 92 -> 144;
            case 93 -> 131;
            case 94 -> 34;
            case 95 -> 53;
            case 96 -> 210;
            case 97 -> 79;
            case 98 -> 41;
            case 99 -> 167;
            case 100 -> 160;
            case 101 -> 184;
            case 102 -> 197;
            case 103 -> 247;
            case 104 -> 164;
            case 105 -> 221;
            case 106 -> 24;
            case 107 -> 255;
            case 108 -> 130;
            case 109 -> 185;
            case 110 -> 117;
            case 111 -> 5;
            case 112 -> 153;
            case 113 -> 145;
            case 114 -> 227;
            case 115 -> 1;
            case 116 -> 174;
            case 117 -> 175;
            case 118 -> 70;
            case 119 -> 228;
            case 120 -> 73;
            case 121 -> 142;
            case 122 -> 14;
            case 123 -> 188;
            case 124 -> 168;
            case 125 -> 118;
            case 126 -> 127;
            case 127 -> 98;
            case 128 -> 193;
            case 129 -> 229;
            case 130 -> 78;
            case 131 -> 42;
            case 132 -> 180;
            case 133 -> 128;
            case 134 -> 194;
            case 135 -> 138;
            case 136 -> 30;
            case 137 -> 10;
            case 138 -> 121;
            case 139 -> 57;
            case 140 -> 45;
            case 141 -> 234;
            case 142 -> 238;
            case 143 -> 2;
            case 144 -> 219;
            case 145 -> 253;
            case 146 -> 9;
            case 147 -> 58;
            case 148 -> 148;
            case 149 -> 15;
            case 150 -> 92;
            case 151 -> 232;
            case 152 -> 20;
            case 153 -> 11;
            case 154 -> 81;
            case 155 -> 196;
            case 156 -> 94;
            case 157 -> 114;
            case 158 -> 96;
            case 159 -> 43;
            case 160 -> 236;
            case 161 -> 189;
            case 162 -> 165;
            case 163 -> 105;
            case 164 -> 31;
            case 165 -> 205;
            case 166 -> 135;
            case 167 -> 226;
            case 168 -> 32;
            case 169 -> 187;
            case 170 -> 91;
            case 171 -> 141;
            case 172 -> 239;
            case 173 -> 246;
            case 174 -> 44;
            case 175 -> 97;
            case 176 -> 13;
            case 177 -> 137;
            case 178 -> 214;
            case 179 -> 85;
            case 180 -> 241;
            case 181 -> 35;
            case 182 -> 29;
            case 183 -> 124;
            case 184 -> 208;
            case 185 -> 147;
            case 186 -> 102;
            case 187 -> 8;
            case 188 -> 93;
            case 189 -> 162;
            case 190 -> 21;
            case 191 -> 95;
            case 192 -> 82;
            case 193 -> 104;
            case 194 -> 243;
            case 195 -> 158;
            case 196 -> 17;
            case 197 -> 198;
            case 198 -> 65;
            case 199 -> 176;
            case 200 -> 231;
            case 201 -> 151;
            case 202 -> 86;
            case 203 -> 134;
            case 204 -> 62;
            case 205 -> 157;
            case 206 -> 169;
            case 207 -> 179;
            case 208 -> 108;
            case 209 -> 4;
            case 210 -> 156;
            case 211 -> 202;
            case 212 -> 25;
            case 213 -> 126;
            case 214 -> 203;
            case 215 -> 211;
            case 216 -> 71;
            case 217 -> 109;
            case 218 -> 186;
            case 219 -> 107;
            case 220 -> 111;
            case 221 -> 12;
            case 222 -> 63;
            case 223 -> 77;
            case 224 -> 113;
            case 225 -> 212;
            case 226 -> 250;
            case 227 -> 112;
            case 228 -> 230;
            case 229 -> 213;
            case 230 -> 206;
            case 231 -> 152;
            case 232 -> 3;
            case 233 -> 55;
            case 234 -> 22;
            case 235 -> 225;
            case 236 -> 166;
            case 237 -> 0;
            case 238 -> 132;
            case 239 -> 170;
            case 240 -> 146;
            case 241 -> 36;
            case 242 -> 49;
            case 243 -> 88;
            case 244 -> 52;
            case 245 -> 191;
            case 246 -> 33;
            case 247 -> 200;
            case 248 -> 159;
            case 249 -> 242;
            case 250 -> 218;
            case 251 -> 209;
            case 252 -> 207;
            case 253 -> 87;
            case 254 -> 251;
            default -> 100;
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

         h[var2] = new String(var3).intern();
      }

      return h[var2];
   }

   public static long d(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19621) & 32767;
      if (p[var3] == null) {
         p[var3] = o[var3] ^ var1;
      }

      return p[var3];
   }

   public static Throwable a(Throwable var0) {
      return var0;
   }

   public static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 218 && var6 != 221 && var6 != 213 && var6 != 198) {
            var9 = B(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 227) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 181) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = A(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 218) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 221) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 213) {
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

   public static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static void g() {
      q[0] = "y\u0012\u001c<2Rw\u001b[45I:\u001a\u0016u\u0012\t`0s:\u0016ZDCG+2uFFs\u0000:{l\u0012_':Px\u001bD4,\u000ez4{6/kW4|;6~p3[\u0016\u0010_RBw0\u000e^Q.b\u0006\u0014vg\u0000B\u0010lJ`<A\u0018,|$G\u0004\u00175tf@[#\rOF\u0004_\u0015)\u0005D\u0002s\"\u0012";
      q[1] = boolean.class;
      r[1] = "java/lang/Boolean";
      q[2] = int.class;
      r[2] = "java/lang/Integer";
      q[3] = void.class;
      r[3] = "java/lang/Void";
      q[4] = "6\u0005h\u001e\u0004*8\f/\u0016\u00031u\rbW\f\u0014\u000e\u0012(;\n\u0014o0s\u001e8+3\b\u001f\u0014\u001a7\u001e\u0012\u0003)$3\u0013Y\u0002?\u0004\u0012k24&\u0004v-+p\t\u000b\u0013h*\u0016A/ o3v)%\u000347u6\u0006\t\u000e)\"\u0014,\u0004\t\u00156E:-2.7\u0000?\n:R$\u0007\u0000\u0011>X>\u0002Y43T7;\u0000";
      q[5] = "6+Y\u0010)C=$H_HM6/L\u0005";
      q[6] = "\u0010c\bV\u0001`\u001bl\u0019\u0019i`\u0015c\n";
      q[7] = float.class;
      r[7] = "java/lang/Float";
      q[8] = "\u001bJJ\"J~\u0015C\r*MeXB@kEH\u0003Y\u0001~ya\u0012v6\u0003NbEu\u0012}SC3d\u00137p(\"JS\u0017nDA\u001a\u001eyE]&\u001a\t\u001d\u001ah\u0007k5\u0017fY>`\u0013{ZD\u001cL\u0001\u000eVr&[\t\bbC.d6>BI?\u0016.\u0005\u001aG\u000f` *Q&\u0012}4;oH=c3\fL";
      q[9] = "\u0018\u001d==o)\u0018\u001d*ac&\u0002V*\u007fc3\u0005'{ 1x";
      q[10] = "\u001d?\u001cT<\"\u00136[\\;9^7\u0016\u001d2\u0014=9\u0004r=+\u0011<\u0004J-=\u0015\u0011\u0002l\u0006u>\u0018j\u000e\u0016\u000e\u00059Fmg\u00175jk\u0000:!\u00125\u000bq<\u001dClx]\"\u001a&7X\n\u000f\u0006*\u001bq`\u0019\u0003*)GU7y\u0006)\u0005k\u0011#\u001bn\u0007_\u00067'\u0013Vo\r{=\u0017Pje.#=a{>";
      q[11] = long.class;
      r[11] = "java/lang/Long";
      q[12] = "\u001f\nvv\u000f1\u001f\na*\u0003>\u0005Aa4\u0003+\u000203kRa";
      q[13] = "\u007fBw<30\u007fB``??e\t`~?*bx1!f";
      q[14] = "\n`\bZKg\u0004iORL|Ih\u0002\u0013h1#1rFLN\u000ehJ\u000fjq%WE\u0001Q;(vu\u0005tZ\u0005}\u0015E\u001b\\1LM\u007fn~\u001e3E\u0000AP\u0003s\u0017fJl\u0004uJ\u0003\u0011{\u0001@P|UQ\u0003]b\u0007h^Q`M`cNWQJ\u0002\u0012n\u0017nHUKG\u0016Uhg\u001bL\u0003u\u001fPH";
      q[15] = "(\flp\u007fZ6\u0004v?\u0012@/\u001d{c0[-\u001f";
      q[16] = "aK\f<)E\u007fC\u0016sKYx^";
      q[17] = ")~wff\")~`:j-35`$j84D4|=";
      q[18] = "SB\u007fw^NMJe8\u0016NW@}\u007f\u001fU\u0017e|x\u0013OPLg";
      q[19] = "MiHxd]FfY7\u000e^RjR|";
      q[20] = double.class;
      r[20] = "java/lang/Double";
      q[21] = "{\u0002 :\u0011\ru\u000bg2\u0016\u00168\n*s6\u0003gU`o\t*x\u00108\u0006\u00173c$\u007f\u0015>\u000bZ\u001dK\u0005\u0000QpSjb\u00020d\u0012]>17s_W%\u001c1S z\u001a\u0000\u0005W.v \u001b1l\";%\f8x-~g 'W\u0001;\u0000\u001d&L,A#(\u0003\"\u0010>8\u0000\u001au\u0013yf1;z\u0006b\r\u0002";
      q[22] = "O\tO w\u0010O\tX|{\u001fUBXb{\nR3\n8,H";
      q[23] = "\u0013\u0014D%W;\u0013\u0014Sy[4\t_Sg[!\u000e.\u0001<\u0003k";
      q[24] = "}HB8\u0013\u001b}HUd\u001f\u0014g\u0003Uz\u001f\u0001`r\u0004 FB";
      q[25] = "xs\b@,Txs\u001f\u001c [b8\u001f\u0002 NeIMWs\u000f";
      q[26] = "\\!\u0015\u0007*\u0002\\!\u0002[&\rFj\u0002E&\u0018A\u001bS\u001fr";
      q[27] = "H9_wU{C6N82yV=Ns\t";
      q[28] = "iMM\u000fR\rgD\n\u0007U\u0016*EGFn)}N\f!k\u0003`Y11v-lg\t\u0012\u000e7}M'\u0003a\tWx4\u0000XUG\u001c\u0013\u001a]7cF)0X\u0013AB$Wk\u0006KL4\u0001]*I]R&^\u0010wk\u0011\u0016a)=\u007f0)Q\u0015t_;!R*Vd\u0001\no\u00074\u001e4\u0010y'C\u001c\u0000\u0011_";
      q[29] = "t}`U46t}w\t89n6w\u00178,iG&Hlo";
      q[30] = "@+2b\u0019\u0017N\"uj\u001e\f\u0003#8+#\u0001c<%LH\u001cz?VhF.I,TCG\u0013t(Jb&\u000fJ\"ON\b2y-o6\u001c;Y\u0001Q:F\u0012a|$?75y7UjE1Dw-l 1U\u001e-[\u0006+~\nTh\u0015\u001aU\u000b_{\u001b\b\\/[>B4\u001f\u0007F:\u001c\u0011f\u001eUU\u0016";
      q[31] = "U$\r]u\u0002U$\u001a\u0001y\rOo\u001a\u001fy\u0018H\u001eO@ ";
      q[32] = "\u0014\u000eoo`n\u001f\u0001~ \rn\u001f\u001cj";
      q[33] = "Vw)[p>H\u007f3\u00148>Ru+S1%\u0012F-_:\"_w+_";
      q[34] = "'?\u000b/v~'?\u001cszq=t\u001cmzd:\u0005M2,#";
      q[35] = "\u001b\u0003'\u0001C@\u0005\u000b=N$A\u0014\u00100\u0014\u0002G";
      q[36] = "s;~qb+s;i-n$ipi3n1n\u0001;h;u";
      q[37] = "\u000b\u0003gmys\u000b\u0003p1u|\u0011Hp/ui\u00169!q \"";
      q[38] = "\t\u0004t\u0005)m\u0007\r3\r.vJ\f~L\u0010:\b;n&\rT\u0000\u00162>yWV2+\u000e!L\u000f\t/\u001f\u0013Q\u0013&\u000bQ%[\u001eXiX,a\u0011Qn-\u0016n\u0011\u00135>:m\" .2\u0015c\u0010 \u0012\u0004si%3\u000e\u0010'WU\u00187]\u0004{'1\u0016]\u000bV\u00012\u000f:/n<X6[\u0006:\u000eVl\u0012'";
      q[39] = ";\u0017u<O\u0015;\u0017b`C\u001a!\\b~C\u000f&-0%\u001bN";
      q[40] = "K\n\u001aW(WK\n\r\u000b$XQA\r\u0015$MV0\\J}\f";
      q[41] = "\u001dR\u0002v\u001e$\u0003Z\u00189s>\u001b_\u0011tD8\u0018]";
      q[42] = "Ia\u0005I]NGhBAZU\ni\u000f\u0000YFN3GksKFj{OSdieIeQMlpzl\\MjW`I\u0000Sf3NTdNCnmBYIG@xU\u0001eKl\u001drg\u0018\u001c@Ew\fKSP^\u0013R\u0010\u001d5oK}\u0015Q2Y@\\RW|Z\\`GQFeUlXmgBb\u0001";
      q[43] = "6\u0014\\k2.8\u001d\u001bc55u\u001cV\"\f\u0000\u0003<A?\u000eq)&\u001d4\u0012*\u000b\"\u001bQ<-/H(n\u000e\u0017(F\u00137.\u0010o48P\nt\u0017>5K:w:\u00063\\,4?\u0004\u0001o\u0010\f\u0002:\n4hq!%AD\u001cw\u000f<*Omq\n\u001c\u0000_+\r7=G`+\u0006\u0010\u001a\u0007g\b\u000e:\u001d1M6";
      q[44] = "E\u0005\u0016?tYN\n\u0007p\u0018Z@\b\u0005?4";
      q[45] = "l\n\u001e\u0000>2r\u0002\u0004OC\"r";
      q[46] = "Nxd^d^@q#VcE\rpn\u0017d\u0002B,-x\u007f{rQ\u0007}g\u0004oP\u0018_bTY^\rFw\t{%\u0007]G\t\u0015V#Gy\u0007SP$[_gso\u0005_t~RT\u000fTlbq*$a=KPH}k[p{P(~h\tQ*~AL]z_-B>X\u001b\u007f\u000eIFEeN\u000f\u007ff";
      q[47] = "8i\u001eI7%6`YA0>{a\u0014\u00006\u00000fym'yeg\t@(\u0003$nDQ\fr$tCt\u0006\u0007\u00184\u0001^\f#`\\q\u0012\u000e\b\u001b=fml>\r;\t\u0011f%\u0004fTs\u0015,\u001eVB\\6\t\u0019HQuf \u001a5`F\n9\u0011Thfk\r&FWP\u0012&gk{F\u001c\t;jGh\u0018";
      q[48] = "~t19\u000e@p}v1\t[=|;p?UaI]%,~b_-\u001e\t\u001fT_Y7\tF[ppl\u0017\u001f`sM8\u0004x`D.$SnEAU\u0016*ed@x$\u0000fAXQ;\f]dCq\u00117laR- \u0011CZFq\u00074e$\\Vm7\u001a&C'&0][[}=PFy\u007fn\u0007\u001d";
      q[49] = "hc\\\u0006N~fj\u001b\u000eIe+kVO\u0016eQl0\fMsL\\83l&Aa\u001b\u0007LatA\u0007&\u001fsQO<\u001cpi=e\u001c>n[3l=2C~P?3#iF6u4\u0001`(=HF%Lt7l$\\\u0017aaj\u0019\u000f\u0012RGvB$AHR2\"3^cip\u0011\u0012k$Ha&\u0001`";
      q[50] = "6J\u0003]g08CDU`+uB\t\u0014d\u000b=V}\u0003L\u0012\u001a\u007fN\\\\6\u0019xWE^5\u001dyaa9k1Uk^@'5ZKHZ\b1\u001bJ}D.\u0001\u0017\u0019x\\\t\ratfF\u000b2fW~|9jGbQ}*8FZGCh\u001cy\u001auB>0^\u001fZA\u001a.KoVW\u00147nb^H";
      q[51] = "IlX<z\u001fIlO`v\u0010S'O~v\u0005TV\u001e'.@";
      q[52] = "\u0002bI,H1\u0002b^pD>\u0018)^nD+\u001fX\u000f6\u0016";
      q[53] = "JVl\u0013\\pJV{OP\u007fP\u001d{QPjWl*\n\u0001!";
      q[54] = "PL0ynbPL'%bmJ\u0007';bxMvug23\f";
      q[55] = "`H0[u\\nAwSrG#@:\u0012JpE]KxIdZi]_xeE\u0014RqYtJT-U+\u0000zfwAsYZyLG{\u0005OG{w\u007fD}AuA-\u0006ek/Fn\u00014E&SWAFui\u0005MRf\u001bnD,\u000bl\u0018r{)|Kixc(z[{SqSRx\u001fNbo";
      q[56] = "!|";
      q[57] = "*qg\u0016nW*qpJbX0:pTbM7K \r0\f";
      q[58] = "b]S\u0018\",lT\u0014\u0010%7!UYQ\u00196xU*=\u001d\u0011FL\u000b\r&\u000en|0M\"$]\u000e\u000e1\tqE~\f=\u0005\u0000`aH\fz\r}k\u0014%\u0018\u0010W{33:ruw\u000fL}\u001bCJ\u0007\u0002x&Bw\u00101{p~P5\u001crsub\u0014\u001e\u001b/{n<\u0013*\u0001JB-\u0007!0AV6My";
      q[59] = "3\u001c\u0004jP+8\u0013\u0015%3&-\u0015";
      q[60] = "k\u001d\u001al\u0013{u\u0015\u0000#||s\u001d\u0015~";
      q[61] = "\u0019;\u0014\u00111@l\u001b\u001f\u001e \u000f\r\u0015\u0014\u0015$Uy";
      q[62] = "H\u0006\u0004\u0004,!F\u000fC\f+:\u000b\u000e\u000eM!\r\u007f7L$\u0017\u0018C\u0006s9\u001d=t\u0006r:\"\u001e\u001dQD\u000f!zL\b\u0018\f\u001c&r.D\u001d6\u0001S\"z'?/n:}.,\u001f\u001c0[\u0004#;\u0011:\u0012\u001ar\u0017n\u0019i\u0011<=c:O;\t\ri,\u001a\u000e\u0014x}\u0014^#2x\u0017\u0005~=\u0011#QWE\u000f\u0014";
      q[63] = "ht\u001d\u001f\nwg,\t\u0019{)-c\u0011|2\u001d;5KM86C\u000b\u001dhAs]\u000e@x7\u001dg\u00009EC\u001c0\u001eAY\t1s\u0002\u001c\u0014%pA\u0002@J1\u001ch\u000e)]>-M6KmE.E\u00059K\u0004\u000f>q \u001e',C\u000e\u001d\u001c:\fA0\u0013\u001e\u0005\u0007^\r7\u0015\u0016\u0001`)\u0017|C N\u001d6$Jwx%\u001eFA!a0p\u001d\u001a \u007fs\u000e\u0015\t'cOI\u001b\u00021x>J\u0018\u0019!\u0001";
      q[64] = "\u0000b\u0017\tj]T1_\u0012\u0017\u0001\u0006 N\r{3Vl\u0014[\u0017UP%D\u0004u^\u0006<Qj";
      q[65] = "9\u001c|\u001bJ\u0002#J-\u00198\\;\u001d>\u0011DZ=p#\u0011[\u0003z\u0012&IQ\fG";
      q[66] = "o.=_Nl+89\n>x:#?\tyhSzx\u0014\u0004w#8|\\[\u0006o.=_Nl+89\n>";
      q[67] = "k\u000e~Ew]:[\u007fUHWzF*T'K\u0010\u000erUtW\u0006)/n:R3\n'})\u000en5\u0002d0c:)\u001fw:U-$5]\u001aJ\u0007!\u0017v\u001al\t\u0012\u000bT/I'\u0003*\t5rf+!\t\u000eio\u00035p-n\u0017*#K-l\u0019!\u0007Q:\u000e)#0e/O(1)u2\u000b'V04qS:\u0014rJy@=\bN\u000exR1\u000b#L(Cgj";
      q[68] = "t\u000e\u0016]>!eGVHR%w\nIA>\u0017'J\u0012\u0016Ry{\u001aW\u001a,qh\u001dK&=!|I\u0017\u0018.yq\u001d)";
      q[69] = "\u0000\u000e9\u000bdS_\u0017m\u001b\u000b\r\u0002\u00004\u001eg?UBnC3h\u000f\u0001.Bl\u0018T\u00158\u001e\u000bV\u000b\u001dj\u00141SQM5yj\nVM)\u0003vWV\u001fT";
      q[70] = "Uw\u007f6E\u001b\u0004\"~&z\u0011D?=.$&\u0017~-\u000b!D\r~\t=5%1|1{>O:j\u0006y\u000b\u0019T,\u000f-+\b9tu=@E\f)6v9,'\\q<\u0003(\"\\5{\u0000D-_/!\u0006(-m=>50.L#\u0002A9\u0016v\u000e{D$S_\t\u000e\u0018K\rc6\u0017\u0014\t:k$G@D\bt.*\u0002\u0014\u0019\"O";
      q[71] = "\u000eV@8\b&^\r[7\tBRE\bZQ}m\u0013\u001e`\u0007 m\u0002AZ |n\t|u99S9b@'?Y\u0016XB\b\ru&\u0014[;)W(jU\u0000\u001dG\r\u001fg,\"pSuU\u00139~\u0012bN7\u0003^3on\u000f=f6Yf/\u0013X6H9\u0014\u000fJV\u001aA\u0005?w\u000efK\u0016\tSSddirK\u0016\u0015m\n>\n\u0014F\u0007P#[\u0017\u0018yX0\\\u000b$>V;J\u0010U=U Zi";
      q[72] = "89h_X\u0018\"l)_6\u000fe)[GM,({#Y\u007fZ(yO`Z6-AMUM()\u007f~a}\u000f\r?_ii03OKyZ\t\u0010ls|\u000b\u000f\u0016HIuw8vO\\\u0004Y\u0012%Fwt\u000e\u0000\u0000Y/Eg3qnB\u0007\u007f$\u000f9Vig#\u0004b,C}\f%gosrUrN/8\u000f\u000b%{.F\u0007\u0018\"g\u0012HI\u00189|bXI\u00068\u0005";
      q[73] = "\u0000A6aDRQ\u00147q{X\u0011\t>yEFTY\\{%XSDTo\u0012[Y\u001d\\\u007f\tVxnl(\u0016G]w\\]+\u0006Af}w\u0011\u0003mh?\\Gd~`m.Ky@}\u007f`#Q]NxI\nX{\u0019=!\u001aW]kYm7^vf:}\tSEg|N:^rao_$@Zy\u007f\u0010KAB\u0014ls\u0007\u0000@G\u0006)\u001aQC\u0019x!\tV_%?/\u0002@DT<,\u0019P=";
      q[74] = " :;\u0003}T$\u007fn\nc=|,|\u0003q\u0003bi,asc|n1igT\u007fdhawOrE\u001bQ Pc`\u0002aUm\"|\u0013@\u007fW'P\u001d\u0002T\u0001@C\u0015P&\r]}\bBheu`;EAL|Fl\u0000)\\s`\u001edeqzK\u0013\u0007uOwx\u0012AF|zO\u0014RWbdg\fB\u0018\u0004!m \u0001s\u0007yc*[\u0018\u0004xl.\u0007f\fkk2;!\u0006&kiExAr10;";
      q[75] = "}/T7-~xu\u0004h@!.7Un,\u0013zs\u000f7|Dz*Yw|:r9^k@";
      q[76] = "sGA\"4}'\u0014\t9I!u\u0005\u0018&%\u0013!HEzyD!A\u00151s/\"\u0019\u001b;)D";
      q[77] = "`TO\u001f``a\n\u000e\u001a\u000eA+TZ<t]!5ZO\u007fp*5A1b{\u0017\u0002hC2U2\u0015B\u0011@N5$b\u0010RU<5O\u0006I!\u0006\tLOp+&\u0002^\u0018jO'\u001fH\u0005@w\u0014)U\u001e1/`3k7v{\u000b\u0017[/?\\\u001f3o\fO-&\u0012J<qL&-m50c\u0007VT~5v1\u0004\rD2z2\u00160D>q<\u000e]\u0006n`jo";
      q[78] = "\u0005\u007f\n\u000fiK\u0000m\u001c\u007fe\tI\u007f\u000f0D\u001a\u000e*\u0017\u001f1z\u001c)8\u001dRj\u000fL(\u0004Ej\"h\u0007\u001dyJ\u000ek:G=eYV*\u001b8k\u001dp8.ge\u0003s\u001c3zU\u0007R\n\u0005nU o6!CL'-86}L?~)8DI_X0\u001bJi\u0015c1?YG)W\u000f2b[\u001a\\wFaI\u001b-\tNrN\u0007\u0011N@yX\u001c`MCbHe";
      q[79] = ">`a3\u0003\u0007xcl9Bib6|!\u0014\u0005Pb=zNW\u0007f:1I\u0018w$>y\u0016i:ap{\u0002\u0019xe8$sT=+:0\u0003\u00169ceA";
      q[80] = "\\\u001fS  _\t@\nw5<\fZ'z>@e\u0018]gt\f\u001fG\u001e!$\feK\u0000u{D\u0002^[+'<";
      q[81] = "\u001f$\u0005k/\u0007Nq\u0004{\u0010\r\u000elk\\M\u0018l,PFs\u0019y/~'-3\u007f%\u0005Sm%\u001e{zyw9N<RW|6i\u0011g*j:}\u001dg_yUg!\u000e\u007f{3e<J\"y6\u001e0UW`\u0013c$DH~\u0005G\u0011t}`\u0006N+\tf\u007f\b`?t]}Wg\rk$V\u0006~\u000fj\u001a-RRzDjoV\u001a%5$t\t\u001c-\u000f!.YC@\f{|\u0016\u001e>\u0004h{\n\"}\u000fj*\u0019R?\u000b\"uh";
      q[82] = "'u8I\u0005%s&pRxy!7aM\u0014Kvw1\u0010H\u001cutxW\u0001mvwcGx";
      q[83] = "*\\+igr~\u000fcr\u001a.,\u001ermv\u001c{Z(1 Kx]kwc:{^pg\u001a";
      q[84] = "\u001ffO=oO\u001etDa_K\u0016y\u001f`3yK>N?_KDw\u001di:S\u0012l\u0011\u0007n\u0015\u0002o\u0011eeC\u001bz\u007fa5IE;\u0001>%B\u001c\u0005\u0015d1\u0010\u0003b\u0000?oL{";
      q[85] = "WM}|j|R\u0017-#\u0007#\u0004U|%k\u0011U\u0018\"y7F\u000fMz}>!\u0004Eg/\u0007x\rH\"/=}W\u0018}B";
      q[86] = "\u001fNE$\u007f]I\t\u0019''!C^\bv$zj>_z'M\u0017\u001c\\r\u0002\u001bm(K_\u0003NL>_,\u0002m{9DR\u001aQ\u001a\u000f\u0018%/`V/}e)ah8\u001be||\u001aCvE:aI\u000eJm\u0019\u0010\u001c\u000bEl\u0011`y Xn&S\u001a+g@\u0004N\u0019*T#\u0005jj)Ag(@v,ZZC\u0018\u0019\u000bYe2\u001b\u001a\u0010I\u001c";
      q[87] = "079|f'ab8lY-!\u007fT5f\u0012winc;\u0012f6TDg\u0011m\u000b{]\",]\u0015NC$&r/Ll\u0016\nBcU_2(L\u001d[d\u00068ihiH9\u000f7\u0002[w\"\u0001v\u0015@S\u0018!W\u0018`k&\u0019R.hK\b'R?7p\u001452mOa$\bj\u0011Er\u0012,7\u0013j\rdr}ix}&v56\t3=)3>36gylS0l561-8\u007f2*\rn3}c9},75<H";
      q[88] = ":\u0014F=7@/O\u0018aOF,\u001aRj3@*wOj,\u0019m\u0015J2&\u0016P";
      q[89] = "M&#_rjH|s\u0000\u001f5\u001e>\"\u0006s\u0007Os|Z P\u001f=\u007f\u0018'/\u00193;\u000e\u001f<\f\u007f;Y`:\u0002;-as/N;z\u001eu!\n-B_{1M/xZ!a\u0012B";
      q[90] = "\u0011]>cuV\u0004\u0006`?\rJ\u001cD,]dHEE?'iH\u0001BPg=Q\u001c_=%m@J>";
      q[91] = "\u001e;F&W4\u0002fFt*+\u0012%\u001fpF\u0019F`G(*\u007fD \u0015yHt\u00129\u0000\u0017";
      q[92] = " d.i\u001bq/<:oj/es1/\u001b%\u0004\u000fx\b\u001b\u00055d\u001d6\u0013\u0015ro%2\u000f5y\u0003\b-\u00033p\u0015.3-;\r\u0016x0T\u001a\u00005=\u0002+-$\u0014x\u0014P\u001ay \u001eb\u000e&'\u000e8j\bt+ ,h6(36x\u0016:'v \u001e\u0000.\u0007\u000461+\u0011t/\u0014{\u0002Z\u0015x\u0011sR[q05-0P') CcQ3#1!h\u0007*6_zm\u001370.yn\b'I";
      q[93] = "\r@DjF\u0006\b\u001a\u00145+\\Z_E\u001fLP^$\u001c5GB\u000fZ\u0014&@^3";
      q[94] = "n6\bttC1l\u00112\u0005Aau\u0018q~VFz\tf~;5j\u0019u9E=y\u001ei\u0005\u0002mg\u000b7{\n~`\u0017\u000b";
      q[95] = "EmH(w<P6\u0016t\u000f N|K\u00166:Cp\u001ah>)Dl&";
      q[96] = "p$w6\fyqg>>V\u001a'}(8\u0015\u001a%fr&We#h60ov6$6g\u0010p8` _";
      q[97] = "ZPxT#\u001d\u0004\u000bh\f\u001a\u0015I\u001es\u0000%\u0000\u0018\\!\u0016'\u000f+Uu+g\t)W]\u0019F7*L%&AA<|@/*\u001f9k^+V\u0002\u001bNy\u0016EN#\u000ez\u0019]\u0011.\u000b@\u0002@\n5nG\u0000+\u001d^uR\u000bt)\u0000^[\u0011c-_\r{\u0019z*+y`\u0002aH%}e&h\b\\b\"k#\u0011\tL%\u0015+\u0002\u000eP\u0019V \u0000_Ci\u0014$H\u00002";
      q[98] = "\u0001zA\u0011L*U)\t\n1v\u00078\u0018\u0015]DQ\u007fEM\r\u0013S|\u0015\u0002\u000bxP$\u001b\bQ\u0013Pt\u0018\u0015P~\u0012$\tC1";
      q[99] = "~cY\u0010>[>`PDX\u0007+.6a\u001d?b\u007f\u0010x(<8k\u0005}h\\xP\u0016j6\u001f=n\u0015Zi];H+\\\u001b<bDS{42^XPy??i<\u0015l\u0001;ge\u0012G2\";=\u0015M\u001f%Cc\u0004R\u0017\u0018u[\u0004\\\u0003YXFTG\u0012,nZ'q3\u001eCA\u000f\u001b4!<E9 a\u0003k|U^i\u0010l`i\u001e<\u00039oS\u001bfSf\u0002";
      q[100] = "\tz~WUF])6L(\u001a\u000f8'SD([tw\f\u0010\u007f\u000e;zM\u0010\u0000\b5>[(\u0013\u001dy>\fW\u0015\u0013=(4D\u0000_=\u007fKB\u000e\u001b+G\u000e\u0018\u001f\u0005%*LH\u000eSD";
      q[101] = "M$.Nt\u0002^|#\u001aJYO9(\u0016&k\u001dtp@JFN%'\n{C\u00189tq";
      q[102] = "'K/K!x?W2\u000e\u001dd2R>TqVn\u0013`\u000f\u001dn-C,\\&14\u0017<3";
      q[103] = ">\u00010t!koT1d\u001ea/IY{DmG^EHuDIZRz @L9AE_k}\u0014PEuv3\tG4ng;\u001e_gdhn_zzP^=]eZY@Z zYF||\u000f<B\\aZ\u000elOX}O\u0007DcQ}a]cO.Z['^gWG;.EA%Fo>:\u0005'eo\u001b<{/vh\u0007\u0000";
      q[104] = "C\u0019U\rS\u0007\u0017J\u001d\u0016.[E[\f\tBi\u0015\u0018RS.\u0007\u0017^\u0011\u0017_\u0004\u0014E\u0001n";
      q[105] = "Xh\u0019KQ7]0\u0013Dl3Rq\u0006uW2UjGOP>Vxz";
      q[106] = "n\u001b\rT.4o\u0018\u0012\u000f\u0016)e\u001b\u001dtw1y!\u0015rq0h\u0019\u001f>)6f@C\u0004xpe\u001frRip{E\rTg4m}";
      q[107] = "\u0005)&\u000bPU\u0010rxW([\u0003&\u0001QL2\u00146v\f\u0016^T,*D(\u000bP35LY\bS(%5";
      q[108] = "g.EH\f\r#8A\u001d|\u0006=;p\u0012\u0000\u001c\u0007 t\u0017\u001b\u000e'G\u0003\u0012\u0010\u0019g9\u000b\u0001\u0017\u0005[z\u0000\u0003F\u0016+8\u0004K\u0019g";
      q[109] = "~z\te[\u001ex2M Wl,$Q$aW}y\u0004\\\u000fU>8HgV\u00168}\r\\";
      q[110] = "`|t/m\u0005w! v\u0012Q!6MubPhTg\u0011+NVKC\u0006`kDhD\u0010}xgW\u007f0ClR*e2bl`vmw+EbXa0*jjzY\u000b@JLcb?Keqz&1YJbYU\u0017\"^jYg\u000f\\nNCF5suKaD\u0014\\JDSArbS\u007fYcO+Uad#1#Ffx\u001f#m\tt\"`%cMb\u001a";
      q[111] = "<\u0013`]\u0011PmFaM.Z-[\"Q_PL'kv_p}L\u000eHW`:G6LK@1+\u001bSGF8==MiNE>kN\u0010oH\u001d.|oXl<kj\u0014o1\b\r\u001cJSo&+\u0014L\u0001c\b?\u0016r]{\u001ekh~R>\b\r~jrL\u001e\"UU\u0001g<h|\u001e`09`,D\\oI(KQ\u00071\u0015P\u0012J^?\u001aj\u0017\u0010\u000e`wiMBA=\ta^E]\u0001\u001d3B\u0010Gf\bh\u001cL?";
      q[112] = "\u001e\nN+C>JY\u00060>b\u0018H\u0017/RPN\nKu\u0002\u0007H\u000e\u0007rOw\n\nO->";
      q[113] = "CdD\u001a\u000eL\u00177\f\u0001s\u0010E&\u001d\u001e\u001f\"\u0012aFCJuD%@\u0000K\nB+\u0004\u0016s";
      q[114] = "\u001dm9K}&\b6g\u0017\u0005(\u001bbWNb+\u001c3mIn(\u000e\u000enJ|<\u000e\u007fmIg,w";
      q[115] = "J(\t@M\u000eO:\u001f0AL\u0006',yuZP}\u001ds^\"n+8\n\u001b<kv(|u\u0006e\u000f\u0015\btQ{w\tBY\u0012g*Dn\u0018 gv\u001azt\tk\u001f\ruE,S}=\u000eF$`\u000f\u001bOg_\u0014\u0016NlD\"k+Lqd U%NNo?h\u0001E]i\u0001L!,\bH/x\u0000t\t\u001b\u0019W?\u0005\n\u0018\u0002GFMQH\u001e\u00168EBO\u0002*|DPC\u0001G>\u0014A\u0015`";
      q[116] = "g-B3r5w-\\2\u000b?z)]?\u000b|v>N\u007fute9RC1uw5Q.s%fc0";
      q[117] = "\u000eW\u0019\u0018\u0010\n\u001b\fGDh\u0006\u0003R\u000bO\t\u000b\u001f4LA\u0002\u0006Y\u000eKM\u0001\u0014d\rH_\u0015\u0014\u0015\u000eKD\u0005m";
      q[118] = "MLR{\u000b;\u0019\u001f\u001a`vgK\u000e\u000b\u007f\u001aU\u001dKV$F\u0002H\nTc\u001acYC\u0014vv";
      q[119] = "P\tF\u0002p\n\u000fS_D\u0001\f[PF\u0010F\u001c2\rZ\u0011\u007fNL\u0005I\u0016crP\tF\u0002p\n\u000fS_D\u0001";
      q[120] = "TN`(n'Q\\vXbe\u0018AE\u0011VsN\u001bt\u001b}\u000bpMQb8\u0015u\u0010A\u0014V/{i|`Wxe\u0011`*z;yL-\u0006;\ty\u0010s\u0012W uyd\u001df\u0005M\u001bTfe\r~ir'Dv\np'\u0004g\u000buM%\u0019G\tKC'&L\u0016vg,5J(RGE`k\u0006ff\u001dfc(\nM'c9xU $9k7\b^,*l+4\u001a-8`(YX})6I";
      q[121] = "DP\b`}\u0019D\u000f\t9\u0018\u0015\n\u001e\u0000&i\u001fkbI\u0001i?Z\t,?a/\u001d\u0002\u0014;}\u000f\u0016n9$q\t\u001fx\u001f:_\u0001b{I9& oX\f\u000bY\u0017KyI\u001d\" \u0016M/k|\u001cHc\tczNDM\u001daD\u0012\\[I\u001fH\u001d\u0019M/\t\\=k[\u0000\"cN@yJ\u000b(/\u0017|B[&\u0014G\f\u001fa#N\u0017Srby\u001cX\u000e\fjj\u001bD2Kda\r_CHgz\u001d&\u000bM\"e\tW\bN9up\u0018V\u0013euJ\u001d\fC:\u0018";
      q[122] = "}\b?\u0013u\u00009\f5N\u0007\u001a.A[2Z\u000fL\u0001`(d\u000eY\u0002NI:$_\b5=z2>VJ\u0017`.n\u0011b9k!I<WD}-]0W1nBG\f>\u0011l$E\u0011zLn!>\u001de9w\u0004C\tt&i\u0012g<D\u0013w\u0011n\u00069\bh\u001f@\u0012D3j@G [JA\u0011^\"Zt}\u0013b\u0002~ExE~Q\u0005Mf\u0013|Q{Eu\u0014`m<\u0015k\u0001>\u00134\u0006l\u001d\u0002";
      q[123] = "&m%fa9&2$?\u00045h#\u0002e;\n>583f\n/j\u0002\u0014:\t$W-\r\u007f4\u0014I\u0018\u0013y>;s\u001a<K\u0012\u000b?\u0003\u000fo0\u0005A\r4[  4?\u0018d\u0017~^\r'\u007f\u0019?I\u0016\u0003E9\u001eD6;{\u0001\u001br>\u001bU?\u001bca I-{1\u00191y\u0010#M\u0013\"O4~O<]:4%12g?nun_d;)9v.g82)\u000ff<h.xqn/o2Dl4bn.-m;9aP";
      q[124] = "hHH\u000fEAo]Z\u0014>M'\u0016r\fdAO\u0001n?UhA\u0005y\r\u0000lDfj2\u007fGuK{2UZ;VlCNK3At\u0010DDf\u0000Q\rpr5\u0002N-ylR\u007fQ.fPtP\u00175|MRQG8xQGXo\u0014qQi\u0002H8\u000evSxu\u0010wk3qn6\u0005jga\u0011r\u0000Lj\u0004FH\u0005\u0016:[+K_Du\u0006UCLCi:\u0012MGUrK\u0011N\\E\u000b";
      q[125] = "|8,L#\u001c(kdW^@zzuH2r.6*\u001en%.>x_dN-fvU>%";
      q[126] = "[_J\u001d\rxZMAA=|R@\u001a@QN\u000f\u0007@\u001f='[]DJ\u0007\"\u0001\r\u001b'RkRN\u0015\u001c\rr\u0006^z";
      q[127] = "CLqHiG^W`K\u0019\u0012VQjIu \u0004\u00123\u0017\u0019\u000f^\\r\u0012`\u0017BA7.";
      q[128] = "P#E+c\u000e\u001cbGx\t\b\r#Z}e:]o\u0000+\t\\[&PtkW\r?E\u001a";
      q[129] = "?id<Q@#4dn,_3w=j@mg2d5,\u0003ar t]\u0000bi0\r";
      q[130] = "\u0003Vx%M\u0012\u0006\u000er*p\u0010\rD]v\u0000\fd\u0006$b\r\t\u0015\u0005'y\u001dp";
      q[131] = "\u001bqAGU.J$@Wj$\n9H|\u000e{^E.YP>\u001fN1rT\u000f`kL\u000b\u000e(\u001e\u007f\u0003q\u0000\u001cFE+\u000e+\u000el[\u0015z\u0001+xyJ_(1eeAL\u0017\f\\s\u000f\t':Zw)G\u0015\u0005\u001cTMSW\u000fz%8p\n._Y(X\u000f\u0003yg8z \u0018lT#u%=dQ\u000f6S JkMH[3Mwq_\u0013\u007f]z\u000bR\u0013;Z\u0015";
      q[132] = "to\t\r\\Ui9^B2\u000f'-t\u0001l\u0006d~h\u0001M:HY\bUT)Y8p\\`7Us\u0002nM\b0E_Zl\u0016hZ_QH\rMJ\r\nb\f7Dm\u0000@$Vea^Y7kZmTx/{Qk\u0000}\u0007tj\u000ebQ[FJRQS/`^nMm\npei\u0001]\u001aM_k0\u0002\u0016t0YSNWvc3N^Rhs\fT\b\u0003j\u0001";
      q[133] = "c\u0018{(r\u0003`@u\"(h?Mj8/\u0004\r\u0019.bqTZLie1P%Jg!'h";
      q[134] = "ejs\u0018\u0003Ehj7\u001flTkv5\n\u0016^j|M\u000fQ\u0004fp*Z\\_t\u0013$\u001aRDci)\u001a\u0016C\f";
      q[135] = "\u0017\u000eF .OF[G0\u0011E\u0006F2* zk\u00151\u001d |v0;jTXF\u0000(\u0001I]d&\u0017\u000eN\u001csW\u0006h+Aj\u0012+\u0015q\u001aj!\u001d`,\u001cA\u0015\t\u000fA\u001cs7\u00135,Ou\u000b\u0011?OaV (/hRk\t\u0011\u000bzFp\u0006O\u0016J\u0010KR$\u0016RZq\u0014\u00153}\u001au(,Q(AF\u0014J/ RA\bvhpLTV\b`cKHj\u001c2\u007f\u001eR\r\ti!B*";
      q[136] = "W3!?C|Riq`.#\u0004+ fB\u0011Pox1\u0017F\u0013+1f\u0013'Rk{>.x\r6~l\u0014}Wf!\u0001";
      q[137] = "nt_=\u001eds\"\brp>=6\u0004X9\n+`^i3!S^\bLJdM[U\\<\nwU,aH\u000b KT}\u0002&cW\t0.gQWUn:\u000bx[<y5:]c^IN9UP,o\u000f\u0018.$5:,;S[\b81\u001bQe\u0006:\u000e\u0010NX\"1\u001d\u0016p|\u0002XH7^H#\u0000@'n+\u000fc\fflxe9\u00117o&\u001b1\u00020s\u001a\u000fc\u001eei}\u001a8@9\u0011";
      q[138] = "J\u0015u\u0017$\u0003OO%HI\\\u0019\rtN%nHO)\u0014y9MIyYsRN\u0011wS)9";
      q[139] = "dE>c\\3q\f*u34:Q\r?w\u0012\u007f\u0019{ul3O0!8j\u001cv,}<XaW/\u001ch\u0003\u001bW'4KZ\u0013|';yO#U;\u0003ubhD\u00115uQ+q\u0003ulW\u0017',\tW\t3Z%\u0014FAmV\u0016\u0018\\Nh[\u0014zUM\u0016T\u0012\u0000{R3|3%F\u0003\ru3t\u0007A+|\fz<K)y\u0003D";
      q[140] = "&V(}jWr\u0005`f\u0017\u000b \u0014qy{9wS*'(n!\u0017,g/\u0011'\u0019hq\u0017";
      q[141] = "Ae2Q+aD?b\u000eF>\u0012}3\b*\fF9iQ}[F`?\u0011z%Ns8\rF";
      q[142] = "(V\u0004&> w\f\u001d`O\"'\u0015\u0014#45JR\u001851d4Z\u000b2-Xs\n\u0015's&{\u0019\u0012;O";
      q[143] = "\u0007aJJ\u0014\u0012\u0006?\u000bOz=\r+\u0005ZB\u0011~;t\u00160R{=GW\u001c^_1\u007fe<\nF\u0014u\u0011\u0000$E&Po\u001d=|bP\u0012\u0019\\V\u0007\u000e\u0011G'G5Ik>\u000f\u00031XI#1\\:jiK\u0004}1r\u0017\b\u001a\f1~P( z6\u007fH+(`\b\fL\u001e$n'yY\u0000[^ag+E\u0018Xg\u0004\u0011\u0014^[85\u0012\u001b\u000fBfK\u001a\b\b^Z";
      q[144] = "^\u0000 \u0014Z\u0014L^uG0FOB\u0014ETTO>qKZB\u001f\u0004vGYP\"";
      q[145] = "#~\u0018aa]w-Pz\u001c\u0001%<Aep3r{\u001a;,d$?\u001c{$\u001b\"1Xm\u001c";
      q[146] = "V\rb\u0012H<CV<N0:G#iTL*<W3UM\"MT0N][";
      q[147] = "$E\r-<\u0005!\u001f]rQZw]\ft=h&\u0019T#h?v^Qji@pP\u0015|QSe\u001c\u0015+.UkX\u0003\u0013=@'XTl;NcNl\u007f.\u0002c\u0019\u0013y Fu!";
      q[148] = "\u0007\u00193`>W\u001aOd/P\rT[6!2!\u001c\u001at\u0019l\u0018\u0011\u001d7?:\u0014\u0001-4!4\u0019?'8\u0014\"\u0016\u001d\u001eX\u0007l%\u0017Io\u0006)!\u0017Fc&:\u0012\n=Ul\u0001XI\u0014O!\u001eR\u0016=d\u00169Q50og3\u0016C\u00181 `\u0006\"\u00148aa\u0002\u0012\u0012W\u001dhS\u001d/F\u0019\r\u0010F>r]i\t\u0014\t5#a\u001a\u0013\u0015\tc4\tF\u001a3fnY\u0019w";
      q[149] = "\u000eM\u00195W__\u0018\u0018%hU\u001f\u0005\u00168\nyWDT\u0000T@ZC\u0017&\u0002LJs\u00148\fAty\u0018\r\u001aNV@x\u001eT}\\\u0017O\u001f\u0011y\\\u0018C?\u0002JAcuu9\u0000\u0002Jo8&\n]cD\u000f\u0001\t~nO~\u000bN\bF\u00119X^iJ\u0018xYZYLw\u0004P\u000bVqf\u00005H\r`RDVTR\u0017D~S\u000e\u0002H)";
      q[150] = "\u0011\u0013x\u001e9&HP~[|\u001dCMd\u001d\u0012&\u0011\u00161e|%EZ;\u000e\u007f}KPae";
      q[151] = "W\r8Et+RWh\u001a\u0019t\u0004\u00159\u001cuFPQcE!\u0011P\b5\u0005%oX\u001b2\u0019\u0019";
      q[152] = "\u0017\f'zeV\u0015\u000eq-\u0003JF@I{~N7\"xl:_\u001a\u0002cVHQ73[ DC:\u0006 eq\u0016T\u000btp_j&\u0000~'?M0\u0000_[cU\u00000@lQ}\u0016\u0001rP[RS,k\"=}7\u0011iqOV)&Tnis2\u001cZ&Ef\u0001\u0016~n=n/\"BcZS\u0003#^\u001c=K\u000bRv&8\u0011[\r\u001b%bC\u0014Pe-qD\bl\"#zR\u0013\u001d! aBj";
      q[153] = "TM\u0010\nTUW\u0015\u001e\u0000\u000e>\b\u0018\u0001\u001a\tR:LE@S>TM\u0010\nTUW\u0015\u001e\u0000\u000e>\u0001\n@\u0003VA\u0007\u0004\u0004\u0015n";
      q[154] = "\u0003-\u0004\u0013\u0007&F=\u0010\flp\u00197\u0005\u0000\u0005| 9\u0005\u0010\u0001\u001aGo\u0018\u0010\u0015kDl\u0003\u0000l";
      q[155] = ":\u001fk\u001a0!5G\u007f\u001cA\u007f\u007f\bt\\0u\u001et={0U/\u001fXE8Eh\u0014`A$ecxM^(cjnk@\u0006k\u0017m=C\u007fJ\u001aNxq\u0000}>o=g{Jc[[\u0011%v=u}\u0019#$1[i\u001b\u001dx)M=e\u0011wl[[s\u0005W\u001eMtX:$5o>qqEbj6!p!*NhC{w3[\u0006\u001f%{mI<\u001a\u007f+2$7\u001a8p=F<L!eS";
      q[156] = "\tK\u00075\n?\t\u0014\u0006lo3G\u0005<\u007f\b\f\u0005@\u0010AT'\fW\u0003e/\u0011\u001bjBDV.:L\u001at\u001f9/RA|\u001e.Vi\u001dD\u001d5\u000b@ClT=SC0d\u0015\u0010\u0019y\f5P75V\u00147\u0010/Sh\r>\u0005?)O\u00147?=\u0001x?MW9S@@| + nG1!1\u001aB\u0002\u000eV7\u0007WAp^$\u0000K}7P/\u0016P\f4S4\u0006)";
      q[157] = "\u0019{\b\u0001K1\u001by^V--H7fYUq<V\f8t,/|~\u001dR\u000e)ti\u0006A\f5&~=L4\u001b`R\b_\u0010\u0003`H5p\u0013.BX+]\u0018&\u007fR\u000es\u0005:J{\u000bQq\"D\tYd\u0002\u0005|U^c.=\"Y\u0005P\"\u0000iO\u001eu6<rP6c-\u000ew[$\u0016\u0004:tvg\u0014)\be\b\u0019\u001c:\u000fy4^\u00121\u0019bE]\u0011*\t\u001b";
      q[158] = ",s31HQ<s-01Dp \u001cy\u000e{&6&/S{7i\u001c\b\u000fx<T3\u0011JE\fJ\u0006\u000fLO#p\u0004 ~c\u0013<\u001d\u0013ZA\u001dB\u0013(nQ87!\u0004Qff]\u0013;Jh'J\b\u001fpH\u0006G('Np\u0003q \u0007`N\u0003`\u007f<|\\c2\u0007-La;N\r>zEfL\"A\u000eZ81p{_\u001c;nAxPM\"0?pCJ>\fx~H\\%}{}SL\\";
   }

   public static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Class z(long var0) {
      Class var3 = null;
      int var2 = y(var0);
      Object var4 = q[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(r[var2]);
            q[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static int y(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (r[var2] != null) {
         return var2;
      } else {
         Object var3 = q[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 21;
               case 2 -> 53;
               case 3 -> 49;
               case 4 -> 63;
               case 5 -> 29;
               case 6 -> 22;
               case 7 -> 8;
               case 8 -> 5;
               case 9 -> 43;
               case 10 -> 48;
               case 11 -> 3;
               case 12 -> 20;
               case 13 -> 16;
               case 14 -> 41;
               case 15 -> 7;
               case 16 -> 31;
               case 17 -> 36;
               case 18 -> 11;
               case 19 -> 46;
               case 20 -> 19;
               case 21 -> 59;
               case 22 -> 47;
               case 23 -> 40;
               case 24 -> 54;
               case 25 -> 45;
               case 26 -> 17;
               case 27 -> 32;
               case 28 -> 15;
               case 29 -> 6;
               case 30 -> 52;
               case 31 -> 1;
               case 32 -> 9;
               case 33 -> 55;
               case 34 -> 44;
               case 35 -> 51;
               case 36 -> 39;
               case 37 -> 27;
               case 38 -> 24;
               case 39 -> 14;
               case 40 -> 0;
               case 41 -> 37;
               case 42 -> 38;
               case 43 -> 61;
               case 44 -> 42;
               case 45 -> 25;
               case 46 -> 35;
               case 47 -> 2;
               case 48 -> 12;
               case 49 -> 56;
               case 50 -> 34;
               case 51 -> 33;
               case 52 -> 50;
               case 53 -> 13;
               case 54 -> 62;
               case 55 -> 26;
               case 56 -> 60;
               case 57 -> 57;
               case 58 -> 30;
               case 59 -> 28;
               case 60 -> 10;
               case 61 -> 58;
               case 62 -> 18;
               default -> 4;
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

            r[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field A(long var0) {
      int var2 = y(var0);
      Object var3 = q[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = r[var2];
         int var5 = var4.indexOf(8);
         Class var6 = z(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = z(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = m(var10, var8, var9);
            if (var11 != null) {
               q[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = n(var12[var13], var8, var9);
                  if (var11 != null) {
                     q[var2] = var11;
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
               var10 = z(373274940869954L);
            }
         }
      }
   }

   public void m$$lhgqNl4i4mXKiRzhmhaAi40WDXpYdKYKzosFsaZpYCQJZVWpMhosyal5uH8Ig5NS1asLmTIHewmVGCAmz4wAvYouvSoIr1y4v(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc2_w 6063610854915029
      // 004: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifne 17b
      // 00c: aload 0
      // 00d: getfield me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$nLIgvzqxda5Go5skbMp27V4ZVggCqOK85MKOmmec8ZgpwFRV7xWp1vZwjpSlTuECeYbOT6bmqhYsFHeOsGnJ82kaNEVVHaxvF Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 010: ldc2_w 10145188403377878
      // 013: invokedynamic ã (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018: checkcast java/lang/Boolean
      // 01b: ldc2_w 10876049268765202
      // 01e: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ifeq 17b
      // 026: goto 02d
      // 029: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02c: athrow
      // 02d: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 030: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 033: ldc2_w 5830631851213997
      // 036: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 17b
      // 03e: goto 045
      // 041: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 044: athrow
      // 045: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv Lme/mioclient/m$$WAXM39U0rWo2IkPSiWglt9ZhUVs7a1uQ4EJVQ5LOGMa6awAZwudusiKMYKx230zT3BG6TMXI60QmrYpLlL5fpGKkuaSOalCKm;
      // 048: sipush 16210
      // 04b: ldc2_w 7390076712240272002
      // 04e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 051: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 054: bipush 4
      // 055: ishl
      // 056: ixor
      // 057: iload 1
      // 058: iadd
      // 059: bipush 5
      // 05a: iushr
      // 05b: sipush 18875
      // 05e: ldc2_w 5178189249928897660
      // 061: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 064: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 067: bipush 4
      // 068: ishl
      // 069: ixor
      // 06a: iload 1
      // 06b: iadd
      // 06c: sipush 24405
      // 06f: ldc2_w 7123267719548318380
      // 072: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 075: ishl
      // 076: ior
      // 077: iload 1
      // 078: sipush 3567
      // 07b: ldc2_w 286492221125976134
      // 07e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 081: iushr
      // 082: ixor
      // 083: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 086: isub
      // 087: ldc2_w 11060785941747787
      // 08a: invokedynamic ã (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifne 17b
      // 092: goto 099
      // 095: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 098: athrow
      // 099: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 09c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 09f: sipush 8333
      // 0a2: ldc2_w 5269442062398344534
      // 0a5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0a8: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ab: bipush 4
      // 0ac: ishl
      // 0ad: ixor
      // 0ae: iload 1
      // 0af: iadd
      // 0b0: bipush 5
      // 0b1: iushr
      // 0b2: sipush 23077
      // 0b5: ldc2_w 8726936088466175981
      // 0b8: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0bb: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0be: bipush 4
      // 0bf: ishl
      // 0c0: ixor
      // 0c1: iload 1
      // 0c2: iadd
      // 0c3: sipush 24405
      // 0c6: ldc2_w 7123267719548318380
      // 0c9: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0cc: ishl
      // 0cd: ior
      // 0ce: iload 1
      // 0cf: sipush 3567
      // 0d2: ldc2_w 286492221125976134
      // 0d5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0d8: iushr
      // 0d9: ixor
      // 0da: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0dd: isub
      // 0de: ldc2_w 9685951186355428
      // 0e1: invokedynamic µ (Ljava/lang/Object;IJ)Ljava/util/List; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w 6696345957045493
      // 0e9: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: sipush 9882
      // 0f1: ldc2_w 8115168775628311335
      // 0f4: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0f7: ldc2_w 6669031220927453
      // 0fa: invokedynamic µ (IJ)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: iload 1
      // 100: sipush 27987
      // 103: ldc2_w 3669712284798484632
      // 106: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 109: isub
      // 10a: ixor
      // 10b: sipush 18142
      // 10e: ldc2_w 3030126443709999909
      // 111: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 114: iadd
      // 115: sipush 26086
      // 118: ldc2_w 6507361727493244993
      // 11b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 11e: ishl
      // 11f: sipush 17952
      // 122: ldc2_w 3517672078407969691
      // 125: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 128: ldc2_w 6669031220927453
      // 12b: invokedynamic µ (IJ)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: iload 1
      // 131: sipush 18162
      // 134: ldc2_w 7889288936050404222
      // 137: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 13a: isub
      // 13b: ixor
      // 13c: sipush 29606
      // 13f: ldc2_w 1744075817574112811
      // 142: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 145: iadd
      // 146: sipush 26086
      // 149: ldc2_w 6507361727493244993
      // 14c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 14f: iushr
      // 150: ior
      // 151: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 154: sipush 30938
      // 157: ldc2_w 1757759014886741355
      // 15a: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 15d: iadd
      // 15e: ixor
      // 15f: ldc2_w 10060696187626706
      // 162: invokedynamic µ (IJ)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: sipush 18162
      // 16a: ldc2_w 7889288936050404222
      // 16d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 170: isub
      // 171: if_icmpgt 180
      // 174: goto 17b
      // 177: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17a: athrow
      // 17b: return
      // 17c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17f: athrow
      // 180: new net/minecraft/util/math/Vec3d
      // 183: dup
      // 184: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 187: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 18a: ldc2_w 9899629188589462
      // 18d: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w 6820630028617787
      // 195: invokedynamic µ (DJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: sipush 28973
      // 19d: ldc2_w 1973468047553969564
      // 1a0: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 1a3: ldc2_w 7494646515994437
      // 1a6: invokedynamic µ (JJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: dadd
      // 1ac: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1af: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1b2: ldc2_w 10223936504026111
      // 1b5: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1bd: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1c0: ldc2_w 8010172248998019
      // 1c3: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w 6820630028617787
      // 1cb: invokedynamic µ (DJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: sipush 17583
      // 1d3: ldc2_w 1819216608604817423
      // 1d6: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 1d9: ldc2_w 7494646515994437
      // 1dc: invokedynamic µ (JJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: dadd
      // 1e2: invokespecial net/minecraft/util/math/Vec3d.<init> (DDD)V
      // 1e5: astore 2
      // 1e6: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1e9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1ec: aload 2
      // 1ed: getfield net/minecraft/util/math/Vec3d.field_1352 D
      // 1f0: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1f3: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1f6: ldc2_w 9899629188589462
      // 1f9: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: dsub
      // 1ff: sipush 17583
      // 202: ldc2_w 1819216608604817423
      // 205: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 208: ldc2_w 7494646515994437
      // 20b: invokedynamic µ (JJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: dmul
      // 211: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 214: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 217: ldc2_w 8802806730521937
      // 21a: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc2_w 9419253662196582
      // 222: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: aload 2
      // 228: getfield net/minecraft/util/math/Vec3d.field_1350 D
      // 22b: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 22e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 231: ldc2_w 8010172248998019
      // 234: invokedynamic ã (Ljava/lang/Object;J)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: dsub
      // 23a: sipush 17583
      // 23d: ldc2_w 1819216608604817423
      // 240: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 243: ldc2_w 7494646515994437
      // 246: invokedynamic µ (JJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: dmul
      // 24c: ldc2_w 7098265807034375
      // 24f: invokedynamic ã (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 257: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 25a: aload 2
      // 25b: ldc2_w 6926743957186739
      // 25e: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: return
   }

   public List m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(List param1, BlockPos param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc2_w 7297701683812648
      // 004: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: istore 4
      // 00b: getstatic net/minecraft/block/Blocks.field_10540 Lnet/minecraft/block/Block;
      // 00e: ldc2_w 7246651543473035
      // 011: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: astore 5
      // 018: iload 4
      // 01a: bipush -1
      // 01b: if_icmpeq 063
      // 01e: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 021: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 024: ldc2_w 8324033457017521
      // 027: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: iload 4
      // 02e: ldc2_w 4796324110714877
      // 031: invokedynamic ã (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ldc2_w 7123494207354978
      // 039: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 7
      // 040: aload 7
      // 042: instanceof net/minecraft/item/BlockItem
      // 045: ifeq 063
      // 048: aload 7
      // 04a: checkcast net/minecraft/item/BlockItem
      // 04d: astore 6
      // 04f: aload 6
      // 051: ldc2_w 8980149139137848
      // 054: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 7246651543473035
      // 05c: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 5
      // 063: new java/util/ArrayList
      // 066: dup
      // 067: invokespecial java/util/ArrayList.<init> ()V
      // 06a: astore 6
      // 06c: aload 1
      // 06d: aload 2
      // 06e: ldc2_w 6587473119570017
      // 071: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w 8407576347922836
      // 079: invokedynamic µ (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w 8080044648141666
      // 081: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: pop
      // 087: aload 0
      // 088: iload 3
      // 089: sipush 20628
      // 08c: ldc2_w 8991701258805722461
      // 08f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 092: sipush 29575
      // 095: ldc2_w 5075390417337589297
      // 098: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 09b: iushr
      // 09c: sipush 7700
      // 09f: ldc2_w 3971530886289650598
      // 0a2: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0a5: sipush 25822
      // 0a8: ldc2_w 4667099575882189170
      // 0ab: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0ae: ishl
      // 0af: ior
      // 0b0: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b3: ixor
      // 0b4: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b7: sipush 24023
      // 0ba: ldc2_w 7642057230352625667
      // 0bd: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0c0: iand
      // 0c1: isub
      // 0c2: sipush 3926
      // 0c5: ldc2_w 1725771626200490625
      // 0c8: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0cb: ishl
      // 0cc: sipush 7700
      // 0cf: ldc2_w 3971530886289650598
      // 0d2: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0d5: sipush 29575
      // 0d8: ldc2_w 5075390417337589297
      // 0db: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0de: iushr
      // 0df: sipush 7700
      // 0e2: ldc2_w 3971530886289650598
      // 0e5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0e8: sipush 29352
      // 0eb: ldc2_w 502927280685522752
      // 0ee: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0f1: ishl
      // 0f2: ior
      // 0f3: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f6: ixor
      // 0f7: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0fa: sipush 24023
      // 0fd: ldc2_w 7642057230352625667
      // 100: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 103: iand
      // 104: isub
      // 105: sipush 27558
      // 108: ldc2_w 4861956942983235170
      // 10b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 10e: iushr
      // 10f: ior
      // 110: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 113: sipush 3567
      // 116: ldc2_w 286492221125976134
      // 119: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 11c: ishl
      // 11d: ixor
      // 11e: ldc2_w 9563170995361210
      // 121: invokedynamic ã (Ljava/lang/Object;IIJ)Ljava/util/List; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: astore 7
      // 128: aload 7
      // 12a: ldc2_w 6201706395221604
      // 12d: invokedynamic ã (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: astore 8
      // 134: aload 8
      // 136: ldc2_w 9170189602752915
      // 139: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ifeq 790
      // 141: aload 8
      // 143: ldc2_w 7418626213349772
      // 146: invokedynamic ã (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: checkcast net/minecraft/util/math/Vec3d
      // 14e: astore 9
      // 150: aload 2
      // 151: aload 9
      // 153: ldc2_w 6004320422159625
      // 156: invokedynamic µ (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w 9574304251911909
      // 15e: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: astore 10
      // 165: aload 9
      // 167: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 16a: sipush 25465
      // 16d: ldc2_w 1165614034579664852
      // 170: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 173: ldc2_w 7494646515994437
      // 176: invokedynamic µ (JJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: dcmpl
      // 17c: ifne 36d
      // 17f: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv Lme/mioclient/m$$WAXM39U0rWo2IkPSiWglt9ZhUVs7a1uQ4EJVQ5LOGMa6awAZwudusiKMYKx230zT3BG6TMXI60QmrYpLlL5fpGKkuaSOalCKm;
      // 182: aload 10
      // 184: sipush 18966
      // 187: ldc2_w 3666644835136153527
      // 18a: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 18d: sipush 31379
      // 190: ldc2_w 3509781460687525717
      // 193: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 196: iushr
      // 197: sipush 12164
      // 19a: ldc2_w 5224854419934659173
      // 19d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1a0: iand
      // 1a1: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a4: sipush 21630
      // 1a7: ldc2_w 2283940882097650077
      // 1aa: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1ad: iand
      // 1ae: ixor
      // 1af: sipush 31445
      // 1b2: ldc2_w 893650326594754341
      // 1b5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1b8: ishl
      // 1b9: sipush 24930
      // 1bc: ldc2_w 4325775251882904723
      // 1bf: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1c2: sipush 26086
      // 1c5: ldc2_w 6507361727493244993
      // 1c8: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1cb: iushr
      // 1cc: sipush 21630
      // 1cf: ldc2_w 2283940882097650077
      // 1d2: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1d5: iand
      // 1d6: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d9: sipush 3567
      // 1dc: ldc2_w 286492221125976134
      // 1df: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1e2: iushr
      // 1e3: sipush 21630
      // 1e6: ldc2_w 2283940882097650077
      // 1e9: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1ec: iand
      // 1ed: ixor
      // 1ee: sipush 26086
      // 1f1: ldc2_w 6507361727493244993
      // 1f4: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1f7: ishl
      // 1f8: ior
      // 1f9: sipush 24930
      // 1fc: ldc2_w 4325775251882904723
      // 1ff: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 202: sipush 3567
      // 205: ldc2_w 286492221125976134
      // 208: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 20b: iushr
      // 20c: sipush 21630
      // 20f: ldc2_w 2283940882097650077
      // 212: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 215: iand
      // 216: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 219: sipush 26086
      // 21c: ldc2_w 6507361727493244993
      // 21f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 222: iushr
      // 223: sipush 21630
      // 226: ldc2_w 2283940882097650077
      // 229: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 22c: iand
      // 22d: ixor
      // 22e: sipush 3567
      // 231: ldc2_w 286492221125976134
      // 234: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 237: ishl
      // 238: ior
      // 239: sipush 24930
      // 23c: ldc2_w 4325775251882904723
      // 23f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 242: sipush 21630
      // 245: ldc2_w 2283940882097650077
      // 248: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 24b: iand
      // 24c: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24f: sipush 31445
      // 252: ldc2_w 893650326594754341
      // 255: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 258: iushr
      // 259: sipush 21630
      // 25c: ldc2_w 2283940882097650077
      // 25f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 262: iand
      // 263: ixor
      // 264: ior
      // 265: ldc2_w 10758003339778640
      // 268: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ifeq 28f
      // 270: goto 277
      // 273: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 276: athrow
      // 277: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 27a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 27d: ldc2_w 5830631851213997
      // 280: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ifeq 134
      // 288: goto 28f
      // 28b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28e: athrow
      // 28f: aload 0
      // 290: getfield me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$sWg65r7ZA7rPdHfYvc2sKgkfEir8ZVqESqne8suyzRUL9k1C5ghnZsdvzP9sIGJGJTfVSHBntyQSlBcmeSUaCcpUf7U5kiPHa Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 293: ldc2_w 10145188403377878
      // 296: invokedynamic ã (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: checkcast java/lang/Boolean
      // 29e: ldc2_w 10876049268765202
      // 2a1: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ifeq 134
      // 2a9: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2ac: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2af: ldc2_w 5875972319455103
      // 2b2: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ifne 134
      // 2ba: aload 10
      // 2bc: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yuD7DQGnlSifdHSHGJjXTYajTSiyYO69Q1npWl5zdtnKX4Ns5ZbVz0NwVy5YkxqEVBR5uBl73xMbT4ym2ghXgMrohoNSptDzl Lme/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg;
      // 2bf: sipush 23565
      // 2c2: ldc2_w 4753756778007081471
      // 2c5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 2c8: sipush 3926
      // 2cb: ldc2_w 1725771626200490625
      // 2ce: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 2d1: iushr
      // 2d2: sipush 3167
      // 2d5: ldc2_w 6801183143899652497
      // 2d8: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 2db: sipush 27558
      // 2de: ldc2_w 4861956942983235170
      // 2e1: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 2e4: ishl
      // 2e5: ior
      // 2e6: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e9: bipush 3
      // 2ea: ishl
      // 2eb: ixor
      // 2ec: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ef: sipush 24023
      // 2f2: ldc2_w 7642057230352625667
      // 2f5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 2f8: iand
      // 2f9: isub
      // 2fa: sipush 13432
      // 2fd: ldc2_w 6269670467389544911
      // 300: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 303: iushr
      // 304: sipush 3167
      // 307: ldc2_w 6801183143899652497
      // 30a: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 30d: sipush 3926
      // 310: ldc2_w 1725771626200490625
      // 313: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 316: iushr
      // 317: sipush 3167
      // 31a: ldc2_w 6801183143899652497
      // 31d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 320: sipush 27558
      // 323: ldc2_w 4861956942983235170
      // 326: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 329: ishl
      // 32a: ior
      // 32b: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 32e: bipush 3
      // 32f: ishl
      // 330: ixor
      // 331: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 334: sipush 24023
      // 337: ldc2_w 7642057230352625667
      // 33a: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 33d: iand
      // 33e: isub
      // 33f: sipush 13647
      // 342: ldc2_w 3789093146421418154
      // 345: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 348: ishl
      // 349: ior
      // 34a: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34d: sipush 3567
      // 350: ldc2_w 286492221125976134
      // 353: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 356: iushr
      // 357: ixor
      // 358: ldc2_w 6976997212469516
      // 35b: invokedynamic ã (Ljava/lang/Object;IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: invokevirtual net/minecraft/util/math/BlockPos.equals (Ljava/lang/Object;)Z
      // 363: ifeq 36d
      // 366: goto 134
      // 369: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 36c: athrow
      // 36d: aload 5
      // 36f: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 372: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 375: getstatic net/minecraft/util/math/BlockPos.field_10980 Lnet/minecraft/util/math/BlockPos;
      // 378: ldc2_w 4891635465444502
      // 37b: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/shape/VoxelShape; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: astore 11
      // 382: aload 11
      // 384: ldc2_w 9081597458981329
      // 387: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: ifeq 39f
      // 38f: new net/minecraft/util/math/Box
      // 392: dup
      // 393: aload 10
      // 395: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 398: goto 3b3
      // 39b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 39e: athrow
      // 39f: aload 11
      // 3a1: ldc2_w 6431769204584452
      // 3a4: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: aload 10
      // 3ab: ldc2_w 10910709488380574
      // 3ae: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: astore 12
      // 3b5: aload 0
      // 3b6: aload 10
      // 3b8: sipush 30925
      // 3bb: ldc2_w 9116803686609261855
      // 3be: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3c1: bipush 5
      // 3c2: iushr
      // 3c3: sipush 17390
      // 3c6: ldc2_w 8675522315444727298
      // 3c9: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3cc: sipush 24405
      // 3cf: ldc2_w 7123267719548318380
      // 3d2: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3d5: ishl
      // 3d6: ior
      // 3d7: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3da: sipush 3926
      // 3dd: ldc2_w 1725771626200490625
      // 3e0: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3e3: ishl
      // 3e4: ixor
      // 3e5: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3e8: sipush 24023
      // 3eb: ldc2_w 7642057230352625667
      // 3ee: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3f1: iand
      // 3f2: isub
      // 3f3: sipush 10982
      // 3f6: ldc2_w 7883314050302265123
      // 3f9: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3fc: iushr
      // 3fd: sipush 17390
      // 400: ldc2_w 8675522315444727298
      // 403: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 406: bipush 5
      // 407: iushr
      // 408: sipush 17390
      // 40b: ldc2_w 8675522315444727298
      // 40e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 411: sipush 24405
      // 414: ldc2_w 7123267719548318380
      // 417: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 41a: ishl
      // 41b: ior
      // 41c: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 41f: sipush 3926
      // 422: ldc2_w 1725771626200490625
      // 425: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 428: ishl
      // 429: ixor
      // 42a: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 42d: sipush 24023
      // 430: ldc2_w 7642057230352625667
      // 433: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 436: iand
      // 437: isub
      // 438: sipush 4134
      // 43b: ldc2_w 4640570702876671445
      // 43e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 441: ishl
      // 442: ior
      // 443: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 446: sipush 26086
      // 449: ldc2_w 6507361727493244993
      // 44c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 44f: iushr
      // 450: ixor
      // 451: ldc2_w 8504050357637073
      // 454: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: aload 10
      // 45b: sipush 23463
      // 45e: ldc2_w 8399786811070879507
      // 461: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 464: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 467: sipush 24023
      // 46a: ldc2_w 7642057230352625667
      // 46d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 470: iand
      // 471: i2l
      // 472: lsub
      // 473: l2i
      // 474: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 477: sipush 26086
      // 47a: ldc2_w 6507361727493244993
      // 47d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 480: iushr
      // 481: sipush 24023
      // 484: ldc2_w 7642057230352625667
      // 487: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 48a: iand
      // 48b: sipush 24023
      // 48e: ldc2_w 7642057230352625667
      // 491: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 494: iand
      // 495: ixor
      // 496: sipush 26086
      // 499: ldc2_w 6507361727493244993
      // 49c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 49f: ishl
      // 4a0: sipush 18285
      // 4a3: ldc2_w 7840122430116957144
      // 4a6: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.d (IJ)J
      // 4a9: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4ac: sipush 26086
      // 4af: ldc2_w 6507361727493244993
      // 4b2: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 4b5: iushr
      // 4b6: sipush 24023
      // 4b9: ldc2_w 7642057230352625667
      // 4bc: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 4bf: iand
      // 4c0: i2l
      // 4c1: lsub
      // 4c2: l2i
      // 4c3: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4c6: sipush 24023
      // 4c9: ldc2_w 7642057230352625667
      // 4cc: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 4cf: iand
      // 4d0: sipush 24023
      // 4d3: ldc2_w 7642057230352625667
      // 4d6: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 4d9: iand
      // 4da: ixor
      // 4db: ior
      // 4dc: ldc2_w 8726637348939447
      // 4df: invokedynamic µ (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: istore 13
      // 4e6: iload 13
      // 4e8: ifeq 518
      // 4eb: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4ee: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4f1: ldc2_w 4513222961261089
      // 4f4: invokedynamic ã (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: new net/minecraft/util/math/Box
      // 4fc: dup
      // 4fd: aload 10
      // 4ff: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 502: ldc2_w 6499175870889951
      // 505: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: istore 14
      // 50c: iload 14
      // 50e: ifne 518
      // 511: goto 134
      // 514: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 517: athrow
      // 518: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 51b: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 51e: ldc_w net/minecraft/entity/LivingEntity
      // 521: aload 12
      // 523: aload 12
      // 525: invokedynamic test (Lnet/minecraft/util/math/Box;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lnet/minecraft/util/math/Box;Lnet/minecraft/entity/LivingEntity;)Z, (Lnet/minecraft/entity/LivingEntity;)Z ]
      // 52a: ldc2_w 5968259994612662
      // 52d: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: ldc2_w 10281919098320778
      // 535: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: ifne 593
      // 53d: aload 1
      // 53e: aload 10
      // 540: ldc2_w 6587473119570017
      // 543: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: ldc2_w 8407576347922836
      // 54b: invokedynamic µ (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 550: ldc2_w 8264643515876365
      // 553: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: ifne 593
      // 55b: goto 562
      // 55e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 561: athrow
      // 562: aload 9
      // 564: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 567: iload 3
      // 568: i2d
      // 569: dcmpl
      // 56a: ifne 593
      // 56d: goto 574
      // 570: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 573: athrow
      // 574: aload 6
      // 576: aload 0
      // 577: aload 1
      // 578: aload 10
      // 57a: iload 3
      // 57b: ldc2_w 7825576697095128
      // 57e: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJ)Ljava/util/List; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: ldc2_w 7557115482664824
      // 586: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: pop
      // 58c: goto 78d
      // 58f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 592: athrow
      // 593: iload 13
      // 595: ifeq 59f
      // 598: goto 134
      // 59b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 59e: athrow
      // 59f: aload 10
      // 5a1: sipush 14384
      // 5a4: ldc2_w 7003983155874944406
      // 5a7: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5aa: sipush 29575
      // 5ad: ldc2_w 5075390417337589297
      // 5b0: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5b3: iushr
      // 5b4: sipush 3865
      // 5b7: ldc2_w 8004851950918132435
      // 5ba: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5bd: sipush 29352
      // 5c0: ldc2_w 502927280685522752
      // 5c3: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5c6: ishl
      // 5c7: ior
      // 5c8: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5cb: ixor
      // 5cc: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5cf: sipush 24023
      // 5d2: ldc2_w 7642057230352625667
      // 5d5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5d8: iand
      // 5d9: isub
      // 5da: sipush 3926
      // 5dd: ldc2_w 1725771626200490625
      // 5e0: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5e3: ishl
      // 5e4: sipush 3865
      // 5e7: ldc2_w 8004851950918132435
      // 5ea: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5ed: sipush 29575
      // 5f0: ldc2_w 5075390417337589297
      // 5f3: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 5f6: iushr
      // 5f7: sipush 3865
      // 5fa: ldc2_w 8004851950918132435
      // 5fd: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 600: sipush 29352
      // 603: ldc2_w 502927280685522752
      // 606: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 609: ishl
      // 60a: ior
      // 60b: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 60e: ixor
      // 60f: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 612: sipush 24023
      // 615: ldc2_w 7642057230352625667
      // 618: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 61b: iand
      // 61c: isub
      // 61d: sipush 27558
      // 620: ldc2_w 4861956942983235170
      // 623: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 626: iushr
      // 627: ior
      // 628: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 62b: sipush 3567
      // 62e: ldc2_w 286492221125976134
      // 631: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 634: ishl
      // 635: ixor
      // 636: ldc2_w 11029417212147041
      // 639: invokedynamic µ (IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: sipush 7400
      // 641: ldc2_w 1535331865823703350
      // 644: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 647: sipush 29575
      // 64a: ldc2_w 5075390417337589297
      // 64d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 650: iushr
      // 651: sipush 280
      // 654: ldc2_w 4761534279521627307
      // 657: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 65a: sipush 29352
      // 65d: ldc2_w 502927280685522752
      // 660: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 663: ishl
      // 664: ior
      // 665: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 668: ixor
      // 669: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 66c: sipush 24023
      // 66f: ldc2_w 7642057230352625667
      // 672: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 675: iand
      // 676: isub
      // 677: sipush 3926
      // 67a: ldc2_w 1725771626200490625
      // 67d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 680: ishl
      // 681: sipush 280
      // 684: ldc2_w 4761534279521627307
      // 687: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 68a: sipush 29575
      // 68d: ldc2_w 5075390417337589297
      // 690: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 693: iushr
      // 694: sipush 280
      // 697: ldc2_w 4761534279521627307
      // 69a: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 69d: sipush 29352
      // 6a0: ldc2_w 502927280685522752
      // 6a3: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6a6: ishl
      // 6a7: ior
      // 6a8: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6ab: ixor
      // 6ac: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6af: sipush 24023
      // 6b2: ldc2_w 7642057230352625667
      // 6b5: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6b8: iand
      // 6b9: isub
      // 6ba: sipush 27558
      // 6bd: ldc2_w 4861956942983235170
      // 6c0: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6c3: iushr
      // 6c4: ior
      // 6c5: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6c8: sipush 3567
      // 6cb: ldc2_w 286492221125976134
      // 6ce: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6d1: ishl
      // 6d2: ixor
      // 6d3: ldc2_w 8695126964806289
      // 6d6: invokedynamic µ (Ljava/lang/Object;ZIJ)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6db: astore 14
      // 6dd: aload 14
      // 6df: ifnonnull 780
      // 6e2: aload 10
      // 6e4: sipush 14334
      // 6e7: ldc2_w 721701001525156368
      // 6ea: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6ed: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6f0: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6f3: bipush 1
      // 6f4: ishl
      // 6f5: ixor
      // 6f6: ixor
      // 6f7: bipush 3
      // 6f8: iushr
      // 6f9: sipush 25595
      // 6fc: ldc2_w 4400506991652343365
      // 6ff: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 702: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 705: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 708: bipush 1
      // 709: ishl
      // 70a: ixor
      // 70b: ixor
      // 70c: sipush 10502
      // 70f: ldc2_w 8523679163481507029
      // 712: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 715: ishl
      // 716: ior
      // 717: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 71a: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 71d: bipush 1
      // 71e: iushr
      // 71f: ixor
      // 720: ixor
      // 721: bipush 1
      // 722: sipush 12570
      // 725: ldc2_w 4139187401982794950
      // 728: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 72b: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 72e: sipush 24023
      // 731: ldc2_w 7642057230352625667
      // 734: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 737: iand
      // 738: isub
      // 739: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 73c: sipush 26086
      // 73f: ldc2_w 6507361727493244993
      // 742: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 745: iushr
      // 746: sipush 24023
      // 749: ldc2_w 7642057230352625667
      // 74c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 74f: iand
      // 750: iadd
      // 751: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 754: ixor
      // 755: ldc2_w 11029417212147041
      // 758: invokedynamic µ (IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75d: ldc2_w 8517287690409879
      // 760: invokedynamic µ (Ljava/lang/Object;IZZJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 765: astore 15
      // 767: aload 15
      // 769: ifnull 780
      // 76c: aload 6
      // 76e: aload 15
      // 770: ldc2_w 8080044648141666
      // 773: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 778: pop
      // 779: goto 780
      // 77c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 77f: athrow
      // 780: aload 6
      // 782: aload 10
      // 784: ldc2_w 8080044648141666
      // 787: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78c: pop
      // 78d: goto 134
      // 790: aload 6
      // 792: areturn
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(List var1) {
   }

   public Comparator m$$1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv(int var1) {
      try {
         if (g<"ã">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$GV15UTw3kLR82oGsw8ilqJtqU0uksvKxjy2ODAb5LdqeTy7Zjx5GibtnFYsv7NGRRKVFwnGcNFD9tFMvcaMtT6ADY4sJHJppo,
               (
                     (
                           (c(9186, 8002278318137888311L) ^ var1 + c(8330, 8020241358733397374L)) + c(26086, 6507361727493244993L)
                                 >>> c(26086, 6507361727493244993L)
                              | (c(16787, 3661394473792351354L) ^ var1 + c(29575, 5075390417337589297L)) + c(26086, 6507361727493244993L)
                                 << c(2921, 1579224367746115248L) - c(26086, 6507361727493244993L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  - c(29575, 5075390417337589297L),
               7755698823669487L
            )
            <= g<"µ">(d(3055, 6814842987016931142L), 7494646515994437L)) {
            return g<"µ">(
               (Function<BlockPos, Float>)var1x -> g<"µ">(
                  g<"ã">(
                     this,
                     g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 7891843872028100L),
                     var1x,
                     (
                              (int)(
                                    d(5669, 8322750101236832906L)
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & c(31104, 3492557733457007695L)
                                       )
                                 )
                                 & c(24023, 7642057230352625667L)
                           )
                           << c(30920, 6580451780567930211L)
                        | (int)(
                              (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> c(26086, 6507361727493244993L)
                                       & c(24023, 7642057230352625667L)
                                 )
                                 - d(30341, 5538683281247091250L)
                           )
                           & c(24023, 7642057230352625667L),
                     6132250494761442L
                  ),
                  4688383582711348L
               ),
               9470420290110684L
            );
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return g<"µ">(
         (Function<BlockPos, Float>)var1x -> g<"µ">(
            g<"ã">(
               this,
               g<"µ">(
                  c(860, 381833847046205098L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << 2
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 1
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << 1,
                  6866271736176549L
               ),
               var1x,
               (
                        (int)(
                              d(11822, 2678284517550580365L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                           )
                           & c(24023, 7642057230352625667L)
                     )
                     << c(26086, 6507361727493244993L)
                  | (int)(
                        (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> c(26086, 6507361727493244993L)
                                 & c(24023, 7642057230352625667L)
                           )
                           - d(19227, 7005046166645475253L)
                     )
                     & c(24023, 7642057230352625667L),
               5706975579840004L
            ),
            4688383582711348L
         ),
         9470420290110684L
      );
   }

   @m$$zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      if (g<"ã">(var1, 9792256962490107L) instanceof PlayerPositionLookS2CPacket var2) {
         try {
            if (g<"ã">(
                  g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5383962406134609L),
                  g<"ã">(g<"ã">(var2, 7705549793835546L), 10606911242798418L),
                  10814975998460758L
               )
               > g<"µ">(d(13601, 2092206657296103821L), 7494646515994437L)) {
               this.m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu = g<"ã">(
                     g<"ã">(var2, 7705549793835546L), 10606911242798418L
                  )
                  .field_1351;
               g<"ã">(
                  g<"ã">(
                     92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8,
                     c(13054, 7853439258051665683L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & c(24023, 7642057230352625667L)
                           )
                           + (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> c(26086, 6507361727493244993L)
                                 & c(24023, 7642057230352625667L)
                           )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
                     5122255672650102L
                  ),
                  (
                        (
                                    (c(13100, 6239935733664800460L) >>> 5 | c(5991, 8214591465114008287L) << c(21275, 3511540403606470339L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << c(26924, 1144966425356272857L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                              >>> c(11753, 2058683911534362692L)
                           | (
                                    (c(5991, 8214591465114008287L) >>> 5 | c(5991, 8214591465114008287L) << c(24405, 7123267719548318380L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << c(3926, 1725771626200490625L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                              << c(23016, 3647742000081286214L)
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> c(26086, 6507361727493244993L),
                  8199221277885522L
               );
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }
   }

   public float m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(float var1, BlockPos var2, int var3) {
      return g<"µ">(
            var1,
            g<"µ">(
               g<"ã">(var2, 9725707721980516L),
               (int)(
                  d(6542, 1523755094291076392L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << c(3567, 286492221125976134L)
                     ^ var3 >>> c(3567, 286492221125976134L)
               ),
               5243057889658933L
            )[0],
            5625777703059429L
         )
         + g<"ã">(var2, 5304353857454858L)
            * g<"µ">(
               (
                     (
                              (c(10045, 1938646721901120141L) ^ c(17240, 7970572356593561254L))
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ var3
                                    )
                                 ^ var3 + c(4330, 4610588929277066538L)
                           )
                           >>> c(11419, 1193873110660301168L)
                        | (
                              (c(11501, 4049852269163528519L) ^ c(100, 6790060983561219493L))
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ var3
                                    )
                                 ^ var3 + c(21224, 7062630988203802452L)
                           )
                           << c(1516, 701536003579340820L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     + c(29575, 5075390417337589297L),
               7608896632657060L
            );
   }

   public int m$$D3v71mugQrHeDKLmMzhi1aMSzx5DHixAq0tQB2QojiFIWxk9skSP3Vqlod9KusTpb4AHqnCJjncdjnKXDEFr2rHyaqVO1EB1G() {
      return (
               (int)(
                     d(22402, 1773255459251788596L)
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> c(26086, 6507361727493244993L)
                              & c(24023, 7642057230352625667L)
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & c(24023, 7642057230352625667L)
                        )
                  )
                  & c(24023, 7642057230352625667L)
            )
            << c(26086, 6507361727493244993L)
         | (int)(
               d(18795, 9049203001551881673L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> c(26086, 6507361727493244993L)
                        & c(24023, 7642057230352625667L)
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & c(24023, 7642057230352625667L)
                  )
            )
            & c(24023, 7642057230352625667L);
   }

   public List m$$Ls9RIwOD9TTRE3MpdbVXPuFDiWW4Q5x12iHpULh2HCc954cwwVX4QUml5gWiofVItBVvqzIkoRcnRd1OS8i0ZOKrSvkjd2WJR(int var1, int var2) {
      Vec3d[] var10000 = new Vec3d[(
            (
                  (
                              c(19396, 8348599449222948454L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 4
                           )
                           + var2
                        >>> 5
                     | (
                              c(22896, 6687037542749582525L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 4
                           )
                           + var2
                        << c(24405, 7123267719548318380L)
               )
               ^ var2 >>> c(21568, 739268095444498850L)
         )
         - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁];
      var10000[0] = new Vec3d(g<"µ">(d(19908, 2092653280855556460L), 7494646515994437L), var1, 0.0);
      var10000[1] = new Vec3d(g<"µ">(d(12802, 4251373952363822759L), 7494646515994437L), var1, 0.0);
      var10000[(
            c(24227, 1204477490556285772L)
                  + (
                     ~var2
                        & āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
               ^ var2 >>> 3
         )
         - (
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 2
         )] = new Vec3d(0.0, var1, g<"µ">(d(25866, 9108622709142563246L), 7494646515994437L));
      var10000[(
               c(32144, 6270435698036641845L)
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & var2
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  ^ var2
            )
         ^ (
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               | var2
         )] = new Vec3d(0.0, var1, g<"µ">(d(25465, 1165614034579664852L), 7494646515994437L));
      var10000[(
               (
                        c(4190, 3987806910930550230L)
                              + (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ var2
                              )
                           ^ 1 + c(11863, 7231266821551539099L)
                     )
                     >>> c(14506, 5769142678245496096L)
                  | (
                        c(29680, 1296967860010950186L)
                              + (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ var2
                              )
                           ^ 1 + c(19399, 3190175332387006067L)
                     )
                     << c(11432, 5479584332294897928L)
            )
            - (var2 << c(19399, 3190175332387006067L))
         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            >>> 1] = new Vec3d(0.0, var1 - 1, 0.0);
      return g<"µ">(var10000, 5633982943867209L);
   }

   public List m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM() {
      List var1 = g<"ã">(this, new ArrayList(), g<"ã">(this, 10501766168610662L), 0, 7825576697095128L);
      g<"ã">(
         var1,
         g<"ã">(
            this,
            (
                  ~(
                        (
                              (c(23692, 5835418099831746931L) & c(24023, 7642057230352625667L)) << c(26086, 6507361727493244993L)
                                 | c(12248, 4538790972774990396L) >>> c(26086, 6507361727493244993L) & c(24023, 7642057230352625667L)
                           )
                           - (
                              ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & c(24023, 7642057230352625667L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> c(26086, 6507361727493244993L)
                        & c(24023, 7642057230352625667L)
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & c(24023, 7642057230352625667L)
               ),
            9286003293467469L
         ),
         6390795342679890L
      );
      return var1;
   }

   @m$$zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      ZE9Ndgp6bmoaClc0bwEjfETLbLbvC54HRhT42bvwOY0rrhLDXpepLVAaXkivlO1Atz8Saii0Tv024r8rJCGhnEzi0S7HJksnV param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$La3Pca8JYovHraWREHDshXXTLsjKvy6OmGrj1nEzCpYb9XvAE7KpEdDp25ow6bS9vynpsyAgg9kfhm6RzklkLEfMCePpwnI1I Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 04: ldc2_w 10145188403377878
      // 07: invokedynamic ã (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c: checkcast java/lang/Boolean
      // 0f: ldc2_w 10876049268765202
      // 12: invokedynamic ã (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ifeq b8
      // 1a: aload 0
      // 1b: getfield me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$foTfW3hCxKHwybntXVLXpIXYAGATICRrRacQa0FUl2WjhFPkHHspnKpVqshUFrTapdtRrtFhaG3mXrG7Bxk40MV41LfU2B9Xg Z
      // 1e: ifne b8
      // 21: goto 28
      // 24: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27: athrow
      // 28: aload 0
      // 29: ldc2_w 4931022688982195
      // 2c: invokedynamic ã (Ljava/lang/Object;J)V bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: aload 0
      // 32: aload 0
      // 33: sipush 30548
      // 36: ldc2_w 5084254055666424534
      // 39: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 3c: sipush 24023
      // 3f: ldc2_w 7642057230352625667
      // 42: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 45: iand
      // 46: sipush 26086
      // 49: ldc2_w 6507361727493244993
      // 4c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 4f: ishl
      // 50: sipush 13869
      // 53: ldc2_w 505397684474895312
      // 56: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 59: sipush 26086
      // 5c: ldc2_w 6507361727493244993
      // 5f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 62: iushr
      // 63: sipush 24023
      // 66: ldc2_w 7642057230352625667
      // 69: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 6c: iand
      // 6d: ior
      // 6e: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 71: bipush -1
      // 72: ixor
      // 73: sipush 24023
      // 76: ldc2_w 7642057230352625667
      // 79: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 7c: iand
      // 7d: isub
      // 7e: bipush -1
      // 7f: ixor
      // 80: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 83: sipush 26086
      // 86: ldc2_w 6507361727493244993
      // 89: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 8c: iushr
      // 8d: sipush 24023
      // 90: ldc2_w 7642057230352625667
      // 93: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 96: iand
      // 97: ixor
      // 98: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9b: sipush 24023
      // 9e: ldc2_w 7642057230352625667
      // a1: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // a4: iand
      // a5: isub
      // a6: ldc2_w 5492825638570166
      // a9: invokedynamic ã (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: putfield me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$foTfW3hCxKHwybntXVLXpIXYAGATICRrRacQa0FUl2WjhFPkHHspnKpVqshUFrTapdtRrtFhaG3mXrG7Bxk40MV41LfU2B9Xg Z
      // b1: goto b8
      // b4: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b7: athrow
      // b8: return
   }

   public float m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(float param1, BlockPos param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ldc2_w 5304353857454858
      // 004: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: sipush 12756
      // 00c: ldc2_w 5413654428868926574
      // 00f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 012: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 015: iload 3
      // 016: ixor
      // 017: iadd
      // 018: sipush 26086
      // 01b: ldc2_w 6507361727493244993
      // 01e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 021: sipush 26086
      // 024: ldc2_w 6507361727493244993
      // 027: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 02a: iadd
      // 02b: ixor
      // 02c: sipush 878
      // 02f: ldc2_w 5510971401340481255
      // 032: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 035: iushr
      // 036: sipush 3989
      // 039: ldc2_w 7593148248168817182
      // 03c: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 03f: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 042: iload 3
      // 043: ixor
      // 044: iadd
      // 045: sipush 26086
      // 048: ldc2_w 6507361727493244993
      // 04b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 04e: sipush 26086
      // 051: ldc2_w 6507361727493244993
      // 054: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 057: iadd
      // 058: ixor
      // 059: sipush 5957
      // 05c: ldc2_w 2481669023656049286
      // 05f: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 062: ishl
      // 063: ior
      // 064: iload 3
      // 065: sipush 26086
      // 068: ldc2_w 6507361727493244993
      // 06b: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 06e: ishl
      // 06f: isub
      // 070: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 073: sipush 26086
      // 076: ldc2_w 6507361727493244993
      // 079: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 07c: iushr
      // 07d: ixor
      // 07e: ldc2_w 10484635273736167
      // 081: invokedynamic µ (IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w 5304353857454858
      // 089: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: if_icmpne 138
      // 091: aload 0
      // 092: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 095: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 098: sipush 28072
      // 09b: ldc2_w 5547436533068922999
      // 09e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0a1: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a4: iload 3
      // 0a5: iand
      // 0a6: ixor
      // 0a7: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0aa: iload 3
      // 0ab: ixor
      // 0ac: isub
      // 0ad: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b0: iload 3
      // 0b1: ior
      // 0b2: ixor
      // 0b3: ldc2_w 5157001661956936
      // 0b6: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ifeq 138
      // 0be: goto 0c5
      // 0c1: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c4: athrow
      // 0c5: sipush 27968
      // 0c8: ldc2_w 2676813574572310678
      // 0cb: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0ce: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d1: bipush 4
      // 0d2: ishl
      // 0d3: ixor
      // 0d4: iload 3
      // 0d5: iadd
      // 0d6: bipush 5
      // 0d7: iushr
      // 0d8: sipush 23018
      // 0db: ldc2_w 7176896648492790885
      // 0de: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0e1: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e4: bipush 4
      // 0e5: ishl
      // 0e6: ixor
      // 0e7: iload 3
      // 0e8: iadd
      // 0e9: sipush 24405
      // 0ec: ldc2_w 7123267719548318380
      // 0ef: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0f2: ishl
      // 0f3: ior
      // 0f4: iload 3
      // 0f5: sipush 3567
      // 0f8: ldc2_w 286492221125976134
      // 0fb: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 0fe: iushr
      // 0ff: ixor
      // 100: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 103: isub
      // 104: ldc2_w 10484635273736167
      // 107: invokedynamic µ (IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 2
      // 10d: ldc2_w 9930863326047454
      // 110: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: i2d
      // 116: aload 2
      // 117: ldc2_w 5304353857454858
      // 11a: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: i2d
      // 120: aload 2
      // 121: ldc2_w 10630944141272273
      // 124: invokedynamic ã (Ljava/lang/Object;J)I bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: i2d
      // 12a: ldc2_w 10404017978296817
      // 12d: invokedynamic ã (Ljava/lang/Object;DDDJ)D bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: d2f
      // 133: freturn
      // 134: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 137: athrow
      // 138: aload 0
      // 139: fload 1
      // 13a: aload 2
      // 13b: sipush 29577
      // 13e: ldc2_w 4947933629137591846
      // 141: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 144: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 147: iload 3
      // 148: ixor
      // 149: iadd
      // 14a: sipush 4134
      // 14d: ldc2_w 4640570702876671445
      // 150: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 153: sipush 26086
      // 156: ldc2_w 6507361727493244993
      // 159: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 15c: iadd
      // 15d: ixor
      // 15e: sipush 878
      // 161: ldc2_w 5510971401340481255
      // 164: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 167: iushr
      // 168: sipush 29399
      // 16b: ldc2_w 7787090797042376480
      // 16e: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 171: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 174: iload 3
      // 175: ixor
      // 176: iadd
      // 177: sipush 4134
      // 17a: ldc2_w 4640570702876671445
      // 17d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 180: sipush 26086
      // 183: ldc2_w 6507361727493244993
      // 186: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 189: iadd
      // 18a: ixor
      // 18b: sipush 5957
      // 18e: ldc2_w 2481669023656049286
      // 191: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 194: ishl
      // 195: ior
      // 196: iload 3
      // 197: sipush 26086
      // 19a: ldc2_w 6507361727493244993
      // 19d: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1a0: ishl
      // 1a1: isub
      // 1a2: getstatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a5: sipush 4134
      // 1a8: ldc2_w 4640570702876671445
      // 1ab: invokestatic me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.c (IJ)I
      // 1ae: iushr
      // 1af: ixor
      // 1b0: ldc2_w 5706975579840004
      // 1b3: invokedynamic ã (Ljava/lang/Object;FLjava/lang/Object;IJ)F bsm=me/mioclient/m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: freturn
   }

   @m$$zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa var1
   ) {
      this.m$$foTfW3hCxKHwybntXVLXpIXYAGATICRrRacQa0FUl2WjhFPkHHspnKpVqshUFrTapdtRrtFhaG3mXrG7Bxk40MV41LfU2B9Xg = false;
   }

   public void m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc() {
      try {
         if (g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 7342455974322643L)) {
            return;
         }
      } catch (Throwable var3) {
         throw a(var3);
      }

      m$$fYuve1ZpdYRLms3Zv2pREKwxS9Te7XMU75z6fLP5mR9yqDQXEHHOw4yUjceAucPtmGARXKRqaXI9JJ9VyODer7dRPtLYKLWCo var10000;
      boolean var10001;
      label38: {
         try {
            var10000 = this;
            if (!g<"ã">(
               g<"ã">(
                  92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8,
                  (
                        (
                                    (c(23858, 7653181088821326040L) >>> 5 | c(19524, 381766296481309118L) << c(24405, 7123267719548318380L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << c(3926, 1725771626200490625L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                              >>> c(10982, 7883314050302265123L)
                           | (
                                    (c(19524, 381766296481309118L) >>> 5 | c(19524, 381766296481309118L) << c(24405, 7123267719548318380L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << c(3926, 1725771626200490625L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                              << c(4134, 4640570702876671445L)
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> c(26086, 6507361727493244993L),
                  5122255672650102L
               ),
               d(14027, 3679211187569293921L),
               c(25163, 9043980278521401332L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & c(24023, 7642057230352625667L)
                     )
                     + (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> c(26086, 6507361727493244993L)
                           & c(24023, 7642057230352625667L)
                     )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               11131711263815260L
            )) {
               var10001 = true;
               break label38;
            }
         } catch (Throwable var5) {
            throw a(var5);
         }

         var10001 = false;
      }

      try {
         var10000.m$$0x9ioYysqCEEdapSyLAMQqLgGkro8dtsZGWPkLUcSPyw0AGAULTTYUEJf097C1QkI3L5TanUu2mttH4ON2yTanAkx6HDz8pa0 = var10001;
         if (this.m$$0x9ioYysqCEEdapSyLAMQqLgGkro8dtsZGWPkLUcSPyw0AGAULTTYUEJf097C1QkI3L5TanUu2mttH4ON2yTanAkx6HDz8pa0) {
            this.m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu = g<"ã">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 10223936504026111L
            );
         }
      } catch (Throwable var4) {
         throw a(var4);
      }

      try {
         super.m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc();
      } catch (Throwable var2) {
      }
   }

   public boolean m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(LivingEntity var1, int var2) {
      Iterator var3 = g<"ã">(g<"µ">(var1, 9324137374769127L), 4594930964029896L);

      while (g<"ã">(var3, 9170189602752915L)) {
         BlockPos var4 = (BlockPos)g<"ã">(var3, 7418626213349772L);
         VoxelShape var5 = g<"ã">(
            g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, var4, 8918856441215310L),
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687,
            BlockPos.field_10980,
            4891635465444502L
         );

         try {
            if (g<"ã">(var5, 9081597458981329L)) {
               continue;
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }

         Box var6 = g<"ã">(var5, 6431769204584452L);

         try {
            if (!g<"µ">(
               var6,
               (
                     (
                              (
                                    (
                                             c(543, 300817459215069073L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> c(3926, 1725771626200490625L)
                                       | (
                                             c(16779, 6425615925984799852L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << c(25635, 2547110279638124928L)
                                 )
                                 ^ var2
                           )
                           >>> 3
                        | (
                              (
                                    (
                                             c(16779, 6425615925984799852L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> c(3926, 1725771626200490625L)
                                       | (
                                             c(16779, 6425615925984799852L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << c(27558, 4861956942983235170L)
                                 )
                                 ^ var2
                           )
                           << c(10502, 8523679163481507029L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               4439896506308092L
            )) {
               return true;
            }
         } catch (InvalidIdentifierException var7) {
            throw a(var7);
         }
      }

      return false;
   }

   public BlockPos m$$7tjAleuL4xab6jbtqR5tlyOX9AzvmaYR4Eg6nSqAg9bsbrzBT9Y89kNtF2fBeCa1EOn2kv3g0u8fRk949bbmVH03mPGLUp6As() {
      try {
         if (!g<"µ">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
            c(26425, 5604696952621533919L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & c(24023, 7642057230352625667L)
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> c(26086, 6507361727493244993L)
                        & c(24023, 7642057230352625667L)
                  )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            5057520432467332L
         )) {
            return g<"µ">(
               g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 9899629188589462L),
               g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 10223936504026111L),
               g<"ã">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 8010172248998019L),
               6326039878264204L
            );
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return super.m$$7tjAleuL4xab6jbtqR5tlyOX9AzvmaYR4Eg6nSqAg9bsbrzBT9Y89kNtF2fBeCa1EOn2kv3g0u8fRk949bbmVH03mPGLUp6As();
   }

   public boolean m$$uTc6akMeau0KNG1T6LFzAYxf5GRLHFrJVcCCq52Tc9p6G5tbwCUZHXZjRwSPLLU1JE1y1xB88mQe8xDplBd6siGKUMVItaBgM() {
      try {
         if (this.m$$0x9ioYysqCEEdapSyLAMQqLgGkro8dtsZGWPkLUcSPyw0AGAULTTYUEJf097C1QkI3L5TanUu2mttH4ON2yTanAkx6HDz8pa0) {
            return false;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return super.m$$uTc6akMeau0KNG1T6LFzAYxf5GRLHFrJVcCCq52Tc9p6G5tbwCUZHXZjRwSPLLU1JE1y1xB88mQe8xDplBd6siGKUMVItaBgM();
   }

   public void onEnable() {
      try {
         if (!g<"ã">(this, 6063610854915029L)) {
            g<"ã">(
               this,
               (
                        (int)(
                              d(8868, 2028375545071758863L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & c(24023, 7642057230352625667L)
                                 )
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> c(26086, 6507361727493244993L)
                              & c(24023, 7642057230352625667L)
                              & c(24023, 7642057230352625667L)
                     )
                     << c(26086, 6507361727493244993L)
                  | (int)(
                        d(24722, 242159590772616243L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> c(26086, 6507361727493244993L)
                                 & c(24023, 7642057230352625667L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & c(24023, 7642057230352625667L)
                        & c(24023, 7642057230352625667L),
               4732853423946092L
            );
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      super.onEnable();
      g<"ã">(
         this.m$$HMNR2zT00x9LobjFsidGach9ADK0ZLOShBYvx1FQVxVMdIiSnkSi7idBMvuCFtDvrcir07VVJkAGuTFb9Y9SrYJZnyXPErCu2,
         (
               (
                        c(24438, 1661971530196300495L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     >>> 3
                  | (
                        c(26867, 7951566803626263854L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     << c(31238, 3899876864181966788L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1,
         8199221277885522L
      );
   }

   public int m$$QvRaL3MEcHB7Zw6LGTIHIgvyXHcz8dO9xk0sWjrde2rwFR60mWOLQMrTPpwb4OJmQcdBNqDjLnGqj0kB8VPJVjAK0CML3JdS2() {
      try {
         if (g<"ã">(
            (Boolean)g<"ã">(this.m$$Ew18fEBziMib0iLEZwWu4clYmUIwVJViAEEPDaQFpgdt7GJvEwbtJfVFI5wuDFPVLuUii3naxsbcbNSKw1CGimVapuDRzrXae, 10145188403377878L),
            10876049268765202L
         )) {
            return g<"µ">(
               Items.field_8281,
               (
                        ~(
                                 (
                                       c(4062, 7429024970895549050L) >>> c(26086, 6507361727493244993L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & c(24023, 7642057230352625667L)
                                    )
                                    & c(24023, 7642057230352625667L)
                              )
                              + 1
                           & c(24023, 7642057230352625667L)
                     )
                     << c(26086, 6507361727493244993L)
                  | (
                        c(14785, 4689587959451702377L) & c(24023, 7642057230352625667L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> c(26086, 6507361727493244993L)
                              & c(24023, 7642057230352625667L)
                     )
                     & c(24023, 7642057230352625667L),
               8643397888070672L
            );
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return super.m$$QvRaL3MEcHB7Zw6LGTIHIgvyXHcz8dO9xk0sWjrde2rwFR60mWOLQMrTPpwb4OJmQcdBNqDjLnGqj0kB8VPJVjAK0CML3JdS2();
   }

   public static String m$$blnd4qAh0DOrpRFwS8tLyVXMqBQaiGjDgKF1C974WuULfdrO28r6yET4t2yDSMiKDc5s8bbZtUT6HyNFwkAeB6ZeVVQraoIS4(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{53, -69, 57, 53, -109, -76, 31, -91, -111, -55, 15, 85, 93, -57, -24, 72, 118, 53};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 18];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
