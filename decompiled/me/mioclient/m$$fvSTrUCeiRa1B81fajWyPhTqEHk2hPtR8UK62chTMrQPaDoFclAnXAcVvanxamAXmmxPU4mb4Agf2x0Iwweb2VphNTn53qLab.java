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
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public class m$$fvSTrUCeiRa1B81fajWyPhTqEHk2hPtR8UK62chTMrQPaDoFclAnXAcVvanxamAXmmxPU4mb4Agf2x0Iwweb2VphNTn53qLab {
   public static SecretKey m$$y1NeDwBNVf6QMfsBUh5os8X6rTXj6uOk2CUNcGLesVvEhrbZtj1y5vxYwO6JUfFdFNhlJsIZBiJyfnczBOWg37TCW5flHeoc8;
   public static IvParameterSpec m$$KCeGPpjFlC93pv5PC4KDMyL1sLbVnDLhdwHnYurFxdOM8DFVoPzclPP1PGJszh6wAsLUkaOEmgBEtT7y6U1WzwTVbLye0Hok6;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String a;
   public static final Object[] b = new Object[5];
   public static final String[] c = new String[5];

   public static void reset(int var0) {
      m$$y1NeDwBNVf6QMfsBUh5os8X6rTXj6uOk2CUNcGLesVvEhrbZtj1y5vxYwO6JUfFdFNhlJsIZBiJyfnczBOWg37TCW5flHeoc8 = null;
      m$$KCeGPpjFlC93pv5PC4KDMyL1sLbVnDLhdwHnYurFxdOM8DFVoPzclPP1PGJszh6wAsLUkaOEmgBEtT7y6U1WzwTVbLye0Hok6 = null;
   }

   public static SecretKey m$$f9iVIkfOabdwbpyJge04k0RoTdMa4roc5QK7lak4KqIjmT6PwXchH6g0VOiylDzKSE3g92Zu0cNF0LfUkd0cURBh0y0o5k9IY(int var0) {
      return m$$y1NeDwBNVf6QMfsBUh5os8X6rTXj6uOk2CUNcGLesVvEhrbZtj1y5vxYwO6JUfFdFNhlJsIZBiJyfnczBOWg37TCW5flHeoc8;
   }

   public static IvParameterSpec m$$j3A5mKMg1OxtifmGsAf35AmPuEf417SNKQ83k4I8QWqXjzvBaV0uvvrnzijziEba53UTLXJ7QiVrhrq69xopLRdQEhy311cet(int var0) {
      return m$$KCeGPpjFlC93pv5PC4KDMyL1sLbVnDLhdwHnYurFxdOM8DFVoPzclPP1PGJszh6wAsLUkaOEmgBEtT7y6U1WzwTVbLye0Hok6;
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(byte[] var0, byte[] var1) {
      m$$y1NeDwBNVf6QMfsBUh5os8X6rTXj6uOk2CUNcGLesVvEhrbZtj1y5vxYwO6JUfFdFNhlJsIZBiJyfnczBOWg37TCW5flHeoc8 = new SecretKeySpec(var0, a);
      m$$KCeGPpjFlC93pv5PC4KDMyL1sLbVnDLhdwHnYurFxdOM8DFVoPzclPP1PGJszh6wAsLUkaOEmgBEtT7y6U1WzwTVbLye0Hok6 = new IvParameterSpec(var1);
   }

   public static boolean m$$M7989IQcy9IbmX4HRPcB5WUosnSuLVOYZRRbJOdho8QM1pULpMrj0VqghBaPi3Ya9no4rLF8q8v5jyoRr75cmyrFcfOglxDjG(int var0) {
      try {
         if (m$$y1NeDwBNVf6QMfsBUh5os8X6rTXj6uOk2CUNcGLesVvEhrbZtj1y5vxYwO6JUfFdFNhlJsIZBiJyfnczBOWg37TCW5flHeoc8 != null) {
            return true;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$E9t1v3sU0ZgqRcwpvzhPnQDPjIRDd5gz2tOsQsqtG8gvYyDlWxFcMmyOkMe9k6wOW3WryvTVwapRcAxleWSOtHtkBj5r1wimX<"9IbKLWABUuhpC4aTyCyq",1776306851>()
         .toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var26 = 40;
      char[] var10002 = var10003;
      int var13 = var10004;
      char[] var30;
      byte var34;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var30 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 40;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var34 = 35;
               break;
            case 1:
               var34 = 116;
               break;
            case 2:
               var34 = 101;
               break;
            case 3:
               var34 = 93;
               break;
            case 4:
               var34 = 116;
               break;
            case 5:
               var34 = 101;
               break;
            default:
               var34 = 56;
         }
      } else {
         var26 = 40;
         var13 = var10004;
         if (var10004 <= var8) {
            String var29 = new String(var10003).intern();
            byte var18 = -1;
            a = var29;
            long var12 = 4085156309589220711L;
            long var24 = 2354921999887020614L ^ var12;
            var18 = -1;
            long var11 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var11;
            long var10 = 428567938593548934L;
            long var25 = 1810035224111360186L ^ var10;
            var18 = -1;
            long var9 = var25;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Z">(
               var9, 285649771136815L
            );
            return;
         }

         var30 = var10003;
         var10005 = var8;
         char var35 = var10003[var8];
         var10007 = 40;
         var10006 = var35;
         switch (var8 % 7) {
            case 0:
               var34 = 35;
               break;
            case 1:
               var34 = 116;
               break;
            case 2:
               var34 = 101;
               break;
            case 3:
               var34 = 93;
               break;
            case 4:
               var34 = 116;
               break;
            case 5:
               var34 = 101;
               break;
            default:
               var34 = 56;
         }
      }

      while (true) {
         var30[var10005] = (char)(var10006 ^ var10007 ^ var34);
         var8++;
         if (var26 == 0) {
            var30 = var10002;
            var10005 = var26;
            char var37 = var10002[var26];
            var10007 = var26;
            var10006 = var37;
            switch (var8 % 7) {
               case 0:
                  var34 = 35;
                  break;
               case 1:
                  var34 = 116;
                  break;
               case 2:
                  var34 = 101;
                  break;
               case 3:
                  var34 = 93;
                  break;
               case 4:
                  var34 = 116;
                  break;
               case 5:
                  var34 = 101;
                  break;
               default:
                  var34 = 56;
            }
         } else {
            if (var13 <= var8) {
               String var28 = new String(var10002).intern();
               byte var15 = -1;
               a = var28;
               long var6 = 4085156309589220711L;
               long var22 = 2354921999887020614L ^ var6;
               var15 = -1;
               long var4 = var22;
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
               long var2 = 428567938593548934L;
               long var23 = 1810035224111360186L ^ var2;
               var15 = -1;
               long var0 = var23;
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Z">(
                  var0, 285649771136815L
               );
               return;
            }

            var30 = var10002;
            var10005 = var8;
            char var36 = var10002[var8];
            var10007 = var26;
            var10006 = var36;
            switch (var8 % 7) {
               case 0:
                  var34 = 35;
                  break;
               case 1:
                  var34 = 116;
                  break;
               case 2:
                  var34 = 101;
                  break;
               case 3:
                  var34 = 93;
                  break;
               case 4:
                  var34 = 116;
                  break;
               case 5:
                  var34 = 101;
                  break;
               default:
                  var34 = 56;
            }
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (c[var2] != null) {
         return var2;
      } else {
         Object var3 = b[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 42;
               case 2 -> 53;
               case 3 -> 25;
               case 4 -> 51;
               case 5 -> 33;
               case 6 -> 37;
               case 7 -> 47;
               case 8 -> 10;
               case 9 -> 28;
               case 10 -> 30;
               case 11 -> 15;
               case 12 -> 45;
               case 13 -> 55;
               case 14 -> 60;
               case 15 -> 1;
               case 16 -> 20;
               case 17 -> 23;
               case 18 -> 7;
               case 19 -> 50;
               case 20 -> 54;
               case 21 -> 9;
               case 22 -> 18;
               case 23 -> 40;
               case 24 -> 62;
               case 25 -> 43;
               case 26 -> 52;
               case 27 -> 46;
               case 28 -> 56;
               case 29 -> 29;
               case 30 -> 17;
               case 31 -> 44;
               case 32 -> 19;
               case 33 -> 61;
               case 34 -> 8;
               case 35 -> 41;
               case 36 -> 57;
               case 37 -> 11;
               case 38 -> 39;
               case 39 -> 31;
               case 40 -> 0;
               case 41 -> 35;
               case 42 -> 36;
               case 43 -> 13;
               case 44 -> 5;
               case 45 -> 24;
               case 46 -> 16;
               case 47 -> 32;
               case 48 -> 6;
               case 49 -> 63;
               case 50 -> 59;
               case 51 -> 2;
               case 52 -> 38;
               case 53 -> 34;
               case 54 -> 21;
               case 55 -> 48;
               case 56 -> 12;
               case 57 -> 14;
               case 58 -> 22;
               case 59 -> 49;
               case 60 -> 3;
               case 61 -> 26;
               case 62 -> 27;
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

            c[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      b[0] = "6vmf!z8\u007f*n&au~g/)D\u000ea-C/DoCvf\u001d{3{\u001al?g\u001ea\u0006Q\u0001c\u0013*\u0007G!BkA1^!&-Xuq.ChY\u00139\npo@sQ\u0000S4DpN#Y\u000eZ'l\tT\tf3=\u001f}2]2x\u001aZ:!!\u007f%A>+;z|d3'2C%";
      b[1] = long.class;
      c[1] = "java/lang/Long";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = "\b3'\u0014co\u0003<6[\u0002a\b72\u0001";
      b[4] = "\u0006n\\0&\u0003Vhg\u0002m\f\u0007\u007f_.\u001e\u001cv3-m\u001b\u001aEr\u0001a?\u0016}@!5&3w4\u001d\u001b%\u0001RJ\u0000\u0002\u001cER7\u0004c6 \f4Z\u0018'\u0012KN#0c\u0016Zl>\u000e<\u001dhLV;\u001d\u0016p2\u0015%l\u0016|u5\u001f\u001a\u0011}m6\u0017\u0000/\u000ei\u0003\u001b\u000e\u0000{|\u001dd>Fe\u000e\u0017'8\u0001L\u007f\u0001.e}\u000ev\u000e7?\f\u000bl\u0017 \\";
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = b[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(c[var2]);
            b[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = b[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = c[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               b[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     b[var2] = var11;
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
               var10 = b(233265284118437L);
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

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = b[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = c[var2];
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
               b[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(233265284118437L);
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
                     b[var2] = var17;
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
               var21 = b(233265284118437L);
            }
         }
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'z' && var6 != 'R' && var6 != 'b' && var6 != 'l') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 220) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'Z') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'z') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'R') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'b') {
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$fvSTrUCeiRa1B81fajWyPhTqEHk2hPtR8UK62chTMrQPaDoFclAnXAcVvanxamAXmmxPU4mb4Agf2x0Iwweb2VphNTn53qLab"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$E9t1v3sU0ZgqRcwpvzhPnQDPjIRDd5gz2tOsQsqtG8gvYyDlWxFcMmyOkMe9k6wOW3WryvTVwapRcAxleWSOtHtkBj5r1wimX(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{26, 43, -93, 75, -85, 83, -38, -101, -77, 72};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
