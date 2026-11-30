package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.util.misc.Timer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.Items;

@Module.Declaration(name = "AutoEXP", category = Category.Misc)
public class AutoEXP extends Module {
   private final Timer timer = new com.lemonclient.api.util.misc.Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.player.getHeldItemMainhand().getItem() != Items.EXPERIENCE_BOTTLE) {
         return;
      }
      if (this.timer.hasReached(250L)) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), true);
         this.timer.reset();
      } else {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), false);
      }
   }

   @Override
   protected void onDisable() {
      if (mc.gameSettings != null) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), false);
      }
   }
}
