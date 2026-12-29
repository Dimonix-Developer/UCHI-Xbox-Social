package studio.uchi.xboxsocial;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class AgreementStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("uchi-xbox-social.properties");

    private AgreementStore() {}

    static boolean isAccepted() {
        if (!Files.exists(FILE)) return false;
        Properties properties = new Properties();
        try (var input = Files.newInputStream(FILE)) {
            properties.load(input);
            return Boolean.parseBoolean(properties.getProperty("agreement.accepted", "false"));
        } catch (IOException ignored) {
            return false;
        }
    }

    static void setAccepted(boolean accepted) {
        Properties properties = new Properties();
        properties.setProperty("agreement.accepted", Boolean.toString(accepted));
        properties.setProperty("agreement.version", "1");
        try {
            Files.createDirectories(FILE.getParent());
            try (var output = Files.newOutputStream(FILE)) {
                properties.store(output, "UCHI Xbox Social consent settings");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save UCHI Xbox Social consent", exception);
        }
    }
}
