package com.lemonclient.client.module.modules.movement;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.util.math.BlockPos;

@Module.Declaration(name = "Jesus", category = Category.Movement)
public class Jesus extends Module {
   @EventHandler
   private final Listener<PacketEvent.Send> sendListener = new Listener<>(event -> {
      if (mc.player == null || mc.world == null || !(event.getPacket() instanceof CPacketPlayer)) {
         return;
      }

      CPacketPlayer packet = (CPacketPlayer) event.getPacket();
      if (!packet.moving || !mc.player.isInWater() || mc.player.isSneaking()) {
         return;
      }

      BlockPos pos = new BlockPos(mc.player.posX, mc.player.posY, mc.player.posZ);
      packet.y = pos.getY() + 0.9D;
      packet.onGround = false;
   });
}
