package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.misc.LemonClient;

@Module.Declaration(name = "MainMenu", category = Category.GUI)
public class MainMenu extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(LemonClient.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(LemonClient.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
