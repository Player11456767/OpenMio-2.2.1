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
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import me.mioclient.m..6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.item.Items;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2IDUfPUKtDBqxkqiHHiie5jmbLW0inahHWsYMFMiMWdrffM07AFVYefdtcJntkVJQA6g0LtRZX2hHfrlOei6iflbtvIDxjOME;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$WblUqQcNLe1d7RXTjuIh3RE5wdGq95A5C7rh5VUfhRwD5Vl9rhArOQ67xL30XA3yMdiTI36ibVLqCxIJ9DGqfimjdW6UZUesU;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6lArz981fKAfoVi5u03ID3oaNngL3bwFISB3rkGnAW0ccLqKObVohp7KIB2PBaiuPn4Vb4QRb7FbT0Qba9cwLu0lLOBViNZd4;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$AJuuRNm6vGsOjtEfIuX6W7UClgqa4R3b78ZiuqX6Wzile9EtBXIS3uEVsRDJaoRr1a1pmiUDr6N9RdTDY6qNCvPYcKRXSuwlO;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MCrPoW6eODswDaZsqk6oS88SQARYncuspKZtUvaFphBmsInI8ulteENQNmj3RBTZUfh01I3JLDInf7K2s0TwNXQdRooIl7LuF;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$XWwshKaMzwnuGIbbN2NSG1nO0F5QPQbgkDnYkCfOAjm1cThXPcxIKgPhgvRKBlqVqDFnVHmK0fxqulwbTkWfZ9Hki2j4xtId1;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$mmnwxKnZjLx5A2yb81fRIfth2SgzgCJ3gKwdwhMxQUMMCyxwaSpvxHaOlpbXqujCkABLsu7RD24cxCT8TbJYROyyEELPyH8Zq;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$wmI57VhuNcxRZvAjPbsUPuWlecpZMedskx7z6DZy0lnQGnKY8ToF6oK0Mn7exz4O0VheH2RVElGyZOyjgiYm33sD4JBRldLKS;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$dcrDWEthnAGwNZ5P6P2oeFx9IpChsWLfXmHSa8gTURRHalJ2odJfMRTj9oumL91iQxIMwmlMtpPnDWKktRxpcCIjxvrjZ5Kn8;
   public final m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$8omuSeIwNVZK1qhojDDpNdPTM3P6ILpTxEBZkLOsgUovwIo36L2V1CfsLbqs2kJQ0vNxpOLgHwlHoSklnxTc3BEUnFXbm8Ved;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[54];
   public static final String[] n = new String[54];

   public m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k() {
      super(
         c(-8929, -10653),
         c(-8930, 14223),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mC9dizgP2qnRzt8OpjfIEHi7UR3wfB0aIyaDlWvhi8fpy1j3kA5HSRQIBEOBebgPNgLRvwv6fVWHqImOrWGbM1qAZGqoeObmJ,
         new String[0]
      );
      f<"B">(this, 3145931356302786L);
      this.m$$8omuSeIwNVZK1qhojDDpNdPTM3P6ILpTxEBZkLOsgUovwIo36L2V1CfsLbqs2kJQ0vNxpOLgHwlHoSklnxTc3BEUnFXbm8Ved = new m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"2UQwvKCpNqOUQ6MJ2rXz",191021369>())
         .length();
      char var17 = '\b';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label65: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var37 = 110;
            var10002 = var10003;
            int var25 = var10004;
            byte var43;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var43 = 110;
               var10006 = var22;
            } else {
               var37 = 110;
               var25 = var10004;
               if (var10004 <= var22) {
                  break label65;
               }

               var10005 = var10003;
               var43 = 110;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var43 ^ switch (var22 % 7) {
                  case 0 -> 14;
                  case 1 -> 78;
                  case 2 -> 82;
                  case 3 -> 108;
                  case 4 -> 80;
                  case 5 -> 113;
                  default -> 16;
               });
               var22++;
               if (var37 == 0) {
                  var10006 = var37;
                  var10005 = var10002;
                  var43 = var37;
               } else {
                  if (var25 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var43 = var37;
                  var10006 = var22;
               }
            }
         }

         String var39 = new String(var10002).intern();
         int var27 = -1;
         var21[var19++] = var39;
         if ((var16 += var17) >= var20) {
            e = var21;
            f = new String[2];
            long var8 = 1907952853197334298L;
            long[] var14 = new long[13];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"Bv8gzF2Qu2wMzb4smaNq",1646787114>())
               .length();
            byte var10 = 0;

            label49:
            while (true) {
               var27 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var27, var10)
                  .getBytes(
                     (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"A80SFaVVFAxpBdsLE1PI",178109167>()
                  );
               long[] var10000 = var14;
               var27 = var11++;
               long var35 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var48 = var35 ^ var8;
                  switch (var40) {
                     case 0:
                        var10000[var27] = var48;
                        if (var10 >= var13) {
                           g = var14;
                           h = new Integer[13];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              12511, 5357482980829504517L
                           );
                           long var0 = 8871305098969480864L;
                           long[] var6 = new long[3];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"5iOQWw909mWbS3KcnJmT",435798453>())
                              .length();
                           byte var2 = 0;

                           do {
                              int var31 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var31, var2)
                                 .getBytes(
                                    (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"WOHzITLj7GKIO03iEYpz",165699802>()
                                 );
                              var31 = var3++;
                              var48 = (
                                    (var7[0] & 255L) << 56
                                       | (var7[1] & 255L) << 48
                                       | (var7[2] & 255L) << 40
                                       | (var7[3] & 255L) << 32
                                       | (var7[4] & 255L) << 24
                                       | (var7[5] & 255L) << 16
                                       | (var7[6] & 255L) << 8
                                       | var7[7] & 255L
                                 )
                                 ^ var0;
                              byte var42 = -1;
                              var6[var31] = var48;
                           } while (var2 < var5);

                           i = var6;
                           j = new Long[3];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"B">(
                              c(27051, 6854745327288802565L), 3331563218255149L
                           );
                           return;
                        }
                        break;
                     default:
                        var10000[var27] = var48;
                        if (var10 < var13) {
                           continue label49;
                        }

                        var13 = (var12 = (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"dYougkc39189Vy556TEH",1168113622>())
                           .length();
                        var10 = 0;
                  }

                  byte var30 = var10;
                  var10 += 8;
                  var15 = var12.substring(var30, var10)
                     .getBytes(
                        (String).m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L<"gSQ3VCTTTVSOPHxRipu3",2117286528>()
                     );
                  var10000 = var14;
                  var27 = var11++;
                  var35 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5334;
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
               var21 = v(1306508279888671L);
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
               var21 = v(1306508279888671L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 13487) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -8929) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 199;
            case 1 -> 148;
            case 2 -> 241;
            case 3 -> 155;
            case 4 -> 90;
            case 5 -> 14;
            case 6 -> 67;
            case 7 -> 134;
            case 8 -> 163;
            case 9 -> 178;
            case 10 -> 123;
            case 11 -> 210;
            case 12 -> 19;
            case 13 -> 113;
            case 14 -> 117;
            case 15 -> 6;
            case 16 -> 39;
            case 17 -> 252;
            case 18 -> 111;
            case 19 -> 224;
            case 20 -> 187;
            case 21 -> 157;
            case 22 -> 138;
            case 23 -> 41;
            case 24 -> 100;
            case 25 -> 49;
            case 26 -> 179;
            case 27 -> 197;
            case 28 -> 165;
            case 29 -> 246;
            case 30 -> 101;
            case 31 -> 181;
            case 32 -> 156;
            case 33 -> 97;
            case 34 -> 59;
            case 35 -> 76;
            case 36 -> 191;
            case 37 -> 2;
            case 38 -> 42;
            case 39 -> 139;
            case 40 -> 135;
            case 41 -> 130;
            case 42 -> 255;
            case 43 -> 242;
            case 44 -> 75;
            case 45 -> 240;
            case 46 -> 185;
            case 47 -> 221;
            case 48 -> 116;
            case 49 -> 47;
            case 50 -> 180;
            case 51 -> 13;
            case 52 -> 250;
            case 53 -> 35;
            case 54 -> 5;
            case 55 -> 182;
            case 56 -> 60;
            case 57 -> 26;
            case 58 -> 231;
            case 59 -> 119;
            case 60 -> 15;
            case 61 -> 79;
            case 62 -> 151;
            case 63 -> 209;
            case 64 -> 64;
            case 65 -> 78;
            case 66 -> 153;
            case 67 -> 202;
            case 68 -> 167;
            case 69 -> 10;
            case 70 -> 237;
            case 71 -> 152;
            case 72 -> 85;
            case 73 -> 201;
            case 74 -> 128;
            case 75 -> 137;
            case 76 -> 208;
            case 77 -> 23;
            case 78 -> 236;
            case 79 -> 11;
            case 80 -> 125;
            case 81 -> 172;
            case 82 -> 192;
            case 83 -> 225;
            case 84 -> 94;
            case 85 -> 73;
            case 86 -> 142;
            case 87 -> 141;
            case 88 -> 213;
            case 89 -> 46;
            case 90 -> 223;
            case 91 -> 171;
            case 92 -> 121;
            case 93 -> 53;
            case 94 -> 96;
            case 95 -> 158;
            case 96 -> 93;
            case 97 -> 189;
            case 98 -> 247;
            case 99 -> 174;
            case 100 -> 233;
            case 101 -> 245;
            case 102 -> 140;
            case 103 -> 16;
            case 104 -> 132;
            case 105 -> 81;
            case 106 -> 110;
            case 107 -> 7;
            case 108 -> 52;
            case 109 -> 193;
            case 110 -> 103;
            case 111 -> 86;
            case 112 -> 50;
            case 113 -> 184;
            case 114 -> 127;
            case 115 -> 108;
            case 116 -> 204;
            case 117 -> 54;
            case 118 -> 43;
            case 119 -> 227;
            case 120 -> 244;
            case 121 -> 217;
            case 122 -> 162;
            case 123 -> 203;
            case 124 -> 1;
            case 125 -> 17;
            case 126 -> 20;
            case 127 -> 77;
            case 128 -> 212;
            case 129 -> 38;
            case 130 -> 254;
            case 131 -> 164;
            case 132 -> 95;
            case 133 -> 220;
            case 134 -> 36;
            case 135 -> 120;
            case 136 -> 102;
            case 137 -> 109;
            case 138 -> 115;
            case 139 -> 196;
            case 140 -> 194;
            case 141 -> 211;
            case 142 -> 45;
            case 143 -> 37;
            case 144 -> 55;
            case 145 -> 173;
            case 146 -> 239;
            case 147 -> 29;
            case 148 -> 0;
            case 149 -> 114;
            case 150 -> 218;
            case 151 -> 91;
            case 152 -> 48;
            case 153 -> 72;
            case 154 -> 232;
            case 155 -> 27;
            case 156 -> 34;
            case 157 -> 248;
            case 158 -> 133;
            case 159 -> 87;
            case 160 -> 126;
            case 161 -> 32;
            case 162 -> 253;
            case 163 -> 12;
            case 164 -> 226;
            case 165 -> 22;
            case 166 -> 190;
            case 167 -> 88;
            case 168 -> 63;
            case 169 -> 168;
            case 170 -> 57;
            case 171 -> 175;
            case 172 -> 146;
            case 173 -> 177;
            case 174 -> 66;
            case 175 -> 118;
            case 176 -> 161;
            case 177 -> 207;
            case 178 -> 70;
            case 179 -> 183;
            case 180 -> 230;
            case 181 -> 160;
            case 182 -> 71;
            case 183 -> 169;
            case 184 -> 188;
            case 185 -> 104;
            case 186 -> 219;
            case 187 -> 80;
            case 188 -> 129;
            case 189 -> 31;
            case 190 -> 159;
            case 191 -> 154;
            case 192 -> 25;
            case 193 -> 143;
            case 194 -> 89;
            case 195 -> 176;
            case 196 -> 58;
            case 197 -> 51;
            case 198 -> 170;
            case 199 -> 68;
            case 200 -> 229;
            case 201 -> 4;
            case 202 -> 214;
            case 203 -> 243;
            case 204 -> 61;
            case 205 -> 216;
            case 206 -> 147;
            case 207 -> 24;
            case 208 -> 30;
            case 209 -> 150;
            case 210 -> 8;
            case 211 -> 228;
            case 212 -> 206;
            case 213 -> 131;
            case 214 -> 215;
            case 215 -> 112;
            case 216 -> 33;
            case 217 -> 82;
            case 218 -> 98;
            case 219 -> 92;
            case 220 -> 62;
            case 221 -> 44;
            case 222 -> 198;
            case 223 -> 195;
            case 224 -> 84;
            case 225 -> 200;
            case 226 -> 136;
            case 227 -> 145;
            case 228 -> 105;
            case 229 -> 106;
            case 230 -> 249;
            case 231 -> 251;
            case 232 -> 107;
            case 233 -> 238;
            case 234 -> 186;
            case 235 -> 124;
            case 236 -> 9;
            case 237 -> 99;
            case 238 -> 3;
            case 239 -> 65;
            case 240 -> 56;
            case 241 -> 21;
            case 242 -> 74;
            case 243 -> 144;
            case 244 -> 40;
            case 245 -> 149;
            case 246 -> 235;
            case 247 -> 18;
            case 248 -> 28;
            case 249 -> 205;
            case 250 -> 234;
            case 251 -> 166;
            case 252 -> 69;
            case 253 -> 222;
            case 254 -> 122;
            default -> 83;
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
      m[0] = "\u0006I\u0016'9\u0002\rF\u0007h^\u0000\u0018M\u0007#e";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "\u0013~\f\u007f&N\rv\u00160AO\u001cm\u001bjgI";
      m[3] = boolean.class;
      n[3] = "java/lang/Boolean";
      m[4] = "Hj\u00147f\u001aFcS?a\u0001\u000bb\u001e~W\u000fWWx+D$TA\b\u0010aEbA|9a\u001cmnUb\u007fEVmh6l\"VZ\u000b*;4s_p\u0018B?R^]*h<wFt5d\u0007R]T\u001f_6WL\b.y\u0019lXT\t\\?\u0012Bsc_@\u0010]\u0002(X\u0007mEX38\u001cOaK\tu";
      m[5] = void.class;
      n[5] = "java/lang/Void";
      m[6] = "[Y7'\u001f\tUPp/\u0018\u0012\u0018Q=n\u001b\u0005z]I\u001a8WEos\u001e\u00052eU |\u0011\u0016qsk\u0012;<oqI$N6AeJ\u000e\u001d7\u0000Pu3\u0007\f|\u000e@x'S\u0006\t{0\u0010\u0000P\u000fL\u0006O\rb\u000bt2?\u0010\u000f{)>1\u001fePm.O<bL@\u001c\u0017\u0014|mI8\u0019(QVTx\u001d";
      m[7] = "C\bbC\f~C\bu\u001f\u0000qYCu\u0001\u0000d^2'^S&";
      m[8] = double.class;
      n[8] = "java/lang/Double";
      m[9] = "}\r{T\u0000mc\u0005a\u001bMwy\u000fxG\\}y\u0018#aGur9c\\Z";
      m[10] = "+P8\u001fFU%Y\u007f\u0017ANhX2Vyy\u000eEC<zm\u0011qU\u001bKl\u000e\fZ5j}\u0001L%\u0011\u0018\t1~\u007f\u0005@P\u0011aD\u0003H\f\u0004_s3LM6Y}\u0005\u001e\u000f.s'\u0002]\b\u007f].\u0017dH\rmaA~[-\u0003f\u0000\u001f\u0002'\u0000z?\u001au\u0000qp'\u001bs\u0010c[5`[3\u0007F&\\";
      m[11] = "mZ_H\n\u001bmZH\u0014\u0006\u0014w\u0011H\n\u0006\u0001p`\u0019RT";
      m[12] = "0D";
      m[13] = "94\u000bLPr7=LDWiz<\u0001\u0005ae aS{xH8\u0012lf\n~:\u0006KG\u000f{\raIQH~\"`d{\u0000E\u0013\u0017fgk(giaJry\u000e\u0019L\u0018\u0000_\u0001g\u007f\u0013IV\u0004$B\u0016KV:\u0016p@\th3\u0003LD^/6dgxjq=(b\u0013Pe\u0007\u0015a{_q1\u001a\u0017Bz";
      m[14] = "\u0018\u0016";
      m[15] = "\u0014/\u000eSTM\u0014/\u0019\u000fXB\u000ed\u0019\u0011XW\t\u0015KO\u0000\u0013";
      m[16] = float.class;
      n[16] = "java/lang/Float";
      m[17] = "S\u0013v\u0019~H]\u001a1\u0011yS\u0010\u001b|P!_}8h\u0012mn\f0m\u0001yDd\u000e\n<o\u0014\u007f\u001d\u0012\u001dt]n7nEt\u0010\u00073`7Y\u0014}A`\u001fuiN\u001a2\u0011XlrO.\u0006e\u0012m\",\u001b[U]\u001ek\u0010}Lx217$Bv\u0004\u001d!SLsN6\fCI\r%\u00122$wf\u001b:.b";
      m[18] = "\tl\\f\u007f\u0016\u0002cM)\u001e\u0018\thIs";
      m[19] = "Mn\u0012eWjFa\u0003*?jHn\u0010";
      m[20] = "\u000e\u0004t5f\u0003\u0000\r3=a\u0018M\f~|b\u000b\tV6\u0017H\u0006\u0001\u000f\n3h).\u00008\u0019j\u0000+\u0015\u000b\u0010g\u0000-2\u00115;\u001e!V?(_\u0003\u0004\u000b\u001c>b\u0004\u0000%\t):(\f\tl\u000e\\U[%4\u000b7\u0006\u00145/oi]ZP\u001e7FX\u0016W(<g\u001f\u0010\u0019+ [\n\u0016#\u0014)W\u0015*\u00023\u001e:";
      m[21] = "y\u001f\u0012\u0019rQw\u0016U\u0011uJ:\u0017\u0018Pv]X\u001bl$U\u000fg)V hjG\u0013\u0005B|NS5N,VdM7l\u001a#nc#o0po\"\u0016P\rjT^HeFJ\u000b$O^\u000e}XrIi8\"U@MQ\fRH-=\f\u0000\\GG\u0016H\u0010\"d@\ne\"zL^+l\u0006tps\u0010qFp\u001ay^\u0018\u000enGs?dGIGS\u000e\u000f\"wOCI\u0004\u001asScBh7l_eK~\u0011rqm6}Gq\bL;^\u0002Cw{\u001f\u007fGU\fLBK!#Rp\u001ce\u0007+T\"\u0010K\u0013)j~\b]GWfqMK!ArQ?]\u000ejM\"\u0014\u007fDC\u0006CCzL";
      m[22] = "Y}zhB/Rrk'%7Vnmk\u0000&";
      m[23] = "\u000e0yn[@\u000e0n2WO\u0014{n,WZ\u0013\n;s\u000e";
      m[24] = "\u007fT`\u0015'ut[qZKvzYs\u0015g";
      m[25] = "i\u0007^\u00197nw\u000fDVVyi\u0003K\fj";
      m[26] = "\u001b\u00102[~>\u0015\u0019uSy%X\u00188\u0012v\u0000#\u0007r~p\u0000B%)[B?\u001e\u001dEQ`#3\u0007Yl^'>LXz~\u0006F'nc~b\u0000>*Lq\u0007E?L\u0004U4B&,l_\u0017\u0019\"/s|\u001d#<xQV\u0010$\u0000l\u0000@9\u001f;mEE\u001e\u0017G~Bz\u0005\u0013MdG# \u001eAm~z";
      m[27] = "5bXNAd5bO\u0012Mk/)O\fM~(X\u001dW\u00154";
      m[28] = "=>]6e\u007f=>Jjip'uJtie \u0004\u0018/1$";
      m[29] = "}\u0015lcE\bc\u001dv,'\u0014d\u0000";
      m[30] = long.class;
      n[30] = "java/lang/Long";
      m[31] = "\nwf9\u007f9\u0005ubZ!3\u0013\u00120>=8o2$9z:\u0017>6`@";
      m[32] = "iV\u00146Gp4\u000fCi=r9HijMnP\tIjT(!\u0003Jl]\u0012";
      m[33] = "O)}\u0016vB\u000b\u007f2O\u000f]\u0019mnW\u000fY\tu9DwU\u001b,\u0003\u00175J\n*hLjVD\u0016";
      m[34] = "\u001e\u001d;21uG\u001fg0Ch\u000eH,q2bo4eV2B^_\u0000h:R\u0019T8l&r\u00128\u0015s*t\u001b.3m\u0004|f-en}]k\u000e \\\u0002jO/eJy]\u0012\u001b\u0003<'aL5%4!3@\u001b16\u001foX\reH\u0013`\u001d\u001b\u0003^\u0007@o\r,u83D/f\\sR\u0013*n\f~lZ\u0014&=\u007f3DU^6%`K^/<&fBd";
      m[35] = "v`\tl25xh\b<B r6\u0004>#-nP\u0013)~zp`\u0003*?t\u0015j\u001e:+qd`\u001d<\"K";
      m[36] = "Y\u0018,J(7\u001dNc\u0013Q7N\u000b \n =/wi- \u001d\u001e\u001c\f\u0013(\rY\u00174\u00174-R{\u0019\b8+[m?\u0016\u0016#&ni\u0015o\u0002+M,'\u00105\u000fli1k\u0002RX\u000fG5>\fv)O3l\u0000X=M\r0\u0018Ni3\u0001?]X\u000f%\u0015\u001f/N \u000e*l\u0004lj'a\rSibwl4\u0000_0\u001b<(\bGRI3.\u0012\u001f<\t< \u0004'h\u0011<;XVb\u0012:2b";
      m[37] = "-\bCS\u001fF6DA\u0019$\u001b\"I\u001e\u0005H)p\u0004FS$\u001c1\u000f\u0001Y]\u0004vZ\u0017b";
      m[38] = "j\u0001C\u0018#<<VRC@<yF\u0000H~\"<\u0016bJ\u001e<;\u000bj^)?1RbN22\u0010!R\u0019-#58bl\u0010b))CF*g\u0005'\u0001m|\u0000\u0016/S\u001fp\u001d(2AQ\u001855\u0001Fx1<\u0013V\u0003\u0010!35$g\\\f:\u001e)\u0004L27-(B\u007f\u0001:\u001a.Qn\u001f$26A!\u007f\"%\u0014R\u0011 g5W8_=:o\u0005@S/cU\u0003\tMq84U_[.Y";
      m[39] = "cD,1ZW,\u001b\")6\u0002~\u000e\u0015\fk\u0017\u001cN.\u0016U\u0016\tM\u0000w\u000b<\u000fG{\u0003K*n\u0019\u0004)Q6>^,\u0007Z9\u0019s\u0019zL5\r\u007f\u0019\u000f_Z\u0017Cp/]<\u0015^4r_9nR+\u0007F\u001c\u0013F:\u0018X\n7s\n-F\t>Iw6Y\u0007\u0010]\n\r[X\u0017o\u0015tp\t\u000em\u0014J_V>\u0013*+\t\u0000(LKv\f\n,\u001e -S\u0016b\"";
      m[40] = "5\n\fKJ<;\u0002\r\u001b:%8:\u0016\u000e\u0006s3\n\u0006\rG}VQ\u0003L\u000b'fA\u0000\r\u0005B=DAA_r-G\u0000O:)(\u0006L\u0015\n9+GBpYr'\u0001\r\u000eWz&Q}";
      m[41] = "hi'xS6;09\u007fj#lu%c\u0006\u0011<6~5j/ak9=\u001a|8u>\u0004\u0000{fw=e\u0014wxqE";
      m[42] = "vX\u0017e`%9\u0007\u0019}\fpk\u0012.GUN\u0018\u000f?t\\q#\\)AFR\u0007N<SOL#DM$M\u007f'B\u000e`N*-OL\"pm'AHNux,z<PU-\u0000\u007f0\\qm:C\u001aaP(}`\u000e#BS7]2f`{|\u0004Jc`-~_\r\\Hx\u0017\u000e@o\\.\ty\u0000\u001eg(\"A\u0010#h+~\u0007p";
      m[43] = "lu\u007f\u0007 \u00131,(XZ\u00178`861\u000fi!!\u0006!\f(/D";
      m[44] = "b\f\u001e9)A:_]<H\u007fs\u000bN\u001a2cyjNi9NrjU\u0017$EO]|etkjJV7\u0006pm{v6\u0014kdj[ \u000f\u001f^VXi6\u0015~]J>,q\u007f@\\#\u0006ILvA8w\u00118l\u007f\u00110ESHO\tybGl{*\t\u0013~M^\u001a7r~ry\u0013v]_\t@X#Q?\u0001Ah3R~\u000f$drB}\fO?-^30";
      m[45] = "}\u0006\u0019\u0010ALc\u0007\u001bM=@u\f\u000eVcGu\u0016\n*W\u0013v\u0015\u001fKC\u001fh\u0013g";
      m[46] = ",sQ_>Iz7@M\u000fD,3cIkV,OV^3\u001a$\u007fF]r\u0014A";
      m[47] = "b^i\u0011-\u0011:\r*\u0014L!2\u0013c\u0001t\rA\u0003\u0012M\u0006ND\u0005!\f*B`\t\u0019>\n\u0016y,\u0013J68z\u001e64+!CZ6I/@i?hJq;x\r/0\b\u0013<\t>\u0012\u0015-c\u0002\f2}\u0018B\t\u0014L>\u00063\t\u0018\u000b\u001e<E\u000e\u0019\u0013\u001d4_0j\u0017(8Q\u001f\u001f\u00026GaY\u0001p/\u0000r\u0004k\u0017!\u001am\u001bS\u000e1\u001c9\r+\u0002#E\u0003";
      m[48] = "]q\u0012Fk\u001a\btDV\u0015\u0016\u001c&ulH\u0003~fNvv\u0002ke`\u0017((mo\u001bch>\f1dIr\"\\vLgy-{[y\u001ao!oWyo|Nuk\u0010O~(wvT\u0012|-\fzKge\bqnZx{\u001eU[jMe\u001d\\a\u0017Vz\u0013rujmxLuGu\u0014S\u001dlEt*(\u0012HzS\u001b)MV;+\u0015n\u0003N`\u001bJ+\u0013\r\n";
      m[49] = "_\u0017bDp\u0017NIy\u0017\u0016\u0007R\fz\u001bl\u0010y\u0012a<k\u0019[ul\u0004*LZE|\u0007kB?\u001eyF'\u0018\u000f\u000ez\u0007)}";
      m[50] = "h\u0005tO\u001d}sIv\u0005& gD)\u0019J\u00121\u0001tA\u001aEhFs\u0001\u001d<p\u0001&\u0017&\u007flU DWuoS)~";
      m[51] = "L\u0014B\u0001f.B\u0017W\u0010\u0017\"^\u0005_\u0001k$Xh\u001c\r,rX\nAT{-\"";
      m[52] = "~G\b#)q(AX1Jo|R\u0004?&](\u001e]ap\n\u007fR\u00031;gqQ\u0016 J";
      m[53] = "Erv\u0004\u001elPyuNuiMdq\u0018\u001cetjq\b\u0018\u0003\u0010ex\u001cOr\u001af~\u0015u";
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
            "me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k"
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
         if (var6 != 'e' && var6 != 236 && var6 != 254 && var6 != 163) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == '$') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'B') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'e') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 236) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 254) {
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
               var10 = v(1306508279888671L);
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
               case 0 -> 3;
               case 1 -> 58;
               case 2 -> 25;
               case 3 -> 53;
               case 4 -> 0;
               case 5 -> 8;
               case 6 -> 42;
               case 7 -> 62;
               case 8 -> 39;
               case 9 -> 12;
               case 10 -> 4;
               case 11 -> 27;
               case 12 -> 48;
               case 13 -> 22;
               case 14 -> 41;
               case 15 -> 7;
               case 16 -> 46;
               case 17 -> 10;
               case 18 -> 31;
               case 19 -> 51;
               case 20 -> 32;
               case 21 -> 15;
               case 22 -> 5;
               case 23 -> 11;
               case 24 -> 30;
               case 25 -> 55;
               case 26 -> 9;
               case 27 -> 13;
               case 28 -> 1;
               case 29 -> 60;
               case 30 -> 6;
               case 31 -> 47;
               case 32 -> 26;
               case 33 -> 16;
               case 34 -> 44;
               case 35 -> 24;
               case 36 -> 56;
               case 37 -> 40;
               case 38 -> 17;
               case 39 -> 63;
               case 40 -> 35;
               case 41 -> 37;
               case 42 -> 57;
               case 43 -> 38;
               case 44 -> 52;
               case 45 -> 2;
               case 46 -> 36;
               case 47 -> 20;
               case 48 -> 50;
               case 49 -> 18;
               case 50 -> 28;
               case 51 -> 19;
               case 52 -> 23;
               case 53 -> 54;
               case 54 -> 29;
               case 55 -> 21;
               case 56 -> 49;
               case 57 -> 61;
               case 58 -> 43;
               case 59 -> 59;
               case 60 -> 34;
               case 61 -> 33;
               case 62 -> 45;
               default -> 14;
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
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC var1
   ) {
      try {
         if (f<"$">(var1, 2999079893128386L)
            == 6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY
            )
          {
            return;
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }

      try {
         if (!f<"$">(
            this.m$$8omuSeIwNVZK1qhojDDpNdPTM3P6ILpTxEBZkLOsgUovwIo36L2V1CfsLbqs2kJQ0vNxpOLgHwlHoSklnxTc3BEUnFXbm8Ved,
            f<"$">(
               (Float)f<"$">(this.m$$AJuuRNm6vGsOjtEfIuX6W7UClgqa4R3b78ZiuqX6Wzile9EtBXIS3uEVsRDJaoRr1a1pmiUDr6N9RdTDY6qNCvPYcKRXSuwlO, 3254623099428827L),
               3189988976779829L
            ),
            TimeUnit.SECONDS,
            2554521916009690L
         )) {
            return;
         }
      } catch (InvalidIdentifierException var12) {
         throw a(var12);
      }

      int var2 = 0;
      Iterator var3 = f<"$">(
         f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 3696578803922089L),
         3617667485228648L
      );

      while (f<"$">(var3, 2256847947069396L)) {
         Entity var4 = (Entity)f<"$">(var3, 3048520011285551L);
         if (var4 instanceof TameableEntity var5) {
            try {
               if (!f<"$">(this, var5, 2460638526189465L)
                  || !(
                     f<"$">(
                           var4,
                           m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
                           2929720316753367L
                        )
                        <= f<"$">(
                           (Float)f<"$">(
                              this.m$$WblUqQcNLe1d7RXTjuIh3RE5wdGq95A5C7rh5VUfhRwD5Vl9rhArOQ67xL30XA3yMdiTI36ibVLqCxIJ9DGqfimjdW6UZUesU, 3254623099428827L
                           ),
                           3189988976779829L
                        )
                  )) {
                  continue;
               }
            } catch (InvalidIdentifierException var11) {
               throw a(var11);
            }

            Vec3d var6 = f<"$">(
               (zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)f<"$">(
                  this.m$$2IDUfPUKtDBqxkqiHHiie5jmbLW0inahHWsYMFMiMWdrffM07AFVYefdtcJntkVJQA6g0LtRZX2hHfrlOei6iflbtvIDxjOME, 3254623099428827L
               ),
               var5,
               3437560947677585L
            );

            try {
               if (var6 == null) {
                  continue;
               }
            } catch (InvalidIdentifierException var10) {
               throw a(var10);
            }

            try {
               var2++;
               if (f<"$">(
                  (Boolean)f<"$">(this.m$$MCrPoW6eODswDaZsqk6oS88SQARYncuspKZtUvaFphBmsInI8ulteENQNmj3RBTZUfh01I3JLDInf7K2s0TwNXQdRooIl7LuF, 3254623099428827L),
                  3783525876612876L
               )) {
                  f<"$">(
                     var1,
                     f<"B">(
                        var6,
                        (
                                 (int)(
                                       c(11029, 3841987217659699130L)
                                          - (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                & b(7807, 6396825666594507425L)
                                          )
                                    )
                                    & b(18137, 3976327142501536266L)
                              )
                              << b(27635, 8632901764911955745L)
                           | (int)(
                                 (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> b(28817, 6026821424572195905L)
                                          & b(18137, 3976327142501536266L)
                                    )
                                    - c(17221, 6230701059684726760L)
                              )
                              & b(18137, 3976327142501536266L),
                        2722496198735735L
                     ),
                     2788556336231578L
                  );
               }
            } catch (InvalidIdentifierException var7) {
               throw a(var7);
            }

            try {
               if (var2
                  >= f<"$">(
                     (Integer)f<"$">(
                        this.m$$6lArz981fKAfoVi5u03ID3oaNngL3bwFISB3rkGnAW0ccLqKObVohp7KIB2PBaiuPn4Vb4QRb7FbT0Qba9cwLu0lLOBViNZd4, 3254623099428827L
                     ),
                     2238907905012990L
                  )) {
                  break;
               }
            } catch (InvalidIdentifierException var9) {
               throw a(var9);
            }
         }
      }

      f<"$">(
         this.m$$8omuSeIwNVZK1qhojDDpNdPTM3P6ILpTxEBZkLOsgUovwIo36L2V1CfsLbqs2kJQ0vNxpOLgHwlHoSklnxTc3BEUnFXbm8Ved,
         (
                  b(15787, 6848456377432451446L) >>> b(31951, 7780295360469461022L) & b(30282, 8333538843462525589L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(8224, 8202145098016011516L)
               )
               << b(2285, 3916238561566923832L)
            | (
                  b(18895, 3984017978379132185L) >>> b(28817, 6026821424572195905L) & b(8224, 8202145098016011516L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> b(20099, 2155626606979668567L)
                        & b(8224, 8202145098016011516L)
               )
               << b(28817, 6026821424572195905L)
            | (
                  b(18895, 3984017978379132185L) >>> b(488, 8531252734956246335L) & b(8224, 8202145098016011516L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> b(28817, 6026821424572195905L)
                        & b(8224, 8202145098016011516L)
               )
               << b(488, 8531252734956246335L)
            | b(18895, 3984017978379132185L) & b(8224, 8202145098016011516L)
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> b(2285, 3916238561566923832L)
                  & b(8224, 8202145098016011516L),
         2348600626120244L
      );
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(TameableEntity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: instanceof net/minecraft/entity/passive/CatEntity
      // 04: ifeq 28
      // 07: aload 0
      // 08: getfield me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.m$$wmI57VhuNcxRZvAjPbsUPuWlecpZMedskx7z6DZy0lnQGnKY8ToF6oK0Mn7exz4O0VheH2RVElGyZOyjgiYm33sD4JBRldLKS Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0b: ldc2_w 3254623099428827
      // 0e: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: checkcast java/lang/Boolean
      // 16: ldc2_w 3783525876612876
      // 19: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: ifne 86
      // 21: goto 28
      // 24: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 27: athrow
      // 28: aload 1
      // 29: instanceof net/minecraft/entity/passive/WolfEntity
      // 2c: ifeq 57
      // 2f: goto 36
      // 32: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 35: athrow
      // 36: aload 0
      // 37: getfield me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.m$$mmnwxKnZjLx5A2yb81fRIfth2SgzgCJ3gKwdwhMxQUMMCyxwaSpvxHaOlpbXqujCkABLsu7RD24cxCT8TbJYROyyEELPyH8Zq Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 3a: ldc2_w 3254623099428827
      // 3d: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: checkcast java/lang/Boolean
      // 45: ldc2_w 3783525876612876
      // 48: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifne 86
      // 50: goto 57
      // 53: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 56: athrow
      // 57: aload 1
      // 58: instanceof net/minecraft/entity/passive/ParrotEntity
      // 5b: ifeq 8e
      // 5e: goto 65
      // 61: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 64: athrow
      // 65: aload 0
      // 66: getfield me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.m$$dcrDWEthnAGwNZ5P6P2oeFx9IpChsWLfXmHSa8gTURRHalJ2odJfMRTj9oumL91iQxIMwmlMtpPnDWKktRxpcCIjxvrjZ5Kn8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 69: ldc2_w 3254623099428827
      // 6c: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: checkcast java/lang/Boolean
      // 74: ldc2_w 3783525876612876
      // 77: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifeq 8e
      // 7f: goto 86
      // 82: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 85: athrow
      // 86: bipush 1
      // 87: goto 8f
      // 8a: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 8d: athrow
      // 8e: bipush 0
      // 8f: ireturn
   }

   public static Predicate m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(TameableEntity var0, int var1) {
      try {
         if (var0 instanceof WolfEntity) {
            return var0x -> f<"$">(var0x, Items.field_8606, 3559382688655858L);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      try {
         if (var0 instanceof ParrotEntity) {
            return var0x -> f<"$">(
               f<"B">(Items.field_8317, Items.field_46250, Items.field_46249, Items.field_8309, 2868033746514298L),
               f<"$">(var0x, 2650391837465343L),
               2482314751619290L
            );
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      f<"B">(var0, 3502803026497526L);
      return var0::method_6481;
   }

   public static String m$$WujxJ597TEXJlvGlyDtZ1iWIHgKg8jFrkvHtpiQEmGjIePBm0J9aY2jMnAPGifMJDphz3s56JQjgBAx3hDpBvaXlU7cSwSg5L(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{51, 118, -38, -51, -25, 81, -92, 109, 97, 102, 78, -31, -37, -126};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
