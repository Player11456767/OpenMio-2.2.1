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

enum m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$3 {
   public static final String[] c;
   public static final String[] d;
   public static final long e;
   public static final Object[] h = new Object[17];
   public static final String[] i = new String[17];

   public m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$3(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      d();
      String[] var7 = new String[2];
      int var5 = 0;
      String var4;
      int var6 = (var4 = (String).m$$dLc9qWovSscV1G3aNWU9bcstBjuynpkF2cXANpo1CkRHjQsFD2jldQUxRGKkDNvyNO5QMtSuH7ioYsZCXj2Qsufn2SKSyilVh<"SWR6BEfuE9wagiuvdTZj",1954028402>())
         .length();
      char var3 = 5;
      int var2 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var4.substring(++var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 81;
            var10002 = var10003;
            int var10 = var10004;
            byte var20;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var20 = 81;
               var10006 = var8;
            } else {
               var17 = 81;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label38;
               }

               var10005 = var10003;
               var20 = 81;
               var10006 = var8;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var20 ^ switch (var8 % 7) {
                  case 0 -> 23;
                  case 1 -> 69;
                  case 2 -> 88;
                  case 3 -> 20;
                  case 4 -> 13;
                  case 5 -> 7;
                  default -> 88;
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
            long var0 = 3868235844656285294L;
            long var16 = -8932610813773845943L ^ var0;
            var12 = -1;
            e = var16;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ -12011) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 110;
            case 1 -> 150;
            case 2 -> 195;
            case 3 -> 186;
            case 4 -> 235;
            case 5 -> 208;
            case 6 -> 25;
            case 7 -> 146;
            case 8 -> 48;
            case 9 -> 24;
            case 10 -> 213;
            case 11 -> 232;
            case 12 -> 15;
            case 13 -> 36;
            case 14 -> 177;
            case 15 -> 165;
            case 16 -> 72;
            case 17 -> 153;
            case 18 -> 181;
            case 19 -> 108;
            case 20 -> 31;
            case 21 -> 130;
            case 22 -> 118;
            case 23 -> 228;
            case 24 -> 137;
            case 25 -> 219;
            case 26 -> 182;
            case 27 -> 255;
            case 28 -> 149;
            case 29 -> 91;
            case 30 -> 76;
            case 31 -> 45;
            case 32 -> 189;
            case 33 -> 73;
            case 34 -> 167;
            case 35 -> 88;
            case 36 -> 60;
            case 37 -> 226;
            case 38 -> 187;
            case 39 -> 241;
            case 40 -> 237;
            case 41 -> 134;
            case 42 -> 203;
            case 43 -> 240;
            case 44 -> 142;
            case 45 -> 26;
            case 46 -> 95;
            case 47 -> 59;
            case 48 -> 215;
            case 49 -> 227;
            case 50 -> 51;
            case 51 -> 173;
            case 52 -> 55;
            case 53 -> 16;
            case 54 -> 169;
            case 55 -> 229;
            case 56 -> 168;
            case 57 -> 29;
            case 58 -> 57;
            case 59 -> 86;
            case 60 -> 175;
            case 61 -> 105;
            case 62 -> 79;
            case 63 -> 3;
            case 64 -> 223;
            case 65 -> 107;
            case 66 -> 34;
            case 67 -> 30;
            case 68 -> 144;
            case 69 -> 138;
            case 70 -> 253;
            case 71 -> 67;
            case 72 -> 176;
            case 73 -> 217;
            case 74 -> 154;
            case 75 -> 1;
            case 76 -> 13;
            case 77 -> 62;
            case 78 -> 121;
            case 79 -> 200;
            case 80 -> 81;
            case 81 -> 56;
            case 82 -> 170;
            case 83 -> 99;
            case 84 -> 114;
            case 85 -> 12;
            case 86 -> 132;
            case 87 -> 21;
            case 88 -> 87;
            case 89 -> 120;
            case 90 -> 204;
            case 91 -> 49;
            case 92 -> 10;
            case 93 -> 164;
            case 94 -> 89;
            case 95 -> 116;
            case 96 -> 238;
            case 97 -> 233;
            case 98 -> 196;
            case 99 -> 192;
            case 100 -> 220;
            case 101 -> 246;
            case 102 -> 71;
            case 103 -> 96;
            case 104 -> 129;
            case 105 -> 158;
            case 106 -> 61;
            case 107 -> 214;
            case 108 -> 231;
            case 109 -> 151;
            case 110 -> 191;
            case 111 -> 42;
            case 112 -> 162;
            case 113 -> 100;
            case 114 -> 136;
            case 115 -> 22;
            case 116 -> 7;
            case 117 -> 139;
            case 118 -> 4;
            case 119 -> 244;
            case 120 -> 194;
            case 121 -> 65;
            case 122 -> 92;
            case 123 -> 46;
            case 124 -> 52;
            case 125 -> 160;
            case 126 -> 172;
            case 127 -> 18;
            case 128 -> 103;
            case 129 -> 163;
            case 130 -> 218;
            case 131 -> 180;
            case 132 -> 184;
            case 133 -> 32;
            case 134 -> 50;
            case 135 -> 58;
            case 136 -> 47;
            case 137 -> 102;
            case 138 -> 161;
            case 139 -> 148;
            case 140 -> 2;
            case 141 -> 6;
            case 142 -> 202;
            case 143 -> 128;
            case 144 -> 125;
            case 145 -> 27;
            case 146 -> 236;
            case 147 -> 250;
            case 148 -> 90;
            case 149 -> 123;
            case 150 -> 119;
            case 151 -> 41;
            case 152 -> 230;
            case 153 -> 20;
            case 154 -> 234;
            case 155 -> 9;
            case 156 -> 33;
            case 157 -> 209;
            case 158 -> 112;
            case 159 -> 77;
            case 160 -> 166;
            case 161 -> 243;
            case 162 -> 40;
            case 163 -> 84;
            case 164 -> 39;
            case 165 -> 183;
            case 166 -> 78;
            case 167 -> 156;
            case 168 -> 23;
            case 169 -> 155;
            case 170 -> 106;
            case 171 -> 115;
            case 172 -> 8;
            case 173 -> 157;
            case 174 -> 174;
            case 175 -> 225;
            case 176 -> 221;
            case 177 -> 247;
            case 178 -> 179;
            case 179 -> 19;
            case 180 -> 159;
            case 181 -> 68;
            case 182 -> 94;
            case 183 -> 17;
            case 184 -> 85;
            case 185 -> 212;
            case 186 -> 242;
            case 187 -> 206;
            case 188 -> 117;
            case 189 -> 0;
            case 190 -> 133;
            case 191 -> 140;
            case 192 -> 143;
            case 193 -> 199;
            case 194 -> 127;
            case 195 -> 188;
            case 196 -> 171;
            case 197 -> 126;
            case 198 -> 248;
            case 199 -> 35;
            case 200 -> 254;
            case 201 -> 197;
            case 202 -> 145;
            case 203 -> 5;
            case 204 -> 178;
            case 205 -> 135;
            case 206 -> 111;
            case 207 -> 147;
            case 208 -> 75;
            case 209 -> 43;
            case 210 -> 80;
            case 211 -> 104;
            case 212 -> 222;
            case 213 -> 122;
            case 214 -> 131;
            case 215 -> 207;
            case 216 -> 124;
            case 217 -> 11;
            case 218 -> 245;
            case 219 -> 210;
            case 220 -> 216;
            case 221 -> 64;
            case 222 -> 239;
            case 223 -> 53;
            case 224 -> 98;
            case 225 -> 185;
            case 226 -> 224;
            case 227 -> 101;
            case 228 -> 190;
            case 229 -> 66;
            case 230 -> 14;
            case 231 -> 83;
            case 232 -> 63;
            case 233 -> 74;
            case 234 -> 251;
            case 235 -> 249;
            case 236 -> 97;
            case 237 -> 113;
            case 238 -> 198;
            case 239 -> 38;
            case 240 -> 93;
            case 241 -> 193;
            case 242 -> 201;
            case 243 -> 54;
            case 244 -> 205;
            case 245 -> 211;
            case 246 -> 152;
            case 247 -> 37;
            case 248 -> 28;
            case 249 -> 44;
            case 250 -> 70;
            case 251 -> 252;
            case 252 -> 109;
            case 253 -> 141;
            case 254 -> 69;
            default -> 82;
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
         if (var6 != 236 && var6 != 194 && var6 != 251 && var6 != 192) {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'F') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 207) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 236) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 194) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 251) {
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
      h[0] = "\b\"]pD~\b\"J,Hq\u0012iJ2Hd\u0015\u0018\u001ao\u0019";
      h[1] = "\u0011\u0010FI@Z\u0011\u0010Q\u0015LU\u000b[Q\u000bL@\f*\u0001U\u001d";
      h[2] = "\u0003o\bdXO\b`\u0019+%W\u001bg\u0010b";
      h[3] = "P0|y+&^9;q,=\u00138v0/.Wb>[\u0005#_;\u0002\u007f%\fp40U'%u!\u0003\\*%s\u0006\u0019yv;\u007fb7d\u0012&Z?\u0014r/!^\u0011\u0001ew\rR=dB\u0011p\u0005\u0011<Gz#J\u0001'#$x\u0004d\u0016{\u000b}Hc p*:N-#l\u0016/H\u0017\u001ce\u001a0t6;Rw";
      h[4] = "Iu18\u0012<Bz ws2Iq$-";
      h[5] = int.class;
      i[5] = "java/lang/Integer";
      h[6] = "\u0019v\u0014G%`\u0012y\u0005\bHd\u0012e1Czy\u0016y\u0001C";
      h[7] = "BDf21eBDqn=jX\u000fqp=\u007f_~ )j=";
      h[8] = "i;OG\u0014`i;X\u001b\u0018ospX\u0005\u0018zt\u0001\u000e[L9";
      h[9] = "L0\u0006n\u0007!B9Af\u0000:\u000f8\f'#!M\u0017^L\t{\u00123NT7zf\u0016kz\u0007\u001cjfp6\u0006-X\u0019BS\u001f<g\rbA>*Y\u0013Au\t+v,YBZ\u000bx\u0019~r\u00059sfFgZ!\u0011\u0017A0V+Q`x3\u0005-n:pN\u0016,q\u0006rf6\u001cw\u0003]A(8W`dK+";
      h[10] = "q;PL2e}c[27lob^^\u00058.>\t2k0o<HPk`k;9";
      h[11] = "=g 54\u001d=7$2E\u001ai*<l)(=hc5EFe?${u\u000ei+7\u000b";
      h[12] = "1dH^\u001c7`:XXx$f'|^\u001c6f[\u0018I\u001czl?HF\u0000q\u000b";
      h[13] = "?j\u0014\u001a[\u0013wf\u0000\t+]oo\u0000\u000flM\u00067F\u0007\u0017\u001e>e\u001d\u0006@#?j\u0014\u001a[\u0013wf\u0000\t+";
      h[14] = "c\b'>\u001d2+\u00043-mx7\u0011*/\u0006oZUq)\u0002\u007f'V7|Q\u0002fV!)\u0010\u007fe\u0010tzm;;\u000066]s7\u0014%F";
      h[15] = "\u00015\u0015~\u0005\u0005\u0000vYra\u0001P;\u0004w\r3\u0001|X/Yd\u0004&\rh\u0011TL*\u0019{aYC.\u0006p\r\u000e\u0004|\r\u0010";
      h[16] = "\u00173d\u0002luX':\u0003\u000f-\u0005qf8f\u0003`;:\\u\u0002\u0012\u00112^s\u0013j\u0003X+r.[do*?7r0r\u0005>\u0015Q\u000fV?6\rE\u001e{[f9s>G%t\u0018\u0016#Z\\l\u0013l,h\bl:D\u00006\u001d>6\u0012\u00045>~\u000b\u0016\u001e;\u0018l\u0017R\u001eI\u0003a1\u0010\u0012::@\u0006[`mf3sLa7^a(M6\nZ4-\u0015`2\bo,B]";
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
            "me/mioclient/m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$3"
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
               case 0 -> 26;
               case 1 -> 4;
               case 2 -> 22;
               case 3 -> 18;
               case 4 -> 2;
               case 5 -> 45;
               case 6 -> 17;
               case 7 -> 61;
               case 8 -> 48;
               case 9 -> 3;
               case 10 -> 41;
               case 11 -> 49;
               case 12 -> 52;
               case 13 -> 29;
               case 14 -> 10;
               case 15 -> 43;
               case 16 -> 42;
               case 17 -> 5;
               case 18 -> 60;
               case 19 -> 16;
               case 20 -> 24;
               case 21 -> 63;
               case 22 -> 7;
               case 23 -> 20;
               case 24 -> 0;
               case 25 -> 23;
               case 26 -> 9;
               case 27 -> 14;
               case 28 -> 15;
               case 29 -> 50;
               case 30 -> 44;
               case 31 -> 6;
               case 32 -> 62;
               case 33 -> 32;
               case 34 -> 1;
               case 35 -> 33;
               case 36 -> 59;
               case 37 -> 54;
               case 38 -> 56;
               case 39 -> 12;
               case 40 -> 8;
               case 41 -> 31;
               case 42 -> 37;
               case 43 -> 53;
               case 44 -> 36;
               case 45 -> 19;
               case 46 -> 47;
               case 47 -> 21;
               case 48 -> 55;
               case 49 -> 35;
               case 50 -> 51;
               case 51 -> 11;
               case 52 -> 25;
               case 53 -> 57;
               case 54 -> 30;
               case 55 -> 27;
               case 56 -> 46;
               case 57 -> 40;
               case 58 -> 38;
               case 59 -> 58;
               case 60 -> 13;
               case 61 -> 34;
               case 62 -> 28;
               default -> 39;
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
               var10 = n(292241045973350L);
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
               var21 = n(292241045973350L);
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
               var21 = n(292241045973350L);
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
      String var2 = (String)d<"F">(var1.m$$n4NnXht9IApEAmUWyEfX26fpV75mg3ox5c4Os1ZHW443LGrpqTu3hupqlP71WFTTGyuPhLfx1HDFpdIJo69reMT6fAq98G3Kb, 906469332647245L);
      var2 = d<"F">(
         var2,
         b(-12012, -20024),
         d<"F">(
            d<"F">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 758641191272237L), 792951855198992L
         ),
         1041994992092334L
      );
      var2 = d<"F">(
         var2,
         b(-12011, -15351),
         d<"Ï">(
            d<"F">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW,
               (int)e,
               1185235482104413L
            ),
            955654407740738L
         ),
         1041994992092334L
      );
      return d<"Ï">(var2, 1115725428065678L);
   }

   public static String m$$dLc9qWovSscV1G3aNWU9bcstBjuynpkF2cXANpo1CkRHjQsFD2jldQUxRGKkDNvyNO5QMtSuH7ioYsZCXj2Qsufn2SKSyilVh(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{46, 82, -97, -108, -33, 121, 107, 126};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
