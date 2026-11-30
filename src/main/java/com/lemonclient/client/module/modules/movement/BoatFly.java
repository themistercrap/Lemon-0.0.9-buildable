package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.network.play.client.CPacketSteerBoat;

@Module.Declaration(name = "BoatFly", category = Category.Movement)
public class BoatFly extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.2, 0.1, 5.0);
   DoubleSetting ascend = this.registerDouble("Ascend", 0.15, 0.0, 1.0);

   @Override
   public void onUpdate() {
      if (mc.player == null || !(mc.player.getLowestRidingEntity() instanceof EntityBoat)) {
         return;
      }

      EntityBoat boat = (EntityBoat) mc.player.getLowestRidingEntity();
      float yaw = mc.player.rotationYaw * 0.017453292F;
      double motion = this.speed.getValue();

      boat.motionX = -Math.sin(yaw) * motion;
      boat.motionZ = Math.cos(yaw) * motion;
      boat.motionY = mc.gameSettings.keyBindJump.isKeyDown() ? this.ascend.getValue() : 0.0D;
      boat.fallDistance = 0.0F;
      mc.player.connection.sendPacket(new CPacketSteerBoat(true, true));
   }
}
