package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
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
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

public final class m$$nONqRgt3TUFneNVUwOfGLjAFmGyGWEeL349IRiAWweUCKBmr6VF6T5dtSk5NGor0K9MQpNPwRgoRDeqAQHhVIKzMYk27Qchjs
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final Object[] e = new Object[28];
   public static final String[] f = new String[28];

   public m$$nONqRgt3TUFneNVUwOfGLjAFmGyGWEeL349IRiAWweUCKBmr6VF6T5dtSk5NGor0K9MQpNPwRgoRDeqAQHhVIKzMYk27Qchjs() {
      super(b(-23028, 7497));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var13 = new String[5];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$yo6rX5i8lmRhxDqYj58IzFE7EbnnyXiXi6Nep8xRqepYoxuDkXW6ttNWFnHcUEJ4PJSmRNUmOIUQBrBw6UPIefjjZPn91DceG<"zxQfAKdXMMUudsn1eTfr",991226531>())
         .length();
      char var9 = 6;
      int var16 = -1;

      label52:
      while (true) {
         byte var10000 = 80;
         String var10001 = var10.substring(++var16, var16 + var9);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var36 = var10001.toCharArray();
               int var10004 = var36.length;
               int var14 = 0;
               byte var39 = var10000;
               var30 = var36;
               int var22 = var10004;
               byte var44;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var36;
                  var44 = var10000;
                  var10006 = var14;
               } else {
                  var39 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label47;
                  }

                  var48 = var36;
                  var44 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var48[var10006] = (char)(var48[var10006] ^ var44 ^ switch (var14 % 7) {
                     case 0 -> 36;
                     case 1 -> 111;
                     case 2 -> 4;
                     case 3 -> 37;
                     case 4 -> 98;
                     case 5 -> 98;
                     default -> 86;
                  });
                  var14++;
                  if (var39 == 0) {
                     var10006 = var39;
                     var48 = var30;
                     var44 = var39;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var44 = var39;
                     var10006 = var14;
                  }
               }
            }

            String var41 = new String(var30).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var41;
                  if ((var16 += var9) >= var12) {
                     c = var13;
                     d = new String[5];
                     long var6 = 6355324786253909809L;
                     long var34 = 5524896317021004200L ^ var6;
                     byte var24 = -1;
                     long var4 = var34;
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
                     long var2 = 5460825278310434303L;
                     long var35 = 8290565469246388195L ^ var2;
                     byte var25 = -1;
                     long var0 = var35;
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"a">(
                        var0, 1461345026486564L
                     );
                     return;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var41;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label52;
                  }

                  var12 = (var10 = (String).m$$yo6rX5i8lmRhxDqYj58IzFE7EbnnyXiXi6Nep8xRqepYoxuDkXW6ttNWFnHcUEJ4PJSmRNUmOIUQBrBw6UPIefjjZPn91DceG<"JsoEHxTkl4u2GxmTNK5f",1765100205>())
                     .length();
                  var9 = 6;
                  var16 = -1;
            }

            var10000 = 8;
            var10001 = var10.substring(++var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   public static void e() {
      e[0] = "nK\u0019hd\u0011`B^`c\n-C\u0013!BGUJPr^Gtv|U>\u0013mem4F\u001aY{a\u007f4(tD\u0004Ii\u001cUZ\\Vi\u0017qAyF;L[@\u0003H[FyhbiW\u0018`{_V[\u0012AcO]]FDK@f8$h\u0017rFd\u0017jcTRX\u000bTFDi_GdVyS]";
      e[1] = "/7q\u0005^\u0012$8`J#\n7?i\u0003";
      e[2] = "S>k,\u0007uZ0heDxB8ac\u000esU#(c\u0018}E<cl\u001ei\u001e\u0010te\u001fwU?rV\u0013jU";
      e[3] = "\u0016xxY\u0011R\u001fv{\u0010R_\u0007~r\u0016\u0018T\u0010e;\u0015\tT\u0019sp\u0005Ro\u0010f`\u001e\u000eX\u0011Vg\u0010\tP\u0010ya5\tT\u0019sp\u0005";
      e[4] = "R{\u001dgR\u007f[u\u001e.\u0011rC}\u0017([yTf^(MwDy\u0015'Kc\u001fV\u001f&SQCs\u0005$Z~E@\t9Z";
      e[5] = "-\nB=DZ$\u0004At\u0007W<\fHrM\\+\u0017\u0001q\\\\\"\u0001Ja\u0007t<\u0002Z~L[:'ZzEQ+\u0017";
      e[6] = "#bxLZ\u0001*l{\u0005\u0019\f2dr\u0003S\u0007%\u007f;\u0000B\u0007,ip\u0010\u0019\")yp\u0010V\u0002\u0001\u007fr\u0017Z\u000b.yW\u0017^\u0002$hg";
      e[7] = "\f\u001d:\"\u001e^\u0005\u00139k]S\u001d\u001b0m\u0017X\n\u0000yO\u001c\\\u0002\u00139h";
      e[8] = "\u0017M745.\u001eC4}v#\u0006K={<(\u0011Pty7/\u0000G\"nv\u0002\u001bO7{6%7M4n=9\u0000";
      e[9] = "\u0014/b%\u0005-\u001f sjh-\u001f=g";
      e[10] = "\u000fn\u0003\u0007jD\u0004a\u0012H\u000bJ\u000fj\u0016\u0012";
      e[11] = "\u001eA-~U\u0003\u0010HjvR\u0018]I'7R+\u001ckd+[\u00025j`D\bX\u001dkWA[\u001d\u0003~t[\f\\@`YQH*>`qR^Z\u001c\u0016adX\u001d7om|z\u0002#mv]z8\u001bJPrP\u0007<mb&qY$IpQdT\u0014^AE\u0004\u001f#QtC[$\u0019a2ZQ\u0014Cp4Tr";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "*&f?c]$/!7dFi.lvkc\u00121&\u001amcs\u0013}?_\\/+\u00115}@\u00021\r\bCD\u000fz\f\u001ecew\u0011:\u0007c\u00011\b~(ldt\t\u0018`HWs\u0010x\bBt(\u0014{\u0017a~\u0012\n,5Ks\u001568d]Z.\r9!X}&q*&gf\"{0#>C/w9\u001ag";
      e[14] = long.class;
      f[14] = "java/lang/Long";
      e[15] = int.class;
      f[15] = "java/lang/Integer";
      e[16] = boolean.class;
      f[16] = "java/lang/Boolean";
      e[17] = "\f\u001fhZ9%\u0007\u0010y\u0015U&\t\u0012{Zy";
      e[18] = "yU>Tn,!\b.>80-\u0018'S76B\u0017$B4v8\u0006;\u0007Qpz\u0019 B*7x\u0015z>k{&^z\u00042z+\fB";
      e[19] = "\u000e\u007f>i\"VTj#5XF^s\u0011t7TVb>rX[Us=2\"JJ6X0?JS>(7f\u0014V\u000ff|hE\\49hiX3";
      e[20] = "\u001b0\f9P^G;K'jr\u001b'\u00013R^h7p\u007f \u001dm1C>\f\u0011I={\f,EP\u0018qx\u0010kS*T\u0006\rrjnT{\t\u0013@\u000b\nxWhQ9M\u0002.@\u0015=\\ 3~J6n\u0000[Kk=v~\u0018U\u001a=z98ol:{!;gv\u0004\b%\u000ekx+}0\u0010\u0014HmcB\u0003\u0011[nCyU\u0011G?1+\f\u001cJ-A:\u000fQ\u001aV";
      e[21] = "\u0000Uw\u007f+IS@u)\u0010\u0018]@,B*\u0000\u0005\u001asyy\u0015\u0007LH";
      e[22] = "ZvV\u001d[*\u0003w[Ocl\u0000*T&Xm_zV\u0016\u0006n\u001d'2\u001d\u001e/]#\u0002C\u001dm\u0000G";
      e[23] = "\u001e8J5\u000fdA<\u0015<p{B(\u0010YKz\u001dx\u0012i\u0015y_%vb\r8\u001f!F<\u000ezBE";
      e[24] = "X/1k\\\fQ`6k`\\Ty1=\tPmw1-\r6Y l1\n\\Ub?3`";
      e[25] = "6g\u001c4bQof\u0011fZ\u0006|;\u0013r&\u0006wVEck\nh'\u001c34\u001b\fm\u00050g\u000f<3\u0006r:k";
      e[26] = "_O\u00175\"_\u000bOU7GECZ\u000e\u0017\nR$&((\u0007\u001a,<\u000e\u0007\u001cg\u0016\u0013\u0019&;\u001c.\u0004\u0004\u000f\u0002l#\u001f9\u000b$e\u00109)n!C\n&$:\u0019~PL 1;[3;\u0003\u0015\u0015\u007f\u000eM+\u000f#C)/\u00158\u0007f=H2/9\u001b\u0012\u001b\u0000\u001ava\u000bGS4+^-\u0011'kz\u001c\u001f\u00166Ww]\u0017H\u0010l\u007fOU\ni";
      e[27] = "1V\u0014c\u0019QeVVa|K-C79Ct{U\ro\u001etj\n7HBwa7\u0018Q\u0007JQ)-O\u0001@~\u0013/`3lN_6S\u0017N@!8h#^eT\nD\u001ci;>8{\u0007gz)#_=G[$\u0003g\u0003\u007f^\u0012\u000bG-A^\u0003T|1S>Q,m\u0001nf-&~7J;/\t\u0001\u0016\u00108\u000e\u0000k\u001aRk\fj1\u0001V?\u0016Q9\u0013\u0014}o";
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
            "me/mioclient/m$$nONqRgt3TUFneNVUwOfGLjAFmGyGWEeL349IRiAWweUCKBmr6VF6T5dtSk5NGor0K9MQpNPwRgoRDeqAQHhVIKzMYk27Qchjs"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 241 && var6 != 162 && var6 != 'V' && var6 != 'F') {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 204) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'a') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 241) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 162) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'V') {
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
      int var2 = (var0 ^ -23025) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 23;
            case 1 -> 56;
            case 2 -> 228;
            case 3 -> 43;
            case 4 -> 122;
            case 5 -> 203;
            case 6 -> 20;
            case 7 -> 95;
            case 8 -> 172;
            case 9 -> 225;
            case 10 -> 229;
            case 11 -> 165;
            case 12 -> 6;
            case 13 -> 176;
            case 14 -> 131;
            case 15 -> 233;
            case 16 -> 141;
            case 17 -> 193;
            case 18 -> 208;
            case 19 -> 118;
            case 20 -> 235;
            case 21 -> 9;
            case 22 -> 12;
            case 23 -> 232;
            case 24 -> 72;
            case 25 -> 5;
            case 26 -> 108;
            case 27 -> 204;
            case 28 -> 149;
            case 29 -> 224;
            case 30 -> 38;
            case 31 -> 25;
            case 32 -> 54;
            case 33 -> 32;
            case 34 -> 159;
            case 35 -> 103;
            case 36 -> 199;
            case 37 -> 67;
            case 38 -> 125;
            case 39 -> 17;
            case 40 -> 206;
            case 41 -> 241;
            case 42 -> 175;
            case 43 -> 247;
            case 44 -> 253;
            case 45 -> 92;
            case 46 -> 123;
            case 47 -> 53;
            case 48 -> 22;
            case 49 -> 211;
            case 50 -> 248;
            case 51 -> 106;
            case 52 -> 84;
            case 53 -> 183;
            case 54 -> 185;
            case 55 -> 192;
            case 56 -> 160;
            case 57 -> 226;
            case 58 -> 51;
            case 59 -> 243;
            case 60 -> 171;
            case 61 -> 100;
            case 62 -> 198;
            case 63 -> 99;
            case 64 -> 107;
            case 65 -> 218;
            case 66 -> 132;
            case 67 -> 133;
            case 68 -> 221;
            case 69 -> 120;
            case 70 -> 184;
            case 71 -> 200;
            case 72 -> 105;
            case 73 -> 219;
            case 74 -> 82;
            case 75 -> 68;
            case 76 -> 15;
            case 77 -> 145;
            case 78 -> 46;
            case 79 -> 210;
            case 80 -> 41;
            case 81 -> 146;
            case 82 -> 177;
            case 83 -> 8;
            case 84 -> 129;
            case 85 -> 44;
            case 86 -> 66;
            case 87 -> 178;
            case 88 -> 240;
            case 89 -> 135;
            case 90 -> 168;
            case 91 -> 60;
            case 92 -> 137;
            case 93 -> 70;
            case 94 -> 227;
            case 95 -> 239;
            case 96 -> 148;
            case 97 -> 174;
            case 98 -> 109;
            case 99 -> 104;
            case 100 -> 98;
            case 101 -> 217;
            case 102 -> 167;
            case 103 -> 57;
            case 104 -> 28;
            case 105 -> 189;
            case 106 -> 222;
            case 107 -> 161;
            case 108 -> 7;
            case 109 -> 39;
            case 110 -> 249;
            case 111 -> 119;
            case 112 -> 142;
            case 113 -> 115;
            case 114 -> 180;
            case 115 -> 147;
            case 116 -> 214;
            case 117 -> 163;
            case 118 -> 93;
            case 119 -> 197;
            case 120 -> 94;
            case 121 -> 80;
            case 122 -> 111;
            case 123 -> 150;
            case 124 -> 50;
            case 125 -> 201;
            case 126 -> 65;
            case 127 -> 85;
            case 128 -> 209;
            case 129 -> 143;
            case 130 -> 166;
            case 131 -> 113;
            case 132 -> 126;
            case 133 -> 187;
            case 134 -> 157;
            case 135 -> 154;
            case 136 -> 238;
            case 137 -> 196;
            case 138 -> 116;
            case 139 -> 134;
            case 140 -> 79;
            case 141 -> 30;
            case 142 -> 242;
            case 143 -> 59;
            case 144 -> 173;
            case 145 -> 97;
            case 146 -> 36;
            case 147 -> 195;
            case 148 -> 81;
            case 149 -> 52;
            case 150 -> 86;
            case 151 -> 124;
            case 152 -> 223;
            case 153 -> 112;
            case 154 -> 11;
            case 155 -> 140;
            case 156 -> 215;
            case 157 -> 254;
            case 158 -> 73;
            case 159 -> 231;
            case 160 -> 45;
            case 161 -> 114;
            case 162 -> 18;
            case 163 -> 255;
            case 164 -> 88;
            case 165 -> 34;
            case 166 -> 48;
            case 167 -> 158;
            case 168 -> 220;
            case 169 -> 29;
            case 170 -> 252;
            case 171 -> 102;
            case 172 -> 24;
            case 173 -> 74;
            case 174 -> 144;
            case 175 -> 170;
            case 176 -> 75;
            case 177 -> 47;
            case 178 -> 181;
            case 179 -> 191;
            case 180 -> 21;
            case 181 -> 152;
            case 182 -> 49;
            case 183 -> 61;
            case 184 -> 138;
            case 185 -> 190;
            case 186 -> 205;
            case 187 -> 117;
            case 188 -> 207;
            case 189 -> 179;
            case 190 -> 78;
            case 191 -> 244;
            case 192 -> 182;
            case 193 -> 33;
            case 194 -> 230;
            case 195 -> 155;
            case 196 -> 13;
            case 197 -> 3;
            case 198 -> 58;
            case 199 -> 90;
            case 200 -> 194;
            case 201 -> 1;
            case 202 -> 169;
            case 203 -> 139;
            case 204 -> 31;
            case 205 -> 63;
            case 206 -> 87;
            case 207 -> 4;
            case 208 -> 2;
            case 209 -> 14;
            case 210 -> 37;
            case 211 -> 16;
            case 212 -> 64;
            case 213 -> 77;
            case 214 -> 136;
            case 215 -> 89;
            case 216 -> 236;
            case 217 -> 245;
            case 218 -> 202;
            case 219 -> 76;
            case 220 -> 216;
            case 221 -> 10;
            case 222 -> 186;
            case 223 -> 164;
            case 224 -> 188;
            case 225 -> 71;
            case 226 -> 69;
            case 227 -> 128;
            case 228 -> 121;
            case 229 -> 96;
            case 230 -> 234;
            case 231 -> 35;
            case 232 -> 162;
            case 233 -> 151;
            case 234 -> 246;
            case 235 -> 40;
            case 236 -> 127;
            case 237 -> 153;
            case 238 -> 130;
            case 239 -> 110;
            case 240 -> 42;
            case 241 -> 62;
            case 242 -> 0;
            case 243 -> 212;
            case 244 -> 55;
            case 245 -> 237;
            case 246 -> 156;
            case 247 -> 91;
            case 248 -> 250;
            case 249 -> 19;
            case 250 -> 27;
            case 251 -> 101;
            case 252 -> 26;
            case 253 -> 213;
            case 254 -> 251;
            default -> 83;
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
               var10 = r(708754771622230L);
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
               var21 = r(708754771622230L);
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
               var21 = r(708754771622230L);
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
               case 0 -> 57;
               case 1 -> 25;
               case 2 -> 7;
               case 3 -> 17;
               case 4 -> 48;
               case 5 -> 59;
               case 6 -> 14;
               case 7 -> 56;
               case 8 -> 55;
               case 9 -> 18;
               case 10 -> 22;
               case 11 -> 45;
               case 12 -> 0;
               case 13 -> 10;
               case 14 -> 28;
               case 15 -> 3;
               case 16 -> 39;
               case 17 -> 61;
               case 18 -> 23;
               case 19 -> 30;
               case 20 -> 6;
               case 21 -> 15;
               case 22 -> 43;
               case 23 -> 47;
               case 24 -> 4;
               case 25 -> 11;
               case 26 -> 41;
               case 27 -> 58;
               case 28 -> 31;
               case 29 -> 50;
               case 30 -> 16;
               case 31 -> 36;
               case 32 -> 27;
               case 33 -> 46;
               case 34 -> 52;
               case 35 -> 21;
               case 36 -> 35;
               case 37 -> 51;
               case 38 -> 63;
               case 39 -> 62;
               case 40 -> 60;
               case 41 -> 1;
               case 42 -> 29;
               case 43 -> 2;
               case 44 -> 32;
               case 45 -> 9;
               case 46 -> 42;
               case 47 -> 24;
               case 48 -> 20;
               case 49 -> 40;
               case 50 -> 33;
               case 51 -> 37;
               case 52 -> 53;
               case 53 -> 13;
               case 54 -> 38;
               case 55 -> 54;
               case 56 -> 26;
               case 57 -> 5;
               case 58 -> 8;
               case 59 -> 12;
               case 60 -> 34;
               case 61 -> 44;
               case 62 -> 49;
               default -> 19;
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
      e<"Ì">(
         var1,
         e<"Ì">(
            (RequiredArgumentBuilder)e<"Ì">(
               e<"a">(
                  b(-23025, 21285), new ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(), 1308826480274755L
               ),
               e<"Ì">(
                  e<"a">(b(-23027, -6479), e<"a">(1524874673447075L), 1308826480274755L),
                  (Command)var0 -> {
                     ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var1x = (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)e<"Ì">(
                        var0,
                        b(-23029, -29457),
                        ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM.class,
                        1378790980905638L
                     );
                     e<"Ì">(var1x, e<"Ì">((Boolean)e<"Ì">(var0, b(-23026, 31829), Boolean.class, 1378790980905638L), 1748404094417224L), 1966921858089913L);
                     return 1;
                  },
                  1818253002162709L
               ),
               1609193390733857L
            ),
            (Command)var0 -> {
               ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var1x = (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)e<"Ì">(
                  var0,
                  b(-23025, 21285),
                  ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM.class,
                  1378790980905638L
               );
               e<"Ì">(var1x, 1847047445361213L);
               return 1;
            },
            1818253002162709L
         ),
         1629883784268976L
      );
   }

   public static String m$$yo6rX5i8lmRhxDqYj58IzFE7EbnnyXiXi6Nep8xRqepYoxuDkXW6ttNWFnHcUEJ4PJSmRNUmOIUQBrBw6UPIefjjZPn91DceG(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{80, 44, -25, -126, 95, -109, -43, -64, 41, -21, 22, 12, -86, -77, 78, 51, -87, -107, 32};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 19];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
