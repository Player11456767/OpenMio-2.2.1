package me.mioclient.mixin;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Pool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameRenderer.class)
public interface m$$TYnu2yLwyhqk8o4kacD7x6TtYPSUAWe2dlj1UhzrwyfntZU0bCkisgTIh0gp36MgNYkd55wdPTQIh5ZxGbxN9sCE5iHhjwFa4 {
   @Accessor
   Pool getPool();
}
