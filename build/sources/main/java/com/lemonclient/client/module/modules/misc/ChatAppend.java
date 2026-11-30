package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.StringSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketChatMessage;

@Module.Declaration(name = "ChatAppend", category = Category.Misc)
public class ChatAppend extends Module {
   StringSetting suffix = this.registerString("Suffix", " | Lemon");

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketChatMessage)) {
         return;
      }
      CPacketChatMessage packet = (CPacketChatMessage) event.getPacket();
      String message = packet.getMessage();
      if (message.startsWith("/") || this.suffix.getValue() == null) {
         return;
      }
      String result = message + this.suffix.getValue();
      if (result.length() <= 255) {
         packet.message = result;
      }
   });
}
