package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;

@Module.Declaration(name = "Environment", category = Category.Misc)
public class Environment extends Module {
   IntegerSetting time = this.registerInteger("Time", 6000, 0, 24000);

   @Override
   public void onTick() {
      if (mc.world != null) {
         mc.world.setWorldTime(this.time.getValue());
      }
   }
}
