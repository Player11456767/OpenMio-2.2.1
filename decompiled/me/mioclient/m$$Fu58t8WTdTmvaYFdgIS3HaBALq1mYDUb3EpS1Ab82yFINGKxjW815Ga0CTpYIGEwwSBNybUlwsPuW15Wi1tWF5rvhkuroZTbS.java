package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..Fu58t8WTdTmvaYFdgIS3HaBALq1mYDUb3EpS1Ab82yFINGKxjW815Ga0CTpYIGEwwSBNybUlwsPuW15Wi1tWF5rvhkuroZTbS.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;

public interface m$$Fu58t8WTdTmvaYFdgIS3HaBALq1mYDUb3EpS1Ab82yFINGKxjW815Ga0CTpYIGEwwSBNybUlwsPuW15Wi1tWF5rvhkuroZTbS {
   Object[] g = new Object[10];
   String[] h = new String[10];

   void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ChannelHandlerContext var1);

   m$$Fu58t8WTdTmvaYFdgIS3HaBALq1mYDUb3EpS1Ab82yFINGKxjW815Ga0CTpYIGEwwSBNybUlwsPuW15Wi1tWF5rvhkuroZTbS m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      byte[] var1
   );

   byte[] m$$hMTBTUjMqExxvG5onCLFCGdCJAEZnuiCgBOlbCY7Hj7Pq4xgpywXm76h4tTUpcnqt5P775xvu3X5CCEZ7o5riE6AWY4V8FmUJ();

   short m$$Q75n5RmileGubHNqHGkJbYJ4Ow77tcQUkQSnSDzxJKuW6aW10e6T4w5Fd51GppdbFva1PrakU08a1M2eeKksAAVw5xT7meZ1z();

   default DataInputStream m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(byte[] var1) {
      ByteArrayInputStream var2 = new ByteArrayInputStream(var1);
      DataInputStream var3 = new DataInputStream(var2);
      a<"Í">(var3, 573894744030797L);
      return var3;
   }

   default zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 m$$cHoCIJVyvve7jcDPES24ZHNm1Cu9gAMfHI6fHqyrnzgAxyh0Z1tDFI5M5AS4oa0JXzZUyDiwkf86Lzq7mfz6Ky0GC9eaNVsFO() {
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var1 = new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         new ByteArrayOutputStream()
      );
      a<"Í">(var1, a<"Í">(this, 663109047032494L), 535976404511876L);
      return var1;
   }

   static {
      a();
   }

   static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (h[var2] != null) {
         return var2;
      } else {
         Object var3 = g[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 10;
               case 2 -> 0;
               case 3 -> 54;
               case 4 -> 18;
               case 5 -> 28;
               case 6 -> 11;
               case 7 -> 19;
               case 8 -> 43;
               case 9 -> 63;
               case 10 -> 1;
               case 11 -> 2;
               case 12 -> 41;
               case 13 -> 49;
               case 14 -> 24;
               case 15 -> 6;
               case 16 -> 4;
               case 17 -> 35;
               case 18 -> 12;
               case 19 -> 13;
               case 20 -> 30;
               case 21 -> 27;
               case 22 -> 51;
               case 23 -> 34;
               case 24 -> 39;
               case 25 -> 44;
               case 26 -> 25;
               case 27 -> 58;
               case 28 -> 62;
               case 29 -> 53;
               case 30 -> 3;
               case 31 -> 9;
               case 32 -> 23;
               case 33 -> 20;
               case 34 -> 26;
               case 35 -> 61;
               case 36 -> 45;
               case 37 -> 31;
               case 38 -> 47;
               case 39 -> 33;
               case 40 -> 60;
               case 41 -> 22;
               case 42 -> 7;
               case 43 -> 17;
               case 44 -> 38;
               case 45 -> 56;
               case 46 -> 36;
               case 47 -> 29;
               case 48 -> 21;
               case 49 -> 52;
               case 50 -> 50;
               case 51 -> 46;
               case 52 -> 40;
               case 53 -> 5;
               case 54 -> 16;
               case 55 -> 14;
               case 56 -> 55;
               case 57 -> 37;
               case 58 -> 32;
               case 59 -> 48;
               case 60 -> 15;
               case 61 -> 57;
               case 62 -> 42;
               default -> 59;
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

            h[var2] = new String(var10);
            return var2;
         }
      }
   }

   static void a() {
      g[0] = "gIei]Ji@\"aZQ$Ao rP?\u0014?<cqnx&rU|LH,Mg\u0016BM\tExT;A\u0012@aG9i;W\u0005dh\u0014y}rlDk\u0000|^r2\u001d~CU\u0015Ix;]}bO[<WvksN\u001ehCVZY\u001c5\u0001rc\u001d?Sr\u0010xZ#oAWev\u001ffg\u0001g\bo~A\\mi\u00137f\\MXxRXT]\u001fsj\\H}\u0014\u001fGCD{\u001d\ta]js`\n7^\u0013Rm)rlleI\b7z\u0017R\u0014<Q\fInJ\u0012w\u0004O<F<c\u0006q`^*7x}o\u001b<QniOi*~EV<B\b4l\u001d]\u0015\r<";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = void.class;
      h[2] = "java/lang/Void";
      g[3] = "@GI\"32NN\u000e*4)\u0003OCk\u001c(\u0018\u001a\u0013w\r\tIv\n9;\u0004kF\u0000\u0006\tneC%\u000e\u0016,\u001cO>\u000b\u000f?\u001eg\u0017\u001ck\u001cO\u001aU6\u001c\u0014ce,70\n\u0015\u0013R\b;mnv\u0017\u0016\u0013\u001ahU\u0010\u001c\u0018\u0013T@2#-.}W0~o\nD\u0013\u0013\u0018\u001ch_T\u000f$//Bx3-\t";
      g[4] = short.class;
      h[4] = "java/lang/Short";
      g[5] = "\u0011^+Ep{\u0014\u0011\u0019E*s2Q-Q*A\u000fM8E3";
      g[6] = "&>\u0017W,$-1\u0006\u0018M*&:\u0002B";
      g[7] = "\u007f=N@N..c\u0007.C- \"Qu\\0;\"<T\u0000&}>\u0003H\u0007fAgERL)&:UMXW";
      g[8] = "\ntv\u001eI S|%\u000bt?[%&?\u0014\"L0J^\u0006:\\</^\u001d.\u000bL";
      g[9] = "\u0002+Aa:\u001d\u0004,^{\n\u0016\u0014jw\"7\u0015\u0005\u001cK|n\u001ew;D]L\nx\tM_`\"zzib5LD-w@i*c uQx\u0003z\u0005SB4\u001ag\u007f\u0016p4/\u00049\u0013SfN\u0001\tVef\u0019v8G$R\tQ%s%:\u001a\u0001\u0003\u0014pg0[=gTT\f\u00056r\"o\u001ej\u007f\\\u001d0\u0001G,^x0\u001aS{.";
   }

   static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = g[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(h[var2]);
            g[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static Field b(Class var0, String var1, Class var2) {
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

   static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               g[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     g[var2] = var11;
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
               var10 = b(491824486862821L);
            }
         }
      }
   }

   static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = h[var2];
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
               g[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(491824486862821L);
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
                     g[var2] = var17;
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
               var21 = b(491824486862821L);
            }
         }
      }
   }

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'x' && var6 != 249 && var6 != 216 && var6 != '$') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 205) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 165) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'x') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 249) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 216) {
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

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$Fu58t8WTdTmvaYFdgIS3HaBALq1mYDUb3EpS1Ab82yFINGKxjW815Ga0CTpYIGEwwSBNybUlwsPuW15Wi1tWF5rvhkuroZTbS"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }
}
