package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

enum m$$Sn4Ga5XACNw5VzL1e4JWIy9MxyFMOEBK99caJvh1Ec5EviWHSsNypcVGpTCxkGpKECwS2S031FViU5FlRlQN2tNZ2pLxo0FiK$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5 {
   public static final String a;

   public String getName() {
      return a;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var10003 = (String).m$$qqzRANnXnB9iZE9APVJ2owYSItcTrTBrFkyX4dRYS3Vdykhu0oPhwGqo6FY6gr5jLQUYFet98aKUXDXsOuwB2PaBnWHMq0O9T<"TND1hVHBhxCpMryuUxTe",1425353064>()
         .toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 79;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 79;
         var10006 = var0;
      } else {
         var6 = 79;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            a = var9;
            return;
         }

         var10005 = var10003;
         var10 = 79;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 1;
            case 1 -> 125;
            case 2 -> 54;
            case 3 -> 4;
            case 4 -> 94;
            case 5 -> 49;
            default -> 55;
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

   public static String m$$qqzRANnXnB9iZE9APVJ2owYSItcTrTBrFkyX4dRYS3Vdykhu0oPhwGqo6FY6gr5jLQUYFet98aKUXDXsOuwB2PaBnWHMq0O9T(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-82, -48, 125, -92, -57, 62, 121, -72, -126, 103, -105, 18, -40};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
