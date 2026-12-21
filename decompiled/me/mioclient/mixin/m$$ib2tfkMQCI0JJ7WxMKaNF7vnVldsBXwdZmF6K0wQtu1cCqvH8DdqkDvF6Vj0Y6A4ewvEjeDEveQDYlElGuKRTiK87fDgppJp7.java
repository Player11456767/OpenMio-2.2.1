package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerInteractEntityC2SPacket.class)
public interface m$$ib2tfkMQCI0JJ7WxMKaNF7vnVldsBXwdZmF6K0wQtu1cCqvH8DdqkDvF6Vj0Y6A4ewvEjeDEveQDYlElGuKRTiK87fDgppJp7 {
   @Accessor("entityId")
   int getEntityId();
}
