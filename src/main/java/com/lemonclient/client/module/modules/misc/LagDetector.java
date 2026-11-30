package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.chat.Notification;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.server.SPacketKeepAlive;

@Module.Declaration(name = "LagDetector", category = Category.Misc)
public class LagDetector extends Module {
   IntegerSetting threshold = this.registerInteger("Threshold", 1000, 100, 10000);
   private long lastKeepAlive;

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof SPacketKeepAlive)) {
         return;
      }
      long now = System.currentTimeMillis();
      if (this.lastKeepAlive > 0L && now - this.lastKeepAlive > this.threshold.getValue()) {
         MessageBus.sendClientPrefixMessage("Lag detected: " + (now - this.lastKeepAlive) + "ms", Notification.Type.WARNING);
      }
      this.lastKeepAlive = now;
   });
}
