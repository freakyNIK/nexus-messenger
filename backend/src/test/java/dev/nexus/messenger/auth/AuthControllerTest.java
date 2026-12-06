package dev.nexus.messenger.auth;

import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.HttpStatus.*;

class AuthControllerTest {
    private final HashSet<String> usernames = new HashSet<>();
    private final AuthController controller = new AuthController(new RegistrationService(
            (id, username, hash) -> usernames.add(username), new BCryptPasswordEncoder(10)));

    @Test
    void mapsSuccessfulRegistrationToCreated() {
        var response = controller.register(new AuthController.RegistrationRequest("alice", "synthetic-password-123"));
        assertEquals(CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("alice", response.getBody().username());
        assertNotNull(response.getBody().id());
    }

    @Test
    void mapsDomainErrorsToHttpStatuses() {
        assertEquals(BAD_REQUEST, controller.invalid(new RegistrationService.InvalidRegistration("invalid")).getStatusCode());
        assertEquals(CONFLICT, controller.conflict().getStatusCode());
    }
}
