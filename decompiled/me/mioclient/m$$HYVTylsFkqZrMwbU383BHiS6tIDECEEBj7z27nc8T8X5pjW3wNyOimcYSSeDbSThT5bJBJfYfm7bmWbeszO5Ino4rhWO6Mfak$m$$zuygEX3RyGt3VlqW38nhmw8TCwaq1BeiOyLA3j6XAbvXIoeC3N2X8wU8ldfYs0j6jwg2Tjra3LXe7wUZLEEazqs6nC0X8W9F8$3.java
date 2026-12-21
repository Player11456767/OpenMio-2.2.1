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
import me.mioclient.m..HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

enum m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3 {
   public boolean m$$wqEdmItPM9AqwFMH7txgayniiYPdRjKQPDQk2w8iOTjIMkSsppJsNfwNHoaPuiaCUKEkeILhm5UyIG7GVOnfjcSle7iaTjVmZ;
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] f = new Object[20];
   public static final String[] g = new String[20];

   public m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 3923957842719692638L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$IxZkmmkgZzYD03iE8q2BcWMHyDBIli6nJA9lVVoFlXof1ZVmX6VeEWmm8ZFMrN3xF5rqoZON6Va4qfSBNwb0EUqCowyKPcCY8<"w1VboNpzQGFtEtyq7HHD",1412759074>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$IxZkmmkgZzYD03iE8q2BcWMHyDBIli6nJA9lVVoFlXof1ZVmX6VeEWmm8ZFMrN3xF5rqoZON6Va4qfSBNwb0EUqCowyKPcCY8<"lp3BjuB0WPHrRCyXdEaO",1888798258>()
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

      b = var6;
      c = new Integer[2];
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (g[var2] != null) {
         return var2;
      } else {
         Object var3 = f[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 54;
               case 1 -> 8;
               case 2 -> 57;
               case 3 -> 58;
               case 4 -> 17;
               case 5 -> 43;
               case 6 -> 49;
               case 7 -> 0;
               case 8 -> 20;
               case 9 -> 3;
               case 10 -> 18;
               case 11 -> 9;
               case 12 -> 32;
               case 13 -> 45;
               case 14 -> 35;
               case 15 -> 42;
               case 16 -> 51;
               case 17 -> 50;
               case 18 -> 47;
               case 19 -> 29;
               case 20 -> 46;
               case 21 -> 26;
               case 22 -> 13;
               case 23 -> 55;
               case 24 -> 52;
               case 25 -> 40;
               case 26 -> 25;
               case 27 -> 44;
               case 28 -> 38;
               case 29 -> 60;
               case 30 -> 14;
               case 31 -> 21;
               case 32 -> 62;
               case 33 -> 10;
               case 34 -> 30;
               case 35 -> 27;
               case 36 -> 23;
               case 37 -> 1;
               case 38 -> 7;
               case 39 -> 63;
               case 40 -> 41;
               case 41 -> 34;
               case 42 -> 28;
               case 43 -> 4;
               case 44 -> 16;
               case 45 -> 24;
               case 46 -> 2;
               case 47 -> 12;
               case 48 -> 53;
               case 49 -> 39;
               case 50 -> 19;
               case 51 -> 5;
               case 52 -> 15;
               case 53 -> 22;
               case 54 -> 56;
               case 55 -> 6;
               case 56 -> 11;
               case 57 -> 37;
               case 58 -> 48;
               case 59 -> 33;
               case 60 -> 59;
               case 61 -> 31;
               case 62 -> 36;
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

            g[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void b() {
      f[0] = "\u0004mTv\f<\nd\u0013~\u000b'Ge^?\f`\b9\u001dP\u0017\u00198D7U\u000ff%E(w\n6\u0013K=n\u001fk107u/k_C\u0013o\u0011e\u0019E\u0014s7\u00059z5w\u001c\u001c\u0018A?|\u0004\u0000;?\u0014IU)\u001a]MC3\u00121E\u0018V\u0000k\u001b?Ni$?0J\u001djV:Qj>a.'/[?W\u000e";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = float.class;
      g[2] = "java/lang/Float";
      f[3] = "t\u000e\u0015\u0005\u0011fz\u0007R\r\u0016}7\u0006\u001fL qm[M29\\u(r/Kjw<U\u000eNo@[W\u0018\tjoZz2AQ^-x.*<*S\u007f\u00033mC#RQAKL]aZ\bBI\u001e\\_\nBw,n\tH|~9R\r\u001f;{^y1+ep\u0012|Z\u0011qJ/\u007f2\u001ee| \t\u000b;";
      f[4] = double.class;
      g[4] = "java/lang/Double";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "@\b0W\u000e\u0013N\u0001w_\t\b\u0003\u0000:\u001e\u000b1N?\u007fuQ\u000bx,)\\&\r\u0015.)H!/\\[Ml)\tB\u001cON+-j\u0017g[$\u0012b%W_VLi]'\u007f\"\u0006F;FN\u000eNw\\LUP,y\u0017Mq Ny (\b\u0012)n\u0007vX\u0010=Z$-i*\u0004\u001d\u0019F\\\u000eNx]hc>";
      f[7] = boolean.class;
      g[7] = "java/lang/Boolean";
      f[8] = "8:\rgy763Jo~,{2\u0007.C!\u001b-\u001aI(<\u0002.im&\u000e1=kF'3\f9ugF/23pKh\u0012\u0001<P3|\u001b!\u0010n?&2\u0019m\u001b:W\u0015\u0001&jo%\u0011<f\u0012i@\u0011-\u000f\u0012^f\u000b\u0006\u001bkmu:-\u001a`~{($>d;\"\u0014g\u0016y?|1\u001e\u000fjPv";
      f[9] = "2\t?Bb\u0018<\u0000xJe\u0003q\u00015\u000b=\u000f\u001c\"!Iq>m*$Ze\u0014\u0005\u0014CgsD\u001e\u0007[Fh\r\u000f-'\u001eh@f))lED\u001c[)Di9/\u0000{JD<\u0013Ug]yB\f8e@G\u0005<\u0004\"Ka\u001c\u0019(xl8\u0012\u0017\u001eTzO\u001c\u0012T\u007fW_\u0019l?[i8'\u0007\u0001su~";
      f[10] = "C,GCW\u0016H#V\f6\u0018C(RV";
      f[11] = "\u0000\u001eoy1oV\u001fnxA$W\u0000WI{-S\u0003y6:4QA\u0005r04Q\rh%!nH|";
      f[12] = "T2$\u0003=y\u00023%\u0002M,B|rwp\n26.^\b\bP\t\u0013t/3/\u001c-I\u0015\u001b#;>U1\n45\b\u0003\u000486mtb\u0007\u0018U5\u0015Tut\fm\f\f*\u000f\u0010n\u001e\u007f\f\u0015W\u001f\u000by\u000b\u0005\u0012\u0017\u000fl4$\u0012h \fs6'5\u007f_!\u0015406\b\u0010\"#a\u000ea#;\u0012ku3q;\u001c!)K2\"\u0014mN";
      f[13] = "\u000b\u001b<*\u00182]\u001a=+hy\\\u0005\u0007\u001aRpX\u0006*e\u0013iZDV!\u0019iZ\b;v\b3Cy";
      f[14] = "W\f\u0004\u0011l=\u0000\u0000_\t\u0003%GBE:~*\u000e\u0017\u007f\ff:\u0017>h*Sx-\u0017j6S\u0018-V\\\u001eS0\u000e\u0015U)i:\n6A:S,\u0013\u0011\u00035_x)4H2E\t.,u'X0\u0013$C$G}U\u0007p\u001cQ/\u0005\u0007hJ2#\u000b\u001f\u0007'y\u000b\n'\u007f$s+\u0001\u001fD/r\u0000\u0000W\nu?2\u0019\u001f]\r|+\u0011S:";
      f[15] = "|\u0007Cz~*~\u000bKa\u000fvmI]DO\\\u0006\u0002\u001fcJb\u001e<IFBT\u0001\u0004haB_3>\u0019,1P<\u001bgytXp)mrIx?^ZGmsp(OQix3\n\u001a\"Jp\"Z\u001fCm]!\u0003T@VS&\u0004UFKt')h\u007fnq~([]hQ0ZCAPV\u0005=~\u001c}->\u001cZnr-xe\u0018~1w.\u0018OrjoA";
      f[16] = "\n!\u00183\u001ca\\ \u00192l*]?5e#+W>\u0014olmB1\u0003d\u0014.[9O\u0003W [(\u0003n\u00001\u00011r";
      f[17] = "o\u001b{7v]9\u001az6\u0006\u00168\u0005A\u0007<\u001f<\u0006mx}\u0006>D\u0011<w\u0006>\b|kf\\'y";
      f[18] = "\u0013!+9\u0000*\n5nE\u0014b[/N72\u000b\u0007\u000eu\u000b1\u007f\n\tE'\u0011\r28Fu\bu;=E\u001c\u000e\t\u001ac~*>-Ili\b2\f\bih\u001e\n2\u001c!/ 2\u0000%\rF>\f\u001e\u001c?-\u0014?\u001c\u0010?Z|</M\u0015Nx!\b\u001e\tV#!()\u0017U%L/(!-\u0015\nw\f?\u00177O1\u000e-e8Owwjy\u007f\u0018\u007f\u000b+}>\bN";
      f[19] = "\u0010PK?sjFQJ>\u0003?\u0006\u001e\u007fVZ\u0001u\u0003neS>NPxPI\u001djBmB@\u0003NH\u001c5B0JN_qAe@C\u001d3\u007f\"JM\u0019_z7AvmAZbmsaM~\"WOKp_g\u0010l_2M\u001cZQcwo4\u0011\b\u001brob\u0013S\\MG7z\u0002\u0011~SaduQ\u000f=:P\\Aix:JN!";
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
            "me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'D' && var6 != 228 && var6 != 'T' && var6 != 'E') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 198) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'v') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'D') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 228) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'T') {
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

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = g[var2];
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
               f[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(731747654975489L);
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
                     f[var2] = var17;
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
               var21 = f(731747654975489L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = f[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(g[var2]);
            f[var2] = var3;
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11760;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               f[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     f[var2] = var11;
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
               var10 = f(731747654975489L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak var1
   ) {
      try {
         if (b<"v">(a(3608, 7757059520643703784L), 1288652392217927L) > 3.0F) {
            this.m$$wqEdmItPM9AqwFMH7txgayniiYPdRjKQPDQk2w8iOTjIMkSsppJsNfwNHoaPuiaCUKEkeILhm5UyIG7GVOnfjcSle7iaTjVmZ = true;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.m$$wqEdmItPM9AqwFMH7txgayniiYPdRjKQPDQk2w8iOTjIMkSsppJsNfwNHoaPuiaCUKEkeILhm5UyIG7GVOnfjcSle7iaTjVmZ Z
      // 04: ifeq 93
      // 07: aload 1
      // 08: ldc2_w 866134294473554
      // 0b: invokedynamic Æ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10: ifeq 93
      // 13: goto 1a
      // 16: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19: athrow
      // 1a: aload 1
      // 1b: ldc2_w 1351557316806743
      // 1e: invokedynamic Æ (Ljava/lang/Object;J)Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69 Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 26: if_acmpne 93
      // 29: goto 30
      // 2c: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2f: athrow
      // 30: aload 1
      // 31: dconst_0
      // 32: ldc2_w 1249154595379723
      // 35: invokedynamic Æ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: sipush 14418
      // 3d: aload 1
      // 3e: dconst_0
      // 3f: ldc2_w 939638970334500
      // 42: invokedynamic Æ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 8384257723444434339
      // 4a: aload 1
      // 4b: dconst_0
      // 4c: ldc2_w 781519607707774
      // 4f: invokedynamic Æ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 1
      // 55: bipush 0
      // 56: ldc2_w 1186577140025478
      // 59: invokedynamic Æ (Ljava/lang/Object;ZJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (IJ)I
      // 61: ldc2_w 1080786514775729
      // 64: invokedynamic v (IJ)Lme/mioclient/m$$lMcRaO6wUA7fAq8C7rFSq6SVNuoqQtLQGzyaCnOHIe10D09EEzkVXti2Z1Ro7PTzSKG2TM62uUCjhbwAwI3SMx0tXfi2U0vYY; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 1006980200468831
      // 6c: invokedynamic Æ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ifeq 8e
      // 74: goto 7b
      // 77: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7a: athrow
      // 7b: aload 1
      // 7c: ldc2_w 64.0
      // 7f: ldc2_w 939638970334500
      // 82: invokedynamic Æ (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: goto 8e
      // 8a: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 8d: athrow
      // 8e: aload 0
      // 8f: bipush 0
      // 90: putfield me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.m$$wqEdmItPM9AqwFMH7txgayniiYPdRjKQPDQk2w8iOTjIMkSsppJsNfwNHoaPuiaCUKEkeILhm5UyIG7GVOnfjcSle7iaTjVmZ Z
      // 93: return
   }

   public static String m$$IxZkmmkgZzYD03iE8q2BcWMHyDBIli6nJA9lVVoFlXof1ZVmX6VeEWmm8ZFMrN3xF5rqoZON6Va4qfSBNwb0EUqCowyKPcCY8(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-106, -28, 86, 84, 33, -84, -47, -71, -55, -44, 66, -77, -96, -93, 117, -49, -99, -111, 34};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
