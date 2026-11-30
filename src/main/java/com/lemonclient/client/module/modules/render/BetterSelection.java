package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "BetterSelection", category = Category.Render)
public class BetterSelection extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("block-selection");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("block-selection");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
