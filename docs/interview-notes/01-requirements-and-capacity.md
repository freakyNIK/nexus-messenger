# Lesson 1 — Requirements and capacity

Clarify functionality before selecting infrastructure: direct text messaging, auth, real-time delivery, history, offline catch-up, receipts. Groups/media/E2EE later. Define durable acceptance, per-conversation ordering and recovery semantics.

## Illustrative interview calculation (not measurements)
100 million daily users × 40 messages/day = 4 billion messages/day ≈ 46,296 messages/s average; a hypothetical 5× peak ≈ 231,481/s. At 1 KB/message (decimal), raw storage ≈ 4 TB/day or 120 TB/30 days, excluding indexes, replicas, receipts, backups and media. If 10% of DAU connect concurrently: 10 million sockets. Gateway capacity must be measured.

Ask about skew, fan-out, retention, read/write ratio, connection churn and geographic distribution.

## Practice
1. Why acknowledge only after durable write?
2. How do offline recipients recover messages?
3. Why not globally order all messages?
4. When does a modular monolith become insufficient?
5. Why start with PostgreSQL and no Kafka?
