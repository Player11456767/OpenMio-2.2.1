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
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..GM2iOa3Dbn5qqD1k9xJMmpL5DxbgZpUBXcgnUGH1SCsNJaFBsQpzKkrQbdZMfL9DxPyJUQn1ek09yN11Wwd0mu4fZuUjdheV4;
import me.mioclient.m..MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S;
import me.mioclient.m..QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC;
import me.mioclient.m..XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL
   implements GM2iOa3Dbn5qqD1k9xJMmpL5DxbgZpUBXcgnUGH1SCsNJaFBsQpzKkrQbdZMfL9DxPyJUQn1ek09yN11Wwd0mu4fZuUjdheV4 {
   public static final Mutable m$$n6NltfX2X629towtnLo068OPWDlqrisvrUBgDGqyw9LknXyx4sJY4CrqrlvGeFkla5fntREjblwMXYB9Qm3dXkbuY6LrfCuUG;
   public static nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8;
   public final XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA;
   public Direction m$$lmJieCPXPsdKQkDYDmxKGS1LXtiNPl3nkT5XGEpOg09Y9wyjLDSCYunANmnCnW48iWL77y6ab5RHqmBuQs3Omw6uEn4W6Tyg3;
   public Vec3d m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu;
   public float m$$VpI0qjUHaK9dSSEx5JEShTcNIDvrz6V5NZvwP1JVbLWAOUgWd3OZMyHI4Y06G6AiGsrZ3LjnVjozxuNZf1UFivLVoaG6BeOgt;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final long[] e;
   public static final Long[] f;
   public static final Object[] g = new Object[83];
   public static final String[] h = new String[83];

   public m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL(
      XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK var1
   ) {
      this.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA = var1;
   }

   static {
      a();
      long var8 = 615838404452417891L;
      long[] var14 = new long[62];
      int var11 = 0;
      String var12;
      int var13 = (var12 = (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"6SfRE3uSNiwlsPg7h3yY",1329373442>())
         .length();
      byte var10 = 0;

      label38:
      while (true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10)
            .getBytes(
               (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"rkc9TcHgPAFzqkFkISYT",1335492102>()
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
            long var30 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var30;
                  if (var10 >= var13) {
                     c = var14;
                     d = new Integer[62];
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                        7464, 7612937622570183799L
                     );
                     long var0 = 6935086438496295041L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4;
                     int var5 = (var4 = (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"hcb86ev9FPPNXxBJZWiQ",1006269110>())
                        .length();
                     byte var2 = 0;

                     label28:
                     while (true) {
                        int var21 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var21, var2)
                           .getBytes(
                              (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"3Y06g8NYi9d1jGiOXjy7",288750868>()
                           );
                        var10000 = var6;
                        var21 = var3++;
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
                           var30 = var10002 ^ var0;
                           switch (var10003) {
                              case 0:
                                 var10000[var21] = var30;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Long[6];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"B">(
                                       b(15273, 1839600395339850930L), 5393248818107332L
                                    );
                                    m$$n6NltfX2X629towtnLo068OPWDlqrisvrUBgDGqyw9LknXyx4sJY4CrqrlvGeFkla5fntREjblwMXYB9Qm3dXkbuY6LrfCuUG = new Mutable();
                                    m$$Tp51MiDFTcoSJbuRRMLenwZQdb3MEigl4jR2DPp48e6CyGQBNjRyvWDB0eqiQwyt5GuEswUz86lKb7hko40B9MRlczgUxuAK8 = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                       .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                          nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                       );
                                    return;
                                 }
                                 break;
                              default:
                                 var10000[var21] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var5 = (var4 = (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"RvCPKr9vQrndyafC7TXX",1043428381>())
                                    .length();
                                 var2 = 0;
                           }

                           byte var23 = var2;
                           var2 += 8;
                           var7 = var4.substring(var23, var2)
                              .getBytes(
                                 (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"sctvCYteyZrt74a9PbXR",1571676965>()
                              );
                           var10000 = var6;
                           var21 = var3++;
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
                  var10000[var10001] = var30;
                  if (var10 < var13) {
                     continue label38;
                  }

                  var13 = (var12 = (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"C8tbMvII5Z6YDwrZXZIZ",1453390620>())
                     .length();
                  var10 = 0;
            }

            byte var20 = var10;
            var10 += 8;
            var15 = var12.substring(var20, var10)
               .getBytes(
                  (String).m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll<"y9tWr5QvmC3Fu6lxUeeR",1338265576>()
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

   public static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24346) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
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
               var10 = b(858429180748668L);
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
               var21 = b(858429180748668L);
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
               var21 = b(858429180748668L);
            }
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
            "me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      g[0] = "B\u0006&Z.\u001eL\u000faR)\u0005\u0001\u000e,\u0013\n\u0000W\u0007J\u000et@H,Et\t(bZAz\u000b\u0003\u001b\u000b;p\u0014DgTzc\u0012!n0L`5\u001e\u0017QeX?\u001ej\u0002esq7}\r]t,(a0?z$\tK\u000ebu\u0006DB.dR\u00037z\u0001?E\u0010<L-Q[6\u0012X7yR*+JPb\u0004\u0014";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = float.class;
      h[2] = "java/lang/Float";
      g[3] = "e*wtDAe*`(HN\u007fa`6H[x\u00101i\u001a\u0010/,o;Z[T}0i\u0010";
      g[4] = double.class;
      h[4] = "java/lang/Double";
      g[5] = "\\]RFI\u0002\\]E\u001aE\rF\u0016E\u0004E\u0018Ag\u0017[\u0014R";
      g[6] = "=G\u0014\u001eqV=G\u0003B}Y'\f\u0003\\}L }R\u0004/";
      g[7] = "y%9\u001a/jw,~\u0012(q:-3S\u000eMz\nyD\u007fdb,$E3|l\u0001Q.1A}yZA\u0001sQ,fA\u0003bs\u000b`-\b@c\u0005v&\u0002vm\u0011'\u001d'vQ&m<p0Nys\u0019\"PUt_6\no-\u0018 5vha\u0019$\u0019qQ`&B.\u0003nzrv6\u001erZ\u0017p$\n";
      g[8] = "B\u000eq\u0004XxB\u000efXTwXEfFTb_47\u0019\u0006)";
      g[9] = "-JJ\u001fhk&E[P\u000fi3N[\u001b4";
      g[10] = "9\u0007\u0016}\t]2\b\u00072a]<\u0007\u0014";
      g[11] = "C|\u000e'\nvMuI/\rm\u0000t\u0004n\u000e~D.L\u0005$sLwp!\u0004\\cxB\u000b\u0006ufmq\u0002\u000bu`Jk'Wkl.E:3vIsf,\u000eqM]s;V]Aq\u0016\u001c0 \u0016]N\u0019[sYMU}\u0005(\u0017(d%*-[/R.\u000bj]aQ27\u007f[[n;;`gzI\fV";
      g[12] = "\u001fF'\u0007\n6\u0014I6Hk8\u001fB2\u0012";
      g[13] = "\u001a\"%\u000fWx\u0004*?@0y\u001512\u001a\u0016\u007f";
      g[14] = boolean.class;
      h[14] = "java/lang/Boolean";
      g[15] = "&\u001bDe:C(\u0012\u0003m=Xe\u0013N,\u0005o\u0003\u000e?F\u0006{\u001c:)a7z\u0003G&O\u0016k\f\u0007Ykd\u001f<5\u0003\u007f<F\u001c*8y4\u001a\t\u0014\u000fI0[;\u0012\u0001\u007fb\u0019#8[x!\u001er\u0016Rm\u0018^\u0000&\u001d;\u0002M H\u001azc\u0014*K\u0006Efc\r:\f]ge\u001d('O\u001cM>L:\\ ";
      g[16] = "7&";
      g[17] = "\u000bX.N$\r\u000bX9\u0012(\u0002\u0011\u00139\f(\u0017\u0016bhS|T";
      g[18] = "w\u00158m]4i\u001d\"\"?(n\u0000";
      g[19] = "m\u0011E\u0006`~m\u0011RZlqwZRDldp+\u0006\u001c;";
      g[20] = "GAQ\u0010B-IH\u0016\u0018E6\u0004I[YJ\u0013\u007fV\u00115L\u0013\u001etJ\u0010~,BL&\u001a\\0oV:'b4b\u001d;1B\u0015\u001av\r(Bq\\oI\u0007M\u0014\u0019n/Oi'\u001ewO'c\u0004EsL8@\u000e\u007fm\u001b\u001aj\u0003xQ\u000fK|*Cj\u000e\u000ey\rK\u0016\u001d\tF\u0016O\u001c\u0007\f\u001f3B\u0010\u000e5F";
      g[21] = long.class;
      h[21] = "java/lang/Long";
      g[22] = "{5oE|eu<(M{~8=e\f@Ao6.kEkr!\u0013{XE~\u001f+X _o5\u0005IOaE\u0000\u0016Jv=Ud1Ps_q>\u000bzv{S:\u0006\u001dEnY4\u0016KsB[%plpxe\u00133\\OA/\u0007\u0012c\u007f}f'\u0019k|BD\u001c#@Ao&f\u0016ZWOQd\"[q";
      g[23] = "\"ef<\u0017L\u0014@f<\u0000\u0010\u0018O|w\u0000\u000e\u0018Z{\u0006QQL\u00193";
      g[24] = "b\u0006?f3\u001bl\u000fxn4\u0000!\u000e5/\t\rA\u0011(Hb\u0010X\u0012[ll\"k\u0001YGm\u001fV\u0005Gf\f\u0003h\u000fBJ\">[\u0000b267{,\\>l\u001eCQ);\u001d9[\u001aXno=fZ h\n=w3 _,'\\'Yl?\u0016w&R\u007f1\u0004~\u0002V:h8=*K>6\u001dD3XQ<";
      g[25] = "v6/[@+}9>\u0014,(s;<[\u0000";
      g[26] = "00/Btl>9hJsws8%\u000bLy$\u001a6\u001a_T\u001c\u001dRVPs\u0016\u001d7@*Nh\u0011qvkk'/7jTE1,war{\r\u0017k\u001esE%gRGRD\b0bvkL\n\u000fk\u007fSn\u0011\feJ(Y'?l`O{\u0019 DE/L64@zP{\b\u001dPAgG\n\rCy^";
      g[27] = "\u001aJ0\u001bfk\u0014Cw\u0013apYB:Ryu1\u001c,/AmNkL/zR4Ex\u001a>J>[r3g~\u0004h.\u001caoD\u0018*\u0007;h\u0005ys\u001bhvA\u0019S\u001buFBu]Am]8g(\"xF<}{/ZN\u000fXZ=w|\u0003i,\u0001UA0NQ\u001eF]\u0003GoO7W:jU\u0017e";
      g[28] = "\u0003GH$#+\u0003G_x/$\u0019\f_f/1\u001e}\u000e9v";
      g[29] = "rT,\fI`|]k\u0004N{1\\&Exe\\HcRxjIbQ\u0019\u0010CPyC\u001bI@MS;.\u0015}m{OYoiVZH(tUYCr+\u00167SdR\u001bkyGGD*\u0010Xmvu\u0015K=Ih;\bJdneW;hugbX\u000bgG/wF\fO^yS5\u0016ieNa0\u0007k";
      g[30] = "{\u00192\u000e-\\{\u0019%R!SaR%L!Ff#t\u0017t\u0007";
      g[31] = "S%8\u001cY\u0016S%/@U\u0019In/^U\fN\u001f\u007f\u000b\u0002J";
      g[32] = "\\'\b`\bG\\'\u001f<\u0004HFl\u001f\"\u0004]A\u001dNx]\u001e";
      g[33] = "\\5\u0019\u007f~\u0006W:\b0\u0014\u0005C6\u0003{";
      g[34] = "\u001aD`\f+\"\u001aDwP'-\u0000\u000fwN'8\u0007~\"\u0011~";
      g[35] = "z`1^4\u001bz`&\u00028\u0014`+&\u001c8\u0001gZwClB0f)\u0011*\u0001K7vEj";
      g[36] = "I\u0012+q\u000e\u0013\u0016Q`\u0018\u0002\u0007ZM>e\u001cN\u001b\u0017a!\ri\u0017Q`~8[\u000eL\u0010@\u000eD\u000bq6y L\u0011FjG\u0001\u001b5F6q;S\u0019E\u001c]Wy6W!uW\u0016\rZ*J,I\u0018\u001a\u001f}\u001al\u0016g<$ZZ;d\u0000q\u0006DIc;f\u0002a\u0019tdw\u001f`0h?y\tj)aZ!XJKVb{\u001aE\u0014*` \u000bN\u000b\u0017(z\u0018\u0012v";
      g[37] = ":\t\u0019$\u00075k\t\u0002$b6xL\u0019+Z\u0016\u001a\n\r+\u001d?5\u001e?m^0\u000e+#s\u0006\u0001\u00068\u0004D/5o\u001c>)\u0001=%\u000e1k&#1'\u0002I.\u0010k)\u0010Q\u0006\u000f(.\u001bL_le\u0005<+X#d$#g\u001c\u0014\u001f$\u001bN\u000f,\u0017\u0011\u000b-:\u0019(?Yk)?8\u001f-(%>\u0012_:\u0015_-.\u0007\u001ei\u0002j9P`,]2i\u001cXv\u001f=6`\u000bp\u00183i\u001d_rR.T";
      g[38] = "GR\f\u0003\u001d0BR\u000eIw3\u0010G\u0017^\u001b\u0001D\u0003N\u0001MVFUM\u0002\u00073\u0003E\u0010\u0007wm\u0013\u0001LI\u0012(\u0003\\I9L8G\u0000\u0007\\\t(\u001a\u0005w\u0003\u001e-GQ\u0011\u0006\u001e/\r;";
      g[39] = "\ffR4@PXd\u0018)}F\u0000eT=\u001cK\u001c\u0003\u0018;\u0014F\u0017=\u00189AFg2X,CS\u0018z\u0016m\u0002-";
      g[40] = ",.p{\u0018\u0005xlk#c\u0017.pw+\u0018i)ef=\u001d\u0017y%kvc";
      g[41] = "\u0010(\u0004!Cn\u00159\b,)z^o+~\u0016E\by\u0011(KE\u0019&+\u000f\u0017F\u0012\u001b\u0004\u0016R{\"\u00051\bTq\r?3'f]=s*\u0014B\u007f3\r$/vo\u0016x\u0016\u0003IXH\u0012$<RV\t\u0005?\u0018hv(\b\u001f VN->\u0017\u0000xp-/H;dbM}0*T_\u0015\u0001:9b{H\u0003\u0015F\u0015g\u0003~O%S}\f3v}IyJ$H>X&JC\u0014$@s\u001bs\u000e7\u0011#rzI'\u0014cJ \u000b(K\u001fH{\u001a#T\"\u0000!\t\u007f)";
      g[42] = "DOqw\f\f\u0019\bf r\u0015\u0014Mkw\u001e'@\t3!Ip\u0012\u000bq-\t\u001cFIjurM\u0007Kln\u000e\u0010@\\;\u0010";
      g[43] = "exx\u0012\u001emh'a\fgg&3M<\u0017Nm#BD;SUEk1)Nr|JF\"=m\\E87SD'`\u0002>Xp'w9\"h3|J6>DKFkLZN0{K1(DVaa\u0004\u0019GrFD?\u0018kwZ|C\f[1GU\u001a#Gm^x\u0004!Ih_v2\b<dr\\}^=k\"{E\u0004\u007fd}\u0007G_nob:\u000f\u0005}3\u001f";
      g[44] = "@\u0016e]\u000f^\u001a\u001dk]qA\u000fSQQ\u0015|B?0A,tH\u0006iZK|c%6\u0006\u0000z\u0019?wd<\u001dbC8CNIQ\u0011tt*dS\u00120R+bn3OA\fXNF5X.\u001f\u001a69F:_~\u00044c\u001f\\}-Xs,uI\u0014tM\u001f\u0014\u0013?fV\u0013~n\u000fpc\u0012\u001d[4g?JDEGn\u0001\tU\u001aG\t]\u0013MO\u00169G\u0000\u001c\u001f\u007f";
      g[45] = "\\v\u00139\u0018\u0012\u000f)\u0012<a\n\u001ac\u0011+_\u0014_3s)?\nX.{=\b\tRws-\u0013\u0004s\u0004Cz\f\u0015V\u001ds\u000f1TJ\fR%\u000bQf\u0002\u0010\u000e]6u\nB|Q+K\u0017P29\u0003V$W\u001b\u0010\nps\u0012s\u0000\u0005V\u0001v?-\f}\f\u0015/\u0013\u0001N\rS\u001c \fy\u000b@\r>\u0012Q\u0013PB]\u0017Gr\u0010!\u001b\rH?){^\u000e\u000b3\u0011!\u001c\u0001TOC/\u0003\u0004I3@;^\u001f6";
      g[46] = "\\E\u001eYx{\u0011NZ\u000e\u0003eM\u0002UKro,~\u001clrO\u001d\u0015yRz_Z\u001eAVf\u007fQrlIjyXdJWDq%g\u001cT=P(DYfBg\fe\u001cp9PQQz\u0006gl\u000f\u007f\\\u000ea>\u0003QH\f_b\u001bG\u001crSm^QzdGM,GUOx>\u0007e\u001ff3_P`\u00176h:\u001b\u0013\\Z<x\u0000K'\u000b}z\u0006P[V:mQ.\u0016F{>\u001fQ^\b:\u007faE\u001dL>{\r\u0011_Wf\u0000";
      g[47] = "[W\\W03\u0018F\u0003WWh\rKZ\b;ZY\u0006\u0007Tg\r\\OKRnn\u001aUD\u001fW";
      g[48] = "'ak\u0012R}\"pg\u001f8ii&DM\u0007V?0~\u001bZV.oD<\u0006U%Rk%Ch\u0015L^;Eb:v\\\u0014wN\n:E'Sl\u0004DK\u001cg|!1y0XK\u007f[K\u000fCE>LP+ye\u001fAp\u0013G]\u001awx3ic\u001af'\buqz4_\u0019EL\"HU\nsh\u007fJzu\u0004t47 \u0016Bn;z\u0019NXj}m'\rI5}\n JY192z\bVnE0!\u0019]qxx{\n\u0001\f";
      g[49] = "\u0005\u007f\u001ar2WHt^%II\u00148Q`8CuD\u0018G8cD/}y0s\u0003$E},S\bHhb U\u0001^N|\u000e]|]\u0018\u007fw|q~]M\bKU_\u0018[s|\bk~--@VEX%+\u0012ZkL'\u0015NB}\u0018Y\u0019A\u0007k~O\rau}Qd2\u0012^_\u001bMys\tZ\u0013\u001d\"\u0016B)XqvTYq# 7V_j_}pA\b\u0014Ge5\u0010YxO\u007f2S8";
      g[50] = "gbY\u007fB\u0007!xV2{\u00016fH%\u00173b\"\u0012x{X#k\u0015{\u0018\u001e9dXB@\na!X'\u0005\u001a<$(";
      g[51] = "ec2Q[w8$%\u0006%n5a(QI\\a%r\b\u0019\u000ba\")\u000bY3;`&T%";
      g[52] = "\n$8KE4G/|\u001c>*\u001bcsYO z\u001f:~O\u0000Kt_@G\u0010\f\u007fgD[0\u0007\u0013J[W6\u000e\u0005lEy>s\u0006:F\u0000\u001f~%\u007ft\u007f(Z\u0004:b\u0004\u001f\u00070\\\u0014Z#Y\u001ez\u001c\\qU0n\u001eb-M&:`n\"\b0\\vz\u0002z&s]EqQ\u00049t\u000e\u0010\u0006\u00011$\u0005/Qwf\u001aF>\u000ew\u0001\u0019@5P1}D\u0007\"\u0007O>\u001cO&^wa_\u0004O";
      g[53] = "Sr4>\f\u0003\u001eypiw\u001dB5n\u0000\rE\raW\u0001J\u0002\u0012i1#7C#d54\b:\u0017rR\u001c%\u001dV}@\n5:\f#I5J\u0018,zVa/\u001a\u0004zf#2\u0015\u001faq5\u0005;TEO83?\u000fD1 \u001d\u0007UsR\u000b<\u001f/{Do\u000b9Vul\u00127G\u0003'C7-E\u0011CDQL\u0018\b!jo\u000f\tW!\rhH\u0019Se52\n\u0016\f\u00192i\u0006\u0011\u0007!m*Mx";
      g[54] = "Fmw,\u000b\u0007C~.,2\u0006\u000b-pyp1_0,{t/{9\ruc\u000fD9\u0004pW<N>/+`2Gd(]o\u001cUs\u0016g]=V@<Rp\u0002i?-qB\u0018]L3{_\bDY\u0017gb\u001eXX\u0012xO<Ax\u0002kN)Xe\tUn&e;\u0016iw\u000eH><i}9B>\u0017\u0017\u000f\u001d]f0kRZJ1N|W\u0019G<3(USZ\u0001";
      g[55] = "\u000b\u0006S\u0019bE\u0006YJ\u0007\u001bOHMu\bAC Zi;pj.^~\t%n+=m6ZE\u001a\u0010|6pXT\rkGkI\\\u001as\u0014aF\t[V\tUpZYI)\\n=$V*CR\u001b\u000b\u00101YO=\n@<]S(\u0003h\u0010TS\u0006YO<+t<#r\u0014Ri\\*i2 h\b:\u0016v&T\u001e\u0006R\n{\u0013\tQ,O$KY\u001d\u0014\u0015fD\u0006a\u001d\u0006c\u0014\u001a\u001eUH\"Ud";
      g[56] = "\r\u0014\u0012X_F\b\u0010O\u00181\u001f\u0005\u000f\u0015\u0000]-TNIX\rzY\u0003\rYO\u0005\u0011ML\u00181";
      g[57] = ">j$F>\u001bmk<\u0018DLe7'\u0005\u001aKe-#y~\u001am53D6@~iN";
      g[58] = "7yd=b]zr j\u0019C&>//hIGBf\bhiv)\u00036`y1\";2|Y:N\u0016-p_3X03^WN[f0'vCx#\u0002XAgYf\u0014#v:m\u0000b}JdC&j{\u0018hm2hEDp{f\u0016IK5m\u0000\u0000]kG{/+b\u0018lYe\u0002)y;\\mRr\u001cp/&>&^kw]9#\\7i1maGo\u0012`,cAtn=kt\u0016\n.%#$\u001fih?,i&";
      g[59] = "\u0012<R*\n\rK(AoeQ\u0019>Y0\tcDy\u0003oe\t\n8^)\u0019TM/\tW\u0000S\u0013}Wk\u0005WN=9";
      g[60] = "1\fEwg_:NSr\u0006_*\u001fV\"zY,r\u001dvk[4\u0003Cr?SV";
      g[61] = "`8F\u0015\fB&\"IX5D1<WOYv`{\r\u0010\u000b!7zM\u0015NMc8VM5\u001a2z\fXP_\"'\t(\tY-}\u000eKOC\"07";
      g[62] = ")\r#~^\u0019}\u000ficc\u0005>\u0005#w\u001f\u00038hh#\u000e\u0001 \u00196'Z\tB";
      g[63] = "\u000eV\u0007\u0012&\u0001\r\u0012\u0005\u001a\\\u001d]T\u0012Y'\nz[\u0003N'g\t\u0015\u001e\u001e _SW\u0011A\\^\u000fKB_d\u0004MD\u001d#";
      g[64] = "EM,\\\u001bc\u001bIxTyr\u001d\u000b\u0007T\tntA1AGl\u000b\t\u007f\u0000\u0006\u0012";
      g[65] = "}t;6mn 3,a\u0013w-v!6\u007fEy2yo)\u0012}t;6mn 3,a\u0013";
      g[66] = "\tLz#N\u0011SGt#0\u000eF\td<A\u0004'u-\u001bA$\u0016\u001eH%I4Q\u0015p!U\u0014Zy]>Y\u0012So{ w\u001a.l-#\u000e;#Oh\u0011q\f\u0007n-\u0007\n;ZZKqT\u0007\u0004tmyRU\bZy{l\t\u0010L-\u0005`\u0006UZK\u0013t&'Ld8KU\fn.\u0011\u00004[k&A\r\u0015\u0010Bh=PR\u0007\u0015\u0016%]\u0013\u0018OsyM\u0010R%'1HU\u0014Zo\u007f\t\u0014j";
      g[67] = "D'\u0017\u0017G\u001f\u0010e\fO<\u0016Ba\rMP$\u0016%T\u0017\u0007sD'\u0017\u0017G\u001f\u0010e\fO<";
      g[68] = "Il<\u0001\u001fID3%\u001ffC\n'1\u00078tYf!\"=\u0016Cf\u0005\u0014)w\u007fd=R\"\u001dtr\nP\u0017K\u001a4\u0003\u00047Zwly\u0014\\\u0017B1:_%~iD}\u0015\u001fzlD9R\u001c\u0016cG#\b\u001azcu1\u0017)b`T/+]kXn\u0002RXv\u001dG\u0005'\u0004\u0019C{:>\b[ts(n[X\\l=\u0012\u0006\u001fK;CWYG\u001bw{\r\u001bHD\u000br\u001e\u001e\u0018Xt:P_Y&";
      g[69] = "m\u001bx\u0018\u0017F0\\oOi_=\u0019b\u0018\u0005ml[?BY:l\u001dsBPY*\u0007|\u000fi";
      g[70] = "DI9(J+\u001aMm (<\u0018\u0004(M\u00185\u001c\u001f$s\u00187I\u001fT";
      g[71] = "\u001d\u0014l^ILIVw\u00062E\u001bRv\u0004^wO\u0016/^\n M@,XBE\bPq]2KLT+\u0018^\u001f\u000eOsc";
      g[72] = "e<B\"f?fx@*\u001c#6>Wig4[y\u0005r!%c#G}~Yb\u007f[.`a8=Tq\u001c";
      g[73] = "\u001eT\u000blt|MU\u00132\u000e$G\u0012+2r>}\t/7i,]nXlox]V\u0002.`'!TY?k8\u001c\u001c\u0003,7E";
      g[74] = "g==\u0015W@s\u007f*\u0012nBfa<9\u000fZz[4?\t[kc>s\u0000\u0016gn!M\u000f]bvSH\u0000\u001c:w6\r\u0010A?\u0007";
      g[75] = "\u001c\u001ah/L\t\u001d\u000153.\u0019N\u001d\t7J\u000bNag1G\u001dS_g3\u0012\u001d#";
      g[76] = "r9SR)\u000e~m@U\u0012a.u\n\u001e*M]e{RX\u000eXcH\u0013t\u0002|op!TVeJzUhxfx_+ua_<_Vq\u0000uY\u0001U/{dkF/VS oW\rKm\u007fde-#X^o}S`F/oq\u0014@|Yhp\fCtCV\u0003\bvxMyv\u001dh\u0007}?ho|\u000fymHQsD|u:V-^\"x\u0002\foQ}\u0004";
      g[77] = "!\u0010kmD)l\u001b/:?70W\bDD(C\u0000.=N\u001b_>\u0003A@*L*0`E\u0003W5mHc\u0019&Dm]Q\u0011!\u0010\u001d_\u0007*-\u0002\u0018pt* )\u001f=R $A\b<U+%\u001f+z\u0001,R8\u001cfV?\u007fKjRt\u0012M\u0017\u0010<s\u0018[4\u0017\\E3{\t(c\u0000,m\"\u001d\u0002\u0002,f\u001c,~_kqKRi\u0005(!\u0000>=G3y{k=^o`C1\u007fQ0\u001c\u00107x_oaD52BR";
      g[78] = "]\fd\u0000;LA_v\u0007KF\\\u001c\u007fX't\n[\"\u0000r#\r\u0018n\u0002r@K\u0002aOK";
      g[79] = "dp;\u0003+\u000bacb\u0003\u0012\n)0pEc\u0000HL9bc y'\\\\k0>,dXw\u00105@IG{\u0016<VoYU\u001eAU9Z,?Lv|hS\bhW9~(?5c_\bv\u0003kMy\u0000pQgcm\u0002N\r\u007fu9|B\u0002:c_jV\"HupAiQcW:h\"04R28/\u0011\u007f{|DrVh,\u0002S(\u00158gn\u0007j\u000e`\u001ci]h\u000f8a=_\"\u0012\u0005";
      g[80] = "w]~\u001bp0k\u0000&\u0018@`pZ+I)lIT+Y-\n&M7\u001a>un\u0003v[@";
      g[81] = "l\u00186m2\u0015=\u0018-mW\u0016.]\u0012dh)xK(25)i\u0014\u0012\u0015i*b)=\f,\u0017R7\b\u0012*\u001d}\r\n=\u00181MA\u0013\u000e<\u0013C?\u001d5\b\u0003fJ/\u0019748 \u001d&,:y7\u0006\u0002\u0016\u001aX:&:(\"]\f.\u001a\u0006\u001c]\u001dq!\u001a\u000e=O\t0*3e3\u0003#\u001c\u001781,\\j\rx\u00161 7JoAOm'\u000b<\u000f0%iJ}q~,/M|\u000e6bn\f\u0002Hp=j\u000f:\u0012225s3\u00017b)\f{Ov#W";
      g[82] = "y0,E]v(07E8u;u\u0014\u0005_Jy08;\u0003ap'+\u001fxWg\u001aj>\u0001hF<2\u000eH\u007fS\"i\u0006Ih*\u00195>Jsw0k\u0016\u0003{/3\u0018\u001eBVe\t$O\u0007qI&<MGi/\u0018%DRyU?<Mh{}\b\u00177\u0000\u007f/0h\u0006wm\\\u001eoKvwf2*t\u0001/vd)L[my;UEHh)'*\r\u0006)hY";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'a' && var6 != 210 && var6 != 249 && var6 != 239) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'w') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'B') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'a') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 210) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 249) {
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12623;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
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
               case 0 -> 18;
               case 1 -> 42;
               case 2 -> 4;
               case 3 -> 34;
               case 4 -> 17;
               case 5 -> 51;
               case 6 -> 44;
               case 7 -> 63;
               case 8 -> 35;
               case 9 -> 16;
               case 10 -> 13;
               case 11 -> 58;
               case 12 -> 39;
               case 13 -> 0;
               case 14 -> 40;
               case 15 -> 43;
               case 16 -> 25;
               case 17 -> 14;
               case 18 -> 50;
               case 19 -> 53;
               case 20 -> 32;
               case 21 -> 22;
               case 22 -> 10;
               case 23 -> 55;
               case 24 -> 38;
               case 25 -> 56;
               case 26 -> 60;
               case 27 -> 2;
               case 28 -> 29;
               case 29 -> 6;
               case 30 -> 33;
               case 31 -> 59;
               case 32 -> 23;
               case 33 -> 11;
               case 34 -> 7;
               case 35 -> 61;
               case 36 -> 47;
               case 37 -> 48;
               case 38 -> 45;
               case 39 -> 41;
               case 40 -> 36;
               case 41 -> 20;
               case 42 -> 8;
               case 43 -> 37;
               case 44 -> 5;
               case 45 -> 46;
               case 46 -> 27;
               case 47 -> 54;
               case 48 -> 62;
               case 49 -> 26;
               case 50 -> 30;
               case 51 -> 49;
               case 52 -> 24;
               case 53 -> 1;
               case 54 -> 52;
               case 55 -> 31;
               case 56 -> 12;
               case 57 -> 28;
               case 58 -> 9;
               case 59 -> 3;
               case 60 -> 21;
               case 61 -> 57;
               case 62 -> 15;
               default -> 19;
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

   public Vec3d m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Direction var1, Direction var2, BlockPos var3
   ) {
      Iterator var4 = a<"w">(
         a<"w">(
            this,
            var3,
            var1,
            a(14986, 2385028518112168906L)
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  << 2
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> 1
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  << 1,
            5460598641964946L
         ),
         4384615881067803L
      );

      while (a<"w">(var4, 4527216572043853L)) {
         Vec3d var5 = (Vec3d)a<"w">(var4, 4978657843122903L);

         try {
            if (a<"w">(
                  var5,
                  a<"w">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5499787022411058L),
                  3544842562818073L
               )
               > this.m$$VpI0qjUHaK9dSSEx5JEShTcNIDvrz6V5NZvwP1JVbLWAOUgWd3OZMyHI4Y06G6AiGsrZ3LjnVjozxuNZf1UFivLVoaG6BeOgt) {
               continue;
            }
         } catch (InvalidIdentifierException var9) {
            throw a(var9);
         }

         float var6 = a<"B">(
            var5,
            (
                     a(15708, 3602297293280971780L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  >>> (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & a(23685, 7985614928258002370L)
                  )
               | (
                     a(17905, 6285547462274053260L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  << a(12371, 1706604559459221796L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & a(16782, 5910939564236370137L)
                     ),
            3222523757576964L
         )[0];
         Direction var7 = a<"B">(var6, 5044604784844459L);

         try {
            if (var2 == var7) {
               return var5;
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }
      }

      return null;
   }

   public Direction m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Direction param1, BlockPos param2, boolean param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 004: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$OqULHBKATeEjuFbfMXFE83Jg7LJ3NNecmZKW7ODfw0jydnbCBIwfF51zwwY55HFlBn7n6Il90DUpwHWGZmLsIklerEHASGWlo Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 007: ldc2_w 5281274115994172
      // 00a: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: checkcast java/lang/Boolean
      // 012: ldc2_w 5644950632117540
      // 015: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 4
      // 01c: ldc2_w 2818095053291251
      // 01f: invokedynamic B (J)[Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 5
      // 026: aload 5
      // 028: arraylength
      // 029: istore 6
      // 02b: bipush 0
      // 02c: istore 7
      // 02e: iload 7
      // 030: iload 6
      // 032: if_icmpge 243
      // 035: aload 5
      // 037: iload 7
      // 039: aaload
      // 03a: astore 8
      // 03c: aload 2
      // 03d: aload 8
      // 03f: ldc2_w 3004646999150493
      // 042: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 9
      // 049: aload 9
      // 04b: ldc2_w 3658189177643030
      // 04e: invokedynamic w (Ljava/lang/Object;J)I bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: i2f
      // 054: sipush 11346
      // 057: ldc2_w 1024374796180856081
      // 05a: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 05d: sipush 29986
      // 060: ldc2_w 1549296264405697647
      // 063: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 066: iushr
      // 067: sipush 30880
      // 06a: ldc2_w 306707018116188645
      // 06d: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 070: sipush 254
      // 073: ldc2_w 8392091388488561055
      // 076: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 079: ishl
      // 07a: ior
      // 07b: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07e: bipush 3
      // 07f: ishl
      // 080: ixor
      // 081: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 084: sipush 2789
      // 087: ldc2_w 2656529062964018050
      // 08a: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 08d: iand
      // 08e: isub
      // 08f: sipush 12466
      // 092: ldc2_w 1035157995546411483
      // 095: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 098: iushr
      // 099: sipush 30880
      // 09c: ldc2_w 306707018116188645
      // 09f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0a2: sipush 22233
      // 0a5: ldc2_w 1410564654299998135
      // 0a8: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0ab: iushr
      // 0ac: sipush 30880
      // 0af: ldc2_w 306707018116188645
      // 0b2: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0b5: sipush 642
      // 0b8: ldc2_w 3048925438722126826
      // 0bb: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0be: ishl
      // 0bf: ior
      // 0c0: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c3: bipush 3
      // 0c4: ishl
      // 0c5: ixor
      // 0c6: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0c9: sipush 28332
      // 0cc: ldc2_w 8061482987548598215
      // 0cf: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0d2: iand
      // 0d3: isub
      // 0d4: sipush 12969
      // 0d7: ldc2_w 2313999615626183628
      // 0da: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0dd: ishl
      // 0de: ior
      // 0df: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0e2: sipush 25690
      // 0e5: ldc2_w 2799855878595204374
      // 0e8: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0eb: iushr
      // 0ec: ixor
      // 0ed: ldc2_w 3074413329004813
      // 0f0: invokedynamic B (IJ)F bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: fcmpl
      // 0f6: iflt 100
      // 0f9: goto 23d
      // 0fc: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ff: athrow
      // 100: aload 9
      // 102: sipush 24170
      // 105: ldc2_w 1263609843839168277
      // 108: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 10b: sipush 28332
      // 10e: ldc2_w 8061482987548598215
      // 111: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 114: iand
      // 115: sipush 2366
      // 118: ldc2_w 4074472547100899446
      // 11b: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 11e: ishl
      // 11f: sipush 3427
      // 122: ldc2_w 1378898132306377742
      // 125: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 128: sipush 9700
      // 12b: ldc2_w 3121641856922653832
      // 12e: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 131: iushr
      // 132: sipush 28332
      // 135: ldc2_w 8061482987548598215
      // 138: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 13b: iand
      // 13c: ior
      // 13d: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 140: bipush -1
      // 141: ixor
      // 142: sipush 28332
      // 145: ldc2_w 8061482987548598215
      // 148: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 14b: iand
      // 14c: isub
      // 14d: bipush -1
      // 14e: ixor
      // 14f: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 152: sipush 9700
      // 155: ldc2_w 3121641856922653832
      // 158: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 15b: iushr
      // 15c: sipush 28332
      // 15f: ldc2_w 8061482987548598215
      // 162: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 165: iand
      // 166: ixor
      // 167: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16a: sipush 28332
      // 16d: ldc2_w 8061482987548598215
      // 170: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 173: iand
      // 174: isub
      // 175: ldc2_w 3888010949399994
      // 178: invokedynamic B (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ifne 193
      // 180: iload 4
      // 182: ifne 193
      // 185: goto 18c
      // 188: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 18b: athrow
      // 18c: goto 23d
      // 18f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 192: athrow
      // 193: iload 3
      // 194: ifeq 1f7
      // 197: aload 9
      // 199: sipush 10181
      // 19c: ldc2_w 276074001304884876
      // 19f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1a2: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a5: sipush 28332
      // 1a8: ldc2_w 8061482987548598215
      // 1ab: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1ae: iand
      // 1af: isub
      // 1b0: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b3: sipush 9700
      // 1b6: ldc2_w 3121641856922653832
      // 1b9: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1bc: iushr
      // 1bd: sipush 28332
      // 1c0: ldc2_w 8061482987548598215
      // 1c3: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1c6: iand
      // 1c7: iadd
      // 1c8: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1cb: ixor
      // 1cc: ldc2_w 2660578974663672
      // 1cf: invokedynamic B (Ljava/lang/Object;IJ)Ljava/util/List; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 8
      // 1d6: ldc2_w 4778143844688266
      // 1d9: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w 2810428601910328
      // 1e1: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ifne 1f7
      // 1e9: goto 1f0
      // 1ec: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1ef: athrow
      // 1f0: goto 23d
      // 1f3: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1f6: athrow
      // 1f7: aload 0
      // 1f8: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 1fb: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$0J7LcmdrdKJRhBy95CQGiJTThq67MA7PhAUhxf4HfEmBsVh5XJGf5REGPgwI5SEqYuLl6y4TSjokKoQFdXNdrozbzfWbAZEvE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 1fe: ldc2_w 5281274115994172
      // 201: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: checkcast java/lang/Boolean
      // 209: ldc2_w 5644950632117540
      // 20c: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ifeq 23a
      // 214: aload 0
      // 215: aload 0
      // 216: aload 8
      // 218: aload 1
      // 219: aload 2
      // 21a: ldc2_w 4131122873097043
      // 21d: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: putfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 225: aload 0
      // 226: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 229: ifnonnull 23a
      // 22c: goto 233
      // 22f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 232: athrow
      // 233: goto 23d
      // 236: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 239: athrow
      // 23a: aload 8
      // 23c: areturn
      // 23d: iinc 7 1
      // 240: goto 02e
      // 243: aconst_null
      // 244: areturn
   }

   public MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      LivingEntity param1, BlockPos param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 006: aload 2
      // 007: ldc2_w 4213730541551179
      // 00a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: ldc2_w 3984083365389442
      // 012: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: ifne 03a
      // 01a: aload 0
      // 01b: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 01e: aload 2
      // 01f: getstatic net/minecraft/block/enums/BedPart.field_12560 Lnet/minecraft/block/enums/BedPart;
      // 022: ldc2_w 4687991538148983
      // 025: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ifne 03a
      // 02d: goto 034
      // 030: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 033: athrow
      // 034: aconst_null
      // 035: areturn
      // 036: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 039: athrow
      // 03a: aconst_null
      // 03b: astore 3
      // 03c: aconst_null
      // 03d: astore 4
      // 03f: getstatic net/minecraft/util/math/Direction$Type.field_11062 Lnet/minecraft/util/math/Direction$Type;
      // 042: ldc2_w 4226807404125280
      // 045: invokedynamic w (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 5
      // 04c: aload 5
      // 04e: ldc2_w 4527216572043853
      // 051: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ifeq 17d
      // 059: aload 5
      // 05b: ldc2_w 4978657843122903
      // 05e: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: checkcast net/minecraft/util/math/Direction
      // 066: astore 6
      // 068: aload 2
      // 069: aload 6
      // 06b: ldc2_w 3004646999150493
      // 06e: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: astore 7
      // 075: aload 7
      // 077: bipush 1
      // 078: bipush 0
      // 079: sipush 29277
      // 07c: ldc2_w 6642619450359852356
      // 07f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.b (IJ)J
      // 082: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 085: sipush 28332
      // 088: ldc2_w 8061482987548598215
      // 08b: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 08e: iand
      // 08f: i2l
      // 090: lsub
      // 091: l2i
      // 092: sipush 28332
      // 095: ldc2_w 8061482987548598215
      // 098: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 09b: iand
      // 09c: sipush 9700
      // 09f: ldc2_w 3121641856922653832
      // 0a2: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0a5: ishl
      // 0a6: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a9: sipush 9700
      // 0ac: ldc2_w 3121641856922653832
      // 0af: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0b2: iushr
      // 0b3: sipush 28332
      // 0b6: ldc2_w 8061482987548598215
      // 0b9: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0bc: iand
      // 0bd: i2l
      // 0be: sipush 20239
      // 0c1: ldc2_w 2710950593646301207
      // 0c4: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.b (IJ)J
      // 0c7: lsub
      // 0c8: l2i
      // 0c9: sipush 28332
      // 0cc: ldc2_w 8061482987548598215
      // 0cf: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0d2: iand
      // 0d3: ior
      // 0d4: ldc2_w 5718910502256539
      // 0d7: invokedynamic B (Ljava/lang/Object;ZZIJ)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifne 101
      // 0df: aload 0
      // 0e0: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 0e3: aload 7
      // 0e5: getstatic net/minecraft/block/enums/BedPart.field_12557 Lnet/minecraft/block/enums/BedPart;
      // 0e8: ldc2_w 4687991538148983
      // 0eb: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifne 101
      // 0f3: goto 0fa
      // 0f6: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f9: athrow
      // 0fa: goto 04c
      // 0fd: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 100: athrow
      // 101: aload 0
      // 102: aload 6
      // 104: ldc2_w 4778143844688266
      // 107: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 7
      // 10e: sipush 23976
      // 111: ldc2_w 5514930270332906702
      // 114: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 117: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11d: bipush 1
      // 11e: ishl
      // 11f: ixor
      // 120: ixor
      // 121: bipush 3
      // 122: iushr
      // 123: sipush 23860
      // 126: ldc2_w 4745410076233690209
      // 129: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 12c: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12f: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 132: bipush 1
      // 133: ishl
      // 134: ixor
      // 135: ixor
      // 136: sipush 30095
      // 139: ldc2_w 6148652851168888013
      // 13c: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 13f: ishl
      // 140: ior
      // 141: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 144: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 147: bipush 1
      // 148: iushr
      // 149: ixor
      // 14a: ixor
      // 14b: ldc2_w 5790509294088135
      // 14e: invokedynamic B (IJ)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w 3245359284505363
      // 156: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJ)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: astore 4
      // 15d: aload 4
      // 15f: ifnonnull 169
      // 162: goto 04c
      // 165: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 168: athrow
      // 169: aload 0
      // 16a: aload 6
      // 16c: ldc2_w 4778143844688266
      // 16f: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: putfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$lmJieCPXPsdKQkDYDmxKGS1LXtiNPl3nkT5XGEpOg09Y9wyjLDSCYunANmnCnW48iWL77y6ab5RHqmBuQs3Omw6uEn4W6Tyg3 Lnet/minecraft/util/math/Direction;
      // 177: aload 7
      // 179: astore 3
      // 17a: goto 17d
      // 17d: aload 3
      // 17e: ifnonnull 187
      // 181: aconst_null
      // 182: areturn
      // 183: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 186: athrow
      // 187: aload 2
      // 188: ldc2_w 4869093424040807
      // 18b: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: aload 1
      // 191: aload 0
      // 192: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 195: aload 1
      // 196: ldc2_w 3112071368953294
      // 199: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: sipush 274
      // 1a1: ldc2_w 4403475124963008013
      // 1a4: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.b (IJ)J
      // 1a7: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1aa: sipush 28332
      // 1ad: ldc2_w 8061482987548598215
      // 1b0: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1b3: iand
      // 1b4: i2l
      // 1b5: lsub
      // 1b6: l2i
      // 1b7: sipush 28332
      // 1ba: ldc2_w 8061482987548598215
      // 1bd: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1c0: iand
      // 1c1: sipush 9700
      // 1c4: ldc2_w 3121641856922653832
      // 1c7: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1ca: ishl
      // 1cb: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ce: sipush 9700
      // 1d1: ldc2_w 3121641856922653832
      // 1d4: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1d7: iushr
      // 1d8: sipush 28332
      // 1db: ldc2_w 8061482987548598215
      // 1de: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1e1: iand
      // 1e2: i2l
      // 1e3: sipush 23631
      // 1e6: ldc2_w 3296520079515091793
      // 1e9: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.b (IJ)J
      // 1ec: lsub
      // 1ed: l2i
      // 1ee: sipush 28332
      // 1f1: ldc2_w 8061482987548598215
      // 1f4: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 1f7: iand
      // 1f8: ior
      // 1f9: ldc2_w 2895460087900617
      // 1fc: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: fstore 5
      // 203: fload 5
      // 205: aload 0
      // 206: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 209: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$dkfc462QNDKBhzqhOW7r64LoBTdk7cy2rXT7rN5Qo816Tl1x8WAxeEJcoY9kRwJzoM9Dmg1ZPQILy0fGiO8v1eCaWWzWgQnKk Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 20c: ldc2_w 5281274115994172
      // 20f: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: checkcast java/lang/Float
      // 217: ldc2_w 4059799198951212
      // 21a: invokedynamic w (Ljava/lang/Object;J)F bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: fcmpg
      // 220: ifge 229
      // 223: aconst_null
      // 224: areturn
      // 225: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 228: athrow
      // 229: aload 2
      // 22a: ldc2_w 4869093424040807
      // 22d: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 235: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 238: sipush 2578
      // 23b: ldc2_w 7783252083186514753
      // 23e: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 241: sipush 23053
      // 244: ldc2_w 838375294629243721
      // 247: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 24a: sipush 22233
      // 24d: ldc2_w 1410564654299998135
      // 250: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 253: iand
      // 254: iushr
      // 255: sipush 128
      // 258: ldc2_w 4187343080802071036
      // 25b: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 25e: sipush 12371
      // 261: ldc2_w 1706604559459221796
      // 264: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 267: sipush 23053
      // 26a: ldc2_w 838375294629243721
      // 26d: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 270: sipush 22233
      // 273: ldc2_w 1410564654299998135
      // 276: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 279: iand
      // 27a: isub
      // 27b: ishl
      // 27c: ior
      // 27d: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 280: ixor
      // 281: ldc2_w 3399704323568055
      // 284: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;IJ)F bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: fstore 6
      // 28b: fload 6
      // 28d: aload 0
      // 28e: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 291: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$2TBmUUejtFPVTgYgKsZuIBnPsMuc3WJcyGEkf8PTyWWo0KmyjmYl4rPETZrJSZRG7GMdEgecreEjdXLnwSDKrExsZqWUTMBAk Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 294: ldc2_w 5281274115994172
      // 297: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: checkcast java/lang/Float
      // 29f: ldc2_w 4059799198951212
      // 2a2: invokedynamic w (Ljava/lang/Object;J)F bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: fcmpl
      // 2a8: ifle 2b1
      // 2ab: aconst_null
      // 2ac: areturn
      // 2ad: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b0: athrow
      // 2b1: aload 0
      // 2b2: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 2b5: ifnonnull 30b
      // 2b8: aload 0
      // 2b9: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 2bc: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$0J7LcmdrdKJRhBy95CQGiJTThq67MA7PhAUhxf4HfEmBsVh5XJGf5REGPgwI5SEqYuLl6y4TSjokKoQFdXNdrozbzfWbAZEvE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2bf: ldc2_w 5281274115994172
      // 2c2: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: checkcast java/lang/Boolean
      // 2ca: ldc2_w 5644950632117540
      // 2cd: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ifne 30b
      // 2d5: goto 2dc
      // 2d8: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2db: athrow
      // 2dc: aload 0
      // 2dd: aload 3
      // 2de: ldc2_w 4869093424040807
      // 2e1: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 4
      // 2e8: sipush 1336
      // 2eb: ldc2_w 6844990556914702882
      // 2ee: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.b (IJ)J
      // 2f1: ldc2_w 5222906842714603
      // 2f4: invokedynamic B (JJ)D bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: ldc2_w 4358114523508554
      // 2fc: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;DJ)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: putfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 304: goto 30b
      // 307: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 30a: athrow
      // 30b: new me/mioclient/m$$MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S
      // 30e: dup
      // 30f: aload 3
      // 310: aload 2
      // 311: ldc2_w 4633825350504608
      // 314: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: fload 5
      // 31b: fload 6
      // 31d: aload 0
      // 31e: aload 4
      // 320: aload 3
      // 321: ldc2_w 3503506175340353
      // 324: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/hit/BlockHitResult; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: invokespecial me/mioclient/m$$MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S.<init> (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/BlockPos;FFLnet/minecraft/util/hit/BlockHitResult;)V
      // 32c: areturn
   }

   public BlockHitResult m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Direction param1, BlockPos param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 004: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$OqULHBKATeEjuFbfMXFE83Jg7LJ3NNecmZKW7ODfw0jydnbCBIwfF51zwwY55HFlBn7n6Il90DUpwHWGZmLsIklerEHASGWlo Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 007: ldc2_w 5281274115994172
      // 00a: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: checkcast java/lang/Boolean
      // 012: ldc2_w 5644950632117540
      // 015: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: ifeq 0a4
      // 01d: aload 2
      // 01e: aload 1
      // 01f: ldc2_w 3004646999150493
      // 022: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: sipush 19830
      // 02a: ldc2_w 3713907729939627012
      // 02d: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 030: sipush 9700
      // 033: ldc2_w 3121641856922653832
      // 036: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 039: iushr
      // 03a: sipush 28332
      // 03d: ldc2_w 8061482987548598215
      // 040: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 043: iand
      // 044: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 047: sipush 9700
      // 04a: ldc2_w 3121641856922653832
      // 04d: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 050: iushr
      // 051: sipush 28332
      // 054: ldc2_w 8061482987548598215
      // 057: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 05a: iand
      // 05b: ixor
      // 05c: sipush 9700
      // 05f: ldc2_w 3121641856922653832
      // 062: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 065: ishl
      // 066: sipush 17218
      // 069: ldc2_w 8310877097474683404
      // 06c: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 06f: sipush 28332
      // 072: ldc2_w 8061482987548598215
      // 075: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 078: iand
      // 079: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 07c: sipush 28332
      // 07f: ldc2_w 8061482987548598215
      // 082: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 085: iand
      // 086: isub
      // 087: sipush 28332
      // 08a: ldc2_w 8061482987548598215
      // 08d: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 090: iand
      // 091: ior
      // 092: ldc2_w 3888010949399994
      // 095: invokedynamic B (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ifeq 14e
      // 09d: goto 0a4
      // 0a0: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA Lme/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK;
      // 0a8: getfield me/mioclient/m$$XjCya3XeVSSx0LOHAziORb9O5rrJM8OfIkJITZFrpJ68LUPzKvXvFK0WrGwtk2VY9ijkqTUZHzxSZjGH0FDmoQfb7wIjQP2fK.m$$IA2u6DYoQfGVT5AN4ruXN9q6nmbx9PIofEf0hZFgDYBtcK4oufBWcqX8CxLEO2VdEx3EqScWLVH2OSTmQR7fj4mzT4TpS46Zx Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0ab: ldc2_w 5281274115994172
      // 0ae: invokedynamic w (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: checkcast java/lang/Boolean
      // 0b6: ldc2_w 5644950632117540
      // 0b9: invokedynamic w (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 174
      // 0c1: goto 0c8
      // 0c4: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c7: athrow
      // 0c8: aload 2
      // 0c9: sipush 17279
      // 0cc: ldc2_w 4227760303605379619
      // 0cf: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0d2: sipush 28332
      // 0d5: ldc2_w 8061482987548598215
      // 0d8: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0db: iand
      // 0dc: sipush 9700
      // 0df: ldc2_w 3121641856922653832
      // 0e2: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0e5: ishl
      // 0e6: sipush 31208
      // 0e9: ldc2_w 4574674435459172490
      // 0ec: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0ef: sipush 9700
      // 0f2: ldc2_w 3121641856922653832
      // 0f5: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 0f8: iushr
      // 0f9: sipush 28332
      // 0fc: ldc2_w 8061482987548598215
      // 0ff: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 102: iand
      // 103: ior
      // 104: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 107: bipush -1
      // 108: ixor
      // 109: sipush 28332
      // 10c: ldc2_w 8061482987548598215
      // 10f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 112: iand
      // 113: isub
      // 114: bipush -1
      // 115: ixor
      // 116: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 119: sipush 9700
      // 11c: ldc2_w 3121641856922653832
      // 11f: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 122: iushr
      // 123: sipush 28332
      // 126: ldc2_w 8061482987548598215
      // 129: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 12c: iand
      // 12d: ixor
      // 12e: getstatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 131: sipush 28332
      // 134: ldc2_w 8061482987548598215
      // 137: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (IJ)I
      // 13a: iand
      // 13b: isub
      // 13c: ldc2_w 4792508632796248
      // 13f: invokedynamic B (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ifeq 174
      // 147: goto 14e
      // 14a: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14d: athrow
      // 14e: aload 0
      // 14f: aload 0
      // 150: aconst_null
      // 151: aload 0
      // 152: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$lmJieCPXPsdKQkDYDmxKGS1LXtiNPl3nkT5XGEpOg09Y9wyjLDSCYunANmnCnW48iWL77y6ab5RHqmBuQs3Omw6uEn4W6Tyg3 Lnet/minecraft/util/math/Direction;
      // 155: aload 2
      // 156: ldc2_w 4131122873097043
      // 159: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: putfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 161: new net/minecraft/util/hit/BlockHitResult
      // 164: dup
      // 165: aload 0
      // 166: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 169: aload 1
      // 16a: aload 2
      // 16b: bipush 0
      // 16c: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 16f: areturn
      // 170: invokestatic me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 173: athrow
      // 174: new net/minecraft/util/hit/BlockHitResult
      // 177: dup
      // 178: aload 0
      // 179: getfield me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu Lnet/minecraft/util/math/Vec3d;
      // 17c: aload 1
      // 17d: ldc2_w 4778143844688266
      // 180: invokedynamic w (Ljava/lang/Object;J)Lnet/minecraft/util/math/Direction; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 2
      // 186: aload 1
      // 187: ldc2_w 3004646999150493
      // 18a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HHnJn39avl32uyxAFYwDi9M6GvElq6EggKwZNEwEaQDsyQ0jasEfzK65Z9dndUA4HALj9X7B0muY3n7TtfUYEkn2aAXwNWgSL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: bipush 0
      // 190: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 193: areturn
   }

   public MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA(
      LivingEntity var1, int var2
   ) {
      this.m$$VpI0qjUHaK9dSSEx5JEShTcNIDvrz6V5NZvwP1JVbLWAOUgWd3OZMyHI4Y06G6AiGsrZ3LjnVjozxuNZf1UFivLVoaG6BeOgt = a<"w">(
         (Float)a<"w">(
            this.m$$G134qCCYCOVWehtIzXLZeYLjep0DtBU2y8kwgDrgpijUZgYjJMPEdl6FBR2tZO1wRbvYc27TedRU4KF6Die4P6sPGrrMEHrFA.m$$SQ01elktVUUb9Czeh6Y6EGCs7KAfBVH4ulbHANzladnJ0WVmJVKb57WIAqxZdKoTmW5XETeJ6Vl5LS7BRisN5sIxQTJ0fApHl,
            5281274115994172L
         ),
         4059799198951212L
      );
      Vec3d var3 = a<"w">(var1, 3359403809616136L);
      float var4 = a<"B">(
         a<"B">(
               (
                     (a<"B">(a(32547, 7658817783142993521L), 4437311214995757L) ^ var2 - a(7482, 6121619214271196233L)) + a(4680, 3799321059275285251L)
                           << a(9700, 3121641856922653832L)
                        | (a<"B">(a(21652, 555234679667451387L), 4437311214995757L) ^ var2 - a(13156, 4077985491872711221L)) + a(19531, 6265214506638146847L)
                           >>> a(9700, 3121641856922653832L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     + a(2238, 6518064093666818531L),
               5083792441039731L
            )
            - a(13156, 4077985491872711221L),
         5165089258293335L
      );
      MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S var5 = null;

      for (float var6 = -var4;
         var6 < var4;
         var6 += a<"B">(
            (
                  (
                           (
                                 (
                                          a(167, 7691004462886236657L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       >>> a(22233, 1410564654299998135L)
                                    | (
                                          a(9919, 1432459012942829514L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       << a(642, 3048925438722126826L)
                              )
                              ^ var2
                        )
                        >>> 3
                     | (
                           (
                                 (
                                          a(9919, 1432459012942829514L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       >>> a(22233, 1410564654299998135L)
                                    | (
                                          a(9919, 1432459012942829514L)
                                             ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                + var2
                                       )
                                       << a(642, 3048925438722126826L)
                              )
                              ^ var2
                        )
                        << a(6812, 3116501626751822791L)
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            5165089258293335L
         )
      ) {
         for (float var7 = -var4;
            var7
               < a<"B">(
                  (
                        (
                              (a(32262, 5775592908434788160L) ^ var2 + 2) + a(7780, 2202534518759501599L) >>> a(7780, 2202534518759501599L)
                                 | (a(3916, 4949334573923712550L) ^ var2 + 2) + a(7780, 2202534518759501599L)
                                    << a(12371, 1706604559459221796L) - a(7780, 2202534518759501599L)
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     )
                     - 2,
                  5165089258293335L
               );
            var7 += a<"B">(
               (
                        (
                                 a(29761, 4633631650093548856L)
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             ^ var2
                                       )
                                    ^ a(22233, 1410564654299998135L) + a(7780, 2202534518759501599L)
                              )
                              >>> a(3820, 5740106695696072614L)
                           | (
                                 a(16461, 6500701189641498935L)
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             ^ var2
                                       )
                                    ^ a(22233, 1410564654299998135L) + a(7780, 2202534518759501599L)
                              )
                              << a(4125, 5461516652395995499L)
                     )
                     - (var2 << a(7780, 2202534518759501599L))
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> a(22233, 1410564654299998135L),
               5165089258293335L
            )
         ) {
            for (float var8 = -var4;
               var8 < var4;
               var8 += a<"B">(
                  (
                           a(24501, 6927948111830707915L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & var2
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              ^ var2
                        )
                     ^ (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           | var2
                     ),
                  5165089258293335L
               )
            ) {
               this.m$$FwvUaqZu5rgAdJJJwqWqWUa511VyepVWyauUiEcMuLKif7yuJMHcCypR6Vm30gWS50NEBgjGOzNUbJR8Cga9D58H0wemF3iqu = null;
               a<"w">(
                  m$$n6NltfX2X629towtnLo068OPWDlqrisvrUBgDGqyw9LknXyx4sJY4CrqrlvGeFkla5fntREjblwMXYB9Qm3dXkbuY6LrfCuUG,
                  var3.field_1352 + var6,
                  var3.field_1351 + var7,
                  var3.field_1350 + var8,
                  2732415608411788L
               );
               MqxdB931gOMCNYM9IMLr4h3GS5H7rTUPASDWro82moxoEamD6FRnUCkYNS7McxdmjBA5mMleDFUb7rWMcNYlqcwTqemZe3j3S var9 = a<"w">(
                  this, var1, m$$n6NltfX2X629towtnLo068OPWDlqrisvrUBgDGqyw9LknXyx4sJY4CrqrlvGeFkla5fntREjblwMXYB9Qm3dXkbuY6LrfCuUG, 3724316301930351L
               );

               try {
                  if (var9 == null) {
                     continue;
                  }
               } catch (InvalidIdentifierException var11) {
                  throw a(var11);
               }

               try {
                  if (var5 != null
                     && !(
                        a<"w">(
                              var9,
                              (
                                    (
                                          (
                                                      a(16948, 4387958833187320656L)
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << 4
                                                   )
                                                   + var2
                                                >>> 5
                                             | (
                                                      a(5918, 2095504862494697041L)
                                                         ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                            << 4
                                                   )
                                                   + var2
                                                << a(24497, 604161881604353768L)
                                       )
                                       ^ var2 >>> a(22041, 4220124813737486202L)
                                 )
                                 - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
                              2587342509296458L
                           )
                           >= a<"w">(
                              var5,
                              a<"B">(
                                    (
                                          (a<"B">(a(23585, 4472354610237402481L), 4437311214995757L) ^ var2 - a(13156, 4077985491872711221L))
                                                   + a(19531, 6265214506638146847L)
                                                << a(9700, 3121641856922653832L)
                                             | (a<"B">(a(1398, 6550474403293508630L), 4437311214995757L) ^ var2 - a(13156, 4077985491872711221L))
                                                   + a(19531, 6265214506638146847L)
                                                >>> a(9700, 3121641856922653832L)
                                       )
                                       ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          + a(18950, 7759364224238189404L),
                                    5083792441039731L
                                 )
                                 - a(13156, 4077985491872711221L),
                              2587342509296458L
                           )
                     )) {
                     continue;
                  }
               } catch (InvalidIdentifierException var10) {
                  throw a(var10);
               }

               var5 = var9;
            }
         }
      }

      return var5;
   }

   public List m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(BlockPos var1, Direction var2, int var3) {
      try {
         if (var2 == null) {
            return a<"w">(
               QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC.m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP,
               var1,
               3837960718970639L
            );
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      return a<"w">(
         QzyO75BWAHSyMpKH6o7M5DpYvhzz6EIFlyvNoxPBj1nFx2ShOGUecYvOWZjPNmLYde5ZzjmORxDuEj2OkaAUMxUHQnzDWXBVC.m$$tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP,
         a<"w">(var1, var2, 3004646999150493L),
         a<"w">(var2, 4778143844688266L),
         5618731388135840L
      );
   }

   public static String m$$qJHM0xISRiQPMTNJbJZyafmZBLZIQx8qz6yM58HrDGXyuXndIYaxSx5N5GCqVxLpWScs61ODlh6NT8PdRhw6u9DtF56WmgJll(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{87, 103, 48, -55, -42, 37, 16, -19, 31, -18, 20, 26, -77, 42, 80, 90, -71, -97};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 18];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
