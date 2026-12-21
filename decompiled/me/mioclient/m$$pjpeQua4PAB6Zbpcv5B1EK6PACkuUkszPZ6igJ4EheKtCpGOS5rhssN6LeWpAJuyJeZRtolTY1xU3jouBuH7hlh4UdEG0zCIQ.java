package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import net.minecraft.item.ItemStack;
import net.minecraft.village.TradeOffer;

public record m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ() {
   public final ItemStack m$$OgOHWmVixQRlmsnaO8JGsM6O9t4AtzsjRUPWfP0T8FV0G3Qu3flFkNL93X6AvaBtopRmtp4L9TlxgDmw8mBBT86BYeoM8YzaL;
   public final ItemStack m$$cY0JZMSlUHWI47YdZ5BULY8zi1P8wLqeDH2fMjQyRJ2kVahxsPrGgXLfFa4nFTQFBUJzrh2tYgdI7e4YYHIxUcL4aQC8SrwFf;
   public final Optional m$$v7H7rbnsjd9TfqUeX2sSzfVf1f3nTJQ3qfMCoCFbIN90lI4FRHWfdZerXFtGfUp30PMKC3HEoFCBITJaDQ2aniFB8n0RP2dye;
   public static final m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ m$$IwUgYvRrMhK0PcPec2hJUbwWdJ7WH9gkZ2ndrv6MocPUATHMEbg7115jV4SpSBSrA3B4sMx3KKGylyWbW3bTLJfUO2ewl4XRE = new m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ(
      null, null, a<"Ô">(785056662267982L)
   );
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[13];
   public static final String[] b = new String[13];

   public m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ(ItemStack var1, ItemStack var2, Optional var3) {
      this.m$$OgOHWmVixQRlmsnaO8JGsM6O9t4AtzsjRUPWfP0T8FV0G3Qu3flFkNL93X6AvaBtopRmtp4L9TlxgDmw8mBBT86BYeoM8YzaL = var1;
      this.m$$cY0JZMSlUHWI47YdZ5BULY8zi1P8wLqeDH2fMjQyRJ2kVahxsPrGgXLfFa4nFTQFBUJzrh2tYgdI7e4YYHIxUcL4aQC8SrwFf = var2;
      this.m$$v7H7rbnsjd9TfqUeX2sSzfVf1f3nTJQ3qfMCoCFbIN90lI4FRHWfdZerXFtGfUp30PMKC3HEoFCBITJaDQ2aniFB8n0RP2dye = var3;
   }

   static {
      a();
      long var6 = 975368682025886830L;
      long var10002 = -2161775125752947297L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 7616567267759092243L;
      var10002 = 1596291675790788096L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ô">(
         var0, 549181836151349L
      );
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
      Object var4 = a[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(b[var2]);
            a[var2] = var3;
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
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     a[var2] = var11;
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
               var10 = b(470176131453959L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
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
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(470176131453959L);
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
                     a[var2] = var17;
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
               var21 = b(470176131453959L);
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
            "me/mioclient/m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ"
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
         if (var6 != 206 && var6 != 197 && var6 != 204 && var6 != 162) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 227) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 212) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 206) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 197) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 204) {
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

   public static void a() {
      a[0] = "\u0016 \u007f\u0010\u000b@\b(e_jE\b(f\u001fDY";
      a[1] = "?K,X\u0019u1BkP\u001en|C&\u0011\u0011K\u0007\\l}\u0017Kf~7X%t:F[R\u0007h\u0017\\Go9l\u001a\u0017Fy\u0019Mb|p`\u0019)$e4O\u0016LadR\u00072\u007ff}2o8\\=y1p\u001bV\u0007gfR1[\u0000[r\u0003'r;`sF\"U3\u001c`A\u001dN7\u0016zDDk:\u001as}\u001d";
      a[2] = long.class;
      b[2] = "java/lang/Long";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "%\u0006y\u0019k-%\u0006nEg\"?Mn[g78<<\u000e7p";
      a[5] = "\u0011\u001eH&]1\u0011\u001e_zQ>\u000bU_dQ+\f$\r?\ta";
      a[6] = "\u0000\f7F1\u0012\u000b\u0003&\tP\u001c\u0000\b\"S";
      a[7] = "p\u0013@1\u0013mxO\u00070nQx\u000e\f$V}\u000b\u001e}h$>\u000e\u0018N)\b2*\u0014v\u001b(f31|o\u0014H0\u0003Y\u0011\tQ\tGYl\r0#\"\u0007oSK2\u0010@\u0015*cv\u0014Q77])\u001fc\u0017_h\b\u0014{i\u001cvy\u0014w.<L\u000f\u0013v6?D\u0015-\u00052\nH\u001b\u0002p'\u00147+DnUWb5N^)\u0013f&E<oUo6\u001b[o\u001f>2\u007f";
      a[8] = "PSP\u001d/ \u0002F\u0010^@~\u0006C\fB,LV\u0000Q\u0018\u007f\u001b\bS\u0000Jx&\f\u0007U%";
      a[9] = "\u001c6!EK\\N#a\u0006$\u0002J&}\u001aH0\u001ej%D\u0015g\u001c$,\fO\\\u00181}\u0002$";
      a[10] = "$\u001fE\u0002J/ \n\u0014\f!qr\u001d\u0014\u0014MC PKI!/aP\u0005\u0018\u001a+t\u0001\u000bs";
      a[11] = "c?'Q(#gkr>}{x/:>srl<s\u0003w&9S";
      a[12] = "'!<\"\u00101u4|a\u007foq1`}\u0013]%|:%E\n'31k\u00141#&`e\u007f";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (b[var2] != null) {
         return var2;
      } else {
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 5;
               case 2 -> 45;
               case 3 -> 54;
               case 4 -> 33;
               case 5 -> 19;
               case 6 -> 53;
               case 7 -> 42;
               case 8 -> 59;
               case 9 -> 20;
               case 10 -> 43;
               case 11 -> 49;
               case 12 -> 30;
               case 13 -> 12;
               case 14 -> 36;
               case 15 -> 22;
               case 16 -> 41;
               case 17 -> 10;
               case 18 -> 38;
               case 19 -> 57;
               case 20 -> 51;
               case 21 -> 63;
               case 22 -> 6;
               case 23 -> 47;
               case 24 -> 58;
               case 25 -> 44;
               case 26 -> 37;
               case 27 -> 17;
               case 28 -> 27;
               case 29 -> 7;
               case 30 -> 23;
               case 31 -> 40;
               case 32 -> 21;
               case 33 -> 61;
               case 34 -> 48;
               case 35 -> 60;
               case 36 -> 32;
               case 37 -> 52;
               case 38 -> 1;
               case 39 -> 62;
               case 40 -> 11;
               case 41 -> 55;
               case 42 -> 9;
               case 43 -> 29;
               case 44 -> 3;
               case 45 -> 2;
               case 46 -> 16;
               case 47 -> 4;
               case 48 -> 39;
               case 49 -> 25;
               case 50 -> 56;
               case 51 -> 28;
               case 52 -> 24;
               case 53 -> 15;
               case 54 -> 31;
               case 55 -> 13;
               case 56 -> 34;
               case 57 -> 8;
               case 58 -> 18;
               case 59 -> 0;
               case 60 -> 46;
               case 61 -> 35;
               case 62 -> 50;
               default -> 14;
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

            b[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      TradeOffer var0, int var1
   ) {
      ItemStack var2 = a<"ã">(a<"ã">(var0, 846031051491484L), 753854323237689L);
      return new m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ(
         var2, a<"ã">(var0, 676061812124699L), a<"ã">(var0, 606641566281255L)
      );
   }

   public ItemStack m$$ysKZhTKfky0dM6UwJyLw7hO2oVY5pNxhPjzZmv20RAXb7QxLzBNJNPrb5ocP6ZWbWcoGztDhL31TIavaydS92H6IaGv1k0Pw7(int var1) {
      return this.m$$OgOHWmVixQRlmsnaO8JGsM6O9t4AtzsjRUPWfP0T8FV0G3Qu3flFkNL93X6AvaBtopRmtp4L9TlxgDmw8mBBT86BYeoM8YzaL;
   }

   public ItemStack m$$QRLNbV99ydYl1UxA2aooWIfO9hTudqiJ33mPMN3HqOh5KcYeFtxgldzvzEkjvesYrhBB4JeSQDyA5jqjlVBSykwjFMEtnuyJx(int var1) {
      return this.m$$cY0JZMSlUHWI47YdZ5BULY8zi1P8wLqeDH2fMjQyRJ2kVahxsPrGgXLfFa4nFTQFBUJzrh2tYgdI7e4YYHIxUcL4aQC8SrwFf;
   }

   public Optional m$$ROpn2r9dnd1wJ0LPlJFOmekzMIlYpTeWD3ArbEgDxryxF72gSa77K24pOIzY9WPQemXsY6Ncindp0XDAqZ1JUmEw6hCMsLQrY(int var1) {
      return this.m$$v7H7rbnsjd9TfqUeX2sSzfVf1f3nTJQ3qfMCoCFbIN90lI4FRHWfdZerXFtGfUp30PMKC3HEoFCBITJaDQ2aniFB8n0RP2dye;
   }
}
