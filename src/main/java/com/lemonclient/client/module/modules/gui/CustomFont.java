package com.lemonclient.client.module.modules.gui;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "CustomFont", category = Category.GUI)
public class CustomFont extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[CustomFont] enabled"));
      }
   }
}
