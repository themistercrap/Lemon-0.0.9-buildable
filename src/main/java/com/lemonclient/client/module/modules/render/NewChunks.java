package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "NewChunks", category = Category.Render)
public class NewChunks extends Module {
   ColorSetting color = this.registerColor("Color", new GSColor(255, 255, 0, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.player == null) {
         return;
      }
      BlockPos pos = new BlockPos(mc.player);
      int minX = pos.getX() - pos.getX() % 16;
      int minZ = pos.getZ() - pos.getZ() % 16;
      double y = mc.player.posY;
      GSColor c = this.color.getValue();
      RenderUtil.drawLine(minX, y, minZ, minX + 16, y, minZ, c, 2.0F);
      RenderUtil.drawLine(minX + 16, y, minZ, minX + 16, y, minZ + 16, c, 2.0F);
      RenderUtil.drawLine(minX + 16, y, minZ + 16, minX, y, minZ + 16, c, 2.0F);
      RenderUtil.drawLine(minX, y, minZ + 16, minX, y, minZ, c, 2.0F);
   }
}
