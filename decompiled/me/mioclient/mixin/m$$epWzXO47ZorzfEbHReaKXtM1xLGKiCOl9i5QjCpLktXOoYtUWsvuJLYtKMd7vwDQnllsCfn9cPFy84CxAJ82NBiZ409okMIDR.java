package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityStatusS2CPacket.class)
public interface m$$epWzXO47ZorzfEbHReaKXtM1xLGKiCOl9i5QjCpLktXOoYtUWsvuJLYtKMd7vwDQnllsCfn9cPFy84CxAJ82NBiZ409okMIDR {
   @Accessor("entityId")
   int getId();
}
