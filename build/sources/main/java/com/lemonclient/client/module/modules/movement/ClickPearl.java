package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "ClickPearl", category = Category.Movement)
public class ClickPearl extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[ClickPearl] enabled"));
      }
   }
}
