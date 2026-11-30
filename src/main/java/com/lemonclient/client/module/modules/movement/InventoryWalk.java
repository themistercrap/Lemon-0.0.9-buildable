package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.client.module.ModuleManager;

@Module.Declaration(name = "InventoryWalk", category = Category.Movement)
public class InventoryWalk extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule("InventoryMove");
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule("InventoryMove");
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
