package me.mioclient.mixin;

import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientWorld.class)
public interface m$$g9iom1a5HxHr7ggP82zPej9ccxFBC5tHDRCJ4J2vHzchDHZz5H1ChLuJNqubkT3Xm7KpcwOUHNOoUdGempREUUQAASW2kKB3T {
   @Accessor("pendingUpdateManager")
   PendingUpdateManager getPendingUpdateManager();
}
