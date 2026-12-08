package pl.vapev4.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import pl.vapev4.client.module.ModuleEntry;
import pl.vapev4.client.module.ModuleRegistry;

import java.util.List;

public final class VapeClickGuiScreen extends Screen {
    private String selectedCategory = "Combat";

    public VapeClickGuiScreen() {
        super(Component.literal("VAPE V4"));
    }

    @Override
    protected void init() {
        int left = Math.max(12, (this.width - 520) / 2);
        int top = Math.max(12, (this.height - 330) / 2);

        int tabX = left + 14;
        int tabY = top + 48;
        for (String category : ModuleRegistry.categories()) {
            final String selected = category;
            addRenderableWidget(Button.builder(Component.literal(category), button -> {
                selectedCategory = selected;
                rebuildWidgets();
            }).bounds(tabX, tabY, 112, 20).build());
            tabY += 24;
        }

        List<ModuleEntry> modules = ModuleRegistry.inCategory(selectedCategory);
        int moduleX = left + 150;
        int moduleY = top + 48;
        for (ModuleEntry module : modules) {
            String state = module.implemented()
                    ? (module.enabled() ? "ON" : "OFF")
                    : "W PLANACH";
            String label = module.name() + "  [" + state + "]";
            addRenderableWidget(Button.builder(Component.literal(label), button -> {
                if (module.implemented()) {
                    module.toggle();
                    button.setMessage(Component.literal(module.name() + "  [" +
                            (module.enabled() ? "ON" : "OFF") + "]"));
                }
            }).bounds(moduleX, moduleY, 340, 20).build());
            moduleY += 25;
        }

        addRenderableWidget(Button.builder(Component.literal("Zamknij"), button -> onClose())
                .bounds(left + 420, top + 292, 90, 22).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        int left = Math.max(12, (this.width - 520) / 2);
        int top = Math.max(12, (this.height - 330) / 2);

        graphics.fill(left, top, left + 520, top + 330, 0xEE101014);
        graphics.fill(left, top, left + 520, top + 3, 0xFFE32636);
        graphics.drawString(this.font, "VAPE V4", left + 14, top + 14, 0xFFFFFFFF, false);
        graphics.drawString(this.font, "FABRIC 1.21.11  |  SINGLEPLAYER", left + 110, top + 15, 0xFFAAAAAA, false);
        graphics.drawString(this.font, selectedCategory, left + 150, top + 32, 0xFFE32636, false);
        graphics.drawString(this.font, "Czerwone pozycje są aktywne; W PLANACH oznacza, że funkcja nie jest jeszcze gotowa.",
                left + 14, top + 306, 0xFFAAAAAA, false);

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
