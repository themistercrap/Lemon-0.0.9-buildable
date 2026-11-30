package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.ClientTime;

@Module.Declaration(name = "ClientSideTime", category = Category.Misc)
public class ClientSideTime extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(ClientTime.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(ClientTime.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
