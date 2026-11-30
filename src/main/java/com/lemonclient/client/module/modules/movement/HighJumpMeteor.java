package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "high-jump", category = Category.Movement)
public class HighJumpMeteor extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("HighJump");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("HighJump");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
