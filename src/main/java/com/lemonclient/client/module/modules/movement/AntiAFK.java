package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;
import net.minecraft.client.settings.KeyBinding;

@Module.Declaration(name = "AntiAFK", category = Category.Movement)
public class AntiAFK extends Module {
   IntegerSetting interval = this.registerInteger("Interval", 30000, 1000, 300000);
   private long lastAction;
   private boolean previousForward;

   @Override
   protected void onEnable() {
      this.lastAction = System.currentTimeMillis();
      this.previousForward = mc.gameSettings.keyBindForward.isKeyDown();
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindForward.getKeyCode(), true);
   }

   @Override
   public void onTick() {
      if (mc.player == null) {
         return;
      }
      if (System.currentTimeMillis() - this.lastAction >= this.interval.getValue()) {
         mc.player.jump();
         this.lastAction = System.currentTimeMillis();
      }
   }

   @Override
   protected void onDisable() {
      if (mc.gameSettings != null) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindForward.getKeyCode(), this.previousForward);
      }
   }
}
