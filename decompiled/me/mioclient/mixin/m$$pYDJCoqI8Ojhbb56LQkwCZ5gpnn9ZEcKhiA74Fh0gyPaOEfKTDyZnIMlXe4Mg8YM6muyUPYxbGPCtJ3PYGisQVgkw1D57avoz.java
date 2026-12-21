package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import me.mioclient.m..0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb;
import me.mioclient.m..0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh;
import me.mioclient.m..2K3zzNd19VaLubcyoZMt6nsMA8gm9Ks6At7rvsRqMxLt7v713niT88Z6Fkd4aFOChAUuRTJP19UDho4x3RfyUFqVsI45JjxVi;
import me.mioclient.m..6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
import me.mioclient.m..7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS;
import me.mioclient.m..7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2;
import me.mioclient.m..RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R;
import me.mioclient.m..Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC;
import me.mioclient.m..drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa;
import me.mioclient.m..ngwg8fTtoOoDXHuvM7rQ6l7gngZbp1iZUdtAfFU14IzEqfuGgJFAdZPT3KarwIDr7AGhdLNcCUrLz0FBv5C6tAEQ7NAYSEl2T;
import me.mioclient.m..oRHJQWTrcmf8p7S7OrClvPCdl9sx2m3MiyV6YTaqEn1Mg8ahUxfHzfKu1iPlYTVDBpohy3N9exkz7FvKMSZgpqJCaBMKRYLbq;
import me.mioclient.m..v8v8UVuy8ui4LQgAeJ3uzhm525EfSSSdvg5Hv2S3HeeOaHv0VUf3txWUowlbKfGhpM3s9oY0VavnlouAggp9ZSaZNX5ZtqHGP;
import me.mioclient.m..TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import me.mioclient.m..pGvcv5DChYKVvlbcv0ig8c4vP3wRCcu1s53F7xm9tMZCAxS6N0bHiwbGDjATQjrd27urHrplwo0KUAz4pspXYdsP4nvIdkBLO.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ClientPlayerEntity.class)
public abstract class m$$pYDJCoqI8Ojhbb56LQkwCZ5gpnn9ZEcKhiA74Fh0gyPaOEfKTDyZnIMlXe4Mg8YM6muyUPYxbGPCtJ3PYGisQVgkw1D57avoz
   extends AbstractClientPlayerEntity
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82,
   ngwg8fTtoOoDXHuvM7rQ6l7gngZbp1iZUdtAfFU14IzEqfuGgJFAdZPT3KarwIDr7AGhdLNcCUrLz0FBv5C6tAEQ7NAYSEl2T {
   private static 0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh elytrafly = (0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.class
      );
   private static TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R swing = (TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         TrTFkzOB4Fo0w8SGr0aNe1Dz8TkTtUjfstLJ2T5OpfoBWT3SM57Rvf0Mme81BzLZnZW0doUODjgPVVgw6KWv6eBZfrD3j371R.class
      );
   private static 0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb noslow = (0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb.class
      );
   private static 7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS entitycontrol = (7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         7asR1m6msy4qQ8giUQRI0c3QXEtnOWwZKmmsr7wSAfbWgaqWaCsxFxVeK9qeZV7eQNtgorblQKOvkRA51a5EgMlPYM8jR8qJS.class
      );
   private static 7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH sprint = (7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH.class
      );
   @Shadow
   public Input field_3913;
   @Unique
   private Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ = new Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC();
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   public m$$pYDJCoqI8Ojhbb56LQkwCZ5gpnn9ZEcKhiA74Fh0gyPaOEfKTDyZnIMlXe4Mg8YM6muyUPYxbGPCtJ3PYGisQVgkw1D57avoz(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   @Shadow
   protected abstract void method_3148(float var1, float var2);

   @Shadow
   public abstract float method_5695(float var1);

   @Shadow
   public abstract float method_5705(float var1);

   @Shadow
   public abstract void method_33689();

   @Shadow
   public abstract boolean method_6115();

   @Shadow
   private void method_3136() {
   }

   @Inject(method = "swingHand", at = @At("HEAD"), cancellable = true)
   public void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(Hand var1, CallbackInfo var2) {
      if (swing.isToggled()
         && swing.m$$sfvr8lWm1SI80MN5pOhSG6xXdTjzrzYWoVIfZXJtZY7aZMbvQVjtEGl1OA8WFT2TFocEeCAaUUfm2JljSG1kCG1Et49lhFlLZ.getValue()
            != zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$tuhSsAeADU2PNcMoWYGnDs2XbyZkovDgZqDybzohwQZfRN4DcRtu4tSwwFIzq5R0SKtWiOaVlkDIXPiBlyQrOmsDtLmmeEk3b
         )
       {
         if (swing.m$$sfvr8lWm1SI80MN5pOhSG6xXdTjzrzYWoVIfZXJtZY7aZMbvQVjtEGl1OA8WFT2TFocEeCAaUUfm2JljSG1kCG1Et49lhFlLZ.getValue()
            != zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$6Lfk03pfDt1oXLUEqwGtnzEf84oQucu0KxnOcZdg0FaPnr9YivIZ4zrjmvQMlpd7FlvY4niTL4Tgnx5WamCdqhyt8y00p83SZ
            )
          {
            super.method_6104(
               ((zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)swing.m$$sfvr8lWm1SI80MN5pOhSG6xXdTjzrzYWoVIfZXJtZY7aZMbvQVjtEGl1OA8WFT2TFocEeCAaUUfm2JljSG1kCG1Et49lhFlLZ
                     .getValue())
                  .m$$x8h2gtxr5tQRlrgmF9m9DWDKA206pnEeSWRf8GU3AtV7oVA2DVclr9pdJMSBFysvbtA8jaXyGECBHm1Mo73N8lXL38ZHt9CxO()
            );
         }

         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724
            .field_3944
            .method_52787(new HandSwingC2SPacket(var1));
         var2.cancel();
      }
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = Shift.BEFORE))
   public void m$$OEp0YT29NNw42heIP0zmUASyxkpkgoNDAf3XefGfcuFiBO7f9sZHIryBvav7JKblNZDhvgVG6hujSvCycPiIiJ2hCkzUT8lyU(CallbackInfo var1) {
      if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724 != null
         && m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687 != null) {
         m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
            new drRamKEFYoNSWn0JcXquuSBLpOaARQW8WLek4wXjdGqZ11chwckYWLP1yq7bvtgeiiKRjyAFITgP6m6MBuANqykfdttjGVbNa()
         );
      }
   }

   @Inject(method = "tick", at = @At("RETURN"))
   public void m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(CallbackInfo var1) {
      if (m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724 != null
         && m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1687 != null) {
         m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
            new NQt2798j6vOZRlMQMSWVrj9gQpt0IiJ5SfvOefoOgbO9y2jwu2HDCktlkccFsXkZBM41wWExM9SCZbDCTUIM1K3LUATNdPJA2()
         );
      }
   }

   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      MovementType var1, Vec3d var2, CallbackInfo var3
   ) {
      Vec3d var4 = new Vec3d(var2.field_1352, var2.field_1351, var2.field_1350);
      RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT var5 = new RHys9TOooD3zF1cHGY7ucPFtNFKeacnS8W0qJ6Op5GrdRvSJ6xvs7jWpVCGEDkRr4cgrcKgQdij0gE18yBm8OiQtUjCV4WLsT(
         var2, var1
      );
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         var5
      );
      if (!var5.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
         if (var4.equals(var5.m$$0D4UhiR3b81IFcbqRbXTUYu3F2ZuNij5x7VoQlzKir5KJeN6YEGRFq4JcU3qvyzhgdjQSZ5VVIggxr0De01bePG76QQCKH0FG())) {
            return;
         }

         var3.cancel();
         double var6 = this.method_23317();
         double var8 = this.method_23321();
         super.method_5784(
            var5.m$$oRsPOxEzXI6zmMx5y4AhbH8XQspiGNTZrZp22tezksjg6xH1VDe0ZHN8tz3FKPV7qXncaUBLPYjrkF1plyEPXtHYjxCgzwHP5(),
            var5.m$$0D4UhiR3b81IFcbqRbXTUYu3F2ZuNij5x7VoQlzKir5KJeN6YEGRFq4JcU3qvyzhgdjQSZ5VVIggxr0De01bePG76QQCKH0FG()
         );
         this.method_3148((float)(this.method_23317() - var6), (float)(this.method_23321() - var8));
      } else {
         var3.cancel();
      }
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$a8nwcIEz33qkF56tQDYbl9rprqGd3Tsn4GoVo2pwzYrCRocxTQNsPP2ZDLImj5yUznS6ZqjdgoLbaTpHDaufClBvXzXoNsQlo(CallbackInfo var1) {
      this.resetEvent();
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
      );
      this.method_5814(
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$yG7Vzn7UI3rX3AW1QetNZ1G1mwmbS3FV2xQUWBUSh6rFC9CJ6JnYCV1D0IlfuXaCj8eV1eoOwyYwQa6gHrql94o7iXneNX3PQ(),
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe(),
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm()
      );
      this.method_36456(
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$lBMmZ3EFGsIOfhaVQz008Yv3NuM6ysFzSUvg2E3fVP8L6apEGJgU39OqRFrMeP68AR630GRDxDz6biVuU6CvLHs1diCRSWaKR()
      );
      this.method_36457(
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$Q60NwpX5crKBVe0NTEFmRtXQsQdVCRv8mQ8MvNe16Xe87e9OQDmFLZ3doXEg0Y7Zs8SYeknLpvH924iqybOnJEKKCKrgOhxKI()
      );
      this.method_24830(
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33()
      );
      if (this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
         var1.cancel();
      }
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Ljava/util/List;iterator()Ljava/util/Iterator;", shift = Shift.BEFORE), cancellable = true)
   private void m$$NtFIT6zaieEXzonXBenBHliG2woXkNgJjt4X3OkMyxQvkprFTKxt7G9OnHROZGaijRc67jurn4oNhpQ3ClXIfJPZ6vQ1PDJfh(CallbackInfo var1) {
      if (this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$yG7Vzn7UI3rX3AW1QetNZ1G1mwmbS3FV2xQUWBUSh6rFC9CJ6JnYCV1D0IlfuXaCj8eV1eoOwyYwQa6gHrql94o7iXneNX3PQ()
            != this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl()
         || this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe()
            != this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$i6zAWzvAvxtGBakAMZhDHKw70Tg5GbQLWyljf1ChJ6oLfTfGLogiAAkU7ealKKP3OQekQcvv9gJHSnt6BxOnxEaEOs2YcyDpB()
         || this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm()
            != this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$ITvaiL89DphIfe0Epjfanx98bHBBVd8yseRP7GMWIfjXyZbkVy0t9xaVUfxXjpt5jEwR13pKYBfQPhhjSYDlZc0h0zOwb0S5t()) {
         this.method_33574(
            new Vec3d(
               this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl(),
               this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$i6zAWzvAvxtGBakAMZhDHKw70Tg5GbQLWyljf1ChJ6oLfTfGLogiAAkU7ealKKP3OQekQcvv9gJHSnt6BxOnxEaEOs2YcyDpB(),
               this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$ITvaiL89DphIfe0Epjfanx98bHBBVd8yseRP7GMWIfjXyZbkVy0t9xaVUfxXjpt5jEwR13pKYBfQPhhjSYDlZc0h0zOwb0S5t()
            )
         );
      }

      this.resetRotations();
      if (this.method_24828()
         == this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33()) {
         this.method_24830(
            this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$JlXT0s5U4zTOmVfzlSAwEPBRd8FtaQtMLSTZC8r5abmvtUnYqfI4FhsEQ5H4pVnUyeB5K3qK1z0yYM3XXWNCDpLBQsgjENMG9()
         );
      }
   }

   @Inject(method = "sendMovementPackets", at = @At("RETURN"))
   private void m$$xywraAZxC3SLTK96kRMh7cNwSD2Qss427nzq1UR3Z9S4o6PGrAwjB8O8EYshNcTMnJ5qfU8pieX9vBUb7H3pYPGCsdMFmmZaL(CallbackInfo var1) {
      Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC var2 = new Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC(
         6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY,
         this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
      );
      if (this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
         var2.m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb();
      }

      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         var2
      );
   }

   @ModifyExpressionValue(method = "sendMovementPackets", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getX()D"))
   private double m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(double var1) {
      return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$yG7Vzn7UI3rX3AW1QetNZ1G1mwmbS3FV2xQUWBUSh6rFC9CJ6JnYCV1D0IlfuXaCj8eV1eoOwyYwQa6gHrql94o7iXneNX3PQ();
   }

   @ModifyExpressionValue(method = "sendMovementPackets", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getY()D"))
   private double m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(double var1) {
      return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe();
   }

   @ModifyExpressionValue(method = "sendMovementPackets", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getZ()D"))
   private double m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(double var1) {
      return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm();
   }

   @ModifyExpressionValue(method = "sendMovementPackets", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F"))
   private float m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(float var1) {
      if (this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$89KUPBmglFbIumfZDBkDSS2a0yQdgUClluONpCxgKE83LeqP1ZnyE51hLsyEVrfDfsoebC3LYvayFzSxY68lBgIniiJXSMQFs()
         != var1) {
         return var1;
      } else {
         return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$89KUPBmglFbIumfZDBkDSS2a0yQdgUClluONpCxgKE83LeqP1ZnyE51hLsyEVrfDfsoebC3LYvayFzSxY68lBgIniiJXSMQFs()
               == this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy()
            ? var1
            : this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy();
      }
   }

   @ModifyExpressionValue(method = "sendMovementPackets", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch()F"))
   private float m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(float var1) {
      if (this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$pvIvFMXRUTJ8dgkZsnzxA0DZuw4wqtRsqFoZ9mnVn4jDArZk2NwY6plqoEV1GtE7QMYGfFHRRHf4UmG4utALbii5AhpWQXy0z()
         != var1) {
         return var1;
      } else {
         return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$pvIvFMXRUTJ8dgkZsnzxA0DZuw4wqtRsqFoZ9mnVn4jDArZk2NwY6plqoEV1GtE7QMYGfFHRRHf4UmG4utALbii5AhpWQXy0z()
               == this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L()
            ? var1
            : this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L();
      }
   }

   @ModifyExpressionValue(
      method = "sendMovementPackets",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isOnGround()Z")
   )
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(boolean var1) {
      return this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
         .m$$4L5KTnheMI6QUOjrIDkrPZEcxntKRmN8AyP52YBY3mSo05j5J7oNv6XDIT1GMBNDtOIWqet0f76wAm9ddTRhp3UcE9HZfzt33();
   }

   @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/PlayerInput;sprint()Z"))
   private boolean m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(boolean var1) {
      return sprint.isToggled()
            && sprint.m$$ZkiUAEUQwoGWSfLpQIs0pr7PjotS8Z0b2tSkOEAzcwCLuNfin2fBAAD1y3zQUJOYtPz3DQwg6VLtxsYvHGe1bO3q0Tov45FVc(
               (
                        ~(
                                 (
                                       -746330768 >>> 16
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
                        -746330768 & 65535
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 16
                              & 65535
                     )
                     & 65535
            )
         ? true
         : var1;
   }

   @ModifyArgs(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;setSprinting(Z)V"), require = 0)
   private void m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(Args var1) {
      if (sprint.isToggled()
         && sprint.m$$hJejIIy30k9dvIqbtuR8qxsPXMM81zRi5PA6PBN1VI2tX7958oQjdWKfKZrxhCLDaQ8jO9PbTsDXXB5GsJgtLl2gKbBCnfwLF(
            (
                  ~(
                        ((-87569923 & 65535) << 16 | -87569923 >>> 16 & 65535)
                           - (
                              ~āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                     )
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 65535
               )
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 65535
               )
         )) {
         var1.set(0, true);
      }
   }

   @Inject(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;canStartSprinting()Z"))
   private void m$$h6YK9QjDoMTr6MXOhtlGTjBp7y0YtqKAgZLe07Ls67QzPUmzRr17jYrMRTv0uHNS5s8YWDE9aAK2nmZbLbd8ZKM3Ox497EJfz(CallbackInfo var1) {
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         new v8v8UVuy8ui4LQgAeJ3uzhm525EfSSSdvg5Hv2S3HeeOaHv0VUf3txWUowlbKfGhpM3s9oY0VavnlouAggp9ZSaZNX5ZtqHGP()
      );
   }

   @ModifyExpressionValue(
      method = "applyMovementSpeedFactors",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z")
   )
   private boolean m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(boolean var1) {
      if (oRHJQWTrcmf8p7S7OrClvPCdl9sx2m3MiyV6YTaqEn1Mg8ahUxfHzfKu1iPlYTVDBpohy3N9exkz7FvKMSZgpqJCaBMKRYLbq.m$$XftmB67EIcBOopmHasfYf4J5CMrNHnLr6BuJmzAcoBHw9rM3EIg4HDsVlSp5sWpefAcfg3jE3VY621853YWALj2be5DbIx3za(
         (
               -691576933
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 65535
            )
            - (
               āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >> 16
                  & 65535
            )
      )) {
         return var1;
      } else {
         U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var2 = new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk();
         m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
            var2
         );
         return var2.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT() ? false : var1;
      }
   }

   @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      double var1, double var3, CallbackInfo var5
   ) {
      2K3zzNd19VaLubcyoZMt6nsMA8gm9Ks6At7rvsRqMxLt7v713niT88Z6Fkd4aFOChAUuRTJP19UDho4x3RfyUFqVsI45JjxVi var6 = new 2K3zzNd19VaLubcyoZMt6nsMA8gm9Ks6At7rvsRqMxLt7v713niT88Z6Fkd4aFOChAUuRTJP19UDho4x3RfyUFqVsI45JjxVi();
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(
         var6
      );
      if (var6.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
         var5.cancel();
      }
   }

   @Inject(method = "getMountJumpStrength", at = @At("HEAD"), cancellable = true)
   private void m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(CallbackInfoReturnable var1) {
      if (entitycontrol.isToggled()
         && (Boolean)entitycontrol.m$$5sfmmFX9PSzuzakNMSrGraP6OsGkxEV3Mhdbgb9pvMpF2TzgbUN3BtSU1yMBcoLDHm1ygMedPpCWxPK8LyC4tYIrPcdhpOFDG.getValue()) {
         var1.setReturnValue(1.0F);
      }
   }

   @Inject(method = "tickNausea", at = @At("HEAD"))
   private void m$$fR6eEarIPxvybR1zV4KkcbhQRgMmTBM3M3Em5rMRZPJBe6vWUTmeR70l4mHSeN304bm1lz8s4uMydpwWnakD21Fe6wibSyEN1(CallbackInfo var1) {
      if (noslow.isToggled() && this.field_51994 != null) {
         this.field_51994.method_60705(false);
      }
   }

   @Inject(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isGliding()Z", shift = Shift.BEFORE))
   private void m$$KgsA96MC4T4eH6W0XsD6gEUJxCz5GU4uazh6mqzZZEg5IcvKpdzsTNWdlxDRqzB2X3Og2j3TkDMOzEdzjRLwJz0tDZCIQJ5av(CallbackInfo var1) {
      if (elytrafly.isToggled()
         && elytrafly.m$$LseN3gBbProNpiYF8rpQAGW8IvyAOilp1rxGFsjebeii9JzwbtI3sJlEAdzxR2DsO2inDsAxFgtMCvzeltg8UPFAmEhdFuOWb(
            (
                     (int)(
                           99833L
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       >>> 16
                                    & 65535
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & 65535
                              )
                        )
                        & 65535
                  )
                  << 16
               | (int)(
                     31981L
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 16
                              & 65535
                        )
                        + (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 65535
                        )
                  )
                  & 65535
         )) {
         boolean var2 = m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724
            .field_3913
            .field_54155
            .comp_3163();
         if ((
               elytrafly.m$$XllnuTY2kO7g28STWd7xPc2rdZWa1U9P2KWG708Dj6nYph2kkP9ur7vb68Kvg60QnxljDG9VYLD4y0oAB10OVr5M2vqGfw9oh.getValue()
                     != me.mioclient.m..0mCWVtpihU5GSPj5gylZY14ZMz9vniNg1E7vWfFJ5niTTp8p8jrrtg4M3Z8CqPRXCBjfshVRalMpyNfktZLRTKIkSrnMSuHFh.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$m6kBUyXiVyLjgrWjII6Uuxkt3ES7yiuoT8LslqZUYihjTjfjnBGYFmY3swJ8Y4H5GmsGhErbqpxf8DxAwZLm4MNMz1lDsBRcG
                  || (Boolean)elytrafly.m$$d4tTmnjmCkFfWRXS8xAuqDiNmDOjtcIk9iuPL8zWTxlMf8zey5pPCbPbjlSGSvzkW9uRJKvbqiLoyWcZCOXpY8QHwpqQBNnGB.getValue()
                     && m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724
                        .field_3913
                        .field_54155
                        .comp_3163()
            )
            && var2) {
            elytrafly.m$$IIZdnPWN4OUIzHUCS7SVLSgvpwboCyz161a2ICRwBI0V7TIFlu3BALprZ8VlzUH1pDnvoOtajj7XGQgVOSeIlUSoTFv8MFQqt(
               210141634
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 2
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> 1
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     << 1
            );
         } else {
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$q3dcwnjlRefRR8b0gk7kdxMgDFJ5LXHRRbofHRb8ZE2GEOJRbIC22rYC6BOfvtJTSTNd4jGS2IFIaV87GR9zHVWcUnLK6i7Ul
               .m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(elytrafly);
         }
      }
   }

   @Inject(method = "shouldSlowDown", at = @At("HEAD"), cancellable = true)
   private void m$$a8nwcIEz33qkF56tQDYbl9rprqGd3Tsn4GoVo2pwzYrCRocxTQNsPP2ZDLImj5yUznS6ZqjdgoLbaTpHDaufClBvXzXoNsQlo(CallbackInfoReturnable var1) {
      boolean var2 = m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.method_20448()
         && (Boolean)noslow.m$$qKP1jbGuljJ3TZxYSXc7Jj3J750QCPRHT9Ewe2PjeMVO5opWyS2EQ4m5ECo7TF9MAiqJMK3MFIFp0bKYc8Xj723cqvCuQw4ej.getValue();
      boolean var3 = !var2
         && m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.method_5715()
         && (Boolean)noslow.m$$yxsmAl9DnQ0qaxDzqP11RWQreaWCmjTIjNLd3kbpcNYyT3DsWxAmz6edn92G7WJCp50tZHxK7QnD0FZlyAa3W7mFEDNhtpXi5.getValue();
      if (noslow.isToggled() && (var2 || var3)) {
         var1.setReturnValue(false);
      }
   }

   @ModifyExpressionValue(method = "canStartSprinting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
   private boolean m$$C7jwyCZGOGmxYHR6CinqHYKGpwwojfCUt8uyzjRA2awICUF3ogkSBtJt9OZZ5TwdqY7XMH0WNbqisrPkOMONx1NLAAWZsoOL0(boolean var1) {
      return noslow.isToggled() && noslow.m$$wBSi6baukivfrHeNtIHu8u56hPx2fgo06hOOjTmir8bqFN112wZB6YtrkhR60h1iBjNbYcxwoeaPgSMRgBHkZHszlnkeTyH8O.getValue()
         ? false
         : var1;
   }

   public void sendMovementPacketsWrapper() {
      this.method_3136();
   }

   public void superTick() {
      super.method_5773();
   }

   public void resetEvent() {
      this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ = new Xxt0vZAUlCIG3cnWnf6fY0lpqcv1AZ9XGFCFR538DkKdZHi99BU6Z2pKPug7rKnGUa0ugRieg2b5BYSliyG2ixSDDZfleK2cC(
         6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69,
         this.method_23317(),
         this.method_5829().field_1322,
         this.method_23321(),
         this.method_36454(),
         this.method_36455(),
         this.method_24828()
      );
   }

   public void resetRotations() {
      92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$NW5KakVlfezmaCceGB5sGcQTFfBRJenL6UbwHurDyMOJp1R5e1HUex9HMsqvCe2SmZJF7BEBnPp6nhp4FvhDpYq5Qjkj6Xkyi
         .m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(
            this.method_5765()
                  && !this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                     .m$$vH1bMafUTTX3QAasWwLMJrZi9QyXNVJIotlHjxRoHmYR2hp5TXuCYZhSGyEq2RqChjQiawX0OcoDlJ1HPSo8r3XnmY9dTcvia()
               ? this.method_5854().method_36454()
               : this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
                  .m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy(),
            this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$V97y9Rf5S3WnCfOVfssyr4BMdl6mR3hnnna1kC0C1Yp8SUjJAxmgzFhzZl1oHZRfMsAOmoGufdzXBSm0srL5HacHxRard0p8L(),
            (
                  (
                              (270674900 >>> 5 | 270674900 << 27)
                                 ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    << 7
                           )
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                        >>> 11
                     | (
                              (270674900 >>> 5 | 270674900 << 27)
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
                  >>> 16
         );
      if (this.method_36454()
         == this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$lBMmZ3EFGsIOfhaVQz008Yv3NuM6ysFzSUvg2E3fVP8L6apEGJgU39OqRFrMeP68AR630GRDxDz6biVuU6CvLHs1diCRSWaKR()) {
         this.method_36456(
            this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$89KUPBmglFbIumfZDBkDSS2a0yQdgUClluONpCxgKE83LeqP1ZnyE51hLsyEVrfDfsoebC3LYvayFzSxY68lBgIniiJXSMQFs()
         );
      }

      if (this.method_36455()
         == this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
            .m$$Q60NwpX5crKBVe0NTEFmRtXQsQdVCRv8mQ8MvNe16Xe87e9OQDmFLZ3doXEg0Y7Zs8SYeknLpvH924iqybOnJEKKCKrgOhxKI()) {
         this.method_36457(
            this.m$$wcRf2uUvIU7UMminZcXfsXVImZqa5yS2Upuu1pfQv3FKg8Xsw3al3INrFrX9zlPv3TBr4eyUGXUaMuSmZANh5EXJc6pzXadzZ
               .m$$pvIvFMXRUTJ8dgkZsnzxA0DZuw4wqtRsqFoZ9mnVn4jDArZk2NwY6plqoEV1GtE7QMYGfFHRRHf4UmG4utALbii5AhpWQXy0z()
         );
      }
   }
}
