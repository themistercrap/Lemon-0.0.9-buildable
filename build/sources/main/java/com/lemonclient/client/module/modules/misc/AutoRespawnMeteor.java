package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "auto-respawn", category = Category.Misc)
public class AutoRespawnMeteor extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("AutoRespawn");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("AutoRespawn");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
