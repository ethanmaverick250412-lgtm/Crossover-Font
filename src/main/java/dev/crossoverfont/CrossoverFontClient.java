
package dev.crossoverfont;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class CrossoverFontClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        FontPreferences.load();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommandManager.literal("font")
                    .executes(context -> {
                        MinecraftClient client = MinecraftClient.getInstance();

                        if (client.player != null) {
                            client.player.sendMessage(
                                Text.literal("Crossover Font command executed!"),
                                false
                            );
                        }

                        client.setScreen(new FontScreen());

                        return Command.SINGLE_SUCCESS;
                    })
            )
        );
    }
}
