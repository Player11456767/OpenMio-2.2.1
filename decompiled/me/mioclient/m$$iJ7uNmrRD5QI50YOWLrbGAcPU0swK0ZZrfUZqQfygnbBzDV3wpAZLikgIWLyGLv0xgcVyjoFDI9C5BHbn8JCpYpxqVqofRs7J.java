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
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import me.mioclient.m..0EamhOBKO53b7FTInsEKAyYgGGs1ndX2QqsiesT60uJawO4khwrKtVpAJczxbf1xb9KFfXAnXjgyrkilgORYZDqRlXryxl2MO;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.InvalidIdentifierException;

public class m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static final AtomicBoolean m$$EXDE0lwSOduuX2SJxp9fAzzCO11jS0hkvyYsGQupBbGVZNxILhDiAKqDYn4gaUQKpShlkmjaVfdOCoCqNiLfPMZJnogKo7amq;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$44qo7JXnr8AsUsi2K70pRRJVNOMwN3A94wlHseHq6THgqFgHbLqAJOREab8C9XJYgq0gFpRT3ab3D6G1K3Rg8Q9hJjEOWUhhm;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$rDnxreHYR9C2l0QiLuqqMa9PSexvZuWaNyjdWU0rblaV460kpizMEdj80wvFevgGvwqdXL75LGWlwRJTXbS0ZDJCTgUcPXxkn;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$4rm9B0VAKEnCSNQUGl8bW5qeVPcWTJIRqjeM9LDobSmI2c8FtlYmEvdmGQPNPRUtPFWL8fbVubmcbi4ZxoDQjjO7ejwfPTeta;
   public final Map m$$onSS7hVuFDgAI40A0uRmYIBADwRJ4iPrSgHDMS0ohVVmykHaW795wBdFMUME0ub0FLL9hvamTdmD4R9BxI31dJ9jbJexzT61m;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$hobTmoQtpaoxzhRZAkgDfMGN7LbveJl22z3WJxYt0MFPM8P9jz5vFEr13dwFaKRLhN9FQvF5i2hEGua3EGQHFwsGY928YUYzS;
   public int m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q;
   public Potion m$$tjVXruidF8mVgvFMEDMbb2tIr8LspqOlkbXh30VKaLowrSxCpWSLRM5fKMgi0KQwobNmTfZS9WyBNJ7HCFOt2jtd1qdDt4RzN;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[133];
   public static final String[] n = new String[133];

   public m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J() {
      super(
         c(6934, -3769),
         c(6935, -14207),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI,
         new String[]{c(6933, 22153)}
      );
      f<"M">(this, 4698451153015995L);
      this.m$$onSS7hVuFDgAI40A0uRmYIBADwRJ4iPrSgHDMS0ohVVmykHaW795wBdFMUME0ub0FLL9hvamTdmD4R9BxI31dJ9jbJexzT61m = new HashMap();
      this.m$$hobTmoQtpaoxzhRZAkgDfMGN7LbveJl22z3WJxYt0MFPM8P9jz5vFEr13dwFaKRLhN9FQvF5i2hEGua3EGQHFwsGY928YUYzS = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"baVuKpkkhsefjBfpYPkc",1440254104>())
         .length();
      char var17 = '2';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 36;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 36;
               var10006 = var22;
            } else {
               var42 = 36;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 36;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 22;
                  case 1 -> 20;
                  case 2 -> 71;
                  case 3 -> 96;
                  case 4 -> 124;
                  case 5 -> 64;
                  default -> 2;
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
            f = new String[3];
            long var8 = 1683486533027779746L;
            long[] var14 = new long[81];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"2Xeh93m55NbliHEmHyRf",1553222670>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"JFsc0IeTQPzW18wlCQ4Q",663335387>()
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
                           h = new Integer[81];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              19287, 8300785026746594938L
                           );
                           long var0 = 4056123531938369907L;
                           long[] var6 = new long[12];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"hX5uBj8etGiImEQXSV70",1255381770>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"5m33kcFrVLMzqSvMdZ5n",1056357649>()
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
                                          j = new Long[12];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"M">(
                                             c(16098, 1410365094028790763L), 8626333277032800L
                                          );
                                          m$$EXDE0lwSOduuX2SJxp9fAzzCO11jS0hkvyYsGQupBbGVZNxILhDiAKqDYn4gaUQKpShlkmjaVfdOCoCqNiLfPMZJnogKo7amq = new AtomicBoolean();
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"3rhwO9PWJmzRED6iQ3N3",210186106>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"jWZ8dCy2ddrjQS6HUDz6",721786645>()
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

                        var13 = (var12 = (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"d4jaKI8dNiJZx8qyTeTm",1459059224>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03<"YnoaxzOIR0HEP1aHPMnV",1638443165>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32010;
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
               var21 = v(127194449496323L);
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
               var21 = v(127194449496323L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29960) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 6935) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 131;
            case 1 -> 73;
            case 2 -> 151;
            case 3 -> 44;
            case 4 -> 185;
            case 5 -> 77;
            case 6 -> 152;
            case 7 -> 29;
            case 8 -> 82;
            case 9 -> 248;
            case 10 -> 78;
            case 11 -> 5;
            case 12 -> 255;
            case 13 -> 133;
            case 14 -> 71;
            case 15 -> 38;
            case 16 -> 166;
            case 17 -> 181;
            case 18 -> 216;
            case 19 -> 184;
            case 20 -> 226;
            case 21 -> 229;
            case 22 -> 64;
            case 23 -> 116;
            case 24 -> 130;
            case 25 -> 145;
            case 26 -> 87;
            case 27 -> 169;
            case 28 -> 138;
            case 29 -> 2;
            case 30 -> 36;
            case 31 -> 253;
            case 32 -> 221;
            case 33 -> 203;
            case 34 -> 143;
            case 35 -> 249;
            case 36 -> 251;
            case 37 -> 224;
            case 38 -> 15;
            case 39 -> 34;
            case 40 -> 197;
            case 41 -> 149;
            case 42 -> 40;
            case 43 -> 162;
            case 44 -> 215;
            case 45 -> 142;
            case 46 -> 207;
            case 47 -> 218;
            case 48 -> 225;
            case 49 -> 205;
            case 50 -> 56;
            case 51 -> 217;
            case 52 -> 159;
            case 53 -> 174;
            case 54 -> 93;
            case 55 -> 201;
            case 56 -> 51;
            case 57 -> 67;
            case 58 -> 194;
            case 59 -> 22;
            case 60 -> 192;
            case 61 -> 49;
            case 62 -> 72;
            case 63 -> 129;
            case 64 -> 179;
            case 65 -> 98;
            case 66 -> 88;
            case 67 -> 45;
            case 68 -> 96;
            case 69 -> 18;
            case 70 -> 14;
            case 71 -> 102;
            case 72 -> 83;
            case 73 -> 115;
            case 74 -> 227;
            case 75 -> 107;
            case 76 -> 111;
            case 77 -> 91;
            case 78 -> 126;
            case 79 -> 246;
            case 80 -> 139;
            case 81 -> 231;
            case 82 -> 175;
            case 83 -> 30;
            case 84 -> 188;
            case 85 -> 236;
            case 86 -> 128;
            case 87 -> 235;
            case 88 -> 42;
            case 89 -> 43;
            case 90 -> 113;
            case 91 -> 58;
            case 92 -> 90;
            case 93 -> 163;
            case 94 -> 85;
            case 95 -> 187;
            case 96 -> 120;
            case 97 -> 28;
            case 98 -> 37;
            case 99 -> 109;
            case 100 -> 7;
            case 101 -> 195;
            case 102 -> 33;
            case 103 -> 12;
            case 104 -> 84;
            case 105 -> 52;
            case 106 -> 160;
            case 107 -> 119;
            case 108 -> 230;
            case 109 -> 104;
            case 110 -> 108;
            case 111 -> 206;
            case 112 -> 117;
            case 113 -> 242;
            case 114 -> 177;
            case 115 -> 156;
            case 116 -> 76;
            case 117 -> 103;
            case 118 -> 232;
            case 119 -> 69;
            case 120 -> 118;
            case 121 -> 121;
            case 122 -> 101;
            case 123 -> 141;
            case 124 -> 31;
            case 125 -> 3;
            case 126 -> 123;
            case 127 -> 50;
            case 128 -> 239;
            case 129 -> 190;
            case 130 -> 68;
            case 131 -> 146;
            case 132 -> 25;
            case 133 -> 65;
            case 134 -> 125;
            case 135 -> 127;
            case 136 -> 106;
            case 137 -> 99;
            case 138 -> 238;
            case 139 -> 105;
            case 140 -> 147;
            case 141 -> 57;
            case 142 -> 200;
            case 143 -> 252;
            case 144 -> 135;
            case 145 -> 13;
            case 146 -> 20;
            case 147 -> 199;
            case 148 -> 86;
            case 149 -> 191;
            case 150 -> 144;
            case 151 -> 41;
            case 152 -> 35;
            case 153 -> 222;
            case 154 -> 60;
            case 155 -> 26;
            case 156 -> 17;
            case 157 -> 241;
            case 158 -> 114;
            case 159 -> 240;
            case 160 -> 173;
            case 161 -> 214;
            case 162 -> 4;
            case 163 -> 219;
            case 164 -> 75;
            case 165 -> 210;
            case 166 -> 53;
            case 167 -> 47;
            case 168 -> 94;
            case 169 -> 0;
            case 170 -> 48;
            case 171 -> 9;
            case 172 -> 178;
            case 173 -> 183;
            case 174 -> 228;
            case 175 -> 16;
            case 176 -> 32;
            case 177 -> 81;
            case 178 -> 213;
            case 179 -> 23;
            case 180 -> 89;
            case 181 -> 1;
            case 182 -> 244;
            case 183 -> 62;
            case 184 -> 97;
            case 185 -> 39;
            case 186 -> 233;
            case 187 -> 209;
            case 188 -> 220;
            case 189 -> 171;
            case 190 -> 198;
            case 191 -> 196;
            case 192 -> 167;
            case 193 -> 24;
            case 194 -> 95;
            case 195 -> 212;
            case 196 -> 19;
            case 197 -> 245;
            case 198 -> 182;
            case 199 -> 247;
            case 200 -> 150;
            case 201 -> 132;
            case 202 -> 6;
            case 203 -> 254;
            case 204 -> 110;
            case 205 -> 193;
            case 206 -> 170;
            case 207 -> 134;
            case 208 -> 180;
            case 209 -> 186;
            case 210 -> 158;
            case 211 -> 55;
            case 212 -> 211;
            case 213 -> 155;
            case 214 -> 237;
            case 215 -> 189;
            case 216 -> 54;
            case 217 -> 243;
            case 218 -> 27;
            case 219 -> 8;
            case 220 -> 100;
            case 221 -> 70;
            case 222 -> 164;
            case 223 -> 223;
            case 224 -> 66;
            case 225 -> 176;
            case 226 -> 137;
            case 227 -> 59;
            case 228 -> 124;
            case 229 -> 21;
            case 230 -> 250;
            case 231 -> 161;
            case 232 -> 208;
            case 233 -> 153;
            case 234 -> 148;
            case 235 -> 165;
            case 236 -> 204;
            case 237 -> 74;
            case 238 -> 168;
            case 239 -> 202;
            case 240 -> 136;
            case 241 -> 140;
            case 242 -> 80;
            case 243 -> 92;
            case 244 -> 154;
            case 245 -> 61;
            case 246 -> 46;
            case 247 -> 122;
            case 248 -> 157;
            case 249 -> 63;
            case 250 -> 172;
            case 251 -> 10;
            case 252 -> 11;
            case 253 -> 79;
            case 254 -> 112;
            default -> 234;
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

   public static void f() {
      m[0] = "z$!A+rz$6\u001d'}`o6\u0003'hg\u001ecW~+";
      m[1] = "=/w,Z\t6 fc;\u0007=+b9";
      m[2] = "b\tM2hhb\tZndgxBZpdr\u007f3\b.<0";
      m[3] = boolean.class;
      n[3] = "java/lang/Boolean";
      m[4] = "sY>\u0011\u0018u}Py\u0019\u001fn0Q4X)`ldR\r:Kor\"6\u001f*YrV\u001f\u001fsV]\u007fD\u0001*m^B\u0010\u0012Mmi!\fE[HlZ><Pimw\f\u0016SLu^\u0013\u001ahin~9!Yl\u007f\"\b\u0007vWk~/\"P)qYE!/+n(\u000e&hVvr\u0015FstRa/\u000b";
      m[5] = int.class;
      n[5] = "java/lang/Integer";
      m[6] = void.class;
      n[6] = "java/lang/Void";
      m[7] = "_or\u0004<v_oeX0yE$eF0lBU7\u001cg.";
      m[8] = "`]7CA\u0012`] \u001fM\u001dz\u0016 \u0001M\b}grZ\u0015B";
      m[9] = "n\u001c3t4b`\u0015t|3y-\u00149=oAr\u001a^ %in0^wdTo5H[>Z2IGU5fN\u001er|8kp\u0013Jr\u0013FVMiQ+}o\u001ayRlXU\u0018%k\u0005>K\u0016dI3GV3HK7^;!wu?JJ\u0013hH\u000bKB\u001bhM\u0007en!_J1:YMy,2";
      m[10] = "2y\u0004\u0018\u0011\u001a2y\u0013D\u001d\u0015(2\u0013Z\u001d\u0000/CG\u0002J";
      m[11] = "\u0011O2S|\u0014\u001fFu[{\u000fRG8\u001a|1K_RSg)8\u001fMw K%eKrg\u0019;k\u007fn@K\u000f]W\u000eO!\u000eLIdd*\u001aS{Pw9\u0006nJ\rb\u000b=pPW~\u001c5}PGR7\n\u001adYv-\u0005@sxQ2Ei)|]\u0019\u0012\u0012V}e\"\fRmhd\u0014\u001axo\t_";
      m[12] = "jxHS\b?jx_\u000f\u00040p3_\u0011\u0004%wB\rKPa";
      m[13] = "(S8\u0005K\u0016&Z\u007f\rL\rk[2LJ3 \\_![Ju]/\fT04Tb\u001dpA4Ne8z4\b\u000e'\u0012p\u0010pfW^r;\u000b\u0007@!\u0010\r\u001d\u0001/]\u001a\u0016\u0014\\r?i\u001f\u000eld\u0010J:\trw9\u001a\u0013\n\u000fF\nv\n\u0001nN*\u0017>6|q\u001cn\u0015wQ]\n`:+Pa$d";
      m[14] = "!G!A\u0014L?O;\u000evP8R";
      m[15] = "7*;<_\u001b)\"!s8\u001a89,)\u001e\u001c";
      m[16] = "[:SEv(P5B\n\u0014+_<";
      m[17] = long.class;
      n[17] = "java/lang/Long";
      m[18] = "\u0019i;`\u0010l\u0019i,<\u001cc\u0003\",\"\u001cv\u0004S~vI7";
      m[19] = "qd\u000fN3\bqd\u0018\u0012?\u0007k/\u0018\f?\u0012l^JRgR";
      m[20] = "Jq7m`fJq 1liP: /l|WKrt4=";
      m[21] = "\u0003\u0010)9)>\b\u001f8vT+\u001a\u0005:5";
      m[22] = "Lm_\u001cSEBd\u0018\u0014T^\u000feUUWfh|'\u0018\u000efBR&7\u000fgxFE\u001b\fKd\u007f2A}\u001diC\u0006%o\\Cb\u0013Hrf@iE\tL@uEH\u0007m}wn2GtYD@\u0001\u0010sOdL='\n^\u0018_+\"J\u0012xJ \u0003w\u0019\u0019z?>{|U~95\bcc}\u00185b";
      m[23] = "\u007fBL\u0019am\u007fB[Embe\t[[mwbx\t\u0005:<";
      m[24] = "t[p}f\u001azR7ua\u00017Sz4\\\u001chF:g9E}P&Xw:]\u0006+ex,pff@Y>!\u0007\u0004h~C)\b'\u007f`\u0006+jlxbGv\u0006\nxN\u0016QJhCx${]\u000b&<\u001cq\f\u000ed<#^\u0007\u001cGcM_\u007f\t[6Cz\r\u0014(\u007f\u0013ws\tAx\"(I$Qm";
      m[25] = "\u000b$JTWk\u000b$]\b[d\u0011o]\u0016[q\u0016\u001e\fB\u000e4A\"R\u001bIq:s\u0006N\r";
      m[26] = "rp\u0013W\u0003%rp\u0004\u000b\u000f*h;\u0004\u0015\u000f?oJUJ]t";
      m[27] = "((|\u000e\nV((kR\u0006Y2ckL\u0006L5\u0012:\u0013R\u000f";
      m[28] = "y:/\u0010\u001e=w3h\u0018\u0019&:2%Y!\u0011\\/T3\"\u0005C\u001bB\u0014\u0013\u0004\\fM:2\u0015S&2\u001e@ac\u0014h\n\u00188C\u000bS\f\u0010dV5d<\u0014%d3j\nFg|\u00190\r\u0005`-79\u0018< _\u0007vN&3\u007fiq\u000fGjujm0B\u001dR\u001bg(C\u001bB\tL:83amQ)\u0004";
      m[29] = "t]6rf\"\u007fR'=\u001a;pR!q$+";
      m[30] = "XS\fChHF[\u0016\f\u000b\\B";
      m[31] = float.class;
      n[31] = "java/lang/Float";
      m[32] = "/\u0012\u0000\rY=1\u001a\u001aB\u0014'+\u0010\u0003\u001e\u0005-+\u0007X\r\u0003'(\u001a\u0015B6<*\u001e\u001f\u000f5'*\u001f\u0013\r\u0019";
      m[33] = "(\u0015GROc#\u001aV\u001d(a6\u0011VV\u0013";
      m[34] = "L6\u000029#G9\u0011}Q#I6\u0002";
      m[35] = "\u001cU8l5\u0005\u0012\\\u007fd2\u001e_]2%\u0011\u0007>gOR\u0013,6Jr6\u0011,&Z'B\u0012^\u0013ARMe\tEE$o\u001d&\u0014S|9;\fB@!E\u001b\u001a\u0002Fgn6\u001b\u0017f_[\u000b\u000b\u0016R#g\u0012_$^LK;;(zfd>\u0007\u0001\bOo?\u0010\u001csRV\u000b\u0013\t~ln4%IfDj:";
      m[36] = "X\u0013F9gwX\u0013QekxBXQ{kmE)\u0004$<";
      m[37] = "'-C}oU'-T!cZ=fT?cO:\u0017\u0006a4\u0005";
      m[38] = "#K";
      m[39] = "0T8\u001f1m>]\u007f\u00176vs\\2V7T0X\u007f1\u001epkD!#\u0000Hmcc$7Z\u001bSB\u0001jk7TAG\u001af%wPB*R\u0011sq\u001d\u000248p`\u00102@\u000fz\\\"l5,\u0001.\u000b1ih{`\u001a\u0015s.tB\u00013G\tfA\u0013\ne;H!\u0003-D\u0015YS11V$D\"4\u001f";
      m[40] = "M7\u0012\u0013[bC>U\u001b\\y\u000e?\u0018Z_jJeP1ugB<l\u0015UHm3^?Wah&m6Zan\u0001w\u0013\u0006\u007fbeY\u000ebbG8z\u0018_eC\u0016o\u000f\u0007IO:\n(a4\u0018\u0016R-\ngW\u0006IIT<\u0019cx\u0011{9UdN\u001aZ~S*M\u0006fkU\u0010r\u000fjti1U8\u0007";
      m[41] = "V$U\u0000%WX-\u0012\b\"L\u0015,_I&\n]y\r\u0018}YL(/*\u0007_mq?'\r\u007f\u000b\u000e\u000296Jl\u0019\u0011!%]\n8\u001f(\u001a`z\u0004\t\u0007uzm)K$\u0000~M\fM!\u0002B\u0002v),9YL\u0004)+zRq.+*%Nb$\u0018\u0006(\tz$\n\u001a\u0015Lk;\u0018+\u007fq\f\n\u0015]\u0007";
      m[42] = "H$4q\u0005&F-sy\u0002=\u000b,>8\u001f<W\u0011qJZ\u0011T\u0004@X\u001b%g6Bv\u001d\nD&XU\u001b>fsTO\t+O+TQ'\u0011Q\u000b,VZ\u0018i,@S]\u0000Iwlh\n~R4u(\u001b\u001f\\t~u\u001a.\u0013\u000bon\u0005\u0004w7{w\u0003\rUwRoZ\"B\u0006Ov\u00028Pwul[";
      m[43] = "\u0012\u000e\nO@L\u001c\u0007MGGWQ\u0006\u0000\u0006Hr*\u0019JjNrK;\u0011O|M\u0017\u0003}E^Q:\u0019ax`U7R`n@tO9Vw@\u0010\t \u0012XOuL!t\u0010kFK8\u0014xae\u0010<\u0017gBo*\"@Ehb-\u001eT\u0014~K\u0016%UQ{l\u001eYFVDw\u001aS\\S\u001dR\u0017_UjD";
      m[44] = "\u0007Z:utW\tS}}sLDR0<GW\u001fVA^v@[Gl~mz)IAOU\f%[Lz.I\u0010\u000e\"wz\\>rP|p\u000b^UF|Qw\u0002MvLN@0e`}||:J%Pe\u000e\\eAmg].N_ZZB\bkD`T\n$~wjpB\\vY^LO;Ku_P";
      m[45] = "7\u001emE=\u0005)\u0016w\n@\u0015)";
      m[46] = "\r\u001a\u001d\nf\u0005\u0013\u0012\u0007E.\u0005\t\u0018\u001f\u0002'\u001eI+\u0019\u000e,\u0019\u0004\u001a\u001f\u000e";
      m[47] = ")DCX\u0006r)DT\u0004\n}3\u000fT\u001a\nh4~\u0006DR,";
      m[48] = "v\u001f";
      m[49] = "\u0006sq[l2\u0006sf\u0007`=\u001c8f\u0019`(\u001bI1E5c";
      m[50] = "\u0006@\u0010YSQ\u0006@\u0007\u0005_^\u001c\u000b\u0007\u001b_K\u001bzRD\u0006";
      m[51] = "t|\u0007v*vt|\u0010*&yn7\u00104&liF@mt-";
      m[52] = "\u0002v9\u0006O:\ty(I%9\u001du#\u0002";
      m[53] = double.class;
      n[53] = "java/lang/Double";
      m[54] = "[FwM\tTPIf\u0002jYEO";
      m[55] = "\u001eZNW\u007fR\u001eZY\u000bs]\u0004\u0011Y\u0015sH\u0003`\rM ";
      m[56] = "W\u0011\u0019\r\u0016MW\u0011\u000eQ\u001aBMZ\u000eO\u001aWJ+Y\u0013N\u0014";
      m[57] = "]w\u0002\bq\u001cVx\u0013G\u001d\u001fXz\u0011\b1";
      m[58] = "5SMMyF+[W\u0002\u001aR/\u0016~B#A&";
      m[59] = ":F\u0006*\u0002\u0003\u007fS\u0018|lZhW\u001bq\u0000h;\u0012B+l\u0005;M\u0001,\u0014\u0006zP\t\u0016";
      m[60] = "=>D%9or=\u0010>\u00000 r#\u0004]%B2\u0018\u001ec$W16\u007f=\u000eQ;M\u000b}\u00180e2!g\u0004`\"\u001a\u000fl\u000bG\u000f/rz\u0007S\u0003/\u0007ihI?F'k\u000eK\"\u0002zi\u000b0.\u001d\u000fp.M:\f\u0010n8i\u000f<%p;`5A>o5N!<\u0005mjI\u0013#|F;P\u0011\"B;6=$\u0010.n5l?}ycdv3\u0011,`5m^F!1/a2\u0013\"`4\fb\u001a 94if@,jU";
      m[61] = "S\"Q~)\u0015\u0010q\u0010\u000e!J\r5|5v\u001cht\u001a5vG\u000es\u00135,-";
      m[62] = "[DBD39\u000b_D_\u0003,\u000bZ\u0018^o\u001e[\u001aC\t\u0003r\u0005\u0017\u0002To'\u0006F\u00199=p_\u0019FI;&\u0007\u001ex";
      m[63] = "19&\u000b\f?p8`\u00191:.~5\u0002U;O9;\n\b7*=a\u0006[V";
      m[64] = "\u0015UU\u0003:,\u0015\t\bX]#\tG@\u0014,)h;\t3,\tYPl\r$\u0019\u001e[T\t89\u00157y\u00164?\u001c!_\b\u001a7a\"\t\u000bc\u0016l\u0001L9\u001c!H \t/g\u0016\u0015\u0014oY9*K:IQ?xG\u0014]S\u0001$_\u0002\t-\r+\u001a\u0014o;\u0019\u000bh\u0002@\u0010&xC \n9m\u0019\u0014%\u0002ic\u007f\u001cT\f\u0019e)DS2Pl}\u0019\u0001TWe}Ck\t\nl<H\u0007\\\t='%";
      m[65] = "\u000egSS\u001d\u007f\u000e;\u000e\bzp\u0012ui\u0001EODcSW\u0018OU<ipDL^\u0001Fi\u0001qn\u001fsw\u0007{A%qX5Wqihk\u0011u\u007f\u0017fP%eZbT|\u001aR\u0004\bfC\u0001\\E\u001f}g;|d\u0012]_\u0005Da$U\u007f+za5\nD7h\u0001grU\u0007UY\u001bxF1q\u0004\u0019W9AzD)W\u0001\u0002)\u0005Y\u000fZKoS5ZY\u001at>c\n_\u0000/F`KB\b\u0015";
      m[66] = "u)iT|.4gy\f\fNybxvvRs\u0003x\u0005}\u007fx\u0003c{`tE4J\t0Z`#`[BAg\u0012@ZPZn\u0003mLK.T?n\u0005r$t4|Rh@u)jOBxF\u001fwT3 2\u0005I}ttY!ye=SM\u0005MFM\"t$hvsCt\u001bO\u007f2lU`v45/2exR2&2?\u0012\bk|08w\f1pcY";
      m[67] = "Xa%\f2~\bz#\u0017\u0002k\b\u007f\u007f\u0016nYX?$@\u00025\u00062e\u001cn`\u0005c~q";
      m[68] = "\u0014+#\bn \u0002-.V\u0002)\u000b7$^n\u001b_v\u007f\u0004<L\u00027}Hm1\u0000\"-\u0001\u0002(\u001ar5V\u007f*\u000f\"|9f0_:+Dd%\u000fsD";
      m[69] = "Cm6b_'O45b\"s@5dd|t@/`\u0018Fa\u001d#beDtMj\r";
      m[70] = "gIflP\u0010g\u0015;77\u001f{[y=j(\u0019,NJ~74.PGn\u0016\u0005\u0014fBgJ%0HKo\u001d\u000e%0kW@%+oGP;\u001bM~\\Z9\u000f:ptz$\u000b\u00118^Y\u001d,\bdA\b\u0017h\faL]A6IQ:w \u001a4XER$8JGIpD\b3JaO\u001b\u00108l\u0006\f\u0019f\rljY\u001a7\u0016\u00016G\u00101\u001ab}YD0w";
      m[71] = "E\u001e\u0012]9r\u0000\u0014B\u0013\u0004'\u0015\tE\bN\u000faf9::+S\u001e\u0010X[/dK$\u0019y\u000b\\a$\u0005?>\u007ft\u001e,\u007f+\\d\"8B%YnM]{8zX-\tu&HK\f38xwF =~:\u007fkB<u8E\u0018/\u001cF9p\u001a@\u000e<~bK\u0010\u0012a\u0018X\u0018\r\tyrVO<c42SC\u0010\u0000\u007f,\u0007B}XgsCH\u0011\rd\"X%G]b8\u0003]D\u001c\u007f09";
      m[72] = "2g\u000e}-d}dZf\u0014;/+\u000fq^\u0013[DsC*7i<Z!K3^in`i\u0017fCn|/\"EVTUo7fFhAR9cL\u0007$k$@zgpe:riFJ(dMdjDn&EI\bEe$\u007f:eeV%J8\nw,bXiZkq\u0004b:Gpinlmv\u001a/=2}Zvz>cf7!woyj[tt>b\u0007\u000b}vgbb\u000f'z4\u0003";
      m[73] = "\nY\u0001!Kb\u001fS\rery\u001f^G1\u000e\u007f\u00193WaNr\u001bYWaJec";
      m[74] = "6.\u0014LP\u0017f5\u0012W`\u0002f0NV\f05s\u0013\nZg0/\u001fK\r\u000be,NP`";
      m[75] = "\u0003V~\u0010h7\u0003\\uR\n S\u0015TNn\u001d\u001ey5^W\u0015\u0014@lE0\u001d?c3\u0019{\u001bEyr{G|>\u0005=\\5(\rWqkQ\u0005\u000fT5MP\u00032uJ^w9\u0012\u00000GU~Fp<YA>\"B1|d=!k]lW\u0014\u0015RqRduOycIh\u001f2Iu|i|\u0007rb 4|F\u00062P2*\u001e\u0001\fKn?\u0000Rc\u00114{\u00019";
      m[76] = "\f~1-\f;P\"s|g{\u00070 6\u001cl ?1!\u001c\u0001Q-|6\nm\u0004.--g:\t\u007f7!\u000bo\n.,L";
      m[77] = "&;1j`i|auk\u000bc #+rgQ}gw$\u000bo'c2,qz-ov\u0015";
      m[78] = "(a\u0010@o\u000fz`\u000fL\u0014\u0004)w\u0012Nx6y6M\u0018\u0014Z+q\u0002J,\u0019x0r";
      m[79] = "c;3\u0001\u001f\n,8g\u001a&U~wT,YS=0n^\\\u007f2<6+}\u000f7\u0004r\u001c]nh\u001cx\"^P=j{\"\u007fv\b\no>T[\t;H\u001bLU(0l\u0016m\u000e\u001c?@*\u001dw\u0012\u000bS=D\fl\u0003X\u001d\\y6*4 {J\u0016\u00177#}u\u000b2p\neu\b\u00176\u0017d|\u0014\u0017xf\u001dSc!g\nHP2:\n]E\u0001(6f\bFP3[1\u0005\u0017J?7d\u0006FQR";
      m[80] = "\u0019/s\u001b\b%\u001fy+\u001c60Jj*CZ\u0002\u0018'r\u001568\u0017/qF\r/\u001bi8$";
      m[81] = "\u000e\\\u001b]8L\u0012A\r\u0005BR\u0006O}\u000e|[\u0011\t\u0005\r=F\u00193";
      m[82] = "1J$\be\u000b1J \u001f\u001d\u00076\u0003db$P`Or\u0004#Y`\u0015\u0018";
      m[83] = "\u007f]63 u:H(eN,-L+h\"\u001e}\u0001z?N&|_4m~u,M.\u000fppy\u000fu\u007fv&!\bK";
      m[84] = "~\u007ftD~\nx:8G\u0003\u0003=+;Zr\t\\Wr}r)m<\u0017Cz9*7/Gf\u0019![\u0002Xj\u001f(M$FD\u0017UNrE=6Xm7wB\u0001|Lra96!x\u0014\u0017g\n\u007fV2\u001faXsx&\u001d_\u0004knrcS\u000b.x\u0014uG+\\n;^xXwLqw39 Iy'c\u001b,}-Vl\frgIFdWox6\u001b9\u0016 \u0007+\u0016g]\u007f?4X9\u0014\u0011;.E:\u0007t?tIif";
      m[85] = "Qg1,\f\\]>2,q\u0007P$@7\r\u001dj?D2\u0016\u000fJX15@\u001c[4d6\u0011\u00076<vo\u0000\tK>c?If";
      m[86] = "O\t2Wb\u001f\u0004\u0017fV\u000f\u0019\u0012\u00058Vc+A@a\u000b\u000fG\u0010\u0003(R7\u0004CBX]e\u001e\u0016\u00026\u000fd\u0001\u001ay";
      m[87] = "Iz\u0001x2u\u0012#\u0002#,K\u0014%\t&\t*\f93.\u000f,\r(\u000b$C L2\u0012#r\"L~\nIzr\u001a,\u000b,(p\u001e%\u001dI";
      m[88] = "\tx[EaB\u0015eM\u001d\u001bH\u0001k=\u0016%U\u0016-E\u0015dH\u001e\u0017\u0001Ky\n\rr\u0005\u0011uYl";
      m[89] = "D^/j \u0001\u001aY/+\u001e\u0016F\u00185\"E\u0016\\d18c\u001f^X3iu\u0015 ";
      m[90] = "N\u001eE?pU\u0017\u0007\u001bv\f\u000e\u0000N\u001b\u001a|-k]\u00126K5\u0013\u0013H9OZw:\u0002*1/m\u00128{B-Q\f@\bpPT\u000e@)06n\bC\u007fuRc\u0010\u001c%|\u0016L857O&r=D&U\u0001m\u00102<\\ O#\u0000=V&^\"G\b|\u0017}\u0006:yr\tE\u0004\u0006+b*hY\u0019Fo\fU\\\t:nWE\u0012x}oZV\u000f\u0014(l\u000bMbD!nRM\u0007@{b\u0001,";
      m[91] = "<Y\u0017\u0007fJy\u0001\t\fo7`\u000e\t\u00079[RZE\\a\t\u0005ZO\u001b \u00065\u0002\n_nI\u0005";
      m[92] = ";*f`t\u0017e-f!J\u0015\"l\u0006`{Vcz`grV9\u0010?hqQ5v8aq\u000b_)7bv\u00079.>b,m";
      m[93] = "63$Q\u001fno*z\u0018c5xckU\u0012?\u0019\u001f\"r\u0012\u001f(tGL\u001a\u000fo\u007f\u007fH\u0006/d\u0013RW\n)m\u0005tI$!\u0010\u0006\"J]\u0000\u001d%gx\"79\u0004\"nY\u0000d0D\u0018\u0007<:\u001eb\u0010\u0001n60v\u0012?2.&\"l3=k0Dz'\u001d\u0019&kQ\u0018n2\u0004!xS\u000fe\u0001)(\u00132;)eO\b;)s\u0019\u0013\u0000a.\"uF\u000305O%O\u0001i5*!\u0015\r:T";
      m[94] = "gm+C)oe<=IW)tc1Y:\u0012w\u0006(Y24c<i\u001689\u0019<hA-ia?)\\%S";
      m[95] = "x\u0000C\u0013E\f=\u0015]E+U*\u0011^HGg|S\u0002\u0012\u00170#\u0011\u0007^DM!\u0004W\u0017+";
      m[96] = "ZrG\u001eBO\u0004uG_|^Y.[N\u001dSE\u000bJV|\f\u000fs\u001bM\u001a\u000b\u0006sA'F\u000bX2\u001d_EJE:'";
      m[97] = "a\\\u0013j2r=\u0000Q;Y)a\u00101b=5jlThh2j\u0000\u0001k9)\u0007";
      m[98] = "u\u0018\u0018uK##K\u0010&$'#Z\u000f8$f-\u0010\u0018)H3.A\u0003D\u0018:,\u0018\u0003!\u001c` Kb";
      m[99] = "'\u001cb$s\u0015<\u001d'x\u0018\u0000<\u001d4)u\u0019\u0011\u0007b/d\u0004:\u001cB/d\u0004:\u001c\u0018\"d\\,\u0015e q\fez";
      m[100] = "\u0002\u0016\u0007\u001b8nW\u001cBDZg\u0010S\u0018\u001b8=X82\u00160dd\u001c\u00129\u001fkV6\u0010\u0010\u001a~e?\u001d\u0010\u001cY\u007f\u001aA\u000e\u0010=Q\u0007%\u00135`r\u0011\u0018\u00141Ng\u0006@8=b\u0002!&EjNZ$M\u0016%^A@\u0013Mk;p\u0018<H'<F\u0013\u001d\u000f!rE\u000f!\u001a'Hz\u0006-\u0005\u001bi]1@t`<Z\u0005G\fc}G\r}O93F\u0012\u0011\u001a:b]\u007fA\u00138;]\u001aEI4h<";
      m[101] = "U0\fI\u0013IChZ\u0011\u007f\\C6\u0018$E\u000e\u0014m`\u0017\u0003\u000eU<\u001d\u0015\u0016^\u001cS";
      m[102] = "Rtne_a\u0017ap318\u0000es>]\nV .e\u0001]P{)$\u0001-\u0000`/?1";
      m[103] = "H\u0005\bB_\u0016@\u0005X\u00108\u001fE\u000f\rwQ\u001f_\u0004bB\u0004\u000b_\u0003S@\u0004GGi";
      m[104] = "\u000e\u001654)\u0017RK p\u0015\u0016YS;-y$\t\u0012dq\u0015I\nI!pmJKT)J";
      m[105] = "WV\u000e\b;3\u0018UZ\u0013\u0002lJ\u001ai)_y(ZR3ax=Y|R?R;S\u0007&\u007fDZ\rx\feX\nJP\"nW-ge_x[9ke*k4#W\f\niR!JHWkWZFW\"rr'RF=ld\u0003gv\brg\n]\u000b\u0013mi$Iv(o6#{iQDg:yhoo9_\rUTx5\u0019D7Ta8\u001c[[\u0001bi\u00076\f\f3s\u000bZY\u000fbhf";
      m[106] = "-yg5L%fg34!#pum4M\u0011#10b!}rs}0\u0019>!2\ri\u001f g3uj^=o\t";
      m[107] = "\u001e;q(\u0002 \u001e2'-s'Uyn7\u0002-4\u0005'\u0010\u0002\r\u0005nB.\n\u001dBez*\u0016=I\tW5\u001a;@\u001fq+43=\u001c'(M\u00120?b\u001a2%\u0014\u001e'\fI\u0012I*Az\u0017.\u0017\u0004gr\u0011|\u001b*sp/ \u0003<'\u000e#/F*A\u00187\u000f4<n3\b|\u001f\u001e$\u001aC\u001dH\u001b,J\u0010%\u0000km6\u0011~\u0010%\u001cq\u0010s\u00038p$\u0013\"\u0018U -\u0011{\u00180$w\u001d(y";
      m[108] = "Y]X)\n$\u0011\u001b\\8OF\u000f\f\\\u0017\u001e\"\u001d\f pF}\\\u000bFwO}\u0006a";
      m[109] = "\u001eO\u0017*\u0005v\u0001\u000eX-4.\u000b\u0003G(X\u001c\\O\u0016p4{\u0016\u0015A\"W0\bA@O\b,\u0004FF*\fv\b\u0015'";
      m[110] = "?UYH\u001aT7U\t\u001a}G<]NN:WUR\u000fS\u0000SdP\u000f\u001f\u00189?UYH\u001aT7U\t\u001a}";
      m[111] = "\u0018p\u000b1dO\u0018p\u000f&\u001cE\u001b2q6lYrs\t=f\u001f\npH n%";
      m[112] = "B<iSph\u0007)w\u0005\u001e1\u0010-t\br\u0003Fo(R!T\u0019--\u001eq)\u001b8}W\u001eh\u001a3-\u000e{l@?~o";
      m[113] = "U ;\u0004V\u0014\f9eM*O\u001bpe,P\u0017T$\\-\u0017PK,:\u000fj\u0011z!>\u0018UhN7Y0xO\u000f8K&hhUfB\u0019\u0017Ju?]MrH]?m\u000foGF$z\u0019Xi\r\u0000D\u0014nmV\u0001:\f@U\f6Y'aMv>OCVk\u000f0g>j\u0015ZbH\u001bp\u0017H\u0006O}UWG2a\u0014I[\b'\u0006FI\u001bM1j\u0013JJV\\v\u001fELK;m\u0016W\u00167";
      m[114] = "E\u0016\u007fr\u0000o\u0000\u0003a$n6\u0017\u0007b)\u0002\u0004AE>sSS\u001e\u0007;?\u0001.\u001c\u0012kvn";
      m[115] = "M\u0015\u0003\u001bv\u001c\u001f\u0014\u001c\u0017\r\u0017L\u0003\u0001\u0015a%\u001cB^B\rIBN\u001b\u001fa\u001cA\u001f\u0000r";
      m[116] = "!C\u0002t!\u000f|\u000f\u0004&\u0018\u00011K\u0013!~\u0016\u0010P\f!]\u000b(U\b7\u0018\u0001pA\u0014&)\u0003p\r\fL";
      m[117] = "))\u000f\t\u0012@z`M\u0007tWk}[(6\u0003v\u001ey-IT\ni|\u0012;x\u000b.\\\u0005El-\u001a@ $}\u0016\u0015d%\u001a`\u000b`T\u0004/J\r-CYDW#\tZ<Mv:\u0003r\r\nx|+U\u00023H\u0003h\u000f^,Cy\b\u0007\n\u001d\t\u0002.f25Q!:T\u000fHW\u0001jE\t?c\u007f\rUcHU%h^\u0006L\u000f);?";
      m[118] = "X\u001a\nVspNB\\\u000e\u001feN\u001c\u001e;%7\u0019Df\bc7X\u0016\u001b\nvg\u0011y";
      m[119] = "Zk`\u0019U'Xnt\u001a; E}}\u001dW\u0012\u00111!G\u0005EAk!\u0003\u0002?Ta-G;";
      m[120] = "q\u0006%;\u0002A-Zgji\u0001zH4 \u0012\u0016\u0017\r:k\u0013\u0016{X9:\b{,Uh \u0004\u0017yV9;i";
      m[121] = ";kK\u0003!#\u007ft\b@\u001c>,eoTx,,\u0019\b\f'm+\u007f\u000f\u0005'7A";
      m[122] = "X\\=Uca\u0019\u0012-\r\u0013\u000f\u0015]vD+#fM\u0007\bY`cK4IulGG\f{U8^b\u0006\u000fi\u0016]P#qt\u000fd\u0014#\fpnNq}\u000f.\u0015_C:uW=\u001bG+WJ\u0003DL\u0019w\"6eG\u0001\ta(\u0014G\rNA\u0012b@\fVB\u001ax~\u007fRw\u0016vQ\nGiiF\u0017\u00145xmTQ,\u0004zm\u0018IF\u000ep`^A*[s1E,";
      m[123] = "wW\u001f\u0013\f7b]\u0013W5,epF\u0012I<\u001e\u0007\u001d\fOwf\u0004\\\u0011GM";
      m[124] = "X{\nWruX-P^v\u0014\u00013\u0013Aq\u0014X{\u0001Hiq\ny\u0005A\u007f\u0014X{\u0001Hiq\ny\u0005A\u007f\u0014X{\u0001Hiq\ny\u0005A\u007f\u0014";
      m[125] = "\u0006\"H#o0\u0019c\u0007$^h\u0013n\u0018!2ZD#Aw^=\u000ex\u001e+=v\u0010,\u001fF11\u0011m\u001avba\u0003wx>$4\u0013vG{9`\u0012\u0012";
      m[126] = "\u0000xV~\u007f\u0016O{\u0002eFI\u001d4WpxWXd5r\u0018I_y=f/JU 5v4GtS\u0005!+VQJ5T\u0016\u0017M[\u0014~,\u0012aUVUzur]\u0004'vhL@\u0016i\u001e@Qs\u0011@7Iw$T('FQV0d\nOz[St4BIZ\u0015G\u0007O~\\\u0006V\u0019QVD\u0016\u0019}O\u0000b\u0002u(LQyo\"%\u001dKu\u0003w&LP\u0018S~$\u0015P}W$(F1";
      m[127] = "\u0007\u0005\u0018\u000e>~B]\u0006\u00057\u0003[R\u0006\u000eaoi\u0006JU9<>\u0006@\u0012x2\u000e^\u0005V6}>N\u0019\u0002<o@XATd\u0003";
      m[128] = "\u0017A1\u0018tyRT/N\u001a EP,Cv\u0012\u0016\u0014q\u0014\u001a*\u0014C3F*yDQ)$";
      m[129] = "\u0014\u001b}\t\u0000'LE>T@]G@#\u000f\\4Ky-\u000fL0-\u001dz\rKgU\u001e;\u0010C]";
      m[130] = "z\u0007\u0016<\u000b1&Z\u0003x70-B\u0018%[\u0002}\u0003F{7o~X\u0002xOl?E\nB";
      m[131] = "=\u000fh;Hc=S5`/l!\u001dV>t5|MEm\u001e0H_T\u0010fKWL?mKXiX@+@[G{i\u0003\u0017i3iW\u001dkC2XR\u0017\u001fpnxf\u001dhoo\rM\u000eaEPTomC8aRn=r6TpM:wQs\fw\nEXjn@ U@Q\u007fb7L1BWTQ\u0014j<Kb=AimP\u000fmHk4Pji\u0012gg1";
      m[132] = "mv@\u0001B`;%HR-{zcg\b\u0012D,u]^OD=*gy\u0013G6\u0017H`Vz\u0006\t}~Pp)3\u007fQb\\\u0019\u007ffbF~\u0017\u0001hYrn2tZuMYl\u001ehJVW-\tsnlw\f\u0004SVRO\t2[v|q\t#\u0004M`ciq|\\P^1\rvOfzl\u000fY0F\"&2P\u0001D\"j*:\u000bN/,\"V^M~7O\u0000\u000eKdl7\u0003OVlV";
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 236 && var6 != 'O' && var6 != 'Q' && var6 != 221) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == '$') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'M') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 236) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'O') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'Q') {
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
            "me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J"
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
               var10 = v(127194449496323L);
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
               case 0 -> 27;
               case 1 -> 52;
               case 2 -> 8;
               case 3 -> 25;
               case 4 -> 50;
               case 5 -> 61;
               case 6 -> 21;
               case 7 -> 63;
               case 8 -> 20;
               case 9 -> 38;
               case 10 -> 41;
               case 11 -> 13;
               case 12 -> 51;
               case 13 -> 46;
               case 14 -> 10;
               case 15 -> 12;
               case 16 -> 19;
               case 17 -> 55;
               case 18 -> 9;
               case 19 -> 2;
               case 20 -> 47;
               case 21 -> 35;
               case 22 -> 57;
               case 23 -> 32;
               case 24 -> 33;
               case 25 -> 17;
               case 26 -> 28;
               case 27 -> 15;
               case 28 -> 30;
               case 29 -> 59;
               case 30 -> 48;
               case 31 -> 53;
               case 32 -> 43;
               case 33 -> 49;
               case 34 -> 24;
               case 35 -> 18;
               case 36 -> 22;
               case 37 -> 54;
               case 38 -> 16;
               case 39 -> 4;
               case 40 -> 34;
               case 41 -> 7;
               case 42 -> 39;
               case 43 -> 56;
               case 44 -> 37;
               case 45 -> 31;
               case 46 -> 60;
               case 47 -> 1;
               case 48 -> 5;
               case 49 -> 3;
               case 50 -> 23;
               case 51 -> 45;
               case 52 -> 26;
               case 53 -> 36;
               case 54 -> 29;
               case 55 -> 58;
               case 56 -> 42;
               case 57 -> 14;
               case 58 -> 62;
               case 59 -> 11;
               case 60 -> 44;
               case 61 -> 6;
               case 62 -> 0;
               default -> 40;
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
      0EamhOBKO53b7FTInsEKAyYgGGs1ndX2QqsiesT60uJawO4khwrKtVpAJczxbf1xb9KFfXAnXjgyrkilgORYZDqRlXryxl2MO param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 12803
      // 004: ldc2_w 6408892404775046964
      // 007: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 00a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: ixor
      // 00e: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 011: sipush 11435
      // 014: ldc2_w 5545406801247228343
      // 017: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 01a: iand
      // 01b: iushr
      // 01c: sipush 10383
      // 01f: ldc2_w 995743887540344200
      // 022: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 025: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 028: ixor
      // 029: sipush 5495
      // 02c: ldc2_w 2775288215951927388
      // 02f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 032: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 035: sipush 5867
      // 038: ldc2_w 1534742088250682364
      // 03b: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 03e: iand
      // 03f: isub
      // 040: ishl
      // 041: ior
      // 042: ldc2_w 4987324161814289
      // 045: invokedynamic $ (Ljava/lang/Object;IJ)Lnet/minecraft/entity/player/PlayerEntity; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 2
      // 04b: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 04e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 051: ldc2_w 9067076171243643
      // 054: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 3
      // 05a: aload 3
      // 05b: ifnull 082
      // 05e: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 061: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 064: aload 3
      // 065: ldc2_w 5879733685090411
      // 068: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w 5666999611959665
      // 070: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: instanceof net/minecraft/item/RangedWeaponItem
      // 078: ifne 087
      // 07b: goto 082
      // 07e: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 081: athrow
      // 082: return
      // 083: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 086: athrow
      // 087: aload 2
      // 088: ifnull 225
      // 08b: aload 0
      // 08c: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 08f: bipush -1
      // 090: if_icmpeq 0c8
      // 093: goto 09a
      // 096: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 099: athrow
      // 09a: aload 0
      // 09b: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 09e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0a1: ldc2_w 7230746693316474
      // 0a4: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 0
      // 0aa: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 0ad: ldc2_w 4380610031374551
      // 0b0: invokedynamic $ (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 2
      // 0b6: ldc2_w 4519232410662759
      // 0b9: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifgt 225
      // 0c1: goto 0c8
      // 0c4: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c7: athrow
      // 0c8: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0cb: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ce: ldc2_w 7230746693316474
      // 0d1: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 5225762534981381
      // 0d9: invokedynamic $ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: istore 4
      // 0e0: iload 4
      // 0e2: bipush 1
      // 0e3: iadd
      // 0e4: sipush 30571
      // 0e7: ldc2_w 8736172530542250533
      // 0ea: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0ed: sipush 12987
      // 0f0: ldc2_w 8707392397132648325
      // 0f3: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0f6: sipush 30209
      // 0f9: ldc2_w 2846121221561617195
      // 0fc: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0ff: iand
      // 100: iushr
      // 101: sipush 12548
      // 104: ldc2_w 4492206708874300473
      // 107: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 10a: sipush 5495
      // 10d: ldc2_w 2775288215951927388
      // 110: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 113: sipush 13271
      // 116: ldc2_w 8727724688735751898
      // 119: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 11c: sipush 30209
      // 11f: ldc2_w 2846121221561617195
      // 122: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 125: iand
      // 126: isub
      // 127: ishl
      // 128: ior
      // 129: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12c: ixor
      // 12d: irem
      // 12e: sipush 5771
      // 131: ldc2_w 5811363783570350980
      // 134: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.c (IJ)J
      // 137: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13a: sipush 13740
      // 13d: ldc2_w 2115770605300631683
      // 140: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 143: iand
      // 144: i2l
      // 145: lsub
      // 146: l2i
      // 147: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 14a: sipush 5490
      // 14d: ldc2_w 6459362583364888690
      // 150: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 153: iushr
      // 154: sipush 13740
      // 157: ldc2_w 2115770605300631683
      // 15a: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 15d: iand
      // 15e: sipush 13740
      // 161: ldc2_w 2115770605300631683
      // 164: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 167: iand
      // 168: ixor
      // 169: sipush 5490
      // 16c: ldc2_w 6459362583364888690
      // 16f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 172: ishl
      // 173: sipush 432
      // 176: ldc2_w 4384156941403223219
      // 179: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.c (IJ)J
      // 17c: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17f: sipush 5490
      // 182: ldc2_w 6459362583364888690
      // 185: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 188: iushr
      // 189: sipush 13740
      // 18c: ldc2_w 2115770605300631683
      // 18f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 192: iand
      // 193: i2l
      // 194: lsub
      // 195: l2i
      // 196: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 199: sipush 13740
      // 19c: ldc2_w 2115770605300631683
      // 19f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1a2: iand
      // 1a3: sipush 13740
      // 1a6: ldc2_w 2115770605300631683
      // 1a9: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1ac: iand
      // 1ad: ixor
      // 1ae: ior
      // 1af: ldc2_w 5121474399659913
      // 1b2: invokedynamic M (IIJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: getstatic net/minecraft/network/packet/c2s/play/PlayerActionC2SPacket$Action.field_12974 Lnet/minecraft/network/packet/c2s/play/PlayerActionC2SPacket$Action;
      // 1ba: getstatic net/minecraft/util/math/BlockPos.field_10980 Lnet/minecraft/util/math/BlockPos;
      // 1bd: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 1c0: ldc2_w 5944805433255213
      // 1c3: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: iload 4
      // 1ca: sipush 12039
      // 1cd: ldc2_w 8120311814292492865
      // 1d0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1d3: sipush 13271
      // 1d6: ldc2_w 8727724688735751898
      // 1d9: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1dc: sipush 30209
      // 1df: ldc2_w 2846121221561617195
      // 1e2: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1e5: iand
      // 1e6: iushr
      // 1e7: sipush 9648
      // 1ea: ldc2_w 7939832486280747164
      // 1ed: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1f0: sipush 5495
      // 1f3: ldc2_w 2775288215951927388
      // 1f6: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1f9: sipush 13271
      // 1fc: ldc2_w 8727724688735751898
      // 1ff: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 202: sipush 30209
      // 205: ldc2_w 2846121221561617195
      // 208: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 20b: iand
      // 20c: isub
      // 20d: ishl
      // 20e: ior
      // 20f: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 212: ixor
      // 213: ldc2_w 5121474399659913
      // 216: invokedynamic M (IIJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: aload 1
      // 21c: ldc2_w 8276052629456587
      // 21f: invokedynamic $ (Ljava/lang/Object;J)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: return
      // 225: aload 0
      // 226: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$hobTmoQtpaoxzhRZAkgDfMGN7LbveJl22z3WJxYt0MFPM8P9jz5vFEr13dwFaKRLhN9FQvF5i2hEGua3EGQHFwsGY928YUYzS Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 229: sipush 21318
      // 22c: ldc2_w 5177724031621637702
      // 22f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.c (IJ)J
      // 232: sipush 31183
      // 235: ldc2_w 6053244998783665373
      // 238: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 23b: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23e: ixor
      // 23f: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 242: sipush 5867
      // 245: ldc2_w 1534742088250682364
      // 248: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 24b: iand
      // 24c: iushr
      // 24d: sipush 15490
      // 250: ldc2_w 3044161600302924202
      // 253: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 256: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 259: ixor
      // 25a: sipush 5495
      // 25d: ldc2_w 2775288215951927388
      // 260: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 263: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 266: sipush 5867
      // 269: ldc2_w 1534742088250682364
      // 26c: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 26f: iand
      // 270: isub
      // 271: ishl
      // 272: ior
      // 273: ldc2_w 9319038726659371
      // 276: invokedynamic $ (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: ifne 283
      // 27e: return
      // 27f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 282: athrow
      // 283: bipush 0
      // 284: istore 4
      // 286: iload 4
      // 288: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 28b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 28e: ldc2_w 7230746693316474
      // 291: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: ldc2_w 4746850908037696
      // 299: invokedynamic $ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: if_icmpge 53f
      // 2a1: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2a4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2a7: ldc2_w 7230746693316474
      // 2aa: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: iload 4
      // 2b1: ldc2_w 4380610031374551
      // 2b4: invokedynamic $ (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: astore 5
      // 2bb: aload 5
      // 2bd: ldc2_w 5666999611959665
      // 2c0: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: instanceof net/minecraft/item/ArrowItem
      // 2c8: ifne 2d2
      // 2cb: goto 539
      // 2ce: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2d1: athrow
      // 2d2: iload 4
      // 2d4: aload 0
      // 2d5: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 2d8: if_icmpeq 4c1
      // 2db: iload 4
      // 2dd: istore 6
      // 2df: aload 0
      // 2e0: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$hobTmoQtpaoxzhRZAkgDfMGN7LbveJl22z3WJxYt0MFPM8P9jz5vFEr13dwFaKRLhN9FQvF5i2hEGua3EGQHFwsGY928YUYzS Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 2e3: sipush 8273
      // 2e6: ldc2_w 3627341858398133593
      // 2e9: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 2ec: sipush 13740
      // 2ef: ldc2_w 2115770605300631683
      // 2f2: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 2f5: iand
      // 2f6: sipush 5490
      // 2f9: ldc2_w 6459362583364888690
      // 2fc: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 2ff: ishl
      // 300: sipush 26918
      // 303: ldc2_w 2276331001650746384
      // 306: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 309: sipush 5490
      // 30c: ldc2_w 6459362583364888690
      // 30f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 312: iushr
      // 313: sipush 13740
      // 316: ldc2_w 2115770605300631683
      // 319: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 31c: iand
      // 31d: ior
      // 31e: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 321: bipush -1
      // 322: ixor
      // 323: sipush 13740
      // 326: ldc2_w 2115770605300631683
      // 329: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 32c: iand
      // 32d: isub
      // 32e: bipush -1
      // 32f: ixor
      // 330: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 333: sipush 5490
      // 336: ldc2_w 6459362583364888690
      // 339: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 33c: iushr
      // 33d: sipush 13740
      // 340: ldc2_w 2115770605300631683
      // 343: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 346: iand
      // 347: ixor
      // 348: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34b: sipush 13740
      // 34e: ldc2_w 2115770605300631683
      // 351: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 354: iand
      // 355: isub
      // 356: ldc2_w 6900042174425984
      // 359: invokedynamic $ (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 361: bipush 1
      // 362: sipush 12106
      // 365: ldc2_w 803598433684345349
      // 368: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 36b: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 36e: bipush 2
      // 36f: ishl
      // 370: ixor
      // 371: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 374: bipush 1
      // 375: iushr
      // 376: ixor
      // 377: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 37a: bipush 1
      // 37b: ishl
      // 37c: ixor
      // 37d: ldc2_w 7062761365194695
      // 380: invokedynamic $ (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 388: aload 0
      // 389: iload 6
      // 38b: invokedynamic run (Lme/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm (I)V, ()V ]
      // 390: sipush 30852
      // 393: ldc2_w 8037322876348730758
      // 396: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.c (IJ)J
      // 399: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39c: sipush 5490
      // 39f: ldc2_w 6459362583364888690
      // 3a2: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3a5: iushr
      // 3a6: sipush 13740
      // 3a9: ldc2_w 2115770605300631683
      // 3ac: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3af: iand
      // 3b0: i2l
      // 3b1: lsub
      // 3b2: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3b5: sipush 13740
      // 3b8: ldc2_w 2115770605300631683
      // 3bb: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3be: iand
      // 3bf: i2l
      // 3c0: lsub
      // 3c1: l2i
      // 3c2: sipush 13740
      // 3c5: ldc2_w 2115770605300631683
      // 3c8: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3cb: iand
      // 3cc: sipush 5490
      // 3cf: ldc2_w 6459362583364888690
      // 3d2: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3d5: ishl
      // 3d6: sipush 15298
      // 3d9: ldc2_w 1611422476893015754
      // 3dc: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.c (IJ)J
      // 3df: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3e2: sipush 5490
      // 3e5: ldc2_w 6459362583364888690
      // 3e8: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3eb: iushr
      // 3ec: sipush 13740
      // 3ef: ldc2_w 2115770605300631683
      // 3f2: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 3f5: iand
      // 3f6: i2l
      // 3f7: lsub
      // 3f8: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3fb: sipush 13740
      // 3fe: ldc2_w 2115770605300631683
      // 401: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 404: iand
      // 405: i2l
      // 406: ladd
      // 407: l2i
      // 408: sipush 13740
      // 40b: ldc2_w 2115770605300631683
      // 40e: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 411: iand
      // 412: ior
      // 413: ldc2_w 6379749035038090
      // 416: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 41e: bipush 0
      // 41f: sipush 5790
      // 422: ldc2_w 6520073275301751696
      // 425: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 428: sipush 8229
      // 42b: ldc2_w 4687317119252749589
      // 42e: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 431: iushr
      // 432: sipush 28046
      // 435: ldc2_w 1970864731289948333
      // 438: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 43b: sipush 19178
      // 43e: ldc2_w 9053848731938043818
      // 441: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 444: ishl
      // 445: ior
      // 446: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 449: ixor
      // 44a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 44d: sipush 13740
      // 450: ldc2_w 2115770605300631683
      // 453: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 456: iand
      // 457: isub
      // 458: sipush 30209
      // 45b: ldc2_w 2846121221561617195
      // 45e: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 461: ishl
      // 462: sipush 28046
      // 465: ldc2_w 1970864731289948333
      // 468: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 46b: sipush 8229
      // 46e: ldc2_w 4687317119252749589
      // 471: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 474: iushr
      // 475: sipush 28046
      // 478: ldc2_w 1970864731289948333
      // 47b: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 47e: sipush 19178
      // 481: ldc2_w 9053848731938043818
      // 484: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 487: ishl
      // 488: ior
      // 489: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 48c: ixor
      // 48d: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 490: sipush 13740
      // 493: ldc2_w 2115770605300631683
      // 496: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 499: iand
      // 49a: isub
      // 49b: sipush 29337
      // 49e: ldc2_w 5235152173835653014
      // 4a1: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 4a4: iushr
      // 4a5: ior
      // 4a6: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4a9: sipush 1795
      // 4ac: ldc2_w 1253078782683249176
      // 4af: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 4b2: ishl
      // 4b3: ixor
      // 4b4: ldc2_w 7062761365194695
      // 4b7: invokedynamic $ (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: aload 0
      // 4bd: bipush -1
      // 4be: putfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 4c1: aload 0
      // 4c2: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$tjVXruidF8mVgvFMEDMbb2tIr8LspqOlkbXh30VKaLowrSxCpWSLRM5fKMgi0KQwobNmTfZS9WyBNJ7HCFOt2jtd1qdDt4RzN Lnet/minecraft/potion/Potion;
      // 4c5: ifnonnull 4cf
      // 4c8: goto 53f
      // 4cb: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4ce: athrow
      // 4cf: aload 0
      // 4d0: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$tjVXruidF8mVgvFMEDMbb2tIr8LspqOlkbXh30VKaLowrSxCpWSLRM5fKMgi0KQwobNmTfZS9WyBNJ7HCFOt2jtd1qdDt4RzN Lnet/minecraft/potion/Potion;
      // 4d3: ldc2_w 5449115464212039
      // 4d6: invokedynamic $ (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: ldc2_w 5141268742588067
      // 4de: invokedynamic $ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: astore 6
      // 4e5: aload 6
      // 4e7: ldc2_w 7850809269702971
      // 4ea: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ef: ifeq 536
      // 4f2: aload 6
      // 4f4: ldc2_w 5819007333082785
      // 4f7: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: checkcast net/minecraft/entity/effect/StatusEffectInstance
      // 4ff: astore 7
      // 501: aload 0
      // 502: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$onSS7hVuFDgAI40A0uRmYIBADwRJ4iPrSgHDMS0ohVVmykHaW795wBdFMUME0ub0FLL9hvamTdmD4R9BxI31dJ9jbJexzT61m Ljava/util/Map;
      // 505: aload 7
      // 507: ldc2_w 5509728231610751
      // 50a: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/registry/entry/RegistryEntry; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: ldc2_w 4309073925382695
      // 512: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: checkcast net/minecraft/entity/effect/StatusEffect
      // 51a: ldc2_w 8171324845203990
      // 51d: invokedynamic M (J)J bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: ldc2_w 7762124645352903
      // 525: invokedynamic M (JJ)Ljava/lang/Long; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: ldc2_w 6538839188760175
      // 52d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: pop
      // 533: goto 4e5
      // 536: goto 53f
      // 539: iinc 4 1
      // 53c: goto 286
      // 53f: return
   }

   public int m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ItemStack param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 5666999611959665
      // 004: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: instanceof net/minecraft/item/ArrowItem
      // 00c: ifeq 01d
      // 00f: aload 2
      // 010: instanceof net/minecraft/entity/player/PlayerEntity
      // 013: ifne 023
      // 016: goto 01d
      // 019: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01c: athrow
      // 01d: bipush -1
      // 01e: ireturn
      // 01f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 022: athrow
      // 023: aload 2
      // 024: checkcast net/minecraft/entity/player/PlayerEntity
      // 027: astore 3
      // 028: aload 1
      // 029: ldc2_w 5331660028843897
      // 02c: invokedynamic M (Ljava/lang/Object;J)Lnet/minecraft/potion/Potion; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: astore 4
      // 033: aload 3
      // 034: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 037: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 03a: if_acmpeq 0ec
      // 03d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc Lme/mioclient/m$$j2f8vu1awiTGKgV0DJAG0OyTzrWXjLie1ydEVXAErj9BVh0ILFvM6LNz97RAuawERF6jJoPGivYeckd1AeqwYtPzcF3I7Kn0K;
      // 040: aload 3
      // 041: sipush 20629
      // 044: ldc2_w 7686796427683540393
      // 047: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 04a: bipush 5
      // 04b: iushr
      // 04c: sipush 7266
      // 04f: ldc2_w 3734638122055917924
      // 052: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 055: sipush 2407
      // 058: ldc2_w 7275280696969819201
      // 05b: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 05e: ishl
      // 05f: ior
      // 060: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 063: sipush 30209
      // 066: ldc2_w 2846121221561617195
      // 069: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 06c: ishl
      // 06d: ixor
      // 06e: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 071: sipush 13740
      // 074: ldc2_w 2115770605300631683
      // 077: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 07a: iand
      // 07b: isub
      // 07c: sipush 25962
      // 07f: ldc2_w 838961516261578866
      // 082: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 085: iushr
      // 086: sipush 7266
      // 089: ldc2_w 3734638122055917924
      // 08c: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 08f: bipush 5
      // 090: iushr
      // 091: sipush 7266
      // 094: ldc2_w 3734638122055917924
      // 097: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 09a: sipush 22840
      // 09d: ldc2_w 7119476184709014537
      // 0a0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0a3: ishl
      // 0a4: ior
      // 0a5: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a8: sipush 30209
      // 0ab: ldc2_w 2846121221561617195
      // 0ae: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0b1: ishl
      // 0b2: ixor
      // 0b3: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0b6: sipush 13740
      // 0b9: ldc2_w 2115770605300631683
      // 0bc: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0bf: iand
      // 0c0: isub
      // 0c1: sipush 12475
      // 0c4: ldc2_w 6545922095706918334
      // 0c7: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0ca: ishl
      // 0cb: ior
      // 0cc: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0cf: sipush 5490
      // 0d2: ldc2_w 6459362583364888690
      // 0d5: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0d8: iushr
      // 0d9: ixor
      // 0da: ldc2_w 5012629022448887
      // 0dd: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ifeq 0f4
      // 0e5: goto 0ec
      // 0e8: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0eb: athrow
      // 0ec: bipush 1
      // 0ed: goto 0f5
      // 0f0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f3: athrow
      // 0f4: bipush 0
      // 0f5: istore 5
      // 0f7: bipush 0
      // 0f8: istore 6
      // 0fa: aload 4
      // 0fc: ldc2_w 5449115464212039
      // 0ff: invokedynamic $ (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w 8710426055652593
      // 107: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ifeq 126
      // 10f: iload 5
      // 111: ifeq 123
      // 114: goto 11b
      // 117: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 11a: athrow
      // 11b: bipush -1
      // 11c: goto 124
      // 11f: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 122: athrow
      // 123: bipush 1
      // 124: istore 6
      // 126: aload 4
      // 128: ldc2_w 5449115464212039
      // 12b: invokedynamic $ (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w 5141268742588067
      // 133: invokedynamic $ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: astore 7
      // 13a: aload 7
      // 13c: ldc2_w 7850809269702971
      // 13f: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ifeq 2e5
      // 147: aload 7
      // 149: ldc2_w 5819007333082785
      // 14c: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: checkcast net/minecraft/entity/effect/StatusEffectInstance
      // 154: astore 8
      // 156: aload 8
      // 158: ldc2_w 5509728231610751
      // 15b: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/registry/entry/RegistryEntry; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: astore 9
      // 162: aload 3
      // 163: aload 9
      // 165: ldc2_w 7483668983738244
      // 168: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: istore 10
      // 16f: iload 10
      // 171: ifeq 253
      // 174: aload 3
      // 175: aload 9
      // 177: ldc2_w 6115049103778224
      // 17a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/entity/effect/StatusEffectInstance; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: astore 11
      // 181: aload 11
      // 183: checkcast me/mioclient/m$$oVmiiCFr6u7QXJ0RuVoXFbTs2ijeW5BdxFF0rPLBgoZ6eAvbjBRKJP47q08yik5JvhMqsETskETWWaRgfy7quFHhECiTyu4FG
      // 186: ldc2_w 6996815085491850
      // 189: invokedynamic $ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: fstore 12
      // 190: fload 12
      // 192: sipush 12733
      // 195: ldc2_w 4470519856808742133
      // 198: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 19b: sipush 30209
      // 19e: ldc2_w 2846121221561617195
      // 1a1: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1a4: iushr
      // 1a5: sipush 12885
      // 1a8: ldc2_w 2090080221439905648
      // 1ab: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1ae: sipush 29337
      // 1b1: ldc2_w 5235152173835653014
      // 1b4: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1b7: ishl
      // 1b8: ior
      // 1b9: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1bc: bipush 3
      // 1bd: ishl
      // 1be: ixor
      // 1bf: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c2: sipush 13740
      // 1c5: ldc2_w 2115770605300631683
      // 1c8: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1cb: iand
      // 1cc: isub
      // 1cd: sipush 18615
      // 1d0: ldc2_w 2096278543442851314
      // 1d3: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1d6: iushr
      // 1d7: sipush 12885
      // 1da: ldc2_w 2090080221439905648
      // 1dd: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1e0: sipush 30209
      // 1e3: ldc2_w 2846121221561617195
      // 1e6: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1e9: iushr
      // 1ea: sipush 12885
      // 1ed: ldc2_w 2090080221439905648
      // 1f0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1f3: sipush 29337
      // 1f6: ldc2_w 5235152173835653014
      // 1f9: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1fc: ishl
      // 1fd: ior
      // 1fe: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 201: bipush 3
      // 202: ishl
      // 203: ixor
      // 204: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 207: sipush 13740
      // 20a: ldc2_w 2115770605300631683
      // 20d: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 210: iand
      // 211: isub
      // 212: sipush 28128
      // 215: ldc2_w 5391365155678228644
      // 218: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 21b: ishl
      // 21c: ior
      // 21d: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 220: sipush 1795
      // 223: ldc2_w 1253078782683249176
      // 226: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 229: iushr
      // 22a: ixor
      // 22b: ldc2_w 6046695582569630
      // 22e: invokedynamic M (IJ)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: fmul
      // 234: aload 0
      // 235: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$4rm9B0VAKEnCSNQUGl8bW5qeVPcWTJIRqjeM9LDobSmI2c8FtlYmEvdmGQPNPRUtPFWL8fbVubmcbi4ZxoDQjjO7ejwfPTeta Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 238: ldc2_w 8541095149151890
      // 23b: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: checkcast java/lang/Integer
      // 243: ldc2_w 6866481774408017
      // 246: invokedynamic $ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: i2f
      // 24c: fcmpg
      // 24d: ifge 253
      // 250: bipush 0
      // 251: istore 10
      // 253: iload 10
      // 255: ifne 13a
      // 258: aload 0
      // 259: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$onSS7hVuFDgAI40A0uRmYIBADwRJ4iPrSgHDMS0ohVVmykHaW795wBdFMUME0ub0FLL9hvamTdmD4R9BxI31dJ9jbJexzT61m Ljava/util/Map;
      // 25c: aload 9
      // 25e: ldc2_w 4309073925382695
      // 261: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w 6776595846550383
      // 269: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ifeq 278
      // 271: goto 13a
      // 274: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 277: athrow
      // 278: aload 9
      // 27a: ldc2_w 4309073925382695
      // 27d: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: checkcast net/minecraft/entity/effect/StatusEffect
      // 285: astore 11
      // 287: aload 11
      // 289: ldc2_w 9209677527235993
      // 28c: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ifne 2a5
      // 294: aload 8
      // 296: ldc2_w 8121204422856983
      // 299: invokedynamic $ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: goto 2a6
      // 2a1: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2a4: athrow
      // 2a5: bipush 0
      // 2a6: bipush 1
      // 2a7: iadd
      // 2a8: istore 12
      // 2aa: aload 0
      // 2ab: aload 9
      // 2ad: sipush 26843
      // 2b0: ldc2_w 1223642695384929787
      // 2b3: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 2b6: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b9: bipush 2
      // 2ba: ishl
      // 2bb: ixor
      // 2bc: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2bf: bipush 1
      // 2c0: iushr
      // 2c1: ixor
      // 2c2: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c5: bipush 1
      // 2c6: ishl
      // 2c7: ixor
      // 2c8: ldc2_w 4620795780482873
      // 2cb: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: iload 5
      // 2d2: if_icmpeq 2db
      // 2d5: iload 12
      // 2d7: bipush -1
      // 2d8: imul
      // 2d9: istore 12
      // 2db: iload 6
      // 2dd: iload 12
      // 2df: iadd
      // 2e0: istore 6
      // 2e2: goto 13a
      // 2e5: iload 6
      // 2e7: ireturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$44qo7JXnr8AsUsi2K70pRRJVNOMwN3A94wlHseHq6THgqFgHbLqAJOREab8C9XJYgq0gFpRT3ab3D6G1K3Rg8Q9hJjEOWUhhm Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 04: ldc2_w 8541095149151890
      // 07: invokedynamic $ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c: checkcast java/lang/Boolean
      // 0f: ldc2_w 9127750052652132
      // 12: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ifeq 8e
      // 1a: aload 0
      // 1b: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 1e: bipush -1
      // 1f: if_icmpeq 5c
      // 22: goto 29
      // 25: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 28: athrow
      // 29: aload 0
      // 2a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 30: ldc2_w 7230746693316474
      // 33: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 0
      // 39: getfield me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q I
      // 3c: ldc2_w 4380610031374551
      // 3f: invokedynamic $ (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 47: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4a: ldc2_w 4519232410662759
      // 4d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ifgt 6a
      // 55: goto 5c
      // 58: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5b: athrow
      // 5c: aload 0
      // 5d: ldc2_w 4445266681653365
      // 60: invokedynamic $ (Ljava/lang/Object;J)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: return
      // 66: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 69: athrow
      // 6a: aload 0
      // 6b: sipush 28228
      // 6e: ldc2_w 6443333970065265501
      // 71: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 74: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 77: bipush 2
      // 78: ishl
      // 79: ixor
      // 7a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7d: bipush 1
      // 7e: iushr
      // 7f: ixor
      // 80: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 83: bipush 1
      // 84: ishl
      // 85: ixor
      // 86: ldc2_w 9233245103303214
      // 89: invokedynamic $ (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: return
   }

   public boolean m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(RegistryEntry var1, int var2) {
      try {
         if (var1 == StatusEffects.field_5906) {
            return false;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return f<"$">((StatusEffect)f<"$">(var1, 4309073925382695L), 7356298600749199L);
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = 200
   )
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa var1
   ) {
      Object var2 = f<"$">(
         this,
         b(26938, 6591151672063726616L)
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 2
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 1,
         4987324161814289L
      );
      if (var2 == null) {
         var2 = m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724;
      }

      f<"$">(
         f<"$">(this.m$$onSS7hVuFDgAI40A0uRmYIBADwRJ4iPrSgHDMS0ohVVmykHaW795wBdFMUME0ub0FLL9hvamTdmD4R9BxI31dJ9jbJexzT61m, 6277485162876021L),
         (Predicate<Entry>)var0 -> {
            try {
               if (f<"$">((Long)f<"$">(var0, 7669812315768282L), 7264167894691488L) + c(4192, 1330435905651369326L) < f<"M">(8171324845203990L)) {
                  return true;
               }
            } catch (InvalidIdentifierException var1x) {
               throw a(var1x);
            }

            return false;
         },
         6673498167820154L
      );
      int var3 = -1;
      int var4 = -1;

      for (int var5 = 0;
         var5
            < f<"$">(
               f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 7230746693316474L),
               4746850908037696L
            );
         var5++
      ) {
         ItemStack var6 = f<"$">(
            f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 7230746693316474L),
            var5,
            4380610031374551L
         );
         int var7 = f<"$">(this, var6, var2, 4519232410662759L);

         try {
            if (var7 < 0) {
               continue;
            }
         } catch (InvalidIdentifierException var9) {
            throw a(var9);
         }

         if (var7 > var3) {
            var4 = var5;
            var3 = var7;
         }
      }

      try {
         this.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q = var4;
         if (this.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q != -1) {
            this.m$$tjVXruidF8mVgvFMEDMbb2tIr8LspqOlkbXh30VKaLowrSxCpWSLRM5fKMgi0KQwobNmTfZS9WyBNJ7HCFOt2jtd1qdDt4RzN = f<"M">(
               f<"$">(
                  f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 7230746693316474L),
                  this.m$$X6RVezScBAlmrFufHEgtjcJHrQCk5s1S9Y6V8XaHhwhjFZDcKYy8XZTf7iNhZ8vOXXe4TkH2QdqcRm1RhfHNxKWn3znIKfH0Q,
                  4380610031374551L
               ),
               5331660028843897L
            );
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }
   }

   public PlayerEntity m$$p3UZFSGDAEkQYIQdZkoLX8zOAEPoQZ9eh2zTfIoID2wReKPEyzEVTn1PfoswmO7e7shBb3i6X4HREKQKmVg5NGO6WLCopiOGe(int var1) {
      try {
         if (f<"$">(
            (Boolean)f<"$">(this.m$$44qo7JXnr8AsUsi2K70pRRJVNOMwN3A94wlHseHq6THgqFgHbLqAJOREab8C9XJYgq0gFpRT3ab3D6G1K3Rg8Q9hJjEOWUhhm, 8541095149151890L),
            9127750052652132L
         )) {
            return m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724;
         }
      } catch (InvalidIdentifierException var12) {
         throw a(var12);
      }

      try {
         if (f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 8066883378693762L)
            < f<"M">(
               f<"M">(
                     (
                           (f<"M">(b(6019, 3976604226512284360L), 5378526263263774L) ^ var1 - b(10531, 4580823980337058840L)) + b(188, 4984315862499720616L)
                                 << b(593, 387739257029984066L)
                              | (f<"M">(b(5889, 2917648053558503995L), 5378526263263774L) ^ var1 - b(9120, 59690196647665304L))
                                    + b(31683, 6110703767360046805L)
                                 >>> b(5490, 6459362583364888690L)
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           + b(23814, 8326090565942616133L),
                     8478299030573106L
                  )
                  - b(9120, 59690196647665304L),
               6046695582569630L
            )) {
            return m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724;
         }
      } catch (InvalidIdentifierException var16) {
         throw a(var16);
      }

      AbstractClientPlayerEntity var2 = null;
      double var3 = f<"M">(c(32194, 2922052894913956047L), 6131418536489306L);
      Iterator var5 = f<"$">(
         f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687, 8379484467977040L),
         5141268742588067L
      );

      while (f<"$">(var5, 7850809269702971L)) {
         AbstractClientPlayerEntity var6 = (AbstractClientPlayerEntity)f<"$">(var5, 5819007333082785L);

         try {
            if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724 == var6) {
               continue;
            }
         } catch (InvalidIdentifierException var15) {
            throw a(var15);
         }

         try {
            if (f<"$">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc,
               var6,
               (
                     (
                           (
                                       b(3960, 2475165701718241897L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             << 1
                                    )
                                    + var1
                                 >>> b(15282, 4021632941083805333L)
                              | (
                                       b(19025, 8017054883577673555L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             << 1
                                    )
                                    + var1
                                 << b(20046, 4077682550707729164L)
                        )
                        ^ var1 >>> 4
                  )
                  - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               5012629022448887L
            )) {
               continue;
            }
         } catch (InvalidIdentifierException var14) {
            throw a(var14);
         }

         float[] var7 = f<"M">(
            var6,
            (
                  b(15018, 5829267109113874413L)
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & ~var1
                        )
                     ^ ~var1
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & var1
               ),
            7954513308818101L
         );
         float var8 = f<"M">(
               f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 6697364931714383L),
               var7[0],
               4811589789257689L
            )
            - f<"$">(f<"$">(var6, f<"$">(var6, 6408533052271810L), 8978767915322905L), 8310736550192183L)
               * f<"M">(
                  (int)(
                     c(31406, 1147933577010515874L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           << b(9080, 6659707727728631373L)
                        ^ var1 >>> b(1795, 1253078782683249176L)
                  ),
                  6046695582569630L
               );
         float var9 = f<"M">(
               f<"$">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 8066883378693762L),
               var7[1],
               4811589789257689L
            )
            - f<"$">(f<"$">(var6, f<"$">(var6, 6408533052271810L), 8978767915322905L), 7109437611541842L)
               * f<"M">(
                  (int)(
                     c(17943, 1177970196321776413L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           << b(1795, 1253078782683249176L)
                        ^ var1 >>> b(1795, 1253078782683249176L)
                  ),
                  6046695582569630L
               );
         if (!(
            var8
               > f<"$">(
                  (Float)f<"$">(this.m$$rDnxreHYR9C2l0QiLuqqMa9PSexvZuWaNyjdWU0rblaV460kpizMEdj80wvFevgGvwqdXL75LGWlwRJTXbS0ZDJCTgUcPXxkn, 8541095149151890L),
                  4924751089856458L
               )
         )) {
            try {
               if (var9
                  > f<"$">(
                     (Float)f<"$">(this.m$$rDnxreHYR9C2l0QiLuqqMa9PSexvZuWaNyjdWU0rblaV460kpizMEdj80wvFevgGvwqdXL75LGWlwRJTXbS0ZDJCTgUcPXxkn, 8541095149151890L),
                     4924751089856458L
                  )) {
                  continue;
               }
            } catch (InvalidIdentifierException var13) {
               throw a(var13);
            }

            double var10 = f<"M">(var8, var9, 8757887482159707L);
            if (var10 < var3) {
               var2 = var6;
               var3 = var10;
            }
         }
      }

      return var2;
   }

   public void m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 006: ldc2_w 7230746693316474
      // 009: invokedynamic $ (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ldc2_w 5225762534981381
      // 011: invokedynamic $ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: istore 2
      // 017: getstatic net/minecraft/item/Items.field_8102 Lnet/minecraft/item/Item;
      // 01a: sipush 29135
      // 01d: ldc2_w 4329110194061741190
      // 020: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 023: ldc2_w 5378526263263774
      // 026: invokedynamic M (IJ)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: iload 1
      // 02c: sipush 9120
      // 02f: ldc2_w 59690196647665304
      // 032: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 035: isub
      // 036: ixor
      // 037: sipush 31683
      // 03a: ldc2_w 6110703767360046805
      // 03d: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 040: iadd
      // 041: sipush 5490
      // 044: ldc2_w 6459362583364888690
      // 047: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 04a: ishl
      // 04b: sipush 11670
      // 04e: ldc2_w 7755367012885221594
      // 051: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 054: ldc2_w 5378526263263774
      // 057: invokedynamic M (IJ)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iload 1
      // 05d: sipush 9120
      // 060: ldc2_w 59690196647665304
      // 063: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 066: isub
      // 067: ixor
      // 068: sipush 31683
      // 06b: ldc2_w 6110703767360046805
      // 06e: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 071: iadd
      // 072: sipush 5490
      // 075: ldc2_w 6459362583364888690
      // 078: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 07b: iushr
      // 07c: ior
      // 07d: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 080: sipush 24292
      // 083: ldc2_w 1911560185223979973
      // 086: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 089: iadd
      // 08a: ixor
      // 08b: ldc2_w 8478299030573106
      // 08e: invokedynamic M (IJ)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: sipush 9120
      // 096: ldc2_w 59690196647665304
      // 099: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 09c: isub
      // 09d: ldc2_w 7447334229680828
      // 0a0: invokedynamic M (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: istore 3
      // 0a6: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ac: ldc2_w 8066883378693762
      // 0af: invokedynamic $ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: fstore 4
      // 0b6: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 0b9: sipush 4771
      // 0bc: ldc2_w 4554417089970204576
      // 0bf: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0c2: iload 1
      // 0c3: bipush 1
      // 0c4: iadd
      // 0c5: ixor
      // 0c6: sipush 356
      // 0c9: ldc2_w 1137996299432852517
      // 0cc: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0cf: iadd
      // 0d0: sipush 356
      // 0d3: ldc2_w 1137996299432852517
      // 0d6: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0d9: iushr
      // 0da: sipush 29564
      // 0dd: ldc2_w 524523859769462344
      // 0e0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0e3: iload 1
      // 0e4: bipush 1
      // 0e5: iadd
      // 0e6: ixor
      // 0e7: sipush 356
      // 0ea: ldc2_w 1137996299432852517
      // 0ed: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0f0: iadd
      // 0f1: sipush 18885
      // 0f4: ldc2_w 1424428463870686415
      // 0f7: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 0fa: sipush 356
      // 0fd: ldc2_w 1137996299432852517
      // 100: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 103: isub
      // 104: ishl
      // 105: ior
      // 106: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 109: ixor
      // 10a: bipush 1
      // 10b: isub
      // 10c: newarray 6
      // 10e: dup
      // 10f: bipush 0
      // 110: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 113: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 116: ldc2_w 6697364931714383
      // 119: invokedynamic $ (Ljava/lang/Object;J)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: fastore
      // 11f: dup
      // 120: bipush 1
      // 121: sipush 21311
      // 124: ldc2_w 7047649701718732340
      // 127: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 12a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12d: bipush 2
      // 12e: ishl
      // 12f: ixor
      // 130: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 133: bipush -1
      // 134: ixor
      // 135: iload 1
      // 136: ior
      // 137: isub
      // 138: iload 1
      // 139: bipush 1
      // 13a: iushr
      // 13b: ixor
      // 13c: ldc2_w 6046695582569630
      // 13f: invokedynamic M (IJ)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: fastore
      // 145: sipush 2844
      // 148: ldc2_w 1381297510316340773
      // 14b: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 14e: sipush 3969
      // 151: ldc2_w 7410929674888999599
      // 154: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 157: ixor
      // 158: bipush 5
      // 159: iushr
      // 15a: sipush 17870
      // 15d: ldc2_w 3372279708299180164
      // 160: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 163: sipush 23800
      // 166: ldc2_w 7497191153887584738
      // 169: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 16c: ixor
      // 16d: sipush 22840
      // 170: ldc2_w 7119476184709014537
      // 173: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 176: ishl
      // 177: ior
      // 178: iload 1
      // 179: bipush 3
      // 17a: iand
      // 17b: iadd
      // 17c: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17f: bipush 2
      // 180: sipush 1795
      // 183: ldc2_w 1253078782683249176
      // 186: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 189: ishl
      // 18a: iand
      // 18b: ixor
      // 18c: iload 1
      // 18d: bipush 1
      // 18e: sipush 5490
      // 191: ldc2_w 6459362583364888690
      // 194: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 197: ishl
      // 198: iand
      // 199: isub
      // 19a: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19d: bipush 1
      // 19e: sipush 23584
      // 1a1: ldc2_w 7883899714994184481
      // 1a4: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1a7: ishl
      // 1a8: iand
      // 1a9: ixor
      // 1aa: ldc2_w 6548131375021931
      // 1ad: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: iload 3
      // 1b3: bipush -1
      // 1b4: if_icmpeq 1cf
      // 1b7: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1ba: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1bd: ldc2_w 4179604508950740
      // 1c0: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ifeq 1d4
      // 1c8: goto 1cf
      // 1cb: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1ce: athrow
      // 1cf: return
      // 1d0: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1d3: athrow
      // 1d4: iload 3
      // 1d5: sipush 24151
      // 1d8: ldc2_w 5231997255869047667
      // 1db: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1de: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e1: iload 1
      // 1e2: iadd
      // 1e3: ixor
      // 1e4: sipush 30209
      // 1e7: ldc2_w 2846121221561617195
      // 1ea: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1ed: iushr
      // 1ee: sipush 7543
      // 1f1: ldc2_w 180182068548853886
      // 1f4: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 1f7: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fa: iload 1
      // 1fb: iadd
      // 1fc: ixor
      // 1fd: sipush 29337
      // 200: ldc2_w 5235152173835653014
      // 203: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 206: ishl
      // 207: ior
      // 208: iload 1
      // 209: ixor
      // 20a: bipush 3
      // 20b: iushr
      // 20c: sipush 7543
      // 20f: ldc2_w 180182068548853886
      // 212: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 215: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 218: iload 1
      // 219: iadd
      // 21a: ixor
      // 21b: sipush 30209
      // 21e: ldc2_w 2846121221561617195
      // 221: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 224: iushr
      // 225: sipush 7543
      // 228: ldc2_w 180182068548853886
      // 22b: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 22e: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 231: iload 1
      // 232: iadd
      // 233: ixor
      // 234: sipush 29337
      // 237: ldc2_w 5235152173835653014
      // 23a: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 23d: ishl
      // 23e: ior
      // 23f: iload 1
      // 240: ixor
      // 241: sipush 27515
      // 244: ldc2_w 5114983932604585572
      // 247: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 24a: ishl
      // 24b: ior
      // 24c: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24f: ixor
      // 250: ldc2_w 8934430110689189
      // 253: invokedynamic M (IIJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 25b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 25e: sipush 13192
      // 261: ldc2_w 6861171816623361746
      // 264: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 267: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 26a: iload 1
      // 26b: bipush -1
      // 26c: ixor
      // 26d: iand
      // 26e: isub
      // 26f: iload 1
      // 270: bipush -1
      // 271: ixor
      // 272: ixor
      // 273: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 276: iload 1
      // 277: iand
      // 278: isub
      // 279: ldc2_w 6046695582569630
      // 27c: invokedynamic M (IJ)F bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w 7947331603059048
      // 284: invokedynamic $ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 28c: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 28f: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 292: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 295: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 298: ldc2_w 8858991276819253
      // 29b: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: pop
      // 2a1: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 2a4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 2a7: fload 4
      // 2a9: ldc2_w 7947331603059048
      // 2ac: invokedynamic $ (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$EXDE0lwSOduuX2SJxp9fAzzCO11jS0hkvyYsGQupBbGVZNxILhDiAKqDYn4gaUQKpShlkmjaVfdOCoCqNiLfPMZJnogKo7amq Ljava/util/concurrent/atomic/AtomicBoolean;
      // 2b4: ldc2_w 5722089954211544
      // 2b7: invokedynamic $ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ifne 2ff
      // 2bf: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$EXDE0lwSOduuX2SJxp9fAzzCO11jS0hkvyYsGQupBbGVZNxILhDiAKqDYn4gaUQKpShlkmjaVfdOCoCqNiLfPMZJnogKo7amq Ljava/util/concurrent/atomic/AtomicBoolean;
      // 2c2: bipush 1
      // 2c3: ldc2_w 6244722600071240
      // 2c6: invokedynamic $ (Ljava/lang/Object;ZJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$0vQbZqUtpzH4dC5ha5T4zYvR5f7CLwBqCGSXbL0fuZzrL6FO0FFeXmuzn3U6ToSea1JUghd7nBKayU5jJa31OblbR72M0JvlZ Lme/mioclient/m$$MmOWYSOFGzd7MFWj1CN4bqDL9c4u2nALecj8gf3p7DGpsvqojqfVIZWagb5fN5UnZJgQYJpebmp8YnczmCDWWyxNzohO8VRkf;
      // 2ce: aload 0
      // 2cf: iload 2
      // 2d0: invokedynamic run (Lme/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus (I)V, ()V ]
      // 2d5: sipush 5048
      // 2d8: ldc2_w 5511145865932893861
      // 2db: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.b (IJ)I
      // 2de: iload 1
      // 2df: bipush -1
      // 2e0: ixor
      // 2e1: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e4: iand
      // 2e5: iadd
      // 2e6: iload 1
      // 2e7: bipush 3
      // 2e8: iushr
      // 2e9: ixor
      // 2ea: getstatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ed: bipush 2
      // 2ee: ishl
      // 2ef: isub
      // 2f0: ldc2_w 7596286787883506
      // 2f3: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: goto 2ff
      // 2fb: invokestatic me/mioclient/m$$iJ7uNmrRD5QI50YOWLrbGAcPU0swK0ZZrfUZqQfygnbBzDV3wpAZLikgIWLyGLv0xgcVyjoFDI9C5BHbn8JCpYpxqVqofRs7J.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2fe: athrow
      // 2ff: return
   }

   public static String m$$nv8Ibkjr43twcREA0mU9Ah4SXbEbeXPaC7lHlNpEgTGtahn02qlBh6zLkwYriB5SFmRr8JNLkVdKwOFLuB6iHneGbtZj9Jc03(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-116, 53, -42, 69, 65, 90, 37, 68, -60, -60, -27, 124, 47, -69, 88};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void onEnable() {
      try {
         if (f<"$">(m$$EXDE0lwSOduuX2SJxp9fAzzCO11jS0hkvyYsGQupBbGVZNxILhDiAKqDYn4gaUQKpShlkmjaVfdOCoCqNiLfPMZJnogKo7amq, 5722089954211544L)) {
            f<"$">(this, 4445266681653365L);
         }
      } catch (InvalidIdentifierException var1) {
         throw a(var1);
      }
   }
}
