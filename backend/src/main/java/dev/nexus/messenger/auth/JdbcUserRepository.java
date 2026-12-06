package dev.nexus.messenger.auth;

import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
class JdbcUserRepository implements UserRepository {
    private final JdbcTemplate jdbc;

    JdbcUserRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public boolean insert(UUID id, String username, String passwordHash) {
        return jdbc.update("""
                INSERT INTO nexus_user (id, username, password_hash)
                VALUES (?, ?, ?)
                ON CONFLICT (username) DO NOTHING
                """, id, username, passwordHash) == 1;
    }
}
