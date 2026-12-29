package dev.nexus.messenger.auth;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

final class CredentialPolicy {
    private static final Pattern USERNAME = Pattern.compile("[a-z0-9_]{3,64}");

    private CredentialPolicy() {}

    static boolean validUsername(String username) {
        return username != null && USERNAME.matcher(username).matches();
    }

    static boolean validPassword(String password) {
        return password != null && !password.isBlank()
                && password.length() <= 72
                && password.codePointCount(0, password.length()) >= 15
                && password.indexOf(0) < 0
                && StandardCharsets.UTF_8.newEncoder().canEncode(password)
                && password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }
}
