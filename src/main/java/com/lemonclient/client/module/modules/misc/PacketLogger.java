package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.chat.Notification;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "PacketLogger", category = Category.Misc)
public class PacketLogger extends Module {
   BooleanSetting incoming = this.registerBoolean("Incoming", false);
   BooleanSetting outgoing = this.registerBoolean("Outgoing", true);
   private long lastLog;

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (this.incoming.getValue()) {
         this.log("RECV " + event.getPacket().getClass().getSimpleName());
      }
   });

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (this.outgoing.getValue()) {
         this.log("SEND " + event.getPacket().getClass().getSimpleName());
      }
   });

   private void log(String message) {
      long now = System.currentTimeMillis();
      if (now - this.lastLog < 250L) {
         return;
      }
      this.lastLog = now;
      MessageBus.sendClientPrefixMessage(message, Notification.Type.INFO);
   }
}
