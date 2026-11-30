package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.world.BlockUtil;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "SelfBlock", category = Category.Combat)
public class SelfBlock extends Module {
   BooleanSetting rotate = this.registerBoolean("Rotate", true);
   private final Timer timer = new com.lemonclient.api.util.misc.Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || !this.timer.hasReached(100L)) {
         return;
      }
      BlockPos pos = new BlockPos(mc.player.posX, mc.player.posY - 1.0D, mc.player.posZ);
      if (!BlockUtil.canReplace(pos)) {
         return;
      }
      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (stack.isEmpty() || !(stack.getItem() instanceof ItemBlock)) {
            continue;
         }
         mc.player.inventory.currentItem = i;
         mc.playerController.updateController();
         BlockUtil.placeBlock(pos, this.rotate.getValue(), true, false, false, true);
         this.timer.reset();
         return;
      }
   }
}
