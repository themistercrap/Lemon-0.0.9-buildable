package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.world.BlockUtil;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Scaffold", category = Category.Misc)
public class Scaffold extends Module {
   BooleanSetting rotate = this.registerBoolean("Rotate", true);
   BooleanSetting swing = this.registerBoolean("Swing", true);
   IntegerSetting delay = this.registerInteger("Delay", 1, 0, 20);

   private final Timer timer = new Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.player.isSneaking()) {
         return;
      }

      if (!this.timer.hasReached(this.delay.getValue())) {
         return;
      }

      BlockPos pos = new BlockPos(mc.player.posX, mc.player.posY - 1.0D, mc.player.posZ);
      if (!BlockUtil.canReplace(pos)) {
         return;
      }

      int slot = this.findBlockSlot();
      if (slot == -1) {
         return;
      }

      if (mc.player.inventory.currentItem != slot) {
         mc.player.inventory.currentItem = slot;
         mc.playerController.updateController();
      }

      BlockUtil.placeBlock(pos, this.rotate.getValue(), true, false, false, this.swing.getValue());
      this.timer.reset();
   }

   private int findBlockSlot() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (!stack.isEmpty() && stack.getItem() instanceof ItemBlock) {
            return i;
         }
      }
      return -1;
   }
}
