package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;

@Module.Declaration(name = "RangeCircle", category = Category.Render)
public class RangeCircle extends Module {
   DoubleSetting radius = this.registerDouble("Radius", 6.0, 1.0, 64.0);
   ColorSetting color = this.registerColor("Color", new GSColor(0, 255, 0, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.player == null) {
         return;
      }
      double cx = mc.player.posX;
      double cy = mc.player.posY - 0.5;
      double cz = mc.player.posZ;
      double lastX = cx + this.radius.getValue();
      double lastZ = cz;
      for (int i = 1; i <= 64; i++) {
         double angle = i * Math.PI * 2.0 / 64.0;
         double x = cx + Math.cos(angle) * this.radius.getValue();
         double z = cz + Math.sin(angle) * this.radius.getValue();
         RenderUtil.drawLine(lastX, cy, lastZ, x, cy, z, this.color.getValue(), 1.5F);
         lastX = x;
         lastZ = z;
      }
   }
}
