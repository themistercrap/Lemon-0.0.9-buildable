package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "NoGlitchBlocks", category = Category.Movement)
public class NoGlitchBlocks extends Module {
   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (event.getPacket().getClass().getSimpleName().equals("SPacketBlockChange")) {
         event.cancel();
      }
   });
}
