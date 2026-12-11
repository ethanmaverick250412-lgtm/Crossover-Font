
package dev.crossoverfont;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class FontScreen extends Screen {

    private static final int BUTTON_WIDTH = 146;
    private static final int BUTTON_HEIGHT = 24;
    private static final int GAP = 10;

    private int gridTop;

    private static final int PURPLE = 0xFF9B6BFF;
    private static final int DARK_PANEL = 0xE8171722;
    private static final int BORDER = 0xFF393044;

    public FontScreen() {
        super(Text.literal("Crossover Font"));
    }

    @Override
    protected void init() {
        int totalWidth = BUTTON_WIDTH * 2 + GAP;
        int left = (this.width - totalWidth) / 2;

        gridTop = Math.max(
            75,
            (this.height - 210) / 2
        );

        FontStyle[] styles = FontStyle.values();

        for (int i = 0; i < styles.length; i++) {
            FontStyle style = styles[i];

            int column = i % 2;
            int row = i / 2;

            int x = left + column * (BUTTON_WIDTH + GAP);
            int y = gridTop + row * (BUTTON_HEIGHT + GAP);

            boolean selected = FontPreferences.getSelected() == style;

            String label = selected
                ? "✓ " + style.displayName()
                : style.displayName();

            addDrawableChild(
                ButtonWidget.builder(
                    Text.literal(label),
                    button -> {
                        FontPreferences.setSelected(style);
                        clearAndInit();
                    }
                )
                .dimensions(x, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build()
            );
        }

        int doneY = gridTop + 4 * (BUTTON_HEIGHT + GAP) + 35;

        addDrawableChild(
            ButtonWidget.builder(
                Text.literal("Done"),
                button -> close()
            )
            .dimensions(this.width / 2 - 70, doneY, 140, 22)
            .build()
        );
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        int center = width / 2;
        int panelWidth = 340;
        int left = center - panelWidth / 2;

        int panelTop = gridTop - 12;
        int panelBottom = gridTop + 4 * (BUTTON_HEIGHT + GAP) + 68;

        // Main panel
        context.fill(
            left,
            panelTop,
            left + panelWidth,
            panelBottom,
            DARK_PANEL
        );

        // Panel border
        context.fill(
            left,
            panelTop,
            left + panelWidth,
            panelTop + 2,
            PURPLE
        );

        context.fill(
            left,
            panelTop,
            left + 1,
            panelBottom,
            BORDER
        );

        context.fill(
            left + panelWidth - 1,
            panelTop,
            left + panelWidth,
            panelBottom,
            BORDER
        );

        // Header
        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("CROSSOVER FONT"),
            center,
            22,
            0xFFFFFFFF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("CHOOSE YOUR STYLE"),
            center,
            39,
            PURPLE
        );

        // Preview section
        int previewY = gridTop + 4 * (BUTTON_HEIGHT + GAP) + 8;

        context.fill(
            left + 12,
            previewY,
            left + panelWidth - 12,
            previewY + 28,
            0xFF252330
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal(
                FontTextTransformer.transform(
                    "Crossover Sword 123",
                    FontPreferences.getSelected()
                )
            ),
            center,
            previewY + 10,
            0xFFFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
