package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.text.Text;

public interface m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 {
   Object[] C = new Object[7];
   String[] D = new String[7];

   String getName();

   static {
      c();
   }

   static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static int i(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (D[var2] != null) {
         return var2;
      } else {
         Object var3 = C[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 24;
               case 2 -> 1;
               case 3 -> 18;
               case 4 -> 58;
               case 5 -> 17;
               case 6 -> 26;
               case 7 -> 0;
               case 8 -> 6;
               case 9 -> 10;
               case 10 -> 27;
               case 11 -> 38;
               case 12 -> 14;
               case 13 -> 21;
               case 14 -> 45;
               case 15 -> 16;
               case 16 -> 52;
               case 17 -> 20;
               case 18 -> 2;
               case 19 -> 31;
               case 20 -> 40;
               case 21 -> 4;
               case 22 -> 12;
               case 23 -> 61;
               case 24 -> 33;
               case 25 -> 62;
               case 26 -> 41;
               case 27 -> 22;
               case 28 -> 35;
               case 29 -> 32;
               case 30 -> 39;
               case 31 -> 3;
               case 32 -> 57;
               case 33 -> 53;
               case 34 -> 46;
               case 35 -> 5;
               case 36 -> 49;
               case 37 -> 54;
               case 38 -> 29;
               case 39 -> 59;
               case 40 -> 42;
               case 41 -> 25;
               case 42 -> 28;
               case 43 -> 51;
               case 44 -> 63;
               case 45 -> 55;
               case 46 -> 56;
               case 47 -> 13;
               case 48 -> 44;
               case 49 -> 43;
               case 50 -> 8;
               case 51 -> 9;
               case 52 -> 34;
               case 53 -> 60;
               case 54 -> 48;
               case 55 -> 30;
               case 56 -> 47;
               case 57 -> 37;
               case 58 -> 7;
               case 59 -> 15;
               case 60 -> 50;
               case 61 -> 36;
               case 62 -> 19;
               default -> 11;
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

            D[var2] = new String(var10);
            return var2;
         }
      }
   }

   static void c() {
      C[0] = "_j\"r\u0001hQcez\u0006s\u001cb(;\tn\u0000@\\r+q\u0003Fg+*a\u000bBaR!oekM]\u0007jJkY&.0\nii\\\f7F[t/\u00075~l`m\u000fAv;jO\nTVCAs\u0012St{vl2^Qb_J;D\u0005Vj&/LtzNX?vS`V&\rJ\u0006<k\\]";
      C[1] = "CEaAm\rHJp\u000e\u0010\u0015[MyG";
      C[2] = "pj=hpdpj*4|kj!**|~mP{s+<";
      C[3] = "UOR\u000eKVUOERGYO\u0004ELGLHu\u0013\u0012\u0013\u000f";
      C[4] = "\u0017=7/Z5\u001c2&`;;\u00179\":";
      C[5] = "\u0012=X\u0001m\u0000U`\u001bc~\u0017Q\u0018\n\u0006|z\u0014d\t\u0005+FR/\u000f\u000e\u0011";
      C[6] = "\u001eY(\u0018e\u0004\\Hg\u0002X\u0013JXv\u00054!\u001b\u001f*]`v\u001e\u001e|\u0004bJXUz\u000fXLDZi\u00197N\u001aMsb";
   }

   static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 241 && var6 != 'D' && var6 != 226 && var6 != 232) {
            var9 = l(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 231) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'K') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = k(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 241) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'D') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 226) {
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

   static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   static Method l(long var0) {
      int var2 = i(var0);
      Object var3 = C[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = D[var2];
         int var5 = var4.indexOf(8);
         Class var6 = j(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = j(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = e(var21, var8, var13, var11, var12);
            if (var24 != null) {
               C[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = j(316581103254105L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = f(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     C[var2] = var17;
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
               var21 = j(316581103254105L);
            }
         }
      }
   }

   static Field k(long var0) {
      int var2 = i(var0);
      Object var3 = C[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = D[var2];
         int var5 = var4.indexOf(8);
         Class var6 = j(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = j(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = e(var10, var8, var9);
            if (var11 != null) {
               C[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = f(var12[var13], var8, var9);
                  if (var11 != null) {
                     C[var2] = var11;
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
               var10 = j(316581103254105L);
            }
         }
      }
   }

   static Class j(long var0) {
      Class var3 = null;
      int var2 = i(var0);
      Object var4 = C[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(D[var2]);
            C[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   default m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg(
      String var1
   ) {
      return () -> var1;
   }

   default Text m$$IY50PTNA4tWJl1HXAkpsWybaNO83dt7OhCDWsz4WSbcCQ6lpZyOf1yjxaMIjbNW3F4wL5yGVdJtpvysZ7t2RT90VuLljL08CF() {
      return c<"K">(c<"ç">(this, 375267096514294L), 443128316608687L);
   }

   static boolean m$$VBwkgcl0rGho4ES7mWprsV2OzLphg9yLQNRYmPzcShJubmrcnxC6FlBD3OHXQSj46PZsrAly6NUrLD5MSMQardKMRD4yJDNDz(Object var0) {
      return var0 instanceof m$$ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5;
   }
}
