package com.lemonclient.client.module.modules.render;

import com.lemonclient.api.event.events.PacketEvent;
import com.lemonclient.api.event.events.Render2DEvent;
import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.ColorSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.setting.values.ModeSetting;
import com.lemonclient.api.setting.values.StringSetting;
import com.lemonclient.api.util.chat.Notification;
import com.lemonclient.api.util.misc.MessageBus;
import com.lemonclient.api.util.render.GSColor;
import com.lemonclient.api.util.render.RenderUtil;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import java.awt.Color;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import me.zero.alpine.listener.EventHandler;
import me.zero.alpine.listener.Listener;
import net.minecraft.network.play.server.SPacketSpawnObject;
import net.minecraft.util.text.TextFormatting;

@Module.Declaration(name = "Randar", category = Category.Render)
public class Randar extends Module {
   private static final long MASK_48 = 281474976710655L;
   private static final long RNG_MULTIPLIER = 25214903917L;
   private static final long RNG_ADDEND = 11L;
   private static final long BACKWARD_MULTIPLIER = 246154705703781L;
   private static final long BACKWARD_ADDEND = 107048004364969L;
   private static final long X_COEFFICIENT = 341873128712L;
   private static final long Z_COEFFICIENT_INVERSE = 211541297333629L;
   private static final long WOODLAND_SALT = 10387319L;
   private static final int REGION_LIMIT = 23440;
   private static final int MAX_SEED_STEPS = 5000;
   private static final int ITEM_DROP_TYPE = 2;
   private static final int ITEM_DROP_SPEED_Y = 1600;
   private static final int MAX_TRACKED_RANGES = 512;
   private static final int CROSSHAIR_THICKNESS = 5;

   private final StringSetting seed = this.registerString("Seed", "-1337");
   private final ModeSetting mapCorner = this.registerMode(
      "Map Corner", Arrays.asList("Top Left", "Top Right", "Bottom Left", "Bottom Right"), "Bottom Left"
   );
   private final IntegerSetting mapRange = this.registerInteger("Map Range", 10000, 1, 30000000);
   private final ColorSetting mapColor = this.registerColor("Color", new GSColor(255, 0, 0, 255));
   private final BooleanSetting heatmapMode = this.registerBoolean("Heatmap Mode", false);
   private final DoubleSetting heatmapMultiplier = this.registerDouble(
      "Heatmap Multiplier", 10000.0, 0.0, 1000000.0, () -> this.heatmapMode.getValue()
   );
   private final IntegerSetting mapSize = this.registerInteger("Size", 150, 1, 500);
   private final IntegerSetting smear = this.registerInteger("Smear", 1, 0, 10);
   private final BooleanSetting radarMode = this.registerBoolean("Radar Mode", true);
   private final BooleanSetting verbose = this.registerBoolean("Verbose", false);

   private final ConcurrentLinkedQueue<String> pendingMessages = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<PositionRange> pendingRanges = new ConcurrentLinkedQueue<>();
   private final List<PositionRange> positionRanges = new CopyOnWriteArrayList<>();
   private final ThreadPoolExecutor crackExecutor = new ThreadPoolExecutor(
      1,
      1,
      0L,
      TimeUnit.MILLISECONDS,
      new LinkedBlockingQueue<>(32),
      runnable -> {
         Thread thread = new Thread(runnable, "Randar Crack");
         thread.setDaemon(true);
         return thread;
      }
   );

   private volatile boolean crackingAllowed = true;

   @EventHandler
   private final Listener<PacketEvent.Receive> receiveListener = new Listener<>(event -> {
      if (!this.crackingAllowed || mc.world == null || !(event.getPacket() instanceof SPacketSpawnObject)) {
         return;
      }

      SPacketSpawnObject packet = (SPacketSpawnObject)event.getPacket();
      if (packet.getType() != ITEM_DROP_TYPE || packet.getSpeedY() != ITEM_DROP_SPEED_Y) {
         return;
      }

      final double dropX = packet.getX();
      final double dropY = packet.getY();
      final double dropZ = packet.getZ();
      final String worldSeed = this.seed.getText();
      final boolean verboseOutput = this.verbose.getValue();

      try {
         this.crackExecutor.execute(() -> this.crackItemDropCoordinate(dropX, dropY, dropZ, worldSeed, verboseOutput));
      } catch (Exception ignored) {
         // The crack queue is bounded so a burst of item packets cannot flood the client.
      }
   });

   @Override
   protected void onEnable() {
      this.crackingAllowed = true;
   }

   @Override
   protected void onDisable() {
      this.crackingAllowed = false;
      this.pendingMessages.clear();
   }

   @Override
   public void onTick() {
      this.flushMessages();
   }

   public void clearMap() {
      this.positionRanges.clear();
      this.pendingRanges.clear();
   }

   public String getSeed() {
      return this.seed.getText();
   }

   public boolean setSeed(String newSeed) {
      if (newSeed == null) {
         return false;
      }

      try {
         Long.parseLong(newSeed.trim());
      } catch (NumberFormatException ignored) {
         return false;
      }

      this.seed.setText(newSeed);
      this.seed.setValue(newSeed);
      return true;
   }

   @Override
   public void onRender2D(Render2DEvent event) {
      this.flushMessages();

      PositionRange range;
      while ((range = this.pendingRanges.poll()) != null) {
         if (this.positionRanges.size() >= MAX_TRACKED_RANGES) {
            this.positionRanges.remove(0);
         }
         this.positionRanges.add(range);
      }

      if (mc.player == null) {
         return;
      }

      final int width = this.mapSize.getValue();
      final int height = width;
      final int boxX;
      final int boxY;

      switch (this.mapCorner.getValue()) {
         case "Top Right":
            boxX = (int)event.getScreenWidth() - width;
            boxY = 0;
            break;
         case "Bottom Left":
            boxX = 0;
            boxY = (int)event.getScreenHeight() - height;
            break;
         case "Bottom Right":
            boxX = (int)event.getScreenWidth() - width;
            boxY = (int)event.getScreenHeight() - height;
            break;
         case "Top Left":
         default:
            boxX = 0;
            boxY = 0;
            break;
      }

      final int centerX = this.radarMode.getValue() ? (int)mc.player.posX : 0;
      final int centerZ = this.radarMode.getValue() ? (int)mc.player.posZ : 0;
      final int mapBound = this.mapRange.getValue();
      final int smear = this.smear.getValue();
      final long now = System.currentTimeMillis();
      final boolean heatmap = this.heatmapMode.getValue();
      final double brightness = this.heatmapMultiplier.getValue();
      final GSColor configuredColor = this.mapColor.getValue();

      RenderUtil.drawRect(boxX, boxY, width, height, new Color(0, 0, 0, 255));

      for (PositionRange positionRange : this.positionRanges) {
         int x = boxX + width / 2 + map(positionRange.startX - centerX, mapBound, width);
         int y = boxY + height / 2 + map(positionRange.startZ - centerZ, mapBound, height);
         int w = map(Math.abs(positionRange.endX - positionRange.startX), mapBound, width);
         int h = map(Math.abs(positionRange.endZ - positionRange.startZ), mapBound, height);

         int left = Math.max(boxX, x - smear);
         int top = Math.max(boxY, y - smear);
         int right = Math.min(boxX + width, x + w + smear);
         int bottom = Math.min(boxY + height, y + h + smear);

         if (left >= right || top >= bottom) {
            continue;
         }

         int alpha = 255;
         if (heatmap) {
            long ageSeconds = (now - positionRange.time) / 1000L;
            alpha = 256 - clamp((int)(ageSeconds * brightness), 0, 255);
         }
         alpha = clamp(alpha * configuredColor.getAlpha() / 255, 0, 255);

         Color color = new Color(configuredColor.getRed(), configuredColor.getGreen(), configuredColor.getBlue(), alpha);
         RenderUtil.drawRect(left, top, right - left, bottom - top, color);
      }

      RenderUtil.drawRect(
         boxX + (width + CROSSHAIR_THICKNESS) / 2,
         boxY,
         CROSSHAIR_THICKNESS,
         height,
         new Color(255, 255, 255, 64)
      );
      RenderUtil.drawRect(
         boxX,
         boxY + (height + CROSSHAIR_THICKNESS) / 2,
         width,
         CROSSHAIR_THICKNESS,
         new Color(255, 255, 255, 64)
      );
   }

   private void crackItemDropCoordinate(double dropX, double dropY, double dropZ, String worldSeedText, boolean verboseOutput) {
      if (!this.crackingAllowed) {
         return;
      }

      float spawnX = (float)(dropX - Math.floor(dropX) - 0.25D) * 2.0F;
      float spawnY = (float)(dropY - Math.floor(dropY) - 0.25D) * 2.0F;
      float spawnZ = (float)(dropZ - Math.floor(dropZ) - 0.25D) * 2.0F;

      if (spawnX <= 0.0F || spawnX >= 1.0F || spawnY <= 0.0F || spawnY >= 1.0F || spawnZ <= 0.0F || spawnZ >= 1.0F) {
         queueVerbose(
            verboseOutput,
            "[Randar] Skipping this item because its coordinates are out of bounds. This probably means that the item only "
               + "coincidentally looked like an item that was dropped from mining a block."
         );
         return;
      }

      int measurement1 = (int)(spawnX * (1 << 24));
      int measurement2 = (int)(spawnY * (1 << 24));
      int measurement3 = (int)(spawnZ * (1 << 24));

      long cubeCenterX = ((long)measurement1 << 24) + 8388608L;
      long cubeCenterY = ((long)measurement2 << 24) + 8388597L;
      long cubeCenterZ = ((long)measurement3 << 24) - 277355554490L;

      double basisCoeff0 = 9.555378710501827E-11 * cubeCenterX
         + -2.5481838861196593E-10 * cubeCenterY
         + 1.184083942007419E-10 * cubeCenterZ;
      double basisCoeff1 = -1.2602185961441137E-10 * cubeCenterX
         + 6.980727107475104E-11 * cubeCenterY
         + 1.5362999761237006E-10 * cubeCenterZ;
      double basisCoeff2 = -1.5485213111787743E-10 * cubeCenterX
         + -1.2997958265259513E-10 * cubeCenterY
         + -5.6285642813236336E-11 * cubeCenterZ;

      long locSeed = (Math.round(basisCoeff0) * 1270789291L
         + Math.round(basisCoeff1) * -2355713969L
         + Math.round(basisCoeff2) * -3756485696L) & MASK_48;
      long next = (locSeed * RNG_MULTIPLIER + RNG_ADDEND) & MASK_48;
      long nextNext = (next * RNG_MULTIPLIER + RNG_ADDEND) & MASK_48;

      if (((locSeed >> 24 ^ measurement1)
         | (next >> 24 ^ measurement2)
         | (nextNext >> 24 ^ measurement3)) != 0L) {
         queueVerbose(
            verboseOutput,
            "[Randar] Failed to crack the locSeed. This probably means that the item only coincidentally looked like an "
               + "item that was dropped from mining a block."
         );
         return;
      }

      long worldSeed;
      try {
         worldSeed = Long.parseLong(worldSeedText.trim());
      } catch (Exception ignored) {
         this.pendingMessages.add(TextFormatting.AQUA + "[Randar] Invalid world seed: " + worldSeedText);
         return;
      }

      long originalSeed = locSeed;
      long seedPart = (locSeed ^ RNG_MULTIPLIER) - worldSeed - WOODLAND_SALT;

      for (int step = 0; step < MAX_SEED_STEPS; step++) {
         if (!this.crackingAllowed || Thread.currentThread().isInterrupted()) {
            return;
         }

         for (int regionX = -REGION_LIMIT; regionX <= REGION_LIMIT; regionX++) {
            long regionZ = ((seedPart - regionX * X_COEFFICIENT) * Z_COEFFICIENT_INVERSE) << 16 >> 16;

            if (regionZ >= -REGION_LIMIT && regionZ <= REGION_LIMIT) {
               queueVerbose(
                  verboseOutput,
                  "[Randar] Item drop appeared at " + dropX + " " + dropY + " " + dropZ
               );
               queueVerbose(
                  verboseOutput,
                  "[Randar] RNG measurements are therefore " + measurement1 + " " + measurement2 + " " + measurement3
               );
               queueVerbose(verboseOutput, "[Randar] Internal locSeed was " + originalSeed);
               queueVerbose(
                  verboseOutput,
                  "[Randar] Found a woodland match at woodland region " + regionX + " " + regionZ
                     + " after " + step + " RNG steps"
               );

               int startX = (int)(regionX * 1280L - 128L);
               int startZ = (int)(regionZ * 1280L - 128L);
               int endX = (int)(regionX * 1280L + 1151L);
               int endZ = (int)(regionZ * 1280L + 1151L);

               this.pendingRanges.add(new PositionRange(startX, startZ, endX, endZ, System.currentTimeMillis()));
               this.pendingMessages.add(
                  TextFormatting.AQUA + "[Randar] Located someone between " + startX + "," + startZ
                     + " and " + endX + "," + endZ
               );
               return;
            }
         }

         locSeed = (locSeed * BACKWARD_MULTIPLIER + BACKWARD_ADDEND) & MASK_48;
         seedPart = (locSeed ^ RNG_MULTIPLIER) - worldSeed - WOODLAND_SALT;
      }

      queueVerbose(
         verboseOutput,
         "[Randar] Failed to crack. This probably means that your world seed is incorrect, or there were no chunk loads recently."
      );
   }

   private void flushMessages() {
      String message;
      while ((message = this.pendingMessages.poll()) != null) {
         MessageBus.sendClientPrefixMessage(message, Notification.Type.INFO);
      }
   }

   private void queueVerbose(boolean verboseOutput, String message) {
      if (verboseOutput) {
         this.pendingMessages.add(TextFormatting.AQUA + message);
      }
   }

   private static int clamp(int value, int min, int max) {
      return Math.max(min, Math.min(max, value));
   }

   private static int map(long value, int oldRange, int newRange) {
      return (int)Math.round((double)value / oldRange * newRange);
   }

   private static class PositionRange {
      private final int startX;
      private final int startZ;
      private final int endX;
      private final int endZ;
      private final long time;

      private PositionRange(int startX, int startZ, int endX, int endZ, long time) {
         this.startX = startX;
         this.startZ = startZ;
         this.endX = endX;
         this.endZ = endZ;
         this.time = time;
      }
   }
}
