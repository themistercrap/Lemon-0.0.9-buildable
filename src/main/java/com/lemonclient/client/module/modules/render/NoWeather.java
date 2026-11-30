package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.world.storage.WorldInfo;

@Module.Declaration(name = "NoWeather", category = Category.Render)
public class NoWeather extends Module {
   @Override
   public void onTick() {
      if (mc.world == null) {
         return;
      }
      WorldInfo info = mc.world.getWorldInfo();
      info.setRaining(false);
      info.setThundering(false);
      info.setRainTime(0);
      info.setCleanWeatherTime(60000);
   }
}
