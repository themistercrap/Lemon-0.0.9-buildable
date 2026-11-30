package com.lemonclient.client.module.modules.combat;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "AutoDisconnect", category = Category.Combat)
public class AutoDisconnect extends Module {
   IntegerSetting health = this.registerInteger("Health", 10, 1, 20);
   BooleanSetting totems = this.registerBoolean("Only No Totem", false);

   @Override
   public void onTick() {
      if (mc.player == null || mc.player.connection == null) {
         return;
      }

      if (mc.player.getHealth() > this.health.getValue()) {
         return;
      }

      if (this.totems.getValue() && mc.player.getHeldItemOffhand().getItem() == net.minecraft.init.Items.TOTEM_OF_UNDYING) {
         return;
      }

      mc.player.connection.getNetworkManager().closeChannel(new TextComponentString("AutoDisconnect"));
      this.disable();
   }
}
