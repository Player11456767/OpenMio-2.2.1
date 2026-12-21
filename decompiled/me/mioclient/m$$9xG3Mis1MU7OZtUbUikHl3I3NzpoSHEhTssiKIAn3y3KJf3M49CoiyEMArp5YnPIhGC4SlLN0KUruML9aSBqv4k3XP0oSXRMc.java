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
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockStateRaycastContext;

public class m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MgJ6mNpnHECW5iJ3DMwNlbtYPVHDlaaQr1OpDDoBhJWMg0DGmIOfwTdxffK3dQppYP2eb0UY1TlX75pr8ba2sWsgqusmWZFkr;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$YHZ8oZWcenMb06mtvg3ArUBraDYqpHAlB3LWQNFGCVrnjEjs8iXLIajDqTsQDd565mE3a14APKZA1Xarw9H5AxoDXknTkdB4k;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$bYbeV0kTmcuoTjWbHIlmkREEX7aUNOD1uIg45ptA9P0zNhtzYwslSpBiX6bNoiLNCrXSIYvaC8SIngs7bO1z9lasqCNE3q1Eh;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$AAn5FimuA3xBQaxob6nzUhBeHqKpjrwcyYcyO2atO0EFh2TAcilDdBtDz9EWgaosBYFyMmx4nkMZcYgemZDBIgabiFCzvqSzc;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$qe5ZZUvNVSjXvFO1qmp9qefBBufYsSgO4hJxvTombs1ygLMehnnftBz5N6F6Me1TxTUpqXQIhryZjJf31AfL88B9zA6cH2D35;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$J2WeFYzRdM9K5RvtytA1ZiIJEyYOgyk3rfJFyXWFsWswfrx1gt3LczusZRRPsURyf5kSSCB5FhjwXNECJQFWohtTlGyZPROHt;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MGxfxWUXGFq12BL8BPaJ72lSkyo20p88Tsif3XzKiaX6tgmwX6nbJkyysD1svmf26I4Q1zIoj22l2hBUSPmZ9QYmlMCxgL445;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$5BDRIs5xieV1j5QkzwTuS66oTkbmB7icPdXTLvJdZ6NuxsSzY0urGH40TOZjFrC3LqBwvdGd4Hi4X9Gs7jQQQlfB1fhQyswqb;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$BOOQjlbmEfX2u1UDzI6BhkszZriQbPkpACKH17JCDCIyQUEYqCQbzWMClKH4uhFw4M2Iki6yMvVhEggSXvbSqY4IzxlWEtqv8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$NAWALGmDOXYj0VQviqCzaAy2O1wlulgjnfPO2BqPb1fw3WgkldUR2AmxU9fmVhNj7xKiZPrAlubtXcz1GZP7VK8sBT49GoxwV;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Tt9F9smsPrwf9hoWzDKZrQ5pckT4CxfyLFBtlVGlwlyOqXB2bdxP4tUAA6zuluSPymhHWB3D9lX2rKdafZjV4HPJFeaJszrMy;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$KICPkTlBSmmtiPzW0iEqIHsBW8wubhVK9WILbwhoPxh8YfPIWwoLHnI1a5x7Ogm7gxtqe0u4NLPnv0ucJkWB8ZcagQxQLLFL4;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$LzNvQoLBmDVEwkzhRjJAgRG5kD1jRhpOnhbkuh5wiYbL8y85ugUqlt4nXCE2Z2GUXzkRCeBsqGJ5dXHzx2DQwYuO8uheo4G2J;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$TkhcjpY7DrThCw9bAowlkPeZb7yZuLNdSNbjuEJpUQy9HHQ6ZzMEMMg3YZkCLRbafD67uRiVVVZ8ZiZOMzFBi0Fi1tC6heE9z;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$kmVt3774gjFuXOkQSGo90olGMUZp2I4YnJGqrfRgy1GInpkHO5VTD7REUH9o85I7gbGU1lh8ymNoZNypWGRqZV4vwZz1lQiwJ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6VXbCfHGIAXefJe0mxWWXIEFWZtY6FbVCYYxLJfAJTBlCHr6jKIGULEplA5H6qXzZEKExJ2B2ZjzWOdWMt8mN9VQVg2ZuxxW3;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$0ySqLo1sDzPOZGe0Gc8Gm42aIBQVXwo7JQheE1S69xswJK43LyBN4QncwgJL6gDIWOZfb4PxiChhVTPKThxoDWnKyS5IQpMC4;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$YPV8XK9MCYxWiATxoDxfinEM9ot3tEj2yVCcAX1vJ3UxCSFoOlY7vC6SBC6TtUBOoiY12Pblk2zYc5gZhwp33yNVn59jpG0o4;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$RxQHMnl8dY4vDSH0GqOTBDtOtXDG79O7Bm7XQMcBKLK6clNpVZQE6qrthmOYEFTG52yr0aDu1MV3paCTvldcsjGdz1NqXEWzK;
   public int m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[97];
   public static final String[] n = new String[97];

   public m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc() {
      super(
         c(21039, 22159),
         c(21038, -1362),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mC9dizgP2qnRzt8OpjfIEHi7UR3wfB0aIyaDlWvhi8fpy1j3kA5HSRQIBEOBebgPNgLRvwv6fVWHqImOrWGbM1qAZGqoeObmJ,
         new String[0]
      );
      f<"A">(this, 3492978656298458L);
      this.m$$YPV8XK9MCYxWiATxoDxfinEM9ot3tEj2yVCcAX1vJ3UxCSFoOlY7vC6SBC6TtUBOoiY12Pblk2zYc5gZhwp33yNVn59jpG0o4 = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$RxQHMnl8dY4vDSH0GqOTBDtOtXDG79O7Bm7XQMcBKLK6clNpVZQE6qrthmOYEFTG52yr0aDu1MV3paCTvldcsjGdz1NqXEWzK = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"LMDoRXixXCBAw0ovHSzc",1465002804>())
         .length();
      char var17 = 25;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 62;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 62;
               var10006 = var22;
            } else {
               var42 = 62;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 62;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 41;
                  case 1 -> 48;
                  case 2 -> 93;
                  case 3 -> 42;
                  case 4 -> 45;
                  case 5 -> 82;
                  default -> 63;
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
            f = new String[2];
            long var8 = 3248176221674121778L;
            long[] var14 = new long[41];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"oBSd0yiw6DHow6xKySh3",153385356>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"0409kT0BvsHvw35W1tm1",1744197843>()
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
                           h = new Integer[41];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              8662, 6366349110321602866L
                           );
                           long var0 = 2976434236445057868L;
                           long[] var6 = new long[8];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"hMzGabjsdpo95C4Z8xnp",935078089>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"jzTGXtl5r8Xuee2fLzGD",1435694664>()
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
                                          j = new Long[8];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"A">(
                                             c(24288, 5223253316661674162L), 6519388568830296L
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"1TgUGWZe8f5TGESUrwJ3",1061243733>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"CpRLyO2yeEjgxvzNt5QN",1720311612>()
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

                        var13 = (var12 = (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"YJ8PxokW78XsxLkDuOHJ",1084356062>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv<"LiUfUFOgslug0dYnoxND",1402909552>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16617;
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
               var21 = v(1192832125436004L);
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
               var21 = v(1192832125436004L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24148) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 21038) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 34;
            case 1 -> 6;
            case 2 -> 27;
            case 3 -> 165;
            case 4 -> 218;
            case 5 -> 171;
            case 6 -> 150;
            case 7 -> 224;
            case 8 -> 58;
            case 9 -> 198;
            case 10 -> 114;
            case 11 -> 125;
            case 12 -> 120;
            case 13 -> 30;
            case 14 -> 157;
            case 15 -> 112;
            case 16 -> 225;
            case 17 -> 92;
            case 18 -> 133;
            case 19 -> 249;
            case 20 -> 184;
            case 21 -> 226;
            case 22 -> 88;
            case 23 -> 151;
            case 24 -> 70;
            case 25 -> 148;
            case 26 -> 182;
            case 27 -> 202;
            case 28 -> 223;
            case 29 -> 43;
            case 30 -> 17;
            case 31 -> 251;
            case 32 -> 28;
            case 33 -> 38;
            case 34 -> 139;
            case 35 -> 188;
            case 36 -> 36;
            case 37 -> 146;
            case 38 -> 79;
            case 39 -> 168;
            case 40 -> 33;
            case 41 -> 119;
            case 42 -> 51;
            case 43 -> 122;
            case 44 -> 113;
            case 45 -> 128;
            case 46 -> 154;
            case 47 -> 186;
            case 48 -> 110;
            case 49 -> 103;
            case 50 -> 166;
            case 51 -> 243;
            case 52 -> 94;
            case 53 -> 46;
            case 54 -> 131;
            case 55 -> 129;
            case 56 -> 145;
            case 57 -> 212;
            case 58 -> 255;
            case 59 -> 91;
            case 60 -> 176;
            case 61 -> 252;
            case 62 -> 175;
            case 63 -> 216;
            case 64 -> 214;
            case 65 -> 141;
            case 66 -> 99;
            case 67 -> 101;
            case 68 -> 241;
            case 69 -> 21;
            case 70 -> 60;
            case 71 -> 159;
            case 72 -> 126;
            case 73 -> 121;
            case 74 -> 135;
            case 75 -> 23;
            case 76 -> 123;
            case 77 -> 189;
            case 78 -> 173;
            case 79 -> 199;
            case 80 -> 169;
            case 81 -> 95;
            case 82 -> 117;
            case 83 -> 203;
            case 84 -> 177;
            case 85 -> 118;
            case 86 -> 137;
            case 87 -> 239;
            case 88 -> 197;
            case 89 -> 248;
            case 90 -> 242;
            case 91 -> 25;
            case 92 -> 246;
            case 93 -> 162;
            case 94 -> 232;
            case 95 -> 174;
            case 96 -> 201;
            case 97 -> 62;
            case 98 -> 32;
            case 99 -> 213;
            case 100 -> 200;
            case 101 -> 54;
            case 102 -> 109;
            case 103 -> 59;
            case 104 -> 161;
            case 105 -> 167;
            case 106 -> 205;
            case 107 -> 236;
            case 108 -> 31;
            case 109 -> 115;
            case 110 -> 164;
            case 111 -> 86;
            case 112 -> 77;
            case 113 -> 215;
            case 114 -> 64;
            case 115 -> 89;
            case 116 -> 142;
            case 117 -> 227;
            case 118 -> 244;
            case 119 -> 138;
            case 120 -> 37;
            case 121 -> 11;
            case 122 -> 147;
            case 123 -> 45;
            case 124 -> 78;
            case 125 -> 195;
            case 126 -> 57;
            case 127 -> 153;
            case 128 -> 53;
            case 129 -> 158;
            case 130 -> 160;
            case 131 -> 82;
            case 132 -> 3;
            case 133 -> 170;
            case 134 -> 87;
            case 135 -> 61;
            case 136 -> 14;
            case 137 -> 190;
            case 138 -> 41;
            case 139 -> 66;
            case 140 -> 85;
            case 141 -> 208;
            case 142 -> 254;
            case 143 -> 15;
            case 144 -> 16;
            case 145 -> 48;
            case 146 -> 237;
            case 147 -> 81;
            case 148 -> 102;
            case 149 -> 93;
            case 150 -> 130;
            case 151 -> 108;
            case 152 -> 229;
            case 153 -> 228;
            case 154 -> 134;
            case 155 -> 140;
            case 156 -> 49;
            case 157 -> 13;
            case 158 -> 187;
            case 159 -> 132;
            case 160 -> 222;
            case 161 -> 217;
            case 162 -> 230;
            case 163 -> 65;
            case 164 -> 204;
            case 165 -> 56;
            case 166 -> 7;
            case 167 -> 180;
            case 168 -> 234;
            case 169 -> 207;
            case 170 -> 44;
            case 171 -> 209;
            case 172 -> 233;
            case 173 -> 211;
            case 174 -> 231;
            case 175 -> 76;
            case 176 -> 22;
            case 177 -> 29;
            case 178 -> 72;
            case 179 -> 247;
            case 180 -> 220;
            case 181 -> 0;
            case 182 -> 8;
            case 183 -> 73;
            case 184 -> 80;
            case 185 -> 42;
            case 186 -> 67;
            case 187 -> 4;
            case 188 -> 111;
            case 189 -> 172;
            case 190 -> 63;
            case 191 -> 250;
            case 192 -> 19;
            case 193 -> 26;
            case 194 -> 1;
            case 195 -> 84;
            case 196 -> 240;
            case 197 -> 183;
            case 198 -> 107;
            case 199 -> 238;
            case 200 -> 196;
            case 201 -> 179;
            case 202 -> 40;
            case 203 -> 191;
            case 204 -> 210;
            case 205 -> 219;
            case 206 -> 144;
            case 207 -> 116;
            case 208 -> 105;
            case 209 -> 245;
            case 210 -> 50;
            case 211 -> 2;
            case 212 -> 104;
            case 213 -> 106;
            case 214 -> 52;
            case 215 -> 18;
            case 216 -> 97;
            case 217 -> 206;
            case 218 -> 98;
            case 219 -> 143;
            case 220 -> 221;
            case 221 -> 163;
            case 222 -> 253;
            case 223 -> 24;
            case 224 -> 156;
            case 225 -> 192;
            case 226 -> 127;
            case 227 -> 149;
            case 228 -> 9;
            case 229 -> 235;
            case 230 -> 194;
            case 231 -> 136;
            case 232 -> 185;
            case 233 -> 74;
            case 234 -> 100;
            case 235 -> 155;
            case 236 -> 5;
            case 237 -> 178;
            case 238 -> 39;
            case 239 -> 71;
            case 240 -> 68;
            case 241 -> 10;
            case 242 -> 124;
            case 243 -> 96;
            case 244 -> 75;
            case 245 -> 35;
            case 246 -> 193;
            case 247 -> 47;
            case 248 -> 69;
            case 249 -> 83;
            case 250 -> 55;
            case 251 -> 20;
            case 252 -> 12;
            case 253 -> 152;
            case 254 -> 90;
            default -> 181;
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

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'm' && var6 != 'c' && var6 != 209 && var6 != 'W') {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 237) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'A') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'm') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'c') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 209) {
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

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void f() {
      m[0] = "TWfRB>TWq\u000eN1N\u001cq\u0010N$Im#K\u0016n";
      m[1] = "I,(\u0019R\u0013I,?E^\u001cSg?[^\tT\u0016m\u0000\u0006H";
      m[2] = boolean.class;
      n[2] = "java/lang/Boolean";
      m[3] = "lc\nsnxlc\u001d/bwv(\u001d1bbqYHn5";
      m[4] = "vg9_6\tvg.\u0003:\u0006l,.\u001d:\u0013k]zEm";
      m[5] = "/\u0006\u001am2\u001f/\u0006\r1>\u00105M\r/>\u00052<_qiN";
      m[6] = "\u0013mI@C:\u0013m^\u001cO5\t&^\u0002O \u000eW\u000eW\u0018f";
      m[7] = "mW6]v\u001fmW!\u0001z\u0010w\u001c!\u001fz\u0005pmsA-O";
      m[8] = "\u0011U|#\\\u0005\u001f\\;+[\u001eR]vjm\u0010\u000eh\u0010?~;\r~`\u0004[Z;~\u0014-[\u00034Q=vEZ\u000fR\u0000\"V=\u000fec>\u0001+*`\u0018\fx \u000ba5>R#.y\u001c!^\u0018\u000bb<\u000be)\u000es`:C\u00065g<\u001df K}\u001bwe_Ibj<b\u00184z0'\u0002\u0003\u0016^#\u001dO";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = void.class;
      n[10] = "java/lang/Void";
      m[11] = "u\u007fP\u0013#\u0018{v\u0017\u001b$\u00036wZZ\u001c4Pj+0\u001f O^=\u0017.!P#29\u000f0_cM\u001d}DoQ\u0017\t%\u001dON,\u000f-AZp\u001b?)\u0000hv\u0015\t{Bp\\O\u000e8E!rF\u001b\u0001\u0005SB\tM\u001b\u0016s,\u000e\fzOy/\u00123\u007f8^^\u0018+~>NL39\u0005\u0016m(.*9";
      m[12] = "<\u0005\u0005qfM<\u0005\u0012-jB&N\u00123jW!?Ck8";
      m[13] = "1|";
      m[14] = "\u001f[\u001f\u0014^ \u001f[\bHR/\u0005\u0010\bVR:\u0002aY\t\u0000q";
      m[15] = "SzMC+{]s\nK,`\u0010rG\n/sT(\u000fa\u0005~\\q3E%Qs~\u0001o'xvk2f*xpL(Cvf|(\u0006^\u0012{Yu%H/|][0_wPQwUx\u0011-\u0006[\r}z~IK\u0016\u0019$%\u0007.'A\u000b K)\u0011J*gMg\u0012V\u0016rK]-_\u001amw|\nhw";
      m[16] = "7^LWlJ<Q]\u0018\rD7ZYB";
      m[17] = "p^b\u001ftd{QsP\u0018guSq\u001f4";
      m[18] = "'Y";
      m[19] = "4\u0003[%'\u000b:\n\u001c- \u0010w\u000bQlw\u001c\u001eU8!=U\u00143B\u0007\u0014\u0010\f\u0004 !%,5U<{\u0000\u001e)\t&\u0000\u000b\f\r\u0015\u0006!\u0005-\u0018\bF1}/\u0013\u0000F\u0005z]\u001a\t\u001c1\u000b)\u0018\u0014\u0005}\u0017\n\t/\u001d\u000f\rP\n\n9\u0006~/\f\u0014\u0000\u0005\u0002]85798P2U-\u0018~\u000b\n>'\u0005-";
      m[20] = "sA(RemmI2\u001d-mwC*Z$v7p,V/qzA*V";
      m[21] = "4\u0011(!cc4\u0011?}ol.Z?coy)+n<68";
      m[22] = "\u0005\u0018>wf\u0003\u000b\u0011y\u007fa\u0018F\u00104>n==\u000f~Rh=\\-%wZ\u0002\u0000\u0015I}x\u001e-\u000fU@F\u001a DTVf;X/bOf_\u001e6&`i:[7@(M\t\\. @G*\u0007*#_d =4t}N-:\b`,X\u0004\u00013ai]#\tOrnb8\rEhk;\u001d\u0000IaRb";
      m[23] = "7_0\u007f=n<P!0Zl)[!{a";
      m[24] = ".$+4m'0,1{\n&!7<!, ";
      m[25] = "PQ\u0000`\u0000kPQ\u0017<\fdJ\u001a\u0017\"\fqMkB}U";
      m[26] = "\u0004[@]@\u0019\u0004[W\u0001L\u0016\u001e\u0010W\u001fL\u0003\u0019a\u0001D\u001dB";
      m[27] = "V}6o{/V}!3w L6!-w5KGpr#v";
      m[28] = "1b\u001d\u0011^\u001d?kZ\u0019Y\u0006rj\u0017X\u000e\n\u001b4~\u0015DC\u0011R\u00043m\u0006\tef\u0015\\:04zOy\b,h`4r\u001a\bt@\u0015|;\u001di\u0000\u0005\u00049\u0016a\u00001\u0003K\u001fhZ\u0005r?\u001duCIn\u001c\fN[;tF\u000fk\u007f2\u00079\tuF1{K=Tq\rAF74k,\u0007\u001d\u000f_a1TV1#\u0017\u0006B\u000b;BkOe\u000b\u001bs\u0000*[\u0003\u000b4\u000b\u0012_\u001f+?g?@\u0013-6q\u0019^=%KrO]D\u0004FQ\no;3bpOy@\u0004?D)\u000f\u001e8aj\u000f\u0007\u0018jmD\u001b\u0005&6uRO{*90D)m>\u0019BR\u0006F\u0001jipLoJ\u000b>uD";
      m[29] = "p&{5p!n.az\u0012=i3";
      m[30] = double.class;
      n[30] = "java/lang/Double";
      m[31] = "J5\b\u0001t\u0012T=\u0012N9\bN7\u000b\u0012(\u0002N P43\nE\u0001\u0010\t.";
      m[32] = "lY:\u000e\u0007glY-R\u000bhv\u0012-L\u000b}qc|\u0016R>";
      m[33] = "\u0016\u0018{Z[r\u0016\u0018l\u0006W}\fSl\u0018Wh\u000b\"=F\u0002#";
      m[34] = "\u001c(A\f\u0006X\u0017'PCnX\u0019(C";
      m[35] = float.class;
      n[35] = "java/lang/Float";
      m[36] = "8\u007fUhYp8\u007fB4U\u007f\"4B*Uj%E\u0013u\u0004+";
      m[37] = "\u0014i\tj4l\u0014i\u001e68c\u000e\"\u001e(8v\tSOso<";
      m[38] = "pwX#P\u0011{xIl=\u0012wfO0\u001f\u001fvs";
      m[39] = "\u0014_i,\u0012k\u0014_~p\u001ed\u000e\u0014~n\u001eq\te.4N2";
      m[40] = "+\u00153ka\u0005+\u0015$7m\n1^$)m\u001f6/q}:^";
      m[41] = "Y\u0011;*i\u0011Y\u0011,ve\u001eCZ,he\u000bD+}71H\u0013\u0017#ew\u000bhF|17";
      m[42] = "\u0000mg*T\u007f\u0000mpvXp\u001a&phXe\u001dW\"3\r!";
      m[43] = long.class;
      n[43] = "java/lang/Long";
      m[44] = "Iq\u0004N8wY#\u0000\u0015_hDbYL3Z\u0012$\t\u001bg\rH/AMo<P`TE_1O%ER&l\u0011~P+";
      m[45] = "|*#d\u000b\u00075%0kfR!):n\n`vik4[7\"h\"d\u0019\u000f4d9mf\u00073,7dVN<?8\t";
      m[46] = "*\u0012Wi3]oO_x\u0002U=QZcngi\u0010\u0005:=0+\u0012HckH:MJh\u0002\t OEai@/\u0016V\u0004";
      m[47] = "!}\u00171[\u001ar|\u00194?\u0016=j_f\u0001\bx:=da\u0016\u007f'5pV\u0015u~=`M\u0018T\r\r7R\tq\u0014=BoHm\u0005\u001chUMA\u000b^C\u0003*R\u0003\f1\u000f7l\u001e\u001e\u007fg\u001fq-\u0019VN\u0016Wz\\>^\u0019q\b8rs\u0010Z\u0005[bM\u001di\u0004\u001dQ~\u0010^\u0002\u000e@`\u000ev\u001a\u001e\u000f\u000f\fh+\n?F\u0003{$g1U\u0010+y\u00153N\u0013pF\f}OJ-w\u001dc\u0000\u000b\u0011";
      m[48] = "W9T\rEn_.VG<i\u0017py\u000e\u0003VAfCX^VP9y\u007f\u0002U[\u0004VfGhk\u001acxAbD aWsNtlxdWlz\u0012v_c|_gDs\\K\u0001\rvLGE@\u001amh}ea\u0017MPC]d!Epmcd0\u001aKqq\u0004bbZAL\\\u001ehIwh\u0001\u001cG6Ug@&T\nCaZd$T\u00026X%\u001c\u0007\u0005h@\\\u001dF^s^7TI\u0007`;bNU\u00063I`UV]\f\u0004mU[RuWbG\t<";
      m[49] = "\u0015)n\u0013\u001bJK/v\u0010kj\u000blz#\u0011v\u0001\rzP\u001a[\n\ra.\u0007P7:H\\W~\u0012-b\u000e%e\u0015\u001cB\u000f7~\u001c\ro\u0019,\n&1lP\u0015\u0000\u0006:~\u0007\u000fd\u0007'h\u001a%\\4\u0011u\u0001T\u0004@\u000bK(\u0013P+/{0Zw?\u000bO\u0013*\u0006\u0006*j#\u0014g\u0006\u0015M*UH'nta\u0001C\u00071q\u0001\u0004H\u00150\u0010^ZK\u00169i\rUYDW";
      m[50] = "\u0019u)%\u0011g\u000ekf!h{\u0011fw \u0004IF$-\u007fT\u001e\u0019kj&\u000e.Ba/%h";
      m[51] = "W7\u0010%\u0007F\\*W!jBU3Dc4EU)@\u001f\rF[1Fc\u000b\u001d\b,-";
      m[52] = "\u000e7\b\u0002KyU=M\u0001-,\u0006:\u0015\u0004A\u001e[}ER-9\u0004-NR\u0016x\u0012\"u";
      m[53] = "\u001f\b#omGD\t2 \u0003\u001aHH19o(\u001f\u0005id\u0003\u0016NO+.?\u0000HUi^aA\u001fW(f2FAOQgs\u001dZQ:.|DI4";
      m[54] = "Y'F6\"3O!\\tRj]0]+>X\tt\u0005|n\u000fY'F6\"3O!\\tR";
      m[55] = "0\u0006\u0006PjF/\u0005\u0016^V@7\u0014\u0001\\*F1y\u0014E8X4B\u0003\u00059\u001aK";
      m[56] = "\u0011Mf}}=\u001b\u0012~=\u001em\u000eBflbk\b/supu\r\u0014d5q7r";
      m[57] = ".\u0002\u001c&O}9\u001cS\"6a&\u0011B#ZSqR\u0012y\f\u0004.\u001c_%P4u\u0016\u001a&6=;\u000f]!]t4VND";
      m[58] = "\u0006Y{iO2\n\u0001zd3(\u0004\u0019scH?#\u0016btHRW\r}#\f U\u0016~x3l\u0003\u0004$&An\u0018\u0007\u007f\u0019";
      m[59] = "`\u0013+KM\u0010s\u000fd\u001f6Va\u001a(u\\Sp\u00075\u0015YXb\u0006TLFHs\u0004?\u0005I\u0011`a";
      m[60] = "\"q.(KK-{(GAO5+%+s\u001dxssGTM\"ps|\u0015[-K";
      m[61] = "FGu\u0018-ON@s\u001aBL\tRd\u000e3Fh.-)3fYEH\u0017;v\u001eNp\u0013'V\u0015\"]\f+P\u001c4{\u0012\u0005Xa7-\u0011|yl\u0014h#\u0003NH5-5xy\u0015\u0001KC&EK/mK \u0017G\u0001yI\u001eK_\u0017-7\u0012D\u001a\u0001K!\u0006dh\u0017d\n9\u0017C5.#rv\u00140&s.LUEo\u0011&[W\u000f\u0016\u0010 S]\u001d'\u001a\u007fK\u001d~";
      m[62] = "N0a\u0010\f\u0006Yp`Rs[L0si\u0019D]&n\t\u001cOO'\u000f";
      m[63] = "?1v\u0004\u0015\u00037&tNl\u0004\u007fxtB\u001d\u000e\u001e\u0004=e\u001d./oX[\u0015>hd`_\t\u001ec\bM@\u0005\u0018j\u001ek^+\u0010\u0017\u001d=]R1\u001a>xo-\u0006>\u001f=yV1c+[\u000f\b\r=\u0005}\u0007\u000e_1+i\u00050\u0003)=={<\fl+[m(,\u001e=tF\u0017_5\u001f>o\\>b\u001a6?\u0005\n(.v\u0003\u0013\f2l\u0006\u0003Q^n=x]\u000b\u001c6T9\u000e\u001d\f=-j\u0001\u000f^S";
      m[64] = "W>>v\u0013\u0017Q::8+N\u0000=%-G|Pptz+\u0017P~x#UI\n< J@\u0011\u0001.*#O\u001b\u0007A";
      m[65] = ":tB\u000e&,,rXLVu>cY\u0013:Gj'\u0001Kj\u0010:tB\u000e&,,rXLV";
      m[66] = ";\u0000\u00120bV+R\u0016k\u0005I6\u0013O2i{kT\u0016k\u0005E0\u0014U%9S6\u000e\u0017U\u007f\u00136\u0002\u001e8:N>\u0013/";
      m[67] = "I\f~1w1O\bz\u007fOh\u001e\u000fej#ZHH82v\rC\f|`\"=\n\u0003ooO";
      m[68] = "#?k+\u0001\u0005%;oe9\\t<ppUn'x/&9R#,\u007fxP])*\u0010";
      m[69] = "@=|~|,\u0013<r{\u0018 \\*~=i*=V7\u001ai\n\f=R$a\u001aK6j }:@ZG?q<ILa!_44O7\"&\u00159lr\u0010Y\"\u001dM7\u0006\"\u0015@yQp|)\u001eWwxz{\u0012yczD'\no7\u0004H(OyQ\u0012\\\b=o~9c{\u0016M4\u0010(\u001aAH<@s7\u0000?0qb)O~\f~r&J9~|i%\u0011\u00063qi(\u001e\u007f`~{zp";
      m[70] = "3Q28@??\t35<>:\u0013\t!X\"1oi\"_ec\u001dk9\\>\\";
      m[71] = "-\u007f\u0013\"MTv~\u0002m#\tz?\u0001tO;-sP-#Vh8]+\u001fPl<\u0013\u0013\u001fQ(~\bmA\u000bj&a/EWk:\u0018r\u001b\f~C]bI\u0002./\u0005bZ\u0016\u0017";
      m[72] = "\u001fX_K{\u001e\u0017O]\u0001\u0002\u0019_\u0011]\u0019\\.\fPM<YL\u0016Pi\nM-*RQLFG!DfNs\u0011O\u0002o\u001aS\u0000\"Z\u0015\n8M\u0017\u0007VAA$<r\u0011\u000b{ 9rULxL6qO\u0016~ 6C]\tM85bC591\rXnL<,Hqi9`C\u0016MV l\u0001!EDpr\u0013\u0018\u0006\u001eK3\u0005\u0017=\u0011\u001aaFLO\u0013\u0001b\u001ds\u0004_\u0012}\u0019\u0018MPKn|";
      m[73] = "]pl\u001e5uXid\u001f_`\r{f\u0006_$\nc1E-&\u0011`jz`+\u0011me\u00033$\u0003?\u000b";
      m[74] = "z2BmQO'l\u0019x(S+(\u0019vDa\u007fkF!\u00106$jCrQ\u000ewm\u001dj(";
      m[75] = "\u001bX\u0014qO7\u0013O\u0016;60[\u0011\\#\b.\u001eA>!h0\u0019\\65_3\u0013\u0005>%D>2v\u000er[/\u0017o>\u0007fn\u000b~\u001f-\\k'p]\u0006\n\f4x\u000ft\u0006\u0011\ne\u001d:n9\u0017V\u001a\u0013G01\u0001_{W?\u0017s;7z6<~X'D;\u000f\u007f\u001e\u0014w68y\r\u0005i(\u0010a\u001dJ_>\fG\u0014vI8\u0016\u0005d(\bo\u0014D\\{\u000f1\f=Z UoHOX;V4w\u0002U;[;\u000eQZ)\tU";
      m[76] = "m \u0002,\u0016o{&\u0018nf6i7\u00191\n\u0004=sAg]SfuC5\u001fk5r\u001d-f:o0\u0003&Z,i*AV";
      m[77] = "\u0011:\u0006Ss5\u0014#\u000eR\u0019?\u0000f\u0013Jh5a\u001aZmh\u0015Pq?S`\u0005\u0017z\u0007W|%\u001c\u0016*Hp#\u0015\u0000\fV^+h\u0003ZU'\ne \u001fgX=A\u0001Zq#\n\u001c5<\u0007}6B\u001b\u001a\u000f{dN5\u000e\rE8V#ZsI7\u00135<e]\u0017a#\u0013NbdJ\u0001Yg)\u0005\u001d\u0004Q7z(V8\u0007Or;W$aSd7O%]\u0006#;IJXG{%I!\u0011H\"6,";
      m[78] = "\u0005gS9rz\rpQs\u000b}E.BZBISx\u0018kHb+FNN1'5C\u0013^GI\u000fMjc3HXS\u0012\u007fye\u001bOO2U$)O\u0013lAH\u0000Cz{Ny%{\u0018K5z-Hjmt[V<s8Wx+CN:JX)}@8uS6@d3fU\bdDZ3t&Pe\u0002{w\u00029\u00129:a\r\u0002\u001dhh\"Vp\u001fskyi>\u001e=6q\u0017`D\u007fn\u0018";
      m[79] = "M\f\u0006gA\u0003E\u001b\u0004-8\u0004\rE\u0004!I\u000el9M\u0006I.]R(8A>\u001aY\u0010<]\u001e\u00115=#Q\u0018\u0018#\u001b=\u007f\u0010e M>\u00061h\u0003\b\fy\u0006L\"M\u001a\u00021\u0011\u0016+l\\\rO8\rdZ_C\u0016\u0019fd\u0003[\u0000M\u0018h\f\u001e\u0016+\u000e|,l\u0000\u0004%C_G\"N\f\b>\u0010'F\\Q\nZ\u0013\u0006`G\f@Qv9W_C\u0010\u000f.I\u0010Gi\u00063SZ\u0010RG%\\a\u0018\u0019\u0014#]\nQ\u0016M08";
      m[80] = "Zu>?&@U\u007f8P,DM/5<\u001e\u0012\brmlIY^$iar\u0018H+Ri9KN*9 6\u0012]O";
      m[81] = "ZP\u0010B\u0011nRG\u0012\bhi\u001a\u0019=AWVL\u000f\u0007\u0017\nV]P=0VUVm\u0012)\u0013hfs'7\u0015bII%\u0018'Ny\u0005<+\u0003lw{2\u00107|R\u000e\u0000<\bK\fd2\u0003\u0013EMs)')el~\t\u001f\u0017]iH\u0001?9ciY^\u0004%q\t\u000b&\u0015\u0015LQw,\u0006#h\fu\u0003y\u0001gMO\u0010E\u0017aW\r`EU3\u000b\\\u001e\u001b\u000fqS5^\u0013\u000b6\tG\\\b\bm6\nQ\b\u0005bOY^\u001aW\f";
      m[82] = "#n\u0007C\u0018w3<\u0003\u0018\u007fh.}ZA\u0013Zs:\u0000\u001e\u007fd(z@VCr.`\u0002&\u001ab}cC_\r|2g:";
      m[83] = ")2;5#):)+(R&8%&+>\u0014jf\u007fuR&$$'*b}.a$L";
      m[84] = "'Y\u0006O\n`0\u0019\u0007\ru;!R.[\u0005'H\u0010\u0018T\n>#Y\u0017\r\u0019[";
      m[85] = "_?u\u00159[D<m\u0014YLJyq\t5~\u00165+_YLH;s\u0017 [VtwngCD?.\u001ceXGd\u0011";
      m[86] = "bU\u0015c<@dQ\u0011-\u0004\u00195V\u000e8h+f\u0012R`\u0004\u0017bF\u00010m\u0018h@n";
      m[87] = "wJr;0e\u007f]pqIb7\u0003XF2}DT~?8NXjSC6\u007fK~`b3VPa=J\u0015L!\u0010=_'D&DM]q\u007f*VHr\u0002\u007f'}O?$u#\u0015X>#~\"K{xwyUlLd jx\u001f:P\u0002GJC@>\u0005M\\`G^3f|]xavyjvM\u0000%ud\u0011y:6i+E\u0002>#d!\u0010p<8gz/>=v:rQ`g4b\u001b";
      m[88] = "\u000e\u00143\u000f\u0002'\u0018\u0012)Mr~\n\u0003(\u0012\u001eL[AuHB\u001bW\u00001\u0018\u001f+\u001e\u000f\"\u0017r";
      m[89] = "\u0000j*\\\b%\b}(\u0016q\"@#(\u001a\u0000(!_a=\u0000\b\u00104\u0004\u0003\b\u0018W?<\u0007\u00148\\S\u0011\u0018\u0018>UE7\u000666(Fa\u0005O\u0017%e$70 \u0001Da!K\u0017\\p\u0007W\u0015+\u0002^!_\u0013y\u000ep5]-%\u0016fa#!*Sp\u000755\n!f(\u001e\ny\nDb7A\u0018]Ajg\u0014(Rm#\u001e\u00036\u001diZ\u000e\u001a<\u0016\u007ff\u0018\u001c&T\u000fc\u0017\u00138\td*\u0018J+l";
      m[90] = "\u00149!F\u001c~\u000f:9G|i\u0001\u007f%Z\u0010[]3\u007f\u0002|2\u0006`\u007f\u0002\u000e0\u001dc$=";
      m[91] = "\u00068S\u0016^qVq\u0010F>o\u00026p\u0015Z}\u0002JD\u0005Bf\u000e*A\u000ePgo";
      m[92] = "\u0010\u0017?\u00065[N\u0011'\u0005EuO\u0018q\u0005}Y<\b\u0000I\u000f\u001a9\u000e3\b#\u0016\u001d\u0002\u000b:\u0003B\u0004'\u0001N?l\u0007\u0015$0\"u>Q$M&\u0014\u00144zNxo\u0005\u0006=4\u0001GA\u0002,\u0016\u001cy\u001e\t\u001e6tL?\u0002\u0006H7RN\u0002\n\u000f\u0017h8\u0005\u000b\u0017\u0014`\";x\u0013!l,\u0014\r\u0006?\u0013\u001cR\u0013t9P\u0007\u00123E A\u0003\rAJ/HDV3H4K\u001fi";
      m[93] = "[\u001csBtvL\u0002<F\rjS\u000f-GaX\u0004Mt\u001e1\u000fEL?GdwT\u0013=L\r6N\u00112Ef\u007fAH! ";
      m[94] = ".l\u0018\u0006K-(h\u001cHstyo\u0003]\u001fF**[\u0006s-),^S\rssn\u0006:L e~\rC\u001f/w,c";
      m[95] = "\t+\u000foUERp\fu3O\u0005}\u0016\u007fZC<s\u0016o^%[j\u0010mVN\u0012eI~3";
      m[96] = "\u001aao;>!\r\u007f ?G=\u0012r1>+\u000fF7od{X\u0007\u007f:4=?DpnhG!\u001f52)w)O61Y";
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
               var10 = v(1192832125436004L);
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
               case 0 -> 33;
               case 1 -> 25;
               case 2 -> 38;
               case 3 -> 3;
               case 4 -> 42;
               case 5 -> 37;
               case 6 -> 49;
               case 7 -> 36;
               case 8 -> 61;
               case 9 -> 12;
               case 10 -> 53;
               case 11 -> 21;
               case 12 -> 51;
               case 13 -> 11;
               case 14 -> 16;
               case 15 -> 62;
               case 16 -> 1;
               case 17 -> 5;
               case 18 -> 56;
               case 19 -> 57;
               case 20 -> 29;
               case 21 -> 19;
               case 22 -> 18;
               case 23 -> 48;
               case 24 -> 39;
               case 25 -> 32;
               case 26 -> 40;
               case 27 -> 28;
               case 28 -> 58;
               case 29 -> 52;
               case 30 -> 43;
               case 31 -> 24;
               case 32 -> 14;
               case 33 -> 15;
               case 34 -> 9;
               case 35 -> 20;
               case 36 -> 10;
               case 37 -> 7;
               case 38 -> 44;
               case 39 -> 41;
               case 40 -> 59;
               case 41 -> 34;
               case 42 -> 13;
               case 43 -> 27;
               case 44 -> 22;
               case 45 -> 30;
               case 46 -> 2;
               case 47 -> 31;
               case 48 -> 55;
               case 49 -> 46;
               case 50 -> 45;
               case 51 -> 60;
               case 52 -> 35;
               case 53 -> 0;
               case 54 -> 6;
               case 55 -> 4;
               case 56 -> 23;
               case 57 -> 63;
               case 58 -> 26;
               case 59 -> 8;
               case 60 -> 47;
               case 61 -> 54;
               case 62 -> 50;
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

            n[var2] = new String(var10);
            return var2;
         }
      }
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockPos param1, BlockState param2, Item param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 3
      // 001: instanceof net/minecraft/item/BlockItem
      // 004: ifeq 230
      // 007: aload 3
      // 008: checkcast net/minecraft/item/BlockItem
      // 00b: astore 4
      // 00d: aload 4
      // 00f: ldc2_w 5910382542943708
      // 012: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: instanceof net/minecraft/block/SaplingBlock
      // 01a: ifeq 07e
      // 01d: aload 2
      // 01e: getstatic net/minecraft/registry/tag/BlockTags.field_29822 Lnet/minecraft/registry/tag/TagKey;
      // 021: ldc2_w 6564743901958436
      // 024: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ifne 039
      // 02c: goto 033
      // 02f: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 032: athrow
      // 033: bipush 0
      // 034: ireturn
      // 035: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 038: athrow
      // 039: aload 2
      // 03a: getstatic net/minecraft/registry/tag/BlockTags.field_29822 Lnet/minecraft/registry/tag/TagKey;
      // 03d: ldc2_w 6564743901958436
      // 040: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ifeq 07c
      // 048: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 04b: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 04e: aload 1
      // 04f: ldc2_w 3829766708527923
      // 052: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 5817247183323666
      // 05a: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 062: ldc2_w 4076375115691191
      // 065: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ifeq 07c
      // 06d: goto 074
      // 070: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 073: athrow
      // 074: bipush 1
      // 075: goto 07d
      // 078: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07b: athrow
      // 07c: bipush 0
      // 07d: ireturn
      // 07e: aload 4
      // 080: ldc2_w 5910382542943708
      // 083: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: instanceof net/minecraft/block/NetherWartBlock
      // 08b: ifeq 0da
      // 08e: aload 2
      // 08f: getstatic net/minecraft/block/Blocks.field_10114 Lnet/minecraft/block/Block;
      // 092: ldc2_w 4076375115691191
      // 095: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ifeq 0d8
      // 09d: goto 0a4
      // 0a0: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a3: athrow
      // 0a4: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a7: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0aa: aload 1
      // 0ab: ldc2_w 3829766708527923
      // 0ae: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w 5817247183323666
      // 0b6: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 0be: ldc2_w 4076375115691191
      // 0c1: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ifeq 0d8
      // 0c9: goto 0d0
      // 0cc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0cf: athrow
      // 0d0: bipush 1
      // 0d1: goto 0d9
      // 0d4: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d7: athrow
      // 0d8: bipush 0
      // 0d9: ireturn
      // 0da: aload 4
      // 0dc: ldc2_w 5910382542943708
      // 0df: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: instanceof net/minecraft/block/CropBlock
      // 0e7: ifeq 136
      // 0ea: aload 2
      // 0eb: getstatic net/minecraft/block/Blocks.field_10362 Lnet/minecraft/block/Block;
      // 0ee: ldc2_w 4076375115691191
      // 0f1: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifeq 134
      // 0f9: goto 100
      // 0fc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ff: athrow
      // 100: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 103: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 106: aload 1
      // 107: ldc2_w 3829766708527923
      // 10a: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 5817247183323666
      // 112: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 11a: ldc2_w 4076375115691191
      // 11d: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ifeq 134
      // 125: goto 12c
      // 128: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 12b: athrow
      // 12c: bipush 1
      // 12d: goto 135
      // 130: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 133: athrow
      // 134: bipush 0
      // 135: ireturn
      // 136: aload 4
      // 138: ldc2_w 5910382542943708
      // 13b: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: instanceof net/minecraft/block/SugarCaneBlock
      // 143: ifeq 230
      // 146: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 149: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 14c: aload 1
      // 14d: ldc2_w 3829766708527923
      // 150: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w 5817247183323666
      // 158: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 160: ldc2_w 4076375115691191
      // 163: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ifne 178
      // 16b: goto 172
      // 16e: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 171: athrow
      // 172: bipush 0
      // 173: ireturn
      // 174: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 177: athrow
      // 178: aload 2
      // 179: getstatic net/minecraft/registry/tag/BlockTags.field_29822 Lnet/minecraft/registry/tag/TagKey;
      // 17c: ldc2_w 6564743901958436
      // 17f: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ifne 1a3
      // 187: aload 2
      // 188: getstatic net/minecraft/registry/tag/BlockTags.field_15466 Lnet/minecraft/registry/tag/TagKey;
      // 18b: ldc2_w 6564743901958436
      // 18e: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ifne 1a3
      // 196: goto 19d
      // 199: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19c: athrow
      // 19d: bipush 0
      // 19e: ireturn
      // 19f: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1a2: athrow
      // 1a3: getstatic net/minecraft/util/math/Direction$Type.field_11062 Lnet/minecraft/util/math/Direction$Type;
      // 1a6: ldc2_w 3909945059643112
      // 1a9: invokedynamic í (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: astore 5
      // 1b0: aload 5
      // 1b2: ldc2_w 5981300101946769
      // 1b5: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ifeq 230
      // 1bd: aload 5
      // 1bf: ldc2_w 4417828656367819
      // 1c2: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: checkcast net/minecraft/util/math/Direction
      // 1ca: astore 6
      // 1cc: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1cf: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 1d2: aload 1
      // 1d3: aload 6
      // 1d5: ldc2_w 5402997530316942
      // 1d8: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ldc2_w 4714226583017027
      // 1e0: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/fluid/FluidState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: astore 7
      // 1e7: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1ea: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 1ed: aload 1
      // 1ee: aload 6
      // 1f0: ldc2_w 5402997530316942
      // 1f3: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w 5817247183323666
      // 1fb: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: astore 2
      // 201: aload 7
      // 203: getstatic net/minecraft/registry/tag/FluidTags.field_15517 Lnet/minecraft/registry/tag/TagKey;
      // 206: ldc2_w 3244913427139783
      // 209: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ifne 22e
      // 211: aload 2
      // 212: getstatic net/minecraft/block/Blocks.field_10110 Lnet/minecraft/block/Block;
      // 215: ldc2_w 4076375115691191
      // 218: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ifne 22e
      // 220: goto 227
      // 223: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 226: athrow
      // 227: goto 1b0
      // 22a: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 22d: athrow
      // 22e: bipush 1
      // 22f: ireturn
      // 230: bipush 0
      // 231: ireturn
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(BlockPos var1, Hand var2) {
      try {
         f<"í">(
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
            m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
            var2,
            new BlockHitResult(f<"í">(var1, 6258387872597283L), Direction.field_11036, var1, false),
            5063825754365557L
         );
         f<"í">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, var2, 6643543241626565L);
         f<"í">(
            this.m$$RxQHMnl8dY4vDSH0GqOTBDtOtXDG79O7Bm7XQMcBKLK6clNpVZQE6qrthmOYEFTG52yr0aDu1MV3paCTvldcsjGdz1NqXEWzK,
            (
                     (int)(
                           c(27978, 5894523430525907737L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(4331, 4528075007782998036L)
                              )
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(25710, 5518540037408892034L)
                           & b(8745, 1593527628462777033L)
                           & b(8745, 1593527628462777033L)
                  )
                  << b(17609, 3053420072395113504L)
               | (int)(
                     c(29504, 9178657820773788950L)
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> b(17609, 3053420072395113504L)
                              & b(8745, 1593527628462777033L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(8745, 1593527628462777033L)
                     & b(8745, 1593527628462777033L),
            5199157598306621L
         );
         this.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR++;
         if (f<"í">(
            (Boolean)f<"í">(this.m$$qe5ZZUvNVSjXvFO1qmp9qefBBufYsSgO4hJxvTombs1ygLMehnnftBz5N6F6Me1TxTUpqXQIhryZjJf31AfL88B9zA6cH2D35, 6413068978909621L),
            6715273709625523L
         )) {
            f<"í">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi,
               f<"A">(
                  f<"í">(var1, 6258387872597283L),
                  (
                           (int)(
                                 c(20784, 1314540584389939040L)
                                    - (
                                       āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                          & b(8745, 1593527628462777033L)
                                    )
                              )
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    >>> b(17609, 3053420072395113504L)
                                 & b(8745, 1593527628462777033L)
                                 & b(8745, 1593527628462777033L)
                        )
                        << b(17609, 3053420072395113504L)
                     | (int)(
                           c(16457, 6710953014949355036L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> b(17609, 3053420072395113504L)
                                    & b(8745, 1593527628462777033L)
                              )
                        )
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & b(8745, 1593527628462777033L)
                           & b(8745, 1593527628462777033L),
                  3374770284798988L
               ),
               0,
               4864141482478290L
            );
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(BlockState param1, BlockPos param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 3585074026758069
      // 004: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: instanceof net/minecraft/block/SaplingBlock
      // 00c: ifeq 015
      // 00f: bipush 0
      // 010: ireturn
      // 011: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 014: athrow
      // 015: aload 1
      // 016: ldc2_w 3585074026758069
      // 019: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 4
      // 020: aload 4
      // 022: instanceof net/minecraft/block/CropBlock
      // 025: ifeq 04e
      // 028: aload 4
      // 02a: checkcast net/minecraft/block/CropBlock
      // 02d: astore 3
      // 02e: aload 3
      // 02f: aload 1
      // 030: ldc2_w 6041937084056277
      // 033: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)I bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 3
      // 039: ldc2_w 6345733830590093
      // 03c: invokedynamic í (Ljava/lang/Object;J)I bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: if_icmpne 04c
      // 044: bipush 1
      // 045: goto 04d
      // 048: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 04b: athrow
      // 04c: bipush 0
      // 04d: ireturn
      // 04e: aload 1
      // 04f: ldc2_w 3585074026758069
      // 052: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: instanceof net/minecraft/block/NetherWartBlock
      // 05a: ifeq 0c9
      // 05d: aload 1
      // 05e: getstatic net/minecraft/block/NetherWartBlock.field_11306 Lnet/minecraft/state/property/IntProperty;
      // 061: ldc2_w 6772788078913875
      // 064: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Comparable; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: checkcast java/lang/Integer
      // 06c: ldc2_w 4952205496627203
      // 06f: invokedynamic í (Ljava/lang/Object;J)I bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: sipush 5417
      // 077: ldc2_w 8987824164193260996
      // 07a: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 07d: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 080: ixor
      // 081: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 084: sipush 14846
      // 087: ldc2_w 1131836543129450768
      // 08a: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 08d: iand
      // 08e: iushr
      // 08f: sipush 6087
      // 092: ldc2_w 4409220380684801803
      // 095: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 098: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 09b: ixor
      // 09c: sipush 2882
      // 09f: ldc2_w 3516814940247018422
      // 0a2: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 0a5: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0a8: sipush 30000
      // 0ab: ldc2_w 1774794391289247226
      // 0ae: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 0b1: iand
      // 0b2: isub
      // 0b3: ishl
      // 0b4: ior
      // 0b5: if_icmpne 0c7
      // 0b8: goto 0bf
      // 0bb: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0be: athrow
      // 0bf: bipush 1
      // 0c0: goto 0c8
      // 0c3: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c6: athrow
      // 0c7: bipush 0
      // 0c8: ireturn
      // 0c9: aload 1
      // 0ca: ldc2_w 3585074026758069
      // 0cd: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: instanceof net/minecraft/block/SugarCaneBlock
      // 0d5: ifeq 0ff
      // 0d8: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0db: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0de: aload 2
      // 0df: ldc2_w 4617791972261688
      // 0e2: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 5817247183323666
      // 0ea: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: getstatic net/minecraft/block/Blocks.field_10424 Lnet/minecraft/block/Block;
      // 0f2: ldc2_w 4076375115691191
      // 0f5: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ireturn
      // 0fb: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0fe: athrow
      // 0ff: bipush 0
      // 100: ireturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      VQQSW9GbXlljQWBOHxDEKQlr52IbhtvvJ7by44tphw0XqecLDFQ0OIHJupuubwT52Vv5FNxkJpdf322ud01iuJLeX88yX3FOx var1
   ) {
      Iterator var2 = f<"í">(
         f<"í">(
            (zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)f<"í">(
               this.m$$MgJ6mNpnHECW5iJ3DMwNlbtYPVHDlaaQr1OpDDoBhJWMg0DGmIOfwTdxffK3dQppYP2eb0UY1TlX75pr8ba2sWsgqusmWZFkr, 6413068978909621L
            ),
            this,
            4326485540928849L
         ),
         4002580762415892L
      );

      while (f<"í">(var2, 5981300101946769L)) {
         BlockPos var3 = (BlockPos)f<"í">(var2, 4417828656367819L);

         try {
            if (this.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR
               >= f<"í">(
                  (Integer)f<"í">(this.m$$bYbeV0kTmcuoTjWbHIlmkREEX7aUNOD1uIg45ptA9P0zNhtzYwslSpBiX6bNoiLNCrXSIYvaC8SIngs7bO1z9lasqCNE3q1Eh, 6413068978909621L),
                  4952205496627203L
               )) {
               break;
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }

         f<"í">(
            this,
            var3,
            f<"í">(
               f<"í">(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687,
                  new BlockStateRaycastContext(
                     f<"í">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 4749889999365513L),
                     f<"í">(var3, 6258387872597283L),
                     var0 -> true
                  ),
                  3120636177301034L
               ),
               5223878539041362L
            ),
            (
                  (
                           b(219, 2076521835041996832L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 1
                        )
                        >>> 3
                     | (
                           b(16323, 7051317054714412852L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 1
                        )
                        << b(5693, 1325570310286333647L)
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  >>> 1,
            5304231969038947L
         );
      }

      this.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR = 0;
   }

   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      BlockPos param1, Direction param2, boolean param3, int param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 006: aload 1
      // 007: ldc2_w 5817247183323666
      // 00a: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: ldc2_w 3585074026758069
      // 012: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: instanceof net/minecraft/block/SaplingBlock
      // 01a: ifeq 022
      // 01d: return
      // 01e: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 021: athrow
      // 022: aload 0
      // 023: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$MGxfxWUXGFq12BL8BPaJ72lSkyo20p88Tsif3XzKiaX6tgmwX6nbJkyysD1svmf26I4Q1zIoj22l2hBUSPmZ9QYmlMCxgL445 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 026: ldc2_w 6413068978909621
      // 029: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: checkcast java/lang/Boolean
      // 031: ldc2_w 6715273709625523
      // 034: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ifeq 06d
      // 03c: aload 0
      // 03d: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$YPV8XK9MCYxWiATxoDxfinEM9ot3tEj2yVCcAX1vJ3UxCSFoOlY7vC6SBC6TtUBOoiY12Pblk2zYc5gZhwp33yNVn59jpG0o4 Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 040: aload 0
      // 041: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$5BDRIs5xieV1j5QkzwTuS66oTkbmB7icPdXTLvJdZ6NuxsSzY0urGH40TOZjFrC3LqBwvdGd4Hi4X9Gs7jQQQlfB1fhQyswqb Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 044: ldc2_w 6413068978909621
      // 047: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: checkcast java/lang/Float
      // 04f: ldc2_w 3617385292985386
      // 052: invokedynamic í (Ljava/lang/Object;J)F bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: f2d
      // 058: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 05b: ldc2_w 5478623301395078
      // 05e: invokedynamic í (Ljava/lang/Object;DLjava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifne 072
      // 066: goto 06d
      // 069: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06c: athrow
      // 06d: return
      // 06e: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 071: athrow
      // 072: iload 3
      // 073: ifne 09c
      // 076: aload 0
      // 077: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$BOOQjlbmEfX2u1UDzI6BhkszZriQbPkpACKH17JCDCIyQUEYqCQbzWMClKH4uhFw4M2Iki6yMvVhEggSXvbSqY4IzxlWEtqv8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 07a: ldc2_w 6413068978909621
      // 07d: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: checkcast java/lang/Boolean
      // 085: ldc2_w 6715273709625523
      // 088: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifeq 09c
      // 090: goto 097
      // 093: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 096: athrow
      // 097: return
      // 098: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09b: athrow
      // 09c: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 09f: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 0a2: aload 1
      // 0a3: aload 2
      // 0a4: ldc2_w 3771796511626647
      // 0a7: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: pop
      // 0ad: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0b0: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0b3: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 0b6: ldc2_w 6643543241626565
      // 0b9: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 0
      // 0bf: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$RxQHMnl8dY4vDSH0GqOTBDtOtXDG79O7Bm7XQMcBKLK6clNpVZQE6qrthmOYEFTG52yr0aDu1MV3paCTvldcsjGdz1NqXEWzK Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 0c2: sipush 2547
      // 0c5: ldc2_w 2450334289776068878
      // 0c8: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 0cb: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ce: iload 4
      // 0d0: bipush -1
      // 0d1: ixor
      // 0d2: iand
      // 0d3: isub
      // 0d4: iload 4
      // 0d6: bipush -1
      // 0d7: ixor
      // 0d8: ixor
      // 0d9: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0dc: iload 4
      // 0de: iand
      // 0df: isub
      // 0e0: ldc2_w 5199157598306621
      // 0e3: invokedynamic í (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 0
      // 0e9: dup
      // 0ea: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR I
      // 0ed: bipush 1
      // 0ee: iadd
      // 0ef: putfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR I
      // 0f2: aload 0
      // 0f3: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$YPV8XK9MCYxWiATxoDxfinEM9ot3tEj2yVCcAX1vJ3UxCSFoOlY7vC6SBC6TtUBOoiY12Pblk2zYc5gZhwp33yNVn59jpG0o4 Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 0f6: sipush 1503
      // 0f9: ldc2_w 530372816349518728
      // 0fc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.c (IJ)J
      // 0ff: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 102: sipush 11998
      // 105: ldc2_w 8247607204312411670
      // 108: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 10b: ishl
      // 10c: i2l
      // 10d: lxor
      // 10e: iload 4
      // 110: sipush 11998
      // 113: ldc2_w 8247607204312411670
      // 116: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 119: iushr
      // 11a: i2l
      // 11b: lxor
      // 11c: l2i
      // 11d: ldc2_w 5199157598306621
      // 120: invokedynamic í (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 0
      // 126: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$qe5ZZUvNVSjXvFO1qmp9qefBBufYsSgO4hJxvTombs1ygLMehnnftBz5N6F6Me1TxTUpqXQIhryZjJf31AfL88B9zA6cH2D35 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 129: ldc2_w 6413068978909621
      // 12c: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: checkcast java/lang/Boolean
      // 134: ldc2_w 6715273709625523
      // 137: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 18a
      // 13f: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi Lme/mioclient/m$$VCHpUNUWWDCidVH9LGEGGy3c73wKiwojWTRqg6BjeAcwplkw15hF1pr29h8eKrKXw3Qak6pr08a5lM5OFDfU4IVVMGOau2PTs;
      // 142: aload 1
      // 143: ldc2_w 6258387872597283
      // 146: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: sipush 252
      // 14e: ldc2_w 8974789600287907501
      // 151: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.c (IJ)J
      // 154: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 157: sipush 11998
      // 15a: ldc2_w 8247607204312411670
      // 15d: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 160: ishl
      // 161: i2l
      // 162: lxor
      // 163: iload 4
      // 165: sipush 11998
      // 168: ldc2_w 8247607204312411670
      // 16b: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 16e: iushr
      // 16f: i2l
      // 170: lxor
      // 171: l2i
      // 172: ldc2_w 3374770284798988
      // 175: invokedynamic A (Ljava/lang/Object;IJ)[F bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: bipush 0
      // 17b: ldc2_w 4864141482478290
      // 17e: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: goto 18a
      // 186: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 189: athrow
      // 18a: return
   }

   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(BlockPos var1, Hand var2, int var3) {
      try {
         if (f<"í">(
            (Boolean)f<"í">(this.m$$qe5ZZUvNVSjXvFO1qmp9qefBBufYsSgO4hJxvTombs1ygLMehnnftBz5N6F6Me1TxTUpqXQIhryZjJf31AfL88B9zA6cH2D35, 6413068978909621L),
            6715273709625523L
         )) {
            f<"í">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi,
               f<"A">(
                  f<"A">(var1, 3184088524428280L),
                  (
                        b(10405, 292369125387528276L)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & ~var3
                              )
                           ^ ~var3
                     )
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & var3
                     ),
                  3374770284798988L
               ),
               0,
               4864141482478290L
            );
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      f<"í">(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1761,
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724,
         var2,
         new BlockHitResult(f<"A">(var1, 3184088524428280L), Direction.field_11036, var1, false),
         5063825754365557L
      );
      f<"í">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, var2, 6643543241626565L);
      f<"í">(
         this.m$$RxQHMnl8dY4vDSH0GqOTBDtOtXDG79O7Bm7XQMcBKLK6clNpVZQE6qrthmOYEFTG52yr0aDu1MV3paCTvldcsjGdz1NqXEWzK,
         (
               (
                        (
                              (
                                       b(18225, 3579429171008669658L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var3
                                    )
                                    >>> b(23972, 2243830075713068394L)
                                 | (
                                       b(11541, 9129540203861667294L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var3
                                    )
                                    << b(21880, 2472023910153164185L)
                           )
                           ^ var3
                     )
                     >>> 3
                  | (
                        (
                              (
                                       b(11541, 9129540203861667294L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var3
                                    )
                                    >>> b(5185, 1576480615340954808L)
                                 | (
                                       b(11541, 9129540203861667294L)
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             + var3
                                    )
                                    << b(20881, 5652639682551517540L)
                           )
                           ^ var3
                     )
                     << b(28570, 6896583704653508479L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         5199157598306621L
      );
      this.m$$HAwR48EY7DlVKn8dUdXRzhGtytBiVjbwWjncHl26KnS5O5ycrzjmgs0ZWZUHivw98faZAdIxNbr4ao2NjTEBVUIVf2QmPUofR++;
   }

   public boolean m$$zaVZwejDS8meNrGYQgv4L3ZqA6ye47HbYtYo2r29l2q9KPGG6sqTBGr4r8MDhntTMvzqGLNWdM3EvmI46X3DNAj7mxqXfuZpc(Item param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: instanceof net/minecraft/item/BlockItem
      // 004: ifeq 037
      // 007: aload 1
      // 008: checkcast net/minecraft/item/BlockItem
      // 00b: astore 3
      // 00c: aload 3
      // 00d: ldc2_w 5910382542943708
      // 010: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: instanceof net/minecraft/block/SaplingBlock
      // 018: ifeq 037
      // 01b: aload 0
      // 01c: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$0ySqLo1sDzPOZGe0Gc8Gm42aIBQVXwo7JQheE1S69xswJK43LyBN4QncwgJL6gDIWOZfb4PxiChhVTPKThxoDWnKyS5IQpMC4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 01f: ldc2_w 6413068978909621
      // 022: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: checkcast java/lang/Boolean
      // 02a: ldc2_w 6715273709625523
      // 02d: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ireturn
      // 033: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 036: athrow
      // 037: aload 1
      // 038: getstatic net/minecraft/item/Items.field_8317 Lnet/minecraft/item/Item;
      // 03b: if_acmpne 05f
      // 03e: aload 0
      // 03f: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$Tt9F9smsPrwf9hoWzDKZrQ5pckT4CxfyLFBtlVGlwlyOqXB2bdxP4tUAA6zuluSPymhHWB3D9lX2rKdafZjV4HPJFeaJszrMy Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 042: ldc2_w 6413068978909621
      // 045: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: checkcast java/lang/Boolean
      // 04d: ldc2_w 6715273709625523
      // 050: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifne 14a
      // 058: goto 05f
      // 05b: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05e: athrow
      // 05f: aload 1
      // 060: getstatic net/minecraft/item/Items.field_8179 Lnet/minecraft/item/Item;
      // 063: if_acmpne 08e
      // 066: goto 06d
      // 069: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 06c: athrow
      // 06d: aload 0
      // 06e: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$KICPkTlBSmmtiPzW0iEqIHsBW8wubhVK9WILbwhoPxh8YfPIWwoLHnI1a5x7Ogm7gxtqe0u4NLPnv0ucJkWB8ZcagQxQLLFL4 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 071: ldc2_w 6413068978909621
      // 074: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: checkcast java/lang/Boolean
      // 07c: ldc2_w 6715273709625523
      // 07f: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifne 14a
      // 087: goto 08e
      // 08a: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 08d: athrow
      // 08e: aload 1
      // 08f: getstatic net/minecraft/item/Items.field_8567 Lnet/minecraft/item/Item;
      // 092: if_acmpne 0bd
      // 095: goto 09c
      // 098: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09b: athrow
      // 09c: aload 0
      // 09d: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$LzNvQoLBmDVEwkzhRjJAgRG5kD1jRhpOnhbkuh5wiYbL8y85ugUqlt4nXCE2Z2GUXzkRCeBsqGJ5dXHzx2DQwYuO8uheo4G2J Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0a0: ldc2_w 6413068978909621
      // 0a3: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: checkcast java/lang/Boolean
      // 0ab: ldc2_w 6715273709625523
      // 0ae: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifne 14a
      // 0b6: goto 0bd
      // 0b9: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0bc: athrow
      // 0bd: aload 1
      // 0be: getstatic net/minecraft/item/Items.field_8309 Lnet/minecraft/item/Item;
      // 0c1: if_acmpne 0ec
      // 0c4: goto 0cb
      // 0c7: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ca: athrow
      // 0cb: aload 0
      // 0cc: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$TkhcjpY7DrThCw9bAowlkPeZb7yZuLNdSNbjuEJpUQy9HHQ6ZzMEMMg3YZkCLRbafD67uRiVVVZ8ZiZOMzFBi0Fi1tC6heE9z Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0cf: ldc2_w 6413068978909621
      // 0d2: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: checkcast java/lang/Boolean
      // 0da: ldc2_w 6715273709625523
      // 0dd: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ifne 14a
      // 0e5: goto 0ec
      // 0e8: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0eb: athrow
      // 0ec: aload 1
      // 0ed: getstatic net/minecraft/item/Items.field_17531 Lnet/minecraft/item/Item;
      // 0f0: if_acmpne 11b
      // 0f3: goto 0fa
      // 0f6: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$kmVt3774gjFuXOkQSGo90olGMUZp2I4YnJGqrfRgy1GInpkHO5VTD7REUH9o85I7gbGU1lh8ymNoZNypWGRqZV4vwZz1lQiwJ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0fe: ldc2_w 6413068978909621
      // 101: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: checkcast java/lang/Boolean
      // 109: ldc2_w 6715273709625523
      // 10c: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ifne 14a
      // 114: goto 11b
      // 117: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 11a: athrow
      // 11b: aload 1
      // 11c: getstatic net/minecraft/item/Items.field_8790 Lnet/minecraft/item/Item;
      // 11f: if_acmpne 152
      // 122: goto 129
      // 125: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 128: athrow
      // 129: aload 0
      // 12a: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$6VXbCfHGIAXefJe0mxWWXIEFWZtY6FbVCYYxLJfAJTBlCHr6jKIGULEplA5H6qXzZEKExJ2B2ZjzWOdWMt8mN9VQVg2ZuxxW3 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 12d: ldc2_w 6413068978909621
      // 130: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: checkcast java/lang/Boolean
      // 138: ldc2_w 6715273709625523
      // 13b: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ifeq 152
      // 143: goto 14a
      // 146: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 149: athrow
      // 14a: bipush 1
      // 14b: goto 153
      // 14e: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 151: athrow
      // 152: bipush 0
      // 153: ireturn
   }

   public static String m$$mHWYGrfFrug489rlsfEhynj0cmeiqETEAw9YoFhUYxofRHVstztl5jfqsXgIaTRpWiM1wFCTFNh8Pif4d7N3pUWa7XjjaOjgv(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-128, -37, 26, 27, 115, 19, -96, -43, 9};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public Hand m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(Predicate var1, int var2) {
      try {
         if (f<"í">(
            var1,
            f<"í">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 6087299362497455L),
            4153791761693401L
         )) {
            return Hand.field_5808;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      try {
         return f<"í">(
               var1,
               f<"í">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 4790941901530442L),
               4153791761693401L
            )
            ? Hand.field_5810
            : null;
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }
   }

   public void m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(
      BlockPos param1, Direction param2, int param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 006: aload 1
      // 007: ldc2_w 5817247183323666
      // 00a: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: astore 4
      // 011: aload 4
      // 013: getstatic net/minecraft/block/Blocks.field_10424 Lnet/minecraft/block/Block;
      // 016: ldc2_w 4076375115691191
      // 019: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: istore 5
      // 020: aload 0
      // 021: aload 0
      // 022: invokedynamic test (Lme/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$bbeNkSQujnzcYBth4lKKzyLe0EkCLf6zjHcEMNTMYqdb6aTjDGp98ZxhWRq5geV7pHGfAWgyCh20GrHaP5bsZChxFRrYEKQ0q (Lnet/minecraft/item/ItemStack;)Z, (Lnet/minecraft/item/ItemStack;)Z ]
      // 027: sipush 7410
      // 02a: ldc2_w 1356405796753595451
      // 02d: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 030: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 033: iload 3
      // 034: bipush -1
      // 035: ixor
      // 036: iand
      // 037: isub
      // 038: iload 3
      // 039: bipush -1
      // 03a: ixor
      // 03b: ixor
      // 03c: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 03f: iload 3
      // 040: iand
      // 041: isub
      // 042: ldc2_w 6167624921165225
      // 045: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 6
      // 04c: aload 0
      // 04d: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$AAn5FimuA3xBQaxob6nzUhBeHqKpjrwcyYcyO2atO0EFh2TAcilDdBtDz9EWgaosBYFyMmx4nkMZcYgemZDBIgabiFCzvqSzc Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 050: ldc2_w 6413068978909621
      // 053: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: checkcast java/lang/Boolean
      // 05b: ldc2_w 6715273709625523
      // 05e: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifeq 0b3
      // 066: aload 6
      // 068: ifnull 0b3
      // 06b: goto 072
      // 06e: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 071: athrow
      // 072: aload 0
      // 073: aload 1
      // 074: aload 4
      // 076: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 079: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 07c: aload 6
      // 07e: ldc2_w 4569216455055795
      // 081: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w 4264374157368374
      // 089: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w 5570885668859542
      // 091: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 0b3
      // 099: goto 0a0
      // 09c: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: aload 1
      // 0a2: aload 6
      // 0a4: ldc2_w 4433854605266336
      // 0a7: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: goto 234
      // 0af: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: aload 4
      // 0b6: ldc2_w 3585074026758069
      // 0b9: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w 3659341995647842
      // 0c1: invokedynamic í (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: sipush 15883
      // 0c9: ldc2_w 4259052670117077087
      // 0cc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.c (IJ)J
      // 0cf: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d2: sipush 25939
      // 0d5: ldc2_w 6503092440860992928
      // 0d8: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 0db: ishl
      // 0dc: i2l
      // 0dd: lxor
      // 0de: iload 3
      // 0df: sipush 11998
      // 0e2: ldc2_w 8247607204312411670
      // 0e5: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 0e8: iushr
      // 0e9: i2l
      // 0ea: lxor
      // 0eb: l2i
      // 0ec: ldc2_w 5123947628645119
      // 0ef: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ifeq 234
      // 0f7: aload 0
      // 0f8: aload 4
      // 0fa: aload 1
      // 0fb: ldc2_w 6277026007357704
      // 0fe: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: istore 7
      // 105: aload 0
      // 106: getstatic net/minecraft/item/Items.field_8324 Lnet/minecraft/item/Item;
      // 109: sipush 17088
      // 10c: ldc2_w 7177256020815610416
      // 10f: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 112: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 115: bipush 2
      // 116: ishl
      // 117: ixor
      // 118: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11b: bipush -1
      // 11c: ixor
      // 11d: iload 3
      // 11e: ior
      // 11f: isub
      // 120: iload 3
      // 121: bipush 1
      // 122: iushr
      // 123: ixor
      // 124: ldc2_w 5550311228444846
      // 127: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: astore 8
      // 12e: aload 0
      // 12f: getfield me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.m$$J2WeFYzRdM9K5RvtytA1ZiIJEyYOgyk3rfJFyXWFsWswfrx1gt3LczusZRRPsURyf5kSSCB5FhjwXNECJQFWohtTlGyZPROHt Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 132: ldc2_w 6413068978909621
      // 135: invokedynamic í (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: checkcast java/lang/Boolean
      // 13d: ldc2_w 6715273709625523
      // 140: invokedynamic í (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ifeq 1e0
      // 148: iload 7
      // 14a: ifne 1e0
      // 14d: goto 154
      // 150: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 153: athrow
      // 154: aload 8
      // 156: ifnull 1e0
      // 159: goto 160
      // 15c: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15f: athrow
      // 160: iload 5
      // 162: ifne 1e0
      // 165: goto 16c
      // 168: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 16b: athrow
      // 16c: aload 0
      // 16d: aload 1
      // 16e: aload 8
      // 170: sipush 23741
      // 173: ldc2_w 850761627863424065
      // 176: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 179: sipush 15143
      // 17c: ldc2_w 3801764400107781098
      // 17f: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 182: iushr
      // 183: sipush 10909
      // 186: ldc2_w 6281384417374890613
      // 189: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 18c: sipush 7928
      // 18f: ldc2_w 8365306970082991622
      // 192: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 195: ishl
      // 196: ior
      // 197: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 19a: iload 3
      // 19b: ixor
      // 19c: sipush 11716
      // 19f: ldc2_w 3135657431542361349
      // 1a2: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 1a5: iand
      // 1a6: bipush 2
      // 1a7: ishl
      // 1a8: isub
      // 1a9: iload 3
      // 1aa: ixor
      // 1ab: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ae: iload 3
      // 1af: ixor
      // 1b0: sipush 24613
      // 1b3: ldc2_w 4014767053786652874
      // 1b6: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 1b9: iand
      // 1ba: bipush 1
      // 1bb: ishl
      // 1bc: isub
      // 1bd: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c0: ixor
      // 1c1: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c4: iload 3
      // 1c5: ixor
      // 1c6: sipush 24613
      // 1c9: ldc2_w 4014767053786652874
      // 1cc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 1cf: iand
      // 1d0: isub
      // 1d1: ldc2_w 5751363065839136
      // 1d4: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: goto 234
      // 1dc: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: aload 1
      // 1e2: aload 2
      // 1e3: iload 7
      // 1e5: sipush 15863
      // 1e8: ldc2_w 108493481912892728
      // 1eb: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 1ee: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1f1: iload 3
      // 1f2: isub
      // 1f3: iadd
      // 1f4: sipush 15926
      // 1f7: ldc2_w 3977068795565244113
      // 1fa: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 1fd: iushr
      // 1fe: sipush 1551
      // 201: ldc2_w 8232992379638728429
      // 204: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 207: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20a: iload 3
      // 20b: isub
      // 20c: iadd
      // 20d: sipush 7399
      // 210: ldc2_w 4665872983840873485
      // 213: invokestatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.b (IJ)I
      // 216: ishl
      // 217: ior
      // 218: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 21b: iload 3
      // 21c: iadd
      // 21d: ixor
      // 21e: iload 3
      // 21f: isub
      // 220: ldc2_w 4085234723710184
      // 223: invokedynamic A (IJ)I bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: getstatic me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22b: ixor
      // 22c: ldc2_w 3392772739455879
      // 22f: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$9xG3Mis1MU7OZtUbUikHl3I3NzpoSHEhTssiKIAn3y3KJf3M49CoiyEMArp5YnPIhGC4SlLN0KUruML9aSBqv4k3XP0oSXRMc.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: return
   }

   public Hand m$$iPAY2r3aKrJLeD27TI8TDYnGAi0X9Y9uzuzEd8V4HE8fBXaIQqMiDq3A6jLBAgwK76X2ThJIe0IHHwk2vCWJO9eEinoP0dGZN(Item var1, int var2) {
      return f<"í">(
         this,
         (Predicate<ItemStack>)var1x -> f<"í">(var1x, var1, 5689032826218028L),
         (
               (
                     (
                                 b(13627, 4906643997203264989L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              + var2
                           >>> b(16063, 4648382635046501957L)
                        | (
                                 b(20627, 3465683875208663152L)
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << 1
                              )
                              + var2
                           << b(7562, 4982418856684739954L)
                  )
                  ^ var2 >>> 4
            )
            - āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         6167624921165225L
      );
   }
}
