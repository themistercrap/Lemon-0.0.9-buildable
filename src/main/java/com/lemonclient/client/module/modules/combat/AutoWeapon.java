package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "auto-weapon", category = Category.Combat)
public class AutoWeapon extends Module {
   @Override
   protected void onEnable() {
      if (mc.player != null) {
         mc.player.sendMessage(new TextComponentString("[auto-weapon] enabled"));
      }
   }
}
