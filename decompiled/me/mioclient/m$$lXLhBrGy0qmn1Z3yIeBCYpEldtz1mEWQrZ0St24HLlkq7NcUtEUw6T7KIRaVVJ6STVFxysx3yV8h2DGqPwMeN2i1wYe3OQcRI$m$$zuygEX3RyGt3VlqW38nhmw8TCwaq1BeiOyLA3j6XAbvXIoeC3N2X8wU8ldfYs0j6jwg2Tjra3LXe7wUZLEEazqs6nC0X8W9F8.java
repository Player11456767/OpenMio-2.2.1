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

enum m$$lXLhBrGy0qmn1Z3yIeBCYpEldtz1mEWQrZ0St24HLlkq7NcUtEUw6T7KIRaVVJ6STVFxysx3yV8h2DGqPwMeN2i1wYe3OQcRI$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$pGKh097T2JOaVvbZ0Wry4p9GQlAOABbw2PflBF7N4YqVCYPOy73IzRcvRsaje9jARIGhIQlc4AjbDLFzFfXxRl1VQ0CnddXQg,
   m$$TR3SgIT1T2TA47AnAinflWqI5N0k86FX2VCryvct419YSReKf3f8jd7Yd7IsG8Jfh0901iX76RSSbPU1rifKvFC5DiDbElP2K,
   m$$XuPBvcWTEYLFXfhxMbsVKClYBI4kDOXKU7D4MreNGYf1xrOr1vTfVakUYR0sxIV6hGkIR1vswzlVttZMIHtiTXbH14aA0Mhnp;

   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[3];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$2NYrdO5n7l4d7MPP9LQOKZMSV8D7PTGBZzUYH7989XoVBdq7hvCWjTeZ3c38oWFDnXdJx1CspQkcvC87BnHwtdI2EsQm6iYaK<"rDprF701dIQLdfe1f9Zy",65181776>())
         .length();
      char var2 = 14;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 83;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 83;
               var10006 = var6;
            } else {
               var13 = 83;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 83;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 1;
                  case 1 -> 55;
                  case 2 -> 110;
                  case 3 -> 39;
                  case 4 -> 127;
                  case 5 -> 94;
                  default -> 112;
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
            m$$pGKh097T2JOaVvbZ0Wry4p9GQlAOABbw2PflBF7N4YqVCYPOy73IzRcvRsaje9jARIGhIQlc4AjbDLFzFfXxRl1VQ0CnddXQg = new m$$lXLhBrGy0qmn1Z3yIeBCYpEldtz1mEWQrZ0St24HLlkq7NcUtEUw6T7KIRaVVJ6STVFxysx3yV8h2DGqPwMeN2i1wYe3OQcRI$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            m$$TR3SgIT1T2TA47AnAinflWqI5N0k86FX2VCryvct419YSReKf3f8jd7Yd7IsG8Jfh0901iX76RSSbPU1rifKvFC5DiDbElP2K = new m$$lXLhBrGy0qmn1Z3yIeBCYpEldtz1mEWQrZ0St24HLlkq7NcUtEUw6T7KIRaVVJ6STVFxysx3yV8h2DGqPwMeN2i1wYe3OQcRI$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            m$$XuPBvcWTEYLFXfhxMbsVKClYBI4kDOXKU7D4MreNGYf1xrOr1vTfVakUYR0sxIV6hGkIR1vswzlVttZMIHtiTXbH14aA0Mhnp = new m$$lXLhBrGy0qmn1Z3yIeBCYpEldtz1mEWQrZ0St24HLlkq7NcUtEUw6T7KIRaVVJ6STVFxysx3yV8h2DGqPwMeN2i1wYe3OQcRI$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            return;
         }

         var2 = var3.charAt(var1);
      }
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
               case 0 -> 51;
               case 1 -> 28;
               case 2 -> 1;
               case 3 -> 4;
               case 4 -> 59;
               case 5 -> 15;
               case 6 -> 36;
               case 7 -> 3;
               case 8 -> 10;
               case 9 -> 58;
               case 10 -> 48;
               case 11 -> 45;
               case 12 -> 31;
               case 13 -> 14;
               case 14 -> 62;
               case 15 -> 23;
               case 16 -> 63;
               case 17 -> 56;
               case 18 -> 41;
               case 19 -> 2;
               case 20 -> 60;
               case 21 -> 40;
               case 22 -> 25;
               case 23 -> 8;
               case 24 -> 34;
               case 25 -> 57;
               case 26 -> 17;
               case 27 -> 30;
               case 28 -> 12;
               case 29 -> 21;
               case 30 -> 9;
               case 31 -> 16;
               case 32 -> 27;
               case 33 -> 35;
               case 34 -> 22;
               case 35 -> 52;
               case 36 -> 11;
               case 37 -> 44;
               case 38 -> 26;
               case 39 -> 54;
               case 40 -> 24;
               case 41 -> 13;
               case 42 -> 42;
               case 43 -> 49;
               case 44 -> 33;
               case 45 -> 38;
               case 46 -> 18;
               case 47 -> 39;
               case 48 -> 7;
               case 49 -> 6;
               case 50 -> 47;
               case 51 -> 46;
               case 52 -> 19;
               case 53 -> 53;
               case 54 -> 5;
               case 55 -> 61;
               case 56 -> 55;
               case 57 -> 37;
               case 58 -> 29;
               case 59 -> 43;
               case 60 -> 20;
               case 61 -> 0;
               case 62 -> 50;
               default -> 32;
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

   public static void a() {
      a[0] = "\u001cjPMtM\u0017eA\u0002\u001fO\u0003f";
      a[1] = "\u001ctwSx.\u0017{f\u001c\u0015.\u0017fr";
      a[2] = "PP\fX+'[_\u001d\u0017V?HX\u0014^";
      a[3] = "c~ny\u0003Nmw)q\u0004U vd0\u0006yBs\u0002f-X>j-z[{=b\tq(bWk\u0005x\u000eUt*-Q=p|ApG\u001e\u0013:S\fx\u0001P9U#A\u001ed[lv@]jGI!B<k8H\u0014B,Ywh8'\u0013w6srP-P^l\rq$\u0013g*7M\u000f\u0012AJ#F#\u0005c?dn\u001fXi^\u0018'8XIosB\u0006PY(xz\u0002Ly#\u0014W\u001d@\u007f*\u0002q\u0003nwW\u0001'\u0000\u0017VZ\"b2ha~\u0003'$\u0013V#7ARMj}\u0019gZK8q7sXudi!'&yk,7A0mK^!n\u001bR8u\u0003$2\u0019Y\"\u0006,";
      a[4] = "\u001eC\u000bMzt,`\u0005D=|+{HEp=)W*@\u0016k\u0002vVY9wtUUQ\u001d|\u0007L?X\u0011u!{\u001c\u00199\\\u0012^\u0014rdJ1=R`\u0018u.~Qf7L1J3_bMrD/z5O\u0013EP{\u0000O\u0003w\u001f[,*<Y^@f]\u0002~6_\u0019|\u000b=\u000f\u0019#@ <)y7K\f+\u000b\fpc0v\u0001m\f*\u0017v!\\gO)~1\u001blw-b\u0011\u0010\u0000Z2n\u0017\u0019\u0016|,@\u001fd\u0015*/9>i6o\u001dF\tM\u0017*\u000b=>\u0010#L}c\u0002N\rjuePB#~w[\fZ5*\tW\u0003\u001f#L\u001fC#m5c4|PF\u0017)\u001d71\u0011\u0012!~";
      a[5] = "\u0018\u0005W!5I\u0013\nFnTG\u0018\u0001B4";
      a[6] = "B#oyo`E\"?~\u0004yT?#fH{4P\u0010N^R\u0004_5:Dd;Z$g:mFA!uY]\u001fq;K_u\u0001b\u0016A~s1ReezV6j09oa:jggba R<NgAI+\u000enZ 1q\u0018CA$'c2YU^),0~gvF}&Umu1U$\u0004>b\u0001m8|f|\t)_";
      a[7] = "|\u0007ToVpg\u000eC\u001fUpy\u000bEXE\u0019e\u0012HnM $OD\u001f\u0012tm\u0019Z`Q#t\u000b(~Zem\u000bAeSr\u001d";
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
               var10 = b(386851012743597L);
            }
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
               var21 = b(386851012743597L);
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
               var21 = b(386851012743597L);
            }
         }
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 't' && var6 != 162 && var6 != 163 && var6 != 233) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 222) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 207) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 't') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 162) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 163) {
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
            "me/mioclient/m$$lXLhBrGy0qmn1Z3yIeBCYpEldtz1mEWQrZ0St24HLlkq7NcUtEUw6T7KIRaVVJ6STVFxysx3yV8h2DGqPwMeN2i1wYe3OQcRI$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$2NYrdO5n7l4d7MPP9LQOKZMSV8D7PTGBZzUYH7989XoVBdq7hvCWjTeZ3c38oWFDnXdJx1CspQkcvC87BnHwtdI2EsQm6iYaK(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-63, 101, -42, 6, 84, -65, 105, 57, -72, -95, 73, -126, -42, -99};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
