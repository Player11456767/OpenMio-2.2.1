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

public enum m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 {
   m$$j91WW6Ae3426cxosDRtWTOUMUdf2CZGudb7WfBG7KYCBXIAxUBoWQngeDKQrZfVCmHHMZlabUCzZp8nQCdbzcmLDaOk6SyTaF,
   m$$PSQRqWmVdh579Qh6TgOwbarbpT54sBfKQX32YqQs9pA72OFSqcYwCdtzhITNVNs0ffdxiEpky7jw1X418HJRANclFyr99idit,
   m$$wAn5CxlqmyLKQRNxktqj1etGbkPi04Hd4L7VWGWqGUV3xZUUgicCmTU7kYwqVJXLvOL2dkZPintlKYmTyCRizvseV6p7dDsic;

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
      int var5 = (var3 = (String).m$$tasK3VOsMFV1WlgwtoH414FbWF50InvBu3m8uzSLCnDUDkEgAzt6ekvoJhFNIELZisjL0X9g2I3Nt2qhcjvJ8mWTMGGLDb2kZ<"QNdNi9qqrbcYvwS7eUKK",1904921830>())
         .length();
      char var2 = 11;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 85;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 85;
               var10006 = var6;
            } else {
               var13 = 85;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 85;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 17;
                  case 1 -> 15;
                  case 2 -> 5;
                  case 3 -> 56;
                  case 4 -> 5;
                  case 5 -> 48;
                  default -> 5;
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
            m$$j91WW6Ae3426cxosDRtWTOUMUdf2CZGudb7WfBG7KYCBXIAxUBoWQngeDKQrZfVCmHHMZlabUCzZp8nQCdbzcmLDaOk6SyTaF = new m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            m$$PSQRqWmVdh579Qh6TgOwbarbpT54sBfKQX32YqQs9pA72OFSqcYwCdtzhITNVNs0ffdxiEpky7jw1X418HJRANclFyr99idit = new m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
            );
            m$$wAn5CxlqmyLKQRNxktqj1etGbkPi04Hd4L7VWGWqGUV3xZUUgicCmTU7kYwqVJXLvOL2dkZPintlKYmTyCRizvseV6p7dDsic = new m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               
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
               case 0 -> 24;
               case 1 -> 3;
               case 2 -> 15;
               case 3 -> 34;
               case 4 -> 11;
               case 5 -> 28;
               case 6 -> 62;
               case 7 -> 26;
               case 8 -> 7;
               case 9 -> 8;
               case 10 -> 32;
               case 11 -> 17;
               case 12 -> 13;
               case 13 -> 63;
               case 14 -> 33;
               case 15 -> 46;
               case 16 -> 55;
               case 17 -> 56;
               case 18 -> 29;
               case 19 -> 2;
               case 20 -> 45;
               case 21 -> 5;
               case 22 -> 37;
               case 23 -> 40;
               case 24 -> 43;
               case 25 -> 6;
               case 26 -> 59;
               case 27 -> 4;
               case 28 -> 31;
               case 29 -> 36;
               case 30 -> 35;
               case 31 -> 30;
               case 32 -> 10;
               case 33 -> 42;
               case 34 -> 18;
               case 35 -> 14;
               case 36 -> 12;
               case 37 -> 57;
               case 38 -> 0;
               case 39 -> 61;
               case 40 -> 50;
               case 41 -> 20;
               case 42 -> 27;
               case 43 -> 44;
               case 44 -> 22;
               case 45 -> 58;
               case 46 -> 54;
               case 47 -> 47;
               case 48 -> 60;
               case 49 -> 49;
               case 50 -> 41;
               case 51 -> 39;
               case 52 -> 51;
               case 53 -> 1;
               case 54 -> 16;
               case 55 -> 23;
               case 56 -> 48;
               case 57 -> 25;
               case 58 -> 21;
               case 59 -> 38;
               case 60 -> 19;
               case 61 -> 9;
               case 62 -> 52;
               default -> 53;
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
      a[0] = "\u00105\u0004 !f\u001e<C(&}S=\u000ei\"d,?D\u001f>>>?\u0018/\npL;E\u0015\u007fB>\u001bE\u001b{@\u0015\u001fL.\u0012F)#\u001e*'h\raY{\u000e|4gLy+8-5P\u000f+d\f\u0013\u00129\u000b^-\u0017\u0013\u0003%e\u0005\u001aP\u0006zN\u0007\u0013zx\u000b0\b\u0016E=%x8\u0016@y!G:\"N\u0006y-\u0010t\u000e7=p\u001a\u0015r~\u001ap:$\u0019\u001b$x*c\u0012# d\nh~\u000e?h\fah(!F\u0004\u001ck~\"?%\u0011H;\u0010@\u00125i~\u0006;%h]\u0018pe\u00196s>xcK:]*z]\u0017\"K~\u0004Q\u0018g]\u0018\u0012E8\u0015K79zK>i}\u00101*ilu";
      a[1] = "ph\u00121!/BK\u001c8f'EPQ9+fAI.;a\u0010]\u0013<;= i]N?`\u001a\u001co<\u001f`\u0014\u0018m\u0017\u001bi!qk+';%DE\u000fe|tmQ6civH\u0015/1u\u0000HI\u000e\u001776hs/\u00136\fFH\u0007\u001eu\t\u0019c\u0005\u0017_wh\u001d\n\u0012`2FU:\u0012evBj8&k\t\u001a\u0000\u0012p+8^]\u0018\u0011Wqy]8 <\u0014GU(g7,CI\bl[\u0001\\E\u000eeM'Bk\u0006\u0018NqA\u0012'\u0015m4sm\u00101Lqe\u0016'lx\u0017\u0013H\u001b2V1\u001bNI>x%\u0019p\u0015&nqg|\u001acx\u0017qh:\u0011n8ZWI:Lrs\u001c(mIz\u0010";
      a[2] = "\u0016I\b4mz\u001dF\u0019{\u0006x\tE";
      a[3] = "nI&9l\u0005eF7v\u0001\u0005e[#";
      a[4] = "\\1ox-hW>~7PpD9w~";
      a[5] = "\u001aoz\u001cPi\u0011`kS1g\u001ako\t";
      a[6] = "YN\u0006=H-\u001a]L?-2\tS\u000b=j\"`\r\u0012,J,\u0012\u000e\f\"RL[\t\u00150\u001c,P\r\b?-u\u0019G\u001b5L6\n\r\u0019P";
      a[7] = "j\u0018/Cj70\u0005..3~-\u0018sw14[\u0004)e1hk0g\u001755QEUe\u00155_AWN\u0011<j(Qr-nn\u001d\u007fVo)?4koi<=\u0011/v; K\u0011sW\u001db}1Iv\u0019cG\u001fr^\u0014 B@Y\\\u001d\n<1'S\u00185y\u001foc\u00180=\u001bPa,>BC\u0016T..n\u0007+M?3\u0001";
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
               var10 = b(404212827570441L);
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
               var21 = b(404212827570441L);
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
               var21 = b(404212827570441L);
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
         if (var6 != 198 && var6 != 214 && var6 != 'l' && var6 != 'H') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 210) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'y') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 198) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 214) {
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
            "me/mioclient/m$$jmQonRv7Co2bBy1koX7KCKoV3IhOfcZOTs4goap1s6FuI7f4c1PezBcmqC8tCWPG9NmlxJzK2GzCP5C9uFopmqEFj4iNGrdK1$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$tasK3VOsMFV1WlgwtoH414FbWF50InvBu3m8uzSLCnDUDkEgAzt6ekvoJhFNIELZisjL0X9g2I3Nt2qhcjvJ8mWTMGGLDb2kZ(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-46, 60, -108, -66, 96, 12, -82, -75, -119, 73, 127};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
