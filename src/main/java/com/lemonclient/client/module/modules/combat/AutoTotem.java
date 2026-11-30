package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraft.inventory.ClickType;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

@Module.Declaration(name = "AutoTotem", category = Category.Combat)
public class AutoTotem extends Module {
   @Override
   public void onTick() {
      if (mc.player == null || mc.player.getHeldItemOffhand().getItem() == Items.TOTEM_OF_UNDYING) {
         return;
      }
      for (int i = 9; i < 36; i++) {
         ItemStack stack = mc.player.inventoryContainer.getSlot(i).getStack();
         if (!stack.isEmpty() && stack.getItem() == Items.TOTEM_OF_UNDYING) {
            mc.playerController.windowClick(mc.player.inventoryContainer.windowId, i, 0, ClickType.PICKUP, mc.player);
            mc.playerController.windowClick(mc.player.inventoryContainer.windowId, 45, 0, ClickType.PICKUP, mc.player);
            return;
         }
      }
   }
}
