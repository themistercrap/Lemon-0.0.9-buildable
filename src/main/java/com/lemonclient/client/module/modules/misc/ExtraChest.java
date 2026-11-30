package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.hud.InventoryViewer;

@Module.Declaration(name = "ExtraChest", category = Category.Misc)
public class ExtraChest extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(InventoryViewer.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(InventoryViewer.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
