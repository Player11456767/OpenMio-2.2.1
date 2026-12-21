package me.mioclient.mixin;

import net.minecraft.entity.player.PlayerPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerPosition.class)
public interface m$$c6TSnEypOYudIfT2T5LmvcqH9hkyjmlk8CbiN3Q652kUFpeJcikwD0W2ea7BBDd0TUlj1puGrK2JdTjjM3LfBzwJbeAUDkrz4 {
   @Mutable
   @Accessor("pitch")
   void mio$setPitch(float var1);

   @Mutable
   @Accessor("yaw")
   void mio$setYaw(float var1);
}
