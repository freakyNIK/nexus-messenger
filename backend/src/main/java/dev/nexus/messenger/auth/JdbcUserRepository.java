package dev.nexus.messenger.auth;

import java.util.UUID;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
class JdbcUserRepository implements UserRepository, CredentialRepository {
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

    @Override
    public Optional<StoredCredential> findByUsername(String username) {
        return jdbc.query("""
                SELECT id, username, password_hash
                FROM nexus_user
                WHERE username = ?
                """, (rs, row) -> new StoredCredential(
                rs.getObject("id", UUID.class),
                rs.getString("username"),
                rs.getString("password_hash")), username).stream().findFirst();
    }
}
