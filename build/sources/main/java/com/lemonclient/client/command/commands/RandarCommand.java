package com.lemonclient.client.command.commands;

import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.client.command.Command;
import com.lemonclient.client.module.ModuleManager;
import com.lemonclient.client.module.modules.render.Randar;

@Command.Declaration(name = "Randar", syntax = "randar help | clear | getseed | setseed <seed>", alias = {"randar"})
public class RandarCommand extends Command {
   @Override
   public void onCommand(String command, String[] message, boolean none) {
      Randar randar = ModuleManager.getModule(Randar.class);
      if (randar == null) {
         MessageBus.sendCommandMessage("Randar is not loaded.", true);
         return;
      }

      if (message.length == 0 || message[0].equalsIgnoreCase("help")) {
         MessageBus.sendCommandMessage("-randar help - show this help", true);
         MessageBus.sendCommandMessage("-randar clear - clear the radar map", true);
         MessageBus.sendCommandMessage("-randar getseed - print the current world seed", true);
         MessageBus.sendCommandMessage("-randar setseed <seed> - set the world seed", true);
         return;
      }

      String action = message[0].toLowerCase();
      switch (action) {
         case "clear":
            randar.clearMap();
            MessageBus.sendCommandMessage("Randar map cleared.", true);
            break;
         case "getseed":
            MessageBus.sendCommandMessage("Randar seed: " + randar.getSeed(), true);
            break;
         case "setseed":
            if (message.length < 2 || !randar.setSeed(message[1])) {
               MessageBus.sendCommandMessage(this.getSyntax(), true);
            } else {
               MessageBus.sendCommandMessage("Randar seed set to " + randar.getSeed() + ".", true);
            }
            break;
         default:
            MessageBus.sendCommandMessage(this.getSyntax(), true);
            break;
      }
   }
}
