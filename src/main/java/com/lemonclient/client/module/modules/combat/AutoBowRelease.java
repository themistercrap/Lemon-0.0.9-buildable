package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.exploits.BowBoom;

@Module.Declaration(name = "AutoBowRelease", category = Category.Combat)
public class AutoBowRelease extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(BowBoom.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(BowBoom.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
