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

enum m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$3 {
   public static final Object[] c = new Object[12];
   public static final String[] d = new String[12];

   public m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$3(String var3) {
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
               case 0 -> 3;
               case 1 -> 17;
               case 2 -> 48;
               case 3 -> 55;
               case 4 -> 23;
               case 5 -> 14;
               case 6 -> 54;
               case 7 -> 53;
               case 8 -> 25;
               case 9 -> 37;
               case 10 -> 46;
               case 11 -> 63;
               case 12 -> 4;
               case 13 -> 19;
               case 14 -> 10;
               case 15 -> 8;
               case 16 -> 2;
               case 17 -> 52;
               case 18 -> 0;
               case 19 -> 9;
               case 20 -> 5;
               case 21 -> 44;
               case 22 -> 21;
               case 23 -> 35;
               case 24 -> 32;
               case 25 -> 56;
               case 26 -> 45;
               case 27 -> 24;
               case 28 -> 22;
               case 29 -> 16;
               case 30 -> 31;
               case 31 -> 62;
               case 32 -> 11;
               case 33 -> 20;
               case 34 -> 47;
               case 35 -> 13;
               case 36 -> 59;
               case 37 -> 38;
               case 38 -> 60;
               case 39 -> 51;
               case 40 -> 57;
               case 41 -> 40;
               case 42 -> 34;
               case 43 -> 30;
               case 44 -> 43;
               case 45 -> 15;
               case 46 -> 49;
               case 47 -> 33;
               case 48 -> 18;
               case 49 -> 28;
               case 50 -> 6;
               case 51 -> 61;
               case 52 -> 12;
               case 53 -> 50;
               case 54 -> 36;
               case 55 -> 39;
               case 56 -> 29;
               case 57 -> 1;
               case 58 -> 26;
               case 59 -> 42;
               case 60 -> 7;
               case 61 -> 58;
               case 62 -> 41;
               default -> 27;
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
         if (var6 != 194 && var6 != 'y' && var6 != 'k' && var6 != 165) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'm') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'K') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 194) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'y') {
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
      c[0] = "\u0016bT#Y \u0016bC\u007fU/\f)CaU:\u000bX\u00129\u0007";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "\u0012\u001aMt\u001cr\u0012\u001aZ(\u0010}\bQZ6\u0010h\u000f \u000biI";
      c[3] = "m\u001aHj\u0018Bf\u0015Y%{Os\u0013";
      c[4] = "\u001co7^\u0010P\u0017`&\u0011q^\u001ck\"K";
      c[5] = "bGN\u0001>Tg\u000b\u0006g'\u0001~[Q\u000b\u0015U:\u0000\u000fg{]gGX\u0019+\u0013k\u00016^s\t~UH\u000e=\u00058;\u000fV'\u0010lE_\u0018+V\u0002[J\u001f$\u0010:^\u0006WB";
      c[6] = "MQ\u0006urO\u001eUEjHE\u0019N\u001dh$wM\rL4y M\u0003\u0018s&^\u001dM\u00145H";
      c[7] = "Sv0\u001cG\u000b\u00119+J%\u0018\u0003=[L\u0014\u0014\u0015(%\u001cZ\u0018SFbD@\r\u000782\nLKi";
      c[8] = "\u001fwlyr*Ls/fH Khwd$\u0012\u001f,/>H%Zlq\u007fp \u0016$\u0017";
      c[9] = "uhmIZN&l.V`D!wvT\fvu4'\u000fY!u:sO\u000e_%t\u007f\t`";
      c[10] = "k\u0014\u0003!<n8\u0010@>\u0006d?\u000b\u0018<jVkHIg>\u0001kF\u001d'h\u007f;\b\u0011a\u0006";
      c[11] = "\u0015BKv9]\u0010\u000e\u0003\u0010 \b\t^T|\u0012\\M\u0004\b\u0010|T\u0010B]n,\u001a\u001c\u00043)t\u0000\tPMy:\fO>\n! \u0019\u001b@Zo,_u^Oh#\u0019M[\u0003 E";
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
            "me/mioclient/m$$geQKLVjlkrAKXPkFgab0AEr3si4KEMw5steSSgsByzWw6ZDxQ8cScAgJmhq4jgU2WEcnO6cjSczPmyYtiVSanllCBiKiu73ok$3"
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
               var21 = f(299523957435091L);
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
               var21 = f(299523957435091L);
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
               var10 = f(299523957435091L);
            }
         }
      }
   }

   public Box m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI var1, Box var2, float var3
   ) {
      double var4 = b<"K">(b<"m">(var2, 441725945429475L), 504939090598399L);
      double var6 = b<"K">(b<"m">(var2, 765651004235706L), 504939090598399L);
      double var8 = b<"K">(b<"m">(var2, 699375757972327L), 504939090598399L);
      Vec3d var10 = b<"m">(var2, 610111541114747L);
      return new Box(
         b<"m">(var10, var3 * var4 / 2.0, var3 * var6 / 2.0, var3 * var8 / 2.0, 823800710085527L),
         b<"m">(var10, var3 * var4 / 2.0, var3 * var6 / 2.0, var3 * var8 / 2.0, 365706952452589L)
      );
   }
}
