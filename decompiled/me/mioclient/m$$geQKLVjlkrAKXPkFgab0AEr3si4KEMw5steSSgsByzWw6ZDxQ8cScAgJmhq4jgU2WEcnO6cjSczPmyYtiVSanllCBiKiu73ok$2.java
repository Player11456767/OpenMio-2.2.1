package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

enum m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$2 {
   public static final Object[] c = new Object[12];
   public static final String[] d = new String[12];

   public m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$2(String var3) {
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
               case 0 -> 39;
               case 1 -> 59;
               case 2 -> 60;
               case 3 -> 36;
               case 4 -> 0;
               case 5 -> 15;
               case 6 -> 4;
               case 7 -> 45;
               case 8 -> 58;
               case 9 -> 52;
               case 10 -> 22;
               case 11 -> 19;
               case 12 -> 20;
               case 13 -> 34;
               case 14 -> 2;
               case 15 -> 51;
               case 16 -> 12;
               case 17 -> 57;
               case 18 -> 49;
               case 19 -> 21;
               case 20 -> 31;
               case 21 -> 23;
               case 22 -> 10;
               case 23 -> 25;
               case 24 -> 43;
               case 25 -> 17;
               case 26 -> 7;
               case 27 -> 6;
               case 28 -> 32;
               case 29 -> 56;
               case 30 -> 13;
               case 31 -> 50;
               case 32 -> 26;
               case 33 -> 3;
               case 34 -> 28;
               case 35 -> 11;
               case 36 -> 30;
               case 37 -> 5;
               case 38 -> 9;
               case 39 -> 54;
               case 40 -> 63;
               case 41 -> 46;
               case 42 -> 29;
               case 43 -> 24;
               case 44 -> 44;
               case 45 -> 61;
               case 46 -> 14;
               case 47 -> 8;
               case 48 -> 38;
               case 49 -> 42;
               case 50 -> 40;
               case 51 -> 27;
               case 52 -> 18;
               case 53 -> 35;
               case 54 -> 47;
               case 55 -> 37;
               case 56 -> 48;
               case 57 -> 55;
               case 58 -> 62;
               case 59 -> 1;
               case 60 -> 41;
               case 61 -> 16;
               case 62 -> 33;
               default -> 53;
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
         if (var6 != 'b' && var6 != 251 && var6 != 'k' && var6 != 'l') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'r') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 245) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'b') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 251) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'k') {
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
      c[0] = ",\u0017\u001e7[z,\u0017\tkWu6\\\tuW`1-X-\u0005";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "@O1eMk@O&9AdZ\u0004&'Aq]uwx\u0018";
      c[3] = "\u0018/\u001d?l:\u0013 \fp\u000f7\u0006&";
      c[4] = "\u000fR0|$4\u0004]!3E:\u000fV%i";
      c[5] = "*N9\u000fk3{\u000e85egk^`YW3/\u0005>5|avFn\u000e9m,>{^ar~\u0005>R;\nkUfMi1.Y<5=z)\u0004l\fl:(>";
      c[6] = "\u0007V\t!\n\u001c\u0007^H7t\u0003SG\u0013?\u00181\u0007\u0004BcEfBP\u0012 \u001d]\u0007\\HX";
      c[7] = "7q\u0014\u0006{,|g\u0015F\u0014\"gckF\u007f*uqP\u0003sp\rd\u0000[l\"6!\f\u0001\u0014";
      c[8] = "\u001878fr\u000e\u0018?yp\f\u0011L&\"x`#\u0018bz\"\fIQdxt5\u0018\u0011eB";
      c[9] = "\u0017|\r8\u0015\u0007\u0017tL.k\u0018Cm\u0017&\u0007*\u0017.F}R}Rz\u00169\u0002F\u0017vLA";
      c[10] = "\u0006SX\u0017mv\u0006[\u0019\u0001\u0013iRBB\t\u007f[\u0006\u0001\u0013R+\fCUC\u0016z7\u0006Y\u0019n";
      c[11] = ",j<`.(}*=Z |mze6\u0012() 9Z9zpbka|v*\u001a~1$ix!;=~\u0011mqc\",*(}9Zxa/ ic)!.\u001a";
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
            "me/mioclient/m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$2"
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
               var21 = f(329701479207022L);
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
               var21 = f(329701479207022L);
            }
         }
      }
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
               var10 = f(329701479207022L);
            }
         }
      }
   }

   public Box m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI var1, Box var2, float var3
   ) {
      float var4 = 1.0F - var3;
      double var5 = b<"õ">(b<"r">(var2, 424981959445256L), 555472693550820L);
      double var7 = b<"õ">(b<"r">(var2, 742957890760003L), 555472693550820L);
      double var9 = b<"õ">(b<"r">(var2, 678853954778492L), 555472693550820L);
      Vec3d var11 = b<"r">(var2, 578821699851296L);
      return new Box(
         b<"r">(var11, var4 * var5 / 2.0, var4 * var7 / 2.0, var4 * var9 / 2.0, 798122326194236L),
         b<"r">(var11, var4 * var5 / 2.0, var4 * var7 / 2.0, var4 * var9 / 2.0, 414946245642895L)
      );
   }
}
