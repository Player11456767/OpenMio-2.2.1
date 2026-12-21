package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public interface m$$hkgG1G8bNQKf8QwyD6UPaAvQHyF8tzJuMPKftefchKWSSUdcZXbutSMtwczmPVeEem54n0tznH3sGZywzcga5c9IvBYvWmDsJ {
   Object[] a = new Object[10];
   String[] b = new String[10];

   static {
      a();
   }

   static Field b(Class var0, String var1, Class var2) {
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

   static Class b(long var0) {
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

   static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field c(long var0) {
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
               var10 = b(468722306701749L);
            }
         }
      }
   }

   static Method d(long var0) {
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
               var21 = b(468722306701749L);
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
               var21 = b(468722306701749L);
            }
         }
      }
   }

   static int a(long var0) {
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
               case 0 -> 32;
               case 1 -> 54;
               case 2 -> 8;
               case 3 -> 53;
               case 4 -> 6;
               case 5 -> 1;
               case 6 -> 62;
               case 7 -> 16;
               case 8 -> 41;
               case 9 -> 26;
               case 10 -> 24;
               case 11 -> 42;
               case 12 -> 52;
               case 13 -> 38;
               case 14 -> 23;
               case 15 -> 30;
               case 16 -> 5;
               case 17 -> 2;
               case 18 -> 39;
               case 19 -> 55;
               case 20 -> 56;
               case 21 -> 37;
               case 22 -> 61;
               case 23 -> 12;
               case 24 -> 27;
               case 25 -> 60;
               case 26 -> 15;
               case 27 -> 11;
               case 28 -> 29;
               case 29 -> 4;
               case 30 -> 9;
               case 31 -> 25;
               case 32 -> 40;
               case 33 -> 10;
               case 34 -> 28;
               case 35 -> 43;
               case 36 -> 14;
               case 37 -> 20;
               case 38 -> 44;
               case 39 -> 18;
               case 40 -> 34;
               case 41 -> 22;
               case 42 -> 48;
               case 43 -> 58;
               case 44 -> 57;
               case 45 -> 3;
               case 46 -> 63;
               case 47 -> 31;
               case 48 -> 59;
               case 49 -> 0;
               case 50 -> 50;
               case 51 -> 19;
               case 52 -> 7;
               case 53 -> 46;
               case 54 -> 33;
               case 55 -> 17;
               case 56 -> 45;
               case 57 -> 35;
               case 58 -> 51;
               case 59 -> 47;
               case 60 -> 36;
               case 61 -> 21;
               case 62 -> 13;
               default -> 49;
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

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$hkgG1G8bNQKf8QwyD6UPaAvQHyF8tzJuMPKftefchKWSSUdcZXbutSMtwczmPVeEem54n0tznH3sGZywzcga5c9IvBYvWmDsJ"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static void a() {
      a[0] = "qT>p\u0004]qT),\bRk\u001f)2\bGln{iP\r";
      a[1] = "~\u001an~v{~\u001ay\"ztdQy<zac +c++";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "E\u000eW'\rFK\u0007\u0010/\n]\u0006\u0006]n\fBO,H\r\\Kf:2,\\x_\u0012=|1yI*\u000f\u001b,PnS\r0.\\e;2,\u0010LN\b\u0011\u00013z{>\u001d)>qJ\u001e\r\u0019)]_\b\u0003'4\u007fM.\u001c'Q\u001dF[\r0\na\u001b\u0018>\u0010\u001d^R\b\u001e+QJ\u0011\"\u000f\b=_\u007f\u0006=9.";
      a[4] = long.class;
      b[4] = "java/lang/Long";
      a[5] = "\tRc2\f\u0007\u0002]r}q\u0012\u0010Gp>";
      a[6] = "s\u007fRJ-ixpC\u0005Lgs{G_";
      a[7] = "Yw\b(mM[0L\u00185]B+\u0011t\u0007\u000f\u000fpK\u0018i\u000bA/\u000bg+LSuv!\"LT \u001fb>\\ZK";
      a[8] = "\u0001\u001e \\Fz@\u0001e\u0001{{Z\u001d5R\u0016b\u007f\u0013bA6wG\u001b\u007fR'\u007f^\u0017\u0019\u0006\u0014qG\u0019&_A%^z";
      a[9] = "\u0019\u0005\u001fc}\u001fKB\u000ec\u0011\r_\u0006\u00056w\u001a~\u001d\u001a6T\u0007F\u0018\u001e \u0011]M\u0013\u00038.\u0004\u0018G\u001a[";
   }

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'L' && var6 != 220 && var6 != 201 && var6 != 'e') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 163) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 199) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'L') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 220) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 201) {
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

   default float m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ItemStack var1, LivingEntity var2) {
      return (float)(a<"Ç">(688539404344075L) - a<"£">(this, 573806073576862L)) / (a<"£">(var1, var2, 525829656835273L) * 50.0F + 50.0F);
   }

   long mio$getLastEatingTime();

   float mio$getHealthFactor();

   boolean mio$wasCrawling();

   void mio$setRole(kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4 var1);

   kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4 mio$getRole();

   boolean mio$isNextToWall();

   int mio$getLastAttackedTicksServer();

   void mio$resetLastAttackedServer();
}
