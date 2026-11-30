package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Parkour", category = Category.Movement)
public class Parkour extends Module {
   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || !mc.player.onGround || mc.player.isSneaking()) {
         return;
      }

      if (mc.player.movementInput.moveForward <= 0.0F) {
         return;
      }

      float yaw = mc.player.rotationYaw * 0.017453292F;
      BlockPos front = new BlockPos(
         mc.player.posX - Math.sin(yaw),
         mc.player.posY,
         mc.player.posZ + Math.cos(yaw)
      );

      if (mc.world.getBlockState(front).getMaterial().isReplaceable()
         && mc.world.getBlockState(front.down()).getMaterial().isReplaceable()) {
         mc.player.jump();
      }
   }
}
