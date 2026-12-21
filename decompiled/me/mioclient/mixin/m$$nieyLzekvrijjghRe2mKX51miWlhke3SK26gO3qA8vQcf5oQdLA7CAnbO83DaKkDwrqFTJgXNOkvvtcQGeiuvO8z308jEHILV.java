package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChatMessageC2SPacket.class)
public interface m$$nieyLzekvrijjghRe2mKX51miWlhke3SK26gO3qA8vQcf5oQdLA7CAnbO83DaKkDwrqFTJgXNOkvvtcQGeiuvO8z308jEHILV {
   @Mutable
   @Accessor("chatMessage")
   void setChatMessage(String var1);
}
