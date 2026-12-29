package dev.nexus.messenger.auth;

import java.util.Optional;
import java.util.UUID;

interface CredentialRepository {
    Optional<StoredCredential> findByUsername(String username);

    record StoredCredential(UUID id, String username, String passwordHash) {
        @Override
        public String toString() {
            return "StoredCredential[id=" + id + ", passwordHash=REDACTED]";
        }
    }
}
