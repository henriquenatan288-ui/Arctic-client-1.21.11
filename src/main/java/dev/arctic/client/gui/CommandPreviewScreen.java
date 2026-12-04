package dev.arctic.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class CommandPreviewScreen extends Screen {
    public CommandPreviewScreen() {
        super(Text.literal("Arctic Command"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.fill(0, 0, width, height, 0xB8000000);
        int panelWidth = 260;
        int panelHeight = 132;
        int x = (width - panelWidth) / 2;
        int y = (height - panelHeight) / 2;

        context.fill(x, y, x + panelWidth, y + panelHeight, 0xFF11131A);
        context.fill(x, y, x + panelWidth, y + 2, 0xFFB84CDB);
        context.drawText(textRenderer, "ARCTIC  /  COMMAND", x + 14, y + 14, 0xFFF4F0F8, true);
        context.drawText(textRenderer, "Bloco de demonstração", x + 14, y + 40, 0xFFD4CADD, false);
        context.drawText(textRenderer, "Aparência e clique locais apenas.", x + 14, y + 58, 0xFFAAA1B4, false);
        context.drawText(textRenderer, "Nenhum comando foi executado.", x + 14, y + 76, 0xFFE3A6EA, false);
        context.drawText(textRenderer, "ESC para fechar", x + 14, y + 108, 0xFFAAA1B4, false);
        super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
