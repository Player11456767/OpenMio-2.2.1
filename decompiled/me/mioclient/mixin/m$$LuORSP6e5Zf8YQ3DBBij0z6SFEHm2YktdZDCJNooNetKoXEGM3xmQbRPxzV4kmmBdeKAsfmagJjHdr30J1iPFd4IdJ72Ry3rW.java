package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityVelocityUpdateS2CPacket.class)
public interface m$$LuORSP6e5Zf8YQ3DBBij0z6SFEHm2YktdZDCJNooNetKoXEGM3xmQbRPxzV4kmmBdeKAsfmagJjHdr30J1iPFd4IdJ72Ry3rW {
   @Mutable
   @Accessor("velocityX")
   void setX(int var1);

   @Mutable
   @Accessor("velocityY")
   void setY(int var1);

   @Mutable
   @Accessor("velocityZ")
   void setZ(int var1);
}
