package me.mioclient.mixin;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyBinding.class)
public interface m$$eBa87i2SOiKLAoeT3VEMXrClW6Fx4WytLGlhf2SKSZfzhb4YmigAkXEyCuECJ62Fic92B6IkSgtv0dOZ7JwQZnaLQbghEwB4Q {
   @Accessor("boundKey")
   Key getKey();
}
