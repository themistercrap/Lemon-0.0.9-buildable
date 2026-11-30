package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.ESP;

@Module.Declaration(name = "Chams", category = Category.Render)
public class Chams extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ESP.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ESP.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
