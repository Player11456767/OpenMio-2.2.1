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
import me.mioclient.m..QZtU0nNpl8JckyjwA5ov1wIDiSG3TymoGCS0AJW2CHVupaLR168LfTExjlntUyp9jdkCQH40Bt1HUOQFL5hQiCPF6AfaRWezm;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record m$$fmUFzYjXgYjSLqb178KQEWFsBcutUZkEqw25EWUtJlRbxKGvotTGdolHvQd5kYldlTty6dg97V2bLHtPHaTfqZMeffdeFboqd() {
   public final BlockPos m$$Bdq8k7BcL83d6knSmu9X1vZzsrufESLVEcKKpyh3zVR6L5meqmCkUflB8aJZxdoaaH1RElrEz5KWGQjsFJmzAJGx82NwqLasR;
   public final Direction m$$yjtzfTINyEb4d8nnYSa4oUQJjbpAIFNd5vdIOVooJxXV8bJoDGqAMWcJLQTEy9niZB2GddfzsTR8T7tcbs9gyANfZFik8omq4;
   public final QZtU0nNpl8JckyjwA5ov1wIDiSG3TymoGCS0AJW2CHVupaLR168LfTExjlntUyp9jdkCQH40Bt1HUOQFL5hQiCPF6AfaRWezm m$$lNK0k5aao43A5a8MlHaExPm8HEm9iQ0BRJf7BGRnfOyCdRt513bB9CNFuw59S0WlObBpNlJgsaEH5bv0KVuihVu4LU49usU78;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] a;
   public static final Integer[] b;
   public static final long[] c;
   public static final Long[] d;
   public static final Object[] e = new Object[8];
   public static final String[] f = new String[8];

   public static String m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])m$$c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-54, -82, 13, -112, -69, -31, 115, 67, -116, 84, 71, -111, -75, -115, 32, 34};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 16];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public m$$fmUFzYjXgYjSLqb178KQEWFsBcutUZkEqw25EWUtJlRbxKGvotTGdolHvQd5kYldlTty6dg97V2bLHtPHaTfqZMeffdeFboqd(
      BlockPos var1, Direction var2, QZtU0nNpl8JckyjwA5ov1wIDiSG3TymoGCS0AJW2CHVupaLR168LfTExjlntUyp9jdkCQH40Bt1HUOQFL5hQiCPF6AfaRWezm var3
   ) {
      this.m$$Bdq8k7BcL83d6knSmu9X1vZzsrufESLVEcKKpyh3zVR6L5meqmCkUflB8aJZxdoaaH1RElrEz5KWGQjsFJmzAJGx82NwqLasR = var1;
      this.m$$yjtzfTINyEb4d8nnYSa4oUQJjbpAIFNd5vdIOVooJxXV8bJoDGqAMWcJLQTEy9niZB2GddfzsTR8T7tcbs9gyANfZFik8omq4 = var2;
      this.m$$lNK0k5aao43A5a8MlHaExPm8HEm9iQ0BRJf7BGRnfOyCdRt513bB9CNFuw59S0WlObBpNlJgsaEH5bv0KVuihVu4LU49usU78 = var3;
   }

   static {
      a();
      long var8 = 4375252005435677435L;
      long[] var14 = new long[13];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"98b36J92kP6ke0udysqs",1100400731>())
         .length();
      byte var10 = 0;

      label29:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"ljE8aYVcB1WSOKKjYFT9",226389073>()
            );
         long[] var10000 = var14;
         var10001 = var11++;
         long var10002 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var24 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var24;
                  if (var10 >= var13) {
                     a = var14;
                     b = new Integer[13];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        30493, 2719567769612471111L
                     );
                     long var0 = 1041315000086599599L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"HSqogwT9LcbunqVdlFvg",180056014>())
                        .length();
                     byte var2 = 0;

                     do {
                        int var19 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var19, var2)
                           .getBytes(
                              (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"9WRn6j7f1irNAf9ClcPT",1769791814>()
                           );
                        var19 = var3++;
                        var24 = (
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
                        var10003 = -1;
                        var6[var19] = var24;
                     } while (var2 < var5);

                     c = var6;
                     d = new Long[3];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"F">(
                        b(22935, 1278003761418716459L), 527781190222317L
                     );
                     return;
                  }
                  break;
               default:
                  var10000[var10001] = var24;
                  if (var10 < var13) {
                     continue label29;
                  }

                  var13 = (var12 = (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"2989J6wEUSJ7FOAgg4oC",1671665565>())
                     .length();
                  var10 = 0;
            }

            byte var18 = var10;
            var10 += 8;
            var15 = var12.substring(var18, var10)
               .getBytes(
                  (String).m$$WZggkko6Lm1bOsh5pHCbvtIfHzuy4kjUmXCkYrFWYCwtyN2QpjLZDHZsXvUjnaBUdHKeIxycNyq52QRbLTCHrQa3kIHz5DN62<"EutRzFU1NlponiJwiHiu",1438919203>()
               );
            var10000 = var14;
            var10001 = var11++;
            var10002 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10003 = 0;
         }
      }
   }

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7356) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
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
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = b(401754093268269L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(401754093268269L);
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
                     e[var2] = var17;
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
               var21 = b(401754093268269L);
            }
         }
      }
   }

   public static void a() {
      e[0] = "6p5.\u001e78yr&\u0019,ux?g&\u0002/@+-9(7-Q \u001c!1bZv\u0018.jbR\u0007\u001e\u000b\u001c&O:\u001a7\u001cVHs6\u0012\f'X\u000b!-+tW\u0011FncY}\u00172 1yu7\"!+,q'\u001c\u001b\n]/s5,j]N\f&\u001e\u0017 s\u0012\u001e\u001b\u000bS-\u0002\u00119\tB~9\u001a";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = double.class;
      f[2] = "java/lang/Double";
      e[3] = "E%2<WYK,u4PB\u0006-8u_g}2r\u0019Yg\u001c\u0010)<kX@(E6IDm2Y\u000bw@`yX\u001dWa\u0018\u0012n\u0004W\u0005^\u000b*+X`\u001b\nLc|S\u001c\u0013,\u000bvpG\u0017/\u0014Uz}\tx6\u007fwz5lgi^A\u000em\"lyIr~%SbMxd \nG@tm\u0019S";
      e[4] = long.class;
      f[4] = "java/lang/Long";
      e[5] = "A(9nw@J'(!\u0016NA,,{";
      e[6] = "\nD\u0019p\u0016WX_\u0006A\u001c\u0019O@=\b\u001ao\u0006^\u0012-\u0017\u000e\u000f\u001d \u001f8dY\u0018\u001b%\u001d~\u001f\u001d%\u001b<^Ra+\u001b<\n8Y\u001a\u001e:L[b\u0000p\u0013\u000b>t(\u0001CtYG\u0013\u0018GI_j0\u0004!\f/x\u001b\u001b\u0000\u0005\u001fD\u001d\u0018;\\\u0006T\u000bp\u0019EXz\">\u0000u.w>\u000bD^;nyxGU\u0018\u0019\u0016}\u001cHX%@'\u000b\r_NF-\u0006Oc";
      e[7] = "V&B \u000fa\u0005(\u0004;o\u0007]gN.W+.w?b%h+q\f#\td\u000f}4\u0011)0\u0016X>e\u0015\u001e\u0015j\u001b\u001b\b\u0007,.\u001bf\ff\u0006KEeR\u001d\u0017y\u0002\u001f+5S}\u0013=6\u000b\fv!\u001d^>-}9c\u001d \\}5$=\u001a*z4<>\u00120DG8\u000b\u001e>k2-\u0015a\u000e-,_T6\rs\u00068Q \u0006w~fQ9\u0017*\u0011c\n$W\u0016";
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 243 && var6 != 'u' && var6 != 203 && var6 != 250) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 232) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'F') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 243) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'u') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 203) {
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
            "me/mioclient/m$$fmUFzYjXgYjSLqb178KQEWFsBcutUZkEqw25EWUtJlRbxKGvotTGdolHvQd5kYldlTty6dg97V2bLHtPHaTfqZMeffdeFboqd"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 53;
               case 1 -> 17;
               case 2 -> 41;
               case 3 -> 22;
               case 4 -> 6;
               case 5 -> 8;
               case 6 -> 4;
               case 7 -> 31;
               case 8 -> 33;
               case 9 -> 2;
               case 10 -> 10;
               case 11 -> 51;
               case 12 -> 61;
               case 13 -> 7;
               case 14 -> 9;
               case 15 -> 57;
               case 16 -> 13;
               case 17 -> 27;
               case 18 -> 46;
               case 19 -> 47;
               case 20 -> 30;
               case 21 -> 52;
               case 22 -> 18;
               case 23 -> 60;
               case 24 -> 12;
               case 25 -> 63;
               case 26 -> 25;
               case 27 -> 1;
               case 28 -> 36;
               case 29 -> 56;
               case 30 -> 35;
               case 31 -> 50;
               case 32 -> 40;
               case 33 -> 34;
               case 34 -> 49;
               case 35 -> 26;
               case 36 -> 38;
               case 37 -> 44;
               case 38 -> 54;
               case 39 -> 19;
               case 40 -> 43;
               case 41 -> 59;
               case 42 -> 3;
               case 43 -> 24;
               case 44 -> 48;
               case 45 -> 23;
               case 46 -> 29;
               case 47 -> 20;
               case 48 -> 21;
               case 49 -> 39;
               case 50 -> 16;
               case 51 -> 11;
               case 52 -> 14;
               case 53 -> 62;
               case 54 -> 15;
               case 55 -> 5;
               case 56 -> 28;
               case 57 -> 0;
               case 58 -> 58;
               case 59 -> 55;
               case 60 -> 37;
               case 61 -> 42;
               case 62 -> 32;
               default -> 45;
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

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15454;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public m$$fmUFzYjXgYjSLqb178KQEWFsBcutUZkEqw25EWUtJlRbxKGvotTGdolHvQd5kYldlTty6dg97V2bLHtPHaTfqZMeffdeFboqd m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$fmUFzYjXgYjSLqb178KQEWFsBcutUZkEqw25EWUtJlRbxKGvotTGdolHvQd5kYldlTty6dg97V2bLHtPHaTfqZMeffdeFboqd var1
   ) {
      try {
         if (var1 == null) {
            return this;
         }
      } catch (InvalidIdentifierException var7) {
         throw a(var7);
      }

      double var2 = a<"è">(
         var1.m$$lNK0k5aao43A5a8MlHaExPm8HEm9iQ0BRJf7BGRnfOyCdRt513bB9CNFuw59S0WlObBpNlJgsaEH5bv0KVuihVu4LU49usU78,
         (
                  (int)(
                        b(6299, 2775540906721117221L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(9319, 8343285799017846833L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(26688, 7603366464344740892L)
                        & a(26018, 634168751028197883L)
                        & a(26018, 634168751028197883L)
               )
               << a(6738, 8270611520935962124L)
            | (int)(
                  b(4392, 6761260043463888277L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(6738, 8270611520935962124L)
                           & a(26018, 634168751028197883L)
                     )
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & a(26018, 634168751028197883L)
                  & a(26018, 634168751028197883L),
         431995937001838L
      );
      double var4 = a<"è">(
         this.m$$lNK0k5aao43A5a8MlHaExPm8HEm9iQ0BRJf7BGRnfOyCdRt513bB9CNFuw59S0WlObBpNlJgsaEH5bv0KVuihVu4LU49usU78,
         (
               (
                           (a(7604, 4108323418892968425L) >>> 5 | a(31812, 7716759780184080403L) << a(20573, 8299894677685758984L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << a(23806, 6733163591200891041L)
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(26018, 634168751028197883L)
                        )
                     >>> a(24481, 5513444658601714682L)
                  | (
                           (a(31812, 7716759780184080403L) >>> 5 | a(31812, 7716759780184080403L) << a(31820, 1953729054087594014L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << a(25799, 5683431125336905875L)
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(26018, 634168751028197883L)
                        )
                     << a(18541, 3126590818802332725L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> a(6738, 8270611520935962124L),
         431995937001838L
      );

      try {
         return var2 > var4 ? var1 : this;
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }
   }

   public Direction m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C(int var1) {
      return this.m$$yjtzfTINyEb4d8nnYSa4oUQJjbpAIFNd5vdIOVooJxXV8bJoDGqAMWcJLQTEy9niZB2GddfzsTR8T7tcbs9gyANfZFik8omq4;
   }

   public QZtU0nNpl8JckyjwA5ov1wIDiSG3TymoGCS0AJW2CHVupaLR168LfTExjlntUyp9jdkCQH40Bt1HUOQFL5hQiCPF6AfaRWezm m$$wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml(
      int var1
   ) {
      return this.m$$lNK0k5aao43A5a8MlHaExPm8HEm9iQ0BRJf7BGRnfOyCdRt513bB9CNFuw59S0WlObBpNlJgsaEH5bv0KVuihVu4LU49usU78;
   }

   public BlockPos m$$jdxOLWRdiLxftWQKUh18YcpIz0GKCyUbO1ew13bHTKSUXDAv7U8GwVoGLYxCcFvPlGJXFBp5XPWdbXAhuNbtVjnJ36nImUHBa(int var1) {
      return this.m$$Bdq8k7BcL83d6knSmu9X1vZzsrufESLVEcKKpyh3zVR6L5meqmCkUflB8aJZxdoaaH1RElrEz5KWGQjsFJmzAJGx82NwqLasR;
   }
}
