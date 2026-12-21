package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.ChunkSectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChunkDeltaUpdateS2CPacket.class)
public interface m$$P49vLWkAEayAKx7gjdklEZKDj6QRGoF0oxYGuHl3MdSdMI14q5XfLk8HYoZ6Fr3gI7z22sAWu8ZbsrgYxywTZB093IeSYHYJw {
   @Accessor("sectionPos")
   ChunkSectionPos getSection();
}
