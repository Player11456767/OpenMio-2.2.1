package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import net.minecraft.item.Item;

enum m$$TTAWve29Gc8nVma1dkV0C7Mh3wgwrbnwUl42ia0fyaCl9Wn144pYAV5hnnSX55ujH1KxsMkxQbVZZoL4TG9D0Bz0eA7hPXO9O$2 {
   public static final Object[] e = new Object[9];
   public static final String[] f = new String[9];

   public m$$TTAWve29Gc8nVma1dkV0C7Mh3wgwrbnwUl42ia0fyaCl9Wn144pYAV5hnnSX55ujH1KxsMkxQbVZZoL4TG9D0Bz0eA7hPXO9O$2(String var3, Item var4) {
   }

   static {
      d();
   }

   public static Class n(long var0) {
      Class var3 = null;
      int var2 = m(var0);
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
         if (var6 != 'm' && var6 != 'R' && var6 != 162 && var6 != 'w') {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 213) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 244) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'm') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'R') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 162) {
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
            "me/mioclient/m$$TTAWve29Gc8nVma1dkV0C7Mh3wgwrbnwUl42ia0fyaCl9Wn144pYAV5hnnSX55ujH1KxsMkxQbVZZoL4TG9D0Bz0eA7hPXO9O$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void d() {
      e[0] = "&7+\u001c0\u001f8?1SM\u000f8";
      e[1] = "A.#\\P\b_&9\u0013\r\tY*4PP._=0\\\u0013";
      e[2] = "HY\u0010o+7VQ\n J2VQ\t`d.";
      e[3] = "\u001f}&C9;\u0014r7\fX5\u001fy3V";
      e[4] = "R;@|\u0015O\\2\u0007t\u0012T\u00113J5\u0011GUi\u0002^;J]0>z\u001ber?\fP\u0019Lw*?Y\u0014Lq\r%|HR}i\u000ba,OX4(w\u0011H\\\u001a=`IdP6XG/\u0019\u0007\u001a\u0000BDJH\n\u001b&\u001a\u0011\u0006o*~5\u0014Jh\u001cu\u0014SL&\u001fi(FJ\u001c `$Yv=\u0007WI";
      e[5] = "kdAfbNlwXv[D(KE\u007f6#h8Bh*Oi>Ng[\u0019leMu7\u0018jiB\u0004";
      e[6] = "D\u001cn\u0011r\n\u001e\u00193C\u0015\u0000\u0012\fP\u0011q\u0012\u0012p4Fv\u0003\u000e\u001c5@z\f\u007f";
      e[7] = "A\u0016<O]_\u001f\u001bi,VG\u0001\u001a0I-\u0002\u0017\u00122A\u0013\\AK2,";
      e[8] = "\u0003j\u001fY\u0006W]<FYk\u0007[`\u0016{\r\u0018:?\u0018R\tPW8\u000bK\u0019i";
   }

   public static int m(long var0) {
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
               case 0 -> 60;
               case 1 -> 2;
               case 2 -> 31;
               case 3 -> 57;
               case 4 -> 47;
               case 5 -> 18;
               case 6 -> 39;
               case 7 -> 24;
               case 8 -> 53;
               case 9 -> 59;
               case 10 -> 0;
               case 11 -> 58;
               case 12 -> 33;
               case 13 -> 55;
               case 14 -> 27;
               case 15 -> 56;
               case 16 -> 38;
               case 17 -> 14;
               case 18 -> 51;
               case 19 -> 3;
               case 20 -> 29;
               case 21 -> 13;
               case 22 -> 20;
               case 23 -> 19;
               case 24 -> 37;
               case 25 -> 43;
               case 26 -> 46;
               case 27 -> 8;
               case 28 -> 45;
               case 29 -> 5;
               case 30 -> 12;
               case 31 -> 63;
               case 32 -> 25;
               case 33 -> 54;
               case 34 -> 9;
               case 35 -> 41;
               case 36 -> 11;
               case 37 -> 32;
               case 38 -> 4;
               case 39 -> 36;
               case 40 -> 62;
               case 41 -> 15;
               case 42 -> 44;
               case 43 -> 26;
               case 44 -> 23;
               case 45 -> 52;
               case 46 -> 17;
               case 47 -> 16;
               case 48 -> 28;
               case 49 -> 7;
               case 50 -> 61;
               case 51 -> 42;
               case 52 -> 35;
               case 53 -> 40;
               case 54 -> 22;
               case 55 -> 30;
               case 56 -> 10;
               case 57 -> 48;
               case 58 -> 49;
               case 59 -> 34;
               case 60 -> 1;
               case 61 -> 21;
               case 62 -> 50;
               default -> 6;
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

   public static Field o(long var0) {
      int var2 = m(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = n(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = g(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = h(var12[var13], var8, var9);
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
               var10 = n(221644232059412L);
            }
         }
      }
   }

   public static Method p(long var0) {
      int var2 = m(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = n(221644232059412L);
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
               var21 = n(221644232059412L);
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

   @Override
   public Item m$$0BYw3945tOifcplzDM5cgasrDnUyzZUR49yXdakYUr1Tz7rHz983u2lbZGdfvwYVfi5vvx6I4TAVnYd6whWPUkuMYPyF5aVGQ(boolean var1) {
      Set var2 = (Set)d<"Õ">(
         m$$TTAWve29Gc8nVma1dkV0C7Mh3wgwrbnwUl42ia0fyaCl9Wn144pYAV5hnnSX55ujH1KxsMkxQbVZZoL4TG9D0Bz0eA7hPXO9O.m$$RbthGzsNP3yoPgAcDuUkncLhUMarFvGUIpivMB6MFS7C1vUKBZ0GMIrDTLvI5C5VJEV70QnBYFBglL3CGG4WNrDTOFQ8erEfc
            .m$$HPxNAwYtJ8GZPZG7I5EfUG8HgfWHeEgbCbU7H7f2YJmTovQ4oXZvmAjnN839OwhHAJbSbqTiMKv9uZBZw2LvioCNf24DphqRj,
         471179991358337L
      );
      return (Item)d<"Õ">(d<"Õ">(d<"Õ">(var2, 506783046281181L), 627179338956668L), null, 359822812164281L);
   }
}
