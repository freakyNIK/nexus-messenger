#!/usr/bin/env bash
set -euo pipefail

ping=$(curl --fail --silent --show-error --max-time 10 http://127.0.0.1:8080/api/v1/ping)
health=$(curl --fail --silent --show-error --max-time 10 http://127.0.0.1:8080/actuator/health)
grep -Eq '"message"[[:space:]]*:[[:space:]]*"pong"' <<< "$ping"
grep -Eq '"status"[[:space:]]*:[[:space:]]*"UP"' <<< "$health"
printf 'PASS: HTTP ping and aggregate health\n'
