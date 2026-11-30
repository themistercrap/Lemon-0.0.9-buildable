package com.lemonclient.client.module.modules.combat;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.ReachDistanceEvent;
import com.lemonclient.api.setting.values.DoubleSetting;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "Reach", category = Category.Combat)
public class Reach extends Module {
   DoubleSetting distance = this.registerDouble("Distance", 4.5, 3.0, 12.0);

   @EventHandler
   private final Listener<ReachDistanceEvent> reachListener = new Listener<>(event -> event.setDistance(this.distance.getValue().floatValue()));
}
