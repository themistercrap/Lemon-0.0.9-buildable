package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "Fonts", category = Category.GUI)
public class Fonts extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("CustomFont");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("CustomFont");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
