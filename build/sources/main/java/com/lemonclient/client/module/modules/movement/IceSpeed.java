package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.event.events.PlayerMoveEvent;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "IceSpeed", category = Category.Movement)
public class IceSpeed extends Module {
   DoubleSetting speed = this.registerDouble("Speed", 1.5, 1.0, 3.0);

   @EventHandler
   private final Listener<PlayerMoveEvent> moveListener = new Listener<>(event -> {
      if (mc.player == null || mc.world == null || event.getType() != MoverType.SELF || !mc.player.onGround) {
         return;
      }

      BlockPos below = new BlockPos(mc.player.posX, mc.player.posY - 0.5D, mc.player.posZ);
      if (!(mc.world.getBlockState(below).getBlock() instanceof BlockIce)
         && !(mc.world.getBlockState(below).getBlock() instanceof BlockPackedIce)) {
         return;
      }

      event.setX(event.getX() * this.speed.getValue());
      event.setZ(event.getZ() * this.speed.getValue());
   });
}
