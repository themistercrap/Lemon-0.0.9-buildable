package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.InputUpdateEvent;

@Module.Declaration(name = "NoSlow", category = Category.Movement)
public class NoSlow extends Module {
   @EventHandler
   private final Listener<InputUpdateEvent> inputListener = new Listener<>(event -> {
      if (mc.player == null || (!mc.player.isHandActive() && !mc.player.isSneaking())) {
         return;
      }

      event.getMovementInput().moveForward = input(mc.gameSettings.keyBindForward, mc.gameSettings.keyBindBack);
      event.getMovementInput().moveStrafe = input(mc.gameSettings.keyBindRight, mc.gameSettings.keyBindLeft);
   });

   private static float input(KeyBinding positive, KeyBinding negative) {
      float value = positive.isKeyDown() ? 1.0F : 0.0F;
      if (negative.isKeyDown()) {
         value -= 1.0F;
      }
      return value;
   }
}
