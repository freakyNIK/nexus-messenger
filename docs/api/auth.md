# Authentication API (M01, registration and credential verification)

Local development only. Send JSON to POST /api/v1/auth/register.

Request: {"username":"alice_test","password":"synthetic-password-123"}

Username: 3–64 lowercase ASCII letters, digits or underscores. No implicit normalization. Password: minimum 15 Unicode code points, maximum 72 UTF-8 bytes (bcrypt constraint), nonblank, no NUL or malformed Unicode. Password is never trimmed.

Success HTTP 201: {"id":"<generated UUID>","username":"alice_test"} (no password/hash).
Invalid input HTTP 400: {"code":"INVALID_REGISTRATION","message":"..."}; malformed JSON uses Spring's default 400 response.
Duplicate username HTTP 409: {"code":"USERNAME_TAKEN","message":"Username is unavailable."}
Unexpected database failures are not mapped to duplicate usernames. This endpoint does not log in a user or issue tokens.

Run with existing .env and database:
- mvn -f backend/pom.xml test
- mvn -f backend/pom.xml spring-boot:run
- in another terminal: bash tests/smoke.sh && bash tests/registration-smoke.sh

Registration smoke uses Python 3 and OpenSSL (standard local tools) and leaves one synthetic user per run. Verify persisted rows without exposing secrets: sudo docker compose exec -T postgres psql -U nexus -d nexus -c "SELECT username, length(password_hash) AS hash_length, created_at FROM nexus_user ORDER BY created_at DESC LIMIT 5;"

Security limits: bcrypt cost 12 chosen provisionally; measure latency and consider Argon2id in a later ADR. Public registration is local-only, not rate-limited, and 409 intentionally reveals username availability. Credential verification is implemented below; no JWT/session revocation or protected routes yet; TLS and abuse prevention are required before external exposure. Never use real passwords for this exercise.


## POST /api/v1/auth/login (credential verification only)

Request fields and input constraints are the same as registration. On valid credentials HTTP 200 returns the same public id/username fields as registration, with Cache-Control: no-store. This response is NOT a token or authenticated session; it cannot authorize any subsequent request.

Wrong password, missing account or invalid credential fields return HTTP 401 with {"code":"INVALID_CREDENTIALS","message":"Invalid username or password."}. Malformed JSON returns HTTP 400. Database errors are not treated as invalid credentials.

For valid-shaped unknown credentials the service performs a dummy BCrypt comparison at the same configured cost to reduce account-existence timing differences. This is not a constant-time guarantee, nor does it prevent enumeration through registration. No rate limiting or TLS; loopback-only. Reuses V1 schema and existing dependency; no migration required.

After restarting the application on this branch, run bash tests/login-smoke.sh. It creates one synthetic account per run and checks successful verification, invalid credentials, malformed JSON, generic errors and response fields. Run existing tests too. Login behavior will evolve to issue tokens in a later increment.
