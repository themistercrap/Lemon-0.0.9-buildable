package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.IntegerSetting;
import net.minecraft.entity.player.EntityPlayer;

@Module.Declaration(name = "Avoid", category = Category.Misc)
public class Avoid extends Module {
   IntegerSetting players = this.registerInteger("Players", 1, 1, 20);

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null) {
         return;
      }
      int nearby = 0;
      for (EntityPlayer player : mc.world.playerEntities) {
         if (player != mc.player && mc.player.getDistance(player) < 32.0) {
            nearby++;
         }
      }
      if (nearby >= this.players.getValue()) {
         this.setDisabledMessage("Too many nearby players");
         this.disable();
      }
   }
}
