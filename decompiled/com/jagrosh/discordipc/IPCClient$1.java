package com.jagrosh.discordipc;

class IPCClient$1 implements Runnable {
   public IPCClient$1(IPCClient var1, IPCClient var2) {
      this.this$0 = var1;
      this.val$localInstance = var2;
   }

   @Override
   public void run() {
      IPCClient.access$000(this.this$0, this.val$localInstance);
   }
}
