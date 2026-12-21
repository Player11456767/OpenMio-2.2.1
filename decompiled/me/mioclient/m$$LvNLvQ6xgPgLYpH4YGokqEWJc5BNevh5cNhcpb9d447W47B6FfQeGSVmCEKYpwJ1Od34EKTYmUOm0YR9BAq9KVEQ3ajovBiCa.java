package me.mioclient;

import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..kNEGcrz1kHDXQgy2b1kwkUs7oKrlyxckaDo0nEhwzIGkjMZG8Ue4KR3yAsShfnaS7O8uf0T5xHr3PRwlUCxuJ7SHTQZEnAQwJ;
import me.mioclient.m..IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.util.Formatting;

public class m$$LvNLvQ6xgPgLYpH4YGokqEWJc5BNevh5cNhcpb9d447W47B6FfQeGSVmCEKYpwJ1Od34EKTYmUOm0YR9BAq9KVEQ3ajovBiCa
   extends kNEGcrz1kHDXQgy2b1kwkUs7oKrlyxckaDo0nEhwzIGkjMZG8Ue4KR3yAsShfnaS7O8uf0T5xHr3PRwlUCxuJ7SHTQZEnAQwJ {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] k;
   public static final Integer[] l;
   public static final Object[] o = new Object[52];
   public static final String[] p = new String[52];

   public m$$LvNLvQ6xgPgLYpH4YGokqEWJc5BNevh5cNhcpb9d447W47B6FfQeGSVmCEKYpwJ1Od34EKTYmUOm0YR9BAq9KVEQ3ajovBiCa() {
      super(c(5908, -31971));
      f<"p">(this, new String[]{c(5905, -20605)}, 2351780603711277L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var17 = new String[12];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"8zktWg6Ttf5obk5NBOje",604731695>())
         .length();
      char var13 = 15;
      int var21 = -1;

      label70:
      while (true) {
         byte var10000 = 52;
         String var10001 = var14.substring(++var21, var21 + var13);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var45 = var10001.toCharArray();
               int var10004 = var45.length;
               int var18 = 0;
               byte var48 = var10000;
               var38 = var45;
               int var28 = var10004;
               byte var55;
               char[] var61;
               int var10006;
               if (var10004 <= 1) {
                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               } else {
                  var48 = var10000;
                  var28 = var10004;
                  if (var10004 <= var18) {
                     break label65;
                  }

                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               }

               while (true) {
                  var61[var10006] = (char)(var61[var10006] ^ var55 ^ switch (var18 % 7) {
                     case 0 -> 19;
                     case 1 -> 34;
                     case 2 -> 90;
                     case 3 -> 37;
                     case 4 -> 62;
                     case 5 -> 71;
                     default -> 73;
                  });
                  var18++;
                  if (var48 == 0) {
                     var10006 = var48;
                     var61 = var38;
                     var55 = var48;
                  } else {
                     if (var28 <= var18) {
                        break;
                     }

                     var61 = var38;
                     var55 = var48;
                     var10006 = var18;
                  }
               }
            }

            String var50 = new String(var38).intern();
            switch (var10002) {
               case 0:
                  var17[var15++] = var50;
                  if ((var21 += var13) >= var16) {
                     e = var17;
                     f = new String[12];
                     long var4 = 9078306637262272480L;
                     long[] var10 = new long[12];
                     int var7 = 0;
                     String var8;
                     int var9 = (var8 = (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"ZIabav9u6y7cX9NBhGB7",2004236280>())
                        .length();
                     byte var6 = 0;

                     label44:
                     while (true) {
                        byte var30 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var30, var6)
                           .getBytes(
                              (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"c4MPyL2TTOPRCSanK9wr",164620757>()
                           );
                        long[] var23 = var10;
                        int var31 = var7++;
                        long var42 = (var11[0] & 255L) << 56
                           | (var11[1] & 255L) << 48
                           | (var11[2] & 255L) << 40
                           | (var11[3] & 255L) << 32
                           | (var11[4] & 255L) << 24
                           | (var11[5] & 255L) << 16
                           | (var11[6] & 255L) << 8
                           | var11[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var60 = var42 ^ var4;
                           switch (var51) {
                              case 0:
                                 var23[var31] = var60;
                                 if (var6 >= var9) {
                                    k = var10;
                                    l = new Integer[12];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = c(
                                       9837, 7007020254496753093L
                                    );
                                    long var2 = 3608453425116570507L;
                                    long var44 = 8114696705369153579L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"d">(
                                       var0, 2855404797946795L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var23[var31] = var60;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var9 = (var8 = (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"NQGHslbcRX8VZk55Nn9i",421057142>())
                                    .length();
                                 var6 = 0;
                           }

                           byte var32 = var6;
                           var6 += 8;
                           var11 = var8.substring(var32, var6)
                              .getBytes(
                                 (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"k7sAUM4f4IVIKn7DaDR0",1121352584>()
                              );
                           var23 = var10;
                           var31 = var7++;
                           var42 = (var11[0] & 255L) << 56
                              | (var11[1] & 255L) << 48
                              | (var11[2] & 255L) << 40
                              | (var11[3] & 255L) << 32
                              | (var11[4] & 255L) << 24
                              | (var11[5] & 255L) << 16
                              | (var11[6] & 255L) << 8
                              | var11[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var21);
                  break;
               default:
                  var17[var15++] = var50;
                  if ((var21 += var13) < var16) {
                     var13 = var14.charAt(var21);
                     continue label70;
                  }

                  var16 = (var14 = (String).m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT<"cndWsInOhx4CCFe84qxV",292185316>())
                     .length();
                  var13 = 4;
                  var21 = -1;
            }

            var10000 = 5;
            var10001 = var14.substring(++var21, var21 + var13);
            var10002 = 0;
         }
      }
   }

   public static Method x(long var0) {
      int var2 = u(var0);
      Object var3 = o[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = p[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = v(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = k(var21, var8, var13, var11, var12);
            if (var24 != null) {
               o[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(712232980805003L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = l(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     o[var2] = var17;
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
               var21 = v(712232980805003L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 5906) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 34;
            case 1 -> 180;
            case 2 -> 98;
            case 3 -> 214;
            case 4 -> 137;
            case 5 -> 9;
            case 6 -> 61;
            case 7 -> 40;
            case 8 -> 233;
            case 9 -> 154;
            case 10 -> 80;
            case 11 -> 162;
            case 12 -> 191;
            case 13 -> 192;
            case 14 -> 88;
            case 15 -> 109;
            case 16 -> 130;
            case 17 -> 73;
            case 18 -> 190;
            case 19 -> 52;
            case 20 -> 215;
            case 21 -> 138;
            case 22 -> 151;
            case 23 -> 187;
            case 24 -> 2;
            case 25 -> 82;
            case 26 -> 181;
            case 27 -> 166;
            case 28 -> 164;
            case 29 -> 185;
            case 30 -> 140;
            case 31 -> 13;
            case 32 -> 158;
            case 33 -> 79;
            case 34 -> 126;
            case 35 -> 167;
            case 36 -> 3;
            case 37 -> 242;
            case 38 -> 101;
            case 39 -> 230;
            case 40 -> 63;
            case 41 -> 157;
            case 42 -> 184;
            case 43 -> 32;
            case 44 -> 42;
            case 45 -> 178;
            case 46 -> 23;
            case 47 -> 24;
            case 48 -> 210;
            case 49 -> 116;
            case 50 -> 12;
            case 51 -> 50;
            case 52 -> 31;
            case 53 -> 234;
            case 54 -> 218;
            case 55 -> 197;
            case 56 -> 68;
            case 57 -> 227;
            case 58 -> 60;
            case 59 -> 84;
            case 60 -> 239;
            case 61 -> 5;
            case 62 -> 54;
            case 63 -> 100;
            case 64 -> 212;
            case 65 -> 160;
            case 66 -> 183;
            case 67 -> 106;
            case 68 -> 21;
            case 69 -> 91;
            case 70 -> 165;
            case 71 -> 6;
            case 72 -> 195;
            case 73 -> 121;
            case 74 -> 139;
            case 75 -> 78;
            case 76 -> 228;
            case 77 -> 200;
            case 78 -> 150;
            case 79 -> 58;
            case 80 -> 86;
            case 81 -> 51;
            case 82 -> 108;
            case 83 -> 111;
            case 84 -> 129;
            case 85 -> 66;
            case 86 -> 71;
            case 87 -> 243;
            case 88 -> 15;
            case 89 -> 225;
            case 90 -> 211;
            case 91 -> 250;
            case 92 -> 123;
            case 93 -> 83;
            case 94 -> 155;
            case 95 -> 148;
            case 96 -> 248;
            case 97 -> 114;
            case 98 -> 90;
            case 99 -> 254;
            case 100 -> 29;
            case 101 -> 65;
            case 102 -> 237;
            case 103 -> 161;
            case 104 -> 122;
            case 105 -> 131;
            case 106 -> 244;
            case 107 -> 99;
            case 108 -> 107;
            case 109 -> 110;
            case 110 -> 30;
            case 111 -> 144;
            case 112 -> 136;
            case 113 -> 14;
            case 114 -> 46;
            case 115 -> 97;
            case 116 -> 223;
            case 117 -> 49;
            case 118 -> 179;
            case 119 -> 25;
            case 120 -> 1;
            case 121 -> 198;
            case 122 -> 55;
            case 123 -> 145;
            case 124 -> 125;
            case 125 -> 163;
            case 126 -> 168;
            case 127 -> 247;
            case 128 -> 11;
            case 129 -> 176;
            case 130 -> 53;
            case 131 -> 26;
            case 132 -> 173;
            case 133 -> 238;
            case 134 -> 208;
            case 135 -> 16;
            case 136 -> 235;
            case 137 -> 64;
            case 138 -> 85;
            case 139 -> 19;
            case 140 -> 182;
            case 141 -> 118;
            case 142 -> 43;
            case 143 -> 76;
            case 144 -> 229;
            case 145 -> 133;
            case 146 -> 67;
            case 147 -> 152;
            case 148 -> 199;
            case 149 -> 117;
            case 150 -> 226;
            case 151 -> 216;
            case 152 -> 27;
            case 153 -> 204;
            case 154 -> 81;
            case 155 -> 202;
            case 156 -> 92;
            case 157 -> 20;
            case 158 -> 143;
            case 159 -> 37;
            case 160 -> 240;
            case 161 -> 113;
            case 162 -> 177;
            case 163 -> 124;
            case 164 -> 47;
            case 165 -> 17;
            case 166 -> 4;
            case 167 -> 44;
            case 168 -> 188;
            case 169 -> 203;
            case 170 -> 175;
            case 171 -> 59;
            case 172 -> 70;
            case 173 -> 224;
            case 174 -> 194;
            case 175 -> 222;
            case 176 -> 196;
            case 177 -> 255;
            case 178 -> 75;
            case 179 -> 93;
            case 180 -> 245;
            case 181 -> 206;
            case 182 -> 252;
            case 183 -> 170;
            case 184 -> 171;
            case 185 -> 72;
            case 186 -> 207;
            case 187 -> 169;
            case 188 -> 41;
            case 189 -> 209;
            case 190 -> 213;
            case 191 -> 96;
            case 192 -> 174;
            case 193 -> 153;
            case 194 -> 189;
            case 195 -> 95;
            case 196 -> 35;
            case 197 -> 8;
            case 198 -> 38;
            case 199 -> 172;
            case 200 -> 87;
            case 201 -> 205;
            case 202 -> 102;
            case 203 -> 62;
            case 204 -> 39;
            case 205 -> 219;
            case 206 -> 221;
            case 207 -> 186;
            case 208 -> 7;
            case 209 -> 115;
            case 210 -> 28;
            case 211 -> 48;
            case 212 -> 10;
            case 213 -> 22;
            case 214 -> 103;
            case 215 -> 141;
            case 216 -> 45;
            case 217 -> 147;
            case 218 -> 142;
            case 219 -> 119;
            case 220 -> 217;
            case 221 -> 135;
            case 222 -> 94;
            case 223 -> 77;
            case 224 -> 69;
            case 225 -> 231;
            case 226 -> 193;
            case 227 -> 104;
            case 228 -> 89;
            case 229 -> 74;
            case 230 -> 36;
            case 231 -> 253;
            case 232 -> 18;
            case 233 -> 57;
            case 234 -> 246;
            case 235 -> 33;
            case 236 -> 156;
            case 237 -> 146;
            case 238 -> 249;
            case 239 -> 56;
            case 240 -> 232;
            case 241 -> 127;
            case 242 -> 134;
            case 243 -> 251;
            case 244 -> 241;
            case 245 -> 120;
            case 246 -> 128;
            case 247 -> 236;
            case 248 -> 0;
            case 249 -> 149;
            case 250 -> 159;
            case 251 -> 220;
            case 252 -> 201;
            case 253 -> 132;
            case 254 -> 105;
            default -> 112;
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

         f[var2] = new String(var3).intern();
      }

      return f[var2];
   }

   public static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9123;
      if (l[var3] == null) {
         l[var3] = (int)(k[var3] ^ var1);
      }

      return l[var3];
   }

   public static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$LvNLvQ6xgPgLYpH4YGokqEWJc5BNevh5cNhcpb9d447W47B6FfQeGSVmCEKYpwJ1Od34EKTYmUOm0YR9BAq9KVEQ3ajovBiCa"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'Z' && var6 != 226 && var6 != 194 && var6 != '$') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'p') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'd') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'Z') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 226) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 194) {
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

   public static void f() {
      o[0] = "/\tN`\r\u001b&\u0007M)N\u0016>\u000fD/\u0004\u001d)\u0014\r/\u0012\u00139\u000bF \u0014\u0007b5W<\t\u001a+'Q)\u0015\u0019)\bW\u001a\u0019\u0004)";
      o[1] = "0I(\u001c3y>@o\u00144bsA\"U\u0015/\u000bHa\u0006\t/*tM!i{3g\\@\u0011r\u0007yP\u000bc@*F5=>t\u000bXm\">\u007f/CH2l$\u0005B2<\f.'jS\u001d\u0000p>yn\"\fz\u001fa~)\n.\u001aIq\u0012oL6\u0015C23\u007f4ae&\u000fc\nDu\u001d\b/:TH'\n";
      o[2] = "\u0018Xb=3'\u0013WsrN?\u0000Pz;";
      o[3] = "\"*>\u0019b\u0004+$=P!\t3,4Vk\u0002$7}V}\f4(6Y{\u0018o\u0004!Pz\u0006$+'cv\u001b$";
      o[4] = "EhF\u0013k\u007fLfEZ(rTnL\\byCu\u0005_syJcNO(BCv^TtuBFYZs}Ci_\u007fsyJcNO";
      o[5] = "bui\u0013N<k{jZ\r1ssc\\G:dh*_V:m~aO\r\u001fhnaOB?@hcHN6onFHJ?e\u007fv";
      o[6] = "M\rR$\u0003\u0016D\u0003Qm@\u001b\\\u000bXk\n\u0010K\u0010\u0011h\u001b\u0010B\u0006Zx@8\\\u0005Jg\u000b\u0017Z Jc\u0002\u001dK\u0010";
      o[7] = "/\u007f\u000bjxX&q\b#;U>y\u0001%q^)bH\u0007zZ!q\b ";
      o[8] = "1/`\u0002!*8!cKb' )jM(,72#O#+&%uXb\u0006=-`M\"!\u0011/cX)=&";
      o[9] = "\u0016balD7\u001dmp#)7\u001dpd";
      o[10] = ")Doq\u0018:\"K~>y4)@zd";
      o[11] = "SX\u0016N\u0004!SX\u0001\u0012\b.I\u0013\u0001\f\b;NbPU_y";
      o[12] = "o?m\u0011\u001eEa6*\u0019\u0019^,7gX\u001cdG\u001d \u000e\r\u001bi\u0012\u0007$&M{h!M\u001c]i\u000f0K\u0018ap6:\u0004\u0014Ac\u001e,L\u0019oj-950Ah\u0017\u0019;O\u007fgn\b.DSC)\u0010\u0014\u0011Dc\tt3O_dj\u0017I\u000fbpi\u0013.\u0000FW\u0019;\t=\u001dQ\u0012\u0017--ol\u001b\u0012\u000b=";
      o[13] = "RR1R]YLZ+\u001d\u0010CVP2A\u0001IVGip\u001cAH_\"G\u0012NTV\u0001F\u0007YJV";
      o[14] = "(F9+tr&O~#sikN3bTd*qq'xZvZx0k~\rlo\r*_tSN+ro=D[5)g<S\"\u000eu_?H\u007f'+wv@'$X\u007f7mm\u001ed.rJA1|,2R'\u000fe%'B](|,\u001d@u\u001fWVuD''(g\u0002VT\t/*\u0003Ln%j";
      o[15] = "\u0019jCQT\r\u0019jT\rX\u0002\u0003!T\u0013X\u0017\u0004P\u0000K\u000f]";
      o[16] = void.class;
      p[16] = "java/lang/Void";
      o[17] = "\u000f\u0018TTR%\u0011\u0010N\u001b\u001a%\u000b\u001aV\\\u0013>K;Kv\u0013>\u0016\fOP\u000e";
      o[18] = "yy5\rkRuq4F\"Ziy6\rFNux\u001dOiP\u007fx,";
      o[19] = boolean.class;
      p[19] = "java/lang/Boolean";
      o[20] = "\u00193\u0015CXX\u0012<\u0004\f3L\u00107\u0013V\u001f[\u001d";
      o[21] = "\u00068)GEC\r78\b8[\u001e01A)Z\u00055;C\u0019";
      o[22] = "d_R{lrhWS0%zt_Q{Anh^p7axdD";
      o[23] = "] i\u000e\u0013^S).\u0006\u0014E\u001e(cG3H_\u0017!\u0002\u001fv\u0003<(\u0015\fRx\n?(Ms\u00015\u001e\u000e\u0015CH\"\u000b\u0010NKI5r+\u0012sJ./\u0002L[\u0003&w\u0001?SB\u000b=;\u0003\u0002\u0007,\u0011\u0014\u001b\u0000G4w*\u0002\tR$\r\r\u001b\u0000h&%:0z\u0000\"w\u0002OKw0\u0004,H\u0006v*>\u0000\r\u0015]ac\u0019\u000fHW\u0000\u001fP(Hw1t5\u0016@gv\u007f\r\u0012\\G}\u0013 \rPAt\u0005\u0006\u0013~I\t\u0006P\u0010\u0007h\u0004%\u0015\"x_ \u0004P4\u0003h}06B]T#\u001e\u0010J[\u0006/0\u0004HeZ7&P6iUr06 }u\u0000&\u0019\u000bB\u0006+\u0004S\"\tg|\u0001[";
      o[24] = int.class;
      p[24] = "java/lang/Integer";
      o[25] = ">5gD;f5:v\u000bAb&;fDwf1";
      o[26] = "ZZT2WaTS\u0013:Pz\u0019R^{__bM\u0014\u0017Y_\u0003oO2k`_W#8I|rM?\u0005wx\u007f\u0006>\u0013WY\u0007m\b\nW=AtL%XX\u0004u*m|k\u0003lJ\u0005vHXhI\u001aUBbv\u001e8\u007fOeJ\niif^q\u000b,lAV\r\u0018+SZR\u0007\u0002.\n\u007f_\u000b\u000b\u0017S";
      o[27] = long.class;
      p[27] = "java/lang/Long";
      o[28] = "LF\u0010p\u001c*9f\u001b\u007f\reD~\bx\u0004,,";
      o[29] = "\n\u000e\u001fN\b]\\\n\u0001IgAZ\u0015\u0004] Q3NA_\u001dUY\u001e\u001d\t\u0001?\n\u000e\u001fN\b]\\\n\u0001Ig";
      o[30] = "^8t0\u0015'\u001c\"#0t%\u000e?Su\u001b7\u0006.|sts\u001c%d`\u0016%\u0018;c\u000fJ \u001a=qk\b&]y\u001a0L%\u0019)p`\u0010s\u0005C";
      o[31] = "s;\u0019Ef#fr\u0014F\u001f\u007fc\t\u000bXyXe/\u0014?s|f3\u0010Fqs\"'p";
      o[32] = "9W\u0007\u007f`<)\b\rf\u0001)9\u00178bz==\u0004\u0010\u000f892\u0015\u0012mn=,\u0012}";
      o[33] = "='\u00138km%!\u0016Xd<l\u0001\u0016g[jz;@:[{%\u0001gfXp\u0018.~#e@\u0006\u001b`%oo<\u0019O\u0017C_p\u0000|3aQ\u000e\u000eG\u0007qt{<k8F*\u0011\u000eT#Hk\u0006\u0015p\u0019hJ\u000b5H'PO==h\tnO,bS\u0015|/~\u001aB%Aw\u0002\u0010Q\u0013e*\u0000?.:lk=5\u0015c1t>\\D11k.#Kee~@";
      o[34] = "hA\u001d6XdiC\u0010p;\u007f~\u0005\u0019.W\u0016?\u0002\u00126Tti\u0006\f1;x:\u0014\n+Iy8\u0019LH";
      o[35] = "oFpsz>+A}`\u0007)=G,ek\u001bk\u0003u<<LiD*|h.?@4{\u0007s-\u0007=\u007fu7*\n.\u0002";
      o[36] = "1JVh&P0H[.E^8-Cl$D0v\u0006i#\\0\u0014Pm=[_";
      o[37] = ";d^%m:i*\u001eJc}4vL;W{#zF%\fe&eO+17h% ";
      o[38] = "Kk\u0002J\u000fz@hU\ffqHqk\n\u0019x[b\t\\\u001df\\\r\u0000C\u000fd\\0\u0015\n\u0002g%";
      o[39] = "!t\rCDO9r\b#GH3rUNHN\\6OEP]>`K[W2fbH\u0012DX9q\u000fH.\tlc\u0000]V_fnS#";
      o[40] = "dadxv(zk?\u007fMO4pkducG`\u001a(\u0007 Bf)i+,fj\u0011[\u000bx\u007fO\u001b/7V|}>Q*OE9>,..o\\`/pU~n'U\t}:j6w\u0014Cea\u0004W|vDj\u001c)?h5j\u0010n\u001fRCm\u0011v\u001cZYSbr)VW|\u0017g7)g:\t\u0015,a<bdd*}i9[z5.h~c,w+t\u0001";
      o[41] = "s\u000b0`*{;\r,mAyoL\u00068\u001fp,\u001f\u001a8>L\u00008zl'_\u0011Y\u0002e\u0013A\u001d\u0012pW>~x$-c\u001f` ;-h;{\u0005+\u007f3\u0011z\u007f%\u001f93R\u001e\u0004\u0013g*A#;\u001fm\u000bY30\u00199\u000eq<\u000b|[\"-\u000e+ h Y(?\u001ct\u001e|8\u0004\u001b8.l\u0005>\u0019\txc%\u001e.k.g;\u0019A0>z=\u000f#f:d:`p8(a8\t\"c+`C";
      o[42] = "B:\u0012KEv[1\u000fG)/\u0007z\u0003QX%f\u0006JvX\u0005Wm/HP\u0015\u0010f\u0017LL5\u001b\n:S@3\u0012\u001c\u001cMn;o\u001fJN\u0017\u001ab<\u000f|h-F\u001dJj\u0013\u001a\u001b),\u001cM&E\u0007\n\u0014KtI)\u001e\u0016u(Q?Jhy'\u0014),~m\u0007f?\u0003URtM\u001dI|\u0019\u0015\u001a\u0018A,\u00167\u0017'\f^R0\u001a4qED'K7\nLH OV\u001bE\u00191E)\u0014\u0011M$+";
      o[43] = "c\u000f(\u0010}hz\u00045\u001c\u00111&O9\n`;G3p-`\u001bvX\u0015\u0013h\u000b1S-\u0017t+:?\u0000\bx-3)&\u0016V%N*p\u0015/\u0004C\t5'P3g(p1+\u0004:\u001c\u0016Gu8d20Osjh\u001c$MM6p\np3A95\u001c\u0016%U\u0019G\n9\u000ejjl(s'!\u000b;-{w.)6\u00126\u0005j.;\u0001K\u001e|9j\u00020\u0017p>nc$\u0017u-{\b1\u0007|-\n\t\"Gj:u\u0006v\u0013\u007fT";
      o[44] = "\b\u000b>'p%\u0003\bia\u0019!\u000f\u0016Wgf'\u0018\u000251b9\u001fm;<g9\u0006\u001493#-f";
      o[45] = "]ur\u001b\u0014}\u000f.q\u001aok\f)}-\bq\u0014 v\u001a\u0002\u0014\u0007|![\u0006t\u0015t$_o%]-f\u001d\u0006w\u0006.gf";
      o[46] = "}<D\u0014E\u001e/k\u0015\u001a#\u001d!j\u0013}\u001f\u0003z?\f\u0002\u001e\u0004zkuAAZy~\n@FZ-\u0007";
      o[47] = "PA\u001dt\tU\u0006K\u0010'w@\u001b\u001c\u001a9\u000b@\u0010qM:\t_\u000e\u0011J#\u000b\u0015kM\u0013\u007fOT\u0014L\u0014\u007f\u001b-";
      o[48] = "S~Ay\u0012YJu\\u~\u0000\u0016>zp\u001a=[R\u001b`#5QkB{D=zH\u001d'\u000f;\u0000R\\E3\\{.\u0013bA\bH|_U%%J\u007f\u001bs$#w^d`\u0003\u0019W+\u001ey!^\u0003[\u0012g5\u001egi\u001fB\u0010\u001dd@sR#4Py_l\u0010U\nRMw\u001c?wb[B\u001d\\BYL\u001eA]UhHt\u0011\u0001\u0003t\"w\u0013\bZsY~\u001f\u000f^\u0012";
      o[49] = "/\u0002+Q~\u0006g\u00047\\\u0015\u00043E;Yu\u0013}6!_..{) VD\u001dQ-\u001f\\q\u001bM\u0017\u0014sV*m\n;H$/u3;\u0007,0}\t\u001a`h\n. \u0001`$\u0011AXk^t8{\u0017+jR9R3\u0007\bz\u0013z/ zV=`1\u0018|L\\y5!\u0003W\u0007O\u0014\nqR:M';8z\u0019 \u0004%\u0000,[%\u0018ZWm^r\u0016b\u0001/[nicGs\u001fp\u000b5Cm\u0018\u001f";
      o[50] = "\u0005\n(\u00116W\u0010C%\u0012O\u0005\u0003\u0006\b\u0010\u000e\f\u0012z.\u0013p\u0007\u0011BxQu\u001bn";
      o[51] = "?c$\u0007u0g8t\u000bO>2}\r\u00054*6n%hv.9\u007f'\n *'xH";
   }

   public static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Exception a(Exception var0) {
      return var0;
   }

   public static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Class v(long var0) {
      Class var3 = null;
      int var2 = u(var0);
      Object var4 = o[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(p[var2]);
            o[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field w(long var0) {
      int var2 = u(var0);
      Object var3 = o[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = p[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = v(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = k(var10, var8, var9);
            if (var11 != null) {
               o[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = l(var12[var13], var8, var9);
                  if (var11 != null) {
                     o[var2] = var11;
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
               var10 = v(712232980805003L);
            }
         }
      }
   }

   public static int u(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (p[var2] != null) {
         return var2;
      } else {
         Object var3 = o[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 3;
               case 2 -> 55;
               case 3 -> 24;
               case 4 -> 16;
               case 5 -> 6;
               case 6 -> 58;
               case 7 -> 28;
               case 8 -> 5;
               case 9 -> 18;
               case 10 -> 44;
               case 11 -> 35;
               case 12 -> 22;
               case 13 -> 56;
               case 14 -> 0;
               case 15 -> 1;
               case 16 -> 14;
               case 17 -> 12;
               case 18 -> 15;
               case 19 -> 2;
               case 20 -> 42;
               case 21 -> 45;
               case 22 -> 21;
               case 23 -> 36;
               case 24 -> 4;
               case 25 -> 38;
               case 26 -> 10;
               case 27 -> 52;
               case 28 -> 31;
               case 29 -> 37;
               case 30 -> 57;
               case 31 -> 17;
               case 32 -> 43;
               case 33 -> 53;
               case 34 -> 40;
               case 35 -> 41;
               case 36 -> 60;
               case 37 -> 26;
               case 38 -> 9;
               case 39 -> 25;
               case 40 -> 32;
               case 41 -> 34;
               case 42 -> 33;
               case 43 -> 46;
               case 44 -> 19;
               case 45 -> 7;
               case 46 -> 39;
               case 47 -> 11;
               case 48 -> 29;
               case 49 -> 50;
               case 50 -> 47;
               case 51 -> 23;
               case 52 -> 63;
               case 53 -> 61;
               case 54 -> 51;
               case 55 -> 13;
               case 56 -> 59;
               case 57 -> 20;
               case 58 -> 27;
               case 59 -> 30;
               case 60 -> 49;
               case 61 -> 54;
               case 62 -> 48;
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

            p[var2] = new String(var10);
            return var2;
         }
      }
   }

   public void exec(LiteralArgumentBuilder var1) {
      f<"p">(
         var1,
         f<"p">(
            f<"d">(c(5909, 22950), f<"d">(2672991271176864L), 2797344633859051L),
            (Command)var1x -> {
               String var2 = (String)f<"p">(var1x, c(5912, -7861), String.class, 2151120789720932L);
               f<"d">(f<"d">(c(5907, 20872), 2497180055490129L), f<"d">(this, 3397571045852029L), 2958169807775341L);
               f<"p">(
                  f<"p">(this, c(5911, -9131), var2, 2932050330053022L),
                  (BiConsumer<JsonObject, Throwable>)(var2x, var3) -> {
                     Object var4 = null;
                     if (var3 != null) {
                        var4 = f<"p">(var3, 3636713284890996L);
                     } else {
                        try {
                           if (f<"p">(var2x, c(5906, -32689), 3123995786618243L)) {
                              try {
                                 if (f<"p">(f<"p">(var2x, c(5910, 7450), 2698450637767728L), 2206067114977875L)) {
                                    throw new RuntimeException(c(5914, -31898));
                                 }
                              } catch (Exception var8) {
                                 throw a(var8);
                              }

                              int var5 = f<"p">(f<"p">(var2x, c(5910, 7450), 2698450637767728L), 3567511755061904L);
                              StringBuilder var6 = new StringBuilder(var2);
                              f<"p">(var6, c(5913, 22419), 2442986883100876L);
                              f<"p">(
                                 var6,
                                 f<"d">(
                                    var5,
                                    (
                                          (
                                                      (
                                                            c(6905, 65913030759889240L) >>> c(26273, 2484696336904733955L)
                                                               | c(27139, 6230709246687955365L) << c(6816, 5756968342722951435L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & c(7719, 1271842797660585347L)
                                                   )
                                                << c(19549, 8687181551312760823L)
                                             | (
                                                      (
                                                            c(27139, 6230709246687955365L) >>> c(1092, 6261621331315402724L)
                                                               | c(27139, 6230709246687955365L) << c(5602, 5549591406283175489L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & c(20167, 8728061301704715618L)
                                                   )
                                                >>> c(30060, 6034657764395374283L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << c(18765, 6660315385498200804L),
                                    3499029608081565L
                                 ),
                                 2442986883100876L
                              );
                              f<"p">(var6, ".", 2442986883100876L);
                              f<"d">(f<"d">(f<"p">(var6, 2558461680888240L), 2497180055490129L), f<"d">(this, 3397571045852029L), 2958169807775341L);
                              return;
                           }

                           var4 = c(5915, -29674);
                        } catch (Exception var9) {
                           var4 = f<"p">(var9, 2320993058161999L);
                        }
                     }

                     try {
                        if (var4 != null) {
                           f<"d">(
                              f<"d">(
                                 new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                                    .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var4)
                                    .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
                                       f<"d">(Formatting.field_1061, 2066267491618404L)
                                    )
                                    .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(c(5904, 8406)),
                                 2497180055490129L
                              ),
                              f<"d">(this, 3397571045852029L),
                              zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU,
                              3039909858613363L
                           );
                        }
                     } catch (Exception var7) {
                        throw a(var7);
                     }
                  },
                  3214376672573606L
               );
               return 1;
            },
            3341967217280562L
         ),
         3292909046734716L
      );
   }

   public static String m$$5uiAanmEeBGPMTOrBPPardI0RSosARyfI74G7UfauLy2IKG49pqQfk6UPA6hChi284O8lLw8n6M8UQJz4PRrP6ZadTsltC1FT(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])m$$c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{123, -124, 89, 102, 7, -105, 85, -122, -56, 104, 126, 43, -89, -61, 64, -35, -69, -71, -114};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
