package dev.crossoverfont;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.text.Text;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

/**
 * Initial client-side entrypoint.
 *
 * This first source milestone deliberately implements only a safe command
 * placeholder. Actual custom glyph rendering and the font-selection screen
 * are separate implementation steps and are not claimed to exist yet.
 */
public final class CrossoverFontClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(literal("font")
                .executes(context -> {
                    context.getSource().sendFeedback(
                        Text.literal("Crossover Font: selector UI is not implemented in this milestone.")
                    );
                    context.getSource().sendFeedback(
                        Text.literal("Planned styles: Vanilla, Ranked, Royal, Inferno, Frostbite, Runic, Cyber, Gothic.")
                    );
                    return 1;
                })
            )
        );
    }
}
