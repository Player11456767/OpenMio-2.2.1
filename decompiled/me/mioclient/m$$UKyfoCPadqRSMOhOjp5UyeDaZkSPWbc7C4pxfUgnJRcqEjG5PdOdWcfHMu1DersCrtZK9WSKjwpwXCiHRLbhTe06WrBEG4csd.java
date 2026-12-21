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
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..SCr20r3rAitPOPj7f2n59vGTH0TgxFXILFiyp9DvJLq4hPWaBZnBzF0eyjjOMj8Unyak7GJq5Z9fWrcp0tNblG7NGWbYXzof0;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.mixin.m..8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$0bwHdhCPRHqOnA7dN0SCBzR8LTRF26jYUHAxj8PaN5OntNbM7tvOlAybfhowZDd66IH3DFlckdLyH9KjlACVKP7GiOlI7DN3x;
   public static boolean m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs;
   public static final Direction[] m$$IDJdzdutLn2LuqstCbtEAlvnPrEIDBcLlzxfqnbJWjOhM5DOS5OppWe6Pk5CC8WWlOy1BUAVE8lRt1UpYxyEklX28BJLrLzwu;
   public static nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8;
   public static cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo m$$DaFrz7M06Li3nKNdHAxk2aJ3mflTG9aopnEOcqyRkHww4linmdgaICXeaqGjlUcaAGxYRlFOXq9Cr2VWh8MR1f62ltVDPlJao;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[152];
   public static final String[] h = new String[152];

   static {
      a();
      long var8 = 212705610218594376L;
      long[] var14 = new long[77];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"iBTOv1Zk3ESf5ozuRFcG",1137292519>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"a9B44UD5u8dhql21T6Ub",1590828427>()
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
            long var31 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var31;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[77];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        10238, 4091663466843925426L
                     );
                     long var0 = 4587850099622310328L;
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"JEUTBNtQKca7ip64Rh6J",890108168>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var22 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var22, var2)
                           .getBytes(
                              (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"pv9LAG4ztvGPruS1J9NF",1816946939>()
                           );
                        var10000 = var6;
                        var22 = var3++;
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
                           var31 = var10002 ^ var0;
                           switch (var10003) {
                              case 0:
                                 var10000[var22] = var31;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Long[17];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"x">(
                                       b(21585, 3640083947339720284L), 9788515899479081L
                                    );
                                    m$$0bwHdhCPRHqOnA7dN0SCBzR8LTRF26jYUHAxj8PaN5OntNbM7tvOlAybfhowZDd66IH3DFlckdLyH9KjlACVKP7GiOlI7DN3x = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
                                    m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs = false;
                                    Direction[] var19 = new Direction[(
                                          (
                                                      (a(16783, 717704760057531861L) >>> 5 | a(15160, 8445837996474693499L) << a(8010, 3528785930921202464L))
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << a(25289, 599633012049063577L)
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(12459, 8194242349880573069L)
                                                   )
                                                >>> a(20335, 2718094040988091164L)
                                             | (
                                                      (a(15160, 8445837996474693499L) >>> 5 | a(15160, 8445837996474693499L) << a(20083, 5895300986284671578L))
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << a(25289, 599633012049063577L)
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(12459, 8194242349880573069L)
                                                   )
                                                << a(17473, 1761179045323769863L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> a(11084, 3949611011535824737L)];
                                    var19[0] = Direction.field_11033;
                                    var19[1] = Direction.field_11043;
                                    var19[(
                                          (
                                                      (
                                                            a(20865, 5215094748705037819L) >>> a(18779, 6633132496923788558L)
                                                               | a(29865, 149145080603457778L) << a(19787, 8051765725573972274L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(12459, 8194242349880573069L)
                                                   )
                                                << a(25289, 599633012049063577L)
                                             | (
                                                      (
                                                            a(29865, 149145080603457778L) >>> a(18470, 3198376728620565517L)
                                                               | a(29865, 149145080603457778L) << a(24827, 8556405386273762468L)
                                                         )
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   )
                                                   - (
                                                      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         & a(12459, 8194242349880573069L)
                                                   )
                                                >>> a(23991, 7562585797337813448L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << a(17151, 4192367380829081233L)] = Direction.field_11034;
                                    var19[(
                                             (int)(
                                                   b(31074, 5891124573263432557L)
                                                      - (
                                                         āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                               >>> a(11084, 3949611011535824737L)
                                                            & a(12459, 8194242349880573069L)
                                                      )
                                                      - (
                                                         āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            & a(12459, 8194242349880573069L)
                                                      )
                                                )
                                                & a(12459, 8194242349880573069L)
                                          )
                                          << a(11084, 3949611011535824737L)
                                       | (int)(
                                             b(10735, 6691705261992205289L)
                                                - (
                                                   āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                         >>> a(11084, 3949611011535824737L)
                                                      & a(12459, 8194242349880573069L)
                                                )
                                                + (
                                                   āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      & a(12459, 8194242349880573069L)
                                                )
                                          )
                                          & a(12459, 8194242349880573069L)] = Direction.field_11035;
                                    var19[(
                                             a(24124, 8085403898854740561L) >>> a(11084, 3949611011535824737L) & a(12459, 8194242349880573069L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      >>> a(11084, 3949611011535824737L)
                                                   & a(12459, 8194242349880573069L)
                                          )
                                          << a(11084, 3949611011535824737L)
                                       | (a(27475, 1379805600843867915L) & a(12459, 8194242349880573069L))
                                             - (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   & a(12459, 8194242349880573069L)
                                             )
                                          & a(12459, 8194242349880573069L)] = Direction.field_11039;
                                    var19[(
                                             ~(
                                                      (
                                                            a(20985, 1444672181422661003L) >>> a(11084, 3949611011535824737L)
                                                               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                                  & a(12459, 8194242349880573069L)
                                                         )
                                                         & a(12459, 8194242349880573069L)
                                                   )
                                                   + 1
                                                & a(12459, 8194242349880573069L)
                                          )
                                          << a(11084, 3949611011535824737L)
                                       | (
                                             a(24097, 316390531879244407L) & a(12459, 8194242349880573069L)
                                                ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      >>> a(11084, 3949611011535824737L)
                                                   & a(12459, 8194242349880573069L)
                                          )
                                          & a(12459, 8194242349880573069L)] = Direction.field_11036;
                                    m$$IDJdzdutLn2LuqstCbtEAlvnPrEIDBcLlzxfqnbJWjOhM5DOS5OppWe6Pk5CC8WWlOy1BUAVE8lRt1UpYxyEklX28BJLrLzwu = var19;
                                    m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                       );
                                    m$$DaFrz7M06Li3nKNdHAxk2aJ3mflTG9aopnEOcqyRkHww4linmdgaICXeaqGjlUcaAGxYRlFOXq9Cr2VWh8MR1f62ltVDPlJao = (cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var22] = var31;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"i4mRHFHQE3CCpi2ygymW",133493512>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var24 = var2;
                           var2 += 8;
                           var7 = var4.substring(var24, var2)
                              .getBytes(
                                 (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"LIXodXRbYMTwrgoLmfJi",2127930907>()
                              );
                           var10000 = var6;
                           var22 = var3++;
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
                  var10000[var10001] = var31;
                  if (var10 < var13) {
                     continue label38;
                  }

                  var13 = (var12 = (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"qm9pPVDyrlYDUcflfJkf",1406120166>())
                     .length();
                  var10 = 0;
            }

            byte var21 = var10;
            var10 += 8;
            var15 = var12.substring(var21, var10)
               .getBytes(
                  (String).m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1<"IHdmYI6FKwsF3ZNzMeCu",829178168>()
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29186) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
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
               var10 = b(1297680742202164L);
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
               var21 = b(1297680742202164L);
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
               var21 = b(1297680742202164L);
            }
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static void a() {
      g[0] = "|l\u0004\b`OreC\u0000gT?d\u000eASOd`\u007f#bX qR\u0003ybR\u007f\u007f2A\u0014^mr\u0007:Qk8\u001c\nnDEDn\u0001d\u0013%cx\u0001Eoy{H1ZXKS^\u0000hdA|\u001b-q\u0016'S\u007f\u0010sEUxa'NZs]z\u001d@\u0012_HI\u0017dZ'@g#XW@}K\"D";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "\b~a6L+\b~vj@$\u00125vt@1\u0015D$*\u0018u";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "\u0006\u0018VW\u000e1\b\u0011\u0011_\t*E\u0010\\\u001e\u0004\u0018\u0012M+\b\u0005\r\\(JWP<\u0011\u001eKuR\u0017)M-i\fl,%\bV7\u0011<0\u000fQ7<\u001f\u0011\u001bw\u0016\u000b;\n\"^\u0016\t\u00194\u0015}#j^\n7n.\u0016\u00135\u0017S\u0012\u0010\t5MK\u001ff!8\u001d\u000b\u0004\u0019 I7N0,\\;\u001dI\biS'\u0010h\b";
      g[5] = "f#O(Vnf#XtZa|hXjZt{\u0019\n0\u000e0";
      g[6] = void.class;
      h[6] = "java/lang/Void";
      g[7] = "y$\u0016O':w-QG !:,\u001c\u0006\u001fc$\u000fOR\u0016`w3s`\u00180$\u000flg\b8F5`s=\u0004p\u0017{p8my\u0010\u0000o8\u001bqp\u000ez+m#$\u0001m\u001f\u0011y\u0007tx}1{\u0019}E~\f#\u001bK\u001a\u001d\fq*Vn>#\\x\n\u0016'$m#wL\u0004\u0010_\n{i<2[)@i\u0007";
      g[8] = "*'w|eL*'` iC0l`>iV7\u001d4f>";
      g[9] = "V\u0007'pX4V\u00070,T;LL02T.K=am\u0000m";
      g[10] = ",E\u001d \u001f_\u001a`\u001d \b\u0003\u0016o\u0007k\b\u001d\u0016z\u0000\u001aYBB9H";
      g[11] = "\u0010%UL\fR\u0010%B\u0010\u0000]\nnB\u000e\u0000H\r\u001f\u0013QR\u0003";
      g[12] = "^A(9\u007f\u0002PHo1x\u0019\u001dI\"pE\u0014}V?\u0017.\tdUL3 ;WFN\u0018!\u0006jBP9@\u001aTHU\u0015n'gGumz.GkKa \u0007\u007f\u0016>dQ g]O1#$Z\u001d77F$Kt7\u0000`>``N3s\u000fKaE }\u001dBEAe$!\u0001m\\az\u0004xtO\u000ep";
      g[13] = float.class;
      h[13] = "java/lang/Float";
      g[14] = "PykQe\fPy|\ri\u0003J2|\u0013i\u0016MC-K;";
      g[15] = "w`\u000bl\\)w`\u001c0P&m+\u001c.P3jZMt\tp";
      g[16] = "J\u0010];)\u0001A\u001fLtN\u0003T\u0014L?u";
      g[17] = "@NhL5.NG/D25\u0003Fb\u00051&G\u001c*n\u001b+OE\u0016J;\u0004`J$`9-e_\u0017i4-cx\rLh3o\u001c#Q\f.JA\u0000G1)No\u0015Pi\u0005BCpw\u000fx\u0015o(rd+Z\u007f3\u0016:p\u0014\u001a\u0002N\u0015uX\u001d4E42^S7Y\b'Xi\bP\u00048dH/gi";
      g[18] = "\u0018I^xOs\u0013FO7.}\u0018MKm";
      g[19] = "&B{cAc&Bl?Ml<\tl!My;x9~\u0014";
      g[20] = "s@/\u0018?\u0004mH5W]\u0018jU";
      g[21] = "\u001a\f\rf\u0003so,\u0006i\u0012<\u000e\"\rb\u0016fz";
      g[22] = "\u0000\u0001FlP<\u000e\b\u0001dW'C\tL%l\u0018\u0014\u0002\u0007Bi2\t\u0015:Rt\u001c\u0005+\u0002q\f\u0006\u0014\u0001,`c8>4?cZd.P\u0018y_\u0006\n\n\"SZ\"(\u000e/4i7\"\u0000?b_\u001b \u0011YE\\!\u001e'\u001auc\u0018T3;JS$\u001d\u00130BP\u001b?(\nim6]R?s{\u0016*P\u000br]";
      g[23] = "7\u001b\u001c]`q7\u001b\u000b\u0001l~-P\u000b\u001flk*!YA; ";
      g[24] = ".[\\\u0014\u0006\u0013 R\u001b\u001c\u0001\bmSV]\u000e-\u0016L\u001c1\b-wnG\u0014:\u0012+V+\u001e\u0018\u000e\u0006L7#&\n\u000b\u000765\u0006+sl\u0000,\u0006O5uD\u0003\t*pt\"K-\u0019wmB#':,iA<\u00040\u0016w\u0016\u001e.=\u0011K\u0002O8\u0014*p\u0003\n=3\"\f\u0010\r\u0002(&\u0006\n\b[\r+\n\u00031\u0002";
      g[25] = long.class;
      h[25] = "java/lang/Long";
      g[26] = "\u0017t\u0004L/!\t|\u001e\u0003H \u0018g\u0013Yn&";
      g[27] = "\u0016H[2\u0016\u007f\u0016HLn\u001ap\f\u0003Lp\u001ae\u000br\u001d+C\"";
      g[28] = "$\u00044\u0003nZ$\u0004#_bU>O#Ab@9>r\u001e;";
      g[29] = "\u0003\u000b\u0005\u001b>\u007f\b\u0004\u0014TS\u007f\b\u0019\u0000";
      g[30] = "ispt\u0010dw{j;Xdmqr|Q\u007f-BtpZx`srp";
      g[31] = "Q#>NWB_*yFPY\u0012+4\u0007t\u0014xrDRPkU+|\u001bvT~\u0014s\u0015M\u001es5C\u0011h\u007f^>#Q\u0007yj\u000f{kr[Eps\u0014]uX0!rVI_6|\u0017\r^Z\u0003fhItX\u001eT\u0013t{\n#{t\u007fk\f\u0012|\u0016\u000eKL-~AWbM\u0016^s\u0007iX6)DT";
      g[32] = "4|'MPR4|0\u0011\\].70\u000f\\H)FaQ\t\u0003";
      g[33] = ".&{+2x /<#5cm.qb\u0003m1\u001b\u00177\u0010F2\rg\f5'\u0004\r\u0013%5~\u000b\":~+'0!\u0007*8@0\u0016d6oV\u0015\u0013\u001f\u0004\u0016]4\u001226<^\u0011\n\u001b)0e4\u0011;\u0003\u000bT1\u0000g2-{\n\u0014;\u0015\b]t\u000e\u001c\u007f\u000b\"v\u0011m4\fe\u000b\t7/l~)-$\u0015!";
      g[34] = "H\rje\u000e\u007fH\r}9\u0002pRF}'\u0002eU7(xU";
      g[35] = "H\nFW$}H\nQ\u000b(rRAQ\u0015(gU0\u0003K\u007f-";
      g[36] = "oyck\u0003\u0000oyt7\u000f\u000fu2t)\u000f\u001arC$|X_";
      g[37] = "\f3}\u000bT+\u0002::\u0003S0O;wBn-\u0010.7\u0011\u000bt\u00058+.E\u000b%n&\u0013J\u001d\b\u000ek6k\u000fYo\t\u001eLrQ`*\tR7S\u0002a\u000ePv\u000en\u0007\u000e|')\"e5J\u0015\u00035\u0006P\u000e-\td\u0003\u0012\u000e\u0012&o\u00111Q|'\u0017\u0004-\u0004r\u0002e\u0019^M\"\u000f\u001b\u00047J\u0013P!)'_";
      g[38] = "\fg(}Ju\fg?!Fz\u0016,??Fo\u0011]oj\u0011)";
      g[39] = "7+\u0019>\u0002W7+\u000eb\u000eX-`\u000e|\u000eM*\u0011\\'V\u0007";
      g[40] = "qT\rE\u001f*qT\u001a\u0019\u0013%k\u001f\u001a\u0007\u00130lnH\\Kq";
      g[41] = "Y\u0013YR]NW\u001a\u001eZZU\u001a\u001bS\u001bZrq,'X\u0001N[' H\u0000W\u0004D=w@YB\u0003\u0010sQf~&\u0015uvMXD2T@\u0018{&0Y\u0007oq\u0018\u0010fdcN=\u0019R\\NyF!\\_c}\u00113j[b\u0004\u0007DvRpc\u0019/\fEN\r\u001f\u000e\b\u0004\u0019A!\u0016k\u0002Ml'\u0005Gc";
      g[42] = "\u0000}\u0007\u000fEn\u0000}\u0010SIa\u001a6\u0010MIt\u001dGA\u0012\u00105";
      g[43] = "C\u0015xm@\u0012C\u0015o1L\u001dY^o/L\b^/:p\u0019";
      g[44] = "(*`;JN(*wgFA2awyFT5\u0010& \u001e\u0011";
      g[45] = "dUMa3?dUZ=?0~\u001eZ#?%yo\bxja";
      g[46] = double.class;
      h[46] = "java/lang/Double";
      g[47] = "vkM\u0006r?}d\\I\u001e<sf^\u00062";
      g[48] = "\f4/C\u0014\u0007\f48\u001f\u0018\b\u0016\u007f8\u0001\u0018\u001d\u0011\u000ei[L";
      g[49] = "\u0016y^\u000e\u0012A\u0016yIR\u001eN\f2IL\u001e[\u000bC\u001b\u0019L\u001f";
      g[50] = "hrIm9\u0019hr^15\u0016r9^/5\u0003uH\fzfB";
      g[51] = "{g\u0013%#0{g\u0004y/?a,\u0004g/*f]U>w";
      g[52] = "G\u00023\u0019\r\u007fG\u0002$E\u0001p]I$[\u0001eZ8v\u0005V/\r\u0004+V\u0013ev^\u007f\u0001P";
      g[53] = "\u001e\"mJem\u001e\"z\u0016ib\u0004iz\biw\u0003\u0018(V>=T$u\u0005{w/~!R9";
      g[54] = "|\u0017\u0018IM$r\u001e_AJ??\u001f\u0012\u0000ts}(\u0002ji\u001du\u0005^r\u001d\u001e#!GBE\u0005z\u001aCSw\u0018f5g\u001dA\u0012kK\u0005\u0014H(dB\u0002ar'd\u0000Yr^$W3B~q*e3~H\u0017 P b\\C\u001e \u000b[\u0011`2R\"z\u0011o\u001ft!cvK'IKZ\u0017bs{E\u0000^C";
      g[55] = "_?*&\u0003\u0004A70in\u001eY29$Y\u0018Z0";
      g[56] = ")~ww3\\'w0\u007f4Gjv}>\u000bI=Tn/\u0018d\u0005S\nc\u0017C\u000fSoum~q_)C,[>ao_\u0013u(b/T5K\u0014Y3+4u<)\nr\u0015t\u0011~:C,|\u0013A3J\u0014^\bB=\u007foi>q4U\bK\u0000n\u001cph|/z\u0018O\u0017K\u0011S\bt w\u0013C\u001bL\u0019";
      g[57] = "M|j\"{7Fs{m\u00114R\u007fp&";
      g[58] = "J<@{p&A3Q4\u0017>E/Wx2/";
      g[59] = "K}4\f\fZZuu\u0017kD\t8|USdk~hU\u0014MDjZ\u0013WB\u007f_F\r\u000fswLa:&G\u001eh[W\bOTzT\u0015/Q@Sg7'b\u001a]u/\u000f}YZ~2V\u001e\u0014qYUQQ\u0015PF\u0019\u0015fnP~0\u0006^fenS3kYK<\u0015 MIkHV,Lc+_k[\u001fY%8V\u000bHE*\u0005Q\b\u001cCp<\u0013\u0017Z_\u0014hR\fYAsx\nUO%";
      g[60] = "iq\u0018\nibxyY\u0011\u000e|+4[\u0010\u007fvJH\u00127\u007fV{#w\twF<(O\rkf7Db\u0012g`>RD\fIhCQ\u0012\u000f0INrW=O~jS\u0012+4I7gt]juiIRUl'egFWR{}q\u0012)^t8gt?JTJq[\u0014u'aS\u0011=>F6V\u0019m7y:\u007f\u0018\bps<s)\u0015\u007fi9~G\u0000nx\u0007$\u0019\u0016i'eg\u0010\bi\u0019";
      g[61] = "\u0019%\r ##\b-L;D=[`a\u007f{\u0002\rv[)&\u0002\u001c)a\u000ez\u0001\u0017\u0014N\u0017?<'\n{\t96\b0y&\u000b\u001a8|`\u0015/86\u0002n.\u001b(\u0013w\\\u0002$\u001fM\u001dn=?\u0011\f\nu\u0019\u00051-\u0007U!;\t(1]\u0001\u00157( \u0002:\t%Hrz+9\u0018\u0010\u000ep8\u000f<M\f_Gtf\u000b}\u0001z$1\u0017r<v5c\tpP(|gJL\u0002:xc\u0019/W=$`w4M7z>\u0019!\\&D7N>[9#=\u0006w^G~;J*X~<$\f6<?5(I*R*$9w";
      g[62] = "\u000eAoRV\u000f[F3Q8\u0012YX.\u0004Cl\u000fUl\u0005\u0002TNA-\f8";
      g[63] = "\ta\u007fg^S\u0002:$x=H\r\u007f||QzZ=&!\u0005-\u0012; gAF\u001f{g{=\u001d^\u007f-&\u0000M\tc\"\u001bMK_3~aP][>\u001c";
      g[64] = "m_/\u0013 \u00184Z)\u001aD\u0005q\u000f\u0003>4,:\u001f\fF\u00181\u0002y%3\n,%@\u0004D\u0001_:`\u000b:\u00141\u0013\u001b.\u0000\u001d:'\u001b9;\u0001\nd@\u00044\u001d&\u001cz%Ny,gG\u00053\u000b&\u0001]/\u0006:%%z\n=;\t f2A/9f{\u001b\u0018\u0000%:b6\u0006\u0002+?c80+^3N\u0012\u007f~\u0003`E-F<\u001c&YIN \u0010>\u001d%\u0016u\u000f:#";
      g[65] = "[\u0000Y\u0016\u0018$J\b\u0018\r\u007f:\u0019E\u001a\f\u000e0x9S+\u000e\u0010IR6\u0015\u0006\u0000\u000eY\u000e\u0011\u001a \u00055#\u000e\u0016&\f#\u0005\u00108.q S\u0013A\u000f|\u0003\u0016!>8X\"S7E\u000f\u0005\u00165A\u001b3[8\u0013I\u001daW\u0016\u0007K#=O\u0000S5/2\n\u00165#;\u0012x\u0000\u001a\b\u0004aS\"P!O\u0000\u0004'XqOaIXUL\u001f6UWh@\u000edKU\u0004\u001eG`\biV\fCd[\n\u0003\u000b\u001fg5\u0011\u0019\u0001A9[\u0004\b\u0010\u007f0\f\u001b\u000f\u000f\u0018:DR\nq\u0007.EW\u000e\u001f\u0012?Ti";
      g[66] = "q\u0013fAbj4\u0017kQ\u001av&Fk\r\\pd\u0011]{ejL;M\fXaL#OqEm;\u0018F@]\"EWKFh^M\fwvUasVS}$zXQKYp-z\ncSWo70i]VZV\u0007TeTld*gr}\u007fA\u0010_Rq(I[v^b,l\u0004dQSoDSQ< p7\fi\u0005boq\u0010\rDkc4\fcQzr\n";
      g[67] = ",\u001c\u001ex\u0015\u001fy\u001bB{{\u0019\u007f\u001dB$\u0017++Y\u001b\u007fE|(\u0002\u001f%\u001fEj\u001dY9{";
      g[68] = "\"H5jh+)\u0013nu\u000b0&V6qg\u0002q\u0014l/5U3[&(m;&J7\u0016";
      g[69] = "\f=l{;-\\jpt\u0006uQ\u007fp-jG\u0005;*t:\u0010\u0006`-,b)D\u007fk0\u0006";
      g[70] = "\u000eLj\u0017\t\r[K6\u0014g\u000b]M6K\u000b9\u000e\u000bh\u0013ZnLW.\u0014\u0003\u0011\u0000\u000b(Gg";
      g[71] = "OB<\u0017EK\u0017B:\u0018&\u0014@Z!NJ&\u0014\u001ex\u0015&\u000eN\u00178\u0019\\\u0010\u001d_<)D\u0015P\u0018\"\u0013\u001c\u0015V\u0017A";
      g[72] = "K28\b.0@ic\u0017M+O,;\u0013!\u0019\u0018naLqNG;0D2+D:a\u0004M";
      g[73] = "O(\u001fl\u001fQ[*Zo`JN0A5\fx\u0013w\u0010j`LI(F*\u001cON5\u001fR\u0002K^rBhZKX}!6QHS.Xk]E\u001eLLk\u0007WG+\\3^A#";
      g[74] = "a\u001axz@X1Mdu}\u0000<Xd,\u00112h\u001c<tLeoY8p\u0013\u0006:^ds}_2\u0019b/D\u001d-_~KM[-\u00159v\u001d\f1\u001a\u0004";
      g[75] = "=2\u0007-{\u0016-j^;\u001f\u0010,f\u001a<c\u0016*\u000b\u0001h`Ijj[k\u007f\u0018P";
      g[76] = "#Q\t\u000bq'}\u0018\rHM.\u007f\\R\u0012!\u001c+\u0018\u000bDMzc\u001bLI!$*\u001f\u000fu|:)^\u000e\u0019\"s-\u001d2";
      g[77] = "vhY(\u0000\u001e(!]k<\u0017*e\u00021P%~!Xo<\r$(\u001bfF\u0013w`\u001fV\r\u0003|g^:SJx$b";
      g[78] = "A/\u001e:R\u0007\\9\u001a70\u0018\\5Am\\*\bp\u001950\u001fU4\u001fi\nGU2\u0010\n";
      g[79] = "ts&pz ivr+\u0007;<&i7v1]Z \u0010v\u0011l1E.~\u0001+:}*b! VP5n')@v+@/TC (9\u000eY`e\u001aF9}A \f=\u000e uFzc2~[`re`rutp[<jc \u000eW3/uF\u0018C\u0013]ci3|`vA#\u001a7\u0001!D+Je:m4xp=:k;\u001b(c#.i!pc%!\nc;w`vdv*f^";
      g[80] = "J\u001ca&?wL\u001a0\u001e51y\u00143q0'Is$o$tC\u001d1~5J";
      g[81] = "Obj\u0013{(\u00020*\u001b\u00170Swu\u001e{\u0002\u00046$D,U\u000e5iH*h^buG\u0017-O{+\u001fy8^j\u0015";
      g[82] = "9pkZ\u000f[d|f\u0017m^0:p*\u0006X/$eU\u0016\u001d`.\fR\u001cRc'bG\rC]";
      g[83] = "Kg\u001f\u0014\u001dW\fm\u0019\u0018,W\u001f{B\u0014@eO7\u0018B,P\u0016z\u001c\u0010\u0016\b\u0016|\u0013s";
      g[84] = "qqHiF1`y\tr!/34\u000bsP%RHBTP\u0005c#'jX\u0015$(\u001fnD5/D2qH3&R\u0014of;[QBl\u001f\u001aVr\u0007^`-rSBH\u001b\u001a/g$>E&qI\u00026Ct}g\u00164}(eqBJq' g$\\e\u0007Rq\u000bwZtySA^\u0011\u0015.VI\u000e\u0011tc)D3A#\u007f&ykJ!/g\u001chKpo\u0018\u0001\u007fQtyv\u0014n@Jgi\t0G$rx\u0018\u000e";
      g[85] = "P`f\u001d\n@\u001a+8\u001c:[G&=\u001dVi\u0015keK:DX;mA\\@\u0013alz";
      g[86] = "\u0000ztA\\\u0000\u0014x1B#\u001b\u0001b*\u0018O)W'tG\u001c~V}w\u0019GG\u0014b1\u0005#";
      g[87] = "\b\u0014\u0018@)\u0013\u000b\u0015I\u0000V\u0013\u0000\u0003\u0013\u0017:!\\BMLV\u001f\u000f\u001c\u000f\u0013(\u0014TG\u0010p";
      g[88] = "~z*c2}'\u007f,jV`b*\u001er\u001c_#j\u0017q9?0T\ne4zva\u0013R\u0007y\u000bw0]\u000bI\tV%3if3L'u*d(67rg]\u000fTr3&y,X\u0016Q0G\u0014[\u00061.g\u007f^=V4n\tz\thm>\r\\\u0013D9uq:\u0013>hLwF*C\u0010Gti\t\u000ff;27q26l.8L558(buw*~4\u00064~&;(h!o7\u0005";
      g[89] = "FM\u0004Zd\u0002\u0001G\u0002VU\u0002\u0012QYZ90B\u0013\u0003\rU]\u001c\u0010_Yl\u001f\u0003VC=";
      g[90] = "\u0016i\u001aXi\u0018Lj\u0005\tS\u001f\u001a$\u0019`8\u0003\u00051\f\u001f(FJ;e";
      g[91] = "6A$\u001c\u001b\u0007u\n/]\\bjTi\u000f\u000f\u000fI\u001b\u001e<\u0018\u0000i\n.4/\u001eoD!&&\u0010~<(](\u0001D<+[\u0017\u0000O\u0013\b #>J)<\t\u000f\\f$')*\u001a>H\u0017\u0015\u0005=U\u0001x\n\b<0\u0000\u0005*\u000b+P\u00174.\u0005X77?%\f:2\u0012>7.\u0002\u007f6\u001f\u001f4/L!}\u001ceR1\u0004tXX\u0002f\u0018{e_\u00012\u001e!\\\u001d\u001et\u0002E\u001d\u0014\u00121\u001e+\b\u0005\u0003\u000f";
      g[92] = "=i/m,+c +.\u0010\"adtt|\u00106$%.,Gp~l+t8<\"jx\u0010v}#j/|(4')\u0013";
      g[93] = "tuI):{e}\b2]e60&\u0004\"cuw\u001cv'Oz{D\u0003\u0006?\u007fC\u00004&^ [\n\n%`u-\t\n\u0004F@M\u001d\u0016/kA|:37e`w\u001e>\u0016>Tx2\u0002fGZL!\u0015?<$D*5'I~mF\b\u0000z^PE\u000b\u0006ECu\u0002\"\u001eE@PD?\u001fL\\P\nNm>f-Es=iz\"xt>=|xA6!{`\u001c\u001d%60ey\u001e$gp\u001a";
      g[94] = "yadvL4!>7q|+s\">p\u0010\u0019$og(|u~ce{\u00113ud&\u0017E.#9or\u0002$%5^p\u000e,{d0t\u001e+n^1.\u000e)`9;fG,\u001e9!g\u001arz2/jDN";
      g[95] = "w\u0007\u0011\u0017E\u00183\u0000\b\u001f{\u0006'\u0006\u0011\u0011\u00174wK@F{\fs\b\u0016\b\u001c\u0006;A\u0013v\u0001Yq\u001dA\bK\u0012/\u001cq";
      g[96] = "!q<8s)ev%0M7qp<>!\u0005#7aaMn,w;g/-%i;Y";
      g[97] = "*\"B+B[iw\u0003)L#w~[87Boba01DnsY:}CyhBk\rEvkEW\u0002@\"`\r-\u001c\u0013jd=";
      g[98] = "Vi\u0012C\u0013)\u000fl\u0014Jw4J9\u0006R\u0006>+EOu\u0006\u001e\u001a.*K\u000e\u000e]%\u0012O\u0012.VI?P\u001e(__\u0019N0 \"\\OMI\u0001/\u007f\n\u007f66\u000b^OiM\u0001Vj)\u001f\u0013=\bD\u000f\u0017\u0015o\u0004j\u001b\u0015+3\u001c|Ok'<Yj)}3\u001c+|\u0006V\fo\u0000^L\u007fG\u000eW[D/Nk\u0006\u007f\u0017\u0015\u0012>\u0004/\u0014/\u000f \u0016+\u0012A\u001a1\u0007\u0015";
      g[99] = "\u001dQ\u000ez\u0007\u0010\u0017NC|{H\u0002USw\u0017zV\u0011\f+{]\t\u0016\u0003r\u0001@\u001f\u0012\u000e\u0010";
      g[100] = "/m7>4Skj.6\nM\u007fl78f\u007f)+j`3(#al!6D}(hb\n";
      g[101] = "\tDUD\u001bcY\u0010MKI\u0004UR\u0007\u0006\u000bu_3{O,u\u007f\u0002\u0010*\u0012}oE\u001b\u0012\u0016aONw?\tmIGa\u0019\u0017CA:bO\u0014:`7A\n&EW\u0013`O0>`NT)F`\\\u0010z\u000fNf\u000e\u001cT\u001bLXR\u0004BO2T]AT)$@}3B\u0006\u000f\u007f\u000e\u0018`L&4oOeDv4\u000e\u0002\u001aIKdY\u001e\u0015tHy\fEE\u0017\u001d~PF+\u0019OcH\u001aL\t\u0017:^~";
      g[102] = "'s?x~9d?{jp\u0005\u007f3*\u007fsyy5Gd'z&u&>$ewO";
      g[103] = "4f\u0017\u0016}( dR\u0015\u000235~IOn\u0001a2\u0010\u00118Va>QUfj\"r\u0015GhV";
      g[104] = "0\u001b\u000bX\tM!\u0013JCnSr^g\u0007Ql$H]Q\fl5\u0017gvPo>*Ho\u0015R\u000e4}q\u0013X!\u000e\u007f^!t\u0011Bfm\u0005V\u001f<hV1F:IZz\u000eqd#hE\u0015\u007f%4sa/_\u00049SY\u0011g\u0001\u000f[y?Y\u0001\u001e\u0004B#KaL|S\u0013v90v@%Rd2Y?^\b\"C\u0007\u0002\u000e_>L:G\u001fF`\u0014TR\u000eW^\nKOPP0\u001fZ^n\f=O\\[WN\"\t@?\u0016G.L\\Q\u0003V?r";
      g[105] = "^af\\\t*N9?Jm7^=fZ\u0000MX\"sA\u00042Hg<Km5B(?B\u0003 S9\u0001";
      g[106] = "\u0016 S\u00076mK\u007f\u000fZ2\u0001D\u007f\b\u001aY;\u001e \\b79S#]\u0006sn\u0014i\nb";
      g[107] = "nw.4;Q6(}3\u000bNd4t2g|3x%k\u000b\u0016t(ukpRs1}Ud\u0012{/j2nZ2*\u0014,e\u0011r$(k2WtHs*{M5,x$v\u0013\t";
      g[108] = "BsJ/\u0019pN#KoykI2[cy+GtP{@iX2L\u001fE!_.\b}\u0006(A.6";
      g[109] = "b{S0)\u0014:{U?JKmcNi&y1.\u0012\u000e(J}!M4pJ{..v;^>y@c*O\u0000";
      g[110] = "J;T\u0005Zk\rl\u0012\u000362^)\u000e\u0019Z\u0000\njQN\u000eW\r(REX4X/\u000eF6";
      g[111] = "\u0005=\fV%A\u0015eU@AM\u000fb\u0017G @\u0013\u0004\u0000T3C\u0001{\u0010\u0011|Ih|\u001a^\u007f@\u0006i\u000bOA";
      g[112] = "\"Af \u0011\u0016r\u0016z/,N\u007f\u0003zv@|+G\" \u0017+,\u0002&*BHy\u0005z),\u001b,\u0003+,\u0011K{\u001f$\u0011";
      g[113] = "47$)\r[%?e2jEvrg3\u001bO\u0017\u000e.\u0014\u001bo&eK*\u0013\u007fans.\u000f_j\u0002^1\u0003Yc\u0014x/-Q\u001e\u0017.,Tp\u00134k\u001e+G7\u0015.\bPpj!H~\u000eL4\u000fnv\b\u001e8!zt6B 7.\n:Me!H\u001c.m\u00177g7\u0011\u001e<\u0015-\u001eZ\u007fk\u0010%NZ\u001e&o(s\nI:`\u00156\u001bPd8{#\nAZ&d>TF43u/j\u001e'b. \tK >-N";
      g[114] = "t%\r >\u0006e-L;Y\u00186`N:(\u0012W\u001c\u0007\u001d(2fwb# \"!|Z'<\u0002*\u0010w80\u0004#\u0006Q&\u001e\f^\u0005\u0007%g-S&B\u0017\u0018\u001aw\u0007\u0007\u0001c-*3aw=\u0011t\u001dG\u007f;Cx3S}\u0005\u001f`%\u0007\u0003\t\u0010%3a\u0015\u001d0W%N>\"C|\u0007\u0004\u0017i\"+\u0002\fGiCf}\u0001z9\u0014zr<?(\r$*R*9\u001c\u001a#\u00055>\u0003})M|;}b=Ly?\u0013w,]G";
      g[115] = "sb{<z\u00144h}0K\u0014'~&<'&q;zkrq2s6e-\u001f'b'[";
      g[116] = "wPz\u0013\u000bB*Y#\u0002mM`M+\u0014\"ls\n~\f\r\u0019\u0013\u0018}#\u000fz\u0003\u000b\u00183\u0016m\u0003&<\u001c\u000fQ#\n?!U\u0015\f]\u00021\t\u0010\u0002\u0019$#<O\f\u0007'\u0007!R<\u0003\u0006\u0011\u0017F<$;-3k%#y#$U%;*2*l [\f+\tb\u0000\u00117*-q.-\u0003\u0014 J2\u001e\blVHqZ)\u0001\u0010Cv\u0019EV\u000e\u0015*\u0005|\u0014\u0011S6ay\\\u0016Or\u0003:U\bOL";
      g[117] = "\u0013HG;0)\u0002@\u0006 W7Q\r+dh\b\u0007\u001b\u001125\b\u0016D+\u0015i\u000b\u001dy\u0004\f,6-g1\u0012*<\u0002]3=\u0018\u00102\u0011*\u000e<2<o$5\b\"\u0019\u001a\u0016\u00197\u0015Gp$&,\u001b\u0006g?\u0002\u0016;'j\u001f:(\u0003\"\\\u0017\u001a\u0006=\"MH!\u001a/B\u001f00*\u0012\u001ac:#\u001c6Ga\u0015\\gl\u0001\u0010Ka7;\u001d\u001fv$&\"CG\u0018173}\u001b\u0015a16DY\n'-RC\\Jg91\u0016[\u0016dW";
      g[118] = "204R\u0001{#8uIfepuwH\u0017o\u0011\t>o\u0017O b[Q\u001f_gicU\u0003\u007fl\u0005NJ\u000fye\u0013hT!q\u0018\u0010>WXP\u00153{e'g1\u0012>s\\Pl&X\u0005\u0002l2\b~\r\u0004>>&j\u000f:b&0>q6mc&Xg\"M\u00110wL\u001d>:\u0012=eV_m\u001755V> h8\b\u0006i<g\u0005P\rkl&`S\f:,Y}D\u0016>:7hU\u0007\u0000$(u\u000b\u0000n19d5\u001eq,gc[\u000b`=Y";
      g[119] = "cOQ\t @:JW\u0000D]\u007f\u001fn\u001b\u001eQ\u0017\br(/x\u0019\fe\u001az|\u001cov%\u0005W-Bg%/Jc_pT4[kHh\u0007>T>\tM\u001a\nbm\u000bR:\u0003|\nvM9\u001c@,Y\u000b\"\u0006]\nX[/\u0002A\u001fQs\u0003\u000bA1\u000bT/tf\u000bqi\u0007\r{kxr!\u007fz?h\ret\u0006/\u0002\nX$Q3\r7_'\u00055W\u000e\u001d8C)3O\u00144\u00065]Z\u0005%8";
      g[120] = "7i>\u0017 \u0018&a\u007f\fG\u0006u,4\bx\u001fa?O>):9`W\u001d\u0006\u0011>=6.=\n38M?=\u001c5?4+\t\u0019fMh)8\u0013#9J\u001e6\u000ei\u007fr\u0013\u0018\t\u001arKI\u0018/\u001cbf.7\u0003\u000bZA\u001d<\\?fv*$>\u0017\u007fw\r(8\u0003{p\n!\u0013ei0\r:?\b;Sp~\u0003dg>\u00159\tbk\u000fJ$^?d6\b;\u0018#\u00003@<\u0004gbpI\"\u0004Y";
      g[121] = "\u001dx}agr\tz8b\u0018i\u001c`#8t[A'yg\u0018<O`rb%l\u0018|}_qn\u0012` !z5I\u007fC";
      g[122] = ">RTf\u0010{(\u001aFb|y.\u001f]\u007f\u0010K~Y\u0002(C\u001c>\u001c[}\u0007p3\u001c\u0006v| s\u0018Z&\u001ecz\u0006Z\u0018";
      g[123] = "}k_Qj`lc\u001eJ\r~?.V_3`z~4]S~}c<Id}w:4Y\u007fpVI\u0004\u000e`asP4{] oA\u0015Qg%COWz1BPG\u0005\b=_nZ\u0017FUwsi\u0010o|~U>U\u0007lqsL1KAxXAR[\u007fuk@\u0014hLx\\F\u0007yRft^\u00176=%o3S\u000bmrs<n\fn&ufWNq`i\u0002PK1 }a\u0005Lm#\u0013";
      g[124] = "%h7IYOa|4\r(X6x9RDjd;`\f(X0oiJM[1>)5";
      g[125] = "_\"QI8n\u0018(WE\tn\u000b>\fIe\\[rT\u0013\ts\u00172RHgf\u0006#l";
      g[126] = "^\ttg{[\u0000Ive\u001cXQM\u007fppj\u0005\b.*&=\f\u000fc&!\u0000\\X\u007f)\u001cEMA!qrP\\P\u001f";
      g[127] = "2mz\u0007R^/{~\n0A/w%P\\s{2|\u000f0\\3{{Q^I\"jE";
      g[128] = "\u0010wzO\u0004!Jte\u001e> \u00181C\u001aN<q2t\u0007\u0000&\u001f'e\u0016>";
      g[129] = "WZ\t#3)CXL L2VBWz \u0000\u000b\u0000\r$L5\u0003UGz*kCWE\u001d";
      g[130] = "^-E<\u001cr\u001c=\u00188\u007fg\n\u007f\u000e?\u000emk\u0003G\u0018\u000eMZh\"&\u0006]\u001dc\u001a\"\u001a}\u0016\u000f7=\u0016{\u001f\u0019\u0011#8sb\u001aG ARo9\u0002\u0012>eK\u0018G\u0004ER\u0016,!r\u001bnH\u0002\u0007z\u001d<D,\u0013x#`\\:G\u0006/o\u0019,!\u0010;Ok:\u000e;\u0004<@\u0018D\u0012O]\u0017\u001dLB\u0010;T4\u0002%\u001as\u001d1|;\u00118]?@|F~[S@r\u0004e\u00181\u0003{\u001ae&";
      g[131] = "Krm!y\f\u001b%q.DT\u00160qw(fBt) }1\u0007*i( NKvo{D\u0001E0 -yQ\u0012,/\u0010";
      g[132] = "M\u000b(RdQ\u0018\ftQ\nW\u001e\nt\u000efeJN-T12M\u000b(RdQ\u0018\ftQ\n";
      g[133] = "E;l\u001b7n\u0015lp\u0014\n6\u0018ypMf\u0004I;-\u0017:SDt+T6?\u001a=/\u0017\n";
      g[134] = "\u001elb>}XF319MG\u0014/88!uCb`bM\u0019\u0019nc3 _\u0012i _tBD4i:3HB8X0tP\u001e-?:<\u0019\u001bS? =DE74.0\u001ay";
      g[135] = "\u0000\fx{k,P[dtVt]Nd-:F\t\n>tm\u0011\nQ9,2(HN\u007f0V";
      g[136] = "wj&\u000b\u0015\u001b;c~\u0018j\u0012fwC'#>\u0004bD(\u0000\u000e$\u0001&\u001a\u0015+r2U\u0012Q+\u00122R\u0005R\u001b\u0001:Y\u001dR;:\u0011V\u000f:\u0019;7a;U'\b\u0005|120\u0001`(+4%\u0004'H;R\u0006s\u0018zH\t,\u0003\"p\u0012\u0018\u001e0\u0005h&\u0015O$\u001aX0*%t* M3%%\"wwP\u0014w=}N\u0012\u000b1!\u0019M\tJ,? \u000f\u0016\f0[a\u0006\u001aI,5t\u0017\u000bw";
      g[137] = "\u000ftzO**\u0000#{M\u0010:\bd*^k-e $\u0019v$\\b;_j@_yzBty\u001df<^\u0010";
      g[138] = "\u001e\u001f\u001c\u0010AV\u001b\u001dO\u0000%F\u0018Yx\u001bAT\u0018%M\bWL\u001cZ]M\u0018Fu";
      g[139] = "7\\N-\u0013\u00104OFx-pi]\u001d8\u0015\\\u001aMltg\u001f\u001fK_5K\u0013;Gg\u0007kG\"bmsWi!PH\rJp\u0018\u0014HpN\u00112q\u0016s\u0010j#CQ\tiBgG@+t|8Lr\u000b\u001cI\u0019Gju_WhGf2\u007fm\u001e@g*|e\u0004~\u0014.Ii\nQa;W\u0016:\u0017\u007fIMD)S\u00119KK*T-sN\u0013>H\u00141QU\",";
      g[140] = "\u000f\u000e\u0003&\u000em\u001e\u0006B=isMK@<\u0018y,7\t\u001b\u0018Y\u001d\\l%\u0010IZWT!\fiQ;y>\u0000oX-_ .g%.\t#WF(\rL\u0011(q\f,\t\u0007SFQ\u0018oq\rz\u000f6Iy\u000b(\u0003\u0018]{5t\u001b\u000e\t\u00059{^\u0018o\u0013-[,\u000e@8\u0012(\u0007,\n\u0011YIP)\u0002AY(\u001dV\u000f|\t\u007f\u0001Y2{\n+\u0007\u0003\u000b9\u0015m\u001bgJ0\u0019(\u0007\t_!\b\u0016\u0019\u0016B\u007f\u000fx\f\u0007SA\r'\u0006\u0017P8P+\u000bZ2qWjPZ\u000f!\u0000v_g";
      g[141] = "vJTq!Ef\u0012\rgEC`>Vq9S\u001b\u000bBy{Du\u001eShE";
      g[142] = "ef(\nQ\\514\u0005l\u00048$4\\\u00006l`l\u0005]ao;i]\bX-$/Al[6e2_U\u0019)#.;V\u0002h>0\u0002\u0014\u001d.\"T\u000bR\u001ddei[\u0005\u0001kX";
      g[143] = "\u001a$\u0016Av*Js\nNKrGf\n\u0017'@\u0013\"PNs\u0017\u0010yW\u0016/.Rf\u0011\nK";
      g[144] = "&25g\u0006\bb5,o8\u0016v35aT$%vm:8\u001c\"=2x_\u0016jt7\u0006\u0004C`(kdGJ~(U";
      g[145] = "L\u001do\u0000\u0017HYA`\u0000s\u001cT\u0019t\u0002\u001a\u0010m\u0017t\u0012\u001evK\u000f`Q\u0015\u0018^\u001eqo";
      g[146] = "\u0013\u0016\u0012\u0011d}\u0002\u001eS\n\u0003cQS{\u0018g^\u001c?\u001a\b^V\u0016\u0006C\u00139^=%\u001cOrXG?]-N?<C\u0012\n<k\u000f\u0011^=XF\r\u0012\u001a\u001bY@03e\b~z\u0010F\u001f\u0011\\=D6\u0013\u000fH} \u0004\u001e*m~#-r:^W\u0017\u0014^\u0004m6M?L\u001fa\\0\u000fZ*`?\u00054Mv38\u0001N\u001eKco\u001dA#\u000ervC\u0019M\u001bcg}";
      g[147] = "#W\u007f|\u0010m>R+'mvk\u00020;\u001c|\n~y\u001c\u001c\\;\u0015\u001c\"\u0014L|\u001e$&\blwr\t9\u0004j~d/'*b\u0003gy$SC\u000eD<\u0016,t*ey\u0000WCwQ\u001fv\t\u007f)\u007f9~\u000f-%Q-|1q=Gy\u0002=~xQ\u001f\u0014)^\nG0?\u0016-!ez\u0016]Lv`rF\u000fw:\u0010!|Ww<\u001fBvSov\u0013\u007f&\u0004sy. \"\u0010-$\u0014x\"\u0016\"G";
      g[148] = "&M-ZSh6\u0015tL7h%t'E\\7!\b{@\\}K\u0019sEOk,\t+\u001cY\u000f";
      g[149] = "\u0011N|ulp\u001a\u0015'j\u000fk\u0015P\u007fncYC\u0015 1>\u000e\u0000]o7i`\u0015L~\t";
      g[150] = "P^j\u0013\u0006(@\u00063\u0005b P\u001bC\n\u00184Agf\u0011\u0010*T\u0018vT_ =";
      g[151] = "t{e\u0000;\u0000x+d@[\u0004>mD\bd;h{~^9;y$Dye8r\u0019k` \u0005B\u0007^~&\u000fm=\\Q\u0014#]qEb0\u0001S\u000fKY\u0004\u0011vzyu;&(\u0010KJ (i\u0007Pn\u001a\bH\npV$0M<xv\n\u000eM-'M\u0016\u001c-\u007f_\\&!u\u0003UO\u0010\u0005(\u0001z0;\u000bc>%@=\u0004`9\u0019\n8\\t% H'\u001ahAaA+_t/tP:a";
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
               case 0 -> 34;
               case 1 -> 0;
               case 2 -> 47;
               case 3 -> 30;
               case 4 -> 22;
               case 5 -> 44;
               case 6 -> 2;
               case 7 -> 61;
               case 8 -> 19;
               case 9 -> 20;
               case 10 -> 53;
               case 11 -> 45;
               case 12 -> 40;
               case 13 -> 31;
               case 14 -> 37;
               case 15 -> 35;
               case 16 -> 26;
               case 17 -> 12;
               case 18 -> 49;
               case 19 -> 32;
               case 20 -> 50;
               case 21 -> 59;
               case 22 -> 10;
               case 23 -> 9;
               case 24 -> 23;
               case 25 -> 42;
               case 26 -> 25;
               case 27 -> 60;
               case 28 -> 46;
               case 29 -> 55;
               case 30 -> 6;
               case 31 -> 18;
               case 32 -> 14;
               case 33 -> 56;
               case 34 -> 38;
               case 35 -> 58;
               case 36 -> 13;
               case 37 -> 28;
               case 38 -> 43;
               case 39 -> 21;
               case 40 -> 33;
               case 41 -> 63;
               case 42 -> 11;
               case 43 -> 16;
               case 44 -> 1;
               case 45 -> 51;
               case 46 -> 57;
               case 47 -> 52;
               case 48 -> 17;
               case 49 -> 3;
               case 50 -> 7;
               case 51 -> 36;
               case 52 -> 41;
               case 53 -> 29;
               case 54 -> 5;
               case 55 -> 62;
               case 56 -> 24;
               case 57 -> 27;
               case 58 -> 48;
               case 59 -> 8;
               case 60 -> 39;
               case 61 -> 15;
               case 62 -> 54;
               default -> 4;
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19567;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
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
            "me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd"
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
         if (var6 != 162 && var6 != 200 && var6 != 235 && var6 != 249) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 't') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'x') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 162) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 200) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 235) {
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Block param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: instanceof net/minecraft/block/CraftingTableBlock
      // 04: ifne 85
      // 07: aload 0
      // 08: instanceof net/minecraft/block/AnvilBlock
      // 0b: ifne 85
      // 0e: goto 15
      // 11: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14: athrow
      // 15: aload 0
      // 16: instanceof net/minecraft/block/ButtonBlock
      // 19: ifne 85
      // 1c: goto 23
      // 1f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 22: athrow
      // 23: aload 0
      // 24: instanceof net/minecraft/block/AbstractPressurePlateBlock
      // 27: ifne 85
      // 2a: goto 31
      // 2d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 30: athrow
      // 31: aload 0
      // 32: instanceof net/minecraft/block/BlockWithEntity
      // 35: ifne 85
      // 38: goto 3f
      // 3b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3e: athrow
      // 3f: aload 0
      // 40: instanceof net/minecraft/block/BedBlock
      // 43: ifne 85
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: aload 0
      // 4e: instanceof net/minecraft/block/FenceGateBlock
      // 51: ifne 85
      // 54: goto 5b
      // 57: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5a: athrow
      // 5b: aload 0
      // 5c: instanceof net/minecraft/block/DoorBlock
      // 5f: ifne 85
      // 62: goto 69
      // 65: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 68: athrow
      // 69: aload 0
      // 6a: instanceof net/minecraft/block/NoteBlock
      // 6d: ifne 85
      // 70: goto 77
      // 73: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 76: athrow
      // 77: aload 0
      // 78: instanceof net/minecraft/block/TrapdoorBlock
      // 7b: ifeq 8d
      // 7e: goto 85
      // 81: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 84: athrow
      // 85: bipush 1
      // 86: goto 8e
      // 89: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 8c: athrow
      // 8d: bipush 0
      // 8e: ireturn
   }

   public Direction m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Direction var1, int var2) {
      return a<"x">(4387760316048896L)[(
            a(23587, 3032973547077079052L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(12459, 8194242349880573069L)
                  )
                  + (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(11084, 3949611011535824737L)
                        & a(12459, 8194242349880573069L)
                  )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
         )
         + (a<"t">(var1, 4716216203018757L) + var2) % a<"x">(4387760316048896L).length];
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Entity var0, Hand var1) {
      a<"t">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         var0,
         new EntityHitResult(var0),
         var1,
         6630609201288960L
      );
      a<"t">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         var0,
         var1,
         9486130155496235L
      );
      a<"t">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, var1, 10160228790442365L);
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Item param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: instanceof net/minecraft/item/EggItem
      // 04: ifne 4d
      // 07: aload 0
      // 08: instanceof net/minecraft/item/SnowballItem
      // 0b: ifne 4d
      // 0e: goto 15
      // 11: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14: athrow
      // 15: aload 0
      // 16: instanceof net/minecraft/item/EnderPearlItem
      // 19: ifne 4d
      // 1c: goto 23
      // 1f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 22: athrow
      // 23: aload 0
      // 24: instanceof net/minecraft/item/ExperienceBottleItem
      // 27: ifne 4d
      // 2a: goto 31
      // 2d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 30: athrow
      // 31: aload 0
      // 32: instanceof net/minecraft/item/ThrowablePotionItem
      // 35: ifne 4d
      // 38: goto 3f
      // 3b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3e: athrow
      // 3f: aload 0
      // 40: instanceof net/minecraft/item/TridentItem
      // 43: ifeq 55
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: bipush 1
      // 4e: goto 56
      // 51: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 54: athrow
      // 55: bipush 0
      // 56: ireturn
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param0, Vec3d param1, Direction param2, boolean param3, Hand param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 006: ifnull 029
      // 009: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 00c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 00f: ifnull 029
      // 012: goto 019
      // 015: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 018: athrow
      // 019: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 01c: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 01f: ifnonnull 02f
      // 022: goto 029
      // 025: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 028: athrow
      // 029: bipush 0
      // 02a: ireturn
      // 02b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02e: athrow
      // 02f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 032: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 035: aload 4
      // 037: ldc2_w 6715830023690409
      // 03a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w 6049127718789704
      // 042: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 5
      // 049: aload 5
      // 04b: instanceof net/minecraft/item/BlockItem
      // 04e: ifeq 065
      // 051: aload 5
      // 053: checkcast net/minecraft/item/BlockItem
      // 056: astore 7
      // 058: aload 7
      // 05a: ldc2_w 8752093493618273
      // 05d: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: goto 066
      // 065: aconst_null
      // 066: astore 6
      // 068: aload 0
      // 069: aload 6
      // 06b: bipush 0
      // 06c: ldc2_w 5935283013724910
      // 06f: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;ZJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifne 07d
      // 077: bipush 0
      // 078: ireturn
      // 079: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07c: athrow
      // 07d: iload 3
      // 07e: ifeq 094
      // 081: aload 2
      // 082: ifnonnull 094
      // 085: goto 08c
      // 088: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 08b: athrow
      // 08c: bipush 1
      // 08d: goto 095
      // 090: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 093: athrow
      // 094: bipush 0
      // 095: istore 7
      // 097: aload 2
      // 098: ifnonnull 0d3
      // 09b: iload 3
      // 09c: ifeq 0d1
      // 09f: goto 0a6
      // 0a2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a5: athrow
      // 0a6: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a9: getfield net/minecraft/client/MinecraftClient.field_1765 Lnet/minecraft/util/hit/HitResult;
      // 0ac: astore 9
      // 0ae: aload 9
      // 0b0: instanceof net/minecraft/util/hit/BlockHitResult
      // 0b3: ifeq 0ca
      // 0b6: aload 9
      // 0b8: checkcast net/minecraft/util/hit/BlockHitResult
      // 0bb: astore 8
      // 0bd: aload 8
      // 0bf: ldc2_w 7778941165498240
      // 0c2: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: goto 0cd
      // 0ca: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 0cd: astore 2
      // 0ce: goto 0d3
      // 0d1: bipush 0
      // 0d2: ireturn
      // 0d3: iload 7
      // 0d5: ifeq 0e0
      // 0d8: aload 0
      // 0d9: goto 0ea
      // 0dc: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: aload 2
      // 0e2: ldc2_w 7918032670890934
      // 0e5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 8
      // 0ec: aload 8
      // 0ee: ldc2_w 10283568410990772
      // 0f1: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: istore 9
      // 0f8: aload 1
      // 0f9: ifnonnull 12a
      // 0fc: aload 0
      // 0fd: ldc2_w 9382976856481430
      // 100: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 2
      // 106: ldc2_w 4980562924763239
      // 109: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3i; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w 6492420309800805
      // 111: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 119: ldc2_w 5447847090200324
      // 11c: invokedynamic t (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w 5359352486247026
      // 124: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: astore 1
      // 12a: iload 9
      // 12c: ifeq 157
      // 12f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 132: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 135: getfield net/minecraft/client/network/ClientPlayerEntity.field_3944 Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 138: new net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket
      // 13b: dup
      // 13c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 13f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 142: getstatic net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode.field_12979 Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;
      // 145: invokespecial net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket.<init> (Lnet/minecraft/entity/Entity;Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;)V
      // 148: ldc2_w 8615435625746367
      // 14b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: goto 157
      // 153: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 156: athrow
      // 157: bipush 1
      // 158: putstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs Z
      // 15b: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 15e: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 161: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 164: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 167: aload 4
      // 169: new net/minecraft/util/hit/BlockHitResult
      // 16c: dup
      // 16d: aload 1
      // 16e: iload 7
      // 170: ifeq 17b
      // 173: aload 2
      // 174: goto 184
      // 177: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 17a: athrow
      // 17b: aload 2
      // 17c: ldc2_w 9324344303749837
      // 17f: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: aload 8
      // 186: bipush 0
      // 187: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 18a: ldc2_w 7543948054647751
      // 18d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: astore 10
      // 194: bipush 0
      // 195: putstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs Z
      // 198: aload 10
      // 19a: instanceof net/minecraft/util/ActionResult$Success
      // 19d: ifeq 1ce
      // 1a0: aload 10
      // 1a2: checkcast net/minecraft/util/ActionResult$Success
      // 1a5: astore 11
      // 1a7: aload 11
      // 1a9: ldc2_w 7491944982760862
      // 1ac: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult$SwingSource; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: getstatic net/minecraft/util/ActionResult$SwingSource.field_52427 Lnet/minecraft/util/ActionResult$SwingSource;
      // 1b4: if_acmpne 1ce
      // 1b7: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1ba: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1bd: aload 4
      // 1bf: ldc2_w 10160228790442365
      // 1c2: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: goto 1ce
      // 1ca: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1cd: athrow
      // 1ce: iload 9
      // 1d0: ifeq 1fb
      // 1d3: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1d6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1d9: getfield net/minecraft/client/network/ClientPlayerEntity.field_3944 Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 1dc: new net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket
      // 1df: dup
      // 1e0: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1e3: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1e6: getstatic net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode.field_12984 Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;
      // 1e9: invokespecial net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket.<init> (Lnet/minecraft/entity/Entity;Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;)V
      // 1ec: ldc2_w 8615435625746367
      // 1ef: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: goto 1fb
      // 1f7: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1fa: athrow
      // 1fb: bipush 1
      // 1fc: ireturn
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos var0, Direction var1, boolean var2, Hand var3
   ) {
      return a<"x">(
         var0,
         null,
         var1,
         var2,
         var3,
         (
                  (int)(
                        b(3270, 1100147140467687117L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(12459, 8194242349880573069L)
                           )
                     )
                     & a(12459, 8194242349880573069L)
               )
               << a(11084, 3949611011535824737L)
            | (int)(
                  (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(11084, 3949611011535824737L)
                           & a(12459, 8194242349880573069L)
                     )
                     - b(26927, 7399623364580088619L)
               )
               & a(12459, 8194242349880573069L),
         4306779707799152L
      );
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos var0, Block var1, boolean var2
   ) {
      return a<"x">(var0, var1, var2, false, 8350781200809107L);
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param0, Block param1, boolean param2, boolean param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 31044
      // 004: ldc2_w 2283112013759591730
      // 007: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 00a: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: sipush 12459
      // 010: ldc2_w 8194242349880573069
      // 013: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 016: iand
      // 017: isub
      // 018: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01b: sipush 11084
      // 01e: ldc2_w 3949611011535824737
      // 021: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 024: iushr
      // 025: sipush 12459
      // 028: ldc2_w 8194242349880573069
      // 02b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 02e: iand
      // 02f: iadd
      // 030: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 033: ixor
      // 034: ldc2_w 8425678818863672
      // 037: invokedynamic x (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ifne 073
      // 03f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 042: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 045: ldc2_w 9120371864237833
      // 048: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/world/border/WorldBorder; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 0
      // 04e: ldc2_w 8868748646371651
      // 051: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ifeq 073
      // 059: goto 060
      // 05c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05f: athrow
      // 060: aload 0
      // 061: ldc2_w 5742761460819079
      // 064: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifne 079
      // 06c: goto 073
      // 06f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 072: athrow
      // 073: bipush 0
      // 074: ireturn
      // 075: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 078: athrow
      // 079: aload 0
      // 07a: ldc2_w 4923827101700138
      // 07d: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: i2f
      // 083: sipush 1188
      // 086: ldc2_w 465571436174833317
      // 089: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 08c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08f: sipush 11084
      // 092: ldc2_w 3949611011535824737
      // 095: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 098: iushr
      // 099: sipush 12459
      // 09c: ldc2_w 8194242349880573069
      // 09f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0a2: iand
      // 0a3: i2l
      // 0a4: lsub
      // 0a5: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a8: sipush 12459
      // 0ab: ldc2_w 8194242349880573069
      // 0ae: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0b1: iand
      // 0b2: i2l
      // 0b3: lsub
      // 0b4: l2i
      // 0b5: sipush 12459
      // 0b8: ldc2_w 8194242349880573069
      // 0bb: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0be: iand
      // 0bf: sipush 11084
      // 0c2: ldc2_w 3949611011535824737
      // 0c5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0c8: ishl
      // 0c9: sipush 17982
      // 0cc: ldc2_w 3206742280004285497
      // 0cf: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 0d2: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d5: sipush 11084
      // 0d8: ldc2_w 3949611011535824737
      // 0db: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0de: iushr
      // 0df: sipush 12459
      // 0e2: ldc2_w 8194242349880573069
      // 0e5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0e8: iand
      // 0e9: i2l
      // 0ea: lsub
      // 0eb: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ee: sipush 12459
      // 0f1: ldc2_w 8194242349880573069
      // 0f4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0f7: iand
      // 0f8: i2l
      // 0f9: ladd
      // 0fa: l2i
      // 0fb: sipush 12459
      // 0fe: ldc2_w 8194242349880573069
      // 101: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 104: iand
      // 105: ior
      // 106: ldc2_w 4569385855826061
      // 109: invokedynamic x (IJ)F bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: fcmpl
      // 10f: ifge 133
      // 112: aload 0
      // 113: ldc2_w 4923827101700138
      // 116: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 11e: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 121: ldc2_w 6109696719761193
      // 124: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: if_icmpge 139
      // 12c: goto 133
      // 12f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 132: athrow
      // 133: bipush 0
      // 134: ireturn
      // 135: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 138: athrow
      // 139: aload 1
      // 13a: ifnonnull 14c
      // 13d: ldc2_w 6980096492506057
      // 140: invokedynamic x (J)Lnet/minecraft/util/shape/VoxelShape; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: goto 166
      // 148: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14b: athrow
      // 14c: aload 1
      // 14d: ldc2_w 6144145114889627
      // 150: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 158: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 15b: getstatic net/minecraft/util/math/BlockPos.field_10980 Lnet/minecraft/util/math/BlockPos;
      // 15e: ldc2_w 4463368721538346
      // 161: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/shape/VoxelShape; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: astore 4
      // 168: aload 4
      // 16a: ldc2_w 8958386126860501
      // 16d: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ifeq 184
      // 175: new net/minecraft/util/math/Box
      // 178: dup
      // 179: aload 0
      // 17a: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 17d: goto 197
      // 180: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 183: athrow
      // 184: aload 4
      // 186: ldc2_w 5500850129219355
      // 189: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 0
      // 18f: ldc2_w 10347518885362476
      // 192: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: astore 5
      // 199: aload 1
      // 19a: ifnull 1b6
      // 19d: aload 1
      // 19e: checkcast me/mioclient/mixin/m$$8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO
      // 1a1: invokeinterface me/mioclient/mixin/m$$8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO.isCollidable ()Z 1
      // 1a6: ifne 1b6
      // 1a9: goto 1b0
      // 1ac: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1af: athrow
      // 1b0: bipush 1
      // 1b1: ireturn
      // 1b2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1b5: athrow
      // 1b6: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1b9: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 1bc: ldc_w net/minecraft/entity/Entity
      // 1bf: aload 5
      // 1c1: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q (Lnet/minecraft/entity/Entity;)Z, (Lnet/minecraft/entity/Entity;)Z ]
      // 1c6: ldc2_w 5152716443518023
      // 1c9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w 5334807364050720
      // 1d1: invokedynamic t (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: astore 6
      // 1d8: aload 6
      // 1da: ldc2_w 9042818828117211
      // 1dd: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ifeq 28a
      // 1e5: aload 6
      // 1e7: ldc2_w 6361020293759772
      // 1ea: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: checkcast net/minecraft/entity/Entity
      // 1f2: astore 7
      // 1f4: aload 5
      // 1f6: aload 7
      // 1f8: ldc2_w 5859415750682339
      // 1fb: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w 5608611555478494
      // 203: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ifne 224
      // 20b: aload 7
      // 20d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 210: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 213: if_acmpeq 224
      // 216: goto 21d
      // 219: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 21c: athrow
      // 21d: goto 1d8
      // 220: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 223: athrow
      // 224: aload 7
      // 226: instanceof net/minecraft/entity/projectile/ArrowEntity
      // 229: ifeq 233
      // 22c: goto 1d8
      // 22f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 232: athrow
      // 233: aload 7
      // 235: instanceof net/minecraft/entity/player/PlayerEntity
      // 238: ifeq 262
      // 23b: aload 7
      // 23d: ldc2_w 5859415750682339
      // 240: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: aload 5
      // 247: ldc2_w 7729553517542621
      // 24a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ifne 260
      // 252: goto 259
      // 255: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 258: athrow
      // 259: goto 1d8
      // 25c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 25f: athrow
      // 260: bipush 0
      // 261: ireturn
      // 262: aload 7
      // 264: instanceof net/minecraft/entity/decoration/EndCrystalEntity
      // 267: ifeq 27c
      // 26a: iload 3
      // 26b: ifeq 27c
      // 26e: goto 275
      // 271: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 274: athrow
      // 275: goto 1d8
      // 278: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 27b: athrow
      // 27c: iload 2
      // 27d: ifne 288
      // 280: bipush 1
      // 281: goto 289
      // 284: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 287: athrow
      // 288: bipush 0
      // 289: ireturn
      // 28a: bipush 1
      // 28b: ireturn
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param0, boolean param1, boolean param2, boolean param3, boolean param4, boolean param5, boolean param6
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 6207
      // 004: ldc2_w 2085619056532673560
      // 007: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 00a: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: sipush 12459
      // 010: ldc2_w 8194242349880573069
      // 013: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 016: iand
      // 017: ixor
      // 018: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01b: sipush 11084
      // 01e: ldc2_w 3949611011535824737
      // 021: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 024: ishr
      // 025: sipush 12459
      // 028: ldc2_w 8194242349880573069
      // 02b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 02e: iand
      // 02f: isub
      // 030: ldc2_w 6257712541925810
      // 033: invokedynamic x (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifne 041
      // 03b: bipush 0
      // 03c: ireturn
      // 03d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 040: athrow
      // 041: aload 0
      // 042: bipush 0
      // 043: bipush 1
      // 044: bipush 0
      // 045: ldc2_w 9997483465428513
      // 048: invokedynamic t (Ljava/lang/Object;IIIJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: astore 7
      // 04f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 052: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 055: aload 7
      // 057: ldc2_w 8515283442226462
      // 05a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w 5108291510480090
      // 062: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: astore 8
      // 069: iload 4
      // 06b: ifeq 092
      // 06e: aload 8
      // 070: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 073: if_acmpeq 0a0
      // 076: goto 07d
      // 079: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07c: athrow
      // 07d: aload 8
      // 07f: getstatic net/minecraft/block/Blocks.field_10036 Lnet/minecraft/block/Block;
      // 082: if_acmpeq 0a0
      // 085: goto 08c
      // 088: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 08b: athrow
      // 08c: bipush 0
      // 08d: ireturn
      // 08e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 091: athrow
      // 092: aload 8
      // 094: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 097: if_acmpeq 0a0
      // 09a: bipush 0
      // 09b: ireturn
      // 09c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09f: athrow
      // 0a0: iload 1
      // 0a1: ifeq 143
      // 0a4: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a7: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0aa: aload 0
      // 0ab: bipush 0
      // 0ac: sipush 13976
      // 0af: ldc2_w 6389839925290334975
      // 0b2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0b5: sipush 11084
      // 0b8: ldc2_w 3949611011535824737
      // 0bb: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0be: iushr
      // 0bf: sipush 12459
      // 0c2: ldc2_w 8194242349880573069
      // 0c5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0c8: iand
      // 0c9: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cc: sipush 11084
      // 0cf: ldc2_w 3949611011535824737
      // 0d2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0d5: iushr
      // 0d6: sipush 12459
      // 0d9: ldc2_w 8194242349880573069
      // 0dc: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0df: iand
      // 0e0: ixor
      // 0e1: sipush 11084
      // 0e4: ldc2_w 3949611011535824737
      // 0e7: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0ea: ishl
      // 0eb: sipush 30099
      // 0ee: ldc2_w 7868720496913856995
      // 0f1: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0f4: sipush 12459
      // 0f7: ldc2_w 8194242349880573069
      // 0fa: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0fd: iand
      // 0fe: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 101: sipush 12459
      // 104: ldc2_w 8194242349880573069
      // 107: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 10a: iand
      // 10b: isub
      // 10c: sipush 12459
      // 10f: ldc2_w 8194242349880573069
      // 112: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 115: iand
      // 116: ior
      // 117: bipush 0
      // 118: ldc2_w 9997483465428513
      // 11b: invokedynamic t (Ljava/lang/Object;IIIJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w 8515283442226462
      // 123: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w 5108291510480090
      // 12b: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 133: if_acmpeq 143
      // 136: goto 13d
      // 139: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13c: athrow
      // 13d: bipush 0
      // 13e: ireturn
      // 13f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 142: athrow
      // 143: new net/minecraft/util/math/Box
      // 146: dup
      // 147: aload 7
      // 149: ldc2_w 9534653606137431
      // 14c: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: i2d
      // 152: aload 7
      // 154: ldc2_w 4923827101700138
      // 157: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: i2d
      // 15d: aload 7
      // 15f: ldc2_w 10086898196639804
      // 162: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: i2d
      // 168: aload 7
      // 16a: ldc2_w 9534653606137431
      // 16d: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: bipush 1
      // 173: iadd
      // 174: i2d
      // 175: aload 7
      // 177: ldc2_w 4923827101700138
      // 17a: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: i2d
      // 180: iload 5
      // 182: ifeq 19d
      // 185: sipush 26481
      // 188: ldc2_w 5835088753466381684
      // 18b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 18e: ldc2_w 6867737462853589
      // 191: invokedynamic x (JJ)D bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 1ae
      // 199: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19c: athrow
      // 19d: sipush 27576
      // 1a0: ldc2_w 2193613352752978362
      // 1a3: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 1a6: ldc2_w 6867737462853589
      // 1a9: invokedynamic x (JJ)D bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: dadd
      // 1af: aload 7
      // 1b1: ldc2_w 10086898196639804
      // 1b4: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: bipush 1
      // 1ba: iadd
      // 1bb: i2d
      // 1bc: invokespecial net/minecraft/util/math/Box.<init> (DDDDDD)V
      // 1bf: astore 9
      // 1c1: bipush 0
      // 1c2: istore 10
      // 1c4: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1c7: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 1ca: ldc2_w 7277293613959139
      // 1cd: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w 7184724119348549
      // 1d5: invokedynamic t (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: astore 11
      // 1dc: aload 11
      // 1de: ldc2_w 9042818828117211
      // 1e1: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ifeq 2a1
      // 1e9: aload 11
      // 1eb: ldc2_w 6361020293759772
      // 1ee: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: checkcast net/minecraft/entity/Entity
      // 1f6: astore 12
      // 1f8: aload 12
      // 1fa: ldc2_w 8117670683357206
      // 1fd: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ifne 1dc
      // 205: aload 12
      // 207: ldc2_w 8831475490180122
      // 20a: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ifne 219
      // 212: goto 1dc
      // 215: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 218: athrow
      // 219: aload 12
      // 21b: ldc2_w 5859415750682339
      // 21e: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: astore 13
      // 225: aload 12
      // 227: instanceof net/minecraft/entity/player/PlayerEntity
      // 22a: ifeq 26b
      // 22d: aload 12
      // 22f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 232: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 235: if_acmpeq 26b
      // 238: goto 23f
      // 23b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 23e: athrow
      // 23f: iload 6
      // 241: ifeq 26b
      // 244: goto 24b
      // 247: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 24a: athrow
      // 24b: aload 13
      // 24d: sipush 3865
      // 250: ldc2_w 7783566119025212689
      // 253: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 256: ldc2_w 6867737462853589
      // 259: invokedynamic x (JJ)D bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w 5020459159496086
      // 261: invokedynamic t (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: astore 13
      // 268: goto 285
      // 26b: aload 12
      // 26d: instanceof net/minecraft/entity/decoration/EndCrystalEntity
      // 270: ifeq 285
      // 273: iload 3
      // 274: ifne 285
      // 277: goto 27e
      // 27a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 27d: athrow
      // 27e: goto 1dc
      // 281: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 284: athrow
      // 285: aload 13
      // 287: aload 9
      // 289: ldc2_w 7729553517542621
      // 28c: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ifeq 29e
      // 294: iinc 10 1
      // 297: goto 2a1
      // 29a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 29d: athrow
      // 29e: goto 1dc
      // 2a1: iload 2
      // 2a2: ifeq 2b1
      // 2a5: iload 10
      // 2a7: ifne 2b9
      // 2aa: goto 2b1
      // 2ad: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b0: athrow
      // 2b1: bipush 1
      // 2b2: goto 2ba
      // 2b5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b8: athrow
      // 2b9: bipush 0
      // 2ba: ireturn
   }

   public static Direction m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param0, boolean param1, boolean param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$IDJdzdutLn2LuqstCbtEAlvnPrEIDBcLlzxfqnbJWjOhM5DOS5OppWe6Pk5CC8WWlOy1BUAVE8lRt1UpYxyEklX28BJLrLzwu [Lnet/minecraft/util/math/Direction;
      // 003: astore 3
      // 004: aload 3
      // 005: arraylength
      // 006: istore 4
      // 008: bipush 0
      // 009: istore 5
      // 00b: iload 5
      // 00d: iload 4
      // 00f: if_icmpge 1f8
      // 012: aload 3
      // 013: iload 5
      // 015: aaload
      // 016: astore 6
      // 018: aload 0
      // 019: aload 6
      // 01b: ldc2_w 4980562924763239
      // 01e: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3i; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w 9253892616106577
      // 026: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w 4923827101700138
      // 02e: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: i2f
      // 034: sipush 28898
      // 037: ldc2_w 6185504738208744172
      // 03a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 03d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 040: sipush 30925
      // 043: ldc2_w 1237101508608341178
      // 046: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 049: iand
      // 04a: i2l
      // 04b: lsub
      // 04c: l2i
      // 04d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 050: sipush 8476
      // 053: ldc2_w 250559867043310935
      // 056: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 059: iushr
      // 05a: sipush 12459
      // 05d: ldc2_w 8194242349880573069
      // 060: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 063: iand
      // 064: sipush 12459
      // 067: ldc2_w 8194242349880573069
      // 06a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 06d: iand
      // 06e: ixor
      // 06f: sipush 11084
      // 072: ldc2_w 3949611011535824737
      // 075: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 078: ishl
      // 079: sipush 18418
      // 07c: ldc2_w 3169824281863992827
      // 07f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 082: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 085: sipush 11084
      // 088: ldc2_w 3949611011535824737
      // 08b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 08e: iushr
      // 08f: sipush 12459
      // 092: ldc2_w 8194242349880573069
      // 095: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 098: iand
      // 099: i2l
      // 09a: lsub
      // 09b: l2i
      // 09c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09f: sipush 12459
      // 0a2: ldc2_w 8194242349880573069
      // 0a5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0a8: iand
      // 0a9: sipush 12459
      // 0ac: ldc2_w 8194242349880573069
      // 0af: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0b2: iand
      // 0b3: ixor
      // 0b4: ior
      // 0b5: ldc2_w 4569385855826061
      // 0b8: invokedynamic x (IJ)F bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: fcmpl
      // 0be: iflt 0c8
      // 0c1: goto 1f2
      // 0c4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: aload 6
      // 0cb: ldc2_w 7918032670890934
      // 0ce: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: astore 7
      // 0d5: iload 2
      // 0d6: ifeq 109
      // 0d9: getstatic me/mioclient/m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC.m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP Lme/mioclient/m$$QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC;
      // 0dc: aload 7
      // 0de: aload 6
      // 0e0: ldc2_w 9324344303749837
      // 0e3: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w 7168243966728899
      // 0eb: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w 6948856873732073
      // 0f3: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifne 109
      // 0fb: goto 102
      // 0fe: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 101: athrow
      // 102: goto 1f2
      // 105: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 108: athrow
      // 109: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$yuD7DQGnlSifdHSHGJjXTYajTSiyYO69Q1npWl5zdtnKX4Ns5ZbVz0NwVy5YkxqEVBR5uBl73xMbT4ym2ghXgMrohoNSptDzl Lme/mioclient/m$$P8lZ4NMVdwhV9U2SqfaNkhuwSSwGQ9eYz930lcu04EVluroVzoFAtZUatAHl3kARTxgU1ym5DyCPL5KTeSURolX9l3F8j76zg;
      // 10c: aload 7
      // 10e: sipush 24417
      // 111: ldc2_w 320841673329388898
      // 114: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 117: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: sipush 11084
      // 11d: ldc2_w 3949611011535824737
      // 120: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 123: iushr
      // 124: sipush 12459
      // 127: ldc2_w 8194242349880573069
      // 12a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 12d: iand
      // 12e: i2l
      // 12f: lsub
      // 130: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 133: sipush 12459
      // 136: ldc2_w 8194242349880573069
      // 139: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 13c: iand
      // 13d: i2l
      // 13e: lsub
      // 13f: l2i
      // 140: sipush 12459
      // 143: ldc2_w 8194242349880573069
      // 146: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 149: iand
      // 14a: sipush 11084
      // 14d: ldc2_w 3949611011535824737
      // 150: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 153: ishl
      // 154: sipush 3763
      // 157: ldc2_w 7752432185447480511
      // 15a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 15d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 160: sipush 11084
      // 163: ldc2_w 3949611011535824737
      // 166: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 169: iushr
      // 16a: sipush 12459
      // 16d: ldc2_w 8194242349880573069
      // 170: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 173: iand
      // 174: i2l
      // 175: lsub
      // 176: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 179: sipush 12459
      // 17c: ldc2_w 8194242349880573069
      // 17f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 182: iand
      // 183: i2l
      // 184: ladd
      // 185: l2i
      // 186: sipush 12459
      // 189: ldc2_w 8194242349880573069
      // 18c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 18f: iand
      // 190: ior
      // 191: ldc2_w 6436725239502248
      // 194: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ifne 1a3
      // 19c: goto 1f2
      // 19f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a2: athrow
      // 1a3: iload 1
      // 1a4: ifeq 1ef
      // 1a7: aload 7
      // 1a9: sipush 30692
      // 1ac: ldc2_w 5574289124110449572
      // 1af: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 1b2: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b5: bipush 2
      // 1b6: ishl
      // 1b7: ixor
      // 1b8: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1bb: bipush 1
      // 1bc: iushr
      // 1bd: ixor
      // 1be: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c1: bipush 1
      // 1c2: ishl
      // 1c3: ixor
      // 1c4: ldc2_w 4179871070303278
      // 1c7: invokedynamic x (Ljava/lang/Object;IJ)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aload 6
      // 1ce: ldc2_w 9324344303749837
      // 1d1: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w 7824275083015890
      // 1d9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ifne 1ef
      // 1e1: goto 1e8
      // 1e4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1e7: athrow
      // 1e8: goto 1f2
      // 1eb: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1ee: athrow
      // 1ef: aload 6
      // 1f1: areturn
      // 1f2: iinc 5 1
      // 1f5: goto 00b
      // 1f8: aconst_null
      // 1f9: areturn
   }

   public static BlockPos m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos var0, int var1, boolean var2, boolean var3
   ) {
      return a<"x">(var0, var1, var2, var3, (Predicate<BlockPos>)var0x -> true, 9883728241332059L);
   }

   public static BlockPos m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param0, int param1, boolean param2, boolean param3, Predicate param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 1
      // 01: istore 5
      // 03: iload 5
      // 05: iload 1
      // 06: if_icmpgt dd
      // 09: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$IDJdzdutLn2LuqstCbtEAlvnPrEIDBcLlzxfqnbJWjOhM5DOS5OppWe6Pk5CC8WWlOy1BUAVE8lRt1UpYxyEklX28BJLrLzwu [Lnet/minecraft/util/math/Direction;
      // 0c: astore 6
      // 0e: aload 6
      // 10: arraylength
      // 11: istore 7
      // 13: bipush 0
      // 14: istore 8
      // 16: iload 8
      // 18: iload 7
      // 1a: if_icmpge d7
      // 1d: aload 6
      // 1f: iload 8
      // 21: aaload
      // 22: astore 9
      // 24: aload 0
      // 25: aload 9
      // 27: iload 5
      // 29: ldc2_w 5263168111721326
      // 2c: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: astore 10
      // 33: aload 4
      // 35: aload 10
      // 37: ldc2_w 5796137085665478
      // 3a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifne 49
      // 42: goto d1
      // 45: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 48: athrow
      // 49: aload 10
      // 4b: iload 3
      // 4c: sipush 4340
      // 4f: ldc2_w 117805778213919880
      // 52: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 55: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 58: ixor
      // 59: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5c: sipush 22913
      // 5f: ldc2_w 1363339224922691039
      // 62: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 65: iand
      // 66: iushr
      // 67: sipush 25345
      // 6a: ldc2_w 96847574063067002
      // 6d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 70: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 73: ixor
      // 74: sipush 32476
      // 77: ldc2_w 1358423473378833054
      // 7a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 7d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 80: sipush 7567
      // 83: ldc2_w 169784932824895937
      // 86: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 89: iand
      // 8a: isub
      // 8b: ishl
      // 8c: ior
      // 8d: ldc2_w 8233676502187252
      // 90: invokedynamic x (Ljava/lang/Object;ZIJ)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ifnull d1
      // 98: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 9b: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 9e: ldc_w net/minecraft/entity/player/PlayerEntity
      // a1: new net/minecraft/util/math/Box
      // a4: dup
      // a5: aload 10
      // a7: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // aa: iload 2
      // ab: invokedynamic test (Z)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (ZLnet/minecraft/entity/player/PlayerEntity;)Z, (Lnet/minecraft/entity/player/PlayerEntity;)Z ]
      // b0: ldc2_w 5152716443518023
      // b3: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ldc2_w 9949379127602100
      // bb: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: ifeq d1
      // c3: goto ca
      // c6: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c9: athrow
      // ca: aload 10
      // cc: areturn
      // cd: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d0: athrow
      // d1: iinc 8 1
      // d4: goto 16
      // d7: iinc 5 1
      // da: goto 03
      // dd: aconst_null
      // de: areturn
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos var0, boolean var1, Hand var2
   ) {
      return a<"x">(
         var0,
         null,
         a<"x">(
            var0,
            (
                  ~(
                        (
                              (a(997, 5206061347015806855L) & a(12459, 8194242349880573069L)) << a(11084, 3949611011535824737L)
                                 | a(2436, 1281707585869497797L) >>> a(11084, 3949611011535824737L) & a(12459, 8194242349880573069L)
                           )
                           - (
                              ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & a(12459, 8194242349880573069L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(11084, 3949611011535824737L)
                        & a(12459, 8194242349880573069L)
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(12459, 8194242349880573069L)
               ),
            8682847576573208L
         ),
         var1,
         var2,
         4635135197320974L
      );
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Entity param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$IXFymR660C8AvtCoKBitsSwiW5Q9Z3d8NiSRPrGJF6Lqr8tEMYkpk7aN1bfupMncAaFE1DKrOYlpH1TX32mXyERLpnttjTbgI Lme/mioclient/m$$Q60NwpX5crKBVe0NTEFmRtXQsQdVCRv8mQ8MvNe16Xe87e9OQDmFLZ3doXEg0Y7Zs8SYeknLpvH924iqybOnJEKKCKrgOhxKI;
      // 003: aload 0
      // 004: ldc2_w 6312975358774443
      // 007: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: sipush 3301
      // 00f: ldc2_w 8374781606613909221
      // 012: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 015: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 018: sipush 11084
      // 01b: ldc2_w 3949611011535824737
      // 01e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 021: iushr
      // 022: sipush 12459
      // 025: ldc2_w 8194242349880573069
      // 028: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 02b: iand
      // 02c: i2l
      // 02d: lsub
      // 02e: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 031: sipush 12459
      // 034: ldc2_w 8194242349880573069
      // 037: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 03a: iand
      // 03b: i2l
      // 03c: lsub
      // 03d: l2i
      // 03e: sipush 12459
      // 041: ldc2_w 8194242349880573069
      // 044: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 047: iand
      // 048: sipush 11084
      // 04b: ldc2_w 3949611011535824737
      // 04e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 051: ishl
      // 052: sipush 12586
      // 055: ldc2_w 6039350095387018040
      // 058: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.b (IJ)J
      // 05b: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05e: sipush 11084
      // 061: ldc2_w 3949611011535824737
      // 064: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 067: iushr
      // 068: sipush 12459
      // 06b: ldc2_w 8194242349880573069
      // 06e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 071: iand
      // 072: i2l
      // 073: lsub
      // 074: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 077: sipush 12459
      // 07a: ldc2_w 8194242349880573069
      // 07d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 080: iand
      // 081: i2l
      // 082: ladd
      // 083: l2i
      // 084: sipush 12459
      // 087: ldc2_w 8194242349880573069
      // 08a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 08d: iand
      // 08e: ior
      // 08f: ldc2_w 9626601036301607
      // 092: invokedynamic t (Ljava/lang/Object;IIJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifne 09f
      // 09a: return
      // 09b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09e: athrow
      // 09f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$DaFrz7M06Li3nKNdHAxk2aJ3mflTG9aopnEOcqyRkHww4linmdgaICXeaqGjlUcaAGxYRlFOXq9Cr2VWh8MR1f62ltVDPlJao Lme/mioclient/m$$cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo;
      // 0a2: ldc2_w 5685206326411882
      // 0a5: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ifeq 13c
      // 0ad: aload 0
      // 0ae: instanceof net/minecraft/entity/player/PlayerEntity
      // 0b1: ifeq 13c
      // 0b4: goto 0bb
      // 0b7: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ba: athrow
      // 0bb: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$DaFrz7M06Li3nKNdHAxk2aJ3mflTG9aopnEOcqyRkHww4linmdgaICXeaqGjlUcaAGxYRlFOXq9Cr2VWh8MR1f62ltVDPlJao Lme/mioclient/m$$cFy0S2bS7U2m7bzc3O5IB0USk2GXplPOWMwkPbtlcMqUPwZdqWrImGD45wOTIHxHoiuNbH5qx8JEe1cGK4OtWr7Feso78ZhRo;
      // 0be: aload 0
      // 0bf: checkcast net/minecraft/entity/player/PlayerEntity
      // 0c2: sipush 3795
      // 0c5: ldc2_w 3268003984353706652
      // 0c8: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0cb: sipush 11084
      // 0ce: ldc2_w 3949611011535824737
      // 0d1: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0d4: iushr
      // 0d5: sipush 12459
      // 0d8: ldc2_w 8194242349880573069
      // 0db: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0de: iand
      // 0df: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e2: sipush 11084
      // 0e5: ldc2_w 3949611011535824737
      // 0e8: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0eb: iushr
      // 0ec: sipush 12459
      // 0ef: ldc2_w 8194242349880573069
      // 0f2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0f5: iand
      // 0f6: ixor
      // 0f7: sipush 11084
      // 0fa: ldc2_w 3949611011535824737
      // 0fd: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 100: ishl
      // 101: sipush 490
      // 104: ldc2_w 8905100765578448301
      // 107: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 10a: sipush 12459
      // 10d: ldc2_w 8194242349880573069
      // 110: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 113: iand
      // 114: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 117: sipush 12459
      // 11a: ldc2_w 8194242349880573069
      // 11d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 120: iand
      // 121: isub
      // 122: sipush 12459
      // 125: ldc2_w 8194242349880573069
      // 128: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 12b: iand
      // 12c: ior
      // 12d: ldc2_w 8200981483224115
      // 130: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: goto 13c
      // 138: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13b: athrow
      // 13c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 13f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 142: ldc2_w 6770320935219704
      // 145: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: return
   }

   public static Entity m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(BlockPos var0, int var1) {
      Iterator var2 = a<"t">(
         a<"t">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 7277293613959139L),
         7184724119348549L
      );

      Entity var3;
      while (true) {
         if (!a<"t">(var2, 9042818828117211L)) {
            return null;
         }

         var3 = (Entity)a<"t">(var2, 6361020293759772L);
         if (var3 instanceof EndCrystalEntity && a<"t">(a<"t">(var3, 5859415750682339L), new Box(var0), 7729553517542621L)) {
            try {
               if (var3.field_6012 < var1) {
                  continue;
               }
               break;
            } catch (InvalidIdentifierException var4) {
               throw a(var4);
            }
         }
      }

      a<"x">(
         var3,
         (
                  a(12310, 7228002502938688578L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & a(7567, 169784932824895937L)
               )
            | (
                  a(20568, 8663114795807644673L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << a(30060, 9099384310450075913L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(7567, 169784932824895937L)
                  ),
         8501196371803027L
      );
      return var3;
   }

   public static boolean m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      BlockPos var0, boolean var1, int var2
   ) {
      return a<"x">(var0, var1, Hand.field_5808, 8050551056940576L);
   }

   public static void m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(Entity var0, int var1) {
      a<"x">(var0, false, 4246158375672125L);
   }

   public static Block m$$VBwkgcl0rGho4ES7mWprsV2OzLphg9yLQNRYmPzcShJubmrcnxC6FlBD3OHXQSj46PZsrAly6NUrLD5MSMQardKMRD4yJDNDz(BlockPos var0, int var1) {
      try {
         if (var0 == null) {
            return null;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return a<"t">(
         a<"t">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, var0, 8515283442226462L),
         5108291510480090L
      );
   }

   public static boolean m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      BlockPos param0, Vec3d param1, Direction param2, boolean param3, Hand param4, int param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 006: ifnull 029
      // 009: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 00c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 00f: ifnull 029
      // 012: goto 019
      // 015: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 018: athrow
      // 019: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 01c: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 01f: ifnonnull 02f
      // 022: goto 029
      // 025: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 028: athrow
      // 029: bipush 0
      // 02a: ireturn
      // 02b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02e: athrow
      // 02f: aload 0
      // 030: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 033: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 036: aload 4
      // 038: ldc2_w 6715830023690409
      // 03b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w 6049127718789704
      // 043: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 7
      // 04a: aload 7
      // 04c: instanceof net/minecraft/item/BlockItem
      // 04f: ifeq 066
      // 052: aload 7
      // 054: checkcast net/minecraft/item/BlockItem
      // 057: astore 6
      // 059: aload 6
      // 05b: ldc2_w 8752093493618273
      // 05e: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: goto 067
      // 066: aconst_null
      // 067: bipush 0
      // 068: ldc2_w 5935283013724910
      // 06b: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;ZJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ifne 079
      // 073: bipush 0
      // 074: ireturn
      // 075: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 078: athrow
      // 079: iload 3
      // 07a: ifeq 090
      // 07d: aload 2
      // 07e: ifnonnull 090
      // 081: goto 088
      // 084: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 087: athrow
      // 088: bipush 1
      // 089: goto 091
      // 08c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 08f: athrow
      // 090: bipush 0
      // 091: istore 6
      // 093: aload 2
      // 094: ifnonnull 0f5
      // 097: aload 0
      // 098: sipush 21941
      // 09b: ldc2_w 970176787824417255
      // 09e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0a1: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a4: iload 5
      // 0a6: iand
      // 0a7: ixor
      // 0a8: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ab: iload 5
      // 0ad: ixor
      // 0ae: isub
      // 0af: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b2: iload 5
      // 0b4: ior
      // 0b5: ixor
      // 0b6: ldc2_w 4179871070303278
      // 0b9: invokedynamic x (Ljava/lang/Object;IJ)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: astore 7
      // 0c0: iload 3
      // 0c1: ifeq 0f3
      // 0c4: aload 7
      // 0c6: ldc2_w 9949379127602100
      // 0c9: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 0e2
      // 0d1: goto 0d8
      // 0d4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d7: athrow
      // 0d8: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 0db: goto 0ef
      // 0de: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0e1: athrow
      // 0e2: aload 7
      // 0e4: ldc2_w 10620674716930432
      // 0e7: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: checkcast net/minecraft/util/math/Direction
      // 0ef: astore 2
      // 0f0: goto 0f5
      // 0f3: bipush 0
      // 0f4: ireturn
      // 0f5: iload 6
      // 0f7: ifeq 102
      // 0fa: aload 0
      // 0fb: goto 10c
      // 0fe: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 101: athrow
      // 102: aload 0
      // 103: aload 2
      // 104: ldc2_w 7918032670890934
      // 107: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: astore 7
      // 10e: aload 7
      // 110: ldc2_w 10283568410990772
      // 113: invokedynamic x (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: istore 8
      // 11a: iload 8
      // 11c: ifeq 147
      // 11f: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 122: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 125: getfield net/minecraft/client/network/ClientPlayerEntity.field_3944 Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 128: new net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket
      // 12b: dup
      // 12c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 12f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 132: getstatic net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode.field_12979 Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;
      // 135: invokespecial net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket.<init> (Lnet/minecraft/entity/Entity;Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;)V
      // 138: ldc2_w 8615435625746367
      // 13b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: goto 147
      // 143: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 146: athrow
      // 147: aload 1
      // 148: ifnonnull 179
      // 14b: aload 0
      // 14c: ldc2_w 9382976856481430
      // 14f: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 2
      // 155: ldc2_w 4980562924763239
      // 158: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3i; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 6492420309800805
      // 160: invokedynamic x (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 168: ldc2_w 5447847090200324
      // 16b: invokedynamic t (Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w 5359352486247026
      // 173: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: astore 1
      // 179: aload 4
      // 17b: new net/minecraft/util/hit/BlockHitResult
      // 17e: dup
      // 17f: aload 1
      // 180: iload 6
      // 182: ifeq 18d
      // 185: aload 2
      // 186: goto 196
      // 189: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 18c: athrow
      // 18d: aload 2
      // 18e: ldc2_w 9324344303749837
      // 191: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 7
      // 198: bipush 0
      // 199: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 19c: ldc2_w 9213053910440003
      // 19f: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 1a7: sipush 30052
      // 1aa: ldc2_w 8307484428993542413
      // 1ad: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 1b0: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b3: bipush 1
      // 1b4: ishl
      // 1b5: ixor
      // 1b6: iload 5
      // 1b8: iadd
      // 1b9: sipush 24827
      // 1bc: ldc2_w 8556405386273762468
      // 1bf: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 1c2: iushr
      // 1c3: sipush 23077
      // 1c6: ldc2_w 8107227479667742276
      // 1c9: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 1cc: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1cf: bipush 1
      // 1d0: ishl
      // 1d1: ixor
      // 1d2: iload 5
      // 1d4: iadd
      // 1d5: sipush 18470
      // 1d8: ldc2_w 3198376728620565517
      // 1db: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 1de: ishl
      // 1df: ior
      // 1e0: iload 5
      // 1e2: bipush 4
      // 1e3: iushr
      // 1e4: ixor
      // 1e5: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e8: isub
      // 1e9: ldc2_w 4659600489686613
      // 1ec: invokedynamic t (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ifeq 2ef
      // 1f4: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 1f7: getfield me/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.m$$JcJFW5XyMrAcNl0PBGItP7w3wB8jFY0eNnZax7RmgDlQqb0ORslLR9xDsvE0wQsKQzRuD0Xvin39DSuiD6OCdsPeGB0JJfN0h Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1fa: ldc2_w 9759728389496497
      // 1fd: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: checkcast java/lang/Boolean
      // 205: ldc2_w 10219794804624798
      // 208: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: ifeq 2ef
      // 210: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 213: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 216: getfield net/minecraft/client/network/ClientPlayerEntity.field_6252 Z
      // 219: ifeq 2c9
      // 21c: goto 223
      // 21f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 222: athrow
      // 223: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 226: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 229: getfield net/minecraft/client/network/ClientPlayerEntity.field_6279 I
      // 22c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 22f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 232: checkcast me/mioclient/mixin/m$$hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J
      // 235: invokeinterface me/mioclient/mixin/m$$hJf6ZDyP4YffwCzULm1zccaHSp5Br6o9dfwlEsr1iZYU2T1oa9HHdEoPLhBrOxwo4Ngm5vGo4kluwJDkgZzV6CBT9R01yr51J.getSwingDuration ()I 1
      // 23a: sipush 25885
      // 23d: ldc2_w 6969404067534514485
      // 240: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 243: sipush 16408
      // 246: ldc2_w 8961860261177035896
      // 249: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 24c: ixor
      // 24d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 250: iload 5
      // 252: ixor
      // 253: isub
      // 254: iload 5
      // 256: sipush 7567
      // 259: ldc2_w 169784932824895937
      // 25c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 25f: iadd
      // 260: ixor
      // 261: sipush 32038
      // 264: ldc2_w 7014280453420265792
      // 267: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 26a: iushr
      // 26b: sipush 26207
      // 26e: ldc2_w 6255264070859041328
      // 271: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 274: sipush 20971
      // 277: ldc2_w 3472185453245177274
      // 27a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 27d: ixor
      // 27e: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 281: iload 5
      // 283: ixor
      // 284: isub
      // 285: iload 5
      // 287: sipush 7567
      // 28a: ldc2_w 169784932824895937
      // 28d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 290: iadd
      // 291: ixor
      // 292: sipush 7189
      // 295: ldc2_w 6122211397403168886
      // 298: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 29b: ishl
      // 29c: ior
      // 29d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2a0: sipush 18470
      // 2a3: ldc2_w 3198376728620565517
      // 2a6: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 2a9: iadd
      // 2aa: ixor
      // 2ab: idiv
      // 2ac: if_icmpge 2c9
      // 2af: goto 2b6
      // 2b2: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b5: athrow
      // 2b6: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2b9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2bc: getfield net/minecraft/client/network/ClientPlayerEntity.field_6279 I
      // 2bf: ifge 2ff
      // 2c2: goto 2c9
      // 2c5: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c8: athrow
      // 2c9: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2cc: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2cf: bipush -1
      // 2d0: putfield net/minecraft/client/network/ClientPlayerEntity.field_6279 I
      // 2d3: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2d6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2d9: bipush 1
      // 2da: putfield net/minecraft/client/network/ClientPlayerEntity.field_6252 Z
      // 2dd: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2e0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2e3: aload 4
      // 2e5: putfield net/minecraft/client/network/ClientPlayerEntity.field_6266 Lnet/minecraft/util/Hand;
      // 2e8: goto 2ff
      // 2eb: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2ee: athrow
      // 2ef: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2f2: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2f5: aload 4
      // 2f7: ldc2_w 10160228790442365
      // 2fa: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: iload 8
      // 301: ifeq 32c
      // 304: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 307: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 30a: getfield net/minecraft/client/network/ClientPlayerEntity.field_3944 Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 30d: new net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket
      // 310: dup
      // 311: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 314: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 317: getstatic net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode.field_12984 Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;
      // 31a: invokespecial net/minecraft/network/packet/c2s/play/ClientCommandC2SPacket.<init> (Lnet/minecraft/entity/Entity;Lnet/minecraft/network/packet/c2s/play/ClientCommandC2SPacket$Mode;)V
      // 31d: ldc2_w 8615435625746367
      // 320: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: goto 32c
      // 328: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32b: athrow
      // 32c: bipush 1
      // 32d: ireturn
   }

   public static boolean m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      BlockPos param0, boolean param1, boolean param2, int param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 14710
      // 004: ldc2_w 8445501261256127777
      // 007: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 00a: sipush 20971
      // 00d: ldc2_w 3472185453245177274
      // 010: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 013: ixor
      // 014: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 017: iload 3
      // 018: ixor
      // 019: isub
      // 01a: iload 3
      // 01b: sipush 7567
      // 01e: ldc2_w 169784932824895937
      // 021: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 024: iadd
      // 025: ixor
      // 026: sipush 21694
      // 029: ldc2_w 4071935430827514048
      // 02c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 02f: iushr
      // 030: sipush 18907
      // 033: ldc2_w 4172242206176740755
      // 036: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 039: sipush 20971
      // 03c: ldc2_w 3472185453245177274
      // 03f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 042: ixor
      // 043: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 046: iload 3
      // 047: ixor
      // 048: isub
      // 049: iload 3
      // 04a: sipush 7567
      // 04d: ldc2_w 169784932824895937
      // 050: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 053: iadd
      // 054: ixor
      // 055: sipush 23323
      // 058: ldc2_w 3321422455283980118
      // 05b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 05e: ishl
      // 05f: ior
      // 060: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 063: sipush 18470
      // 066: ldc2_w 3198376728620565517
      // 069: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 06c: iadd
      // 06d: ixor
      // 06e: ldc2_w 8425678818863672
      // 071: invokedynamic x (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ifne 09a
      // 079: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 07c: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 07f: ldc2_w 9120371864237833
      // 082: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/world/border/WorldBorder; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: aload 0
      // 088: ldc2_w 8868748646371651
      // 08b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifne 0a0
      // 093: goto 09a
      // 096: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 099: athrow
      // 09a: bipush 0
      // 09b: ireturn
      // 09c: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09f: athrow
      // 0a0: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a3: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0a6: ldc_w net/minecraft/entity/Entity
      // 0a9: new net/minecraft/util/math/Box
      // 0ac: dup
      // 0ad: aload 0
      // 0ae: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 0b1: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG (Lnet/minecraft/entity/Entity;)Z, (Lnet/minecraft/entity/Entity;)Z ]
      // 0b6: ldc2_w 5152716443518023
      // 0b9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w 5334807364050720
      // 0c1: invokedynamic t (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: astore 4
      // 0c8: aload 4
      // 0ca: ldc2_w 9042818828117211
      // 0cd: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ifeq 15e
      // 0d5: aload 4
      // 0d7: ldc2_w 6361020293759772
      // 0da: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: checkcast net/minecraft/entity/Entity
      // 0e2: astore 5
      // 0e4: new net/minecraft/util/math/Box
      // 0e7: dup
      // 0e8: aload 0
      // 0e9: invokespecial net/minecraft/util/math/Box.<init> (Lnet/minecraft/util/math/BlockPos;)V
      // 0ec: aload 5
      // 0ee: ldc2_w 5859415750682339
      // 0f1: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 5608611555478494
      // 0f9: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifne 11a
      // 101: aload 5
      // 103: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 106: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 109: if_acmpeq 11a
      // 10c: goto 113
      // 10f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 112: athrow
      // 113: goto 0c8
      // 116: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 119: athrow
      // 11a: aload 5
      // 11c: instanceof net/minecraft/entity/decoration/EndCrystalEntity
      // 11f: ifeq 134
      // 122: iload 2
      // 123: ifeq 134
      // 126: goto 12d
      // 129: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 12c: athrow
      // 12d: goto 0c8
      // 130: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 133: athrow
      // 134: aload 5
      // 136: instanceof net/minecraft/entity/projectile/ArrowEntity
      // 139: ifeq 143
      // 13c: goto 0c8
      // 13f: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 142: athrow
      // 143: aload 5
      // 145: instanceof net/minecraft/entity/player/PlayerEntity
      // 148: ifeq 151
      // 14b: bipush 0
      // 14c: ireturn
      // 14d: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 150: athrow
      // 151: iload 1
      // 152: ifeq 15b
      // 155: bipush 0
      // 156: ireturn
      // 157: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15a: athrow
      // 15b: goto 0c8
      // 15e: bipush 1
      // 15f: ireturn
   }

   public static Direction m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      BlockPos var0, boolean var1, int var2
   ) {
      return a<"x">(var0, var1, false, 7985606736213425L);
   }

   public static boolean m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(BlockPos var0, int var1) {
      return ((8ThfDQHSFd6C3u6wzYae6DSpyKgempIifKwaALYHqkNsDw8CyzEPO8KNL0zsZ5XQyfXdt7kUksVVD8SC1WaHDqLJ11mVjJJcO)a<"x">(
            var0,
            (
                  (
                           (a(15838, 1268491914010685874L) >>> a(14744, 5167592219165226492L) | a(5103, 4954539374129045419L) << a(6343, 8043343875242611854L))
                                 - (
                                    (
                                          (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   ^ var1
                                             )
                                             & a(22685, 6150453343475766518L)
                                       )
                                       << 2
                                 )
                              ^ var1
                        )
                        - (
                           (
                                 (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ var1
                                    )
                                    & a(6730, 6481640036318467606L)
                              )
                              << 1
                        )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               - (
                  (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ var1
                     )
                     & a(6730, 6481640036318467606L)
               ),
            6603996290565695L
         ))
         .isCollidable();
   }

   public static List m$$q60MFbe6wdivWp4kRCKnlZZPlYEn3tV4kfyfYvLxmOjTDK7AxLlTtFsQ579mT62x8LKzvOCLsSewKyc0PBtW1vCddwE5OeN7R(BlockPos param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: ldc2_w 4387760316048896
      // 007: invokedynamic x (J)[Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: ldc2_w 10462691176479292
      // 00f: invokedynamic x (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 017: astore 2
      // 018: ldc2_w 4387760316048896
      // 01b: invokedynamic x (J)[Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: astore 3
      // 021: aload 3
      // 022: arraylength
      // 023: istore 4
      // 025: bipush 0
      // 026: istore 5
      // 028: iload 5
      // 02a: iload 4
      // 02c: if_icmpge 118
      // 02f: aload 3
      // 030: iload 5
      // 032: aaload
      // 033: astore 6
      // 035: aload 0
      // 036: aload 6
      // 038: ldc2_w 7918032670890934
      // 03b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 7
      // 042: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 045: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 048: aload 7
      // 04a: ldc2_w 8515283442226462
      // 04d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 8
      // 054: aload 7
      // 056: bipush 83
      // 058: ldc2_w 3510479433122565247
      // 05b: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 05e: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 061: iload 1
      // 062: iadd
      // 063: ixor
      // 064: sipush 25289
      // 067: ldc2_w 599633012049063577
      // 06a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 06d: iushr
      // 06e: sipush 31517
      // 071: ldc2_w 2848226195023509304
      // 074: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 077: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07a: iload 1
      // 07b: iadd
      // 07c: ixor
      // 07d: sipush 23991
      // 080: ldc2_w 7562585797337813448
      // 083: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 086: ishl
      // 087: ior
      // 088: iload 1
      // 089: ixor
      // 08a: bipush 3
      // 08b: iushr
      // 08c: sipush 31517
      // 08f: ldc2_w 2848226195023509304
      // 092: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 095: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 098: iload 1
      // 099: iadd
      // 09a: ixor
      // 09b: sipush 25289
      // 09e: ldc2_w 599633012049063577
      // 0a1: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0a4: iushr
      // 0a5: sipush 31517
      // 0a8: ldc2_w 2848226195023509304
      // 0ab: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0ae: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b1: iload 1
      // 0b2: iadd
      // 0b3: ixor
      // 0b4: sipush 23991
      // 0b7: ldc2_w 7562585797337813448
      // 0ba: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0bd: ishl
      // 0be: ior
      // 0bf: iload 1
      // 0c0: ixor
      // 0c1: sipush 8302
      // 0c4: ldc2_w 5754725284603358244
      // 0c7: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 0ca: ishl
      // 0cb: ior
      // 0cc: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cf: ixor
      // 0d0: ldc2_w 8425678818863672
      // 0d3: invokedynamic x (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ifeq 0f7
      // 0db: aload 8
      // 0dd: ldc2_w 4837322637105162
      // 0e0: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ifeq 0f7
      // 0e8: goto 0ef
      // 0eb: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ee: athrow
      // 0ef: bipush 1
      // 0f0: goto 0f8
      // 0f3: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f6: athrow
      // 0f7: bipush 0
      // 0f8: istore 9
      // 0fa: iload 9
      // 0fc: ifeq 112
      // 0ff: aload 2
      // 100: aload 6
      // 102: ldc2_w 7414765917425664
      // 105: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: pop
      // 10b: goto 112
      // 10e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 111: athrow
      // 112: iinc 5 1
      // 115: goto 028
      // 118: aload 0
      // 119: ldc2_w 4923827101700138
      // 11c: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: bipush 1
      // 122: iadd
      // 123: i2f
      // 124: sipush 3229
      // 127: ldc2_w 7782590029671416024
      // 12a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 12d: iload 1
      // 12e: bipush 3
      // 12f: ishl
      // 130: ixor
      // 131: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 134: sipush 7126
      // 137: ldc2_w 6483222327029192610
      // 13a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (IJ)I
      // 13d: iushr
      // 13e: iadd
      // 13f: iload 1
      // 140: ixor
      // 141: ldc2_w 9710862204900698
      // 144: invokedynamic x (IJ)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14c: isub
      // 14d: ldc2_w 4569385855826061
      // 150: invokedynamic x (IJ)F bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: fcmpl
      // 156: ifle 16d
      // 159: aload 2
      // 15a: getstatic net/minecraft/util/math/Direction.field_11036 Lnet/minecraft/util/math/Direction;
      // 15d: ldc2_w 7414765917425664
      // 160: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: pop
      // 166: goto 16d
      // 169: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 16c: athrow
      // 16d: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 170: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 173: ldc2_w 7070672916651997
      // 176: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: getfield net/minecraft/util/math/Vec3d.field_1352 D
      // 17e: aload 0
      // 17f: ldc2_w 9382976856481430
      // 182: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: getfield net/minecraft/util/math/Vec3d.field_1352 D
      // 18a: dsub
      // 18b: dstore 3
      // 18c: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 18f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 192: ldc2_w 7070672916651997
      // 195: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: getfield net/minecraft/util/math/Vec3d.field_1350 D
      // 19d: aload 0
      // 19e: ldc2_w 9382976856481430
      // 1a1: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: getfield net/minecraft/util/math/Vec3d.field_1350 D
      // 1a9: dsub
      // 1aa: dstore 5
      // 1ac: dload 3
      // 1ad: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 1b0: dcmpl
      // 1b1: ifle 1c8
      // 1b4: aload 2
      // 1b5: getstatic net/minecraft/util/math/Direction.field_11039 Lnet/minecraft/util/math/Direction;
      // 1b8: ldc2_w 7414765917425664
      // 1bb: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: pop
      // 1c1: goto 1ff
      // 1c4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c7: athrow
      // 1c8: dload 3
      // 1c9: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 1cc: dneg
      // 1cd: dcmpg
      // 1ce: ifge 1e5
      // 1d1: aload 2
      // 1d2: getstatic net/minecraft/util/math/Direction.field_11034 Lnet/minecraft/util/math/Direction;
      // 1d5: ldc2_w 7414765917425664
      // 1d8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: pop
      // 1de: goto 1ff
      // 1e1: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1e4: athrow
      // 1e5: aload 2
      // 1e6: getstatic net/minecraft/util/math/Direction.field_11039 Lnet/minecraft/util/math/Direction;
      // 1e9: ldc2_w 7414765917425664
      // 1ec: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: pop
      // 1f2: aload 2
      // 1f3: getstatic net/minecraft/util/math/Direction.field_11034 Lnet/minecraft/util/math/Direction;
      // 1f6: ldc2_w 7414765917425664
      // 1f9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: pop
      // 1ff: dload 5
      // 201: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 204: dcmpl
      // 205: ifle 21c
      // 208: aload 2
      // 209: getstatic net/minecraft/util/math/Direction.field_11043 Lnet/minecraft/util/math/Direction;
      // 20c: ldc2_w 7414765917425664
      // 20f: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: pop
      // 215: goto 254
      // 218: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 21b: athrow
      // 21c: dload 5
      // 21e: getstatic me/mioclient/m$$uuofXHT9FYNXeVY9GRyin8mm495sCDkTG9yj2o2yNvnhpPmUREkcVCmMGGsyr5hlRaZC3e9dGgNq5Y0hH9SIlpU7KAwy691Ot.m$$JSSjUdAY9DqW9Y071y4yUuo9h5m2AdoMEbLyMaLrVR48VF740rDEtFfAMmSki2q8WV0mS3BV400REOm32KKgB5UgJntJ6aU2Q D
      // 221: dneg
      // 222: dcmpg
      // 223: ifge 23a
      // 226: aload 2
      // 227: getstatic net/minecraft/util/math/Direction.field_11035 Lnet/minecraft/util/math/Direction;
      // 22a: ldc2_w 7414765917425664
      // 22d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: pop
      // 233: goto 254
      // 236: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 239: athrow
      // 23a: aload 2
      // 23b: getstatic net/minecraft/util/math/Direction.field_11043 Lnet/minecraft/util/math/Direction;
      // 23e: ldc2_w 7414765917425664
      // 241: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: pop
      // 247: aload 2
      // 248: getstatic net/minecraft/util/math/Direction.field_11035 Lnet/minecraft/util/math/Direction;
      // 24b: ldc2_w 7414765917425664
      // 24e: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: pop
      // 254: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 257: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 25a: ldc2_w 7070672916651997
      // 25d: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 265: aload 0
      // 266: ldc2_w 4923827101700138
      // 269: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 271: getfield me/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.m$$j24PGe1nz7jmS7ZRtK0SEFR8KAy7DCZCCAVN0YxeOFgIYZY6HpooxmmNCfsuOEXyM41IrdpVG5RRqZTPaS7leHYExdaHJ0SgR Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 274: ldc2_w 9759728389496497
      // 277: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: getstatic me/mioclient/m$$SCr20r3rAitPOPj7f2n59vGTH0TgxFXILFiyp9DvJLq4hPWaBZnBzF0eyjjOMj8Unyak7GJq5Z9fWrcp0tNblG7NGWbYXzof0.m$$PI19glXH8C6J9CtIt9Nt54u2xvmUa6e1QhBvHawEcdULbmYGVbVTWHMQWU0svD6XDQor283E4eHt6lGgzvBvvJpeRHCnlH8Db Lme/mioclient/m$$SCr20r3rAitPOPj7f2n59vGTH0TgxFXILFiyp9DvJLq4hPWaBZnBzF0eyjjOMj8Unyak7GJq5Z9fWrcp0tNblG7NGWbYXzof0;
      // 27f: if_acmpne 28a
      // 282: bipush 1
      // 283: goto 28b
      // 286: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 289: athrow
      // 28a: bipush 0
      // 28b: iadd
      // 28c: i2d
      // 28d: dcmpg
      // 28e: ifge 2a5
      // 291: aload 2
      // 292: getstatic net/minecraft/util/math/Direction.field_11036 Lnet/minecraft/util/math/Direction;
      // 295: ldc2_w 7414765917425664
      // 298: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: pop
      // 29e: goto 2a5
      // 2a1: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a4: athrow
      // 2a5: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2a8: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2ab: ldc2_w 7070672916651997
      // 2ae: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: getfield net/minecraft/util/math/Vec3d.field_1351 D
      // 2b6: aload 0
      // 2b7: ldc2_w 4923827101700138
      // 2ba: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: i2d
      // 2c0: dcmpl
      // 2c1: ifle 2d8
      // 2c4: aload 2
      // 2c5: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 2c8: ldc2_w 7414765917425664
      // 2cb: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: pop
      // 2d1: goto 2d8
      // 2d4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2d7: athrow
      // 2d8: aload 2
      // 2d9: areturn
   }

   public static String m$$PKooEgCHKYl9jp3zjz2IAMDRSKHs1atJUZGZBticE1bIvX7lkQdCIGIp1DjqrKrRitTvSidsWPU318nqC1QgfgivKhL47XrF1(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-45, 64, 17, 54, 18, -24, 16, 107, 60, 69};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public static boolean m$$PflPiH1vUXcqhm2PHR71yV2HvSE1I49t7ezfuCSHxe1eRNEDNvute14oW31A8qCsUs5TfpVZYDUYbcuzf88HgajRExqTk1pCf(BlockPos param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 06: aload 0
      // 07: ldc2_w 8515283442226462
      // 0a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 1
      // 10: aload 1
      // 11: ldc2_w 5108291510480090
      // 14: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 2
      // 1a: aload 2
      // 1b: getstatic net/minecraft/block/Blocks.field_23152 Lnet/minecraft/block/Block;
      // 1e: if_acmpne 27
      // 21: bipush 1
      // 22: ireturn
      // 23: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 26: athrow
      // 27: aload 1
      // 28: ldc2_w 10538772389943988
      // 2b: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifeq 39
      // 33: bipush 1
      // 34: ireturn
      // 35: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 38: athrow
      // 39: aload 2
      // 3a: instanceof net/minecraft/block/BedBlock
      // 3d: ifne e8
      // 40: aload 2
      // 41: instanceof net/minecraft/block/AbstractChestBlock
      // 44: ifne e8
      // 47: goto 4e
      // 4a: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4d: athrow
      // 4e: aload 2
      // 4f: instanceof net/minecraft/block/DoorBlock
      // 52: ifne e8
      // 55: goto 5c
      // 58: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5b: athrow
      // 5c: aload 2
      // 5d: instanceof net/minecraft/block/TrapdoorBlock
      // 60: ifne e8
      // 63: goto 6a
      // 66: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 69: athrow
      // 6a: aload 2
      // 6b: instanceof net/minecraft/block/ButtonBlock
      // 6e: ifne e8
      // 71: goto 78
      // 74: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 77: athrow
      // 78: aload 2
      // 79: instanceof net/minecraft/block/ComposterBlock
      // 7c: ifne e8
      // 7f: goto 86
      // 82: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 85: athrow
      // 86: aload 2
      // 87: instanceof net/minecraft/block/NoteBlock
      // 8a: ifne e8
      // 8d: goto 94
      // 90: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 93: athrow
      // 94: aload 2
      // 95: instanceof net/minecraft/block/SignBlock
      // 98: ifne e8
      // 9b: goto a2
      // 9e: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a1: athrow
      // a2: aload 2
      // a3: instanceof net/minecraft/block/AnvilBlock
      // a6: ifne e8
      // a9: goto b0
      // ac: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // af: athrow
      // b0: aload 2
      // b1: instanceof net/minecraft/block/AbstractFurnaceBlock
      // b4: ifne e8
      // b7: goto be
      // ba: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // bd: athrow
      // be: aload 2
      // bf: instanceof net/minecraft/block/CraftingTableBlock
      // c2: ifne e8
      // c5: goto cc
      // c8: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cb: athrow
      // cc: aload 2
      // cd: instanceof net/minecraft/block/EnchantingTableBlock
      // d0: ifne e8
      // d3: goto da
      // d6: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d9: athrow
      // da: aload 2
      // db: instanceof net/minecraft/block/CakeBlock
      // de: ifeq f0
      // e1: goto e8
      // e4: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // e7: athrow
      // e8: bipush 1
      // e9: goto f1
      // ec: invokestatic me/mioclient/m$$UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // ef: athrow
      // f0: bipush 0
      // f1: ireturn
   }

   public static void m$$OP6Dr3WWtrpSPLrSF0Na9qjHAU34ted0vBc1kys8PWvD0h7kAlrakpAI3aWW81LqaWElzL2BzXT86EjninJAOhz9Y7GPTddD5(int var0) {
      a<"t">(
         m$$0bwHdhCPRHqOnA7dN0SCBzR8LTRF26jYUHAxj8PaN5OntNbM7tvOlAybfhowZDd66IH3DFlckdLyH9KjlACVKP7GiOlI7DN3x,
         (
               ~(
                     (
                           (a(27269, 7590623191005406886L) & a(12459, 8194242349880573069L)) << a(11084, 3949611011535824737L)
                              | a(17513, 7840185026167769146L) >>> a(11084, 3949611011535824737L) & a(12459, 8194242349880573069L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(12459, 8194242349880573069L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> a(11084, 3949611011535824737L)
                     & a(12459, 8194242349880573069L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & a(12459, 8194242349880573069L)
            ),
         7659601921935416L
      );
   }

   public static Direction m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(BlockPos var0, int var1) {
      return a<"x">(
         var0,
         false,
         (
               (
                        (
                              (
                                       a(11570, 4460635498274349340L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var1
                                    )
                                    >>> a(25289, 599633012049063577L)
                                 | (
                                       a(32041, 5709802743335399768L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var1
                                    )
                                    << a(23991, 7562585797337813448L)
                           )
                           ^ var1
                     )
                     >>> 3
                  | (
                        (
                              (
                                       a(32041, 5709802743335399768L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var1
                                    )
                                    >>> a(25289, 599633012049063577L)
                                 | (
                                       a(32041, 5709802743335399768L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var1
                                    )
                                    << a(23991, 7562585797337813448L)
                           )
                           ^ var1
                     )
                     << a(8302, 5754725284603358244L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         8233676502187252L
      );
   }

   public static boolean m$$iPAY2r3aKrJLeD27TI8TDYnGAi0X9Y9uzuzEd8V4HE8fBXaIQqMiDq3A6jLBAgwK76X2ThJIe0IHHwk2vCWJO9eEinoP0dGZN(
      BlockPos var0, boolean var1, int var2
   ) {
      return a<"x">(
         var0,
         var1,
         false,
         (
               (
                     (
                                 a(22584, 8208609883788842053L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 4
                              )
                              + var2
                           >>> 5
                        | (
                                 a(2596, 2092611341852100172L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 4
                              )
                              + var2
                           << a(20083, 5895300986284671578L)
                  )
                  ^ var2 >>> a(7126, 6483222327029192610L)
            )
            - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         7361577851485522L
      );
   }

   public static boolean m$$vqF32YNi9DRYuVCjfl1NItlEhzsG0jnk374q4lrVmmgr66MmzB5ZC7bYOH6TwBKReYUJxwDKxxtF2wZEGaOhIYthq98SMEKaj(int var0) {
      try {
         if (!a<"t">(
            m$$0bwHdhCPRHqOnA7dN0SCBzR8LTRF26jYUHAxj8PaN5OntNbM7tvOlAybfhowZDd66IH3DFlckdLyH9KjlACVKP7GiOlI7DN3x,
            b(14357, 4004630933078723103L),
            (
                  (
                           (
                                 (
                                          a(26809, 3927272109352690916L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var0
                                       )
                                       >>> a(24355, 3316601011920343815L)
                                    | (
                                          a(17821, 2628782147470232037L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var0
                                       )
                                       << a(12589, 2285124422310460679L)
                              )
                              ^ var0
                        )
                        >>> 3
                     | (
                           (
                                 (
                                          a(17821, 2628782147470232037L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var0
                                       )
                                       >>> a(25289, 599633012049063577L)
                                    | (
                                          a(17821, 2628782147470232037L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var0
                                       )
                                       << a(23991, 7562585797337813448L)
                              )
                              ^ var0
                        )
                        << a(1462, 1004679883601758659L)
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            10653154786897006L
         )) {
            return true;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return false;
   }

   public static boolean m$$IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw(int var0) {
      try {
         if (a<"t">(
               m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8.m$$j24PGe1nz7jmS7ZRtK0SEFR8KAy7DCZCCAVN0YxeOFgIYZY6HpooxmmNCfsuOEXyM41IrdpVG5RRqZTPaS7leHYExdaHJ0SgR,
               9759728389496497L
            )
            != SCr20r3rAitPOPj7f2n59vGTH0TgxFXILFiyp9DvJLq4hPWaBZnBzF0eyjjOMj8Unyak7GJq5Z9fWrcp0tNblG7NGWbYXzof0.m$$AffBgGekpRxJYpuyBnWdMmaQCY9kpzVOiqbQ40aQX1FnuKOVLBhThgvZ7VEXDeVzrZ6Knqosa8ZR1pPdXb8yGRX0yQO57sg94
            )
          {
            return true;
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      return false;
   }
}
