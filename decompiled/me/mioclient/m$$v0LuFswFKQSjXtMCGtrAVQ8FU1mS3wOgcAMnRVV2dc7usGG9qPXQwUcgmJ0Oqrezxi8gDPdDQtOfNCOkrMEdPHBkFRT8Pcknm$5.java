package me.mioclient;

import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;

enum m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$5 {
   public static final Object[] c = new Object[11];
   public static final String[] d = new String[11];

   public m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$5(String var3) {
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
               case 0 -> 43;
               case 1 -> 19;
               case 2 -> 44;
               case 3 -> 22;
               case 4 -> 14;
               case 5 -> 18;
               case 6 -> 28;
               case 7 -> 1;
               case 8 -> 36;
               case 9 -> 49;
               case 10 -> 9;
               case 11 -> 17;
               case 12 -> 24;
               case 13 -> 45;
               case 14 -> 51;
               case 15 -> 47;
               case 16 -> 29;
               case 17 -> 5;
               case 18 -> 42;
               case 19 -> 62;
               case 20 -> 15;
               case 21 -> 53;
               case 22 -> 52;
               case 23 -> 41;
               case 24 -> 38;
               case 25 -> 3;
               case 26 -> 23;
               case 27 -> 21;
               case 28 -> 46;
               case 29 -> 4;
               case 30 -> 63;
               case 31 -> 30;
               case 32 -> 12;
               case 33 -> 33;
               case 34 -> 54;
               case 35 -> 10;
               case 36 -> 11;
               case 37 -> 56;
               case 38 -> 34;
               case 39 -> 7;
               case 40 -> 6;
               case 41 -> 39;
               case 42 -> 8;
               case 43 -> 55;
               case 44 -> 25;
               case 45 -> 32;
               case 46 -> 31;
               case 47 -> 60;
               case 48 -> 58;
               case 49 -> 2;
               case 50 -> 27;
               case 51 -> 13;
               case 52 -> 20;
               case 53 -> 26;
               case 54 -> 50;
               case 55 -> 57;
               case 56 -> 40;
               case 57 -> 48;
               case 58 -> 59;
               case 59 -> 0;
               case 60 -> 37;
               case 61 -> 16;
               case 62 -> 35;
               default -> 61;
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
         if (var6 != 'l' && var6 != 'p' && var6 != 'S' && var6 != 'K') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 227) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'U') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'l') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'p') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'S') {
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
      c[0] = "i|\u0014\\IGguSTN\\*t\u001e\u0015\u0019aL|RzGZj^\tb\u0017dGN\u000eDSmErOwz\u001e2t\f\\\u0012\u001ba.^kCM@PBxy\u0019mx~`yQT(OeSGR!U\tA|=~t\\g\u001aA[b\u0001\u0014[t)mT\u0016gLQTgy\u0011s][\u0003GKcnlAj";
      c[1] = "U5\u001d>mxK=\u0007q\u0000bS8\u000e<7dP:";
      c[2] = "\u0006E\u0010%G1\u0018M\nj%-\u001fP";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "H1,oulF8kgrw\u000b9&&%pubDVNSU1DpmOredhutt5Uzrm_'J5z@H'FJnRW>;0zFTdZctE_\u0015U[OU\u0010\u0002:Q/:\u001d#iFxb\\7lL^O]\rOa}`s96O_0SmWnRH\u0011<6T^";
      c[5] = " z@\u0011Hs,rAZ\u0001{0zC\u0011eo,{hSJq&{Y";
      c[6] = "F-/xsBM\">7\u0012LF):m";
      c[7] = "X\f\u001dT{bY\f[M\u001cp\u0006X\u000eH\u001c!\u000b^\u0019\r'z\u0010\u000bW2";
      c[8] = "/=K\u000e\u0016Pu+Bm\u0005_o\u0015V\u0002\u000bIo5JmS\bu)B\u0014\u0007_n5;";
      c[9] = "E\u0017\u007f\by\"\u0006T\u007fHD2\u0004K'2?;\u0018,~H8`F\u0013!\u001d>!~\u0016+\u001b:cEM0Nt\\";
      c[10] = "Di9\u001f4\"\u0007*9_\t \u0018\u0010\u007f\u0000o\\Cjx[1c\u001c?~\u001a\t";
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
            "me/mioclient/m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$5"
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
               var21 = f(454773619307061L);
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
               var21 = f(454773619307061L);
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
               var10 = f(454773619307061L);
            }
         }
      }
   }

   public JsonElement toJson() {
      return b<"ã">(
         92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
         703817953756896L
      );
   }

   public void fromJson(JsonElement var1) {
      synchronized ((List)b<"ã">(
         92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
         574216657454950L
      )) {
         b<"ã">(
            (List)b<"ã">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
               574216657454950L
            ),
            537865286936526L
         );
         b<"ã">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yVT4VoLOHdapVlAjSBHXNenkaq3SMmjhcBMpX0Ye84O2y5UIW3vAxXi3HPguIO3kxDsd1qiw6hXvxrwVIiBT0fOQW4HyJdlXr,
            var1,
            682090666619113L
         );
      }
   }
}
