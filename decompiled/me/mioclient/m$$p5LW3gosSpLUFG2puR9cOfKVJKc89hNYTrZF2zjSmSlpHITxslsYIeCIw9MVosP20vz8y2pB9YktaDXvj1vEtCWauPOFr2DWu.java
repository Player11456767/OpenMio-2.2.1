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
import java.util.function.Supplier;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public enum m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu {
   m$$4hK25LEh1BdQnL69CCiLgnpW0Sh96VcoYzmroVK2yyX0PDQVK8Tns4ICGi7CuZNlZENlzoSVMMZdFHfY5k8o0kFCBYVVaX0qq,
   m$$o5Ym7YA3l6kqQzpgFcFW1QohtbfmeKt79Xp0rNwE3ZcHsXCpBoM7ENC2VTFBWIcVHYvhXdkNMb8ls60ditGQfnIpoRYq5PQfm,
   m$$3R8CEIJg2M4BZ563GUF5XZvArzjQlBMlyHVO2Q2NM1LEpsOyCiI4DGBFx1FW6IFUPW2675PViuPetyfTCzk3zxRHDTUnDlS5W;

   public static m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu m$$l8g3frEiHILtQcXqBlYSunqrz7m5bjp5CTDdgPHoViod6qvlthujvyfUxnbhBTmpimFWYx6qMH6ypN2AHjE3KRNWxhCXZfiX4;
   public final Supplier m$$4rzGEdASve2OAJIwx7ibviRce6rIrKcMqoi7mwJlN19LxakWNlZcOaSHyE6VRZ5T8e8Dvdu1Luk7kCFxEFDnxLqAjVDHSIArb;
   public long m$$hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G = b(16252, 3622347942765159411L);
   public static final long[] a;
   public static final Integer[] b;
   public static final long[] c;
   public static final Long[] d;
   public static final Object[] e = new Object[25];
   public static final String[] f = new String[25];

   public m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu(Supplier var3) {
      this.m$$4rzGEdASve2OAJIwx7ibviRce6rIrKcMqoi7mwJlN19LxakWNlZcOaSHyE6VRZ5T8e8Dvdu1Luk7kCFxEFDnxLqAjVDHSIArb = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var16 = new String[3];
      int var20 = 0;
      String var19;
      int var21 = (var19 = (String).m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9<"ZloHulgLyTIPZdHqSisy",452724706>())
         .length();
      char var18 = '\b';
      int var17 = -1;

      while (true) {
         char[] var10002;
         label57: {
            char[] var10003 = var19.substring(++var17, var17 + var18).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var33 = 75;
            var10002 = var10003;
            int var24 = var10004;
            byte var38;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var38 = 75;
               var10006 = var22;
            } else {
               var33 = 75;
               var24 = var10004;
               if (var10004 <= var22) {
                  break label57;
               }

               var10005 = var10003;
               var38 = 75;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var38 ^ switch (var22 % 7) {
                  case 0 -> 87;
                  case 1 -> 13;
                  case 2 -> 75;
                  case 3 -> 34;
                  case 4 -> 20;
                  case 5 -> 88;
                  default -> 83;
               });
               var22++;
               if (var33 == 0) {
                  var10006 = var33;
                  var10005 = var10002;
                  var38 = var33;
               } else {
                  if (var24 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var38 = var33;
                  var10006 = var22;
               }
            }
         }

         String var35 = new String(var10002).intern();
         int var26 = -1;
         var16[var20++] = var35;
         if ((var17 += var18) >= var21) {
            long var8 = 5091984336575079996L;
            long[] var14 = new long[3];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9<"ekUDyZLttU4EtBHVZiLN",1110919357>())
               .length();
            byte var10 = 0;

            do {
               var26 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var26, var10)
                  .getBytes(
                     (String).m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9<"MZtI70NC2qdHNHlUv3zK",115377974>()
                  );
               var26 = var11++;
               long var42 = (
                     (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L
                  )
                  ^ var8;
               byte var36 = -1;
               var14[var26] = var42;
            } while (var10 < var13);

            a = var14;
            b = new Integer[3];
            long var0 = 6944867063144288194L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4;
            int var5 = (var4 = (String).m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9<"Fgj32fMjYkfqsV6TQN7S",271797335>())
               .length();
            byte var2 = 0;

            do {
               int var29 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var29, var2)
                  .getBytes(
                     (String).m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9<"FB8EJE3HRY68mo400YYw",1009384331>()
                  );
               var29 = var3++;
               long var43 = (
                     (var7[0] & 255L) << 56
                        | (var7[1] & 255L) << 48
                        | (var7[2] & 255L) << 40
                        | (var7[3] & 255L) << 32
                        | (var7[4] & 255L) << 24
                        | (var7[5] & 255L) << 16
                        | (var7[6] & 255L) << 8
                        | var7[7] & 255L
                  )
                  ^ var0;
               byte var37 = -1;
               var6[var29] = var43;
            } while (var2 < var5);

            c = var6;
            d = new Long[2];
            m$$4hK25LEh1BdQnL69CCiLgnpW0Sh96VcoYzmroVK2yyX0PDQVK8Tns4ICGi7CuZNlZENlzoSVMMZdFHfY5k8o0kFCBYVVaX0qq = new m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu(
               () -> a<"U">(a<"U">(a(6714, 2403729687094274300L), 1476929976069866L), 1016716469377340L)
            );
            m$$o5Ym7YA3l6kqQzpgFcFW1QohtbfmeKt79Xp0rNwE3ZcHsXCpBoM7ENC2VTFBWIcVHYvhXdkNMb8ls60ditGQfnIpoRYq5PQfm = new m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu(
               () -> a<"U">(a<"U">(a(20933, 1024093667742737153L), 1476929976069866L), 1016716469377340L)
            );
            m$$3R8CEIJg2M4BZ563GUF5XZvArzjQlBMlyHVO2Q2NM1LEpsOyCiI4DGBFx1FW6IFUPW2675PViuPetyfTCzk3zxRHDTUnDlS5W = new m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu(
               () -> a<"U">(a<"U">(a(6292, 2351169801037064785L), 1476929976069866L), 1016716469377340L)
            );
            m$$l8g3frEiHILtQcXqBlYSunqrz7m5bjp5CTDdgPHoViod6qvlthujvyfUxnbhBTmpimFWYx6qMH6ypN2AHjE3KRNWxhCXZfiX4 = m$$4hK25LEh1BdQnL69CCiLgnpW0Sh96VcoYzmroVK2yyX0PDQVK8Tns4ICGi7CuZNlZENlzoSVMMZdFHfY5k8o0kFCBYVVaX0qq;
            return;
         }

         var18 = var19.charAt(var17);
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 23694) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = b(899992203770929L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(899992203770929L);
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
                     e[var2] = var17;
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
               var21 = b(899992203770929L);
            }
         }
      }
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
            "me/mioclient/m$$p5LW3gosSpLUFG2puR9cOfKVJKc89hNYTrZF2zjSmSlpHITxslsYIeCIw9MVosP20vz8y2pB9YktaDXvj1vEtCWauPOFr2DWu"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 223 && var6 != 'K' && var6 != 250 && var6 != 253) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'a') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'U') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 223) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'K') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 250) {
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12996;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 54;
               case 1 -> 19;
               case 2 -> 11;
               case 3 -> 10;
               case 4 -> 24;
               case 5 -> 41;
               case 6 -> 52;
               case 7 -> 58;
               case 8 -> 57;
               case 9 -> 31;
               case 10 -> 51;
               case 11 -> 25;
               case 12 -> 29;
               case 13 -> 30;
               case 14 -> 53;
               case 15 -> 26;
               case 16 -> 47;
               case 17 -> 17;
               case 18 -> 27;
               case 19 -> 32;
               case 20 -> 4;
               case 21 -> 40;
               case 22 -> 44;
               case 23 -> 12;
               case 24 -> 13;
               case 25 -> 55;
               case 26 -> 22;
               case 27 -> 21;
               case 28 -> 15;
               case 29 -> 46;
               case 30 -> 56;
               case 31 -> 16;
               case 32 -> 63;
               case 33 -> 9;
               case 34 -> 6;
               case 35 -> 49;
               case 36 -> 59;
               case 37 -> 39;
               case 38 -> 38;
               case 39 -> 5;
               case 40 -> 37;
               case 41 -> 8;
               case 42 -> 7;
               case 43 -> 3;
               case 44 -> 0;
               case 45 -> 1;
               case 46 -> 23;
               case 47 -> 14;
               case 48 -> 18;
               case 49 -> 35;
               case 50 -> 42;
               case 51 -> 50;
               case 52 -> 43;
               case 53 -> 61;
               case 54 -> 28;
               case 55 -> 2;
               case 56 -> 60;
               case 57 -> 36;
               case 58 -> 34;
               case 59 -> 20;
               case 60 -> 48;
               case 61 -> 62;
               case 62 -> 33;
               default -> 45;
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

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      e[0] = "-Nl\r\u0019\u0007&A}B{\u0004)H";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = "X1?_\u00076]$4_\f-Q4v6'\u0007`";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\rfc\u0000\u0013n\u0003o$\b\u0014uNniI\n4,T~\n\u0015r3s\u00018<FRs8?Cb/e\u0006;0J\u0003;t\u00054X4q\u0017+H{\nP >\u0016q(J\u0019\u0015\tm\u0013Z\u0004\b9H\u0017:\u0000;\u0015r01}\u001b\u00009\u00191=/CX\u000bw,)\"w\n2;(\u000eB7b8=5G\u00121\t:\u000f";
      e[5] = "\"K?vfF\"K(*jI8\u0000(4j\\?qxi;";
      e[6] = ":}x\n>p:}oV2\u007f 6oH2j'G=\u0014g(";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "9 T\u0017\u001eK2/EXuI&,";
      e[9] = "bg#>\u0019Cih2qtCiu&";
      e[10] = "l=o\u0014\tgg2~[t\u007ft5w\u0012";
      e[11] = ",:\u000ed;\u001422\u0014+s\u0014(8\flz\u000fh\b\rue\r/>\n";
      e[12] = "^\u001e\t.uxU\u0011\u0018a\u0014v^\u001a\u001c;";
      e[13] = "\rV\bi`L?u\u0006`'D8nKaj\u0005&/)[}F9i6|\u0002t\u0010]W|;soy*j\u0005w\u001cQ\u00064wI\u0018C1~\u0014gd`\u000f_#r:j-E\u001aY%v\u0016U\u0007D\u0015S\u00125\u0003w9i5>~W,\"\u001c>>coC\u000ex/e\u000el\u000f=8d\"Y2m;q\u0019\\\u0017>\nv#!";
      e[14] = "y\u0015HMH\u0004!PH}[V}S\u001f:K? GN\u0014\u001b\u0003p\u001f\u000f\u000f%_\"\u0014B\u0010\u001e\u0007g\u0014r";
      e[15] = "*\u0016+^WKjA#BlB=S6y+Ea:9KSU/\u000f ~\rwkO\u0004q0wQ/-_\u0012Xa\u001e\u0019\r\u001cBaN\u001bn3GP\u0015\u0003],Em\u0011\u001fxPCT\u00144\u000f#[!\u0006~]\u0012e]!9\n\u0005@U;yr\u0001Dc\u000f\u0002M\u000fGK\u0005\br>di6<h#gV$\n3UN-\u0016x\u000f\u0005\u0016l\rF";
      e[16] = "~\u0011` d\u007f*N>o\u0000w#Q\u0005n~ 7Uafb|\"-";
      e[17] = "*bt\u0004b,p|!\n\u00036~cb\u0016D&\u00179c\u0015<q,na@:H(=dKd+*ws\u001c\u0003url`\u001ag/l9n{";
      e[18] = "h\u0015\u000e\u001db\u007f?\u0003O\u0001[(5\u0014A+6;\u001a\u0007D\u000b<=QCWL2ym\u0013\u000f\r)Gh\u0013\u0002\u0019e{8KC\u0002[z:\u0000G\u0012g6=\u0001\u0007p";
      e[19] = "a\u0014D\u007f\u0015*l\u0000\u0012<i50\u0010I'\u0005\u0007aP\u0018xii4P@~U9l\u0011[@";
      e[20] = "\u007fib\\r`(\u007f#@K7\"h-z15/z?j71 j;K'\u0013;|)V1X|9jQ,\"zlk\u000fKa/:;\u000fw1w{ 1";
      e[21] = "i*Ecyh1oESp4o~!:p.d\u0011F:(:7-\u0016bi!\t";
      e[22] = "zQ~\u00150V~\u001d)L_\t,PwH3;{\u0016)\u001fdl}Tz\u0010#\u0016p@,S_";
      e[23] = "1N\u0003Lw75\u0002T\u0015\u0018hgO\n\u0011tZ3\u000eWO\u00186wZP\u0019\"2;\r\tv";
      e[24] = "pUf2b\u001a0\u0002n.Y\u0013g\u0010M\u001f7&\rRr`\u0007&{cw \u0013=\u000en5\u001a \u001f\u0005S@!$\u0011r~O'c\u001d\"~31\u001b/;M{6`F\rAn\u0006\u0003;uSk d\u000f\ndEa8\u000b'mWo\"\u0015wd[\u000f\u001d\n ~6=\u001a\u000e\u000e]h\u001ei'uFw3#1/XN_h\u0016uPi25I3\u0007\u000b";
   }

   public static String m$$YLV17vCikKypxAySQ5YlVeSjcpeJFb5gKd5IYeElMRrrTEKu9PJGUuau95RUTH4pEwZjq4PrDd4kHuHOquCLU0OymyMCjFPy9(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-121, 69, 90, -46, -64, -59, 25, -59, 98, 80, 81, 16, -68, -87, 120, -37, 23};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void m$$x99hbWdZPefgIEQqhWeWXNsWwHvhsamt04g8ZtprsJCnbUI2srDKHZOlhMXjWDAj12pQ6pI4MQw1vOAyxmO0sUwflKdQbM9Kr() {
      try {
         if (this == m$$l8g3frEiHILtQcXqBlYSunqrz7m5bjp5CTDdgPHoViod6qvlthujvyfUxnbhBTmpimFWYx6qMH6ypN2AHjE3KRNWxhCXZfiX4) {
            return;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      a<"U">(a<"a">(a<"a">(a<"U">(1624175716882856L), 1590489823047660L), 1385077166211578L), a<"a">(this, 1083745831862347L), 1267475428526350L);
      m$$l8g3frEiHILtQcXqBlYSunqrz7m5bjp5CTDdgPHoViod6qvlthujvyfUxnbhBTmpimFWYx6qMH6ypN2AHjE3KRNWxhCXZfiX4 = this;
   }

   public long m$$xBOjxMwp7z6xnEiXr8JJTXHXcdvwxiW6xmx9UUWhIbMfHjtfQC4lMcz4Gt8q0fvJDVw1aoLL7IekzxLvkhRrFIZKpArSGHOSD() {
      try {
         if (this.m$$hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G == b(31758, 6621479168004890752L)) {
            this.m$$hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G = a<"a">(
               (Long)a<"a">(this.m$$4rzGEdASve2OAJIwx7ibviRce6rIrKcMqoi7mwJlN19LxakWNlZcOaSHyE6VRZ5T8e8Dvdu1Luk7kCFxEFDnxLqAjVDHSIArb, 1146738362257448L),
               1495515656605791L
            );
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return this.m$$hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G;
   }
}
