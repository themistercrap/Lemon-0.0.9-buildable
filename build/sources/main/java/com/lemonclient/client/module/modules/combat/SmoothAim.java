package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.combat.BowAimbot;

@Module.Declaration(name = "SmoothAim", category = Category.Combat)
public class SmoothAim extends Module {
   @Override
   protected void onEnable() {
      Module target = ModuleManager.getModule(BowAimbot.class);
      if (target != null && !target.isEnabled()) {
         target.enable();
      }
   }

   @Override
   protected void onDisable() {
      Module target = ModuleManager.getModule(BowAimbot.class);
      if (target != null && target.isEnabled()) {
         target.disable();
      }
   }
}
