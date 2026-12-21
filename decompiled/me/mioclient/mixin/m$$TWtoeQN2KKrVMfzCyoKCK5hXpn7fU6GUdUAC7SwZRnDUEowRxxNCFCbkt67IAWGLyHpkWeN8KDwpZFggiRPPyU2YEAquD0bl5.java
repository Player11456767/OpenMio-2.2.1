package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(HandledScreen.class)
public interface m$$TWtoeQN2KKrVMfzCyoKCK5hXpn7fU6GUdUAC7SwZRnDUEowRxxNCFCbkt67IAWGLyHpkWeN8KDwpZFggiRPPyU2YEAquD0bl5 {
   @Accessor("y")
   int getY();

   @Accessor("x")
   int getX();

   @Accessor("focusedSlot")
   Slot mio$getFocusedSlot();

   @Accessor("backgroundHeight")
   int getBgHeight();

   @Accessor("backgroundWidth")
   int getBgWidth();
}
