package me.mioclient.mixin;

import java.util.function.Supplier;
import me.mioclient.m..Q75n5RmileGubHNqHGkJbYJ4Ow77tcQUkQSnSDzxJKuW6aW10e6T4w5Fd51GppdbFva1PrakU08a1M2eeKksAAVw5xT7meZ1z;
import net.minecraft.text.TextColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextColor.class)
public class m$$mbBe7E2tRsEF4EMRhGORhln7Abx79NMX2pKb8KQRmyAGhNRvQSE8ypZ3OAnVRmzKcQjKu5GdrFTT9jejPAqykpSRwtxVq4Ymb
   implements Q75n5RmileGubHNqHGkJbYJ4Ow77tcQUkQSnSDzxJKuW6aW10e6T4w5Fd51GppdbFva1PrakU08a1M2eeKksAAVw5xT7meZ1z {
   @Unique
   private Supplier m$$RGyqAdpJ8IwajjJfiQV6DEToYYzr9jqypkIfgGDeTc8yClWDgIWbFJXMcKfj0kkRRVxRUJxE0PsLz4mI2eQGZPHpVwdbmZpmr = null;
   private static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   @Inject(method = "getRgb", at = @At("HEAD"), cancellable = true)
   private void m$$hKuz3sHyuVZTnb8n7ABrLHrsTSpr9CGUTJkn3dUOLdFBQSBiesoMkHtEjYtPndsXLjP4Ct7pWevav93v7X3SJcWl0SnnB9RGH(CallbackInfoReturnable var1) {
      if (this.m$$RGyqAdpJ8IwajjJfiQV6DEToYYzr9jqypkIfgGDeTc8yClWDgIWbFJXMcKfj0kkRRVxRUJxE0PsLz4mI2eQGZPHpVwdbmZpmr != null) {
         var1.setReturnValue((Integer)this.m$$RGyqAdpJ8IwajjJfiQV6DEToYYzr9jqypkIfgGDeTc8yClWDgIWbFJXMcKfj0kkRRVxRUJxE0PsLz4mI2eQGZPHpVwdbmZpmr.get());
      }
   }

   public Supplier getSupplier() {
      return this.m$$RGyqAdpJ8IwajjJfiQV6DEToYYzr9jqypkIfgGDeTc8yClWDgIWbFJXMcKfj0kkRRVxRUJxE0PsLz4mI2eQGZPHpVwdbmZpmr;
   }

   public void setSupplier(Supplier var1) {
      this.m$$RGyqAdpJ8IwajjJfiQV6DEToYYzr9jqypkIfgGDeTc8yClWDgIWbFJXMcKfj0kkRRVxRUJxE0PsLz4mI2eQGZPHpVwdbmZpmr = var1;
   }
}
