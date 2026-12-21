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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import me.mioclient.m..5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public class m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$qU4D2h4vAGSgF12Ps7KIE19XDEoT4iWrjEswIAClsWqSXNWFNfHvT0r7UXhF99nZvgbcAOb2jzCwXmMfLN25I9p2PykH8H2Jt;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fIWbVVdqs7AdqhlBY0VSGR8YkQN8TaGWgbAlTbzLhnsVNMW0aMA5HQekBXTxqaT7DLhWCmBRVEGs95Nhl5sMZt194Ki9otlz1;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$9OX2hL4xNYz9APfb0qPy0ZODuNsgwZCJt80CPpzZyFB8WUxcRc2vDeCU1RIsjDNmOLjDI1slVyvcSiRrMAzGvxgn6fYtrkm8z;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$tgs9JxJjk16JeYXBMCJBIAAzfekfeoQhtMYtpVFcqK0WGuIuC47YXHpRPgoz3mMwJAUzsP9BzDIfkHSQCZebqGSFlFcQBAiYu;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$pxnA7vbBMy4Mqlbu317F2Y4CRYQ9PKVjeZShh1erqtA8FGufu2f7DhtcjPxGm8Eo5BBuw1XPEHtuYVwt3k47miW520asP0APw;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fsB6rrfcVa2gC3k9U58vW0jNaZvCmS6YHnqWp9ryjPnLGAzBFhb4cKtWpwhfpKwn2HNzvs4Pv9VXry83qTGp54Py1dzrFtuYy;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$UfWnS54xFlQs1MSqADtGni1fdQrs4BkD2J0rN43ztpTceEwWFCT4k3XqD4WPgI7SIXL7bjuQRHJxE2RsKd7vp5ah71ehRAsGW;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Vn4ZDsUsltt2PNBFdzXaZ5RSKA0nai4Yb2UskfkQYVHbWMcUQLCqXxLBmH3DiSqpSupXPfsNSMlaAK9jkGWbCpYUecHCr6Jez;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$J3U8cV0Qx8oedXgCkovvqjvQVpsox2p2OWsl95WGLyIR7aqEY6wietwy9ZbKU0Bj5OXZvtMP4QSP6GVZeGCFO1u7N39P2FflY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Ry3Jad68JFXg93oA48MCRRAIWSj6bMTZA1ZhW2Wgm93jwvQXvwQ1rCXaX2CZMVYPEZxu1v0wYUIItFqFzGFyDGJyOBKr3KSLI;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Cl8HeABLMjA7EtVjONBn93oyKh069PpfkACs12iweily3ywVTwYqHkHQGyI1TyK8bOBbsEPrVb0bHZn8VQXk89t7RwT1Yurby;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6P97Aoo3l4wLdso3YoQwXpGMarzTYp0Jg25YXlnWcQsLyFgY1r2UBZFcfGqL8a7lXM2uU1AfZ090fdIWStNcRYHe0qVa7iSJe;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$l4uSus1u3FLnXkKhXik8OpllcVfF67IlYrl8biOUi0dswqsUXDC0uItyYAtvajODo2yj6XzjeNtbd5NkDABeoIN0yF4hzpWdH;
   public final List m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final Object[] i = new Object[72];
   public static final String[] j = new String[72];

   public m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl() {
      super(
         c(13826, -18411),
         c(13827, -30303),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mC9dizgP2qnRzt8OpjfIEHi7UR3wfB0aIyaDlWvhi8fpy1j3kA5HSRQIBEOBebgPNgLRvwv6fVWHqImOrWGbM1qAZGqoeObmJ,
         new String[0]
      );
      f<"ê">(this, 3262404350283457L);
      this.m$$l4uSus1u3FLnXkKhXik8OpllcVfF67IlYrl8biOUi0dswqsUXDC0uItyYAtvajODo2yj6XzjeNtbd5NkDABeoIN0yF4hzpWdH = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3 = f<"ê">(new ArrayList(), 3939825507349549L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var17 = new String[2];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj<"vPH4H53WvQHnNBwLmS4i",1691424792>())
         .length();
      char var13 = '3';
      int var12 = -1;

      while (true) {
         char[] var10002;
         label56: {
            char[] var10003 = var14.substring(++var12, var12 + var13).toCharArray();
            int var10004 = var10003.length;
            int var18 = 0;
            byte var33 = 30;
            var10002 = var10003;
            int var21 = var10004;
            byte var38;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var38 = 30;
               var10006 = var18;
            } else {
               var33 = 30;
               var21 = var10004;
               if (var10004 <= var18) {
                  break label56;
               }

               var10005 = var10003;
               var38 = 30;
               var10006 = var18;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var38 ^ switch (var18 % 7) {
                  case 0 -> 20;
                  case 1 -> 110;
                  case 2 -> 112;
                  case 3 -> 22;
                  case 4 -> 121;
                  case 5 -> 22;
                  default -> 98;
               });
               var18++;
               if (var33 == 0) {
                  var10006 = var33;
                  var10005 = var10002;
                  var38 = var33;
               } else {
                  if (var21 <= var18) {
                     break;
                  }

                  var10005 = var10002;
                  var38 = var33;
                  var10006 = var18;
               }
            }
         }

         String var35 = new String(var10002).intern();
         int var23 = -1;
         var17[var15++] = var35;
         if ((var12 += var13) >= var16) {
            e = var17;
            f = new String[2];
            long var4 = 4125867399516581405L;
            long[] var10 = new long[45];
            int var7 = 0;
            String var8;
            int var9 = (var8 = (String).m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj<"04BZ9CFaSNrR9KsWvgl8",812200652>())
               .length();
            byte var6 = 0;

            label40:
            while (true) {
               var23 = var6;
               var6 += 8;
               byte[] var11 = var8.substring(var23, var6)
                  .getBytes(
                     (String).m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj<"teEKhwuxI2swlYHWQnu0",1008234066>()
                  );
               long[] var10000 = var10;
               var23 = var7++;
               long var30 = (var11[0] & 255L) << 56
                  | (var11[1] & 255L) << 48
                  | (var11[2] & 255L) << 40
                  | (var11[3] & 255L) << 32
                  | (var11[4] & 255L) << 24
                  | (var11[5] & 255L) << 16
                  | (var11[6] & 255L) << 8
                  | var11[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var43 = var30 ^ var4;
                  switch (var36) {
                     case 0:
                        var10000[var23] = var43;
                        if (var6 >= var9) {
                           g = var10;
                           h = new Integer[45];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              16927, 4815497404465467580L
                           );
                           long var2 = 5258456101731935377L;
                           long var32 = 1003251615864689639L ^ var2;
                           byte var27 = -1;
                           long var0 = var32;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"ê">(
                              var0, 4437033365504902L
                           );
                           return;
                        }
                        break;
                     default:
                        var10000[var23] = var43;
                        if (var6 < var9) {
                           continue label40;
                        }

                        var9 = (var8 = (String).m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj<"KT1JvW3e4v8QiZdLZabV",1240851389>())
                           .length();
                        var6 = 0;
                  }

                  byte var26 = var6;
                  var6 += 8;
                  var11 = var8.substring(var26, var6)
                     .getBytes(
                        (String).m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj<"rucDE1ZvAjTQPbYE4FH1",800638941>()
                     );
                  var10000 = var10;
                  var23 = var7++;
                  var30 = (var11[0] & 255L) << 56
                     | (var11[1] & 255L) << 48
                     | (var11[2] & 255L) << 40
                     | (var11[3] & 255L) << 32
                     | (var11[4] & 255L) << 24
                     | (var11[5] & 255L) << 16
                     | (var11[6] & 255L) << 8
                     | var11[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var13 = var14.charAt(var12);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4737;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   public static Method x(long var0) {
      int var2 = u(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = j[var2];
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
               i[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(138803026524331L);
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
                     i[var2] = var17;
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
               var21 = v(138803026524331L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 13827) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 144;
            case 1 -> 163;
            case 2 -> 71;
            case 3 -> 242;
            case 4 -> 120;
            case 5 -> 6;
            case 6 -> 129;
            case 7 -> 151;
            case 8 -> 251;
            case 9 -> 122;
            case 10 -> 250;
            case 11 -> 254;
            case 12 -> 201;
            case 13 -> 117;
            case 14 -> 44;
            case 15 -> 202;
            case 16 -> 175;
            case 17 -> 4;
            case 18 -> 213;
            case 19 -> 191;
            case 20 -> 248;
            case 21 -> 110;
            case 22 -> 1;
            case 23 -> 123;
            case 24 -> 98;
            case 25 -> 158;
            case 26 -> 189;
            case 27 -> 81;
            case 28 -> 231;
            case 29 -> 218;
            case 30 -> 137;
            case 31 -> 142;
            case 32 -> 37;
            case 33 -> 172;
            case 34 -> 70;
            case 35 -> 240;
            case 36 -> 21;
            case 37 -> 193;
            case 38 -> 171;
            case 39 -> 134;
            case 40 -> 190;
            case 41 -> 160;
            case 42 -> 75;
            case 43 -> 61;
            case 44 -> 253;
            case 45 -> 237;
            case 46 -> 199;
            case 47 -> 136;
            case 48 -> 46;
            case 49 -> 220;
            case 50 -> 40;
            case 51 -> 35;
            case 52 -> 244;
            case 53 -> 72;
            case 54 -> 104;
            case 55 -> 2;
            case 56 -> 90;
            case 57 -> 194;
            case 58 -> 8;
            case 59 -> 128;
            case 60 -> 31;
            case 61 -> 95;
            case 62 -> 211;
            case 63 -> 84;
            case 64 -> 156;
            case 65 -> 83;
            case 66 -> 55;
            case 67 -> 88;
            case 68 -> 22;
            case 69 -> 179;
            case 70 -> 114;
            case 71 -> 138;
            case 72 -> 47;
            case 73 -> 153;
            case 74 -> 226;
            case 75 -> 224;
            case 76 -> 146;
            case 77 -> 115;
            case 78 -> 103;
            case 79 -> 154;
            case 80 -> 64;
            case 81 -> 108;
            case 82 -> 157;
            case 83 -> 73;
            case 84 -> 96;
            case 85 -> 239;
            case 86 -> 133;
            case 87 -> 102;
            case 88 -> 26;
            case 89 -> 204;
            case 90 -> 243;
            case 91 -> 16;
            case 92 -> 92;
            case 93 -> 205;
            case 94 -> 23;
            case 95 -> 57;
            case 96 -> 228;
            case 97 -> 173;
            case 98 -> 187;
            case 99 -> 63;
            case 100 -> 29;
            case 101 -> 79;
            case 102 -> 39;
            case 103 -> 74;
            case 104 -> 227;
            case 105 -> 101;
            case 106 -> 209;
            case 107 -> 78;
            case 108 -> 85;
            case 109 -> 159;
            case 110 -> 17;
            case 111 -> 198;
            case 112 -> 45;
            case 113 -> 150;
            case 114 -> 28;
            case 115 -> 234;
            case 116 -> 236;
            case 117 -> 121;
            case 118 -> 245;
            case 119 -> 223;
            case 120 -> 125;
            case 121 -> 97;
            case 122 -> 53;
            case 123 -> 76;
            case 124 -> 48;
            case 125 -> 126;
            case 126 -> 180;
            case 127 -> 33;
            case 128 -> 238;
            case 129 -> 235;
            case 130 -> 174;
            case 131 -> 109;
            case 132 -> 32;
            case 133 -> 162;
            case 134 -> 49;
            case 135 -> 177;
            case 136 -> 221;
            case 137 -> 38;
            case 138 -> 5;
            case 139 -> 139;
            case 140 -> 65;
            case 141 -> 186;
            case 142 -> 155;
            case 143 -> 56;
            case 144 -> 50;
            case 145 -> 24;
            case 146 -> 127;
            case 147 -> 168;
            case 148 -> 167;
            case 149 -> 241;
            case 150 -> 185;
            case 151 -> 252;
            case 152 -> 130;
            case 153 -> 141;
            case 154 -> 59;
            case 155 -> 143;
            case 156 -> 149;
            case 157 -> 99;
            case 158 -> 27;
            case 159 -> 69;
            case 160 -> 182;
            case 161 -> 170;
            case 162 -> 215;
            case 163 -> 111;
            case 164 -> 124;
            case 165 -> 25;
            case 166 -> 246;
            case 167 -> 222;
            case 168 -> 105;
            case 169 -> 230;
            case 170 -> 152;
            case 171 -> 66;
            case 172 -> 196;
            case 173 -> 51;
            case 174 -> 145;
            case 175 -> 229;
            case 176 -> 14;
            case 177 -> 208;
            case 178 -> 225;
            case 179 -> 91;
            case 180 -> 0;
            case 181 -> 135;
            case 182 -> 60;
            case 183 -> 166;
            case 184 -> 184;
            case 185 -> 100;
            case 186 -> 192;
            case 187 -> 147;
            case 188 -> 195;
            case 189 -> 80;
            case 190 -> 52;
            case 191 -> 107;
            case 192 -> 34;
            case 193 -> 30;
            case 194 -> 89;
            case 195 -> 219;
            case 196 -> 62;
            case 197 -> 86;
            case 198 -> 212;
            case 199 -> 13;
            case 200 -> 216;
            case 201 -> 12;
            case 202 -> 11;
            case 203 -> 197;
            case 204 -> 10;
            case 205 -> 132;
            case 206 -> 148;
            case 207 -> 119;
            case 208 -> 113;
            case 209 -> 20;
            case 210 -> 68;
            case 211 -> 41;
            case 212 -> 210;
            case 213 -> 161;
            case 214 -> 77;
            case 215 -> 15;
            case 216 -> 200;
            case 217 -> 36;
            case 218 -> 169;
            case 219 -> 67;
            case 220 -> 82;
            case 221 -> 131;
            case 222 -> 247;
            case 223 -> 249;
            case 224 -> 217;
            case 225 -> 214;
            case 226 -> 183;
            case 227 -> 19;
            case 228 -> 3;
            case 229 -> 58;
            case 230 -> 43;
            case 231 -> 42;
            case 232 -> 54;
            case 233 -> 140;
            case 234 -> 18;
            case 235 -> 203;
            case 236 -> 164;
            case 237 -> 116;
            case 238 -> 112;
            case 239 -> 188;
            case 240 -> 207;
            case 241 -> 233;
            case 242 -> 106;
            case 243 -> 165;
            case 244 -> 178;
            case 245 -> 7;
            case 246 -> 118;
            case 247 -> 255;
            case 248 -> 206;
            case 249 -> 87;
            case 250 -> 94;
            case 251 -> 93;
            case 252 -> 176;
            case 253 -> 181;
            case 254 -> 9;
            default -> 232;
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

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'c' && var6 != 222 && var6 != 198 && var6 != 216) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 232) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 234) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'c') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 222) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 198) {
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
            "me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl"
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

   public static void f() {
      i[0] = "xfy\u0012~\"fnc]\u001f5xbl\u0007#";
      i[1] = "qLjNk\u0013zC{\u0001\n\u001dqH\u007f[";
      i[2] = "c\u0019R\u0017j1m\u0010\u0015\u001fm* \u0011X^6)G\u000b:\u000fEnz\u001113L+:/\u00188`\u001fc\u00142JP\u0017lL\u0012\nk$dID/`\u0014]1)#K$T\u001f$\th<w2?=moz\u0004\u00141U\u0013z*>?o\u0004K\u0018O\u0014s\u0012L\r5\f2\u000b]$91R\u0011<\u0018(\u000bu\n;,;\u00021";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "ww[\u001cG%y~\u001c\u0014@>4\u007fQUO\u001bO`\u001b9I\u001b.B@\u001c{$rz,\u0016Y8_`0+g<R+1=G\u001d*@\u0007$GylYC\u000bH\u001c)X%Cl/.AE+f\fuEF4E\u0006O[\u0011\u0016o\u000bHg\u0005Gy\"s\\\u0004\u0002|\u0005{ \u0017\u0005C\u001e\u007f*\r\u0000\u001a;r&\u00049C";
      i[5] = long.class;
      j[5] = "java/lang/Long";
      i[6] = "X\u000byU(QX\u000bn\t$^B@n\u0017$KE1<Ow\u0001";
      i[7] = boolean.class;
      j[7] = "java/lang/Boolean";
      i[8] = "\b3+rV>\u0006:lzQ%K;!;R6\u000faiPx;\u00078UtX\u0014(7g^Z=-\"TWW=+\u0005Nr\u000b#'a`oo>\u0002<CyR9\u0006\u0012Vn\n\u0015\n>3Ilh]\u0012kL\u0007;\u0012\u0002p(Y`\\gApve\u0010`w{W\"\u0016.tgk7\u0010\u0014Kng(,5lY\n";
      i[9] = "kw\u0005~^``x\u001412cnz\u0016~\u001e";
      i[10] = "\u0000T\u001exi\u0014\u001e\\\u00047\u000b\b\u0019A";
      i[11] = "\u001c %_\u0012\u001d\u001c 2\u0003\u001e\u0012\u0006k2\u001d\u001e\u0007\u0001\u001a`FFM";
      i[12] = "\u0010c\u000f`A\u0007\u0010c\u0018<M\b\n(\u0018\"M\u001d\rYJy\u0015\\";
      i[13] = "g2K>?<l=ZqX>y6Z:c";
      i[14] = "\u001drBG\u0017g\u0013{\u0005O\u0010|^zH\u000e&r\u0002O.[5Y\u0001Y^`\u001087Y*I\u0010a8v\u0003\u0012\u000e8\u0003u>F\u001d_\u0003B]ZJI&G&h3B\u0007F\u000bZ\u0019A\"^\"E\u0015z\u0007E\u0002o.K\u0002T^^\bd9@\u0002y-BGZ%\u0013.=EETX)z8]\u000eCIa\u001ay\u001dy\u0004";
      i[15] = void.class;
      j[15] = "java/lang/Void";
      i[16] = "\u0003_\"y2k\u0003_5%>d\u0019\u00145;>q\u001eegef5";
      i[17] = float.class;
      j[17] = "java/lang/Float";
      i[18] = "\u0002%w$\u0019W\u001c-mkQW\u0006'u,XLF\u0014s SK\u000b%u ";
      i[19] = double.class;
      j[19] = "java/lang/Double";
      i[20] = "!<L?\u0014|?4VpYf%>O,Hl%)\u0014\nSd.\bT7N";
      i[21] = "aQQ\bO\u001boX\u0016\u0000H\u0000\"Y[Ap7DD*+s#[p<\fB\"D\r3\"c3KML\u0006\u0011G{\u007f\u0016\u0012I\u001e[`-\u0014ABN^\u001a$E\u0003|X\u0014\u0012\u0017AdrN\u0015TF5\\G\u0000m\u0006Gl\bVw\u0015g\u0002\u000f\u0017\u0016Lm\u0001\u0013(\u0013;Jp\u00190\u0012=Zb2\"i\u0015y\u0006/1U";
      i[22] = "+3GPi;+3P\fe41xP\u0012e!6\t\u0001J7";
      i[23] = "\u000eZ";
      i[24] = "B\fueS\tL\u00052mT\u0012\u0001\u0004\u007f,^Wu\n\u0016ju\u000bV&\u000bgn!\u001e-\u0010PC\fh1hf[\fE\u001f\u0001]\u0003#\u001a31X\u0003\u000bJ\u0007\u0001^\fUy\u0003\u0010EN\u0005n_?rM-]Y\u0013N\\\u001fb\u0007?LY'c9\u001e{h)\u001a\u001b\u001aK\u000b\u0015\u0017?\u0003G@\u0010z[\u0016<H,[\u0019\u0001qV";
      i[25] = "+\t\\\n\u0003W \u0006MEkW.\t^";
      i[26] = "\u0019DU1B\u001e\u0017M\u00129E\u0005ZL_x~:\rG\u0014\u001f{\u0010\u0010P)\u000ff>\u001cn\u0011,\u001e$\rD?=q\u001a'q,>HF7\u0015\u000b$M$\u0013O1\u000eH\u00001K<i{\u0015;E,?M99TJ\u0018N\u0003\u0007b\t(q:Mv(\u0017A\u0006\u0004V#\u001fB9&m\u00194\u007f\u0014D\u0017,.i43\u0015\u0018/O";
      i[27] = "\u007f/zv.Z\u007f/m*\"Uedm4\"@b\u0015?ju\u000b";
      i[28] = "\u0013:\u000e$B\t\u001d3I,E\u0012P2\u0004mC,\u001b5i\u0000RUN4\u0019-]/\u000f=T<y^\u000f'S\u0019s+3g\u00113y\u000fK\u000fa\u007f{$0nv\u0000\u0019\u0012&h\u0019|\u0013\t/5D\u001e`\u00005\u0005R1C%2\u001bA\u0018\u0013\f1fp+\u007f\u0015:\u0007x\u000b\u001e!\r\u0015G=g\nL8k+i%\u00109W\u0005m";
      i[29] = "?,#Z1\u0018!$9\u0015V\u00190?4Op\u001f";
      i[30] = "z_P\u001e\u001acz_GB\u0016l`\u0014G\\\u0016yge\u0016\u0003O";
      i[31] = "#\bS:A=(\u0007Bu&%,\u001bD9\u00034";
      i[32] = "5\u0017\u000f\bAX5\u0017\u0018TMW/\\\u0018JMB(-M\u0015\u0014";
      i[33] = "rw";
      i[34] = ">}p>?' ujqw':\u007fr6~<z_i1b'9yt";
      i[35] = "X\nH[?$F\u0002R\u0014R>^\u0007[Ye8]\u0005M";
      i[36] = "6d(d!?hu#!] a{\rt9<j\u0007i|=$=u<-$.\u0007";
      i[37] = "\n Epz-\u001cb\u001f3\u0004k\u000ebO=\u0004+\u0002yG{v~S`MAmp\u000edOyhq\u0012i\"";
      i[38] = "\u0017 i\u0003)\u0013\u001b0;\u0010@\rF50\u000f,?\u0016vkY@\u0002S%.\u0007:\u0013N&)h+\u0007H8=\u0001)\u0001\u00170P";
      i[39] = "?:b\u0017h8hdd\u001b\f&*t2;S.y#f\bT\u0019B$:Fi\u0013z\u001f#>U%?b\u0019=G\u0005@\u00006(m?:#>'O\u0013m:\u001e&|{^9%Ba\u0005w\u0001\u0013*@&>\u001a\u00113~(x<4&E%e>\u0014\u00115\nj >2I\bb\u0011e\u00036\u0011jb\u0013@Rz}!'x6\"f=e\ncs\u007f7_Dezm1$Hu(~X";
      i[40] = "D\u00027\ni\t\u0010J<\u0006QR\u001c^z\u00050_\u00008?\u0000n\bKQ9\u0000nG{\u0005kWlA\u0006Y8\t(9";
      i[41] = "PMn4\\\u0004\u0004\u0005e8dN\u0002\u00128,\tu\u0001w3h\u0006O\tG`/\u0016SoJ2iYL\u0012\u0016a7\u001d4";
      i[42] = "rsz60\u0007d1 uN^7foz?TV\u001a&]?tgqCc7d z{g+D+\u0016Vx'B\"\u0000pf\tJ_\u0003&epkR cW\u000f\\v\u0001&Atk+5@7*Wu\u001bf?,\u0005y5r=\u0012Ya#&C\u001eV$5@U\nvV#o~5\u0005}\u0001%W~d*\u0004-\u0007\"Cbtz<s\u0003au\u001dj,[j/qu3[eJ ju\u0006c7|9+B\u001b";
      i[43] = "\u0012~S55JLv\u0016cR\u001fPjR5l\u0001\u0015:07\f\u001f\u0012'8#;\u001c\u0018~03 \u00119\r\u0000d?\u0000\u001c\u00140\u0011\u0002A\u0000\u0005\u0011;8D,\u000bS\u0010n#?\u0003\u0001bb>\u0001\u001e\u0013,\n\u0016\u001c-\u0014\u0005#\u001f:zQm3\u0010\u001c\b5!\u001e\u00197\u0005V1 \u0014\u0004\u0004\u0010\u0002\u0013\u00193\u0002\u0003\u0013\r\u0007\u001b\u001a\u0013\\<\u0002\u001f;\u0000;m\u0015L&jf3\u001a\u0019|\u00183b\u0003\u0013F\u000f#c\u0013B$U= \u000b|";
      i[44] = "g89\"`6wv,\"\u001f5+%\u001ds \n}3'%}\nll\u001d\u0002!\tgQ2\u001bd4WO\u0007\u0005b>xu\u0005*P\u0012H9\u001c\u0019t0FG\u0012\"@ c2 \u000e\u007f\u0017=X\u00121d\u0019|O\t\u0015^9]B)-`\u0001Xt!\rN?Xe~6R-87\u0006'b\u0010`K\f4T4=I#K#9>b)0/)lq@q~0b32$/)h\t}&$m\u007ft!uz)\u0007";
      i[45] = "@\u0004NZ??L\u0014\u001cIV!\u0011\u0011\u0017V:\u0013ASN\u0001V~\u001d\r\u0012\u000b$+L\u0014\u00181";
      i[46] = "\u000bd\f\u0015\u001e.\u0000u\u0015\fzNA#\u001a1\u0000RKB\u001aB\u000b\u007f@B\u0001<\u0016t}u(NFZXb\u0002\u001c4A_S\"\u001d&ZVB\u000f\u000b=.l~\fB\u0004$Lu\u001e\u0015\u001e@Mh\b\b4x~^\u0015\u0013E \nD+:\u0002ta`\u001b\"KSuD/\u0001;\"Le\n1\u0005CLZ-8Dlm!\u0014sCr\u000e)@\u001aEr\u000efp\u001a\u001bsLuH\u001f\u001aoA\u0018";
      i[47] = "xnb=\bg/0d1lym \u001c\f7xz=\u0003)\u000f#<O\u0010\u0003Sr\u0019<d5VF\u001b<\u000e\f\u0001x-R\u0018 ,-~j\u0003m\u0007w(vc\u0014\u0016g<I\u0006\b6w>b4\"&|'K`\r\u0000 :C\u0012+/A\u007fE'\u0017&[>w\u001f\u00107e8R\u0015\u0019WV\u0001C\u0010.=r=B\u0005RV}!ie \u0003,8c_h\r|$6-=\\e.\f";
      i[48] = "w\u001ak032-W= \r:s\fl0S=s\u0016hLf;t\u001ah%d=+\u0012\u0005";
      i[49] = "h\u000b\u0015VWw<C\u001eZo,3\\MJo.6\\Y]W+7@T0";
      i[50] = "\u000eqUINJP~\u000b$JXLn\u0004^]sRu#YTQ5*\t\u001b\u0001\u0005\\,\t\u001bN5\f\u007fZ\u0015\u0000\\\n\u007fZZ0";
      i[51] = "2cx\r2%k<w\u001fU#\u007frj\u0010$)\u001e\u000e#7$\t/eF\t,\u0019hn~\r09c\u0002S\u0012<?j\u0014u\f\u00127\u0017\u0017#\u000fk\u0016\u001a4f=\u0014!>\u0015#+o\u0016c!E]1*=\u000fcU7x1!wW\t$)7#)\u0005+l!E?\u0011\u000b\u001e7j\u0014.x5\u0015 =e\u0019b\u0010(m?>? w\u0017.#<'\u0018\f'{5g\u007f\u0000m$<^q\f8;>ft\r$6S";
      i[52] = "SP\b\bF`_V\bE|f\u001d\u0013\f\u00126Ni|p Bj[\u0004YB#nlQm\u0003\u0001JT{m\u001fG\u007fwnW6\u0007jT~k\":dQt\u0004G\u0003yrBd\u0013\rg@QE)@9\u007f\\i'\u0006{wq\u000b&\ryM\u0002f\u0006>xx\u0000\t\u0014D?jQY\b\u0019YP\u0002D\u0013\u00013^UuyFbQZ\u000e\u000b\u00133HP4C\u001dcT\u0005F\u0016Lz^?]\u0018\u0011~\\\u0007X\u0019\rs1";
      i[53] = "@'&UER\u0014o-Y}\u0003\u0003pmZ\u0001\u0005\u0005\u001dtJ\u0007\u001f\u000f%w\n\u0012S\u007f";
      i[54] = "\u0018l\u0017\u0015-U\u001b,\u0002Y]\r\u0012n+\u0005-\u0011{(\u0000S`\u0015\u0006tS\r$m";
      i[55] = "=\u001b)8!x9\u0005,!Zd+\u0005+  x<\u00022-6[;\u0018<@e%k\u0005xp1m`\t@\u007f`.<[p+(%0c";
      i[56] = "\u0001_Dc\u001f\u0006\u0011\u0011Qc`\u0005MBOw\u0011\u000f,>\u0006P\u0011/\u001dUcn\u0019?Z^[j\u0005\u001fQ2vu\t\u0019X$Pk'\u0011%'\u0006h^0(\u0004CZ!\u0007\f%\u0006LZ0Q\u0011`:\u0004\f\u000f?F2\u0002^\u0003\u0011R0<\u0002\u001b\u0007\u0006N0\r^\u0011`X$-,\u0007Os\u001b^\u0007%\u0005ZP?P \r\n\\\tX\u0005TqP\u0019\n\u0016=fZ\u0002\u001a\b\r5\u001d\u0012\u0006n";
      i[57] = "cyMaY;oi\u001fr0%2l\u0014m\\\u0017b N;0$b{Hs\u000b&bk\u0006\n";
      i[58] = "\u0012A\rIG6\u0010A\u001d\u0007>h\u001b\u0000\u0006\u0012RZOD^H>c\u000e\u001f\u001b\u001fY2\u0019L\u0006u";
      i[59] = "b=J\u0007g%2}]\u0019\u001c*09P\u0000p\u0018bt\bV\u001c\u007f/}\f\u001dmr\"<Og";
      i[60] = "\u0018\u0011S\nfKLYX\u0006^\u001cI+[\u0000aJ\u0017B]\u0000a\u0005'\u0012\u000eSoKN\u0014\u000eS {\u001eG]]n\u0012\u0018G]\u0012^BK\u0014S\\7DK\u0014\u001claA\u0016MZ\\5\t\u001dAb";
      i[61] = "B\u0001diAmAAq%13L\bb\u0014\b9\u001eI.}\u000e9\u001e\u0006\u001e";
      i[62] = "DOy(qmH_+;\u0018s\u0015Z $tAF\u001fxr\u0018+\u0015\u001d};ewFC9C";
      i[63] = "`Md<\u0007Rk\\}%c<k@(+[\u0010\u0018PYg)S\u001dVj&\u0005_9ZR\u0014%\u000b \u007fX`\u0019%#M}\u001e\u0004<\u001a\t}c\u0000]0l#`^&!^d\u001a'\u000eeZu8:0:QG\u0018R\u0005\u001bZ_f\u0011\u001bjZS!1!\u001c]R92)\u0006c!=\u0007%\bLT(\u0019Z8\nJZ_Y'\u000f$%\u0002R7@\u0018`\u0002\u0002?\u000bj5S\u001b51";
      i[64] = "qh #\u001b\f>xxc*\r!kCvN\u001f!\u0017$s\u0015S|~\"s\u0015\u001cL";
      i[65] = "S\u001feDQe_\u0019e\tkc\u001d\\8m\"W\u000b\nb\\(|s44yQ9m1ii'WW?\u0010TSV\u0000!hH\u0019{C=5\u00055:q=i[!VX1\u0000L.g}\tb|Udu:\u0010Z\u0014E\u000eN\t\u000f7fs14\r*Fq\u000f:\u000f\u0015Mn2\u001e\u0004\u0006KP\u0016>mSj~\"\u001f5\u0007<S\u000b?\u0005T{C\u0017Y\u000f\nfTJ+Z[\u007f^pcT\u000bc\u000b\u00026\u0005\u0012i1";
      i[66] = "\u001a\u0003:\b)\u001d\u0014\u001d?\u0001KD\u0002\u000f \f7B\u0004b9\u001c1X\u000eZ:\\$\u0014~";
      i[67] = " \u0002A;V~\"\u0019\f;+}y\u0007W(Bq@\tW8F\u0017#\r\bxSj\u007f^V<+";
      i[68] = ",7\u0019B3\u001f(#L\u0001_\u001e$5A\u00143,py\u0018Je{-(A\u001e=C#6D\u0017_";
      i[69] = "v\u001bp$K_(\u00135r,\n4\u000f;0]\u0000Usr\u0017] d\u0018\u0017)U0#\u0013/-I\u0010(\u007f\u00022E\u0016!i$,k\u001e\\jr/\u0012?QI7\u001dm\buhr\u000b\u0016?(\\\u0014}H\u0003vr2uNQz\\&wp\rbJr\t|\u0002'\\\u0014\u001fh\"UJ;4WQ~hq\u001d\u001c0)myMI\u0010)Jw/\u0013\u000ejRIwM\u000f}\u0019;\"\u001c\u0016w# ,A\u0012u\u001b%-]\u001f\u0018";
      i[70] = "\u00007>Y;PT\u007f5U\u0003\u000eXwBVh\u0000?j3Ua\nU0\u007f\u0006<`VlbBnXSm~O\u0003";
      i[71] = "\u001d\u000e\b\u0015\"\u0011IF\u0003\u0019\u001aHNX9Jv\u001e\u0013\u0004PLv\u001e\\4\u0004\u001e!\u001cZIXM\u007fX\"";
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
      Object var4 = i[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(j[var2]);
            i[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field w(long var0) {
      int var2 = u(var0);
      Object var3 = i[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = v(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = k(var10, var8, var9);
            if (var11 != null) {
               i[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = l(var12[var13], var8, var9);
                  if (var11 != null) {
                     i[var2] = var11;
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
               var10 = v(138803026524331L);
            }
         }
      }
   }

   public static int u(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (j[var2] != null) {
         return var2;
      } else {
         Object var3 = i[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 14;
               case 2 -> 16;
               case 3 -> 45;
               case 4 -> 60;
               case 5 -> 53;
               case 6 -> 3;
               case 7 -> 58;
               case 8 -> 36;
               case 9 -> 27;
               case 10 -> 13;
               case 11 -> 55;
               case 12 -> 6;
               case 13 -> 4;
               case 14 -> 56;
               case 15 -> 26;
               case 16 -> 50;
               case 17 -> 29;
               case 18 -> 17;
               case 19 -> 54;
               case 20 -> 1;
               case 21 -> 40;
               case 22 -> 19;
               case 23 -> 47;
               case 24 -> 20;
               case 25 -> 48;
               case 26 -> 39;
               case 27 -> 51;
               case 28 -> 42;
               case 29 -> 8;
               case 30 -> 18;
               case 31 -> 44;
               case 32 -> 46;
               case 33 -> 38;
               case 34 -> 49;
               case 35 -> 34;
               case 36 -> 57;
               case 37 -> 43;
               case 38 -> 33;
               case 39 -> 15;
               case 40 -> 25;
               case 41 -> 23;
               case 42 -> 31;
               case 43 -> 0;
               case 44 -> 41;
               case 45 -> 2;
               case 46 -> 30;
               case 47 -> 37;
               case 48 -> 28;
               case 49 -> 10;
               case 50 -> 35;
               case 51 -> 32;
               case 52 -> 63;
               case 53 -> 21;
               case 54 -> 9;
               case 55 -> 61;
               case 56 -> 24;
               case 57 -> 62;
               case 58 -> 5;
               case 59 -> 11;
               case 60 -> 52;
               case 61 -> 59;
               case 62 -> 12;
               default -> 22;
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

            j[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Predicate m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(AnimalEntity var0) {
      try {
         if (var0 instanceof ParrotEntity) {
            return var0x -> f<"è">(
               f<"ê">(Items.field_8317, Items.field_46250, Items.field_46249, Items.field_8309, 4256543789254701L),
               f<"è">(var0x, 4159441622421329L),
               2854833442781772L
            );
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }

      f<"ê">(var0, 3540106473994486L);
      return var0::method_6481;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx var1
   ) {
      try {
         f<"è">(
            this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3,
            5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2::m$$YlppsdrZL4mbwSlX5p8FoOVKoGGCFnJr36wIQXaHX3ud5T31RvTo8TN7tcWpZGedHWh6YSygyMTE4d8LQIIMF5j8MTyVcd55S,
            4968082151018879L
         );
         f<"è">(
            this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3,
            (Predicate<5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2>)var0 -> {
               try {
                  if (f<"è">(
                        var0,
                        (
                              (
                                          (
                                                b(28449, 3341904758453075383L) >>> b(9524, 8727922639039903673L)
                                                   | b(10741, 6406610368779598709L) << b(15676, 7083996375120981939L)
                                             )
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 3
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(21936, 2754724993588152099L)
                                       )
                                    >>> b(19451, 5109079939427260767L)
                                 | (
                                          (
                                                b(10741, 6406610368779598709L) >>> b(5148, 8382119370983835276L)
                                                   | b(10741, 6406610368779598709L) << b(30183, 4275027980050425714L)
                                             )
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 3
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(13092, 2627980856106131880L)
                                       )
                                    << b(26624, 7798401381177555623L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(10973, 9160185677757134932L),
                        3319848648000439L
                     )
                     >= (
                        (
                              (
                                          (
                                                b(15143, 865588415258306998L) >>> b(5148, 8382119370983835276L)
                                                   | b(2963, 1921424850346154254L) << b(30183, 4275027980050425714L)
                                             )
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 3
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(13092, 2627980856106131880L)
                                       )
                                    >>> b(27757, 7180156815216312035L)
                                 | (
                                          (
                                                b(2963, 1921424850346154254L) >>> b(5148, 8382119370983835276L)
                                                   | b(2963, 1921424850346154254L) << b(30183, 4275027980050425714L)
                                             )
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                << 3
                                       )
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(13092, 2627980856106131880L)
                                       )
                                    << b(30688, 852202777707767144L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(17155, 3237066336662737323L)
                     )) {
                     return true;
                  }
               } catch (InvalidIdentifierException var1x) {
                  throw a(var1x);
               }

               return false;
            },
            2889661758162137L
         );
         if (!f<"è">(
            this.m$$l4uSus1u3FLnXkKhXik8OpllcVfF67IlYrl8biOUi0dswqsUXDC0uItyYAtvajODo2yj6XzjeNtbd5NkDABeoIN0yF4hzpWdH,
            f<"è">(
               (Float)f<"è">(this.m$$9OX2hL4xNYz9APfb0qPy0ZODuNsgwZCJt80CPpzZyFB8WUxcRc2vDeCU1RIsjDNmOLjDI1slVyvcSiRrMAzGvxgn6fYtrkm8z, 4532436625429229L),
               3402582753959185L
            ),
            TimeUnit.SECONDS,
            2983688930079700L
         )) {
            return;
         }
      } catch (InvalidIdentifierException var14) {
         throw a(var14);
      }

      int var2 = 0;
      Iterator var3 = f<"è">(
         f<"è">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 4792208391828097L),
         4706599344206027L
      );

      label82:
      while (f<"è">(var3, 3809966213579542L)) {
         Entity var4 = (Entity)f<"è">(var3, 4339228942069764L);
         if (var4 instanceof AnimalEntity var5) {
            Iterator var6 = f<"è">(this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3, 3770484579291802L);

            while (f<"è">(var6, 3809966213579542L)) {
               5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2 var7 = (5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2)f<"è">(
                  var6, 4339228942069764L
               );

               try {
                  if (var5
                     == f<"è">(
                        var7,
                        (
                                 b(11655, 6925531285298167552L) >>> b(16521, 677806160799257107L) & b(27127, 6724659930655488860L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(20906, 2040770108743598888L)
                              )
                              << b(25670, 8128456715184568026L)
                           | (
                                 b(11954, 2231952061528194102L) >>> b(28414, 4211221362678660201L) & b(20906, 2040770108743598888L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> b(17155, 3237066336662737323L)
                                       & b(20906, 2040770108743598888L)
                              )
                              << b(22268, 2967132345968444541L)
                           | (
                                 b(11954, 2231952061528194102L) >>> b(17155, 3237066336662737323L) & b(20906, 2040770108743598888L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          >>> b(22268, 2967132345968444541L)
                                       & b(20906, 2040770108743598888L)
                              )
                              << b(17155, 3237066336662737323L)
                           | b(11954, 2231952061528194102L) & b(20906, 2040770108743598888L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(25670, 8128456715184568026L)
                                 & b(20906, 2040770108743598888L),
                        2771583670044372L
                     )) {
                     continue label82;
                  }
               } catch (InvalidIdentifierException var12) {
                  throw a(var12);
               }
            }

            try {
               if (!f<"è">(
                     this,
                     var5,
                     (
                           b(7200, 2192287195850378890L) >>> (b(5148, 8382119370983835276L) & b(5148, 8382119370983835276L))
                              | b(19788, 4315796217401434067L)
                                 << b(410, 5298344100492153663L) - (b(5148, 8382119370983835276L) & b(5148, 8382119370983835276L))
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
                     3129535174240402L
                  )
                  || !(
                     f<"è">(
                           var5,
                           m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
                           2720286508053503L
                        )
                        <= f<"è">(
                           (Float)f<"è">(
                              this.m$$qU4D2h4vAGSgF12Ps7KIE19XDEoT4iWrjEswIAClsWqSXNWFNfHvT0r7UXhF99nZvgbcAOb2jzCwXmMfLN25I9p2PykH8H2Jt, 4532436625429229L
                           ),
                           3402582753959185L
                        )
                  )) {
                  continue;
               }
            } catch (InvalidIdentifierException var11) {
               throw a(var11);
            }

            int var15 = f<"ê">(
               f<"ê">(var5, 4001598063883884L),
               (
                     b(5646, 2031629182871176331L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & b(13092, 2627980856106131880L)
                  )
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >> b(22268, 2967132345968444541L)
                        & b(13092, 2627980856106131880L)
                  ),
               4638120896363168L
            );

            try {
               if (var15 == -1) {
                  return;
               }
            } catch (InvalidIdentifierException var13) {
               throw a(var13);
            }

            Vec3d var16 = f<"è">(f<"è">(var5, 4063847133163890L), 4134126372215557L);

            try {
               if (var16 == null) {
                  continue;
               }
            } catch (InvalidIdentifierException var10) {
               throw a(var10);
            }

            try {
               f<"ê">(
                  var15,
                  (
                        (
                                    (b(3793, 3615476717983145080L) >>> 5 | b(7614, 7069468649570471699L) << b(22713, 8258142835124652576L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << b(5148, 8382119370983835276L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(13092, 2627980856106131880L)
                                 )
                              >>> b(2404, 308341013753830394L)
                           | (
                                    (b(7614, 7069468649570471699L) >>> 5 | b(7614, 7069468649570471699L) << b(32243, 4873367098054438739L))
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          << b(5148, 8382119370983835276L)
                                 )
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & b(13092, 2627980856106131880L)
                                 )
                              << b(3859, 3644169934026317195L)
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(22268, 2967132345968444541L),
                  3687640263900046L
               );
               f<"ê">(var5, Hand.field_5808, 3607297295715853L);
               f<"è">(
                  this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3,
                  new 5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2(var5),
                  5033655653422401L
               );
               var2++;
               if (f<"è">(
                  (Boolean)f<"è">(this.m$$tgs9JxJjk16JeYXBMCJBIAAzfekfeoQhtMYtpVFcqK0WGuIuC47YXHpRPgoz3mMwJAUzsP9BzDIfkHSQCZebqGSFlFcQBAiYu, 4532436625429229L),
                  4742189768087080L
               )) {
                  f<"è">(
                     92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi,
                     f<"ê">(
                        var16,
                        (
                              ~(
                                    (
                                          (b(29509, 3624978241548411363L) & b(13092, 2627980856106131880L)) << b(22268, 2967132345968444541L)
                                             | b(22971, 7358350694235786025L) >>> b(22268, 2967132345968444541L) & b(13092, 2627980856106131880L)
                                       )
                                       - (
                                          ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(13092, 2627980856106131880L)
                                       )
                                 )
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> b(22268, 2967132345968444541L)
                                    & b(13092, 2627980856106131880L)
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & b(13092, 2627980856106131880L)
                           ),
                        3026434475703054L
                     ),
                     (
                           (
                                       (
                                             b(8728, 3089564348785340601L) >>> b(16659, 7340126133367362448L)
                                                | b(20763, 254256623536063376L) << b(5791, 9117890305255605273L)
                                          )
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(13092, 2627980856106131880L)
                                    )
                                 << b(5148, 8382119370983835276L)
                              | (
                                       (
                                             b(20763, 254256623536063376L) >>> b(30237, 8123567911730603142L)
                                                | b(20763, 254256623536063376L) << b(16117, 2008808981020879999L)
                                          )
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    )
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(13092, 2627980856106131880L)
                                    )
                                 >>> b(30183, 4275027980050425714L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           << b(17155, 3237066336662737323L),
                     4879380228302351L
                  );
               }
            } catch (InvalidIdentifierException var8) {
               throw a(var8);
            }

            try {
               if (var2
                  < f<"è">(
                     (Integer)f<"è">(
                        this.m$$fIWbVVdqs7AdqhlBY0VSGR8YkQN8TaGWgbAlTbzLhnsVNMW0aMA5HQekBXTxqaT7DLhWCmBRVEGs95Nhl5sMZt194Ki9otlz1, 4532436625429229L
                     ),
                     2586778744057295L
                  )) {
                  continue;
               }
               break;
            } catch (InvalidIdentifierException var9) {
               throw a(var9);
            }
         }
      }

      f<"è">(
         this.m$$l4uSus1u3FLnXkKhXik8OpllcVfF67IlYrl8biOUi0dswqsUXDC0uItyYAtvajODo2yj6XzjeNtbd5NkDABeoIN0yF4hzpWdH,
         (
               ~(
                     (
                           (b(7701, 4055765026056998017L) & b(13092, 2627980856106131880L)) << b(22268, 2967132345968444541L)
                              | b(14444, 6362877451309951694L) >>> b(22268, 2967132345968444541L) & b(13092, 2627980856106131880L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(13092, 2627980856106131880L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(22268, 2967132345968444541L)
                     & b(13092, 2627980856106131880L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & b(13092, 2627980856106131880L)
            ),
         2624951495591578L
      );
   }

   public boolean m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(AnimalEntity param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 4363917876682572
      // 004: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifeq 012
      // 00c: bipush 0
      // 00d: ireturn
      // 00e: invokestatic me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 011: athrow
      // 012: aload 1
      // 013: dup
      // 014: ldc2_w 3540106473994486
      // 017: invokedynamic ê (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: pop
      // 01d: astore 3
      // 01e: bipush 0
      // 01f: istore 4
      // 021: aload 3
      // 022: iload 4
      // 024: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/entity/passive/WolfEntity, net/minecraft/entity/passive/CatEntity, net/minecraft/entity/passive/ParrotEntity, net/minecraft/entity/passive/DonkeyEntity, net/minecraft/entity/passive/HorseEntity ]
      // 029: tableswitch 195 0 4 35 67 99 131 163
      // 04c: aload 3
      // 04d: checkcast net/minecraft/entity/passive/WolfEntity
      // 050: astore 5
      // 052: aload 0
      // 053: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$fsB6rrfcVa2gC3k9U58vW0jNaZvCmS6YHnqWp9ryjPnLGAzBFhb4cKtWpwhfpKwn2HNzvs4Pv9VXry83qTGp54Py1dzrFtuYy Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 056: ldc2_w 4532436625429229
      // 059: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: checkcast java/lang/Boolean
      // 061: ldc2_w 4742189768087080
      // 064: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: goto 122
      // 06c: aload 3
      // 06d: checkcast net/minecraft/entity/passive/CatEntity
      // 070: astore 6
      // 072: aload 0
      // 073: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$UfWnS54xFlQs1MSqADtGni1fdQrs4BkD2J0rN43ztpTceEwWFCT4k3XqD4WPgI7SIXL7bjuQRHJxE2RsKd7vp5ah71ehRAsGW Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 076: ldc2_w 4532436625429229
      // 079: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: checkcast java/lang/Boolean
      // 081: ldc2_w 4742189768087080
      // 084: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: goto 122
      // 08c: aload 3
      // 08d: checkcast net/minecraft/entity/passive/ParrotEntity
      // 090: astore 7
      // 092: aload 0
      // 093: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$Vn4ZDsUsltt2PNBFdzXaZ5RSKA0nai4Yb2UskfkQYVHbWMcUQLCqXxLBmH3DiSqpSupXPfsNSMlaAK9jkGWbCpYUecHCr6Jez Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 096: ldc2_w 4532436625429229
      // 099: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: checkcast java/lang/Boolean
      // 0a1: ldc2_w 4742189768087080
      // 0a4: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: goto 122
      // 0ac: aload 3
      // 0ad: checkcast net/minecraft/entity/passive/DonkeyEntity
      // 0b0: astore 8
      // 0b2: aload 0
      // 0b3: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$J3U8cV0Qx8oedXgCkovvqjvQVpsox2p2OWsl95WGLyIR7aqEY6wietwy9ZbKU0Bj5OXZvtMP4QSP6GVZeGCFO1u7N39P2FflY Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0b6: ldc2_w 4532436625429229
      // 0b9: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: checkcast java/lang/Boolean
      // 0c1: ldc2_w 4742189768087080
      // 0c4: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: goto 122
      // 0cc: aload 3
      // 0cd: checkcast net/minecraft/entity/passive/HorseEntity
      // 0d0: astore 9
      // 0d2: aload 0
      // 0d3: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$Ry3Jad68JFXg93oA48MCRRAIWSj6bMTZA1ZhW2Wgm93jwvQXvwQ1rCXaX2CZMVYPEZxu1v0wYUIItFqFzGFyDGJyOBKr3KSLI Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0d6: ldc2_w 4532436625429229
      // 0d9: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast java/lang/Boolean
      // 0e1: ldc2_w 4742189768087080
      // 0e4: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: goto 122
      // 0ec: aload 1
      // 0ed: ldc2_w 3189549366264692
      // 0f0: invokedynamic è (Ljava/lang/Object;J)I bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifeq 121
      // 0f8: aload 0
      // 0f9: getfield me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.m$$6P97Aoo3l4wLdso3YoQwXpGMarzTYp0Jg25YXlnWcQsLyFgY1r2UBZFcfGqL8a7lXM2uU1AfZ090fdIWStNcRYHe0qVa7iSJe Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0fc: ldc2_w 4532436625429229
      // 0ff: invokedynamic è (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: checkcast java/lang/Boolean
      // 107: ldc2_w 4742189768087080
      // 10a: invokedynamic è (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifeq 121
      // 112: goto 119
      // 115: invokestatic me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 118: athrow
      // 119: bipush 1
      // 11a: goto 122
      // 11d: invokestatic me/mioclient/m$$d1ZcMbOmyOPoTG1DKXyjGX3najjvZU9E5ZjP9menZV63VjKMtcA6dzwKr0HFfyMndDcALPEsRO5rAC1s8VXOzvU2M4rJtpZyl.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 120: athrow
      // 121: bipush 0
      // 122: ireturn
   }

   public static String m$$3alpMAejgJ3SMfqjSEG6D9q0uX8kPXlTyEG7bFp7IE04gg0YpcvK7qmtUbq8f7kaJdiwVCTQ3XLn1g2Nh2TucI00oMkAoqYbj(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-126, 22, 34, 85, 48, -67, 13, 102, 85, -43, -39, -91, -93};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void onEnable() {
      f<"è">(this.m$$Y4JADfp5D9fcNgZi8s6nWD4UPt8OrNbdi4mNtjdkUuP4EO0hozhfQzQ8gJqWxwZtMZv3Z6veQPhsUJekA2iX0JB1o1fJVqzu3, 3448681501723777L);
   }
}
