package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.PlayerMoveEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "TickShift", category = Category.Combat)
public class TickShift extends Module {
   IntegerSetting ticks = this.registerInteger("Ticks", 4, 2, 20);
   private int counter;

   @EventHandler
   private final Listener<PlayerMoveEvent> moveListener = new Listener<>(event -> {
      if (++this.counter >= this.ticks.getValue()) {
         this.counter = 0;
         event.cancel();
      }
   });
}
