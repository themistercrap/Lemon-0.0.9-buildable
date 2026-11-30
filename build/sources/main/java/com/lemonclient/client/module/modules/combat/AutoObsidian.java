package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.combat.AutoSurround;

@Module.Declaration(name = "AutoObsidian", category = Category.Combat)
public class AutoObsidian extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(AutoSurround.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(AutoSurround.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
