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
import me.mioclient.m..CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm;
import me.mioclient.m..EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6;
import me.mioclient.m..VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf;
import net.minecraft.util.InvalidIdentifierException;

enum m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$1 {
   public static final String[] c;
   public static final String[] d;
   public static final long[] f;
   public static final Integer[] g;
   public static final Object[] j = new Object[36];
   public static final String[] k = new String[36];

   public m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$1(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      b();
      String[] var13 = new String[2];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2<"dBCewg8ZXWI9ueNAyx9J",1635068097>())
         .length();
      char var9 = '\b';
      int var8 = -1;

      while (true) {
         char[] var10002;
         label56: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 90;
            var10002 = var10003;
            int var17 = var10004;
            byte var32;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var32 = 90;
               var10006 = var14;
            } else {
               var27 = 90;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label56;
               }

               var10005 = var10003;
               var32 = 90;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var32 ^ switch (var14 % 7) {
                  case 0 -> 15;
                  case 1 -> 10;
                  case 2 -> 115;
                  case 3 -> 73;
                  case 4 -> 72;
                  case 5 -> 50;
                  default -> 74;
               });
               var14++;
               if (var27 == 0) {
                  var10006 = var27;
                  var10005 = var10002;
                  var32 = var27;
               } else {
                  if (var17 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var32 = var27;
                  var10006 = var14;
               }
            }
         }

         String var29 = new String(var10002).intern();
         int var19 = -1;
         var13[var11++] = var29;
         if ((var8 += var9) >= var12) {
            c = var13;
            d = new String[2];
            long var0 = 4401103254593627860L;
            long[] var6 = new long[4];
            int var3 = 0;
            String var4;
            int var5 = (var4 = (String).m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2<"8I2hTLK6iglxNPCn2zJa",1261020095>())
               .length();
            byte var2 = 0;

            label40:
            while (true) {
               var19 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var19, var2)
                  .getBytes(
                     (String).m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2<"TCEidnZUceOvD2P1TjSN",920103251>()
                  );
               long[] var10000 = var6;
               var19 = var3++;
               long var25 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var30 = -1;

               while (true) {
                  long var37 = var25 ^ var0;
                  switch (var30) {
                     case 0:
                        var10000[var19] = var37;
                        if (var2 >= var5) {
                           f = var6;
                           g = new Integer[4];
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var5 = (var4 = (String).m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2<"iiJxd4tdc3sYqAcknUvH",1400544562>())
                           .length();
                        var2 = 0;
                  }

                  byte var22 = var2;
                  var2 += 8;
                  var7 = var4.substring(var22, var2)
                     .getBytes(
                        (String).m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2<"0GeGprUGxEgbCE176MrV",182000072>()
                     );
                  var10000 = var6;
                  var19 = var3++;
                  var25 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var30 = 0;
               }
            }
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
               case 0 -> 8;
               case 1 -> 60;
               case 2 -> 55;
               case 3 -> 21;
               case 4 -> 23;
               case 5 -> 2;
               case 6 -> 49;
               case 7 -> 29;
               case 8 -> 50;
               case 9 -> 37;
               case 10 -> 14;
               case 11 -> 31;
               case 12 -> 51;
               case 13 -> 32;
               case 14 -> 46;
               case 15 -> 56;
               case 16 -> 42;
               case 17 -> 30;
               case 18 -> 18;
               case 19 -> 11;
               case 20 -> 17;
               case 21 -> 20;
               case 22 -> 39;
               case 23 -> 6;
               case 24 -> 22;
               case 25 -> 58;
               case 26 -> 25;
               case 27 -> 63;
               case 28 -> 36;
               case 29 -> 45;
               case 30 -> 48;
               case 31 -> 33;
               case 32 -> 19;
               case 33 -> 24;
               case 34 -> 44;
               case 35 -> 53;
               case 36 -> 4;
               case 37 -> 43;
               case 38 -> 3;
               case 39 -> 27;
               case 40 -> 16;
               case 41 -> 26;
               case 42 -> 5;
               case 43 -> 62;
               case 44 -> 59;
               case 45 -> 7;
               case 46 -> 9;
               case 47 -> 34;
               case 48 -> 41;
               case 49 -> 28;
               case 50 -> 10;
               case 51 -> 12;
               case 52 -> 61;
               case 53 -> 47;
               case 54 -> 35;
               case 55 -> 54;
               case 56 -> 38;
               case 57 -> 15;
               case 58 -> 40;
               case 59 -> 0;
               case 60 -> 57;
               case 61 -> 1;
               case 62 -> 13;
               default -> 52;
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
      int var2 = (var0 ^ -29050) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 45;
            case 1 -> 83;
            case 2 -> 199;
            case 3 -> 235;
            case 4 -> 70;
            case 5 -> 90;
            case 6 -> 250;
            case 7 -> 209;
            case 8 -> 239;
            case 9 -> 147;
            case 10 -> 165;
            case 11 -> 217;
            case 12 -> 225;
            case 13 -> 150;
            case 14 -> 66;
            case 15 -> 68;
            case 16 -> 167;
            case 17 -> 212;
            case 18 -> 56;
            case 19 -> 18;
            case 20 -> 230;
            case 21 -> 185;
            case 22 -> 37;
            case 23 -> 100;
            case 24 -> 190;
            case 25 -> 232;
            case 26 -> 119;
            case 27 -> 201;
            case 28 -> 87;
            case 29 -> 127;
            case 30 -> 30;
            case 31 -> 144;
            case 32 -> 254;
            case 33 -> 28;
            case 34 -> 141;
            case 35 -> 62;
            case 36 -> 195;
            case 37 -> 122;
            case 38 -> 3;
            case 39 -> 17;
            case 40 -> 145;
            case 41 -> 85;
            case 42 -> 39;
            case 43 -> 103;
            case 44 -> 88;
            case 45 -> 53;
            case 46 -> 181;
            case 47 -> 197;
            case 48 -> 117;
            case 49 -> 102;
            case 50 -> 244;
            case 51 -> 226;
            case 52 -> 200;
            case 53 -> 219;
            case 54 -> 61;
            case 55 -> 249;
            case 56 -> 143;
            case 57 -> 4;
            case 58 -> 74;
            case 59 -> 160;
            case 60 -> 116;
            case 61 -> 32;
            case 62 -> 180;
            case 63 -> 80;
            case 64 -> 15;
            case 65 -> 134;
            case 66 -> 27;
            case 67 -> 5;
            case 68 -> 115;
            case 69 -> 184;
            case 70 -> 22;
            case 71 -> 43;
            case 72 -> 57;
            case 73 -> 162;
            case 74 -> 79;
            case 75 -> 98;
            case 76 -> 139;
            case 77 -> 23;
            case 78 -> 55;
            case 79 -> 175;
            case 80 -> 193;
            case 81 -> 6;
            case 82 -> 65;
            case 83 -> 104;
            case 84 -> 252;
            case 85 -> 246;
            case 86 -> 210;
            case 87 -> 205;
            case 88 -> 191;
            case 89 -> 130;
            case 90 -> 75;
            case 91 -> 131;
            case 92 -> 223;
            case 93 -> 196;
            case 94 -> 154;
            case 95 -> 218;
            case 96 -> 251;
            case 97 -> 1;
            case 98 -> 54;
            case 99 -> 0;
            case 100 -> 182;
            case 101 -> 20;
            case 102 -> 41;
            case 103 -> 7;
            case 104 -> 69;
            case 105 -> 91;
            case 106 -> 174;
            case 107 -> 124;
            case 108 -> 81;
            case 109 -> 78;
            case 110 -> 35;
            case 111 -> 29;
            case 112 -> 31;
            case 113 -> 106;
            case 114 -> 123;
            case 115 -> 126;
            case 116 -> 110;
            case 117 -> 47;
            case 118 -> 156;
            case 119 -> 198;
            case 120 -> 183;
            case 121 -> 136;
            case 122 -> 148;
            case 123 -> 216;
            case 124 -> 247;
            case 125 -> 224;
            case 126 -> 159;
            case 127 -> 231;
            case 128 -> 60;
            case 129 -> 152;
            case 130 -> 107;
            case 131 -> 214;
            case 132 -> 114;
            case 133 -> 245;
            case 134 -> 157;
            case 135 -> 248;
            case 136 -> 177;
            case 137 -> 234;
            case 138 -> 93;
            case 139 -> 84;
            case 140 -> 227;
            case 141 -> 77;
            case 142 -> 203;
            case 143 -> 44;
            case 144 -> 236;
            case 145 -> 206;
            case 146 -> 46;
            case 147 -> 166;
            case 148 -> 238;
            case 149 -> 94;
            case 150 -> 40;
            case 151 -> 26;
            case 152 -> 73;
            case 153 -> 208;
            case 154 -> 207;
            case 155 -> 135;
            case 156 -> 237;
            case 157 -> 97;
            case 158 -> 173;
            case 159 -> 14;
            case 160 -> 176;
            case 161 -> 213;
            case 162 -> 19;
            case 163 -> 171;
            case 164 -> 125;
            case 165 -> 25;
            case 166 -> 82;
            case 167 -> 228;
            case 168 -> 240;
            case 169 -> 86;
            case 170 -> 111;
            case 171 -> 140;
            case 172 -> 99;
            case 173 -> 16;
            case 174 -> 34;
            case 175 -> 113;
            case 176 -> 132;
            case 177 -> 142;
            case 178 -> 192;
            case 179 -> 101;
            case 180 -> 220;
            case 181 -> 12;
            case 182 -> 72;
            case 183 -> 48;
            case 184 -> 242;
            case 185 -> 151;
            case 186 -> 13;
            case 187 -> 163;
            case 188 -> 149;
            case 189 -> 36;
            case 190 -> 178;
            case 191 -> 215;
            case 192 -> 108;
            case 193 -> 38;
            case 194 -> 92;
            case 195 -> 168;
            case 196 -> 49;
            case 197 -> 95;
            case 198 -> 222;
            case 199 -> 11;
            case 200 -> 138;
            case 201 -> 255;
            case 202 -> 172;
            case 203 -> 105;
            case 204 -> 8;
            case 205 -> 186;
            case 206 -> 64;
            case 207 -> 89;
            case 208 -> 229;
            case 209 -> 2;
            case 210 -> 153;
            case 211 -> 33;
            case 212 -> 253;
            case 213 -> 179;
            case 214 -> 188;
            case 215 -> 204;
            case 216 -> 164;
            case 217 -> 52;
            case 218 -> 71;
            case 219 -> 118;
            case 220 -> 24;
            case 221 -> 128;
            case 222 -> 170;
            case 223 -> 21;
            case 224 -> 121;
            case 225 -> 187;
            case 226 -> 50;
            case 227 -> 133;
            case 228 -> 109;
            case 229 -> 51;
            case 230 -> 76;
            case 231 -> 58;
            case 232 -> 42;
            case 233 -> 120;
            case 234 -> 96;
            case 235 -> 63;
            case 236 -> 129;
            case 237 -> 158;
            case 238 -> 155;
            case 239 -> 59;
            case 240 -> 221;
            case 241 -> 9;
            case 242 -> 211;
            case 243 -> 10;
            case 244 -> 194;
            case 245 -> 189;
            case 246 -> 243;
            case 247 -> 233;
            case 248 -> 169;
            case 249 -> 202;
            case 250 -> 161;
            case 251 -> 112;
            case 252 -> 241;
            case 253 -> 67;
            case 254 -> 146;
            default -> 137;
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
         if (var6 != 'G' && var6 != 198 && var6 != 'k' && var6 != 218) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 213) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 199) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'G') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 198) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'k') {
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
      j[0] = "CZCM\u0018\u001bORB\u0006Q\u0013SZ@M5\u0007O[k\u000f\u001a\u0019E[Z";
      j[1] = "*\u0003*~P.&\u000b+5\u0019&:\u0003)~}2&\u0002\b2]$*\u0018";
      j[2] = "1\u0000!~~y?\tfvybr\b+7`B(\n;E/\\o(yUeQ\n]yBgr\u001f$7uv}7\u0014fP.E\u0017'IxAn8\u0007JEn[\u000b\u0004ljeU\u0006\u0007U ~r5\b:Qxx\u0012\u001dHAr}e&Ev@L\rVb_Aw\n\u0002FXFt\rW=V%a*,zjq";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "/Q|^\u0002m1Yf\u0011el BkKCj";
      j[6] = boolean.class;
      k[6] = "java/lang/Boolean";
      j[7] = "OP?w\u0018\bAYx\u007f\u001f\u0013\fX5>AUjCbK\u001e3TY\u007fc\u00155t|F)G#mS'S\u0019\tmSx~%W\u001amfk\u0016#reR@C0VRz\u007f\u0012\u0012\u0015\u0007)M\u0016\u0013vX(\"\u0010\u0016\u001bS[I\"3wb_N?6JX}]D\t\u0014FV}@?ICH/:Sf\\CU\u0000";
      j[8] = "t*$RhWz#cZoL7\".\u001bl_sxfpFR{!ZTf}T.h~dTQ;[wiTW\u001cAR5J[xoOQW~%LYlPz\u000bYN4|v'<iR\u0001!\u000bdl9Rn\u001b\u007f\bg\t ~NPH\flyx[iKj7{GU^l\rDNYAP,cy4";
      j[9] = "uNO\u007f\u0014>{G\bw\u0013%6FE6'>mB4T\u0016))S\u0019t\r\u0013[]4E5eWO9pN b\u001aW}\u001a5Lf%v\u0010b,A3v1\u001epY\u0003F.)Bq\u0015w\u001c\u0015H^PZ\u0005g.q4g\u00074\\Z*P:+z\u007f1j4cVj\u0002`\u0010+.b,T,&I_\u0000U0";
      j[10] = "~^\u001f@U\u0005uQ\u000e\u000f(\u001dfV\u0007F";
      j[11] = "\u0014>\u0014e%v\u001a7Sm\"mW6\u001e,uP1>RC+k\u0017\u001c\t[{U:\f\u000e}?\\80ON\u0016/O6\fe~*\u001cl^R/|=\u0012BA\u0015(\u0010:~Y\u0015`)jO\\?v/cU0-M@<te\u000b+<\u0019b8xj\tkmmzV1\u0013T^\u0015 \u000e\u001f[:+z\u001e,lx\u0006";
      j[12] = "\u0002\u001d\b<$*\u001c\u0015\u0012sI0\u0004\u0010\u001b>~6\u0007\u0012";
      j[13] = "\u0006@?IL\u0002\u0018H%\u0006.\u001e\u001fU";
      j[14] = "Z;g&\tBQ4vihLZ?r3";
      j[15] = "\b\u0001HqO!\u0003\u000eY>#\"\r\f[q\u000f";
      j[16] = "r_\u0012[!\u0015|VUS&\u000e1W\u0018\u0012*\u0019(BIPx\u000f*MzY,2jKx[\u0004\u0000Ku{@|?L\u0003mp\u00196']hg\u00072[@JB \u000fH\fr\u0002#\u0000PS\u007f\u0007\u0019\u001bMHdb\u001e\u0019&_\u000fy\u000b\u0012ykQR\u0002\bno\u000e\u0001\"\u0000whzu9\u001bl\ntq<?eJ\rn{";
      j[17] = "w(/EV;y!hMQ 4 %\fIdV8G[H\u0012Q\u001cRBg W\u000eF\\M\u0015L\u001c9njew\u001e2_p3y\fLFm\u0002L\u007feK\b!i\nF\u0011N\u0004B\u001cv}\\3w\u00071gN&\u007f7yA\u00073^\u001deln U+Okp?h\u0000DLo\u001cX&GzklJ.jFR";
      j[18] = "Z\u0002E!\u0002y\bXW\"a\"\u000fBqs\u0011>f\u0005\\/\u001b?\u000bWG \u001eB";
      j[19] = "\rP\u001ekF$A^V885VcTn^IVNS2H#K\u0011T\t";
      j[20] = "\u0016\u0001\u0010\u0018\u0005zSY@\u0015~|\u0004\u0016p\"\u0013SIkw50(\u0012ARG=ay\\JD<[zeP\u0014\fVJpvG2u\u0019a`'\u001e%qe\u007f\u0007\fia{E+C@P\u0001k&,~W@Q\u0018=|\u0010^L=0(zsJ\u0018\u0013i\u0019b\u00158\u000fTvWI\u0016!#IVKK\u0007[eS\u001e{DtL\u0006BEOdQ^.G\u0015(RGC\u0015\u000e'W:";
      j[21] = "W77[0\u0000\u000e#nZ\f\u000f\u0012\u00074Rc\n\u00047S\u0001g_\u0013&>S|P\u0016[";
      j[22] = "e/vr)2:j3qV<0xN,401x-h;*=\u0014)|*n,~4#-Ugx<*l,g\u007f,kV";
      j[23] = "\u001f\u0006(\f\tW\u0002Y/7\u0016P\u0004 /u\u0002Z\u001e.>U\u0014V\u0004im\fA\\\u0007\u000e2I\u0004_x";
      j[24] = "Xn+EP6[)t\u001c0+\nhML_%\u001chmP0t\u001ax+YYt\u0019~r!";
      j[25] = "D\u001b\tBD\f\u0001CYO?\nV\fkY\u0002V?A{oc\u0004\u001d{uKB5 esLY\u0010(y[K\u0004*7AXE\u0003\r \u001a{yGSJM\tjN #jqCe\u001e\u0004\u007f{k\u0007\u0002\u0003An^N\u0013GoJlD\u0010'R\u0007\u001f[,\u0010\u001fWBXSBj\u0006de\u000b\u0011RX|O\u00123c\u0007!\u0005\u0002\u001e\u001c[\u001f\u000e\u0012\u0003D7\u001dT^\u0000]ZOOQ\u0005 ";
      j[26] = "0\r8\fv)i\u0019a\rJ(c\u001d\u0017\r,)o\u000e\u001a\u0003/*\u000e^>\u000f'+m\u001a1\u0015+G";
      j[27] = "q\u0004d\u001eQ+yZ$K-\"dGD3p7\u0006\u0007\u007f)N6\u0013\u0004QH\u0010\u001c\u0015\u000e*<P\ntPU\u0016J\u0016$\u0017}8A\u0019\u0003:HEW\u0015\u00176H0Dz\r\n!\u0010F\u001c\u000f\u0017eMD\u0019t\u001bz8]<\t\u000fk'C*-:[\u0012])$\u0000&\tB'\n\u0014[2@x\r&DKk)\u0014$Eu\u0014|p\ne\u0012K95\t\u001aO@#t\u0007$DP>,k!\u0019_~r\u0012!\u001eO?H";
      j[28] = ")D)Xx\nl\u001cyU\u0003\u0006z\u0003\\\\e\u0007v\u0010QRf\u0004\u0017@u^n\u0005t\u0004zDbi";
      j[29] = "d\u001cnGW1=\b7Fk07\fPL\u0004>!\fpPke7\u00146MUn'\tn!Z49\u0014qN\b`!\f\n";
      j[30] = "m2MD>!?h_G]|<yC{4p(oR\u00077$io?";
      j[31] = "t\u00067\u0002$V~\t6\fNRt\u0001t\r\tB\u001dYbQ4Qp\u000by^1,t\u00067\u0002$V~\t6\fN";
      j[32] = "\u0006'\u0007\u000e$J\n(R\u0012^W@oM\u001f/]!\u0013\u00048/}\u0010xa\u0006'mWsY\u0002;M\\\u001ft\u001d7KU\tR\u0003\u0019C(\n\u0004\u0000`b%)A2\u001fU\u0001\b\u0004$db\\<bR:^\u0002\u0012DZ<\f\u000e<PX\u0002P\u0016*\u0004&\u000e_S<b0\u001a\u007f!*M\u001b%\f\n\b\u00072nm]\r\u000fbg\tT\"@\u00058L\u0011!?^5\u0003\u0016>R\f.\f\u0013C";
      j[33] = "E\\U\u0006WJ\u001a\u0019\u0010\u0005(D\u0010\u000b5\u001dOU\u0011\u001d\u0011\u0016(\u0012\u001e\u0002\u0000\u000bKV\u0011\u0018\fgANB\u0005\u0007\u001dKAC\u000bm\\D_E]\u0014\\CO\u0004g";
      j[34] = "2R\u0011;K\u001deYN$tFuN}lKy#XG:\u0016y2\u0007}\u001dJz9:R\u0004\u000fG\t$g\u001a\tM&\u001ee5;a\u0016R|\u0006\u001fC\u0018,r=+S=Y@\u0011\u0014dc3r.\u000fj\"$i\n5J\u0003)I2\u000br\u0006\u001fA\u0012%L\u0006\u000e\u001e)9^f\\f8\tc> l+?Gc\"CTM\u0018a\u0003_3\u0012]$\u0000 o\u0018Q`XYo\u001fA!b";
      j[35] = "\u0003\u0016-R\u001e\u0017QB5Je\u0019N\u00104_\u0019\u001fH}r\r\u0017GQF W\u0005D2";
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
            "me/mioclient/m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$1"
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
               var21 = f(1048720205682743L);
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
               var21 = f(1048720205682743L);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5287;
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
               var10 = f(1048720205682743L);
            }
         }
      }
   }

   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      b<"Õ">(this, var1, 2441442161499497L);
      Iterator var2 = b<"Õ">(
         (List)b<"Õ">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ,
            1756183320360964L
         ),
         2478505809067260L
      );

      while (b<"Õ">(var2, 1271261379133666L)) {
         ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var3 = (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)b<"Õ">(
            var2, 2120042504765630L
         );

         try {
            if (var3 instanceof VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR) {
               continue;
            }
         } catch (InvalidIdentifierException var9) {
            throw b(var9);
         }

         try {
            if (var3 instanceof EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6) {
               continue;
            }
         } catch (InvalidIdentifierException var8) {
            throw b(var8);
         }

         JsonObject var4 = new JsonObject();
         b<"Õ">(var4, b(-29049, -1190), b<"Ç">(b<"Õ">(var3, 1527226539254181L), 2195791590271280L), 2339759370180016L);
         JsonObject var5 = new JsonObject();
         Iterator var6 = b<"Õ">(b<"Õ">(var3, a(25317, 8358583828244526659L), 2071247797355902L), 2478505809067260L);

         while (b<"Õ">(var6, 1271261379133666L)) {
            mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 var7 = (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)b<"Õ">(
               var6, 2120042504765630L
            );
            if (!(var7 instanceof CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm)
               && !b<"Õ">(var7, a(14993, 2053606941417549366L), 1422409272001958L)) {
               try {
                  if (b<"Õ">(var7, a(12182, 5291117035810863923L), 1794140592135917L)) {
                     continue;
                  }
               } catch (InvalidIdentifierException var11) {
                  throw b(var11);
               }

               b<"Õ">(var5, b<"Õ">(var7, 2034553283173519L), b<"Õ">(var7, 1366576071256548L), 1597133527862811L);
            }
         }

         try {
            if (!b<"Ç">(var5, 2261524387743473L)) {
               b<"Õ">(var4, b(-29050, 29820), var5, 1597133527862811L);
            }
         } catch (InvalidIdentifierException var10) {
            throw b(var10);
         }

         b<"Õ">(var1, b<"Õ">(var3, 1884606985371274L), var4, 1597133527862811L);
      }

      return var1;
   }

   public void fromJson(JsonElement var1) {
      b<"Õ">(
         wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf.m$$urlp8zak6sgmAMc2ctdG4dOGVUBLKZb1qa9MIVhqvjZ7Q3xeQUIgIWVAximw2eGIdLS0emhil4NhaPxSYaeaypqZndM8Ic2go,
         b<"Õ">(var1, 1663288640916701L),
         a(7883, 1798669757044525679L),
         1925765225196158L
      );
      super.fromJson(var1);
   }

   public static String m$$siPXpNXqYE5dymzmSBNKsjLmEWazNVSR7zxwyT4clPsanxxHpDFjWj7VCa4uOAvqMuLKscXVgjGeeSdSPZoNcvwR90NSy9sv2(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{100, 15, -73, -47, 86, 61, 10, -106, 63, -79, -47, -59, -79, -100, 64};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
