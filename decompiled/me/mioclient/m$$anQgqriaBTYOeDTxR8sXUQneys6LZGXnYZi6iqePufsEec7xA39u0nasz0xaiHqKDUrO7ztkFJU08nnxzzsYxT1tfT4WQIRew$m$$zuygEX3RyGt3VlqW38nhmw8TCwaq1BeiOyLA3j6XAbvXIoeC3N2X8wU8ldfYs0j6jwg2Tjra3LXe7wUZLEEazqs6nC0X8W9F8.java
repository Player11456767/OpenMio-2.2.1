package me.mioclient;

import com.mojang.brigadier.arguments.ArgumentType;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..1jOWsTPtmbJw41RuZ4W3HsnOh1UrckOKRyWBrJ2dTlnNzMWmXIoAwZsov6KCypcHhvjIkeyolQqDs34vtSdJ8oD9yR8jOJlp0;
import me.mioclient.m..ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

enum m$$anQgqriaBTYOeDTxR8sXUQneys6LZGXnYZi6iqePufsEec7xA39u0nasz0xaiHqKDUrO7ztkFJU08nnxzzsYxT1tfT4WQIRew$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$b10aPwHp9WHltcrHcF9KeUpQiY2RIaAEJx98BQLFInQC3MXSSPgbtX9VKJ8KeRrOgX9sW3clXvaFp4Ndsy2BVKkCRkxkVwgsX,
   m$$58OuRakq0XssvhkhuzQSVCtWRfZ6B6iONjpUXiw6tgaCvGgal3aKfq17SPgBnHLN4Fdgx1lL46Xw9jBZGISJ9yc7V2btIqjMy;

   public final ArgumentType m$$TXylvkyqMNi8NNtWK7tzpRW4i7OWHZ3YDSjNiDIn7jI0wgIjcyV2UtbY4chalhhzBxTQABDYagRkSQFRTETGqoRnKl8OV6xDL;
   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   public m$$anQgqriaBTYOeDTxR8sXUQneys6LZGXnYZi6iqePufsEec7xA39u0nasz0xaiHqKDUrO7ztkFJU08nnxzzsYxT1tfT4WQIRew$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      ArgumentType var3
   ) {
      this.m$$TXylvkyqMNi8NNtWK7tzpRW4i7OWHZ3YDSjNiDIn7jI0wgIjcyV2UtbY4chalhhzBxTQABDYagRkSQFRTETGqoRnKl8OV6xDL = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[2];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$h6I91pwDlkjaXzW1qQdpLhSH7holTVk0Ay1BAdnkGApUReCnmjMgdZY0BflCRzVyIDtpDadtXIh6hmODDtWh3p5QZLLYK8p4b<"qNeULJLrmMD86rPzx0aN",491785865>())
         .length();
      char var2 = 6;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 91;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 91;
               var10006 = var6;
            } else {
               var13 = 91;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 91;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 100;
                  case 1 -> 67;
                  case 2 -> 61;
                  case 3 -> 49;
                  case 4 -> 89;
                  case 5 -> 61;
                  default -> 38;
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
            m$$b10aPwHp9WHltcrHcF9KeUpQiY2RIaAEJx98BQLFInQC3MXSSPgbtX9VKJ8KeRrOgX9sW3clXvaFp4Ndsy2BVKkCRkxkVwgsX = new m$$anQgqriaBTYOeDTxR8sXUQneys6LZGXnYZi6iqePufsEec7xA39u0nasz0xaiHqKDUrO7ztkFJU08nnxzzsYxT1tfT4WQIRew$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               new ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM()
            );
            m$$58OuRakq0XssvhkhuzQSVCtWRfZ6B6iONjpUXiw6tgaCvGgal3aKfq17SPgBnHLN4Fdgx1lL46Xw9jBZGISJ9yc7V2btIqjMy = new m$$anQgqriaBTYOeDTxR8sXUQneys6LZGXnYZi6iqePufsEec7xA39u0nasz0xaiHqKDUrO7ztkFJU08nnxzzsYxT1tfT4WQIRew$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               new 1jOWsTPtmbJw41RuZ4W3HsnOh1UrckOKRyWBrJ2dTlnNzMWmXIoAwZsov6KCypcHhvjIkeyolQqDs34vtSdJ8oD9yR8jOJlp0()
            );
            return;
         }

         var2 = var3.charAt(var1);
      }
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
               var10 = b(414483626230484L);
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
               var21 = b(414483626230484L);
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
               var21 = b(414483626230484L);
            }
         }
      }
   }

   public static void a() {
      a[0] = "\u001c\u0016f\"kV\u0012\u001f!*lM_\u001elkcW \u00149=kX3'\u0011\u0000g}%\u000b\u001awqa$\"&*{JG?\u0012\bZW()!ykH\u0014#=)q|\u0014\u0010\u007f7C\nH\u0006x!cJ\u000bC0.kq\u00008\f\u001apvF\t<$Ds$Cp!lA\u000b\t;\u0016zm@\u0007.\u001b6n :\u001a*u\u001d\u001cWl5w@\u00166\u0010|P@6\u0007{\u0019nH&@p!jT\u0006K\u001c\fuX\u0000B\n*kv\b?\t|h\u000f)2*9Zp\u001e\u0016\u000b|L\u000b)K?\u001a:U\u0015\u0015\u0011<2SG\u0019?(0m\u001b\u0001)|Na\u0014D?\u001aXu46)5sJG\u001d\u000b\u007fZ\u0001&J\u000ew";
      a[1] = "\u000e1`7\u001bC<\u0012n>\\K;\t#?\u0011\n4\u0013\\5D\\<\u001cO\u0006la09Y*g\u0016&%X\u0003[K,\u000e;\u001eoi\r\u0013T\b\\\u0018<\fh\u0002@H&8h1\u0002V\u0014N4'\u0005@4\u000ewbMO<5|\u0019q{'2:(AE\u00137Xb\r@;\u0005w(Fw-)<&Sza*\\\u001bgK\"Y`v\u0011T \u0004j\u0017m\u001d\u0007\u0004J&\u0006x9\fZa\r@=\u0010zjam\"\u001c|cwK<2t\u001et\u001d?KU\u0013WX\r4b7v\u001d\u001bOUjB{m\u0011i4l]e\u0017;8BIg)g T\u001d\u0019%heB{\u000f1H\u0017TT$\u000e;<v\u001e\rEZks\u0016n";
      a[2] = ";f\u0014Asg0i\u0005\u000e\u0018e$j";
      a[3] = ".#\u0016J-F%,\u0007\u0005@F%1\u0013";
      a[4] = "T\u001aEYq>_\u0015T\u0016\f&L\u0012]_";
      a[5] = "\u0011\u00020wO\\\u001a\r!8.R\u0011\u0006%b";
      a[6] = "]>\u0012\u000e,_M:G`#B\u001cI_&$<pCY+\u0004\u0011r`K$ 5WyB)%\r\ty^\u0005>\u0003zMy/\u000f\u0013Sv\u0018\r-\u0004V{H:\u001f/Y:z]:)\u007fa{;&3YbC\ty%wFMP\u0004\u0004u>S%!!Bt\u001c\u0019\u0007Sq7B\u000f}\u0010ZYL\u0005#\u0004V]\"Y*\b\u0000~\\^'\u000fL\u0006";
      a[7] = "s7\u0000\u0004\rVw)YP0V#2\u001fWwFJl^\u0004\nL$i\u001eJN(p&\fFP\u0012#i\u000bV0\u0011+4\\\u0007N\u00155m\b:";
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'b' && var6 != 235 && var6 != 218 && var6 != 'V') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 233) {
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
            if (var6 == 'b') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 235) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 218) {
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
            "me/mioclient/m$$anQgqriaBTYOeDTxR8sXUQneys6LZGXnYZi6iqePufsEec7xA39u0nasz0xaiHqKDUrO7ztkFJU08nnxzzsYxT1tfT4WQIRew$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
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
               case 0 -> 18;
               case 1 -> 35;
               case 2 -> 16;
               case 3 -> 19;
               case 4 -> 32;
               case 5 -> 50;
               case 6 -> 58;
               case 7 -> 48;
               case 8 -> 13;
               case 9 -> 1;
               case 10 -> 55;
               case 11 -> 40;
               case 12 -> 4;
               case 13 -> 37;
               case 14 -> 6;
               case 15 -> 60;
               case 16 -> 7;
               case 17 -> 54;
               case 18 -> 51;
               case 19 -> 33;
               case 20 -> 57;
               case 21 -> 47;
               case 22 -> 61;
               case 23 -> 20;
               case 24 -> 8;
               case 25 -> 14;
               case 26 -> 53;
               case 27 -> 39;
               case 28 -> 22;
               case 29 -> 11;
               case 30 -> 36;
               case 31 -> 23;
               case 32 -> 49;
               case 33 -> 43;
               case 34 -> 44;
               case 35 -> 25;
               case 36 -> 34;
               case 37 -> 31;
               case 38 -> 42;
               case 39 -> 52;
               case 40 -> 62;
               case 41 -> 63;
               case 42 -> 21;
               case 43 -> 56;
               case 44 -> 29;
               case 45 -> 5;
               case 46 -> 3;
               case 47 -> 24;
               case 48 -> 41;
               case 49 -> 2;
               case 50 -> 38;
               case 51 -> 59;
               case 52 -> 17;
               case 53 -> 9;
               case 54 -> 27;
               case 55 -> 45;
               case 56 -> 15;
               case 57 -> 0;
               case 58 -> 12;
               case 59 -> 28;
               case 60 -> 26;
               case 61 -> 10;
               case 62 -> 46;
               default -> 30;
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

   public static String m$$h6I91pwDlkjaXzW1qQdpLhSH7holTVk0Ay1BAdnkGApUReCnmjMgdZY0BflCRzVyIDtpDadtXIh6hmODDtWh3p5QZLLYK8p4b(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{79, -97, 83, 126, -57, 32, 72, -22, 49, 7};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
