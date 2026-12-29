package dev.nexus.messenger.auth;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.HttpStatus.*;

class LoginControllerTest {
    @Test void returnsPublicIdentityAndGenericError() {
        var encoder = new BCryptPasswordEncoder(4);
        var password = "synthetic-login-password";
        var id = UUID.randomUUID();
        var hash = encoder.encode(password);
        var controller = new LoginController(new LoginService(
                username -> Optional.of(new CredentialRepository.StoredCredential(id, username, hash)), encoder));

        var response = controller.login(new LoginController.LoginRequest("alice", password));
        assertEquals(OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(id, response.getBody().id());
        assertEquals("alice", response.getBody().username());
        assertEquals("no-store", response.getHeaders().getCacheControl());

        var error = controller.invalidCredentials();
        assertEquals(UNAUTHORIZED, error.getStatusCode());
        assertNotNull(error.getBody());
        assertEquals("INVALID_CREDENTIALS", error.getBody().code());
        assertEquals("no-store", error.getHeaders().getCacheControl());
    }
}
