package me.mioclient;

import net.minecraft.util.math.BlockPos;

public interface m$$hDMsM3tDFnD4jD14XsgHo5oPy6uUllEoQeWknfaChhCiKma3TJQlpjRShkHrE44MJDmjpsTbFUQf5NX3NcSeqPWQDRMiIzUXA {
   float getBreakingProgress();

   BlockPos getCurrentBreakingBlock();

   void setCurrentBreakingBlock(BlockPos var1);

   void setBreakingProgress(float var1);

   void setBreakingBlock(boolean var1);

   boolean isBreakingBlock();
}
