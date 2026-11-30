package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "liquid-interact", category = Category.Misc)
public class LiquidInteractMeteor extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("LiquidInteract");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("LiquidInteract");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
