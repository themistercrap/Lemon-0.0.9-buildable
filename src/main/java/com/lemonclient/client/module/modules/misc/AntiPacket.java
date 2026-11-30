package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.ModeSetting;
import java.util.Arrays;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "AntiPacket", category = Category.Misc)
public class AntiPacket extends Module {
   ModeSetting packet = this.registerMode(
      "Packet",
      Arrays.asList("CPacketPlayer", "CPacketChatMessage", "CPacketAnimation", "SPacketBlockChange", "SPacketEntityVelocity"),
      "CPacketPlayer"
   );

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (event.getPacket().getClass().getSimpleName().equals(this.packet.getValue())) {
         event.cancel();
      }
   });

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (event.getPacket().getClass().getSimpleName().equals(this.packet.getValue())) {
         event.cancel();
      }
   });
}
