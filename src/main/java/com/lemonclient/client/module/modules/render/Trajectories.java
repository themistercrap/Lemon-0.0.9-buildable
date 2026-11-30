package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import net.minecraft.item.ItemBow;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "Trajectories", category = Category.Render)
public class Trajectories extends Module {
   ColorSetting color = this.registerColor("Color", new GSColor(255, 255, 255, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.player == null || !(mc.player.getHeldItemMainhand().getItem() instanceof ItemBow) || !mc.player.isHandActive()) {
         return;
      }
      Vec3d pos = mc.player.getPositionEyes(1.0F);
      Vec3d motion = mc.player.getLookVec().scale(1.5);
      for (int i = 0; i < 80; i++) {
         Vec3d next = pos.add(motion);
         RenderUtil.drawLine(pos.x, pos.y, pos.z, next.x, next.y, next.z, this.color.getValue(), 1.5F);
         pos = next;
         motion = motion.subtract(new Vec3d(0.0, 0.05, 0.0));
         if (mc.world.getBlockState(new net.minecraft.util.math.BlockPos(pos)).getMaterial().isSolid()) {
            break;
         }
      }
   }
}
