package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;

@Module.Declaration(name = "LongJump", category = Category.Movement)
public class LongJump extends Module {
   DoubleSetting boost = this.registerDouble("Boost", 1.8, 0.1, 5.0);

   @Override
   public void onUpdate() {
      if (mc.player == null || !mc.player.onGround || !mc.gameSettings.keyBindJump.isKeyDown()) {
         return;
      }
      float yaw = mc.player.rotationYaw * 0.017453292F;
      mc.player.motionX = -Math.sin(yaw) * this.boost.getValue();
      mc.player.motionZ = Math.cos(yaw) * this.boost.getValue();
   }
}
