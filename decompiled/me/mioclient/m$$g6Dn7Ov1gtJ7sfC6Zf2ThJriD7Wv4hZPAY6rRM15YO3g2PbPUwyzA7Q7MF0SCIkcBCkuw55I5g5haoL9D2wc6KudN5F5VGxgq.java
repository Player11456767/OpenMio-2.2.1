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
import me.mioclient.m..6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;

public final class m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public double m$$2ZPCnwQXfnx1MxiuUcO0rMpTU3o25KcSoagG8rGkXenR8pJNqZZrMvQfMUUM26cY0nuk8Q1rdWChwiecr5xoS2Ao7E9CApQ3F;
   public double m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu;
   public double m$$h99s7ELCgqePayhRahLasaYun24wKUKDW2gZlArM3JeCVOz35uXCJIC7CcBgSnpDJ6l6KQBu16fWWWCpiXJmCdjXk04kzosH1;
   public double m$$jm7JoZ2LUskWOpQcGEuBYWUvP7CxOpRpJzx4rfXL0WN0VPIpVNHMfPqCAbQz4AKkOhehdy1tVGpIbLdXdt5hD5V6EvXF8dMEp;
   public boolean m$$RJ0W9Qn3knBeatanyuXiiBRe8ztdqOxVFfanP815xW8YlImymCDDKWUWLm6Ges3LCy90qvPWUPoCbmhwau42E6Di7aztbwzAB;
   public boolean m$$GGVe7Py8t3RQ2M6qHF9xhURc8WdqvOmpgctnux74P7m0opMg7xNbIg6H0XhMIZpLQOdTr3QixBs1y00YrQ2GAneRWiehztihY;
   public boolean m$$Qhq9cLalAv1TjYVmgCZcI5ZknjRZJr63X3ujDJJsdoYE9An45Xiccu3lsQucJCcikVNZ5dOa7rsHNRm2rO9gtpA9eTsKePkeI;
   public boolean m$$DipCjVpiwSehryvICYJIyZ7b90gs70YrmYFxrstqND5tqtAHIs5cHbmaErp9girlZbxBg7eO5PXCoITIh1v9MnPqmXxWfK2TZ;
   public int m$$W1tqUwxz1JfJW9tbHPxqvwDrLvLBx8gZJPTMKw0oKwhK6PlRyh2Wv6YUmDU6kCHrqN6MH2JrnddHYdB0SXvyWnKMw3QV317jA;
   public int m$$rlqpLETviXIzJxKDFilTrgUfF2q6kRYhlXRAD5KAkbBYNknFMOcvTf18UUcbkVwSdR6QZv6DO8qUWIsO5AFXXuv5cU92sbJ9M;
   public float m$$Oeses8GO94Ci5Q1ptwVfgyW3hapve1TdEdQNSCqLNc6vvwUMblWs2iBG9Os4zgpPIM3pV38Yow30U7IACrcoOj79Zm0MNnU7Q;
   public float[] m$$ckIvqP5WjHernwxLJ9MTuSwLBkTXeXcMHUaAlYr5oxhMFwumgid6Eekqn6SImCmj7w3uGhh6PKYqm4V3vjoN3YmFrI1jyqoBc;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[41];
   public static final String[] h = new String[41];

   public m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq() {
      a<"C">(m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg, this, 1927936326197657L);
   }

   static {
      a();
      long var8 = 5666980025486341193L;
      long[] var14 = new long[10];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"XS148tWEOf3Z7svXjddX",2102553123>())
         .length();
      byte var10 = 0;

      label29:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"qosofQljifd0dsWGud7f",1754297718>()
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
            long var24 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var24;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[10];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        23677, 1862932146653083796L
                     );
                     long var0 = 3670934526398417534L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"rtEG0A2MLUxHHb4TopFM",1892043240>())
                        .length();
                     byte var2 = 0;

                     do {
                        int var19 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var19, var2)
                           .getBytes(
                              (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"0cwHkSny4zLdTIlbmixn",1091843532>()
                           );
                        var19 = var3++;
                        var24 = (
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
                        var10003 = -1;
                        var6[var19] = var24;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[3];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"e">(
                        b(40, 6926894514098656940L), 2667036149489936L
                     );
                     return;
                  }
                  break;
               default:
                  var10000[var10001] = var24;
                  if (var10 < var13) {
                     continue label29;
                  }

                  var13 = (var12 = (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"RIGHl0sUQrfwc82UB7J6",1549761425>())
                     .length();
                  var10 = 0;
            }

            byte var18 = var10;
            var10 += 8;
            var15 = var12.substring(var18, var10)
               .getBytes(
                  (String).m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ<"jJr2ajqcapgRcq9f3UBL",709478089>()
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
      int var3 = (var0 ^ (int)var1 ^ 22150) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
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
               var10 = b(912529852916101L);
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
               var21 = b(912529852916101L);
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
               var21 = b(912529852916101L);
            }
         }
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25837;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
         if (var6 != 'x' && var6 != 227 && var6 != 'w' && var6 != 228) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'C') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'e') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'x') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 227) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'w') {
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

   public static void a() {
      g[0] = "\u000b:>/\u0007\f\u00053y'\u0000\u0017H24f\u000f23-~\n\t2R\u000f%/;\r\u000e7I%\u0019\u0011#-U\u0018'\u0015.fT\u000e\u00074V\rb\u0017\u0007P\u0010\u0014&8\b5U\u0015@p,\u0006R\f \u0018&%\t\b#\u0007\u0005/3\u0016t%/\"4*`t9\u000b\u000f\u0011a1<,\u0007mr6\u00037\u0003gh3Z\u0012\u000eka\n\u0003";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "&/u\u00026.- dMJ7\" b\u0001t'";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "\u001f}\tVGA\u0011tN^@Z\\u\u0003\u001fI\u00186v\u0010tX\u001f\u0015lm\f]H1.}]\u001cz\u001aRURj\u0019%n\u0013St~3A\u0011I|cC-~t\u001dI@HEk{Y\u000bbf\f\u007f\u0019?^\u0017hmg\u0019{exE[\u0005-\u0012r\u001bIGpFTb\u00176*PX\u0018e\u0007|i\u000eh\u001b$__\\_";
      g[6] = boolean.class;
      h[6] = "java/lang/Boolean";
      g[7] = "EZ>\nm\u001dKSy\u0002j\u0006\u0006R4CW\u001bYGt\u00102BLQh/|=l\u0007e\u0012s+Ag(7R9\u0010\u0006J\u001fuD\u0018\ti\bk\u0001\u001ak\"\u000fi@G\u0007D\u000fE\u0011`K&4s#J\\EQ7\u001b@\r@\u00137$o\u0006R0hJn~G,=DK\fZ_t\u0014FrG6s%\u0019Hj&f";
      g[8] = "x/g\u001dJ|x/pAFsbdp_Ffe\u0015!\u0006\u001e#";
      g[9] = "#;x\r3%#;oQ?*9poO??>\u0001;\u0017h";
      g[10] = double.class;
      h[10] = "java/lang/Double";
      g[11] = "P\u001e\u0003F\u0015(^\u0017DN\u00123\u0013\u0016\t\u000fM0D0js3\u0017\\\u0017{sJ*{3yg:\u007fI#}F\u000b\"\u000b\u001f@mK\bg(Hm\u0013\u0003i\u0017\\^6td\u001d_n9\u0016KOdg\u001a\u0011\n\t{i(\u0017R.{r\u0019&Y.bb\u001ap[OxR\u0013qe>@_,\u007fm+u\u00130pVLnR4";
      g[12] = "d?kZ=9o0z\u0015\\7d;~O";
      g[13] = "S%?m\u001aNS%(1\u0016AIn(/\u0016TN\u001fy{E\u001f";
      g[14] = float.class;
      h[14] = "java/lang/Float";
      g[15] = "Y^\u0003\u0005:\u001eWWD\r=\u0005\u001aV\tL>=}O{\u0001g=Waz.f<mu\u0019\u0002e\u0010qLnX\u0014F|pZ<\u0006\u0007VQOQ\u001b=UZ\u0019\u0010%\u001b`v\u0014\u001e\u0004&b]n^\u001d\u0002Qs]\t\u001a\u0014q\u007fa>c\u0005\rlw;#Imy|\u001a\u001eB\fIc'\u0012'@Me,a8vND,\u000b";
      g[16] = "\bx77aC\bx kmL\u00123 umY\u0015Bq!8\u0012";
      g[17] = "MQ(Tp>MQ?\b|1W\u001a?\u0016|$PknB)o\u0007W0\u001bn$|\u0006dN$";
      g[18] = "b\u00077]/4l\u000epU(/!\u000f=\u0014,\u000fi\u001bI\u0003\u0004\u0016N2z\\\u00142M5cE\u00161I4Uaqoe\u0018_^\b#a\u0017\u007fH\u0012\feV~}\f*UZ-x\u0014\rY,@f\u000e\u000ff+c~4=>\nVQ5.l\u000bnG\u000blH4.u\n:d\u0013+Z\t\u001ez\u0006[V\u001f\u0010c#V^\u0000";
      g[19] = "sJc-e\n}C$%b\u00110BidT\u001dj\u001f;\u001aM0rl\u0004\u0007?\u0006px#&:\u0003G\u001f!0}\u0006h\u001e\f\u001a5=Yi\u000e\u0006^P-\u0017\t+G\u0001Dg$y5'K\u0019\u0017r|.NZ*w~.ph\u0018!<\u0010y}$%kW|\u001a\u000f\u0019_\twV\nre\u001dMk\t\u001aj\t{d\u007f#O";
      g[20] = "5}fh\u001a\u0010;t!`\u001d\u000bvul!E\u0007\u001bVxc\t6j^}p\u001d\u001c\u0002`\u001aM\u000bL\u0019s\u0002l\u0010\u0005\bY~4\u0010Ha]pF=L\u001b/pn\u00111(t\"`<4\u0014!>w\u0001J\u000bL<j?\r;p{a\u0019\u0014\u001e\\!F@\u001a\u0010j\rP7\u0014\u0015 &}'\u0011kK\u0002C@/\u0000u*_\u0006";
      g[21] = "\u0019\b=\u001dCfX\rh\f?dE\u001fl\u0016SV\u0011Y6N\u0006\u0001\u0019\u001f}\u0012\u0007p\u0015]l\f?0T\u0012oIN<\u0016\u0003qq";
      g[22] = ":g~\u0012s3{b+\u0003\u000f1fp/\u0019c\u000302vA6T7i\"\u00057kagw\u0001\u000f";
      g[23] = "03?\b\u0011?q6j\u0019m=l$n\u0003\u0001\u000f:f7[WX==c\u001fUgk36\u001bm";
      g[24] = "NS\u0018u\u001cdCFFtz<\u000b\u0005=_D)[u:*=;kW1R@)KY\u0011-Fcie\u0014^&\u001aZX\u001d\u007f\u0015eGx\u001eq(8YR!a* fX\u0002Q\u001dh|\u0012&~\u0015$\u0019\u0019?W\u0016\u001bCeG*7\u000b^\u0015${:5el#l\u0016\u0012|@E|5aiB\u0001U\b\u0005bI'\u0011F<JRC.\u00102\u001fV{";
      g[25] = "|\u0013?;=~=\u0016j*A| \u0004n0-NtB4hy\u0019|\u0004\u007f4yhpFn*A(1\tmo0$s\u0018sW";
      g[26] = "^O\u0017i|7\u001cH\u0011k\u0015}\u0019K{7yn\u001b@\u00193gv\u000f-";
      g[27] = "9|'(A\b:s}6+\u0014*./7l.}^N)N\u001bD}*lq\fT>Ink\n`Evlv\u000bmaQ\u0016q\u0000YHl\u0017\u0011\u001dZfp\u0013Y4YgF\u0014L8yPm2UOEIg-@1f|t\u0014H\u001cwer\fR=}9*+W*j@&2g@wX&7l3bz.U\u001b\u0003i{x9O\blz\u0016nG\u0018yotjY\u0000m\u0002";
      g[28] = "\u001b_5\u0014\u00056\u0003U \u0000=\"\u001cH2\rQ\u0010H\u000eiT\u0000G\u001bI?\u0017A~\bYj\u000f=";
      g[29] = "#d\\\f\u0001&'iX\f><pz\u0006\u0002R\u000e#?\\U>exk\u001d]\u00013v>\u0019e";
      g[30] = "\u0005\u0005~\thfS\u001caWUxBKW\b\u0011^\u0007\u0003!B\n\u007f7*{\u000f\fP\u000e6'\u000b>-/5F_eW/=n|<_\u0004=aN)o-!YB\u0004$<\u000boB7g\t\u0019/[1[_6S`o\u007f\"?Nq'!.\fBk($#\u000e b+Z,\bZL4\u007f\u0004)\u007fqeA\r).0k$W\u0000w\n0q_X\u001e";
      g[31] = "v\u001dv\u0015\u00128xZhHr96IGq+\u0007ETVB\"8~\u0007@w8\u001bZ\u0015Ue1\u0005~\u001f$\u001236z\u0019gV0cp\u0014%\u0014\u000e$z\u001a!x\u000b1q!Uf+d]$Yj\u000f$g\u0018sW.a ;g\u0015<\u001aj\u0006[P\u001e2!_#U\u001ed#\u0004dj61JU)Y\"gT\"i(\u001faf\thG\u001e#}T\u0019";
      g[32] = ">u\u000eK +{*[ND>)?\u0016\u001c\u001b\u001dFr\u001dR\u000f>km=F\u001f\u0011zJU\u001e;\u0001Uu\tP)\ne]\u0005l6jzP\u0000c'\">Z[F\u000b\u001eBI]Cu*TW\u000ed\u0000>wm\u0002m!\u001dLm>L?\u001du~\u001a\u001c\u0002*>/ o+\u001ffX-N)1e*!A\u0018%E\u007f4\"}!{z]^y'tsd\u001e!6~+[H/cz\u0013";
      g[33] = "a`k\u001b\u000eH e>\nrJ=w:\u0010\u001exi1`IB/oe&\u0015\r\u00106r7\rr\u0010>w8\bMI)f w";
      g[34] = "n-V4f\\/(\u0003%\u001a^2:\u0007?vlf|]g&;`(\u001b:e\u00049?\n\"\u001a\u00041:\u0005'%]&+\u001dX";
      g[35] = "N~T/|C\u000f{\u0001>\u0000A\u0012i\u0005$lsF/_}1$@{\u0019!\u007f\u001b\u0019l\b9\u0000\u001b\u0011i\u0007<?B\u0006x\u001fC";
      g[36] = "\u0016h/W<\rE.pV\u0003\u0017\u0007~g\u0016r\u001df\u0002.1r=WiK\u000fz-\u0010bs\u000bf\r\u001b\u000e^\u0014j\u000b\u0012\u0018x\nD\u0003o\u001b.\t=\"b8k;B\u0015F\u0019.-9\"\u001b-H[g\u001eE\u0003nSaLI-zQ_\u0010Q;./S\u001f\u0014-H9G?f;g\u0012xLM\u0019-;3-\u001a\u001c%k=K\u00125|Qf\u001e\u001am\u0015Po\u001bT?wTq\u0003@R";
      g[37] = "\u007fW,gC\u0014j\u0014b\u001d}@d\\\"%Q3t-nW\u00126r\u001e/{\u001e\u0012~&\u001d[J\u000b[,igd\bi\t\u0017z}1-\tj~\u001c\u001bHWi g\nz\u0010\u0013YON~\u00011Dq\u0011u3\u0011,D0~+ooZA~'(O`7y&0Lh-GU4yd#h !g\u001b\u0013.>S$\u001cL\u007f\u0003jeG\u0018yljg]\u0018,\u0010naR\u0011\u0015";
      g[38] = "\u00011v\u0005eM\u0005<r\u0005ZWR/,\u000b6e\u0005hwUj2\u0000=0\u000e%\rY*!\u0016Z";
      g[39] = "K\u000f- J\n\n\nx16\b\u0017\u0018|+Z:C^&s\rmF\u0001q7\u000eR\u0010\u000f$36";
      g[40] = "c\u0014\u0000;Cpg\u0019\u0004;|j0\nZ5\u0010XgJ\nhL\u000fa\u0013W)D07\u001d\u0002-|";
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
               case 0 -> 37;
               case 1 -> 28;
               case 2 -> 20;
               case 3 -> 38;
               case 4 -> 39;
               case 5 -> 55;
               case 6 -> 45;
               case 7 -> 42;
               case 8 -> 21;
               case 9 -> 40;
               case 10 -> 46;
               case 11 -> 6;
               case 12 -> 58;
               case 13 -> 52;
               case 14 -> 14;
               case 15 -> 48;
               case 16 -> 57;
               case 17 -> 31;
               case 18 -> 1;
               case 19 -> 50;
               case 20 -> 43;
               case 21 -> 7;
               case 22 -> 22;
               case 23 -> 27;
               case 24 -> 0;
               case 25 -> 26;
               case 26 -> 13;
               case 27 -> 62;
               case 28 -> 49;
               case 29 -> 5;
               case 30 -> 23;
               case 31 -> 30;
               case 32 -> 60;
               case 33 -> 61;
               case 34 -> 63;
               case 35 -> 15;
               case 36 -> 24;
               case 37 -> 9;
               case 38 -> 47;
               case 39 -> 4;
               case 40 -> 19;
               case 41 -> 51;
               case 42 -> 33;
               case 43 -> 10;
               case 44 -> 44;
               case 45 -> 16;
               case 46 -> 12;
               case 47 -> 11;
               case 48 -> 53;
               case 49 -> 18;
               case 50 -> 17;
               case 51 -> 35;
               case 52 -> 59;
               case 53 -> 29;
               case 54 -> 32;
               case 55 -> 54;
               case 56 -> 25;
               case 57 -> 34;
               case 58 -> 2;
               case 59 -> 41;
               case 60 -> 36;
               case 61 -> 3;
               case 62 -> 56;
               default -> 8;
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
            "me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq"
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
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 0
      // 02: getfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$GGVe7Py8t3RQ2M6qHF9xhURc8WdqvOmpgctnux74P7m0opMg7xNbIg6H0XhMIZpLQOdTr3QixBs1y00YrQ2GAneRWiehztihY Z
      // 05: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$Qhq9cLalAv1TjYVmgCZcI5ZknjRZJr63X3ujDJJsdoYE9An45Xiccu3lsQucJCcikVNZ5dOa7rsHNRm2rO9gtpA9eTsKePkeI Z
      // 08: aload 0
      // 09: getstatic me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0f: ldc2_w 2098766882315734
      // 12: invokedynamic C (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$GGVe7Py8t3RQ2M6qHF9xhURc8WdqvOmpgctnux74P7m0opMg7xNbIg6H0XhMIZpLQOdTr3QixBs1y00YrQ2GAneRWiehztihY Z
      // 1a: getstatic me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 20: ldc2_w 2858845324054837
      // 23: invokedynamic C (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifne 39
      // 2b: aload 0
      // 2c: getfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$RJ0W9Qn3knBeatanyuXiiBRe8ztdqOxVFfanP815xW8YlImymCDDKWUWLm6Ges3LCy90qvPWUPoCbmhwau42E6Di7aztbwzAB Z
      // 2f: ifeq 61
      // 32: goto 39
      // 35: invokestatic me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 38: athrow
      // 39: aload 0
      // 3a: bipush 0
      // 3b: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$rlqpLETviXIzJxKDFilTrgUfF2q6kRYhlXRAD5KAkbBYNknFMOcvTf18UUcbkVwSdR6QZv6DO8qUWIsO5AFXXuv5cU92sbJ9M I
      // 3e: aload 0
      // 3f: dup
      // 40: getfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$W1tqUwxz1JfJW9tbHPxqvwDrLvLBx8gZJPTMKw0oKwhK6PlRyh2Wv6YUmDU6kCHrqN6MH2JrnddHYdB0SXvyWnKMw3QV317jA I
      // 43: bipush 1
      // 44: iadd
      // 45: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$W1tqUwxz1JfJW9tbHPxqvwDrLvLBx8gZJPTMKw0oKwhK6PlRyh2Wv6YUmDU6kCHrqN6MH2JrnddHYdB0SXvyWnKMw3QV317jA I
      // 48: aload 0
      // 49: getstatic me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4f: ldc2_w 2733655325487434
      // 52: invokedynamic C (Ljava/lang/Object;J)D bsm=me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$jm7JoZ2LUskWOpQcGEuBYWUvP7CxOpRpJzx4rfXL0WN0VPIpVNHMfPqCAbQz4AKkOhehdy1tVGpIbLdXdt5hD5V6EvXF8dMEp D
      // 5a: goto 70
      // 5d: invokestatic me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 60: athrow
      // 61: aload 0
      // 62: bipush 0
      // 63: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$W1tqUwxz1JfJW9tbHPxqvwDrLvLBx8gZJPTMKw0oKwhK6PlRyh2Wv6YUmDU6kCHrqN6MH2JrnddHYdB0SXvyWnKMw3QV317jA I
      // 66: aload 0
      // 67: dup
      // 68: getfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$rlqpLETviXIzJxKDFilTrgUfF2q6kRYhlXRAD5KAkbBYNknFMOcvTf18UUcbkVwSdR6QZv6DO8qUWIsO5AFXXuv5cU92sbJ9M I
      // 6b: bipush 1
      // 6c: iadd
      // 6d: putfield me/mioclient/m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq.m$$rlqpLETviXIzJxKDFilTrgUfF2q6kRYhlXRAD5KAkbBYNknFMOcvTf18UUcbkVwSdR6QZv6DO8qUWIsO5AFXXuv5cU92sbJ9M I
      // 70: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC var1
   ) {
      try {
         if (a<"C">(var1, 2226128566140502L)
            == 6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY
            )
          {
            return;
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      double var2 = m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_6036
         - a<"C">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2733655325487434L);

      try {
         if (a<"C">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 2858845324054837L)) {
            this.m$$Oeses8GO94Ci5Q1ptwVfgyW3hapve1TdEdQNSCqLNc6vvwUMblWs2iBG9Os4zgpPIM3pV38Yow30U7IACrcoOj79Zm0MNnU7Q = 0.0F;
            return;
         }
      } catch (InvalidIdentifierException var5) {
         throw a(var5);
      }

      try {
         if (var2 > 0.0) {
            this.m$$Oeses8GO94Ci5Q1ptwVfgyW3hapve1TdEdQNSCqLNc6vvwUMblWs2iBG9Os4zgpPIM3pV38Yow30U7IACrcoOj79Zm0MNnU7Q += (float)var2;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var1
   ) {
      try {
         if (a<"C">(var1, 1709416366738680L)) {
            return;
         }
      } catch (InvalidIdentifierException var6) {
         throw a(var6);
      }

      if (a<"C">(var1, 2164464746562753L) instanceof PlayerMoveC2SPacket var2) {
         try {
            this.m$$RJ0W9Qn3knBeatanyuXiiBRe8ztdqOxVFfanP815xW8YlImymCDDKWUWLm6Ges3LCy90qvPWUPoCbmhwau42E6Di7aztbwzAB = a<"C">(var2, 2793693014356878L);
            if (a<"C">(var2, 1614568304429415L)) {
               this.m$$2ZPCnwQXfnx1MxiuUcO0rMpTU3o25KcSoagG8rGkXenR8pJNqZZrMvQfMUUM26cY0nuk8Q1rdWChwiecr5xoS2Ao7E9CApQ3F = a<"C">(var2, 0.0, 2498654683861189L);
               this.m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu = a<"C">(var2, 0.0, 2371320466594917L);
               this.m$$h99s7ELCgqePayhRahLasaYun24wKUKDW2gZlArM3JeCVOz35uXCJIC7CcBgSnpDJ6l6KQBu16fWWWCpiXJmCdjXk04kzosH1 = a<"C">(var2, 0.0, 2432463657820902L);
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }

         try {
            if (a<"C">(var2, 1623833234619362L)) {
               float[] var10001 = new float[(
                        (int)(
                              b(11236, 742848461955136867L)
                                 - (
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       & a(25451, 5474725481054799747L)
                                 )
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> a(25847, 5270295760189227035L)
                              & a(25451, 5474725481054799747L)
                              & a(25451, 5474725481054799747L)
                     )
                     << a(25847, 5270295760189227035L)
                  | (int)(
                        b(19005, 2297153885141245115L)
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> a(25847, 5270295760189227035L)
                                 & a(25451, 5474725481054799747L)
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(25451, 5474725481054799747L)
                        & a(25451, 5474725481054799747L)];
               var10001[0] = a<"C">(var2, 0.0F, 1501104514801424L);
               var10001[1] = a<"C">(var2, 0.0F, 1763559069843786L);
               this.m$$ckIvqP5WjHernwxLJ9MTuSwLBkTXeXcMHUaAlYr5oxhMFwumgid6Eekqn6SImCmj7w3uGhh6PKYqm4V3vjoN3YmFrI1jyqoBc = var10001;
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }
      }

      if (a<"C">(var1, 2164464746562753L) instanceof ClientCommandC2SPacket var9) {
         try {
            if (a<"C">(var9, 2029075724350595L) == Mode.field_12979) {
               this.m$$DipCjVpiwSehryvICYJIyZ7b90gs70YrmYFxrstqND5tqtAHIs5cHbmaErp9girlZbxBg7eO5PXCoITIh1v9MnPqmXxWfK2TZ = true;
               return;
            }
         } catch (InvalidIdentifierException var7) {
            throw a(var7);
         }

         try {
            if (a<"C">(var9, 2029075724350595L) == Mode.field_12984) {
               this.m$$DipCjVpiwSehryvICYJIyZ7b90gs70YrmYFxrstqND5tqtAHIs5cHbmaErp9girlZbxBg7eO5PXCoITIh1v9MnPqmXxWfK2TZ = false;
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }
   }

   public void m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(Runnable var1, int var2) {
      boolean var3 = a<"C">(
         92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$YsXNhQ7xCZVKwqTEQDjU3IULYhwMUtShwWKmtnE03pp8J2HmsN6t6yvCXj8TY2M4sTpzceyZAZEmcxBpeGeZlPP5vz4VJnzfl,
         (
               (
                     (
                                 a(23676, 3179549216796391570L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              + var2
                           >>> a(10980, 5494811631793884683L)
                        | (
                                 a(16634, 216553154892833823L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              + var2
                           << a(11937, 228068303008582213L)
                  )
                  ^ var2 >>> 4
            )
            - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         2253535017433336L
      );

      try {
         if (var3) {
            a<"e">(
               new ClientCommandC2SPacket(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, Mode.field_12984
               ),
               2580040699370664L
            );
            a<"C">(var1, 1882033188213657L);
            a<"e">(
               new ClientCommandC2SPacket(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, Mode.field_12979
               ),
               2580040699370664L
            );
            return;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      a<"C">(var1, 1882033188213657L);
   }

   public void m$$VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR(float var1, int var2) {
      this.m$$Oeses8GO94Ci5Q1ptwVfgyW3hapve1TdEdQNSCqLNc6vvwUMblWs2iBG9Os4zgpPIM3pV38Yow30U7IACrcoOj79Zm0MNnU7Q = var1;
   }

   public double m$$yG7Vzn7UI3rX3AW1QetNZ1G1mwmbS3FV2xQUWBUSh6rFC9CJ6JnYCV1D0IlfuXaCj8eV1eoOwyYwQa6gHrql94o7iXneNX3PQ(int var1) {
      return this.m$$2ZPCnwQXfnx1MxiuUcO0rMpTU3o25KcSoagG8rGkXenR8pJNqZZrMvQfMUUM26cY0nuk8Q1rdWChwiecr5xoS2Ao7E9CApQ3F;
   }

   public double m$$zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe(int var1) {
      return this.m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu;
   }

   public void m$$PflPiH1vUXcqhm2PHR71yV2HvSE1I49t7ezfuCSHxe1eRNEDNvute14oW31A8qCsUs5TfpVZYDUYbcuzf88HgajRExqTk1pCf(Runnable var1) {
      boolean var10000;
      label30: {
         try {
            if (!a<"C">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$YsXNhQ7xCZVKwqTEQDjU3IULYhwMUtShwWKmtnE03pp8J2HmsN6t6yvCXj8TY2M4sTpzceyZAZEmcxBpeGeZlPP5vz4VJnzfl,
               a(10405, 947228862375644238L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & a(6973, 1259467813114413008L)
                     )
                     + (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> a(32232, 3789303519378348290L)
                           & a(25451, 5474725481054799747L)
                     )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               2253535017433336L
            )) {
               var10000 = true;
               break label30;
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }

         var10000 = false;
      }

      boolean var2 = var10000;

      try {
         if (var2) {
            a<"e">(
               new ClientCommandC2SPacket(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, Mode.field_12979
               ),
               2580040699370664L
            );
            a<"C">(var1, 1882033188213657L);
            a<"e">(
               new ClientCommandC2SPacket(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, Mode.field_12984
               ),
               2580040699370664L
            );
            return;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      a<"C">(var1, 1882033188213657L);
   }

   public double m$$Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm(int var1) {
      return this.m$$h99s7ELCgqePayhRahLasaYun24wKUKDW2gZlArM3JeCVOz35uXCJIC7CcBgSnpDJ6l6KQBu16fWWWCpiXJmCdjXk04kzosH1;
   }

   public Vec3d m$$Ks1zqJrOi1BgjeTLFIWErswZ9s2wSrwS3vh3sIZ7atQEgoquJ1f136sQvfmDj0H8kOW4JgBEeoWuOY2Z9rVtyRZK0SswXJnFq(int var1) {
      return new Vec3d(
         this.m$$2ZPCnwQXfnx1MxiuUcO0rMpTU3o25KcSoagG8rGkXenR8pJNqZZrMvQfMUUM26cY0nuk8Q1rdWChwiecr5xoS2Ao7E9CApQ3F,
         this.m$$t3zMqM5GOLIK0Oqi0ZzKN5M4ASmiAn4GEXzlojtUDk3l37DzxUEGyj7yqAaPjAhJI7ET7dFxUG6YLcI8gpOdmuGtGwajAtKDu,
         this.m$$h99s7ELCgqePayhRahLasaYun24wKUKDW2gZlArM3JeCVOz35uXCJIC7CcBgSnpDJ6l6KQBu16fWWWCpiXJmCdjXk04kzosH1
      );
   }

   public boolean m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33(int var1) {
      return this.m$$RJ0W9Qn3knBeatanyuXiiBRe8ztdqOxVFfanP815xW8YlImymCDDKWUWLm6Ges3LCy90qvPWUPoCbmhwau42E6Di7aztbwzAB;
   }

   public boolean m$$MefayKAJn18B4WzwjFh4v35nN8sQfK7zrI1zUFQnbPylUAKvIfqUxTU180HoWAtFwAfzkRmcnC1Zxt1pVKZq4TPabjkEUgfSo(int var1) {
      return this.m$$Qhq9cLalAv1TjYVmgCZcI5ZknjRZJr63X3ujDJJsdoYE9An45Xiccu3lsQucJCcikVNZ5dOa7rsHNRm2rO9gtpA9eTsKePkeI;
   }

   public int m$$sHMiMTXxkatGLjJiJAKKF6GnEhX1J5guShPaCxxXOFTeFS32MDDccX9TEiJDMUaoJhXH5CSv07sj8eNcXiffjJAtiFQD5EVfZ(int var1) {
      return this.m$$W1tqUwxz1JfJW9tbHPxqvwDrLvLBx8gZJPTMKw0oKwhK6PlRyh2Wv6YUmDU6kCHrqN6MH2JrnddHYdB0SXvyWnKMw3QV317jA;
   }

   public boolean m$$z6WNKiqxCmfvQlSBwQ94wRXnezeYhFiFz9wKlIkq3A7lGMOR1i9yYLbNLmzvnGmNAvRfsNxev6Ny34LEgLkCAdebh1MkTvHdX(int var1) {
      return this.m$$DipCjVpiwSehryvICYJIyZ7b90gs70YrmYFxrstqND5tqtAHIs5cHbmaErp9girlZbxBg7eO5PXCoITIh1v9MnPqmXxWfK2TZ;
   }

   public float[] m$$tagGTbwnVnJucjP1BAgDzU71QVWpez04ay3Hz9NKrklX9aIJmKBiX5j838zzQNtHXhHPJwdvwNOomsJANEp7U37jsQ2PV8NrV(int var1) {
      return this.m$$ckIvqP5WjHernwxLJ9MTuSwLBkTXeXcMHUaAlYr5oxhMFwumgid6Eekqn6SImCmj7w3uGhh6PKYqm4V3vjoN3YmFrI1jyqoBc;
   }

   public float m$$tQzKMxUjFH9uRZjhKMcY8q3DfZQwOe8agGk67vEKJw2wSstcz0mKFZVYsuXcd2YFZodE1Ei2NQ5XNaRInXnVLJh5iWz2Xs1sd(int var1) {
      return this.m$$Oeses8GO94Ci5Q1ptwVfgyW3hapve1TdEdQNSCqLNc6vvwUMblWs2iBG9Os4zgpPIM3pV38Yow30U7IACrcoOj79Zm0MNnU7Q;
   }

   public double m$$sXzAyHiuiBt9c04bpnJDNZM8LR6xQrH3QjC4OtacZEDFXmUA7PbsysKY0dZc81gBGJx5TJcYR52l8nOUyCsPmav0tRffXfmsE(int var1) {
      return this.m$$jm7JoZ2LUskWOpQcGEuBYWUvP7CxOpRpJzx4rfXL0WN0VPIpVNHMfPqCAbQz4AKkOhehdy1tVGpIbLdXdt5hD5V6EvXF8dMEp;
   }

   public static String m$$8Xjzgv09h01EqtxdJH51mRNonalFG7oW4jspG717aVwvZxsjRrm8Dl9j5THSmnZaTIHTmPI2lK5LUPvllYKrakFFNrmWBqGhQ(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{81, 62, 12, 106, 110, -67, 82, -121, 13, 35, 61, -103, 101, 32, -112, 35, -34};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public int m$$y89L3rvdo90m8UUMsS3eUm0tyT7I9p9btYYI8J4DPeTo70pkJvrG2jHzgLWuJjT1IIAZsBmrm19HkDuAOTjRFXLr27oymKRZH(int var1) {
      return this.m$$rlqpLETviXIzJxKDFilTrgUfF2q6kRYhlXRAD5KAkbBYNknFMOcvTf18UUcbkVwSdR6QZv6DO8qUWIsO5AFXXuv5cU92sbJ9M;
   }
}
