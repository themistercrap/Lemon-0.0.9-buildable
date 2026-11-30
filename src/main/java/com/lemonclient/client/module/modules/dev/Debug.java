package com.lemonclient.client.module.modules.dev;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;

@Module.Declaration(name = "Debug", category = Category.Dev)
public class Debug extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.player == null) {
         return;
      }
      int x = 4;
      int y = 4;
      mc.fontRenderer.drawStringWithShadow("FPS: " + mc.getDebugFPS(), x, y, 0xFFFFFF);
      mc.fontRenderer.drawStringWithShadow("XYZ: " + (int) mc.player.posX + ", " + (int) mc.player.posY + ", " + (int) mc.player.posZ, x, y + 12, 0xFFFFFF);
      mc.fontRenderer.drawStringWithShadow("Yaw: " + (int) mc.player.rotationYaw + " Pitch: " + (int) mc.player.rotationPitch, x, y + 24, 0xFFFFFF);
   }
}
