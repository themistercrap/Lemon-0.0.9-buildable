package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.server.SPacketEntityVelocity;

@Module.Declaration(name = "AntiLevitation", category = Category.Combat)
public class AntiLevitation extends Module {
   IntegerSetting vertical = this.registerInteger("Vertical", 0, 0, 100);

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof SPacketEntityVelocity)) {
         return;
      }
      SPacketEntityVelocity packet = (SPacketEntityVelocity) event.getPacket();
      if (packet.getEntityID() != mc.player.getEntityId()) {
         return;
      }
      packet.motionY = (int) (packet.motionY * this.vertical.getValue() / 100.0);
   });
}
