package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.movement.ElytraFly;

@Module.Declaration(name = "ElytraTweaks", category = Category.Movement)
public class ElytraTweaks extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ElytraFly.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ElytraFly.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
