package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.Timer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "AutoTunnel", category = Category.Misc)
public class AutoTunnel extends Module {
   IntegerSetting range = this.registerInteger("Range", 4, 1, 8);
   private final Timer timer = new com.lemonclient.api.util.misc.Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || !this.timer.hasReached(100L)) {
         return;
      }
      Vec3d look = mc.player.getLookVec();
      Vec3d eyes = mc.player.getPositionEyes(1.0F);
      for (int i = 1; i <= this.range.getValue(); i++) {
         BlockPos pos = new BlockPos(
            eyes.x + look.x * i,
            eyes.y + look.y * i,
            eyes.z + look.z * i
         );
         if (mc.world.getBlockState(pos).getMaterial().isReplaceable()) {
            continue;
         }
         mc.player.connection.sendPacket(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
         mc.player.connection.sendPacket(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
         this.timer.reset();
         return;
      }
   }
}
