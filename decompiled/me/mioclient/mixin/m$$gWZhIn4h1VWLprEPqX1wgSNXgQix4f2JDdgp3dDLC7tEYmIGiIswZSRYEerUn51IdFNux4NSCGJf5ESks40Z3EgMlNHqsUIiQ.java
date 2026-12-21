package me.mioclient.mixin;

import net.minecraft.client.sound.AbstractSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractSoundInstance.class)
public interface m$$gWZhIn4h1VWLprEPqX1wgSNXgQix4f2JDdgp3dDLC7tEYmIGiIswZSRYEerUn51IdFNux4NSCGJf5ESks40Z3EgMlNHqsUIiQ {
   @Accessor("volume")
   void setVolume(float var1);
}
