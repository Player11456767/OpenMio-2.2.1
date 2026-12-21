package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import me.mioclient.m..cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY;
import net.minecraft.util.InvalidIdentifierException;

enum m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3 {
   public static final long a;
   public static final Object[] d = new Object[18];
   public static final String[] e = new String[18];

   public m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 6386172509971605034L;
      long var10002 = -128599850214853416L ^ var0;
      byte var10001 = -1;
      a = var10002;
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (e[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 29;
               case 1 -> 17;
               case 2 -> 23;
               case 3 -> 59;
               case 4 -> 24;
               case 5 -> 56;
               case 6 -> 33;
               case 7 -> 8;
               case 8 -> 1;
               case 9 -> 19;
               case 10 -> 60;
               case 11 -> 21;
               case 12 -> 49;
               case 13 -> 13;
               case 14 -> 20;
               case 15 -> 37;
               case 16 -> 48;
               case 17 -> 62;
               case 18 -> 61;
               case 19 -> 55;
               case 20 -> 63;
               case 21 -> 47;
               case 22 -> 16;
               case 23 -> 52;
               case 24 -> 18;
               case 25 -> 32;
               case 26 -> 54;
               case 27 -> 35;
               case 28 -> 31;
               case 29 -> 6;
               case 30 -> 27;
               case 31 -> 57;
               case 32 -> 53;
               case 33 -> 38;
               case 34 -> 15;
               case 35 -> 12;
               case 36 -> 50;
               case 37 -> 9;
               case 38 -> 25;
               case 39 -> 39;
               case 40 -> 43;
               case 41 -> 34;
               case 42 -> 7;
               case 43 -> 10;
               case 44 -> 0;
               case 45 -> 44;
               case 46 -> 22;
               case 47 -> 40;
               case 48 -> 5;
               case 49 -> 42;
               case 50 -> 3;
               case 51 -> 51;
               case 52 -> 30;
               case 53 -> 26;
               case 54 -> 58;
               case 55 -> 46;
               case 56 -> 11;
               case 57 -> 14;
               case 58 -> 4;
               case 59 -> 2;
               case 60 -> 28;
               case 61 -> 41;
               case 62 -> 45;
               default -> 36;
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

            e[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'A' && var6 != 229 && var6 != 'l' && var6 != 212) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 193) {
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
            if (var6 == 'A') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 229) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'l') {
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
      d[0] = "w{Ur]gyr\u0012zZ|4s_;lrhF9n\u007fYkPIUZ8]P=|ZaR\u007f\u0014'D8i|)sW_iKJo\u0000ILN1]yBmO\u001coSAHW5p_zmL\u0015ZdKh]IkBdSI\u0015LgB-S2&d=/LCmczRT\u0019v\u0003app\nLN";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "C\r*\f4CM\u0004m\u00043X\u0000\u0005 E\u0007C[\u0001Q'6T\u001f\u0010|\u0007-nm\u001eQ6\u0015\u0018a\f\\\u0003n]TY2\u000e:Hz%@\u00050\u001f\u001a\u0002V\u0005\u0011cF\u001af5\u000eTt2p\u0004<h~\u001d5)%\u001a\u00182Q\u0014'Ij\u0019O#\u001aVL<T\u0019\u0014\u001e`)g\u00130V\u0018!I'\f[\u007f\u001ce&\u0010";
      d[4] = double.class;
      e[4] = "java/lang/Double";
      d[5] = "\b\u001f'd#\u0003\u0016\u0017=+n\u0019\f\u001d$w\u007f\u0013\f\n\u007fQd\u001b\u0007+?ly";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = "\u0018.#\u0011Q\u0003\u0016'd\u0019V\u0018[&)XB\u0001\u0001~I:a;\u0007}99Y\u001b\u001e\u001chES]\u0014)|\u000bR&\u001d\u0013`3Q\"'\rg\u0006p?A$t\u0015N->:^>jT,\t_*\u000b[M>t\u001a[\u0004,\u007f:\u0005\u000b6\u0006\u00194*}Y\u0006\u001cA2\f\u001e<'L%uZ4\f\u007f\u0013y[!\u001a<(\b";
      d[8] = float.class;
      e[8] = "java/lang/Float";
      d[9] = "\fR\u0004cl1\u0007]\u0015,\u00041\tR\u0006";
      d[10] = "\u0013\u001b*4o\u0013\u001d\u0012m<h\bP\u0013 }k\u001b\u0014Ih\u0016A\u0016\u001c\u0010T2a93\u001ff\u0018c\u00106\nU\u0011n\u00100-O42\u000e<Ia)V\u0013\u0019\u0014B?k\u0014\u001d:W(38\u0011\u00162\u000fUEF:j\n>\u0016\t*qn`MGO@6OH\u000bHv=n\u000f\r\u0006u!R\u001a\u000b<J(^\u00057\u001dm\u001f3";
      d[11] = "'R&trJ,]7;\u0013D'V3a";
      d[12] = "qXnI0\u0019v\u001a\";&N0\u000e.;#X*\u0000l\u0005?\u001c4ckIcF7\f3\u0003&LK";
      d[13] = "bXy7JJf\t$q1\u001a8T)3o\u001d8N-O\u000fN8_z$A\r`M@";
      d[14] = "@7W\u001f\u001d\u0004\u000e4\u0011\\-\u000e\u0012sq\u000eI\u001c\u0012\u000f\u0010\u0016V\u001dB5\u001e[N]\u007f";
      d[15] = "q\u00120\u0000];w\u001f%G +*\u0004'TD*KF<\u0001E;$\u001evDOG";
      d[16] = "^(\r8BrYjAJKdHaL;A\u00054(k;a4_MU3qsTuQ/Qx8XN#Wq.~P\r_\f-(St~\u0001\u000ema\u000bI%/(wp~x\u001bN\u0001.B&5h\t(\u0010*\u001b|\u000b\u0016L2\r(u\u001aCw\u001bNc\u000ec\u0005\raH1\u0010./+azqy*#1qB%X*\u0000!@6\u001c\u0013\n.V$TpT8I4d/\u0001sKv\u001fkX7SH";
      d[17] = "9!cWI]a!d\u0011;\u0001)\u007fj\u0016J\u000bH\u0003#1J+yhF\u000fB;>c~\u000b^\u001b5\u000fS\u0014R\u001d<\u0019u\n|\u0015A\u001a#\t\u00054L9f;z\u0003h\u0018#-\u000145,E[_\bk\u0002cSYZg,wQg\u0006\u007f:#/k\t:,E9\u007f)H:j\u0012@Zc\u0018 ;\u000b;4\u001d(k\u0001\t{me\u0017\u0007\u0004n*\u0018U\u0001\u0000iis\u001bBX{S!\u0019\u0004\u0001y<ySA\u000b\u0005";
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$3"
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = e[var2];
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
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(809095062930772L);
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
               var21 = f(809095062930772L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(e[var2]);
            d[var2] = var3;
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(809095062930772L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY var1
   ) {
      try {
         var1.m$$BY2bbmx8sVCpmnKCa2m7nXGv6PMqlcSt1hZyhoUsDL2VRBIFbKiRlbP0H9C4bV5EFGMXYNhCULd5e0EgdtTGwrBhE3QsiS2Ol = b<"Á">(
            (Float)b<"Á">(var1.m$$xqsfzKFdtNO8EPPeo7MI3FQMTbQ79ALSXAKnFKeXpheGuP5suednzD4yAQE6PNwtW8ST70CayZqYeQLIxiAGqLWPcccEH7EZP, 1016992048195088L),
            924206105705273L
         );
         b<"Á">(
            var1.m$$Hs1i7xOVA1UxrCHI57T2rmLHsDDAsPsqZZtW0J54doS4RUTWKMzf5wojj4J1uGxx8dzp6mxjmDVxHyCBqvQHim0CfNCDT5XLr,
            var1,
            b<"Á">(
               (Float)b<"Á">(var1.m$$xqsfzKFdtNO8EPPeo7MI3FQMTbQ79ALSXAKnFKeXpheGuP5suednzD4yAQE6PNwtW8ST70CayZqYeQLIxiAGqLWPcccEH7EZP, 1016992048195088L),
               924206105705273L
            ),
            1254122176797938L
         );
         if (b<"Á">(
            var1.m$$RoZYiKp74OZfWDxyf8gC3psJCgCp3HbYSeU6Gp0sWENXenDRXtO7esJFNmvKdAaUGyCHYNlwcg7r3nxClApyn8avwZ2yxyJjl,
            b<"Á">(
               (Float)b<"Á">(var1.m$$Lnvrg6JGNgZ0OPRZ1OO7BesuCheeTHEZn7VHxppXLVjoDpgPVBAxpWFa2xzjokRJFFfuGa2t58PlRd26C3gpyG5yWSYwRnGOA, 1016992048195088L),
               924206105705273L
            ),
            TimeUnit.SECONDS,
            1179693522676721L
         )) {
            b<"Á">(var1.m$$RoZYiKp74OZfWDxyf8gC3psJCgCp3HbYSeU6Gp0sWENXenDRXtO7esJFNmvKdAaUGyCHYNlwcg7r3nxClApyn8avwZ2yxyJjl, (int)a, 913973603351760L);
            b<"Á">(var1, 1063683515492729L);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }
}
