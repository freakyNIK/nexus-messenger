package dev.nexus.messenger.auth;

import java.util.UUID;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class LoginController {
    private final LoginService login;

    LoginController(LoginService login) {
        this.login = login;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        var user = login.verify(request.username(), request.password());
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(new LoginResponse(user.id(), user.username()));
    }

    @ExceptionHandler(LoginService.InvalidCredentials.class)
    ResponseEntity<AuthController.ApiError> invalidCredentials() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).cacheControl(CacheControl.noStore())
                .body(new AuthController.ApiError("INVALID_CREDENTIALS", "Invalid username or password."));
    }

    public record LoginRequest(String username, String password) {
        @Override public String toString() {
            return "LoginRequest[credentials=REDACTED]";
        }
    }

    public record LoginResponse(UUID id, String username) {}
}
