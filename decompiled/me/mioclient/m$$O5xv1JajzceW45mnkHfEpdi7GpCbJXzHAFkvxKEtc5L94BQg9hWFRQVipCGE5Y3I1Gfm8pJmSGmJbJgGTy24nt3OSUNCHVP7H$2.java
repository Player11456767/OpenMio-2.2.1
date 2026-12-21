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

enum m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$2 {
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] g = new Object[11];
   public static final String[] h = new String[11];

   public m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$2(String var3) {
   }

   static {
      d();
      long var0 = 5131582369049960030L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$TNWllfP09QeRXcML3VBkzeJ1JgnKNjmarXw9LFyJUHqvICfrkytxYFugI7HikcRUiYrodE9fjUYVaDhdHcLMs3alHgmcnYmj8<"BjrElLqHFFoFGDD7fbBV",1951771899>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$TNWllfP09QeRXcML3VBkzeJ1JgnKNjmarXw9LFyJUHqvICfrkytxYFugI7HikcRUiYrodE9fjUYVaDhdHcLMs3alHgmcnYmj8<"m723yIA8IFDbVPfjGztC",1635338148>()
            );
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Integer[2];
   }

   public static Class n(long var0) {
      Class var3 = null;
      int var2 = m(var0);
      Object var4 = g[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(h[var2]);
            g[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'K' && var6 != 'Q' && var6 != 202 && var6 != 220) {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'x') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'p') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'K') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'Q') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 202) {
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

   public static void d() {
      g[0] = "%:r\u001bt!%:eGx.?qeYx;8\u00001\u0001/";
      g[1] = "6(;YLI6(,\u0005@F,c,\u001b@S+\u0012~A\u0017\u0011";
      g[2] = "%s\"\u00058,.|3JD5!|5\u0006z%";
      g[3] = void.class;
      h[3] = "java/lang/Void";
      g[4] = "Kv02j5E\u007fw:m.\b~:{k\u0010CyW\u0016zi\u0016x';u\u0013Wqj*QbWkm\u000f[\u0017k+/%Q3\u0013C_iS\u0018h\"H\u00161.~$'j;5wyz\bH<mIl'k\u0019jW\u007f\u000e;0i*N=W)bKF\u001d6\u001dUYy+O6\u0014tU=A\u0019Hui\u0013E";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "\u0010\u001cs:<\u001d\u001b\u0013bu]\u0013\u0010\u0018f/";
      g[7] = "]l=p\u0015\u0010\u00072=\u0011\u001b\u0011\u001cj1})GY7j!~E\u000bf4h\u0002C\u000fu<\u0011";
      g[8] = "Ca0%H%\u0015r`*61\u0007~\nmZuEzg>\bv\u0006\u0018";
      g[9] = "+i.\u000e2\u001ay27J\u000b\u001a<~u_A2H\u0011\tm5\u0016zi \u000fT\u0012M<\u0014Nv6u\u0016\u0014R0\u0003V\u0003.{p\u0016u\u0013\u0012oM\u0018p\u0019}\nt\u0005S/\u001d^z\u001ba<<d7E^1\u0010jq\u0007V\u001crkz\u0005lo\u001fKI\u0004YmpY3CK< En%qo=^vO\u007f8\f40\u001b~,p\u000e2\u0012l<M\u000fo\u0011now\rf\u0003~RwX5@r?$\n6\u0003\u0010";
      g[10] = "\u001cD3(Lw\u001a@  5nHS?-Y\\\u001b\u0010bq\u000f\u000b\u001eK14\b1\u001cB#$5";
   }

   public static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13000;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static int m(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (h[var2] != null) {
         return var2;
      } else {
         Object var3 = g[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 57;
               case 2 -> 49;
               case 3 -> 4;
               case 4 -> 38;
               case 5 -> 22;
               case 6 -> 45;
               case 7 -> 33;
               case 8 -> 6;
               case 9 -> 16;
               case 10 -> 47;
               case 11 -> 59;
               case 12 -> 40;
               case 13 -> 52;
               case 14 -> 20;
               case 15 -> 35;
               case 16 -> 21;
               case 17 -> 36;
               case 18 -> 58;
               case 19 -> 1;
               case 20 -> 5;
               case 21 -> 28;
               case 22 -> 37;
               case 23 -> 29;
               case 24 -> 13;
               case 25 -> 30;
               case 26 -> 2;
               case 27 -> 53;
               case 28 -> 7;
               case 29 -> 55;
               case 30 -> 32;
               case 31 -> 43;
               case 32 -> 19;
               case 33 -> 8;
               case 34 -> 48;
               case 35 -> 17;
               case 36 -> 54;
               case 37 -> 39;
               case 38 -> 11;
               case 39 -> 26;
               case 40 -> 31;
               case 41 -> 60;
               case 42 -> 0;
               case 43 -> 42;
               case 44 -> 44;
               case 45 -> 24;
               case 46 -> 15;
               case 47 -> 12;
               case 48 -> 61;
               case 49 -> 56;
               case 50 -> 50;
               case 51 -> 18;
               case 52 -> 27;
               case 53 -> 3;
               case 54 -> 10;
               case 55 -> 51;
               case 56 -> 23;
               case 57 -> 41;
               case 58 -> 34;
               case 59 -> 63;
               case 60 -> 46;
               case 61 -> 14;
               case 62 -> 25;
               default -> 9;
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

            h[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field o(long var0) {
      int var2 = m(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = n(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = g(var10, var8, var9);
            if (var11 != null) {
               g[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = h(var12[var13], var8, var9);
                  if (var11 != null) {
                     g[var2] = var11;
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
               var10 = n(432463858032929L);
            }
         }
      }
   }

   public static Method p(long var0) {
      int var2 = m(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = n(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = g(var21, var8, var13, var11, var12);
            if (var24 != null) {
               g[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = n(432463858032929L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = h(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     g[var2] = var17;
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
               var21 = n(432463858032929L);
            }
         }
      }
   }

   public static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(int var1, Runnable var2) {
      int var3 = d<"x">(
         d<"x">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 493869489035697L),
         736930995579805L
      );
      d<"p">(var1, a(31070, 2456300874576153495L), 687186606343550L);
      d<"x">(var2, 602263418135113L);
      d<"p">(var3, a(26564, 5599850269096105228L), 687186606343550L);
   }

   public static String m$$TNWllfP09QeRXcML3VBkzeJ1JgnKNjmarXw9LFyJUHqvICfrkytxYFugI7HikcRUiYrodE9fjUYVaDhdHcLMs3alHgmcnYmj8(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-34, -23, -25, -109, 66, 24, 73, -113};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
