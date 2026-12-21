package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.tree.CommandNode;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.m..O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static final String m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz stopwatch = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   public boolean m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final long[] e;
   public static final Integer[] f;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] k = new Object[81];
   public static final String[] l = new String[81];

   public m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj() {
      super(b(23686, 7286));
      e<"Æ">(m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg, this, 4305501584312753L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var21 = new String[7];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"7uifFhfsao1TByEuj7i6",986583628>())
         .length();
      char var17 = 20;
      int var26 = -1;

      label88:
      while (true) {
         byte var10000 = 113;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label83: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               byte var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               byte var66;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 64;
                     case 1 -> 27;
                     case 2 -> 9;
                     case 3 -> 54;
                     case 4 -> 44;
                     case 5 -> 79;
                     default -> 66;
                  });
                  var22++;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var66 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var66 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var59 = new String(var46).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var59;
                  if ((var26 += var17) >= var20) {
                     c = var21;
                     d = new String[7];
                     long var8 = 7923250155604391968L;
                     long[] var14 = new long[28];
                     int var11 = 0;
                     String var12;
                     int var13 = (var12 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"dCfHMikuXMAU0z187baH",1204470524>())
                        .length();
                     byte var10 = 0;

                     label62:
                     while (true) {
                        byte var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10)
                           .getBytes(
                              (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"bYlWiuvVnd0td1aFTtJn",261116365>()
                           );
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    e = var14;
                                    f = new Integer[28];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                                       9201, 3540818903618607115L
                                    );
                                    long var0 = 5189967216824271223L;
                                    long[] var6 = new long[8];
                                    int var3 = 0;
                                    String var4;
                                    int var5 = (var4 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"kT5pfAwQf99hSH7N2ixF",1766560461>())
                                       .length();
                                    byte var2 = 0;

                                    label52:
                                    while (true) {
                                       byte var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2)
                                          .getBytes(
                                             (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"geY0ZNG8l2k3BmyyXEVY",1716528330>()
                                          );
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   i = var6;
                                                   j = new Long[8];
                                                   āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"ö">(
                                                      c(774, 8778502539213368674L), 4807990258696745L
                                                   );
                                                   m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL = b(
                                                      23687, 14098
                                                   );
                                                   return;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var5 = (var4 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"nRFaTzSHkwT6o374rDbS",1818163569>())
                                                   .length();
                                                var2 = 0;
                                          }

                                          byte var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2)
                                             .getBytes(
                                                (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"N0hHwPjSD6EPdpwcltwL",2057614628>()
                                             );
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var62 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var37] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var13 = (var12 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"yniBbrzX1I0q887rKJmB",309330187>())
                                    .length();
                                 var10 = 0;
                           }

                           byte var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10)
                              .getBytes(
                                 (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"jnxtHpipDDKi911RKWc4",239852147>()
                              );
                           var28 = var14;
                           var37 = var11++;
                           var50 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var59;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label88;
                  }

                  var20 = (var18 = (String).m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd<"iufa0qGBM5znDhjNE2sl",76277107>())
                     .length();
                  var17 = 21;
                  var26 = -1;
            }

            var10000 = 103;
            var10001 = var18.substring(++var26, var26 + var17);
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
         if (var6 != 186 && var6 != 'D' && var6 != 193 && var6 != 240) {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 198) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 246) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 186) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'D') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 193) {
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
      k[0] = "\tc\u000f1Yl\u0000m\fx\u001aa\u0018e\u0005~Pj\u000f~LlAd\ri\u0011k]l\u0004\"1jSd\u000f\u007f\u0016v[m\u0019";
      k[1] = "?.I\u0010f\u0017!&S_\u0004\u000b&;";
      k[2] = "v<JTb=\u007f2I\u001d!0g:@\u001bk;p!\t\u000e}7p}u\u0015`&V<J\u0017n<q\u001dH\u001ej";
      k[3] = "\u000b\u0017\tVb\f\u0015\u001f\u0013\u0019\u000f\u0016\r\u001a\u001aT8\u0010\u000e\u0018";
      k[4] = "-)t\u001fOE3!nP\u0012D5-c\u0013Oc3:g\u001f\f";
      k[5] = "\u001ab-\u001cW%\u0004j7S\u001f%\u001e`/\u0014\u0016>^S)\u0018\u001d9\u0013b/\u0018";
      k[6] = "[vMq9+U\u007f\ny>0\u0018~G8c(\u0000E\u000fH\u001a-c$Ts\u0017}xj\u001aO5}E^Zf=4qV\u0017L\u0014\u0000\u000ev+S\u00061Z\\\u0019H\b'\u0003ARo>\u000bb`.i?\u0011Pc:I2+Le9Y\u00144\u0004g\u0007w5\u0017\u000fV\nW\"\fZ \u000fDg\rSY-,\u0012\u0006X}\u0010E:";
      k[7] = "(\r/L\u000f;#\u0002>\u0003h#'\u001e8OM2";
      k[8] = int.class;
      l[8] = "java/lang/Integer";
      k[9] = "N\u001f!D+MN\u001f6\u0018'BTT6\u0006'WS%g_p\u0015";
      k[10] = "5&~Bk\u0018;/9Jl\u0003v.t\u000bh#>:\u0000\u001c@:\u0019\u00133CP\u001e\u001a\u0014*ZR\u001d\u001e\u0015\u001c~5C29\u0016AL\u000f666WV 2w7bH\u0006\u0002{dgP!\u000e\r\tyJ#1\n*ap\u0011i+\u001fNq\u0002;*'XO@\u001f\u0015gjN\u001632bEM2-'\u0012I[<4\u0002\u001fAD";
      k[11] = "'X^p[R'XI,W]=\u0013I2WH:b\u0018k\u000f\r";
      k[12] = "1rUwF\u00191rB+J\u0016+9B5J\u0003,H\u0013o\u0018I";
      k[13] = "%wUA\u0017p;\u007fO\u000e_p!uWIVkaPVNZq&yM";
      k[14] = boolean.class;
      l[14] = "java/lang/Boolean";
      k[15] = "\u0018\u0002&C\u0007F\u0016\u000baK\u0000][\n,\n'P\u001a5nO\u000bnF\u001egX\u0018J=(peYkD\u0017QC\u0001[\r\u0000D]ZS\f\u0017=f\u0006k\u000f\f`OXCF\u00048L+K\u0007)rv\u0017\u001aB\u000e^Y\u000f\u0018\u0002\u00168g\u0016\u0011\u0017\u0006B@\u000f\u0018-\u0004jw$bE\u00008O[S2\u0012Ka\\\u001e3\bqM\u0019";
      k[16] = "}\u0015?O\bK}\u0015(\u0013\u0004Dg^(\r\u0004Q`/|US\u001b";
      k[17] = void.class;
      l[17] = "java/lang/Void";
      k[18] = "xR;`K\nxR,<G\u0005b\u0019,\"G\u0010ehy}\u0012";
      k[19] = "*?'#<M#1$j\u007f@;9-l5K,\"dN>O$1$i\u0015K: +y2J,\"";
      k[20] = "O\u001cem'\u0001D\u0013t\"Z\u0019W\u0014}k";
      k[21] = "`\u0017f/6\u0006`\u0017qs:\tz\\qm:\u001c}-'3n_";
      k[22] = "/\rn\u0005\u001fr!\u0004)\r\u0018il\u0005dL.g00\u0002\u0019=L3&r\"\u0018-\u0005&\u0006\u000b\u0018t\n\t/P\u0006-1\n\u0012\u0004\u0015J1=q\u0018B\\\u00148\n*;W59'\u0018\u0011T\u0010!\u000e\u0007\u001do5:.-&^0+r\u001c\u0000q\u000b?.;%Wu%\tQ&(w:x\u001a!o\n\"\"\u0001At(\u00061;\f";
      k[23] = long.class;
      l[23] = "java/lang/Long";
      k[24] = "\fp\u0015u\u0005K\u0012x\u000f:MK\br\u0017}DPHD\ruYG)a\u0006fJJ\tc";
      k[25] = "\u0015pn.DR\u001by)&CIVxdgLl-g.\u000bJlLEu.xS\u0010}\u0019$ZO=g\u0005\u0019dK0,\u0004\u000fDjHG2\u0016D\u000e\u000e^v9KkK_\u0010qoXLFp\u0019e{\u0017Bs\u0006Fq-\\$$l|*`0uzU\u0011[10\u007fr\u0019'\"7@i\u001d-82\u0019L\u0010!1\u000b@";
      k[26] = "nw$,nEgy'e-H\u007fq.cgChjg`vCa|,p-fdl,pbFLj.wnOcl\u000bwjFi};";
      k[27] = "rV\u0019zh,{X\u001a3+!cP\u00135a*tKZ\u0017j.|X\u001a0";
      k[28] = "\u001csJ87G\u0015}IqtJ\ru@w>A\u001an\tt/A\u0013xBdti\r{R{?F\u000b^R\u007f6L\u001an";
      k[29] = "\u001fD39=/\u0001L)vZ.\u0010W$,|(";
      k[30] = "\tZ|9\u0019V|zw6\b\u0019\u0001bd1\u0001Pi";
      k[31] = "1p{k\u0002k:\u007fj$ce1tn~";
      k[32] = "-\u0010;\u0004\u0012v3\u0018!Kof3";
      k[33] = "\u0014\u00153Iv\u0007\u0014\u0015$\u0015z\b\u000e^$\u000bz\u001d\t/vU/";
      k[34] = "T\rZqo\u0015T\rM-c\u001aNFM3c\u000fI7\u001cj4H";
      k[35] = "O\u0013~WMtA\u001a9_Jo\f\u001bt\u001e\u0015l[=\u0017bkKC\u001a\u0006b\u0012vd>\u0004vb#V.\u0000WS~\u0014\u0012=|\u0013Tx%5|K_v\u001a!On({\u0010\"\u007faJTB\u0019vBM\u0015\u0004\u0006xpKM#\u0006cAzF#\u001fsB,DB\u0005CK-z3=Nt#r&\b\u0002h,IA\u0013Cl";
      k[36] = "\u001aR-F?!\u001aR:\u001a3.\u0000\u0019:\u00043;\u0007hk]j{";
      k[37] = "=\u0013\u007f\u00062J#\u001beIzJ9\u0011}\u000esQy!|\u0017lS>\u0017{";
      k[38] = "0>>[Zi;1/\u00147m;-\u001b_\u0005p?1+_";
      k[39] = ".~?%h|%q.j\u000f~0z.!4";
      k[40] = "V<FOA*K)\u001em\u0000'S/";
      k[41] = "%\u001c@I\u0001\"t\u0014\u0016\u000208&\b\u001c\u000f0|v\u000e\u001b\u0003M.!C\u0016sZ<;J\n\u000bL$*\u0002q";
      k[42] = "]'tbG\u0011Y?u]C\u001eJ\u001f,&PsD??g\u0015\u000e\\=&]";
      k[43] = "q\u001d_\u0001c,8\u0006]\u001dZ}%\u001c}\u0002;v$\u001a[\u0004Z(yX\u0007\u00057\"p\u0004Hb";
      k[44] = "G\u000ff\u001cS\u0001\u0015[cC8YQ,z\u0006DI*\b/\u001bF[O\u0002v\u0019\u00008";
      k[45] = "T\u0002 U_=A\f-\u0006o>G\u0005?S(.._\u007fC\u00050S\r(\u000e\b@T\u0002 U_=A\f-\u0006o";
      k[46] = "\u0011du\u007f(\fAa:9O\u001bJ}y*5u\u0017!y<v\u0007\u0011)j%OOVi= 6\u001fS&{G";
      k[47] = "%@P`@ktI\u001a%'?5\u0017u^z*WWNDD+BT`%\u001a\u0001D^\u001bQZ\u0017%\u0000d{@\u000buGLUK\u0004Rjy(]\bFfy]Ng\\Z\u0010}L\u0001^GT N\u0004%KKUW!X_ZJI7|jj\u007fW4uP\u0017dH:[Dj_Je\\vu&a4Ett\u0018\u001a1eRZyZ6e\u000b+&\u001a'sKVtMj~;\u0015)DcfGN!A4\u0019";
      k[48] = "1!\\\u000eeWdyHL\n\tl;N\u0016f;8~\u0015@5lj;\u0017Na\u000en#\u0016q";
      k[49] = "\u001fO'l4h\u001d\\6hK<\u0016MGa9/\u001dSvjt)\u001d!.5.+\u0019D$l,mz";
      k[50] = " ,\u00072P\"\"<T `{e}\u00196\u0011q\u0004\u0001P\u0011\u0011Q5j5/\u0019Ara\r+\u0005ay\r 4\tgp\u001b\u0006*'o\r\u0018P)^N\u0000;\u0015\u001b!y$\u001aP\rZNy.6{\u0004r'\u0000\u0010s\u0002 +.\u0004q<|38P\u000f0sv.6\u0019$S\u00048\u00192\u001b /\u001aS\u001bPAx\u001f[K\u0018\"+5\u00159\u001dly/k2[zu.\u001b7\u0010wyQ\u0013w\u0002z7#\u00169P`I";
      k[51] = ">3m\u0011\u0016Mj;p\u0013yR8?`\b\u0015`hy?_F7eze\u001f\u0002Mk31Uy]+39\u0014\u0001K3\"qo";
      k[52] = "cqX\rdF=a\u000e\u0006\u0019Gru\u000e\teGy\u0018\u0007\u001dpW2z\u0015J)T\u0002z\u0002M`[i%\u0017\t\u007f*";
      k[53] = "'q\u0017Dq!%b\u0006@\u000eg#m\u001a-0!?u\u0007Pbvrxw";
      k[54] = "EMYU\u0018\u000b\u0007I\u001cV TW\u000fB'GXSt\u001cQ]^N\tN\u0006\u0010S>";
      k[55] = "r`h\u001c_Vonh\u001c/Rr`l\u000bC`%#2]\u00137\u007f,i\f\u0010Wqw=\u0013/Zcx|\u001cNGmx|l";
      k[56] = "S#p)`qN-p)\u0010uS#t>|G\u0004`*h+\u0010S1m;{)\u0001ehd\u0010}B;d)q`L;dY";
      k[57] = "ukVR7\u0002.cS\u0005H\u001b&&U\f$)wa\tTp~&4L\t#Gt`IVH\u00137>E\u001b)\u000e9>Ek";
      k[58] = "L\u007fPz3DJ~V0VLF9\u000b%:~\u0012}[rj)\u0011tSs1D\u001b}\u000f<V\u0018\u0013.\n:<\u0014K?\u0014Bh\u0018H|\u0014>3\u0010M+k";
      k[59] = "*M\u0019N\u0013U0WA\b}\u000b Qf\u0019\r\u0017IC\u0010\u0011\u0003\b,II\u0013Ek";
      k[60] = "\u0013\u0016S HRABV\u007f#\u0010\u0006\u001cK>#\u0006\u0010\u0001H)\u001aTD\u0004\u0017B@\u001bC\b\u0016-\\\n\u001dC*";
      k[61] = "\u001d6-p:A\u0013quc\u0003DVg-oD~\u0001\u0017LqfK84(4Y\\(wK6CZ\u001c\ft4^[\u0011(SNYP%\u0001nO9M&/rKqd%.DLdh\u0005\u0019oj}\u001f9\u0000euha\u001a5vL`L\u000b,pTzm\u0001p(s\u007fz\u0016\t$jO\u0010\u000b\u0011$oDc\u001e3,\rgS\u0000,f<l\u001e\u0006,\u0014g}QC0lqe@\u000bK";
      k[62] = "H\u0015(\u0010RgKK&\u0010>>[\u0001\u0004\u0013z\u0018\u001eIrYa9.`(\u0014g\u0016\u0017|t\u0010Uk6\u007f\u0015D\u000e\u00116w=gW\u0019\u001dw2UB)4k\nYob%A<Y\\!\u0010S|@Z\u001dF|\u0000{\u00049;u\u001djLg7F\u0011pCb:Dsy@\u001c5B\tW_9\u001dc,j\u000e\u0007\u0014c}+\u000eb\u0012]6Q\u0000+F\u0017M";
      k[63] = "I.FOeFS4\u001e\t\u000b\u001eG9\u0003uo\nP.\rDdGV.\u007f";
      k[64] = "&u*(g\n}}/\u007f\u0018\u0013u8)vt!$\u007fu.#vu8-ah\u0017h6-a\u0018";
      k[65] = "H6?y'fP4&Ceg@?$&\u001e!G\"u$gqBm3C";
      k[66] = "TS$$7,\u0004VkbP0\u0007VT-h>\u000fV>!0/\u0011.na m\tW>do+n";
      k[67] = "m\"S\u0013\u0003M?vVLh\u001fg*V\u0018\t\u0012{LS\u0012\u0016\fqpSO\u0006\u0016\u0000%\u001a\u0014\u0016\u0017e/C\u0016Pt";
      k[68] = "\u000f4gr+F\u0016=adY ^=0da\f--A(\u0013O(+ri?C\f'J[\u001f\u0017\u0015\u0002@/#9\u00160eQ> /te,:A\u0005\u0011;/d:\u0014#|U\u001d\u0012P'mw\u0000,\u000f,_Wh\u0019.'G)+\u0007_'Kn\u000b=) Jv\b53\u001e9r=9=1Lg#F\rwR\u00156\u001a\u0015\"qlhA\u0017u\u0000+d\u0003\u0005<}y3N\bL";
      k[69] = "+/E:Rb3-\\\u0000\nd\u0014.O|\u001a\u001f0{R~\bz:\"P8k";
      k[70] = "+h|[\u0019|)x/I)%n9b_X/\u000fE+xX\u000f>.NFP\u001fy%vBL?rI[]@9{_}Cn1\u0006\\+@\u0017\u0010\u000b\u007fnrh'/^+d\u0013\u0010rjM\u0012M,,Dk\u001aK~ j\u007f\u0018u\"8|+fy-}jMpm\r\u000f|b[R~$^(r\u0019\u001fs[ \"\u0017q!,o^Ly${\u0010H\u0015y,kuP\u0011%~\u0015z\\Yy9mlDH1B";
      k[71] = "\u0016B(\u00171(BJ5\u0015^7\u0010N%\u000e2\u0005G\u0002uW^>\u0001\n=\u0011=-DPyi";
      k[72] = "J\u0000\u0015;Hd@\tIt/r\fK@cJ\tJL]2Hp\u001aI\u0012t/";
      k[73] = "%\u0015c}- '\u00050o\u001dy`D1j_N4Ymh[P\u0010PLfLp/PEcxC%Wn8OM,\riN@c>\u001aWtrB=)}A_}\u0002Vlbmg6%rhpw/0VtMa31Sk`C*\u0011CxaV3\fHFAY\u000eRWzXq#W}zRF)WV\u0004#!1\u0002\u007fyqv|\u000f\u000fn!%\"\u0016jv%yph";
      k[74] = "ml!JKN?8$\u0015 \tif%Eg\u0019\u0000<eUJ\u0007}n2\u0018Gwml!JKN?8$\u0015 ";
      k[75] = "Y~qaFYJ;+%>UX~\u0013~YF5;4p]\u0003\u000br/rA:";
      k[76] = "p:\u001c,C2m4\u001c,36p:\u0018;_\u0004$~Ha\tS#w\u001beL/x\u007f\u001e23>a\"\b,R#o\"\b\\";
      k[77] = "(xWTbah\u007fW\r\u0013ai~QTogo\u0013HZ*:{-R@r|\u0015";
      k[78] = "<\u0006\u001b\u0011F?!\b\u001b\u00116;<\u0006\u001f\u0006Z\tkEAP\f^7\u0011\u0004\u0011\\f:\u0011\u0013\b63-\u001e\u000f\u0011W.#\u001e\u000fa";
      k[79] = "{AW,\u0018o+D\u0018j\u007fj&xFo\u0003\u00163XU.Fk+ZL\u0014";
      k[80] = "9.l|\u0001uh&:70p{m\u0000~\u000fO-{:(RO<$\u0000\u000f\u000eL7\u0019/\u0016Kq\u0007\u0007\u001a\bM{(=\u0018'\u007fW\u0018q\u0001\u0014[u\u0016\u000f\u000f/oe3z=\u0003PRm\u0010\u000f<K\\,\u0007\u0014\u0018q|\r\n4 OD\b<<\u0000az\b-c;}hh\u007f\u001b*MU0\u0003\u00119{qm\u0001>F_q-/,?\u0001*/x]x\rh=1 *Z%0A4vUk4$>/W-W";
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
            "me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj"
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
      int var2 = (var0 ^ 23682) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 241;
            case 1 -> 195;
            case 2 -> 63;
            case 3 -> 2;
            case 4 -> 83;
            case 5 -> 66;
            case 6 -> 33;
            case 7 -> 60;
            case 8 -> 71;
            case 9 -> 214;
            case 10 -> 79;
            case 11 -> 124;
            case 12 -> 168;
            case 13 -> 233;
            case 14 -> 144;
            case 15 -> 173;
            case 16 -> 37;
            case 17 -> 47;
            case 18 -> 81;
            case 19 -> 250;
            case 20 -> 101;
            case 21 -> 19;
            case 22 -> 213;
            case 23 -> 30;
            case 24 -> 224;
            case 25 -> 141;
            case 26 -> 209;
            case 27 -> 91;
            case 28 -> 137;
            case 29 -> 197;
            case 30 -> 223;
            case 31 -> 88;
            case 32 -> 156;
            case 33 -> 175;
            case 34 -> 31;
            case 35 -> 125;
            case 36 -> 177;
            case 37 -> 5;
            case 38 -> 227;
            case 39 -> 93;
            case 40 -> 191;
            case 41 -> 253;
            case 42 -> 152;
            case 43 -> 51;
            case 44 -> 76;
            case 45 -> 135;
            case 46 -> 199;
            case 47 -> 201;
            case 48 -> 127;
            case 49 -> 89;
            case 50 -> 231;
            case 51 -> 174;
            case 52 -> 100;
            case 53 -> 103;
            case 54 -> 236;
            case 55 -> 98;
            case 56 -> 149;
            case 57 -> 36;
            case 58 -> 208;
            case 59 -> 194;
            case 60 -> 114;
            case 61 -> 212;
            case 62 -> 246;
            case 63 -> 187;
            case 64 -> 46;
            case 65 -> 119;
            case 66 -> 143;
            case 67 -> 139;
            case 68 -> 6;
            case 69 -> 157;
            case 70 -> 167;
            case 71 -> 105;
            case 72 -> 44;
            case 73 -> 8;
            case 74 -> 65;
            case 75 -> 57;
            case 76 -> 41;
            case 77 -> 84;
            case 78 -> 40;
            case 79 -> 99;
            case 80 -> 172;
            case 81 -> 234;
            case 82 -> 64;
            case 83 -> 69;
            case 84 -> 72;
            case 85 -> 248;
            case 86 -> 148;
            case 87 -> 237;
            case 88 -> 78;
            case 89 -> 128;
            case 90 -> 205;
            case 91 -> 68;
            case 92 -> 70;
            case 93 -> 29;
            case 94 -> 56;
            case 95 -> 146;
            case 96 -> 161;
            case 97 -> 219;
            case 98 -> 245;
            case 99 -> 130;
            case 100 -> 159;
            case 101 -> 115;
            case 102 -> 122;
            case 103 -> 102;
            case 104 -> 140;
            case 105 -> 229;
            case 106 -> 228;
            case 107 -> 62;
            case 108 -> 129;
            case 109 -> 87;
            case 110 -> 235;
            case 111 -> 164;
            case 112 -> 154;
            case 113 -> 190;
            case 114 -> 216;
            case 115 -> 17;
            case 116 -> 151;
            case 117 -> 232;
            case 118 -> 112;
            case 119 -> 220;
            case 120 -> 35;
            case 121 -> 166;
            case 122 -> 74;
            case 123 -> 26;
            case 124 -> 39;
            case 125 -> 183;
            case 126 -> 13;
            case 127 -> 21;
            case 128 -> 111;
            case 129 -> 75;
            case 130 -> 14;
            case 131 -> 0;
            case 132 -> 147;
            case 133 -> 189;
            case 134 -> 7;
            case 135 -> 238;
            case 136 -> 138;
            case 137 -> 207;
            case 138 -> 158;
            case 139 -> 211;
            case 140 -> 49;
            case 141 -> 110;
            case 142 -> 200;
            case 143 -> 96;
            case 144 -> 179;
            case 145 -> 77;
            case 146 -> 97;
            case 147 -> 104;
            case 148 -> 28;
            case 149 -> 108;
            case 150 -> 203;
            case 151 -> 3;
            case 152 -> 92;
            case 153 -> 18;
            case 154 -> 169;
            case 155 -> 61;
            case 156 -> 165;
            case 157 -> 106;
            case 158 -> 25;
            case 159 -> 58;
            case 160 -> 133;
            case 161 -> 90;
            case 162 -> 218;
            case 163 -> 180;
            case 164 -> 247;
            case 165 -> 53;
            case 166 -> 118;
            case 167 -> 94;
            case 168 -> 176;
            case 169 -> 206;
            case 170 -> 163;
            case 171 -> 244;
            case 172 -> 54;
            case 173 -> 55;
            case 174 -> 45;
            case 175 -> 254;
            case 176 -> 222;
            case 177 -> 73;
            case 178 -> 240;
            case 179 -> 131;
            case 180 -> 109;
            case 181 -> 193;
            case 182 -> 85;
            case 183 -> 80;
            case 184 -> 252;
            case 185 -> 10;
            case 186 -> 184;
            case 187 -> 170;
            case 188 -> 120;
            case 189 -> 185;
            case 190 -> 86;
            case 191 -> 23;
            case 192 -> 145;
            case 193 -> 15;
            case 194 -> 132;
            case 195 -> 178;
            case 196 -> 22;
            case 197 -> 4;
            case 198 -> 186;
            case 199 -> 225;
            case 200 -> 136;
            case 201 -> 34;
            case 202 -> 210;
            case 203 -> 11;
            case 204 -> 123;
            case 205 -> 107;
            case 206 -> 230;
            case 207 -> 171;
            case 208 -> 134;
            case 209 -> 242;
            case 210 -> 32;
            case 211 -> 188;
            case 212 -> 48;
            case 213 -> 43;
            case 214 -> 153;
            case 215 -> 239;
            case 216 -> 50;
            case 217 -> 181;
            case 218 -> 38;
            case 219 -> 202;
            case 220 -> 95;
            case 221 -> 16;
            case 222 -> 155;
            case 223 -> 20;
            case 224 -> 59;
            case 225 -> 162;
            case 226 -> 251;
            case 227 -> 27;
            case 228 -> 150;
            case 229 -> 226;
            case 230 -> 121;
            case 231 -> 160;
            case 232 -> 9;
            case 233 -> 249;
            case 234 -> 215;
            case 235 -> 204;
            case 236 -> 67;
            case 237 -> 1;
            case 238 -> 255;
            case 239 -> 42;
            case 240 -> 117;
            case 241 -> 198;
            case 242 -> 126;
            case 243 -> 221;
            case 244 -> 217;
            case 245 -> 113;
            case 246 -> 24;
            case 247 -> 12;
            case 248 -> 196;
            case 249 -> 116;
            case 250 -> 142;
            case 251 -> 82;
            case 252 -> 182;
            case 253 -> 243;
            case 254 -> 192;
            default -> 52;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31742;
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
               var10 = r(2233668144193692L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 28263) & 32767;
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
               var21 = r(2233668144193692L);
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
               var21 = r(2233668144193692L);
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
               case 0 -> 58;
               case 1 -> 19;
               case 2 -> 59;
               case 3 -> 32;
               case 4 -> 39;
               case 5 -> 51;
               case 6 -> 23;
               case 7 -> 31;
               case 8 -> 49;
               case 9 -> 41;
               case 10 -> 17;
               case 11 -> 33;
               case 12 -> 5;
               case 13 -> 12;
               case 14 -> 38;
               case 15 -> 29;
               case 16 -> 55;
               case 17 -> 4;
               case 18 -> 8;
               case 19 -> 20;
               case 20 -> 15;
               case 21 -> 61;
               case 22 -> 22;
               case 23 -> 34;
               case 24 -> 25;
               case 25 -> 13;
               case 26 -> 1;
               case 27 -> 48;
               case 28 -> 3;
               case 29 -> 43;
               case 30 -> 52;
               case 31 -> 24;
               case 32 -> 40;
               case 33 -> 56;
               case 34 -> 44;
               case 35 -> 60;
               case 36 -> 37;
               case 37 -> 10;
               case 38 -> 9;
               case 39 -> 50;
               case 40 -> 2;
               case 41 -> 45;
               case 42 -> 46;
               case 43 -> 11;
               case 44 -> 35;
               case 45 -> 6;
               case 46 -> 53;
               case 47 -> 57;
               case 48 -> 36;
               case 49 -> 54;
               case 50 -> 0;
               case 51 -> 26;
               case 52 -> 62;
               case 53 -> 18;
               case 54 -> 42;
               case 55 -> 7;
               case 56 -> 47;
               case 57 -> 27;
               case 58 -> 63;
               case 59 -> 21;
               case 60 -> 16;
               case 61 -> 28;
               case 62 -> 30;
               default -> 14;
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
      e<"Æ">(
         var1,
         (Command)var1x -> {
            e<"Æ">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3944,
               new RequestCommandCompletionsC2SPacket(0, "/"),
               3615466262384105L
            );
            e<"ö">(
               e<"ö">(b(23680, 15312), 4076681726130730L),
               e<"ö">(
                  (
                           (int)(
                                 c(24360, 8423563663890592075L)
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> b(30042, 2462599036444511905L)
                                          & b(23463, 8585453080290566226L)
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(4482, 5832280002176936562L)
                                    )
                              )
                              & b(4482, 5832280002176936562L)
                        )
                        << b(18269, 1462540296130378917L)
                     | (int)(
                           c(25751, 3120378489034115826L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> b(18269, 1462540296130378917L)
                                    & b(4482, 5832280002176936562L)
                              )
                              + (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4482, 5832280002176936562L)
                              )
                        )
                        & b(4482, 5832280002176936562L),
                  5189286977544900L
               ),
               4985744935097294L
            );
            e<"Æ">(
               this.stopwatch,
               (
                        (int)(
                              c(19694, 5077163837663388302L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> b(18269, 1462540296130378917L)
                                       & b(4482, 5832280002176936562L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(4482, 5832280002176936562L)
                                 )
                           )
                           & b(4482, 5832280002176936562L)
                     )
                     << b(18269, 1462540296130378917L)
                  | (int)(
                        c(28437, 5669263973827379572L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(18269, 1462540296130378917L)
                                 & b(4482, 5832280002176936562L)
                           )
                           + (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & b(4482, 5832280002176936562L)
                           )
                     )
                     & b(4482, 5832280002176936562L),
               2907123890403975L
            );
            this.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x = true;
            return 1;
         },
         3726497525684031L
      );
   }

   public Text m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(Iterable param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/HashSet
      // 03: dup
      // 04: invokespecial java/util/HashSet.<init> ()V
      // 07: astore 3
      // 08: aload 1
      // 09: ldc2_w 5443499736214597
      // 0c: invokedynamic Æ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: ldc2_w 4194515936462974
      // 18: invokedynamic Æ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ifeq 73
      // 20: aload 4
      // 22: ldc2_w 4471228539279647
      // 25: invokedynamic Æ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: checkcast java/lang/String
      // 2d: astore 5
      // 2f: aload 5
      // 31: ldc_w ":"
      // 34: ldc2_w 4226832852803446
      // 37: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)[Ljava/lang/String; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: astore 6
      // 3e: aload 6
      // 40: arraylength
      // 41: bipush 1
      // 42: if_icmple 70
      // 45: aload 6
      // 47: bipush 0
      // 48: aaload
      // 49: ldc2_w 3124571624661959
      // 4c: invokedynamic Æ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ifne 70
      // 54: goto 5b
      // 57: invokestatic me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5a: athrow
      // 5b: aload 3
      // 5c: aload 6
      // 5e: bipush 0
      // 5f: aaload
      // 60: ldc2_w 3461485345401841
      // 63: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: pop
      // 69: goto 70
      // 6c: invokestatic me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6f: athrow
      // 70: goto 13
      // 73: aload 3
      // 74: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.m$$9CfHjbrlg3lojvzMCur3pT97wrs5DycHxtyGDkWIYydsdQHR12da1jLKeR7NhqPxNFjETsEDoDPgJQaA8s40JZucSUhtkV6u1 (Ljava/lang/String;)Lnet/minecraft/text/Text;, (Ljava/lang/String;)Lnet/minecraft/text/Text; ]
      // 79: ldc2_w 4136598981263556
      // 7c: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: astore 4
      // 83: ldc2_w 4541051177181359
      // 86: invokedynamic ö (J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: sipush 23681
      // 8e: sipush 350
      // 91: invokestatic me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.b (II)Ljava/lang/String;
      // 94: ldc2_w 3992049824865465
      // 97: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 3
      // 9d: ldc2_w 3772124846918049
      // a0: invokedynamic Æ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ldc2_w 5256324244494730
      // a8: invokedynamic ö (IJ)Ljava/lang/String; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w 4076681726130730
      // b0: invokedynamic ö (Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: getstatic net/minecraft/util/Formatting.field_1080 Lnet/minecraft/util/Formatting;
      // b8: ldc2_w 5519936078673928
      // bb: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: ldc2_w 5380626882293114
      // c3: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: sipush 23683
      // cb: sipush 28887
      // ce: invokestatic me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.b (II)Ljava/lang/String;
      // d1: ldc2_w 3992049824865465
      // d4: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: aload 4
      // db: ldc2_w 5380626882293114
      // de: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/text/MutableText; bsm=me/mioclient/m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: areturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      try {
         if (!this.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x) {
            return;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      label30:
      if (e<"Æ">(
         this.stopwatch,
         c(8976, 1446869040413625714L),
         (
                  ~(
                           (
                                 b(29790, 4126628759049113513L) >>> b(18269, 1462540296130378917L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(4482, 5832280002176936562L)
                              )
                              & b(4482, 5832280002176936562L)
                        )
                        + 1
                     & b(4482, 5832280002176936562L)
               )
               << b(18269, 1462540296130378917L)
            | (
                  b(14934, 2832105890232713661L) & b(4482, 5832280002176936562L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> b(18269, 1462540296130378917L)
                        & b(4482, 5832280002176936562L)
               )
               & b(4482, 5832280002176936562L),
         5677352664687790L
      )) {
         this.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x = false;
         List var2 = e<"Æ">(
            e<"Æ">(
               e<"Æ">(
                  e<"Æ">(
                     e<"Æ">(
                        e<"Æ">(
                           e<"Æ">(
                              m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3944,
                              5062274133521000L
                           ),
                           5316566573920993L
                        ),
                        3059111809543329L
                     ),
                     5080592390071201L
                  ),
                  CommandNode::getName,
                  4670188738294119L
               ),
               (Predicate<String>)var0 -> {
                  try {
                     if (!e<"Æ">(var0, b(23684, -20961), 4723795157741692L)) {
                        return true;
                     }
                  } catch (InvalidIdentifierException var1x) {
                     throw a(var1x);
                  }

                  return false;
               },
               3244506755497909L
            ),
            5624264668383932L
         );

         try {
            if (e<"Æ">(var2, 4890208359842489L)) {
               e<"ö">(
                  e<"ö">(b(23682, -15940), 4076681726130730L),
                  e<"ö">(
                     (
                              (int)(
                                    c(12400, 635370485776309782L)
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(4482, 5832280002176936562L)
                                       )
                                 )
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> b(18269, 1462540296130378917L)
                                    & b(4482, 5832280002176936562L)
                                    & b(4482, 5832280002176936562L)
                           )
                           << b(18269, 1462540296130378917L)
                        | (int)(
                              c(21450, 2342836899053518253L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> b(18269, 1462540296130378917L)
                                       & b(4482, 5832280002176936562L)
                                 )
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(4482, 5832280002176936562L)
                              & b(4482, 5832280002176936562L),
                     5189286977544900L
                  ),
                  4985744935097294L
               );
               break label30;
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }

         e<"ö">(
            e<"Æ">(
               this,
               var2,
               (
                     (
                                 (
                                       b(344, 2149692786073041575L) >>> b(4178, 5923009111414795183L)
                                          | b(31101, 3321552744296874639L) << b(929, 717278204200286277L)
                                    )
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 3
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4482, 5832280002176936562L)
                              )
                           >>> b(32154, 5991492282858604132L)
                        | (
                                 (
                                       b(31101, 3321552744296874639L) >>> b(29280, 5267688593846176150L)
                                          | b(31101, 3321552744296874639L) << b(16062, 5901773552720758102L)
                                    )
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 3
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4482, 5832280002176936562L)
                              )
                           << b(20419, 5389383093309322287L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> b(2317, 2408683084569080544L),
               3316724948801490L
            ),
            e<"ö">(
               (
                     (
                              b(11990, 1567862455832040743L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           >>> 3
                        | (
                              b(30971, 7207002759756841736L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           << b(17467, 2258711923272302557L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 1,
               5189286977544900L
            ),
            4985744935097294L
         );
      }

      if (e<"Æ">(var1, 4364223068172155L) instanceof CommandSuggestionsS2CPacket var6) {
         this.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x = false;
         e<"ö">(
            e<"Æ">(
               this,
               e<"Æ">(
                  e<"Æ">(e<"Æ">(e<"Æ">(e<"Æ">(var6, 3383086266125047L), 2976513492165792L), 4628591112588438L), Suggestion::getText, 4670188738294119L),
                  5624264668383932L
               ),
               (
                     (
                                 (
                                       b(18364, 6539991981722057800L) >>> b(31648, 3004926716503851079L)
                                          | b(23254, 3166591742173716799L) << b(15781, 1177015635161499228L)
                                    )
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4482, 5832280002176936562L)
                              )
                           << b(29280, 5267688593846176150L)
                        | (
                                 (
                                       b(23254, 3166591742173716799L) >>> b(4014, 8013260680259138628L)
                                          | b(23254, 3166591742173716799L) << b(17918, 2356220006170639889L)
                                    )
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4482, 5832280002176936562L)
                              )
                           >>> b(16062, 5901773552720758102L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << b(3079, 1571517807097477115L),
               3316724948801490L
            ),
            e<"ö">(
               (
                        b(5666, 4482293791544503751L) >>> b(18269, 1462540296130378917L) & b(4482, 5832280002176936562L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> b(18269, 1462540296130378917L)
                              & b(4482, 5832280002176936562L)
                     )
                     << b(18269, 1462540296130378917L)
                  | (b(19295, 3345805695039516849L) & b(4482, 5832280002176936562L))
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(4482, 5832280002176936562L)
                        )
                     & b(4482, 5832280002176936562L),
               5189286977544900L
            ),
            4985744935097294L
         );
      }
   }

   public static String m$$fwKETFARdWc0urxFG3O36jQ932g2s94aUYTjGNcC4SrLWnzvNCUInUw0vfmIH96jHsbdlzksHjCaDdzOUw226z9bnPbFhwDJd(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-47, -125, 101, -49, -75, -56, -46, 40, -65, 38, -35, 57, 83, -96, -127, -70, -42};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
