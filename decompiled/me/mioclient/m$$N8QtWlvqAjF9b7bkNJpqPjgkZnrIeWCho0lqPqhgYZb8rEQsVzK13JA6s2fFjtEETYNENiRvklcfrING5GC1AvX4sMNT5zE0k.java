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
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..H6P38jSCW2b1sRq5ZsZoLZBFziwJeuiClO729oSf6zAZtp7a0lANLkOXyMxO09fZOLjGdg7h0orZRxWQgR1rt4pRgM0aLLOdX;
import me.mioclient.m..JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX;
import me.mioclient.m..MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0;
import me.mioclient.m..QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ;
import me.mioclient.m..QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS;
import me.mioclient.m..Vl4BAJAIIcPGRphk2mA6TYjdtW0hDkxUlUgPAQoPIYdXAI4WXwsOXVVhd7H0VlJRPkwA1FKgyhWW90JsXR8xv5PM0wY1EKcVJ;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.1;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.InvalidIdentifierException;

public class m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static final MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0 m$$DHbS0oLHrBYEfyBDjEtp6F7Gp4j9BdLNzJ9bRrQsdEgkaEjmSbAMgT7odyWmZ6JO3njqsEIyxNuUNPFnfVjta1qb9WNVLQEOz;
   public static final JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX m$$y3ZWVSlUBhqgDNcsY25mgDf8NO7gY9P5uLXVquta9Vq2RmnokIMRVSBMUY5JwmX7B34KuA0XzmYaC2H5uGIiLBtBoAOe8lVIF;
   public static final QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS m$$xZnMj9Vm3tldNuNmdyxQlh8707fpQAuB0O996j6NyO3NWfTqcFUzftGFI7vkoDVdJhTy4BFeK2MeEY9TUEoUxjsU1Tz1j5VXh;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$J2FaMUUUKMX7LK0QX8RHjOCwi3YnoUBozKkMTQZ7gLkckC8MK4fhEHtAXfEWI1ifINT6L8lqz5M5062a59ojD7tzPdZFaGiF3;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$8PUyEmC94jwK90Krm0AK7ejfdazSnC5dMqcF6yzRMlk2675k01pBV4GDG4JYJqyovoUvo4yd1rzG80p5yN9jNoYZ2gC7WYbhy;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$cOVyWhHSUnxWCMEMSWpFGMUkZywofrekU5s7bpXUJ7F4F2TRtslxJYKkhxSuVogA0G5KhUaCCN8URjiI3O70kPp8Nx4RUq0dM;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2o0WBHia7pRv2Kk9AtwLywhO4I6nNnmSJKEjNqHyoolzgMHDwAvk2G7oskHqqsbsrV31PEpJitDNnThiEillXIa3dG2ECDorP;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$NsRWTKU93R7gRCyuHTCZWBVzHmguDgVNOqwKmrvCPbwvpigbInOQzDlZZBQFzkAL9FmnsqB8IRPUWxmRXylPhZayjZaE3jmrW;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$IrXJmqLv9zMqQywduujigrwpSyxIBHOHydKfhNrpXP3pLBBQI8ROn2LZovqCNbdn4kMWpPO5njHv8zh49AtsB9fXxKyWszUeT;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2QlIFflBZem8zm7V70trtpzoUmeGusVJhEcoS7GGGFhh3dFAlqryV3926dKamllHqibP0dgFwEsPmU9JMPuJl6n0ufT84mpQf;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2CSX1VoVI5AKgtQAtfNSqzyUSzFM8O1Khoyud5Md29rvEdmWgwSEog2f97bYCA2AmwBqJeK0qkRaJs3xOsaTjVlyID9fYZnCd;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fOJUZhwqnFqvJC6nldkJ5Yeak4EFP4qzUb267zvueTYG7Xd7rWPqP0TMu8IUCYh3nKC0qkhOhjS6JaDLNAJxUCzOTkCsP9tlj;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$dEd3BJBi8q2PEklVBFle6TWL8T0ohNGYz0EiCmWkhyypdLBMyCe3ZyxClpzrI0OSwGNenBDNJN3HqIAcnXCvHsgWRUW7juUaX;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$w0vjD2dXoj8grY5cDgXDVtcIoWhK1BWNUfBH7AJHP0vdxp6NEAgOidr9RTiEen1GNhzjhBGeepSfMVgW1Y3Cvd9JyZCRih7wk;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$ZN6z26pJAifsWbvhr0sfMu3SnsRfYxvdplWugG5vGtTGsIOtMMfUhjeSYKInVz14o8CIFTdnyE5AStYtreNvMtoYomb6crayz;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$OEXs3DdWDmrde0Vd6TGYCxERYY9yzYpXBYDWKwp5W5934kRgT53QDMJYOYWmeCy34mykuho6RUew5lb0rREwwAxdzVBHN009O;
   public boolean m$$G4OaaZJxxbhkLqmWKAFDnAaVu8eHQiA4eMPQqSjZZFwCvex5eQuYGu1dfjWJaRBU1dYT0OyHEYYywS771cKTr6bN1NhD4zhVO;
   public int m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm;
   public final H6P38jSCW2b1sRq5ZsZoLZBFziwJeuiClO729oSf6zAZtp7a0lANLkOXyMxO09fZOLjGdg7h0orZRxWQgR1rt4pRgM0aLLOdX m$$bVZ9Bj8nSeumWomdaOhP2Y8JJw2x2jN7TGkAuYwVJk0MdXS7yz6hbOlpuAPiExBksvGNwCnBMZv69M8RvMd9wd0u47YEmC8IE;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[106];
   public static final String[] n = new String[106];

   public m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k() {
      super(
         c(-3419, -19110),
         c(-3417, 13692),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$I4tGAkMgP4uziHR1AQaFxemvamllvew3nCIgtVCCNjmCdDiGKbF5EaUcEYPWOKswpA7wtKsIwA006FnIr7irVrRsmDr8PuAsI,
         new String[0]
      );
      f<"Ê">(this, 4159798305055474L);
      this.m$$w0vjD2dXoj8grY5cDgXDVtcIoWhK1BWNUfBH7AJHP0vdxp6NEAgOidr9RTiEen1GNhzjhBGeepSfMVgW1Y3Cvd9JyZCRih7wk = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$ZN6z26pJAifsWbvhr0sfMu3SnsRfYxvdplWugG5vGtTGsIOtMMfUhjeSYKInVz14o8CIFTdnyE5AStYtreNvMtoYomb6crayz = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$OEXs3DdWDmrde0Vd6TGYCxERYY9yzYpXBYDWKwp5W5934kRgT53QDMJYOYWmeCy34mykuho6RUew5lb0rREwwAxdzVBHN009O = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$bVZ9Bj8nSeumWomdaOhP2Y8JJw2x2jN7TGkAuYwVJk0MdXS7yz6hbOlpuAPiExBksvGNwCnBMZv69M8RvMd9wd0u47YEmC8IE = new 1(this);
      f<"X">(
         this.m$$2o0WBHia7pRv2Kk9AtwLywhO4I6nNnmSJKEjNqHyoolzgMHDwAvk2G7oskHqqsbsrV31PEpJitDNnThiEillXIa3dG2ECDorP,
         c(-3420, 8433),
         (
               (
                        b(3988, 3960857769986569600L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     >>> 3
                  | (
                        b(7425, 8857598311455237972L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     << b(14309, 7091287925204946317L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1,
         6120324190371730L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"nBkYdWMnyUujtnQ356DZ",1054060001>())
         .length();
      char var17 = '\b';
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 16;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 16;
               var10006 = var22;
            } else {
               var42 = 16;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 16;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 107;
                  case 1 -> 111;
                  case 2 -> 37;
                  case 3 -> 53;
                  case 4 -> 35;
                  case 5 -> 125;
                  default -> 48;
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
            long var8 = 3740534155136179619L;
            long[] var14 = new long[90];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"6UiHrH4K4It908czkSCL",219793281>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"YqdQficWX2cxtY1f2GpK",1719838483>()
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
                           h = new Integer[90];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              1307, 1583656589058588428L
                           );
                           long var0 = 6190993716910889841L;
                           long[] var6 = new long[6];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"T6GjTcvh77b2HeiQzHMh",221250915>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"xLuNAYxeJyk5TtaPT86j",1341223170>()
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
                                          j = new Long[6];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"Ê">(
                                             c(10021, 160673548032297379L), 6834011555650248L
                                          );
                                          m$$DHbS0oLHrBYEfyBDjEtp6F7Gp4j9BdLNzJ9bRrQsdEgkaEjmSbAMgT7odyWmZ6JO3njqsEIyxNuUNPFnfVjta1qb9WNVLQEOz = (MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0.class
                                             );
                                          m$$y3ZWVSlUBhqgDNcsY25mgDf8NO7gY9P5uLXVquta9Vq2RmnokIMRVSBMUY5JwmX7B34KuA0XzmYaC2H5uGIiLBtBoAOe8lVIF = (JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX.class
                                             );
                                          m$$xZnMj9Vm3tldNuNmdyxQlh8707fpQAuB0O996j6NyO3NWfTqcFUzftGFI7vkoDVdJhTy4BFeK2MeEY9TUEoUxjsU1Tz1j5VXh = (QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"Ydjd6d2Re1GalWelXcgd",2106665548>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"7xTYzKe9HZHmHx3hrzVx",844932972>()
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

                        var13 = (var12 = (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"9ILuAeIKKmlhRmP5eTDu",326985779>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I<"69DR7UJLJE73xiOB0nMe",857551031>()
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14931;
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
               var21 = v(1074160246066410L);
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
               var21 = v(1074160246066410L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 28295) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -3419) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 224;
            case 1 -> 223;
            case 2 -> 172;
            case 3 -> 64;
            case 4 -> 206;
            case 5 -> 18;
            case 6 -> 238;
            case 7 -> 122;
            case 8 -> 169;
            case 9 -> 60;
            case 10 -> 84;
            case 11 -> 208;
            case 12 -> 179;
            case 13 -> 111;
            case 14 -> 192;
            case 15 -> 216;
            case 16 -> 164;
            case 17 -> 189;
            case 18 -> 46;
            case 19 -> 222;
            case 20 -> 119;
            case 21 -> 77;
            case 22 -> 239;
            case 23 -> 235;
            case 24 -> 217;
            case 25 -> 45;
            case 26 -> 89;
            case 27 -> 3;
            case 28 -> 125;
            case 29 -> 219;
            case 30 -> 120;
            case 31 -> 44;
            case 32 -> 248;
            case 33 -> 7;
            case 34 -> 188;
            case 35 -> 218;
            case 36 -> 76;
            case 37 -> 101;
            case 38 -> 167;
            case 39 -> 98;
            case 40 -> 130;
            case 41 -> 61;
            case 42 -> 187;
            case 43 -> 203;
            case 44 -> 190;
            case 45 -> 148;
            case 46 -> 143;
            case 47 -> 35;
            case 48 -> 74;
            case 49 -> 221;
            case 50 -> 150;
            case 51 -> 200;
            case 52 -> 24;
            case 53 -> 191;
            case 54 -> 21;
            case 55 -> 82;
            case 56 -> 182;
            case 57 -> 152;
            case 58 -> 13;
            case 59 -> 146;
            case 60 -> 197;
            case 61 -> 151;
            case 62 -> 131;
            case 63 -> 242;
            case 64 -> 123;
            case 65 -> 54;
            case 66 -> 142;
            case 67 -> 23;
            case 68 -> 16;
            case 69 -> 12;
            case 70 -> 32;
            case 71 -> 138;
            case 72 -> 31;
            case 73 -> 62;
            case 74 -> 243;
            case 75 -> 5;
            case 76 -> 253;
            case 77 -> 226;
            case 78 -> 165;
            case 79 -> 79;
            case 80 -> 230;
            case 81 -> 109;
            case 82 -> 154;
            case 83 -> 184;
            case 84 -> 124;
            case 85 -> 171;
            case 86 -> 251;
            case 87 -> 4;
            case 88 -> 102;
            case 89 -> 40;
            case 90 -> 195;
            case 91 -> 92;
            case 92 -> 57;
            case 93 -> 161;
            case 94 -> 228;
            case 95 -> 247;
            case 96 -> 42;
            case 97 -> 240;
            case 98 -> 215;
            case 99 -> 213;
            case 100 -> 30;
            case 101 -> 147;
            case 102 -> 174;
            case 103 -> 168;
            case 104 -> 22;
            case 105 -> 70;
            case 106 -> 231;
            case 107 -> 114;
            case 108 -> 194;
            case 109 -> 136;
            case 110 -> 8;
            case 111 -> 241;
            case 112 -> 85;
            case 113 -> 37;
            case 114 -> 67;
            case 115 -> 28;
            case 116 -> 255;
            case 117 -> 234;
            case 118 -> 149;
            case 119 -> 93;
            case 120 -> 210;
            case 121 -> 250;
            case 122 -> 155;
            case 123 -> 249;
            case 124 -> 214;
            case 125 -> 107;
            case 126 -> 227;
            case 127 -> 87;
            case 128 -> 51;
            case 129 -> 88;
            case 130 -> 193;
            case 131 -> 129;
            case 132 -> 207;
            case 133 -> 34;
            case 134 -> 202;
            case 135 -> 160;
            case 136 -> 47;
            case 137 -> 25;
            case 138 -> 177;
            case 139 -> 52;
            case 140 -> 73;
            case 141 -> 199;
            case 142 -> 17;
            case 143 -> 156;
            case 144 -> 9;
            case 145 -> 90;
            case 146 -> 15;
            case 147 -> 14;
            case 148 -> 135;
            case 149 -> 43;
            case 150 -> 112;
            case 151 -> 141;
            case 152 -> 220;
            case 153 -> 63;
            case 154 -> 36;
            case 155 -> 211;
            case 156 -> 181;
            case 157 -> 198;
            case 158 -> 104;
            case 159 -> 66;
            case 160 -> 0;
            case 161 -> 176;
            case 162 -> 209;
            case 163 -> 53;
            case 164 -> 254;
            case 165 -> 185;
            case 166 -> 170;
            case 167 -> 157;
            case 168 -> 118;
            case 169 -> 126;
            case 170 -> 55;
            case 171 -> 71;
            case 172 -> 163;
            case 173 -> 105;
            case 174 -> 175;
            case 175 -> 103;
            case 176 -> 26;
            case 177 -> 58;
            case 178 -> 72;
            case 179 -> 68;
            case 180 -> 153;
            case 181 -> 137;
            case 182 -> 49;
            case 183 -> 1;
            case 184 -> 246;
            case 185 -> 139;
            case 186 -> 144;
            case 187 -> 20;
            case 188 -> 69;
            case 189 -> 81;
            case 190 -> 94;
            case 191 -> 41;
            case 192 -> 29;
            case 193 -> 229;
            case 194 -> 236;
            case 195 -> 132;
            case 196 -> 65;
            case 197 -> 159;
            case 198 -> 91;
            case 199 -> 205;
            case 200 -> 196;
            case 201 -> 134;
            case 202 -> 252;
            case 203 -> 158;
            case 204 -> 100;
            case 205 -> 116;
            case 206 -> 59;
            case 207 -> 115;
            case 208 -> 39;
            case 209 -> 86;
            case 210 -> 80;
            case 211 -> 108;
            case 212 -> 204;
            case 213 -> 245;
            case 214 -> 56;
            case 215 -> 121;
            case 216 -> 106;
            case 217 -> 166;
            case 218 -> 178;
            case 219 -> 83;
            case 220 -> 140;
            case 221 -> 201;
            case 222 -> 27;
            case 223 -> 10;
            case 224 -> 244;
            case 225 -> 110;
            case 226 -> 117;
            case 227 -> 38;
            case 228 -> 48;
            case 229 -> 128;
            case 230 -> 97;
            case 231 -> 232;
            case 232 -> 186;
            case 233 -> 95;
            case 234 -> 233;
            case 235 -> 180;
            case 236 -> 173;
            case 237 -> 78;
            case 238 -> 225;
            case 239 -> 6;
            case 240 -> 212;
            case 241 -> 50;
            case 242 -> 145;
            case 243 -> 113;
            case 244 -> 75;
            case 245 -> 183;
            case 246 -> 133;
            case 247 -> 162;
            case 248 -> 99;
            case 249 -> 2;
            case 250 -> 11;
            case 251 -> 96;
            case 252 -> 237;
            case 253 -> 19;
            case 254 -> 127;
            default -> 33;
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
            "me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'f' && var6 != 'N' && var6 != 'k' && var6 != 253) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'X') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 202) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'f') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'N') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'k') {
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

   public static void f() {
      m[0] = "o\t~i\u001d8o\ti5\u00117uBi+\u0011\"r3=sF";
      m[1] = "\fEb_aa\fEu\u0003mn\u0016\u000eu\u001dm{\u0011\u007f'F51";
      m[2] = "\u0017\u0015K\u001eZ-\u0019\u001c\f\u0016]6T\u001dAW~$($*\u001bq:\u0000\u0012\fBp\u00053\u0015\u000f\u0004x1J\u0012\u0015\u0017u2\u0010I!1}-\u0015\n\u001c\u001c\\q3@V2E'=!\u000fF{v\u0002%=6f{\u001b4\u0000Fz\r\u0000C\r0q\nJ\n\n;_s=4!*q\u000b<?W\"D17\u0018\u0014 q\u0005L\u0000S2r";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "i7q9%Vi7fe)Ys|f{)Lt\r4 q\r";
      m[6] = "\u001b*Wa^G\u0015#\u0010iY\\X\"](y\u0010';.`AY7%?5U\u001f\u0014$7FGY&%\u001egmF\u0004\u0006\u001c[t@\u0019\u007f\u0015}gY\u001e( VU\u0010\u0004\n(\u007faR=~JFv\u001e\u0005}\u001fJ]\\3\n-Uym8&+z\\D\u0015)\u000bEyoC\b:=v^.{\nAy|C5<<\\";
      m[7] = "jd\"=;ojd5a7`p/5\u007f7uw^g%`7";
      m[8] = "\u001b\u0003`L'f\u001b\u0003w\u0010+i\u0001Hw\u000e+|\u00069&Q}>";
      m[9] = "\\\u0002fQ\u0015^B\n|\u001eH_D\u0006q]\u0015xB\u0011uQV";
      m[10] = ":#fu6\u0002$+|:~\u0002>!d}w\u0019~\u0012bq|\u001e3#dq";
      m[11] = "s\u0017\t\bJ\u0003m\u001f\u0013G\u0017\u0002k\u0013\u001e\u0004J?w\u0002,\u001d\u0016\u0013x\u001b";
      m[12] = "&\u0014_LI\u0013-\u001bN\u00034\u000b>\u001cGJ";
      m[13] = "s}M\u000f\u001b_muW@S_w\u007fO\u0007ZD7HT'[^_iU\rACvr";
      m[14] = "\u0006Poj\"V\bY(b%MEXe#&^\u0001\u0002-H\fS\t[\u0011l,|&T#F.U#A\u0010O#U%f\nj\u007fK)\u0002$w\u001bV\f_\u0007a&Q\bq\u0012v~}\u0004]wQ\u0018\u0000Sq/TsS\u001ca40-\bR\u0004\u0005h\u0002\r\u001e\u00033c#J\u0018M0\u007f\u001f_\u001ew\u000fv\u0013@\"V(A~";
      m[15] = "\u000f<P>N]\u00043Aq/S\u000f8E+";
      m[16] = "\u0002zw+KN\tufd'M\u0007wd+\u000b";
      m[17] = "+{k.\u0004O tzacM5\u007fz*X";
      m[18] = "[,]{\\\u0002U%\u001as[\u0019\u0018$W2\u0007!G*0/M\t[\u00000x\f4Z\u0005&TV:\u0007y)Z]\u0006{.\u001csP\u000bE#$}{&c}\u0007^C\u001dZ*\u0017]\u00048`(Kdm^~&\nF['c\u0003&D_>\u000e\u0011\u0019zW*\u007f#\u0006Gc+w+\u0006Bo\u0005[\u00111EYZl}\u0017#Z";
      m[19] = void.class;
      n[19] = "java/lang/Void";
      m[20] = "LtyJO\u007fLtn\u0016CpV?n\bCeQN4W\u0011'";
      m[21] = "<[H(Lv2R\u000f Km\u007fSBaMS4T/\f\\*aU_!SP \\\u00120w! F\u0015\u0015}T\u001c\u0006W?wpdn'su[\u001f\u000f0\f\u0017m\t\t_p\u001dv\u0000T\u0002\u0012n\u007f\u001ad\u0014=MZ\u001dz\u0007\u0014\u001ds\u001e\u00076'qj\u0015f>\u0007\u0010^\"t\u00011iucY-'gZ?X\u0011\tc";
      m[22] = "j.g_QJd' WVQ)&m\u0016ql]/'bok3\u0004\u001c{BmR\b\u001a\u0005ksK\u0018.DHRe$\nKB\u00141z(\u0000qfU<\u000b{\bs0\u001f\u0000tTP4\t\b~HW]s\u001f^BpOz9vVSh\u0004=SRO0\u0013\u000ec_sH\u0018,{TpT$\u001dtN\u001dJ\r\u0018CL";
      m[23] = "<\b\u001c<\r9<\b\u000b`\u00016&C\u000b~\u0001#!2[\"T";
      m[24] = "M\u0006`~c!M\u0006w\"o.WMw<o;P<%g=}";
      m[25] = "F\u0013]\u001d\u000e\u0018H\u001a\u001a\u0015\t\u0003\u0005\u001bWT?\rY.1\u0001,&Z8A:\tGl85\u0013\t\u001ec\u0017\u001cH\u0017GX\u0014!\u001c\u0004 X#B\u0000S6}&92*=\\'\u0014\u0000\u0000>y?=\u001f\f\u0005\\$\u001d574Y5A\u0004\u0011\u001bb!\u001d#4=\u001c;:I7B\u001e$K\u00020\u0005c<\u0011\u0019P\u001eA\u0018\u0002#\u001d";
      m[26] = long.class;
      n[26] = "java/lang/Long";
      m[27] = "Y\u0013$\u0014\fCY\u00133H\u0000LCX3V\u0000YD)f\tW";
      m[28] = "c>P\u000eDAc>GRHNyuGLH[~\u0004\u0015\u0016\u001c\u001f";
      m[29] = "K#;F+7K#,\u001a'8Qh,\u0004'-V\u0019~Zpf";
      m[30] = "L\bV\u000fU\u0015L\bASY\u001aVCAMY\u000fQ2\u0013\u0013\u000eE";
      m[31] = "9\u0007KT\u0005!9\u0007\\\b\t.#L\\\u0016\t;$=\u000eMX{";
      m[32] = "\u0005\u0000X\u001d\u0019>\u000b\t\u001f\u0015\u001e%F\bRT8g8VN\u001a#\u0012?W\u0014A\u0003\u0003\u0019P,\u0003*>$?46\n8\u001f/\u0013\u0005\u0019\u0012\u0004*ABI>;\u0003@\n1\u000b\u001c\u0015A\u0011@=)+:\u001b?\t\u0011(\u000e?@h\u000e?9<\u001a\u0016\f\u0002A\u0018@>\u001a?$\b'\u0000\u000f7G\u0002\u0004e\u00187\u0011=@0$)9\u0014(";
      m[33] = " w\u00014AF.~F<F]c\u007f\u000b}Lj\u0017FI\u0014z\u007f+wv\tpZ\u001cww\nOyu A?L\u001d$y\u001d<qA\u001a_A-[f;S\u007f\u0017RH\u0006Kx\u001eAxtA^4N\\yK\u0017*\u001fp\u0006hl!QZ\u000bKJ\u000bdj\u0001]\u001f>y\u001f\u0015e[\u0013_\u001f\u007ft{\r|D9&@?y";
      m[34] = float.class;
      n[34] = "java/lang/Float";
      m[35] = "Yi\u0013\rSgRf\u0002B;g\\i\u0011";
      m[36] = "\u0005D^a\u0005\u0001\u000bM\u0019i\u0002\u001aFLT(6\u0001\u001dH%J\u0007\u0016YY\bj\u001c,+W%[$Z'E(n_\u001f\u0012\u0010Fc\u000b\n<l4h\u0001]\\K\"h !\u0000S\u0012X?\u00162{\u0004i\r*8TAD\u0014X^{%y\u0016\u000b,P;N+\u0014\nu t%\\&`\u0013~\u0001\u0014^h=J=\u00199U\u0011K!";
      m[37] = "5\u0010(ly];\u0019od~Fv\u0018\"%CK\u0016\u0007?B(V\u000f\u0004Lf&d<\u0017NM'Y\u0001\u0013PlFE?\u0019U@hx\f\u0016u8|q,:K4&X\u0014G>1W\u007f\f\fOd%{1L7b@{ %7Ufa\u000b1NfuP 0Eu{B)\u0014A0\"~j<\\4|[\u0013%O[v";
      m[38] = "{K.\u0019\\~{K9EPqa\u00009[Pdfqh\u0004\b";
      m[39] = "3wN\u0012MC=~\t\u001aJXp\u007fD[E}\u000b`\u000e7C}jBU\u0012qB6z9\u0018S^\u001b`%%mZ\u0016+$3M{n@\u0012*M\u001f(YV\u0005BzmX0MfIjAP%lj1ES:O`\u000b[\u0004\u0018em\fg\u0010IsD7\\\u0011\fvc? \u0002\u000bIx;*\u0018\u000e\u0010]6&\u00117I";
      m[40] = "M/]L7VC&\u001aD0M\u000e'W\u00053ui>%HjuC\u0010$gkty\u0004GKhXe=0\u0011\u0019\u000eh\u0001\u0004u\u000bOB \u0011\u0018\u0016uA+GY(St\u0007JW\tnv,0\u0017\u0010JE\u0002\u0003@\u0017\\e\u000e?wnM\u0019\u001d)r.\u0001y\b\"S\u0013\n\u00188=n\u001foT<;elpb?\u001ae\u0006";
      m[41] = "\u001e)\u00110b\u0002\u0010 V8e\u0019]!\u001byZ;#|X.`_G<G8D\u000e):Q1q8\u001f\b\f\u0011X*1$s8?+C\u0003g*G\u0019<&E.S\u0014*|\u0007;c\n\u001b\b\fl:X\u0005-\f\u001ac.\u001a\u001ew2eUC8W,Y\u0015C#H*;\"\u0002{K\u0005j.\n*}3m)!\u0014\u000f\u001bZ";
      m[42] = "\u00125e\nza\u00125rVvn\b~rHv{\u000f\u000f\"\u001d!=";
      m[43] = "lm,M,KbdkE+P/e&\u0004\u0014CR<{T\u0007\u001089OF\u0016m@BPU}\u0010mQnA\u0002VfR@b+~1`4p\u0015`MJ5A\u0010j9yia$`Nfh\u0014\u000fsGLWM-\u0010e1fK,@T?Si\u000fGQXt\u00155wcQmw\u0002]sIVf Jj8EN\u0016";
      m[44] = "C\f@\u0002 \fM\u0005\u0007\n'\u0017\u0000\u0004JK\u001f\u000f\u001a+/%\b*g\n>(\u001b\u0013F\u0002\\\u0002\bUz0\u0004\u000b=4\u001e\u0001*\u000416B<\t?\b2A9'6-;o Z8\u0011\u0014]&69\u001f\u000bJ^&_\u001f\u000fd;>\u0004>\"\u001f/%\b0\u000by>W_\u0003\u0010v;V\u0017?V~$^\u0018\u0010Rk\"\r9\u0003";
      m[45] = "9\fvcDF7\u00051kC]z\u0004|*\u007f\\#\u0004\u000fF{{\u001d\u001d.v@d5-\u00156DN\u0006_+Jo\u001b\u001e/)Fcj;0mw\u001cg&:1^~z\f*\u0016H\\\u0018.&*7\u001bq\u0018\u001b\"y\u001eL\u0019&5J\u001d\u001a%\u0001\u0010g\u0014\u0019.31e}E ?\u0019hLk\u0011\u0013\b|GZ\u001a\u0007\u00136\u001f";
      m[46] = "Xpui3@_sw\nkQDq)fY\u0002\u0001(s\n5\u0002C|/7k\u0005\u0005rN";
      m[47] = "\n|7T$UE/0\u0000_VZ=.W3d\n}u\u0000_\tP0%\u000e%A\\\u007f(0f\u0002\u000bpw\n!^W8N";
      m[48] = "r\b^!a>5T\u0002iXa&E\u0002w4Sv\u0006R*f\u0004&\u0001[m:\u007f9\u0001\u000e!X?uB\u000fqear\u0004\u0001\u0010";
      m[49] = ">!SV*\u001d;8[CGBwtVi\nh0\"G\u0016$g\u0017\bl@6\u001d1aVP$z gRl=C*(^L.k<`Sb'X)\u0019zL%b\t\u0017\u0005r*\u001b\u0018\u0002\u000e^\u000e\\\u00008[I.|d\u001f\u0005R)\u001f\u0007eEo=\u001c\u0003\u0002JK\u001al+%w\u0010\u001cg\u0007\u0001gb!n\u0002'w/|\u0019 5T\u0012\"\u001ef;5";
      m[50] = "\u0002L#O\u00143\u0007U+ZylK\u0019$uGn\u0005P>T5O*[(V\u001cC%V\u001f\u0006\u0014g7X}UC8\u0006g\u0006\u0007<0'H\nq\u0016I\u0019R\u000bU\u001dTW\u000e\u001b]\u00186\"s.I&6?\u000e*J\u001aJ\\h,\nDg\u0005Z\tdAx${|}GQ!\f\u0001Q\u00051!|\u001dY\u0013E\u0005\u000f'6\u0015d\u001dX\"N\u000bm]\fE";
      m[51] = ":{X1O\u0002xo\u0001,(\u0013ez\u001a9R};.Y2S\r\u007fp\b:(Ca \u00033W\u0001uy\u001eT";
      m[52] = "Oy!/]'\u001c.\u007f`a#\u000eeqy\u0004XLz\"u\u0006'\u000en{ha";
      m[53] = "wn>3R$d2<d=,5\u007f^g\u0002\u0013cid1_\u0013r6^\u0016\u0003\u0010y\u000bq\u000fF-I\u0015D\u0011@'f/F>r\u000bVc_\rV)X\u001dQ6b9}hc\u001a]\u000e#\u0002Q%F\u0000b\u0015J\u0001| C\u0018j9B\u0018F.b\u0019l&F?=\"p4&mE3@\t~\u0011O v-#\u0013`_\u0007.h8=%O\"'5\u0003eZ8rmy-Vw\u007fS98L\"')q4\u0003/\u0019?n%P.a!ge\u0004I";
      m[54] = "7\u001b\r#!Pq\u001fJ;_I'\t\f\u0002b\\M\u001cN\u0001-Td[\u000f-\u0016bwwJg=\\oi\b$2jnCJ2\u0006bLgk\u0015-}7dOe\u0004\\Gbj\u001e?ipj\u000e\u0019\u001cEEAL\u0010\u001bBZNt4\u000fj4\u0018If\u0001\u0011OKf\u0012\u0001NhDU\u0005\u0013NuYs\u0018<\u0014yhp_eKzN\n%-G5C4e8]`\u001bN-4\u0012m%";
      m[55] = "\"I\u0011*&\u00128Y\u001d7]\u000fh\u0007%<7[\bg#/m\u0005\n{6n\u0018Wus\u0006\u001b&\u001a'T+>\"(&s\u0014l\u0018\r\u001c\u0012\u0017\u0013f'9Z\u0001\u0013\u000fV!\u0013<<#Z~b\u001199;|R*2d*\u0006T\u000b\u0017\"((I\u0006\u000b<\u001b{Z\u000f;\u001a\u0004#O\\\u0005c#|o\u0000\u0018\u001d\u0001\u0015TQWg\r5@R-/\u0001zMl1!\u0001(G\nl6[>+";
      m[56] = ",<S@,Dj8\u0014XR]<.\rN<gti\u0000\rk{*rV]\u0013JB~'x\u001cg.i\nl7}rI\u0000w3\\^d\r[/GKBWuj\u0004KA+\u0001\u001eV@<!\u0002\u0014|)`Tn8a(L0\u0007<X\u007f}\tP7yrKVY5Ik\u007f\u001b{=\u0001Rh)B\u001bXr\\5<h_aiTF S.djP?B}e\u0012N6\u0002)\u0002";
      m[57] = "d|r_2\\m\u007fv\u0005QHq)7\noV4yU\b\u000fH3d]\u001c8K9=U\f#F\u0018Ne[<W=WU.\u0001\u0016!Ft\u0004;\u0013\rH6/mt\u001e@d]ai ]v\u0013\tA=nq: H\u001b94R0G=KP\u001e\u001dN\u0016F3\u000e#C%Gu=\u0010N\u0012Af,\u000eP:Yvch\u001ca46Y/@=|\u000fY6\\6;u\u0011:\u0013;\u00054]*@<8jZlN]";
      m[58] = "h\t.ct+.\ri{\n2x\u001b~\u007fu\u0014*\tN.:\u001a\u0014g~o;\u000e\u0012HWZC:-LsQH\u0019\u0011SsAp\u0014\u0011WmsE0ooUSx\u0011(N'y2\n\ryWr554IM.D\u001b.\u0006J!@\u001b\u0006\tV&H\u00052P|fpf*j.BM\u001e*IP|6\u0018h\u0006)\u001f00%\\)ex<jQ\u0017$4,9V*z3j77";
      m[59] = "-I EYU*\u0017t\u00042?'NuxH#-/u\u000bC\u000e&/nu^\u0005\u001b\u0018G\u0007\u000e+>\u000fmU|09>MTn+0/`Bu_\n\u0013c\u000bLU*\u0018q\\V1+\u0005gA|\t\u00183zZ\rQl)DsJ\u0005\u0007\rtk\u0003\"\u0013)@HsS*\bexM2*7Bq\f\u001d\u000bL{:[\f-\u001crYS\u0001)\b\u001fV_\u0015:\u0012gHVUnu";
      m[60] = "\u00167QP*#\u001fl\u0010\u0003L&B|[O=,#\u0000\u0012h=\f\u0012kwV5\u001cU`OR)<^\fbM%:W\u001aDS\u000b2*\u0019\u0012Pr\u0013':Wb\r$\u0003\u001b\u0012tv\u0013^/t\u0002(/\u0000\u0001R\n.}\f/F\b\u0010!\u00149\u0012v\u001c.Q/t`\b\u000e#9[K7}\b\u001b\u0011b|\u001c_\u001e\u001925'\u0011/TQ)%S6)\tr8\u00031\u0014Wu~\rP";
      m[61] = "\u0013>l\u00117v\u0006j{\u0007Fv\u0010<c\u0006\u0018q\u0010&gz d\u001f7f\u001c}sE!\n";
      m[62] = "W:\u001c\u0006!\u001bS6G\u000eED\u0000xeo9\u001b\u0013e\u0013T{_k\u0006yR\u0000xi\u000f|h?C\u001d;zN9\u0019m5a\u000b\u001eOR\u0013NX\"fC>d\u00074\u001bN+^\f\u0005mg7_R&JG\u001aXf&sf\u0011\u001f\u000f:~a$f\u0007\u001ej~>o}\u0019|m\u0011\u001au~eq\u001d\u007fp)yn\u001d\u001969M@%\u001d_,FUh#";
      m[63] = "\u0006d4}\u0015$@`sek=\u0016vB_Reg\u0006r:\b\u001c`j7f$#Ejle\u0012\u001aF#P9\u0016;A$Nq\t)\u0000\u001dAH\u0001e~6tl7)\u0005\boqV\u0017[0qg%\tA$2G$\u0002`\u0019SO\u0014>u1KO'iF\u0014H\u007f\u00001\u007f&Q?\"\u0014kfvC+\u001aB\"j\u0001Q?K13{\u00193\u0004<\r=ReU:njTeJZ";
      m[64] = "\u0011BgZ4\u000f\u0015YkX\f\nC\u0014p\u0000W##C|\u0003`^\u0001@t&6$5WY'c\u0005#C*&@2$XT>|S\u0012\u0004#\u000bM\u001f2ac\rL!%\u0007cXQS^jC\u001eL\u0000\u0013Vk==U\u0016Yj5M0=Dh\u0002~S6{F cP7H%!G#4]a\fm?1F\\g7Q\u0014U{ZiVR[\u001a";
      m[65] = "x0T{\u0001sklV,n{:!Q|$SNN-NPw|6\u0004,1sKc0m\u0013WsI0qUbP\\\nX\u0015wsL6L(yvFY)\u0011dUp9}\u001fzgc\u0018GR$Xn4I\u0014fPCVH\u001fdj0;h,e_2TzV\"Mc\u0004f\u000bDw0\u0019}\u0013.yg(\u0017TygfWm\u001cu(ki-\to}3\u0013e\u0005 p\r\u0005z\u0014squ\u001bsT'\u0016";
      m[66] = "#'S+u^ltT\u007f\u000e]sfJ(bo %\u0017t48$}[$0Blq\u0014)\u000e";
      m[67] = "M]1nhGB\u001b4,\u0007XK\u001c>.|Ol\u0013/9|\"\u001c\u0005\"?9XT\tm2\u0007\u0018A\u00138j}PM\\5T";
      m[68] = "\u001b\u0011- Bp\u001a\u0018e)|h\u0018-8v\u0013m\u000e\u001d_\"Br\u000e\u0010b|E4\u0000q";
      m[69] = "@\u000fTrG6\u0013X\n={2\u001c\u001b\u0004MA.\f\u0002W7\t\"C\u000fi";
      m[70] = "|\u0012F\u0011mM8EV\u0019V\u0019-S\u0007\u0014$\u001ed\u0005\tJk.A\u001f\r\rn\u0010\\\u0000\u000b\u001b5\u0019G#ONh\"HA_=\u0016#B@G!\u0018\u0006k5J\f.=e<\u0007:1\u0003P<U\b:'<-]\u0010*\u0016H\u0006}>\u0015\u001dO\u000ed\"\u0007 h\u0002rN+\u0000D\u000eo\u000f\u0016\u001dY\u0019\u0007 .;H>ipl\u001bp\u0014\b\n$\u0017?\u00196Kh\u0007l\u001e\u000b\u0015oAb\u007f";
      m[71] = "XI\u0003IG)K\u0015\u0001\u001e(!\u001aX`oW'Y\u001fZ\u001dR\u000bV\u0013\u0002hs{S+F_S\u001a\f3LaP$YEOaq\u0002l%[}Z/m\u0014|XB!L\u001fXUczx\u0010ti\u0013\u0003v$g~Jx\b,l^R\rR\u0005\u0000cu>r8\u0003`s\u0001o\u001dDIk\u0001l8\u0002Tj\bp8L%\u0012#G\u001f\u0000_Z/\b\u0012>\u001fO5]JDWCzPt\u0004BY/\b\u000eLN\u0016\"6";
      m[72] = "83FP|\u0016+=YKA\u001az~RF0\u0010\u001b\u0002\u001ba00*i~_8 mbF[$\u0000f\u000ekD(\u0006o\u0018MZ\u0006\u000e\u0012\u001b\u001bY\u007f/\u001f8^k\u0000\u0018;\u0019\u001b}{/f-}\u000b%\u00138\u0003[\u0003#A4-O\u0001\u001d\u001d,;\u001b\u007f\u0011\u0012i-}i\u00052\u001b;RB:A0\u0019\u0018kq g\u001c\u0010;.Ojl\u001b\u0007;\u000f6- \u0000\u007f\u0004;3\u001d^xB5R";
      m[73] = "\u0019?NHzR_;\tP\u0004K\t-\u0014e~\u0013Fy-d9TYqKFD\u0015h|OQ{l\\j(yVK\u001de:oFlG;3P9Ngb,\u0004\\LOb\u001cFACTy\u000bPvm\u001f]5]@iD\\KEnQ\u001ek(nOIdc>\nxo\u001dm\u0016wD\u0011H?9R^\u0013Z[>48\u0017\u0018n\u0017Wo\u0011\u0018qw\u000ec_N?\rFo\u0010C\u0001\u001bY~CBy\u0005P>\u0017%";
      m[74] = ",w'V*6k+{\u001e\u0013ix:{\u0000\u007f[*w#V\u00130,{t\u0007pg*{kg";
      m[75] = "8I7{/\u0003?J5\u0018w\u0012$HktEA`\u0017=\u0018+Nd\u00195\"l\u00128Q\f";
      m[76] = "T!\u0006r\u0006e\u0013}Z:?:\u0000lZ$S\bR!\u0004{?dSkW\"\u0002:T-YC";
      m[77] = "g\\U[]P%H\fF:J0A7Y{I%9Z\u000eYCh\u0007\u0019_YFY\tTZ_W8@PLT/";
      m[78] = "P\u000b*Kz&IBuLC8XLqF/\n\u000e\f+\u001c~]\f\u0001-\u0010zgK]qXC";
      m[79] = "Y\u000f\u0014U\u001eFVI\u0011\u0017qBTL(\u0006\u0015^_0L\b\u0000H\fJ\u0004\u0004OE2";
      m[80] = ")\u0015\u0017\nP\u0017o\u0011P\u0012.\u000e9\u0007iHv\tOiH\u001f\\%kb\u00107RW,\u0014sMM\u0004vRIJ\u0017*thb3jVzJ@O\u001e')Mb\rh9OuL1\\\tifd9k\nyO\u0010NT+XmD)H\u0012$lG\u0004@9wUKLpS.a\u0017\u0010j;K\u001ajHn(rf\u0010v\u0014\fd@\u0010\f\\\u0000+M.M\u0010\u0010xJ\u0013\u0013\u0017Vv+";
      m[81] = "gDaB\u0001EwA6\u0002;Aj\\7E;\u0001`V1\u0007AIl\u0019<9WV}J=AI_=\u001eZ";
      m[82] = "YX\u001fVC_I[CN{P\u001e\u0013DH\u0019\nVxnE\u0011Sj\\Nj>\\XvLC;Ik\u007fAC=nqZ\u001d]1\n_Gy@\u0014W|QDG\u0010yiF\u001ck\u001cU\faz\u0016KyTd\u0011E\u0004iO\u0000O\u001eJ\f~X`\u001b\u0006\u000bHSA\\\u0000EKO}I\u0006\u007ftFqV:^Sq\u001c'@\u000bIR@\u001a\u001e\f\u000f\\!\u001d\u001cDY\u0001[U\u0010\u000bT?MJ\u0001XUGSCA\f2";
      m[83] = "QM\u0012\u0003X3VN\u0010`\u0000\"MLN\f2t\b\u0011\u0015Per\fUM\u001b\u0003=_R\u0019`";
      m[84] = "L\"M/\u0004_\n&\n7zF\\0\u0011n6B\u0000 $7%^*,L#Ci+v-\u001a*\u001a2!D\u000e6L\u0014R6l;z\fl\u0012\u0016JN3q6\u0001\u0017Z\u001bDL17J\u0001!\u00176$CIcLm;S+\"\b\u0014(O\nmD\u000f\u001f\u00191\u007f;.3\u001c>E\u000f\u00163h/[6jD\\\u0002f1S@D\u0001wJ)\bHNztoC\u001e\u001f|\u00178E\u001e\u0000\u001c";
      m[85] = "\\h$Ck\"I(x\u0002P{^$x\u001a<I\nd#AP%\r#u\u001cm{\ne{}";
      m[86] = "(ZRw\u001f9+\u0007@wtbmI\u0017{>J\u0019&kIJn+^B++j\u001c\u000bvj\tN$!vvO{\u00074L_\u000fn$$pK2`!.\u001f.\u000b}\u0002\u0018\u007fz\u0005c0\u000b^@H=\u000f\u0006rN\u000e\u007f\u0007+\u0010O\u0005}=X}o6|\bZ\u0012}L;\u001a\u000bBa\u0011] X_z\t7.\u000fn\u0010Da#_\u0014)\bv<X/*\u0013v*[Ub\u001f9'eC}\u000ej&\u001d]tN>A";
      m[87] = "N0cf@ECl:v\"@L*ekNr\u001eh:3\"\u001c\u0010j45\u0018[L6|\f";
      m[88] = "{u6&\u000fHh)4q`@9dy7\u0011JX\u00180\u0010\u0011jisU.\u0019z.xm*\u0005Z%\u0014@5\t\\,\u0002f+'TQ\u00010(^u\\\"u\u001a!Bx\u00030\fZu%7Vz\u0004I{\u0019pr\u0002\u001bw7dp<Go!0\u000e0H*7V\u0018$hX!y3\u001b\u001bs\u00033\u001aPz$\u0006;J_\u0015*.p:\u001bK{&\u000bq^^x)6/Y\u0018vH1-\u0011N+2y!^C\u0015";
      m[89] = "r5w\u0004\u000f35i+L6l&x+RZ^p=v\n\n\tw=vZVj ;vE62u\u007f&T\u000blr9(5";
      m[90] = "H%~\u0006\u00164\u0001!h\rn.\u0005\u007f\u001aY\t$\u0013$`\u0011\u0005k\u001e\u001a";
      m[91] = "?\u0002p99BpQwmBAoCi:.s<\u00004fy$?Y4b~[l\u000ej-B";
      m[92] = "\u001fW`)V\u001c\u0018TbJ\u000e\r\u0003V<&<^G\ndJRQC\u0007bp\u0015\r\u001fO[";
      m[93] = "%\u0017-5T\u001d \u00183ak\u0012sF\u0014\u001fU\u0007#6\u0013j,\u0015\u0013\u0014\u0018\u0012Q\u00073\u001a8mWM\u0011&=\u001e74\"\u001b4?\u0004K?;719\u0016!\u0011\b!;\u000e\u001e\u001b+\u0011\fF\u0004Q\u000f>\u0004\naZ\u0016\u0017\u00075;&nj&%&V\r;+\u001b\u001d/\n,\u0007<\u0004\u0003l<$O\u0011\u0001(\u0015\u0019+\u001a\n\u000eQPI$\u00073l\u000eNb\tR";
      m[94] = ":/n2>m=,lQf|&.2=T,ewhQ8/!#4lf(g-U";
      m[95] = "<#\t*F\u00033e\fh)\u001c:b\u0006jR\u000bW&\faBX-n\u0000.Ofm{\u001a{\u0017\u001c%wUv)";
      m[96] = "{\u0014K\u0014R\u0004xIY\u00149U\u007fWh\u001a]G\u007f+_\u0010CS\u007fHW\u001dGG\u0012";
      m[97] = "F\r\t\u0019\u0019?AS]Xr[\r@\u0006\u0017Jw~Pw[84{VD\u001a\u00148_Z|(4lF\u007fv\\\bBEMS\"\u0015[|\tS_\u0011:Vl\r\\OAG^J&6i\u0003Z[\u0004+W\\Qi$Cb}ZqZ\u0000|\fZ}\u001d Fz]|\u0005#N`c\u000f\u0001\u0016BnLz\u0014\b=^\ndf\u0013;CQY\u000f\u000e8_C6\\\u0015tW\u000fL\u0014\u0019;Z1";
      m[98] = "YU(\u0010V\u0012IP\u007fPl\t\u0015\u001aM-1\u001cwZv7\u000f\u001dbYXVQ7dS#\"\u0011!\u0005\r\\\b\u000b=UJt&\u00002rgA[\u0016>fkA.\u0005Q|W(\u000e\u00077~JlS\u00052\u0005Fs&\u001c\u0017xRb9\u0002\u0001\\gR\f\u001c\u0002U]/\u0017\u0003\f{IR,\u0001S|{MU*\u0002eyLk\rRFV|\u0002\u0010QZD\u0013Q\u000b\u001dR\bi\u0019\u0007R_6(U\u0017\u0001X\u000bvRQ\u000f9";
      m[99] = "\u001chXQv\u007f\u0004iX[K}M;\u0007b\u0012z Zg\n.`9eDT+\u007f0]`I5|({ao\u0016%!Es|$~\u0013Y\u0000`%'1M\u0004p\u0010I\u0001k[H\u0005$\u000eW[]qf8gu\u007f)Y\u0004{Sz\u000bT\u001eL~P\u0019z<E\u0007]2&YT{i\f!\u001feeL\u0017RYkb0p&\u001azX\r.!\\t9";
      m[100] = "\u0012\u0001MPj\u0015^\u0016RWQRK\u0003R\u0007\u0016B\"]H\u001b:\u0012X\u0015DT7,\u0012\u0001MPj\u0015^\u0016RWQ";
      m[101] = "Wpn\u0014a\u001dJfjHX\u0016Xgn\u00174$\u000f*7AX\u0010\f\"a\nh\u0002V$qp;\u001d\f g\u001aa\u0001Gb\u000e\u00143JG\u007f6\u001a?\u0014[\u001b";
      m[102] = "* $\nU6&wc\u001ci;'.8\u001f\u00007\u001e 8\u000f\u0004Q{w'\u001f\bl%pa\u0011i";
      m[103] = "=#\u001fOLD: \u001d,\u0014U!\"C@&\u0006e\u007f\u0014,\u0012VdyMFHJ/;$";
      m[104] = "<\r.L/R%DqK\u0016L4JuAz~f\b,\u001f\u0016\u0013>G~\u0018l[2\bs&yO?\\wFt\u0013fL\u0015";
      m[105] = "nS-\\\u001bw~Vz\u001c!l\"\u001cK\u001f\u001eSt\nqICSeUKn\u001fPnhdwZm^vQi\\gqLSFnKA\u0000JuJiO~DN~yj\u000bvbAN4aD]Z@uv_y``T{\u007fA^XQMwapfQ\\(Zlt1\u000ePK\\IirZXjm4pu'@7qPyN]4mB\u0016\u001dFxe\u000elUJ7h0-\u0019Zdo\rs\u001e\u001cj\u000e";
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
               var10 = v(1074160246066410L);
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
               case 0 -> 47;
               case 1 -> 63;
               case 2 -> 50;
               case 3 -> 7;
               case 4 -> 9;
               case 5 -> 18;
               case 6 -> 21;
               case 7 -> 30;
               case 8 -> 44;
               case 9 -> 33;
               case 10 -> 61;
               case 11 -> 28;
               case 12 -> 2;
               case 13 -> 40;
               case 14 -> 52;
               case 15 -> 12;
               case 16 -> 55;
               case 17 -> 59;
               case 18 -> 17;
               case 19 -> 26;
               case 20 -> 34;
               case 21 -> 16;
               case 22 -> 60;
               case 23 -> 24;
               case 24 -> 46;
               case 25 -> 54;
               case 26 -> 35;
               case 27 -> 8;
               case 28 -> 22;
               case 29 -> 6;
               case 30 -> 27;
               case 31 -> 32;
               case 32 -> 41;
               case 33 -> 31;
               case 34 -> 29;
               case 35 -> 49;
               case 36 -> 25;
               case 37 -> 62;
               case 38 -> 36;
               case 39 -> 19;
               case 40 -> 45;
               case 41 -> 0;
               case 42 -> 20;
               case 43 -> 15;
               case 44 -> 51;
               case 45 -> 10;
               case 46 -> 1;
               case 47 -> 3;
               case 48 -> 5;
               case 49 -> 11;
               case 50 -> 58;
               case 51 -> 13;
               case 52 -> 57;
               case 53 -> 48;
               case 54 -> 4;
               case 55 -> 14;
               case 56 -> 43;
               case 57 -> 56;
               case 58 -> 37;
               case 59 -> 23;
               case 60 -> 39;
               case 61 -> 53;
               case 62 -> 42;
               default -> 38;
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

   public String getInfo() {
      int var1 = f<"X">(
         f<"X">(
            f<"X">(
               f<"X">(
                  f<"X">(
                     f<"X">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5884095719019263L),
                     6462924092784609L
                  ),
                  3699699973244273L
               ),
               (Predicate<ItemStack>)var1x -> {
                  try {
                     if (f<"X">(var1x, 5245047214122033L)
                        == f<"X">(
                           this,
                           b(25518, 1766328458954594772L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 2
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 1
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 1,
                           5951430212913612L
                        )) {
                        return true;
                     }
                  } catch (InvalidIdentifierException var2) {
                     throw a(var2);
                  }

                  return false;
               },
               3615751207916153L
            ),
            ItemStack::method_7947,
            5439959149718089L
         ),
         6387184792210576L
      );
      return f<"Ê">(var1, 7091193225227686L);
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 4373924248220998
      // 04: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/util/hit/BlockHitResult; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ldc2_w 4253080224149865
      // 0c: invokedynamic Ê (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ifeq 49
      // 14: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 17: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1a: ldc2_w 6635956381454898
      // 1d: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ifne 49
      // 25: goto 2c
      // 28: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b: athrow
      // 2c: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$DHbS0oLHrBYEfyBDjEtp6F7Gp4j9BdLNzJ9bRrQsdEgkaEjmSbAMgT7odyWmZ6JO3njqsEIyxNuUNPFnfVjta1qb9WNVLQEOz Lme/mioclient/m$$MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0;
      // 2f: ldc2_w 4821059189559341
      // 32: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifne 49
      // 3a: goto 41
      // 3d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 40: athrow
      // 41: bipush 1
      // 42: goto 4a
      // 45: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 48: athrow
      // 49: bipush 0
      // 4a: istore 2
      // 4b: iload 2
      // 4c: ifeq f6
      // 4f: aload 1
      // 50: ldc2_w 6595964556572039
      // 53: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ifne f6
      // 5b: goto 62
      // 5e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 61: athrow
      // 62: aload 0
      // 63: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$OEXs3DdWDmrde0Vd6TGYCxERYY9yzYpXBYDWKwp5W5934kRgT53QDMJYOYWmeCy34mykuho6RUew5lb0rREwwAxdzVBHN009O Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 66: sipush 17281
      // 69: ldc2_w 8918734132662021381
      // 6c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.c (IJ)J
      // 6f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 72: sipush 32635
      // 75: ldc2_w 967509422204667176
      // 78: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 7b: iand
      // 7c: i2l
      // 7d: lsub
      // 7e: l2i
      // 7f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 82: sipush 18313
      // 85: ldc2_w 2700817685882469838
      // 88: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 8b: iushr
      // 8c: sipush 32635
      // 8f: ldc2_w 967509422204667176
      // 92: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 95: iand
      // 96: sipush 32635
      // 99: ldc2_w 967509422204667176
      // 9c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 9f: iand
      // a0: ixor
      // a1: sipush 18313
      // a4: ldc2_w 2700817685882469838
      // a7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // aa: ishl
      // ab: sipush 6246
      // ae: ldc2_w 4332635599491069667
      // b1: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.c (IJ)J
      // b4: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b7: sipush 18313
      // ba: ldc2_w 2700817685882469838
      // bd: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // c0: iushr
      // c1: sipush 32635
      // c4: ldc2_w 967509422204667176
      // c7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // ca: iand
      // cb: i2l
      // cc: lsub
      // cd: l2i
      // ce: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // d1: sipush 32635
      // d4: ldc2_w 967509422204667176
      // d7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // da: iand
      // db: sipush 32635
      // de: ldc2_w 967509422204667176
      // e1: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // e4: iand
      // e5: ixor
      // e6: ior
      // e7: ldc2_w 5714490990716621
      // ea: invokedynamic X (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: goto f6
      // f2: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // f5: athrow
      // f6: return
   }

   public Item m$$m5Dix4XlWuR80x1BSbQAX1J58UDglFJ7IQtxnM8eKeJZeqcP0jEay5kmVh1w06IxS6tOZdry8Tm2IkGuA7FQsMACWOJ16wzrM(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1765 Lnet/minecraft/util/hit/HitResult;
      // 006: ldc2_w 4253080224149865
      // 009: invokedynamic Ê (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e: ifeq 0b4
      // 011: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 014: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 017: ldc2_w 6635956381454898
      // 01a: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ifne 0b4
      // 022: goto 029
      // 025: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 028: athrow
      // 029: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$DHbS0oLHrBYEfyBDjEtp6F7Gp4j9BdLNzJ9bRrQsdEgkaEjmSbAMgT7odyWmZ6JO3njqsEIyxNuUNPFnfVjta1qb9WNVLQEOz Lme/mioclient/m$$MlVgzB2JVRjq6QMKU3CuVCPDeX0X9LYqBF2JclpTHxCLz9o4GV9wCCJocybi1gkRc7TFRglDBtkkrICsafCJ6yCrQ6Qp0VYs0;
      // 02c: ldc2_w 4821059189559341
      // 02f: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ifne 0b4
      // 037: goto 03e
      // 03a: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 03d: athrow
      // 03e: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 041: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 044: ldc2_w 3287516323269315
      // 047: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ifeq 0ac
      // 04f: goto 056
      // 052: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 055: athrow
      // 056: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 059: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 05c: ldc2_w 7282192334750654
      // 05f: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 067: if_acmpne 0ac
      // 06a: goto 071
      // 06d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 070: athrow
      // 071: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 074: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 077: ldc2_w 6540018305972212
      // 07a: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: sipush 141
      // 082: ldc2_w 8084424194244164329
      // 085: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 088: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 08b: bipush 2
      // 08c: ishl
      // 08d: ixor
      // 08e: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 091: bipush -1
      // 092: ixor
      // 093: iload 1
      // 094: ior
      // 095: isub
      // 096: iload 1
      // 097: bipush 1
      // 098: iushr
      // 099: ixor
      // 09a: ldc2_w 4028037026904511
      // 09d: invokedynamic Ê (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifne 0b4
      // 0a5: goto 0ac
      // 0a8: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ab: athrow
      // 0ac: bipush 1
      // 0ad: goto 0b5
      // 0b0: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0b3: athrow
      // 0b4: bipush 0
      // 0b5: istore 2
      // 0b6: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0b9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0bc: ldc2_w 5884095719019263
      // 0bf: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 4699640637070563
      // 0c7: invokedynamic X (Ljava/lang/Object;J)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: istore 3
      // 0cd: iload 3
      // 0ce: aload 0
      // 0cf: sipush 5831
      // 0d2: ldc2_w 3031117272399326401
      // 0d5: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0d8: iload 1
      // 0d9: sipush 2872
      // 0dc: ldc2_w 3158014594964566371
      // 0df: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0e2: iadd
      // 0e3: ixor
      // 0e4: sipush 8410
      // 0e7: ldc2_w 4715648620766894811
      // 0ea: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0ed: iadd
      // 0ee: sipush 13577
      // 0f1: ldc2_w 4409198908175847282
      // 0f4: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0f7: iushr
      // 0f8: sipush 28466
      // 0fb: ldc2_w 7586307327449191762
      // 0fe: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 101: iload 1
      // 102: sipush 2073
      // 105: ldc2_w 8024183993557332566
      // 108: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 10b: iadd
      // 10c: ixor
      // 10d: sipush 13577
      // 110: ldc2_w 4409198908175847282
      // 113: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 116: iadd
      // 117: sipush 5203
      // 11a: ldc2_w 4056035481343766086
      // 11d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 120: sipush 13577
      // 123: ldc2_w 4409198908175847282
      // 126: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 129: isub
      // 12a: ishl
      // 12b: ior
      // 12c: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12f: ixor
      // 130: sipush 2073
      // 133: ldc2_w 8024183993557332566
      // 136: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 139: isub
      // 13a: ldc2_w 3848925437604659
      // 13d: invokedynamic X (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: if_icmpne 27c
      // 145: aload 0
      // 146: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$2QlIFflBZem8zm7V70trtpzoUmeGusVJhEcoS7GGGFhh3dFAlqryV3926dKamllHqibP0dgFwEsPmU9JMPuJl6n0ufT84mpQf Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 149: ldc2_w 6783417834545991
      // 14c: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: checkcast java/lang/Boolean
      // 154: ldc2_w 7194994186832138
      // 157: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ifeq 27c
      // 15f: goto 166
      // 162: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 165: athrow
      // 166: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 169: getfield net/minecraft/client/MinecraftClient.field_1690 Lnet/minecraft/client/option/GameOptions;
      // 16c: getfield net/minecraft/client/option/GameOptions.field_1904 Lnet/minecraft/client/option/KeyBinding;
      // 16f: ldc2_w 6040774376353564
      // 172: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ifeq 27c
      // 17a: goto 181
      // 17d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 180: athrow
      // 181: aload 0
      // 182: sipush 3684
      // 185: ldc2_w 2870307012244976659
      // 188: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 18b: sipush 25948
      // 18e: ldc2_w 505666358566969175
      // 191: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 194: iushr
      // 195: sipush 15854
      // 198: ldc2_w 5487142765142804465
      // 19b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 19e: sipush 19302
      // 1a1: ldc2_w 2900505249941385527
      // 1a4: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1a7: ishl
      // 1a8: ior
      // 1a9: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ac: iload 1
      // 1ad: ixor
      // 1ae: sipush 2078
      // 1b1: ldc2_w 6252501176703988336
      // 1b4: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1b7: iand
      // 1b8: bipush 2
      // 1b9: ishl
      // 1ba: isub
      // 1bb: iload 1
      // 1bc: ixor
      // 1bd: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c0: iload 1
      // 1c1: ixor
      // 1c2: sipush 2078
      // 1c5: ldc2_w 6252501176703988336
      // 1c8: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1cb: iand
      // 1cc: bipush 1
      // 1cd: ishl
      // 1ce: isub
      // 1cf: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d2: ixor
      // 1d3: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d6: iload 1
      // 1d7: ixor
      // 1d8: sipush 2078
      // 1db: ldc2_w 6252501176703988336
      // 1de: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1e1: iand
      // 1e2: isub
      // 1e3: ldc2_w 5693878867635479
      // 1e6: invokedynamic X (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ifeq 27c
      // 1ee: goto 1f5
      // 1f1: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1f4: athrow
      // 1f5: iload 2
      // 1f6: ifne 27c
      // 1f9: goto 200
      // 1fc: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1ff: athrow
      // 200: sipush 16602
      // 203: ldc2_w 4688244221962517164
      // 206: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 209: iload 1
      // 20a: bipush 3
      // 20b: ishl
      // 20c: ixor
      // 20d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 210: sipush 10257
      // 213: ldc2_w 6963220129062359635
      // 216: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 219: iushr
      // 21a: iadd
      // 21b: iload 1
      // 21c: ixor
      // 21d: ldc2_w 6707554620156062
      // 220: invokedynamic Ê (IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 228: isub
      // 229: ldc2_w 3873075027848551
      // 22c: invokedynamic Ê (IJ)F bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: aload 0
      // 232: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$dEd3BJBi8q2PEklVBFle6TWL8T0ohNGYz0EiCmWkhyypdLBMyCe3ZyxClpzrI0OSwGNenBDNJN3HqIAcnXCvHsgWRUW7juUaX Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 235: ldc2_w 6783417834545991
      // 238: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: checkcast java/lang/Float
      // 240: ldc2_w 4341033796021016
      // 243: invokedynamic X (Ljava/lang/Object;J)F bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: fcmpl
      // 249: iflt 27c
      // 24c: goto 253
      // 24f: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 252: athrow
      // 253: aload 0
      // 254: sipush 16836
      // 257: ldc2_w 1615371052897008536
      // 25a: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 25d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 260: iload 1
      // 261: bipush -1
      // 262: ixor
      // 263: iand
      // 264: isub
      // 265: iload 1
      // 266: bipush -1
      // 267: ixor
      // 268: ixor
      // 269: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 26c: iload 1
      // 26d: iand
      // 26e: isub
      // 26f: ldc2_w 4480232678196341
      // 272: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: areturn
      // 278: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 27b: athrow
      // 27c: aload 0
      // 27d: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$2QlIFflBZem8zm7V70trtpzoUmeGusVJhEcoS7GGGFhh3dFAlqryV3926dKamllHqibP0dgFwEsPmU9JMPuJl6n0ufT84mpQf Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 280: ldc2_w 6783417834545991
      // 283: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: checkcast java/lang/Boolean
      // 28b: ldc2_w 7194994186832138
      // 28e: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ifeq 3b2
      // 296: aload 0
      // 297: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$2CSX1VoVI5AKgtQAtfNSqzyUSzFM8O1Khoyud5Md29rvEdmWgwSEog2f97bYCA2AmwBqJeK0qkRaJs3xOsaTjVlyID9fYZnCd Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 29a: ldc2_w 6783417834545991
      // 29d: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: checkcast java/lang/Boolean
      // 2a5: ldc2_w 7194994186832138
      // 2a8: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: ifeq 3b2
      // 2b0: goto 2b7
      // 2b3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2b6: athrow
      // 2b7: aload 0
      // 2b8: sipush 5202
      // 2bb: ldc2_w 2852342120153591343
      // 2be: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2c1: sipush 23186
      // 2c4: ldc2_w 8046179521543299292
      // 2c7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2ca: ixor
      // 2cb: bipush 5
      // 2cc: iushr
      // 2cd: sipush 19638
      // 2d0: ldc2_w 462586070932911862
      // 2d3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2d6: sipush 16958
      // 2d9: ldc2_w 1600209800780773421
      // 2dc: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2df: ixor
      // 2e0: sipush 9764
      // 2e3: ldc2_w 6134934731642149949
      // 2e6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2e9: ishl
      // 2ea: ior
      // 2eb: iload 1
      // 2ec: bipush 3
      // 2ed: iand
      // 2ee: iadd
      // 2ef: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2f2: bipush 2
      // 2f3: sipush 10257
      // 2f6: ldc2_w 6963220129062359635
      // 2f9: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2fc: ishl
      // 2fd: iand
      // 2fe: ixor
      // 2ff: iload 1
      // 300: bipush 1
      // 301: sipush 18313
      // 304: ldc2_w 2700817685882469838
      // 307: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 30a: ishl
      // 30b: iand
      // 30c: isub
      // 30d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 310: bipush 1
      // 311: sipush 28761
      // 314: ldc2_w 557224239861746177
      // 317: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 31a: ishl
      // 31b: iand
      // 31c: ixor
      // 31d: ldc2_w 4090036820480254
      // 320: invokedynamic X (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: ifne 3b2
      // 328: goto 32f
      // 32b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32e: athrow
      // 32f: aload 0
      // 330: sipush 27777
      // 333: ldc2_w 1739319094449821315
      // 336: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 339: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 33c: iload 1
      // 33d: ixor
      // 33e: iadd
      // 33f: sipush 13577
      // 342: ldc2_w 4409198908175847282
      // 345: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 348: sipush 13577
      // 34b: ldc2_w 4409198908175847282
      // 34e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 351: iadd
      // 352: ixor
      // 353: sipush 20659
      // 356: ldc2_w 1937654399522630317
      // 359: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 35c: iushr
      // 35d: sipush 2559
      // 360: ldc2_w 199383281056002976
      // 363: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 366: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 369: iload 1
      // 36a: ixor
      // 36b: iadd
      // 36c: sipush 13577
      // 36f: ldc2_w 4409198908175847282
      // 372: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 375: sipush 13577
      // 378: ldc2_w 4409198908175847282
      // 37b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 37e: iadd
      // 37f: ixor
      // 380: sipush 253
      // 383: ldc2_w 1928275018737597082
      // 386: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 389: ishl
      // 38a: ior
      // 38b: iload 1
      // 38c: sipush 13577
      // 38f: ldc2_w 4409198908175847282
      // 392: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 395: ishl
      // 396: isub
      // 397: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39a: sipush 13577
      // 39d: ldc2_w 4409198908175847282
      // 3a0: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 3a3: iushr
      // 3a4: ixor
      // 3a5: ldc2_w 4480232678196341
      // 3a8: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: areturn
      // 3ae: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3b1: athrow
      // 3b2: getstatic net/minecraft/item/Items.field_8288 Lnet/minecraft/item/Item;
      // 3b5: areturn
   }

   public int m$$0U5xN1rVzpgv3zAFtZv0jxlD4seNmnveQFOJWBzY4Is2SxDOVIhMsG2NKaFlpGLfYcHcXN75u1V5LfZEVjkiiRDjvtOOk0zEL(int var1) {
      return f<"X">(
            (Integer)f<"X">(this.m$$J2FaMUUUKMX7LK0QX8RHjOCwi3YnoUBozKkMTQZ7gLkckC8MK4fhEHtAXfEWI1ifINT6L8lqz5M5062a59ojD7tzPdZFaGiF3, 6783417834545991L),
            5580704795072868L
         )
         - 1;
   }

   public boolean m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06: ldc2_w 6540018305972212
      // 09: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e: astore 2
      // 0f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 12: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 15: ldc2_w 5329588199217294
      // 18: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: sipush 28249
      // 20: ldc2_w 7620684447022863376
      // 23: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 26: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 29: bipush 4
      // 2a: ishl
      // 2b: ixor
      // 2c: iload 1
      // 2d: iadd
      // 2e: bipush 5
      // 2f: iushr
      // 30: sipush 184
      // 33: ldc2_w 8505578541398932217
      // 36: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 39: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3c: bipush 4
      // 3d: ishl
      // 3e: ixor
      // 3f: iload 1
      // 40: iadd
      // 41: sipush 9764
      // 44: ldc2_w 6134934731642149949
      // 47: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 4a: ishl
      // 4b: ior
      // 4c: iload 1
      // 4d: sipush 10257
      // 50: ldc2_w 6963220129062359635
      // 53: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 56: iushr
      // 57: ixor
      // 58: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5b: isub
      // 5c: ldc2_w 4028037026904511
      // 5f: invokedynamic Ê (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ifeq 6d
      // 67: bipush 0
      // 68: ireturn
      // 69: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6c: athrow
      // 6d: aload 2
      // 6e: getstatic net/minecraft/item/Items.field_8288 Lnet/minecraft/item/Item;
      // 71: ldc2_w 6287668014180113
      // 74: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifne d7
      // 7c: aload 2
      // 7d: aload 0
      // 7e: sipush 22800
      // 81: ldc2_w 2993881808436683638
      // 84: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 87: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 8a: bipush 4
      // 8b: ishl
      // 8c: ixor
      // 8d: iload 1
      // 8e: iadd
      // 8f: bipush 5
      // 90: iushr
      // 91: sipush 18156
      // 94: ldc2_w 8087347112846228647
      // 97: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 9a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9d: bipush 4
      // 9e: ishl
      // 9f: ixor
      // a0: iload 1
      // a1: iadd
      // a2: sipush 9764
      // a5: ldc2_w 6134934731642149949
      // a8: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // ab: ishl
      // ac: ior
      // ad: iload 1
      // ae: sipush 10257
      // b1: ldc2_w 6963220129062359635
      // b4: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // b7: iushr
      // b8: ixor
      // b9: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // bc: isub
      // bd: ldc2_w 4480232678196341
      // c0: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: ldc2_w 6287668014180113
      // c8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: ifeq df
      // d0: goto d7
      // d3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d6: athrow
      // d7: bipush 1
      // d8: goto e0
      // db: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // de: athrow
      // df: bipush 0
      // e0: ireturn
   }

   public boolean m$$ahwKv6Q98EHXax9QNwHMAeqslFJFMllVrKMhrdGo3PJDzNtq8n0UQFHe7jhvR9FDr9U6BDZ6I1JZnocqr9vU1UOAvvOk4G496(int var1) {
      try {
         if (f<"X">(
            f<"X">(
               f<"X">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 5884095719019263L),
               f<"X">(
                  this,
                  (
                           b(28489, 3244088669567276325L)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & var1
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              ^ var1
                        )
                     ^ (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           | var1
                     ),
                  3848925437604659L
               ),
               3368525393249904L
            ),
            Items.field_8288,
            6287668014180113L
         )) {
            return true;
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      int var2 = f<"Ê">((Predicate<ItemStack>)var0 -> f<"X">(var0, Items.field_8288, 6287668014180113L), true, 6259849368418873L);

      try {
         if (var2 != -1) {
            return true;
         }
      } catch (InvalidIdentifierException var3) {
         throw a(var3);
      }

      return false;
   }

   public void m$$ozfWlcb91K2x4iIzZtELFW6chXmMjCbCilFnoouwSH5A04SKI5DfX6C6NL1j6ZbQ0FR3fhgwkdmIjA4moysuyOg1JbKvAhjVW(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$cOVyWhHSUnxWCMEMSWpFGMUkZywofrekU5s7bpXUJ7F4F2TRtslxJYKkhxSuVogA0G5KhUaCCN8URjiI3O70kPp8Nx4RUq0dM Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 004: ldc2_w 6783417834545991
      // 007: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c: checkcast java/lang/Boolean
      // 00f: ldc2_w 7194994186832138
      // 012: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: ifne 01f
      // 01a: return
      // 01b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01e: athrow
      // 01f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 022: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 025: ldc2_w 5884095719019263
      // 028: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: sipush 13525
      // 031: ldc2_w 5055045573131865776
      // 034: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 037: sipush 19381
      // 03a: ldc2_w 1065576774638727591
      // 03d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 040: ixor
      // 041: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 044: iload 1
      // 045: ixor
      // 046: isub
      // 047: iload 1
      // 048: sipush 1232
      // 04b: ldc2_w 5383434929997233882
      // 04e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 051: iadd
      // 052: ixor
      // 053: sipush 25519
      // 056: ldc2_w 9209561608699697629
      // 059: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 05c: iushr
      // 05d: sipush 26995
      // 060: ldc2_w 7847657454058033932
      // 063: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 066: sipush 28861
      // 069: ldc2_w 1530956616862190321
      // 06c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 06f: ixor
      // 070: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 073: iload 1
      // 074: ixor
      // 075: isub
      // 076: iload 1
      // 077: sipush 3818
      // 07a: ldc2_w 4368535453031773418
      // 07d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 080: iadd
      // 081: ixor
      // 082: sipush 16525
      // 085: ldc2_w 7543482960636574344
      // 088: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 08b: ishl
      // 08c: ior
      // 08d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 090: sipush 13577
      // 093: ldc2_w 4409198908175847282
      // 096: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 099: iadd
      // 09a: ixor
      // 09b: ldc2_w 3848925437604659
      // 09e: invokedynamic X (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w 3368525393249904
      // 0a6: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w 5245047214122033
      // 0ae: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 2
      // 0b4: aload 2
      // 0b5: getstatic net/minecraft/item/Items.field_8288 Lnet/minecraft/item/Item;
      // 0b8: if_acmpne 0ee
      // 0bb: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0be: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0c1: ldc2_w 3287516323269315
      // 0c4: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifeq 0f3
      // 0cc: goto 0d3
      // 0cf: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d2: athrow
      // 0d3: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0d6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d9: ldc2_w 7282192334750654
      // 0dc: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/util/Hand; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 0e4: if_acmpne 0f3
      // 0e7: goto 0ee
      // 0ea: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ed: athrow
      // 0ee: return
      // 0ef: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$bVZ9Bj8nSeumWomdaOhP2Y8JJw2x2jN7TGkAuYwVJk0MdXS7yz6hbOlpuAPiExBksvGNwCnBMZv69M8RvMd9wd0u47YEmC8IE Lme/mioclient/m$$H6P38jSCW2b1sRq5ZsZoLZBFziwJeuiClO729oSf6zAZtp7a0lANLkOXyMxO09fZOLjGdg7h0orZRxWQgR1rt4pRgM0aLLOdX;
      // 0f7: ldc2_w 3474975616452075
      // 0fa: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ifne 147
      // 102: sipush 21726
      // 105: ldc2_w 7255361176434077316
      // 108: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 10b: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 10e: iload 1
      // 10f: bipush -1
      // 110: ixor
      // 111: iand
      // 112: isub
      // 113: iload 1
      // 114: bipush -1
      // 115: ixor
      // 116: ixor
      // 117: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 11a: iload 1
      // 11b: iand
      // 11c: isub
      // 11d: ldc2_w 3873075027848551
      // 120: invokedynamic Ê (IJ)F bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 0
      // 126: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$IrXJmqLv9zMqQywduujigrwpSyxIBHOHydKfhNrpXP3pLBBQI8ROn2LZovqCNbdn4kMWpPO5njHv8zh49AtsB9fXxKyWszUeT Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 129: ldc2_w 6783417834545991
      // 12c: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: checkcast java/lang/Float
      // 134: ldc2_w 4341033796021016
      // 137: invokedynamic X (Ljava/lang/Object;J)F bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: fcmpg
      // 13d: ifgt 262
      // 140: goto 147
      // 143: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 146: athrow
      // 147: aload 0
      // 148: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$ZN6z26pJAifsWbvhr0sfMu3SnsRfYxvdplWugG5vGtTGsIOtMMfUhjeSYKInVz14o8CIFTdnyE5AStYtreNvMtoYomb6crayz Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 14b: aload 0
      // 14c: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$2o0WBHia7pRv2Kk9AtwLywhO4I6nNnmSJKEjNqHyoolzgMHDwAvk2G7oskHqqsbsrV31PEpJitDNnThiEillXIa3dG2ECDorP Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 14f: ldc2_w 6783417834545991
      // 152: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: checkcast java/lang/Integer
      // 15a: ldc2_w 5580704795072868
      // 15d: invokedynamic X (Ljava/lang/Object;J)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: i2l
      // 163: sipush 6340
      // 166: ldc2_w 296812045814244023
      // 169: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 16c: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16f: bipush 4
      // 170: ishl
      // 171: ixor
      // 172: iload 1
      // 173: iadd
      // 174: bipush 5
      // 175: iushr
      // 176: sipush 1897
      // 179: ldc2_w 7022664675199958331
      // 17c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 17f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 182: bipush 4
      // 183: ishl
      // 184: ixor
      // 185: iload 1
      // 186: iadd
      // 187: sipush 9764
      // 18a: ldc2_w 6134934731642149949
      // 18d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 190: ishl
      // 191: ior
      // 192: iload 1
      // 193: sipush 10257
      // 196: ldc2_w 6963220129062359635
      // 199: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 19c: iushr
      // 19d: ixor
      // 19e: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a1: isub
      // 1a2: ldc2_w 6959444539290341
      // 1a5: invokedynamic X (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ifeq 262
      // 1ad: goto 1b4
      // 1b0: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1b3: athrow
      // 1b4: aload 0
      // 1b5: sipush 9243
      // 1b8: ldc2_w 2952387722790116982
      // 1bb: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1be: iload 1
      // 1bf: bipush 3
      // 1c0: ishl
      // 1c1: ixor
      // 1c2: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c5: sipush 10257
      // 1c8: ldc2_w 6963220129062359635
      // 1cb: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1ce: iushr
      // 1cf: iadd
      // 1d0: iload 1
      // 1d1: ixor
      // 1d2: ldc2_w 6707554620156062
      // 1d5: invokedynamic Ê (IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1dd: isub
      // 1de: ldc2_w 3848925437604659
      // 1e1: invokedynamic X (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: sipush 5497
      // 1e9: ldc2_w 4116687372958674793
      // 1ec: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1ef: sipush 28861
      // 1f2: ldc2_w 1530956616862190321
      // 1f5: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1f8: ixor
      // 1f9: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fc: iload 1
      // 1fd: ixor
      // 1fe: isub
      // 1ff: iload 1
      // 200: sipush 3818
      // 203: ldc2_w 4368535453031773418
      // 206: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 209: iadd
      // 20a: ixor
      // 20b: sipush 25134
      // 20e: ldc2_w 8178570693694511199
      // 211: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 214: iushr
      // 215: sipush 31367
      // 218: ldc2_w 1283484757322055902
      // 21b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 21e: sipush 28861
      // 221: ldc2_w 1530956616862190321
      // 224: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 227: ixor
      // 228: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22b: iload 1
      // 22c: ixor
      // 22d: isub
      // 22e: iload 1
      // 22f: sipush 3818
      // 232: ldc2_w 4368535453031773418
      // 235: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 238: iadd
      // 239: ixor
      // 23a: sipush 28483
      // 23d: ldc2_w 170298618750391586
      // 240: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 243: ishl
      // 244: ior
      // 245: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 248: sipush 13577
      // 24b: ldc2_w 4409198908175847282
      // 24e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 251: iadd
      // 252: ixor
      // 253: ldc2_w 4616452895493708
      // 256: invokedynamic Ê (IIJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: goto 262
      // 25e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 261: athrow
      // 262: return
   }

   public Item m$$GV15UTw3kLR82oGsw8ilqJtqU0uksvKxjy2ODAb5LdqeTy7Zjx5GibtnFYsv7NGRRKVFwnGcNFD9tFMvcaMtT6ADY4sJHJppo(int var1) {
      try {
         if (f<"X">(
            (Boolean)f<"X">(this.m$$fOJUZhwqnFqvJC6nldkJ5Yeak4EFP4qzUb267zvueTYG7Xd7rWPqP0TMu8IUCYh3nKC0qkhOhjS6JaDLNAJxUCzOTkCsP9tlj, 6783417834545991L),
            7194994186832138L
         )) {
            return Items.field_8463;
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return Items.field_8367;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = 100
   )
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      Vl4BAJAIIcPGRphk2mA6TYjdtW0hDkxUlUgPAQoPIYdXAI4WXwsOXVVhd7H0VlJRPkwA1FKgyhWW90JsXR8xv5PM0wY1EKcVJ param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc2_w 4559997423600489
      // 004: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifeq 011
      // 00c: return
      // 00d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 010: athrow
      // 011: aload 0
      // 012: aload 1
      // 013: ldc2_w 7002397299242811
      // 016: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: putfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$G4OaaZJxxbhkLqmWKAFDnAaVu8eHQiA4eMPQqSjZZFwCvex5eQuYGu1dfjWJaRBU1dYT0OyHEYYywS771cKTr6bN1NhD4zhVO Z
      // 01e: aload 0
      // 01f: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$bVZ9Bj8nSeumWomdaOhP2Y8JJw2x2jN7TGkAuYwVJk0MdXS7yz6hbOlpuAPiExBksvGNwCnBMZv69M8RvMd9wd0u47YEmC8IE Lme/mioclient/m$$H6P38jSCW2b1sRq5ZsZoLZBFziwJeuiClO729oSf6zAZtp7a0lANLkOXyMxO09fZOLjGdg7h0orZRxWQgR1rt4pRgM0aLLOdX;
      // 022: ldc2_w 3579788584435083
      // 025: invokedynamic X (Ljava/lang/Object;J)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 02d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 030: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 033: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 036: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 039: getfield net/minecraft/client/network/ClientPlayerEntity.field_7498 Lnet/minecraft/screen/PlayerScreenHandler;
      // 03c: if_acmpeq 044
      // 03f: return
      // 040: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 043: athrow
      // 044: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$y3ZWVSlUBhqgDNcsY25mgDf8NO7gY9P5uLXVquta9Vq2RmnokIMRVSBMUY5JwmX7B34KuA0XzmYaC2H5uGIiLBtBoAOe8lVIF Lme/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX;
      // 047: ldc2_w 4821059189559341
      // 04a: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ifeq 07a
      // 052: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$y3ZWVSlUBhqgDNcsY25mgDf8NO7gY9P5uLXVquta9Vq2RmnokIMRVSBMUY5JwmX7B34KuA0XzmYaC2H5uGIiLBtBoAOe8lVIF Lme/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX;
      // 055: getfield me/mioclient/m$$JWkE1vFfNBqsaajSliM41PCH12JzaVx7aOFnkJ8MGcJusUH5vklvWPh36kE7OpUjZt6VAgAWcOqtHPG9t22Y4WDHmf4U3vtyX.m$$O7pydT2T9oXyf1kcdaKQ7q6ZgrDt3AsL9r5EjEL1sLInwKOMUtvPYxIQgUxZZjuMcHPrq2IXPXKTCYCeSuNMzkjsAdmPaYy35 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 058: ldc2_w 6783417834545991
      // 05b: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: checkcast java/lang/Boolean
      // 063: ldc2_w 7194994186832138
      // 066: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ifeq 07a
      // 06e: goto 075
      // 071: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 074: athrow
      // 075: return
      // 076: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 079: athrow
      // 07a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$xZnMj9Vm3tldNuNmdyxQlh8707fpQAuB0O996j6NyO3NWfTqcFUzftGFI7vkoDVdJhTy4BFeK2MeEY9TUEoUxjsU1Tz1j5VXh Lme/mioclient/m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS;
      // 07d: ldc2_w 4821059189559341
      // 080: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifeq 13b
      // 088: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$xZnMj9Vm3tldNuNmdyxQlh8707fpQAuB0O996j6NyO3NWfTqcFUzftGFI7vkoDVdJhTy4BFeK2MeEY9TUEoUxjsU1Tz1j5VXh Lme/mioclient/m$$QgS4ytB491MfSIAJRu84lYlaGrgZBBnZ0h6PPDLB7aUN8qkAaDOnj4JWFDUmh4d9dkidU7QIJcPPv5pSbYoWGyrATFenk0GnS;
      // 08b: sipush 12711
      // 08e: ldc2_w 2615457102230817746
      // 091: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 094: bipush 5
      // 095: iushr
      // 096: sipush 10169
      // 099: ldc2_w 4641356863885680115
      // 09c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 09f: sipush 8743
      // 0a2: ldc2_w 4029947191366064188
      // 0a5: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0a8: ishl
      // 0a9: ior
      // 0aa: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ad: sipush 25417
      // 0b0: ldc2_w 2138364133170829572
      // 0b3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0b6: ishl
      // 0b7: ixor
      // 0b8: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0bb: sipush 21729
      // 0be: ldc2_w 554772705312403196
      // 0c1: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0c4: iand
      // 0c5: isub
      // 0c6: sipush 1394
      // 0c9: ldc2_w 4062761932616613749
      // 0cc: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0cf: iushr
      // 0d0: sipush 10169
      // 0d3: ldc2_w 4641356863885680115
      // 0d6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0d9: bipush 5
      // 0da: iushr
      // 0db: sipush 10169
      // 0de: ldc2_w 4641356863885680115
      // 0e1: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0e4: sipush 9764
      // 0e7: ldc2_w 6134934731642149949
      // 0ea: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0ed: ishl
      // 0ee: ior
      // 0ef: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f2: sipush 23708
      // 0f5: ldc2_w 1828197256614176408
      // 0f8: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 0fb: ishl
      // 0fc: ixor
      // 0fd: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 100: sipush 32635
      // 103: ldc2_w 967509422204667176
      // 106: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 109: iand
      // 10a: isub
      // 10b: sipush 32165
      // 10e: ldc2_w 2249914964665583603
      // 111: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 114: ishl
      // 115: ior
      // 116: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 119: sipush 15585
      // 11c: ldc2_w 724399974529107601
      // 11f: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 122: iushr
      // 123: ixor
      // 124: ldc2_w 4980661746845863
      // 127: invokedynamic X (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ifeq 13b
      // 12f: goto 136
      // 132: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 135: athrow
      // 136: return
      // 137: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 13a: athrow
      // 13b: aload 0
      // 13c: sipush 17053
      // 13f: ldc2_w 2951489512090610719
      // 142: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.c (IJ)J
      // 145: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 148: sipush 32635
      // 14b: ldc2_w 967509422204667176
      // 14e: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 151: iand
      // 152: i2l
      // 153: lsub
      // 154: l2i
      // 155: sipush 32635
      // 158: ldc2_w 967509422204667176
      // 15b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 15e: iand
      // 15f: sipush 18313
      // 162: ldc2_w 2700817685882469838
      // 165: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 168: ishl
      // 169: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16c: sipush 18313
      // 16f: ldc2_w 2700817685882469838
      // 172: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 175: iushr
      // 176: sipush 32635
      // 179: ldc2_w 967509422204667176
      // 17c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 17f: iand
      // 180: i2l
      // 181: sipush 24185
      // 184: ldc2_w 5837149686166827258
      // 187: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.c (IJ)J
      // 18a: lsub
      // 18b: l2i
      // 18c: sipush 32635
      // 18f: ldc2_w 967509422204667176
      // 192: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 195: iand
      // 196: ior
      // 197: ldc2_w 3982202148060625
      // 19a: invokedynamic X (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 0
      // 1a0: sipush 27048
      // 1a3: ldc2_w 5764539251727946708
      // 1a6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1a9: sipush 31600
      // 1ac: ldc2_w 6594508250221330696
      // 1af: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1b2: sipush 23708
      // 1b5: ldc2_w 1828197256614176408
      // 1b8: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1bb: iand
      // 1bc: iushr
      // 1bd: sipush 10760
      // 1c0: ldc2_w 2244598125375721570
      // 1c3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1c6: sipush 18084
      // 1c9: ldc2_w 8436753434862320847
      // 1cc: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1cf: sipush 22917
      // 1d2: ldc2_w 2629944447058600863
      // 1d5: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1d8: sipush 23708
      // 1db: ldc2_w 1828197256614176408
      // 1de: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1e1: iand
      // 1e2: isub
      // 1e3: ishl
      // 1e4: ior
      // 1e5: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e8: ixor
      // 1e9: ldc2_w 5951430212913612
      // 1ec: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: astore 2
      // 1f2: aload 2
      // 1f3: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1f6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1f9: ldc2_w 5884095719019263
      // 1fc: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 0
      // 202: sipush 27390
      // 205: ldc2_w 8527275793903636662
      // 208: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 20b: sipush 17353
      // 20e: ldc2_w 1246206157270710694
      // 211: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 214: iushr
      // 215: sipush 13602
      // 218: ldc2_w 6787678464319393594
      // 21b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 21e: iand
      // 21f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 222: sipush 2078
      // 225: ldc2_w 6252501176703988336
      // 228: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 22b: iand
      // 22c: ixor
      // 22d: sipush 28761
      // 230: ldc2_w 557224239861746177
      // 233: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 236: ishl
      // 237: sipush 19604
      // 23a: ldc2_w 1789951887835920005
      // 23d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 240: sipush 18313
      // 243: ldc2_w 2700817685882469838
      // 246: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 249: iushr
      // 24a: sipush 2078
      // 24d: ldc2_w 6252501176703988336
      // 250: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 253: iand
      // 254: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 257: sipush 8275
      // 25a: ldc2_w 8628010775260830247
      // 25d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 260: iushr
      // 261: sipush 2078
      // 264: ldc2_w 6252501176703988336
      // 267: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 26a: iand
      // 26b: ixor
      // 26c: sipush 18313
      // 26f: ldc2_w 2700817685882469838
      // 272: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 275: ishl
      // 276: ior
      // 277: sipush 19604
      // 27a: ldc2_w 1789951887835920005
      // 27d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 280: sipush 10257
      // 283: ldc2_w 6963220129062359635
      // 286: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 289: iushr
      // 28a: sipush 2078
      // 28d: ldc2_w 6252501176703988336
      // 290: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 293: iand
      // 294: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 297: sipush 18313
      // 29a: ldc2_w 2700817685882469838
      // 29d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2a0: iushr
      // 2a1: sipush 2078
      // 2a4: ldc2_w 6252501176703988336
      // 2a7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2aa: iand
      // 2ab: ixor
      // 2ac: sipush 10257
      // 2af: ldc2_w 6963220129062359635
      // 2b2: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2b5: ishl
      // 2b6: ior
      // 2b7: sipush 19604
      // 2ba: ldc2_w 1789951887835920005
      // 2bd: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2c0: sipush 2078
      // 2c3: ldc2_w 6252501176703988336
      // 2c6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2c9: iand
      // 2ca: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cd: sipush 28761
      // 2d0: ldc2_w 557224239861746177
      // 2d3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2d6: iushr
      // 2d7: sipush 2078
      // 2da: ldc2_w 6252501176703988336
      // 2dd: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2e0: iand
      // 2e1: ixor
      // 2e2: ior
      // 2e3: ldc2_w 3848925437604659
      // 2e6: invokedynamic X (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: ldc2_w 3368525393249904
      // 2ee: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: ldc2_w 5245047214122033
      // 2f6: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: if_acmpne 303
      // 2fe: return
      // 2ff: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 302: athrow
      // 303: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 306: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 309: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 30c: ldc2_w 5505764099014150
      // 30f: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: ldc2_w 5353683145636630
      // 317: invokedynamic X (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ifne 324
      // 31f: return
      // 320: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 323: athrow
      // 324: aload 0
      // 325: aload 2
      // 326: sipush 30664
      // 329: ldc2_w 7491973453413371276
      // 32c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 32f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 332: sipush 32635
      // 335: ldc2_w 967509422204667176
      // 338: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 33b: iand
      // 33c: ixor
      // 33d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 340: sipush 18313
      // 343: ldc2_w 2700817685882469838
      // 346: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 349: ishr
      // 34a: sipush 32635
      // 34d: ldc2_w 967509422204667176
      // 350: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 353: iand
      // 354: isub
      // 355: ldc2_w 5187122481924654
      // 358: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: return
   }

   public void m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA(Item param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokedynamic test (Lnet/minecraft/item/Item;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Lnet/minecraft/item/Item;Lnet/minecraft/item/ItemStack;)Z, (Lnet/minecraft/item/ItemStack;)Z ]
      // 006: bipush 1
      // 007: ldc2_w 6259849368418873
      // 00a: invokedynamic Ê (Ljava/lang/Object;ZJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: istore 3
      // 010: iload 3
      // 011: sipush 31282
      // 014: ldc2_w 8777793538739650636
      // 017: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 01a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01d: iload 2
      // 01e: bipush -1
      // 01f: ixor
      // 020: iand
      // 021: isub
      // 022: iload 2
      // 023: bipush -1
      // 024: ixor
      // 025: ixor
      // 026: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 029: iload 2
      // 02a: iand
      // 02b: isub
      // 02c: if_icmpge 09a
      // 02f: iload 3
      // 030: sipush 11707
      // 033: ldc2_w 7400189839086557163
      // 036: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 039: sipush 25948
      // 03c: ldc2_w 505666358566969175
      // 03f: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 042: iushr
      // 043: sipush 11681
      // 046: ldc2_w 4834520809793001442
      // 049: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 04c: sipush 19302
      // 04f: ldc2_w 2900505249941385527
      // 052: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 055: ishl
      // 056: ior
      // 057: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 05a: iload 2
      // 05b: ixor
      // 05c: sipush 2078
      // 05f: ldc2_w 6252501176703988336
      // 062: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 065: iand
      // 066: bipush 2
      // 067: ishl
      // 068: isub
      // 069: iload 2
      // 06a: ixor
      // 06b: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06e: iload 2
      // 06f: ixor
      // 070: sipush 2078
      // 073: ldc2_w 6252501176703988336
      // 076: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 079: iand
      // 07a: bipush 1
      // 07b: ishl
      // 07c: isub
      // 07d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 080: ixor
      // 081: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 084: iload 2
      // 085: ixor
      // 086: sipush 2078
      // 089: ldc2_w 6252501176703988336
      // 08c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 08f: iand
      // 090: isub
      // 091: ldc2_w 5057320190519937
      // 094: invokedynamic Ê (IIJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: istore 3
      // 09a: aload 0
      // 09b: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm I
      // 09e: bipush -1
      // 09f: if_icmpeq 0e0
      // 0a2: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a5: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0a8: ldc2_w 5884095719019263
      // 0ab: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/entity/player/PlayerInventory; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 0
      // 0b1: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm I
      // 0b4: ldc2_w 3368525393249904
      // 0b7: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 1
      // 0bd: ldc2_w 6287668014180113
      // 0c0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifeq 0e0
      // 0c8: goto 0cf
      // 0cb: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ce: athrow
      // 0cf: iload 3
      // 0d0: bipush -1
      // 0d1: if_icmpeq 0e0
      // 0d4: goto 0db
      // 0d7: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm I
      // 0df: istore 3
      // 0e0: iload 3
      // 0e1: bipush -1
      // 0e2: if_icmpne 0ea
      // 0e5: return
      // 0e6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0e9: athrow
      // 0ea: iload 3
      // 0eb: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0ee: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0f1: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 0f4: getfield net/minecraft/screen/ScreenHandler.field_7761 Lnet/minecraft/util/collection/DefaultedList;
      // 0f7: ldc2_w 4916872066825415
      // 0fa: invokedynamic X (Ljava/lang/Object;J)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: if_icmplt 107
      // 102: return
      // 103: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 106: athrow
      // 107: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 10a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 10d: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 110: iload 3
      // 111: ldc2_w 7339053096489898
      // 114: invokedynamic X (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w 6172689761231044
      // 11c: invokedynamic X (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: astore 4
      // 123: aload 4
      // 125: getstatic net/minecraft/component/DataComponentTypes.field_50075 Lnet/minecraft/component/ComponentType;
      // 128: ldc2_w 3393451750583187
      // 12b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ifeq 146
      // 133: aload 0
      // 134: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$G4OaaZJxxbhkLqmWKAFDnAaVu8eHQiA4eMPQqSjZZFwCvex5eQuYGu1dfjWJaRBU1dYT0OyHEYYywS771cKTr6bN1NhD4zhVO Z
      // 137: ifne 146
      // 13a: goto 141
      // 13d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 140: athrow
      // 141: return
      // 142: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 145: athrow
      // 146: aload 0
      // 147: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$w0vjD2dXoj8grY5cDgXDVtcIoWhK1BWNUfBH7AJHP0vdxp6NEAgOidr9RTiEen1GNhzjhBGeepSfMVgW1Y3Cvd9JyZCRih7wk Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 14a: aload 0
      // 14b: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$8PUyEmC94jwK90Krm0AK7ejfdazSnC5dMqcF6yzRMlk2675k01pBV4GDG4JYJqyovoUvo4yd1rzG80p5yN9jNoYZ2gC7WYbhy Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 14e: ldc2_w 6783417834545991
      // 151: invokedynamic X (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: checkcast java/lang/Integer
      // 159: ldc2_w 5580704795072868
      // 15c: invokedynamic X (Ljava/lang/Object;J)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: i2l
      // 162: sipush 19665
      // 165: ldc2_w 6541329098239145623
      // 168: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 16b: iload 2
      // 16c: bipush 4
      // 16d: iushr
      // 16e: ixor
      // 16f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 172: bipush -1
      // 173: ixor
      // 174: bipush 2
      // 175: ishl
      // 176: isub
      // 177: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 17a: iload 2
      // 17b: iand
      // 17c: ixor
      // 17d: ldc2_w 6959444539290341
      // 180: invokedynamic X (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ifeq 302
      // 188: aload 0
      // 189: getfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$OEXs3DdWDmrde0Vd6TGYCxERYY9yzYpXBYDWKwp5W5934kRgT53QDMJYOYWmeCy34mykuho6RUew5lb0rREwwAxdzVBHN009O Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 18c: sipush 17594
      // 18f: ldc2_w 1480391221044914749
      // 192: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.c (IJ)J
      // 195: sipush 24914
      // 198: ldc2_w 6044790119944149772
      // 19b: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 19e: iload 2
      // 19f: bipush -1
      // 1a0: ixor
      // 1a1: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1a4: iand
      // 1a5: iadd
      // 1a6: iload 2
      // 1a7: bipush 3
      // 1a8: iushr
      // 1a9: ixor
      // 1aa: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1ad: bipush 2
      // 1ae: ishl
      // 1af: isub
      // 1b0: ldc2_w 7398324201069842
      // 1b3: invokedynamic X (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ifeq 302
      // 1bb: goto 1c2
      // 1be: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c1: athrow
      // 1c2: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 1c5: bipush 1
      // 1c6: sipush 24180
      // 1c9: ldc2_w 5125121078441403490
      // 1cc: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1cf: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1d2: iload 2
      // 1d3: isub
      // 1d4: iadd
      // 1d5: sipush 28609
      // 1d8: ldc2_w 7545638566985127317
      // 1db: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1de: iushr
      // 1df: sipush 24535
      // 1e2: ldc2_w 4458491241767790005
      // 1e5: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1e8: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1eb: iload 2
      // 1ec: isub
      // 1ed: iadd
      // 1ee: sipush 18936
      // 1f1: ldc2_w 4610879744992113636
      // 1f4: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 1f7: ishl
      // 1f8: ior
      // 1f9: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1fc: iload 2
      // 1fd: iadd
      // 1fe: ixor
      // 1ff: iload 2
      // 200: isub
      // 201: ldc2_w 4761542209854031
      // 204: invokedynamic Ê (IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 20c: ixor
      // 20d: ldc2_w 5777716323518812
      // 210: invokedynamic X (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: iload 3
      // 216: aload 0
      // 217: sipush 16820
      // 21a: ldc2_w 1126060930987555789
      // 21d: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 220: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 223: iload 2
      // 224: isub
      // 225: iadd
      // 226: sipush 29796
      // 229: ldc2_w 1931266386819993191
      // 22c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 22f: iushr
      // 230: sipush 12857
      // 233: ldc2_w 6892033849991235674
      // 236: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 239: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23c: iload 2
      // 23d: isub
      // 23e: iadd
      // 23f: sipush 31859
      // 242: ldc2_w 858823520586516004
      // 245: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 248: ishl
      // 249: ior
      // 24a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 24d: iload 2
      // 24e: iadd
      // 24f: ixor
      // 250: iload 2
      // 251: isub
      // 252: ldc2_w 4761542209854031
      // 255: invokedynamic Ê (IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 25d: ixor
      // 25e: ldc2_w 3848925437604659
      // 261: invokedynamic X (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: sipush 12706
      // 269: ldc2_w 3122710704311405543
      // 26c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 26f: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 272: iload 2
      // 273: bipush -1
      // 274: ixor
      // 275: iand
      // 276: isub
      // 277: iload 2
      // 278: bipush -1
      // 279: ixor
      // 27a: ixor
      // 27b: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27e: iload 2
      // 27f: iand
      // 280: isub
      // 281: ldc2_w 3736558880733308
      // 284: invokedynamic Ê (IIIJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$O6PjRJnazFvA6It417U3kgkqo41IiKDML5gif18D4nDsNZRVjOzjtEBGMidl60rHENbWnq9OazfZjvm2V03B1nLXV9L6HKoE6 Lme/mioclient/m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o;
      // 28c: bipush 0
      // 28d: sipush 8586
      // 290: ldc2_w 6527895753830636503
      // 293: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 296: sipush 25948
      // 299: ldc2_w 505666358566969175
      // 29c: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 29f: iushr
      // 2a0: sipush 28730
      // 2a3: ldc2_w 4947170563360442963
      // 2a6: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2a9: sipush 19302
      // 2ac: ldc2_w 2900505249941385527
      // 2af: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2b2: ishl
      // 2b3: ior
      // 2b4: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2b7: iload 2
      // 2b8: ixor
      // 2b9: sipush 2078
      // 2bc: ldc2_w 6252501176703988336
      // 2bf: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2c2: iand
      // 2c3: bipush 2
      // 2c4: ishl
      // 2c5: isub
      // 2c6: iload 2
      // 2c7: ixor
      // 2c8: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2cb: iload 2
      // 2cc: ixor
      // 2cd: sipush 2078
      // 2d0: ldc2_w 6252501176703988336
      // 2d3: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2d6: iand
      // 2d7: bipush 1
      // 2d8: ishl
      // 2d9: isub
      // 2da: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2dd: ixor
      // 2de: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e1: iload 2
      // 2e2: ixor
      // 2e3: sipush 2078
      // 2e6: ldc2_w 6252501176703988336
      // 2e9: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.b (IJ)I
      // 2ec: iand
      // 2ed: isub
      // 2ee: ldc2_w 5777716323518812
      // 2f1: invokedynamic X (Ljava/lang/Object;ZIJ)V bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: aload 0
      // 2f7: iload 3
      // 2f8: putfield me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm I
      // 2fb: goto 302
      // 2fe: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 301: athrow
      // 302: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 305: getfield net/minecraft/client/MinecraftClient.field_1690 Lnet/minecraft/client/option/GameOptions;
      // 308: getfield net/minecraft/client/option/GameOptions.field_1904 Lnet/minecraft/client/option/KeyBinding;
      // 30b: ldc2_w 5096919155224332
      // 30e: invokedynamic Ê (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: ifeq 34c
      // 316: aload 4
      // 318: getstatic net/minecraft/component/DataComponentTypes.field_50075 Lnet/minecraft/component/ComponentType;
      // 31b: ldc2_w 3393451750583187
      // 31e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ifeq 34c
      // 326: goto 32d
      // 329: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32c: athrow
      // 32d: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 330: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 333: getstatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 336: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 339: getstatic net/minecraft/util/Hand.field_5810 Lnet/minecraft/util/Hand;
      // 33c: ldc2_w 7176423085586459
      // 33f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: pop
      // 345: goto 34c
      // 348: invokestatic me/mioclient/m$$N8QtWlvqAjF9b7bkNJpqPjgkZnrIeWCho0lqPqhgYZb8rEQsVzK13JA6s2fFjtEETYNENiRvklcfrING5GC1AvX4sMNT5zE0k.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34b: athrow
      // 34c: return
   }

   public static String m$$Ls1j6PfRHqHdbyRolJoUYtzALUywhjVAIlSUPorubujRMaH3Q1dP3mzelwe4PyoxpoXdPmlcP57hhAJOMjYNeJoVcSJ3M283I(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{118, -21, -32, -127, -79, 98, 81, -19, -107};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void onEnable() {
      this.m$$QLUxUaO2nuH3TgWIo5Zmj32nYz37YxqZsJOrnRFa1uJomlYBl1wGCqXKfs9IZ5sBNboIiM0yCOkdH49k1GOXmShlwafE6Dcbm = -1;
   }
}
