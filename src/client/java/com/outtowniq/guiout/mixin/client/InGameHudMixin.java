package com.outtowniq.guiout.mixin.client;

import com.outtowniq.guiout.config.GuioutConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
@Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
private void guiout$renderCustomCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
int style = GuioutConfig.INSTANCE.crosshairStyle;
if (style <= 0) return;
 MinecraftClient client = MinecraftClient.getInstance();
 if (client.options.hudHidden || !client.options.getPerspective().isFirstPerson()) return;

 int cx = context.getScaledWindowWidth() / 2;
 int cy = context.getScaledWindowHeight() / 2;
 int color = 0xFFFFFFFF;

 int len = 3 + (style % 4);
 int gap = 1 + (style % 3);

 if (style % 5 != 0) {
  context.fill(cx - gap - len, cy, cx - gap, cy + 1, color);
  context.fill(cx + gap + 1, cy, cx + gap + 1 + len, cy + 1, color);
  context.fill(cx, cy - gap - len, cx + 1, cy - gap, color);
  context.fill(cx, cy + gap + 1, cx + 1, cy + gap + 1 + len, color);
 }
 if (style % 2 == 0) {
  context.fill(cx, cy, cx + 1, cy + 1, color);
 }
 if (style >= 15) {
  context.drawBorder(cx - gap - 2, cy - gap - 2, (gap + 2) * 2 + 1, (gap + 2) * 2 + 1, color);
 }
 ci.cancel();
}

@Inject(method = "render", at = @At("TAIL"))
private void guiout$renderPingHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
 GuioutConfig cfg = GuioutConfig.INSTANCE;
 if (!cfg.pingDisplay) return;

 MinecraftClient client = MinecraftClient.getInstance();
 if (client.options.hudHidden || client.player == null || client.getNetworkHandler() == null) return;

 PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
 int ping = entry != null ? entry.getLatency() : 0;
 String text = "§bGUIOUT §7| §fPing: §a" + ping + " ms";

 int bg = cfg.guioutGlassUi ? 0x8810141E : 0xCC000000;
 int w = client.textRenderer.getWidth(text) + 10;
 context.fill(6, 6, 6 + w, 20, bg);
 context.drawTextWithShadow(client.textRenderer, text, 11, 9, 0xFFFFFF);
}}
