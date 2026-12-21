package me.mioclient;

import java.awt.Color;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

enum m$$IyoRfaeG3yovvcHOxK7B1pYmorxgLs4zyp5HhBzkha6j3c0bEbrNzXy37iVwa1wq0Ix8baJna1XcbYJK0g0a5zGuCO27Foycw$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$1 {
   public static final long[] a;
   public static final Integer[] b;

   static {
      long var0 = 4008724267282558353L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$QgV8SOgaxhy1YU58VRcekC8HzRwuMWSKok4iDxDr2nxK8mSfayuvxqgQzTubfM4fIJTbGvOqo1bJugwVrwLyq9nu4qdTwHnME<"kX1GZYJfJkAJOiHGgBQQ",756845805>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$QgV8SOgaxhy1YU58VRcekC8HzRwuMWSKok4iDxDr2nxK8mSfayuvxqgQzTubfM4fIJTbGvOqo1bJugwVrwLyq9nu4qdTwHnME<"iKzWEbTwJico23TmL9eA",234500569>()
            );
         var10001 = var3++;
         long var10004 = (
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
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      a = var6;
      b = new Integer[3];
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7594;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public Color m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4() {
      return new Color(a(32470, 320011400951096190L), a(20295, 5005979585172919021L), a(25161, 5139538271076712418L));
   }

   public static String m$$QgV8SOgaxhy1YU58VRcekC8HzRwuMWSKok4iDxDr2nxK8mSfayuvxqgQzTubfM4fIJTbGvOqo1bJugwVrwLyq9nu4qdTwHnME(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-79, -42, 9, 87, -96, 119, 43, -82, 89, 18, -84, -90, 127, 62, 126, -38, 57, 115};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 18];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
