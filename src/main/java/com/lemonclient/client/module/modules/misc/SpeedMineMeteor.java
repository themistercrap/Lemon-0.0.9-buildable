package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "speed-mine", category = Category.Misc)
public class SpeedMineMeteor extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("SpeedMine");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("SpeedMine");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
