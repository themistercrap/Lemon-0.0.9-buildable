package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.event.events.Render2DEvent;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;

@Module.Declaration(name = "Crosshair", category = Category.Render)
public class Crosshair extends Module {
   IntegerSetting size = this.registerInteger("Size", 6, 1, 20);
   ColorSetting color = this.registerColor("Color", new GSColor(255, 255, 255, 255));

   @Override
   public void onRender2D(Render2DEvent event) {
      double cx = event.getScreenWidth() / 2.0;
      double cy = event.getScreenHeight() / 2.0;
      GSColor c = this.color.getValue();
      RenderUtil.drawRect((float) (cx - this.size.getValue()), (float) (cy - 1), (float) (cx + this.size.getValue()), (float) (cy + 1), c.getRGB());
      RenderUtil.drawRect((float) (cx - 1), (float) (cy - this.size.getValue()), (float) (cx + 1), (float) (cy + this.size.getValue()), c.getRGB());
   }
}
