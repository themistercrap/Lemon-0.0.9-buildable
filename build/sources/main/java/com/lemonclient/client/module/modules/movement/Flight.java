package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;

@Module.Declaration(name = "Flight", category = Category.Movement)
public class Flight extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 0.05, 0.01, 0.5);
   private boolean previousAllow;
   private boolean previousFlying;

   @Override
   protected void onEnable() {
      if (mc.player == null) {
         return;
      }
      this.previousAllow = mc.player.capabilities.allowFlying;
      this.previousFlying = mc.player.capabilities.isFlying;
      mc.player.capabilities.allowFlying = true;
      mc.player.capabilities.isFlying = true;
   }

   @Override
   public void onUpdate() {
      if (mc.player == null || !mc.player.capabilities.isFlying) {
         return;
      }
      float yaw = mc.player.rotationYaw * 0.017453292F;
      double forward = mc.player.movementInput.moveForward;
      double strafe = mc.player.movementInput.moveStrafe;
      mc.player.motionX = (-Math.sin(yaw) * forward + Math.cos(yaw) * strafe) * this.speed.getValue();
      mc.player.motionZ = (Math.cos(yaw) * forward + Math.sin(yaw) * strafe) * this.speed.getValue();
      mc.player.motionY = mc.gameSettings.keyBindJump.isKeyDown()
         ? this.speed.getValue()
         : (mc.gameSettings.keyBindSneak.isKeyDown() ? -this.speed.getValue() : 0.0);
   }

   @Override
   protected void onDisable() {
      if (mc.player == null) {
         return;
      }
      mc.player.capabilities.allowFlying = this.previousAllow;
      mc.player.capabilities.isFlying = this.previousFlying;
      mc.player.motionX = 0.0;
      mc.player.motionY = 0.0;
      mc.player.motionZ = 0.0;
   }
}
