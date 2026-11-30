package com.lemonclient.client.module.modules.misc;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import com.lemonclient.api.util.misc.MessageBus;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.text.ChatType;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;

@Module.Declaration(name = "AutoAccept", category = Category.Misc)
public class AutoAccept extends Module {
   private static final Pattern REQUEST = Pattern.compile("([A-Za-z0-9_]+) has sent you a friend request");

   @EventHandler
   private final Listener<ClientChatReceivedEvent> chatListener = new Listener<>(event -> {
      if (event.getType() != ChatType.CHAT || mc.player == null) {
         return;
      }
      Matcher matcher = REQUEST.matcher(event.getMessage().getUnformattedText());
      if (matcher.find()) {
         MessageBus.sendServerMessage("/friend accept " + matcher.group(1));
      }
   });
}
