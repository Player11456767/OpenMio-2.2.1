package me.mioclient.mixin;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WorldRenderer.class)
public interface m$$AM14aV9OSQ5tTp8nApmbJsBzx4LSPjyH3BbSJIy3rhFvWUWgXT94fQlJUBFzRxVGo1g98zUIKF0FPlHKAU511UKGXtu1BlkXm {
   @Accessor
   void setEntityOutlineFramebuffer(Framebuffer var1);

   @Accessor("frustum")
   Frustum getFrustum();
}
