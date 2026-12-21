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
import me.mioclient.m..GV15UTw3kLR82oGsw8ilqJtqU0uksvKxjy2ODAb5LdqeTy7Zjx5GibtnFYsv7NGRRKVFwnGcNFD9tFMvcaMtT6ADY4sJHJppo;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.math.Vec3d;

public enum m$$D7GXZ3VfDo5J113U7moH2nqXAzfHuz2YwWW6YMhQDtOAYAmDSSq8gqxVBaozVLZG5HfRnJUn0m1ujQXUvPqu4epIHBIatWWqL {
   m$$RWU5YtQDuocXQmCrcA17F0qhIrSWbolWL1ICIsIrAJPrRLueDTKtI9Yy9qhnQDRLPj98wT6tQvpna97PdthD7tPIaALSx8PBE,
   m$$16PQxv0iW3qRPeCjoRwFwWOGjogYNUpGPCongZsVdnpc5Nl4nk3etMJHS4no9NYpy5b0wJJMvuXjtuiwkM0nWGdGst4o8aAC0;

   public GV15UTw3kLR82oGsw8ilqJtqU0uksvKxjy2ODAb5LdqeTy7Zjx5GibtnFYsv7NGRRKVFwnGcNFD9tFMvcaMtT6ADY4sJHJppo m$$jZvU37V9jufSruc8pOXx5ABLXEjCQxr9VbZbI20lc2dcaWthPsvBkVyaLTqxK02UhDvjvZhwY7NZF1E43C12HKuMQ9GRrDOcO;
   public Vec3d m$$NrYL8JLmkbdRQvBm0N2zNNLW5fC9e7Cc0pbi2NKSDQB269nACaEuIGq6FuOcbnQJxX02JUZoP5vaHMpA5Jqqw3yW7temcgRij;
   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   public static String m$$y5r7rv8Ti5Qc0Eh5W0zfvE7dIZbRQeZ4VzWzpSSXoOzxGWviD6BOC8k5kdmVVVNMZxJ5kdA9FGDzU6rnTPQug5BrI027yBl6k(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{122, 39, -25, -84, 88, 29, 85, 24, 53, -39, -56, 116, -115};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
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
      int var5 = (var3 = (String).m$$y5r7rv8Ti5Qc0Eh5W0zfvE7dIZbRQeZ4VzWzpSSXoOzxGWviD6BOC8k5kdmVVVNMZxJ5kdA9FGDzU6rnTPQug5BrI027yBl6k<"z7jDXBgRzM2h7yTIrfS2",1026859868>())
         .length();
      char var2 = 4;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 2;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 2;
               var10006 = var6;
            } else {
               var13 = 2;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 2;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 104;
                  case 1 -> 15;
                  case 2 -> 13;
                  case 3 -> 5;
                  case 4 -> 54;
                  case 5 -> 31;
                  default -> 55;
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
            m$$RWU5YtQDuocXQmCrcA17F0qhIrSWbolWL1ICIsIrAJPrRLueDTKtI9Yy9qhnQDRLPj98wT6tQvpna97PdthD7tPIaALSx8PBE = new m$$D7GXZ3VfDo5J113U7moH2nqXAzfHuz2YwWW6YMhQDtOAYAmDSSq8gqxVBaozVLZG5HfRnJUn0m1ujQXUvPqu4epIHBIatWWqL(
               
            );
            m$$16PQxv0iW3qRPeCjoRwFwWOGjogYNUpGPCongZsVdnpc5Nl4nk3etMJHS4no9NYpy5b0wJJMvuXjtuiwkM0nWGdGst4o8aAC0 = new m$$D7GXZ3VfDo5J113U7moH2nqXAzfHuz2YwWW6YMhQDtOAYAmDSSq8gqxVBaozVLZG5HfRnJUn0m1ujQXUvPqu4epIHBIatWWqL(
               
            );
            return;
         }

         var2 = var3.charAt(var1);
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
               var10 = b(361669309251750L);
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
               var21 = b(361669309251750L);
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
               var21 = b(361669309251750L);
            }
         }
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
            "me/mioclient/m$$D7GXZ3VfDo5J113U7moH2nqXAzfHuz2YwWW6YMhQDtOAYAmDSSq8gqxVBaozVLZG5HfRnJUn0m1ujQXUvPqu4epIHBIatWWqL"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'y' && var6 != 'l' && var6 != 'q' && var6 != 165) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 193) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'e') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'y') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'l') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'q') {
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
               case 0 -> 59;
               case 1 -> 43;
               case 2 -> 21;
               case 3 -> 44;
               case 4 -> 0;
               case 5 -> 37;
               case 6 -> 18;
               case 7 -> 47;
               case 8 -> 51;
               case 9 -> 41;
               case 10 -> 36;
               case 11 -> 13;
               case 12 -> 50;
               case 13 -> 45;
               case 14 -> 61;
               case 15 -> 10;
               case 16 -> 11;
               case 17 -> 58;
               case 18 -> 46;
               case 19 -> 2;
               case 20 -> 31;
               case 21 -> 27;
               case 22 -> 9;
               case 23 -> 6;
               case 24 -> 8;
               case 25 -> 55;
               case 26 -> 48;
               case 27 -> 62;
               case 28 -> 19;
               case 29 -> 30;
               case 30 -> 57;
               case 31 -> 35;
               case 32 -> 5;
               case 33 -> 49;
               case 34 -> 53;
               case 35 -> 15;
               case 36 -> 3;
               case 37 -> 20;
               case 38 -> 34;
               case 39 -> 60;
               case 40 -> 52;
               case 41 -> 54;
               case 42 -> 16;
               case 43 -> 4;
               case 44 -> 38;
               case 45 -> 42;
               case 46 -> 63;
               case 47 -> 22;
               case 48 -> 40;
               case 49 -> 7;
               case 50 -> 14;
               case 51 -> 33;
               case 52 -> 17;
               case 53 -> 26;
               case 54 -> 56;
               case 55 -> 29;
               case 56 -> 24;
               case 57 -> 32;
               case 58 -> 23;
               case 59 -> 39;
               case 60 -> 25;
               case 61 -> 12;
               case 62 -> 28;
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

            b[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      a[0] = ";\u0019/en\b5\u0010hmi\u0013x\u0011%,CP\u0011$[;Q\u0001\u0012\u00134B6Ve)6eh/d\u0012pPF\u001d04tr5>!+V>^*>-E|H&\u000f=lLT4'Dfy\u007f1\u0014\u001dnrQ+\f;4@a586Tf7\ng\tkY_2 ,p}3\u0002&5IJN\u0006\"+VyK";
      a[1] = "e,?pV\u000fW\u000f1y\u0011\u0007P\u0014|x\\FzW\u0015M\"Qh\u0006\u0016zM(\u000fQa@O\u000fQ(`{\t:\u007f\u001a4]\r\u0018\f9%B/Tg-:D<\u0016q!\u000bT\u0015&m3#-\u001f\u0013F6\u0010t\u0017\u0018h,\bRM*X2<_-\f\u000e\rc`\u00123f5$E\t\u0017\n\u0005\"\\0 w\u0001&B/\u0013r[";
      a[2] = "<w\u001c\rQS7x\rB:Q#{";
      a[3] = "t3\u00029>[\u007f<\u0013vS[\u007f!\u0007";
      a[4] = "\u001d[\f]?$\u0016T\u001d\u0012B<\u0005S\u0014[";
      a[5] = "\u0005,\u0011B}\u0014\u000e#\u0000\r\u001c\u001a\u0005(\u0004W";
      a[6] = "_\u0010~qUz\u0017\u0018xt9u\u000f\rc\u007f~efS|(@qWX~)X\u000b\\\u0015d#W;\u0003\u0002bl92\u001f\t}~Hz\u0017\u000fx\u0012";
      a[7] = "y^\u00058\u0019/yV\u0000T\u0002~>g\\k\u0015\u0014Xgg\u001f!#sfgd\u001el^h\u0005\r7\u0013hUw\u0013\fjxJP\u0004\u0016lMe\u000e\f&\u001b]PRh\u0017\u000enz\u0005\u0005\u001c4njq\u001d$.YWD\u0006\u001e\u0002/U\u0004\u001a\u0000om]g\u0011\r\rp\u0001D\u000e#1|ZC)7\b@^f\u001f*\rS[>.\u0016)hXOk\t=\u0012";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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

   public m$$D7GXZ3VfDo5J113U7moH2nqXAzfHuz2YwWW6YMhQDtOAYAmDSSq8gqxVBaozVLZG5HfRnJUn0m1ujQXUvPqu4epIHBIatWWqL m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      GV15UTw3kLR82oGsw8ilqJtqU0uksvKxjy2ODAb5LdqeTy7Zjx5GibtnFYsv7NGRRKVFwnGcNFD9tFMvcaMtT6ADY4sJHJppo var1, Vec3d var2
   ) {
      this.m$$jZvU37V9jufSruc8pOXx5ABLXEjCQxr9VbZbI20lc2dcaWthPsvBkVyaLTqxK02UhDvjvZhwY7NZF1E43C12HKuMQ9GRrDOcO = var1;
      this.m$$NrYL8JLmkbdRQvBm0N2zNNLW5fC9e7Cc0pbi2NKSDQB269nACaEuIGq6FuOcbnQJxX02JUZoP5vaHMpA5Jqqw3yW7temcgRij = var2;
      return this;
   }
}
