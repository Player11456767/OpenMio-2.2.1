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
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..xEte45wk0NIx0JPzdqpWIzMz2VtkITqCOJ7246Cle0S0BrOBmjQZzC6MFtHg7GvEpErQES6dUOvzeqo0hzaYmRuiwCbdBRFFJ;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$iu3WdUfw6kQsOK3wQBF1DMmc6yS8xbBJgom5PQrSHmK45bNoynBVeAzlVE9vzuTwxHag9ORjyyiScfitvyCzOLpBHk8GG0fwY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Txe9g9jPS7pin7zQFLiJBfjPGjBwe2XJdk6zZTU9aiQj4RD82GbnFxgI0jMULbBhmWXrdLpZZtGvhBHUGhohs92pYAK9J3UBM;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$l610zGM2oA1Ebw6AbvmtuCh2UxgYAGekVov8wTREsJCg5DMZIM24TI8lxd4ko0fT0wpiinjIBy4zaqdyI0w5R5noEZWIZjJZA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$z7qpbgveE9VSmFVIkhvCF6F9vSszNpgvg055h42jlcd9MLlgzvGK08ZKYW1Jd67fWJss3ypVagsjlHVe7sXeRQJwAsEhZvWJT;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$sod8z4THG8fPQ8xDJCgqezAykIAvKg79nNXtaABa23aOHtKoHK5ZdAhuKRfDELLDt6YBBIbzNc468Cb1gzX8gl9HMwq4WS8Gi;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$BqoylFr7VVu1jxVNXhaK79mUIIt2hg01Y9iLPBe7nrYIRAguF1noANOQX4PLLH75x8eUa0EjKFC2Ms3xcErgeyjz56MlPWCUE;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$kLN3DZbDPd60ASK17qAOLKTc3xj7bSVWY2vuijDINA9Jq5TD0fLSdnsFmFauB8xXEl3Brg0O9kfClRWSoLiZPpHJasjdBTeEt;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$QeGz51se3OEA0inpHg4JXuG9p3wHteUCVjSs0KhEanu715NlqqELtp3PdO2GyTU4NjVJhuB0YvIQPYqMmVgnHK9hcQhx3M3nY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$5sfmmFX9PSzuzakNMSrGraP6OsGkxEV3Mhdbgb9pvMpF2TzgbUN3BtSU1yMBcoLDHm1ygMedPpCWxPK8LyC4tYIrPcdhpOFDG;
   public boolean m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT;
   public long m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[54];
   public static final String[] n = new String[54];

   public m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS() {
      super(
         c(21951, -11598),
         c(21950, -5467),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5,
         new String[0]
      );
      f<"Ã">(this, 2366664278996829L);
      f<"R">(
         this.m$$Txe9g9jPS7pin7zQFLiJBfjPGjBwe2XJdk6zZTU9aiQj4RD82GbnFxgI0jMULbBhmWXrdLpZZtGvhBHUGhohs92pYAK9J3UBM,
         (Runnable)() -> this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 = f<"Ã">(3207894495513222L),
         (
               ~(
                     (
                           (b(10153, 6916498783641652153L) & b(1290, 2718924367271586079L)) << b(26556, 2815197223908412327L)
                              | b(9469, 4462836498459707623L) >>> b(26556, 2815197223908412327L) & b(1290, 2718924367271586079L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(1290, 2718924367271586079L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(26556, 2815197223908412327L)
                     & b(1290, 2718924367271586079L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & b(1290, 2718924367271586079L)
            ),
         2623980155098080L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"7NzTHrz7OIU7H2fE09KW",1929795006>())
         .length();
      char var17 = '\r';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 102;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 102;
               var10006 = var22;
            } else {
               var42 = 102;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 102;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 110;
                  case 1 -> 89;
                  case 2 -> 38;
                  case 3 -> 81;
                  case 4 -> 51;
                  case 5 -> 6;
                  default -> 67;
               });
               var22++;
               if (var42 == 0) {
                  var10006 = var42;
                  var10005 = var10002;
                  var49 = var42;
               } else {
                  if (var27 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var49 = var42;
                  var10006 = var22;
               }
            }
         }

         String var44 = new String(var10002).intern();
         int var29 = -1;
         var21[var19++] = var44;
         if ((var16 += var17) >= var20) {
            e = var21;
            f = new String[2];
            long var8 = 7719794547086518529L;
            long[] var14 = new long[15];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"TDoBX0fR7F1gJtTR7EqK",1540028692>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"ubyZ362LsF4hV9PkJNU3",1774951299>()
                  );
               long[] var10000 = var14;
               var29 = var11++;
               long var38 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var54 = var38 ^ var8;
                  switch (var45) {
                     case 0:
                        var10000[var29] = var54;
                        if (var10 >= var13) {
                           g = var14;
                           h = new Integer[15];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              27017, 2548736696272192918L
                           );
                           long var0 = 7989617212053128050L;
                           long[] var6 = new long[6];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"x0W27fr4vBMamQQY4aTd",431671954>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"aqaGUKDqE5m8VgjjbajA",1489238519>()
                                 );
                              var10000 = var6;
                              var33 = var3++;
                              long var40 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              byte var47 = -1;

                              while (true) {
                                 var54 = var40 ^ var0;
                                 switch (var47) {
                                    case 0:
                                       var10000[var33] = var54;
                                       if (var2 >= var5) {
                                          i = var6;
                                          j = new Long[6];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"Ã">(
                                             c(4658, 6651723071240474794L), 3600610992913246L
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"GVvutZPjwBtdp8EkMEAD",1816825090>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"ADL6dqGCz39DT7ftpleD",314918000>()
                                    );
                                 var10000 = var6;
                                 var33 = var3++;
                                 var40 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 var47 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var10000[var29] = var54;
                        if (var10 < var13) {
                           continue label58;
                        }

                        var13 = (var12 = (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"oHQHpkrvUFr1TQAZUm7z",2118086101>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD<"oasX5U3WlN6FBfsmD4cf",1424425825>()
                     );
                  var10000 = var14;
                  var29 = var11++;
                  var38 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27671;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   public static Method x(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = v(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = k(var21, var8, var13, var11, var12);
            if (var24 != null) {
               m[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(1352070722548304L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = l(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     m[var2] = var17;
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
               var21 = v(1352070722548304L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 21951) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 97;
            case 1 -> 209;
            case 2 -> 206;
            case 3 -> 132;
            case 4 -> 106;
            case 5 -> 107;
            case 6 -> 48;
            case 7 -> 94;
            case 8 -> 216;
            case 9 -> 172;
            case 10 -> 234;
            case 11 -> 5;
            case 12 -> 104;
            case 13 -> 195;
            case 14 -> 191;
            case 15 -> 150;
            case 16 -> 60;
            case 17 -> 179;
            case 18 -> 10;
            case 19 -> 202;
            case 20 -> 100;
            case 21 -> 3;
            case 22 -> 134;
            case 23 -> 65;
            case 24 -> 26;
            case 25 -> 30;
            case 26 -> 70;
            case 27 -> 41;
            case 28 -> 169;
            case 29 -> 241;
            case 30 -> 93;
            case 31 -> 103;
            case 32 -> 37;
            case 33 -> 31;
            case 34 -> 33;
            case 35 -> 120;
            case 36 -> 149;
            case 37 -> 243;
            case 38 -> 211;
            case 39 -> 197;
            case 40 -> 225;
            case 41 -> 168;
            case 42 -> 176;
            case 43 -> 233;
            case 44 -> 21;
            case 45 -> 99;
            case 46 -> 208;
            case 47 -> 109;
            case 48 -> 123;
            case 49 -> 88;
            case 50 -> 77;
            case 51 -> 210;
            case 52 -> 116;
            case 53 -> 66;
            case 54 -> 231;
            case 55 -> 96;
            case 56 -> 224;
            case 57 -> 119;
            case 58 -> 117;
            case 59 -> 84;
            case 60 -> 247;
            case 61 -> 105;
            case 62 -> 8;
            case 63 -> 131;
            case 64 -> 125;
            case 65 -> 223;
            case 66 -> 32;
            case 67 -> 38;
            case 68 -> 189;
            case 69 -> 147;
            case 70 -> 101;
            case 71 -> 82;
            case 72 -> 36;
            case 73 -> 177;
            case 74 -> 240;
            case 75 -> 39;
            case 76 -> 47;
            case 77 -> 62;
            case 78 -> 153;
            case 79 -> 239;
            case 80 -> 61;
            case 81 -> 199;
            case 82 -> 145;
            case 83 -> 6;
            case 84 -> 184;
            case 85 -> 154;
            case 86 -> 141;
            case 87 -> 140;
            case 88 -> 56;
            case 89 -> 242;
            case 90 -> 226;
            case 91 -> 192;
            case 92 -> 158;
            case 93 -> 64;
            case 94 -> 151;
            case 95 -> 92;
            case 96 -> 122;
            case 97 -> 68;
            case 98 -> 173;
            case 99 -> 2;
            case 100 -> 133;
            case 101 -> 44;
            case 102 -> 45;
            case 103 -> 155;
            case 104 -> 20;
            case 105 -> 14;
            case 106 -> 143;
            case 107 -> 254;
            case 108 -> 16;
            case 109 -> 1;
            case 110 -> 17;
            case 111 -> 111;
            case 112 -> 221;
            case 113 -> 246;
            case 114 -> 127;
            case 115 -> 187;
            case 116 -> 80;
            case 117 -> 53;
            case 118 -> 87;
            case 119 -> 29;
            case 120 -> 222;
            case 121 -> 166;
            case 122 -> 59;
            case 123 -> 138;
            case 124 -> 51;
            case 125 -> 156;
            case 126 -> 236;
            case 127 -> 196;
            case 128 -> 244;
            case 129 -> 25;
            case 130 -> 227;
            case 131 -> 152;
            case 132 -> 121;
            case 133 -> 98;
            case 134 -> 19;
            case 135 -> 161;
            case 136 -> 0;
            case 137 -> 165;
            case 138 -> 203;
            case 139 -> 237;
            case 140 -> 217;
            case 141 -> 235;
            case 142 -> 42;
            case 143 -> 43;
            case 144 -> 18;
            case 145 -> 205;
            case 146 -> 220;
            case 147 -> 15;
            case 148 -> 201;
            case 149 -> 218;
            case 150 -> 58;
            case 151 -> 13;
            case 152 -> 91;
            case 153 -> 167;
            case 154 -> 139;
            case 155 -> 118;
            case 156 -> 162;
            case 157 -> 180;
            case 158 -> 207;
            case 159 -> 253;
            case 160 -> 23;
            case 161 -> 49;
            case 162 -> 135;
            case 163 -> 185;
            case 164 -> 144;
            case 165 -> 174;
            case 166 -> 112;
            case 167 -> 130;
            case 168 -> 52;
            case 169 -> 182;
            case 170 -> 95;
            case 171 -> 228;
            case 172 -> 142;
            case 173 -> 188;
            case 174 -> 27;
            case 175 -> 108;
            case 176 -> 67;
            case 177 -> 22;
            case 178 -> 164;
            case 179 -> 57;
            case 180 -> 113;
            case 181 -> 194;
            case 182 -> 7;
            case 183 -> 146;
            case 184 -> 204;
            case 185 -> 81;
            case 186 -> 85;
            case 187 -> 198;
            case 188 -> 72;
            case 189 -> 115;
            case 190 -> 160;
            case 191 -> 181;
            case 192 -> 251;
            case 193 -> 171;
            case 194 -> 255;
            case 195 -> 55;
            case 196 -> 9;
            case 197 -> 215;
            case 198 -> 4;
            case 199 -> 79;
            case 200 -> 178;
            case 201 -> 102;
            case 202 -> 170;
            case 203 -> 124;
            case 204 -> 129;
            case 205 -> 190;
            case 206 -> 126;
            case 207 -> 136;
            case 208 -> 163;
            case 209 -> 63;
            case 210 -> 71;
            case 211 -> 35;
            case 212 -> 76;
            case 213 -> 69;
            case 214 -> 212;
            case 215 -> 183;
            case 216 -> 248;
            case 217 -> 74;
            case 218 -> 175;
            case 219 -> 219;
            case 220 -> 50;
            case 221 -> 230;
            case 222 -> 73;
            case 223 -> 34;
            case 224 -> 250;
            case 225 -> 238;
            case 226 -> 40;
            case 227 -> 186;
            case 228 -> 75;
            case 229 -> 200;
            case 230 -> 148;
            case 231 -> 12;
            case 232 -> 54;
            case 233 -> 252;
            case 234 -> 232;
            case 235 -> 24;
            case 236 -> 245;
            case 237 -> 128;
            case 238 -> 86;
            case 239 -> 28;
            case 240 -> 214;
            case 241 -> 213;
            case 242 -> 157;
            case 243 -> 137;
            case 244 -> 114;
            case 245 -> 229;
            case 246 -> 159;
            case 247 -> 193;
            case 248 -> 89;
            case 249 -> 110;
            case 250 -> 90;
            case 251 -> 249;
            case 252 -> 78;
            case 253 -> 83;
            case 254 -> 11;
            default -> 46;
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

         f[var2] = new String(var3).intern();
      }

      return f[var2];
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 665) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static void f() {
      m[0] = "\t\u001c@.px\u0002\u0013Qa\rm\u0010\tS\"";
      m[1] = long.class;
      n[1] = "java/lang/Long";
      m[2] = "LgTTP\u007fBn\u0013\\Wd\u000fo^\u001d^IlaLrQv@dLJA`DIJlj(o@\"\u000ezSTa\u000em\u000bJd2#\u0000V|CmCqP@\u001240]NGwo\u0010\nc[{C9`u^{q\u000fU[$WqMk}~J6O_jjvK\u001eoa&lO\u0018j\tsre){R";
      m[3] = double.class;
      n[3] = "java/lang/Double";
      m[4] = "\u001eY\u000b\u007f\u0002\b\u001eY\u001c#\u000e\u0007\u0004\u0012\u001c=\u000e\u0012\u0003cNcVV";
      m[5] = float.class;
      n[5] = "java/lang/Float";
      m[6] = void.class;
      n[6] = "java/lang/Void";
      m[7] = "\u0017pu\bY!\u0019y2\u0000^:Tx\u007fAy\u0007 q55g\u0000NZ\u000e,J\u0006/V\bRc\u00186F<\u0013@9\u0018z\u0018\u001cJ\u007fL$:Wy\r(b\u0019,\u0000\u0018MA\u0012#\\;IW\u001a)@< -\r\tJ\u001b2$+!^8\u0015Z/\u0004Z$MM\u001c4W\u00185F>,\\\u001b)z\u000f#Fv7S\n\u0014D";
      m[8] = "h:/+GBh:8wKMrq8iKXu\u0000h5\u001e";
      m[9] = boolean.class;
      n[9] = "java/lang/Boolean";
      m[10] = "&\u0001t`F\"(\b3hA9e\t~)\u0018,86k`\u0019 8\u001dn|~u,\r\u000f\\}\u0004{\u0007i\\w\b?\n\u0015ZX\u0017\u0000\t7~]z<7\u001bkM\u001a,\u0005+ZN\u000e8\u001c\u001cuy(\u0000]+hu\u001b|\u0001\u000bC[*$\u00168a~\u0006\u0004\u00121_nxz\u0005oHH\u0000'4\u0003@\u0017'\u0019\\+G|";
      m[11] = int.class;
      n[11] = "java/lang/Integer";
      m[12] = "12Zt\u0017h12M(\u001bg+yM6\u001br,\b\u0019nL";
      m[13] = ")w:#a\u001c)w-\u007fm\u00133<-am\u00064M\u007f;5E";
      m[14] = "\u000fk\u0002Z@\u0014\u0004d\u0013\u0015*\u0017\u0010h\u0018^";
      m[15] = "P%*\u001e*gP%=B&hJn=\\&}M\u001fi\u0004s";
      m[16] = "Ew";
      m[17] = "mRGb\u0015wf]V-}whRE";
      m[18] = "s\u0003mBJf}\n*JM}0\u000bg\u000bNntQ/`dc|\b\u0013DDLS\u0007!nFeV\u0012\u0012gKeP5\bB\u0017{\\Q&_sfy\f\u0005INa}\"\u0010^\u0016Mq\u000euyp0&\"-|\u001bci26\u0018E8'W\u0007@j=kP1KKzm\u001e2Wwok$\r^{pW\u0005*i\u0016";
      m[19] = "~t!\u0000lBu{0O\rL~p4\u0015";
      m[20] = "9msEKq7d4MLjzey\fpk#e\n`tL\u001d|+POS5L\u0010\u0010Ky\u0006>.l`,\u001eN,`l];QhQ\u0013P&[4xqM\fK\u0013nS/.G/\u0011\u0014F\u0018z'_\u0011{\u0019G0l\u0012-%`\u0015A\u001b..R4Crr ^\u001cNC\\\u0011r\rZHm\u001af\u0016\u0010\u0010";
      m[21] = "F;<B\u0001_H2{J\u0006D\u000536\u000b:xR-+{'_D\u001a!U.\u0001H\u0016Uv_EH\u000eT[&v`;sL\u0006c\u0013\t\"^\"\u0006d.'h\u001aTy(Ae^H]-%E?@}\u001dUj,[y,&L\u000fBH\u0015u~\fYAnujY\bR\u001c\u007f\u0017'Yz*GE+f\u001f\t^\\<";
      m[22] = "!co\u0011\u0000`!cxM\fo;(xS\fz<Y)\u000b^";
      m[23] = "\u0015#u\u0004dO\u001e,dK\bL\u0010.f\u0004$";
      m[24] = "eAs*bSeAdvn\\\u007f\ndhnIx{67?\u0002";
      m[25] = "C[/ wnMRh(pu\u0000S%i\u007fP{Lo\u0005yP\u001an4 KoFVX*iskLD\u0017Wwf\u0007E\u0001wV\u001els\u0018w2Xu77xW\u001dtQ\u007f\\d\u001am1\u0017VGAi2\buM{we*_@|Kq{IiGpp>LNO\fc9sUK\u0006y<*pF\np\u0005s";
      m[26] = "A9\u0018YL\u0010O0_QK\u000b\u00021\u0012\u0010O+J%f\u0007g2m\fUXw\u0016n\u000bLAu\u0015j\nze\u0012KF&pZk\u0007B)PLq(FhQyo\u000evd\u0002|w)z\u0012obm+E\u0015LzW\u0019\u001d4yUV\nO5AChHk\n\u0001qi\u001eG-\u0004^j:Y8tR|4@\u001dyZc";
      m[27] = "\f\fY0/5\f\fNl#:\u0016GNr#/\u00116\u001f+{j";
      m[28] = "\u0016r6\u001ewO\u001d}'Q\u000bV\u0012}!\u001d5F";
      m[29] = "3w7-\u000b+ha3&y>czl#\u0015\f7:7xyenlb-Ibo9hD";
      m[30] = "\b\u001c\u0013/iQF\u0010\u0018\u007fP\u000b\u001b\u00014\u0001?Usi6\f\u0016!Fq!!1\u0013\u000fM-'kRlw\u0015=\u0002%kA0y )zd\r))7Rj\u0012*5\u0005O\u0010Q\n\u000b-[b\n.- vOY\t;\fU|4?\u001e\"^S!,>\u0001Nk)\u0000\u0014?HL\u0017<n^\nG:?\bPV\u0013YCo\u000bV\u0014\u001a*/QSRh}0\u0004YDXz1QS-";
      m[31] = "\u000e;d\u0012k.V\u007fa\u0011\u0015\"R~o\u001fy\u0010\u000220E\u0015y_ha\u0011%~^=kx)>C\u007f\u007fDh>\u0006p\u000f";
      m[32] = "\n T\u007fI#_9Qd/v\u001fk\u0018f^|~\u0017QA^\\O|4\u007fVL\bw\f{Jl\u0003\u001b!dFj\n\r\u0007zhbw\u000eQy\u0011Cz-\u0014Knt^\fQ]\u0015C\u000387+K\u007f]\u0016\u0011#M-Q8\u0005!sqI.Q_\u007f~\f87Ik^~.\u0018bT-U\fRK\u001fL\u0002\tZ\u001b\u0014mJy\u0005jIi\r.jrKwOxT&S}\fGPr\u0014o\t.\u0014 Ho3-Z}DjP(\nkV\u0013";
      m[33] = "\u0014\u0006[1d|\t_\u001cpT\u0013\u0004^IC.\u000f\u000e?I0%\"\u0005?RN8)8\b{<h\u0007\u001d\u001fQn\u001a\u001c\u001a.qo\b\u0007\u0013?\\y\u0013s)\u0003_0*y\t\bMg0\u001d\b\u0015[z\u001a%;#Fak}O9xH,)$\u001dHPe\u000e09|s\u0015\u007f\t\u0018YC+\u001e\t'~Jj1(\\G\u00018)E\u0002[x.>\rU#=-?\t\u0015\u001f|-z\u0006e";
      m[34] = "i-z\r\b;$*{Soa42p\b\u0003Sd~-So>(ui\u0005Ux(2,o";
      m[35] = "_USQ]\f\u0012RR\u000f:V\u0002JYTVdR\t\u0001\u000e:\b\u0011O\u0007\\KU\u0015\bP3\u0001M\u0016\bVB\\IQ_9";
      m[36] = "\"U\u0001@lu*\u0014\u0018\\]v-\u000e\u0017G\u0003q-\u0014\u0013;ff0W\u0011J;bw\u0000~";
      m[37] = "\"U1K*n\u007fQlI\u0016:bB\n\u0012)\u00054T0Dt\u0005%\u000b\nc(\u0006.6%zm;\u001e(\u0010dk11\u0012\u0012KY\u001d\u0001^\u000bx}?\u000f \u0005CI/*U7ov\u0018t?\u0005Pm\u00165(\u001etW6\u0014%>Li\u000e\u0011\u00136lG0\u0011\u0002iW[\"qP\u0011Fk\u001f),\u001bU];t.4*t9>\u0004jE&e1\fW\u0015s>w\u001c>U);1nkSj\">R*S/-N";
      m[38] = "\u0018\u0006/\t)>\u0016Vs\u0001M0YC)\u0007\u0016\u00199\u0014%\u0004!d\u001b\u0017-!w\u001e/\u0000\u0000 \"?9\u0014s!\u0001\b>\u000f\r9=i\bSz\f\f%(6:\n\r\u001b?P:_\u0010iD=\u001a\u0019\r:\t\u00012:|o\f\u000e32\f\n'\u00131\u0005?i,,\u001f'\"j-\u001f|&\u0006\u0019.\n8\u000b,\u0005+\u0011\u0005`s5\u001f\u0001*Pt4J\u000bC";
      m[39] = "z\u00118\bQ+q\u0018sD?!;L\u0012rD>H\u001b4\u000bN\rT%\u0019w@<G1*VE\u0015\\.w~c\u000f-_wkQ\u0007*\u000b\u0007i\u0007<&\u0019\u0002Ft<+2\u0005\u000bR6/Z\u0012\nU=.\u00041L\u0001:Y#\u0006PV)tPpdt\u0004F\f\n\ns\u000eP/\rjE%p\u00122U\u0000:f9\u00074Q4{]$\u000b\u000f|k\tH\bF8j\u0010tIF}e`";
      m[40] = "$^15\u00045/Wzyj?e\u00033g\u000e6\u000f}\u001eK1*\t^y@\u000e%xd8`Q+\u000f}qV8j8H\u00037& .]:7/60W$IR\"\u0013\u001f sQ\b\u0016C\u0007LV<x\u001f\rn3<\u0002p\u00180\f\u001b\b}\u0013x[<#a=3\u0011\u001c\u000bu\nD\u0013\u0016p\u0010\u0004O\u0005g.`,\tP3rS{`\u0014a.SA";
      m[41] = "T~\bb\u0012nE}\u0011h)iVp\u0015jE[\u00052K2\u0013\f\u0005l\u001fc@<\u0002mJi)";
      m[42] = "kk)\u00006x>r,\u001bP-~ e\u0019!'\u001f\\,>!\u0007.7I\u0000)\u0017i<q\u000457bP\\\u001b91kFz\u0005\u00179\u0016E,\u0006n\u0018\u001bfi4\u0011/?G,\"j\u0018bsJT4$<]l\\2v0sx^\f*(e, \u0000%msJ6\u0014\u0005\u001fee\u001d+v4G/4`\u0017cB'dj!ip-\r.s5p\u0017^9s.6~\u001ak/.\f-\rk4hei_74Rte\u001bkw5ts\u001cPr;7k^96ikkd";
      m[43] = ";Xc\r-+}X$HGtlU8\u0013+F:\u0017dIy\u0011:W!J(`gSf\u001dG-xU%\u0004{lx\u0010*t";
      m[44] = "F\u0014+TM@\u0010\u0012jE}LWQ'W\fF6-np\ff\u0007F\u000bN\u0004v@M3J\u0018VK!\u001eU\u0014PB78K:X?4nHCy2\u0017+z<N\u00166nlGyK\u0002\b\u001a\u0019E\u0015,.\u0012\u001f\u0017\u0019\u0002:\u0010!K\u0001\u0014nn-DD\u0002\bx9d6\u0014'S\u0006\u0017\u001d6mzMvJ3e*@X@\u0014'Z\u001bND\u001fU\u0014\u001dC\u0015\u0014e\u0013\u001c\u0016\u001f}";
      m[45] = "f%\u001akP8|a\u0019R\u000b,w'\u00174\u001c\rl8\u0017\u0017\u00015i<\u0001R\u0018#rfE5\u00185u]";
      m[46] = "f+(JL%+,)\u0014+\u007f;4\"OGMkw|\u0015+$6\",A\u001b#7w&(";
      m[47] = "\u000b\boa^\u0004\u0013\u000f(. XF\u001d\\dd~\u0003U*.\u007f_3|pcyp\n`,gK\r+cM3\u0010w+ke\u0010I\u007f\u0000kj\"\\O)wR.q\u00048]d.BG\rO$7D{[`X\f\u001a_&iE\u001dR\u0001*ZI\u0007]\u0004'X+\u000e^z(^Q A_\u0000\u007ft\u001d\u0010a\t\u007f%\\B\u0000\u0005T(6P\u0005\tX\u0015";
      m[48] = "9+\b~h\u0013n)\u0006}\n\u001d7h\u0003fg/9q\u0014o\nK9.\u00158c\u000fkr\u0015\u0002";
      m[49] = "=\u001ap\u0010e[j\u0018~\u0013\u0007]3B~&fE/xv `D>@|l\u007fK+\u001f.\u000b\u007f],$+\u0005<EnMoW`ET";
      m[50] = "V-HQ\t\u007f\u000b)\u0015S5!WjpYQ3W\u0016BZ\u0004)BoTML~:";
      m[51] = "!P{}Pg<\t<<`\u0006pB3<X*\u0003RBp*i\u0006Tq1\u0006e\"XI\u0003&1;}Cw\u001a\u001f8Of\t\u0007\u0006\u0001\u000bft\u0003g+n8w]\u001c:\\\u007f\r$4~Xn/9\n!S\\\u000fQ?\u0000XDq\u0012!qXH62\u001b\u0007_I.1\u0013\u001da:*\u0004\u001f\u0013NO?\u001a`#\bQM\u0018*>\b<*\u0018<93<(\u0001a3Z|r\u0004'A";
      m[52] = "SC)_T'AK0A%0[M1SL<bC1CHZ\u0002J?PLj\u0005KjZ%";
      m[53] = "R}mPek\u0007dhK\u0003>G63vn9*[\"\u000f;8Zv-uz1\u0017g\t\u0004z+\u0010B\u0003qFkRh\tU>\u0003\"$\u000b~Eb5[iHSdZ'cSZ9\u0007E\u0010Z@\t\u0011j3\u007fG\u0017\u0002CcVDj3p\u000fOO\u000b;Pn{x\u0019\u0004f\u0017P94(p\u0019\u007fe5\u0014^\u001d4<>\n#!]|d\u000feS\nc1\u0005sc\rbd\u000f\u001a";
   }

   public static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 162 && var6 != 196 && var6 != 214 && var6 != 170) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'R') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 195) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 162) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 196) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 214) {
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

   public static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Class v(long var0) {
      Class var3 = null;
      int var2 = u(var0);
      Object var4 = m[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(n[var2]);
            m[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field w(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = v(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = k(var10, var8, var9);
            if (var11 != null) {
               m[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = l(var12[var13], var8, var9);
                  if (var11 != null) {
                     m[var2] = var11;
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
               var10 = v(1352070722548304L);
            }
         }
      }
   }

   public static int u(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (n[var2] != null) {
         return var2;
      } else {
         Object var3 = m[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 0;
               case 2 -> 50;
               case 3 -> 41;
               case 4 -> 23;
               case 5 -> 3;
               case 6 -> 16;
               case 7 -> 19;
               case 8 -> 48;
               case 9 -> 36;
               case 10 -> 5;
               case 11 -> 59;
               case 12 -> 1;
               case 13 -> 11;
               case 14 -> 6;
               case 15 -> 31;
               case 16 -> 17;
               case 17 -> 46;
               case 18 -> 33;
               case 19 -> 60;
               case 20 -> 9;
               case 21 -> 61;
               case 22 -> 27;
               case 23 -> 42;
               case 24 -> 25;
               case 25 -> 45;
               case 26 -> 18;
               case 27 -> 58;
               case 28 -> 8;
               case 29 -> 24;
               case 30 -> 22;
               case 31 -> 13;
               case 32 -> 56;
               case 33 -> 20;
               case 34 -> 55;
               case 35 -> 7;
               case 36 -> 52;
               case 37 -> 12;
               case 38 -> 44;
               case 39 -> 43;
               case 40 -> 30;
               case 41 -> 28;
               case 42 -> 49;
               case 43 -> 40;
               case 44 -> 32;
               case 45 -> 2;
               case 46 -> 39;
               case 47 -> 21;
               case 48 -> 29;
               case 49 -> 51;
               case 50 -> 14;
               case 51 -> 34;
               case 52 -> 37;
               case 53 -> 47;
               case 54 -> 10;
               case 55 -> 54;
               case 56 -> 53;
               case 57 -> 63;
               case 58 -> 62;
               case 59 -> 57;
               case 60 -> 26;
               case 61 -> 15;
               case 62 -> 38;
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

            n[var2] = new String(var10);
            return var2;
         }
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      xEte45wk0NIx0JPzdqpWIzMz2VtkITqCOJ7246Cle0S0BrOBmjQZzC6MFtHg7GvEpErQES6dUOvzeqo0hzaYmRuiwCbdBRFFJ var1
   ) {
      try {
         if (f<"R">(this, 2719579994749710L)) {
            return;
         }
      } catch (InvalidIdentifierException var21) {
         throw a(var21);
      }

      try {
         if (!f<"Ã">(
            (
                  b(1378, 551709296586942837L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(20836, 9114123731349323130L)
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >> b(13634, 6864407665692465492L)
                     & b(1290, 2718924367271586079L)
               ),
            3738490925176436L
         )) {
            this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 = f<"Ã">(3207894495513222L);
         }
      } catch (InvalidIdentifierException var13) {
         throw a(var13);
      }

      try {
         if (!f<"R">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 3285575059776954L)) {
            return;
         }
      } catch (InvalidIdentifierException var20) {
         throw a(var20);
      }

      Entity var2 = f<"R">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2436618583936061L);

      try {
         if (var2 == null) {
            return;
         }
      } catch (InvalidIdentifierException var12) {
         throw a(var12);
      }

      try {
         if (f<"R">(
            (Boolean)f<"R">(this.m$$QeGz51se3OEA0inpHg4JXuG9p3wHteUCVjSs0KhEanu715NlqqELtp3PdO2GyTU4NjVJhuB0YvIQPYqMmVgnHK9hcQhx3M3nY, 3577407194701768L),
            3683064849782869L
         )) {
            f<"R">(
               var2,
               f<"R">(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
                  3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge(),
                  2515740745098837L
               ),
               3092283482188189L
            );
         }
      } catch (InvalidIdentifierException var19) {
         throw a(var19);
      }

      if (var2 instanceof MobEntity var3) {
         try {
            if (!f<"R">(var3, 2896810817986853L)) {
               return;
            }
         } catch (InvalidIdentifierException var11) {
            throw a(var11);
         }
      }

      double var22 = f<"R">(
         (Double)f<"R">(this.m$$Txe9g9jPS7pin7zQFLiJBfjPGjBwe2XJdk6zZTU9aiQj4RD82GbnFxgI0jMULbBhmWXrdLpZZtGvhBHUGhohs92pYAK9J3UBM, 3577407194701768L),
         3442511798600831L
      );
      double var5 = f<"R">(
         (Float)f<"R">(this.m$$sod8z4THG8fPQ8xDJCgqezAykIAvKg79nNXtaABa23aOHtKoHK5ZdAhuKRfDELLDt6YBBIbzNc468Cb1gzX8gl9HMwq4WS8Gi, 3577407194701768L),
         2550113813086009L
      );
      if (var22 >= f<"Ã">(c(13939, 1597362251640222958L), 3504295026297785L)) {
         var22 = f<"Ã">(c(22122, 8474700875256321267L), 3504295026297785L);
      }

      if (f<"R">(
         (Boolean)f<"R">(this.m$$kLN3DZbDPd60ASK17qAOLKTc3xj7bSVWY2vuijDINA9Jq5TD0fLSdnsFmFauB8xXEl3Brg0O9kfClRWSoLiZPpHJasjdBTeEt, 3577407194701768L),
         3683064849782869L
      )) {
         var22 = f<"Ã">(
            f<"R">(
               (Double)f<"R">(this.m$$Txe9g9jPS7pin7zQFLiJBfjPGjBwe2XJdk6zZTU9aiQj4RD82GbnFxgI0jMULbBhmWXrdLpZZtGvhBHUGhohs92pYAK9J3UBM, 3577407194701768L),
               3442511798600831L
            ),
            f<"Ã">(c(17977, 9134970587945125027L), 3504295026297785L),
            f<"R">(
               (Double)f<"R">(this.m$$Txe9g9jPS7pin7zQFLiJBfjPGjBwe2XJdk6zZTU9aiQj4RD82GbnFxgI0jMULbBhmWXrdLpZZtGvhBHUGhohs92pYAK9J3UBM, 3577407194701768L),
               3442511798600831L
            ),
            this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6,
            2994804051065694L
         );
      }

      try {
         if (!f<"R">(
               (Boolean)f<"R">(this.m$$iu3WdUfw6kQsOK3wQBF1DMmc6yS8xbBJgom5PQrSHmK45bNoynBVeAzlVE9vzuTwxHag9ORjyyiScfitvyCzOLpBHk8GG0fwY, 3577407194701768L),
               3683064849782869L
            )
            || f<"R">(
               this,
               (
                     b(25735, 5251748751858141331L) >>> (b(623, 402185866823659133L) & b(22628, 2983838414689514621L))
                        | b(2809, 1865468148997023466L) << b(4450, 6902491918712995199L) - (b(14831, 2523625259812050430L) & b(5699, 1526262628294097503L))
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               2179935057229563L
            )) {
            return;
         }
      } catch (InvalidIdentifierException var18) {
         throw a(var18);
      }

      double[] var9 = f<"Ã">(
         f<"R">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
            3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge(),
            2515740745098837L
         ),
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3913,
         var22,
         2280790814153643L
      );

      double var7;
      label117: {
         label151: {
            label115: {
               try {
                  if (!f<"R">(
                     (Boolean)f<"R">(
                        this.m$$z7qpbgveE9VSmFVIkhvCF6F9vSszNpgvg055h42jlcd9MLlgzvGK08ZKYW1Jd67fWJss3ypVagsjlHVe7sXeRQJwAsEhZvWJT, 3577407194701768L
                     ),
                     3683064849782869L
                  )) {
                     break label151;
                  }

                  if (!(var2 instanceof BoatEntity)) {
                     break label115;
                  }
               } catch (InvalidIdentifierException var17) {
                  throw a(var17);
               }

               BoatEntity var10 = (BoatEntity)var2;
               f<"R">(var10, true, 2233675991902984L);
            }

            if (f<"R">(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1690.field_1903, 2058807365959004L
            )) {
               var7 = var5;
               break label117;
            }

            label152: {
               try {
                  if (f<"R">(
                        (Boolean)f<"R">(
                           this.m$$BqoylFr7VVu1jxVNXhaK79mUIIt2hg01Y9iLPBe7nrYIRAguF1noANOQX4PLLH75x8eUa0EjKFC2Ms3xcErgeyjz56MlPWCUE, 3577407194701768L
                        ),
                        3683064849782869L
                     )
                     || f<"Ã">(
                        m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1690.field_1867,
                        3157728894337068L
                     )) {
                     break label152;
                  }
               } catch (InvalidIdentifierException var16) {
                  throw a(var16);
               }

               double var10000;
               label98: {
                  try {
                     if (this.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT) {
                        var10000 = f<"Ã">(c(10611, 405336875084776L), 3504295026297785L);
                        break label98;
                     }
                  } catch (InvalidIdentifierException var15) {
                     throw a(var15);
                  }

                  var10000 = f<"Ã">(c(12714, 2552389666865099574L), 3504295026297785L);
               }

               var7 = var10000;
               break label117;
            }

            var7 = -var5;
            break label117;
         }

         var7 = f<"R">(var1, 2867415202336397L);
      }

      Vec3d var23 = new Vec3d(var9[0], var7, var9[1]);

      m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS var24;
      boolean var10001;
      label88: {
         try {
            f<"R">(var1, var23, 2764313374256753L);
            var24 = this;
            if (!this.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT) {
               var10001 = true;
               break label88;
            }
         } catch (InvalidIdentifierException var14) {
            throw a(var14);
         }

         var10001 = false;
      }

      var24.m$$63OY0DNmifIuuDYyRjbjk9F3G2jleMVb13parlnG0S8OBC1YCqbwyAUeOfoKbbIkIbuhTf2Fh3p0vNSEMQ8TcuY7G0zfv7GaT = var10001;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      try {
         if (f<"R">(var1, 3338971906223979L) instanceof PlayerPositionLookS2CPacket) {
            this.m$$LCQfKPOJQQnnVd5a7vX5pxi8LxsZED986CGlKyiiejoZz2rGXnNTe5v4OrOnhoUdneERa93Eh2J8ZqqDEsZQdlUdWnOIVx8k6 = f<"Ã">(3207894495513222L);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }

   public static String m$$4lgxnmSSzLzSOUTTCxSBbDNZtn2lv70dJzN0UNhVM2tGcqzICnFwEuFg3l5RGDxYb1ckLMeLllSxTk4XsLvNdY91yoDfZZgGD(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{63, -68, -120, -91, 95, 51, -108, -63, 27, 26, 62, 96, 122, 108, 76, 122, 94, 87, -41, -98};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$TJg3LLVGNGyTAjiu0hMl34SRuvZCTdP2xOEAmbqQmOramcp51ASKdGjeuFIj9BcjjYTtFDavAgfgqNIKLYwiww685bZtP6i69(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06: ldc2_w 3285575059776954
      // 09: invokedynamic R (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e: ifeq 55
      // 11: getstatic me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 14: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 17: ldc2_w 2436618583936061
      // 1a: invokedynamic R (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: getfield net/minecraft/entity/Entity.field_5976 Z
      // 22: ifeq 55
      // 25: goto 2c
      // 28: invokestatic me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.m$$l610zGM2oA1Ebw6AbvmtuCh2UxgYAGekVov8wTREsJCg5DMZIM24TI8lxd4ko0fT0wpiinjIBy4zaqdyI0w5R5noEZWIZjJZA Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 30: ldc2_w 3577407194701768
      // 33: invokedynamic R (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: checkcast java/lang/Boolean
      // 3b: ldc2_w 3683064849782869
      // 3e: invokedynamic R (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 55
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: bipush 1
      // 4e: goto 56
      // 51: invokestatic me/mioclient/m$$7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 54: athrow
      // 55: bipush 0
      // 56: ireturn
   }

   public boolean m$$Ktu8r6XVKuu1kvzwbvlYQTCms7n0YDHROvXbvnWyiig6Prsv5H9pshJcz5tAzcCPbFcJm2sllbAuv8SWs55ONCfPu0NEhKgiN(Object var1, int var2) {
      return false;
   }

   public void onDisable() {
      if (f<"R">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2436618583936061L) instanceof BoatEntity var1
         )
       {
         f<"R">(var1, false, 2233675991902984L);
      }
   }
}
