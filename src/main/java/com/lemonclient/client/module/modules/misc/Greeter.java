package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.hud.Welcomer;

@Module.Declaration(name = "Greeter", category = Category.Misc)
public class Greeter extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(Welcomer.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(Welcomer.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
