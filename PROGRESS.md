# Current checkpoint

M00 — Foundation: complete (maintainer-reported local verification).
M01 — Authentication: registration verified; login, JWT access tokens, rotating refresh sessions, logout and protected endpoints remain.

## Verified
- Fedora KDE, Git and Java 25; Docker hello-world and PostgreSQL Compose execution verified by maintainer.
- PostgreSQL psql output showed public.flyway_schema_history and public.nexus_user.
- Registration smoke output: PASS: registration 201, duplicate 409, invalid/malformed 400, public response fields only.
- Maintainer confirmed foundation HTTP health smoke and Maven unit tests passed. Exact Maven test counts and toolchain version outputs not supplied; agent did not run tests independently.
- Earlier port conflict and working-directory error resolved.

## Implementation
- Registration uses BCrypt cost 12, input validation, parameterized SQL, database uniqueness and public response fields only.
- Registration tests, API contract and interview notes are in the repository.

## Next action
Finish registration PR #1 merge if still open. Synchronize local main with remote without discarding local changes. Then implement credential verification/login and design access and refresh tokens incrementally. One practical step at a time; wait for maintainer verification before the next. No separate reminder needed to update GitHub checkpoints.

## Limits
No production deployment, rate limiting, TLS, token issuance or full authentication yet. BCrypt cost provisional; PostgreSQL major image tag and system Maven remain; wrapper/digest pinning deferred. No AWS or paid infrastructure. Do not claim benchmarks or exact test counts without evidence.

Read AGENTS.md, ROADMAP.md, this file and open PRs when resuming.
