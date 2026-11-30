package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "BreakIndicators", category = Category.Render)
public class BreakIndicatorsInertia extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("break-indicators");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("break-indicators");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
