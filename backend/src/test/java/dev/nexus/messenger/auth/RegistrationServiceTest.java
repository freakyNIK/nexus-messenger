package dev.nexus.messenger.auth;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

class RegistrationServiceTest {
    private static final String PASSWORD = "synthetic-test-password-123";
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
    private final Map<String, String> hashes = new HashMap<>();
    private final RegistrationService service = new RegistrationService(
            (id, username, hash) -> hashes.putIfAbsent(username, hash) == null, encoder);

    @Test
    void storesHashAndReturnsOnlyPublicFields() {
        var user = service.register("alice_test", PASSWORD);
        assertNotNull(user.id());
        assertEquals("alice_test", user.username());
        assertNotEquals(PASSWORD, hashes.get("alice_test"));
        assertTrue(encoder.matches(PASSWORD, hashes.get("alice_test")));
        assertFalse(encoder.matches("wrong-password", hashes.get("alice_test")));
    }

    @Test
    void rejectsDuplicateWithoutReplacingHash() {
        service.register("alice_test", PASSWORD);
        String original = hashes.get("alice_test");
        assertThrows(RegistrationService.UsernameTaken.class,
                () -> service.register("alice_test", "different-synthetic-password"));
        assertEquals(original, hashes.get("alice_test"));
    }

    @Test
    void rejectsInvalidInputBeforeInsert() {
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register("Alice", PASSWORD));
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register("alice", "short"));
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register("alice", null));
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register(null, PASSWORD));
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register("alice", "é".repeat(37)));
        assertThrows(RegistrationService.InvalidRegistration.class, () -> service.register("alice", "a".repeat(15) + (char) 0));
        assertTrue(hashes.isEmpty());
    }

    @Test
    void usesRandomSalt() {
        service.register("alice", PASSWORD);
        service.register("bobby", PASSWORD);
        assertNotEquals(hashes.get("alice"), hashes.get("bobby"));
    }
}
