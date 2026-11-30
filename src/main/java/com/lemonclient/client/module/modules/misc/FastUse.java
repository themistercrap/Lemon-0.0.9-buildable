package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

@Module.Declaration(name = "FastUse", category = Category.Misc)
public class FastUse extends Module {
   @Override
   public void onTick() {
      if (mc.player != null && mc.player.isHandActive()) {
         mc.rightClickDelayTimer = 0;
      }
   }
}
