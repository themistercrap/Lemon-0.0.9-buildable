package com.lemonclient.client.module.modules.render;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.event.events.NewRenderEntityEvent;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.entity.player.EntityPlayer;

@Module.Declaration(name = "SourceRemover", category = Category.Render)
public class SourceRemover extends Module {
   @EventHandler
   private final Listener<NewRenderEntityEvent> renderListener = new Listener<>(event -> {
      if (event.entityIn instanceof EntityPlayer && event.entityIn != mc.player) {
         event.cancel();
      }
   });
}
