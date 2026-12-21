package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MerchantScreen.class)
public interface m$$LqZXWVZeOMTF9ZjDE7T5J9mTn8CoKJ1zKenr576hKBMt1YRtqBFRB7mb7XWO1K4J52OhQy6IGjYxWlPczaFZhpwKRGIfvrehY {
   @Accessor("selectedIndex")
   void mio$setSelected(int var1);

   @Invoker("syncRecipeIndex")
   void mio$syncRecipe();
}
