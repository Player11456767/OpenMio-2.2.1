package me.mioclient;

import com.mojang.authlib.GameProfile;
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
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;

public class m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8
   extends m$$ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static final Lock m$$5a10Pyz0UH2GGLRX6Wnp458NcpxcI5lJcauY9Fg9B4jfN3lSbyEUPgORcUzz3O02Or3MZuca18hKA0tXc2kZbIRBwdkuCDqyI;
   public final m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$EbvZPobuZ009SanpSI4SbvS9J9BPPgzyinZl6sZXyJGjt7q6GWgi18LaCoDmaN6To4UzpJvkzjRfEj7IpUn3TJUHBA3SZgSO4;
   public final Map m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Long[] h;
   public static final Object[] i = new Object[80];
   public static final String[] j = new String[80];

   public m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8() {
      super(
         c(-7563, 9720),
         c(-7564, -22012),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$ZaD3M0jv7OKLL5o46rdCtPy8hIHUWkQwHiymBJrAs8Rx7AkYyizdJsbYM7bheQ2XDJQqqsI7QTERMWze3ESAiWCzZZRMyzfVV
      );
      f<"Ç">(this, 3370275645592495L);
      this.m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf = new ConcurrentHashMap();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var17 = new String[3];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$ykpUNc2bwm1GtvjJVXKvckiKl4Pa0AiarGilAehmEWIy6ZaqzRidezktpv3vYIJcYcIeLT4jLSEKMmZA7h9ISnPJCwdvzH12E<"0mKXcUBaYEZQt6xFxFpv",1416794761>())
         .length();
      char var13 = ' ';
      int var12 = -1;

      while (true) {
         char[] var10002;
         label50: {
            char[] var10003 = var14.substring(++var12, var12 + var13).toCharArray();
            int var10004 = var10003.length;
            int var18 = 0;
            byte var29 = 84;
            var10002 = var10003;
            int var20 = var10004;
            byte var33;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var33 = 84;
               var10006 = var18;
            } else {
               var29 = 84;
               var20 = var10004;
               if (var10004 <= var18) {
                  break label50;
               }

               var10005 = var10003;
               var33 = 84;
               var10006 = var18;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var33 ^ switch (var18 % 7) {
                  case 0 -> 116;
                  case 1 -> 39;
                  case 2 -> 5;
                  case 3 -> 15;
                  case 4 -> 58;
                  case 5 -> 40;
                  default -> 111;
               });
               var18++;
               if (var29 == 0) {
                  var10006 = var29;
                  var10005 = var10002;
                  var33 = var29;
               } else {
                  if (var20 <= var18) {
                     break;
                  }

                  var10005 = var10002;
                  var33 = var29;
                  var10006 = var18;
               }
            }
         }

         String var31 = new String(var10002).intern();
         int var22 = -1;
         var17[var15++] = var31;
         if ((var12 += var13) >= var16) {
            e = var17;
            f = new String[3];
            long var10 = 8977136312049512050L;
            long var28 = -8489007016796900707L ^ var10;
            var22 = (byte)-1;
            long var8 = var28;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var8;
            long var0 = 2459806492984382239L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4;
            int var5 = (var4 = (String).m$$ykpUNc2bwm1GtvjJVXKvckiKl4Pa0AiarGilAehmEWIy6ZaqzRidezktpv3vYIJcYcIeLT4jLSEKMmZA7h9ISnPJCwdvzH12E<"VNCnD3aMSjZvVyqtpaou",392466935>())
               .length();
            byte var2 = 0;

            do {
               var22 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var22, var2)
                  .getBytes(
                     (String).m$$ykpUNc2bwm1GtvjJVXKvckiKl4Pa0AiarGilAehmEWIy6ZaqzRidezktpv3vYIJcYcIeLT4jLSEKMmZA7h9ISnPJCwdvzH12E<"996H8MuCs6BLQPkmIkRb",1405419603>()
                  );
               var22 = var3++;
               long var37 = (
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
               byte var32 = -1;
               var6[var22] = var37;
            } while (var2 < var5);

            g = var6;
            h = new Long[2];
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"Ç">(
               b(26628, 7538493134245705697L), 5030898422289547L
            );
            m$$5a10Pyz0UH2GGLRX6Wnp458NcpxcI5lJcauY9Fg9B4jfN3lSbyEUPgORcUzz3O02Or3MZuca18hKA0tXc2kZbIRBwdkuCDqyI = new ReentrantLock();
            return;
         }

         var13 = var14.charAt(var12);
      }
   }

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24548) & 32767;
      if (h[var3] == null) {
         h[var3] = g[var3] ^ var1;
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
               var21 = v(269934879630116L);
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
               var21 = v(269934879630116L);
            }
         }
      }
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -7564) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 122;
            case 1 -> 20;
            case 2 -> 179;
            case 3 -> 199;
            case 4 -> 240;
            case 5 -> 198;
            case 6 -> 91;
            case 7 -> 99;
            case 8 -> 97;
            case 9 -> 1;
            case 10 -> 30;
            case 11 -> 106;
            case 12 -> 231;
            case 13 -> 190;
            case 14 -> 16;
            case 15 -> 159;
            case 16 -> 114;
            case 17 -> 201;
            case 18 -> 149;
            case 19 -> 167;
            case 20 -> 14;
            case 21 -> 50;
            case 22 -> 86;
            case 23 -> 54;
            case 24 -> 236;
            case 25 -> 151;
            case 26 -> 69;
            case 27 -> 31;
            case 28 -> 29;
            case 29 -> 170;
            case 30 -> 144;
            case 31 -> 138;
            case 32 -> 82;
            case 33 -> 19;
            case 34 -> 85;
            case 35 -> 113;
            case 36 -> 195;
            case 37 -> 209;
            case 38 -> 109;
            case 39 -> 18;
            case 40 -> 110;
            case 41 -> 239;
            case 42 -> 105;
            case 43 -> 44;
            case 44 -> 43;
            case 45 -> 140;
            case 46 -> 251;
            case 47 -> 229;
            case 48 -> 150;
            case 49 -> 63;
            case 50 -> 17;
            case 51 -> 135;
            case 52 -> 120;
            case 53 -> 249;
            case 54 -> 211;
            case 55 -> 224;
            case 56 -> 100;
            case 57 -> 176;
            case 58 -> 235;
            case 59 -> 72;
            case 60 -> 93;
            case 61 -> 8;
            case 62 -> 177;
            case 63 -> 37;
            case 64 -> 74;
            case 65 -> 234;
            case 66 -> 216;
            case 67 -> 96;
            case 68 -> 67;
            case 69 -> 80;
            case 70 -> 160;
            case 71 -> 77;
            case 72 -> 208;
            case 73 -> 70;
            case 74 -> 127;
            case 75 -> 178;
            case 76 -> 215;
            case 77 -> 134;
            case 78 -> 222;
            case 79 -> 25;
            case 80 -> 28;
            case 81 -> 202;
            case 82 -> 157;
            case 83 -> 217;
            case 84 -> 185;
            case 85 -> 233;
            case 86 -> 65;
            case 87 -> 171;
            case 88 -> 21;
            case 89 -> 245;
            case 90 -> 4;
            case 91 -> 92;
            case 92 -> 57;
            case 93 -> 204;
            case 94 -> 183;
            case 95 -> 47;
            case 96 -> 112;
            case 97 -> 3;
            case 98 -> 40;
            case 99 -> 103;
            case 100 -> 141;
            case 101 -> 154;
            case 102 -> 238;
            case 103 -> 56;
            case 104 -> 200;
            case 105 -> 61;
            case 106 -> 12;
            case 107 -> 89;
            case 108 -> 59;
            case 109 -> 88;
            case 110 -> 255;
            case 111 -> 219;
            case 112 -> 142;
            case 113 -> 133;
            case 114 -> 10;
            case 115 -> 108;
            case 116 -> 213;
            case 117 -> 26;
            case 118 -> 64;
            case 119 -> 182;
            case 120 -> 36;
            case 121 -> 152;
            case 122 -> 181;
            case 123 -> 250;
            case 124 -> 9;
            case 125 -> 228;
            case 126 -> 193;
            case 127 -> 13;
            case 128 -> 32;
            case 129 -> 55;
            case 130 -> 203;
            case 131 -> 121;
            case 132 -> 130;
            case 133 -> 220;
            case 134 -> 148;
            case 135 -> 68;
            case 136 -> 42;
            case 137 -> 66;
            case 138 -> 137;
            case 139 -> 15;
            case 140 -> 49;
            case 141 -> 158;
            case 142 -> 212;
            case 143 -> 53;
            case 144 -> 143;
            case 145 -> 51;
            case 146 -> 146;
            case 147 -> 184;
            case 148 -> 230;
            case 149 -> 118;
            case 150 -> 6;
            case 151 -> 194;
            case 152 -> 196;
            case 153 -> 45;
            case 154 -> 221;
            case 155 -> 242;
            case 156 -> 73;
            case 157 -> 115;
            case 158 -> 175;
            case 159 -> 107;
            case 160 -> 87;
            case 161 -> 248;
            case 162 -> 243;
            case 163 -> 254;
            case 164 -> 111;
            case 165 -> 76;
            case 166 -> 156;
            case 167 -> 79;
            case 168 -> 218;
            case 169 -> 192;
            case 170 -> 172;
            case 171 -> 124;
            case 172 -> 7;
            case 173 -> 164;
            case 174 -> 34;
            case 175 -> 90;
            case 176 -> 223;
            case 177 -> 252;
            case 178 -> 2;
            case 179 -> 125;
            case 180 -> 131;
            case 181 -> 24;
            case 182 -> 101;
            case 183 -> 226;
            case 184 -> 232;
            case 185 -> 94;
            case 186 -> 102;
            case 187 -> 227;
            case 188 -> 128;
            case 189 -> 189;
            case 190 -> 95;
            case 191 -> 206;
            case 192 -> 225;
            case 193 -> 123;
            case 194 -> 169;
            case 195 -> 165;
            case 196 -> 84;
            case 197 -> 60;
            case 198 -> 23;
            case 199 -> 22;
            case 200 -> 139;
            case 201 -> 83;
            case 202 -> 132;
            case 203 -> 210;
            case 204 -> 33;
            case 205 -> 78;
            case 206 -> 153;
            case 207 -> 46;
            case 208 -> 117;
            case 209 -> 116;
            case 210 -> 119;
            case 211 -> 41;
            case 212 -> 186;
            case 213 -> 75;
            case 214 -> 187;
            case 215 -> 104;
            case 216 -> 180;
            case 217 -> 62;
            case 218 -> 173;
            case 219 -> 246;
            case 220 -> 11;
            case 221 -> 205;
            case 222 -> 166;
            case 223 -> 0;
            case 224 -> 191;
            case 225 -> 5;
            case 226 -> 38;
            case 227 -> 247;
            case 228 -> 126;
            case 229 -> 27;
            case 230 -> 39;
            case 231 -> 207;
            case 232 -> 145;
            case 233 -> 48;
            case 234 -> 136;
            case 235 -> 188;
            case 236 -> 197;
            case 237 -> 241;
            case 238 -> 244;
            case 239 -> 253;
            case 240 -> 71;
            case 241 -> 237;
            case 242 -> 98;
            case 243 -> 162;
            case 244 -> 163;
            case 245 -> 52;
            case 246 -> 35;
            case 247 -> 214;
            case 248 -> 58;
            case 249 -> 161;
            case 250 -> 81;
            case 251 -> 174;
            case 252 -> 155;
            case 253 -> 129;
            case 254 -> 147;
            default -> 168;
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
         if (var6 != 'X' && var6 != 'O' && var6 != 'f' && var6 != 'D') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'A') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 199) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'X') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'O') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'f') {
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

   public static void f() {
      i[0] = "%rm\u0003\u0010^;zwLw_*az\u0016QY";
      i[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      i[2] = "k\\\u007f\\\u000b\u0014uTe\u0013h\u0000q";
      i[3] = "\u001d9][#\u0007\u00166L\u0014B\t\u001d=HN";
      i[4] = "S1(n+bM92!cbW3*fjy\u0017\u00127LjyJ%3jw";
      i[5] = void.class;
      j[5] = "java/lang/Void";
      i[6] = "q t8;oo(nwYsh5";
      i[7] = "]Zi\\NcSS.TIx\u001eRc\u0015njv^$hWNTN\bb\u0013hZR#UVy^i$~LbEL\u001fVfB}O*P\u001f9\u0002mvFStCV2CvO`\u0006\u0010{bJ{[)wq\u007fjm\u007f\u007f]o]l!fwihT\u0005{\u0013Beh*G\u0014=B\u0007*dp5So\u0014}\u001f";
      i[8] = "0VeUS\u0010.^\u007f\u001a\u001b\u00104Tg]\u0012\u000btuzd\u000f\u0000>^pU\t\u0000";
      i[9] = "=d6gN_=d!;BP'/!%BE ^tz\u001b";
      i[10] = "TF\u001e<cyJN\u0004s+yPD\u001c4\"b\u0010d\u00073>ySB\u001a";
      i[11] = "s\u001b,1)<x\u0014=~K?w\u001d";
      i[12] = long.class;
      j[12] = "java/lang/Long";
      i[13] = "\u001f\",\u0006\u0014|\u0014-=Iii\u00067?\n";
      i[14] = "!'i+\u001a8/..#\u001d#b/cb\u0010%}!\u00121\u001f\u000f\u001e5+/\u0019g\n\u0006\u0017\u0004\u0004\u00139/\t\u001c\u0007\u0006)w#\u001c&\u000e\u00015\u00142\t\r \u001b\t\u0004\u0006n(\u0010\r\u0003\"%8\u001b\u0012tA:9q,(\u001e\u0010$*\u0014\u0007\u001c5\r\u0011+\u0014E4'4-)\t\u0000>8\u007f*\u00072-\u001b.0*\u00014\u001b\u00124\n";
      i[15] = "\u0018\u00077+PG\u0006\u000f-d\u001d]\u001c\u000548\fW\u001c\u0012o&\u0011Q\u0019\u0015o\u0006\u0011Q\u0019";
      i[16] = "n\u001c2)\u0019\\e\u0013#feEj\u0013%*[U";
      i[17] = "\u0002>H@\u0010 \u0002>_\u001c\u001c/\u0018u_\u0002\u001c:\u001f\u0004\u000f_M";
      i[18] = "d/\u000b\u0012\u001fYd/\u001cN\u0013V~d\u001cP\u0013Cy\u0015I\u000fF";
      i[19] = "\u00060But\u0002\u00060U)x\r\u001c{U7x\u0018\u001b\n\u0004l)XL6Z:j\u00187g\u0001k,";
      i[20] = "U\u001ast\u0011P\\\u0014p=R^C\u0001v6\u0015]\u00182\u007f7\u0019oD\u001ax3\u0010Z";
      i[21] = "p'Fg\u000bH~.\u0001o\fS3/L.\bs{;89 j\\\u0012\u000bf0N_\u0015\u0012\u007f2M[\u0014$[U\u0013w8.d,_s7\u000er6pwv\u000fG(VGz\\B0qK\f1\\*st\u000b\u0012D\u0010A,*'k\u0011R~+\u001f}/\u0010Z\u0014_O.Fv3Z`-bh&*l;lq\u0003'd$";
      i[22] = "g\u0013\u0019\u0006\u001f\u007fg\u0013\u000eZ\u0013p}X\u000eD\u0013ez)_\u001dK ";
      i[23] = "\r^\u0017~\u007f%\u0006Q\u00061\u0002=\u0015V\u000fx";
      i[24] = "\u0003{:Pi'\u0003{-\fe(\u00190-\u0012e=\u001eAyF6v";
      i[25] = ".PxL \u0000%_i\u0003Z\u00046^yLl\u0000!";
      i[26] = "&DIuvs&D^)z|<\u000f^7zi;~\u000fl+)";
      i[27] = "\u001c*'\u001cWa\u0002\"=S,A?\u000f";
      i[28] = "?&N\nuR?&YVy]%mYHyH\"\u001c\f\u0010(";
      i[29] = "\u0012}sJZ\u000b\u001ct4B]\u0010Quy\u0003R5*j3oT5KHhJf\n\u0017p\u0004@D\u0016:j\u0018}z\u00127!\u0019kZ3OJ/rZW\tSk]U2LR\r\u0015q\u0001KKm}{\"\u0010OnbX(*Q9@r%-m-\u0011d\f\u0016V,Ta+\u001e*?S^0\u001a %V\u0007\u0015\u0017,,o^";
      i[30] = "\"\bT7fM\"\bCkjB8CCujW?2\u0017-9";
      i[31] = "XS\u000e#/OVZI+(T\u001b[\u0004j7dbun9%pz~s\u0000\bYs^Z\u000b\u0003\u0016\u0007xh~\u0005tY@d{7h}LX\u0014\nbtoi:wFZ\u0004v9\u0017\u0010P\u0005\u0016y\u0004Mt\u0001\u0019\u001e+cXL\u0013\u00052Xq\u0006e?+iT^D\u001c7t\u0002\u0003c\u0016\u0003KPyf!\u0015crW\u0015\fv";
      i[32] = "\u000e$Bm\u0019n\u0005+S\"tj\u00057giFw\u0001+Wi";
      i[33] = int.class;
      j[33] = "java/lang/Integer";
      i[34] = "RJk.T)\\C,&S2\u0011Bag\u000b>|au%G\u000f\rip6S%eW\u0017\u000bEu~D\u000f*^<onsr^q\u0006j}\u0000su|\u0018}(_\bOC/&r\rs\u001631Osl{1,q4\\Gv'W-yk,\u0000\u000e#w]\u0000\u0016y-r\u0017+;i(\f|\u000f\u0005\u000e\u0016gB'\u0019H";
      i[35] = "\"\u000f&*\u0010\u000eW/-%\u0001A6!&.\u0005\u001bB";
      i[36] = "}E\u000f\u0013V\u0013sLH\u001bQ\b>M\u0005Zv\u0005\u007frG\u001fZ;#YN\bI\u001fXoY5\b>!Px\u0013P\u000ehGm\r\u000b\u0006iP\u00146W>jKI\u001f\t\u0016#C\u0011\u001cz\u001ebn[&FO'Iw\t^MgQ\u00117GDrAk\u0010^MHCC'u7 G\u0011\u001f\n\u0006WUb1\rKVOX\u001dH";
      i[37] = "\u001bTN>G\u000b\u0015]\t6@\u0010X\\Dwt\u000b\u0003X5\u0015E\u001cGI\u00185^&5G5\u0004fP9U81\u001d\u0015\f\u0000V<I\u0000\"|$7CWB[27b+\u001eC\u0002\u0007}\u001c,k\u00146O &DQ\u001bVR@k5&T\u00012@+\u0011i\u001e\u0014e0+gV8p\u0003!C\u001e@x-\u0015\u007f\u0013'E\u0001\u0014c";
      i[38] = "(!sR\u000bh(!d\u000e\u0007g2jd\u0010\u0007r5\u001b0HP8";
      i[39] = "W1OB\u000b\u0012Y8\bJ\f\t\u00149E\u000b\u000f\u001aPc\r`%\u0017X:1D\u00058w5\u0003n\u0007\u0011r 0g\n\u0011t\u0007*BV\u000fxc\u0004_2\u0012]>'I\u000f\u0015Y\u00102^W9U<Wy1D\u0002\u0010\u000f|Z\u0017M\u0000\u0014\u0018\u0004L\u0003e%@+IOb\u0013K\n\u000eI,\u0010W6\u001bO\u0016/^:\u0004s7\biW";
      i[40] = "XO-/.\u0016XO:s\"\u0019B\u0004:m\"\fEuk4uN";
      i[41] = "3\fUq{\t=\u0005\u0012y|\u0012p\u0004_8[\u001f1;\u001d}w!m\u0010\u0014jd\u0005\u0016&\u0003W%$o\u0019\"q}\u0014&\u000e7o&\u001c'\u0019NTz$$\u0002\u0013}$\fm\nK~W\u0004,'\u0001DkUi\u0000-ksW)\u0018KUj^<\b1rsW\u0006\n\u0019EX-n\u000eK}'\u001c\u0019\u001c8S Q\u0018\u0006\u0002\u007feB3M_fg\u001f9,#/@\u001f\u0019\u001dHJ~\u0017\tZCrz\u000b)Q/_e\u0007/X9y{)'%:/xP\u0006(\u0019jJ/1\f8/\\T\u0006Q\fI*\n:\u000f\"o\"\fh\u0003\f{ 24\u001b\u001a/^>;^\fIH*\u001b,\u001afc\u0015h\u00078,J^\tP=$";
      i[42] = "p\b\u001e>\t\"{\u0007\u000fqe!u\u0005\r>I";
      i[43] = "I.f6%\u0007I.qj)\bSeqt)\u001dT\u0014'*}^";
      i[44] = "\u0012\u0013(+\u0003\u001c@Ow1=\tF\u0016-(Ps\u0011\u0015-3Q\u001fW\u0012!5=IM\u0014/:Q\u000fJ\u0018)V";
      i[45] = "\"n;rv\t#ge\"I\u0003%i4,%1q(jqI\r9g&/-_qm,K";
      i[46] = "!Q(BKJ{\u0015u\u0001q\\v\r&-\u0018\\l\u0006IC\u0010W(\u000et\u0017\u000bZmk";
      i[47] = "\u0012}WTI4\u001c=\u001e]qY\u0001z\u0005&\u000bE\u000b\u001b\u0005U\u0000h\u0000\u001b\u001e+\u001dc=,7YMM\u0018;\u001d\u000b?V\u001f\n=\n-M\u0016\u001b\u0010\u001c69,'\u0013U\u000f3\f,\u0001\u0002\u0015W\r1\u0017\u001f?o>\u0007\n\u0004N7J\u001d4-\tc!9\u00045@D5\u001d0\u001605\f<\u0015&\u000eT\f\u00032/O{-x\u000bdKo\u0016$\u0003\b\rh\u001a\"oXIr\b(\u000b\tHm\u001aA";
      i[48] = "C\\\u001adDfKZ\u0013w{nOC\u0015h\u0017\\\u001e\u0001N4C\u000b\u001eF\fvB0YF\n\u007f{";
      i[49] = ")r_FvEnrYOO\u001fif\\V3\u0019o\u000b\u001f]0\fz5OZ=~";
      i[50] = "xCwI\tAdDl\u0004v\u001boD~\u001f\u001a)>\u0003\"GN~lJg\u001a\rBkTg\u0017v\u0003mDx\u001d\u001d\u0018i\\fx";
      i[51] = "jU$f.|0\u0011y%\u0014p3\u000b8:S`Z_$8-kg\u000b?5h\u000ejU$f.|0\u0011y%\u0014";
      i[52] = "oL\u0016\u0019s\rr\rZ\u0001\u000fW&YfX4\u000eJ0G1mk5Hn\u0011ev;,\u0014\u0005s`n\u001e\u0018R1Y22g\"3qU;lZ6_oIf\u0000U\fg\u000e\u0012\u0004bBEJM'A|`Hv\u0004mW:6H>eXU\u0014k\u001c6[r\u000bq\u0001TyH$k-^RR(K'_X4DZca@s\u0017S_f^s\u001a(";
      i[53] = "$?\u00130B\r9~_(>Wm*s\u0013gi\u001e7b nV%dt\u0015tu\u0001va\u0007}k%|\u0010p\u007fX!zS4|\r+w\u0011vBJ!y\u0015\u001aG_*Ba\u0004g\n\u0006Gm\bCJ<{G5b\u000f{XSwpt1eo2R\\z<\u00177R\nxgP\bz_\u00116\u001d;n\t\u000fA]JY\n\">D#Q\b$`-";
      i[54] = "QW\u001f,8@\u0001P\u0012^7\u0017\u0013s\r.+~Q\b\u000e&(\u0001\u000fU[`W";
      i[55] = "Ai+\u001bB\u001eFw+\u00169LHa7\u0010E^BwR\u001e^XUe6\u0002W\u001e\u0015\u001b<\u000b@@T';\u0015@M/";
      i[56] = "OQ'z~7\u001d\rx`@6\u0011K\bn+8v\n/i?#\u0006Hx=#XJ\t>~)<\u001b\b!l@";
      i[57] = "<I\u0007d1\u001e%\r\u00057H\u0014yX\br9\u001e\u0018$AU9>)O$k1.nD\u001co-\u000ee(1p!\bl>\u0017n\u000f\u0000\u0011=Amv!\u001c\u001e\u0004_\t\u00168?AIr!e\u000b'?,\u001d;%\u00017*O7\u000b\u00155\u0014\u0013/\u001dAK\u0018\u001cj\u000b']\f<\u0018\u001d\bv3O3?B_x.d:J\u000f!\r)\u0019\u001easO%Mze)\u0003>\u0011\nc2\u0012itF73\b<\u0010\u00176,\u001aU";
      i[58] = "&\u001d?D\fB.\u0013z[<G-\u0011?j\u0005\u0015rKGP\u0001E&\r>[\u0001Vvt";
      i[59] = "9D|rSP=@)4/\u000e(Se6^\u0004I/,\u0011^$xDI/V4?Oq+J\u00144#\\4F\u0012=5z*h\u001a@6,)\u0011;M\u0015i\u001bn\fi4,\r\u0015;4\u0000J{K\u0007j.lsMUf\u0000xqs\t~\u0016,\u000f\u007f\u0006;\u0000J\u0019k&I\u0016e2TUb4/\u001b\u001f451'K\u0011PaA{sD\u0011o\u0006\u0017w\u0017\u0010}\u0016s&\u0016\u000fo\u007f";
      i[60] = "\u0001&q\u0019<SYyo\u0016CCM<eD%Tl'zD\u0006IT\"~RC\u0018Q)&L~LJ$c)";
      i[61] = "6 s\u0012\u0011i`=j\u0000qfw~DX5@262\u0012.a\u0002\u001fh_(N;\u00034[\u001a3\u001a\u0000U\u000fAI\u001a\b},\u0018A1\br\u001e\rq\u0018\u0014J\u0012 :\t>|\u0012\u0013y<,<\u000b\u0015Ej\u0003@0Ka\u0017\n]!\u0003?\u001b9Q;\f:\u0016;32\u000fD\u0019=I\u001c\u0010a1\u001cl!A_8\u001c=`\u001fg+-q\u0010\u001f9*,\r";
      i[62] = "VmZ-Pu\naO,1tXcE!]F\b!\u0019v1(\bq]9NvU$\u001bF\r)NfL\"\\(Qt%";
      i[63] = "+6\u001f'\u0004R{1\u0012U\r\u0001b(`o\r\u000bw8\f)\n\u0007qT";
      i[64] = "{V\u001c\n\u0011apV\u000fZhw{\u00173\u000f\ru\u0016\u0005\u0007\u001f\nc*\u0002\u0019\u001f\u0007\u0018";
      i[65] = "P`6BQ[Pd:A8^\u0004w%UITe\u000blrItT`\tLAd\u0013k1H]D\u0018\u0007\u001cWQB\u0011\u0011:I\u007fJl\u0012lJ\u0006ka1)xy\\E\u0010ln\u0002k\u0018$\n\u0018\\WF\n,\u0010Z\u0005J$8\u0012dYR2llhV\u0017$\nz|ve2%QC\u0005N\u0010ox\bd\u0019\u0015g(@B\u0014$*HYDZ2WQURD+%WQWE[";
      i[66] = "Ja\u001e'\u0001\u001e\u0015lApa\u0003\u0019~\u001bz\r1M2G _fH{\u0002dX]\u000f{\u0004ma";
      i[67] = "@\u007f\u001a0\u000bCH~NhnZHj\u0007\u0005W\b\u00172\u007fn\u0017HV6D)\u0017N_\u000f";
      i[68] = "pW~\"!6%\u0016peMr#\u0017g\u001cwh)\twp1o%\u000f\u001b&+i+\u0000w`,e-l\"!#v1\u0013||v0N";
      i[69] = "+&XuG*9?^sx=,\u0002_b\u0019'$YMj\u0001#0eJt\u0001.K";
      i[70] = "o\u0015jfA}h\u000bjk:*f\u0001om['zgvi\u000b8{\by{V>\u0001^.jB>~\u0000s?\u0004A";
      i[71] = "\b\u0012K[*I\u0006R\u0002R\u0012*Z_C\u001a*\u0006)O2VXE,I\u0001\u0017tI\bE9%T\u001d\u0011`3Qh3\u0012R\u0016/u*+\u0016\u0016RqK\u0001sHQ/0\u0010A\u000f+V\u0018TE\u001e\tK&\u000bN,)#\u0013*E4W`\r[E8\u0010@7-B9\bC?7|J\fv39S?\u0019hL\t\u0015!k\"\u0015\u0004\u0017\u0016Vv\u000e\tRs\rp\u0006\r\u0014HZ`\f\u0007.";
      i[72] = "t 4,vAq\"0l\nEc<\u0001znWc@eumOb,#raI\u000e";
      i[73] = "@$\u001dG\u001e\b\u0012l\u0017Mz\tF)\u000fR\u0016;\u0011eP\fz\u000e\u0015+^X\u0017\u0013Zj\u000b5\u0018\u001dG2\u0010H\u000bTV2o";
      i[74] = "\u0001\"\"0%{\u0012k30Zc\u000e/.06QYbpiZk^:\".#`^)rW";
      i[75] = "S\u00180H\u0007AS\u001c<KnD\u0007\u000f#_\u001fNfsjx\u001fnW\u0018\u000fF\u0017~\u0010\u00137B\u000b^\u001b\u007f\u001a]\u0007X\u0012i<C)Pojj@PqbI/r/FFhjdTq\u001b\\\f\u0012\nMEr*\u001a\f\u001fI\\>\u00182CQJjf>L\u0014\\\fp*lfJ#[\u0015\u001fMhir^~\u001ama\"\u0014ZB\u0012.\u001d\b]Y_Q[\u0003HGS#]\u0007MF#*@PE\u0011XlL\bJ+\u001fiY\u0017HONhF\u0005!";
      i[76] = "<:M\u001ex nf\u0012\u0004F7x&/Y (`6C\u001f'$fZ\u0015\u0005!*i6S\u0002-,\u0005`I\u0004##i&N\b%O";
      i[77] = "0Yo)Q-.O;#*-+S2/C!\u0012]2?GGu\t8:U8+Tm|*";
      i[78] = "Kn?a\n}\fn9h3(\u0010m\u000bqX&w(vqZz\u0015x-'XFK/=aZ\"\u001a.\"s3";
      i[79] = "q?\u0006\\s\u00056?\u0000UJW!*\u007f\u001f,Y(*\u0013Y+U.FF\u0018$F29\u0018Eq\u0000M";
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
            "me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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

   public static Throwable a(Throwable var0) {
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
               var10 = v(269934879630116L);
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
               case 0 -> 48;
               case 1 -> 26;
               case 2 -> 41;
               case 3 -> 54;
               case 4 -> 12;
               case 5 -> 50;
               case 6 -> 33;
               case 7 -> 24;
               case 8 -> 42;
               case 9 -> 25;
               case 10 -> 20;
               case 11 -> 6;
               case 12 -> 21;
               case 13 -> 3;
               case 14 -> 51;
               case 15 -> 7;
               case 16 -> 53;
               case 17 -> 59;
               case 18 -> 18;
               case 19 -> 23;
               case 20 -> 56;
               case 21 -> 44;
               case 22 -> 36;
               case 23 -> 16;
               case 24 -> 14;
               case 25 -> 40;
               case 26 -> 10;
               case 27 -> 11;
               case 28 -> 37;
               case 29 -> 8;
               case 30 -> 4;
               case 31 -> 52;
               case 32 -> 13;
               case 33 -> 1;
               case 34 -> 43;
               case 35 -> 38;
               case 36 -> 35;
               case 37 -> 17;
               case 38 -> 60;
               case 39 -> 2;
               case 40 -> 49;
               case 41 -> 55;
               case 42 -> 9;
               case 43 -> 61;
               case 44 -> 27;
               case 45 -> 39;
               case 46 -> 58;
               case 47 -> 62;
               case 48 -> 0;
               case 49 -> 63;
               case 50 -> 5;
               case 51 -> 32;
               case 52 -> 22;
               case 53 -> 28;
               case 54 -> 45;
               case 55 -> 15;
               case 56 -> 30;
               case 57 -> 34;
               case 58 -> 19;
               case 59 -> 29;
               case 60 -> 47;
               case 61 -> 57;
               case 62 -> 46;
               default -> 31;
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

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(BiPredicate var1) {
      f<"Ç">(
         m$$5a10Pyz0UH2GGLRX6Wnp458NcpxcI5lJcauY9Fg9B4jfN3lSbyEUPgORcUzz3O02Or3MZuca18hKA0tXc2kZbIRBwdkuCDqyI,
         (Runnable)() -> {
            ArrayList var2 = new ArrayList();
            f<"A">(
               this.m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf,
               (BiConsumer<String, Long>)(var2x, var3x) -> {
                  try {
                     if (f<"A">(var1, var2x, var3x, 4850811105573945L)) {
                        f<"A">(var2, var2x, 5563669880176885L);
                     }
                  } catch (MatchException var4x) {
                     throw a(var4x);
                  }
               },
               3972213869506664L
            );
            Iterator var3 = f<"A">(var2, 3450901205040683L);

            while (f<"A">(var3, 3866946772995764L)) {
               String var4 = (String)f<"A">(var3, 4470372164354178L);
               f<"A">(this.m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf, var4, 3163639242120706L);
            }
         },
         4071664686195713L
      );
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      m$$qDWCNwcPOHSNNyFhzEE62NH0CTlvD5qHHzxZLBAYIt1fo2VwQ0e367BmA79PmCmz3KtxD0EqmIahdRqT75CXEkeOFoSCGa5B0 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 3767724735210056
      // 04: invokedynamic A (Ljava/lang/Object;J)Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu; bsm=me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: getstatic me/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY Lme/mioclient/m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
      // 0c: if_acmpeq 22
      // 0f: aload 1
      // 10: ldc2_w 3682964425104620
      // 13: invokedynamic A (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ifnonnull 27
      // 1b: goto 22
      // 1e: invokestatic me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21: athrow
      // 22: return
      // 23: invokestatic me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26: athrow
      // 27: aload 0
      // 28: aload 1
      // 29: invokedynamic test (Lme/mioclient/m$$qDWCNwcPOHSNNyFhzEE62NH0CTlvD5qHHzxZLBAYIt1fo2VwQ0e367BmA79PmCmz3KtxD0EqmIahdRqT75CXEkeOFoSCGa5B0;)Ljava/util/function/BiPredicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 (Lme/mioclient/m$$qDWCNwcPOHSNNyFhzEE62NH0CTlvD5qHHzxZLBAYIt1fo2VwQ0e367BmA79PmCmz3KtxD0EqmIahdRqT75CXEkeOFoSCGa5B0;Ljava/lang/String;Ljava/lang/Long;)Z, (Ljava/lang/String;Ljava/lang/Long;)Z ]
      // 2e: ldc2_w 4180112515541520
      // 31: invokedynamic A (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$IfFacYpBdqOS4djmddqunVcOknusXgANMpma852R1wtxsiurQCP9WJEFKdnFVsZR8NzcmSfWPeXkBJ4NUWmv31r8mUW9cPSL8.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 var1
   ) {
      f<"A">(
         this,
         (BiPredicate<String, Long>)(var1x, var2) -> {
            try {
               if (f<"A">(var2, 3274694833411425L) < f<"Ç">(4247757169950418L)) {
                  return false;
               }
            } catch (MatchException var5) {
               throw a(var5);
            }

            String var3 = f<"A">(c(-7562, 7121), new Object[]{var1x}, 3930774510941539L);

            try {
               if (f<"A">(
                  (Boolean)f<"A">(this.m$$EbvZPobuZ009SanpSI4SbvS9J9BPPgzyinZl6sZXyJGjt7q6GWgi18LaCoDmaN6To4UzpJvkzjRfEj7IpUn3TJUHBA3SZgSO4, 5090496727964244L),
                  5456415264479325L
               )) {
                  f<"Ç">(
                     f<"Ç">(var3, 3569284696202675L),
                     f<"Ç">(this, 4581496968377838L),
                     zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$c1YNZKIre9gha2PNXbjm2rL0bzZp8E5g5prysSUtCYmEx3s7kIMTKClUco1iXIJiAjIYkbL0q1wjtfH7ltIhAh8GLO8gPQEeU,
                     5306816507791830L
                  );
               }

               return true;
            } catch (MatchException var4) {
               throw a(var4);
            }
         },
         4180112515541520L
      );
      f<"A">(
         f<"A">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 4679456235320816L),
         (Consumer<AbstractClientPlayerEntity>)var0 -> f<"A">(var0, false, 4401845608904010L),
         5507540417572721L
      );
   }

   public static String m$$ykpUNc2bwm1GtvjJVXKvckiKl4Pa0AiarGilAehmEWIy6ZaqzRidezktpv3vYIJcYcIeLT4jLSEKMmZA7h9ISnPJCwdvzH12E(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{7, 33, 127, -21, 91, 9, 103, -21, -126, -31, -127, -95, -102, -35, -60, -41, 63, -117, -46, -18};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 20];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$iPAY2r3aKrJLeD27TI8TDYnGAi0X9Y9uzuzEd8V4HE8fBXaIQqMiDq3A6jLBAgwK76X2ThJIe0IHHwk2vCWJO9eEinoP0dGZN(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      if (f<"A">(var1, 4336302692765875L) instanceof PlayerListS2CPacket var2) {
         Iterator var12 = f<"A">(f<"A">(var2, 3436436082834182L), 3450901205040683L);

         while (f<"A">(var12, 3866946772995764L)) {
            Entry var4 = (Entry)f<"A">(var12, 4470372164354178L);
            GameProfile var5 = f<"A">(var4, 4102458243951559L);

            try {
               if (var5 == null) {
                  continue;
               }
            } catch (Throwable var10) {
               throw a(var10);
            }

            f<"Ç">(
               m$$5a10Pyz0UH2GGLRX6Wnp458NcpxcI5lJcauY9Fg9B4jfN3lSbyEUPgORcUzz3O02Or3MZuca18hKA0tXc2kZbIRBwdkuCDqyI,
               (Runnable)() -> f<"A">(
                  this.m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf,
                  f<"A">(var5, 4514838563112121L),
                  3163639242120706L
               ),
               4071664686195713L
            );
         }
      }

      if (f<"A">(var1, 4336302692765875L) instanceof PlayerRemoveS2CPacket var11) {
         PlayerRemoveS2CPacket var10000 = var11;

         try {
            var17 = f<"A">(var10000, 4756807599719515L);
         } catch (Throwable var8) {
            throw new MatchException(f<"A">(var8, 4893436480569175L), var8);
         }

         List var15 = var17;
         Iterator var14 = f<"A">(var15, 3450901205040683L);

         while (f<"A">(var14, 3866946772995764L)) {
            UUID var16 = (UUID)f<"A">(var14, 4470372164354178L);
            PlayerListEntry var6 = f<"A">(
               f<"A">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 3200140900100350L),
               var16,
               5195597744274796L
            );

            try {
               if (var6 == null) {
                  continue;
               }
            } catch (Throwable var9) {
               throw a(var9);
            }

            String var7 = f<"A">(f<"A">(var6, 5257046419507147L), 4514838563112121L);
            f<"Ç">(
               m$$5a10Pyz0UH2GGLRX6Wnp458NcpxcI5lJcauY9Fg9B4jfN3lSbyEUPgORcUzz3O02Or3MZuca18hKA0tXc2kZbIRBwdkuCDqyI,
               (Runnable)() -> f<"A">(
                  this.m$$KmyS5nM1NrDSxKBJaTc6SC5c3PHmFppqdG85KQpOpTE6qrp4nGjQWY6OM1l24w5zihtHAnxf5nNn75qW4DgN4Mh5uUich8qDf,
                  var7,
                  f<"Ç">(f<"Ç">(4247757169950418L) + b(24923, 4615655092305346239L), 3614576784366626L),
                  5388941503050720L
               ),
               4071664686195713L
            );
         }
      }
   }
}
