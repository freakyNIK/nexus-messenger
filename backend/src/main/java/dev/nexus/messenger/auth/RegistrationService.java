package dev.nexus.messenger.auth;

import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
class RegistrationService {
    private final UserRepository users;
    private final PasswordEncoder passwords;

    RegistrationService(UserRepository users, PasswordEncoder passwords) {
        this.users = users;
        this.passwords = passwords;
    }

    RegisteredUser register(String username, String password) {
        if (!CredentialPolicy.validUsername(username)) {
            throw new InvalidRegistration("Username must be 3–64 lowercase ASCII letters, digits or underscores.");
        }
        if (!CredentialPolicy.validPassword(password)) {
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
