package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "auto-city", category = Category.Combat)
public class AutoCity extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("AutoCity");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("AutoCity");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
