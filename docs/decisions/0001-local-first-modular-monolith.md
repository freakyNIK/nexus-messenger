# ADR 0001 — Local-first modular monolith

Status: accepted initial direction.

## Context
Learn distributed systems while keeping infrastructure cost zero and feedback fast.

## Decision
One repository, Java/Spring Boot backend with logical Auth and Chat modules, PostgreSQL and local Compose. React client follows. Extract Go gateway, introduce Redis, Kafka and Python workers only when they solve defined problems. Java 25 is supported by Spring Boot 4; pin a compatible release during scaffolding. Use Fedora's open-source Moby Engine for Docker-compatible workflows; keep Compose portable.

## Alternatives
Microservices immediately: more networking and operations before the domain is understood. Single language forever: less exposure to cross-service contracts. Cloud deployment: violates zero-cost risk policy.

## Consequences
Simple debugging and fast MVP; service extraction requires refactoring and explicit contracts. Record trade-offs, tests and failures. No production scale or security claim.
