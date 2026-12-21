package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..ymQhoxFQNpUfiljZKL40E32iRah0Ym6lHVkh9l2zzuOHjXXWvqMrRPYqZGahbHJ0TAa6yMHrpHkpzZrfL7mr0zhEhBlr203ud;

public final class m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final Object[] e = new Object[21];
   public static final String[] f = new String[21];

   public m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT() {
      super(b(5761, -2314));
      e<"å">(this, new String[]{b(5760, 2568)}, 1278814315562981L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var13 = new String[2];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$7OQmt4PXcFUkWcQxtDrzPZnZ3CKIgnpbEoA14h0TANSJSZY6d6DUCprQpM6yJB1lVbqRYVxc2ehEiEJesGOLFSrQHTDxngBIH<"kTpVupvRjjVZVf82YXUH",677058148>())
         .length();
      char var9 = '\n';
      int var8 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var25 = 14;
            var10002 = var10003;
            int var16 = var10004;
            byte var28;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var28 = 14;
               var10006 = var14;
            } else {
               var25 = 14;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label38;
               }

               var10005 = var10003;
               var28 = 14;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var28 ^ switch (var14 % 7) {
                  case 0 -> 53;
                  case 1 -> 95;
                  case 2 -> 71;
                  case 3 -> 115;
                  case 4 -> 85;
                  case 5 -> 17;
                  default -> 9;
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
            d = new String[2];
            long var6 = 5239758519973326009L;
            long var23 = -3694170946340017938L ^ var6;
            var18 = -1;
            long var4 = var23;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
            long var2 = 5447761408993713875L;
            long var24 = 8796013809798626841L ^ var2;
            var18 = -1;
            long var0 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"à">(
               var0, 1097502378957825L
            );
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   public static void e() {
      e[0] = "m#3F Rd-0\u000fc_|%9\t)Tk>p\n8Tb(;\u001acqg8;\u001a,QO>9\u001d X`8\u001c\u001d$Qj),";
      e[1] = "70\u0014H\u0007 >>\u0017\u0001D-&6\u001e\u0007\u000e&1-W%\u0005\"9>\u0017\u0002";
      e[2] = "\\O~\u0003q=UA}J20MItLx;ZR=Oi;SDv_2\u0013MGf@y<KbfDp6ZR";
      e[3] = "x[M0\u0003 {U\u00157D\"w\u0014k0Y&";
      e[4] = "B\u0012-.R[G]\u001d&\u0010W";
      e[5] = " \u001b_!{V%T`\u000f\u0010G)\u001fY4<P$";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "V\u0007R)%rK\u0012\n\fn`W\u0012K8";
      e[8] = "5@4=9\n;Is5>\u0011vH>t\u001f\\\u000eA}'\u0003\\/}Q\u0000c\b6n@a\u001b\u0001\u0002pL*i3/O)\u001c4\u0007\u000eQq\u00034\f*JT\u0013fW\u0000K.\u001d\u0006]\"cO<\n\u0003;pr\u0003\u0006\t\u001ahb\b\u0000]\u001f@m3e?3\u001c_\u00139\f1hy\u0007\u0005\u0010\u000fMi<\u0002\\?]T\u0006\u0000";
      e[9] = "+P@J\u0018Z^pKE\t\u0015#hXB\u0000\\K";
      e[10] = "TG_\u0005\u000bbZN\u0018\r\fy\u0017OUL\u0003\\lP\u001f \u0005\\\rrD\u00057cQJ(\u000f\u0015\u007f|P42+{q\u001b5$\u000bZ\tp\u0003=\u000b>OiG\u0012\u0004[\nh!Z h\rqA2*KVuB-\tAlk\u0015\u000f#LkW\u0001^5ePl\u0000\u001b0BX\u0010\u0013\u001c\u000fY\\\u001a\t\u0019V|Q\u0016\u0000 \u000f";
      e[11] = long.class;
      f[11] = "java/lang/Long";
      e[12] = int.class;
      f[12] = "java/lang/Integer";
      e[13] = "m\u0016y) Sf\u0019hfA]m\u0012l<";
      e[14] = ";\"^]w1y|H\u0001K'f\nQ\u0004&[;5U\u0019\"$a<PPK";
      e[15] = ".%-et=r%5f\u0004\u0003 owm</S\u007f\u0006!NlVy5`b`ru\rRB4kP\u0007&~\u001ahb\"Xc\u0003Q&\"%gb{C|&9\u0019jq;\\@1.u*~]\u000fq~\u0018^5:Pu\u0000 v$!u\fgV\u001eWr\r\u007fU\u0016ML~{`\u001aCc\u000bn~es%\u0015\u001c;#`%'}yf(oG,a4ld-lel.\u001e";
      e[16] = "}{.Ir1\"`j\u0017C/<a3[\u0018+/k6{9>-mU\u001b>7'x:I%6*\u0000";
      e[17] = "N\u000f>^(l\u0018\u0004ja>pIU,\u001d>{$G(\u0003j}]@4_S9TYnQ-b\u001d\u0006+a";
      e[18] = "z)[\u001a\u0018{unJCq\"h8gGN\u001d>.]\u0011\u0013\u001d/qg6O\u001e$LH/\n#\u0014R}1\f);h\u007f\u001e>\u0005\u000b$f-\u001a'\u0005Zh\u0016.7 /Z:\u0011\u0000~Eh\u0005\n\u000e?Rs!0.\u001e_S\u0019\u000e\u0016\u001bi[9 (\u001bx\u0004\u0002<:{*|\u0013\f\u0007#Vv\u0000:#~TY\u007fO!|$T\u0007H~%m:C\f'%lU\u0011\u0017&(\u0014";
      e[19] = "\u0006\u0007C\u0012p\nP\u0017\u000b@O\u001dB\u0014U\"u\u000b_\u0000Z]/\u0002ZI3\u001e2\u001a[\u0001\\L)\u001bVy";
      e[20] = "rhbsP`$x*!o\u007f#j^.\u0014s2qjCSn>&-3\u0005~vt\u0012";
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 162 && var6 != 181 && var6 != 'Z' && var6 != 235) {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 229) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 224) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 162) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 181) {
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

   public static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$dDB8dUWtLbs7RHr5VWwFdyel0d8kGT9W8pZ6rCjEIWEiHwuSS5j5WN3oXhhGZpravOZfLl6QQfbefCRzoQx25DHd0JlpRhINT"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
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
      int var2 = (var0 ^ 5760) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 9;
            case 1 -> 61;
            case 2 -> 197;
            case 3 -> 41;
            case 4 -> 176;
            case 5 -> 121;
            case 6 -> 184;
            case 7 -> 98;
            case 8 -> 68;
            case 9 -> 192;
            case 10 -> 76;
            case 11 -> 218;
            case 12 -> 142;
            case 13 -> 132;
            case 14 -> 138;
            case 15 -> 237;
            case 16 -> 83;
            case 17 -> 8;
            case 18 -> 180;
            case 19 -> 72;
            case 20 -> 228;
            case 21 -> 97;
            case 22 -> 149;
            case 23 -> 12;
            case 24 -> 186;
            case 25 -> 152;
            case 26 -> 224;
            case 27 -> 99;
            case 28 -> 174;
            case 29 -> 247;
            case 30 -> 35;
            case 31 -> 134;
            case 32 -> 248;
            case 33 -> 223;
            case 34 -> 199;
            case 35 -> 155;
            case 36 -> 183;
            case 37 -> 73;
            case 38 -> 57;
            case 39 -> 65;
            case 40 -> 82;
            case 41 -> 160;
            case 42 -> 69;
            case 43 -> 105;
            case 44 -> 120;
            case 45 -> 7;
            case 46 -> 244;
            case 47 -> 175;
            case 48 -> 249;
            case 49 -> 81;
            case 50 -> 52;
            case 51 -> 193;
            case 52 -> 194;
            case 53 -> 210;
            case 54 -> 70;
            case 55 -> 107;
            case 56 -> 170;
            case 57 -> 220;
            case 58 -> 164;
            case 59 -> 147;
            case 60 -> 75;
            case 61 -> 158;
            case 62 -> 172;
            case 63 -> 133;
            case 64 -> 205;
            case 65 -> 226;
            case 66 -> 53;
            case 67 -> 87;
            case 68 -> 117;
            case 69 -> 157;
            case 70 -> 38;
            case 71 -> 128;
            case 72 -> 251;
            case 73 -> 21;
            case 74 -> 130;
            case 75 -> 89;
            case 76 -> 118;
            case 77 -> 13;
            case 78 -> 78;
            case 79 -> 4;
            case 80 -> 195;
            case 81 -> 202;
            case 82 -> 204;
            case 83 -> 102;
            case 84 -> 162;
            case 85 -> 127;
            case 86 -> 62;
            case 87 -> 109;
            case 88 -> 229;
            case 89 -> 11;
            case 90 -> 31;
            case 91 -> 154;
            case 92 -> 115;
            case 93 -> 230;
            case 94 -> 137;
            case 95 -> 188;
            case 96 -> 110;
            case 97 -> 131;
            case 98 -> 90;
            case 99 -> 16;
            case 100 -> 196;
            case 101 -> 203;
            case 102 -> 168;
            case 103 -> 50;
            case 104 -> 198;
            case 105 -> 215;
            case 106 -> 49;
            case 107 -> 66;
            case 108 -> 26;
            case 109 -> 51;
            case 110 -> 241;
            case 111 -> 58;
            case 112 -> 227;
            case 113 -> 235;
            case 114 -> 116;
            case 115 -> 171;
            case 116 -> 100;
            case 117 -> 77;
            case 118 -> 146;
            case 119 -> 47;
            case 120 -> 18;
            case 121 -> 239;
            case 122 -> 143;
            case 123 -> 123;
            case 124 -> 179;
            case 125 -> 212;
            case 126 -> 125;
            case 127 -> 233;
            case 128 -> 59;
            case 129 -> 19;
            case 130 -> 111;
            case 131 -> 151;
            case 132 -> 45;
            case 133 -> 40;
            case 134 -> 32;
            case 135 -> 3;
            case 136 -> 189;
            case 137 -> 201;
            case 138 -> 15;
            case 139 -> 22;
            case 140 -> 63;
            case 141 -> 28;
            case 142 -> 139;
            case 143 -> 74;
            case 144 -> 33;
            case 145 -> 208;
            case 146 -> 14;
            case 147 -> 108;
            case 148 -> 217;
            case 149 -> 95;
            case 150 -> 114;
            case 151 -> 86;
            case 152 -> 153;
            case 153 -> 211;
            case 154 -> 250;
            case 155 -> 24;
            case 156 -> 2;
            case 157 -> 178;
            case 158 -> 222;
            case 159 -> 243;
            case 160 -> 17;
            case 161 -> 6;
            case 162 -> 167;
            case 163 -> 234;
            case 164 -> 23;
            case 165 -> 46;
            case 166 -> 219;
            case 167 -> 112;
            case 168 -> 141;
            case 169 -> 207;
            case 170 -> 104;
            case 171 -> 221;
            case 172 -> 5;
            case 173 -> 254;
            case 174 -> 144;
            case 175 -> 1;
            case 176 -> 67;
            case 177 -> 236;
            case 178 -> 37;
            case 179 -> 216;
            case 180 -> 181;
            case 181 -> 44;
            case 182 -> 80;
            case 183 -> 54;
            case 184 -> 36;
            case 185 -> 185;
            case 186 -> 136;
            case 187 -> 245;
            case 188 -> 27;
            case 189 -> 177;
            case 190 -> 163;
            case 191 -> 30;
            case 192 -> 145;
            case 193 -> 166;
            case 194 -> 255;
            case 195 -> 225;
            case 196 -> 10;
            case 197 -> 140;
            case 198 -> 0;
            case 199 -> 182;
            case 200 -> 161;
            case 201 -> 84;
            case 202 -> 25;
            case 203 -> 94;
            case 204 -> 169;
            case 205 -> 42;
            case 206 -> 213;
            case 207 -> 148;
            case 208 -> 56;
            case 209 -> 252;
            case 210 -> 122;
            case 211 -> 232;
            case 212 -> 187;
            case 213 -> 106;
            case 214 -> 103;
            case 215 -> 156;
            case 216 -> 238;
            case 217 -> 93;
            case 218 -> 191;
            case 219 -> 165;
            case 220 -> 79;
            case 221 -> 39;
            case 222 -> 64;
            case 223 -> 173;
            case 224 -> 126;
            case 225 -> 242;
            case 226 -> 113;
            case 227 -> 85;
            case 228 -> 240;
            case 229 -> 96;
            case 230 -> 135;
            case 231 -> 231;
            case 232 -> 214;
            case 233 -> 129;
            case 234 -> 190;
            case 235 -> 119;
            case 236 -> 124;
            case 237 -> 29;
            case 238 -> 48;
            case 239 -> 101;
            case 240 -> 91;
            case 241 -> 43;
            case 242 -> 150;
            case 243 -> 20;
            case 244 -> 60;
            case 245 -> 206;
            case 246 -> 159;
            case 247 -> 200;
            case 248 -> 246;
            case 249 -> 92;
            case 250 -> 88;
            case 251 -> 55;
            case 252 -> 34;
            case 253 -> 253;
            case 254 -> 209;
            default -> 71;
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
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = r(925871087084794L);
            }
         }
      }
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(925871087084794L);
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
                     e[var2] = var17;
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
               var21 = r(925871087084794L);
            }
         }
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

   public static int q(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 47;
               case 2 -> 61;
               case 3 -> 9;
               case 4 -> 10;
               case 5 -> 23;
               case 6 -> 49;
               case 7 -> 14;
               case 8 -> 35;
               case 9 -> 4;
               case 10 -> 19;
               case 11 -> 18;
               case 12 -> 56;
               case 13 -> 36;
               case 14 -> 51;
               case 15 -> 40;
               case 16 -> 53;
               case 17 -> 63;
               case 18 -> 59;
               case 19 -> 28;
               case 20 -> 24;
               case 21 -> 54;
               case 22 -> 31;
               case 23 -> 21;
               case 24 -> 45;
               case 25 -> 55;
               case 26 -> 13;
               case 27 -> 30;
               case 28 -> 5;
               case 29 -> 15;
               case 30 -> 60;
               case 31 -> 50;
               case 32 -> 2;
               case 33 -> 39;
               case 34 -> 22;
               case 35 -> 42;
               case 36 -> 52;
               case 37 -> 12;
               case 38 -> 29;
               case 39 -> 37;
               case 40 -> 16;
               case 41 -> 57;
               case 42 -> 33;
               case 43 -> 34;
               case 44 -> 25;
               case 45 -> 17;
               case 46 -> 27;
               case 47 -> 41;
               case 48 -> 48;
               case 49 -> 43;
               case 50 -> 1;
               case 51 -> 46;
               case 52 -> 58;
               case 53 -> 11;
               case 54 -> 38;
               case 55 -> 62;
               case 56 -> 32;
               case 57 -> 44;
               case 58 -> 20;
               case 59 -> 3;
               case 60 -> 7;
               case 61 -> 8;
               case 62 -> 0;
               default -> 6;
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

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public void exec(LiteralArgumentBuilder var1) {
      e<"å">(
         var1,
         (Command)var0 -> {
            try {
               e<"å">(
                  e<"à">(1449509113820572L),
                  e<"å">(
                     ymQhoxFQNpUfiljZKL40E32iRah0Ym6lHVkh9l2zzuOHjXXWvqMrRPYqZGahbHJ0TAa6yMHrpHkpzZrfL7mr0zhEhBlr203ud.m$$dJRHlW2HKSnwTj3TMuuIfuHE1Fjk45tSF2PZfCUi5KhtXbEEYHvJf3JsC56nRF5QlgkEak3Gr2Ll3WzaExURuC4S3CWlC5SCS,
                     1012884731687024L
                  ),
                  1358320966893740L
               );
            } catch (IOException var2) {
               e<"å">(var2, 1173220750307186L);
            }

            return 1;
         },
         1216218474248608L
      );
   }

   public static String m$$7OQmt4PXcFUkWcQxtDrzPZnZ3CKIgnpbEoA14h0TANSJSZY6d6DUCprQpM6yJB1lVbqRYVxc2ehEiEJesGOLFSrQHTDxngBIH(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{55, 50, 54, 16, 20, 64, -54, -44, 6, 102, 32, -118, -19, 127, 110};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
