package me.mioclient.mixin;

import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OutlineVertexConsumerProvider.class)
public interface m$$1T5vDEQ2nZ1TEkSvAPOwKdH1KHUP8xCXe0WGMWgJvGsn3zOgGjVJziJP1dBVxHKy5R72rbpMzUipK15g8Eih3yRGZp192SQl9 {
   @Accessor("plainDrawer")
   Immediate getParent();
}
