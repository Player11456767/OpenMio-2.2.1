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
import me.mioclient.m..dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.text.Text;

public class m$$dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim extends ConfirmScreen {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final Object[] c = new Object[5];
   public static final String[] d = new String[5];

   public m$$dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim(Runnable var1) {
      super(
         new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var1),
         Text.method_43470(a(2561, -32220)),
         Text.method_43470(a(2560, 21520))
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var13 = new String[2];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$UMfqZKKS6IdFsaWklpuzhqFI4rIiiZOnRpUOhvwuYMgGjSlYfAWQtr4pqw3WnNZqtJNhxI1Y5jjapsHKqwvxExELFMmSXaFjb<"KglBJG8OSO2T2lSWwiev",52230085>())
         .length();
      char var9 = 18;
      int var8 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var25 = 114;
            var10002 = var10003;
            int var16 = var10004;
            byte var28;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var28 = 114;
               var10006 = var14;
            } else {
               var25 = 114;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label38;
               }

               var10005 = var10003;
               var28 = 114;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var28 ^ switch (var14 % 7) {
                  case 0 -> 98;
                  case 1 -> 18;
                  case 2 -> 43;
                  case 3 -> 124;
                  case 4 -> 81;
                  case 5 -> 76;
                  default -> 48;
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
            long var6 = 114743282614593542L;
            long var23 = -1182969281979399658L ^ var6;
            var18 = -1;
            long var4 = var23;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
            long var2 = 2394672858407203414L;
            long var24 = 7904140225443996792L ^ var2;
            var18 = -1;
            long var0 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"G">(
               var0, 336117292325176L
            );
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ 2561) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 159;
            case 1 -> 9;
            case 2 -> 174;
            case 3 -> 192;
            case 4 -> 54;
            case 5 -> 195;
            case 6 -> 213;
            case 7 -> 197;
            case 8 -> 222;
            case 9 -> 13;
            case 10 -> 50;
            case 11 -> 68;
            case 12 -> 150;
            case 13 -> 119;
            case 14 -> 109;
            case 15 -> 237;
            case 16 -> 67;
            case 17 -> 198;
            case 18 -> 208;
            case 19 -> 102;
            case 20 -> 204;
            case 21 -> 28;
            case 22 -> 153;
            case 23 -> 142;
            case 24 -> 77;
            case 25 -> 218;
            case 26 -> 207;
            case 27 -> 175;
            case 28 -> 19;
            case 29 -> 193;
            case 30 -> 224;
            case 31 -> 98;
            case 32 -> 32;
            case 33 -> 165;
            case 34 -> 203;
            case 35 -> 90;
            case 36 -> 99;
            case 37 -> 64;
            case 38 -> 115;
            case 39 -> 245;
            case 40 -> 84;
            case 41 -> 95;
            case 42 -> 56;
            case 43 -> 188;
            case 44 -> 246;
            case 45 -> 8;
            case 46 -> 31;
            case 47 -> 124;
            case 48 -> 17;
            case 49 -> 157;
            case 50 -> 112;
            case 51 -> 141;
            case 52 -> 75;
            case 53 -> 211;
            case 54 -> 167;
            case 55 -> 176;
            case 56 -> 30;
            case 57 -> 24;
            case 58 -> 238;
            case 59 -> 79;
            case 60 -> 53;
            case 61 -> 180;
            case 62 -> 60;
            case 63 -> 179;
            case 64 -> 122;
            case 65 -> 91;
            case 66 -> 83;
            case 67 -> 212;
            case 68 -> 155;
            case 69 -> 58;
            case 70 -> 65;
            case 71 -> 227;
            case 72 -> 74;
            case 73 -> 163;
            case 74 -> 49;
            case 75 -> 158;
            case 76 -> 200;
            case 77 -> 55;
            case 78 -> 94;
            case 79 -> 139;
            case 80 -> 161;
            case 81 -> 216;
            case 82 -> 135;
            case 83 -> 72;
            case 84 -> 97;
            case 85 -> 127;
            case 86 -> 73;
            case 87 -> 86;
            case 88 -> 190;
            case 89 -> 136;
            case 90 -> 145;
            case 91 -> 101;
            case 92 -> 108;
            case 93 -> 25;
            case 94 -> 191;
            case 95 -> 118;
            case 96 -> 239;
            case 97 -> 35;
            case 98 -> 229;
            case 99 -> 110;
            case 100 -> 41;
            case 101 -> 88;
            case 102 -> 113;
            case 103 -> 226;
            case 104 -> 71;
            case 105 -> 89;
            case 106 -> 137;
            case 107 -> 5;
            case 108 -> 100;
            case 109 -> 14;
            case 110 -> 223;
            case 111 -> 164;
            case 112 -> 206;
            case 113 -> 27;
            case 114 -> 255;
            case 115 -> 241;
            case 116 -> 40;
            case 117 -> 133;
            case 118 -> 131;
            case 119 -> 10;
            case 120 -> 231;
            case 121 -> 149;
            case 122 -> 69;
            case 123 -> 70;
            case 124 -> 220;
            case 125 -> 251;
            case 126 -> 105;
            case 127 -> 169;
            case 128 -> 16;
            case 129 -> 233;
            case 130 -> 121;
            case 131 -> 177;
            case 132 -> 63;
            case 133 -> 214;
            case 134 -> 76;
            case 135 -> 6;
            case 136 -> 143;
            case 137 -> 39;
            case 138 -> 66;
            case 139 -> 38;
            case 140 -> 156;
            case 141 -> 234;
            case 142 -> 171;
            case 143 -> 232;
            case 144 -> 201;
            case 145 -> 7;
            case 146 -> 15;
            case 147 -> 36;
            case 148 -> 80;
            case 149 -> 185;
            case 150 -> 1;
            case 151 -> 78;
            case 152 -> 106;
            case 153 -> 228;
            case 154 -> 130;
            case 155 -> 252;
            case 156 -> 62;
            case 157 -> 189;
            case 158 -> 87;
            case 159 -> 151;
            case 160 -> 46;
            case 161 -> 148;
            case 162 -> 111;
            case 163 -> 132;
            case 164 -> 181;
            case 165 -> 2;
            case 166 -> 240;
            case 167 -> 117;
            case 168 -> 42;
            case 169 -> 116;
            case 170 -> 219;
            case 171 -> 173;
            case 172 -> 154;
            case 173 -> 107;
            case 174 -> 93;
            case 175 -> 129;
            case 176 -> 29;
            case 177 -> 120;
            case 178 -> 92;
            case 179 -> 230;
            case 180 -> 184;
            case 181 -> 22;
            case 182 -> 215;
            case 183 -> 242;
            case 184 -> 103;
            case 185 -> 162;
            case 186 -> 126;
            case 187 -> 12;
            case 188 -> 209;
            case 189 -> 52;
            case 190 -> 205;
            case 191 -> 3;
            case 192 -> 202;
            case 193 -> 140;
            case 194 -> 146;
            case 195 -> 210;
            case 196 -> 243;
            case 197 -> 166;
            case 198 -> 47;
            case 199 -> 247;
            case 200 -> 128;
            case 201 -> 168;
            case 202 -> 57;
            case 203 -> 138;
            case 204 -> 21;
            case 205 -> 114;
            case 206 -> 20;
            case 207 -> 249;
            case 208 -> 160;
            case 209 -> 48;
            case 210 -> 178;
            case 211 -> 23;
            case 212 -> 0;
            case 213 -> 170;
            case 214 -> 81;
            case 215 -> 59;
            case 216 -> 123;
            case 217 -> 199;
            case 218 -> 182;
            case 219 -> 217;
            case 220 -> 236;
            case 221 -> 194;
            case 222 -> 4;
            case 223 -> 248;
            case 224 -> 82;
            case 225 -> 44;
            case 226 -> 43;
            case 227 -> 221;
            case 228 -> 37;
            case 229 -> 104;
            case 230 -> 183;
            case 231 -> 250;
            case 232 -> 244;
            case 233 -> 51;
            case 234 -> 61;
            case 235 -> 186;
            case 236 -> 187;
            case 237 -> 144;
            case 238 -> 196;
            case 239 -> 125;
            case 240 -> 34;
            case 241 -> 134;
            case 242 -> 96;
            case 243 -> 172;
            case 244 -> 147;
            case 245 -> 18;
            case 246 -> 33;
            case 247 -> 152;
            case 248 -> 26;
            case 249 -> 45;
            case 250 -> 235;
            case 251 -> 225;
            case 252 -> 253;
            case 253 -> 11;
            case 254 -> 254;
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
               case 0 -> 13;
               case 1 -> 15;
               case 2 -> 43;
               case 3 -> 57;
               case 4 -> 37;
               case 5 -> 17;
               case 6 -> 44;
               case 7 -> 4;
               case 8 -> 23;
               case 9 -> 55;
               case 10 -> 63;
               case 11 -> 59;
               case 12 -> 31;
               case 13 -> 38;
               case 14 -> 22;
               case 15 -> 54;
               case 16 -> 45;
               case 17 -> 26;
               case 18 -> 21;
               case 19 -> 5;
               case 20 -> 52;
               case 21 -> 2;
               case 22 -> 51;
               case 23 -> 11;
               case 24 -> 32;
               case 25 -> 14;
               case 26 -> 12;
               case 27 -> 19;
               case 28 -> 60;
               case 29 -> 28;
               case 30 -> 29;
               case 31 -> 0;
               case 32 -> 33;
               case 33 -> 34;
               case 34 -> 20;
               case 35 -> 49;
               case 36 -> 3;
               case 37 -> 6;
               case 38 -> 7;
               case 39 -> 41;
               case 40 -> 35;
               case 41 -> 16;
               case 42 -> 58;
               case 43 -> 1;
               case 44 -> 46;
               case 45 -> 47;
               case 46 -> 53;
               case 47 -> 10;
               case 48 -> 39;
               case 49 -> 36;
               case 50 -> 61;
               case 51 -> 42;
               case 52 -> 8;
               case 53 -> 50;
               case 54 -> 30;
               case 55 -> 25;
               case 56 -> 9;
               case 57 -> 40;
               case 58 -> 18;
               case 59 -> 27;
               case 60 -> 48;
               case 61 -> 62;
               case 62 -> 56;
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

            d[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      c[0] = "\f>1\u0006\u0011\u000e\u00027v\u000e\u0016\u0015O6;O\u001904)q#\u001f0U\u000b*\u0006-\u000f\t3F\f\u000f\u0013$)Z11\u0017)b['\u00116Q\tm>\u0011R\u0017\u0010)\u0011\u001e7R\u0011OY:\u0004U\b/10'\u000e\f,.\u0013-4\u0012{\f9 3.o]/\t\b\u0015n\u0018*.\u0000i}\u001f\u00155\u0004cg\u001aL\u0010\ton#\u0015";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "~`hAD\u001euoy\u000e%\u0010~d}T";
      c[4] = "t2w\u0011z('a&(E n?f\u0010iS~N*b*Vx}kN&rtEYnrkQO-R\\hcjSOEQ'j.K${B4-\u0015_jpsWlw.tbuqIq\u007fPU\u0019|PtH+Zb!tDlzXWsEtyPMM6pL\\CbCeR#s$]\u0017\u0011*+'s-\u0011d{ \u000f.XpcdhpY*m\u001f";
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
               var10 = b(261107288556173L);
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
               var21 = b(261107288556173L);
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
               var21 = b(261107288556173L);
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
         if (var6 != 245 && var6 != 'q' && var6 != 250 && var6 != 228) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'k') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'G') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 245) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'q') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 250) {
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
            "me/mioclient/m$$dA3xZRMLGfs7RNZE6RpVSgtUenLWVFYnUG38WmbeeJtzpmtvtMIDieOuy9Y8uWX4Etlu43gMUZ2Jl7uwfA7xNmNHcCl6n5dim"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$UMfqZKKS6IdFsaWklpuzhqFI4rIiiZOnRpUOhvwuYMgGjSlYfAWQtr4pqw3WnNZqtJNhxI1Y5jjapsHKqwvxExELFMmSXaFjb(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{115, -66, 116, 77, 72, -56, 44, -78, -101, 42, -119, 82};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
