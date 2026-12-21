package me.mioclient;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;

public final class m$$JlYob76ykoMYqistvhNZuEP7xnUGSAcaXHGcexagaXNJtTSNPFeKBxUddkfGqw5q7ABj6BYiKfSRBFu6wCjSPV2OCqELITSzy {
   public static final Snippet m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56849}
      )
      .withVertexShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"WivuYVZS6c1DFLaCsToq",358111025>()
      )
      .withFragmentShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"NC0ygeBoKtuWE1EPek46",1685681092>()
      )
      .buildSnippet();
   public static final Snippet m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56849}
      )
      .withVertexShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"tJQ7czyNS9EnkdU8pQey",292978800>()
      )
      .withFragmentShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"cx5BEUS0eD5peJ5ImZza",853233441>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.field_1576, DrawMode.field_29344)
      .buildSnippet();
   public static final Snippet m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33 = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56849}
      )
      .withVertexShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"WdpsPDtILtiyaWcsEiPd",111967706>()
      )
      .withFragmentShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"Yb8N8zBPFFNwxz7n2ew7",182072109>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.field_1576, DrawMode.field_29344)
      .buildSnippet();
   public static final RenderPipeline m$$0D4UhiR3b81IFcbqRbXTUYu3F2ZuNij5x7VoQlzKir5KJeN6YEGRFq4JcU3qvyzhgdjQSZ5VVIggxr0De01bePG76QQCKH0FG = RenderPipeline.builder(
         new Snippet[]{m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy}
      )
      .withVertexFormat(VertexFormats.field_1575, DrawMode.field_27382)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"zExjJFtqStrRYYxSWrK7",2017621395>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   public static final RenderPipeline m$$oRsPOxEzXI6zmMx5y4AhbH8XQspiGNTZrZp22tezksjg6xH1VDe0ZHN8tz3FKPV7qXncaUBLPYjrkF1plyEPXtHYjxCgzwHP5 = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56854}
      )
      .withVertexFormat(VertexFormats.field_1580, DrawMode.field_27382)
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"D5PhAO3HaUcDSJndcEO8",1515980402>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .withSampler(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"mJBMibhRasXVgc1NIzgM",1793613620>()
      )
      .build();
   public static final RenderPipeline m$$2UyzJFIF77aod6TQnZB1rgtJiCbc68Kq2sKIayYQ30RJ8NV8uINSKQU4UdHqpeQTy81WwSzcLGdkUCEzuWBHIJvSfRBPS3J2F = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56854}
      )
      .withVertexFormat(VertexFormats.field_1580, DrawMode.field_27382)
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"0bnCQ2n4e0Vj52VPCjGD",73435810>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .withSampler(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"KpWqchx3nNZMglJVAG71",1877721129>()
      )
      .withCull(false)
      .build();
   public static final RenderPipeline m$$2LqcC9xdmICn9YlLUBcW10ZLhkMgoeefsjWkNKU4tHvplcdK1UVa8rX3HoyPnJUJURjS8XjlbGIjuQVFAbuTZhmXBSl7Z4d5o = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56854}
      )
      .withVertexFormat(VertexFormats.field_1580, DrawMode.field_27382)
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"CujrRPsV4miERDtwqZMG",1504013859>()
      )
      .withShaderDefine(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"g1lnkpvxEM0uu3lsOkNd",1695262163>(),
         0.1F
      )
      .withSampler(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"2Bfz43wCZS4zErbs8fiy",1306731346>()
      )
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   public static final RenderPipeline m$$9sP6FTRPpeFrqLW1fjiwQaWxnnzsH7fCmsDHrQrj92fEq0XahFzAWYSV5V8S398wkDdaycnNBLxYMcacVm4MC3v9UlNK4h4VB = RenderPipeline.builder(
         new Snippet[]{m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L}
      )
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"jnnL0SN3MFJdyx80NwsR",1907458082>()
      )
      .build();
   public static final RenderPipeline m$$Namit6arBE9jZPXFh1prfRb2p1xvaBNLpPqjae0JGh5Qj4UYsmhdJ6LuJEb7BZcYbK7P6iWubxA4Cnm4D52RebVBjMfyEnpXE = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56860}
      )
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"O0UHF4IfjBDhQXpH6HwQ",1193779618>()
      )
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$usXG571P78ZIDUX65juViIw7w4boKMgEkX4P6fOPBmvx5mXSJxOvxaxnFmVjj9DSu4AaMaLB4ApZGKVzJFeuD8I8BJiZkZasq = RenderPipeline.builder(
         new Snippet[]{m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33}
      )
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"lF09DR7nRiGe5EhXZaI6",178605101>()
      )
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$g6Dn7Ov1gtJ7sfC6Zf2ThJriD7Wv4hZPAY6rRM15YO3g2PbPUwyzA7Q7MF0SCIkcBCkuw55I5g5haoL9D2wc6KudN5F5VGxgq = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.field_56849}
      )
      .withVertexFormat(VertexFormats.field_1592, DrawMode.field_27382)
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"2dIVxgw4S6mHModocAJz",133799514>()
      )
      .withVertexShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"PmyN8YMKotPKjJuYxC9H",867168527>()
      )
      .withFragmentShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"O6i5cempui4zQXI1s3Ql",1966813139>()
      )
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .build();
   public static final RenderPipeline m$$MmOWYSOFGzd7MFWj1CN4bqDL9c4u2nALecj8gf3p7DGpsvqojqfVIZWagb5fN5UnZJgQYJpebmp8YnczmCDWWyxNzohO8VRkf = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"8wUZZs4vvidceXSps93h",327888806>()
      )
      .withVertexShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"nBnVFGRYsSMwyW4Zwdix",298443044>()
      )
      .withFragmentShader(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"RcDy4wvMEYbsq7dU9bFw",39483023>()
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"CrR113e6XWz3EGHAmRk1",1697139283>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"VtKfDuY99gQMbDQ3EKGW",2009478286>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"I1WO6VChtVjKyiEmBbf7",1610516000>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"x1vscbPsAx9De2J5r1XY",1584328522>(),
         UniformType.field_56741
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"MENaZSatCLcOyxeImPkQ",351651002>(),
         UniformType.field_56745
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"KXVVWVlGnxWDSofNpwQh",1554263828>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"v3trZNEdonpDD7nKbGNv",726727065>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"sp4j0NGrQjHrN7yplcOd",414436182>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"aFmgptvEd24awiLiO0Iw",1682538927>(),
         UniformType.field_56743
      )
      .withUniform(
         (String).m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY<"aEPXsgaad6NfeanEsjhh",858773386>(),
         UniformType.field_56745
      )
      .withVertexFormat(VertexFormats.field_1592, DrawMode.field_27382)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   public static String m$$ApMh3uwM4l6KnDMODVrCOGqPbrzR1wUpDzgEg6izr31SKvcIjDmLZ62I79n8sbQlooPtQRsNuS9iiAtOBNbv5EdboMSwxqCyY(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{104, -34, -106, 9, 66, 54, 44, -65, 72, -42, -74, -49, -106, -61, 117, -25, -100};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
