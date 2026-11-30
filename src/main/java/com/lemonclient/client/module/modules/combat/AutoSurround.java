package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.combat.Surround;

@Module.Declaration(name = "AutoSurround", category = Category.Combat)
public class AutoSurround extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(Surround.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(Surround.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
