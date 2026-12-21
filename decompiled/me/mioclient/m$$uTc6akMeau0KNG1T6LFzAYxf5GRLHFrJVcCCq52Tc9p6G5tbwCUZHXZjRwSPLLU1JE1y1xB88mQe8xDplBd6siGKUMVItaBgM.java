package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.m..02HvsQoTvlnydRVIW36DOf6IhnOfidT08XwqgDPPCZ2Wtgkecu728WgtTm98aq9fJSSTUWNTNQhmlG5n6sGg1XkvY5K4DiROq;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import net.minecraft.util.InvalidIdentifierException;

public class m$$uTc6akMeau0KNG1T6LFzAYxf5GRLHFrJVcCCq52Tc9p6G5tbwCUZHXZjRwSPLLU1JE1y1xB88mQe8xDplBd6siGKUMVItaBgM
   implements ArgumentType,
   RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public final ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String c;
   public static final long[] d;
   public static final Integer[] e;
   public static final long[] f;
   public static final Long[] g;
   public static final Object[] h = new Object[45];
   public static final String[] i = new String[45];

   public m$$uTc6akMeau0KNG1T6LFzAYxf5GRLHFrJVcCCq52Tc9p6G5tbwCUZHXZjRwSPLLU1JE1y1xB88mQe8xDplBd6siGKUMVItaBgM(
      ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var1
   ) {
      this.m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc = var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      char[] var10003 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"DFYFsudPMVClnLgwwDdd",531500254>()
         .toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var53 = 36;
      char[] var10002 = var10003;
      int var34 = var10004;
      char[] var63;
      byte var73;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var63 = var10003;
         var10005 = var16;
         char var10008 = var10003[var16];
         var10007 = 36;
         var10006 = var10008;
         switch (var16 % 7) {
            case 0:
               var73 = 49;
               break;
            case 1:
               var73 = 109;
               break;
            case 2:
               var73 = 6;
               break;
            case 3:
               var73 = 38;
               break;
            case 4:
               var73 = 47;
               break;
            case 5:
               var73 = 124;
               break;
            default:
               var73 = 31;
         }
      } else {
         var53 = 36;
         var34 = var10004;
         if (var10004 <= var16) {
            String var59 = new String(var10003).intern();
            int var42 = -1;
            c = var59;
            long var24 = 9214582066364197296L;
            long[] var29 = new long[23];
            int var26 = 0;
            String var27;
            int var28 = (var27 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"IokFtwgSsbVNZKtm71mQ",1012843082>())
               .length();
            byte var25 = 0;

            label80:
            while (true) {
               var42 = var25;
               var25 += 8;
               byte[] var31 = var27.substring(var42, var25)
                  .getBytes(
                     (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"fMlcnKKxCVxva40TORwx",1578242583>()
                  );
               long[] var33 = var29;
               var42 = var26++;
               long var51 = (var31[0] & 255L) << 56
                  | (var31[1] & 255L) << 48
                  | (var31[2] & 255L) << 40
                  | (var31[3] & 255L) << 32
                  | (var31[4] & 255L) << 24
                  | (var31[5] & 255L) << 16
                  | (var31[6] & 255L) << 8
                  | var31[7] & 255L;
               byte var60 = -1;

               while (true) {
                  long var70 = var51 ^ var24;
                  switch (var60) {
                     case 0:
                        var33[var42] = var70;
                        if (var25 >= var28) {
                           d = var29;
                           e = new Integer[23];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              24257, 1411550982231196103L
                           );
                           long var17 = 3135794851023372416L;
                           long[] var22 = new long[3];
                           int var19 = 0;
                           String var20;
                           int var21 = (var20 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"ExLuBEYorBM1WLZPPIXP",1852563495>())
                              .length();
                           byte var18 = 0;

                           do {
                              int var46 = var18;
                              var18 += 8;
                              byte[] var23 = var20.substring(var46, var18)
                                 .getBytes(
                                    (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"5fAnTzuunjMHabwjxVDU",1629899853>()
                                 );
                              var46 = var19++;
                              long var71 = (
                                    (var23[0] & 255L) << 56
                                       | (var23[1] & 255L) << 48
                                       | (var23[2] & 255L) << 40
                                       | (var23[3] & 255L) << 32
                                       | (var23[4] & 255L) << 24
                                       | (var23[5] & 255L) << 16
                                       | (var23[6] & 255L) << 8
                                       | var23[7] & 255L
                                 )
                                 ^ var17;
                              byte var62 = -1;
                              var22[var46] = var71;
                           } while (var18 < var21);

                           f = var22;
                           g = new Long[3];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ñ">(
                              b(11034, 6659060253090770510L), 2607834189878420L
                           );
                           return;
                        }
                        break;
                     default:
                        var33[var42] = var70;
                        if (var25 < var28) {
                           continue label80;
                        }

                        var28 = (var27 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"ECOy4D5XbTQaGJiQR99G",1185002399>())
                           .length();
                        var25 = 0;
                  }

                  byte var45 = var25;
                  var25 += 8;
                  var31 = var27.substring(var45, var25)
                     .getBytes(
                        (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"mPmRGAixU20nK7P4bWbO",1700677693>()
                     );
                  var33 = var29;
                  var42 = var26++;
                  var51 = (var31[0] & 255L) << 56
                     | (var31[1] & 255L) << 48
                     | (var31[2] & 255L) << 40
                     | (var31[3] & 255L) << 32
                     | (var31[4] & 255L) << 24
                     | (var31[5] & 255L) << 16
                     | (var31[6] & 255L) << 8
                     | var31[7] & 255L;
                  var60 = 0;
               }
            }
         }

         var63 = var10003;
         var10005 = var16;
         char var74 = var10003[var16];
         var10007 = 36;
         var10006 = var74;
         switch (var16 % 7) {
            case 0:
               var73 = 49;
               break;
            case 1:
               var73 = 109;
               break;
            case 2:
               var73 = 6;
               break;
            case 3:
               var73 = 38;
               break;
            case 4:
               var73 = 47;
               break;
            case 5:
               var73 = 124;
               break;
            default:
               var73 = 31;
         }
      }

      while (true) {
         var63[var10005] = (char)(var10006 ^ var10007 ^ var73);
         var16++;
         if (var53 == 0) {
            var63 = var10002;
            var10005 = var53;
            char var76 = var10002[var53];
            var10007 = var53;
            var10006 = var76;
            switch (var16 % 7) {
               case 0:
                  var73 = 49;
                  break;
               case 1:
                  var73 = 109;
                  break;
               case 2:
                  var73 = 6;
                  break;
               case 3:
                  var73 = 38;
                  break;
               case 4:
                  var73 = 47;
                  break;
               case 5:
                  var73 = 124;
                  break;
               default:
                  var73 = 31;
            }
         } else {
            if (var34 <= var16) {
               String var55 = new String(var10002).intern();
               int var36 = -1;
               c = var55;
               long var8 = 9214582066364197296L;
               long[] var14 = new long[23];
               int var11 = 0;
               String var12;
               int var13 = (var12 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"IokFtwgSsbVNZKtm71mQ",1012843082>())
                  .length();
               byte var10 = 0;

               label46:
               while (true) {
                  var36 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var36, var10)
                     .getBytes(
                        (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"fMlcnKKxCVxva40TORwx",1578242583>()
                     );
                  long[] var10000 = var14;
                  var36 = var11++;
                  long var49 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  byte var56 = -1;

                  while (true) {
                     long var67 = var49 ^ var8;
                     switch (var56) {
                        case 0:
                           var10000[var36] = var67;
                           if (var10 >= var13) {
                              d = var14;
                              e = new Integer[23];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                 24257, 1411550982231196103L
                              );
                              long var0 = 3135794851023372416L;
                              long[] var6 = new long[3];
                              int var3 = 0;
                              String var4;
                              int var5 = (var4 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"ExLuBEYorBM1WLZPPIXP",1852563495>())
                                 .length();
                              byte var2 = 0;

                              do {
                                 int var40 = var2;
                                 var2 += 8;
                                 byte[] var7 = var4.substring(var40, var2)
                                    .getBytes(
                                       (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"5fAnTzuunjMHabwjxVDU",1629899853>()
                                    );
                                 var40 = var3++;
                                 long var68 = (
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
                                 byte var58 = -1;
                                 var6[var40] = var68;
                              } while (var2 < var5);

                              f = var6;
                              g = new Long[3];
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ñ">(
                                 b(11034, 6659060253090770510L), 2607834189878420L
                              );
                              return;
                           }
                           break;
                        default:
                           var10000[var36] = var67;
                           if (var10 < var13) {
                              continue label46;
                           }

                           var13 = (var12 = (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"ECOy4D5XbTQaGJiQR99G",1185002399>())
                              .length();
                           var10 = 0;
                     }

                     byte var39 = var10;
                     var10 += 8;
                     var15 = var12.substring(var39, var10)
                        .getBytes(
                           (String).m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n<"mPmRGAixU20nK7P4bWbO",1700677693>()
                        );
                     var10000 = var14;
                     var36 = var11++;
                     var49 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var56 = 0;
                  }
               }
            }

            var63 = var10002;
            var10005 = var16;
            char var75 = var10002[var16];
            var10007 = var53;
            var10006 = var75;
            switch (var16 % 7) {
               case 0:
                  var73 = 49;
                  break;
               case 1:
                  var73 = 109;
                  break;
               case 2:
                  var73 = 6;
                  break;
               case 3:
                  var73 = 38;
                  break;
               case 4:
                  var73 = 47;
                  break;
               case 5:
                  var73 = 124;
                  break;
               default:
                  var73 = 31;
            }
         }
      }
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 17750) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = h[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(i[var2]);
            h[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = h[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = i[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               h[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     h[var2] = var11;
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
               var10 = b(1164425601705548L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = h[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = i[var2];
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
               h[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(1164425601705548L);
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
                     h[var2] = var17;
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
               var21 = b(1164425601705548L);
            }
         }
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
            "me/mioclient/m$$uTc6akMeau0KNG1T6LFzAYxf5GRLHFrJVcCCq52Tc9p6G5tbwCUZHXZjRwSPLLU1JE1y1xB88mQe8xDplBd6siGKUMVItaBgM"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      h[0] = "\u0014B\u001a\u001b*I\u001aK]\u0013-RWJ\u0010R\"w,UZ>$wMw\u0001\u001b\u0016H\u0011Om\u00114T<Uq,\nP1\u001ep:*qIuF#*\u0015\u000fl\u0002\f%pJmdD\u0001CMt\u0004,\u000b`\u0016p\u00073(j,nP\u0011\u0002g+RD@\u0014N\u0010iE\u0005\u0011i\u0018\u0015V\u0002.r\u001c\u001fL\u0007wW\u0011\u0013E>.";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "#ZWK\u0002?-S\u0010C\u0005$`R]\u0002\u001e\u0004-\t\u0018M&5/JIm%\u0017\u007fkOj-*\u000ff\u0001@^\u0017\u001cs1`\u0019\u001a\u0018\\:e\u001ae|k\u001a\u001f\u001bf\t\n\rD\u001c\u0013\u001be1~1:\u001cH*v'\u001c\u001b\u000e3cZ)\u007fG;\u001eS=\u001fZA^/ \"}\u001d\u0010\u00189\tt,k=\u0019:^;A&";
      h[4] = "\u007f\u0013RZ\b\u0016v\u001dQ\u0013K\u001bn\u0015X\u0015\u0001\u0010y\u000e\u0011'\u0011\u000bu\u0012X&\u0000\u0018x\u0019M";
      h[5] = "_-'gv\u0007T\"6(\u000b\u001fG%?a";
      h[6] = ".\u0017\r\u0018wm \u001eJ\u0010pvm\u001f\u0007Qse)EO:Yh!\u001cs\u001eyG\u000e\u0013A4{n\u000b\u0006r=vn\r!h\u0018*p\u0001EF\u0005Nm$\u0018e\u0013sj 6p\u0004+F,\u001a\u0015#M;{6M&&h4&VBx3zCg\u001aW66DQ\u0011vq0\nR\rJd60m\u0004F{\n\u0011J3+";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "23d-\u001aN,;~bGO*7s!\u001ah, w-Y";
      h[9] = "k\u0012~G^}u\u001ad\b\u0016}o\u0010|O\u001ff/#zC\u0014ab\u0012|C";
      h[10] = "\u0015-e\u0017${\u001b$\"\u001f#`V%o^\u0017{\r!\u001e<&lI03\u001c=V;>\u001e-\u0005 7,\u0013\u0018~e\u0002y}\u0015*p,\u0005\u000f\u001e 'L\"\u0019\u001e\u0001[\u0010:).\u001el\"\u0012?\u001f,P(=z25\"N\u0012\u001e\u000f7q<9\u00008\nn\u001a\u001c\u001b\u0002\u0004&6\t(\b nN\u0001\u0006<\u001cc)<*=\u0000";
      h[11] = "\u0018\u0003;\u001dFx\u0006\u000b!R$d\u0001\u0016";
      h[12] = "\u000f8N9~B\u00110Tv6B\u000b:L1?YK\u001fM63C\f6V";
      h[13] = "\u0017MH>%\u000f\u0017M_b)\u0000\r\u0006_|)\u0015\nw\u000e!\u007fT";
      h[14] = "#[\u000e\u0014a#*U\r]\".2]\u0004[h%%FMIy+'Q\u0010Ne#.\u001a0Ok+%G\u0017Sc\"3v\u0016S`(%F";
      h[15] = "]NKt-&CFQ;`<YLHgq6Y[\u0013Vl>GCXab1[J{`w&EJ";
      h[16] = "=t^\u0002l.6{OM\r =pK\u0017";
      h[17] = "\u0000,Xmk \u0000,O1g/\u001agO/g:\u001d\u0016\u001ev0x";
      h[18] = "\u001f'c%[&\u001f'tyW)\u0005ltgW<\u0002\u001d\"9\u0003\u007f";
      h[19] = " }WtPx>uM;1}>uN{\u001fa";
      h[20] = "A9y1\u0003\u0011H7zx@\u001cP?s~\n\u0017G$:|\u0001\u0010V3lk@=M;y~\u0000\u001aa9zk\u000b\u0006V";
      h[21] = "d{RXXNotC\u00175NoiW";
      h[22] = "\u0002zlV[\n\tu}\u0019<\b\u001c~}R\u0007";
      h[23] = "+KR}B*\"EQ4\u0001':MX2K,-V\u00116W&-TK:@+;\n{*A$%M\\\u0010@(%EQ7j=+AO'F*&pF#J";
      h[24] = "K8\u0006\"1UB6\u0005krXZ>\fm8SM%Ei$YM'\u001fe3T[y(c1WI9\u000f_%T\\6\u0013I$YM'\u001fe3T";
      h[25] = "@f,1r<\u000bzi*\u0017+\u0012zn%P;{t|2*,\u001ay\u007f6hU@f,1r<\u000bzi*\u0017";
      h[26] = "\u000b\u001b$X0C\u001f\u0019~\u001f\tK\n\u0003A\bf^Z\u0006 \u0005eZ\u0018\u007f";
      h[27] = "xy@}8=-9@g[&he{T6\t%\u0018|C\u0015r~2Y1\u0018;\u0015/A2\u0019\u0001\u0016\u0016[b)\f&\u0003}1\u0017/u\u0012kQ;\u007f\u001d\u0016tq)3\r\bN]f\u001a<r`P\t$;3Zn\u0018&|-GK\u0015r\u0016\u0000An63u\u0011\u001eN*\u000e\u001a$B`\u0004y%%@=\"\u0001\t \u0015\rb!{y\u0014b$, \"%0k\"?-]6'}<I";
      h[28] = ")\u0016+b=1{\u0019mbQ7)\bZe>%!\u0019ucQc<Kjz8( \u000eq\u001f?a \u000ew}j7<H\u0013u>\"y\rrx=&;t";
      h[29] = ",'\u0007NV[v&\u0011\u000f9Wp9\u0012\u001eC9/m\b\u001dZU(`QL9\u0004k4S\u001c[^j\"\u0012s";
      h[30] = "tF\t\u0006\u0017[.G\u001fGxW(Z\fu\u0019C2@`W\u001c\\s\u0005\u0007C\u001e\u00064<";
      h[31] = " lIl\u00149`jI&q*r(u{\u001e$d(Ugq|}k\u001f'\u001e:p0D\u0016N8u6Lp\u0013=b)/";
      h[32] = "aX\u001f\u0015\u0013+4\u0018\u001f\u000fp:0\u00141\u0002\u0016;<\u0007<\f\u00158]S\u0002Z\t04\u0018\u001e\u001f\u0012U";
      h[33] = "u8\u0000WLs.nZQ33#iPtO3/fS/\b1qyYFC-4b<";
      h[34] = "<\u0018\u007f\u0005ufa\u001dh\u001a\u0016{\u007f\u001fx\u000es\u0000>\u001f|Zybd\u001ej\u001b\u0016";
      h[35] = "\u00180\u0001\u0005\u007f\u0011\t.WS\u0005\u000e\u001b/\u0005G~\u0019vh\n\u00025E\u0019.\u0007YntO3W\r4\u001b\t>\fV\u0005";
      h[36] = "cH^\u001dK\u001e9IH\\$\u00197J7\u0010Z\u0012fOFBJ\u0016a2\nZMA1PP[[\u0000^";
      h[37] = "X\u001bE:}=\u0001\u0005N\u0002H0\u0017HP:dC\u00079\u001cH'F\u0001\n]d+b\r2oD\u007f{(8\u001bxQx\u001a\u001deeHA^\u001d\u0018a)k;C\u001b?Rz\t\u0004aFz>\r\u0015C[Da\u0006'c3q@\r?\u001dpo1\r3ZPUG\n2BS]]4AFfQS\u001b4Sx.c]*!}npX\u0017\u001d|dafAC=&0\t\u0007Nf}\u0001";
      h[38] = "\f-)\u000e\nOZv-T4\u001e\u0019 #BYu\t\"0\u0003M\u0014\u0004!4A4\u001a\u001c)7N\t\n\b?,>";
      h[39] = "z\u007f=hW(%:*.l5)>8{lvxx;iV-.\"=\u0016U/\u007ftry\u0013\"$/C-\u0014r9!*f\b7\"D";
      h[40] = "|<\b\u0007\u0016$7 M\u001cs >9^\u001a\b\f(\"P\u0004\u001e\u0006.?Z~H5x=R\u0017\u0003)=&7CC,< OE\u000fs?D";
      h[41] = "\u0003\"h2-8\u0012<>dW'\u0000=lp,0'2}g,]T!>:f2\u0012,eaWd\u000f|1;8\"\u0002'j\n";
      h[42] = "3\u0015/G\u0003`'\u0017u\u0000:f$</\u0005Fv_Lz\u001cAc'J6CB\u0007";
      h[43] = "^\u0002f\u0011\u001c(\t\t&\n-w\u0002\u00118\u0017AE^WfL-/\u0015\u0004e\u001fOu\u0014\u0012$pD/\bP#\u000eO*\u0014\u001fX\u001a\u0017pQ\r7@\u0014h\u000fm";
      h[44] = "1\u0014HmMw?SP%0r7QKs\\@f\u0016\u0017+\b\u0017aU\u0014mU~*IQv0|\"F\u001a}[}$KU\u0014";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 229 && var6 != 203 && var6 != 238 && var6 != 230) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'V') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 241) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 229) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 203) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 238) {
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24323;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (i[var2] != null) {
         return var2;
      } else {
         Object var3 = h[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 62;
               case 2 -> 1;
               case 3 -> 57;
               case 4 -> 34;
               case 5 -> 18;
               case 6 -> 9;
               case 7 -> 39;
               case 8 -> 10;
               case 9 -> 15;
               case 10 -> 5;
               case 11 -> 51;
               case 12 -> 12;
               case 13 -> 53;
               case 14 -> 56;
               case 15 -> 28;
               case 16 -> 11;
               case 17 -> 48;
               case 18 -> 54;
               case 19 -> 13;
               case 20 -> 47;
               case 21 -> 4;
               case 22 -> 32;
               case 23 -> 14;
               case 24 -> 40;
               case 25 -> 46;
               case 26 -> 33;
               case 27 -> 38;
               case 28 -> 6;
               case 29 -> 52;
               case 30 -> 42;
               case 31 -> 36;
               case 32 -> 30;
               case 33 -> 49;
               case 34 -> 16;
               case 35 -> 17;
               case 36 -> 19;
               case 37 -> 60;
               case 38 -> 37;
               case 39 -> 59;
               case 40 -> 0;
               case 41 -> 24;
               case 42 -> 7;
               case 43 -> 44;
               case 44 -> 27;
               case 45 -> 3;
               case 46 -> 20;
               case 47 -> 50;
               case 48 -> 8;
               case 49 -> 58;
               case 50 -> 63;
               case 51 -> 45;
               case 52 -> 23;
               case 53 -> 25;
               case 54 -> 55;
               case 55 -> 29;
               case 56 -> 35;
               case 57 -> 43;
               case 58 -> 61;
               case 59 -> 41;
               case 60 -> 22;
               case 61 -> 2;
               case 62 -> 21;
               default -> 26;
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

            i[var2] = new String(var10);
            return var2;
         }
      }
   }

   public String parse(StringReader var1, int var2) {
      return a<"V">(var1, 2352072444997089L);
   }

   public static mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 getOption(
      CommandContext var0, ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var1, String var2, int var3
   ) {
      String var4 = (String)a<"V">(var0, var2, String.class, 1975082238167950L);
      Optional var5 = a<"V">(
         a<"V">(
            a<"V">(
               a<"V">(
                  var1,
                  a<"ñ">(
                        (
                              (a<"ñ">(a(31197, 547584665209317081L), 2929334214508662L) ^ var3 - a(7214, 6421580849037460263L)) + a(19136, 44606874461771208L)
                                    << a(10470, 9118307174331938806L)
                                 | (a<"ñ">(a(23602, 8276252601364775736L), 2929334214508662L) ^ var3 - a(7633, 5729977923912387L))
                                       + a(25845, 7544974639283944438L)
                                    >>> a(10470, 9118307174331938806L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              + a(2960, 4919426816804607134L),
                        2520105284913150L
                     )
                     - a(7633, 5729977923912387L),
                  2196964264563578L
               ),
               2393949128056358L
            ),
            (Predicate<mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5>)var1x -> a<"V">(
               a<"V">(var1x, 2265481791248534L), var4, 2836254335307495L
            ),
            2047601277595873L
         ),
         2181011829510499L
      );

      try {
         if (a<"V">(var5, 2993693545814287L)) {
            throw a<"V">(
               new DynamicCommandExceptionType(
                  var0x -> a<"ñ">(
                     new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                        .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(a<"ñ">(var0x, 1816160277467875L))
                        .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(c),
                     3125752199995560L
                  )
               ),
               var4,
               2712891804196477L
            );
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      return (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)a<"V">(var5, 1830039878504394L);
   }

   public static String m$$d8Bviwasy9SuihoQ3lEqYZw5Z6PEWh9lcSpf9hRlwXMbg0hzXeZZ8BqhfSCktCSHE8VZIg9cCN8TKKULNWVfqtYJLCyyoT79n(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-37, 93, 9, 13, 34, -126, 108, -69, 20};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      Stream var3 = a<"V">(
         a<"V">(
            a<"V">(
               a<"V">(
                  this.m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc,
                  (
                           (int)(
                                 b(4653, 7980513779233838970L)
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & a(22847, 5286608475028391475L)
                                    )
                              )
                              & a(11390, 1838455995437478780L)
                        )
                        << a(11007, 4673515172775589356L)
                     | (int)(
                           (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> a(10470, 9118307174331938806L)
                                    & a(11390, 1838455995437478780L)
                              )
                              - b(15427, 8099974271458965781L)
                        )
                        & a(11390, 1838455995437478780L),
                  2196964264563578L
               ),
               2393949128056358L
            ),
            (Predicate<mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5>)var0 -> {
               try {
                  if (!a<"V">(
                     var0,
                     (
                              a(10161, 6434012002705438880L) >>> a(10470, 9118307174331938806L) & a(11390, 1838455995437478780L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> a(10470, 9118307174331938806L)
                                    & a(11390, 1838455995437478780L)
                           )
                           << a(10470, 9118307174331938806L)
                        | (a(26631, 4688321548583155473L) & a(11390, 1838455995437478780L))
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & a(11390, 1838455995437478780L)
                              )
                           & a(11390, 1838455995437478780L),
                     1917337478135928L
                  )) {
                     return true;
                  }
               } catch (InvalidIdentifierException var1x) {
                  throw a(var1x);
               }

               return false;
            },
            2047601277595873L
         ),
         02HvsQoTvlnydRVIW36DOf6IhnOfidT08XwqgDPPCZ2Wtgkecu728WgtTm98aq9fJSSTUWNTNQhmlG5n6sGg1XkvY5K4DiROq::getConfigName,
         2537318968845715L
      );
      return a<"ñ">(var3, var2, 3091895370948532L);
   }
}
