package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.util.chat.Notification;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import com.lemonclient.mixin.mixins.accessor.AccessorGuiScreenHorseInventory;
import java.util.Comparator;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.AbstractChestHorse;
import net.minecraft.init.Items;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemShulkerBox;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import org.lwjgl.input.Keyboard;

/**
 * Port of Creepy-Salhack 2.08.1 AutoDuperModule (the SalC1 horse dupe).
 */
@Module.Declaration(name = "Auto Duper", category = Category.Misc)
public class AutoDuper extends Module {
   BooleanSetting shulkerOnly = this.registerBoolean("Shulker Only", true);
   BooleanSetting hitGround = this.registerBoolean("Ground", true);
   DoubleSetting delay = this.registerDouble("Delay", 1.0, 0.0, 10.0);

   private final Timer timer = new Timer();
   private boolean doDrop = false;
   private boolean doChest = false;
   private boolean doSneak = false;
   private boolean start = false;
   private boolean finished = false;
   private boolean grounded = false;
   private int itemsToDupe;
   private int itemsMoved;
   private int itemsDropped;

   @EventHandler
   private final Listener<EntityJoinWorldEvent> worldListener = new Listener<>(event -> {
      if (event.getEntity() == mc.player) {
         this.disable(); // toggle off if we get kicked for flying
      }
   });

   @Override
   protected void onEnable() {
      this.timer.reset();
      this.start = true;
   }

   @Override
   protected void onDisable() {
      this.doDrop = false;
      this.doChest = false;
      this.doSneak = false;
      this.start = false;
      this.finished = false;
      this.grounded = false;
      this.itemsToDupe = 0;
      this.itemsMoved = 0;
      this.itemsDropped = 0;
      this.timer.reset();
   }

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null) {
         return;
      }

      if (Keyboard.isKeyDown(Keyboard.KEY_ESCAPE)) {
         this.disable();
         return;
      }

      if (this.finished) {
         this.finished = false;
         this.itemsMoved = 0;
         this.itemsDropped = 0;
         this.start = true;
         return;
      }

      if (!this.timer.hasReached((long)(this.delay.getValue() * 100.0))) {
         return;
      }

      this.timer.reset();

      if (this.doSneak) {
         if (!mc.player.isSneaking()) { // if sneak failed
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.getKeyCode(), true);
            return;
         }

         KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.getKeyCode(), false); // stop sneaking on new tick
         this.doSneak = false;
         if (!this.hitGround.getValue()) {
            this.finished = true;
         } else {
            this.grounded = true;
         }
         return;
      }

      if (this.grounded && mc.player.onGround) { // helps with getting kicked for flying
         this.grounded = false;
         this.finished = true;
         return;
      }

      if (this.start) {
         this.itemsToDupe = 0;
         this.itemsMoved = 0;

         Entity entity = this.getClosestHorse();

         if (entity instanceof AbstractChestHorse) {
            AbstractChestHorse chestHorse = (AbstractChestHorse) entity;

            if (!chestHorse.hasChest()) {
               int slot = this.getChestInHotbar();

               if (slot != -1 && mc.player.inventory.currentItem != slot) {
                  mc.player.inventory.currentItem = slot;
                  mc.playerController.updateController();
                  mc.playerController.interactWithEntity(mc.player, chestHorse, EnumHand.MAIN_HAND);
               } else if (slot == -1) {
                  MessageBus.sendClientPrefixMessage("No chests in hotbar, toggling...", Notification.Type.WARNING);
                  this.disable();
                  return;
               } else {
                  mc.playerController.interactWithEntity(mc.player, chestHorse, EnumHand.MAIN_HAND);
               }
            }

            this.start = false;
            mc.playerController.interactWithEntity(mc.player, chestHorse, EnumHand.MAIN_HAND); // ride entity
            mc.player.sendHorseInventory();
            this.doChest = true;
         }
      }

      if (this.doChest && !(mc.currentScreen instanceof GuiScreenHorseInventory)) { // kicked off entity
         this.doChest = false;
         this.start = true;
         return;
      }

      if (mc.currentScreen instanceof GuiScreenHorseInventory) {
         GuiScreenHorseInventory chest = (GuiScreenHorseInventory) mc.currentScreen;
         IInventory horseInventory = ((AccessorGuiScreenHorseInventory) chest).getHorseInventory();

         this.itemsToDupe = this.getItemsToDupe(horseInventory);

         for (int i = 2; i < horseInventory.getSizeInventory() + 1; ++i) {
            ItemStack stack = horseInventory.getStackInSlot(i);

            if ((this.itemsToDupe == 0 || this.itemsMoved == horseInventory.getSizeInventory() - 2) && this.doChest) {
               break;
            } else if (this.itemsDropped >= this.itemsMoved && this.doDrop) {
               break;
            }

            if ((stack.isEmpty() || stack.getItem() == Items.AIR) && this.doChest) {
               this.handleStoring(chest.inventorySlots.windowId, horseInventory.getSizeInventory() - 9);
               this.itemsToDupe--;
               this.itemsMoved = this.getItemsInRidingEntity(horseInventory);
               return;
            } else if (this.doChest) {
               continue;
            }

            if (this.shulkerOnly.getValue() && !(stack.getItem() instanceof ItemShulkerBox)) {
               continue;
            }

            if (stack.isEmpty()) {
               continue;
            }

            if (this.doDrop) {
               if (this.canStore()) { // move to inventory first, then drop
                  mc.playerController.windowClick(mc.player.openContainer.windowId, i, 0, ClickType.QUICK_MOVE, mc.player);
               } else {
                  mc.playerController.windowClick(chest.inventorySlots.windowId, i, -999, ClickType.THROW, mc.player);
               }
               this.itemsDropped++;
               return;
            }
         }

         if (this.doChest) {
            this.doChest = false;
            this.doDupe();
            return;
         }

         if (this.doDrop) {
            this.doDrop = false;
            mc.player.closeScreen();
            KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.getKeyCode(), true); // sending sneak packet messes with your connection
            this.doSneak = true;
         }
      }
   }

   private Entity getClosestHorse() {
      return mc.world.loadedEntityList.stream()
         .filter(this::isValidEntity)
         .min(Comparator.comparing(entity -> mc.player.getDistance(entity)))
         .orElse(null);
   }

   private boolean isValidEntity(Entity entity) {
      if (entity instanceof AbstractChestHorse) {
         AbstractChestHorse chestHorse = (AbstractChestHorse) entity;
         return !chestHorse.isChild() && chestHorse.isTame();
      }

      return false;
   }

   private int getChestInHotbar() {
      for (int i = 0; i < 9; ++i) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (!stack.isEmpty() && stack.getItem() instanceof ItemBlock) {
            Block block = ((ItemBlock) stack.getItem()).getBlock();
            if (block instanceof BlockChest) {
               return i;
            }
         }
      }
      return -1;
   }

   private void handleStoring(int windowId, int slot) {
      for (int y = 9; y < mc.player.inventoryContainer.inventorySlots.size() - 1; ++y) {
         ItemStack invStack = mc.player.inventoryContainer.getSlot(y).getStack();

         if (invStack.isEmpty() || invStack.getItem() == Items.AIR) {
            continue;
         }

         if (!(invStack.getItem() instanceof ItemShulkerBox) && this.shulkerOnly.getValue()) {
            continue;
         }

         mc.playerController.windowClick(windowId, y + slot, 0, ClickType.QUICK_MOVE, mc.player);
         return;
      }
   }

   private void doDupe() {
      Entity entity = this.getClosestHorse();

      if (entity instanceof AbstractChestHorse) {
         mc.player.connection.sendPacket(new CPacketUseEntity(entity, EnumHand.MAIN_HAND, entity.getPositionVector()));
         this.doDrop = true;
      }
   }

   private int getItemsToDupe(IInventory horseInventory) {
      int i = 0;

      for (int y = 9; y < mc.player.inventoryContainer.inventorySlots.size() - 1; ++y) {
         ItemStack invStack = mc.player.inventoryContainer.getSlot(y).getStack();

         if (invStack.isEmpty() || invStack.getItem() == Items.AIR) {
            continue;
         }

         if (!(invStack.getItem() instanceof ItemShulkerBox) && this.shulkerOnly.getValue()) {
            continue;
         }

         i++;
      }

      if (i > horseInventory.getSizeInventory() - 1) {
         i = horseInventory.getSizeInventory() - 1;
      }

      return i;
   }

   private int getItemsInRidingEntity(IInventory horseInventory) {
      int i = 0;

      for (int i1 = 2; i1 < horseInventory.getSizeInventory() + 1; ++i1) {
         ItemStack itemStack = horseInventory.getStackInSlot(i1);
         if (itemStack.isEmpty() || itemStack.getItem() == Items.AIR) {
            continue;
         }
         i++;
      }
      return i;
   }

   private boolean canStore() {
      for (int y = 9; y < mc.player.inventoryContainer.inventorySlots.size() - 1; ++y) {
         ItemStack invStack = mc.player.inventoryContainer.getSlot(y).getStack();
         if (invStack.isEmpty() || invStack.getItem() == Items.AIR) {
            return true;
         }
      }
      return false;
   }
}
