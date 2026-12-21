package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM;
import net.minecraft.block.Block;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;

enum m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW$4 {
   public static final Object[] c = new Object[7];
   public static final String[] d = new String[7];

   public m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW$4(String var3) {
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
               case 0 -> 0;
               case 1 -> 42;
               case 2 -> 46;
               case 3 -> 57;
               case 4 -> 21;
               case 5 -> 23;
               case 6 -> 36;
               case 7 -> 32;
               case 8 -> 29;
               case 9 -> 38;
               case 10 -> 10;
               case 11 -> 43;
               case 12 -> 11;
               case 13 -> 63;
               case 14 -> 13;
               case 15 -> 51;
               case 16 -> 62;
               case 17 -> 53;
               case 18 -> 54;
               case 19 -> 60;
               case 20 -> 15;
               case 21 -> 44;
               case 22 -> 37;
               case 23 -> 14;
               case 24 -> 9;
               case 25 -> 17;
               case 26 -> 8;
               case 27 -> 1;
               case 28 -> 39;
               case 29 -> 34;
               case 30 -> 48;
               case 31 -> 47;
               case 32 -> 16;
               case 33 -> 3;
               case 34 -> 56;
               case 35 -> 40;
               case 36 -> 30;
               case 37 -> 59;
               case 38 -> 27;
               case 39 -> 6;
               case 40 -> 22;
               case 41 -> 12;
               case 42 -> 24;
               case 43 -> 49;
               case 44 -> 33;
               case 45 -> 19;
               case 46 -> 7;
               case 47 -> 58;
               case 48 -> 2;
               case 49 -> 55;
               case 50 -> 18;
               case 51 -> 35;
               case 52 -> 61;
               case 53 -> 4;
               case 54 -> 28;
               case 55 -> 50;
               case 56 -> 45;
               case 57 -> 26;
               case 58 -> 52;
               case 59 -> 41;
               case 60 -> 25;
               case 61 -> 31;
               case 62 -> 20;
               default -> 5;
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
         if (var6 != 170 && var6 != 203 && var6 != 192 && var6 != 'o') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'G') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 238) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 170) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 203) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 192) {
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
      c[0] = "Wu\u001fL]nY|XDZu\u0014}\u0015\u0005[{\\G]BV8\u000b[\u0003Y\u0000hsjkUqM|G\u0007B\\YW][bVBS|wO[nOgbi\u0001@\n$bj}4~vi\u0017w7t\\\u0000K\u0002[XA\u0001gf2\\xVV_eWY[`\u0000lUiBTMN]!{C\u007fw{x[wc";
      c[1] = "uD\u0018&\r'uD\u000fz\u0001(o\u000f\u000fd\u0001=h~^;Sv";
      c[2] = "l|a\u0001l\u0014l|v]`\u001bv7vC`\u000eqF'\u001d5E";
      c[3] = "\u0012Q,B>F\u001cXkJ9]QY&\u000b:\u001c;]z\u001b\u000fE(AP\u0017gQNvQM\u0006h'\u0005H\u001ao|;Sni\u001d\u001e6evW9dGQIJ\u001ds\u001aEa\u007fgC:U{\u001a<D)\\3Xg\u001f6LQ\u0019#f%PpVo}\u0012\u0006KD\u0010\\>\u0003D~$d>wU`\u001d\u0018ICx]\u001a";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = "\u0015\u0015{\u001d\u0018D\u001e\u001ajRyJ\u0015\u0011n\b";
      c[6] = "q\u001291`N|\u0014+\\5\u001a<\f9-?{@E\u001e-\u001fJ+  %\u000f\r \u0018$9/\u0006L5;5)\u000fZ\u0013%\u001b!rYE&b\u0000\u007fz\u0000\u0014\u001d7[[E\u0002f\u0000\u0006o#t8<XA\u0005|>nTo\u0011~\u00002LyE\u0000\f=\to#\u0016\u0018\u001d{y\f='nP[F\u0014l\u000f\u0007^NDekWr\u0019)1/\u0007j~}:4Ui\u0015u90U\u0010D$ba\u000f}\u0010)2o6+B=6 \nz\u00008:P";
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
            "me/mioclient/m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW$4"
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
               var21 = f(405933306474191L);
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
               var21 = f(405933306474191L);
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
               var10 = f(405933306474191L);
            }
         }
      }
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos var1, Block var2, m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM var3
   ) {
      try {
         if (!b<"G">(m$$Vba3dk6xi2ke4rVJ1LukZCbjIWykWJCRQSUOUKwWzQ56HnrvHvEaw8AKQBUubOVwGNH8nlFwU1a9jYNz4ZyFvh2r6PdD7Ma4C, var1, var2, var3, 447067724171769L)) {
            return true;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      return false;
   }
}
