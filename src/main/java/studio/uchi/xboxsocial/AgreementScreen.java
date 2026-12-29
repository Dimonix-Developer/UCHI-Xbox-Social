package studio.uchi.xboxsocial;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.net.URI;

public final class AgreementScreen extends Screen {
    private static final String MICROSOFT_SIGN_IN = "https://login.live.com/";
    private boolean consentChecked;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;

    public AgreementScreen() {
        super(Component.literal("UCHI Xbox Social"));
    }

    @Override
    protected void init() {
        panelWidth = Math.min(430, this.width - 32);
        panelHeight = 250;
        panelLeft = (this.width - panelWidth) / 2;
        panelTop = (this.height - panelHeight) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        graphics.fill(0, 0, width, height, 0xD908111B);
        graphics.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + panelHeight, 0xFF101D2A);
        graphics.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + 3, 0xFF1689E8);

        graphics.drawCenteredString(font, Component.literal("UCHI XBOX SOCIAL"), width / 2, panelTop + 18, 0xFF55AAFF);
        graphics.drawCenteredString(font, Component.literal("Добро пожаловать!"), width / 2, panelTop + 43, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal("Перед входом прочитай соглашение."), width / 2, panelTop + 76, 0xFFCBD8E5);
        graphics.drawCenteredString(font, Component.literal("Импорт скина будет только с твоего согласия."), width / 2, panelTop + 94, 0xFFCBD8E5);
        graphics.drawCenteredString(font, Component.literal("ОТКРЫТЬ ПОЛНОЕ СОГЛАШЕНИЕ"), width / 2, panelTop + 122, 0xFF55AAFF);

        int checkY = panelTop + 148;
        int checkX = panelLeft + 24;
        graphics.fill(checkX, checkY, checkX + 12, checkY + 12, consentChecked ? 0xFF1689E8 : 0xFF34485B);
        if (consentChecked) graphics.drawString(font, Component.literal("✓"), checkX + 2, checkY - 1, 0xFFFFFFFF);
        graphics.drawString(font, Component.literal("Согласен на импорт и показ моего скина"), checkX + 19, checkY + 1, 0xFFFFFFFF);

        int buttonY = panelTop + 178;
        int buttonColor = consentChecked ? 0xFF0878C9 : 0xFF34485B;
        graphics.fill(panelLeft + 24, buttonY, panelLeft + panelWidth - 24, buttonY + 28, buttonColor);
        graphics.drawCenteredString(font, Component.literal("ПРИНЯТЬ И ВОЙТИ В MICROSOFT"), width / 2, buttonY + 9, 0xFFFFFFFF);
        graphics.drawCenteredString(font, Component.literal("Откроется официальный сайт Microsoft."), width / 2, panelTop + 216, 0xFF91A4B7);
        graphics.drawCenteredString(font, Component.literal("ESC — выйти без согласия"), width / 2, panelTop + 232, 0xFF71869B);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int linkY = panelTop + 122;
        if (mouseY >= linkY - 5 && mouseY <= linkY + 12) {
            Util.getPlatform().openUri(URI.create("https://dimonix-developer.github.io/UCHI-Xbox-Social/agreement.html"));
            return true;
        }

        int checkY = panelTop + 148;
        int checkX = panelLeft + 24;
        if (mouseX >= checkX - 4 && mouseX <= panelLeft + panelWidth - 20 && mouseY >= checkY - 5 && mouseY <= checkY + 18) {
            consentChecked = !consentChecked;
            return true;
        }

        int buttonY = panelTop + 178;
        if (mouseX >= panelLeft + 24 && mouseX <= panelLeft + panelWidth - 24 && mouseY >= buttonY && mouseY <= buttonY + 28) {
            if (!consentChecked) return true;
            UchiXboxSocialClient.acceptAgreement();
            UchiXboxSocialClient.finishScreen();
            Minecraft.getInstance().setScreen(null);
            Util.getPlatform().openUri(URI.create(MICROSOFT_SIGN_IN));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void onClose() {
        UchiXboxSocialClient.declined();
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
