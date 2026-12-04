# Current checkpoint

Milestone M00 — Foundation (in progress)

## Verified
- Public repository and persistent agent/roadmap/architecture docs committed.
- Fedora KDE, Git 2.55.0, OpenJDK runtime 25.0.4.1 reported by maintainer.
- Maintainer ran sudo docker run --rm hello-world successfully: image pull, daemon and container execution verified.

## Implemented, pending local verification
- Maven Spring Boot 4.1.3 / Java 25 backend, GET /api/v1/ping and Actuator health.
- Compose PostgreSQL 17, loopback bindings, named volume, generated local password workflow, JDBC pool and Flyway V1 user table (authentication not implemented).
- JUnit ping unit test, shell HTTP/health smoke test, setup and learning notes.

## Next action
Pull main with --ff-only after checking git status. Verify javac, Maven and Compose. Follow docs/development/setup.md to initialize DB, run Maven tests, start app, check HTTP/health and list migrated tables. Share actual outputs. Only then complete M00 and begin M01 authentication. No need to install frontend tooling yet.

## Decisions and limitations
Local-first monorepo/modular monolith. Java 25; PostgreSQL 17 major tag (digest not pinned); system Maven initially, wrapper deferred. Foundation scaffold placed on main for simple setup; prefer feature branches/PRs for later changes. User schema is provisional and must evolve via migrations. No runtime/build checks executed in agent environment (JDK 21, no Maven/Docker); no local app test results yet. No AWS or paid resources provisioned.

Resume by reading AGENTS.md, ROADMAP.md, this file and latest commits.
