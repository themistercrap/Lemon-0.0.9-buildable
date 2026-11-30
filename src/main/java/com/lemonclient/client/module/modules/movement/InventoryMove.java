package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.BooleanSetting;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.InputUpdateEvent;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "InventoryMove", category = Category.Movement)
public class InventoryMove extends Module {
   BooleanSetting allowSprint = this.registerBoolean("Allow Sprint", true);

   @EventHandler
   private final Listener<InputUpdateEvent> inputListener = new Listener<>(event -> {
      if (mc.player == null || mc.currentScreen == null) {
         return;
      }
      event.getMovementInput().moveForward = this.input(mc.gameSettings.keyBindForward, mc.gameSettings.keyBindBack);
      event.getMovementInput().moveStrafe = this.input(mc.gameSettings.keyBindRight, mc.gameSettings.keyBindLeft);
      event.getMovementInput().jump = mc.gameSettings.keyBindJump.isKeyDown();
      event.getMovementInput().sneak = mc.gameSettings.keyBindSneak.isKeyDown();
      if (this.allowSprint.getValue()) {
         mc.player.setSprinting(true);
      }
   });

   private float input(KeyBinding positive, KeyBinding negative) {
      float value = positive.isKeyDown() ? 1.0F : 0.0F;
      if (negative.isKeyDown()) {
         value -= 1.0F;
      }
      return value;
   }
}
