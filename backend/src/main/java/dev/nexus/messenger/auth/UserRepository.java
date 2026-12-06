package dev.nexus.messenger.auth;

import java.util.UUID;

interface UserRepository {
    boolean insert(UUID id, String username, String passwordHash);
}
