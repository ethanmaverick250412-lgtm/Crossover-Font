
package dev.crossoverfont;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public final class CrossoverFontClient implements ClientModInitializer {

    private static boolean openFontScreen = false;

    @Override
    public void onInitializeClient() {
        FontPreferences.load();

        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) ->
                dispatcher.register(
                    ClientCommandManager.literal("font")
                        .executes(context -> {
                            openFontScreen = true;
                            return Command.SINGLE_SUCCESS;
                        })
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openFontScreen) {
                openFontScreen = false;
                client.setScreen(new FontScreen());
            }
        });
    }
}
