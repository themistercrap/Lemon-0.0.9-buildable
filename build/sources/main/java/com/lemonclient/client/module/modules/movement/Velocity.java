package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.server.SPacketEntityVelocity;

@Module.Declaration(name = "Velocity", category = Category.Movement)
public class Velocity extends Module {
   IntegerSetting horizontal = this.registerInteger("Horizontal", 0, 0, 100);
   IntegerSetting vertical = this.registerInteger("Vertical", 0, 0, 100);

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (mc.player == null || !(event.getPacket() instanceof SPacketEntityVelocity)) {
         return;
      }

      SPacketEntityVelocity packet = (SPacketEntityVelocity) event.getPacket();
      if (packet.getEntityID() != mc.player.getEntityId()) {
         return;
      }

      if (this.horizontal.getValue() == 0 && this.vertical.getValue() == 0) {
         event.cancel();
         return;
      }

      packet.motionX = (int)(packet.motionX * this.horizontal.getValue() / 100.0);
      packet.motionZ = (int)(packet.motionZ * this.horizontal.getValue() / 100.0);
      packet.motionY = (int)(packet.motionY * this.vertical.getValue() / 100.0);
   });
}
