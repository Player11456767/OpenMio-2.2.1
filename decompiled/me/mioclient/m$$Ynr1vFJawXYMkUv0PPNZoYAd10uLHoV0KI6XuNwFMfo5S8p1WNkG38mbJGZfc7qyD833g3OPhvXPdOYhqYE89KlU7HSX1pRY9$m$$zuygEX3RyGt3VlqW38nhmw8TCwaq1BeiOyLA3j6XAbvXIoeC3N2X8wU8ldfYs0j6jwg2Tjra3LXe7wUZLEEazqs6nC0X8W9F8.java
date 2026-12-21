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
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.1;
import me.mioclient.m..Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.2;
import me.mioclient.m..Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.3;
import net.minecraft.util.InvalidIdentifierException;

enum m$$Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$3W22QRgFdH2CpV43nX9NLV7hhy9spiLSdiHTZRbNHBPnoEZPzSjyat2tSD4rtgUS1RFuQMIs2si249Vt8TTeAyVcTg3ETgRSK,
   m$$f9Xx3SQcrLGa3GbrEWSdXroUSA78AvFvoPqIgA3J7m1nhVgP3eAJrl7vMZhr18MeY40UhgbPtS26TpiHA2PEPcWekonoXMFfX,
   m$$BVcXdDDxeR6sprxjh5UaTVwBrjei4nLEPQrrOlCdQX71LHIjfvNjsvchtIhBYBSdEX1bDsXrI11OuGP4QXFfZDJeYRWcQX7wx;

   public static final Object[] a = new Object[13];
   public static final String[] b = new String[13];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[3];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$pYrUrEFI3amgo0h2mGRvK7caU24KVT71YctGCLyljpGjLXAWnC9t1xCB6JUsG8ATUbdoE7eeZ0TQaKV8HwfTIvkahgHXDHqar<"NGL9M02WR0VtL8i30y7K",309671715>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 68;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 68;
               var10006 = var6;
            } else {
               var13 = 68;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 68;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 66;
                  case 1 -> 63;
                  case 2 -> 34;
                  case 3 -> 30;
                  case 4 -> 13;
                  case 5 -> 79;
                  default -> 113;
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
            m$$3W22QRgFdH2CpV43nX9NLV7hhy9spiLSdiHTZRbNHBPnoEZPzSjyat2tSD4rtgUS1RFuQMIs2si249Vt8TTeAyVcTg3ETgRSK = new 1(var0[2], 0);
            m$$f9Xx3SQcrLGa3GbrEWSdXroUSA78AvFvoPqIgA3J7m1nhVgP3eAJrl7vMZhr18MeY40UhgbPtS26TpiHA2PEPcWekonoXMFfX = new 2(var0[0], 1);
            m$$BVcXdDDxeR6sprxjh5UaTVwBrjei4nLEPQrrOlCdQX71LHIjfvNjsvchtIhBYBSdEX1bDsXrI11OuGP4QXFfZDJeYRWcQX7wx = new 3(var0[1], 2);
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
               var10 = b(625243751163098L);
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
               var21 = b(625243751163098L);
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
               var21 = b(625243751163098L);
            }
         }
      }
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
            "me/mioclient/m$$Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 170 && var6 != 228 && var6 != 'w' && var6 != 'g') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 232) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 220) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 170) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 228) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'w') {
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               case 0 -> 53;
               case 1 -> 3;
               case 2 -> 24;
               case 3 -> 32;
               case 4 -> 7;
               case 5 -> 23;
               case 6 -> 19;
               case 7 -> 59;
               case 8 -> 61;
               case 9 -> 38;
               case 10 -> 49;
               case 11 -> 6;
               case 12 -> 31;
               case 13 -> 27;
               case 14 -> 43;
               case 15 -> 55;
               case 16 -> 29;
               case 17 -> 42;
               case 18 -> 50;
               case 19 -> 35;
               case 20 -> 16;
               case 21 -> 41;
               case 22 -> 47;
               case 23 -> 30;
               case 24 -> 0;
               case 25 -> 36;
               case 26 -> 13;
               case 27 -> 1;
               case 28 -> 20;
               case 29 -> 26;
               case 30 -> 46;
               case 31 -> 58;
               case 32 -> 22;
               case 33 -> 5;
               case 34 -> 17;
               case 35 -> 4;
               case 36 -> 45;
               case 37 -> 14;
               case 38 -> 18;
               case 39 -> 60;
               case 40 -> 28;
               case 41 -> 12;
               case 42 -> 57;
               case 43 -> 34;
               case 44 -> 52;
               case 45 -> 10;
               case 46 -> 11;
               case 47 -> 8;
               case 48 -> 15;
               case 49 -> 2;
               case 50 -> 44;
               case 51 -> 21;
               case 52 -> 39;
               case 53 -> 63;
               case 54 -> 37;
               case 55 -> 51;
               case 56 -> 54;
               case 57 -> 9;
               case 58 -> 48;
               case 59 -> 62;
               case 60 -> 40;
               case 61 -> 25;
               case 62 -> 33;
               default -> 56;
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
      a[0] = "RRbz/\u0000\\[%r(\u001b\u0011Zh3\u001f\u0001M\u0006:Q\f\u000eHo\u0015Z-:I\u0007\u001cG\b5Pn\rsw_J{\u0004x\u0010_t~zO3!Hq\u0001q)Zl\u000f<&\u0011!Tp\u007f/+\rup\u0016q%XNN\b/u\\X\u0004\u0003G.\u0019gg(X\u001f\u0007Nn\t/\u007f$Sb{_\u00157\u000eG\u001eN\u007fKR\u0013hm3\u0016Xr\u0014$\u0014\u0016xC\u007fA*\u001eh\u0004ty.\u0002H\u000f\u0018T1\u000eN\u0006\u000er/ F{\r$,Ygv.a\u001e&PR\u000f$\b]g\u000f;B~\u0003[Q\u0015dv\u0005\t];pt;UE-$\n7Z\u0000;B\u001c#zr-m7\u001c\tY\u000f'\u001eWh\u000e\n/";
      a[1] = float.class;
      b[1] = "java/lang/Float";
      a[2] = ">\u001fW^e@>\u001f@\u0002iO$T@\u001ciZ#%\u0010B?";
      a[3] = "gr\u001aTD&l}\u000b\u001b9>\u007fz\u0002R";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "h;&yO\"c476$ w7";
      a[6] = "^B\u0017pW&UM\u0006?:&UP\u0012";
      a[7] = "2-\u001dA\u001bs\u0000\u000e\u0013H\\{\u0007\u0015^I\u0011:0\u000f\u0002\u0015CX#\u0000\u0007|lS\u00024\u0006\u0014eN';\u001f}tzXQ\u0005h}q?Q;m\u0003F\u001c/\u0007bxx\u0006T#\u001cE/>/\u001bc\u0006&\u0004\u0003:cox\nV\u0001]q&ZR\u0017\u0017zN\u0001\u0017(tQQ0\t\u0001}p&P*\u001cq\u0002V:9ATgGPE\u001d\u0000\u0011d\u001c\u0018\u0017am-;\u00187P\u0006H\u0005\u0010'\u0017\rp\u0001\f\u0007\u001ca]\u001e\u0000\u0001\u0015w{\u0000.\tht-\u0003W(eWh1(\u001fAv-'S(\u001cBKQ\r\u0014BlmY\u000bFNBy[5\u001aVT-%9\u0015\u0013BK3-5aTd\u0018\u0012FJv.1Y'\u001ds&R";
      a[8] = "\u00032dr0C\b=u=QM\u00036qg";
      a[9] = "%>*ydF|{-`\u0001@pakrFP\u00199pa=_#d\u007f\"f>#ou#}Fv:.g\u0001\u0002\"9pzy[g>i\u001f";
      a[10] = "sW2~.\u007f(\u0013'\u0012{mot\u000f\u007fT \u0012s\u0018\\/{8VjQf\u0010%NiP\\\u0013\u001cT9`Q#\trj^rp\u0018d\nr\"\u0018\u001c{*`n\b\u0002A\u0006/G9xo\u000b@y>9U5Q{y'H\u0010\\/\u0013\nN5\u007fnp\u001b\u0011\u0015cS\u001f.M;M$ /Ofk\\\f*\u001aV+%\"(J;xc(\u007f*o)}*#G<ow}C";
      a[11] = "e5\u0014n}q>q\u0001\u0002(cy6\u0010g\u0012?\u0007\u001a x\bq\f*IF!$j'K|\u0015.o\u0017LRvp\u0010t\u0012e=.d\"-l\u0015\f*\u0010\u001b_\u00130\u0019\n=\u007f\tw%-\u0010K\u0012\f,\"6h3\u0004\u0018\u0007\th#0\u0005!(g\u0014rm\u0007\u0014\u007f,6\u0004\u00071Y'\no\u0012\bz\u0010\u0014\u000e5p>=/k%Nc),mH";
      a[12] = "\u0000]UAg\f^\u001d\u0002\u0017\u0018\tT[RMt;\u0000\u0018\b\u0015\u0018VSD\u000eV`\u0003\u0006\u001fJ*\"\u0011\u0001\u001b\f\u0017zU\\D2";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public float m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(String var1, boolean var2) {
      m$$Ynr1vFJawXYMkUv0PPNZoYAd10uLHoV0KI6XuNwFMfo5S8p1WNkG38mbJGZfc7qyD833g3OPhvXPdOYhqYE89KlU7HSX1pRY9$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var10000;
      try {
         var10000 = this;
         if (var2) {
            return a<"è">(
               this,
               a<"è">(
                  RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                     .field_1772,
                  var1,
                  899971393017731L
               ),
               742427766659429L
            );
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return a<"è">(
         var10000,
         m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB.m$$0EamhOBKO53b7FTInsEKAyYgGGs1ndX2QqsiesT60uJawO4khwrKtVpAJczxbf1xb9KFfXAnXjgyrkilgORYZDqRlXryxl2MO
            .m$$ZaD3M0jv7OKLL5o46rdCtPy8hIHUWkQwHiymBJrAs8Rx7AkYyizdJsbYM7bheQ2XDJQqqsI7QTERMWze3ESAiWCzZZRMyzfVV(var1),
         742427766659429L
      );
   }

   public abstract float m$$VQeBiYQFF92st4KpYnl7JJZWvgzGjBP4Dd9SFTh4QWYtzxAIcX5Qp3MUZowrwkKm0ljNF9ZAlkex9P3KyEVeoeW2idm8qJEa8(float var1);

   public static String m$$pYrUrEFI3amgo0h2mGRvK7caU24KVT71YctGCLyljpGjLXAWnC9t1xCB6JUsG8ATUbdoE7eeZ0TQaKV8HwfTIvkahgHXDHqar(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{16, 39, 54, -73, 8, -24, 14, -33, -120, 81, 81};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
