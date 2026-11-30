package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.gui.ClickGuiModule;

@Module.Declaration(name = "Config", category = Category.GUI)
public class Config extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ClickGuiModule.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ClickGuiModule.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
