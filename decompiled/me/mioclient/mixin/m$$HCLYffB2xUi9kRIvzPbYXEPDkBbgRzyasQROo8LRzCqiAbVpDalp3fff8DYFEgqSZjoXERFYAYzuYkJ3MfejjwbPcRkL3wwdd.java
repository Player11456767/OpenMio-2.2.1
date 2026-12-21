package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(DrawContext.class)
public interface m$$HCLYffB2xUi9kRIvzPbYXEPDkBbgRzyasQROo8LRzCqiAbVpDalp3fff8DYFEgqSZjoXERFYAYzuYkJ3MfejjwbPcRkL3wwdd {
   @Invoker("drawTooltip")
   void drawTooltipsHook(TextRenderer var1, List var2, int var3, int var4, TooltipPositioner var5, Identifier var6);
}
