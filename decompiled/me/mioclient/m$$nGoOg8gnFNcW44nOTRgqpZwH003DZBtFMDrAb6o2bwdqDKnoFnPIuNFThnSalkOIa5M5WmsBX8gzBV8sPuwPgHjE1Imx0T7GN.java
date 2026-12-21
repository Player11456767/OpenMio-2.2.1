package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.util.InvalidIdentifierException;

public interface m$$nGoOg8gnFNcW44nOTRgqpZwH003DZBtFMDrAb6o2bwdqDKnoFnPIuNFThnSalkOIa5M5WmsBX8gzBV8sPuwPgHjE1Imx0T7GN {
   Object[] E = new Object[8];
   String[] F = new String[8];

   static {
      a();
   }

   static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = E[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(F[var2]);
            E[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field b(Class var0, String var1, Class var2) {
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

   static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = E[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = F[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               E[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     E[var2] = var11;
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
               var10 = b(227418305770605L);
            }
         }
      }
   }

   static InvalidIdentifierException f(InvalidIdentifierException var0) {
      return var0;
   }

   static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = E[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = F[var2];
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
               E[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(227418305770605L);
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
                     E[var2] = var17;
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
               var21 = b(227418305770605L);
            }
         }
      }
   }

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 245 && var6 != 193 && var6 != 239 && var6 != 251) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 219) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 230) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 245) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 193) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 239) {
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

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$nGoOg8gnFNcW44nOTRgqpZwH003DZBtFMDrAb6o2bwdqDKnoFnPIuNFThnSalkOIa5M5WmsBX8gzBV8sPuwPgHjE1Imx0T7GN"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (F[var2] != null) {
         return var2;
      } else {
         Object var3 = E[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 53;
               case 2 -> 4;
               case 3 -> 34;
               case 4 -> 26;
               case 5 -> 50;
               case 6 -> 62;
               case 7 -> 17;
               case 8 -> 44;
               case 9 -> 40;
               case 10 -> 48;
               case 11 -> 7;
               case 12 -> 37;
               case 13 -> 58;
               case 14 -> 41;
               case 15 -> 12;
               case 16 -> 29;
               case 17 -> 16;
               case 18 -> 24;
               case 19 -> 3;
               case 20 -> 13;
               case 21 -> 35;
               case 22 -> 2;
               case 23 -> 27;
               case 24 -> 21;
               case 25 -> 5;
               case 26 -> 57;
               case 27 -> 61;
               case 28 -> 0;
               case 29 -> 11;
               case 30 -> 9;
               case 31 -> 28;
               case 32 -> 45;
               case 33 -> 47;
               case 34 -> 56;
               case 35 -> 54;
               case 36 -> 33;
               case 37 -> 30;
               case 38 -> 14;
               case 39 -> 15;
               case 40 -> 55;
               case 41 -> 46;
               case 42 -> 42;
               case 43 -> 51;
               case 44 -> 6;
               case 45 -> 59;
               case 46 -> 63;
               case 47 -> 19;
               case 48 -> 25;
               case 49 -> 31;
               case 50 -> 38;
               case 51 -> 18;
               case 52 -> 8;
               case 53 -> 20;
               case 54 -> 39;
               case 55 -> 36;
               case 56 -> 32;
               case 57 -> 49;
               case 58 -> 22;
               case 59 -> 10;
               case 60 -> 1;
               case 61 -> 60;
               case 62 -> 23;
               default -> 43;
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

            F[var2] = new String(var10);
            return var2;
         }
      }
   }

   static void a() {
      E[0] = "3\\N)wT=U\t!pOpTD`p|1v\u0007|yU\u0018w\u0003\u0013*\u000f0v4\u0016yJ.c\u0017\f.\u000bm}:\u0006j}\u0013}\u0012\u0005|\r1\u000b\u00023zJ\u001ar\u000e+XU\u000ep\u0015\nXo6W3%rP\u0011p\u0001qS\u000e\tT\u0013\u0006F\u00039C\"\u0012&H\u000eL\u0017\u0014ys4|Q\rsCnmW\u0003P";
      E[1] = boolean.class;
      F[1] = "java/lang/Boolean";
      E[2] = void.class;
      F[2] = "java/lang/Void";
      E[3] = "\",~!x7)#on\u00199\"(k4";
      E[4] = "<#\u00157Td,oQS\bw*vE7\t\u0016hfAh\u001d}7$S.d";
      E[5] = "\u0012D+9\u0005\u0005\u0002\bo]T\f#\u001f~2Q\u001a\u0013x(`_\t\u0015\u0004)$\u000e\u0010\u007f";
      E[6] = "(\u00023LR\u00118Nw(\u000f\u0005,TmEbZ<P2Q\t\u0005~Bt(";
      E[7] = "QOaI04A\u0003%-ej\u0010\u0014\u001b`r\rl2$m:\u0005v\u0014\u000bvG?Y\u0003*Q<\u0007N\u001e\u0003hL\nU#\u0007NE9s3bKc#l>6s^y\u0006:=Q{\u001aq\u0019\u0019\u007f_'\u00071\u0003Ic\u0000e\u000f4mF\u0014\u0002(#S;;Q\u001a\u0016\u001cA\"\rI8A~\u0004[=g\u0010<6\\,[\u0014y(\u0007\n0K;:As";
   }

   void enable();

   void disable();

   default void m$$oHEzCXIwH2KBoXSOqmxyt4IzePMDDaXTkMwGH1nkmXEeVV72AntsTEbJZWi3JPlkNQtgHNZ6Spv3ueaE9Il92kdvJoF454xhW() {
      try {
         if (a<"Û">(this, 413448925586184L)) {
            a<"Û">(this, 303031824237368L);
            return;
         }
      } catch (InvalidIdentifierException var1) {
         throw f(var1);
      }

      a<"Û">(this, 466048074877977L);
   }

   default void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(boolean var1) {
      try {
         if (a<"Û">(this, 413448925586184L) != var1) {
            a<"Û">(this, 561826548161017L);
         }
      } catch (InvalidIdentifierException var2) {
         throw f(var2);
      }
   }

   boolean isToggled();
}
