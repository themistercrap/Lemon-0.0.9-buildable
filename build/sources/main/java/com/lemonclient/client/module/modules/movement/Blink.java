package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.event.Phase;
import com.lemonclient.api.event.events.OnUpdateWalkingPlayerEvent;
import java.util.ArrayList;
import java.util.List;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayer;

@Module.Declaration(name = "Blink", category = Category.Movement)
public class Blink extends Module {
   private final List<Packet> packets = new ArrayList<>();

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketPlayer)) {
         return;
      }
      event.cancel();
      this.packets.add(event.getPacket());
   });

   @EventHandler
   private final Listener<OnUpdateWalkingPlayerEvent> updateListener = new Listener<>(event -> {
      if (event.getPhase() == Phase.POST) {
         event.cancel();
      }
   });

   @Override
   protected void onDisable() {
      if (mc.player != null && mc.player.connection != null) {
         for (Packet packet : this.packets) {
            mc.player.connection.sendPacket(packet);
         }
      }
      this.packets.clear();
   }
}
