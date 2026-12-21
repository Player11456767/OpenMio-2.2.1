package me.mioclient.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface m$$picqd9GpMczLq1X5snvuRPJGAXTe4hyoHzw5FhwPiIDmJmJDVWI6Qc1WV4A7xQZLxoTnBAzuuPeKubRJgFUDVGD64VewbZS0D {
   @Invoker("syncSelectedSlot")
   void sync();
}
