package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;

@Module.Declaration(name = "EntityControl", category = Category.Movement)
public class EntityControl extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.0, 0.1, 5.0);

   @Override
   public void onUpdate() {
      if (mc.player == null || mc.player.getLowestRidingEntity() == null || mc.player.getLowestRidingEntity() == mc.player) {
         return;
      }
      Entity entity = mc.player.getLowestRidingEntity();
      float yaw = mc.player.rotationYaw * 0.017453292F;
      double forward = mc.player.movementInput.moveForward * this.speed.getValue();
      double strafe = mc.player.movementInput.moveStrafe * this.speed.getValue();
      entity.motionX = -Math.sin(yaw) * forward + Math.cos(yaw) * strafe;
      entity.motionZ = Math.cos(yaw) * forward + Math.sin(yaw) * strafe;
      entity.motionY = mc.gameSettings.keyBindJump.isKeyDown() ? this.speed.getValue() : entity.motionY;
   }
}
