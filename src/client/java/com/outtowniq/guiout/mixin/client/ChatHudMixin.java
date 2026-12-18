package com.outtowniq.guiout.mixin.client;

import com.outtowniq.guiout.config.GuioutConfig;
import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ChatHud.class)
public class ChatHudMixin {
 @ModifyArg(
   method = "render",
   at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"),
   index = 4
 )
 private int guiout$glassChatBackground(int color) {
  if (!GuioutConfig.INSTANCE.glassChat) return color;
  int alpha = (color >>> 24) & 0xFF;
  if (alpha == 0) return color;
  return (Math.min(alpha, 0x70) << 24) | 0x101828;
 }
}