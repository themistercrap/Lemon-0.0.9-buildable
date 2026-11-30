package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "light-overlay", category = Category.Render)
public class LightOverlay extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[light-overlay] enabled"));
      }
   }
}
