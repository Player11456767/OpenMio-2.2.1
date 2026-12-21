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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..iPNKZTHFRiuoHuQfRb9Nyx1jQgOnwjbtmN7RAvL70zi31TRPTL7rsVGH5aLja1Zyh7X9hYWEiE1ux3Qdb9KrXZBpsp8xMRVq8;
import me.mioclient.m..j96VuWbDZoY7xfIWSKO9FbWMtmVQKa7jPOdi88edIG2znzqLWjtbAU0TelrP7tR4TcCPl6OD5GT8q7SMICb9YEpStTr0AalMT;

public final class m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] d = new Object[8];
   public static final String[] e = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"AcKAGV3eNpIAZU6NAHPS",601943463>()
         .toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var44 = 13;
      char[] var10002 = var10003;
      int var25 = var10004;
      char[] var52;
      byte var60;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var52 = var10003;
         var10005 = var12;
         char var10008 = var10003[var12];
         var10007 = 13;
         var10006 = var10008;
         switch (var12 % 7) {
            case 0:
               var60 = 107;
               break;
            case 1:
               var60 = 33;
               break;
            case 2:
               var60 = 16;
               break;
            case 3:
               var60 = 96;
               break;
            case 4:
               var60 = 75;
               break;
            case 5:
               var60 = 23;
               break;
            default:
               var60 = 48;
         }
      } else {
         var44 = 13;
         var25 = var10004;
         if (var10004 <= var12) {
            String var49 = new String(var10003).intern();
            int var32 = -1;
            a = var49;
            long var15 = 4984271480679097998L;
            long[] var20 = new long[16];
            int var17 = 0;
            String var18;
            int var19 = (var18 = (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"CyEe5Sp1AEwEjaI8ci38",540899616>())
               .length();
            byte var16 = 0;

            label71:
            while (true) {
               var32 = var16;
               var16 += 8;
               byte[] var22 = var18.substring(var32, var16)
                  .getBytes(
                     (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"IiLw6QMyRdVBKGYAMIRd",10056291>()
                  );
               long[] var24 = var20;
               var32 = var17++;
               long var41 = (var22[0] & 255L) << 56
                  | (var22[1] & 255L) << 48
                  | (var22[2] & 255L) << 40
                  | (var22[3] & 255L) << 32
                  | (var22[4] & 255L) << 24
                  | (var22[5] & 255L) << 16
                  | (var22[6] & 255L) << 8
                  | var22[7] & 255L;
               byte var50 = -1;

               while (true) {
                  long var58 = var41 ^ var15;
                  switch (var50) {
                     case 0:
                        var24[var32] = var58;
                        if (var16 >= var19) {
                           b = var20;
                           c = new Integer[16];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              14292, 4864288134957230112L
                           );
                           long var14 = 2039585538113539303L;
                           long var43 = 590098286261667192L ^ var14;
                           byte var36 = -1;
                           long var13 = var43;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"µ">(
                              var13, 510215620876989L
                           );
                           return;
                        }
                        break;
                     default:
                        var24[var32] = var58;
                        if (var16 < var19) {
                           continue label71;
                        }

                        var19 = (var18 = (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"rG1PGftoMPSqPwu67Qic",1274709657>())
                           .length();
                        var16 = 0;
                  }

                  byte var35 = var16;
                  var16 += 8;
                  var22 = var18.substring(var35, var16)
                     .getBytes(
                        (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"bv0zbzdNqdiigHQOIwt3",215306353>()
                     );
                  var24 = var20;
                  var32 = var17++;
                  var41 = (var22[0] & 255L) << 56
                     | (var22[1] & 255L) << 48
                     | (var22[2] & 255L) << 40
                     | (var22[3] & 255L) << 32
                     | (var22[4] & 255L) << 24
                     | (var22[5] & 255L) << 16
                     | (var22[6] & 255L) << 8
                     | var22[7] & 255L;
                  var50 = 0;
               }
            }
         }

         var52 = var10003;
         var10005 = var12;
         char var61 = var10003[var12];
         var10007 = 13;
         var10006 = var61;
         switch (var12 % 7) {
            case 0:
               var60 = 107;
               break;
            case 1:
               var60 = 33;
               break;
            case 2:
               var60 = 16;
               break;
            case 3:
               var60 = 96;
               break;
            case 4:
               var60 = 75;
               break;
            case 5:
               var60 = 23;
               break;
            default:
               var60 = 48;
         }
      }

      while (true) {
         var52[var10005] = (char)(var10006 ^ var10007 ^ var60);
         var12++;
         if (var44 == 0) {
            var52 = var10002;
            var10005 = var44;
            char var63 = var10002[var44];
            var10007 = var44;
            var10006 = var63;
            switch (var12 % 7) {
               case 0:
                  var60 = 107;
                  break;
               case 1:
                  var60 = 33;
                  break;
               case 2:
                  var60 = 16;
                  break;
               case 3:
                  var60 = 96;
                  break;
               case 4:
                  var60 = 75;
                  break;
               case 5:
                  var60 = 23;
                  break;
               default:
                  var60 = 48;
            }
         } else {
            if (var25 <= var12) {
               String var46 = new String(var10002).intern();
               int var27 = -1;
               a = var46;
               long var4 = 4984271480679097998L;
               long[] var10 = new long[16];
               int var7 = 0;
               String var8;
               int var9 = (var8 = (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"CyEe5Sp1AEwEjaI8ci38",540899616>())
                  .length();
               byte var6 = 0;

               label37:
               while (true) {
                  var27 = var6;
                  var6 += 8;
                  byte[] var11 = var8.substring(var27, var6)
                     .getBytes(
                        (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"IiLw6QMyRdVBKGYAMIRd",10056291>()
                     );
                  long[] var10000 = var10;
                  var27 = var7++;
                  long var38 = (var11[0] & 255L) << 56
                     | (var11[1] & 255L) << 48
                     | (var11[2] & 255L) << 40
                     | (var11[3] & 255L) << 32
                     | (var11[4] & 255L) << 24
                     | (var11[5] & 255L) << 16
                     | (var11[6] & 255L) << 8
                     | var11[7] & 255L;
                  byte var47 = -1;

                  while (true) {
                     long var56 = var38 ^ var4;
                     switch (var47) {
                        case 0:
                           var10000[var27] = var56;
                           if (var6 >= var9) {
                              b = var10;
                              c = new Integer[16];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 14292, 4864288134957230112L
                              );
                              long var2 = 2039585538113539303L;
                              long var40 = 590098286261667192L ^ var2;
                              byte var31 = -1;
                              long var0 = var40;
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"µ">(
                                 var0, 510215620876989L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var27] = var56;
                           if (var6 < var9) {
                              continue label37;
                           }

                           var9 = (var8 = (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"rG1PGftoMPSqPwu67Qic",1274709657>())
                              .length();
                           var6 = 0;
                     }

                     byte var30 = var6;
                     var6 += 8;
                     var11 = var8.substring(var30, var6)
                        .getBytes(
                           (String).m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW<"bv0zbzdNqdiigHQOIwt3",215306353>()
                        );
                     var10000 = var10;
                     var27 = var7++;
                     var38 = (var11[0] & 255L) << 56
                        | (var11[1] & 255L) << 48
                        | (var11[2] & 255L) << 40
                        | (var11[3] & 255L) << 32
                        | (var11[4] & 255L) << 24
                        | (var11[5] & 255L) << 16
                        | (var11[6] & 255L) << 8
                        | var11[7] & 255L;
                     var47 = 0;
                  }
               }
            }

            var52 = var10002;
            var10005 = var12;
            char var62 = var10002[var12];
            var10007 = var44;
            var10006 = var62;
            switch (var12 % 7) {
               case 0:
                  var60 = 107;
                  break;
               case 1:
                  var60 = 33;
                  break;
               case 2:
                  var60 = 16;
                  break;
               case 3:
                  var60 = 96;
                  break;
               case 4:
                  var60 = 75;
                  break;
               case 5:
                  var60 = 23;
                  break;
               default:
                  var60 = 48;
            }
         }
      }
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(e[var2]);
            d[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     d[var2] = var11;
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
               var10 = b(370913772174827L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = b(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = a(var21, var8, var13, var11, var12);
            if (var24 != null) {
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(370913772174827L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = b(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     d[var2] = var17;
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
               var21 = b(370913772174827L);
            }
         }
      }
   }

   public static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 162 && var6 != 208 && var6 != 223 && var6 != 213) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 201) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 181) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 162) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 208) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 223) {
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

   public static void a() {
      d[0] = "o?TtVwa6\u0013|Ql,7^=^IW(\u0014QXI6\nOtjvj2#~HjG(?CvnJc>UVO2\b\bLV+t\u0011LcYN1\u0010*+}}6\tJCw^m\rI\\TTW\u0013\u001e~~YP/\n/hpk\u0014\u000bjmWch\u0018mRLgb\u0002h\u000bijn\u000bQR";
      d[1] = long.class;
      e[1] = "java/lang/Long";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "|V,s\u001fmwY=<rmwD)";
      d[4] = "TzD;oU_uUt\u0012MLr\\=";
      d[5] = "\u0012/|5fT\u0019 mz\u0007Z\u0012+i ";
      d[6] = "#AHj1\u001dwWUcO\u000b~]p;*\b\u0019\u001c\u000fk2\u0003)\u0019Y)se#AHj1\u001dwWUcO";
      d[7] = "\u0004}=weS\u001argLJ\u001d\u0011<ttfn\u0001M8\u0006%k\u0007~y*)O\u000bFK\n}V.L?6SU\u001ciA+JlXi</+F=7?qPW\u000fpE\bx\u0013\u000bag\u0015FL\u0000SG}sm\u000bK9>m\u001c\u000bG~\u001eWj\fFf\u001d_p25b(S~\u001d@w6,N[^\u0005u~A\f=d=.]\u000b\f<>{\u0013\u0004j45(\\`";
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24571;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (e[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 13;
               case 2 -> 42;
               case 3 -> 28;
               case 4 -> 60;
               case 5 -> 59;
               case 6 -> 47;
               case 7 -> 57;
               case 8 -> 44;
               case 9 -> 16;
               case 10 -> 3;
               case 11 -> 10;
               case 12 -> 56;
               case 13 -> 18;
               case 14 -> 7;
               case 15 -> 24;
               case 16 -> 8;
               case 17 -> 41;
               case 18 -> 35;
               case 19 -> 61;
               case 20 -> 51;
               case 21 -> 27;
               case 22 -> 1;
               case 23 -> 0;
               case 24 -> 9;
               case 25 -> 49;
               case 26 -> 30;
               case 27 -> 58;
               case 28 -> 4;
               case 29 -> 52;
               case 30 -> 26;
               case 31 -> 43;
               case 32 -> 21;
               case 33 -> 14;
               case 34 -> 46;
               case 35 -> 20;
               case 36 -> 50;
               case 37 -> 6;
               case 38 -> 37;
               case 39 -> 55;
               case 40 -> 23;
               case 41 -> 32;
               case 42 -> 45;
               case 43 -> 39;
               case 44 -> 34;
               case 45 -> 2;
               case 46 -> 5;
               case 47 -> 29;
               case 48 -> 63;
               case 49 -> 19;
               case 50 -> 54;
               case 51 -> 22;
               case 52 -> 25;
               case 53 -> 17;
               case 54 -> 38;
               case 55 -> 15;
               case 56 -> 31;
               case 57 -> 62;
               case 58 -> 53;
               case 59 -> 12;
               case 60 -> 33;
               case 61 -> 40;
               case 62 -> 48;
               default -> 36;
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

            e[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static String m$$wiGA7Mg3ju2KdFmgJpfnjwxxnXPGFj0soNmyXlu2ilJgC0b9UYaU1eRh0bmxq2YQEnPoabxrbbBkt660qt3avDNcp1dhcaHJW(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{39, 123, 69, -48, 98, -87, -17, 114, -119, -51, -29, -38, -58, -45, 95, 29};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 16];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public static j96VuWbDZoY7xfIWSKO9FbWMtmVQKa7jPOdi88edIG2znzqLWjtbAU0TelrP7tR4TcCPl6OD5GT8q7SMICb9YEpStTr0AalMT m$$A4yzS1sQNtxpcCuVzWjiVL9lseb7TEUOD0uLL4FODok7ScI7SvLw9rdkyvaAWwngyh4MaWG2AAry70XA5Uim9Nw7oSxoTScxT(
      int var0
   ) {
      return new iPNKZTHFRiuoHuQfRb9Nyx1jQgOnwjbtmN7RAvL70zi31TRPTL7rsVGH5aLja1Zyh7X9hYWEiE1ux3Qdb9KrXZBpsp8xMRVq8();
   }

   public static j96VuWbDZoY7xfIWSKO9FbWMtmVQKa7jPOdi88edIG2znzqLWjtbAU0TelrP7tR4TcCPl6OD5GT8q7SMICb9YEpStTr0AalMT m$$f8T8GWPhDPDMtx3fBplF4NTRqxg1etjT16xWIEBogaj1W2wsOrFfWayMboHAsqwbMwmiYmU6YhH8DfTShcB8rmiKFh9ZZB5NK(
      int var0
   ) {
      return m$$A4yzS1sQNtxpcCuVzWjiVL9lseb7TEUOD0uLL4FODok7ScI7SvLw9rdkyvaAWwngyh4MaWG2AAry70XA5Uim9Nw7oSxoTScxT(var0);
   }
}
