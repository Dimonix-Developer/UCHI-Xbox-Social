package studio.uchi.xboxsocial;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class UchiXboxSocialClient implements ClientModInitializer {
    private static boolean agreementAccepted;
    private static boolean screenShown;

    @Override
    public void onInitializeClient() {
        agreementAccepted = AgreementStore.isAccepted();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!agreementAccepted && !screenShown && client.screen == null && client.player != null) {
                screenShown = true;
                client.setScreen(new AgreementScreen());
            }
        });
    }

    static void acceptAgreement() {
        agreementAccepted = true;
        AgreementStore.setAccepted(true);
    }

    static void declined() {
        screenShown = false;
    }

    static void finishScreen() {
        screenShown = true;
    }
}
