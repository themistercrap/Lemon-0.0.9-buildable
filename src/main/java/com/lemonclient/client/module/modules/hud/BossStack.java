package com.lemonclient.client.module.modules.hud;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.Render2DEvent;
import net.minecraft.entity.EntityLiving;

@Module.Declaration(name = "BossStack", category = Category.HUD)
public class BossStack extends Module {
   @Override
   public void onRender2D(Render2DEvent event) {
      if (mc.world == null) {
         return;
      }
      int bosses = 0;
      for (Object entity : mc.world.loadedEntityList) {
         if (entity instanceof EntityLiving && ((EntityLiving) entity).isNonBoss()) {
            bosses++;
         }
      }
      mc.fontRenderer.drawStringWithShadow("Bosses: " + bosses, (float) (event.getScreenWidth() / 2.0 - 20), 20, 0xFFAA00);
   }
}
