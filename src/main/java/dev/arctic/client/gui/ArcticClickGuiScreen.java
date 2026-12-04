package dev.arctic.client.gui;

import dev.arctic.client.ArcticClient;
import dev.arctic.client.module.Module;
import dev.arctic.client.module.ModuleCategory;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class ArcticClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 300;
    private static final int SIDEBAR_WIDTH = 132;

    private static final int BACKGROUND = 0xE6090B0F;
    private static final int PANEL = 0xFF111419;
    private static final int SIDEBAR = 0xFF0D1014;
    private static final int CARD = 0xFF191E24;
    private static final int CARD_HOVER = 0xFF222831;
    private static final int ACCENT = 0xFFB94B55;
    private static final int TEXT = 0xFFF0F0F0;
    private static final int MUTED = 0xFF9299A3;

    private final List<ModuleCategory> categories = List.of(ModuleCategory.values());
    private ModuleCategory selectedCategory = ModuleCategory.COMBAT;
    private int panelX;
    private int panelY;
    private int contentX;
    private int contentY;
    private int contentWidth;

    public ArcticClickGuiScreen() {
        super(Text.literal("Arctic Client"));
    }

    @Override
    protected void init() {
        panelX = (width - PANEL_WIDTH) / 2;
        panelY = (height - PANEL_HEIGHT) / 2;
        contentX = panelX + SIDEBAR_WIDTH + 18;
        contentY = panelY + 58;
        contentWidth = PANEL_WIDTH - SIDEBAR_WIDTH - 36;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.fill(0, 0, width, height, BACKGROUND);

        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, PANEL);
        context.fill(panelX, panelY, panelX + SIDEBAR_WIDTH, panelY + PANEL_HEIGHT, SIDEBAR);
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + 2, ACCENT);

        context.drawText(textRenderer, "ARCTIC", panelX + 18, panelY + 17, TEXT, true);
        context.drawText(textRenderer, "CLIENT", panelX + 68, panelY + 17, ACCENT, true);
        context.drawText(textRenderer, "Right Shift  •  fechar: ESC", panelX + PANEL_WIDTH - 150,
                panelY + 18, MUTED, false);

        context.fill(panelX + SIDEBAR_WIDTH, panelY + 44,
                panelX + PANEL_WIDTH, panelY + 45, 0xFF252B33);

        context.drawText(textRenderer, "CATEGORIAS", panelX + 16, panelY + 52, MUTED, false);
        for (int i = 0; i < categories.size(); i++) {
            ModuleCategory category = categories.get(i);
            int y = panelY + 76 + i * 30;
            boolean selected = category == selectedCategory;
            if (selected) {
                context.fill(panelX + 9, y - 5, panelX + SIDEBAR_WIDTH - 9, y + 19, 0xFF292027);
                context.fill(panelX + 9, y - 5, panelX + 12, y + 19, ACCENT);
            }
            context.drawText(textRenderer, categoryLabel(category), panelX + 20, y + 2,
                    selected ? TEXT : MUTED, selected);
        }

        context.drawText(textRenderer, categoryLabel(selectedCategory), contentX, panelY + 52, TEXT, true);
        context.drawText(textRenderer, "MÓDULOS", contentX, panelY + 72, MUTED, false);

        List<Module> modules = new ArrayList<>(ArcticClient.getModuleManager().getByCategory(selectedCategory));
        if (modules.isEmpty()) {
            context.fill(contentX, contentY, contentX + contentWidth, contentY + 76, CARD);
            context.drawText(textRenderer, "Nenhum módulo nesta categoria.", contentX + 12,
                    contentY + 18, TEXT, false);
            context.drawText(textRenderer, "Os módulos aparecerão aqui quando forem adicionados.",
                    contentX + 12, contentY + 38, MUTED, false);
        } else {
            int y = contentY;
            for (Module module : modules) {
                boolean hovered = mouseX >= contentX && mouseX <= contentX + contentWidth
                        && mouseY >= y && mouseY <= y + 34;
                context.fill(contentX, y, contentX + contentWidth, y + 34,
                        hovered ? CARD_HOVER : CARD);
                context.drawText(textRenderer, module.getName(), contentX + 12, y + 12, TEXT, false);
                int toggleColor = module.isEnabled() ? ACCENT : 0xFF454C56;
                context.fill(contentX + contentWidth - 42, y + 10,
                        contentX + contentWidth - 12, y + 24, toggleColor);
                context.fill(contentX + (module.isEnabled() ? contentWidth - 24 : contentWidth - 40),
                        y + 12, contentX + (module.isEnabled() ? contentWidth - 14 : contentWidth - 28),
                        y + 22, 0xFFFFFFFF);
                y += 40;
                if (y > panelY + PANEL_HEIGHT - 20) break;
            }
        }

        context.drawText(textRenderer, "ARCTIC CLIENT  /  1.21.11", panelX + 16,
                panelY + PANEL_HEIGHT - 18, MUTED, false);
        super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return super.mouseClicked(click, doubled);

        double mouseX = click.x();
        double mouseY = click.y();

        for (int i = 0; i < categories.size(); i++) {
            int y = panelY + 71 + i * 30;
            if (mouseX >= panelX + 9 && mouseX <= panelX + SIDEBAR_WIDTH - 9
                    && mouseY >= y && mouseY <= y + 24) {
                selectedCategory = categories.get(i);
                return true;
            }
        }

        List<Module> modules = new ArrayList<>(ArcticClient.getModuleManager().getByCategory(selectedCategory));
        int y = contentY;
        for (Module module : modules) {
            if (mouseX >= contentX && mouseX <= contentX + contentWidth
                    && mouseY >= y && mouseY <= y + 34) {
                module.toggle();
                return true;
            }
            y += 40;
        }
        return super.mouseClicked(click, doubled);
    }

    private static String categoryLabel(ModuleCategory category) {
        return switch (category) {
            case COMBAT -> "Combate";
            case MOVEMENT -> "Movimento";
            case RENDER -> "Renderização";
            case PLAYER -> "Jogador";
            case WORLD -> "Mundo";
            case MISC -> "Diversos";
        };
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
