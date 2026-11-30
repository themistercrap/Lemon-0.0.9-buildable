package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.util.world.BlockUtil;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Anchor", category = Category.Combat)
public class Anchor extends Module {
   BooleanSetting rotate = this.registerBoolean("Rotate", true);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.player.onGround || mc.player.fallDistance < 1.0F) {
         return;
      }
      BlockPos pos = new BlockPos(mc.player.posX, mc.player.posY - 1.0D, mc.player.posZ);
      if (!BlockUtil.canReplace(pos)) {
         return;
      }
      int slot = -1;
      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (!stack.isEmpty() && stack.getItem() == Item.getItemFromBlock(Blocks.OBSIDIAN)) {
            slot = i;
            break;
         }
      }
      if (slot == -1) {
         return;
      }
      mc.player.inventory.currentItem = slot;
      mc.playerController.updateController();
      BlockUtil.placeBlock(pos, this.rotate.getValue(), true, false, false, true);
   }
}
