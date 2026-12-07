package dev.nexus.messenger.auth;

import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
class LoginService {
    private final CredentialRepository users;
    private final PasswordEncoder passwords;
    private final String dummyHash;

    LoginService(CredentialRepository users, PasswordEncoder passwords) {
        this.users = users;
        this.passwords = passwords;
        // One dummy hash per application instance, using the configured encoder.
        this.dummyHash = passwords.encode(UUID.randomUUID().toString());
    }

    VerifiedUser verify(String username, String password) {
        if (!CredentialPolicy.validUsername(username) || !CredentialPolicy.validPassword(password)) {
            throw new InvalidCredentials();
        }

        var credential = users.findByUsername(username);
        // Still perform a BCrypt check for unknown usernames to reduce timing differences.
        // Do not hold a JDBC connection while doing this CPU-intensive work.
        var hash = credential.map(CredentialRepository.StoredCredential::passwordHash)
                .orElse(dummyHash);
        boolean matched = passwords.matches(password, hash);
        if (credential.isEmpty() || !matched) {
            throw new InvalidCredentials();
        }

        var user = credential.orElseThrow();
        return new VerifiedUser(user.id(), user.username());
    }

    record VerifiedUser(UUID id, String username) {}

    static final class InvalidCredentials extends RuntimeException {}
}
