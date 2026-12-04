package dev.nexus.messenger.platform;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PingControllerTest {
    @Test
    void returnsPong() {
        assertEquals("pong", new PingController().ping().get("message"));
    }
}
