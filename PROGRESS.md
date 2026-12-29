# Current checkpoint

M00 — Foundation: complete (maintainer-reported).
M01 — Authentication: registration verified and PR #1 merged into main. Login credential verification implemented on feat/m01-login, draft PR #2; unit tests passed as reported by maintainer, HTTP verification and merge pending.

## Verified
- Docker, PostgreSQL schema, foundation HTTP smoke, registration smoke and registration Maven tests passed as reported by maintainer.
- PR #1 merged (8b62bd8d773f64e6c178dc56513a6fa8bcdd3c96).
- Maintainer confirmed switching to feat/m01-login after stopping the prior backend, and confirmed Maven unit tests passed on the login branch. Exact test counts/output not supplied.
- No independent agent runtime test results. Login HTTP smoke, foundation/registration regression smoke on login branch and merge are not verified.

## Active implementation
- Draft PR #2: https://github.com/freakyNIK/nexus-messenger/pull/2
- Login implementation commit: 4e12695573981b6f9723adbfa06d656b1346d83c; later documentation checkpoints may advance branch head.
- POST /api/v1/auth/login verifies credentials with BCrypt and returns public identity on 200, generic 401 on invalid credentials.
- Shared credential policy, dummy BCrypt match for valid-shaped unknown usernames, no-store responses, four new unit tests and login smoke script. No new dependencies or migrations.
- No JWT issuance, authenticated session, refresh tokens, logout or protected routes yet.

## Learning checkpoint (resumed 2026-12-29)
- Maintainer wants to learn actual code, Spring Boot and Java backend concepts from beginner level, not just execute commands. One concept or practical step per turn, then pause. Avoid protracted quizzes and move on when requested.
- Discussed password hashes, random salts, deterministic verification with the same salt/cost, BCrypt cost. Maintainer correctly reasoned that distinct salts produce distinct hashes and identical inputs produce identical hashes; asked to move beyond hashing.
- Walked through LoginController.java: Spring beans/IoC, component scanning, constructor injection, @RestController, @RequestMapping, @PostMapping, @RequestBody, Java records/DTOs. Concepts introduced, not all independently assessed.
- Return expression (ResponseEntity, cache control, body/method chaining) deliberately parked at docs/learning/PARKING_LOT.md.
- Explained interface-based constructor injection, @Repository, type-based bean resolution, loose coupling, and hypothetical multiple implementations with @Primary and @Qualifier. Introduced concepts, not independently assessed.
- Maintainer requested parking a practical exercise with multiple implementations and using @Primary/@Qualifier later. No extra implementation added yet; see parking lot.
- Walked through JdbcTemplate auto-configuration and JdbcUserRepository.findByUsername: parameterized SQL, ResultSet, RowMapper lambda, StoredCredential record, and Optional via stream().findFirst(). Concepts introduced, not independently assessed.
- Current file for next walkthrough: backend/src/main/java/dev/nexus/messenger/auth/LoginService.java, verify method.

## Next single action
Explain the actual LoginService.verify method at beginner level, starting with input validation and users.findByUsername; one small concept at a time, then pause. The repository walkthrough is already done; do not repeat unless requested.

After that (not in the same turn), finish tracing LoginService.verify in small steps, then start the application and run login/regression smoke tests one at a time. Review and merge PR #2 only after verification. JWT/session design follows.

## Limits
Login is local-only credential verification; no tokens, rate limiting, TLS or production deployment. Timing mitigation not a constant-time guarantee. BCrypt cost provisional; PostgreSQL major tag and system Maven remain. No AWS or paid resources.

Resume with AGENTS.md, ROADMAP.md, this checkpoint, docs/learning/PARKING_LOT.md and open PRs. Inspect active branch before changes.
