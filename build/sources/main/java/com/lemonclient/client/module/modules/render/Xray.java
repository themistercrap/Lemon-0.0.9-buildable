package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import com.lemonclient.api.util.world.EntityUtil;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Xray", category = Category.Render)
public class Xray extends Module {
   ColorSetting color = this.registerColor("Color", new GSColor(0, 255, 255, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.player == null || mc.world == null) {
         return;
      }
      List<BlockPos> positions = EntityUtil.getSphere(new BlockPos(mc.player), 16.0, 8.0, false, true, 0);
      for (BlockPos pos : positions) {
         net.minecraft.block.Block block = mc.world.getBlockState(pos).getBlock();
         if (block == Blocks.DIAMOND_ORE || block == Blocks.IRON_ORE || block == Blocks.GOLD_ORE
            || block == Blocks.REDSTONE_ORE || block == Blocks.LAPIS_ORE || block == Blocks.EMERALD_ORE
            || block == Blocks.COAL_ORE) {
            RenderUtil.drawBoundingBox(pos, 1.0, 2.0F, this.color.getValue());
         }
      }
   }
}
