package pl.autofarmfreerotation;

import com.mojang.brigadier.arguments.BoolArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

/**
 * Cosmetic-only head sway. It changes the local player's rendered head yaw
 * in third-person view. It deliberately does not alter movement packets,
 * spoof server rotation, or attempt to bypass server anti-cheat checks.
 */
public final class FreeRotationClient implements ClientModInitializer {
    private static boolean enabled = false;
    private static float phase = 0.0f;
    private static float lastHeadYaw = Float.NaN;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(literal("freerotation")
                .executes(context -> {
                    enabled = !enabled;
                    context.getSource().sendFeedback(Text.literal(
                        "FreeRotation: " + (enabled ? "ON" : "OFF") +
                        " (local cosmetic only; third-person)"));
                    return 1;
                })
                .then(argument("enabled", BoolArgumentType.bool())
                    .executes(context -> {
                        enabled = BoolArgumentType.getBool(context, "enabled");
                        context.getSource().sendFeedback(Text.literal(
                            "FreeRotation: " + (enabled ? "ON" : "OFF") +
                            " (local cosmetic only; third-person)"));
                        return 1;
                    }))));

        ClientTickEvents.END_CLIENT_TICK.register(FreeRotationClient::onEndTick);
    }

    private static void onEndTick(MinecraftClient client) {
        if (client.player == null || client.isPaused()) {
            return;
        }

        if (!enabled) {
            if (!Float.isNaN(lastHeadYaw)) {
                client.player.setHeadYaw(client.player.getYaw());
                lastHeadYaw = Float.NaN;
            }
            return;
        }

        // Only animate the rendered head; movement direction and player yaw
        // remain controlled by the normal game input/camera.
        phase += 0.075f;
        float offset = (float) Math.sin(phase) * 32.0f;
        float headYaw = client.player.getYaw() + offset;
        client.player.setHeadYaw(headYaw);
        lastHeadYaw = headYaw;
    }
}
