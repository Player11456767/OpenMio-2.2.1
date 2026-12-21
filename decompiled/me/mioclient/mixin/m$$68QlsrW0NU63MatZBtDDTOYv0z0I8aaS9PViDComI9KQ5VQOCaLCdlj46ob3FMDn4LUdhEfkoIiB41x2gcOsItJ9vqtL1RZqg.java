package me.mioclient.mixin;

import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import net.minecraft.client.render.RenderPhase.Target;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MultiPhaseParameters.class)
public interface m$$68QlsrW0NU63MatZBtDDTOYv0z0I8aaS9PViDComI9KQ5VQOCaLCdlj46ob3FMDn4LUdhEfkoIiB41x2gcOsItJ9vqtL1RZqg {
   @Accessor("target")
   Target mio$getTarget();
}
