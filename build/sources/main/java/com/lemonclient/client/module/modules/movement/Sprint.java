package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

@Module.Declaration(name = "Sprint", category = Category.Movement)
public class Sprint extends Module {
   BooleanSetting whenMoving = this.registerBoolean("Only When Moving", true);

   @Override
   public void onUpdate() {
      if (mc.player == null || mc.player.isSneaking()) {
         return;
      }

      boolean moving = mc.player.movementInput.moveForward != 0.0F || mc.player.movementInput.moveStrafe != 0.0F;
      mc.player.setSprinting(!this.whenMoving.getValue() || moving);
   }

   @Override
   protected void onDisable() {
      if (mc.player != null) {
         mc.player.setSprinting(false);
      }
   }
}
