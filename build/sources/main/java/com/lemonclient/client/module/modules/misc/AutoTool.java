package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;

@Module.Declaration(name = "AutoTool", category = Category.Misc)
public class AutoTool extends Module {
   BooleanSetting packetSwitch = this.registerBoolean("Packet Switch", false);
   BooleanSetting restore = this.registerBoolean("Restore Slot", true);

   private int previousSlot = -1;

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.objectMouseOver == null
         || mc.objectMouseOver.typeOfHit != RayTraceResult.Type.BLOCK) {
         return;
      }

      BlockPos pos = mc.objectMouseOver.getBlockPos();
      IBlockState state = mc.world.getBlockState(pos);

      int bestSlot = -1;
      float bestSpeed = -1.0F;

      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (stack.isEmpty()) {
            continue;
         }

         float speed = stack.getDestroySpeed(state);
         if (speed > bestSpeed) {
            bestSpeed = speed;
            bestSlot = i;
         }
      }

      if (bestSlot == -1 || bestSlot == mc.player.inventory.currentItem) {
         return;
      }

      if (this.restore.getValue() && this.previousSlot == -1) {
         this.previousSlot = mc.player.inventory.currentItem;
      }

      this.switchTo(bestSlot);
   }

   @Override
   protected void onDisable() {
      if (this.restore.getValue() && this.previousSlot != -1 && mc.player != null) {
         this.switchTo(this.previousSlot);
      }
      this.previousSlot = -1;
   }

   private void switchTo(int slot) {
      if (this.packetSwitch.getValue()) {
         mc.player.connection.sendPacket(new CPacketHeldItemChange(slot));
      }
      mc.player.inventory.currentItem = slot;
      mc.playerController.updateController();
   }
}
