package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.network.play.server.SPacketSoundEffect;

@Module.Declaration(name = "AutoFish", category = Category.Misc)
public class AutoFish extends Module {
   IntegerSetting delay = this.registerInteger("Delay", 200, 50, 1000);

   private final Timer timer = new Timer();
   private boolean bite;
   private boolean reel;
   private boolean cast;

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (event.getPacket() instanceof SPacketSoundEffect
         && ((SPacketSoundEffect) event.getPacket()).getSound() == SoundEvents.ENTITY_BOBBER_SPLASH) {
         this.bite = true;
      }
   });

   @Override
   public void onTick() {
      if (mc.player == null || !(mc.player.getHeldItemMainhand().getItem() instanceof ItemFishingRod)) {
         this.release();
         return;
      }

      if (this.bite && !this.reel && !this.cast) {
         this.reel = true;
         this.bite = false;
         this.timer.reset();
      }

      if (!this.timer.hasReached(this.delay.getValue())) {
         return;
      }

      if (this.reel) {
         this.press();
         this.reel = false;
         this.cast = true;
         this.timer.reset();
      } else if (this.cast) {
         KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), false);
         this.press();
         this.cast = false;
         this.timer.reset();
      }
   }

   @Override
   protected void onDisable() {
      this.release();
   }

   private void press() {
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), true);
   }

   private void release() {
      if (mc.gameSettings == null) {
         return;
      }
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), false);
      this.bite = false;
      this.reel = false;
      this.cast = false;
   }
}
