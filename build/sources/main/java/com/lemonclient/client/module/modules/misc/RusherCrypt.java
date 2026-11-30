package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.StringSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketChatMessage;

@Module.Declaration(name = "RusherCrypt", category = Category.Misc)
public class RusherCrypt extends Module {
   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketChatMessage)) {
         return;
      }
      CPacketChatMessage packet = (CPacketChatMessage) event.getPacket();
      String message = packet.getMessage();
      if (message.startsWith("/")) {
         return;
      }
      StringBuilder encrypted = new StringBuilder();
      for (char c : message.toCharArray()) {
         if (c >= 'a' && c <= 'z') {
            encrypted.append((char) ('a' + (c - 'a' + 13) % 26));
         } else if (c >= 'A' && c <= 'Z') {
            encrypted.append((char) ('A' + (c - 'A' + 13) % 26));
         } else {
            encrypted.append(c);
         }
      }
      packet.message = encrypted.toString();
   });
}
