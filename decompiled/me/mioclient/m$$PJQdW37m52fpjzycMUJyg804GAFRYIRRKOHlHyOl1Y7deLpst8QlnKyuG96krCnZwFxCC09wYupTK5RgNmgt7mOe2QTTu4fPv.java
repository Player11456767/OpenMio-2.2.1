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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record m$$PJQdW37m52fpjzycMUJyg804GAFRYIRRKOHlHyOl1Y7deLpst8QlnKyuG96krCnZwFxCC09wYupTK5RgNmgt7mOe2QTTu4fPv() {
   public final BlockPos m$$QPBd1GN5Vu4HgU3ApgJgL6jh58JIq2XLnQCYNxX3sgt3xWtvoTPWwTdg2fkoyq7nx0f3AOVf8TxHFJnaIpiWhXe4TVlRVYTNN;
   public final Direction m$$cx9HjdSW177ETzcdRVAeZsJdfYpFzmyHg3e7goz7tH4Qhb3ryLX4oR6EYjSLbrupaMK9VMzNMcmUyOnRwSGW9uBWmlLL5GrtF;
   public final Box m$$HVHvdiFXZ2W4xRV8qORPAd2CN1QVwt3EJrcbRHmUA2sxlChW0haAEWfWVGFmkRK2c6jLQWo0kYYRvK2Cd7NqKIctYCunEPiUn;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] a;
   public static final Long[] b;
   public static final Object[] c = new Object[13];
   public static final String[] d = new String[13];

   public static String m$$ia7UXGYdvQCgK5WsOatNDj5XVabtwXk9IAAGer1Jm2S4djaHVeuWKjfPefI7zActwRg5gC8ZyrQIH67ONT7JhrnCJfom3xyUE(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{71, 82, -127, 25, 68, -53, -128, 112, 14, -42, -35, 41, 86, 16, -84, 33, -105};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public m$$PJQdW37m52fpjzycMUJyg804GAFRYIRRKOHlHyOl1Y7deLpst8QlnKyuG96krCnZwFxCC09wYupTK5RgNmgt7mOe2QTTu4fPv(BlockPos var1, Direction var2, Box var3) {
      this.m$$QPBd1GN5Vu4HgU3ApgJgL6jh58JIq2XLnQCYNxX3sgt3xWtvoTPWwTdg2fkoyq7nx0f3AOVf8TxHFJnaIpiWhXe4TVlRVYTNN = var1;
      this.m$$cx9HjdSW177ETzcdRVAeZsJdfYpFzmyHg3e7goz7tH4Qhb3ryLX4oR6EYjSLbrupaMK9VMzNMcmUyOnRwSGW9uBWmlLL5GrtF = var2;
      this.m$$HVHvdiFXZ2W4xRV8qORPAd2CN1QVwt3EJrcbRHmUA2sxlChW0haAEWfWVGFmkRK2c6jLQWo0kYYRvK2Cd7NqKIctYCunEPiUn = var3;
   }

   static {
      a();
      long var10 = 2646875404865468319L;
      long var10002 = -6583833369739648365L ^ var10;
      int var10001 = -1;
      long var8 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var8;
      long var0 = 201031835112795324L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$ia7UXGYdvQCgK5WsOatNDj5XVabtwXk9IAAGer1Jm2S4djaHVeuWKjfPefI7zActwRg5gC8ZyrQIH67ONT7JhrnCJfom3xyUE<"eIgc3SwUd0Kv3C9IAm0y",1012875584>())
         .length();
      byte var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$ia7UXGYdvQCgK5WsOatNDj5XVabtwXk9IAAGer1Jm2S4djaHVeuWKjfPefI7zActwRg5gC8ZyrQIH67ONT7JhrnCJfom3xyUE<"TV4Q215DFIznW2xsc9Zc",554756142>()
            );
         var10001 = var3++;
         long var10004 = (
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
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      a = var6;
      b = new Long[2];
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"õ">(
         a(6445, 1746049464089353331L), 732603019766890L
      );
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = c[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(d[var2]);
            c[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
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
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = d[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               c[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     c[var2] = var11;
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
               var10 = b(626892150060087L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = d[var2];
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
               c[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(626892150060087L);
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
                     c[var2] = var17;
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
               var21 = b(626892150060087L);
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
            "me/mioclient/m$$PJQdW37m52fpjzycMUJyg804GAFRYIRRKOHlHyOl1Y7deLpst8QlnKyuG96krCnZwFxCC09wYupTK5RgNmgt7mOe2QTTu4fPv"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'u' && var6 != 202 && var6 != 208 && var6 != 'F') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'Q') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 245) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'u') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 202) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 208) {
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

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = c[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 43;
               case 1 -> 28;
               case 2 -> 21;
               case 3 -> 48;
               case 4 -> 5;
               case 5 -> 8;
               case 6 -> 51;
               case 7 -> 6;
               case 8 -> 37;
               case 9 -> 9;
               case 10 -> 47;
               case 11 -> 56;
               case 12 -> 45;
               case 13 -> 2;
               case 14 -> 49;
               case 15 -> 60;
               case 16 -> 25;
               case 17 -> 34;
               case 18 -> 58;
               case 19 -> 1;
               case 20 -> 36;
               case 21 -> 44;
               case 22 -> 4;
               case 23 -> 23;
               case 24 -> 20;
               case 25 -> 31;
               case 26 -> 40;
               case 27 -> 41;
               case 28 -> 53;
               case 29 -> 46;
               case 30 -> 29;
               case 31 -> 7;
               case 32 -> 32;
               case 33 -> 55;
               case 34 -> 11;
               case 35 -> 63;
               case 36 -> 15;
               case 37 -> 22;
               case 38 -> 42;
               case 39 -> 16;
               case 40 -> 39;
               case 41 -> 19;
               case 42 -> 30;
               case 43 -> 33;
               case 44 -> 62;
               case 45 -> 59;
               case 46 -> 12;
               case 47 -> 61;
               case 48 -> 38;
               case 49 -> 50;
               case 50 -> 35;
               case 51 -> 3;
               case 52 -> 54;
               case 53 -> 27;
               case 54 -> 57;
               case 55 -> 26;
               case 56 -> 10;
               case 57 -> 18;
               case 58 -> 24;
               case 59 -> 0;
               case 60 -> 52;
               case 61 -> 17;
               case 62 -> 13;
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

            d[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1375) & 32767;
      if (b[var3] == null) {
         b[var3] = a[var3] ^ var1;
      }

      return b[var3];
   }

   public static void a() {
      c[0] = "m\f\u000fUPPm\f\u0018\t\\_wG\u0018\u0017\\Jp6IH\u000e\u0001";
      c[1] = "]BC-i-]BTqe\"G\tToe7@x\u000577";
      c[2] = "'\u001a\u0014 *z,\u0015\u0005o@y8\u0019\u000e$";
      c[3] = long.class;
      d[3] = "java/lang/Long";
      c[4] = double.class;
      d[4] = "java/lang/Double";
      c[5] = ":l28\u000fY:l%d\u0003V '%z\u0003C'Vt%W\u0000";
      c[6] = "EPz\u000b(nKY=\u0003/u\u0006XpB P}G:.&P\u001cea\u000b\u0014o@]\r\u00016smG\u0011<\bw`\f\u0010*(V\u0018g&3(2^~b\u001c'W\u001b\u007f\u0004T\u0003d\u001cfd<\tGGbg#*M}|0\u0001\u0000@z@$P\u0016iA{%\u0015\u0013NI\u00076\u0012,UM\r,\u0017up@\u0001%.,";
      c[7] = int.class;
      d[7] = "java/lang/Integer";
      c[8] = "y+\u0018\u0018\u0019jr$\tWxdy/\r\r";
      c[9] = "M)\u000ec2\u0016I/[c\f\u001c\u0013+QUm\u0004\u000f\u0011YSk\u0005\u001e)S\u001f6\u0014\n,G{m\u0011\u000f#>%}\u0019\u0005$]!i\nOM";
      c[10] = "+v\u007f(@.v,x5&\u0016&et#\u001e:Uu\u0005olyPs6.@ut\u007f\u000e\u001c`!mZ\u0004h\\\u000fnh!\u0016A\u0016W,!kEw}I\u007fh\u001b\fl{8\u0012b$(\u007f)0\u007f\u001awt\u001b\u0010\u0017/V\u007f\u0003nT1'\u007f\u000f)t\u000bQx\u000e1w\u0003KF}5B\u000fEi\b \\pu/\u0016R\u001c$iu=6G!lzDoLvq,{>D0u\u0014";
      c[11] = "j\u0017]:*s#\u001fJ(Q+>SG==\u0019o\u0014\u001dboNo\u0014Wk;v,N\u001b&Qt\"NV32p6]\u001cZhv)O\\g!~>]'";
      c[12] = "\u0007\r,QqIX\u0013;n,\u0018\u001b\u0013 \u0002\u001eIYNz^IL_\t'\u0015t\u0005W\u001e5n";
   }

   public Vec3d m$$CGZxfwq3gFUii3sdqvXqiKr6IkFBZNiPMMvfON32c33GbUqCgYOECKO01LPZ8O4J9hlaCnNQMJj71IQKHyyD0SSmRXxDu8pkx(int var1) {
      return a<"Q">(
         a<"Q">(this.m$$QPBd1GN5Vu4HgU3ApgJgL6jh58JIq2XLnQCYNxX3sgt3xWtvoTPWwTdg2fkoyq7nx0f3AOVf8TxHFJnaIpiWhXe4TVlRVYTNN, 907108904466734L),
         this.m$$cx9HjdSW177ETzcdRVAeZsJdfYpFzmyHg3e7goz7tH4Qhb3ryLX4oR6EYjSLbrupaMK9VMzNMcmUyOnRwSGW9uBWmlLL5GrtF,
         a<"õ">(a(4086, 4258088135578061481L), 664782716505479L),
         827372775507706L
      );
   }

   public Box m$$jjP2nfqFzk1GW1tXH4Zc7lUpM0e72FGM8kyqJwYDk9jA7dlbVdnvAi013E2z4toF297Bzrh3D8ERFgnPzXivmE9omOaA53PKu(int var1) {
      return this.m$$HVHvdiFXZ2W4xRV8qORPAd2CN1QVwt3EJrcbRHmUA2sxlChW0haAEWfWVGFmkRK2c6jLQWo0kYYRvK2Cd7NqKIctYCunEPiUn;
   }

   public BlockPos m$$jdxOLWRdiLxftWQKUh18YcpIz0GKCyUbO1ew13bHTKSUXDAv7U8GwVoGLYxCcFvPlGJXFBp5XPWdbXAhuNbtVjnJ36nImUHBa(int var1) {
      return this.m$$QPBd1GN5Vu4HgU3ApgJgL6jh58JIq2XLnQCYNxX3sgt3xWtvoTPWwTdg2fkoyq7nx0f3AOVf8TxHFJnaIpiWhXe4TVlRVYTNN;
   }

   public Direction m$$MQ07SPB4WHHod0p9H6ZeAcRvlcVQB9t8W5nODgWyl3bdM07lM8ORYbKsSx7yuzQbnRUd8MGugNki8U26dZzsAvcnsWNZFMzlr(int var1) {
      return this.m$$cx9HjdSW177ETzcdRVAeZsJdfYpFzmyHg3e7goz7tH4Qhb3ryLX4oR6EYjSLbrupaMK9VMzNMcmUyOnRwSGW9uBWmlLL5GrtF;
   }
}
