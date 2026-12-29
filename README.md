# Nexus Messenger

A local-first real-time messaging platform exploring distributed systems, service boundaries, event streaming, scalability and fault tolerance.

**Status:** Foundation verified locally by maintainer; user registration implemented and smoke-tested. Credential verification increment implemented, awaiting local verification; tokens and messaging are not implemented yet.

## Initial architecture
Java 25 / Spring Boot 4.1.3 modular backend, PostgreSQL 17 via Docker Compose, Flyway migrations, JDBC/HikariCP and Actuator health. Planned: React/TypeScript client, Go gateway, Redis, Kafka and Python workers when justified by concrete requirements.

## Run locally
Follow [development setup](docs/development/setup.md) for prerequisites, database password generation, Compose startup, Maven tests and HTTP smoke test. Backend is bound to loopback port 8080, database to loopback port 5433. No cloud deployment.

## Project documentation
- [Roadmap](ROADMAP.md)
- [Current checkpoint](PROGRESS.md)
- [Architecture](docs/architecture/overview.md)
- [Architecture decision](docs/decisions/0001-local-first-modular-monolith.md)
- [System design lesson 1](docs/interview-notes/01-requirements-and-capacity.md)
- [System design lesson 2](docs/interview-notes/02-http-jdbc-and-containers.md)
- [Registration API](docs/api/auth.md)
- [System design lesson 3](docs/interview-notes/03-registration-and-concurrency.md)
- [System design lesson 4](docs/interview-notes/04-login-and-credential-verification.md)
- [Agent instructions](AGENTS.md)

## Cost and security
Local-only infrastructure; no paid APIs, cloud services or real personal data. Educational project, not a production-ready secure messenger. Actual tests and benchmarks will be published with reproduction steps.

See [LICENSE](LICENSE).
