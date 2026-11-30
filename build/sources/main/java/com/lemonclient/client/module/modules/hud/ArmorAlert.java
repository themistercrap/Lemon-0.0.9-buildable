package com.lemonclient.client.module.modules.hud;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "ArmorAlert", category = Category.HUD)
public class ArmorAlert extends Module {
   IntegerSetting threshold = this.registerInteger("Threshold", 20, 1, 100);
   private long lastWarning;

   @Override
   public void onTick() {
      if (mc.player == null || System.currentTimeMillis() - this.lastWarning < 5000L) {
         return;
      }
      for (ItemStack stack : mc.player.inventory.armorInventory) {
         if (stack.isEmpty() || stack.getItemDamage() == 0 || stack.getMaxDamage() == 0) {
            continue;
         }
         int percent = (stack.getMaxDamage() - stack.getItemDamage()) * 100 / stack.getMaxDamage();
         if (percent <= this.threshold.getValue()) {
            mc.player.sendMessage(new TextComponentString("Armor durability low: " + stack.getDisplayName()));
            this.lastWarning = System.currentTimeMillis();
            return;
         }
      }
   }
}
