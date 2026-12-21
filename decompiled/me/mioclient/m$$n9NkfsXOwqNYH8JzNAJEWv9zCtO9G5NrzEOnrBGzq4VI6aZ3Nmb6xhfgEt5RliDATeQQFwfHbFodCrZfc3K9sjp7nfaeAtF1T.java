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
import me.mioclient.m..n9NkfsXOwqNYH8JzNAJEWv9zCtO9G5NrzEOnrBGzq4VI6aZ3Nmb6xhfgEt5RliDATeQQFwfHbFodCrZfc3K9sjp7nfaeAtF1T.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.text.Text;

public class m$$n9NkfsXOwqNYH8JzNAJEWv9zCtO9G5NrzEOnrBGzq4VI6aZ3Nmb6xhfgEt5RliDATeQQFwfHbFodCrZfc3K9sjp7nfaeAtF1T extends ConfirmScreen {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final Object[] c = new Object[5];
   public static final String[] d = new String[5];

   public m$$n9NkfsXOwqNYH8JzNAJEWv9zCtO9G5NrzEOnrBGzq4VI6aZ3Nmb6xhfgEt5RliDATeQQFwfHbFodCrZfc3K9sjp7nfaeAtF1T() {
      super(
         new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(),
         Text.method_43470(a(-32185, 1435)),
         Text.method_43470(a(-32186, 6024))
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var13 = new String[2];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$wmQKYWp4aICBPELEKmkLP29XcV7PycyYDqLdb1kZIma3sZDSSyIYzrVgMnRFgjRsZC7uJpMRM4D5VvksyoK6SPalqFlYlefLK<"kxhMi13rcAfd51PYZPAl",1891288806>())
         .length();
      char var9 = 18;
      int var8 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var25 = 23;
            var10002 = var10003;
            int var16 = var10004;
            byte var28;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var28 = 23;
               var10006 = var14;
            } else {
               var25 = 23;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label38;
               }

               var10005 = var10003;
               var28 = 23;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var28 ^ switch (var14 % 7) {
                  case 0 -> 75;
                  case 1 -> 12;
                  case 2 -> 53;
                  case 3 -> 127;
                  case 4 -> 118;
                  case 5 -> 48;
                  default -> 79;
               });
               var14++;
               if (var25 == 0) {
                  var10006 = var25;
                  var10005 = var10002;
                  var28 = var25;
               } else {
                  if (var16 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var28 = var25;
                  var10006 = var14;
               }
            }
         }

         String var27 = new String(var10002).intern();
         byte var18 = -1;
         var13[var11++] = var27;
         if ((var8 += var9) >= var12) {
            a = var13;
            b = new String[2];
            long var6 = 3795393909221866535L;
            long var23 = 8460265787575540268L ^ var6;
            var18 = -1;
            long var4 = var23;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
            long var2 = 7608677828741679206L;
            long var24 = 1471457384463028333L ^ var2;
            var18 = -1;
            long var0 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"d">(
               var0, 296760488738008L
            );
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -32185) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 23;
            case 1 -> 26;
            case 2 -> 158;
            case 3 -> 24;
            case 4 -> 94;
            case 5 -> 222;
            case 6 -> 140;
            case 7 -> 2;
            case 8 -> 182;
            case 9 -> 231;
            case 10 -> 1;
            case 11 -> 193;
            case 12 -> 19;
            case 13 -> 202;
            case 14 -> 243;
            case 15 -> 124;
            case 16 -> 99;
            case 17 -> 44;
            case 18 -> 98;
            case 19 -> 228;
            case 20 -> 109;
            case 21 -> 235;
            case 22 -> 59;
            case 23 -> 177;
            case 24 -> 76;
            case 25 -> 143;
            case 26 -> 241;
            case 27 -> 178;
            case 28 -> 216;
            case 29 -> 195;
            case 30 -> 149;
            case 31 -> 146;
            case 32 -> 120;
            case 33 -> 89;
            case 34 -> 196;
            case 35 -> 141;
            case 36 -> 169;
            case 37 -> 58;
            case 38 -> 100;
            case 39 -> 253;
            case 40 -> 107;
            case 41 -> 236;
            case 42 -> 46;
            case 43 -> 102;
            case 44 -> 17;
            case 45 -> 218;
            case 46 -> 238;
            case 47 -> 159;
            case 48 -> 74;
            case 49 -> 198;
            case 50 -> 61;
            case 51 -> 138;
            case 52 -> 204;
            case 53 -> 176;
            case 54 -> 6;
            case 55 -> 230;
            case 56 -> 71;
            case 57 -> 166;
            case 58 -> 39;
            case 59 -> 47;
            case 60 -> 250;
            case 61 -> 27;
            case 62 -> 160;
            case 63 -> 105;
            case 64 -> 126;
            case 65 -> 208;
            case 66 -> 64;
            case 67 -> 12;
            case 68 -> 41;
            case 69 -> 101;
            case 70 -> 170;
            case 71 -> 148;
            case 72 -> 93;
            case 73 -> 10;
            case 74 -> 203;
            case 75 -> 123;
            case 76 -> 49;
            case 77 -> 173;
            case 78 -> 110;
            case 79 -> 129;
            case 80 -> 8;
            case 81 -> 66;
            case 82 -> 246;
            case 83 -> 251;
            case 84 -> 84;
            case 85 -> 115;
            case 86 -> 3;
            case 87 -> 81;
            case 88 -> 106;
            case 89 -> 135;
            case 90 -> 209;
            case 91 -> 247;
            case 92 -> 183;
            case 93 -> 131;
            case 94 -> 225;
            case 95 -> 137;
            case 96 -> 38;
            case 97 -> 22;
            case 98 -> 184;
            case 99 -> 161;
            case 100 -> 51;
            case 101 -> 111;
            case 102 -> 4;
            case 103 -> 86;
            case 104 -> 213;
            case 105 -> 248;
            case 106 -> 136;
            case 107 -> 9;
            case 108 -> 139;
            case 109 -> 53;
            case 110 -> 15;
            case 111 -> 125;
            case 112 -> 147;
            case 113 -> 96;
            case 114 -> 122;
            case 115 -> 219;
            case 116 -> 207;
            case 117 -> 16;
            case 118 -> 91;
            case 119 -> 199;
            case 120 -> 194;
            case 121 -> 11;
            case 122 -> 42;
            case 123 -> 211;
            case 124 -> 242;
            case 125 -> 186;
            case 126 -> 48;
            case 127 -> 43;
            case 128 -> 90;
            case 129 -> 221;
            case 130 -> 104;
            case 131 -> 7;
            case 132 -> 5;
            case 133 -> 37;
            case 134 -> 68;
            case 135 -> 78;
            case 136 -> 63;
            case 137 -> 197;
            case 138 -> 75;
            case 139 -> 210;
            case 140 -> 14;
            case 141 -> 187;
            case 142 -> 212;
            case 143 -> 130;
            case 144 -> 167;
            case 145 -> 162;
            case 146 -> 206;
            case 147 -> 252;
            case 148 -> 201;
            case 149 -> 97;
            case 150 -> 54;
            case 151 -> 57;
            case 152 -> 153;
            case 153 -> 132;
            case 154 -> 180;
            case 155 -> 134;
            case 156 -> 254;
            case 157 -> 103;
            case 158 -> 229;
            case 159 -> 142;
            case 160 -> 232;
            case 161 -> 31;
            case 162 -> 85;
            case 163 -> 77;
            case 164 -> 163;
            case 165 -> 223;
            case 166 -> 83;
            case 167 -> 239;
            case 168 -> 82;
            case 169 -> 188;
            case 170 -> 226;
            case 171 -> 240;
            case 172 -> 155;
            case 173 -> 190;
            case 174 -> 217;
            case 175 -> 87;
            case 176 -> 168;
            case 177 -> 151;
            case 178 -> 80;
            case 179 -> 55;
            case 180 -> 227;
            case 181 -> 244;
            case 182 -> 144;
            case 183 -> 156;
            case 184 -> 32;
            case 185 -> 0;
            case 186 -> 220;
            case 187 -> 121;
            case 188 -> 28;
            case 189 -> 205;
            case 190 -> 233;
            case 191 -> 79;
            case 192 -> 192;
            case 193 -> 255;
            case 194 -> 65;
            case 195 -> 30;
            case 196 -> 35;
            case 197 -> 172;
            case 198 -> 215;
            case 199 -> 174;
            case 200 -> 29;
            case 201 -> 88;
            case 202 -> 72;
            case 203 -> 25;
            case 204 -> 95;
            case 205 -> 128;
            case 206 -> 133;
            case 207 -> 152;
            case 208 -> 36;
            case 209 -> 45;
            case 210 -> 237;
            case 211 -> 145;
            case 212 -> 214;
            case 213 -> 34;
            case 214 -> 154;
            case 215 -> 179;
            case 216 -> 70;
            case 217 -> 118;
            case 218 -> 40;
            case 219 -> 119;
            case 220 -> 18;
            case 221 -> 62;
            case 222 -> 224;
            case 223 -> 73;
            case 224 -> 113;
            case 225 -> 20;
            case 226 -> 114;
            case 227 -> 56;
            case 228 -> 117;
            case 229 -> 112;
            case 230 -> 150;
            case 231 -> 165;
            case 232 -> 50;
            case 233 -> 245;
            case 234 -> 164;
            case 235 -> 67;
            case 236 -> 191;
            case 237 -> 33;
            case 238 -> 249;
            case 239 -> 13;
            case 240 -> 116;
            case 241 -> 171;
            case 242 -> 69;
            case 243 -> 234;
            case 244 -> 108;
            case 245 -> 21;
            case 246 -> 175;
            case 247 -> 127;
            case 248 -> 52;
            case 249 -> 189;
            case 250 -> 200;
            case 251 -> 60;
            case 252 -> 185;
            case 253 -> 181;
            case 254 -> 157;
            default -> 92;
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
               case 0 -> 52;
               case 1 -> 43;
               case 2 -> 45;
               case 3 -> 18;
               case 4 -> 19;
               case 5 -> 32;
               case 6 -> 21;
               case 7 -> 14;
               case 8 -> 40;
               case 9 -> 9;
               case 10 -> 59;
               case 11 -> 38;
               case 12 -> 29;
               case 13 -> 61;
               case 14 -> 31;
               case 15 -> 16;
               case 16 -> 37;
               case 17 -> 63;
               case 18 -> 49;
               case 19 -> 33;
               case 20 -> 55;
               case 21 -> 11;
               case 22 -> 62;
               case 23 -> 26;
               case 24 -> 51;
               case 25 -> 46;
               case 26 -> 54;
               case 27 -> 15;
               case 28 -> 60;
               case 29 -> 3;
               case 30 -> 41;
               case 31 -> 6;
               case 32 -> 1;
               case 33 -> 0;
               case 34 -> 35;
               case 35 -> 8;
               case 36 -> 17;
               case 37 -> 39;
               case 38 -> 50;
               case 39 -> 27;
               case 40 -> 28;
               case 41 -> 48;
               case 42 -> 47;
               case 43 -> 20;
               case 44 -> 5;
               case 45 -> 23;
               case 46 -> 57;
               case 47 -> 42;
               case 48 -> 58;
               case 49 -> 4;
               case 50 -> 44;
               case 51 -> 24;
               case 52 -> 13;
               case 53 -> 25;
               case 54 -> 53;
               case 55 -> 36;
               case 56 -> 22;
               case 57 -> 10;
               case 58 -> 12;
               case 59 -> 2;
               case 60 -> 30;
               case 61 -> 34;
               case 62 -> 56;
               default -> 7;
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
      c[0] = "\fz^guZ\u0002s\u0019orAOrT.}d4m\u001eB{dUOEgI[\tw)mkG$m5PUC)&4FubQM\u0002_u\u0006\u0017TFpzcRU 8^PUL@PTs\u000eHCOwy4V\u0014m]t3j\u0000<K]\bQ\u0001yNz\u0000-\u0012~qa\u0004'\b{(D\t+\u0001Bq";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u0014Jt\u0010\u0001\u0000\u001fEe_`\u000e\u0014Na\u0005";
      c[4] = "A2X\u0017\u00126Y&\\t1\u007fSd\u0013L\u001d\fC\u0015_>^\tE&\u001e\u0012R-I\u001e,2\u00064l\u0014X\u000e(7^1&\u00131\u000e\u001a1[\u0017P$\u007foXI+5M(\"0\u0003qI9\u0000-=.B\u000b E\b\u000fI\u0013^\u0006\u0016~I\u001f\u0019&,\bN\u001e\u0001%$\u0012pm\u0005\u0010(\u001c_\u0018\u0010\u000eW,\u0019\u0006bMVwL7\r\u0013\br\u001dT[\tQ~X$\f\u000f\u00143\"";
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
               var10 = b(243082075662736L);
            }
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
               var21 = b(243082075662736L);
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
               var21 = b(243082075662736L);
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
         if (var6 != 232 && var6 != 162 && var6 != '$' && var6 != 181) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 194) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'd') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 232) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 162) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == '$') {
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
            "me/mioclient/m$$n9NkfsXOwqNYH8JzNAJEWv9zCtO9G5NrzEOnrBGzq4VI6aZ3Nmb6xhfgEt5RliDATeQQFwfHbFodCrZfc3K9sjp7nfaeAtF1T"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$wmQKYWp4aICBPELEKmkLP29XcV7PycyYDqLdb1kZIma3sZDSSyIYzrVgMnRFgjRsZC7uJpMRM4D5VvksyoK6SPalqFlYlefLK(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{109, -66, 34, 73, 98, -87, -75, 97};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
