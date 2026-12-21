package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.gl.PostEffectProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PostEffectProcessor.class)
public interface m$$RvUgnN57x76VSpPhrGhFTSMVfDFluAfff9YBQepyQe3ooqLcvGTVSUyLTtwpiTjPtgriYLRgaS48dSYI8vKk7Z9nQcqt7sQ0M {
   @Accessor
   List getPasses();
}
