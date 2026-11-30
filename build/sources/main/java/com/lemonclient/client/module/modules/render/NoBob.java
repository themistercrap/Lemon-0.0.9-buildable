package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.ViewModel;

@Module.Declaration(name = "NoBob", category = Category.Render)
public class NoBob extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ViewModel.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ViewModel.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
