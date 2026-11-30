package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.setting.values.StringSetting;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.util.text.ChatType;
import net.minecraftforge.client.event.ClientChatReceivedEvent;

@Module.Declaration(name = "AutoReply", category = Category.Misc)
public class AutoReply extends Module {
   private static final Pattern CHAT_PATTERN = Pattern.compile("<([^>]+)>\\s+(.*)");

   StringSetting keywords = this.registerString("Keywords", "");
   StringSetting response = this.registerString("Response", "I am away right now.");
   IntegerSetting delay = this.registerInteger("Delay", 5000, 0, 60000);

   private final Timer timer = new Timer();

   @EventHandler
   private final Listener<ClientChatReceivedEvent> chatListener = new Listener<>(event -> {
      if (mc.player == null || event.getType() != ChatType.CHAT) {
         return;
      }

      Matcher matcher = CHAT_PATTERN.matcher(event.getMessage().getUnformattedText());
      if (!matcher.matches()) {
         return;
      }

      String sender = matcher.group(1);
      String message = matcher.group(2);
      if (sender.equalsIgnoreCase(mc.player.getName()) || !this.matchesKeywords(message)) {
         return;
      }

      if (!this.timer.hasReached(this.delay.getValue())) {
         return;
      }

      MessageBus.sendServerMessage("/msg " + sender + " " + this.response.getValue());
      this.timer.reset();
   });

   private boolean matchesKeywords(String message) {
      String filter = this.keywords.getValue();
      if (filter == null || filter.trim().isEmpty()) {
         return true;
      }

      String lowerMessage = message.toLowerCase();
      for (String keyword : filter.split(",")) {
         String trimmed = keyword.trim().toLowerCase();
         if (!trimmed.isEmpty() && lowerMessage.contains(trimmed)) {
            return true;
         }
      }
      return false;
   }
}
