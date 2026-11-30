package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import net.minecraft.entity.player.EntityPlayer;

@Module.Declaration(name = "ExtraTab", category = Category.Misc)
public class ExtraTab extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.world == null || !mc.gameSettings.keyBindPlayerList.isKeyDown()) {
         return;
      }
      int y = 10;
      for (EntityPlayer player : mc.world.playerEntities) {
         mc.fontRenderer.drawStringWithShadow(player.getName(), (int) event.getScreenWidth() - 100, y, 0xFFFFFF);
         y += 10;
      }
   }
}
