package dev.nexus.messenger.auth;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.regex.Pattern;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
class RegistrationService {
    private static final Pattern USERNAME = Pattern.compile("[a-z0-9_]{3,64}");
    private final UserRepository users;
    private final PasswordEncoder passwords;

    RegistrationService(UserRepository users, PasswordEncoder passwords) {
        this.users = users;
        this.passwords = passwords;
    }

    RegisteredUser register(String username, String password) {
        if (username == null || !USERNAME.matcher(username).matches()) {
            throw new InvalidRegistration("Username must be 3–64 lowercase ASCII letters, digits or underscores.");
        }
        if (password == null || password.isBlank()
                || password.length() > 72
                || password.codePointCount(0, password.length()) < 15
                || password.indexOf(0) >= 0
                || !StandardCharsets.UTF_8.newEncoder().canEncode(password)
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new InvalidRegistration("Password must contain at least 15 characters and at most 72 UTF-8 bytes; blank passwords and NUL are not allowed.");
        }

        String hash = passwords.encode(password);
        UUID id = UUID.randomUUID();
        if (!users.insert(id, username, hash)) {
            throw new UsernameTaken();
        }
        return new RegisteredUser(id, username);
    }

    record RegisteredUser(UUID id, String username) {}

    static final class InvalidRegistration extends RuntimeException {
        InvalidRegistration(String message) { super(message); }
    }

    static final class UsernameTaken extends RuntimeException {}
}
