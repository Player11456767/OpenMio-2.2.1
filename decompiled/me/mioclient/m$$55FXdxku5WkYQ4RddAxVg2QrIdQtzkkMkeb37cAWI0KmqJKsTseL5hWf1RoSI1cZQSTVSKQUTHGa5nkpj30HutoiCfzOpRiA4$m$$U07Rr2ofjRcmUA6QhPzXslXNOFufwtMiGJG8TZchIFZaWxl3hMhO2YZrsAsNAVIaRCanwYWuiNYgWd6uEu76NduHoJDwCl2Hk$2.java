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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

enum m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2 {
   public int m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN;
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] e = new Object[30];
   public static final String[] f = new String[30];

   public m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 1572780200787158764L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$I9X9Utzr6q1N195N9F1LMEoDU6JxYMvtlnyWhxEAT0dQ8X9sdUm5ZMvw8kvQ5efCNDttDcufne8n8yYxmk2kFD2loa0TT3sHf<"rdxV71w7qeEeNvd1a12g",179816235>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$I9X9Utzr6q1N195N9F1LMEoDU6JxYMvtlnyWhxEAT0dQ8X9sdUm5ZMvw8kvQ5efCNDttDcufne8n8yYxmk2kFD2loa0TT3sHf<"08DC5nhzaZ0Tzzvq5qJc",925993296>()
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
      b = new Integer[3];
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
               case 0 -> 16;
               case 1 -> 12;
               case 2 -> 57;
               case 3 -> 20;
               case 4 -> 63;
               case 5 -> 7;
               case 6 -> 27;
               case 7 -> 13;
               case 8 -> 46;
               case 9 -> 31;
               case 10 -> 47;
               case 11 -> 40;
               case 12 -> 36;
               case 13 -> 35;
               case 14 -> 17;
               case 15 -> 52;
               case 16 -> 10;
               case 17 -> 24;
               case 18 -> 45;
               case 19 -> 15;
               case 20 -> 26;
               case 21 -> 43;
               case 22 -> 51;
               case 23 -> 50;
               case 24 -> 3;
               case 25 -> 32;
               case 26 -> 61;
               case 27 -> 4;
               case 28 -> 2;
               case 29 -> 60;
               case 30 -> 58;
               case 31 -> 18;
               case 32 -> 55;
               case 33 -> 38;
               case 34 -> 59;
               case 35 -> 49;
               case 36 -> 48;
               case 37 -> 22;
               case 38 -> 21;
               case 39 -> 39;
               case 40 -> 41;
               case 41 -> 54;
               case 42 -> 23;
               case 43 -> 14;
               case 44 -> 29;
               case 45 -> 37;
               case 46 -> 6;
               case 47 -> 25;
               case 48 -> 34;
               case 49 -> 19;
               case 50 -> 28;
               case 51 -> 33;
               case 52 -> 44;
               case 53 -> 30;
               case 54 -> 56;
               case 55 -> 62;
               case 56 -> 5;
               case 57 -> 1;
               case 58 -> 53;
               case 59 -> 9;
               case 60 -> 11;
               case 61 -> 0;
               case 62 -> 42;
               default -> 8;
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
      e[0] = "\u0015x\u000bT)U\u0015x\u001c\b%Z\u000f3\u001c\u0016%O\bBMNw";
      e[1] = double.class;
      f[1] = "java/lang/Double";
      e[2] = "(3yw\"c(3n+.l2xn5.y5\t<i~2s";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "\u001a7/\u0013#\u0012\u0014>h\u001b$\tY?%Z\u007fH1\ne\u0006!\bB\u0005j'\u001bI%6e?2+\u0010`P\f\u0003\u0019&&{\u0015!0\u001c7cM}\u001e6\u0005HN\u0001\u0010\u0006\u0018J\r\u001e\u000e\u0012\u001e4\u0016\u001d\u001bF\u0000n-\u0003L\u0014\bP-\u001e+$\u0019P+\u001e5034\u0010!\r\u001da16?\t\u0018;B\u001802\u0007\u0000h?~";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "CO?A\"\u001aCO(\u001d.\u0015Y\u0004(\u0003.\u0000^u|[y";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "dYje;\u0006dY}97\t~\u0012}'7\u001cyc,xc_._r*%\u001cU\u000e-~g";
      e[9] = "\u0018\u0016\u0017\u0002^t\u0016\u001fP\nYo[\u001e\u001dKPB8\u0010\u000f$_}\u0014\u0015\u000f\u001cOk\u00108\t:d#;1aXtX\u0000\u0010M;\u0005A0C`VXw\u0017\u001c\u0000'^KFEs\u000b@L#\u001eS\\mP/2z6{U/\u0000L\u0003U/\u0003\u0000\u000e=su\u001eG\f\tda\":]9o-8>[<\u0007x&\u0014j-\\";
      e[10] = "\b\u0012\u0019D\u0019\f\u0006\u001b^L\u001e\u0017K\u001a\u0013\r\"+\u001c\u0004\u000e}?\f\n3\u0004S6R\u0006?ppG\u0016\u0006'q]>%.\u0012VJ\u001e0] \u0007X:U*\u0007\u0002n\u0002\u00077\u0001dcF\u001b\u0013\u0004\u0000C'\u001334pl4\b7\u0005\u0003J\u0017\u0011\u0006<Px\u0014\n\u000fGPlA[\u001c5Z\u0011?\n4\u0003bC35Q {Z$";
      e[11] = "-\u0007";
      e[12] = "\u0005\nWNR&\u000e\u0005F\u0001:&\u0000\nU";
      e[13] = float.class;
      f[13] = "java/lang/Float";
      e[14] = ">\rPr\u0004\u00160\u0004\u0017z\u0003\r}\u0005Z;\u0000\u001e9_\u0012P*\u00131\u0006.t\n<\u001e\t\u001c^\b\u0015\u001b\u001c/W\u0005\u0015\u001d;5rY\u000b\u0011_\u001bo=\u00164\u00028y\u0000\u00110,-nX=<\u0000HI>@k,\u0010LU\u0013$<\u000b(\u000bHjY:p$M&^\f{\u0005\n \u0010\u000fg9\u001f&*0n5\u0000\u001a\u000b\u0017YX";
      e[15] = "HKx2d>CDi}\u00050HOm'";
      e[16] = "0\u0005A:\u0010\u000e;\nPu|\r5\bR:P";
      e[17] = "N\u0002~jf+QHc\u0012}-]Yf~Oy\u0019\u00028\u0012!+[[ac|/J[\u0001+s:CYpvw+C98yb\"AHe}s\"!V:m`>JIpp\u0018";
      e[18] = "p\u0018L5%H'\u0001\u00176\\\u0012.\u001d\f\u0005g@wCth&\u001ft\u001fE6a\u0010px";
      e[19] = "|#[W7\u000f ?I\u000fZ\u0014juh}\u0001\u0010w!^|>-\u0005\u001cAR'8})wYa\u001ax=WO3O\u000b#hC\u0018\u0013)\u0010U\u000f(@*%lp\u0014\u0000#+bg=\u001b~\u001fu\u0002\u001b>\u0001)G\u000ec\t\u0002\bu^\n\u001190\u001d\\\"\u0000\u001d\u0019O{\n\u0015w?u\\b\u001a>3j\u0007b\u0001\u001d\u0003\u001a>a\u0015'%GD'\n'&%\u00071\u000b$9TZ5\u001a$Y";
      e[20] = "v[E\u0014FB)\u0003CA Z'N\u001fKLhs\u0002O\u0014\u0018?sY\u0005N@N.]\u0014N \u0006!H\u001dLQ[%Y\u001d,\u0019T0P\u001f]DP!P\u007f\u0011\u0019\\#\u000e\u0002AO\u000362";
      e[21] = "ni\u0001*\u0011zq#\u001cR\n|}2\u0019>8*1nOco,e>\u0005cQjg)\u0004RVz{0\u001e#\u000b~j0~=Tny,\u0015\"\u001es\u0001";
      e[22] = "\"v\nN)%dn\t\u000e\u0016<0'\u0007\u0003g6Q[N$g\u0016`0+\u001ao\u0006';\u0013\u001es&,W>\u0001\u007f %A\u0018\u001fQ(XBN\u001c(\tUa\u000b.W>q@N8,\t,t(Nr5rZ\u000eFtg~t\u001aDJ;fbN:F4#t(,R\u0014Qb\u0007\u0007mgz@M.&\u0006-EE~)geb\n\u0005-;c:uG}#~k\u0004\u001ay2~\u000bJ\u0001|aq2\u0005\u0014(5\u001c";
      e[23] = "gC*rR\u000f0Zqq+U9FjB\u0010\u0007`\u001f\u0012/QXcD#q\u0016Wg#";
      e[24] = "07\u001f[\u0018\u00139a\u0018Pr\u001bd;\b],\u001cd!\f!C\u0017m;\nLM\u000fo1a";
      e[25] = "\u00184\u001b\u0004J\u001eT5B\u0003.\u001aD3$VJ\bDO\u0013BRDQ)\u001fRR\u0017)";
      e[26] = "$\b id\u0017{P&<\u0002\u000fu\u001dz6n=!Q%`2jwZe)|\u0001h\u0010xQ";
      e[27] = "{j%E%;$2#\u0010C#*\u007f\u007f\u001a/\u0011~3 LrF(8`\u0005=-7r}}~\u007f$j#\u0000.){\u007f\u001f";
      e[28] = "\u00070sm\u00192\n5huw<\n1|i\u001e03?|y\u001aVW,~9\u0010g\tkq=w";
      e[29] = "\byWZ5v\f%Q\u0002JvZ;\u007f3sfM%NB.b\\%.\u000esn^{S^%1KG";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 249 && var6 != 241 && var6 != 'K' && var6 != 204) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 236) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'p') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 249) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 241) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'K') {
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
            "me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2"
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
               var21 = f(1102526567038855L);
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
               var21 = f(1102526567038855L);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11258;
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
               var10 = f(1102526567038855L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4 param1,
      RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4.m$$sl6KvwBWGshyRr7ugcaYWKcGCbeVcvAlb0lF2CMpXDUBW54RHkOqaH0SE9Hz9cmwYCZoZv84Un1LsJ0QqsjAKUUzmHk4ehj9r Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 004: ldc2_w 1760718077581319
      // 007: invokedynamic ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: checkcast java/lang/Boolean
      // 00f: ldc2_w 2037159503600018
      // 012: invokedynamic ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: ifeq 039
      // 01a: aload 1
      // 01b: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4.m$$LviPI7wH9TBXq1UDr5RtiV8ewVmIZIghG4KBEARo4yNB7nsu4VvwrBknhoftyrUZIa53uTX339vSqtXEiqBNOmzTKOJWR9LBF Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 01e: ldc2_w 1760718077581319
      // 021: invokedynamic ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: checkcast java/lang/Float
      // 029: ldc2_w 1747533903892128
      // 02c: invokedynamic ì (Ljava/lang/Object;J)F bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: f2d
      // 032: goto 03a
      // 035: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 038: athrow
      // 039: dconst_0
      // 03a: dstore 3
      // 03b: aload 1
      // 03c: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4.m$$lYxIodS8yJ5uiG2Beu3CO6OkAxg9wndMg6TJmtB6d38af4GEShA8KRENx1VkdbhipHhnz6oQ8DNtFIyXpwr6U729aAKWFhOGL Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 03f: ldc2_w 1760718077581319
      // 042: invokedynamic ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: getstatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$K0EWyacO8N7RwaBd4Vo1hYLtKpHUdvLbiK6ZbiHJUlcWILhuqMzwXbsXEAGH8LpyEK9AYi49ajyJ1zdLY6B5SPGP6xFLFfXVZ Lme/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
      // 04a: if_acmpne 055
      // 04d: bipush 1
      // 04e: goto 056
      // 051: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 054: athrow
      // 055: bipush 0
      // 056: istore 5
      // 058: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 05b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 05e: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 061: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 064: ldc2_w 1291618575201543
      // 067: invokedynamic ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ifeq 0f1
      // 06f: aload 0
      // 070: dup
      // 071: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 074: bipush 1
      // 075: iadd
      // 076: putfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 079: iload 5
      // 07b: ifeq 0bc
      // 07e: goto 085
      // 081: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 084: athrow
      // 085: aload 0
      // 086: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 089: sipush 20423
      // 08c: ldc2_w 1847109746730361919
      // 08f: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (IJ)I
      // 092: if_icmplt 0a0
      // 095: goto 09c
      // 098: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09b: athrow
      // 09c: ldc2_w -0.15
      // 09f: dstore 3
      // 0a0: aload 0
      // 0a1: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 0a4: sipush 23850
      // 0a7: ldc2_w 69927027369637585
      // 0aa: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (IJ)I
      // 0ad: if_icmplt 0bc
      // 0b0: aload 0
      // 0b1: bipush 0
      // 0b2: putfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.m$$aqHFEDENdTzUmmUq8SiATvkaKO5ZsGD3XAEDjS1EJibkKAJ2fajnvOD0l3c8r9CNO24C2kJ9F0041W8RE9VlpMDdeMgvyurTN I
      // 0b5: goto 0bc
      // 0b8: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0bb: athrow
      // 0bc: aload 2
      // 0bd: dload 3
      // 0be: ldc2_w 2078167794688648
      // 0c1: invokedynamic ì (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0cc: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0cf: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d2: ldc2_w 1866735181404555
      // 0d5: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 0dd: dload 3
      // 0de: ldc2_w 1537295065125333
      // 0e1: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w 1931208869856396
      // 0e9: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: goto 204
      // 0f1: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0f4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0f7: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 0fa: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 0fd: ldc2_w 1674605142611777
      // 100: invokedynamic ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ifeq 143
      // 108: aload 2
      // 109: dload 3
      // 10a: dneg
      // 10b: ldc2_w 2078167794688648
      // 10e: invokedynamic ì (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 116: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 119: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 11c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 11f: ldc2_w 1866735181404555
      // 122: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 12a: dload 3
      // 12b: dneg
      // 12c: ldc2_w 1537295065125333
      // 12f: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 1931208869856396
      // 137: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: goto 204
      // 13f: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 142: athrow
      // 143: aload 2
      // 144: dconst_0
      // 145: ldc2_w 2078167794688648
      // 148: invokedynamic ì (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 150: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 153: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 156: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 159: ldc2_w 1866735181404555
      // 15c: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: getstatic net/minecraft/util/math/Direction$Axis.field_11052 Lnet/minecraft/util/math/Direction$Axis;
      // 164: dconst_0
      // 165: ldc2_w 1537295065125333
      // 168: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 1931208869856396
      // 170: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 178: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 17b: getfield net/minecraft/client/network/ClientPlayerEntity.field_5992 Z
      // 17e: ifne 204
      // 181: aload 1
      // 182: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4.m$$MhnPGjya0pNF1pJvhMbPG9OPY2iK7wSHtdE5HDIZYHA8tWsbXveTK3WiAr6dY1uNx2AWtCXEWQF7uL95veGuXH15ExCbDXBwB Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 185: ldc2_w 1760718077581319
      // 188: invokedynamic ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: checkcast java/lang/Float
      // 190: ldc2_w 1747533903892128
      // 193: invokedynamic ì (Ljava/lang/Object;J)F bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: fconst_0
      // 199: fcmpl
      // 19a: ifeq 204
      // 19d: goto 1a4
      // 1a0: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a3: athrow
      // 1a4: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1a7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1aa: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1ad: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1b0: ldc2_w 1866735181404555
      // 1b3: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: dconst_0
      // 1b9: aload 1
      // 1ba: getfield me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4.m$$MhnPGjya0pNF1pJvhMbPG9OPY2iK7wSHtdE5HDIZYHA8tWsbXveTK3WiAr6dY1uNx2AWtCXEWQF7uL95veGuXH15ExCbDXBwB Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1bd: ldc2_w 1760718077581319
      // 1c0: invokedynamic ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: checkcast java/lang/Float
      // 1c8: ldc2_w 1747533903892128
      // 1cb: invokedynamic ì (Ljava/lang/Object;J)F bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: fneg
      // 1d1: f2d
      // 1d2: dconst_0
      // 1d3: ldc2_w 1230208412885370
      // 1d6: invokedynamic ì (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w 1931208869856396
      // 1de: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: aload 2
      // 1e4: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1e7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1ea: ldc2_w 1866735181404555
      // 1ed: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 1f5: ldc2_w 2078167794688648
      // 1f8: invokedynamic ì (Ljava/lang/Object;DJ)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: goto 204
      // 200: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 203: athrow
      // 204: aload 2
      // 205: aload 1
      // 206: sipush 27190
      // 209: ldc2_w 4326411180829491660
      // 20c: invokestatic me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.a (IJ)I
      // 20f: ldc2_w 1402735160737315
      // 212: invokedynamic ì (Ljava/lang/Object;IJ)D bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ldc2_w 1575915880634854
      // 21a: invokedynamic p (Ljava/lang/Object;DJ)[D bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: astore 6
      // 221: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 224: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 227: aload 6
      // 229: bipush 0
      // 22a: daload
      // 22b: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 22e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 231: ldc2_w 1866735181404555
      // 234: invokedynamic ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 23c: aload 6
      // 23e: bipush 1
      // 23f: daload
      // 240: ldc2_w 1455266265885670
      // 243: invokedynamic ì (Ljava/lang/Object;DDDJ)V bsm=me/mioclient/m$$55FXdxku5WkYQ4RddAxVg2QrIdQtzkkMkeb37cAWI0KmqJKsTseL5hWf1RoSI1cZQSTVSKQUTHGa5nkpj30HutoiCfzOpRiA4$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: return
   }

   public static String m$$I9X9Utzr6q1N195N9F1LMEoDU6JxYMvtlnyWhxEAT0dQ8X9sdUm5ZMvw8kvQ5efCNDttDcufne8n8yYxmk2kFD2loa0TT3sHf(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-45, -78, 122, -25, -29, -92, 98, -28, -69, 83, -19};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
