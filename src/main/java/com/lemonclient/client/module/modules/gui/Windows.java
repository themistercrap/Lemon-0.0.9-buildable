package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.BooleanSetting;

@Module.Declaration(name = "Windows", category = Category.GUI)
public class Windows extends Module {
   BooleanSetting fullscreen = this.registerBoolean("Fullscreen", true);
   private boolean previousFullscreen;

   @Override
   protected void onEnable() {
      this.previousFullscreen = mc.isFullScreen();
      if (this.fullscreen.getValue() != this.previousFullscreen) {
         mc.toggleFullscreen();
      }
   }

   @Override
   protected void onDisable() {
      if (mc.isFullScreen() != this.previousFullscreen) {
         mc.toggleFullscreen();
      }
   }
}
