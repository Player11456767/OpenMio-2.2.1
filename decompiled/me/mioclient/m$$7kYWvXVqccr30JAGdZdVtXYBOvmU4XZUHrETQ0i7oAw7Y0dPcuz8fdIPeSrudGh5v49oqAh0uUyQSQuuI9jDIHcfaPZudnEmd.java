package me.mioclient;

import com.mojang.blaze3d.textures.GpuTexture;
import it.unimi.dsi.fastutil.chars.AbstractChar2ObjectMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import javax.imageio.ImageIO;
import me.mioclient.m..3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6;
import me.mioclient.m..aQUrnHgQ4P5mUnhhYgwrErEZIvH9DLiW0RrUi3vK6zfV3JP2Be4S0ZHFoW3EkLUIdgAARup6WhiNqsROa2btmTe8xq4qh4qHm;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB;
import me.mioclient.m..7kYWvXVqccr30JAGdZdVtXYBOvmU4XZUHrETQ0i7oAw7Y0dPcuz8fdIPeSrudGh5v49oqAh0uUyQSQuuI9jDIHcfaPZudnEmd.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import org.lwjgl.BufferUtils;

public class m$$7kYWvXVqccr30JAGdZdVtXYBOvmU4XZUHrETQ0i7oAw7Y0dPcuz8fdIPeSrudGh5v49oqAh0uUyQSQuuI9jDIHcfaPZudnEmd {
   public static EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6 m$$ukPtbytnnVDaHhpNdD4jhnxHWG3MdOp9PkszxMstVt4vnnCXkN8cL9RMCnyd9qdSYDzuJAnTLBEv2SEvzd6qObCFvgPqpOYWk = (EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         EOkWgunNz8tWK3LqzrtqZnFgHsYI74sT2yT9YKDieCxFbpkmaNEEcj3HKvCV8NBfwKD0Iu2MR6ZqHWWpV4rFvULnCpa7OEhB6.class
      );
   public final Font m$$OfIrIDn5cgloolWBl7xZfGMoiRfLYEFClQzqw9VXpXmdJmUSkiUDCDS1vvSee5NrCGbLfcFrQPBE7eyX5HGxsS2XEz5mNjjvz;
   public final boolean m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2;
   public final boolean m$$rFW2LAoYJfhu66gHeEpAa4rIC2dkoDuKWDKSXApFLbkN6PkQPyUckM0iji1gTTbJ2J37mTRxwCdN3U5csbDQIz85eT1xn7OvN;
   public final AbstractChar2ObjectMap m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S = new Char2ObjectOpenHashMap();
   public int m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF;
   public int m$$yS2UWAtJA57McDZWqBNttkJtMEdiQviqpwpT7mWd2AeNeEnZUb1V4snIyLb07lCwD85bb90WBwU8p3RCkNz5e4cbrCW7d5xl5 = -1;
   public BufferedImage m$$HxqNsCgO3deNUzkvLLtnXw7bRY9VTuJb3jqFeiDSUQZrgNOr8kz5J5uS4U1I5U4L862BEPjXBgr7lH06laGITsBbbJOTaO2r5;
   public AbstractTexture m$$HDUd2YZYUWT4Mt9uZbKE2QUnCkNKgOYFT8T0bhiaYf8uYaQrdwdqw0luoVwhmlsqvSCTSMlzkqu46UGWEn5kbkoDST4da1Ld4;
   public GpuTexture m$$jXlp80tGxJF3fUjoiCaRjmWxu59jkCF2LYT0n5sQvFYoAcNPkxLd6b5clhVvml4PzlhHbFmh2wEIS07nH2EqtMYMXMrO3wSsx;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = aQUrnHgQ4P5mUnhhYgwrErEZIvH9DLiW0RrUi3vK6zfV3JP2Be4S0ZHFoW3EkLUIdgAARup6WhiNqsROa2btmTe8xq4qh4qHm.V9y8y0zJiI5B9Ooztn5kcBFNarFH2rOqtmLoVH0m1k7bU325LsgtHLd7cejQZhhWJ9oIcO4zq8cCsZKNdBkYCTZ1olOZuDzr0j3Z(
      6515001164456638975L
   );

   public static String m$$M2458eFog8mePdvb6Jy7SxJlrNkREJ0WaaD9GjlSlJSJ0wAn70ma5shZ0qS4GlqliVsqq7rhRtdLNjZ1j6t8IAgGWVaDk08h6(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{55, -18, 37, -107, -34, -53, -94, 24, 91, -102, -127, 107, -121};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 13];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public m$$7kYWvXVqccr30JAGdZdVtXYBOvmU4XZUHrETQ0i7oAw7Y0dPcuz8fdIPeSrudGh5v49oqAh0uUyQSQuuI9jDIHcfaPZudnEmd(Font var1, boolean var2, boolean var3) {
      this.m$$OfIrIDn5cgloolWBl7xZfGMoiRfLYEFClQzqw9VXpXmdJmUSkiUDCDS1vvSee5NrCGbLfcFrQPBE7eyX5HGxsS2XEz5mNjjvz = var1;
      this.m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2 = var2;
      this.m$$rFW2LAoYJfhu66gHeEpAa4rIC2dkoDuKWDKSXApFLbkN6PkQPyUckM0iji1gTTbJ2J37mTRxwCdN3U5csbDQIz85eT1xn7OvN = var3;
   }

   public float m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      MatrixStack var1, VertexConsumer var2, char var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var10 = (zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)this.m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S
         .get(var3);
      if (var10 == null) {
         return 0.0F;
      } else {
         var6 *= 3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg()[0];
         var8 *= 3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg()[1];
         var7 *= 3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg()[(
                  1138319515
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 31
               )
            | (
                  1138319515
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << 32
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 31
                  )];
         var9 *= 3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg()[(
               (
                           (-974150787 >>> 5 | -974150787 << 27)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 7
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 65535
                        )
                     >>> 11
                  | (
                           (-974150787 >>> 5 | -974150787 << 27)
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 7
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 65535
                        )
                     << 21
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 16];
         float var11 = (float)var10.m$$QBsEoWaqzElltTD8Cx75GrI9PX1APsUomFw9DJF0raqpYnjvCyLbdHMirnBLv3GR62IuPo0wmLee9bs6AnpVMweaP6AYmiuOn
            / this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF;
         float var12 = (float)var10.m$$pPemcSBT6laakuliCvefPE4g0Yj8VrQeG9DCXXTWYiFUH2ysTQaYHWXI0TUpjb0fnyJBhIF4vy63I4Qx5GgrYpQ7lU2p3UOGu
            / this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF;
         float var13 = (float)var10.m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS
            / this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF;
         float var14 = (float)var10.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC
            / this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF;
         float var15 = var10.m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS;
         float var16 = var10.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC;
         var2.method_22918(
               var1.method_23760().method_23761(),
               var4,
               var5 + var16,
               k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB.m$$ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5()
            )
            .method_22915(var6, var8, var7, var9)
            .method_22913(var11, var12 + var14);
         var2.method_22918(
               var1.method_23760().method_23761(),
               var4 + var15,
               var5 + var16,
               k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB.m$$ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5()
            )
            .method_22915(var6, var8, var7, var9)
            .method_22913(var11 + var13, var12 + var14);
         var2.method_22918(
               var1.method_23760().method_23761(),
               var4 + var15,
               var5,
               k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB.m$$ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5()
            )
            .method_22915(var6, var8, var7, var9)
            .method_22913(var11 + var13, var12);
         var2.method_22918(
               var1.method_23760().method_23761(),
               var4,
               var5,
               k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB.m$$ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5()
            )
            .method_22915(var6, var8, var7, var9)
            .method_22913(var11, var12);
         return var15
            - Float.intBitsToFloat(
               (
                     1090532162
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 65535
                  )
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >> 16
                        & 65535
                  )
            );
      }
   }

   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(Collection var1, int var2) {
      double var3 = Double.longBitsToDouble(-4616189618054758400L);
      double var5 = Double.longBitsToDouble(-4616189618054758400L);
      AffineTransform var7 = new AffineTransform();
      FontRenderContext var8 = new FontRenderContext(
         var7,
         this.m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2,
         this.m$$rFW2LAoYJfhu66gHeEpAa4rIC2dkoDuKWDKSXApFLbkN6PkQPyUckM0iji1gTTbJ2J37mTRxwCdN3U5csbDQIz85eT1xn7OvN
      );

      for (char var10 : var1) {
         Rectangle2D var11 = this.m$$OfIrIDn5cgloolWBl7xZfGMoiRfLYEFClQzqw9VXpXmdJmUSkiUDCDS1vvSee5NrCGbLfcFrQPBE7eyX5HGxsS2XEz5mNjjvz
            .getStringBounds(Character.toString(var10), var8);
         if (var3 < var11.getWidth()) {
            var3 = var11.getWidth();
         }

         if (var5 < var11.getHeight()) {
            var5 = var11.getHeight();
         }
      }

      var3 += Double.longBitsToDouble(4611686018427387904L);
      var5 += Double.longBitsToDouble(4611686018427387904L);
      this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF = (int)Math.ceil(
            Math.max(Math.ceil(Math.sqrt(var3 * var3 * var1.size()) / var3), Math.ceil(Math.sqrt(var5 * var5 * var1.size()) / var5)) * Math.max(var3, var5)
         )
         + 1;
      this.m$$HxqNsCgO3deNUzkvLLtnXw7bRY9VTuJb3jqFeiDSUQZrgNOr8kz5J5uS4U1I5U4L862BEPjXBgr7lH06laGITsBbbJOTaO2r5 = new BufferedImage(
         this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF,
         this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF,
         (
               (
                        (2146225089 ^ 48)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ var2
                              )
                           ^ var2 + 31
                     )
                     >>> 13
                  | (
                        (2146225089 ^ 48)
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    ^ var2
                              )
                           ^ var2 + 31
                     )
                     << 19
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               + 17
      );
      Graphics2D var20 = this.m$$HxqNsCgO3deNUzkvLLtnXw7bRY9VTuJb3jqFeiDSUQZrgNOr8kz5J5uS4U1I5U4L862BEPjXBgr7lH06laGITsBbbJOTaO2r5.createGraphics();
      var20.setFont(this.m$$OfIrIDn5cgloolWBl7xZfGMoiRfLYEFClQzqw9VXpXmdJmUSkiUDCDS1vvSee5NrCGbLfcFrQPBE7eyX5HGxsS2XEz5mNjjvz);
      var20.setColor(
         new Color(
            (
                  376178783
                        + (
                           ~var2
                              & āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        )
                     ^ var2 >>> 3
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 2
               ),
            (
                  -1559492938
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & ~var2
                        )
                     ^ ~var2
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & var2
               ),
            Integer.reverseBytes(
                  (
                        (
                              -1089025460
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             - var2
                                       )
                                    >>> 6
                                 | -1089025460
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             - var2
                                       )
                                    << 26
                           )
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              + var2
                     )
                     - var2
               )
               ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
            0
         )
      );
      var20.fillRect(
         0,
         0,
         this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF,
         this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF
      );
      var20.setColor(Color.white);
      if ((Boolean)m$$ukPtbytnnVDaHhpNdD4jhnxHWG3MdOp9PkszxMstVt4vnnCXkN8cL9RMCnyd9qdSYDzuJAnTLBEv2SEvzd6qObCFvgPqpOYWk.m$$I38cgQOt7amRD7uis1wrNu1m0jliImspxPhagBb1LMplReHI1raBCDQGglCXHyPbytLAZvSyC9k4zqAw0sX29of66SZBfhBXe
            .getValue()
         && m$$ukPtbytnnVDaHhpNdD4jhnxHWG3MdOp9PkszxMstVt4vnnCXkN8cL9RMCnyd9qdSYDzuJAnTLBEv2SEvzd6qObCFvgPqpOYWk.isToggled()) {
         var20.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var20.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var20.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      } else {
         var20.setRenderingHint(
            RenderingHints.KEY_FRACTIONALMETRICS,
            this.m$$rFW2LAoYJfhu66gHeEpAa4rIC2dkoDuKWDKSXApFLbkN6PkQPyUckM0iji1gTTbJ2J37mTRxwCdN3U5csbDQIz85eT1xn7OvN
               ? RenderingHints.VALUE_FRACTIONALMETRICS_ON
               : RenderingHints.VALUE_FRACTIONALMETRICS_OFF
         );
         var20.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            this.m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2
               ? RenderingHints.VALUE_ANTIALIAS_OFF
               : RenderingHints.VALUE_ANTIALIAS_ON
         );
         var20.setRenderingHint(
            RenderingHints.KEY_TEXT_ANTIALIASING,
            this.m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2
               ? RenderingHints.VALUE_TEXT_ANTIALIAS_ON
               : RenderingHints.VALUE_TEXT_ANTIALIAS_OFF
         );
      }

      FontMetrics var21 = var20.getFontMetrics();
      int var22 = 0;
      int var12 = 0;
      int var13 = 1;

      for (char var15 : var1) {
         zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var16 = new zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8();
         Rectangle2D var17 = var21.getStringBounds(Character.toString(var15), var20);
         var16.m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS = var17.getBounds().width
            + (
               (
                        ((538968236 ^ 12) >>> 5 | (538968236 ^ 12) << 27) + (var2 & 3)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 2 << 8
                     )
                     - (var2 & 1 << 16)
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 1 << 24
            );
         var16.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC = var17.getBounds().height;
         if (var12 + var16.m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS
            >= this.m$$lI71PgduX0kcnvSPp71sNOdqr6xh6gbHrW043VE8vfy9nimSwMLYxdYwovISze3zkzht9Dfwe86j10zywf3oHlIAWsly09UjF) {
            var12 = 0;
            var13 += var22;
            var22 = 0;
         }

         var16.m$$QBsEoWaqzElltTD8Cx75GrI9PX1APsUomFw9DJF0raqpYnjvCyLbdHMirnBLv3GR62IuPo0wmLee9bs6AnpVMweaP6AYmiuOn = var12;
         var16.m$$pPemcSBT6laakuliCvefPE4g0Yj8VrQeG9DCXXTWYiFUH2ysTQaYHWXI0TUpjb0fnyJBhIF4vy63I4Qx5GgrYpQ7lU2p3UOGu = var13;
         if (var16.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC
            > this.m$$yS2UWAtJA57McDZWqBNttkJtMEdiQviqpwpT7mWd2AeNeEnZUb1V4snIyLb07lCwD85bb90WBwU8p3RCkNz5e4cbrCW7d5xl5) {
            this.m$$yS2UWAtJA57McDZWqBNttkJtMEdiQviqpwpT7mWd2AeNeEnZUb1V4snIyLb07lCwD85bb90WBwU8p3RCkNz5e4cbrCW7d5xl5 = var16.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC;
         }

         if (var16.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC > var22) {
            var22 = var16.m$$pdiFvTRR66VDFJcdKHKocE6oznDebrKBAYK9S0Q575vIpbqBcFWTldpJ5ANqLiTzg9E8PF4fQxwKzePyz5FSxTGUAwDanHiUC;
         }

         var20.drawString(
            Character.toString(var15),
            var12
               + (
                  (
                           (
                                    -1297283689
                                          + (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                ^ var2
                                          )
                                       ^ 1 + 14
                                 )
                                 >>> 10
                              | (
                                    -1297283689
                                          + (
                                             āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                ^ var2
                                          )
                                       ^ 1 + 14
                                 )
                                 << 22
                        )
                        - (var2 << 14)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 1
               ),
            var13 + var21.getAscent()
         );
         var12 += var16.m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS;
         this.m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S.put(var15, var16);
      }

      this.m$$HxqNsCgO3deNUzkvLLtnXw7bRY9VTuJb3jqFeiDSUQZrgNOr8kz5J5uS4U1I5U4L862BEPjXBgr7lH06laGITsBbbJOTaO2r5.flush();
      var20.dispose();
   }

   public float m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(char var1, int var2) {
      if (!this.m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S.containsKey((char)var1)) {
         var1 = (
                  ((536871852 ^ 12) >>> 5 | (536871852 ^ 12) << 27) + (var2 & 3)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 2 << 8
               )
               - (var2 & 1 << 16)
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               & 1 << 24;
      }

      return ((zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)this.m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S
            .get((char)var1))
         .m$$vkLTYmql3gT2WDkcu7FB90q68NMsU9nqPbeit6YQhfZo0BxZ7yVGpwWwO50LTOJFNq3HgNdoAxsLi0fXRTJZ2s3DlIucgWqBS;
   }

   public AbstractTexture m$$8YWcgCWPNWLtrm0zlh7U0BHv0QHuoyEQYOHJRnFsge4CTQrxPT8RQN5PVf4m8AJtgwYBwktZfKGJT61Goe7diF8puPEQ2Njyz(int var1) {
      return this.m$$HDUd2YZYUWT4Mt9uZbKE2QUnCkNKgOYFT8T0bhiaYf8uYaQrdwdqw0luoVwhmlsqvSCTSMlzkqu46UGWEn5kbkoDST4da1Ld4;
   }

   public int m$$x27oHsgaXeAkzzHq04XTQaqpnYLA6MgVlnMT4XZJpVYPl7aCCcJD7vVXpEWd7pViPMHShWvDu5CzJg3N5vBPeLLs4q862QrN4(int var1) {
      return this.m$$yS2UWAtJA57McDZWqBNttkJtMEdiQviqpwpT7mWd2AeNeEnZUb1V4snIyLb07lCwD85bb90WBwU8p3RCkNz5e4cbrCW7d5xl5;
   }

   public boolean m$$TC8ZQRbsir9EWTYvrvU9N2x2kbxZBV4XKhHanFuPFZ4Fr2Fqfi5uf0RnDQvuJfNWL5wJ0SmkAbSas8nIWbTQKrhzR2kV46cAt(int var1) {
      return this.m$$Pfy2pugLuUHmEnMriRTceVvq0BtETMDIngL3E6CncvDKwvmLd32cXne9by0ugxvhyG31jYsJiCCVd0j2e4u9RXAeKti3Rnts2;
   }

   public boolean m$$GUIQZaF1m35w9VO0foJFVgUYjDen85opCVbDiVtMv2vGNkO92NaRsBGyEzEBlL0n2MWwe9l0qynm2jTVWnGcBTPEPpJPvdLW4(int var1) {
      return this.m$$rFW2LAoYJfhu66gHeEpAa4rIC2dkoDuKWDKSXApFLbkN6PkQPyUckM0iji1gTTbJ2J37mTRxwCdN3U5csbDQIz85eT1xn7OvN;
   }

   public void m$$Pb25YBAsMHqxlJu0wva2Op3aMDFFcWmLMAocy06r51lhKWCeDuXDQmZ4O2eaAWdehGEXQku9NkBIj0lzMRdXFgJEKn8nnIxB6(int var1) {
      try {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         ImageIO.write(
            this.m$$HxqNsCgO3deNUzkvLLtnXw7bRY9VTuJb3jqFeiDSUQZrgNOr8kz5J5uS4U1I5U4L862BEPjXBgr7lH06laGITsBbbJOTaO2r5,
            (String).m$$M2458eFog8mePdvb6Jy7SxJlrNkREJ0WaaD9GjlSlJSJ0wAn70ma5shZ0qS4GlqliVsqq7rhRtdLNjZ1j6t8IAgGWVaDk08h6<"zDUCk6NkSNyJsCNBvKpR",1230093523>(),
            var2
         );
         byte[] var3 = var2.toByteArray();
         ByteBuffer var4 = BufferUtils.createByteBuffer(var3.length).put(var3);
         var4.flip();
         this.m$$HDUd2YZYUWT4Mt9uZbKE2QUnCkNKgOYFT8T0bhiaYf8uYaQrdwdqw0luoVwhmlsqvSCTSMlzkqu46UGWEn5kbkoDST4da1Ld4 = new NativeImageBackedTexture(
            () -> (String).m$$M2458eFog8mePdvb6Jy7SxJlrNkREJ0WaaD9GjlSlJSJ0wAn70ma5shZ0qS4GlqliVsqq7rhRtdLNjZ1j6t8IAgGWVaDk08h6<"IxU1zHQf3agGrohV7fLo",2121377242>(),
            NativeImage.method_4324(var4)
         );
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public void m$$ZYYlIvDvbgSsCChKU3PTYvJ4AEm3b2bJJODnelAcWgfVx3SYeFH4KZYvJ34GDm2x7Rus5iIhxp1cW6Bl0JpWQO7sRIt3Gb21I(int var1) {
      this.m$$HDUd2YZYUWT4Mt9uZbKE2QUnCkNKgOYFT8T0bhiaYf8uYaQrdwdqw0luoVwhmlsqvSCTSMlzkqu46UGWEn5kbkoDST4da1Ld4.close();
      this.m$$zVdD1tLr0PByrKoyaZrXTmjMUEwJIAKlkqjXxL05YlMrlmEiUbkvWuPeye1RtFnBqadlPcjhMvDgZkUWQ95gVHAvwVyrj6r0S.clear();
   }
}
