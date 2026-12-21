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
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..AwsNiv9iA8itUPdTlLWesJhrdQCmL2EYWRrBQIdkQaiL5mWESEIZ7BF4gpdKmD0bAT5uYQ0cX7AFN4LYYAEo6sCndjuCL73C5;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.text.Text;

enum m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$2 {
   public static final String[] c;
   public static final String[] d;
   public static final long e;
   public static final Object[] h = new Object[8];
   public static final String[] i = new String[8];

   public m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$2(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      d();
      String[] var7 = new String[2];
      int var5 = 0;
      String var4;
      int var6 = (var4 = (String).m$$xzUp3BdRCRe4AVz6ADWeCBIvFdiTvq7ozoQVfyAwbunpDOlXW8YNEcS1kZClCZY2T0HknU3tb8u7vAbpzxqnUTFfGPDRd32PP<"oyD0u8SU6gJ9qRP4e8hN",803832384>())
         .length();
      char var3 = 4;
      int var2 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var4.substring(++var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 54;
            var10002 = var10003;
            int var10 = var10004;
            byte var20;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var20 = 54;
               var10006 = var8;
            } else {
               var17 = 54;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label38;
               }

               var10005 = var10003;
               var20 = 54;
               var10006 = var8;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var20 ^ switch (var8 % 7) {
                  case 0 -> 115;
                  case 1 -> 38;
                  case 2 -> 59;
                  case 3 -> 62;
                  case 4 -> 98;
                  case 5 -> 113;
                  default -> 13;
               });
               var8++;
               if (var17 == 0) {
                  var10006 = var17;
                  var10005 = var10002;
                  var20 = var17;
               } else {
                  if (var10 <= var8) {
                     break;
                  }

                  var10005 = var10002;
                  var20 = var17;
                  var10006 = var8;
               }
            }
         }

         String var19 = new String(var10002).intern();
         byte var12 = -1;
         var7[var5++] = var19;
         if ((var2 += var3) >= var6) {
            c = var7;
            d = new String[2];
            long var0 = 1321774839291717738L;
            long var16 = 8152282950634931277L ^ var0;
            var12 = -1;
            e = var16;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ 15167) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 112;
            case 1 -> 137;
            case 2 -> 81;
            case 3 -> 69;
            case 4 -> 115;
            case 5 -> 154;
            case 6 -> 77;
            case 7 -> 211;
            case 8 -> 39;
            case 9 -> 236;
            case 10 -> 234;
            case 11 -> 63;
            case 12 -> 121;
            case 13 -> 212;
            case 14 -> 27;
            case 15 -> 198;
            case 16 -> 43;
            case 17 -> 131;
            case 18 -> 233;
            case 19 -> 237;
            case 20 -> 70;
            case 21 -> 249;
            case 22 -> 164;
            case 23 -> 31;
            case 24 -> 104;
            case 25 -> 136;
            case 26 -> 51;
            case 27 -> 48;
            case 28 -> 224;
            case 29 -> 163;
            case 30 -> 187;
            case 31 -> 50;
            case 32 -> 149;
            case 33 -> 108;
            case 34 -> 160;
            case 35 -> 173;
            case 36 -> 99;
            case 37 -> 250;
            case 38 -> 17;
            case 39 -> 220;
            case 40 -> 52;
            case 41 -> 162;
            case 42 -> 62;
            case 43 -> 60;
            case 44 -> 38;
            case 45 -> 143;
            case 46 -> 158;
            case 47 -> 201;
            case 48 -> 216;
            case 49 -> 79;
            case 50 -> 222;
            case 51 -> 215;
            case 52 -> 238;
            case 53 -> 255;
            case 54 -> 122;
            case 55 -> 174;
            case 56 -> 140;
            case 57 -> 24;
            case 58 -> 75;
            case 59 -> 15;
            case 60 -> 152;
            case 61 -> 213;
            case 62 -> 243;
            case 63 -> 37;
            case 64 -> 74;
            case 65 -> 53;
            case 66 -> 240;
            case 67 -> 71;
            case 68 -> 124;
            case 69 -> 175;
            case 70 -> 96;
            case 71 -> 170;
            case 72 -> 239;
            case 73 -> 76;
            case 74 -> 188;
            case 75 -> 150;
            case 76 -> 67;
            case 77 -> 217;
            case 78 -> 155;
            case 79 -> 100;
            case 80 -> 98;
            case 81 -> 61;
            case 82 -> 95;
            case 83 -> 14;
            case 84 -> 214;
            case 85 -> 176;
            case 86 -> 219;
            case 87 -> 66;
            case 88 -> 185;
            case 89 -> 151;
            case 90 -> 55;
            case 91 -> 83;
            case 92 -> 103;
            case 93 -> 221;
            case 94 -> 102;
            case 95 -> 34;
            case 96 -> 119;
            case 97 -> 6;
            case 98 -> 30;
            case 99 -> 110;
            case 100 -> 1;
            case 101 -> 166;
            case 102 -> 169;
            case 103 -> 153;
            case 104 -> 178;
            case 105 -> 73;
            case 106 -> 204;
            case 107 -> 197;
            case 108 -> 111;
            case 109 -> 59;
            case 110 -> 20;
            case 111 -> 245;
            case 112 -> 156;
            case 113 -> 210;
            case 114 -> 0;
            case 115 -> 146;
            case 116 -> 189;
            case 117 -> 244;
            case 118 -> 183;
            case 119 -> 84;
            case 120 -> 207;
            case 121 -> 161;
            case 122 -> 147;
            case 123 -> 125;
            case 124 -> 97;
            case 125 -> 7;
            case 126 -> 241;
            case 127 -> 190;
            case 128 -> 29;
            case 129 -> 142;
            case 130 -> 168;
            case 131 -> 226;
            case 132 -> 57;
            case 133 -> 87;
            case 134 -> 123;
            case 135 -> 42;
            case 136 -> 141;
            case 137 -> 78;
            case 138 -> 127;
            case 139 -> 18;
            case 140 -> 182;
            case 141 -> 41;
            case 142 -> 9;
            case 143 -> 118;
            case 144 -> 157;
            case 145 -> 200;
            case 146 -> 138;
            case 147 -> 254;
            case 148 -> 88;
            case 149 -> 235;
            case 150 -> 230;
            case 151 -> 148;
            case 152 -> 36;
            case 153 -> 172;
            case 154 -> 218;
            case 155 -> 49;
            case 156 -> 130;
            case 157 -> 21;
            case 158 -> 47;
            case 159 -> 167;
            case 160 -> 8;
            case 161 -> 202;
            case 162 -> 223;
            case 163 -> 35;
            case 164 -> 101;
            case 165 -> 231;
            case 166 -> 44;
            case 167 -> 22;
            case 168 -> 186;
            case 169 -> 194;
            case 170 -> 129;
            case 171 -> 54;
            case 172 -> 45;
            case 173 -> 117;
            case 174 -> 133;
            case 175 -> 33;
            case 176 -> 209;
            case 177 -> 80;
            case 178 -> 91;
            case 179 -> 145;
            case 180 -> 107;
            case 181 -> 196;
            case 182 -> 159;
            case 183 -> 193;
            case 184 -> 106;
            case 185 -> 72;
            case 186 -> 195;
            case 187 -> 184;
            case 188 -> 229;
            case 189 -> 89;
            case 190 -> 132;
            case 191 -> 247;
            case 192 -> 232;
            case 193 -> 208;
            case 194 -> 192;
            case 195 -> 181;
            case 196 -> 3;
            case 197 -> 225;
            case 198 -> 171;
            case 199 -> 94;
            case 200 -> 93;
            case 201 -> 246;
            case 202 -> 28;
            case 203 -> 82;
            case 204 -> 126;
            case 205 -> 4;
            case 206 -> 32;
            case 207 -> 199;
            case 208 -> 2;
            case 209 -> 13;
            case 210 -> 23;
            case 211 -> 134;
            case 212 -> 251;
            case 213 -> 228;
            case 214 -> 16;
            case 215 -> 120;
            case 216 -> 90;
            case 217 -> 109;
            case 218 -> 128;
            case 219 -> 252;
            case 220 -> 227;
            case 221 -> 203;
            case 222 -> 65;
            case 223 -> 116;
            case 224 -> 139;
            case 225 -> 25;
            case 226 -> 177;
            case 227 -> 10;
            case 228 -> 64;
            case 229 -> 206;
            case 230 -> 242;
            case 231 -> 253;
            case 232 -> 58;
            case 233 -> 135;
            case 234 -> 205;
            case 235 -> 68;
            case 236 -> 86;
            case 237 -> 11;
            case 238 -> 19;
            case 239 -> 40;
            case 240 -> 179;
            case 241 -> 191;
            case 242 -> 113;
            case 243 -> 5;
            case 244 -> 12;
            case 245 -> 248;
            case 246 -> 165;
            case 247 -> 46;
            case 248 -> 114;
            case 249 -> 144;
            case 250 -> 26;
            case 251 -> 92;
            case 252 -> 180;
            case 253 -> 105;
            case 254 -> 56;
            default -> 85;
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

         d[var2] = new String(var3).intern();
      }

      return d[var2];
   }

   public static Class n(long var0) {
      Class var3 = null;
      int var2 = m(var0);
      Object var4 = h[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(i[var2]);
            h[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 195 && var6 != 231 && var6 != 'v' && var6 != 'g') {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 199) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 194) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 195) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 231) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'v') {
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

   public static void d() {
      h[0] = "wd\u0018>\u0011\u0016wd\u000fb\u001d\u0019m/\u000f|\u001d\fj^^%JN";
      h[1] = "CJS_S\u0005HEB\u0010.\u001d[BKY";
      h[2] = "$,\"P)k$,5\f%d>g5\u0012%q9\u0016cLq2";
      h[3] = "nK\u000fd8~`BHl?e-C\u0005-\u001c~olWF6$0HG^\b%Dmbp8CH\u001dy<9rzbKY cEvkK\u0001u{hH\u007f6tTWPHeTZbwx:fQ\u001dOme~3lH:its\u001bq9:rLAyD)sS}{l\tCUxTK\u0017gu\u001bmA\u0014";
      h[4] = int.class;
      i[4] = "java/lang/Integer";
      h[5] = "i(\u0013T\u001b^b'\u0002\u001bzPi,\u0006A";
      h[6] = "u5'sL\u0017j8Z|\u001d\u0002{.6NLE'vb\u0019\fAq-;k\u0016\u0019wIceMN\u007f1eu\u000f\u0015\u001b";
      h[7] = "\u00101N\u0006c\u0005Z*IGY\u000f\u0006v^#0!c<\u0002G# \u0011\u0016\nE%1i\u0004`0$\fXcW1i\u0015q7J\u001eh7R\bn$`/F\u0019C@0\u001bp9\u007f>\":\u0015$bG:1o+P\u0013:\u0018G\u0007\u000e\u0006h\u0014\u0011\u0003\r%()\u0015\u0019\u0003\u0003:5Q\u0019q\u00187\u0013\u0013\u0015\u0002!\u0016$XgU}c\u0011We\u0002\u00142\u0006Ka2G\"\u0017\u0015j[\u00165\u000b\u0011Z";
   }

   public static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int m(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (i[var2] != null) {
         return var2;
      } else {
         Object var3 = h[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 31;
               case 2 -> 37;
               case 3 -> 2;
               case 4 -> 21;
               case 5 -> 44;
               case 6 -> 35;
               case 7 -> 20;
               case 8 -> 46;
               case 9 -> 23;
               case 10 -> 13;
               case 11 -> 36;
               case 12 -> 40;
               case 13 -> 32;
               case 14 -> 22;
               case 15 -> 45;
               case 16 -> 54;
               case 17 -> 38;
               case 18 -> 52;
               case 19 -> 58;
               case 20 -> 5;
               case 21 -> 48;
               case 22 -> 28;
               case 23 -> 17;
               case 24 -> 43;
               case 25 -> 7;
               case 26 -> 12;
               case 27 -> 4;
               case 28 -> 53;
               case 29 -> 33;
               case 30 -> 41;
               case 31 -> 0;
               case 32 -> 59;
               case 33 -> 19;
               case 34 -> 15;
               case 35 -> 30;
               case 36 -> 25;
               case 37 -> 60;
               case 38 -> 27;
               case 39 -> 55;
               case 40 -> 57;
               case 41 -> 26;
               case 42 -> 29;
               case 43 -> 9;
               case 44 -> 8;
               case 45 -> 6;
               case 46 -> 63;
               case 47 -> 56;
               case 48 -> 47;
               case 49 -> 39;
               case 50 -> 1;
               case 51 -> 24;
               case 52 -> 18;
               case 53 -> 3;
               case 54 -> 49;
               case 55 -> 16;
               case 56 -> 34;
               case 57 -> 62;
               case 58 -> 61;
               case 59 -> 42;
               case 60 -> 50;
               case 61 -> 10;
               case 62 -> 51;
               default -> 14;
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

            i[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field o(long var0) {
      int var2 = m(var0);
      Object var3 = h[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = i[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = n(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = g(var10, var8, var9);
            if (var11 != null) {
               h[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = h(var12[var13], var8, var9);
                  if (var11 != null) {
                     h[var2] = var11;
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
               var10 = n(388639814594653L);
            }
         }
      }
   }

   public static Method p(long var0) {
      int var2 = m(var0);
      Object var3 = h[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = i[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = n(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = g(var21, var8, var13, var11, var12);
            if (var24 != null) {
               h[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = n(388639814594653L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = h(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     h[var2] = var17;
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
               var21 = n(388639814594653L);
            }
         }
      }
   }

   public static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public Text m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      AwsNiv9iA8itUPdTlLWesJhrdQCmL2EYWRrBQIdkQaiL5mWESEIZ7BF4gpdKmD0bAT5uYQ0cX7AFN4LYYAEo6sCndjuCL73C5 var1
   ) {
      return d<"Â">(
         b(15166, 8450)
            + d<"Ç">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW,
               (int)e,
               525111983698162L
            )
            + b(15167, -31528),
         432198467978117L
      );
   }

   public static String m$$xzUp3BdRCRe4AVz6ADWeCBIvFdiTvq7ozoQVfyAwbunpDOlXW8YNEcS1kZClCZY2T0HknU3tb8u7vAbpzxqnUTFfGPDRd32PP(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-34, -104, 120, 93, -87, 96, -79, 12, 117, 106, -39, 65, 121, 100};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
