# Lesson 3 — Registration and concurrency

Controller parses HTTP, service validates and hashes, repository executes parameterized SQL, DB enforces uniqueness. The user record is committed by a single SQL statement before HTTP 201. No schema migration needed: V1 already has a UNIQUE username.

Bcrypt includes a random salt and cost in the stored hash; verify with matches rather than decrypting or comparing a new hash directly. Cost 12 is a provisional choice; measure under concurrency, and consider Argon2id for a modern production design. The 72-byte bcrypt input limit is explicitly enforced.

Race: two requests for alice can both observe no existing record if they first SELECT. Only the database UNIQUE constraint reliably arbitrates concurrent inserts across app instances. INSERT ... ON CONFLICT (username) DO NOTHING reports one affected row to the winner, zero to the loser (HTTP 409). This avoids a check-then-act race and still works with multiple service instances. Parameter binding avoids SQL injection.

Registration retries after an ambiguous network failure can return 409 even if the first request succeeded. A true idempotency contract is a later design choice, not implemented here.

Practice: Why not store SHA-256(password)? Why is a random salt useful? What if two users register the same username on different app servers? Why is bcrypt cost a trade-off with availability? What risks remain if registration is internet-facing?
