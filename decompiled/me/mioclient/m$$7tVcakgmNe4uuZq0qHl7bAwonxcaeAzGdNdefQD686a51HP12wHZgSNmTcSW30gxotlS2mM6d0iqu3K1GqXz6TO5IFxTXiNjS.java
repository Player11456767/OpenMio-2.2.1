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

public enum m$$7tVcakgmNe4uuZq0qHl7bAwonxcaeAzGdNdefQD686a51HP12wHZgSNmTcSW30gxotlS2mM6d0iqu3K1GqXz6TO5IFxTXiNjS {
   m$$xLErJPyk4v3xfJjdylLyto3sneRtNpQYqA8hKDRRHNHBFZkD74dyBTa39TFqyXqsAPGO248GHmcBmVoUxjC2bS5nvpfw0Z8q3,
   m$$SZGKdJ76eA0cqXxHDrlXH04EjMLcL3eLQZzVQsXonVYC0tziOJSPaj46TN8qRhY09nL4qoCg2hD82XkVrGfAWhRRha1NoR71R,
   m$$z4EKElNAFKI97xDifO3Neb0cmSf6LDXZaHINFrGuSCDrfQ7veC5usPMXcg0gotXFn9pLKOhgQSawR4oZKpQsrRmDRESC6LWga;

   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[3];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$QBnZ2KwKX2gabrk8fNUIPGGfYdX3KbRsEVVjxN6CZcOUVSxybw7Lh8L1TuhEeHycxaE4YtNUyO1dIuvuNQRQSFZHg6lzEbqWR<"tFuc620SmoqX2CB1c5FM",717261643>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 10;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 10;
               var10006 = var6;
            } else {
               var13 = 10;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 10;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 108;
                  case 1 -> 88;
                  case 2 -> 125;
                  case 3 -> 125;
                  case 4 -> 111;
                  case 5 -> 21;
                  default -> 10;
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
            m$$xLErJPyk4v3xfJjdylLyto3sneRtNpQYqA8hKDRRHNHBFZkD74dyBTa39TFqyXqsAPGO248GHmcBmVoUxjC2bS5nvpfw0Z8q3 = new m$$7tVcakgmNe4uuZq0qHl7bAwonxcaeAzGdNdefQD686a51HP12wHZgSNmTcSW30gxotlS2mM6d0iqu3K1GqXz6TO5IFxTXiNjS(
               
            );
            m$$SZGKdJ76eA0cqXxHDrlXH04EjMLcL3eLQZzVQsXonVYC0tziOJSPaj46TN8qRhY09nL4qoCg2hD82XkVrGfAWhRRha1NoR71R = new m$$7tVcakgmNe4uuZq0qHl7bAwonxcaeAzGdNdefQD686a51HP12wHZgSNmTcSW30gxotlS2mM6d0iqu3K1GqXz6TO5IFxTXiNjS(
               
            );
            m$$z4EKElNAFKI97xDifO3Neb0cmSf6LDXZaHINFrGuSCDrfQ7veC5usPMXcg0gotXFn9pLKOhgQSawR4oZKpQsrRmDRESC6LWga = new m$$7tVcakgmNe4uuZq0qHl7bAwonxcaeAzGdNdefQD686a51HP12wHZgSNmTcSW30gxotlS2mM6d0iqu3K1GqXz6TO5IFxTXiNjS(
               
            );
            return;
         }

         var2 = var3.charAt(var1);
      }
   }

   public static int a(long var0) {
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
               case 0 -> 62;
               case 1 -> 60;
               case 2 -> 37;
               case 3 -> 11;
               case 4 -> 58;
               case 5 -> 55;
               case 6 -> 12;
               case 7 -> 32;
               case 8 -> 19;
               case 9 -> 9;
               case 10 -> 24;
               case 11 -> 33;
               case 12 -> 54;
               case 13 -> 34;
               case 14 -> 22;
               case 15 -> 57;
               case 16 -> 56;
               case 17 -> 28;
               case 18 -> 30;
               case 19 -> 45;
               case 20 -> 48;
               case 21 -> 44;
               case 22 -> 27;
               case 23 -> 0;
               case 24 -> 15;
               case 25 -> 43;
               case 26 -> 29;
               case 27 -> 17;
               case 28 -> 5;
               case 29 -> 59;
               case 30 -> 36;
               case 31 -> 21;
               case 32 -> 4;
               case 33 -> 49;
               case 34 -> 6;
               case 35 -> 41;
               case 36 -> 8;
               case 37 -> 46;
               case 38 -> 26;
               case 39 -> 63;
               case 40 -> 53;
               case 41 -> 2;
               case 42 -> 47;
               case 43 -> 7;
               case 44 -> 25;
               case 45 -> 1;
               case 46 -> 16;
               case 47 -> 23;
               case 48 -> 13;
               case 49 -> 61;
               case 50 -> 50;
               case 51 -> 31;
               case 52 -> 52;
               case 53 -> 10;
               case 54 -> 14;
               case 55 -> 39;
               case 56 -> 51;
               case 57 -> 18;
               case 58 -> 3;
               case 59 -> 20;
               case 60 -> 35;
               case 61 -> 40;
               case 62 -> 42;
               default -> 38;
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

   public static void a() {
      a[0] = "\u0010yChR=\u001bvR'9?\u000fu";
      a[1] = "\f\u007f,N\u0018\u0007\u0007p=\u0001u\u0007\u0007m)";
      a[2] = "Odt~h_Dke1\u0015GWllx";
      a[3] = "@F|W\u001cDNO;_\u001b_\u0003Nv\u001eB_{@3Q\u0012FcFfO\u0000q\\\u0013#r\u0019\u001cOb%U\u001bSNB7{\u000flIm6_\u0013zi\u0015j\f\u0014\u001e\u001ck\u0002\u000bG\\ey5i;Fy@\u0001mF\u001bJ[=N\u0019x\u001fN\u001f\f\u0011\u001bDR'\t>\u001ajR\n@C\u007fb\u0016\u001b|\r\u007fuJ\u001cP&";
      a[4] = "Z!ZorOh\u0002Tf5Go\u0019\u0019gx\u00066\u0019ai=If\u0000yohWt7F:-jmZUK+Mo\u0015Tk9c{*SD8Gg<s<d\u0014`X\u0006B\f\u00133\u001a\u007fP;qO\u0000ci\u000fu2]Pr3Vm>\u0005g\u0011\u0014e]^{)\u0011J\\p{\u0004X79x?\u0015dy9oc\u0012HRV";
      a[5] = "K;\bYdb@4\u0019\u0016\u0005lK?\u001dL";
      a[6] = "]\u00045%/\u001c\u0006\u0006iJ,O\t\u00144\r<&\u0015\u00037vbHUX'JkX\u000e\f!!4FS\bYz?J\u0002\u0014c!=\u0016m";
      a[7] = "v]\\nb\u000e5Q[ \u0000R`\u0012{BGgt\u0002\u001egQQt\u000f__Qw\u0007][E{M\u0016\u0005BC1[4AIO{Y\u001cbIEKi/sdriust~FJV\u0001u\u001e'LRw@\u0017gPX\u0017nT[R\\\u000eS}qOV\u0016aO`YGscBnrO#uTDQY!\u0001y\u001f;]qZC&gG*U&";
   }

   public static Class b(long var0) {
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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

   public static Field c(long var0) {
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
               var10 = b(376481353644858L);
            }
         }
      }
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

   public static Method d(long var0) {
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
               var21 = b(376481353644858L);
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
               var21 = b(376481353644858L);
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
         if (var6 != 193 && var6 != 'e' && var6 != 233 && var6 != 244) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 238) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'D') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 193) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'e') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 233) {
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
            "me/mioclient/m$$7tVcakgmNe4uuZq0qHl7bAwonxcaeAzGdNdefQD686a51HP12wHZgSNmTcSW30gxotlS2mM6d0iqu3K1GqXz6TO5IFxTXiNjS"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$QBnZ2KwKX2gabrk8fNUIPGGfYdX3KbRsEVVjxN6CZcOUVSxybw7Lh8L1TuhEeHycxaE4YtNUyO1dIuvuNQRQSFZHg6lzEbqWR(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{34, -113, 62, 68, 112, -25, 26, -74, -44, 86, -42, -70, 81, -80, 34, -61, 35, 119, -67, 87};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
