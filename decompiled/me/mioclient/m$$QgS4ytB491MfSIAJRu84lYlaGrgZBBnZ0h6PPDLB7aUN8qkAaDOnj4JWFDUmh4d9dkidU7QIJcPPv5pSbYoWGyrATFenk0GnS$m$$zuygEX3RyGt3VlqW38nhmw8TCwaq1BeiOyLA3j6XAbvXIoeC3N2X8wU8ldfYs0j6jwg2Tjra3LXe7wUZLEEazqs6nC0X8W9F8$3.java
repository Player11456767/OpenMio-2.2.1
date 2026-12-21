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
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.util.InvalidIdentifierException;

enum m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3 {
   public static final Object[] c = new Object[21];
   public static final String[] d = new String[21];

   public m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3(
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
               case 0 -> 14;
               case 1 -> 40;
               case 2 -> 47;
               case 3 -> 12;
               case 4 -> 45;
               case 5 -> 53;
               case 6 -> 46;
               case 7 -> 39;
               case 8 -> 43;
               case 9 -> 44;
               case 10 -> 52;
               case 11 -> 61;
               case 12 -> 36;
               case 13 -> 20;
               case 14 -> 54;
               case 15 -> 18;
               case 16 -> 50;
               case 17 -> 59;
               case 18 -> 7;
               case 19 -> 19;
               case 20 -> 23;
               case 21 -> 16;
               case 22 -> 6;
               case 23 -> 8;
               case 24 -> 33;
               case 25 -> 24;
               case 26 -> 27;
               case 27 -> 38;
               case 28 -> 35;
               case 29 -> 22;
               case 30 -> 25;
               case 31 -> 60;
               case 32 -> 34;
               case 33 -> 3;
               case 34 -> 21;
               case 35 -> 30;
               case 36 -> 9;
               case 37 -> 41;
               case 38 -> 32;
               case 39 -> 56;
               case 40 -> 5;
               case 41 -> 29;
               case 42 -> 42;
               case 43 -> 31;
               case 44 -> 13;
               case 45 -> 48;
               case 46 -> 58;
               case 47 -> 15;
               case 48 -> 2;
               case 49 -> 28;
               case 50 -> 37;
               case 51 -> 55;
               case 52 -> 49;
               case 53 -> 63;
               case 54 -> 62;
               case 55 -> 57;
               case 56 -> 0;
               case 57 -> 11;
               case 58 -> 26;
               case 59 -> 17;
               case 60 -> 4;
               case 61 -> 10;
               case 62 -> 51;
               default -> 1;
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

   public static void b() {
      c[0] = "Cos@!;]gi\u000fF:L|dU`<";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "y\u0019bkT?y\u0019u7X0cRu)X%d#'r\u0000o";
      c[3] = "\u0006F_\u0012\u0018U\u0006FHN\u0014Z\u001c\rHP\u0014O\u001b|\u0012\u000fF\r";
      c[4] = "3\u0011&\u001e6=8\u001e7QW33\u00153\u000b";
      c[5] = "UZ\u0011\u0000'\u001e[SV\b \u0005\u0016R\u001bI\u001f\u0016k\u000bF\u0019\fE\u0001\u000er\u000b\u001d8yum\u0018vETfS\f\t\u0003_e}/ +\bW\t=\u001e5t}\b\f\u001b?\u0000NT,/5wQUY\u0004&~{j\u0000&E\\\u0006[\u0006'\u0015m\bn$\u0004\u0012hoIX>\"ZfP:\t\bJ~k++\u001fS\u000fx\u0003\u001dUU\u001b\u001b\u0017;\b_zg^\u001c\b\u007fK\f;\"\u0000o\f\u0007\u0003&\u001cO\u0007k.9\u0010I\u000e}\b'>As~^$G`~]\u001b\u00168WZ|^\u0000C`\u0007H8v\u001d\\Yf\u001e~\u001b\u000eUH\n|%RM^^\u0002)]\bH8\u0014=}z^\u0017?\u0002\u000eQ|]\u0016Io\u0006yUjB";
      c[6] = "QC\u0005>z=QC\u0012bv2K\b\u0012|v'Ly@ &g\r";
      c[7] = int.class;
      d[7] = "java/lang/Integer";
      c[8] = "/1\bn89/1\u001f2465z\u001f,4#2\u000bMpdbu";
      c[9] = "[d|\u0015\b7ElfZj+Bq";
      c[10] = "u?iO\f\u001fu?~\u0013\u0000\u0010ot~\r\u0000\u0005h\u0005,SXE";
      c[11] = "\u0017Vw\u0000{k\u0017V`\\wd\r\u001d`Bwq\nl5\u0016.2";
      c[12] = "\u000b\u0015=\u0005c'\n\u0015}~=)\u0017h,\u000e!@\u001cP,\u001cm;\u0013V|~";
      c[13] = "\u0003=7p{V@ 6{\u0000]X>>B;\u000e\u000egF+c\rZ)-i`MV[";
      c[14] = "{R\u0005\f=_\"XP\u0002V@)O\u0000[:ry\u000e_\rV\u001a8\u000f\u0010_+AuB\u001a<";
      c[15] = "Fno\u0012dxBop_\u0007(\u001cplx<{K$\u0014\u0011dx\u001eg\u007fSg8\u0012\u0015";
      c[16] = "!\u0016B\u0015d c\u0015\u0002\u0019\u0016*c\u0018\u0003\u0019j,eu\u001eKj0!\u0012\u001fK*K";
      c[17] = "o)i\u0015\u0000Rkl(\u0011f\u000f8lp\u0012\n=h .DZjo.,N\u0019P5{nHfP%wa\u000f]\u00037`!u";
      c[18] = "\u0013%/\u0007s\u0011J/z\t\u0018\u000eA8*Pt<\u0011yu\u0007\u0018WSu-Yx\u000bO%!7";
      c[19] = "y|\u0011\u0012t\u0015,{\u0004\u001c\u000e\u0001n3\u0007\u001e\u007f\u000b\u000fON9\u007f+>$+\u0007w;y/\u0013\u0003k\u001brC>\u001cg\u001d{U\u0018\u0002I\u0015\u0006VN\u000104\u000bu\u000b3O\u0003/TN%44r`(Sj\b,N\u000e[lZ `\u001aYR\u00068vN'^\t}`(1J)\u000fv\u0007\u001auZ$TM3>;sQEc2\u00023z\u000e\u0003q\u001f2qu_qU%q\u0015\u0003m\u0005)\u001f";
      c[20] = "'Yr#\u0011J&Y2XI@0\u001e\u000eb_J1\u001851M]qb";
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
            "me/mioclient/m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
         if (var6 != 197 && var6 != 227 && var6 != 'F' && var6 != 228) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'u') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 231) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 197) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 227) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'F') {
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

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
               var21 = f(298172928938589L);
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
               var21 = f(298172928938589L);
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               var10 = f(298172928938589L);
            }
         }
      }
   }

   public double m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ItemStack var1, FoodComponent var2) {
      if (b<"u">(var1, DataComponentTypes.field_53964, 1244386082292989L) instanceof ConsumableComponent var3) {
         Iterator var9 = b<"u">(b<"u">(var3, 1065169743714928L), 1163362818385134L);

         while (b<"u">(var9, 889254450988284L)) {
            ConsumeEffect var5 = (ConsumeEffect)b<"u">(var9, 1455935803585122L);
            if (var5 instanceof ApplyEffectsConsumeEffect var6) {
               int var7 = b<"ç">(var6, 1350255686229667L);

               try {
                  if (var7 > 0) {
                     return var7;
                  }
               } catch (InvalidIdentifierException var8) {
                  throw a(var8);
               }
            }
         }
      }

      return 0.0;
   }

   public static int m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ApplyEffectsConsumeEffect var0) {
      Iterator var1 = b<"u">(b<"u">(var0, 979144312459479L), 1163362818385134L);

      while (b<"u">(var1, 889254450988284L)) {
         StatusEffectInstance var2 = (StatusEffectInstance)b<"u">(var1, 1455935803585122L);

         try {
            if (b<"u">(var2, 1041016567133626L) == StatusEffects.field_5924) {
               return b<"u">(var2, 1285798744952044L);
            }
         } catch (InvalidIdentifierException var3) {
            throw a(var3);
         }
      }

      return 0;
   }
}
