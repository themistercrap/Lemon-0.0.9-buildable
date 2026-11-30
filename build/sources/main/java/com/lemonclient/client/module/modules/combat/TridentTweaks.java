package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.client.module.Category;
import net.minecraft.client.settings.KeyBinding;

@Module.Declaration(name = "TridentTweaks", category = Category.Combat)
public class TridentTweaks extends Module {
   @Override
   public void onTick() {
      if (mc.player == null || !mc.player.isInWater()) {
         return;
      }
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindJump.getKeyCode(), true);
   }

   @Override
   protected void onDisable() {
      if (mc.gameSettings != null) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindJump.getKeyCode(), false);
      }
   }
}
