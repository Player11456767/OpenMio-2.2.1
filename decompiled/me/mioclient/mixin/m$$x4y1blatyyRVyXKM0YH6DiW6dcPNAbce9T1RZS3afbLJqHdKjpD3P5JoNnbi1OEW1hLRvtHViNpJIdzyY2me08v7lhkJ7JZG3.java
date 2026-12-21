package me.mioclient.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(FireworkRocketEntity.class)
public interface m$$x4y1blatyyRVyXKM0YH6DiW6dcPNAbce9T1RZS3afbLJqHdKjpD3P5JoNnbi1OEW1hLRvtHViNpJIdzyY2me08v7lhkJ7JZG3 {
   @Accessor("life")
   void setLife(int var1);

   @Accessor("life")
   int getLife();

   @Accessor("lifeTime")
   int getLifeTime();

   @Accessor("shooter")
   LivingEntity mio$getShooter();
}
