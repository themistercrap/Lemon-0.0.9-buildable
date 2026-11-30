package com.lemonclient.client.module.modules.combat;

import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.Arrays;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraftforge.event.entity.player.AttackEntityEvent;

@Module.Declaration(name = "Criticals", category = Category.Combat)
public class Criticals extends Module {
   ModeSetting mode = this.registerMode("Mode", Arrays.asList("Packet", "Hop"), "Packet");

   @EventHandler
   private final Listener<AttackEntityEvent> attackListener = new Listener<>(event -> {
      if (mc.player == null || event.getEntityPlayer() != mc.player || !mc.player.onGround) {
         return;
      }

      if (this.mode.getValue().equals("Packet")) {
         double x = mc.player.posX;
         double y = mc.player.posY;
         double z = mc.player.posZ;
         mc.player.connection.sendPacket(new CPacketPlayer.Position(x, y + 0.0625D, z, false));
         mc.player.connection.sendPacket(new CPacketPlayer.Position(x, y, z, false));
      } else {
         mc.player.motionY = 0.1D;
         mc.player.onGround = false;
      }
   });
}
