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
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final long[] e;
   public static final Integer[] f;
   public static final Object[] i = new Object[27];
   public static final String[] j = new String[27];

   public m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU() {
      super(b(17462, -17464));
      e<"p">(this, new String[]{b(17460, 21209)}, 1555614322673379L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var17 = new String[4];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"vwjgrr137gNIxddS6PJk",303148418>())
         .length();
      char var13 = '\n';
      int var21 = -1;

      label70:
      while (true) {
         byte var10000 = 51;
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
                     case 0 -> 97;
                     case 1 -> 122;
                     case 2 -> 116;
                     case 3 -> 89;
                     case 4 -> 63;
                     case 5 -> 64;
                     default -> 16;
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
                     c = var17;
                     d = new String[4];
                     long var4 = 5109297218808931198L;
                     long[] var10 = new long[7];
                     int var7 = 0;
                     String var8;
                     int var9 = (var8 = (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"U9AbvlUleZ6vBiznqlhA",1499242909>())
                        .length();
                     byte var6 = 0;

                     label44:
                     while (true) {
                        byte var30 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var30, var6)
                           .getBytes(
                              (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"tD4E6ogrK9afKMtAB7W2",1392255649>()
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
                                    e = var10;
                                    f = new Integer[7];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                                       24800, 9154416241876352801L
                                    );
                                    long var2 = 4197005808835570261L;
                                    long var44 = 8878778653891016347L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"s">(
                                       var0, 1330798895465119L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var23[var31] = var60;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var9 = (var8 = (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"4qR1xsbtz0mq4ae4g8zs",1179502946>())
                                    .length();
                                 var6 = 0;
                           }

                           byte var32 = var6;
                           var6 += 8;
                           var11 = var8.substring(var32, var6)
                              .getBytes(
                                 (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"X8zMeuYbdsG33zw8b7aC",799058462>()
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

                  var16 = (var14 = (String).m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP<"YSla9tb2mI7Nyem0TAOr",1828133788>())
                     .length();
                  var13 = 2;
                  var21 = -1;
            }

            var10000 = 42;
            var10001 = var14.substring(++var21, var21 + var13);
            var10002 = 0;
         }
      }
   }

   public static void e() {
      i[0] = "<i,\u0018Y\"5g/Q\u001a/-o&WP$:toTA$3b$D\u001a\u00016r$DU!\u001et&CY(1r\u0003C]!;c3";
      i[1] = "\u0013M!]3+\u001aC\"\u0014p&\u0002K+\u0012:-\u0015Pb01)\u001dC\"\u0017";
      i[2] = "Cm0G\u0006\u0017Jc3\u000eE\u001aRk:\b\u000f\u0011Eps\u000b\u001e\u0011Lf8\u001bE9Re(\u0004\u000e\u0016T@(\u0000\u0007\u001cEp";
      i[3] = "\\Yl\u0015NhRP+\u001dIs\u001fQf\\h>gX%\u000ft>Fd\t(\u0014j_w\u0018Ilcki\u0014\u0002\u001eQFVq4CegH)+CnCS\f;\u00115iRv5q?Kz\u0017\u0014}aRi*+qksq: w?vY5\u001b\u0012]Z\u0005\u0007;NnXq!/rrfT1\u0014u>VD\f.w";
      i[4] = "\u007fUZ\u0007ExtZKH8`g]B\u0001";
      i[5] = "|\u0015q\u0005f\u0010r\u001c6\ra\u000b?\u001d{Ln.D\u00021 h.% j\u0005Z\u0011y\u0018\u0006\u000fx\rT\u0002\u001a2F\tYI\u001b$f(!\"-=fLg;i\u0012i)\":\u000fZM\u001a%#o2G9~'l-d3D9;\u000fN>C\u0005/^X\u0017x>.\u001b]0pB=\u001cb+tH'\u0019;\u000eyD. b";
      i[6] = long.class;
      j[6] = "java/lang/Long";
      i[7] = int.class;
      j[7] = "java/lang/Integer";
      i[8] = "eM(\u001c\u0012\u007feM?@\u001ep\u007f\u0006?^\u001eexwn\u0007I'";
      i[9] = "`\u0019G%(-`\u0019Py$\"zRPg$7}#\u00058q";
      i[10] = "j\u0016_Ca\\j\u0016H\u001fmSp]H\u0001mFw,\u0019X?\u0000";
      i[11] = void.class;
      j[11] = "java/lang/Void";
      i[12] = "OT\u000e%%\fA]I-\"\u0017\f\\\u0004l\u001e\u0016U\\w\u0000\u001a1kEV0!.Cump%\u0004p\u0007S\f\u000eQhwQ\u0000\u0002 Mh\u00151}-PbI\u0018\u001f0zrn\u000e=RX~Rqz;nCZ?\u007f\u0006o~M\f|PSYh!uSXkI#\u001c\u000fVga.-!gKp:&\u0010l_kp~";
      i[13] = boolean.class;
      j[13] = "java/lang/Boolean";
      i[14] = "M\u000f\\i\u0014p8/Wf\u0005?E7Da\fv-";
      i[15] = "p\u001cG\u0000\u00055~\u0015\u0000\b\u0002.3\u0014MI\u001ahS\r\u001b\u0017U\u001eJK3\t\u0014k{\u00171?\u0004#$?\\7U\tS-\u001e \u000b.k!.\u001d/#n\r'\f\n\bV\u00131=\b\f[<\u0002+\b7%;\u0006\u00144n|+3\b=\u001bI .&\u000eb%\b(.\u0001#U\u0016>\u000f\u0016 NH\"?.5v?Z=5";
      i[16] = ")A1Qb\u001a\"N \u001e\u0003\u0014)E$D";
      i[17] = "\bRJNQ\u000fU\nE[(\u0017[GNND%\n\u000b\u0014\u0018\u0016r\bJ\u0015\u0013N\u000fR\nR\u0013(";
      i[18] = "\u00112\u0000n5K_a\u0003sW/\u001c\u007fMmo\u0003oo<!\u001d@ji\u000f`1LNe7R\u0011\u0018W@=&-6Tr\u0018X0/m6\u0018%4NGSF&j5Va\u0001\\\u0013\u001d\u0012e\u0010~\u000e#Mn\"^f\u0016le: %\b\u001de6g\u00052kb7\u007f\u0006:q\\D{36\u007fs1n-IO5/\u001ck\u0011V4\u0017c)KB3}!k\nO7F#)NR\u000e";
      i[19] = "i\u0000V;&\u00153@\u0011;@\r:\r\rf,?nIR=\u007fhj\u0016\u001f?0R5K\u0001b@W%\u0011\u0006b|\n-@\u0004\u0001";
      i[20] = "V4fHYh\bh`\u000e(nJx5\u0011sG*/9\u0012D:\b,17\u0012@<;\u001c6Ga*/o7dV-4\u0011/X7\u001bhf\u001ai{;\r&\u001chE,k&Iu7W\u0006\u0006\u000fhd\u001a:.,\u00191\u001f5/$iT4(-\u0013Z7?\u0017\u00031G4>$`0cG=1$\u001dI[8*\u0019v\u00197Vd=\u0006Iz\u0018e_";
      i[21] = ".OTu158\u0013\u0003Ng9.\u0015O2g2CG\fvw+/\u0013^#4Iz\u000fP*2v>\u0001[!\n";
      i[22] = "dN\u0019\u001al+8W\u0012\u001d\u00012r\u0002!]>\r$\u0014\u001b\u000bc\r5K!,?\u000e>v\u000e5z3\u000eh;+|9!R9\u0004N\u0015\u0011\u001e 7j7\u001f`.\f^':\u0015\u001c a\u0010d\u007f.\u001fz\u001e%h5;@>\u0004e\u0015\u0003~\u0006\u0001S\u001d#P8\u0001BB\u0018L*a\u0010:\t|\u00179l0\u001aJ3dn\u001fehgo\u0013\u0004\t9%o_|Zs75M@\u0007{f7.";
      i[23] = "g[yV|z;BrQ\u0011b<GqSxb]\u0000-D-t=ZrYq\u00060\nz\u0012*z&V-)";
      i[24] = "x@\u001bIX\u0010n\u001cLr\u001f\fx\u0017}K\u0012\u000eqIB\u000f\u001c\u0005zqD\u0003\u0001\b-N\u0000\r\n\u0003\u0015";
      i[25] = "\u000f\u0000'{\u007f%P]9&\u000fz_\u001b5\"cH\t_l{4\u001f\tV8y}\u007fS\t%%\u000f\"U\u0015k55}\b\u000b6E";
      i[26] = "{/dP_Qq?vI.]>xQYbeH/DiAyom{c`\u0002{;]\rDaM0gO^AC+Y\u000fi^P\u0016AU\u0012TT\u0014 mhzB/V\u000bAR/e,\u000e\u001fv,k-\nsWl;$qkJVkmBmX/\u0018{\fd\u0006-+\\p@IR3'nHG\u007f\u0016C2\u0013\u0004i6%\t\u0011F-+\u001c\r\\Xy7 PT\t{T";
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
            "me/mioclient/m$$xl5oci6Q66riRzaB2EDPl9sjMwxQ8s0lVDeGE5lsadU5l0PkCAypJJ8X8UqeXmm6OstQzM7XZJtALatPLsQBgSKQHuXgVCfWU"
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
         if (var6 != 193 && var6 != 252 && var6 != 233 && var6 != 186) {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'p') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 's') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 193) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 252) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 233) {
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

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24516;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ 17462) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 188;
            case 1 -> 29;
            case 2 -> 4;
            case 3 -> 174;
            case 4 -> 149;
            case 5 -> 40;
            case 6 -> 131;
            case 7 -> 238;
            case 8 -> 223;
            case 9 -> 45;
            case 10 -> 142;
            case 11 -> 134;
            case 12 -> 13;
            case 13 -> 151;
            case 14 -> 111;
            case 15 -> 71;
            case 16 -> 177;
            case 17 -> 84;
            case 18 -> 176;
            case 19 -> 201;
            case 20 -> 42;
            case 21 -> 242;
            case 22 -> 198;
            case 23 -> 140;
            case 24 -> 224;
            case 25 -> 22;
            case 26 -> 156;
            case 27 -> 219;
            case 28 -> 173;
            case 29 -> 115;
            case 30 -> 228;
            case 31 -> 248;
            case 32 -> 66;
            case 33 -> 89;
            case 34 -> 148;
            case 35 -> 32;
            case 36 -> 137;
            case 37 -> 10;
            case 38 -> 21;
            case 39 -> 172;
            case 40 -> 129;
            case 41 -> 178;
            case 42 -> 239;
            case 43 -> 181;
            case 44 -> 121;
            case 45 -> 213;
            case 46 -> 116;
            case 47 -> 189;
            case 48 -> 187;
            case 49 -> 82;
            case 50 -> 50;
            case 51 -> 157;
            case 52 -> 120;
            case 53 -> 92;
            case 54 -> 108;
            case 55 -> 231;
            case 56 -> 254;
            case 57 -> 199;
            case 58 -> 127;
            case 59 -> 232;
            case 60 -> 240;
            case 61 -> 226;
            case 62 -> 90;
            case 63 -> 200;
            case 64 -> 14;
            case 65 -> 97;
            case 66 -> 220;
            case 67 -> 216;
            case 68 -> 227;
            case 69 -> 35;
            case 70 -> 190;
            case 71 -> 91;
            case 72 -> 225;
            case 73 -> 52;
            case 74 -> 98;
            case 75 -> 209;
            case 76 -> 2;
            case 77 -> 212;
            case 78 -> 126;
            case 79 -> 237;
            case 80 -> 70;
            case 81 -> 145;
            case 82 -> 58;
            case 83 -> 83;
            case 84 -> 43;
            case 85 -> 141;
            case 86 -> 75;
            case 87 -> 229;
            case 88 -> 16;
            case 89 -> 80;
            case 90 -> 12;
            case 91 -> 215;
            case 92 -> 26;
            case 93 -> 160;
            case 94 -> 193;
            case 95 -> 175;
            case 96 -> 60;
            case 97 -> 54;
            case 98 -> 182;
            case 99 -> 158;
            case 100 -> 124;
            case 101 -> 230;
            case 102 -> 153;
            case 103 -> 34;
            case 104 -> 65;
            case 105 -> 195;
            case 106 -> 17;
            case 107 -> 196;
            case 108 -> 8;
            case 109 -> 211;
            case 110 -> 118;
            case 111 -> 130;
            case 112 -> 86;
            case 113 -> 170;
            case 114 -> 38;
            case 115 -> 94;
            case 116 -> 104;
            case 117 -> 214;
            case 118 -> 95;
            case 119 -> 191;
            case 120 -> 15;
            case 121 -> 109;
            case 122 -> 7;
            case 123 -> 136;
            case 124 -> 146;
            case 125 -> 152;
            case 126 -> 255;
            case 127 -> 179;
            case 128 -> 125;
            case 129 -> 250;
            case 130 -> 49;
            case 131 -> 78;
            case 132 -> 234;
            case 133 -> 150;
            case 134 -> 56;
            case 135 -> 147;
            case 136 -> 36;
            case 137 -> 72;
            case 138 -> 171;
            case 139 -> 39;
            case 140 -> 245;
            case 141 -> 23;
            case 142 -> 67;
            case 143 -> 79;
            case 144 -> 166;
            case 145 -> 168;
            case 146 -> 210;
            case 147 -> 117;
            case 148 -> 197;
            case 149 -> 122;
            case 150 -> 143;
            case 151 -> 1;
            case 152 -> 68;
            case 153 -> 164;
            case 154 -> 77;
            case 155 -> 46;
            case 156 -> 18;
            case 157 -> 96;
            case 158 -> 59;
            case 159 -> 207;
            case 160 -> 128;
            case 161 -> 69;
            case 162 -> 41;
            case 163 -> 217;
            case 164 -> 236;
            case 165 -> 185;
            case 166 -> 64;
            case 167 -> 206;
            case 168 -> 192;
            case 169 -> 9;
            case 170 -> 76;
            case 171 -> 203;
            case 172 -> 165;
            case 173 -> 205;
            case 174 -> 57;
            case 175 -> 222;
            case 176 -> 74;
            case 177 -> 11;
            case 178 -> 132;
            case 179 -> 73;
            case 180 -> 167;
            case 181 -> 107;
            case 182 -> 235;
            case 183 -> 208;
            case 184 -> 138;
            case 185 -> 51;
            case 186 -> 61;
            case 187 -> 112;
            case 188 -> 244;
            case 189 -> 101;
            case 190 -> 102;
            case 191 -> 88;
            case 192 -> 19;
            case 193 -> 161;
            case 194 -> 184;
            case 195 -> 53;
            case 196 -> 253;
            case 197 -> 93;
            case 198 -> 63;
            case 199 -> 202;
            case 200 -> 119;
            case 201 -> 180;
            case 202 -> 155;
            case 203 -> 169;
            case 204 -> 114;
            case 205 -> 3;
            case 206 -> 99;
            case 207 -> 247;
            case 208 -> 87;
            case 209 -> 27;
            case 210 -> 135;
            case 211 -> 194;
            case 212 -> 162;
            case 213 -> 62;
            case 214 -> 163;
            case 215 -> 31;
            case 216 -> 105;
            case 217 -> 246;
            case 218 -> 47;
            case 219 -> 30;
            case 220 -> 103;
            case 221 -> 249;
            case 222 -> 55;
            case 223 -> 48;
            case 224 -> 100;
            case 225 -> 251;
            case 226 -> 24;
            case 227 -> 241;
            case 228 -> 85;
            case 229 -> 218;
            case 230 -> 159;
            case 231 -> 252;
            case 232 -> 33;
            case 233 -> 81;
            case 234 -> 221;
            case 235 -> 144;
            case 236 -> 44;
            case 237 -> 243;
            case 238 -> 233;
            case 239 -> 110;
            case 240 -> 5;
            case 241 -> 133;
            case 242 -> 37;
            case 243 -> 123;
            case 244 -> 204;
            case 245 -> 154;
            case 246 -> 106;
            case 247 -> 183;
            case 248 -> 6;
            case 249 -> 20;
            case 250 -> 25;
            case 251 -> 186;
            case 252 -> 0;
            case 253 -> 113;
            case 254 -> 28;
            default -> 139;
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
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               i[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
                  if (var11 != null) {
                     i[var2] = var11;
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
               var10 = r(1130184406876847L);
            }
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = j[var2];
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
               i[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(1130184406876847L);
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
                     i[var2] = var17;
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
               var21 = r(1130184406876847L);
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
      if (j[var2] != null) {
         return var2;
      } else {
         Object var3 = i[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 34;
               case 2 -> 53;
               case 3 -> 50;
               case 4 -> 35;
               case 5 -> 21;
               case 6 -> 58;
               case 7 -> 22;
               case 8 -> 29;
               case 9 -> 52;
               case 10 -> 42;
               case 11 -> 17;
               case 12 -> 6;
               case 13 -> 16;
               case 14 -> 32;
               case 15 -> 44;
               case 16 -> 3;
               case 17 -> 31;
               case 18 -> 7;
               case 19 -> 60;
               case 20 -> 26;
               case 21 -> 51;
               case 22 -> 63;
               case 23 -> 43;
               case 24 -> 54;
               case 25 -> 23;
               case 26 -> 10;
               case 27 -> 1;
               case 28 -> 40;
               case 29 -> 56;
               case 30 -> 25;
               case 31 -> 45;
               case 32 -> 49;
               case 33 -> 4;
               case 34 -> 59;
               case 35 -> 15;
               case 36 -> 9;
               case 37 -> 46;
               case 38 -> 30;
               case 39 -> 61;
               case 40 -> 11;
               case 41 -> 20;
               case 42 -> 39;
               case 43 -> 19;
               case 44 -> 5;
               case 45 -> 0;
               case 46 -> 38;
               case 47 -> 28;
               case 48 -> 2;
               case 49 -> 18;
               case 50 -> 37;
               case 51 -> 12;
               case 52 -> 62;
               case 53 -> 33;
               case 54 -> 36;
               case 55 -> 55;
               case 56 -> 47;
               case 57 -> 14;
               case 58 -> 41;
               case 59 -> 48;
               case 60 -> 24;
               case 61 -> 8;
               case 62 -> 13;
               default -> 27;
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

            j[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
      Object var4 = i[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(j[var2]);
            i[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public void exec(LiteralArgumentBuilder var1) {
      e<"p">(
         (LiteralArgumentBuilder)e<"p">(
            var1,
            e<"p">(
               e<"s">(b(17463, -17950), 1631492840202035L),
               (Command)var1x -> {
                  try {
                     if (!e<"p">(this, 1421672312482101L)) {
                        e<"s">(
                           (
                                    b(10515, 7557208971198035667L) >>> b(6391, 2167967019181295408L) & b(22683, 1841309187233417053L)
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> b(8418, 2145296883435798304L)
                                          & b(999, 7176018295929101346L)
                                 )
                                 << b(8418, 2145296883435798304L)
                              | (b(419, 670967584583376487L) & b(999, 7176018295929101346L))
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(999, 7176018295929101346L)
                                    )
                                 & b(999, 7176018295929101346L),
                           1883455150347701L
                        );
                     }

                     return 1;
                  } catch (InvalidIdentifierException var2) {
                     throw a(var2);
                  }
               },
               1504074423753460L
            ),
            1712561859051641L
         ),
         (Command)var1x -> {
            try {
               if (!e<"p">(this, 1421672312482101L)) {
                  e<"p">(
                     e<"p">(
                        m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3944,
                        1238791640456081L
                     ),
                     e<"s">(b(17461, -6277), 1776478788411859L),
                     1397720294385768L
                  );
               }

               return 1;
            } catch (InvalidIdentifierException var2) {
               throw a(var2);
            }
         },
         1504074423753460L
      );
   }

   public static String m$$jqVrvoy32UfNEcSqCmRLjG7Y1aKeZw2nFXYxJWpqlwlMqt0vjQsgfCXVCWHbcaHiJdmVhqqZwCDxcYsLsE1oxQRQ5Zot0OrDP(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{81, 99, -107, 16, -106, -77, 13, 97, 71, -22, -69, 54, 102, -102, -99, 78};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 16];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
