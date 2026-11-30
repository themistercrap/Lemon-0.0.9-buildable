package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.world.BlockUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "ForcePlace", category = Category.Misc)
public class ForcePlace extends Module {
   BooleanSetting rotate = this.registerBoolean("Rotate", true);
   DoubleSetting distance = this.registerDouble("Distance", 3.0, 1.0, 6.0);
   private final Timer timer = new com.lemonclient.api.util.misc.Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || !this.timer.hasReached(100L)) {
         return;
      }
      Vec3d look = mc.player.getLookVec();
      Vec3d eyes = mc.player.getPositionEyes(1.0F);
      BlockPos pos = new BlockPos(
         eyes.x + look.x * this.distance.getValue(),
         eyes.y + look.y * this.distance.getValue(),
         eyes.z + look.z * this.distance.getValue()
      );
      if (!BlockUtil.canReplace(pos)) {
         return;
      }
      BlockUtil.placeBlock(pos, this.rotate.getValue(), true, false, false, true);
      this.timer.reset();
   }
}
