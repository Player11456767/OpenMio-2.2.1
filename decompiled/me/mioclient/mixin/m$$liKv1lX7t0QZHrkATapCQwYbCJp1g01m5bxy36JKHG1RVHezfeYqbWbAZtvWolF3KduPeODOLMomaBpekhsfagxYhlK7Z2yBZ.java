package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CommandExecutionC2SPacket.class)
public interface m$$liKv1lX7t0QZHrkATapCQwYbCJp1g01m5bxy36JKHG1RVHezfeYqbWbAZtvWolF3KduPeODOLMomaBpekhsfagxYhlK7Z2yBZ {
   @Mutable
   @Accessor("command")
   void setCommand(String var1);
}
