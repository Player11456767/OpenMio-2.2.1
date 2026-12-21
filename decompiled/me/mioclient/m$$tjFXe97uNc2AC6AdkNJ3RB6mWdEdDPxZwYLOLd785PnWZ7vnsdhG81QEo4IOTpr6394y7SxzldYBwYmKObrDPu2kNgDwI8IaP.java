package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;
import me.mioclient.m..ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT;
import net.minecraft.block.BlockState;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;

public interface m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP {
   m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$iPNKZTHFRiuoHuQfRb9Nyx1jQgOnwjbtmN7RAvL70zi31TRPTL7rsVGH5aLja1Zyh7X9hYWEiE1ux3Qdb9KrXZBpsp8xMRVq8 = (var0, var1) -> ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
   m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$j96VuWbDZoY7xfIWSKO9FbWMtmVQKa7jPOdi88edIG2znzqLWjtbAU0TelrP7tR4TcCPl6OD5GT8q7SMICb9YEpStTr0AalMT = (var0, var1) -> {
      try {
         if (a<"ì">(a<"ì">(var1, 940665363784323L), 1152370530719977L) < 600.0F) {
            return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
   };
   Object[] a = new Object[22];
   String[] b = new String[22];

   static {
      a();
   }

   ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT test(BlockPos var1, BlockState var2);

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
               var10 = b(253767606036608L);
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
               var21 = b(253767606036608L);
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
               var21 = b(253767606036608L);
            }
         }
      }
   }

   static void a() {
      a[0] = "\u0002\u0015ix\u001f\u001a\f\u001c.p\u0018\u0001A\u001dc1\u0002\u001f)(\",A\u0000!\u0013uT5C.\u0014,[<F=2qx!\u0011*\u0014\u0003E\u000e/\u0018)\u000bZ:\u0011XHrE\u0018\"5G1{\u0005\u0011\u00077\u007f$'0\u0000D\u000eZ\"\u0005\u001dFt,B\fX#?o\u001a\u0011620L\u001b> \u00125Q&\u0000]\u001b\tr2\u0002&H\u000et&";
      a[1] = "+9I~\u0001\u000b 6X1f\u0013$*^}C\u0002";
      a[2] = "Pps?\u0005_NxiphEV}`=_CU\u007fv";
      a[3] = "\\J+\u000b\u00001WE:Da?\\N>\u001e";
      a[4] = "q_?\u0014\u0006/oW%[{?o";
      a[5] = ":keR\u001b3$c\u007f\u001d|25xrGZ4";
      a[6] = boolean.class;
      b[6] = "java/lang/Boolean";
      a[7] = "(Z5Rn\"(Z\"\u000eb-2\u0011\"\u0010b85`sO0s";
      a[8] = "\u0005<\u0005T\u0004!\u0005<\u0012\b\b.\u001fw\u0012\u0016\b;\u0018\u0006CLQx";
      a[9] = "|\\b5h\u001erU%=o\u0005?Th|d\t\"|u\rp\u001f|\u000b\u001f\u0013f\u001cp\t\u007f\u0010fHcO4`e\u001e\\S:5q\u001cxZ\n?G!Aj:\u0012c\u0001Bo8\rh3#\u0001t9xBEh\u001c4n\u001aS\t{an)rk|0pB@`\u000e\u0013pIIL\"(v\u0019a`\u0000\u001cP)br\u000f4U";
      a[10] = "hY\u0011|]whY\u0006 Qxr\u0012\u0006>QmucW`\u0004&";
      a[11] = float.class;
      b[11] = "java/lang/Float";
      a[12] = "\u000fSVX\u0016_\nLP\u001cyN]T*\u000b\tR4\u0013\u0001\u0000\u0001CL\u001f\u0017\u000fC.";
      a[13] = "Z\u0016(\u0015u:\u0000C3\u0002Lo\n\u000e-\u001f ]]Lw@p\nX\u001d/\t z\r\u000f1EL";
      a[14] = "P9@_nCX:QF\u0015_\b;AXxX\u000e;.\u0006uU\u0003m\u001e^o\u001b\n]\u0015\u0001$\u0014S1J\u0005z\u001di";
      a[15] = "lX3\u000e\u000e#<\u0007\"a\u0014ep\u00131\u0010\u001e\u0004\fZ\u0016\u0010>5g?(\u0018.rl\u0007,\u0004\u000ey\u0000*3\b\bp\u0016\f-&\u0000\r\u0015Z._!\u00006\u001f\u001c \u0016$\u0017Z\n[!y#<|\u0005\u001d'\r\u001at\u0003O+#\u000ev=\u001335Z\b1\u001cv#<\u001e%<\u00045\u00135\u001aO/\u0017Y\u001cQ.x\u0012QLZLxl[ \u0005H&ea|X\u000e&#\u000b,\u0007\u001fI";
      a[16] = "EE;\u0001E!\u0010W%M)4\u0017V9\u0017E\u0006K\u0017cH)n\u000bQ:\u0001LlJN\"p";
      a[17] = "qfY\u001f\u0000m!9Hp\u0003j:#&MDe11K\u0000\u0010x3_\u001b\u0014\u001ajxoAA\u0001}AaH\b\u0016?}>BN@\u0007";
      a[18] = ".)Ozc\u0004q-\u0011sY\u0003rr\u0002#8\u000en\u0014D*(\u0002%$\u001c0f\u000b\u0015(\u0013,!\u0005m$\u0005#ch";
      a[19] = "g\t)}iQ7V8\u0012s\u0017{mn-LAmW8pLP2m\u001f,O[\u000fB\u0006irk\u0011w\u0018oxD+u7]Ttgl\u0004yvz\u0019b?Mf_lP\u0013rQ\u0001\u0006b,i_@\u0011y\bS\u007fa\u001cY0mGd*Q\u0010Cyd;\u000e+_k\u0004iv:oV\\\u0015|)Yr\u0001\u0017SVmo\u000bi]f,/KW\u0000omyD=P0|\u0016";
      a[20] = "\u001eF0\u0019\\._\u0006p'Pb\fEi[Vda\u0004|\u001d\u000fq\u0010\u0001c\u001bK\u001e";
      a[21] = "_\u001eU]`aZ\u0001S\u0019\u000fv\t\u0012\u0013c5p\u0015\b_Smj[\u0001o";
   }

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'y' && var6 != 163 && var6 != 255 && var6 != 162) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 236) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 209) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'y') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 163) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 255) {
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
            "me/mioclient/m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
               case 0 -> 9;
               case 1 -> 63;
               case 2 -> 42;
               case 3 -> 18;
               case 4 -> 10;
               case 5 -> 38;
               case 6 -> 16;
               case 7 -> 43;
               case 8 -> 55;
               case 9 -> 58;
               case 10 -> 45;
               case 11 -> 34;
               case 12 -> 31;
               case 13 -> 44;
               case 14 -> 56;
               case 15 -> 22;
               case 16 -> 36;
               case 17 -> 52;
               case 18 -> 33;
               case 19 -> 14;
               case 20 -> 62;
               case 21 -> 1;
               case 22 -> 26;
               case 23 -> 37;
               case 24 -> 46;
               case 25 -> 39;
               case 26 -> 23;
               case 27 -> 60;
               case 28 -> 29;
               case 29 -> 13;
               case 30 -> 4;
               case 31 -> 54;
               case 32 -> 48;
               case 33 -> 47;
               case 34 -> 17;
               case 35 -> 6;
               case 36 -> 49;
               case 37 -> 61;
               case 38 -> 28;
               case 39 -> 3;
               case 40 -> 11;
               case 41 -> 40;
               case 42 -> 30;
               case 43 -> 53;
               case 44 -> 27;
               case 45 -> 20;
               case 46 -> 41;
               case 47 -> 21;
               case 48 -> 8;
               case 49 -> 57;
               case 50 -> 50;
               case 51 -> 15;
               case 52 -> 5;
               case 53 -> 24;
               case 54 -> 12;
               case 55 -> 25;
               case 56 -> 59;
               case 57 -> 35;
               case 58 -> 0;
               case 59 -> 2;
               case 60 -> 51;
               case 61 -> 32;
               case 62 -> 7;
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

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Iterable var0
   ) {
      return (var1, var2) -> {
         Iterator var3 = a<"ì">(var0, 1438874819015233L);

         while (a<"ì">(var3, 900347021445189L)) {
            BlockPos var4 = (BlockPos)a<"ì">(var3, 1517983474423615L);

            try {
               if (var1.equals(var4)) {
                  return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg;
               }
            } catch (InvalidIdentifierException var5) {
               throw a(var5);
            }
         }

         return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
      };
   }

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Set var0
   ) {
      return (var1, var2) -> {
         try {
            if (a<"ì">(var0, var1, 1291744003999517L)) {
               return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg;
            }
         } catch (InvalidIdentifierException var3) {
            throw a(var3);
         }

         return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
      };
   }

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP... var0
   ) {
      return (var1, var2) -> {
         for (m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP var6 : var0) {
            ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT var7 = a<"ì">(var6, var1, var2, 1214107219761869L);

            try {
               if (var7
                  != ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc
                  )
                {
                  return var7;
               }
            } catch (InvalidIdentifierException var8) {
               throw a(var8);
            }
         }

         return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
      };
   }

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      Iterable var0
   ) {
      return (var1, var2) -> {
         Iterator var3 = a<"ì">(var0, 1438874819015233L);

         while (a<"ì">(var3, 900347021445189L)) {
            BlockPos var4 = (BlockPos)a<"ì">(var3, 1517983474423615L);

            try {
               if (var1.equals(var4)) {
                  return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb;
               }
            } catch (InvalidIdentifierException var5) {
               throw a(var5);
            }
         }

         return ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT.m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc;
      };
   }

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$7tjAleuL4xab6jbtqR5tlyOX9AzvmaYR4Eg6nSqAg9bsbrzBT9Y89kNtF2fBeCa1EOn2kv3g0u8fRk949bbmVH03mPGLUp6As(
      BlockPos var0
   ) {
      return a<"Ñ">(a<"Ñ">(var0, 985748058220252L), 1346414836918373L);
   }

   static m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$Ktu8r6XVKuu1kvzwbvlYQTCms7n0YDHROvXbvnWyiig6Prsv5H9pshJcz5tAzcCPbFcJm2sllbAuv8SWs55ONCfPu0NEhKgiN(
      BlockPos var0
   ) {
      return a<"Ñ">(a<"Ñ">(var0, 985748058220252L), 1099205827563108L);
   }
}
