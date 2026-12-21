package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf;
import net.minecraft.util.InvalidIdentifierException;

enum m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$2 {
   public static final String[] c;
   public static final String[] d;
   public static final long[] f;
   public static final Integer[] g;
   public static final Object[] j = new Object[39];
   public static final String[] k = new String[39];

   public m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$2(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      b();
      String[] var13 = new String[3];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$ZN6DBNkHHHU8VYYpDgpglhwbyASZUKC6PtGkhB4HfmWtN5lAyajpRonZBOn4cHCzmVYuVnxjAuNwxKP7M160eJgRWIkGHdeW0<"g1c5vnqlPL50L329YRYx",1050436380>())
         .length();
      char var9 = 5;
      int var8 = -1;

      while (true) {
         char[] var10002;
         label47: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var23 = 56;
            var10002 = var10003;
            int var16 = var10004;
            byte var27;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var27 = 56;
               var10006 = var14;
            } else {
               var23 = 56;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label47;
               }

               var10005 = var10003;
               var27 = 56;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var27 ^ switch (var14 % 7) {
                  case 0 -> 62;
                  case 1 -> 27;
                  case 2 -> 29;
                  case 3 -> 115;
                  case 4 -> 42;
                  case 5 -> 45;
                  default -> 10;
               });
               var14++;
               if (var23 == 0) {
                  var10006 = var23;
                  var10005 = var10002;
                  var27 = var23;
               } else {
                  if (var16 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var27 = var23;
                  var10006 = var14;
               }
            }
         }

         String var25 = new String(var10002).intern();
         int var18 = -1;
         var13[var11++] = var25;
         if ((var8 += var9) >= var12) {
            c = var13;
            d = new String[3];
            long var0 = 7536276185472840321L;
            long[] var6 = new long[3];
            int var3 = 0;
            String var4;
            int var5 = (var4 = (String).m$$ZN6DBNkHHHU8VYYpDgpglhwbyASZUKC6PtGkhB4HfmWtN5lAyajpRonZBOn4cHCzmVYuVnxjAuNwxKP7M160eJgRWIkGHdeW0<"kUmkFqnrAriXOsBoQLtT",1580977533>())
               .length();
            byte var2 = 0;

            do {
               var18 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var18, var2)
                  .getBytes(
                     (String).m$$ZN6DBNkHHHU8VYYpDgpglhwbyASZUKC6PtGkhB4HfmWtN5lAyajpRonZBOn4cHCzmVYuVnxjAuNwxKP7M160eJgRWIkGHdeW0<"NmCXYK0uaFgaXIIIT5ZZ",2051965187>()
                  );
               var18 = var3++;
               long var31 = (
                     (var7[0] & 255L) << 56
                        | (var7[1] & 255L) << 48
                        | (var7[2] & 255L) << 40
                        | (var7[3] & 255L) << 32
                        | (var7[4] & 255L) << 24
                        | (var7[5] & 255L) << 16
                        | (var7[6] & 255L) << 8
                        | var7[7] & 255L
                  )
                  ^ var0;
               byte var26 = -1;
               var6[var18] = var31;
            } while (var2 < var5);

            f = var6;
            g = new Integer[3];
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (k[var2] != null) {
         return var2;
      } else {
         Object var3 = j[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 32;
               case 2 -> 11;
               case 3 -> 13;
               case 4 -> 53;
               case 5 -> 23;
               case 6 -> 31;
               case 7 -> 15;
               case 8 -> 50;
               case 9 -> 14;
               case 10 -> 6;
               case 11 -> 24;
               case 12 -> 59;
               case 13 -> 29;
               case 14 -> 20;
               case 15 -> 40;
               case 16 -> 43;
               case 17 -> 3;
               case 18 -> 55;
               case 19 -> 34;
               case 20 -> 37;
               case 21 -> 27;
               case 22 -> 54;
               case 23 -> 63;
               case 24 -> 28;
               case 25 -> 42;
               case 26 -> 38;
               case 27 -> 41;
               case 28 -> 22;
               case 29 -> 47;
               case 30 -> 62;
               case 31 -> 19;
               case 32 -> 30;
               case 33 -> 26;
               case 34 -> 2;
               case 35 -> 10;
               case 36 -> 44;
               case 37 -> 51;
               case 38 -> 60;
               case 39 -> 5;
               case 40 -> 25;
               case 41 -> 0;
               case 42 -> 39;
               case 43 -> 45;
               case 44 -> 1;
               case 45 -> 56;
               case 46 -> 57;
               case 47 -> 8;
               case 48 -> 4;
               case 49 -> 12;
               case 50 -> 61;
               case 51 -> 33;
               case 52 -> 35;
               case 53 -> 18;
               case 54 -> 52;
               case 55 -> 16;
               case 56 -> 58;
               case 57 -> 17;
               case 58 -> 46;
               case 59 -> 49;
               case 60 -> 7;
               case 61 -> 21;
               case 62 -> 36;
               default -> 9;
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

            k[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ -12503) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 113;
            case 1 -> 126;
            case 2 -> 206;
            case 3 -> 151;
            case 4 -> 105;
            case 5 -> 189;
            case 6 -> 101;
            case 7 -> 125;
            case 8 -> 66;
            case 9 -> 123;
            case 10 -> 110;
            case 11 -> 38;
            case 12 -> 196;
            case 13 -> 186;
            case 14 -> 246;
            case 15 -> 187;
            case 16 -> 158;
            case 17 -> 134;
            case 18 -> 2;
            case 19 -> 207;
            case 20 -> 72;
            case 21 -> 135;
            case 22 -> 29;
            case 23 -> 28;
            case 24 -> 156;
            case 25 -> 104;
            case 26 -> 143;
            case 27 -> 54;
            case 28 -> 162;
            case 29 -> 4;
            case 30 -> 159;
            case 31 -> 251;
            case 32 -> 198;
            case 33 -> 229;
            case 34 -> 48;
            case 35 -> 180;
            case 36 -> 69;
            case 37 -> 130;
            case 38 -> 224;
            case 39 -> 44;
            case 40 -> 150;
            case 41 -> 86;
            case 42 -> 227;
            case 43 -> 153;
            case 44 -> 1;
            case 45 -> 35;
            case 46 -> 209;
            case 47 -> 182;
            case 48 -> 50;
            case 49 -> 197;
            case 50 -> 22;
            case 51 -> 161;
            case 52 -> 65;
            case 53 -> 154;
            case 54 -> 234;
            case 55 -> 77;
            case 56 -> 13;
            case 57 -> 71;
            case 58 -> 42;
            case 59 -> 16;
            case 60 -> 202;
            case 61 -> 210;
            case 62 -> 7;
            case 63 -> 62;
            case 64 -> 36;
            case 65 -> 230;
            case 66 -> 217;
            case 67 -> 127;
            case 68 -> 30;
            case 69 -> 252;
            case 70 -> 106;
            case 71 -> 226;
            case 72 -> 52;
            case 73 -> 194;
            case 74 -> 245;
            case 75 -> 80;
            case 76 -> 3;
            case 77 -> 164;
            case 78 -> 117;
            case 79 -> 205;
            case 80 -> 99;
            case 81 -> 9;
            case 82 -> 155;
            case 83 -> 228;
            case 84 -> 45;
            case 85 -> 241;
            case 86 -> 0;
            case 87 -> 139;
            case 88 -> 83;
            case 89 -> 41;
            case 90 -> 116;
            case 91 -> 174;
            case 92 -> 163;
            case 93 -> 188;
            case 94 -> 203;
            case 95 -> 39;
            case 96 -> 131;
            case 97 -> 192;
            case 98 -> 124;
            case 99 -> 255;
            case 100 -> 129;
            case 101 -> 200;
            case 102 -> 81;
            case 103 -> 98;
            case 104 -> 92;
            case 105 -> 34;
            case 106 -> 46;
            case 107 -> 74;
            case 108 -> 75;
            case 109 -> 195;
            case 110 -> 89;
            case 111 -> 14;
            case 112 -> 70;
            case 113 -> 231;
            case 114 -> 18;
            case 115 -> 177;
            case 116 -> 250;
            case 117 -> 183;
            case 118 -> 235;
            case 119 -> 172;
            case 120 -> 225;
            case 121 -> 57;
            case 122 -> 221;
            case 123 -> 78;
            case 124 -> 253;
            case 125 -> 236;
            case 126 -> 84;
            case 127 -> 211;
            case 128 -> 199;
            case 129 -> 233;
            case 130 -> 165;
            case 131 -> 223;
            case 132 -> 119;
            case 133 -> 73;
            case 134 -> 213;
            case 135 -> 120;
            case 136 -> 239;
            case 137 -> 157;
            case 138 -> 237;
            case 139 -> 102;
            case 140 -> 88;
            case 141 -> 93;
            case 142 -> 240;
            case 143 -> 95;
            case 144 -> 12;
            case 145 -> 27;
            case 146 -> 26;
            case 147 -> 58;
            case 148 -> 33;
            case 149 -> 108;
            case 150 -> 68;
            case 151 -> 179;
            case 152 -> 191;
            case 153 -> 243;
            case 154 -> 51;
            case 155 -> 144;
            case 156 -> 148;
            case 157 -> 145;
            case 158 -> 170;
            case 159 -> 79;
            case 160 -> 96;
            case 161 -> 85;
            case 162 -> 31;
            case 163 -> 20;
            case 164 -> 166;
            case 165 -> 204;
            case 166 -> 185;
            case 167 -> 76;
            case 168 -> 64;
            case 169 -> 201;
            case 170 -> 178;
            case 171 -> 11;
            case 172 -> 6;
            case 173 -> 214;
            case 174 -> 171;
            case 175 -> 168;
            case 176 -> 10;
            case 177 -> 146;
            case 178 -> 248;
            case 179 -> 17;
            case 180 -> 181;
            case 181 -> 109;
            case 182 -> 140;
            case 183 -> 147;
            case 184 -> 128;
            case 185 -> 53;
            case 186 -> 114;
            case 187 -> 142;
            case 188 -> 47;
            case 189 -> 238;
            case 190 -> 218;
            case 191 -> 5;
            case 192 -> 55;
            case 193 -> 160;
            case 194 -> 190;
            case 195 -> 254;
            case 196 -> 149;
            case 197 -> 21;
            case 198 -> 219;
            case 199 -> 97;
            case 200 -> 167;
            case 201 -> 32;
            case 202 -> 133;
            case 203 -> 249;
            case 204 -> 193;
            case 205 -> 8;
            case 206 -> 121;
            case 207 -> 115;
            case 208 -> 40;
            case 209 -> 132;
            case 210 -> 67;
            case 211 -> 141;
            case 212 -> 23;
            case 213 -> 138;
            case 214 -> 56;
            case 215 -> 112;
            case 216 -> 25;
            case 217 -> 94;
            case 218 -> 122;
            case 219 -> 19;
            case 220 -> 169;
            case 221 -> 43;
            case 222 -> 15;
            case 223 -> 215;
            case 224 -> 173;
            case 225 -> 247;
            case 226 -> 37;
            case 227 -> 87;
            case 228 -> 175;
            case 229 -> 63;
            case 230 -> 244;
            case 231 -> 24;
            case 232 -> 103;
            case 233 -> 82;
            case 234 -> 176;
            case 235 -> 111;
            case 236 -> 216;
            case 237 -> 242;
            case 238 -> 184;
            case 239 -> 222;
            case 240 -> 91;
            case 241 -> 60;
            case 242 -> 90;
            case 243 -> 212;
            case 244 -> 118;
            case 245 -> 136;
            case 246 -> 208;
            case 247 -> 232;
            case 248 -> 59;
            case 249 -> 107;
            case 250 -> 100;
            case 251 -> 152;
            case 252 -> 49;
            case 253 -> 61;
            case 254 -> 137;
            default -> 220;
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

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'D' && var6 != 242 && var6 != 'b' && var6 != 234) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'C') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'a') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'D') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 242) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'b') {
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

   public static void b() {
      j[0] = "^V0h(cR^1#akNV3h\u0005\u007fRW\u0018**aXW)";
      j[1] = "&8E\t\b%*0DBA-68F\t%9*9gE\u0005/&#";
      j[2] = "V,\"#/mX%e+(v\u0015$(j1VO&8\u0018~H\b\u0004z\b4Emqz\u001f6fx\b4('iP8e\r\u007fQp\u000bJ%\u0010z_+I\u0018?Ol(o74Aa+V}/fR$9\f)lu1K\u001c#i\u0002\nF+\u0011Xjza\u0002\u0010cm.E\u0005\u0017`j{>\u000btuM\u0000y7 ";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "}@D\u0002F\rvOUM;\u0015eH\\\u0004";
      j[6] = "q\\\u00074\u0004szS\u0016{djv_\u0014'";
      j[7] = "2|7EG\u001e,t-\n \u001f=o P\u0006\u0019";
      j[8] = boolean.class;
      k[8] = "java/lang/Boolean";
      j[9] = "\"\u001fRqa<,\u0016\u0015yf'a\u0017X8R<:\u0013)Zc+~\u0002\u0004zx\u0011\f\f)K@g\u0000\u001e$~;\"5KJso7\u001b78xe`{\u0010.xD\u001c'\b\u001eH[+\u0015 \byi\u0017\u001f\u000fMTpey )ir6\u000b\u000b7^O)-.,dAa\u0001;\u001fne)y31ZY$\u001e\u000e\u001d[E";
      j[10] = "j-o4-3d$(<*()%e}\u0011\u0011}\u001d#-7e2\u0002*\u0017\u0017$e \u0016\n0\n?\r%k-\u001ea~9\u0001 4d\u0005\u000b  (D}\u0007#\"\u0005}+\u0014\u0017'\u0015N\u0000\u0003\u0012+\u0011w\u0011#>.=~\u0002x*q0m=\u0016\u0003\u0001\u001eM\u0001\u0006j\u0007\u0018E,\u000fa\u0017?4\u0002w\u001e&85q. <";
      j[11] = "\u0014BR/\u0016B\u001aK\u0015'\u0011YWJXfFd1B\u0014\t\u0018_\u0017`O\u0011Ha:pH7\fh8L\t\u0004%\u001bOJJ/M\u001e\u001c\u0010\u0018\u0018\u001cH=n\u0004\u000b&\u001c\u0010F8\u0013&T)\u0016\t\u0016\fB/\u001f\u0013z\u001ey@@2/8\u001f<e$rK^\t\u0017+'Ib1o\u0012\u0014&\u0014\u000ec\u001dp\u0018N\u001eP*25";
      j[12] = "rDF\rcElL\\B\u000e_tIU\u000f9YwK";
      j[13] = "\nJ;tl)\u0004C||k2IB1=P\u000b\u001dzwmv\u007fRe~WV>\u0005GBJq\u0010_jq+l\u0004\u0001\u0019mAa.\u0004b_`a2$\u001aScc\u001f\u001dL@Wf\u000f.gWRj\u000b\u0017vw~o'\u001ee,j0*\rZBC@\u0004-fR*F\u0002%K[!V%Te#^g\"U\u0016z`}b\n\u000b1cp?\u0000jM*W? [&Oi70\u001c-wm+\u0010\u0017AZr'\u0016\u001eW|l\t\u001ecT*op?nwo]\u000f\bJV*Kt?\u0017bL=*\u0003ILj5,QEb~7\u0012\r]t*I\u001e\u0002\u0018bL_\n\"jtct5QAV)]~0\u0016S!";
      j[14] = "\u0002=,^\"\f\t2=\u0011E\u000e\u001c9=Z~";
      j[15] = "_\u0004O\u0011\u0010hT\u000b^^qf_\u0000Z\u0004";
      j[16] = "w\u00001E\u001d*|\u000f \nq)r\r\"E]";
      j[17] = "gmw[phid0Sws$e}\u0012o7F}\u001fEnAAY\n\\AsGK\u001eBkF\\YapL6g[jAV`iI\u0014XKQ\\:=U.ryO\u001e\u000fhWRY.cz`gBiyhuor!_!`NX=rHsEn\u0017uVlxE\u001cRIOHc\u001fdM?Zk2Xt";
      j[18] = "Ilq\u00181=WdkWS!Py";
      j[19] = "?\u0002,\u0010\u0005K(\u001esj\u000b\u0018!!1\r\u001a\u00197\u0005:jY\u000f*\u0003{\u0011[\u0011 IKV\r\u0005<E7RR\u001a}ypU\u0006\u0016)\u00069P\u0002\u0019M";
      j[20] = "\"pD#kr|cX+Z+w{p-*7\u001e=D 9\"rnX0:K";
      j[21] = "R\u00105\u0016j\u001b\u0014\u000f8\u0012U\u001b\u0001\u0011\u001f\u0002$\u001e\r\u000b0ojD\rV?\u000e/\t\u0003T\\";
      j[22] = "\"~&-J#5byWDp<\u0005z,Jf`~x2@,Po<9Ke2g/9-'oa#3Rnje,W";
      j[23] = "wN\u001dC='\u007f]\u001d%+(az\bg?\"{t\u0019G).a3\u0001^#?z\f\u0016B|E";
      j[24] = "X\u001d'sE\u0012\u000b\u000e.a}\u0013\n\u0013\u001dr\u0012\u001d\u001c\u0013=n}L\u001f\u0013#}\u0014\u001b\u001c\u0014*\u001f";
      j[25] = "\u0013jG\u0004q\u000e\u0011tMNA\tOUG\u0001,\u000fcx[\u0013ANSvZN:LM|\u0010~";
      j[26] = "<LE.\u0016Dy\u0001K,u@/P\u001a{7w{MFy3i_Dgw$I`Dnr\u0010zjCE)'tc\u0019B_(Zq\u000e|e\u001a{r=VP7DMBGs\u0005^y1Yy\u0018N`$}e%X|%xz\bze\u0005hi\to|\u0018cW)`AF|k0HlCVk:\u007ffC}\u0015DHb\u001c\\*L\u001ae@$";
      j[27] = "_\u0007C;|\u001c\u0017\u0015\u0012+\u0007\u0004\u0007\u001dW?@\u0014nCNoz\u000bS\u0017R9fz_\u0007C;|\u001c\u0017\u0015\u0012+\u0007";
      j[28] = "U\u00121sm\u001e\u0010_?q\u000e\u001aF\u000e\n\u000eu\u00055Y,w\u007f6)g\u0001\u000bq\u0007:s2*t.!lo\u0002R4P\u001do\u0017`<WI\u001f\u00156\u0007[[\u001a:E\u0007Vp\u001dwc\rR\u0018\nvd\u0006SF)00\u0001$a\u001e,g\u0012\t\u0012h\u0018E?;N\u0012vB5-m\u0015\u0016t\u001e\rP*)1\u0001\u001b{\u001fH4\u001bW_!u`\u0007\u0001CPrjB\u0017Sm&v\u0014\u000b\"";
      j[29] = "20\u0011+Q\u0019t/\u001c/n\u0019a135\b\u0018m\">;\u000b\u001b\fv\u00035\u0014Fwt\u001d?^v";
      j[30] = "\u001f~\u0013'\u0019\u001bAm\u000f/(DN~\u001dDACEq\u0010xAML7a";
      j[31] = "kA9(\"Km\u0000c}]Ph\u0019}.\u001a@\u0001@r#>Gm\u0013n3=.kA9(\"Km\u0000c}]";
      j[32] = "MIrfy\u0014\u000e\u0003%?\u0017KX\u001f~\u0005^\u007fNI$4TT6wr\u0011-\u0011(r/\u0001[\u007f\u0012|V</~Eb. eS\u0006~smI\u00124~/3]~\u001drF$RO8J$\u0014)L0yV2hmK\rOgKN6rreVn4L|gie+qXlzc\u0015Ux\u0005/B;aY]eU\u0013IxbrIL3%9*S\u0005\u000eq%|Ot\b 9uJ\u000bA%=z.";
      j[33] = "\u0005cGu\u000bX@.Iwh\\\u0016\u007f\u001e'VBS/|%6\\T2t1\u0001_^k|!\u001aR\u007f\u0018Lv\u0005CZ\u0001|\u00038\u0002F\u0010])\u0002\u0007j\u001e\u001f\u0002T`y\u0016MpX}G\u000b_>0UZ8X\u0017\u0019\\|o\u001d\u007f\tSZ\u001dy3$Zq\u0010\u001a#\u001aWB\u0011\\\u0010)Zu\u0017O\u00017D]\u000f_NR]\u0007.Ws\u0006AQ2&s\u001aYY:J \u0006IZS";
      j[34] = "n\u001e]R Yy\u0002\u0002(.\np=@O?\u000bf\u0019K(|\u001d{\u001f\nS~\u0003qU:B{_w\u001a_D:\u0005\"e\u0001\u0017#\u0004x\u001aH\u0012'\u000b\u001c";
      j[35] = "(+\u001e.\u00018<+Ojmgom~*RX9{D|\u000fX($~[S[#\u0019QB\u0016f\u0013\u0007d\\\u0010l<=fs\"@\fq\u007f@\u0006b\u0002\u000fq{2r'zCW\rEy\u0010qh\u0016K8\u0007jL,k\u0019\nJt\u0012S\u001c<BT<m\u001c-\u001do \u007f|\u007fe~\u0010B$\u0003om&fy\u0001@\u0012\u001fy$;D-\be{A\u0018-\t`'>Q(\roC";
      j[36] = "\u0003I\u000e?\"n\u0014UQE,=\u001dj\u0013\"=<\u000bN\u0018E~*\u0016HY>|4\u001c\u0002i~>6\u000b\u0002\u0012| <A2Rz!3\u0015M\u001b\u007f%<q";
      j[37] = "uSg\u001c'l}\u0001`@_5-[k|d(#D6\u0007f6)\u000e\u0006";
      j[38] = "\u0005[h^\n\u001e\bGj\u00104A\u0012H|EHG\u0014%:\\FC_\u001cdOZKn";
   }

   public static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static InvalidIdentifierException b(InvalidIdentifierException var0) {
      return var0;
   }

   public static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = j[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = k[var2];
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
               j[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(1068253640883649L);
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
                     j[var2] = var17;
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
               var21 = f(1068253640883649L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = j[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(k[var2]);
            j[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field d(Class var0, String var1, Class var2) {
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11593;
      if (g[var3] == null) {
         g[var3] = (int)(f[var3] ^ var1);
      }

      return g[var3];
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = j[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = k[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               j[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     j[var2] = var11;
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
               var10 = f(1068253640883649L);
            }
         }
      }
   }

   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      b<"C">(this, var1, 2479839652004651L);
      Iterator var2 = b<"C">(
         (List)b<"C">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ,
            1693765415586452L
         ),
         2713579210894017L
      );

      while (b<"C">(var2, 1445048962941557L)) {
         ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var3 = (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)b<"C">(
            var2, 2171655256353890L
         );

         try {
            if (var3 instanceof VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR) {
               continue;
            }
         } catch (InvalidIdentifierException var5) {
            throw b(var5);
         }

         JsonObject var4 = new JsonObject();
         b<"C">(
            var4,
            b(-12504, 2053),
            b<"a">(b<"C">(b<"C">(var3, 1485708828782719L), a(3699, 2088859938143281978L), 2022913189744399L), 1961358673039879L),
            1361986654649870L
         );
         b<"C">(
            var4,
            b(-12503, 29412),
            b<"C">(b<"C">(b<"C">(b<"C">(var3, 1485708828782719L), 1831001085889995L), 2612572111685394L), 1824044639650747L),
            2555836775346800L
         );
         b<"C">(
            var4,
            b(-12501, -281),
            b<"a">(b<"C">(b<"C">(var3, 1485708828782719L), a(20567, 87896449929116959L), 2382678938437600L), 2234790702263853L),
            2459501601631222L
         );
         b<"C">(var1, b<"C">(var3, 2063774760386713L), var4, 1590722091799188L);
      }

      return var1;
   }

   public void fromJson(JsonElement var1) {
      b<"C">(
         wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf.m$$urlp8zak6sgmAMc2ctdG4dOGVUBLKZb1qa9MIVhqvjZ7Q3xeQUIgIWVAximw2eGIdLS0emhil4NhaPxSYaeaypqZndM8Ic2go,
         b<"C">(var1, 1656411427291911L),
         a(18839, 1372507433746359516L),
         2257184477765574L
      );
      super.fromJson(var1);
   }

   public static String m$$ZN6DBNkHHHU8VYYpDgpglhwbyASZUKC6PtGkhB4HfmWtN5lAyajpRonZBOn4cHCzmVYuVnxjAuNwxKP7M160eJgRWIkGHdeW0(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{67, 114, -26, -105, 64, 73, 13, -124};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
