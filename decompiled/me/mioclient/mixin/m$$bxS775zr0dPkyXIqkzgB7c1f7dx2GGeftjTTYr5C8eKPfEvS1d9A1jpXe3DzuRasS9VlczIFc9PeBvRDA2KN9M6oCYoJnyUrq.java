package me.mioclient.mixin;

import me.mioclient.m..VQeBiYQFF92st4KpYnl7JJZWvgzGjBP4Dd9SFTh4QWYtzxAIcX5Qp3MUZowrwkKm0ljNF9ZAlkex9P3KyEVeoeW2idm8qJEa8;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightningEntity.class)
public final class m$$bxS775zr0dPkyXIqkzgB7c1f7dx2GGeftjTTYr5C8eKPfEvS1d9A1jpXe3DzuRasS9VlczIFc9PeBvRDA2KN9M6oCYoJnyUrq
   implements VQeBiYQFF92st4KpYnl7JJZWvgzGjBP4Dd9SFTh4QWYtzxAIcX5Qp3MUZowrwkKm0ljNF9ZAlkex9P3KyEVeoeW2idm8qJEa8 {
   @Unique
   private boolean m$$TsJy3WWLeAePOfRZfhS4Y8r1160D025QybouBn2RPqhL4TxXTX91AL3EqEz94nEUquywEYBB0MQUQOc4veVrsE7dV0bwIs145;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "<init>(Lnet/minecraft/entity/EntityType;Lnet/minecraft/world/World;)V", at = @At("RETURN"))
   private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.m$$TsJy3WWLeAePOfRZfhS4Y8r1160D025QybouBn2RPqhL4TxXTX91AL3EqEz94nEUquywEYBB0MQUQOc4veVrsE7dV0bwIs145 = false;
   }

   public boolean mio$isClient() {
      return this.m$$TsJy3WWLeAePOfRZfhS4Y8r1160D025QybouBn2RPqhL4TxXTX91AL3EqEz94nEUquywEYBB0MQUQOc4veVrsE7dV0bwIs145;
   }

   public void mio$setClient(boolean var1) {
      this.m$$TsJy3WWLeAePOfRZfhS4Y8r1160D025QybouBn2RPqhL4TxXTX91AL3EqEz94nEUquywEYBB0MQUQOc4veVrsE7dV0bwIs145 = var1;
   }
}
