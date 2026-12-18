package com.outtowniq.guiout;

import com.outtowniq.guiout.config.GuioutConfig;
import com.outtowniq.guiout.gui.GuioutScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModGuioutClient implements ClientModInitializer {
public static final String MOD_ID = "mod_guiout";
public static KeyBinding openMenuKey;

@Override
public void onInitializeClient() {
 GuioutConfig.load();

 openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
   "key.mod_guiout.open_menu",
   InputUtil.Type.KEYSYM,
   GLFW.GLFW_KEY_RIGHT_SHIFT,
   "category.mod_guiout.main"
 ));

 ClientTickEvents.END_CLIENT_TICK.register(client -> {
  while (openMenuKey.wasPressed()) {
   if (client.player != null) {
    client.setScreen(new GuioutScreen());
   }
  }
 });
}
}