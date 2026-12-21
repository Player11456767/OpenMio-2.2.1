package me.mioclient;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN;

enum m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$2 {
   public static final Object[] a = new Object[9];
   public static final String[] d = new String[9];

   public m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$2(String var3) {
   }

   static {
      b();
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 57;
               case 2 -> 60;
               case 3 -> 40;
               case 4 -> 22;
               case 5 -> 27;
               case 6 -> 1;
               case 7 -> 11;
               case 8 -> 42;
               case 9 -> 55;
               case 10 -> 18;
               case 11 -> 52;
               case 12 -> 38;
               case 13 -> 53;
               case 14 -> 24;
               case 15 -> 37;
               case 16 -> 9;
               case 17 -> 45;
               case 18 -> 33;
               case 19 -> 62;
               case 20 -> 25;
               case 21 -> 48;
               case 22 -> 10;
               case 23 -> 14;
               case 24 -> 6;
               case 25 -> 8;
               case 26 -> 20;
               case 27 -> 29;
               case 28 -> 35;
               case 29 -> 16;
               case 30 -> 2;
               case 31 -> 3;
               case 32 -> 46;
               case 33 -> 31;
               case 34 -> 47;
               case 35 -> 36;
               case 36 -> 21;
               case 37 -> 7;
               case 38 -> 34;
               case 39 -> 39;
               case 40 -> 56;
               case 41 -> 4;
               case 42 -> 0;
               case 43 -> 15;
               case 44 -> 19;
               case 45 -> 12;
               case 46 -> 49;
               case 47 -> 17;
               case 48 -> 58;
               case 49 -> 26;
               case 50 -> 51;
               case 51 -> 63;
               case 52 -> 44;
               case 53 -> 54;
               case 54 -> 28;
               case 55 -> 50;
               case 56 -> 32;
               case 57 -> 41;
               case 58 -> 61;
               case 59 -> 13;
               case 60 -> 30;
               case 61 -> 59;
               case 62 -> 43;
               default -> 23;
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

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'Z' && var6 != 197 && var6 != 't' && var6 != 'f') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'K') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 253) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'Z') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 197) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 't') {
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

   public static void b() {
      a[0] = "S\u007f\u0013&->Xp\u0002iJ<M{\u0002\"q";
      a[1] = int.class;
      d[1] = "java/lang/Integer";
      a[2] = "\u0019^h\u0002\u0003m\u0017W/\n\u0004vZVbK={.}r\u000b'AGl\u0012X\u001dx\u000e\u000f/%\u0006d5~\u000f\u0017\u0012K\r\u000e\n7\u0018G1R!*\u0000V\f\u000e\u001c\u0007\u001b:CK\u0005[ h\u001f^\u000f]\u000fR\u001flw]\u0001U\u001e\n\"\r3W\u0018Ku(\"J!\f \u0016-{6ts<\u0005S@s\u0012\u0018&r\u0003\t$\u000e\\";
      a[3] = float.class;
      d[3] = "java/lang/Float";
      a[4] = "\u001dT\u0006wrk\u0013]A\u007fup^\\\f>vc\u001a\u0006DU\\n\u0012_xq|A=PJ[~h8EyRsh>bcw/v2\u0006MjKk\u0017[n|vl\u0013u{k.@\u001fY\u001eLH=HuFI#n\u0007e]-}5I\u0000luR0\u0005\u0007Z~sw\u0003IYbOb\u0005sfkC}9RA\\.";
      a[5] = "\u001c\u0003e6\ni\u0017\ftykg\u001c\u0007p#";
      a[6] = "7WEvo+<S\u001d\u001fp1%dM{l:Y\u0003\u0018c+m0HN$cW";
      a[7] = "fYW\t\u001a26\u001cKNp2s\nj1H\bn\u007fVH\u00131\u0015KY\u000f\u00191.[`\u0012\u0011\u001d\u0005K\u0000\u0001\f;&a@->96@hCIj/y\u0000\"\u0014\u0016:WU8<\u001b\u001cym,42ai]\bK\u0013\u0014W\u0001K\t)\u0007ym+\u0017\u001c5CP\f\u0019*c\u001c}M<6`OB\u000f\u001a(-ozsJ-'BL\u000b\u000258B0";
      a[8] = "iz`D\u0000w24xY0j?8WBTx?D5\u0016T>*#cB\t9R";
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
            "me/mioclient/m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$2"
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = d[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(421999106495368L);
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
                     a[var2] = var17;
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
               var21 = f(421999106495368L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = a[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(d[var2]);
            a[var2] = var3;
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

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = d[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     a[var2] = var11;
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
               var10 = f(421999106495368L);
            }
         }
      }
   }

   public Color m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$zqZ6ERKL8aNGtzuf4dz8cXvw1rv61SI8tVP4RFCtUjd1oOwgjk4FRksEeuka79ESNZP2gjSkdVXIgTFoS1Tpsem3IMKZ4Ul4q var1, float var2
   ) {
      return g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         (Color)b<"K">(var1.m$$r3oVCsNsPQXXq17UCjth1xlb7awWG6PjBGdjMxBgjb9Ej5QngYaLOs3LAppUPk3TXYh0ckSfbZ32pi5AszrdC42W9k0oC7UHl, 576244038168629L),
         (Color)b<"K">(var1.m$$DT7VPEUBEMP3JrBxxFpuCYNItM40Jx8dYoOnZ0VK915Pa1gWpOPdlile8JwoKSxoqp3QtuUehyZMsRhCo8VG0KnM9rXmaVHef, 576244038168629L),
         2000.0,
         var2
            * b<"K">(
               (Integer)b<"K">(var1.m$$6gpx1Wavx1AeLF0aHVRJFlpo82e48UwF3mLOUlFy1NsAno5Dm5XpkrFmCxRR9Adqn1WtD7vfBVZcdPjVIBkhINYPaEyd6w7bB, 576244038168629L),
               457146025091078L
            )
            * b<"ý">(523702765311249L)
      );
   }
}
