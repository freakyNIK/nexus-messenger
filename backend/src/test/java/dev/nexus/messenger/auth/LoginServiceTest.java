package dev.nexus.messenger.auth;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {
    private static final String PASSWORD = "synthetic-login-password";
    private final UUID id = UUID.randomUUID();
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(4);
    private final String hash = encoder.encode(PASSWORD);
    private final AtomicInteger checks = new AtomicInteger();
    private final AtomicInteger lookups = new AtomicInteger();
    private final PasswordEncoder countingEncoder = new PasswordEncoder() {
        @Override public String encode(CharSequence raw) {
            return encoder.encode(raw);
        }
        @Override public boolean matches(CharSequence raw, String encoded) {
            checks.incrementAndGet();
            return encoder.matches(raw, encoded);
        }
    };
    private final LoginService service = new LoginService(username -> {
        lookups.incrementAndGet();
        return username.equals("alice")
                ? Optional.of(new CredentialRepository.StoredCredential(id, "alice", hash))
                : Optional.empty();
    }, countingEncoder);

    @Test void verifiesCorrectPassword() {
        var user = service.verify("alice", PASSWORD);
        assertEquals(id, user.id());
        assertEquals("alice", user.username());
        assertEquals(1, checks.get());
    }

    @Test void rejectsWrongPasswordAndUnknownUserWithSameException() {
        assertThrows(LoginService.InvalidCredentials.class,
                () -> service.verify("alice", "incorrect-password-123"));
        assertThrows(LoginService.InvalidCredentials.class,
                () -> service.verify("missing_user", PASSWORD));
        assertEquals(2, checks.get());
        assertEquals(2, lookups.get());
    }

    @Test void rejectsInvalidInputBeforeLookupAndHashing() {
        assertThrows(LoginService.InvalidCredentials.class, () -> service.verify("alice", null));
        assertThrows(LoginService.InvalidCredentials.class, () -> service.verify(null, PASSWORD));
        assertThrows(LoginService.InvalidCredentials.class, () -> service.verify("Alice", PASSWORD));
        assertThrows(LoginService.InvalidCredentials.class, () -> service.verify("alice", "é".repeat(37)));
        assertEquals(0, checks.get());
        assertEquals(0, lookups.get());
    }
}
