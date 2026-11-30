package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.EnumHand;

@Module.Declaration(name = "AutoTrader", category = Category.Misc)
public class AutoTrader extends Module {
   DoubleSetting range = this.registerDouble("Range", 4.0, 1.0, 10.0);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null) {
         return;
      }
      for (Entity entity : mc.world.loadedEntityList) {
         if (entity instanceof EntityVillager && mc.player.getDistance(entity) <= this.range.getValue()) {
            mc.playerController.interactWithEntity(mc.player, entity, EnumHand.MAIN_HAND);
            return;
         }
      }
   }
}
