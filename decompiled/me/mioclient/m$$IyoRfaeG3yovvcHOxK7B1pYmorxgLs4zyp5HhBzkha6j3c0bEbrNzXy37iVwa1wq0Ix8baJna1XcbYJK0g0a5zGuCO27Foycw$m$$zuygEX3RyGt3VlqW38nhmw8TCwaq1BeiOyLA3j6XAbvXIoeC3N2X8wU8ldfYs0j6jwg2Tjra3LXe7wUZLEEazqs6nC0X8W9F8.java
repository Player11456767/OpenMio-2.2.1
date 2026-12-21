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
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.1;
import me.mioclient.m..IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.2;
import me.mioclient.m..IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.3;

public enum m$$IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$k1LAUjGNBZC1k3oLW1qJRTG6syW3ZlxEir5j5DXnrkWoseyEnu41QyoRtX59OR0rxI7Ro0GwjmKgsGQ9xtvvl1isGfvKVqZEc,
   m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU,
   m$$c1YNZKIre9gha2PNXbjm2rL0bzZp8E5g5prysSUtCYmEx3s7kIMTKClUco1iXIJiAjIYkbL0q1wjtfH7ltIhAh8GLO8gPQEeU;

   public static final Object[] c = new Object[8];
   public static final String[] d = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[3];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$EbJjk1ENKXgN2hec5ybQDG02Yah86W8UH5mv6wgHRP9njX5fOPqMXhVpKWJF5p7EmtZ3BuV89e1SGFAWqE4GF7lD7xHngIu3Z<"Te5Yxu9A0yCwx2qJcyco",97654534>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 3;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 3;
               var10006 = var6;
            } else {
               var13 = 3;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 3;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 97;
                  case 1 -> 11;
                  case 2 -> 45;
                  case 3 -> 120;
                  case 4 -> 99;
                  case 5 -> 102;
                  default -> 87;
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
            m$$k1LAUjGNBZC1k3oLW1qJRTG6syW3ZlxEir5j5DXnrkWoseyEnu41QyoRtX59OR0rxI7Ro0GwjmKgsGQ9xtvvl1isGfvKVqZEc = new 1(var0[0], 0);
            m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU = new 2(var0[1], 1);
            m$$c1YNZKIre9gha2PNXbjm2rL0bzZp8E5g5prysSUtCYmEx3s7kIMTKClUco1iXIJiAjIYkbL0q1wjtfH7ltIhAh8GLO8gPQEeU = new 3(var0[2], 2);
            return;
         }

         var2 = var3.charAt(var1);
      }
   }

   public static Class b(long var0) {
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
               var10 = b(354519786026890L);
            }
         }
      }
   }

   public static Method d(long var0) {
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
               var21 = b(354519786026890L);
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
               var21 = b(354519786026890L);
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
         if (var6 != 252 && var6 != 208 && var6 != 181 && var6 != 'V') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'D') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 220) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 252) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 208) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 181) {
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
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = c[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 53;
               case 2 -> 21;
               case 3 -> 47;
               case 4 -> 44;
               case 5 -> 39;
               case 6 -> 63;
               case 7 -> 35;
               case 8 -> 9;
               case 9 -> 14;
               case 10 -> 45;
               case 11 -> 42;
               case 12 -> 55;
               case 13 -> 38;
               case 14 -> 37;
               case 15 -> 57;
               case 16 -> 0;
               case 17 -> 2;
               case 18 -> 31;
               case 19 -> 51;
               case 20 -> 59;
               case 21 -> 6;
               case 22 -> 25;
               case 23 -> 29;
               case 24 -> 32;
               case 25 -> 12;
               case 26 -> 60;
               case 27 -> 4;
               case 28 -> 61;
               case 29 -> 8;
               case 30 -> 27;
               case 31 -> 24;
               case 32 -> 7;
               case 33 -> 56;
               case 34 -> 52;
               case 35 -> 13;
               case 36 -> 26;
               case 37 -> 62;
               case 38 -> 20;
               case 39 -> 33;
               case 40 -> 36;
               case 41 -> 16;
               case 42 -> 54;
               case 43 -> 10;
               case 44 -> 49;
               case 45 -> 3;
               case 46 -> 11;
               case 47 -> 22;
               case 48 -> 1;
               case 49 -> 34;
               case 50 -> 46;
               case 51 -> 28;
               case 52 -> 58;
               case 53 -> 40;
               case 54 -> 30;
               case 55 -> 41;
               case 56 -> 43;
               case 57 -> 17;
               case 58 -> 50;
               case 59 -> 19;
               case 60 -> 23;
               case 61 -> 48;
               case 62 -> 18;
               default -> 15;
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
            "me/mioclient/m$$IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      c[0] = "q\u007f\u0000WQHzp\u0011\u0018:Jns";
      c[1] = "e:*5_In5;z2In(/";
      c[2] = "( \u0007NxA#/\u0016\u0001\u0005Y0(\u001fH";
      c[3] = "u(w\u0017{\u0011{!0\u001f|\n6 }^[\u0007w\u001f?\u001bw9+46\fd\u001dP\u0002!1%<)=\u0000\u0017}\f`*\u0015\t&\u0004a=l2z<b&1\u001b$\u0014+.i\u0018W\u001cj\u0003#\"kM/$\u000f\rsOo<i3jFz,\u0013\u0014sO@.;#X5(*i\u001b'\u0004_8\u001a5 I^\" \u0019eZui}\u0000g\u0007\u007f\b\u0001I@\u0007_9j,~\u000fO~a\u0014z\u0013ou\r9e\u001fi|\u001b\u001f{1a\u0001\u0018IxH@\f;\fJ7w(\u001aI\\L@u./*\u0012|+\u0000\t\"\u0014.'.\u001d *r?8I^&}z./H2]\b8\u0000c\r.#\u001aJJFOt\u001fB";
      c[4] = "%F]q8O\u0017eSx\u007fG\u0010~\u001ey2\u00067s_FpC\u001bM\u0003myT\bix[niIH\u0001dOO\u0011xHsZQJpId#j\u0016HJ\u007f~CH`\u0003w&@;hBZlz\u00079\u0007}@U\u001f;Ge&k\u00062Ru\\L\u001f;hwt{4A\u0000s&CKpwaUmL=v{oA\t.]02X\u000bsWQN\u0011,sw`%t\u0012{g'.L\u0016gG,Ba\tkA%TG\u0017EIXW\u0011\u0014<hUtT&C_qU\u001108h,awFfTrOQN`\u0006~aEL^Zfw\u00112RU#aw$FuQwX\u000fy\u0006zU\u0012&2g-P\u001aE";
      c[5] = "'\u0010yDAf,\u001fh\u000b h'\u0014lQ";
      c[6] = ">A\u000bW\u0014\u0015b\u0000\u0014m\u0018\u00028D\u001f*\bke\u0002\u0018\\\u001b\u0010d\u0004C\u0011fR%\u0001\u0010\u0014\t\u0019?CHm\u0004\u0013%\u0003\u0000\u0013XR:9";
      c[7] = "\u001eOu\u0013tT\u001d\u0010w\u0014\fK\b\f(\tjBi\u0011\u001b9K\u001eUB43]\u0017vA74oWOi2IVgK\u00186*hJG~ HEihF8:u@hc,Hm\u0012M\u001a63o`xE'?r\u0017d^\t54o}o#\rOnx\u0010%(5Pua9\u001fS@kKs1Q\u001eFCpt7\u0013UKt\u0006|P\u001c\u0018I";
   }

   public Color m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4() {
      return null;
   }

   public static String m$$EbJjk1ENKXgN2hec5ybQDG02Yah86W8UH5mv6wgHRP9njX5fOPqMXhVpKWJF5p7EmtZ3BuV89e1SGFAWqE4GF7lD7xHngIu3Z(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{67, 119, 84, 113, 42, -117, 18, 23, 60};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
