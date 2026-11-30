package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.StringSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketChatMessage;

@Module.Declaration(name = "FancyChat", category = Category.Misc)
public class FancyChat extends Module {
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
      String[] colors = {"\u00a7c", "\u00a7a", "\u00a7b", "\u00a7e", "\u00a7d"};
      packet.message = colors[(int) (System.currentTimeMillis() / 500L % colors.length)] + message;
   });
}
