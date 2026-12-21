package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM;

enum m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$1 {
   public static final Object[] a = new Object[13];
   public static final String[] b = new String[13];

   public m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$1(String var3) {
   }

   static {
      b();
   }

   public static int e(long var0) {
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
               case 0 -> 25;
               case 1 -> 21;
               case 2 -> 7;
               case 3 -> 42;
               case 4 -> 35;
               case 5 -> 48;
               case 6 -> 53;
               case 7 -> 58;
               case 8 -> 59;
               case 9 -> 45;
               case 10 -> 8;
               case 11 -> 55;
               case 12 -> 36;
               case 13 -> 4;
               case 14 -> 11;
               case 15 -> 34;
               case 16 -> 20;
               case 17 -> 44;
               case 18 -> 23;
               case 19 -> 3;
               case 20 -> 30;
               case 21 -> 22;
               case 22 -> 54;
               case 23 -> 12;
               case 24 -> 19;
               case 25 -> 10;
               case 26 -> 2;
               case 27 -> 52;
               case 28 -> 24;
               case 29 -> 60;
               case 30 -> 62;
               case 31 -> 32;
               case 32 -> 5;
               case 33 -> 40;
               case 34 -> 0;
               case 35 -> 56;
               case 36 -> 14;
               case 37 -> 6;
               case 38 -> 31;
               case 39 -> 9;
               case 40 -> 61;
               case 41 -> 1;
               case 42 -> 51;
               case 43 -> 37;
               case 44 -> 28;
               case 45 -> 29;
               case 46 -> 50;
               case 47 -> 18;
               case 48 -> 33;
               case 49 -> 26;
               case 50 -> 15;
               case 51 -> 49;
               case 52 -> 39;
               case 53 -> 63;
               case 54 -> 16;
               case 55 -> 43;
               case 56 -> 57;
               case 57 -> 41;
               case 58 -> 17;
               case 59 -> 47;
               case 60 -> 27;
               case 61 -> 13;
               case 62 -> 38;
               default -> 46;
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
         if (var6 != 'Y' && var6 != 'M' && var6 != 208 && var6 != 'h') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'W') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'd') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'Y') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'M') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 208) {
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
      a[0] = "i%I\u00143Gg,\u000e\u001c4\\*-C]\tQJ2^:bLS1-\u001el~`\"/5mC]&1\u0014\f_c,48\"bP#\u0014@6kp\u000f*LlBHr_I\u001deP9.\u001coamyV\u001a\na|\u0010V-,{W\u0004/\u001e?J|\u0005$\r1Xu! Hhd6\t=L6AO\u0010.#<";
      a[1] = "\u0005R\u001bJ!;\u0005R\f\u0016-4\u001f\u0019\f\b-!\u0018h]P\u007f";
      a[2] = float.class;
      b[2] = "java/lang/Float";
      a[3] = boolean.class;
      b[3] = "java/lang/Boolean";
      a[4] = "8\u007f-@\u0015\u0019&w7\u000fw\u0005!j";
      a[5] = "D_\u000eW_\u0007D_\u0019\u000bS\b^\u0014\u0019\u0015S\u001dYeMM\u0004";
      a[6] = ")jfPS,\"ew\u001f;,,jd";
      a[7] = "|\u0006AR>\u000br\u000f\u0006Z9\u0010?\u000eK\u001b:\u0003{T\u0003p\u0010\u000es\r?T0!\\\u0002\r~2\bY\u0017>w?\b_0$Rc\u0016ST\nO\u0007\u000bv\t)Y:\fr'<Nb ~\u000bYi\u0004])'\u0001lo\u000ef7\u001a\b1U(R+P\u001ePdU\u001d[?\u0017b\u001b\u001eG\u0003\u0002d!!N\u000f\u001dX\u0000\u0006yb";
      a[8] = ".Qf\u0014Mc%^w[,m.Us\u0001";
      a[9] = "&Vm-LdwBkqqqpUp.\u001dC$\u0018-rA\u0014$\u0018hs\u001ft\"H) q";
      a[10] = "Wf\u001a\u0003!1\u0013{\u001b\u0002N0\u000fnL\u0018\u00107\u000ftHdw!\boX\u0005.>Qq%";
      a[11] = "\u0014y.XbQRi|^[LDeKV?^D\u0019(D!@PsuB$])";
      a[12] = "d*`\u0007puq}8|y>!b!\rs_]+\u0006\rSn6N8\u0005C)=v<\u0019c\"Q[#\u0015e+G}=;mVD+>BL[gn\f={\u007fF+\u001aFL\"rMl\u0018p|\\kd\u001e\"pr\u007ff ~hd+\u0018,q-rM\u000e8Q_db%\u0007\"tF(\fLC#C \\E-j7~<C}+d\u0010e\u0003\u007ftpq<\u001c&j\r*2C\u007f-=/%\u0002l\u00126|g\u0016,|`s \u0007\u001c";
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
            "me/mioclient/m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$1"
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(588951820257727L);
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
               var21 = f(588951820257727L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(588951820257727L);
            }
         }
      }
   }

   public List m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM var1
   ) {
      return b<"d">(
         b<"W">(
            RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724,
            662307476461522L
         ),
         b<"W">(
            (Float)b<"W">(var1.m$$msy1azcI2OEbpQK3pzLYjhJpGxGP0TkAM44VyFdRShnQlcGiNz1t8xTvtCNqFfvkX7S6ciocNStVEhTZ57VW7zEs1I9TeF8GW, 776337481939532L),
            738187418626015L
         ),
         true,
         859251958849348L
      );
   }
}
