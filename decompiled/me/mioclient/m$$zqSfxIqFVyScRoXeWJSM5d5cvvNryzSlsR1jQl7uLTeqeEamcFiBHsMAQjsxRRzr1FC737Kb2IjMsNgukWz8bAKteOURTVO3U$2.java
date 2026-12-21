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
import me.mioclient.m..TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb;

enum m$$zqSfxIqFVyScRoXeWJSM5d5cvvNryzSlsR1jQl7uLTeqeEamcFiBHsMAQjsxRRzr1FC737Kb2IjMsNgukWz8bAKteOURTVO3U$2 {
   public static final Object[] i = new Object[3];
   public static final String[] j = new String[3];

   public m$$zqSfxIqFVyScRoXeWJSM5d5cvvNryzSlsR1jQl7uLTeqeEamcFiBHsMAQjsxRRzr1FC737Kb2IjMsNgukWz8bAKteOURTVO3U$2(String var3) {
   }

   static {
      e();
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'J' && var6 != 'k' && var6 != 229 && var6 != 196) {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'u') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 224) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'J') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'k') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 229) {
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

   public static void e() {
      i[0] = "\n\u0011{\b<(\u0004\u0018<\u0000;3I\u0019qA8 \rC9*\u0012-\u0005\u001a\u0005\u000e2\u0002*\u00157$0+/\u0000\u0004-=+)'\u001e\ba5%C0\u0015\u0005(\u0000\u001e\u0013\u00038/\u00040\u0006\u0014`\u0003\b\u001cc3\u0006~_0;6m-\u0010  R3v^E\u0011\n\u001cs\u0012B'\u0001=4\u0014\f$\u001d\u0001!\u00126\u001b\u0014\r>.\u0017<#`";
      i[1] = "\\&\u0013|z\"W)\u00023\u001b,\\\"\u0006i";
      i[2] = "\t\nv\bt\u0010\u0005J ny\u0019\u0013js\nk\u0019oF\u007f\u000eo\t\u0016\u0004a\r\u0016";
   }

   public static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$zqSfxIqFVyScRoXeWJSM5d5cvvNryzSlsR1jQl7uLTeqeEamcFiBHsMAQjsxRRzr1FC737Kb2IjMsNgukWz8bAKteOURTVO3U$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Field s(long var0) {
      int var2 = q(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               i[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
                  if (var11 != null) {
                     i[var2] = var11;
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
               var10 = r(100501487404292L);
            }
         }
      }
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = r(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = i(var21, var8, var13, var11, var12);
            if (var24 != null) {
               i[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(100501487404292L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = j(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     i[var2] = var17;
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
               var21 = r(100501487404292L);
            }
         }
      }
   }

   public static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static int q(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (j[var2] != null) {
         return var2;
      } else {
         Object var3 = i[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 23;
               case 2 -> 46;
               case 3 -> 58;
               case 4 -> 30;
               case 5 -> 1;
               case 6 -> 24;
               case 7 -> 36;
               case 8 -> 19;
               case 9 -> 0;
               case 10 -> 5;
               case 11 -> 43;
               case 12 -> 32;
               case 13 -> 51;
               case 14 -> 7;
               case 15 -> 56;
               case 16 -> 53;
               case 17 -> 11;
               case 18 -> 26;
               case 19 -> 3;
               case 20 -> 17;
               case 21 -> 2;
               case 22 -> 54;
               case 23 -> 21;
               case 24 -> 34;
               case 25 -> 12;
               case 26 -> 48;
               case 27 -> 13;
               case 28 -> 59;
               case 29 -> 60;
               case 30 -> 20;
               case 31 -> 50;
               case 32 -> 40;
               case 33 -> 6;
               case 34 -> 14;
               case 35 -> 15;
               case 36 -> 27;
               case 37 -> 38;
               case 38 -> 61;
               case 39 -> 10;
               case 40 -> 47;
               case 41 -> 41;
               case 42 -> 62;
               case 43 -> 37;
               case 44 -> 18;
               case 45 -> 39;
               case 46 -> 4;
               case 47 -> 9;
               case 48 -> 57;
               case 49 -> 42;
               case 50 -> 22;
               case 51 -> 31;
               case 52 -> 8;
               case 53 -> 25;
               case 54 -> 49;
               case 55 -> 45;
               case 56 -> 16;
               case 57 -> 33;
               case 58 -> 29;
               case 59 -> 63;
               case 60 -> 44;
               case 61 -> 28;
               case 62 -> 52;
               default -> 55;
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

            j[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
      Object var4 = i[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(j[var2]);
            i[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public Color[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb var1
   ) {
      return new Color[]{
         (Color)e<"u">(var1.m$$TddcUKDI7TOOBw3M7NZldvCBNE2MgpZ8cW8E2DanFNae272LDxj7t0jJsUMUKJxLCFAZwshwgyxAkZlAMocPfPg8mDC6Hax40, 197692590266382L),
         m$$jXG0JPn1FUab68Z3juSfQr3vqIHrnSno2on0qU1qLXJPLa3Q7Dbvl9aZ5eD6FwgVRLJ53nsAUiOEFVQQwJMLwdSEKfTxeIK5t
      };
   }
}
