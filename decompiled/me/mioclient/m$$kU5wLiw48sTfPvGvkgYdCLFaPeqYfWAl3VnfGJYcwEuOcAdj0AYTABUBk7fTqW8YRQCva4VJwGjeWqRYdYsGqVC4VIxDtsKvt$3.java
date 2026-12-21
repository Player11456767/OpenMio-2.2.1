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

enum m$$kU5wLiw48sTfPvGvkgYdCLFaPeqYfWAl3VnfGJYcwEuOcAdj0AYTABUBk7fTqW8YRQCva4VJwGjeWqRYdYsGqVC4VIxDtsKvt$3 {
   public static final Object[] c = new Object[3];
   public static final String[] d = new String[3];

   public m$$kU5wLiw48sTfPvGvkgYdCLFaPeqYfWAl3VnfGJYcwEuOcAdj0AYTABUBk7fTqW8YRQCva4VJwGjeWqRYdYsGqVC4VIxDtsKvt$3(String var3) {
   }

   public Color[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$I0KWdaca8oT9GEVjgh3sxEPxtmT6ZRjPVL1CqqGYd5TBBjQ1T7O9AbNs0sySzUBCsOJdjggDRoKZ2U7i5mHhfNAJxbYXmZi9u var1
   ) {
      return new Color[]{
         (Color)b<"C">(var1.m$$68rDHxHPbFSU8ADKHSAoqQomekYgFex1q3nftXnCWxRvAZoHOJiCnmZjFIp6j17aeuhcNWzIuUvAAjffYP6UjWjpBxB3GaKn3, 144117894200869L),
         (Color)b<"C">(var1.m$$9UxPERQF4PkoAIYVmzSv1zbei6xInCJzv1XaEqL58jMN00IglggnHCuH00rilFEIhhzujjKhokHMIpgXffh6va3bHPkHFFLrf, 144117894200869L)
      };
   }

   static {
      b();
   }

   public static int e(long var0) {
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
               case 0 -> 24;
               case 1 -> 1;
               case 2 -> 40;
               case 3 -> 47;
               case 4 -> 53;
               case 5 -> 31;
               case 6 -> 57;
               case 7 -> 43;
               case 8 -> 27;
               case 9 -> 15;
               case 10 -> 7;
               case 11 -> 33;
               case 12 -> 2;
               case 13 -> 6;
               case 14 -> 20;
               case 15 -> 8;
               case 16 -> 0;
               case 17 -> 4;
               case 18 -> 23;
               case 19 -> 3;
               case 20 -> 5;
               case 21 -> 54;
               case 22 -> 46;
               case 23 -> 11;
               case 24 -> 39;
               case 25 -> 45;
               case 26 -> 61;
               case 27 -> 9;
               case 28 -> 59;
               case 29 -> 49;
               case 30 -> 48;
               case 31 -> 51;
               case 32 -> 34;
               case 33 -> 16;
               case 34 -> 25;
               case 35 -> 41;
               case 36 -> 50;
               case 37 -> 38;
               case 38 -> 19;
               case 39 -> 21;
               case 40 -> 10;
               case 41 -> 13;
               case 42 -> 63;
               case 43 -> 52;
               case 44 -> 22;
               case 45 -> 30;
               case 46 -> 37;
               case 47 -> 36;
               case 48 -> 55;
               case 49 -> 44;
               case 50 -> 42;
               case 51 -> 18;
               case 52 -> 60;
               case 53 -> 28;
               case 54 -> 17;
               case 55 -> 26;
               case 56 -> 14;
               case 57 -> 29;
               case 58 -> 56;
               case 59 -> 12;
               case 60 -> 32;
               case 61 -> 35;
               case 62 -> 62;
               default -> 58;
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

   public static void b() {
      c[0] = ")S^1\u001a\t'Z\u00199\u001d\u0012j[Tx\u001e\u0001.\u0001\u001c\u00134\f&X 7\u0014#\tW\u0012\u001d\u0016\n\fB!\u0014\u001b\n\ne;1G\u0014\u0006\u0001\u0015,#\t#\\6:\u001e\u000e'r#-F\"+^F\n _|r\u001e\u000fK\f3b\u0005k\u0015W}\u000743:R1\u0000\u00028\u001b\u00157N\u0001$'\u00001t>-+\u001f\rU\u0019\u001aF";
      c[1] = "M\r\u0005\u0011^TF\u0002\u0014^?ZM\t\u0010\u0004";
      c[2] = "!x%\nj2!6+d=f4X<\u0000/fH|l\u000fh2pil\u0003R";
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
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

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = c[var2];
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
               c[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(76274575686204L);
            }
         }
      }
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

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = c[var2];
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
               c[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(76274575686204L);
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
               var21 = f(76274575686204L);
            }
         }
      }
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'g' && var6 != 240 && var6 != 'O' && var6 != 197) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'C') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'z') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'g') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 240) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'O') {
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
            "me/mioclient/m$$kU5wLiw48sTfPvGvkgYdCLFaPeqYfWAl3VnfGJYcwEuOcAdj0AYTABUBk7fTqW8YRQCva4VJwGjeWqRYdYsGqVC4VIxDtsKvt$3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }
}
