package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import me.mioclient.m..2clVljJRCQJbjif7omdchwHlBlBYJC5Nbtb7D33CeWvguFfuXUWrhxP60dJIXZZxzAev05L11xOoChOQF7omcBuSzZ9Ioc8oa;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..YgMtlyKyTjjcnGs3fa4sQV6ycITncNqGbYLCgBaIy6yLZGtd6gShtFm1039CsIzZcy0H8x7mxAYpsB7YD9qf5cjluA9kpcEMm;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm;
import net.minecraft.util.InvalidIdentifierException;

public class m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc implements ArgumentType {
   public static final ExecutorService m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] e = new Object[53];
   public static final String[] f = new String[53];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var17 = new String[2];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18<"pYBUX4iXkA9H2LcmmB2r",704225242>())
         .length();
      char var13 = '\b';
      int var12 = -1;

      while (true) {
         char[] var10002;
         label56: {
            char[] var10003 = var14.substring(++var12, var12 + var13).toCharArray();
            int var10004 = var10003.length;
            int var18 = 0;
            byte var33 = 10;
            var10002 = var10003;
            int var21 = var10004;
            byte var38;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var38 = 10;
               var10006 = var18;
            } else {
               var33 = 10;
               var21 = var10004;
               if (var10004 <= var18) {
                  break label56;
               }

               var10005 = var10003;
               var38 = 10;
               var10006 = var18;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var38 ^ switch (var18 % 7) {
                  case 0 -> 107;
                  case 1 -> 65;
                  case 2 -> 18;
                  case 3 -> 27;
                  case 4 -> 104;
                  case 5 -> 26;
                  default -> 6;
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
            a = var17;
            b = new String[2];
            long var4 = 3940082707766433914L;
            long[] var10 = new long[9];
            int var7 = 0;
            String var8;
            int var9 = (var8 = (String).m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18<"u7l477cRWNsuwiHx3eTh",1737744898>())
               .length();
            byte var6 = 0;

            label40:
            while (true) {
               var23 = var6;
               var6 += 8;
               byte[] var11 = var8.substring(var23, var6)
                  .getBytes(
                     (String).m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18<"EDTqj9KlDCNtxKuWy2Aq",1992437759>()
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
                           c = var10;
                           d = new Integer[9];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              9891, 739510377679633286L
                           );
                           long var2 = 7189260582821383306L;
                           long var32 = 6601985207889305268L ^ var2;
                           byte var27 = -1;
                           long var0 = var32;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ô">(
                              var0, 3408518206526742L
                           );
                           m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg = a<"Ô">(2677563780100032L);
                           return;
                        }
                        break;
                     default:
                        var10000[var23] = var43;
                        if (var6 < var9) {
                           continue label40;
                        }

                        var9 = (var8 = (String).m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18<"EMG8crD5m1dlSYtV9ht3",1618382071>())
                           .length();
                        var6 = 0;
                  }

                  byte var26 = var6;
                  var6 += 8;
                  var11 = var8.substring(var26, var6)
                     .getBytes(
                        (String).m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18<"lc2a08xrpvasfqLYCx8O",535974784>()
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
               var10 = b(715936392143069L);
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
               var21 = b(715936392143069L);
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
               var21 = b(715936392143069L);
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

   public static void a() {
      e[0] = "r)\n\u0007.+| M\u000f)01!\u0000Nu's\u001aH\u0000\r\u0016\\\u001dn\b--y{K\u0007#'w;l\u0006\u0005(]\u0015n)r\n}8F]\u0003w,\u000fA=1#j\nB\u001f\u001f\u0011H>L\u0012\u0017r/(n#\u001f\u001eE4^+\"2/yh[v<P#g\u0002\b\u0015Y{K\u0007$\u0006j\u001f^0~\rp/\u001c\u0005&";
      e[1] = "y\u00185\t\u0016\u0005r\u0017$Fk\u001da\u0010-\u000f";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "v@'!aqxI`)fj5H-hr\u007fM\u007f~)bZH\u001dd)Fl\\|X+~*W\u0016S=I(b@={@|BQP#:l)\u001ce~y'PuN\u000b>mjqK\u000bz*i\u001dD\b`poqD:ro\\iG\u001blS(`\u007f!A*-}:\bF_q\u0012d4yF}PS<k";
      e[4] = "XW\u007ff)\u001cQY|/j\u0011IQu) \u001a^J<\u001b0\u0001RVu\u001a!\u0012_]`";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "\u000fwkl\u001cM\u0011\u007fq#QW\u000buh\u007f@]\u000bb3HJ]\u0006cib@K";
      e[7] = "LY]\u0014}ERQG[0_H[^\u0007!UHL\u00050+UEM_\u001a!cCJ]\u001c0U";
      e[8] = "M/P_\u0011+C&\u0017W\u00160\u000e'Z\u0016\u0019\u0015u8\u0010z\u001f\u0015\u0014\u001aK_-*H\"'U\u000f6e8;h12hs:~\u0011\u0013\u0010\u0018\fg\u0011wV\u0001HH\u001e\u0012\u0013\u0000.\u0000:!\u0014\u0019Nh0\u0002O\u001dMw\u0013\bu\u0003\u001aU9\u0005r?\u000e\u0004/,I\u0004\u000fA*\u000bAx\u001cF\u0015\u0010Er\u0006CL5H~\u000fz\u0015";
      e[9] = long.class;
      f[9] = "java/lang/Long";
      e[10] = "1T\u001f/\u00168:[\u000e`w61P\n:";
      e[11] = "VF_Ch`VFH\u001fdoL\rH\u0001dzK|\u0019X38";
      e[12] = "^|\u0014\tw]@t\u000eF:GZ~\u0017\u001a+MZiL+6EDq\u0007\u001c8JXx$\u001d-]Fx";
      e[13] = "{Y9NFteQ#\u0001\u000et\u007f[;F\u0007o?k:_\u0018mx]=";
      e[14] = "8\u007fE]1l&w_\u0012|v<}FNm|<j\u001dyg|1kGSm";
      e[15] = "KL\t\fZAUD\u0013C;DUD\u0010\u0003\u0015X";
      e[16] = "<9^w2G20\u0019\u007f5\\\u007f1T>ba\u00199\u0018Q<Z?\u001bCIld\u0012\u000bDo(m\u00107\u0005\\\u0001\u001eg1Fwi\u001b4k\u0014@8M\u0015\u0015\bS\u0002\u00198=4K\u0002Q\u0001m\u0005N(G\u0007d\u001f\":|h;>w\u001c\u001a\u0014\u001e(*o[!l'\u007fmg\u0019\u0014\u001eL\u0002\u0011&\u0018\u0011(<K6+&j\u0011";
      e[17] = "Iz(lWVWr2#\u001fVMx*d\u0016M\rK,h\u001dJ@z*h";
      e[18] = "~$\u001a\u001c_Rw*\u0019U\u001c_o\"\u0010SVTx9YQ]Si.\u000fF\u001c~r&\u001aS\\Y^$\u0019FWEi";
      e[19] = "Z\u000e\u0013v?rQ\u0001\u00029RrQ\u001c\u0016";
      e[20] = "n)=t\u001dS` z|\u001aH-!7=\rQR$|a2mM<F\u007f\u001dPi\u0016XU@\fF\u007f!p&]k|JtBPK\u001axqMP16il;ti\u0014KN\u0002MN>AI-MY\u000brq\u0016tI|GX\u0015\nz\u0001[k\u0004th<iC\u0006ZO{~kDFk\t{[\u0018N1| l\u0010";
      e[21] = "d\u0019gK\u0004\nj\u0010 C\u0003\u0011'\u0011m\u0002\u001bUE\t\u000fU\u001a#B-\u001aL5\u0011D?\u000eR\u001f$_-q`8Td/zQ\"\u0002j=\u0004H?3_N-EZ\u0010z;\u000e\u001f\u001c5Q->s\u000e\u0002d6yi\u001c\u0017l\u00061OU\u0002M,-b<\u0011F\u001a\u0007e\"\u000e{1\fB=-K\u0017\u000ft9]Y\u001f\"H\u0000";
      e[22] = "IV\u001b{z9G_\\s}\"\n^\u00112J1iGYoX/pY_u}\u0011W\u0000Sw'%ue\u0003op\u001fp]VXb\u0011FjyUt\u0014EzL j\u001a~tAr%1w[AP~g\u0014\u0000\fU`\u001f^iVo#\u001e\u001cK\u0002{k\u0017}CFT$\u000f`\nDp&5N_@W*=TPp[~";
      e[23] = "YNI_TbP@J\u0016\u0017oHHC\u0010]d_S\n\u0014An_QP\u0018VcI\u000f`\bWlWHG2V`W@J\u0015|uYDT\u0005PbTu]\u0001\\";
      e[24] = "X\u0017yUwjQ\u0019z\u001c4gI\u0011s\u001a~l^\n:\u001ebf^\b`\u0012ukHVW\u0014whZ\u0016p(ckO\u0019l>bf^\b`\u0012uk";
      e[25] = "q\u0019\u000f\u0018K`o\u0011\u0015W&zw\u0014\u001c\u001a\u0011|t\u0016";
      e[26] = void.class;
      f[26] = "java/lang/Void";
      e[27] = "\u001d\u0000O.B\u001d\u0003\bUa \u0001\u0004\u0015";
      e[28] = "\u000f7R#B6\u0011?Hl\u001f7\u00173E/B\u0010\u0011$A#\u0001";
      e[29] = "0f\u001d>\rH.n\u0007qEH4d\u001f6LStA\u001e1@I3h\u0005";
      e[30] = "*3H\u0002AZ*3_^MU0x_@M@7\t\u000e\u001d\u001b\u0001";
      e[31] = "\u001b\u0013tdVP\u0012\u001dw-\u0015]\n\u0015~+_V\u001d\u000e79NX\u001f\u0019j>RP\u0016RJ?\\X\u001d\u000fm#TQ\u000b>l#W[\u001d\u000e";
      e[32] = "9\n\u0017fS$-\f\u0012\u0017B=-\u0015\u001cPRTvQ\n/Y%8Y\u0000*<$+\u000e\u0000xL0-\u000bq";
      e[33] = "*/\u001bsV# 6\u00173$t.#gw\u001d`{:\u00169\u0015j~_";
      e[34] = "\rg*=7\r]&v{\r\u0014K1;:|\u001e*Mr\u001d|>\u001b&\u0017#t.\\-/'h\u000eWA\u00028d\b^W$&J\u0000#Tr%3!.w7\u0017L\u0016\nVr\u00017!Wb\u0014wi\u001d\tL2\u007foO\u0005b&}Q\u0013\u001dtr\u0003]\u001cXb\u0014\u0015I<*t;>vO\u0001Vq\u0017=.VSyGf@\u0018b1$b\u001fZ{I.}\r\\oq$d\u0001\u001c\u001d";
      e[35] = "\u001cFg\u0016\u001a\u000f\u0011\u0000rEp^\u001d\u0000B\u0003\u001fL\u0015\u0011m\u0005pA\u0012\u001az\u0016\u0000U\u0014\u001f\u000b\u0015\bK\u001b\u00031\u0007\n^\t|4@\u000b\t\u0015\rzH\u0001\fp";
      e[36] = "\u0016i\u0001;pp\u0016qDs\tp[oB/xB]f\\ \t:B*U'oeKe_K``\u001a/H57iJm:{w0VnA{ou\u001e\u0017";
      e[37] = "0YU=)i`\u0007K^(>  Z;*S,\u0004U/(#8\u0002P^";
      e[38] = "VF\u0018\u0014b\r\bJ\u0012\u0010RU\u0007^y\u000b4\\\u000eL~\n(^\u0003Mo\u001a?X\u0017]E\u0010R\u000eV^G\u000bnN\f\u0010Pj";
      e[39] = "\u0018\f\u000b\b\u000bnHMWN1}\u001f\n2\u001f^s\t\n\u0012\u00031r\b\u0006\u0003\u0018\u0000+\u0012\u0016Sr";
      e[40] = "\u001b\u001fUY/@\u0015\u001d\u000fMP\u001fI\u0005\u000bD<-\u001fAR\u001dkzT\u001b\rR?\n@\u001d\b#o\u001c\u001a\u0003\u0014\u0019a\u001e@\u0017k";
      e[41] = "\u000bQaM63\\K}[Z*I\u0017Ba;wU\u0001_C'\u0002\u000b\u000bMA\u0007uUQhXj1\u0018yO\u0005= \u001bx<m!-\u0004dq`g-9C`V .\u001c\u0003m\\j3\nGNO\u001a\u0002'_S\u00019\fYGCD\bw%D]d\u0007\u0004TZcF$\u0005\u001ekB_\u0007?.F3T\u001344Ro?a-\u001d\\7\\as\u001b\\\r^k3\u0000Y1N=4\u001f;";
      e[42] = "d\u007f\u001f\u000eJ\u001f#z\n\u001e6\u00192x\u0001?J\u0019>w\u0002dF\u00019`\u0002\u0014R\u0007<\u0011";
      e[43] = "\u0012~-m\u0017,\u0012fh%n8O|\u0016\"W,\u001aegl_&\u001f\u0000";
      e[44] = "Y$\u0019[-U\u0002w\u0003GTB\n0\u0005ST\u0001\r8\u0014B(F\b-\u0004>oX\u001b-D]o\u0006\u001d-~N6\\\u0012%\u000eZ0Yc";
      e[45] = "\u000bTa`\u000b*\u0006\u0016{)w6\u0016Vm1\u0012M\t\u0017=e\u001a<\fI02w";
      e[46] = "[<\u001b\u0011\u0017\u0015\u000e\u007f\u000bMnL\u001bo\u0015\f\u001fFz\u0013\\+\u001ffKx9\u0015\u0017v\fs\u0001\u0011\u000bV\u0007\u001f,\u000e\u0007P\u000e\t\n\u0010)Xs\n\\\u0013Py~)\u0019!/NZ\b\\7Ty\u0007<:A\nEY\u0012\u001cI\f\u0017U<\bK2KM*\\5>D\b<:#*dz*\u0015\b\u0015\u0017Q\b_!^v\u0006\rWq\u0003VJ%\u001c\bVR\u0006}g\u001f\u0004EE/\u001bH\u001eYSC";
      e[47] = "n\u00052XI0k[?\u000f$$dF\u000f\u0006D\"iA4\u0017J.4>l^\u0019|`Oi\u0000\u0014+\r";
      e[48] = "L\u0004\npM`\u001c\u0005\f)+Y@\tXd\u0013u3\u0019)(a66\u001f\u001aiM:\u0012\u0013\"[mn\u000b6(/Q@\b\u0004\rQLY1@\r,H8\u001b%S/\u0016C\n\u0017\u0014UokN\u0013\u0005wrU\u0011\u00187W\u001a`0\u0013/)Y~A\u0013#nyD7\u0014\"vzL-*QrO@#\u0005$gQ?\u0013C:\u0015\u0015a\u000f\u0013\u001a.G}\u0003\u0013h.I\u007f\u0016B\u000b.\u0017y\u0016x";
      e[49] = "d.4\u0013\u001f3n\u007f0U`gq,dW\r\f4xv\u0013\u0005}zp|\u0016`cz-oE\u0002j:<1+";
      e[50] = "_R\u001b\u0005\u0007/KT\u001et\u0005&RY\u0019\u000f)0IW\u0007\u0019#6T]}\u0004\n9^_\r\u0010\f</\t\u0018\u000fT!Q\r\fHW_";
      e[51] = "\u000b\u0017UzI\b\u0001\u000eY:;Q\u0019*L9GAb^L:\u0007N\u001cZX}\u00040";
      e[52] = "$\u0010a\u0004\u0002Xz\u001f/\u0005y_*\u001e\u007f\u001e\u0015mvX!EyY|_\"\u0014\b\\\"Ruy\u001dDw\rr\u0017\u0013X=]\u001fI\u0007\u00017\u001bdI\u001fD\u007fb";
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
            "me/mioclient/m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc"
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
         if (var6 != 'I' && var6 != 'N' && var6 != 223 && var6 != 255) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'h') {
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
            if (var6 == 'I') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'N') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 223) {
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
      int var2 = (var0 ^ -16367) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 116;
            case 1 -> 92;
            case 2 -> 189;
            case 3 -> 164;
            case 4 -> 157;
            case 5 -> 123;
            case 6 -> 76;
            case 7 -> 28;
            case 8 -> 217;
            case 9 -> 148;
            case 10 -> 136;
            case 11 -> 56;
            case 12 -> 144;
            case 13 -> 245;
            case 14 -> 171;
            case 15 -> 78;
            case 16 -> 222;
            case 17 -> 154;
            case 18 -> 68;
            case 19 -> 111;
            case 20 -> 221;
            case 21 -> 29;
            case 22 -> 98;
            case 23 -> 88;
            case 24 -> 14;
            case 25 -> 232;
            case 26 -> 155;
            case 27 -> 246;
            case 28 -> 117;
            case 29 -> 45;
            case 30 -> 43;
            case 31 -> 91;
            case 32 -> 61;
            case 33 -> 196;
            case 34 -> 93;
            case 35 -> 224;
            case 36 -> 169;
            case 37 -> 53;
            case 38 -> 134;
            case 39 -> 18;
            case 40 -> 96;
            case 41 -> 147;
            case 42 -> 32;
            case 43 -> 118;
            case 44 -> 85;
            case 45 -> 101;
            case 46 -> 159;
            case 47 -> 63;
            case 48 -> 114;
            case 49 -> 46;
            case 50 -> 181;
            case 51 -> 194;
            case 52 -> 22;
            case 53 -> 4;
            case 54 -> 203;
            case 55 -> 57;
            case 56 -> 188;
            case 57 -> 240;
            case 58 -> 36;
            case 59 -> 44;
            case 60 -> 209;
            case 61 -> 83;
            case 62 -> 249;
            case 63 -> 185;
            case 64 -> 158;
            case 65 -> 50;
            case 66 -> 6;
            case 67 -> 102;
            case 68 -> 66;
            case 69 -> 179;
            case 70 -> 251;
            case 71 -> 206;
            case 72 -> 128;
            case 73 -> 81;
            case 74 -> 40;
            case 75 -> 165;
            case 76 -> 135;
            case 77 -> 51;
            case 78 -> 58;
            case 79 -> 70;
            case 80 -> 247;
            case 81 -> 137;
            case 82 -> 90;
            case 83 -> 227;
            case 84 -> 199;
            case 85 -> 124;
            case 86 -> 82;
            case 87 -> 213;
            case 88 -> 160;
            case 89 -> 152;
            case 90 -> 183;
            case 91 -> 62;
            case 92 -> 35;
            case 93 -> 23;
            case 94 -> 112;
            case 95 -> 87;
            case 96 -> 41;
            case 97 -> 236;
            case 98 -> 73;
            case 99 -> 243;
            case 100 -> 94;
            case 101 -> 42;
            case 102 -> 127;
            case 103 -> 71;
            case 104 -> 27;
            case 105 -> 39;
            case 106 -> 110;
            case 107 -> 132;
            case 108 -> 65;
            case 109 -> 104;
            case 110 -> 204;
            case 111 -> 1;
            case 112 -> 106;
            case 113 -> 235;
            case 114 -> 142;
            case 115 -> 48;
            case 116 -> 100;
            case 117 -> 231;
            case 118 -> 129;
            case 119 -> 17;
            case 120 -> 95;
            case 121 -> 198;
            case 122 -> 0;
            case 123 -> 25;
            case 124 -> 233;
            case 125 -> 141;
            case 126 -> 239;
            case 127 -> 153;
            case 128 -> 172;
            case 129 -> 97;
            case 130 -> 86;
            case 131 -> 99;
            case 132 -> 7;
            case 133 -> 253;
            case 134 -> 72;
            case 135 -> 52;
            case 136 -> 182;
            case 137 -> 80;
            case 138 -> 212;
            case 139 -> 176;
            case 140 -> 195;
            case 141 -> 223;
            case 142 -> 248;
            case 143 -> 89;
            case 144 -> 238;
            case 145 -> 60;
            case 146 -> 254;
            case 147 -> 208;
            case 148 -> 8;
            case 149 -> 234;
            case 150 -> 201;
            case 151 -> 26;
            case 152 -> 140;
            case 153 -> 210;
            case 154 -> 31;
            case 155 -> 149;
            case 156 -> 11;
            case 157 -> 115;
            case 158 -> 109;
            case 159 -> 242;
            case 160 -> 229;
            case 161 -> 156;
            case 162 -> 205;
            case 163 -> 30;
            case 164 -> 163;
            case 165 -> 19;
            case 166 -> 215;
            case 167 -> 130;
            case 168 -> 237;
            case 169 -> 2;
            case 170 -> 252;
            case 171 -> 167;
            case 172 -> 191;
            case 173 -> 15;
            case 174 -> 12;
            case 175 -> 9;
            case 176 -> 121;
            case 177 -> 67;
            case 178 -> 175;
            case 179 -> 131;
            case 180 -> 125;
            case 181 -> 47;
            case 182 -> 64;
            case 183 -> 220;
            case 184 -> 241;
            case 185 -> 105;
            case 186 -> 170;
            case 187 -> 24;
            case 188 -> 226;
            case 189 -> 21;
            case 190 -> 54;
            case 191 -> 120;
            case 192 -> 143;
            case 193 -> 186;
            case 194 -> 180;
            case 195 -> 184;
            case 196 -> 133;
            case 197 -> 74;
            case 198 -> 190;
            case 199 -> 37;
            case 200 -> 5;
            case 201 -> 59;
            case 202 -> 211;
            case 203 -> 192;
            case 204 -> 244;
            case 205 -> 145;
            case 206 -> 216;
            case 207 -> 126;
            case 208 -> 207;
            case 209 -> 151;
            case 210 -> 197;
            case 211 -> 161;
            case 212 -> 3;
            case 213 -> 113;
            case 214 -> 139;
            case 215 -> 13;
            case 216 -> 38;
            case 217 -> 166;
            case 218 -> 20;
            case 219 -> 119;
            case 220 -> 230;
            case 221 -> 75;
            case 222 -> 228;
            case 223 -> 146;
            case 224 -> 150;
            case 225 -> 162;
            case 226 -> 168;
            case 227 -> 84;
            case 228 -> 79;
            case 229 -> 34;
            case 230 -> 103;
            case 231 -> 10;
            case 232 -> 193;
            case 233 -> 69;
            case 234 -> 173;
            case 235 -> 49;
            case 236 -> 218;
            case 237 -> 200;
            case 238 -> 122;
            case 239 -> 214;
            case 240 -> 77;
            case 241 -> 16;
            case 242 -> 250;
            case 243 -> 255;
            case 244 -> 174;
            case 245 -> 108;
            case 246 -> 177;
            case 247 -> 107;
            case 248 -> 178;
            case 249 -> 219;
            case 250 -> 187;
            case 251 -> 202;
            case 252 -> 138;
            case 253 -> 33;
            case 254 -> 225;
            default -> 55;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7469;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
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
               case 0 -> 46;
               case 1 -> 28;
               case 2 -> 25;
               case 3 -> 15;
               case 4 -> 32;
               case 5 -> 56;
               case 6 -> 20;
               case 7 -> 7;
               case 8 -> 29;
               case 9 -> 57;
               case 10 -> 40;
               case 11 -> 16;
               case 12 -> 36;
               case 13 -> 53;
               case 14 -> 61;
               case 15 -> 8;
               case 16 -> 58;
               case 17 -> 43;
               case 18 -> 13;
               case 19 -> 55;
               case 20 -> 19;
               case 21 -> 47;
               case 22 -> 48;
               case 23 -> 49;
               case 24 -> 37;
               case 25 -> 52;
               case 26 -> 34;
               case 27 -> 24;
               case 28 -> 14;
               case 29 -> 33;
               case 30 -> 12;
               case 31 -> 18;
               case 32 -> 5;
               case 33 -> 51;
               case 34 -> 9;
               case 35 -> 23;
               case 36 -> 42;
               case 37 -> 11;
               case 38 -> 59;
               case 39 -> 41;
               case 40 -> 30;
               case 41 -> 54;
               case 42 -> 60;
               case 43 -> 3;
               case 44 -> 2;
               case 45 -> 63;
               case 46 -> 6;
               case 47 -> 1;
               case 48 -> 10;
               case 49 -> 27;
               case 50 -> 21;
               case 51 -> 26;
               case 52 -> 45;
               case 53 -> 0;
               case 54 -> 39;
               case 55 -> 62;
               case 56 -> 4;
               case 57 -> 22;
               case 58 -> 50;
               case 59 -> 38;
               case 60 -> 44;
               case 61 -> 35;
               case 62 -> 31;
               default -> 17;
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

   public String parse(StringReader var1, int var2) {
      return a<"h">(var1, 3011329295884397L);
   }

   public static String m$$euM1EpojsklPMnKsqZYUbiGWcraFw2LKdL6HtaxYYjhNuUlvO25q2OSasPdOWo28OXzvXocmqgtkx2E5ff3HjMGd2uEI4aX18(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-50, -92, -52, 81, 58, -101, 111, -36, 33, 100, -103, -31, 96, 54, 96};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"Ô">(
         (Supplier<Suggestions>)() -> {
            YgMtlyKyTjjcnGs3fa4sQV6ycITncNqGbYLCgBaIy6yLZGtd6gShtFm1039CsIzZcy0H8x7mxAYpsB7YD9qf5cjluA9kpcEMm var2x = a<"h">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$HAOsLBln67ivaO05OnnNGcKBhsRJUSgJDKvKWsdSjDfYhVLWwp217mEcD1XbMfZvXQ0OHszvhVyEuQzElIpaUNNUIup75goW4,
               (v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm)a<"h">(
                  var1,
                  a(-16367, -13059),
                  v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm.class,
                  2490366813409248L
               ),
               3280565086965335L
            );

            try {
               a<"h">(
                  var2x,
                  (
                        ~(
                              (
                                    (a(28530, 5986587143201419865L) & a(10408, 1085376786821985668L)) << a(11972, 5535950381877769196L)
                                       | a(25825, 2083288666038204875L) >>> a(11972, 5535950381877769196L) & a(10408, 1085376786821985668L)
                                 )
                                 - (
                                    ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & a(10408, 1085376786821985668L)
                                 )
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> a(11972, 5535950381877769196L)
                              & a(10408, 1085376786821985668L)
                     )
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & a(10408, 1085376786821985668L)
                     ),
                  2890366526734066L
               );
            } catch (Throwable var6) {
            }

            Stream var3 = a<"h">(
               a<"h">((List)a<"h">(var2x, 2749507593136693L), 3202038070334058L),
               2clVljJRCQJbjif7omdchwHlBlBYJC5Nbtb7D33CeWvguFfuXUWrhxP60dJIXZZxzAev05L11xOoChOQF7omcBuSzZ9Ioc8oa::getName,
               3374076699582170L
            );

            try {
               return (Suggestions)a<"h">(a<"Ô">(var3, var2, 3698071909402447L), 3027647622281321L);
            } catch (Exception var5) {
               return null;
            }
         },
         m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg,
         2601111505781899L
      );
   }

   public static 2clVljJRCQJbjif7omdchwHlBlBYJC5Nbtb7D33CeWvguFfuXUWrhxP60dJIXZZxzAev05L11xOoChOQF7omcBuSzZ9Ioc8oa getPreset(
      CommandContext var0, String var1, String var2, int var3
   ) {
      v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm var4 = (v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm)a<"h">(
         var0, var1, v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm.class, 2490366813409248L
      );
      String var5 = (String)a<"h">(var0, var2, String.class, 2490366813409248L);
      Optional var6 = a<"h">(
         a<"h">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$HAOsLBln67ivaO05OnnNGcKBhsRJUSgJDKvKWsdSjDfYhVLWwp217mEcD1XbMfZvXQ0OHszvhVyEuQzElIpaUNNUIup75goW4,
            var4,
            3280565086965335L
         ),
         (Predicate<2clVljJRCQJbjif7omdchwHlBlBYJC5Nbtb7D33CeWvguFfuXUWrhxP60dJIXZZxzAev05L11xOoChOQF7omcBuSzZ9Ioc8oa>)var1x -> a<"h">(
            a<"h">(var1x, 2615805692407400L), var5, 3525956439099786L
         ),
         2405464773363458L
      );

      try {
         if (a<"h">(var6, 3592824254947010L)) {
            throw a<"h">(
               new DynamicCommandExceptionType(
                  var0x -> a<"Ô">(
                     new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                        .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(a<"Ô">(var0x, 2320306692284004L))
                        .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(a(-16368, 1496)),
                     2852446159387279L
                  )
               ),
               var5,
               3501452532939538L
            );
         }
      } catch (InvalidIdentifierException var7) {
         throw a(var7);
      }

      return (2clVljJRCQJbjif7omdchwHlBlBYJC5Nbtb7D33CeWvguFfuXUWrhxP60dJIXZZxzAev05L11xOoChOQF7omcBuSzZ9Ioc8oa)a<"h">(var6, 2383086261659316L);
   }
}
