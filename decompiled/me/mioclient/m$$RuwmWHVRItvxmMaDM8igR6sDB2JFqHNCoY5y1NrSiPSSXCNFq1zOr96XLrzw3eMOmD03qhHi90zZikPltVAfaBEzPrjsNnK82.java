package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import me.mioclient.m..EC88VOgWty5GCvEYM4uVK3c9UWh6yeHDX1NryW28ug3vYdyGkw6k1mWs0dyuXLrJbND3md2MK1xH76Pq2bNvfsyKLfrDIr5eo;
import me.mioclient.m..k0TBsDUIfeEjZWwTncg1emow3nINlC0KWwKFnu6OleLBTn2WGyDWgsQIAmYI752voFvVo3aENtKYThWYDxIHqS3kTdbFeNjva;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.util.InvalidIdentifierException;
import org.slf4j.Logger;

public interface m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   Logger m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2;
   MinecraftClient m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge;
   Gson m$$VqDc0eTAgzOPC4IU6WwZsiqEa0qk7QNmclpi6XPMtzLLBOqLUU9iWXMcrWVjw6jLdGlqrsVBwx7XuPXLTWk6HGDHuk8aGSTUx;
   m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg;
   ExecutorService m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB;
   String[] a;
   String[] b;
   Object[] A = new Object[21];
   String[] B = new String[21];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      b();
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "±\u0005\u0090ù\u0017¿ï\u0084\u008a\\\u0086±r\u008aWÀDÍ\u0095qã4\u00adM«ld\u0003\u008c\u0094R";
      int var4 = "±\u0005\u0090ù\u0017¿ï\u0084\u008a\\\u0086±r\u008aWÀDÍ\u0095qã4\u00adM«ld\u0003\u008c\u0094R".length();
      char var1 = 27;
      int var0 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 23;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 23;
               var10006 = var6;
            } else {
               var13 = 23;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label38;
               }

               var10005 = var10003;
               var16 = 23;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 38;
                  case 1 -> 106;
                  case 2 -> 121;
                  case 3 -> 69;
                  case 4 -> 93;
                  case 5 -> 114;
                  default -> 116;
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
         var5[var3++] = var15;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[2];
            m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2 = b<"D">(a(-30695, -9397), 1016182142506647L);
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge = b<"D">(1476705136719752L);
            m$$VqDc0eTAgzOPC4IU6WwZsiqEa0qk7QNmclpi6XPMtzLLBOqLUU9iWXMcrWVjw6jLdGlqrsVBwx7XuPXLTWk6HGDHuk8aGSTUx = b<"ï">(
               b<"ï">(
                  b<"ï">(
                     new GsonBuilder(),
                     Item.class,
                     new EC88VOgWty5GCvEYM4uVK3c9UWh6yeHDX1NryW28ug3vYdyGkw6k1mWs0dyuXLrJbND3md2MK1xH76Pq2bNvfsyKLfrDIr5eo(),
                     1258087588219131L
                  ),
                  1366959685910320L
               ),
               1086506507047888L
            );
            m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg = new k0TBsDUIfeEjZWwTncg1emow3nINlC0KWwKFnu6OleLBTn2WGyDWgsQIAmYI752voFvVo3aENtKYThWYDxIHqS3kTdbFeNjva();
            m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB = b<"D">(1131834990670362L);
            return;
         }

         var1 = var2.charAt(var0);
      }
   }

   static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (B[var2] != null) {
         return var2;
      } else {
         Object var3 = A[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 25;
               case 2 -> 48;
               case 3 -> 47;
               case 4 -> 59;
               case 5 -> 8;
               case 6 -> 10;
               case 7 -> 28;
               case 8 -> 22;
               case 9 -> 13;
               case 10 -> 34;
               case 11 -> 27;
               case 12 -> 45;
               case 13 -> 20;
               case 14 -> 39;
               case 15 -> 16;
               case 16 -> 12;
               case 17 -> 53;
               case 18 -> 42;
               case 19 -> 51;
               case 20 -> 46;
               case 21 -> 55;
               case 22 -> 30;
               case 23 -> 50;
               case 24 -> 44;
               case 25 -> 63;
               case 26 -> 29;
               case 27 -> 56;
               case 28 -> 54;
               case 29 -> 52;
               case 30 -> 33;
               case 31 -> 0;
               case 32 -> 37;
               case 33 -> 18;
               case 34 -> 9;
               case 35 -> 5;
               case 36 -> 6;
               case 37 -> 3;
               case 38 -> 23;
               case 39 -> 19;
               case 40 -> 26;
               case 41 -> 17;
               case 42 -> 1;
               case 43 -> 31;
               case 44 -> 2;
               case 45 -> 60;
               case 46 -> 15;
               case 47 -> 32;
               case 48 -> 58;
               case 49 -> 38;
               case 50 -> 41;
               case 51 -> 43;
               case 52 -> 4;
               case 53 -> 62;
               case 54 -> 57;
               case 55 -> 21;
               case 56 -> 35;
               case 57 -> 49;
               case 58 -> 61;
               case 59 -> 36;
               case 60 -> 7;
               case 61 -> 40;
               case 62 -> 14;
               default -> 24;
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

            B[var2] = new String(var10);
            return var2;
         }
      }
   }

   static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 199 && var6 != 'F' && var6 != 238 && var6 != 'N') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 239) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'D') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 199) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'F') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 238) {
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

   static void b() {
      A[0] = "[1\u0010,D'Rw\u001d,{$S$\u0012pq*W7\u0018pN";
      A[1] = "N\u0016tNLZE\u0019e\u00011BV\u001elH";
      A[2] = ";Z\u001dBg\u00042\u001c\u0010BX\u00073O\u001f\u001e";
      A[3] = "\u0013Q\u001d\"Js\rY\u0007m\u0007i\u0017S\u001e1\u0016c\u0017DE\u0006\u001cc\u001aE\u001f,\u0016u";
      A[4] = "\u001bmj\t+n\u0005epFft\u001foi\u001aw~\u001fx2-}~\u0012yh\u0007wH\u0014~j\u0001f~";
      A[5] = ")y\u001flA_%q\u001e'\bW9y\u001claC%x07O\\.s\u0000";
      A[6] = "\u0017o\u001c\"ZW\u001c`\rm\u0006^\u001bb\u000f \u0000\u0015)w\u001a&";
      A[7] = ">)\u0002b>I5&\u0013-_G>-\u0017w";
      A[8] = " po\u0007>, px[2#:;xE26=J(\u0018c";
      A[9] = "M\u0002\u0017nz A\n\u0016%3(]\u0002\u0014nZ<A\u0003";
      A[10] = "^\u00064r8OU\t%=UOU\u00141";
      A[11] = boolean.class;
      B[11] = "java/lang/Boolean";
      A[12] = "V~=m\u0006\u001d]q,\"k\u001d]l8@G\u0010Xz9";
      A[13] = "\"\u000f_Ks\u001c,\b\u001cO\u0012\u0017z\u0017#@w\u0014\u001dTZ\u0016n\u0003m\u001f\tSsy-RYGxDeU\u001dV\u0012Iy\u000fU\u0015t@`\u0010\u0017)-\u001b'\u000f\u0004L#\u001cd\u000be";
      A[14] = "G1B\u0019b<C(L{}a\u0007\u001eE\u0014}a\u0001Z\u001bD-p\u0001*P\u0017hm{cX\u0003~q\u0007!\u001c\u0004c\f";
      A[15] = "CD\u00184!\u000e\u0013B\u00101\u001aX\u0002N\u001fww3F_\u0007e+\u000eBA\u00150\u001a";
      A[16] = "!w<J1l{0jDCov3\u0018F(iv \u000fO9dr \u000bH$m\u001bv/F){}v>D&\t";
      A[17] = "U\u001b{=Co\u0005\u001ds8x(\u0003\u0013ty\u0004?\u0014 dz\u0015\u001b\u0002\u0015m~\u0015(n@%\u007f\u0003cR\u0006r}DRS\u0013x?\u0017-Q\rkbxi\t\u0012*9E9\u000f\u001a/\u0002";
      A[18] = "\u0005W@4g7\u000bP\u00030\u0006=WI12o)Aq\u001d?j?@5J2db\u0006SC+{ :";
      A[19] = "\u001dG}pvBMAuuM\u0004K\\K5 \u0003ZQK5,\u0019ZAu MDAN,tp\u0014GF)O";
      A[20] = "d+ \u0013'\u0011g&y\bW\u00154'p\r;'`f-SWM)ki\u001a6N$2rj";
   }

   static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static InvalidIdentifierException c(InvalidIdentifierException var0) {
      return var0;
   }

   static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = A[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = B[var2];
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
               A[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(554046545648717L);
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
                     A[var2] = var17;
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
               var21 = f(554046545648717L);
            }
         }
      }
   }

   static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = A[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(B[var2]);
            A[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field d(Class var0, String var1, Class var2) {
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

   static String a(int var0, int var1) {
      int var2 = (var0 ^ -30696) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 222;
            case 1 -> 31;
            case 2 -> 12;
            case 3 -> 0;
            case 4 -> 94;
            case 5 -> 109;
            case 6 -> 106;
            case 7 -> 169;
            case 8 -> 214;
            case 9 -> 184;
            case 10 -> 73;
            case 11 -> 136;
            case 12 -> 89;
            case 13 -> 207;
            case 14 -> 74;
            case 15 -> 132;
            case 16 -> 161;
            case 17 -> 62;
            case 18 -> 205;
            case 19 -> 61;
            case 20 -> 13;
            case 21 -> 56;
            case 22 -> 148;
            case 23 -> 173;
            case 24 -> 232;
            case 25 -> 143;
            case 26 -> 201;
            case 27 -> 155;
            case 28 -> 228;
            case 29 -> 227;
            case 30 -> 7;
            case 31 -> 137;
            case 32 -> 176;
            case 33 -> 21;
            case 34 -> 237;
            case 35 -> 171;
            case 36 -> 48;
            case 37 -> 220;
            case 38 -> 17;
            case 39 -> 141;
            case 40 -> 33;
            case 41 -> 236;
            case 42 -> 247;
            case 43 -> 105;
            case 44 -> 147;
            case 45 -> 110;
            case 46 -> 76;
            case 47 -> 134;
            case 48 -> 24;
            case 49 -> 144;
            case 50 -> 9;
            case 51 -> 8;
            case 52 -> 59;
            case 53 -> 251;
            case 54 -> 6;
            case 55 -> 217;
            case 56 -> 29;
            case 57 -> 125;
            case 58 -> 42;
            case 59 -> 206;
            case 60 -> 11;
            case 61 -> 84;
            case 62 -> 19;
            case 63 -> 14;
            case 64 -> 54;
            case 65 -> 170;
            case 66 -> 92;
            case 67 -> 210;
            case 68 -> 23;
            case 69 -> 51;
            case 70 -> 219;
            case 71 -> 135;
            case 72 -> 213;
            case 73 -> 191;
            case 74 -> 67;
            case 75 -> 113;
            case 76 -> 180;
            case 77 -> 111;
            case 78 -> 250;
            case 79 -> 93;
            case 80 -> 39;
            case 81 -> 127;
            case 82 -> 70;
            case 83 -> 248;
            case 84 -> 129;
            case 85 -> 41;
            case 86 -> 116;
            case 87 -> 142;
            case 88 -> 240;
            case 89 -> 187;
            case 90 -> 34;
            case 91 -> 58;
            case 92 -> 46;
            case 93 -> 115;
            case 94 -> 80;
            case 95 -> 238;
            case 96 -> 246;
            case 97 -> 72;
            case 98 -> 81;
            case 99 -> 49;
            case 100 -> 100;
            case 101 -> 179;
            case 102 -> 174;
            case 103 -> 77;
            case 104 -> 241;
            case 105 -> 27;
            case 106 -> 223;
            case 107 -> 22;
            case 108 -> 198;
            case 109 -> 234;
            case 110 -> 95;
            case 111 -> 157;
            case 112 -> 216;
            case 113 -> 102;
            case 114 -> 162;
            case 115 -> 181;
            case 116 -> 86;
            case 117 -> 249;
            case 118 -> 60;
            case 119 -> 35;
            case 120 -> 52;
            case 121 -> 183;
            case 122 -> 63;
            case 123 -> 99;
            case 124 -> 5;
            case 125 -> 124;
            case 126 -> 120;
            case 127 -> 199;
            case 128 -> 154;
            case 129 -> 101;
            case 130 -> 43;
            case 131 -> 53;
            case 132 -> 65;
            case 133 -> 225;
            case 134 -> 245;
            case 135 -> 185;
            case 136 -> 108;
            case 137 -> 2;
            case 138 -> 239;
            case 139 -> 25;
            case 140 -> 20;
            case 141 -> 37;
            case 142 -> 224;
            case 143 -> 209;
            case 144 -> 32;
            case 145 -> 189;
            case 146 -> 197;
            case 147 -> 71;
            case 148 -> 211;
            case 149 -> 139;
            case 150 -> 121;
            case 151 -> 252;
            case 152 -> 50;
            case 153 -> 165;
            case 154 -> 97;
            case 155 -> 204;
            case 156 -> 140;
            case 157 -> 242;
            case 158 -> 164;
            case 159 -> 244;
            case 160 -> 117;
            case 161 -> 88;
            case 162 -> 126;
            case 163 -> 156;
            case 164 -> 149;
            case 165 -> 243;
            case 166 -> 194;
            case 167 -> 167;
            case 168 -> 151;
            case 169 -> 233;
            case 170 -> 103;
            case 171 -> 45;
            case 172 -> 69;
            case 173 -> 82;
            case 174 -> 133;
            case 175 -> 203;
            case 176 -> 118;
            case 177 -> 87;
            case 178 -> 159;
            case 179 -> 168;
            case 180 -> 10;
            case 181 -> 83;
            case 182 -> 221;
            case 183 -> 255;
            case 184 -> 200;
            case 185 -> 186;
            case 186 -> 172;
            case 187 -> 131;
            case 188 -> 193;
            case 189 -> 91;
            case 190 -> 158;
            case 191 -> 3;
            case 192 -> 230;
            case 193 -> 231;
            case 194 -> 153;
            case 195 -> 55;
            case 196 -> 78;
            case 197 -> 235;
            case 198 -> 208;
            case 199 -> 18;
            case 200 -> 175;
            case 201 -> 36;
            case 202 -> 90;
            case 203 -> 68;
            case 204 -> 128;
            case 205 -> 30;
            case 206 -> 114;
            case 207 -> 215;
            case 208 -> 16;
            case 209 -> 26;
            case 210 -> 138;
            case 211 -> 145;
            case 212 -> 196;
            case 213 -> 226;
            case 214 -> 85;
            case 215 -> 96;
            case 216 -> 47;
            case 217 -> 190;
            case 218 -> 1;
            case 219 -> 123;
            case 220 -> 254;
            case 221 -> 130;
            case 222 -> 163;
            case 223 -> 182;
            case 224 -> 40;
            case 225 -> 75;
            case 226 -> 212;
            case 227 -> 119;
            case 228 -> 160;
            case 229 -> 107;
            case 230 -> 152;
            case 231 -> 177;
            case 232 -> 112;
            case 233 -> 202;
            case 234 -> 98;
            case 235 -> 57;
            case 236 -> 229;
            case 237 -> 79;
            case 238 -> 253;
            case 239 -> 146;
            case 240 -> 104;
            case 241 -> 178;
            case 242 -> 218;
            case 243 -> 15;
            case 244 -> 122;
            case 245 -> 150;
            case 246 -> 66;
            case 247 -> 188;
            case 248 -> 44;
            case 249 -> 195;
            case 250 -> 166;
            case 251 -> 38;
            case 252 -> 64;
            case 253 -> 4;
            case 254 -> 192;
            default -> 28;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = A[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = B[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               A[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     A[var2] = var11;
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
               var10 = f(554046545648717L);
            }
         }
      }
   }

   default boolean m$$boSDDsnld9fpfI2CRgKHgbDs8IDUChFQx4u41dIxUQqbHFB7q7U49ZQqHgtfyR92qixZIWZtzmz4QKTOg7Px7NCDSmsciXVvN() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06: ifnull 19
      // 09: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0f: ifnonnull 21
      // 12: goto 19
      // 15: invokestatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.c (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 18: athrow
      // 19: bipush 1
      // 1a: goto 22
      // 1d: invokestatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.c (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 20: athrow
      // 21: bipush 0
      // 22: ireturn
   }

   static boolean m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(Object var0) {
      try {
         if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724 == var0) {
            return true;
         }
      } catch (InvalidIdentifierException var1) {
         throw c(var1);
      }

      return false;
   }

   static boolean m$$N7Fuy59jlFJoEyUR5zFCDWMJx9PRCjnqpN1gaG8rYDZDTw1x7RtxzjXMa8GGy4p8yLZ2qzDtg0NWKT6zxXY2Dmx65cghVSHV8() {
      try {
         b<"D">(
            a(-30696, -18553),
            false,
            b<"ï">(m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.class, 1290466120714461L),
            921741393504166L
         );
         return true;
      } catch (Exception var1) {
         return false;
      }
   }
}
