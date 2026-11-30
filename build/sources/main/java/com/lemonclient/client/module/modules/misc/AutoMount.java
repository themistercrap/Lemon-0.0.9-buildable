package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.DoubleSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.EnumHand;

@Module.Declaration(name = "AutoMount", category = Category.Misc)
public class AutoMount extends Module {
   DoubleSetting range = this.registerDouble("Range", 4.0, 1.0, 10.0);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.player.isRiding()) {
         return;
      }
      for (Entity entity : mc.world.loadedEntityList) {
         if (entity == null || mc.player.getDistance(entity) > this.range.getValue()) {
            continue;
         }
         if (entity instanceof EntityBoat || entity instanceof EntityMinecart || entity instanceof EntityHorse) {
            mc.playerController.interactWithEntity(mc.player, entity, EnumHand.MAIN_HAND);
            return;
         }
      }
   }
}
