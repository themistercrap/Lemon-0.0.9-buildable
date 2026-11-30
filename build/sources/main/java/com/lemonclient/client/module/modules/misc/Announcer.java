package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PlayerJoinEvent;
import com.lemonclient.api.event.events.PlayerLeaveEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.text.TextComponentString;

@Module.Declaration(name = "Announcer", category = Category.Misc)
public class Announcer extends Module {
   BooleanSetting joins = this.registerBoolean("Joins", true);
   BooleanSetting leaves = this.registerBoolean("Leaves", true);

   @EventHandler
   private final Listener<PlayerJoinEvent> joinListener = new Listener<>(event -> {
      if (this.joins.getValue() && mc.player != null) {
         mc.player.sendMessage(new TextComponentString(event.getName() + " joined."));
      }
   });

   @EventHandler
   private final Listener<PlayerLeaveEvent> leaveListener = new Listener<>(event -> {
      if (this.leaves.getValue() && mc.player != null) {
         mc.player.sendMessage(new TextComponentString(event.getName() + " left."));
      }
   });
}
