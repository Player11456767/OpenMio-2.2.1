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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import me.mioclient.m..1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
import me.mioclient.m..MqLjafIKMyJaSxy4ePmc2rWTNGcyn6uWYGj89Q59hoj3knz8iWmAiboOpyOTgr46f2ArFg5olF6iRlQcNeV3EsjwEeBqVsyK5;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..uSNicg0NJYEcMsWa7gfqPBgwvhw7goEYx6X2ubP85hALvWhClAy6Hi2fdwMBzk36lwLQI71zRrpMFbIBJqMRDw809N0CQ6kgz;
import me.mioclient.m..vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..DLEjZxfWMFQ7X7wBivstINmdj9C5GZxZqcsA7tMsEfz7mvFPbhKVRIxnjvwb6yw8CIBeeAHWNEy9ueNaHmIGvJZ0O7xMaM2Mo.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.InvalidIdentifierException;

public class m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public static IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$XAw1smIUGuQImRNkC2RNVtq8YDyE48MCzxaMoimOeM1VZBLr2qjIOdx5A3OxVT0f567pIH4Uk3pqF8dN2rUX3vT894yfb5qCT;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ac9gz9a5znb9YumqogkiTJwmtGXGdJLXwkCHFa3g2bRXcupMF93llsNhxeePxBnrEoEBLilBfeLoH9mhs3f438Q39toVSz9S5;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$LmEcBecltDYYg4HDsUzc5lf46BhjwZpnOigwgAMnvLBrjeFoVPGKt0SFXl0ilsbNbceIbMoqo4fnCmK1BMgDfSv9DlRnMDl8k;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$bqPTCHil6dArfTT3k6u37bIY0su1x3plE8gT6AjbCmt97UyvPnmKM6etSzHpawtHoyaxyS1MOd8evWfYDP7yTnPit8sjRhUKj;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$lWZWTdYzrXwKlQzs9liBxt2yx8cXqIZgja9q71lwBfA1GRVAAyfcjr29MSlhPNeYvStYRnb59Ro4LismqDGKtVMmZsHe9J0L5;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$JjR8ugdAjAuppoG5miiy8eNWxDPPBoEvjLb5SmJfnroEx0SnprlUMPO6cWyADZv7naDCCGIDvpcnGMPj292vJzeJs4nbIf5bZ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Sf9LOWlcOGcAkZEQlv8rNjXX6zyMpTVi5KSegjvqrfuz5duiPmMzigU5gJK3ivAw0INEBXDTKtLzFkgWIS9N6vrGi85ncPiSs;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$NEjCFF9neVA29W8dJpnOoToGzcnFwFFhc5mElxrmSgfP16Ic9sqkiwIVL9sWzWBsAfBrjrMfto2ZQMosUwCDvPQDjRv6pM3bM;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$nVlfbHHcNvN9mwNh9YCeE9j9lRNlKAVD4Iujq0TY7HLo1rZPr8V61kifHZXXLCs1VBatxBMa6svbiaISXJL1B1vGnSFpWHC9p;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$4yKtWaUb8OGTTBIS2EdMnD7hDgyy3tbysqQBWvaaFGKqrvixm4WIRdePph6WnsN39SICzuEZ9gXhKu2ilG6ERL14nc8zPptTd;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$LS210jJrLvRpFNIomn6zk7yXtP9CwEfMTgb85bIqAFZJSAuxuYQG2wdH4W5eUgq6mrUgbQR66tV0XjogwwrGhK8fY1O4YvrUr;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$xMHS4CN3Es5AQw0HRyQp7zIYc2ppTIehAuoyWqQqv3bIikqehXzm32Cenno7ya9mbWRVsozpz4HjL2dubalW8PUgTdFOV8DDq;
   public final List m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$bxmWd09RVq1zNmfBkCXWNZX3YwN298StzJ25EO0o3l3caYv6vxy91v7bPcROgd4H14RfNWpvTVUuKCNsO5oWU17ZPfA9TvGTb;
   public final XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz m$$MPcgZjk023QEKrX8HJZhowh1X5rHZsrSEGkRpugzAxOrnRY89ZAzQ3vajQ1xpzT16dofi6R6dZC7rgFE7HQsmLKmEUIfcjPZ9;
   public vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc m$$YyuI8cq6JhuKMWf3G2DwVShBHGYodZHI03wrwCZLST5ZMg9aC4zfH0eSnkwb7oxFLd6vAFWZum5xxYnDmDFLVGxCj249ZWI00;
   public boolean m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x;
   public Slot m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[112];
   public static final String[] n = new String[112];

   public m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi() {
      super(
         c(696, 9561),
         c(699, -12802),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$mC9dizgP2qnRzt8OpjfIEHi7UR3wfB0aIyaDlWvhi8fpy1j3kA5HSRQIBEOBebgPNgLRvwv6fVWHqImOrWGbM1qAZGqoeObmJ,
         new String[]{c(698, 21313)}
      );
      f<"á">(this, 4251261540316083L);
      this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g = f<"á">(new ArrayList(), 4781821430733243L);
      this.m$$bxmWd09RVq1zNmfBkCXWNZX3YwN298StzJ25EO0o3l3caYv6vxy91v7bPcROgd4H14RfNWpvTVUuKCNsO5oWU17ZPfA9TvGTb = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      this.m$$MPcgZjk023QEKrX8HJZhowh1X5rHZsrSEGkRpugzAxOrnRY89ZAzQ3vajQ1xpzT16dofi6R6dZC7rgFE7HQsmLKmEUIfcjPZ9 = new XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz();
      mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 var10000 = this.m$$nVlfbHHcNvN9mwNh9YCeE9j9lRNlKAVD4Iujq0TY7HLo1rZPr8V61kifHZXXLCs1VBatxBMa6svbiaISXJL1B1vGnSFpWHC9p;
      List var10001 = this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g;
      f<"á">(this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g, 4362408315383348L);
      f<"Þ">(
         var10000,
         var10001::clear,
         (
               (
                           (b(28342, 2093906378826612040L) >>> b(20099, 6692926617386540338L) | b(7633, 4597432588849516107L) << b(3439, 6737075431989976784L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(21600, 3942475234448885712L)
                        )
                     >>> b(10101, 8059565832488039660L)
                  | (
                           (b(7633, 4597432588849516107L) >>> b(20099, 6692926617386540338L) | b(7633, 4597432588849516107L) << b(3439, 6737075431989976784L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(21600, 3942475234448885712L)
                        )
                     << b(10770, 765739056948492677L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> b(17619, 4047697617706145603L),
         4405819635425440L
      );
      f<"Þ">(
         this.m$$LmEcBecltDYYg4HDsUzc5lf46BhjwZpnOigwgAMnvLBrjeFoVPGKt0SFXl0ilsbNbceIbMoqo4fnCmK1BMgDfSv9DlRnMDl8k,
         (Predicate<vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc>)var1 -> {
            try {
               if (!f<"Þ">(
                  (Boolean)f<"Þ">(this.m$$NEjCFF9neVA29W8dJpnOoToGzcnFwFFhc5mElxrmSgfP16Ic9sqkiwIVL9sWzWBsAfBrjrMfto2ZQMosUwCDvPQDjRv6pM3bM, 7405560795712704L),
                  7643166072726508L
               )) {
                  return true;
               }
            } catch (InvalidIdentifierException var2) {
               throw a(var2);
            }

            return false;
         },
         b(12623, 5886059105226040011L)
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(21600, 3942475234448885712L)
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(1713, 4368165924135048506L)
                     & b(21600, 3942475234448885712L)
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         7168763313559953L
      );
      f<"Þ">(
         ScreenEvents.AFTER_INIT,
         new MqLjafIKMyJaSxy4ePmc2rWTNGcyn6uWYGj89Q59hoj3knz8iWmAiboOpyOTgr46f2ArFg5olF6iRlQcNeV3EsjwEeBqVsyK5(this),
         4078887501515764L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"CCmPryirKfU3byEPeD4M",749371567>())
         .length();
      char var17 = 7;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label81: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var39 = 99;
            var10002 = var10003;
            int var27 = var10004;
            byte var45;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var45 = 99;
               var10006 = var22;
            } else {
               var39 = 99;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label81;
               }

               var10005 = var10003;
               var45 = 99;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var45 ^ switch (var22 % 7) {
                  case 0 -> 67;
                  case 1 -> 93;
                  case 2 -> 105;
                  case 3 -> 99;
                  case 4 -> 1;
                  case 5 -> 12;
                  default -> 30;
               });
               var22++;
               if (var39 == 0) {
                  var10006 = var39;
                  var10005 = var10002;
                  var45 = var39;
               } else {
                  if (var27 <= var22) {
                     break;
                  }

                  var10005 = var10002;
                  var45 = var39;
                  var10006 = var22;
               }
            }
         }

         String var41 = new String(var10002).intern();
         int var29 = -1;
         var21[var19++] = var41;
         if ((var16 += var17) >= var20) {
            e = var21;
            f = new String[3];
            long var8 = 3991108083974966987L;
            long[] var14 = new long[83];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"A7hEjsAPy39mNdgUqwoa",392377313>())
               .length();
            byte var10 = 0;

            label65:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"8q4Wy7iSqdgCiY40CBCo",1132955598>()
                  );
               long[] var10000 = var14;
               var29 = var11++;
               long var37 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var42 = -1;

               while (true) {
                  long var50 = var37 ^ var8;
                  switch (var42) {
                     case 0:
                        var10000[var29] = var50;
                        if (var10 >= var13) {
                           g = var14;
                           h = new Integer[83];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              16526, 360847996905018209L
                           );
                           long var0 = 3316005113411597499L;
                           long[] var6 = new long[3];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"bU4L5ZR2uI6sczhpQr3a",539951866>())
                              .length();
                           byte var2 = 0;

                           do {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"Cqx3GcDtfIOeqkQJUndU",75164039>()
                                 );
                              var33 = var3++;
                              var50 = (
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
                              byte var44 = -1;
                              var6[var33] = var50;
                           } while (var2 < var5);

                           i = var6;
                           j = new Long[3];

                           label49: {
                              try {
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"á">(
                                    c(30437, 5183763173230933581L), 7521668547069454L
                                 );
                                 if (!f<"Þ">(
                                    m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.class,
                                    5251519939679365L
                                 )) {
                                    var26 = true;
                                    break label49;
                                 }
                              } catch (InvalidIdentifierException var23) {
                                 throw a(var23);
                              }

                              var26 = false;
                           }

                           m$$938hKUBT2BckLeRJnQqp66Sk1RDTAmjeUedimgVBKngm3AMyqHbjgAa3lRwLGO6BmpTRNtfqdEJTbnpiyDC4May6qp8TPv2ZS = var26;
                           m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO = (IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                              .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                 IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF.class
                              );
                           return;
                        }
                        break;
                     default:
                        var10000[var29] = var50;
                        if (var10 < var13) {
                           continue label65;
                        }

                        var13 = (var12 = (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"EkeUzFtsYq2mR9G01mcU",1043131334>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7<"oD6o4zk9r1mnmpOARQTS",677111741>()
                     );
                  var10000 = var14;
                  var29 = var11++;
                  var37 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var42 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5053;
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
               var21 = v(956456651171979L);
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
               var21 = v(956456651171979L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 168) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ 698) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 149;
            case 1 -> 155;
            case 2 -> 200;
            case 3 -> 241;
            case 4 -> 193;
            case 5 -> 145;
            case 6 -> 201;
            case 7 -> 9;
            case 8 -> 63;
            case 9 -> 54;
            case 10 -> 222;
            case 11 -> 14;
            case 12 -> 129;
            case 13 -> 113;
            case 14 -> 146;
            case 15 -> 142;
            case 16 -> 243;
            case 17 -> 118;
            case 18 -> 154;
            case 19 -> 139;
            case 20 -> 72;
            case 21 -> 75;
            case 22 -> 216;
            case 23 -> 86;
            case 24 -> 15;
            case 25 -> 127;
            case 26 -> 215;
            case 27 -> 69;
            case 28 -> 213;
            case 29 -> 108;
            case 30 -> 225;
            case 31 -> 159;
            case 32 -> 197;
            case 33 -> 186;
            case 34 -> 28;
            case 35 -> 229;
            case 36 -> 29;
            case 37 -> 83;
            case 38 -> 85;
            case 39 -> 182;
            case 40 -> 205;
            case 41 -> 119;
            case 42 -> 147;
            case 43 -> 79;
            case 44 -> 11;
            case 45 -> 112;
            case 46 -> 40;
            case 47 -> 33;
            case 48 -> 16;
            case 49 -> 114;
            case 50 -> 181;
            case 51 -> 6;
            case 52 -> 120;
            case 53 -> 237;
            case 54 -> 89;
            case 55 -> 34;
            case 56 -> 177;
            case 57 -> 21;
            case 58 -> 192;
            case 59 -> 224;
            case 60 -> 234;
            case 61 -> 249;
            case 62 -> 157;
            case 63 -> 31;
            case 64 -> 196;
            case 65 -> 217;
            case 66 -> 97;
            case 67 -> 103;
            case 68 -> 78;
            case 69 -> 98;
            case 70 -> 124;
            case 71 -> 77;
            case 72 -> 4;
            case 73 -> 18;
            case 74 -> 10;
            case 75 -> 57;
            case 76 -> 168;
            case 77 -> 204;
            case 78 -> 165;
            case 79 -> 27;
            case 80 -> 206;
            case 81 -> 209;
            case 82 -> 44;
            case 83 -> 152;
            case 84 -> 47;
            case 85 -> 207;
            case 86 -> 65;
            case 87 -> 218;
            case 88 -> 26;
            case 89 -> 82;
            case 90 -> 60;
            case 91 -> 51;
            case 92 -> 133;
            case 93 -> 185;
            case 94 -> 170;
            case 95 -> 176;
            case 96 -> 233;
            case 97 -> 254;
            case 98 -> 211;
            case 99 -> 208;
            case 100 -> 17;
            case 101 -> 255;
            case 102 -> 239;
            case 103 -> 67;
            case 104 -> 174;
            case 105 -> 158;
            case 106 -> 5;
            case 107 -> 148;
            case 108 -> 195;
            case 109 -> 88;
            case 110 -> 247;
            case 111 -> 73;
            case 112 -> 76;
            case 113 -> 151;
            case 114 -> 42;
            case 115 -> 228;
            case 116 -> 246;
            case 117 -> 253;
            case 118 -> 36;
            case 119 -> 163;
            case 120 -> 38;
            case 121 -> 219;
            case 122 -> 102;
            case 123 -> 189;
            case 124 -> 107;
            case 125 -> 99;
            case 126 -> 12;
            case 127 -> 164;
            case 128 -> 111;
            case 129 -> 46;
            case 130 -> 117;
            case 131 -> 227;
            case 132 -> 179;
            case 133 -> 198;
            case 134 -> 191;
            case 135 -> 13;
            case 136 -> 123;
            case 137 -> 248;
            case 138 -> 214;
            case 139 -> 95;
            case 140 -> 71;
            case 141 -> 183;
            case 142 -> 175;
            case 143 -> 59;
            case 144 -> 35;
            case 145 -> 64;
            case 146 -> 251;
            case 147 -> 58;
            case 148 -> 50;
            case 149 -> 231;
            case 150 -> 94;
            case 151 -> 122;
            case 152 -> 116;
            case 153 -> 252;
            case 154 -> 30;
            case 155 -> 187;
            case 156 -> 93;
            case 157 -> 7;
            case 158 -> 235;
            case 159 -> 138;
            case 160 -> 171;
            case 161 -> 126;
            case 162 -> 184;
            case 163 -> 244;
            case 164 -> 56;
            case 165 -> 45;
            case 166 -> 23;
            case 167 -> 2;
            case 168 -> 137;
            case 169 -> 8;
            case 170 -> 144;
            case 171 -> 212;
            case 172 -> 169;
            case 173 -> 39;
            case 174 -> 115;
            case 175 -> 101;
            case 176 -> 167;
            case 177 -> 172;
            case 178 -> 53;
            case 179 -> 162;
            case 180 -> 245;
            case 181 -> 210;
            case 182 -> 132;
            case 183 -> 136;
            case 184 -> 226;
            case 185 -> 161;
            case 186 -> 48;
            case 187 -> 223;
            case 188 -> 70;
            case 189 -> 100;
            case 190 -> 178;
            case 191 -> 250;
            case 192 -> 19;
            case 193 -> 236;
            case 194 -> 242;
            case 195 -> 230;
            case 196 -> 66;
            case 197 -> 22;
            case 198 -> 238;
            case 199 -> 106;
            case 200 -> 180;
            case 201 -> 1;
            case 202 -> 0;
            case 203 -> 121;
            case 204 -> 55;
            case 205 -> 190;
            case 206 -> 203;
            case 207 -> 90;
            case 208 -> 96;
            case 209 -> 37;
            case 210 -> 49;
            case 211 -> 91;
            case 212 -> 68;
            case 213 -> 134;
            case 214 -> 20;
            case 215 -> 125;
            case 216 -> 150;
            case 217 -> 87;
            case 218 -> 166;
            case 219 -> 232;
            case 220 -> 62;
            case 221 -> 153;
            case 222 -> 202;
            case 223 -> 135;
            case 224 -> 140;
            case 225 -> 92;
            case 226 -> 104;
            case 227 -> 173;
            case 228 -> 41;
            case 229 -> 221;
            case 230 -> 25;
            case 231 -> 199;
            case 232 -> 43;
            case 233 -> 194;
            case 234 -> 130;
            case 235 -> 61;
            case 236 -> 109;
            case 237 -> 220;
            case 238 -> 3;
            case 239 -> 80;
            case 240 -> 24;
            case 241 -> 32;
            case 242 -> 110;
            case 243 -> 188;
            case 244 -> 128;
            case 245 -> 131;
            case 246 -> 52;
            case 247 -> 240;
            case 248 -> 81;
            case 249 -> 156;
            case 250 -> 74;
            case 251 -> 105;
            case 252 -> 84;
            case 253 -> 141;
            case 254 -> 160;
            default -> 143;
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
         if (var6 != 'Q' && var6 != 202 && var6 != 201 && var6 != 203) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 222) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 225) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'Q') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 202) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 201) {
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
            "me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void f() {
      m[0] = "c~\u0003Z\u0002;mwDR\u0005  v\t\u0013\u0003\u001ekqd~\u0012g>p\u0014S\u001d\u001d\u007fyYB9l\u007fc^g3\u0019C#\u001cM9=;Kl\u0001;\u0016@*{~Y V,\u0014\u0002S;_qI` 2EA_O\u0003\u0017B_LfS>A\"}U?'JCuu^\u0013}QJC'8<|fU)\u0017`}Z{-";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = boolean.class;
      n[2] = "java/lang/Boolean";
      m[3] = "Z\u0013o\u000e\u0005$Q\u001c~Ab&D\u0017~\nY";
      m[4] = "Y,{\u000e~]W%<\u0006yF\u001a$qG_T\u0003\u0013%\u0004aCL+\u00102.EL\u000e\u0002:OY\u007f\"d\u0000%\u0007c.\u001e\u000fXhS(\u0018RFz\f|\u0007\u001b u`?\u0005\u001aS\u0007\u00000m\u0014_\u0001s:90ysn>#\t'eR\u00024-[PD\u001a\u001f\rme~%=9P\u0003[\u0004\u0011R}}X\b`\u0012~";
      m[5] = "7>}WrR7>j\u000b~]-uj\u0015~H*\u00048N,\u000e";
      m[6] = "\u007f\u0016\u0011Q1\u001b\u007f\u0016\u0006\r=\u0014e]\u0006\u0013=\u0001b,THeK";
      m[7] = void.class;
      n[7] = "java/lang/Void";
      m[8] = "\u0016c4e\rY\bk.*jX\u0019p#pL^";
      m[9] = ",\"=B\u0003\u0006\"+zJ\u0004\u001do*7\u000b\u0006\u0001&6]C^\u0000u*Kd\u0003;;/~G\u000b((s#x.11\u001ewd3\";(`i\u0019\b\u001b7Jl;#\u001b\u0011D_'\u0001.4jN\u0006\\4\u000f+f\r\\\u000f\u0014\"N\u0019%,\u0013Zg\u000f\u001e,\u0011Tl+\u0004;sdn\u001c0.2e|\u0005 3vj\u001b\u001c";
      m[10] = "/\u0004\u0012w]\u000b/\u0004\u0005+Q\u00045O\u00055Q\u00112>Pj\u0006";
      m[11] = "}KR;;v}KEg7yg\u0000Ey7l`q\u0017\"g,";
      m[12] = "\u001fK\t-rk\u001fK\u001eq~d\u0005\u0000\u001eo~q\u0002qL5*5";
      m[13] = "ilhd6>bcy+W0ih}q";
      m[14] = "$\u0003\u0003Eg\u007f*\nDM`dg\u000b\t\fcw#QAgIz+\b}CiU\u0004\u0007Oik|\u0001\u0012|`f|\u00075fE:b\u000bQHX^\u007f.\fkNcx*\"~Y;T&\u000e\u001b~])q\"C{6z>2X\u001fh!pWiGG$<P_Lfc:\u001e\\PZv<$cYVi\u0000\u0005Dn;";
      m[15] = "%%\"g\u0012m;-8(pq<0";
      m[16] = "\u000b?X\u0015^>\u000b?OIR1\u0011tOWR$\u0016\u0005\u001d\f\u0003d";
      m[17] = "??N\u007fQ\u001116\twV\n|7D6`\u0004 \u0002\"cs/#\u0014RXVN\u0015\u0014&qV\u0017\u001a;\u000f*HN!82~[)!\u000fQb\f?\u0004\n*Pu4%\u000b\u0007b_7\u0000\u0013.}S\f%\b\u000eWh= \u0019RfN\u0012\u001b\r\u000eAk4e\u0017)+hKg\bX`o\f\u001a\u0010\u0002{\u000f\u001784\u0011AB";
      m[18] = "\u0018curt8\u0013ld=\u00198\u0013qp";
      m[19] = "\u0013=s{$2\u001d44s#)P5y2,\f+*3^*\fJ\bh{\u00183\u00160\u0004q:/;*\u0018L\u0004+6a\u0019Z$\nN\n/C$n\b\u0013kl+\u000bM\u0012\r$\u000f8J\u000bmL\u0005\u001b\u0011\u000fnS&\u0011+\u00119q\f\u001c,-- \u001a5\u0017\u0016,e\u001f\u0012\u001fj?b \t\u001b`%gy,\u0016l,^ ";
      m[20] = long.class;
      n[20] = "java/lang/Long";
      m[21] = "nAAeBdeNP*.gkLRe\u0002";
      m[22] = "eM\u0016\u000f<p{E\f@A`{";
      m[23] = "Y[O\u0016/\u0003RT^YR\u001bASW\u0010";
      m[24] = "tyOc\u001f'jqU,}=}yUg";
      m[25] = "VZu#*4XS2+-/\u0015R\u007fjt!rW\u0013v3\u001fvs\u000e?::\u0002\n/#\u001a\tBN:\u0000s.uE3xq?AX\u0002\rqio|-z:\u0013BL>x\f-V~\u0002,\u0013\u0016U\u0007\u001f+\u0006n^j\nv1\u001e||\u0011\u0016&+Su\u001a#,0u\u000b\u0012!pbyn\u0019\u0002\u000f\u0018H\\6x0";
      m[26] = "\u007f?iqT=q6.yS&<7c8XdH\u000f(-Z\u001dD(6}l%Xi*HXj{.prj'k\u001d\u0005e\u000f%D9-pP1f.%*_&y\u001etIJ\" i\fxs\u0010K\u001b\u0013zZ=Xh\fX\u000b\u0006@\u000b$Mm\nt\u0018\u007fZI _+\u0015Sk'g6.pW\u0016y<\u0002pw";
      m[27] = "vc\u00031\u001e\u0018xjD9\u0019\u00035k\tx>\u0007PBJ\u0010BGC3W.\u0016Gjby&\u0007\u001eQvKk\u0015BJD`e\u0016\u0012-Nim;\u0016a6\\=ADMvA33.lb`\u000b2$IuU\n\u001a\u0000.l\u0018/!\u0019Awzm!\u0011r>w)E!Ll~\u0016;\u0000KDW9\"C#5\u001e71";
      m[28] = "\u001fly&C3\u0011e>.D(\\dso\\*@d8\fb1\u0004ho>Y;Dp\u00123h\u001a6>ayH*\u0014p6,L$\u00168\u000e\u0011^/39;$f\u0016\u0000_\u0000-`\u001f+F.\txdB~b)]\u001d&FcyY\u0006\u0004:&z\u001a6\u000b`5\u0018_o\u0004<\u0018\u0013I\u000fKp/=e\u0014\u0011A0\u0019I";
      m[29] = "\u000f\u001b\u001d\u0003\u0016t\u0011\u0013\u0007Lu`\u0015";
      m[30] = "q_Fk\u000bDoW\\$hPk\u001audQCb";
      m[31] = "n\u000f\r3ms`\u0006J;jh-\u0007\u0007z^sv\u0003v\u0018od2\u0012[8t^@\u001cv\tL(L\u000e{<7my[\u00151cxW'g:i/7\u0000q:HSk\u0018A\nWdY0W;eXS\u001f\u0012\u0016|*50v+~yG\u001bh\u001cCfa>s&M.M+@,if5#n\u0018UkR\u001eB\u0019I";
      m[32] = "\u0012;-X\u001b<\u0012;:\u0004\u00173\bp:\u001a\u0017&\u000f\u0001hAOg";
      m[33] = "R3y\r+kR3nQ'dHxnO'qO\t9\u0014p";
      m[34] = "4\rgXrU4\rp\u0004~Z.Fp\u001a~O)7!C)\r";
      m[35] = "\t{\u001d\u001a+y\u0007rZ\u0012,bJs\u0017S' >K\\F%Y2lB\u0016\u0013a.-^#'.\rj\u0004\u0019\u0015c\u001dYq\u000epa2}Y\u001b/u\u0010jQA b\u000fZ\u0000\"5fV-x\u0013\fT=_g\u0011%y.,x3tB6OP&\u0012N\u0002\\\u000b16d)oa8\u0014c\u0011rZ\u001b(R\u000fxv\u001b\b2\t:\u0017\r7o\u0003[kD\u0010o#j\u0000!.g3-\u000b\u0019*{\u0013&g45w\u0015/q\u0012+Y\u001dRrD( <_Q\u0001\u001a_\u000b{pD\f$<&D\"zz\u0000xj\u0004r|RtD\u0010pB\u000elRD\u000eN\u0001)D\"\u0018Z![R\r3eRppG\u001a.3'uO";
      m[36] = "WVf\u0004\f\u001fWVqX\u0000\u0010M\u001dqF\u0000\u0005Jl+\u0019SE";
      m[37] = "\u007fs\u0019hKcqz^`Lx<{\u0013!Ky|rr<xI].NoWCK'mlTDygTDQ9@WP5UZ~z\\SC8SYsk[JcpsNO8{\"V7UCyPchDOd'\u007fsjE\"_fB@}Y^c=FX#`nLZoEppf\u0010AG.]n\u0013";
      m[38] = "@\u0010\u000e+\u001am@\u0010\u0019w\u0016bZ[\u0019i\u0016w]*K2G3";
      m[39] = "\u001aie\u0017\\\"\u0014`\"\u001f[9Yao^x+%X\u0004\u0012w5\rn\"Kv\n>i!\r~>Gn;\u001es=\u001d5\u000f8{\"\u0018v2\u0015Z~><x;C(0]!O}y\u000fY\u0013?`t\u0016H.O|\u0002\r?#9w\u0005Gv$2Y|0H\u000f#w\u00041Cy+B>:d:)w\nA|};t";
      m[40] = "m\u0004V8y`s\fLw1`i\u0006T08{)5R<3|d\u0004T<";
      m[41] = "/R1{\r\u0019![vs\n\u0002lZ;2\u0011%\f^|qT8\bnZu)\u0005\u0015V(q\u0002\u0007\u0012uxa\u0012\u001e5\u0000xy!/:\u0001G$\u0011\u0014\u0012\u000f*~%:4`wU\b7;\u0001W\u007fV\u0010&@RT\u001e\u001dq\u0001sa('\u000b\u0000.l6\u00042zYt-4\bFRD \u0001z\u0007&XT5\u0013\u0001tq\u001e";
      m[42] = ";IL*\u001d|;I[v\u0011s!\u0002[h\u0011f&s\u000b7B";
      m[43] = "\f,HS\u000bx\u0002%\u000f[\fcO$B\u001aSU\r{\u0016f5pS>Wm*[W\u000f(HW\"\r(V\\\u0018X\u0003\u001c\u000ef0'(\u000e$x\u000eS\u0002+0ZQv+1-FZe\u0014\f\u0014P\u0014 $:\u0012T2n\u0016\u0005TwVzT\u000f2\u0006#Y\t.\u0017z3q\f\u00031D#S#\u0018$w8\\&=,r\u0014";
      m[44] = "`2\u0012wK#n;U\u007fL8#:\u0018>Kxt\u0010yWI\u007f~6\b\"{\u0016_\u0010u{zta/q-C={n\u0005[Az=&Lvu'zaWrS>T&\fLR-\\5W\\J\tD\u0011U[Q:~\u0002\rQl\u0016b%nv[9x\u0015\u007f)Q(c9z^k\u0016|/{*G\u001cw\u0016D(w";
      m[45] = "\u0014\u000ecH\u00186\u0014\u000et\u0014\u00149\u000eEt\n\u0014,\t4%UBn";
      m[46] = "S6sg]_M>i(0EU;`e\u0007CV9v";
      m[47] = "\u00101#He(\u001c&>\u0005n*P26\u0004q \u001dz6\u0016jg\u001b\"2\bwg;\"2\bw";
      m[48] = "*\u001b\u0007\fsg4\u0013\u001dC\u0012p*\u001f\u0012\u0019.";
      m[49] = "\u000b\u0016_/!|\u0000\u0019N`]e\u000f\u0019H,cu";
      m[50] = "\u0012.\u001b.m$\u001c-\u001c=\u0014*\u0000#Z6h,\u0006N\u001d%tz\u0019~\u001e \u007f!|";
      m[51] = " \u00192\u0012`={^nLZ6rXl\u00126\u0004%\u00154KZj&\u0018i\u001f&bxI<ucj#Af\tk4r\u0014\fLcozNpD=>/$3\u0012 2!A`\u0010*9\u001f\u0014kO9<eI=\u0018$S\"JoH09gTh\u0014Z";
      m[52] = "FNGLKq\u001bN\u0015O5s\u0017_\u001e\u0010YAE\u0012BH5/C\u001f\u001b\u001dI'\u001dNNw";
      m[53] = "P&YV\tjM}P\u0000edXYF\u0011\bbttZ\u0003ewCpJRYj^o@n\n#G%M\u001c\u0017xNs!";
      m[54] = "}xi\\d\u0010'x?G\u001bNo>?\u0012Yg:J\fSpw2|ho+v\t@\u0002FCO8J\fPTh|{\u0019Cxs{K\"XdN\"b(|v\u00123p-Bis~U+yeU\u0004c nue\u0001+\u000fN isJ\fB*\u0016\u001e)\rEX\u0010\u0003X;p$o(h?\u007fUe/Pc\"\"\u0012\u007fw8^*L.\"R\u001b\"\u0017&x.\u0013|Fs\u0012";
      m[55] = "pJ*x$A\u007f\u000e*.\u001fM<\u001d_N^KbO*[pOS@e['\u0019N}EE!pJss|~S[Z.q}RI\n.\u007fEUv\b.rmgp\u000b_\u007frd-M~&QMHx)%fR\\HRTNqw|e|_\u0019pc(xzM[cv&tf\\\u000eW\"mF|\u000fo\u001e&\u0011,T\u007fb.O}\u0001\u0015\u007f{OoC,$gE)1";
      m[56] = "'\"\u001a\u001aQ;{2C\u0005o$//J\u0006o}+j\u001a\u0018\b +8\u0019fV\"9m\u001b_\f8\"o!_V}#9]W\b,vS\u0018\u0005\u0010\u007f|jB\u001f\u000b}F";
      m[57] = "hO1)\u001a7i\u0014j.x?u\u001e45\u0004(bqd A,$\u001bi(@?\u0018L;-E/r\t%*\u0019E";
      m[58] = "h\u0005x\u0018J\u0005sJvW;UaIDDJ:=[>@\u0007P0S?S;";
      m[59] = "W\u0010\u001e-+hB\fJ4\u001ak\u0000\\\u0006#f3`>%\u0019`0\u0010=\u001d9yQAA\u0017\u007fsdU\u000f\u0016\u0004z^I7\u0015\u0000@@N\u00024\u001d&i]\u0011\n\u000fYww:.vKDv.Oy*s]\u001e\u001f&K2\u0013\u0001O\u0014aT\u001d.9{aQh6H<[je!1xSAV\u0017=yFW\u0015,LFfnJ\t\u0004(j3NKt";
      m[60] = ".\u0014B \u0018H;\u0012\\$jv2IH\u0005\u0010j8(Hv\u001bG3(S\b\u0006L\u000e\u001fzzVb+\bP($y,9p)6b%(]?-\u0016\u001f\u0014^v\u0014\u001c?\u001fL!\u000ex>\u0002Z<$@\r4G'U\u0018y.y\u000e\u0012L\u0012\nI\u0016[k\u0006.}5+\u001a?\u000fX\u0005\u0015{?0\u007f\fTT\u001eKFG[H{\u001b\u001e-V@z\b\"z\u0004E\u007f\u0018H?\u001aB#r";
      m[61] = "3N}1^z{\tk&=\u007f.O|5Gh\u0005Qg\u0012@a'60:\u0004l\u007f\\=2\u0005\u007fC\u0007omT9)\nglG\u0005";
      m[62] = "\"G\u001bCMw0\u001f\u0015@*lgZ&\u0012\u0015S1L\u001cDHS \u0013&c\u0014P+.\tzQm\u001b0<dWg4\n>KeK\u0004F'xAi\n8)Cuy/M\u001boJNq')PQ@002tk`\u0011=\u0012LUX\u0014\u000b\u001al{f\u0014\u001aEWgttH=FWI,47Uamq6\u0018*[g!\u001d\u0004\u001b\u001ao;\u0012{\u0013\u00135.\u001c\u0007\u001bMd{vFDI4!\u001c\u0003ZNhK";
      m[63] = "^4\u000fGy\u0013\u00034]D\u0007\u0011\u000f%V\u001bk#]h\u000f@\u0007M[eS\u0016{E\u00054\u0006|";
      m[64] = "\u001d\u000eu'=\\\u0012\u0006l2TP\b\u0004u%(V\u000ei264\u0000\u0011Y13?[t";
      m[65] = "tc1JF-.cgQ9sf%3O~]!Ute\b|\tsJHRj$5vvZL\u0005LDr@k\u0003gD}vS5pa}xX&1pL@j8W0LeM-OC{\tO\u0013G1TSz\u0018WMXBz\u0014SPkRz lnxvOuXupZ/,yE\u000fHY6kj4\u0000/vl`H\bq'9\n\r\u0000*/cv\u0005^{z\t7ZZ+ crD]wJ";
      m[66] = " cv&'Quac3F\u000b?\\k$)\u000e)l\fr%\u0015z:5(?\u000ex\u0000";
      m[67] = "vk=\u0005#nfe1\u001f\u001bhxf=\u0000atoa$\rwWh{*`rtsk?\r}|j~V\t|ibi;\u0006tpw\u0000";
      m[68] = "&iQ}\u001b8`<D8g?9vR\u0003^}daU\u007fV#54?";
      m[69] = "Pr:j#}\rrhi]\u007f\u0001cc61MS.;`]\u007f\u0002|ga k\u000bs=Q";
      m[70] = "\u0003m(\u0018LXXq\"^>\u0004N%\t\"@\n)v\u001e\u000bb\u001a_S$\u0015] \\[\u0010-b&8I\u0014\u0001r\u0004\u0010I.\u0007t*\u0012Lv'l\r M/\u0015[P\u0004v\u0016]o\u0006:K\u0012\u000bU=\u0000M$_\u0006\u0011'w/_o\u001a+g2\u0001a\u001a\u000fO4VB,\u0000M,!z.\u000ff#!~\u001f\u0012g\u0004g\u0007X^l%\u001b\u000f\u0006\u000f9O\u0004\u0002\u001d\u001ej+\rY\u000e\u0001\t";
      m[71] = "(\u0012UqmEt\u001c\u0015%\fX#PJ/`jw\u0013\u0017w3=$O\u0011spBt\u0017\u0017p\f";
      m[72] = "u1\t@\fGv4\u0002\u001bi\u0011%;\u0015qX\u0019q\"U\u001bU\u0011p1i";
      m[73] = " )#Ph=z)uK\u0017c2oBn.@_\u000fg\u007fs=N\u001deBZhE{e\u0011IIN\u001ejcPfy\b&SyGg|^~\\;B,I_O\\O1Dsha$\u0006ddw9\\-goFzZ\t`jelG3T\u001fH<}|`nJhw)#\u0017y{A\u0002uDJm \u001cI..?\"&rR&ass\u0018\u0017.:{)d\u001fpk.C";
      m[74] = "2\u0018Z\u0006\u001dz>\u001d\u001aX{+4\u0005\u0007\u001c\u0016+\u0010\u0005\u001d\u000b\u0001;8\u0019\u0000=\u0007.%\u0003\u001dfB$&@\\_\u0018>=Bf";
      m[75] = "\f2\bM\u001bk\rv\u0000X&i\u001ae0\u001a\u0019VLs\nLDV],0k\u0018UV\u0011\u001fr]hf\u000f*l[bI5(CiNyy1pMlw\u0007?Ky|Rr\rgFK\f\u0018?X]EM\u000f$|gel\u0002\u0004DY]i4\fdwci%S_kq\tw+N[LQ\u000b!]mh\f\t\u000e\"\u001f5\n,\u0007^\u0017k[ymKAv] \u0000DIoHIT\u001b\u001ai\\5\\EK<6t\u0003A\u001bf\\1\u001dFG\f";
      m[76] = "%/}\n87~3*\u0005T\"n\u007fnN25,\u000b~j\u001b6|2ZSm:\u001a\u0011Woj\u001a-(Qk4)ycTo(~&\u000bWXm~(6ui88\u001b?K^1\u0017y?/\n\u001f\u0007\u00002j[\u0013'\u001c\u0018\u007fHk|\u0018cJy07\u00130Jl7\u001e\u000e0nE\u0018z\u000b(jj-y'\t|5h*{hmR5*)k\u0013\f78|i*V-#~S";
      m[77] = ")WJ]G\u0007 \fYB$\u000e,\u0017LP\u007f\u000e6kXA\u001f\u00123\u0004VB\u0018\u0001J";
      m[78] = "\u0017l\u001e?R\fJlL<,\u000eF}Gc@<\u0016>\u001c9\u0017kLpYaQ\u0017LoJz,";
      m[79] = "_MB?f2D\u001c\u001f,\u001dk\u000eZN\tT_\u0018\f\u00148^t`2B\u001d'1~7\u001f\rQ_D9f0%^\u0013'\u001e,osP;CaC2b;\u001f?W^K7v(Xon\u000f\u0014\u0018#lf<f>bM\u001dH\u007fkAn`7Bi\\Nb\tLkcE}4h`pCC\u0010H\t%bm$iQanD\u000f_?m3@M/h$2G\u001cS`zc\u0012v\u0012?~3H\u001cW!yo\"";
      m[80] = "F M\u0003\f7\u000f;][u7\u0012kN\u0017\u0004=s\u0017\u00070\u0004\u001dB|b\u000e\f\r\u0005wZ\n\u0010-\u000e\u001bw\u0015\u001c+\u0007\rQ\u000b2#z\u000e\u0007\bK\u0002w-B:45S\f\u0007,O\u0002\u000e8aZ\u0011>P\u0016GR\u0017l\\8SP)0D.\u0007.%?\u00018a81\u001fs.N\u0013\u000elX\f\u0004:E\r\u000f\t\fjD<\u0007.\u0000\u0000I4\u0006=<\u0003D2W B\u0011\u001c<TG\u0005\t\nl\u0004~_\u0013\u0011n>";
      m[81] = "N\\J?a7\u0013\\\u0018<\u001f5\u001fM\u0013cs\u0007M\u0000M<\u001fi\u0011NM>&3\u000bUO\u0004";
      m[82] = "a, \u000eXF<,r\r&D0=yRJvbp'\t&Fm<dU\u001cZb&%5";
      m[83] = "2$kQ[}4&(L1j&6uP]Xru.\u0007\u0001\u000frs)R[sz-x\u00071";
      m[84] = "H\u0005Ix=EG\rPmTAM\u000e3\":\u0011H^Y/2\u0010[b\np+\u0016\u001b[Pj0\u0014!";
      m[85] = "{Z|\"T?+\u0002z!(%|E'~D\u0017*\u0005}$\u0015@-T~\"V'pT,!(";
      m[86] = "\u0003ReG>&GKc\u0004]=_KFQ9!T7!\u0001a9SK)_0l9";
      m[87] = "5\u0017\u001f'sp4S\u00172Nr#@\b5?xB<A\u0012?XsW$,7H4\\\u001c(+h?017'n6&\u0017)\tfK%A*pGF\u0006\u0004\u0018\u000fpb'A\u000etG?\u0013'x*{a=\u0001p,)m\u0013\u0015r\u0012uu\u0005A\f\u001ez0\u0013'\u001a\nZB\u0005\b15)i'B\u0018~H>\"JHup4\u0003E/,qnSzs),`S\u001d*(v0lF%w,q\u000b\u001b%%/\u000fQ\u0014+s}e\u0014\n,/\u0017";
      m[88] = "h\\d\u0004Wo;BlLkgoUbAk$;\u0012jW\u0017,eC?=Vsa\u0013eW\u0013mfO\u000f";
      m[89] = "6`J}}d9hSh\u0014s2bWhyH1\u0007Jjx2b~Uyh{_>Si*3fdIr(\t";
      m[90] = "\u0014znBZ[\tjl\u0005?NE(D\u0016tv;<tCdE\b=\u007f\u0010fmXdR:ZH\u0011me\u0014\u000eB\tCS;sk5\u007fY'\u000f@6?d#\u0006O*_P\u0002sG\u00134}\u0014\u0006\u001aPkZ=\u0000\u0017\"\u007f+\u0015`\u001b\u000f?WB\\O#AdNMj\r?T3SA\f~h@q\u0017\u0000{p\u007f\u0004LRk+\u0018]M\b;\u0014";
      m[91] = "tkC\u007fA\fd\u007fVi;\u0015lvG\u007fR\u0016\u0016#\u001f%^\u0018j+At\u000br";
      m[92] = "y21\u0000\rVpi\"\u001fn]wrMM\u0000\u000bs2'@\b\n`\u000e|\u0012W[&dq\u001aVH\u001a";
      m[93] = "W:%\u0005b>\u000e;\u007fU]<\u0001!~\r1\u000eSc!U]e\u0001d%\u0014:8\u00016&j";
      m[94] = "s\u0019\u0001 H\rzB\u0012?+\u0011mY<2b\u0003kH\u001b +X~\u001c\u0014`AUv\u001d\u0007\\\u001a\u0007)LA6\u0017\u000f(_}mEPy\u0019\u0017`MQj%";
      m[95] = "&\u0016k`1\u0013{\u00169cO\u0011w\u00072<##&Elfvt#Bn>%\b+\u001c?kOHwBi%(\u0015w\u0010j[";
      m[96] = "V\u000fPK3\u0000Y\u0007I^Z\u0006[\u0005CZZPQ\u000b\u0017J0\u0015O\fK ";
      m[97] = "s\u0001\u0004~^ hN\n1/pzM%&Kbz1J!\u0016v+[G)\u0017e\u0017";
      m[98] = "\u0017\b*\u0001N\u0003S[|9\u0016L\u0005QRz\n\u0002Y..r8\u0001DR}T/'X-aT?]W4|w=\u000eW)J\u0006/\\r.QH2\u0005T\u000br~\u0002 X&bT?[\u0017/mWB\u000e`\u0019-}.\u0019@*Ar2\u0002L2ju\u000e\u001cf1\\\t*\u0002\u00189iI5\u001db[Y\u000479g\u000f\u0013\u0000J\\L\u0001o\b\u0014\r\u0019k*Z\f^\u0013Rp@\u0017\\)";
      m[99] = "{\t\u0019Kx-x\f\u0012\u0010\u001d}/\b?\u0017maFJ\u001a\u0005#'\u007f\u0010\u0000\u001e!\u001d";
      m[100] = "(\f~$\u0010z)Hv1-x>[%\u0015oWY6F\tQVQNF.b-(La/TLW\u0011B\u0006T{h0C\u0016ICp6DwccH\u001b\\{i`RO`\tFSs<_\u0000\u0010LJ\b&\bVop3G!_\\x\u001bU\u0013\u0014wQ\u0010\u007f\rCz{\u0005@._~-HJ.FZ](\"K\u0014$.\u0012q7\u001cz\u007fG\u001br\u0014!w\u001dgzJp\"wxwQaq\u0013q,B~\u0012";
      m[101] = "\u001d\u0003\\A^y\u000f[RB9bX\u001ebndw:^YtZv/]w\u0015\u0004\\)W\faDJH\tsK^V\u0018N[eUY?cn\u0018CU+onmP:1S\u0007MR\\3NC\u0010PYHB\\eI|5VMzWj\u0011c}OIi\u0018Y\u0000TVg6M}oT81\u007fb\u0016\u007fi(}c(C{\u0018\t\u0001Q\\h\b@<\u0011\u0000;\u0011X@\u0019^jD2\u0001FZ:\u001eXDX]ft";
      m[102] = "\u001bs\u00194d\u0000FsK7\u001a\u0002Jb@hv0\u0018/\u001c1\u001a^Da\u001e5#\u0004^z\u001c\u000f";
      m[103] = "sr%u|\u0004)rsn\u0003Za4GuYV\t#[Fh\u007f\u0007'Lt={\u0002D_KBP3iNKhM}tY:s\\ucAiyS \"dtMes {TD{\u0014]dW[G2r\"LAZ\u0014srAEF\u0001zZmLF/ }A3a\u0015Z@iJ|uS[O8}!C$\u000b:\u0006q}tw2X (\u001e2:\u0003(rb:dR}\u0018";
      m[104] = "4\u0011\\}:op\bZ>Yoc\nLx\"x\u000eM\u0018><\u007frEFoi\u00157M\u001dg3i?\u0013L2Y";
      m[105] = "58&&l\\'`(%\u000bM1u\u0018&o_1\tw!2K`cz)3X\\";
      m[106] = "ip6\b\u0006\u0018|v(\ft(4gf\u001eL\u0004Gw\u0017R>GBq$\u0013\u0012Kf}\u001c!2\u001f\u007fX\u0016U\u000e1|j3+\u0013(E.3V\u0017IoKmUI2~y*/0\u001a:};\r-$ev\t-E\u0011D}\u0011S\u0006\u000f5}\u001d\u0014&5Cz\u001c\f%=YDo\b\u00101Wk\u001a\u001d\u000eNg-\u0004o\u0019Ot,lTLKn&VVMJ`|*^\u0013\u001b5\u0016";
      m[107] = "!_\u001e8Xl=P\u0004y89+\u001389B7 \u0000c*\u0003.~\u0003\u00117X'(o";
      m[108] = "\u000fE\n\u00044\f\u000bE_\u001aL\u000b\u0005^^\u0007%\u0007<P^\u0017!a[ZETvX\u0001@^VL";
      m[109] = "\u0018f)_?dH>/\\C~\u001fyr\u0003/LM;+]C\"K9w\u000e?*\u0015h\"dx|Ij-\u0003!}\u0013:\u0012";
      m[110] = "bNnN|}}B9L\ru4^\u0017GS|w\r\u000bGr@[*k\u0013kSJK\u0013\u001a_MF\u0000a(rr#6<\u001cSl{)<\u0017ww^9nL]v$7\u000eF\u007f^E\u0016\u0002\u0018fMx)\u000e\u0012GUh\"\bFB}g\u0019m$n!U91\u0017lUs-\r\u000bRpc\u0016\nGb`^,\bvh~{\u0016`\u000b|wtLPOno&Hi\u0015tt$r";
      m[111] = "\r2oP8J^,g\u0018\u0004]KlYQ;b\u001dzc\u0007fb\f%Y :a\u0007\u0018v9\u007f\\7\u0006C'yV\u0018<A\bKz(pX;oX&\u000eV\u0000[H\u0003{d,d\u007f]\u0011V\u0013\u007fq\u001c\u0006M7EQ=\u000bm\u000f{i8=e/UW8,:\u0014IEX~B\u0005yx\u0000\u0002H\u0016O\\]\u0000gii\u0001\u0016z>R<\u0005\fp\u0004P=\u0004\u0002*xXcUW@=\n{\u0006]yg\u0010`\u0004g";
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

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
               var10 = v(956456651171979L);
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
               case 0 -> 17;
               case 1 -> 63;
               case 2 -> 34;
               case 3 -> 0;
               case 4 -> 12;
               case 5 -> 15;
               case 6 -> 5;
               case 7 -> 33;
               case 8 -> 37;
               case 9 -> 3;
               case 10 -> 13;
               case 11 -> 26;
               case 12 -> 9;
               case 13 -> 47;
               case 14 -> 11;
               case 15 -> 62;
               case 16 -> 19;
               case 17 -> 21;
               case 18 -> 40;
               case 19 -> 22;
               case 20 -> 4;
               case 21 -> 20;
               case 22 -> 1;
               case 23 -> 8;
               case 24 -> 43;
               case 25 -> 57;
               case 26 -> 25;
               case 27 -> 18;
               case 28 -> 61;
               case 29 -> 2;
               case 30 -> 7;
               case 31 -> 39;
               case 32 -> 10;
               case 33 -> 44;
               case 34 -> 28;
               case 35 -> 6;
               case 36 -> 59;
               case 37 -> 30;
               case 38 -> 58;
               case 39 -> 49;
               case 40 -> 42;
               case 41 -> 31;
               case 42 -> 54;
               case 43 -> 45;
               case 44 -> 50;
               case 45 -> 55;
               case 46 -> 16;
               case 47 -> 24;
               case 48 -> 46;
               case 49 -> 48;
               case 50 -> 29;
               case 51 -> 56;
               case 52 -> 14;
               case 53 -> 41;
               case 54 -> 23;
               case 55 -> 51;
               case 56 -> 27;
               case 57 -> 53;
               case 58 -> 52;
               case 59 -> 35;
               case 60 -> 60;
               case 61 -> 38;
               case 62 -> 36;
               default -> 32;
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

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2 param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 003: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 006: instanceof net/minecraft/client/gui/screen/ingame/GenericContainerScreen
      // 009: ifne 01f
      // 00c: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 00f: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 012: instanceof net/minecraft/client/gui/screen/ingame/ShulkerBoxScreen
      // 015: ifeq 131
      // 018: goto 01f
      // 01b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 01e: athrow
      // 01f: aload 0
      // 020: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$bxmWd09RVq1zNmfBkCXWNZX3YwN298StzJ25EO0o3l3caYv6vxy91v7bPcROgd4H14RfNWpvTVUuKCNsO5oWU17ZPfA9TvGTb Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 023: aload 0
      // 024: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$4yKtWaUb8OGTTBIS2EdMnD7hDgyy3tbysqQBWvaaFGKqrvixm4WIRdePph6WnsN39SICzuEZ9gXhKu2ilG6ERL14nc8zPptTd Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 027: ldc2_w 7405560795712704
      // 02a: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: checkcast java/lang/Integer
      // 032: ldc2_w 6107920644735878
      // 035: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: i2l
      // 03b: sipush 3249
      // 03e: ldc2_w 7511353897480101658
      // 041: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 044: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 047: sipush 21600
      // 04a: ldc2_w 3942475234448885712
      // 04d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 050: iand
      // 051: isub
      // 052: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 055: sipush 1713
      // 058: ldc2_w 4368165924135048506
      // 05b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 05e: iushr
      // 05f: sipush 21600
      // 062: ldc2_w 3942475234448885712
      // 065: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 068: iand
      // 069: iadd
      // 06a: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06d: ixor
      // 06e: ldc2_w 7820166213637325
      // 071: invokedynamic Þ (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ifeq 131
      // 079: goto 080
      // 07c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 07f: athrow
      // 080: aload 0
      // 081: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NEjCFF9neVA29W8dJpnOoToGzcnFwFFhc5mElxrmSgfP16Ic9sqkiwIVL9sWzWBsAfBrjrMfto2ZQMosUwCDvPQDjRv6pM3bM Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 084: ldc2_w 7405560795712704
      // 087: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: checkcast java/lang/Boolean
      // 08f: ldc2_w 7643166072726508
      // 092: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifeq 0af
      // 09a: goto 0a1
      // 09d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$YyuI8cq6JhuKMWf3G2DwVShBHGYodZHI03wrwCZLST5ZMg9aC4zfH0eSnkwb7oxFLd6vAFWZum5xxYnDmDFLVGxCj249ZWI00 Lme/mioclient/m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc;
      // 0a5: ifnull 131
      // 0a8: goto 0af
      // 0ab: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$MPcgZjk023QEKrX8HJZhowh1X5rHZsrSEGkRpugzAxOrnRY89ZAzQ3vajQ1xpzT16dofi6R6dZC7rgFE7HQsmLKmEUIfcjPZ9 Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 0b3: aload 0
      // 0b4: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$LS210jJrLvRpFNIomn6zk7yXtP9CwEfMTgb85bIqAFZJSAuxuYQG2wdH4W5eUgq6mrUgbQR66tV0XjogwwrGhK8fY1O4YvrUr Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0b7: ldc2_w 7405560795712704
      // 0ba: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: checkcast java/lang/Integer
      // 0c2: ldc2_w 6107920644735878
      // 0c5: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: i2l
      // 0cb: sipush 24619
      // 0ce: ldc2_w 8752864481981363075
      // 0d1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 0d4: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0d7: ixor
      // 0d8: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0db: sipush 15682
      // 0de: ldc2_w 4862656162761780945
      // 0e1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 0e4: iand
      // 0e5: iushr
      // 0e6: sipush 30557
      // 0e9: ldc2_w 4015110968423408849
      // 0ec: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 0ef: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0f2: ixor
      // 0f3: sipush 6786
      // 0f6: ldc2_w 8505157171709839670
      // 0f9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 0fc: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 0ff: sipush 4911
      // 102: ldc2_w 1584266524552331450
      // 105: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 108: iand
      // 109: isub
      // 10a: ishl
      // 10b: ior
      // 10c: ldc2_w 7820166213637325
      // 10f: invokedynamic Þ (Ljava/lang/Object;JIJ)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ifeq 131
      // 117: goto 11e
      // 11a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 11d: athrow
      // 11e: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 121: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 124: instanceof me/mioclient/m$$HgFhYlKYaxnoP3v73OntpAR1HvwD4lwAKUAjM8ZHihvMghUgWS07nOLt03pDzWfn2rhfw5es3HOk9AspU4NLBptn4kYoaxf1J
      // 127: ifeq 136
      // 12a: goto 131
      // 12d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 130: athrow
      // 131: return
      // 132: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 135: athrow
      // 136: aload 0
      // 137: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NEjCFF9neVA29W8dJpnOoToGzcnFwFFhc5mElxrmSgfP16Ic9sqkiwIVL9sWzWBsAfBrjrMfto2ZQMosUwCDvPQDjRv6pM3bM Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 13a: ldc2_w 7405560795712704
      // 13d: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: checkcast java/lang/Boolean
      // 145: ldc2_w 7643166072726508
      // 148: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ifeq 15b
      // 150: aload 0
      // 151: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$YyuI8cq6JhuKMWf3G2DwVShBHGYodZHI03wrwCZLST5ZMg9aC4zfH0eSnkwb7oxFLd6vAFWZum5xxYnDmDFLVGxCj249ZWI00 Lme/mioclient/m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc;
      // 154: goto 16a
      // 157: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15a: athrow
      // 15b: aload 0
      // 15c: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$LmEcBecltDYYg4HDsUzc5lf46BhjwZpnOigwgAMnvLBrjeFoVPGKt0SFXl0ilsbNbceIbMoqo4fnCmK1BMgDfSv9DlRnMDl8k Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 15f: ldc2_w 7405560795712704
      // 162: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: checkcast me/mioclient/m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc
      // 16a: astore 2
      // 16b: sipush 5337
      // 16e: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 171: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 174: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 177: astore 3
      // 178: ldc2_w 5972275905654428787
      // 17b: bipush 0
      // 17c: istore 4
      // 17e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.c (IJ)J
      // 181: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 184: sipush 21600
      // 187: ldc2_w 3942475234448885712
      // 18a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 18d: iand
      // 18e: i2l
      // 18f: lsub
      // 190: l2i
      // 191: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 194: sipush 1713
      // 197: ldc2_w 4368165924135048506
      // 19a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 19d: iushr
      // 19e: sipush 21600
      // 1a1: ldc2_w 3942475234448885712
      // 1a4: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1a7: iand
      // 1a8: sipush 21600
      // 1ab: ldc2_w 3942475234448885712
      // 1ae: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1b1: iand
      // 1b2: ixor
      // 1b3: sipush 1713
      // 1b6: ldc2_w 4368165924135048506
      // 1b9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1bc: ishl
      // 1bd: sipush 16310
      // 1c0: ldc2_w 6533957620841824031
      // 1c3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.c (IJ)J
      // 1c6: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c9: sipush 1713
      // 1cc: ldc2_w 4368165924135048506
      // 1cf: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1d2: iushr
      // 1d3: sipush 21600
      // 1d6: ldc2_w 3942475234448885712
      // 1d9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1dc: iand
      // 1dd: i2l
      // 1de: lsub
      // 1df: l2i
      // 1e0: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e3: sipush 21600
      // 1e6: ldc2_w 3942475234448885712
      // 1e9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1ec: iand
      // 1ed: sipush 21600
      // 1f0: ldc2_w 3942475234448885712
      // 1f3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1f6: iand
      // 1f7: ixor
      // 1f8: ior
      // 1f9: istore 5
      // 1fb: aload 3
      // 1fc: getfield net/minecraft/screen/ScreenHandler.field_7763 I
      // 1ff: istore 6
      // 201: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 204: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 207: astore 8
      // 209: aload 8
      // 20b: instanceof net/minecraft/client/gui/screen/ingame/GenericContainerScreen
      // 20e: ifeq 311
      // 211: aload 8
      // 213: checkcast net/minecraft/client/gui/screen/ingame/GenericContainerScreen
      // 216: astore 7
      // 218: sipush 14000
      // 21b: ldc2_w 702840137734792469
      // 21e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 221: sipush 18925
      // 224: ldc2_w 3836773316660812392
      // 227: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 22a: iushr
      // 22b: sipush 12974
      // 22e: ldc2_w 6984094747880759639
      // 231: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 234: iand
      // 235: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 238: sipush 11244
      // 23b: ldc2_w 882293737040787540
      // 23e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 241: iand
      // 242: ixor
      // 243: sipush 23685
      // 246: ldc2_w 2829086310531780369
      // 249: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 24c: ishl
      // 24d: sipush 27436
      // 250: ldc2_w 4122571425770666150
      // 253: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 256: sipush 1713
      // 259: ldc2_w 4368165924135048506
      // 25c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 25f: iushr
      // 260: sipush 11244
      // 263: ldc2_w 882293737040787540
      // 266: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 269: iand
      // 26a: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 26d: sipush 17619
      // 270: ldc2_w 4047697617706145603
      // 273: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 276: iushr
      // 277: sipush 11244
      // 27a: ldc2_w 882293737040787540
      // 27d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 280: iand
      // 281: ixor
      // 282: sipush 1713
      // 285: ldc2_w 4368165924135048506
      // 288: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 28b: ishl
      // 28c: ior
      // 28d: sipush 27436
      // 290: ldc2_w 4122571425770666150
      // 293: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 296: sipush 17619
      // 299: ldc2_w 4047697617706145603
      // 29c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 29f: iushr
      // 2a0: sipush 11244
      // 2a3: ldc2_w 882293737040787540
      // 2a6: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2a9: iand
      // 2aa: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ad: sipush 1713
      // 2b0: ldc2_w 4368165924135048506
      // 2b3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2b6: iushr
      // 2b7: sipush 11244
      // 2ba: ldc2_w 882293737040787540
      // 2bd: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2c0: iand
      // 2c1: ixor
      // 2c2: sipush 17619
      // 2c5: ldc2_w 4047697617706145603
      // 2c8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2cb: ishl
      // 2cc: ior
      // 2cd: sipush 27436
      // 2d0: ldc2_w 4122571425770666150
      // 2d3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2d6: sipush 11244
      // 2d9: ldc2_w 882293737040787540
      // 2dc: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2df: iand
      // 2e0: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2e3: sipush 23685
      // 2e6: ldc2_w 2829086310531780369
      // 2e9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2ec: iushr
      // 2ed: sipush 11244
      // 2f0: ldc2_w 882293737040787540
      // 2f3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2f6: iand
      // 2f7: ixor
      // 2f8: ior
      // 2f9: aload 7
      // 2fb: ldc2_w 5057086309897563
      // 2fe: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/screen/ScreenHandler; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: checkcast net/minecraft/screen/GenericContainerScreenHandler
      // 306: ldc2_w 5866335722156336
      // 309: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: imul
      // 30f: istore 5
      // 311: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 314: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 317: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 31a: astore 7
      // 31c: aload 0
      // 31d: iload 5
      // 31f: sipush 26629
      // 322: ldc2_w 7602097543265483710
      // 325: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 328: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 32b: ixor
      // 32c: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 32f: sipush 4911
      // 332: ldc2_w 1584266524552331450
      // 335: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 338: iand
      // 339: iushr
      // 33a: sipush 15927
      // 33d: ldc2_w 6615881371569991105
      // 340: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 343: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 346: ixor
      // 347: sipush 22228
      // 34a: ldc2_w 8506554695646397817
      // 34d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 350: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 353: sipush 4911
      // 356: ldc2_w 1584266524552331450
      // 359: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 35c: iand
      // 35d: isub
      // 35e: ishl
      // 35f: ior
      // 360: ldc2_w 7087046442573743
      // 363: invokedynamic Þ (Ljava/lang/Object;IIJ)Ljava/util/Map; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: astore 8
      // 36a: aload 2
      // 36b: getstatic me/mioclient/m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc.m$$2dLL23vHsfu2GrnxT4DxY7JUORqZWFG9BYnIsVwU6uderAPzbdk4DzwgdloKmNAw7dEe2lmY1gzwpetUkzGdCQRC8bUXxov9j Lme/mioclient/m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc;
      // 36e: if_acmpne 3e2
      // 371: iload 5
      // 373: istore 4
      // 375: sipush 3267
      // 378: ldc2_w 456368766758657858
      // 37b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 37e: sipush 1713
      // 381: ldc2_w 4368165924135048506
      // 384: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 387: iushr
      // 388: sipush 21600
      // 38b: ldc2_w 3942475234448885712
      // 38e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 391: iand
      // 392: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 395: sipush 1713
      // 398: ldc2_w 4368165924135048506
      // 39b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 39e: iushr
      // 39f: sipush 21600
      // 3a2: ldc2_w 3942475234448885712
      // 3a5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3a8: iand
      // 3a9: ixor
      // 3aa: sipush 1713
      // 3ad: ldc2_w 4368165924135048506
      // 3b0: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3b3: ishl
      // 3b4: sipush 26724
      // 3b7: ldc2_w 4229862633504996293
      // 3ba: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3bd: sipush 21600
      // 3c0: ldc2_w 3942475234448885712
      // 3c3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3c6: iand
      // 3c7: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3ca: sipush 21600
      // 3cd: ldc2_w 3942475234448885712
      // 3d0: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3d3: iand
      // 3d4: isub
      // 3d5: sipush 21600
      // 3d8: ldc2_w 3942475234448885712
      // 3db: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3de: iand
      // 3df: ior
      // 3e0: istore 5
      // 3e2: bipush 0
      // 3e3: istore 9
      // 3e5: iload 4
      // 3e7: istore 10
      // 3e9: iload 10
      // 3eb: iload 4
      // 3ed: iload 5
      // 3ef: iadd
      // 3f0: if_icmpge e84
      // 3f3: aload 3
      // 3f4: iload 10
      // 3f6: ldc2_w 7718992359698085
      // 3f9: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: ldc2_w 6578815415004889
      // 401: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: astore 11
      // 408: aload 11
      // 40a: ldc2_w 5713633416353518
      // 40d: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: ifeq 41c
      // 415: goto e7e
      // 418: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 41b: athrow
      // 41c: aload 0
      // 41d: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$JjR8ugdAjAuppoG5miiy8eNWxDPPBoEvjLb5SmJfnroEx0SnprlUMPO6cWyADZv7naDCCGIDvpcnGMPj292vJzeJs4nbIf5bZ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 420: ldc2_w 7405560795712704
      // 423: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: checkcast java/lang/Boolean
      // 42b: ldc2_w 7643166072726508
      // 42e: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: ifeq 4eb
      // 436: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO Lme/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
      // 439: ldc2_w 4679433822486419
      // 43c: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: ifeq 4eb
      // 444: goto 44b
      // 447: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 44a: athrow
      // 44b: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$30ck3T3nwD1Uo4Z00I6iHWW6HZogm2gLRokPNLIKPmud0Z6ATb5TRWsF0pu9WxQGUf4MfvkPcTXDXrfkXqgyXBc0MhEsqYnXO Lme/mioclient/m$$IpKDgL50X5zra0qdTzpiJpf7b5QBM9ae6HD1Laz0qa63VploDYwdMWESRsxVmw5j5sVnZqW1Vfi8Zu2VWjSJLwPBzeU4833kF;
      // 44e: aload 11
      // 450: aload 0
      // 451: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Sf9LOWlcOGcAkZEQlv8rNjXX6zyMpTVi5KSegjvqrfuz5duiPmMzigU5gJK3ivAw0INEBXDTKtLzFkgWIS9N6vrGi85ncPiSs Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 454: ldc2_w 7405560795712704
      // 457: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: checkcast java/lang/Boolean
      // 45f: ldc2_w 7643166072726508
      // 462: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: sipush 8048
      // 46a: ldc2_w 6579963881548844250
      // 46d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 470: sipush 1713
      // 473: ldc2_w 4368165924135048506
      // 476: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 479: iushr
      // 47a: sipush 21600
      // 47d: ldc2_w 3942475234448885712
      // 480: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 483: iand
      // 484: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 487: sipush 1713
      // 48a: ldc2_w 4368165924135048506
      // 48d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 490: iushr
      // 491: sipush 21600
      // 494: ldc2_w 3942475234448885712
      // 497: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 49a: iand
      // 49b: ixor
      // 49c: sipush 1713
      // 49f: ldc2_w 4368165924135048506
      // 4a2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 4a5: ishl
      // 4a6: sipush 10739
      // 4a9: ldc2_w 8045063802113931785
      // 4ac: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 4af: sipush 21600
      // 4b2: ldc2_w 3942475234448885712
      // 4b5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 4b8: iand
      // 4b9: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4bc: sipush 21600
      // 4bf: ldc2_w 3942475234448885712
      // 4c2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 4c5: iand
      // 4c6: isub
      // 4c7: sipush 21600
      // 4ca: ldc2_w 3942475234448885712
      // 4cd: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 4d0: iand
      // 4d1: ior
      // 4d2: ldc2_w 4005307833284948
      // 4d5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZIJ)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: ifne 4eb
      // 4dd: goto 4e4
      // 4e0: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4e3: athrow
      // 4e4: goto e7e
      // 4e7: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4ea: athrow
      // 4eb: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4ee: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 4f1: instanceof net/minecraft/client/gui/screen/ingame/ShulkerBoxScreen
      // 4f4: istore 12
      // 4f6: aload 0
      // 4f7: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$lWZWTdYzrXwKlQzs9liBxt2yx8cXqIZgja9q71lwBfA1GRVAAyfcjr29MSlhPNeYvStYRnb59Ro4LismqDGKtVMmZsHe9J0L5 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4fa: ldc2_w 7405560795712704
      // 4fd: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: getstatic me/mioclient/m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8.m$$NEsTj9CIg3MrDQY33mRUBW2EAzCPHIoJB6PY6cLp75O6CAlbfLW0vztPRcghpU92OlzFqamXX0qFYWASdmTQeF0OXzRSpO3B8 Lme/mioclient/m$$DCP1OlK4mrMuNMJyUpCBlLFJQ81dBHrl0cZcBgVGZpr3d373310DEuHUxX0CvLmbBDaYlaHoPTqGrarUJAnNKVoN4EPgTL5j8;
      // 505: if_acmpne 53e
      // 508: aload 0
      // 509: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$bqPTCHil6dArfTT3k6u37bIY0su1x3plE8gT6AjbCmt97UyvPnmKM6etSzHpawtHoyaxyS1MOd8evWfYDP7yTnPit8sjRhUKj Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 50c: ldc2_w 7405560795712704
      // 50f: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 517: aload 11
      // 519: ldc2_w 4907887377445796
      // 51c: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: aload 0
      // 522: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$XAw1smIUGuQImRNkC2RNVtq8YDyE48MCzxaMoimOeM1VZBLr2qjIOdx5A3OxVT0f567pIH4Uk3pqF8dN2rUX3vT894yfb5qCT Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 525: ldc2_w 5684464507863907
      // 528: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: ifne 580
      // 530: goto 537
      // 533: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 536: athrow
      // 537: goto e7e
      // 53a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 53d: athrow
      // 53e: aload 0
      // 53f: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$bqPTCHil6dArfTT3k6u37bIY0su1x3plE8gT6AjbCmt97UyvPnmKM6etSzHpawtHoyaxyS1MOd8evWfYDP7yTnPit8sjRhUKj Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 542: ldc2_w 7405560795712704
      // 545: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 54d: aload 11
      // 54f: ldc2_w 5801262395928538
      // 552: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/text/Text; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: ldc2_w 7590619488512772
      // 55a: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 562: ldc2_w 3776285174121257
      // 565: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: aload 0
      // 56b: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$ac9gz9a5znb9YumqogkiTJwmtGXGdJLXwkCHFa3g2bRXcupMF93llsNhxeePxBnrEoEBLilBfeLoH9mhs3f438Q39toVSz9S5 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 56e: ldc2_w 5684464507863907
      // 571: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 576: ifne 580
      // 579: goto e7e
      // 57c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 57f: athrow
      // 580: aload 8
      // 582: new me/mioclient/m$$KcR3pBYeC19Y8Qn24indLRONxtu1ZvZo2PE2v8ul82ZzltR8FJAWeplACK8Oq7tOudLlx9JIpSawiPQjobfcAoy7mrQnRdGnh
      // 585: dup
      // 586: aload 11
      // 588: ldc2_w 4907887377445796
      // 58b: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 590: aload 11
      // 592: ldc2_w 5556768975953531
      // 595: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/component/ComponentMap; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: invokespecial me/mioclient/m$$KcR3pBYeC19Y8Qn24indLRONxtu1ZvZo2PE2v8ul82ZzltR8FJAWeplACK8Oq7tOudLlx9JIpSawiPQjobfcAoy7mrQnRdGnh.<init> (Lnet/minecraft/item/Item;Lnet/minecraft/component/ComponentMap;)V
      // 59d: ldc2_w 6533346922908393
      // 5a0: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: checkcast java/util/List
      // 5a8: astore 13
      // 5aa: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi$1.m$$gD0dC9GnRfr1rhvuo1LvvJyTlg9Uo9Z8PaODkuNyCPKTABDA47fTJswhffAXgSDLkLSvSx3yYDsB66s7LixBIaUMLBr8p1z7W [I
      // 5ad: aload 2
      // 5ae: ldc2_w 6459445816293302
      // 5b1: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: iaload
      // 5b7: tableswitch 2048 1 5 33 68 68 201 563
      // 5d8: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5db: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 5de: iload 6
      // 5e0: iload 10
      // 5e2: bipush 1
      // 5e3: getstatic net/minecraft/screen/slot/SlotActionType.field_7795 Lnet/minecraft/screen/slot/SlotActionType;
      // 5e6: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 5e9: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 5ec: ldc2_w 3604741482169619
      // 5ef: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f4: goto db7
      // 5f7: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5fa: athrow
      // 5fb: iload 12
      // 5fd: ifeq 623
      // 600: aload 11
      // 602: ldc2_w 4907887377445796
      // 605: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60a: ldc2_w 7754512110519710
      // 60d: invokedynamic á (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: ifeq 623
      // 615: goto 61c
      // 618: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 61b: athrow
      // 61c: goto e7e
      // 61f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 622: athrow
      // 623: aload 0
      // 624: aconst_null
      // 625: putfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx Lnet/minecraft/screen/slot/Slot;
      // 628: aload 0
      // 629: bipush 1
      // 62a: putfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x Z
      // 62d: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 630: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 633: iload 6
      // 635: iload 10
      // 637: bipush 0
      // 638: getstatic net/minecraft/screen/slot/SlotActionType.field_7794 Lnet/minecraft/screen/slot/SlotActionType;
      // 63b: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 63e: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 641: ldc2_w 3604741482169619
      // 644: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 649: aload 0
      // 64a: bipush 0
      // 64b: putfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x Z
      // 64e: aload 0
      // 64f: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx Lnet/minecraft/screen/slot/Slot;
      // 652: ifnull db7
      // 655: aload 0
      // 656: aload 3
      // 657: iload 10
      // 659: ldc2_w 7718992359698085
      // 65c: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: aload 0
      // 662: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx Lnet/minecraft/screen/slot/Slot;
      // 665: aload 0
      // 666: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx Lnet/minecraft/screen/slot/Slot;
      // 669: ldc2_w 6578815415004889
      // 66c: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: ldc2_w 6145723791472584
      // 674: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 679: goto db7
      // 67c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 67f: athrow
      // 680: aload 13
      // 682: ifnonnull 68c
      // 685: goto e7e
      // 688: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 68b: athrow
      // 68c: aload 0
      // 68d: iload 10
      // 68f: aload 13
      // 691: sipush 6292
      // 694: ldc2_w 2019127461241850663
      // 697: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 69a: sipush 1713
      // 69d: ldc2_w 4368165924135048506
      // 6a0: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6a3: iushr
      // 6a4: sipush 21600
      // 6a7: ldc2_w 3942475234448885712
      // 6aa: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6ad: iand
      // 6ae: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6b1: sipush 1713
      // 6b4: ldc2_w 4368165924135048506
      // 6b7: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6ba: iushr
      // 6bb: sipush 21600
      // 6be: ldc2_w 3942475234448885712
      // 6c1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6c4: iand
      // 6c5: ixor
      // 6c6: sipush 1713
      // 6c9: ldc2_w 4368165924135048506
      // 6cc: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6cf: ishl
      // 6d0: sipush 19037
      // 6d3: ldc2_w 5374403201515674090
      // 6d6: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6d9: sipush 21600
      // 6dc: ldc2_w 3942475234448885712
      // 6df: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6e2: iand
      // 6e3: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 6e6: sipush 21600
      // 6e9: ldc2_w 3942475234448885712
      // 6ec: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6ef: iand
      // 6f0: isub
      // 6f1: sipush 21600
      // 6f4: ldc2_w 3942475234448885712
      // 6f7: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 6fa: iand
      // 6fb: ior
      // 6fc: ldc2_w 5297880787983890
      // 6ff: invokedynamic Þ (Ljava/lang/Object;ILjava/lang/Object;IJ)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 704: sipush 5692
      // 707: ldc2_w 261037180005516735
      // 70a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 70d: sipush 23685
      // 710: ldc2_w 2829086310531780369
      // 713: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 716: iushr
      // 717: sipush 11244
      // 71a: ldc2_w 882293737040787540
      // 71d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 720: iand
      // 721: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 724: sipush 11244
      // 727: ldc2_w 882293737040787540
      // 72a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 72d: iand
      // 72e: ixor
      // 72f: sipush 23685
      // 732: ldc2_w 2829086310531780369
      // 735: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 738: ishl
      // 739: sipush 13758
      // 73c: ldc2_w 8591393450671416834
      // 73f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 742: sipush 1713
      // 745: ldc2_w 4368165924135048506
      // 748: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 74b: iushr
      // 74c: sipush 11244
      // 74f: ldc2_w 882293737040787540
      // 752: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 755: iand
      // 756: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 759: sipush 17619
      // 75c: ldc2_w 4047697617706145603
      // 75f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 762: iushr
      // 763: sipush 11244
      // 766: ldc2_w 882293737040787540
      // 769: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 76c: iand
      // 76d: ixor
      // 76e: sipush 1713
      // 771: ldc2_w 4368165924135048506
      // 774: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 777: ishl
      // 778: ior
      // 779: sipush 13758
      // 77c: ldc2_w 8591393450671416834
      // 77f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 782: sipush 17619
      // 785: ldc2_w 4047697617706145603
      // 788: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 78b: iushr
      // 78c: sipush 11244
      // 78f: ldc2_w 882293737040787540
      // 792: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 795: iand
      // 796: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 799: sipush 1713
      // 79c: ldc2_w 4368165924135048506
      // 79f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7a2: iushr
      // 7a3: sipush 11244
      // 7a6: ldc2_w 882293737040787540
      // 7a9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7ac: iand
      // 7ad: ixor
      // 7ae: sipush 17619
      // 7b1: ldc2_w 4047697617706145603
      // 7b4: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7b7: ishl
      // 7b8: ior
      // 7b9: sipush 13758
      // 7bc: ldc2_w 8591393450671416834
      // 7bf: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7c2: sipush 11244
      // 7c5: ldc2_w 882293737040787540
      // 7c8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7cb: iand
      // 7cc: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 7cf: sipush 23685
      // 7d2: ldc2_w 2829086310531780369
      // 7d5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7d8: iushr
      // 7d9: sipush 11244
      // 7dc: ldc2_w 882293737040787540
      // 7df: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7e2: iand
      // 7e3: ixor
      // 7e4: ior
      // 7e5: istore 9
      // 7e7: goto db7
      // 7ea: aload 13
      // 7ec: ifnull 923
      // 7ef: aload 0
      // 7f0: iload 10
      // 7f2: aload 13
      // 7f4: sipush 24517
      // 7f7: ldc2_w 3717883703704112168
      // 7fa: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 7fd: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 800: ixor
      // 801: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 804: sipush 4911
      // 807: ldc2_w 1584266524552331450
      // 80a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 80d: iand
      // 80e: iushr
      // 80f: sipush 19914
      // 812: ldc2_w 3894125931811724871
      // 815: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 818: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 81b: ixor
      // 81c: sipush 22228
      // 81f: ldc2_w 8506554695646397817
      // 822: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 825: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 828: sipush 4911
      // 82b: ldc2_w 1584266524552331450
      // 82e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 831: iand
      // 832: isub
      // 833: ishl
      // 834: ior
      // 835: ldc2_w 5297880787983890
      // 838: invokedynamic Þ (Ljava/lang/Object;ILjava/lang/Object;IJ)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83d: sipush 13758
      // 840: ldc2_w 8591393450671416834
      // 843: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 846: sipush 23685
      // 849: ldc2_w 2829086310531780369
      // 84c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 84f: iushr
      // 850: sipush 11244
      // 853: ldc2_w 882293737040787540
      // 856: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 859: iand
      // 85a: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 85d: sipush 11244
      // 860: ldc2_w 882293737040787540
      // 863: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 866: iand
      // 867: ixor
      // 868: sipush 23685
      // 86b: ldc2_w 2829086310531780369
      // 86e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 871: ishl
      // 872: sipush 13758
      // 875: ldc2_w 8591393450671416834
      // 878: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 87b: sipush 1713
      // 87e: ldc2_w 4368165924135048506
      // 881: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 884: iushr
      // 885: sipush 11244
      // 888: ldc2_w 882293737040787540
      // 88b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 88e: iand
      // 88f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 892: sipush 17619
      // 895: ldc2_w 4047697617706145603
      // 898: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 89b: iushr
      // 89c: sipush 11244
      // 89f: ldc2_w 882293737040787540
      // 8a2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8a5: iand
      // 8a6: ixor
      // 8a7: sipush 1713
      // 8aa: ldc2_w 4368165924135048506
      // 8ad: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8b0: ishl
      // 8b1: ior
      // 8b2: sipush 13758
      // 8b5: ldc2_w 8591393450671416834
      // 8b8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8bb: sipush 17619
      // 8be: ldc2_w 4047697617706145603
      // 8c1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8c4: iushr
      // 8c5: sipush 11244
      // 8c8: ldc2_w 882293737040787540
      // 8cb: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8ce: iand
      // 8cf: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 8d2: sipush 1713
      // 8d5: ldc2_w 4368165924135048506
      // 8d8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8db: iushr
      // 8dc: sipush 11244
      // 8df: ldc2_w 882293737040787540
      // 8e2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8e5: iand
      // 8e6: ixor
      // 8e7: sipush 17619
      // 8ea: ldc2_w 4047697617706145603
      // 8ed: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8f0: ishl
      // 8f1: ior
      // 8f2: sipush 13758
      // 8f5: ldc2_w 8591393450671416834
      // 8f8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 8fb: sipush 11244
      // 8fe: ldc2_w 882293737040787540
      // 901: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 904: iand
      // 905: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 908: sipush 23685
      // 90b: ldc2_w 2829086310531780369
      // 90e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 911: iushr
      // 912: sipush 11244
      // 915: ldc2_w 882293737040787540
      // 918: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 91b: iand
      // 91c: ixor
      // 91d: ior
      // 91e: istore 9
      // 920: goto db7
      // 923: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$mpZcUBXY0sWOVoOaq1ub89VTi1Ex2ZLyoc549QOk77mcn92cFd42wwEFkDIwZfEdQEMTYT3ULVJENvPtVIrvQQjOuds5z0DXa Lme/mioclient/m$$7zIhH8pDMLUqya95tmYRyqaN0uNzh62dzgYC22TCv4yHyse6OvmAYbPMn8DeE5eUQ8rEGCJXephJAmokN4Io39BQBLLCscm6s;
      // 926: sipush 8819
      // 929: ldc2_w 7706603144512451014
      // 92c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 92f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 932: sipush 21600
      // 935: ldc2_w 3942475234448885712
      // 938: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 93b: iand
      // 93c: ixor
      // 93d: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 940: sipush 1713
      // 943: ldc2_w 4368165924135048506
      // 946: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 949: ishr
      // 94a: sipush 21600
      // 94d: ldc2_w 3942475234448885712
      // 950: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 953: iand
      // 954: isub
      // 955: ldc2_w 3872713918718670
      // 958: invokedynamic Þ (Ljava/lang/Object;IJ)Lme/mioclient/m$$e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95d: astore 14
      // 95f: aload 14
      // 961: ifnonnull 96b
      // 964: goto e7e
      // 967: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 96a: athrow
      // 96b: aload 3
      // 96c: iload 10
      // 96e: ldc2_w 7718992359698085
      // 971: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 976: astore 15
      // 978: bipush 0
      // 979: istore 16
      // 97b: aload 14
      // 97d: sipush 19799
      // 980: ldc2_w 6374777036390260428
      // 983: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 986: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 989: sipush 21600
      // 98c: ldc2_w 3942475234448885712
      // 98f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 992: iand
      // 993: isub
      // 994: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 997: sipush 1713
      // 99a: ldc2_w 4368165924135048506
      // 99d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 9a0: iushr
      // 9a1: sipush 21600
      // 9a4: ldc2_w 3942475234448885712
      // 9a7: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 9aa: iand
      // 9ab: iadd
      // 9ac: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9af: ixor
      // 9b0: ldc2_w 4974993469813142
      // 9b3: invokedynamic Þ (Ljava/lang/Object;IJ)Ljava/util/Map; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b8: ldc2_w 5475542396155048
      // 9bb: invokedynamic Þ (Ljava/lang/Object;J)Ljava/util/Set; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c0: ldc2_w 3523965544883311
      // 9c3: invokedynamic Þ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c8: astore 17
      // 9ca: aload 17
      // 9cc: ldc2_w 6997338783048776
      // 9cf: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d4: ifeq dab
      // 9d7: aload 17
      // 9d9: ldc2_w 5086774542038667
      // 9dc: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e1: checkcast java/util/Map$Entry
      // 9e4: astore 18
      // 9e6: aload 18
      // 9e8: ldc2_w 6844579587478939
      // 9eb: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f0: checkcast me/mioclient/m$$e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // 9f3: aload 11
      // 9f5: ldc2_w 5382520788467440
      // 9f8: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fd: ifne a07
      // a00: goto 9ca
      // a03: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a06: athrow
      // a07: aload 18
      // a09: ldc2_w 4136049080333028
      // a0c: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a11: checkcast java/lang/Integer
      // a14: ldc2_w 6107920644735878
      // a17: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1c: sipush 29996
      // a1f: ldc2_w 3257427774331578033
      // a22: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a25: sipush 1713
      // a28: ldc2_w 4368165924135048506
      // a2b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a2e: iushr
      // a2f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a32: sipush 21600
      // a35: ldc2_w 3942475234448885712
      // a38: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a3b: iand
      // a3c: ixor
      // a3d: sipush 21600
      // a40: ldc2_w 3942475234448885712
      // a43: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a46: iand
      // a47: bipush -1
      // a48: ixor
      // a49: bipush 1
      // a4a: iadd
      // a4b: sipush 21600
      // a4e: ldc2_w 3942475234448885712
      // a51: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a54: iand
      // a55: sipush 1713
      // a58: ldc2_w 4368165924135048506
      // a5b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a5e: ishl
      // a5f: sipush 20053
      // a62: ldc2_w 3909773578897644968
      // a65: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a68: sipush 21600
      // a6b: ldc2_w 3942475234448885712
      // a6e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a71: iand
      // a72: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a75: sipush 1713
      // a78: ldc2_w 4368165924135048506
      // a7b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a7e: iushr
      // a7f: sipush 21600
      // a82: ldc2_w 3942475234448885712
      // a85: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a88: iand
      // a89: ixor
      // a8a: sipush 21600
      // a8d: ldc2_w 3942475234448885712
      // a90: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // a93: iand
      // a94: ior
      // a95: if_icmpge aa0
      // a98: bipush 1
      // a99: goto aa1
      // a9c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a9f: athrow
      // aa0: bipush 0
      // aa1: istore 19
      // aa3: iload 5
      // aa5: iload 19
      // aa7: ifeq b5c
      // aaa: aload 18
      // aac: ldc2_w 4136049080333028
      // aaf: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab4: checkcast java/lang/Integer
      // ab7: ldc2_w 6107920644735878
      // aba: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abf: sipush 5257
      // ac2: ldc2_w 6410172916178159423
      // ac5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // ac8: sipush 4226
      // acb: ldc2_w 8934255818815931156
      // ace: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // ad1: iushr
      // ad2: sipush 7200
      // ad5: ldc2_w 5348021659535937489
      // ad8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // adb: sipush 9302
      // ade: ldc2_w 8169326889265379242
      // ae1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // ae4: ishl
      // ae5: ior
      // ae6: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // ae9: ixor
      // aea: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // aed: sipush 21600
      // af0: ldc2_w 3942475234448885712
      // af3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // af6: iand
      // af7: isub
      // af8: sipush 20816
      // afb: ldc2_w 3175077067922064078
      // afe: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b01: ishl
      // b02: sipush 7200
      // b05: ldc2_w 5348021659535937489
      // b08: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b0b: sipush 4230
      // b0e: ldc2_w 4445175845418271488
      // b11: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b14: iushr
      // b15: sipush 7200
      // b18: ldc2_w 5348021659535937489
      // b1b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b1e: sipush 6156
      // b21: ldc2_w 261262900844989326
      // b24: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b27: ishl
      // b28: ior
      // b29: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b2c: ixor
      // b2d: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b30: sipush 21600
      // b33: ldc2_w 3942475234448885712
      // b36: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b39: iand
      // b3a: isub
      // b3b: sipush 294
      // b3e: ldc2_w 760311172984771202
      // b41: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b44: iushr
      // b45: ior
      // b46: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b49: sipush 17619
      // b4c: ldc2_w 4047697617706145603
      // b4f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b52: ishl
      // b53: ixor
      // b54: iadd
      // b55: goto c53
      // b58: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b5b: athrow
      // b5c: aload 18
      // b5e: ldc2_w 4136049080333028
      // b61: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b66: checkcast java/lang/Integer
      // b69: ldc2_w 6107920644735878
      // b6c: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b71: sipush 27436
      // b74: ldc2_w 4122571425770666150
      // b77: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b7a: sipush 23685
      // b7d: ldc2_w 2829086310531780369
      // b80: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b83: iushr
      // b84: sipush 11244
      // b87: ldc2_w 882293737040787540
      // b8a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b8d: iand
      // b8e: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b91: sipush 11244
      // b94: ldc2_w 882293737040787540
      // b97: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // b9a: iand
      // b9b: ixor
      // b9c: sipush 23685
      // b9f: ldc2_w 2829086310531780369
      // ba2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // ba5: ishl
      // ba6: sipush 27436
      // ba9: ldc2_w 4122571425770666150
      // bac: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // baf: sipush 1713
      // bb2: ldc2_w 4368165924135048506
      // bb5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bb8: iushr
      // bb9: sipush 11244
      // bbc: ldc2_w 882293737040787540
      // bbf: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bc2: iand
      // bc3: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // bc6: sipush 17619
      // bc9: ldc2_w 4047697617706145603
      // bcc: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bcf: iushr
      // bd0: sipush 11244
      // bd3: ldc2_w 882293737040787540
      // bd6: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bd9: iand
      // bda: ixor
      // bdb: sipush 1713
      // bde: ldc2_w 4368165924135048506
      // be1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // be4: ishl
      // be5: ior
      // be6: sipush 27436
      // be9: ldc2_w 4122571425770666150
      // bec: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bef: sipush 17619
      // bf2: ldc2_w 4047697617706145603
      // bf5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // bf8: iushr
      // bf9: sipush 11244
      // bfc: ldc2_w 882293737040787540
      // bff: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c02: iand
      // c03: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c06: sipush 1713
      // c09: ldc2_w 4368165924135048506
      // c0c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c0f: iushr
      // c10: sipush 11244
      // c13: ldc2_w 882293737040787540
      // c16: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c19: iand
      // c1a: ixor
      // c1b: sipush 17619
      // c1e: ldc2_w 4047697617706145603
      // c21: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c24: ishl
      // c25: ior
      // c26: sipush 27436
      // c29: ldc2_w 4122571425770666150
      // c2c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c2f: sipush 11244
      // c32: ldc2_w 882293737040787540
      // c35: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c38: iand
      // c39: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c3c: sipush 23685
      // c3f: ldc2_w 2829086310531780369
      // c42: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c45: iushr
      // c46: sipush 11244
      // c49: ldc2_w 882293737040787540
      // c4c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // c4f: iand
      // c50: ixor
      // c51: ior
      // c52: isub
      // c53: iadd
      // c54: istore 20
      // c56: aload 3
      // c57: iload 20
      // c59: ldc2_w 7718992359698085
      // c5c: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c61: ldc2_w 6578815415004889
      // c64: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c69: astore 21
      // c6b: aload 18
      // c6d: ldc2_w 6844579587478939
      // c70: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c75: checkcast me/mioclient/m$$e6ZUo1gOVrqaQwJ3mTe8it7nWuyGBy2wVcjlmcttb6btkD3Uwp23KdNBYATfgoJ2KD6TRQcQPXfB8FtrMqROVuuliljDkfElJ$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8
      // c78: aload 21
      // c7a: ldc2_w 5382520788467440
      // c7d: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c82: ifeq c8c
      // c85: goto 9ca
      // c88: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c8b: athrow
      // c8c: aload 21
      // c8e: ldc2_w 4907887377445796
      // c91: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c96: ldc2_w 7754512110519710
      // c99: invokedynamic á (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9e: ifeq cb6
      // ca1: aload 3
      // ca2: instanceof net/minecraft/screen/ShulkerBoxScreenHandler
      // ca5: ifeq cb6
      // ca8: goto caf
      // cab: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cae: athrow
      // caf: goto 9ca
      // cb2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // cb5: athrow
      // cb6: aload 3
      // cb7: iload 20
      // cb9: ldc2_w 7718992359698085
      // cbc: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc1: astore 22
      // cc3: aload 0
      // cc4: aload 15
      // cc6: aload 22
      // cc8: aload 15
      // cca: ldc2_w 6578815415004889
      // ccd: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd2: ldc2_w 6145723791472584
      // cd5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cda: iload 19
      // cdc: ifeq d16
      // cdf: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // ce2: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // ce5: iload 6
      // ce7: iload 10
      // ce9: aload 18
      // ceb: ldc2_w 4136049080333028
      // cee: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf3: checkcast java/lang/Integer
      // cf6: ldc2_w 6107920644735878
      // cf9: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfe: getstatic net/minecraft/screen/slot/SlotActionType.field_7791 Lnet/minecraft/screen/slot/SlotActionType;
      // d01: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d04: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // d07: ldc2_w 3604741482169619
      // d0a: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0f: goto d6a
      // d12: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d15: athrow
      // d16: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d19: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // d1c: iload 6
      // d1e: iload 10
      // d20: bipush 0
      // d21: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // d24: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d27: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // d2a: ldc2_w 3604741482169619
      // d2d: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d32: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d35: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // d38: iload 6
      // d3a: iload 20
      // d3c: bipush 0
      // d3d: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // d40: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d43: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // d46: ldc2_w 3604741482169619
      // d49: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4e: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d51: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // d54: iload 6
      // d56: iload 10
      // d58: bipush 0
      // d59: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // d5c: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // d5f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // d62: ldc2_w 3604741482169619
      // d65: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6a: sipush 28475
      // d6d: ldc2_w 5157068862308580553
      // d70: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // d73: bipush 5
      // d74: sipush 20099
      // d77: ldc2_w 6692926617386540338
      // d7a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // d7d: iand
      // d7e: iushr
      // d7f: sipush 9959
      // d82: ldc2_w 6525725525655696733
      // d85: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // d88: sipush 22228
      // d8b: ldc2_w 8506554695646397817
      // d8e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // d91: bipush 5
      // d92: sipush 20099
      // d95: ldc2_w 6692926617386540338
      // d98: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // d9b: iand
      // d9c: isub
      // d9d: ishl
      // d9e: ior
      // d9f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // da2: ixor
      // da3: istore 9
      // da5: bipush 1
      // da6: istore 16
      // da8: goto dab
      // dab: iload 16
      // dad: ifne db7
      // db0: goto e7e
      // db3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // db6: athrow
      // db7: aload 0
      // db8: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$bxmWd09RVq1zNmfBkCXWNZX3YwN298StzJ25EO0o3l3caYv6vxy91v7bPcROgd4H14RfNWpvTVUuKCNsO5oWU17ZPfA9TvGTb Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // dbb: sipush 3221
      // dbe: ldc2_w 3367442452666326812
      // dc1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // dc4: sipush 4230
      // dc7: ldc2_w 4445175845418271488
      // dca: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // dcd: iushr
      // dce: sipush 14522
      // dd1: ldc2_w 8762957135299488536
      // dd4: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // dd7: sipush 6156
      // dda: ldc2_w 261262900844989326
      // ddd: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // de0: ishl
      // de1: ior
      // de2: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // de5: ixor
      // de6: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // de9: sipush 21600
      // dec: ldc2_w 3942475234448885712
      // def: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // df2: iand
      // df3: isub
      // df4: sipush 20099
      // df7: ldc2_w 6692926617386540338
      // dfa: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // dfd: ishl
      // dfe: sipush 14522
      // e01: ldc2_w 8762957135299488536
      // e04: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e07: sipush 4230
      // e0a: ldc2_w 4445175845418271488
      // e0d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e10: iushr
      // e11: sipush 14522
      // e14: ldc2_w 8762957135299488536
      // e17: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e1a: sipush 6156
      // e1d: ldc2_w 261262900844989326
      // e20: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e23: ishl
      // e24: ior
      // e25: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // e28: ixor
      // e29: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // e2c: sipush 21600
      // e2f: ldc2_w 3942475234448885712
      // e32: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e35: iand
      // e36: isub
      // e37: sipush 3439
      // e3a: ldc2_w 6737075431989976784
      // e3d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e40: iushr
      // e41: ior
      // e42: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // e45: sipush 17619
      // e48: ldc2_w 4047697617706145603
      // e4b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // e4e: ishl
      // e4f: ixor
      // e50: ldc2_w 6237233959974946
      // e53: invokedynamic Þ (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e58: iinc 9 1
      // e5b: iload 9
      // e5d: aload 0
      // e5e: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$xMHS4CN3Es5AQw0HRyQp7zIYc2ppTIehAuoyWqQqv3bIikqehXzm32Cenno7ya9mbWRVsozpz4HjL2dubalW8PUgTdFOV8DDq Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // e61: ldc2_w 7405560795712704
      // e64: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e69: checkcast java/lang/Integer
      // e6c: ldc2_w 6107920644735878
      // e6f: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e74: if_icmplt e7e
      // e77: goto e84
      // e7a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // e7d: athrow
      // e7e: iinc 10 1
      // e81: goto 3e9
      // e84: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$4plkXH9wxWJDEtobnQ2FdD6yWd7882h4InqwOcVZnQhkg9O0YoQmLJZnwQsREe67a5G1WT9yLl50lY3uJiD5Uh07N5GkbgX3x Z
      // 04: ifeq 2a
      // 07: aload 1
      // 08: ldc2_w 6403324974983099
      // 0b: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10: ldc2_w 6578815415004889
      // 13: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ldc2_w 5713633416353518
      // 1b: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq 2f
      // 23: goto 2a
      // 26: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 29: athrow
      // 2a: return
      // 2b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2e: athrow
      // 2f: aload 0
      // 30: aload 1
      // 31: ldc2_w 6403324974983099
      // 34: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: putfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$Z8n2MhFW16zQ6vEAIQdmeeRwueMZmS6ldH4q4hykACH8ha2CbDlDyfODYKEte5ORmJZPL0a3RTCvMrmJ0qSP7Yxq5X1jk49Dx Lnet/minecraft/screen/slot/Slot;
      // 3c: return
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc var1
   ) {
      this.m$$YyuI8cq6JhuKMWf3G2DwVShBHGYodZHI03wrwCZLST5ZMg9aC4zfH0eSnkwb7oxFLd6vAFWZum5xxYnDmDFLVGxCj249ZWI00 = var1;
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Slot param1, Slot param2, ItemStack param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 03: getfield net/minecraft/client/MinecraftClient.field_1755 Lnet/minecraft/client/gui/screen/Screen;
      // 06: checkcast me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5
      // 09: astore 4
      // 0b: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$938hKUBT2BckLeRJnQqp66Sk1RDTAmjeUedimgVBKngm3AMyqHbjgAa3lRwLGO6BmpTRNtfqdEJTbnpiyDC4May6qp8TPv2ZS Z
      // 0e: ifne 29
      // 11: aload 4
      // 13: ifnonnull 29
      // 16: goto 1d
      // 19: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1c: athrow
      // 1d: new java/lang/AssertionError
      // 20: dup
      // 21: invokespecial java/lang/AssertionError.<init> ()V
      // 24: athrow
      // 25: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 28: athrow
      // 29: aload 0
      // 2a: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$nVlfbHHcNvN9mwNh9YCeE9j9lRNlKAVD4Iujq0TY7HLo1rZPr8V61kifHZXXLCs1VBatxBMa6svbiaISXJL1B1vGnSFpWHC9p Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 2d: ldc2_w 7405560795712704
      // 30: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: checkcast java/lang/Boolean
      // 38: ldc2_w 7643166072726508
      // 3b: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq 9d
      // 43: aload 0
      // 44: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g Ljava/util/List;
      // 47: new me/mioclient/m$$1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv
      // 4a: dup
      // 4b: aload 3
      // 4c: new me/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8
      // 4f: dup
      // 50: aload 4
      // 52: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getX ()I 1
      // 57: aload 1
      // 58: getfield net/minecraft/screen/slot/Slot.field_7873 I
      // 5b: iadd
      // 5c: aload 4
      // 5e: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getY ()I 1
      // 63: aload 1
      // 64: getfield net/minecraft/screen/slot/Slot.field_7872 I
      // 67: iadd
      // 68: invokespecial me/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8.<init> (II)V
      // 6b: new me/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8
      // 6e: dup
      // 6f: aload 4
      // 71: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getX ()I 1
      // 76: aload 2
      // 77: getfield net/minecraft/screen/slot/Slot.field_7873 I
      // 7a: iadd
      // 7b: aload 4
      // 7d: invokeinterface me/mioclient/mixin/m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5.getY ()I 1
      // 82: aload 2
      // 83: getfield net/minecraft/screen/slot/Slot.field_7872 I
      // 86: iadd
      // 87: invokespecial me/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8.<init> (II)V
      // 8a: invokespecial me/mioclient/m$$1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv.<init> (Lnet/minecraft/item/ItemStack;Lme/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8;Lme/mioclient/m$$HjtzBB83GH0dRXLC6D63ONdC88CsZ2SCjJzpWo5T2reDeU9L0VXYaVH7YaUlVPpuPLDn5gcuk77rLGl5TuJmR7w66WMimcId8;)V
      // 8d: ldc2_w 5934921525409199
      // 90: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: pop
      // 96: goto 9d
      // 99: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 9c: athrow
      // 9d: return
   }

   public Map m$$6VJBCIUJtCK1UmG823rlqYMnQEqnrOPUlVjIW4FvRdO8LuH0sJcFiCLC5YPw5KszjLTbzIbdFP1bKolNfoazSmzk77YmcOGW1(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/HashMap
      // 003: dup
      // 004: invokespecial java/util/HashMap.<init> ()V
      // 007: astore 3
      // 008: bipush 0
      // 009: istore 4
      // 00b: iload 4
      // 00d: sipush 12203
      // 010: ldc2_w 2050401866246700054
      // 013: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 016: iload 2
      // 017: bipush 3
      // 018: ishl
      // 019: ixor
      // 01a: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01d: sipush 9882
      // 020: ldc2_w 3480391263863485704
      // 023: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 026: iushr
      // 027: iadd
      // 028: iload 2
      // 029: ixor
      // 02a: ldc2_w 7367833464419767
      // 02d: invokedynamic á (IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 035: isub
      // 036: if_icmpge 13b
      // 039: iload 4
      // 03b: iload 1
      // 03c: iadd
      // 03d: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 040: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 043: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 046: getfield net/minecraft/screen/ScreenHandler.field_7761 Lnet/minecraft/util/collection/DefaultedList;
      // 049: ldc2_w 4790008428009227
      // 04c: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: if_icmplt 062
      // 054: goto 05b
      // 057: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05a: athrow
      // 05b: goto 135
      // 05e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 061: athrow
      // 062: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 065: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 068: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 06b: iload 1
      // 06c: iload 4
      // 06e: iadd
      // 06f: ldc2_w 7718992359698085
      // 072: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 6578815415004889
      // 07a: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 5
      // 081: aload 5
      // 083: ldc2_w 3676297639222942
      // 086: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 5
      // 08d: ldc2_w 4499575708915612
      // 090: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: if_icmpge 135
      // 098: aload 5
      // 09a: ldc2_w 5713633416353518
      // 09d: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifne 135
      // 0a5: goto 0ac
      // 0a8: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: ldc2_w 7215871647571481
      // 0b1: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ifne 0c7
      // 0b9: goto 0c0
      // 0bc: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0bf: athrow
      // 0c0: goto 135
      // 0c3: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: ldc2_w 5556768975953531
      // 0cc: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/component/ComponentMap; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: astore 6
      // 0d3: new me/mioclient/m$$KcR3pBYeC19Y8Qn24indLRONxtu1ZvZo2PE2v8ul82ZzltR8FJAWeplACK8Oq7tOudLlx9JIpSawiPQjobfcAoy7mrQnRdGnh
      // 0d6: dup
      // 0d7: aload 5
      // 0d9: ldc2_w 4907887377445796
      // 0dc: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 6
      // 0e3: invokespecial me/mioclient/m$$KcR3pBYeC19Y8Qn24indLRONxtu1ZvZo2PE2v8ul82ZzltR8FJAWeplACK8Oq7tOudLlx9JIpSawiPQjobfcAoy7mrQnRdGnh.<init> (Lnet/minecraft/item/Item;Lnet/minecraft/component/ComponentMap;)V
      // 0e6: astore 7
      // 0e8: aload 3
      // 0e9: aload 7
      // 0eb: new java/util/ArrayList
      // 0ee: dup
      // 0ef: invokespecial java/util/ArrayList.<init> ()V
      // 0f2: ldc2_w 6625264385400829
      // 0f5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: pop
      // 0fb: aload 5
      // 0fd: ldc2_w 4499575708915612
      // 100: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: istore 8
      // 107: aload 3
      // 108: aload 7
      // 10a: ldc2_w 6533346922908393
      // 10d: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: checkcast java/util/List
      // 115: new me/mioclient/m$$lhgqNl4i4mXKiRzhmhaAi40WDXpYdKYKzosFsaZpYCQJZVWpMhosyal5uH8Ig5NS1asLmTIHewmVGCAmz4wAvYouvSoIr1y4v
      // 118: dup
      // 119: iload 1
      // 11a: iload 4
      // 11c: iadd
      // 11d: iload 8
      // 11f: aload 5
      // 121: ldc2_w 3676297639222942
      // 124: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: invokespecial me/mioclient/m$$lhgqNl4i4mXKiRzhmhaAi40WDXpYdKYKzosFsaZpYCQJZVWpMhosyal5uH8Ig5NS1asLmTIHewmVGCAmz4wAvYouvSoIr1y4v.<init> (III)V
      // 12c: ldc2_w 5934921525409199
      // 12f: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: pop
      // 135: iinc 4 1
      // 138: goto 00b
      // 13b: aload 3
      // 13c: areturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var1
   ) {
      f<"Þ">(
         this.m$$MPcgZjk023QEKrX8HJZhowh1X5rHZsrSEGkRpugzAxOrnRY89ZAzQ3vajQ1xpzT16dofi6R6dZC7rgFE7HQsmLKmEUIfcjPZ9,
         (
               ~(
                     (
                           (b(10135, 4767954535480308773L) & b(21600, 3942475234448885712L)) << b(1713, 4368165924135048506L)
                              | b(2618, 1994538896643004866L) >>> b(1713, 4368165924135048506L) & b(21600, 3942475234448885712L)
                        )
                        - (
                           ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(21600, 3942475234448885712L)
                        )
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> b(1713, 4368165924135048506L)
                     & b(21600, 3942475234448885712L)
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  & b(21600, 3942475234448885712L)
            ),
         6237233959974946L
      );
      f<"Þ">(this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g, 6767254231497223L);
   }

   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(int param1, List param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: sipush 9678
      // 003: ldc2_w 6249411628340721256
      // 006: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 009: sipush 23350
      // 00c: ldc2_w 3876395016696678567
      // 00f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 012: ixor
      // 013: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 016: iload 3
      // 017: ixor
      // 018: isub
      // 019: iload 3
      // 01a: sipush 4911
      // 01d: ldc2_w 1584266524552331450
      // 020: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 023: iadd
      // 024: ixor
      // 025: sipush 4424
      // 028: ldc2_w 665977984007996116
      // 02b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 02e: iushr
      // 02f: sipush 25248
      // 032: ldc2_w 405336403725775167
      // 035: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 038: sipush 7182
      // 03b: ldc2_w 3205219023694237685
      // 03e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 041: ixor
      // 042: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 045: iload 3
      // 046: ixor
      // 047: isub
      // 048: iload 3
      // 049: sipush 4911
      // 04c: ldc2_w 1584266524552331450
      // 04f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 052: iadd
      // 053: ixor
      // 054: sipush 6995
      // 057: ldc2_w 4894118100590758128
      // 05a: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 05d: ishl
      // 05e: ior
      // 05f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 062: sipush 4230
      // 065: ldc2_w 4445175845418271488
      // 068: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 06b: iadd
      // 06c: ixor
      // 06d: ldc2_w 6897643736187634
      // 070: invokedynamic á (IJ)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: istore 4
      // 077: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 07a: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 07d: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 080: iload 1
      // 081: ldc2_w 7718992359698085
      // 084: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 5
      // 08b: aload 5
      // 08d: ldc2_w 6578815415004889
      // 090: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w 7215871647571481
      // 098: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifne 0a5
      // 0a0: return
      // 0a1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a4: athrow
      // 0a5: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0a8: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ab: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 0ae: getfield net/minecraft/screen/ScreenHandler.field_7763 I
      // 0b1: istore 6
      // 0b3: aload 5
      // 0b5: ldc2_w 6578815415004889
      // 0b8: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 3676297639222942
      // 0c0: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: istore 7
      // 0c7: bipush 0
      // 0c8: istore 8
      // 0ca: iload 4
      // 0cc: ifne 0f1
      // 0cf: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0d2: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 0d5: iload 6
      // 0d7: iload 1
      // 0d8: bipush 0
      // 0d9: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 0dc: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0df: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0e2: ldc2_w 3604741482169619
      // 0e5: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: goto 0f1
      // 0ed: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0f0: athrow
      // 0f1: aload 2
      // 0f2: ldc2_w 4510033635233272
      // 0f5: invokedynamic Þ (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: astore 9
      // 0fc: aload 9
      // 0fe: ldc2_w 6997338783048776
      // 101: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ifeq 46c
      // 109: aload 9
      // 10b: ldc2_w 5086774542038667
      // 10e: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: checkcast me/mioclient/m$$lhgqNl4i4mXKiRzhmhaAi40WDXpYdKYKzosFsaZpYCQJZVWpMhosyal5uH8Ig5NS1asLmTIHewmVGCAmz4wAvYouvSoIr1y4v
      // 116: astore 10
      // 118: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 11b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 11e: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 121: aload 10
      // 123: sipush 2284
      // 126: ldc2_w 2905551695903595364
      // 129: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 12c: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 12f: bipush 4
      // 130: ishl
      // 131: ixor
      // 132: iload 3
      // 133: iadd
      // 134: bipush 5
      // 135: iushr
      // 136: sipush 21922
      // 139: ldc2_w 1998554195933414997
      // 13c: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 13f: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 142: bipush 4
      // 143: ishl
      // 144: ixor
      // 145: iload 3
      // 146: iadd
      // 147: sipush 30782
      // 14a: ldc2_w 1348406240674474887
      // 14d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 150: ishl
      // 151: ior
      // 152: iload 3
      // 153: sipush 17619
      // 156: ldc2_w 4047697617706145603
      // 159: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 15c: iushr
      // 15d: ixor
      // 15e: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 161: isub
      // 162: ldc2_w 7296137053462507
      // 165: invokedynamic Þ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc2_w 7718992359698085
      // 16d: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: astore 5
      // 174: iload 4
      // 176: ifeq 19b
      // 179: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 17c: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 17f: iload 6
      // 181: iload 1
      // 182: bipush 0
      // 183: getstatic net/minecraft/screen/slot/SlotActionType.field_7794 Lnet/minecraft/screen/slot/SlotActionType;
      // 186: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 189: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 18c: ldc2_w 3604741482169619
      // 18f: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: goto 1fe
      // 197: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 19a: athrow
      // 19b: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 19e: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 1a1: iload 6
      // 1a3: aload 10
      // 1a5: sipush 21922
      // 1a8: ldc2_w 1998554195933414997
      // 1ab: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1ae: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b1: bipush 4
      // 1b2: ishl
      // 1b3: ixor
      // 1b4: iload 3
      // 1b5: iadd
      // 1b6: bipush 5
      // 1b7: iushr
      // 1b8: sipush 21922
      // 1bb: ldc2_w 1998554195933414997
      // 1be: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1c1: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c4: bipush 4
      // 1c5: ishl
      // 1c6: ixor
      // 1c7: iload 3
      // 1c8: iadd
      // 1c9: sipush 14554
      // 1cc: ldc2_w 4906151084120255278
      // 1cf: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1d2: ishl
      // 1d3: ior
      // 1d4: iload 3
      // 1d5: sipush 17619
      // 1d8: ldc2_w 4047697617706145603
      // 1db: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 1de: iushr
      // 1df: ixor
      // 1e0: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1e3: isub
      // 1e4: ldc2_w 7296137053462507
      // 1e7: invokedynamic Þ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: bipush 0
      // 1ed: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 1f0: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 1f3: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 1f6: ldc2_w 3604741482169619
      // 1f9: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 10
      // 200: sipush 8004
      // 203: ldc2_w 5519743162809912507
      // 206: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 209: sipush 29017
      // 20c: ldc2_w 2455956296324407977
      // 20f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 212: ixor
      // 213: bipush 5
      // 214: iushr
      // 215: sipush 960
      // 218: ldc2_w 858571299682422895
      // 21b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 21e: sipush 17270
      // 221: ldc2_w 1087173769483473119
      // 224: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 227: ixor
      // 228: sipush 14554
      // 22b: ldc2_w 4906151084120255278
      // 22e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 231: ishl
      // 232: ior
      // 233: iload 3
      // 234: bipush 3
      // 235: iand
      // 236: iadd
      // 237: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 23a: bipush 2
      // 23b: sipush 17619
      // 23e: ldc2_w 4047697617706145603
      // 241: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 244: ishl
      // 245: iand
      // 246: ixor
      // 247: iload 3
      // 248: bipush 1
      // 249: sipush 1713
      // 24c: ldc2_w 4368165924135048506
      // 24f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 252: ishl
      // 253: iand
      // 254: isub
      // 255: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 258: bipush 1
      // 259: sipush 23685
      // 25c: ldc2_w 2829086310531780369
      // 25f: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 262: ishl
      // 263: iand
      // 264: ixor
      // 265: ldc2_w 5147875710575542
      // 268: invokedynamic Þ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 10
      // 26f: sipush 28429
      // 272: ldc2_w 1223042182842678410
      // 275: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 278: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27b: iload 3
      // 27c: ixor
      // 27d: iadd
      // 27e: sipush 6156
      // 281: ldc2_w 261262900844989326
      // 284: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 287: sipush 4230
      // 28a: ldc2_w 4445175845418271488
      // 28d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 290: iadd
      // 291: ixor
      // 292: sipush 17140
      // 295: ldc2_w 1213443636922831212
      // 298: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 29b: iushr
      // 29c: sipush 12482
      // 29f: ldc2_w 3754025919704015662
      // 2a2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2a5: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2a8: iload 3
      // 2a9: ixor
      // 2aa: iadd
      // 2ab: sipush 6156
      // 2ae: ldc2_w 261262900844989326
      // 2b1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2b4: sipush 4230
      // 2b7: ldc2_w 4445175845418271488
      // 2ba: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2bd: iadd
      // 2be: ixor
      // 2bf: sipush 10757
      // 2c2: ldc2_w 4537131032677431690
      // 2c5: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2c8: ishl
      // 2c9: ior
      // 2ca: iload 3
      // 2cb: sipush 4230
      // 2ce: ldc2_w 4445175845418271488
      // 2d1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2d4: ishl
      // 2d5: isub
      // 2d6: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2d9: sipush 6156
      // 2dc: ldc2_w 261262900844989326
      // 2df: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2e2: iushr
      // 2e3: ixor
      // 2e4: ldc2_w 3843152292239682
      // 2e7: invokedynamic Þ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: isub
      // 2ed: istore 11
      // 2ef: aload 10
      // 2f1: aload 10
      // 2f3: sipush 13903
      // 2f6: ldc2_w 4296808544057140705
      // 2f9: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 2fc: sipush 7182
      // 2ff: ldc2_w 3205219023694237685
      // 302: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 305: ixor
      // 306: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 309: iload 3
      // 30a: ixor
      // 30b: isub
      // 30c: iload 3
      // 30d: sipush 4911
      // 310: ldc2_w 1584266524552331450
      // 313: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 316: iadd
      // 317: ixor
      // 318: sipush 10101
      // 31b: ldc2_w 8059565832488039660
      // 31e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 321: iushr
      // 322: sipush 9128
      // 325: ldc2_w 7451830565145489501
      // 328: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 32b: sipush 7182
      // 32e: ldc2_w 3205219023694237685
      // 331: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 334: ixor
      // 335: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 338: iload 3
      // 339: ixor
      // 33a: isub
      // 33b: iload 3
      // 33c: sipush 4911
      // 33f: ldc2_w 1584266524552331450
      // 342: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 345: iadd
      // 346: ixor
      // 347: sipush 10770
      // 34a: ldc2_w 765739056948492677
      // 34d: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 350: ishl
      // 351: ior
      // 352: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 355: sipush 4230
      // 358: ldc2_w 4445175845418271488
      // 35b: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 35e: iadd
      // 35f: ixor
      // 360: ldc2_w 3843152292239682
      // 363: invokedynamic Þ (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: iload 7
      // 36a: iadd
      // 36b: sipush 5110
      // 36e: ldc2_w 2109762659706437637
      // 371: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 374: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 377: iload 3
      // 378: ixor
      // 379: iadd
      // 37a: sipush 6156
      // 37d: ldc2_w 261262900844989326
      // 380: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 383: sipush 4230
      // 386: ldc2_w 4445175845418271488
      // 389: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 38c: iadd
      // 38d: ixor
      // 38e: sipush 25022
      // 391: ldc2_w 2259575727662264832
      // 394: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 397: iushr
      // 398: sipush 4998
      // 39b: ldc2_w 3897780186946863137
      // 39e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3a1: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3a4: iload 3
      // 3a5: ixor
      // 3a6: iadd
      // 3a7: sipush 6156
      // 3aa: ldc2_w 261262900844989326
      // 3ad: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3b0: sipush 4230
      // 3b3: ldc2_w 4445175845418271488
      // 3b6: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3b9: iadd
      // 3ba: ixor
      // 3bb: sipush 32545
      // 3be: ldc2_w 4257038383642635393
      // 3c1: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3c4: ishl
      // 3c5: ior
      // 3c6: iload 3
      // 3c7: sipush 4230
      // 3ca: ldc2_w 4445175845418271488
      // 3cd: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3d0: ishl
      // 3d1: isub
      // 3d2: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3d5: sipush 6156
      // 3d8: ldc2_w 261262900844989326
      // 3db: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.b (IJ)I
      // 3de: iushr
      // 3df: ixor
      // 3e0: ldc2_w 4593967095093922
      // 3e3: invokedynamic Þ (Ljava/lang/Object;IIJ)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: iload 7
      // 3ea: iload 11
      // 3ec: isub
      // 3ed: istore 7
      // 3ef: aload 0
      // 3f0: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3f3: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3f6: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 3f9: iload 1
      // 3fa: ldc2_w 7718992359698085
      // 3fd: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/screen/slot/Slot; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: aload 5
      // 404: aload 5
      // 406: ldc2_w 6578815415004889
      // 409: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: iload 11
      // 410: ldc2_w 6703722882689674
      // 413: invokedynamic Þ (Ljava/lang/Object;IJ)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: ldc2_w 6145723791472584
      // 41b: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 423: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 426: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 429: ldc2_w 6044030631023567
      // 42c: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ldc2_w 5713633416353518
      // 434: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: ifne 46c
      // 43c: iinc 8 1
      // 43f: iload 8
      // 441: aload 0
      // 442: getfield me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$xMHS4CN3Es5AQw0HRyQp7zIYc2ppTIehAuoyWqQqv3bIikqehXzm32Cenno7ya9mbWRVsozpz4HjL2dubalW8PUgTdFOV8DDq Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 445: ldc2_w 7405560795712704
      // 448: invokedynamic Þ (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: checkcast java/lang/Integer
      // 450: ldc2_w 6107920644735878
      // 453: invokedynamic Þ (Ljava/lang/Object;J)I bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: if_icmplt 469
      // 45b: goto 462
      // 45e: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 461: athrow
      // 462: goto 46c
      // 465: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 468: athrow
      // 469: goto 0fc
      // 46c: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 46f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 472: getfield net/minecraft/client/network/ClientPlayerEntity.field_7512 Lnet/minecraft/screen/ScreenHandler;
      // 475: ldc2_w 6044030631023567
      // 478: invokedynamic Þ (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: ldc2_w 5713633416353518
      // 480: invokedynamic Þ (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: ifne 4b6
      // 488: iload 4
      // 48a: ifne 4b6
      // 48d: goto 494
      // 490: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 493: athrow
      // 494: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 497: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 49a: iload 6
      // 49c: iload 1
      // 49d: bipush 0
      // 49e: getstatic net/minecraft/screen/slot/SlotActionType.field_7790 Lnet/minecraft/screen/slot/SlotActionType;
      // 4a1: getstatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4a4: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 4a7: ldc2_w 3604741482169619
      // 4aa: invokedynamic Þ (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: goto 4b6
      // 4b2: invokestatic me/mioclient/m$$Hf7ZpgvqxbEQ9wxGWYXkKk1c25WgKlOZgaM1QH85Rx7GTvPyD54y8wH3GslSnAZwvj0WfKaNLbpSJnzWJlhZG1oMD1jOlA5qi.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4b5: athrow
      // 4b6: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void onRender(uSNicg0NJYEcMsWa7gfqPBgwvhw7goEYx6X2ubP85hALvWhClAy6Hi2fdwMBzk36lwLQI71zRrpMFbIBJqMRDw809N0CQ6kgz var1) {
      synchronized (this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g) {
         f<"Þ">(
            this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g,
            1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv::m$$rUrL3Hmggzvi1yr2na8jzJbwf26QBE5WI9Jp9Ya9OOXd6UtG5NhghdsvOXStLwyV6AAcSMXQIHdv8M5lXnVLmQjTPb3dHiDKr,
            6327626736685448L
         );
         Iterator var3 = f<"Þ">(this.m$$yMANyQCHJjzdeF0XMNCNpDmt0O3kYek6fyKBnWQPxh3M8yOlCqgvdFNipw8HJ2Mx063bYJOuoT9PWSWUBq6kCZCRVbBNLwZ3g, 4510033635233272L);

         while (f<"Þ">(var3, 6997338783048776L)) {
            1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv var4 = (1Bl2pXWg2w1SHL6FNv55la0bzObUhXR0IGBFlDcbVd3aJxKx8ruErnv7EstjPywL2I4m5FT8ANhgqDQfmJWzADBQBIZKGtJLv)f<"Þ">(
               var3, 5086774542038667L
            );
            f<"Þ">(
               var4,
               f<"Þ">(var1, 4215810043976490L),
               b(20881, 3609054421874000401L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & b(26549, 7307167909842711577L)
                     )
                     + (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> b(19785, 6440098930370567879L)
                           & b(21600, 3942475234448885712L)
                     )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
               5596692835276833L
            );
         }
      }
   }

   public vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc m$$AyADg0UdtiNPJeLDI2QBBIjozC7GPbjwEwmsbkzk3CpKpMMfzbu8G4zEZDJRAiKzm5SdmPsW1NVspkXtXpXJgJ8NlUNt7UrdT(
      int var1
   ) {
      return this.m$$YyuI8cq6JhuKMWf3G2DwVShBHGYodZHI03wrwCZLST5ZMg9aC4zfH0eSnkwb7oxFLd6vAFWZum5xxYnDmDFLVGxCj249ZWI00;
   }

   public static String m$$usQRsniIyOOYuOl6fVfUyO1jvkagFBHs0qEwdsOXHBjDs55FhPKGNbU2KFp7ael6sxciW4mwAzPX2FUhPNExHeKCOogaWsUy7(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{75, -61, -44, -124, 27, 49, -18, 19, 97, -50, 12, -87, -89, -60};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
