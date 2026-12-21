package me.mioclient.mixin;

import com.mojang.jtracy.MemoryPool;
import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(NativeImage.class)
public interface m$$82TNt4E1QByuGXv3IHLRKCDMJ3qCrST5yJsR4kTStENmf32qULGrkMiNkMDkOqNMKXHz5UR7itvhM7aIuOrgoqDZGnoRCdJBi {
   @Accessor("sizeBytes")
   long mio$getSize();

   @Accessor("pointer")
   long mio$getPointer();

   @Accessor("MEMORY_POOL")
   static MemoryPool mio$getPool() {
      return null;
   }
}
