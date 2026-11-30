package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.StringSetting;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;

@Module.Declaration(name = "InventoryCleaner", category = Category.Misc)
public class InventoryCleaner extends Module {
   StringSetting filter = this.registerString("Filter", "dirt,cobblestone,gravel");

   @Override
   public void onTick() {
      if (mc.player == null || this.filter.getValue() == null) {
         return;
      }
      for (int i = 9; i < 36; i++) {
         ItemStack stack = mc.player.inventoryContainer.getSlot(i).getStack();
         if (stack.isEmpty()) {
            continue;
         }
         String name = stack.getItem().getRegistryName().getPath().toLowerCase();
         for (String key : this.filter.getValue().split(",")) {
            if (!key.trim().isEmpty() && name.contains(key.trim().toLowerCase())) {
               mc.playerController.windowClick(mc.player.inventoryContainer.windowId, i, 1, ClickType.THROW, mc.player);
               return;
            }
         }
      }
   }
}
