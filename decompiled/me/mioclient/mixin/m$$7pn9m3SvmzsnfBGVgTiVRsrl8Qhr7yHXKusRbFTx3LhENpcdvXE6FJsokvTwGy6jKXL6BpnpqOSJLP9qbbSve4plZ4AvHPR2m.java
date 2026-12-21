package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import me.mioclient.m$$HF6xcp0tb4bRXiB1EXcTEHaNi5cBmGg2yStyyaxeBxioFrqtzkvHzkRpLiE7Erm19nrVaCKZMYCFGdtMDhWoWvb2QbVp1mQv2;
import me.mioclient.m..0rBUCLb4z9PRTb0kePvQAdhlPPJQEuWVVa3PpJJftIx31cd4y02fUIQoScUSHQB25VerK5lacGGhPoCrPkUe0SD2h4x1452PM;
import me.mioclient.m..3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..F1XdAZcvTe42YnXOGORqVM8j1DJhgttJm6DD2b1vPhSiYLQrRCEOsRicVM8x5rm8fl4lEwtGJI16YEMlzETZOXcjKewSZ6luv;
import me.mioclient.m..L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb;
import me.mioclient.m..cHoCIJVyvve7jcDPES24ZHNm1Cu9gAMfHI6fHqyrnzgAxyh0Z1tDFI5M5AS4oa0JXzZUyDiwkf86Lzq7mfz6Ky0GC9eaNVsFO;
import me.mioclient.m..o5Ym7YA3l6kqQzpgFcFW1QohtbfmeKt79Xp0rNwE3ZcHsXCpBoM7ENC2VTFBWIcVHYvhXdkNMb8ls60ditGQfnIpoRYq5PQfm;
import me.mioclient.m..qZaJDe6PYrQFju6Sm5ODIk9caBggkDSd5DcMpSZBiasETHf6xFfAaBqE8UXDd2mFED2tCukh6aFD280KAh2ptVAetFGfikoix;
import me.mioclient.m..wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml;
import me.mioclient.m..xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL;
import me.mioclient.m..zPP5X2O43bfShCisUmmK8WVN5BCtZdj5Y0pmQitJg0dES6AeNHEvtxNowkURPcUXIzxsO9Z9TwZGluxZ8EiXY9w3Pxbn8NYjj;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import me.mioclient.m..wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.Fog;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.WorldBorderRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.Handle;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldRenderer.class)
public abstract class m$$7pn9m3SvmzsnfBGVgTiVRsrl8Qhr7yHXKusRbFTx3LhENpcdvXE6FJsokvTwGy6jKXL6BpnpqOSJLP9qbbSve4plZ4AvHPR2m
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82,
   cHoCIJVyvve7jcDPES24ZHNm1Cu9gAMfHI6fHqyrnzgAxyh0Z1tDFI5M5AS4oa0JXzZUyDiwkf86Lzq7mfz6Ky0GC9eaNVsFO {
   private static final 0rBUCLb4z9PRTb0kePvQAdhlPPJQEuWVVa3PpJJftIx31cd4y02fUIQoScUSHQB25VerK5lacGGhPoCrPkUe0SD2h4x1452PM m$$AA5zDezRgvdLvAvLMD0KtI6WjnSlf2wMUc0Run2TsfH0Z3dQ0cOzijZbf1EnE1G9B4gPBe6clo1wAIU1wFXaUQWKO0XMAaxiq = (0rBUCLb4z9PRTb0kePvQAdhlPPJQEuWVVa3PpJJftIx31cd4y02fUIQoScUSHQB25VerK5lacGGhPoCrPkUe0SD2h4x1452PM)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         0rBUCLb4z9PRTb0kePvQAdhlPPJQEuWVVa3PpJJftIx31cd4y02fUIQoScUSHQB25VerK5lacGGhPoCrPkUe0SD2h4x1452PM.class
      );
   private static final wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT = (wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml.class
      );
   private static final L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG m$$srZa5lBh3mT7FWlAyIHwQEFcP0TeLosKUEda6dn6WqjsYz8wLEOpI32Z1e71QXcMMwnb33ZdZO5DY9WQcmxoQI25Zna8HTjLq = (L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.class
      );
   private static final F1XdAZcvTe42YnXOGORqVM8j1DJhgttJm6DD2b1vPhSiYLQrRCEOsRicVM8x5rm8fl4lEwtGJI16YEMlzETZOXcjKewSZ6luv m$$JjiVZC1ygplRxg22UxIbDjFnL9Vb90WokfXGw7aqGeDiRjAh0VPIhAzeuEiqgT8QMuvcl4XUfOfHtXvKl6ipSDCf2oCz2VT7w = (F1XdAZcvTe42YnXOGORqVM8j1DJhgttJm6DD2b1vPhSiYLQrRCEOsRicVM8x5rm8fl4lEwtGJI16YEMlzETZOXcjKewSZ6luv)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         F1XdAZcvTe42YnXOGORqVM8j1DJhgttJm6DD2b1vPhSiYLQrRCEOsRicVM8x5rm8fl4lEwtGJI16YEMlzETZOXcjKewSZ6luv.class
      );
   private static final zPP5X2O43bfShCisUmmK8WVN5BCtZdj5Y0pmQitJg0dES6AeNHEvtxNowkURPcUXIzxsO9Z9TwZGluxZ8EiXY9w3Pxbn8NYjj m$$50oHcTid7Wwqugv9tr6hJF5LFxoOHa45SqM4YGe9h0CwxncpvglE5yrxt0oY8zp3rTWf3xl7HUj3Pf6Lnaa43PT6IPYs3DkAs = (zPP5X2O43bfShCisUmmK8WVN5BCtZdj5Y0pmQitJg0dES6AeNHEvtxNowkURPcUXIzxsO9Z9TwZGluxZ8EiXY9w3Pxbn8NYjj)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         zPP5X2O43bfShCisUmmK8WVN5BCtZdj5Y0pmQitJg0dES6AeNHEvtxNowkURPcUXIzxsO9Z9TwZGluxZ8EiXY9w3Pxbn8NYjj.class
      );
   private static final TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb m$$CBzVFRbu0Oliql2CU0KU9Fn7kTFg65zU1U3b2jW4ov2hEu2KWZbZJZ0q0ToplN0a7zHP4KhOJLg5INAl5NmaDTlxMFuhgn5xq = (TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb.class
      );
   @Unique
   private MatrixStack m$$wgCNU6gnBrMr4qCvC8KcYrNmCp0XSxYLKkMY8KmvTLjEuELgfJfpCbKfmkw8D9BGsDVRZCv67E0sLshS3FMyWpuMU0MPPby0O;
   @Shadow
   @Nullable
   private ClientWorld field_4085;
   @Shadow
   @Nullable
   private Framebuffer field_53080;
   @Shadow
   @Final
   private DefaultFramebufferSet field_53081;
   @Shadow
   @Final
   private WorldBorderRendering field_53077;
   @Shadow
   @Final
   private MinecraftClient field_4088;
   @Shadow
   @Final
   private BufferBuilderStorage field_20951;
   @Unique
   private Stack m$$KHvmrZhZUvwXyw6eV6NHDOSRyVwNsxh3Yy0vf3vaF9ymPpfkNj4mF9mcHxUZVXc4vUyvCmaWablHph7DNV3lKJVpBygNmq2of;
   @Unique
   private Stack m$$ymXycynkG22ax08L4sAaVkN0BkSPZZz75JnV7hY878lN521YtqgYpHj1YUSn5LmXrU6nmnWvZzKLzXQNbhm5ALS0Wu63arUMR;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @WrapWithCondition(
      method = "method_62216",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WeatherRendering;renderPrecipitation(Lnet/minecraft/world/World;Lnet/minecraft/client/render/VertexConsumerProvider;IFLnet/minecraft/util/math/Vec3d;)V"
      )
   )
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      WeatherRendering var1, World var2, VertexConsumerProvider var3, int var4, float var5, Vec3d var6
   ) {
      return !m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.isToggled()
         || !(Boolean)m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.m$$xIB8ZP0NNYt4DdM8FOaBVlSHEUH2NdTbw8Mzp7LV82kZCT43w7UHMWFUULqsU5yD7LNnwXuG4z4UO8LT1LHyctOYearqD1uIX
            .getValue()
         || m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.m$$vtCWz9XU0vMTxua666oju82FNje2LIVGxb4Hi3tdjvS13M1Ht4rewhSCXse8f1z62XW3mbW3Q2Nvd4tUomwXKlhNCZ368Nzwh
               .getValue()
            != U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$yXPqncXclFfnyzDJTFdvWABzj28o9FJ3ebww3r9kmeA5HqGrBCWJXrwiB1kOcaLdu4bFOFUPAYWaEZUnGRb862iAlN6cGcKgy;
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      ObjectAllocator var1, RenderTickCounter var2, boolean var3, Camera var4, GameRenderer var5, Matrix4f var6, Matrix4f var7, CallbackInfo var8
   ) {
      MatrixStack var9 = new MatrixStack();
      o5Ym7YA3l6kqQzpgFcFW1QohtbfmeKt79Xp0rNwE3ZcHsXCpBoM7ENC2VTFBWIcVHYvhXdkNMb8ls60ditGQfnIpoRYq5PQfm.m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         () -> {
            var9.method_22903();
            3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               var9
            );
            3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1522()
            );
            3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               1.0F, 1.0F, 1.0F, 1.0F
            );
            me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1x = me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               var9,
               3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge()
            );
            m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
               var1x
            );
            3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1522()
            );
            zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var2x = zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               var9,
               3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge()
            );
            m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
               var2x
            );
            var9.method_22909();
         }
      );
   }

   @Inject(
      method = "method_62214",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/BufferBuilderStorage;getEntityVertexConsumers()Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;",
         shift = Shift.BEFORE
      )
   )
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      Fog var1,
      RenderTickCounter var2,
      Camera var3,
      Profiler var4,
      Matrix4f var5,
      Matrix4f var6,
      Handle var7,
      Handle var8,
      boolean var9,
      Frustum var10,
      Handle var11,
      Handle var12,
      CallbackInfo var13,
      @Local MatrixStack var14
   ) {
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW var15 = VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW.m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
         var14,
         3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge()
      );
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         var15
      );
   }

   @WrapWithCondition(
      method = "method_62214",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;renderTargetBlockOutline(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/util/math/MatrixStack;Z)V"
      )
   )
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      WorldRenderer var1, Camera var2, Immediate var3, MatrixStack var4, boolean var5
   ) {
      if (!(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1765 instanceof BlockHitResult)) {
         return true;
      } else {
         BlockPos var6 = ((BlockHitResult)m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1765)
            .method_17777();
         qZaJDe6PYrQFju6Sm5ODIk9caBggkDSd5DcMpSZBiasETHf6xFfAaBqE8UXDd2mFED2tCukh6aFD280KAh2ptVAetFGfikoix var7 = new qZaJDe6PYrQFju6Sm5ODIk9caBggkDSd5DcMpSZBiasETHf6xFfAaBqE8UXDd2mFED2tCukh6aFD280KAh2ptVAetFGfikoix(
            var4, null, var6, m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687.method_8320(var6)
         );
         m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
            var7
         );
         return !var7.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT();
      }
   }

   @Inject(method = "hasBlindnessOrDarkness", at = @At("HEAD"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(Camera var1, CallbackInfoReturnable var2) {
      if (m$$srZa5lBh3mT7FWlAyIHwQEFcP0TeLosKUEda6dn6WqjsYz8wLEOpI32Z1e71QXcMMwnb33ZdZO5DY9WQcmxoQI25Zna8HTjLq.isToggled()
         && (Boolean)m$$srZa5lBh3mT7FWlAyIHwQEFcP0TeLosKUEda6dn6WqjsYz8wLEOpI32Z1e71QXcMMwnb33ZdZO5DY9WQcmxoQI25Zna8HTjLq.m$$8CV8a85SDAGQio9hjG9UlxmwRlH15JeGS2zjcAGXUngaSadL0HbsuMX4F5QqsMrNaavgjkIoPILl6ufPhLHoMp4RGvJ4KG5Qq
            .getValue()) {
         var2.setReturnValue(null);
      }
   }

   @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isSpectator()Z"))
   private boolean m$$zdzs89YFekBv8KLGae1MVDQVoFjk0F54IA5Y9iRtDbmE451u5jlwHwpccmDRAQwtimiOdEtwCyvBAkHmMUND2L6XupLm3aIk9(boolean var1) {
      return !m$$JjiVZC1ygplRxg22UxIbDjFnL9Vb90WokfXGw7aqGeDiRjAh0VPIhAzeuEiqgT8QMuvcl4XUfOfHtXvKl6ipSDCf2oCz2VT7w.isToggled()
            && (
               !m$$AA5zDezRgvdLvAvLMD0KtI6WjnSlf2wMUc0Run2TsfH0Z3dQ0cOzijZbf1EnE1G9B4gPBe6clo1wAIU1wFXaUQWKO0XMAaxiq.isToggled()
                  || !m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1773
                     .method_19418()
                     .method_19333()
            )
         ? var1
         : true;
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(
      ObjectAllocator var1, RenderTickCounter var2, boolean var3, Camera var4, GameRenderer var5, Matrix4f var6, Matrix4f var7, CallbackInfo var8
   ) {
      3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(
         var2.method_60637(false)
      );
      this.m$$wgCNU6gnBrMr4qCvC8KcYrNmCp0XSxYLKkMY8KmvTLjEuELgfJfpCbKfmkw8D9BGsDVRZCv67E0sLshS3FMyWpuMU0MPPby0O = new MatrixStack();
      3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         this.m$$wgCNU6gnBrMr4qCvC8KcYrNmCp0XSxYLKkMY8KmvTLjEuELgfJfpCbKfmkw8D9BGsDVRZCv67E0sLshS3FMyWpuMU0MPPby0O
      );
   }

   @Inject(method = "renderEntity", at = @At("HEAD"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      Entity var1, double var2, double var4, double var6, float var8, MatrixStack var9, VertexConsumerProvider var10, CallbackInfo var11
   ) {
      if ((Boolean)m$$srZa5lBh3mT7FWlAyIHwQEFcP0TeLosKUEda6dn6WqjsYz8wLEOpI32Z1e71QXcMMwnb33ZdZO5DY9WQcmxoQI25Zna8HTjLq.m$$OWdgXoz69uzrpyR3HdHjs20haJCueZoXAKxh2iFyqnNBSBtCDKACFhEqEGvAZ2t1jRQT0jSR0jWiNIAs25O4yyHtU69e5IqmH
               .getValue()
            && m$$srZa5lBh3mT7FWlAyIHwQEFcP0TeLosKUEda6dn6WqjsYz8wLEOpI32Z1e71QXcMMwnb33ZdZO5DY9WQcmxoQI25Zna8HTjLq.m$$RTC62XVhqw1KkUj7jdwfx1CGu9l56xG0s3smzAbemPTos8feVIIe5RCmBJB2dEazz1HyQ92PIi6DKz0GqiL9yjlwRxpCL9WpB(
               var1,
               1213865305
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 65535
                     )
                     + (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 65535
                     )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            )
         || m$$CBzVFRbu0Oliql2CU0KU9Fn7kTFg65zU1U3b2jW4ov2hEu2KWZbZJZ0q0ToplN0a7zHP4KhOJLg5INAl5NmaDTlxMFuhgn5xq.m$$ZaD3M0jv7OKLL5o46rdCtPy8hIHUWkQwHiymBJrAs8Rx7AkYyizdJsbYM7bheQ2XDJQqqsI7QTERMWze3ESAiWCzZZRMyzfVV(
            var1,
            (
                     1502594451 >>> 16 & 65535
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 65535
                  )
                  << 16
               | (1502594451 & 65535)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 65535
                     )
                  & 65535
         )) {
         var11.cancel();
      }
   }

   @Inject(method = "onResized", at = @At("HEAD"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(int var1, int var2, CallbackInfo var3) {
      xMIRfWaNjMW8vojgdvy5yVm3ZoF8Cll0p2MkyXFhtDOyIDQBWvD9fCp0RPsOT6TBOjQ1p34m1pNjc7xwjo4B2Yv2aRPWrT2VL.m$$YoB1zQp6CLZqLUPILKdkG5c7htP3w0Fe09TqGxQfuI64WNNlavx4LTf9YPOoaJq1DPc7ubLPgNSvj61e7o3lvCrTRhHDSRp2e
         .method_1234(var1, var2);
   }

   @ModifyVariable(
      method = "getLightmapCoordinates(Lnet/minecraft/client/render/WorldRenderer$BrightnessGetter;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)I",
      at = @At("STORE"),
      ordinal = 0
   )
   private static int m$$fR6eEarIPxvybR1zV4KkcbhQRgMmTBM3M3Em5rMRZPJBe6vWUTmeR70l4mHSeN304bm1lz8s4uMydpwWnakD21Fe6wibSyEN1(int var0) {
      return m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.isToggled()
            && m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.m$$VHJ6p64N24N0M25oyuhth5vzwp83ziTyyxtiPXTsRRYz63S3H5rRbVf1KmmwdabnyipEibARObKwHJqz6E0vTnIG1T3sVglTQ
                  .getValue()
               == me.mioclient.m..wtn7JxsjS7H84JBFGfGgZ6oMegeFJZSHxoMCEfaZeiv3EjxaTHTEuIs2FJ0fM9t698Pz42a5yPln3q8V92JY7sEdP8sI9WPml.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$nbZFmHgYw3NH1NdZLJBaLgaMxB0PPWDFaRoqFOiOiI0BEWQJSgXJmnn2jNyYjNL1IdPart28XsNZMSxJLydPC4AuSv4YY0xrZ
         ? Math.max(
            (Integer)m$$H1sMGnOyIdTrfryYhGTQSkgLM4aLdWjT3jN3D654rYEFHDvGpwLVsHPGAxvfJo3JDQXUwR18GVPpA7FmZBAdhQua4dTf53dDT.m$$jVxShk5rXRDfargPoj3rXr6HiV6s7n8LJQwj2QuEjOIjD2Ixc5jKkKeOUO0nzpPpAcn2OynscJX8eqb7ROYkNjbw4O3xgzx7b
               .getValue(),
            var0
         )
         : Math.max(0, var0);
   }

   @ModifyExpressionValue(method = "getEntitiesToRender", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;isThirdPerson()Z"))
   private boolean m$$aaBlY2kZSTnSIK1CuOck1jRFfz4npfVQgapsxmjpEOH3k3140z22GhCd9BxFH0wp65wK68VXMkP80vOeJVZORXkiMwdLCa3DZ(boolean var1) {
      return m$$JjiVZC1ygplRxg22UxIbDjFnL9Vb90WokfXGw7aqGeDiRjAh0VPIhAzeuEiqgT8QMuvcl4XUfOfHtXvKl6ipSDCf2oCz2VT7w.isToggled() ? true : var1;
   }

   @ModifyExpressionValue(method = "method_62214", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/DimensionEffects;isDarkened()Z"))
   private boolean m$$Ak2eHYNVXPpGK8pnbRug4YxH1DLIhPJTEbYJxGY0mpn9PkRvhXgzLebzvirC4RkacUFYgacnWBiWLqbtiUmwVe7wD2qf4mg8K(boolean var1) {
      return m$$50oHcTid7Wwqugv9tr6hJF5LFxoOHa45SqM4YGe9h0CwxncpvglE5yrxt0oY8zp3rTWf3xl7HUj3Pf6Lnaa43PT6IPYs3DkAs.isToggled()
            && m$$50oHcTid7Wwqugv9tr6hJF5LFxoOHa45SqM4YGe9h0CwxncpvglE5yrxt0oY8zp3rTWf3xl7HUj3Pf6Lnaa43PT6IPYs3DkAs.m$$zU3wePhNR4gmSuXzKZZl8MJPvE75SFwu6DM1S0RmUS6TFJv4yFXEX74euvRKlwnmPQogu0iOp00I9KMyOosXY4mmfFK8Z2FPf(
               (
                        ~(
                                 (
                                       768655462 >>> 16
                                          ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & 65535
                                    )
                                    & 65535
                              )
                              + 1
                           & 65535
                     )
                     << 16
                  | (
                        768655462 & 65535
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 16
                              & 65535
                     )
                     & 65535
            )
         ? ((m$$HF6xcp0tb4bRXiB1EXcTEHaNi5cBmGg2yStyyaxeBxioFrqtzkvHzkRpLiE7Erm19nrVaCKZMYCFGdtMDhWoWvb2QbVp1mQv2)this.field_4085)
            .mio$getOriginalEffects()
            .method_29993()
         : var1;
   }

   @Inject(method = "renderWeather", at = @At("HEAD"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      FrameGraphBuilder var1, Vec3d var2, float var3, Fog var4, CallbackInfo var5
   ) {
      3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
         1.0F, 1.0F, 1.0F, 0.25F
      );
   }

   @Inject(method = "renderWeather", at = @At("TAIL"))
   private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(
      FrameGraphBuilder var1, Vec3d var2, float var3, Fog var4, CallbackInfo var5
   ) {
      3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
         1.0F, 1.0F, 1.0F, 1.0F
      );
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$LGLFak5nbFECYdITscFpInQHGvLyjB6pb6cOAakiO2zDGdLGYbKOMcrVV59Rx3dlrn0ekrR2pTy57miCyeGRkPm0O0rFavrAH(CallbackInfo var1) {
      this.m$$KHvmrZhZUvwXyw6eV6NHDOSRyVwNsxh3Yy0vf3vaF9ymPpfkNj4mF9mcHxUZVXc4vUyvCmaWablHph7DNV3lKJVpBygNmq2of = new ObjectArrayList();
      this.m$$ymXycynkG22ax08L4sAaVkN0BkSPZZz75JnV7hY878lN521YtqgYpHj1YUSn5LmXrU6nmnWvZzKLzXQNbhm5ALS0Wu63arUMR = new ObjectArrayList();
   }

   public void mio$pushFramebuffer(Framebuffer var1) {
      this.m$$KHvmrZhZUvwXyw6eV6NHDOSRyVwNsxh3Yy0vf3vaF9ymPpfkNj4mF9mcHxUZVXc4vUyvCmaWablHph7DNV3lKJVpBygNmq2of.push(this.field_53080);
      this.field_53080 = var1;
      this.m$$ymXycynkG22ax08L4sAaVkN0BkSPZZz75JnV7hY878lN521YtqgYpHj1YUSn5LmXrU6nmnWvZzKLzXQNbhm5ALS0Wu63arUMR.push(this.field_53081.field_53097);
      this.field_53081.field_53097 = () -> var1;
   }

   public void mio$popFramebuffer() {
      this.field_53080 = (Framebuffer)this.m$$KHvmrZhZUvwXyw6eV6NHDOSRyVwNsxh3Yy0vf3vaF9ymPpfkNj4mF9mcHxUZVXc4vUyvCmaWablHph7DNV3lKJVpBygNmq2of.pop();
      this.field_53081.field_53097 = (Handle)this.m$$ymXycynkG22ax08L4sAaVkN0BkSPZZz75JnV7hY878lN521YtqgYpHj1YUSn5LmXrU6nmnWvZzKLzXQNbhm5ALS0Wu63arUMR.pop();
   }
}
