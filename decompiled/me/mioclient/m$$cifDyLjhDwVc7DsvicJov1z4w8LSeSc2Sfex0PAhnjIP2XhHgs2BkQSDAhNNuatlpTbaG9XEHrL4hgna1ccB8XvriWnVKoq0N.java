package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N.1;
import me.mioclient.m..cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N.2;

public enum m$$cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N {
   m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82,
   m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S;

   public static final Object[] b = new Object[8];
   public static final String[] c = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[2];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$gbPXOVrVgACOTV8zEpFXDTyIn97VO2i4FmnUlaECuWCE57Y7tvsYf0BvRfMxPYXqwwjXp6dzFKrsWmDY2wx0R88rre6jRA4jQ<"vF2mznEp4oHL4IolmPYV",1285407226>())
         .length();
      char var2 = 3;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 24;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 24;
               var10006 = var6;
            } else {
               var13 = 24;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 24;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 14;
                  case 1 -> 20;
                  case 2 -> 106;
                  case 3 -> 118;
                  case 4 -> 127;
                  case 5 -> 116;
                  default -> 103;
               });
               var6++;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var16 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var16 = var13;
                  var10006 = var6;
               }
            }
         }

         String var15 = new String(var10002).intern();
         byte var10 = -1;
         var0[var4++] = var15;
         if ((var1 += var2) >= var5) {
            m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 = new 1(var0[0], 0);
            m$$nzR3wXErOwP5iHDKzPT3jmlGr1Yaslxb7NBs2Lp69aJ7ToKjT9binuwLUi7gNokYiLO7NyMw6xaWma9uJniZVXR081lDCwW6S = new 2(var0[1], 1);
            return;
         }

         var2 = var3.charAt(var1);
      }
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = b[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(c[var2]);
            b[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field b(Class var0, String var1, Class var2) {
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

   public static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = b[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = c[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               b[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     b[var2] = var11;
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
               var10 = b(365244935744266L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = b[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = c[var2];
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
               b[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(365244935744266L);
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
                     b[var2] = var17;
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
               var21 = b(365244935744266L);
            }
         }
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 's' && var6 != 194 && var6 != 222 && var6 != 170) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 227) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 163) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 's') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 194) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 222) {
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (c[var2] != null) {
         return var2;
      } else {
         Object var3 = b[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 29;
               case 2 -> 35;
               case 3 -> 54;
               case 4 -> 38;
               case 5 -> 24;
               case 6 -> 25;
               case 7 -> 39;
               case 8 -> 44;
               case 9 -> 11;
               case 10 -> 18;
               case 11 -> 10;
               case 12 -> 51;
               case 13 -> 56;
               case 14 -> 62;
               case 15 -> 13;
               case 16 -> 5;
               case 17 -> 20;
               case 18 -> 59;
               case 19 -> 34;
               case 20 -> 61;
               case 21 -> 23;
               case 22 -> 9;
               case 23 -> 36;
               case 24 -> 31;
               case 25 -> 0;
               case 26 -> 33;
               case 27 -> 15;
               case 28 -> 22;
               case 29 -> 28;
               case 30 -> 4;
               case 31 -> 32;
               case 32 -> 26;
               case 33 -> 45;
               case 34 -> 42;
               case 35 -> 63;
               case 36 -> 30;
               case 37 -> 46;
               case 38 -> 52;
               case 39 -> 8;
               case 40 -> 3;
               case 41 -> 14;
               case 42 -> 21;
               case 43 -> 41;
               case 44 -> 50;
               case 45 -> 7;
               case 46 -> 37;
               case 47 -> 57;
               case 48 -> 53;
               case 49 -> 19;
               case 50 -> 43;
               case 51 -> 49;
               case 52 -> 27;
               case 53 -> 60;
               case 54 -> 12;
               case 55 -> 58;
               case 56 -> 2;
               case 57 -> 16;
               case 58 -> 6;
               case 59 -> 1;
               case 60 -> 55;
               case 61 -> 47;
               case 62 -> 17;
               default -> 40;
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

            c[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$cifDyLjhDwVc7DsvicJov1z4w8LSeSc2Sfex0PAhnjIP2XhHgs2BkQSDAhNNuatlpTbaG9XEHrL4hgna1ccB8XvriWnVKoq0N"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      b[0] = "C\u0014pNN\u000bH\u001ba\u0001%\t\\\u0018";
      b[1] = "\\\u0016E7)-W\u0019TxD-W\u0004@";
      b[2] = "t\u001aQ\b\\\u001d\u007f\u0015@G!\u0005l\u0012I\u000e";
      b[3] = "|F6\u001d\u0002\u007frOq\u0015\u0005d?N<T\bywga<\u0001xUTN\u0013\\TbUq\u0013!\u007fg\u0012bD\u001c(]p}#\b\"BE}\b[@PKv\u001a\"@#{p8\fc#as!8TPKV>\u001eqeOh$\tqV\u001a@5#b]\u0017p\u0017\u0005q @{2SHgQq'\u0005FZLi@%";
      b[4] = "do}-\u0007\u001cVLs$@\u0014QW>%\rU\\Jv\fP=UKT?\u007f\u0012\bgc>@\u0012uLfySEH\u001b\\\u001bL\"\\\u0011C.L\t\u000fsQ G\u001bvs\"\u0010A9XP\"\nB lgQ g?JBd$Y%]BWqq4wQ\\|A\u0016QB!+J3\u0007{f:@&Qu['XAq\u0018";
      b[5] = "\u000e\u0000e\u0019\u001a\u0004\u0005\u000ftV{\n\u000e\u0004p\f";
      b[6] = "L\u0016J?V\u0016\u0016KE})\rZ\\u~U'?\u0013q-qT\u000b\u0002U\u0002sQ?)]\fY\u0005\u0013\u000e]'M\f\b\u001dKyO#7\u001fH\u001cb#0\u0012Q\tE$\u0017?w(gU;\u0019i)d9./s\u0001R\u0017\u000e9\u000b=U+\r1K\u000b\u0011PH>R\u0003SW\u0017\nj8s\u0013\u0013<Nrq\u0015?\u000buB\u0012X\u001d\f]\"USN\u00124";
      b[7] = "\u000fF\bmx~X\u001a\u0016Piz\u0002\u0006\u001c\u0017y\u0013_C\u0000=.)\u001a\u000b\t0\u0017*\u001d\u0014\u001d1~#\u0002\u0015\u0013P~.\u001fF\u001e=)r\u0001{";
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 var1
   ) {
      return false;
   }

   public static String m$$gbPXOVrVgACOTV8zEpFXDTyIn97VO2i4FmnUlaECuWCE57Y7tvsYf0BvRfMxPYXqwwjXp6dzFKrsWmDY2wx0R88rre6jRA4jQ(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-92, -76, -21, -69, 82, -57, 79, -123, 50, -95, 36, -46, -51, -50, -128, -71};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 16];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
