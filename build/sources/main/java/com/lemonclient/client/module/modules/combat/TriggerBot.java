package com.lemonclient.client.module.modules.combat;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;

@Module.Declaration(name = "TriggerBot", category = Category.Combat)
public class TriggerBot extends Module {
   BooleanSetting players = this.registerBoolean("Players", true);
   BooleanSetting mobs = this.registerBoolean("Mobs", false);
   DoubleSetting range = this.registerDouble("Range", 4.0, 1.0, 6.0);
   DoubleSetting delay = this.registerDouble("Delay", 0.1, 0.0, 1.0);

   private final Timer timer = new Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || mc.currentScreen != null) {
         return;
      }

      if (!this.timer.hasReached((long)(this.delay.getValue() * 1000.0))) {
         return;
      }

      if (mc.objectMouseOver == null || mc.objectMouseOver.typeOfHit != RayTraceResult.Type.ENTITY) {
         return;
      }

      Entity target = mc.objectMouseOver.entityHit;
      if (!(target instanceof EntityLivingBase) || target == mc.player) {
         return;
      }

      if (target instanceof EntityPlayer ? !this.players.getValue() : !this.mobs.getValue()) {
         return;
      }

      if (mc.player.getDistance(target) > this.range.getValue()) {
         return;
      }

      mc.playerController.attackEntity(mc.player, target);
      mc.player.swingArm(EnumHand.MAIN_HAND);
      this.timer.reset();
   }
}
