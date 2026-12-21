package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.authlib.GameProfile;
import java.util.List;
import me.mioclient.m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu;
import me.mioclient.m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb;
import me.mioclient.m..4mV71x6TnDXp6oZYX54aoSNictrBDI242SullAd3twzyQU7YpzqCpbyYiEIZ6ULJjlaj8sd1F2jHeQqsBmV9gsu7MgM3UtgyL;
import me.mioclient.m..7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH;
import me.mioclient.m..EXhOqVmfGEfzvnY5kFMpwUvR6UAiXmNm6OreroFRvSo3VcovtRobmkPnaamZaZSvIjBRdypvatHxMtyExbC4XlVb2eoNhvejC;
import me.mioclient.m..Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg;
import me.mioclient.m..UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd;
import me.mioclient.m..c9jMbh1IiMTQCK9gtzGzmtRJWOHNyvtwv63vKB8VWyFFRbuOOxz3IzKGfz0bWCYpEFddpIzL6jSeJHHuWBLKPZQyHokMEeEqE;
import me.mioclient.m..dCZTfMRVfeYPXsQeXSgP82nfd4ik2eYhWMntsOvAPNzaKYWGiQ9Sqmfu4Y8s7YKzCxysFYeRLCLO0gQ6XwtJw62fTTTmt4ofQ;
import me.mioclient.m..hkgG1G8bNQKf8QwyD6UPaAvQHyF8tzJuMPKftefchKWSSUdcZXbutSMtwczmPVeEem54n0tznH3sGZywzcga5c9IvBYvWmDsJ;
import me.mioclient.m..kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4;
import me.mioclient.m..uVIFkBgj8JoqhMxROywPx1r6LVZQKRc19yxBxNEqHA3Ps2EGBaj5ZlnsgvmZkKvPCpkSf7XRCRxqq4elhgeVa6Stb431yyTUN;
import me.mioclient.m..xQ8jgx5howJKGmMwgMbM6XY1HDJnKjLumWj5cbrlxmQsb1iu27roC6c5V6l60cyfcejJAI13OkEqUwU9B2XRuHuFcczhTmBIi;
import me.mioclient.m..0Vdcp8iLoj2fBQamH9Lk2iYsw1DemKaOQZ3Cgr5RFRYvAKVfkEprMNxQuoXPD2zYRRoA4mbEkBTWtt4Mpdx6av6o9z68Doyg7.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class m$$IdmPNGPYzocKrxl7NEZGAyTI52O49JPj6YU8mLBjmECVkiw8EP7PIFNrEDm8DArZyBQLZgQFtBqoJ4W25T2LTvQLb4y9a4WXX
   extends LivingEntity
   implements hkgG1G8bNQKf8QwyD6UPaAvQHyF8tzJuMPKftefchKWSSUdcZXbutSMtwczmPVeEem54n0tznH3sGZywzcga5c9IvBYvWmDsJ {
   private static final uVIFkBgj8JoqhMxROywPx1r6LVZQKRc19yxBxNEqHA3Ps2EGBaj5ZlnsgvmZkKvPCpkSf7XRCRxqq4elhgeVa6Stb431yyTUN m$$MlbGEGR6g7TmrzKeTdfsOkGvcgdBvpOgFqK4FiuZ8PQ42k9oXKZ8u7jaim3dfDBbyQYpBixFIDsr0OQ5PXF8HTS0C184M82NU = (uVIFkBgj8JoqhMxROywPx1r6LVZQKRc19yxBxNEqHA3Ps2EGBaj5ZlnsgvmZkKvPCpkSf7XRCRxqq4elhgeVa6Stb431yyTUN)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         uVIFkBgj8JoqhMxROywPx1r6LVZQKRc19yxBxNEqHA3Ps2EGBaj5ZlnsgvmZkKvPCpkSf7XRCRxqq4elhgeVa6Stb431yyTUN.class
      );
   private static final 7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH m$$epWzXO47ZorzfEbHReaKXtM1xLGKiCOl9i5QjCpLktXOoYtUWsvuJLYtKMd7vwDQnllsCfn9cPFy84CxAJ82NBiZ409okMIDR = (7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         7dBQtMll6jPXZNNL0JKdy4p8eVbJZI7oOTeXRzLBqSEEEcap1JnngIGWGk1FEqPXsknugaL3HnAmbnnwAQwHFkcn4wsLUZFKH.class
      );
   private static final Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW = (Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         Sa9EL6x1Z9Ql7bo36MeQFajuM94KyzDMfXUXVs4dWApHaRVWxAcRnYD1iRGv2o9XopoaJ0Ja6zJqvtysSRryk9tfO32Fqz1Cg.class
      );
   private static final 0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb m$$dqgASIaDtYYe3zYFD5wVnvar7p3RBBCX62DOFFw1NoiiZYC60ich0h1LKqIfRGasndJsEg7XDQNm5wptYmzZ4PJ3EIRktYkCT = (0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
      .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
         0ELvbOGPBPwaXaKT77mQlfFqgSatbg7fM0zpWHyq5c3v7FsjbOz4FVV9ktWElsESGM7r1stawHXW0J1HsxG1A9J2dEC9RkIMb.class
      );
   @Unique
   private long m$$x4y1blatyyRVyXKM0YH6DiW6dcPNAbce9T1RZS3afbLJqHdKjpD3P5JoNnbi1OEW1hLRvtHViNpJIdzyY2me08v7lhkJ7JZG3;
   @Unique
   private long m$$jB8bUegGwiX8os37EncQWhICHXYVjygCQp93SeCB3P1zux2vbMaCUPdV5NoOzuZ5zP13WH7VvDLBAfcOGhBaBi7uFbmswRJqq;
   @Unique
   private kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4 m$$TYnu2yLwyhqk8o4kacD7x6TtYPSUAWe2dlj1UhzrwyfntZU0bCkisgTIh0gp36MgNYkd55wdPTQIh5ZxGbxN9sCE5iHhjwFa4;
   @Unique
   private boolean m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5;
   @Unique
   private int m$$gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf;
   @Unique
   private Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Shadow
   public abstract PlayerAbilities method_31549();

   protected m$$IdmPNGPYzocKrxl7NEZGAyTI52O49JPj6YU8mLBjmECVkiw8EP7PIFNrEDm8DArZyBQLZgQFtBqoJ4W25T2LTvQLb4y9a4WXX(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      World var1, BlockPos var2, float var3, GameProfile var4, CallbackInfo var5
   ) {
      this.m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D = new Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo();
      this.m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D
         .m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg(
            dCZTfMRVfeYPXsQeXSgP82nfd4ik2eYhWMntsOvAPNzaKYWGiQ9Sqmfu4Y8s7YKzCxysFYeRLCLO0gQ6XwtJw62fTTTmt4ofQ.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               this
            ),
            (
                     -183451541 >>> 24 & 0xFF
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & 0xFF
                  )
                  << 24
               | (
                     -183451541 >>> 16 & 0xFF
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 8
                           & 0xFF
                  )
                  << 16
               | (
                     -183451541 >>> 8 & 0xFF
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 0xFF
                  )
                  << 8
               | -183451541 & 0xFF
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 24
                     & 0xFF
         );

      for (EXhOqVmfGEfzvnY5kFMpwUvR6UAiXmNm6OreroFRvSo3VcovtRobmkPnaamZaZSvIjBRdypvatHxMtyExbC4XlVb2eoNhvejC var7 : (List)m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc
         .getRegistry()) {
         if (var4.getName()
            .equalsIgnoreCase(
               var7.m$$ORtGYMqDcHg4LkeoCVy3f8B7yjtDv6yLBSBeipjQ1WKWjSMjzdOyXsZ6tQwN5a4aOPfln2ifNp5caviiVwiQBuC04Qqi82nuv(
                  (
                           (int)(
                                 86833L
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
                           59942L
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
               )
            )) {
            this.mio$setRole(var7.m$$R8IzWpNb5quz4Jq0IEsSGanjR6tnZmJakNW5BCLuHjqyvxKQXxtCnxaTtWtwpscYwr5AVJBSiASsOOctW16NIqQORd20KajEf());
            break;
         }
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(CallbackInfo var1) {
      this.m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D
         .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
            dCZTfMRVfeYPXsQeXSgP82nfd4ik2eYhWMntsOvAPNzaKYWGiQ9Sqmfu4Y8s7YKzCxysFYeRLCLO0gQ6XwtJw62fTTTmt4ofQ.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               this
            ),
            100L
         );
      if (this.method_5829().method_17940() < 1.0) {
         this.m$$x4y1blatyyRVyXKM0YH6DiW6dcPNAbce9T1RZS3afbLJqHdKjpD3P5JoNnbi1OEW1hLRvtHViNpJIdzyY2me08v7lhkJ7JZG3 = System.currentTimeMillis();
      }

      this.m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5 = !this.method_37908()
         .method_18026(this.method_5829().method_1009(1.0E-4, 0.0, 1.0E-4));
      if (!this.method_6115()
         || this.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(this.method_6030(), this) > 1.0F) {
         this.m$$jB8bUegGwiX8os37EncQWhICHXYVjygCQp93SeCB3P1zux2vbMaCUPdV5NoOzuZ5zP13WH7VvDLBAfcOGhBaBi7uFbmswRJqq = System.currentTimeMillis();
      }
   }

   @Inject(method = "clipAtLedge", at = @At("HEAD"), cancellable = true)
   private void m$$O9moVzDFftN5fRrs8mFeaispr2yW59EvwjyNQ4XMz90mYxUR017bEu7UaiqSOBcQMeVzS2x7KPBEzxFG12JkV7LnelYHuu0Bu(CallbackInfoReturnable var1) {
      if (RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
            .field_1724
         != null) {
         4mV71x6TnDXp6oZYX54aoSNictrBDI242SullAd3twzyQU7YpzqCpbyYiEIZ6ULJjlaj8sd1F2jHeQqsBmV9gsu7MgM3UtgyL var2 = new 4mV71x6TnDXp6oZYX54aoSNictrBDI242SullAd3twzyQU7YpzqCpbyYiEIZ6ULJjlaj8sd1F2jHeQqsBmV9gsu7MgM3UtgyL();
         RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg
            .m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(var2);
         if (var2.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
            var1.setReturnValue(true);
         }
      }
   }

   @ModifyExpressionValue(
      method = "adjustMovementForSneaking",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getStepHeight()F")
   )
   private float m$$fR6eEarIPxvybR1zV4KkcbhQRgMmTBM3M3Em5rMRZPJBe6vWUTmeR70l4mHSeN304bm1lz8s4uMydpwWnakD21Fe6wibSyEN1(float var1) {
      if (m$$MlbGEGR6g7TmrzKeTdfsOkGvcgdBvpOgFqK4FiuZ8PQ42k9oXKZ8u7jaim3dfDBbyQYpBixFIDsr0OQ5PXF8HTS0C184M82NU.isToggled()
         && (Boolean)m$$MlbGEGR6g7TmrzKeTdfsOkGvcgdBvpOgFqK4FiuZ8PQ42k9oXKZ8u7jaim3dfDBbyQYpBixFIDsr0OQ5PXF8HTS0C184M82NU.m$$NqqLPtmem6dEXIumT0UA1w8i3R8tGszrdSks7yPQY895jZCAHJ1DmK6VjGFo8S2OblQ3OjUv6S2IgZjHB2Kpzg4IeE4SDWJ0R
            .getValue()) {
         Item var2 = RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
            .field_1724
            .method_5998(Hand.field_5808)
            .method_7909();
         if (!(var2 instanceof BlockItem)) {
            return var1;
         } else {
            VoxelShape var3 = ((BlockItem)var2)
               .method_7711()
               .method_9564()
               .method_26220(
                  RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
                     .field_1687,
                  BlockPos.field_10980
               );
            return var3 != null && !var3.method_1110() ? (float)var3.method_1107().method_17940() : var1;
         }
      } else {
         return var1;
      }
   }

   @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
   public void m$$C7jwyCZGOGmxYHR6CinqHYKGpwwojfCUt8uyzjRA2awICUF3ogkSBtJt9OZZ5TwdqY7XMH0WNbqisrPkOMONx1NLAAWZsoOL0(Entity var1, CallbackInfo var2) {
      c9jMbh1IiMTQCK9gtzGzmtRJWOHNyvtwv63vKB8VWyFFRbuOOxz3IzKGfz0bWCYpEFddpIzL6jSeJHHuWBLKPZQyHokMEeEqE var3 = new c9jMbh1IiMTQCK9gtzGzmtRJWOHNyvtwv63vKB8VWyFFRbuOOxz3IzKGfz0bWCYpEFddpIzL6jSeJHHuWBLKPZQyHokMEeEqE(
         m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$sQwB8Gn4SsL46dO2Upi4yBLYPCnKWOlOaSGrxKbwA1RWaIibNyrn6OSioUC20gJrJQ0HrgfZY1nKYe7wPwvGZ4a6oZ3eJBH69,
         var1
      );
      RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg
         .m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(var3);
      if (var3.m$$NF6xtTI3OjDvBK2xdxb442FDgGTKuynfg4hYmhZivsRxXqIyqHo9S3Uggu68LNdJlD43EZq4WbHdJMPudCSa6eG0FcrLzTMhT()) {
         var2.cancel();
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void m$$OEp0YT29NNw42heIP0zmUASyxkpkgoNDAf3XefGfcuFiBO7f9sZHIryBvav7JKblNZDhvgVG6hujSvCycPiIiJ2hCkzUT8lyU(Entity var1, CallbackInfo var2) {
      c9jMbh1IiMTQCK9gtzGzmtRJWOHNyvtwv63vKB8VWyFFRbuOOxz3IzKGfz0bWCYpEFddpIzL6jSeJHHuWBLKPZQyHokMEeEqE var3 = new c9jMbh1IiMTQCK9gtzGzmtRJWOHNyvtwv63vKB8VWyFFRbuOOxz3IzKGfz0bWCYpEFddpIzL6jSeJHHuWBLKPZQyHokMEeEqE(
         m$$6xCN0fzI2F5uncZxRHx3AkJiczPA61c79E8CN3C78kbNpljeOKL9vrr5STtoLrch3djkFDiC3eHrEUDkM8nxTn3SJF3PXmbZu.m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY,
         var1
      );
      RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg
         .m$$ZuBRedSvg2vZNbjw0oWUYtMytZUDOXa47kuBcrtin8su9PIZ64xtjVRVnJRUB6pj9PyQjcOtMo33KRWCgx74W96A1HnDNJ2gM(var3);
   }

   @WrapWithCondition(
      method = "attack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V")
   )
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(PlayerEntity var1, Vec3d var2) {
      return !m$$epWzXO47ZorzfEbHReaKXtM1xLGKiCOl9i5QjCpLktXOoYtUWsvuJLYtKMd7vwDQnllsCfn9cPFy84CxAJ82NBiZ409okMIDR.isToggled()
         || !(Boolean)m$$epWzXO47ZorzfEbHReaKXtM1xLGKiCOl9i5QjCpLktXOoYtUWsvuJLYtKMd7vwDQnllsCfn9cPFy84CxAJ82NBiZ409okMIDR.m$$JDkF3RF9XRV85bSb9XvzkDLOLCmPJ1yyMPGQ6d3ASAs8r1g9TGM23GpfMDhzwBO9kYejCWIs6uBRJ8kLIO7Nr1ub5bqG9jLBN
            .getValue();
   }

   @WrapWithCondition(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;takeKnockback(DDD)V"))
   private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      LivingEntity var1, double var2, double var4, double var6
   ) {
      return !(this instanceof zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8)
         || var1
            != RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
               .field_1724;
   }

   @Inject(method = "getEntityInteractionRange", at = @At("HEAD"), cancellable = true)
   private void m$$RG8NT6WebPFijbrMTAkZxU3uH0z96Dd9wMoDjQwA4DCEI9DPAQhMhEC70vFXhwJo363xsDKe4KkDWqFNLFmbjzp1GEHRJKgEV(CallbackInfoReturnable var1) {
      if (m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW.isToggled()) {
         var1.setReturnValue(
            ((Float)m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW.m$$AWSXdzEcwmycYJOgN1dcDFhFCu9RVljNZAdPI8FFn2m4VSZedtxzuxtRHeeLV8NgQ2LBNdJg9GXa9N2Ucixg2ZFeeGqd1sF5m
                  .getValue())
               .doubleValue()
         );
      }
   }

   @Inject(method = "getBlockInteractionRange", at = @At("HEAD"), cancellable = true)
   private void m$$qtpdMhw2QlSmCHxorxwgF6r42fzxc39tGpqEUu6AYtSnEhUSsUW8rmA5qHGTxhzR0G72uLnBdFuHnO6kryAFghi7OxJn6VmFo(CallbackInfoReturnable var1) {
      if (m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW.isToggled()) {
         var1.setReturnValue(
            ((Float)m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW.m$$AWSXdzEcwmycYJOgN1dcDFhFCu9RVljNZAdPI8FFn2m4VSZedtxzuxtRHeeLV8NgQ2LBNdJg9GXa9N2Ucixg2ZFeeGqd1sF5m
                  .getValue())
               .doubleValue()
         );
      }
   }

   @Inject(method = "shouldCancelInteraction", at = @At("HEAD"), cancellable = true)
   private void m$$7NXHiOT0tpluK4CV61R3yWSRpe7Mz97hWAiEWrWumtyWEnc0OJADHbp54seyJ331Kr9CejjUQVOAOXunGoi68nYtBf2o1ABCN(CallbackInfoReturnable var1) {
      if (UKyfoCPadqRSMOhOjp5UyeDaZkSPWbc7C4pxfUgnJRcqEjG5PdOdWcfHMu1DersCrtZK9WSKjwpwXCiHRLbhTe06WrBEG4csd.m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs
         )
       {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "resetLastAttackedTicks", at = @At("HEAD"))
   private void m$$7NXHiOT0tpluK4CV61R3yWSRpe7Mz97hWAiEWrWumtyWEnc0OJADHbp54seyJ331Kr9CejjUQVOAOXunGoi68nYtBf2o1ABCN(CallbackInfo var1) {
      this.mio$resetLastAttackedServer();
   }

   @Inject(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/PlayerEntity;lastAttackedTicks:I", ordinal = 0))
   private void m$$FRUoLijfpaF0AscB8mUhrhNdNEblEiPOZuoJxqug1epMQkvhce1Jg2Cq3ct30g7xTvsaqo4EG8Syw6bOlNV2NSj6wmJMo13uj(CallbackInfo var1) {
      if (!xQ8jgx5howJKGmMwgMbM6XY1HDJnKjLumWj5cbrlxmQsb1iu27roC6c5V6l60cyfcejJAI13OkEqUwU9B2XRuHuFcczhTmBIi.m$$xQ8jgx5howJKGmMwgMbM6XY1HDJnKjLumWj5cbrlxmQsb1iu27roC6c5V6l60cyfcejJAI13OkEqUwU9B2XRuHuFcczhTmBIi(
         (
                  1011478685 >>> 16 & 65535
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 65535
               )
               << 16
            | (1011478685 & 65535)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 65535
                  )
               & 65535
      )) {
         this.m$$gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf++;
      }
   }

   @ModifyReturnValue(method = "getMovementSpeed", at = @At("RETURN"))
   private float m$$KgsA96MC4T4eH6W0XsD6gEUJxCz5GU4uazh6mqzZZEg5IcvKpdzsTNWdlxDRqzB2X3Og2j3TkDMOzEdzjRLwJz0tDZCIQJ5av(float var1) {
      if (!this.method_37908().field_9236) {
         return var1;
      } else if (m$$dqgASIaDtYYe3zYFD5wVnvar7p3RBBCX62DOFFw1NoiiZYC60ich0h1LKqIfRGasndJsEg7XDQNm5wptYmzZ4PJ3EIRktYkCT.isToggled()
         && (Boolean)m$$dqgASIaDtYYe3zYFD5wVnvar7p3RBBCX62DOFFw1NoiiZYC60ich0h1LKqIfRGasndJsEg7XDQNm5wptYmzZ4PJ3EIRktYkCT.m$$NwROn4GHOv1VpSZzZRE8Rk4rW62yMeJqFjN2YzjlBtpvdMJXC6iku35Op6em8817rmEbth2ypLnGvf7PnyDUQdpFQwMJ7riB4
            .getValue()) {
         float var2 = this.method_31549().method_7253();
         if (var1 >= var2) {
            return var1;
         } else {
            return this.method_5624() ? var2 * 1.3000001F : var2;
         }
      } else {
         return var1;
      }
   }

   public long mio$getLastEatingTime() {
      return this.m$$jB8bUegGwiX8os37EncQWhICHXYVjygCQp93SeCB3P1zux2vbMaCUPdV5NoOzuZ5zP13WH7VvDLBAfcOGhBaBi7uFbmswRJqq;
   }

   public kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4 mio$getRole() {
      return this.m$$TYnu2yLwyhqk8o4kacD7x6TtYPSUAWe2dlj1UhzrwyfntZU0bCkisgTIh0gp36MgNYkd55wdPTQIh5ZxGbxN9sCE5iHhjwFa4;
   }

   public void mio$setRole(kG9s1wrlaVdbU2cFgA5ffDQT6sxm2uIwgu0Bi5RWIiSohCmlXqfmSxJjmT4liXmKXOKfuMsYhMrfIbdkdZvKtqoGAujKulNc4 var1) {
      this.m$$TYnu2yLwyhqk8o4kacD7x6TtYPSUAWe2dlj1UhzrwyfntZU0bCkisgTIh0gp36MgNYkd55wdPTQIh5ZxGbxN9sCE5iHhjwFa4 = var1;
   }

   public float mio$getHealthFactor() {
      return this.m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D
         .m$$Cazp19oS8kw4yCtiEMq82HY6TA1uKvtsknEfeXiuL7qDlSttpvSvJa6f6Xy64eoYPoEfF4IbQgHNiJCLLTGS5FZI66syvRA7y(
            (
                     ~(
                              (
                                    -1521182044 >>> 16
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
                     -1521182044 & 65535
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 65535
                  )
                  & 65535
         );
   }

   public boolean mio$isNextToWall() {
      return this.m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5;
   }

   public boolean mio$wasCrawling() {
      return System.currentTimeMillis() - this.m$$x4y1blatyyRVyXKM0YH6DiW6dcPNAbce9T1RZS3afbLJqHdKjpD3P5JoNnbi1OEW1hLRvtHViNpJIdzyY2me08v7lhkJ7JZG3 <= 150L;
   }

   public int mio$getLastAttackedTicksServer() {
      return this.m$$gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf;
   }

   public void mio$resetLastAttackedServer() {
      this.m$$gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf = 0;
   }
}
