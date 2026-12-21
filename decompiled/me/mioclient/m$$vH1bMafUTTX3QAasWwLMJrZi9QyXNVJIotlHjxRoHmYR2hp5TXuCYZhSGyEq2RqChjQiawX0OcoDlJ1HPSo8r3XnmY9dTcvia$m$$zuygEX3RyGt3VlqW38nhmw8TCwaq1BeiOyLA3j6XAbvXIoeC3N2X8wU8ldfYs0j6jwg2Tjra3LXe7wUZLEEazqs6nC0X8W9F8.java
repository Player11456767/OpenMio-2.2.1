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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

public enum m$$vH1bMafUTTX3QAasWwLMJrZi9QyXNVJIotlHjxRoHmYR2hp5TXuCYZhSGyEq2RqChjQiawX0OcoDlJ1HPSo8r3XnmY9dTcvia$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$5BcgLRmNmrUBECXEwTiy6cofamzomUCL4sqybkhddSjt6gSmLvujWkx3yFgixNPsQ7MCaRzwCioutKeVPx40kiXsAOE0nOG5j,
   m$$dVaCAn82rB3D00tSKVZEunz1mD8wSepk9UpZTQ1MdKy5ayRkEKsX7vX2kSMyjfkzeU4s9v3Q7PyK7K9vkWsKKmfq1G8TGFz5o;

   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   public static String m$$uLK64XxbGfNAvsD5KWU08JRjoEdtooj4aDikUQgz7Yaz3Acavj5tWaTG4oCSNPV4LNUfldmBgygFPIjsjTEfsnyOUt3EeNINN(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{40, -49, 49, -106, 24, 38, 56, 68};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[2];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$uLK64XxbGfNAvsD5KWU08JRjoEdtooj4aDikUQgz7Yaz3Acavj5tWaTG4oCSNPV4LNUfldmBgygFPIjsjTEfsnyOUt3EeNINN<"4t31uQB1Bhk6KIxKlauH",1056748897>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 56;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 56;
               var10006 = var6;
            } else {
               var13 = 56;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 56;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 97;
                  case 1 -> 39;
                  case 2 -> 68;
                  case 3 -> 79;
                  case 4 -> 47;
                  case 5 -> 7;
                  default -> 81;
               });
               var6++;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var16 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var16 = var13;
                  var10006 = var6;
               }
            }
         }

         String var15 = new String(var10002).intern();
         byte var10 = -1;
         var0[var4++] = var15;
         if ((var1 += var2) >= var5) {
            m$$5BcgLRmNmrUBECXEwTiy6cofamzomUCL4sqybkhddSjt6gSmLvujWkx3yFgixNPsQ7MCaRzwCioutKeVPx40kiXsAOE0nOG5j = new m$$vH1bMafUTTX3QAasWwLMJrZi9QyXNVJIotlHjxRoHmYR2hp5TXuCYZhSGyEq2RqChjQiawX0OcoDlJ1HPSo8r3XnmY9dTcvia$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            m$$dVaCAn82rB3D00tSKVZEunz1mD8wSepk9UpZTQ1MdKy5ayRkEKsX7vX2kSMyjfkzeU4s9v3Q7PyK7K9vkWsKKmfq1G8TGFz5o = new m$$vH1bMafUTTX3QAasWwLMJrZi9QyXNVJIotlHjxRoHmYR2hp5TXuCYZhSGyEq2RqChjQiawX0OcoDlJ1HPSo8r3XnmY9dTcvia$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            return;
         }

         var2 = var3.charAt(var1);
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

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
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

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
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
               var10 = b(369099557260160L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(369099557260160L);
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
               var21 = b(369099557260160L);
            }
         }
      }
   }

   public static void a() {
      a[0] = "pPu=]e{_dr6go\\";
      a[1] = "\u001eX!DDa\u0015W0\u000b)a\u0015J$";
      a[2] = "Dfup${Oid?Yc\\nmv";
      a[3] = "kFS\"lAeO\u0014*kZ(NYksf7A0.c{Rw%|TogP*8IcLQ'&<\u007f\u007f{3\u0019OgiW\u0011\u0007oVTL5\"\\|4K\rzQvs`$\u0015m}AZ8>7|w`\u0015%TGgT%\u007fJMig\u0011\u00054fVp\u0012ww\u001d^M\u0010\u0016<JR@\u000b&d\nk\u0007Y5pWaf%|WWAWN\u0019i_Q\u0010E!mCq\u001b)\frOw\u0012?*la\u007fo<|o\u0018^b\u001f9]giF>|K\u001c^\u001b\n\u001a=BbE$<5D0I\n(7zlQ\u001c|Ivc\u0014\n\u001a_bCf\u001c5t]0M>\u007f]\u0016Q\u001a;w";
      a[4] = ">+U$y\u0016\f\b[->\u001e\u000b\u0013\u0016,s_\u0013/\t#\u001a\u001a\u00032l\u0015\u000fH4&Y2\u0000\f)*r3\r\u0012\\6A\u0019\u0019-/.W5;3\u000f\u001fj.\u001f\u0016<5\n)'N1?M\u0002\u000e!\r4\u007f8\u0012\nW5I\u0002?\u00114\u000eY6\u000fK*\u0004W\u0005;1T/h\u00128C\u0017T`/:\"\\\u0003l\"!\u0012\u0004CUes\u0001\u0010\u001e_\u0004\u000fH7\u001e\u007f5d-\t\u0016oro\u0015\r\nOy\u00038\u0012\u0006Ip\u0015\u001e\f(A\r\u0016H\u000fQ`\u00005\r=.W$\u0014H+U`y .]\u000b\\'\u000e\bU\r\u000e+ \u001cW3R36H)?]v .?+}\u00046\u0001\u0014\u0014\u000e/\u0014K=_ox\u0011C^";
      a[5] = "2\u001d\u0017>W\u000e9\u0012\u0006q6\u00002\u0019\u0002+";
      a[6] = "]d]!M\u0018[v\u0002&(AK(\u0003\u0012IT+z&:YFZm?\u001fUN*}?%y{_c\u0003yrE\u0007a],DD'i\t\u0007zN\u0006>\u0007=vM\u0005x<'zy[@89NA\fY?)g\u001c\u0005t\u0005\tHz\u000eG=\fu\u001d\u0003y4\u0000in\u0003M\u001f\u001fJ\u0019\u001cz=\rDu\u001fj<@\u0013K\u0006o\u0007?JO\u00188f";
      a[7] = "FPI`\b\u0003\bBU\u0004\u0012W\u0013TEC\u0002>N\u0012\u0017|\u0015Y\u000f\u0016Zkl\u0007\u0005\u0014\u0017n\u001eZ\u0015TI\u0004]G\u0016ML9\u0013U\n)";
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
            "me/mioclient/m$$vH1bMafUTTX3QAasWwLMJrZi9QyXNVJIotlHjxRoHmYR2hp5TXuCYZhSGyEq2RqChjQiawX0OcoDlJ1HPSo8r3XnmY9dTcvia$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static int a(long var0) {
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
               case 0 -> 22;
               case 1 -> 0;
               case 2 -> 37;
               case 3 -> 59;
               case 4 -> 20;
               case 5 -> 52;
               case 6 -> 5;
               case 7 -> 38;
               case 8 -> 54;
               case 9 -> 34;
               case 10 -> 3;
               case 11 -> 55;
               case 12 -> 14;
               case 13 -> 15;
               case 14 -> 27;
               case 15 -> 9;
               case 16 -> 19;
               case 17 -> 58;
               case 18 -> 46;
               case 19 -> 30;
               case 20 -> 23;
               case 21 -> 49;
               case 22 -> 43;
               case 23 -> 44;
               case 24 -> 40;
               case 25 -> 31;
               case 26 -> 24;
               case 27 -> 17;
               case 28 -> 12;
               case 29 -> 32;
               case 30 -> 47;
               case 31 -> 62;
               case 32 -> 18;
               case 33 -> 36;
               case 34 -> 10;
               case 35 -> 48;
               case 36 -> 29;
               case 37 -> 42;
               case 38 -> 41;
               case 39 -> 1;
               case 40 -> 6;
               case 41 -> 56;
               case 42 -> 28;
               case 43 -> 57;
               case 44 -> 26;
               case 45 -> 35;
               case 46 -> 33;
               case 47 -> 63;
               case 48 -> 60;
               case 49 -> 53;
               case 50 -> 7;
               case 51 -> 11;
               case 52 -> 8;
               case 53 -> 50;
               case 54 -> 2;
               case 55 -> 61;
               case 56 -> 51;
               case 57 -> 13;
               case 58 -> 39;
               case 59 -> 16;
               case 60 -> 25;
               case 61 -> 45;
               case 62 -> 21;
               default -> 4;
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 239 && var6 != 243 && var6 != 'o' && var6 != 't') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 194) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 228) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 239) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 243) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'o') {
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
}
