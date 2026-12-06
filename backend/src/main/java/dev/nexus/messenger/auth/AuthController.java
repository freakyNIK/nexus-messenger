package dev.nexus.messenger.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final RegistrationService registration;

    AuthController(RegistrationService registration) {
        this.registration = registration;
    }

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> register(@RequestBody RegistrationRequest request) {
        var user = registration.register(request.username(), request.password());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RegistrationResponse(user.id(), user.username()));
    }

    @ExceptionHandler(RegistrationService.InvalidRegistration.class)
    ResponseEntity<ApiError> invalid(RegistrationService.InvalidRegistration error) {
        return ResponseEntity.badRequest().body(new ApiError("INVALID_REGISTRATION", error.getMessage()));
    }

    @ExceptionHandler(RegistrationService.UsernameTaken.class)
    ResponseEntity<ApiError> conflict() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError("USERNAME_TAKEN", "Username is unavailable."));
    }

    public record RegistrationRequest(String username, String password) {
        @Override public String toString() {
            return "RegistrationRequest[username=" + username + ", password=REDACTED]";
        }
    }

    public record RegistrationResponse(java.util.UUID id, String username) {}
    public record ApiError(String code, String message) {}
}
