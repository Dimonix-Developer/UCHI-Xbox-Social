package studio.uchi.xboxsocial;

import net.raphimc.minecraftauth.java.JavaAuthManager;

/**
 * Keeps the authenticated session in memory only.
 * Refresh tokens are deliberately not written to disk in this first implementation.
 */
public final class MicrosoftSession {
    private static volatile JavaAuthManager authManager;
    private static volatile String playerName;

    private MicrosoftSession() {
    }

    public static void set(JavaAuthManager manager, String name) {
        authManager = manager;
        playerName = name;
    }

    public static boolean isConnected() {
        return authManager != null;
    }

    public static String getPlayerName() {
        return playerName;
    }

    public static JavaAuthManager getAuthManager() {
        return authManager;
    }
}
