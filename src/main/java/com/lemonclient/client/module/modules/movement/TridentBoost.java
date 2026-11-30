package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "trident-boost", category = Category.Movement)
public class TridentBoost extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("TridentTweaks");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("TridentTweaks");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
