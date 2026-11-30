package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.Arrays;
import net.minecraft.client.settings.KeyBinding;

@Module.Declaration(name = "AutoWalk", category = Category.Movement)
public class AutoWalk extends Module {
   ModeSetting direction = this.registerMode("Direction", Arrays.asList("Forward", "Backward", "Left", "Right"), "Forward");

   @Override
   protected void onEnable() {
      this.press();
   }

   @Override
   public void onTick() {
      if (mc.player != null) {
         this.press();
      }
   }

   @Override
   protected void onDisable() {
      this.release();
   }

   private void press() {
      this.release();
      switch (this.direction.getValue()) {
         case "Backward":
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindBack.getKeyCode(), true);
            break;
         case "Left":
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindLeft.getKeyCode(), true);
            break;
         case "Right":
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindRight.getKeyCode(), true);
            break;
         default:
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindForward.getKeyCode(), true);
      }
   }

   private void release() {
      if (mc.gameSettings == null) {
         return;
      }
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindForward.getKeyCode(), false);
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindBack.getKeyCode(), false);
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindLeft.getKeyCode(), false);
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindRight.getKeyCode(), false);
   }
}
