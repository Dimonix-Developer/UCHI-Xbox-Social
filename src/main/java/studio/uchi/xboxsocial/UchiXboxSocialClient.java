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
            if (client.player == null) {
                screenShown = false;
                return;
            }

            if (!screenShown && client.screen == null) {
                screenShown = true;
                if (agreementAccepted) {
                    client.setScreen(new MicrosoftLoginScreen());
                } else {
                    client.setScreen(new AgreementScreen());
                }
            }
        });
    }

    static void acceptAgreement() {
        agreementAccepted = true;
        AgreementStore.setAccepted(true);
    }

    static void finishScreen() {
        screenShown = true;
    }

    static void openMicrosoftLogin() {
        Minecraft client = Minecraft.getInstance();
        client.setScreen(new MicrosoftLoginScreen());
    }
}
