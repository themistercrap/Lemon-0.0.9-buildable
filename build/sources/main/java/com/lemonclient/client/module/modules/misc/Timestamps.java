package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.setting.values.ModeSetting;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.client.event.ClientChatReceivedEvent;

@Module.Declaration(name = "Timestamps", category = Category.Misc)
public class Timestamps extends Module {
   ModeSetting format = this.registerMode("Format", Arrays.asList("HH:mm", "HH:mm:ss", "h:mm a"), "HH:mm");

   @EventHandler
   private final Listener<ClientChatReceivedEvent> chatListener = new Listener<>(event -> {
      String date = new SimpleDateFormat(this.format.getValue()).format(new Date());
      TextComponentString prefix = new TextComponentString("\u00a78[" + date + "\u00a78] ");
      event.setMessage(prefix.appendSibling(event.getMessage()));
   });
}
