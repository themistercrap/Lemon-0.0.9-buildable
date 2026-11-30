package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;

@Module.Declaration(name = "EntitySpeed", category = Category.Movement)
public class EntitySpeed extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.5, 0.1, 5.0);

   @Override
   public void onUpdate() {
      if (mc.player == null || mc.player.getLowestRidingEntity() == null || mc.player.getLowestRidingEntity() == mc.player) {
         return;
      }
      Entity entity = mc.player.getLowestRidingEntity();
      entity.motionX *= this.speed.getValue();
      entity.motionZ *= this.speed.getValue();
   }
}
