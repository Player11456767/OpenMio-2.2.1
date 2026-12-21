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
import me.mioclient.m..3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo;
import me.mioclient.m..RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.client.input.Input;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static float m$$ORtGYMqDcHg4LkeoCVy3f8B7yjtDv6yLBSBeipjQ1WKWjSMjzdOyXsZ6tQwN5a4aOPfln2ifNp5caviiVwiQBuC04Qqi82nuv;
   public static float m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[80];
   public static final String[] h = new String[80];

   static {
      a();
      long var8 = 2015294771453040159L;
      long[] var14 = new long[40];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"jkTU65nlOG33kr19qaBa",1169740361>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"7wp9QTY57aNC8o6l1YoA",311241872>()
            );
         long[] var10000 = var14;
         var10001 = var11++;
         long var10002 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var30 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var30;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[40];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        23994, 1107182313463072035L
                     );
                     long var0 = 6156766212635238819L;
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"HuiZAPUc6PyMe9OK1HF5",906556162>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"5SCO41pOSl9rC3NkibwW",538077859>()
                           );
                        var10000 = var6;
                        var21 = var3++;
                        var10002 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var30 = var10002 ^ var0;
                           switch (var10003) {
                              case 0:
                                 var10000[var21] = var30;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Long[16];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ð">(
                                       b(7884, 3215247547395038922L), 4894186301085077L
                                    );
                                    m$$ORtGYMqDcHg4LkeoCVy3f8B7yjtDv6yLBSBeipjQ1WKWjSMjzdOyXsZ6tQwN5a4aOPfln2ifNp5caviiVwiQBuC04Qqi82nuv = a<"ð">(
                                       (
                                             (
                                                         (
                                                               a(12216, 354511123597145860L) >>> a(26986, 1444362969988624856L)
                                                                  | a(1195, 5905544411406179340L) << a(22850, 3284756010793288184L)
                                                            )
                                                            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                               << 3
                                                      )
                                                      - (
                                                         āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            & a(30105, 6163705860240829742L)
                                                      )
                                                   >>> a(7615, 8605176010402628865L)
                                                | (
                                                         (
                                                               a(1195, 5905544411406179340L) >>> a(26986, 1444362969988624856L)
                                                                  | a(1195, 5905544411406179340L) << a(19402, 6206306562392970070L)
                                                            )
                                                            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                               << 3
                                                      )
                                                      - (
                                                         āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            & a(30105, 6163705860240829742L)
                                                      )
                                                   << a(30137, 6437132138089409800L)
                                          )
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> a(5313, 5747601666138967166L),
                                       4725400957400671L
                                    );
                                    m$$3l6VlTJiU77oG9NyySe9sM9zmpGEtPDD8eHOVulOzTXc5R1snOTsMuoUfpYUbozvZEDp2tdkeS9EiKrHl3lX7IeJN0BBnnsYj = m$$ORtGYMqDcHg4LkeoCVy3f8B7yjtDv6yLBSBeipjQ1WKWjSMjzdOyXsZ6tQwN5a4aOPfln2ifNp5caviiVwiQBuC04Qqi82nuv
                                       * a<"ð">(
                                          (
                                                a(30911, 7882839216552206358L)
                                                   ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      & a(30105, 6163705860240829742L)
                                             )
                                             - (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      >> a(17116, 6136639709075593844L)
                                                   & a(30105, 6163705860240829742L)
                                             ),
                                          4725400957400671L
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"V9hwHDlXJmaSIIA0TWX9",578667144>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"AvjeOaLrZqylJpbK5CHO",1797407766>()
                              );
                           var10000 = var6;
                           var21 = var3++;
                           var10002 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var30;
                  if (var10 < var13) {
                     continue label38;
                  }

                  var13 = (var12 = (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"59OzzOsEr7H8ob13P85q",443205735>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ<"6IAQJiHU04vf6ARLv7Ht",1719228451>()
               );
            var10000 = var14;
            var10001 = var11++;
            var10002 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10003 = 0;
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

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 16384) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               g[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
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
               var10 = b(1931784981968416L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = h[var2];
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
               g[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(1931784981968416L);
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
               var21 = b(1931784981968416L);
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

   public static int a(long var0) {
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
               case 0 -> 29;
               case 1 -> 49;
               case 2 -> 59;
               case 3 -> 13;
               case 4 -> 48;
               case 5 -> 33;
               case 6 -> 17;
               case 7 -> 0;
               case 8 -> 22;
               case 9 -> 34;
               case 10 -> 14;
               case 11 -> 54;
               case 12 -> 40;
               case 13 -> 9;
               case 14 -> 43;
               case 15 -> 53;
               case 16 -> 16;
               case 17 -> 12;
               case 18 -> 28;
               case 19 -> 63;
               case 20 -> 26;
               case 21 -> 35;
               case 22 -> 56;
               case 23 -> 55;
               case 24 -> 36;
               case 25 -> 4;
               case 26 -> 20;
               case 27 -> 6;
               case 28 -> 30;
               case 29 -> 19;
               case 30 -> 62;
               case 31 -> 2;
               case 32 -> 58;
               case 33 -> 50;
               case 34 -> 1;
               case 35 -> 10;
               case 36 -> 18;
               case 37 -> 32;
               case 38 -> 7;
               case 39 -> 52;
               case 40 -> 23;
               case 41 -> 31;
               case 42 -> 3;
               case 43 -> 44;
               case 44 -> 37;
               case 45 -> 45;
               case 46 -> 21;
               case 47 -> 27;
               case 48 -> 47;
               case 49 -> 24;
               case 50 -> 25;
               case 51 -> 42;
               case 52 -> 11;
               case 53 -> 8;
               case 54 -> 61;
               case 55 -> 5;
               case 56 -> 60;
               case 57 -> 15;
               case 58 -> 39;
               case 59 -> 46;
               case 60 -> 57;
               case 61 -> 51;
               case 62 -> 41;
               default -> 38;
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
            "me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6334;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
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
         if (var6 != 229 && var6 != 213 && var6 != 'e' && var6 != 'g') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 204) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 240) {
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
            } else if (var6 == 213) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'e') {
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

   public static void a() {
      g[0] = "\u000fL/\u000ez\u0007\u0004C>A\u0019\n\u0011E";
      g[1] = double.class;
      h[1] = "java/lang/Double";
      g[2] = "s0+0M\u0005s0<lA\ni{<rA\u001fn\nn.\u0011T(";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = "r4P\u00102\nr4GL>\u0005h\u007fGR>\u0010o\u000e\u0013\ni";
      g[5] = "[JTM\u0013=UC\u0013E\u0014&\u0018B^\u0004\u001d\u000b{LLk\u00124WILS\u0002\"SdJu)jxm\"\u00179\u0011CL\u000etH\bs\u001f#\u0019\u0015>T@Ch\u0013\u0002\u0005\u00190D\r\u0005`B\u0010\u0013 \u0019ln9y6\u001cl\\\u000fL\u0018f@\\Mr><]\u001bOF)(af\u001ev\"d{b\u0018sJ1eH)b\u0011";
      g[6] = float.class;
      h[6] = "java/lang/Float";
      g[7] = "@(~\bzR@(iTv]ZciJvH]\u0012=\u0012#";
      g[8] = "n1";
      g[9] = "\u0017OO\u0013\u0000\u0016\u001c@^\\g\u0014\tK^\u0017\\";
      g[10] = int.class;
      h[10] = "java/lang/Integer";
      g[11] = "\u0018;WUM\r\u00134F\u001a%\r\u001d;U";
      g[12] = "\u0011 uxT%\u001a/d7>&\u000e#o|";
      g[13] = long.class;
      h[13] = "java/lang/Long";
      g[14] = "Pw #\u000f\u000b^~g+\b\u0010\u0013\u007f*j4,Da7\u001a)\u000bRV=4 U^ZI\u0017Q\u0011^BH:(\"vwo-\b7\u0005E>?,Rrb;\t\u0014\u0000od]\u0004P\u001cKa9$1\u0014kQI\u000b\"\u000fo`:-\u0001\u0016^Yi\u001f\u0002\rW\"i\u000bW\\DPcv)\rlf[$%2\tEB=2";
      g[15] = void.class;
      h[15] = "java/lang/Void";
      g[16] = "\u001e\u00118a=Z\u0010\u0018\u007fi:A]\u00192(5d&\u0006xD3dG$#a\u0001[\u001b\u001cOk#G6\u0006SV\u001dC;MR@=bC&dY=\u0006\u0005? v2c@>F>\u0016PG'&V\u001cs\u001c#%I?y&=rk\u0015t!\u0001f:\u0003]\u001a:g\u007f\u0006z\u0012Ftx9a\u0016Ln}`D\u001b@gD9";
      g[17] = "A\u0012Vi\u0012\u0014A\u0012A5\u001e\u001b[YA+\u001e\u000e\\(\u0013uFN";
      g[18] = "6g\\d\u000e[6gK8\u0002T,,K&\u0002A+]\u001er[\u0002";
      g[19] = "`\u0016v08|`\u0016al4sz]ar4f},3(`\"";
      g[20] = "r^\n^Y\rr^\u001d\u0002U\u0002h\u0015\u001d\u001cU\u0017odLD\u0007";
      g[21] = "u5\u0004v\\(u5\u0013*P'o~\u00134P2h\u000fCm\u0002s";
      g[22] = "\u000e3?\u000bD\"\u0005<.D97\u0017&,\u0007";
      g[23] = "<\u0015\u00105\nT\"\u001d\nzmU3\u0006\u0007 KS";
      g[24] = "\u007f98eG\u0017\u007f9/9K\u0018er/'K\rb\u0003~x\u0012";
      g[25] = "\u001d#\u0017>)\u0003\u001d#\u0000b%\f\u0007h\u0000|%\u0019\u0000\u0019Q&q";
      g[26] = "O\u0011.0c'Q\u00194\u007f\u0001;V\u0004";
      g[27] = "sG\u001ecIwxH\u000f,(ysC\u000bv";
      g[28] = "\u0005d\u0019=\u0018\n\u0005d\u000ea\u0014\u0005\u001f/\u000e\u007f\u0014\u0010\u0018^[ M";
      g[29] = "<()L[Z<(>\u0010WU&c>\u000eW@!\u0012lP\u000f\u0004";
      g[30] = "oX\u00153\bVdW\u0004|oN`K\u00020J_";
      g[31] = "\u000eENdy_\u000eEY8uP\u0014\u000eY&uE\u0013\u007f\b~%";
      g[32] = "6\u0012i\u001a/9jF6\u001d]0`\u0003i@1\u00020O3\u0016]5d\u0001vH=?}\u001ck'";
      g[33] = "9t!\u0013b\u00070e|xf]3\u0006%G!_?js\u0013'GU?#D~V9iwBf<";
      g[34] = "wzj\u0019p16bz\u001a\u0011n`3H L{\u0002ss:rz\u0017p][,P\u0011z&/lFp$Y\u0005vZ cq+}U\u0007NDVkY\u0013BD#x6\t~-\u0003zP\u000bci^xUpov+ap\r{g4\u007ff)NW\u0001ae t*\u001a~k\u000e`W!|4\tRHXWe\u0010PIf}kw&i\u000fmz'v\u0016Yta/n(\\is|\u001f,Xh`5`&YlyL";
      g[35] = "\u001be\u000b\u001fwRR}\u001f\u001b\u001dCE{\u00152&\u0011\u001c'm_#QIg\u0012U\"UP\u001e";
      g[36] = "Kk\u0016_\u0014\b\u0017?IXf\u0001\u001dz\u0016\u0005\n3N?LRf^N\u007f\u001d\u001b\u0019TO{\u0004b";
      g[37] = "\"\u001bnr'g+\n3\u00193;5ij&d?$\u0005<rb'NPl%;6\"\u00068##\\";
      g[38] = "j\\T:\u0001(7\u0002\u0003x8rjB\u0005cT@>\u0006_=\u0006\u0017>\u0001YgR{hU_\u007f8";
      g[39] = "\fAuQ#E\u0006XhLL@\u0001TkI rU\u00102\u0012L\u001cS\u0014hD J\u0007\u0012p.,L\u0012WdN&U\u000fJ\u000b";
      g[40] = "\b|#\u0006\u0014\rY 1\u0013*Y\u0005m;\rFkQ)jR*]\tvd\u000f@D\u0003.aj";
      g[41] = ">8D~\u0010\u0007\u007f T}qX)qJ|\u0000RH\r\u0003[\u0000ryffe\bb>m^a\u0014B5\u0001s~\u0018D<\u0017U`6LA\u0014\u0003cOmL7FQ0Zh\u0016\u0003GKm5\"e1\u0015Qk\fC9\u0013\u0003g\"W;-_\u007f4\u0003E!P:\"eS5pH4Jx\n\u0003c\u0016\u0000QAb4\u0013\b\u0001K\u0003|6A~A\u0002x/88N\u0001f7Tn\u001a\u0007~]\u0001>M^o1WjKF\u0005";
      g[42] = "{\u0014\u0003\u001aG\u0000:\f\u0013\u0019&_l]\r\u0018WU\r!D?Wu<J!\u0001_e{A\u0019\u0005CEp-4\u001aOCy;\u0012\u0004aK\u00048D\u0007\u0018j\t\u001b\u00015g]-:D#\u001cjp\u000e\"UBV. \u0004]D\u0004\"\u000e\u0010_zX:\u0018D!vW\u007f\u000e\"7bw\r\u0018\r\u001c]\u0004&:G5\u0016eq?Oe\u001a\\\u007f\u0013O\u0004JH1J\u007fXD\u0002>\u001a\u0015\u0001XCqqFZ\u001aY*\u001d\u0010\u000e\u001cA@L\u0005]A\np\u0017B\u0005\u001f:";
      g[43] = "ctf\f7\u001ese6\\H\u0012bh=R$ 6%`\u000exwbvl\u000bqH?(;IH";
      g[44] = "D\u000eA\u0012\u0000W\u0018Z\u001e\u0015r^\u0012\u001fAH\u001elB\\\u0019\u0012r\u0007\u0019\\C\u001f\u0013W\r\u0012\u001a/N]@\u0001\u0011N\u001eI\u000eX!";
      g[45] = "<do\u0018ks`00\u001f\u0019zjuoBuH912\u0014\u0019tv7vXk}xuf%#!~bvZ) z{\u000f";
      g[46] = "\u0004>Yt\u001b~Xj\u0006siwR/Y.\u0005E\u0005o\tsY\u0012\u0005m@\"\u0010m\u000flD;i";
      g[47] = "hS\u0019-P\u0005v\r@(2\\f\u0017\u00182^n;U@m2Z;Z@(\r[7U\u0001URPu\u0014\u00175XIh\tx1\fBa\r\u001f-\t^:k";
      g[48] = "\u0003aq0Mx^?&rt\"\u0003\u007f i\u0018\u0010W;z7IGW<|m\u001e+\u0001hzut";
      g[49] = ";%\u0014D'\u00001<\tYH\u000560\n\\$7j|[;q_g/\u0000W'\u000ba7j\u0002w\\8&\u0006T#Z LS\u0004t\u00031 \u0005Pr\u001b[,\u0003E7\u000f;&\u001aX*`";
      g[50] = "p^>PLE`On\u00003IqBe\u000e_{%\u000e:X\u0003,q\\4W\n\u0013,\u0002c\u00153";
      g[51] = "\f{\ral'Mc\u001db\rx\u001b2\u0003c|rzNJD|RK%/ztB\f.\u0017~hb\u0007B:add\u000eT\u001c\u007fJlsWJ|3M~t\u000fNLzZUJX7M\u0007a,.iqYO\n&o#Ua\u001e$Q\u007fMwJZ]p\ba,LIPzw\u0003gv#QUIN=B\u0006PA\u001ea}\f'\u000ewql\\wqso,\t'N.1{K\u001eK tvNaA!po7";
      g[52] = "&\u007fg^\u0006k?u?[c`;sz\b\u001ff=\u001eo\u0005Y|.uo\u0010\u0002pG";
      g[53] = "Emvi\u0019\u0010\u001b8w~{U\u0016\u007fdh\u0000B1pu\u007f\u0000/Ddcq\n\u0011Ayq\"{\u0010\u001ekjcE\u0015\u0003y9\u0012";
      g[54] = "-\u0015F2i#t\t\u0007}\u0002,}\u000b\u001e+n\u001e+ND|\u0002-a\u0014\u0000w8v)\u0016\u0015L";
      g[55] = "t\u0010;\u001ar6t\u0005`\u0016\u001b=r\u000fG\nk!\u001bN?\u001ep$dD>\u001ai]";
      g[56] = ";zM\u007fcFf$\u001a=Z\u001c;d\u001c&6.o GxZ@i$\u001f+6\u0016=\"\u0007AcFj{\u0016-5\u0012lc|xeE5r\u0010.1C-\u0018\u0011#kGo'L}<\u0005V";
      g[57] = "nn^3Ing\u007f\u0003XJ2Nq\f\"[8y\u001cZg\n6hp\f3\f.\u0002%\\dU?ns\bbMU";
      g[58] = "5q>5Vy<`c^U%\u0003jo?@$\"\u0003:a\u0015!3ol5\u00139Y:<bJ(5lhdRB";
      g[59] = "C~9/1\u0017L8fv\tC@>?)eq\u0014\u007fds1&\u0014}c-cJB)e5\t\u001f\u0012~<$eIFx$N0\u0019\u0011!5\"fM\u00179_w6\u001aN(3!b\u001cVB";
      g[60] = "\u0004P8NIa\rAe%_&\u0001D?%\u000feTAoIY1RY\u0005\u001c\tf\u000bHiJ]`\u0013\"<\u001a\n9\u0002NjN\f!h";
      g[61] = "r w\u0014\\n$l\u007fY?7tlxNS\u0005$-'\u0019?m|z{X\u0001hah()";
      g[62] = "T^ek\u0006Z[Djx|HGX/{\u001a_fC0{9B^F4m|\u0012X\\8g\u0005CJA7\u0016";
      g[63] = "Z/tqn\u0019Z:/}\u0007\u0014X;2\feJO'4t>\u0002OwN";
      g[64] = "\b%\u0001D\u000faVp\u0000Sm$[7\u0013E\u001636v\u001bU\u000e/\bs\u0006G]^\t,\u0014\\\u001c`\f1\u0006\u000fm";
      g[65] = "Oy%v7u\u0013-zqE|\u0019h%,)NJ-|qEr\u0005*<67{\u000bh,K.)\u001b)&wxe\u0013dE";
      g[66] = "6`\u000b\u001dyh?qVvc2<\u0012\u000fI:00~Y\u001d<(Z+\tJe96}]L}Sc-\n\u0015l?5y\f\r\u0006";
      g[67] = ")p`h<s/b`([/p}P0'5JfT5<'j\u0001%41-g? )#~\u0016=|n9~wmh `N";
      g[68] = ">Z\b7:pe\u0017H:T,i@]\u000254uzU\u000435dB_He*pKC148mD2qktmL^'?ru&";
      g[69] = "!BTv4\u0010:\u001c\\}\u000f'z]\u0003f7\u000b\tMr*EH\fKAkiD(GyYI\u00101bs-u>2PVSh'\u000b\u0014V.lF!q\b-2=0COWK\u0015tG^uV++LlU>\u001e\nGt+}\u0000{Gxl]:\r@yt^2\u0017~\npk>\u0019Q\u007feuA)\u0017a\u0017>\u001b5ABno\t(N3(j\u0013(]\r-w\u0001{,";
      g[70] = "V^\u0004:\u0002\u0004\\G\u0019'm\u0001[K\u001a\"\u00013\r\nGz]d\u000f\bF&\u0007\bY\\@>m\u0004_I\u0005*\r\u000eFT\u0018E";
      g[71] = "{UdWH\u0001'\u0001;P:\b-Dd\rV:z\u0003?S\nmy\u00078\tP\u0001/S>\u0011:";
      g[72] = "l\u0010\u0007km.%\b\u0013o\u0007?2\u000e\u0019F<mkQa+9->\u0012\u001e!8)'k";
      g[73] = "?T\u001fRv\u001cjM\u001f\r\u000b\u0007\"\u0005;*V\u0012@E\u00000h\u0013UF.Q69SLU%v/2\u0012*\u000fl3bU\u0002!g<Ex7\\q0Qt7)b_KH^\t`9IU\u001aTb<2Y\u0005!{\u0019OM\u0014>e\u000fkx$\u000b{\fbBY\u0010d\u0002LV$+f]Kd;RM\fRf:l2]2J\u000f\u0000d\t4ReU4^mC\t\u0003`Xu)\f\r`\u0018hU\u0007\u0014oX\u000e";
      g[74] = "EN\u000bB:g\u0018\u0010\\\u0000\u0003=EPZ\u001bo\u000f\u0011\u0014\u0000A\u00035J\u001d\u0004E<h\u0014JF|:g\u0014OP\u0010l3\u0012W:";
      g[75] = "!Hz>f\u0004=Mfe\u0000\u00029\u001b{=|\u0004?vn0:\u001e,\u001dn%a\u0012E";
      g[76] = "TLszT6\b\u0018,}&?\u0002]s J\rT\u001f/z\u001aZSG,%\u0016;\u0003Sb|&";
      g[77] = "J]`zN@\u0003Et~$Q\u0014C~W\u001f\u0003M\u001e\u0006:\u001aC\u0018_y0\u001bG\u0001&";
      g[78] = "7(6iS$~0\"m95i6(D\u0002g3bP)\u0007'e*/#\u0006#|S";
      g[79] = "8QI6R\u0017yIY53H/\u0018U\u000b^OBuDr\u000bN2XK\bJG\u007fIoyJ]xle\fv\u001d:Fo(\u000euJ\nm\u0003u\u0014]u\u000f5c\u00122\t\u0005.jOokv'p\u007fyDU\u0002wajm\u0005+t\u001c[^i2\u007f}S~\b\u0006HolHq-\tB@^\u007f\u0002UC|p{I\fHiWDw\tU{\u00045s\rThMJy\fPq4";
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static double[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT var0, double var1
   ) {
      if (a<"ð">(
         (
               a(24163, 5931183471380612822L) >>> (a(7758, 8303809594712229588L) & a(26986, 1444362969988624856L))
                  | a(12485, 1259202373426849880L) << a(22898, 8746052725960425936L) - (a(7758, 8303809594712229588L) & a(26986, 1444362969988624856L))
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         5626811630874827L
      )) {
         double[] var3 = a<"ð">(
            a<"Ì">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
               3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge(),
               3109588648657856L
            ),
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3913,
            var1,
            2971499702901820L
         );
         a<"Ì">(var0, var3[0], var3[1], 5141947181959158L);
         return var3;
      } else {
         a<"Ì">(var0, 0.0, 0.0, 5141947181959158L);
         double[] var10000 = new double[(
                  (int)(
                        b(17258, 3377387741977150305L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(30105, 6163705860240829742L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(17116, 6136639709075593844L)
                        & a(30105, 6163705860240829742L)
                        & a(30105, 6163705860240829742L)
               )
               << a(17116, 6136639709075593844L)
            | (int)(
                  b(29354, 9144456684195951269L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(17116, 6136639709075593844L)
                           & a(30105, 6163705860240829742L)
                     )
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & a(30105, 6163705860240829742L)
                  & a(30105, 6163705860240829742L)];
         var10000[0] = 0.0;
         var10000[1] = 0.0;
         return var10000;
      }
   }

   public static double m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(boolean var0, double var1) {
      double var3 = var1;
      if (a<"Ì">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         StatusEffects.field_5904,
         3230828896905173L
      )) {
         int var5 = a<"Ì">(
            a<"Ì">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
               StatusEffects.field_5904,
               4589214188471888L
            ),
            4337757057803758L
         );
         var3 = var1 * (a<"ð">(b(22889, 2714521281734646116L), 4808426265280225L) + a<"ð">(b(8066, 7167043873196466050L), 4808426265280225L) * (var5 + 1));
      }

      try {
         if (!var0
            || !a<"Ì">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
               StatusEffects.field_5909,
               3230828896905173L
            )) {
            return var3;
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      int var7 = a<"Ì">(
         a<"Ì">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
            StatusEffects.field_5909,
            4589214188471888L
         ),
         4337757057803758L
      );
      var3 /= a<"ð">(b(25090, 5141521738859061770L), 4808426265280225L) + a<"ð">(b(24568, 6471879474473410559L), 4808426265280225L) * (var7 + 1);
      return var3;
   }

   public static double[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      float param0, Input param1, double param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: getfield net/minecraft/client/input/Input.field_55868 Lnet/minecraft/util/math/Vec2f;
      // 004: getfield net/minecraft/util/math/Vec2f.field_1342 F
      // 007: fstore 4
      // 009: aload 1
      // 00a: getfield net/minecraft/client/input/Input.field_55868 Lnet/minecraft/util/math/Vec2f;
      // 00d: getfield net/minecraft/util/math/Vec2f.field_1343 F
      // 010: fstore 5
      // 012: fload 0
      // 013: fstore 6
      // 015: fload 4
      // 017: fconst_0
      // 018: fcmpl
      // 019: ifeq 182
      // 01c: fload 5
      // 01e: fconst_0
      // 01f: fcmpl
      // 020: ifle 04f
      // 023: goto 02a
      // 026: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 029: athrow
      // 02a: fload 6
      // 02c: fload 4
      // 02e: fconst_0
      // 02f: fcmpl
      // 030: ifle 045
      // 033: goto 03a
      // 036: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 039: athrow
      // 03a: getstatic me/mioclient/m$$gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd.m$$6W17VFzuds5T6cOVlT6zM6SJ20NYsxBnu0W5C71qEWI2FZFLkPhmeFTdwgqshSYKE7KOMYsV3zArc6IWsLcjb7k7DuYfgI08d I
      // 03d: ineg
      // 03e: goto 048
      // 041: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 044: athrow
      // 045: getstatic me/mioclient/m$$gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd.m$$6W17VFzuds5T6cOVlT6zM6SJ20NYsxBnu0W5C71qEWI2FZFLkPhmeFTdwgqshSYKE7KOMYsV3zArc6IWsLcjb7k7DuYfgI08d I
      // 048: i2f
      // 049: fadd
      // 04a: fstore 6
      // 04c: goto 078
      // 04f: fload 5
      // 051: fconst_0
      // 052: fcmpg
      // 053: ifge 078
      // 056: fload 6
      // 058: fload 4
      // 05a: fconst_0
      // 05b: fcmpl
      // 05c: ifle 070
      // 05f: goto 066
      // 062: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 065: athrow
      // 066: getstatic me/mioclient/m$$gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd.m$$6W17VFzuds5T6cOVlT6zM6SJ20NYsxBnu0W5C71qEWI2FZFLkPhmeFTdwgqshSYKE7KOMYsV3zArc6IWsLcjb7k7DuYfgI08d I
      // 069: goto 074
      // 06c: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06f: athrow
      // 070: getstatic me/mioclient/m$$gecJhhZ5bqsyAmY1nCyDbpcflBo5co5nSuBpV58RsYFIwQvpmrPVCePYqvctZ54LDWestqhB64wMl84nltFiv4eMa7ymqLzqd.m$$6W17VFzuds5T6cOVlT6zM6SJ20NYsxBnu0W5C71qEWI2FZFLkPhmeFTdwgqshSYKE7KOMYsV3zArc6IWsLcjb7k7DuYfgI08d I
      // 073: ineg
      // 074: i2f
      // 075: fadd
      // 076: fstore 6
      // 078: fconst_0
      // 079: fstore 5
      // 07b: fload 4
      // 07d: fconst_0
      // 07e: fcmpl
      // 07f: ifle 0d8
      // 082: sipush 4496
      // 085: ldc2_w 8868809610221127950
      // 088: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 08b: sipush 3456
      // 08e: ldc2_w 6463800390280680763
      // 091: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 094: sipush 3639
      // 097: ldc2_w 7324909818280875674
      // 09a: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 09d: iand
      // 09e: iushr
      // 09f: sipush 1635
      // 0a2: ldc2_w 7173165250570755797
      // 0a5: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0a8: sipush 25098
      // 0ab: ldc2_w 1026519061942532768
      // 0ae: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0b1: sipush 7758
      // 0b4: ldc2_w 8303809594712229588
      // 0b7: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0ba: sipush 26986
      // 0bd: ldc2_w 1444362969988624856
      // 0c0: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0c3: iand
      // 0c4: isub
      // 0c5: ishl
      // 0c6: ior
      // 0c7: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ca: ixor
      // 0cb: ldc2_w 4725400957400671
      // 0ce: invokedynamic ð (IJ)F bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: fstore 4
      // 0d5: goto 182
      // 0d8: fload 4
      // 0da: fconst_0
      // 0db: fcmpg
      // 0dc: ifge 182
      // 0df: sipush 29623
      // 0e2: ldc2_w 7101223956642360091
      // 0e5: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0e8: bipush 5
      // 0e9: iushr
      // 0ea: sipush 15220
      // 0ed: ldc2_w 8774916537380971479
      // 0f0: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0f3: sipush 26190
      // 0f6: ldc2_w 4808383940750606056
      // 0f9: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0fc: ishl
      // 0fd: ior
      // 0fe: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 101: sipush 26986
      // 104: ldc2_w 1444362969988624856
      // 107: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 10a: ishl
      // 10b: ixor
      // 10c: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10f: sipush 14879
      // 112: ldc2_w 5484214025905480372
      // 115: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 118: iand
      // 119: isub
      // 11a: sipush 12140
      // 11d: ldc2_w 16689608388851703
      // 120: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 123: iushr
      // 124: sipush 15220
      // 127: ldc2_w 8774916537380971479
      // 12a: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 12d: bipush 5
      // 12e: iushr
      // 12f: sipush 15220
      // 132: ldc2_w 8774916537380971479
      // 135: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 138: sipush 27052
      // 13b: ldc2_w 3646126172253614344
      // 13e: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 141: ishl
      // 142: ior
      // 143: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 146: sipush 26986
      // 149: ldc2_w 1444362969988624856
      // 14c: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 14f: ishl
      // 150: ixor
      // 151: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 154: sipush 30105
      // 157: ldc2_w 6163705860240829742
      // 15a: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 15d: iand
      // 15e: isub
      // 15f: sipush 14638
      // 162: ldc2_w 6069851059575693718
      // 165: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 168: ishl
      // 169: ior
      // 16a: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16d: sipush 26249
      // 170: ldc2_w 8753733690929872441
      // 173: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 176: iushr
      // 177: ixor
      // 178: ldc2_w 4725400957400671
      // 17b: invokedynamic ð (IJ)F bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: fstore 4
      // 182: fload 4
      // 184: f2d
      // 185: dload 2
      // 186: dmul
      // 187: fload 6
      // 189: f2d
      // 18a: ldc2_w 4138231157154671
      // 18d: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w 2349297341966060
      // 195: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: dneg
      // 19b: dmul
      // 19c: fload 5
      // 19e: f2d
      // 19f: dload 2
      // 1a0: dmul
      // 1a1: fload 6
      // 1a3: f2d
      // 1a4: ldc2_w 4138231157154671
      // 1a7: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w 2650748016489064
      // 1af: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: dmul
      // 1b5: dadd
      // 1b6: dstore 7
      // 1b8: sipush 21881
      // 1bb: fload 4
      // 1bd: f2d
      // 1be: dload 2
      // 1bf: dmul
      // 1c0: fload 6
      // 1c2: f2d
      // 1c3: ldc2_w 4138231157154671
      // 1c6: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w 2650748016489064
      // 1ce: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: dmul
      // 1d4: fload 5
      // 1d6: f2d
      // 1d7: dload 2
      // 1d8: dmul
      // 1d9: fload 6
      // 1db: f2d
      // 1dc: ldc2_w 4138231157154671
      // 1df: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w 2349297341966060
      // 1e7: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: dneg
      // 1ed: dmul
      // 1ee: dsub
      // 1ef: dstore 9
      // 1f1: ldc2_w 1060221381164060118
      // 1f4: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 1f7: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fa: sipush 30105
      // 1fd: ldc2_w 6163705860240829742
      // 200: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 203: iand
      // 204: isub
      // 205: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 208: sipush 17116
      // 20b: ldc2_w 6136639709075593844
      // 20e: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 211: iushr
      // 212: sipush 30105
      // 215: ldc2_w 6163705860240829742
      // 218: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 21b: iand
      // 21c: iadd
      // 21d: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 220: ixor
      // 221: newarray 7
      // 223: dup
      // 224: bipush 0
      // 225: dload 7
      // 227: dastore
      // 228: dup
      // 229: bipush 1
      // 22a: dload 9
      // 22c: dastore
      // 22d: areturn
   }

   public static double m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      double var0, double var2, double var4, long var6
   ) {
      try {
         if (var2 >= var0) {
            return var0;
         }
      } catch (InvalidIdentifierException var12) {
         throw a(var12);
      }

      double var8 = a<"ð">(
         (a<"ð">(4414493571584087L) - var6) / (var4 * a<"ð">(b(7061, 7219732455120165788L), 4808426265280225L)),
         0.0,
         a<"ð">(b(25090, 5141521738859061770L), 4808426265280225L),
         4220333913215956L
      );
      double var10 = var2 + (var0 - var2) * var8;
      return a<"ð">(var10, var0, 4701219602356608L);
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Vec3d var0) {
      return a<"ð">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, var0, 3596205681249965L);
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(PlayerEntity var0, Vec3d var1) {
      Vec3d var2 = a<"Ì">(var0, 3545769619104043L);
      if (a<"ð">(
         var0,
         (
                  ~(
                           (
                                 a(19820, 6775448667039126989L) >>> a(17116, 6136639709075593844L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & a(30105, 6163705860240829742L)
                              )
                              & a(30105, 6163705860240829742L)
                        )
                        + 1
                     & a(30105, 6163705860240829742L)
               )
               << a(17116, 6136639709075593844L)
            | (
                  a(18593, 4864147075443380281L) & a(30105, 6163705860240829742L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(17116, 6136639709075593844L)
                        & a(30105, 6163705860240829742L)
               )
               & a(30105, 6163705860240829742L),
         2444782245159599L
      )) {
         Vec3d var3 = a<"Ì">(
            a<"Ì">(var0, 3054604671434428L),
            a<"Ì">(var2, 2692757930352945L) * a<"ð">(b(20906, 4005786465875726752L), 4808426265280225L),
            0.0,
            a<"Ì">(var2, 3382904401811072L) * a<"ð">(b(23308, 83607301406300937L), 4808426265280225L),
            3957528093634558L
         );
         Vec3d var4 = a<"Ì">(
            a<"Ì">(var0, 3054604671434428L),
            a<"Ì">(var2, 2692757930352945L) * a<"ð">(b(24295, 1707806904683896549L), 4808426265280225L),
            0.0,
            a<"Ì">(var2, 3382904401811072L) * a<"ð">(b(32727, 8553160531090915289L), 4808426265280225L),
            3957528093634558L
         );

         try {
            if (a<"Ì">(var3, var1, 5226611880333026L) < a<"Ì">(var4, var1, 5226611880333026L)) {
               return true;
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(PlayerEntity param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 0a
      // 04: bipush 0
      // 05: ireturn
      // 06: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09: athrow
      // 0a: aload 0
      // 0b: instanceof net/minecraft/client/network/ClientPlayerEntity
      // 0e: ifeq 46
      // 11: aload 0
      // 12: checkcast net/minecraft/client/network/ClientPlayerEntity
      // 15: astore 2
      // 16: aload 2
      // 17: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 1a: ldc2_w 3863036418215894
      // 1d: invokedynamic Ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec2f; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 3
      // 23: aload 3
      // 24: getfield net/minecraft/util/math/Vec2f.field_1342 F
      // 27: fconst_0
      // 28: fcmpl
      // 29: ifne 3c
      // 2c: aload 3
      // 2d: getfield net/minecraft/util/math/Vec2f.field_1343 F
      // 30: fconst_0
      // 31: fcmpl
      // 32: ifeq 44
      // 35: goto 3c
      // 38: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 45
      // 40: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 43: athrow
      // 44: bipush 0
      // 45: ireturn
      // 46: aload 0
      // 47: getfield net/minecraft/entity/player/PlayerEntity.field_6250 F
      // 4a: fconst_0
      // 4b: fcmpl
      // 4c: ifne 5f
      // 4f: aload 0
      // 50: getfield net/minecraft/entity/player/PlayerEntity.field_6212 F
      // 53: fconst_0
      // 54: fcmpl
      // 55: ifeq 67
      // 58: goto 5f
      // 5b: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5e: athrow
      // 5f: bipush 1
      // 60: goto 68
      // 63: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 66: athrow
      // 67: bipush 0
      // 68: ireturn
   }

   public static double m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(double param0, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 3297575157073735
      // 009: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 02c
      // 011: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 014: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 017: getfield net/minecraft/client/network/ClientPlayerEntity.field_5976 Z
      // 01a: ifeq 02c
      // 01d: goto 024
      // 020: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 023: athrow
      // 024: bipush 1
      // 025: goto 02d
      // 028: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02b: athrow
      // 02c: bipush 0
      // 02d: istore 3
      // 02e: iload 3
      // 02f: ifne 038
      // 032: dconst_0
      // 033: dreturn
      // 034: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 037: athrow
      // 038: sipush 8453
      // 03b: ldc2_w 3422079894981632260
      // 03e: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.b (IJ)J
      // 041: ldc2_w 4808426265280225
      // 044: invokedynamic ð (JJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: dstore 4
      // 04b: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 04e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 051: ldc2_w 2306130968968837
      // 054: invokedynamic Ì (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: dconst_0
      // 05a: sipush 30326
      // 05d: ldc2_w 2849434026094900858
      // 060: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.b (IJ)J
      // 063: ldc2_w 4808426265280225
      // 066: invokedynamic ð (JJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: dconst_0
      // 06c: ldc2_w 3469431356484866
      // 06f: invokedynamic Ì (Ljava/lang/Object;DDDJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: sipush 32621
      // 077: ldc2_w 2334263608041717609
      // 07a: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.b (IJ)J
      // 07d: ldc2_w 4808426265280225
      // 080: invokedynamic ð (JJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w 2778785070638258
      // 088: invokedynamic Ì (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: astore 6
      // 08f: aload 6
      // 091: aload 6
      // 093: getfield net/minecraft/util/math/Box.field_1325 D
      // 096: dload 0
      // 097: dadd
      // 098: ldc2_w 4951057681302156
      // 09b: invokedynamic Ì (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: astore 6
      // 0a2: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a5: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0a8: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0ab: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ae: aload 6
      // 0b0: ldc2_w 3317122448861642
      // 0b3: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 5325632040916882
      // 0bb: invokedynamic Ì (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: astore 7
      // 0c2: aload 7
      // 0c4: ldc2_w 3938219358248187
      // 0c7: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ifeq 126
      // 0cf: aload 7
      // 0d1: ldc2_w 4445006809486355
      // 0d4: invokedynamic Ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: checkcast net/minecraft/util/shape/VoxelShape
      // 0dc: astore 8
      // 0de: aload 8
      // 0e0: ldc2_w 2819059466887121
      // 0e3: invokedynamic Ì (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w 3716056808180145
      // 0eb: invokedynamic Ì (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: astore 9
      // 0f2: aload 9
      // 0f4: ldc2_w 3938219358248187
      // 0f7: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ifeq 123
      // 0ff: aload 9
      // 101: ldc2_w 4445006809486355
      // 104: invokedynamic Ì (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: checkcast net/minecraft/util/math/Box
      // 10c: astore 10
      // 10e: aload 10
      // 110: getfield net/minecraft/util/math/Box.field_1325 D
      // 113: dload 4
      // 115: dcmpl
      // 116: ifle 120
      // 119: aload 10
      // 11b: getfield net/minecraft/util/math/Box.field_1325 D
      // 11e: dstore 4
      // 120: goto 0f2
      // 123: goto 0c2
      // 126: dload 4
      // 128: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 12b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 12e: ldc2_w 5016640768663280
      // 131: invokedynamic Ì (Ljava/lang/Object;J)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: dsub
      // 137: dstore 4
      // 139: dload 4
      // 13b: dconst_0
      // 13c: dcmpl
      // 13d: ifle 157
      // 140: dload 4
      // 142: dload 0
      // 143: dcmpg
      // 144: ifgt 157
      // 147: goto 14e
      // 14a: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14d: athrow
      // 14e: dload 4
      // 150: goto 158
      // 153: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 156: athrow
      // 157: dconst_0
      // 158: dreturn
   }

   public static String m$$AFEZiOxHbmVOesAqo63wMoR24QiMQqUQjAJlpgzUAxUi5W07HGLluPDLrubOf0UfbM0TewcaxUdnvN7Msmv6kbGqI8fBQXRTZ(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-68, 120, 25, 17, 24, -20, 20, -113, 102, -122, 76, 105, -68, -108, 99, -37, -61};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public static boolean m$$hJejIIy30k9dvIqbtuR8qxsPXMM81zRi5PA6PBN1VI2tX7958oQjdWKfKZrxhCLDaQ8jO9PbTsDXXB5GsJgtLl2gKbBCnfwLF(int var0) {
      return a<"ð">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         (a(11320, 3180279336530457752L) ^ var0 >>> 4)
               - (
                  ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 2
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               & var0,
         2444782245159599L
      );
   }

   public static float m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 2596065419545751
      // 009: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 05f
      // 011: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 014: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 017: ldc2_w 5348180906157551
      // 01a: invokedynamic Ì (Ljava/lang/Object;J)F bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 022: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 025: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 028: sipush 25090
      // 02b: ldc2_w 5141521738859061770
      // 02e: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.b (IJ)J
      // 031: ldc2_w 4808426265280225
      // 034: invokedynamic ð (JJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 2971499702901820
      // 03c: invokedynamic ð (FLjava/lang/Object;DJ)[D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 1
      // 042: aload 1
      // 043: bipush 1
      // 044: daload
      // 045: aload 1
      // 046: bipush 0
      // 047: daload
      // 048: ldc2_w 4282920765072347
      // 04b: invokedynamic ð (DDJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 4011921694533485
      // 053: invokedynamic ð (DJ)D bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: getstatic me/mioclient/m$$npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn I
      // 05b: i2d
      // 05c: dsub
      // 05d: d2f
      // 05e: freturn
      // 05f: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 062: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 065: ldc2_w 5348180906157551
      // 068: invokedynamic Ì (Ljava/lang/Object;J)F bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: fstore 1
      // 06e: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 071: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 074: getfield net/minecraft/client/network/ClientPlayerEntity.field_3913 Lnet/minecraft/client/input/Input;
      // 077: getfield net/minecraft/client/input/Input.field_54155 Lnet/minecraft/util/PlayerInput;
      // 07a: astore 2
      // 07b: aload 2
      // 07c: ldc2_w 5502533259320800
      // 07f: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 2
      // 085: ldc2_w 5418787965115970
      // 088: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: if_icmpeq 098
      // 090: bipush 1
      // 091: goto 099
      // 094: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 097: athrow
      // 098: bipush 0
      // 099: istore 3
      // 09a: aload 2
      // 09b: ldc2_w 5418787965115970
      // 09e: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ifeq 134
      // 0a6: fload 1
      // 0a7: sipush 7500
      // 0aa: ldc2_w 7842550219947771369
      // 0ad: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0b0: ldc2_w 3782083523132589
      // 0b3: invokedynamic ð (IJ)I bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: iload 0
      // 0b9: sipush 18416
      // 0bc: ldc2_w 1266623626276233071
      // 0bf: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0c2: isub
      // 0c3: ixor
      // 0c4: sipush 5573
      // 0c7: ldc2_w 897881773091294577
      // 0ca: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0cd: iadd
      // 0ce: sipush 17116
      // 0d1: ldc2_w 6136639709075593844
      // 0d4: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0d7: ishl
      // 0d8: sipush 13960
      // 0db: ldc2_w 2606786244866747957
      // 0de: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0e1: ldc2_w 3782083523132589
      // 0e4: invokedynamic ð (IJ)I bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: iload 0
      // 0ea: sipush 17472
      // 0ed: ldc2_w 8946828365969153267
      // 0f0: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0f3: isub
      // 0f4: ixor
      // 0f5: sipush 12272
      // 0f8: ldc2_w 6629287703314347870
      // 0fb: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 0fe: iadd
      // 0ff: sipush 17116
      // 102: ldc2_w 6136639709075593844
      // 105: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 108: iushr
      // 109: ior
      // 10a: getstatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10d: sipush 19532
      // 110: ldc2_w 7249642395122652405
      // 113: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 116: iadd
      // 117: ixor
      // 118: ldc2_w 4546507207754744
      // 11b: invokedynamic ð (IJ)I bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: sipush 17472
      // 123: ldc2_w 8946828365969153267
      // 126: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (IJ)I
      // 129: isub
      // 12a: ldc2_w 4725400957400671
      // 12d: invokedynamic ð (IJ)F bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: fadd
      // 133: fstore 1
      // 134: aload 2
      // 135: ldc2_w 5076178437481751
      // 138: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ifeq 16f
      // 140: iload 3
      // 141: ifne 16f
      // 144: goto 14b
      // 147: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14a: athrow
      // 14b: fload 1
      // 14c: getstatic me/mioclient/m$$npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn I
      // 14f: aload 2
      // 150: ldc2_w 5418787965115970
      // 153: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ifeq 16a
      // 15b: goto 162
      // 15e: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 161: athrow
      // 162: bipush -1
      // 163: goto 16b
      // 166: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 169: athrow
      // 16a: bipush 1
      // 16b: imul
      // 16c: i2f
      // 16d: fadd
      // 16e: fstore 1
      // 16f: aload 2
      // 170: ldc2_w 2465982627390031
      // 173: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ifeq 1aa
      // 17b: iload 3
      // 17c: ifne 1aa
      // 17f: goto 186
      // 182: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 185: athrow
      // 186: fload 1
      // 187: getstatic me/mioclient/m$$npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn I
      // 18a: aload 2
      // 18b: ldc2_w 5418787965115970
      // 18e: invokedynamic Ì (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ifeq 1a5
      // 196: goto 19d
      // 199: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19c: athrow
      // 19d: bipush -1
      // 19e: goto 1a6
      // 1a1: invokestatic me/mioclient/m$$gYMc6Khfaf6sxpeK0US8NBX7CCuctT2ZE0Y9olbo9HiP36JdwWVmj3ZKZACYLNZsulb4vs7RDnk45fSzWIdVX6MMbS0cSgSBk.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a4: athrow
      // 1a5: bipush 1
      // 1a6: imul
      // 1a7: i2f
      // 1a8: fsub
      // 1a9: fstore 1
      // 1aa: fload 1
      // 1ab: freturn
   }

   public static double m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(boolean var0, int var1) {
      return a<"ð">(var0, m$$ORtGYMqDcHg4LkeoCVy3f8B7yjtDv6yLBSBeipjQ1WKWjSMjzdOyXsZ6tQwN5a4aOPfln2ifNp5caviiVwiQBuC04Qqi82nuv, 2943420685813320L);
   }

   public static double m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA(int var0) {
      double var1 = 0.0;
      if (a<"Ì">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         StatusEffects.field_5913,
         3230828896905173L
      )) {
         int var3 = a<"Ì">(
            a<"Ì">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
               StatusEffects.field_5913,
               4589214188471888L
            ),
            4337757057803758L
         );
         var1 += (var3 + 1) * a<"ð">(b(8401, 6332574615777435858L), 4808426265280225L);
      }

      return var1;
   }
}
