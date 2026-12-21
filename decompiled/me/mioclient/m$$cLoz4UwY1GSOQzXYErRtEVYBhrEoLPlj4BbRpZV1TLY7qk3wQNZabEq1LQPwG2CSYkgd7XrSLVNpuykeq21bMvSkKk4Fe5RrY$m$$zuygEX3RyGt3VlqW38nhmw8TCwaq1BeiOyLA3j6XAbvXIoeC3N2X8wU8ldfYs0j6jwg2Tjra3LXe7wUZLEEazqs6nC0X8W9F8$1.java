package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY;

enum m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1 {
   public static final Object[] a = new Object[10];
   public static final String[] d = new String[10];

   public m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1(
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
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 11;
               case 2 -> 21;
               case 3 -> 12;
               case 4 -> 54;
               case 5 -> 50;
               case 6 -> 10;
               case 7 -> 59;
               case 8 -> 45;
               case 9 -> 60;
               case 10 -> 48;
               case 11 -> 13;
               case 12 -> 14;
               case 13 -> 25;
               case 14 -> 19;
               case 15 -> 27;
               case 16 -> 28;
               case 17 -> 33;
               case 18 -> 36;
               case 19 -> 5;
               case 20 -> 58;
               case 21 -> 1;
               case 22 -> 8;
               case 23 -> 56;
               case 24 -> 4;
               case 25 -> 32;
               case 26 -> 37;
               case 27 -> 30;
               case 28 -> 18;
               case 29 -> 61;
               case 30 -> 42;
               case 31 -> 29;
               case 32 -> 24;
               case 33 -> 51;
               case 34 -> 7;
               case 35 -> 43;
               case 36 -> 63;
               case 37 -> 52;
               case 38 -> 40;
               case 39 -> 44;
               case 40 -> 49;
               case 41 -> 41;
               case 42 -> 17;
               case 43 -> 26;
               case 44 -> 47;
               case 45 -> 0;
               case 46 -> 35;
               case 47 -> 22;
               case 48 -> 34;
               case 49 -> 55;
               case 50 -> 20;
               case 51 -> 31;
               case 52 -> 9;
               case 53 -> 46;
               case 54 -> 23;
               case 55 -> 53;
               case 56 -> 62;
               case 57 -> 57;
               case 58 -> 15;
               case 59 -> 3;
               case 60 -> 39;
               case 61 -> 38;
               case 62 -> 16;
               default -> 2;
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
         if (var6 != 'N' && var6 != 165 && var6 != 211 && var6 != 'W') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 196) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 241) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'N') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 165) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 211) {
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
      a[0] = ")C\u0013'b\"'JT/e9jK\u0019nq 0\u0013y\fR\u001a6\u0010\t\u000fj:/qXs`|%DL=a\u0007,~P\u0005b\u0003\u0016`W0C\u001epID#}\f\u000fWn\bYu\u001ddo\u001c8z|SD,h%\u001d\u0012\n38\u00177t\u0004\u001cNx7qq\u0004??\rJ|\u0013F{\u0005aO%Jz\u0010w\f\u001e;";
      a[1] = ">XM\u001cuc0Q\n\u0014rx}PGUFc&T67wtbE\u001b\u0017lN\u0010K6&T8\u001cY;\u0013/})\fU\u001e{h\u0007p'\u0015q?gW1\u0015PC;O\u0001%Ot\tg\u0017\u0014}H\u0003HR9d:eg6\u0004fi\u0017L(3[v1i3\tU>\u001d|\u0000\u0003qvet.7M{\u0002I\u00026Q";
      a[2] = float.class;
      d[2] = "java/lang/Float";
      a[3] = void.class;
      d[3] = "java/lang/Void";
      a[4] = "7=((O,<29g',2=*";
      a[5] = "/Q{\f\u0000y!X<\u0004\u0007blYqE\u0004q(\u00039..| Z\u0005\n\u000eS\u000fU7 \fz\n@\u0004)\u0001z\fg\u001e\f]d\u0000\u00030\u00119y%^\u0013\u0007\u0004~!p\u0006\u0010\\R-\\c7:/zp;2Q|5` V\u000f'{\u0005\u0011\u000e \"7\u0002'\u0005\u0001e1L$\u0019=p7v\u001b\u00101o\u000bW<'\\";
      a[6] = ",O\u0015*f\n'@\u0004e\u0007\u0004,K\u0000?";
      a[7] = "\\Bv7\u0002\u0007XDz*<\u000f\u0002Zv*b\b\u0002@rV\u0005\u0000\u001dF&3F\u0006\u001eS\u001f";
      a[8] = "|Uv\rV4+Ew\u0007(;*U\u0014\u0007L)*)v\u0001DovH8\u0017QjG";
      a[9] = "cx1\u000fCp\"t>m\u00161uk<\u001c\u001cP\t\"\u001b\u001c<abG%\u0014,&i\u007f!\b\f-\u0005R>\u0004\n$\u0013t *\u0002Y\u0010\"#S#T3g\u0011,\u0014p\u0012\"\u0007W#-&Dq\t\u001fs\bby\u000fM\u007f&v{1\u0011g0\"\u0005=\u001e\"&D\u0013)>P0k8\u0016M{\u0012!\u0011],,\u0017)ATK%c#3\u0015\u001a'\"\u0019x\f\bf`|;\n\u000bsY#\"\u000b\u000em>{/\n\u000b\u001d";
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
            "me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1"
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(452403425769486L);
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
               var21 = f(452403425769486L);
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
            var3 = Class.forName(d[var2]);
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
               var10 = f(452403425769486L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY var1
   ) {
      var1.m$$BY2bbmx8sVCpmnKCa2m7nXGv6PMqlcSt1hZyhoUsDL2VRBIFbKiRlbP0H9C4bV5EFGMXYNhCULd5e0EgdtTGwrBhE3QsiS2Ol = b<"Ä">(
         (Float)b<"Ä">(var1.m$$xqsfzKFdtNO8EPPeo7MI3FQMTbQ79ALSXAKnFKeXpheGuP5suednzD4yAQE6PNwtW8ST70CayZqYeQLIxiAGqLWPcccEH7EZP, 627903997827567L),
         493154438490891L
      );
      b<"Ä">(
         var1.m$$Hs1i7xOVA1UxrCHI57T2rmLHsDDAsPsqZZtW0J54doS4RUTWKMzf5wojj4J1uGxx8dzp6mxjmDVxHyCBqvQHim0CfNCDT5XLr,
         var1,
         b<"Ä">(
            (Float)b<"Ä">(var1.m$$xqsfzKFdtNO8EPPeo7MI3FQMTbQ79ALSXAKnFKeXpheGuP5suednzD4yAQE6PNwtW8ST70CayZqYeQLIxiAGqLWPcccEH7EZP, 627903997827567L),
            493154438490891L
         ),
         685523972705459L
      );
   }
}
