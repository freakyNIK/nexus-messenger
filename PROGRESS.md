# Current checkpoint

Milestone M00 — Foundation (in progress)
Latest verification: 2026-12-05

## Verified
- Public repository and persistent agent/roadmap/architecture docs committed.
- Fedora KDE, Git 2.55.0, OpenJDK runtime 25.0.4.1 reported by maintainer.
- Maintainer successfully ran sudo docker run --rm hello-world: image pull, daemon and container execution verified.
- Maintainer ran sudo docker compose exec -T postgres psql -U nexus -d nexus -c '\dt'. PostgreSQL returned public.flyway_schema_history and public.nexus_user, both owned by nexus (2 rows). Compose execution, psql access and expected schema table presence verified.
- Table presence is consistent with Flyway startup migration; migration success metadata, JDBC connectivity through HTTP and test outputs are not yet separately verified.

## Implemented, pending remaining local verification
- Maven Spring Boot 4.1.3 / Java 25 backend, GET /api/v1/ping and Actuator health.
- Compose PostgreSQL 17, loopback bindings, named volume, generated local password workflow, JDBC pool and Flyway V1 user table (authentication not implemented).
- JUnit ping unit test, shell HTTP/health smoke test, setup and learning notes.

## Next action
From repository root, with the backend running, execute bash tests/smoke.sh and report result; confirm mvn -f backend/pom.xml test passed, or rerun it. Optionally inspect Flyway version and success metadata via psql. Verify javac, Maven and Compose versions if not already reported. Pull the docs-only checkpoint with --ff-only after inspecting git status. Once remaining checks are evidenced, complete M00 and begin M01 authentication: registration, password hashing, login, short-lived access tokens and rotating revocable refresh tokens. Node tooling remains deferred.

## Decisions and limitations
Local-first monorepo/modular monolith. Java 25; PostgreSQL 17 major tag (digest not pinned); system Maven initially, wrapper deferred. Foundation scaffold placed on main for simple setup; prefer feature branches/PRs for later changes. User schema is provisional and must evolve via migrations. Agent did not run builds or tests; no local HTTP smoke or Maven test output yet. No AWS or paid resources provisioned.

Resume by reading AGENTS.md, ROADMAP.md, this file and latest commits.
