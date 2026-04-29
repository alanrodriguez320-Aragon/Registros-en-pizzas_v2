package fesa.alan.tareamenudominos3;

public final class SessionManager {
    private static String token = "";

    private SessionManager() {
    }

    public static void saveToken(String value) {
        token = value == null ? "" : value;
    }

    public static String getToken() {
        return token;
    }

    public static boolean isLoggedIn() {
        return !token.isEmpty();
    }
}