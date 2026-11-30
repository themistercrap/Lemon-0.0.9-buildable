package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "FastWeb", category = Category.Movement)
public class FastWeb extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("NoWeb");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("NoWeb");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
