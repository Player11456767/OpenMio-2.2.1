package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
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
import java.util.Locale;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.util.InvalidIdentifierException;

public class m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8 {
   public static final String m$$1yLiiqGkahm1jp78jUr95UMLgRcgIXaCxU1eI4ZSsq8vrmB79KKlyi6EtQ45mTUOPzLuAoHU05qMu5eoDYqvStwUF9NJVoFY3;
   public static final boolean m$$JJ9h98FlsJMrwRJSZJmQNNUQnNGG7LkLK4a4VIIco5oh0WPqa7hnsENYfLCTkMeH1CKuQltRajqUVYEwRjcam3XLwuKLuheYW;
   public static final m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8 m$$VhH2OEBF3WNRPg2tWFid6kri1c7r5mjsrRnhDsvBbK0sGjRFIZx7IR721WIpHmAgquwv8jG14YX7kWq8saGPmRdvfgsMFKpMs;
   public static IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO;
   public static TextFieldWidget m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ;
   public static String text;
   public static int m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] e = new Object[115];
   public static final String[] f = new String[115];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var17 = new String[4];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"fjPYeCbm4yEOR3WqFz6V",1543288298>())
         .length();
      char var13 = 11;
      int var21 = -1;

      label70:
      while (true) {
         byte var10000 = 83;
         String var10001 = var14.substring(++var21, var21 + var13);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var45 = var10001.toCharArray();
               int var10004 = var45.length;
               int var18 = 0;
               byte var48 = var10000;
               var38 = var45;
               int var28 = var10004;
               byte var55;
               char[] var61;
               int var10006;
               if (var10004 <= 1) {
                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               } else {
                  var48 = var10000;
                  var28 = var10004;
                  if (var10004 <= var18) {
                     break label65;
                  }

                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               }

               while (true) {
                  var61[var10006] = (char)(var61[var10006] ^ var55 ^ switch (var18 % 7) {
                     case 0 -> 86;
                     case 1 -> 26;
                     case 2 -> 108;
                     case 3 -> 38;
                     case 4 -> 32;
                     case 5 -> 14;
                     default -> 121;
                  });
                  var18++;
                  if (var48 == 0) {
                     var10006 = var48;
                     var61 = var38;
                     var55 = var48;
                  } else {
                     if (var28 <= var18) {
                        break;
                     }

                     var61 = var38;
                     var55 = var48;
                     var10006 = var18;
                  }
               }
            }

            String var50 = new String(var38).intern();
            switch (var10002) {
               case 0:
                  var17[var15++] = var50;
                  if ((var21 += var13) >= var16) {
                     a = var17;
                     b = new String[4];
                     long var4 = 5576684407465104472L;
                     long[] var10 = new long[71];
                     int var7 = 0;
                     String var8;
                     int var9 = (var8 = (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"YkzGSy6PxHS7biIyTsj3",1550136510>())
                        .length();
                     byte var6 = 0;

                     label44:
                     while (true) {
                        byte var30 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var30, var6)
                           .getBytes(
                              (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"urueNJ5N7QI9pYxyzr4Q",1119631777>()
                           );
                        long[] var23 = var10;
                        int var31 = var7++;
                        long var42 = (var11[0] & 255L) << 56
                           | (var11[1] & 255L) << 48
                           | (var11[2] & 255L) << 40
                           | (var11[3] & 255L) << 32
                           | (var11[4] & 255L) << 24
                           | (var11[5] & 255L) << 16
                           | (var11[6] & 255L) << 8
                           | var11[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var60 = var42 ^ var4;
                           switch (var51) {
                              case 0:
                                 var23[var31] = var60;
                                 if (var6 >= var9) {
                                    c = var10;
                                    d = new Integer[71];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                       210, 2843159329794011052L
                                    );
                                    long var2 = 416159488730467416L;
                                    long var44 = 579356759241377099L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"k">(
                                       var0, 7633902178832374L
                                    );
                                    m$$1yLiiqGkahm1jp78jUr95UMLgRcgIXaCxU1eI4ZSsq8vrmB79KKlyi6EtQ45mTUOPzLuAoHU05qMu5eoDYqvStwUF9NJVoFY3 = a(-8592, -27634);
                                    m$$VhH2OEBF3WNRPg2tWFid6kri1c7r5mjsrRnhDsvBbK0sGjRFIZx7IR721WIpHmAgquwv8jG14YX7kWq8saGPmRdvfgsMFKpMs = new m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8();
                                    m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO = (IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF.class
                                       );
                                    text = "";
                                    m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59 = 0;
                                    m$$JJ9h98FlsJMrwRJSZJmQNNUQnNGG7LkLK4a4VIIco5oh0WPqa7hnsENYfLCTkMeH1CKuQltRajqUVYEwRjcam3XLwuKLuheYW = a<"ý">(
                                       a<"k">(7111245578544143L), a(-8591, -5338), 4382648047662167L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var23[var31] = var60;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var9 = (var8 = (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"Fg6qbolHOByyd7ub7XJH",927663319>())
                                    .length();
                                 var6 = 0;
                           }

                           byte var32 = var6;
                           var6 += 8;
                           var11 = var8.substring(var32, var6)
                              .getBytes(
                                 (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"RFXKfb23NstHjz1IhbH0",1120256022>()
                              );
                           var23 = var10;
                           var31 = var7++;
                           var42 = (var11[0] & 255L) << 56
                              | (var11[1] & 255L) << 48
                              | (var11[2] & 255L) << 40
                              | (var11[3] & 255L) << 32
                              | (var11[4] & 255L) << 24
                              | (var11[5] & 255L) << 16
                              | (var11[6] & 255L) << 8
                              | var11[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var21);
                  break;
               default:
                  var17[var15++] = var50;
                  if ((var21 += var13) < var16) {
                     var13 = var14.charAt(var21);
                     continue label70;
                  }

                  var16 = (var14 = (String).m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX<"iNXO2PpX8JpIktN25Q5W",1099768833>())
                     .length();
                  var13 = '\t';
                  var21 = -1;
            }

            var10000 = 21;
            var10001 = var14.substring(++var21, var21 + var13);
            var10002 = 0;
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
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = b(71388792069891L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(71388792069891L);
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
                     e[var2] = var17;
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
               var21 = b(71388792069891L);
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
            "me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      e[0] = "\u0007\u000f_\u007f\u0005.\u000b\u0018B2\u000e,G\fJ3\u0011&\nDJ!\na\f\u001cN?\u0017a,\u001cN?\u0017";
      e[1] = "o^\u0012'\b\u0007dQ\u0003hi\toZ\u00072";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\n]\u001f\u0002g|\u0001R\u000eM\u001ad\u0012U\u0007\u0004";
      e[4] = "p$\u000elQmn,\u0014#3wy$\u0014h";
      e[5] = "o>\u0014\u0010M\"o>\u0003LA-uu\u0003RA8r\u0004Q\u0006\u0018|";
      e[6] = "\u0000\u001cs\u0018\u0013X\u0000\u001cdD\u001fW\u001aWdZ\u001fB\u001d&1\u000eF\u0001";
      e[7] = int.class;
      f[7] = "java/lang/Integer";
      e[8] = "DzR\u001d\u0016rDzEA\u001a}^1E_\u001ahY@\u0014\u0006M*";
      e[9] = "7m|\r`\u00113p|\u001c}\u0011p\u007f3\u000bz\r*p>Va\u001a4|1\f}V\u0011{8\u001dm\flP<\fC\u0019.=\u0017\u0016z\n'";
      e[10] = "L=!\u0001\u0013<L=6]\u001f3Vv6C\u001f&Q\u0007`\u001dKe";
      e[11] = "V\u0015\u000375>X\u001cD?2%\u0015\u001d\t~h7yHd.\u0015eN@\u0014+h\u0019C\u0017h\u0012l$\t\u001dg-\u000b\u001aR>\u001c;\t\u0014L\u0004\u001d\u0018,\u0014H>\u007f#h6c#Y\r\r$p2y\u0018?8U\u0005I89\u0016\f\n\u0014\u00140(x1\u001e\u0013ihyEA\n)&W\u0017j*(5_\u0014u,\u0012f\u0002\u0007x2duVT\t\u000flfi\u0002\u001f5:;i\u0013@\u000f\u001dgj\u0018} \u0004\"W(c\u0015\u001a$]\u0007Y\u00175\u0016q7\u0015\u000e\u00062S9k\u0000=\u0006C\u001c\u001e2\u00119tBt\u0000.\"z\u0003c\u001b\n\u0018Z\"n;2&b'X3\u0012\b\\'Il)\u0014NG\u001b\u00148$s\u001fg\u001e+\u0012WBe1";
      e[12] = boolean.class;
      f[12] = "java/lang/Boolean";
      e[13] = "\n\u001c\u0001Sz\u000b\u0014\u0014\u001b\u001c\u0007\u001b\u0014";
      e[14] = "s),-D;m!6b#:|:;8\u0005<";
      e[15] = "8-\u0001JZD8-\u0016\u0016VK\"f\u0016\bV^%\u0017DS\u000e\u0014";
      e[16] = "Ja5\u000f^(Ja\"SR'P*\"MR2W[p\u0011\u0004u";
      e[17] = "+$!\u0007w\u0010^\u0004*\bf_?\n!\u0003b\u0005K";
      e[18] = "\u000f? _s6\u00016gWt-L7*\u0016.? bGFSm\u0017j7C.\u0011\u001a=Kz*,P7DEM\u0012\u000b\u0014?SO\u001c\u0015.>pj\u001c\u0011\u0014\\K.>:\tzeK,)\u0018Zpy0\f/jP\u007f\u001eU 7|v !\u001b={/` obbo.\u000e=IBn=\u0006>VDTn[-[Z\"";
      e[19] = "7RU\u000f@\u00177RBSL\u0018-\u0019BML\r*h\u0010\u0019\u0019J";
      e[20] = "\u007f\u0015m-h/t\u001a|b\u000f7p\u0006z.*&";
      e[21] = "\u0000\t\u0004!9~\u0000\t\u0013}5q\u001aB\u0013c5d\u001d3A8m%";
      e[22] = "WQXBfNWQO\u001ejAM\u001aO\u0000jTJk\u0015_;\u0013";
      e[23] = "+\fV\u0007\u0002I+\fA[\u000eF1GAE\u000eS66\u0013\u001bV\u0013";
      e[24] = "F\"9X.)F\".\u0004\"&\\i.\u001a\"3[\u0018tEpq";
      e[25] = "l_sGuCl_d\u001byLv\u0014d\u0005yYqe6[,";
      e[26] = "9E\u0018:&.2J\tuA,'A\t>z";
      e[27] = "\u0017*`37S\u0017*wo;\\\rawq;I\n\u0010-/m\f";
      e[28] = "!_KV%\u0013?WQ\u0019y\u0003,[E\u0019[\u0007?JXEe";
      e[29] = "N_\u0006O;AEP\u0017\u0000VEEL#KdXAP\u0013K";
      e[30] = "+\nZL|\u00185\u0002@\u0003 \b&\u000eT\u0003\u001f\f5\bDH ";
      e[31] = "pAZX\u001aJpAM\u0004\u0016Ej\nM\u001a\u0016Pm{\u0017DO\u001b";
      e[32] = " 3\u0000J\u000bx>;\u001a\u0005Vy87\u0017F\u000b^> \u0013JH";
      e[33] = "FhW\u00067\"Ha\u0010\u000e09\u0005`]O3*A:\u0015$\u0019'Ic)\u00009\bfl\u001b*;!cy(#6!e^2\u0006j?i:\u001c\u001b\u000e\"Lg?\r3%HI*\u001ak\tDeO=\rt\u0013I\u00178f'\\Y\f\\8|\u0012<=\u0004\u0017y^;\u000b\u000f6>Xu\b\u0013\n+^O7\u001a\u00064bn\u0010-k";
      e[34] = "0^stR0.Vi;0,)K";
      e[35] = "yvnyO\u0019ry\u007f6#\u001a|{}y\u000f";
      e[36] = "ma)1\u007fgav4|te-h2~}cq*<op(Ee?mpeOk<{|t";
      e[37] = "0}v\u0018\u001d&>t1\u0010\u001a=su|Q\u0015\u0018\bj6=\u0013\u0018iHm\u0018!'5p\u0001\u0012\u0003;\u0018j\u001d/=?\u0015!\u001c9\u001d\u001emJ* \u001dz+Sn\u000f\u0012\u001fnR\bG6,iKh/<\u000f2Ok0\u001f\u0005\bQ<\u00125\b\u000fm(C#!4V)\u0006&\u0006<*:\u0001\u0019\u001d8  \u0004@85,)=\u0019";
      e[38] = long.class;
      f[38] = "java/lang/Long";
      e[39] = "dj7h\"\"dj 4.-~! *.8yPpvw";
      e[40] = "b6\u0000r\r+l?Gz\n0!>\n;>+z:{Y\u000f<>+Vy\u0014\u0006L%{H,p@7v}W5ub\u0018p\u0003 [\u001ej{\tw;9|{(\u000bg!LK7<U\tZz\u0005\u0000_&\u001fW\u001cr9\t{j\u001e!K\"e]#>m\u0007~g-vA\u0012Mm\t>9\u001acY53^'OX)";
      e[41] = "W\u001b}Z}DW\u001bj\u0006qKMPj\u0018q^J!:@\"";
      e[42] = "\u001e0M0\u0016~\u001e0Zl\u001aq\u0004{Zr\u001ad\u0003\n\n-I";
      e[43] = float.class;
      f[43] = "java/lang/Float";
      e[44] = ")[\u0016\u0002q[)[\u0001^}T3\u0010\u0001@}A4aV\u0019$\u0005";
      e[45] = "\u0011/\u0015si1\u0011/\u0002/e>\u000bd\u00021e+\f\u0015Pj7m";
      e[46] = "\u0011\u000eZa2p\u0011\u000eM=>\u007f\u000bEM#>j\f4\u001c|h(";
      e[47] = "f\u001a!$\u001e5f\u001a6x\u0012:|Q6f\u0012/{ a<F";
      e[48] = "HtZ4i#HtMhe,R?Mve9UN\u001f-4y";
      e[49] = "\u0015\u0017Z6\u000e3Y\u0017\u0010mt*X\u001eZe\b,^sI6M9U\u0001\u001b1I%$";
      e[50] = "=T9\"\b\t.Qb!w\b6Vk{\u001a\u0017_Ig'\u0016\u001fbZat\u0017m<X\u007fw\u0011\u0006;Xy w";
      e[51] = "\u000b4\u0003wH]Ug\u0001#$I\\>\t;D-\f4\u0004=[PU>\rw$";
      e[52] = ":X>\u0007JBd\u000b<S&Ngp<HKHK] Z&\t;\ngTXLc\rb7\u001c^e\u00047GB\rgP[";
      e[53] = "}5-1a%\"m))_q+-*.3Cvhux_(y)u;&ew+'Ibx$+54;r-aJwcov(%t2zzQ";
      e[54] = "%E<\b\u001a1=T#\u0007b24A3\u0012\u000e\u0000d\u0004oHXW`EcK\u000f*$]4\u0005b";
      e[55] = "pr\u000182/)rQ.V:#j\u007f4*\u000b'rC?Vh\"tD-+1(}\u000eR";
      e[56] = "\u00141%q\n&\u00180b=i&\u00101:f\u0005\u0014B|f;is\u00116d0U.\u0007?$\u0001";
      e[57] = "kjnlL)d1~+}1n3m-8>{=`V\u0014+x&c3\u0018*?j\u0000l\u001127:p2B0cV=:\u001f-x+d0\u0016g\u0007fl-Cf;;z$\u0003W";
      e[58] = "j<\u0004B\u0012'a2C)\u001apn1GU\rg\u0001(U[\u0003&e=PG`$y`\u0002D\u001d`a7L)";
      e[59] = "\u0011\u0001>C E\u001b\f;\tRI\u0016\u00172\u0015>{GUlHR\u0016\u0017\u000eb\u001e\"HD\f6r8]\u001fS)\u0016,M\u001e\u001aRH>IK\u0007\"\u0016mK\u001fk";
      e[60] = "M&X7\u001c\u0015[l\u0001h}\b]!\u0003n\u0011:\ngR1Fm\t%S7\u0010\u0010M=\u0004y}";
      e[61] = "1w\u000b\f^\u0018>,\u001bKo\u001a00\u0019{\t\r=\"\u0003JoVb/\\H\t\u001ff)Z6U\n8{\tF\u000bY:/e\b\u000bY7/\u001fQ\u000b\t!KXZ\r\u001c\"6\u0001P\u0004V]{\tMQWa&\u001fD\u0011f";
      e[62] = "a_\u0018s\u0002GhD\u0019h2@bs\u001dovFpZ\u0017o2\u001buSJoBE&Q\u001e\u0003\u0002Mb\bK?_[kHz";
      e[63] = "!3\tj0~:$\u0001{J%7>\u0005c&\u0017cr[4J}6 \u001f{7$<)U\u0004s8j|\by7 =2e";
      e[64] = "\u0012\u007f<Z\u0003\u0003L,>\u000eo\tEk=\u0003\u0004\u001eaw=jU\u001fM#5\u001a\u000bLOwYP\u0003\u0016\u0018\u007f)\u000eP\u0014L\u0013c\u0006\nCDc=U\b\u0017(";
      e[65] = "Kyws*>\u0015*u'F5\f\u007fi?</\u0017z\u0012~*,\u000bjo' %A\u0015//$4\u000ehv%-~q/~&v\"\u0001q-$\"N";
      e[66] = "pw4*\u007f(.$6~\u0013#6r+fh\u0007+g1\u001a)4/+=jwg-\u007fQ*\u007f#t*mwi*4\u001b";
      e[67] = "\u0010x;^4\u007f\tvk\\Sx\nvpU/~\f\u001bc\u0006jk\u0007i1\u0001nwv";
      e[68] = "9ZCt\r+c[\b\u007f335\u001e\u001e\u007fH$\u0012\u0011\u000fhHIe\f\u0011\u007fL4<\u0006\u001853t4\u0002\tzN->\u000bC\u0005";
      e[69] = "^\b|BK+G\u0006,@,6Y\u0019  \u0011!Z\u00112]H+S[M";
      e[70] = "jt;w\nAei\"?qVih% \u001dd9+x|@35p?}\u000bKypu&q";
      e[71] = "-^~\u000bqi,S%H\u0017e,~x\u001dx`:N\u001fB{\u007fi\u0013#\u001fmv)\"";
      e[72] = "0evS\n5?>f\u0014;71\"d\"\\- 4~\u0015;\" &h\n^.!a$i\u0001'9it\u0019_t;=\u0018TW)&&e\r] lY(\u0005@umeu\u0013I5\\";
      e[73] = "\u001bTd\u0001\"b\u0014\u000ftF\u0013`\u001a\u0013vqnz\u001b\fg;z`\b\u0018i^vaOT\n\u0001\u007fyG\u0004z_,{\u0013h7Wqf\b\u0015n]x,wXf@--K\u0005pIm\u001c";
      e[74] = "rv.(a)~wid\u0002)vv1?n\u001b$;ii\u0002\"%x)&mwak/X";
      e[75] = "S\nyJ\u00192_\u000b>\u0006z2W\nf]\u0016\u0000\u0007F8\u0007EWT\u0016x\n\u0001%[\u000baBz";
      e[76] = "JRXSv$FS\u001f\u001f\u0015$NRGDy\u0016\u001e\u001e\u0019\u0012)ACGV^y,GEKL\u00159J\\D\u0018q,O@'";
      e[77] = "\u001a\u0006d\n\u0013~\u0002\u0017{\u0005k}\u000b\u0002k\u0010\u0007O[G4LT\u0018[\u0012i\r\u0014e\u0002\u0018`Gk%\n\u001cq\b\u0016|\u0000\u0015;wVt\u0004\u0004t\n\u000f~\rN\u000bJ\u0007z\u001c\u0001v\u0013\rsV~6\u001b\tb\u0019\u0003o\u0011\u0000(fCg\u0015\u0011g\u001b\u001am\u001c[\u0018_\u0006;I\u0006e\u001b\u001el\u0007k";
      e[78] = "rMww{Gd\u0007.(\u001aZbJ,.vh5\f}q+?6N|wwBrV+9\u001a";
      e[79] = "sSGdQ;!TCx /w\u0019\u0002\u0016X h\nErM%ti";
      e[80] = "kqt\u000emgq-t\u001d\tzfl\u007f\u0018eH6+.\u007f3sn s\u000fm lt\u001fEez;|o\u001b6xo\u0010";
      e[81] = "8\u0014)6$#mO2#O(1\b9?#\u001aaKeh~M9\u0019)!678I&`O";
      e[82] = "\rO\u0006y=TS\u001c\u0004-QOPE\u001f 0BL#\u0000.mEE\u001e\u0013(>D7\u0013\u000f2o\u0015\u000bN\u0019;/$";
      e[83] = "qng2>\u0006(n7$Z\u0013\"v\u001b5+|7c*;a\u0018\"f6X";
      e[84] = "*\u0000\u0016`\bEh\r\u0010bu\u001d(\u001d\nf\t\u001b.p\u00195L\u000e%\u0002K2H\u0012T";
      e[85] = "!=]N\u001b^8:@Mf\u00023\"G\u0017\n0ga\u001aOYg.!\u0016\u000b\u001c\u001a39C\u001df";
      e[86] = "'\nY4:\u0013+\u000b\u001exY\u0013#\nF#5!qG\u0018xYHr\r\u0016=6K#\u0018\u001aD";
      e[87] = "Po\u00001\u001a\u0012\\nG}y\u0012To\u001f&\u0015 \u0006\"AyyGUhApE\u001aCa\u0001A";
      e[88] = "MLW`}W\u001eWLaFM\\AK3:KZ,X`\u007f^Q^\ng{B ";
      e[89] = "(<5)\u0019y-i;yfw'p</\nEw=cpV\u0012'l:r]itw!sf";
      e[90] = "GxU\u0005\u0018y\u0019+WQth\u0006YUM\bx}$\\NJ8AyJG\n\t";
      e[91] = "\u0000\u001am\u000b:]\u0013\u001f6\bER\u0005\u0001,S!Tb^8WuU\u0012\u0000kU!9\u0000\u001am\u000b:]\u0013\u001f6\bE";
      e[92] = "`\u0015'xa{5N<m\npi\t7qfB9Dh/6\u0015i\u00151,1n:\u000e*-\n";
      e[93] = "\tpS~>!W#Q*R0HVR'423,Z5l`\u000fqL<,Q";
      e[94] = "p\u0004\u000e\u0005P&s\u0012\u001fF6{q\u0000\u0011\u0018ZI!CJN\t\u001eq\u001c\u0017E\re\"\u0007\fD6";
      e[95] = "RjA~%!\u0016hW%D8AnN$(\n\u0013,\u0011|D4Pm^ !8Q*\u0012C";
      e[96] = "\u0016\u00148\u0015lO_\u0010>\u0013\u0012UKP ,j@THgH\u007fEH+$E`J\u001dO1@|)\u0016G'\u0012#\u0015KQ.R\u0012";
      e[97] = "k\u0019\u0019\u000bAH>]\n\r?Bh[\u000b\u0014Sp:\u0017TM?\u001diB[\u001fOC:@\u000fs";
      e[98] = "oFW\u0000iP.UH\b\u0004Px[L\u001ehb/\u001b\u0016@=5,_\u001cGiHhGK\t\u0004";
      e[99] = "w-h!\u0017\u007f%*l=fmwl\u0017>\u0016q\u001e'=(X<\"z+!\u0018\r";
      e[100] = "\u0000=\u0011E`D^p\b\u001bX[\u00030\fA4iSq\\\u0018X\u0004\u0002)\\J(ZQ+\b&";
      e[101] = ",G\u0016\u001a\b\u0019%\\\u0017\u00018\u00109R5\fC\u0003=H\u001f\u00078\u0007=L\u0004Z^\u000e&M\u001fj";
      e[102] = "}1Pwx f&Xf\u0002{k<\\~nI<}\u0007(>\u001ez8Sdzxb)Lk\u0002#j\"Ff\u007fz`+\f\u0019?rd:Cdfxmp<dku;=L%;~a@\u0005a2 k=Ayen\u0006";
      e[103] = "]Ek\u000fZzR\u001e{HkeJ7xQ\u000f\u0004X\u0005zE\baT\u0004=\tk>]\u001c5Y\u001b`\u000e\u001ea5VhS\u0003zH\u000fbZI\u0005\u0005\u0007\u007f\u000fH9X\u0011vOy";
      e[104] = "\f\u0004-KM\u0003RW/\u001f!\u001eP\u00043$@\u000fVhr\u0017DCZ\u0018,DF\u00176X$\u0000\u001fB\n\u00052\t_s";
      e[105] = "\u0000Z'\u00131CZ[l\u0018\u000f[\f\u001ez\u0018tLa]{\u0000u^\u001c\u0004q\t?!\\\fu\u0018p\\\u0005\u0006|R\u000f";
      e[106] = "`VlqC\u001b<Hll\u007fV8c|y\u001eL08:o\u001a\u001a3Hd<\u0018N_";
      e[107] = "e\u0016S1n.zUWx\u0007-nQj)c?n-L)u!8IY,iB";
      e[108] = "\"(?\u001bk\u0002c7#\u0018\u001a?k!w\u0014\"\u0013\u00181\u0006XPP\u001d75\u0019|\\9;\r+\\\b \u001e\u0007_`&#,\"!}?\u001ah\"\\y^0\r|_'%!?;%^\re;*\u0007C3:0\u0018'+\u0006\u001b;\u0000Yh\u0018j;\f\u001eH\"\u001c<\r\u0006K*\u0006\u0002~\u0002~&\b-\u000b\u0017`Y8k\u0015ec\u0019+19\u0006v]$.GXv\u0003 /:\u0001|\njP";
      e[109] = "\u0004\u000fj6\u0016\u0004\u0007^\u007f:o\u0004WOJz\u0015\n\\\\\u0011<\u0003\u000e\n_abP\f^3";
      e[110] = "\f<`\u000bM:Rob_!6L1`;\u001b&S`iKEuQ4\u0005";
      e[111] = "jm\u0007\b|5k=\bI\u00053hD\u0016\nyOicF\u0013b)pm\u0016\u0011\u0005";
      e[112] = "CG\u007f,\u0012b\u001bVq&.eCM*pGizC*`C\u000f\u0014F5#\u001f3IP<c.";
      e[113] = "TN\t\bA\nSN\u000f_'\u000fVZ\u001ad\u0017\rL\u0002GXJ\u001bEBv";
      e[114] = "*\u0006{%_K1\u0011s4%\u0010<\u000bw,I\"hG'q%O=\u0012''U\u0011n\u0010sK";
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 62;
               case 2 -> 38;
               case 3 -> 44;
               case 4 -> 49;
               case 5 -> 3;
               case 6 -> 28;
               case 7 -> 13;
               case 8 -> 6;
               case 9 -> 20;
               case 10 -> 8;
               case 11 -> 61;
               case 12 -> 63;
               case 13 -> 37;
               case 14 -> 56;
               case 15 -> 36;
               case 16 -> 24;
               case 17 -> 9;
               case 18 -> 40;
               case 19 -> 22;
               case 20 -> 41;
               case 21 -> 19;
               case 22 -> 43;
               case 23 -> 45;
               case 24 -> 53;
               case 25 -> 7;
               case 26 -> 48;
               case 27 -> 30;
               case 28 -> 23;
               case 29 -> 4;
               case 30 -> 0;
               case 31 -> 35;
               case 32 -> 52;
               case 33 -> 57;
               case 34 -> 32;
               case 35 -> 2;
               case 36 -> 46;
               case 37 -> 50;
               case 38 -> 60;
               case 39 -> 42;
               case 40 -> 5;
               case 41 -> 29;
               case 42 -> 17;
               case 43 -> 31;
               case 44 -> 51;
               case 45 -> 1;
               case 46 -> 16;
               case 47 -> 33;
               case 48 -> 25;
               case 49 -> 54;
               case 50 -> 58;
               case 51 -> 26;
               case 52 -> 12;
               case 53 -> 14;
               case 54 -> 21;
               case 55 -> 34;
               case 56 -> 27;
               case 57 -> 47;
               case 58 -> 55;
               case 59 -> 59;
               case 60 -> 15;
               case 61 -> 18;
               case 62 -> 10;
               default -> 39;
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

            f[var2] = new String(var10);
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 163 && var6 != 'y' && var6 != 208 && var6 != 170) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 253) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'k') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 163) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'y') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 208) {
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

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -8589) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 152;
            case 1 -> 181;
            case 2 -> 138;
            case 3 -> 16;
            case 4 -> 69;
            case 5 -> 94;
            case 6 -> 75;
            case 7 -> 182;
            case 8 -> 156;
            case 9 -> 178;
            case 10 -> 12;
            case 11 -> 235;
            case 12 -> 219;
            case 13 -> 114;
            case 14 -> 224;
            case 15 -> 204;
            case 16 -> 177;
            case 17 -> 146;
            case 18 -> 124;
            case 19 -> 105;
            case 20 -> 252;
            case 21 -> 236;
            case 22 -> 250;
            case 23 -> 179;
            case 24 -> 103;
            case 25 -> 20;
            case 26 -> 188;
            case 27 -> 109;
            case 28 -> 96;
            case 29 -> 233;
            case 30 -> 74;
            case 31 -> 171;
            case 32 -> 161;
            case 33 -> 34;
            case 34 -> 249;
            case 35 -> 86;
            case 36 -> 137;
            case 37 -> 29;
            case 38 -> 247;
            case 39 -> 243;
            case 40 -> 67;
            case 41 -> 232;
            case 42 -> 84;
            case 43 -> 125;
            case 44 -> 42;
            case 45 -> 225;
            case 46 -> 142;
            case 47 -> 2;
            case 48 -> 207;
            case 49 -> 87;
            case 50 -> 199;
            case 51 -> 190;
            case 52 -> 164;
            case 53 -> 172;
            case 54 -> 192;
            case 55 -> 35;
            case 56 -> 140;
            case 57 -> 148;
            case 58 -> 135;
            case 59 -> 28;
            case 60 -> 83;
            case 61 -> 23;
            case 62 -> 151;
            case 63 -> 255;
            case 64 -> 115;
            case 65 -> 65;
            case 66 -> 48;
            case 67 -> 112;
            case 68 -> 31;
            case 69 -> 76;
            case 70 -> 61;
            case 71 -> 141;
            case 72 -> 155;
            case 73 -> 110;
            case 74 -> 215;
            case 75 -> 97;
            case 76 -> 209;
            case 77 -> 39;
            case 78 -> 60;
            case 79 -> 212;
            case 80 -> 205;
            case 81 -> 8;
            case 82 -> 220;
            case 83 -> 176;
            case 84 -> 163;
            case 85 -> 245;
            case 86 -> 147;
            case 87 -> 132;
            case 88 -> 150;
            case 89 -> 127;
            case 90 -> 175;
            case 91 -> 200;
            case 92 -> 113;
            case 93 -> 139;
            case 94 -> 144;
            case 95 -> 183;
            case 96 -> 57;
            case 97 -> 228;
            case 98 -> 241;
            case 99 -> 214;
            case 100 -> 158;
            case 101 -> 230;
            case 102 -> 9;
            case 103 -> 104;
            case 104 -> 33;
            case 105 -> 153;
            case 106 -> 216;
            case 107 -> 81;
            case 108 -> 123;
            case 109 -> 5;
            case 110 -> 202;
            case 111 -> 38;
            case 112 -> 59;
            case 113 -> 154;
            case 114 -> 19;
            case 115 -> 203;
            case 116 -> 18;
            case 117 -> 227;
            case 118 -> 238;
            case 119 -> 117;
            case 120 -> 254;
            case 121 -> 222;
            case 122 -> 90;
            case 123 -> 98;
            case 124 -> 169;
            case 125 -> 91;
            case 126 -> 6;
            case 127 -> 14;
            case 128 -> 122;
            case 129 -> 208;
            case 130 -> 25;
            case 131 -> 201;
            case 132 -> 251;
            case 133 -> 82;
            case 134 -> 121;
            case 135 -> 133;
            case 136 -> 3;
            case 137 -> 47;
            case 138 -> 130;
            case 139 -> 240;
            case 140 -> 106;
            case 141 -> 85;
            case 142 -> 49;
            case 143 -> 107;
            case 144 -> 246;
            case 145 -> 173;
            case 146 -> 0;
            case 147 -> 195;
            case 148 -> 206;
            case 149 -> 180;
            case 150 -> 193;
            case 151 -> 37;
            case 152 -> 4;
            case 153 -> 229;
            case 154 -> 50;
            case 155 -> 100;
            case 156 -> 136;
            case 157 -> 170;
            case 158 -> 221;
            case 159 -> 129;
            case 160 -> 165;
            case 161 -> 30;
            case 162 -> 198;
            case 163 -> 77;
            case 164 -> 149;
            case 165 -> 119;
            case 166 -> 126;
            case 167 -> 44;
            case 168 -> 41;
            case 169 -> 145;
            case 170 -> 196;
            case 171 -> 45;
            case 172 -> 72;
            case 173 -> 80;
            case 174 -> 239;
            case 175 -> 162;
            case 176 -> 93;
            case 177 -> 70;
            case 178 -> 43;
            case 179 -> 24;
            case 180 -> 89;
            case 181 -> 131;
            case 182 -> 71;
            case 183 -> 73;
            case 184 -> 157;
            case 185 -> 174;
            case 186 -> 53;
            case 187 -> 56;
            case 188 -> 160;
            case 189 -> 213;
            case 190 -> 231;
            case 191 -> 167;
            case 192 -> 211;
            case 193 -> 226;
            case 194 -> 13;
            case 195 -> 218;
            case 196 -> 217;
            case 197 -> 46;
            case 198 -> 186;
            case 199 -> 15;
            case 200 -> 111;
            case 201 -> 10;
            case 202 -> 143;
            case 203 -> 95;
            case 204 -> 40;
            case 205 -> 99;
            case 206 -> 32;
            case 207 -> 51;
            case 208 -> 244;
            case 209 -> 63;
            case 210 -> 134;
            case 211 -> 1;
            case 212 -> 55;
            case 213 -> 184;
            case 214 -> 92;
            case 215 -> 58;
            case 216 -> 102;
            case 217 -> 54;
            case 218 -> 68;
            case 219 -> 248;
            case 220 -> 194;
            case 221 -> 118;
            case 222 -> 237;
            case 223 -> 120;
            case 224 -> 62;
            case 225 -> 79;
            case 226 -> 66;
            case 227 -> 64;
            case 228 -> 116;
            case 229 -> 191;
            case 230 -> 22;
            case 231 -> 17;
            case 232 -> 11;
            case 233 -> 187;
            case 234 -> 234;
            case 235 -> 242;
            case 236 -> 166;
            case 237 -> 88;
            case 238 -> 159;
            case 239 -> 101;
            case 240 -> 185;
            case 241 -> 36;
            case 242 -> 128;
            case 243 -> 210;
            case 244 -> 108;
            case 245 -> 26;
            case 246 -> 223;
            case 247 -> 52;
            case 248 -> 197;
            case 249 -> 78;
            case 250 -> 253;
            case 251 -> 168;
            case 252 -> 189;
            case 253 -> 27;
            case 254 -> 7;
            default -> 21;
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

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12094;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public void init() {
      m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ = null;
      text = "";
      a<"ý">(
         ScreenEvents.AFTER_INIT, new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(), 4091624394081333L
      );
   }

   public static boolean isFull(ItemStack param0, String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO Lme/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
      // 003: getfield me/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF.m$$AbbYvIZLf7BExpfJQW7xu0ICYTreulwtfUaeVjmpZigDpCDoiQcNGUE1RCgC4xlPK3OtmYjVAZHPrqrS5xeSygiPQF0L0Rr2t Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 006: ldc2_w 7547851392749014
      // 009: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: checkcast java/lang/Boolean
      // 011: ldc2_w 7883201383504018
      // 014: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: ifne 022
      // 01c: bipush 0
      // 01d: ireturn
      // 01e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 021: athrow
      // 022: aload 1
      // 023: ldc2_w 7761866633276400
      // 026: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 02e: ldc2_w 3669577900321376
      // 031: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ldc2_w 5660845623281444
      // 039: invokedynamic k (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 1
      // 03f: aload 1
      // 040: ifnull 056
      // 043: aload 1
      // 044: ldc2_w 6372572223537286
      // 047: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ifeq 05c
      // 04f: goto 056
      // 052: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 055: athrow
      // 056: bipush 0
      // 057: ireturn
      // 058: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05b: athrow
      // 05c: aload 0
      // 05d: ldc2_w 6159890990564890
      // 060: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ifeq 06e
      // 068: bipush 0
      // 069: ireturn
      // 06a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06d: athrow
      // 06e: aload 0
      // 06f: ldc2_w 5243298152531913
      // 072: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 3
      // 078: aload 3
      // 079: ldc2_w 6863247194732132
      // 07c: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: sipush -8590
      // 084: sipush 14179
      // 087: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (II)Ljava/lang/String;
      // 08a: ldc2_w 5785676854390190
      // 08d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifne 09b
      // 095: bipush 0
      // 096: ireturn
      // 097: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09a: athrow
      // 09b: aload 0
      // 09c: getstatic net/minecraft/component/DataComponentTypes.field_49622 Lnet/minecraft/component/ComponentType;
      // 09f: ldc2_w 5376870253190373
      // 0a2: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: checkcast net/minecraft/component/type/ContainerComponent
      // 0aa: astore 4
      // 0ac: aload 4
      // 0ae: ifnonnull 0b7
      // 0b1: bipush 0
      // 0b2: ireturn
      // 0b3: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b6: athrow
      // 0b7: aload 4
      // 0b9: ldc2_w 5769936351589736
      // 0bc: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w 7821977916859265
      // 0c4: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w 4910692390919644
      // 0cc: invokedynamic ý (Ljava/lang/Object;J)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: sipush 19933
      // 0d4: ldc2_w 7140041743749669613
      // 0d7: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0da: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0dd: iload 2
      // 0de: bipush -1
      // 0df: ixor
      // 0e0: iand
      // 0e1: isub
      // 0e2: iload 2
      // 0e3: bipush -1
      // 0e4: ixor
      // 0e5: ixor
      // 0e6: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e9: iload 2
      // 0ea: iand
      // 0eb: isub
      // 0ec: if_icmpeq 0f5
      // 0ef: bipush 0
      // 0f0: ireturn
      // 0f1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f4: athrow
      // 0f5: aload 4
      // 0f7: ldc2_w 5769936351589736
      // 0fa: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/stream/Stream; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w 7821977916859265
      // 102: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/List; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 4772440195577507
      // 10a: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: astore 5
      // 111: aload 5
      // 113: ldc2_w 7008479869046452
      // 116: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ifeq 18b
      // 11e: aload 5
      // 120: ldc2_w 5566009005387639
      // 123: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast net/minecraft/item/ItemStack
      // 12b: astore 6
      // 12d: aload 6
      // 12f: aload 1
      // 130: sipush 31851
      // 133: ldc2_w 43092106708013893
      // 136: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 139: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13c: iload 2
      // 13d: isub
      // 13e: iadd
      // 13f: sipush 4476
      // 142: ldc2_w 1937448318129847914
      // 145: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 148: iushr
      // 149: sipush 29046
      // 14c: ldc2_w 4836365201417395792
      // 14f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 152: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 155: iload 2
      // 156: isub
      // 157: iadd
      // 158: sipush 13243
      // 15b: ldc2_w 4372109613789912233
      // 15e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 161: ishl
      // 162: ior
      // 163: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 166: iload 2
      // 167: iadd
      // 168: ixor
      // 169: iload 2
      // 16a: isub
      // 16b: ldc2_w 4846272855715942
      // 16e: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 176: ixor
      // 177: ldc2_w 4057167422526095
      // 17a: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ifne 188
      // 182: bipush 0
      // 183: ireturn
      // 184: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 187: athrow
      // 188: goto 111
      // 18b: bipush 1
      // 18c: ireturn
   }

   public static String m$$z4AMkh9qfFW3ARWbA5wfYyAQvVPM0Tfo55A7Yc0DyB8wXd0dBR4IqGz3oD7PmA9cJxkyRrgo5mvYEqvXy9bC80FPQzqIcxcvX(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{78, 102, 85, 126, -29, 36, 36, -22, -43, -80, -24, -47, -21, -56, 113, -29, 32};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public static boolean testContent(ItemStack var0, String var1, int var2) {
      ContainerComponent var3 = (ContainerComponent)a<"ý">(var0, DataComponentTypes.field_49622, 5376870253190373L);
      if (var3 != null) {
         Iterator var4 = a<"ý">(a<"ý">(var3, 6509728329434147L), 6203945705683530L);

         while (a<"ý">(var4, 7008479869046452L)) {
            ItemStack var5 = (ItemStack)a<"ý">(var4, 5566009005387639L);

            try {
               if (a<"k">(
                  var5,
                  var1,
                  (
                           (
                                    (a(25624, 4305949107369364273L) ^ a(14663, 7771391940973893229L)) >>> 5
                                       | (a(25186, 7374461695829134717L) ^ a(14663, 7771391940973893229L)) << a(1306, 9022961449250564619L)
                                 )
                                 + (var2 & 3)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 2 << a(27948, 4912060807067419175L)
                        )
                        - (var2 & 1 << a(7649, 1763003952839111364L))
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 1 << a(13002, 6115866222926011896L),
                  4057167422526095L
               )) {
                  return true;
               }
            } catch (InvalidIdentifierException var6) {
               throw a(var6);
            }
         }
      }

      return false;
   }

   public static boolean testEnchant(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var0, String var1, Entry var2, int var3
   ) {
      try {
         if (var2 == null) {
            return false;
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      MutableText var4 = (MutableText)a<"k">((RegistryEntry)a<"ý">(var2, 5865521070714882L), a<"ý">(var2, 3934613233284199L), 3772072361864995L);
      String var5 = a<"ý">(a<"ý">(var4, 7481412782347476L), Locale.ROOT, 3669577900321376L);
      var5 = a<"ý">(var5, a(-8589, -26127), "", 4568218234949555L);
      return a<"ý">(var0, var5, var1, 6779083684433572L);
   }

   public void onDrawGui(DrawContext param1, Screen param2, MatrixStack param3, float param4, float param5, float param6, int param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO Lme/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
      // 003: ldc2_w 5001326369712834
      // 006: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b: ifeq 01b
      // 00e: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 011: ifnonnull 020
      // 014: goto 01b
      // 017: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01a: athrow
      // 01b: return
      // 01c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01f: athrow
      // 020: aload 3
      // 021: ldc2_w 4246165960866920
      // 024: invokedynamic ý (Ljava/lang/Object;J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 02c: aload 1
      // 02d: fload 4
      // 02f: f2i
      // 030: fload 5
      // 032: f2i
      // 033: fload 6
      // 035: ldc2_w 7232655081938633
      // 038: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;IIFJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: aload 1
      // 03e: ldc2_w 3859918979315168
      // 041: invokedynamic ý (Ljava/lang/Object;J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 2
      // 047: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 04a: astore 8
      // 04c: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 04f: ldc2_w 8039881783405995
      // 052: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 6578670621475718
      // 05a: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ifne 3d0
      // 062: aload 2
      // 063: instanceof net/minecraft/client/gui/screen/ingame/HandledScreen
      // 066: ifeq 3d0
      // 069: goto 070
      // 06c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06f: athrow
      // 070: aload 2
      // 071: checkcast net/minecraft/client/gui/screen/ingame/HandledScreen
      // 074: astore 9
      // 076: aload 9
      // 078: ldc2_w 6007766351662234
      // 07b: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/screen/ScreenHandler; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 10
      // 082: aload 8
      // 084: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getX ()I 1
      // 089: istore 11
      // 08b: aload 8
      // 08d: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getY ()I 1
      // 092: istore 12
      // 094: bipush 0
      // 095: putstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59 I
      // 098: aload 10
      // 09a: getfield net/minecraft/screen/ScreenHandler.field_7761 Lnet/minecraft/util/collection/DefaultedList;
      // 09d: ldc2_w 5954408467056776
      // 0a0: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: astore 13
      // 0a7: aload 13
      // 0a9: ldc2_w 7008479869046452
      // 0ac: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ifeq 3d0
      // 0b4: aload 13
      // 0b6: ldc2_w 5566009005387639
      // 0b9: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: checkcast net/minecraft/screen/slot/Slot
      // 0c1: astore 14
      // 0c3: iload 11
      // 0c5: aload 14
      // 0c7: getfield net/minecraft/screen/slot/Slot.field_7873 I
      // 0ca: iadd
      // 0cb: istore 15
      // 0cd: iload 12
      // 0cf: aload 14
      // 0d1: getfield net/minecraft/screen/slot/Slot.field_7872 I
      // 0d4: iadd
      // 0d5: istore 16
      // 0d7: aload 14
      // 0d9: ldc2_w 6744072657530727
      // 0dc: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 17
      // 0e3: aload 17
      // 0e5: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 0e8: ldc2_w 8039881783405995
      // 0eb: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: sipush 30364
      // 0f3: ldc2_w 7910356444378257839
      // 0f6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0f9: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0fc: iload 7
      // 0fe: iand
      // 0ff: ixor
      // 100: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 103: iload 7
      // 105: ixor
      // 106: isub
      // 107: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10a: iload 7
      // 10c: ior
      // 10d: ixor
      // 10e: ldc2_w 4057167422526095
      // 111: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ifne 267
      // 119: aload 1
      // 11a: iload 15
      // 11c: iload 16
      // 11e: iload 15
      // 120: sipush 26416
      // 123: ldc2_w 3842504029115238442
      // 126: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 129: iload 7
      // 12b: bipush -1
      // 12c: ixor
      // 12d: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 130: iand
      // 131: iadd
      // 132: iload 7
      // 134: bipush 3
      // 135: iushr
      // 136: ixor
      // 137: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 13a: bipush 2
      // 13b: ishl
      // 13c: isub
      // 13d: iadd
      // 13e: iload 16
      // 140: sipush 10231
      // 143: ldc2_w 2338213201554737386
      // 146: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 149: sipush 19838
      // 14c: ldc2_w 4151087563997340282
      // 14f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 152: ixor
      // 153: bipush 5
      // 154: iushr
      // 155: sipush 13423
      // 158: ldc2_w 45785685575244627
      // 15b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 15e: sipush 14663
      // 161: ldc2_w 7771391940973893229
      // 164: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 167: ixor
      // 168: sipush 18064
      // 16b: ldc2_w 4619786336287615371
      // 16e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 171: ishl
      // 172: ior
      // 173: iload 7
      // 175: bipush 3
      // 176: iand
      // 177: iadd
      // 178: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17b: bipush 2
      // 17c: sipush 4262
      // 17f: ldc2_w 7255367570122194829
      // 182: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 185: ishl
      // 186: iand
      // 187: ixor
      // 188: iload 7
      // 18a: bipush 1
      // 18b: sipush 31220
      // 18e: ldc2_w 4468140877606803181
      // 191: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 194: ishl
      // 195: iand
      // 196: isub
      // 197: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19a: bipush 1
      // 19b: sipush 31956
      // 19e: ldc2_w 7031351222290404329
      // 1a1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1a4: ishl
      // 1a5: iand
      // 1a6: ixor
      // 1a7: iadd
      // 1a8: sipush 4740
      // 1ab: ldc2_w 7408552525910359440
      // 1ae: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1b1: ldc2_w 4846272855715942
      // 1b4: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: iload 7
      // 1bb: sipush 18210
      // 1be: ldc2_w 8602088668493998133
      // 1c1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1c4: isub
      // 1c5: ixor
      // 1c6: sipush 27023
      // 1c9: ldc2_w 8826839312384575159
      // 1cc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1cf: iadd
      // 1d0: sipush 7649
      // 1d3: ldc2_w 1763003952839111364
      // 1d6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1d9: ishl
      // 1da: sipush 23211
      // 1dd: ldc2_w 4013547847180973482
      // 1e0: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1e3: ldc2_w 4846272855715942
      // 1e6: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: iload 7
      // 1ed: sipush 19998
      // 1f0: ldc2_w 669800118507102482
      // 1f3: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1f6: isub
      // 1f7: ixor
      // 1f8: sipush 3255
      // 1fb: ldc2_w 8273371651794936717
      // 1fe: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 201: iadd
      // 202: sipush 7649
      // 205: ldc2_w 1763003952839111364
      // 208: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 20b: iushr
      // 20c: ior
      // 20d: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 210: sipush 19181
      // 213: ldc2_w 6379759243098613194
      // 216: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 219: iadd
      // 21a: ixor
      // 21b: ldc2_w 7433564205784025
      // 21e: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: sipush 19998
      // 226: ldc2_w 669800118507102482
      // 229: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 22c: isub
      // 22d: sipush 441
      // 230: ldc2_w 5298444790250909336
      // 233: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 236: iload 7
      // 238: bipush 3
      // 239: ishl
      // 23a: ixor
      // 23b: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23e: sipush 27948
      // 241: ldc2_w 4912060807067419175
      // 244: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 247: iushr
      // 248: iadd
      // 249: iload 7
      // 24b: ixor
      // 24c: ldc2_w 7433564205784025
      // 24f: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 257: isub
      // 258: ldc2_w 5450116836821053
      // 25b: invokedynamic ý (Ljava/lang/Object;IIIIIIJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: goto 26f
      // 263: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 266: athrow
      // 267: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59 I
      // 26a: bipush 1
      // 26b: iadd
      // 26c: putstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59 I
      // 26f: aload 17
      // 271: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 274: ldc2_w 8039881783405995
      // 277: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: sipush 9621
      // 27f: ldc2_w 9093364630249310952
      // 282: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 285: sipush 22534
      // 288: ldc2_w 8576632702216435467
      // 28b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 28e: ixor
      // 28f: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 292: iload 7
      // 294: ixor
      // 295: isub
      // 296: iload 7
      // 298: sipush 21031
      // 29b: ldc2_w 4757017272093834551
      // 29e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2a1: iadd
      // 2a2: ixor
      // 2a3: sipush 32145
      // 2a6: ldc2_w 724167088046461604
      // 2a9: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2ac: iushr
      // 2ad: sipush 15619
      // 2b0: ldc2_w 4601742247240831491
      // 2b3: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2b6: sipush 9701
      // 2b9: ldc2_w 4781591337755871956
      // 2bc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2bf: ixor
      // 2c0: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2c3: iload 7
      // 2c5: ixor
      // 2c6: isub
      // 2c7: iload 7
      // 2c9: sipush 1742
      // 2cc: ldc2_w 2916077015332628928
      // 2cf: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2d2: iadd
      // 2d3: ixor
      // 2d4: sipush 24192
      // 2d7: ldc2_w 9214613379162436015
      // 2da: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2dd: ishl
      // 2de: ior
      // 2df: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e2: sipush 3916
      // 2e5: ldc2_w 8089964517344714860
      // 2e8: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2eb: iadd
      // 2ec: ixor
      // 2ed: ldc2_w 7286054546980647
      // 2f0: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ifeq 3cd
      // 2f8: aload 1
      // 2f9: iload 15
      // 2fb: iload 16
      // 2fd: iload 15
      // 2ff: sipush 20872
      // 302: ldc2_w 8372338120052276901
      // 305: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 308: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 30b: bipush 2
      // 30c: ishl
      // 30d: ixor
      // 30e: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 311: bipush -1
      // 312: ixor
      // 313: iload 7
      // 315: ior
      // 316: isub
      // 317: iload 7
      // 319: bipush 1
      // 31a: iushr
      // 31b: ixor
      // 31c: iadd
      // 31d: iload 16
      // 31f: sipush 30378
      // 322: ldc2_w 5151305403168545172
      // 325: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 328: iload 7
      // 32a: bipush 1
      // 32b: iadd
      // 32c: ixor
      // 32d: sipush 7649
      // 330: ldc2_w 1763003952839111364
      // 333: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 336: iadd
      // 337: sipush 7649
      // 33a: ldc2_w 1763003952839111364
      // 33d: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 340: iushr
      // 341: sipush 23073
      // 344: ldc2_w 4808643855749051657
      // 347: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 34a: iload 7
      // 34c: bipush 1
      // 34d: iadd
      // 34e: ixor
      // 34f: sipush 7649
      // 352: ldc2_w 1763003952839111364
      // 355: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 358: iadd
      // 359: sipush 28224
      // 35c: ldc2_w 1032927572096074050
      // 35f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 362: sipush 7649
      // 365: ldc2_w 1763003952839111364
      // 368: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 36b: isub
      // 36c: ishl
      // 36d: ior
      // 36e: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 371: ixor
      // 372: bipush 1
      // 373: isub
      // 374: iadd
      // 375: bipush 0
      // 376: getstatic java/awt/Color.green Ljava/awt/Color;
      // 379: sipush 13734
      // 37c: ldc2_w 2998974461155613328
      // 37f: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 382: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 385: bipush 1
      // 386: ishl
      // 387: ixor
      // 388: iload 7
      // 38a: iadd
      // 38b: sipush 254
      // 38e: ldc2_w 786312696619413377
      // 391: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 394: iushr
      // 395: sipush 21671
      // 398: ldc2_w 2248586289297914844
      // 39b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 39e: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a1: bipush 1
      // 3a2: ishl
      // 3a3: ixor
      // 3a4: iload 7
      // 3a6: iadd
      // 3a7: sipush 4395
      // 3aa: ldc2_w 7457731298832989749
      // 3ad: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 3b0: ishl
      // 3b1: ior
      // 3b2: iload 7
      // 3b4: bipush 4
      // 3b5: iushr
      // 3b6: ixor
      // 3b7: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3ba: isub
      // 3bb: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW (Ljava/awt/Color;I)I
      // 3be: ldc2_w 5450116836821053
      // 3c1: invokedynamic ý (Ljava/lang/Object;IIIIIIJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: goto 3cd
      // 3c9: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3cc: athrow
      // 3cd: goto 0a7
      // 3d0: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$pIsl4oyZZfFIwpvIcZHe5RcHyePnAgmoOuAacjoeq7XhCGfOWvs1gEP74zefrB8m7hG6WtsJOmlinssS33D8cRjxUtLULIn59 I
      // 3d3: ifne 422
      // 3d6: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 3d9: ldc2_w 8039881783405995
      // 3dc: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: ldc2_w 6372572223537286
      // 3e4: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: ifne 422
      // 3ec: goto 3f3
      // 3ef: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3f2: athrow
      // 3f3: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 3f6: sipush 24778
      // 3f9: ldc2_w 2529660855799467980
      // 3fc: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 3ff: iload 7
      // 401: bipush -1
      // 402: ixor
      // 403: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 406: iand
      // 407: iadd
      // 408: iload 7
      // 40a: bipush 3
      // 40b: iushr
      // 40c: ixor
      // 40d: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 410: bipush 2
      // 411: ishl
      // 412: isub
      // 413: ldc2_w 4497987428787794
      // 416: invokedynamic ý (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: goto 4b2
      // 41e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 421: athrow
      // 422: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.m$$lqzJeHL7FKMPUNnLxhiX8btidr1azeFdVcgoNpYsgtzjLy3rFMz6rzZS7Z9gSjzEP58ql1fg3RV0nwXJguKBFlZHftmlARxwZ Lnet/minecraft/client/gui/widget/TextFieldWidget;
      // 425: sipush 3338
      // 428: ldc2_w 7203566290959737456
      // 42b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 42e: ldc2_w 4846272855715942
      // 431: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: iload 7
      // 438: sipush 19998
      // 43b: ldc2_w 669800118507102482
      // 43e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 441: isub
      // 442: ixor
      // 443: sipush 3255
      // 446: ldc2_w 8273371651794936717
      // 449: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 44c: iadd
      // 44d: sipush 7649
      // 450: ldc2_w 1763003952839111364
      // 453: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 456: ishl
      // 457: sipush 13483
      // 45a: ldc2_w 133453478690298814
      // 45d: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 460: ldc2_w 4846272855715942
      // 463: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: iload 7
      // 46a: sipush 19998
      // 46d: ldc2_w 669800118507102482
      // 470: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 473: isub
      // 474: ixor
      // 475: sipush 3255
      // 478: ldc2_w 8273371651794936717
      // 47b: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 47e: iadd
      // 47f: sipush 7649
      // 482: ldc2_w 1763003952839111364
      // 485: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 488: iushr
      // 489: ior
      // 48a: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 48d: sipush 17985
      // 490: ldc2_w 126587648468347197
      // 493: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 496: iadd
      // 497: ixor
      // 498: ldc2_w 7433564205784025
      // 49b: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: sipush 19998
      // 4a3: ldc2_w 669800118507102482
      // 4a6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 4a9: isub
      // 4aa: ldc2_w 4497987428787794
      // 4ad: invokedynamic ý (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: ldc2_w 6951688756338672
      // 4b5: invokedynamic k (J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: aload 3
      // 4bb: ldc2_w 5508204529967205
      // 4be: invokedynamic ý (Ljava/lang/Object;J)V bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c3: return
   }

   public static boolean namesMatch(ItemStack param0, String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 7761866633276400
      // 004: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 00c: ldc2_w 3669577900321376
      // 00f: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w 5660845623281444
      // 017: invokedynamic k (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: astore 1
      // 01d: aload 1
      // 01e: ifnull 034
      // 021: aload 1
      // 022: ldc2_w 6372572223537286
      // 025: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ifeq 03a
      // 02d: goto 034
      // 030: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 033: athrow
      // 034: bipush 1
      // 035: ireturn
      // 036: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 039: athrow
      // 03a: aload 0
      // 03b: ldc2_w 6159890990564890
      // 03e: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifeq 04c
      // 046: bipush 0
      // 047: ireturn
      // 048: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 04b: athrow
      // 04c: aload 0
      // 04d: ldc2_w 5243298152531913
      // 050: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 3
      // 056: aload 0
      // 057: aload 1
      // 058: sipush 6502
      // 05b: ldc2_w 3889878777394280033
      // 05e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 061: sipush 4297
      // 064: ldc2_w 9031840910620835819
      // 067: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 06a: iushr
      // 06b: sipush 9192
      // 06e: ldc2_w 3935219556390178027
      // 071: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 074: sipush 8915
      // 077: ldc2_w 7483426582641118682
      // 07a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 07d: ishl
      // 07e: ior
      // 07f: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 082: iload 2
      // 083: ixor
      // 084: sipush 15830
      // 087: ldc2_w 1001851690939290345
      // 08a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 08d: iand
      // 08e: bipush 2
      // 08f: ishl
      // 090: isub
      // 091: iload 2
      // 092: ixor
      // 093: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 096: iload 2
      // 097: ixor
      // 098: sipush 13306
      // 09b: ldc2_w 385638766199577814
      // 09e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0a1: iand
      // 0a2: bipush 1
      // 0a3: ishl
      // 0a4: isub
      // 0a5: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a8: ixor
      // 0a9: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ac: iload 2
      // 0ad: ixor
      // 0ae: sipush 13306
      // 0b1: ldc2_w 385638766199577814
      // 0b4: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0b7: iand
      // 0b8: isub
      // 0b9: ldc2_w 5136674963155943
      // 0bc: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifeq 0ca
      // 0c4: bipush 1
      // 0c5: ireturn
      // 0c6: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 1
      // 0cc: sipush 6336
      // 0cf: ldc2_w 8631714342740015032
      // 0d2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0d5: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d8: iload 2
      // 0d9: iadd
      // 0da: ixor
      // 0db: sipush 11981
      // 0de: ldc2_w 2358739722178658810
      // 0e1: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0e4: iushr
      // 0e5: sipush 7300
      // 0e8: ldc2_w 1437449943981863869
      // 0eb: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0ee: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f1: iload 2
      // 0f2: iadd
      // 0f3: ixor
      // 0f4: sipush 32483
      // 0f7: ldc2_w 1455262005417693670
      // 0fa: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 0fd: ishl
      // 0fe: ior
      // 0ff: iload 2
      // 100: ixor
      // 101: bipush 3
      // 102: iushr
      // 103: sipush 7300
      // 106: ldc2_w 1437449943981863869
      // 109: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 10c: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10f: iload 2
      // 110: iadd
      // 111: ixor
      // 112: sipush 1983
      // 115: ldc2_w 6496085722844407940
      // 118: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 11b: iushr
      // 11c: sipush 7300
      // 11f: ldc2_w 1437449943981863869
      // 122: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 125: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 128: iload 2
      // 129: iadd
      // 12a: ixor
      // 12b: sipush 12592
      // 12e: ldc2_w 8847655621948120616
      // 131: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 134: ishl
      // 135: ior
      // 136: iload 2
      // 137: ixor
      // 138: sipush 19704
      // 13b: ldc2_w 7820590756236256228
      // 13e: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 141: ishl
      // 142: ior
      // 143: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 146: ixor
      // 147: ldc2_w 5182518099240388
      // 14a: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ifeq 158
      // 152: bipush 1
      // 153: ireturn
      // 154: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 157: athrow
      // 158: aload 0
      // 159: ldc2_w 6086357539470760
      // 15c: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w 7685882998505209
      // 164: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: astore 4
      // 16b: aload 4
      // 16d: ldc2_w 7761866633276400
      // 170: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 178: ldc2_w 3669577900321376
      // 17b: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w 5660845623281444
      // 183: invokedynamic k (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: astore 4
      // 18a: invokedynamic test ()Lme/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, java/lang/String.contains (Ljava/lang/CharSequence;)Z, (Ljava/lang/String;Ljava/lang/String;)Z ]
      // 18f: astore 5
      // 191: aload 1
      // 192: ldc2_w 3591651653722814
      // 195: invokedynamic ý (Ljava/lang/Object;J)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: sipush 2454
      // 19d: ldc2_w 4459138836460873378
      // 1a0: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 1a3: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a6: bipush 2
      // 1a7: ishl
      // 1a8: ixor
      // 1a9: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ac: bipush -1
      // 1ad: ixor
      // 1ae: iload 2
      // 1af: ior
      // 1b0: isub
      // 1b1: iload 2
      // 1b2: bipush 1
      // 1b3: iushr
      // 1b4: ixor
      // 1b5: if_icmplt 201
      // 1b8: aload 1
      // 1b9: ldc_w "\""
      // 1bc: ldc2_w 4713723642830449
      // 1bf: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ifeq 201
      // 1c7: goto 1ce
      // 1ca: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1cd: athrow
      // 1ce: aload 1
      // 1cf: ldc_w "\""
      // 1d2: ldc2_w 7330583286278049
      // 1d5: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: ifeq 201
      // 1dd: goto 1e4
      // 1e0: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1e3: athrow
      // 1e4: aload 1
      // 1e5: bipush 1
      // 1e6: aload 1
      // 1e7: ldc2_w 3591651653722814
      // 1ea: invokedynamic ý (Ljava/lang/Object;J)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: bipush 1
      // 1f0: isub
      // 1f1: ldc2_w 4610755468984827
      // 1f4: invokedynamic ý (Ljava/lang/Object;IIJ)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: astore 1
      // 1fa: invokedynamic test ()Lme/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, java/lang/String.equals (Ljava/lang/Object;)Z, (Ljava/lang/String;Ljava/lang/String;)Z ]
      // 1ff: astore 5
      // 201: aload 1
      // 202: ldc2_w 3591651653722814
      // 205: invokedynamic ý (Ljava/lang/Object;J)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: sipush 23603
      // 20d: ldc2_w 4812325643723928377
      // 210: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 213: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 216: bipush 2
      // 217: ishl
      // 218: ixor
      // 219: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21c: bipush -1
      // 21d: ixor
      // 21e: iload 2
      // 21f: ior
      // 220: isub
      // 221: iload 2
      // 222: bipush 1
      // 223: iushr
      // 224: ixor
      // 225: if_icmplt 271
      // 228: aload 1
      // 229: ldc_w "/"
      // 22c: ldc2_w 4713723642830449
      // 22f: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: ifeq 271
      // 237: goto 23e
      // 23a: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 23d: athrow
      // 23e: aload 1
      // 23f: ldc_w "/"
      // 242: ldc2_w 7330583286278049
      // 245: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ifeq 271
      // 24d: goto 254
      // 250: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 253: athrow
      // 254: aload 1
      // 255: bipush 1
      // 256: aload 1
      // 257: ldc2_w 3591651653722814
      // 25a: invokedynamic ý (Ljava/lang/Object;J)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: bipush 1
      // 260: isub
      // 261: ldc2_w 4610755468984827
      // 264: invokedynamic ý (Ljava/lang/Object;IIJ)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: astore 1
      // 26a: invokedynamic test ()Lme/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.lambda$namesMatch$0 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;Ljava/lang/String;)Z ]
      // 26f: astore 5
      // 271: aload 0
      // 272: getstatic net/minecraft/component/DataComponentTypes.field_49643 Lnet/minecraft/component/ComponentType;
      // 275: ldc2_w 5376870253190373
      // 278: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: checkcast net/minecraft/component/type/ItemEnchantmentsComponent
      // 280: astore 6
      // 282: aload 6
      // 284: ifnull 2f9
      // 287: aload 6
      // 289: ldc2_w 4932603790629236
      // 28c: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Set; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w 3498996455214433
      // 294: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: astore 7
      // 29b: aload 7
      // 29d: ldc2_w 7008479869046452
      // 2a0: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: ifeq 2f9
      // 2a8: aload 7
      // 2aa: ldc2_w 5566009005387639
      // 2ad: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 2b5: astore 8
      // 2b7: aload 5
      // 2b9: aload 1
      // 2ba: aload 8
      // 2bc: sipush 4026
      // 2bf: ldc2_w 224725268541808798
      // 2c2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2c5: iload 2
      // 2c6: bipush 3
      // 2c7: ishl
      // 2c8: ixor
      // 2c9: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cc: sipush 27948
      // 2cf: ldc2_w 4912060807067419175
      // 2d2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 2d5: iushr
      // 2d6: iadd
      // 2d7: iload 2
      // 2d8: ixor
      // 2d9: ldc2_w 7433564205784025
      // 2dc: invokedynamic k (IJ)I bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e4: isub
      // 2e5: ldc2_w 4349004973702917
      // 2e8: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ifeq 2f6
      // 2f0: bipush 1
      // 2f1: ireturn
      // 2f2: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2f5: athrow
      // 2f6: goto 29b
      // 2f9: aload 0
      // 2fa: ldc2_w 3990746741968648
      // 2fd: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ifeq 394
      // 305: aload 0
      // 306: ldc2_w 5341292247596649
      // 309: invokedynamic ý (Ljava/lang/Object;J)Lnet/minecraft/component/type/ItemEnchantmentsComponent; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: ldc2_w 4932603790629236
      // 311: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Set; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ldc2_w 3498996455214433
      // 319: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: astore 7
      // 320: aload 7
      // 322: ldc2_w 7008479869046452
      // 325: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: ifeq 394
      // 32d: aload 7
      // 32f: ldc2_w 5566009005387639
      // 332: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 33a: astore 8
      // 33c: aload 5
      // 33e: aload 1
      // 33f: aload 8
      // 341: sipush 18729
      // 344: ldc2_w 6060605627353097766
      // 347: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 34a: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34d: bipush 1
      // 34e: ishl
      // 34f: ixor
      // 350: iload 2
      // 351: iadd
      // 352: sipush 10319
      // 355: ldc2_w 4766177083629963079
      // 358: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 35b: iushr
      // 35c: sipush 12555
      // 35f: ldc2_w 1800067418048273944
      // 362: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 365: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 368: bipush 1
      // 369: ishl
      // 36a: ixor
      // 36b: iload 2
      // 36c: iadd
      // 36d: sipush 4395
      // 370: ldc2_w 7457731298832989749
      // 373: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (IJ)I
      // 376: ishl
      // 377: ior
      // 378: iload 2
      // 379: bipush 4
      // 37a: iushr
      // 37b: ixor
      // 37c: getstatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 37f: isub
      // 380: ldc2_w 4349004973702917
      // 383: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: ifeq 391
      // 38b: bipush 1
      // 38c: ireturn
      // 38d: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 390: athrow
      // 391: goto 320
      // 394: aload 5
      // 396: aload 3
      // 397: ldc2_w 6863247194732132
      // 39a: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: bipush 0
      // 3a0: anewarray 4
      // 3a3: ldc2_w 4218622644338891
      // 3a6: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 3ae: ldc2_w 3669577900321376
      // 3b1: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: aload 1
      // 3b7: ldc2_w 6779083684433572
      // 3ba: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: ifeq 3c8
      // 3c2: bipush 1
      // 3c3: ireturn
      // 3c4: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3c7: athrow
      // 3c8: aload 0
      // 3c9: getstatic net/minecraft/component/DataComponentTypes.field_49651 Lnet/minecraft/component/ComponentType;
      // 3cc: ldc2_w 5376870253190373
      // 3cf: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: checkcast net/minecraft/component/type/PotionContentsComponent
      // 3d7: astore 7
      // 3d9: aload 7
      // 3db: ifnull 44a
      // 3de: aload 7
      // 3e0: ldc2_w 6669888614217929
      // 3e3: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: ldc2_w 6203945705683530
      // 3eb: invokedynamic ý (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: astore 8
      // 3f2: aload 8
      // 3f4: ldc2_w 7008479869046452
      // 3f7: invokedynamic ý (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: ifeq 44a
      // 3ff: aload 8
      // 401: ldc2_w 5566009005387639
      // 404: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: checkcast net/minecraft/entity/effect/StatusEffectInstance
      // 40c: astore 9
      // 40e: aload 9
      // 410: ldc2_w 7050717132406370
      // 413: invokedynamic ý (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: bipush 0
      // 419: anewarray 4
      // 41c: ldc2_w 4218622644338891
      // 41f: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: astore 10
      // 426: aload 5
      // 428: aload 10
      // 42a: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 42d: ldc2_w 3669577900321376
      // 430: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: aload 1
      // 436: ldc2_w 6779083684433572
      // 439: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ifeq 447
      // 441: bipush 1
      // 442: ireturn
      // 443: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 446: athrow
      // 447: goto 3f2
      // 44a: aload 5
      // 44c: aload 4
      // 44e: aload 1
      // 44f: ldc2_w 6779083684433572
      // 452: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: ifeq 460
      // 45a: bipush 1
      // 45b: ireturn
      // 45c: invokestatic me/mioclient/m$$4fB8ItI4u09q4HxgEH0u2mJwWKiN1aUEwt0BpEsNRy4gXStWQuKBTBcinudbeG7z9NlyCA3I59B5lPuwlgGptdddXvN79wUh8.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 45f: athrow
      // 460: bipush 0
      // 461: ireturn
   }

   public static boolean testBundle(ItemStack var0, String var1, int var2) {
      BundleContentsComponent var3 = (BundleContentsComponent)a<"ý">(var0, DataComponentTypes.field_49650, 5376870253190373L);
      if (var3 != null) {
         Iterator var4 = a<"ý">(a<"ý">(var3, 6265918352393010L), 6203945705683530L);

         while (a<"ý">(var4, 7008479869046452L)) {
            ItemStack var5 = (ItemStack)a<"ý">(var4, 5566009005387639L);

            try {
               if (a<"k">(
                  var5,
                  var1,
                  a<"k">(
                        (a(28264, 5327033928636481867L) ^ var2 << 3)
                              + (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> a(27948, 4912060807067419175L)
                              )
                           ^ var2,
                        7433564205784025L
                     )
                     - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
                  4057167422526095L
               )) {
                  return true;
               }
            } catch (InvalidIdentifierException var6) {
               throw a(var6);
            }
         }
      }

      return false;
   }
}
