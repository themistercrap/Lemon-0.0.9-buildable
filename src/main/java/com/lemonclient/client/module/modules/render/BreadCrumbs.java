package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "BreadCrumbs", category = Category.Render)
public class BreadCrumbs extends Module {
   IntegerSetting length = this.registerInteger("Length", 100, 10, 500);
   ColorSetting color = this.registerColor("Color", new GSColor(0, 255, 255, 255));
   private final List<Vec3d> points = new ArrayList<>();

   @Override
   public void onTick() {
      if (mc.player == null) {
         return;
      }
      Vec3d pos = new Vec3d(mc.player.posX, mc.player.posY - 0.5, mc.player.posZ);
      if (this.points.isEmpty() || !this.points.get(this.points.size() - 1).equals(pos)) {
         this.points.add(pos);
      }
      while (this.points.size() > this.length.getValue()) {
         this.points.remove(0);
      }
   }

   @Override
   public void onWorldRender(RenderEvent event) {
      for (int i = 1; i < this.points.size(); i++) {
         Vec3d a = this.points.get(i - 1);
         Vec3d b = this.points.get(i);
         RenderUtil.drawLine(a.x, a.y, a.z, b.x, b.y, b.z, this.color.getValue(), 2.0F);
      }
   }
}
