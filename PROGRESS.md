# Current checkpoint

M00 — Foundation: pending final local verification.
M01 — Authentication: registration HTTP smoke passed; remaining foundation and unit test verification, PR merge pending.

## Verified
- Repository and roadmap/agent documentation committed; Fedora KDE, Git 2.55.0, OpenJDK 25.0.4.1 reported.
- Docker hello-world passed.
- Maintainer reported PostgreSQL psql output showing public.flyway_schema_history and public.nexus_user (2026-12-05). Foundation HTTP smoke and Maven unit test outputs not yet reported.

- Maintainer confirmed registered-user query completed after correcting working directory; exact rows/hash lengths not supplied.
- Registration HTTP smoke passed: 201, duplicate 409, invalid/malformed 400, public response fields only.

## Implemented in this branch
- POST /api/v1/auth/register, bcrypt cost 12, input validation, parameterized INSERT with database UNIQUE conflict handling, response 201/400/409.
- Unit tests for service/controller and registration HTTP smoke script; docs/api/auth.md and lesson 3. Existing V1 migration unchanged.
- No login/JWT/refresh/logout/protected endpoints yet.

## Latest local startup attempt (2026-12-06)
- Maintainer reported Spring Boot Maven run failed because port 8080 was already in use; Hikari shut down during application context cleanup. Identify the listener and stop it only if confirmed to be the previous Nexus process, then retry. No database reset or code change indicated. Subsequent registration smoke success confirms the API is reachable; foundation health smoke and Maven tests remain unverified.

## Next action
With backend and PostgreSQL running, execute bash tests/smoke.sh from repository root and report output. Then verify Maven unit tests. Proceed one practical step at a time and wait for maintainer verification before introducing another step. Review/merge PR only after verification; then implement login and session/token design. Record meaningful checkpoints rather than every minor error.

## Limits
No build or runtime tests executed by agent; do not mark M00 or M01 complete. Bcrypt cost provisional, rate limiting/TLS deferred for loopback-only learning. PostgreSQL 17 major tag and system Maven remain; wrapper/digest pinning deferred. No paid resources, no AWS.

Read AGENTS.md, ROADMAP.md, this file and open PRs before continuing.
