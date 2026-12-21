package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

enum m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$1 {
   public static final long c;
   public static final Object[] d = new Object[7];
   public static final String[] g = new String[7];

   public m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$1(String var3) {
   }

   static {
      d();
      long var0 = 6639075140394580791L;
      long var10002 = 8811185648683475413L ^ var0;
      byte var10001 = -1;
      c = var10002;
   }

   public static Class n(long var0) {
      Class var3 = null;
      int var2 = m(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(g[var2]);
            d[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 235 && var6 != 163 && var6 != 201 && var6 != 251) {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'Q') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 237) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 235) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 163) {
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

   public static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$O5xv1JajzceW45mnkHfEpdi7GpCbJXzHAFkvxKEtc5L94BQg9hWFRQVipCGE5Y3I1Gfm8pJmSGmJbJgGTy24nt3OSUNCHVP7H$1"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void d() {
      d[0] = "<g56}g7h$y\u0001~8h\"5?n";
      d[1] = void.class;
      g[1] = "java/lang/Void";
      d[2] = "P\u000ea\u0005\be^\u0007&\r\u000f~\u0013\u0006kL\t@X\u0001\u0006!\u00189\r\u0000v\f\u0017CL\t;\u001d32L\u0013<89GpS~\u00123c\b;\u000e^1HsZ\u0019!S~e\\v]Yel\u0001+?*lv1=\u0010\tIq/.9Y`rR\u001f\n5yy3\u0017*TMN!(\u001c-f\u000f\f\u0004\n#IS\r8$'";
      d[3] = int.class;
      g[3] = "java/lang/Integer";
      d[4] = "'rz80~,}kwQp'vo-";
      d[5] = "Z\u0006,\u0017\"L\n\u001f4t&UPdqI#OX\u001a6\u0012:\u00146";
      d[6] = "n\u0019Wr\u0007y:\nC}\u007f~{X\u001ek5V\u000f7bYAr=OK; v\n\u001a\u007fz\u0002R20\u007ffDg\u0011%EO\u0004r25y[9|7?\u0016>\u0000a\u0014\tvj\u000e\u007f&\u001aWPC!\u0019\u0017{^\u0005c\u0011:\u0019_\u000ea+It\u007f=`\u001eK\u001bmG'\f\u001aKq\u001aA6IVj\u0002+8\u001eg\u0000E%g\rO>\u0000j=\u000e&:A+.\u001d\u0018\u007f\u000eq-t\u001f=\u0000|9\nXf\u0019'W";
   }

   public static int m(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (g[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 20;
               case 2 -> 42;
               case 3 -> 12;
               case 4 -> 27;
               case 5 -> 46;
               case 6 -> 6;
               case 7 -> 59;
               case 8 -> 2;
               case 9 -> 56;
               case 10 -> 23;
               case 11 -> 29;
               case 12 -> 54;
               case 13 -> 3;
               case 14 -> 34;
               case 15 -> 7;
               case 16 -> 17;
               case 17 -> 51;
               case 18 -> 36;
               case 19 -> 62;
               case 20 -> 38;
               case 21 -> 39;
               case 22 -> 31;
               case 23 -> 61;
               case 24 -> 55;
               case 25 -> 35;
               case 26 -> 37;
               case 27 -> 5;
               case 28 -> 26;
               case 29 -> 22;
               case 30 -> 45;
               case 31 -> 40;
               case 32 -> 28;
               case 33 -> 44;
               case 34 -> 14;
               case 35 -> 15;
               case 36 -> 30;
               case 37 -> 41;
               case 38 -> 60;
               case 39 -> 4;
               case 40 -> 18;
               case 41 -> 49;
               case 42 -> 32;
               case 43 -> 47;
               case 44 -> 33;
               case 45 -> 25;
               case 46 -> 19;
               case 47 -> 63;
               case 48 -> 58;
               case 49 -> 13;
               case 50 -> 1;
               case 51 -> 53;
               case 52 -> 48;
               case 53 -> 57;
               case 54 -> 10;
               case 55 -> 0;
               case 56 -> 52;
               case 57 -> 43;
               case 58 -> 21;
               case 59 -> 50;
               case 60 -> 11;
               case 61 -> 9;
               case 62 -> 24;
               default -> 16;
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

            g[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field o(long var0) {
      int var2 = m(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = n(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = g(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = h(var12[var13], var8, var9);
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
               var10 = n(341404298973333L);
            }
         }
      }
   }

   public static Method p(long var0) {
      int var2 = m(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = n(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = g(var21, var8, var13, var11, var12);
            if (var24 != null) {
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = n(341404298973333L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = h(var25[var16], var8, var13, var11, var12);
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
               var21 = n(341404298973333L);
            }
         }
      }
   }

   public static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(int var1, Runnable var2) {
      d<"í">(var1, (int)c, 444106757737137L);
      d<"Q">(var2, 417099804197069L);
   }
}
