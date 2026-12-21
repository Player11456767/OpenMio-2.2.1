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
import java.util.List;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU.1;
import me.mioclient.m..DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU.2;
import me.mioclient.m..DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU.3;

public enum m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU {
   m$$kergExhnNSd3krNItbrWSQPjjSp4SBFVuUGQukSjnU4wP52pGeW8bvhDozGe08i7qxrA72vnRX7cmzM5IBdkcpU1gBIHo6S80,
   m$$AC6jt1zGkuklsUAc0UOFBURYM8iu8J3pkzHnaRIijWlOOFelhGGSWmACpekrxfR7JjCz0X4Rhyb4JHLe1lQc2jWIQrQMMdqMC,
   m$$XGPkO4LKg0mVhaXszis4jSXpWJPtFNY26r4SpO5ceHrLxEXAbZUQFuHriXqgPKdQih4398RT5UXVTr6DnXB5PtTK5SYqSXMxt;

   public final String m$$TJg3LLVGNGyTAjiu0hMl34SRuvZCTdP2xOEAmbqQmOramcp51ASKdGjeuFIj9BcjjYTtFDavAgfgqNIKLYwiww685bZtP6i69;
   public static final Object[] c = new Object[11];
   public static final String[] d = new String[11];

   public m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU(String var3) {
      this.m$$TJg3LLVGNGyTAjiu0hMl34SRuvZCTdP2xOEAmbqQmOramcp51ASKdGjeuFIj9BcjjYTtFDavAgfgqNIKLYwiww685bZtP6i69 = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var0 = new String[6];
      int var4 = 0;
      String var3;
      int var5 = (var3 = (String).m$$NuNWFcIBgeripQ6fqb77FXHzkMvGb5eGrX3SH7TxmbVCQeOZSRNBLsMAkafPPlITjsqxP9nqsEvDxsGcMdBIhcDhFe8hOIHbl<"iAtt22UR8OsmSCzjKQAT",1906753844>())
         .length();
      char var2 = 6;
      int var8 = -1;

      label53:
      while (true) {
         byte var10000 = 59;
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
                     case 0 -> 125;
                     case 1 -> 87;
                     case 2 -> 79;
                     case 3 -> 89;
                     case 4 -> 96;
                     case 5 -> 109;
                     default -> 8;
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
                     m$$kergExhnNSd3krNItbrWSQPjjSp4SBFVuUGQukSjnU4wP52pGeW8bvhDozGe08i7qxrA72vnRX7cmzM5IBdkcpU1gBIHo6S80 = new 1(var0[3], 0, var0[0]);
                     m$$AC6jt1zGkuklsUAc0UOFBURYM8iu8J3pkzHnaRIijWlOOFelhGGSWmACpekrxfR7JjCz0X4Rhyb4JHLe1lQc2jWIQrQMMdqMC = new 2(var0[2], 1, var0[1]);
                     m$$XGPkO4LKg0mVhaXszis4jSXpWJPtFNY26r4SpO5ceHrLxEXAbZUQFuHriXqgPKdQih4398RT5UXVTr6DnXB5PtTK5SYqSXMxt = new 3(var0[5], 2, var0[4]);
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

                  var5 = (var3 = (String).m$$NuNWFcIBgeripQ6fqb77FXHzkMvGb5eGrX3SH7TxmbVCQeOZSRNBLsMAkafPPlITjsqxP9nqsEvDxsGcMdBIhcDhFe8hOIHbl<"S6LcdE3n1ZvM4TBfBx8C",487989130>())
                     .length();
                  var2 = 6;
                  var8 = -1;
            }

            var10000 = 2;
            var10001 = var3.substring(++var8, var8 + var2);
            var10002 = 0;
         }
      }
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = c[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(d[var2]);
            c[var2] = var3;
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
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = d[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               c[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     c[var2] = var11;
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
               var10 = b(536910431378079L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = d[var2];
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
               c[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(536910431378079L);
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
                     c[var2] = var17;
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
               var21 = b(536910431378079L);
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
            "me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU"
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 246 && var6 != 'j' && var6 != 248 && var6 != 'i') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 207) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 226) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 246) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'j') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 248) {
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
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = c[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 36;
               case 2 -> 52;
               case 3 -> 49;
               case 4 -> 20;
               case 5 -> 16;
               case 6 -> 12;
               case 7 -> 62;
               case 8 -> 14;
               case 9 -> 47;
               case 10 -> 63;
               case 11 -> 56;
               case 12 -> 7;
               case 13 -> 25;
               case 14 -> 17;
               case 15 -> 29;
               case 16 -> 44;
               case 17 -> 55;
               case 18 -> 2;
               case 19 -> 35;
               case 20 -> 8;
               case 21 -> 54;
               case 22 -> 58;
               case 23 -> 0;
               case 24 -> 41;
               case 25 -> 34;
               case 26 -> 26;
               case 27 -> 3;
               case 28 -> 46;
               case 29 -> 31;
               case 30 -> 23;
               case 31 -> 42;
               case 32 -> 53;
               case 33 -> 21;
               case 34 -> 11;
               case 35 -> 43;
               case 36 -> 22;
               case 37 -> 39;
               case 38 -> 10;
               case 39 -> 45;
               case 40 -> 61;
               case 41 -> 4;
               case 42 -> 50;
               case 43 -> 6;
               case 44 -> 24;
               case 45 -> 33;
               case 46 -> 28;
               case 47 -> 37;
               case 48 -> 57;
               case 49 -> 32;
               case 50 -> 5;
               case 51 -> 19;
               case 52 -> 27;
               case 53 -> 38;
               case 54 -> 15;
               case 55 -> 1;
               case 56 -> 60;
               case 57 -> 13;
               case 58 -> 59;
               case 59 -> 18;
               case 60 -> 40;
               case 61 -> 30;
               case 62 -> 51;
               default -> 48;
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

   public static void a() {
      c[0] = "w\u000f(O{Iy\u0006oG|R4\u0007\"\u0006VNb-`g$mY\tE[\"ti\u0006\\UyVw\u001fhwW\u001fV$Lzapk\u0018nk[Gm$0If\u001fI\u001bj@tGu\fJwzLP(pe#~@)7F*_P\u0001~jT\u0011S\u000bpR$VT9bi~A\"!4I\u007fC{2rPG";
      c[1] = "rO]AQ(@lSH\u0016 Gw\u001eI[amkHc\u0019\u0000\u001fHsG<<\u0019QCH%2Bs]Q\u0011\u0010l:|j5\u001dZUAV\u0017\f`bGjI.]:cU\u0013'Ob_B3\u0010Aizf\t\u0002\u0018[jgN!\u0011zzO\u0007\ro4yE\t5\u001fs~w\u001b\u000eEd\boM.DfQ|\u000b7|8";
      c[2] = "t\u000fqDMr\u007f\u0000`\u000b&pk\u0003";
      c[3] = "\u0004%Q1c\b\u000f*@~\u000e\b\u000f7T";
      c[4] = "cjS=\u001f}heBrbe{bK;";
      c[5] = "\u001b*XG'\u0016\u0005\"B\bJ\f\u001d'KE}\n\u001e%]";
      c[6] = "cP\rV\u0001]}X\u0017\u0019cAzE";
      c[7] = "%9\u0017\rT\b.6\u0006B5\u0006%=\u0002\u0018";
      c[8] = "M4C\n\u001d/L\u007f\u001bv\u0003\u007f]Ck\u0015\u001ab qP\u0016\u00024\u001aJF()b!pB7#0\u0015kB&]\u00138~o'7\u00107i\u00110'\f\u0012EX1\u001c\r*v\u0011\u0015Yl/jY;\r)\u0016lbOZ\u0017Je\u0019\n'j\bBQ\b8\u0017MlM\u000e\u0007,.KJ\u001d4\u0017\tvz?\u0019\u001a\u00120!O[8\u0016oX\u0006\u0017h\u0013\u000e";
      c[9] = "V\u0014SZ;\u0007\r\u0012\u0006\u0006\u0002C\u0006\rA[ESoS^DaWV\r\u0007\r{=TU^\u000fb\u0000\u0006\u0019\u0003T\u0002\u0004\u0012\u0006P\u000f8_\u0014S\f6";
      c[10] = "c3O\u000eXVfsD\u0005d\u0000=6A\u0018 \f#2=U\r\u001f2qAW\u000f\u0000\"N";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public String m$$EPkkXEysRLWIx3KimJ9pdmLR8lhNeDYlZA0xnS0jwd85lREHIsVN02e1tfO102BCpAD3Zb2P3s4zi1o5oPsXycIhuDVoILVM8() {
      return this.m$$TJg3LLVGNGyTAjiu0hMl34SRuvZCTdP2xOEAmbqQmOramcp51ASKdGjeuFIj9BcjjYTtFDavAgfgqNIKLYwiww685bZtP6i69;
   }

   public List m$$tYPCqVTEwMHSL5qKxLiYhldokGzlMNeiNGBEB1zIT52A6PRFVcAOnt31hzq5jJFpcXnfmstTgVcRfzXy3WjSOcGi4CsN2w8sJ() {
      return a<"â">(715632150264816L);
   }

   public static String m$$NuNWFcIBgeripQ6fqb77FXHzkMvGb5eGrX3SH7TxmbVCQeOZSRNBLsMAkafPPlITjsqxP9nqsEvDxsGcMdBIhcDhFe8hOIHbl(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{31, 97, 61, -28, 16, -28, -43, 29, 48, -54, -92, -74, -76, -71, 33, -82, -63, 122};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 18];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
