package me.mioclient.mixin;

import com.mojang.authlib.GameProfile;
import me.mioclient.m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..GiZfUtIzdPDN6Di8UtAQL2kJb46W00Xe6BeaWCsnwMnIG0pmipHfQi309garOgdEDKOWYO3rZLoUlDDwveQPLfLRxPXEWmrxm;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(OtherClientPlayerEntity.class)
public abstract class m$$mmn1FNAQv4heTEYj1Y6AX9V3HP7ijQKdxOFrpkb4dGwyUL48mbB6mJYM58GDumm2qtn6Ba6AXChcIjMHC8gQvX2vo9ROYG4ue
   extends PlayerEntity
   implements GiZfUtIzdPDN6Di8UtAQL2kJb46W00Xe6BeaWCsnwMnIG0pmipHfQi309garOgdEDKOWYO3rZLoUlDDwveQPLfLRxPXEWmrxm,
   m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   public m$$mmn1FNAQv4heTEYj1Y6AX9V3HP7ijQKdxOFrpkb4dGwyUL48mbB6mJYM58GDumm2qtn6Ba6AXChcIjMHC8gQvX2vo9ROYG4ue(
      World var1, BlockPos var2, float var3, GameProfile var4
   ) {
      super(var1, var2, var3, var4);
   }

   public boolean damageSuper(DamageSource var1, float var2) {
      return super.method_64397((ServerWorld)this.method_37908(), var1, var2);
   }
}
