package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.client.settings.GameSettings;

@Module.Declaration(name = "ViewModel", category = Category.Render)
public class ViewModel extends Module {
   private boolean previousBobbing;

   @Override
   protected void onEnable() {
      GameSettings settings = mc.gameSettings;
      this.previousBobbing = settings.viewBobbing;
      settings.viewBobbing = false;
   }

   @Override
   protected void onDisable() {
      mc.gameSettings.viewBobbing = this.previousBobbing;
   }
}
