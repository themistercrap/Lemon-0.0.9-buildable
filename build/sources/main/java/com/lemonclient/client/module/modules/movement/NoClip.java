package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "NoClip", category = Category.Movement)
public class NoClip extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("ClipFlight");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("ClipFlight");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
