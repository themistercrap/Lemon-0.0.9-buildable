package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.BreakHighlight;

@Module.Declaration(name = "BreakESP", category = Category.Render)
public class BreakESP extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(BreakHighlight.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(BreakHighlight.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
