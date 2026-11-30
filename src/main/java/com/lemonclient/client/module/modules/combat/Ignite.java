package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;

@Module.Declaration(name = "Ignite", category = Category.Combat)
public class Ignite extends Module {
   DoubleSetting range = this.registerDouble("Range", 4.0, 1.0, 10.0);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.player.getHeldItemMainhand().getItem() != Items.FLINT_AND_STEEL) {
         return;
      }
      for (Entity entity : mc.world.loadedEntityList) {
         if (entity != mc.player && mc.player.getDistance(entity) <= this.range.getValue()) {
            mc.playerController.interactWithEntity(mc.player, entity, EnumHand.MAIN_HAND);
            return;
         }
      }
   }
}
