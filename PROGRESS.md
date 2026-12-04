# Current checkpoint

Milestone M00 — Foundation (in progress)

## Verified
- Public repository initialized with license.
- GitHub integration file write succeeded; AGENTS.md committed.
- Local environment reported: Fedora KDE, Git 2.55.0, OpenJDK runtime 25.0.4.1; Docker, Compose, Node and npm commands unavailable.
- Existing clone reported by maintainer.

## Next
1. Check javac; install Java 25 development package if absent.
2. Install Fedora Moby/Docker CLI, Compose and Maven, start Docker and run hello-world. See docs/development/setup.md.
3. Pull documentation checkpoint, inspect working tree, scaffold Spring Boot backend with pinned compatible dependencies and health endpoint.
4. Add local PostgreSQL Compose service, migration and connectivity smoke test.
5. Record actual commands/results and update roadmap.

## Decisions
- Local-first modular monolith then evolutionary extraction; monorepo.
- Fedora-packaged Docker Engine instead of Docker Desktop; Java 25 baseline. Node deferred until frontend.
- No paid services, cloud provisioning, real user data or metered CI.

## Verification limits
No application code yet. No successful local build, container smoke test or benchmark has been reported. Compiler and Maven not yet verified. No AWS resources created.

Resume by reading AGENTS.md, ROADMAP.md, this file and the latest commits.
