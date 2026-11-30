package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.InputUpdateEvent;

@Module.Declaration(name = "Safewalk", category = Category.Movement)
public class Safewalk extends Module {
   @EventHandler
   private final Listener<InputUpdateEvent> inputListener = new Listener<>(event -> {
      if (mc.player == null || mc.world == null || event.getMovementInput().moveForward <= 0.0F) {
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
         event.getMovementInput().moveForward = 0.0F;
      }
   });
}
