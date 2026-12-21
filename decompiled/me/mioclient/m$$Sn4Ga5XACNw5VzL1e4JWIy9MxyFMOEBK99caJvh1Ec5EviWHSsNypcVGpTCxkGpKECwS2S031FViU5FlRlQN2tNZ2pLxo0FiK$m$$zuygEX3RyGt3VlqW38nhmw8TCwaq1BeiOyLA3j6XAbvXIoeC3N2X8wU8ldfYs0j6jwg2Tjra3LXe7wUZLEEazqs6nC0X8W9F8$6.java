package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

enum m$$Sn4Ga5XACNw5VzL1e4JWIy9MxyFMOEBK99caJvh1Ec5EviWHSsNypcVGpTCxkGpKECwS2S031FViU5FlRlQN2tNZ2pLxo0FiK$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$6 {
   public static final String a;

   public String getName() {
      return a;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var10003 = (String).m$$CFfSfZUJfqk9EaGlU92p5VqaafVjUIbeYYC8P1Npzoa9RMgpU70vAMk4FOvY9I6KavS3eNomzpoygTKS3djyU5MTYtgIPmRTP<"rTLl0mJ13U1CR98FzpRP",1585645184>()
         .toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 16;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 16;
         var10006 = var0;
      } else {
         var6 = 16;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            a = var9;
            return;
         }

         var10005 = var10003;
         var10 = 16;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 51;
            case 1 -> 26;
            case 2 -> 123;
            case 3 -> 62;
            case 4 -> 53;
            case 5 -> 40;
            default -> 34;
         });
         var0++;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10 = var6;
         } else {
            if (var1 <= var0) {
               String var8 = new String(var10002).intern();
               byte var3 = -1;
               a = var8;
               return;
            }

            var10005 = var10002;
            var10 = var6;
            var10006 = var0;
         }
      }
   }

   public static String m$$CFfSfZUJfqk9EaGlU92p5VqaafVjUIbeYYC8P1Npzoa9RMgpU70vAMk4FOvY9I6KavS3eNomzpoygTKS3djyU5MTYtgIPmRTP(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-121, 47, -112, 71, -41, -72, 12, -60, 11, -82, -119, -28, -18, -102, 75};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
