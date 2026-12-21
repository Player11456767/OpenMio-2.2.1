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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import me.mioclient.m..43wfQYszulyyNTzK3VINVNtiSYdb12hWbPYPo3VUp64PqBSD7edhCyDxJzKUttQvnKjkvDkhhMwjk8dLpdjc0NJk1kpzDPuLp;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..GaQVh8h3M2jkViVsHncVRsxLo5hklicn348yniYlmmkTzJ3bwPnOip66sXH2R5HYEPIM4QinqqyunNM3zUuxEDYbKOXQ6LDDl;
import me.mioclient.m..JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.m..wcqY45BMnMuQggDRpZkg5JTmcoWfsq8CUVp1Z236E4JreNIM2dIqPLxB5HtAK7MVS0BkZJPrAZtun3HjpKA35J5ZqikbmdPZ0;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.mixin.m..g9iom1a5HxHr7ggP82zPej9ccxFBC5tHDRCJ4J2vHzchDHZz5H1ChLuJNqubkT3Xm7KpcwOUHNOoUdGempREUUQAASW2kKB3T;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkLoadDistanceS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public class m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$ibPIZQiZHCc9JDYtg1mKxvtglGEiF3nQG7qBxxMjiQCbVABIwLGc95w4F26FbI1kU8ZMHnxHueeEkpUU2vi0R7PgW6USVh27s;
   public final List m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7 = a<"Â">(
      new ArrayList(), 5805035045206512L
   );
   public final Map m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG = a<"Â">(
      new HashMap(), 5860720370437919L
   );
   public final Set m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr = a<"Â">(
      new HashSet(), 4409648757900690L
   );
   public final Set m$$RZmVG2b0Yj5DlnfUARtV9yaEacyFbA8FhA6ww7XZX5qKi1sbNVjn40lXLwnLJVKaW8GMkD5jFuY5BQQ43I7xeDkNXPSBkXrLw = a<"Â">(
      new HashSet(), 4409648757900690L
   );
   public final Map m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4 = a<"Â">(
      new HashMap(), 5860720370437919L
   );
   public BlockPos unconfirmedBreak = null;
   public ItemStack m$$15fQxNufl5GQiBAMSMhHP7BkqfLmUkTAUMnewveCnv9zrlaBd6jiPm6eq1CzK3NqVj5oqQfI0kB4hQzXoUF4LOe9K4mmObqxk;
   public ItemStack m$$TI9m4hNZ1C1ECTBJUaqGxsaM16ElYSopwDPLX1YwjL1ilCZiIprjCd6wf9uZo3AxIDXDHdon72GIZt4mgPiKkJ9X8weQxAGse;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$tFdbMP1FERAJE4dZTlXOhaZbFl29DxEIWmr494WvoXoBQvspZwT8PYSUBT13WzaNeXiNglfTHlWHtNy9ca3U4waSUPL3nDu9g = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   public int m$$EoksMBDSsX3uOwxD469ePyaPHvv9nNTjavuEEVZ4edZJjDDDiml8KBeaE8icLtjprmGAQsxaxIujvRO910liDURjPxKK2IwPC;
   public int m$$K5Env6wYVsU1eNz99fvHBldipuyx1coLDPyoe5KaQkmZc7TXi8uBRAnWCuhfbbRiUjY4m0yagZS1wUiNqrG7RAzr91ENlHvfv;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[143];
   public static final String[] h = new String[143];

   public m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg() {
      a<"F">(m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg, this, 9022631476131769L);
   }

   static {
      a();
      long var8 = 4246328865956097049L;
      long[] var14 = new long[62];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"1gT9aCcbsEpYBZHzdtS9",848641712>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"U6eMY3Xn16v42QrHnBNR",1364729130>()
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
                     d = new Integer[62];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        9003, 8222602556774391034L
                     );
                     long var0 = 6720560763272934266L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"0SCiaX7lYFNmdFXLqf2f",1040102758>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"lJQNBDk01JM8sP6G7Jdp",334462124>()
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
                                    f = new Long[7];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Â">(
                                       b(15679, 1914919416149317871L), 9534370210921427L
                                    );
                                    m$$ibPIZQiZHCc9JDYtg1mKxvtglGEiF3nQG7qBxxMjiQCbVABIwLGc95w4F26FbI1kU8ZMHnxHueeEkpUU2vi0R7PgW6USVh27s = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"tifiDLIRcKVp7ConSLyb",1330755061>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"FRbFjKbOg2d6V3T7Gwy8",575498443>()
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

                  var13 = (var12 = (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"XAwPwWyGPPkwHwJiBhuz",569380476>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW<"bsz0EDBrtBA2EhAS93fb",1737906349>()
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
      int var3 = (var0 ^ (int)var1 ^ 9685) & 32767;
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
               var10 = b(106825260465473L);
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
               var21 = b(106825260465473L);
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
               var21 = b(106825260465473L);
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
               case 0 -> 35;
               case 1 -> 11;
               case 2 -> 24;
               case 3 -> 48;
               case 4 -> 19;
               case 5 -> 43;
               case 6 -> 59;
               case 7 -> 3;
               case 8 -> 41;
               case 9 -> 25;
               case 10 -> 47;
               case 11 -> 10;
               case 12 -> 34;
               case 13 -> 33;
               case 14 -> 55;
               case 15 -> 61;
               case 16 -> 17;
               case 17 -> 22;
               case 18 -> 2;
               case 19 -> 9;
               case 20 -> 18;
               case 21 -> 13;
               case 22 -> 38;
               case 23 -> 40;
               case 24 -> 63;
               case 25 -> 39;
               case 26 -> 14;
               case 27 -> 30;
               case 28 -> 57;
               case 29 -> 0;
               case 30 -> 37;
               case 31 -> 62;
               case 32 -> 6;
               case 33 -> 12;
               case 34 -> 44;
               case 35 -> 32;
               case 36 -> 23;
               case 37 -> 21;
               case 38 -> 45;
               case 39 -> 4;
               case 40 -> 15;
               case 41 -> 53;
               case 42 -> 29;
               case 43 -> 56;
               case 44 -> 54;
               case 45 -> 7;
               case 46 -> 20;
               case 47 -> 49;
               case 48 -> 8;
               case 49 -> 28;
               case 50 -> 16;
               case 51 -> 26;
               case 52 -> 1;
               case 53 -> 42;
               case 54 -> 27;
               case 55 -> 50;
               case 56 -> 58;
               case 57 -> 36;
               case 58 -> 5;
               case 59 -> 60;
               case 60 -> 31;
               case 61 -> 46;
               case 62 -> 51;
               default -> 52;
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static void a() {
      g[0] = "i\u0005o\u000fwlw\ru@\u0014xs";
      g[1] = "\f%8q\u0015n\u0007*)>t`\f!-d";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "\u0012A#2\u0012_\u001cHd:\u0015DQI){O\u0003\bB\\\u0006\bJ\nHt&5d\u0005o>\t2~)jy6(i\u001bF<m\u0013g\u001dtT\u000f\u0014\u0003)q}iO`\u000ef^\u001bLU\u001bLN&?H5^F\n\u000fD.Rc\u0014\u0011[\t`f7\u0013}\bNfg\u001f|\u000f@g<K~5O<4\u000bJ;tx\u0013\u000b";
      g[4] = ")wjb9\u0015)w}>5\u001a3<} 5\u000f4M,\u007fgD";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "v\u001dq'l\fh\u0015kh\u0011\u001ch";
      g[7] = "c0?x}\u0010c0($q\u001fy{(:q\n~\n|d K";
      g[8] = void.class;
      h[8] = "java/lang/Void";
      g[9] = "]`SS`\u0013ChI\u001c\u0002\u000fDu";
      g[10] = "\u0001i\u007fD+\u001e\nfn\u000bA\u001d\u001eje@";
      g[11] = long.class;
      h[11] = "java/lang/Long";
      g[12] = double.class;
      h[12] = "java/lang/Double";
      g[13] = "\fZa\u001dG\u0015\fZvAK\u001a\u0016\u0011v_K\u000f\u0011`\"\u0007\u001c";
      g[14] = "UXHR;\u000eUX_\u000e7\u0001O\u0013_\u00107\u0014Hb\u000eOnU";
      g[15] = ">_>\u0004Ak0Vy\fFp}W4Mx<?`$'eR7Mx?\u0011Qaia\u000fIJ8Re\u001e{W$}APM])\u0003#YDg&\n$,~h&H\u007f?Rk\u0015{d3}e'{X\u0005\u001bo\u0012hD\u0011OQbC}\\l}\u0010j\\\\cP6iE;Gh\u000b\u0003|Zn<9\r&\u0013O";
      g[16] = "\u001d`?6w\u0000\u001d`(j{\u000f\u0007+(t{\u001a\u0000Z}+,";
      g[17] = " \u0014b\t:h>\u001cxF]i/\u0007u\u001c{o";
      g[18] = "_3{\u0004\u001ewQ:<\f\u0019l\u001c;qM$a|$l*O|e'\u001f\u000eANV4\u001d%@sk0\u0003\u0004!oU:\u0006(\u000fRf5&P\u001b[F\u0019\u0018\\Ar~dmY0Uf/\u001c\fBQ[od\n'QJ\u0006d=\u0001Ka\u0012\u001d\u000e\u0012zJ\u0013\u0016\u001d\u001chC7\u0012XET\u0000\u001f\u000f\\\u001bqy\u0006\u001c3\u0011";
      g[19] = "\u0018(VE\u0007,\u0018(A\u0019\u000b#\u0002cA\u0007\u000b6\u0005\u0012\u0010]Ru";
      g[20] = "Bo,'Z\u001fBo;{V\u0010X$;eV\u0005_Un:\u000f";
      g[21] = "eVq!F[{^kn\u000e[aTs)\u0007@!gu%\fGlVs%";
      g[22] = "}|P\b24ctJGQ g9c\u0007h3n";
      g[23] = "\u001ewR>gB\u0010~\u00156`Y]\u007fXwkW+}\u001b0|`Cj\u0012\u001eexF+\u001b\u0005eI\"^\u000e\u0012vw\u0011 \u0006f6I'J\u0016\u0018EtCE\u0019g:w\u000bw\u0004>E~\u0014S)cXN\u0004|O>kc a9\nIaBtE9`k\u0014k3\u0018o\u007fABEazL<JK\u001bv}\u0016UN\u0012t";
      g[24] = "O\u0016M]\u000f|Q\u001eW\u0012bfI\u001b^_U`J\u0019";
      g[25] = "\t\roTNU\u0002\u0002~\u001b3@\u0010\u0018|X";
      g[26] = "\u0019o\u0010H91\u0017fW@>*Zg\u001a\u0001\b$\u0006R|T\u001b\u000f\u0005D\fo>n3DxF>7<kQ\u001d n\u0007hlI3\t\u0007_\u000fUd\u001f\"Ztg\u001d\u0014\u0003[YU7\u0017&CpJ;,\u0003XP`\u0000\u001d\u0006I\fQ&2=]Pv\u0003\u0014CGw\u001c\u0000kAX\u0006W\u0007,<@\\Lg7\u001edOv*";
      g[27] = "EpJ{\u0015)Ep]'\u0019&_;]9\u00193XJ\u000fbAy";
      g[28] = "LLjpu\u0019LL},y\u0016V\u0007}2y\u0003Qv-g.E";
      g[29] = "D>y/}VD>nsqY^unmqLY\u0004?2%\u000f";
      g[30] = "I\u0002o\rZ\u0000I\u0002xQV\u000fSIxOV\u001aT8*\u0014\u000e[";
      g[31] = "\u001bg\u001ae_B\u0015n]mXYXo\u0010,\\y\u0010{d;t`7RWddD4UN}fG0TxY\u0001\u0019\u001cxrfxU\u0018wRpbz\u001c6SE|\\,:\u0000@d{ Lm^~y\u001fKNFDKGj{iEX\u0015kC\u007f{\u001a1T\u0003MzL\u001ds\u0006byh\u0003fvnof\u001aC{fp";
      g[32] = "T\u0015\n\u0002\f\u0018T\u0015\u001d^\u0000\u0017N^\u001d@\u0000\u0002I/L\u0019XG";
      g[33] = "wp([\f\nwp?\u0007\u0000\u0005m;?\u0019\u0000\u0010jJnMYV";
      g[34] = "R\u0011(\u000eyDR\u0011?RuKHZ?Lu^O+m\u0012\"\u0015";
      g[35] = "(bL<\rf(b[`\u0001i2)[~\u0001|5X\n T7";
      g[36] = "c}4ch\u0007c}#?d\by6#!d\u001d~Gqz1Y";
      g[37] = "\u0006'\u000f*$)\u0006'\u0018v(&\u001cl\u0018h(3\u001b\u001dI7q";
      g[38] = "\u0018z\u0018\u0006D*\u0016s_\u000eC1[r\u0012O{\u0006=oc%x\u0012\"[u\u0002I\u0013=&z,h\u00022f\u0005\b\u001av\u0002T_\u001cB/\"Kd\u001aJs7uS*N2\u0005s]\u001c\u001cp\u001dY\u0007\u001b_wLw\u000e\u000ef7>GAX|$\u001e)F\u0019\u001d}\u0014*Z&\u0018\n3[P>\u0019\f#I{,b$\u0000-f?^";
      g[39] = "&i\u007f\f\"C&ihP.L<\"hN.Y;S:\u001b}\u0018";
      g[40] = "t/\nh\u001e\u0004t/\u001d4\u0012\u000bnd\u001d*\u0012\u001ei\u0015LpF";
      g[41] = "\u001bE\u0005Zf9\u0015LBRa\"XM\u000f\u0013H7'vC\u000fge;\u0012A\\Y? ScYl\u0000$SS{`c\u001eKG^l8E\u0014\u0013Na?/LFZd\u0002\fj\u0018Ux\u0006\u0018oBG9`\u0005xc\u0005]c>yngF\u001bBqBY~'\u000fUEyBe\fu^OJ\u0012/B`xW\u0007@losc";
      g[42] = "lL\u0005\u001f$0bEB\u0017#+/D\u000fV|+UCi\u0015'=Hsa*\u0006hENB\u001e&/pn^?u=U`e\u0005\u001a'9JE'\u0004\u00157Cd+)0T\u0010j:\u0003\b2Zm\u0018\nf9g\u001f<&:3C}E}/eE@\u0016x\u001cCY\u001b=+\u0006V\u001d{*4-m_H\u000b\u0001jLN\u007f\u0018\n";
      g[43] = "!\f`B\n0*\u0003q\rg0*\u001ee";
      g[44] = "1 {UX)1 l\tT&+kl\u0017T3,\u001a=N\f";
      g[45] = "a\u00045o>Oo\rrg9T\"\f?&6qY\u0013uJ0q81.o\u0002Nd\tBe RI\u0013^X\u001eVDX_N>w<3iW>\u0013z*-x1v?+K0\u0015E82+X\u001ffc6(G<lY(\u007fe\u0016a^\u0014k4\u0000He/jq\u0005omSyv:tiYcscQdUjJ:";
      g[46] = "6-EV7[(%_\u0019ZA0 VTmG3\"@";
      g[47] = "2J\u001d#\"S<CZ+%HqB\u0017jzK&dt\u0016\u0004l>Ce\u0016}Q\u0019gg\u0002\r\u0004+wc#<YiK^\b|s\u0005|V\b$x\u000bCB;\u0001\u000f\u0006IA\u000b\u000em)\u001bz\u0002-jh]e\f\u001fl0ze\u0017.];z|\u0007-\u000b9\u001bf7$\n\u0007j^:\u001b\u0004\u000f\u007fkv\u0007\u000b4\u0018p7\u0003";
      g[48] = "\u0005Rse\u001d\u0014\u000e]b*z\u0016\u001bVbaA";
      g[49] = "[G!\u000er\u0016UNf\u0006u\r\u0018O+Gv\u001e\\\u0015c,\\\u0013TL_\b|<{Cm\"~\u0015~V^+s\u0015xqD\u000e/\u000bt\u0015j\u0013K\u0016QHI\u0005v\u0011Uf\\\u0012.=YJ95H@\u000efa0#\u0013AvzT}H\u000f\u0013K\fRMC\u0014}\u0007s\nEZ~\u001bO\u001fC`A\u0012C\u0000\u007fAf%.";
      g[50] = "\u001dS\u0012\u0013\u001b\u0019\u0016\\\u0003\\w\u001a\u0018^\u0001\u0013[";
      g[51] = "%[u\u0015-Z%[bI!U?\u0010bW!@8a3\rs\u0004";
      g[52] = "a#'X,\u001c\u007f+=\u0017d\u001ce!%Pm\u0007%\u00008zm\u0007x7<\\p";
      g[53] = "g/L^6\u0019g/[\u0002:\u0016}d[\u001c:\u0003z\u0015\nFiF";
      g[54] = "\u000f<Wy\u0000 \u000f<@%\f/\u0015w@;\f:\u0012\u0006\u0017eZz";
      g[55] = "aC\u0016\u001b|\u001faC\u0001Gp\u0010{\b\u0001Yp\u0005|yP\u0003&N";
      g[56] = ";@k<%r;J67E){@('9/}-81~(iLc,5\"\u0007";
      g[57] = "`X&ew?`\\7iMk<N,2!Yl\u0002vdMv#Lt1v3l@wU";
      g[58] = "LM\r9\b\u001fHT\txb\u000b\u0015C\u0018db]\bU\u00133\u0005\n\u0003HR\t";
      g[59] = "@i\u001c^C\u0001Xh\u0010L2\u001d\u0006|+J~Coh\u001b]\r?i\u0014=\u001eUD\u0014*\u0015hN [`\u0019br%u3 \\r\u0019[53aH1Q`#S\r1I\u0001\bB@\u0014h+\u0013rwG@0\u0014z\b(f\u0012 ZK\u0003ko \u007f\u007f\"o\u000f\u000bN\t5q\u0019\u0018|y\nx\u0002#fC\nD\u000e'#\b\n\u0011!\u0002IP\n\u0016>y\u0018M\u0004A<\u0012DNGZPDZC\b\u00107\u0013Q^I*";
      g[60] = "3-\u000b\u0011Q&\u007fk\u0017]=,c9;\u0018\u0002\u00135/\u0001N_\u0013$p;i\u0003\u0010/M\u0014pF-\u001fS!n@'0i#Ar\u000b\u0000%:rV)\u000e[4Ib9+.\u0006e]\u000euD4ZF\u00004S/~| \u0015^\u000fFB\u0018\u0010h\u0007fl&\u0010yX]p4p+ L@\t(W*_v-uU\u0005 F 6r\n\u0019Xy+lf\u001dD8?/\u0001JO%~\u0015";
      g[61] = "\u0004<\u00138\u0000X@>[*\\hXhV:X\u0004j<\u0013a\u0007Y=?XaN\u0013WgXfQh";
      g[62] = "C\f- \u001d\u0012GMsgf\u0006MV\"}\u001c\u001aZQ;p\n&QLI!\u000bDNPs!\u0001\u0019E0up_\u000f\\\nuz\u0002\u0004<";
      g[63] = "Z\u0010}$\fdDQ!tu3Y\u001c\u0007p\u0004\\\rY:#\b<D\u0006. u";
      g[64] = "it571hjk6b\f|\u007f8>>|^\u0017K\u0006>m]#z \rUZ\u000eteb]r+U.jCZ\u0018e\u00018K >keifY\u000fW\u0007\u000f\\U\u001ajc\u000f<V,J;\u001dHH#_7\u001crA7[\u001e\u0002BS+)\f\nSu9D\u00152q_9h\u00020j[h*:\u0013iD\u0013^5R7f/\u007f09keld\\h~\"\"o60~%=\u0014";
      g[65] = "N|\t\u0003g>\u0016oRT\u0005+Eb\r\u000ei\u0019\u0011$PU;NNf\u0013\u0012g!Wb\n\u0015\u0005";
      g[66] = "(\u00190O|\u00019J0ML\u0004)TlN 6x\u00150\u0016pa~\u0010q\u0014>\u0004+Ra\u0014L";
      g[67] = "5n\u001c.2< (\u0016(O6e}HG!\u001e62\tg\u000f\u001f6\u0018\u0015x\t-,l8g\u0002?*=&h\u0004\nw1\u000e*\n\f\u0005\u0001\u0014k~##(\u000el(.\u0003\u001e\u0016},k;\u001bIk5>\u0002\u0001,O\u0001\u001a,j;+s\u0019\u0004\u0003\u001a}pi9.\u000ee\r\n\u000e\u001b;X)n\b\u000fKs\n\u001e\"j\u000f\u0017t,5:\u001a|(/v!vv!i+*\u001dh4n7Q";
      g[68] = "t\u001d\u0010\u0000>\u001ed\u001fI\u0003\u0002\u001a7\u000en\u000bK\u0013|]rQp\u0018xCi\u0002{>j\u001ee=k\u000fC\u001b\u001f,h\u0001#h]\fL6^S\u0019(_A&ZJ\u0017|Eea\u001b\u0015[BI\u001bf4x3WOl#l3$rj4FBiL\u001bS2:AIrRH.K\u001f\u0018SOAek\u007f\u0006X@RI\u0019l9\u0000gIL\u0007e\u0003$R S}\u0006#@_\u0000r\u0012v\"";
      g[69] = "\bR~\u0004\u0006\u0005\u0003\u0014\"\u0001}QO\u0005{\u0005\u0013v\u0011cwS3K pM LN\u001ehe\u000b\u001c\t2pq10K2SR!<z\u0018\u0014wW WYSv^BJ\u0012\u0013 \u001e\u001fQ\u001fG,?D_!gp?\u0001_\u0011ex.\u0004_\u0001Ft\"\u001e]\u0019o@<3\u000b\u0003Kz)\r\f \u0011'#-TRq{nGFXXf\u0004\u001fF_G\u001dU\u0002H\bEv\t\u0001\u000b\u0013)'V\u0000\t\u0011Lr\u0014\u0010\tc";
      g[70] = "^0\u007f];\u0005U6tWG\\^'x[+n\u0003`)\u0004GD\u0002'rS=DP&g<?KMc|\u0007z\u0004A`\u0018Q BR`u^{@][&B)IV4c\u0007!G3";
      g[71] = "Pv\rpa[A%\rrQ^Q;Qq=l\u0006y\u000b/l;\u0006\u007fL+#^S=\\+Q";
      g[72] = "WehkG#Gg1h{'\u0014v\u0019`\u0002\u0010Tg37\u001f\"b\u0019\u0002b\u0001\u0003I\u001e'u2\tq+2e\u000b-af\"W&\u001eD\u0003eA\u001d:\u0002\u0003\u0014:#>\u0005+\u0019N7&Wf\u0005<4=\\\u0016\u0015L1\u0007i?`{\u0002)\u00065>X4\u001eq!\nx\"3d\u0017<dB'i\u0017\u0005B'\u0006\b\u0014\u0006\u0007@=D14l\u001c>\u0007*X`\u001c)@%f}\u001e9JZ";
      g[73] = "W\u0012\u0010\u0018N\\\u0012W\u0018\u0016+R\u0015\u0001\u0004\u0001WT\u0013l\u0014\u0017\u0010S\u0007\rO\n[Yi";
      g[74] = "7p\u0015JM[op\u0012U6T`~N\\Zf43\u0011\u0004\u000f1dkGW\u0007\u000f1hS\u00056\u0001r`^TG[l=G;\f\tp?\\^YK`?.";
      g[75] = "@\u001b\u0010q'\\Y\u0006N!\u001bBO\u001bN{wp\u001bX\u0011#$'\u0018\u0015\u0015m`M@\u0015\u0012r\u001b";
      g[76] = "f\\\u0016F'kt\r\u0001\b\u001es{B\u0016Med\\M\u0007Ze\t-C\u0007\\rbq@DG\u001e2i@\u0010[unj\u0003\u000b7";
      g[77] = "\u0001e?&)J\u0002z<s\u0014^\u0017)n\u000e}^[B\u001c\u0000S\u0006\u0000oi\rHz]~\u001b\u0000]Jjj\u0019\fo\u0002]i\u0006yMB@d;8H\u0005\u0003x\u0014*k|\u0007f6<nxG[.\nVPIu<--KQ4\u0015\rzkrc\u0006!{JAf7'{|aT\u0004\u000fma_U,2d_\u0001@\u0011C/DGn:(sG\u0004uVy,F\u0006w3,nV\u0006\u0005";
      g[78] = "\u0005r(G\nnY2\"E]\u0016W/$Td'\fHzSO}P#&P\ff<";
      g[79] = "dI$\u001c6! Kl\u000ej\u00118\u001da\u001en}\nI$E1!]\u001c,Bo!=\r\u007fBm\u0011";
      g[80] = "\u007f\u0010y?\r~lU.n=p*F%K|.\\TCdQ,<R[L`YE\tYB\u0000/g'Z\u007fcHC\toCa|A7ztVzv\u0006yR`*>4tURttUDKX-D7qdzD:\u0018WsAvx[Wl\u0004.|P&c\u0006i6[WK\u007fw\\ sR\u0002J_5U\u000f\u0006jz\u0001rdZi9\u001a\u001e5\u0005h;\u0018{`Gx;j";
      g[81] = "\u007f\u001fg^6M3Y{\u0012ZG/\u000bZ)e\u0012eag=8z_JZ>fef|X\u0006\u0006Z3}L\u001e;\u001a`I7!jhM\u001aKU\u001efsnC>\u0014n``0\u00140A@xL\u0004dA:\u0016M\u0017$P|Gz\u0003aejW3\u0003\u0006icI7\u00028[O@q^bH9ds1>{YI5o`P8Vq\u00058P?I\n";
      g[82] = "\u0007h6-\u001c\u000b\u0003)hjg\u001f\t29p\u001d\u0003\u001e5 }\u000b \u0019/.\u0010Y\u001a\u0016$7\u007f\u001c_\u001e*R.\u0019\n\b1=k\\\u0002\u0006T";
      g[83] = "?\u00071\u000fny;FoH\u0015m1]>Roq&Z'_yS)CU\tzw-\u0006+Qez@\u0000:Sx+>X%^\u0015";
      g[84] = "2dLTKz(!\u0017\n7r>g\u001d\t[@l*E_7t.zE\u0004\\)*&\rn";
      g[85] = "\u0015\u001bGb\u000fS\b\u0019Whp\b\u001f\u0000L}\u001c:CA\u0012&p\u0001C@J*\u0010\u0010\u0010@H\u001a";
      g[86] = "y\u0015s C6\"\b8*-1~\u001a4@\u0014nmT5 ]1yWH";
      g[87] = "\u0001w\u0015\u0018k\u0015\u0019v\u0019\n\u001a\tGb\u000b<e&[\u0001\u0016YA\u0017/rN\t]V66\u0011Yk&/\u001f(.|/4\t\u0014\"s7$4\u0000&p\u0013\"w*:s-\n$6\u0014`\nU\t+\u0004}1 tH\nX\u0016)\u0017H%`\u0003\u0005\u001c!\\|/:#O\u001aB\u0013\u0015\u0001\"YsR\f\u001cK\bX&+pAe!\u0013\u0017%\u001c\u000e}\u0010T>pXc\u001d\u001bt\u0017\u000fh\u0000ZN";
      g[88] = "iY\u0012V{Om@\u0016\u0017\u0011U9L\u001c\u0001}gh\tMZ+0oO\u0000\r}[3LC\u0016\u0011";
      g[89] = "\u0004;K(OMQ.U)rF\\7ZX\u0013^@\rR^\u0015_Q5X\u0012M]BiWm\u001eRV<5\"\r@K>Dx\u0013\u001dRQ";
      g[90] = "+@S+:pn\u0005[%_vyRt?;\u001fu\u0006\u0007?:m/\u0004E6_%-C\u0000):poS\u0000[";
      g[91] = "\u001c\u0004d\u0006$\u001b\u001c\u0000u\n\u001eO@\u0012nQr}\u0017R3\u000f#*\u0017\u001c5Ge@O\u001c2X\u001e";
      g[92] = "W\u00119..\u0012G\u0013`-\u0012\u0016\u0014\u0002t9t\u0001Vvd\u001d]\u0002\u0006O@$+\u000e`lM\u0018,.WUK\u001cr\u001d\u0003\u001eN\u0018nJ\\vM/+JRKo\u001e~\faBQ)w#\u0003B5}Y3zOp,U\u0013fee?-Hb\u001eP\u000ev\u0003iMP\u001bq*tMt2^NqUp\u001dkM]tfBu\u0014SVv|h\u0016C\\\tym\u000fSBb%nLH.f}\"\u001f\u0004Ov\u007f{\u001c8";
      g[93] = "O=6n\u0004W\u0017\";\u0003TO\b(&XTUtn::KINn0g@)";
      g[94] = "\u0013F\u0012`7\tTZOwX\u0007\u0003Z\u0010v45W\u001eO*X\u0019\u0007_\u0017}a\u0007^B\t\u0011";
      g[95] = "L'a\u001c\u0018yH>e]rc\u001c2oK\u001eQMw>\u0017M\u0006L'a\u001c\u0018yH>e]r";
      g[96] = "\u0014oDhNo\u0014kUdt;HyN?\u0018\t\u001b=\u0011it?Z4\u0014$\u0019%\u001foJX";
      g[97] = "Q+?b\u0014jKnd<hb](n?\u0004P\u000fe0`h=\b)3*\rhJ93X";
      g[98] = "\r\u0019}\u0007KcU\u0006pj\u000e`Jv%S\b#K\u0016l\f\u001c 6O%\u0014H`V\u0006z\u0000K\u001d\u000fObT\u000b}F\u0010vWv";
      g[99] = "`:lq+\u0018`01zKX122}&c2W8d0Cg:7?2L\\mm~vP98/nv\"";
      g[100] = "=U:F\u0018\n%T6Ti\u0016{@\u0018\n7\u001f8\u0013\u0004\n\u0016#\u00144d^\u000f0\u0005U\u001cW;.\t\u001ene\u0016\u0011l(3Q7\u000f473Z\u0013\u0014\u0011'a\u00019\u0015k)\u0001\u000b\u001b=\n\b\rU\u0002.77\u0001_#6'<\u0007\u000b&\u001e(\u0007bi\nB\u001a'>Z\b6<3\u0002F6\u0013,\b\u0005\n\u0006\u0003\u00112\u0007;\u000f\u000b)\u0017=T\u0016\u000f0\u0010_Z\u0016Bm\u00102@S\u00193l";
      g[101] = "\u000b\u0005:lt\u001dS\u001a7\u0001\"\u0004V\u00162`/\u0018s\u0007*\u0001pZNT&a9\u0005ZW[;q\u001e\r\u0018>n3\u000e\rj";
      g[102] = "0X\u000b%iku\u001d\u0003+\fmbJel5z0[\u0005%jn3&_mq9|C\n/a9\u000e";
      g[103] = "}6\u0005\"\t\f~)\u0006w4\u0018kz\t\f\u0005\u0011&$\u0003\u001f\u000e\u0004!\f\u001e;\u0004:?4\u0002\u0006y=&i1\u001d\u000f\u0002)\u001cT.u\f.\u001a\b\u0018J\u001d&f\u0002?ED%m\u000f\u000e\t=\u001c\f5\u0006~0\u0000\u001c\u0001-[%\u00019(\u001dJ\u00029h\u0002\u0019k=>\u0017\t\u0000N\"\b<)~M4\u0015\u0019\u0015 Y:-3.G\u000e\u000f|'\u0017-V\u000f{8l|K\u0001,:\u0007 HB7VV']\u0018z'U8^MG";
      g[104] = "Mr\u000f/yq\u0015m\u0002B>b\u0013z\u0010/D6OcP?$\u007f\u0010wSB}6\b#\u0013\"4i\u001c n";
      g[105] = "0ER\\\u0012#&X\\\u0003cv/^U\u0000\u000fDy\u001a\u000b]Z\u0013{\u001a\t\u0002\u000e- CZ\\\u0007\u0013\u007f[D\u0017Yt(PYVc";
      g[106] = "\u0001\b\u0013'd\\\u0010[\u0013%TY\u0000EO&8kW\u0007\u0015xd<\u0017SC|8P\rTJ-T\u0006\u001f\u0002^:>^\u001f\u0005AA/U\u0014^Cx1\f\t@/";
      g[107] = "=\u001buQ\u00163#\u000erMm\"1\u000e\"Omc#\t$_\u0006? J?3P!-\u0005uT\u0007*0DO";
      g[108] = "\u0000;:\u000bhK\u000b}f\u000e\u0013\u001fGl\u00131y?\u0013'\u001e'y\u001a+\n;^y(\u0000<\u0016YQ\u001c\n-\u001f_PK2?b\b^6\"x\u000b\u001di\u0018:2b%t+-<e1k> )<*L\n'\u00198\u0000a\u001d,\u00068<W1\u0016==1\\\u00162\u00125^Z9\f0\u0010+C\u0016\u000f\u0019!\u0011y4\u0007 \u0017a(\u0005\u0017+5\nt\u0006T0Y_m\u0014\u001b%6\u001a(\u001c\u0015@";
      g[109] = "Y9B\u000eMlZ&A[pxOu[SNDS\u0019f2\u000bb=\u0002J(\u001e'\\\bi\t6Q)\u0013\u0012-\ne/\u0006@\u0012-A$\u0001\u0011Z\u000e~/ i)0\\\u0012fq;L_\u0005\u001cN\u0019HW\u001b\u000bp\u0014\u000fm*\u0006w\"\u0016a)fg\u0016>x<\u0016j*:s\n\u0017d.MY]\u0010t:3f\u001ceHkKb\u001f2G\u0000\u0017a\\)+\u0007A!\u0005iK\u0016\u0012!\u0007Y";
      g[110] = "\u001632\u0007Y\r\u000f.lWe\u0013\u00193l\r\t!Mp3Z]v\u001744\r\u0014\u000b\u0011su\u000ee";
      g[111] = " \u0005J<_aeJF?;?5\u000bTcW\riF\b\u0004C(&OP?\u0006g*L4>\u0003'e\u0005QkA7ew";
      g[112] = "v\u001fP.M\b}\u0019[$1Qv\bW(]c+I\u000fv1\u000eiOF4[ViHYO]\u0005'\u0012\u0007/LV'\u00107u\tI&\u0006R KY&t";
      g[113] = "4bk.\u0016>q'c s+gyb \u001e\u0010d\u001ch9\b01qgb\n?\n&=#N#os\u007f3NQ";
      g[114] = "o0#\"7\u001c70$=L\u00138>x4 !lz bwv69 4=\u000b0~a7LL'yi(&\u0014'~vS";
      g[115] = "\u0017C8q?rO\\5\u001cmaP,`%|2QL)zh1,\u0015`b<qL\\?v?\f";
      g[116] = "zx\u0019kT?\"g\u0014\u0006\u0002%,~\u0002\u0006T80gBa\u00033-&x";
      g[117] = "@<HyB\t@6\u0015r\"Z\u0010=q2\u001bMB,\u0011{DYAQK3_\u000e\u000e4\u001eqO\u000e|";
      g[118] = "x]i\u0001`\u000f=\u0018a\u000f\u0005\u000b\"Nn\u000b\u0005]?RwKb\n4O6q";
      g[119] = "huiB[~v45\u0012\")ky\u000e\u0012F;k\u0005iB\\x{e \u001dH{\u0006";
      g[120] = "^\u0019*G_;\u0006\u0006'*\u001c,\u0001\u000b&Qb%]L/O\u0010\u007f_\u000e&*";
      g[121] = "\u0001~\u0000\u00012Q\nx\u000b\u000bN\b\u0001i\u0007\u0007\":\\.]XNW\u001e.\u0016\u001b$\u000f\u001e)\t`\"\\PsW\u00003\u000fPqg";
      g[122] = "\rw&o\bhUd}8j}\u0006i\"b\u0006OR/\u007f9Q\u0018\ti|hVc\u0010t\"8j";
      g[123] = "R&Tw./H+\u0007iA0G4Yq-\u0002\u0015w\u0000/A2M#Ai\u007f/O3K\u0016";
      g[124] = "\u007fr\u0012r+:gs\u001e`Z&9gLwe?-t7A4\u001au+/b\u001b1rvNQ *\u007fs5@ <ytLT\u00149*\u0006\u0010V%3or2a+.%4\nl\u0005)V936\u0005\u000fP)\u001eQ*#G\u00119b!|s-\u000eU9\u001e[4\u000fr5\u0018O0\bu<3)\"Hr'\u001fDp+\u000f<;k0\u0015`%?r7w4%?~'\u001ch&|eK\u0016pkyi&\f50'\u0015";
      g[125] = "D vo`'\u001f==e\u000e&G$\u000bb~:.eur34K07b3F";
      g[126] = "Tf.B\u000b3\u000edlKn H3nO\u0012&N^~YU!Z?%D\u001e+4";
      g[127] = "K\u001a\u0014%^#K\u001e\u0005)dw\u0017\f\u001er\bEDHB*ds\u0005ADi\ti@\u001a\u001a\u0015";
      g[128] = "f\u0018vxXd#\u001bdh7d5E!qp^b5@oRk[\u0016$*m|KUG(wz\u007f.x*j{r\n_PmpF#bQ\rmE\r~UEDF\fHRPHf;ctI?Z\"ik\\Ay\u0017zRTlh\u000e|JNMbR$mKZu+(t{0h3(qpC}\u0011 \u0013\u000e8gWesGgsT\u0018.NpiS\u007fyEm(i";
      g[129] = "9]\u0007\u0010N=9WZ\u001b.lbVB\u000bOa~0\u0007[P9xPN\u0004D:\u0005\n\u0006\u001f\u0013u`_D\u000f\u0013\u0007";
      g[130] = "[P:\u000e`|\u001c\u0018#\u001cs\r\u0007\u0004!\u000ema5SeT23bR\"\u0012aa\t\u000e!Qz\r";
      g[131] = "\r#\u001a,),\\3L.K$\u0010)Z'-312E'\u000e.\t7A1Kp\u0012*\u0018(4#\u001d>MJ";
      g[132] = "|}D1`$q}A?\u0010$4346T\u0002q{B|O#AR\u00181I\fxND5{qYM%a \u000bYE\rBy\u0003rE\u0002pl3[Y:|AxJs\f|r;\u007faLet\u0007)N0^*#TG-Ob}Xt!UmxUvC\\n\u0006Zp9rq#rQ\u001cO \u001d{QM\u000euq|a\u00176~{y|}";
      g[133] = "d\u001e;>y.t\u000b .C)c\u0006!#/\u001b4JpuCv|A0?).|F/DytsG3!,6cGA";
      g[134] = "=MI\u001foA%LE\r\u001e]{XG&yJk)S3'w\f3u\u0010Ni\u001a\u000ev\u001eSf\u0006>L\u0018S_\u0013,H\u0000\"r=.T0@\u0001\u000b0}]g[l\u000bu$LQ=9U[Za\u000f\u000bcXUc\u0006\u0017C\u000e!h-/h<X@*\u0005O\u000fg\u0002n\u001ei\u001cE[\u0014\u0017\u0010,s\u0005\r\u000e}b%G+\u001f@\tyDh\u0004,\\`V'\u0011C\u0019%^)t";
      g[135] = "JJ\u000e(<\u0010\u000fR\u000f-Mw\u0005_\u0002gu[vOs+\u0007\u0018sI@j+\u0014WExX\u000b@N`r,7nMRWR*wt\u0016W/.\u0016^s\t,pmOANV\tE\u000bE_t\u0014{TNmT|NuEu*?P\u0004Eym\u001fjrBxu\u001cbh|\u000bq)nfS~d7\u0011V\u0015`\u0016rVM\u0016Pi!YYC2-2U_BYq1\u0016D.";
      g[136] = "\u0015\u0013/e9mT\n,rEn\b\u001dJr!|\ba-\";?\u0018\u0001d}/<e";
      g[137] = "g\u0015.g\u0011w\"P&ity\"&%o\biYQxjIj<\u0004:zI\u0018";
      g[138] = "<(Oj9C<\"\u0012aY\u0003m \u0011f4y9|\b&$\u0019p#\u001c%YC88Kj<\u0016z(K\u0018";
      g[139] = "+*H\u0015qt1o\u0013K\r|')\u0019HaNudF\u0015\rx5dCS`bp?\u001d/";
      g[140] = "m\u000b7 \u0014\u0018m\u0001j+tI5\u000bg(t\u001f(\u0017~h\u0013H#\n?R";
      g[141] = "C{i \u0013\u0003Hwiv,\u0002V-0&E\u000eo#06Ah\u000br)v^\r^09v,";
      g[142] = "\u0005ps\u001dHJ\u001bet\u00013DH2\u0014G\f{\u001e$.\u0011Q{\u000f{\u00146\rx\u0004F;/HE4X\u000e1NO\u001bb\f\u001e|c+.\u0015-XA%P\u001b\u0016lQ\u0000%):Sf^O\u001b\u0005Hh\u001fX\u0000!rH>U \u0019Lp;c(9bN;rw\u0002~\\[ \u000f\u0013Na\u0003\\\u0005\u0000xE^^*\u007f\f^\u001d&+\u0000_Q\tsIDL]\u000fr\"\u0018O\u001e\u0014\u001esGN\u001c\u0016{&\u0005^\u001cd";
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16381;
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
         if (var6 != 228 && var6 != 186 && var6 != 240 && var6 != 236) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'F') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 194) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 228) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 186) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 240) {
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
            "me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      GaQVh8h3M2jkViVsHncVRsxLo5hklicn348yniYlmmkTzJ3bwPnOip66sXH2R5HYEPIM4QinqqyunNM3zUuxEDYbKOXQ6LDDl param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 5737624935958761
      // 004: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifnull 01c
      // 00c: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 00f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 012: ifnonnull 021
      // 015: goto 01c
      // 018: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01b: athrow
      // 01c: return
      // 01d: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 020: athrow
      // 021: aload 0
      // 022: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG Ljava/util/Map;
      // 025: aload 1
      // 026: ldc2_w 5737624935958761
      // 029: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w 7122699600307572
      // 031: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifeq 1bc
      // 039: aload 0
      // 03a: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG Ljava/util/Map;
      // 03d: aload 1
      // 03e: ldc2_w 5737624935958761
      // 041: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w 8161423569067832
      // 049: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: checkcast me/mioclient/m$$ezXogcrM0xnMkU59gVkdQLrAxZb2z58dTXjKKY0We44ZxexmKSgAU0Vcwn3meNSsEYGL1f9jnFgyOKaR2P92taOX7HxPeG2Az
      // 051: astore 2
      // 052: aload 2
      // 053: ifnull 0b2
      // 056: aload 2
      // 057: sipush 27511
      // 05a: ldc2_w 3364179003778815163
      // 05d: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 060: sipush 13636
      // 063: ldc2_w 5599940159078697661
      // 066: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 069: sipush 12497
      // 06c: ldc2_w 7183588630500577087
      // 06f: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 072: iand
      // 073: iushr
      // 074: sipush 24047
      // 077: ldc2_w 7355025715060367885
      // 07a: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 07d: sipush 4602
      // 080: ldc2_w 7192818414848126476
      // 083: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 086: sipush 19623
      // 089: ldc2_w 5817738806525719380
      // 08c: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 08f: sipush 14585
      // 092: ldc2_w 5884177501702391565
      // 095: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 098: iand
      // 099: isub
      // 09a: ishl
      // 09b: ior
      // 09c: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09f: ixor
      // 0a0: ldc2_w 5096617865811717
      // 0a3: invokedynamic F (Ljava/lang/Object;IJ)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifnonnull 0b7
      // 0ab: goto 0b2
      // 0ae: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b1: athrow
      // 0b2: return
      // 0b3: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b6: athrow
      // 0b7: new net/minecraft/util/math/Box
      // 0ba: dup
      // 0bb: aload 1
      // 0bc: ldc2_w 5737624935958761
      // 0bf: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 0c7: astore 3
      // 0c8: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0cb: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ce: ldc2_w 4027597960357647
      // 0d1: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 3
      // 0d7: ldc2_w 7827773767395052
      // 0da: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ifne 130
      // 0e2: aload 2
      // 0e3: sipush 5965
      // 0e6: ldc2_w 3407899597653616788
      // 0e9: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 0ec: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ef: sipush 14101
      // 0f2: ldc2_w 3258540343523182821
      // 0f5: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 0f8: iand
      // 0f9: isub
      // 0fa: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0fd: sipush 31642
      // 100: ldc2_w 3303288247487153266
      // 103: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 106: iushr
      // 107: sipush 4218
      // 10a: ldc2_w 6853373353976147867
      // 10d: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 110: iand
      // 111: iadd
      // 112: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 115: ixor
      // 116: ldc2_w 5096617865811717
      // 119: invokedynamic F (Ljava/lang/Object;IJ)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: checkcast me/mioclient/mixin/m$$8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO
      // 121: invokeinterface me/mioclient/mixin/m$$8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO.isCollidable ()Z 1
      // 126: ifne 135
      // 129: goto 130
      // 12c: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 12f: athrow
      // 130: return
      // 131: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 134: athrow
      // 135: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 138: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 13b: ldc_w net/minecraft/entity/Entity
      // 13e: aload 3
      // 13f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg (Lnet/minecraft/entity/Entity;)Z, (Lnet/minecraft/entity/Entity;)Z ]
      // 144: ldc2_w 4990126888464837
      // 147: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w 9693645627595465
      // 14f: invokedynamic F (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ifne 15c
      // 157: return
      // 158: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15b: athrow
      // 15c: aload 1
      // 15d: aload 2
      // 15e: sipush 21533
      // 161: ldc2_w 5773843907714280392
      // 164: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 167: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16a: sipush 4218
      // 16d: ldc2_w 6853373353976147867
      // 170: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 173: iand
      // 174: ixor
      // 175: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 178: sipush 28718
      // 17b: ldc2_w 284117275651723211
      // 17e: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 181: ishr
      // 182: sipush 4218
      // 185: ldc2_w 6853373353976147867
      // 188: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 18b: iand
      // 18c: isub
      // 18d: ldc2_w 5096617865811717
      // 190: invokedynamic F (Ljava/lang/Object;IJ)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w 5999349482456439
      // 198: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1a0: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 1a3: aload 1
      // 1a4: ldc2_w 5737624935958761
      // 1a7: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w 7512818999871850
      // 1af: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/shape/VoxelShape; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w 4242822101132372
      // 1b7: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: sipush 16912
      // 1bf: ldc2_w 5057959267330489843
      // 1c2: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1c5: sipush 4218
      // 1c8: ldc2_w 6853373353976147867
      // 1cb: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1ce: iand
      // 1cf: sipush 28718
      // 1d2: ldc2_w 284117275651723211
      // 1d5: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1d8: ishl
      // 1d9: sipush 27121
      // 1dc: ldc2_w 3855217672613025318
      // 1df: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1e2: sipush 28718
      // 1e5: ldc2_w 284117275651723211
      // 1e8: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1eb: iushr
      // 1ec: sipush 4218
      // 1ef: ldc2_w 6853373353976147867
      // 1f2: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 1f5: iand
      // 1f6: ior
      // 1f7: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fa: bipush -1
      // 1fb: ixor
      // 1fc: sipush 4218
      // 1ff: ldc2_w 6853373353976147867
      // 202: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 205: iand
      // 206: isub
      // 207: bipush -1
      // 208: ixor
      // 209: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20c: sipush 28718
      // 20f: ldc2_w 284117275651723211
      // 212: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 215: iushr
      // 216: sipush 4218
      // 219: ldc2_w 6853373353976147867
      // 21c: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 21f: iand
      // 220: ixor
      // 221: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 224: sipush 4218
      // 227: ldc2_w 6853373353976147867
      // 22a: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 22d: iand
      // 22e: isub
      // 22f: ldc2_w 5639634143405749
      // 232: invokedynamic Â (IJ)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ifne 23f
      // 23a: return
      // 23b: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 23e: athrow
      // 23f: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8 Lme/mioclient/m$$1tTjBgjbIZJXK7DgilkpqGuM8bTINwWx8cnUIJ6jOYdoU9AHNW3sFjG98N4Nke2jV70pdlkd5CBp0OfYW4PXyrlvcyL5MgTjG;
      // 242: sipush 16077
      // 245: ldc2_w 1401296460681380117
      // 248: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 24b: sipush 28718
      // 24e: ldc2_w 284117275651723211
      // 251: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 254: iushr
      // 255: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 258: sipush 4218
      // 25b: ldc2_w 6853373353976147867
      // 25e: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 261: iand
      // 262: ixor
      // 263: sipush 4218
      // 266: ldc2_w 6853373353976147867
      // 269: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 26c: iand
      // 26d: bipush -1
      // 26e: ixor
      // 26f: bipush 1
      // 270: iadd
      // 271: sipush 4218
      // 274: ldc2_w 6853373353976147867
      // 277: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 27a: iand
      // 27b: sipush 28718
      // 27e: ldc2_w 284117275651723211
      // 281: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 284: ishl
      // 285: sipush 32266
      // 288: ldc2_w 5717450120154169825
      // 28b: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 28e: sipush 4218
      // 291: ldc2_w 6853373353976147867
      // 294: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 297: iand
      // 298: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 29b: sipush 28718
      // 29e: ldc2_w 284117275651723211
      // 2a1: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2a4: iushr
      // 2a5: sipush 4218
      // 2a8: ldc2_w 6853373353976147867
      // 2ab: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2ae: iand
      // 2af: ixor
      // 2b0: sipush 4218
      // 2b3: ldc2_w 6853373353976147867
      // 2b6: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2b9: iand
      // 2ba: ior
      // 2bb: ldc2_w 4784700242853263
      // 2be: invokedynamic F (Ljava/lang/Object;IJ)Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: sipush 5174
      // 2c6: ldc2_w 2877633467974365669
      // 2c9: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.b (IJ)J
      // 2cc: sipush 15718
      // 2cf: ldc2_w 2747076503783801487
      // 2d2: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2d5: sipush 28718
      // 2d8: ldc2_w 284117275651723211
      // 2db: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2de: iushr
      // 2df: sipush 4218
      // 2e2: ldc2_w 6853373353976147867
      // 2e5: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2e8: iand
      // 2e9: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ec: sipush 28718
      // 2ef: ldc2_w 284117275651723211
      // 2f2: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2f5: iushr
      // 2f6: sipush 4218
      // 2f9: ldc2_w 6853373353976147867
      // 2fc: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 2ff: iand
      // 300: ixor
      // 301: sipush 28718
      // 304: ldc2_w 284117275651723211
      // 307: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 30a: ishl
      // 30b: sipush 17597
      // 30e: ldc2_w 7309688990551669586
      // 311: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 314: sipush 4218
      // 317: ldc2_w 6853373353976147867
      // 31a: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 31d: iand
      // 31e: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 321: sipush 4218
      // 324: ldc2_w 6853373353976147867
      // 327: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 32a: iand
      // 32b: isub
      // 32c: sipush 4218
      // 32f: ldc2_w 6853373353976147867
      // 332: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (IJ)I
      // 335: iand
      // 336: ior
      // 337: ldc2_w 10046327113873631
      // 33a: invokedynamic F (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: ifne 347
      // 342: return
      // 343: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 346: athrow
      // 347: aload 1
      // 348: ldc2_w 5737624935958761
      // 34b: invokedynamic F (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: aload 0
      // 351: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.unconfirmedBreak Lnet/minecraft/util/math/BlockPos;
      // 354: invokevirtual net/minecraft/util/math/BlockPos.equals (Ljava/lang/Object;)Z
      // 357: ifeq 372
      // 35a: aload 1
      // 35b: ldc2_w 6618387027848048
      // 35e: invokedynamic Â (J)Lnet/minecraft/util/shape/VoxelShape; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: ldc2_w 4242822101132372
      // 366: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: goto 372
      // 36e: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 371: athrow
      // 372: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q var1
   ) {
      a<"F">(this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG, 8205739049483618L);
      a<"F">(this.m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr, 9885601960001453L);
      a<"F">(this.m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7, 8352123207836320L);
      a<"F">(this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4, 8205739049483618L);
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = 200
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa var1
   ) {
      this.m$$K5Env6wYVsU1eNz99fvHBldipuyx1coLDPyoe5KaQkmZc7TXi8uBRAnWCuhfbbRiUjY4m0yagZS1wUiNqrG7RAzr91ENlHvfv = -1;
      a<"F">(
         this,
         (
               (
                           (a(6412, 1364721369926313714L) >>> a(14585, 5884177501702391565L) | a(16085, 6391255426273280295L) << a(27251, 8566845525087802798L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(4218, 6853373353976147867L)
                        )
                     >>> a(16982, 4749950294735814026L)
                  | (
                           (a(16085, 6391255426273280295L) >>> a(14585, 5884177501702391565L) | a(16085, 6391255426273280295L) << a(433, 24655472693821015L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(4218, 6853373353976147867L)
                        )
                     << a(21595, 1279813155156880295L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> a(19623, 5817738806525719380L),
         6130868825511680L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      wcqY45BMnMuQggDRpZkg5JTmcoWfsq8CUVp1Z236E4JreNIM2dIqPLxB5HtAK7MVS0BkZJPrAZtun3HjpKA35J5ZqikbmdPZ0 var1
   ) {
      a<"F">(
         this,
         a(30763, 1205530401111590876L)
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 2
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 1,
         6130868825511680L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -200
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 var1
   ) {
      try {
         a<"F">(this.m$$RZmVG2b0Yj5DlnfUARtV9yaEacyFbA8FhA6ww7XZX5qKi1sbNVjn40lXLwnLJVKaW8GMkD5jFuY5BQQ43I7xeDkNXPSBkXrLw, 9885601960001453L);
         if (a<"F">(
            this.m$$tFdbMP1FERAJE4dZTlXOhaZbFl29DxEIWmr494WvoXoBQvspZwT8PYSUBT13WzaNeXiNglfTHlWHtNy9ca3U4waSUPL3nDu9g,
            b(16810, 4620536745942574203L),
            a(4665, 535542089923341799L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(4218, 6853373353976147867L)
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(28718, 284117275651723211L)
                        & a(4218, 6853373353976147867L)
                  )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            10046327113873631L
         )) {
            this.unconfirmedBreak = null;
         }
      } catch (InvalidIdentifierException var14) {
         throw a(var14);
      }

      a<"F">(
         this.m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr,
         (Predicate<BlockPos>)var0 -> {
            try {
               if (!a<"F">(
                  var0,
                  a<"F">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 6458670161812161L),
                  a<"Â">(b(3501, 6447670997832935547L), 6319310722357731L),
                  5238386479456573L
               )) {
                  return true;
               }
            } catch (InvalidIdentifierException var1x) {
               throw a(var1x);
            }

            return false;
         },
         7010212068979662L
      );
      synchronized (this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG) {
         ArrayList var3 = new ArrayList();
         Iterator var4 = a<"F">(
            a<"F">(this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG, 6544768843063602L),
            4004652240552567L
         );

         while (a<"F">(var4, 8854596795614030L)) {
            Entry var5 = (Entry)a<"F">(var4, 6057479764252907L);

            try {
               if (a<"Â">(9265953950000204L)
                  > a<"F">(
                        (m$$ezXogcrM0xnMkU59gVkdQLrAxZb2z58dTXjKKY0We44ZxexmKSgAU0Vcwn3meNSsEYGL1f9jnFgyOKaR2P92taOX7HxPeG2Az)a<"F">(var5, 8388459794489960L),
                        (
                              a(26264, 2857791370449115479L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & a(4218, 6853373353976147867L)
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >> a(28718, 284117275651723211L)
                                 & a(4218, 6853373353976147867L)
                           ),
                        4822343010703776L
                     )
                     + b(18302, 8717772415256355499L)) {
                  a<"F">(var3, (BlockPos)a<"F">(var5, 4435597586809564L), 7235247659353491L);
               }
            } catch (InvalidIdentifierException var11) {
               throw a(var11);
            }
         }

         var4 = a<"F">(var3, 5158493574961869L);

         while (a<"F">(var4, 8854596795614030L)) {
            BlockPos var19 = (BlockPos)a<"F">(var4, 6057479764252907L);
            a<"F">(this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG, var19, 7354890472716976L);
         }
      }

      synchronized (a<"F">(
         this,
         (
               ~(
                     (
                           (a(18154, 1540890462351423776L) & a(4218, 6853373353976147867L)) << a(28718, 284117275651723211L)
                              | a(23353, 6652912264714773751L) >>> a(28718, 284117275651723211L) & a(4218, 6853373353976147867L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(4218, 6853373353976147867L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> a(28718, 284117275651723211L)
                     & a(4218, 6853373353976147867L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & a(4218, 6853373353976147867L)
            ),
         9477659639798221L
      )) {
         a<"F">(this.m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7, 8352123207836320L);
         a<"F">(
            this.m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7,
            a<"Â">(
               (
                     ~(
                           (
                                 (a(19840, 2497428326044856916L) & a(4218, 6853373353976147867L)) << a(28718, 284117275651723211L)
                                    | a(5017, 7586314077570182218L) >>> a(28718, 284117275651723211L) & a(4218, 6853373353976147867L)
                              )
                              - (
                                 ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & a(4218, 6853373353976147867L)
                              )
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(28718, 284117275651723211L)
                           & a(4218, 6853373353976147867L)
                  )
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(4218, 6853373353976147867L)
                  ),
               7600059495685909L
            ),
            6388844607981261L
         );
         a<"F">(this.m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7, Objects::isNull, 8019859982326935L);
      }

      synchronized (this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4) {
         Iterator var16 = a<"F">(
            a<"F">(this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4, 8458452463816061L),
            8904250322025176L
         );

         while (a<"F">(var16, 8854596795614030L)) {
            43wfQYszulyyNTzK3VINVNtiSYdb12hWbPYPo3VUp64PqBSD7edhCyDxJzKUttQvnKjkvDkhhMwjk8dLpdjc0NJk1kpzDPuLp var18 = (43wfQYszulyyNTzK3VINVNtiSYdb12hWbPYPo3VUp64PqBSD7edhCyDxJzKUttQvnKjkvDkhhMwjk8dLpdjc0NJk1kpzDPuLp)a<"F">(
               var16, 6057479764252907L
            );

            try {
               if (a<"F">(
                  var18,
                  a(12675, 3622929531038502478L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << 2
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 1
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        << 1,
                  5488266841320817L
               )) {
                  a<"F">(
                     m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687,
                     a<"F">(
                        var18,
                        (
                              (
                                          (a(17939, 3429498267791849943L) >>> 5 | a(3406, 663884823617155740L) << a(11443, 3102643300618310489L))
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << a(14585, 5884177501702391565L)
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & a(4218, 6853373353976147867L)
                                       )
                                    >>> a(19668, 3218360724539765515L)
                                 | (
                                          (a(3406, 663884823617155740L) >>> 5 | a(3406, 663884823617155740L) << a(15231, 4608647703905141935L))
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << a(14585, 5884177501702391565L)
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & a(4218, 6853373353976147867L)
                                       )
                                    << a(9813, 4428220241357445519L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(28718, 284117275651723211L),
                        4507946117452724L
                     ),
                     a<"F">(
                        var18,
                        (
                              (
                                       a(12865, 5178524984031579529L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             << 1
                                    )
                                    >>> 3
                                 | (
                                       a(28085, 7878345061756228178L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             << 1
                                    )
                                    << a(4722, 7415836077259828667L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 1,
                        7674653291988779L
                     ),
                     7910382706408055L
                  );
               }
            } catch (InvalidIdentifierException var9) {
               throw a(var9);
            }
         }
      }

      a<"F">(
         a<"F">(this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4, 6544768843063602L),
         (Predicate<Entry>)var0 -> a<"F">(
            (43wfQYszulyyNTzK3VINVNtiSYdb12hWbPYPo3VUp64PqBSD7edhCyDxJzKUttQvnKjkvDkhhMwjk8dLpdjc0NJk1kpzDPuLp)a<"F">(var0, 8388459794489960L),
            (
                     (int)(
                           b(9370, 4639822907490533709L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & a(4218, 6853373353976147867L)
                              )
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(28718, 284117275651723211L)
                           & a(4218, 6853373353976147867L)
                           & a(4218, 6853373353976147867L)
                  )
                  << a(28718, 284117275651723211L)
               | (int)(
                     b(15774, 9210649540031420490L)
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> a(28718, 284117275651723211L)
                              & a(4218, 6853373353976147867L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(4218, 6853373353976147867L)
                     & a(4218, 6853373353976147867L),
            5488266841320817L
         ),
         7010212068979662L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW var1
   ) {
      if (a<"F">(var1, 9329678314100962L) instanceof PlayerInteractBlockC2SPacket var2
         && a<"F">(a<"F">(this, a<"F">(var2, 4607245268703982L), 7059212279973414L), 5977791422594652L) instanceof BlockItem var6) {
         BlockHitResult var7 = a<"F">(var2, 8606785026473127L);
         BlockPos var5 = a<"F">(var7, 5279405840993719L);
         if (!a<"Â">(
            var5,
            (
                     a(17236, 2980734698937285816L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  >>> (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(21976, 2178912114418215480L)
                  )
               | (
                     a(31191, 422000838749570572L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  << a(4855, 1660107874632707382L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & a(4947, 9111521995046300855L)
                     ),
            4877344275563470L
         )) {
            var5 = a<"F">(var5, a<"F">(var7, 7795090081059252L), 8088521724345007L);
         }

         a<"F">(
            this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG,
            var5,
            a<"Â">(
               a<"F">(var6, 8724312520703633L),
               (
                     (
                              a(9418, 4103160890833378111L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           >>> 3
                        | (
                              a(11383, 8307561158333010829L)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 1
                           )
                           << a(13943, 4577487090416257456L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 1,
               6485211155568915L
            ),
            6960531996772649L
         );
         a<"F">(this.m$$RZmVG2b0Yj5DlnfUARtV9yaEacyFbA8FhA6ww7XZX5qKi1sbNVjn40lXLwnLJVKaW8GMkD5jFuY5BQQ43I7xeDkNXPSBkXrLw, var5, 8237914540892241L);
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      label38:
      if (a<"F">(var1, 9329678314100962L) instanceof BlockUpdateS2CPacket var2) {
         try {
            a<"F">(
               this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4,
               a<"F">(var2, 4351492627930080L),
               7354890472716976L
            );
            if (a<"F">(a<"F">(var2, 5625422690294477L), 5015615685782836L)) {
               a<"F">(
                  this.m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr,
                  a<"F">(var2, 4351492627930080L),
                  9756166983481102L
               );
               a<"F">(
                  this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG,
                  a<"F">(var2, 4351492627930080L),
                  7354890472716976L
               );
               break label38;
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }

         try {
            if (a<"F">(
                  this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG,
                  a<"F">(var2, 4351492627930080L),
                  7354890472716976L
               )
               != null) {
               a<"F">(
                  this.m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr,
                  a<"F">(var2, 4351492627930080L),
                  8237914540892241L
               );
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }

      if (a<"F">(var1, 9329678314100962L) instanceof ChunkDeltaUpdateS2CPacket var6) {
         a<"F">(
            var6,
            (BiConsumer<BlockPos, BlockState>)(var1x, var2x) -> a<"F">(
               this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4, var1x, 7354890472716976L
            ),
            7454991890207961L
         );
      }

      if (a<"F">(var1, 9329678314100962L) instanceof GameJoinS2CPacket var7) {
         this.m$$EoksMBDSsX3uOwxD469ePyaPHvv9nNTjavuEEVZ4edZJjDDDiml8KBeaE8icLtjprmGAQsxaxIujvRO910liDURjPxKK2IwPC = a<"F">(var7, 5521490932539298L);
      }

      if (a<"F">(var1, 9329678314100962L) instanceof ChunkLoadDistanceS2CPacket var8) {
         this.m$$EoksMBDSsX3uOwxD469ePyaPHvv9nNTjavuEEVZ4edZJjDDDiml8KBeaE8icLtjprmGAQsxaxIujvRO910liDURjPxKK2IwPC = a<"F">(var8, 9213870350437145L);
      }
   }

   public void m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus(BlockPos var1, int var2) {
      a<"F">(
         this,
         var1,
         (
                  a(9864, 8435261784860858745L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & var2
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     ^ var2
               )
            ^ (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  | var2
            ),
         4176358074053146L
      );
      a<"F">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761, var1, 9364405443145946L);
   }

   public ItemStack m$$O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP(Hand var1) {
      ItemStack var2 = a<"F">(
         this,
         var1,
         a(18111, 356860221543151993L)
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(4218, 6853373353976147867L)
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> a(28718, 284117275651723211L)
                     & a(4218, 6853373353976147867L)
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         8750218028564214L
      );
      a<"F">(
         this,
         a(16521, 3620853912197332831L)
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(4218, 6853373353976147867L)
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> a(28718, 284117275651723211L)
                     & a(4218, 6853373353976147867L)
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         6130868825511680L
      );
      ItemStack var3 = a<"F">(
         this,
         var1,
         (
                  a(6376, 6976846813545146117L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(4947, 9111521995046300855L)
               )
            | (
                  a(24628, 7212234627379093489L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << a(4855, 1660107874632707382L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(4947, 9111521995046300855L)
                  ),
         8750218028564214L
      );

      try {
         return a<"F">(var3, 6884891645194255L) ? var2 : var3;
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }
   }

   public ItemStack m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(Hand var1, int var2) {
      try {
         if (var1 == Hand.field_5808) {
            return this.m$$15fQxNufl5GQiBAMSMhHP7BkqfLmUkTAUMnewveCnv9zrlaBd6jiPm6eq1CzK3NqVj5oqQfI0kB4hQzXoUF4LOe9K4mmObqxk;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return this.m$$TI9m4hNZ1C1ECTBJUaqGxsaM16ElYSopwDPLX1YwjL1ilCZiIprjCd6wf9uZo3AxIDXDHdon72GIZt4mgPiKkJ9X8weQxAGse;
   }

   public boolean m$$Ls9RIwOD9TTRE3MpdbVXPuFDiWW4Q5x12iHpULh2HCc954cwwVX4QUml5gWiofVItBVvqzIkoRcnRd1OS8i0ZOKrSvkjd2WJR(BlockPos param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$xaFTEKXgzGik2yFDq2ubeavv921ZkfTGtwozSNmkYyTR6rFi4tRBd9WJwbOSGEkUpYkMpf2YDLG6wF27G3spYjKt2s0ZcNvIr Ljava/util/Set;
      // 04: aload 1
      // 05: ldc2_w 9086895176487953
      // 08: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d: ifne 27
      // 10: aload 0
      // 11: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG Ljava/util/Map;
      // 14: aload 1
      // 15: ldc2_w 7122699600307572
      // 18: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ifeq 2f
      // 20: goto 27
      // 23: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 26: athrow
      // 27: bipush 1
      // 28: goto 30
      // 2b: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2e: athrow
      // 2f: bipush 0
      // 30: ireturn
   }

   public List m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY(int var1) {
      return this.m$$ZlE9YyzXl24qHfpRVD5CnCtV6TJwnrOnqEqCBiodxdd67S94bnE40qOYY85KCXlp65M8DgTmBw32vWkU8Aq9tk0YnP8hrN0k7;
   }

   public void m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69(int var1) {
      this.m$$15fQxNufl5GQiBAMSMhHP7BkqfLmUkTAUMnewveCnv9zrlaBd6jiPm6eq1CzK3NqVj5oqQfI0kB4hQzXoUF4LOe9K4mmObqxk = a<"F">(
         a<"F">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 8999686102061005L),
         9783825427842713L
      );
      this.m$$TI9m4hNZ1C1ECTBJUaqGxsaM16ElYSopwDPLX1YwjL1ilCZiIprjCd6wf9uZo3AxIDXDHdon72GIZt4mgPiKkJ9X8weQxAGse = a<"F">(
         a<"F">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 6810903187853176L),
         9783825427842713L
      );
   }

   public void m$$CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm(BlockPos var1, int var2) {
      this.unconfirmedBreak = var1;
      a<"F">(
         this.m$$tFdbMP1FERAJE4dZTlXOhaZbFl29DxEIWmr494WvoXoBQvspZwT8PYSUBT13WzaNeXiNglfTHlWHtNy9ca3U4waSUPL3nDu9g,
         a<"Â">(
               (
                     (
                           a(6524, 8791497586737358524L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          - var2
                                    )
                                 >>> a(17610, 7173000425364323127L)
                              | a(26587, 2225015008303274020L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          - var2
                                    )
                                 << a(1019, 3676789337479363632L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           + var2
                  )
                  - var2,
               5412546599036600L
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         7537708884148460L
      );
   }

   public BlockPos m$$WIMUmuqPxV7adU86wZwBfu2dtr974BJtKVmN2SdXQR1QoUf6tDQQhosobH47teOOLiezGrzQetS3WL5oBFaPFYctLKn3dK3OX(int var1) {
      return this.unconfirmedBreak;
   }

   public int m$$42OWXSR5Yih6hneQ878uLJwwojSiZ4CkjtZQZgyVRHzCiXa9sCwQP7dciFOSRUPr1v3nLTEj5BTAKjvt5Wc67HcEnCeW9ZnkM(int var1) {
      return this.m$$EoksMBDSsX3uOwxD469ePyaPHvv9nNTjavuEEVZ4edZJjDDDiml8KBeaE8icLtjprmGAQsxaxIujvRO910liDURjPxKK2IwPC;
   }

   public static String m$$HSICffBRwFFhuRPxH5ePOJGoKzjFBcKHStPqVa5mubA7HvVtxqu5ZHQ5C34507033ekJGYgXHW1fGXKCwHZkbeHFlJo5CF5AW(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-75, 39, -47, 17, -126, -62, 66, -32, -27, 83, -65, 85, 69, -107, 42};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$bbeNkSQujnzcYBth4lKKzyLe0EkCLf6zjHcEMNTMYqdb6aTjDGp98ZxhWRq5geV7pHGfAWgyCh20GrHaP5bsZChxFRrYEKQ0q(BlockPos param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$ibPIZQiZHCc9JDYtg1mKxvtglGEiF3nQG7qBxxMjiQCbVABIwLGc95w4F26FbI1kU8ZMHnxHueeEkpUU2vi0R7PgW6USVh27s Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 03: getfield me/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.m$$pvkY9oGlIzkw25aAeBMqcuYi6hDFbehst6P3CzPq9FdTIW1udApvSNNiDIuC28IjY4V3ApqheaUYdYQLNeeAmw4IEJuuKQNj3 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 06: ldc2_w 9578701644082196
      // 09: invokedynamic F (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e: checkcast java/lang/Boolean
      // 11: ldc2_w 9961300794847647
      // 14: invokedynamic F (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ifeq 39
      // 1c: aload 0
      // 1d: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4 Ljava/util/Map;
      // 20: aload 1
      // 21: ldc2_w 7122699600307572
      // 24: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifeq 39
      // 2c: goto 33
      // 2f: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32: athrow
      // 33: bipush 0
      // 34: ireturn
      // 35: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 38: athrow
      // 39: getstatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3c: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 3f: aload 1
      // 40: ldc2_w 8531567850579950
      // 43: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w 4665345737371008
      // 4b: invokedynamic F (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq 6a
      // 53: aload 0
      // 54: getfield me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.m$$RZmVG2b0Yj5DlnfUARtV9yaEacyFbA8FhA6ww7XZX5qKi1sbNVjn40lXLwnLJVKaW8GMkD5jFuY5BQQ43I7xeDkNXPSBkXrLw Ljava/util/Set;
      // 57: aload 1
      // 58: ldc2_w 9086895176487953
      // 5b: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ifeq 72
      // 63: goto 6a
      // 66: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 69: athrow
      // 6a: bipush 1
      // 6b: goto 73
      // 6e: invokestatic me/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 71: athrow
      // 72: bipush 0
      // 73: ireturn
   }

   public void m$$ZaD3M0jv7OKLL5o46rdCtPy8hIHUWkQwHiymBJrAs8Rx7AkYyizdJsbYM7bheQ2XDJQqqsI7QTERMWze3ESAiWCzZZRMyzfVV(BlockPos var1, int var2) {
      try {
         if (a<"F">(this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4, var1, 7122699600307572L)) {
            return;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      a<"F">(
         this.m$$f0MFql21YKXZk20zShByLvkegfSlZAGtnfgkjjAPZBip5pE9KjnSBvXfZaytMG3THb9NYnzNgAG2e0kEW5b5azi8RPz4pWLV4,
         var1,
         a<"Â">(
            var1,
            (
                  (
                           (
                                 (
                                          a(16373, 1140855894831431694L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       >>> a(14585, 5884177501702391565L)
                                    | (
                                          a(20922, 1940132949980343874L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       << a(433, 24655472693821015L)
                              )
                              ^ var2
                        )
                        >>> 3
                     | (
                           (
                                 (
                                          a(20922, 1940132949980343874L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       >>> a(14585, 5884177501702391565L)
                                    | (
                                          a(20922, 1940132949980343874L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       << a(433, 24655472693821015L)
                              )
                              ^ var2
                        )
                        << a(4722, 7415836077259828667L)
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            7304570342190484L
         ),
         6960531996772649L
      );
   }

   public int m$$rbBYh1zLbIqdtCBaQSLaCb7i2FWgGuGykBiJAgNQxajd0XOaas5tNQPhObIUqfW7HyJYhh5b7b8LjDEciauc8oS83V5CDFijV(int var1) {
      if (this.m$$K5Env6wYVsU1eNz99fvHBldipuyx1coLDPyoe5KaQkmZc7TXi8uBRAnWCuhfbbRiUjY4m0yagZS1wUiNqrG7RAzr91ENlHvfv == -1) {
         PendingUpdateManager var2 = a<"F">(
            ((g9iom1a5HxHr7ggP82zPej9ccxFBC5tHDRCJ4J2vHzchDHZz5H1ChLuJNqubkT3Xm7KpcwOUHNOoUdGempREUUQAASW2kKB3T)m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687)
               .getPendingUpdateManager(),
            6733360647536531L
         );

         try {
            if (var2 != null) {
               a<"F">(var2, 4148825993022873L);
            }
         } catch (InvalidIdentifierException var3) {
            throw a(var3);
         }

         this.m$$K5Env6wYVsU1eNz99fvHBldipuyx1coLDPyoe5KaQkmZc7TXi8uBRAnWCuhfbbRiUjY4m0yagZS1wUiNqrG7RAzr91ENlHvfv = a<"F">(var2, 6236073766279505L);
      }

      return this.m$$K5Env6wYVsU1eNz99fvHBldipuyx1coLDPyoe5KaQkmZc7TXi8uBRAnWCuhfbbRiUjY4m0yagZS1wUiNqrG7RAzr91ENlHvfv;
   }

   public Map m$$Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg(int var1) {
      return this.m$$YPeNw2goH4J0ijFMlIqWoq6gJMm4vL4ZoztLHIivPyfNqQQJTCWXLpQMrvFmhr7FHut40YWXE7ZuSE8Z6hKsy4gJfsoIxJ6QG;
   }
}
