package studio.uchi.xboxsocial;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.java.JavaAuthManager;
import net.raphimc.minecraftauth.msa.model.MsaDeviceCode;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;

import java.net.URI;
import java.util.concurrent.atomic.AtomicReference;

public final class MicrosoftLoginScreen extends Screen {
    private final Minecraft client = Minecraft.getInstance();
    private volatile MsaDeviceCode deviceCode;
    private volatile String status = "Подключаемся к Microsoft...";
    private volatile String playerName;
    private volatile String error;
    private boolean loginStarted;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;

    public MicrosoftLoginScreen() {
        super(Component.literal("UCHI Xbox Social — Microsoft"));
    }

    @Override
    protected void init() {
        panelWidth = Math.min(440, this.width - 32);
        panelLeft = (this.width - panelWidth) / 2;
        panelTop = (this.height - 230) / 2;
        if (!loginStarted) {
            loginStarted = true;
            beginLogin();
        }
    }

    private void beginLogin() {
        Thread.ofPlatform().name("UCHI-Microsoft-Login").start(() -> {
            try {
                JavaAuthManager manager = JavaAuthManager.create(
                        MinecraftAuth.createHttpClient("UCHI-Xbox-Social/0.1.0")
                ).login(DeviceCodeMsaAuthService::new, code -> {
                    client.execute(() -> {
                        this.deviceCode = code;
                        this.status = "Ожидаем подтверждение в браузере.";
                    });
                });

                String name = manager.getMinecraftProfile().getUpToDate().getName();
                MicrosoftSession.set(manager, name);
                client.execute(() -> {
                    this.playerName = name;
                    this.status = "Аккаунт успешно подключён!";
                });
            } catch (Exception exception) {
                String message = exception.getMessage();
                String safeMessage = message == null || message.isBlank()
                        ? exception.getClass().getSimpleName()
                        : message;
                client.execute(() -> {
                    this.error = safeMessage.length() > 100 ? safeMessage.substring(0, 100) : safeMessage;
                    this.status = "Не удалось выполнить вход.";
                });
            }
        });
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        graphics.fill(0, 0, width, height, 0xD908111B);
        graphics.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + 230, 0xFF101D2A);
        graphics.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + 3, 0xFF1689E8);

        graphics.drawCenteredString(font, Component.literal("UCHI XBOX SOCIAL"), width / 2, panelTop + 18, 0xFF55AAFF);
        graphics.drawCenteredString(font, Component.literal("Подключение аккаунта Microsoft"), width / 2, panelTop + 43, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal(status), width / 2, panelTop + 70, 0xFFCBD8E5);

        if (deviceCode != null && playerName == null && error == null) {
            graphics.drawCenteredString(font, Component.literal("1. Открой страницу Microsoft:"), width / 2, panelTop + 99, 0xFFCBD8E5);
            graphics.drawCenteredString(font, Component.literal(deviceCode.getVerificationUri()), width / 2, panelTop + 116, 0xFF55AAFF);
            graphics.drawCenteredString(font, Component.literal("2. Введи этот одноразовый код:"), width / 2, panelTop + 140, 0xFFCBD8E5);
            graphics.drawCenteredString(font, Component.literal(deviceCode.getUserCode()), width / 2, panelTop + 160, 0xFFFFFFFF);
            graphics.fill(panelLeft + 24, panelTop + 180, panelLeft + panelWidth - 24, panelTop + 208, 0xFF0878C9);
            graphics.drawCenteredString(font, Component.literal("ОТКРЫТЬ MICROSOFT"), width / 2, panelTop + 189, 0xFFFFFFFF);
        } else if (playerName != null) {
            graphics.drawCenteredString(font, Component.literal("Игрок: " + playerName), width / 2, panelTop + 125, 0xFF72D69A);
            graphics.drawCenteredString(font, Component.literal("Сессия действует до закрытия игры."), width / 2, panelTop + 150, 0xFFCBD8E5);
            graphics.drawCenteredString(font, Component.literal("Нажми ESC, чтобы продолжить."), width / 2, panelTop + 190, 0xFF91A4B7);
        } else if (error != null) {
            graphics.drawCenteredString(font, Component.literal(error), width / 2, panelTop + 125, 0xFFFF8A8A);
            graphics.drawCenteredString(font, Component.literal("Проверь подключение и попробуй позже."), width / 2, panelTop + 153, 0xFFCBD8E5);
            graphics.drawCenteredString(font, Component.literal("Нажми ESC, чтобы закрыть."), width / 2, panelTop + 190, 0xFF91A4B7);
        } else {
            graphics.drawCenteredString(font, Component.literal("Подожди появления одноразового кода..."), width / 2, panelTop + 135, 0xFF91A4B7);
        }

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && deviceCode != null && playerName == null
                && mouseX >= panelLeft + 24 && mouseX <= panelLeft + panelWidth - 24
                && mouseY >= panelTop + 180 && mouseY <= panelTop + 208) {
            Util.getPlatform().openUri(URI.create(deviceCode.getDirectVerificationUri()));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void onClose() {
        UchiXboxSocialClient.finishScreen();
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
