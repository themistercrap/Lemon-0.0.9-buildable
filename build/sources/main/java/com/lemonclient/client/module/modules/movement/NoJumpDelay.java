package com.lemonclient.client.module.modules.movement;

import com.lemonclient.client.module.Category;
import com.lemonclient.client.module.Module;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.entity.EntityLivingBase;

@Module.Declaration(name = "NoJumpDelay", category = Category.Movement)
public class NoJumpDelay extends Module {
   @Override
   public void onTick() {
      if (mc.player != null) {
         ReflectionHelper.setPrivateValue(EntityLivingBase.class, mc.player, 0, "jumpTicks");
      }
   }
}
