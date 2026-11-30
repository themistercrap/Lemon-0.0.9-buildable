package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;

@Module.Declaration(name = "HighJump", category = Category.Movement)
public class HighJump extends Module {
   DoubleSetting height = this.registerDouble("Height", 1.2, 0.1, 3.0);

   @Override
   public void onUpdate() {
      if (mc.player != null && mc.player.onGround && mc.gameSettings.keyBindJump.isKeyDown()) {
         mc.player.motionY = this.height.getValue();
      }
   }
}
