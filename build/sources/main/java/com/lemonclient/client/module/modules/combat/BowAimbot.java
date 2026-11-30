package com.lemonclient.client.module.modules.combat;

import com.lemonclient.api.event.Phase;
import com.lemonclient.api.event.events.OnUpdateWalkingPlayerEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.player.PlayerPacket;
import com.lemonclient.api.util.player.RotationUtil;
import com.lemonclient.client.manager.managers.PlayerPacketManager;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.Comparator;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;

@Module.Declaration(name = "BowAimbot", category = Category.Combat)
public class BowAimbot extends Module {
   DoubleSetting range = this.registerDouble("Range", 100.0, 10.0, 200.0);

   @EventHandler
   private final Listener<OnUpdateWalkingPlayerEvent> updateListener = new Listener<>(event -> {
      if (event.getPhase() != Phase.PRE || mc.player == null || mc.world == null) {
         return;
      }

      if (!(mc.player.getHeldItemMainhand().getItem() instanceof ItemBow) || !mc.player.isHandActive()) {
         return;
      }

      EntityPlayer target = mc.world.playerEntities.stream()
         .filter(entity -> entity != mc.player && !entity.isDead)
         .filter(entity -> mc.player.getDistance(entity) <= this.range.getValue())
         .min(Comparator.comparing(entity -> mc.player.getDistance(entity)))
         .orElse(null);

      if (target != null) {
         PlayerPacketManager.INSTANCE.addPacket(new PlayerPacket(this, RotationUtil.getRotationTo(target.getEntityBoundingBox())));
      }
   });
}
