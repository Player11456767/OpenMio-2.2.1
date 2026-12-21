package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import net.minecraft.util.InvalidIdentifierException;

enum m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2 {
   public boolean m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT;
   public static final Object[] a = new Object[13];
   public static final String[] d = new String[13];

   public m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2(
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
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 47;
               case 2 -> 11;
               case 3 -> 0;
               case 4 -> 46;
               case 5 -> 22;
               case 6 -> 54;
               case 7 -> 36;
               case 8 -> 29;
               case 9 -> 25;
               case 10 -> 10;
               case 11 -> 20;
               case 12 -> 28;
               case 13 -> 62;
               case 14 -> 38;
               case 15 -> 4;
               case 16 -> 13;
               case 17 -> 61;
               case 18 -> 52;
               case 19 -> 12;
               case 20 -> 32;
               case 21 -> 16;
               case 22 -> 45;
               case 23 -> 2;
               case 24 -> 37;
               case 25 -> 33;
               case 26 -> 5;
               case 27 -> 6;
               case 28 -> 60;
               case 29 -> 57;
               case 30 -> 55;
               case 31 -> 63;
               case 32 -> 8;
               case 33 -> 39;
               case 34 -> 7;
               case 35 -> 34;
               case 36 -> 24;
               case 37 -> 44;
               case 38 -> 26;
               case 39 -> 21;
               case 40 -> 49;
               case 41 -> 31;
               case 42 -> 53;
               case 43 -> 43;
               case 44 -> 19;
               case 45 -> 1;
               case 46 -> 15;
               case 47 -> 14;
               case 48 -> 35;
               case 49 -> 18;
               case 50 -> 23;
               case 51 -> 58;
               case 52 -> 9;
               case 53 -> 48;
               case 54 -> 51;
               case 55 -> 27;
               case 56 -> 41;
               case 57 -> 40;
               case 58 -> 50;
               case 59 -> 30;
               case 60 -> 56;
               case 61 -> 3;
               case 62 -> 17;
               default -> 42;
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
         if (var6 != 'n' && var6 != 'g' && var6 != 209 && var6 != 'o') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 195) {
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
            if (var6 == 'n') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'g') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 209) {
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
      a[0] = "8rH\u001f\u0012U8r_C\u001eZ\"9_]\u001eO%H\u000e\u0005L";
      a[1] = double.class;
      d[1] = "java/lang/Double";
      a[2] = "k\u001bp-B\u0018k\u001bgqN\u0017qPgoN\u0002v!37\u0019";
      a[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      a[4] = "LVZ\u0004[wB_\u001d\f\\l\u000f^PM`PX@M=}wNwG\u0013t)B{30\u0005mBc2\u001d|^jV\u0015\n\\K\u0019dD\u0018x.nCA.@|sE'#\u0004`W@C\u0003ehwp3,vssA@\nUjBx\u00138VqK\u0003\u0013,\u0003 Xq\u0019Q}qpG!\u0003qN\u0015d8\u001af";
      a[5] = void.class;
      d[5] = "java/lang/Void";
      a[6] = "\")^\u0018pj)&OW\u0011d\"-K\r";
      a[7] = "A'mUjjO56i}lV*i\u0005O8\u0012q7i`x\u0014us\ffbGJv\u0010&>W/p\nu\u0001R30VedT)cislIv|\u0002}~\u0012J";
      a[8] = "\u0012S~\u0007.\u000e\u0014S!\u000eR\u0014FI{\u000b>&\u0011\t+Vbq\u0011_'\u0015l\u0003\u0016^wPR";
      a[9] = "VRaq\u0015\u0010PR>xi\n\u0002Hd}\u00058V\u0004;+Yo\u0004Yg&\u001b\u0004\nK<\u001a";
      a[10] = "^taZ\u000bC_\"8\f:_I6v\t^V#H[%aJ%k<.^ETQ}\u000e\u0001K#H48h\n\u0014}FYv@\u0002h\u007fY\u007fV\u001cba'\u0002B?*e\u001d\u0001h:vB\"\u0006\\T*H\u0000c\\.E]^\\{$HV\u0016\u000b\\\u000fTx]A|'@O*Cv\\%A!U\u0007\u0002UigBC[%y\u0002DY\b\u001a";
      a[11] = "o\u001e{|)ni\u001e$uUt;\u0004~p9FoH!&d\u0011=\u0015}+'z3\u0007&\u0017nk:\u001az''(-\u0011\u001e";
      a[12] = "+8{g\u001dK*n\"1,I}*OZTK.ic?RQ}V% @PtflcW[\u0010";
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
            "me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2"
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
               var21 = f(456219338979739L);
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
               var21 = f(456219338979739L);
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
               var10 = f(456219338979739L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT var1
   ) {
      try {
         if (b<"Ã">(
            RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724,
            592427272800303L
         )) {
            return;
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      double var2 = 0.04;
      if (this.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT) {
         var2 = -var2;
      }

      m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2 var10000;
      boolean var10001;
      label23: {
         try {
            b<"Ã">(var1, b<"Ã">(var1, 756473997075141L) + var2, 851266152458729L);
            b<"Ã">(
               RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                  .field_1724,
               b<"Ã">(
                  b<"Ã">(
                     RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                        .field_1724,
                     667729468404201L
                  ),
                  0.0,
                  var2,
                  0.0,
                  548483023397953L
               ),
               809487920399170L
            );
            var10000 = this;
            if (!this.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT) {
               var10001 = true;
               break label23;
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }

         var10001 = false;
      }

      var10000.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT = var10001;
   }
}
