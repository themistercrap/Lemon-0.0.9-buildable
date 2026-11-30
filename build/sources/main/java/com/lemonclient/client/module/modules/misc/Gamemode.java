package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.ModeSetting;
import java.util.Arrays;

@Module.Declaration(name = "Gamemode", category = Category.Misc)
public class Gamemode extends Module {
   ModeSetting mode = this.registerMode("Mode", Arrays.asList("survival", "creative", "spectator"), "creative");

   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendChatMessage("/gamemode " + this.mode.getValue());
      }
      this.disable();
   }
}
