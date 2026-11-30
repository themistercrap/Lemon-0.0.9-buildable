package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "AutoSign", category = Category.Misc)
public class AutoSignInertia extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("auto-sign");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("auto-sign");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
