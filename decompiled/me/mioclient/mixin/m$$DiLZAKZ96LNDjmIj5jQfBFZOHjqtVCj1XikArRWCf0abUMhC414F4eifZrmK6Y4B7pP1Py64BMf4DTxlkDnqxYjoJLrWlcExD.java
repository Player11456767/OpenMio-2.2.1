package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(VehicleMoveC2SPacket.class)
public interface m$$DiLZAKZ96LNDjmIj5jQfBFZOHjqtVCj1XikArRWCf0abUMhC414F4eifZrmK6Y4B7pP1Py64BMf4DTxlkDnqxYjoJLrWlcExD {
   @Accessor("position")
   @Mutable
   void mio$setPos(Vec3d var1);
}
