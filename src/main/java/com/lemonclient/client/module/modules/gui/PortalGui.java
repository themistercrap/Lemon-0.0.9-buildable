package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.exploits.Portal;

@Module.Declaration(name = "PortalGui", category = Category.GUI)
public class PortalGui extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(Portal.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(Portal.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
