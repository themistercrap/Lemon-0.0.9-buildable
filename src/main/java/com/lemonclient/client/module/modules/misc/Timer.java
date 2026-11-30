package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;

@Module.Declaration(name = "Timer", category = Category.Misc)
public class Timer extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.0, 0.1, 5.0);
   private float previousTickLength;

   @Override
   protected void onEnable() {
      this.previousTickLength = mc.timer.tickLength;
   }

   @Override
   public void onTick() {
      mc.timer.tickLength = 50.0F / this.speed.getValue().floatValue();
   }

   @Override
   protected void onDisable() {
      mc.timer.tickLength = this.previousTickLength;
   }
}
