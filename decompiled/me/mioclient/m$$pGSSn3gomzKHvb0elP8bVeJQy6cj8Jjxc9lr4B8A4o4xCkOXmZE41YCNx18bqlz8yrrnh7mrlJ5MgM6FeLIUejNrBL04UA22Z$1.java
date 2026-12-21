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
import me.mioclient.m..IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI;
import net.minecraft.util.InvalidIdentifierException;

enum m$$pGSSn3gomzKHvb0elP8bVeJQy6cj8Jjxc9lr4B8A4o4xCkOXmZE41YCNx18bqlz8yrrnh7mrlJ5MgM6FeLIUejNrBL04UA22Z$1 {
   public static final Object[] c = new Object[11];
   public static final String[] d = new String[11];

   public m$$pGSSn3gomzKHvb0elP8bVeJQy6cj8Jjxc9lr4B8A4o4xCkOXmZE41YCNx18bqlz8yrrnh7mrlJ5MgM6FeLIUejNrBL04UA22Z$1(String var3) {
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
               case 1 -> 10;
               case 2 -> 14;
               case 3 -> 45;
               case 4 -> 17;
               case 5 -> 46;
               case 6 -> 4;
               case 7 -> 33;
               case 8 -> 11;
               case 9 -> 1;
               case 10 -> 31;
               case 11 -> 52;
               case 12 -> 18;
               case 13 -> 22;
               case 14 -> 38;
               case 15 -> 21;
               case 16 -> 16;
               case 17 -> 26;
               case 18 -> 53;
               case 19 -> 6;
               case 20 -> 32;
               case 21 -> 63;
               case 22 -> 5;
               case 23 -> 48;
               case 24 -> 9;
               case 25 -> 15;
               case 26 -> 42;
               case 27 -> 20;
               case 28 -> 51;
               case 29 -> 19;
               case 30 -> 58;
               case 31 -> 57;
               case 32 -> 3;
               case 33 -> 54;
               case 34 -> 44;
               case 35 -> 40;
               case 36 -> 29;
               case 37 -> 27;
               case 38 -> 55;
               case 39 -> 41;
               case 40 -> 23;
               case 41 -> 61;
               case 42 -> 35;
               case 43 -> 7;
               case 44 -> 25;
               case 45 -> 30;
               case 46 -> 62;
               case 47 -> 59;
               case 48 -> 36;
               case 49 -> 0;
               case 50 -> 24;
               case 51 -> 2;
               case 52 -> 12;
               case 53 -> 47;
               case 54 -> 13;
               case 55 -> 60;
               case 56 -> 49;
               case 57 -> 50;
               case 58 -> 28;
               case 59 -> 34;
               case 60 -> 56;
               case 61 -> 8;
               case 62 -> 43;
               default -> 37;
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

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'R' && var6 != 'J' && var6 != 204 && var6 != 201) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'i') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 206) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'R') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'J') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 204) {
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
      c[0] = "'\u001b\b\u007f?D,\u0014\u00190\\I9\u0012";
      c[1] = float.class;
      d[1] = "java/lang/Float";
      c[2] = "Z\u0007&9f}G\u0012~\u001b'p_\u0014";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = "\u0002\u0006fGm\u0017\f\u000f!Oj\fA\u000el\u000et?<0&\u0019c\u0017\u0002\u0019\u0003br\u001a_\u0006$z<\u001a9\u0006\u0002{}N\f\tp`n\u0000\fZ$X0:W\"|E0\u0000,\b\u0007ri\"*WysG6\u0017RpHu\u0014\u0015[1Xv\u0016\u0007T%Xh2Z./g2>\n/\u0001\u007fa\u0012!\u0011\nf4L:\"z\u0018^";
      c[5] = "8\u000e\u0014\bhA6\u0007S\u0000oZ{\u0006\u001eAHv\u0013\u0012W77\u0018e(\u0002$wZ\u0016\u0004q'hZ&8M\fV\u001b\u0004R`Ve\u0016\u001b\u0002i7Q\\\u0012!|SM_'SN Lw>\u001bQR``d\t\\\u0010qc;\b{\u0004Gkd/q\u0017Nw9\u001brTUvfYW=xk\u0007'J\u000buZ??X\u0002H";
      c[6] = "E]\u0015R!u0p\bGyWq}\u0010Al";
      c[7] = ">y\"b\u0007x5v3-fv>}7w";
      c[8] = "\\G<=Y\b\nQ>[F\u0013\u001d.bdD\u0000\u0006C)=]Dm\u0017d<Y\u0011\u0000\\=%\u001dzT\u0011<!H\u0017\u001fH%e#";
      c[9] = "\u007f\u0001CLIX~@\u000bU%Y+\u0003rS]V/\u007f\u0001N\\\nz\u001eK\rI]F";
      c[10] = "P5III\u0000\bb\n\u000fq\bG#EO\u0000\u0002&_\fh\u0000\"\u00174iV\b2P?QR\u0014\u0012[S|M\u0018\u0014REZS6\u001c/F\fPO=\"eIb0\n\u0006D\ftK=[pj\u0002\u0015\u0001\u0005^L\n\u0013S\tpX\b-\u000f\u0011f\fv!\u0000Tpj`5 &fEK\nS\rD\u000fbA2ZA\u00072MWZoQ\b\u000b\u0015\u001927\u000bN\n\u0011dZ@\u0017\u0013U\u000f\u000bOM\u001c\nbUH\u000b\u000fk";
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
            "me/mioclient/m$$pGSSn3gomzKHvb0elP8bVeJQy6cj8Jjxc9lr4B8A4o4xCkOXmZE41YCNx18bqlz8yrrnh7mrlJ5MgM6FeLIUejNrBL04UA22Z$1"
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
               var21 = f(505101265854636L);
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
               var21 = f(505101265854636L);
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               var10 = f(505101265854636L);
            }
         }
      }
   }

   @Override
   public Color[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI var1, float var2
   ) {
      Color[] var3 = b<"i">(m$$4nmTkPPpubGhvc5iaXuOimETFtMyYVoyiJzzJWPWD79TB4XFqahx3ayybEcQxps6sCxOVZjzZ8pmhJFcklCw1mFUltDoBkM99, var1, var2, 707194958872168L);
      Color[] var4 = new Color[]{
         new Color(0.8F, 0.0F, 0.0F, b<"i">(var3[0], 641294883251160L) / 255.0F), new Color(0.8F, 0.0F, 0.0F, b<"i">(var3[1], 641294883251160L) / 255.0F)
      };

      try {
         if (var2 <= 0.8F) {
            return var4;
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      var2 = (0.2F - (1.0F - var2)) / 0.2F;
      float var5 = b<"Î">(0.8F - var2, 0.0F, 575711580019840L);
      return new Color[]{
         new Color(var5, var2 * 0.8F, 0.0F, b<"i">(var3[0], 641294883251160L) / 255.0F),
         new Color(var5, var2 * 0.8F, 0.0F, b<"i">(var3[1], 641294883251160L) / 255.0F)
      };
   }
}
