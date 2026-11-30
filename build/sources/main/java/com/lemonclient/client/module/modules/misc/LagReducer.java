package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;

@Module.Declaration(name = "LagReducer", category = Category.Misc)
public class LagReducer extends Module {
   IntegerSetting particles = this.registerInteger("Particles", 2, 0, 2);
   private int previousParticles;

   @Override
   protected void onEnable() {
      this.previousParticles = mc.gameSettings.particleSetting;
   }

   @Override
   public void onTick() {
      mc.gameSettings.particleSetting = this.particles.getValue();
   }

   @Override
   protected void onDisable() {
      mc.gameSettings.particleSetting = this.previousParticles;
   }
}
