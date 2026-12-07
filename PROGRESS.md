# Current checkpoint

M00 — Foundation: complete (maintainer-reported).
M01 — Authentication: registration verified and PR #1 merged; credential verification implemented on feat/m01-login, local tests and merge pending.

## Verified
- Docker, PostgreSQL schema, foundation HTTP smoke, registration smoke and Maven tests passed as reported by maintainer. Exact Maven counts not supplied.
- PR #1 merged into main (8b62bd8d773f64e6c178dc56513a6fa8bcdd3c96). Maintainer acknowledged synchronization step.
- No independent agent runtime test results.

## New increment
- POST /api/v1/auth/login validates credentials, retrieves hash by indexed username, verifies with BCrypt, returns public identity only on 200 and generic 401 on invalid credentials.
- Shared input policy, dummy BCrypt match for valid-shaped unknown usernames, no-store responses; no schema or dependency change.
- Four new unit tests and login smoke script; existing registration tests retained.
- No JWT, refresh session, logout, or protected API yet. Success does not establish a session.

## Next action
One practical step at a time: stop previous backend (Ctrl+C in its terminal) before switching to feat/m01-login. Check git status, fetch and switch. Wait for confirmation before Maven tests, startup and HTTP smoke checks. Then review/merge PR and design tokens. Checkpoint meaningful outcomes automatically.

## Limits
No build or runtime tests executed by agent for login. No production deployment, rate limiting or TLS. Timing mitigation not a constant-time guarantee. Bcrypt cost provisional, PostgreSQL major tag and system Maven remain. No AWS or paid services.

Read AGENTS.md, ROADMAP.md, this file and open PRs on resume.
