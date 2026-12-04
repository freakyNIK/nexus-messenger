# Nexus Messenger

A local-first real-time messaging platform exploring distributed systems, service boundaries, event streaming, scalability and fault tolerance.

**Status:** Foundation in progress; no runnable messaging app yet.

## Design direction
Start with a modular Java/Spring Boot backend and PostgreSQL, then add a React/TypeScript client. Extract a Go real-time gateway, introduce Redis, Kafka and Python workers when justified by concrete requirements. The advanced architecture is planned, not implemented.

## Project documentation
- [Roadmap](ROADMAP.md)
- [Current checkpoint](PROGRESS.md)
- [Architecture](docs/architecture/overview.md)
- [Architecture decision](docs/decisions/0001-local-first-modular-monolith.md)
- [Development setup](docs/development/setup.md)
- [System design lesson 1](docs/interview-notes/01-requirements-and-capacity.md)
- [Agent instructions](AGENTS.md)

## Cost and security
Local-only infrastructure; no paid APIs, cloud services or real personal data. Educational project, not a production-ready secure messenger. Actual tests and benchmarks will be published with reproduction steps.

See [LICENSE](LICENSE).
