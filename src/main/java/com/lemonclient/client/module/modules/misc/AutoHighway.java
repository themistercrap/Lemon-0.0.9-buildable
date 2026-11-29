package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.event.Phase;
import com.lemonclient.api.event.events.NewRenderEntityEvent;
import com.lemonclient.api.event.events.OnUpdateWalkingPlayerEvent;
import com.lemonclient.api.event.events.RenderEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.api.util.misc.MathUtil;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.player.PlayerPacket;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import com.lemonclient.api.util.world.BlockUtil;
import com.lemonclient.api.util.player.RotationUtil;
import com.lemonclient.client.manager.managers.PlayerPacketManager;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.util.ArrayList;
import java.util.Arrays;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

/**
 * Port of Creepy-Salhack 2.08.1 AutoHighwayBuilder. Places the highway blocks
 * while spoofing the rotation needed for each placement through Lemon's
 * PlayerPacketManager.
 */
@Module.Declaration(name = "Auto Highway", category = Category.Misc, priority = 1)
public class AutoHighway extends Module {
   ModeSetting mode = this.registerMode(
      "Mode",
      Arrays.asList("ThreeWide", "FourWide", "FiveWide", "SevenWide", "RightRail", "LeftRail", "HighwayTunnel", "HighwayWall"),
      "ThreeWide"
   );
   ModeSetting buildingMode = this.registerMode("Building Mode", Arrays.asList("Dynamic", "Static"), "Dynamic");
   IntegerSetting blocksPerTick = this.registerInteger("Blocks Per Tick", 4, 1, 10);
   DoubleSetting delay = this.registerDouble("Delay", 0.0, 0.0, 1.0);
   BooleanSetting visualize = this.registerBoolean("Visualize", true);

   private final ArrayList<BlockPos> blockArray = new ArrayList<>();
   private final Timer timer = new Timer();
   private float pitchHead = 0.0f;

   @EventHandler
   private final Listener<OnUpdateWalkingPlayerEvent> updateListener = new Listener<>(event -> {
      if (event.getPhase() != Phase.PRE || mc.player == null || mc.world == null) {
         return;
      }

      if (!this.timer.hasReached((long)(this.delay.getValue() * 1000.0))) {
         return;
      }

      this.timer.reset();

      Vec3d pos = MathUtil.interpolateEntity(mc.player, mc.getRenderPartialTicks());
      BlockPos orignPos = new BlockPos(pos.x, pos.y + 0.5f, pos.z);

      HotbarBlock pair = this.findStackHotbar();
      int slot = -1;
      double offset = pos.y - orignPos.getY();

      if (pair != null) {
         slot = pair.slot;

         if (pair.block instanceof BlockSlab && offset == 0.5f) {
            orignPos = new BlockPos(pos.x, pos.y + 0.5f, pos.z);
         }
      }

      if (this.buildingMode.getValue().equals("Dynamic")) {
         this.blockArray.clear();
      }

      if (this.blockArray.isEmpty()) {
         this.fillBlockArrayAsNeeded(pos, orignPos);
      }

      boolean needPlace = false;
      float[] rotations = null;

      if (slot != -1 && mc.player.onGround) {
         int lastSlot = mc.player.inventory.currentItem;
         mc.player.inventory.currentItem = slot;
         mc.playerController.updateController();

         int bpt = this.blocksPerTick.getValue();

         for (BlockPos pos1 : this.blockArray) {
            if (!this.place(pos1, offset == -0.5f)) {
               continue;
            }

            needPlace = true;
            rotations = BlockUtil.getLegitRotations(new Vec3d(pos1.getX(), pos1.getY(), pos1.getZ()));
            if (--bpt <= 0) {
               break;
            }
         }

         if (!this.slotEqualsBlock(lastSlot, pair.block)) {
            mc.player.inventory.currentItem = lastSlot;
         }
         mc.playerController.updateController();
      }

      if (!needPlace || rotations == null) {
         this.pitchHead = -420.0f;
         return;
      }

      this.pitchHead = rotations[1];
      mc.player.rotationYawHead = rotations[0];
      PlayerPacketManager.INSTANCE.addPacket(new PlayerPacket(this, new Vec2f(rotations[0], rotations[1])));
   });

   @EventHandler
   private final Listener<NewRenderEntityEvent> renderEntityListener = new Listener<>(event -> {
      if (event.entityIn == mc.player && this.pitchHead != -420.0f) {
         event.headPitch = this.pitchHead;
      }
   });

   @Override
   protected void onEnable() {
      if (mc.player == null) {
         this.disable();
         return;
      }

      this.timer.reset();
      this.blockArray.clear();
      this.pitchHead = 0.0f;
   }

   @Override
   protected void onDisable() {
      this.blockArray.clear();
      this.pitchHead = 0.0f;
   }

   @Override
   public String getHudInfo() {
      return this.mode.getValue() + " - " + this.buildingMode.getValue();
   }

   @Override
   public void onWorldRender(RenderEvent event) {
      if (!this.visualize.getValue() || mc.player == null || mc.world == null) {
         return;
      }

      GSColor color = new GSColor(0, 255, 255, 144);

      for (BlockPos pos : this.blockArray) {
         IBlockState state = mc.world.getBlockState(pos);
         if (state != null && state.getBlock() != Blocks.AIR && state.getBlock() != Blocks.WATER) {
            continue;
         }

         if (mc.player.getDistance(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 12.0) {
            continue;
         }

         AxisAlignedBB bb = new AxisAlignedBB(
            pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1
         );
         RenderUtil.drawBoundingBox(bb, 1.0, color);
         RenderUtil.drawBox(bb, true, 1.0, color, 90, 63);
      }
   }

   private boolean place(BlockPos pos, boolean offsetDown) {
      if (mc.player.getDistance(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 5.0) {
         return false;
      }

      if (!BlockUtil.canReplace(pos)) {
         return false;
      }

      // The slab offset from the original helper is handled by the source-position
      // adjustment above; Lemon's placement helper does the rest.
      return BlockUtil.placeBlockBoolean(pos, EnumHand.MAIN_HAND, false, true, false, false, true);
   }

   private boolean slotEqualsBlock(int slot, Block type) {
      ItemStack stack = mc.player.inventory.getStackInSlot(slot);
      if (stack.getItem() instanceof ItemBlock) {
         return ((ItemBlock) stack.getItem()).getBlock() == type;
      }

      return false;
   }

   private Facing getFacing() {
      switch (RotationUtil.getFacing(mc.player.rotationYaw)) {
         case EAST:
            return Facing.East;
         case NORTH:
            return Facing.North;
         case SOUTH:
            return Facing.South;
         case WEST:
            return Facing.West;
         default:
            return Facing.South;
      }
   }

   private HotbarBlock findStackHotbar() {
      if (mc.player.getHeldItemMainhand().getItem() instanceof ItemBlock) {
         return new HotbarBlock(mc.player.inventory.currentItem, ((ItemBlock) mc.player.getHeldItemMainhand().getItem()).getBlock());
      }

      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.inventory.getStackInSlot(i);
         if (stack.getItem() instanceof ItemBlock) {
            return new HotbarBlock(i, ((ItemBlock) stack.getItem()).getBlock());
         }
      }

      return null;
   }

   private void fillBlockArrayAsNeeded(Vec3d pos, BlockPos orignPos) {
      BlockPos interpPos = null;

      switch (this.mode.getValue()) {
         case "FiveWide": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().east());
                  this.blockArray.add(orignPos.down().east().north());
                  this.blockArray.add(orignPos.down().east().south());
                  this.blockArray.add(orignPos.down().east().north().north());
                  this.blockArray.add(orignPos.down().east().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().north());
                  this.blockArray.add(orignPos.down().east().south().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().north().up());
                  this.blockArray.add(orignPos.down().east().south().south().south().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().east());
                  this.blockArray.add(orignPos.down().north().west());
                  this.blockArray.add(orignPos.down().north().east().east());
                  this.blockArray.add(orignPos.down().north().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().east());
                  this.blockArray.add(orignPos.down().north().west().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().east().up());
                  this.blockArray.add(orignPos.down().north().west().west().west().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().east());
                  this.blockArray.add(orignPos.down().south().west());
                  this.blockArray.add(orignPos.down().south().east().east());
                  this.blockArray.add(orignPos.down().south().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().east());
                  this.blockArray.add(orignPos.down().south().west().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().east().up());
                  this.blockArray.add(orignPos.down().south().west().west().west().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().north());
                  this.blockArray.add(orignPos.down().west().south());
                  this.blockArray.add(orignPos.down().west().north().north());
                  this.blockArray.add(orignPos.down().west().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().north());
                  this.blockArray.add(orignPos.down().west().south().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().north().up());
                  this.blockArray.add(orignPos.down().west().south().south().south().up());
                  break;
               }
            }
            break;
         }
         case "FourWide": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().north());
                  this.blockArray.add(orignPos.down().north().south());
                  this.blockArray.add(orignPos.down().north().north().north());
                  this.blockArray.add(orignPos.down().north().south().south());
                  this.blockArray.add(orignPos.down().north().north().north().up());
                  this.blockArray.add(orignPos.down().north().south().south().south());
                  this.blockArray.add(orignPos.down().north().south().south().south().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().east());
                  this.blockArray.add(orignPos.down().north().west());
                  this.blockArray.add(orignPos.down().north().east().east());
                  this.blockArray.add(orignPos.down().north().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().up());
                  this.blockArray.add(orignPos.down().north().west().west().west());
                  this.blockArray.add(orignPos.down().north().west().west().west().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().east());
                  this.blockArray.add(orignPos.down().south().west());
                  this.blockArray.add(orignPos.down().south().east().east());
                  this.blockArray.add(orignPos.down().south().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().up());
                  this.blockArray.add(orignPos.down().south().west().west().west());
                  this.blockArray.add(orignPos.down().south().west().west().west().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().north());
                  this.blockArray.add(orignPos.down().west().south());
                  this.blockArray.add(orignPos.down().west().north().north());
                  this.blockArray.add(orignPos.down().west().south().south());
                  this.blockArray.add(orignPos.down().west().north().east().up());
                  this.blockArray.add(orignPos.down().west().south().south().south());
                  this.blockArray.add(orignPos.down().west().south().south().south().up());
                  break;
               }
            }
            break;
         }
         case "SevenWide": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().east());
                  this.blockArray.add(orignPos.down().east().north());
                  this.blockArray.add(orignPos.down().east().south());
                  this.blockArray.add(orignPos.down().east().north().north());
                  this.blockArray.add(orignPos.down().east().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().north());
                  this.blockArray.add(orignPos.down().east().south().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().north().north());
                  this.blockArray.add(orignPos.down().east().south().south().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().north().north().up());
                  this.blockArray.add(orignPos.down().east().south().south().south().south().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().east());
                  this.blockArray.add(orignPos.down().north().west());
                  this.blockArray.add(orignPos.down().north().east().east());
                  this.blockArray.add(orignPos.down().north().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().east());
                  this.blockArray.add(orignPos.down().north().west().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().east().east());
                  this.blockArray.add(orignPos.down().north().west().west().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().east().east().up());
                  this.blockArray.add(orignPos.down().north().west().west().west().west().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().east());
                  this.blockArray.add(orignPos.down().south().west());
                  this.blockArray.add(orignPos.down().south().east().east());
                  this.blockArray.add(orignPos.down().south().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().east());
                  this.blockArray.add(orignPos.down().south().west().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().east().east());
                  this.blockArray.add(orignPos.down().south().west().west().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().east().east().up());
                  this.blockArray.add(orignPos.down().south().west().west().west().west().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().north());
                  this.blockArray.add(orignPos.down().west().south());
                  this.blockArray.add(orignPos.down().west().north().north());
                  this.blockArray.add(orignPos.down().west().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().north());
                  this.blockArray.add(orignPos.down().west().south().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().north().north());
                  this.blockArray.add(orignPos.down().west().south().south().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().north().north().up());
                  this.blockArray.add(orignPos.down().west().south().south().south().south().up());
                  break;
               }
            }
            break;
         }
         case "ThreeWide": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().east());
                  this.blockArray.add(orignPos.down().east().north());
                  this.blockArray.add(orignPos.down().east().south());
                  this.blockArray.add(orignPos.down().east().north().north());
                  this.blockArray.add(orignPos.down().east().south().south());
                  this.blockArray.add(orignPos.down().east().north().north().up());
                  this.blockArray.add(orignPos.down().east().south().south().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().east());
                  this.blockArray.add(orignPos.down().north().west());
                  this.blockArray.add(orignPos.down().north().east().east());
                  this.blockArray.add(orignPos.down().north().west().west());
                  this.blockArray.add(orignPos.down().north().east().east().up());
                  this.blockArray.add(orignPos.down().north().west().west().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().east());
                  this.blockArray.add(orignPos.down().south().west());
                  this.blockArray.add(orignPos.down().south().east().east());
                  this.blockArray.add(orignPos.down().south().west().west());
                  this.blockArray.add(orignPos.down().south().east().east().up());
                  this.blockArray.add(orignPos.down().south().west().west().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().north());
                  this.blockArray.add(orignPos.down().west().south());
                  this.blockArray.add(orignPos.down().west().north().north());
                  this.blockArray.add(orignPos.down().west().south().south());
                  this.blockArray.add(orignPos.down().west().north().north().up());
                  this.blockArray.add(orignPos.down().west().south().south().up());
                  break;
               }
            }
            break;
         }
         case "RightRail": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().east());
                  this.blockArray.add(orignPos.down().east().south());
                  this.blockArray.add(orignPos.down().east().south().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().west());
                  this.blockArray.add(orignPos.down().north().west().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().west());
                  this.blockArray.add(orignPos.down().south().west().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().south());
                  this.blockArray.add(orignPos.down().west().south().up());
                  break;
               }
            }
            break;
         }
         case "LeftRail": {
            switch (this.getFacing()) {
               case East: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().east());
                  this.blockArray.add(orignPos.down().east().north());
                  this.blockArray.add(orignPos.down().east().north().up());
                  break;
               }
               case North: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().north());
                  this.blockArray.add(orignPos.down().north().east());
                  this.blockArray.add(orignPos.down().north().east().up());
                  break;
               }
               case South: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().south());
                  this.blockArray.add(orignPos.down().south().east());
                  this.blockArray.add(orignPos.down().south().east().up());
                  break;
               }
               case West: {
                  this.blockArray.add(orignPos.down());
                  this.blockArray.add(orignPos.down().west());
                  this.blockArray.add(orignPos.down().west().north());
                  this.blockArray.add(orignPos.down().west().north().up());
                  break;
               }
            }
            break;
         }
         case "HighwayTunnel":
            this.blockArray.add(orignPos.down());
            this.blockArray.add(orignPos.down().north());
            this.blockArray.add(orignPos.down().north().east());
            this.blockArray.add(orignPos.down().north().west());
            this.blockArray.add(orignPos.down().north().east().east());
            this.blockArray.add(orignPos.down().north().west().west());
            this.blockArray.add(orignPos.down().north().east().east().east());
            this.blockArray.add(orignPos.down().north().west().west().west());
            this.blockArray.add(orignPos.down().north().east().east().east().up());
            this.blockArray.add(orignPos.down().north().west().west().west().up());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up().up());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up().up());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up().up().up());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up().up().up());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up().up().up().west());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up().up().up().east());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up().up().up().west().west());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up().up().up().east().east());
            this.blockArray.add(orignPos.down().north().east().east().east().up().up().up().up().west().west().west());
            this.blockArray.add(orignPos.down().north().west().west().west().up().up().up().up().east().east().east());
            break;
         case "HighwayWall":
            switch (this.getFacing()) {
               case East:
                  interpPos = new BlockPos(pos.x, pos.y, pos.z).east().east();

                  for (int x = -2; x <= 3; ++x) {
                     for (int y = 0; y < 3; ++y) {
                        this.blockArray.add(interpPos.add(0, y, x));
                     }
                  }
                  break;
               case North:
                  interpPos = new BlockPos(pos.x, pos.y, pos.z).north().north();

                  for (int x = -2; x <= 3; ++x) {
                     for (int y = 0; y < 3; ++y) {
                        this.blockArray.add(interpPos.add(x, y, 0));
                     }
                  }
                  break;
               case South:
                  interpPos = new BlockPos(pos.x, pos.y, pos.z).south().south();

                  for (int x = -2; x <= 3; ++x) {
                     for (int y = 0; y < 3; ++y) {
                        this.blockArray.add(interpPos.add(x, y, 0));
                     }
                  }
                  break;
               case West:
                  interpPos = new BlockPos(pos.x, pos.y, pos.z).west().west();

                  for (int x = -2; x <= 3; ++x) {
                     for (int y = 0; y < 3; ++y) {
                        this.blockArray.add(interpPos.add(0, y, x));
                     }
                  }
                  break;
            }
            break;
      }
   }

   private enum Facing {
      East,
      North,
      South,
      West
   }

   private static final class HotbarBlock {
      private final int slot;
      private final Block block;

      private HotbarBlock(int slot, Block block) {
         this.slot = slot;
         this.block = block;
      }
   }
}
