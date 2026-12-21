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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..l8eust5OcvMfpcih8qOxNw6Eysrk560MuM2YP8ywtOrJgc2C04xDCwZks5q4A1aHdOjJNDuetsRhG3KTtdu8RPorqi4ZuEsDF;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public class m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static l8eust5OcvMfpcih8qOxNw6Eysrk560MuM2YP8ywtOrJgc2C04xDCwZks5q4A1aHdOjJNDuetsRhG3KTtdu8RPorqi4ZuEsDF m$$LB8GocoEEtUIwNSavwJCrcj06IjKi4zBa63SW6fRDujippKQhN11UpmpfUCptIXB8YVSUZTz7q0kcjcaWpCGB4SbMUIy9j4Pp;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$0cQZzd4pwn6bU5W6nXDGrXtigyGUUFvOpyowI4nsnPofLjvHxdAG4z5NkpLBIJE7B7ujWbCkaiwC5yhGL6bLmL8OJFJviqcRh;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$FJxxEyJRXqjTtaepeoPkPwBHkQm7TU7syHAkaHddETgnZbZYaDU92LYVl7ySZwBxOcZKbZuwI2PS8hqZdOXyueuEKqnU9iDCL;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[75];
   public static final String[] n = new String[75];

   public m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3() {
      super(
         c(-1859, -5956),
         c(-1860, -11609),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"y">(this, 3144620225568098L);
      f<"Ù">(
         this,
         false,
         (
               (
                           (b(6959, 7807069524350612963L) >>> b(17875, 8636374950141881128L) | b(6923, 8048257907379811790L) << b(2872, 2986123254709626319L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(28863, 6123169917379141245L)
                        )
                     >>> b(9214, 1723231391894342952L)
                  | (
                           (b(6923, 8048257907379811790L) >>> b(17875, 8636374950141881128L) | b(6923, 8048257907379811790L) << b(2872, 2986123254709626319L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(28863, 6123169917379141245L)
                        )
                     << b(4440, 2542161427952320447L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> b(27967, 5085691986038211529L),
         2673233370278495L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"2WvVQjSLmCtIlVCrkV2x",1845178823>())
         .length();
      char var17 = 28;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 76;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 76;
               var10006 = var22;
            } else {
               var42 = 76;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 76;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 58;
                  case 1 -> 117;
                  case 2 -> 82;
                  case 3 -> 111;
                  case 4 -> 73;
                  case 5 -> 96;
                  default -> 25;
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
            long var8 = 4572268983475670993L;
            long[] var14 = new long[59];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"ijzqZGOOMTgtRzrXoCFc",1873303453>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"P5fu1IDGcpw7vjPLWKf3",746363599>()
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
                           h = new Integer[59];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              1630, 6243864011008288902L
                           );
                           long var0 = 4663104748733489436L;
                           long[] var6 = new long[36];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"ZE8nja3vCjGr61VjWp62",1239520520>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"IHoB5nhcmDgd4RPVMQFw",992733988>()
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
                                          j = new Long[36];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"y">(
                                             c(9129, 662671452459678546L), 4833719737087602L
                                          );
                                          m$$LB8GocoEEtUIwNSavwJCrcj06IjKi4zBa63SW6fRDujippKQhN11UpmpfUCptIXB8YVSUZTz7q0kcjcaWpCGB4SbMUIy9j4Pp = (l8eust5OcvMfpcih8qOxNw6Eysrk560MuM2YP8ywtOrJgc2C04xDCwZks5q4A1aHdOjJNDuetsRhG3KTtdu8RPorqi4ZuEsDF)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                l8eust5OcvMfpcih8qOxNw6Eysrk560MuM2YP8ywtOrJgc2C04xDCwZks5q4A1aHdOjJNDuetsRhG3KTtdu8RPorqi4ZuEsDF.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"VRnNB6RRJwSIi7PhPhtP",181470688>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"5MXqCeTxVb1wJxsEmnXg",1750240394>()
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

                        var13 = (var12 = (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"4Xmecha4X1Jo6jbgdSuU",832996877>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G<"FSBOsGaWMGDKNq7OG2Zy",1382217744>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11986;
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
               var21 = v(409194020898235L);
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
               var21 = v(409194020898235L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -1860) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 156;
            case 1 -> 219;
            case 2 -> 84;
            case 3 -> 197;
            case 4 -> 229;
            case 5 -> 49;
            case 6 -> 241;
            case 7 -> 51;
            case 8 -> 114;
            case 9 -> 37;
            case 10 -> 39;
            case 11 -> 55;
            case 12 -> 81;
            case 13 -> 162;
            case 14 -> 75;
            case 15 -> 225;
            case 16 -> 204;
            case 17 -> 26;
            case 18 -> 183;
            case 19 -> 122;
            case 20 -> 191;
            case 21 -> 0;
            case 22 -> 170;
            case 23 -> 178;
            case 24 -> 175;
            case 25 -> 83;
            case 26 -> 245;
            case 27 -> 61;
            case 28 -> 166;
            case 29 -> 232;
            case 30 -> 62;
            case 31 -> 222;
            case 32 -> 132;
            case 33 -> 103;
            case 34 -> 106;
            case 35 -> 145;
            case 36 -> 246;
            case 37 -> 215;
            case 38 -> 152;
            case 39 -> 182;
            case 40 -> 74;
            case 41 -> 48;
            case 42 -> 44;
            case 43 -> 1;
            case 44 -> 9;
            case 45 -> 199;
            case 46 -> 131;
            case 47 -> 70;
            case 48 -> 67;
            case 49 -> 192;
            case 50 -> 93;
            case 51 -> 119;
            case 52 -> 28;
            case 53 -> 179;
            case 54 -> 148;
            case 55 -> 188;
            case 56 -> 127;
            case 57 -> 65;
            case 58 -> 97;
            case 59 -> 109;
            case 60 -> 29;
            case 61 -> 69;
            case 62 -> 165;
            case 63 -> 27;
            case 64 -> 24;
            case 65 -> 205;
            case 66 -> 158;
            case 67 -> 244;
            case 68 -> 77;
            case 69 -> 210;
            case 70 -> 143;
            case 71 -> 255;
            case 72 -> 46;
            case 73 -> 112;
            case 74 -> 23;
            case 75 -> 88;
            case 76 -> 36;
            case 77 -> 235;
            case 78 -> 140;
            case 79 -> 211;
            case 80 -> 10;
            case 81 -> 16;
            case 82 -> 194;
            case 83 -> 198;
            case 84 -> 8;
            case 85 -> 151;
            case 86 -> 58;
            case 87 -> 233;
            case 88 -> 137;
            case 89 -> 21;
            case 90 -> 72;
            case 91 -> 134;
            case 92 -> 214;
            case 93 -> 125;
            case 94 -> 3;
            case 95 -> 33;
            case 96 -> 208;
            case 97 -> 234;
            case 98 -> 169;
            case 99 -> 250;
            case 100 -> 139;
            case 101 -> 118;
            case 102 -> 201;
            case 103 -> 141;
            case 104 -> 117;
            case 105 -> 167;
            case 106 -> 4;
            case 107 -> 181;
            case 108 -> 35;
            case 109 -> 126;
            case 110 -> 138;
            case 111 -> 94;
            case 112 -> 116;
            case 113 -> 160;
            case 114 -> 136;
            case 115 -> 105;
            case 116 -> 254;
            case 117 -> 220;
            case 118 -> 172;
            case 119 -> 90;
            case 120 -> 50;
            case 121 -> 153;
            case 122 -> 180;
            case 123 -> 223;
            case 124 -> 54;
            case 125 -> 91;
            case 126 -> 20;
            case 127 -> 168;
            case 128 -> 59;
            case 129 -> 120;
            case 130 -> 38;
            case 131 -> 15;
            case 132 -> 40;
            case 133 -> 171;
            case 134 -> 79;
            case 135 -> 18;
            case 136 -> 78;
            case 137 -> 92;
            case 138 -> 252;
            case 139 -> 2;
            case 140 -> 163;
            case 141 -> 193;
            case 142 -> 243;
            case 143 -> 80;
            case 144 -> 22;
            case 145 -> 45;
            case 146 -> 41;
            case 147 -> 227;
            case 148 -> 19;
            case 149 -> 82;
            case 150 -> 53;
            case 151 -> 177;
            case 152 -> 174;
            case 153 -> 71;
            case 154 -> 195;
            case 155 -> 30;
            case 156 -> 128;
            case 157 -> 187;
            case 158 -> 242;
            case 159 -> 147;
            case 160 -> 157;
            case 161 -> 25;
            case 162 -> 226;
            case 163 -> 13;
            case 164 -> 100;
            case 165 -> 238;
            case 166 -> 217;
            case 167 -> 107;
            case 168 -> 31;
            case 169 -> 130;
            case 170 -> 237;
            case 171 -> 135;
            case 172 -> 123;
            case 173 -> 200;
            case 174 -> 32;
            case 175 -> 57;
            case 176 -> 247;
            case 177 -> 212;
            case 178 -> 230;
            case 179 -> 63;
            case 180 -> 206;
            case 181 -> 186;
            case 182 -> 73;
            case 183 -> 251;
            case 184 -> 184;
            case 185 -> 121;
            case 186 -> 224;
            case 187 -> 146;
            case 188 -> 240;
            case 189 -> 124;
            case 190 -> 14;
            case 191 -> 144;
            case 192 -> 7;
            case 193 -> 104;
            case 194 -> 248;
            case 195 -> 207;
            case 196 -> 176;
            case 197 -> 228;
            case 198 -> 64;
            case 199 -> 110;
            case 200 -> 133;
            case 201 -> 196;
            case 202 -> 101;
            case 203 -> 89;
            case 204 -> 60;
            case 205 -> 221;
            case 206 -> 111;
            case 207 -> 102;
            case 208 -> 6;
            case 209 -> 42;
            case 210 -> 202;
            case 211 -> 253;
            case 212 -> 249;
            case 213 -> 150;
            case 214 -> 95;
            case 215 -> 239;
            case 216 -> 76;
            case 217 -> 34;
            case 218 -> 115;
            case 219 -> 164;
            case 220 -> 85;
            case 221 -> 12;
            case 222 -> 218;
            case 223 -> 154;
            case 224 -> 129;
            case 225 -> 161;
            case 226 -> 99;
            case 227 -> 17;
            case 228 -> 11;
            case 229 -> 52;
            case 230 -> 87;
            case 231 -> 86;
            case 232 -> 56;
            case 233 -> 113;
            case 234 -> 203;
            case 235 -> 98;
            case 236 -> 142;
            case 237 -> 96;
            case 238 -> 5;
            case 239 -> 173;
            case 240 -> 209;
            case 241 -> 213;
            case 242 -> 108;
            case 243 -> 216;
            case 244 -> 185;
            case 245 -> 149;
            case 246 -> 66;
            case 247 -> 231;
            case 248 -> 68;
            case 249 -> 155;
            case 250 -> 236;
            case 251 -> 190;
            case 252 -> 159;
            case 253 -> 43;
            case 254 -> 47;
            default -> 189;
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
      int var3 = (var0 ^ (int)var1 ^ 6371) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static void f() {
      m[0] = "j\u000b\u007fJ>}d\u00028B9f)\u0003u\u0003\r}r\u0007\u0004a<j6\u0016)A'PD\u0018\u0004p\u001f&H\n\tEdc}_gH0vS#\u0015C:!3\u0004\u0003C\u001b]o\u001c3s\u0004j]4%B6VW\u001b`o/$14\u0004R-wC\u001f\u001ae\u0010he:\u0001_\u001e I/2U:h1'\u001ca\u0006eV\u001a0`\u001a";
      m[1] = boolean.class;
      n[1] = "java/lang/Boolean";
      m[2] = int.class;
      n[2] = "java/lang/Integer";
      m[3] = void.class;
      n[3] = "java/lang/Void";
      m[4] = "\u0002g[K\u000bn\fn\u001cC\fuAoQ\u0002\u0003P:p\u001bn\u0005P[R@K7o\u0007j,A\u0015s*p0|+w';1j\u000bV_P\u0007s\u000b2\u0019IC\\\u0004W\\H%\u0014 d[QE|*G\u0000UFc\tM:K\u0011A#@=w\u0005\u00105i\u0006L\u0004U0N\u000e0\u0017R\u000fU\n:\rWVp\u00076\u0004n\u000f";
      m[5] = "\"0s,`\u0012)?bc\u0001\u001c\"4f9";
      m[6] = "}k]LSM}kJ\u0010_Bg J\u000e_W`Q\u001aW\r\u0016";
      m[7] = float.class;
      n[7] = "java/lang/Float";
      m[8] = "\u0019N&\u0003W#\u0019N1_[,\u0003\u00051A[9\u0004tf\u0018\u0002}";
      m[9] = "K\u001a\u001e^+]I\u0004W!4SP\r\u000b\u001e(]J\u000e\u001a";
      m[10] = "\t\u0007B-5S\u0007\u000e\u0005%2HJ\u000fHdmVR.\n43TQ4+(\fn]\u0005\u0014x\rI\u0001:<\u0006j{'U[\u000b\u0013\u0004\u0003Z?0\u0012\u0004%3\\\u0006\fr-[\n'kP<\u0012<0>z70\u000e\u000bh\r=\u0014\u001b/\u0019k7#\\\u0015)Y\u0003+\u001d/>l\u0013S \u000b5{\u0013%?\u0001\u0012I7\t?\u00073";
      m[11] = "\u0018-\u0018_r:\u0018-\u000f\u0003~5\u0002f\u000f\u001d~ \u0005\u0017TH'";
      m[12] = "0BOl{.0BX0w!*\tX.w4-x\np/p";
      m[13] = "\r,Y&\u001b=\r,Nz\u00172\u0017gNd\u0017'\u0010\u0016\u00151A";
      m[14] = "\r\b\u000e\u000e\">\r\b\u0019R.1\u0017C\u0019L.$\u00102K\u0010\u007f`";
      m[15] = "\f\t:|\u0005\u000e\f\t- \t\u0001\u0016B->\t\u0014\u00113\u007fbXVU";
      m[16] = "Q&\n S5_/M(T.\u0012.\u0000il\u0019z \u0013\"HnT9L\u000eX\u0013N\u0016M#r\bi\f\u0015\u0014L\to%n.K<w\u0010b\tR,\t.e\u001aH\u001d\u0004\u0017\u0014|S,X{| U(Jp\u0016\u001bX2J\tK\u0003\b3u\u000fk#qnM7a,nn_(\u001c,_i\u000b ^\u0003C,_\u0001\\\u0000\t";
      m[17] = "\u0019\u000bEi\b\u007f\u0019\u000bR5\u0004p\u0003@R+\u0004e\u00041\u0007tU";
      m[18] = "\u0005^\u0014Ev\u0018\u0005^\u0003\u0019z\u0017\u001f\u0015\u0003\u0007z\u0002\u0018dUS(";
      m[19] = "g%\f\u007f(,l*\u001d0@,b%\u000e";
      m[20] = "+A\u000elf~+A\u00190jq1\n\u0019.jd6{Is;";
      m[21] = "\u0002\u001f\u001dr4 \u0002\u001f\n.8/\u0018T\n08:\u001f%^djz";
      m[22] = "\u0007gl:a(\u0005y%E~&\u001cpyzb(\u0006s";
      m[23] = "\u0006!,\u0001m\u0013\u0018)6N\u000f\u000f\u001f4";
      m[24] = "\u0001\u000b\r-2B\u001f\u0003\u0017bUC\u000e\u0018\u001a8sE";
      m[25] = double.class;
      n[25] = "java/lang/Double";
      m[26] = "%d\u000f&gG%d\u0018zkH?/\u0018dk]8^I<9";
      m[27] = "f\u0003~\u001c}/f\u0003i@q |Hi^q5{9=\u0006\"";
      m[28] = "q\u0016A\u0018Tvq\u0016VDXyk]VZXll,\u0004\u0006\t**";
      m[29] = "\u0014V\u0002x\u0005[\u0014V\u0015$\tT\u000e\u001d\u0015:\tA\tl@eP";
      m[30] = "qn.8}uza?w\u0017vnm4<";
      m[31] = long.class;
      n[31] = "java/lang/Long";
      m[32] = "X$An|\u001dV-\u0006f{\u0006\u001b,K'x\u0015_v\u0003LR\u0018W/?hr7x \rBp\u001e}5>K}\u001e{\u0012$n!\u0000wv\nsE\u001dR+)ex\u001aV\u0005<r 6Z)YUFK\r\u0005\u0001P-\u0018B\u0015\u001a4sC\fp+l\\F@w\u001dg}\u0001F9\u001e{A\u0014@\u0003!rM\u000b|\"\u0006E ";
      m[33] = "\r\u0012\f?k$\r\u0012\u001bcg+\u0017Y\u001b}g>\u0010(M(7";
      m[34] = "DUS{EFDUD'II^\u001eD9I\\Yo\u0013d\u0010\u001b";
      m[35] = "\u0010i\"\f9\u001c\u0010i5P5\u0013\n\"5N5\u0006\rSa\u0017c";
      m[36] = "!gX\u001ev{l7GK\u001dwprBFqE$1\u0012\u001b$\u0012 bBH`ooc^J\u001d/qnK\\``prI! ~}g_\\o\u007fae\"\u001cqrts_Spnv\u000e";
      m[37] = "SN\u0000tU[\u000f\bK\u0005QHC<\u000blUC?IHj\u0012]\u0005\u001f\u0012iA%\u0006\u0010\u0015`RN\u0000\n\u001f=*\u001f[\u001fN?IHM\u001a\u0012\u0005";
      m[38] = ";/I; \fz1[bQ\u0015k5Be='<s\u0013:np8'\u0013:#Kz,\u001aeQJb&\u001d82\u001dt#A\u0002";
      m[39] = ".eaKelab2\u0014\u0014u= fWOqhJ\u0007S(!/~%Rx Pn0f,_Aq'lnMu|\u0015vR\u007fv~!ow*im\u001aWy{P]\u001fSPlR`\u0005DL.Hg+lj{`u\u0005\\v\\)Ihljw~o=QW*{tgji_(1c\u001cZQTh\"-)|qe$Pf}mgY";
      m[40] = "#\u001d#\u001a\u0010e\"\u0007%\u0015z=q\u0006}\u001d\u0016\u000f'K Azhe\u0003|K\u0015=u\nxzKc \u001am\u001c\u0005\"y\u0018\u001d";
      m[41] = "ArU\nZv\u0000lGS+o\u0011h^TG]F.\u000f\u000b\u0010\nFpQ\f\u0011i\u0011fTP+";
      m[42] = "g)Ut\\}?\"\u0016m2\";,Gk^\u0010hj\u001b6\u000fGf)^m\u0003(39Wi2z:0NqO5;,L\f[9h2LkX\"9*'";
      m[43] = "H'v\u0000.q\u001199\u0018\u001ejB?g\u001brX\u0016r;E.\u000fH{f\u0006/oH n\r\u001e";
      m[44] = "m\u007fH>y\":o\u00176\u0010\u0018&.\u001b\u0016j\u0004,O\u001bea)'O\u0000\u001b|\"\u001ax)i,\f?o\u0003;^\u00178^#:L\f1O\u000e,Wx\u000bs\renr+x\u001f2t\u0016*e\t/^.\u0019S\u00144/vmI*\u001dh\"\u0006m\u001a\u0005!\u0005\u0012I.&Qt+h\u000b\u0016o\u0015+W,\u001f.:\n,\u0015T,qomM%a3?wqnt'i/\u00129b\"5\u0015";
      m[45] = "\f.@\fN%M0RU?<\\4KRS\u000e\rv\u0017\f\u0001Y\f$K\\B$C%W^?d](BHB+\\4@5\u00025Q!VHM4M#+\u000f[6\u000erHXM3RH";
      m[46] = "H_;\u0019b\rP\\dK\u001fQ\u000e\u0012r\u0007n[on; n{^\u0005^\u001efk\u0019\u000ef\u001azK\u0012bK\u0005vM\u001btm\u001bXEfw;\u0018!dkT~*^SOu;<%d\u0012A]J{XLo{B}\n@Ao@CVXW;>OY\u001dA]([yoWr\u0003d\nDu8*/k\u0013p0z\"RI\u0007q\u0006cL[^\u0000\u0010d^D\u00058\u0017nPS>:\u001ep\u000b\u0018]m\buW\"";
      m[47] = "\u0019b+xgsVex'\u0016j\n'MgZd\u001efOWy}aSX\"WR\u0018TlLmn_Fz&ol\u0019RU{}k^j-NNJZyWZ\\H_ONC'ny[VulPxil tKJDwgltxAln)_[SCZJPE5SQZO[h#wYTzVc\u001e+iM2bbjw_k\u0013";
      m[48] = "j\u001a-\rW(2\u0011n\u00149w6\u001f?\u0012UEg[dE9~b\u000f%\nZya\u0018gu";
      m[49] = ":$\u0013\"5O;3\u000b US2%\u001b1\u000bT2?\u001fMhQ6+\u000f0'P*)r";
      m[50] = "am\u0003\u001e@`c$A\u001e\u007fia*\u001a\u0015\u0013[5kDK\u007f3kh\u001a\u0018B2qn\u0015r";
      m[51] = "N5\"B\u001dTLx+\u0018lOD9:\u0004\rRE\t>\u0017\u0016XN>SE\u0000UJ8.\n\u0001IHE=\u0007\u0000_L:-\u0012\u0005M#";
      m[52] = "o\u0005z0*ciV, P~|\u0004i$,xzi|=?!b\u000fp1nf\u0000";
      m[53] = "Tjw\u000f)dD\u007fr\u001dF`WiR\u0003)\u007fW\\k\u0004=\u001bZs\u007fY+zZ|!\u000eF{\\q'\b'{S/pe&}^)v\u0004&r\u0000~\u001b\u0005 \u007f\u0006xz\u0005/!Q\u0015u\u001a*qUje\u000f/c:";
      m[54] = "?gJR]\r'd\u0015\u0000 Qy*,\t\u001fn/<\u0016_Bn>c,x\u001em5^\u0003a[P\u0005@6\u007f]Z*z4Pov\u001a6-cKT\u0014H#X\u007fD1=\u0011t@soW#K[}.@8oa]\u000fM\u0018W_e\n{\u0010wq[\njOLmIj87]]t2D=NkPoF\u00121\u0010M,g@^E]%cq\fLT<{\fCMH>\u0006HQDQ-mNKN\fUgHHILne\u000bM\u00194";
      m[55] = "0\u0010^\u0015VB}@A@=Na\u0005DMQ|5G\u0018\u0011\f+1\u0015DC@V~\u0014XA=\u0016`\u0019MW@Ya\u0005O*\u0000Gl\u0010YWOFp\u0012$\u0017QKe\u0004YXPWgy";
      m[56] = "n{/]\u0003wbw~\u001aaqhp\u0006\u000e\u0011m\u00012y\fYi;d#\u000f\n\u0011";
      m[57] = "!:'f<9;ov0M>./-n!\f}jw9Mbz<uqw4 ?&\t";
      m[58] = "\u001a\u001e:\u007fk\f\u001aE2tZ\t\u0010Z;b6;D\u0017`?dl\u001c\u001f\"l\"W\u001e\\'<Z";
      m[59] = "\u0016I';x@\f\u001cvm\tG\u0019\\-3euN\u0011pl5\"M\u0019\"lq\u0018\u001bC!?\t";
      m[60] = "F;\u0011Gfe\u0007%\u0003\u001e\u0017|\u0016!\u001a\u0019{NAgKF&\u0019A9\u0015A-z\u0016/\u0010\u001d\u0017";
      m[61] = "9;ellj\"900\u0012u655j~Geuo0#\u0010f%5dom)$)f\u0012";
      m[62] = "sv3!0?\u007fzbfR?qv \u001fn`%~`n#\"ud\\";
      m[63] = "(f\u0005Mb657\u001b\u0012\u0004+&w\u0018\u0011h\u0019r;DK:N$g\u0011\u000b~2\"4G\u001b\u0004";
      m[64] = "\u0014;\u0018yc@\u000enI/\u0012G\u001b.\u0012q~uKmK+\u0012\u001bO=Jn(M\u0015>\u0019\u0016";
      m[65] = "GXd<J\u001eFO|>*\rMBO2V\u0017wYK7M\u0005W><3N\tSU:)DT+\u0003i3C\u0011VLh/Al";
      m[66] = "9\u001d(B'2&B/PY;:F$c8#&|,e>\"7D&)=&-L9\u00138c'ZKI?;aM*I0e6 ";
      m[67] = "N\u000e\f7\u000f(P\u0016Ure%F\u0016ng\u00017Fj\f7\\2\u0017\u001bAu\f(+";
      m[68] = "V]M9+2\u0001M\u00121B\u0006\\FD\"z*/V5n\bi*P\u0006/$e\u000e\\>\u001d\u00041\u0017y4i8\u001f\u0014K\u0011\u0017%\u0006-\u000f\u0011j!g\u0007jOi\u007f\u001c\u0016X\b\u0013\u00064R\\\u00191\u001b\n\rW+\u0011s?,\\3o0!]\\?(\u0010\u001b+[>0\u0013\u00131eM4&\u001f?J8!8`\u000f\f&S&!\u001d[\u0006i#d\u0017Mtj\"<\bO\u001fl86U7";
      m[69] = "2|^\u0019*\u001fglW\u001d\u001b\u0015oyG\u001fw'9=\u0016E#p?iG\u0011f\rph[\u0013\u001b\u0011;|N\u0000 \u0013xy\u001ex";
      m[70] = "C#(\r((An!WY3I/0K8.HSd[9 S.+Z%\".=&[3&Q-3^!I";
      m[71] = "%\u001dOUjC'^J\u0005\u0012\u001d)XV[~/}\u001c\f\u0004\u0012\u0019}]_D)\u001b>X\u000f<sA=MN\u0007q\u00028\u001d6";
      m[72] = "p=\u001f\tEU1#\rP4L '\u0014WX~waE\b\b)-=\u0010\fYH-2N[4I+?H]UI$a\u001f0TO)g\u0019QT@w0t\nPFra\u0017]FC.[";
      m[73] = "#\f\u000evdh9Y_ \u0015o,\u0019\u0004~y]{]^\"/\nx\\\u000b!m0.\u0006\br\u0015";
      m[74] = "E.>=u*\u0018|ev\u000b)Nn`!g\u001b\u001d(9\u007f3LA`0'u6Zbe{\u000bvG}?|h!QxcF";
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 196 && var6 != 'T' && var6 != 238 && var6 != 'd') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 217) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'y') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 196) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'T') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 238) {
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
            "me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3"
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
               var10 = v(409194020898235L);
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
               case 0 -> 49;
               case 1 -> 13;
               case 2 -> 63;
               case 3 -> 1;
               case 4 -> 2;
               case 5 -> 18;
               case 6 -> 11;
               case 7 -> 45;
               case 8 -> 52;
               case 9 -> 19;
               case 10 -> 60;
               case 11 -> 34;
               case 12 -> 62;
               case 13 -> 14;
               case 14 -> 41;
               case 15 -> 56;
               case 16 -> 32;
               case 17 -> 7;
               case 18 -> 36;
               case 19 -> 55;
               case 20 -> 6;
               case 21 -> 3;
               case 22 -> 5;
               case 23 -> 51;
               case 24 -> 33;
               case 25 -> 28;
               case 26 -> 24;
               case 27 -> 4;
               case 28 -> 46;
               case 29 -> 61;
               case 30 -> 30;
               case 31 -> 50;
               case 32 -> 23;
               case 33 -> 47;
               case 34 -> 43;
               case 35 -> 15;
               case 36 -> 58;
               case 37 -> 38;
               case 38 -> 0;
               case 39 -> 53;
               case 40 -> 37;
               case 41 -> 25;
               case 42 -> 27;
               case 43 -> 10;
               case 44 -> 44;
               case 45 -> 31;
               case 46 -> 12;
               case 47 -> 42;
               case 48 -> 9;
               case 49 -> 29;
               case 50 -> 17;
               case 51 -> 35;
               case 52 -> 57;
               case 53 -> 21;
               case 54 -> 59;
               case 55 -> 54;
               case 56 -> 40;
               case 57 -> 26;
               case 58 -> 20;
               case 59 -> 22;
               case 60 -> 16;
               case 61 -> 39;
               case 62 -> 8;
               default -> 48;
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

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(MatrixStack var1, ModelPart var2) {
      try {
         if (var2.field_3674 != 0.0F) {
            f<"Ù">(var1, f<"Ù">(RotationAxis.field_40718, var2.field_3674, 4933133402865776L), 2697817035128734L);
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      try {
         if (var2.field_3675 != 0.0F) {
            f<"Ù">(var1, f<"Ù">(RotationAxis.field_40715, var2.field_3675, 4933133402865776L), 2697817035128734L);
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      try {
         if (var2.field_3654 != 0.0F) {
            f<"Ù">(var1, f<"Ù">(RotationAxis.field_40713, var2.field_3654, 4933133402865776L), 2697817035128734L);
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }
   }

   public Vec3d m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(Entity var1, float var2, int var3) {
      return f<"Ù">(
         f<"Ù">(var1, var2, 4923492745650858L),
         f<"Ù">(
            f<"Ù">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1773, 3063785776946991L),
            4117487420226441L
         ),
         5013972184689065L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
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
      // 0000: aload 1
      // 0001: ldc2_w 3309224059196304
      // 0004: invokedynamic Ù (Ljava/lang/Object;J)Lnet/minecraft/client/util/math/MatrixStack; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0009: astore 2
      // 000a: aload 1
      // 000b: ldc2_w 2767958729201837
      // 000e: invokedynamic Ù (Ljava/lang/Object;J)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0013: fstore 3
      // 0014: aload 2
      // 0015: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW (Lnet/minecraft/client/util/math/MatrixStack;)V
      // 0018: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 001b: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 001e: ldc2_w 4444918565293783
      // 0021: invokedynamic Ù (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0026: ldc2_w 3699716065211818
      // 0029: invokedynamic Ù (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 002e: astore 4
      // 0030: aload 4
      // 0032: ldc2_w 3967729081891364
      // 0035: invokedynamic Ù (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003a: ifeq 102f
      // 003d: aload 4
      // 003f: ldc2_w 4389941547494737
      // 0042: invokedynamic Ù (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0047: checkcast net/minecraft/client/network/AbstractClientPlayerEntity
      // 004a: astore 5
      // 004c: aload 5
      // 004e: ldc2_w 4196302422018750
      // 0051: invokedynamic Ù (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0056: ifne 0030
      // 0059: aload 5
      // 005b: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 005e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0061: if_acmpne 006b
      // 0064: goto 0030
      // 0067: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 006a: athrow
      // 006b: aload 0
      // 006c: getfield me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.m$$FJxxEyJRXqjTtaepeoPkPwBHkQm7TU7syHAkaHddETgnZbZYaDU92LYVl7ySZwBxOcZKbZuwI2PS8hqZdOXyueuEKqnU9iDCL Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 006f: ldc2_w 4721337199805791
      // 0072: invokedynamic Ù (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0077: checkcast java/awt/Color
      // 007a: astore 6
      // 007c: aload 0
      // 007d: aload 5
      // 007f: fload 3
      // 0080: sipush 3251
      // 0083: ldc2_w 7173910032952631904
      // 0086: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0089: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 008c: ixor
      // 008d: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0090: sipush 11141
      // 0093: ldc2_w 5317377624913708412
      // 0096: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0099: iand
      // 009a: iushr
      // 009b: sipush 4373
      // 009e: ldc2_w 4335313754734575557
      // 00a1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 00a4: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00a7: ixor
      // 00a8: sipush 28341
      // 00ab: ldc2_w 8336544165131042910
      // 00ae: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 00b1: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00b4: sipush 18969
      // 00b7: ldc2_w 3988185187890160877
      // 00ba: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 00bd: iand
      // 00be: isub
      // 00bf: ishl
      // 00c0: ior
      // 00c1: ldc2_w 3831335069921009
      // 00c4: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;FIJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c9: astore 7
      // 00cb: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 00ce: ldc2_w 3585990661312686
      // 00d1: invokedynamic Ù (Ljava/lang/Object;J)Lnet/minecraft/client/render/entity/EntityRenderDispatcher; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d6: aload 5
      // 00d8: ldc2_w 2870356883544078
      // 00db: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/client/render/entity/EntityRenderer; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e0: checkcast net/minecraft/client/render/entity/PlayerEntityRenderer
      // 00e3: astore 8
      // 00e5: aload 8
      // 00e7: ldc2_w 3377844693217611
      // 00ea: invokedynamic Ù (Ljava/lang/Object;J)Lnet/minecraft/client/render/entity/model/EntityModel; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ef: checkcast net/minecraft/client/render/entity/model/PlayerEntityModel
      // 00f2: astore 9
      // 00f4: fload 3
      // 00f5: aload 5
      // 00f7: getfield net/minecraft/client/network/AbstractClientPlayerEntity.field_6220 F
      // 00fa: aload 5
      // 00fc: getfield net/minecraft/client/network/AbstractClientPlayerEntity.field_6283 F
      // 00ff: ldc2_w 2574238438331437
      // 0102: invokedynamic y (FFFJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0107: fstore 10
      // 0109: aload 8
      // 010b: aload 5
      // 010d: aload 1
      // 010e: ldc2_w 2767958729201837
      // 0111: invokedynamic Ù (Ljava/lang/Object;J)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0116: ldc2_w 2972454385673438
      // 0119: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;FJ)Lnet/minecraft/client/render/entity/state/EntityRenderState; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011e: checkcast net/minecraft/client/render/entity/state/PlayerEntityRenderState
      // 0121: astore 11
      // 0123: aload 9
      // 0125: aload 11
      // 0127: ldc2_w 5249219711061597
      // 012a: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012f: aload 11
      // 0131: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53458 Z
      // 0134: ifeq 01bf
      // 0137: sipush 18602
      // 013a: ldc2_w 2963127030977062517
      // 013d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0140: sipush 26891
      // 0143: ldc2_w 7831021555712378839
      // 0146: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0149: iand
      // 014a: sipush 21455
      // 014d: ldc2_w 5958724517626608900
      // 0150: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0153: ishl
      // 0154: sipush 15918
      // 0157: ldc2_w 3403758066742956244
      // 015a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 015d: sipush 6616
      // 0160: ldc2_w 9091927632676108037
      // 0163: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0166: iushr
      // 0167: sipush 28863
      // 016a: ldc2_w 6123169917379141245
      // 016d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0170: iand
      // 0171: ior
      // 0172: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0175: bipush -1
      // 0176: ixor
      // 0177: sipush 28863
      // 017a: ldc2_w 6123169917379141245
      // 017d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0180: iand
      // 0181: isub
      // 0182: bipush -1
      // 0183: ixor
      // 0184: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0187: sipush 6616
      // 018a: ldc2_w 9091927632676108037
      // 018d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0190: iushr
      // 0191: sipush 28863
      // 0194: ldc2_w 6123169917379141245
      // 0197: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 019a: iand
      // 019b: ixor
      // 019c: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 019f: sipush 28863
      // 01a2: ldc2_w 6123169917379141245
      // 01a5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01a8: iand
      // 01a9: isub
      // 01aa: ldc2_w 4579825945187563
      // 01ad: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b2: aload 11
      // 01b4: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53448 F
      // 01b7: fsub
      // 01b8: goto 0232
      // 01bb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01be: athrow
      // 01bf: sipush 24284
      // 01c2: ldc2_w 7323652066999824393
      // 01c5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01c8: sipush 6616
      // 01cb: ldc2_w 9091927632676108037
      // 01ce: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01d1: iushr
      // 01d2: sipush 28863
      // 01d5: ldc2_w 6123169917379141245
      // 01d8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01db: iand
      // 01dc: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01df: sipush 6616
      // 01e2: ldc2_w 9091927632676108037
      // 01e5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01e8: iushr
      // 01e9: sipush 28863
      // 01ec: ldc2_w 6123169917379141245
      // 01ef: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01f2: iand
      // 01f3: ixor
      // 01f4: sipush 6616
      // 01f7: ldc2_w 9091927632676108037
      // 01fa: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 01fd: ishl
      // 01fe: sipush 13526
      // 0201: ldc2_w 4671283455875127860
      // 0204: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0207: sipush 28863
      // 020a: ldc2_w 6123169917379141245
      // 020d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0210: iand
      // 0211: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0214: sipush 28863
      // 0217: ldc2_w 6123169917379141245
      // 021a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 021d: iand
      // 021e: isub
      // 021f: sipush 28863
      // 0222: ldc2_w 6123169917379141245
      // 0225: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0228: iand
      // 0229: ior
      // 022a: ldc2_w 4579825945187563
      // 022d: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0232: fstore 12
      // 0234: aload 11
      // 0236: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53403 F
      // 0239: fconst_0
      // 023a: fload 12
      // 023c: ldc2_w 3910897241106365
      // 023f: invokedynamic y (FFFJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0244: fstore 13
      // 0246: aload 5
      // 0248: ldc2_w 5184233035946650
      // 024b: invokedynamic Ù (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0250: istore 14
      // 0252: aload 5
      // 0254: ldc2_w 4549578977618790
      // 0257: invokedynamic Ù (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025c: istore 15
      // 025e: aload 5
      // 0260: ldc2_w 4024286369955338
      // 0263: invokedynamic Ù (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0268: istore 16
      // 026a: aload 9
      // 026c: getfield net/minecraft/client/render/entity/model/PlayerEntityModel.field_3398 Lnet/minecraft/client/model/ModelPart;
      // 026f: astore 17
      // 0271: aload 9
      // 0273: getfield net/minecraft/client/render/entity/model/PlayerEntityModel.field_27433 Lnet/minecraft/client/model/ModelPart;
      // 0276: astore 18
      // 0278: aload 9
      // 027a: getfield net/minecraft/client/render/entity/model/PlayerEntityModel.field_3401 Lnet/minecraft/client/model/ModelPart;
      // 027d: astore 19
      // 027f: aload 9
      // 0281: getfield net/minecraft/client/render/entity/model/PlayerEntityModel.field_3397 Lnet/minecraft/client/model/ModelPart;
      // 0284: astore 20
      // 0286: aload 9
      // 0288: getfield net/minecraft/client/render/entity/model/PlayerEntityModel.field_3392 Lnet/minecraft/client/model/ModelPart;
      // 028b: astore 21
      // 028d: aload 2
      // 028e: ldc2_w 2937628904117126
      // 0291: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0296: aload 2
      // 0297: aload 7
      // 0299: getfield net/minecraft/util/math/Vec3d.field_1352 D
      // 029c: aload 7
      // 029e: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 02a1: aload 7
      // 02a3: getfield net/minecraft/util/math/Vec3d.field_1350 D
      // 02a6: ldc2_w 5131935168361162
      // 02a9: invokedynamic Ù (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ae: aload 2
      // 02af: new org/joml/Quaternionf
      // 02b2: dup
      // 02b3: invokespecial org/joml/Quaternionf.<init> ()V
      // 02b6: fload 10
      // 02b8: sipush 26528
      // 02bb: ldc2_w 3528325083059013970
      // 02be: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 02c1: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02c4: sipush 28863
      // 02c7: ldc2_w 6123169917379141245
      // 02ca: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 02cd: iand
      // 02ce: isub
      // 02cf: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02d2: sipush 6616
      // 02d5: ldc2_w 9091927632676108037
      // 02d8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 02db: iushr
      // 02dc: sipush 28863
      // 02df: ldc2_w 6123169917379141245
      // 02e2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 02e5: iand
      // 02e6: iadd
      // 02e7: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02ea: ixor
      // 02eb: ldc2_w 4579825945187563
      // 02ee: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f3: fadd
      // 02f4: f2d
      // 02f5: sipush 1743
      // 02f8: ldc2_w 4972255901265534519
      // 02fb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 02fe: ldc2_w 4687716747752816
      // 0301: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0306: dmul
      // 0307: sipush 32569
      // 030a: ldc2_w 8027161531342907337
      // 030d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0310: ldc2_w 4687716747752816
      // 0313: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0318: ddiv
      // 0319: dconst_0
      // 031a: sipush 16218
      // 031d: ldc2_w 452707193053849504
      // 0320: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0323: ldc2_w 4687716747752816
      // 0326: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032b: dconst_0
      // 032c: ldc2_w 3798971464532037
      // 032f: invokedynamic Ù (Ljava/lang/Object;DDDDJ)Lorg/joml/Quaternionf; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0334: ldc2_w 2697817035128734
      // 0337: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033c: iload 16
      // 033e: ifeq 043e
      // 0341: aload 11
      // 0343: ldc2_w 4343879929319196
      // 0346: invokedynamic Ù (Ljava/lang/Object;J)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034b: fstore 12
      // 034d: aload 11
      // 034f: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53459 Z
      // 0352: ifne 0416
      // 0355: aload 2
      // 0356: getstatic net/minecraft/util/math/RotationAxis.field_40714 Lnet/minecraft/util/math/RotationAxis;
      // 0359: fload 12
      // 035b: sipush 29017
      // 035e: ldc2_w 3100059750053044104
      // 0361: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0364: sipush 22340
      // 0367: ldc2_w 3852593119040305540
      // 036a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 036d: iushr
      // 036e: sipush 9524
      // 0371: ldc2_w 2590447703289170935
      // 0374: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0377: sipush 5676
      // 037a: ldc2_w 6415561461190834403
      // 037d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0380: ishl
      // 0381: ior
      // 0382: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0385: ixor
      // 0386: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0389: sipush 28863
      // 038c: ldc2_w 6123169917379141245
      // 038f: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0392: iand
      // 0393: isub
      // 0394: sipush 29171
      // 0397: ldc2_w 8934030416040648467
      // 039a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 039d: ishl
      // 039e: sipush 9524
      // 03a1: ldc2_w 2590447703289170935
      // 03a4: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03a7: sipush 7041
      // 03aa: ldc2_w 4348790617093682503
      // 03ad: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03b0: iushr
      // 03b1: sipush 9524
      // 03b4: ldc2_w 2590447703289170935
      // 03b7: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03ba: sipush 16024
      // 03bd: ldc2_w 1809850438240866369
      // 03c0: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03c3: ishl
      // 03c4: ior
      // 03c5: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03c8: ixor
      // 03c9: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03cc: sipush 28863
      // 03cf: ldc2_w 6123169917379141245
      // 03d2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03d5: iand
      // 03d6: isub
      // 03d7: sipush 16078
      // 03da: ldc2_w 3876027066783174703
      // 03dd: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03e0: iushr
      // 03e1: ior
      // 03e2: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03e5: sipush 8568
      // 03e8: ldc2_w 4861306866776313756
      // 03eb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 03ee: ishl
      // 03ef: ixor
      // 03f0: ldc2_w 4579825945187563
      // 03f3: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f8: aload 11
      // 03fa: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53448 F
      // 03fd: fsub
      // 03fe: fmul
      // 03ff: ldc2_w 3652153977484869
      // 0402: invokedynamic Ù (Ljava/lang/Object;FJ)Lorg/joml/Quaternionf; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0407: ldc2_w 2697817035128734
      // 040a: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040f: goto 0416
      // 0412: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0415: athrow
      // 0416: aload 11
      // 0418: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53535 Z
      // 041b: ifeq 05a1
      // 041e: aload 2
      // 041f: getstatic net/minecraft/util/math/RotationAxis.field_40716 Lnet/minecraft/util/math/RotationAxis;
      // 0422: aload 11
      // 0424: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53521 F
      // 0427: ldc2_w 4933133402865776
      // 042a: invokedynamic Ù (Ljava/lang/Object;FJ)Lorg/joml/Quaternionf; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042f: ldc2_w 2697817035128734
      // 0432: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0437: goto 05a1
      // 043a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 043d: athrow
      // 043e: aload 11
      // 0440: getfield net/minecraft/client/render/entity/state/PlayerEntityRenderState.field_53403 F
      // 0443: fconst_0
      // 0444: fcmpl
      // 0445: ifle 05a1
      // 0448: aload 2
      // 0449: getstatic net/minecraft/util/math/RotationAxis.field_40714 Lnet/minecraft/util/math/RotationAxis;
      // 044c: fload 13
      // 044e: ldc2_w 3652153977484869
      // 0451: invokedynamic Ù (Ljava/lang/Object;FJ)Lorg/joml/Quaternionf; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0456: ldc2_w 2697817035128734
      // 0459: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045e: iload 14
      // 0460: ifeq 05a1
      // 0463: goto 046a
      // 0466: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0469: athrow
      // 046a: aload 2
      // 046b: fconst_0
      // 046c: sipush 17297
      // 046f: ldc2_w 6697646456893631813
      // 0472: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0475: sipush 7041
      // 0478: ldc2_w 4348790617093682503
      // 047b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 047e: iushr
      // 047f: sipush 18614
      // 0482: ldc2_w 9049960565309531717
      // 0485: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0488: sipush 16024
      // 048b: ldc2_w 1809850438240866369
      // 048e: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0491: ishl
      // 0492: ior
      // 0493: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0496: ixor
      // 0497: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 049a: sipush 28863
      // 049d: ldc2_w 6123169917379141245
      // 04a0: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04a3: iand
      // 04a4: isub
      // 04a5: sipush 17875
      // 04a8: ldc2_w 8636374950141881128
      // 04ab: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04ae: ishl
      // 04af: sipush 18614
      // 04b2: ldc2_w 9049960565309531717
      // 04b5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04b8: sipush 7041
      // 04bb: ldc2_w 4348790617093682503
      // 04be: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04c1: iushr
      // 04c2: sipush 18614
      // 04c5: ldc2_w 9049960565309531717
      // 04c8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04cb: sipush 16024
      // 04ce: ldc2_w 1809850438240866369
      // 04d1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04d4: ishl
      // 04d5: ior
      // 04d6: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 04d9: ixor
      // 04da: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 04dd: sipush 28863
      // 04e0: ldc2_w 6123169917379141245
      // 04e3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04e6: iand
      // 04e7: isub
      // 04e8: sipush 2872
      // 04eb: ldc2_w 2986123254709626319
      // 04ee: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04f1: iushr
      // 04f2: ior
      // 04f3: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 04f6: sipush 27967
      // 04f9: ldc2_w 5085691986038211529
      // 04fc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 04ff: ishl
      // 0500: ixor
      // 0501: ldc2_w 4579825945187563
      // 0504: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0509: sipush 11877
      // 050c: ldc2_w 2905454483538949773
      // 050f: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0512: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0515: sipush 28863
      // 0518: ldc2_w 6123169917379141245
      // 051b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 051e: iand
      // 051f: i2l
      // 0520: lsub
      // 0521: l2i
      // 0522: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0525: sipush 6616
      // 0528: ldc2_w 9091927632676108037
      // 052b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 052e: iushr
      // 052f: sipush 28863
      // 0532: ldc2_w 6123169917379141245
      // 0535: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0538: iand
      // 0539: sipush 28863
      // 053c: ldc2_w 6123169917379141245
      // 053f: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0542: iand
      // 0543: ixor
      // 0544: sipush 6616
      // 0547: ldc2_w 9091927632676108037
      // 054a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 054d: ishl
      // 054e: sipush 5863
      // 0551: ldc2_w 6975763919870758401
      // 0554: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0557: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 055a: sipush 6616
      // 055d: ldc2_w 9091927632676108037
      // 0560: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0563: iushr
      // 0564: sipush 28863
      // 0567: ldc2_w 6123169917379141245
      // 056a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 056d: iand
      // 056e: i2l
      // 056f: lsub
      // 0570: l2i
      // 0571: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0574: sipush 28863
      // 0577: ldc2_w 6123169917379141245
      // 057a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 057d: iand
      // 057e: sipush 28863
      // 0581: ldc2_w 6123169917379141245
      // 0584: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0587: iand
      // 0588: ixor
      // 0589: ior
      // 058a: ldc2_w 4579825945187563
      // 058d: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0592: ldc2_w 3209121314007533
      // 0595: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059a: goto 05a1
      // 059d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05a0: athrow
      // 05a1: dconst_0
      // 05a2: iload 15
      // 05a4: ifeq 05bf
      // 05a7: sipush 26720
      // 05aa: ldc2_w 2787934865228624010
      // 05ad: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 05b0: ldc2_w 4687716747752816
      // 05b3: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b8: goto 05d0
      // 05bb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05be: athrow
      // 05bf: sipush 11935
      // 05c2: ldc2_w 8339460346721384038
      // 05c5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 05c8: ldc2_w 4687716747752816
      // 05cb: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d0: iload 15
      // 05d2: ifeq 05ed
      // 05d5: sipush 28810
      // 05d8: ldc2_w 3492733871059822715
      // 05db: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 05de: ldc2_w 4687716747752816
      // 05e1: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e6: goto 05ee
      // 05e9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05ec: athrow
      // 05ed: dconst_0
      // 05ee: aload 6
      // 05f0: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 05f3: dconst_0
      // 05f4: iload 15
      // 05f6: ifeq 0611
      // 05f9: sipush 12806
      // 05fc: ldc2_w 1785965152131558116
      // 05ff: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0602: ldc2_w 4687716747752816
      // 0605: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060a: goto 0622
      // 060d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0610: athrow
      // 0611: sipush 2911
      // 0614: ldc2_w 4289479851956736928
      // 0617: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 061a: ldc2_w 4687716747752816
      // 061d: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0622: dconst_0
      // 0623: aload 6
      // 0625: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0628: sipush 18608
      // 062b: ldc2_w 6254182699228254289
      // 062e: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0631: ldc2_w 4687716747752816
      // 0634: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0639: iload 15
      // 063b: ifeq 0656
      // 063e: sipush 2677
      // 0641: ldc2_w 2825942022144397953
      // 0644: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0647: ldc2_w 4687716747752816
      // 064a: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064f: goto 0667
      // 0652: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0655: athrow
      // 0656: sipush 7856
      // 0659: ldc2_w 8088979233882474062
      // 065c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 065f: ldc2_w 4687716747752816
      // 0662: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0667: dconst_0
      // 0668: aload 6
      // 066a: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 066d: sipush 1556
      // 0670: ldc2_w 2511328393316015843
      // 0673: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0676: ldc2_w 4687716747752816
      // 0679: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067e: iload 15
      // 0680: ifeq 069b
      // 0683: sipush 5654
      // 0686: ldc2_w 3089970925376016085
      // 0689: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 068c: ldc2_w 4687716747752816
      // 068f: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0694: goto 06ac
      // 0697: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 069a: athrow
      // 069b: sipush 9185
      // 069e: ldc2_w 3510014927311551260
      // 06a1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 06a4: ldc2_w 4687716747752816
      // 06a7: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ac: dconst_0
      // 06ad: aload 6
      // 06af: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 06b2: sipush 31954
      // 06b5: ldc2_w 8180176765811909665
      // 06b8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 06bb: ldc2_w 4687716747752816
      // 06be: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c3: iload 15
      // 06c5: ifeq 06e0
      // 06c8: sipush 31870
      // 06cb: ldc2_w 2316318034066957459
      // 06ce: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 06d1: ldc2_w 4687716747752816
      // 06d4: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d9: goto 06f1
      // 06dc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06df: athrow
      // 06e0: sipush 16870
      // 06e3: ldc2_w 6039351371870918915
      // 06e6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 06e9: ldc2_w 4687716747752816
      // 06ec: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f1: iload 15
      // 06f3: ifeq 070e
      // 06f6: sipush 28532
      // 06f9: ldc2_w 6998531482419558299
      // 06fc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 06ff: ldc2_w 4687716747752816
      // 0702: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0707: goto 070f
      // 070a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 070d: athrow
      // 070e: dconst_0
      // 070f: aload 6
      // 0711: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0714: sipush 10200
      // 0717: ldc2_w 725238719897222963
      // 071a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 071d: ldc2_w 4687716747752816
      // 0720: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0725: iload 15
      // 0727: ifeq 0742
      // 072a: sipush 28461
      // 072d: ldc2_w 6984997484954679263
      // 0730: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0733: ldc2_w 4687716747752816
      // 0736: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073b: goto 0753
      // 073e: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0741: athrow
      // 0742: sipush 16870
      // 0745: ldc2_w 6039351371870918915
      // 0748: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 074b: ldc2_w 4687716747752816
      // 074e: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0753: iload 15
      // 0755: ifeq 0770
      // 0758: sipush 28532
      // 075b: ldc2_w 6998531482419558299
      // 075e: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0761: ldc2_w 4687716747752816
      // 0764: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0769: goto 0771
      // 076c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 076f: athrow
      // 0770: dconst_0
      // 0771: aload 6
      // 0773: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0776: aload 2
      // 0777: ldc2_w 2937628904117126
      // 077a: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077f: aload 2
      // 0780: fconst_0
      // 0781: iload 15
      // 0783: ifeq 07c8
      // 0786: sipush 14466
      // 0789: ldc2_w 828448468210161219
      // 078c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 078f: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0792: sipush 28863
      // 0795: ldc2_w 6123169917379141245
      // 0798: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 079b: iand
      // 079c: isub
      // 079d: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07a0: sipush 6616
      // 07a3: ldc2_w 9091927632676108037
      // 07a6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 07a9: iushr
      // 07aa: sipush 28863
      // 07ad: ldc2_w 6123169917379141245
      // 07b0: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 07b3: iand
      // 07b4: iadd
      // 07b5: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07b8: ixor
      // 07b9: ldc2_w 4579825945187563
      // 07bc: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c1: goto 0853
      // 07c4: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07c7: athrow
      // 07c8: sipush 20483
      // 07cb: ldc2_w 2313180510185277633
      // 07ce: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 07d1: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07d4: sipush 6616
      // 07d7: ldc2_w 9091927632676108037
      // 07da: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 07dd: iushr
      // 07de: sipush 28863
      // 07e1: ldc2_w 6123169917379141245
      // 07e4: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 07e7: iand
      // 07e8: i2l
      // 07e9: lsub
      // 07ea: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07ed: sipush 28863
      // 07f0: ldc2_w 6123169917379141245
      // 07f3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 07f6: iand
      // 07f7: i2l
      // 07f8: lsub
      // 07f9: l2i
      // 07fa: sipush 28863
      // 07fd: ldc2_w 6123169917379141245
      // 0800: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0803: iand
      // 0804: sipush 6616
      // 0807: ldc2_w 9091927632676108037
      // 080a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 080d: ishl
      // 080e: sipush 13455
      // 0811: ldc2_w 2973680214706039905
      // 0814: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0817: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 081a: sipush 6616
      // 081d: ldc2_w 9091927632676108037
      // 0820: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0823: iushr
      // 0824: sipush 28863
      // 0827: ldc2_w 6123169917379141245
      // 082a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 082d: iand
      // 082e: i2l
      // 082f: lsub
      // 0830: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0833: sipush 28863
      // 0836: ldc2_w 6123169917379141245
      // 0839: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 083c: iand
      // 083d: i2l
      // 083e: ladd
      // 083f: l2i
      // 0840: sipush 28863
      // 0843: ldc2_w 6123169917379141245
      // 0846: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0849: iand
      // 084a: ior
      // 084b: ldc2_w 4579825945187563
      // 084e: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0853: fconst_0
      // 0854: ldc2_w 3209121314007533
      // 0857: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085c: aload 0
      // 085d: aload 2
      // 085e: aload 17
      // 0860: ldc2_w 3287144669843654
      // 0863: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0868: dconst_0
      // 0869: dconst_0
      // 086a: dconst_0
      // 086b: aload 6
      // 086d: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0870: dconst_0
      // 0871: sipush 21699
      // 0874: ldc2_w 3309896708470688807
      // 0877: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 087a: ldc2_w 4687716747752816
      // 087d: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0882: dconst_0
      // 0883: aload 6
      // 0885: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0888: aload 2
      // 0889: ldc2_w 4223363285903426
      // 088c: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0891: aload 2
      // 0892: ldc2_w 2937628904117126
      // 0895: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089a: aload 2
      // 089b: sipush 27033
      // 089e: ldc2_w 7574164220467038033
      // 08a1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08a4: sipush 17875
      // 08a7: ldc2_w 8636374950141881128
      // 08aa: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08ad: iushr
      // 08ae: sipush 22800
      // 08b1: ldc2_w 5546161966667855840
      // 08b4: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08b7: sipush 2872
      // 08ba: ldc2_w 2986123254709626319
      // 08bd: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08c0: ishl
      // 08c1: ior
      // 08c2: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08c5: bipush 3
      // 08c6: ishl
      // 08c7: ixor
      // 08c8: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08cb: sipush 28863
      // 08ce: ldc2_w 6123169917379141245
      // 08d1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08d4: iand
      // 08d5: isub
      // 08d6: sipush 26554
      // 08d9: ldc2_w 1164975249280420211
      // 08dc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08df: iushr
      // 08e0: sipush 22800
      // 08e3: ldc2_w 5546161966667855840
      // 08e6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08e9: sipush 17875
      // 08ec: ldc2_w 8636374950141881128
      // 08ef: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08f2: iushr
      // 08f3: sipush 22800
      // 08f6: ldc2_w 5546161966667855840
      // 08f9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 08fc: sipush 2872
      // 08ff: ldc2_w 2986123254709626319
      // 0902: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0905: ishl
      // 0906: ior
      // 0907: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 090a: bipush 3
      // 090b: ishl
      // 090c: ixor
      // 090d: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0910: sipush 28863
      // 0913: ldc2_w 6123169917379141245
      // 0916: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0919: iand
      // 091a: isub
      // 091b: sipush 28229
      // 091e: ldc2_w 2579109520442212512
      // 0921: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0924: ishl
      // 0925: ior
      // 0926: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0929: sipush 27967
      // 092c: ldc2_w 5085691986038211529
      // 092f: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0932: iushr
      // 0933: ixor
      // 0934: ldc2_w 4579825945187563
      // 0937: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093c: iload 15
      // 093e: ifeq 09d1
      // 0941: sipush 19780
      // 0944: ldc2_w 4117661197476484530
      // 0947: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 094a: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 094d: sipush 28863
      // 0950: ldc2_w 6123169917379141245
      // 0953: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0956: iand
      // 0957: i2l
      // 0958: lsub
      // 0959: l2i
      // 095a: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 095d: sipush 6616
      // 0960: ldc2_w 9091927632676108037
      // 0963: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0966: iushr
      // 0967: sipush 28863
      // 096a: ldc2_w 6123169917379141245
      // 096d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0970: iand
      // 0971: sipush 28863
      // 0974: ldc2_w 6123169917379141245
      // 0977: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 097a: iand
      // 097b: ixor
      // 097c: sipush 6616
      // 097f: ldc2_w 9091927632676108037
      // 0982: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0985: ishl
      // 0986: sipush 8924
      // 0989: ldc2_w 1897593397903505979
      // 098c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 098f: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0992: sipush 6616
      // 0995: ldc2_w 9091927632676108037
      // 0998: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 099b: iushr
      // 099c: sipush 28863
      // 099f: ldc2_w 6123169917379141245
      // 09a2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09a5: iand
      // 09a6: i2l
      // 09a7: lsub
      // 09a8: l2i
      // 09a9: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09ac: sipush 28863
      // 09af: ldc2_w 6123169917379141245
      // 09b2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09b5: iand
      // 09b6: sipush 28863
      // 09b9: ldc2_w 6123169917379141245
      // 09bc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09bf: iand
      // 09c0: ixor
      // 09c1: ior
      // 09c2: ldc2_w 4579825945187563
      // 09c5: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09ca: goto 0a6e
      // 09cd: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09d0: athrow
      // 09d1: sipush 1400
      // 09d4: ldc2_w 2310114110033767330
      // 09d7: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09da: sipush 7041
      // 09dd: ldc2_w 4348790617093682503
      // 09e0: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09e3: iushr
      // 09e4: sipush 9326
      // 09e7: ldc2_w 6566259137312787099
      // 09ea: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09ed: sipush 16024
      // 09f0: ldc2_w 1809850438240866369
      // 09f3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 09f6: ishl
      // 09f7: ior
      // 09f8: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09fb: ixor
      // 09fc: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09ff: sipush 28863
      // 0a02: ldc2_w 6123169917379141245
      // 0a05: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a08: iand
      // 0a09: isub
      // 0a0a: sipush 17875
      // 0a0d: ldc2_w 8636374950141881128
      // 0a10: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a13: ishl
      // 0a14: sipush 9326
      // 0a17: ldc2_w 6566259137312787099
      // 0a1a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a1d: sipush 7041
      // 0a20: ldc2_w 4348790617093682503
      // 0a23: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a26: iushr
      // 0a27: sipush 9326
      // 0a2a: ldc2_w 6566259137312787099
      // 0a2d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a30: sipush 16024
      // 0a33: ldc2_w 1809850438240866369
      // 0a36: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a39: ishl
      // 0a3a: ior
      // 0a3b: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a3e: ixor
      // 0a3f: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a42: sipush 28863
      // 0a45: ldc2_w 6123169917379141245
      // 0a48: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a4b: iand
      // 0a4c: isub
      // 0a4d: sipush 2872
      // 0a50: ldc2_w 2986123254709626319
      // 0a53: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a56: iushr
      // 0a57: ior
      // 0a58: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a5b: sipush 27967
      // 0a5e: ldc2_w 5085691986038211529
      // 0a61: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a64: ishl
      // 0a65: ixor
      // 0a66: ldc2_w 4579825945187563
      // 0a69: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6e: iload 15
      // 0a70: ifeq 0aed
      // 0a73: sipush 19187
      // 0a76: ldc2_w 5407057772608873524
      // 0a79: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a7c: sipush 6616
      // 0a7f: ldc2_w 9091927632676108037
      // 0a82: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a85: iushr
      // 0a86: sipush 28863
      // 0a89: ldc2_w 6123169917379141245
      // 0a8c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a8f: iand
      // 0a90: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a93: sipush 6616
      // 0a96: ldc2_w 9091927632676108037
      // 0a99: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0a9c: iushr
      // 0a9d: sipush 28863
      // 0aa0: ldc2_w 6123169917379141245
      // 0aa3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0aa6: iand
      // 0aa7: ixor
      // 0aa8: sipush 6616
      // 0aab: ldc2_w 9091927632676108037
      // 0aae: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ab1: ishl
      // 0ab2: sipush 9693
      // 0ab5: ldc2_w 4478965293889456930
      // 0ab8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0abb: sipush 28863
      // 0abe: ldc2_w 6123169917379141245
      // 0ac1: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ac4: iand
      // 0ac5: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ac8: sipush 28863
      // 0acb: ldc2_w 6123169917379141245
      // 0ace: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ad1: iand
      // 0ad2: isub
      // 0ad3: sipush 28863
      // 0ad6: ldc2_w 6123169917379141245
      // 0ad9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0adc: iand
      // 0add: ior
      // 0ade: ldc2_w 4579825945187563
      // 0ae1: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae6: goto 0aee
      // 0ae9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0aec: athrow
      // 0aed: fconst_0
      // 0aee: ldc2_w 3209121314007533
      // 0af1: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af6: aload 0
      // 0af7: aload 2
      // 0af8: aload 21
      // 0afa: ldc2_w 3287144669843654
      // 0afd: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b02: dconst_0
      // 0b03: dconst_0
      // 0b04: dconst_0
      // 0b05: aload 6
      // 0b07: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0b0a: dconst_0
      // 0b0b: sipush 6732
      // 0b0e: ldc2_w 495965814747071151
      // 0b11: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0b14: ldc2_w 4687716747752816
      // 0b17: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1c: dconst_0
      // 0b1d: aload 6
      // 0b1f: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0b22: aload 2
      // 0b23: ldc2_w 4223363285903426
      // 0b26: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2b: aload 2
      // 0b2c: ldc2_w 2937628904117126
      // 0b2f: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b34: aload 2
      // 0b35: sipush 3948
      // 0b38: ldc2_w 4141190275834255277
      // 0b3b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0b3e: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b41: sipush 6616
      // 0b44: ldc2_w 9091927632676108037
      // 0b47: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b4a: iushr
      // 0b4b: sipush 28863
      // 0b4e: ldc2_w 6123169917379141245
      // 0b51: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b54: iand
      // 0b55: i2l
      // 0b56: lsub
      // 0b57: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b5a: sipush 28863
      // 0b5d: ldc2_w 6123169917379141245
      // 0b60: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b63: iand
      // 0b64: i2l
      // 0b65: lsub
      // 0b66: l2i
      // 0b67: sipush 28863
      // 0b6a: ldc2_w 6123169917379141245
      // 0b6d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b70: iand
      // 0b71: sipush 6616
      // 0b74: ldc2_w 9091927632676108037
      // 0b77: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b7a: ishl
      // 0b7b: sipush 28020
      // 0b7e: ldc2_w 2513482057528604052
      // 0b81: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0b84: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b87: sipush 6616
      // 0b8a: ldc2_w 9091927632676108037
      // 0b8d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b90: iushr
      // 0b91: sipush 28863
      // 0b94: ldc2_w 6123169917379141245
      // 0b97: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0b9a: iand
      // 0b9b: i2l
      // 0b9c: lsub
      // 0b9d: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ba0: sipush 28863
      // 0ba3: ldc2_w 6123169917379141245
      // 0ba6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ba9: iand
      // 0baa: i2l
      // 0bab: ladd
      // 0bac: l2i
      // 0bad: sipush 28863
      // 0bb0: ldc2_w 6123169917379141245
      // 0bb3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0bb6: iand
      // 0bb7: ior
      // 0bb8: ldc2_w 4579825945187563
      // 0bbb: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc0: iload 15
      // 0bc2: ifeq 0c07
      // 0bc5: sipush 11270
      // 0bc8: ldc2_w 7525036536829707000
      // 0bcb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0bce: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bd1: sipush 28863
      // 0bd4: ldc2_w 6123169917379141245
      // 0bd7: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0bda: iand
      // 0bdb: isub
      // 0bdc: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bdf: sipush 6616
      // 0be2: ldc2_w 9091927632676108037
      // 0be5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0be8: iushr
      // 0be9: sipush 28863
      // 0bec: ldc2_w 6123169917379141245
      // 0bef: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0bf2: iand
      // 0bf3: iadd
      // 0bf4: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bf7: ixor
      // 0bf8: ldc2_w 4579825945187563
      // 0bfb: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c00: goto 0c6a
      // 0c03: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c06: athrow
      // 0c07: sipush 1073
      // 0c0a: ldc2_w 5052467569262009549
      // 0c0d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0c10: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c13: sipush 28863
      // 0c16: ldc2_w 6123169917379141245
      // 0c19: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c1c: iand
      // 0c1d: i2l
      // 0c1e: lsub
      // 0c1f: l2i
      // 0c20: sipush 28863
      // 0c23: ldc2_w 6123169917379141245
      // 0c26: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c29: iand
      // 0c2a: sipush 6616
      // 0c2d: ldc2_w 9091927632676108037
      // 0c30: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c33: ishl
      // 0c34: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c37: sipush 6616
      // 0c3a: ldc2_w 9091927632676108037
      // 0c3d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c40: iushr
      // 0c41: sipush 28863
      // 0c44: ldc2_w 6123169917379141245
      // 0c47: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c4a: iand
      // 0c4b: i2l
      // 0c4c: sipush 4348
      // 0c4f: ldc2_w 6360299555893905417
      // 0c52: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0c55: lsub
      // 0c56: l2i
      // 0c57: sipush 28863
      // 0c5a: ldc2_w 6123169917379141245
      // 0c5d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c60: iand
      // 0c61: ior
      // 0c62: ldc2_w 4579825945187563
      // 0c65: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6a: iload 15
      // 0c6c: ifeq 0cbf
      // 0c6f: sipush 1910
      // 0c72: ldc2_w 7270008365293644210
      // 0c75: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c78: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c7b: ixor
      // 0c7c: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c7f: sipush 18969
      // 0c82: ldc2_w 3988185187890160877
      // 0c85: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c88: iand
      // 0c89: iushr
      // 0c8a: sipush 2404
      // 0c8d: ldc2_w 6054847495127738294
      // 0c90: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0c93: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c96: ixor
      // 0c97: sipush 15655
      // 0c9a: ldc2_w 4069266953304576964
      // 0c9d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ca0: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ca3: sipush 18969
      // 0ca6: ldc2_w 3988185187890160877
      // 0ca9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0cac: iand
      // 0cad: isub
      // 0cae: ishl
      // 0caf: ior
      // 0cb0: ldc2_w 4579825945187563
      // 0cb3: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb8: goto 0cc0
      // 0cbb: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0cbe: athrow
      // 0cbf: fconst_0
      // 0cc0: ldc2_w 3209121314007533
      // 0cc3: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc8: aload 0
      // 0cc9: aload 2
      // 0cca: aload 20
      // 0ccc: ldc2_w 3287144669843654
      // 0ccf: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd4: dconst_0
      // 0cd5: dconst_0
      // 0cd6: dconst_0
      // 0cd7: aload 6
      // 0cd9: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0cdc: dconst_0
      // 0cdd: sipush 4445
      // 0ce0: ldc2_w 7758800785076193716
      // 0ce3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0ce6: ldc2_w 4687716747752816
      // 0ce9: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cee: dconst_0
      // 0cef: aload 6
      // 0cf1: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0cf4: aload 2
      // 0cf5: ldc2_w 4223363285903426
      // 0cf8: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cfd: aload 2
      // 0cfe: ldc2_w 2937628904117126
      // 0d01: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d06: aload 2
      // 0d07: sipush 22591
      // 0d0a: ldc2_w 2127277546722719449
      // 0d0d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d10: sipush 27967
      // 0d13: ldc2_w 5085691986038211529
      // 0d16: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d19: sipush 17875
      // 0d1c: ldc2_w 8636374950141881128
      // 0d1f: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d22: iand
      // 0d23: iushr
      // 0d24: sipush 8721
      // 0d27: ldc2_w 5474808531163188443
      // 0d2a: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d2d: sipush 15655
      // 0d30: ldc2_w 4069266953304576964
      // 0d33: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d36: sipush 27967
      // 0d39: ldc2_w 5085691986038211529
      // 0d3c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d3f: sipush 17875
      // 0d42: ldc2_w 8636374950141881128
      // 0d45: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d48: iand
      // 0d49: isub
      // 0d4a: ishl
      // 0d4b: ior
      // 0d4c: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d4f: ixor
      // 0d50: ldc2_w 4579825945187563
      // 0d53: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d58: iload 15
      // 0d5a: ifeq 0dd7
      // 0d5d: sipush 24973
      // 0d60: ldc2_w 1411041212459405157
      // 0d63: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d66: sipush 6616
      // 0d69: ldc2_w 9091927632676108037
      // 0d6c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d6f: iushr
      // 0d70: sipush 28863
      // 0d73: ldc2_w 6123169917379141245
      // 0d76: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d79: iand
      // 0d7a: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d7d: sipush 6616
      // 0d80: ldc2_w 9091927632676108037
      // 0d83: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d86: iushr
      // 0d87: sipush 28863
      // 0d8a: ldc2_w 6123169917379141245
      // 0d8d: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d90: iand
      // 0d91: ixor
      // 0d92: sipush 6616
      // 0d95: ldc2_w 9091927632676108037
      // 0d98: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0d9b: ishl
      // 0d9c: sipush 16051
      // 0d9f: ldc2_w 8768175314699063405
      // 0da2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0da5: sipush 28863
      // 0da8: ldc2_w 6123169917379141245
      // 0dab: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0dae: iand
      // 0daf: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0db2: sipush 28863
      // 0db5: ldc2_w 6123169917379141245
      // 0db8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0dbb: iand
      // 0dbc: isub
      // 0dbd: sipush 28863
      // 0dc0: ldc2_w 6123169917379141245
      // 0dc3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0dc6: iand
      // 0dc7: ior
      // 0dc8: ldc2_w 4579825945187563
      // 0dcb: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd0: goto 0e58
      // 0dd3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0dd6: athrow
      // 0dd7: sipush 8168
      // 0dda: ldc2_w 2010090019783586050
      // 0ddd: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0de0: sipush 6616
      // 0de3: ldc2_w 9091927632676108037
      // 0de6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0de9: iushr
      // 0dea: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ded: sipush 28863
      // 0df0: ldc2_w 6123169917379141245
      // 0df3: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0df6: iand
      // 0df7: ixor
      // 0df8: sipush 28863
      // 0dfb: ldc2_w 6123169917379141245
      // 0dfe: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e01: iand
      // 0e02: bipush -1
      // 0e03: ixor
      // 0e04: bipush 1
      // 0e05: iadd
      // 0e06: sipush 28863
      // 0e09: ldc2_w 6123169917379141245
      // 0e0c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e0f: iand
      // 0e10: sipush 6616
      // 0e13: ldc2_w 9091927632676108037
      // 0e16: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e19: ishl
      // 0e1a: sipush 21426
      // 0e1d: ldc2_w 2120312773000691018
      // 0e20: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e23: sipush 28863
      // 0e26: ldc2_w 6123169917379141245
      // 0e29: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e2c: iand
      // 0e2d: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e30: sipush 6616
      // 0e33: ldc2_w 9091927632676108037
      // 0e36: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e39: iushr
      // 0e3a: sipush 28863
      // 0e3d: ldc2_w 6123169917379141245
      // 0e40: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e43: iand
      // 0e44: ixor
      // 0e45: sipush 28863
      // 0e48: ldc2_w 6123169917379141245
      // 0e4b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0e4e: iand
      // 0e4f: ior
      // 0e50: ldc2_w 4579825945187563
      // 0e53: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e58: fconst_0
      // 0e59: ldc2_w 3209121314007533
      // 0e5c: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e61: aload 0
      // 0e62: aload 2
      // 0e63: aload 19
      // 0e65: ldc2_w 3287144669843654
      // 0e68: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6d: dconst_0
      // 0e6e: dconst_0
      // 0e6f: dconst_0
      // 0e70: aload 6
      // 0e72: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0e75: dconst_0
      // 0e76: sipush 13003
      // 0e79: ldc2_w 2691447751220537895
      // 0e7c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 0e7f: ldc2_w 4687716747752816
      // 0e82: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e87: dconst_0
      // 0e88: aload 6
      // 0e8a: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 0e8d: aload 2
      // 0e8e: ldc2_w 4223363285903426
      // 0e91: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e96: aload 2
      // 0e97: ldc2_w 2937628904117126
      // 0e9a: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9f: aload 2
      // 0ea0: sipush 17096
      // 0ea3: ldc2_w 5533932454250277940
      // 0ea6: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ea9: sipush 6616
      // 0eac: ldc2_w 9091927632676108037
      // 0eaf: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0eb2: iushr
      // 0eb3: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0eb6: sipush 28863
      // 0eb9: ldc2_w 6123169917379141245
      // 0ebc: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ebf: iand
      // 0ec0: ixor
      // 0ec1: sipush 28863
      // 0ec4: ldc2_w 6123169917379141245
      // 0ec7: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0eca: iand
      // 0ecb: bipush -1
      // 0ecc: ixor
      // 0ecd: bipush 1
      // 0ece: iadd
      // 0ecf: sipush 28863
      // 0ed2: ldc2_w 6123169917379141245
      // 0ed5: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ed8: iand
      // 0ed9: sipush 6616
      // 0edc: ldc2_w 9091927632676108037
      // 0edf: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ee2: ishl
      // 0ee3: sipush 8026
      // 0ee6: ldc2_w 8149732724702097815
      // 0ee9: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0eec: sipush 28863
      // 0eef: ldc2_w 6123169917379141245
      // 0ef2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0ef5: iand
      // 0ef6: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ef9: sipush 6616
      // 0efc: ldc2_w 9091927632676108037
      // 0eff: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f02: iushr
      // 0f03: sipush 28863
      // 0f06: ldc2_w 6123169917379141245
      // 0f09: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f0c: iand
      // 0f0d: ixor
      // 0f0e: sipush 28863
      // 0f11: ldc2_w 6123169917379141245
      // 0f14: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f17: iand
      // 0f18: ior
      // 0f19: ldc2_w 4579825945187563
      // 0f1c: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f21: iload 15
      // 0f23: ifeq 0f72
      // 0f26: sipush 26368
      // 0f29: ldc2_w 1122395701664074225
      // 0f2c: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f2f: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f32: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f35: bipush 1
      // 0f36: ishl
      // 0f37: ixor
      // 0f38: ixor
      // 0f39: bipush 3
      // 0f3a: iushr
      // 0f3b: sipush 20871
      // 0f3e: ldc2_w 9117258853795102556
      // 0f41: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f44: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f47: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f4a: bipush 1
      // 0f4b: ishl
      // 0f4c: ixor
      // 0f4d: ixor
      // 0f4e: sipush 21000
      // 0f51: ldc2_w 110128110392245446
      // 0f54: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f57: ishl
      // 0f58: ior
      // 0f59: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f5c: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f5f: bipush 1
      // 0f60: iushr
      // 0f61: ixor
      // 0f62: ixor
      // 0f63: ldc2_w 4579825945187563
      // 0f66: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6b: goto 0fe5
      // 0f6e: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f71: athrow
      // 0f72: sipush 1604
      // 0f75: ldc2_w 7908202140800198841
      // 0f78: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f7b: sipush 6616
      // 0f7e: ldc2_w 9091927632676108037
      // 0f81: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f84: iushr
      // 0f85: sipush 28863
      // 0f88: ldc2_w 6123169917379141245
      // 0f8b: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f8e: iand
      // 0f8f: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f92: sipush 6616
      // 0f95: ldc2_w 9091927632676108037
      // 0f98: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0f9b: iushr
      // 0f9c: sipush 28863
      // 0f9f: ldc2_w 6123169917379141245
      // 0fa2: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fa5: iand
      // 0fa6: ixor
      // 0fa7: sipush 6616
      // 0faa: ldc2_w 9091927632676108037
      // 0fad: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fb0: ishl
      // 0fb1: sipush 8301
      // 0fb4: ldc2_w 8855978387132485306
      // 0fb7: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fba: sipush 28863
      // 0fbd: ldc2_w 6123169917379141245
      // 0fc0: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fc3: iand
      // 0fc4: getstatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0fc7: sipush 28863
      // 0fca: ldc2_w 6123169917379141245
      // 0fcd: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fd0: iand
      // 0fd1: isub
      // 0fd2: sipush 28863
      // 0fd5: ldc2_w 6123169917379141245
      // 0fd8: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.b (IJ)I
      // 0fdb: iand
      // 0fdc: ior
      // 0fdd: ldc2_w 4579825945187563
      // 0fe0: invokedynamic y (IJ)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe5: fconst_0
      // 0fe6: ldc2_w 3209121314007533
      // 0fe9: invokedynamic Ù (Ljava/lang/Object;FFFJ)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fee: aload 0
      // 0fef: aload 2
      // 0ff0: aload 18
      // 0ff2: ldc2_w 3287144669843654
      // 0ff5: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffa: dconst_0
      // 0ffb: dconst_0
      // 0ffc: dconst_0
      // 0ffd: aload 6
      // 0fff: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 1002: dconst_0
      // 1003: sipush 23435
      // 1006: ldc2_w 6094394738223465291
      // 1009: invokestatic me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.c (IJ)J
      // 100c: ldc2_w 4687716747752816
      // 100f: invokedynamic y (JJ)D bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1014: dconst_0
      // 1015: aload 6
      // 1017: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (DDDLjava/awt/Color;)V
      // 101a: aload 2
      // 101b: ldc2_w 4223363285903426
      // 101e: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1023: aload 2
      // 1024: ldc2_w 4223363285903426
      // 1027: invokedynamic Ù (Ljava/lang/Object;J)V bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102c: goto 0030
      // 102f: aload 0
      // 1030: getfield me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.m$$0cQZzd4pwn6bU5W6nXDGrXtigyGUUFvOpyowI4nsnPofLjvHxdAG4z5NkpLBIJE7B7ujWbCkaiwC5yhGL6bLmL8OJFJviqcRh Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1033: ldc2_w 4721337199805791
      // 1036: invokedynamic Ù (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103b: checkcast java/lang/Float
      // 103e: ldc2_w 3469118100664763
      // 1041: invokedynamic Ù (Ljava/lang/Object;J)F bsm=me/mioclient/m$$VCFc7or4hzhCbIrUinHRUO1YvSSfJcqfKSFDhv5mAWrG8T01ivd8Xmorv32VbhvJoN2iILOnK4qtEaT4ck8ae37czNyvcBxM3.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1046: invokestatic me/mioclient/m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI (F)V
      // 1049: return
   }

   public static String m$$5P5JzrimcR2s672DbR2stzTuUpa8t2rNWtH50ENXF1d22n9bnlQegKaBbxxB0vmkct2zrVsXrzTi7x1512WcKSYDhrLoik88G(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{6, 23, 27, -120, -42, 68, -28, -55, 82, 80, 83, -94, 102};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
