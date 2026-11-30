package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.Phase;
import com.lemonclient.api.event.events.OnUpdateWalkingPlayerEvent;
import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.api.util.player.PlayerPacket;
import java.util.Arrays;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.math.Vec2f;

@Module.Declaration(name = "AntiAim", category = Category.Combat)
public class AntiAim extends Module {
   ModeSetting mode = this.registerMode("Mode", Arrays.asList("Jitter", "Spin"), "Jitter");
   private float spin;

   @EventHandler
   private final Listener<OnUpdateWalkingPlayerEvent> updateListener = new Listener<>(event -> {
      if (event.getPhase() != Phase.PRE || mc.player == null) {
         return;
      }
      this.spin += 8.0F;
      float yaw = this.mode.getValue().equals("Spin") ? this.spin : mc.player.rotationYaw + (System.currentTimeMillis() / 50L % 2L == 0L ? 25.0F : -25.0F);
      event.apply(new PlayerPacket(this, new Vec2f(yaw, mc.player.rotationPitch)));
   });
}
