package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.StringSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Waypoints", category = Category.Render)
public class Waypoints extends Module {
   StringSetting waypoints = this.registerString("Waypoints", "0,64,0,Home");
   ColorSetting color = this.registerColor("Color", new GSColor(0, 200, 255, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (this.waypoints.getValue() == null) {
         return;
      }
      for (String entry : this.waypoints.getValue().split(";")) {
         String[] parts = entry.split(",");
         if (parts.length < 3) {
            continue;
         }
         try {
            BlockPos pos = new BlockPos(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim()));
            RenderUtil.drawBoundingBox(pos, 1.0, 2.0F, this.color.getValue());
         } catch (NumberFormatException ignored) {
         }
      }
   }
}
