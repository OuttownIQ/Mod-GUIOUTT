package com.outtowniq.guiout.gui;

import com.outtowniq.guiout.config.GuioutConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

import java.util.ArrayList;
import java.util.List;

public class GuioutScreen extends Screen {
private int activeTab = 0;
private float openProgress = 0.0f;
private String hoveredDescription = "Наведите на параметр, чтобы увидеть описание и влияние на FPS.";
private String hoveredWarning = "";

private static final String[] TABS = {
  "1. Визуалы", "2. Анимации", "3. Оптимизация",
  "4. Производ.", "5. Соцсети", "6. Новости"
};

private static final String[] HEAD_NAMES = {"Выкл", "Шляпа", "Ёлка", "Снеговик", "Шапка Санты"};

private record OptionMeta(ButtonWidget btn, String desc, String lagWarning) {}
private final List<OptionMeta> optionMetas = new ArrayList<>();

public GuioutScreen() {
 super(Text.literal("Mod GUIOUT"));
}

@Override
protected void init() {
 super.init();
 clearChildren();
 optionMetas.clear();
 GuioutConfig cfg = GuioutConfig.INSTANCE;

 int boxW = Math.min(540, width - 24);
 int boxH = Math.min(340, height - 24);
 int x = (width - boxW) / 2;
 int y = (height - boxH) / 2;

 int tabW = (boxW - 16) / TABS.length;
 for (int i = 0; i < TABS.length; i++) {
  final int idx = i;
  addDrawableChild(ButtonWidget.builder(Text.literal(TABS[i]), b -> {
   activeTab = idx;
   init();
  }).dimensions(x + 8 + i * tabW, y + 26, tabW - 2, 18).build());
 }

 int cx = x + 14;
 int cy = y + 54;
 int colW = (boxW - 36) / 2;

 switch (activeTab) {
  case 0 -> {
   addOpt(cx, cy, colW, "Прицел: " + (cfg.crosshairStyle == 0 ? "Ванила" : "#" + cfg.crosshairStyle),
     b -> { cfg.crosshairStyle = (cfg.crosshairStyle + 1) % 21; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "20 видов кастомного прицела в стандартном цвете Minecraft.", "");
   addOpt(cx + colW + 8, cy, colW, "Китайская шляпа: " + (cfg.chinaHatGradient == 0 ? "Выкл" : "Градиент #" + cfg.chinaHatGradient),
     b -> { cfg.chinaHatGradient = (cfg.chinaHatGradient + 1) % 21; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "3D-шляпа над головой: 20 цветовых вариантов с плавным градиентом.", "⚠ 3D-рендер может немного снизить FPS в толпе.");
   cy += 24;
   addOpt(cx, cy, colW, "Иконка ника: " + (cfg.nickIconStyle == 0 ? "Выкл" : "Белая #" + cfg.nickIconStyle),
     b -> { cfg.nickIconStyle = (cfg.nickIconStyle + 1) % 11; GuioutConfig.save(); init(); },
     "10 белых минималистичных иконок перед ником в чате и Tab.", "");
   addOpt(cx + colW + 8, cy, colW, "Криты: " + (cfg.critStyle == 0 ? "Ванила" : "Стиль #" + cfg.critStyle),
     b -> { cfg.critStyle = (cfg.critStyle + 1) % 11; GuioutConfig.save(); init(); },
     "10 вариантов визуальных эффектов при критическом ударе.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Частиц крита: " + cfg.critParticlesCount,
     b -> { cfg.critParticlesCount = cfg.critParticlesCount >= 50 ? 5 : cfg.critParticlesCount + 5; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "Количество частиц крита (от 5 до 50).", "⚠ Более 30 частиц может вызвать просадки FPS в PvP.");
   addOpt(cx + colW + 8, cy, colW, "Голова: " + HEAD_NAMES[cfg.headAccessory],
     b -> { cfg.headAccessory = (cfg.headAccessory + 1) % HEAD_NAMES.length; GuioutConfig.save(); init(); },
     "Головные аксессуары: шляпа, ёлка, снеговик, шапка Санты.", "⚠ Дополнительная 3D-геометрия на модели игрока.");
   cy += 24;
   addOpt(cx, cy, colW, "Ping Display: " + onOff(cfg.pingDisplay),
     b -> { cfg.pingDisplay = !cfg.pingDisplay; GuioutConfig.save(); init(); },
     "Отображение текущего пинга на экране.", "");
   addOpt(cx + colW + 8, cy, colW, "Стеклянный чат: " + onOff(cfg.glassChat),
     b -> { cfg.glassChat = !cfg.glassChat; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "Полупрозрачная стеклянная подложка чата без поломки ввода.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Scoreboard: " + onOff(cfg.customScoreboard),
     b -> { cfg.customScoreboard = !cfg.customScoreboard; GuioutConfig.save(); init(); },
     "Оформление боковой панели Scoreboard в стиле GUIOUT.", "");
   addOpt(cx + colW + 8, cy, colW, "Tab-лист: " + onOff(cfg.customTab),
     b -> { cfg.customTab = !cfg.customTab; GuioutConfig.save(); init(); },
     "Обновлённый список игроков Tab с иконками и пингом.", "");
  }
  case 1 -> {
   addOpt(cx, cy, colW, "Крылья: " + (cfg.wingsStyle == 0 ? "Выкл" : "Вид #" + cfg.wingsStyle),
     b -> { cfg.wingsStyle = (cfg.wingsStyle + 1) % 21; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "20 видов анимированных крыльев за спиной игрока.", "⚠ Анимация вершин крыльев нагружает GPU/CPU.");
   addOpt(cx + colW + 8, cy, colW, "Плавное меню: " + onOff(cfg.smoothMenuOpen),
     b -> { cfg.smoothMenuOpen = !cfg.smoothMenuOpen; GuioutConfig.save(); init(); },
     "Плавная анимация масштаба и прозрачности при открытии GUIOUT.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Snow Particles: " + onOff(cfg.snowParticles),
     b -> { cfg.snowParticles = !cfg.snowParticles; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "Падающие снежинки на экране и в мире.", "⚠ Может снижать FPS при отключённой Snow Optimization.");
   addOpt(cx + colW + 8, cy, colW, "Totem Animation: " + onOff(cfg.totemAnimation),
     b -> { cfg.totemAnimation = !cfg.totemAnimation; GuioutConfig.save(); init(); },
     "Кастомная плавная анимация срабатывания тотема бессмертия.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Animated Hotbar: " + onOff(cfg.animatedHotbar),
     b -> { cfg.animatedHotbar = !cfg.animatedHotbar; GuioutConfig.save(); init(); },
     "Плавное скольжение рамки выбранного слота в хотбаре.", "");
   addOpt(cx + colW + 8, cy, colW, "GUIOUT Aura: " + onOff(cfg.guioutAura),
     b -> { cfg.guioutAura = !cfg.guioutAura; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "Светящееся кольцо частиц вокруг ног игрока.", "⚠ Высокая нагрузка при большом количестве частиц.");
   cy += 24;
   addOpt(cx, cy, colW, "GUIOUT Cosmetics: " + onOff(cfg.guioutCosmetics),
     b -> { cfg.guioutCosmetics = !cfg.guioutCosmetics; GuioutConfig.save(); init(); },
     "Общий переключатель всей 3D-косметики GUIOUT.", "");
   addOpt(cx + colW + 8, cy, colW, "GUIOUT Glass UI: " + onOff(cfg.guioutGlassUi),
     b -> { cfg.guioutGlassUi = !cfg.guioutGlassUi; cfg.profile = GuioutConfig.QualityProfile.CUSTOM; GuioutConfig.save(); init(); },
     "Стеклянный стиль панелей, кнопок и рамок интерфейса.", "");
  }
  case 2 -> {
   addOpt(cx, cy, colW, "FPS Stabilizer: " + onOff(cfg.fpsStabilizer),
     b -> { cfg.fpsStabilizer = !cfg.fpsStabilizer; GuioutConfig.save(); init(); },
     "Сглаживание времени кадра для уменьшения микрофризов.", "");
   addOpt(cx + colW + 8, cy, colW, "Particle Optimizer: " + onOff(cfg.particleOptimizer),
     b -> { cfg.particleOptimizer = !cfg.particleOptimizer; GuioutConfig.save(); init(); },
     "Ограничение невидимых и лишних частиц вне поля зрения.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Animation Optimizer: " + onOff(cfg.animationOptimizer),
     b -> { cfg.animationOptimizer = !cfg.animationOptimizer; GuioutConfig.save(); init(); },
     "Пропуск расчёта анимаций сущностей на большой дистанции.", "");
   addOpt(cx + colW + 8, cy, colW, "HUD Optimization: " + onOff(cfg.hudOptimization),
     b -> { cfg.hudOptimization = !cfg.hudOptimization; GuioutConfig.save(); init(); },
     "Кэширование элементов интерфейса GUIOUT при отрисовке.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Blur Optimization: " + onOff(cfg.blurOptimization),
     b -> { cfg.blurOptimization = !cfg.blurOptimization; GuioutConfig.save(); init(); },
     "Облегчённый расчёт стеклянного размытия без двойных проходов.", "");
   addOpt(cx + colW + 8, cy, colW, "Cosmetic Optimization: " + onOff(cfg.cosmeticOptimization),
   b -> { cfg.cosmeticOptimization = !cfg.cosmeticOptimization; GuioutConfig.save(); init(); },
     "Отключение 3D-косметики у игроков дальше 24 блоков.", "");
   cy += 24;
   addOpt(cx, cy, colW, "Snow Optimization: " + onOff(cfg.snowOptimization),
     b -> { cfg.snowOptimization = !cfg.snowOptimization; GuioutConfig.save(); init(); },
     "Оптимизация пула снежинок без создания лишних объектов.", "");
   addOpt(cx + colW + 8, cy, colW, "Граф. настройки: " + onOff(cfg.graphicsTweaks),
     b -> { cfg.graphicsTweaks = !cfg.graphicsTweaks; GuioutConfig.save(); init(); },
     "Быстрые графические твики для стабильного времени кадра.", "");
  }
  case 3 -> {
   GuioutConfig.QualityProfile[] profiles = GuioutConfig.QualityProfile.values();
   int pw = (boxW - 28 - (profiles.length - 1) * 4) / profiles.length;
   for (int i = 0; i < profiles.length; i++) {
    final GuioutConfig.QualityProfile p = profiles[i];
    String title = (cfg.profile == p ? "● " : "") + p.label;
    addOpt(cx + i * (pw + 4), cy, pw, title,
      b -> { cfg.applyProfile(p); init(); },
      "Профиль качества: " + p.label + ". Автоматически подбирает баланс визуалов и FPS.", "");
   }
   cy += 28;
   addOpt(cx, cy, boxW - 28, "★ Применить рекомендуемые настройки (Баланс красоты и FPS)",
     b -> { cfg.applyRecommended(); init(); },
     "Оптимальный пресет от разработчиков GUIOUT для большинства ПК и Mac.", "");
  }
  case 4 -> {
   addOpt(cx, cy, colW, "Telegram канал",
     b -> Util.getOperatingSystem().open("https://t.me"),
     "Официальный Telegram проекта GUIOUT с анонсами и сборками.", "");
   addOpt(cx + colW + 8, cy, colW, "Instagram",
     b -> Util.getOperatingSystem().open("https://instagram.com"),
     "Скриншоты, обновления визуалов и новости GUIOUT в Instagram.", "");
   cy += 26;
   addOpt(cx, cy, colW, "Discord сервер",
     b -> Util.getOperatingSystem().open("https://discord.com"),
     "Общение игроков, помощь по настройке и голосовые каналы.", "");
   addOpt(cx + colW + 8, cy, colW, "Сообщить о баге / лагах",
     b -> Util.getOperatingSystem().open("https://github.com"),
     "Открыть форму обращения в поддержку при ошибках, багах и лагах.", "");
  }
  case 5 -> {
   addOpt(cx, cy, boxW - 28, "Приглашение в сообщество GUIOUT (Присоединиться)",
     b -> Util.getOperatingSystem().open("https://t.me"),
     "Вступай в закрытое комьюнити GUIOUT: тесты новых версий и общение.", "");
  }
 }
}

private void addOpt(int x, int y, int w, String text, ButtonWidget.PressAction action, String desc, String warn) {
 ButtonWidget btn = addDrawableChild(ButtonWidget.builder(Text.literal(text), action).dimensions(x, y, w, 20).build());
 optionMetas.add(new OptionMeta(btn, desc, warn));
}

private String onOff(boolean v) {
 return v ? "§aВКЛ" : "§cВЫКЛ";
}

@Override
public void render(DrawContext context, int mouseX, int mouseY, float delta) {
 GuioutConfig cfg = GuioutConfig.INSTANCE;
 if (cfg.smoothMenuOpen) {
  openProgress = Math.min(1.0f, openProgress + delta * 0.25f);
 } else {
  openProgress = 1.0f;
 }

 renderBackground(context, mouseX, mouseY, delta);

 int boxW = Math.min(540, width - 24);
 int boxH = Math.min(340, height - 24);
 int x = (width - boxW) / 2;
 int y = (height - boxH) / 2;

 int bgAlpha = cfg.guioutGlassUi ? 0xB8 : 0xE6;
 int bgColor = (bgAlpha << 24) | 0x10141E;
 int borderColor = 0x8858A6FF;
 context.fill(x, y, x + boxW, y + boxH, bgColor);
 context.drawBorder(x, y, boxW, boxH, borderColor);

 context.drawTextWithShadow(textRenderer, "§b§lMod GUIOUT §7| v1.0.0 (1.21.1) — Профиль: §f" + cfg.profile.label, x + 12, y + 10, 0xFFFFFF);

 hoveredDescription = "Наведите курсор на любую кнопку для просмотра описания.";
 hoveredWarning = "";
 for (OptionMeta meta : optionMetas) {
  if (meta.btn.isMouseOver(mouseX, mouseY)) {
   hoveredDescription = meta.desc;
   hoveredWarning = meta.lagWarning;
   break;
  }
 }

 super.render(context, mouseX, mouseY, delta);

 int infoY = y + 120;
 if (activeTab == 3) {
  context.fill(x + 14, infoY, x + boxW - 14, infoY + 72, 0x552B1D0E);
  context.drawBorder(x + 14, infoY, boxW - 28, 72, 0xAAFFA500);
  context.drawTextWithShadow(textRenderer, "§6§lЧестное предупреждение о производительности:", x + 22, infoY + 8, 0xFFFFFF);
  context.drawTextWithShadow(textRenderer, "§7Мод оптимизирует рендер HUD, частиц и косметики, но не гарантирует", x + 22, infoY + 24, 0xDDDDDD);
  context.drawTextWithShadow(textRenderer, "§7повышение FPS на любых системах. Итоговый FPS зависит от вашего", x + 22, infoY + 36, 0xDDDDDD);
  context.drawTextWithShadow(textRenderer, "§7процессора, видеокарты, шейдеров и загруженности сервера.", x + 22, infoY + 48, 0xDDDDDD);
 } else if (activeTab == 4) {
  context.drawTextWithShadow(textRenderer, "§7Если вы столкнулись с багом, крашем или просадкой FPS —", x + 14, infoY, 0xCCCCCC);
  context.drawTextWithShadow(textRenderer, "§7нажмите «Сообщить о баге / лагах» и приложите логи из папки logs.", x + 14, infoY + 14, 0xCCCCCC);
 } else if (activeTab == 5) {
  int ny = y + 84;
  String[] news = new String[]{
    "§b• Новые ресурс-паки: §fGUIOUT Clean PvP 16x и Dark Glass UI Pack",
    "§b• Новые шейдеры: §fОптимизированные пресеты для Complementary & BSL",
    "§b• Новые моды: §fСовместимость с Sodium, Lithium и Iris для 1.21.1",
    "§b• Полезные инструменты: §fКалькулятор координат Незера и пресеты биндов",
    "§a• Новости проекта: §fРелиз Mod GUIOUT 1.0.0 — 20 прицелов и 20 крыльев!"
  };
  for (int i = 0; i < news.length; i++) {
   context.drawTextWithShadow(textRenderer, news[i], x + 14, ny + i * 18, 0xFFFFFF);
  }
 }

 int footerY = y + boxH - 44;
 context.fill(x + 8, footerY, x + boxW - 8, y + boxH - 8, 0x77090C12);
 context.drawTextWithShadow(textRenderer, "§f" + hoveredDescription, x + 14, footerY + 6, 0xFFFFFF);
 if (!hoveredWarning.isEmpty()) {
  context.drawTextWithShadow(textRenderer, "§e" + hoveredWarning, x + 14, footerY + 20, 0xFFD700);
 }
}

@Override
public boolean shouldPause() {
 return false;
}
}