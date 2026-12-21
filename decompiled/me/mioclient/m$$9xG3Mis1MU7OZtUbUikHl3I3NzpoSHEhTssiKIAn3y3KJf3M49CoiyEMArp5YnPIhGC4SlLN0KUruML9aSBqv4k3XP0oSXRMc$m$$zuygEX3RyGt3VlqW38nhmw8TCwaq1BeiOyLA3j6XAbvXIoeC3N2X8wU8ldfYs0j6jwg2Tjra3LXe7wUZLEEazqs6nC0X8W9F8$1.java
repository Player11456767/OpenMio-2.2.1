package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import me.mioclient.m..9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;

enum m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1 {
   public static final Object[] c = new Object[10];
   public static final String[] d = new String[10];

   public m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1(
      String var3
   ) {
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
               case 0 -> 51;
               case 1 -> 41;
               case 2 -> 23;
               case 3 -> 22;
               case 4 -> 63;
               case 5 -> 36;
               case 6 -> 21;
               case 7 -> 44;
               case 8 -> 29;
               case 9 -> 10;
               case 10 -> 39;
               case 11 -> 11;
               case 12 -> 43;
               case 13 -> 33;
               case 14 -> 12;
               case 15 -> 46;
               case 16 -> 56;
               case 17 -> 13;
               case 18 -> 35;
               case 19 -> 55;
               case 20 -> 62;
               case 21 -> 48;
               case 22 -> 9;
               case 23 -> 14;
               case 24 -> 27;
               case 25 -> 16;
               case 26 -> 2;
               case 27 -> 59;
               case 28 -> 61;
               case 29 -> 50;
               case 30 -> 30;
               case 31 -> 45;
               case 32 -> 1;
               case 33 -> 54;
               case 34 -> 24;
               case 35 -> 7;
               case 36 -> 31;
               case 37 -> 3;
               case 38 -> 18;
               case 39 -> 37;
               case 40 -> 15;
               case 41 -> 53;
               case 42 -> 57;
               case 43 -> 47;
               case 44 -> 28;
               case 45 -> 20;
               case 46 -> 5;
               case 47 -> 8;
               case 48 -> 40;
               case 49 -> 42;
               case 50 -> 0;
               case 51 -> 38;
               case 52 -> 52;
               case 53 -> 17;
               case 54 -> 32;
               case 55 -> 25;
               case 56 -> 19;
               case 57 -> 58;
               case 58 -> 6;
               case 59 -> 49;
               case 60 -> 34;
               case 61 -> 4;
               case 62 -> 60;
               default -> 26;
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
         if (var6 != 237 && var6 != 239 && var6 != 251 && var6 != 'H') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 228) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'E') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 237) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 239) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 251) {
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
      c[0] = "`\u0013d!qZ~\u001b~n\u001c@f\u001ew#+Fe\u001ca";
      c[1] = "\u001dn\u0017\r~o\u0016a\u0006B\u001fa\u001dj\u0002\u0018";
      c[2] = ">nJlcN fP#\u0001R'{";
      c[3] = "3EG\u001afv3EPFjy)\u000ePXjl.\u007f\u0001\u00072";
      c[4] = ">\u0003\u0000\u0012\u0005p>\u0003\u0017N\t\u007f$H\u0017P\tj#9F\b[";
      c[5] = "<:aF^K<:v\u001aRD&qv\u0004RQ!\u0000'[\u0000\u001a";
      c[6] = "|tIu\\\u0000|t^)P\u000ff?^7P\u001aaN\u000fh\u0006]";
      c[7] = "ms\bmw\u0016(lhlu\u001b{i\u0005ks\u001bPl\u0013k\u0014\u0006xv\u0005(r\u0017qph.p\u001f,kUtt\u0012}\r";
      c[8] = "`5^1\u0001a #Hfby7&Yh\u000eKce\u0006?^\u001c`*Ab\r};0Kmb";
      c[9] = "R}\u0000\u0003\u0017,T=EFr \u0004z\u001cZ\u001e\u0012U7B\u0006BEUfLO\u0015$P}\u000eLr~\u0012zBX\u001bxR?\u0007=";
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
            "me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1"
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
               var21 = f(80071620819366L);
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
               var21 = f(80071620819366L);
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
               var10 = f(80071620819366L);
            }
         }
      }
   }

   public List m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc var1
   ) {
      return b<"E">(
         b<"E">(
            b<"ä">(
               RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                  .field_1765,
               601978216973233L
            ),
            687146285177738L
         ),
         547498545405719L
      );
   }
}
