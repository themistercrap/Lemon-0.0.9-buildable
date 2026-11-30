package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

@Module.Declaration(name = "Step", category = Category.Movement)
public class Step extends Module {
   DoubleSetting height = this.registerDouble("Height", 1.0, 0.6, 2.0);

   @Override
   public void onUpdate() {
      if (mc.player != null) {
         mc.player.stepHeight = this.height.getValue().floatValue();
      }
   }

   @Override
   protected void onDisable() {
      if (mc.player != null) {
         mc.player.stepHeight = 0.6F;
      }
   }
}
