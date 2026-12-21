package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM;
import net.minecraft.util.math.BlockPos;

enum m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$2 {
   public static final Object[] a = new Object[21];
   public static final String[] b = new String[21];

   public m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$2(String var3) {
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
               case 0 -> 50;
               case 1 -> 1;
               case 2 -> 27;
               case 3 -> 61;
               case 4 -> 10;
               case 5 -> 22;
               case 6 -> 48;
               case 7 -> 57;
               case 8 -> 8;
               case 9 -> 47;
               case 10 -> 56;
               case 11 -> 13;
               case 12 -> 36;
               case 13 -> 33;
               case 14 -> 16;
               case 15 -> 6;
               case 16 -> 2;
               case 17 -> 24;
               case 18 -> 62;
               case 19 -> 37;
               case 20 -> 23;
               case 21 -> 58;
               case 22 -> 19;
               case 23 -> 40;
               case 24 -> 60;
               case 25 -> 41;
               case 26 -> 54;
               case 27 -> 14;
               case 28 -> 29;
               case 29 -> 39;
               case 30 -> 44;
               case 31 -> 5;
               case 32 -> 12;
               case 33 -> 0;
               case 34 -> 20;
               case 35 -> 18;
               case 36 -> 31;
               case 37 -> 28;
               case 38 -> 32;
               case 39 -> 63;
               case 40 -> 17;
               case 41 -> 21;
               case 42 -> 35;
               case 43 -> 52;
               case 44 -> 51;
               case 45 -> 26;
               case 46 -> 42;
               case 47 -> 15;
               case 48 -> 45;
               case 49 -> 30;
               case 50 -> 49;
               case 51 -> 59;
               case 52 -> 53;
               case 53 -> 25;
               case 54 -> 46;
               case 55 -> 55;
               case 56 -> 9;
               case 57 -> 38;
               case 58 -> 7;
               case 59 -> 34;
               case 60 -> 4;
               case 61 -> 43;
               case 62 -> 3;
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
         if (var6 != 203 && var6 != 'c' && var6 != 'N' && var6 != 245) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'n') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'L') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 203) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'c') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'N') {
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
      a[0] = "RY\u001c*P+RY\u000bv\\$H\u0012\u000bh\\1Oc_0\u000b";
      a[1] = "\u000f:\u0001\u0002Jf\u000f:\u0016^Fi\u0015q\u0016@F|\u0012\u0000G\u001f\u0012?";
      a[2] = "\u001f#y\u001c\u00006\u0014,hSh6\u001a#{";
      a[3] = float.class;
      b[3] = "java/lang/Float";
      a[4] = "bt)Xn\u0005l}nPi\u001e!|#\u0011j\re&kz@\u0000m\u007fW^`/Bpetb\u0006GeV}o\u0006ABLX3\u0018M&bEW\u0005h{ASj\u0002lUTD2.`y1cTS7Uif?\u0000xEr\u0002a[6 CZN^z'uQo\u0019|ivMS\fzSID_\u0013Frns2";
      a[5] = "V#\fg(2],\u001d(I<V'\u0019r";
      a[6] = "NbN<y|NbY`usT)Y~ufSX\b!'-";
      a[7] = int.class;
      b[7] = "java/lang/Integer";
      a[8] = "3o\u007f'\u001b+-gehy7*z";
      a[9] = boolean.class;
      b[9] = "java/lang/Boolean";
      a[10] = "CZJ\u00132WHU[\\QZ]S";
      a[11] = double.class;
      b[11] = "java/lang/Double";
      a[12] = "?]A\f<\u0001:R\u0019f#\u000b/W\u001f\n\u0011[l\fEf?[+O\u001d['_?7";
      a[13] = "\n\u0002\"!98UU`,P(W\n59\u000e/W\u00101Ej<\n]\"\"=8JU\\";
      a[14] = "l\u000bZx*Z3T\u0012~T\f:O<l0\u001e:3Yt.\u00137JRh,SW";
      a[15] = "\u0016t7;\"e\u0013{oQ=o\u0006~i=\u000f8F#7lX>\u001cc1*'k\u0003pbQ";
      a[16] = "}NQN\u0018\u0012(QB\u001dc\b,TL\u0016\u000f:x\u0010\u0014A]m|F^\u0016\u000e\u0016z\u0015\u0012\u001ccQ'U\u0013\n\u001c\u00048F@q";
      a[17] = " \u000eBiS\u0018u\u0011Q:(\u0002q\u0014_1D0%P\u0007i\u0019geUG.MZ}QSV\u0015\tn\u000fR-\u0013Z\"\u0005?jN\u001a#\u0013@?Q\tph";
      a[18] = "\u0001R\u0015\u0007\u001aN\u0004]Mm\u0005D\u0011XK\u00017\u0010R\u0006\u001cW`\u0013\u0017\u0001\u001c\u0013\u0007D\u0013A\u0014m";
      a[19] = "Q_n/ai\u0016Nqn\u0004`\u0000N\tnus\u001cBpeiq\\\"7;|d\nN06{xl";
      a[20] = "]\u0007]u:>\tY^y]?\u000fX\u0003\u000bb,\u0010@\u001fgc(\u0019_g4%&\u001bA\u000b5!/\u00049";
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
            "me/mioclient/m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6$2"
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
               var21 = f(402786345093740L);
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
               var21 = f(402786345093740L);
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
               var10 = f(402786345093740L);
            }
         }
      }
   }

   public List m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM var1
   ) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0;
         var3
            <= b<"L">(
               b<"n">(
                  (Float)b<"n">(var1.m$$msy1azcI2OEbpQK3pzLYjhJpGxGP0TkAM44VyFdRShnQlcGiNz1t8xTvtCNqFfvkX7S6ciocNStVEhTZ57VW7zEs1I9TeF8GW, 997931352619135L),
                  954075747338762L
               ),
               1464949491186557L
            );
         var3++
      ) {
         for (int var4 = 0;
            var4
               < b<"L">(
                  b<"n">(
                     RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                        .field_1724,
                     1298690675905504L
                  ),
                  1464949491186557L
               );
            var4++
         ) {
            BlockPos var5 = b<"n">(
               RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                  .field_1724,
               1087747035235265L
            );
            var5 = b<"n">(var5, var4, 1130148347432599L);
            var5 = b<"n">(
               var5,
               b<"n">(
                  RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                     .field_1724,
                  896397519810043L
               ),
               var3,
               1215370415135622L
            );
            b<"n">(var2, var5, 1364036614806831L);
         }
      }

      return var2;
   }
}
