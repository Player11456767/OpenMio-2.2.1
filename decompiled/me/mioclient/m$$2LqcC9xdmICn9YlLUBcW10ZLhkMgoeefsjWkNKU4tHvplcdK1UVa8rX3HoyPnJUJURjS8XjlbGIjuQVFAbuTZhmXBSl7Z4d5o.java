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
import java.util.HashMap;
import java.util.Map;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..IFidll4p2pVPkmXRjqGVXPSZSm1Abv0EUoaTE4B94YO4u56kFs8TDw7sIkWa6BACjBZty9Mfl7NgUdqa2Cjy5SIVv2fPbJh0P;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.m..rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.m..wcqY45BMnMuQggDRpZkg5JTmcoWfsq8CUVp1Z236E4JreNIM2dIqPLxB5HtAK7MVS0BkZJPrAZtun3HjpKA35J5ZqikbmdPZ0.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$cUw1Gfu22JqlKrPTm5plYd8EyeqPxNQEATXPCSKvsPLOywkjL74BIoX0Ams6t5jZnPsyvVWJlntjrCuaqzk0MxiCz6htRz4jb;
   public static final rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw;
   public final Map m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE = a<"ß">(
      new HashMap(), 3824648669391889L
   );
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   public volatile boolean m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC;
   public volatile boolean m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK;
   public volatile boolean m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD;
   public boolean m$$D8CogLCQLiwhQZGI9LS9QzzgCVxyz4HkFzXRZ1jaZhNsNsvbO3cNhd6VtTi8DPQ8brodRbORP8aOnemvyfsps36EH0T9aeGZw;
   public int m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W = -1;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[92];
   public static final String[] h = new String[92];

   public m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o() {
      a<"x">(m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg, this, 5871459162096040L);
   }

   static {
      a();
      long var8 = 9124827278700357880L;
      long[] var14 = new long[43];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"AY7lCRaMpjFxWsbc3xFh",1441990582>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"uRRVvLBiSQc5bbIvhJwl",1115984400>()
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
                     d = new Integer[43];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        105, 4528611907430740988L
                     );
                     long var0 = 6329529712494185235L;
                     long[] var6 = new long[22];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"fGQPfR5pJTOas4GT9aX0",118529996>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"GeyBAVFQ4ngVYeUzNZS0",903866917>()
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
                                    f = new Long[22];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"ß">(
                                       b(4652, 2364688069640904989L), 6257279063674034L
                                    );
                                    m$$cUw1Gfu22JqlKrPTm5plYd8EyeqPxNQEATXPCSKvsPLOywkjL74BIoX0Ams6t5jZnPsyvVWJlntjrCuaqzk0MxiCz6htRz4jb = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                       );
                                    m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw = (rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"f3cfvDz8D9DJWyk7u6sC",1856851667>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"jWLvKshYi9O6ukVJXlDl",156782714>()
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

                  var13 = (var12 = (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"LUKK8yWMBu4VnO2Dc2MC",569429808>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8<"jsnjQHH1OGN4qn73tE99",1459393423>()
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29496) & 32767;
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
               var10 = b(767099540013744L);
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
               var21 = b(767099540013744L);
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
               var21 = b(767099540013744L);
            }
         }
      }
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
               case 0 -> 22;
               case 1 -> 50;
               case 2 -> 13;
               case 3 -> 53;
               case 4 -> 0;
               case 5 -> 7;
               case 6 -> 10;
               case 7 -> 28;
               case 8 -> 16;
               case 9 -> 2;
               case 10 -> 42;
               case 11 -> 5;
               case 12 -> 61;
               case 13 -> 18;
               case 14 -> 57;
               case 15 -> 63;
               case 16 -> 59;
               case 17 -> 3;
               case 18 -> 46;
               case 19 -> 47;
               case 20 -> 1;
               case 21 -> 43;
               case 22 -> 40;
               case 23 -> 27;
               case 24 -> 56;
               case 25 -> 36;
               case 26 -> 33;
               case 27 -> 11;
               case 28 -> 21;
               case 29 -> 34;
               case 30 -> 49;
               case 31 -> 29;
               case 32 -> 30;
               case 33 -> 8;
               case 34 -> 39;
               case 35 -> 17;
               case 36 -> 48;
               case 37 -> 45;
               case 38 -> 60;
               case 39 -> 52;
               case 40 -> 31;
               case 41 -> 15;
               case 42 -> 9;
               case 43 -> 37;
               case 44 -> 58;
               case 45 -> 35;
               case 46 -> 12;
               case 47 -> 23;
               case 48 -> 51;
               case 49 -> 44;
               case 50 -> 62;
               case 51 -> 25;
               case 52 -> 19;
               case 53 -> 38;
               case 54 -> 4;
               case 55 -> 55;
               case 56 -> 24;
               case 57 -> 14;
               case 58 -> 20;
               case 59 -> 6;
               case 60 -> 26;
               case 61 -> 32;
               case 62 -> 54;
               default -> 41;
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29589;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'N' && var6 != 208 && var6 != 'V' && var6 != 'X') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'x') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 223) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'N') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 208) {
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
            "me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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

   public static void a() {
      g[0] = "\u0014Nh)9_\u001aG/!>DWFb`\u0006s1[\u0013\n\u0005g.o\u0005-4f1\u0012\n\u0003\u0015w>Ru'g\u0003\u000e`/3?Z.\u007f\u001457\u0006;A#\u00053G\tG-3a\u0005\u0011mw4\"\u0002@C~!\u001bB2s1w\u0001Q\u0012\u001d66`\b\u0018\u001e*\te\u007f?o \u0011dy/}\u000b\u0003\u001fQ\f\u0019\u0016\u0010#";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "\u0018D\u0016f\u0001\n\u0016MQn\u0006\u0011[L\u001c/0\u001f\u0007yzz#4\u0004o\nA\u0006U2o~h\u0006\f=@W3\u0018U\u0006Cjg\u000b2\u0006t\t{\\$#qrI%/\u0002p_{\u000f,'hvd\u0003\u0017\u0002sVN8&\u0007b\n\u007f\u001e\t<vVX;/Blq28P@s\u0000y?\u0017=kZb_\f\u001fOIX\u0012";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "MR\u000f9_\"C[H1X9\u000eZ\u0005p[\u0001iCw=\u0002\u0001Cmv\u0012\u0003\u0000yy\u0015>\u0000,e@bdqzh|V\u0000c;B]Cm~\u0001AV\u0015,@'tz\u0018\"a\u001avQbbx>E\u007fQ5\u007f(esm\u0002\u00069\u0019`{\u0007Fuyup&{~\u0018Eo\u001bw\u001bTAi\u0010\u0004\u0004bBH\u0010n";
      g[6] = "+\u001aS\fv\u000f%\u0013\u0014\u0004q\u0014h\u0012YEu4 \u0006-R]-\u0007/\u001e\rM\t\u0004(\u0007\u0014O\n\u0000)10(T,\u0005;\u000fQ\u0018(\n\u001b\u0019K7,K\u001a,U\u0011\u001cGI)M6\u00101$7W4/6\u0007/m\u0006w\u00172\u0000l\u0015%\u0016\n\u0016RW\u0001)J$S\u0001-\u000eO\u000bP%3\u001b?\u0007F+*>2\u000fY";
      g[7] = "Dd\u0018<1KDd\u000f`=D^/\u000f~=QY^^'e\u0014";
      g[8] = "\u0005\b\u0014r9X\u0005\b\u0003.5W\u001fC\u000305B\u00182Rdb\t";
      g[9] = "r\u001c\u0010`_O|\u0015WhXT1\u0014\u001a)\u0007Wf2yUyp~\u0015hU\u0000MY1jAp\u0018k!n`AE)\u001dSK\u0001oE*[KYdK\u0015Ox|\u0013F\u001fLHsqiMwAPv(\u000bhObpp,hTSA{,qDP\u0017yMktY\u0016G<Syf\u0018O)f5z\u0017tN}t~";
      g[10] = "CYF1WHHVW~6FC]S$";
      g[11] = "#I\u001d1`w-@Z9gl`A\u0017x;T?Opeq|#ep20A\"`f\u001ejO\u007f\u001ci\u0010as\u0003K\\9l~=Fd7GS\u001b\u0018G\u0014\u007fh\"OW\u00178M\u0018M\u000b.Q+\u0006CJ\fgR\u001bff\u000ecKvtY0k_\u0007FF\r_^\u000fNF\bSp#tq\u000fe/\u0014\u0018Wif";
      g[12] = "2p5\u0016\u000ft9\u007f$Yhv,t$\u0012S";
      g[13] = "zCf\bY{dK|G:o`";
      g[14] = "\u000e\u00051n\t;\u000e\u0005&2\u00054\u0014N&,\u0005!\u0013?wvRa";
      g[15] = byte.class;
      h[15] = "java/lang/Byte";
      g[16] = "k\tH\u000eSwk\t_R_xqB_L_mv3\r\u0017\u0007'";
      g[17] = "\"\u0017\u001eUA\u0000\"\u0017\t\tM\u000f8\\\t\u0017M\u001a?-]O\u001a";
      g[18] = "l?U\"\u0014Xl?B~\u0018WvtB`\u0018Bq\u0005\u0010:O\u0000";
      g[19] = "=!\u00074!r=!\u0010h-}'j\u0010v-h \u001bB#\u007f,";
      g[20] = "\u0007PC0_E\u0007PTlSJ\u001d\u001bTrS_\u001aj\u0006,\u000b\u001b";
      g[21] = "=3k|EK=3| ID'x|>IQ \t-d\u001d\u0011";
      g[22] = "w\u001d-~{>|\u0012<1\u0006+n\b>r";
      g[23] = long.class;
      h[23] = "java/lang/Long";
      g[24] = "RJ\"pcaRJ5,onH\u000152o{Opeo>";
      g[25] = "}\r{P\u001a>s\u0004<X\u001d%>\u0005q\u0019\u00042a1a\b1\u001c~% l\u00146T:%g\u00186%\"\u0001P\u0010>G\u000e&LK\u0012E>%\f)c#^\u0010\t9#u&\u001cpA5Y\u0019\u0005q\u000b\u0013% !|8f]>\u0006\r1:J\"\u0005O2\u000bd\u001d;\u000e;;`#\u0014\u000eF\u001b%2$T\u00183}\f\u0005gCu}LqG\u0006(w-\r\u000e!(W\u001cfk\u001f G[mS\u001b<gP\u0001~\u00040aY\u0017X\u001a\u001ei$\u0014\u000e\u0019gH)7K+\u0018\u007f\r\u0016\u000e=cHP\"hK=t\u000e\fNC;&\u0002\"ZA\u0005z\u001a4\u000e?\tu_\"h)\u001dU-4G\u0002\"&\u0006\u0016\r+iGQ\u0013\u0005";
      g[26] = "j9\u001293-d0U146)1\u0018p7%mkP\u001b\u001d(e2l?=\u0007J=^\u0015?.O(m\u001c2.I\u000fw9n0EkY$\n-`6z27*d\u0018o%o\u0006h4\n\u0002\t{?\u0018R\u0007b(p\bIc<s>mx;\u0013vrjN021t$M,\u000e$r\u001er%\u0002;N?U\u0012o";
      g[27] = "p_\u0002FD;~VENC 3W\b\u000f`9Rmuxb\u0012Z@H\u001c`\u0012JP\u001dhc`\u007fKhg\u00147)O\u001eEl\u0018xYF\u0013J2.J\u001boj$nL]DG%{leqz5zX\u0019McaHTvaJ\u0005Dp\\NO9m\u0002uEN.pyh|z-etVDE\u001b%l~@K";
      g[28] = "\u001eFb)Ld\u0015Isf0}\u001aIu*\u000em";
      g[29] = "fFUAx~hO\u0012I\u007fe%N_\bBxz[\u001f['!oM\u0003di^O\u001b\u000eYfHb{C|GZ3\u001a!T`';\u0015\u0002C~b9wID|#d\u001b/DPrCWM\u007ff@i@.\u001a\"xc\u0011+X\"GL\u001a9{})Mb,g('h\u00101\u0014awen,}fF:T\u0001ms";
      g[30] = "+$Sy\\3 +B600.)@y\u001c";
      g[31] = "\u00033fe\fc\u00033q9\u0000l\u0019xq'\u0000y\u001e\t$xU";
      g[32] = "\u0001\u001cp1@^\u000f\u001579GEB\u0014zx\u001b}\u001d\u001a\u001deQU\u00010\u001d2\u0010h\u00005\u000b\u001eJf]I\u0004\u0010AZ!\u001e19LW\u001f\u0013\t7gz9M*\u0014_A\u0000\u001a:\u0017\u0018d:\u0018f.q\u0002$\u0016'\fG{93\u000b\u000eCbT!40Kv%\u0013+\r\u007fw-\u001b+\bsY\u0001!\u001c\u000fE\u00066M:iF\u0015\u0001]z&\\H\u000b<\u0006o{H+\rm\nE@;Jf2A\\\u001bA\n\u001f^P\u001dH\u001c9@~\u00155\u001foC\u000748<*qx\u0003\u001c\u001dog\u00034A)\t\u0011]\b\u001f\u0007/\u0019[Z\u0013);\u001be\u0006\u000b?oei\tN)\ts})<?&XBZ\u0017\u001dlq\t;@\u0018d";
      g[33] = "Xg/CmQFo5\f\u000fMAr";
      g[34] = "V*d!u9H\"~n\u0018#P'w#/%S%a";
      g[35] = "D|.Z\u0019\rD|9\u0006\u0015\u0002^79\u0018\u0015\u0017YFlGB";
      g[36] = "gk.\u007f/\u001agk9##\u0015} 9=#\u0000zQkgwD";
      g[37] = "n\u001dS\n:\u0012`\u0014\u0014\u0002=\t-\u0015YCb\tW\u0012?\u00009\u001fJ\"7?\u0018JG\u001f\u0014\u000b8\rr?\b*k\u001fW13\u0010\u0004\u0005;\u001b\u00132\u001a75\u00122>7\u0012VA</\u001d*0\u000b;\r\u0014D;6I)8\u00181\u0012+Pc\rg\u0014\u0016\u0003f>A\bM(5$TL-?*\u000fo\u000e\u001e\u001e\u001fHN\u001f)\r\u0014";
      g[38] = "G\u0004q\r\u001f]Y\fkBx\\H\u0017f\u0018^Z";
      g[39] = ";-^\n`h5$\u0019\u0002gsx%TCSh#!%!b\u007fg0\b\u0001yE\u0015>%0A3\u0019,(\u0005:v,yF\bnc\u0002\u00054\u0003d4b\"\"\u0003EH>:\u00123Z\u007f\f\u0012\u0004\u0002hC\u0006=A/q1`\u0012%\u0012sb\u00129;%N}4\u001c \u001f@5\u0018\t\u0013\u0015d}`\u0001=!Xp\u0007<\u0011 D";
      g[40] = "61fY|r(9|\u00164r23dQ=ir\u0012y{=i/%}] ";
      g[41] = ":N~Av\u0007:Ni\u001dz\b \u0005i\u0003z\u001d't;X+]";
      g[42] = "0\u0011^O/\r>\u0018\u0019G(\u0016s\u0019T\u0006'3\b\u0006\u001ej!3i$EO\u0013\f5\u001c)E1\u0010\u0018\u00065x\u000f\u0014\u0015M4n/5m&\u0002w/Q+?FX 4n> \u0010\u0004\u0007i'@x\u000e$2#Cg-.\b=\u0014E\u0007#\u000f\u0001\u0000\u0014\u0011\n4:\u0001Q\u0014-<F\u0012V+68L\bSr\u00135@\u0001j+";
      g[43] = "2\r\"\u001fa'h\\c\u0012\u000e#4A3\u001cb\u0011g\u0004jF\u000e\u007f%Mm\u0006b-#\u0003o{";
      g[44] = "v[j\u0017\u0002\u0018&^#\u001dl\u001epY:\u001d\u0000, \u0019aJlB\"Bd\u0018\u0000\u0018!T'z\u0006\u001b-\u001e0B\u0013\u0006`\u0015Z";
      g[45] = ">c\u001c(a47:Kw\u001a1:!\u0012rv\u0003ndN++T;'\u0016iv7i;\u000fw\u001a9j \b)b/<<J\u0015";
      g[46] = "\u0015\u00191y\u0018>\u0001\u0001~%) \u0015\u0000 %E\u0012AE|\u007f\u0011EAC'|K)\u001b@1?)";
      g[47] = "19#\\Vb4<%[8>#o\f\u001br\u0001b/\u0005\u0018Waq\u0011\u0018\fZ$7$\u0001;i'J2\"4e\u0017H\u00137Z\u00078r\t5\u001cD:is%\u001b\t\u0003N\u0011`ZH'm\u001d\u00048^\u0019U\u001e\u0014X@9>\u001b/?Z0H?\u001b\u0001\u0003`L\u0019\u0001-W+0\u007f\u0001W\u0006\u00126\u00038*~\u00195,\u001bf\u00079p<8\u0019\u0007ko(^YZ$p%!Y\b;dC";
      g[48] = "~5B\u001bnDw:\u0016\u0018U\u001b7'B\u007f\u00143qP\"M:\u0011Av\u0011d3\ff:Iy;CXw\u000b~$'De\u0015C,'dN#\u001d*3~yLg<\u001b'T+~3/Dt6]\b\u0001]a\u0016J;'|@.q'\u0006ukCceDQW(E\u0014.j[5\u001d\u001c;dj\u0014\u001fe/Z:B#8\u001bj0CX,\u0003%lr";
      g[49] = "fc\u00154cPa`\u00074\\I|7\u001d- OzZ\u001e/&Sb0Z<8\u0012\u0000";
      g[50] = "\u0004 oP=\u007fT%&ZSy\u0002\"?Z?KQab\u0006i\u001cVa8\u00031p\fb.@S";
      g[51] = "\u0007M+:#l\u000eR'*N}ZJ))5j}E8>5\u0007\u000e\u000b#m,kT\b5.N>\bSz1\"d\u000bE9S";
      g[52] = "}#{g\u000f\u0016wwc\u001d\u0001Sk#V\\_%yEyq]E\u007f]Q@(<$__ ^\u001e\n\\bC9:$i^A\r8\u001a|iv\u000b\u000f+\u007fO@[G\u0019rHr\u0005\rxBVx\\=\u001awyZ5C5Qna\u0007\u0001vQq$_\u0005} ~&\u0018OvQV_\u0006%\ruO\";&\u0018S\u0012$[\u0018yz~~X\u000e:\u0018+a\u0014A:tygZCG";
      g[53] = "6_H5t_5\u0001_,OB7cH% G!S/s3SrBC!5\u001dp?";
      g[54] = "L<jA\u001dUL.~K#\u0017['~LY\u000bL gAO)C9\u0015\u001dN\u001cP=.UA\u0017KA$AS\u0016VzlNX\r*";
      g[55] = "<\u0011NKUyx\u0002P\n7u(\nH0\bq:\u0005RO\b#%\u00114";
      g[56] = "ir\n@Rek)\n\u0017ida2\u001a\u001e\u0005V5wCAX\u0001a+\u000bBXzu3D\u001ei:=t\u001aH\u0012oi \u0003y";
      g[57] = "\u0014\u000bH=G\u0000\u0001\u0016\u00056-]\u0013\u0017\u0018aAoAZG=-R\u001e[Cl\u0015G\u0003\u0016H\u0006GXNP\u0012>RE\u0003[x?QH@\u0016\u0014mW\u0006Bk";
      g[58] = " iCR[]&dJ\u000bjRoy-*7G\r9\u00160\tF\u0018:8QWl\u001e0C%\u0017z\u007fn<\u000f\rf/)\u0014!\u0006i\b\u0004!\\\u0010e\u001c\b!)\u0003\n\u00064H\t\u0001l\u0004)\fT\u0003i\u007f%\u0013!\u001aL\u00021\u0002>\u0004Z&\u00042\u000b\u001aY/>O\u0010\u0005W\u0001*2+\u0007\b\u0006\u0018-R,Y\u001f\u001a,lS\b$k\u0011\u0000\t\u000b2(sU\u0016G}(\u001f\u0007\u0010\t\u007fUJS\r\t!9\u0010P\u001bJCnBV\n\u00068;\u0016\u0002\u00137";
      g[59] = "<tMo)%)i\u0000dCx;h\u001d3/Ji%ClC$*dC)/v,*AT";
      g[60] = "0\u0019\u0003A`-x\u0016\bZ\u001cn|\bs\u0004~i~\u0012\f\u0004,vjtLYcig\u000bL\u000b|}\u0001K\u0011Dcp~KC[w\u0016";
      g[61] = "t\u0001\u0014Ep-s\u0002\u0006EO<~Tf\n-*m^\u0019\n\u007f5y8_I?koT\rOqi\u0012";
      g[62] = "(\u000b\u0014\u0012:zo\u001c\u0000HKu>\u000e\u0005\u0016'GhN_Lv\u00109\u0012UJ!(,\u000f\u0018AK";
      g[63] = "%v+V \bli#\u0016L\u0000q#7v\u0001\u001c4?\n`\r\u001b\u0011^\u0007aq&\u001bs\u0001\u007f/%\u001du\n\u0013\u001d\u000fmv\nuq9!w/m4&4L6D\u000b\u001dbq\u0014\u007f1UaL\u0012b/$\u0001t\u0011\u007f\u0002]\u001a>~\u0016u\n\f3\tI\u0014*24pQs\u000b\u0007`4gu\u0004\u0017A7V\u0001\u001fbA\t-uZ:1,A/Y,rNB#_1nwB|\u001e-\u000f";
      g[64] = "D\u001f/2l\u0016\f\u0010$)\u0010W\u0018\u001786}-J\u0010 7vRJB?#\u0010\u0012\u0017\r .o\u0012E\u00124H";
      g[65] = "\u000eeXH\u0019|\u0007<\u000f\u0017by\n'V\u0012\u000eK^b\nJZ\u001c\u000e'V\u0015Xn\u001a1\t\u001bb";
      g[66] = "\u0015LZC2.JV\u0003\u0004\u000fiBNS\u0001\u000f*\u0010R\u0000\u001fcp\u0013DC}4\"\u0015U\u000f\u0006avAL>";
      g[67] = ",\u007fxy\u0016_|:a|xS?,sf\tY^P:A\tyo;_\u007f\u0001i(0g{\u001dI#\\Jd\u0011O*Jlz?GWI:yFfZj\u007fK9Q~K:]Bf#\u007f\\+\u001cZ}Qz#\u001a\bq\u007fn!$Tii:_([,\u007f\\I<{^isb\u0003\buK9KHi\"N1\u001b\u0012V#;k#\u0007Kn0\u0001\"GQ-bmxDGn\u00008g\b\bnljaF\n\u0013";
      g[68] = "<'\r3\u0015q4'O&vv>$\u0010$\u001aDjeLyv*/(N>\u001ax)fLC";
      g[69] = "2T\u0006W \u0000h\u0005GZO\u00044\u0018\u0017T#6b]J\u000f\u007fa2\u001aG^!\u0002b\u001f\u000eTO";
      g[70] = " uNb\u001f1)7\u0014{#ll%-by`\u000421QHI\n6&c\u001dM\u000fU5\\bf>x$\\H{pe3-Sjxr+~Ye-3\u000ecmS~1\u0011CdM\u0019L\u000e@{q?cH[al\u0019b\u0018Vep\fk0zlp\"1\u0017V\u0013W\u0018K*~jJxB1X\u0018K,RN\u001c\u001a6'7\u0016p@51tt";
      g[71] = "ws=\u0014^_~l1\u00043J.n/\u0010tZG3m\u001a\rV+in\fN4ws=\u0014^_~l1\u00043";
      g[72] = ">Z+M<s~H`KAgnW;\u0013-U:\u0011gH{\u0002:\u0014<J#n`\u0017*\tA";
      g[73] = "\u0016\u0017O[J4FRV^$6M\u000fMT$d\u0016\u000f\b[H>\u0015\u0019K9\u001fl\u0013\b\u0007BJ8G\u00116";
      g[74] = "]/\u0003]7\u001f\u0015 \bFKO\b/\u001a]K\u001f]x\u0013\u00160J\t,\n'";
      g[75] = "{\u00156[a5`W,\u0000\u001b`6D8DjjW8qcjJfS\u0014]bZ!X,Y~z*4\u0001Fr|#\"'X\\t^!q[%US\u00024iZbw#q\u007f!U*\u0017\u0017\t\u007fit91\u0001y;x\u0017%\u0003Gg`\u0001q}Kh%\u0017\u0017k_HW\u00018@`;|#ri+Z+&z9yuc\b6\u0002#hv\bJ\u0000$b$\n&Z'tghq\b!e+\u0013$\\u|\u001a";
      g[76] = "^2\u001d\u001e-h\\i\u001dI\u0016iVr\r@z[\u00064R\u0017)\f\u0006cP\u0019reQ7\nL\u00167\n4\r\u0016mb^`\u0014'";
      g[77] = "k\u00027\u0003L5b\rc\u0000wj\"\u0010FZ\u0006@epC~MToEik7i~^Ua\u0018>?@YB\u0006@mSY_*Fbsxz\rawEWD<_nu\u007f[\u000eP6]Mu/mEl\\{>Ermu\n\u001bqN_dbKPjzjP\u0014`g\u0004HXIcSVLr\u00076ma7;\u0018`4Pf\u0002\u0018?uL\u0007";
      g[78] = "6\u0003h&\u0014$fFq#z(%P+\u0016\"\u0006o\u0003H\u0014\u0014+yET4\u001b0T\u0017V|\u0000\bq L\u007f\u001dw4?z\u001f\u001d$f3!>5.Y\u0011w\u001eJ5K:h\u0016(7L\u0002H*?\u0010T9+z\u0011\u001c1\u001al'J\u00140\u0006}\u001b1-v\u001d|/\u0000py\u001bJ~3*61 \u000f35PG_DCrnBs(\u0019qx\u0001\u0011\u007fKwiMj*\u001f#p|";
      g[79] = "K\r\u00171#9\u001d\u001c\u0014kY#A\u0018In5\u0011\u0016T\u00186Y!]\u000fN9%wS\u0015\u0010\tbw\u0016\u0004\u0018r7#B\u001d)";
      g[80] = "w\u0019CvSX3\n]71Rg\t\u007f`AN\u000eKE}\u000fOb\u0019C3\r2";
      g[81] = "mp2\u007fvN%\u007f9d\n\u001b;g\u000fla\u0015\\g?8d\u0004f$:8eug,xe;\u000e2x,|\n";
      g[82] = "\nHqL2RV\u0016rHQM\u001aXJ{oXJ(M\u000e\u0016Jz\nFvkXZ\u0004f\tm\u0012x8cz\rkK\u0005j[>\u0014V%iU\u0003IH\u000fVE\u0001Qw\u0005uu6\u0019mOQZ>U\bDHs=jR80\u000e\u001czOHS_\u0011Dt1TH=cm\u001d2X\u001e\u0010x\u001fvq#ts\u0014P5hTFJqY:R\bH\f";
      g[83] = "|0CE*@y5EBD\u001cnf\u0007\u001d\u0003&9\u0016f\u0003!\u0013\u00005\u0002F\u001e\u0004\u0010vaD\u0004\u0002$\r^F\u0019\u0003))y<\u001e\b\u001d\u0000D=~\u0015\u001e.X96<\u001d/n>#0=\u0018E\u0018:G\u0001\u0001O\u0007/9\"4\\>'\u00143-Z&=59q\u0002\u00018\".\b\u000e\u0018\bH3\u0010\u000e\u001d\u0003;&2\u0006\u007f{\u001b=5X\u0000{I\"!>DuC\"{E\u0011!\u0017;J";
      g[84] = "\u007fE\u007ff8+`_q?\u00051lDg5c&M_x5@;uZ|#\u00055~\u0004q9<5!EmX";
      g[85] = "\b\fQ\u0018N\r\u000eX^\\1X\u0018Ls\u001fu~]\u0004\u0005Un_m-_\u0018hpT1\u0003\u001cZ\ru2bH\u0001wu:JkX\u007f^:EYMOw&}U`\u0004f\fKUSGS\u001e\u000bLU{\u00051ww\u000b_x8jfC\u0001t\u000bf|L\u0004y\t\u0004uOzv\u000f~[P_^.[f\u0001aW.\n'\fP\t^^N[\u0004S\u000b:";
      g[86] = "'\u001c\u0017s\u0004\t{B\u0014wg\u00167\f\u000eA%B*o,DZ\u0015V\u0018){(9W_\tlV-qk\u0015I7<Jd1L\t!W\u0011\u0001m<\u000bQ\\\u00160W\u0016\u007fx\u000fU^7fr'd\u00199 Z\u0000k \t_\u0019Z7?\u0002%yRc\u000eH^_3[&\u0010}K\u0001f[\u0016]\u001b\u0010`,\"#|\u0000\n\\B!@[q\t\u0016uYj";
      g[87] = "x@h\u0002O\u001agU.\bu\btUN\u0004\u0011\u001at)/\u000f\n\u0018\u007fV/]\u0015\f\u0019";
      g[88] = "Q\u001eq\\\u0015\u0011\u0013L-]h/\u001cR}WP\u0003oB\f\u001b\"@jD?Z\u000eLNH\u0007h.\u0018Wm\r\u001c\u00126T_(b\u000f/m\u001b(\u001f\u000bNG~v\u001cU5VL1f,\u001d\u0012H D1#MC\u0012dY\u0016lH\n\u001a\u001a\b\u001dH\u0006]:2kO\u0007E9:qqtA\f6\u007f^\u0001T\u0012IO\u0018\u001f&\u0007\u001e\u0017O,\u001f\u0007AVSM\u001fW\u0016\u0013A!ET\u0000P#";
      g[89] = "C!r\u0014 PW9=H\u0011NC8cH}|\u0017}?\u0013 +D$3\u0014{\u0013Q9~\u001f\u0011";
      g[90] = "\u0006\u0010H*&(\u001dZPoWx\u0002\u0007^>>t;\t^.:\u0012\\\u001cJm*~\u000e\u001a\u0004oW";
      g[91] = "\u0018\u0003>R|\u001aG\u0019g\u0015AB\u000eV\u0007T~}X@=\u0002#}I\u001f\u0007%\u007f~B\"(<:Cr<\u001d\"<I]\u0006\u001f\r\u000eemJ\u0006>*Gc4\b\u0005\u001eWFA:)!`\u0018+\b\u0016:nY<\u00132\u0000Nx13\n>v}\u0007;*\u0010H}\u0016d\u0011\fZ\u001dD\u001c\u0000<gE8\u0016\u0013\nC\u0018:9l.H\u0018\u0016;U.\u0017Y\nZU~@\u001c\u00186\u000f}V_zc\u00101\u0019_\u00161\u0016\u007f\u001b\"";
   }

   public void close(int var1) {
      a<"x">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3944,
         new CloseHandledScreenC2SPacket(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_7512.field_7763
         ),
         5407576677177366L
      );
      this.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC = false;
   }

   public int m$$vcI1e3gBIPxbwuGq83CLFhsOIrmvYuVq5rOW9QBTZJKR6pOQOgoEjvjNsf0ymP2EAcKj5oDFFSOIXUuuMPjsl3vy3IxduqNPU(int var1) {
      return this.m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -100
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      IFidll4p2pVPkmXRjqGVXPSZSm1Abv0EUoaTE4B94YO4u56kFs8TDw7sIkWa6BACjBZty9Mfl7NgUdqa2Cjy5SIVv2fPbJh0P param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 5795914857481037
      // 04: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 11
      // 0c: return
      // 0d: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10: athrow
      // 11: aload 0
      // 12: bipush 1
      // 13: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC Z
      // 16: aload 0
      // 17: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 1a: sipush 26953
      // 1d: ldc2_w 7704166802112879327
      // 20: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 23: sipush 499
      // 26: ldc2_w 9079288427676070520
      // 29: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2c: iushr
      // 2d: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30: sipush 23946
      // 33: ldc2_w 351441620242345489
      // 36: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 39: iand
      // 3a: ixor
      // 3b: sipush 23946
      // 3e: ldc2_w 351441620242345489
      // 41: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 44: iand
      // 45: bipush -1
      // 46: ixor
      // 47: bipush 1
      // 48: iadd
      // 49: sipush 23946
      // 4c: ldc2_w 351441620242345489
      // 4f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 52: iand
      // 53: sipush 499
      // 56: ldc2_w 9079288427676070520
      // 59: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 5c: ishl
      // 5d: sipush 5895
      // 60: ldc2_w 3169110248183948425
      // 63: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 66: sipush 23946
      // 69: ldc2_w 351441620242345489
      // 6c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 6f: iand
      // 70: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 73: sipush 499
      // 76: ldc2_w 9079288427676070520
      // 79: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 7c: iushr
      // 7d: sipush 23946
      // 80: ldc2_w 351441620242345489
      // 83: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 86: iand
      // 87: ixor
      // 88: sipush 23946
      // 8b: ldc2_w 351441620242345489
      // 8e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 91: iand
      // 92: ior
      // 93: ldc2_w 4704080297858366
      // 96: invokedynamic x (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 0
      // 9c: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK Z
      // 9f: ifeq b0
      // a2: aload 0
      // a3: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // a6: ifne cd
      // a9: goto b0
      // ac: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // af: athrow
      // b0: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg Lme/mioclient/m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH;
      // b3: new me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS
      // b6: dup
      // b7: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69 Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // ba: invokespecial me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.<init> (Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;)V
      // bd: ldc2_w 3309357683470726
      // c0: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: pop
      // c6: goto cd
      // c9: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cc: athrow
      // cd: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: ldc2_w 4977946086238246
      // 005: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W I
      // 00d: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 010: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 013: ldc2_w 4907014921759092
      // 016: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w 3562101403628835
      // 01e: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: istore 2
      // 024: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 027: ldc2_w 4847336968756180
      // 02a: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ifne 101
      // 032: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 035: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 038: getfield net/minecraft/client/network/ClientPlayerEntity.field_6012 I
      // 03b: sipush 31844
      // 03e: ldc2_w 7341884487028740085
      // 041: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 044: bipush 5
      // 045: iushr
      // 046: sipush 4844
      // 049: ldc2_w 7725504723907895649
      // 04c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 04f: sipush 31872
      // 052: ldc2_w 8702510050584104735
      // 055: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 058: ishl
      // 059: ior
      // 05a: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05d: sipush 10026
      // 060: ldc2_w 2298323310846661811
      // 063: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 066: ishl
      // 067: ixor
      // 068: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06b: sipush 23946
      // 06e: ldc2_w 351441620242345489
      // 071: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 074: iand
      // 075: isub
      // 076: sipush 27818
      // 079: ldc2_w 7700254084087652121
      // 07c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 07f: iushr
      // 080: sipush 4844
      // 083: ldc2_w 7725504723907895649
      // 086: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 089: bipush 5
      // 08a: iushr
      // 08b: sipush 4844
      // 08e: ldc2_w 7725504723907895649
      // 091: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 094: sipush 31982
      // 097: ldc2_w 951988062203252587
      // 09a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 09d: ishl
      // 09e: ior
      // 09f: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a2: sipush 10026
      // 0a5: ldc2_w 2298323310846661811
      // 0a8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0ab: ishl
      // 0ac: ixor
      // 0ad: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b0: sipush 23946
      // 0b3: ldc2_w 351441620242345489
      // 0b6: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0b9: iand
      // 0ba: isub
      // 0bb: sipush 6494
      // 0be: ldc2_w 4059471188630563529
      // 0c1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0c4: ishl
      // 0c5: ior
      // 0c6: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c9: sipush 499
      // 0cc: ldc2_w 9079288427676070520
      // 0cf: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0d2: iushr
      // 0d3: ixor
      // 0d4: if_icmplt 101
      // 0d7: goto 0de
      // 0da: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0dd: athrow
      // 0de: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cUw1Gfu22JqlKrPTm5plYd8EyeqPxNQEATXPCSKvsPLOywkjL74BIoX0Ams6t5jZnPsyvVWJlntjrCuaqzk0MxiCz6htRz4jb Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 0e1: getfield me/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.m$$RA0dOmp9rD9f6eHbwMXwmE1joHZvCOQUcLluv1BuDCcI6ZH7PV0ehXVqcaqyVvh5w8KVIA0fui4ybu8x6FKfZM5U6tXVS4KAz Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0e4: ldc2_w 6149200569581811
      // 0e7: invokedynamic x (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: checkcast java/lang/Boolean
      // 0ef: ldc2_w 6341635299931042
      // 0f2: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ifne 106
      // 0fa: goto 101
      // 0fd: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 100: athrow
      // 101: return
      // 102: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 105: athrow
      // 106: aload 1
      // 107: ldc2_w 6119142971556626
      // 10a: invokedynamic x (Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: sipush 27914
      // 112: ldc2_w 2315508885354225200
      // 115: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 118: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11b: sipush 499
      // 11e: ldc2_w 9079288427676070520
      // 121: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 124: iushr
      // 125: sipush 23946
      // 128: ldc2_w 351441620242345489
      // 12b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 12e: iand
      // 12f: i2l
      // 130: lsub
      // 131: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 134: sipush 23946
      // 137: ldc2_w 351441620242345489
      // 13a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 13d: iand
      // 13e: i2l
      // 13f: lsub
      // 140: l2i
      // 141: sipush 23946
      // 144: ldc2_w 351441620242345489
      // 147: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 14a: iand
      // 14b: sipush 499
      // 14e: ldc2_w 9079288427676070520
      // 151: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 154: ishl
      // 155: sipush 12750
      // 158: ldc2_w 2559392925230973689
      // 15b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 15e: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 161: sipush 499
      // 164: ldc2_w 9079288427676070520
      // 167: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 16a: iushr
      // 16b: sipush 23946
      // 16e: ldc2_w 351441620242345489
      // 171: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 174: iand
      // 175: i2l
      // 176: lsub
      // 177: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17a: sipush 23946
      // 17d: ldc2_w 351441620242345489
      // 180: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 183: iand
      // 184: i2l
      // 185: ladd
      // 186: l2i
      // 187: sipush 23946
      // 18a: ldc2_w 351441620242345489
      // 18d: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 190: iand
      // 191: ior
      // 192: ldc2_w 3725647825671606
      // 195: invokedynamic ß (IJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ifeq 1b6
      // 19d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$0vQbZqUtpzH4dC5ha5T4zYvR5f7CLwBqCGSXbL0fuZzrL6FO0FFeXmuzn3U6ToSea1JUghd7nBKayU5jJa31OblbR72M0JvlZ Lme/mioclient/m$$MmOWYSOFGzd7MFWj1CN4bqDL9c4u2nALecj8gf3p7DGpsvqojqfVIZWagb5fN5UnZJgQYJpebmp8YnczmCDWWyxNzohO8VRkf;
      // 1a0: iload 2
      // 1a1: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx (I)V, ()V ]
      // 1a6: bipush 0
      // 1a7: ldc2_w 5318367440261275
      // 1aa: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: goto 1ef
      // 1b2: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1b5: athrow
      // 1b6: iload 2
      // 1b7: bipush 1
      // 1b8: sipush 22881
      // 1bb: ldc2_w 5173229514945145553
      // 1be: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1c1: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c4: sipush 23946
      // 1c7: ldc2_w 351441620242345489
      // 1ca: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1cd: iand
      // 1ce: ixor
      // 1cf: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d2: sipush 499
      // 1d5: ldc2_w 9079288427676070520
      // 1d8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1db: ishr
      // 1dc: sipush 23946
      // 1df: ldc2_w 351441620242345489
      // 1e2: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1e5: iand
      // 1e6: isub
      // 1e7: ldc2_w 4142341401199330
      // 1ea: invokedynamic ß (IZIJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -100
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      me.mioclient.m..IFidll4p2pVPkmXRjqGVXPSZSm1Abv0EUoaTE4B94YO4u56kFs8TDw7sIkWa6BACjBZty9Mfl7NgUdqa2Cjy5SIVv2fPbJh0P.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK Z
      // 04: ifeq 15
      // 07: aload 0
      // 08: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 0b: ifne 37
      // 0e: goto 15
      // 11: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14: athrow
      // 15: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg Lme/mioclient/m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH;
      // 18: new me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS
      // 1b: dup
      // 1c: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 1f: invokespecial me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.<init> (Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;)V
      // 22: ldc2_w 3309357683470726
      // 25: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: pop
      // 2b: aload 0
      // 2c: bipush 1
      // 2d: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 30: goto 37
      // 33: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 36: athrow
      // 37: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 6015119845927504
      // 04: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: instanceof net/minecraft/network/packet/c2s/play/ClickSlotC2SPacket
      // 0c: ifeq 4d
      // 0f: aload 0
      // 10: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK Z
      // 13: ifeq 2b
      // 16: goto 1d
      // 19: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c: athrow
      // 1d: aload 0
      // 1e: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 21: ifne 4d
      // 24: goto 2b
      // 27: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a: athrow
      // 2b: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg Lme/mioclient/m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH;
      // 2e: new me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS
      // 31: dup
      // 32: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 35: invokespecial me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.<init> (Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;)V
      // 38: ldc2_w 3309357683470726
      // 3b: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: pop
      // 41: aload 0
      // 42: bipush 1
      // 43: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -100
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 5795914857481037
      // 004: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifeq 011
      // 00c: return
      // 00d: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 010: athrow
      // 011: aload 1
      // 012: ldc2_w 6015119845927504
      // 015: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: instanceof net/minecraft/network/packet/c2s/play/ClickSlotC2SPacket
      // 01d: ifeq 09d
      // 020: aload 0
      // 021: bipush 1
      // 022: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC Z
      // 025: aload 0
      // 026: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 029: sipush 30403
      // 02c: ldc2_w 4043135265757824373
      // 02f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 032: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 035: sipush 23946
      // 038: ldc2_w 351441620242345489
      // 03b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 03e: iand
      // 03f: isub
      // 040: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 043: sipush 499
      // 046: ldc2_w 9079288427676070520
      // 049: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 04c: iushr
      // 04d: sipush 23946
      // 050: ldc2_w 351441620242345489
      // 053: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 056: iand
      // 057: iadd
      // 058: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05b: ixor
      // 05c: ldc2_w 4704080297858366
      // 05f: invokedynamic x (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 0
      // 065: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK Z
      // 068: ifeq 080
      // 06b: goto 072
      // 06e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 071: athrow
      // 072: aload 0
      // 073: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 076: ifne 09d
      // 079: goto 080
      // 07c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07f: athrow
      // 080: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg Lme/mioclient/m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH;
      // 083: new me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS
      // 086: dup
      // 087: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69 Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 08a: invokespecial me/mioclient/m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.<init> (Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;)V
      // 08d: ldc2_w 3309357683470726
      // 090: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: pop
      // 096: goto 09d
      // 099: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09c: athrow
      // 09d: aload 1
      // 09e: ldc2_w 6015119845927504
      // 0a1: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: instanceof net/minecraft/network/packet/c2s/play/CloseHandledScreenC2SPacket
      // 0a9: ifne 0c2
      // 0ac: aload 1
      // 0ad: ldc2_w 6015119845927504
      // 0b0: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: instanceof net/minecraft/network/packet/s2c/common/DisconnectS2CPacket
      // 0b8: ifeq 0ce
      // 0bb: goto 0c2
      // 0be: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: bipush 0
      // 0c4: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC Z
      // 0c7: goto 0ce
      // 0ca: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0cd: athrow
      // 0ce: aload 1
      // 0cf: ldc2_w 6015119845927504
      // 0d2: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: astore 3
      // 0d8: aload 3
      // 0d9: instanceof net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket
      // 0dc: ifeq 1c0
      // 0df: aload 3
      // 0e0: checkcast net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket
      // 0e3: astore 2
      // 0e4: aload 2
      // 0e5: ldc2_w 5073066399612348
      // 0e8: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 0
      // 0ee: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W I
      // 0f1: if_icmpeq 124
      // 0f4: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg Lme/mioclient/m$$1wyKGXOPalVX6mFHTLF8tXPmwe6dmF7OZSeFoDTlquJ3YfrEEQv4ILfV7rVBTPoUVYeadUOIf7f4Uyo6XEmtP8PPX8L7k7CyH;
      // 0f7: new me/mioclient/m$$wcqY45BMnMuQggDRpZkg5JTmcoWfsq8CUVp1Z236E4JreNIM2dIqPLxB5HtAK7MVS0BkZJPrAZtun3HjpKA35J5ZqikbmdPZ0
      // 0fa: dup
      // 0fb: aload 2
      // 0fc: ldc2_w 5073066399612348
      // 0ff: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: invokespecial me/mioclient/m$$wcqY45BMnMuQggDRpZkg5JTmcoWfsq8CUVp1Z236E4JreNIM2dIqPLxB5HtAK7MVS0BkZJPrAZtun3HjpKA35J5ZqikbmdPZ0.<init> (I)V
      // 107: ldc2_w 3309357683470726
      // 10a: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: pop
      // 110: aload 0
      // 111: aload 2
      // 112: ldc2_w 5073066399612348
      // 115: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W I
      // 11d: goto 1c0
      // 120: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 123: athrow
      // 124: sipush 17273
      // 127: ldc2_w 8990684806137491524
      // 12a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 12d: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 130: sipush 23946
      // 133: ldc2_w 351441620242345489
      // 136: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 139: iand
      // 13a: i2l
      // 13b: lsub
      // 13c: l2i
      // 13d: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 140: sipush 499
      // 143: ldc2_w 9079288427676070520
      // 146: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 149: iushr
      // 14a: sipush 23946
      // 14d: ldc2_w 351441620242345489
      // 150: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 153: iand
      // 154: sipush 23946
      // 157: ldc2_w 351441620242345489
      // 15a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 15d: iand
      // 15e: ixor
      // 15f: sipush 499
      // 162: ldc2_w 9079288427676070520
      // 165: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 168: ishl
      // 169: sipush 32034
      // 16c: ldc2_w 2985710000926461469
      // 16f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 172: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 175: sipush 499
      // 178: ldc2_w 9079288427676070520
      // 17b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 17e: iushr
      // 17f: sipush 23946
      // 182: ldc2_w 351441620242345489
      // 185: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 188: iand
      // 189: i2l
      // 18a: lsub
      // 18b: l2i
      // 18c: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 18f: sipush 23946
      // 192: ldc2_w 351441620242345489
      // 195: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 198: iand
      // 199: sipush 23946
      // 19c: ldc2_w 351441620242345489
      // 19f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1a2: iand
      // 1a3: ixor
      // 1a4: ior
      // 1a5: ldc2_w 3725647825671606
      // 1a8: invokedynamic ß (IJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ifeq 1c0
      // 1b0: aload 1
      // 1b1: ldc2_w 6119142971556626
      // 1b4: invokedynamic x (Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: goto 1c0
      // 1bc: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1bf: athrow
      // 1c0: aload 1
      // 1c1: ldc2_w 6015119845927504
      // 1c4: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: instanceof net/minecraft/network/packet/s2c/common/DisconnectS2CPacket
      // 1cc: ifeq 1db
      // 1cf: aload 0
      // 1d0: bipush -1
      // 1d1: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$UUOX040pYn09qHYHCkuRsrR3lT9dpwgXsfXTgRCVkEJeaJ7BPQBiEC00Dm3v9pXgSXzLZcJeSfGiRWawQx7UlyzpgCzSYfe7W I
      // 1d4: goto 1db
      // 1d7: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1da: athrow
      // 1db: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -200
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 004: dup
      // 005: astore 2
      // 006: monitorenter
      // 007: new java/util/ArrayList
      // 00a: dup
      // 00b: invokespecial java/util/ArrayList.<init> ()V
      // 00e: astore 3
      // 00f: aload 0
      // 010: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 013: aload 3
      // 014: invokedynamic accept (Ljava/util/List;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Ljava/util/List;Ljava/lang/Integer;Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;)V, (Ljava/lang/Integer;Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;)V ]
      // 019: ldc2_w 5735485642202421
      // 01c: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 3
      // 022: ldc2_w 3493488584522433
      // 025: invokedynamic x (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 4
      // 02c: aload 4
      // 02e: ldc2_w 5656438766821828
      // 031: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifeq 079
      // 039: aload 4
      // 03b: ldc2_w 3886982895004724
      // 03e: invokedynamic x (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: checkcast java/lang/Integer
      // 046: astore 5
      // 048: aload 0
      // 049: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 04c: aload 5
      // 04e: ldc2_w 4558383858281186
      // 051: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: checkcast me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // 059: astore 6
      // 05b: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 05e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 061: getfield net/minecraft/client/network/ClientPlayerEntity.field_3944 Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 064: aload 6
      // 066: ldc2_w 3441899926522671
      // 069: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 3963038788891664
      // 071: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: goto 02c
      // 079: aload 2
      // 07a: monitorexit
      // 07b: goto 085
      // 07e: astore 7
      // 080: aload 2
      // 081: monitorexit
      // 082: aload 7
      // 084: athrow
      // 085: aload 0
      // 086: bipush 0
      // 087: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$D8CogLCQLiwhQZGI9LS9QzzgCVxyz4HkFzXRZ1jaZhNsNsvbO3cNhd6VtTi8DPQ8brodRbORP8aOnemvyfsps36EH0T9aeGZw Z
      // 08a: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw Lme/mioclient/m$$rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV;
      // 08d: ldc2_w 3746716513499994
      // 090: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifne 217
      // 098: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 09b: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 09e: instanceof net/minecraft/client/gui/screen/ingame/HandledScreen
      // 0a1: ifne 217
      // 0a4: goto 0ab
      // 0a7: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0aa: athrow
      // 0ab: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0ae: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0b1: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 0b4: ldc2_w 4390055274446804
      // 0b7: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w 4161538338751699
      // 0bf: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifeq 217
      // 0c7: goto 0ce
      // 0ca: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 0d2: sipush 5350
      // 0d5: ldc2_w 2313844121519351773
      // 0d8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0db: sipush 32194
      // 0de: ldc2_w 2280905955746746094
      // 0e1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0e4: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e7: sipush 23946
      // 0ea: ldc2_w 351441620242345489
      // 0ed: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0f0: iand
      // 0f1: i2l
      // 0f2: lsub
      // 0f3: l2i
      // 0f4: sipush 23946
      // 0f7: ldc2_w 351441620242345489
      // 0fa: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0fd: iand
      // 0fe: sipush 499
      // 101: ldc2_w 9079288427676070520
      // 104: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 107: ishl
      // 108: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10b: sipush 499
      // 10e: ldc2_w 9079288427676070520
      // 111: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 114: iushr
      // 115: sipush 23946
      // 118: ldc2_w 351441620242345489
      // 11b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 11e: iand
      // 11f: i2l
      // 120: sipush 15729
      // 123: ldc2_w 7328471858638769752
      // 126: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 129: lsub
      // 12a: l2i
      // 12b: sipush 23946
      // 12e: ldc2_w 351441620242345489
      // 131: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 134: iand
      // 135: ior
      // 136: ldc2_w 6445062487321533
      // 139: invokedynamic x (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ifeq 217
      // 141: goto 148
      // 144: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 147: athrow
      // 148: aload 0
      // 149: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC Z
      // 14c: ifeq 217
      // 14f: goto 156
      // 152: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 155: athrow
      // 156: ldc2_w 5926877587923207
      // 159: invokedynamic ß (J)J bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8 Lme/mioclient/m$$1tTjBgjbIZJXK7DgilkpqGuM8bTINwWx8cnUIJ6jOYdoU9AHNW3sFjG98N4Nke2jV70pdlkd5CBp0OfYW4PXyrlvcyL5MgTjG;
      // 161: sipush 3465
      // 164: ldc2_w 8553861825207139845
      // 167: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 16a: sipush 10026
      // 16d: ldc2_w 2298323310846661811
      // 170: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 173: iushr
      // 174: sipush 14198
      // 177: ldc2_w 7940726466563130622
      // 17a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 17d: sipush 3495
      // 180: ldc2_w 8753766720597065243
      // 183: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 186: ishl
      // 187: ior
      // 188: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 18b: bipush 3
      // 18c: ishl
      // 18d: ixor
      // 18e: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 191: sipush 23946
      // 194: ldc2_w 351441620242345489
      // 197: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 19a: iand
      // 19b: isub
      // 19c: sipush 19143
      // 19f: ldc2_w 7999484385989507421
      // 1a2: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1a5: iushr
      // 1a6: sipush 14198
      // 1a9: ldc2_w 7940726466563130622
      // 1ac: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1af: sipush 10026
      // 1b2: ldc2_w 2298323310846661811
      // 1b5: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1b8: iushr
      // 1b9: sipush 14198
      // 1bc: ldc2_w 7940726466563130622
      // 1bf: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1c2: sipush 3495
      // 1c5: ldc2_w 8753766720597065243
      // 1c8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1cb: ishl
      // 1cc: ior
      // 1cd: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d0: bipush 3
      // 1d1: ishl
      // 1d2: ixor
      // 1d3: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d6: sipush 23946
      // 1d9: ldc2_w 351441620242345489
      // 1dc: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1df: iand
      // 1e0: isub
      // 1e1: sipush 24648
      // 1e4: ldc2_w 585632097575867355
      // 1e7: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1ea: ishl
      // 1eb: ior
      // 1ec: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ef: sipush 5129
      // 1f2: ldc2_w 5717398999188072374
      // 1f5: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1f8: iushr
      // 1f9: ixor
      // 1fa: ldc2_w 4472168986406405
      // 1fd: invokedynamic x (Ljava/lang/Object;IJ)J bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: lsub
      // 203: sipush 25237
      // 206: ldc2_w 6616433550065832358
      // 209: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 20c: lcmp
      // 20d: ifle 21c
      // 210: goto 217
      // 213: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 216: athrow
      // 217: return
      // 218: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 21b: athrow
      // 21c: aload 0
      // 21d: sipush 9176
      // 220: ldc2_w 5165598245659725912
      // 223: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 226: sipush 10026
      // 229: ldc2_w 2298323310846661811
      // 22c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 22f: iushr
      // 230: sipush 26491
      // 233: ldc2_w 7781562227377509609
      // 236: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 239: sipush 3495
      // 23c: ldc2_w 8753766720597065243
      // 23f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 242: ishl
      // 243: ior
      // 244: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 247: bipush 3
      // 248: ishl
      // 249: ixor
      // 24a: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24d: sipush 23946
      // 250: ldc2_w 351441620242345489
      // 253: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 256: iand
      // 257: isub
      // 258: sipush 19143
      // 25b: ldc2_w 7999484385989507421
      // 25e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 261: iushr
      // 262: sipush 26491
      // 265: ldc2_w 7781562227377509609
      // 268: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 26b: sipush 10026
      // 26e: ldc2_w 2298323310846661811
      // 271: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 274: iushr
      // 275: sipush 26491
      // 278: ldc2_w 7781562227377509609
      // 27b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 27e: sipush 3495
      // 281: ldc2_w 8753766720597065243
      // 284: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 287: ishl
      // 288: ior
      // 289: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 28c: bipush 3
      // 28d: ishl
      // 28e: ixor
      // 28f: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 292: sipush 23946
      // 295: ldc2_w 351441620242345489
      // 298: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 29b: iand
      // 29c: isub
      // 29d: sipush 24648
      // 2a0: ldc2_w 585632097575867355
      // 2a3: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2a6: ishl
      // 2a7: ior
      // 2a8: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ab: sipush 5129
      // 2ae: ldc2_w 5717398999188072374
      // 2b1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2b4: iushr
      // 2b5: ixor
      // 2b6: ldc2_w 5155704913303254
      // 2b9: invokedynamic x (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: return
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ItemStack param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 3
      // 002: iload 3
      // 003: sipush 22263
      // 006: ldc2_w 2860352899690898795
      // 009: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 00c: sipush 8424
      // 00f: ldc2_w 8414133398415430508
      // 012: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 015: iushr
      // 016: sipush 28652
      // 019: ldc2_w 5323624270182095965
      // 01c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 01f: sipush 1053
      // 022: ldc2_w 6953347862838179721
      // 025: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 028: ishl
      // 029: ior
      // 02a: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 02d: bipush 3
      // 02e: ishl
      // 02f: ixor
      // 030: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 033: sipush 21398
      // 036: ldc2_w 247313381634121742
      // 039: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 03c: iand
      // 03d: isub
      // 03e: sipush 23812
      // 041: ldc2_w 6915508712506437255
      // 044: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 047: iushr
      // 048: sipush 28652
      // 04b: ldc2_w 5323624270182095965
      // 04e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 051: sipush 10026
      // 054: ldc2_w 2298323310846661811
      // 057: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 05a: iushr
      // 05b: sipush 28652
      // 05e: ldc2_w 5323624270182095965
      // 061: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 064: sipush 3495
      // 067: ldc2_w 8753766720597065243
      // 06a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 06d: ishl
      // 06e: ior
      // 06f: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 072: bipush 3
      // 073: ishl
      // 074: ixor
      // 075: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 078: sipush 23946
      // 07b: ldc2_w 351441620242345489
      // 07e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 081: iand
      // 082: isub
      // 083: sipush 20680
      // 086: ldc2_w 2979443180808872828
      // 089: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 08c: ishl
      // 08d: ior
      // 08e: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 091: sipush 5129
      // 094: ldc2_w 5717398999188072374
      // 097: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 09a: iushr
      // 09b: ixor
      // 09c: if_icmpge 13d
      // 09f: iload 2
      // 0a0: sipush 7537
      // 0a3: ldc2_w 6218306073544519239
      // 0a6: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0a9: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ac: sipush 23946
      // 0af: ldc2_w 351441620242345489
      // 0b2: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0b5: iand
      // 0b6: i2l
      // 0b7: lsub
      // 0b8: l2i
      // 0b9: sipush 23946
      // 0bc: ldc2_w 351441620242345489
      // 0bf: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0c2: iand
      // 0c3: sipush 9103
      // 0c6: ldc2_w 4163751573705084937
      // 0c9: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0cc: ishl
      // 0cd: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d0: sipush 499
      // 0d3: ldc2_w 9079288427676070520
      // 0d6: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0d9: iushr
      // 0da: sipush 23946
      // 0dd: ldc2_w 351441620242345489
      // 0e0: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0e3: iand
      // 0e4: i2l
      // 0e5: sipush 15886
      // 0e8: ldc2_w 628730335187848496
      // 0eb: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0ee: lsub
      // 0ef: l2i
      // 0f0: sipush 23946
      // 0f3: ldc2_w 351441620242345489
      // 0f6: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0f9: iand
      // 0fa: ior
      // 0fb: isub
      // 0fc: iload 3
      // 0fd: if_icmpne 10e
      // 100: goto 107
      // 103: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 106: athrow
      // 107: goto 137
      // 10a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10d: athrow
      // 10e: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 111: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 114: ldc2_w 4907014921759092
      // 117: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: iload 3
      // 11d: ldc2_w 3142393486837533
      // 120: invokedynamic x (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 1
      // 126: ldc2_w 4077641978798413
      // 129: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ifeq 137
      // 131: bipush 1
      // 132: ireturn
      // 133: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 136: athrow
      // 137: iinc 3 1
      // 13a: goto 002
      // 13d: bipush 0
      // 13e: ireturn
   }

   public void m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5(boolean var1, int var2) {
      try {
         if (this.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK == var1) {
            return;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      this.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK = var1;
      a<"x">(
         this,
         a<"ß">(
               (
                     (
                           a(5787, 4681579031679984902L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          - var2
                                    )
                                 >>> a(23075, 4728713650490681764L)
                              | a(29160, 4716167406655308385L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          - var2
                                    )
                                 << a(30685, 3507949255241401411L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           + var2
                  )
                  - var2,
               3601929783886413L
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         5543578350753407L
      );
      this.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD = false;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = 100
   )
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 6015119845927504
      // 004: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: astore 3
      // 00a: aload 3
      // 00b: instanceof net/minecraft/network/packet/s2c/play/CloseScreenS2CPacket
      // 00e: ifeq 01b
      // 011: aload 3
      // 012: checkcast net/minecraft/network/packet/s2c/play/CloseScreenS2CPacket
      // 015: astore 2
      // 016: aload 0
      // 017: bipush 0
      // 018: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC Z
      // 01b: aload 1
      // 01c: ldc2_w 6015119845927504
      // 01f: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: instanceof net/minecraft/network/packet/s2c/play/InventoryS2CPacket
      // 027: ifeq 03d
      // 02a: aload 0
      // 02b: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 02e: ldc2_w 5242602761990475
      // 031: invokedynamic x (Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: goto 03d
      // 039: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 03c: athrow
      // 03d: aload 1
      // 03e: ldc2_w 6015119845927504
      // 041: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 3
      // 047: aload 3
      // 048: instanceof net/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket
      // 04b: ifeq 373
      // 04e: aload 3
      // 04f: checkcast net/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket
      // 052: astore 2
      // 053: sipush 31637
      // 056: ldc2_w 6722374032337766561
      // 059: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 05c: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05f: sipush 499
      // 062: ldc2_w 9079288427676070520
      // 065: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 068: iushr
      // 069: sipush 23946
      // 06c: ldc2_w 351441620242345489
      // 06f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 072: iand
      // 073: i2l
      // 074: lsub
      // 075: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 078: sipush 23946
      // 07b: ldc2_w 351441620242345489
      // 07e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 081: iand
      // 082: i2l
      // 083: lsub
      // 084: l2i
      // 085: sipush 23946
      // 088: ldc2_w 351441620242345489
      // 08b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 08e: iand
      // 08f: sipush 499
      // 092: ldc2_w 9079288427676070520
      // 095: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 098: ishl
      // 099: sipush 25413
      // 09c: ldc2_w 2871421260544839789
      // 09f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0a2: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a5: sipush 499
      // 0a8: ldc2_w 9079288427676070520
      // 0ab: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0ae: iushr
      // 0af: sipush 23946
      // 0b2: ldc2_w 351441620242345489
      // 0b5: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0b8: iand
      // 0b9: i2l
      // 0ba: lsub
      // 0bb: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0be: sipush 23946
      // 0c1: ldc2_w 351441620242345489
      // 0c4: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0c7: iand
      // 0c8: i2l
      // 0c9: ladd
      // 0ca: l2i
      // 0cb: sipush 23946
      // 0ce: ldc2_w 351441620242345489
      // 0d1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0d4: iand
      // 0d5: ior
      // 0d6: ldc2_w 3725647825671606
      // 0d9: invokedynamic ß (IJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifeq 373
      // 0e1: aload 2
      // 0e2: ldc2_w 3264875233128073
      // 0e5: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: sipush 22711
      // 0ed: ldc2_w 5612447181044394894
      // 0f0: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 0f3: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f6: sipush 23946
      // 0f9: ldc2_w 351441620242345489
      // 0fc: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 0ff: iand
      // 100: i2l
      // 101: lsub
      // 102: l2i
      // 103: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 106: sipush 499
      // 109: ldc2_w 9079288427676070520
      // 10c: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 10f: iushr
      // 110: sipush 23946
      // 113: ldc2_w 351441620242345489
      // 116: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 119: iand
      // 11a: sipush 23946
      // 11d: ldc2_w 351441620242345489
      // 120: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 123: iand
      // 124: ixor
      // 125: sipush 499
      // 128: ldc2_w 9079288427676070520
      // 12b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 12e: ishl
      // 12f: sipush 8076
      // 132: ldc2_w 6840114277979024572
      // 135: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 138: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13b: sipush 499
      // 13e: ldc2_w 9079288427676070520
      // 141: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 144: iushr
      // 145: sipush 23946
      // 148: ldc2_w 351441620242345489
      // 14b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 14e: iand
      // 14f: i2l
      // 150: lsub
      // 151: l2i
      // 152: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 155: sipush 23946
      // 158: ldc2_w 351441620242345489
      // 15b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 15e: iand
      // 15f: sipush 23946
      // 162: ldc2_w 351441620242345489
      // 165: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 168: iand
      // 169: ixor
      // 16a: ior
      // 16b: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 16e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 171: ldc2_w 4907014921759092
      // 174: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w 3562101403628835
      // 17c: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: iadd
      // 182: if_icmpne 191
      // 185: goto 18c
      // 188: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 18b: athrow
      // 18c: return
      // 18d: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 190: athrow
      // 191: aload 2
      // 192: ldc2_w 3264875233128073
      // 195: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: sipush 26125
      // 19d: ldc2_w 2884182357437355399
      // 1a0: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1a3: sipush 27499
      // 1a6: ldc2_w 8572504548233681147
      // 1a9: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1ac: iushr
      // 1ad: sipush 2712
      // 1b0: ldc2_w 7485742601021815066
      // 1b3: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1b6: iand
      // 1b7: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ba: sipush 17965
      // 1bd: ldc2_w 1041447290420868506
      // 1c0: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1c3: iand
      // 1c4: ixor
      // 1c5: sipush 29840
      // 1c8: ldc2_w 316792751652636433
      // 1cb: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1ce: ishl
      // 1cf: sipush 22490
      // 1d2: ldc2_w 218404057722692693
      // 1d5: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1d8: sipush 499
      // 1db: ldc2_w 9079288427676070520
      // 1de: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1e1: iushr
      // 1e2: sipush 17965
      // 1e5: ldc2_w 1041447290420868506
      // 1e8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1eb: iand
      // 1ec: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ef: sipush 5129
      // 1f2: ldc2_w 5717398999188072374
      // 1f5: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 1f8: iushr
      // 1f9: sipush 17965
      // 1fc: ldc2_w 1041447290420868506
      // 1ff: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 202: iand
      // 203: ixor
      // 204: sipush 499
      // 207: ldc2_w 9079288427676070520
      // 20a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 20d: ishl
      // 20e: ior
      // 20f: sipush 22490
      // 212: ldc2_w 218404057722692693
      // 215: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 218: sipush 5129
      // 21b: ldc2_w 5717398999188072374
      // 21e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 221: iushr
      // 222: sipush 17965
      // 225: ldc2_w 1041447290420868506
      // 228: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 22b: iand
      // 22c: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22f: sipush 499
      // 232: ldc2_w 9079288427676070520
      // 235: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 238: iushr
      // 239: sipush 17965
      // 23c: ldc2_w 1041447290420868506
      // 23f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 242: iand
      // 243: ixor
      // 244: sipush 5129
      // 247: ldc2_w 5717398999188072374
      // 24a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 24d: ishl
      // 24e: ior
      // 24f: sipush 22490
      // 252: ldc2_w 218404057722692693
      // 255: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 258: sipush 17965
      // 25b: ldc2_w 1041447290420868506
      // 25e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 261: iand
      // 262: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 265: sipush 29840
      // 268: ldc2_w 316792751652636433
      // 26b: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 26e: iushr
      // 26f: sipush 17965
      // 272: ldc2_w 1041447290420868506
      // 275: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 278: iand
      // 279: ixor
      // 27a: ior
      // 27b: if_icmplt 2ec
      // 27e: aload 2
      // 27f: ldc2_w 3264875233128073
      // 282: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: sipush 21289
      // 28a: ldc2_w 7516416963092652060
      // 28d: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 290: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 293: sipush 23946
      // 296: ldc2_w 351441620242345489
      // 299: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 29c: iand
      // 29d: i2l
      // 29e: lsub
      // 29f: l2i
      // 2a0: sipush 23946
      // 2a3: ldc2_w 351441620242345489
      // 2a6: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2a9: iand
      // 2aa: sipush 499
      // 2ad: ldc2_w 9079288427676070520
      // 2b0: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2b3: ishl
      // 2b4: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b7: sipush 499
      // 2ba: ldc2_w 9079288427676070520
      // 2bd: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2c0: iushr
      // 2c1: sipush 23946
      // 2c4: ldc2_w 351441620242345489
      // 2c7: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2ca: iand
      // 2cb: i2l
      // 2cc: sipush 5604
      // 2cf: ldc2_w 2131100600214808284
      // 2d2: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 2d5: lsub
      // 2d6: l2i
      // 2d7: sipush 23946
      // 2da: ldc2_w 351441620242345489
      // 2dd: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 2e0: iand
      // 2e1: ior
      // 2e2: if_icmple 2f1
      // 2e5: goto 2ec
      // 2e8: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2eb: athrow
      // 2ec: return
      // 2ed: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2f0: athrow
      // 2f1: aload 0
      // 2f2: aload 2
      // 2f3: ldc2_w 6281771143007524
      // 2f6: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: aload 2
      // 2fc: ldc2_w 3264875233128073
      // 2ff: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: ldc2_w 4779078426186612
      // 307: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: ifne 332
      // 30f: aload 0
      // 310: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 313: aload 2
      // 314: ldc2_w 3264875233128073
      // 317: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w 4996263811102575
      // 31f: invokedynamic ß (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ldc2_w 4558383858281186
      // 327: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: pop
      // 32d: return
      // 32e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 331: athrow
      // 332: aload 0
      // 333: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$cIZ2QRLMfPhWL8xVV5Rtbm1aSo0yWp6il50Bu13CmyzSBn7zVsGUPgESkLsJRn4Z3iEQa50HhRW7r0NhVn5KmJb7gzv6cTKsE Ljava/util/Map;
      // 336: aload 2
      // 337: ldc2_w 3264875233128073
      // 33a: invokedynamic x (Ljava/lang/Object;J)I bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: ldc2_w 4996263811102575
      // 342: invokedynamic ß (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: new me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // 34a: dup
      // 34b: aload 2
      // 34c: ldc2_w 5926877587923207
      // 34f: invokedynamic ß (J)J bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: sipush 5471
      // 357: ldc2_w 6180671977606997603
      // 35a: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 35d: ladd
      // 35e: invokespecial me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.<init> (Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket;J)V
      // 361: ldc2_w 4254188778543162
      // 364: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: pop
      // 36a: aload 1
      // 36b: ldc2_w 6119142971556626
      // 36e: invokedynamic x (Ljava/lang/Object;J)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: aload 1
      // 374: ldc2_w 6015119845927504
      // 377: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: astore 3
      // 37d: aload 3
      // 37e: instanceof net/minecraft/network/packet/s2c/play/EntityStatusS2CPacket
      // 381: ifeq 439
      // 384: aload 3
      // 385: checkcast net/minecraft/network/packet/s2c/play/EntityStatusS2CPacket
      // 388: astore 2
      // 389: aload 2
      // 38a: ldc2_w 4588194069417155
      // 38d: invokedynamic x (Ljava/lang/Object;J)B bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: sipush 32181
      // 395: ldc2_w 8243167587080605184
      // 398: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 39b: sipush 499
      // 39e: ldc2_w 9079288427676070520
      // 3a1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3a4: iushr
      // 3a5: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a8: sipush 23946
      // 3ab: ldc2_w 351441620242345489
      // 3ae: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3b1: iand
      // 3b2: ixor
      // 3b3: sipush 23946
      // 3b6: ldc2_w 351441620242345489
      // 3b9: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3bc: iand
      // 3bd: bipush -1
      // 3be: ixor
      // 3bf: bipush 1
      // 3c0: iadd
      // 3c1: sipush 23946
      // 3c4: ldc2_w 351441620242345489
      // 3c7: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3ca: iand
      // 3cb: sipush 499
      // 3ce: ldc2_w 9079288427676070520
      // 3d1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3d4: ishl
      // 3d5: sipush 13498
      // 3d8: ldc2_w 6192135965252405000
      // 3db: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3de: sipush 23946
      // 3e1: ldc2_w 351441620242345489
      // 3e4: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3e7: iand
      // 3e8: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3eb: sipush 499
      // 3ee: ldc2_w 9079288427676070520
      // 3f1: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3f4: iushr
      // 3f5: sipush 23946
      // 3f8: ldc2_w 351441620242345489
      // 3fb: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 3fe: iand
      // 3ff: ixor
      // 400: sipush 23946
      // 403: ldc2_w 351441620242345489
      // 406: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 409: iand
      // 40a: ior
      // 40b: if_icmpne 439
      // 40e: aload 2
      // 40f: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 412: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 415: ldc2_w 3223834455956094
      // 418: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 420: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 423: if_acmpne 439
      // 426: goto 42d
      // 429: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 42c: athrow
      // 42d: aload 0
      // 42e: bipush 1
      // 42f: putfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$D8CogLCQLiwhQZGI9LS9QzzgCVxyz4HkFzXRZ1jaZhNsNsvbO3cNhd6VtTi8DPQ8brodRbORP8aOnemvyfsps36EH0T9aeGZw Z
      // 432: goto 439
      // 435: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 438: athrow
      // 439: return
   }

   public static String m$$nQZssG57laT2DILsOQIjYHW6oz7lXbPNC3CVWUh9gpNaUXgjL4DF8kayBja3hTOVUrQChOr6zVgIL5cBbPRNHj9xYi3KssNP8(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-57, -65, -82, 55, 88, -90, -34, 95, -81, 54, -46, 125};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$zqZ6ERKL8aNGtzuf4dz8cXvw1rv61SI8tVP4RFCtUjd1oOwgjk4FRksEeuka79ESNZP2gjSkdVXIgTFoS1Tpsem3IMKZ4Ul4q(int var1) {
      return this.m$$D8CogLCQLiwhQZGI9LS9QzzgCVxyz4HkFzXRZ1jaZhNsNsvbO3cNhd6VtTi8DPQ8brodRbORP8aOnemvyfsps36EH0T9aeGZw;
   }

   public void m$$2ZPCnwQXfnx1MxiuUcO0rMpTU3o25KcSoagG8rGkXenR8pJNqZZrMvQfMUUM26cY0nuk8Q1rdWChwiecr5xoS2Ao7E9CApQ3F(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: sipush 14996
      // 03: ldc2_w 1704914375592102334
      // 06: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 09: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c: sipush 1483
      // 0f: ldc2_w 8088268738920248950
      // 12: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 15: ishl
      // 16: i2l
      // 17: lxor
      // 18: iload 1
      // 19: sipush 5129
      // 1c: ldc2_w 5717398999188072374
      // 1f: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 22: iushr
      // 23: i2l
      // 24: lxor
      // 25: l2i
      // 26: ldc2_w 3725647825671606
      // 29: invokedynamic ß (IJ)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifeq 98
      // 31: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw Lme/mioclient/m$$rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV;
      // 34: ldc2_w 3746716513499994
      // 37: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifne 98
      // 3f: goto 46
      // 42: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 45: athrow
      // 46: aload 0
      // 47: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$lieVs0d6iYwBBqkFfDv4debYm2u3mYPUIEq6CjGhbDxZomqrfBgHOa7xVIwIScczsSN89n0NK2W0XAU9znyOXbAjKq9G76thK Z
      // 4a: ifne 98
      // 4d: goto 54
      // 50: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 53: athrow
      // 54: aload 0
      // 55: getfield me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.m$$Bn6qQgFqPhYU76vE9YcEBTObCun0ptBzBmgsuPBGJMNjoy5tfgg7Anlr8rJZKJfSiKkyoIqYLnDCuH8io8NVbn6tpHDtmbGOD Z
      // 58: ifeq 98
      // 5b: goto 62
      // 5e: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 61: athrow
      // 62: aload 0
      // 63: sipush 18273
      // 66: ldc2_w 1676082586366391379
      // 69: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.b (IJ)J
      // 6c: getstatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6f: sipush 5129
      // 72: ldc2_w 5717398999188072374
      // 75: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 78: ishl
      // 79: i2l
      // 7a: lxor
      // 7b: iload 1
      // 7c: sipush 5129
      // 7f: ldc2_w 5717398999188072374
      // 82: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (IJ)I
      // 85: iushr
      // 86: i2l
      // 87: lxor
      // 88: l2i
      // 89: ldc2_w 5155704913303254
      // 8c: invokedynamic x (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: goto 98
      // 94: invokestatic me/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 97: athrow
      // 98: return
   }
}
