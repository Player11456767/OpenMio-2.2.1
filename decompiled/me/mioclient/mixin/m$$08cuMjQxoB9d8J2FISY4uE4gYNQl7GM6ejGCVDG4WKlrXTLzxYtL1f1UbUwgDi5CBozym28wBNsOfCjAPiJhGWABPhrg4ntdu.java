package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Screen.class)
public interface m$$08cuMjQxoB9d8J2FISY4uE4gYNQl7GM6ejGCVDG4WKlrXTLzxYtL1f1UbUwgDi5CBozym28wBNsOfCjAPiJhGWABPhrg4ntdu {
   @Invoker("addDrawableChild")
   Element addDrawableChildHook(Element var1);

   @Accessor
   void setDrawables(List var1);

   @Accessor
   List getDrawables();
}
