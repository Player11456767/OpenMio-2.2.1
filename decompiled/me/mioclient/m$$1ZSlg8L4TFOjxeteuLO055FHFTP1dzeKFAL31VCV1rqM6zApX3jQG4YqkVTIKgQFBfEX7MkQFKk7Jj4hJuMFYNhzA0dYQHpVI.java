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
import me.mioclient.m..IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.item.Item;
import net.minecraft.util.InvalidIdentifierException;

public class m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI
   implements Runnable,
   RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public final IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI m$$HPQeYKO0JOQjQbgG0NZiRWYXmZbrVMjMF1TULIoklwlxVLM2Y5YK871mtoCtsc1Ltzumh0DPCzXtmpi7tuDD8aSVKTymrmDSP;
   public final long m$$5ba8jkqppTYXt6RKPZpaEkU0jJzeAuOPkTV2ixFvUknCEZgyeyXbU8zb7sAq5ajs5lLkvCphDUnOwlcazu3Sqma4LiFhZ3SX3;
   public final Item m$$mq6yRZeKZ7c8IELqkrkiHWMZzCFxYVhn4CcWXcqpFt0TZV0cq9Co2TW5xiWjx0a9nX1sTP5oTDIbHAHGdiBel35gG99mKXO45;
   public final int m$$ZVtXe3nKfhgLOqGYqVdVosgTQzmLd53dorSoUsmvQEoJWESx2tyc9JDokEFixCPYF49dWYRVm26j5jiV75FuCsG1FiAKgIWTl;
   public final int m$$hI4aE8iZk1rTmE8bkhYbrHxtoJdpMbv1J23vyFJdcZaUBZxI3OV76ApDjvQsC96JGp5IV5DdX8uAeUoCKN6NFjsorrekQNKKI;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[21];
   public static final String[] h = new String[21];

   public m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI(
      IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI var1, Item var2, int var3, int var4
   ) {
      this.m$$mq6yRZeKZ7c8IELqkrkiHWMZzCFxYVhn4CcWXcqpFt0TZV0cq9Co2TW5xiWjx0a9nX1sTP5oTDIbHAHGdiBel35gG99mKXO45 = var2;
      this.m$$ZVtXe3nKfhgLOqGYqVdVosgTQzmLd53dorSoUsmvQEoJWESx2tyc9JDokEFixCPYF49dWYRVm26j5jiV75FuCsG1FiAKgIWTl = var3;
      this.m$$hI4aE8iZk1rTmE8bkhYbrHxtoJdpMbv1J23vyFJdcZaUBZxI3OV76ApDjvQsC96JGp5IV5DdX8uAeUoCKN6NFjsorrekQNKKI = var4;
      this.m$$5ba8jkqppTYXt6RKPZpaEkU0jJzeAuOPkTV2ixFvUknCEZgyeyXbU8zb7sAq5ajs5lLkvCphDUnOwlcazu3Sqma4LiFhZ3SX3 = a<"ð">(1445515686976013L);
      this.m$$HPQeYKO0JOQjQbgG0NZiRWYXmZbrVMjMF1TULIoklwlxVLM2Y5YK871mtoCtsc1Ltzumh0DPCzXtmpi7tuDD8aSVKTymrmDSP = var1;
   }

   static {
      a();
      long var8 = 4333468239532403823L;
      long[] var14 = new long[21];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"WM62UbG9IQuVTa5dJzRd",1865462296>())
         .length();
      byte var10 = 0;

      label29:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"pJLMaYvZFt8EPBW0nImd",905226770>()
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
            long var24 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var24;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[21];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        9200, 722510184308197177L
                     );
                     long var0 = 1396680335459848345L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"GPdB6ryg7w33jZENdbgt",1430875191>())
                        .length();
                     byte var2 = 0;

                     do {
                        int var19 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var19, var2)
                           .getBytes(
                              (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"owvLnjRSpbb33YMeYIdK",560878654>()
                           );
                        var19 = var3++;
                        var24 = (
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
                        var10003 = -1;
                        var6[var19] = var24;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[3];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ð">(
                        b(1986, 9088417837804188437L), 1097266719165503L
                     );
                     return;
                  }
                  break;
               default:
                  var10000[var10001] = var24;
                  if (var10 < var13) {
                     continue label29;
                  }

                  var13 = (var12 = (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"AAIAKGgZqKh8OtmKTdCN",1893701070>())
                     .length();
                  var10 = 0;
            }

            byte var18 = var10;
            var10 += 8;
            var15 = var12.substring(var18, var10)
               .getBytes(
                  (String).m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX<"vnRpKwTxFIi9GAXHh41r",153336688>()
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

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$HPQeYKO0JOQjQbgG0NZiRWYXmZbrVMjMF1TULIoklwlxVLM2Y5YK871mtoCtsc1Ltzumh0DPCzXtmpi7tuDD8aSVKTymrmDSP Lme/mioclient/m$$IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI;
      // 004: sipush 21139
      // 007: ldc2_w 6454885106639091264
      // 00a: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 00d: sipush 18962
      // 010: ldc2_w 3045710608502861521
      // 013: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 016: iushr
      // 017: sipush 27906
      // 01a: ldc2_w 2857639714589968851
      // 01d: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 020: sipush 13320
      // 023: ldc2_w 2674496530668114117
      // 026: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 029: ishl
      // 02a: ior
      // 02b: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02e: bipush 3
      // 02f: ishl
      // 030: ixor
      // 031: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 034: sipush 6718
      // 037: ldc2_w 3741380704631389947
      // 03a: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 03d: iand
      // 03e: isub
      // 03f: sipush 26824
      // 042: ldc2_w 870687161187044376
      // 045: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 048: iushr
      // 049: sipush 27906
      // 04c: ldc2_w 2857639714589968851
      // 04f: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 052: sipush 5696
      // 055: ldc2_w 4929887467096273548
      // 058: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 05b: iushr
      // 05c: sipush 27906
      // 05f: ldc2_w 2857639714589968851
      // 062: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 065: sipush 30431
      // 068: ldc2_w 4228689552114291229
      // 06b: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 06e: ishl
      // 06f: ior
      // 070: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 073: bipush 3
      // 074: ishl
      // 075: ixor
      // 076: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 079: sipush 17527
      // 07c: ldc2_w 5024453887461433527
      // 07f: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 082: iand
      // 083: isub
      // 084: sipush 26261
      // 087: ldc2_w 6936119724301353567
      // 08a: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 08d: ishl
      // 08e: ior
      // 08f: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 092: sipush 21395
      // 095: ldc2_w 8810656676200101714
      // 098: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 09b: iushr
      // 09c: ixor
      // 09d: ldc2_w 994453051183039
      // 0a0: invokedynamic º (Ljava/lang/Object;IJ)Lme/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI; bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifnull 1a8
      // 0a8: aload 0
      // 0a9: getfield me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$HPQeYKO0JOQjQbgG0NZiRWYXmZbrVMjMF1TULIoklwlxVLM2Y5YK871mtoCtsc1Ltzumh0DPCzXtmpi7tuDD8aSVKTymrmDSP Lme/mioclient/m$$IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI;
      // 0ac: sipush 29014
      // 0af: ldc2_w 9156471183854310808
      // 0b2: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0b5: sipush 27306
      // 0b8: ldc2_w 2370688203896655457
      // 0bb: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0be: iushr
      // 0bf: sipush 22712
      // 0c2: ldc2_w 1626268225312963710
      // 0c5: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0c8: iand
      // 0c9: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cc: sipush 10479
      // 0cf: ldc2_w 7491917827586280509
      // 0d2: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0d5: iand
      // 0d6: ixor
      // 0d7: sipush 14368
      // 0da: ldc2_w 6316760341209603319
      // 0dd: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0e0: ishl
      // 0e1: sipush 25033
      // 0e4: ldc2_w 1665103503386903809
      // 0e7: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0ea: sipush 4019
      // 0ed: ldc2_w 3939457238940412796
      // 0f0: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0f3: iushr
      // 0f4: sipush 10479
      // 0f7: ldc2_w 7491917827586280509
      // 0fa: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 0fd: iand
      // 0fe: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 101: sipush 23374
      // 104: ldc2_w 5962716541141008266
      // 107: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 10a: iushr
      // 10b: sipush 10479
      // 10e: ldc2_w 7491917827586280509
      // 111: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 114: iand
      // 115: ixor
      // 116: sipush 8491
      // 119: ldc2_w 5059493597208495596
      // 11c: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 11f: ishl
      // 120: ior
      // 121: sipush 25033
      // 124: ldc2_w 1665103503386903809
      // 127: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 12a: sipush 23374
      // 12d: ldc2_w 5962716541141008266
      // 130: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 133: iushr
      // 134: sipush 10479
      // 137: ldc2_w 7491917827586280509
      // 13a: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 13d: iand
      // 13e: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 141: sipush 8491
      // 144: ldc2_w 5059493597208495596
      // 147: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 14a: iushr
      // 14b: sipush 10479
      // 14e: ldc2_w 7491917827586280509
      // 151: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 154: iand
      // 155: ixor
      // 156: sipush 23374
      // 159: ldc2_w 5962716541141008266
      // 15c: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 15f: ishl
      // 160: ior
      // 161: sipush 25033
      // 164: ldc2_w 1665103503386903809
      // 167: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 16a: sipush 10479
      // 16d: ldc2_w 7491917827586280509
      // 170: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 173: iand
      // 174: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 177: sipush 14368
      // 17a: ldc2_w 6316760341209603319
      // 17d: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 180: iushr
      // 181: sipush 10479
      // 184: ldc2_w 7491917827586280509
      // 187: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 18a: iand
      // 18b: ixor
      // 18c: ior
      // 18d: ldc2_w 994453051183039
      // 190: invokedynamic º (Ljava/lang/Object;IJ)Lme/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI; bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 0
      // 196: invokevirtual me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.equals (Ljava/lang/Object;)Z
      // 199: ifne 1a8
      // 19c: goto 1a3
      // 19f: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a2: athrow
      // 1a3: return
      // 1a4: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a7: athrow
      // 1a8: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1ab: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1ae: ldc2_w 1329030455453614
      // 1b1: invokedynamic º (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: aload 0
      // 1b7: getfield me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$hI4aE8iZk1rTmE8bkhYbrHxtoJdpMbv1J23vyFJdcZaUBZxI3OV76ApDjvQsC96JGp5IV5DdX8uAeUoCKN6NFjsorrekQNKKI I
      // 1ba: ldc2_w 1245522421812638
      // 1bd: invokedynamic º (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 0
      // 1c3: getfield me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$mq6yRZeKZ7c8IELqkrkiHWMZzCFxYVhn4CcWXcqpFt0TZV0cq9Co2TW5xiWjx0a9nX1sTP5oTDIbHAHGdiBel35gG99mKXO45 Lnet/minecraft/item/Item;
      // 1c6: ldc2_w 1164332120610172
      // 1c9: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ifeq 1d6
      // 1d1: return
      // 1d2: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d5: athrow
      // 1d6: aload 0
      // 1d7: getfield me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.m$$ZVtXe3nKfhgLOqGYqVdVosgTQzmLd53dorSoUsmvQEoJWESx2tyc9JDokEFixCPYF49dWYRVm26j5jiV75FuCsG1FiAKgIWTl I
      // 1da: sipush 27809
      // 1dd: ldc2_w 170310654419769463
      // 1e0: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.b (IJ)J
      // 1e3: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e6: sipush 17527
      // 1e9: ldc2_w 5024453887461433527
      // 1ec: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 1ef: iand
      // 1f0: i2l
      // 1f1: lsub
      // 1f2: l2i
      // 1f3: sipush 17527
      // 1f6: ldc2_w 5024453887461433527
      // 1f9: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 1fc: iand
      // 1fd: sipush 8491
      // 200: ldc2_w 5059493597208495596
      // 203: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 206: ishl
      // 207: getstatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20a: sipush 8491
      // 20d: ldc2_w 5059493597208495596
      // 210: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 213: iushr
      // 214: sipush 17527
      // 217: ldc2_w 5024453887461433527
      // 21a: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 21d: iand
      // 21e: i2l
      // 21f: sipush 4126
      // 222: ldc2_w 3919585017801270475
      // 225: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.b (IJ)J
      // 228: lsub
      // 229: l2i
      // 22a: sipush 17527
      // 22d: ldc2_w 5024453887461433527
      // 230: invokestatic me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (IJ)I
      // 233: iand
      // 234: ior
      // 235: ldc2_w 1344621993765886
      // 238: invokedynamic ð (IIJ)V bsm=me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: return
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI var2) {
         try {
            if (var2.m$$5ba8jkqppTYXt6RKPZpaEkU0jJzeAuOPkTV2ixFvUknCEZgyeyXbU8zb7sAq5ajs5lLkvCphDUnOwlcazu3Sqma4LiFhZ3SX3
               == this.m$$5ba8jkqppTYXt6RKPZpaEkU0jJzeAuOPkTV2ixFvUknCEZgyeyXbU8zb7sAq5ajs5lLkvCphDUnOwlcazu3Sqma4LiFhZ3SX3) {
               return true;
            }
         } catch (InvalidIdentifierException var3) {
            throw a(var3);
         }

         return false;
      } else {
         return false;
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
      int var3 = (var0 ^ (int)var1 ^ 29911) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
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
               var10 = b(964746076117328L);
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
               var21 = b(964746076117328L);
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
               var21 = b(964746076117328L);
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'H' && var6 != 163 && var6 != 241 && var6 != 249) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 186) {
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
            if (var6 == 'H') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 163) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 241) {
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
            "me/mioclient/m$$1ZSlg8L4TFOjxeteuLO055FHFTP1dzeKFAL31VCV1rqM6zApX3jQG4YqkVTIKgQFBfEX7MkQFKk7Jj4hJuMFYNhzA0dYQHpVI"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25795;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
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
               case 0 -> 51;
               case 1 -> 60;
               case 2 -> 47;
               case 3 -> 24;
               case 4 -> 52;
               case 5 -> 45;
               case 6 -> 2;
               case 7 -> 17;
               case 8 -> 59;
               case 9 -> 43;
               case 10 -> 30;
               case 11 -> 63;
               case 12 -> 57;
               case 13 -> 42;
               case 14 -> 54;
               case 15 -> 1;
               case 16 -> 15;
               case 17 -> 61;
               case 18 -> 36;
               case 19 -> 46;
               case 20 -> 55;
               case 21 -> 53;
               case 22 -> 40;
               case 23 -> 48;
               case 24 -> 34;
               case 25 -> 28;
               case 26 -> 44;
               case 27 -> 58;
               case 28 -> 10;
               case 29 -> 5;
               case 30 -> 13;
               case 31 -> 3;
               case 32 -> 0;
               case 33 -> 33;
               case 34 -> 49;
               case 35 -> 29;
               case 36 -> 39;
               case 37 -> 4;
               case 38 -> 37;
               case 39 -> 14;
               case 40 -> 7;
               case 41 -> 26;
               case 42 -> 19;
               case 43 -> 8;
               case 44 -> 35;
               case 45 -> 25;
               case 46 -> 21;
               case 47 -> 16;
               case 48 -> 56;
               case 49 -> 32;
               case 50 -> 31;
               case 51 -> 50;
               case 52 -> 41;
               case 53 -> 62;
               case 54 -> 6;
               case 55 -> 12;
               case 56 -> 22;
               case 57 -> 38;
               case 58 -> 23;
               case 59 -> 18;
               case 60 -> 9;
               case 61 -> 27;
               case 62 -> 11;
               default -> 20;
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

   public static void a() {
      g[0] = "\u0013\tN4$|\u0018\u0006_{Yi\n\u001c]8";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = "\n\u001f/ML}\u0004\u0016hEKfI\u0017%\u0004DC2\bohBCS*4Mp|\u000f\u0012XGR`\"\bDzld/CElLEW(suL!\u001117ZCDT0Q\u0012gwS)1zmT\b-2eN^23eGdS5\u000fq\u0016rz\u000e4pSw]\u0006HcTHF\u0002ByQ\u0011c\u000fNphH";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "XT5o@1V]rgG*\u001b\\?&`\u0006sHvP\u001fh\u0005r#C_*v^P@@*Fblk~kd\bA1Mf{XHPy,r{]4e/G\toGd\u0007^Ap5H\u0010\u0004S}wY\u0013[RZco\u001b\u0004uPpf\u0007YAS3}\u0006\u0006\u0003vZP\u001bg}kl]*_eye`";
      g[5] = "W_\b5\"kYVO=%p\u0014W\u0002|z^iVA`\u00070n|i23aN_S\u0014\u00044\u000f\u000f`\u0010\rPj\u000bB\".O|{jkzRyl\u0017*:I\f@g(\u00137Pkal\u0012uQlr\u0011\u0000ck|d>\u000e\\\rwM\t\rOQ\rl2\u007flpOk\u001e\u0012JR@gh/]krV\u000e\u0002";
      g[6] = ")H\u000b\fJn)H\u001cPFa3\u0003\u001cNFt4rN\u0014\u00116";
      g[7] = " aJc\u0001? a]?\r0:*]!\r%=[\u000fzUo";
      g[8] = ".MBl(\u000e.MU0$\u00014\u0006U.$\u00143w\u0001vs";
      g[9] = "E%38f;K,t0a \u0006-9qg\u001eM*T\u001cvg\u0018+$1y\u001dY\"i ]lY8n\u0005W\u0019ex,/]=\u001d\u0010\\c_\u0016fqK\u001c= pw$`7;y*y\u0002D2c\u001ao-g\u0017d\u0004|\u00047>gyM7['l\u0018E\u0017:\u0013[\nz!C8\u001a'V7M\u0017F&j\u0019I";
      g[10] = void.class;
      h[10] = "java/lang/Void";
      g[11] = "%'YL\u0015N%'N\u0010\u0019A?lN\u000e\u0019T8\u001d\u001cUA\u0015";
      g[12] = boolean.class;
      h[12] = "java/lang/Boolean";
      g[13] = "\u0019L)\u000eVz\u0012C8A7t\u0019H<\u001b";
      g[14] = "n2\u001f/\u0017x?r\u0007;fcy%\u0006\u0002XZ\tJ\u0010%X;\u00042#u\u0007_9b\u0017'_=oB\u0013\u0007!>\u000e9G\u0019$TdK\r \ry\u0015R%\u0007/B9S-#)O\u001421y\u0005Wop\u001f\u0010\u0018j\u000eT\u0018$'\u007f-j3uYGn7%y9{<k \u0014\u0018w\u000eP\"\b+t(8\u0003I\\b4r\u0011(\u001dx/f}r\u0006ci2\u00007\t<?\t";
      g[15] = ")X\u0012\u0019\u001e)y\u001c\n\u0016zO!VZ\u0017BcRF+[0 W@\u0018\u001a\u001c,sL (<xji*\\\u0000Vi[\u000f\"\u001dOP\u001f\u000f_\u0019.zzQ\\GUkH\u0016&>}/L\u0007\u0004#CpG5$KvQL-Z\bh L!\u001d(RVK \u0005+ZLuS\u0001\u001eVBZ&\u0014\u0000)r\u001c8f\u0002rjZ\u0004_\u0004rq'P\u0002\u001bj|F\u0011\u0018\u0000~\u0010";
      g[16] = "\u0016iif\u0018sUr/rg,F|0~\u000b\u001e\u00109m&[I\u001b>l)\u0017(\u001ab?!gyOp<e\u00160Zjj\u0019";
      g[17] = "kq\u007ffT\u0016.nu1i\t:vz=\u0005;j6!jiV3ka6\b\u0017)puZT\u0005nue`\u0017\u001e(a\u001a";
      g[18] = "7\"{\u0002O-x!<I2tg/d_^F1j9\u0004\u0002\u00116(a\u0004\u000fks7kS2";
      g[19] = "\u000bQceDo\u000e\nzz?3\u0019\u0017s8\u0007\u0013{Qg8@:TEU~\u00035opI`[\u0004gcnWr0\u000eGT:\\8DU[x{&P|hZs\u0015\nrzB[\nIuq_\u0002i\u0004^V8\u0005&\u0005\u007fItA\u0011~\u007fq]R)vJa>g\u001cId3xt:YDG;x;s\u0004P\u0006\u00052T@fgD(OT\n<[7NWk}A,Z;4vD7RAs<P45";
      g[20] = "}<nZ\r8/{le\u001a'i8h\u0003\r\u0006r'h \u0010>w#~e\t9i?k\\\u000f9rB";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static String m$$tzFyGniA7qhtO44tcAMrl2EFg1Qg5OADWWIe1PCg8jaqsfKvn7soEh0qvOpUmcrl0l614hsyicDENizgBTjwuw8vdCCoBoFJX(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{27, -47, 28, 42, 60, 59, -73, 97, 119, 15, -20};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
