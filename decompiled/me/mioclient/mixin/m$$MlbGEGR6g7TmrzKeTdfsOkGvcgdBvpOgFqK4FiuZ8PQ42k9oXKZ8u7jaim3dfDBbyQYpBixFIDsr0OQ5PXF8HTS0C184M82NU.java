package me.mioclient.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Entity.class)
public interface m$$MlbGEGR6g7TmrzKeTdfsOkGvcgdBvpOgFqK4FiuZ8PQ42k9oXKZ8u7jaim3dfDBbyQYpBixFIDsr0OQ5PXF8HTS0C184M82NU {
   @Invoker("getVelocityAffectingPos")
   BlockPos mio$getVelocityAffectingPos();
}
