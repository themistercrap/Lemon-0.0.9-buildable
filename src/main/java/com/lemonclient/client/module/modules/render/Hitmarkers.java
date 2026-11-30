package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraftforge.event.entity.player.AttackEntityEvent;

@Module.Declaration(name = "Hitmarkers", category = Category.Render)
public class Hitmarkers extends Module {
   IntegerSetting duration = this.registerInteger("Duration", 200, 50, 1000);
   ColorSetting color = this.registerColor("Color", new GSColor(255, 255, 255, 255));
   private long hitTime;

   @EventHandler
   private final Listener<AttackEntityEvent> attackListener = new Listener<>(event -> this.hitTime = System.currentTimeMillis());

   @Override
   public void onRender2D(Render2DEvent event) {
      if (System.currentTimeMillis() - this.hitTime > this.duration.getValue()) {
         return;
      }
      double cx = event.getScreenWidth() / 2.0;
      double cy = event.getScreenHeight() / 2.0;
      int rgb = this.color.getValue().getRGB();
      RenderUtil.drawRect((float) (cx - 12), (float) (cy - 12), (float) (cx - 8), (float) (cy - 8), rgb);
      RenderUtil.drawRect((float) (cx + 8), (float) (cy - 12), (float) (cx + 12), (float) (cy - 8), rgb);
      RenderUtil.drawRect((float) (cx - 12), (float) (cy + 8), (float) (cx - 8), (float) (cy + 12), rgb);
      RenderUtil.drawRect((float) (cx + 8), (float) (cy + 8), (float) (cx + 12), (float) (cy + 12), rgb);
   }
}
