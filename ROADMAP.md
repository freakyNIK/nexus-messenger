# Roadmap

Milestones are complete only when their acceptance criteria have been verified. M00 is complete; M01 registration is verified and remaining authentication work is in progress.

- [x] M00 Foundation: repository docs, local toolchain, Spring Boot health endpoint, PostgreSQL Compose connectivity and smoke test.
- [ ] M01 Auth: registration/login/logout, password hashing, expiring access and revocable rotating refresh tokens, negative tests.
- [ ] M02 Data design: migrations, conversation/message schema, constraints, indexes, transaction tests and query plans.
- [ ] M03 Messaging: membership authorization, durable writes, idempotency keys, cursor history, duplicate/unauthorized send tests.
- [ ] M04 Real time: authenticated WebSockets, two-user UI, reconnect/history catch-up.
- [ ] M05 Delivery: sent/delivered/read receipts, offline synchronization and failure tests; first MVP.
- [ ] M06 Redis: presence TTL, typing, rate limiting; cache failure tests.
- [ ] M07 Decomposition: Go gateway, service ownership and contracts; end-to-end tests.
- [ ] M08 Kafka: event schema, conversation partitioning, replay, consumers and ordering; introduce outbox before relying on durable asynchronous publication.
- [ ] M09 Groups: membership authorization, fan-out, membership change tests.
- [ ] M10 Reliability: transactional outbox, idempotent consumers, retry/backoff, crash tests.
- [ ] M11 Media/security: local object storage, access control, threat model; evaluate E2EE separately, no custom crypto.
- [ ] M12 Scaling: multiple gateway instances, routing and load balancing; demonstrate cross-instance delivery.
- [ ] M13 Observability: metrics, dashboards, reproducible latency/throughput benchmarks, failure experiments.
- [ ] M14 Portfolio: reproducible demo, verified docs, benchmark report, limitations, mock design interview.

Optional: Kubernetes, Cassandra, cloud architecture mapping (theoretical only). Prioritize a working MVP over optional technologies.
