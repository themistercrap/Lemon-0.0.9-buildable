package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.event.events.PlayerMoveEvent;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.entity.MoverType;

@Module.Declaration(name = "WaterSpeed", category = Category.Movement)
public class WaterSpeed extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.6, 1.0, 3.0);

   @EventHandler
   private final Listener<PlayerMoveEvent> moveListener = new Listener<>(event -> {
      if (mc.player == null || event.getType() != MoverType.SELF || !mc.player.isInWater()) {
         return;
      }

      event.setX(event.getX() * this.speed.getValue());
      event.setZ(event.getZ() * this.speed.getValue());
   });
}
