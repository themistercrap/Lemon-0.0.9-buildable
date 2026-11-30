package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.StringSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketChatMessage;

@Module.Declaration(name = "ChatColors", category = Category.Misc)
public class ChatColors extends Module {
   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketChatMessage)) {
         return;
      }
      CPacketChatMessage packet = (CPacketChatMessage) event.getPacket();
      packet.message = packet.getMessage().replace('&', '\u00a7');
   });
}
