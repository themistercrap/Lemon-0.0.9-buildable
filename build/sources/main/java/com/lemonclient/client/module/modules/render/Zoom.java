package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;

@Module.Declaration(name = "Zoom", category = Category.Render)
public class Zoom extends Module {
   DoubleSetting fov = this.registerDouble("FOV", 30.0, 1.0, 180.0);
   private float previousFov;

   @Override
   protected void onEnable() {
      this.previousFov = mc.gameSettings.fovSetting;
   }

   @Override
   public void onUpdate() {
      mc.gameSettings.fovSetting = this.fov.getValue().floatValue();
   }

   @Override
   protected void onDisable() {
      mc.gameSettings.fovSetting = this.previousFov;
   }
}
