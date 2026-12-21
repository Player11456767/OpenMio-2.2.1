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

public enum m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3 {
   m$$hwTpalYi4Tm1gmythbhWJE8xHiJd9FjV7cRvoxzSvgb3kh4hwYP5jv8UMBqHSMLHnn4jv1hImGutwVgbIx3LBNjEaeLlP7LYq,
   m$$2pYFNThsDzMhZJdk94eGDTBgh93ZXx2Hs3mcBWPHygmjbZPwFmhOh7oU2v6RpFoQSUjxk1RIxOU94fOrCQga7dyWAgvrW5B2r;

   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[2];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$Zc9vOzmoZvBNQ9zYDNqXgcctZkxbCwy9qR5sQxcF94SNF7jHvtVwZ1ffW3q2QLwBmeinFhftTB0yddiT4RonYhsRBtVz5VX6V<"UoIXtUhA43LYTLm3KmwG",423985022>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 41;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 41;
               var10006 = var6;
            } else {
               var13 = 41;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 41;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 62;
                  case 1 -> 15;
                  case 2 -> 109;
                  case 3 -> 21;
                  case 4 -> 101;
                  case 5 -> 40;
                  default -> 120;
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
            m$$hwTpalYi4Tm1gmythbhWJE8xHiJd9FjV7cRvoxzSvgb3kh4hwYP5jv8UMBqHSMLHnn4jv1hImGutwVgbIx3LBNjEaeLlP7LYq = new m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3(
               
            );
            m$$2pYFNThsDzMhZJdk94eGDTBgh93ZXx2Hs3mcBWPHygmjbZPwFmhOh7oU2v6RpFoQSUjxk1RIxOU94fOrCQga7dyWAgvrW5B2r = new m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3(
               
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
               case 0 -> 35;
               case 1 -> 63;
               case 2 -> 22;
               case 3 -> 38;
               case 4 -> 10;
               case 5 -> 2;
               case 6 -> 27;
               case 7 -> 13;
               case 8 -> 4;
               case 9 -> 34;
               case 10 -> 50;
               case 11 -> 17;
               case 12 -> 33;
               case 13 -> 32;
               case 14 -> 44;
               case 15 -> 46;
               case 16 -> 26;
               case 17 -> 5;
               case 18 -> 25;
               case 19 -> 45;
               case 20 -> 61;
               case 21 -> 14;
               case 22 -> 0;
               case 23 -> 3;
               case 24 -> 7;
               case 25 -> 15;
               case 26 -> 54;
               case 27 -> 21;
               case 28 -> 48;
               case 29 -> 29;
               case 30 -> 41;
               case 31 -> 9;
               case 32 -> 30;
               case 33 -> 16;
               case 34 -> 58;
               case 35 -> 37;
               case 36 -> 43;
               case 37 -> 60;
               case 38 -> 52;
               case 39 -> 28;
               case 40 -> 49;
               case 41 -> 57;
               case 42 -> 1;
               case 43 -> 8;
               case 44 -> 19;
               case 45 -> 31;
               case 46 -> 6;
               case 47 -> 42;
               case 48 -> 20;
               case 49 -> 18;
               case 50 -> 12;
               case 51 -> 40;
               case 52 -> 56;
               case 53 -> 55;
               case 54 -> 24;
               case 55 -> 47;
               case 56 -> 39;
               case 57 -> 36;
               case 58 -> 62;
               case 59 -> 11;
               case 60 -> 59;
               case 61 -> 23;
               case 62 -> 51;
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

            b[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      a[0] = "\u007f\u0010\u0017\u0005\u001dtq\u0019P\r\u001ao<\u0018\u001dL3-W:u=;Nw\rK,\u001cu`8U\f\u0002M#AC,\u001e}}\u001c]\u0012\fXf\u0007w\t\u001fAU=O/\u0005zzBx\t\u0000Wb1I-\fA\\9k,#]\u007f\u0000\u000e\u000e\u0007vP:q,\u0013tq9r\u00072~*;]#CU~Dp\u0012\u001d^G\u0016o\u0011G";
      a[1] = "\u0013t\u0003>$g!W\r7co&L@6..\u000f\u000e+\u0014F_\u0007m\u000b#xN V\u001c\u0016fn>n_opN\"^\u00012np0{\u001a)Dk#b)\u0013|M9Y\u0006lKk<t\u001e\u001fzO0b \u0017XN\u001f~\u0003.=l;U,\u0014BN/W\r\u0017Ae\u000e]V\u0015nA\u007fv\u0002jCp!};8\\s{\u0003";
      a[2] = "yHDHF\u0010rGU\u0007-\u0012fD";
      a[3] = "0$ywNC;+h8#C;6|";
      a[4] = "$:@%NS/5Qj3K<2X#";
      a[5] = "\u0004\u0005T6c_\u000f\nEy\u0002Q\u0004\u0001A#";
      a[6] = "w1\fGn\u0015#`\u0017\u001f\u0011\u0006';\u000fNV\u0016Ne\u0015_k@!aJ]/xug\u0010\\x\u0013\u007f#\u001cG\u0011A !\u0016\\|\u0015q:N#";
      a[7] = "u\u000b\u001b\u0005MSi\u0010~\u001d\f\u001b^\u001e\u001cC~[s\u0004\u000e(\u0011Nz\u001f\u000f)Res-@ gN\u007f$\u001b>Kzm\u001a9\"FYJ\u0001\u0018C}\bA0\u001d AV)&\u001f Q\fk\r,\u0014oew\u000b\u00179\u0018\u000fR\u0000\u000fGakO\u001f=8iix\f\u00179iHA:\u0015)RHcZ;\u0015bl\"aGF\u001aKi\u0005\u001a\u0005\\\\\u0013";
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
               var10 = b(352152549356493L);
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
               var21 = b(352152549356493L);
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
               var21 = b(352152549356493L);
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
         if (var6 != 214 && var6 != 'f' && var6 != 242 && var6 != 'Y') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 207) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'V') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 214) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'f') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 242) {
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
            "me/mioclient/m$$G6EOLUOUexrDhnrMldvV14zDjfoidzxCtrNakZGHvGqah7AatLpDpExZNLRDWFmu7fsmBOHDgocLKoFe8NdK7Nl1IziEUcVy3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$Zc9vOzmoZvBNQ9zYDNqXgcctZkxbCwy9qR5sQxcF94SNF7jHvtVwZ1ffW3q2QLwBmeinFhftTB0yddiT4RonYhsRBtVz5VX6V(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{72, -54, 116, 14, -55, -71, -86, -105};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
