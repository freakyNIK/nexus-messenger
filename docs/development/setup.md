# Development setup

## Fedora prerequisites
Git, JDK 25 (including javac), Maven 3.6.3+, Docker Engine and Compose v2. Install missing packages using:
```sh
sudo dnf install java-25-openjdk-devel moby-engine docker-cli docker-compose maven
sudo systemctl start docker
sudo docker run --rm hello-world
```
Check `javac -version`, `mvn -version` and `docker compose version`. Maven must use JDK 25. Use sudo for Docker rather than adding root-equivalent group membership. If the plugin command is missing, try docker-compose and adapt the commands. Do not use a remote Docker context. Node/Go/Python deferred.

## Run from the repository root
Inspect local changes before pulling. Generate a local database password only if .env does not exist:
```sh
if [ ! -e .env ]; then
  (umask 077; printf 'DB_PASSWORD=%s\n' "$(openssl rand -hex 24)" > .env)
fi
sudo docker compose up -d --wait
sudo docker compose ps
```
The ignored .env must never be committed or shared. Do not regenerate it after initializing the database: PostgreSQL retains the original password in the named volume. The port mapping is 127.0.0.1:5433 → container:5432.

Run tests and start backend in the same terminal:
```sh
set -a
source .env
set +a
mvn -f backend/pom.xml test
mvn -f backend/pom.xml spring-boot:run
```
Leave the process running. From another terminal in repo root:
```sh
curl -fsS http://127.0.0.1:8080/api/v1/ping
curl -fsS http://127.0.0.1:8080/actuator/health
bash tests/smoke.sh
sudo docker compose exec -T postgres psql -U nexus -d nexus -c '\dt'
```
Expected: pong, aggregate health UP, smoke PASS, nexus_user and flyway_schema_history tables. The ping unit test does not exercise HTTP; smoke test does. PostgreSQL healthcheck is a readiness hint; app startup/migration and Actuator verify the JDBC path.

## Shutdown
Ctrl+C in the backend terminal, then `sudo docker compose down` from the repository root. Named volume persists; do not add -v unless intentionally deleting all local database data. No AWS or paid service needed.

## Versioning
Spring Boot 4.1.3 and Java 25 selected. PostgreSQL image tracks major 17 (mutable minor updates); exact digest not pinned yet. Maven is system-installed for this checkpoint; wrapper deferred. This scaffold is awaiting maintainer verification.
