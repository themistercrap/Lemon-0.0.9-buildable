package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import net.minecraft.item.ItemStack;

@Module.Declaration(name = "RainbowEnchant", category = Category.Render)
public class RainbowEnchant extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.player == null) {
         return;
      }
      ItemStack stack = mc.player.getHeldItemMainhand();
      if (stack.isEmpty() || !stack.isItemEnchanted()) {
         return;
      }
      int color = java.awt.Color.HSBtoRGB((System.currentTimeMillis() % 2000L) / 2000.0F, 1.0F, 1.0F);
      mc.fontRenderer.drawStringWithShadow("ENCHANTED", 4, (int) event.getScreenHeight() - 32, color);
   }
}
