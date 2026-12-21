package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

enum m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3 {
   public static final Object[] a = new Object[20];
   public static final String[] b = new String[20];

   public m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3(
      String var3
   ) {
   }

   static {
      b();
   }

   public static int e(long var0) {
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
               case 0 -> 15;
               case 1 -> 55;
               case 2 -> 26;
               case 3 -> 61;
               case 4 -> 42;
               case 5 -> 24;
               case 6 -> 45;
               case 7 -> 8;
               case 8 -> 13;
               case 9 -> 39;
               case 10 -> 4;
               case 11 -> 63;
               case 12 -> 60;
               case 13 -> 40;
               case 14 -> 5;
               case 15 -> 9;
               case 16 -> 16;
               case 17 -> 10;
               case 18 -> 14;
               case 19 -> 20;
               case 20 -> 21;
               case 21 -> 59;
               case 22 -> 12;
               case 23 -> 18;
               case 24 -> 33;
               case 25 -> 28;
               case 26 -> 37;
               case 27 -> 54;
               case 28 -> 17;
               case 29 -> 3;
               case 30 -> 22;
               case 31 -> 57;
               case 32 -> 44;
               case 33 -> 38;
               case 34 -> 52;
               case 35 -> 32;
               case 36 -> 41;
               case 37 -> 34;
               case 38 -> 36;
               case 39 -> 30;
               case 40 -> 51;
               case 41 -> 0;
               case 42 -> 1;
               case 43 -> 43;
               case 44 -> 48;
               case 45 -> 35;
               case 46 -> 58;
               case 47 -> 11;
               case 48 -> 53;
               case 49 -> 29;
               case 50 -> 49;
               case 51 -> 50;
               case 52 -> 25;
               case 53 -> 7;
               case 54 -> 47;
               case 55 -> 56;
               case 56 -> 6;
               case 57 -> 31;
               case 58 -> 62;
               case 59 -> 27;
               case 60 -> 2;
               case 61 -> 23;
               case 62 -> 46;
               default -> 19;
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

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 224 && var6 != 'M' && var6 != 'B' && var6 != 240) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 192) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 222) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 224) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'M') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'B') {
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
      a[0] = "\u001fMX|r0\u001fMO ~?\u0005\u0006O>~*\u0002w\u001bf)";
      a[1] = "{@,r\u001bw{@;.\u0017xa\u000b;0\u0017mfzikO'";
      a[2] = "f@:w\u0005\u0016f@-+\t\u0019|\u000b-5\t\f{z\u007fjZN";
      a[3] = boolean.class;
      b[3] = "java/lang/Boolean";
      a[4] = "(\u0019\u001aZ+1(\u0019\r\u0006'>2R\r\u0018'+5#\\G~";
      a[5] = "VE@,VpVEWpZ\u007fL\u000eWnZjK\u007f\u00066\b";
      a[6] = "\u001bFkQ\t\\\u001bF|\r\u0005S\u0001\r|\u0013\u0005F\u0006|.LT\f";
      a[7] = "HvNQ7RF\u007f\tY0I\u000b~D\u0018\u000bv\\u\u000f\u007f\u000e\\Ab2o\u0013rM\\\nLkh\\v$]\u0004VvC7^=\nf'\u0010D8hB}*n=L`y'\t\u000eYjw7_8uhfQx;OVP\u0012H\u0004v\u001cD3w4JUd8\u007f7uw_\u0002T\nX\u0015%7N\u001cxb'\u0003O:";
      a[8] = "\u0015hnE1\b\u0015hy\u0019=\u0007\u000f#y\u0007=\u0012\bR+YeV";
      a[9] = "$W6K'T$W!\u0017+[>\u001c!\t+N9msW|\u0005";
      a[10] = void.class;
      b[10] = "java/lang/Void";
      a[11] = "N):l'mE&+#FcN-/y";
      a[12] = "\u0004e9zx~\u0000wz~\u0003`Pva}oR\u0000:;+\u0003>Tkox~oO:=\u001a";
      a[13] = "d \u001b.Epbg\u0010\u0010R\"'?\u0007|`qcc_\u0010\u000e\u007fg6\u0019a\nua``";
      a[14] = "!\u001a{0+Z%\b84PDu\t#7<v&IsiP\u0018(I*)!\u001c\"O|Pj@j\t.mn\u0010&\rC";
      a[15] = "\u0010\u001ecZnOJ@2\u0019^L\u0001\u0003~X/F`\u007f7\u007f/fQ\u0014RA'v\u0016\u001fjE;V\u001dsGZ7P\u0014eaD\u0019Xif7G`ydEru\u001fN@d7cdy\u001dPQ\u0015:EC~w\u001d<\u0017OPc\u001f\u0002KWF7a\u000eD\u0012PQw\u001ad`F~\\%\u0017Kd4unv\u001ca<%`\u0011JVvH;SQ_\f\u001b IV^s\u001f#R\u0016/3\u0018\"\u0012\u001d\u0015=_dT-";
      a[16] = "<\u001eYm\u0017bm\u0005\b?uzj\u000bXd\u0019H>O\u0000>u$uHA`\u0012u:\u0015Z\u0003";
      a[17] = "6Ad\u00007k2S'\u0004LubR<\u0007 G4\u0013d]s\u00103B%\u001a-i\u007f\\0\u0002L";
      a[18] = "8{ZYAL<i\u0019]:Rlh\u0002^V`;(Y\u0005\u00077;u\u0010EW\n?%\\A:";
      a[19] = " \u0006R\u0017,!$\u0014\u0011\u0013W?t\u0015\n\u0010;\r'PUMW`x\u001b\u0016\u001ajd(W\u0012w";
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
            "me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3"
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(838478267866031L);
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
               var21 = f(838478267866031L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(838478267866031L);
            }
         }
      }
   }

   public Vec3d m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(TameableEntity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 1378237828022129
      // 04: invokedynamic À (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifne 1f
      // 0c: aload 1
      // 0d: ldc2_w 1321392915640687
      // 10: invokedynamic À (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: ifeq 59
      // 18: goto 1f
      // 1b: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1e: athrow
      // 1f: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 22: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 25: aload 1
      // 26: ldc2_w 1246767824223566
      // 29: invokedynamic À (Ljava/lang/Object;J)Lnet/minecraft/entity/LivingEntity; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: if_acmpne 59
      // 31: goto 38
      // 34: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 37: athrow
      // 38: aload 1
      // 39: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3f: ldc2_w 962930622296684
      // 42: invokedynamic À (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 1004723553452242
      // 4a: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ifeq 5f
      // 52: goto 59
      // 55: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 58: athrow
      // 59: aconst_null
      // 5a: areturn
      // 5b: invokestatic me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5e: athrow
      // 5f: aload 1
      // 60: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 63: ldc2_w 1097468908616384
      // 66: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 1
      // 6c: ldc2_w 877309920184725
      // 6f: invokedynamic À (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w 1170534121586843
      // 77: invokedynamic À (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$mcLaPPN1sSjTsTSi96gpGOrXMZYMPn8PwYSDkQ6llyqjJ2Y2Q505bzfff3UL9kT7mxIv9G0tGySltd9ZTpYVarJQProNgjM2k$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: areturn
   }
}
