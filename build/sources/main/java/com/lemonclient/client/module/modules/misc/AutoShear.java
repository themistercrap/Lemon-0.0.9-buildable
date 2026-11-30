package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;

@Module.Declaration(name = "AutoShear", category = Category.Misc)
public class AutoShear extends Module {
   DoubleSetting range = this.registerDouble("Range", 4.0, 1.0, 10.0);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.player.getHeldItemMainhand().getItem() != Items.SHEARS) {
         return;
      }
      for (Entity entity : mc.world.loadedEntityList) {
         if (entity instanceof EntitySheep && !((EntitySheep) entity).getSheared() && mc.player.getDistance(entity) <= this.range.getValue()) {
            mc.playerController.interactWithEntity(mc.player, entity, EnumHand.MAIN_HAND);
            return;
         }
      }
   }
}
