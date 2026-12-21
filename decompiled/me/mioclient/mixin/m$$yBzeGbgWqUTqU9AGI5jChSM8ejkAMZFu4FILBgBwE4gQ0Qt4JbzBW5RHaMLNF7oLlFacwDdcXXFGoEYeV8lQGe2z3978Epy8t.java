package me.mioclient.mixin;

import net.minecraft.client.render.RenderLayer.MultiPhase;
import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MultiPhase.class)
public interface m$$yBzeGbgWqUTqU9AGI5jChSM8ejkAMZFu4FILBgBwE4gQ0Qt4JbzBW5RHaMLNF7oLlFacwDdcXXFGoEYeV8lQGe2z3978Epy8t {
   @Accessor("phases")
   MultiPhaseParameters mio$getParams();
}
