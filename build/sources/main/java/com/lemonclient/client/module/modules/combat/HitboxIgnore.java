package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.StringSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.CPacketUseEntity;

@Module.Declaration(name = "HitboxIgnore", category = Category.Combat)
public class HitboxIgnore extends Module {
   StringSetting names = this.registerString("Names", "");

   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (!(event.getPacket() instanceof CPacketUseEntity) || mc.world == null) {
         return;
      }
      Entity entity = ((CPacketUseEntity) event.getPacket()).getEntityFromWorld(mc.world);
      if (entity == null || this.names.getValue() == null) {
         return;
      }
      for (String name : this.names.getValue().split(",")) {
         if (!name.trim().isEmpty() && entity.getName().equalsIgnoreCase(name.trim())) {
            event.cancel();
            return;
         }
      }
   });
}
