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
import me.mioclient.m..ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public enum m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV
   implements ai2OPmCv1Ik4Bf9MmMIhWdABomxdU9F78feCd0tTx0o2LclrgFD4fPbSdLMlzTFtzsZYcmSUSC7Yf9GKFuBGWqaoZ9eM43gC5 {
   m$$oWbFrOVjfiiouNvv5E3Tct1Ui0norXEv3zdbUGaoOZ5sytVVrudCj2sEOVtJi3i9wQByqo9FEZBifEpt9rBOnHb26UnL5q3h4,
   m$$TCw9nxKHCk8TPD13S7yCxuuthA9ouyhtBi6l7WvsYJ2C8LYBVbfpPTAmeoHG8sNnjPaw0G9v9QZL6uYvOb8E31nEgx4QNSGuO,
   m$$09nEfuCL2HjKyPsn9a1QF26kXnbotQxwFhsQbetYyfxhlKkEBzATqwTyRIc1h7fjxoooaw5QmCQkVP5mKatvgOkiFZY7wQ7Rs;

   public final String m$$RL2lWgH5nTAMxbUpdoj09mVJRuPmnIguiCcYqRTTHlpI4yLlkAcjvfZBmTqT2kc4KEnlD4yARv4w5OZ1R143K0Oaxd3lEzsdv;
   public static final Object[] a = new Object[8];
   public static final String[] b = new String[8];

   public String getName() {
      return this.m$$RL2lWgH5nTAMxbUpdoj09mVJRuPmnIguiCcYqRTTHlpI4yLlkAcjvfZBmTqT2kc4KEnlD4yARv4w5OZ1R143K0Oaxd3lEzsdv;
   }

   public m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV(String var3) {
      this.m$$RL2lWgH5nTAMxbUpdoj09mVJRuPmnIguiCcYqRTTHlpI4yLlkAcjvfZBmTqT2kc4KEnlD4yARv4w5OZ1R143K0Oaxd3lEzsdv = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[6];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$rJIeyK8Lg7dG6yM09gxMAwoRKYQUPSULxnJjaNxJAgDYRNhUurLPvKDq5k4SfSUhskKqxnm7036xhpTVzs50o3Xqxn0j8s4mB<"wGQbPPav4JALIIEkqoFt",1930081933>())
         .length();
      char var2 = 6;
      int var8 = -1;

      label53:
      while (true) {
         byte var10000 = 4;
         String var10001 = var3.substring(++var8, var8 + var2);
         byte var10002 = -1;

         while (true) {
            label48: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               byte var32;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label48;
                  }

                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var36[var10006] = (char)(var36[var10006] ^ var32 ^ switch (var6 % 7) {
                     case 0 -> 100;
                     case 1 -> 63;
                     case 2 -> 18;
                     case 3 -> 93;
                     case 4 -> 47;
                     case 5 -> 109;
                     default -> 53;
                  });
                  var6++;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var32 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var32 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var29 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var0[var4++] = var29;
                  if ((var8 += var2) >= var5) {
                     m$$oWbFrOVjfiiouNvv5E3Tct1Ui0norXEv3zdbUGaoOZ5sytVVrudCj2sEOVtJi3i9wQByqo9FEZBifEpt9rBOnHb26UnL5q3h4 = new m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV(
                        var0[1]
                     );
                     m$$TCw9nxKHCk8TPD13S7yCxuuthA9ouyhtBi6l7WvsYJ2C8LYBVbfpPTAmeoHG8sNnjPaw0G9v9QZL6uYvOb8E31nEgx4QNSGuO = new m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV(
                        var0[5]
                     );
                     m$$09nEfuCL2HjKyPsn9a1QF26kXnbotQxwFhsQbetYyfxhlKkEBzATqwTyRIc1h7fjxoooaw5QmCQkVP5mKatvgOkiFZY7wQ7Rs = new m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV(
                        var0[3]
                     );
                     return;
                  }

                  var2 = var3.charAt(var8);
                  break;
               default:
                  var0[var4++] = var29;
                  if ((var8 += var2) < var5) {
                     var2 = var3.charAt(var8);
                     continue label53;
                  }

                  var5 = (var3 = (String).m$$rJIeyK8Lg7dG6yM09gxMAwoRKYQUPSULxnJjaNxJAgDYRNhUurLPvKDq5k4SfSUhskKqxnm7036xhpTVzs50o3Xqxn0j8s4mB<"0cp74fAciZkY6F3JpLF7",734103660>())
                     .length();
                  var2 = 6;
                  var8 = -1;
            }

            var10000 = 101;
            var10001 = var3.substring(++var8, var8 + var2);
            var10002 = 0;
         }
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
               var10 = b(381604538750413L);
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
               var21 = b(381604538750413L);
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
               var21 = b(381604538750413L);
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
            "me/mioclient/m$$8oeoME1OnNSHVI8PORSW7elNnqacvyjDSPmgDurjLRgM7teMCVVAPOY4ukpufY9BJoFQn5JLFfhQfmKve30qUqPXimWpODLvV"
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
         if (var6 != 198 && var6 != 228 && var6 != 'T' && var6 != 'w') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 205) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 218) {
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
            } else if (var6 == 228) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'T') {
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
               case 0 -> 40;
               case 1 -> 16;
               case 2 -> 3;
               case 3 -> 12;
               case 4 -> 29;
               case 5 -> 21;
               case 6 -> 49;
               case 7 -> 62;
               case 8 -> 52;
               case 9 -> 8;
               case 10 -> 18;
               case 11 -> 23;
               case 12 -> 38;
               case 13 -> 25;
               case 14 -> 20;
               case 15 -> 45;
               case 16 -> 27;
               case 17 -> 56;
               case 18 -> 13;
               case 19 -> 28;
               case 20 -> 59;
               case 21 -> 7;
               case 22 -> 46;
               case 23 -> 42;
               case 24 -> 5;
               case 25 -> 2;
               case 26 -> 60;
               case 27 -> 53;
               case 28 -> 58;
               case 29 -> 37;
               case 30 -> 39;
               case 31 -> 22;
               case 32 -> 10;
               case 33 -> 41;
               case 34 -> 30;
               case 35 -> 51;
               case 36 -> 32;
               case 37 -> 33;
               case 38 -> 0;
               case 39 -> 24;
               case 40 -> 34;
               case 41 -> 26;
               case 42 -> 36;
               case 43 -> 6;
               case 44 -> 50;
               case 45 -> 19;
               case 46 -> 14;
               case 47 -> 1;
               case 48 -> 15;
               case 49 -> 63;
               case 50 -> 44;
               case 51 -> 9;
               case 52 -> 55;
               case 53 -> 31;
               case 54 -> 61;
               case 55 -> 35;
               case 56 -> 57;
               case 57 -> 47;
               case 58 -> 4;
               case 59 -> 17;
               case 60 -> 48;
               case 61 -> 11;
               case 62 -> 43;
               default -> 54;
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
      a[0] = "kVY\u0001fre_\u001e\tai(^SH7rc\\:)>Rh}$$YT>c8>\\J1V\u001b\"algP\u0001\u0015eYUc\u001a\u000bKhtY;>hP1G\u0012!LKPr'#V)sX\u0007\u0019iD?q=\u0003ILh\u0006= I{nb\u0011\u0001Dkc\u0000G\u001dZlVk\u001e\u0001XmIw;\u001aY";
      a[1] = "h,\u0004@54Z\u000f\nIr<]\u0014GH?}\u000b\u000f\fJV\u001c\u0002/\u0007kH\u0011e)QuT\u000b`7^@w\u0017]\u0011\bFm Y$:uv>w\u0015\u001bOW\u000bT-^Q~\u0014p6?dK\u0016jT\u001cNk,U9PgQ6u1\u0007\u0010Q\u0015u\u0006\u0001t}4x\u0016\f\u0016+(f\u00119}r4d\u0010&aW/e[";
      a[2] = "OS{=t\\D\\jr\u001f^P_";
      a[3] = "\"w\u0011\u001e50)x\u0000QX0)e\u0014";
      a[4] = "W\b\u0002\u007fSy\\\u0007\u00130.aO\u0000\u001ay";
      a[5] = "^\u0004_[SsU\u000bN\u00142}^\u0000JN";
      a[6] = "+\u0000E\u0003S\u000f{\u000fM\u0005:\u001c{\u0001Z\f}\f\u0012_AY\n\u001d.\u0017A\u000eAb)\u000f@\u001d^Sy\u0018K^:[w\u0007E\bW\u000bx\u000fCa";
      a[7] = "p<HfA,cdC\u000fBx1Hl}\u001f,$EhR\u0018\u0015}_BtM\u001boM\u001eqX\b\"Y``Ae|cKa\u001b\u000bZzwv\u00193f~gEe\u0017FZ\u0018WY\u0016&X{R{\u0011o|Iqh\u0016`DlHX\u001eqm~ufh%X]Am\u001fDFFCj\u0006~O`BF\u0006-i'rC9\u007fa\u001bcIe\u001d";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public boolean m$$2vJn3X8s6DtVZ8aorVBXuwNDNcKjTJI9kSYsvZr0BuL7xOkRpPCU5y7NOeVZbKW9QjFPeKeKlf0CBzJK75hJfF0HiY0YOQDLC() {
      try {
         if (this != m$$oWbFrOVjfiiouNvv5E3Tct1Ui0norXEv3zdbUGaoOZ5sytVVrudCj2sEOVtJi3i9wQByqo9FEZBifEpt9rBOnHb26UnL5q3h4) {
            return true;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return false;
   }

   public static String m$$rJIeyK8Lg7dG6yM09gxMAwoRKYQUPSULxnJjaNxJAgDYRNhUurLPvKDq5k4SfSUhskKqxnm7036xhpTVzs50o3Xqxn0j8s4mB(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-57, 53, 60, -89, 9, 72, -52, -23, 86, -32, 82, 49, -35, 115, 40};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
