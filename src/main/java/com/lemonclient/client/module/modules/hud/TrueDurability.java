package com.lemonclient.client.module.modules.hud;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import net.minecraft.item.ItemStack;

@Module.Declaration(name = "TrueDurability", category = Category.HUD)
public class TrueDurability extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.player == null) {
         return;
      }
      ItemStack stack = mc.player.getHeldItemMainhand();
      if (stack.isEmpty() || !stack.isItemDamaged()) {
         return;
      }
      String text = (stack.getMaxDamage() - stack.getItemDamage()) + "/" + stack.getMaxDamage();
      mc.fontRenderer.drawStringWithShadow(text, 4, (int) event.getScreenHeight() - 32, 0xFFFFFF);
   }
}
