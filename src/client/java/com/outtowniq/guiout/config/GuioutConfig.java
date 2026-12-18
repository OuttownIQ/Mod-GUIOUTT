package com.outtowniq.guiout.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class GuioutConfig {
private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "mod_guiout.json");
private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
public static GuioutConfig INSTANCE = new GuioutConfig();
public enum QualityProfile {
 LOW("Низкое"),
 MEDIUM("Среднее"),
 HIGH("Высокое"),
 DETAILED("Детальное"),
 CUSTOM("Своё");

 public final String label;
 QualityProfile(String label) { this.label = label; }
}

public QualityProfile profile = QualityProfile.MEDIUM;

// 1. Визуалы
public int crosshairStyle = 0;
public int chinaHatGradient = 0;
public int nickIconStyle = 0;
public int critStyle = 0;
public int critParticlesCount = 15;
public boolean pingDisplay = true;
public boolean customScoreboard = true;
public boolean customTab = true;
public boolean glassChat = true;
public int headAccessory = 0;

// 2. Анимации
public int wingsStyle = 0;
public boolean smoothMenuOpen = true;
public boolean snowParticles = false;
public boolean totemAnimation = true;
public boolean animatedHotbar = true;
public boolean guioutAura = false;
public boolean guioutCosmetics = true;
public boolean guioutGlassUi = true;

// 3. Оптимизация
public boolean fpsStabilizer = true;
public boolean particleOptimizer = true;
public boolean animationOptimizer = true;
public boolean hudOptimization = true;
public boolean blurOptimization = true;
public boolean cosmeticOptimization = true;
public boolean snowOptimization = true;
public boolean graphicsTweaks = true;

public void applyProfile(QualityProfile p) {
 this.profile = p;
 if (p == QualityProfile.CUSTOM) return;
 switch (p) {
  case LOW -> {
   chinaHatGradient = 0; wingsStyle = 0; snowParticles = false; guioutAura = false;
   critParticlesCount = 5; glassChat = false; guioutGlassUi = false;
   fpsStabilizer = true; particleOptimizer = true; animationOptimizer = true;
   hudOptimization = true; blurOptimization = true; cosmeticOptimization = true; snowOptimization = true;
  }
  case MEDIUM -> {
   chinaHatGradient = 1; wingsStyle = 0; snowParticles = false; guioutAura = false;
   critParticlesCount = 15; glassChat = true; guioutGlassUi = true;
   fpsStabilizer = true; particleOptimizer = true; animationOptimizer = true;
   hudOptimization = true; blurOptimization = true; cosmeticOptimization = true; snowOptimization = true;
  }
  case HIGH -> {
   chinaHatGradient = 1; wingsStyle = 1; snowParticles = true; guioutAura = false;
   critParticlesCount = 25; glassChat = true; guioutGlassUi = true;
   fpsStabilizer = true; particleOptimizer = false; animationOptimizer = true;
   hudOptimization = true; blurOptimization = false; cosmeticOptimization = true; snowOptimization = true;
  }
  case DETAILED -> {
   chinaHatGradient = 1; wingsStyle = 1; snowParticles = true; guioutAura = true;
   critParticlesCount = 45; glassChat = true; guioutGlassUi = true;
   fpsStabilizer = true; particleOptimizer = false; animationOptimizer = false;
   hudOptimization = true; blurOptimization = false; cosmeticOptimization = false; snowOptimization = false;
  }
 }
 save();
}

public void applyRecommended() {
 applyProfile(QualityProfile.MEDIUM);
 pingDisplay = true;
 customScoreboard = true;
 customTab = true;
 smoothMenuOpen = true;
 animatedHotbar = true;
 save();
}

public static void load() {
 if (FILE.exists()) {
  try (FileReader reader = new FileReader(FILE)) {
   INSTANCE = GSON.fromJson(reader, GuioutConfig.class);
   if (INSTANCE == null) INSTANCE = new GuioutConfig();
  } catch (Exception ignored) {}
 }
 save();
}

public static void save() {
 try (FileWriter writer = new FileWriter(FILE)) {
  GSON.toJson(INSTANCE, writer);
 } catch (Exception ignored) {}
}}
