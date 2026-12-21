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
import me.mioclient.m..2sarOl475rTOnOtQ2mmZ96q7JkloyxBRwa1vQ2ShOiBKEwJoZZcMhyPDF8V87MaYPnE3WSoEbmBNISKaf3DdODsSMBkvBEFuY;
import me.mioclient.m..3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..HEIkjFSwst8n7ELevJ3jFv29SZXjrTHxloyX37oXX2GtbyyXVJP3iw16NGxOoaYXRlUlmobwmhGZMLWb3qhzoeFMoK4t4Y3kU;
import me.mioclient.m..PKM4JSpzZZ7gRMcRwfIb7klkhxV76tusm1ouFL1aDCS9KK9cGUgWzd8g8RxxngsuHB1n9xp4EPbUpyDriYb2UBLZSUa6qC1Gn;
import me.mioclient.m..RTC62XVhqw1KkUj7jdwfx1CGu9l56xG0s3smzAbemPTos8feVIIe5RCmBJB2dEazz1HyQ92PIi6DKz0GqiL9yjlwRxpCL9WpB;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mY8K6XkAwHrfnzKJRfQNi6RugEBfTLS7mgUAw8i6LTrv3YNuKZQdP4Th4RlJhw29Wn8UKA4t5QtcANLkd1648zjUQMqprM2f4;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import net.minecraft.util.InvalidIdentifierException;

public class m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb
   extends RTC62XVhqw1KkUj7jdwfx1CGu9l56xG0s3smzAbemPTos8feVIIe5RCmBJB2dEazz1HyQ92PIi6DKz0GqiL9yjlwRxpCL9WpB {
   public static final nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW m$$cN6to5YmLaK5kh1tKOKzBJGMiO8Z1YlP6cOqbYcKLq4ws7e9LGGCVxyi36zDX8i5fSQJ68pqxglxAwMn7hhyCBrG0B8STFtcb;
   public static final 2sarOl475rTOnOtQ2mmZ96q7JkloyxBRwa1vQ2ShOiBKEwJoZZcMhyPDF8V87MaYPnE3WSoEbmBNISKaf3DdODsSMBkvBEFuY m$$nGBwLYrhey4MX4hsG248nNc5y3JPBsTXtyf3ReiwWqOmguXEYACKSYU9zHwXKuV8XsbTtk39QHtHX8wEXDYZTtVPe7SYL1uyV;
   public static final PKM4JSpzZZ7gRMcRwfIb7klkhxV76tusm1ouFL1aDCS9KK9cGUgWzd8g8RxxngsuHB1n9xp4EPbUpyDriYb2UBLZSUa6qC1Gn m$$meU4sY9zzjgd64kwoDZ0hm0dvEIkGFDIQtACLUZsm6Vlvfd3Ba58JEbhC9Afq0P30oWl3N5bX5kl4YzDJ152HcXPHhyflFNMh;
   public static mY8K6XkAwHrfnzKJRfQNi6RugEBfTLS7mgUAw8i6LTrv3YNuKZQdP4Th4RlJhw29Wn8UKA4t5QtcANLkd1648zjUQMqprM2f4 m$$ogoMiqff1nJ85quTSZ4IAZ0nK5uBijCessR72XfWgxczaoPGNKJ3LXOXNS4boN3NZE7Ij91APGrKVABkZtiNVovN6bo1qratD;
   public static 3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl jesus;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$OPSlRJmYoxXmll5OfuKC5hwNXi4napLKhIgowzDt0BmwWtVRyUwNgS65rGq2flaWdXJVfU7CMH63ZCldHEKOG4D5ZbCbPY5e6;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$GxF7altroRJyDONMdl6MrKhinxy4XwEBpSLZi1IR0ZKCWK6rxRMshx6PpLsITe5rGHo4JJdYvW1rNPI3DBNpb58RMmY9P5QG7;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$CkmrjugZTWgwaUGkXJfbcJxmtWOHZuPhohw29euJK5SgYpUajRNvAvlrmVT8iy4njGLGvsztylD4P1GjkDctvXalbx2GReWDh;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$AByUdULr6f1MLAUVbYkWL47pABaTSXKYJF6xeqD4iWbq7P20jejekqKFg5wfsP5KNbUtRSIoK5ZZDNcQjqmU4hlFPjDV1Nip6;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$3IvQANI4ws1oIka1Y3O7RyNpnHj7i7KWSR2VEVY6PKnLKFRFVjlUALMKki4oVvGETw64AmEOmMpU4bG6qE873LlAyBueWS3ao;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Ls2DTbOUbFr0ICMj0DMx2hhjrOxDlmJ2bSSBNvT53qqCK91FynpwK0f6xvw9O6Q2N4nuMRu1hvdy7GV47thGwI3Ru6i2YcsX8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$AeB75yA9Zkr7ZNZupb6Pe5VVQloWhAdqjEA2IZQ4HfM6gbs4vaZXouoLghLSNXXRBVGhIDZMRno6sZyTjhlUgwj6yx9Vza0ZZ;
   public boolean m$$H2rkoNUNR16vCuBZcWTzyNpeyj6kGrSWSO2t5rlwo4BJ7qgxux0qJEjuBnrie0y1gHOLDX00abtgHdSiqIPxm0Yayj8PUwFqh;
   public boolean m$$DksgJITz2GcEVI2dlZVoU6FS0KsSfstIg9DRNa0TLqwBJi9Q6CnGH6Q99QMNqIha0kvURRmAWlHAw1AYqfjhLZw26fiUqCMuz;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] g;
   public static final String[] h;
   public static final long[] i;
   public static final Integer[] j;
   public static final long[] m;
   public static final Long[] n;
   public static final Object[] q = new Object[34];
   public static final String[] r = new String[34];

   public m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb() {
      super(
         d(28493, -5173),
         d(28492, 1297),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$fiYtL4wupaCq0ZXNpLGDIXeBpdaxQjEl11X8wPEtDFV8ma5LDmu3LQ8PEZAffyJ1gzjlPx6Dnyql3o5hu2w19Zk62m9SBHgus,
         new String[0]
      );
      g<"ø">(this, 1816213131025074L);
      g<"ø">(2144298449284236L).chatControl.value = g<"ø">(false, 1712187003340374L);
      g<"o">(m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg, this, 1583838923255651L);
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      HEIkjFSwst8n7ELevJ3jFv29SZXjrTHxloyX37oXX2GtbyyXVJP3iw16NGxOoaYXRlUlmobwmhGZMLWb3qhzoeFMoK4t4Y3kU param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: sipush 10567
      // 004: ldc2_w 2347968755699572512
      // 007: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.c (IJ)J
      // 00a: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 00d: bipush 119
      // 00f: ldc2_w 6472314571370183665
      // 012: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 015: iand
      // 016: i2l
      // 017: lsub
      // 018: l2i
      // 019: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 01c: sipush 24052
      // 01f: ldc2_w 2703013189390657143
      // 022: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 025: iushr
      // 026: sipush 3278
      // 029: ldc2_w 7027279629064025926
      // 02c: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 02f: iand
      // 030: sipush 3278
      // 033: ldc2_w 7027279629064025926
      // 036: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 039: iand
      // 03a: ixor
      // 03b: sipush 26518
      // 03e: ldc2_w 9109887110281649161
      // 041: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 044: ishl
      // 045: sipush 25751
      // 048: ldc2_w 6828410012728038131
      // 04b: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.c (IJ)J
      // 04e: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 051: sipush 26518
      // 054: ldc2_w 9109887110281649161
      // 057: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 05a: iushr
      // 05b: sipush 3278
      // 05e: ldc2_w 7027279629064025926
      // 061: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 064: iand
      // 065: i2l
      // 066: lsub
      // 067: l2i
      // 068: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 06b: sipush 3278
      // 06e: ldc2_w 7027279629064025926
      // 071: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 074: iand
      // 075: sipush 3278
      // 078: ldc2_w 7027279629064025926
      // 07b: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 07e: iand
      // 07f: ixor
      // 080: ior
      // 081: ldc2_w 2201239765157801
      // 084: invokedynamic o (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w 2144298449284236
      // 08c: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: getfield baritone/api/Settings.disconnectOnArrival Lbaritone/api/Settings$Setting;
      // 094: aload 0
      // 095: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$GxF7altroRJyDONMdl6MrKhinxy4XwEBpSLZi1IR0ZKCWK6rxRMshx6PpLsITe5rGHo4JJdYvW1rNPI3DBNpb58RMmY9P5QG7 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 098: ldc2_w 2102768580441829
      // 09b: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 0a3: ldc2_w 2144298449284236
      // 0a6: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: getfield baritone/api/Settings.freeLook Lbaritone/api/Settings$Setting;
      // 0ae: aload 0
      // 0af: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$OPSlRJmYoxXmll5OfuKC5hwNXi4napLKhIgowzDt0BmwWtVRyUwNgS65rGq2flaWdXJVfU7CMH63ZCldHEKOG4D5ZbCbPY5e6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0b2: ldc2_w 2102768580441829
      // 0b5: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 0bd: ldc2_w 2144298449284236
      // 0c0: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: getfield baritone/api/Settings.blockFreeLook Lbaritone/api/Settings$Setting;
      // 0c8: aload 0
      // 0c9: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$OPSlRJmYoxXmll5OfuKC5hwNXi4napLKhIgowzDt0BmwWtVRyUwNgS65rGq2flaWdXJVfU7CMH63ZCldHEKOG4D5ZbCbPY5e6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0cc: ldc2_w 2102768580441829
      // 0cf: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 0d7: ldc2_w 2144298449284236
      // 0da: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: getfield baritone/api/Settings.elytraFreeLook Lbaritone/api/Settings$Setting;
      // 0e2: aload 0
      // 0e3: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$OPSlRJmYoxXmll5OfuKC5hwNXi4napLKhIgowzDt0BmwWtVRyUwNgS65rGq2flaWdXJVfU7CMH63ZCldHEKOG4D5ZbCbPY5e6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0e6: ldc2_w 2102768580441829
      // 0e9: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 0f1: ldc2_w 2144298449284236
      // 0f4: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: getfield baritone/api/Settings.censorCoordinates Lbaritone/api/Settings$Setting;
      // 0fc: aload 0
      // 0fd: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$AByUdULr6f1MLAUVbYkWL47pABaTSXKYJF6xeqD4iWbq7P20jejekqKFg5wfsP5KNbUtRSIoK5ZZDNcQjqmU4hlFPjDV1Nip6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 100: ldc2_w 2102768580441829
      // 103: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 10b: ldc2_w 2144298449284236
      // 10e: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: getfield baritone/api/Settings.censorRanCommands Lbaritone/api/Settings$Setting;
      // 116: aload 0
      // 117: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$AByUdULr6f1MLAUVbYkWL47pABaTSXKYJF6xeqD4iWbq7P20jejekqKFg5wfsP5KNbUtRSIoK5ZZDNcQjqmU4hlFPjDV1Nip6 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 11a: ldc2_w 2102768580441829
      // 11d: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 125: aload 0
      // 126: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$3IvQANI4ws1oIka1Y3O7RyNpnHj7i7KWSR2VEVY6PKnLKFRFVjlUALMKki4oVvGETw64AmEOmMpU4bG6qE873LlAyBueWS3ao Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 129: ldc2_w 2102768580441829
      // 12c: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: checkcast java/lang/Boolean
      // 134: ldc2_w 2275404040690154
      // 137: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 368
      // 13f: aload 0
      // 140: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$Ls2DTbOUbFr0ICMj0DMx2hhjrOxDlmJ2bSSBNvT53qqCK91FynpwK0f6xvw9O6Q2N4nuMRu1hvdy7GV47thGwI3Ru6i2YcsX8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 143: ldc2_w 2102768580441829
      // 146: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: checkcast java/awt/Color
      // 14e: sipush 3178
      // 151: ldc2_w 1443908486223443939
      // 154: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 157: sipush 28870
      // 15a: ldc2_w 4594129155995126618
      // 15d: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 160: sipush 4263
      // 163: ldc2_w 4674723190199364386
      // 166: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 169: iand
      // 16a: iushr
      // 16b: sipush 26409
      // 16e: ldc2_w 635826494966062247
      // 171: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 174: sipush 11700
      // 177: ldc2_w 6734053324291020344
      // 17a: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 17d: sipush 16482
      // 180: ldc2_w 5539647865553058797
      // 183: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 186: sipush 27651
      // 189: ldc2_w 1788655031751890842
      // 18c: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 18f: iand
      // 190: isub
      // 191: ishl
      // 192: ior
      // 193: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 196: ixor
      // 197: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/awt/Color;I)Ljava/awt/Color;
      // 19a: astore 2
      // 19b: aload 0
      // 19c: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$AeB75yA9Zkr7ZNZupb6Pe5VVQloWhAdqjEA2IZQ4HfM6gbs4vaZXouoLghLSNXXRBVGhIDZMRno6sZyTjhlUgwj6yx9Vza0ZZ Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 19f: ldc2_w 2102768580441829
      // 1a2: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: checkcast java/awt/Color
      // 1aa: sipush 10889
      // 1ad: ldc2_w 3822610275915600130
      // 1b0: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 1b3: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b6: sipush 3278
      // 1b9: ldc2_w 7027279629064025926
      // 1bc: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 1bf: iand
      // 1c0: ixor
      // 1c1: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c4: sipush 26518
      // 1c7: ldc2_w 9109887110281649161
      // 1ca: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 1cd: ishr
      // 1ce: sipush 3278
      // 1d1: ldc2_w 7027279629064025926
      // 1d4: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 1d7: iand
      // 1d8: isub
      // 1d9: invokestatic me/mioclient/m$$g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk (Ljava/awt/Color;I)Ljava/awt/Color;
      // 1dc: astore 3
      // 1dd: ldc2_w 2144298449284236
      // 1e0: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: getfield baritone/api/Settings.colorBestPathSoFar Lbaritone/api/Settings$Setting;
      // 1e8: aload 2
      // 1e9: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 1ec: ldc2_w 2144298449284236
      // 1ef: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: getfield baritone/api/Settings.colorGoalBox Lbaritone/api/Settings$Setting;
      // 1f7: aload 3
      // 1f8: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 1fb: ldc2_w 2144298449284236
      // 1fe: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: getfield baritone/api/Settings.colorInvertedGoalBox Lbaritone/api/Settings$Setting;
      // 206: aload 3
      // 207: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 20a: ldc2_w 2144298449284236
      // 20d: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: getfield baritone/api/Settings.colorCurrentPath Lbaritone/api/Settings$Setting;
      // 215: aload 2
      // 216: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 219: ldc2_w 2144298449284236
      // 21c: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: getfield baritone/api/Settings.colorMostRecentConsidered Lbaritone/api/Settings$Setting;
      // 224: aload 2
      // 225: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 228: ldc2_w 2144298449284236
      // 22b: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: getfield baritone/api/Settings.colorBlocksToBreak Lbaritone/api/Settings$Setting;
      // 233: aload 2
      // 234: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 237: ldc2_w 2144298449284236
      // 23a: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: getfield baritone/api/Settings.colorBlocksToPlace Lbaritone/api/Settings$Setting;
      // 242: aload 2
      // 243: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 246: ldc2_w 2144298449284236
      // 249: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: getfield baritone/api/Settings.colorBlocksToWalkInto Lbaritone/api/Settings$Setting;
      // 251: aload 2
      // 252: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 255: ldc2_w 2144298449284236
      // 258: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: getfield baritone/api/Settings.colorNextPath Lbaritone/api/Settings$Setting;
      // 260: aload 2
      // 261: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 264: ldc2_w 2144298449284236
      // 267: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: getfield baritone/api/Settings.pathRenderLineWidthPixels Lbaritone/api/Settings$Setting;
      // 26f: sipush 14490
      // 272: ldc2_w 6003148878785053467
      // 275: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 278: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 27b: sipush 3278
      // 27e: ldc2_w 7027279629064025926
      // 281: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 284: iand
      // 285: ixor
      // 286: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 289: sipush 26518
      // 28c: ldc2_w 9109887110281649161
      // 28f: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 292: ishr
      // 293: sipush 3278
      // 296: ldc2_w 7027279629064025926
      // 299: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 29c: iand
      // 29d: isub
      // 29e: ldc2_w 1924105027034741
      // 2a1: invokedynamic ø (IJ)F bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w 1467455005708327
      // 2a9: invokedynamic ø (FJ)Ljava/lang/Float; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 2b1: ldc2_w 2144298449284236
      // 2b4: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: getfield baritone/api/Settings.goalRenderLineWidthPixels Lbaritone/api/Settings$Setting;
      // 2bc: sipush 32370
      // 2bf: ldc2_w 8660271099969291768
      // 2c2: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 2c5: bipush 5
      // 2c6: iushr
      // 2c7: sipush 17051
      // 2ca: ldc2_w 1723694247751678239
      // 2cd: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 2d0: sipush 3712
      // 2d3: ldc2_w 6419760313181975838
      // 2d6: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 2d9: ishl
      // 2da: ior
      // 2db: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2de: sipush 27651
      // 2e1: ldc2_w 1788655031751890842
      // 2e4: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 2e7: ishl
      // 2e8: ixor
      // 2e9: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 2ec: sipush 3278
      // 2ef: ldc2_w 7027279629064025926
      // 2f2: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 2f5: iand
      // 2f6: isub
      // 2f7: sipush 7839
      // 2fa: ldc2_w 7617476154779378946
      // 2fd: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 300: iushr
      // 301: sipush 17051
      // 304: ldc2_w 1723694247751678239
      // 307: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 30a: bipush 5
      // 30b: iushr
      // 30c: sipush 17051
      // 30f: ldc2_w 1723694247751678239
      // 312: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 315: sipush 13475
      // 318: ldc2_w 1152388065244155681
      // 31b: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 31e: ishl
      // 31f: ior
      // 320: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 323: sipush 27651
      // 326: ldc2_w 1788655031751890842
      // 329: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 32c: ishl
      // 32d: ixor
      // 32e: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 331: sipush 3278
      // 334: ldc2_w 7027279629064025926
      // 337: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 33a: iand
      // 33b: isub
      // 33c: sipush 30477
      // 33f: ldc2_w 890793739237411989
      // 342: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 345: ishl
      // 346: ior
      // 347: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 34a: sipush 26518
      // 34d: ldc2_w 9109887110281649161
      // 350: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 353: iushr
      // 354: ixor
      // 355: ldc2_w 1924105027034741
      // 358: invokedynamic ø (IJ)F bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: ldc2_w 1467455005708327
      // 360: invokedynamic ø (FJ)Ljava/lang/Float; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 368: aload 0
      // 369: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$CkmrjugZTWgwaUGkXJfbcJxmtWOHZuPhohw29euJK5SgYpUajRNvAvlrmVT8iy4njGLGvsztylD4P1GjkDctvXalbx2GReWDh Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 36c: ldc2_w 2102768580441829
      // 36f: invokedynamic o (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: checkcast java/lang/Boolean
      // 377: ldc2_w 2275404040690154
      // 37a: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: ifne 387
      // 382: return
      // 383: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 386: athrow
      // 387: ldc2_w 2144298449284236
      // 38a: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: getfield baritone/api/Settings.assumeStep Lbaritone/api/Settings$Setting;
      // 392: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$nGBwLYrhey4MX4hsG248nNc5y3JPBsTXtyf3ReiwWqOmguXEYACKSYU9zHwXKuV8XsbTtk39QHtHX8wEXDYZTtVPe7SYL1uyV Lme/mioclient/m$$2sarOl475rTOnOtQ2mmZ96q7JkloyxBRwa1vQ2ShOiBKEwJoZZcMhyPDF8V87MaYPnE3WSoEbmBNISKaf3DdODsSMBkvBEFuY;
      // 395: ldc2_w 1368129627351378
      // 398: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w 1712187003340374
      // 3a0: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 3a8: ldc2_w 2144298449284236
      // 3ab: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: getfield baritone/api/Settings.assumeExternalAutoTool Lbaritone/api/Settings$Setting;
      // 3b3: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$meU4sY9zzjgd64kwoDZ0hm0dvEIkGFDIQtACLUZsm6Vlvfd3Ba58JEbhC9Afq0P30oWl3N5bX5kl4YzDJ152HcXPHhyflFNMh Lme/mioclient/m$$PKM4JSpzZZ7gRMcRwfIb7klkhxV76tusm1ouFL1aDCS9KK9cGUgWzd8g8RxxngsuHB1n9xp4EPbUpyDriYb2UBLZSUa6qC1Gn;
      // 3b6: ldc2_w 1368129627351378
      // 3b9: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ldc2_w 1712187003340374
      // 3c1: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 3c9: ldc2_w 2144298449284236
      // 3cc: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: getfield baritone/api/Settings.assumeSafeWalk Lbaritone/api/Settings$Setting;
      // 3d4: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$ogoMiqff1nJ85quTSZ4IAZ0nK5uBijCessR72XfWgxczaoPGNKJ3LXOXNS4boN3NZE7Ij91APGrKVABkZtiNVovN6bo1qratD Lme/mioclient/m$$mY8K6XkAwHrfnzKJRfQNi6RugEBfTLS7mgUAw8i6LTrv3YNuKZQdP4Th4RlJhw29Wn8UKA4t5QtcANLkd1648zjUQMqprM2f4;
      // 3d7: ldc2_w 1368129627351378
      // 3da: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: ldc2_w 1712187003340374
      // 3e2: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 3ea: ldc2_w 2144298449284236
      // 3ed: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: getfield baritone/api/Settings.assumeWalkOnWater Lbaritone/api/Settings$Setting;
      // 3f5: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.jesus Lme/mioclient/m$$3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl;
      // 3f8: ldc2_w 1368129627351378
      // 3fb: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: ifeq 44f
      // 403: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.jesus Lme/mioclient/m$$3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl;
      // 406: sipush 21976
      // 409: ldc2_w 4959149651799764575
      // 40c: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 40f: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 412: sipush 3278
      // 415: ldc2_w 7027279629064025926
      // 418: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 41b: iand
      // 41c: ixor
      // 41d: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 420: sipush 26518
      // 423: ldc2_w 9109887110281649161
      // 426: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 429: ishr
      // 42a: sipush 3278
      // 42d: ldc2_w 7027279629064025926
      // 430: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 433: iand
      // 434: isub
      // 435: ldc2_w 2384648685331276
      // 438: invokedynamic o (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: ifeq 44f
      // 440: goto 447
      // 443: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 446: athrow
      // 447: bipush 1
      // 448: goto 450
      // 44b: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 44e: athrow
      // 44f: bipush 0
      // 450: ldc2_w 1712187003340374
      // 453: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 45b: return
   }

   public void m$$9sfxJ4aWZdbUF3WJTSmJWcz6ZLxVEoESlWJA1do0UDbKe8xaC2GuRzFicrKzgZvV7LaXlQCivTvV2HGMG75Qydtq5i083oOJ8(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc2_w 2144298449284236
      // 03: invokedynamic ø (J)Lbaritone/api/Settings; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08: getfield baritone/api/Settings.antiCheatCompatibility Lbaritone/api/Settings$Setting;
      // 0b: astore 2
      // 0c: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$cN6to5YmLaK5kh1tKOKzBJGMiO8Z1YlP6cOqbYcKLq4ws7e9LGGCVxyi36zDX8i5fSQJ68pqxglxAwMn7hhyCBrG0B8STFtcb Lme/mioclient/m$$nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW;
      // 0f: sipush 3100
      // 12: ldc2_w 1443373302519855737
      // 15: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.c (IJ)J
      // 18: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1b: sipush 16482
      // 1e: ldc2_w 5539647865553058797
      // 21: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 24: ishl
      // 25: i2l
      // 26: lxor
      // 27: iload 1
      // 28: sipush 16482
      // 2b: ldc2_w 5539647865553058797
      // 2e: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 31: iushr
      // 32: i2l
      // 33: lxor
      // 34: l2i
      // 35: ldc2_w 1482594385477126
      // 38: invokedynamic o (Ljava/lang/Object;IJ)Lme/mioclient/m$$bjVvlMg1bnLhLqY00jlb9mj7tvvlbmVfk74V0bZEeYIefQKbQZg7L3b7KtG3L0o13K1SDzlunSl06i7u4eATD8E0QLU7AxDP9; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: sipush 27724
      // 40: ldc2_w 3719745964173055948
      // 43: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 46: iload 1
      // 47: bipush 3
      // 48: ishl
      // 49: ixor
      // 4a: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 4d: sipush 16482
      // 50: ldc2_w 5539647865553058797
      // 53: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.b (IJ)I
      // 56: iushr
      // 57: iadd
      // 58: iload 1
      // 59: ixor
      // 5a: ldc2_w 1864278791877539
      // 5d: invokedynamic ø (IJ)I bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: getstatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 65: isub
      // 66: ldc2_w 1644148623831061
      // 69: invokedynamic o (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: istore 3
      // 6f: iload 3
      // 70: aload 0
      // 71: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$DksgJITz2GcEVI2dlZVoU6FS0KsSfstIg9DRNa0TLqwBJi9Q6CnGH6Q99QMNqIha0kvURRmAWlHAw1AYqfjhLZw26fiUqCMuz Z
      // 74: if_icmpeq af
      // 77: iload 3
      // 78: ifeq 9c
      // 7b: goto 82
      // 7e: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 81: athrow
      // 82: aload 0
      // 83: aload 2
      // 84: getfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // 87: checkcast java/lang/Boolean
      // 8a: ldc2_w 2275404040690154
      // 8d: invokedynamic o (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: putfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$H2rkoNUNR16vCuBZcWTzyNpeyj6kGrSWSO2t5rlwo4BJ7qgxux0qJEjuBnrie0y1gHOLDX00abtgHdSiqIPxm0Yayj8PUwFqh Z
      // 95: goto c7
      // 98: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 9b: athrow
      // 9c: aload 2
      // 9d: aload 0
      // 9e: getfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$H2rkoNUNR16vCuBZcWTzyNpeyj6kGrSWSO2t5rlwo4BJ7qgxux0qJEjuBnrie0y1gHOLDX00abtgHdSiqIPxm0Yayj8PUwFqh Z
      // a1: ldc2_w 1712187003340374
      // a4: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // ac: goto c7
      // af: iload 3
      // b0: ifeq c7
      // b3: aload 2
      // b4: bipush 0
      // b5: ldc2_w 1712187003340374
      // b8: invokedynamic ø (ZJ)Ljava/lang/Boolean; bsm=me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: putfield baritone/api/Settings$Setting.value Ljava/lang/Object;
      // c0: goto c7
      // c3: invokestatic me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // c6: athrow
      // c7: aload 0
      // c8: iload 3
      // c9: putfield me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb.m$$DksgJITz2GcEVI2dlZVoU6FS0KsSfstIg9DRNa0TLqwBJi9Q6CnGH6Q99QMNqIha0kvURRmAWlHAw1AYqfjhLZw26fiUqCMuz Z
      // cc: return
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      g();
      String[] var21 = new String[2];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"ylblScLCIxpbamnx7ToB",28488332>())
         .length();
      char var17 = 26;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label74: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var42 = 97;
            var10002 = var10003;
            int var27 = var10004;
            byte var49;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var49 = 97;
               var10006 = var22;
            } else {
               var42 = 97;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label74;
               }

               var10005 = var10003;
               var49 = 97;
               var10006 = var22;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var49 ^ switch (var22 % 7) {
                  case 0 -> 91;
                  case 1 -> 108;
                  case 2 -> 28;
                  case 3 -> 8;
                  case 4 -> 116;
                  case 5 -> 97;
                  default -> 35;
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
            g = var21;
            h = new String[2];
            long var8 = 1468488943099826561L;
            long[] var14 = new long[22];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"xn94bFP36fVSrS3XZ55y",141142139>())
               .length();
            byte var10 = 0;

            label58:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10)
                  .getBytes(
                     (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"iwEpTSiJcTIBNG3ufqT7",429814391>()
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
                           i = var14;
                           j = new Integer[22];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                              26823, 2953297441899696970L
                           );
                           long var0 = 5736576157959256918L;
                           long[] var6 = new long[4];
                           int var3 = 0;
                           String var4;
                           int var5 = (var4 = (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"WcycRdLEKbAEK88WJO0f",1389135202>())
                              .length();
                           byte var2 = 0;

                           label48:
                           while (true) {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2)
                                 .getBytes(
                                    (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"hRMpG9GsM0MSUNh9NaiB",1831782674>()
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
                                          m = var6;
                                          n = new Long[4];
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = g<"ø">(
                                             c(7408, 5852850416117803670L), 1981375782488345L
                                          );
                                          m$$cN6to5YmLaK5kh1tKOKzBJGMiO8Z1YlP6cOqbYcKLq4ws7e9LGGCVxyi36zDX8i5fSQJ68pqxglxAwMn7hhyCBrG0B8STFtcb = (nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                nSEZPg5ooQWw4v02JHtxvugLeGJPbJBll2Ekt9OPGf3NEngYPBzKnmhoM0VckBIgDUoC0q3IfQWoX3qo9iy708uWaT6lXQrxW.class
                                             );
                                          m$$nGBwLYrhey4MX4hsG248nNc5y3JPBsTXtyf3ReiwWqOmguXEYACKSYU9zHwXKuV8XsbTtk39QHtHX8wEXDYZTtVPe7SYL1uyV = (2sarOl475rTOnOtQ2mmZ96q7JkloyxBRwa1vQ2ShOiBKEwJoZZcMhyPDF8V87MaYPnE3WSoEbmBNISKaf3DdODsSMBkvBEFuY)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                2sarOl475rTOnOtQ2mmZ96q7JkloyxBRwa1vQ2ShOiBKEwJoZZcMhyPDF8V87MaYPnE3WSoEbmBNISKaf3DdODsSMBkvBEFuY.class
                                             );
                                          m$$meU4sY9zzjgd64kwoDZ0hm0dvEIkGFDIQtACLUZsm6Vlvfd3Ba58JEbhC9Afq0P30oWl3N5bX5kl4YzDJ152HcXPHhyflFNMh = (PKM4JSpzZZ7gRMcRwfIb7klkhxV76tusm1ouFL1aDCS9KK9cGUgWzd8g8RxxngsuHB1n9xp4EPbUpyDriYb2UBLZSUa6qC1Gn)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                PKM4JSpzZZ7gRMcRwfIb7klkhxV76tusm1ouFL1aDCS9KK9cGUgWzd8g8RxxngsuHB1n9xp4EPbUpyDriYb2UBLZSUa6qC1Gn.class
                                             );
                                          m$$ogoMiqff1nJ85quTSZ4IAZ0nK5uBijCessR72XfWgxczaoPGNKJ3LXOXNS4boN3NZE7Ij91APGrKVABkZtiNVovN6bo1qratD = (mY8K6XkAwHrfnzKJRfQNi6RugEBfTLS7mgUAw8i6LTrv3YNuKZQdP4Th4RlJhw29Wn8UKA4t5QtcANLkd1648zjUQMqprM2f4)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                mY8K6XkAwHrfnzKJRfQNi6RugEBfTLS7mgUAw8i6LTrv3YNuKZQdP4Th4RlJhw29Wn8UKA4t5QtcANLkd1648zjUQMqprM2f4.class
                                             );
                                          jesus = (3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
                                             .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
                                                3A6ZgZ289Su2Z8nxplERHFHgeUPigeMo8PCoOSnPSiUMVIC7a8luEGiV817HWaOqkAMrMTifKcL0zLcQgJuEFTiXeCHdMMMcl.class
                                             );
                                          return;
                                       }
                                       break;
                                    default:
                                       var10000[var33] = var54;
                                       if (var2 < var5) {
                                          continue label48;
                                       }

                                       var5 = (var4 = (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"h4iqSsoCQIYTucrJacTS",1488211613>())
                                          .length();
                                       var2 = 0;
                                 }

                                 byte var35 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var35, var2)
                                    .getBytes(
                                       (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"pYckl9QaQkSEB7Nenkbv",1212984399>()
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

                        var13 = (var12 = (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"4vSoqwylEEmsavdi47CN",594735082>())
                           .length();
                        var10 = 0;
                  }

                  byte var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10)
                     .getBytes(
                        (String).m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb<"WAbeMIK73s2WDojQkXXw",1802635477>()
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static String d(int var0, int var1) {
      int var2 = (var0 ^ 28492) & 65535;
      if (h[var2] == null) {
         char[] var3 = g[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 1;
            case 1 -> 40;
            case 2 -> 86;
            case 3 -> 254;
            case 4 -> 238;
            case 5 -> 169;
            case 6 -> 44;
            case 7 -> 190;
            case 8 -> 122;
            case 9 -> 191;
            case 10 -> 80;
            case 11 -> 185;
            case 12 -> 113;
            case 13 -> 14;
            case 14 -> 199;
            case 15 -> 9;
            case 16 -> 95;
            case 17 -> 240;
            case 18 -> 77;
            case 19 -> 104;
            case 20 -> 200;
            case 21 -> 223;
            case 22 -> 13;
            case 23 -> 129;
            case 24 -> 124;
            case 25 -> 73;
            case 26 -> 225;
            case 27 -> 79;
            case 28 -> 20;
            case 29 -> 92;
            case 30 -> 29;
            case 31 -> 43;
            case 32 -> 159;
            case 33 -> 26;
            case 34 -> 143;
            case 35 -> 65;
            case 36 -> 66;
            case 37 -> 226;
            case 38 -> 152;
            case 39 -> 8;
            case 40 -> 74;
            case 41 -> 102;
            case 42 -> 213;
            case 43 -> 109;
            case 44 -> 127;
            case 45 -> 118;
            case 46 -> 23;
            case 47 -> 27;
            case 48 -> 55;
            case 49 -> 220;
            case 50 -> 229;
            case 51 -> 71;
            case 52 -> 99;
            case 53 -> 90;
            case 54 -> 111;
            case 55 -> 186;
            case 56 -> 62;
            case 57 -> 5;
            case 58 -> 42;
            case 59 -> 165;
            case 60 -> 160;
            case 61 -> 28;
            case 62 -> 3;
            case 63 -> 94;
            case 64 -> 138;
            case 65 -> 239;
            case 66 -> 158;
            case 67 -> 57;
            case 68 -> 192;
            case 69 -> 4;
            case 70 -> 125;
            case 71 -> 255;
            case 72 -> 203;
            case 73 -> 6;
            case 74 -> 115;
            case 75 -> 54;
            case 76 -> 219;
            case 77 -> 193;
            case 78 -> 161;
            case 79 -> 181;
            case 80 -> 100;
            case 81 -> 41;
            case 82 -> 184;
            case 83 -> 248;
            case 84 -> 140;
            case 85 -> 58;
            case 86 -> 197;
            case 87 -> 168;
            case 88 -> 88;
            case 89 -> 112;
            case 90 -> 145;
            case 91 -> 46;
            case 92 -> 130;
            case 93 -> 19;
            case 94 -> 170;
            case 95 -> 196;
            case 96 -> 174;
            case 97 -> 148;
            case 98 -> 207;
            case 99 -> 163;
            case 100 -> 117;
            case 101 -> 119;
            case 102 -> 45;
            case 103 -> 233;
            case 104 -> 189;
            case 105 -> 194;
            case 106 -> 222;
            case 107 -> 0;
            case 108 -> 187;
            case 109 -> 173;
            case 110 -> 30;
            case 111 -> 126;
            case 112 -> 153;
            case 113 -> 147;
            case 114 -> 68;
            case 115 -> 217;
            case 116 -> 231;
            case 117 -> 72;
            case 118 -> 179;
            case 119 -> 123;
            case 120 -> 166;
            case 121 -> 120;
            case 122 -> 22;
            case 123 -> 103;
            case 124 -> 236;
            case 125 -> 178;
            case 126 -> 244;
            case 127 -> 82;
            case 128 -> 171;
            case 129 -> 116;
            case 130 -> 21;
            case 131 -> 182;
            case 132 -> 101;
            case 133 -> 110;
            case 134 -> 85;
            case 135 -> 25;
            case 136 -> 105;
            case 137 -> 221;
            case 138 -> 96;
            case 139 -> 70;
            case 140 -> 93;
            case 141 -> 156;
            case 142 -> 83;
            case 143 -> 150;
            case 144 -> 177;
            case 145 -> 146;
            case 146 -> 11;
            case 147 -> 175;
            case 148 -> 227;
            case 149 -> 38;
            case 150 -> 241;
            case 151 -> 69;
            case 152 -> 31;
            case 153 -> 204;
            case 154 -> 250;
            case 155 -> 2;
            case 156 -> 48;
            case 157 -> 76;
            case 158 -> 17;
            case 159 -> 81;
            case 160 -> 36;
            case 161 -> 34;
            case 162 -> 249;
            case 163 -> 37;
            case 164 -> 172;
            case 165 -> 235;
            case 166 -> 234;
            case 167 -> 39;
            case 168 -> 149;
            case 169 -> 61;
            case 170 -> 237;
            case 171 -> 209;
            case 172 -> 157;
            case 173 -> 180;
            case 174 -> 107;
            case 175 -> 10;
            case 176 -> 141;
            case 177 -> 136;
            case 178 -> 218;
            case 179 -> 208;
            case 180 -> 98;
            case 181 -> 114;
            case 182 -> 224;
            case 183 -> 121;
            case 184 -> 16;
            case 185 -> 35;
            case 186 -> 215;
            case 187 -> 59;
            case 188 -> 51;
            case 189 -> 7;
            case 190 -> 64;
            case 191 -> 32;
            case 192 -> 212;
            case 193 -> 247;
            case 194 -> 198;
            case 195 -> 47;
            case 196 -> 251;
            case 197 -> 60;
            case 198 -> 142;
            case 199 -> 87;
            case 200 -> 253;
            case 201 -> 195;
            case 202 -> 132;
            case 203 -> 176;
            case 204 -> 246;
            case 205 -> 56;
            case 206 -> 131;
            case 207 -> 89;
            case 208 -> 214;
            case 209 -> 245;
            case 210 -> 151;
            case 211 -> 167;
            case 212 -> 18;
            case 213 -> 128;
            case 214 -> 162;
            case 215 -> 232;
            case 216 -> 188;
            case 217 -> 63;
            case 218 -> 228;
            case 219 -> 78;
            case 220 -> 205;
            case 221 -> 155;
            case 222 -> 216;
            case 223 -> 49;
            case 224 -> 243;
            case 225 -> 242;
            case 226 -> 144;
            case 227 -> 84;
            case 228 -> 137;
            case 229 -> 24;
            case 230 -> 33;
            case 231 -> 202;
            case 232 -> 108;
            case 233 -> 52;
            case 234 -> 211;
            case 235 -> 210;
            case 236 -> 133;
            case 237 -> 206;
            case 238 -> 67;
            case 239 -> 201;
            case 240 -> 134;
            case 241 -> 12;
            case 242 -> 183;
            case 243 -> 97;
            case 244 -> 15;
            case 245 -> 75;
            case 246 -> 252;
            case 247 -> 164;
            case 248 -> 154;
            case 249 -> 50;
            case 250 -> 106;
            case 251 -> 135;
            case 252 -> 139;
            case 253 -> 53;
            case 254 -> 91;
            default -> 230;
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

         h[var2] = new String(var3).intern();
      }

      return h[var2];
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15245;
      if (j[var3] == null) {
         j[var3] = (int)(i[var3] ^ var1);
      }

      return j[var3];
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30310) & 32767;
      if (n[var3] == null) {
         n[var3] = m[var3] ^ var1;
      }

      return n[var3];
   }

   public static int y(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (r[var2] != null) {
         return var2;
      } else {
         Object var3 = q[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 51;
               case 1 -> 6;
               case 2 -> 60;
               case 3 -> 0;
               case 4 -> 59;
               case 5 -> 9;
               case 6 -> 50;
               case 7 -> 19;
               case 8 -> 55;
               case 9 -> 43;
               case 10 -> 26;
               case 11 -> 17;
               case 12 -> 15;
               case 13 -> 10;
               case 14 -> 2;
               case 15 -> 42;
               case 16 -> 48;
               case 17 -> 14;
               case 18 -> 37;
               case 19 -> 57;
               case 20 -> 39;
               case 21 -> 16;
               case 22 -> 34;
               case 23 -> 58;
               case 24 -> 1;
               case 25 -> 36;
               case 26 -> 30;
               case 27 -> 44;
               case 28 -> 22;
               case 29 -> 11;
               case 30 -> 28;
               case 31 -> 45;
               case 32 -> 41;
               case 33 -> 18;
               case 34 -> 40;
               case 35 -> 31;
               case 36 -> 25;
               case 37 -> 47;
               case 38 -> 7;
               case 39 -> 5;
               case 40 -> 38;
               case 41 -> 29;
               case 42 -> 49;
               case 43 -> 35;
               case 44 -> 20;
               case 45 -> 63;
               case 46 -> 8;
               case 47 -> 13;
               case 48 -> 23;
               case 49 -> 61;
               case 50 -> 4;
               case 51 -> 32;
               case 52 -> 24;
               case 53 -> 46;
               case 54 -> 56;
               case 55 -> 62;
               case 56 -> 54;
               case 57 -> 21;
               case 58 -> 12;
               case 59 -> 52;
               case 60 -> 3;
               case 61 -> 27;
               case 62 -> 33;
               default -> 53;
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

            r[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void g() {
      q[0] = "Yx\u001e.VQWqY&QJ\u001ap\u0014gQmqG`$\nQ[Lg4\u000bH\u0004/z\u000bKFBhW\u000fZy~MR\t}RX/u(K\u0007{Mw%\fpqsW\u001ao|NV^.WQy-f T|}zt\u0016P}\u0004l\u0003\nYocrhpNQ\rtIt\u000f\u0006AJQ\u0017\tRlLB;h";
      q[1] = int.class;
      r[1] = "java/lang/Integer";
      q[2] = "`\t]\u0015e\u000fn\u0000\u001a\u001db\u0014#\u0001W\\n\n[\u001a\u001f5kQo\u0002?\u0010@\u0011T\\C\u0012`\u00024\u0001\u0019Ox\u0016{\u0000\u0011\u0015Z\u0006f[G.<\u0002W)\u0016!E\u0005k=8\u001a]:j[?KnWF\u00184K@Pb]@3=3I\u0016\u001f\rb3a\\E\u0011;\u00159\t2,HXH\\\"4YWL\u00147(5";
      q[3] = boolean.class;
      r[3] = "java/lang/Boolean";
      q[4] = "r>(2!sy19}Mpw3;2a";
      q[5] = "zi{ZP+qfj\u00157)dmj^\f";
      q[6] = "7'\u0018lbW;#DdfQ{\u0004\u000bw\u007fL:(\u000fDFq";
      q[7] = "h@c#\u0006QdD?+\u0002W$rt>\u0006WdFb";
      q[8] = "16<\u0017~)??{\u001fy2r>6^&1%\u0018U\"X\u0016=?D\"!+\u001a\u001bF6Q~(\u000bB\u0017`#j7\u007f< \t\u0006\u0000w<x\u0002\b?c\u000f]u\u00055`?R\u0017*g[6q\u0010k!D8C\u00163\u0006D#r'8\u0006]3qq:gG\u0003xp\u0004\u0016\u007f\u000eG~\f\u0003JB[q7dQ\u0003_";
      q[9] = "XDM^\u0014\u0010SK\\\u0011u\u001eX@XK";
      q[10] = void.class;
      r[10] = "java/lang/Void";
      q[11] = "Y\u0000EGP\u001cW\t\u0002OW\u0007\u001a\bO\u000eX\"a\u0017\u0005b^\"\u00005^Gl\u001d\\\r2MN\u0001q\u0017.pp\u0005|\\/fP$\u00047\u0019\u007fP@B.]P_%\u0007/;\u0018{\u0016\u00006[pq5[2XoR?a,\u000fMx2f\u0010\u001b\u001cn\u001b]+\u001aYk<UW\t^T'Q]\u0013[\r\u0002\\Q\u001abT";
      q[12] = long.class;
      r[12] = "java/lang/Long";
      q[13] = "#P\u0006\u0010XV-YA\u0018_M`X\fYkV;\\};ZA\u007fMP\u001bA{\rC}*y\r\u0001Qp\u001f\u0002H4\u0004\u001e\u0012V]\u001axl\u0019\\\nz_z\u0019}v&GJ)bA\u0014o\\\u0018P}\u001e@\u00195I\u000fxo}\bK\\\nDc?vC,ax\u0005x\u000b\u0000tK\u000f\\Cx|e;`N\u001fAI:|";
      q[14] = "U\u0013\u000fZ,:^\u001c\u001e\u0015D:P\u0013\r";
      q[15] = float.class;
      r[15] = "java/lang/Float";
      q[16] = "9\u001b,=U47\u0012k5R/z\u0013&tQ<>In\u001f{16\u0010R;[\u001e\u0019\u001f`\u0011Y7\u001c\nS\u0018T7\u001a-I=\b)\u0016Ig l43\u0014D6Q37:Q!\t\u001f;\u00164\u0006obl:l\u0003\u00041#*wgZjmOF?uo!Hp4T('\u0006s(h=!<L!d\"\u001d\u001dk\u0016\t";
      q[17] = "~)pG\u00125p 7O\u0015.=!z\u000e)o{\r\t\u001a\"lv&8~\u0019\u001fe\r(E\u000b\u0003b\u001dn~#\u0011w(\u0014~C\u000fx{\u000ek\u00031 \u001d&_\u001d/&*'^\u0013\u0010+\u0019oD,\u001ef\u0014\nx\u0014,ju-\u001b\u0003\u001b_&\u0010G4mF%\u000bF\u0017(E5\u0018\u001d\u00018F\"\u000eyB0~:\u0014R\u0019";
      q[18] = "1\f\u0011eSb?\u0005VmTyr\u0004\u001b,\tLj3XR\b5e:J:`52\u0011Od\u007f_\u0014/wo_X\f\u0000Xmwbd9|gu^29lao@\n |?[50\u001czOS[dX\b@ml\u0013\u0018TIw\u007f\u0011=Vnqn\u0010YEDY\\;#JM|Y51ZKri\u0011$rkV";
      q[19] = "rBsagl?\u001a'k\u001c}8~*nsx.NM;{m$\u0012tlqn|\"";
      q[20] = "sI\u0004bwv9R_c\u001ek+Q\u001d4Y{B\\\u000f'te'Z\u0002$x\u0015sI\u0004bwv9R_c\u001e";
      q[21] = "\u001b{\u0019A[\n\u0010|W>\u0003\\[<ItV1\u000bA\u001bC^A\u000e<gN\t=78Z\u0004\u00032\b_d_ I\u001e]jA\u001aH=xjE *\u0006<Hn=\f(YZ},,=kFX\u001b\u001c\u001dmh\u0001\u0014A1dVu/K6=\u0016t[\u0014/}XZ\t?\u000f|KR\n \tF\u0018\u000f\u0019-\u00170'\u0007]\u0000\u0014fN]\u0018\u0012\u000e\u0000\u001e@\u0003\u001dG;Z\u0002\u0016\u000ew";
      q[22] = "_\u000bT\u000fBY\u0004\b\u000b\u00020PM\u0019\f\u001fwj\u001aim\u0001U_#J\tDjH3\tjFpN\u0007rUDmO\nVr>jD>\u007fO?\nY=QS;Bp>Pe<W|\u001egN\u001aN\u000b\"~D\u0005[u\u0001KW<SX\u0010RQ$Iy\u001a\u000e\t\u0003Ln\rw\u0005\u001a|\u0004\u0010o\u0005\u001fww\u0005M\r}\u000eI\u0000\u0004\u000e\u0010SH\u0019G5BZS\u0010\\\u0005\u0014TP\u001f5";
      q[23] = "\f\"*n\nTH`?}:\n\u0019p=I~1e2q?d#u\f\"cw\u001eZawD[#m0\u0001@\u0001\u0001\r\u0016\u0017RDUH\u0005v\u007f\u00060Pe\u0001`a%g\fr^E\u001dS<\u0004L\u007f2^\u0011\u0015Rh\u0000y?\u001e3E\f[.\u007fhA\u0016J\u0004\u0017?~\u0002k6#{]\u0010d&3YwWi.,\u0003\u0003TE?)jY\u0011W%O9]\u001eRlvnW\u001d\n\\";
      q[24] = "-#p\u000fq=\u007f\u007f3\u0000\u000b;\u007f|2\u0010L+\u0016\"(\flu/u\"\u000f4E-#p\u000fq=\u007f\u007f3\u0000\u000b";
      q[25] = "S2\u0011\u001b|r\u000f \u0016\u0011\u0017D\u001cx\u001c?mX\u0016\u0019\u001cLfu\u001d\u0019\u00072{~ ..@+P\u00059\u0004\u0012YK\u0002\b$\u0013KP\u000b\u0019\t\u0005P$1%\nLi.\u0011.\u0018\u001bsJ\u00103\u000e\u0006Yr#\u0005\u0013\u001d(*W\u001f-4o~<;\u001d,&Y(\u001f)\u000fV(\u0011>\f?hI\u0011\u0001+6)f0z\u0012})h\rrM\u0010ti\u00141vB}r\u001d*F\u0014sq\u0012C";
      q[26] = "X}fl\u0014-\\':!jl\t81d\u0011{d\u007fgn\tp\r%\"|\u0013\u0016]},}\f\u007f\u00078>gj";
      q[27] = ")O[[o,cT\u0000Z\u0006.~Ou\u0001z4DTq\u0004a&d3\u0006[v,~Z\\\u001ed6\u0018ZP\u001el?}\\]\u001d`O";
      q[28] = "2j.\u001053nx)\u001a^\u000b<jy\u0007f'Oz\bK\u0014dJ|;\n8hnp\u00038\u0018<wU\tL$\u0012tg,29\u000bM#,O=jgFrLc\u0011vt56\u001a92p$\u0014\u0007\u0007m{\u00164o2Lp\u000eJ,,=p\u0002\r\f\u0016Kw\u0003\u0015\u000f\u001eQIp\u0011:\u0012_f\u0005\u0004$mo \u001bvn57k;O,>m}IOe%n} \u0015 7t\u001b";
      q[29] = "\u0010U/ih\u007f\u000bA#eY.\u0017G@e=<\u0017; p8pAV}q!3z";
      q[30] = "vRx\u0001=m$I&Y\\`'UF\b s+Or\u001e\\2$Ca\u0019gusD}e";
      q[31] = "K\u0011B\u0016@d\u0018C\u0010\t\u007f|\f\rC\t\u0011ib\u001d\u001b--uJ|<I [|z\u00170 rR\u001f 6\u000fGmF?)\u001bFbhK\u001e\u0018!}m\u00181\u0012)PH9H0dzS<\u0013\u0014ccS\u001d \u0001G\u001fe\u001b\"\u001b@k@\f.\u0001G\u001aa=70&\u001dx\u0003\u001e\u0003`\u001d@JBD~gcBrF\"PB\u0014\u001b\u001cgBXrM\u0015\u007fQHB\u001b\u001b|^!";
      q[32] = "\u0016@t@X\u0011D\u001c7O\"\u0003J\u001c/_K\u000fs\u0012/OOi\u0017\u001c:U\u0012P@\u00169\r\"";
      q[33] = "\u001a,\u0003|[]\fz[n\"]Z<\u007f^\u0013BKIPw[B$hDy[t\u000eJp.[W2MkT\u0013\u007f5]UvCX3 Zk\u0019iGS]~Sy\nK{t}V\u0010N\u0004Cb}LNXt^W6OjNpV=oyIhC5kWp\u001e\tHu\u007fqMu\u0012WzV}_\u001d`w\u0012\u001b\u0003\u0006s\\{AF\u0014i:(EI\u0011 \u0003\u007fOJI\u0010";
   }

   public static Class z(long var0) {
      Class var3 = null;
      int var2 = y(var0);
      Object var4 = q[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(r[var2]);
            q[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Field A(long var0) {
      int var2 = y(var0);
      Object var3 = q[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = r[var2];
         int var5 = var4.indexOf(8);
         Class var6 = z(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = z(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = m(var10, var8, var9);
            if (var11 != null) {
               q[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = n(var12[var13], var8, var9);
                  if (var11 != null) {
                     q[var2] = var11;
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
               var10 = z(692602279207559L);
            }
         }
      }
   }

   public static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Method B(long var0) {
      int var2 = y(var0);
      Object var3 = q[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = r[var2];
         int var5 = var4.indexOf(8);
         Class var6 = z(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = z(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = m(var21, var8, var13, var11, var12);
            if (var24 != null) {
               q[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = z(692602279207559L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = n(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     q[var2] = var17;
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
               var21 = z(692602279207559L);
            }
         }
      }
   }

   public static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 217 && var6 != 220 && var6 != 219 && var6 != 251) {
            var9 = B(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'o') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 248) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = A(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 217) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 220) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 219) {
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

   public static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$R5hAW0Y6ejfTbEvAvopYqQ0TXKddJT8Uk7PAxk3Qxufu5fythJ8U1nWDuXTRovy9s1xALjNmO7UiUllrVyF7zbUnPS9jmvJxb"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$pOTundcKGU9uAQvG6E7WwBNNVaeqdV6eI6yYqgwokd8SdWOkoz6Gelne072dkgsZnxsnixPElThkKTRzTVtDY4HkK4adF2Szb(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-110, -47, 22, 41, -54, -48, -17, 24, -30, -89, -124, 71, 87, 124, -49, -128, 124, -66, -73, 25, -89};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 21];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
