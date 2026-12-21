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
import me.mioclient.m..CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm;
import net.minecraft.util.InvalidIdentifierException;

enum m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$1 {
   public static final long a;
   public static final Object[] d = new Object[14];
   public static final String[] e = new String[14];

   public m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$1(String var3) {
   }

   static {
      b();
      long var0 = 3667469276483502158L;
      long var10002 = 9182775097442567936L ^ var0;
      byte var10001 = -1;
      a = var10002;
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (e[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 60;
               case 2 -> 8;
               case 3 -> 24;
               case 4 -> 0;
               case 5 -> 35;
               case 6 -> 36;
               case 7 -> 49;
               case 8 -> 15;
               case 9 -> 4;
               case 10 -> 20;
               case 11 -> 37;
               case 12 -> 22;
               case 13 -> 14;
               case 14 -> 27;
               case 15 -> 7;
               case 16 -> 9;
               case 17 -> 11;
               case 18 -> 42;
               case 19 -> 28;
               case 20 -> 3;
               case 21 -> 33;
               case 22 -> 50;
               case 23 -> 16;
               case 24 -> 40;
               case 25 -> 62;
               case 26 -> 47;
               case 27 -> 31;
               case 28 -> 51;
               case 29 -> 19;
               case 30 -> 41;
               case 31 -> 38;
               case 32 -> 21;
               case 33 -> 39;
               case 34 -> 45;
               case 35 -> 55;
               case 36 -> 44;
               case 37 -> 26;
               case 38 -> 56;
               case 39 -> 59;
               case 40 -> 6;
               case 41 -> 1;
               case 42 -> 18;
               case 43 -> 61;
               case 44 -> 23;
               case 45 -> 63;
               case 46 -> 25;
               case 47 -> 32;
               case 48 -> 58;
               case 49 -> 43;
               case 50 -> 12;
               case 51 -> 5;
               case 52 -> 10;
               case 53 -> 30;
               case 54 -> 48;
               case 55 -> 46;
               case 56 -> 2;
               case 57 -> 29;
               case 58 -> 54;
               case 59 -> 34;
               case 60 -> 17;
               case 61 -> 52;
               case 62 -> 57;
               default -> 53;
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

            e[var2] = new String(var10);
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
         if (var6 != 227 && var6 != 'G' && var6 != 'd' && var6 != 205) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'V') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 217) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 227) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'G') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'd') {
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
      d[0] = "]k\u001ccb3Vd\r,\u00051Co\rg>";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "Wk-OL\u0017YbjGK\f\u0014c'\u0006r\u0001`H7Fh;\tYW\u0015R\u0002@:jhI\u001e{KJZ]1C;OzW=\u007fgdgO,B;YJT@\r~@\u0016o\u0012QkJ\u0010@(QY2\u0010N/P?g@|-V~0em0o9e[b\u0001xA6qJ)\u000eFWUi\bM<aC\u0013";
      d[3] = float.class;
      e[3] = "java/lang/Float";
      d[4] = "?\u0010\u0012\n8y1\u0019U\u0002?b|\u0018\u0018C<q8BP(\u0016|0\u001bl\f6S\u001f\u0014^&4z\u001a\u0001m/9z\u001c&w\ned\u0010BY\u0017\u0001y5\u001fz\u0001<~11o\u0016dR=\u001d\n1\u0002/j1R4i|%!IP7'kDx\b\u0018\"'CN\u00039e!\rM\u001f\u0005p'7r\u0016\to\u001b\u0016U!d";
      d[5] = "{NT\u000eO2pAEA.<{JA\u001b";
      d[6] = "<\u0001GX<\u007f2\b\u0000P;d\u007f\tM\u0011\u0016Z\u001c&\u001d^/u%0(y\u001bV=+\u001d\u0001gue.,t9#\u001e\u0000\rT<v%\r\u001cV=Z4\n\\e>q\u001e\u000e?\u0005d^$2_d2X\u001b\u0005Pfe^\u001b\b\fs1q3W&G\u0014_4\u0005\u0007T$f\t\u000e\u0019Da\\c\u0016\u001b\u0004fq\u001b :c8";
      d[7] = boolean.class;
      e[7] = "java/lang/Boolean";
      d[8] = "/\u0007;-S\u00152\u0012c\u000f\u0012\u0018*\u0014";
      d[9] = "B\u0006:\u001e1%C\u0017q'=xS\"jC!s/\u0002l\u001dc\u007fT\u0001yJ\\";
      d[10] = "Y\bJWP%P\u0019N\u0014j>L^-/R\u0004Q+\u0011V\t=*\u001f\u001e\u0011\u0003=\u0011\u000f'\f\u000b\u0011:\u001fG\u001f\u00167\u00195\u00073$5\t\u0014/]Sf\u0010-G<\u000e\u001a\u0005\u0003\u0012&&\u0017#-*2.>^=\u001a\u0016Q\u001f+\u0003FU\u0013%8-*5\r\u0010\n\u0017\u0017\u0012\u0003&\\H:S&:_\u001b\u0005\u0011\u0000$\u0012;=mP1\fN\u0016\u000b\u001bb\u0007\u0000w";
      d[11] = ".o&\u0013z\u001b+=0\t\u0007\u0015x+\n\u0004c\u0007xWo\u0014x\u0013g)j\u000bx\u0005\u0015";
      d[12] = "9Y,\u0004^\u00079S$Lg\u0004)\u001a-Q[\u000fUUka\u0000Q:\\\u0016PY^{\\,\u0000+,~\u007f.`\u0000\u0018g\\.L),i_dB_\u001e?_\u0004b\u001d\u00109H\u0011s\b+KX5_+/Z\u007f\b\u0001\u0002\u0000xS\u0007P(\u0013lm1L!\u001eT[7@]Pun\to\u0015\u0019{d\rz\f\rE|/>\u0019\u000e?\t4E\u001a\u001bh6h\u0001V\r\u007fG-\u000e\u0018\u0005\u0005";
      d[13] = "\u000b\u0018;C>\u000f\u000b\u00123\u000b\u0007\f\u001b[0\u0004v\u0006z'y#v&KL\u001c\u001d~6\fG$\u0019b\u0016\u0007+\t\u0006n\u0010\u000e=/\u0018@\u0018s>y\u001b99~\u001d<)F\u000eZ<y?=9\u0007\b\u001fIc\u0005Y&9AeWU\b-C[\u000bM\u001ey=W\u0004\b\b\u001f+C$z\u001e0\u0000|WQ<z)76\u00069ry9VI\u001d(\u0013x\u0015\u000b\rB\u0007hS\b\u00169\u0004}\u00047I}\u0007m\u0003]\b>E}i";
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
            "me/mioclient/m$$WyZF4dMC3WT7wzz4iJlfAEIxxIy5LXrEEigEjTx5Zhq87pC4JjkeI2ePkW12kWj1dbYUlp3GHHU7fyGyBO5SoQ4HTwLpw2ba6$1"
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = e[var2];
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
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(380560317368720L);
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
                     d[var2] = var17;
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
               var21 = f(380560317368720L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(e[var2]);
            d[var2] = var3;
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     d[var2] = var11;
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
               var10 = f(380560317368720L);
            }
         }
      }
   }

   public Color m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$zqZ6ERKL8aNGtzuf4dz8cXvw1rv61SI8tVP4RFCtUjd1oOwgjk4FRksEeuka79ESNZP2gjSkdVXIgTFoS1Tpsem3IMKZ4Ul4q var1, float var2
   ) {
      try {
         if (b<"V">(
            (CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm)var1.m$$r3oVCsNsPQXXq17UCjth1xlb7awWG6PjBGdjMxBgjb9Ej5QngYaLOs3LAppUPk3TXYh0ckSfbZ32pi5AszrdC42W9k0oC7UHl,
            (int)a,
            880592272064376L
         )) {
            return b<"V">(
               (CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm)var1.m$$r3oVCsNsPQXXq17UCjth1xlb7awWG6PjBGdjMxBgjb9Ej5QngYaLOs3LAppUPk3TXYh0ckSfbZ32pi5AszrdC42W9k0oC7UHl,
               (Color)b<"V">(var1.m$$r3oVCsNsPQXXq17UCjth1xlb7awWG6PjBGdjMxBgjb9Ej5QngYaLOs3LAppUPk3TXYh0ckSfbZ32pi5AszrdC42W9k0oC7UHl, 798107453413008L),
               (int)(
                  var2
                     * b<"V">(
                        (Integer)b<"V">(
                           var1.m$$6gpx1Wavx1AeLF0aHVRJFlpo82e48UwF3mLOUlFy1NsAno5Dm5XpkrFmCxRR9Adqn1WtD7vfBVZcdPjVIBkhINYPaEyd6w7bB, 798107453413008L
                        ),
                        648819317602354L
                     )
                     * b<"Ù">(762217507655826L)
               ),
               934654303340900L
            );
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return (Color)b<"V">(var1.m$$r3oVCsNsPQXXq17UCjth1xlb7awWG6PjBGdjMxBgjb9Ej5QngYaLOs3LAppUPk3TXYh0ckSfbZ32pi5AszrdC42W9k0oC7UHl, 798107453413008L);
   }
}
