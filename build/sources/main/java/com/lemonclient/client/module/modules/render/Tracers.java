package com.lemonclient.client.module.modules.render;

import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "Tracers", category = Category.Render)
public class Tracers extends Module {
   BooleanSetting players = this.registerBoolean("Players", true);
   BooleanSetting mobs = this.registerBoolean("Mobs", false);
   DoubleSetting range = this.registerDouble("Range", 64.0, 5.0, 256.0);
   IntegerSetting width = this.registerInteger("Width", 2, 1, 10);
   IntegerSetting alpha = this.registerInteger("Alpha", 255, 0, 255);
   ColorSetting playerColor = this.registerColor("Player Color", new GSColor(0, 255, 255, 255));
   ColorSetting mobColor = this.registerColor("Mob Color", new GSColor(255, 60, 60, 255));

   @Override
   public void onWorldRender(RenderEvent event) {
      if (mc.player == null || mc.world == null || mc.world.loadedEntityList == null) {
         return;
      }

      Vec3d eyes = new Vec3d(mc.player.posX, mc.player.posY + mc.player.getEyeHeight(), mc.player.posZ);

      RenderUtil.prepareGL();
      try {
         for (Entity entity : mc.world.loadedEntityList) {
            if (entity == null || entity == mc.player || entity.isDead || mc.player.getDistance(entity) > this.range.getValue()) {
               continue;
            }

            GSColor base;
            if (entity instanceof EntityPlayer) {
               if (!this.players.getValue()) {
                  continue;
               }
               base = this.playerColor.getValue();
            } else if (entity instanceof EntityLivingBase) {
               if (!this.mobs.getValue()) {
                  continue;
               }
               base = this.mobColor.getValue();
            } else {
               continue;
            }

            Vec3d target = RenderUtil.getInterpolatedPos(entity, event.getPartialTicks(), false)
               .add(new Vec3d(0.0, entity.height * 0.5, 0.0));
            GSColor color = new GSColor(base, this.alpha.getValue());
            RenderUtil.drawLine(
               eyes.x,
               eyes.y,
               eyes.z,
               target.x,
               target.y,
               target.z,
               color,
               this.width.getValue().floatValue()
            );
         }
      } finally {
         RenderUtil.releaseGL();
      }
   }
}
