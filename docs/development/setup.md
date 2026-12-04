# Development setup

Existing clone: inspect git status before pulling. New clone:
```sh
git clone https://github.com/freakyNIK/nexus-messenger.git
cd nexus-messenger
```

## Fedora
```sh
javac -version
# Only if compiler absent:
sudo dnf install java-25-openjdk-devel
sudo dnf install moby-engine docker-cli docker-compose maven
sudo systemctl start docker
sudo docker run --rm hello-world
javac -version
mvn -version
docker --version
docker compose version
sudo docker info --format '{{.ServerVersion}}'
```
If compose plugin command fails, try docker-compose version. Report errors rather than removing existing packages blindly. Docker group grants root-equivalent access; use sudo initially rather than modifying membership. Use local engine only, not remote or metered services. Stop Docker when not needed with sudo systemctl stop docker (when no other projects need it).

Use JDK 25, a compatible pinned Spring Boot release and Maven Wrapper when scaffolded. Node LTS, Go and Python tools are deferred until needed. Docker Desktop and AWS credentials not required. Keep development ports on loopback, synthetic data only.

No application yet; startup and test commands will be added after implementation.
