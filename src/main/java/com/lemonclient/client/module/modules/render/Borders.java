package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;

@Module.Declaration(name = "Borders", category = Category.Render)
public class Borders extends Module {
   ColorSetting color = this.registerColor("Color", new GSColor(255, 60, 60, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.world == null) {
         return;
      }
      double cx = mc.world.getWorldBorder().getCenterX();
      double cz = mc.world.getWorldBorder().getCenterZ();
      double half = mc.world.getWorldBorder().getDiameter() / 2.0;
      double minX = cx - half;
      double maxX = cx + half;
      double minZ = cz - half;
      double maxZ = cz + half;
      double y = mc.player == null ? 0.0 : mc.player.posY;
      GSColor c = this.color.getValue();
      RenderUtil.drawLine(minX, y, minZ, maxX, y, minZ, c, 2.0F);
      RenderUtil.drawLine(maxX, y, minZ, maxX, y, maxZ, c, 2.0F);
      RenderUtil.drawLine(maxX, y, maxZ, minX, y, maxZ, c, 2.0F);
      RenderUtil.drawLine(minX, y, maxZ, minX, y, minZ, c, 2.0F);
   }
}
