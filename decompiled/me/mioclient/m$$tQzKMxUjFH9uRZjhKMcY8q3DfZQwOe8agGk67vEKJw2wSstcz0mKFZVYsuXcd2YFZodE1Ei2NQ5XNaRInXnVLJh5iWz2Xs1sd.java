package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import me.mioclient.m..Le6OuDRzQ4Gdhirsc7eK7I2KHNvZI2sNUF4QFiYzOYBvZwIr3buUt6R4eBBoTzLlUaV7NwsSaWbfQRaz2GLXYl1CQd3Hum868;
import me.mioclient.m..QHyUaa2Hcitfa8feJc2Fj3oklpGpecyr40YPxihZzlsR5Y0RxvQw2iUVkVkt6IhzHkrCAvL15lfq9yEChslYeBP1mOAIdlYkP;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.InvalidIdentifierException;

public interface m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd {
   List m$$bR31oBVJ6JKWVBGYi3mk0QomfuTyqHc4PJ44qfCTyC9HPHLaum2tpdVM3XSxw0d6Jrq1v8BOikfo2i0NBD1VtBEplc2OTMikv = a<"C">(
      new Le6OuDRzQ4Gdhirsc7eK7I2KHNvZI2sNUF4QFiYzOYBvZwIr3buUt6R4eBBoTzLlUaV7NwsSaWbfQRaz2GLXYl1CQd3Hum868(),
      new QHyUaa2Hcitfa8feJc2Fj3oklpGpecyr40YPxihZzlsR5Y0RxvQw2iUVkVkt6IhzHkrCAvL15lfq9yEChslYeBP1mOAIdlYkP(),
      596801497677013L
   );
   m$$xPAgWgsVZRNsGQmmJaUieSNuoLS8nuBvirud8Y4KHtb4082WIhVZkeG3GkHIJnuX4etlo80tv3oBhGo92ijd7NYO2Z28h1Uio m$$jdxOLWRdiLxftWQKUh18YcpIz0GKCyUbO1ew13bHTKSUXDAv7U8GwVoGLYxCcFvPlGJXFBp5XPWdbXAhuNbtVjnJ36nImUHBa = new m$$xPAgWgsVZRNsGQmmJaUieSNuoLS8nuBvirud8Y4KHtb4082WIhVZkeG3GkHIJnuX4etlo80tv3oBhGo92ijd7NYO2Z28h1Uio();
   Object[] c = new Object[15];
   String[] d = new String[15];

   Collection m$$UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx(String var1);

   Collection m$$oRHJQWTrcmf8p7S7OrClvPCdl9sx2m3MiyV6YTaqEn1Mg8ahUxfHzfKu1iPlYTVDBpohy3N9exkz7FvKMSZgpqJCaBMKRYLbq();

   Identifier m$$1T2Jg8gprsGse06LtWMA4GjFuoUGxXVUzhZx28fAFGvvbBAFoj7KQKibE3e2VE4vDdN48qaElXSfUqAVfltAjJkxDtckmaxjo();

   static m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Registry var0
   ) {
      Iterator var1 = a<"î">(m$$bR31oBVJ6JKWVBGYi3mk0QomfuTyqHc4PJ44qfCTyC9HPHLaum2tpdVM3XSxw0d6Jrq1v8BOikfo2i0NBD1VtBEplc2OTMikv, 956421782956752L);

      while (a<"î">(var1, 690252852983263L)) {
         m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd var2 = (m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd)a<"î">(
            var1, 1034751431795425L
         );

         try {
            if (a<"î">(a<"î">(var0, 901378193611738L), 711390297386645L).equals(a<"î">(var2, 814823449681183L))) {
               return var2;
            }
         } catch (InvalidIdentifierException var3) {
            throw b(var3);
         }
      }

      return m$$jdxOLWRdiLxftWQKUh18YcpIz0GKCyUbO1ew13bHTKSUXDAv7U8GwVoGLYxCcFvPlGJXFBp5XPWdbXAhuNbtVjnJ36nImUHBa;
   }

   static {
      a();
   }

   static InvalidIdentifierException b(InvalidIdentifierException var0) {
      return var0;
   }

   static int a(long var0) {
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
               case 0 -> 45;
               case 1 -> 41;
               case 2 -> 39;
               case 3 -> 15;
               case 4 -> 56;
               case 5 -> 17;
               case 6 -> 42;
               case 7 -> 14;
               case 8 -> 59;
               case 9 -> 36;
               case 10 -> 2;
               case 11 -> 19;
               case 12 -> 11;
               case 13 -> 51;
               case 14 -> 61;
               case 15 -> 62;
               case 16 -> 30;
               case 17 -> 3;
               case 18 -> 4;
               case 19 -> 5;
               case 20 -> 31;
               case 21 -> 22;
               case 22 -> 18;
               case 23 -> 0;
               case 24 -> 27;
               case 25 -> 53;
               case 26 -> 58;
               case 27 -> 54;
               case 28 -> 12;
               case 29 -> 7;
               case 30 -> 37;
               case 31 -> 29;
               case 32 -> 6;
               case 33 -> 10;
               case 34 -> 44;
               case 35 -> 26;
               case 36 -> 20;
               case 37 -> 57;
               case 38 -> 52;
               case 39 -> 49;
               case 40 -> 43;
               case 41 -> 47;
               case 42 -> 8;
               case 43 -> 13;
               case 44 -> 46;
               case 45 -> 1;
               case 46 -> 38;
               case 47 -> 16;
               case 48 -> 63;
               case 49 -> 21;
               case 50 -> 60;
               case 51 -> 55;
               case 52 -> 40;
               case 53 -> 25;
               case 54 -> 23;
               case 55 -> 24;
               case 56 -> 35;
               case 57 -> 9;
               case 58 -> 33;
               case 59 -> 34;
               case 60 -> 32;
               case 61 -> 50;
               case 62 -> 48;
               default -> 28;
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

   static void a() {
      c[0] = "O\u0015+\u0002`*Q\u001d1M\u00026V\u0000";
      c[1] = "t]A\u0019Pn\u007fRPV1`tYT\f";
      c[2] = "\u0019Ld)@b\u0007D~f'c\u0016_s<\u0001e";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "c]q\\\u0007Yc]f\u0000\u000bVy\u0016f\u001e\u000bC~g0AX\u0001";
      c[5] = "z.\u0002M\u0014\u0003z.\u0015\u0011\u0018\f`e\u0015\u000f\u0018\u0019g\u0014DZOZ";
      c[6] = "Y\u001fVce\u001cW\u0016\u0011kb\u0007\u001a\u0017\\*x\"N15vY\u0019r2A{^)^\u00123Co*\f\u000bKJj)e\r7k4\u0012S=\u00138;\u0005q12y>\u0004g\t\fmvCY1>TZ*G\u000f mhAm<\"ah6\u0005?\u0011<B\"\u0001\"6o^:Z\"\u0016X@9\\O\u0011YvAl\tI}h";
      c[7] = "\u0018^\tY&\u0013\u0018^\u001e\u0005*\u001c\u0002\u0015\u001e\u001b*\t\u0005dOD|B";
      c[8] = "ye:1\u001cwril\u000e\u0004!C|3j\\7'8>mc7$`kv\u0007s)gT4\u0002!|{l?\u000ewC";
      c[9] = "\\\u001f#\u0010i)^\u0003uRW;\f\u0007Z\u0004''eF Th*\u000fEb\u000f:[";
      c[10] = "e>\u0015-#?1}G [f3yM67Td4\u0014nd\u0003ewQ7'}#zM0[";
      c[11] = "-^\bbRs|\u0000\ro9{=\u0010XZ\u0003\\~\f\u000e~Ce^G\f>\u0007Zmc$O\u0005Qsr\u001cadQal?[K~CL[6WW_s\u001fxSTXr\u0006d\u0006]H\u007f\u0000lt%|\u0006?K\u0005`]P':\tgxq\u0005VbpLE(XWzmu\u0003DZn]@\ne\\wa^\u0006\u0006\u0002lmZ\u001dxDaq]a";
      c[12] = "[\u000eA}\u001cw\u0002T\u0018z$\"\u000bHEsH\u0010Z\n\u001a*\u0019G]\u000f\u001dh\\{\tLOe$";
      c[13] = "4fVyW+?j\u0000FIoc}Q:Oi\u000e>[yQ-|<G/\u0013\u0013";
      c[14] = "'{\u0018{\u000e.%gN90:sh[\u0002H;z'_f\f6}\u0018";
   }

   static Class b(long var0) {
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

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
               var10 = b(72454666292768L);
            }
         }
      }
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

   static Method d(long var0) {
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
               var21 = b(72454666292768L);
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
               var21 = b(72454666292768L);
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
         if (var6 != 'Z' && var6 != 227 && var6 != 'X' && var6 != 199) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 238) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'C') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'Z') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 227) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'X') {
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
            "me/mioclient/m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }
}
