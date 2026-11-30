package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.ChorusViewer;

@Module.Declaration(name = "ChorusControl", category = Category.Movement)
public class ChorusControl extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ChorusViewer.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ChorusViewer.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
