package ww.linearsensitivity.client;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import net.minecraft.network.chat.Component;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;

import java.text.DecimalFormat;

public class Command implements ClientModInitializer {
    private final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.######");
    private final DecimalFormat PERCENTAGE_FORMAT = new DecimalFormat("#");

    @Override
    public void onInitializeClient() {
        registerCommands();
    }

    private void registerCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommands.literal("sens")
                    .then(ClientCommands.argument("value", FloatArgumentType.floatArg())
                            .executes(context -> {
                                double input = FloatArgumentType.getFloat(context, "value");
                                double sensitivity = (input > 1) ? 1 : (input < 0) ? 0 : input;
                                Minecraft.getInstance().options.sensitivity().set(sensitivity);
                                Minecraft.getInstance().options.save();

                                sendMessage(String.format("§cSet sensitivity to %s (%s%%)",
                                        DECIMAL_FORMAT.format(sensitivity),
                                        PERCENTAGE_FORMAT.format(sensitivity * 200)));

                                return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                            }))
                    .executes(context -> {
                            double currentSens = Minecraft.getInstance().options.sensitivity().get();
                        sendMessage(String.format("§cCurrent sensitivity: %s (%s%%)",
                                DECIMAL_FORMAT.format(currentSens),
                                PERCENTAGE_FORMAT.format(currentSens * 200)));
                        sendMessage("§cUsage: /sens <int/float>");
                        return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                    }));
        });
    }

    private void sendMessage(String message) {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.sendOverlayMessage(Component.literal(message));
        }
    }
}