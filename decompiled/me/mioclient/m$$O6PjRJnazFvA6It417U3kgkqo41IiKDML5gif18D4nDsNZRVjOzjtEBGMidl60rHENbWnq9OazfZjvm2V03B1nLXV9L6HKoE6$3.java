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
import me.mioclient.m..O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM;

enum m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$3 {
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] e = new Object[12];
   public static final String[] f = new String[12];

   public m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$3(String var3) {
   }

   static {
      b();
      long var0 = 3725909159384215560L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$dfFAFrMsA8eHSQras944Ot7gKFcz33qtAB8fuNHZR9t9SxU5kyMH2yeCUjW46J3uTJqCNVIZPepDRCu2eodjvlTkOxL8SfAmH<"EytYoeHm2crqeN6vhil8",1798827500>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$dfFAFrMsA8eHSQras944Ot7gKFcz33qtAB8fuNHZR9t9SxU5kyMH2yeCUjW46J3uTJqCNVIZPepDRCu2eodjvlTkOxL8SfAmH<"MZKPd7VTPlg3uSI61VKz",367728520>()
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
      b = new Integer[2];
   }

   public static int e(long var0) {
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
               case 0 -> 2;
               case 1 -> 34;
               case 2 -> 19;
               case 3 -> 41;
               case 4 -> 31;
               case 5 -> 29;
               case 6 -> 59;
               case 7 -> 36;
               case 8 -> 9;
               case 9 -> 18;
               case 10 -> 60;
               case 11 -> 51;
               case 12 -> 6;
               case 13 -> 8;
               case 14 -> 52;
               case 15 -> 15;
               case 16 -> 61;
               case 17 -> 47;
               case 18 -> 62;
               case 19 -> 0;
               case 20 -> 50;
               case 21 -> 32;
               case 22 -> 25;
               case 23 -> 5;
               case 24 -> 35;
               case 25 -> 39;
               case 26 -> 20;
               case 27 -> 16;
               case 28 -> 13;
               case 29 -> 12;
               case 30 -> 21;
               case 31 -> 30;
               case 32 -> 43;
               case 33 -> 26;
               case 34 -> 23;
               case 35 -> 40;
               case 36 -> 3;
               case 37 -> 27;
               case 38 -> 44;
               case 39 -> 53;
               case 40 -> 4;
               case 41 -> 56;
               case 42 -> 7;
               case 43 -> 11;
               case 44 -> 54;
               case 45 -> 14;
               case 46 -> 38;
               case 47 -> 55;
               case 48 -> 1;
               case 49 -> 63;
               case 50 -> 24;
               case 51 -> 22;
               case 52 -> 33;
               case 53 -> 46;
               case 54 -> 49;
               case 55 -> 28;
               case 56 -> 10;
               case 57 -> 58;
               case 58 -> 48;
               case 59 -> 17;
               case 60 -> 45;
               case 61 -> 57;
               case 62 -> 37;
               default -> 42;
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

   public static void b() {
      e[0] = "AmA\u001f]\u0018Od\u0006\u0017Z\u0003\u0002eKVYBha\u0017Fl\u001b{}=J\u0004\u000f\u001dJ<\u0010e6t9%G\f\"ho\u00034~@eY\u001b\nZ:\u0014m$\u0017~-Iy\f\"\u0004\u001dii\u0016G_\u001az`^\u0005\u0004Aep<D@8vl\u001d\u000b\f#A:&\u0019s\u0002m?)#G:mK8=~F\u001a\u007f\u0015\u0000y";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "q:j7\u0015\\\u007f3-?\u0012G22`~Lf)'\nk\u000eef/#,OI]\u00190\u0000\n\u0003v'(\u001eH@y\u0011)4\nVM\u0019\u000b\u0010+qf\u0006p\u0013\u000f\u0001O'\u0000\u0015*zt\u00127\u001dN}W>\u00026\ftP9\u001d94PD\u0011so\t\u0002Jj\b<&vJ5/3\u0015aX52.3|wo>\u001f0";
      e[3] = "tb0g<<zkwo;'7j:.84s0rE\u00129{iNa2\u0016Tf|K0?QsOB=?WTUga![0{z\u0005<~mXl8;zCM{`\u0017vo(\\\u0006j!CpYm9nSk=3b 6Ze\u001cgl1ln= j\u007for\u00015lEP{\r*PdwL`";
      e[4] = "Vq [4f]~1\u0014UhVu5N";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = ")\u001e\b9h\u00127\u0016\u0012v\n\u000e0\u000b";
      e[7] = "g'RH>bl(C\u0007Rab*AH~";
      e[8] = "Wx=\u0004\u0018f]6.\u001c\"0\u0000:\u0001\u0017F\"\u0000FdDFeW*%\u001fN?m";
      e[9] = "!5/Oiz'=y&`+o\u001e{\u0016nh\u001a\u0018<\u0019lb\u0019\u0013\u007f[d|z :`x>&g\"BdF&$8V]g*0\nL<C\u0006'$|hG\u0002f:OOL\u000f\u0006\u000fIaL\u0013\u001f1~ov?\u001b\tt{\\2\u0014qE9u:\u0016?\u001e~Wyn'H;9\u0018\r\nHeM\u00132@Y;nx02MhcCf-\\>v!9-Ht\u0007";
      e[10] = "UT(d\u0006W\nT<.wP@\u0015k$0~\u0007e,\u000eF_/C\u0012#\u001cI\u0002\u0005.\u001d\u0014o#|\u001c\u0019\u000eH%W\u001c\u00168p\u0013@9\u00166{\u0000\u0001('\u000eI\u001egh'+n\u000b\u007f\u001b\u0010Gl5wi?\u001dY>g\u00153\fY2c\b\u0000\u001cY\u0006\\6\u00138lSh-\u001b\u0014\f\nI\u001dd\u0006z\u0010[2_K\f\u0010X#'\u0013TSDR I\\WV 4\u001aQl\u0005+ \u0005W\u0011X,;\u00175";
      e[11] = "_st$\u001c^\u0002{r~,[\u0004e.-EW=k.=A1_;6!]I\u0007cu=,";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 253 && var6 != 251 && var6 != 195 && var6 != 218) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'J') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 231) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 253) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 251) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 195) {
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

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = f(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = c(var21, var8, var13, var11, var12);
            if (var24 != null) {
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(311972234881733L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = d(var25[var16], var8, var13, var11, var12);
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
               var21 = f(311972234881733L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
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

   public static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15293;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(311972234881733L);
            }
         }
      }
   }

   public List m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM var1
   ) {
      return b<"J">(
         b<"J">(var1, a(19002, 2269291472051958150L), 666878660626708L),
         b<"J">(
            (Boolean)b<"J">(
               O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6.speedmine.m$$WloDWBEh9hvzNuVOgLSkQsIrE9JdhnuhJah9mnEaIV78tdDdZuNqL8UohI3SiQbWvicnpQZYxzzI0H3KcFdNd4LT1LliyMQta,
               567618837030521L
            ),
            813266176874307L
         ),
         a(14413, 3829909902406616048L),
         716729348754260L
      );
   }

   public static String m$$dfFAFrMsA8eHSQras944Ot7gKFcz33qtAB8fuNHZR9t9SxU5kyMH2yeCUjW46J3uTJqCNVIZPepDRCu2eodjvlTkOxL8SfAmH(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-109, -22, 125, 46, -21, 97, -120, -127, -86, 27, -109, 28, -100, 93, 56, 28, 42, 52, 101, -57, -103};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 21];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
