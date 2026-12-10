package dev.crossoverfont;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class FontScreen extends Screen {
    private static final int BUTTON_WIDTH = 140;
    private static final int BUTTON_HEIGHT = 22;
    private static final int GAP = 8;

    public FontScreen() {
        super(Text.literal("Crossover Font"));
    }

    @Override
    protected void init() {
        int totalWidth = BUTTON_WIDTH * 2 + GAP;
        int left = (this.width - totalWidth) / 2;
        int top = Math.max(48, (this.height - (4 * BUTTON_HEIGHT + 3 * GAP + 32)) / 2);

        FontStyle[] styles = FontStyle.values();
        for (int i = 0; i < styles.length; i++) {
            FontStyle style = styles[i];
            int column = i % 2;
            int row = i / 2;
            int x = left + column * (BUTTON_WIDTH + GAP);
            int y = top + row * (BUTTON_HEIGHT + GAP);

            String marker = FontPreferences.getSelected() == style ? "  [Selected]" : "";
            addDrawableChild(ButtonWidget.builder(
                Text.literal(style.displayName() + marker),
                button -> {
                    FontPreferences.setSelected(style);
                    clearAndInit();
                }
            ).dimensions(x, y, BUTTON_WIDTH, BUTTON_HEIGHT).build());
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button ->
            close()
        ).dimensions(this.width / 2 - 70, top + 4 * (BUTTON_HEIGHT + GAP) + 2, 140, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 22, 0xFFFFFF);
        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("Preview: " + FontTextTransformer.transform("Crossover Sword 123", FontPreferences.getSelected())),
            width / 2,
            38,
            0xA0D8FF
        );
        super.render(context, mouseX, mouseY, delta);
    }
}
