package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.misc.AutoEat;

@Module.Declaration(name = "AutoSoup", category = Category.Misc)
public class AutoSoup extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(AutoEat.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(AutoEat.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
