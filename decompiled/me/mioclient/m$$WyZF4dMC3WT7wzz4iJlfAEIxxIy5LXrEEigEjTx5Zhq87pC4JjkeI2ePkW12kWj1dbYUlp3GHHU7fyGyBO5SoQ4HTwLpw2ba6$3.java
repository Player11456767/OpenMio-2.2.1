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
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import net.minecraft.util.InvalidIdentifierException;

enum m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$3 {
   public static final Object[] a = new Object[20];
   public static final String[] d = new String[20];

   public m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$3(String var3) {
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
               case 0 -> 20;
               case 1 -> 3;
               case 2 -> 29;
               case 3 -> 47;
               case 4 -> 43;
               case 5 -> 24;
               case 6 -> 4;
               case 7 -> 63;
               case 8 -> 42;
               case 9 -> 59;
               case 10 -> 58;
               case 11 -> 14;
               case 12 -> 34;
               case 13 -> 51;
               case 14 -> 9;
               case 15 -> 8;
               case 16 -> 53;
               case 17 -> 50;
               case 18 -> 49;
               case 19 -> 41;
               case 20 -> 54;
               case 21 -> 44;
               case 22 -> 10;
               case 23 -> 2;
               case 24 -> 17;
               case 25 -> 57;
               case 26 -> 25;
               case 27 -> 31;
               case 28 -> 23;
               case 29 -> 61;
               case 30 -> 52;
               case 31 -> 7;
               case 32 -> 12;
               case 33 -> 48;
               case 34 -> 22;
               case 35 -> 33;
               case 36 -> 55;
               case 37 -> 21;
               case 38 -> 32;
               case 39 -> 36;
               case 40 -> 46;
               case 41 -> 0;
               case 42 -> 15;
               case 43 -> 39;
               case 44 -> 18;
               case 45 -> 62;
               case 46 -> 5;
               case 47 -> 1;
               case 48 -> 19;
               case 49 -> 38;
               case 50 -> 40;
               case 51 -> 35;
               case 52 -> 45;
               case 53 -> 56;
               case 54 -> 27;
               case 55 -> 16;
               case 56 -> 26;
               case 57 -> 37;
               case 58 -> 30;
               case 59 -> 11;
               case 60 -> 60;
               case 61 -> 28;
               case 62 -> 13;
               default -> 6;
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
         if (var6 != '$' && var6 != 234 && var6 != 'F' && var6 != 203) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 226) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 204) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == '$') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 234) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'F') {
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
      a[0] = "\u0001}Z@\u0016\u000b\nrK\u000fq\t\u001fyKDJ";
      a[1] = int.class;
      d[1] = "java/lang/Integer";
      a[2] = "Z\u001cR*\niD\u0014HehuC\t";
      a[3] = "b\u0001\u000e>\\Mi\u000e\u001fq=Cb\u0005\u001b+";
      a[4] = "n\n^G\u000f\u0011`\u0003\u0019O\b\n-\u0002T\u000e1\u0007Y)DN+=08$\u001d\u0011\u0004y[\u0019`\n\u0018B*9R\u001e7zZ<r\u0014;F\u0006\u0017o\f*{Z*B\u0017F4\u001f3\u001e,\u0014h\n9\u0018\u0003.h8A\u0018\r)i^\u0014H?+o\u001fCm.6VX\u0016S!\u0007A Ey\t/7'$]*\u000et]\u0012KP";
      a[5] = float.class;
      d[5] = "java/lang/Float";
      a[6] = "D\u0002&\u001d\u001b\u000bO\r7Rf\u001e]\u00175\u0011";
      a[7] = long.class;
      d[7] = "java/lang/Long";
      a[8] = "\u0010Y7j^\u001f\u001ePpbY\u0004SQ=#Z\u0017\u0017\u000buHp\u001a\u001fRIlP50]{FR\u001c5HHO_\u001c3oRj\u0003\u0002?\u000b|wg\u001f\u001aV_aZ\u0018\u001exJv\u00024\u0012T/QdIExwT\u000f\u001a\nhl0QAD\r]h~D\b\nkc_\u0003\u000eDh\u007fc\u0016\b~Wvo\t4_pA\u0002";
      a[9] = "nnF%\u0002\u001feaWjn\u001ckcU%B";
      a[10] = boolean.class;
      d[10] = "java/lang/Boolean";
      a[11] = ".g\u0003q@9%h\u0012>#40n";
      a[12] = double.class;
      d[12] = "java/lang/Double";
      a[13] = "AQ3\\\u0003(OE4$X-Tw;@D&(VhD\u0006(\u0016M Y9";
      a[14] = "7\u001f`uJt<Cs0%*`Z\u001er\u001f%2E iW8\r\u001ct`Bt`HboYE";
      a[15] = "^O\u0005=h/\u0004\u0011\u0017)\u0012'I\r6\u000e*\u001dTx\nwq$/L\u00050{$\u0014\\<-s\b?L\\>n.\u001cf\u001c\u0012\\,\fG4|+\u007f\u0015~\\\u001dv\u0003\u0000P\t\u0007^\u000e&~1\u0013V'[n\u00017)\u0006.P]tk<=~1\u0014u\t\u000fD\f3{?Y\u001b!r^#ZH\u001e0x=\u0017h&L)$_\u0011Q&~,]\u0010l";
      a[16] = "$>\u0017\u0018,Nt8C\u001dTYw~$\n0Kw\u0002@\t9Q+o\u0014\u001f6J\u001a";
      a[17] = "\u001cH\u0007r\u0017u\u001c\u0006\u0001svrEP[\u007f\u001f~|^[o\u001b\u0018\u001dX\u0004kKr\u0018TFlv";
      a[18] = "zw`lh?vn:b\n8;q\u007fdl/\u001aj`dO2\"odr\nn)e?qj+)wi\t";
      a[19] = "UV+^&r]U+BA`\u0001\u000e0DA>\u000b\u0015)B\"l\u0019\u0016/>q`\u0019\u0017+]#r\u001a\u0011W";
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
            "me/mioclient/m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$3"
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
               var21 = f(235302031840601L);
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
               var21 = f(235302031840601L);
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
               var10 = f(235302031840601L);
            }
         }
      }
   }

   public Color m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$zqZ6ERKL8aNGtzuf4dz8cXvw1rv61SI8tVP4RFCtUjd1oOwgjk4FRksEeuka79ESNZP2gjSkdVXIgTFoS1Tpsem3IMKZ4Ul4q var1, float var2
   ) {
      int var3 = b<"â">(
         (Integer)b<"â">(var1.m$$ld5JaWDgZrAqTjHd1i1Z597vSSBv1XMP9LluflMABC8eRufEyGyPHoYVfKpatVFOdCOFi2IFhMB1ptUN9OhxLN6SkF2MFZRIJ, 1180475024703328L),
         922031526228469L
      );
      int var4 = b<"â">(
         (Integer)b<"â">(var1.m$$6gpx1Wavx1AeLF0aHVRJFlpo82e48UwF3mLOUlFy1NsAno5Dm5XpkrFmCxRR9Adqn1WtD7vfBVZcdPjVIBkhINYPaEyd6w7bB, 1180475024703328L),
         922031526228469L
      );
      float var5 = 1.0F / var4;
      int var6 = (int)(
         (float)(
               b<"Ì">(1283655226397180L)
                  / b<"â">(
                     (Integer)b<"â">(
                        var1.m$$oYQHLEy9JoxFXMEZxz9tE0RnqsS52pDaxb1EBsxI56nCeZnpQRa1HIAWxRYv7JYpAGpOKRP9710ohmZUvszjYzfRwRLDpMxeC, 1180475024703328L
                     ),
                     922031526228469L
                  )
                  % (var3 * var4)
            )
            + var2 / b<"Ì">(1055547519784669L)
      );
      int var7 = (int)b<"Ì">(var6 * var5, 1372117999398038L);
      if (var7 < 0) {
         var7 = 0;
      }

      try {
         if (b<"â">(
            (Boolean)b<"â">(var1.m$$bUpxdoHPm72pgGFlI6uAu2StfjWVB6M0dXJPfd5Eo88TUqByl7SvTzQ6u3RIHACrNscLgnJOu00dl0thg46r5rydOKxW3DqxP, 1180475024703328L),
            1212342768554937L
         )) {
            return g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               (Color)b<"â">(
                  (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)b<"â">(
                     var1.m$$p8XG8fmE3orEWlIwznkmXHh3UdO5m4KrpG4Fe6G8Pb07XjQDyGn7e6Kky7RQ7alI5t2kdadZFVpDCrCDxtW21xyTasVEOQF85, var7 % var3, 1051351939389262L
                  ),
                  1180475024703328L
               ),
               (Color)b<"â">(
                  (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)b<"â">(
                     var1.m$$p8XG8fmE3orEWlIwznkmXHh3UdO5m4KrpG4Fe6G8Pb07XjQDyGn7e6Kky7RQ7alI5t2kdadZFVpDCrCDxtW21xyTasVEOQF85,
                     (var7 + 1) % var3,
                     1051351939389262L
                  ),
                  1180475024703328L
               ),
               1.0F - (var6 * var5 - var7)
            );
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }

      return (Color)b<"â">(
         (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)b<"â">(
            var1.m$$p8XG8fmE3orEWlIwznkmXHh3UdO5m4KrpG4Fe6G8Pb07XjQDyGn7e6Kky7RQ7alI5t2kdadZFVpDCrCDxtW21xyTasVEOQF85, var7 % var3, 1051351939389262L
         ),
         1180475024703328L
      );
   }
}
