# Architecture and requirements

MVP: authenticated direct text chat, durable history, real-time delivery, offline catch-up, sent/delivered/read receipts. Groups and attachments later. No phone/SMS service, calls, production deployment or production E2EE in MVP.

Nonfunctional requirements: acknowledge acceptance after durable write; authorize every conversation operation; conversation-level ordering (not global); client-generated idempotency identifiers; reconnect via durable history; ephemeral typing and presence. Define measurable local latency/load goals after baseline measurements.

## Initial architecture (planned)
```mermaid
flowchart LR
 UI["React / TypeScript"] -->|REST / WebSocket| APP["Spring Boot: Auth + Chat modules"]
 APP --> DB[("PostgreSQL")]
```

## Advanced architecture (planned)
```mermaid
flowchart LR
 UI["Client"] --> LB["NGINX"]
 LB --> API["Java Chat API"]
 LB <-->|WebSocket| GW["Go gateway instances"]
 API --> DB[("Chat database + outbox")]
 DB --> RELAY["Outbox publisher"]
 RELAY --> K["Kafka"]
 K --> DEL["Delivery consumer"]
 K --> N["Python notification worker"]
 DEL --> R[("Redis presence/routing")]
 GW <--> R
 DEL -->|Targeted delivery| GW
 GW -->|Commands and receipts| API
```

Separate data ownership when extracting services; no direct cross-service SQL. Consumer groups alone do not broadcast to every gateway. Design targeted routing separately. Redis is not the durable message store. Offline catch-up uses the message store. Use local notifications, synthetic identities, vetted password hashing and short-lived tokens. No custom cryptography.
