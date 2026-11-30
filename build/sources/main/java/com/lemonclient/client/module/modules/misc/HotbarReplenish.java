package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.misc.HotbarRefill;

@Module.Declaration(name = "HotbarReplenish", category = Category.Misc)
public class HotbarReplenish extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(HotbarRefill.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(HotbarRefill.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
