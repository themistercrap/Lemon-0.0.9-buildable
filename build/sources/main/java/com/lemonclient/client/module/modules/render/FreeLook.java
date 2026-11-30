package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;

@Module.Declaration(name = "FreeLook", category = Category.Render)
public class FreeLook extends Module {
   IntegerSetting view = this.registerInteger("View", 1, 0, 2);
   private int previousView;

   @Override
   protected void onEnable() {
      this.previousView = mc.gameSettings.thirdPersonView;
   }

   @Override
   public void onUpdate() {
      mc.gameSettings.thirdPersonView = this.view.getValue();
   }

   @Override
   protected void onDisable() {
      mc.gameSettings.thirdPersonView = this.previousView;
   }
}
