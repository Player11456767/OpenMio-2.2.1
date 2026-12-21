package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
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
import me.mioclient.m..2vJn3X8s6DtVZ8aorVBXuwNDNcKjTJI9kSYsvZr0BuL7xOkRpPCU5y7NOeVZbKW9QjFPeKeKlf0CBzJK75hJfF0HiY0YOQDLC;
import me.mioclient.m..URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final 2vJn3X8s6DtVZ8aorVBXuwNDNcKjTJI9kSYsvZr0BuL7xOkRpPCU5y7NOeVZbKW9QjFPeKeKlf0CBzJK75hJfF0HiY0YOQDLC m$$ZC46Y4o8vgXeqWJwi0VojvP02DCM8n1CPzLeP7BbJw8psq6g0NOTaRn03deowSvtWwLVoCfjKav8uGTAfYbbxta1ynLk55whT = new 2vJn3X8s6DtVZ8aorVBXuwNDNcKjTJI9kSYsvZr0BuL7xOkRpPCU5y7NOeVZbKW9QjFPeKeKlf0CBzJK75hJfF0HiY0YOQDLC();
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Zjnms4mTjgZSFrN7mw8x4rI5cxM080XVjlfR4bzWIPf8wjYJ30jekn0WkqkBN8zVyH4ZNCPJLtLqemnbcQHCzEGdUBqpzgBVp;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$GYIgctHo1F6Tsy1Wtj7QFrpwzRFW12wzpUetaZWeJhC9MWs1rPfbue0VSxiWCFalnGJ7bQxNDKlXTVDw8MefNsDTqERHFzLzK;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$v0X0pRteVEKnIQmi3Le97gWSJu7pExx1OQmF3BVamK2cME0CxcbYC8BIh6EeDKf21T7bM5roB0CHWhK9MQ3LT2qeq0C0eRpdo;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$89P34zaE0JtbzWnxasWBssjm5oyEqW143T8UJEZtvuUUdbR1dRouQnEyhHFiyj56aeF40EbOBvzCYnQRCSdhAQkkpae4pDlX9;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ZfGOVz5mioOpjhkjogkGkvCrRoRRt4EtiEMkBYF2dU1rovhhg2KWMkLeVjLKeToXvltgmVh9bLZsHMmKCyAekDjmz8IrCQqCY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$jlfDuLSpPYFx72M0AwJ4q0qynRE73zf0wrnXoiawdNf1NLOV3bFxrOG5vgd06H42wavu16XZKMLr3Gz6pNgSFwVKwvwgppned;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$f0jzpr777hvp0uSAW8YZYi6TQc4NKZ1ItLPBQ9tcElFogySgrhzTkmjjbr2rKLDyBCp3tNmq7ZLf04MxK2letLbFCyd0WBdBY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$3rAik7iLKsPc0H1eC2trsOWfwESZnRSMFWlGbVk20H1UQL3CA2EpxnH4aU5KIidJ68J8m832P6RdzSsByIqzqw8kR6vwWvwgY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$bsR5vnn6woDubLbSc8XepRbUPERdPvqO0gkL2hH9buQVLgHlOkgX8SIoTSEKsNdHiRAPqrV5BXTNJl9u6cErpIxY5X5IsOn1s;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$xH30LECi2JMr2y7ZrK1fGuH5FyqHW7XZTnF3BmALxrs0NukkaHL0kjLYSzR3BQyED0z0aaOrGWFl4PQmj2kitYF5m4BoF0zrA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$SXCvB8E2LO60w097jQNzDvAeYDExiUqwmyodszpk8dW7npFjfORO8qAhyM9Tu1X7FZ5NQCXxcZITeIKIt87UvXteRyK2DmJkA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ncAASpEsJrm2MptccmWMnvSOZRW7yZK95jGmvqVV0C0B6fYE2i4TBG8twkpaLYwN0YqwhlU0V71LOhRtKVNrQJqCHMqIDcFtX;
   public BufferBuilder m$$NtZ5kEvQykcz75iKwoyWp180DzDu3WANctlznDzhKosGnLnSw6YIJ1X4gff03afhFlILqcMwhED7lJDIHIml2j17F4jU5wuuL;
   public Vec3d m$$XLvW6DYTmirZpJHT9tgzpSrFUBRYsvqsdlbW8pp3TPWcswy8xbOEN3DEGn3HRRum0W66qgA2F7Jp49xZgCgFxng8Tl82WrrVd;
   public float m$$FJhnYVE2tAsPKRbOqAYbljpDQ6hYSz7oleOctXHDESCVuBeYNWlJuOneWDygGVZoli337hnRVuDt2PCFUr5pIYEGIzlwSymOR;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[62];
   public static final String[] n = new String[62];

   public m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b() {
      super(
         c(358, -12294),
         c(359, 2779),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"P">(this, 3079190680637556L);
      this.m$$XLvW6DYTmirZpJHT9tgzpSrFUBRYsvqsdlbW8pp3TPWcswy8xbOEN3DEGn3HRRum0W66qgA2F7Jp49xZgCgFxng8Tl82WrrVd = Vec3d.field_1353;
      f<"ç">(
         this,
         false,
         (
                  b(8021, 8401234662893037673L) >>> b(23466, 3276314488749485204L) & b(10805, 9128016847305219342L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> b(23466, 3276314488749485204L)
                        & b(10805, 9128016847305219342L)
               )
               << b(23466, 3276314488749485204L)
            | (b(9425, 8210233560972858350L) & b(10805, 9128016847305219342L))
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(10805, 9128016847305219342L)
                  )
               & b(10805, 9128016847305219342L),
         2470373316463425L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"huvAvNwoiYtfNhUYaFbX",301562000>())
         .length();
      char var17 = ',';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label65: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var37 = 2;
            var10002 = var10003;
            int var25 = var10004;
            byte var43;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var43 = 2;
               var10006 = var22;
            } else {
               var37 = 2;
               var25 = var10004;
               if (var10004 <= var22) {
                  break label65;
               }

               var10005 = var10003;
               var43 = 2;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var43 ^ switch (var22 % 7) {
                  case 0 -> 96;
                  case 1 -> 30;
                  case 2 -> 81;
                  case 3 -> 32;
                  case 4 -> 86;
                  case 5 -> 66;
                  default -> 29;
               });
               var22++;
               if (var37 == 0) {
                  var10006 = var37;
                  var10005 = var10002;
                  var43 = var37;
               } else {
                  if (var25 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var43 = var37;
                  var10006 = var22;
               }
            }
         }

         String var39 = new String(var10002).intern();
         int var27 = -1;
         var21[var19++] = var39;
         if ((var16 += var17) >= var20) {
            e = var21;
            f = new String[2];
            long var8 = 1338100717114798040L;
            long[] var14 = new long[16];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"FUoIpo91V8uHzZQpV82r",2024417079>())
               .length();
            byte var10 = 0;

            label49:
            while (true) {
               var27 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var27, var10)
                  .getBytes(
                     (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"fbxGR607OlluTMCqTAHB",988821375>()
                  );
               long[] var10000 = var14;
               var27 = var11++;
               long var35 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var48 = var35 ^ var8;
                  switch (var40) {
                     case 0:
                        var10000[var27] = var48;
                        if (var10 >= var13) {
                           g = var14;
                           h = new Integer[16];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              25368, 4675247994317558824L
                           );
                           long var0 = 7151690215804137443L;
                           long[] var6 = new long[3];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"PKpBRobmMaBavYIa0hPN",158157927>())
                              .length();
                           byte var2 = 0;

                           do {
                              int var31 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var31, var2)
                                 .getBytes(
                                    (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"ykFJOxZpDuBdYfbCNlmA",2017722394>()
                                 );
                              var31 = var3++;
                              var48 = (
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
                              byte var42 = -1;
                              var6[var31] = var48;
                           } while (var2 < var5);

                           i = var6;
                           j = new Long[3];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"P">(
                              c(1716, 3859112481755710773L), 3841220576458474L
                           );
                           return;
                        }
                        break;
                     default:
                        var10000[var27] = var48;
                        if (var10 < var13) {
                           continue label49;
                        }

                        var13 = (var12 = (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"8giROts2KAzq8C45viea",1007143721>())
                           .length();
                        var10 = 0;
                  }

                  byte var30 = var10;
                  var10 += 8;
                  var15 = var12.substring(var30, var10)
                     .getBytes(
                        (String).m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty<"v3oJ4gOuatKFASdu2Osy",2140820720>()
                     );
                  var10000 = var14;
                  var27 = var11++;
                  var35 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14129;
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
               var21 = v(643713210928776L);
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
               var21 = v(643713210928776L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 359) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 81;
            case 1 -> 170;
            case 2 -> 152;
            case 3 -> 21;
            case 4 -> 13;
            case 5 -> 210;
            case 6 -> 128;
            case 7 -> 17;
            case 8 -> 253;
            case 9 -> 185;
            case 10 -> 251;
            case 11 -> 162;
            case 12 -> 7;
            case 13 -> 63;
            case 14 -> 91;
            case 15 -> 209;
            case 16 -> 228;
            case 17 -> 188;
            case 18 -> 239;
            case 19 -> 103;
            case 20 -> 26;
            case 21 -> 84;
            case 22 -> 104;
            case 23 -> 129;
            case 24 -> 10;
            case 25 -> 176;
            case 26 -> 113;
            case 27 -> 193;
            case 28 -> 177;
            case 29 -> 195;
            case 30 -> 190;
            case 31 -> 79;
            case 32 -> 24;
            case 33 -> 134;
            case 34 -> 187;
            case 35 -> 59;
            case 36 -> 233;
            case 37 -> 38;
            case 38 -> 223;
            case 39 -> 111;
            case 40 -> 180;
            case 41 -> 101;
            case 42 -> 181;
            case 43 -> 123;
            case 44 -> 22;
            case 45 -> 89;
            case 46 -> 109;
            case 47 -> 87;
            case 48 -> 80;
            case 49 -> 200;
            case 50 -> 56;
            case 51 -> 203;
            case 52 -> 172;
            case 53 -> 93;
            case 54 -> 194;
            case 55 -> 155;
            case 56 -> 221;
            case 57 -> 224;
            case 58 -> 246;
            case 59 -> 255;
            case 60 -> 189;
            case 61 -> 132;
            case 62 -> 16;
            case 63 -> 124;
            case 64 -> 31;
            case 65 -> 40;
            case 66 -> 201;
            case 67 -> 165;
            case 68 -> 202;
            case 69 -> 227;
            case 70 -> 119;
            case 71 -> 250;
            case 72 -> 36;
            case 73 -> 156;
            case 74 -> 55;
            case 75 -> 245;
            case 76 -> 242;
            case 77 -> 174;
            case 78 -> 159;
            case 79 -> 197;
            case 80 -> 92;
            case 81 -> 65;
            case 82 -> 83;
            case 83 -> 232;
            case 84 -> 53;
            case 85 -> 0;
            case 86 -> 116;
            case 87 -> 110;
            case 88 -> 241;
            case 89 -> 126;
            case 90 -> 249;
            case 91 -> 220;
            case 92 -> 137;
            case 93 -> 161;
            case 94 -> 23;
            case 95 -> 34;
            case 96 -> 102;
            case 97 -> 225;
            case 98 -> 234;
            case 99 -> 66;
            case 100 -> 5;
            case 101 -> 20;
            case 102 -> 141;
            case 103 -> 127;
            case 104 -> 214;
            case 105 -> 206;
            case 106 -> 46;
            case 107 -> 9;
            case 108 -> 75;
            case 109 -> 57;
            case 110 -> 218;
            case 111 -> 254;
            case 112 -> 248;
            case 113 -> 6;
            case 114 -> 216;
            case 115 -> 94;
            case 116 -> 198;
            case 117 -> 157;
            case 118 -> 151;
            case 119 -> 138;
            case 120 -> 238;
            case 121 -> 86;
            case 122 -> 4;
            case 123 -> 205;
            case 124 -> 72;
            case 125 -> 153;
            case 126 -> 169;
            case 127 -> 64;
            case 128 -> 158;
            case 129 -> 115;
            case 130 -> 117;
            case 131 -> 107;
            case 132 -> 35;
            case 133 -> 186;
            case 134 -> 37;
            case 135 -> 212;
            case 136 -> 178;
            case 137 -> 136;
            case 138 -> 96;
            case 139 -> 95;
            case 140 -> 121;
            case 141 -> 204;
            case 142 -> 28;
            case 143 -> 54;
            case 144 -> 130;
            case 145 -> 143;
            case 146 -> 222;
            case 147 -> 199;
            case 148 -> 51;
            case 149 -> 49;
            case 150 -> 173;
            case 151 -> 62;
            case 152 -> 149;
            case 153 -> 139;
            case 154 -> 150;
            case 155 -> 44;
            case 156 -> 229;
            case 157 -> 168;
            case 158 -> 171;
            case 159 -> 244;
            case 160 -> 73;
            case 161 -> 160;
            case 162 -> 99;
            case 163 -> 11;
            case 164 -> 12;
            case 165 -> 105;
            case 166 -> 217;
            case 167 -> 118;
            case 168 -> 45;
            case 169 -> 2;
            case 170 -> 208;
            case 171 -> 120;
            case 172 -> 42;
            case 173 -> 14;
            case 174 -> 252;
            case 175 -> 182;
            case 176 -> 30;
            case 177 -> 29;
            case 178 -> 19;
            case 179 -> 144;
            case 180 -> 236;
            case 181 -> 27;
            case 182 -> 163;
            case 183 -> 179;
            case 184 -> 47;
            case 185 -> 145;
            case 186 -> 60;
            case 187 -> 77;
            case 188 -> 191;
            case 189 -> 226;
            case 190 -> 3;
            case 191 -> 97;
            case 192 -> 240;
            case 193 -> 213;
            case 194 -> 33;
            case 195 -> 230;
            case 196 -> 70;
            case 197 -> 125;
            case 198 -> 192;
            case 199 -> 69;
            case 200 -> 108;
            case 201 -> 122;
            case 202 -> 112;
            case 203 -> 131;
            case 204 -> 85;
            case 205 -> 100;
            case 206 -> 140;
            case 207 -> 147;
            case 208 -> 68;
            case 209 -> 211;
            case 210 -> 25;
            case 211 -> 148;
            case 212 -> 8;
            case 213 -> 41;
            case 214 -> 231;
            case 215 -> 183;
            case 216 -> 133;
            case 217 -> 207;
            case 218 -> 88;
            case 219 -> 32;
            case 220 -> 15;
            case 221 -> 142;
            case 222 -> 106;
            case 223 -> 82;
            case 224 -> 48;
            case 225 -> 219;
            case 226 -> 215;
            case 227 -> 52;
            case 228 -> 167;
            case 229 -> 39;
            case 230 -> 154;
            case 231 -> 18;
            case 232 -> 61;
            case 233 -> 243;
            case 234 -> 78;
            case 235 -> 71;
            case 236 -> 43;
            case 237 -> 175;
            case 238 -> 74;
            case 239 -> 76;
            case 240 -> 58;
            case 241 -> 90;
            case 242 -> 235;
            case 243 -> 67;
            case 244 -> 184;
            case 245 -> 237;
            case 246 -> 166;
            case 247 -> 196;
            case 248 -> 146;
            case 249 -> 164;
            case 250 -> 50;
            case 251 -> 98;
            case 252 -> 1;
            case 253 -> 114;
            case 254 -> 135;
            default -> 247;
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
      int var3 = (var0 ^ (int)var1 ^ 17280) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static void f() {
      m[0] = "c\"8ucTc\"/)o[yi/7oN~\u0018{o8";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "+\u0012\u0012IU[+\u0012\u0005\u0015YT1Y\u0005\u000bYA6(WP\r\u0001";
      m[3] = float.class;
      n[3] = "java/lang/Float";
      m[4] = "}?Y0\u0006*}?Nl\n%gtNr\n0`\u0005\u001f*X";
      m[5] = "y,^\u0003\u0000dw%\u0019\u000b\u0007\u007f:$TJ3da %(\u0002s%1\b\b\u0019IW?%9!?[-(\fZznxF\u0001\u000eo@\u00044\n\u00048 #\"\n%D|;\u0012::sN\u0013\u0004\u000b\bOD<A&\u0011=\"\u0013%\u001b\u0013nP8;,.qv\u001d \u0016 9Z\b\u0013\u001c\u0004q\"\u0000=(8|E=\u0011)$";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = void.class;
      n[7] = "java/lang/Void";
      m[8] = "\u001c[WjW2\u0012R\u0010bP)_S]#_\f$L\u0017OY\fEnLjk3\u0019V `I/4L<]w+9\u0007=KW\nAl\u000bRWn\u0007uO}X\u000bBt)5|8EmI]v\u001b\u001eiJBU\u0011$w\u001d`\u007f\u001c#K\t1i5\u0018p\btl\u0012\u0010\f\u001bsS\t\u0014\u0006\u0001v\n,\u0019\n\bOS";
      m[9] = "tSLh#\u0014\u007f\\]'B\u001atWY}";
      m[10] = long.class;
      n[10] = "java/lang/Long";
      m[11] = "@\u0005`}5GN\f'u2\\\u0003\rj4\u001fkWP>!\u0012oxW\u0007x\bE^\u0002\tj\u001a\u0019[\u0017\u001a'\u000egJ\u000ewy4LKT\u0019_-p\\V!c)`o*\u0005C\r\u001f}\u0016\u0004#\u000f|x4\u0003j+N['\u0004e\u0013kb\u0017\ft:y_)z \u000fZk\"\rA\u0011Ai%\u0014{\u0018gh\t\u0014(>\f@Djj)QJ%\u0016#\u000eQj\u0014}F0YzSv~4EZX\u001aS+I\\Q\fu5gT,\u000f#6\u001eu!,f\u0004aB\u0005\r#\u0012\u001auX9EdDI\u0006\u0017clB\u001b\n9wn|G\u0012/#\u0010pHW9E\u0006dh%/j-[\u001b\u000e\r \u0004\u0010zY\b(";
      m[12] = "QNNcxKQNY?tDK\u0005Y!tQLt\u000b\u007f,\u0015";
      m[13] = "\u001f\t\u000eVMr\u0001\u0001\u0014\u0019*s\u0010\u001a\u0019C\fu";
      m[14] = "}\u0004$\u0010P}s\rc\u0018Wf>\f.Y\u000bdZ\u000f9%\u0001a&%~+c*q\u000ex+{Je\u0016D9wq[\u000b^7p+{2S\u000eOHbQH\bu%h.a/IBS4?\u0004\u000e\\_\u0004\\'[YGX[\u0017\u007fBu*o6Ut \"H\u0007sY'Tb7_T )c$\tK_0N1z";
      m[15] = "T\u0016.IIRT\u00169\u0015E]N]9\u000bEHI,kP\u001d\u0002";
      m[16] = double.class;
      n[16] = "java/lang/Double";
      m[17] = "]\bMyT|]\bZ%XsGCZ;Xf@2\u000bo\u0000";
      m[18] = "|\u0000\u0017]u-y\u0015\u001c]v*v\u001c\u0017\u001f7\u001d_AB0";
      m[19] = "G\u000e\r\b6.I\u0007J\u000015\u0004\u0006\u0007A\u001c\u0002P[ST\u0011\u0006\u007f\\j\r\u000b,Y\td\u001f\u0019p\\\u001cwR\r\u000eM\u0005\u001a\f7%L_t*.\u0019[]L\u0016*\th!h6\u000evz\u001diV\f\u0015\u007f?n\u001f('\\,i\u0010\u0010\u0002e\u001ca\u00019\u0010X\"\u0017U\f3l)`4\u0012(n.y\u000e\u001b\u000eo\u0002y]=";
      m[20] = "\t7 b8K\t77>4D\u0013|7 4Q\u0014\rez`\u0015";
      m[21] = "*\u001f\u0019&\bD*\u001f\u000ez\u0004K0T\u000ed\u0004^7%\\:S\u0015";
      m[22] = ":\u000e1g5=4\u0007vo2&y\u0006;.m8a'y~3:b=Xb\f\u0000n\fg2\r'23OLj\u0015\u0014\\(A\u0013j0SLz\u0012j\u0016:/L\f\u001c\u001eRymk>\u000f\u001bOz>\u0014\u00049}Ahc\u000e\u001dhe\u0019\u0005\u0004*/_)70\"ne>\u0002 ZSA5\u0015 ,LK\u0012'\u0004\u0000LM3";
      m[23] = "^58L~RW;;\u0005=_Q;/\u0007 Y\u0013,0\u0010gXEt\u0003\u0007aIX\"\u0013\raP\\.q\u0001\u007f\\N)\nW&\u0004\u000b";
      m[24] = "\u0013nI-\\\u0005\u001a`Jd\u001f\b\u001c`^f\u0002\u000e^wAqE\u000f\b/rfC\u001e\u0015yblC\u0007\u0011u";
      m[25] = "L=0dv4L='8z;Vv'&z.Q\u0007vr,";
      m[26] = "\u001c\t\u0002smt\u0017\u0006\u0013<\u0005t\u0019\t\u0000";
      m[27] = ")}C7\t8't\u0004?\u000e#juI~\r0./\u0001\u0015'=&v=1\u0007\u0012\ty\u000f\u001b\u0005;\fl<\u0012\b;\nK&7T%\u0006/\b*08#r+<\r?'\\>+U\u0013+p[\f3n|\\\u0003\tX=3L\u0018m\u0006f}))5)c1.\u001f>\b$7`\u001c\"411Z#+8.\r{\u0004\u001cU";
      m[28] = "~eK2\u0002cujZ}e{qv\\1@j";
      m[29] = "0C9\u0004\u0010@>J~\f\u0017[sK3MHEkjq\u001d\u0016GhpP\u0001)}dAoQ(Z8~G/Oh\u001e\u0011 \"6\u0017:\u001eD\u00197\u0017\u001cw'/)a\u0014\u001fq\u000eNC\u0005VG\u0019\u001bi\u000etu\"M\u001e\u0004P`\u0006<x\u000eg'<\fJ:of\u0006\u001b\u007f*\u0017[\"\u0010h*aD(7Z\u000eMD.\u0016\u000b0\u00023<I\u0018\u000fT%\u0006\u001fE\u000fEz<8\u0019\fNG\u0013!\\1~Y&?Z;Qc$\u0010h\u0017a/=#L5oQ3\u0018x%J$\u00014G\u0012\u0014N3\u000b\\\u001cUY(/f<tT\b\u0017X\u0004qb\u00007v:qs_\fj(\u0011!'\u001dZ\u0015I]-\u000el1\u0014_\u0002";
      m[30] = "\\u=n8Z\\u*24UF>*,4@AO\u007fsm";
      m[31] = "dT-\u0005?\u0006o[<JS\u0005aY>\u0005\u007f";
      m[32] = "\t\u0000l\u0017J\u0019\t\u0000{KF\u0016\u0013K{UF\u0003\u0014:)\u000e\u001eB";
      m[33] = "\u0012\u0016V\u00069\u0016_\u0003L\u0010HM\u0001Cq\u0001uy\u001d\b\u0013-5t|\u000e\u0016/\fsd.X,\u0006NG\u0011v\u0007-fo\u0002p&r\u0012q!eU5oB*L\u001b\u000epS=f\u0017'Sh=\u0014TpxV\"s\u00044E\u0010Tx)&\u0019K\nX\u0017y\u0019@\u0006U*#\u0015\u0012 G\u0010\u000eg_ w.\u0018\u0013C\u0001\u001bjxQB\u0010OR-TS\u000e*W&K\u001c\u0006P\u001b4\u0015\u0014o";
      m[34] = "BV\u000e \u0016J\u001aX\u0011 tB_\u0004\u0007$\u0005H>xN\u0003\u0005h\u000f\u0013+=\rxH\u0018\u00139\u0011XCt>&\u001d^Jb\u001883V7aN;Jw:B\u000b\t5@\u001ecN\u001fNwCW(i\u0010K\u001dy\u000ea\u0016\u0019\u0011W\u001ac(E\tAN\u001d$JLW(\u000b0j>A\u0007 \u000f\u0019\u0015cM\tDxBfEYD^\u001cW\u0010a\u0011[\rIu0\u000eJ\u0017\u0014\u0018 \u0016\\\f(\u001fg\fL\u000fYIc\b^s\u0014\u0011<\u000b\u001a\u001aL\u0004h\r'\u0019\u0016\r2\bVO\u0012\t t\u001b\u0017M\nd\u001dC\u0002\u0019\fY";
      m[35] = "\ry3#NWTx%<sU[z\u0000)\u001aQP\u0006p7\u0016Q\u000bo(\"BW6~>>H\u0014Th3#s\u0013Xe}:\t_J;uS";
      m[36] = "yc{n\u0003_i9lj;Pq\u001f}7V`t7`1;\u0005l1c6AQv! Q\u0006Qvju+JC(b\u001c";
      m[37] = "\u0004\u0005\r{N\u001b\u000e\u0003J1qDDO.\u001f:\u001fR3*#\b^Q \u0017\u001e\u0013\u001e\n\u000f\u000b-\u0001\u0018#,\tr\u0015\u001cV\u0013;{\n\u001a\u0013\u0006\u0006\n\u001bL\r;($\n\u0011\u0006\u000e*\u00020LU9?&;c\"Y\u0018\u000e\u0018S\u001aZ42(\u0010R;5\"Om+\u0011L\f\b@,R\u0005!\u0015^2\u0013\f\b5\u00107\u001b>C\u001dP\u0006\u0013\u0006 H\u0019\u0010\u0018t;\u0003LSY\u0016-\u000eQh\rJ=H]\t\u0002\u0013!\u0001!";
      m[38] = "\u0012\u0018;o\u0019_D\u001c\u007f~sKPU?|(O\u0005?^xO\u001fB\u000b|y\u001f\u001e=\u001biMKa,\u0004~G\ts\u0018\tL]5A\u001b\u000bxD\u0010\u0014\u0004\u0018C|\u001eE=(Fx7R?\u0015\\o+\u0010%\u0012rG\rE\r\u0000\\w\u0011bD<1G\rI\u0013\u001adz0\u0014\u0016\u0001>A\u000eaED:7=o9\u001d{\u0006IW\u0016\u0006g|\u001dM\u0006E\u0000";
      m[39] = "{\u001cC\"3=6\tY4BfhIm\u001f\u0013g\u0005\u001bs0(l\u001f\u001et\u0005\"@\u0019^g\u0012\u0013}\u0006Yv\u0003'8._U\f\u0000D\b\u0003R*\u000bh\u001b\nQ\u001028\u001f4R\u0000\u0002?\u00077n0\u00008x*s+xs{?B5\u007fb\u0005\u0005O6{h\u001b[u*zA<:f\t}x\u001e$Cu\ri~\\~N\u007fm'TV43\u007fy\\?";
      m[40] = "%\u007fw\"\u0011Vhjm4`\r6*1\u0007\\\u0007GIb!\u0005\u001ay8@!\u0011Yddj~0\u0001\u007fdu!\u001a\u0005se0\n\u0005Q`hA\u0010\\\t]yf\u00169\u0007`YAv\u0002\rCx`\u0013\\-@[e,\u0000\rejA7\u00067zzW.\u00103q:Y\u0012Z\u001axjt'Q\t!Kl\u0016\n\u0011VGfN]\u0006y7b4\u0011\u0014'?\u000b";
      m[41] = "\u0005Jdg5E\u0007\u0005m1\t\u0018\u0003\b\u007f8e*PL/e6}\u0001\u0017~efM\u0017\u0004/!\t\u001d\u0007\u0015pf2\u0014\u0015J._i\u0001\u0010M!?4\u0011U\u000e\u001f";
      m[42] = "R~6e\u0007*P*t\u0000\u00038Nz.l1k\n&y\u0000\u001e'_!sb\b*B\u001a";
      m[43] = "8-g>-\u00038{`6\u0016*v.q\u0010l6|Oqcg\u001bwOj\u001dz\u0010JxCo*>ooi=X%h^I<J>aOd*QJ[sgch@{xu4r$zec)X\u001cIS~2)D=I@\u001bn\u0010Vmp\u0003'7BID WF{ha\u0010i'{WF\u0019(\bZ,\u007fR(\u00118ya6r\u0000l~\u001box\u00197|a#jG?\u0015";
      m[44] = "RdJ^wO\u0017`\u0014Q\u0016W\u0006zKXzeT9\u0011\u0005\u0016J\u0019k\u0010\u0005t\\\u0014v+\u0005oX\u0014aQQuHW\u0006";
      m[45] = "\n]~H76ZXw\u0015\u0007i\u000fPyQYn\u000fJ}-=~\u0001HwWid\u0011\u000b\u0010";
      m[46] = "P\u001a_4V\u001bRN\u001dQR\tL\u001eG=`]\u0000A\u0011a7_\u000b\u0010QnR\u0000\u000f\u001cAQ";
      m[47] = "w\"\u00045AF#|\t?yK/b-8\tWF%\u000f0\u0006\u0016/}\u001ad\u0000+";
      m[48] = "['tv=\u0012Yh} \u0001O]eo)m}\t\"3~\u0001A\u000eb7r9CAkaN";
      m[49] = "Q]LYd2\u0004\u0014ZR\u00164PPBNz\u0006\u0003\u0014\u001e\u0016\u00168GAF\u0015{(_W])";
      m[50] = "D#p`,NT;f{\u0010F@%}c|t\u0012h%5\u0010F\u001ccrt-DK9b\u0004";
      m[51] = "k){\u0004(\u0007?wv\u000e\u0010\f7bhd.\u0001d~n\u0000t\u00100y\u0014";
      m[52] = "\ry\u001b+\u0018O\u0007\u007f\\a'\u0010M30tZ\u0014<Q\u0001c\u001e\u0005\u0011q\u001aYl\u000b<@\"/`\u00191uYjUL_x\r\u007f{0-s\u0007(\u001b\u0017;s&TG\u000f\u000bC9cu'\u001dr\u000b_\u007f\bX_\u0012-\u0019'<b\u0010~k\f\"U-aM)9o#)a<\ne\u0007a\u00194$Q;l~\t\bP'\u0013\u0017\f\u000e`\u0007+B\t\u001f~bkU\u0018Z%\u0000}X\u0005a#\u0006vXH\b{\u0013\"^u";
      m[53] = "V\u001ae=5@\u0003Ss6GFW\u0017k*+t\u0007Z:}GM\u0004\u001521&B]\t{M.YW\u000f7 >AA\u0014\u000b";
      m[54] = "\u0004-+>^\u001b\u0004{,6e<\u000bdg#]\u0010xt\u0016o/S}r%.\u0003_Y~\u001d\u001c#\u000b@[\u0017h\u001f%Ci2\u0016\u0002<z-2k\u0006]PHlhX&Az+\u0012!\u000e\u0005~:0<0Zu\b\u0010T\u0005{~\u0010n\u0017\u001b\n~\u001c)7!|y\u001d14)fGn5\u0001%hh\u001b \u001fZX.\u0005RZ^Ji.)\u0003XD-W*\u0017\u000f\u0001/5<\u001a\u0012:";
      m[55] = "bRw6@&<Dnw#/nQPoG=n-0m\u001d,yIj|I+\u0003";
      m[56] = "v\u0017#\u0016T2.\u0019<\u00166:kE%3]a.\n\u001d\u0002_\"\u007f*\u001e \u000f\u0003y-\u0016\u001d\u007f\u000e7\u0007e l\u001b\u0007'\"-h4\f\"!R\f\u0003,X Qyb;\u0003'$k\r\u00079\n\rl \u001c1\u001c+kf\u0005$a\u001e\u000f/\rYh\no2w\u0019\u0014\u0017R\u0015+W#\u000ey\u001c\u001a,\u0006.J6\r\u0006\u001doSn}\u0006(RQ9'\u0016X\u0017D2|S:\u0001I/GU<\nIb.\r)^O_";
      m[57] = "\u001eu\u0001(.\u0007F{\u001e(L\u000f\u0003'\b,=\u0005b[A\u000b=%S0$555\u0014;\u001c1)\u0015\u001fW1.%\u0013\u0016A\u00170\u000b\u001bkBA3r:fa\u0004\u0001\r\rB@A\u0017v:\u001ft'a(\u0006AZ\u0001i.TMt\u0015k\u0010\bUbA\u0015\u001c\u0007\u0010t'\u0003\b'bb\b(7TI@B\u0001|5\u001eEJQ|\u0013@t\u001fi)\u0016Qjzm(\u000fP6\u00135=[V\u000b\u0010o4\u0001SzFk0\u0013/7\u001e43WFo\u000b`5j";
      m[58] = "CEZgB|Z\u0019M0)w]EZ4Uq[(\u0011fFv\u0019EE8K|!";
      m[59] = "$\u0005h\u0006hei\u0010r\u0010\u0019>7PS[G7t\u0003O[f\u000bX$/\u000f\u007f\u0018IEW\u0006K\u0006E\u000e%4f9 8x\u0000G'x'x\u000bc<]7*PI='9JZk\u0015F\u0018F\u0004r\u0006{'J\u000eS\u001ek,LZV6d\u0017)8zjV7u\u000bx\u001ep#I\u0017F;`\u0018N[v+]\"Ljz8t@.\u0012pk}\u0013\u0014Ww8*\u0015n\u001bef\"|";
      m[60] = "u/R\u0014L6xpO\u001a7(|i^\u001f[\u001a(%\u0007A\rMsxDB\\'j$S\u00157";
      m[61] = "WUh9qd\r\u0013)7\u000fqTJpdf}mDptb\u001b\u000fIqv2rW\\%p\u000f";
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
            "me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b"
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
         if (var6 != 224 && var6 != 'E' && var6 != 233 && var6 != 223) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 231) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'P') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 224) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'E') {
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
               var10 = v(643713210928776L);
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
               case 0 -> 7;
               case 1 -> 4;
               case 2 -> 62;
               case 3 -> 17;
               case 4 -> 50;
               case 5 -> 25;
               case 6 -> 21;
               case 7 -> 43;
               case 8 -> 44;
               case 9 -> 28;
               case 10 -> 36;
               case 11 -> 24;
               case 12 -> 30;
               case 13 -> 42;
               case 14 -> 1;
               case 15 -> 55;
               case 16 -> 34;
               case 17 -> 38;
               case 18 -> 16;
               case 19 -> 45;
               case 20 -> 41;
               case 21 -> 33;
               case 22 -> 59;
               case 23 -> 57;
               case 24 -> 49;
               case 25 -> 6;
               case 26 -> 29;
               case 27 -> 58;
               case 28 -> 14;
               case 29 -> 56;
               case 30 -> 32;
               case 31 -> 60;
               case 32 -> 20;
               case 33 -> 13;
               case 34 -> 11;
               case 35 -> 9;
               case 36 -> 12;
               case 37 -> 39;
               case 38 -> 8;
               case 39 -> 26;
               case 40 -> 40;
               case 41 -> 0;
               case 42 -> 22;
               case 43 -> 51;
               case 44 -> 61;
               case 45 -> 3;
               case 46 -> 54;
               case 47 -> 19;
               case 48 -> 23;
               case 49 -> 27;
               case 50 -> 63;
               case 51 -> 46;
               case 52 -> 15;
               case 53 -> 48;
               case 54 -> 53;
               case 55 -> 47;
               case 56 -> 5;
               case 57 -> 37;
               case 58 -> 35;
               case 59 -> 10;
               case 60 -> 2;
               case 61 -> 31;
               case 62 -> 18;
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

            n[var2] = new String(var10);
            return var2;
         }
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa var1
   ) {
      this.m$$XLvW6DYTmirZpJHT9tgzpSrFUBRYsvqsdlbW8pp3TPWcswy8xbOEN3DEGn3HRRum0W66qgA2F7Jp49xZgCgFxng8Tl82WrrVd = f<"ç">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 3293772782091817L
      );
      this.m$$FJhnYVE2tAsPKRbOqAYbljpDQ6hYSz7oleOctXHDESCVuBeYNWlJuOneWDygGVZoli337hnRVuDt2PCFUr5pIYEGIzlwSymOR = f<"P">(
         f<"ç">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2997067507185501L),
         3148839828839250L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      Tessellator var2 = f<"P">(3428838083629242L);
      BufferBuilder var3 = f<"ç">(var2, DrawMode.field_29344, VertexFormats.field_1576, 2897972358137989L);
      this.m$$NtZ5kEvQykcz75iKwoyWp180DzDu3WANctlznDzhKosGnLnSw6YIJ1X4gff03afhFlILqcMwhED7lJDIHIml2j17F4jU5wuuL = var3;
      Iterator var4 = f<"ç">(
         f<"ç">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 4245847531482206L),
         4127546918230964L
      );

      while (f<"ç">(var4, 3333668024307923L)) {
         Entity var5 = (Entity)f<"ç">(var4, 3619646391903121L);

         try {
            if (!f<"ç">(
               this,
               var5,
               b(8459, 4324298805641057848L)
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 2
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 1
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 1,
               3707600190104469L
            )) {
               continue;
            }
         } catch (InvalidIdentifierException var11) {
            throw a(var11);
         }

         zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var6 = new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
            this
         );
         if (var5 instanceof ProjectileEntity var7) {
            try {
               if (!f<"ç">(
                  this.m$$ZC46Y4o8vgXeqWJwi0VojvP02DCM8n1CPzLeP7BbJw8psq6g0NOTaRn03deowSvtWwLVoCfjKav8uGTAfYbbxta1ynLk55whT,
                  var7,
                  true,
                  f<"ç">(var1, 2740224625493817L),
                  4052149694096744L
               )) {
                  continue;
               }
            } catch (InvalidIdentifierException var10) {
               throw a(var10);
            }
         } else if (var5 instanceof PlayerEntity var8) {
            try {
               if (!f<"ç">(
                  this.m$$ZC46Y4o8vgXeqWJwi0VojvP02DCM8n1CPzLeP7BbJw8psq6g0NOTaRn03deowSvtWwLVoCfjKav8uGTAfYbbxta1ynLk55whT,
                  var8,
                  f<"ç">(
                     var8,
                     f<"ç">(
                        this,
                        var8,
                        (
                                 (int)(
                                       c(6895, 1249474036145477997L)
                                          - (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   >>> b(2403, 1112888853704916574L)
                                                & b(26727, 2346370637276503901L)
                                          )
                                          - (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                & b(10805, 9128016847305219342L)
                                          )
                                    )
                                    & b(10805, 9128016847305219342L)
                              )
                              << b(23466, 3276314488749485204L)
                           | (int)(
                                 c(29986, 2387408853488481954L)
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             >>> b(23466, 3276314488749485204L)
                                          & b(10805, 9128016847305219342L)
                                    )
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(10805, 9128016847305219342L)
                                    )
                              )
                              & b(10805, 9128016847305219342L),
                        2621550406472018L
                     ),
                     3732431080913101L
                  ),
                  0.0,
                  true,
                  f<"ç">(var1, 2740224625493817L),
                  2436354821881391L
               )) {
                  continue;
               }
            } catch (InvalidIdentifierException var9) {
               throw a(var9);
            }
         }

         f<"ç">(var6, 2883247371407255L);
         f<"ç">(var6, var5, 2386114048471104L);
         f<"ç">(var6, var1, 4187797463878488L);
         f<"ç">(var6, 2770813017063360L);
      }

      f<"P">(
         f<"ç">(
            (Float)f<"ç">(this.m$$89P34zaE0JtbzWnxasWBssjm5oyEqW143T8UJEZtvuUUdbR1dRouQnEyhHFiyj56aeF40EbOBvzCYnQRCSdhAQkkpae4pDlX9, 3932864828153562L),
            3194045483984202L
         ),
         2545202355370229L
      );
      hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         m$$fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45.m$$IqA9eTODQODqKnmjp1YKvoX78844y2boIQ3dD0Wp2TL2PaXokZ9iQj6kvTyqOovHbiayK8l1XdEyAUcDGznvR7qZexHWtEmIA()
      );
      URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
         var3
      );
   }

   public Hand m$$RTC62XVhqw1KkUj7jdwfx1CGu9l56xG0s3smzAbemPTos8feVIIe5RCmBJB2dEazz1HyQ92PIi6DKz0GqiL9yjlwRxpCL9WpB(PlayerEntity var1, int var2) {
      Item var3 = f<"ç">(f<"ç">(var1, 3517947798056213L), 3586358979843518L);

      try {
         if (f<"ç">(
            this.m$$ZC46Y4o8vgXeqWJwi0VojvP02DCM8n1CPzLeP7BbJw8psq6g0NOTaRn03deowSvtWwLVoCfjKav8uGTAfYbbxta1ynLk55whT,
            var3,
            (
                     (
                              b(27761, 4378246818956729155L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ var2
                                    )
                                 ^ b(23830, 8358778933878319650L) + b(899, 1458898688799421618L)
                           )
                           >>> b(28157, 4440814452094032587L)
                        | (
                              b(21236, 5252665506402559437L)
                                    + (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          ^ var2
                                    )
                                 ^ b(15507, 2664712826577161124L) + b(5126, 1427041735363470142L)
                           )
                           << b(23129, 3072373108631956844L)
                  )
                  - (var2 << b(5126, 1427041735363470142L))
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> b(15507, 2664712826577161124L),
            3947926868648283L
         )) {
            return Hand.field_5808;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      return Hand.field_5810;
   }

   public boolean m$$ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM(Entity param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: instanceof net/minecraft/entity/projectile/WitherSkullEntity
      // 04: ifeq 0d
      // 07: bipush 0
      // 08: ireturn
      // 09: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c: athrow
      // 0d: aload 1
      // 0e: instanceof net/minecraft/entity/player/PlayerEntity
      // 11: ifeq 71
      // 14: aload 0
      // 15: getfield me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.m$$GYIgctHo1F6Tsy1Wtj7QFrpwzRFW12wzpUetaZWeJhC9MWs1rPfbue0VSxiWCFalnGJ7bQxNDKlXTVDw8MefNsDTqERHFzLzK Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 18: ldc2_w 3932864828153562
      // 1b: invokedynamic ç (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: checkcast java/lang/Boolean
      // 23: ldc2_w 4347791992408737
      // 26: invokedynamic ç (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 71
      // 2e: goto 35
      // 31: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: aload 1
      // 36: getstatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 39: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3c: if_acmpeq 67
      // 3f: goto 46
      // 42: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 45: athrow
      // 46: aload 0
      // 47: getfield me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.m$$Zjnms4mTjgZSFrN7mw8x4rI5cxM080XVjlfR4bzWIPf8wjYJ30jekn0WkqkBN8zVyH4ZNCPJLtLqemnbcQHCzEGdUBqpzgBVp Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4a: ldc2_w 3932864828153562
      // 4d: invokedynamic ç (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: checkcast java/lang/Boolean
      // 55: ldc2_w 4347791992408737
      // 58: invokedynamic ç (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifne 6f
      // 60: goto 67
      // 63: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 66: athrow
      // 67: bipush 1
      // 68: goto 70
      // 6b: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6e: athrow
      // 6f: bipush 0
      // 70: ireturn
      // 71: aload 1
      // 72: instanceof net/minecraft/entity/projectile/ProjectileEntity
      // 75: ifeq a1
      // 78: aload 0
      // 79: getfield me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.m$$v0X0pRteVEKnIQmi3Le97gWSJu7pExx1OQmF3BVamK2cME0CxcbYC8BIh6EeDKf21T7bM5roB0CHWhK9MQ3LT2qeq0C0eRpdo Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 7c: ldc2_w 3932864828153562
      // 7f: invokedynamic ç (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: checkcast java/lang/Boolean
      // 87: ldc2_w 4347791992408737
      // 8a: invokedynamic ç (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ifeq a1
      // 92: goto 99
      // 95: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 98: athrow
      // 99: bipush 1
      // 9a: goto a2
      // 9d: invokestatic me/mioclient/m$$CCz0p1NGU7IhTmsbGzF1vwT7ROgn9ihdf4WOqXq6osuHBJKSQ7PvJ3STUTMzwfvGJuOCOwBdfQrI40SrFBCQMiDEZkDOEiZ8b.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a0: athrow
      // a1: bipush 0
      // a2: ireturn
   }

   public static String m$$xcilgJzeT0JDZ4yo66GyiinClNnVXEgdNrqvYDiEd6Zz9xRi9RoJuBIi71JDiKqSEv4mRvvKppC1rEnQi5i7nRUHSq4L5k4Ty(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{53, 23, -77, -54, -125, -27, 20, 12, 12, 44, -113, 103, 75, -58, -17, -91, 46, -34, -81, -105, 88};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 21];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public Vec3d m$$JZnnEGWJz5hecdWF4QHDwfNTnQE2rzKwmOntoP9j0aNZytltshcWAi6IaStq9KXgp7t1otbPnqQECJ1mJPe1i6mRe1S5J814Q(int var1) {
      return this.m$$XLvW6DYTmirZpJHT9tgzpSrFUBRYsvqsdlbW8pp3TPWcswy8xbOEN3DEGn3HRRum0W66qgA2F7Jp49xZgCgFxng8Tl82WrrVd;
   }

   public float m$$stIiSsGTlmdzpdW3xW6XlH5cLlIUx14T3usDZVsBdjdAykTBpmJtJwsjRc4sniG6idvZiaX4iupkUTHMCrxQAaoKvkuVI3vqI(int var1) {
      return this.m$$FJhnYVE2tAsPKRbOqAYbljpDQ6hYSz7oleOctXHDESCVuBeYNWlJuOneWDygGVZoli337hnRVuDt2PCFUr5pIYEGIzlwSymOR;
   }
}
