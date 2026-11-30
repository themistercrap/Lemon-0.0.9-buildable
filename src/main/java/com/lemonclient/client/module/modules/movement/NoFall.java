package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketPlayer;

@Module.Declaration(name = "NoFall", category = Category.Movement)
public class NoFall extends Module {
   IntegerSetting minFallDistance = this.registerInteger("Min Fall Distance", 2, 1, 10);

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (mc.player == null || !(event.getPacket() instanceof CPacketPlayer)) {
         return;
      }

      CPacketPlayer packet = (CPacketPlayer) event.getPacket();
      if (packet.moving && mc.player.fallDistance > this.minFallDistance.getValue()) {
         packet.onGround = true;
         mc.player.fallDistance = 0.0F;
      }
   });
}
