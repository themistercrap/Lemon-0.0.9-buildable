package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.NewRenderEntityEvent;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "Entities", category = Category.Render)
public class Entities extends Module {
   @EventHandler
   private final Listener<NewRenderEntityEvent> renderListener = new Listener<>(NewRenderEntityEvent::cancel);
}
