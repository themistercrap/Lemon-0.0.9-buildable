package com.lemonclient.client.module.modules.misc;

import com.lemonclient.api.setting.values.BooleanSetting;
import com.lemonclient.api.setting.values.DoubleSetting;
import com.lemonclient.api.setting.values.IntegerSetting;
import com.lemonclient.api.util.misc.Timer;
import com.lemonclient.api.util.world.BlockUtil;
import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

@Module.Declaration(name = "AirPlace", category = Category.Misc)
public class AirPlace extends Module {
   BooleanSetting rotate = this.registerBoolean("Rotate", true);
   BooleanSetting swing = this.registerBoolean("Swing", true);
   DoubleSetting distance = this.registerDouble("Distance", 3.0, 1.0, 6.0);
   IntegerSetting delay = this.registerInteger("Delay", 100, 0, 1000);

   private final Timer timer = new Timer();

   @Override
   public void onTick() {
      if (mc.player == null || mc.world == null || !mc.gameSettings.keyBindUseItem.isKeyDown()) {
         return;
      }

      ItemStack stack = mc.player.getHeldItemMainhand();
      if (stack.isEmpty() || !(stack.getItem() instanceof ItemBlock)) {
         return;
      }

      if (!this.timer.hasReached(this.delay.getValue())) {
         return;
      }

      Vec3d look = mc.player.getLookVec();
      Vec3d eyes = mc.player.getPositionEyes(1.0F);
      BlockPos pos = new BlockPos(
         eyes.x + look.x * this.distance.getValue(),
         eyes.y + look.y * this.distance.getValue(),
         eyes.z + look.z * this.distance.getValue()
      );

      if (!BlockUtil.canReplace(pos)) {
         return;
      }

      BlockUtil.placeBlock(pos, this.rotate.getValue(), true, false, false, this.swing.getValue());
      this.timer.reset();
   }
}
