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
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

enum m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1 {
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] e = new Object[20];
   public static final String[] f = new String[20];

   public m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 7300825152049156736L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$ExKPZHLPhMwF6BZbhTlq84buDLzemtR5oL8N7zQCYLQkDYoMQ9ZsLZFCO8vICglrEi7i2NwjjRCj7cJrIuaYieL0uCyz2o7sK<"KwOohLuJd9wh07j2YAhf",1810193025>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$ExKPZHLPhMwF6BZbhTlq84buDLzemtR5oL8N7zQCYLQkDYoMQ9ZsLZFCO8vICglrEi7i2NwjjRCj7cJrIuaYieL0uCyz2o7sK<"XRCelgjukCBWgE9qVMJ6",153106856>()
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
               case 0 -> 28;
               case 1 -> 47;
               case 2 -> 52;
               case 3 -> 14;
               case 4 -> 61;
               case 5 -> 44;
               case 6 -> 32;
               case 7 -> 39;
               case 8 -> 1;
               case 9 -> 55;
               case 10 -> 11;
               case 11 -> 41;
               case 12 -> 24;
               case 13 -> 23;
               case 14 -> 6;
               case 15 -> 7;
               case 16 -> 34;
               case 17 -> 3;
               case 18 -> 25;
               case 19 -> 17;
               case 20 -> 19;
               case 21 -> 27;
               case 22 -> 53;
               case 23 -> 58;
               case 24 -> 35;
               case 25 -> 49;
               case 26 -> 45;
               case 27 -> 29;
               case 28 -> 48;
               case 29 -> 36;
               case 30 -> 8;
               case 31 -> 22;
               case 32 -> 46;
               case 33 -> 33;
               case 34 -> 51;
               case 35 -> 40;
               case 36 -> 63;
               case 37 -> 2;
               case 38 -> 12;
               case 39 -> 57;
               case 40 -> 31;
               case 41 -> 54;
               case 42 -> 5;
               case 43 -> 37;
               case 44 -> 18;
               case 45 -> 13;
               case 46 -> 20;
               case 47 -> 60;
               case 48 -> 56;
               case 49 -> 59;
               case 50 -> 10;
               case 51 -> 43;
               case 52 -> 15;
               case 53 -> 30;
               case 54 -> 4;
               case 55 -> 50;
               case 56 -> 62;
               case 57 -> 9;
               case 58 -> 16;
               case 59 -> 38;
               case 60 -> 21;
               case 61 -> 42;
               case 62 -> 0;
               default -> 26;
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
      e[0] = "j\b%e\tyj\b29\u0005vpC2'\u0005cw2cx\\";
      e[1] = "u\u0007~:eDu\u0007ifiKoLixi^h=8 ;";
      e[2] = "@R%U6*@R2\t:%Z\u00192\u0017:0]h`Hir";
      e[3] = "\u0016z\u0001fD\u0012\u0016z\u0016:H\u001d\f1\u0016$H\b\u000b@D{\u0019B";
      e[4] = "G8F5\u0006/I1\u0001=\u00014\u00040L|\u0002#f<8\b!qY\u000e\u0002\f\u001c\u0014y4Qn\b0m\u0012\u001a\u0000\"\u001as\u001086W\u0010]\u0004;\u001c\u0004\u0011\u001c1\u0004!\u001e*`o1j>u\u001ah\n\"\t&Ln=\u0014V+~j\u0005 &6\u0013\u001aX,(9y1\u001c<V\u001a~-1\u000e\u000e2`\f8*\u0000\u000eM7%j\u0004";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "@F_ lw^NEo$wDD](-l\u0004w[$&kIF]$";
      e[7] = "#'\u001dE^\u0011-.ZMY\n`/\u0017\f_4+(zaNM~)\nLA7? G]eF?:@xo3\u0003z\u0002Re\u0017{\u0012r\u001eg<\u0000sea\u0005\n\u0016u\n\u001d\u000f\u0011\u001f(W\u007f|\u0018\u0005\u0018AP_=\u0002\u0006Ry\u000f\u0014\u0001{cJc\r\n\u001akj\u00029=\bT\\{\u0012|%xJu= $Ddq";
      e[8] = "_3D~\u0010.Q:\u0003v\u00175\u001c;N7,\nK0\u0005P) V'8@4\u000eZ\u0019\u0000cL\u0014K3.r#*a\u0006=q\u001avqb\u001ak\u001f\u0014U8 A\u001a0w<-&)%}2=p\u001f\t\u007f#[W\u001c3A\u0015\u0018g#\n\u000b\u00019X\u00136B!2P\u0010\t`\u001a\b{-$\u0002`=a;\u0004ub\t`\u001d";
      e[9] = "%#9\u0006c\u0017%#.Zo\u0018?h.Do\r8\u0019|\u001a7I";
      e[10] = "&p\b\f~[&p\u001fPrT<;\u001fNrA;JM\u0010%\n";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "v\tF\u001f\u0004F}\u0006WPeHv\rS\n";
      e[13] = "g\u001bz]8:?\n#\u0015Y93\u001dsH5\u000bcQ)\u001eY7<\u0002*J9\"o\u001d\u0013";
      e[14] = "\u0011iw\u0010\u0019\u000e\u0016+6\u0018`\u0002\u0006yQ\u0011_=PokG\u0002=A0Q`^>J\r~y\u001b\u0003z\u0013Kg\u001d\tU)IH/%eeP{\u000b\u0007k\u001b^@?\u0017Nnll\u0000 \u0010\u0004^S\u001b.Q\u0013Ew!\u000ep\u001eeO\u001f6u(mo1\bu92T-\u001a\u0015kJE\u001d'M\u0017@V+\u0003\u0010\u0015o)Y\u001dC'mO\u0001\f\u001ao\f\u0012\u0003\u0016O.rT\u0007\u0018LU0C\u000b\t\u0015mf@\u000b\u001e*";
      e[15] = ":!\u007fGm.j1{[\u001c3+gu~U\u0007=1/O_,E\u000fyj&i[\n$zP\u0007a\u0004]G$\u00066\u001a%[n+u\u0006x\u0016BjG\u0006$HV\u0006n\nM_Y7K2/o\"4C\u0001]Ic\u00158uD\u001c@6E\ny\u001e]\u0016G4w\u001cb\u001dX\tS\u0017q\u001bf-s~$:H\u0019R& <l%+\u001ev?l2\u0014\u001d\u007f'b0j[{)aK/Em3|5iAc0\u0007";
      e[16] = ">3j5\u0017\u001c?7ylfC/a{r\u0017IN\u001d2U\u0017i\u007fvWk\u001fy8}oo\u0003Y3\u0011Bp\u000f_:\u0007dn!WG\u00042mXvJ'w_'An\u00062I\\v32T?\u0002Jm\u001cr7\u0004\u0018a2f5:Dy$2K6K<2T]\"kN${v\u001d\u0018e\u00061_Vy2\u00039\u000fXF~2ec\u0014@j7\t0]\\`r0fW\u001c{M94\u0007\u001ff<xh\u0000@\u0003";
      e[17] = "i\u0013We,\u0014|@H\\,\u0019~\u0011S0\u001eM:I\t\\4J:\u0003S1&M{q";
      e[18] = "FP\b~hu\u001eAQ6\tv\u0012V\u0001keDD\u0017Y16\u0013E\u001b\\iso\u0010D\u00046\t";
      e[19] = "\u0012\u0003LysDB\u0013He\u0002Y\u0003E\u001fsHqw*cA<UERJ#]Qr\u0007~b\u007fuJ-~~9@i8DWyUJ(xCD[O\"\u0017&}Fl\u0014wrsX^\u0007VH>\u0006a\nzFxDi'\u0018GsFSTug@GfV\u001au:\u0000t\u0007JigfNTWr\u007f\f@\u0003f\u00189_^\f\\f\u007f[P\u000f'#aMJ\u0012YeeCIi\u0017#c\u0005J\u0018V\u007fdZ/";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 237 && var6 != 233 && var6 != 243 && var6 != 165) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 246) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'o') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 237) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 233) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 243) {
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
            "me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1"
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
               var21 = f(911628130408625L);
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
               var21 = f(911628130408625L);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8107;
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
               var10 = f(911628130408625L);
            }
         }
      }
   }

   public Vec3d m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(TameableEntity var1) {
      try {
         if (b<"ö">(var1, 1302595147190330L) != null) {
            return null;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      int var2 = b<"o">(b<"o">(var1, a(12114, 7900570573778759931L), 1022613534016398L), a(18350, 1982925971585193988L), 1070747845287817L);

      try {
         if (var2 == -1) {
            return null;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      b<"o">(var2, a(11655, 1781296318916997676L), 1364899106457400L);
      b<"o">(var1, Hand.field_5808, 1139975351795260L);
      return b<"ö">(b<"ö">(var1, 967783260471428L), 1233006928720415L);
   }

   public static String m$$ExKPZHLPhMwF6BZbhTlq84buDLzemtR5oL8N7zQCYLQkDYoMQ9ZsLZFCO8vICglrEi7i2NwjjRCj7cJrIuaYieL0uCyz2o7sK(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{105, 50, 114, -92, -66, 98, 54, 104, 15, 100, -91, -24, -39, 12, -103, 120, -102, 22, 56, -52};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
