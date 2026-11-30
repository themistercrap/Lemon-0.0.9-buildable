package com.lemonclient.client.module.modules.combat;

import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemBow;

@Module.Declaration(name = "BowSpam", category = Category.Combat)
public class BowSpam extends Module {
   IntegerSetting delay = this.registerInteger("Delay", 3, 1, 20);

   private final Timer timer = new Timer();
   private boolean pressed = false;

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null) {
         return;
      }

      if (!(mc.player.getHeldItemMainhand().getItem() instanceof ItemBow)) {
         if (this.pressed) {
            this.release();
         }
         return;
      }

      if (!this.timer.hasReached(this.delay.getValue() * 50L)) {
         return;
      }

      this.timer.reset();
      this.pressed = !this.pressed;
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), this.pressed);
   }

   @Override
   protected void onDisable() {
      this.release();
   }

   private void release() {
      this.pressed = false;
      if (mc.gameSettings != null) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), false);
      }
   }
}
