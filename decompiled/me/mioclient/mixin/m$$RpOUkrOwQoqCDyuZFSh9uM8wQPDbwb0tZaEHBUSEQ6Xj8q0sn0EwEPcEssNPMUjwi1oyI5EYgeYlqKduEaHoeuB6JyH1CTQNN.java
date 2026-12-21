package me.mioclient.mixin;

import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.village.Merchant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MerchantScreenHandler.class)
public interface m$$RpOUkrOwQoqCDyuZFSh9uM8wQPDbwb0tZaEHBUSEQ6Xj8q0sn0EwEPcEssNPMUjwi1oyI5EYgeYlqKduEaHoeuB6JyH1CTQNN {
   @Accessor("merchant")
   Merchant mio$getMerchant();
}
