package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.world.EntityUtil;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.chat.Notification;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "BaseFinder", category = Category.Misc)
public class BaseFinder extends Module {
   IntegerSetting range = this.registerInteger("Range", 16, 4, 64);
   private long lastScan;

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || System.currentTimeMillis() - this.lastScan < 3000L) {
         return;
      }
      this.lastScan = System.currentTimeMillis();
      List<BlockPos> positions = EntityUtil.getSphere(new BlockPos(mc.player), this.range.getValue().doubleValue(), 4.0, false, true, 0);
      for (BlockPos pos : positions) {
         if (mc.world.getBlockState(pos).getBlock() == Blocks.CHEST
            && mc.world.getBlockState(pos.add(0, -1, 0)).getBlock() == Blocks.OBSIDIAN) {
            MessageBus.sendClientPrefixMessage("Possible base at " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ(), Notification.Type.INFO);
            return;
         }
      }
   }
}
