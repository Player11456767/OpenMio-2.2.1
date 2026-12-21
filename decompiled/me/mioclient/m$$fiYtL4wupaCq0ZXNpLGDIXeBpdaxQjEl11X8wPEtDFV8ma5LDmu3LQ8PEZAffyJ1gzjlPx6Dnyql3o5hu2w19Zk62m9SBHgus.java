package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.function.Predicate;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus
   extends mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final Object[] g = new Object[17];
   public static final String[] h = new String[17];

   public m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus(String var1, Boolean var2, Predicate var3) {
      super(var1, var2, var3);
   }

   public m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus(String var1, Boolean var2) {
      super(var1, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var13 = new String[3];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$QT5L5xQ1KlgrESiryAjDoT3klhfd7LcTHPHEUX4XfwQfkaBpgR7olCWgBz3ndjBkWzzmBO2BLIaLrYSbzf71Qx0NgFA6ITpMt<"UKH94wTYqWZiaxzFgCaJ",646511363>())
         .length();
      char var9 = 5;
      int var8 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var25 = 85;
            var10002 = var10003;
            int var16 = var10004;
            byte var28;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var28 = 85;
               var10006 = var14;
            } else {
               var25 = 85;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label38;
               }

               var10005 = var10003;
               var28 = 85;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var28 ^ switch (var14 % 7) {
                  case 0 -> 55;
                  case 1 -> 19;
                  case 2 -> 17;
                  case 3 -> 100;
                  case 4 -> 62;
                  case 5 -> 2;
                  default -> 93;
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
            c = var13;
            d = new String[3];
            long var6 = 7804515237602350450L;
            long var23 = 840758135400612688L ^ var6;
            var18 = -1;
            long var4 = var23;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
            long var2 = 7877844586970918867L;
            long var24 = 1920140338543595405L ^ var2;
            var18 = -1;
            long var0 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"å">(
               var0, 814197891473410L
            );
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 245 && var6 != 249 && var6 != 'Z' && var6 != 'E') {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'e') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 229) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 245) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 249) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'Z') {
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

   public static void e() {
      g[0] = "\u007ftN1O)q}\t9H2<|DxG\u0017Gc\u000e\u0014A\u0017&AU1s(zy9;Q4Wc%\u0006o0Z($\u0010O\u0011\"C\u0012\tOudZV&@\u0010![0nd#&BP\u0006n\u0000}FS\u0019M\nGX\u0004;g\u0007@d\u0010jq.{_\u0011/t\ts#\u0002(K\u0012w)\u0018-\u00127z%\u0011\u0014K";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "\u000fw\u0004\u0010X\"\u0001~C\u0018_9L\u007f\u000eY\\*\b%F2v'\u0000|z\u0016V\b/sH<T!*f{5Y!,Aa\u0010\u0005? %O\ra\"\u0005xl\u001b\\%\u0001Vy\f\u0004\t\rz\u001c+btZVD.\t'\u0015F_JW|[#n\u0012xy\u0017$X\u0019Y>\u0011j[\u0005e+\u0017Pd\fi4+qC;\u0004";
      g[4] = "wofn*\u0013|`w!K\u001dwks{";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "\u001d\u0015\u0015qsY\u0016\u001a\u0004>\u001fZ\u0018\u0018\u0006q3";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = ")bmmVZ\"m|\"+B1juk";
      g[9] = "\n=RXy%\u00065S\u00130-\u001a=QXT9\u0006<z\u001a{'\f<K";
      g[10] = "Cg\u0000xw@\u0000)\u0010;MIUt_i\u000f~\u0001i\u0003k\u000b`%`\"e\u001c@\u001a`+`(s\u0010g\u0000;\u001f}\u0019=\u0007M\u0010S\u000b*9w\"r\b\u0019\u0013B\u000fM7f\u0002a=W\u0003\u0015\u001ck G\u001a\u00008w\u001dQ\u0006\u0001=h0s\u001f!-{1f\u0006<&E\u0011i;b9y\bA\u0016g\u0013y\u0002v\u001cg8\u0007wQ\u0015)\u0002:/@Iha<.GD!\u0002uq\u0012\u0000X";
      g[11] = "<\ts_ur-Vu R\u007f-_}\u0018~\f=.1j=\t;\u001dpF1-7%Bfe4\u0012/6ZK7 \nHGR\u000ed\n5C3$\u0001T6\u001dH53\u0013Ld`q7\u0002ny^.<0N\u0011k\u000f7(0Ru~7$wrO\b0%oqG\u0012\u000eVkDK\u001c!#~Z4,g=\f[16=\u000fuL3%\\U4I2#5\tnPkN";
      g[12] = "s\u001e\u0000(8L0P\u0010k\u0002O$]?>f]$![*nQ*\u001c\u0003;2\u0010I";
      g[13] = "\u0007x\fO\u001dH\u0000%\u0001\fr\u0015@>\u0003V\t9V%\rH\u001f3P8\u00072LC_>\u0005\u0002K\u001eR}j\u000fN\bS$W\u000e\u000f\u0015\u0003C";
      g[14] = "\u001f\u001bG8\f\u0014Q\u0013\u0013<5\u0012D\u0015M,\\\u001e}\u001bM<Xx\u001eNY+RE\u001f\u000fD{5";
      g[15] = "\u0005D7<&\"KLc8\u001f0PI$(X 9\u0010e5u)\u0004\u0011$(%N\u0005D7<&\"KLc8\u001f";
      g[16] = "\u001b\\t/EMTGjz.LH]Q0dDBEu\"H#\u0018\u001dh!I\u001e\u0019\\uq.";
   }

   public static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ -22910) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 172;
            case 1 -> 238;
            case 2 -> 188;
            case 3 -> 46;
            case 4 -> 154;
            case 5 -> 101;
            case 6 -> 220;
            case 7 -> 37;
            case 8 -> 136;
            case 9 -> 98;
            case 10 -> 59;
            case 11 -> 117;
            case 12 -> 228;
            case 13 -> 173;
            case 14 -> 4;
            case 15 -> 88;
            case 16 -> 21;
            case 17 -> 255;
            case 18 -> 116;
            case 19 -> 177;
            case 20 -> 81;
            case 21 -> 3;
            case 22 -> 223;
            case 23 -> 20;
            case 24 -> 189;
            case 25 -> 38;
            case 26 -> 9;
            case 27 -> 163;
            case 28 -> 52;
            case 29 -> 221;
            case 30 -> 206;
            case 31 -> 68;
            case 32 -> 249;
            case 33 -> 10;
            case 34 -> 166;
            case 35 -> 191;
            case 36 -> 148;
            case 37 -> 63;
            case 38 -> 45;
            case 39 -> 149;
            case 40 -> 162;
            case 41 -> 184;
            case 42 -> 32;
            case 43 -> 0;
            case 44 -> 96;
            case 45 -> 48;
            case 46 -> 147;
            case 47 -> 76;
            case 48 -> 241;
            case 49 -> 135;
            case 50 -> 219;
            case 51 -> 2;
            case 52 -> 197;
            case 53 -> 187;
            case 54 -> 44;
            case 55 -> 199;
            case 56 -> 129;
            case 57 -> 31;
            case 58 -> 89;
            case 59 -> 185;
            case 60 -> 13;
            case 61 -> 23;
            case 62 -> 47;
            case 63 -> 222;
            case 64 -> 233;
            case 65 -> 28;
            case 66 -> 22;
            case 67 -> 192;
            case 68 -> 254;
            case 69 -> 126;
            case 70 -> 17;
            case 71 -> 142;
            case 72 -> 156;
            case 73 -> 139;
            case 74 -> 11;
            case 75 -> 175;
            case 76 -> 186;
            case 77 -> 56;
            case 78 -> 150;
            case 79 -> 168;
            case 80 -> 91;
            case 81 -> 137;
            case 82 -> 41;
            case 83 -> 6;
            case 84 -> 80;
            case 85 -> 174;
            case 86 -> 217;
            case 87 -> 95;
            case 88 -> 53;
            case 89 -> 159;
            case 90 -> 26;
            case 91 -> 106;
            case 92 -> 145;
            case 93 -> 211;
            case 94 -> 30;
            case 95 -> 100;
            case 96 -> 125;
            case 97 -> 131;
            case 98 -> 253;
            case 99 -> 243;
            case 100 -> 34;
            case 101 -> 183;
            case 102 -> 120;
            case 103 -> 155;
            case 104 -> 170;
            case 105 -> 141;
            case 106 -> 7;
            case 107 -> 194;
            case 108 -> 216;
            case 109 -> 25;
            case 110 -> 40;
            case 111 -> 128;
            case 112 -> 19;
            case 113 -> 195;
            case 114 -> 74;
            case 115 -> 50;
            case 116 -> 86;
            case 117 -> 176;
            case 118 -> 201;
            case 119 -> 84;
            case 120 -> 246;
            case 121 -> 231;
            case 122 -> 122;
            case 123 -> 123;
            case 124 -> 236;
            case 125 -> 193;
            case 126 -> 8;
            case 127 -> 234;
            case 128 -> 151;
            case 129 -> 124;
            case 130 -> 51;
            case 131 -> 157;
            case 132 -> 171;
            case 133 -> 99;
            case 134 -> 43;
            case 135 -> 203;
            case 136 -> 190;
            case 137 -> 109;
            case 138 -> 250;
            case 139 -> 252;
            case 140 -> 143;
            case 141 -> 160;
            case 142 -> 208;
            case 143 -> 102;
            case 144 -> 104;
            case 145 -> 62;
            case 146 -> 213;
            case 147 -> 210;
            case 148 -> 87;
            case 149 -> 237;
            case 150 -> 14;
            case 151 -> 247;
            case 152 -> 24;
            case 153 -> 39;
            case 154 -> 158;
            case 155 -> 138;
            case 156 -> 127;
            case 157 -> 67;
            case 158 -> 1;
            case 159 -> 164;
            case 160 -> 248;
            case 161 -> 212;
            case 162 -> 140;
            case 163 -> 83;
            case 164 -> 93;
            case 165 -> 78;
            case 166 -> 200;
            case 167 -> 36;
            case 168 -> 121;
            case 169 -> 33;
            case 170 -> 230;
            case 171 -> 218;
            case 172 -> 133;
            case 173 -> 57;
            case 174 -> 72;
            case 175 -> 153;
            case 176 -> 71;
            case 177 -> 119;
            case 178 -> 161;
            case 179 -> 90;
            case 180 -> 65;
            case 181 -> 205;
            case 182 -> 144;
            case 183 -> 94;
            case 184 -> 180;
            case 185 -> 110;
            case 186 -> 251;
            case 187 -> 245;
            case 188 -> 240;
            case 189 -> 227;
            case 190 -> 226;
            case 191 -> 209;
            case 192 -> 215;
            case 193 -> 202;
            case 194 -> 179;
            case 195 -> 58;
            case 196 -> 112;
            case 197 -> 12;
            case 198 -> 178;
            case 199 -> 77;
            case 200 -> 111;
            case 201 -> 224;
            case 202 -> 42;
            case 203 -> 92;
            case 204 -> 16;
            case 205 -> 60;
            case 206 -> 115;
            case 207 -> 235;
            case 208 -> 165;
            case 209 -> 225;
            case 210 -> 204;
            case 211 -> 167;
            case 212 -> 198;
            case 213 -> 55;
            case 214 -> 108;
            case 215 -> 27;
            case 216 -> 64;
            case 217 -> 130;
            case 218 -> 49;
            case 219 -> 5;
            case 220 -> 196;
            case 221 -> 113;
            case 222 -> 18;
            case 223 -> 29;
            case 224 -> 214;
            case 225 -> 152;
            case 226 -> 70;
            case 227 -> 69;
            case 228 -> 85;
            case 229 -> 82;
            case 230 -> 118;
            case 231 -> 207;
            case 232 -> 107;
            case 233 -> 229;
            case 234 -> 97;
            case 235 -> 181;
            case 236 -> 75;
            case 237 -> 66;
            case 238 -> 15;
            case 239 -> 79;
            case 240 -> 35;
            case 241 -> 232;
            case 242 -> 114;
            case 243 -> 103;
            case 244 -> 132;
            case 245 -> 134;
            case 246 -> 146;
            case 247 -> 182;
            case 248 -> 105;
            case 249 -> 242;
            case 250 -> 169;
            case 251 -> 239;
            case 252 -> 244;
            case 253 -> 61;
            case 254 -> 73;
            default -> 54;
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

   public static Field s(long var0) {
      int var2 = q(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               g[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
                  if (var11 != null) {
                     g[var2] = var11;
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
               var10 = r(288847173918392L);
            }
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = r(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = i(var21, var8, var13, var11, var12);
            if (var24 != null) {
               g[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(288847173918392L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = j(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     g[var2] = var17;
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
               var21 = r(288847173918392L);
            }
         }
      }
   }

   public static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static int q(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (h[var2] != null) {
         return var2;
      } else {
         Object var3 = g[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 57;
               case 2 -> 26;
               case 3 -> 33;
               case 4 -> 9;
               case 5 -> 11;
               case 6 -> 34;
               case 7 -> 28;
               case 8 -> 53;
               case 9 -> 52;
               case 10 -> 37;
               case 11 -> 24;
               case 12 -> 48;
               case 13 -> 16;
               case 14 -> 55;
               case 15 -> 50;
               case 16 -> 62;
               case 17 -> 18;
               case 18 -> 46;
               case 19 -> 36;
               case 20 -> 7;
               case 21 -> 44;
               case 22 -> 43;
               case 23 -> 40;
               case 24 -> 49;
               case 25 -> 0;
               case 26 -> 12;
               case 27 -> 4;
               case 28 -> 2;
               case 29 -> 20;
               case 30 -> 27;
               case 31 -> 63;
               case 32 -> 22;
               case 33 -> 61;
               case 34 -> 14;
               case 35 -> 17;
               case 36 -> 10;
               case 37 -> 6;
               case 38 -> 30;
               case 39 -> 13;
               case 40 -> 3;
               case 41 -> 5;
               case 42 -> 32;
               case 43 -> 39;
               case 44 -> 19;
               case 45 -> 56;
               case 46 -> 59;
               case 47 -> 51;
               case 48 -> 1;
               case 49 -> 35;
               case 50 -> 41;
               case 51 -> 31;
               case 52 -> 58;
               case 53 -> 25;
               case 54 -> 29;
               case 55 -> 54;
               case 56 -> 21;
               case 57 -> 60;
               case 58 -> 15;
               case 59 -> 42;
               case 60 -> 38;
               case 61 -> 23;
               case 62 -> 47;
               default -> 8;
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

            h[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
      Object var4 = g[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(h[var2]);
            g[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public JsonElement toJson() {
      return new JsonPrimitive((Boolean)e<"e">(this, 895878910824768L));
   }

   public void fromJson(JsonElement var1) {
      e<"e">(this, e<"å">(e<"e">(var1, 1137153616076869L), 1093136501216859L), 709669606850913L);
   }

   public void m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: sipush -22909
      // 03: sipush 6958
      // 06: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.b (II)Ljava/lang/String;
      // 09: aload 1
      // 0a: ldc2_w 926886458430494
      // 0d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: ifeq 50
      // 15: aload 0
      // 16: aload 0
      // 17: ldc2_w 895878910824768
      // 1a: invokedynamic e (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: checkcast java/lang/Boolean
      // 22: ldc2_w 1026428276810101
      // 25: invokedynamic e (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ifne 3c
      // 2d: goto 34
      // 30: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 33: athrow
      // 34: bipush 1
      // 35: goto 3d
      // 38: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3b: athrow
      // 3c: bipush 0
      // 3d: ldc2_w 1093136501216859
      // 40: invokedynamic å (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w 709669606850913
      // 48: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: goto ce
      // 50: aload 1
      // 51: ldc_w "0"
      // 54: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 57: ifne 76
      // 5a: aload 1
      // 5b: sipush -22910
      // 5e: sipush 7502
      // 61: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.b (II)Ljava/lang/String;
      // 64: ldc2_w 926886458430494
      // 67: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ifeq 8f
      // 6f: goto 76
      // 72: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 75: athrow
      // 76: aload 0
      // 77: bipush 0
      // 78: ldc2_w 1093136501216859
      // 7b: invokedynamic å (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w 709669606850913
      // 83: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto ce
      // 8b: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 8e: athrow
      // 8f: aload 1
      // 90: ldc_w "1"
      // 93: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 96: ifne b5
      // 99: aload 1
      // 9a: sipush -22912
      // 9d: sipush -32230
      // a0: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.b (II)Ljava/lang/String;
      // a3: ldc2_w 926886458430494
      // a6: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: ifeq ce
      // ae: goto b5
      // b1: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b4: athrow
      // b5: aload 0
      // b6: bipush 1
      // b7: ldc2_w 1093136501216859
      // ba: invokedynamic å (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: ldc2_w 709669606850913
      // c2: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: goto ce
      // ca: invokestatic me/mioclient/m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cd: athrow
      // ce: return
   }

   public static String m$$QT5L5xQ1KlgrESiryAjDoT3klhfd7LcTHPHEUX4XfwQfkaBpgR7olCWgBz3ndjBkWzzmBO2BLIaLrYSbzf71Qx0NgFA6ITpMt(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{15, 23, 94, -58, 12, 18, -40, -101, -84, -118, 61, -21, -101, 49, 124, -36, 90, -128, 115};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
