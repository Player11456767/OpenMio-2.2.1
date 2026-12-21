package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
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
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.command.CommandSource;
import net.minecraft.command.CommandSource.RelativePosition;
import net.minecraft.command.argument.CoordinateArgument;
import net.minecraft.command.argument.Vec3ArgumentType;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$Ktu8r6XVKuu1kvzwbvlYQTCms7n0YDHROvXbvnWyiig6Prsv5H9pshJcz5tAzcCPbFcJm2sllbAuv8SWs55ONCfPu0NEhKgiN implements ArgumentType {
   public static final Collection m$$3VG3KISYTsMktbT7hhAxpEvQralZ8HIcrcBqDM8TeoYbsxlkJmmnij29aSoazLZwU7Rnasyd8pjLDJmLpIPjpHak8rBguXNVI;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] c = new Object[55];
   public static final String[] d = new String[55];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var12 = new String[6];
      int var16 = 0;
      String var15;
      int var17 = (var15 = (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"ZRANPkcLXxhUqctrA3dR",399741014>())
         .length();
      char var14 = 5;
      int var21 = -1;

      label70:
      while (true) {
         byte var10000 = 60;
         String var10001 = var15.substring(++var21, var21 + var14);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var46 = var10001.toCharArray();
               int var10004 = var46.length;
               int var18 = 0;
               byte var49 = var10000;
               var39 = var46;
               int var29 = var10004;
               byte var56;
               char[] var62;
               int var10006;
               if (var10004 <= 1) {
                  var62 = var46;
                  var56 = var10000;
                  var10006 = var18;
               } else {
                  var49 = var10000;
                  var29 = var10004;
                  if (var10004 <= var18) {
                     break label65;
                  }

                  var62 = var46;
                  var56 = var10000;
                  var10006 = var18;
               }

               while (true) {
                  var62[var10006] = (char)(var62[var10006] ^ var56 ^ switch (var18 % 7) {
                     case 0 -> 21;
                     case 1 -> 38;
                     case 2 -> 38;
                     case 3 -> 115;
                     case 4 -> 68;
                     case 5 -> 19;
                     default -> 84;
                  });
                  var18++;
                  if (var49 == 0) {
                     var10006 = var49;
                     var62 = var39;
                     var56 = var49;
                  } else {
                     if (var29 <= var18) {
                        break;
                     }

                     var62 = var39;
                     var56 = var49;
                     var10006 = var18;
                  }
               }
            }

            String var51 = new String(var39).intern();
            switch (var10002) {
               case 0:
                  var12[var16++] = var51;
                  if ((var21 += var14) >= var17) {
                     long var4 = 5949060200155715405L;
                     long[] var10 = new long[40];
                     int var7 = 0;
                     String var8;
                     int var9 = (var8 = (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"HFTGkdOOGXVnO0udFoBN",1693134743>())
                        .length();
                     byte var6 = 0;

                     label44:
                     while (true) {
                        byte var31 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var31, var6)
                           .getBytes(
                              (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"zRhX3iTuLIjz9ytwRK5U",462189727>()
                           );
                        long[] var23 = var10;
                        int var32 = var7++;
                        long var43 = (var11[0] & 255L) << 56
                           | (var11[1] & 255L) << 48
                           | (var11[2] & 255L) << 40
                           | (var11[3] & 255L) << 32
                           | (var11[4] & 255L) << 24
                           | (var11[5] & 255L) << 16
                           | (var11[6] & 255L) << 8
                           | var11[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var61 = var43 ^ var4;
                           switch (var52) {
                              case 0:
                                 var23[var32] = var61;
                                 if (var6 >= var9) {
                                    a = var10;
                                    b = new Integer[40];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                       27561, 4485503466030676048L
                                    );
                                    long var2 = 175293756077881462L;
                                    long var45 = 1237574846964567374L ^ var2;
                                    byte var34 = -1;
                                    long var0 = var45;
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"N">(
                                       var0, 3248884700268745L
                                    );
                                    String[] var24 = new String[(
                                          (
                                                   a(860, 3044776335931134108L)
                                                      ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         << 1
                                                )
                                                >>> 3
                                             | (
                                                   a(4795, 445946306054799737L)
                                                      ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         << 1
                                                )
                                                << a(7966, 3300040290194312419L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> 1];
                                    var24[0] = var12[1];
                                    var24[1] = var12[0];
                                    var24[(
                                          (
                                                      (
                                                            a(32038, 7725677506008362713L) >>> a(3498, 4292036879289474672L)
                                                               | a(99, 6464601606720082850L) << a(30215, 7233705230250649052L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << 3
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(28356, 2814557679472196887L)
                                                   )
                                                >>> a(25832, 4836278111500777254L)
                                             | (
                                                      (
                                                            a(99, 6464601606720082850L) >>> a(7977, 1969044931801795813L)
                                                               | a(99, 6464601606720082850L) << a(1141, 1888720979395336096L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << 3
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(31027, 2095430678233721573L)
                                                   )
                                                << a(21476, 9033783241216819233L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> a(2682, 7414283307580840358L)] = var12[2];
                                    var24[a(26251, 7191805752981304648L)
                                          - (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                & a(31027, 2095430678233721573L)
                                          )
                                          + (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   >>> a(23548, 5162992770547550241L)
                                                & a(31027, 2095430678233721573L)
                                          )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁] = var12[3];
                                    var24[(
                                             a(13602, 154522290417034997L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          )
                                          >>> (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                & a(30410, 7954727102653211958L)
                                          )
                                       | (
                                             a(19252, 7774639943951456510L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          )
                                          << a(24264, 731121215033740566L)
                                             - (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   & a(15780, 5668791374999776873L)
                                             )] = var12[5];
                                    var24[(
                                          a(22320, 7087979315946292456L) >>> (a(14210, 3565150321102120057L) & a(7977, 1969044931801795813L))
                                             | a(1554, 8898211908324480474L)
                                                << a(9027, 3416226300906467474L) - (a(3716, 8171582173471071614L) & a(7977, 1969044931801795813L))
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁] = var12[4];
                                    m$$3VG3KISYTsMktbT7hhAxpEvQralZ8HIcrcBqDM8TeoYbsxlkJmmnij29aSoazLZwU7Rnasyd8pjLDJmLpIPjpHak8rBguXNVI = a<"N">(
                                       var24, 3081357174793265L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var23[var32] = var61;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var9 = (var8 = (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"4kh3yVxTxIS4w9a6OFvS",1493026004>())
                                    .length();
                                 var6 = 0;
                           }

                           byte var33 = var6;
                           var6 += 8;
                           var11 = var8.substring(var33, var6)
                              .getBytes(
                                 (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"rsyjWsnXppD2zEIMACrO",525463233>()
                              );
                           var23 = var10;
                           var32 = var7++;
                           var43 = (var11[0] & 255L) << 56
                              | (var11[1] & 255L) << 48
                              | (var11[2] & 255L) << 40
                              | (var11[3] & 255L) << 32
                              | (var11[4] & 255L) << 24
                              | (var11[5] & 255L) << 16
                              | (var11[6] & 255L) << 8
                              | var11[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var21);
                  break;
               default:
                  var12[var16++] = var51;
                  if ((var21 += var14) < var17) {
                     var14 = var15.charAt(var21);
                     continue label70;
                  }

                  var17 = (var15 = (String).m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q<"IqMjt8PJv5kDWoWLpqDp",1970097982>())
                     .length();
                  var14 = 11;
                  var21 = -1;
            }

            var10000 = 117;
            var10001 = var15.substring(++var21, var21 + var14);
            var10002 = 0;
         }
      }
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
               var10 = b(1332816572140933L);
            }
         }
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
               var21 = b(1332816572140933L);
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
               var21 = b(1332816572140933L);
            }
         }
      }
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
            "me/mioclient/m$$Ktu8r6XVKuu1kvzwbvlYQTCms7n0YDHROvXbvnWyiig6Prsv5H9pshJcz5tAzcCPbFcJm2sllbAuv8SWs55ONCfPu0NEhKgiN"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'G' && var6 != 232 && var6 != 248 && var6 != 214) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'd') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'N') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'G') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 232) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 248) {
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21464;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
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
               case 0 -> 45;
               case 1 -> 43;
               case 2 -> 33;
               case 3 -> 12;
               case 4 -> 20;
               case 5 -> 54;
               case 6 -> 41;
               case 7 -> 52;
               case 8 -> 2;
               case 9 -> 36;
               case 10 -> 31;
               case 11 -> 34;
               case 12 -> 13;
               case 13 -> 5;
               case 14 -> 22;
               case 15 -> 44;
               case 16 -> 18;
               case 17 -> 4;
               case 18 -> 60;
               case 19 -> 58;
               case 20 -> 29;
               case 21 -> 59;
               case 22 -> 35;
               case 23 -> 47;
               case 24 -> 62;
               case 25 -> 30;
               case 26 -> 38;
               case 27 -> 16;
               case 28 -> 15;
               case 29 -> 55;
               case 30 -> 57;
               case 31 -> 24;
               case 32 -> 53;
               case 33 -> 23;
               case 34 -> 39;
               case 35 -> 21;
               case 36 -> 27;
               case 37 -> 7;
               case 38 -> 11;
               case 39 -> 6;
               case 40 -> 56;
               case 41 -> 50;
               case 42 -> 63;
               case 43 -> 14;
               case 44 -> 17;
               case 45 -> 3;
               case 46 -> 46;
               case 47 -> 25;
               case 48 -> 61;
               case 49 -> 51;
               case 50 -> 32;
               case 51 -> 42;
               case 52 -> 26;
               case 53 -> 40;
               case 54 -> 1;
               case 55 -> 10;
               case 56 -> 37;
               case 57 -> 9;
               case 58 -> 28;
               case 59 -> 49;
               case 60 -> 8;
               case 61 -> 19;
               case 62 -> 48;
               default -> 0;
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
      c[0] = "O%\u0006\u00001\u0018Q-\u001cO^\u001fW%\t\u0012";
      c[1] = "\u0012~a\u0019+\u0012g^j\u0016:]\u0006Pa\u001d>\u0007r";
      c[2] = "3v^k~\u000e-~D$\u001c\u0012*c";
      c[3] = "\u0019;^_\u0012d\u00172\u0019W\u0015\u007fZ3T\u0016\u001aZ!,\u001ez\u001cZ@\u000eE_.e\u001c6)U\fy1,5h2}<g4~\u0012\\D\f\u0002g\u00128\u0002\u0015FH\u001d]G\u0014 \u00009n@\r@h3M\u001b\tCw\u0010G!\u0017\u0014U:J&+\u0000\u0004,c\u001d\u0010\u0001A)D\u0015l\u0012F\u0016_\u0011f\bCOz\u001cj\u0001z\u0016";
      c[4] = long.class;
      d[4] = "java/lang/Long";
      c[5] = int.class;
      d[5] = "java/lang/Integer";
      c[6] = ":\u001da,]\u00124\u0014&$Z\ty\u0015ke\u007f\t\"@=wl+\u001c\r:p_\u000b-\u000f-7X$\u0006,\f,GJ9H\u0016\u0005|/\u0018\u000e\u0017#B\u0013\u0000\u0001&(SK\u0007\n<7\u00015n\b<)~\u001e-M;\u0000N\u001e\u0014(-\u0007W7:J<-X\u001f\u0016\r9yg*$Mz\u000ez>1(:qz8?3((z";
      c[7] = "#M\u0000\u00101\u0003*C\u0003Yr\u000e2K\n_8\u0005%PCm(\u001e)L\nl9\r$G\u001f";
      c[8] = ")5[Z\u00154)5L\u0006\u0019;3~L\u0018\u0019.4\u000f\u001d@K";
      c[9] = "4Z\u0011M~5=T\u0012\u0004=8%\\\u001b\u0002w32GR\u0010f=0P\u000f\u0017z59\u001b/\u0016t=2F\b\n|4$";
      c[10] = "\u0011\fT1S2\u000f\u0004N~\u001e(\u0015\u000eW\"\u000f\"\u0015\u0019\f\u0013\u0012*\u000b\u0001G$\u001c%\u0017\bd%\t2\t\b";
      c[11] = "\u0007X/~e\u001e\fW>1\u0018\u0006\u001fP7x";
      c[12] = boolean.class;
      d[12] = "java/lang/Boolean";
      c[13] = "R~C#,\u000eR~T\u007f \u0001H5Ta \u0014OD\u0005<vU";
      c[14] = "%w\u0005?jw;\u007f\u001fp\u0007m#z\u0016=0k x";
      c[15] = "l\n\"G'\u0004e\u0004!\u000ed\t}\f(\b.\u0002j\u0017a\u001a?\fh\u0000<\u001d#\u0004aK\u001c\u001c-\fj\u0016;\u0000%\u0005|':\u0000&\u000fj\u0017";
      c[16] = "mp\u0001\u001eRrsx\u001bQ\u001arir\u0003\u0016\u0013i)A\u0005\u001a\u0018ndp\u0003\u001a";
      c[17] = "\u00148Rz=\u0005\n0H5P\u001f\u00125Axg\u0019\u00117W";
      c[18] = "\u0007\u000eO],\u0000\f\u0001^\u0012M\u000e\u0007\nZH";
      c[19] = "\\\u001feSkYB\u0017\u007f\u001c\u0016IB";
      c[20] = char.class;
      d[20] = "java/lang/Character";
      c[21] = "\u0003{q~Ol\u0003{f\"Cc\u00190f<Cv\u001eA7a\u00155";
      c[22] = "^\u001f8a\u0014@^\u001f/=\u0018ODT/#\u0018ZC%~~N\u0019\u0014\u0019 .\nZoH}xH";
      c[23] = "T9w9Z\u0007]7tp\u0019\nE?}vS\u0001R$4tX\u0006C3bc\u0019+X;wvY\ft9tcR\u0010C";
      c[24] = "+u\u0012\u001fE5+u\u0005CI:1>\u0005]I/6OT\u0003\u001fd";
      c[25] = void.class;
      d[25] = "java/lang/Void";
      c[26] = "VXh3>}VX\u007fo2rL\u0013\u007fq2gKb/,c";
      c[27] = "A\u001fgt\u0017*A\u001fp(\u001b%[Tp6\u001b0\\%$nL";
      c[28] = "GuRBBSN{Q\u000b\u0001^VsX\rKUAh\u0011\tW_AjK\u0005@RW4l\u0005BLH\u007f|\u0003BQEt[)W_AjK\u0005@RpcO\t";
      c[29] = "\r \u000by\u000fq\u0004.\b0L|\u001c&\u00016\u0006w\u000b=H\u001e\u000fs\u001b;\u00075\u000e{=;\u0014>\fy<*\u00073\u0007l";
      c[30] = "Y5[#CtP;Xj\u0000yH3QlJr_(\u0018hVx_*BdAuItubCv[4R^WuN;NHVx_*BdAu";
      c[31] = double.class;
      d[31] = "java/lang/Double";
      c[32] = "5Q\u0011\u0017P^sJ\u001a\u00123SnO\u001c\b3\u0000z\u000f\u001e\u0019QOjT\u000by";
      c[33] = "WRnxQ/SRo)./UI7\u007fB\u001d\t\nl).w\u0004Oj`UwIMf\u0018A-\u0001U(}E-\u0000\u0004W";
      c[34] = "\"bNp1e\"/L|Ie|?LM)gabR6yqe>4";
      c[35] = "h\\RG\u001c]`LP[zL#{\f^\u0006\\X\u0006\u000fXG\u00165MV\u001b\u0000-";
      c[36] = "\u0006\u001f!NhpO\u001b6\u001b\u0001qZ\n:\u0019mC\u000eIeA;\u0014\u0006\ba\u000fn/]JfA\u0001";
      c[37] = "\u000fN~8?D\u000f\u0003|4GT[\u0014^h.S2Bb{z\u0004_\t;8=?";
      c[38] = "Ewi>\u001ecGdq?~ \u0010gt7~eEg2\"\u0005e\be>Z@c\u0010pf:Nd\u0000'\u000f";
      c[39] = "1\u0000M\u0001m\u0006=[L\u0017\r\u0000=ES\ba2i\u0004\u000eV\r\u0004iG]\u000fn\b2FKo";
      c[40] = "#4DN)\u0019\u007f0OWD\r/6\u0014P(?{{I\fth|q\u001dZ-\brv\r\rD";
      c[41] = "Gq\b?acG<\n3\u0019`\u0017 \u0011\u0002tzBt\u0003s|{F3r";
      c[42] = "*a \u0017#\u001f4<\"\u001d\u001e\u00052h\"\u0006s1)y+1y\b4h;\u0006\u001e\r.a1\u001d`\u0011vc+z}\u001368-DnU.;K";
      c[43] = "*w\u0001!'K (\u0010A!Z\u000bt\u0005=H\u0018vt\u0013=q^~pOAqF sN{1\u001d?d~";
      c[44] = "^&FW\u0017?^kD[o?\u000efw\u0017\u0015?\u0004`<VT*XbR\u0011\u0017|\u001a\u001a\\\u0013\u0011x\u0005a\f\u0005\u0015$c";
      c[45] = "TNuN\u0014AWMn[)\u0010S\u000bVHL\u0016_\u0011mCF\u007f\u000e\u001d7DO\u000f\u0006\r5X)";
      c[46] = "\u0001'\u001f'\u0013FG5]:bt\n.\u00149ZXy>eu(\u001b|8V4\u0004\u0017X4n\u0006$CA\u0011dr\u0018mB#A\f\u0005t{gAq\u0001\u0015Q\u0002\u001fr_n@0X\b&F\u00044I*;x[?{\nSMz4ct\u0010S\u000b4o30i}3n+3ag\r\u001d/\u0006mi\"h:\u0018\u0012YdvHY\u0010\u00052\u0015)^\u001a\u0000?$tYD\u0000'J3\u001a\u0012B_";
      c[47] = "-\u0013p\bKEd\u0017g]\"Dq\u0006k_Nv-@5\u0000\"\u0011vAj^R\u0019fCv8\u0013_'\u000bd\u0003H\u001d E\u000bR\u001bXwG5Q\u0018Cbza]\u001b_cBeGSJ\u001cDz\u0000\\A~\u000bj[I!";
      c[48] = "?,\"j\u0001-j,,h`*5#=7\r-3#R?\\?&%;*\u0011o8E>?]j2&#9\u00180T";
      c[49] = "pX\u0016!3ttX\u0017pLtrCO& F.\u0000\u0013yLt!\u0005Vqq~t\u0001^A)/%F\u001f|#z!N/";
      c[50] = "/z\u0011*\u0013m'j\u00136uv\u007fyP\u0002\t\u001d#+Dp\rsdh\u00122up}(\u0013:\u0004x|,TK";
      c[51] = ")qqHf+)<sD\u001e?y1@\bd+s7\u000bI%>/5e\u000efhmM";
      c[52] = "*\n1\bC<y\u001c=\u0003%d*\u0012=_IVvTf\b%o?\u00162XF<(\u0012>8Od~\u0010\"\u0000K~6\u0005]";
      c[53] = "\u000bI\\{aY\u000fI]*\u001eY\tR\u0005|rkU\u0011Y \u001e\u0001XTXce\u0001\u0015VT\u001b.Z\u001a\u0013^ve\u0003YTety\u0005\u0004Q\u0000py\u0004U.";
      c[54] = "i3/\u0019Y\u0004ix.\u001b'\u000ek~\u001aFZ\u001bmoAM\u001b\u000ftb(XV_j\u0002";
   }

   public Vec3d parse(StringReader var1) {
      int var2 = a<"d">(var1, 3642840154460000L);
      CoordinateArgument var3 = a<"N">(var1, 2361165580841472L);

      label40: {
         try {
            if (!a<"d">(var1, 2654567410397127L)
               || a<"d">(var1, 2912256323705395L)
                  != (
                     (
                           (
                                       (
                                             a(13202, 6878511518666317908L) >>> a(6284, 3195740964909501269L)
                                                | a(26616, 2516916844497089580L) << a(19228, 2386823919064717540L)
                                          )
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & a(31027, 2095430678233721573L)
                                    )
                                 << a(7977, 1969044931801795813L)
                              | (
                                       (
                                             a(26616, 2516916844497089580L) >>> a(1985, 3630904086735836170L)
                                                | a(26616, 2516916844497089580L) << a(7231, 2005683826759028728L)
                                          )
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & a(31027, 2095430678233721573L)
                                    )
                                 >>> a(1141, 1888720979395336096L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           << a(11850, 945206374175571354L)
                  )) {
               break label40;
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }

         a<"d">(var1, 2403497462674493L);
         CoordinateArgument var4 = a<"N">(var1, false, 3752899827181807L);

         label27: {
            try {
               if (a<"d">(var1, 2654567410397127L)
                  && a<"d">(var1, 2912256323705395L)
                     == (
                        (
                                 a(19078, 5957903287931050306L) >>> a(21010, 4098298664259158491L) & a(31027, 2095430678233721573L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> a(21010, 4098298664259158491L)
                                       & a(31027, 2095430678233721573L)
                              )
                              << a(21010, 4098298664259158491L)
                           | (a(17865, 5263850073668589078L) & a(31027, 2095430678233721573L))
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & a(31027, 2095430678233721573L)
                                 )
                              & a(31027, 2095430678233721573L)
                     )) {
                  break label27;
               }
            } catch (InvalidIdentifierException var7) {
               throw a(var7);
            }

            a<"d">(var1, var2, 3136337238656496L);
            throw a<"d">(Vec3ArgumentType.field_10755, var1, 3020855553040916L);
         }

         a<"d">(var1, 2403497462674493L);
         Vec3d var5 = a<"d">(a<"N">(2783883649291538L).field_1724, 2884804527455244L);
         CoordinateArgument var6 = a<"N">(var1, 2361165580841472L);
         return new Vec3d(
            a<"d">(var3, var5.field_1352, 3476473924760508L),
            a<"d">(var4, var5.field_1351, 3476473924760508L),
            a<"d">(var6, var5.field_1350, 3476473924760508L)
         );
      }

      a<"d">(var1, var2, 3136337238656496L);
      throw a<"d">(Vec3ArgumentType.field_10755, var1, 3020855553040916L);
   }

   public static String m$$YiHkdYA5Nx4Bbga3TKsNtG1oCiRj0zDhgrhvl61pm53c8snhBlASQQzX8jRlPmDi22y8ml8kcGnfu6SyKM7LlPyju2MVAyp0q(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-118, -70, -23, -48, 86, -67, 93, 24, 54};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public Collection getExamples() {
      return m$$3VG3KISYTsMktbT7hhAxpEvQralZ8HIcrcBqDM8TeoYbsxlkJmmnij29aSoazLZwU7Rnasyd8pjLDJmLpIPjpHak8rBguXNVI;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      try {
         if (!(a<"d">(var1, 3846557964842792L) instanceof CommandSource)) {
            return a<"N">(2270204813993930L);
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      String var3 = a<"d">(var2, 3209069981786005L);

      label38: {
         try {
            if (!a<"d">(var3, 2510621785622337L)
               && a<"d">(var3, 0, 3572599270737702L)
                  == (
                     (
                           (
                                    a(22259, 4141060769419625788L)
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << 1
                                 )
                                 >>> 3
                              | (
                                    a(26509, 4540415295270040671L)
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << 1
                                 )
                                 << a(18741, 6669654873398188747L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 1
                  )) {
               break label38;
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }

         Collection var4 = a<"d">((CommandSource)a<"d">(var1, 3846557964842792L), 2563247209699653L);
         return a<"N">(var3, var4, var2, a<"N">(this::parse, 3680201467830429L), 3334471689196970L);
      }

      Set var7 = a<"N">(RelativePosition.field_9834, 3434108428106470L);
      return a<"N">(var3, var7, var2, a<"N">(this::parse, 3680201467830429L), 3334471689196970L);
   }
}
