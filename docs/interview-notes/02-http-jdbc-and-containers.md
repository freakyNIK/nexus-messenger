# Lesson 2 — HTTP, JDBC and containers

curl sends an HTTP request over TCP to the embedded server. Spring MVC maps the request to a controller; Jackson serializes the result to JSON. Ping deliberately does not access the database. Actuator health checks registered components, including the configured DataSource. JDBC is Java's database access API; PostgreSQL JDBC driver speaks the database protocol; HikariCP reuses a bounded set of connections instead of opening a new TCP/database session per request.

The backend runs on the host; Docker maps host loopback port 5433 to container port 5432. A named volume preserves data across container recreation. An image is a packaged template; a container is a running instance. Flyway applies ordered SQL migrations and records them in flyway_schema_history. Never edit applied migrations; introduce new versions.

## Interview exercise
1. Why does ping not prove database health?
2. What happens when all five database connections are borrowed?
3. Why bind ports to loopback?
4. Why use migrations instead of manual schema changes?
5. Difference between liveness and readiness? An unavailable database may mean not ready without implying the process should restart.

## Follow-up
After a successful baseline, stop only the database locally and compare ping vs health responses; restart the DB and observe recovery. Record actual observations, not assumptions. This experiment is optional until the baseline works.
