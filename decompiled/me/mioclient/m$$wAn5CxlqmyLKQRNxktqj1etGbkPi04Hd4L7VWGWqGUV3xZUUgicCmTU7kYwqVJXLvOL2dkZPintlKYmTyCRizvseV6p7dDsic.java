package me.mioclient;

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
import me.mioclient.m..O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.mixin.m..Df9Mg3BbxceCzqoSw6iaRMouqL7Orq3FY3id4P3AWIr2hPW3EUiCumTI7jGMbJRqsd4W6UY3rfwICdzgiPPDuLio9QMVnYjnZ;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$wAn5CxlqmyLKQRNxktqj1etGbkPi04Hd4L7VWGWqGUV3xZUUgicCmTU7kYwqVJXLvOL2dkZPintlKYmTyCRizvseV6p7dDsic
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final long[] e;
   public static final Integer[] f;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] k = new Object[57];
   public static final String[] l = new String[57];

   public m$$wAn5CxlqmyLKQRNxktqj1etGbkPi04Hd4L7VWGWqGUV3xZUUgicCmTU7kYwqVJXLvOL2dkZPintlKYmTyCRizvseV6p7dDsic() {
      super(b(-3298, 13616));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var21 = new String[4];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"831GOOCeMZProfrQ1luT",1529185972>())
         .length();
      char var17 = '!';
      int var25 = -1;

      label79:
      while (true) {
         byte var10000 = 1;
         String var10001 = var18.substring(++var25, var25 + var17);
         byte var10002 = -1;

         while (true) {
            label74: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               byte var60;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var67[var10006] = (char)(var67[var10006] ^ var60 ^ switch (var22 % 7) {
                     case 0 -> 79;
                     case 1 -> 84;
                     case 2 -> 41;
                     case 3 -> 6;
                     case 4 -> 58;
                     case 5 -> 64;
                     default -> 91;
                  });
                  var22++;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var60 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var60 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var54 = new String(var43).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var54;
                  if ((var25 += var17) >= var20) {
                     c = var21;
                     d = new String[4];
                     long var8 = 7561333402589040899L;
                     long[] var14 = new long[18];
                     int var11 = 0;
                     String var12;
                     int var13 = (var12 = (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"fSp2Csrw4or7oxqVeFEe",1583493786>())
                        .length();
                     byte var10 = 0;

                     label53:
                     while (true) {
                        byte var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10)
                           .getBytes(
                              (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"3B5XO2U4cjgPP4pTADkW",1972121471>()
                           );
                        long[] var27 = var14;
                        int var35 = var11++;
                        long var47 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var65 = var47 ^ var8;
                           switch (var55) {
                              case 0:
                                 var27[var35] = var65;
                                 if (var10 >= var13) {
                                    e = var14;
                                    f = new Integer[18];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                                       25258, 4877158009203019153L
                                    );
                                    long var0 = 4975444758474825024L;
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4;
                                    int var5 = (var4 = (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"XB5vzxesgRQss884WC5j",2076845753>())
                                       .length();
                                    byte var2 = 0;

                                    do {
                                       byte var37 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var37, var2)
                                          .getBytes(
                                             (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"qHtN0lJiYT22I1QeuLJE",426791783>()
                                          );
                                       int var38 = var3++;
                                       var65 = (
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
                                       byte var57 = -1;
                                       var6[var38] = var65;
                                    } while (var2 < var5);

                                    i = var6;
                                    j = new Long[3];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"p">(
                                       c(14477, 309791028920185885L), 3624825592061854L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var13 = (var12 = (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"3BWyPSTWt49IhU8surlB",710640096>())
                                    .length();
                                 var10 = 0;
                           }

                           byte var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10)
                              .getBytes(
                                 (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"QfFyI6Xo5VBI1i265SL4",1419754159>()
                              );
                           var27 = var14;
                           var35 = var11++;
                           var47 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var54;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label79;
                  }

                  var20 = (var18 = (String).m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo<"YbNGF6ZIeN2cBGaj2kFz",286413954>())
                     .length();
                  var17 = 4;
                  var25 = -1;
            }

            var10000 = 115;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 221 && var6 != 'P' && var6 != 211 && var6 != 234) {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 201) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'p') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 221) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'P') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 211) {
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
      k[0] = "17(N9x?>oF>cr?\"\u0007'V2gE[<f1+Jh\u0001E\u0012*mW!}m7rd2|\f;6\u0017\u0018sh\u001e1u\u0007P\u000b#Av\u0006$$\bSv7~?\u0011kw\u0005 7\u000bqR\u0006]\u0004\u001epl\u001c%89\\s9y(>Mz=C%\u0011TJ*a/7P\u0015  8\u0016uJ3";
      k[1] = ".llR\u001eP%c}\u001dcH6dtT";
      k[2] = int.class;
      l[2] = "java/lang/Integer";
      k[3] = void.class;
      l[3] = "java/lang/Void";
      k[4] = "9ab8]U0oaq\u001eX(ghwTS?|!wB]/cjxDIt]{dYT=O}qEW?`{BIJ?";
      k[5] = "&hx\u001ap\u0019(a?\u0012w\u0002e`rSVO\u001di1\u0000JO<U\u001d'*\u001b%F\fFR\u0012\u0011X\u0000\r  <ge;}\u0014\u001dy=$}\u001f9b\u00184/D\u0013cb:ON1K\u0003\u001bC\u0010(X>$O\u001a\t@./IN\fh!\u0014,, 4\u00134p\u001f\"@5 L\u0003\u001ce%\u001bKO,u\u0018!I";
      k[6] = "\u0003\u001f&\b]\u0007\n\u0011%A\u001e\n\u0012\u0019,GT\u0001\u0005\u0002eGB\u000f\u0015\u001d.HD\u001bN19AE\u0005\u0005\u001e?rI\u0018\u0005";
      k[7] = "\u000bc5:GD\u0002m6s\u0004I\u001ae?uNB\r~vv_B\u0004h=f\u0004y\r}-}XN\fM*s_F\rb,V_B\u0004h=f";
      k[8] = "mn%\u0006Q7d`&O\u0012:|h/IX1ksfJI1be-Z\u0012\u0014gu-Z]4Os/]Q=`u\n]U4jd:";
      k[9] = "a\u001daA?zh\u0013b\b|wp\u001bk\u000e6|g\u0000\",=xo\u0013b\u000b";
      k[10] = "\u001e,\u0017kI%\u0017\"\u0014\"\n(\u000f*\u001d$@#\u00181T'Q#\u0011'\u001f7\n\u000b\u000f$\u000f(A$\t\u0001\u000f,H.\u00181";
      k[11] = "*K\u001fmBS4C\u0005\"9s\tn";
      k[12] = "\u001b{\u001dbIc\u0010t\f-$g\u0010h8f\u0016z\u0014t\bf";
      k[13] = "6QDW\\\u0000?_G\u001e\u001f\r'WN\u0018U\u00060L\u0007\u001a^\u0001![Q\r\u001f,:SD\u0018_\u000b\u0016QG\rT\u0017!";
      k[14] = "\u0004VQ \u0003\u0005\u000fY@on\u0005\u000fDT";
      k[15] = "<\u007f\u007fL\u0014\u00057pn\u0003u\u000b<{jY";
      k[16] = "ozJ\u000eJ0as\r\u0006M+,r@GB\u000eWm\n+D\u000e6OQ\u000ev1jw=\u0004T-Gm!9j)J& /J\b2M\u00166JltTR\u0019E\t1U4Qa:6LT9k\u0019mHW&H\u0013WV\u0000\u0004b\u001ePj\u0014Ut7kQ\u0015\u0010q\u0010c-\u0006\u0017N\u000bg'\u001c\u0012\u0017.j+\u0015+N";
      k[17] = long.class;
      l[17] = "java/lang/Long";
      k[18] = "4?n\u0013\u0012\u001f4?yO\u001e\u0010.tyQ\u001e\u0005)\u0005)\fO";
      k[19] = "j\u0002g3\u0000Wj\u0002po\fXpIpq\fMw8 /]";
      k[20] = "i\u0011ei\fWi\u0011r5\u0000XsZr+\u0000Mt+'tU";
      k[21] = "K\u000f\u0002\u000fN7K\u000f\u0015SB8QD\u0015MB-V5@\u0015\u0011";
      k[22] = "\u0019zDCA\u001d\u0019zS\u001fM\u0012\u00031S\u0001M\u0007\u0004@\u0004\\\u001e";
      k[23] = "]b\"]-\u0005]b5\u0001!\nG)5\u001f!\u001f@Xb@w";
      k[24] = "\u0001\b-hJK\u0001\b:4FD\u001bC:*FQ\u001c2ou\u001e";
      k[25] = boolean.class;
      l[25] = "java/lang/Boolean";
      k[26] = "\u00162\u001c\u0016LD\u00162\u000bJ@K\fy\u000bT@^\u000b\bQ\t\u0010\u001f";
      k[27] = "\u0016\u0004SrO\u001f\u0016\u0004D.C\u0010\fOD0C\u0005\u000b>\u0015i\u0014G";
      k[28] = "3S\fRV#3S\u001b\u000eZ,)\u0018\u001b\u0010Z9.iJI\b\u007f";
      k[29] = "\u0006m rQ'\bdgzV<Ee*;q1\u0004Zh~]\u000fXqaiN+#GvT\u000f\nZxWrW:\u0013oBl\f2\u0012x;WP\n\u0011cf~\u000e\"Xk>}}*\u0019FtGA{\\aXhYy\u001cy>V@p\tiDqYy3klFr\u0003[o>~\r2,}MP\n\u007f-gw|O";
      k[30] = "/_\u0019yQ-/_\u000e%]\"5\u0014\u000e;]72eZc\n}";
      k[31] = "2y\u0017=w,2y\u0000a{#(2\u0000\u007f{6/CV!/u";
      k[32] = "u\f9.\u001a\u001f5\u0016\u007fK\u0011He\u0015N7N\u001f;(L\u0011K<)+?2\u001d<\u0014Ok99%w.iw\u001f\b\u00009:+K\txD;*\n)+13\t*\u0014u4<1L\u00012%D\"6&\u000b.37('-NL0K\u001e\u0016\tI%\u00154*H;.\u001b\u0001u\u0011R5E#r3~%\u001a_./\u00022\u0014\u000b/\u00129 \u0018\u0015ILy;\u001b\u0007.\u0015;7\u0005dsN`t\u0018\u001cuJ|-t";
      k[33] = "\tQM\u0002Ze\u001b]SdY3\u0016^^\u0004=g\u000bAM\u0007Z>IMSd";
      k[34] = "2L+3`\u00030\n(a\\\\1J4l0ng\bd4c93V=kl\u0007a\t?{\\R=]o0!K>I-\u000b<\u0001>D;t%U3QTed\u00001\t/u'P`64dg\u00018Ukv=V\\Wing\u00001Ln059f\r640A`\t*m\\";
      k[35] = "V\u0003tr\u0002WO\u0000`09OP\u001e\u007f.U}\u0004_!s9FMYt \u0002\u0010S\u0010\u007fI";
      k[36] = "\u00013G\u0007bt\\#CW\u001ekF%A\u000fq\u0010\u00013G\u0007bt\\#CW\u001e";
      k[37] = "j?1\bE[sk<\u001d*Ag{3\u001dFs06nB*]jh5\u001d\u0011OfvS\u001a\u0012Fxh,\u0003FKm\u0007";
      k[38] = "-D)\u0015yV\u007f\u0019&\bGOt\u001b+\u001f\"h@<\u000bxw\fs\u0010y\u001b%Q|\rG";
      k[39] = "8E\u0014@\u007f_3J\u000eN\u0010HyE\u0012L}G\u007f*\u0016I\u007fGd\u0011\u0004Ea!?MS\u0013l\u001ciOU@\u0010\u001cbA\f[rJoQ\u0010)";
      k[40] = "v^\u0010W\nQdR\u000e1\u0016\u0017eE\u0003K\f\f`>FJ\u001d\u0005lY\u001f\b\u0011\u001b\u000f\u0007\u0004A\u0002\th^FM\u001cjv^\u0010W\nQdR\u000e1";
      k[41] = "\u0004\u0015.-R7R\rshk=I\u001e\u007fl\u0017=Bs*n\u00049G\u0019-/\u0017=9L(z\u0002\"H\u000bq`\u0011P";
      k[42] = "neH8!{8}\u0015}\u0018`3n\u0014\u0004' 8j\u0000u`y\"yr;$w:q\u0003|}m)\u0003";
      k[43] = "4\u0015\u0014Z8Jb\u0018\u0004FJEy\u0019\u0014D6ErtAF%Aw\u001eF\u00076E\tKCR#Zx\f\u001aH0(";
      k[44] = "/{\u001e\u00191(7'\u0017JV( <\u0018\u001c:\u001aq{DDnM4 \u0017\u001d1v&,\t{3v|'G\u0006ls ?x";
      k[45] = "\n\nQJQ!\u0013\tE\bj9\f\u0017Z\u0016\u0006\u000bXV\u0006Aj0P\u0004\u0004\u001f\u0018g\u0003\fPq";
      k[46] = "iRU4=K4\u0018\n)\u0007]5\u0016s+hO=\u0007\\-\u0007K8\u0005\\6<Y4\u001b:`u\u000b4\t^/j@<jS6\u007f\\`\u0015An8\u0003X";
      k[47] = "f:\u000e7\u0014$0$G<}zg6U;\u0011H6w\ngA\u001fdr\f1Bdt1\\`}";
      k[48] = "<\u0000\fv#\u0004|\u001aJ\u0013(S,(Tb<=A3sw\u0001$>\u0014{k-\u0011J5yY$\u0011n!Ks<\u0014]\u001bnH\u0004\u001bn5MP\u0007Np\u0003^P*-o o\",1YFXm|?<#EP}\u0003K:Ea}\rI2QH\u0017<n(^\"}\u000fGBw|5>n6fR\b8d\"7*6\u000fo\u001aPst\u0003qyNs\"\u0019gB\\\u007f<\u007f";
      k[49] = "\u001aBc\u0001#g\u0002\u001ejRDg\u0015\u0005e\u0004(UCA<]\u007f\u0002\u0001\u0019j\u0005#9\u0013\u0015tc&9\u001e\u001bb\u0006>e\u0017H\u0005";
      k[50] = "j\u0005z\u0003){<\u001b3\b@%k\t!\u000f,\u0017:E{Y~@d\u000b!\u0002p=gE?Y@";
      k[51] = "o%,)\f$dk9x<E4e{b\u0004iGu\n.v*Bs9oZ&f\u007f\u0001]zr\u007fZ\u000b)F\\|h.W[EE,.*_$oIp)\u0001_~{7Sxw:\u007f&qeIet\u0014Q\r|D\u007f\f/Nb5\u007f\u0000hnXCx\u0001pmPYFrtX\\Wi\u0007aF#g/\u0019\u0013Ww|v*/Ly9kK*Gkjw,s\u0005gt\u0014";
      k[52] = "In:?M\nIik` _\u0006+s,QUgW:\u000bQuV<_5Ye\u00117g1EE\u001a[J.IC\u0013Ml0gKnN:3\u001ejcm\u007f\u0001a]GL:\u0017\u001aj\u001ax\\aDVDVziB\u0004Hxnk|XPn:\u0015pW\u0015x\\\u0003dwgns([\u0004LL9\u0001\u0010e\u001bI1QB\u0001Lef4Z]E6\u00012]KI>;2\u0019UA\u0007;jB\u0005F\u007f=n^\\*";
      k[53] = "e6Z?E^fxDduFj4Z2\u0019t>p\u0005iJ#es\\7\u0012F}/Udu\u0019<*\u00059\r\u001f86\\U";
      k[54] = "\u0004ON(f%\u0004H\u001fw\u000bpK\nK(IG\u001f\u0017\u0017*MY;\u001e6$Zy\u0004\u001e?!nJ\u000e\u0019\u0014zYD\u0007C\u0013\fVj\u0015T-6dK\u0016g\u0007\u0003It)\u0018\u0016 {n\u001dk\b*f~\u0004~,6[h\u0018\u007f))vJ\u0001_9:w_\u0018B2\u0004WP%\u001c-8Nx\b\u0019\u00078DO\u0002\u0019,F2n\u0017I\u0016!k,\u001bWu%vd\u0004\u001fO%2z\f&";
      k[55] = "\u001e7N\u0018\u001b\u0005LjA\u0005%\u001aIU\\\u000fD\u0000A\u000eY\u0015J\u0000I5K\u0019Tf";
      k[56] = "\u000e/*kD!\u001c#4\rYw\u000f+,fN\u001aG2tkQ`\u0007>#i#*\n~#\u007fYj\u0006)!\rZz\u0018)\"6Hv\u0006O";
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
            "me/mioclient/m$$wAn5CxlqmyLKQRNxktqj1etGbkPi04Hd4L7VWGWqGUV3xZUUgicCmTU7kYwqVJXLvOL2dkZPintlKYmTyCRizvseV6p7dDsic"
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
      int var2 = (var0 ^ -3299) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 164;
            case 1 -> 87;
            case 2 -> 123;
            case 3 -> 26;
            case 4 -> 20;
            case 5 -> 118;
            case 6 -> 230;
            case 7 -> 233;
            case 8 -> 131;
            case 9 -> 185;
            case 10 -> 99;
            case 11 -> 200;
            case 12 -> 66;
            case 13 -> 6;
            case 14 -> 252;
            case 15 -> 80;
            case 16 -> 255;
            case 17 -> 1;
            case 18 -> 67;
            case 19 -> 205;
            case 20 -> 90;
            case 21 -> 153;
            case 22 -> 227;
            case 23 -> 30;
            case 24 -> 88;
            case 25 -> 111;
            case 26 -> 42;
            case 27 -> 28;
            case 28 -> 44;
            case 29 -> 180;
            case 30 -> 5;
            case 31 -> 74;
            case 32 -> 98;
            case 33 -> 203;
            case 34 -> 146;
            case 35 -> 137;
            case 36 -> 38;
            case 37 -> 222;
            case 38 -> 234;
            case 39 -> 241;
            case 40 -> 202;
            case 41 -> 159;
            case 42 -> 37;
            case 43 -> 116;
            case 44 -> 181;
            case 45 -> 250;
            case 46 -> 243;
            case 47 -> 24;
            case 48 -> 216;
            case 49 -> 0;
            case 50 -> 107;
            case 51 -> 101;
            case 52 -> 151;
            case 53 -> 193;
            case 54 -> 105;
            case 55 -> 127;
            case 56 -> 72;
            case 57 -> 15;
            case 58 -> 174;
            case 59 -> 232;
            case 60 -> 18;
            case 61 -> 2;
            case 62 -> 197;
            case 63 -> 130;
            case 64 -> 91;
            case 65 -> 53;
            case 66 -> 238;
            case 67 -> 46;
            case 68 -> 4;
            case 69 -> 103;
            case 70 -> 179;
            case 71 -> 58;
            case 72 -> 135;
            case 73 -> 221;
            case 74 -> 236;
            case 75 -> 23;
            case 76 -> 251;
            case 77 -> 83;
            case 78 -> 183;
            case 79 -> 82;
            case 80 -> 166;
            case 81 -> 231;
            case 82 -> 235;
            case 83 -> 244;
            case 84 -> 147;
            case 85 -> 71;
            case 86 -> 133;
            case 87 -> 138;
            case 88 -> 148;
            case 89 -> 40;
            case 90 -> 96;
            case 91 -> 158;
            case 92 -> 124;
            case 93 -> 56;
            case 94 -> 94;
            case 95 -> 134;
            case 96 -> 144;
            case 97 -> 237;
            case 98 -> 110;
            case 99 -> 33;
            case 100 -> 57;
            case 101 -> 34;
            case 102 -> 115;
            case 103 -> 49;
            case 104 -> 11;
            case 105 -> 62;
            case 106 -> 209;
            case 107 -> 184;
            case 108 -> 76;
            case 109 -> 195;
            case 110 -> 150;
            case 111 -> 228;
            case 112 -> 246;
            case 113 -> 156;
            case 114 -> 204;
            case 115 -> 10;
            case 116 -> 218;
            case 117 -> 108;
            case 118 -> 16;
            case 119 -> 84;
            case 120 -> 206;
            case 121 -> 129;
            case 122 -> 48;
            case 123 -> 89;
            case 124 -> 210;
            case 125 -> 139;
            case 126 -> 95;
            case 127 -> 165;
            case 128 -> 43;
            case 129 -> 240;
            case 130 -> 61;
            case 131 -> 194;
            case 132 -> 104;
            case 133 -> 136;
            case 134 -> 55;
            case 135 -> 41;
            case 136 -> 93;
            case 137 -> 190;
            case 138 -> 78;
            case 139 -> 192;
            case 140 -> 170;
            case 141 -> 75;
            case 142 -> 248;
            case 143 -> 199;
            case 144 -> 102;
            case 145 -> 213;
            case 146 -> 226;
            case 147 -> 85;
            case 148 -> 140;
            case 149 -> 12;
            case 150 -> 45;
            case 151 -> 224;
            case 152 -> 162;
            case 153 -> 155;
            case 154 -> 169;
            case 155 -> 112;
            case 156 -> 249;
            case 157 -> 70;
            case 158 -> 177;
            case 159 -> 198;
            case 160 -> 27;
            case 161 -> 68;
            case 162 -> 35;
            case 163 -> 119;
            case 164 -> 142;
            case 165 -> 54;
            case 166 -> 132;
            case 167 -> 207;
            case 168 -> 172;
            case 169 -> 229;
            case 170 -> 161;
            case 171 -> 167;
            case 172 -> 36;
            case 173 -> 13;
            case 174 -> 47;
            case 175 -> 17;
            case 176 -> 160;
            case 177 -> 186;
            case 178 -> 254;
            case 179 -> 64;
            case 180 -> 65;
            case 181 -> 149;
            case 182 -> 51;
            case 183 -> 77;
            case 184 -> 187;
            case 185 -> 29;
            case 186 -> 253;
            case 187 -> 201;
            case 188 -> 7;
            case 189 -> 189;
            case 190 -> 52;
            case 191 -> 126;
            case 192 -> 211;
            case 193 -> 239;
            case 194 -> 163;
            case 195 -> 32;
            case 196 -> 122;
            case 197 -> 191;
            case 198 -> 145;
            case 199 -> 97;
            case 200 -> 154;
            case 201 -> 8;
            case 202 -> 3;
            case 203 -> 214;
            case 204 -> 178;
            case 205 -> 143;
            case 206 -> 100;
            case 207 -> 242;
            case 208 -> 81;
            case 209 -> 92;
            case 210 -> 196;
            case 211 -> 168;
            case 212 -> 175;
            case 213 -> 73;
            case 214 -> 109;
            case 215 -> 245;
            case 216 -> 50;
            case 217 -> 9;
            case 218 -> 247;
            case 219 -> 173;
            case 220 -> 63;
            case 221 -> 113;
            case 222 -> 121;
            case 223 -> 128;
            case 224 -> 141;
            case 225 -> 117;
            case 226 -> 208;
            case 227 -> 220;
            case 228 -> 19;
            case 229 -> 21;
            case 230 -> 182;
            case 231 -> 188;
            case 232 -> 225;
            case 233 -> 39;
            case 234 -> 114;
            case 235 -> 25;
            case 236 -> 31;
            case 237 -> 157;
            case 238 -> 60;
            case 239 -> 219;
            case 240 -> 69;
            case 241 -> 152;
            case 242 -> 171;
            case 243 -> 215;
            case 244 -> 59;
            case 245 -> 212;
            case 246 -> 79;
            case 247 -> 125;
            case 248 -> 14;
            case 249 -> 106;
            case 250 -> 223;
            case 251 -> 120;
            case 252 -> 176;
            case 253 -> 22;
            case 254 -> 86;
            default -> 217;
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

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12086;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   public static Field s(long var0) {
      int var2 = q(var0);
      Object var3 = k[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = l[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               k[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
                  if (var11 != null) {
                     k[var2] = var11;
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
               var10 = r(1085298015363957L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19600) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = k[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = l[var2];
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
               k[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(1085298015363957L);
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
                     k[var2] = var17;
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
               var21 = r(1085298015363957L);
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
      if (l[var2] != null) {
         return var2;
      } else {
         Object var3 = k[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 47;
               case 2 -> 18;
               case 3 -> 39;
               case 4 -> 25;
               case 5 -> 0;
               case 6 -> 9;
               case 7 -> 49;
               case 8 -> 6;
               case 9 -> 26;
               case 10 -> 27;
               case 11 -> 42;
               case 12 -> 34;
               case 13 -> 32;
               case 14 -> 44;
               case 15 -> 54;
               case 16 -> 58;
               case 17 -> 60;
               case 18 -> 59;
               case 19 -> 62;
               case 20 -> 61;
               case 21 -> 23;
               case 22 -> 17;
               case 23 -> 16;
               case 24 -> 38;
               case 25 -> 1;
               case 26 -> 14;
               case 27 -> 3;
               case 28 -> 33;
               case 29 -> 37;
               case 30 -> 55;
               case 31 -> 45;
               case 32 -> 20;
               case 33 -> 24;
               case 34 -> 4;
               case 35 -> 41;
               case 36 -> 57;
               case 37 -> 15;
               case 38 -> 56;
               case 39 -> 13;
               case 40 -> 63;
               case 41 -> 50;
               case 42 -> 31;
               case 43 -> 10;
               case 44 -> 43;
               case 45 -> 28;
               case 46 -> 48;
               case 47 -> 7;
               case 48 -> 46;
               case 49 -> 5;
               case 50 -> 29;
               case 51 -> 22;
               case 52 -> 2;
               case 53 -> 36;
               case 54 -> 12;
               case 55 -> 30;
               case 56 -> 11;
               case 57 -> 19;
               case 58 -> 8;
               case 59 -> 40;
               case 60 -> 21;
               case 61 -> 35;
               case 62 -> 51;
               default -> 53;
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

            l[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
      Object var4 = k[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(l[var2]);
            k[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public void exec(LiteralArgumentBuilder var1) {
      e<"É">(
         var1,
         e<"É">(
            e<"p">(b(-3297, -19011), e<"p">(2536782629791052L), 2771572165923381L),
            (Command)var1x -> {
               String var2 = (String)e<"É">(var1x, b(-3300, 1927), String.class, 3293968722894181L);
               e<"É">(
                  this,
                  var2,
                  (
                        (
                                 b(5845, 7971535835747039727L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              >>> 3
                           | (
                                 b(24737, 3057895070432874393L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              << b(12442, 8829218098416918445L)
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 1,
                  2294515219516166L
               );
               return 1;
            },
            3093695370476501L
         ),
         2981126618927011L
      );
      e<"É">(
         var1,
         (Command)var1x -> {
            e<"É">(
               this,
               e<"É">(
                  this,
                  (
                           ~(
                                    (
                                          b(7047, 6331616417332606132L) >>> b(30505, 7034385458656237591L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                & b(9609, 8390474290819762877L)
                                       )
                                       & b(14147, 4730272806679058549L)
                                 )
                                 + 1
                              & b(14147, 4730272806679058549L)
                        )
                        << b(24675, 4013987323351519059L)
                     | (
                           b(20201, 4520913742500487644L) & b(14147, 4730272806679058549L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(24675, 4013987323351519059L)
                                 & b(14147, 4730272806679058549L)
                        )
                        & b(14147, 4730272806679058549L),
                  3410453914139432L
               ),
               (
                        (int)(
                              c(338, 7097248205413109187L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(14147, 4730272806679058549L)
                                 )
                           )
                           & b(14147, 4730272806679058549L)
                     )
                     << b(24675, 4013987323351519059L)
                  | (int)(
                        (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(24675, 4013987323351519059L)
                                 & b(14147, 4730272806679058549L)
                           )
                           - c(11291, 4495432686879858825L)
                     )
                     & b(14147, 4730272806679058549L),
               2294515219516166L
            );
            return 1;
         },
         2897640135397139L
      );
   }

   public static String m$$HukWf1NtzrmobRemS5qV2lHV6spapnSba6nXBBN4oywMCKysAzzF1NpduHNnh481SObnh4nerTcCRBigNhvUq92k1wURMhMLo(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{123, 84, -43, -113, 77, 10, 44, -88, 73, 99, 13, -115, 89, -50, -23, -117, -87, 31, -121, 89};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public String m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS(int var1) {
      return e<"É">(
         e<"É">(e<"É">(e<"p">(2719785049913180L), 3903413528487308L), "-", "", 3950053972893348L),
         0,
         (
               b(12861, 6799226056888655106L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & ~var1
                     )
                  ^ ~var1
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & var1
            ),
         2836995263853282L
      );
   }

   public void m$$hDt2szUFR7PhV5qaPU2azEI6Sc4cdAD0h7e991ivEjL9JVx4I6r0msXNaJJJS9tTKl3Fs7rWtCfiXk51mgm4lXv9O3Ntff3oR(String var1, int var2) {
      try {
         if (e<"É">(var1, 2337250285894036L)
            > (
               (
                     (
                              (
                                    (
                                             b(10410, 4189572947818219415L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> b(16542, 6887756279376932793L)
                                       | (
                                             b(8718, 3390342825503198504L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << b(23949, 7466032189222875839L)
                                 )
                                 ^ var2
                           )
                           >>> 3
                        | (
                              (
                                    (
                                             b(8718, 3390342825503198504L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          >>> b(7693, 8739561795417452849L)
                                       | (
                                             b(8718, 3390342825503198504L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   + var2
                                          )
                                          << b(19447, 2996341407680849094L)
                                 )
                                 ^ var2
                           )
                           << b(23986, 3113693602212180619L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            )) {
            return;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      if (e<"É">(
            e<"É">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 2528060051894869L), 3375223642674508L
         )
         != null) {
         e<"É">(
            e<"É">(
               e<"É">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 2528060051894869L),
               3541427281456087L
            ),
            e<"p">("", 3515043769892023L),
            3769693172645676L
         );
         ServerInfo var3 = e<"É">(
            e<"É">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 2528060051894869L), 3375223642674508L
         );
         e<"p">(
            new MultiplayerScreen(new TitleScreen()),
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge,
            e<"p">(var3.field_3761, 2657635828818381L),
            var3,
            true,
            null,
            2404374970231861L
         );
      }

      ((Df9Mg3BbxceCzqoSw6iaRMouqL7Orq3FY3id4P3AWIr2hPW3EUiCumTI7jGMbJRqsd4W6UY3rfwICdzgiPPDuLio9QMVnYjnZ)e<"É">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 3172271397883664L
         ))
         .setUsername(var1);
      e<"p">(
         e<"p">(
            new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
               .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var1)
               .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(b(-3299, 1044)),
            3156897633206117L
         ),
         e<"p">(-1, 3827667986128341L),
         3682337207768114L
      );
   }
}
