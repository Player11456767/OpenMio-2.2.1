package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM;

enum m$$q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW$1 {
   public static final Object[] c = new Object[11];
   public static final String[] d = new String[11];

   public m$$q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW$1(
      String var3
   ) {
   }

   static {
      b();
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = c[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 40;
               case 2 -> 63;
               case 3 -> 36;
               case 4 -> 55;
               case 5 -> 45;
               case 6 -> 11;
               case 7 -> 13;
               case 8 -> 15;
               case 9 -> 4;
               case 10 -> 29;
               case 11 -> 17;
               case 12 -> 30;
               case 13 -> 48;
               case 14 -> 52;
               case 15 -> 37;
               case 16 -> 41;
               case 17 -> 24;
               case 18 -> 58;
               case 19 -> 35;
               case 20 -> 25;
               case 21 -> 33;
               case 22 -> 53;
               case 23 -> 3;
               case 24 -> 19;
               case 25 -> 31;
               case 26 -> 0;
               case 27 -> 1;
               case 28 -> 44;
               case 29 -> 20;
               case 30 -> 61;
               case 31 -> 16;
               case 32 -> 23;
               case 33 -> 28;
               case 34 -> 42;
               case 35 -> 62;
               case 36 -> 56;
               case 37 -> 51;
               case 38 -> 21;
               case 39 -> 18;
               case 40 -> 14;
               case 41 -> 59;
               case 42 -> 26;
               case 43 -> 7;
               case 44 -> 9;
               case 45 -> 6;
               case 46 -> 5;
               case 47 -> 34;
               case 48 -> 46;
               case 49 -> 54;
               case 50 -> 12;
               case 51 -> 49;
               case 52 -> 27;
               case 53 -> 43;
               case 54 -> 47;
               case 55 -> 10;
               case 56 -> 57;
               case 57 -> 38;
               case 58 -> 39;
               case 59 -> 32;
               case 60 -> 50;
               case 61 -> 2;
               case 62 -> 60;
               default -> 8;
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

            d[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 239 && var6 != '$' && var6 != 241 && var6 != 'x') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'p') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 204) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 239) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == '$') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 241) {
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
      c[0] = "gX\u0003Mw3gX\u0014\u0011{<}\u0013\u0014\u000f{)zbDV)h";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "^A\u0005p\u0017AUN\u0014?\u007fA[A\u0007";
      c[3] = float.class;
      d[3] = "java/lang/Float";
      c[4] = "MI=HV\u0012C@z@Q\t\u000eA7\u0001R\u001aJ\u001b\u007fjx\u0017BBCNX8mMqdZ\u0011hXBmW\u0011n\u007fXH\u000b\u000fb\u001bvUo\u0012GFUCR\u0015Ch@T\n9OD%slD\u0018h}v\u0007\u0017Wxf\u0012YL\u0019\u001dWJvIU\u001aaAW\u000eSTb]k\u001bUn]Tg\u0004iOzc\n";
      c[5] = "\u0004?;_MZ\u000f0*\u0010,T\u0004;.J";
      c[6] = "tOFz@r\u007f@W5#\u007fjF";
      c[7] = "j\u0004[\u000f\u001aU6\u000fGr\u0005Ju\u0015M\u001e7\u001e4N\u0011B`\u001e7\u0012\u0012\u0010\\A1\u0004\u0010rY\u0019nMHN\u0006\u001fxO*";
      c[8] = "\u00180.NkLE%~\u001c\t\u0018E8)YW\u001fE\"-%3\u001bG }Gq\u0011O;@";
      c[9] = "6@;*OvbD$#=)`\u0005\u0003%Y;`yaq[,q\u0013$!\f7\r";
      c[10] = "H3K(\u0001!D=]{`*\u001d6\\%\u0005PMnWz\u0002l\u0012hAx`";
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
            "me/mioclient/m$$q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM$m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW$1"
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
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = d[var2];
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
               c[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(422173469817286L);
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
                     c[var2] = var17;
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
               var21 = f(422173469817286L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = c[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(d[var2]);
            c[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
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

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = d[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               c[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     c[var2] = var11;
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
               var10 = f(422173469817286L);
            }
         }
      }
   }

   public float m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      q5dcpEBCxEtpjAueVAxiDK02niH2mf1mSOz8BTY0lUKsC424eWWn2Pada7BNMJAg2DW0Bdm1aUauSMtZl6mm29x1Py6racnUM var1, float var2
   ) {
      double var3 = b<"Ì">(713789949151490L)
            * b<"p">(
               (Float)b<"p">(var1.m$$s8Mp0Pn67yma7UF7Y1gBXnlqRxhZl4WZzOl4auHSFYi74CetAgX4as9UOk0rYV8V9cf8vs22FtvNz2Tvc1Zva2lULXuLp30CA, 677501473987278L),
               570165466322086L
            )
            * 2.0
         - b<"p">(
            (Float)b<"p">(var1.m$$s8Mp0Pn67yma7UF7Y1gBXnlqRxhZl4WZzOl4auHSFYi74CetAgX4as9UOk0rYV8V9cf8vs22FtvNz2Tvc1Zva2lULXuLp30CA, 677501473987278L),
            570165466322086L
         )
         + b<"p">(
            (Float)b<"p">(var1.m$$XFxkCaDYHlC1jd72t1LG1gjim6KuCgwbqUqMcP0mnejwCNw8JuQEHt57ZboV0gABapSM9emvpAUA9dWfV400aitk2m8c7hiIu, 677501473987278L),
            570165466322086L
         );
      return (float)b<"Ì">(var3, 556265303282283L);
   }
}
