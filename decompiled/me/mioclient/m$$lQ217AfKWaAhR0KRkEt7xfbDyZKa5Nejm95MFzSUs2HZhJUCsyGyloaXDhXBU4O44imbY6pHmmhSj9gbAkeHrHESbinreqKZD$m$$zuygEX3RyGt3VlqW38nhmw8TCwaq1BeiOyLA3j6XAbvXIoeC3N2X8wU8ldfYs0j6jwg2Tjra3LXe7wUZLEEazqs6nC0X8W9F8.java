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

public enum m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
   implements m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 {
   m$$x3OYz9hnK0rFUFsH8pXXs4k9PqadTlnp3SxeDt9mCzJ9ZEZll13p0m4RFEf3acvDCKJPInKfKR3FYAZRuhpVWmk5Bewozr7Ch,
   m$$LdIO4JDFH8x0ksZZKqZ4rmarpvfaZLHM8mlTzzYWHlPRpPYxpCxm871auv6aWjUFvdkuheCBi3iRlSdzNSYegRKyNetdLr7AS,
   m$$QdVxAdwac8ahnnjxxJhZBQAyPd6p7Ojs4dDUlpbS87lX64WffI0KmsYfuAwY1BaFnJ5i9RaVC7wX1HcmOXxLsW8o7rhEHl4nb;

   public final String m$$ByDuoBmD7g2CflMpsKnkUsG5QkKUFvCXUNQTpHSwcKRns0wuJTLuePncjGfE7GOdusoVyVO9dKrxIraWMGWrTyAZJyaBQpirU;
   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   @Override
   public String getName() {
      return this.m$$ByDuoBmD7g2CflMpsKnkUsG5QkKUFvCXUNQTpHSwcKRns0wuJTLuePncjGfE7GOdusoVyVO9dKrxIraWMGWrTyAZJyaBQpirU;
   }

   public m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      String var3
   ) {
      this.m$$ByDuoBmD7g2CflMpsKnkUsG5QkKUFvCXUNQTpHSwcKRns0wuJTLuePncjGfE7GOdusoVyVO9dKrxIraWMGWrTyAZJyaBQpirU = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[6];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$uYhiDWHUF50KOJ5r4n8UCs0zyuPdigEBYL39gTF7euyYHRk6jAdjiZHkYfuWvMRpXwLqsZsTyHFIQoS7iDM9UVuOsArwYi34v<"L2MI8TQkBUEbLnzvsQQE",1108438380>())
         .length();
      char var2 = 7;
      int var8 = -1;

      label53:
      while (true) {
         byte var10000 = 61;
         String var10001 = var3.substring(++var8, var8 + var2);
         byte var10002 = -1;

         while (true) {
            label48: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               byte var32;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label48;
                  }

                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var36[var10006] = (char)(var36[var10006] ^ var32 ^ switch (var6 % 7) {
                     case 0 -> 30;
                     case 1 -> 7;
                     case 2 -> 78;
                     case 3 -> 59;
                     case 4 -> 110;
                     case 5 -> 107;
                     default -> 4;
                  });
                  var6++;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var32 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var32 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var29 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var0[var4++] = var29;
                  if ((var8 += var2) >= var5) {
                     m$$x3OYz9hnK0rFUFsH8pXXs4k9PqadTlnp3SxeDt9mCzJ9ZEZll13p0m4RFEf3acvDCKJPInKfKR3FYAZRuhpVWmk5Bewozr7Ch = new m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
                        var0[1]
                     );
                     m$$LdIO4JDFH8x0ksZZKqZ4rmarpvfaZLHM8mlTzzYWHlPRpPYxpCxm871auv6aWjUFvdkuheCBi3iRlSdzNSYegRKyNetdLr7AS = new m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
                        var0[4]
                     );
                     m$$QdVxAdwac8ahnnjxxJhZBQAyPd6p7Ojs4dDUlpbS87lX64WffI0KmsYfuAwY1BaFnJ5i9RaVC7wX1HcmOXxLsW8o7rhEHl4nb = new m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
                        var0[2]
                     );
                     return;
                  }

                  var2 = var3.charAt(var8);
                  break;
               default:
                  var0[var4++] = var29;
                  if ((var8 += var2) < var5) {
                     var2 = var3.charAt(var8);
                     continue label53;
                  }

                  var5 = (var3 = (String).m$$uYhiDWHUF50KOJ5r4n8UCs0zyuPdigEBYL39gTF7euyYHRk6jAdjiZHkYfuWvMRpXwLqsZsTyHFIQoS7iDM9UVuOsArwYi34v<"lN0Qa9vEjzvx6eyWCrDq",600130712>())
                     .length();
                  var2 = 4;
                  var8 = -1;
            }

            var10000 = 49;
            var10001 = var3.substring(++var8, var8 + var2);
            var10002 = 0;
         }
      }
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
               var10 = b(400944607514324L);
            }
         }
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
               var21 = b(400944607514324L);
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
               var21 = b(400944607514324L);
            }
         }
      }
   }

   public static void a() {
      a[0] = "wAFg\fryH\u0001o\u000bi4IL.\tL(\u0015_K\u0003VME)b7-Qv\u0003O\u0011*bB\nN\u001cGQE]D\u0000ww\u001d]G#gIq\u001b8-Grn=I\u0016d]]\u0004e\u0004E^L0H0)U\u0010\\c\b\u007fC\u0012\u0018B\bprw\u00023\u0002\u007f[O\rB\u0017U_w\nc\u000bo\u007fU#P!9w\u0000Lp\u0010d}a097d]P[\\\tlM\u0017Pd\rpm\u001c<I\u0012|k\u0015*o\fRch)9\u000f+Be\n|=TuA+9+/B\u001c\u001f_]q~B1yUw,N\u001fmWIpV\t9)E\u007f\u0013\u001f_?Q_a\tp\u0014n,J+:=%M\u001d.2";
      a[1] = "3fa\u0005\u0015^\u0001Eo\fRV\u0006^\"\r\u001f\u0017\u0004{>Q\fr\u000ea[\u0001z[:\u001aG2Pv\u001c\u001dt\u0006Yw\u0011pG\u0001\u000e}\r@aY\u000e~.P_5H\u0001 pd*np\u001bSK\u0019W\\\trH\bcq=\u001eCT\u000fZ\u0005HUVK{\u0005Gd3Q\n\u000fHM\u000b^{\u001abI3YZ\u0006Xi\u0011pi,\u000eaD\u001fI\u001dSk%c\u0000:SK\u0014\be\u0004[[S\u0003]\u0000G{Xop\u001fK}QyV\u0001eu,z\u0000\u0002\u001cT!YE0cc\u0005x\u0000&\u0018TXLfPFh\u0006b@X@:\nLTZ~f\u0012Z\u0000$riWLf2fI%ZI\u0019Y:\u000ex\u00030\u0012[Y}\u000bS";
      a[2] = "C[,lFOHT=#-M\\W";
      a[3] = "k@]\u0005oP`OLJ\u0002P`RX";
      a[4] = "\u0017\u001bn];;\u001c\u0014\u007f\u0012F#\u000f\u0013v[";
      a[5] = "\u0011\b\u001bd-V\u001a\u0007\n+LX\u0011\f\u000eq";
      a[6] = "O\u0004w\u000f\u001e\b\u001dU}7\u001d\u0015\u000f|ih'exd.G\u0017DyurKAb|AIG9FEuP|(\u007faauy\u0018ehVqG\u0006\b\u001aoYi\u001ca\u007fsU\u00076Z]ohy\u0000\u007fhFDs>icCwj8E@\\Wm4_SEo^Ei\u0018exe\u0016FxgSM<@L\u0000\u0014\u000eDPGVlY\u0000Y\u0018?";
      a[7] = "$t7\u0002^\u0019qb~\u0001.Vtwr\fiF\u001d)v\u001fGJywv\u0005U('o}\u000f\u0015\u0010g|2\u001b.\u0011z+l\u0011\u001fDlboa";
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 193 && var6 != 202 && var6 != 251 && var6 != 'd') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'Z') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 250) {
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
            } else if (var6 == 202) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 251) {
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
            "me/mioclient/m$$lQ217AfKWaAhR0KRkEt7xfbDyZKa5Nejm95MFzSUs2HZhJUCsyGyloaXDhXBU4O44imbY6pHmmhSj9gbAkeHrHESbinreqKZD$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
               case 0 -> 43;
               case 1 -> 56;
               case 2 -> 60;
               case 3 -> 15;
               case 4 -> 48;
               case 5 -> 35;
               case 6 -> 23;
               case 7 -> 45;
               case 8 -> 25;
               case 9 -> 11;
               case 10 -> 59;
               case 11 -> 31;
               case 12 -> 38;
               case 13 -> 34;
               case 14 -> 49;
               case 15 -> 44;
               case 16 -> 0;
               case 17 -> 61;
               case 18 -> 40;
               case 19 -> 9;
               case 20 -> 28;
               case 21 -> 57;
               case 22 -> 24;
               case 23 -> 41;
               case 24 -> 50;
               case 25 -> 4;
               case 26 -> 54;
               case 27 -> 26;
               case 28 -> 17;
               case 29 -> 12;
               case 30 -> 42;
               case 31 -> 39;
               case 32 -> 62;
               case 33 -> 19;
               case 34 -> 20;
               case 35 -> 58;
               case 36 -> 8;
               case 37 -> 2;
               case 38 -> 22;
               case 39 -> 1;
               case 40 -> 13;
               case 41 -> 18;
               case 42 -> 63;
               case 43 -> 51;
               case 44 -> 3;
               case 45 -> 30;
               case 46 -> 16;
               case 47 -> 5;
               case 48 -> 33;
               case 49 -> 27;
               case 50 -> 6;
               case 51 -> 36;
               case 52 -> 46;
               case 53 -> 53;
               case 54 -> 55;
               case 55 -> 10;
               case 56 -> 21;
               case 57 -> 47;
               case 58 -> 32;
               case 59 -> 37;
               case 60 -> 14;
               case 61 -> 7;
               case 62 -> 29;
               default -> 52;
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static String m$$uYhiDWHUF50KOJ5r4n8UCs0zyuPdigEBYL39gTF7euyYHRk6jAdjiZHkYfuWvMRpXwLqsZsTyHFIQoS7iDM9UVuOsArwYi34v(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-116, 32, -128, 24, 7, -103, 68, 112, 30, -89, 49, -89, 85};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
