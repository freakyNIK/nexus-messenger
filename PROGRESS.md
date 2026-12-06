# Current checkpoint

M00 — Foundation: pending final local verification.
M01 — Authentication: registration increment implemented on feature branch, pending local verification and PR merge.

## Verified
- Repository and roadmap/agent documentation committed; Fedora KDE, Git 2.55.0, OpenJDK 25.0.4.1 reported.
- Docker hello-world passed.
- Maintainer reported PostgreSQL psql output showing public.flyway_schema_history and public.nexus_user (2026-12-05). No Maven/HTTP smoke outputs reported.

## Implemented in this branch
- POST /api/v1/auth/register, bcrypt cost 12, input validation, parameterized INSERT with database UNIQUE conflict handling, response 201/400/409.
- Unit tests for service/controller and registration HTTP smoke script; docs/api/auth.md and lesson 3. Existing V1 migration unchanged.
- No login/JWT/refresh/logout/protected endpoints yet.

## Latest local startup attempt (2026-12-06)
- Maintainer reported Spring Boot Maven run failed because port 8080 was already in use; Hikari shut down during application context cleanup. Identify the listener and stop it only if confirmed to be the previous Nexus process, then retry. No database reset or code change indicated. HTTP smoke and Maven test results remain unverified.

## Next action
Check git status, fetch origin and switch to feat/m01-registration; retain existing local .env. Confirm javac, Maven and Compose, start existing PostgreSQL, load .env and run Maven test + Spring Boot. Run tests/smoke.sh and tests/registration-smoke.sh from another terminal; report output. Check persisted hash length (not actual hashes). Review/merge PR only after local verification. Then implement login and session/token design.

## Limits
No build or runtime tests executed by agent; do not mark M00 or M01 complete. Bcrypt cost provisional, rate limiting/TLS deferred for loopback-only learning. PostgreSQL 17 major tag and system Maven remain; wrapper/digest pinning deferred. No paid resources, no AWS.

Read AGENTS.md, ROADMAP.md, this file and open PRs before continuing.
