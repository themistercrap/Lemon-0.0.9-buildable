package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.world.EntityUtil;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Nuker", category = Category.Misc)
public class Nuker extends Module {
   ModeSetting mode = this.registerMode("Mode", Arrays.asList("Creative", "Packet"), "Creative");
   IntegerSetting range = this.registerInteger("Range", 4, 1, 12);
   IntegerSetting delay = this.registerInteger("Delay", 50, 0, 500);

   private final Timer timer = new Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.currentScreen != null) {
         return;
      }

      if (!this.timer.hasReached(this.delay.getValue())) {
         return;
      }

      BlockPos center = new BlockPos(mc.player);
      List<BlockPos> blocks = EntityUtil.getSphere(
         center, this.range.getValue().doubleValue(), this.range.getValue().doubleValue(), false, true, 0
      );

      for (BlockPos pos : blocks) {
         Block block = mc.world.getBlockState(pos).getBlock();
         if (block.getBlockHardness(mc.world.getBlockState(pos), mc.world, pos) < 0.0F) {
            continue;
         }

         if (this.mode.getValue().equals("Creative") && mc.playerController.getCurrentGameType().isCreative()) {
            mc.playerController.onPlayerDestroyBlock(pos);
         } else {
            mc.player.connection.sendPacket(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
            mc.player.connection.sendPacket(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
         }

         mc.player.swingArm(net.minecraft.util.EnumHand.MAIN_HAND);
         this.timer.reset();
         return;
      }
   }
}
