package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import net.minecraft.item.ItemStack;

@Module.Declaration(name = "ExtraTooltips", category = Category.Misc)
public class ExtraTooltips extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.player == null) {
         return;
      }
      ItemStack stack = mc.player.getHeldItemMainhand();
      if (stack.isEmpty()) {
         return;
      }
      String text = stack.getDisplayName();
      if (stack.isItemDamaged()) {
         text += " " + (stack.getMaxDamage() - stack.getItemDamage()) + "/" + stack.getMaxDamage();
      }
      mc.fontRenderer.drawStringWithShadow(text, 4, (int) event.getScreenHeight() - 20, 0xFFFFFF);
   }
}
