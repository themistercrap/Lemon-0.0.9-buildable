package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.Phase;
import com.lemonclient.api.event.events.OnUpdateWalkingPlayerEvent;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.player.PlayerPacket;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.math.Vec2f;

@Module.Declaration(name = "RotationLock", category = Category.Combat)
public class RotationLock extends Module {
   DoubleSetting yaw = this.registerDouble("Yaw", 0.0, -180.0, 180.0);
   DoubleSetting pitch = this.registerDouble("Pitch", 0.0, -90.0, 90.0);

   @EventHandler
   private final Listener<OnUpdateWalkingPlayerEvent> updateListener = new Listener<>(event -> {
      if (event.getPhase() == Phase.PRE && mc.player != null) {
         event.apply(new PlayerPacket(this, new Vec2f(this.yaw.getValue().floatValue(), this.pitch.getValue().floatValue())));
      }
   });
}
