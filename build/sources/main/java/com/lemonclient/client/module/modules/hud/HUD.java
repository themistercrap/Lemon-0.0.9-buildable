package com.lemonclient.client.module.modules.hud;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.gui.HUDEditor;

@Module.Declaration(name = "HUD", category = Category.HUD)
public class HUD extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(HUDEditor.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(HUDEditor.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
