package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.client.command.CommandManager;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketChatMessage;

@Module.Declaration(name = "GreenText", category = Category.Misc)
public class GreenText extends Module {
   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketChatMessage)) {
         return;
      }

      CPacketChatMessage packet = (CPacketChatMessage) event.getPacket();
      String message = packet.getMessage();
      String prefix = CommandManager.getCommandPrefix();

      if (message.startsWith(">") || message.startsWith("/") || (!prefix.isEmpty() && message.startsWith(prefix))) {
         return;
      }

      if (message.length() + 1 > 255) {
         return;
      }

      packet.message = ">" + message;
   });
}
