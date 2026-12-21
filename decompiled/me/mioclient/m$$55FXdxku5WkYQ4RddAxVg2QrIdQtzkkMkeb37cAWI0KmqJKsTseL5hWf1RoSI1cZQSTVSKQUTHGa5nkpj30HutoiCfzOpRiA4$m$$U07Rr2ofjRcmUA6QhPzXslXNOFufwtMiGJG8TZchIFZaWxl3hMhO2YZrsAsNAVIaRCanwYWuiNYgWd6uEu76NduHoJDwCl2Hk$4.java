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
import me.mioclient.m..55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4;
import me.mioclient.m..RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

enum m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$4 {
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] e = new Object[20];
   public static final String[] f = new String[20];

   public m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$4(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 6625860271797110032L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$mqczHYaCkRRyHyiuPI5MYEGn9qXAnw92dp7db3lMkOW5RqCWRnCDHpwR0d1CpSwYABhUcrATqlspvAY5cYh8rXobwFpgkOQBH<"ztIDgQAKngxkKIxjBGlY",1381690052>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$mqczHYaCkRRyHyiuPI5MYEGn9qXAnw92dp7db3lMkOW5RqCWRnCDHpwR0d1CpSwYABhUcrATqlspvAY5cYh8rXobwFpgkOQBH<"UiOeIyArUsZUefjN08f2",1496193938>()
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

      a = var6;
      b = new Integer[2];
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 49;
               case 1 -> 42;
               case 2 -> 7;
               case 3 -> 54;
               case 4 -> 53;
               case 5 -> 32;
               case 6 -> 35;
               case 7 -> 47;
               case 8 -> 62;
               case 9 -> 3;
               case 10 -> 5;
               case 11 -> 9;
               case 12 -> 6;
               case 13 -> 30;
               case 14 -> 41;
               case 15 -> 29;
               case 16 -> 25;
               case 17 -> 61;
               case 18 -> 4;
               case 19 -> 1;
               case 20 -> 34;
               case 21 -> 11;
               case 22 -> 28;
               case 23 -> 26;
               case 24 -> 10;
               case 25 -> 57;
               case 26 -> 22;
               case 27 -> 48;
               case 28 -> 14;
               case 29 -> 40;
               case 30 -> 36;
               case 31 -> 19;
               case 32 -> 63;
               case 33 -> 33;
               case 34 -> 59;
               case 35 -> 21;
               case 36 -> 37;
               case 37 -> 44;
               case 38 -> 12;
               case 39 -> 43;
               case 40 -> 8;
               case 41 -> 46;
               case 42 -> 45;
               case 43 -> 50;
               case 44 -> 60;
               case 45 -> 51;
               case 46 -> 56;
               case 47 -> 23;
               case 48 -> 13;
               case 49 -> 52;
               case 50 -> 24;
               case 51 -> 16;
               case 52 -> 39;
               case 53 -> 15;
               case 54 -> 18;
               case 55 -> 58;
               case 56 -> 0;
               case 57 -> 31;
               case 58 -> 27;
               case 59 -> 2;
               case 60 -> 17;
               case 61 -> 20;
               case 62 -> 38;
               default -> 55;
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

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void b() {
      e[0] = "t\u0003\u0002\b'h\u007f\f\u0013GDej\n";
      e[1] = double.class;
      f[1] = "java/lang/Double";
      e[2] = "\u0019hZJWr\u0017a\u001dBPiZ`P\u0003\u000b(2U\u0010_UhAZ\u001f~o)&i\u0010fFK\u0013?%Uwy%y\u000eLUP\u001fh\u0016\u0014\t~5Z=\u0017up\u0005G?Tjn\u0011AAOi{E_\u001btw,\u0017W%tjK'F%rjU3lAIUm\u001e>DoKi\u001bd7ADR\u0004_\u001df\n";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u0001W6If\r\u0001W!\u0015j\u0002\u001b\u001c!\u000bj\u0017\u001cmuS=";
      e[5] = float.class;
      f[5] = "java/lang/Float";
      e[6] = "\u001b$jh=W\u0015--`:LX,`!3a;\"rN<^\u0017'rv,H\u0013\ntP\u0007\u00008\u0003\u001c2\u0017{\u0003\"0Qfb3q\u001d<;T\u0014.}M=hEw\u000ea#o ,.6\u000es,\u0000\u0007\\\u0018v,21i6\f\u00002sW\u0010V\u001duqc\u0007B!\b S\f\u000e;\f&Vd[%&\u0017G?";
      e[7] = "`+zp\u001c\u0000n\"=x\u001b\u001b##p9''t=mI:\u0000b\ngg3^n\u0006\u0013DB\u001an\u001e\u0012i;)F+5~\u001b<5\u0019dl?YB>aZ\u0007\u000b_8\u0007WC\u0017{=cw\"\u001f[\r\u0013X1\u0004_<`~\u0012\u001dn\u00053L\u0011\u0006g~3XDWt\f9%:\u0006\\:\u0001w699\u0019\u0018n!";
      e[8] = "\u0015\u0004";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "p@KB>2{OZ\r_<pD^W";
      e[12] = "r&M\\d8**\u0015UY4bhXK(>\u0003\u0014\u0011l(\u001e2\u007ftR \u000eutLV<.~\u0018aI0(w\u000eGW\u001e \n\r\u0011Tg\u0001\u0007.Tf\u00186#\u000f\u0011pc\u0001~;w\u0006== \u0015Q\u000e;o,;E\f\u000534-\u0011r\t<q;wd\u001d\u001c\u0003-XO\"o(\u000f\u0012fi\u000e\u007f\n\u001a6d;?|\u0014R47*(*\u000fa7u<OX6)+D\u0017M> ttLZ +N";
      e[13] = "jv\u0002T/8\u007f!\u00064,=kJ\u0006\f1gu/Q[/9\rs\u0007Rl$h$PL2\\";
      e[14] = "wN\u0014s\u007f!*ICa\u001e)a[4IE-|\u000f\u0002Hz\u0010\u000e2\u001dfc\u0005v\u0007+m%'s\u0013\u000b{wr\u0000\r4w\\.\">\t;l}!\u000b0DP=(\u0005>Sy&u1)6_\u0003\n\u0007\u001b:'4\t&)jN,2\u001eAhf=\u00167\u0013ON(|\u0011)h&'5\u001d63&<\u0016-F\n$#+J\u0003rc7!Fy3&*v\u000f\u001cdq4(w";
      e[15] = "\u001c7\u001286)G.YkG2K9\b4+\u0000\u001d{TnzW\u001d8\u00149$5C)\t#G";
      e[16] = "/M$eY[:\u001a \u0005Z^'\u0017d`!\u00045\rsfCZ$\u0010i\u0005\u001aB4\u001bzgDS)\u0001\u0019";
      e[17] = "\u0019N\u000ev\u000b]\f\u0019\n\u0016\u000f^$\u001b_w\u001a_\u0005r\n.\u0015\u0002\u0006\u0017]y\u000b\\~K\u000bpHA\u001b\u001c\\n\u00169";
      e[18] = "\u0012SDr>fB_Q&\u0000yBEdJ9:I\u0002M/nmW\\5tlgJ\u0005X00zT9";
      e[19] = "M\u0006pqCU\u0015\n(x~Y]HwY\u0013^0%f F_@\biZ\u0007V\r\u0019M+\u0007L\n<G^;\fH\u0016MzCd8ZOQ8\u0005/%-g.\u0003@Y'|'^\u001d;Tu=n\u000b\u0014wP:p\u0018='y9\r)\u000eK`2l!.*T\u0005~\u001e\u0018S\u007fDS2\u000e]P\u0018R\u000e Y\u001bDS\u0017Ymc\u0003G\u001dU\u0017$N\u0000\r\u000b-{\u001eMJd";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 206 && var6 != 'r' && var6 != 204 && var6 != 'Y') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'U') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 192) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 206) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'r') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 204) {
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
            "me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$4"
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
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(810142898112606L);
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
                     e[var2] = var17;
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
               var21 = f(810142898112606L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2862;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = f(810142898112606L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4 var1,
      RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT var2
   ) {
      double var3 = b<"U">(var1, a(1247, 6055263845720756208L), 1011046905782640L);

      try {
         b<"À">(var2, var3, 879264534315016L);
         if (b<"À">(a(19656, 5545788199686948838L), 1369555200071790L)) {
            b<"U">(
               var2,
               -b<"À">(
                     RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                        .field_1724
                        .field_3913
                        .field_55868
                        .field_1342,
                     1195072062923604L
                  )
                  * b<"À">(
                     b<"À">(
                        b<"U">(
                           RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                              .field_1724,
                           1124973316178710L
                        ),
                        1262552240375620L
                     ),
                     965024071485316L
                  )
                  * var3,
               1309166119164728L
            );
            return;
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      b<"U">(var2, 0.0, 1309166119164728L);
   }

   public static String m$$mqczHYaCkRRyHyiuPI5MYEGn9qXAnw92dp7db3lMkOW5RqCWRnCDHpwR0d1CpSwYABhUcrATqlspvAY5cYh8rXobwFpgkOQBH(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{72, -42, -73, 27, 71, -20, 64, -90, 15, 65, -19, -100, -36, 124, -114, 8, 82};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
