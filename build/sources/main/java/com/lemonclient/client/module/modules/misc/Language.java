package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "Language", category = Category.Misc)
public class Language extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[Language] enabled"));
      }
   }
}
