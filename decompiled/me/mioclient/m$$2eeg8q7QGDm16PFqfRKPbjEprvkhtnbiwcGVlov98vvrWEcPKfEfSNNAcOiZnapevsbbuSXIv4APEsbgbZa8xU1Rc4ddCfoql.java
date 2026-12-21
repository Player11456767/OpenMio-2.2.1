package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..PasZr49awH4pfQqUtwPhNRDkG1vaiI0lXVAviy2utkJeNirrfVxbEu1mzxXnXY6IVgFFk2gZAVDxXXDau4XqwVjEv0QBbsMNt;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;

public interface m$$2eeg8q7QGDm16PFqfRKPbjEprvkhtnbiwcGVlov98vvrWEcPKfEfSNNAcOiZnapevsbbuSXIv4APEsbgbZa8xU1Rc4ddCfoql {
   Object[] a = new Object[8];
   String[] b = new String[8];

   static {
      a();
   }

   static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = a[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(b[var2]);
            a[var2] = var3;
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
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
               var10 = b(348121510476924L);
            }
         }
      }
   }

   static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(348121510476924L);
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
               var21 = b(348121510476924L);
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

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'o' && var6 != 229 && var6 != 'b' && var6 != 'x') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 224) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 244) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'o') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 229) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'b') {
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

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (b[var2] != null) {
         return var2;
      } else {
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 49;
               case 2 -> 2;
               case 3 -> 26;
               case 4 -> 53;
               case 5 -> 33;
               case 6 -> 16;
               case 7 -> 55;
               case 8 -> 14;
               case 9 -> 60;
               case 10 -> 35;
               case 11 -> 12;
               case 12 -> 6;
               case 13 -> 52;
               case 14 -> 8;
               case 15 -> 31;
               case 16 -> 11;
               case 17 -> 5;
               case 18 -> 0;
               case 19 -> 32;
               case 20 -> 1;
               case 21 -> 28;
               case 22 -> 37;
               case 23 -> 10;
               case 24 -> 22;
               case 25 -> 3;
               case 26 -> 15;
               case 27 -> 61;
               case 28 -> 23;
               case 29 -> 57;
               case 30 -> 48;
               case 31 -> 47;
               case 32 -> 7;
               case 33 -> 62;
               case 34 -> 42;
               case 35 -> 59;
               case 36 -> 30;
               case 37 -> 63;
               case 38 -> 44;
               case 39 -> 24;
               case 40 -> 18;
               case 41 -> 4;
               case 42 -> 25;
               case 43 -> 17;
               case 44 -> 19;
               case 45 -> 13;
               case 46 -> 21;
               case 47 -> 45;
               case 48 -> 27;
               case 49 -> 34;
               case 50 -> 38;
               case 51 -> 51;
               case 52 -> 46;
               case 53 -> 41;
               case 54 -> 36;
               case 55 -> 39;
               case 56 -> 54;
               case 57 -> 29;
               case 58 -> 40;
               case 59 -> 43;
               case 60 -> 9;
               case 61 -> 50;
               case 62 -> 20;
               default -> 56;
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

            b[var2] = new String(var10);
            return var2;
         }
      }
   }

   static void a() {
      a[0] = "z,%+l\u0002t%b#k\u00199$/bU\fd\u0013yr<\f`\u0001?6c<f\u001c\u007f1U\u0005Y\u001bO-B\\a(b\u000f5\u0001O\u001fJ0l\u0014%<\u007f-O\bY y4c;o+N34\u0000m1S(]4!\u0000]!C+|{l\u001cD;S1S\u001eA\fb}S7r;}\f}vT/u:F\bq";
      a[1] = "\u0013L-U\u0012m\u001dEj]\u0015vPD'\u001cIg\u001bN;ILS9mn\tMR8Xej0R\u001cCFH\tt\u0015AwV\u0019k\tJDn\u0017m\b\u0010;N\rp)l`h0d;OPv5C\u001dfjb\u0015c\u000eLuK\u0019`\u000bz[q\r6?yFK\u0019e\u001csb\u0000\u0003WO{`\f\u001ff=OlI\u0017";
      a[2] = "@/\u0013\u0015\u0016n@/\u0004I\u001aaZd\u0004W\u001at]\u0015Q\u000fB7";
      a[3] = "\u000e0Y\u0002\u00016\u000e0N^\r9\u0014{N@\r,\u0013\n\u001f\u0014_h";
      a[4] = "\u001eWN#w1\u0015X_l\u0016?\u001eS[6";
      a[5] = "?\u0001y]?W!Ia:>L)TkS?@2\u0004~:a\u001c~\u001b*]e@>I\u0013";
      a[6] = "St_>C@M<GYB[E!N%@@KbXY\u001eUXb\u000e)IV\u001bm5";
      a[7] = "\tG\u0018\b*\t\u000f\u001c\rq~\u0017\fQ\u001b\u0018g\u001fk\f\u000e\u001b|\u0012\u0011\u0012F\u0003\u001b";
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
            "me/mioclient/m$$2eeg8q7QGDm16PFqfRKPbjEprvkhtnbiwcGVlov98vvrWEcPKfEfSNNAcOiZnapevsbbuSXIv4APEsbgbZa8xU1Rc4ddCfoql"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static PaletteStorage m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(PalettedContainer var0) {
      return a<"à">(
         a<"à">((PasZr49awH4pfQqUtwPhNRDkG1vaiI0lXVAviy2utkJeNirrfVxbEu1mzxXnXY6IVgFFk2gZAVDxXXDau4XqwVjEv0QBbsMNt)var0, 528636229444788L), 477091579109701L
      );
   }

   static Palette m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(PalettedContainer var0) {
      return a<"à">(
         a<"à">((PasZr49awH4pfQqUtwPhNRDkG1vaiI0lXVAviy2utkJeNirrfVxbEu1mzxXnXY6IVgFFk2gZAVDxXXDau4XqwVjEv0QBbsMNt)var0, 528636229444788L), 390190903473339L
      );
   }

   PaletteStorage mio$storage();

   Palette mio$palette();
}
