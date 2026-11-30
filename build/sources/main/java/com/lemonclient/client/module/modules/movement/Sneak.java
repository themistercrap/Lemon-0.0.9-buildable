package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.client.settings.KeyBinding;

@Module.Declaration(name = "Sneak", category = Category.Movement)
public class Sneak extends Module {
   private boolean previousSneak;

   @Override
   protected void onEnable() {
      this.previousSneak = mc.gameSettings.keyBindSneak.isKeyDown();
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.getKeyCode(), true);
   }

   @Override
   protected void onDisable() {
      if (mc.gameSettings != null) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.getKeyCode(), this.previousSneak);
      }
   }
}
