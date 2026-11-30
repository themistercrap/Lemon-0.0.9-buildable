package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.movement.PhaseWalk;

@Module.Declaration(name = "Phase", category = Category.Movement)
public class Phase extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(PhaseWalk.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(PhaseWalk.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
