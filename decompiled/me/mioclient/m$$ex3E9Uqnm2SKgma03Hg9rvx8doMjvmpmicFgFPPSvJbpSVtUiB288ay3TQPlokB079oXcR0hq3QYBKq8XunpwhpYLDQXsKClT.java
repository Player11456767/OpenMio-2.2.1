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

public enum m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT {
   m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc,
   m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg,
   m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb;

   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   public static String m$$f1KxWM3mqvOtKrOTjNbHxrGXd1gx9tbH75D6OjyhRYNH6wp2DbYvrq6nSGMVrynuyNhHkBpBojQUxloJc7V96jCKtlWPXZE2V(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-123, -101, -70, 57, -117, 69, 84, 95, -86, -65, -20, -99};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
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
      String[] var0 = new String[3];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$f1KxWM3mqvOtKrOTjNbHxrGXd1gx9tbH75D6OjyhRYNH6wp2DbYvrq6nSGMVrynuyNhHkBpBojQUxloJc7V96jCKtlWPXZE2V<"thUotlxsvkm2XO0aKBWc",487291644>())
         .length();
      char var2 = 6;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 59;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 59;
               var10006 = var6;
            } else {
               var13 = 59;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 59;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 9;
                  case 1 -> 115;
                  case 2 -> 20;
                  case 3 -> 51;
                  case 4 -> 97;
                  case 5 -> 20;
                  default -> 50;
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
            m$$6gQwwze7Fttlohj07qcoQXVxKQ3zORbXbn97wG0lC89S6ezBg17yN4GJH5PxAmS1WLY20VEOdlhbM9av6C2wJDL40qIZ49vtc = new m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT(
               
            );
            m$$tgtpCmVudlv27AUHPdK839UUTLgK7v2ZyXT62EDg8XsO5pk6T7QGgZYzybZFGAYWNcegC6YwGJ1olhxieknmnSyFgYXZZFBzg = new m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT(
               
            );
            m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb = new m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT(
               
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
               var10 = b(367159372499033L);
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
               var21 = b(367159372499033L);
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
               var21 = b(367159372499033L);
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
         if (var6 != 165 && var6 != 'p' && var6 != 'L' && var6 != 221) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'f') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'q') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 165) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'p') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'L') {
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
            "me/mioclient/m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
               case 0 -> 38;
               case 1 -> 34;
               case 2 -> 46;
               case 3 -> 32;
               case 4 -> 57;
               case 5 -> 25;
               case 6 -> 11;
               case 7 -> 33;
               case 8 -> 31;
               case 9 -> 58;
               case 10 -> 37;
               case 11 -> 8;
               case 12 -> 7;
               case 13 -> 13;
               case 14 -> 12;
               case 15 -> 15;
               case 16 -> 5;
               case 17 -> 54;
               case 18 -> 4;
               case 19 -> 0;
               case 20 -> 52;
               case 21 -> 41;
               case 22 -> 43;
               case 23 -> 23;
               case 24 -> 63;
               case 25 -> 51;
               case 26 -> 48;
               case 27 -> 20;
               case 28 -> 3;
               case 29 -> 18;
               case 30 -> 36;
               case 31 -> 40;
               case 32 -> 6;
               case 33 -> 45;
               case 34 -> 19;
               case 35 -> 1;
               case 36 -> 35;
               case 37 -> 53;
               case 38 -> 27;
               case 39 -> 49;
               case 40 -> 59;
               case 41 -> 28;
               case 42 -> 2;
               case 43 -> 60;
               case 44 -> 44;
               case 45 -> 47;
               case 46 -> 30;
               case 47 -> 50;
               case 48 -> 56;
               case 49 -> 24;
               case 50 -> 26;
               case 51 -> 10;
               case 52 -> 29;
               case 53 -> 9;
               case 54 -> 55;
               case 55 -> 14;
               case 56 -> 16;
               case 57 -> 22;
               case 58 -> 39;
               case 59 -> 42;
               case 60 -> 21;
               case 61 -> 61;
               case 62 -> 17;
               default -> 62;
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

   public static void a() {
      a[0] = "|O\u001f1*8rFX9-#?G\u0015x&/\"o\b\t29|\u0018b\u0017$:p\u001a\u0002\u0014$nc\\Id'8\\@G13:xIw;\u0005\u0007AyG\u0016!'B|E\t*\u0015#\u0012\t=:dE{a0,<S\u001a\u0006e,\u000frx\u000142d@ss\u00172oI__,4?as}\u0018\u0012\u000fbar0\u0017";
      a[1] = "\u0010~wi1l\"]y`vd%F4a;%.J)I&T:\\w>LJ,_{<,I,\u000bhzg9/]Wfil;_soYf\rbJ_iK)BIZkT\"p(4'`2\u0001N]Om$YX<(8$jy^/i:\u0001KU]J:\nByqq<ZjUSE\u001ajiG\\m\u001f\t";
      a[2] = "?(j`\r>4'{/f< $";
      a[3] = "u\fs\u00068\u0007~\u0003bIU\u0007~\u001ev";
      a[4] = "sd\u0018\u0007]Bxk\tH Zkl\u0000\u0001";
      a[5] = "W>i\u0004>5\\1xK_;W:|\u0011";
      a[6] = "e\u000f/-\u0001\u001fc\u0013v~|\u00015\t7q;\u0011\\W$b\f\u00199Q7 \u0016\u007fg\u0000scA\u0010`\u000f+&|F>\b{a\u001c@\"Q(\u001c";
      a[7] = "g!nV#,sgfi6~'TF\t\u001c\tsAk7\f\u001bgUEU\u0013\u00102[H\u0011hly{lR-\u0000Mbd(1\nk\"j\u0015.jZ&v\u0006\u0015\u0010:CJ\u0017k(H&F2!\"igA\u001b\u001f\u0016Fv8\u0018\u000e\u0018SJN\f7\u0014lpG\u0011\u0013m5Aj(\n\u0019Z}Y7\u000e2{y\u0007\u00141?bbd\fck\u000b";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }
}
