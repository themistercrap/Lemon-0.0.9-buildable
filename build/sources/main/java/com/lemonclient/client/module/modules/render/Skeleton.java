package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "Skeleton", category = Category.Render)
public class Skeleton extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[Skeleton] enabled"));
      }
   }
}
